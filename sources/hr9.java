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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hr9 extends kk9 implements ptb, yrb {
    public boolean E;
    public gn9 F;
    public xob G;
    public boolean H;
    public final LinkedHashSet I;
    public er9 J;
    public final d92 K;
    public final stb n;
    public final nl9 r;
    public final co9 s;
    public final jr9 w;
    public final gr9 x;
    public final ArrayList y;

    public hr9(Context context, stb stbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new d92(this, (byte) 4);
        this.n = stbVar;
        setClipChildren(false);
        setClipToPadding(false);
        nl9 nl9Var = new nl9(context, stbVar);
        this.r = nl9Var;
        nl9Var.setAllowNewlines(false);
        nl9Var.setInputType(147457);
        nl9Var.setGravity(49);
        nl9Var.setTextSize(1, Math.max(8, mka.R0 - 2));
        nl9Var.setIncludeFontPadding(false);
        nl9Var.setMinHeight(0);
        nl9Var.setBackground(null);
        nl9Var.setPadding(ol.M(2.0f), ol.M(4.0f), ol.M(2.0f), 0);
        nl9Var.setHint(pf6.M0(2131753974, null));
        nl9Var.setCenterEmptyHint(true);
        nl9Var.setListener(new gw8((Object) this, (byte) 9));
        nl9Var.setDelegate(new jk9(this, (byte) 8));
        addView(nl9Var);
        co9 co9Var = new co9(this, context, (byte) 1);
        this.s = co9Var;
        co9Var.setClipChildren(false);
        co9Var.setClipToPadding(false);
        co9Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        addView(co9Var, tye.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        jr9 jr9Var = new jr9(context, stbVar);
        this.w = jr9Var;
        gr9 gr9Var = new gr9(this, context);
        this.x = gr9Var;
        gr9Var.addView(jr9Var);
        co9Var.addView(gr9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            jr9 jr9Var = this.w;
            if (i >= jr9Var.getChildCount()) {
                return;
            }
            View childAt = jr9Var.getChildAt(i);
            if (childAt instanceof kr9) {
                kr9 kr9Var = (kr9) childAt;
                nl9 nl9Var = kr9Var.a;
                nl9Var.setListener(new br9(this, kr9Var));
                nl9Var.setDelegate(new md8((Object) this, (Object) kr9Var, (byte) 25));
            }
            i++;
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            gn9 gn9Var = this.F;
            zrb textSelectionHelper = gn9Var != null ? gn9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    jsb jsbVar = (jsb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(jsbVar.getX(), jsbVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // kk9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        xob xobVar = this.G;
        if (xobVar == null || i <= 0 || i - 1 >= xobVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public jr9 getGrid() {
        return this.w;
    }

    public xob getModel() {
        return this.G;
    }

    public jl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public nl9 getTitleEditText() {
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
                    i = Math.max(i, xob.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            xob xobVar = this.G;
            if (xobVar.b == 0 || (i2 = xobVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = xobVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(xob.f());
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
                        arrayList3.add(xob.f());
                    }
                }
                xobVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[xobVar.b];
                ArrayList arrayList4 = xobVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = xobVar.b(pagetablecell2);
                    int a = xobVar.a(pagetablecell2);
                    int o = xob.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < xobVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = xobVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(xob.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                xobVar.j(identityHashMap, i3);
                xobVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, gsb
    public final void invalidate() {
        super.invalidate();
        jr9 jr9Var = this.w;
        if (jr9Var != null) {
            jr9Var.invalidate();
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
                    i = Math.max(i, xob.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            xob xobVar = this.G;
            int i3 = xobVar.b;
            if (i3 == 0 || xobVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(xobVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(xob.f());
                }
                xobVar.a.rows.add(pagetablerow);
                xobVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[xobVar.c];
                ArrayList arrayList = xobVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = xobVar.b(pagetablecell2);
                    int a = xobVar.a(pagetablecell2);
                    int o = xob.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < xobVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < xobVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(xob.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                xobVar.j(identityHashMap, xobVar.b + i10);
                xobVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nl9 nl9Var;
        Layout layout;
        if (this.G != null) {
            nl9 nl9Var2 = this.r;
            Layout layout2 = nl9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new cr9(this, layout2, nl9Var2.getPaddingLeft() + nl9Var2.getLeft(), nl9Var2.getPaddingTop() + nl9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                jr9 jr9Var = this.w;
                kr9 m = jr9Var.m(pagetablecell);
                if (m != null && (layout = (nl9Var = m.a).getLayout()) != null) {
                    co9 co9Var = this.s;
                    int left = co9Var.getLeft();
                    gr9 gr9Var = this.x;
                    arrayList.add(new dr9(layout, nl9Var.getPaddingLeft() + nl9Var.getLeft() + m.getLeft() + ((jr9Var.getLeft() + (gr9Var.getLeft() + left)) - co9Var.getScrollX()), nl9Var.getPaddingTop() + nl9Var.getTop() + m.getTop() + jr9Var.getTop() + gr9Var.getTop() + co9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        xob xobVar = this.G;
        if (xobVar != null && (indexOf = xobVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final nl9 n(int i) {
        kr9 m;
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
        co9 co9Var = this.s;
        int left = i - co9Var.getLeft();
        gr9 gr9Var = this.x;
        int left2 = left - gr9Var.getLeft();
        jr9 jr9Var = this.w;
        int scrollX = co9Var.getScrollX() + (left2 - jr9Var.getLeft());
        int top = ((i2 - co9Var.getTop()) - gr9Var.getTop()) - jr9Var.getTop();
        for (int i3 = 0; i3 < jr9Var.getChildCount(); i3++) {
            View childAt = jr9Var.getChildAt(i3);
            if (childAt instanceof kr9) {
                kr9 kr9Var = (kr9) childAt;
                if (scrollX >= kr9Var.getLeft() && scrollX < kr9Var.getRight() && top >= kr9Var.getTop() && top < kr9Var.getBottom()) {
                    return kr9Var.b;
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
        int d = l4f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        nl9 nl9Var = this.r;
        int measuredHeight = nl9Var.getMeasuredHeight();
        jl0 jl0Var = this.a;
        int i8 = 0;
        if (jl0Var != null && (i5 = jl0Var.l) > 0) {
            i8 = ol.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        nl9Var.layout(ol.M(16.0f) + d, i8, z00.d(16.0f, i9, ol.M(16.0f) + d), i10);
        int M = ol.M(9.0f) + i10;
        co9 co9Var = this.s;
        co9Var.layout(d, M, i9, co9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - l4f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (ol.M(16.0f) << 1)), TLObject.FLAG_30);
        nl9 nl9Var = this.r;
        nl9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = nl9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        co9 co9Var = this.s;
        co9Var.measure(makeMeasureSpec2, 0);
        jl0 jl0Var = this.a;
        int M = (jl0Var == null || (i4 = jl0Var.l) <= 0) ? 0 : ol.M(((i4 - 1) << 4) + 10);
        jl0 jl0Var2 = this.a;
        if (jl0Var2 != null && (i3 = jl0Var2.m) > 0) {
            i5 = ol.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, co9Var.getMeasuredHeight() + ol.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        co9 co9Var = this.s;
        int left = i - co9Var.getLeft();
        gr9 gr9Var = this.x;
        int left2 = left - gr9Var.getLeft();
        jr9 jr9Var = this.w;
        int scrollX = co9Var.getScrollX() + (left2 - jr9Var.getLeft());
        int top = ((i2 - co9Var.getTop()) - gr9Var.getTop()) - jr9Var.getTop();
        xob xobVar = jr9Var.a;
        if (xobVar == null || top < (i3 = jr9Var.f[xobVar.b])) {
            return -1;
        }
        if (top >= ol.M(4.0f) + ol.M(16.0f) + i3) {
            return -1;
        }
        if (jr9Var.u()) {
            int j = jr9Var.j();
            int q = jr9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = jr9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = jr9Var.a();
        if (a2 == null || (a = jr9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = jr9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, jr9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final kr9 q(nl9 nl9Var) {
        for (ViewParent parent = nl9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof kr9) {
                return (kr9) parent;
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
        co9 co9Var = this.s;
        int left = i - co9Var.getLeft();
        gr9 gr9Var = this.x;
        int left2 = left - gr9Var.getLeft();
        jr9 jr9Var = this.w;
        int scrollX = co9Var.getScrollX() + (left2 - jr9Var.getLeft());
        int top = ((i2 - co9Var.getTop()) - gr9Var.getTop()) - jr9Var.getTop();
        if (jr9Var.a == null || scrollX < (jr9Var.e[0] - ol.M(16.0f)) - ol.M(4.0f) || scrollX >= jr9Var.e[0]) {
            return -1;
        }
        if (jr9Var.v()) {
            int k = jr9Var.k();
            int r = jr9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = jr9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = jr9Var.a();
        if (a == null || (b = jr9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = jr9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, jr9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        xob xobVar = this.G;
        if (xobVar == null || (i3 = xobVar.b) == 0 || xobVar.c == 0) {
            return;
        }
        byte b = 1;
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new ap9(this, pagetablecell, b));
        }
    }

    public void setCellSelectionListener(er9 er9Var) {
        this.J = er9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            jr9 jr9Var = this.w;
            if (i >= jr9Var.getChildCount()) {
                return;
            }
            View childAt = jr9Var.getChildAt(i);
            if (childAt instanceof kr9) {
                ((kr9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        xob xobVar = this.G;
        if (xobVar == null || xobVar.g.isEmpty()) {
            return false;
        }
        kr9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        nl9 nl9Var = m.a;
        nl9Var.P();
        nl9Var.setSelection(0);
        return true;
    }

    public final boolean u(kr9 kr9Var, boolean z) {
        int indexOf;
        xob xobVar = this.G;
        if (xobVar == null || (indexOf = xobVar.g.indexOf(kr9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        kr9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        nl9 nl9Var = m.a;
        nl9Var.P();
        nl9Var.setSelection(nl9Var.length());
        return true;
    }

    @Override // ptb
    public final void updateColors() {
        jr9 jr9Var;
        nl9 nl9Var = this.r;
        nl9Var.updateColors();
        int i = xtb.G6;
        stb stbVar = this.n;
        int v0 = xtb.v0(i, stbVar);
        nl9Var.setTextColor(v0);
        nl9Var.setHintTextColor(xtb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            jr9Var = this.w;
            if (i2 >= jr9Var.getChildCount()) {
                break;
            }
            View childAt = jr9Var.getChildAt(i2);
            if (childAt instanceof kr9) {
                ((kr9) childAt).a.updateColors();
            }
            i2++;
        }
        jr9Var.b();
        try {
            if (getBackground() instanceof em9) {
                ((em9) getBackground()).a(xtb.v0(xtb.d6, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v() {
        z();
        er9 er9Var = this.J;
        if (er9Var != null) {
            yn9 yn9Var = ((xm9) er9Var).a;
            if (this == yn9Var.q4) {
                if (this.I.isEmpty()) {
                    yn9Var.P2();
                } else {
                    if (yn9Var.J3) {
                        return;
                    }
                    yn9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        jl0 jl0Var = this.a;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = wr9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        jr9 jr9Var = this.w;
        jr9Var.s();
        jr9Var.requestLayout();
        jr9Var.invalidate();
        A();
        gn9 gn9Var = this.F;
        if (gn9Var == null || this.a == null) {
            return;
        }
        gn9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        xob xobVar = this.G;
        if (xobVar == null || pagetablecell == null) {
            return;
        }
        int b = xobVar.b(pagetablecell);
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
                    xob xobVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = xobVar2.d[min][min2];
                    int i11 = xobVar2.e[min][min2];
                    int i12 = xobVar2.f[min][min2];
                    int min5 = Math.min(xobVar2.b - 1, (xob.o(pagetablecell3) + i11) - 1);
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
