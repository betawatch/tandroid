// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a2f extends vo {
    public final Paint s;
    public final ld6 w;
    public final /* synthetic */ e2f x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2f(e2f e2fVar, Context context) {
        super(context, false, false, false);
        this.x = e2fVar;
        this.s = new Paint(1);
        this.w = new ld6();
    }

    @Override // vo, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (fj6.a0) {
            rectF = nm.P;
            rectF.set(getWidth() - d(), (getHeight() - nm.M(18.0f)) / 2.0f, getWidth(), (nm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = nm.P;
            rectF.set(0.0f, (getHeight() - nm.M(18.0f)) / 2.0f, d(), (nm.M(18.0f) + getHeight()) / 2.0f);
        }
        h2f h2fVar = this.x.r;
        int i = yle.yj;
        String[] strArr = h2f.d2;
        int q1 = yle.q1(0.1175f, yle.u0(i, h2fVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        h2f h2fVar = this.x.r;
        int action = motionEvent.getAction();
        ld6 ld6Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                ld6Var.e(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = h2f.d2;
        pd6 pd6Var = new pd6(null, h2fVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
        pd6Var.d(yle.q1(0.1175f, yle.u0(yle.yj, h2fVar.K0)));
        ed6 b = pd6Var.b();
        if (fj6.a0) {
            rectF = nm.P;
            rectF.set(getWidth() - d(), (getHeight() - nm.M(18.0f)) / 2.0f, getWidth(), (nm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = nm.P;
            rectF.set(0.0f, (getHeight() - nm.M(18.0f)) / 2.0f, d(), (nm.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        ld6Var.a(pd6Var, null);
        invalidate();
        return true;
    }
}
