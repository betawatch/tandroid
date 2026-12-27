// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h58 implements og2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q58 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ NotificationsCustomSettingsActivity h;

    public h58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, q58 q58Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = q58Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        n4b n4bVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        q58 q58Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(q58Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(q58Var.d));
        }
        arrayList2.remove(q58Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.m0();
        } else {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        n4bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        n4bVar.y(true);
    }

    public final void b() {
        n4b n4bVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        q58 q58Var = this.c;
        sb.append(q58Var.d);
        q58Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + q58Var.d, 0);
        q58Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + q58Var.d, -1);
            if (i2 != -1) {
                q58Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(q58Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(q58Var.d), q58Var);
            notificationsCustomSettingsActivity.y0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        n4bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        n4bVar.y(true);
    }

    @Override // og2
    public final void p() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null));
        x51.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null), null).j();
        b();
    }

    @Override // og2
    public final void r() {
        long j = this.a;
        if (j != 0) {
            nc9 nc9Var = new nc9(qz6.j(j, "dialog_id"), null);
            nc9Var.s = new hk3(this, (byte) 28);
            this.h.presentFragment(nc9Var);
        }
    }

    @Override // og2
    public final void v() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = c58.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + p, z2).apply();
        if (x51.a(notificationsCustomSettingsActivity)) {
            x51.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override // og2
    public final void w(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null)) {
                p();
            }
            if (x51.a(notificationsCustomSettingsActivity)) {
                x51.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (x51.a(notificationsCustomSettingsActivity)) {
                x51.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override // og2
    public final void dismiss() {
    }

    @Override // og2
    public final void n() {
    }
}
