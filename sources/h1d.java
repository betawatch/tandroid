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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class h1d extends FrameLayout {
    public boolean E;
    public boolean F;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final hvb d;
    public final axc e;
    public final axc f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public hm0 y;

    public h1d(Context context, View view, hvb hvbVar, axc axcVar, axc axcVar2, axc axcVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = hvbVar;
        this.e = axcVar;
        this.f = axcVar3;
        setWillNotDraw(false);
        addView(view, j0f.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = lvb.G6;
        jwb.X(editTextBoldCursor, i, hvbVar);
        jwb.D(editTextBoldCursor, lvb.H6, hvbVar);
        jwb.l(editTextBoldCursor, 30, i, hvbVar);
        editTextBoldCursor.setHint(ag6.M0(2131742598, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        byte b = 28;
        editTextBoldCursor.setOnEditorActionListener(new s6(this, b));
        editTextBoldCursor.addTextChangedListener(new am6(axcVar2, (byte) 25));
        addView(editTextBoldCursor, j0f.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(ag6.M0(2131745508, null));
        int i2 = lvb.i6;
        Drawable f0 = lvb.f0(lvb.v0(i2, hvbVar), 1, -1);
        fwb M = jwb.M(i2);
        view2.setBackground(f0);
        jwb.j(view2, f0, null, M, hvbVar);
        view2.setOnClickListener(new dya(this, b));
        addView(view2, j0f.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return wub.B(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (this.E) {
            this.F = true;
            EditTextBoldCursor editTextBoldCursor = this.b;
            pl.v1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
        }
    }

    public final void b(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.F = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setEnabled(z);
        editTextBoldCursor.setVisibility(0);
        this.c.setContentDescription(ag6.M0(z ? 2131751998 : 2131745508, null));
        if (!z) {
            pl.v1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
            editTextBoldCursor.setText("");
        }
        this.e.a(Boolean.valueOf(z));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.setDuration(z ? 380L : 300L);
        this.s.setInterpolator(j63.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new wwb(this, (byte) 24));
        this.s.addListener(new qwc(this, (byte) 5));
        this.s.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        float f = this.E ? 1.0f : 0.0f;
        this.w = f;
        this.f.a(Float.valueOf(f));
        float f2 = this.E ? 0.0f : 1.0f;
        View view = this.a;
        view.setAlpha(f2);
        view.setScaleX(this.E ? 0.94f : 1.0f);
        view.setVisibility(this.E ? 4 : 0);
        float f3 = this.E ? 1.0f : 0.0f;
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setAlpha(f3);
        editTextBoldCursor.setTranslationX(0.0f);
        editTextBoldCursor.setVisibility(this.E ? 0 : 4);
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
                float M = pl.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = pl.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float width2 = (1.0f - this.w) * (getWidth() - M2);
            float width3 = getWidth();
            RectF rectF = this.r;
            rectF.set(width2, 0.0f, width3, M2);
            hm0 hm0Var = this.y;
            hvb hvbVar = this.d;
            Paint paint = this.h;
            if (hm0Var != null) {
                hm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(lvb.v0(lvb.d6, hvbVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(lvb.v0(lvb.G6, hvbVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f3 = 1.0f - c;
            float M3 = pl.M(6.0f) * f3;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (pl.M(1.5f) * f3), f2 - (pl.M(1.5f) * f3), M3, paint);
            }
            float M4 = (pl.M(2.6f) * f3) - (pl.M(5.0f) * c);
            float M5 = (pl.M(5.0f) * c) + (pl.M(6.5f) * f3);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = pl.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * a10.d(80.0f, getWidth(), 0)) + pl.M(22.0f);
            canvas.drawCircle(d - pl.M(1.0f), f2 - pl.M(1.0f), pl.M(5.0f), paint);
            canvas.drawLine(pl.M(3.0f) + d, pl.M(3.0f) + f2, d + pl.M(7.0f), f2 + pl.M(7.0f), paint);
            paint.setAlpha(rt7.d4);
            if (max < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = pl.M(14.0f);
        TextPaint textPaint = this.n;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pl.o());
        int M2 = pl.M(62.0f) + ((int) Math.ceil(textPaint.measureText(ag6.M0(2131742495, null)))) + ((int) Math.ceil(textPaint.measureText(ag6.M0(2131742762, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M2, Math.max(0, size - pl.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - pl.M(48.0f)) - min));
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || super.verifyDrawable(drawable);
    }
}
