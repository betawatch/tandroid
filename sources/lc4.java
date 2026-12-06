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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lc4 extends db6 {
    public final nvb M;
    public final int N;
    public boolean O;
    public LinearGradient P;
    public int Q;
    public Paint R;
    public final Matrix S;
    public float T;

    public lc4(int i, nvb nvbVar, Context context) {
        super(context, nvbVar);
        this.S = new Matrix();
        this.M = nvbVar;
        this.N = i;
        qwb.X(this, i, nvbVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void e() {
        int f;
        float f2 = this.T;
        nvb nvbVar = this.M;
        int i = this.N;
        if (f2 <= 0.0f) {
            f = svb.w0(i, nvbVar);
        } else {
            f = qo2.f(this.T, svb.w0(i, nvbVar), svb.w0(svb.J6, nvbVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // db6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T > 0.0f) {
            e();
        }
        if (!this.O) {
            super.onDraw(canvas);
            return;
        }
        int i = this.N;
        nvb nvbVar = this.M;
        int w0 = svb.w0(i, nvbVar);
        if (this.P == null || this.Q != w0) {
            this.Q = w0;
            this.P = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{w0, qo2.f(0.75f, w0, svb.w0(svb.d6, nvbVar)), w0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = ul.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.S;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(to9.v(max, M, min, -M), 0.0f);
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

    @Override // db6, android.widget.TextView, android.view.View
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
