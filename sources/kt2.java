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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kt2 extends FrameLayout {
    public final io a;
    public float b;
    private final Path c;
    public final /* synthetic */ ot2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt2(ot2 ot2Var, Context context) {
        super(context);
        this.d = ot2Var;
        this.a = new io(250L, this, k93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ot2 ot2Var = this.d;
        View[] viewPages = ot2Var.m1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                mt2 mt2Var = (mt2) view;
                this.b = (mt2Var.b() * Utilities.i(1.0f - Math.abs(mt2Var.getTranslationX() / mt2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (mt2Var.getVisibility() == 0) {
                    mt2Var.c();
                }
            }
        }
        float f = this.a.f(false, this.b <= ((float) cn.m) ? 1.0f : 0.0f);
        float max = (Math.max(cn.m, this.b) - (cn.m * f)) - (cn.M(10.0f) * Math.max(ot2Var.k1.e, ot2Var.l1.e));
        this.b = max;
        RectF rectF = cn.P;
        rectF.set(ot2Var.v0, max, getWidth() - ot2Var.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, ot2Var.I1);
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
