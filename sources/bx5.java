// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bx5 extends TextureView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bx5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View
    public final void invalidate() {
        by9 by9Var;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                if (!rVar.K0 && (by9Var = rVar.S) != null && by9Var.a == 3) {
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
                yya yyaVar = (yya) this.b;
                setMeasuredDimension(yyaVar.g, yyaVar.h);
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
                pj4 pj4Var = ((oh8) this.b).m0;
                if (pj4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    hn0 hn0Var = pj4Var.J;
                    if (hn0Var != null) {
                        Matrix matrix2 = hn0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        hn0Var.c(matrix2);
                        pj4Var.b(false, false, false);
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
