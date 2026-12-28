// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p52 implements m7, mq5, oq5, re, ni0 {
    public final /* synthetic */ a62 a;

    public /* synthetic */ p52(a62 a62Var) {
        this.a = a62Var;
    }

    @Override // mq5
    public final boolean a(MotionEvent motionEvent, m85 m85Var) {
        MotionEvent motionEvent2;
        a62 a62Var = this.a;
        if (a62Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-a62Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = m85Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // ni0
    public final void b() {
        a62 a62Var = this.a;
        a62Var.z0 = false;
        a62Var.y0();
    }

    @Override // oq5
    public final void c(int i) {
        View childAt;
        a62 a62Var = this.a;
        ov ovVar = a62Var.j0;
        a62Var.s0();
        if (i != 1 || a62Var.f0 || ovVar.getChildCount() <= 0 || (childAt = ovVar.getChildAt(0)) == null) {
            return;
        }
        View I = ovVar.I(childAt);
        kg9 W = I == null ? null : ovVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = a62Var.J0 == 0 ? 0 : nm.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            l25 d = a62Var.b0.d();
            a62Var.d0 = ((q7i) a.j()).newCameraUpdateLatLngZoom((nq5) d.b, d.a);
            ovVar.C0(0, top + M, null);
        }
    }

    @Override // m7
    public final void h(int i) {
        j85 j85Var = this.a.b0;
        if (j85Var != null) {
            if (i == 2) {
                j85Var.j(0);
            } else if (i == 3) {
                j85Var.j(1);
            } else if (i == 4) {
                j85Var.j(2);
            }
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.q0();
    }
}
