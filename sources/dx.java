// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dx extends FrameLayout implements fee, bhe {
    public final kp5 a;
    public final my b;
    public final cx c;
    public kx d;
    public final gee e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final bx w;

    public dx(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.w = new bx(this, (byte) 0);
        this.a = kp5Var;
        this.b = myVar;
        cx cxVar = new cx(this, activity, kp5Var);
        this.c = cxVar;
        cxVar.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        cxVar.setClipToPadding(false);
        addView(cxVar, nqh.c(-2.0f, -1));
        gee geeVar = new gee(activity, this, ((l) kp5Var).T0);
        this.e = geeVar;
        geeVar.setOrientation(0);
        geeVar.setRowOrderPreserved(true);
        cxVar.addView(geeVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        gee geeVar = this.e;
        int childCount = geeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            aee e = geeVar.e(i2);
            zde zdeVar = e.b;
            if (zdeVar != null) {
                zdeVar.l((nm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a.getClass();
        } else if (actionMasked != 2 && (actionMasked == 1 || actionMasked == 3)) {
            removeCallbacks(this.w);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Paint getHalfLinePaint() {
        return l.y1;
    }

    @Override // fee
    public Paint getHeaderPaint() {
        return l.z1;
    }

    @Override // fee
    public Paint getLinePaint() {
        return l.x1;
    }

    @Override // fee
    public Paint getStripPaint() {
        return l.A1;
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.d;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        gee geeVar = this.e;
        int childCount = geeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zde zdeVar = geeVar.e(i).b;
            if (zdeVar != null) {
                arrayList.add(zdeVar);
            }
        }
    }

    @Override // fee
    public final void i(zde zdeVar, int i) {
        if (!(zdeVar instanceof kx)) {
            return;
        }
        kp5 kp5Var = this.a;
        if (kp5Var.I.isEmpty() || kp5Var.J == null) {
            return;
        }
        kx kxVar = (kx) zdeVar;
        String lowerCase = kxVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(kp5Var.J, i2);
            if (indexOf < 0) {
                return;
            }
            int length = kp5Var.J.length() + indexOf;
            if (indexOf == 0 || nm.M1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.H;
                String str = kp5Var.J + this.s + kxVar.r + indexOf;
                StaticLayout staticLayout = kxVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // android.view.View, jhe
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // fee
    public final zde k(qhc qhcVar, int i) {
        if (qhcVar == null) {
            return null;
        }
        return l.n(this.a, this, null, qhcVar.text, i, -1, this.s, qhcVar.align_right ? Layout.Alignment.ALIGN_OPPOSITE : qhcVar.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.d;
        if (kxVar != null) {
            kxVar.k(this);
        }
        gee geeVar = this.e;
        int childCount = geeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zde zdeVar = geeVar.e(i).b;
            if (zdeVar != null) {
                zdeVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.d;
        if (kxVar != null) {
            kxVar.h(this);
        }
        gee geeVar = this.e;
        int childCount = geeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zde zdeVar = geeVar.e(i).b;
            if (zdeVar != null) {
                zdeVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        kx kxVar = this.d;
        kp5 kp5Var = this.a;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            l.s(kp5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, kp5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131754850, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f;
        int i6 = this.h;
        cx cxVar = this.c;
        cxVar.layout(i5, i6, cxVar.getMeasuredWidth() + i5, cxVar.getMeasuredHeight() + this.h);
        if (this.r) {
            my myVar = this.b;
            if (myVar == null || !myVar.K) {
                cxVar.setScrollX(0);
            } else {
                cxVar.setScrollX(nm.M(36.0f) + (this.e.getMeasuredWidth() - cxVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        dx dxVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            kp5 kp5Var = this.a;
            if (i5 > 0) {
                int M2 = nm.M(i5 * 14);
                this.f = M2;
                M = vs8.D(kp5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                kp5Var.getClass();
                this.n = nm.M(18.0f);
                M = nm.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            dxVar = this;
            kx n = l.n(this.a, dxVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            dxVar.d = n;
            if (n != null) {
                i4 = nm.M(8.0f) + n.d.getHeight();
                dxVar.h = i4;
                kx kxVar = dxVar.d;
                kxVar.s = dxVar.n;
                kxVar.w = 0;
            } else {
                dxVar.h = nm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - dxVar.f, TLObject.FLAG_30);
            cx cxVar = dxVar.c;
            cxVar.measure(makeMeasureSpec, 0);
            i3 = g59.v(8.0f, cxVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = dxVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += nm.M(8.0f);
            }
        } else {
            dxVar = this;
            i3 = 1;
        }
        dxVar.setMeasuredDimension(size, i3);
        dxVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx dxVar;
        MotionEvent motionEvent2;
        gee geeVar = this.e;
        int childCount = geeVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            aee e = geeVar.e(i);
            zde zdeVar = e.b;
            if (zdeVar instanceof kx) {
                kx kxVar = (kx) zdeVar;
                cx cxVar = this.c;
                dx dxVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                dxVar = dxVar2;
                if (l.i(this.a, this.b, motionEvent3, dxVar2, kxVar, e.b() + (cxVar.getPaddingLeft() - cxVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                dxVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = dxVar;
        }
        dx dxVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return l.i(dxVar3.a, dxVar3.b, motionEvent4, dxVar3, dxVar3.d, dxVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = aje.X5;
        ((l) this.a).getClass();
        nm.y3(this.c, aje.v0(null, i2, false));
        gee geeVar = this.e;
        geeVar.U.clear();
        geeVar.O.clear();
        geeVar.i();
        geeVar.setDrawLines(this.s.bordered);
        geeVar.setStriped(this.s.striped);
        my myVar = this.b;
        geeVar.setRtl(myVar != null && myVar.K);
        if (this.s.rows.isEmpty()) {
            i = 0;
        } else {
            rhc rhcVar = this.s.rows.get(0);
            int size = rhcVar.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = rhcVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            rhc rhcVar2 = this.s.rows.get(i5);
            int size3 = rhcVar2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                qhc qhcVar = rhcVar2.cells.get(i7);
                int i8 = qhcVar.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = qhcVar.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (qhcVar.text != null) {
                    geeVar.c(qhcVar, i6, i5, i8);
                } else {
                    geeVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        geeVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
