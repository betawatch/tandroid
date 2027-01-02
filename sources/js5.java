// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class js5 extends TextureView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ js5(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    public final void a() {
        if (fk5.c) {
            fk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        ap9 ap9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s sVar = (s) obj;
                knf knfVar = sVar.U;
                if (knfVar.u) {
                    knfVar.invalidateSelf();
                }
                sVar.V();
                sVar.D(false);
                if (!sVar.N0 && (ap9Var = sVar.b0) != null && ap9Var.a == 3) {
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
                x40 x40Var = ((v9b) obj).J0;
                if (x40Var != null) {
                    x40Var.m();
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
                vna vnaVar = (vna) this.b;
                setMeasuredDimension(vnaVar.g, vnaVar.h);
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
                jg4 jg4Var = ((ob8) this.b).p0;
                if (jg4Var != null) {
                    int width = getWidth();
                    int height = getHeight();
                    pn0 pn0Var = jg4Var.M;
                    if (pn0Var != null) {
                        Matrix matrix2 = pn0Var.v;
                        matrix.invert(matrix2);
                        float f = width;
                        float f2 = height;
                        matrix2.preScale(f, f2);
                        matrix2.postScale(1.0f / f, 1.0f / f2);
                        pn0Var.c(matrix2);
                        jg4Var.b(false, false, false);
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
                if (fk5.c) {
                    fk5.b.add(this);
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
