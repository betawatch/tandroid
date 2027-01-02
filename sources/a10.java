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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a10 extends FrameLayout implements s84 {
    public final /* synthetic */ byte a = 7;
    public Object b;
    public Object c;
    public Object d;

    public a10(ave aveVar, Context context, boolean z) {
        super(context);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(23.0f));
        addView(vf0Var, f2i.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new xm2(context, aveVar), f2i.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        qm8.w(textView, 1, 16.0f);
        fwe.X(textView, eve.d5, aveVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, f2i.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, eve.t6, aveVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, f2i.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        t84 t84Var = (t84) this.d;
        CharSequence text = textView.getText();
        float measureText = (text != null ? textView.getPaint().measureText(text, 0, text.length()) : 0.0f) + pm.M(32.0f);
        if (z && t84Var.f > 0.0f) {
            t84Var.a(measureText);
        } else {
            t84Var.c(measureText);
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
            case 0:
                RectF rectF = (RectF) this.c;
                super.dispatchDraw(canvas);
                f10 f10Var = (f10) this.d;
                b10 b10Var = f10Var.U1;
                FrameLayout frameLayout = b10Var.b;
                RectF rectF2 = (RectF) this.b;
                if (vrf.c(frameLayout, this, rectF2) && vrf.c(f10Var.V1, this, rectF)) {
                    float M = rectF.right - pm.M(32.0f);
                    float centerY = rectF.centerY() - pm.M(16.0f);
                    if (!rectF2.isEmpty()) {
                        canvas.save();
                        canvas.translate(M, centerY);
                        canvas.scale(pm.M(32.0f) / rectF2.width(), pm.M(32.0f) / rectF2.height());
                        b10Var.b.draw(canvas);
                        canvas.restore();
                        break;
                    }
                }
                break;
            case 4:
                Paint paint = (Paint) this.c;
                qe5 qe5Var = (qe5) this.d;
                paint.setColor(qe5Var.getThemedColor(eve.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF3 = (RectF) this.b;
                rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF3.offset(0.0f, getTop());
                qe5Var.v0(canvas, rectF3, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                RectF rectF4 = (RectF) this.b;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.c;
                paint2.setColor(-1);
                float width = getWidth() - (pm.O(5.0f) * 2.0f);
                oo8 oo8Var = (oo8) this.d;
                float O = (width - pm.O((oo8Var.b - 1) << 1)) / oo8Var.b;
                int i2 = 0;
                float O2 = pm.O(5.0f);
                while (i2 < oo8Var.b) {
                    rectF4.set(O2, pm.O(8.0f), O2 + O, pm.O(10.0f));
                    paint2.setAlpha(i2 < oo8Var.b - 1 ? jq7.d4 : jq7.Q1);
                    canvas.drawRoundRect(rectF4, pm.O(1.0f), pm.O(1.0f), paint2);
                    O2 += pm.O(2.0f) + O;
                    i2++;
                }
                break;
            case 12:
                b8f b8fVar = (b8f) this.d;
                wo woVar = b8fVar.f;
                float i3 = woVar.i();
                int i4 = (i3 > 0.0f ? 1 : (i3 == 0.0f ? 0 : -1));
                boolean z = i4 > 0;
                float V1 = pm.V1(0.5f, 1.0f, i3) * b8fVar.P;
                float M2 = pm.M(10.0f);
                float M3 = pm.M(8.33f);
                float width2 = (getWidth() / 2.0f) + pm.M(12.0f);
                float M4 = pm.M(12.0f);
                float max = Math.max(M3 + M3, woVar.c() + pm.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M3;
                    i = i4;
                    f5 = M4;
                    f2 = width2;
                    f = M2;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
                } else {
                    f = M2;
                    f2 = width2;
                    f3 = 2.0f;
                    i = i4;
                    canvas2 = canvas;
                    f4 = M3;
                    f5 = M4;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF5 = pm.P;
                    float f6 = max / f3;
                    rectF5.set((f2 - f6) - pm.M(1.33f), f5 - f, f6 + f2 + pm.M(1.33f), f5 + f);
                    pm.j3(rectF5, i3, rectF5.centerX(), rectF5.centerY());
                    float f7 = f * i3;
                    canvas2.drawRoundRect(rectF5, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF6 = pm.P;
                    float f8 = max / f3;
                    rectF6.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    go goVar = (go) this.c;
                    goVar.setColor(eve.q1(i3, goVar.b.a(eve.u0(b8fVar.J, goVar.a), false)));
                    canvas2.drawRoundRect(rectF6, f4, f4, goVar);
                    woVar.p(rectF6);
                    woVar.C = (int) (i3 * 255.0f);
                    woVar.draw(canvas2);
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
            case 1:
                if (motionEvent.getAction() != 0 || ((RectF) this.b).contains(motionEvent.getX(), motionEvent.getY())) {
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
            case 3:
                j45 j45Var = (j45) this.b;
                j45 j45Var2 = (j45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                kn2 kn2Var = (kn2) this.d;
                if (view == kn2Var.e) {
                    int i = eve.U6;
                    j45Var.b(kn2Var.getThemedColor(i));
                    j45Var.setBounds(0, 0, getWidth(), pm.m);
                    j45Var.draw(canvas);
                    float T0 = pm.T0(pm.n);
                    if (T0 > 0.0f) {
                        j45Var2.setAlpha((int) (T0 * 255.0f));
                        j45Var2.b(kn2Var.getThemedColor(i));
                        j45Var2.setBounds(0, getHeight() - pm.n, getWidth(), getHeight());
                        j45Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 8:
                Paint paint = (Paint) this.b;
                if (((ixa) this.d).e > 1) {
                    paint.setColor(eve.u0(eve.X5, (ave) this.c));
                    RectF rectF = pm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-pm.M(1.66f), -pm.M(1.66f));
                    canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 10:
                z5b z5bVar = ((b6b) this.d).f;
                if (view != z5bVar) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.save();
                canvas.translate(((un) this.b).f(false, view.getX()), ((un) this.c).f(false, view.getY()));
                z5bVar.a(canvas);
                canvas.restore();
                return true;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                float min = Math.min(((t84) this.d).f, getWidth() - pm.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.b;
                float f = min / 2.0f;
                rectF.set(width - f, height - (pm.M(38.0f) / 2.0f), width + f, (pm.M(38.0f) / 2.0f) + height);
                int M = pm.M(6.0f);
                zm0 zm0Var = (zm0) this.c;
                zm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                zm0Var.draw(canvas);
                break;
            case 11:
                super.onDraw(canvas);
                Paint paint = (Paint) this.c;
                paint.setColor(eve.v0(null, eve.j7, false));
                canvas.save();
                float measuredWidth = getMeasuredWidth();
                TextPaint textPaint = (TextPaint) this.d;
                canvas.translate((measuredWidth - textPaint.measureText("500")) - pm.M(8.0f), pm.O(7.0f));
                RectF rectF2 = (RectF) this.b;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-pm.M(6.0f), -pm.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + pm.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - pm.O(2.0f), textPaint);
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
            case 12:
                return ((b8f) this.d).f == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    public /* synthetic */ a10(Context context) {
        super(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(oo8 oo8Var, Context context) {
        super(context);
        this.d = oo8Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.c = paint;
        this.d = textPaint;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(f10 f10Var, Context context) {
        super(context);
        this.d = f10Var;
        this.b = new RectF();
        this.c = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(b6b b6bVar, Context context) {
        super(context);
        this.d = b6bVar;
        q33 q33Var = q33.h;
        this.b = new un(this, 0L, 350L, q33Var);
        this.c = new un(this, 0L, 350L, q33Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(kn2 kn2Var, Context context) {
        super(context);
        this.d = kn2Var;
        this.b = new j45(2);
        this.c = new j45(8);
    }

    public a10(zza zzaVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        fwe.s(imageView, eve.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pm.o());
        fwe.X(textView, eve.A6, zzaVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, f2i.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        fwe.X(textView2, eve.s6, zzaVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, f2i.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public a10(k91 k91Var, Context context) {
        super(context);
        ave aveVar;
        this.d = new t84(0, this, q33.h, 350L, 0.0f);
        this.b = new RectF();
        setWillNotDraw(false);
        zm0 c = k91Var.getBaseSimpleGlass().c.c(this, null, false);
        aveVar = ((e) k91Var).resourceProvider;
        c.q(n3h.m(aveVar));
        c.r(pm.M(6.0f));
        c.s(pm.M(19.0f));
        this.c = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(s66 s66Var, Context context) {
        super(context);
        this.d = s66Var;
        q66 q66Var = new q66(this, context);
        this.c = q66Var;
        LinearLayout j = s98.j(context, 0);
        addView(j, f2i.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        j.addView(q66Var, f2i.o(-2, -1));
        j.addView(textView, f2i.r(-2, -2, 16));
        setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        q66Var.a(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(qe5 qe5Var, Context context) {
        super(context);
        this.d = qe5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(b8f b8fVar, Context context, ave aveVar) {
        super(context);
        this.d = b8fVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new go(this, aveVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        b8fVar.f.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(ixa ixaVar, Context context, ave aveVar) {
        super(context);
        this.d = ixaVar;
        this.c = aveVar;
        this.b = new Paint(1);
    }
}
