// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bp2 extends FrameLayout {
    public final un a;
    public float b;
    private final Path c;
    public final /* synthetic */ fp2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp2(fp2 fp2Var, Context context) {
        super(context);
        this.d = fp2Var;
        this.a = new un(250L, this, t43.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fp2 fp2Var = this.d;
        View[] viewPages = fp2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                dp2 dp2Var = (dp2) view;
                this.b = (dp2Var.b() * Utilities.i(1.0f - Math.abs(dp2Var.getTranslationX() / dp2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (dp2Var.getVisibility() == 0) {
                    dp2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) pm.m) ? 1.0f : 0.0f);
        float max = (Math.max(pm.m, this.b) - (pm.m * f)) - (pm.M(10.0f) * Math.max(fp2Var.k1.e, fp2Var.l1.e));
        this.b = max;
        RectF rectF = pm.P;
        rectF.set(fp2Var.v0, max, getWidth() - fp2Var.v0, pm.M(8.0f) + getHeight());
        float Y1 = pm.Y1(f, pm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, fp2Var.I1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.d.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
