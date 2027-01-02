// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k16 implements xj3, te {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k16(k51 k51Var, mv0 mv0Var, int i, o29 o29Var, TextView textView, xjf xjfVar) {
        this.b = k51Var;
        this.c = mv0Var;
        this.a = i;
        this.d = o29Var;
        this.e = textView;
        this.f = xjfVar;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        k51 k51Var = (k51) this.b;
        mv0 mv0Var = (mv0) this.c;
        o29 o29Var = (o29) this.d;
        TextView textView = (TextView) this.e;
        xjf xjfVar = (xjf) this.f;
        String obj = k51Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            pm.E3(k51Var);
            mv0Var.a(Boolean.FALSE);
            return;
        }
        p29 f = p29.f(this.a);
        int i2 = o29Var == null ? -1 : o29Var.a;
        o29 d = f.d(obj);
        if (d == null || d.a == i2) {
            xjfVar.a(obj);
            bfVar.dismiss();
        } else {
            pm.E3(k51Var);
            textView.setText(md6.M0(2131752605, null));
            mv0Var.a(Boolean.TRUE);
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        klb klbVar;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final w8d w8dVar = (w8d) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final dk3 dk3Var2 = (dk3) this.f;
        String str3 = LaunchActivity.I1;
        final long j = ((gg7) arrayList.get(0)).a;
        final jlb O0 = rd7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 == null || (!O0.creator && ((klbVar = O0.admin_rights) == null || !klbVar.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = md6.M0(2131754456, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(md6.a0("AddMembersAlertNamesText", null, 2131754392, hif.r(w8dVar), O0 == null ? "" : O0.title));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.j(md6.M0(2131754456, null), new te() { // from class: w16
                @Override // te
                public final void r(bf bfVar2, int i4) {
                    String str4 = LaunchActivity.I1;
                    Bundle m = sr2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    ku1 ku1Var = new ku1(m);
                    int i5 = i3;
                    jq7.f(i5).k(jq7.s, new Object[0]);
                    rd7.w1(i5).k(j2, w8dVar, str2, ku1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(ku1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            rd7.w1(i3).I(O0, w8dVar, new fd7() { // from class: v16
                @Override // fd7
                public final void a(boolean z3, klb klbVar2, String str4) {
                    String str5 = LaunchActivity.I1;
                    pm.h3(new f26(LaunchActivity.this, str, klbVar2, z3, str2, i3, O0, dk3Var2, w8dVar, j, str4));
                }
            });
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    public /* synthetic */ k16(LaunchActivity launchActivity, int i, w8d w8dVar, String str, String str2, dk3 dk3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = w8dVar;
        this.d = str;
        this.e = str2;
        this.f = dk3Var;
    }
}
