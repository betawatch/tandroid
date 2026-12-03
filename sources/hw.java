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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hw extends FrameLayout implements vob, yrb {
    public final tm5 a;
    public final qx b;
    public final gw c;
    public ow d;
    public final wob e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final fw w;

    public hw(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.w = new fw(this, (byte) 0);
        this.a = tm5Var;
        this.b = qxVar;
        gw gwVar = new gw(this, activity, tm5Var);
        this.c = gwVar;
        gwVar.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        gwVar.setClipToPadding(false);
        addView(gwVar, sye.c(-2.0f, -1));
        wob wobVar = new wob(activity, this, ((o) tm5Var).Q0);
        this.e = wobVar;
        wobVar.setOrientation(0);
        wobVar.setRowOrderPreserved(true);
        gwVar.addView(wobVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        wob wobVar = this.e;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            pob e = wobVar.e(i2);
            oob oobVar = e.b;
            if (oobVar != null) {
                oobVar.l((pl.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // vob
    public final oob c(TL_iv.pageTableCell pagetablecell, int i) {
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

    @Override // vob
    public Paint getHeaderPaint() {
        return o.w1;
    }

    @Override // vob
    public Paint getLinePaint() {
        return o.u1;
    }

    @Override // vob
    public Paint getStripPaint() {
        return o.x1;
    }

    @Override // android.view.View, gsb
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // vob
    public final void j(oob oobVar, int i) {
        if (!(oobVar instanceof ow)) {
            return;
        }
        tm5 tm5Var = this.a;
        if (tm5Var.F.isEmpty() || tm5Var.G == null) {
            return;
        }
        ow owVar = (ow) oobVar;
        String lowerCase = owVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(tm5Var.G, i2);
            if (indexOf < 0) {
                return;
            }
            int length = tm5Var.G.length() + indexOf;
            if (indexOf == 0 || pl.K1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.E;
                String str = tm5Var.G + this.s + owVar.r + indexOf;
                StaticLayout staticLayout = owVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        ow owVar = this.d;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        wob wobVar = this.e;
        int childCount = wobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            oob oobVar = wobVar.e(i).b;
            if (oobVar != null) {
                arrayList.add(oobVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.d;
        if (owVar != null) {
            owVar.k(this);
        }
        wob wobVar = this.e;
        int childCount = wobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            oob oobVar = wobVar.e(i).b;
            if (oobVar != null) {
                oobVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.d;
        if (owVar != null) {
            owVar.h(this);
        }
        wob wobVar = this.e;
        int childCount = wobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            oob oobVar = wobVar.e(i).b;
            if (oobVar != null) {
                oobVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        ow owVar = this.d;
        tm5 tm5Var = this.a;
        if (owVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(tm5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, tm5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qf6.M0(2131754850, null));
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
        gw gwVar = this.c;
        gwVar.layout(i5, i6, gwVar.getMeasuredWidth() + i5, gwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            qx qxVar = this.b;
            if (qxVar == null || !qxVar.H) {
                gwVar.setScrollX(0);
            } else {
                gwVar.setScrollX(pl.M(36.0f) + (this.e.getMeasuredWidth() - gwVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hw hwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            tm5 tm5Var = this.a;
            if (i5 > 0) {
                int M2 = pl.M(i5 * 14);
                this.f = M2;
                M = op8.C(tm5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                tm5Var.getClass();
                this.n = pl.M(18.0f);
                M = pl.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            hwVar = this;
            ow n = o.n(this.a, hwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            hwVar.d = n;
            if (n != null) {
                i4 = pl.M(8.0f) + n.d.getHeight();
                hwVar.h = i4;
                ow owVar = hwVar.d;
                owVar.s = hwVar.n;
                owVar.w = 0;
            } else {
                hwVar.h = pl.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - hwVar.f, TLObject.FLAG_30);
            gw gwVar = hwVar.c;
            gwVar.measure(makeMeasureSpec, 0);
            i3 = ep9.v(8.0f, gwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = hwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += pl.M(8.0f);
            }
        } else {
            hwVar = this;
            i3 = 1;
        }
        hwVar.setMeasuredDimension(size, i3);
        hwVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hw hwVar;
        MotionEvent motionEvent2;
        wob wobVar = this.e;
        int childCount = wobVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            pob e = wobVar.e(i);
            oob oobVar = e.b;
            if (oobVar instanceof ow) {
                ow owVar = (ow) oobVar;
                gw gwVar = this.c;
                hw hwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                hwVar = hwVar2;
                if (o.i(this.a, this.b, motionEvent3, hwVar2, owVar, e.b() + (gwVar.getPaddingLeft() - gwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                hwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = hwVar;
        }
        hw hwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return o.i(hwVar3.a, hwVar3.b, motionEvent4, hwVar3, hwVar3.d, hwVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = wtb.d6;
        ((o) this.a).getClass();
        pl.v3(this.c, wtb.w0(null, i2, false));
        wob wobVar = this.e;
        wobVar.R.clear();
        wobVar.L.clear();
        wobVar.i();
        wobVar.setDrawLines(this.s.bordered);
        wobVar.setStriped(this.s.striped);
        qx qxVar = this.b;
        wobVar.setRtl(qxVar != null && qxVar.H);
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
                    wobVar.c(pagetablecell, i6, i5, i8);
                } else {
                    wobVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        wobVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
