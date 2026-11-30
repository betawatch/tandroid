// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b16 implements xj3, ed {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b16(k42 k42Var, ku0 ku0Var, int i, i39 i39Var, TextView textView, gfc gfcVar) {
        this.b = k42Var;
        this.c = ku0Var;
        this.a = i;
        this.d = i39Var;
        this.e = textView;
        this.f = gfcVar;
    }

    @Override // xj3
    public final boolean E() {
        return false;
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final dk3 dk3Var2 = (dk3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((qg7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ce7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = sc6.M0(2131754456, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            hdVar.U = gl.T2(sc6.a0("AddMembersAlertNamesText", null, 2131754392, cec.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.j(sc6.M0(2131754456, null), new ed() { // from class: i16
                @Override // ed
                public final void w(hd hdVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle l = ks2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    cv1 cv1Var = new cv1(l);
                    int i5 = i3;
                    ep7.f(i5).k(ep7.s, new Object[0]);
                    ce7.s1(i5).k(j2, user, str2, cv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(cv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            ce7.s1(i3).I(M0, user, new qd7() { // from class: h16
                @Override // qd7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    gl.d3(new x16(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, dk3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        k42 k42Var = (k42) this.b;
        ku0 ku0Var = (ku0) this.c;
        i39 i39Var = (i39) this.d;
        TextView textView = (TextView) this.e;
        gfc gfcVar = (gfc) this.f;
        String obj = k42Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            gl.A3(k42Var);
            ku0Var.a(Boolean.FALSE);
            return;
        }
        j39 f = j39.f(this.a);
        int i2 = i39Var == null ? -1 : i39Var.a;
        i39 d = f.d(obj);
        if (d == null || d.a == i2) {
            gfcVar.a(obj);
            hdVar.dismiss();
        } else {
            gl.A3(k42Var);
            textView.setText(sc6.M0(2131752635, null));
            ku0Var.a(Boolean.TRUE);
        }
    }

    public /* synthetic */ b16(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, dk3 dk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = dk3Var;
    }
}
