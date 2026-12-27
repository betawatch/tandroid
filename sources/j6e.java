// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j6e extends ip {
    public final Paint s;
    public final kj6 w;
    public final /* synthetic */ l6e x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6e(l6e l6eVar, Context context) {
        super(context, false, false, false);
        this.x = l6eVar;
        this.s = new Paint(1);
        this.w = new kj6();
    }

    @Override // ip, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (oo6.a0) {
            rectF = an.P;
            rectF.set(getWidth() - d(), (getHeight() - an.M(18.0f)) / 2.0f, getWidth(), (an.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = an.P;
            rectF.set(0.0f, (getHeight() - an.M(18.0f)) / 2.0f, d(), (an.M(18.0f) + getHeight()) / 2.0f);
        }
        o6e o6eVar = this.x.n;
        int i = fqd.yj;
        String[] strArr = o6e.Q1;
        int q1 = fqd.q1(0.1175f, fqd.u0(i, o6eVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        o6e o6eVar = this.x.n;
        int action = motionEvent.getAction();
        kj6 kj6Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                kj6Var.e(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = o6e.Q1;
        oj6 oj6Var = new oj6(null, o6eVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
        oj6Var.d(fqd.q1(0.1175f, fqd.u0(fqd.yj, o6eVar.K0)));
        dj6 b = oj6Var.b();
        if (oo6.a0) {
            rectF = an.P;
            rectF.set(getWidth() - d(), (getHeight() - an.M(18.0f)) / 2.0f, getWidth(), (an.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = an.P;
            rectF.set(0.0f, (getHeight() - an.M(18.0f)) / 2.0f, d(), (an.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        kj6Var.a(oj6Var, null);
        invalidate();
        return true;
    }
}
