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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hzb extends FrameLayout implements ypd {
    public int H;
    public final ti9[] I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public ptb O;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final gzb h;
    public final String[] n;
    public final int[] r;
    public final qi9[] s;
    public final qi9[] w;
    public final int[] x;
    public final int[] y;

    public hzb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{oo6.M0(2131743764, null), oo6.M0(2131743763, null), oo6.M0(2131743768, null), oo6.M0(2131743765, null), oo6.M0(2131743767, null), oo6.M0(2131743766, null)};
        this.r = new int[]{r7, r7, r7, r7, fqd.S5, fqd.X8};
        this.s = new qi9[6];
        this.w = new qi9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.I = new ti9[2];
        this.K = 1.0f;
        int i2 = fqd.W8;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(an.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(an.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(an.M(2.0f));
        gzb gzbVar = new gzb(this, context);
        this.h = gzbVar;
        this.a = fqd.v0(null, fqd.d5, false);
        gzbVar.setMinValue(0);
        gzbVar.setDrawDividers(false);
        boolean isEmpty = wp7.w1(i).L0.isEmpty();
        gzbVar.setMaxValue(isEmpty ? 4 : 5);
        gzbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        gzbVar.setWrapSelectorWheel(true);
        gzbVar.setFormatter(new fzb(this));
        gzbVar.setOnValueChangedListener(new fzb(this));
        gzbVar.setImportantForAccessibility(2);
        gzbVar.setValue(pwa.m(i));
        addView(gzbVar, hyg.d(q28.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.H = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.I[i3] = new ti9(context);
            addView(this.I[i3], hyg.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        qi9 a = a(this.h.getValue());
        if (a != null) {
            this.I[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        an.Y3(this.I[0], true, 0.5f, true, false);
        an.Y3(this.I[1], false, 0.5f, true, false);
        this.J = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.N = this.h.getValue();
    }

    public final qi9 a(int i) {
        qi9[] qi9VarArr = this.s;
        if (qi9VarArr[i] == null) {
            qi9VarArr[i] = new qi9(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, an.M(28.0f), an.M(28.0f), true, null);
            c(i);
        }
        return qi9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.O != null || this.N == (value = this.h.getValue())) {
            return;
        }
        this.N = value;
        int i = (this.H + 1) % 2;
        qi9 a = a(value);
        ti9[] ti9VarArr = this.I;
        if (a != null) {
            if (ti9VarArr[i].getVisibility() != 0) {
                a.J(0, false, false);
            }
            ti9VarArr[i].setAnimation(a);
            ti9VarArr[i].d();
        } else {
            ti9VarArr[i].a();
        }
        an.Y3(ti9VarArr[this.H], false, 0.5f, true, true);
        an.Y3(ti9VarArr[i], true, 0.5f, true, true);
        this.H = i;
        ptb ptbVar = new ptb(this, (byte) 6);
        this.O = ptbVar;
        an.i3(ptbVar, 150L);
    }

    public final void c(int i) {
        qi9[] qi9VarArr = this.s;
        if (qi9VarArr[i] != null) {
            int f = fr2.f(0.9f, fqd.v0(null, fqd.X5, false), fqd.v0(null, fqd.W8, false));
            int i2 = fqd.Y8;
            int v0 = fqd.v0(null, i2, false);
            qi9 qi9Var = qi9VarArr[i];
            qi9[] qi9VarArr2 = this.w;
            qi9 qi9Var2 = qi9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (qi9Var == qi9Var2 && v0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            qi9VarArr2[i] = qi9Var;
            iArr2[i] = v0;
            iArr[i] = f;
            if (i != 2) {
                hrd.x(this, qi9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            qi9VarArr[i].M(f, "Arrow");
            qi9VarArr[i].M(v0, "Box2");
            qi9VarArr[i].M(v0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        gzb gzbVar = this.h;
        boolean z = gzbVar.getValue() == 5;
        float f2 = this.J;
        ti9[] ti9VarArr = this.I;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.J = f3;
                if (f3 > 1.0f) {
                    this.J = 1.0f;
                } else {
                    ti9VarArr[0].invalidate();
                    ti9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.J = f4;
            if (f4 < 0.0f) {
                this.J = 0.0f;
            } else {
                ti9VarArr[0].invalidate();
                ti9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = fqd.G6;
        int v0 = fqd.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = fqd.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = g09.C(16.0f, an.M(21.0f) + an.M(132.0f), getMeasuredWidth());
        int M = an.M(21.0f);
        int E = g09.E(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = E;
        float measuredHeight = getMeasuredHeight() - E;
        RectF rectF = this.f;
        rectF.set(f5, f6, C, measuredHeight);
        int i2 = this.M;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.M = iArr[gzbVar.getValue()];
            this.K = 1.0f;
            this.L = fr2.f(0.9f, fqd.v0(null, fqd.X5, false), fqd.v0(null, this.M, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[gzbVar.getValue()] != this.M) {
                this.L = fr2.f(this.K, this.L, fr2.f(0.9f, fqd.v0(null, fqd.X5, false), fqd.v0(null, this.M, false)));
                this.K = 0.0f;
                this.M = iArr[gzbVar.getValue()];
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
        int i4 = fqd.X5;
        int f9 = fr2.f(this.K, i3, fr2.f(0.9f, fqd.v0(null, i4, false), fqd.v0(null, this.M, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint3);
        paint3.setColor(fqd.v0(null, i4, false));
        paint3.setAlpha(q28.d4);
        rectF.set(f5, f6, C - an.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-an.M(1.0f), -an.M(1.0f));
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(fqd.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), an.M(15.0f), paint3);
        float centerY = rectF.centerY() - an.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + an.M(23.0f) + 0.0f, centerY, rectF.right - an.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + an.M(6.0f);
        canvas.drawLine(rectF.left + an.M(23.0f) + 0.0f, centerY2, rectF.right - an.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            gzb gzbVar = this.h;
            int value = gzbVar.getValue() + 1;
            if (value > gzbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            gzbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = fqd.v0(null, fqd.d5, false);
        this.a = v0;
        gzb gzbVar = this.h;
        gzbVar.setTextColor(v0);
        gzbVar.invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
