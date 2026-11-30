// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e26 implements ak3, fd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e26(k42 k42Var, ku0 ku0Var, int i, o49 o49Var, TextView textView, ngc ngcVar) {
        this.b = k42Var;
        this.c = ku0Var;
        this.a = i;
        this.d = o49Var;
        this.e = textView;
        this.f = ngcVar;
    }

    @Override // ak3
    public final boolean E() {
        return false;
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final gk3 gk3Var2 = (gk3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((th7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ef7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = xd6.M0(2131754456, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M02;
            idVar.U = hl.T2(xd6.a0("AddMembersAlertNamesText", null, 2131754392, jfc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.j(xd6.M0(2131754456, null), new fd() { // from class: l26
                @Override // fd
                public final void u(id idVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle l = ls2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    cv1 cv1Var = new cv1(l);
                    int i5 = i3;
                    lq7.f(i5).k(lq7.s, new Object[0]);
                    ef7.s1(i5).k(j2, user, str2, cv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(cv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            ef7.s1(i3).I(M0, user, new se7() { // from class: k26
                @Override // se7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    hl.d3(new a36(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, gk3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        k42 k42Var = (k42) this.b;
        ku0 ku0Var = (ku0) this.c;
        o49 o49Var = (o49) this.d;
        TextView textView = (TextView) this.e;
        ngc ngcVar = (ngc) this.f;
        String obj = k42Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            hl.A3(k42Var);
            ku0Var.a(Boolean.FALSE);
            return;
        }
        p49 f = p49.f(this.a);
        int i2 = o49Var == null ? -1 : o49Var.a;
        o49 d = f.d(obj);
        if (d == null || d.a == i2) {
            ngcVar.a(obj);
            idVar.dismiss();
        } else {
            hl.A3(k42Var);
            textView.setText(xd6.M0(2131752635, null));
            ku0Var.a(Boolean.TRUE);
        }
    }

    public /* synthetic */ e26(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, gk3 gk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = gk3Var;
    }
}
