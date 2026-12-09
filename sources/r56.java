// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r56 implements vl3, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r56(w52 w52Var, tv0 tv0Var, int i, h99 h99Var, TextView textView, glc glcVar) {
        this.b = w52Var;
        this.c = tv0Var;
        this.a = i;
        this.d = h99Var;
        this.e = textView;
        this.f = glcVar;
    }

    @Override // vl3
    public final boolean G() {
        return false;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        w52 w52Var = (w52) this.b;
        tv0 tv0Var = (tv0) this.c;
        h99 h99Var = (h99) this.d;
        TextView textView = (TextView) this.e;
        glc glcVar = (glc) this.f;
        String obj = w52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.C3(w52Var);
            tv0Var.a(Boolean.FALSE);
            return;
        }
        i99 f = i99.f(this.a);
        int i2 = h99Var == null ? -1 : h99Var.a;
        h99 d = f.d(obj);
        if (d == null || d.a == i2) {
            glcVar.a(obj);
            deVar.dismiss();
        } else {
            bm.C3(w52Var);
            textView.setText(kh6.M0(2131752636, null));
            tv0Var.a(Boolean.TRUE);
        }
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final bm3 bm3Var2 = (bm3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((ll7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = xi7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = kh6.M0(2131754456, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = bm.V2(kh6.a0("AddMembersAlertNamesText", null, 2131754392, bkc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.j(kh6.M0(2131754456, null), new vd() { // from class: y56
                @Override // vd
                public final void m(de deVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle k = lu2.k("scrollToTopOnResume", true);
                    long j2 = -j;
                    k.putLong("chat_id", j2);
                    kw1 kw1Var = new kw1(k);
                    int i5 = i3;
                    dv7.f(i5).k(dv7.s, new Object[0]);
                    xi7.s1(i5).k(j2, user, str2, kw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(kw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            xi7.s1(i3).I(M0, user, new li7() { // from class: x56
                @Override // li7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    bm.f3(new o66(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, bm3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    public /* synthetic */ r56(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, bm3 bm3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = bm3Var;
    }
}
