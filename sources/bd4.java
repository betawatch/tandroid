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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bd4 extends dd6 {
    public final rxb M;
    public final int N;
    public boolean O;
    public LinearGradient P;
    public int Q;
    public Paint R;
    public final Matrix S;
    public float T;

    public bd4(int i, rxb rxbVar, Context context) {
        super(context, rxbVar);
        this.S = new Matrix();
        this.M = rxbVar;
        this.N = i;
        xyb.X(this, i, rxbVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void e() {
        int f;
        float f2 = this.T;
        rxb rxbVar = this.M;
        int i = this.N;
        if (f2 <= 0.0f) {
            f = vxb.u0(i, rxbVar);
        } else {
            f = hp2.f(this.T, vxb.u0(i, rxbVar), vxb.u0(vxb.D6, rxbVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // dd6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T > 0.0f) {
            e();
        }
        if (!this.O) {
            super.onDraw(canvas);
            return;
        }
        int i = this.N;
        rxb rxbVar = this.M;
        int u0 = vxb.u0(i, rxbVar);
        if (this.P == null || this.Q != u0) {
            this.Q = u0;
            this.P = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, hp2.f(0.75f, u0, vxb.u0(vxb.X5, rxbVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = bm.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.S;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(ms9.u(max, M, min, -M), 0.0f);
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

    @Override // dd6, android.widget.TextView, android.view.View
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
