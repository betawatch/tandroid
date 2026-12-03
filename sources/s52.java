// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s52 implements m7, tn5, vn5, md, lh0 {
    public final /* synthetic */ c62 a;

    public /* synthetic */ s52(c62 c62Var) {
        this.a = c62Var;
    }

    @Override // tn5
    public final boolean a(MotionEvent motionEvent, j45 j45Var) {
        MotionEvent motionEvent2;
        c62 c62Var = this.a;
        if (c62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-c62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = j45Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // lh0
    public final void b() {
        c62 c62Var = this.a;
        c62Var.w0 = false;
        c62Var.x0();
    }

    @Override // vn5
    public final void c(int i) {
        View childAt;
        c62 c62Var = this.a;
        ru ruVar = c62Var.g0;
        c62Var.r0();
        if (i != 1 || c62Var.c0 || ruVar.getChildCount() <= 0 || (childAt = ruVar.getChildAt(0)) == null) {
            return;
        }
        View G = ruVar.G(childAt);
        od9 U = G == null ? null : ruVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = c62Var.G0 == 0 ? 0 : ol.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            f26 d = c62Var.V.d();
            c62Var.a0 = ((qaf) a.j()).newCameraUpdateLatLngZoom((un5) d.b, d.c);
            ruVar.A0(0, top + M, null);
        }
    }

    @Override // m7
    public final void k(int i) {
        g45 g45Var = this.a.V;
        if (g45Var != null) {
            if (i == 2) {
                g45Var.j(0);
            } else if (i == 3) {
                g45Var.j(1);
            } else if (i == 4) {
                g45Var.j(2);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.p0();
    }
}
