// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eq8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ gq8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq8(gq8 gq8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = gq8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gq8 gq8Var = this.d;
        gq8Var.t0.setBounds(0, vp1.h(2.0f, gq8Var.F1 + gq8Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        gq8Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        t30 t30Var = gq8Var.G1;
        if (t30Var == null || t30Var.getVisibility() != 0 || gq8Var.G1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = gq8Var.G1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = gq8Var.G1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (gq8Var.G1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            gq8 gq8Var = this.d;
            if (y < pm.M(2.0f) + (gq8Var.F1 - gq8Var.u0)) {
                gq8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        RectF rectF = pm.P;
        rectF.set(getPaddingLeft(), pm.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), Path.Direction.CW);
        canvas.clipPath(this.a);
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gq8 gq8Var = this.d;
        gq8Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        gq8Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + gq8Var.u0;
        super.onMeasure(i, i2);
        gq8Var.y0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
