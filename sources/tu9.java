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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tu9 extends vn9 implements xxb, gwb {
    public boolean E;
    public sq9 F;
    public gtb G;
    public boolean H;
    public final LinkedHashSet I;
    public qu9 J;
    public final k92 K;
    public final ayb n;
    public final zo9 r;
    public final or9 s;
    public final vu9 w;
    public final su9 x;
    public final ArrayList y;

    public tu9(Context context, ayb aybVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new k92(this, (byte) 4);
        this.n = aybVar;
        setClipChildren(false);
        setClipToPadding(false);
        zo9 zo9Var = new zo9(context, aybVar);
        this.r = zo9Var;
        zo9Var.setAllowNewlines(false);
        zo9Var.setInputType(147457);
        zo9Var.setGravity(49);
        zo9Var.setTextSize(1, Math.max(8, hoa.S0 - 2));
        zo9Var.setIncludeFontPadding(false);
        zo9Var.setMinHeight(0);
        zo9Var.setBackground(null);
        zo9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), 0);
        zo9Var.setHint(ii6.M0(2131753974, null));
        zo9Var.setCenterEmptyHint(true);
        zo9Var.setListener(new lx8((Object) this, (byte) 11));
        zo9Var.setDelegate(new un9(this, (byte) 8));
        addView(zo9Var);
        or9 or9Var = new or9(this, context, (byte) 1);
        this.s = or9Var;
        or9Var.setClipChildren(false);
        or9Var.setClipToPadding(false);
        or9Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(or9Var, j3f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        vu9 vu9Var = new vu9(context, aybVar);
        this.w = vu9Var;
        su9 su9Var = new su9(this, context);
        this.x = su9Var;
        su9Var.addView(vu9Var);
        or9Var.addView(su9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            vu9 vu9Var = this.w;
            if (i >= vu9Var.getChildCount()) {
                return;
            }
            View childAt = vu9Var.getChildAt(i);
            if (childAt instanceof wu9) {
                wu9 wu9Var = (wu9) childAt;
                zo9 zo9Var = wu9Var.a;
                zo9Var.setListener(new nu9(this, wu9Var));
                zo9Var.setDelegate(new qe8((Object) this, (Object) wu9Var, (byte) 26));
            }
            i++;
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            sq9 sq9Var = this.F;
            hwb textSelectionHelper = sq9Var != null ? sq9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    rwb rwbVar = (rwb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(rwbVar.getX(), rwbVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // vn9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        gtb gtbVar = this.G;
        if (gtbVar == null || i <= 0 || i - 1 >= gtbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public vu9 getGrid() {
        return this.w;
    }

    public gtb getModel() {
        return this.G;
    }

    public wl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public zo9 getTitleEditText() {
        return this.r;
    }

    public final void h(boolean z) {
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
                    i = Math.max(i, gtb.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            gtb gtbVar = this.G;
            if (gtbVar.b == 0 || (i2 = gtbVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = gtbVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(gtb.f());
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
                        arrayList3.add(gtb.f());
                    }
                }
                gtbVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[gtbVar.b];
                ArrayList arrayList4 = gtbVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = gtbVar.b(pagetablecell2);
                    int a = gtbVar.a(pagetablecell2);
                    int o = gtb.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < gtbVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = gtbVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(gtb.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                gtbVar.j(identityHashMap, i3);
                gtbVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, owb
    public final void invalidate() {
        super.invalidate();
        vu9 vu9Var = this.w;
        if (vu9Var != null) {
            vu9Var.invalidate();
        }
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        zo9 zo9Var;
        Layout layout;
        if (this.G != null) {
            zo9 zo9Var2 = this.r;
            Layout layout2 = zo9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ou9(this, layout2, zo9Var2.getPaddingLeft() + zo9Var2.getLeft(), zo9Var2.getPaddingTop() + zo9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                vu9 vu9Var = this.w;
                wu9 m = vu9Var.m(pagetablecell);
                if (m != null && (layout = (zo9Var = m.a).getLayout()) != null) {
                    or9 or9Var = this.s;
                    int left = or9Var.getLeft();
                    su9 su9Var = this.x;
                    arrayList.add(new pu9(layout, zo9Var.getPaddingLeft() + zo9Var.getLeft() + m.getLeft() + ((vu9Var.getLeft() + (su9Var.getLeft() + left)) - or9Var.getScrollX()), zo9Var.getPaddingTop() + zo9Var.getTop() + m.getTop() + vu9Var.getTop() + su9Var.getTop() + or9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final void k(boolean z) {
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
                    i = Math.max(i, gtb.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            gtb gtbVar = this.G;
            int i3 = gtbVar.b;
            if (i3 == 0 || gtbVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(gtbVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(gtb.f());
                }
                gtbVar.a.rows.add(pagetablerow);
                gtbVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[gtbVar.c];
                ArrayList arrayList = gtbVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = gtbVar.b(pagetablecell2);
                    int a = gtbVar.a(pagetablecell2);
                    int o = gtb.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < gtbVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < gtbVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(gtb.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                gtbVar.j(identityHashMap, gtbVar.b + i10);
                gtbVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        gtb gtbVar = this.G;
        if (gtbVar != null && (indexOf = gtbVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final zo9 n(int i) {
        wu9 m;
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
        or9 or9Var = this.s;
        int left = i - or9Var.getLeft();
        su9 su9Var = this.x;
        int left2 = left - su9Var.getLeft();
        vu9 vu9Var = this.w;
        int scrollX = or9Var.getScrollX() + (left2 - vu9Var.getLeft());
        int top = ((i2 - or9Var.getTop()) - su9Var.getTop()) - vu9Var.getTop();
        for (int i3 = 0; i3 < vu9Var.getChildCount(); i3++) {
            View childAt = vu9Var.getChildAt(i3);
            if (childAt instanceof wu9) {
                wu9 wu9Var = (wu9) childAt;
                if (scrollX >= wu9Var.getLeft() && scrollX < wu9Var.getRight() && top >= wu9Var.getTop() && top < wu9Var.getBottom()) {
                    return wu9Var.b;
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
        int d = e9f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        zo9 zo9Var = this.r;
        int measuredHeight = zo9Var.getMeasuredHeight();
        wl0 wl0Var = this.a;
        int i8 = 0;
        if (wl0Var != null && (i5 = wl0Var.l) > 0) {
            i8 = bm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        zo9Var.layout(bm.M(16.0f) + d, i8, o40.d(16.0f, i9, bm.M(16.0f) + d), i10);
        int M = bm.M(9.0f) + i10;
        or9 or9Var = this.s;
        or9Var.layout(d, M, i9, or9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - e9f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (bm.M(16.0f) << 1)), TLObject.FLAG_30);
        zo9 zo9Var = this.r;
        zo9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = zo9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        or9 or9Var = this.s;
        or9Var.measure(makeMeasureSpec2, 0);
        wl0 wl0Var = this.a;
        int M = (wl0Var == null || (i4 = wl0Var.l) <= 0) ? 0 : bm.M(((i4 - 1) << 4) + 10);
        wl0 wl0Var2 = this.a;
        if (wl0Var2 != null && (i3 = wl0Var2.m) > 0) {
            i5 = bm.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, or9Var.getMeasuredHeight() + bm.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        or9 or9Var = this.s;
        int left = i - or9Var.getLeft();
        su9 su9Var = this.x;
        int left2 = left - su9Var.getLeft();
        vu9 vu9Var = this.w;
        int scrollX = or9Var.getScrollX() + (left2 - vu9Var.getLeft());
        int top = ((i2 - or9Var.getTop()) - su9Var.getTop()) - vu9Var.getTop();
        gtb gtbVar = vu9Var.a;
        if (gtbVar == null || top < (i3 = vu9Var.f[gtbVar.b])) {
            return -1;
        }
        if (top >= bm.M(4.0f) + bm.M(16.0f) + i3) {
            return -1;
        }
        if (vu9Var.u()) {
            int j = vu9Var.j();
            int q = vu9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = vu9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = vu9Var.a();
        if (a2 == null || (a = vu9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = vu9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, vu9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final wu9 q(zo9 zo9Var) {
        for (ViewParent parent = zo9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wu9) {
                return (wu9) parent;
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
        or9 or9Var = this.s;
        int left = i - or9Var.getLeft();
        su9 su9Var = this.x;
        int left2 = left - su9Var.getLeft();
        vu9 vu9Var = this.w;
        int scrollX = or9Var.getScrollX() + (left2 - vu9Var.getLeft());
        int top = ((i2 - or9Var.getTop()) - su9Var.getTop()) - vu9Var.getTop();
        if (vu9Var.a == null || scrollX < (vu9Var.e[0] - bm.M(16.0f)) - bm.M(4.0f) || scrollX >= vu9Var.e[0]) {
            return -1;
        }
        if (vu9Var.v()) {
            int k = vu9Var.k();
            int r = vu9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = vu9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = vu9Var.a();
        if (a == null || (b = vu9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = vu9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, vu9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        gtb gtbVar = this.G;
        if (gtbVar == null || (i3 = gtbVar.b) == 0 || gtbVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new ek9(this, pagetablecell, (byte) 20));
        }
    }

    public void setCellSelectionListener(qu9 qu9Var) {
        this.J = qu9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            vu9 vu9Var = this.w;
            if (i >= vu9Var.getChildCount()) {
                return;
            }
            View childAt = vu9Var.getChildAt(i);
            if (childAt instanceof wu9) {
                ((wu9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        gtb gtbVar = this.G;
        if (gtbVar == null || gtbVar.g.isEmpty()) {
            return false;
        }
        wu9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        zo9 zo9Var = m.a;
        zo9Var.P();
        zo9Var.setSelection(0);
        return true;
    }

    public final boolean u(wu9 wu9Var, boolean z) {
        int indexOf;
        gtb gtbVar = this.G;
        if (gtbVar == null || (indexOf = gtbVar.g.indexOf(wu9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        wu9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        zo9 zo9Var = m.a;
        zo9Var.P();
        zo9Var.setSelection(zo9Var.length());
        return true;
    }

    @Override // xxb
    public final void updateColors() {
        vu9 vu9Var;
        zo9 zo9Var = this.r;
        zo9Var.updateColors();
        int i = eyb.A6;
        ayb aybVar = this.n;
        int u0 = eyb.u0(i, aybVar);
        zo9Var.setTextColor(u0);
        zo9Var.setHintTextColor(eyb.p1(0.35f, u0));
        int i2 = 0;
        while (true) {
            vu9Var = this.w;
            if (i2 >= vu9Var.getChildCount()) {
                break;
            }
            View childAt = vu9Var.getChildAt(i2);
            if (childAt instanceof wu9) {
                ((wu9) childAt).a.updateColors();
            }
            i2++;
        }
        vu9Var.b();
        try {
            if (getBackground() instanceof rp9) {
                ((rp9) getBackground()).a(eyb.u0(eyb.X5, aybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void v() {
        z();
        qu9 qu9Var = this.J;
        if (qu9Var != null) {
            kr9 kr9Var = ((lq9) qu9Var).a;
            if (this == kr9Var.r4) {
                if (this.I.isEmpty()) {
                    kr9Var.P2();
                } else {
                    if (kr9Var.K3) {
                        return;
                    }
                    kr9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = iv9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        vu9 vu9Var = this.w;
        vu9Var.s();
        vu9Var.requestLayout();
        vu9Var.invalidate();
        A();
        sq9 sq9Var = this.F;
        if (sq9Var == null || this.a == null) {
            return;
        }
        sq9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        gtb gtbVar = this.G;
        if (gtbVar == null || pagetablecell == null) {
            return;
        }
        int b = gtbVar.b(pagetablecell);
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
                    gtb gtbVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = gtbVar2.d[min][min2];
                    int i11 = gtbVar2.e[min][min2];
                    int i12 = gtbVar2.f[min][min2];
                    int min5 = Math.min(gtbVar2.b - 1, (gtb.o(pagetablecell3) + i11) - 1);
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
        setTranslationZ((!this.I.isEmpty() || this.w.hasFocus()) ? bm.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
