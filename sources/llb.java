// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class llb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ mlb a;

    public llb(mlb mlbVar) {
        this.a = mlbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        skb skbVar;
        mlb mlbVar = this.a;
        nlb nlbVar = mlbVar.f0;
        if (!mlbVar.b0 || (skbVar = nlbVar.C0) == null || nlbVar.g0 != 0 || skbVar.s || nlbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = nlbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        nlbVar.U1 = scaleFactor;
        nlbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        nlbVar.C0.setZoom(nlbVar.U1);
        hed hedVar = nlbVar.W0;
        if (hedVar != null) {
            hedVar.b(false, nlbVar.U1);
        }
        nlbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        mlb mlbVar = this.a;
        nlb nlbVar = mlbVar.f0;
        if (nlbVar.C0 == null || nlbVar.g0 != 0 || nlbVar.L0) {
            return false;
        }
        mlbVar.b0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        mlb mlbVar = this.a;
        mlbVar.b0 = false;
        nlb nlbVar = mlbVar.f0;
        nlbVar.d(false);
        nlbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
