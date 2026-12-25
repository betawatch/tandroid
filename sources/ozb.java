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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ozb extends FrameLayout implements w6c {
    public int H;
    public final yi9[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public tsb O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final nzb h;
    public final String[] n;
    public final int[] r;
    public final vi9[] s;
    public final vi9[] w;
    public final int[] x;
    public final int[] y;

    public ozb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{uo6.M0(2131743764, null), uo6.M0(2131743763, null), uo6.M0(2131743768, null), uo6.M0(2131743765, null), uo6.M0(2131743767, null), uo6.M0(2131743766, null)};
        this.r = new int[]{r7, r7, r7, r7, d7c.S5, d7c.X8};
        this.s = new vi9[6];
        this.w = new vi9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new yi9[2];
        this.K = 1.0f;
        int i2 = d7c.W8;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(cn.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(cn.M(2.0f));
        nzb nzbVar = new nzb(this, context);
        this.h = nzbVar;
        this.a = d7c.v0(null, d7c.d5, false);
        nzbVar.setMinValue(0);
        nzbVar.setDrawDividers(false);
        boolean isEmpty = cq7.w1(i).L0.isEmpty();
        nzbVar.setMaxValue(isEmpty ? 4 : 5);
        nzbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        nzbVar.setWrapSelectorWheel(true);
        nzbVar.setFormatter(new mzb(this));
        nzbVar.setOnValueChangedListener(new mzb(this));
        nzbVar.setImportantForAccessibility(2);
        nzbVar.setValue(xwa.m(i));
        addView(nzbVar, eff.d(v28.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.I[i3] = new yi9(context);
            addView(this.I[i3], eff.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        vi9 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        cn.X3(this.I[0], true, 0.5f, true, false);
        cn.X3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final vi9 a(int i) {
        vi9[] vi9VarArr = this.s;
        if (vi9VarArr[i] == null) {
            vi9VarArr[i] = new vi9(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, cn.M(28.0f), cn.M(28.0f), true, null);
            c(i);
        }
        return vi9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O != null || this.N == (value = this.h.getValue())) {
            return;
        }
        this.N = value;
        int i = (this.H + 1) % 2;
        vi9 a = a(value);
        yi9[] yi9VarArr = this.I;
        if (a != null) {
            if (yi9VarArr[i].getVisibility() != 0) {
                a.J(0, false, false);
            }
            yi9VarArr[i].setAnimation(a);
            yi9VarArr[i].d();
        } else {
            yi9VarArr[i].a();
        }
        cn.X3(yi9VarArr[this.H], false, 0.5f, true, true);
        cn.X3(yi9VarArr[i], true, 0.5f, true, true);
        this.H = i;
        tsb tsbVar = new tsb(this, (byte) 8);
        this.O = tsbVar;
        cn.h3(tsbVar, 150L);
    }

    public final void c(int i) {
        vi9[] vi9VarArr = this.s;
        if (vi9VarArr[i] != null) {
            int f = mr2.f(0.9f, d7c.v0(null, d7c.X5, false), d7c.v0(null, d7c.W8, false));
            int i2 = d7c.Y8;
            int v0 = d7c.v0(null, i2, false);
            vi9 vi9Var = vi9VarArr[i];
            vi9[] vi9VarArr2 = this.w;
            vi9 vi9Var2 = vi9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (vi9Var == vi9Var2 && v0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            vi9VarArr2[i] = vi9Var;
            iArr2[i] = v0;
            iArr[i] = f;
            if (i != 2) {
                f8c.x(this, vi9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            vi9VarArr[i].M(f, "Arrow");
            vi9VarArr[i].M(v0, "Box2");
            vi9VarArr[i].M(v0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        nzb nzbVar = this.h;
        boolean z = nzbVar.getValue() == 5;
        float f2 = this.J;
        yi9[] yi9VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    yi9VarArr[0].invalidate();
                    yi9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                yi9VarArr[0].invalidate();
                yi9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = d7c.G6;
        int v0 = d7c.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = d7c.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = k09.C(16.0f, cn.M(21.0f) + cn.M(132.0f), getMeasuredWidth());
        int M = cn.M(21.0f);
        int E = k09.E(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = E;
        float measuredHeight = getMeasuredHeight() - E;
        RectF rectF = this.f;
        rectF.set(f5, f6, C, measuredHeight);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[nzbVar.getValue()];
            this.K = 1.0f;
            this.L = mr2.f(0.9f, d7c.v0(null, d7c.X5, false), d7c.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[nzbVar.getValue()] != this.M) {
                this.L = mr2.f(this.K, this.L, mr2.f(0.9f, d7c.v0(null, d7c.X5, false), d7c.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[nzbVar.getValue()];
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
        int i4 = d7c.X5;
        int f9 = mr2.f(this.K, i3, mr2.f(0.9f, d7c.v0(null, i4, false), d7c.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint3);
        paint3.setColor(d7c.v0(null, i4, false));
        paint3.setAlpha(v28.d4);
        rectF.set(f5, f6, C - cn.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-cn.M(1.0f), -cn.M(1.0f));
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(d7c.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), cn.M(15.0f), paint3);
        float centerY = rectF.centerY() - cn.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + cn.M(23.0f) + 0.0f, centerY, rectF.right - cn.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + cn.M(6.0f);
        canvas.drawLine(rectF.left + cn.M(23.0f) + 0.0f, centerY2, rectF.right - cn.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            nzb nzbVar = this.h;
            int value = nzbVar.getValue() + 1;
            if (value > nzbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            nzbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = d7c.v0(null, d7c.d5, false);
        this.a = v0;
        nzb nzbVar = this.h;
        nzbVar.setTextColor(v0);
        nzbVar.invalidate();
    }

    @Override // w6c
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
