// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qoc extends kp {
    public final Paint s;
    public final sj6 w;
    public final /* synthetic */ soc x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qoc(soc socVar, Context context) {
        super(context, false, false, false);
        this.x = socVar;
        this.s = new Paint(1);
        this.w = new sj6();
    }

    @Override // kp, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (xo6.a0) {
            rectF = cn.P;
            rectF.set(getWidth() - d(), (getHeight() - cn.M(18.0f)) / 2.0f, getWidth(), (cn.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = cn.P;
            rectF.set(0.0f, (getHeight() - cn.M(18.0f)) / 2.0f, d(), (cn.M(18.0f) + getHeight()) / 2.0f);
        }
        voc vocVar = this.x.n;
        int i = l8c.yj;
        String[] strArr = voc.Q1;
        int q1 = l8c.q1(0.1175f, l8c.u0(i, vocVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        voc vocVar = this.x.n;
        int action = motionEvent.getAction();
        sj6 sj6Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                sj6Var.e(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = voc.Q1;
        wj6 wj6Var = new wj6(null, vocVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
        wj6Var.d(l8c.q1(0.1175f, l8c.u0(l8c.yj, vocVar.K0)));
        lj6 b = wj6Var.b();
        if (xo6.a0) {
            rectF = cn.P;
            rectF.set(getWidth() - d(), (getHeight() - cn.M(18.0f)) / 2.0f, getWidth(), (cn.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = cn.P;
            rectF.set(0.0f, (getHeight() - cn.M(18.0f)) / 2.0f, d(), (cn.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        sj6Var.a(wj6Var, null);
        invalidate();
        return true;
    }
}
