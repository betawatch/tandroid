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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class unb extends FrameLayout implements evb {
    public int E;
    public final x89[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public icb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final tnb h;
    public final String[] n;
    public final int[] r;
    public final u89[] s;
    public final u89[] w;
    public final int[] x;
    public final int[] y;

    public unb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{ag6.M0(2131743909, null), ag6.M0(2131743908, null), ag6.M0(2131743913, null), ag6.M0(2131743910, null), ag6.M0(2131743912, null), ag6.M0(2131743911, null)};
        this.r = new int[]{r7, r7, r7, r7, lvb.Y5, lvb.d9};
        this.s = new u89[6];
        this.w = new u89[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new x89[2];
        this.H = 1.0f;
        int i2 = lvb.c9;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pl.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pl.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(pl.M(2.0f));
        tnb tnbVar = new tnb(this, context);
        this.h = tnbVar;
        this.a = lvb.w0(null, lvb.j5, false);
        tnbVar.setMinValue(0);
        tnbVar.setDrawDividers(false);
        boolean isEmpty = kh7.s1(i).I0.isEmpty();
        tnbVar.setMaxValue(isEmpty ? 4 : 5);
        tnbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        tnbVar.setWrapSelectorWheel(true);
        tnbVar.setFormatter(new snb(this));
        tnbVar.setOnValueChangedListener(new snb(this));
        tnbVar.setImportantForAccessibility(2);
        tnbVar.setValue(tla.m(i));
        addView(tnbVar, j0f.d(rt7.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.F[i3] = new x89(context);
            addView(this.F[i3], j0f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        u89 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        pl.V3(this.F[0], true, 0.5f, true, false);
        pl.V3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final u89 a(int i) {
        u89[] u89VarArr = this.s;
        if (u89VarArr[i] == null) {
            u89VarArr[i] = new u89(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, pl.M(28.0f), pl.M(28.0f), true, null);
            c(i);
        }
        return u89VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L != null || this.K == (value = this.h.getValue())) {
            return;
        }
        this.K = value;
        int i = (this.E + 1) % 2;
        u89 a = a(value);
        x89[] x89VarArr = this.F;
        if (a != null) {
            if (x89VarArr[i].getVisibility() != 0) {
                a.J(0, false, false);
            }
            x89VarArr[i].setAnimation(a);
            x89VarArr[i].d();
        } else {
            x89VarArr[i].a();
        }
        pl.V3(x89VarArr[this.E], false, 0.5f, true, true);
        pl.V3(x89VarArr[i], true, 0.5f, true, true);
        this.E = i;
        icb icbVar = new icb(this, (byte) 20);
        this.L = icbVar;
        pl.f3(icbVar, 150L);
    }

    public final void c(int i) {
        u89[] u89VarArr = this.s;
        if (u89VarArr[i] != null) {
            int f = mo2.f(0.9f, lvb.w0(null, lvb.d6, false), lvb.w0(null, lvb.c9, false));
            int i2 = lvb.e9;
            int w0 = lvb.w0(null, i2, false);
            u89 u89Var = u89VarArr[i];
            u89[] u89VarArr2 = this.w;
            u89 u89Var2 = u89VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (u89Var == u89Var2 && w0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            u89VarArr2[i] = u89Var;
            iArr2[i] = w0;
            iArr[i] = f;
            if (i != 2) {
                jwb.x(this, u89VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            u89VarArr[i].M(f, "Arrow");
            u89VarArr[i].M(w0, "Box2");
            u89VarArr[i].M(w0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        tnb tnbVar = this.h;
        boolean z = tnbVar.getValue() == 5;
        float f2 = this.G;
        x89[] x89VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    x89VarArr[0].invalidate();
                    x89VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                x89VarArr[0].invalidate();
                x89VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = lvb.M6;
        int w0 = lvb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = lvb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = xq8.B(16.0f, pl.M(21.0f) + pl.M(132.0f), getMeasuredWidth());
        int M = pl.M(21.0f);
        int D = xq8.D(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = D;
        float measuredHeight = getMeasuredHeight() - D;
        RectF rectF = this.f;
        rectF.set(f5, f6, B, measuredHeight);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[tnbVar.getValue()];
            this.H = 1.0f;
            this.I = mo2.f(0.9f, lvb.w0(null, lvb.d6, false), lvb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[tnbVar.getValue()] != this.J) {
                this.I = mo2.f(this.H, this.I, mo2.f(0.9f, lvb.w0(null, lvb.d6, false), lvb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[tnbVar.getValue()];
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
        int i4 = lvb.d6;
        int f9 = mo2.f(this.H, i3, mo2.f(0.9f, lvb.w0(null, i4, false), lvb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        paint3.setColor(lvb.w0(null, i4, false));
        paint3.setAlpha(rt7.d4);
        rectF.set(f5, f6, B - pl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-pl.M(1.0f), -pl.M(1.0f));
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(lvb.w0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), pl.M(15.0f), paint3);
        float centerY = rectF.centerY() - pl.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + pl.M(23.0f) + 0.0f, centerY, rectF.right - pl.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + pl.M(6.0f);
        canvas.drawLine(rectF.left + pl.M(23.0f) + 0.0f, centerY2, rectF.right - pl.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            tnb tnbVar = this.h;
            int value = tnbVar.getValue() + 1;
            if (value > tnbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            tnbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int w0 = lvb.w0(null, lvb.j5, false);
        this.a = w0;
        tnb tnbVar = this.h;
        tnbVar.setTextColor(w0);
        tnbVar.invalidate();
    }

    @Override // evb
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
