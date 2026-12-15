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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rw extends FrameLayout implements htb, iwb {
    public final jp5 a;
    public final ay b;
    public final qw c;
    public yw d;
    public final itb e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final pw w;

    public rw(Activity activity, jp5 jp5Var, ay ayVar) {
        super(activity);
        this.w = new pw(this, (byte) 0);
        this.a = jp5Var;
        this.b = ayVar;
        qw qwVar = new qw(this, activity, jp5Var);
        this.c = qwVar;
        qwVar.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        qwVar.setClipToPadding(false);
        addView(qwVar, l3f.c(-2.0f, -1));
        itb itbVar = new itb(activity, this, ((o) jp5Var).Q0);
        this.e = itbVar;
        itbVar.setOrientation(0);
        itbVar.setRowOrderPreserved(true);
        qwVar.addView(itbVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        itb itbVar = this.e;
        int childCount = itbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            btb e = itbVar.e(i2);
            atb atbVar = e.b;
            if (atbVar != null) {
                atbVar.l((bm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // htb
    public final atb c(TL_iv.pageTableCell pagetablecell, int i) {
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

    @Override // htb
    public Paint getHeaderPaint() {
        return o.w1;
    }

    @Override // htb
    public Paint getLinePaint() {
        return o.u1;
    }

    @Override // htb
    public Paint getStripPaint() {
        return o.x1;
    }

    @Override // android.view.View, qwb
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // iwb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.d;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        itb itbVar = this.e;
        int childCount = itbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            atb atbVar = itbVar.e(i).b;
            if (atbVar != null) {
                arrayList.add(atbVar);
            }
        }
    }

    @Override // htb
    public final void k(atb atbVar, int i) {
        if (!(atbVar instanceof yw)) {
            return;
        }
        jp5 jp5Var = this.a;
        if (jp5Var.F.isEmpty() || jp5Var.G == null) {
            return;
        }
        yw ywVar = (yw) atbVar;
        String lowerCase = ywVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(jp5Var.G, i2);
            if (indexOf < 0) {
                return;
            }
            int length = jp5Var.G.length() + indexOf;
            if (indexOf == 0 || bm.L1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.E;
                String str = jp5Var.G + this.s + ywVar.r + indexOf;
                StaticLayout staticLayout = ywVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.d;
        if (ywVar != null) {
            ywVar.k(this);
        }
        itb itbVar = this.e;
        int childCount = itbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            atb atbVar = itbVar.e(i).b;
            if (atbVar != null) {
                atbVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.d;
        if (ywVar != null) {
            ywVar.h(this);
        }
        itb itbVar = this.e;
        int childCount = itbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            atb atbVar = itbVar.e(i).b;
            if (atbVar != null) {
                atbVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        yw ywVar = this.d;
        jp5 jp5Var = this.a;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(jp5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, jp5Var, this.s, getMeasuredHeight());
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
        qw qwVar = this.c;
        qwVar.layout(i5, i6, qwVar.getMeasuredWidth() + i5, qwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            ay ayVar = this.b;
            if (ayVar == null || !ayVar.H) {
                qwVar.setScrollX(0);
            } else {
                qwVar.setScrollX(bm.M(36.0f) + (this.e.getMeasuredWidth() - qwVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        rw rwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            jp5 jp5Var = this.a;
            if (i5 > 0) {
                int M2 = bm.M(i5 * 14);
                this.f = M2;
                M = ft8.D(jp5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                jp5Var.getClass();
                this.n = bm.M(18.0f);
                M = bm.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            rwVar = this;
            yw n = o.n(this.a, rwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            rwVar.d = n;
            if (n != null) {
                i4 = bm.M(8.0f) + n.d.getHeight();
                rwVar.h = i4;
                yw ywVar = rwVar.d;
                ywVar.s = rwVar.n;
                ywVar.w = 0;
            } else {
                rwVar.h = bm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - rwVar.f, TLObject.FLAG_30);
            qw qwVar = rwVar.c;
            qwVar.measure(makeMeasureSpec, 0);
            i3 = ss9.v(8.0f, qwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = rwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += bm.M(8.0f);
            }
        } else {
            rwVar = this;
            i3 = 1;
        }
        rwVar.setMeasuredDimension(size, i3);
        rwVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rw rwVar;
        MotionEvent motionEvent2;
        itb itbVar = this.e;
        int childCount = itbVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            btb e = itbVar.e(i);
            atb atbVar = e.b;
            if (atbVar instanceof yw) {
                yw ywVar = (yw) atbVar;
                qw qwVar = this.c;
                rw rwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                rwVar = rwVar2;
                if (o.i(this.a, this.b, motionEvent3, rwVar2, ywVar, e.b() + (qwVar.getPaddingLeft() - qwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                rwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = rwVar;
        }
        rw rwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return o.i(rwVar3.a, rwVar3.b, motionEvent4, rwVar3, rwVar3.d, rwVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = gyb.X5;
        ((o) this.a).getClass();
        bm.w3(this.c, gyb.v0(null, i2, false));
        itb itbVar = this.e;
        itbVar.R.clear();
        itbVar.L.clear();
        itbVar.i();
        itbVar.setDrawLines(this.s.bordered);
        itbVar.setStriped(this.s.striped);
        ay ayVar = this.b;
        itbVar.setRtl(ayVar != null && ayVar.H);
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
                    itbVar.c(pagetablecell, i6, i5, i8);
                } else {
                    itbVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        itbVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
