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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class b91 extends FrameLayout implements ta4 {
    public final /* synthetic */ byte a = 7;
    public Object b;
    public Object c;
    public Object d;

    public b91(stb stbVar, Context context, boolean z) {
        super(context);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(23.0f));
        addView(bf0Var, sye.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new bp2(context, stbVar), sye.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        op8.v(textView, 1, 16.0f);
        uub.X(textView, wtb.j5, stbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, sye.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.z6, stbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, sye.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        ua4 ua4Var = (ua4) this.c;
        CharSequence text = textView.getText();
        float measureText = (text != null ? textView.getPaint().measureText(text, 0, text.length()) : 0.0f) + pl.M(32.0f);
        if (z && ua4Var.f > 0.0f) {
            ua4Var.a(measureText);
        } else {
            ua4Var.c(measureText);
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
                ng5 ng5Var = (ng5) this.c;
                paint.setColor(ng5Var.getThemedColor(wtb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                ng5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                float width = getWidth() - (pl.O(5.0f) * 2.0f);
                qr8 qr8Var = (qr8) this.c;
                float O = (width - pl.O((qr8Var.b - 1) << 1)) / qr8Var.b;
                int i2 = 0;
                float O2 = pl.O(5.0f);
                while (i2 < qr8Var.b) {
                    rectF2.set(O2, pl.O(8.0f), O2 + O, pl.O(10.0f));
                    paint2.setAlpha(i2 < qr8Var.b - 1 ? es7.d4 : es7.Q1);
                    canvas.drawRoundRect(rectF2, pl.O(1.0f), pl.O(1.0f), paint2);
                    O2 += pl.O(2.0f) + O;
                    i2++;
                }
                break;
            case 11:
                i7c i7cVar = (i7c) this.d;
                un unVar = i7cVar.f;
                float i3 = unVar.i();
                int i4 = (i3 > 0.0f ? 1 : (i3 == 0.0f ? 0 : -1));
                boolean z = i4 > 0;
                float T1 = pl.T1(0.5f, 1.0f, i3) * i7cVar.M;
                float M = pl.M(10.0f);
                float M2 = pl.M(8.33f);
                float width2 = (getWidth() / 2.0f) + pl.M(12.0f);
                float M3 = pl.M(12.0f);
                float max = Math.max(M2 + M2, unVar.c() + pl.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i = i4;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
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
                    RectF rectF3 = pl.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - pl.M(1.33f), f5 - f, f6 + f2 + pl.M(1.33f), f5 + f);
                    pl.g3(rectF3, i3, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i3;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i > 0) {
                    canvas2.save();
                    canvas2.scale(T1, T1, f2, f5);
                    RectF rectF4 = pl.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    fn fnVar = (fn) this.c;
                    fnVar.setColor(wtb.p1(i3, fnVar.b.a(wtb.v0(i7cVar.G, fnVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, fnVar);
                    unVar.p(rectF4);
                    unVar.C = (int) (i3 * 255.0f);
                    unVar.draw(canvas2);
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
                y45 y45Var = (y45) this.b;
                y45 y45Var2 = (y45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                op2 op2Var = (op2) this.d;
                if (view == op2Var.e) {
                    int i = wtb.a7;
                    y45Var.b(op2Var.getThemedColor(i));
                    y45Var.setBounds(0, 0, getWidth(), pl.m);
                    y45Var.draw(canvas);
                    float R0 = pl.R0(pl.n);
                    if (R0 > 0.0f) {
                        y45Var2.setAlpha((int) (R0 * 255.0f));
                        y45Var2.b(op2Var.getThemedColor(i));
                        y45Var2.setBounds(0, getHeight() - pl.n, getWidth(), getHeight());
                        y45Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((a5b) this.d).e > 1) {
                    paint.setColor(wtb.v0(wtb.d6, (stb) this.c));
                    RectF rectF = pl.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-pl.M(1.66f), -pl.M(1.66f));
                    canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                deb debVar = ((feb) this.d).f;
                if (view != debVar) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.translate(((um) this.b).e(false, view.getX()), ((um) this.c).e(false, view.getY()));
                debVar.a(canvas);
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
                float min = Math.min(((ua4) this.c).f, getWidth() - pl.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (pl.M(38.0f) / 2.0f), width + f, (pl.M(38.0f) / 2.0f) + height);
                int M = pl.M(6.0f);
                hm0 hm0Var = (hm0) this.b;
                hm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                hm0Var.draw(canvas);
                break;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(wtb.w0(null, wtb.p7, false));
                canvas.save();
                float measuredWidth = getMeasuredWidth();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((measuredWidth - textPaint.measureText("500")) - pl.M(8.0f), pl.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-pl.M(6.0f), -pl.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + pl.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - pl.O(2.0f), textPaint);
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
                return ((i7c) this.d).f == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public /* synthetic */ b91(Context context) {
        super(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(qr8 qr8Var, Context context) {
        super(context);
        this.c = qr8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(feb febVar, Context context) {
        super(context);
        this.d = febVar;
        k63 k63Var = k63.h;
        this.b = new um(this, 0L, 350L, k63Var);
        this.c = new um(this, 0L, 350L, k63Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(op2 op2Var, Context context) {
        super(context);
        this.d = op2Var;
        this.b = new y45(2);
        this.c = new y45(8);
    }

    public b91(z7b z7bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        uub.s(imageView, wtb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, sye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, z7bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        uub.X(textView2, wtb.y6, z7bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, sye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(h96 h96Var, Context context) {
        super(context);
        this.d = h96Var;
        f96 f96Var = new f96(this, context);
        this.c = f96Var;
        LinearLayout i = ep9.i(context, 0);
        addView(i, sye.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        i.addView(f96Var, sye.o(-2, -1));
        i.addView(textView, sye.r(-2, -2, 16));
        setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        f96Var.a(false);
    }

    public b91(k91 k91Var, Context context) {
        super(context);
        stb stbVar;
        this.c = new ua4(0, this, k63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        hm0 c = k91Var.getBaseSimpleGlass().c.c(this, null, false);
        stbVar = ((e) k91Var).resourceProvider;
        c.q(h0e.l(stbVar));
        c.r(pl.M(6.0f));
        c.s(pl.M(19.0f));
        this.b = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(ng5 ng5Var, Context context) {
        super(context);
        this.c = ng5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(i7c i7cVar, Context context, stb stbVar) {
        super(context);
        this.d = i7cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new fn(this, stbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        i7cVar.f.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(a5b a5bVar, Context context, stb stbVar) {
        super(context);
        this.d = a5bVar;
        this.c = stbVar;
        this.b = new Paint(1);
    }
}
