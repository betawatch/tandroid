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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fo2 extends FrameLayout {
    public final un a;
    public float b;
    private final Path c;
    public final /* synthetic */ jo2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo2(jo2 jo2Var, Context context) {
        super(context);
        this.d = jo2Var;
        this.a = new un(250L, this, q33.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jo2 jo2Var = this.d;
        View[] viewPages = jo2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                ho2 ho2Var = (ho2) view;
                this.b = (ho2Var.b() * Utilities.i(1.0f - Math.abs(ho2Var.getTranslationX() / ho2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (ho2Var.getVisibility() == 0) {
                    ho2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) pm.m) ? 1.0f : 0.0f);
        float max = (Math.max(pm.m, this.b) - (pm.m * f)) - (pm.M(10.0f) * Math.max(jo2Var.k1.e, jo2Var.l1.e));
        this.b = max;
        RectF rectF = pm.P;
        rectF.set(jo2Var.v0, max, getWidth() - jo2Var.v0, pm.M(8.0f) + getHeight());
        float Y1 = pm.Y1(f, pm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, jo2Var.I1);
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
