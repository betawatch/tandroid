// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jaf extends xo {
    public final Paint s;
    public final u76 w;
    public final /* synthetic */ naf x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jaf(naf nafVar, Context context) {
        super(context, false, false, false);
        this.x = nafVar;
        this.s = new Paint(1);
        this.w = new u76();
    }

    @Override // xo, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (md6.a0) {
            rectF = pm.P;
            rectF.set(getWidth() - d(), (getHeight() - pm.M(18.0f)) / 2.0f, getWidth(), (pm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = pm.P;
            rectF.set(0.0f, (getHeight() - pm.M(18.0f)) / 2.0f, d(), (pm.M(18.0f) + getHeight()) / 2.0f);
        }
        qaf qafVar = this.x.r;
        int i = eve.yj;
        String[] strArr = qaf.d2;
        int q1 = eve.q1(0.1175f, eve.u0(i, qafVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        if (this.w.h(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        qaf qafVar = this.x.r;
        int action = motionEvent.getAction();
        u76 u76Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                u76Var.f(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = qaf.d2;
        y76 y76Var = new y76(null, qafVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
        y76Var.d(eve.q1(0.1175f, eve.u0(eve.yj, qafVar.K0)));
        n76 b = y76Var.b();
        if (md6.a0) {
            rectF = pm.P;
            rectF.set(getWidth() - d(), (getHeight() - pm.M(18.0f)) / 2.0f, getWidth(), (pm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = pm.P;
            rectF.set(0.0f, (getHeight() - pm.M(18.0f)) / 2.0f, d(), (pm.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        u76Var.a(y76Var, null);
        invalidate();
        return true;
    }
}
