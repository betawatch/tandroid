// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class l2g extends FrameLayout {
    public boolean H;
    public boolean I;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final ave d;
    public final iyf e;
    public final iyf f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public zm0 y;

    public l2g(Context context, View view, ave aveVar, iyf iyfVar, iyf iyfVar2, iyf iyfVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = aveVar;
        this.e = iyfVar;
        this.f = iyfVar3;
        setWillNotDraw(false);
        addView(view, f2i.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = eve.A6;
        fwe.X(editTextBoldCursor, i, aveVar);
        fwe.D(editTextBoldCursor, eve.B6, aveVar);
        fwe.l(editTextBoldCursor, 30, i, aveVar);
        editTextBoldCursor.setHint(md6.M0(2131742349, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        editTextBoldCursor.setOnEditorActionListener(new kef(this, (byte) 2));
        editTextBoldCursor.addTextChangedListener(new qcb(iyfVar2, (byte) 9));
        addView(editTextBoldCursor, f2i.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(md6.M0(2131745365, null));
        int i2 = eve.c6;
        Drawable d0 = eve.d0(eve.u0(i2, aveVar), 1, -1);
        bwe M = fwe.M(i2);
        view2.setBackground(d0);
        fwe.j(view2, d0, null, M, aveVar);
        view2.setOnClickListener(new t4f(this, (byte) 8));
        addView(view2, f2i.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return dja.A(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (this.H) {
            this.I = true;
            EditTextBoldCursor editTextBoldCursor = this.b;
            pm.x1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
        }
    }

    public final void b(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.I = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setEnabled(z);
        editTextBoldCursor.setVisibility(0);
        this.c.setContentDescription(md6.M0(z ? 2131751964 : 2131745365, null));
        if (!z) {
            pm.x1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
            editTextBoldCursor.setText("");
        }
        this.e.a(Boolean.valueOf(z));
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.setDuration(z ? 380L : 300L);
        this.s.setInterpolator(q33.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new i1g(this, b));
        this.s.addListener(new hsf(this, (byte) 13));
        this.s.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        float f = this.H ? 1.0f : 0.0f;
        this.w = f;
        this.f.a(Float.valueOf(f));
        float f2 = this.H ? 0.0f : 1.0f;
        View view = this.a;
        view.setAlpha(f2);
        view.setScaleX(this.H ? 0.94f : 1.0f);
        view.setVisibility(this.H ? 4 : 0);
        float f3 = this.H ? 1.0f : 0.0f;
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setAlpha(f3);
        editTextBoldCursor.setTranslationX(0.0f);
        editTextBoldCursor.setVisibility(this.H ? 0 : 4);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float max = Math.max(this.x, this.w);
        if (max > 0.0f) {
            if (max < 1.0f) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(max * 255.0f));
                float f = (max * 0.2f) + 0.8f;
                float M = pm.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = pm.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float width2 = (1.0f - this.w) * (getWidth() - M2);
            float width3 = getWidth();
            RectF rectF = this.r;
            rectF.set(width2, 0.0f, width3, M2);
            zm0 zm0Var = this.y;
            ave aveVar = this.d;
            Paint paint = this.h;
            if (zm0Var != null) {
                zm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(eve.u0(eve.X5, aveVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(eve.u0(eve.A6, aveVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f3 = 1.0f - c;
            float M3 = pm.M(6.0f) * f3;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (pm.M(1.5f) * f3), f2 - (pm.M(1.5f) * f3), M3, paint);
            }
            float M4 = (pm.M(2.6f) * f3) - (pm.M(5.0f) * c);
            float M5 = (pm.M(5.0f) * c) + (pm.M(6.5f) * f3);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = pm.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * b50.d(80.0f, getWidth(), 0)) + pm.M(22.0f);
            canvas.drawCircle(d - pm.M(1.0f), f2 - pm.M(1.0f), pm.M(5.0f), paint);
            canvas.drawLine(pm.M(3.0f) + d, pm.M(3.0f) + f2, d + pm.M(7.0f), f2 + pm.M(7.0f), paint);
            paint.setAlpha(jq7.d4);
            if (max < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = pm.M(14.0f);
        TextPaint textPaint = this.n;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pm.o());
        int M2 = pm.M(62.0f) + ((int) Math.ceil(textPaint.measureText(md6.M0(2131742243, null)))) + ((int) Math.ceil(textPaint.measureText(md6.M0(2131742514, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M2, Math.max(0, size - pm.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - pm.M(48.0f)) - min));
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || super.verifyDrawable(drawable);
    }
}
