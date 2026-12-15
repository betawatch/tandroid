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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mqb extends FrameLayout implements vxb {
    public int E;
    public final gb9[] F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public x8b L;
    public int a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final lqb h;
    public final String[] n;
    public final int[] r;
    public final db9[] s;
    public final db9[] w;
    public final int[] x;
    public final int[] y;

    public mqb(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.n = new String[]{hi6.M0(2131743871, null), hi6.M0(2131743870, null), hi6.M0(2131743875, null), hi6.M0(2131743872, null), hi6.M0(2131743874, null), hi6.M0(2131743873, null)};
        this.r = new int[]{r7, r7, r7, r7, cyb.S5, cyb.X8};
        this.s = new db9[6];
        this.w = new db9[6];
        this.x = new int[6];
        this.y = new int[6];
        this.F = new gb9[2];
        this.H = 1.0f;
        int i2 = cyb.W8;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(1.0f));
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(5.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(bm.M(2.0f));
        lqb lqbVar = new lqb(this, context);
        this.h = lqbVar;
        this.a = cyb.v0(null, cyb.d5, false);
        lqbVar.setMinValue(0);
        lqbVar.setDrawDividers(false);
        boolean isEmpty = lj7.s1(i).I0.isEmpty();
        lqbVar.setMaxValue(isEmpty ? 4 : 5);
        lqbVar.setAllItemsCount(!isEmpty ? 6 : 5);
        lqbVar.setWrapSelectorWheel(true);
        lqbVar.setFormatter(new kqb(this));
        lqbVar.setOnValueChangedListener(new kqb(this));
        lqbVar.setImportantForAccessibility(2);
        lqbVar.setValue(goa.m(i));
        addView(lqbVar, h3f.d(rv7.P1, -1.0f, 5, 21.0f, 0.0f, 21.0f, 0.0f));
        setWillNotDraw(false);
        this.E = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            this.F[i3] = new gb9(context);
            addView(this.F[i3], h3f.d(28, 28.0f, 21, 0.0f, 0.0f, 184.0f, 0.0f));
        }
        db9 a = a(this.h.getValue());
        if (a != null) {
            this.F[0].setImageDrawable(a);
            a.I(a.e[0] - 1);
        }
        bm.W3(this.F[0], true, 0.5f, true, false);
        bm.W3(this.F[1], false, 0.5f, true, false);
        this.G = this.h.getValue() != 5 ? 0.0f : 1.0f;
        this.K = this.h.getValue();
    }

    public final db9 a(int i) {
        db9[] db9VarArr = this.s;
        if (db9VarArr[i] == null) {
            db9VarArr[i] = new db9(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? R.raw.swipe_pin : R.raw.swipe_disabled : R.raw.swipe_delete : R.raw.swipe_mute : R.raw.chats_archive : R.raw.swipe_read, bm.M(28.0f), bm.M(28.0f), true, null);
            c(i);
        }
        return db9VarArr[i];
    }

    public final void b() {
        int value;
        if (this.L != null || this.K == (value = this.h.getValue())) {
            return;
        }
        this.K = value;
        int i = (this.E + 1) % 2;
        db9 a = a(value);
        gb9[] gb9VarArr = this.F;
        if (a != null) {
            if (gb9VarArr[i].getVisibility() != 0) {
                a.J(0, false, false);
            }
            gb9VarArr[i].setAnimation(a);
            gb9VarArr[i].d();
        } else {
            gb9VarArr[i].a();
        }
        bm.W3(gb9VarArr[this.E], false, 0.5f, true, true);
        bm.W3(gb9VarArr[i], true, 0.5f, true, true);
        this.E = i;
        x8b x8bVar = new x8b(this, (byte) 27);
        this.L = x8bVar;
        bm.g3(x8bVar, 150L);
    }

    public final void c(int i) {
        db9[] db9VarArr = this.s;
        if (db9VarArr[i] != null) {
            int f = hp2.f(0.9f, cyb.v0(null, cyb.X5, false), cyb.v0(null, cyb.W8, false));
            int i2 = cyb.Y8;
            int v0 = cyb.v0(null, i2, false);
            db9 db9Var = db9VarArr[i];
            db9[] db9VarArr2 = this.w;
            db9 db9Var2 = db9VarArr2[i];
            int[] iArr = this.y;
            int[] iArr2 = this.x;
            if (db9Var == db9Var2 && v0 == iArr2[i] && f == iArr[i]) {
                return;
            }
            db9VarArr2[i] = db9Var;
            iArr2[i] = v0;
            iArr[i] = f;
            if (i != 2) {
                ezb.x(this, db9VarArr[i], i2, null, PorterDuff.Mode.SRC_IN);
                return;
            }
            db9VarArr[i].M(f, "Arrow");
            db9VarArr[i].M(v0, "Box2");
            db9VarArr[i].M(v0, "Box1");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        lqb lqbVar = this.h;
        boolean z = lqbVar.getValue() == 5;
        float f2 = this.G;
        gb9[] gb9VarArr = this.F;
        if (z) {
            if (f2 != 1.0f) {
                float f3 = f2 + 0.053333335f;
                this.G = f3;
                if (f3 > 1.0f) {
                    this.G = 1.0f;
                } else {
                    gb9VarArr[0].invalidate();
                    gb9VarArr[1].invalidate();
                    invalidate();
                }
            }
        } else if (f2 != 0.0f) {
            float f4 = f2 - 0.053333335f;
            this.G = f4;
            if (f4 < 0.0f) {
                this.G = 0.0f;
            } else {
                gb9VarArr[0].invalidate();
                gb9VarArr[1].invalidate();
                invalidate();
            }
        }
        int i = cyb.G6;
        int v0 = cyb.v0(null, i, false);
        Paint paint = this.b;
        paint.setColor(v0);
        int v02 = cyb.v0(null, i, false);
        Paint paint2 = this.d;
        paint2.setColor(v02);
        int C = ct8.C(16.0f, bm.M(21.0f) + bm.M(132.0f), getMeasuredWidth());
        int M = bm.M(21.0f);
        int E = ct8.E(48.0f, getMeasuredHeight(), 2);
        float f5 = M;
        float f6 = E;
        float measuredHeight = getMeasuredHeight() - E;
        RectF rectF = this.f;
        rectF.set(f5, f6, C, measuredHeight);
        int i2 = this.J;
        int[] iArr = this.r;
        if (i2 < 0) {
            this.J = iArr[lqbVar.getValue()];
            this.H = 1.0f;
            this.I = hp2.f(0.9f, cyb.v0(null, cyb.X5, false), cyb.v0(null, this.J, false));
            f = 1.0f;
        } else {
            f = 1.0f;
            if (iArr[lqbVar.getValue()] != this.J) {
                this.I = hp2.f(this.H, this.I, hp2.f(0.9f, cyb.v0(null, cyb.X5, false), cyb.v0(null, this.J, false)));
                this.H = 0.0f;
                this.J = iArr[lqbVar.getValue()];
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
        int i4 = cyb.X5;
        int f9 = hp2.f(this.H, i3, hp2.f(0.9f, cyb.v0(null, i4, false), cyb.v0(null, this.J, false)));
        Paint paint3 = this.c;
        paint3.setColor(f9);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        paint3.setColor(cyb.v0(null, i4, false));
        paint3.setAlpha(rv7.d4);
        rectF.set(f5, f6, C - bm.M(58.0f), getMeasuredHeight() - E);
        rectF.inset(-bm.M(1.0f), -bm.M(1.0f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint3);
        paint.setAlpha(31);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        canvas.save();
        canvas.clipRect(rectF);
        paint3.setColor(cyb.v0(null, i, false));
        paint3.setAlpha(60);
        canvas.drawCircle(rectF.left + 0.0f, rectF.centerY(), bm.M(15.0f), paint3);
        float centerY = rectF.centerY() - bm.M(6.0f);
        paint2.setAlpha(57);
        canvas.drawLine(rectF.left + bm.M(23.0f) + 0.0f, centerY, rectF.right - bm.M(68.0f), centerY, paint2);
        float centerY2 = rectF.centerY() + bm.M(6.0f);
        canvas.drawLine(rectF.left + bm.M(23.0f) + 0.0f, centerY2, rectF.right - bm.M(23.0f), centerY2, paint2);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 1) {
            lqb lqbVar = this.h;
            int value = lqbVar.getValue() + 1;
            if (value > lqbVar.getMaxValue() || value < 0) {
                value = 0;
            }
            setContentDescription(this.n[value]);
            lqbVar.a(true);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
        int v0 = cyb.v0(null, cyb.d5, false);
        this.a = v0;
        lqb lqbVar = this.h;
        lqbVar.setTextColor(v0);
        lqbVar.invalidate();
    }

    @Override // vxb
    public final void updateColors() {
        for (int i = 0; i < this.s.length; i++) {
            c(i);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
