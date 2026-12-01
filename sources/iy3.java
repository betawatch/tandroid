// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class iy3 extends View {
    public final RectF E;
    public final RectF F;
    public float G;
    public ex3 H;
    public int I;
    public final TextPaint a;
    public final Paint b;
    public StaticLayout c;
    public float d;
    public float e;
    public StaticLayout f;
    public float h;
    public float n;
    public StaticLayout r;
    public float s;
    public float w;
    public final RectF x;
    public final RectF y;

    public iy3(Context context) {
        super(context);
        this.a = new TextPaint(1);
        this.b = new Paint(1);
        this.x = new RectF();
        this.y = new RectF();
        this.E = new RectF();
        this.F = new RectF();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawColor(-14737633);
        Paint paint = this.b;
        paint.setColor(-13224394);
        float f = this.G;
        int i = (int) f;
        RectF rectF = this.E;
        RectF rectF2 = this.y;
        RectF rectF3 = this.x;
        RectF rectF4 = i <= 0 ? rectF3 : i == 1 ? rectF2 : rectF;
        int ceil = (int) Math.ceil(f);
        RectF rectF5 = ceil <= 0 ? rectF3 : ceil == 1 ? rectF2 : rectF;
        float f2 = this.G;
        RectF rectF6 = this.F;
        gl.W1(f2 - ((int) f2), rectF4, rectF5, rectF6);
        canvas.drawRoundRect(rectF6, gl.M(20.0f), gl.M(20.0f), paint);
        StaticLayout staticLayout = this.c;
        TextPaint textPaint = this.a;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate((rectF3.left + gl.M(12.0f)) - this.e, pp1.z(rectF3.height(), this.c.getHeight(), 2.0f, rectF3.top));
            textPaint.setColor(yn2.f(Utilities.i(1.0f - Math.abs(this.G - 0.0f), 1.0f, 0.0f), -8158333, -1));
            this.c.draw(canvas);
            canvas.restore();
        }
        if (this.f != null) {
            canvas.save();
            canvas.translate((rectF2.left + gl.M(12.0f)) - this.n, pp1.z(rectF2.height(), this.f.getHeight(), 2.0f, rectF2.top));
            textPaint.setColor(yn2.f(Utilities.i(1.0f - Math.abs(this.G - 1.0f), 1.0f, 0.0f), -8158333, -1));
            this.f.draw(canvas);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate((rectF.left + gl.M(12.0f)) - this.w, pp1.z(rectF.height(), this.r.getHeight(), 2.0f, rectF.top));
            textPaint.setColor(yn2.f(Utilities.i(1.0f - Math.abs(this.G - 2.0f), 1.0f, 0.0f), -8158333, -1));
            this.r.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(40.0f) + gl.n);
        if (getMeasuredWidth() != this.I || this.c == null) {
            float M = gl.M(14.0f);
            TextPaint textPaint = this.a;
            textPaint.setTextSize(M);
            textPaint.setTypeface(gl.o());
            String N0 = ve6.N0("Emoji");
            int measuredWidth = getMeasuredWidth();
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout = new StaticLayout(N0, textPaint, measuredWidth, alignment, 1.0f, 0.0f, false);
            this.c = staticLayout;
            this.d = staticLayout.getLineCount() >= 1 ? this.c.getLineWidth(0) : 0.0f;
            this.e = this.c.getLineCount() >= 1 ? this.c.getLineLeft(0) : 0.0f;
            StaticLayout staticLayout2 = new StaticLayout(ve6.N0("AccDescrStickers"), textPaint, getMeasuredWidth(), alignment, 1.0f, 0.0f, false);
            this.f = staticLayout2;
            this.h = staticLayout2.getLineCount() >= 1 ? this.f.getLineWidth(0) : 0.0f;
            this.n = this.f.getLineCount() >= 1 ? this.f.getLineLeft(0) : 0.0f;
            StaticLayout staticLayout3 = new StaticLayout(ve6.M0(2131754875, null), textPaint, getMeasuredWidth(), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.s = staticLayout3.getLineCount() >= 1 ? this.r.getLineWidth(0) : 0.0f;
            this.w = this.r.getLineCount() >= 1 ? this.r.getLineLeft(0) : 0.0f;
            float M2 = gl.M(14.0f) / 2.0f;
            float M3 = gl.M(66.0f) / 2.0f;
            float measuredWidth2 = (getMeasuredWidth() - ((((((gl.M(12.0f) + this.d) + gl.M(36.0f)) + this.h) + gl.M(36.0f)) + this.s) + gl.M(12.0f))) / 2.0f;
            this.x.set(measuredWidth2, M2, this.d + measuredWidth2 + gl.M(24.0f), M3);
            float M4 = this.d + gl.M(36.0f) + measuredWidth2;
            this.y.set(M4, M2, this.h + M4 + gl.M(24.0f), M3);
            float M5 = this.h + gl.M(36.0f) + M4;
            this.E.set(M5, M2, this.s + M5 + gl.M(24.0f), M3);
            gl.M(36.0f);
        }
        this.I = getMeasuredWidth();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            if (motionEvent.getAction() != 1 || this.H == null) {
                return super.onTouchEvent(motionEvent);
            }
            if (this.x.contains(motionEvent.getX(), motionEvent.getY())) {
                this.H.a(0);
                return true;
            }
            if (this.y.contains(motionEvent.getX(), motionEvent.getY())) {
                this.H.a(1);
                return true;
            }
            if (this.E.contains(motionEvent.getX(), motionEvent.getY())) {
                this.H.a(2);
            }
        }
        return true;
    }
}
