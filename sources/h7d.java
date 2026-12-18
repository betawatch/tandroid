// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ToggleButton;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class h7d extends FrameLayout {
    public int H;
    public String I;
    public int J;
    public boolean K;
    public int L;
    public final Paint M;
    public final Paint N;
    public float O;
    public boolean P;
    public float Q;
    public w2a R;
    public boolean S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final Paint a;
    public final float a0;
    public boolean b;
    public ValueAnimator b0;
    public boolean c;
    public ValueAnimator c0;
    public boolean d;
    public float d0;
    public final Drawable[] e;
    public final FrameLayout f;
    public final TextView[] h;
    public int n;
    public int r;
    public float s;
    public ValueAnimator w;
    public int x;
    public int y;

    public h7d(Context context, float f) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = true;
        this.e = new Drawable[2];
        this.h = new TextView[2];
        this.M = new Paint(1);
        this.N = new Paint(1);
        this.d0 = 1.0f;
        this.a0 = f;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout);
        for (int i = 0; i < 2; i++) {
            TextView textView = new TextView(context);
            textView.setGravity(1);
            textView.setTextSize(1, 11.0f);
            textView.setTextColor(-1);
            textView.setImportantForAccessibility(2);
            this.f.addView(textView, zdf.d(-1, -2.0f, 0, 0.0f, f + 6.0f, 0.0f, 0.0f));
            this.h[i] = textView;
        }
        this.h[1].setVisibility(8);
        this.N.setColor(-16777216);
        this.N.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.N.setStrokeWidth(cm.M(3.0f));
        this.M.setStrokeWidth(cm.M(2.0f));
        this.M.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a(int i, int i2) {
        this.V = i;
        this.W = i2;
        this.n = lq2.f(this.U, i, i2);
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        if (this.T != z) {
            this.T = z;
            if (this.S) {
                if (!z2) {
                    this.U = z ? 1.0f : 0.0f;
                    a(this.V, this.W);
                    return;
                }
                ValueAnimator valueAnimator = this.b0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.b0.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, this.T ? 1.0f : 0.0f);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new g7d(this, (byte) 0));
                this.b0.addListener(new ckb(this, (byte) 29));
                this.b0.setDuration(150L);
                this.b0.start();
            }
        }
    }

    public final void c(int i, int i2, int i3, float f, boolean z, String str, boolean z2, boolean z3) {
        String str2;
        if (getVisibility() != 0) {
            setVisibility(0);
            z3 = false;
        }
        if (this.x == i && this.y == i2 && ((this.S || this.H == i3) && (str2 = this.I) != null && str2.equals(str) && z2 == this.P)) {
            return;
        }
        if (this.R == null || z) {
            int alpha = Color.alpha(i3);
            float f2 = this.a0;
            if (alpha != 255 || cm.B(i3) <= 0.5d) {
                w2a f0 = j6c.f0(cm.M(f2), 0, lq2.o(-1, (int) (f * 76.5f)));
                this.R = f0;
                f0.setCallback(this);
            } else {
                w2a f02 = j6c.f0(cm.M(f2), 0, lq2.o(-16777216, (int) (f * 25.5f)));
                this.R = f02;
                f02.setCallback(this);
            }
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = this.H != i3;
        boolean z4 = this.x == i;
        this.K = z4;
        if (z4) {
            this.L = this.y;
        }
        this.x = i;
        this.y = i2;
        this.H = i3;
        this.I = str;
        this.P = z2;
        Drawable[] drawableArr = this.e;
        TextView[] textViewArr = this.h;
        if (!z3) {
            if (i != 0) {
                Drawable mutate = getContext().getDrawable(i).mutate();
                drawableArr[0] = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
            }
            this.M.setColor(i2);
            if (!this.S) {
                this.n = i3;
            }
            textViewArr[0].setText(str);
            this.O = this.P ? 1.0f : 0.0f;
            this.K = false;
            this.s = 0.0f;
            invalidate();
            return;
        }
        if (!z4 && i != 0) {
            Drawable mutate2 = getContext().getDrawable(i).mutate();
            drawableArr[1] = mutate2;
            mutate2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        }
        if (!this.S) {
            this.r = i3;
        }
        boolean equals = textViewArr[0].getText().toString().equals(str);
        boolean z5 = !equals;
        if (equals) {
            textViewArr[0].setText(str);
        } else {
            textViewArr[1].setText(str);
            textViewArr[1].setVisibility(0);
            textViewArr[1].setAlpha(0.0f);
            textViewArr[1].setScaleX(0.0f);
            textViewArr[1].setScaleY(0.0f);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new u30((byte) 11, this, z5));
        this.w.addListener(new tsa((byte) 13, this, z5));
        this.w.setDuration(150L).start();
        invalidate();
    }

    public final void d(boolean z, boolean z2) {
        FrameLayout frameLayout = this.f;
        if (!z2) {
            frameLayout.animate().cancel();
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
        } else {
            float f = z ? 1.0f : 0.0f;
            if (frameLayout.getAlpha() != f) {
                frameLayout.animate().alpha(f).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w2a w2aVar = this.R;
        if (w2aVar != null) {
            w2aVar.setState(getDrawableState());
        }
    }

    public View getTextView() {
        return this.h[0];
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        w2a w2aVar = this.R;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f2 = this.d0;
        float f3 = 2.0f;
        canvas2.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        boolean z = this.d;
        Paint paint = this.a;
        if (z) {
            float f4 = this.s;
            if (f4 != 0.0f) {
                paint.setColor(lq2.f(f4, this.n, this.r));
                float width = getWidth() / 2.0f;
                float f5 = this.a0;
                float M = cm.M(f5) / 2.0f;
                float M2 = cm.M(f5) / 2.0f;
                if (this.b) {
                    canvas2.drawCircle(width, M, M2, paint);
                }
                if (this.R == null) {
                    w2a f0 = j6c.f0(cm.M(f5), 0, -16777216);
                    this.R = f0;
                    f0.setCallback(this);
                }
                if (this.c) {
                    this.R.setBounds((int) (width - M2), (int) (M - M2), (int) (width + M2), (int) (M2 + M));
                    this.R.draw(canvas2);
                }
                if (this.x != 0) {
                    boolean z2 = this.P;
                    Paint paint2 = this.M;
                    Drawable[] drawableArr = this.e;
                    if (!z2 && this.O == 0.0f) {
                        int i = 0;
                        while (true) {
                            if (i >= ((this.s == 0.0f || this.K) ? 1 : 2)) {
                                break;
                            }
                            if (drawableArr[i] != null) {
                                canvas2.save();
                                float f6 = this.s;
                                if (f6 == 0.0f || this.K || drawableArr[0] == null || drawableArr[1] == null) {
                                    if (this.K) {
                                        int f7 = lq2.f(f6, this.L, this.y);
                                        drawableArr[i].setColorFilter(new PorterDuffColorFilter(f7, PorterDuff.Mode.MULTIPLY));
                                        paint2.setColor(f7);
                                    }
                                    drawableArr[i].setAlpha(v18.d4);
                                } else {
                                    if (i == 0) {
                                        f6 = 1.0f - f6;
                                    }
                                    canvas2.scale(f6, f6, width, M);
                                    drawableArr[i].setAlpha((int) (f6 * 255.0f));
                                }
                                f = f3;
                                drawableArr[i].setBounds((int) (width - (r6.getIntrinsicWidth() / f3)), (int) (M - (drawableArr[i].getIntrinsicHeight() / f3)), (int) ((drawableArr[i].getIntrinsicWidth() / f3) + width), (int) ((drawableArr[i].getIntrinsicHeight() / f) + M));
                                drawableArr[i].draw(canvas2);
                                canvas2.restore();
                            } else {
                                f = f3;
                            }
                            i++;
                            f3 = f;
                        }
                    } else {
                        if (this.K) {
                            int f8 = lq2.f(this.s, this.L, this.y);
                            drawableArr[0].setColorFilter(new PorterDuffColorFilter(f8, PorterDuff.Mode.MULTIPLY));
                            paint2.setColor(f8);
                        }
                        drawableArr[0].setAlpha(v18.d4);
                        float f9 = this.s;
                        if (f9 != 0.0f && this.K) {
                            int f10 = lq2.f(f9, this.L, this.y);
                            drawableArr[0].setColorFilter(new PorterDuffColorFilter(f10, PorterDuff.Mode.MULTIPLY));
                            paint2.setColor(f10);
                        }
                        drawableArr[0].setAlpha(v18.d4);
                        boolean z3 = this.P;
                        float f11 = this.O;
                        if (!z3) {
                            float f12 = f11 - 0.08f;
                            this.O = f12;
                            if (f12 < 0.0f) {
                                this.O = 0.0f;
                            } else {
                                invalidate();
                            }
                        } else if (f11 < 1.0f) {
                            float f13 = f11 + 0.08f;
                            this.O = f13;
                            if (f13 > 1.0f) {
                                this.O = 1.0f;
                            } else {
                                invalidate();
                            }
                        }
                        if (this.O > 0.0f) {
                            float O = cm.O(8.0f) + ((int) (width - (drawableArr[0].getIntrinsicWidth() / 2.0f))) + this.Q;
                            float O2 = cm.O(8.0f) + ((int) (M - (drawableArr[0].getIntrinsicHeight() / 2.0f)));
                            float M3 = cm.M(17.0f);
                            i83 i83Var = i83.f;
                            float interpolation = (i83Var.getInterpolation(this.O) * M3) + (O - cm.M(1.0f));
                            float interpolation2 = (i83Var.getInterpolation(this.O) * cm.M(17.0f)) + O2;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v18.d4, 31);
                            drawableArr[0].setBounds((int) (width - (r2.getIntrinsicWidth() / 2.0f)), (int) (M - (drawableArr[0].getIntrinsicHeight() / 2.0f)), (int) ((drawableArr[0].getIntrinsicWidth() / 2.0f) + width), (int) ((drawableArr[0].getIntrinsicHeight() / 2.0f) + M));
                            drawableArr[0].draw(canvas2);
                            canvas2.drawLine(O, O2 - cm.M(2.0f), interpolation, interpolation2 - cm.M(2.0f), this.N);
                            canvas2.drawLine(O, O2, interpolation, interpolation2, paint2);
                            canvas2 = canvas2;
                            canvas2.restore();
                        } else {
                            drawableArr[0].setBounds((int) (width - (r0.getIntrinsicWidth() / 2.0f)), (int) (M - (drawableArr[0].getIntrinsicHeight() / 2.0f)), (int) ((drawableArr[0].getIntrinsicWidth() / 2.0f) + width), (int) ((drawableArr[0].getIntrinsicHeight() / 2.0f) + M));
                            drawableArr[0].draw(canvas2);
                        }
                    }
                }
                canvas2.restore();
            }
        }
        paint.setColor(this.n);
        float width2 = getWidth() / 2.0f;
        float f52 = this.a0;
        float M4 = cm.M(f52) / 2.0f;
        float M22 = cm.M(f52) / 2.0f;
        if (this.b) {
        }
        if (this.R == null) {
        }
        if (this.c) {
        }
        if (this.x != 0) {
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.I);
        if (!this.S) {
            accessibilityNodeInfo.setClassName(Button.class.getName());
            return;
        }
        accessibilityNodeInfo.setClassName(ToggleButton.class.getName());
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.T);
    }

    public void setCheckable(boolean z) {
        this.S = z;
    }

    public void setCrossOffset(float f) {
        this.Q = f;
    }

    public void setDrawBackground(boolean z) {
        this.b = z;
    }

    public void setDrawRipple(boolean z) {
        this.c = z;
    }

    public void setPressedBtn(boolean z) {
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, z ? 0.8f : 1.0f);
        this.c0 = ofFloat;
        ofFloat.addUpdateListener(new g7d(this, (byte) 1));
        this.c0.setDuration(150L);
        this.c0.start();
    }

    public void setTextSize(int i) {
        for (int i2 = 0; i2 < 2; i2++) {
            this.h[i2].setTextSize(1, i);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.R == drawable || super.verifyDrawable(drawable);
    }
}
