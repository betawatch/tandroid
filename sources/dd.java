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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dd extends View {
    public final /* synthetic */ byte a = 4;
    public Object b;
    public final Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(lu4 lu4Var, Activity activity) {
        super(activity);
        this.d = lu4Var;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(an.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(an.M(2.0f));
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
                hqa hqaVar = (hqa) obj;
                fqd.H1(this, ((qx1) this.d).q1, hqaVar);
                canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), hqaVar.b(1.0f, 1));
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
                al5 al5Var = (al5) this.d;
                Matrix matrix = al5Var.f;
                if (al5Var.h <= 0.0f || al5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / al5Var.c.getWidth();
                    matrix.postScale(width, width);
                    al5Var.e.setLocalMatrix(matrix);
                    al5Var.d.setAlpha((int) (al5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), al5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    al5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((bl5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), al5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 5:
                super.dispatchDraw(canvas);
                int M = an.M(48.0f);
                to5 to5Var = (to5) this.d;
                int i = M + ((int) to5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(to5Var.getThemedColor(fqd.m8));
                RectF rectF2 = (RectF) this.b;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) to5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                to5Var.v0(canvas, rectF2, paint);
                break;
            case 7:
                u3e u3eVar = (u3e) this.d;
                hp hpVar = u3eVar.e;
                float i2 = hpVar.i();
                if (i2 > 0.0f) {
                    float V1 = an.V1(0.6f, 1.0f, i2);
                    float max = Math.max(an.M(16.66f), hpVar.c() + an.M(10.0f));
                    RectF rectF3 = an.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    float M2 = an.M(8.33f);
                    float M3 = an.M(8.33f);
                    ro roVar = (ro) obj;
                    roVar.setColor(roVar.b.a(fqd.u0(u3eVar.M, roVar.a), false));
                    textColor = u3eVar.getTextColor();
                    roVar.setColor(fr2.f(u3eVar.J, roVar.getColor(), textColor));
                    roVar.setAlpha((int) (roVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, roVar);
                    hpVar.p(rectF3);
                    hpVar.C = (int) (i2 * 255.0f);
                    hpVar.u(fqd.u0(fqd.Q8, (bqd) this.b));
                    hpVar.draw(canvas);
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
                viewTreeObserver.addOnDrawListener((k05) this.b);
                break;
            case 9:
                super.onAttachedToWindow();
                if (((ff9) this.b) != null) {
                    postDelayed((xpe) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((k05) this.b);
                }
                this.d = null;
                break;
            case 9:
                super.onDetachedFromWindow();
                xpe xpeVar = (xpe) this.d;
                removeCallbacks(xpeVar);
                xpeVar.run();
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
                paint.setColor(fqd.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, fqd.u0(fqd.y8, ((fd) this.d).d)));
                float width = oo6.a0 ? getWidth() - an.M(16.0f) : an.M(16.0f);
                float f = oo6.a0 ? -1.0f : 1.0f;
                rectF.set(Math.min(width, (an.M(110.0f) * f) + width), an.M(11.0f), Math.max(width, (an.M(110.0f) * f) + width), an.M(23.0f));
                canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
                rectF.set(Math.min(width, (an.M(170.0f) * f) + width), an.M(32.0f), Math.max(width, (f * an.M(170.0f)) + width), an.M(42.0f));
                canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), paint);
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
                float M = an.M(10.0f);
                float M2 = (width2 - M) - an.M(10.0f);
                float height = getHeight() - an.M(8.0f);
                lu4 lu4Var = (lu4) this.d;
                float f2 = lu4Var.N;
                if (f2 != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f2 * M2) + M, height, (Paint) this.b);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * lu4Var.M) + M, height, (Paint) obj);
                return;
            case 6:
                super.onDraw(canvas);
                float f3 = ((bp0) obj).e;
                rx3.b(canvas, (Drawable) this.b, 1.0f - f3);
                rx3.b(canvas, (Drawable) this.d, f3);
                return;
            case 8:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((cp9) obj).iterator();
                    while (it.hasNext()) {
                        ((v95) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 9:
                gf9 gf9Var = (gf9) obj;
                gf9Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (gf9Var.o < 1.0f || gf9Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(an.M(16.66f), ((u3e) this.d).e.d + an.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(16.66f), TLObject.FLAG_30));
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
                rx3.d((Drawable) this.b, f, f2, 17);
                rx3.d((Drawable) this.d, f, f2, 17);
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
                return ((u3e) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public dd(Activity activity) {
        super(activity);
        this.c = new bp0(320L, this, c93.h);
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
    public dd(to5 to5Var, Context context) {
        super(context);
        this.d = to5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public dd(Context context) {
        super(context);
        this.c = new cp9(0, false);
        this.b = new k05(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(u3e u3eVar, Context context, bqd bqdVar) {
        super(context);
        this.d = u3eVar;
        this.b = bqdVar;
        this.c = new ro(this, bqdVar);
        u3eVar.e.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(l lVar, Context context) {
        super(context);
        this.d = lVar;
        this.c = new int[2];
        this.b = new int[2];
    }

    public dd(Context context, ff9 ff9Var) {
        super(context);
        gf9 gf9Var = new gf9();
        this.c = gf9Var;
        this.d = new xpe(this, (byte) 12);
        if (gf9Var.y != -16777216 || gf9Var.z == null) {
            gf9Var.y = -16777216;
            gf9Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = ff9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(qx1 qx1Var, Context context) {
        super(context);
        this.d = qx1Var;
        this.b = new RectF();
        this.c = new hqa(qx1Var.Na);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(al5 al5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = al5Var;
        this.b = wbVar;
        this.c = new int[2];
    }
}
