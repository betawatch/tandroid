// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class kk2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public yk2[] f;

    public kk2(Context context) {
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
        yk2[] yk2VarArr = this.f;
        int i6 = 0;
        if (yk2VarArr != null) {
            if (yk2VarArr.length != i) {
                for (yk2 yk2Var : yk2VarArr) {
                    removeView(yk2Var);
                }
            } else {
                while (true) {
                    yk2[] yk2VarArr2 = this.f;
                    if (i6 >= yk2VarArr2.length) {
                        return;
                    }
                    yk2VarArr2[i6].setText("");
                    i6++;
                }
            }
        }
        this.f = new yk2[i];
        int i7 = 0;
        while (i7 < i) {
            this.f[i7] = new ik2(this, getContext(), i7, i);
            this.f[i7].setImeOptions(268435461);
            this.f[i7].setTextSize(1, 20.0f);
            this.f[i7].setMaxLines(1);
            this.f[i7].setTypeface(hl.o());
            this.f[i7].setPadding(0, 0, 0, 0);
            this.f[i7].setGravity(17);
            yk2[] yk2VarArr3 = this.f;
            if (i2 == 3) {
                yk2VarArr3[i7].setEnabled(false);
                this.f[i7].setInputType(0);
                this.f[i7].setVisibility(8);
            } else {
                yk2VarArr3[i7].setInputType(3);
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
                    addView(this.f[i7], rwe.t(i5, i4, 1, 0, 0, i7 == i + (-1) ? i9 : 0, 0));
                    this.f[i7].addTextChangedListener(new jk2(this, i7, i));
                    this.f[i7].setOnEditorActionListener(new j(this, (byte) 9));
                    i7++;
                }
            }
            i5 = i8;
            i4 = i3;
            addView(this.f[i7], rwe.t(i5, i4, 1, 0, 0, i7 == i + (-1) ? i9 : 0, 0));
            this.f[i7].addTextChangedListener(new jk2(this, i7, i));
            this.f[i7].setOnEditorActionListener(new j(this, (byte) 9));
            i7++;
        }
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    yk2[] yk2VarArr = this.f;
                    if (i2 >= yk2VarArr.length) {
                        break;
                    }
                    if (yk2VarArr[i2].isFocused()) {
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
            if (childAt instanceof yk2) {
                yk2 yk2Var = (yk2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        yk2Var.B(1.0f);
                    } else if (!childAt.isFocused()) {
                        yk2Var.B(0.0f);
                    }
                }
                float successProgress = yk2Var.getSuccessProgress();
                int f = fn2.f(successProgress, fn2.f(yk2Var.getErrorProgress(), fn2.f(yk2Var.getFocusedProgress(), xrb.w0(null, xrb.k6, false), xrb.w0(null, xrb.l6, false)), xrb.w0(null, xrb.q7, false)), xrb.w0(null, xrb.i7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = hl.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (yk2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!(view instanceof yk2)) {
            return super.drawChild(canvas, view, j);
        }
        yk2 yk2Var = (yk2) view;
        canvas.save();
        float f = yk2Var.W1;
        RectF rectF = hl.P;
        rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
        float f2 = this.c;
        rectF.inset(f2, f2);
        canvas.clipRect(rectF);
        if (yk2Var.Y1) {
            float f3 = (f * 0.5f) + 0.5f;
            view.setAlpha(f);
            canvas.scale(f3, f3, (yk2Var.getMeasuredWidth() / 2.0f) + yk2Var.getX(), (yk2Var.getMeasuredHeight() / 2.0f) + yk2Var.getY());
        } else {
            view.setAlpha(1.0f);
            canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
        }
        super.drawChild(canvas, view, j);
        canvas.restore();
        float f4 = yk2Var.X1;
        if (f4 >= 1.0f) {
            return true;
        }
        canvas.save();
        float f5 = 1.0f - f4;
        float f6 = (f5 * 0.5f) + 0.5f;
        canvas.scale(f6, f6, (yk2Var.getMeasuredWidth() / 2.0f) + yk2Var.getX(), (yk2Var.getMeasuredHeight() / 2.0f) + yk2Var.getY());
        Paint paint = this.b;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawBitmap(yk2Var.Z1, yk2Var.getX(), yk2Var.getY(), paint);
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
            yk2[] yk2VarArr = this.f;
            if (i >= yk2VarArr.length) {
                return sb.toString();
            }
            sb.append(ka8.h(yk2VarArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = hl.M(1.5f);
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
