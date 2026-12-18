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
import org.telegram.ui.Components.l;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dt1 extends View {
    public final /* synthetic */ byte a = 5;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(nt4 nt4Var, Activity activity) {
        super(activity);
        this.d = nt4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(cm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(cm.M(2.0f));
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
                nv1 nv1Var = ((zw1) this.d).p1;
                xpa xpaVar = (xpa) this.c;
                j6c.G1(this, nv1Var, xpaVar);
                canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), xpaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 1:
            case 2:
            case 5:
            default:
                super.dispatchDraw(canvas);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.c;
                ek5 ek5Var = (ek5) this.d;
                Matrix matrix = ek5Var.f;
                if (ek5Var.h <= 0.0f || ek5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / ek5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ek5Var.e.setLocalMatrix(matrix);
                    ek5Var.d.setAlpha((int) (ek5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ek5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    ek5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((fk5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), ek5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 4:
                super.dispatchDraw(canvas);
                int M = cm.M(48.0f);
                xn5 xn5Var = (xn5) this.d;
                int i = M + ((int) xn5Var.b.f);
                Paint paint = (Paint) this.c;
                paint.setColor(xn5Var.getThemedColor(j6c.m8));
                RectF rectF2 = (RectF) obj;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) xn5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                xn5Var.u0(canvas, rectF2, paint);
                break;
            case 6:
                zjc zjcVar = (zjc) this.d;
                jo joVar = zjcVar.e;
                float i2 = joVar.i();
                if (i2 > 0.0f) {
                    float U1 = cm.U1(0.6f, 1.0f, i2);
                    float max = Math.max(cm.M(16.66f), joVar.c() + cm.M(10.0f));
                    RectF rectF3 = cm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(U1, U1, rectF3.centerX(), rectF3.centerY());
                    float M2 = cm.M(8.33f);
                    float M3 = cm.M(8.33f);
                    sn snVar = (sn) obj;
                    snVar.setColor(snVar.b.a(j6c.u0(zjcVar.M, snVar.a), false));
                    textColor = zjcVar.getTextColor();
                    snVar.setColor(lq2.f(zjcVar.J, snVar.getColor(), textColor));
                    snVar.setAlpha((int) (snVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, snVar);
                    joVar.p(rectF3);
                    joVar.C = (int) (i2 * 255.0f);
                    joVar.u(j6c.u0(j6c.Q8, (f6c) this.c));
                    joVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 7:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((mz4) this.c);
                break;
            case 8:
                super.onAttachedToWindow();
                if (((re9) this.c) != null) {
                    postDelayed((m6d) this.d, 200L);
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
            case 7:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((mz4) this.c);
                }
                this.d = null;
                break;
            case 8:
                super.onDetachedFromWindow();
                m6d m6dVar = (m6d) this.d;
                removeCallbacks(m6dVar);
                m6dVar.run();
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
                int[] iArr = (int[]) this.c;
                int[] iArr2 = (int[]) obj;
                l lVar = (l) this.d;
                if (lVar.P == null || lVar.getVisibility() != 0) {
                    return;
                }
                lVar.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                return;
            case 2:
                int width = getWidth();
                float M = cm.M(10.0f);
                float M2 = (width - M) - cm.M(10.0f);
                float height = getHeight() - cm.M(8.0f);
                nt4 nt4Var = (nt4) this.d;
                float f = nt4Var.N;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * nt4Var.M) + M, height, (Paint) obj);
                return;
            case 3:
            case 4:
            case 6:
            default:
                super.onDraw(canvas);
                return;
            case 5:
                super.onDraw(canvas);
                float f2 = ((fo0) obj).e;
                rw3.b(canvas, (Drawable) this.c, 1.0f - f2);
                rw3.b(canvas, (Drawable) this.d, f2);
                return;
            case 7:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((oo9) obj).iterator();
                    while (it.hasNext()) {
                        ((t85) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 8:
                se9 se9Var = (se9) obj;
                se9Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (se9Var.o < 1.0f || se9Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(cm.M(16.66f), ((zjc) this.d).e.d + cm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(16.66f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                rw3.d((Drawable) this.c, f, f2, 17);
                rw3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 6:
                return ((zjc) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public dt1(Activity activity) {
        super(activity);
        this.b = new fo0(320L, this, i83.h);
        this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(xn5 xn5Var, Context context) {
        super(context);
        this.d = xn5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public dt1(Context context) {
        super(context);
        this.b = new oo9(0, false);
        this.c = new mz4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(zjc zjcVar, Context context, f6c f6cVar) {
        super(context);
        this.d = zjcVar;
        this.c = f6cVar;
        this.b = new sn(this, f6cVar);
        zjcVar.e.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(l lVar, Context context) {
        super(context);
        this.d = lVar;
        this.b = new int[2];
        this.c = new int[2];
    }

    public dt1(Context context, re9 re9Var) {
        super(context);
        se9 se9Var = new se9();
        this.b = se9Var;
        this.d = new m6d(this, (byte) 9);
        if (se9Var.y != -16777216 || se9Var.z == null) {
            se9Var.y = -16777216;
            se9Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = re9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(zw1 zw1Var, Context context) {
        super(context);
        this.d = zw1Var;
        this.b = new RectF();
        this.c = new xpa(zw1Var.Ka);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(ek5 ek5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = ek5Var;
        this.c = wbVar;
        this.b = new int[2];
    }
}
