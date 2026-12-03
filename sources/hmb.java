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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hmb extends FrameLayout implements ptb {
    public int E;
    public final o79[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public ocb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final gmb h;
    public final String[] n;
    public final int[] r;
    public final l79[] s;
    public final l79[] w;
    public final int[] x;
    public final int[] y;

    public hmb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{pf6.M0(2131743954, null), pf6.M0(2131743953, null), pf6.M0(2131743958, null), pf6.M0(2131743955, null), pf6.M0(2131743957, null), pf6.M0(2131743956, null)};
        this.r = new int[]{r7, r7, r7, r7, xtb.Y5, xtb.d9};
        this.s = new l79[6];
        this.w = new l79[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new o79[2];
        this.H = 1.0f;
        int i2 = xtb.c9;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ol.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ol.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(ol.M(2.0f));
        gmb gmbVar = new gmb(this, context);
        this.h = gmbVar;
        this.a = xtb.w0(null, xtb.j5, false);
        gmbVar.setMinValue(0);
        gmbVar.setDrawDividers(false);
        boolean isEmpty = zg7.s1(i).G0.isEmpty();
        gmbVar.setMaxValue(isEmpty ? 4 : 5);
        gmbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        gmbVar.setWrapSelectorWheel(true);
        gmbVar.setFormatter(new fmb(this));
        gmbVar.setOnValueChangedListener(new fmb(this));
        gmbVar.setImportantForAccessibility(2);
        gmbVar.setValue(mka.m(i));
        addView(gmbVar, tye.d(es7.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.F[i3] = new o79(context);
            addView(this.F[i3], tye.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        l79 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        ol.U3(this.F[0], true, 0.5f, true, false);
        ol.U3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final l79 a(int i) {
        l79[] l79VarArr = this.s;
        if (l79VarArr[i] == null) {
            l79VarArr[i] = new l79(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, ol.M(28.0f), ol.M(28.0f), true, null);
            c(i);
        }
        return l79VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L != null || this.K == (value = this.h.getValue())) {
            return;
        }
        this.K = value;
        int i = (this.E + 1) % 2;
        l79 a = a(value);
        o79[] o79VarArr = this.F;
        if (a != null) {
            if (o79VarArr[i].getVisibility() != 0) {
                a.I(0, false, false);
            }
            o79VarArr[i].setAnimation(a);
            o79VarArr[i].d();
        } else {
            o79VarArr[i].a();
        }
        ol.U3(o79VarArr[this.E], false, 0.5f, true, true);
        ol.U3(o79VarArr[i], true, 0.5f, true, true);
        this.E = i;
        ocb ocbVar = new ocb(this, (byte) 14);
        this.L = ocbVar;
        ol.e3(ocbVar, 150L);
    }

    public final void c(int i) {
        l79[] l79VarArr = this.s;
        if (l79VarArr[i] != null) {
            int f = lo2.f(0.9f, xtb.w0(null, xtb.d6, false), xtb.w0(null, xtb.c9, false));
            int i2 = xtb.e9;
            int w0 = xtb.w0(null, i2, false);
            l79 l79Var = l79VarArr[i];
            l79[] l79VarArr2 = this.w;
            l79 l79Var2 = l79VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (l79Var == l79Var2 && w0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            l79VarArr2[i] = l79Var;
            iArr2[i] = w0;
            iArr[i] = f;
            if (i != 2) {
                vub.x(this, l79VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            l79VarArr[i].L(f, "Arrow");
            l79VarArr[i].L(w0, "Box2");
            l79VarArr[i].L(w0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        gmb gmbVar = this.h;
        boolean z = gmbVar.getValue() == 5;
        float f2 = this.G;
        o79[] o79VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    o79VarArr[0].invalidate();
                    o79VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                o79VarArr[0].invalidate();
                o79VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = xtb.M6;
        int w0 = xtb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = xtb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = op8.B(16.0f, ol.M(21.0f) + ol.M(132.0f), getMeasuredWidth());
        int M = ol.M(21.0f);
        int D = op8.D(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = D;
        float measuredHeight = getMeasuredHeight() - D;
        RectF rectF = this.f;
        rectF.set(f5, f6, B, measuredHeight);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[gmbVar.getValue()];
            this.H = 1.0f;
            this.I = lo2.f(0.9f, xtb.w0(null, xtb.d6, false), xtb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[gmbVar.getValue()] != this.J) {
                this.I = lo2.f(this.H, this.I, lo2.f(0.9f, xtb.w0(null, xtb.d6, false), xtb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[gmbVar.getValue()];
            }
        }
        float f7 = this.H;
        if (f7 != f) {
            float f8 = f7 + 0.16f;
            this.H = f8;
            if (f8 > f) {
                this.H = f;
            } else {
                invalidate();
            }
        }
        int i3 = this.I;
        int i4 = xtb.d6;
        int f9 = lo2.f(this.H, i3, lo2.f(0.9f, xtb.w0(null, i4, false), xtb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint3);
        paint3.setColor(xtb.w0(null, i4, false));
        paint3.setAlpha(es7.d4);
        rectF.set(f5, f6, B - ol.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-ol.M(1.0f), -ol.M(1.0f));
        canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(xtb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), ol.M(15.0f), paint3);
        float centerY = rectF.centerY() - ol.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + ol.M(23.0f) + 0.0f, centerY, rectF.right - ol.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + ol.M(6.0f);
        canvas.drawLine(rectF.left + ol.M(23.0f) + 0.0f, centerY2, rectF.right - ol.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            gmb gmbVar = this.h;
            int value = gmbVar.getValue() + 1;
            if (value > gmbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            gmbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = xtb.w0(null, xtb.j5, false);
        this.a = w0;
        gmb gmbVar = this.h;
        gmbVar.setTextColor(w0);
        gmbVar.invalidate();
    }

    @Override // ptb
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
