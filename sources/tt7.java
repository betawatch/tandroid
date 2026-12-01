// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tt7 implements qd2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ cu7 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ NotificationsCustomSettingsActivity h;

    public tt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, cu7 cu7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = cu7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        kqa kqaVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        cu7 cu7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(cu7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(cu7Var.d));
        }
        arrayList2.remove(cu7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.p0(true);
            notificationsCustomSettingsActivity.d0();
        } else {
            notificationsCustomSettingsActivity.p0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        kqaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        kqaVar.x(true);
    }

    public final void b() {
        kqa kqaVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        cu7 cu7Var = this.c;
        sb.append(cu7Var.d);
        cu7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + cu7Var.d, 0);
        cu7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + cu7Var.d, -1);
            if (i2 != -1) {
                cu7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(cu7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(cu7Var.d), cu7Var);
            notificationsCustomSettingsActivity.p0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        kqaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        kqaVar.x(true);
    }

    @Override // qd2
    public final void i() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null));
        p31.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null), null).j();
        b();
    }

    @Override // qd2
    public final void o() {
        long j = this.a;
        if (j != 0) {
            rz8 rz8Var = new rz8(sw6.k(j, "dialog_id"), null);
            rz8Var.s = new tq3(this);
            this.h.presentFragment(rz8Var);
        }
    }

    @Override // qd2
    public final void p() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = ot7.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + p, z2).apply();
        if (p31.a(notificationsCustomSettingsActivity)) {
            p31.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override // qd2
    public final void r(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null)) {
                i();
            }
            if (p31.a(notificationsCustomSettingsActivity)) {
                p31.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (p31.a(notificationsCustomSettingsActivity)) {
                p31.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override // qd2
    public final void dismiss() {
    }

    @Override // qd2
    public final void h() {
    }
}
