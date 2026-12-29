// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sx5 extends TextureView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View
    public final void invalidate() {
        hz9 hz9Var;
        switch (this.a) {
            case 0:
                s sVar = (s) this.b;
                iff iffVar = sVar.U;
                if (iffVar.u) {
                    iffVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.N0 && (hz9Var = sVar.b0) != null && hz9Var.a == 3) {
                    sVar.N0 = true;
                    try {
                        sVar.L0 = SystemClock.elapsedRealtimeNanos();
                        sVar.d0();
                    } finally {
                        sVar.N0 = false;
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
                jza jzaVar = (jza) this.b;
                setMeasuredDimension(jzaVar.g, jzaVar.h);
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
                mk4 mk4Var = ((cj8) this.b).p0;
                if (mk4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    yn0 yn0Var = mk4Var.M;
                    if (yn0Var != null) {
                        Matrix matrix2 = yn0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        yn0Var.c(matrix2);
                        mk4Var.b(false, false, false);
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
