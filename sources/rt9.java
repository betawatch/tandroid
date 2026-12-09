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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class rt9 extends vm9 implements fwb, oub {
    public boolean E;
    public rp9 F;
    public orb G;
    public boolean H;
    public final LinkedHashSet I;
    public ot9 J;
    public final m92 K;
    public final iwb n;
    public final yn9 r;
    public final nq9 s;
    public final tt9 w;
    public final qt9 x;
    public final ArrayList y;

    public rt9(Context context, iwb iwbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new m92(this, (byte) 4);
        this.n = iwbVar;
        setClipChildren(false);
        setClipToPadding(false);
        yn9 yn9Var = new yn9(context, iwbVar);
        this.r = yn9Var;
        yn9Var.setAllowNewlines(false);
        yn9Var.setInputType(147457);
        yn9Var.setGravity(49);
        yn9Var.setTextSize(1, Math.max(8, bna.R0 - 2));
        yn9Var.setIncludeFontPadding(false);
        yn9Var.setMinHeight(0);
        yn9Var.setBackground(null);
        yn9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), 0);
        yn9Var.setHint(kh6.M0(2131753974, null));
        yn9Var.setCenterEmptyHint(true);
        yn9Var.setListener(new wl8((Object) this, (byte) 12));
        yn9Var.setDelegate(new qj9(this, (byte) 9));
        addView(yn9Var);
        nq9 nq9Var = new nq9(this, context, (byte) 1);
        this.s = nq9Var;
        nq9Var.setClipChildren(false);
        nq9Var.setClipToPadding(false);
        nq9Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(nq9Var, k1f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        tt9 tt9Var = new tt9(context, iwbVar);
        this.w = tt9Var;
        qt9 qt9Var = new qt9(this, context);
        this.x = qt9Var;
        qt9Var.addView(tt9Var);
        nq9Var.addView(qt9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            tt9 tt9Var = this.w;
            if (i >= tt9Var.getChildCount()) {
                return;
            }
            View childAt = tt9Var.getChildAt(i);
            if (childAt instanceof ut9) {
                ut9 ut9Var = (ut9) childAt;
                yn9 yn9Var = ut9Var.a;
                yn9Var.setListener(new lt9(this, ut9Var));
                yn9Var.setDelegate(new gg8((Object) this, (Object) ut9Var, (byte) 24));
            }
            i++;
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            rp9 rp9Var = this.F;
            pub textSelectionHelper = rp9Var != null ? rp9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    zub zubVar = (zub) arrayList.get(i);
                    canvas.save();
                    canvas.translate(zubVar.getX(), zubVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // vm9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        orb orbVar = this.G;
        if (orbVar == null || i <= 0 || i - 1 >= orbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public tt9 getGrid() {
        return this.w;
    }

    public orb getModel() {
        return this.G;
    }

    public vl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public yn9 getTitleEditText() {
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
                    i = Math.max(i, orb.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            orb orbVar = this.G;
            if (orbVar.b == 0 || (i2 = orbVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = orbVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(orb.f());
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
                        arrayList3.add(orb.f());
                    }
                }
                orbVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[orbVar.b];
                ArrayList arrayList4 = orbVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = orbVar.b(pagetablecell2);
                    int a = orbVar.a(pagetablecell2);
                    int o = orb.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < orbVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = orbVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(orb.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                orbVar.j(identityHashMap, i3);
                orbVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, wub
    public final void invalidate() {
        super.invalidate();
        tt9 tt9Var = this.w;
        if (tt9Var != null) {
            tt9Var.invalidate();
        }
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        yn9 yn9Var;
        Layout layout;
        if (this.G != null) {
            yn9 yn9Var2 = this.r;
            Layout layout2 = yn9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new mt9(this, layout2, yn9Var2.getPaddingLeft() + yn9Var2.getLeft(), yn9Var2.getPaddingTop() + yn9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                tt9 tt9Var = this.w;
                ut9 m = tt9Var.m(pagetablecell);
                if (m != null && (layout = (yn9Var = m.a).getLayout()) != null) {
                    nq9 nq9Var = this.s;
                    int left = nq9Var.getLeft();
                    qt9 qt9Var = this.x;
                    arrayList.add(new nt9(layout, yn9Var.getPaddingLeft() + yn9Var.getLeft() + m.getLeft() + ((tt9Var.getLeft() + (qt9Var.getLeft() + left)) - nq9Var.getScrollX()), yn9Var.getPaddingTop() + yn9Var.getTop() + m.getTop() + tt9Var.getTop() + qt9Var.getTop() + nq9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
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
                    i = Math.max(i, orb.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            orb orbVar = this.G;
            int i3 = orbVar.b;
            if (i3 == 0 || orbVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(orbVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(orb.f());
                }
                orbVar.a.rows.add(pagetablerow);
                orbVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[orbVar.c];
                ArrayList arrayList = orbVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = orbVar.b(pagetablecell2);
                    int a = orbVar.a(pagetablecell2);
                    int o = orb.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < orbVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < orbVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(orb.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                orbVar.j(identityHashMap, orbVar.b + i10);
                orbVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        orb orbVar = this.G;
        if (orbVar != null && (indexOf = orbVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final yn9 n(int i) {
        ut9 m;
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
        nq9 nq9Var = this.s;
        int left = i - nq9Var.getLeft();
        qt9 qt9Var = this.x;
        int left2 = left - qt9Var.getLeft();
        tt9 tt9Var = this.w;
        int scrollX = nq9Var.getScrollX() + (left2 - tt9Var.getLeft());
        int top = ((i2 - nq9Var.getTop()) - qt9Var.getTop()) - tt9Var.getTop();
        for (int i3 = 0; i3 < tt9Var.getChildCount(); i3++) {
            View childAt = tt9Var.getChildAt(i3);
            if (childAt instanceof ut9) {
                ut9 ut9Var = (ut9) childAt;
                if (scrollX >= ut9Var.getLeft() && scrollX < ut9Var.getRight() && top >= ut9Var.getTop() && top < ut9Var.getBottom()) {
                    return ut9Var.b;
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
        int d = g7f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        yn9 yn9Var = this.r;
        int measuredHeight = yn9Var.getMeasuredHeight();
        vl0 vl0Var = this.a;
        int i8 = 0;
        if (vl0Var != null && (i5 = vl0Var.l) > 0) {
            i8 = bm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        yn9Var.layout(bm.M(16.0f) + d, i8, k10.d(16.0f, i9, bm.M(16.0f) + d), i10);
        int M = bm.M(9.0f) + i10;
        nq9 nq9Var = this.s;
        nq9Var.layout(d, M, i9, nq9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - g7f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (bm.M(16.0f) << 1)), TLObject.FLAG_30);
        yn9 yn9Var = this.r;
        yn9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = yn9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        nq9 nq9Var = this.s;
        nq9Var.measure(makeMeasureSpec2, 0);
        vl0 vl0Var = this.a;
        int M = (vl0Var == null || (i4 = vl0Var.l) <= 0) ? 0 : bm.M(((i4 - 1) << 4) + 10);
        vl0 vl0Var2 = this.a;
        if (vl0Var2 != null && (i3 = vl0Var2.m) > 0) {
            i5 = bm.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, nq9Var.getMeasuredHeight() + bm.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        nq9 nq9Var = this.s;
        int left = i - nq9Var.getLeft();
        qt9 qt9Var = this.x;
        int left2 = left - qt9Var.getLeft();
        tt9 tt9Var = this.w;
        int scrollX = nq9Var.getScrollX() + (left2 - tt9Var.getLeft());
        int top = ((i2 - nq9Var.getTop()) - qt9Var.getTop()) - tt9Var.getTop();
        orb orbVar = tt9Var.a;
        if (orbVar == null || top < (i3 = tt9Var.f[orbVar.b])) {
            return -1;
        }
        if (top >= bm.M(4.0f) + bm.M(16.0f) + i3) {
            return -1;
        }
        if (tt9Var.u()) {
            int j = tt9Var.j();
            int q = tt9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = tt9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = tt9Var.a();
        if (a2 == null || (a = tt9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = tt9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, tt9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final ut9 q(yn9 yn9Var) {
        for (ViewParent parent = yn9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ut9) {
                return (ut9) parent;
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
        nq9 nq9Var = this.s;
        int left = i - nq9Var.getLeft();
        qt9 qt9Var = this.x;
        int left2 = left - qt9Var.getLeft();
        tt9 tt9Var = this.w;
        int scrollX = nq9Var.getScrollX() + (left2 - tt9Var.getLeft());
        int top = ((i2 - nq9Var.getTop()) - qt9Var.getTop()) - tt9Var.getTop();
        if (tt9Var.a == null || scrollX < (tt9Var.e[0] - bm.M(16.0f)) - bm.M(4.0f) || scrollX >= tt9Var.e[0]) {
            return -1;
        }
        if (tt9Var.v()) {
            int k = tt9Var.k();
            int r = tt9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = tt9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = tt9Var.a();
        if (a == null || (b = tt9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = tt9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, tt9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        orb orbVar = this.G;
        if (orbVar == null || (i3 = orbVar.b) == 0 || orbVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new hj9(this, pagetablecell, (byte) 19));
        }
    }

    public void setCellSelectionListener(ot9 ot9Var) {
        this.J = ot9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            tt9 tt9Var = this.w;
            if (i >= tt9Var.getChildCount()) {
                return;
            }
            View childAt = tt9Var.getChildAt(i);
            if (childAt instanceof ut9) {
                ((ut9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        orb orbVar = this.G;
        if (orbVar == null || orbVar.g.isEmpty()) {
            return false;
        }
        ut9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        yn9 yn9Var = m.a;
        yn9Var.P();
        yn9Var.setSelection(0);
        return true;
    }

    public final boolean u(ut9 ut9Var, boolean z) {
        int indexOf;
        orb orbVar = this.G;
        if (orbVar == null || (indexOf = orbVar.g.indexOf(ut9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        ut9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        yn9 yn9Var = m.a;
        yn9Var.P();
        yn9Var.setSelection(yn9Var.length());
        return true;
    }

    @Override // fwb
    public final void updateColors() {
        tt9 tt9Var;
        yn9 yn9Var = this.r;
        yn9Var.updateColors();
        int i = nwb.G6;
        iwb iwbVar = this.n;
        int w0 = nwb.w0(i, iwbVar);
        yn9Var.setTextColor(w0);
        yn9Var.setHintTextColor(nwb.r1(0.35f, w0));
        int i2 = 0;
        while (true) {
            tt9Var = this.w;
            if (i2 >= tt9Var.getChildCount()) {
                break;
            }
            View childAt = tt9Var.getChildAt(i2);
            if (childAt instanceof ut9) {
                ((ut9) childAt).a.updateColors();
            }
            i2++;
        }
        tt9Var.b();
        try {
            if (getBackground() instanceof po9) {
                ((po9) getBackground()).a(nwb.w0(nwb.d6, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void v() {
        z();
        ot9 ot9Var = this.J;
        if (ot9Var != null) {
            jq9 jq9Var = ((ip9) ot9Var).a;
            if (this == jq9Var.r4) {
                if (this.I.isEmpty()) {
                    jq9Var.P2();
                } else {
                    if (jq9Var.K3) {
                        return;
                    }
                    jq9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        vl0 vl0Var = this.a;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = hu9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        tt9 tt9Var = this.w;
        tt9Var.s();
        tt9Var.requestLayout();
        tt9Var.invalidate();
        A();
        rp9 rp9Var = this.F;
        if (rp9Var == null || this.a == null) {
            return;
        }
        rp9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        orb orbVar = this.G;
        if (orbVar == null || pagetablecell == null) {
            return;
        }
        int b = orbVar.b(pagetablecell);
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
                    orb orbVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = orbVar2.d[min][min2];
                    int i11 = orbVar2.e[min][min2];
                    int i12 = orbVar2.f[min][min2];
                    int min5 = Math.min(orbVar2.b - 1, (orb.o(pagetablecell3) + i11) - 1);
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
