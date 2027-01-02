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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class i6b extends View {
    public final boolean H;
    public boolean I;
    public long J;
    private final Path K;
    public final kqa L;
    public final un a;
    public final m8c b;
    public final Paint c;
    public final Paint d;
    public LinearGradient e;
    public LinearGradient f;
    public final Matrix h;
    public final km9 n;
    public final u51 r;
    public final boolean s;
    public final boolean w;
    public final boolean x;
    public final boolean y;

    public i6b(Context context, FrameLayout frameLayout, m8c m8cVar) {
        super(context);
        boolean z = true;
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.h = new Matrix();
        km9 d0 = eve.d0(1174405119, 2, -1);
        this.n = d0;
        this.r = new u51(this);
        this.s = false;
        this.w = false;
        this.I = false;
        this.K = new Path();
        this.L = new kqa(this, (byte) 27);
        this.b = m8cVar;
        boolean z2 = m8cVar instanceof t8c;
        this.s = z2 || (m8cVar instanceof y8c) || (m8cVar instanceof x8c);
        this.w = z2 || (m8cVar instanceof y8c);
        if (!z2 && !(m8cVar instanceof y8c) && (m8cVar.coordinates.flags & 1) == 0) {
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
            km9 km9Var = this.n;
            km9Var.setBounds(0, 0, width, height);
            km9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        km9 km9Var = this.n;
        u51 u51Var = this.r;
        if (action == 0) {
            if (getParent() instanceof View) {
                View view = (View) getParent();
                Objects.requireNonNull(view);
                u51Var.f = new fe(view, (byte) 5);
            }
            u51Var.c(true);
            km9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            km9Var.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            u51Var.c(false);
            km9Var.setState(new int[0]);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public float getInnerRadius() {
        m8c m8cVar;
        n8c n8cVar;
        return (!(getParent() instanceof View) || (m8cVar = this.b) == null || (n8cVar = m8cVar.coordinates) == null) ? getMeasuredHeight() * 0.2f : (n8cVar.flags & 1) != 0 ? (float) (((n8cVar.radius / 100.0d) * getWidth()) / getScaleX()) : getMeasuredHeight() * 0.2f;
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
