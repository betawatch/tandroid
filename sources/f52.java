// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f52 implements m7, an5, cn5, ed, yg0 {
    public final /* synthetic */ p52 a;

    public /* synthetic */ f52(p52 p52Var) {
        this.a = p52Var;
    }

    @Override // an5
    public final boolean a(MotionEvent motionEvent, q35 q35Var) {
        MotionEvent motionEvent2;
        p52 p52Var = this.a;
        if (p52Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-p52Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = q35Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // yg0
    public final void b() {
        p52 p52Var = this.a;
        p52Var.w0 = false;
        p52Var.x0();
    }

    @Override // cn5
    public final void c(int i) {
        View childAt;
        p52 p52Var = this.a;
        eu euVar = p52Var.g0;
        p52Var.r0();
        if (i != 1 || p52Var.c0 || euVar.getChildCount() <= 0 || (childAt = euVar.getChildAt(0)) == null) {
            return;
        }
        View G = euVar.G(childAt);
        yc9 U = G == null ? null : euVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = p52Var.G0 == 0 ? 0 : gl.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            m16 d = p52Var.V.d();
            p52Var.a0 = ((q9f) a.j()).newCameraUpdateLatLngZoom((bn5) d.b, d.c);
            euVar.A0(0, top + M, null);
        }
    }

    @Override // m7
    public final void m(int i) {
        n35 n35Var = this.a.V;
        if (n35Var != null) {
            if (i == 2) {
                n35Var.j(0);
            } else if (i == 3) {
                n35Var.j(1);
            } else if (i == 4) {
                n35Var.j(2);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.p0();
    }
}
