// default package

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mu7 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ mu7(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        k8b k8bVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ou7 ou7Var = (ou7) view;
                ou7Var.g(ou7Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                d9b d9bVar = (d9b) view;
                e9b e9bVar = d9bVar.i0;
                if (!d9bVar.e0 || (k8bVar = e9bVar.F0) == null || e9bVar.j0 != 0 || k8bVar.s || e9bVar.E0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = e9bVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                e9bVar.X1 = scaleFactor;
                e9bVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                e9bVar.F0.setZoom(e9bVar.X1);
                qcg qcgVar = e9bVar.Z0;
                if (qcgVar != null) {
                    qcgVar.b(false, e9bVar.X1);
                }
                e9bVar.j0(true);
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                d9b d9bVar = (d9b) this.b;
                e9b e9bVar = d9bVar.i0;
                if (e9bVar.F0 != null && e9bVar.j0 == 0 && !e9bVar.O0) {
                    d9bVar.e0 = true;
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
                d9b d9bVar = (d9b) this.b;
                d9bVar.e0 = false;
                e9b e9bVar = d9bVar.i0;
                e9bVar.d(false);
                e9bVar.c();
                super.onScaleEnd(scaleGestureDetector);
                break;
            default:
                super.onScaleEnd(scaleGestureDetector);
                break;
        }
    }
}
