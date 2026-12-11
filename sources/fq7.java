// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fq7 extends FrameLayout {
    public final fn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ hq7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq7(hq7 hq7Var, Context context) {
        super(context);
        this.e = hq7Var;
        this.a = new fn(250L, this, r63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(jwb.w0(jwb.h5, hq7Var.H0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        hq7 hq7Var = this.e;
        Integer num = hq7Var.l1;
        int intValue = num != null ? num.intValue() : jwb.w0(jwb.h5, hq7Var.H0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = hq7Var.h1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof gq7) {
                    gq7 gq7Var = (gq7) view;
                    f = Math.max(0.0f, gq7Var.getHeight() - gq7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) am.m) ? 1.0f : 0.0f);
        float max = Math.max(am.m, this.d) - (am.m * e);
        this.d = max;
        RectF rectF = am.P;
        rectF.set(hq7Var.s0, max, getWidth() - hq7Var.s0, am.M(8.0f) + getHeight());
        float X1 = am.X1(e, am.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (hq7Var.E != null) {
            hq7Var.E.setTranslationY(Math.max((hq7Var.b.getY() + this.d) + hq7Var.r0, hq7Var.E.getHeight() + (am.M(56.0f) + am.m)) - hq7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.d) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        hq7 hq7Var = this.e;
        FrameLayout frameLayout = hq7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = hq7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        hq7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
