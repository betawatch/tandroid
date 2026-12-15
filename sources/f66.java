// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f66 implements hm3, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f66(s52 s52Var, tv0 tv0Var, int i, z99 z99Var, TextView textView, qmc qmcVar) {
        this.b = s52Var;
        this.c = tv0Var;
        this.a = i;
        this.d = z99Var;
        this.e = textView;
        this.f = qmcVar;
    }

    @Override // hm3
    public final boolean G() {
        return false;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        s52 s52Var = (s52) this.b;
        tv0 tv0Var = (tv0) this.c;
        z99 z99Var = (z99) this.d;
        TextView textView = (TextView) this.e;
        qmc qmcVar = (qmc) this.f;
        String obj = s52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.C3(s52Var);
            tv0Var.a(Boolean.FALSE);
            return;
        }
        aa9 f = aa9.f(this.a);
        int i2 = z99Var == null ? -1 : z99Var.a;
        z99 d = f.d(obj);
        if (d == null || d.a == i2) {
            qmcVar.a(obj);
            deVar.dismiss();
        } else {
            bm.C3(s52Var);
            textView.setText(fi6.M0(2131752637, null));
            tv0Var.a(Boolean.TRUE);
        }
    }

    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final nm3 nm3Var2 = (nm3) this.f;
        String str3 = LaunchActivity.D1;
        final long j = ((vl7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ij7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = fi6.M0(2131754456, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = bm.V2(fi6.a0("AddMembersAlertNamesText", null, 2131754392, klc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder.j(fi6.M0(2131754456, null), new vd() { // from class: u66
                @Override // vd
                public final void o(de deVar2, int i4) {
                    String str4 = LaunchActivity.D1;
                    Bundle j2 = zu2.j("scrollToTopOnResume", true);
                    long j3 = -j;
                    j2.putLong("chat_id", j3);
                    gw1 gw1Var = new gw1(j2);
                    int i5 = i3;
                    ov7.f(i5).k(ov7.s, new Object[0]);
                    ij7.s1(i5).k(j3, user, str2, gw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).T(gw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            ij7.s1(i3).I(M0, user, new vi7() { // from class: t66
                @Override // vi7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.D1;
                    bm.f3(new y66(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, nm3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    public /* synthetic */ f66(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, nm3 nm3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = nm3Var;
    }
}
