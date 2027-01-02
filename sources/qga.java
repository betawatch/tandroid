// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qga extends dga {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public hm6 r3;
    public f95 s3;
    public j95 t3;

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(View view) {
        if (view instanceof c95) {
            f95 f95Var = this.s3;
            if (f95Var == null || !f95Var.g()) {
                ((c95) view).a(1.0f, 1.0f);
            } else if (view.getWidth() > 0) {
                ((c95) view).a(this.s3.c.B / view.getWidth(), 1.0f);
            }
        }
    }

    public final void K1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            J1(getChildAt(i));
        }
    }

    @Override // a89
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        f95 f95Var = this.s3;
        if (f95Var == null || !f95Var.g()) {
            super.Q0(canvas, rectF, j);
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if (b0 instanceof jk5) {
                ((jk5) b0).e(canvas, rectF);
            }
        }
        this.t3.a(canvas, rectF, j);
    }

    @Override // a89, jk5
    public final void b(lcb lcbVar, RectF rectF) {
        f95 f95Var = this.s3;
        if (f95Var == null || !f95Var.g()) {
            super.b(lcbVar, rectF);
        } else {
            lcbVar.b = true;
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int S = yga.S(childAt);
            float f = 1.0f;
            if (S != 0 && messageAlphaEnter != null && messageAlphaEnter.get(S, null) != null) {
                f = messageAlphaEnter.get(S, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof bha) {
                bha bhaVar = (bha) childAt;
                I1(bhaVar);
                if (bhaVar.w != f) {
                    bhaVar.w = f;
                    bhaVar.invalidate();
                }
            } else if (childAt instanceof aea) {
                ((aea) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof wda) {
                ((wda) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        j95 j95Var = this.t3;
        if (j95Var != null) {
            j95Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j95 j95Var = this.t3;
        if (j95Var == null || j95Var.d || !j95Var.b.g() || !(view.getLayoutParams() instanceof l89)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        J1(view);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f95 f95Var = this.s3;
        if (f95Var != null) {
            f95Var.i();
        }
        K1();
    }

    public void I1(bha bhaVar) {
    }
}
