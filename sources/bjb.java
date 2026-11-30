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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bjb extends FrameLayout implements hqb {
    public int E;
    public final m49[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public ibb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final ajb h;
    public final String[] n;
    public final int[] r;
    public final j49[] s;
    public final j49[] w;
    public final int[] x;
    public final int[] y;

    public bjb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{sc6.M0(2131743960, null), sc6.M0(2131743959, null), sc6.M0(2131743964, null), sc6.M0(2131743961, null), sc6.M0(2131743963, null), sc6.M0(2131743962, null)};
        this.r = new int[]{r7, r7, r7, r7, pqb.Y5, pqb.d9};
        this.s = new j49[6];
        this.w = new j49[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new m49[2];
        this.H = 1.0f;
        int i2 = pqb.c9;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(gl.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(gl.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(gl.M(2.0f));
        ajb ajbVar = new ajb(this, context);
        this.h = ajbVar;
        this.a = pqb.w0(null, pqb.j5, false);
        ajbVar.setMinValue(0);
        ajbVar.setDrawDividers(false);
        boolean isEmpty = ce7.s1(i).G0.isEmpty();
        ajbVar.setMaxValue(isEmpty ? 4 : 5);
        ajbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        ajbVar.setWrapSelectorWheel(true);
        ajbVar.setFormatter(new zib(this));
        ajbVar.setOnValueChangedListener(new zib(this));
        ajbVar.setImportantForAccessibility(2);
        ajbVar.setValue(kha.m(i));
        addView(ajbVar, que.d(ep7.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.F[i3] = new m49(context);
            addView(this.F[i3], que.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        j49 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        gl.U3(this.F[0], true, 0.5f, true, false);
        gl.U3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final j49 a(int i) {
        j49[] j49VarArr = this.s;
        if (j49VarArr[i] == null) {
            j49VarArr[i] = new j49(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, gl.M(28.0f), gl.M(28.0f), true, null);
            c(i);
        }
        return j49VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L != null || this.K == (value = this.h.getValue())) {
            return;
        }
        this.K = value;
        int i = (this.E + 1) % 2;
        j49 a = a(value);
        m49[] m49VarArr = this.F;
        if (a != null) {
            if (m49VarArr[i].getVisibility() != 0) {
                a.I(0, false, false);
            }
            m49VarArr[i].setAnimation(a);
            m49VarArr[i].d();
        } else {
            m49VarArr[i].a();
        }
        gl.U3(m49VarArr[this.E], false, 0.5f, true, true);
        gl.U3(m49VarArr[i], true, 0.5f, true, true);
        this.E = i;
        ibb ibbVar = new ibb(this, (byte) 11);
        this.L = ibbVar;
        gl.e3(ibbVar, 150L);
    }

    public final void c(int i) {
        j49[] j49VarArr = this.s;
        if (j49VarArr[i] != null) {
            int f = en2.f(0.9f, pqb.w0(null, pqb.d6, false), pqb.w0(null, pqb.c9, false));
            int i2 = pqb.e9;
            int w0 = pqb.w0(null, i2, false);
            j49 j49Var = j49VarArr[i];
            j49[] j49VarArr2 = this.w;
            j49 j49Var2 = j49VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (j49Var == j49Var2 && w0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            j49VarArr2[i] = j49Var;
            iArr2[i] = w0;
            iArr[i] = f;
            if (i != 2) {
                nrb.x(this, j49VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            j49VarArr[i].L(f, "Arrow");
            j49VarArr[i].L(w0, "Box2");
            j49VarArr[i].L(w0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        ajb ajbVar = this.h;
        boolean z = ajbVar.getValue() == 5;
        float f2 = this.G;
        m49[] m49VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    m49VarArr[0].invalidate();
                    m49VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                m49VarArr[0].invalidate();
                m49VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = pqb.M6;
        int w0 = pqb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = pqb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = km8.B(16.0f, gl.M(21.0f) + gl.M(132.0f), getMeasuredWidth());
        int M = gl.M(21.0f);
        int D = km8.D(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = D;
        float measuredHeight = getMeasuredHeight() - D;
        RectF rectF = this.f;
        rectF.set(f5, f6, B, measuredHeight);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[ajbVar.getValue()];
            this.H = 1.0f;
            this.I = en2.f(0.9f, pqb.w0(null, pqb.d6, false), pqb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[ajbVar.getValue()] != this.J) {
                this.I = en2.f(this.H, this.I, en2.f(0.9f, pqb.w0(null, pqb.d6, false), pqb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[ajbVar.getValue()];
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
        int i4 = pqb.d6;
        int f9 = en2.f(this.H, i3, en2.f(0.9f, pqb.w0(null, i4, false), pqb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint3.setColor(pqb.w0(null, i4, false));
        paint3.setAlpha(ep7.d4);
        rectF.set(f5, f6, B - gl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-gl.M(1.0f), -gl.M(1.0f));
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(pqb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), gl.M(15.0f), paint3);
        float centerY = rectF.centerY() - gl.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + gl.M(23.0f) + 0.0f, centerY, rectF.right - gl.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + gl.M(6.0f);
        canvas.drawLine(rectF.left + gl.M(23.0f) + 0.0f, centerY2, rectF.right - gl.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            ajb ajbVar = this.h;
            int value = ajbVar.getValue() + 1;
            if (value > ajbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            ajbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = pqb.w0(null, pqb.j5, false);
        this.a = w0;
        ajb ajbVar = this.h;
        ajbVar.setTextColor(w0);
        ajbVar.invalidate();
    }

    @Override // hqb
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
