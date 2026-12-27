// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc6 implements sp3, ve {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pc6(j72 j72Var, bx0 bx0Var, int i, ph9 ph9Var, TextView textView, ege egeVar) {
        this.b = j72Var;
        this.c = bx0Var;
        this.a = i;
        this.d = ph9Var;
        this.e = textView;
        this.f = egeVar;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        j72 j72Var = (j72) this.b;
        bx0 bx0Var = (bx0) this.c;
        ph9 ph9Var = (ph9) this.d;
        TextView textView = (TextView) this.e;
        ege egeVar = (ege) this.f;
        String obj = j72Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            an.E3(j72Var);
            bx0Var.a(Boolean.FALSE);
            return;
        }
        qh9 f = qh9.f(this.a);
        int i2 = ph9Var == null ? -1 : ph9Var.a;
        ph9 d = f.d(obj);
        if (d == null || d.a == i2) {
            egeVar.a(obj);
            dfVar.dismiss();
        } else {
            an.E3(j72Var);
            textView.setText(oo6.M0(2131752605, null));
            bx0Var.a(Boolean.TRUE);
        }
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final yp3 yp3Var2 = (yp3) this.f;
        String str3 = LaunchActivity.I1;
        final long j = ((ls7) arrayList.get(0)).a;
        final TLRPC.Chat O0 = wp7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = oo6.M0(2131754456, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(oo6.a0("AddMembersAlertNamesText", null, 2131754392, nee.r(user), O0 == null ? "" : O0.title));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.j(oo6.M0(2131754456, null), new ve() { // from class: zc6
                @Override // ve
                public final void o(df dfVar2, int i4) {
                    String str4 = LaunchActivity.I1;
                    Bundle m = rw2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    qx1 qx1Var = new qx1(m);
                    int i5 = i3;
                    q28.f(i5).k(q28.s, new Object[0]);
                    wp7.w1(i5).k(j2, user, str2, qx1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(qx1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            wp7.w1(i3).I(O0, user, new kp7() { // from class: yc6
                @Override // kp7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.I1;
                    an.h3(new kd6(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, O0, yp3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    public /* synthetic */ pc6(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, yp3 yp3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = yp3Var;
    }
}
