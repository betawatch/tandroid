// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iu5 extends TextureView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iu5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    public final void a() {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        jt9 jt9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s sVar = (s) obj;
                lnf lnfVar = sVar.U;
                if (lnfVar.u) {
                    lnfVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.N0 && (jt9Var = sVar.b0) != null && jt9Var.a == 3) {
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
            case 3:
                a();
                y40 y40Var = ((efb) obj).J0;
                if (y40Var != null) {
                    y40Var.m();
                    return;
                }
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
                rsa rsaVar = (rsa) this.b;
                setMeasuredDimension(rsaVar.g, rsaVar.h);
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
                ci4 ci4Var = ((ge8) this.b).p0;
                if (ci4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    sn0 sn0Var = ci4Var.M;
                    if (sn0Var != null) {
                        Matrix matrix2 = sn0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        sn0Var.c(matrix2);
                        ci4Var.b(false, false, false);
                        break;
                    }
                }
                break;
            default:
                super.setTransform(matrix);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                if (dm5.c) {
                    dm5.b.add(this);
                    break;
                } else {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
            default:
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
