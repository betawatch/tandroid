// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class i1b extends n0b {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public wfe r3;
    public xh5 s3;
    public bi5 t3;

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(View view) {
        if (view instanceof uh5) {
            xh5 xh5Var = this.s3;
            if (xh5Var == null || !xh5Var.g()) {
                ((uh5) view).a(1.0f, 1.0f);
            } else if (view.getWidth() > 0) {
                ((uh5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
            }
        }
    }

    public final void K1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            J1(getChildAt(i));
        }
    }

    @Override // oo9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        xh5 xh5Var = this.s3;
        if (xh5Var == null || !xh5Var.g()) {
            super.Q0(canvas, rectF, j);
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if (b0 instanceof av5) {
                ((av5) b0).e(canvas, rectF);
            }
        }
        this.t3.a(canvas, rectF, j);
    }

    @Override // oo9, av5
    public final void a(tyb tybVar, RectF rectF) {
        xh5 xh5Var = this.s3;
        if (xh5Var == null || !xh5Var.g()) {
            super.a(tybVar, rectF);
        } else {
            tybVar.b = true;
        }
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int R = s1b.R(childAt);
            float f = 1.0f;
            if (R != 0 && messageAlphaEnter != null && messageAlphaEnter.get(R, null) != null) {
                f = messageAlphaEnter.get(R, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof v1b) {
                v1b v1bVar = (v1b) childAt;
                I1(v1bVar);
                if (v1bVar.w != f) {
                    v1bVar.w = f;
                    v1bVar.invalidate();
                }
            } else if (childAt instanceof rxa) {
                ((rxa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof nxa) {
                ((nxa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        bi5 bi5Var = this.t3;
        if (bi5Var != null) {
            bi5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bi5 bi5Var = this.t3;
        if (bi5Var == null || bi5Var.d || !bi5Var.b.g() || !(view.getLayoutParams() instanceof bp9)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        J1(view);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xh5 xh5Var = this.s3;
        if (xh5Var != null) {
            xh5Var.i();
        }
        K1();
    }

    public void I1(v1b v1bVar) {
    }
}
