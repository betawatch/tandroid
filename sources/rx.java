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
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rx extends FrameLayout implements fld, god {
    public final xu5 a;
    public final bz b;
    public final qx c;
    public yx d;
    public final gld e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final px w;

    public rx(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.w = new px(this, (byte) 0);
        this.a = xu5Var;
        this.b = bzVar;
        qx qxVar = new qx(this, activity, xu5Var);
        this.c = qxVar;
        qxVar.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        qxVar.setClipToPadding(false);
        addView(qxVar, hyg.c(-2.0f, -1));
        gld gldVar = new gld(activity, this, ((o) xu5Var).T0);
        this.e = gldVar;
        gldVar.setOrientation(0);
        gldVar.setRowOrderPreserved(true);
        qxVar.addView(gldVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        gld gldVar = this.e;
        int childCount = gldVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            zkd e = gldVar.e(i2);
            ykd ykdVar = e.b;
            if (ykdVar != null) {
                ykdVar.l((an.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // fld
    public final ykd c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        return o.n(this.a, this, null, pagetablecell.text, i, -1, this.s, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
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

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.d;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        gld gldVar = this.e;
        int childCount = gldVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ykd ykdVar = gldVar.e(i).b;
            if (ykdVar != null) {
                arrayList.add(ykdVar);
            }
        }
    }

    public Paint getHalfLinePaint() {
        return o.y1;
    }

    @Override // fld
    public Paint getHeaderPaint() {
        return o.z1;
    }

    @Override // fld
    public Paint getLinePaint() {
        return o.x1;
    }

    @Override // fld
    public Paint getStripPaint() {
        return o.A1;
    }

    @Override // android.view.View, ood
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // fld
    public final void j(ykd ykdVar, int i) {
        if (!(ykdVar instanceof yx)) {
            return;
        }
        xu5 xu5Var = this.a;
        if (xu5Var.I.isEmpty() || xu5Var.J == null) {
            return;
        }
        yx yxVar = (yx) ykdVar;
        String lowerCase = yxVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(xu5Var.J, i2);
            if (indexOf < 0) {
                return;
            }
            int length = xu5Var.J.length() + indexOf;
            if (indexOf == 0 || an.M1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.H;
                String str = xu5Var.J + this.s + yxVar.r + indexOf;
                StaticLayout staticLayout = yxVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.d;
        if (yxVar != null) {
            yxVar.k(this);
        }
        gld gldVar = this.e;
        int childCount = gldVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ykd ykdVar = gldVar.e(i).b;
            if (ykdVar != null) {
                ykdVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.d;
        if (yxVar != null) {
            yxVar.h(this);
        }
        gld gldVar = this.e;
        int childCount = gldVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ykd ykdVar = gldVar.e(i).b;
            if (ykdVar != null) {
                ykdVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        yx yxVar = this.d;
        xu5 xu5Var = this.a;
        if (yxVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(xu5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, xu5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(oo6.M0(2131754850, null));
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
        qx qxVar = this.c;
        qxVar.layout(i5, i6, qxVar.getMeasuredWidth() + i5, qxVar.getMeasuredHeight() + this.h);
        if (this.r) {
            bz bzVar = this.b;
            if (bzVar == null || !bzVar.K) {
                qxVar.setScrollX(0);
            } else {
                qxVar.setScrollX(an.M(36.0f) + (this.e.getMeasuredWidth() - qxVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        rx rxVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            xu5 xu5Var = this.a;
            if (i5 > 0) {
                int M2 = an.M(i5 * 14);
                this.f = M2;
                M = g09.D(xu5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                xu5Var.getClass();
                this.n = an.M(18.0f);
                M = an.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            rxVar = this;
            yx n = o.n(this.a, rxVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            rxVar.d = n;
            if (n != null) {
                i4 = an.M(8.0f) + n.d.getHeight();
                rxVar.h = i4;
                yx yxVar = rxVar.d;
                yxVar.s = rxVar.n;
                yxVar.w = 0;
            } else {
                rxVar.h = an.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - rxVar.f, TLObject.FLAG_30);
            qx qxVar = rxVar.c;
            qxVar.measure(makeMeasureSpec, 0);
            i3 = dd9.v(8.0f, qxVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = rxVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += an.M(8.0f);
            }
        } else {
            rxVar = this;
            i3 = 1;
        }
        rxVar.setMeasuredDimension(size, i3);
        rxVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rx rxVar;
        MotionEvent motionEvent2;
        gld gldVar = this.e;
        int childCount = gldVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            zkd e = gldVar.e(i);
            ykd ykdVar = e.b;
            if (ykdVar instanceof yx) {
                yx yxVar = (yx) ykdVar;
                qx qxVar = this.c;
                rx rxVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                rxVar = rxVar2;
                if (o.i(this.a, this.b, motionEvent3, rxVar2, yxVar, e.b() + (qxVar.getPaddingLeft() - qxVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                rxVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = rxVar;
        }
        rx rxVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return o.i(rxVar3.a, rxVar3.b, motionEvent4, rxVar3, rxVar3.d, rxVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = fqd.X5;
        ((o) this.a).getClass();
        an.y3(this.c, fqd.v0(null, i2, false));
        gld gldVar = this.e;
        gldVar.U.clear();
        gldVar.O.clear();
        gldVar.i();
        gldVar.setDrawLines(this.s.bordered);
        gldVar.setStriped(this.s.striped);
        bz bzVar = this.b;
        gldVar.setRtl(bzVar != null && bzVar.K);
        if (this.s.rows.isEmpty()) {
            i = 0;
        } else {
            d5c d5cVar = this.s.rows.get(0);
            int size = d5cVar.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = d5cVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            d5c d5cVar2 = this.s.rows.get(i5);
            int size3 = d5cVar2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                TL_iv.pageTableCell pagetablecell = d5cVar2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = pagetablecell.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (pagetablecell.text != null) {
                    gldVar.c(pagetablecell, i6, i5, i8);
                } else {
                    gldVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        gldVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
