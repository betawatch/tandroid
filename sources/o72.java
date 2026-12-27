// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o72 implements o7, zv5, bw5, ve, gj0 {
    public final /* synthetic */ z72 a;

    public /* synthetic */ o72(z72 z72Var) {
        this.a = z72Var;
    }

    @Override // zv5
    public final boolean a(MotionEvent motionEvent, oc5 oc5Var) {
        MotionEvent motionEvent2;
        z72 z72Var = this.a;
        if (z72Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-z72Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = oc5Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // gj0
    public final void b() {
        z72 z72Var = this.a;
        z72Var.z0 = false;
        z72Var.y0();
    }

    @Override // bw5
    public final void c(int i) {
        View childAt;
        z72 z72Var = this.a;
        cw cwVar = z72Var.j0;
        z72Var.s0();
        if (i != 1 || z72Var.f0 || cwVar.getChildCount() <= 0 || (childAt = cwVar.getChildAt(0)) == null) {
            return;
        }
        View I = cwVar.I(childAt);
        qo9 W = I == null ? null : cwVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = z72Var.J0 == 0 ? 0 : an.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            l65 d = z72Var.b0.d();
            z72Var.d0 = ((jgg) a.j()).newCameraUpdateLatLngZoom((aw5) d.b, d.a);
            cwVar.C0(0, top + M, null);
        }
    }

    @Override // o7
    public final void l(int i) {
        lc5 lc5Var = this.a.b0;
        if (lc5Var != null) {
            if (i == 2) {
                lc5Var.j(0);
            } else if (i == 3) {
                lc5Var.j(1);
            } else if (i == 4) {
                lc5Var.j(2);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.q0();
    }
}
