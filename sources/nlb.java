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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nlb extends FrameLayout implements vsb {
    public int E;
    public final u69[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public ubb L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final mlb h;
    public final String[] n;
    public final int[] r;
    public final r69[] s;
    public final r69[] w;
    public final int[] x;
    public final int[] y;

    public nlb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{ve6.M0(2131743960, null), ve6.M0(2131743959, null), ve6.M0(2131743964, null), ve6.M0(2131743961, null), ve6.M0(2131743963, null), ve6.M0(2131743962, null)};
        this.r = new int[]{r7, r7, r7, r7, ctb.Y5, ctb.d9};
        this.s = new r69[6];
        this.w = new r69[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new u69[2];
        this.H = 1.0f;
        int i2 = ctb.c9;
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
        mlb mlbVar = new mlb(this, context);
        this.h = mlbVar;
        this.a = ctb.w0(null, ctb.j5, false);
        mlbVar.setMinValue(0);
        mlbVar.setDrawDividers(false);
        boolean isEmpty = fg7.s1(i).G0.isEmpty();
        mlbVar.setMaxValue(isEmpty ? 4 : 5);
        mlbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        mlbVar.setWrapSelectorWheel(true);
        mlbVar.setFormatter(new llb(this));
        mlbVar.setOnValueChangedListener(new llb(this));
        mlbVar.setImportantForAccessibility(2);
        mlbVar.setValue(vja.m(i));
        addView(mlbVar, uxe.d(nr7.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.F[i3] = new u69(context);
            addView(this.F[i3], uxe.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        r69 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.H(a.e[0] - 1);
        }
        gl.U3(this.F[0], true, 0.5f, true, false);
        gl.U3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final r69 a(int i) {
        r69[] r69VarArr = this.s;
        if (r69VarArr[i] == null) {
            r69VarArr[i] = new r69(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, gl.M(28.0f), gl.M(28.0f), true, null);
            c(i);
        }
        return r69VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L != null || this.K == (value = this.h.getValue())) {
            return;
        }
        this.K = value;
        int i = (this.E + 1) % 2;
        r69 a = a(value);
        u69[] u69VarArr = this.F;
        if (a != null) {
            if (u69VarArr[i].getVisibility() != 0) {
                a.I(0, false, false);
            }
            u69VarArr[i].setAnimation(a);
            u69VarArr[i].d();
        } else {
            u69VarArr[i].a();
        }
        gl.U3(u69VarArr[this.E], false, 0.5f, true, true);
        gl.U3(u69VarArr[i], true, 0.5f, true, true);
        this.E = i;
        ubb ubbVar = new ubb(this, (byte) 14);
        this.L = ubbVar;
        gl.e3(ubbVar, 150L);
    }

    public final void c(int i) {
        r69[] r69VarArr = this.s;
        if (r69VarArr[i] != null) {
            int f = yn2.f(0.9f, ctb.w0(null, ctb.d6, false), ctb.w0(null, ctb.c9, false));
            int i2 = ctb.e9;
            int w0 = ctb.w0(null, i2, false);
            r69 r69Var = r69VarArr[i];
            r69[] r69VarArr2 = this.w;
            r69 r69Var2 = r69VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (r69Var == r69Var2 && w0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            r69VarArr2[i] = r69Var;
            iArr2[i] = w0;
            iArr[i] = f;
            if (i != 2) {
                aub.x(this, r69VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            r69VarArr[i].L(f, "Arrow");
            r69VarArr[i].L(w0, "Box2");
            r69VarArr[i].L(w0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        mlb mlbVar = this.h;
        boolean z = mlbVar.getValue() == 5;
        float f2 = this.G;
        u69[] u69VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    u69VarArr[0].invalidate();
                    u69VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                u69VarArr[0].invalidate();
                u69VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = ctb.M6;
        int w0 = ctb.w0(null, i, false);
        Paint paint = this.b;
        paint.setColor(w0);
        int w02 = ctb.w0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(w02);
        int B = yo8.B(16.0f, gl.M(21.0f) + gl.M(132.0f), getMeasuredWidth());
        int M = gl.M(21.0f);
        int D = yo8.D(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = D;
        float measuredHeight = getMeasuredHeight() - D;
        RectF rectF = this.f;
        rectF.set(f5, f6, B, measuredHeight);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[mlbVar.getValue()];
            this.H = 1.0f;
            this.I = yn2.f(0.9f, ctb.w0(null, ctb.d6, false), ctb.w0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[mlbVar.getValue()] != this.J) {
                this.I = yn2.f(this.H, this.I, yn2.f(0.9f, ctb.w0(null, ctb.d6, false), ctb.w0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[mlbVar.getValue()];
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
        int i4 = ctb.d6;
        int f9 = yn2.f(this.H, i3, yn2.f(0.9f, ctb.w0(null, i4, false), ctb.w0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint3.setColor(ctb.w0(null, i4, false));
        paint3.setAlpha(nr7.d4);
        rectF.set(f5, f6, B - gl.M(58.0f), getMeasuredHeight() - D);
        rectF.inset(-gl.M(1.0f), -gl.M(1.0f));
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(ctb.w0(null, i, false));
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
            mlb mlbVar = this.h;
            int value = mlbVar.getValue() + 1;
            if (value > mlbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            mlbVar.a(true);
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
        int w0 = ctb.w0(null, ctb.j5, false);
        this.a = w0;
        mlb mlbVar = this.h;
        mlbVar.setTextColor(w0);
        mlbVar.invalidate();
    }

    @Override // vsb
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
