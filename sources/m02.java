// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m02 extends zec {
    public final int N1;
    public final r27 O1;
    public final xl4 P1;
    public final v5b Q1;
    public final v5b R1;
    public float S1;
    public boolean T1;
    public int U1;
    public final /* synthetic */ o02 V1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m02(o02 o02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.V1 = o02Var;
        this.N1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = brb.a7;
        t0(brb.v0(i, this.J0));
        this.F1 = i;
        this.E1 = i;
        I0(0.0f);
        L(i);
        this.A1 = false;
        this.B1 = false;
        r27 r27Var = new r27(this, eVar, this.c, j);
        this.O1 = r27Var;
        r27Var.B = false;
        this.q0 = (byte) 75;
        this.v1.L.setHint(nd6.M0(2131745454, null));
        v27 v27Var = r27Var.f;
        this.p1 = v27Var;
        this.o1 = v27Var;
        this.n1.setAdapter(v27Var);
        this.n1.t1();
        az9 az9Var = this.n1;
        r27Var.p = az9Var;
        az9Var.setOnItemClickListener(new mh4(r27Var, (byte) 11));
        na9 onScrollListener = az9Var.getOnScrollListener();
        if (onScrollListener == null) {
            az9Var.setOnScrollListener(r27Var.D);
        } else {
            az9Var.setOnScrollListener(new ck1(r27Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.n1.getParent()).indexOfChild(this.n1);
        xl4 b = r27Var.b();
        this.P1 = b;
        this.b.addView(b, indexOfChild, dve.c(-1.0f, -1));
        v5b a = r27Var.a();
        this.Q1 = a;
        this.b.addView(a, indexOfChild, dve.c(-1.0f, -1));
        v5b c = r27Var.c();
        this.R1 = c;
        this.b.addView(c, indexOfChild, dve.c(-1.0f, -1));
        r27Var.e();
    }

    @Override // zec
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        int action = motionEvent.getAction();
        r27 r27Var = this.O1;
        if (action == 0) {
            this.S1 = this.x1;
            r27Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.x1 - this.S1) < this.N1 && !this.T1) {
            Activity W = hm.W(getContext());
            if (W instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) W;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof zv1) {
                boolean fa = ((zv1) eVar).fa();
                this.T1 = true;
                hm.d3(new mp6((Object) this, (Object) l7Var, (byte) 16), fa ? 200L : 0L);
            } else {
                this.T1 = true;
                w0(true);
                l7Var.requestFocus();
                hm.c3(new xu5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            r27Var.i(true);
        }
    }

    @Override // zec
    public final void H0(String str) {
        this.O1.j(str);
    }

    @Override // zec
    public final void J0(int i) {
        super.J0(i);
        this.P1.setTranslationY(this.m1.getMeasuredHeight() + i);
        float f = i;
        this.Q1.setTranslationY(f);
        this.R1.setTranslationY(f);
    }

    @Override // zec
    public final void M0() {
        az9 az9Var = this.n1;
        if (az9Var.getChildCount() > 0) {
            super.M0();
            return;
        }
        int paddingTop = az9Var.getVisibility() == 0 ? az9Var.getPaddingTop() - hm.L(8.0f) : 0;
        if (this.x1 != paddingTop) {
            this.x1 = paddingTop;
            J0(paddingTop);
        }
    }

    @Override // zec, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        o02 o02Var = this.V1;
        m02 m02Var = o02Var.i;
        if (m02Var != null && !m02Var.O1.b) {
            o02Var.i = null;
        }
        super.dismiss();
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        b37 b37Var = this.O1.s;
        if (b37Var != null) {
            b37Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // my0
    public final void q0() {
        super.q0();
        int v0 = brb.v0(brb.a7, this.J0);
        if (v0 != this.U1) {
            this.U1 = v0;
            t0(v0);
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        r27 r27Var = this.O1;
        if (r27Var.b && this.x1 == 0) {
            this.x1 = hm.L(8.0f);
        }
        super.show();
        r27Var.b = false;
    }
}
