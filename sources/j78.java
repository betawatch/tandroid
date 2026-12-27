// default package

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j78 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ j78(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        rub rubVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                l78 l78Var = (l78) view;
                l78Var.g(l78Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                kvb kvbVar = (kvb) view;
                lvb lvbVar = kvbVar.i0;
                if (!kvbVar.e0 || (rubVar = lvbVar.F0) == null || lvbVar.j0 != 0 || rubVar.s || lvbVar.E0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = lvbVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                lvbVar.X1 = scaleFactor;
                lvbVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                lvbVar.F0.setZoom(lvbVar.X1);
                abf abfVar = lvbVar.Z0;
                if (abfVar != null) {
                    abfVar.b(false, lvbVar.X1);
                }
                lvbVar.j0(true);
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                kvb kvbVar = (kvb) this.b;
                lvb lvbVar = kvbVar.i0;
                if (lvbVar.F0 != null && lvbVar.j0 == 0 && !lvbVar.O0) {
                    kvbVar.e0 = true;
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
                kvb kvbVar = (kvb) this.b;
                kvbVar.e0 = false;
                lvb lvbVar = kvbVar.i0;
                lvbVar.d(false);
                lvbVar.c();
                super.onScaleEnd(scaleGestureDetector);
                break;
            default:
                super.onScaleEnd(scaleGestureDetector);
                break;
        }
    }
}
