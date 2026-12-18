// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tyb extends FrameLayout implements c6c {
    public int H;
    public final ei9[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public stb O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final syb h;
    public final String[] n;
    public final int[] r;
    public final bi9[] s;
    public final bi9[] w;
    public final int[] x;
    public final int[] y;

    public tyb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{on6.M0(2131743835, null), on6.M0(2131743834, null), on6.M0(2131743839, null), on6.M0(2131743836, null), on6.M0(2131743838, null), on6.M0(2131743837, null)};
        this.r = new int[]{r7, r7, r7, r7, j6c.S5, j6c.X8};
        this.s = new bi9[6];
        this.w = new bi9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new ei9[2];
        this.K = 1.0f;
        int i2 = j6c.W8;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(cm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(cm.M(2.0f));
        syb sybVar = new syb(this, context);
        this.h = sybVar;
        this.a = j6c.v0(null, j6c.d5, false);
        sybVar.setMinValue(0);
        sybVar.setDrawDividers(false);
        boolean isEmpty = ep7.s1(i).L0.isEmpty();
        sybVar.setMaxValue(isEmpty ? 4 : 5);
        sybVar.setAllItemsCount(!isEmpty ? 6 : 5);
        sybVar.setWrapSelectorWheel(true);
        sybVar.setFormatter(new ryb(this));
        sybVar.setOnValueChangedListener(new ryb(this));
        sybVar.setImportantForAccessibility(2);
        sybVar.setValue(hwa.m(i));
        addView(sybVar, zdf.d(v18.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.I[i3] = new ei9(context);
            addView(this.I[i3], zdf.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        bi9 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        cm.W3(this.I[0], true, 0.5f, true, false);
        cm.W3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final bi9 a(int i) {
        bi9[] bi9VarArr = this.s;
        if (bi9VarArr[i] == null) {
            bi9VarArr[i] = new bi9(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, cm.M(28.0f), cm.M(28.0f), true, null);
            c(i);
        }
        return bi9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O != null || this.N == (value = this.h.getValue())) {
            return;
        }
        this.N = value;
        int i = (this.H + 1) % 2;
        bi9 a = a(value);
        ei9[] ei9VarArr = this.I;
        if (a != null) {
            if (ei9VarArr[i].getVisibility() != 0) {
                a.J(0, false, false);
            }
            ei9VarArr[i].setAnimation(a);
            ei9VarArr[i].d();
        } else {
            ei9VarArr[i].a();
        }
        cm.W3(ei9VarArr[this.H], false, 0.5f, true, true);
        cm.W3(ei9VarArr[i], true, 0.5f, true, true);
        this.H = i;
        stb stbVar = new stb(this, (byte) 3);
        this.O = stbVar;
        cm.g3(stbVar, 150L);
    }

    public final void c(int i) {
        bi9[] bi9VarArr = this.s;
        if (bi9VarArr[i] != null) {
            int f = lq2.f(0.9f, j6c.v0(null, j6c.X5, false), j6c.v0(null, j6c.W8, false));
            int i2 = j6c.Y8;
            int v0 = j6c.v0(null, i2, false);
            bi9 bi9Var = bi9VarArr[i];
            bi9[] bi9VarArr2 = this.w;
            bi9 bi9Var2 = bi9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (bi9Var == bi9Var2 && v0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            bi9VarArr2[i] = bi9Var;
            iArr2[i] = v0;
            iArr[i] = f;
            if (i != 2) {
                m7c.x(this, bi9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            bi9VarArr[i].M(f, "Arrow");
            bi9VarArr[i].M(v0, "Box2");
            bi9VarArr[i].M(v0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        syb sybVar = this.h;
        boolean z = sybVar.getValue() == 5;
        float f2 = this.J;
        ei9[] ei9VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    ei9VarArr[0].invalidate();
                    ei9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                ei9VarArr[0].invalidate();
                ei9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = j6c.G6;
        int v0 = j6c.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = j6c.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = wz8.C(16.0f, cm.M(21.0f) + cm.M(132.0f), getMeasuredWidth());
        int M = cm.M(21.0f);
        int E = wz8.E(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = E;
        float measuredHeight = getMeasuredHeight() - E;
        RectF rectF = this.f;
        rectF.set(f5, f6, C, measuredHeight);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[sybVar.getValue()];
            this.K = 1.0f;
            this.L = lq2.f(0.9f, j6c.v0(null, j6c.X5, false), j6c.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[sybVar.getValue()] != this.M) {
                this.L = lq2.f(this.K, this.L, lq2.f(0.9f, j6c.v0(null, j6c.X5, false), j6c.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[sybVar.getValue()];
            }
        }
        float f7 = this.K;
        if (f7 != f) {
            float f8 = f7 + 0.16f;
            this.K = f8;
            if (f8 > f) {
                this.K = f;
            } else {
                invalidate();
            }
        }
        int i3 = this.L;
        int i4 = j6c.X5;
        int f9 = lq2.f(this.K, i3, lq2.f(0.9f, j6c.v0(null, i4, false), j6c.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint3);
        paint3.setColor(j6c.v0(null, i4, false));
        paint3.setAlpha(v18.d4);
        rectF.set(f5, f6, C - cm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-cm.M(1.0f), -cm.M(1.0f));
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(j6c.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), cm.M(15.0f), paint3);
        float centerY = rectF.centerY() - cm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + cm.M(23.0f) + 0.0f, centerY, rectF.right - cm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + cm.M(6.0f);
        canvas.drawLine(rectF.left + cm.M(23.0f) + 0.0f, centerY2, rectF.right - cm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            syb sybVar = this.h;
            int value = sybVar.getValue() + 1;
            if (value > sybVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            sybVar.a(true);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setContentDescription(this.n[this.h.getValue()]);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, null));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = j6c.v0(null, j6c.d5, false);
        this.a = v0;
        syb sybVar = this.h;
        sybVar.setTextColor(v0);
        sybVar.invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
