// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p72 implements o7, bw5, dw5, ve, gj0 {
    public final /* synthetic */ a82 a;

    public /* synthetic */ p72(a82 a82Var) {
        this.a = a82Var;
    }

    @Override // bw5
    public final boolean a(MotionEvent motionEvent, pc5 pc5Var) {
        MotionEvent motionEvent2;
        a82 a82Var = this.a;
        if (a82Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-a82Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = pc5Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // gj0
    public final void b() {
        a82 a82Var = this.a;
        a82Var.z0 = false;
        a82Var.y0();
    }

    @Override // dw5
    public final void c(int i) {
        View childAt;
        a82 a82Var = this.a;
        cw cwVar = a82Var.j0;
        a82Var.s0();
        if (i != 1 || a82Var.f0 || cwVar.getChildCount() <= 0 || (childAt = cwVar.getChildAt(0)) == null) {
            return;
        }
        View I = cwVar.I(childAt);
        pp9 W = I == null ? null : cwVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = a82Var.J0 == 0 ? 0 : an.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            m65 d = a82Var.b0.d();
            a82Var.d0 = ((yhg) a.j()).newCameraUpdateLatLngZoom((cw5) d.b, d.a);
            cwVar.C0(0, top + M, null);
        }
    }

    @Override // o7
    public final void l(int i) {
        mc5 mc5Var = this.a.b0;
        if (mc5Var != null) {
            if (i == 2) {
                mc5Var.j(0);
            } else if (i == 3) {
                mc5Var.j(1);
            } else if (i == 4) {
                mc5Var.j(2);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.q0();
    }
}
