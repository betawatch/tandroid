// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ekb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ fkb a;

    public ekb(fkb fkbVar) {
        this.a = fkbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        ljb ljbVar;
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        if (!fkbVar.a0 || (ljbVar = gkbVar.C0) == null || gkbVar.g0 != 0 || ljbVar.s || gkbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = gkbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        gkbVar.U1 = scaleFactor;
        gkbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        gkbVar.C0.setZoom(gkbVar.U1);
        wcd wcdVar = gkbVar.W0;
        if (wcdVar != null) {
            wcdVar.b(false, gkbVar.U1);
        }
        gkbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        if (gkbVar.C0 == null || gkbVar.g0 != 0 || gkbVar.L0) {
            return false;
        }
        fkbVar.a0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        fkb fkbVar = this.a;
        fkbVar.a0 = false;
        gkb gkbVar = fkbVar.e0;
        gkbVar.d(false);
        gkbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
