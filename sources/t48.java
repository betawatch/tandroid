// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t48 implements ng2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ c58 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ NotificationsCustomSettingsActivity h;

    public t48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, c58 c58Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = c58Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        o3b o3bVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        c58 c58Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(c58Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(c58Var.d));
        }
        arrayList2.remove(c58Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.m0();
        } else {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        o3bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        o3bVar.y(true);
    }

    public final void b() {
        o3b o3bVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        c58 c58Var = this.c;
        sb.append(c58Var.d);
        c58Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + c58Var.d, 0);
        c58Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + c58Var.d, -1);
            if (i2 != -1) {
                c58Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(c58Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(c58Var.d), c58Var);
            notificationsCustomSettingsActivity.y0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        o3bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        o3bVar.y(true);
    }

    @Override // ng2
    public final void p() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null));
        w51.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null), null).j();
        b();
    }

    @Override // ng2
    public final void r() {
        long j = this.a;
        if (j != 0) {
            ob9 ob9Var = new ob9(cz6.j(j, "dialog_id"), null);
            ob9Var.s = new gk3(this, (byte) 28);
            this.h.presentFragment(ob9Var);
        }
    }

    @Override // ng2
    public final void v() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = o48.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = wp7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + p, z2).apply();
        if (w51.a(notificationsCustomSettingsActivity)) {
            w51.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override // ng2
    public final void w(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null)) {
                p();
            }
            if (w51.a(notificationsCustomSettingsActivity)) {
                w51.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (w51.a(notificationsCustomSettingsActivity)) {
                w51.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override // ng2
    public final void dismiss() {
    }

    @Override // ng2
    public final void n() {
    }
}
