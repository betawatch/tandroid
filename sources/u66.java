// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u66 implements tm3, re {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ u66(b61 b61Var, bw0 bw0Var, int i, p99 p99Var, TextView textView, d8f d8fVar) {
        this.b = b61Var;
        this.c = bw0Var;
        this.a = i;
        this.d = p99Var;
        this.e = textView;
        this.f = d8fVar;
    }

    @Override // tm3
    public final boolean K() {
        return false;
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final qzc qzcVar = (qzc) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final zm3 zm3Var2 = (zm3) this.f;
        String str3 = LaunchActivity.I1;
        final long j = ((wl7) arrayList.get(0)).a;
        final tub O0 = gj7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ki6.M0(2131754456, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(ki6.a0("AddMembersAlertNamesText", null, 2131754392, n6f.r(qzcVar), O0 == null ? "" : O0.title));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            alertDialog$Builder.j(ki6.M0(2131754456, null), new re() { // from class: i76
                @Override // re
                public final void u(ze zeVar2, int i4) {
                    String str4 = LaunchActivity.I1;
                    Bundle m = du2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    yv1 yv1Var = new yv1(m);
                    int i5 = i3;
                    yv7.f(i5).k(yv7.s, new Object[0]);
                    gj7.w1(i5).k(j2, qzcVar, str2, yv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(yv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            gj7.w1(i3).I(O0, qzcVar, new vi7() { // from class: h76
                @Override // vi7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.I1;
                    nm.h3(new s76(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, O0, zm3Var2, qzcVar, j, str4));
                }
            });
        }
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        b61 b61Var = (b61) this.b;
        bw0 bw0Var = (bw0) this.c;
        p99 p99Var = (p99) this.d;
        TextView textView = (TextView) this.e;
        d8f d8fVar = (d8f) this.f;
        String obj = b61Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            nm.E3(b61Var);
            bw0Var.a(Boolean.FALSE);
            return;
        }
        q99 f = q99.f(this.a);
        int i2 = p99Var == null ? -1 : p99Var.a;
        p99 d = f.d(obj);
        if (d == null || d.a == i2) {
            d8fVar.a(obj);
            zeVar.dismiss();
        } else {
            nm.E3(b61Var);
            textView.setText(ki6.M0(2131752605, null));
            bw0Var.a(Boolean.TRUE);
        }
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    public /* synthetic */ u66(LaunchActivity launchActivity, int i, qzc qzcVar, String str, String str2, zm3 zm3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = qzcVar;
        this.d = str;
        this.e = str2;
        this.f = zm3Var;
    }
}
