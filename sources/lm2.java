// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class lm2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public ym2[] f;

    public lm2(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        setOrientation(0);
    }

    public abstract void a();

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        ym2[] ym2VarArr = this.f;
        int i6 = 0;
        if (ym2VarArr != null) {
            if (ym2VarArr.length != i) {
                for (ym2 ym2Var : ym2VarArr) {
                    removeView(ym2Var);
                }
            } else {
                while (true) {
                    ym2[] ym2VarArr2 = this.f;
                    if (i6 >= ym2VarArr2.length) {
                        return;
                    }
                    ym2VarArr2[i6].setText("");
                    i6++;
                }
            }
        }
        this.f = new ym2[i];
        int i7 = 0;
        while (i7 < i) {
            this.f[i7] = new jm2(this, getContext(), i7, i);
            this.f[i7].setImeOptions(268435461);
            this.f[i7].setTextSize(1, 20.0f);
            this.f[i7].setMaxLines(1);
            this.f[i7].setTypeface(bm.o());
            this.f[i7].setPadding(0, 0, 0, 0);
            this.f[i7].setGravity(17);
            ym2[] ym2VarArr3 = this.f;
            if (i2 == 3) {
                ym2VarArr3[i7].setEnabled(false);
                this.f[i7].setInputType(0);
                this.f[i7].setVisibility(8);
            } else {
                ym2VarArr3[i7].setInputType(3);
            }
            int i8 = 42;
            int i9 = 10;
            if (i2 == 10) {
                i3 = 47;
            } else {
                i3 = 34;
                if (i2 == 11) {
                    i8 = 28;
                    i9 = 5;
                } else {
                    i9 = 7;
                    i4 = 42;
                    i5 = 34;
                    addView(this.f[i7], o6f.t(i5, i4, 1, 0, 0, i7 == i + (-1) ? i9 : 0, 0));
                    this.f[i7].addTextChangedListener(new km2(this, i7, i));
                    this.f[i7].setOnEditorActionListener(new t6(this, (byte) 9));
                    i7++;
                }
            }
            i5 = i8;
            i4 = i3;
            addView(this.f[i7], o6f.t(i5, i4, 1, 0, 0, i7 == i + (-1) ? i9 : 0, 0));
            this.f[i7].addTextChangedListener(new km2(this, i7, i));
            this.f[i7].setOnEditorActionListener(new t6(this, (byte) 9));
            i7++;
        }
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    ym2[] ym2VarArr = this.f;
                    if (i2 >= ym2VarArr.length) {
                        break;
                    }
                    if (ym2VarArr[i2].isFocused()) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            for (int i3 = i; i3 < Math.min(this.f.length, str.length() + i); i3++) {
                this.f[i3].setText(Character.toString(str.charAt(i3 - i)));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ym2) {
                ym2 ym2Var = (ym2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        ym2Var.C(1.0f);
                    } else if (!childAt.isFocused()) {
                        ym2Var.C(0.0f);
                    }
                }
                float successProgress = ym2Var.getSuccessProgress();
                int f = fp2.f(successProgress, fp2.f(ym2Var.getErrorProgress(), fp2.f(ym2Var.getFocusedProgress(), p0c.v0(null, p0c.e6, false), p0c.v0(null, p0c.f6, false)), p0c.v0(null, p0c.k7, false)), p0c.v0(null, p0c.c7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = bm.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (ym2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!(view instanceof ym2)) {
            return super.drawChild(canvas, view, j);
        }
        ym2 ym2Var = (ym2) view;
        canvas.save();
        float f = ym2Var.W1;
        RectF rectF = bm.P;
        rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
        float f2 = this.c;
        rectF.inset(f2, f2);
        canvas.clipRect(rectF);
        if (ym2Var.Y1) {
            float f3 = (f * 0.5f) + 0.5f;
            view.setAlpha(f);
            canvas.scale(f3, f3, (ym2Var.getMeasuredWidth() / 2.0f) + ym2Var.getX(), (ym2Var.getMeasuredHeight() / 2.0f) + ym2Var.getY());
        } else {
            view.setAlpha(1.0f);
            canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
        }
        super.drawChild(canvas, view, j);
        canvas.restore();
        float f4 = ym2Var.X1;
        if (f4 >= 1.0f) {
            return true;
        }
        canvas.save();
        float f5 = 1.0f - f4;
        float f6 = (f5 * 0.5f) + 0.5f;
        canvas.scale(f6, f6, (ym2Var.getMeasuredWidth() / 2.0f) + ym2Var.getX(), (ym2Var.getMeasuredHeight() / 2.0f) + ym2Var.getY());
        Paint paint = this.b;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawBitmap(ym2Var.Z1, ym2Var.getX(), ym2Var.getY(), paint);
        canvas.restore();
        return true;
    }

    public String getCode() {
        if (this.f == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            ym2[] ym2VarArr = this.f;
            if (i >= ym2VarArr.length) {
                return sb.toString();
            }
            sb.append(mh8.i(ym2VarArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = bm.M(1.5f);
        this.c = M;
        this.a.setStrokeWidth(M);
    }

    public void setCode(String str) {
        this.f[0].setText(str);
    }

    public void setText(String str) {
        c(str, false);
    }
}
