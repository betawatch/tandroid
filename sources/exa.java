// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class exa extends nz0 implements fq7 {
    public final FrameLayout R1;
    public jgf S1;
    public boolean T1;

    public exa(Context context, ave aveVar) {
        super(context, (e) null, false, false, aveVar);
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k09(this, (byte) 16));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        int i2 = eve.X5;
        q0(i2);
        G(i2);
        this.n1.setTitle(md6.M0(2131744568, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        x76 x76Var = new x76(context, aveVar);
        frameLayout.setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        x76Var.setTextSize(1, 12.0f);
        fwe.X(x76Var, eve.v6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setText(pm.S2(md6.M0(2131744381, null), -1, 0, new kqa((Object) this, (byte) 11), null));
        x76Var.setGravity(17);
        x76Var.setMaxWidth(yh5.a(x76Var.getText(), x76Var.getPaint()));
        frameLayout.addView(x76Var, f2i.e(-2, -1, 17));
        fwe.h(eve.b5, aveVar, frameLayout);
        this.b.addView(new gk4(getContext()), f2i.c(-1.0f, -1));
        jgf jgfVar = this.S1;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
    }

    @Override // ny0
    public final void C() {
        super.C();
        jq7.f(this.a).n(this, jq7.B3);
        jq7.f(this.a).n(this, jq7.E3);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new uk8(this, (byte) 29), this.K0);
        this.S1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131744568, null);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        if ((i == jq7.B3 || i == jq7.E3) && (jgfVar = this.S1) != null) {
            jgfVar.O(true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        pr1 pr1Var;
        long j = nva.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof ku1) {
            ku1 ku1Var = (ku1) R;
            if (ku1Var.g8() && (pr1Var = ku1Var.e0) != null) {
                pr1Var.W();
            }
        }
        super.show();
        jq7.f(this.a).b(this, jq7.B3);
        jq7.f(this.a).b(this, jq7.E3);
    }
}
