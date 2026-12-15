// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ls1 extends View {
    public final /* synthetic */ byte a = 4;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(up4 up4Var, Activity activity) {
        super(activity);
        this.d = up4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(bm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(2.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        int textColor;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                RectF rectF = (RectF) obj;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                int measuredWidth = getMeasuredWidth();
                gw1 gw1Var = (gw1) this.d;
                int backgroundSizeY = gw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float j7 = gw1Var.j7(getY());
                yha yhaVar = (yha) this.c;
                yhaVar.c(measuredWidth, backgroundSizeY, x, j7);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), yhaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 1:
            case 4:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.c;
                if5 if5Var = (if5) this.d;
                Matrix matrix = if5Var.f;
                if (if5Var.h <= 0.0f || if5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / if5Var.c.getWidth();
                    matrix.postScale(width, width);
                    if5Var.e.setLocalMatrix(matrix);
                    if5Var.d.setAlpha((int) (if5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), if5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    if5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((jf5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), if5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 3:
                super.dispatchDraw(canvas);
                int M = bm.M(48.0f);
                cj5 cj5Var = (cj5) this.d;
                int i = M + ((int) cj5Var.b.f);
                Paint paint = (Paint) this.c;
                paint.setColor(cj5Var.getThemedColor(eyb.m8));
                RectF rectF2 = (RectF) obj;
                float measuredWidth2 = getMeasuredWidth();
                aVar = ((e) cj5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth2, aVar.getMeasuredHeight() + i);
                cj5Var.o0(canvas, rectF2, paint);
                break;
            case 5:
                obc obcVar = (obc) this.d;
                io ioVar = obcVar.e;
                float i2 = ioVar.i();
                if (i2 > 0.0f) {
                    float U1 = bm.U1(0.6f, 1.0f, i2);
                    float max = Math.max(bm.M(16.66f), ioVar.c() + bm.M(10.0f));
                    RectF rectF3 = bm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(U1, U1, rectF3.centerX(), rectF3.centerY());
                    float M2 = bm.M(8.33f);
                    float M3 = bm.M(8.33f);
                    rn rnVar = (rn) obj;
                    rnVar.setColor(rnVar.b.a(eyb.u0(obcVar.J, rnVar.a), false));
                    textColor = obcVar.getTextColor();
                    rnVar.setColor(hp2.f(obcVar.G, rnVar.getColor(), textColor));
                    rnVar.setAlpha((int) (rnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, rnVar);
                    ioVar.p(rectF3);
                    ioVar.C = (int) (i2 * 255.0f);
                    ioVar.u(eyb.u0(eyb.Q8, (ayb) this.c));
                    ioVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((jv4) this.c);
                break;
            case 7:
                super.onAttachedToWindow();
                if (((v79) this.c) != null) {
                    postDelayed((toc) this.d, 200L);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 6:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((jv4) this.c);
                }
                this.d = null;
                break;
            case 7:
                super.onDetachedFromWindow();
                toc tocVar = (toc) this.d;
                removeCallbacks(tocVar);
                tocVar.run();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int width = getWidth();
                float M = bm.M(10.0f);
                float M2 = (width - M) - bm.M(10.0f);
                float height = getHeight() - bm.M(8.0f);
                up4 up4Var = (up4) this.d;
                float f = up4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * up4Var.L) + M, height, (Paint) obj);
                return;
            case 2:
            case 3:
            case 5:
            default:
                super.onDraw(canvas);
                return;
            case 4:
                super.onDraw(canvas);
                float f2 = ((on0) obj).e;
                bu3.b(canvas, (Drawable) this.c, 1.0f - f2);
                bu3.b(canvas, (Drawable) this.d, f2);
                return;
            case 6:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((rh9) obj).iterator();
                    while (it.hasNext()) {
                        ((e45) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 7:
                w79 w79Var = (w79) obj;
                w79Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (w79Var.o < 1.0f || w79Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(bm.M(16.66f), ((obc) this.d).e.d + bm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                bu3.d((Drawable) this.c, f, f2, 17);
                bu3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 5:
                return ((obc) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public ls1(Activity activity) {
        super(activity);
        this.b = new on0(320L, this, f73.h);
        this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(cj5 cj5Var, Context context) {
        super(context);
        this.d = cj5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public ls1(Context context) {
        super(context);
        this.b = new rh9(0, false);
        this.c = new jv4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(obc obcVar, Context context, ayb aybVar) {
        super(context);
        this.d = obcVar;
        this.c = aybVar;
        this.b = new rn(this, aybVar);
        obcVar.e.setCallback(this);
    }

    public ls1(Context context, v79 v79Var) {
        super(context);
        w79 w79Var = new w79();
        this.b = w79Var;
        this.d = new toc(this, (byte) 27);
        if (w79Var.y != -16777216 || w79Var.z == null) {
            w79Var.y = -16777216;
            w79Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = v79Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
        this.b = new RectF();
        this.c = new yha(gw1Var.Ga);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(if5 if5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = if5Var;
        this.c = wbVar;
        this.b = new int[2];
    }
}
