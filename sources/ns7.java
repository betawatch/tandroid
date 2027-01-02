// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ns7 implements cc2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vs7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ NotificationsCustomSettingsActivity h;

    public ns7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, vs7 vs7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = vs7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    @Override // cc2
    public final void D() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String r = is7.r(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = rd7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + r, true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + r, z2).apply();
        if (d41.a(notificationsCustomSettingsActivity)) {
            d41.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override // cc2
    public final void F(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null)) {
                y();
            }
            if (d41.a(notificationsCustomSettingsActivity)) {
                d41.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().M(this.a, i, 0L);
            if (d41.a(notificationsCustomSettingsActivity)) {
                d41.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    public final void a() {
        sja sjaVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        vs7 vs7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(vs7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(vs7Var.d));
        }
        arrayList2.remove(vs7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.k0();
        } else {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        sjaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        sjaVar.y(true);
    }

    public final void b() {
        sja sjaVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        vs7 vs7Var = this.c;
        sb.append(vs7Var.d);
        vs7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + vs7Var.d, 0);
        vs7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + vs7Var.d, -1);
            if (i2 != -1) {
                vs7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(vs7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(vs7Var.d), vs7Var);
            notificationsCustomSettingsActivity.y0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        sjaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        sjaVar.y(true);
    }

    @Override // cc2
    public final void y() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getNotificationsController().L(this.a, 0L, !notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null));
        d41.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null), null).j();
        b();
    }

    @Override // cc2
    public final void z() {
        long j = this.a;
        if (j != 0) {
            uw8 uw8Var = new uw8(s98.i(j, "dialog_id"), null);
            uw8Var.s = new mq6(this, (byte) 6);
            this.h.presentFragment(uw8Var);
        }
    }

    @Override // cc2
    public final void dismiss() {
    }

    @Override // cc2
    public final void w() {
    }
}
