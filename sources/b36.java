// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b36 implements sk3, ed {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b36(a52 a52Var, wu0 wu0Var, int i, s59 s59Var, TextView textView, vhc vhcVar) {
        this.b = a52Var;
        this.c = wu0Var;
        this.a = i;
        this.d = s59Var;
        this.e = textView;
        this.f = vhcVar;
    }

    @Override // sk3
    public final boolean F() {
        return false;
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final yk3 yk3Var2 = (yk3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((ui7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = fg7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = ue6.M0(2131754456, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            hdVar.U = gl.T2(ue6.a0("AddMembersAlertNamesText", null, 2131754392, rgc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.j(ue6.M0(2131754456, null), new ed() { // from class: i36
                @Override // ed
                public final void r(hd hdVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle l = et2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    ov1 ov1Var = new ov1(l);
                    int i5 = i3;
                    or7.f(i5).k(or7.s, new Object[0]);
                    fg7.s1(i5).k(j2, user, str2, ov1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(ov1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            fg7.s1(i3).I(M0, user, new tf7() { // from class: h36
                @Override // tf7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    gl.d3(new x36(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, yk3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        a52 a52Var = (a52) this.b;
        wu0 wu0Var = (wu0) this.c;
        s59 s59Var = (s59) this.d;
        TextView textView = (TextView) this.e;
        vhc vhcVar = (vhc) this.f;
        String obj = a52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            gl.A3(a52Var);
            wu0Var.a(Boolean.FALSE);
            return;
        }
        t59 f = t59.f(this.a);
        int i2 = s59Var == null ? -1 : s59Var.a;
        s59 d = f.d(obj);
        if (d == null || d.a == i2) {
            vhcVar.a(obj);
            hdVar.dismiss();
        } else {
            gl.A3(a52Var);
            textView.setText(ue6.M0(2131752635, null));
            wu0Var.a(Boolean.TRUE);
        }
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    public /* synthetic */ b36(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, yk3 yk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = yk3Var;
    }
}
