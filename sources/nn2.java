// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nn2 extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public final /* synthetic */ vn2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn2(vn2 vn2Var, Context context) {
        super(context);
        this.d = vn2Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
    }

    public final void a() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{0, this.d.l1}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(float f) {
        float M = gl.M(6.0f);
        float a = aze.a(((f - M) + (gl.M(13.0f) - (this.b.getStrokeWidth() / 2.0f))) / (getWidth() - (M * 2.0f)), 0.0f, 1.0f);
        this.c = a;
        vn2 vn2Var = this.d;
        vn2Var.z0(yn2.o(vn2Var.l1, (int) (a * 255.0f)), 1);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float M = gl.M(6.0f);
        RectF rectF = gl.P;
        float f = height - M;
        float f2 = height + M;
        rectF.set(M, f, getWidth() - M, f2);
        canvas.save();
        vn2 vn2Var = this.d;
        path = vn2Var.k1;
        path.rewind();
        path2 = vn2Var.k1;
        path2.addRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), Path.Direction.CW);
        path3 = vn2Var.k1;
        canvas.clipPath(path3);
        nz7.F1(canvas, rectF, gl.M(6.0f));
        canvas.restore();
        rectF.set(M, f, getWidth() - M, f2);
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), this.a);
        float M2 = gl.M(13.0f);
        Paint paint = this.b;
        float strokeWidth = M2 - (paint.getStrokeWidth() / 2.0f);
        float max = Math.max(M + strokeWidth, (((getWidth() - (2.0f * M)) * this.c) + M) - strokeWidth);
        canvas.drawCircle(max, height, M2, paint);
        nz7.G1(max, height, strokeWidth, yn2.o(vn2Var.l1, (int) (this.c * 255.0f)), canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                b(motionEvent.getX());
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            return true;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        b(motionEvent.getX());
        return true;
    }
}
