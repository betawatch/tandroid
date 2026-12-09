// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements o7, mp5, op5, vd, wh0 {
    public final /* synthetic */ l62 a;

    public /* synthetic */ b62(l62 l62Var) {
        this.a = l62Var;
    }

    @Override // mp5
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        MotionEvent motionEvent2;
        l62 l62Var = this.a;
        if (l62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-l62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = d65Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // wh0
    public final void b() {
        l62 l62Var = this.a;
        l62Var.w0 = false;
        l62Var.x0();
    }

    @Override // op5
    public final void c(int i) {
        View childAt;
        l62 l62Var = this.a;
        cv cvVar = l62Var.g0;
        l62Var.r0();
        if (i != 1 || l62Var.c0 || cvVar.getChildCount() <= 0 || (childAt = cvVar.getChildAt(0)) == null) {
            return;
        }
        View G = cvVar.G(childAt);
        ig9 U = G == null ? null : cvVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = l62Var.G0 == 0 ? 0 : bm.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            p05 d = l62Var.V.d();
            l62Var.a0 = ((edf) a.j()).newCameraUpdateLatLngZoom((np5) d.b, d.a);
            cvVar.A0(0, top + M, null);
        }
    }

    @Override // o7
    public final void k(int i) {
        a65 a65Var = this.a.V;
        if (a65Var != null) {
            if (i == 2) {
                a65Var.j(0);
            } else if (i == 3) {
                a65Var.j(1);
            } else if (i == 4) {
                a65Var.j(2);
            }
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.a.p0();
    }
}
