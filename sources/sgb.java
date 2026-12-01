// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class sgb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ tgb a;

    public sgb(tgb tgbVar) {
        this.a = tgbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        zfb zfbVar;
        tgb tgbVar = this.a;
        ugb ugbVar = tgbVar.u0;
        if (!tgbVar.q0 || (zfbVar = ugbVar.C0) == null || ugbVar.g0 != 0 || zfbVar.s || ugbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = ugbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        ugbVar.U1 = scaleFactor;
        ugbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        ugbVar.C0.setZoom(ugbVar.U1);
        j9d j9dVar = ugbVar.W0;
        if (j9dVar != null) {
            j9dVar.b(false, ugbVar.U1);
        }
        ugbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        tgb tgbVar = this.a;
        ugb ugbVar = tgbVar.u0;
        if (ugbVar.C0 == null || ugbVar.g0 != 0 || ugbVar.L0) {
            return false;
        }
        tgbVar.q0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        tgb tgbVar = this.a;
        tgbVar.q0 = false;
        ugb ugbVar = tgbVar.u0;
        ugbVar.d(false);
        ugbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
