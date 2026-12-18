// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o4b extends View {
    public float H;
    public int I;
    public String[] J;
    public int[] K;
    public Drawable[] L;
    public int M;
    public int N;
    public float O;
    public final hn P;
    public final hn Q;
    public n4b R;
    public final f6c S;
    public final jk6 a;
    public final Paint b;
    public final Paint c;
    public final TextPaint d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public float y;

    public o4b(Context context, f6c f6cVar) {
        super(context);
        this.s = -1;
        this.N = TLObject.FLAG_31;
        i83 i83Var = i83.f;
        this.P = new hn(120L, this, i83Var);
        this.Q = new hn(150L, this, i83Var);
        this.S = f6cVar;
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        textPaint.setTextSize(cm.M(13.0f));
        this.a = new jk6(this, (byte) 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOption(int i) {
        if (this.M != i) {
            cm.Z3(this);
        }
        this.M = i;
        n4b n4bVar = this.R;
        if (n4bVar != null) {
            n4bVar.n(i);
        }
        invalidate();
    }

    public final void b(int i, Drawable[] drawableArr, String... strArr) {
        this.J = strArr;
        this.L = drawableArr;
        this.M = i;
        this.K = new int[strArr.length];
        int i2 = 0;
        while (true) {
            if (i2 >= this.J.length) {
                break;
            }
            this.K[i2] = (int) Math.ceil(this.d.measureText(r7[i2]));
            i2++;
        }
        Drawable[] drawableArr2 = this.L;
        if (drawableArr2 != null) {
            for (Drawable drawable : drawableArr2) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
        }
        requestLayout();
    }

    public int getSelectedIndex() {
        return this.M;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        Canvas canvas2 = canvas;
        boolean z = false;
        float e = this.P.e(false, this.M);
        float f3 = 0.0f;
        float f4 = 1.0f;
        float e2 = this.Q.e(false, this.w ? 1.0f : 0.0f);
        int i3 = 2;
        int M = cm.M(11.0f) + (getMeasuredHeight() / 2);
        int i4 = 0;
        while (true) {
            int length = this.J.length;
            int i5 = this.n;
            int i6 = this.r;
            f6c f6cVar = this.S;
            Paint paint = this.b;
            if (i4 >= length) {
                int i7 = i6 + (this.h << 1);
                int i8 = this.f;
                float f5 = ((i7 + i8) * e) + i5 + (i8 / 2);
                int i9 = j6c.H6;
                paint.setColor(lq2.o(j6c.u0(i9, f6cVar), 80));
                float f6 = M;
                canvas2.drawCircle(f5, f6, cm.M(e2 * 12.0f), paint);
                paint.setColor(j6c.u0(i9, f6cVar));
                canvas2.drawCircle(f5, f6, cm.M(6.0f), paint);
                return;
            }
            int i10 = i6 + (this.h << 1);
            int i11 = this.f;
            int i12 = (i11 / i3) + ((i10 + i11) * i4) + i5;
            float f7 = i4;
            float f8 = f7 - e;
            boolean z2 = z;
            float max = Math.max(f3, f4 - Math.abs(f8));
            float a = dff.a((e - f7) + f4, f3, f4);
            int u0 = j6c.u0(j6c.G6, f6cVar);
            float f9 = f4;
            int u02 = j6c.u0(j6c.H6, f6cVar);
            int i13 = this.N;
            int i14 = i3;
            int f10 = lq2.f(a, u0, j6c.p1((i13 == Integer.MIN_VALUE || i4 > i13) ? f9 : 0.5f, u02));
            paint.setColor(f10);
            Paint paint2 = this.c;
            paint2.setColor(f10);
            float f11 = M;
            canvas2.drawCircle(i12, f11, cm.X1(max, this.f / 2, cm.M(6.0f)), paint);
            if (i4 != 0) {
                int i15 = (i12 - (this.f / 2)) - this.h;
                int i16 = this.r;
                int i17 = i15 - i16;
                f = 3.0f;
                int i18 = this.s;
                if (i18 == -1 || i4 - 1 < i18) {
                    i = i12;
                    float f12 = f8 - f9;
                    float a2 = dff.a(f9 - Math.abs(f12), 0.0f, f9);
                    int M2 = (int) (i16 - (cm.M(3.0f) * dff.a(f9 - Math.min(Math.abs(f8), Math.abs(f12)), 0.0f, f9)));
                    f9 = 1.0f;
                    canvas2 = canvas;
                    canvas2.drawRect((int) ((cm.M(3.0f) * a2) + i17), M - cm.M(1.0f), M2 + r2, cm.M(1.0f) + M, paint);
                } else {
                    int M3 = cm.M(3.0f) + i17;
                    int M4 = (i16 - cm.M(3.0f)) / cm.M(13.0f);
                    if (this.e != M4) {
                        i2 = M3;
                        i = i12;
                        float[] fArr = new float[i14];
                        fArr[z2 ? 1 : 0] = cm.M(6.0f);
                        fArr[1] = (r15 - (cm.M(8.0f) * M4)) / (M4 - 1);
                        paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                        this.e = M4;
                    } else {
                        i2 = M3;
                        i = i12;
                    }
                    canvas2 = canvas;
                    canvas2.drawLine(cm.M(f9) + i2, f11, (i2 + r15) - cm.M(f9), f11, paint2);
                }
            } else {
                i = i12;
                f = 3.0f;
            }
            int i19 = this.K[i4];
            String str = this.J[i4];
            int f13 = lq2.f(max, j6c.u0(j6c.s6, f6cVar), j6c.u0(j6c.h6, f6cVar));
            TextPaint textPaint = this.d;
            textPaint.setColor(f13);
            if (this.L != null) {
                canvas2.save();
                if (i4 == 0) {
                    canvas2.translate(cm.M(12.0f), cm.M(15.5f));
                } else if (i4 == this.J.length - 1) {
                    canvas2.translate(((getMeasuredWidth() - i19) - cm.M(22.0f)) - cm.M(10.0f), cm.M(28.0f) - cm.M(12.5f));
                } else {
                    canvas2.translate((i - (i19 / 2)) - cm.M(10.0f), cm.M(28.0f) - cm.M(12.5f));
                }
                this.L[i4].setColorFilter(textPaint.getColor(), PorterDuff.Mode.MULTIPLY);
                this.L[i4].draw(canvas2);
                canvas2.restore();
                canvas2.save();
                f2 = 0.0f;
                canvas2.translate((this.L[i4].getIntrinsicWidth() / 2.0f) - cm.M(i4 == 0 ? f : 2.0f), 0.0f);
            } else {
                f2 = 0.0f;
            }
            if (i4 == 0) {
                canvas2.drawText(str, cm.M(22.0f), cm.M(28.0f), textPaint);
            } else if (i4 == this.J.length - 1) {
                canvas2.drawText(str, (getMeasuredWidth() - i19) - cm.M(22.0f), cm.M(28.0f), textPaint);
            } else {
                canvas2.drawText(str, i - (i19 / 2), cm.M(28.0f), textPaint);
            }
            if (this.L != null) {
                canvas2.restore();
            }
            i4++;
            f3 = f2;
            z = z2 ? 1 : 0;
            f4 = f9;
            i3 = 2;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.e(this, accessibilityNodeInfo);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(74.0f), TLObject.FLAG_30));
        this.f = cm.M(6.0f);
        this.h = cm.M(2.0f);
        this.n = cm.M(22.0f);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.f;
        String[] strArr = this.J;
        this.r = (((measuredWidth - (i3 * strArr.length)) - ((strArr.length - 1) * (this.h << 1))) - (this.n << 1)) / Math.max(1, strArr.length - 1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float a = dff.a(((this.f / 2.0f) + (x - this.n)) / ((this.r + (this.h << 1)) + r3), 0.0f, this.J.length - 1);
        boolean z = Math.abs(a - ((float) Math.round(a))) < 0.35f;
        if (z) {
            a = Math.round(a);
        }
        int i = this.N;
        if (i != Integer.MIN_VALUE) {
            a = Math.max(a, i);
        }
        if (motionEvent.getAction() == 0) {
            this.y = x;
            this.H = y;
            this.O = a;
            this.I = this.M;
            this.x = true;
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            if (!this.w && Math.abs(this.y - x) > Math.abs(this.H - y)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (this.x && Math.abs(this.y - x) >= cm.e) {
                this.w = true;
                this.x = false;
            }
            if (this.w) {
                this.O = a;
                invalidate();
                if (Math.round(this.O) != this.M && z) {
                    setOption(Math.round(this.O));
                }
            }
            invalidate();
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return true;
        }
        if (this.w) {
            int i2 = this.M;
            if (i2 != this.I) {
                setOption(i2);
            }
        } else {
            this.O = a;
            if (motionEvent.getAction() == 1 && Math.round(this.O) != this.M) {
                setOption(Math.round(this.O));
            }
        }
        n4b n4bVar = this.R;
        if (n4bVar != null) {
            n4bVar.q();
        }
        this.x = false;
        this.w = false;
        invalidate();
        getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.g(this, i, bundle);
    }

    public void setCallback(n4b n4bVar) {
        this.R = n4bVar;
    }

    public void setDashedFrom(int i) {
        this.s = i;
    }

    public void setMinAllowedIndex(int i) {
        String[] strArr;
        if (i != -1 && (strArr = this.J) != null) {
            i = Math.min(i, strArr.length - 1);
        }
        if (this.N != i) {
            this.N = i;
            if (this.M < i) {
                this.M = i;
            }
            invalidate();
        }
    }
}
