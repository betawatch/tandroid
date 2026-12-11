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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kt9 extends mm9 implements bwb, kub {
    public boolean E;
    public jp9 F;
    public krb G;
    public boolean H;
    public final LinkedHashSet I;
    public ht9 J;
    public final k92 K;
    public final ewb n;
    public final pn9 r;
    public final gq9 s;
    public final mt9 w;
    public final jt9 x;
    public final ArrayList y;

    public kt9(Context context, ewb ewbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new k92(this, (byte) 4);
        this.n = ewbVar;
        setClipChildren(false);
        setClipToPadding(false);
        pn9 pn9Var = new pn9(context, ewbVar);
        this.r = pn9Var;
        pn9Var.setAllowNewlines(false);
        pn9Var.setInputType(147457);
        pn9Var.setGravity(49);
        pn9Var.setTextSize(1, Math.max(8, uma.R0 - 2));
        pn9Var.setIncludeFontPadding(false);
        pn9Var.setMinHeight(0);
        pn9Var.setBackground(null);
        pn9Var.setPadding(am.M(2.0f), am.M(4.0f), am.M(2.0f), 0);
        pn9Var.setHint(jh6.M0(2131753974, null));
        pn9Var.setCenterEmptyHint(true);
        pn9Var.setListener(new tf8(this, (byte) 15));
        pn9Var.setDelegate(new hj9(this, (byte) 9));
        addView(pn9Var);
        gq9 gq9Var = new gq9(this, context, (byte) 1);
        this.s = gq9Var;
        gq9Var.setClipChildren(false);
        gq9Var.setClipToPadding(false);
        gq9Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        addView(gq9Var, b1f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        mt9 mt9Var = new mt9(context, ewbVar);
        this.w = mt9Var;
        jt9 jt9Var = new jt9(this, context);
        this.x = jt9Var;
        jt9Var.addView(mt9Var);
        gq9Var.addView(jt9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            mt9 mt9Var = this.w;
            if (i >= mt9Var.getChildCount()) {
                return;
            }
            View childAt = mt9Var.getChildAt(i);
            if (childAt instanceof nt9) {
                nt9 nt9Var = (nt9) childAt;
                pn9 pn9Var = nt9Var.a;
                pn9Var.setListener(new et9(this, nt9Var));
                pn9Var.setDelegate(new ld8((Object) this, (Object) nt9Var, (byte) 25));
            }
            i++;
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            jp9 jp9Var = this.F;
            lub textSelectionHelper = jp9Var != null ? jp9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    vub vubVar = (vub) arrayList.get(i);
                    canvas.save();
                    canvas.translate(vubVar.getX(), vubVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // mm9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        krb krbVar = this.G;
        if (krbVar == null || i <= 0 || i - 1 >= krbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public mt9 getGrid() {
        return this.w;
    }

    public krb getModel() {
        return this.G;
    }

    public wl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public pn9 getTitleEditText() {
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
                    i = Math.max(i, krb.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            krb krbVar = this.G;
            if (krbVar.b == 0 || (i2 = krbVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = krbVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(krb.f());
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
                        arrayList3.add(krb.f());
                    }
                }
                krbVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[krbVar.b];
                ArrayList arrayList4 = krbVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = krbVar.b(pagetablecell2);
                    int a = krbVar.a(pagetablecell2);
                    int o = krb.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < krbVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = krbVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(krb.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                krbVar.j(identityHashMap, i3);
                krbVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, sub
    public final void invalidate() {
        super.invalidate();
        mt9 mt9Var = this.w;
        if (mt9Var != null) {
            mt9Var.invalidate();
        }
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        pn9 pn9Var;
        Layout layout;
        if (this.G != null) {
            pn9 pn9Var2 = this.r;
            Layout layout2 = pn9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ft9(this, layout2, pn9Var2.getPaddingLeft() + pn9Var2.getLeft(), pn9Var2.getPaddingTop() + pn9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                mt9 mt9Var = this.w;
                nt9 m = mt9Var.m(pagetablecell);
                if (m != null && (layout = (pn9Var = m.a).getLayout()) != null) {
                    gq9 gq9Var = this.s;
                    int left = gq9Var.getLeft();
                    jt9 jt9Var = this.x;
                    arrayList.add(new gt9(layout, pn9Var.getPaddingLeft() + pn9Var.getLeft() + m.getLeft() + ((mt9Var.getLeft() + (jt9Var.getLeft() + left)) - gq9Var.getScrollX()), pn9Var.getPaddingTop() + pn9Var.getTop() + m.getTop() + mt9Var.getTop() + jt9Var.getTop() + gq9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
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
                    i = Math.max(i, krb.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            krb krbVar = this.G;
            int i3 = krbVar.b;
            if (i3 == 0 || krbVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(krbVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(krb.f());
                }
                krbVar.a.rows.add(pagetablerow);
                krbVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[krbVar.c];
                ArrayList arrayList = krbVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = krbVar.b(pagetablecell2);
                    int a = krbVar.a(pagetablecell2);
                    int o = krb.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < krbVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < krbVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(krb.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                krbVar.j(identityHashMap, krbVar.b + i10);
                krbVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        krb krbVar = this.G;
        if (krbVar != null && (indexOf = krbVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final pn9 n(int i) {
        nt9 m;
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
        gq9 gq9Var = this.s;
        int left = i - gq9Var.getLeft();
        jt9 jt9Var = this.x;
        int left2 = left - jt9Var.getLeft();
        mt9 mt9Var = this.w;
        int scrollX = gq9Var.getScrollX() + (left2 - mt9Var.getLeft());
        int top = ((i2 - gq9Var.getTop()) - jt9Var.getTop()) - mt9Var.getTop();
        for (int i3 = 0; i3 < mt9Var.getChildCount(); i3++) {
            View childAt = mt9Var.getChildAt(i3);
            if (childAt instanceof nt9) {
                nt9 nt9Var = (nt9) childAt;
                if (scrollX >= nt9Var.getLeft() && scrollX < nt9Var.getRight() && top >= nt9Var.getTop() && top < nt9Var.getBottom()) {
                    return nt9Var.b;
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
        int d = x6f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        pn9 pn9Var = this.r;
        int measuredHeight = pn9Var.getMeasuredHeight();
        wl0 wl0Var = this.a;
        int i8 = 0;
        if (wl0Var != null && (i5 = wl0Var.l) > 0) {
            i8 = am.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        pn9Var.layout(am.M(16.0f) + d, i8, j10.d(16.0f, i9, am.M(16.0f) + d), i10);
        int M = am.M(9.0f) + i10;
        gq9 gq9Var = this.s;
        gq9Var.layout(d, M, i9, gq9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - x6f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (am.M(16.0f) << 1)), TLObject.FLAG_30);
        pn9 pn9Var = this.r;
        pn9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = pn9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        gq9 gq9Var = this.s;
        gq9Var.measure(makeMeasureSpec2, 0);
        wl0 wl0Var = this.a;
        int M = (wl0Var == null || (i4 = wl0Var.l) <= 0) ? 0 : am.M(((i4 - 1) << 4) + 10);
        wl0 wl0Var2 = this.a;
        if (wl0Var2 != null && (i3 = wl0Var2.m) > 0) {
            i5 = am.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, gq9Var.getMeasuredHeight() + am.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        gq9 gq9Var = this.s;
        int left = i - gq9Var.getLeft();
        jt9 jt9Var = this.x;
        int left2 = left - jt9Var.getLeft();
        mt9 mt9Var = this.w;
        int scrollX = gq9Var.getScrollX() + (left2 - mt9Var.getLeft());
        int top = ((i2 - gq9Var.getTop()) - jt9Var.getTop()) - mt9Var.getTop();
        krb krbVar = mt9Var.a;
        if (krbVar == null || top < (i3 = mt9Var.f[krbVar.b])) {
            return -1;
        }
        if (top >= am.M(4.0f) + am.M(16.0f) + i3) {
            return -1;
        }
        if (mt9Var.u()) {
            int j = mt9Var.j();
            int q = mt9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = mt9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = mt9Var.a();
        if (a2 == null || (a = mt9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = mt9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, mt9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final nt9 q(pn9 pn9Var) {
        for (ViewParent parent = pn9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof nt9) {
                return (nt9) parent;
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
        gq9 gq9Var = this.s;
        int left = i - gq9Var.getLeft();
        jt9 jt9Var = this.x;
        int left2 = left - jt9Var.getLeft();
        mt9 mt9Var = this.w;
        int scrollX = gq9Var.getScrollX() + (left2 - mt9Var.getLeft());
        int top = ((i2 - gq9Var.getTop()) - jt9Var.getTop()) - mt9Var.getTop();
        if (mt9Var.a == null || scrollX < (mt9Var.e[0] - am.M(16.0f)) - am.M(4.0f) || scrollX >= mt9Var.e[0]) {
            return -1;
        }
        if (mt9Var.v()) {
            int k = mt9Var.k();
            int r = mt9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = mt9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = mt9Var.a();
        if (a == null || (b = mt9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = mt9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, mt9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        krb krbVar = this.G;
        if (krbVar == null || (i3 = krbVar.b) == 0 || krbVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new yi9(this, pagetablecell, (byte) 19));
        }
    }

    public void setCellSelectionListener(ht9 ht9Var) {
        this.J = ht9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            mt9 mt9Var = this.w;
            if (i >= mt9Var.getChildCount()) {
                return;
            }
            View childAt = mt9Var.getChildAt(i);
            if (childAt instanceof nt9) {
                ((nt9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        krb krbVar = this.G;
        if (krbVar == null || krbVar.g.isEmpty()) {
            return false;
        }
        nt9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        pn9 pn9Var = m.a;
        pn9Var.P();
        pn9Var.setSelection(0);
        return true;
    }

    public final boolean u(nt9 nt9Var, boolean z) {
        int indexOf;
        krb krbVar = this.G;
        if (krbVar == null || (indexOf = krbVar.g.indexOf(nt9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        nt9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        pn9 pn9Var = m.a;
        pn9Var.P();
        pn9Var.setSelection(pn9Var.length());
        return true;
    }

    @Override // bwb
    public final void updateColors() {
        mt9 mt9Var;
        pn9 pn9Var = this.r;
        pn9Var.updateColors();
        int i = jwb.G6;
        ewb ewbVar = this.n;
        int w0 = jwb.w0(i, ewbVar);
        pn9Var.setTextColor(w0);
        pn9Var.setHintTextColor(jwb.r1(0.35f, w0));
        int i2 = 0;
        while (true) {
            mt9Var = this.w;
            if (i2 >= mt9Var.getChildCount()) {
                break;
            }
            View childAt = mt9Var.getChildAt(i2);
            if (childAt instanceof nt9) {
                ((nt9) childAt).a.updateColors();
            }
            i2++;
        }
        mt9Var.b();
        try {
            if (getBackground() instanceof ho9) {
                ((ho9) getBackground()).a(jwb.w0(jwb.d6, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v() {
        z();
        ht9 ht9Var = this.J;
        if (ht9Var != null) {
            cq9 cq9Var = ((ap9) ht9Var).a;
            if (this == cq9Var.r4) {
                if (this.I.isEmpty()) {
                    cq9Var.P2();
                } else {
                    if (cq9Var.K3) {
                        return;
                    }
                    cq9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = zt9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        mt9 mt9Var = this.w;
        mt9Var.s();
        mt9Var.requestLayout();
        mt9Var.invalidate();
        A();
        jp9 jp9Var = this.F;
        if (jp9Var == null || this.a == null) {
            return;
        }
        jp9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        krb krbVar = this.G;
        if (krbVar == null || pagetablecell == null) {
            return;
        }
        int b = krbVar.b(pagetablecell);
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
                    krb krbVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = krbVar2.d[min][min2];
                    int i11 = krbVar2.e[min][min2];
                    int i12 = krbVar2.f[min][min2];
                    int min5 = Math.min(krbVar2.b - 1, (krb.o(pagetablecell3) + i11) - 1);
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
        setTranslationZ((!this.I.isEmpty() || this.w.hasFocus()) ? am.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
