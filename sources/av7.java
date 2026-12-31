// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class av7 implements xc2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ iv7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ NotificationsCustomSettingsActivity h;

    public av7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, iv7 iv7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = iv7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    @Override // xc2
    public final void A() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getNotificationsController().J(this.a, 0L, !notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null));
        j41.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null), null).j();
        b();
    }

    @Override // xc2
    public final void I() {
        long j = this.a;
        if (j != 0) {
            d09 d09Var = new d09(dd8.i(j, "dialog_id"), null);
            d09Var.s = new bn3(this, (byte) 27);
            this.h.presentFragment(d09Var);
        }
    }

    @Override // xc2
    public final void O() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String r = vu7.r(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + r, true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + r, z2).apply();
        if (j41.a(notificationsCustomSettingsActivity)) {
            j41.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override // xc2
    public final void Q(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null)) {
                A();
            }
            if (j41.a(notificationsCustomSettingsActivity)) {
                j41.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().K(this.a, i, 0L);
            if (j41.a(notificationsCustomSettingsActivity)) {
                j41.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    public final void a() {
        poa poaVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        iv7 iv7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(iv7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(iv7Var.d));
        }
        arrayList2.remove(iv7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.x0(true);
            notificationsCustomSettingsActivity.l0();
        } else {
            notificationsCustomSettingsActivity.x0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        poaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        poaVar.y(true);
    }

    public final void b() {
        poa poaVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        iv7 iv7Var = this.c;
        sb.append(iv7Var.d);
        iv7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + iv7Var.d, 0);
        iv7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + iv7Var.d, -1);
            if (i2 != -1) {
                iv7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(iv7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(iv7Var.d), iv7Var);
            notificationsCustomSettingsActivity.x0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        poaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        poaVar.y(true);
    }

    @Override // xc2
    public final void dismiss() {
    }

    @Override // xc2
    public final void p() {
    }
}
