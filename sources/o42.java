// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o42 implements m7, yk5, al5, ed, ng0 {
    public final /* synthetic */ x42 a;

    public /* synthetic */ o42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override // yk5
    public final boolean a(MotionEvent motionEvent, x15 x15Var) {
        MotionEvent motionEvent2;
        x42 x42Var = this.a;
        if (x42Var.H != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-x42Var.H) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = x15Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // ng0
    public final void b() {
        x42 x42Var = this.a;
        x42Var.f0 = false;
        x42Var.h0();
    }

    @Override // al5
    public final void c(int i) {
        View childAt;
        x42 x42Var = this.a;
        fu fuVar = x42Var.M;
        if (i != 1 || x42Var.I || fuVar.getChildCount() <= 0 || (childAt = fuVar.getChildAt(0)) == null) {
            return;
        }
        View G = fuVar.G(childAt);
        na9 U = G == null ? null : fuVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = x42Var.p0 == 0 ? 0 : gl.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            lz5 d = x42Var.E.d();
            x42Var.G = ((w6f) a.j()).newCameraUpdateLatLngZoom((zk5) d.b, d.c);
            fuVar.z0(0, top + M, null);
        }
    }

    @Override // m7
    public final void g(int i) {
        u15 u15Var = this.a.E;
        if (u15Var != null) {
            if (i == 2) {
                u15Var.j(0);
            } else if (i == 3) {
                u15Var.j(1);
            } else if (i == 4) {
                u15Var.j(2);
            }
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        this.a.a0();
    }
}
