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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class m7d extends FrameLayout {
    public boolean E;
    public boolean F;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final k0c d;
    public final e3d e;
    public final e3d f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public qm0 y;

    public m7d(Context context, View view, k0c k0cVar, e3d e3dVar, e3d e3dVar2, e3d e3dVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = k0cVar;
        this.e = e3dVar;
        this.f = e3dVar3;
        setWillNotDraw(false);
        addView(view, n6f.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = p0c.A6;
        r1c.X(editTextBoldCursor, i, k0cVar);
        r1c.D(editTextBoldCursor, p0c.B6, k0cVar);
        r1c.l(editTextBoldCursor, 30, i, k0cVar);
        editTextBoldCursor.setHint(wi6.M0(2131742476, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        editTextBoldCursor.setOnEditorActionListener(new hpc(this, (byte) 1));
        editTextBoldCursor.addTextChangedListener(new fn6(e3dVar2, (byte) 27));
        addView(editTextBoldCursor, n6f.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(wi6.M0(2131745426, null));
        int i2 = p0c.c6;
        Drawable d0 = p0c.d0(p0c.u0(i2, k0cVar), 1, -1);
        n1c M = r1c.M(i2);
        view2.setBackground(d0);
        r1c.j(view2, d0, null, M, k0cVar);
        view2.setOnClickListener(new umc(this, (byte) 4));
        addView(view2, n6f.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return m0c.B(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (this.E) {
            this.F = true;
            EditTextBoldCursor editTextBoldCursor = this.b;
            bm.x1(editTextBoldCursor);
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
        this.c.setContentDescription(wi6.M0(z ? 2131751997 : 2131745426, null));
        if (!z) {
            bm.x1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
            editTextBoldCursor.setText("");
        }
        this.e.a(Boolean.valueOf(z));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.setDuration(z ? 380L : 300L);
        this.s.setInterpolator(a73.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new wlb(this, (byte) 29));
        this.s.addListener(new l0d(this, (byte) 8));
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
                float M = bm.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = bm.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float width2 = (1.0f - this.w) * (getWidth() - M2);
            float width3 = getWidth();
            RectF rectF = this.r;
            rectF.set(width2, 0.0f, width3, M2);
            qm0 qm0Var = this.y;
            k0c k0cVar = this.d;
            Paint paint = this.h;
            if (qm0Var != null) {
                qm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(p0c.u0(p0c.X5, k0cVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(p0c.u0(p0c.A6, k0cVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f3 = 1.0f - c;
            float M3 = bm.M(6.0f) * f3;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (bm.M(1.5f) * f3), f2 - (bm.M(1.5f) * f3), M3, paint);
            }
            float M4 = (bm.M(2.6f) * f3) - (bm.M(5.0f) * c);
            float M5 = (bm.M(5.0f) * c) + (bm.M(6.5f) * f3);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = bm.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * o40.d(80.0f, getWidth(), 0)) + bm.M(22.0f);
            canvas.drawCircle(d - bm.M(1.0f), f2 - bm.M(1.0f), bm.M(5.0f), paint);
            canvas.drawLine(bm.M(3.0f) + d, bm.M(3.0f) + f2, d + bm.M(7.0f), f2 + bm.M(7.0f), paint);
            paint.setAlpha(xw7.d4);
            if (max < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = bm.M(14.0f);
        TextPaint textPaint = this.n;
        textPaint.setTextSize(M);
        textPaint.setTypeface(bm.o());
        int M2 = bm.M(62.0f) + ((int) Math.ceil(textPaint.measureText(wi6.M0(2131742370, null)))) + ((int) Math.ceil(textPaint.measureText(wi6.M0(2131742641, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M2, Math.max(0, size - bm.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - bm.M(48.0f)) - min));
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || super.verifyDrawable(drawable);
    }
}
