// default package

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o78 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ o78(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        yub yubVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                q78 q78Var = (q78) view;
                q78Var.g(q78Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                rvb rvbVar = (rvb) view;
                svb svbVar = rvbVar.i0;
                if (!rvbVar.e0 || (yubVar = svbVar.F0) == null || svbVar.j0 != 0 || yubVar.s || svbVar.E0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = svbVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                svbVar.X1 = scaleFactor;
                svbVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                svbVar.F0.setZoom(svbVar.X1);
                urd urdVar = svbVar.Z0;
                if (urdVar != null) {
                    urdVar.b(false, svbVar.X1);
                }
                svbVar.j0(true);
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                rvb rvbVar = (rvb) this.b;
                svb svbVar = rvbVar.i0;
                if (svbVar.F0 != null && svbVar.j0 == 0 && !svbVar.O0) {
                    rvbVar.e0 = true;
                    break;
                }
                break;
        }
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                rvb rvbVar = (rvb) this.b;
                rvbVar.e0 = false;
                svb svbVar = rvbVar.i0;
                svbVar.d(false);
                svbVar.c();
                super.onScaleEnd(scaleGestureDetector);
                break;
            default:
                super.onScaleEnd(scaleGestureDetector);
                break;
        }
    }
}
