// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class lqa extends rpa {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public gxe r3;
    public td5 s3;
    public xd5 t3;

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(View view) {
        if (view instanceof qd5) {
            td5 td5Var = this.s3;
            if (td5Var == null || !td5Var.g()) {
                ((qd5) view).a(1.0f, 1.0f);
            } else if (view.getWidth() > 0) {
                ((qd5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
            }
        }
    }

    public final void K1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            J1(getChildAt(i));
        }
    }

    @Override // kf9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        td5 td5Var = this.s3;
        if (td5Var == null || !td5Var.g()) {
            super.Q0(canvas, rectF, j);
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if (b0 instanceof lp5) {
                ((lp5) b0).e(canvas, rectF);
            }
        }
        this.t3.a(canvas, rectF, j);
    }

    @Override // kf9, lp5
    public final void a(wmb wmbVar, RectF rectF) {
        td5 td5Var = this.s3;
        if (td5Var == null || !td5Var.g()) {
            super.a(wmbVar, rectF);
        } else {
            wmbVar.b = true;
        }
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int S = uqa.S(childAt);
            float f = 1.0f;
            if (S != 0 && messageAlphaEnter != null && messageAlphaEnter.get(S, null) != null) {
                f = messageAlphaEnter.get(S, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof xqa) {
                xqa xqaVar = (xqa) childAt;
                I1(xqaVar);
                if (xqaVar.w != f) {
                    xqaVar.w = f;
                    xqaVar.invalidate();
                }
            } else if (childAt instanceof hna) {
                ((hna) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof dna) {
                ((dna) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        xd5 xd5Var = this.t3;
        if (xd5Var != null) {
            xd5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xd5 xd5Var = this.t3;
        if (xd5Var == null || xd5Var.d || !xd5Var.b.g() || !(view.getLayoutParams() instanceof wf9)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        J1(view);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        td5 td5Var = this.s3;
        if (td5Var != null) {
            td5Var.i();
        }
        K1();
    }

    public void I1(xqa xqaVar) {
    }
}
