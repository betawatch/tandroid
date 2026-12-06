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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g91 extends FrameLayout implements wa4 {
    public final /* synthetic */ byte a = 3;
    public Object b;
    public Object c;
    public Object d;

    public g91(nvb nvbVar, Context context, boolean z) {
        super(context);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(23.0f));
        addView(gf0Var, n0f.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new fp2(context, nvbVar), n0f.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        er8.v(textView, 1, 16.0f);
        qwb.X(textView, svb.j5, nvbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, n0f.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.z6, nvbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, n0f.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        xa4 xa4Var = (xa4) this.c;
        CharSequence text = textView.getText();
        float measureText = (text != null ? textView.getPaint().measureText(text, 0, text.length()) : 0.0f) + ul.M(32.0f);
        if (z && xa4Var.f > 0.0f) {
            xa4Var.a(measureText);
        } else {
            xa4Var.c(measureText);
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
                ah5 ah5Var = (ah5) this.c;
                paint.setColor(ah5Var.getThemedColor(svb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                ah5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                float width = getWidth() - (ul.O(5.0f) * 2.0f);
                gt8 gt8Var = (gt8) this.c;
                float O = (width - ul.O((gt8Var.b - 1) << 1)) / gt8Var.b;
                int i2 = 0;
                float O2 = ul.O(5.0f);
                while (i2 < gt8Var.b) {
                    rectF2.set(O2, ul.O(8.0f), O2 + O, ul.O(10.0f));
                    paint2.setAlpha(i2 < gt8Var.b - 1 ? yt7.d4 : yt7.Q1);
                    canvas.drawRoundRect(rectF2, ul.O(1.0f), ul.O(1.0f), paint2);
                    O2 += ul.O(2.0f) + O;
                    i2++;
                }
                break;
            case 11:
                c9c c9cVar = (c9c) this.d;
                zn znVar = c9cVar.f;
                float i3 = znVar.i();
                int i4 = (i3 > 0.0f ? 1 : (i3 == 0.0f ? 0 : -1));
                boolean z = i4 > 0;
                float T1 = ul.T1(0.5f, 1.0f, i3) * c9cVar.M;
                float M = ul.M(10.0f);
                float M2 = ul.M(8.33f);
                float width2 = (getWidth() / 2.0f) + ul.M(12.0f);
                float M3 = ul.M(12.0f);
                float max = Math.max(M2 + M2, znVar.c() + ul.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i = i4;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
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
                    RectF rectF3 = ul.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - ul.M(1.33f), f5 - f, f6 + f2 + ul.M(1.33f), f5 + f);
                    ul.g3(rectF3, i3, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i3;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i > 0) {
                    canvas2.save();
                    canvas2.scale(T1, T1, f2, f5);
                    RectF rectF4 = ul.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    kn knVar = (kn) this.c;
                    knVar.setColor(svb.r1(i3, knVar.b.a(svb.w0(c9cVar.G, knVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, knVar);
                    znVar.p(rectF4);
                    znVar.C = (int) (i3 * 255.0f);
                    znVar.draw(canvas2);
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
                m55 m55Var = (m55) this.b;
                m55 m55Var2 = (m55) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                sp2 sp2Var = (sp2) this.d;
                if (view == sp2Var.e) {
                    int i = svb.a7;
                    m55Var.b(sp2Var.getThemedColor(i));
                    m55Var.setBounds(0, 0, getWidth(), ul.m);
                    m55Var.draw(canvas);
                    float R0 = ul.R0(ul.n);
                    if (R0 > 0.0f) {
                        m55Var2.setAlpha((int) (R0 * 255.0f));
                        m55Var2.b(sp2Var.getThemedColor(i));
                        m55Var2.setBounds(0, getHeight() - ul.n, getWidth(), getHeight());
                        m55Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((v6b) this.d).e > 1) {
                    paint.setColor(svb.w0(svb.d6, (nvb) this.c));
                    RectF rectF = ul.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-ul.M(1.66f), -ul.M(1.66f));
                    canvas.drawRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                bgb bgbVar = ((dgb) this.d).f;
                if (view != bgbVar) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.translate(((zm) this.b).e(false, view.getX()), ((zm) this.c).e(false, view.getY()));
                bgbVar.a(canvas);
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
                float min = Math.min(((xa4) this.c).f, getWidth() - ul.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (ul.M(38.0f) / 2.0f), width + f, (ul.M(38.0f) / 2.0f) + height);
                int M = ul.M(6.0f);
                lm0 lm0Var = (lm0) this.b;
                lm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                lm0Var.draw(canvas);
                break;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(svb.x0(null, svb.p7, false));
                canvas.save();
                float measuredWidth = getMeasuredWidth();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((measuredWidth - textPaint.measureText("500")) - ul.M(8.0f), ul.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-ul.M(6.0f), -ul.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + ul.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - ul.O(2.0f), textPaint);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                return ((c9c) this.d).f == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    public /* synthetic */ g91(Context context) {
        super(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(gt8 gt8Var, Context context) {
        super(context);
        this.c = gt8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(dgb dgbVar, Context context) {
        super(context);
        this.d = dgbVar;
        n63 n63Var = n63.h;
        this.b = new zm(this, 0L, 350L, n63Var);
        this.c = new zm(this, 0L, 350L, n63Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(sp2 sp2Var, Context context) {
        super(context);
        this.d = sp2Var;
        this.b = new m55(2);
        this.c = new m55(8);
    }

    public g91(v9b v9bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        qwb.s(imageView, svb.Di, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(ul.o());
        qwb.X(textView, svb.G6, v9bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, n0f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qwb.X(textView2, svb.y6, v9bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, n0f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(w96 w96Var, Context context) {
        super(context);
        this.d = w96Var;
        u96 u96Var = new u96(this, context);
        this.c = u96Var;
        LinearLayout j = to9.j(context, 0);
        addView(j, n0f.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        j.addView(u96Var, n0f.o(-2, -1));
        j.addView(textView, n0f.r(-2, -2, 16));
        setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        u96Var.a(false);
    }

    public g91(p91 p91Var, Context context) {
        super(context);
        nvb nvbVar;
        this.c = new xa4(0, this, n63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        lm0 c = p91Var.getBaseSimpleGlass().c.c(this, null, false);
        nvbVar = ((e) p91Var).resourceProvider;
        c.q(c2e.l(nvbVar));
        c.r(ul.M(6.0f));
        c.s(ul.M(19.0f));
        this.b = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(ah5 ah5Var, Context context) {
        super(context);
        this.c = ah5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(c9c c9cVar, Context context, nvb nvbVar) {
        super(context);
        this.d = c9cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new kn(this, nvbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        c9cVar.f.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(v6b v6bVar, Context context, nvb nvbVar) {
        super(context);
        this.d = v6bVar;
        this.c = nvbVar;
        this.b = new Paint(1);
    }
}
