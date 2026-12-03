// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qu5 extends TextureView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View
    public final void invalidate() {
        su9 su9Var;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                if (!rVar.K0 && (su9Var = rVar.S) != null && su9Var.a == 3) {
                    rVar.K0 = true;
                    try {
                        rVar.I0 = SystemClock.elapsedRealtimeNanos();
                        rVar.B();
                    } finally {
                        rVar.K0 = false;
                    }
                }
                super.invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                View.MeasureSpec.getSize(i);
                super.onMeasure(i, i2);
                break;
            case 2:
                eva evaVar = (eva) this.b;
                setMeasuredDimension(evaVar.g, evaVar.h);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.TextureView
    public final void setTransform(Matrix matrix) {
        switch (this.a) {
            case 1:
                super.setTransform(matrix);
                mi4 mi4Var = ((ce8) this.b).m0;
                if (mi4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    wm0 wm0Var = mi4Var.J;
                    if (wm0Var != null) {
                        Matrix matrix2 = wm0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        wm0Var.c(matrix2);
                        mi4Var.b(false, false, false);
                        break;
                    }
                }
                break;
            default:
                super.setTransform(matrix);
                break;
        }
    }
}
