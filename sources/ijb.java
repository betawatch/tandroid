// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ijb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ jjb a;

    public ijb(jjb jjbVar) {
        this.a = jjbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        pib pibVar;
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        if (!jjbVar.a0 || (pibVar = kjbVar.C0) == null || kjbVar.g0 != 0 || pibVar.s || kjbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = kjbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        kjbVar.U1 = scaleFactor;
        kjbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        kjbVar.C0.setZoom(kjbVar.U1);
        dcd dcdVar = kjbVar.W0;
        if (dcdVar != null) {
            dcdVar.b(false, kjbVar.U1);
        }
        kjbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        if (kjbVar.C0 == null || kjbVar.g0 != 0 || kjbVar.L0) {
            return false;
        }
        jjbVar.a0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        jjb jjbVar = this.a;
        jjbVar.a0 = false;
        kjb kjbVar = jjbVar.e0;
        kjbVar.d(false);
        kjbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
