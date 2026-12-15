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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                aia aiaVar = (aia) this.c;
                aiaVar.c(measuredWidth, backgroundSizeY, x, j7);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), aiaVar.b(1.0f, 1));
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
                kf5 kf5Var = (kf5) this.d;
                Matrix matrix = kf5Var.f;
                if (kf5Var.h <= 0.0f || kf5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / kf5Var.c.getWidth();
                    matrix.postScale(width, width);
                    kf5Var.e.setLocalMatrix(matrix);
                    kf5Var.d.setAlpha((int) (kf5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), kf5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    kf5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((lf5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), kf5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 3:
                super.dispatchDraw(canvas);
                int M = bm.M(48.0f);
                ej5 ej5Var = (ej5) this.d;
                int i = M + ((int) ej5Var.b.f);
                Paint paint = (Paint) this.c;
                paint.setColor(ej5Var.getThemedColor(gyb.m8));
                RectF rectF2 = (RectF) obj;
                float measuredWidth2 = getMeasuredWidth();
                aVar = ((e) ej5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth2, aVar.getMeasuredHeight() + i);
                ej5Var.o0(canvas, rectF2, paint);
                break;
            case 5:
                qbc qbcVar = (qbc) this.d;
                io ioVar = qbcVar.e;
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
                    rnVar.setColor(rnVar.b.a(gyb.u0(qbcVar.J, rnVar.a), false));
                    textColor = qbcVar.getTextColor();
                    rnVar.setColor(hp2.f(qbcVar.G, rnVar.getColor(), textColor));
                    rnVar.setAlpha((int) (rnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, rnVar);
                    ioVar.p(rectF3);
                    ioVar.C = (int) (i2 * 255.0f);
                    ioVar.u(gyb.u0(gyb.Q8, (cyb) this.c));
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
                viewTreeObserver.addOnDrawListener((lv4) this.c);
                break;
            case 7:
                super.onAttachedToWindow();
                if (((x79) this.c) != null) {
                    postDelayed((tlc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((lv4) this.c);
                }
                this.d = null;
                break;
            case 7:
                super.onDetachedFromWindow();
                tlc tlcVar = (tlc) this.d;
                removeCallbacks(tlcVar);
                tlcVar.run();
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
                    Iterator it = ((th9) obj).iterator();
                    while (it.hasNext()) {
                        ((g45) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 7:
                y79 y79Var = (y79) obj;
                y79Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (y79Var.o < 1.0f || y79Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(bm.M(16.66f), ((qbc) this.d).e.d + bm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), TLObject.FLAG_30));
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
                return ((qbc) this.d).e == drawable || super.verifyDrawable(drawable);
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
    public ls1(ej5 ej5Var, Context context) {
        super(context);
        this.d = ej5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public ls1(Context context) {
        super(context);
        this.b = new th9(0, false);
        this.c = new lv4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(qbc qbcVar, Context context, cyb cybVar) {
        super(context);
        this.d = qbcVar;
        this.c = cybVar;
        this.b = new rn(this, cybVar);
        qbcVar.e.setCallback(this);
    }

    public ls1(Context context, x79 x79Var) {
        super(context);
        y79 y79Var = new y79();
        this.b = y79Var;
        this.d = new tlc(this, (byte) 28);
        if (y79Var.y != -16777216 || y79Var.z == null) {
            y79Var.y = -16777216;
            y79Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = x79Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
        this.b = new RectF();
        this.c = new aia(gw1Var.Ga);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(kf5 kf5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = kf5Var;
        this.c = wbVar;
        this.b = new int[2];
    }
}
