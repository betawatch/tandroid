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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class po9 extends rh9 implements tqb, bpb {
    public boolean E;
    public pk9 F;
    public amb G;
    public boolean H;
    public final LinkedHashSet I;
    public mo9 J;
    public final r82 K;
    public final wqb n;
    public final vi9 r;
    public final ll9 s;
    public final ro9 w;
    public final oo9 x;
    public final ArrayList y;

    public po9(Context context, wqb wqbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new r82(this, (byte) 4);
        this.n = wqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        vi9 vi9Var = new vi9(context, wqbVar);
        this.r = vi9Var;
        vi9Var.setAllowNewlines(false);
        vi9Var.setInputType(147457);
        vi9Var.setGravity(49);
        vi9Var.setTextSize(1, Math.max(8, rha.S0 - 2));
        vi9Var.setIncludeFontPadding(false);
        vi9Var.setMinHeight(0);
        vi9Var.setBackground(null);
        vi9Var.setPadding(hm.L(2.0f), hm.L(4.0f), hm.L(2.0f), 0);
        vi9Var.setHint(nd6.M0(2131753950, null));
        vi9Var.setCenterEmptyHint(true);
        vi9Var.setListener(new ha9((Object) this, (byte) 5));
        vi9Var.setDelegate(new y89((Object) this, (byte) 11));
        addView(vi9Var);
        ll9 ll9Var = new ll9(this, context, (byte) 1);
        this.s = ll9Var;
        ll9Var.setClipChildren(false);
        ll9Var.setClipToPadding(false);
        ll9Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        addView(ll9Var, dve.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        ro9 ro9Var = new ro9(context, wqbVar);
        this.w = ro9Var;
        oo9 oo9Var = new oo9(this, context);
        this.x = oo9Var;
        oo9Var.addView(ro9Var);
        ll9Var.addView(oo9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void B() {
        int i = 0;
        while (true) {
            ro9 ro9Var = this.w;
            if (i >= ro9Var.getChildCount()) {
                return;
            }
            View childAt = ro9Var.getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                vi9 vi9Var = so9Var.a;
                vi9Var.setListener(new jo9(this, so9Var));
                vi9Var.setDelegate(new va8((Object) this, (Object) so9Var, (byte) 25));
            }
            i++;
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            pk9 pk9Var = this.F;
            cpb textSelectionHelper = pk9Var != null ? pk9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    mpb mpbVar = (mpb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(mpbVar.getX(), mpbVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // rh9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        amb ambVar = this.G;
        if (ambVar == null || i <= 0 || i - 1 >= ambVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public ro9 getGrid() {
        return this.w;
    }

    public amb getModel() {
        return this.G;
    }

    public ml0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public vi9 getTitleEditText() {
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
                    i = Math.max(i, amb.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            amb ambVar = this.G;
            if (ambVar.b == 0 || (i2 = ambVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = ambVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(amb.f());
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
                        arrayList3.add(amb.f());
                    }
                }
                ambVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[ambVar.b];
                ArrayList arrayList4 = ambVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = ambVar.b(pagetablecell2);
                    int a = ambVar.a(pagetablecell2);
                    int o = amb.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < ambVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = ambVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(amb.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                ambVar.j(identityHashMap, i3);
                ambVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, jpb
    public final void invalidate() {
        super.invalidate();
        ro9 ro9Var = this.w;
        if (ro9Var != null) {
            ro9Var.invalidate();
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
                    i = Math.max(i, amb.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            amb ambVar = this.G;
            int i3 = ambVar.b;
            if (i3 == 0 || ambVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(ambVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(amb.f());
                }
                ambVar.a.rows.add(pagetablerow);
                ambVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[ambVar.c];
                ArrayList arrayList = ambVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = ambVar.b(pagetablecell2);
                    int a = ambVar.a(pagetablecell2);
                    int o = amb.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < ambVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < ambVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(amb.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                ambVar.j(identityHashMap, ambVar.b + i10);
                ambVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        vi9 vi9Var;
        Layout layout;
        if (this.G != null) {
            vi9 vi9Var2 = this.r;
            Layout layout2 = vi9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ko9(this, layout2, vi9Var2.getPaddingLeft() + vi9Var2.getLeft(), vi9Var2.getPaddingTop() + vi9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                ro9 ro9Var = this.w;
                so9 m = ro9Var.m(pagetablecell);
                if (m != null && (layout = (vi9Var = m.a).getLayout()) != null) {
                    ll9 ll9Var = this.s;
                    int left = ll9Var.getLeft();
                    oo9 oo9Var = this.x;
                    arrayList.add(new lo9(layout, vi9Var.getPaddingLeft() + vi9Var.getLeft() + m.getLeft() + ((ro9Var.getLeft() + (oo9Var.getLeft() + left)) - ll9Var.getScrollX()), vi9Var.getPaddingTop() + vi9Var.getTop() + m.getTop() + ro9Var.getTop() + oo9Var.getTop() + ll9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int m(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        amb ambVar = this.G;
        if (ambVar != null && (indexOf = ambVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final vi9 n(int i) {
        so9 m;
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
        ll9 ll9Var = this.s;
        int left = i - ll9Var.getLeft();
        oo9 oo9Var = this.x;
        int left2 = left - oo9Var.getLeft();
        ro9 ro9Var = this.w;
        int scrollX = ll9Var.getScrollX() + (left2 - ro9Var.getLeft());
        int top = ((i2 - ll9Var.getTop()) - oo9Var.getTop()) - ro9Var.getTop();
        for (int i3 = 0; i3 < ro9Var.getChildCount(); i3++) {
            View childAt = ro9Var.getChildAt(i3);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                if (scrollX >= so9Var.getLeft() && scrollX < so9Var.getRight() && top >= so9Var.getTop() && top < so9Var.getBottom()) {
                    return so9Var.b;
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
        int d = x0f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        vi9 vi9Var = this.r;
        int measuredHeight = vi9Var.getMeasuredHeight();
        ml0 ml0Var = this.a;
        int i8 = 0;
        if (ml0Var != null && (i5 = ml0Var.l) > 0) {
            i8 = hm.L(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        vi9Var.layout(hm.L(16.0f) + d, i8, b10.d(16.0f, i9, hm.L(16.0f) + d), i10);
        int L = hm.L(9.0f) + i10;
        ll9 ll9Var = this.s;
        ll9Var.layout(d, L, i9, ll9Var.getMeasuredHeight() + L);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - x0f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (hm.L(16.0f) << 1)), TLObject.FLAG_30);
        vi9 vi9Var = this.r;
        vi9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = vi9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        ll9 ll9Var = this.s;
        ll9Var.measure(makeMeasureSpec2, 0);
        ml0 ml0Var = this.a;
        int L = (ml0Var == null || (i4 = ml0Var.l) <= 0) ? 0 : hm.L(((i4 - 1) << 4) + 10);
        ml0 ml0Var2 = this.a;
        if (ml0Var2 != null && (i3 = ml0Var2.m) > 0) {
            i5 = hm.L(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, ll9Var.getMeasuredHeight() + hm.L(9.0f) + i5 + L + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        ll9 ll9Var = this.s;
        int left = i - ll9Var.getLeft();
        oo9 oo9Var = this.x;
        int left2 = left - oo9Var.getLeft();
        ro9 ro9Var = this.w;
        int scrollX = ll9Var.getScrollX() + (left2 - ro9Var.getLeft());
        int top = ((i2 - ll9Var.getTop()) - oo9Var.getTop()) - ro9Var.getTop();
        amb ambVar = ro9Var.a;
        if (ambVar == null || top < (i3 = ro9Var.f[ambVar.b])) {
            return -1;
        }
        if (top >= hm.L(4.0f) + hm.L(16.0f) + i3) {
            return -1;
        }
        if (ro9Var.u()) {
            int j = ro9Var.j();
            int q = ro9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = ro9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = ro9Var.a();
        if (a2 == null || (a = ro9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = ro9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, ro9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final so9 q(vi9 vi9Var) {
        for (ViewParent parent = vi9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof so9) {
                return (so9) parent;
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
        ll9 ll9Var = this.s;
        int left = i - ll9Var.getLeft();
        oo9 oo9Var = this.x;
        int left2 = left - oo9Var.getLeft();
        ro9 ro9Var = this.w;
        int scrollX = ll9Var.getScrollX() + (left2 - ro9Var.getLeft());
        int top = ((i2 - ll9Var.getTop()) - oo9Var.getTop()) - ro9Var.getTop();
        if (ro9Var.a == null || scrollX < (ro9Var.e[0] - hm.L(16.0f)) - hm.L(4.0f) || scrollX >= ro9Var.e[0]) {
            return -1;
        }
        if (ro9Var.v()) {
            int k = ro9Var.k();
            int r = ro9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = ro9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = ro9Var.a();
        if (a == null || (b = ro9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = ro9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, ro9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        amb ambVar = this.G;
        if (ambVar == null || (i3 = ambVar.b) == 0 || ambVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new d29(this, pagetablecell, (byte) 27));
        }
    }

    public void setCellSelectionListener(mo9 mo9Var) {
        this.J = mo9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            ro9 ro9Var = this.w;
            if (i >= ro9Var.getChildCount()) {
                return;
            }
            View childAt = ro9Var.getChildAt(i);
            if (childAt instanceof so9) {
                ((so9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        amb ambVar = this.G;
        if (ambVar == null || ambVar.g.isEmpty()) {
            return false;
        }
        so9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        vi9 vi9Var = m.a;
        vi9Var.O();
        vi9Var.setSelection(0);
        return true;
    }

    public final boolean u(so9 so9Var, boolean z) {
        int indexOf;
        amb ambVar = this.G;
        if (ambVar == null || (indexOf = ambVar.g.indexOf(so9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        so9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        vi9 vi9Var = m.a;
        vi9Var.O();
        vi9Var.setSelection(vi9Var.length());
        return true;
    }

    @Override // tqb
    public final void updateColors() {
        ro9 ro9Var;
        vi9 vi9Var = this.r;
        vi9Var.updateColors();
        int i = brb.G6;
        wqb wqbVar = this.n;
        int v0 = brb.v0(i, wqbVar);
        vi9Var.setTextColor(v0);
        vi9Var.setHintTextColor(brb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            ro9Var = this.w;
            if (i2 >= ro9Var.getChildCount()) {
                break;
            }
            View childAt = ro9Var.getChildAt(i2);
            if (childAt instanceof so9) {
                ((so9) childAt).a.updateColors();
            }
            i2++;
        }
        ro9Var.b();
        try {
            if (getBackground() instanceof nj9) {
                ((nj9) getBackground()).a(brb.v0(brb.d6, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v() {
        z();
        mo9 mo9Var = this.J;
        if (mo9Var != null) {
            hl9 hl9Var = ((gk9) mo9Var).a;
            if (this == hl9Var.q4) {
                if (this.I.isEmpty()) {
                    hl9Var.K2();
                } else {
                    if (hl9Var.J3) {
                        return;
                    }
                    hl9Var.J4(this);
                }
            }
        }
    }

    public final void w() {
        ml0 ml0Var = this.a;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = ep9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        ro9 ro9Var = this.w;
        ro9Var.s();
        ro9Var.requestLayout();
        ro9Var.invalidate();
        B();
        pk9 pk9Var = this.F;
        if (pk9Var == null || this.a == null) {
            return;
        }
        pk9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        amb ambVar = this.G;
        if (ambVar == null || pagetablecell == null) {
            return;
        }
        int b = ambVar.b(pagetablecell);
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
                    amb ambVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = ambVar2.d[min][min2];
                    int i11 = ambVar2.e[min][min2];
                    int i12 = ambVar2.f[min][min2];
                    int min5 = Math.min(ambVar2.b - 1, (amb.o(pagetablecell3) + i11) - 1);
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
        setTranslationZ((!this.I.isEmpty() || this.w.hasFocus()) ? hm.L(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
