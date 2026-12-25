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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uh4 extends tj6 {
    public final z6c P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public uh4(int i, z6c z6cVar, Context context) {
        super(context, z6cVar);
        this.V = new Matrix();
        this.P = z6cVar;
        this.Q = i;
        f8c.X(this, i, z6cVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void e() {
        int f;
        float f2 = this.W;
        z6c z6cVar = this.P;
        int i = this.Q;
        if (f2 <= 0.0f) {
            f = d7c.u0(i, z6cVar);
        } else {
            f = mr2.f(this.W, d7c.u0(i, z6cVar), d7c.u0(d7c.D6, z6cVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // tj6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W > 0.0f) {
            e();
        }
        if (!this.R) {
            super.onDraw(canvas);
            return;
        }
        int i = this.Q;
        z6c z6cVar = this.P;
        int u0 = d7c.u0(i, z6cVar);
        if (this.S == null || this.T != u0) {
            this.T = u0;
            this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, mr2.f(0.75f, u0, d7c.u0(d7c.X5, z6cVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = cn.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.V;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(bxb.f(max, M, min, -M), 0.0f);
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

    @Override // tj6, android.widget.TextView, android.view.View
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
