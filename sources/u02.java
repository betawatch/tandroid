// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u02 extends emc {
    public final int J1;
    public final y67 K1;
    public final qo4 L1;
    public final wcb M1;
    public final wcb N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final /* synthetic */ w02 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(w02 w02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = w02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = cyb.U6;
        o0(cyb.u0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        y67 y67Var = new y67(this, eVar, this.c, j);
        this.K1 = y67Var;
        y67Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(hi6.M0(2131745398, null));
        c77 c77Var = y67Var.f;
        this.l1 = c77Var;
        this.k1 = c77Var;
        this.j1.setAdapter(c77Var);
        this.j1.y1();
        wc9 wc9Var = this.j1;
        y67Var.p = wc9Var;
        wc9Var.setOnItemClickListener(new zk4(y67Var, (byte) 11));
        ug9 onScrollListener = wc9Var.getOnScrollListener();
        if (onScrollListener == null) {
            wc9Var.setOnScrollListener(y67Var.D);
        } else {
            wc9Var.setOnScrollListener(new ok1(y67Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        qo4 b = y67Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, h3f.c(-1.0f, -1));
        wcb a = y67Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, h3f.c(-1.0f, -1));
        wcb c = y67Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, h3f.c(-1.0f, -1));
        y67Var.e();
    }

    @Override // emc
    public final void B0(String str) {
        this.K1.j(str);
    }

    @Override // emc
    public final void D0(int i) {
        super.D0(i);
        this.L1.setTranslationY(this.i1.getMeasuredHeight() + i);
        float f = i;
        this.M1.setTranslationY(f);
        this.N1.setTranslationY(f);
    }

    @Override // emc
    public final void G0() {
        wc9 wc9Var = this.j1;
        if (wc9Var.getChildCount() > 0) {
            super.G0();
            return;
        }
        int paddingTop = wc9Var.getVisibility() == 0 ? wc9Var.getPaddingTop() - bm.M(8.0f) : 0;
        if (this.t1 != paddingTop) {
            this.t1 = paddingTop;
            D0(paddingTop);
        }
    }

    @Override // emc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        w02 w02Var = this.R1;
        u02 u02Var = w02Var.i;
        if (u02Var != null && !u02Var.K1.b) {
            w02Var.i = null;
        }
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        int u0 = cyb.u0(cyb.U6, this.H0);
        if (u0 != this.Q1) {
            this.Q1 = u0;
            o0(u0);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        i77 i77Var = this.K1.s;
        if (i77Var != null) {
            i77Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        y67 y67Var = this.K1;
        if (y67Var.b && this.t1 == 0) {
            this.t1 = bm.M(8.0f);
        }
        super.show();
        y67Var.b = false;
    }

    @Override // emc
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        int action = motionEvent.getAction();
        y67 y67Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            y67Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof gw1) {
                boolean ba = ((gw1) eVar).ba();
                this.P1 = true;
                bm.g3(new no6((Object) this, (Object) n7Var, (byte) 19), ba ? 200L : 0L);
            } else {
                this.P1 = true;
                r0(true);
                n7Var.requestFocus();
                bm.f3(new mz5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            y67Var.i(true);
        }
    }
}
