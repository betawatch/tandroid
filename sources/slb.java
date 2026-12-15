// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class slb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ tlb a;

    public slb(tlb tlbVar) {
        this.a = tlbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        zkb zkbVar;
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        if (!tlbVar.b0 || (zkbVar = ulbVar.C0) == null || ulbVar.g0 != 0 || zkbVar.s || ulbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = ulbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        ulbVar.U1 = scaleFactor;
        ulbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        ulbVar.C0.setZoom(ulbVar.U1);
        qed qedVar = ulbVar.W0;
        if (qedVar != null) {
            qedVar.b(false, ulbVar.U1);
        }
        ulbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        if (ulbVar.C0 == null || ulbVar.g0 != 0 || ulbVar.L0) {
            return false;
        }
        tlbVar.b0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        tlb tlbVar = this.a;
        tlbVar.b0 = false;
        ulb ulbVar = tlbVar.f0;
        ulbVar.d(false);
        ulbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
