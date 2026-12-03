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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class to7 extends FrameLayout {
    public final um a;
    public final Paint b;
    private final Path c;
    public float d;
    public final /* synthetic */ vo7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to7(vo7 vo7Var, Context context) {
        super(context);
        this.e = vo7Var;
        this.a = new um(250L, this, k63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(wtb.v0(wtb.h5, vo7Var.H0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        vo7 vo7Var = this.e;
        Integer num = vo7Var.l1;
        int intValue = num != null ? num.intValue() : wtb.v0(wtb.h5, vo7Var.H0);
        Paint paint = this.b;
        paint.setColor(intValue);
        View[] viewPages = vo7Var.h1.getViewPages();
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f2 = this.d;
                if (view instanceof uo7) {
                    uo7 uo7Var = (uo7) view;
                    f = Math.max(0.0f, uo7Var.getHeight() - uo7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f2;
                view.getVisibility();
            }
        }
        float e = this.a.e(false, this.d <= ((float) pl.m) ? 1.0f : 0.0f);
        float max = Math.max(pl.m, this.d) - (pl.m * e);
        this.d = max;
        RectF rectF = pl.P;
        rectF.set(vo7Var.s0, max, getWidth() - vo7Var.s0, pl.M(8.0f) + getHeight());
        float W1 = pl.W1(e, pl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        if (vo7Var.E != null) {
            vo7Var.E.setTranslationY(Math.max((vo7Var.b.getY() + this.d) + vo7Var.r0, vo7Var.E.getHeight() + (pl.M(56.0f) + pl.m)) - vo7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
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
        vo7 vo7Var = this.e;
        FrameLayout frameLayout = vo7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0);
            i3 = vo7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        vo7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
