// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o42 implements m7, cm5, em5, fd, ng0 {
    public final /* synthetic */ x42 a;

    public /* synthetic */ o42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override // cm5
    public final boolean a(MotionEvent motionEvent, s25 s25Var) {
        MotionEvent motionEvent2;
        x42 x42Var = this.a;
        if (x42Var.H != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-x42Var.H) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = s25Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // ng0
    public final void b() {
        x42 x42Var = this.a;
        x42Var.f0 = false;
        x42Var.i0();
    }

    @Override // em5
    public final void c(int i) {
        View childAt;
        x42 x42Var = this.a;
        fu fuVar = x42Var.M;
        if (i != 1 || x42Var.I || fuVar.getChildCount() <= 0 || (childAt = fuVar.getChildAt(0)) == null) {
            return;
        }
        View G = fuVar.G(childAt);
        ub9 U = G == null ? null : fuVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = x42Var.p0 == 0 ? 0 : hl.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            o06 d = x42Var.E.d();
            x42Var.G = ((o8f) a.j()).newCameraUpdateLatLngZoom((dm5) d.b, d.c);
            fuVar.z0(0, top + M, null);
        }
    }

    @Override // m7
    public final void m(int i) {
        p25 p25Var = this.a.E;
        if (p25Var != null) {
            if (i == 2) {
                p25Var.j(0);
            } else if (i == 3) {
                p25Var.j(1);
            } else if (i == 4) {
                p25Var.j(2);
            }
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        this.a.b0();
    }
}
