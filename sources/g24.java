// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g24 extends ImageView {
    public int a;
    public vl b;
    public boolean c;
    public gm d;
    public l14 e;
    public final ko5[] f;
    public float h;
    public ValueAnimator n;

    public g24(Context context) {
        super(context);
        this.f = new ko5[2];
        setScaleType(ImageView.ScaleType.CENTER);
        int i = pqb.i6;
        hf0 Y = pqb.Y(pqb.w0(null, i, false), gl.M(2.0f), gl.M(2.0f));
        jrb M = nrb.M(i);
        setBackground(Y);
        nrb.j(this, Y, null, M, null);
    }

    public final void a(uv3 uv3Var, boolean z) {
        setImageDrawable(uv3Var);
        this.c = z;
    }

    public gm getSpan() {
        return this.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (isPressed()) {
            float f = this.h;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / gl.r) / 100.0f) + f;
                this.h = min;
                this.h = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        float f2 = ((1.0f - this.h) * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.n) != null) {
                valueAnimator.removeAllListeners();
                this.n.cancel();
            }
            if (z) {
                return;
            }
            float f = this.h;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.n = ofFloat;
                ofFloat.addUpdateListener(new dz1(this, (byte) 24));
                this.n.addListener(new ln2(this, (byte) 18));
                b00.o(5.0f, this.n);
                this.n.setDuration(350L);
                this.n.start();
            }
        }
    }

    public void setSpan(gm gmVar) {
        this.d = gmVar;
    }
}
