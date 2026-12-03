// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lhb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ mhb a;

    public lhb(mhb mhbVar) {
        this.a = mhbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        sgb sgbVar;
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        if (!mhbVar.u0 || (sgbVar = nhbVar.C0) == null || nhbVar.g0 != 0 || sgbVar.s || nhbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = nhbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        nhbVar.U1 = scaleFactor;
        nhbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        nhbVar.C0.setZoom(nhbVar.U1);
        iad iadVar = nhbVar.W0;
        if (iadVar != null) {
            iadVar.b(false, nhbVar.U1);
        }
        nhbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        if (nhbVar.C0 == null || nhbVar.g0 != 0 || nhbVar.L0) {
            return false;
        }
        mhbVar.u0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        mhb mhbVar = this.a;
        mhbVar.u0 = false;
        nhb nhbVar = mhbVar.y0;
        nhbVar.d(false);
        nhbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
