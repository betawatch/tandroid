// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lub extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ mub a;

    public lub(mub mubVar) {
        this.a = mubVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        stb stbVar;
        mub mubVar = this.a;
        nub nubVar = mubVar.i0;
        if (!mubVar.e0 || (stbVar = nubVar.F0) == null || nubVar.j0 != 0 || stbVar.s || nubVar.E0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = nubVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        nubVar.X1 = scaleFactor;
        nubVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        nubVar.F0.setZoom(nubVar.X1);
        l9f l9fVar = nubVar.Z0;
        if (l9fVar != null) {
            l9fVar.b(false, nubVar.X1);
        }
        nubVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        mub mubVar = this.a;
        nub nubVar = mubVar.i0;
        if (nubVar.F0 == null || nubVar.j0 != 0 || nubVar.O0) {
            return false;
        }
        mubVar.e0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        mub mubVar = this.a;
        mubVar.e0 = false;
        nub nubVar = mubVar.i0;
        nubVar.d(false);
        nubVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
