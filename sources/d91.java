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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d91 extends FrameLayout implements v94 {
    public final /* synthetic */ byte a = 8;
    public Object b;
    public Object c;
    public Object d;

    public d91(wqb wqbVar, Context context, boolean z) {
        super(context);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(23.0f));
        addView(df0Var, dve.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new ro2(context, wqbVar), dve.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        um8.v(textView, 1, 16.0f);
        asb.X(textView, brb.j5, wqbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, dve.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.z6, wqbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, dve.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        w94 w94Var = (w94) this.c;
        CharSequence text = textView.getText();
        float measureText = (text != null ? textView.getPaint().measureText(text, 0, text.length()) : 0.0f) + hm.L(32.0f);
        if (z && w94Var.f > 0.0f) {
            w94Var.a(measureText);
        } else {
            w94Var.c(measureText);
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
                le5 le5Var = (le5) this.c;
                paint.setColor(le5Var.getThemedColor(brb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                le5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                float width = getWidth() - (hm.N(5.0f) * 2.0f);
                xo8 xo8Var = (xo8) this.c;
                float N = (width - hm.N((xo8Var.b - 1) << 1)) / xo8Var.b;
                int i2 = 0;
                float N2 = hm.N(5.0f);
                while (i2 < xo8Var.b) {
                    rectF2.set(N2, hm.N(8.0f), N2 + N, hm.N(10.0f));
                    paint2.setAlpha(i2 < xo8Var.b - 1 ? op7.d4 : op7.Q1);
                    canvas.drawRoundRect(rectF2, hm.N(1.0f), hm.N(1.0f), paint2);
                    N2 += hm.N(2.0f) + N;
                    i2++;
                }
                break;
            case 11:
                l4c l4cVar = (l4c) this.d;
                io ioVar = l4cVar.f;
                float i3 = ioVar.i();
                int i4 = (i3 > 0.0f ? 1 : (i3 == 0.0f ? 0 : -1));
                boolean z = i4 > 0;
                float R1 = hm.R1(0.5f, 1.0f, i3) * l4cVar.M;
                float L = hm.L(10.0f);
                float L2 = hm.L(8.33f);
                float width2 = (getWidth() / 2.0f) + hm.L(12.0f);
                float L3 = hm.L(12.0f);
                float max = Math.max(L2 + L2, ioVar.c() + hm.L(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = L2;
                    i = i4;
                    f5 = L3;
                    f2 = width2;
                    f = L;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
                } else {
                    f = L;
                    f2 = width2;
                    f3 = 2.0f;
                    i = i4;
                    canvas2 = canvas;
                    f4 = L2;
                    f5 = L3;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF3 = hm.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - hm.L(1.33f), f5 - f, f6 + f2 + hm.L(1.33f), f5 + f);
                    hm.e3(rectF3, i3, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i3;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i > 0) {
                    canvas2.save();
                    canvas2.scale(R1, R1, f2, f5);
                    RectF rectF4 = hm.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    sn snVar = (sn) this.c;
                    snVar.setColor(brb.p1(i3, snVar.b.a(brb.v0(l4cVar.G, snVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, snVar);
                    ioVar.p(rectF4);
                    ioVar.C = (int) (i3 * 255.0f);
                    ioVar.draw(canvas2);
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
                f35 f35Var = (f35) this.b;
                f35 f35Var2 = (f35) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                dp2 dp2Var = (dp2) this.d;
                if (view == dp2Var.e) {
                    int i = brb.a7;
                    f35Var.b(dp2Var.getThemedColor(i));
                    f35Var.setBounds(0, 0, getWidth(), hm.m);
                    f35Var.draw(canvas);
                    float Q0 = hm.Q0(hm.n);
                    if (Q0 > 0.0f) {
                        f35Var2.setAlpha((int) (Q0 * 255.0f));
                        f35Var2.b(dp2Var.getThemedColor(i));
                        f35Var2.setBounds(0, getHeight() - hm.n, getWidth(), getHeight());
                        f35Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((c2b) this.d).e > 1) {
                    paint.setColor(brb.v0(brb.d6, (wqb) this.c));
                    RectF rectF = hm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-hm.L(1.66f), -hm.L(1.66f));
                    canvas.drawRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                gbb gbbVar = ((ibb) this.d).f;
                if (view != gbbVar) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.translate(((mn) this.b).e(false, view.getX()), ((mn) this.c).e(false, view.getY()));
                gbbVar.a(canvas);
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
                float min = Math.min(((w94) this.c).f, getWidth() - hm.L(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (hm.L(38.0f) / 2.0f), width + f, (hm.L(38.0f) / 2.0f) + height);
                int L = hm.L(6.0f);
                jm0 jm0Var = (jm0) this.b;
                jm0Var.setBounds(((int) rectF.left) - L, ((int) rectF.top) - L, ((int) rectF.right) + L, ((int) rectF.bottom) + L);
                jm0Var.draw(canvas);
                break;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(brb.w0(null, brb.p7, false));
                canvas.save();
                float measuredWidth = getMeasuredWidth();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((measuredWidth - textPaint.measureText("500")) - hm.L(8.0f), hm.N(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-hm.L(6.0f), -hm.L(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + hm.L(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - hm.N(2.0f), textPaint);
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
                return ((l4c) this.d).f == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // v94
    public final void X(float f, int i) {
    }

    public /* synthetic */ d91(Context context) {
        super(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(xo8 xo8Var, Context context) {
        super(context);
        this.c = xo8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(ibb ibbVar, Context context) {
        super(context);
        this.d = ibbVar;
        r53 r53Var = r53.h;
        this.b = new mn(this, 0L, 350L, r53Var);
        this.c = new mn(this, 0L, 350L, r53Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(dp2 dp2Var, Context context) {
        super(context);
        this.d = dp2Var;
        this.b = new f35(2);
        this.c = new f35(8);
    }

    public d91(a5b a5bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        asb.s(imageView, brb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(hm.o());
        asb.X(textView, brb.G6, a5bVar.J0);
        textView.setTextSize(1, 14.0f);
        addView(textView, dve.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        asb.X(textView2, brb.y6, a5bVar.J0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, dve.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(g76 g76Var, Context context) {
        super(context);
        this.d = g76Var;
        e76 e76Var = new e76(this, context);
        this.c = e76Var;
        LinearLayout j = mk9.j(context, 0);
        addView(j, dve.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        j.addView(e76Var, dve.o(-2, -1));
        j.addView(textView, dve.r(-2, -2, 16));
        setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        e76Var.a(false);
    }

    public d91(m91 m91Var, Context context) {
        super(context);
        wqb wqbVar;
        this.c = new w94(0, this, r53.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        jm0 c = m91Var.getBaseSimpleGlass().c.c(this, null, false);
        wqbVar = ((e) m91Var).resourceProvider;
        c.q(swd.l(wqbVar));
        c.r(hm.L(6.0f));
        c.s(hm.L(19.0f));
        this.b = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(le5 le5Var, Context context) {
        super(context);
        this.c = le5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(l4c l4cVar, Context context, wqb wqbVar) {
        super(context);
        this.d = l4cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new sn(this, wqbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        l4cVar.f.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(c2b c2bVar, Context context, wqb wqbVar) {
        super(context);
        this.d = c2bVar;
        this.c = wqbVar;
        this.b = new Paint(1);
    }
}
