// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u72 implements o7, gw5, iw5, we, jj0 {
    public final /* synthetic */ f82 a;

    public /* synthetic */ u72(f82 f82Var) {
        this.a = f82Var;
    }

    @Override // gw5
    public final boolean a(MotionEvent motionEvent, sc5 sc5Var) {
        MotionEvent motionEvent2;
        f82 f82Var = this.a;
        if (f82Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-f82Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = sc5Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // jj0
    public final void b() {
        f82 f82Var = this.a;
        f82Var.z0 = false;
        f82Var.y0();
    }

    @Override // iw5
    public final void c(int i) {
        View childAt;
        f82 f82Var = this.a;
        ew ewVar = f82Var.j0;
        f82Var.r0();
        if (i != 1 || f82Var.f0 || ewVar.getChildCount() <= 0 || (childAt = ewVar.getChildAt(0)) == null) {
            return;
        }
        View I = ewVar.I(childAt);
        vo9 W = I == null ? null : ewVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = f82Var.J0 == 0 ? 0 : cn.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            p65 d = f82Var.b0.d();
            f82Var.d0 = ((jxe) a.j()).newCameraUpdateLatLngZoom((hw5) d.b, d.a);
            ewVar.C0(0, top + M, null);
        }
    }

    @Override // o7
    public final void h(int i) {
        pc5 pc5Var = this.a.b0;
        if (pc5Var != null) {
            if (i == 2) {
                pc5Var.j(0);
            } else if (i == 3) {
                pc5Var.j(1);
            } else if (i == 4) {
                pc5Var.j(2);
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.p0();
    }
}
