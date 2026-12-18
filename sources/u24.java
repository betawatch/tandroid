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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class u24 extends View {
    public final RectF H;
    public final RectF I;
    public float J;
    public r14 K;
    public int L;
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

    public u24(Context context) {
        super(context);
        this.a = new TextPaint(1);
        this.b = new Paint(1);
        this.x = new RectF();
        this.y = new RectF();
        this.H = new RectF();
        this.I = new RectF();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawColor(-14737633);
        Paint paint = this.b;
        paint.setColor(-13224394);
        float f = this.J;
        int i = (int) f;
        RectF rectF = this.H;
        RectF rectF2 = this.y;
        RectF rectF3 = this.x;
        RectF rectF4 = i <= 0 ? rectF3 : i == 1 ? rectF2 : rectF;
        int ceil = (int) Math.ceil(f);
        RectF rectF5 = ceil <= 0 ? rectF3 : ceil == 1 ? rectF2 : rectF;
        float f2 = this.J;
        RectF rectF6 = this.I;
        cm.Y1(f2 - ((int) f2), rectF4, rectF5, rectF6);
        canvas.drawRoundRect(rectF6, cm.M(20.0f), cm.M(20.0f), paint);
        StaticLayout staticLayout = this.c;
        TextPaint textPaint = this.a;
        if (staticLayout != null) {
            canvas.save();
            canvas.translate((rectF3.left + cm.M(12.0f)) - this.e, fr1.x(rectF3.height(), this.c.getHeight(), 2.0f, rectF3.top));
            textPaint.setColor(lq2.f(Utilities.i(1.0f - Math.abs(this.J - 0.0f), 1.0f, 0.0f), -8158333, -1));
            this.c.draw(canvas);
            canvas.restore();
        }
        if (this.f != null) {
            canvas.save();
            canvas.translate((rectF2.left + cm.M(12.0f)) - this.n, fr1.x(rectF2.height(), this.f.getHeight(), 2.0f, rectF2.top));
            textPaint.setColor(lq2.f(Utilities.i(1.0f - Math.abs(this.J - 1.0f), 1.0f, 0.0f), -8158333, -1));
            this.f.draw(canvas);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate((rectF.left + cm.M(12.0f)) - this.w, fr1.x(rectF.height(), this.r.getHeight(), 2.0f, rectF.top));
            textPaint.setColor(lq2.f(Utilities.i(1.0f - Math.abs(this.J - 2.0f), 1.0f, 0.0f), -8158333, -1));
            this.r.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(40.0f) + cm.n);
        if (getMeasuredWidth() != this.L || this.c == null) {
            float M = cm.M(14.0f);
            TextPaint textPaint = this.a;
            textPaint.setTextSize(M);
            textPaint.setTypeface(cm.o());
            String N0 = on6.N0("Emoji");
            int measuredWidth = getMeasuredWidth();
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout = new StaticLayout(N0, textPaint, measuredWidth, alignment, 1.0f, 0.0f, false);
            this.c = staticLayout;
            this.d = staticLayout.getLineCount() >= 1 ? this.c.getLineWidth(0) : 0.0f;
            this.e = this.c.getLineCount() >= 1 ? this.c.getLineLeft(0) : 0.0f;
            StaticLayout staticLayout2 = new StaticLayout(on6.N0("AccDescrStickers"), textPaint, getMeasuredWidth(), alignment, 1.0f, 0.0f, false);
            this.f = staticLayout2;
            this.h = staticLayout2.getLineCount() >= 1 ? this.f.getLineWidth(0) : 0.0f;
            this.n = this.f.getLineCount() >= 1 ? this.f.getLineLeft(0) : 0.0f;
            StaticLayout staticLayout3 = new StaticLayout(on6.M0(2131754875, null), textPaint, getMeasuredWidth(), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.s = staticLayout3.getLineCount() >= 1 ? this.r.getLineWidth(0) : 0.0f;
            this.w = this.r.getLineCount() >= 1 ? this.r.getLineLeft(0) : 0.0f;
            float M2 = cm.M(14.0f) / 2.0f;
            float M3 = cm.M(66.0f) / 2.0f;
            float measuredWidth2 = (getMeasuredWidth() - ((((((cm.M(12.0f) + this.d) + cm.M(36.0f)) + this.h) + cm.M(36.0f)) + this.s) + cm.M(12.0f))) / 2.0f;
            this.x.set(measuredWidth2, M2, this.d + measuredWidth2 + cm.M(24.0f), M3);
            float M4 = this.d + cm.M(36.0f) + measuredWidth2;
            this.y.set(M4, M2, this.h + M4 + cm.M(24.0f), M3);
            float M5 = this.h + cm.M(36.0f) + M4;
            this.H.set(M5, M2, this.s + M5 + cm.M(24.0f), M3);
            cm.M(36.0f);
        }
        this.L = getMeasuredWidth();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            if (motionEvent.getAction() != 1 || this.K == null) {
                return super.onTouchEvent(motionEvent);
            }
            if (this.x.contains(motionEvent.getX(), motionEvent.getY())) {
                this.K.a(0);
                return true;
            }
            if (this.y.contains(motionEvent.getX(), motionEvent.getY())) {
                this.K.a(1);
                return true;
            }
            if (this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                this.K.a(2);
            }
        }
        return true;
    }
}
