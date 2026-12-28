// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r02 extends k7f {
    public final int M1;
    public final z67 N1;
    public final kp4 O1;
    public final zab P1;
    public final zab Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final /* synthetic */ t02 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r02(t02 t02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = t02Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = aje.U6;
        p0(aje.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        F(i);
        this.z1 = false;
        this.A1 = false;
        z67 z67Var = new z67(this, eVar, this.c, j);
        this.N1 = z67Var;
        z67Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(ki6.M0(2131745320, null));
        vc vcVar = z67Var.f;
        this.o1 = vcVar;
        this.n1 = vcVar;
        this.m1.setAdapter(vcVar);
        this.m1.z1();
        sc8 sc8Var = this.m1;
        z67Var.p = sc8Var;
        sc8Var.setOnItemClickListener(new dl4(z67Var, (byte) 12));
        ag9 onScrollListener = sc8Var.getOnScrollListener();
        if (onScrollListener == null) {
            sc8Var.setOnScrollListener(z67Var.D);
        } else {
            sc8Var.setOnScrollListener(new rk1(z67Var, onScrollListener, (byte) 6));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        kp4 b = z67Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, nqh.c(-1.0f, -1));
        zab a = z67Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, nqh.c(-1.0f, -1));
        zab c = z67Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, nqh.c(-1.0f, -1));
        z67Var.e();
    }

    @Override // k7f
    public final void A0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        int action = motionEvent.getAction();
        z67 z67Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            z67Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = nm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof yv1) {
                boolean pa = ((yv1) eVar).pa();
                this.S1 = true;
                nm.i3(new vm6((Object) this, (Object) l7Var, (byte) 29), pa ? 200L : 0L);
            } else {
                this.S1 = true;
                s0(true);
                l7Var.requestFocus();
                nm.h3(new c06(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            z67Var.i(true);
        }
    }

    @Override // k7f
    public final void C0(String str) {
        this.N1.j(str);
    }

    @Override // k7f
    public final void E0(int i) {
        super.E0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override // k7f
    public final void H0() {
        sc8 sc8Var = this.m1;
        if (sc8Var.getChildCount() > 0) {
            super.H0();
            return;
        }
        int paddingTop = sc8Var.getVisibility() == 0 ? sc8Var.getPaddingTop() - nm.M(8.0f) : 0;
        if (this.w1 != paddingTop) {
            this.w1 = paddingTop;
            E0(paddingTop);
        }
    }

    @Override // k7f, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        t02 t02Var = this.U1;
        r02 r02Var = (r02) t02Var.k;
        if (r02Var != null && !r02Var.N1.b) {
            t02Var.k = null;
        }
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        int u0 = aje.u0(aje.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            p0(u0);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        j77 j77Var = this.N1.s;
        if (j77Var != null) {
            j77Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        z67 z67Var = this.N1;
        if (z67Var.b && this.w1 == 0) {
            this.w1 = nm.M(8.0f);
        }
        super.show();
        z67Var.b = false;
    }
}
