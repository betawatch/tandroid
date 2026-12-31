// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class lla extends vka {
    public TextPaint n3;
    public StaticLayout o3;
    public float p3;
    public float q3;
    public mo6 r3;
    public bb5 s3;
    public fb5 t3;

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(View view) {
        if (view instanceof ya5) {
            bb5 bb5Var = this.s3;
            if (bb5Var == null || !bb5Var.g()) {
                ((ya5) view).a(1.0f, 1.0f);
            } else if (view.getWidth() > 0) {
                ((ya5) view).a(this.s3.c.B / view.getWidth(), 1.0f);
            }
        }
    }

    public final void K1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            J1(getChildAt(i));
        }
    }

    @Override // rb9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        bb5 bb5Var = this.s3;
        if (bb5Var == null || !bb5Var.g()) {
            super.Q0(canvas, rectF, j);
            return;
        }
        int itemDecorationCount = getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            Object b0 = b0(i);
            if (b0 instanceof hm5) {
                ((hm5) b0).e(canvas, rectF);
            }
        }
        this.t3.a(canvas, rectF, j);
    }

    @Override // rb9, hm5
    public final void a(thb thbVar, RectF rectF) {
        bb5 bb5Var = this.s3;
        if (bb5Var == null || !bb5Var.g()) {
            super.a(thbVar, rectF);
        } else {
            thbVar.b = true;
        }
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SparseArray<Float> messageAlphaEnter = getMessageAlphaEnter();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            int S = tla.S(childAt);
            float f = 1.0f;
            if (S != 0 && messageAlphaEnter != null && messageAlphaEnter.get(S, null) != null) {
                f = messageAlphaEnter.get(S, Float.valueOf(1.0f)).floatValue();
            }
            if (childAt instanceof wla) {
                wla wlaVar = (wla) childAt;
                I1(wlaVar);
                if (wlaVar.w != f) {
                    wlaVar.w = f;
                    wlaVar.invalidate();
                }
            } else if (childAt instanceof qia) {
                ((qia) childAt).setEnterAnimationAlpha(f);
            } else if (childAt instanceof mia) {
                ((mia) childAt).setEnterAnimationAlpha(f);
            }
        }
        super.dispatchDraw(canvas);
        fb5 fb5Var = this.t3;
        if (fb5Var != null) {
            fb5Var.a(canvas, null, getDrawingTime());
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fb5 fb5Var = this.t3;
        if (fb5Var == null || fb5Var.d || !fb5Var.b.g() || !(view.getLayoutParams() instanceof dc9)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        J1(view);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bb5 bb5Var = this.s3;
        if (bb5Var != null) {
            bb5Var.i();
        }
        K1();
    }

    public void I1(wla wlaVar) {
    }
}
