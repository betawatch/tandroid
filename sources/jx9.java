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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class jx9 extends FrameLayout {
    public ValueAnimator E;
    public float F;
    public final ix9 a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final gx9 h;
    public zp0 n;
    public id1 r;
    public float s;
    public ky9 w;
    public ValueAnimator x;
    public boolean y;

    public jx9(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gx9(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = whb.w(wkc.t0, "mp4");
        ix9 ix9Var = new ix9(this, context);
        this.a = ix9Var;
        ix9Var.setScaleX(0.0f);
        ix9Var.setScaleY(0.0f);
        addView(ix9Var);
        ix9Var.setDelegate(new hx9(this));
        ix9Var.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        id1 id1Var = this.r;
        if (id1Var != null) {
            id1Var.run();
            this.r = null;
        }
        bm.r(this.h);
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
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new b29(this, (byte) 17));
        this.E.addListener(new w09((Object) this, (byte) 9));
        this.E.setInterpolator(f73.h);
        this.E.setDuration(280L);
        this.E.start();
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
        RectF rectF = bm.P;
        ix9 ix9Var = this.a;
        rectF.set(((1.0f - ix9Var.getScaleX()) * (ix9Var.getWidth() / 2.0f)) + ix9Var.getX(), ((1.0f - ix9Var.getScaleY()) * (ix9Var.getHeight() / 2.0f)) + ix9Var.getY(), (ix9Var.getX() + ix9Var.getWidth()) - ((1.0f - ix9Var.getScaleX()) * (ix9Var.getWidth() / 2.0f)), (ix9Var.getY() + ix9Var.getHeight()) - ((1.0f - ix9Var.getScaleY()) * (ix9Var.getHeight() / 2.0f)));
        float M = bm.M(2.0f);
        float M2 = bm.M(0.66f);
        int p1 = vxb.p1(this.s, TLObject.FLAG_29);
        Paint paint = this.e;
        paint.setShadowLayer(M, 0.0f, M2, p1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        ky9 ky9Var = this.w;
        if (ky9Var != null && ky9Var.getWidth() > 0 && this.w.getHeight() > 0) {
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
            float M3 = bm.M(3.33f);
            Paint paint2 = this.f;
            paint2.setStrokeWidth(M3);
            paint2.setColor(vxb.p1(this.s, -1090519041));
            paint2.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(0.33f), vxb.p1(this.s, TLObject.FLAG_29));
            rectF.inset(-bm.M(7.665f), -bm.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ix9 ix9Var = this.a;
        int measuredWidth = ((i3 - i) - ix9Var.getMeasuredWidth()) - bm.M(16.0f);
        int M = bm.M(72.0f);
        ix9Var.layout(measuredWidth, M, ix9Var.getMeasuredWidth() + measuredWidth, ix9Var.getMeasuredHeight() + M);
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
