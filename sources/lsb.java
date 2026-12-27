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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public class lsb extends View {
    public final boolean H;
    public boolean I;
    public long J;
    private final Path K;
    public final tcb L;
    public final go a;
    public final TL_stories.MediaArea b;
    public final Paint c;
    public final Paint d;
    public LinearGradient e;
    public LinearGradient f;
    public final Matrix h;
    public final e4a n;
    public final p71 r;
    public final boolean s;
    public final boolean w;
    public final boolean x;
    public final boolean y;

    public lsb(Context context, FrameLayout frameLayout, TL_stories.MediaArea mediaArea) {
        super(context);
        boolean z = true;
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.h = new Matrix();
        e4a d0 = ord.d0(1174405119, 2, -1);
        this.n = d0;
        this.r = new p71(this);
        this.s = false;
        this.w = false;
        this.I = false;
        this.K = new Path();
        this.L = new tcb((Object) this, (byte) 26);
        this.b = mediaArea;
        boolean z2 = mediaArea instanceof TL_stories.TL_mediaAreaGeoPoint;
        this.s = z2 || (mediaArea instanceof TL_stories.TL_mediaAreaVenue) || (mediaArea instanceof TL_stories.TL_mediaAreaUrl);
        this.w = z2 || (mediaArea instanceof TL_stories.TL_mediaAreaVenue);
        if (!z2 && !(mediaArea instanceof TL_stories.TL_mediaAreaVenue) && (mediaArea.coordinates.flags & 1) == 0) {
            z = false;
        }
        this.x = z;
        this.H = z;
        this.y = z;
        this.a = new go(frameLayout, 0L, 120L, new LinearInterpolator());
        paint.setStyle(Paint.Style.STROKE);
        d0.setCallback(this);
    }

    public final void b(Canvas canvas) {
        if (this.H) {
            float innerRadius = getInnerRadius();
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.K.rewind();
            this.K.addRoundRect(rectF, innerRadius, innerRadius, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int width = getWidth();
            int height = getHeight();
            e4a e4aVar = this.n;
            e4aVar.setBounds(0, 0, width, height);
            e4aVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        e4a e4aVar = this.n;
        p71 p71Var = this.r;
        if (action == 0) {
            if (getParent() instanceof View) {
                View view = (View) getParent();
                Objects.requireNonNull(view);
                p71Var.f = new he(view, (byte) 5);
            }
            p71Var.c(true);
            e4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            e4aVar.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            p71Var.c(false);
            e4aVar.setState(new int[0]);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public float getInnerRadius() {
        TL_stories.MediaArea mediaArea;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates;
        return (!(getParent() instanceof View) || (mediaArea = this.b) == null || (mediaAreaCoordinates = mediaArea.coordinates) == null) ? getMeasuredHeight() * 0.2f : (mediaAreaCoordinates.flags & 1) != 0 ? (float) (((mediaAreaCoordinates.radius / 100.0d) * getWidth()) / getScaleX()) : getMeasuredHeight() * 0.2f;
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
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, innerRadius, innerRadius, paint);
            this.f.setLocalMatrix(matrix);
            LinearGradient linearGradient2 = this.f;
            Paint paint2 = this.d;
            paint2.setShader(linearGradient2);
            float O = an.O(1.5f);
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
