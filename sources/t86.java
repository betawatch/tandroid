// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t86 implements im3, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ t86(m52 m52Var, pv0 pv0Var, int i, ac9 ac9Var, TextView textView, cqc cqcVar) {
        this.b = m52Var;
        this.c = pv0Var;
        this.a = i;
        this.d = ac9Var;
        this.e = textView;
        this.f = cqcVar;
    }

    @Override // im3
    public final boolean H() {
        return false;
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final om3 om3Var2 = (om3) this.f;
        String str3 = LaunchActivity.G1;
        final long j = ((dn7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = pk7.u1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = wi6.M0(2131754456, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = bm.W2(wi6.a0("AddMembersAlertNamesText", null, 2131754392, moc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder.j(wi6.M0(2131754456, null), new vd() { // from class: i76
                @Override // vd
                public final void u(de deVar2, int i4) {
                    String str4 = LaunchActivity.G1;
                    Bundle j2 = xu2.j("scrollToTopOnResume", true);
                    long j3 = -j;
                    j2.putLong("chat_id", j3);
                    zv1 zv1Var = new zv1(j2);
                    int i5 = i3;
                    xw7.f(i5).k(xw7.s, new Object[0]);
                    pk7.u1(i5).k(j3, user, str2, zv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).T(zv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            pk7.u1(i3).I(M0, user, new dk7() { // from class: h76
                @Override // dk7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.G1;
                    bm.g3(new t76(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, om3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        m52 m52Var = (m52) this.b;
        pv0 pv0Var = (pv0) this.c;
        ac9 ac9Var = (ac9) this.d;
        TextView textView = (TextView) this.e;
        cqc cqcVar = (cqc) this.f;
        String obj = m52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.D3(m52Var);
            pv0Var.a(Boolean.FALSE);
            return;
        }
        bc9 f = bc9.f(this.a);
        int i2 = ac9Var == null ? -1 : ac9Var.a;
        ac9 d = f.d(obj);
        if (d == null || d.a == i2) {
            cqcVar.a(obj);
            deVar.dismiss();
        } else {
            bm.D3(m52Var);
            textView.setText(wi6.M0(2131752637, null));
            pv0Var.a(Boolean.TRUE);
        }
    }

    public /* synthetic */ t86(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, om3 om3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = om3Var;
    }
}
