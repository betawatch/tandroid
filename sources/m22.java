// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m22 extends xge {
    public final int M1;
    public final wd7 N1;
    public final it4 O1;
    public final hmb P1;
    public final hmb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final /* synthetic */ o22 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m22(o22 o22Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = o22Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = ord.U6;
        p0(ord.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        G(i);
        this.z1 = false;
        this.A1 = false;
        wd7 wd7Var = new wd7(this, eVar, this.c, j);
        this.N1 = wd7Var;
        wd7Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(qo6.M0(2131745320, null));
        be7 be7Var = wd7Var.f;
        this.o1 = be7Var;
        this.n1 = be7Var;
        this.m1.setAdapter(be7Var);
        this.m1.z1();
        tda tdaVar = this.m1;
        wd7Var.p = tdaVar;
        tdaVar.setOnItemClickListener(new uo4(wd7Var, (byte) 12));
        fp9 onScrollListener = tdaVar.getOnScrollListener();
        if (onScrollListener == null) {
            tdaVar.setOnScrollListener(wd7Var.D);
        } else {
            tdaVar.setOnScrollListener(new cm1(wd7Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        it4 b = wd7Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, tzg.c(-1.0f, -1));
        hmb a = wd7Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, tzg.c(-1.0f, -1));
        hmb c = wd7Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, tzg.c(-1.0f, -1));
        wd7Var.e();
    }

    @Override // xge
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        int action = motionEvent.getAction();
        byte b = 0;
        wd7 wd7Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            wd7Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = an.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof rx1) {
                boolean pa = ((rx1) eVar).pa();
                this.S1 = true;
                an.i3(new xd7(this, n7Var, b), pa ? 200L : 0L);
            } else {
                this.S1 = true;
                s0(true);
                n7Var.requestFocus();
                an.h3(new t56(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            wd7Var.i(true);
        }
    }

    @Override // xge
    public final void C0(String str) {
        this.N1.j(str);
    }

    @Override // xge
    public final void E0(int i) {
        super.E0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override // xge
    public final void H0() {
        tda tdaVar = this.m1;
        if (tdaVar.getChildCount() > 0) {
            super.H0();
            return;
        }
        int paddingTop = tdaVar.getVisibility() == 0 ? tdaVar.getPaddingTop() - an.M(8.0f) : 0;
        if (this.w1 != paddingTop) {
            this.w1 = paddingTop;
            E0(paddingTop);
        }
    }

    @Override // xge, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        o22 o22Var = this.U1;
        m22 m22Var = o22Var.i;
        if (m22Var != null && !m22Var.N1.b) {
            o22Var.i = null;
        }
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        int u0 = ord.u0(ord.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            p0(u0);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        he7 he7Var = this.N1.s;
        if (he7Var != null) {
            he7Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        wd7 wd7Var = this.N1;
        if (wd7Var.b && this.w1 == 0) {
            this.w1 = an.M(8.0f);
        }
        super.show();
        wd7Var.b = false;
    }
}
