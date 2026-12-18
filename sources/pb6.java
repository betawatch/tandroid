// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb6 implements vo3, wd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pb6(u62 u62Var, hw0 hw0Var, int i, ah9 ah9Var, TextView textView, yvc yvcVar) {
        this.b = u62Var;
        this.c = hw0Var;
        this.a = i;
        this.d = ah9Var;
        this.e = textView;
        this.f = yvcVar;
    }

    @Override // vo3
    public final boolean I() {
        return false;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        u62 u62Var = (u62) this.b;
        hw0 hw0Var = (hw0) this.c;
        ah9 ah9Var = (ah9) this.d;
        TextView textView = (TextView) this.e;
        yvc yvcVar = (yvc) this.f;
        String obj = u62Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            cm.C3(u62Var);
            hw0Var.a(Boolean.FALSE);
            return;
        }
        bh9 f = bh9.f(this.a);
        int i2 = ah9Var == null ? -1 : ah9Var.a;
        ah9 d = f.d(obj);
        if (d == null || d.a == i2) {
            yvcVar.a(obj);
            eeVar.dismiss();
        } else {
            cm.C3(u62Var);
            textView.setText(on6.M0(2131752637, null));
            hw0Var.a(Boolean.TRUE);
        }
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final bp3 bp3Var2 = (bp3) this.f;
        String str3 = LaunchActivity.G1;
        final long j = ((rr7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ep7.s1(launchActivity.S).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = on6.M0(2131754456, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M02;
            eeVar.X = cm.V2(on6.a0("AddMembersAlertNamesText", null, 2131754392, muc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.j(on6.M0(2131754456, null), new wd() { // from class: fc6
                @Override // wd
                public final void p(ee eeVar2, int i4) {
                    String str4 = LaunchActivity.G1;
                    Bundle m = xv2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    zw1 zw1Var = new zw1(m);
                    int i5 = i3;
                    v18.f(i5).k(v18.s, new Object[0]);
                    ep7.s1(i5).k(j2, user, str2, zw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).T(zw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            ep7.s1(i3).I(M0, user, new so7() { // from class: ec6
                @Override // so7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.G1;
                    cm.f3(new jc6(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, bp3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public /* synthetic */ pb6(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, bp3 bp3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = bp3Var;
    }
}
