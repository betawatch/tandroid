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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class j3a extends mw9 implements e8c, l6c {
    public boolean H;
    public jz9 I;
    public l3c J;
    public boolean K;
    public final LinkedHashSet L;
    public g3a M;
    public final kb2 N;
    public final h8c n;
    public final px9 r;
    public final f0a s;
    public final l3a w;
    public final i3a x;
    public final ArrayList y;

    public j3a(Context context, h8c h8cVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new kb2(this, (byte) 4);
        this.n = h8cVar;
        setClipChildren(false);
        setClipToPadding(false);
        px9 px9Var = new px9(context, h8cVar);
        this.r = px9Var;
        px9Var.setAllowNewlines(false);
        px9Var.setInputType(147457);
        px9Var.setGravity(49);
        px9Var.setTextSize(1, Math.max(8, yxa.S0 - 2));
        px9Var.setIncludeFontPadding(false);
        px9Var.setMinHeight(0);
        px9Var.setBackground(null);
        px9Var.setPadding(cn.M(2.0f), cn.M(4.0f), cn.M(2.0f), 0);
        px9Var.setHint(xo6.M0(2131753942, null));
        px9Var.setCenterEmptyHint(true);
        px9Var.setListener(new eg9(this, (byte) 8));
        px9Var.setDelegate(new jk9((Object) this, (byte) 13));
        addView(px9Var);
        f0a f0aVar = new f0a(this, context, (byte) 1);
        this.s = f0aVar;
        f0aVar.setClipChildren(false);
        f0aVar.setClipToPadding(false);
        f0aVar.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(f0aVar, mgf.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        l3a l3aVar = new l3a(context, h8cVar);
        this.w = l3aVar;
        i3a i3aVar = new i3a(this, context);
        this.x = i3aVar;
        i3aVar.addView(l3aVar);
        f0aVar.addView(i3aVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            l3a l3aVar = this.w;
            if (i >= l3aVar.getChildCount()) {
                return;
            }
            View childAt = l3aVar.getChildAt(i);
            if (childAt instanceof m3a) {
                m3a m3aVar = (m3a) childAt;
                px9 px9Var = m3aVar.a;
                px9Var.setListener(new d3a(this, m3aVar));
                px9Var.setDelegate(new ol8((Object) this, (Object) m3aVar, (byte) 28));
            }
            i++;
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.J != null) {
            jz9 jz9Var = this.I;
            m6c textSelectionHelper = jz9Var != null ? jz9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                g(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    w6c w6cVar = (w6c) arrayList.get(i);
                    canvas.save();
                    canvas.translate(w6cVar.getX(), w6cVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // mw9
    public final void e(int i) {
        requestLayout();
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        px9 px9Var;
        Layout layout;
        if (this.J != null) {
            px9 px9Var2 = this.r;
            Layout layout2 = px9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new e3a(this, layout2, px9Var2.getPaddingLeft() + px9Var2.getLeft(), px9Var2.getPaddingTop() + px9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.J.g.get(i);
                l3a l3aVar = this.w;
                m3a m = l3aVar.m(pagetablecell);
                if (m != null && (layout = (px9Var = m.a).getLayout()) != null) {
                    f0a f0aVar = this.s;
                    int left = f0aVar.getLeft();
                    i3a i3aVar = this.x;
                    arrayList.add(new f3a(layout, px9Var.getPaddingLeft() + px9Var.getLeft() + m.getLeft() + ((l3aVar.getLeft() + (i3aVar.getLeft() + left)) - f0aVar.getScrollX()), px9Var.getPaddingTop() + px9Var.getTop() + m.getTop() + l3aVar.getTop() + i3aVar.getTop() + f0aVar.getTop(), this.J.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public l3a getGrid() {
        return this.w;
    }

    public l3c getModel() {
        return this.J;
    }

    public nn0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.L;
    }

    public px9 getTitleEditText() {
        return this.r;
    }

    public final TL_iv.pageTableCell h(int i) {
        int i2;
        l3c l3cVar = this.J;
        if (l3cVar == null || i <= 0 || i - 1 >= l3cVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.J.g.get(i2);
    }

    @Override // android.view.View, t6c
    public final void invalidate() {
        super.invalidate();
        l3a l3aVar = this.w;
        if (l3aVar != null) {
            l3aVar.invalidate();
        }
    }

    public final void j(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.J != null) {
            LinkedHashSet linkedHashSet = this.L;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.J.a((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, l3c.n(pagetablecell) + this.J.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            l3c l3cVar = this.J;
            if (l3cVar.b == 0 || (i2 = l3cVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = l3cVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(l3c.f());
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
                        arrayList3.add(l3c.f());
                    }
                }
                l3cVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[l3cVar.b];
                ArrayList arrayList4 = l3cVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = l3cVar.b(pagetablecell2);
                    int a = l3cVar.a(pagetablecell2);
                    int o = l3c.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < l3cVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = l3cVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(l3c.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                l3cVar.j(identityHashMap, i3);
                l3cVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    public final void k(boolean z) {
        int i;
        int i2;
        if (this.J != null) {
            LinkedHashSet linkedHashSet = this.L;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.J.b((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, l3c.o(pagetablecell) + this.J.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            l3c l3cVar = this.J;
            int i3 = l3cVar.b;
            if (i3 == 0 || l3cVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(l3cVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(l3c.f());
                }
                l3cVar.a.rows.add(pagetablerow);
                l3cVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[l3cVar.c];
                ArrayList arrayList = l3cVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = l3cVar.b(pagetablecell2);
                    int a = l3cVar.a(pagetablecell2);
                    int o = l3c.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < l3cVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < l3cVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(l3c.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                l3cVar.j(identityHashMap, l3cVar.b + i10);
                l3cVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        l3c l3cVar = this.J;
        if (l3cVar != null && (indexOf = l3cVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final px9 m(int i) {
        m3a m;
        if (i == 0) {
            return this.r;
        }
        TL_iv.pageTableCell h = h(i);
        if (h == null || (m = this.w.m(h)) == null) {
            return null;
        }
        return m.a;
    }

    public final TL_iv.pageTableCell o(int i, int i2) {
        if (this.J == null) {
            return null;
        }
        f0a f0aVar = this.s;
        int left = i - f0aVar.getLeft();
        i3a i3aVar = this.x;
        int left2 = left - i3aVar.getLeft();
        l3a l3aVar = this.w;
        int scrollX = f0aVar.getScrollX() + (left2 - l3aVar.getLeft());
        int top = ((i2 - f0aVar.getTop()) - i3aVar.getTop()) - l3aVar.getTop();
        for (int i3 = 0; i3 < l3aVar.getChildCount(); i3++) {
            View childAt = l3aVar.getChildAt(i3);
            if (childAt instanceof m3a) {
                m3a m3aVar = (m3a) childAt;
                if (scrollX >= m3aVar.getLeft() && scrollX < m3aVar.getRight() && top >= m3aVar.getTop() && top < m3aVar.getBottom()) {
                    return m3aVar.b;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.N);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.N);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = this.c;
        int d = kmf.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        px9 px9Var = this.r;
        int measuredHeight = px9Var.getMeasuredHeight();
        nn0 nn0Var = this.a;
        int i8 = 0;
        if (nn0Var != null && (i5 = nn0Var.l) > 0) {
            i8 = cn.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        px9Var.layout(cn.M(16.0f) + d, i8, y50.d(16.0f, i9, cn.M(16.0f) + d), i10);
        int M = cn.M(9.0f) + i10;
        f0a f0aVar = this.s;
        f0aVar.layout(d, M, i9, f0aVar.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - kmf.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (cn.M(16.0f) << 1)), TLObject.FLAG_30);
        px9 px9Var = this.r;
        px9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = px9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        f0a f0aVar = this.s;
        f0aVar.measure(makeMeasureSpec2, 0);
        nn0 nn0Var = this.a;
        int M = (nn0Var == null || (i4 = nn0Var.l) <= 0) ? 0 : cn.M(((i4 - 1) << 4) + 10);
        nn0 nn0Var2 = this.a;
        if (nn0Var2 != null && (i3 = nn0Var2.m) > 0) {
            i5 = cn.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, f0aVar.getMeasuredHeight() + cn.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J == null) {
            return -1;
        }
        f0a f0aVar = this.s;
        int left = i - f0aVar.getLeft();
        i3a i3aVar = this.x;
        int left2 = left - i3aVar.getLeft();
        l3a l3aVar = this.w;
        int scrollX = f0aVar.getScrollX() + (left2 - l3aVar.getLeft());
        int top = ((i2 - f0aVar.getTop()) - i3aVar.getTop()) - l3aVar.getTop();
        l3c l3cVar = l3aVar.a;
        if (l3cVar == null || top < (i3 = l3aVar.f[l3cVar.b])) {
            return -1;
        }
        if (top >= cn.M(4.0f) + cn.M(16.0f) + i3) {
            return -1;
        }
        if (l3aVar.u()) {
            int j = l3aVar.j();
            int q = l3aVar.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = l3aVar.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = l3aVar.a();
        if (a2 == null || (a = l3aVar.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = l3aVar.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, l3aVar.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final m3a q(px9 px9Var) {
        for (ViewParent parent = px9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof m3a) {
                return (m3a) parent;
            }
            if (parent == this) {
                return null;
            }
        }
        return null;
    }

    public final int r(int i, int i2) {
        int b;
        if (this.J == null) {
            return -1;
        }
        f0a f0aVar = this.s;
        int left = i - f0aVar.getLeft();
        i3a i3aVar = this.x;
        int left2 = left - i3aVar.getLeft();
        l3a l3aVar = this.w;
        int scrollX = f0aVar.getScrollX() + (left2 - l3aVar.getLeft());
        int top = ((i2 - f0aVar.getTop()) - i3aVar.getTop()) - l3aVar.getTop();
        if (l3aVar.a == null || scrollX < (l3aVar.e[0] - cn.M(16.0f)) - cn.M(4.0f) || scrollX >= l3aVar.e[0]) {
            return -1;
        }
        if (l3aVar.v()) {
            int k = l3aVar.k();
            int r = l3aVar.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = l3aVar.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = l3aVar.a();
        if (a == null || (b = l3aVar.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = l3aVar.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, l3aVar.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        l3c l3cVar = this.J;
        if (l3cVar == null || (i3 = l3cVar.b) == 0 || l3cVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
        if (pagetablecell != null) {
            post(new hw9(this, pagetablecell, (byte) 7));
        }
    }

    public void setCellSelectionListener(g3a g3aVar) {
        this.M = g3aVar;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            l3a l3aVar = this.w;
            if (i >= l3aVar.getChildCount()) {
                return;
            }
            View childAt = l3aVar.getChildAt(i);
            if (childAt instanceof m3a) {
                ((m3a) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        l3c l3cVar = this.J;
        if (l3cVar == null || l3cVar.g.isEmpty()) {
            return false;
        }
        m3a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        px9 px9Var = m.a;
        px9Var.P();
        px9Var.setSelection(0);
        return true;
    }

    public final boolean u(m3a m3aVar, boolean z) {
        int indexOf;
        l3c l3cVar = this.J;
        if (l3cVar == null || (indexOf = l3cVar.g.indexOf(m3aVar.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.J.g.size()) {
            return false;
        }
        m3a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(i));
        if (m == null) {
            return false;
        }
        px9 px9Var = m.a;
        px9Var.P();
        px9Var.setSelection(px9Var.length());
        return true;
    }

    @Override // e8c
    public final void updateColors() {
        l3a l3aVar;
        px9 px9Var = this.r;
        px9Var.updateColors();
        int i = l8c.A6;
        h8c h8cVar = this.n;
        int u0 = l8c.u0(i, h8cVar);
        px9Var.setTextColor(u0);
        px9Var.setHintTextColor(l8c.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            l3aVar = this.w;
            if (i2 >= l3aVar.getChildCount()) {
                break;
            }
            View childAt = l3aVar.getChildAt(i2);
            if (childAt instanceof m3a) {
                ((m3a) childAt).a.updateColors();
            }
            i2++;
        }
        l3aVar.b();
        try {
            if (getBackground() instanceof iy9) {
                ((iy9) getBackground()).a(l8c.u0(l8c.X5, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void v() {
        z();
        g3a g3aVar = this.M;
        if (g3aVar != null) {
            b0a b0aVar = ((bz9) g3aVar).a;
            if (this == b0aVar.t4) {
                if (this.L.isEmpty()) {
                    b0aVar.Q2();
                } else {
                    if (b0aVar.M3) {
                        return;
                    }
                    b0aVar.P4(this);
                }
            }
        }
    }

    public final void w() {
        nn0 nn0Var = this.a;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = y3a.f(this.r.getText());
            }
        }
    }

    public final void x() {
        l3a l3aVar = this.w;
        l3aVar.s();
        l3aVar.requestLayout();
        l3aVar.invalidate();
        A();
        jz9 jz9Var = this.I;
        if (jz9Var == null || this.a == null) {
            return;
        }
        jz9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        l3c l3cVar = this.J;
        if (l3cVar == null || pagetablecell == null) {
            return;
        }
        int b = l3cVar.b(pagetablecell);
        int a = this.J.a(pagetablecell);
        int b2 = this.J.b(pagetablecell2);
        int a2 = this.J.a(pagetablecell2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.J.b - 1;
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
        int i6 = this.J.c - 1;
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
                    l3c l3cVar2 = this.J;
                    TL_iv.pageTableCell pagetablecell3 = l3cVar2.d[min][min2];
                    int i11 = l3cVar2.e[min][min2];
                    int i12 = l3cVar2.f[min][min2];
                    int min5 = Math.min(l3cVar2.b - 1, (l3c.o(pagetablecell3) + i11) - 1);
                    int i13 = this.J.c - 1;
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
                linkedHashSet.add(this.J.d[i][i15]);
            }
            i++;
        }
        LinkedHashSet linkedHashSet2 = this.L;
        if (linkedHashSet2.equals(linkedHashSet)) {
            return;
        }
        linkedHashSet2.clear();
        linkedHashSet2.addAll(linkedHashSet);
        this.w.invalidate();
        v();
    }

    public final void z() {
        setTranslationZ((!this.L.isEmpty() || this.w.hasFocus()) ? cn.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
