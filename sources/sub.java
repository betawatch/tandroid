// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class sub extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ tub a;

    public sub(tub tubVar) {
        this.a = tubVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        ztb ztbVar;
        tub tubVar = this.a;
        uub uubVar = tubVar.i0;
        if (!tubVar.e0 || (ztbVar = uubVar.F0) == null || uubVar.j0 != 0 || ztbVar.s || uubVar.E0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = uubVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        uubVar.X1 = scaleFactor;
        uubVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        uubVar.F0.setZoom(uubVar.X1);
        lqd lqdVar = uubVar.Z0;
        if (lqdVar != null) {
            lqdVar.b(false, uubVar.X1);
        }
        uubVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        tub tubVar = this.a;
        uub uubVar = tubVar.i0;
        if (uubVar.F0 == null || uubVar.j0 != 0 || uubVar.O0) {
            return false;
        }
        tubVar.e0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        tub tubVar = this.a;
        tubVar.e0 = false;
        uub uubVar = tubVar.i0;
        uubVar.d(false);
        uubVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
