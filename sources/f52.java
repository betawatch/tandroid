// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f52 implements m7, zm5, bn5, ed, yg0 {
    public final /* synthetic */ p52 a;

    public /* synthetic */ f52(p52 p52Var) {
        this.a = p52Var;
    }

    @Override // zm5
    public final boolean a(MotionEvent motionEvent, p35 p35Var) {
        MotionEvent motionEvent2;
        p52 p52Var = this.a;
        if (p52Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-p52Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = p35Var.a(motionEvent).booleanValue();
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

    @Override // bn5
    public final void c(int i) {
        View childAt;
        p52 p52Var = this.a;
        eu euVar = p52Var.g0;
        p52Var.r0();
        if (i != 1 || p52Var.c0 || euVar.getChildCount() <= 0 || (childAt = euVar.getChildAt(0)) == null) {
            return;
        }
        View G = euVar.G(childAt);
        zc9 U = G == null ? null : euVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = p52Var.G0 == 0 ? 0 : gl.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            l16 d = p52Var.V.d();
            p52Var.a0 = ((r9f) a.j()).newCameraUpdateLatLngZoom((an5) d.b, d.c);
            euVar.A0(0, top + M, null);
        }
    }

    @Override // m7
    public final void k(int i) {
        m35 m35Var = this.a.V;
        if (m35Var != null) {
            if (i == 2) {
                m35Var.j(0);
            } else if (i == 3) {
                m35Var.j(1);
            } else if (i == 4) {
                m35Var.j(2);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.p0();
    }
}
