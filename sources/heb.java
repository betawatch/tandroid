// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class heb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ ieb a;

    public heb(ieb iebVar) {
        this.a = iebVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        odb odbVar;
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        if (!iebVar.k0 || (odbVar = jebVar.C0) == null || jebVar.g0 != 0 || odbVar.s || jebVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = jebVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        jebVar.U1 = scaleFactor;
        jebVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        jebVar.C0.setZoom(jebVar.U1);
        o6d o6dVar = jebVar.W0;
        if (o6dVar != null) {
            o6dVar.b(false, jebVar.U1);
        }
        jebVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        if (jebVar.C0 == null || jebVar.g0 != 0 || jebVar.L0) {
            return false;
        }
        iebVar.k0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        ieb iebVar = this.a;
        iebVar.k0 = false;
        jeb jebVar = iebVar.o0;
        jebVar.d(false);
        jebVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
