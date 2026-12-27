// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e36 extends TextureView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e36(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View
    public final void invalidate() {
        x5a x5aVar;
        switch (this.a) {
            case 0:
                s sVar = (s) this.b;
                mje mjeVar = sVar.T;
                if (mjeVar.u) {
                    mjeVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.M0 && (x5aVar = sVar.a0) != null && x5aVar.a == 3) {
                    sVar.M0 = true;
                    try {
                        sVar.K0 = SystemClock.elapsedRealtimeNanos();
                        sVar.d0();
                    } finally {
                        sVar.M0 = false;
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
                r7b r7bVar = (r7b) this.b;
                setMeasuredDimension(r7bVar.g, r7bVar.h);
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
                co4 co4Var = ((so8) this.b).p0;
                if (co4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    uo0 uo0Var = co4Var.M;
                    if (uo0Var != null) {
                        Matrix matrix2 = uo0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        uo0Var.c(matrix2);
                        co4Var.b(false, false, false);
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
