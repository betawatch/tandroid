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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gw extends FrameLayout implements uob, xrb {
    public final rm5 a;
    public final px b;
    public final fw c;
    public nw d;
    public final vob e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final ew w;

    public gw(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.w = new ew(this, (byte) 0);
        this.a = rm5Var;
        this.b = pxVar;
        fw fwVar = new fw(this, activity, rm5Var);
        this.c = fwVar;
        fwVar.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        fwVar.setClipToPadding(false);
        addView(fwVar, sye.c(-2.0f, -1));
        vob vobVar = new vob(activity, this, ((o) rm5Var).Q0);
        this.e = vobVar;
        vobVar.setOrientation(0);
        vobVar.setRowOrderPreserved(true);
        fwVar.addView(vobVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        vob vobVar = this.e;
        int childCount = vobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            oob e = vobVar.e(i2);
            nob nobVar = e.b;
            if (nobVar != null) {
                nobVar.l((ol.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // uob
    public final nob c(TL_iv.pageTableCell pagetablecell, int i) {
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

    public Paint getHalfLinePaint() {
        return o.v1;
    }

    @Override // uob
    public Paint getHeaderPaint() {
        return o.w1;
    }

    @Override // uob
    public Paint getLinePaint() {
        return o.u1;
    }

    @Override // uob
    public Paint getStripPaint() {
        return o.x1;
    }

    @Override // android.view.View, fsb
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // uob
    public final void j(nob nobVar, int i) {
        if (!(nobVar instanceof nw)) {
            return;
        }
        rm5 rm5Var = this.a;
        if (rm5Var.F.isEmpty() || rm5Var.G == null) {
            return;
        }
        nw nwVar = (nw) nobVar;
        String lowerCase = nwVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(rm5Var.G, i2);
            if (indexOf < 0) {
                return;
            }
            int length = rm5Var.G.length() + indexOf;
            if (indexOf == 0 || ol.J1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.E;
                String str = rm5Var.G + this.s + nwVar.r + indexOf;
                StaticLayout staticLayout = nwVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.d;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        vob vobVar = this.e;
        int childCount = vobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            nob nobVar = vobVar.e(i).b;
            if (nobVar != null) {
                arrayList.add(nobVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.d;
        if (nwVar != null) {
            nwVar.k(this);
        }
        vob vobVar = this.e;
        int childCount = vobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            nob nobVar = vobVar.e(i).b;
            if (nobVar != null) {
                nobVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.d;
        if (nwVar != null) {
            nwVar.h(this);
        }
        vob vobVar = this.e;
        int childCount = vobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            nob nobVar = vobVar.e(i).b;
            if (nobVar != null) {
                nobVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        nw nwVar = this.d;
        rm5 rm5Var = this.a;
        if (nwVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(rm5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, rm5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(of6.M0(2131754850, null));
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
        fw fwVar = this.c;
        fwVar.layout(i5, i6, fwVar.getMeasuredWidth() + i5, fwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            px pxVar = this.b;
            if (pxVar == null || !pxVar.H) {
                fwVar.setScrollX(0);
            } else {
                fwVar.setScrollX(ol.M(36.0f) + (this.e.getMeasuredWidth() - fwVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gw gwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            rm5 rm5Var = this.a;
            if (i5 > 0) {
                int M2 = ol.M(i5 * 14);
                this.f = M2;
                M = np8.C(rm5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                rm5Var.getClass();
                this.n = ol.M(18.0f);
                M = ol.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            gwVar = this;
            nw n = o.n(this.a, gwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            gwVar.d = n;
            if (n != null) {
                i4 = ol.M(8.0f) + n.d.getHeight();
                gwVar.h = i4;
                nw nwVar = gwVar.d;
                nwVar.s = gwVar.n;
                nwVar.w = 0;
            } else {
                gwVar.h = ol.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - gwVar.f, TLObject.FLAG_30);
            fw fwVar = gwVar.c;
            fwVar.measure(makeMeasureSpec, 0);
            i3 = cn9.w(8.0f, fwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = gwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += ol.M(8.0f);
            }
        } else {
            gwVar = this;
            i3 = 1;
        }
        gwVar.setMeasuredDimension(size, i3);
        gwVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gw gwVar;
        MotionEvent motionEvent2;
        vob vobVar = this.e;
        int childCount = vobVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            oob e = vobVar.e(i);
            nob nobVar = e.b;
            if (nobVar instanceof nw) {
                nw nwVar = (nw) nobVar;
                fw fwVar = this.c;
                gw gwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                gwVar = gwVar2;
                if (o.i(this.a, this.b, motionEvent3, gwVar2, nwVar, e.b() + (fwVar.getPaddingLeft() - fwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                gwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = gwVar;
        }
        gw gwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return o.i(gwVar3.a, gwVar3.b, motionEvent4, gwVar3, gwVar3.d, gwVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = wtb.d6;
        ((o) this.a).getClass();
        ol.u3(this.c, wtb.w0(null, i2, false));
        vob vobVar = this.e;
        vobVar.R.clear();
        vobVar.L.clear();
        vobVar.i();
        vobVar.setDrawLines(this.s.bordered);
        vobVar.setStriped(this.s.striped);
        px pxVar = this.b;
        vobVar.setRtl(pxVar != null && pxVar.H);
        if (this.s.rows.isEmpty()) {
            i = 0;
        } else {
            TL_iv.pageTableRow pagetablerow = this.s.rows.get(0);
            int size = pagetablerow.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = pagetablerow.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TL_iv.pageTableRow pagetablerow2 = this.s.rows.get(i5);
            int size3 = pagetablerow2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                TL_iv.pageTableCell pagetablecell = pagetablerow2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = pagetablecell.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (pagetablecell.text != null) {
                    vobVar.c(pagetablecell, i6, i5, i8);
                } else {
                    vobVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        vobVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
