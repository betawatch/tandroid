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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class ho9 extends FrameLayout {
    public ValueAnimator H;
    public float I;
    public final go9 a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final eo9 h;
    public bq0 n;
    public pc1 r;
    public float s;
    public np9 w;
    public ValueAnimator x;
    public boolean y;

    public ho9(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new eo9(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = s5b.w(yhf.w0, "mp4");
        go9 go9Var = new go9(this, context);
        this.a = go9Var;
        go9Var.setScaleX(0.0f);
        go9Var.setScaleY(0.0f);
        addView(go9Var);
        go9Var.setDelegate(new fo9(this));
        go9Var.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        pc1 pc1Var = this.r;
        if (pc1Var != null) {
            pc1Var.run();
            this.r = null;
        }
        pm.r(this.h);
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
        ofFloat.addUpdateListener(new ds8(this, (byte) 20));
        this.H.addListener(new yp8((Object) this, (byte) 13));
        this.H.setInterpolator(q33.h);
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
        RectF rectF = pm.P;
        go9 go9Var = this.a;
        rectF.set(((1.0f - go9Var.getScaleX()) * (go9Var.getWidth() / 2.0f)) + go9Var.getX(), ((1.0f - go9Var.getScaleY()) * (go9Var.getHeight() / 2.0f)) + go9Var.getY(), (go9Var.getX() + go9Var.getWidth()) - ((1.0f - go9Var.getScaleX()) * (go9Var.getWidth() / 2.0f)), (go9Var.getY() + go9Var.getHeight()) - ((1.0f - go9Var.getScaleY()) * (go9Var.getHeight() / 2.0f)));
        float M = pm.M(2.0f);
        float M2 = pm.M(0.66f);
        int q1 = eve.q1(this.s, TLObject.FLAG_29);
        Paint paint = this.e;
        paint.setShadowLayer(M, 0.0f, M2, q1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        np9 np9Var = this.w;
        if (np9Var != null && np9Var.getWidth() > 0 && this.w.getHeight() > 0) {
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
            float M3 = pm.M(3.33f);
            Paint paint2 = this.f;
            paint2.setStrokeWidth(M3);
            paint2.setColor(eve.q1(this.s, -1090519041));
            paint2.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(0.33f), eve.q1(this.s, TLObject.FLAG_29));
            rectF.inset(-pm.M(7.665f), -pm.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        go9 go9Var = this.a;
        int measuredWidth = ((i3 - i) - go9Var.getMeasuredWidth()) - pm.M(16.0f);
        int M = pm.M(72.0f);
        go9Var.layout(measuredWidth, M, go9Var.getMeasuredWidth() + measuredWidth, go9Var.getMeasuredHeight() + M);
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
