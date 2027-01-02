// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dpe extends nz0 implements fq7 {
    public final wk R1;
    public final fg2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public jgf W1;

    public dpe(Context context, ave aveVar, wk wkVar, Runnable runnable) {
        super(context, (e) null, false, false, aveVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k09(this, (byte) 22));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        p0(eve.u0(eve.b5, aveVar));
        this.R1 = wkVar;
        fg2 fg2Var = new fg2(context, aveVar, (byte) 7);
        this.S1 = fg2Var;
        ((TextView) fg2Var.c).setText(md6.a0(null, null, 2131743394, wk.j(wkVar.b - nva.v(this.a, true).p().b, xk.b).d()));
        ((TextView) fg2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        e61 e61Var = new e61(this.K0, getContext(), true);
        e61Var.setRoundRadius(24);
        frameLayout.addView(e61Var, f2i.t(-1, 48, 17, 20, 24, 20, 20));
        e61Var.i(md6.M0(2131751964, null), false, true);
        e61Var.setOnClickListener(new baa(this, (byte) 24));
        jgf jgfVar = this.W1;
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
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new kxa(this, (byte) 6), this.K0);
        this.W1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        fg2 fg2Var = this.S1;
        if (fg2Var == null) {
            return null;
        }
        return ((TextView) fg2Var.c).getText();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == jq7.B3 || i == jq7.E3) {
            jgf jgfVar = this.W1;
            if (jgfVar != null) {
                jgfVar.O(true);
            }
            wk p = nva.v(this.a, true).p();
            TextView textView = (TextView) this.S1.c;
            wk wkVar = this.R1;
            textView.setText(md6.a0(null, null, 2131743394, wk.j(wkVar.b - p.b, xk.b).d()));
            kz0 kz0Var = this.n1;
            if (kz0Var != null) {
                kz0Var.setTitle(F0());
            }
            if (p.b < wkVar.b || (runnable = this.U1) == null) {
                return;
            }
            runnable.run();
            this.U1 = null;
            dismiss();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        fg2 fg2Var = this.S1;
        if (fg2Var != null) {
            ((x0g) fg2Var.b).setPaused(true);
        }
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            int u0 = eve.u0(eve.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        pr1 pr1Var;
        if (nva.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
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
