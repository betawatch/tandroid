// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bz1 extends ejf {
    public final int M1;
    public final a27 N1;
    public final fl4 O1;
    public final r0b P1;
    public final r0b Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final /* synthetic */ dz1 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz1(dz1 dz1Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = dz1Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = eve.U6;
        p0(eve.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        G(i);
        this.z1 = false;
        this.A1 = false;
        a27 a27Var = new a27(this, eVar, this.c, j);
        this.N1 = a27Var;
        a27Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(md6.M0(2131745287, null));
        xc xcVar = a27Var.f;
        this.o1 = xcVar;
        this.n1 = xcVar;
        this.m1.setAdapter(xcVar);
        this.m1.z1();
        b78 b78Var = this.m1;
        a27Var.p = b78Var;
        b78Var.setOnItemClickListener(new ah4(a27Var, (byte) 12));
        p89 onScrollListener = b78Var.getOnScrollListener();
        if (onScrollListener == null) {
            b78Var.setOnScrollListener(a27Var.D);
        } else {
            b78Var.setOnScrollListener(new tj1(a27Var, onScrollListener, (byte) 6));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        fl4 b = a27Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, f2i.c(-1.0f, -1));
        r0b a = a27Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, f2i.c(-1.0f, -1));
        r0b c = a27Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, f2i.c(-1.0f, -1));
        a27Var.e();
    }

    @Override // ejf
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        int action = motionEvent.getAction();
        a27 a27Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            a27Var.j(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = pm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            byte b = 2;
            if (eVar instanceof ku1) {
                boolean pa = ((ku1) eVar).pa();
                this.S1 = true;
                pm.i3(new tz6(this, n7Var, b), pa ? 200L : 0L);
            } else {
                this.S1 = true;
                s0(true);
                n7Var.requestFocus();
                pm.h3(new pu5(n7Var, b));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            a27Var.j(true);
        }
    }

    @Override // ejf
    public final void C0(String str) {
        this.N1.k(str);
    }

    @Override // ejf
    public final void E0(int i) {
        super.E0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override // ejf
    public final void H0() {
        b78 b78Var = this.m1;
        if (b78Var.getChildCount() > 0) {
            super.H0();
            return;
        }
        int paddingTop = b78Var.getVisibility() == 0 ? b78Var.getPaddingTop() - pm.M(8.0f) : 0;
        if (this.w1 != paddingTop) {
            this.w1 = paddingTop;
            E0(paddingTop);
        }
    }

    @Override // ejf, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        dz1 dz1Var = this.U1;
        bz1 bz1Var = (bz1) dz1Var.k;
        if (bz1Var != null && !bz1Var.N1.b) {
            dz1Var.k = null;
        }
        super.dismiss();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        int u0 = eve.u0(eve.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            p0(u0);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        j27 j27Var = this.N1.s;
        if (j27Var != null) {
            j27Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        a27 a27Var = this.N1;
        if (a27Var.b && this.w1 == 0) {
            this.w1 = pm.M(8.0f);
        }
        super.show();
        a27Var.b = false;
    }
}
