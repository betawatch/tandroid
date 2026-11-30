// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ofb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ pfb a;

    public ofb(pfb pfbVar) {
        this.a = pfbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        veb vebVar;
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        if (!pfbVar.q0 || (vebVar = qfbVar.C0) == null || qfbVar.g0 != 0 || vebVar.s || qfbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = qfbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        qfbVar.U1 = scaleFactor;
        qfbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        qfbVar.C0.setZoom(qfbVar.U1);
        g8d g8dVar = qfbVar.W0;
        if (g8dVar != null) {
            g8dVar.b(false, qfbVar.U1);
        }
        qfbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        if (qfbVar.C0 == null || qfbVar.g0 != 0 || qfbVar.L0) {
            return false;
        }
        pfbVar.q0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        pfb pfbVar = this.a;
        pfbVar.q0 = false;
        qfb qfbVar = pfbVar.u0;
        qfbVar.d(false);
        qfbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
