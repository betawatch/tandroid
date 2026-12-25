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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class i2a extends lv9 implements w6c, e5c {
    public boolean H;
    public hy9 I;
    public f2c J;
    public boolean K;
    public final LinkedHashSet L;
    public f2a M;
    public final ib2 N;
    public final z6c n;
    public final pw9 r;
    public final ez9 s;
    public final k2a w;
    public final h2a x;
    public final ArrayList y;

    public i2a(Context context, z6c z6cVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new ib2(this, (byte) 4);
        this.n = z6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        pw9 pw9Var = new pw9(context, z6cVar);
        this.r = pw9Var;
        pw9Var.setAllowNewlines(false);
        pw9Var.setInputType(147457);
        pw9Var.setGravity(49);
        pw9Var.setTextSize(1, Math.max(8, xwa.S0 - 2));
        pw9Var.setIncludeFontPadding(false);
        pw9Var.setMinHeight(0);
        pw9Var.setBackground(null);
        pw9Var.setPadding(cn.M(2.0f), cn.M(4.0f), cn.M(2.0f), 0);
        pw9Var.setHint(uo6.M0(2131753942, null));
        pw9Var.setCenterEmptyHint(true);
        pw9Var.setListener(new ef9(this, (byte) 8));
        pw9Var.setDelegate(new zj9((Object) this, (byte) 12));
        addView(pw9Var);
        ez9 ez9Var = new ez9(this, context, (byte) 1);
        this.s = ez9Var;
        ez9Var.setClipChildren(false);
        ez9Var.setClipToPadding(false);
        ez9Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(ez9Var, eff.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        k2a k2aVar = new k2a(context, z6cVar);
        this.w = k2aVar;
        h2a h2aVar = new h2a(this, context);
        this.x = h2aVar;
        h2aVar.addView(k2aVar);
        ez9Var.addView(h2aVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            k2a k2aVar = this.w;
            if (i >= k2aVar.getChildCount()) {
                return;
            }
            View childAt = k2aVar.getChildAt(i);
            if (childAt instanceof l2a) {
                l2a l2aVar = (l2a) childAt;
                pw9 pw9Var = l2aVar.a;
                pw9Var.setListener(new c2a(this, l2aVar));
                pw9Var.setDelegate(new nk8((Object) this, (Object) l2aVar, (byte) 28));
            }
            i++;
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.J != null) {
            hy9 hy9Var = this.I;
            f5c textSelectionHelper = hy9Var != null ? hy9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                g(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    p5c p5cVar = (p5c) arrayList.get(i);
                    canvas.save();
                    canvas.translate(p5cVar.getX(), p5cVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // lv9
    public final void e(int i) {
        requestLayout();
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        pw9 pw9Var;
        Layout layout;
        if (this.J != null) {
            pw9 pw9Var2 = this.r;
            Layout layout2 = pw9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new d2a(this, layout2, pw9Var2.getPaddingLeft() + pw9Var2.getLeft(), pw9Var2.getPaddingTop() + pw9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.J.g.get(i);
                k2a k2aVar = this.w;
                l2a m = k2aVar.m(pagetablecell);
                if (m != null && (layout = (pw9Var = m.a).getLayout()) != null) {
                    ez9 ez9Var = this.s;
                    int left = ez9Var.getLeft();
                    h2a h2aVar = this.x;
                    arrayList.add(new e2a(layout, pw9Var.getPaddingLeft() + pw9Var.getLeft() + m.getLeft() + ((k2aVar.getLeft() + (h2aVar.getLeft() + left)) - ez9Var.getScrollX()), pw9Var.getPaddingTop() + pw9Var.getTop() + m.getTop() + k2aVar.getTop() + h2aVar.getTop() + ez9Var.getTop(), this.J.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public k2a getGrid() {
        return this.w;
    }

    public f2c getModel() {
        return this.J;
    }

    public mn0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.L;
    }

    public pw9 getTitleEditText() {
        return this.r;
    }

    public final TL_iv.pageTableCell h(int i) {
        int i2;
        f2c f2cVar = this.J;
        if (f2cVar == null || i <= 0 || i - 1 >= f2cVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.J.g.get(i2);
    }

    @Override // android.view.View, m5c
    public final void invalidate() {
        super.invalidate();
        k2a k2aVar = this.w;
        if (k2aVar != null) {
            k2aVar.invalidate();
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
                    i = Math.max(i, f2c.n(pagetablecell) + this.J.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            f2c f2cVar = this.J;
            if (f2cVar.b == 0 || (i2 = f2cVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = f2cVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(f2c.f());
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
                        arrayList3.add(f2c.f());
                    }
                }
                f2cVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[f2cVar.b];
                ArrayList arrayList4 = f2cVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = f2cVar.b(pagetablecell2);
                    int a = f2cVar.a(pagetablecell2);
                    int o = f2c.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < f2cVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = f2cVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(f2c.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                f2cVar.j(identityHashMap, i3);
                f2cVar.i();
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
                    i = Math.max(i, f2c.o(pagetablecell) + this.J.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            f2c f2cVar = this.J;
            int i3 = f2cVar.b;
            if (i3 == 0 || f2cVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(f2cVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(f2c.f());
                }
                f2cVar.a.rows.add(pagetablerow);
                f2cVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[f2cVar.c];
                ArrayList arrayList = f2cVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = f2cVar.b(pagetablecell2);
                    int a = f2cVar.a(pagetablecell2);
                    int o = f2c.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < f2cVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < f2cVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(f2c.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                f2cVar.j(identityHashMap, f2cVar.b + i10);
                f2cVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        f2c f2cVar = this.J;
        if (f2cVar != null && (indexOf = f2cVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final pw9 m(int i) {
        l2a m;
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
        ez9 ez9Var = this.s;
        int left = i - ez9Var.getLeft();
        h2a h2aVar = this.x;
        int left2 = left - h2aVar.getLeft();
        k2a k2aVar = this.w;
        int scrollX = ez9Var.getScrollX() + (left2 - k2aVar.getLeft());
        int top = ((i2 - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
        for (int i3 = 0; i3 < k2aVar.getChildCount(); i3++) {
            View childAt = k2aVar.getChildAt(i3);
            if (childAt instanceof l2a) {
                l2a l2aVar = (l2a) childAt;
                if (scrollX >= l2aVar.getLeft() && scrollX < l2aVar.getRight() && top >= l2aVar.getTop() && top < l2aVar.getBottom()) {
                    return l2aVar.b;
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
        int d = clf.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        pw9 pw9Var = this.r;
        int measuredHeight = pw9Var.getMeasuredHeight();
        mn0 mn0Var = this.a;
        int i8 = 0;
        if (mn0Var != null && (i5 = mn0Var.l) > 0) {
            i8 = cn.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        pw9Var.layout(cn.M(16.0f) + d, i8, y50.d(16.0f, i9, cn.M(16.0f) + d), i10);
        int M = cn.M(9.0f) + i10;
        ez9 ez9Var = this.s;
        ez9Var.layout(d, M, i9, ez9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - clf.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (cn.M(16.0f) << 1)), TLObject.FLAG_30);
        pw9 pw9Var = this.r;
        pw9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = pw9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        ez9 ez9Var = this.s;
        ez9Var.measure(makeMeasureSpec2, 0);
        mn0 mn0Var = this.a;
        int M = (mn0Var == null || (i4 = mn0Var.l) <= 0) ? 0 : cn.M(((i4 - 1) << 4) + 10);
        mn0 mn0Var2 = this.a;
        if (mn0Var2 != null && (i3 = mn0Var2.m) > 0) {
            i5 = cn.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, ez9Var.getMeasuredHeight() + cn.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J == null) {
            return -1;
        }
        ez9 ez9Var = this.s;
        int left = i - ez9Var.getLeft();
        h2a h2aVar = this.x;
        int left2 = left - h2aVar.getLeft();
        k2a k2aVar = this.w;
        int scrollX = ez9Var.getScrollX() + (left2 - k2aVar.getLeft());
        int top = ((i2 - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
        f2c f2cVar = k2aVar.a;
        if (f2cVar == null || top < (i3 = k2aVar.f[f2cVar.b])) {
            return -1;
        }
        if (top >= cn.M(4.0f) + cn.M(16.0f) + i3) {
            return -1;
        }
        if (k2aVar.u()) {
            int j = k2aVar.j();
            int q = k2aVar.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = k2aVar.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = k2aVar.a();
        if (a2 == null || (a = k2aVar.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = k2aVar.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, k2aVar.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final l2a q(pw9 pw9Var) {
        for (ViewParent parent = pw9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof l2a) {
                return (l2a) parent;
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
        ez9 ez9Var = this.s;
        int left = i - ez9Var.getLeft();
        h2a h2aVar = this.x;
        int left2 = left - h2aVar.getLeft();
        k2a k2aVar = this.w;
        int scrollX = ez9Var.getScrollX() + (left2 - k2aVar.getLeft());
        int top = ((i2 - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
        if (k2aVar.a == null || scrollX < (k2aVar.e[0] - cn.M(16.0f)) - cn.M(4.0f) || scrollX >= k2aVar.e[0]) {
            return -1;
        }
        if (k2aVar.v()) {
            int k = k2aVar.k();
            int r = k2aVar.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = k2aVar.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = k2aVar.a();
        if (a == null || (b = k2aVar.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = k2aVar.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, k2aVar.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        f2c f2cVar = this.J;
        if (f2cVar == null || (i3 = f2cVar.b) == 0 || f2cVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
        if (pagetablecell != null) {
            post(new qy9(this, pagetablecell, (byte) 3));
        }
    }

    public void setCellSelectionListener(f2a f2aVar) {
        this.M = f2aVar;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            k2a k2aVar = this.w;
            if (i >= k2aVar.getChildCount()) {
                return;
            }
            View childAt = k2aVar.getChildAt(i);
            if (childAt instanceof l2a) {
                ((l2a) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        f2c f2cVar = this.J;
        if (f2cVar == null || f2cVar.g.isEmpty()) {
            return false;
        }
        l2a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        pw9 pw9Var = m.a;
        pw9Var.P();
        pw9Var.setSelection(0);
        return true;
    }

    public final boolean u(l2a l2aVar, boolean z) {
        int indexOf;
        f2c f2cVar = this.J;
        if (f2cVar == null || (indexOf = f2cVar.g.indexOf(l2aVar.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.J.g.size()) {
            return false;
        }
        l2a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(i));
        if (m == null) {
            return false;
        }
        pw9 pw9Var = m.a;
        pw9Var.P();
        pw9Var.setSelection(pw9Var.length());
        return true;
    }

    @Override // w6c
    public final void updateColors() {
        k2a k2aVar;
        pw9 pw9Var = this.r;
        pw9Var.updateColors();
        int i = d7c.A6;
        z6c z6cVar = this.n;
        int u0 = d7c.u0(i, z6cVar);
        pw9Var.setTextColor(u0);
        pw9Var.setHintTextColor(d7c.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            k2aVar = this.w;
            if (i2 >= k2aVar.getChildCount()) {
                break;
            }
            View childAt = k2aVar.getChildAt(i2);
            if (childAt instanceof l2a) {
                ((l2a) childAt).a.updateColors();
            }
            i2++;
        }
        k2aVar.b();
        try {
            if (getBackground() instanceof hx9) {
                ((hx9) getBackground()).a(d7c.u0(d7c.X5, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v() {
        z();
        f2a f2aVar = this.M;
        if (f2aVar != null) {
            az9 az9Var = ((ay9) f2aVar).a;
            if (this == az9Var.t4) {
                if (this.L.isEmpty()) {
                    az9Var.R2();
                } else {
                    if (az9Var.M3) {
                        return;
                    }
                    az9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = x2a.f(this.r.getText());
            }
        }
    }

    public final void x() {
        k2a k2aVar = this.w;
        k2aVar.s();
        k2aVar.requestLayout();
        k2aVar.invalidate();
        A();
        hy9 hy9Var = this.I;
        if (hy9Var == null || this.a == null) {
            return;
        }
        hy9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        f2c f2cVar = this.J;
        if (f2cVar == null || pagetablecell == null) {
            return;
        }
        int b = f2cVar.b(pagetablecell);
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
                    f2c f2cVar2 = this.J;
                    TL_iv.pageTableCell pagetablecell3 = f2cVar2.d[min][min2];
                    int i11 = f2cVar2.e[min][min2];
                    int i12 = f2cVar2.f[min][min2];
                    int min5 = Math.min(f2cVar2.b - 1, (f2c.o(pagetablecell3) + i11) - 1);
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
