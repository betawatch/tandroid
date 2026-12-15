// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i66 implements im3, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i66(s52 s52Var, tv0 tv0Var, int i, da9 da9Var, TextView textView, zmc zmcVar) {
        this.b = s52Var;
        this.c = tv0Var;
        this.a = i;
        this.d = da9Var;
        this.e = textView;
        this.f = zmcVar;
    }

    @Override // im3
    public final boolean G() {
        return false;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        s52 s52Var = (s52) this.b;
        tv0 tv0Var = (tv0) this.c;
        da9 da9Var = (da9) this.d;
        TextView textView = (TextView) this.e;
        zmc zmcVar = (zmc) this.f;
        String obj = s52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.C3(s52Var);
            tv0Var.a(Boolean.FALSE);
            return;
        }
        ea9 f = ea9.f(this.a);
        int i2 = da9Var == null ? -1 : da9Var.a;
        da9 d = f.d(obj);
        if (d == null || d.a == i2) {
            zmcVar.a(obj);
            deVar.dismiss();
        } else {
            bm.C3(s52Var);
            textView.setText(ii6.M0(2131752637, null));
            tv0Var.a(Boolean.TRUE);
        }
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final om3 om3Var2 = (om3) this.f;
        String str3 = LaunchActivity.D1;
        final long j = ((zl7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = mj7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = ii6.M0(2131754456, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = bm.V2(ii6.a0("AddMembersAlertNamesText", null, 2131754392, tlc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            alertDialog$Builder.j(ii6.M0(2131754456, null), new vd() { // from class: x66
                @Override // vd
                public final void o(de deVar2, int i4) {
                    String str4 = LaunchActivity.D1;
                    Bundle j2 = zu2.j("scrollToTopOnResume", true);
                    long j3 = -j;
                    j2.putLong("chat_id", j3);
                    gw1 gw1Var = new gw1(j2);
                    int i5 = i3;
                    sv7.f(i5).k(sv7.s, new Object[0]);
                    mj7.s1(i5).k(j3, user, str2, gw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).T(gw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            mj7.s1(i3).I(M0, user, new zi7() { // from class: w66
                @Override // zi7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.D1;
                    bm.f3(new b76(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, om3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        return false;
    }

    public /* synthetic */ i66(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, om3 om3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = om3Var;
    }
}
