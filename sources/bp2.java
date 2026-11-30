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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class bp2 extends FrameLayout {
    public final lm a;
    public float b;
    private final Path c;
    public final /* synthetic */ gp2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp2(gp2 gp2Var, Context context) {
        super(context);
        this.d = gp2Var;
        this.a = new lm(250L, this, t43.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gp2 gp2Var = this.d;
        View[] viewPages = gp2Var.n1.getViewPages();
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                ep2 ep2Var = (ep2) view;
                this.b = (ep2Var.b() * Utilities.i(1.0f - Math.abs(ep2Var.getTranslationX() / ep2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (ep2Var.getVisibility() == 0) {
                    ep2Var.c();
                }
            }
        }
        float e = this.a.e(false, this.b <= ((float) gl.m) ? 1.0f : 0.0f);
        float max = (Math.max(gl.m, this.b) - (gl.m * e)) - (gl.M(10.0f) * Math.max(gp2Var.l1.e, gp2Var.m1.e));
        this.b = max;
        RectF rectF = gl.P;
        rectF.set(gp2Var.u0, max, getWidth() - gp2Var.u0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, gp2Var.J1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
