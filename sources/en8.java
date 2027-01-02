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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class en8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ gn8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en8(gn8 gn8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = gn8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gn8 gn8Var = this.d;
        gn8Var.t0.setBounds(0, op1.h(2.0f, gn8Var.F1 + gn8Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        gn8Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        s30 s30Var = gn8Var.G1;
        if (s30Var == null || s30Var.getVisibility() != 0 || gn8Var.G1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = gn8Var.G1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = gn8Var.G1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (gn8Var.G1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            gn8 gn8Var = this.d;
            if (y < pm.M(2.0f) + (gn8Var.F1 - gn8Var.u0)) {
                gn8Var.dismiss();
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
        gn8 gn8Var = this.d;
        gn8Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        gn8Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + gn8Var.u0;
        super.onMeasure(i, i2);
        gn8Var.z0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
