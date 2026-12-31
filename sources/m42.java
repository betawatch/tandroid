// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m42 implements o7, in5, kn5, te, hi0 {
    public final /* synthetic */ x42 a;

    public /* synthetic */ m42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override // in5
    public final boolean a(MotionEvent motionEvent, s55 s55Var) {
        MotionEvent motionEvent2;
        x42 x42Var = this.a;
        if (x42Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-x42Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = s55Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // hi0
    public final void b() {
        x42 x42Var = this.a;
        x42Var.z0 = false;
        x42Var.x0();
    }

    @Override // kn5
    public final void c(int i) {
        View childAt;
        x42 x42Var = this.a;
        pv pvVar = x42Var.j0;
        x42Var.r0();
        if (i != 1 || x42Var.f0 || pvVar.getChildCount() <= 0 || (childAt = pvVar.getChildAt(0)) == null) {
            return;
        }
        View I = pvVar.I(childAt);
        rc9 W = I == null ? null : pvVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = x42Var.J0 == 0 ? 0 : pm.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            wz4 d = x42Var.b0.d();
            x42Var.d0 = ((wii) a.j()).newCameraUpdateLatLngZoom((jn5) d.b, d.a);
            pvVar.C0(0, top + M, null);
        }
    }

    @Override // o7
    public final void l(int i) {
        p55 p55Var = this.a.b0;
        if (p55Var != null) {
            if (i == 2) {
                p55Var.j(0);
            } else if (i == 3) {
                p55Var.j(1);
            } else if (i == 4) {
                p55Var.j(2);
            }
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.p0();
    }
}
