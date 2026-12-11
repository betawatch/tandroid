// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sbc extends io {
    public final Paint s;
    public final ec6 w;
    public final /* synthetic */ ubc x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sbc(ubc ubcVar, Context context) {
        super(context, false, false, false);
        this.x = ubcVar;
        this.s = new Paint(1);
        this.w = new ec6();
    }

    @Override // io, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (jh6.a0) {
            rectF = am.P;
            rectF.set(getWidth() - d(), (getHeight() - am.M(18.0f)) / 2.0f, getWidth(), (am.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = am.P;
            rectF.set(0.0f, (getHeight() - am.M(18.0f)) / 2.0f, d(), (am.M(18.0f) + getHeight()) / 2.0f);
        }
        xbc xbcVar = this.x.n;
        int i = jwb.Ej;
        String[] strArr = xbc.N1;
        int r1 = jwb.r1(0.1175f, jwb.w0(i, xbcVar.H0));
        Paint paint = this.s;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        xbc xbcVar = this.x.n;
        int action = motionEvent.getAction();
        ec6 ec6Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                ec6Var.e(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = xbc.N1;
        ic6 ic6Var = new ic6(null, xbcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
        ic6Var.d(jwb.r1(0.1175f, jwb.w0(jwb.Ej, xbcVar.H0)));
        xb6 b = ic6Var.b();
        if (jh6.a0) {
            rectF = am.P;
            rectF.set(getWidth() - d(), (getHeight() - am.M(18.0f)) / 2.0f, getWidth(), (am.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = am.P;
            rectF.set(0.0f, (getHeight() - am.M(18.0f)) / 2.0f, d(), (am.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        ec6Var.a(ic6Var, null);
        invalidate();
        return true;
    }
}
