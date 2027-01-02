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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class feb extends FrameLayout implements xue {
    public int H;
    public final p39[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public x7b O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final eeb h;
    public final String[] n;
    public final int[] r;
    public final n39[] s;
    public final n39[] w;
    public final int[] x;
    public final int[] y;

    public feb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{md6.M0(2131743666, null), md6.M0(2131743665, null), md6.M0(2131743670, null), md6.M0(2131743667, null), md6.M0(2131743669, null), md6.M0(2131743668, null)};
        this.r = new int[]{r7, r7, r7, r7, eve.S5, eve.X8};
        this.s = new n39[6];
        this.w = new n39[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new p39[2];
        this.K = 1.0f;
        int i2 = eve.W8;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(pm.M(2.0f));
        eeb eebVar = new eeb(this, context);
        this.h = eebVar;
        this.a = eve.v0(null, eve.d5, false);
        eebVar.setMinValue(0);
        eebVar.setDrawDividers(false);
        boolean isEmpty = rd7.w1(i).L0.isEmpty();
        eebVar.setMaxValue(isEmpty ? 4 : 5);
        eebVar.setAllItemsCount(!isEmpty ? 6 : 5);
        eebVar.setWrapSelectorWheel(true);
        eebVar.setFormatter(new deb(this));
        eebVar.setOnValueChangedListener(new deb(this));
        eebVar.setImportantForAccessibility(2);
        eebVar.setValue(yda.m(i));
        addView(eebVar, f2i.d(jq7.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.I[i3] = new p39(context);
            addView(this.I[i3], f2i.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        n39 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        pm.Y3(this.I[0], true, 0.5f, true, false);
        pm.Y3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final n39 a(int i) {
        n39[] n39VarArr = this.s;
        if (n39VarArr[i] == null) {
            n39VarArr[i] = new n39(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, pm.M(28.0f), pm.M(28.0f), true, null);
            c(i);
        }
        return n39VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O != null || this.N == (value = this.h.getValue())) {
            return;
        }
        this.N = value;
        int i = (this.H + 1) % 2;
        n39 a = a(value);
        p39[] p39VarArr = this.I;
        if (a != null) {
            if (p39VarArr[i].getVisibility() != 0) {
                a.J(0, false, false);
            }
            p39VarArr[i].setAnimation(a);
            p39VarArr[i].d();
        } else {
            p39VarArr[i].a();
        }
        pm.Y3(p39VarArr[this.H], false, 0.5f, true, true);
        pm.Y3(p39VarArr[i], true, 0.5f, true, true);
        this.H = i;
        x7b x7bVar = new x7b(this, (byte) 7);
        this.O = x7bVar;
        pm.i3(x7bVar, 150L);
    }

    public final void c(int i) {
        n39[] n39VarArr = this.s;
        if (n39VarArr[i] != null) {
            int f = im2.f(0.9f, eve.v0(null, eve.X5, false), eve.v0(null, eve.W8, false));
            int i2 = eve.Y8;
            int v0 = eve.v0(null, i2, false);
            n39 n39Var = n39VarArr[i];
            n39[] n39VarArr2 = this.w;
            n39 n39Var2 = n39VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (n39Var == n39Var2 && v0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            n39VarArr2[i] = n39Var;
            iArr2[i] = v0;
            iArr[i] = f;
            if (i != 2) {
                fwe.x(this, n39VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            n39VarArr[i].M(f, "Arrow");
            n39VarArr[i].M(v0, "Box2");
            n39VarArr[i].M(v0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        eeb eebVar = this.h;
        boolean z = eebVar.getValue() == 5;
        float f2 = this.J;
        p39[] p39VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    p39VarArr[0].invalidate();
                    p39VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                p39VarArr[0].invalidate();
                p39VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = eve.G6;
        int v0 = eve.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = eve.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = qm8.C(16.0f, pm.M(21.0f) + pm.M(132.0f), getMeasuredWidth());
        int M = pm.M(21.0f);
        int E = qm8.E(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = E;
        float measuredHeight = getMeasuredHeight() - E;
        RectF rectF = this.f;
        rectF.set(f5, f6, C, measuredHeight);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[eebVar.getValue()];
            this.K = 1.0f;
            this.L = im2.f(0.9f, eve.v0(null, eve.X5, false), eve.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[eebVar.getValue()] != this.M) {
                this.L = im2.f(this.K, this.L, im2.f(0.9f, eve.v0(null, eve.X5, false), eve.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[eebVar.getValue()];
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
        int i4 = eve.X5;
        int f9 = im2.f(this.K, i3, im2.f(0.9f, eve.v0(null, i4, false), eve.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint3);
        paint3.setColor(eve.v0(null, i4, false));
        paint3.setAlpha(jq7.d4);
        rectF.set(f5, f6, C - pm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-pm.M(1.0f), -pm.M(1.0f));
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(eve.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), pm.M(15.0f), paint3);
        float centerY = rectF.centerY() - pm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + pm.M(23.0f) + 0.0f, centerY, rectF.right - pm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + pm.M(6.0f);
        canvas.drawLine(rectF.left + pm.M(23.0f) + 0.0f, centerY2, rectF.right - pm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            eeb eebVar = this.h;
            int value = eebVar.getValue() + 1;
            if (value > eebVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            eebVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = eve.v0(null, eve.d5, false);
        this.a = v0;
        eeb eebVar = this.h;
        eebVar.setTextColor(v0);
        eebVar.invalidate();
    }

    @Override // xue
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
