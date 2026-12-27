// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class j0b extends oza {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public kee r3;
    public vh5 s3;
    public zh5 t3;

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(View view) {
        if (view instanceof sh5) {
            vh5 vh5Var = this.s3;
            if (vh5Var == null || !vh5Var.g()) {
                ((sh5) view).a(1.0f, 1.0f);
            } else if (view.getWidth() > 0) {
                ((sh5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
            }
        }
    }

    public final void K1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            J1(getChildAt(i));
        }
    }

    @Override // pn9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        vh5 vh5Var = this.s3;
        if (vh5Var == null || !vh5Var.g()) {
            super.Q0(canvas, rectF, j);
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if (b0 instanceof yu5) {
                ((yu5) b0).e(canvas, rectF);
            }
        }
        this.t3.a(canvas, rectF, j);
    }

    @Override // pn9, yu5
    public final void a(mxb mxbVar, RectF rectF) {
        vh5 vh5Var = this.s3;
        if (vh5Var == null || !vh5Var.g()) {
            super.a(mxbVar, rectF);
        } else {
            mxbVar.b = true;
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int R = t0b.R(childAt);
            float f = 1.0f;
            if (R != 0 && messageAlphaEnter != null && messageAlphaEnter.get(R, null) != null) {
                f = messageAlphaEnter.get(R, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof w0b) {
                w0b w0bVar = (w0b) childAt;
                I1(w0bVar);
                if (w0bVar.w != f) {
                    w0bVar.w = f;
                    w0bVar.invalidate();
                }
            } else if (childAt instanceof rwa) {
                ((rwa) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof nwa) {
                ((nwa) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        zh5 zh5Var = this.t3;
        if (zh5Var != null) {
            zh5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zh5 zh5Var = this.t3;
        if (zh5Var == null || zh5Var.d || !zh5Var.b.g() || !(view.getLayoutParams() instanceof co9)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        J1(view);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vh5 vh5Var = this.s3;
        if (vh5Var != null) {
            vh5Var.i();
        }
        K1();
    }

    public void I1(w0b w0bVar) {
    }
}
