// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ga1 extends FrameLayout implements df4 {
    public final /* synthetic */ byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public ga1(f6c f6cVar, Context context, boolean z) {
        super(context);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(23.0f));
        addView(xf0Var, zdf.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new ar2(context, f6cVar), zdf.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        wz8.w(textView, 1, 16.0f);
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, zdf.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.t6, f6cVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, zdf.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        ef4 ef4Var = (ef4) this.c;
        CharSequence text = textView.getText();
        float measureText = (text != null ? textView.getPaint().measureText(text, 0, text.length()) : 0.0f) + cm.M(32.0f);
        if (z && ef4Var.f > 0.0f) {
            ef4Var.a(measureText);
        } else {
            ef4Var.c(measureText);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        Canvas canvas2;
        float f4;
        float f5;
        switch (this.a) {
            case 3:
                Paint paint = (Paint) this.b;
                xn5 xn5Var = (xn5) this.c;
                paint.setColor(xn5Var.getThemedColor(j6c.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                xn5Var.u0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                float width = getWidth() - (cm.O(5.0f) * 2.0f);
                b29 b29Var = (b29) this.c;
                float O = (width - cm.O((b29Var.b - 1) << 1)) / b29Var.b;
                int i2 = 0;
                float O2 = cm.O(5.0f);
                while (i2 < b29Var.b) {
                    rectF2.set(O2, cm.O(8.0f), O2 + O, cm.O(10.0f));
                    paint2.setAlpha(i2 < b29Var.b - 1 ? v18.d4 : v18.Q1);
                    canvas.drawRoundRect(rectF2, cm.O(1.0f), cm.O(1.0f), paint2);
                    O2 += cm.O(2.0f) + O;
                    i2++;
                }
                break;
            case 11:
                dkc dkcVar = (dkc) this.d;
                jo joVar = dkcVar.f;
                float i3 = joVar.i();
                int i4 = (i3 > 0.0f ? 1 : (i3 == 0.0f ? 0 : -1));
                boolean z = i4 > 0;
                float U1 = cm.U1(0.5f, 1.0f, i3) * dkcVar.P;
                float M = cm.M(10.0f);
                float M2 = cm.M(8.33f);
                float width2 = (getWidth() / 2.0f) + cm.M(12.0f);
                float M3 = cm.M(12.0f);
                float max = Math.max(M2 + M2, joVar.c() + cm.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i = i4;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
                } else {
                    f = M;
                    f2 = width2;
                    f3 = 2.0f;
                    i = i4;
                    canvas2 = canvas;
                    f4 = M2;
                    f5 = M3;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF3 = cm.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - cm.M(1.33f), f5 - f, f6 + f2 + cm.M(1.33f), f5 + f);
                    cm.h3(rectF3, i3, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i3;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i > 0) {
                    canvas2.save();
                    canvas2.scale(U1, U1, f2, f5);
                    RectF rectF4 = cm.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    sn snVar = (sn) this.c;
                    snVar.setColor(j6c.p1(i3, snVar.b.a(j6c.u0(dkcVar.J, snVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, snVar);
                    joVar.p(rectF4);
                    joVar.C = (int) (i3 * 255.0f);
                    joVar.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() != 0 || ((RectF) this.d).contains(motionEvent.getX(), motionEvent.getY())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                zb5 zb5Var = (zb5) this.b;
                zb5 zb5Var2 = (zb5) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                nr2 nr2Var = (nr2) this.d;
                if (view == nr2Var.e) {
                    int i = j6c.U6;
                    zb5Var.b(nr2Var.getThemedColor(i));
                    zb5Var.setBounds(0, 0, getWidth(), cm.m);
                    zb5Var.draw(canvas);
                    float S0 = cm.S0(cm.n);
                    if (S0 > 0.0f) {
                        zb5Var2.setAlpha((int) (S0 * 255.0f));
                        zb5Var2.b(nr2Var.getThemedColor(i));
                        zb5Var2.setBounds(0, getHeight() - cm.n, getWidth(), getHeight());
                        zb5Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((zgb) this.d).e > 1) {
                    paint.setColor(j6c.u0(j6c.X5, (f6c) this.c));
                    RectF rectF = cm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-cm.M(1.66f), -cm.M(1.66f));
                    canvas.drawRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                gqb gqbVar = ((iqb) this.d).f;
                if (view != gqbVar) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.translate(((hn) this.b).e(false, view.getX()), ((hn) this.c).e(false, view.getY()));
                gqbVar.a(canvas);
                canvas.restore();
                return true;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                float min = Math.min(((ef4) this.c).f, getWidth() - cm.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (cm.M(38.0f) / 2.0f), width + f, (cm.M(38.0f) / 2.0f) + height);
                int M = cm.M(6.0f);
                hn0 hn0Var = (hn0) this.b;
                hn0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                hn0Var.draw(canvas);
                break;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(j6c.v0(null, j6c.j7, false));
                canvas.save();
                float measuredWidth = getMeasuredWidth();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((measuredWidth - textPaint.measureText("500")) - cm.M(8.0f), cm.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-cm.M(6.0f), -cm.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + cm.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - cm.O(2.0f), textPaint);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                return ((dkc) this.d).f == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
    }

    public /* synthetic */ ga1(Context context) {
        super(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(b29 b29Var, Context context) {
        super(context);
        this.c = b29Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(iqb iqbVar, Context context) {
        super(context);
        this.d = iqbVar;
        i83 i83Var = i83.h;
        this.b = new hn(this, 0L, 350L, i83Var);
        this.c = new hn(this, 0L, 350L, i83Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(nr2 nr2Var, Context context) {
        super(context);
        this.d = nr2Var;
        this.b = new zb5(2);
        this.c = new zb5(8);
    }

    public ga1(xjb xjbVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        m7c.s(imageView, j6c.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, xjbVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, zdf.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        m7c.X(textView2, j6c.s6, xjbVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, zdf.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public ga1(pa1 pa1Var, Context context) {
        super(context);
        f6c f6cVar;
        this.c = new ef4(0, this, i83.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        hn0 c = pa1Var.getBaseSimpleGlass().c.c(this, null, false);
        f6cVar = ((e) pa1Var).resourceProvider;
        c.q(pfe.l(f6cVar));
        c.r(cm.M(6.0f));
        c.s(cm.M(19.0f));
        this.b = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(gh6 gh6Var, Context context) {
        super(context);
        this.d = gh6Var;
        eh6 eh6Var = new eh6(this, context);
        this.c = eh6Var;
        LinearLayout k = le9.k(context, 0);
        addView(k, zdf.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        k.addView(eh6Var, zdf.o(-2, -1));
        k.addView(textView, zdf.r(-2, -2, 16));
        setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        eh6Var.a(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(xn5 xn5Var, Context context) {
        super(context);
        this.c = xn5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(dkc dkcVar, Context context, f6c f6cVar) {
        super(context);
        this.d = dkcVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new sn(this, f6cVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        dkcVar.f.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(zgb zgbVar, Context context, f6c f6cVar) {
        super(context);
        this.d = zgbVar;
        this.c = f6cVar;
        this.b = new Paint(1);
    }
}
