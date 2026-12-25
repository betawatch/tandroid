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
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dd extends View {
    public final /* synthetic */ byte a = 6;
    public Object b;
    public final Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(qu4 qu4Var, Activity activity) {
        super(activity);
        this.d = qu4Var;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(cn.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(cn.M(2.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        int textColor;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                oqa oqaVar = (oqa) obj;
                d7c.H1(this, ((wx1) this.d).q1, oqaVar);
                canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oqaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 2:
            case 3:
            case 6:
            default:
                super.dispatchDraw(canvas);
                break;
            case 4:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.b;
                hl5 hl5Var = (hl5) this.d;
                Matrix matrix = hl5Var.f;
                if (hl5Var.h <= 0.0f || hl5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / hl5Var.c.getWidth();
                    matrix.postScale(width, width);
                    hl5Var.e.setLocalMatrix(matrix);
                    hl5Var.d.setAlpha((int) (hl5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), hl5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    hl5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((il5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), hl5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 5:
                super.dispatchDraw(canvas);
                int M = cn.M(48.0f);
                ap5 ap5Var = (ap5) this.d;
                int i = M + ((int) ap5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(ap5Var.getThemedColor(d7c.m8));
                RectF rectF2 = (RectF) this.b;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) ap5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                ap5Var.v0(canvas, rectF2, paint);
                break;
            case 7:
                tkc tkcVar = (tkc) this.d;
                jp jpVar = tkcVar.e;
                float i2 = jpVar.i();
                if (i2 > 0.0f) {
                    float V1 = cn.V1(0.6f, 1.0f, i2);
                    float max = Math.max(cn.M(16.66f), jpVar.c() + cn.M(10.0f));
                    RectF rectF3 = cn.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    float M2 = cn.M(8.33f);
                    float M3 = cn.M(8.33f);
                    to toVar = (to) obj;
                    toVar.setColor(toVar.b.a(d7c.u0(tkcVar.M, toVar.a), false));
                    textColor = tkcVar.getTextColor();
                    toVar.setColor(mr2.f(tkcVar.J, toVar.getColor(), textColor));
                    toVar.setAlpha((int) (toVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, toVar);
                    jpVar.p(rectF3);
                    jpVar.C = (int) (i2 * 255.0f);
                    jpVar.u(d7c.u0(d7c.Q8, (z6c) this.b));
                    jpVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 8:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((p05) this.b);
                break;
            case 9:
                super.onAttachedToWindow();
                if (((kf9) this.b) != null) {
                    postDelayed((z5d) this.d, 200L);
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
            case 8:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((p05) this.b);
                }
                this.d = null;
                break;
            case 9:
                super.onDetachedFromWindow();
                z5d z5dVar = (z5d) this.d;
                removeCallbacks(z5dVar);
                z5dVar.run();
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
        Object obj = this.c;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) obj;
                paint.setColor(d7c.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, d7c.u0(d7c.y8, ((fd) this.d).d)));
                float width = uo6.a0 ? getWidth() - cn.M(16.0f) : cn.M(16.0f);
                float f = uo6.a0 ? -1.0f : 1.0f;
                rectF.set(Math.min(width, (cn.M(110.0f) * f) + width), cn.M(11.0f), Math.max(width, (cn.M(110.0f) * f) + width), cn.M(23.0f));
                canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
                rectF.set(Math.min(width, (cn.M(170.0f) * f) + width), cn.M(32.0f), Math.max(width, (f * cn.M(170.0f)) + width), cn.M(42.0f));
                canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), paint);
                invalidate();
                return;
            case 1:
            case 4:
            case 5:
            case 7:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                int[] iArr = (int[]) this.b;
                int[] iArr2 = (int[]) obj;
                l lVar = (l) this.d;
                if (lVar.P == null || lVar.getVisibility() != 0) {
                    return;
                }
                lVar.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                return;
            case 3:
                int width2 = getWidth();
                float M = cn.M(10.0f);
                float M2 = (width2 - M) - cn.M(10.0f);
                float height = getHeight() - cn.M(8.0f);
                qu4 qu4Var = (qu4) this.d;
                float f2 = qu4Var.N;
                if (f2 != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f2 * M2) + M, height, (Paint) this.b);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * qu4Var.M) + M, height, (Paint) obj);
                return;
            case 6:
                super.onDraw(canvas);
                float f3 = ((ep0) obj).e;
                wx3.b(canvas, (Drawable) this.b, 1.0f - f3);
                wx3.b(canvas, (Drawable) this.d, f3);
                return;
            case 8:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((hp9) obj).iterator();
                    while (it.hasNext()) {
                        ((aa5) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 9:
                lf9 lf9Var = (lf9) obj;
                lf9Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (lf9Var.o < 1.0f || lf9Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(cn.M(16.66f), ((tkc) this.d).e.d + cn.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(16.66f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                wx3.d((Drawable) this.b, f, f2, 17);
                wx3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 7:
                return ((tkc) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public dd(Activity activity) {
        super(activity);
        this.c = new ep0(320L, this, k93.h);
        this.b = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(fd fdVar, Context context) {
        super(context);
        this.d = fdVar;
        this.c = new Paint(1);
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(ap5 ap5Var, Context context) {
        super(context);
        this.d = ap5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public dd(Context context) {
        super(context);
        this.c = new hp9(0, false);
        this.b = new p05(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(tkc tkcVar, Context context, z6c z6cVar) {
        super(context);
        this.d = tkcVar;
        this.b = z6cVar;
        this.c = new to(this, z6cVar);
        tkcVar.e.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(l lVar, Context context) {
        super(context);
        this.d = lVar;
        this.c = new int[2];
        this.b = new int[2];
    }

    public dd(Context context, kf9 kf9Var) {
        super(context);
        lf9 lf9Var = new lf9();
        this.c = lf9Var;
        this.d = new z5d(this, (byte) 14);
        if (lf9Var.y != -16777216 || lf9Var.z == null) {
            lf9Var.y = -16777216;
            lf9Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = kf9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(wx1 wx1Var, Context context) {
        super(context);
        this.d = wx1Var;
        this.b = new RectF();
        this.c = new oqa(wx1Var.Ma);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(hl5 hl5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = hl5Var;
        this.b = wbVar;
        this.c = new int[2];
    }
}
