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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dd4 extends fd6 {
    public final yxb M;
    public final int N;
    public boolean O;
    public LinearGradient P;
    public int Q;
    public Paint R;
    public final Matrix S;
    public float T;

    public dd4(int i, yxb yxbVar, Context context) {
        super(context, yxbVar);
        this.S = new Matrix();
        this.M = yxbVar;
        this.N = i;
        ezb.X(this, i, yxbVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void e() {
        int f;
        float f2 = this.T;
        yxb yxbVar = this.M;
        int i = this.N;
        if (f2 <= 0.0f) {
            f = cyb.u0(i, yxbVar);
        } else {
            f = hp2.f(this.T, cyb.u0(i, yxbVar), cyb.u0(cyb.D6, yxbVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // fd6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T > 0.0f) {
            e();
        }
        if (!this.O) {
            super.onDraw(canvas);
            return;
        }
        int i = this.N;
        yxb yxbVar = this.M;
        int u0 = cyb.u0(i, yxbVar);
        if (this.P == null || this.Q != u0) {
            this.Q = u0;
            this.P = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, hp2.f(0.75f, u0, cyb.u0(cyb.X5, yxbVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = bm.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.S;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(ps9.u(max, M, min, -M), 0.0f);
        this.P.setLocalMatrix(matrix);
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        this.R.setShader(this.P);
        int scrollX = getScrollX();
        float f = scrollX;
        float scrollY = getScrollY();
        canvas.saveLayer(f, scrollY, getWidth() + scrollX, getHeight() + r1, null);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(f, scrollY);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.R);
        canvas.restore();
        canvas.restore();
        postInvalidateOnAnimation();
    }

    @Override // fd6, android.widget.TextView, android.view.View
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
