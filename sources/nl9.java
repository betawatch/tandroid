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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class nl9 extends lf9 implements xue, ete {
    public boolean H;
    public yh9 I;
    public lqe J;
    public boolean K;
    public final LinkedHashSet L;
    public kl9 M;
    public final h72 N;
    public final ave n;
    public final kg9 r;
    public final ri9 s;
    public final pl9 w;
    public final ml9 x;
    public final ArrayList y;

    public nl9(Context context, ave aveVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new h72(this, (byte) 4);
        this.n = aveVar;
        setClipChildren(false);
        setClipToPadding(false);
        kg9 kg9Var = new kg9(context, aveVar);
        this.r = kg9Var;
        kg9Var.setAllowNewlines(false);
        kg9Var.setInputType(147457);
        kg9Var.setGravity(49);
        kg9Var.setTextSize(1, Math.max(8, yda.S0 - 2));
        kg9Var.setIncludeFontPadding(false);
        kg9Var.setMinHeight(0);
        kg9Var.setBackground(null);
        kg9Var.setPadding(pm.M(2.0f), pm.M(4.0f), pm.M(2.0f), 0);
        kg9Var.setHint(md6.M0(2131753942, null));
        kg9Var.setCenterEmptyHint(true);
        kg9Var.setListener(new dk8(this, (byte) 13));
        kg9Var.setDelegate(new jx8((Object) this, (byte) 18));
        addView(kg9Var);
        ri9 ri9Var = new ri9(this, context, (byte) 1);
        this.s = ri9Var;
        ri9Var.setClipChildren(false);
        ri9Var.setClipToPadding(false);
        ri9Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        addView(ri9Var, f2i.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        pl9 pl9Var = new pl9(context, aveVar);
        this.w = pl9Var;
        ml9 ml9Var = new ml9(this, context);
        this.x = ml9Var;
        ml9Var.addView(pl9Var);
        ri9Var.addView(ml9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        boolean z = false;
        int i = 0;
        while (true) {
            pl9 pl9Var = this.w;
            if (i >= pl9Var.getChildCount()) {
                return;
            }
            View childAt = pl9Var.getChildAt(i);
            if (childAt instanceof ql9) {
                ql9 ql9Var = (ql9) childAt;
                kg9 kg9Var = ql9Var.a;
                kg9Var.setListener(new lq8(this, ql9Var, z, (byte) 6));
                kg9Var.setDelegate(new n78((Object) this, (Object) ql9Var, (byte) 29));
            }
            i++;
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.J != null) {
            yh9 yh9Var = this.I;
            fte textSelectionHelper = yh9Var != null ? yh9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                i(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    ote oteVar = (ote) arrayList.get(i);
                    canvas.save();
                    canvas.translate(oteVar.getX(), oteVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // lf9
    public final void e(int i) {
        requestLayout();
    }

    public pl9 getGrid() {
        return this.w;
    }

    public lqe getModel() {
        return this.J;
    }

    public em0 getRow() {
        return this.a;
    }

    public Set<dlc> getSelectedCells() {
        return this.L;
    }

    public kg9 getTitleEditText() {
        return this.r;
    }

    public final dlc h(int i) {
        int i2;
        lqe lqeVar = this.J;
        if (lqeVar == null || i <= 0 || i - 1 >= lqeVar.g.size()) {
            return null;
        }
        return (dlc) this.J.g.get(i2);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        nl9 nl9Var;
        kg9 kg9Var;
        Layout layout;
        if (this.J != null) {
            kg9 kg9Var2 = this.r;
            Layout layout2 = kg9Var2.getLayout();
            if (layout2 != null) {
                nl9Var = this;
                arrayList.add(new rf9(nl9Var, layout2, kg9Var2.getPaddingLeft() + kg9Var2.getLeft(), kg9Var2.getPaddingTop() + kg9Var2.getTop(), (byte) 2));
            } else {
                nl9Var = this;
            }
            int size = nl9Var.J.g.size();
            for (int i = 0; i < size; i++) {
                dlc dlcVar = (dlc) nl9Var.J.g.get(i);
                pl9 pl9Var = nl9Var.w;
                ql9 m = pl9Var.m(dlcVar);
                if (m != null && (layout = (kg9Var = m.a).getLayout()) != null) {
                    ri9 ri9Var = nl9Var.s;
                    int left = ri9Var.getLeft();
                    ml9 ml9Var = nl9Var.x;
                    arrayList.add(new jl9(layout, kg9Var.getPaddingLeft() + kg9Var.getLeft() + m.getLeft() + ((pl9Var.getLeft() + (ml9Var.getLeft() + left)) - ri9Var.getScrollX()), kg9Var.getPaddingTop() + kg9Var.getTop() + m.getTop() + pl9Var.getTop() + ml9Var.getTop() + ri9Var.getTop(), nl9Var.J.b(dlcVar) + 10, dlcVar));
                }
            }
        }
    }

    @Override // android.view.View, lte
    public final void invalidate() {
        super.invalidate();
        pl9 pl9Var = this.w;
        if (pl9Var != null) {
            pl9Var.invalidate();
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
                    i = Math.min(i, this.J.a((dlc) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    dlc dlcVar = (dlc) it2.next();
                    i = Math.max(i, lqe.m(dlcVar) + this.J.a(dlcVar));
                }
            }
            linkedHashSet.clear();
            lqe lqeVar = this.J;
            if (lqeVar.b == 0 || (i2 = lqeVar.c) == 0) {
                kkc kkcVar = lqeVar.a;
                if (kkcVar.rows.isEmpty()) {
                    elc elcVar = new elc();
                    ArrayList<dlc> arrayList = new ArrayList<>();
                    elcVar.cells = arrayList;
                    arrayList.add(lqe.f());
                    kkcVar.rows.add(elcVar);
                } else {
                    ArrayList<elc> arrayList2 = kkcVar.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        elc elcVar2 = arrayList2.get(i5);
                        i5++;
                        elc elcVar3 = elcVar2;
                        ArrayList<dlc> arrayList3 = elcVar3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            elcVar3.cells = arrayList3;
                        }
                        arrayList3.add(lqe.f());
                    }
                }
                lqeVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[lqeVar.b];
                ArrayList arrayList4 = lqeVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    dlc dlcVar2 = (dlc) obj;
                    int b = lqeVar.b(dlcVar2);
                    int a = lqeVar.a(dlcVar2);
                    int n = lqe.n(dlcVar2);
                    int i8 = dlcVar2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + n && i10 < lqeVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(dlcVar2, new int[]{b, i9, n, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = lqeVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(lqe.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                lqeVar.j(identityHashMap, i3);
                lqeVar.i();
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
                    i = Math.min(i, this.J.b((dlc) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    dlc dlcVar = (dlc) it2.next();
                    i = Math.max(i, lqe.n(dlcVar) + this.J.b(dlcVar));
                }
            }
            linkedHashSet.clear();
            lqe lqeVar = this.J;
            int i3 = lqeVar.b;
            if (i3 == 0 || lqeVar.c == 0) {
                elc elcVar = new elc();
                elcVar.cells = new ArrayList<>();
                int max = Math.max(lqeVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    elcVar.cells.add(lqe.f());
                }
                lqeVar.a.rows.add(elcVar);
                lqeVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[lqeVar.c];
                ArrayList arrayList = lqeVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    dlc dlcVar2 = (dlc) obj;
                    int b = lqeVar.b(dlcVar2);
                    int a = lqeVar.a(dlcVar2);
                    int n = lqe.n(dlcVar2);
                    int i7 = dlcVar2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + n > i3) {
                        n++;
                        for (int i9 = a; i9 < a + i7 && i9 < lqeVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(dlcVar2, new int[]{i8, a, n, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < lqeVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(lqe.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                lqeVar.j(identityHashMap, lqeVar.b + i10);
                lqeVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(dlc dlcVar) {
        int indexOf;
        lqe lqeVar = this.J;
        if (lqeVar != null && (indexOf = lqeVar.g.indexOf(dlcVar)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final kg9 m(int i) {
        ql9 m;
        if (i == 0) {
            return this.r;
        }
        dlc h = h(i);
        if (h == null || (m = this.w.m(h)) == null) {
            return null;
        }
        return m.a;
    }

    public final dlc n(int i, int i2) {
        if (this.J == null) {
            return null;
        }
        ri9 ri9Var = this.s;
        int left = i - ri9Var.getLeft();
        ml9 ml9Var = this.x;
        int left2 = left - ml9Var.getLeft();
        pl9 pl9Var = this.w;
        int scrollX = ri9Var.getScrollX() + (left2 - pl9Var.getLeft());
        int top = ((i2 - ri9Var.getTop()) - ml9Var.getTop()) - pl9Var.getTop();
        for (int i3 = 0; i3 < pl9Var.getChildCount(); i3++) {
            View childAt = pl9Var.getChildAt(i3);
            if (childAt instanceof ql9) {
                ql9 ql9Var = (ql9) childAt;
                if (scrollX >= ql9Var.getLeft() && scrollX < ql9Var.getRight() && top >= ql9Var.getTop() && top < ql9Var.getBottom()) {
                    return ql9Var.b;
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
        int d = e8i.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        kg9 kg9Var = this.r;
        int measuredHeight = kg9Var.getMeasuredHeight();
        em0 em0Var = this.a;
        int i8 = 0;
        if (em0Var != null && (i5 = em0Var.l) > 0) {
            i8 = pm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        kg9Var.layout(pm.M(16.0f) + d, i8, b50.d(16.0f, i9, pm.M(16.0f) + d), i10);
        int M = pm.M(9.0f) + i10;
        ri9 ri9Var = this.s;
        ri9Var.layout(d, M, i9, ri9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - e8i.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (pm.M(16.0f) << 1)), TLObject.FLAG_30);
        kg9 kg9Var = this.r;
        kg9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = kg9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        ri9 ri9Var = this.s;
        ri9Var.measure(makeMeasureSpec2, 0);
        em0 em0Var = this.a;
        int M = (em0Var == null || (i4 = em0Var.l) <= 0) ? 0 : pm.M(((i4 - 1) << 4) + 10);
        em0 em0Var2 = this.a;
        if (em0Var2 != null && (i3 = em0Var2.m) > 0) {
            i5 = pm.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, ri9Var.getMeasuredHeight() + pm.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J == null) {
            return -1;
        }
        ri9 ri9Var = this.s;
        int left = i - ri9Var.getLeft();
        ml9 ml9Var = this.x;
        int left2 = left - ml9Var.getLeft();
        pl9 pl9Var = this.w;
        int scrollX = ri9Var.getScrollX() + (left2 - pl9Var.getLeft());
        int top = ((i2 - ri9Var.getTop()) - ml9Var.getTop()) - pl9Var.getTop();
        lqe lqeVar = pl9Var.a;
        if (lqeVar == null || top < (i3 = pl9Var.f[lqeVar.b])) {
            return -1;
        }
        if (top >= pm.M(4.0f) + pm.M(16.0f) + i3) {
            return -1;
        }
        if (pl9Var.u()) {
            int j = pl9Var.j();
            int q = pl9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = pl9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        dlc a2 = pl9Var.a();
        if (a2 == null || (a = pl9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = pl9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, pl9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final ql9 q(kg9 kg9Var) {
        for (ViewParent parent = kg9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ql9) {
                return (ql9) parent;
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
        ri9 ri9Var = this.s;
        int left = i - ri9Var.getLeft();
        ml9 ml9Var = this.x;
        int left2 = left - ml9Var.getLeft();
        pl9 pl9Var = this.w;
        int scrollX = ri9Var.getScrollX() + (left2 - pl9Var.getLeft());
        int top = ((i2 - ri9Var.getTop()) - ml9Var.getTop()) - pl9Var.getTop();
        if (pl9Var.a == null || scrollX < (pl9Var.e[0] - pm.M(16.0f)) - pm.M(4.0f) || scrollX >= pl9Var.e[0]) {
            return -1;
        }
        if (pl9Var.v()) {
            int k = pl9Var.k();
            int r = pl9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = pl9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        dlc a = pl9Var.a();
        if (a == null || (b = pl9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = pl9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, pl9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        lqe lqeVar = this.J;
        if (lqeVar == null || (i3 = lqeVar.b) == 0 || lqeVar.c == 0) {
            return;
        }
        dlc dlcVar = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
        if (dlcVar != null) {
            post(new hf9(this, dlcVar, (byte) 7));
        }
    }

    public void setCellSelectionListener(kl9 kl9Var) {
        this.M = kl9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            pl9 pl9Var = this.w;
            if (i >= pl9Var.getChildCount()) {
                return;
            }
            View childAt = pl9Var.getChildAt(i);
            if (childAt instanceof ql9) {
                ((ql9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        lqe lqeVar = this.J;
        if (lqeVar == null || lqeVar.g.isEmpty()) {
            return false;
        }
        ql9 m = this.w.m((dlc) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        kg9 kg9Var = m.a;
        kg9Var.P();
        kg9Var.setSelection(0);
        return true;
    }

    public final boolean u(ql9 ql9Var, boolean z) {
        int indexOf;
        lqe lqeVar = this.J;
        if (lqeVar == null || (indexOf = lqeVar.g.indexOf(ql9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.J.g.size()) {
            return false;
        }
        ql9 m = this.w.m((dlc) this.J.g.get(i));
        if (m == null) {
            return false;
        }
        kg9 kg9Var = m.a;
        kg9Var.P();
        kg9Var.setSelection(kg9Var.length());
        return true;
    }

    @Override // xue
    public final void updateColors() {
        pl9 pl9Var;
        kg9 kg9Var = this.r;
        kg9Var.updateColors();
        int i = eve.A6;
        ave aveVar = this.n;
        int u0 = eve.u0(i, aveVar);
        kg9Var.setTextColor(u0);
        kg9Var.setHintTextColor(eve.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            pl9Var = this.w;
            if (i2 >= pl9Var.getChildCount()) {
                break;
            }
            View childAt = pl9Var.getChildAt(i2);
            if (childAt instanceof ql9) {
                ((ql9) childAt).a.updateColors();
            }
            i2++;
        }
        pl9Var.b();
        try {
            if (getBackground() instanceof zg9) {
                ((zg9) getBackground()).a(eve.u0(eve.X5, aveVar));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void v() {
        z();
        kl9 kl9Var = this.M;
        if (kl9Var != null) {
            ni9 ni9Var = ((rh9) kl9Var).a;
            if (this == ni9Var.t4) {
                if (this.L.isEmpty()) {
                    ni9Var.R2();
                } else {
                    if (ni9Var.M3) {
                        return;
                    }
                    ni9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        em0 em0Var = this.a;
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if (oicVar instanceof kkc) {
                ((kkc) oicVar).title = gqg.f(this.r.getText());
            }
        }
    }

    public final void x() {
        pl9 pl9Var = this.w;
        pl9Var.s();
        pl9Var.requestLayout();
        pl9Var.invalidate();
        A();
        yh9 yh9Var = this.I;
        if (yh9Var == null || this.a == null) {
            return;
        }
        yh9Var.a();
    }

    public final void y(dlc dlcVar, dlc dlcVar2) {
        int i;
        lqe lqeVar = this.J;
        if (lqeVar == null || dlcVar == null) {
            return;
        }
        int b = lqeVar.b(dlcVar);
        int a = this.J.a(dlcVar);
        int b2 = this.J.b(dlcVar2);
        int a2 = this.J.a(dlcVar2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.J.b - 1;
        int i3 = dlcVar.rowspan;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = (b + i3) - 1;
        int i5 = dlcVar2.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
        int i6 = this.J.c - 1;
        int i7 = dlcVar.colspan;
        if (i7 == 0) {
            i7 = 1;
        }
        int i8 = (a + i7) - 1;
        int i9 = dlcVar2.colspan;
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
                    lqe lqeVar2 = this.J;
                    dlc dlcVar3 = lqeVar2.d[min][min2];
                    int i11 = lqeVar2.e[min][min2];
                    int i12 = lqeVar2.f[min][min2];
                    int min5 = Math.min(lqeVar2.b - 1, (lqe.n(dlcVar3) + i11) - 1);
                    int i13 = this.J.c - 1;
                    int i14 = dlcVar3.colspan;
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
        setTranslationZ((!this.L.isEmpty() || this.w.hasFocus()) ? pm.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
