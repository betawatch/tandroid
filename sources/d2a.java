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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class d2a extends gv9 implements ypd, god {
    public boolean H;
    public cy9 I;
    public hld J;
    public boolean K;
    public final LinkedHashSet L;
    public a2a M;
    public final cb2 N;
    public final bqd n;
    public final jw9 r;
    public final yy9 s;
    public final f2a w;
    public final c2a x;
    public final ArrayList y;

    public d2a(Context context, bqd bqdVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new cb2(this, (byte) 4);
        this.n = bqdVar;
        setClipChildren(false);
        setClipToPadding(false);
        jw9 jw9Var = new jw9(context, bqdVar);
        this.r = jw9Var;
        jw9Var.setAllowNewlines(false);
        jw9Var.setInputType(147457);
        jw9Var.setGravity(49);
        jw9Var.setTextSize(1, Math.max(8, pwa.S0 - 2));
        jw9Var.setIncludeFontPadding(false);
        jw9Var.setMinHeight(0);
        jw9Var.setBackground(null);
        jw9Var.setPadding(an.M(2.0f), an.M(4.0f), an.M(2.0f), 0);
        jw9Var.setHint(oo6.M0(2131753942, null));
        jw9Var.setCenterEmptyHint(true);
        jw9Var.setListener(new jc5(this, (byte) 29));
        jw9Var.setDelegate(new uj9((Object) this, (byte) 12));
        addView(jw9Var);
        yy9 yy9Var = new yy9(this, context, (byte) 1);
        this.s = yy9Var;
        yy9Var.setClipChildren(false);
        yy9Var.setClipToPadding(false);
        yy9Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        addView(yy9Var, hyg.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        f2a f2aVar = new f2a(context, bqdVar);
        this.w = f2aVar;
        c2a c2aVar = new c2a(this, context);
        this.x = c2aVar;
        c2aVar.addView(f2aVar);
        yy9Var.addView(c2aVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            f2a f2aVar = this.w;
            if (i >= f2aVar.getChildCount()) {
                return;
            }
            View childAt = f2aVar.getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                jw9 jw9Var = g2aVar.a;
                jw9Var.setListener(new x1a(this, g2aVar));
                jw9Var.setDelegate(new hk8((Object) this, (Object) g2aVar, (byte) 29));
            }
            i++;
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.J != null) {
            cy9 cy9Var = this.I;
            hod textSelectionHelper = cy9Var != null ? cy9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                g(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    rod rodVar = (rod) arrayList.get(i);
                    canvas.save();
                    canvas.translate(rodVar.getX(), rodVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // gv9
    public final void e(int i) {
        requestLayout();
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        jw9 jw9Var;
        Layout layout;
        if (this.J != null) {
            jw9 jw9Var2 = this.r;
            Layout layout2 = jw9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new y1a(this, layout2, jw9Var2.getPaddingLeft() + jw9Var2.getLeft(), jw9Var2.getPaddingTop() + jw9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.J.g.get(i);
                f2a f2aVar = this.w;
                g2a m = f2aVar.m(pagetablecell);
                if (m != null && (layout = (jw9Var = m.a).getLayout()) != null) {
                    yy9 yy9Var = this.s;
                    int left = yy9Var.getLeft();
                    c2a c2aVar = this.x;
                    arrayList.add(new z1a(layout, jw9Var.getPaddingLeft() + jw9Var.getLeft() + m.getLeft() + ((f2aVar.getLeft() + (c2aVar.getLeft() + left)) - yy9Var.getScrollX()), jw9Var.getPaddingTop() + jw9Var.getTop() + m.getTop() + f2aVar.getTop() + c2aVar.getTop() + yy9Var.getTop(), this.J.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public f2a getGrid() {
        return this.w;
    }

    public hld getModel() {
        return this.J;
    }

    public jn0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.L;
    }

    public jw9 getTitleEditText() {
        return this.r;
    }

    public final TL_iv.pageTableCell h(int i) {
        int i2;
        hld hldVar = this.J;
        if (hldVar == null || i <= 0 || i - 1 >= hldVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.J.g.get(i2);
    }

    @Override // android.view.View, ood
    public final void invalidate() {
        super.invalidate();
        f2a f2aVar = this.w;
        if (f2aVar != null) {
            f2aVar.invalidate();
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
                    i = Math.max(i, hld.n(pagetablecell) + this.J.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            hld hldVar = this.J;
            if (hldVar.b == 0 || (i2 = hldVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = hldVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    d5c d5cVar = new d5c();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    d5cVar.cells = arrayList;
                    arrayList.add(hld.f());
                    pageblocktable.rows.add(d5cVar);
                } else {
                    ArrayList<d5c> arrayList2 = pageblocktable.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        d5c d5cVar2 = arrayList2.get(i5);
                        i5++;
                        d5c d5cVar3 = d5cVar2;
                        ArrayList<TL_iv.pageTableCell> arrayList3 = d5cVar3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            d5cVar3.cells = arrayList3;
                        }
                        arrayList3.add(hld.f());
                    }
                }
                hldVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[hldVar.b];
                ArrayList arrayList4 = hldVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = hldVar.b(pagetablecell2);
                    int a = hldVar.a(pagetablecell2);
                    int o = hld.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < hldVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = hldVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(hld.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                hldVar.j(identityHashMap, i3);
                hldVar.i();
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
                    i = Math.max(i, hld.o(pagetablecell) + this.J.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            hld hldVar = this.J;
            int i3 = hldVar.b;
            if (i3 == 0 || hldVar.c == 0) {
                d5c d5cVar = new d5c();
                d5cVar.cells = new ArrayList<>();
                int max = Math.max(hldVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    d5cVar.cells.add(hld.f());
                }
                hldVar.a.rows.add(d5cVar);
                hldVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[hldVar.c];
                ArrayList arrayList = hldVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = hldVar.b(pagetablecell2);
                    int a = hldVar.a(pagetablecell2);
                    int o = hld.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < hldVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < hldVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(hld.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                hldVar.j(identityHashMap, hldVar.b + i10);
                hldVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        hld hldVar = this.J;
        if (hldVar != null && (indexOf = hldVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final jw9 m(int i) {
        g2a m;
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
        yy9 yy9Var = this.s;
        int left = i - yy9Var.getLeft();
        c2a c2aVar = this.x;
        int left2 = left - c2aVar.getLeft();
        f2a f2aVar = this.w;
        int scrollX = yy9Var.getScrollX() + (left2 - f2aVar.getLeft());
        int top = ((i2 - yy9Var.getTop()) - c2aVar.getTop()) - f2aVar.getTop();
        for (int i3 = 0; i3 < f2aVar.getChildCount(); i3++) {
            View childAt = f2aVar.getChildAt(i3);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                if (scrollX >= g2aVar.getLeft() && scrollX < g2aVar.getRight() && top >= g2aVar.getTop() && top < g2aVar.getBottom()) {
                    return g2aVar.b;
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
        int d = e4h.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        jw9 jw9Var = this.r;
        int measuredHeight = jw9Var.getMeasuredHeight();
        jn0 jn0Var = this.a;
        int i8 = 0;
        if (jn0Var != null && (i5 = jn0Var.l) > 0) {
            i8 = an.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        jw9Var.layout(an.M(16.0f) + d, i8, w50.d(16.0f, i9, an.M(16.0f) + d), i10);
        int M = an.M(9.0f) + i10;
        yy9 yy9Var = this.s;
        yy9Var.layout(d, M, i9, yy9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - e4h.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (an.M(16.0f) << 1)), TLObject.FLAG_30);
        jw9 jw9Var = this.r;
        jw9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = jw9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        yy9 yy9Var = this.s;
        yy9Var.measure(makeMeasureSpec2, 0);
        jn0 jn0Var = this.a;
        int M = (jn0Var == null || (i4 = jn0Var.l) <= 0) ? 0 : an.M(((i4 - 1) << 4) + 10);
        jn0 jn0Var2 = this.a;
        if (jn0Var2 != null && (i3 = jn0Var2.m) > 0) {
            i5 = an.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, yy9Var.getMeasuredHeight() + an.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J == null) {
            return -1;
        }
        yy9 yy9Var = this.s;
        int left = i - yy9Var.getLeft();
        c2a c2aVar = this.x;
        int left2 = left - c2aVar.getLeft();
        f2a f2aVar = this.w;
        int scrollX = yy9Var.getScrollX() + (left2 - f2aVar.getLeft());
        int top = ((i2 - yy9Var.getTop()) - c2aVar.getTop()) - f2aVar.getTop();
        hld hldVar = f2aVar.a;
        if (hldVar == null || top < (i3 = f2aVar.f[hldVar.b])) {
            return -1;
        }
        if (top >= an.M(4.0f) + an.M(16.0f) + i3) {
            return -1;
        }
        if (f2aVar.u()) {
            int j = f2aVar.j();
            int q = f2aVar.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = f2aVar.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = f2aVar.a();
        if (a2 == null || (a = f2aVar.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = f2aVar.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, f2aVar.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final g2a q(jw9 jw9Var) {
        for (ViewParent parent = jw9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof g2a) {
                return (g2a) parent;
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
        yy9 yy9Var = this.s;
        int left = i - yy9Var.getLeft();
        c2a c2aVar = this.x;
        int left2 = left - c2aVar.getLeft();
        f2a f2aVar = this.w;
        int scrollX = yy9Var.getScrollX() + (left2 - f2aVar.getLeft());
        int top = ((i2 - yy9Var.getTop()) - c2aVar.getTop()) - f2aVar.getTop();
        if (f2aVar.a == null || scrollX < (f2aVar.e[0] - an.M(16.0f)) - an.M(4.0f) || scrollX >= f2aVar.e[0]) {
            return -1;
        }
        if (f2aVar.v()) {
            int k = f2aVar.k();
            int r = f2aVar.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = f2aVar.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = f2aVar.a();
        if (a == null || (b = f2aVar.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = f2aVar.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, f2aVar.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        hld hldVar = this.J;
        if (hldVar == null || (i3 = hldVar.b) == 0 || hldVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
        if (pagetablecell != null) {
            post(new wz9(this, pagetablecell, (byte) 2));
        }
    }

    public void setCellSelectionListener(a2a a2aVar) {
        this.M = a2aVar;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            f2a f2aVar = this.w;
            if (i >= f2aVar.getChildCount()) {
                return;
            }
            View childAt = f2aVar.getChildAt(i);
            if (childAt instanceof g2a) {
                ((g2a) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        hld hldVar = this.J;
        if (hldVar == null || hldVar.g.isEmpty()) {
            return false;
        }
        g2a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        jw9 jw9Var = m.a;
        jw9Var.P();
        jw9Var.setSelection(0);
        return true;
    }

    public final boolean u(g2a g2aVar, boolean z) {
        int indexOf;
        hld hldVar = this.J;
        if (hldVar == null || (indexOf = hldVar.g.indexOf(g2aVar.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.J.g.size()) {
            return false;
        }
        g2a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(i));
        if (m == null) {
            return false;
        }
        jw9 jw9Var = m.a;
        jw9Var.P();
        jw9Var.setSelection(jw9Var.length());
        return true;
    }

    @Override // ypd
    public final void updateColors() {
        f2a f2aVar;
        jw9 jw9Var = this.r;
        jw9Var.updateColors();
        int i = fqd.A6;
        bqd bqdVar = this.n;
        int u0 = fqd.u0(i, bqdVar);
        jw9Var.setTextColor(u0);
        jw9Var.setHintTextColor(fqd.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            f2aVar = this.w;
            if (i2 >= f2aVar.getChildCount()) {
                break;
            }
            View childAt = f2aVar.getChildAt(i2);
            if (childAt instanceof g2a) {
                ((g2a) childAt).a.updateColors();
            }
            i2++;
        }
        f2aVar.b();
        try {
            if (getBackground() instanceof cx9) {
                ((cx9) getBackground()).a(fqd.u0(fqd.X5, bqdVar));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void v() {
        z();
        a2a a2aVar = this.M;
        if (a2aVar != null) {
            uy9 uy9Var = ((vx9) a2aVar).a;
            if (this == uy9Var.t4) {
                if (this.L.isEmpty()) {
                    uy9Var.R2();
                } else {
                    if (uy9Var.M3) {
                        return;
                    }
                    uy9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        jn0 jn0Var = this.a;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = s2a.f(this.r.getText());
            }
        }
    }

    public final void x() {
        f2a f2aVar = this.w;
        f2aVar.s();
        f2aVar.requestLayout();
        f2aVar.invalidate();
        A();
        cy9 cy9Var = this.I;
        if (cy9Var == null || this.a == null) {
            return;
        }
        cy9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        hld hldVar = this.J;
        if (hldVar == null || pagetablecell == null) {
            return;
        }
        int b = hldVar.b(pagetablecell);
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
                    hld hldVar2 = this.J;
                    TL_iv.pageTableCell pagetablecell3 = hldVar2.d[min][min2];
                    int i11 = hldVar2.e[min][min2];
                    int i12 = hldVar2.f[min][min2];
                    int min5 = Math.min(hldVar2.b - 1, (hld.o(pagetablecell3) + i11) - 1);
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
        setTranslationZ((!this.L.isEmpty() || this.w.hasFocus()) ? an.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
