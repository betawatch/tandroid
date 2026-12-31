// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o36 implements dl3, te {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o36(q51 q51Var, qv0 qv0Var, int i, b69 b69Var, TextView textView, yjf yjfVar) {
        this.b = q51Var;
        this.c = qv0Var;
        this.a = i;
        this.d = b69Var;
        this.e = textView;
        this.f = yjfVar;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        q51 q51Var = (q51) this.b;
        qv0 qv0Var = (qv0) this.c;
        b69 b69Var = (b69) this.d;
        TextView textView = (TextView) this.e;
        yjf yjfVar = (yjf) this.f;
        String obj = q51Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            pm.E3(q51Var);
            qv0Var.a(Boolean.FALSE);
            return;
        }
        c69 f = c69.f(this.a);
        int i2 = b69Var == null ? -1 : b69Var.a;
        b69 d = f.d(obj);
        if (d == null || d.a == i2) {
            yjfVar.a(obj);
            bfVar.dismiss();
        } else {
            pm.E3(q51Var);
            textView.setText(rf6.M0(2131752605, null));
            qv0Var.a(Boolean.TRUE);
        }
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        jqb jqbVar;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final s8d s8dVar = (s8d) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final jl3 jl3Var2 = (jl3) this.f;
        String str3 = LaunchActivity.I1;
        final long j = ((vi7) arrayList.get(0)).a;
        final iqb O0 = gg7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 == null || (!O0.creator && ((jqbVar = O0.admin_rights) == null || !jqbVar.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = rf6.M0(2131754456, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0("AddMembersAlertNamesText", null, 2131754392, iif.r(s8dVar), O0 == null ? "" : O0.title));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.j(rf6.M0(2131754456, null), new te() { // from class: a46
                @Override // te
                public final void q(bf bfVar2, int i4) {
                    String str4 = LaunchActivity.I1;
                    Bundle m = os2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    wu1 wu1Var = new wu1(m);
                    int i5 = i3;
                    ws7.f(i5).k(ws7.s, new Object[0]);
                    gg7.w1(i5).k(j2, s8dVar, str2, wu1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(wu1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            gg7.w1(i3).I(O0, s8dVar, new uf7() { // from class: z36
                @Override // uf7
                public final void a(boolean z3, jqb jqbVar2, String str4) {
                    String str5 = LaunchActivity.I1;
                    pm.h3(new j46(LaunchActivity.this, str, jqbVar2, z3, str2, i3, O0, jl3Var2, s8dVar, j, str4));
                }
            });
        }
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public /* synthetic */ o36(LaunchActivity launchActivity, int i, s8d s8dVar, String str, String str2, jl3 jl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = s8dVar;
        this.d = str;
        this.e = str2;
        this.f = jl3Var;
    }
}
