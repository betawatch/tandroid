// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gr9 extends jk9 implements otb, xrb {
    public boolean E;
    public fn9 F;
    public wob G;
    public boolean H;
    public final LinkedHashSet I;
    public dr9 J;
    public final d92 K;
    public final rtb n;
    public final ml9 r;
    public final bo9 s;
    public final ir9 w;
    public final fr9 x;
    public final ArrayList y;

    public gr9(Context context, rtb rtbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new d92(this, (byte) 4);
        this.n = rtbVar;
        setClipChildren(false);
        setClipToPadding(false);
        ml9 ml9Var = new ml9(context, rtbVar);
        this.r = ml9Var;
        ml9Var.setAllowNewlines(false);
        ml9Var.setInputType(147457);
        ml9Var.setGravity(49);
        ml9Var.setTextSize(1, Math.max(8, lka.R0 - 2));
        ml9Var.setIncludeFontPadding(false);
        ml9Var.setMinHeight(0);
        ml9Var.setBackground(null);
        ml9Var.setPadding(ol.M(2.0f), ol.M(4.0f), ol.M(2.0f), 0);
        ml9Var.setHint(of6.M0(2131753974, null));
        ml9Var.setCenterEmptyHint(true);
        ml9Var.setListener(new fw8((Object) this, (byte) 9));
        ml9Var.setDelegate(new ik9(this, (byte) 8));
        addView(ml9Var);
        bo9 bo9Var = new bo9(this, context, (byte) 1);
        this.s = bo9Var;
        bo9Var.setClipChildren(false);
        bo9Var.setClipToPadding(false);
        bo9Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        addView(bo9Var, sye.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        ir9 ir9Var = new ir9(context, rtbVar);
        this.w = ir9Var;
        fr9 fr9Var = new fr9(this, context);
        this.x = fr9Var;
        fr9Var.addView(ir9Var);
        bo9Var.addView(fr9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            ir9 ir9Var = this.w;
            if (i >= ir9Var.getChildCount()) {
                return;
            }
            View childAt = ir9Var.getChildAt(i);
            if (childAt instanceof jr9) {
                jr9 jr9Var = (jr9) childAt;
                ml9 ml9Var = jr9Var.a;
                ml9Var.setListener(new ar9(this, jr9Var));
                ml9Var.setDelegate(new ld8((Object) this, (Object) jr9Var, (byte) 25));
            }
            i++;
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            fn9 fn9Var = this.F;
            yrb textSelectionHelper = fn9Var != null ? fn9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    isb isbVar = (isb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(isbVar.getX(), isbVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // jk9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        wob wobVar = this.G;
        if (wobVar == null || i <= 0 || i - 1 >= wobVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public ir9 getGrid() {
        return this.w;
    }

    public wob getModel() {
        return this.G;
    }

    public jl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public ml9 getTitleEditText() {
        return this.r;
    }

    public final void i(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.G.a((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, wob.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            wob wobVar = this.G;
            if (wobVar.b == 0 || (i2 = wobVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = wobVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(wob.f());
                    pageblocktable.rows.add(pagetablerow);
                } else {
                    ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_iv.pageTableRow pagetablerow2 = arrayList2.get(i5);
                        i5++;
                        TL_iv.pageTableRow pagetablerow3 = pagetablerow2;
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow3.cells = arrayList3;
                        }
                        arrayList3.add(wob.f());
                    }
                }
                wobVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[wobVar.b];
                ArrayList arrayList4 = wobVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = wobVar.b(pagetablecell2);
                    int a = wobVar.a(pagetablecell2);
                    int o = wob.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < wobVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = wobVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(wob.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                wobVar.j(identityHashMap, i3);
                wobVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, fsb
    public final void invalidate() {
        super.invalidate();
        ir9 ir9Var = this.w;
        if (ir9Var != null) {
            ir9Var.invalidate();
        }
    }

    public final void j(boolean z) {
        int i;
        int i2;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.G.b((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, wob.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            wob wobVar = this.G;
            int i3 = wobVar.b;
            if (i3 == 0 || wobVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(wobVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(wob.f());
                }
                wobVar.a.rows.add(pagetablerow);
                wobVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[wobVar.c];
                ArrayList arrayList = wobVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = wobVar.b(pagetablecell2);
                    int a = wobVar.a(pagetablecell2);
                    int o = wob.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < wobVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < wobVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(wob.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                wobVar.j(identityHashMap, wobVar.b + i10);
                wobVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        ml9 ml9Var;
        Layout layout;
        if (this.G != null) {
            ml9 ml9Var2 = this.r;
            Layout layout2 = ml9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new br9(this, layout2, ml9Var2.getPaddingLeft() + ml9Var2.getLeft(), ml9Var2.getPaddingTop() + ml9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                ir9 ir9Var = this.w;
                jr9 m = ir9Var.m(pagetablecell);
                if (m != null && (layout = (ml9Var = m.a).getLayout()) != null) {
                    bo9 bo9Var = this.s;
                    int left = bo9Var.getLeft();
                    fr9 fr9Var = this.x;
                    arrayList.add(new cr9(layout, ml9Var.getPaddingLeft() + ml9Var.getLeft() + m.getLeft() + ((ir9Var.getLeft() + (fr9Var.getLeft() + left)) - bo9Var.getScrollX()), ml9Var.getPaddingTop() + ml9Var.getTop() + m.getTop() + ir9Var.getTop() + fr9Var.getTop() + bo9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        wob wobVar = this.G;
        if (wobVar != null && (indexOf = wobVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final ml9 n(int i) {
        jr9 m;
        if (i == 0) {
            return this.r;
        }
        TL_iv.pageTableCell g = g(i);
        if (g == null || (m = this.w.m(g)) == null) {
            return null;
        }
        return m.a;
    }

    public final TL_iv.pageTableCell o(int i, int i2) {
        if (this.G == null) {
            return null;
        }
        bo9 bo9Var = this.s;
        int left = i - bo9Var.getLeft();
        fr9 fr9Var = this.x;
        int left2 = left - fr9Var.getLeft();
        ir9 ir9Var = this.w;
        int scrollX = bo9Var.getScrollX() + (left2 - ir9Var.getLeft());
        int top = ((i2 - bo9Var.getTop()) - fr9Var.getTop()) - ir9Var.getTop();
        for (int i3 = 0; i3 < ir9Var.getChildCount(); i3++) {
            View childAt = ir9Var.getChildAt(i3);
            if (childAt instanceof jr9) {
                jr9 jr9Var = (jr9) childAt;
                if (scrollX >= jr9Var.getLeft() && scrollX < jr9Var.getRight() && top >= jr9Var.getTop() && top < jr9Var.getBottom()) {
                    return jr9Var.b;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.K);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.K);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = this.c;
        int d = k4f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        ml9 ml9Var = this.r;
        int measuredHeight = ml9Var.getMeasuredHeight();
        jl0 jl0Var = this.a;
        int i8 = 0;
        if (jl0Var != null && (i5 = jl0Var.l) > 0) {
            i8 = ol.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        ml9Var.layout(ol.M(16.0f) + d, i8, z00.d(16.0f, i9, ol.M(16.0f) + d), i10);
        int M = ol.M(9.0f) + i10;
        bo9 bo9Var = this.s;
        bo9Var.layout(d, M, i9, bo9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - k4f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (ol.M(16.0f) << 1)), TLObject.FLAG_30);
        ml9 ml9Var = this.r;
        ml9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = ml9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        bo9 bo9Var = this.s;
        bo9Var.measure(makeMeasureSpec2, 0);
        jl0 jl0Var = this.a;
        int M = (jl0Var == null || (i4 = jl0Var.l) <= 0) ? 0 : ol.M(((i4 - 1) << 4) + 10);
        jl0 jl0Var2 = this.a;
        if (jl0Var2 != null && (i3 = jl0Var2.m) > 0) {
            i5 = ol.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, bo9Var.getMeasuredHeight() + ol.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        bo9 bo9Var = this.s;
        int left = i - bo9Var.getLeft();
        fr9 fr9Var = this.x;
        int left2 = left - fr9Var.getLeft();
        ir9 ir9Var = this.w;
        int scrollX = bo9Var.getScrollX() + (left2 - ir9Var.getLeft());
        int top = ((i2 - bo9Var.getTop()) - fr9Var.getTop()) - ir9Var.getTop();
        wob wobVar = ir9Var.a;
        if (wobVar == null || top < (i3 = ir9Var.f[wobVar.b])) {
            return -1;
        }
        if (top >= ol.M(4.0f) + ol.M(16.0f) + i3) {
            return -1;
        }
        if (ir9Var.u()) {
            int j = ir9Var.j();
            int q = ir9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = ir9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = ir9Var.a();
        if (a2 == null || (a = ir9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = ir9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, ir9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final jr9 q(ml9 ml9Var) {
        for (ViewParent parent = ml9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof jr9) {
                return (jr9) parent;
            }
            if (parent == this) {
                return null;
            }
        }
        return null;
    }

    public final int r(int i, int i2) {
        int b;
        if (this.G == null) {
            return -1;
        }
        bo9 bo9Var = this.s;
        int left = i - bo9Var.getLeft();
        fr9 fr9Var = this.x;
        int left2 = left - fr9Var.getLeft();
        ir9 ir9Var = this.w;
        int scrollX = bo9Var.getScrollX() + (left2 - ir9Var.getLeft());
        int top = ((i2 - bo9Var.getTop()) - fr9Var.getTop()) - ir9Var.getTop();
        if (ir9Var.a == null || scrollX < (ir9Var.e[0] - ol.M(16.0f)) - ol.M(4.0f) || scrollX >= ir9Var.e[0]) {
            return -1;
        }
        if (ir9Var.v()) {
            int k = ir9Var.k();
            int r = ir9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = ir9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = ir9Var.a();
        if (a == null || (b = ir9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = ir9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, ir9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        wob wobVar = this.G;
        if (wobVar == null || (i3 = wobVar.b) == 0 || wobVar.c == 0) {
            return;
        }
        byte b = 1;
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new zo9(this, pagetablecell, b));
        }
    }

    public void setCellSelectionListener(dr9 dr9Var) {
        this.J = dr9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            ir9 ir9Var = this.w;
            if (i >= ir9Var.getChildCount()) {
                return;
            }
            View childAt = ir9Var.getChildAt(i);
            if (childAt instanceof jr9) {
                ((jr9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        wob wobVar = this.G;
        if (wobVar == null || wobVar.g.isEmpty()) {
            return false;
        }
        jr9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        ml9 ml9Var = m.a;
        ml9Var.P();
        ml9Var.setSelection(0);
        return true;
    }

    public final boolean u(jr9 jr9Var, boolean z) {
        int indexOf;
        wob wobVar = this.G;
        if (wobVar == null || (indexOf = wobVar.g.indexOf(jr9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        jr9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        ml9 ml9Var = m.a;
        ml9Var.P();
        ml9Var.setSelection(ml9Var.length());
        return true;
    }

    @Override // otb
    public final void updateColors() {
        ir9 ir9Var;
        ml9 ml9Var = this.r;
        ml9Var.updateColors();
        int i = wtb.G6;
        rtb rtbVar = this.n;
        int v0 = wtb.v0(i, rtbVar);
        ml9Var.setTextColor(v0);
        ml9Var.setHintTextColor(wtb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            ir9Var = this.w;
            if (i2 >= ir9Var.getChildCount()) {
                break;
            }
            View childAt = ir9Var.getChildAt(i2);
            if (childAt instanceof jr9) {
                ((jr9) childAt).a.updateColors();
            }
            i2++;
        }
        ir9Var.b();
        try {
            if (getBackground() instanceof dm9) {
                ((dm9) getBackground()).a(wtb.v0(wtb.d6, rtbVar));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void v() {
        z();
        dr9 dr9Var = this.J;
        if (dr9Var != null) {
            xn9 xn9Var = ((wm9) dr9Var).a;
            if (this == xn9Var.q4) {
                if (this.I.isEmpty()) {
                    xn9Var.P2();
                } else {
                    if (xn9Var.J3) {
                        return;
                    }
                    xn9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        jl0 jl0Var = this.a;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = vr9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        ir9 ir9Var = this.w;
        ir9Var.s();
        ir9Var.requestLayout();
        ir9Var.invalidate();
        A();
        fn9 fn9Var = this.F;
        if (fn9Var == null || this.a == null) {
            return;
        }
        fn9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        wob wobVar = this.G;
        if (wobVar == null || pagetablecell == null) {
            return;
        }
        int b = wobVar.b(pagetablecell);
        int a = this.G.a(pagetablecell);
        int b2 = this.G.b(pagetablecell2);
        int a2 = this.G.a(pagetablecell2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.G.b - 1;
        int i3 = pagetablecell.rowspan;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = (b + i3) - 1;
        int i5 = pagetablecell2.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
        int i6 = this.G.c - 1;
        int i7 = pagetablecell.colspan;
        if (i7 == 0) {
            i7 = 1;
        }
        int i8 = (a + i7) - 1;
        int i9 = pagetablecell2.colspan;
        if (i9 == 0) {
            i9 = 1;
        }
        int min4 = Math.min(i6, Math.max(i8, (a2 + i9) - 1));
        while (true) {
            boolean z = false;
            i = min;
            while (min <= min3) {
                int i10 = min2;
                while (min2 <= min4) {
                    wob wobVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = wobVar2.d[min][min2];
                    int i11 = wobVar2.e[min][min2];
                    int i12 = wobVar2.f[min][min2];
                    int min5 = Math.min(wobVar2.b - 1, (wob.o(pagetablecell3) + i11) - 1);
                    int i13 = this.G.c - 1;
                    int i14 = pagetablecell3.colspan;
                    if (i14 == 0) {
                        i14 = 1;
                    }
                    int min6 = Math.min(i13, (i14 + i12) - 1);
                    if (i11 < i) {
                        z = true;
                        i = i11;
                    }
                    if (i12 < i10) {
                        z = true;
                        i10 = i12;
                    }
                    if (min5 > min3) {
                        min3 = min5;
                        z = true;
                    }
                    if (min6 > min4) {
                        min4 = min6;
                        z = true;
                    }
                    min2++;
                }
                min++;
                min2 = i10;
            }
            if (!z) {
                break;
            } else {
                min = i;
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (i <= min3) {
            for (int i15 = min2; i15 <= min4; i15++) {
                linkedHashSet.add(this.G.d[i][i15]);
            }
            i++;
        }
        LinkedHashSet linkedHashSet2 = this.I;
        if (linkedHashSet2.equals(linkedHashSet)) {
            return;
        }
        linkedHashSet2.clear();
        linkedHashSet2.addAll(linkedHashSet);
        this.w.invalidate();
        v();
    }

    public final void z() {
        setTranslationZ((!this.I.isEmpty() || this.w.hasFocus()) ? ol.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
