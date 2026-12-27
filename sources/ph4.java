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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ph4 extends pj6 {
    public final krd P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public ph4(int i, krd krdVar, Context context) {
        super(context, krdVar);
        this.V = new Matrix();
        this.P = krdVar;
        this.Q = i;
        qsd.X(this, i, krdVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void f() {
        int f;
        float f2 = this.W;
        krd krdVar = this.P;
        int i = this.Q;
        if (f2 <= 0.0f) {
            f = ord.u0(i, krdVar);
        } else {
            f = gr2.f(this.W, ord.u0(i, krdVar), ord.u0(ord.D6, krdVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // pj6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W > 0.0f) {
            f();
        }
        if (!this.R) {
            super.onDraw(canvas);
            return;
        }
        int i = this.Q;
        krd krdVar = this.P;
        int u0 = ord.u0(i, krdVar);
        if (this.S == null || this.T != u0) {
            this.T = u0;
            this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, gr2.f(0.75f, u0, ord.u0(ord.X5, krdVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = an.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.V;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(ayb.f(max, M, min, -M), 0.0f);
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

    @Override // pj6, android.widget.TextView, android.view.View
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
