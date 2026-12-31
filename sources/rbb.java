// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public class rbb extends View {
    public final boolean H;
    public boolean I;
    public long J;
    private final Path K;
    public final jva L;
    public final un a;
    public final r9c b;
    public final Paint c;
    public final Paint d;
    public LinearGradient e;
    public LinearGradient f;
    public final Matrix h;
    public final rq9 n;
    public final a61 r;
    public final boolean s;
    public final boolean w;
    public final boolean x;
    public final boolean y;

    public rbb(Context context, FrameLayout frameLayout, r9c r9cVar) {
        super(context);
        boolean z = true;
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.h = new Matrix();
        rq9 d0 = ave.d0(1174405119, 2, -1);
        this.n = d0;
        this.r = new a61(this);
        this.s = false;
        this.w = false;
        this.I = false;
        this.K = new Path();
        this.L = new jva(this, (byte) 28);
        this.b = r9cVar;
        boolean z2 = r9cVar instanceof y9c;
        this.s = z2 || (r9cVar instanceof dac) || (r9cVar instanceof cac);
        this.w = z2 || (r9cVar instanceof dac);
        if (!z2 && !(r9cVar instanceof dac) && (r9cVar.coordinates.flags & 1) == 0) {
            z = false;
        }
        this.x = z;
        this.H = z;
        this.y = z;
        this.a = new un(frameLayout, 0L, 120L, new LinearInterpolator());
        paint.setStyle(Paint.Style.STROKE);
        d0.setCallback(this);
    }

    public final void b(Canvas canvas) {
        if (this.H) {
            float innerRadius = getInnerRadius();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.K.rewind();
            this.K.addRoundRect(rectF, innerRadius, innerRadius, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int width = getWidth();
            int height = getHeight();
            rq9 rq9Var = this.n;
            rq9Var.setBounds(0, 0, width, height);
            rq9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        rq9 rq9Var = this.n;
        a61 a61Var = this.r;
        if (action == 0) {
            if (getParent() instanceof View) {
                View view = (View) getParent();
                Objects.requireNonNull(view);
                a61Var.f = new fe(view, (byte) 5);
            }
            a61Var.c(true);
            rq9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            rq9Var.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            a61Var.c(false);
            rq9Var.setState(new int[0]);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public float getInnerRadius() {
        r9c r9cVar;
        s9c s9cVar;
        return (!(getParent() instanceof View) || (r9cVar = this.b) == null || (s9cVar = r9cVar.coordinates) == null) ? getMeasuredHeight() * 0.2f : (s9cVar.flags & 1) != 0 ? (float) (((s9cVar.radius / 100.0d) * getWidth()) / getScaleX()) : getMeasuredHeight() * 0.2f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float innerRadius = getInnerRadius();
        b(canvas);
        if (this.w && this.I && this.e != null) {
            float measuredWidth = getMeasuredWidth() * 0.7f;
            float currentTimeMillis = (System.currentTimeMillis() - this.J) / 600.0f;
            float measuredWidth2 = ((getMeasuredWidth() + measuredWidth) * currentTimeMillis) - measuredWidth;
            if (currentTimeMillis >= 1.0f) {
                this.I = false;
                return;
            }
            Matrix matrix = this.h;
            matrix.reset();
            matrix.postScale(measuredWidth / 40.0f, 1.0f);
            matrix.postTranslate(measuredWidth2, 0.0f);
            this.e.setLocalMatrix(matrix);
            LinearGradient linearGradient = this.e;
            Paint paint = this.c;
            paint.setShader(linearGradient);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, innerRadius, innerRadius, paint);
            this.f.setLocalMatrix(matrix);
            LinearGradient linearGradient2 = this.f;
            Paint paint2 = this.d;
            paint2.setShader(linearGradient2);
            float O = pm.O(1.5f);
            paint2.setStrokeWidth(O);
            float f = O / 2.0f;
            rectF.inset(f, f);
            float f2 = innerRadius - f;
            canvas.drawRoundRect(rectF, f2, f2, paint2);
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public void a(Canvas canvas) {
    }
}
