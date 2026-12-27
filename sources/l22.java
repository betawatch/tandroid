// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l22 extends lfe {
    public final int M1;
    public final id7 N1;
    public final ht4 O1;
    public final ilb P1;
    public final ilb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final /* synthetic */ n22 U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l22(n22 n22Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = n22Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = fqd.U6;
        p0(fqd.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        G(i);
        this.z1 = false;
        this.A1 = false;
        id7 id7Var = new id7(this, eVar, this.c, j);
        this.N1 = id7Var;
        id7Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(oo6.M0(2131745320, null));
        nd7 nd7Var = id7Var.f;
        this.o1 = nd7Var;
        this.n1 = nd7Var;
        this.m1.setAdapter(nd7Var);
        this.m1.z1();
        uca ucaVar = this.m1;
        id7Var.p = ucaVar;
        ucaVar.setOnItemClickListener(new to4(id7Var, (byte) 12));
        go9 onScrollListener = ucaVar.getOnScrollListener();
        if (onScrollListener == null) {
            ucaVar.setOnScrollListener(id7Var.D);
        } else {
            ucaVar.setOnScrollListener(new bm1(id7Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        ht4 b = id7Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, hyg.c(-1.0f, -1));
        ilb a = id7Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, hyg.c(-1.0f, -1));
        ilb c = id7Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, hyg.c(-1.0f, -1));
        id7Var.e();
    }

    @Override // lfe
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        int action = motionEvent.getAction();
        id7 id7Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            id7Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = an.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof qx1) {
                boolean pa = ((qx1) eVar).pa();
                this.S1 = true;
                an.i3(new bt6((Object) this, (Object) n7Var, (byte) 29), pa ? 200L : 0L);
            } else {
                this.S1 = true;
                s0(true);
                n7Var.requestFocus();
                an.h3(new r56(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            id7Var.i(true);
        }
    }

    @Override // lfe
    public final void C0(String str) {
        this.N1.j(str);
    }

    @Override // lfe
    public final void E0(int i) {
        super.E0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override // lfe
    public final void H0() {
        uca ucaVar = this.m1;
        if (ucaVar.getChildCount() > 0) {
            super.H0();
            return;
        }
        int paddingTop = ucaVar.getVisibility() == 0 ? ucaVar.getPaddingTop() - an.M(8.0f) : 0;
        if (this.w1 != paddingTop) {
            this.w1 = paddingTop;
            E0(paddingTop);
        }
    }

    @Override // lfe, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        n22 n22Var = this.U1;
        l22 l22Var = n22Var.i;
        if (l22Var != null && !l22Var.N1.b) {
            n22Var.i = null;
        }
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        int u0 = fqd.u0(fqd.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            p0(u0);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        td7 td7Var = this.N1.s;
        if (td7Var != null) {
            td7Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        id7 id7Var = this.N1;
        if (id7Var.b && this.w1 == 0) {
            this.w1 = an.M(8.0f);
        }
        super.show();
        id7Var.b = false;
    }
}
