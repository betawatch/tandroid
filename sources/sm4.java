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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sm4 extends View {
    public final /* synthetic */ byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm4(um4 um4Var, Activity activity) {
        super(activity);
        this.d = um4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(gl.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(gl.M(2.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        int textColor;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int[] iArr = (int[]) obj;
                sb sbVar = (sb) this.c;
                u95 u95Var = (u95) this.d;
                Matrix matrix = u95Var.f;
                if (u95Var.h <= 0.0f || u95Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / u95Var.c.getWidth();
                    matrix.postScale(width, width);
                    u95Var.e.setLocalMatrix(matrix);
                    u95Var.d.setAlpha((int) (u95Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), u95Var.d);
                }
                if (!sbVar.isAttachedToWindow() || sbVar.getAlpha() <= 0.5f) {
                    u95Var.dismiss();
                } else {
                    sbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - sbVar.getScaleX()) * sbVar.getMeasuredWidth()), iArr[1] - ((1.0f - sbVar.getScaleY()) * sbVar.getMeasuredHeight()));
                if (((v95) sbVar.b).a(canvas2, sbVar.getMeasuredWidth(), u95Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 2:
                super.dispatchDraw(canvas);
                int M = gl.M(48.0f);
                pd5 pd5Var = (pd5) this.d;
                int i = M + ((int) pd5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(pd5Var.getThemedColor(pqb.s8));
                RectF rectF = (RectF) this.c;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) pd5Var).actionBar;
                rectF.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                pd5Var.l0(canvas, rectF, paint);
                break;
            case 3:
            default:
                super.dispatchDraw(canvas);
                break;
            case 4:
                x3c x3cVar = (x3c) this.d;
                gn gnVar = x3cVar.e;
                float i2 = gnVar.i();
                if (i2 > 0.0f) {
                    float S1 = gl.S1(0.6f, 1.0f, i2);
                    float max = Math.max(gl.M(16.66f), gnVar.c() + gl.M(10.0f));
                    RectF rectF2 = gl.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
                    float M2 = gl.M(8.33f);
                    float M3 = gl.M(8.33f);
                    rm rmVar = (rm) obj;
                    rmVar.setColor(rmVar.b.a(pqb.v0(x3cVar.J, rmVar.a), false));
                    textColor = x3cVar.getTextColor();
                    rmVar.setColor(en2.f(x3cVar.G, rmVar.getColor(), textColor));
                    rmVar.setAlpha((int) (rmVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, M2, M3, rmVar);
                    gnVar.p(rectF2);
                    gnVar.C = (int) (i2 * 255.0f);
                    gnVar.u(pqb.v0(pqb.W8, (kqb) this.c));
                    gnVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((hs4) this.c);
                break;
            case 6:
                super.onAttachedToWindow();
                if (((y09) this.c) != null) {
                    postDelayed((snc) this.d, 200L);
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
            case 5:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((hs4) this.c);
                }
                this.d = null;
                break;
            case 6:
                super.onDetachedFromWindow();
                snc sncVar = (snc) this.d;
                removeCallbacks(sncVar);
                sncVar.run();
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
            case 0:
                int width = getWidth();
                float M = gl.M(10.0f);
                float M2 = (width - M) - gl.M(10.0f);
                float height = getHeight() - gl.M(8.0f);
                um4 um4Var = (um4) this.d;
                float f = um4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * um4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((fm0) obj).e;
                lr3.b(canvas, (Drawable) this.c, 1.0f - f2);
                lr3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((za9) obj).iterator();
                    while (it.hasNext()) {
                        ((jz4) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                z09 z09Var = (z09) obj;
                z09Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (z09Var.o < 1.0f || z09Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(gl.M(16.66f), ((x3c) this.d).e.d + gl.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(16.66f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                lr3.d((Drawable) this.c, f, f2, 17);
                lr3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 4:
                return ((x3c) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public sm4(Activity activity) {
        super(activity);
        this.b = new fm0(320L, this, t43.h);
        this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm4(pd5 pd5Var, Context context) {
        super(context);
        this.d = pd5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public sm4(Context context) {
        super(context);
        this.b = new za9(0, false);
        this.c = new hs4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm4(x3c x3cVar, Context context, kqb kqbVar) {
        super(context);
        this.d = x3cVar;
        this.c = kqbVar;
        this.b = new rm(this, kqbVar);
        x3cVar.e.setCallback(this);
    }

    public sm4(Context context, y09 y09Var) {
        super(context);
        z09 z09Var = new z09();
        this.b = z09Var;
        this.d = new snc(this, (byte) 9);
        if (z09Var.y != -16777216 || z09Var.z == null) {
            z09Var.y = -16777216;
            z09Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = y09Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm4(u95 u95Var, LaunchActivity launchActivity, sb sbVar) {
        super(launchActivity);
        this.d = u95Var;
        this.c = sbVar;
        this.b = new int[2];
    }
}
