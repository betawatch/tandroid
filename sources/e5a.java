// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class e5a extends FrameLayout {
    public ValueAnimator H;
    public float I;
    public final d5a a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final b5a h;
    public kr0 n;
    public re1 r;
    public float s;
    public l6a w;
    public ValueAnimator x;
    public boolean y;

    public e5a(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new b5a(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = vqb.w(aee.w0, "mp4");
        d5a d5aVar = new d5a(this, context);
        this.a = d5aVar;
        d5aVar.setScaleX(0.0f);
        d5aVar.setScaleY(0.0f);
        addView(d5aVar);
        d5aVar.setDelegate(new c5a(this));
        d5aVar.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        re1 re1Var = this.r;
        if (re1Var != null) {
            re1Var.run();
            this.r = null;
        }
        an.r(this.h);
        this.a.destroy(true, null);
        try {
            this.b.delete();
        } catch (Exception unused) {
        }
        if (z) {
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).removeView(this);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new e69(this, (byte) 20));
        this.H.addListener(new f49((Object) this, (byte) 12));
        this.H.setInterpolator(c93.h);
        this.H.setDuration(280L);
        this.H.start();
    }

    public final long b() {
        if (this.c < 0) {
            return 0L;
        }
        long j = this.d;
        if (j < 0) {
            j = System.currentTimeMillis();
        }
        return Math.min(59500L, j - this.c);
    }

    public abstract void c();

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF = an.P;
        d5a d5aVar = this.a;
        rectF.set(((1.0f - d5aVar.getScaleX()) * (d5aVar.getWidth() / 2.0f)) + d5aVar.getX(), ((1.0f - d5aVar.getScaleY()) * (d5aVar.getHeight() / 2.0f)) + d5aVar.getY(), (d5aVar.getX() + d5aVar.getWidth()) - ((1.0f - d5aVar.getScaleX()) * (d5aVar.getWidth() / 2.0f)), (d5aVar.getY() + d5aVar.getHeight()) - ((1.0f - d5aVar.getScaleY()) * (d5aVar.getHeight() / 2.0f)));
        float M = an.M(2.0f);
        float M2 = an.M(0.66f);
        int q1 = fqd.q1(this.s, TLObject.FLAG_29);
        Paint paint = this.e;
        paint.setShadowLayer(M, 0.0f, M2, q1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        l6a l6aVar = this.w;
        if (l6aVar != null && l6aVar.getWidth() > 0 && this.w.getHeight() > 0) {
            canvas.save();
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(rectF.width() / this.w.getWidth(), rectF.height() / this.w.getHeight());
            float alpha = this.w.getAlpha();
            this.w.setDraw(true);
            this.w.setAlpha(1.0f - this.s);
            this.w.draw(canvas);
            this.w.setAlpha(alpha);
            this.w.setDraw(false);
            canvas.restore();
        }
        if (this.c > 0) {
            float i = Utilities.i(b() / 59500.0f, 1.0f, 0.0f);
            float M3 = an.M(3.33f);
            Paint paint2 = this.f;
            paint2.setStrokeWidth(M3);
            paint2.setColor(fqd.q1(this.s, -1090519041));
            paint2.setShadowLayer(an.M(1.0f), 0.0f, an.M(0.33f), fqd.q1(this.s, TLObject.FLAG_29));
            rectF.inset(-an.M(7.665f), -an.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d5a d5aVar = this.a;
        int measuredWidth = ((i3 - i) - d5aVar.getMeasuredWidth()) - an.M(16.0f);
        int M = an.M(72.0f);
        d5aVar.layout(measuredWidth, M, d5aVar.getMeasuredWidth() + measuredWidth, d5aVar.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int min = (int) (Math.min(size, size2) * 0.43f);
        this.a.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
