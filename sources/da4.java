// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class da4 extends x76 {
    public final ave P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public da4(int i, ave aveVar, Context context) {
        super(context, aveVar);
        this.V = new Matrix();
        this.P = aveVar;
        this.Q = i;
        fwe.X(this, i, aveVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void f() {
        int f;
        float f2 = this.W;
        ave aveVar = this.P;
        int i = this.Q;
        if (f2 <= 0.0f) {
            f = eve.u0(i, aveVar);
        } else {
            f = im2.f(this.W, eve.u0(i, aveVar), eve.u0(eve.D6, aveVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // x76, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W > 0.0f) {
            f();
        }
        if (!this.R) {
            super.onDraw(canvas);
            return;
        }
        int i = this.Q;
        ave aveVar = this.P;
        int u0 = eve.u0(i, aveVar);
        if (this.S == null || this.T != u0) {
            this.T = u0;
            this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, im2.f(0.75f, u0, eve.u0(eve.X5, aveVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = pm.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.V;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(dja.v(max, M, min, -M), 0.0f);
        this.S.setLocalMatrix(matrix);
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        this.U.setShader(this.S);
        int scrollX = getScrollX();
        float f = scrollX;
        float scrollY = getScrollY();
        canvas.saveLayer(f, scrollY, getWidth() + scrollX, getHeight() + r1, null);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(f, scrollY);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        canvas.restore();
        canvas.restore();
        postInvalidateOnAnimation();
    }

    @Override // x76, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((getVisibility() != 0 || getAlpha() < 0.5f) && motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY()) != null && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }
}
