// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t22 extends rxc {
    public final int M1;
    public final ee7 N1;
    public final pt4 O1;
    public final omb P1;
    public final omb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final /* synthetic */ v22 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t22(v22 v22Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = v22Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = l8c.U6;
        o0(l8c.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        H(i);
        this.z1 = false;
        this.A1 = false;
        ee7 ee7Var = new ee7(this, eVar, this.c, j);
        this.N1 = ee7Var;
        ee7Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(xo6.M0(2131745317, null));
        je7 je7Var = ee7Var.f;
        this.o1 = je7Var;
        this.n1 = je7Var;
        this.m1.setAdapter(je7Var);
        this.m1.z1();
        bea beaVar = this.m1;
        ee7Var.p = beaVar;
        beaVar.setOnItemClickListener(new ep4(ee7Var, (byte) 12));
        lp9 onScrollListener = beaVar.getOnScrollListener();
        if (onScrollListener == null) {
            beaVar.setOnScrollListener(ee7Var.D);
        } else {
            beaVar.setOnScrollListener(new im1(ee7Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        pt4 b = ee7Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, mgf.c(-1.0f, -1));
        omb a = ee7Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, mgf.c(-1.0f, -1));
        omb c = ee7Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, mgf.c(-1.0f, -1));
        ee7Var.e();
    }

    @Override // rxc
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        int action = motionEvent.getAction();
        byte b = 0;
        ee7 ee7Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            ee7Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = cn.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof yx1) {
                boolean la = ((yx1) eVar).la();
                this.S1 = true;
                cn.h3(new fe7(this, n7Var, b), la ? 200L : 0L);
            } else {
                this.S1 = true;
                r0(true);
                n7Var.requestFocus();
                cn.g3(new b66(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ee7Var.i(true);
        }
    }

    @Override // rxc
    public final void C0(String str) {
        this.N1.j(str);
    }

    @Override // rxc
    public final void E0(int i) {
        super.E0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override // rxc
    public final void H0() {
        bea beaVar = this.m1;
        if (beaVar.getChildCount() > 0) {
            super.H0();
            return;
        }
        int paddingTop = beaVar.getVisibility() == 0 ? beaVar.getPaddingTop() - cn.M(8.0f) : 0;
        if (this.w1 != paddingTop) {
            this.w1 = paddingTop;
            E0(paddingTop);
        }
    }

    @Override // rxc, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        v22 v22Var = this.U1;
        t22 t22Var = v22Var.i;
        if (t22Var != null && !t22Var.N1.b) {
            v22Var.i = null;
        }
        super.dismiss();
    }

    @Override // i01
    public final void l0() {
        super.l0();
        int u0 = l8c.u0(l8c.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            o0(u0);
        }
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        pe7 pe7Var = this.N1.s;
        if (pe7Var != null) {
            pe7Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        ee7 ee7Var = this.N1;
        if (ee7Var.b && this.w1 == 0) {
            this.w1 = cn.M(8.0f);
        }
        super.show();
        ee7Var.b = false;
    }
}
