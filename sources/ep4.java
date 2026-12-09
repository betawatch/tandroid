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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ep4 extends View {
    public final /* synthetic */ byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep4(gp4 gp4Var, Activity activity) {
        super(activity);
        this.d = gp4Var;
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
            case 1:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.c;
                ke5 ke5Var = (ke5) this.d;
                Matrix matrix = ke5Var.f;
                if (ke5Var.h <= 0.0f || ke5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / ke5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ke5Var.e.setLocalMatrix(matrix);
                    ke5Var.d.setAlpha((int) (ke5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ke5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    ke5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((le5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), ke5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 2:
                super.dispatchDraw(canvas);
                int M = bm.M(48.0f);
                ei5 ei5Var = (ei5) this.d;
                int i = M + ((int) ei5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(ei5Var.getThemedColor(nwb.s8));
                RectF rectF = (RectF) this.c;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) ei5Var).actionBar;
                rectF.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                ei5Var.n0(canvas, rectF, paint);
                break;
            case 3:
            default:
                super.dispatchDraw(canvas);
                break;
            case 4:
                s9c s9cVar = (s9c) this.d;
                ho hoVar = s9cVar.e;
                float i2 = hoVar.i();
                if (i2 > 0.0f) {
                    float U1 = bm.U1(0.6f, 1.0f, i2);
                    float max = Math.max(bm.M(16.66f), hoVar.c() + bm.M(10.0f));
                    RectF rectF2 = bm.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
                    float M2 = bm.M(8.33f);
                    float M3 = bm.M(8.33f);
                    rn rnVar = (rn) obj;
                    rnVar.setColor(rnVar.b.a(nwb.w0(s9cVar.J, rnVar.a), false));
                    textColor = s9cVar.getTextColor();
                    rnVar.setColor(vo2.f(s9cVar.G, rnVar.getColor(), textColor));
                    rnVar.setAlpha((int) (rnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, M2, M3, rnVar);
                    hoVar.p(rectF2);
                    hoVar.C = (int) (i2 * 255.0f);
                    hoVar.u(nwb.w0(nwb.W8, (iwb) this.c));
                    hoVar.draw(canvas);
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
                viewTreeObserver.addOnDrawListener((uu4) this.c);
                break;
            case 6:
                super.onAttachedToWindow();
                if (((a79) this.c) != null) {
                    postDelayed((inc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((uu4) this.c);
                }
                this.d = null;
                break;
            case 6:
                super.onDetachedFromWindow();
                inc incVar = (inc) this.d;
                removeCallbacks(incVar);
                incVar.run();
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
                float M = bm.M(10.0f);
                float M2 = (width - M) - bm.M(10.0f);
                float height = getHeight() - bm.M(8.0f);
                gp4 gp4Var = (gp4) this.d;
                float f = gp4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * gp4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((nn0) obj).e;
                mt3.b(canvas, (Drawable) this.c, 1.0f - f2);
                mt3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((ug9) obj).iterator();
                    while (it.hasNext()) {
                        ((p35) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                b79 b79Var = (b79) obj;
                b79Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (b79Var.o < 1.0f || b79Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(bm.M(16.66f), ((s9c) this.d).e.d + bm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), TLObject.FLAG_30));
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
                mt3.d((Drawable) this.c, f, f2, 17);
                mt3.d((Drawable) this.d, f, f2, 17);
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
                return ((s9c) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public ep4(Activity activity) {
        super(activity);
        this.b = new nn0(320L, this, t63.h);
        this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
        this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep4(ei5 ei5Var, Context context) {
        super(context);
        this.d = ei5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public ep4(Context context) {
        super(context);
        this.b = new ug9(0, false);
        this.c = new uu4(this, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep4(s9c s9cVar, Context context, iwb iwbVar) {
        super(context);
        this.d = s9cVar;
        this.c = iwbVar;
        this.b = new rn(this, iwbVar);
        s9cVar.e.setCallback(this);
    }

    public ep4(Context context, a79 a79Var) {
        super(context);
        b79 b79Var = new b79();
        this.b = b79Var;
        this.d = new inc(this, (byte) 26);
        if (b79Var.y != -16777216 || b79Var.z == null) {
            b79Var.y = -16777216;
            b79Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = a79Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep4(ke5 ke5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = ke5Var;
        this.c = wbVar;
        this.b = new int[2];
    }
}
