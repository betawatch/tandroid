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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ut9 extends an9 implements tie, bhe {
    public boolean H;
    public up9 I;
    public hee J;
    public boolean K;
    public final LinkedHashSet L;
    public rt9 M;
    public final d92 N;
    public final wie n;
    public final do9 r;
    public final qq9 s;
    public final wt9 w;
    public final tt9 x;
    public final ArrayList y;

    public ut9(Context context, wie wieVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new d92(this, (byte) 4);
        this.n = wieVar;
        setClipChildren(false);
        setClipToPadding(false);
        do9 do9Var = new do9(context, wieVar);
        this.r = do9Var;
        do9Var.setAllowNewlines(false);
        do9Var.setInputType(147457);
        do9Var.setGravity(49);
        do9Var.setTextSize(1, Math.max(8, fna.S0 - 2));
        do9Var.setIncludeFontPadding(false);
        do9Var.setMinHeight(0);
        do9Var.setBackground(null);
        do9Var.setPadding(nm.M(2.0f), nm.M(4.0f), nm.M(2.0f), 0);
        do9Var.setHint(ki6.M0(2131753942, null));
        do9Var.setCenterEmptyHint(true);
        do9Var.setListener(new q19(this, (byte) 9));
        do9Var.setDelegate(new tb9((Object) this, (byte) 12));
        addView(do9Var);
        qq9 qq9Var = new qq9(this, context, (byte) 1);
        this.s = qq9Var;
        qq9Var.setClipChildren(false);
        qq9Var.setClipToPadding(false);
        qq9Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(qq9Var, nqh.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        wt9 wt9Var = new wt9(context, wieVar);
        this.w = wt9Var;
        tt9 tt9Var = new tt9(this, context);
        this.x = tt9Var;
        tt9Var.addView(wt9Var);
        qq9Var.addView(tt9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            wt9 wt9Var = this.w;
            if (i >= wt9Var.getChildCount()) {
                return;
            }
            View childAt = wt9Var.getChildAt(i);
            if (childAt instanceof xt9) {
                xt9 xt9Var = (xt9) childAt;
                do9 do9Var = xt9Var.a;
                do9Var.setListener(new cj9(this, xt9Var, (byte) 2));
                do9Var.setDelegate(new ed8((Object) this, (Object) xt9Var, (byte) 29));
            }
            i++;
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.J != null) {
            up9 up9Var = this.I;
            che textSelectionHelper = up9Var != null ? up9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                h(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    mhe mheVar = (mhe) arrayList.get(i);
                    canvas.save();
                    canvas.translate(mheVar.getX(), mheVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // an9
    public final void e(int i) {
        requestLayout();
    }

    public final qhc g(int i) {
        int i2;
        hee heeVar = this.J;
        if (heeVar == null || i <= 0 || i - 1 >= heeVar.g.size()) {
            return null;
        }
        return (qhc) this.J.g.get(i2);
    }

    public wt9 getGrid() {
        return this.w;
    }

    public hee getModel() {
        return this.J;
    }

    public nm0 getRow() {
        return this.a;
    }

    public Set<qhc> getSelectedCells() {
        return this.L;
    }

    public do9 getTitleEditText() {
        return this.r;
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        do9 do9Var;
        Layout layout;
        if (this.J != null) {
            do9 do9Var2 = this.r;
            Layout layout2 = do9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new pt9(this, layout2, do9Var2.getPaddingLeft() + do9Var2.getLeft(), do9Var2.getPaddingTop() + do9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                qhc qhcVar = (qhc) this.J.g.get(i);
                wt9 wt9Var = this.w;
                xt9 m = wt9Var.m(qhcVar);
                if (m != null && (layout = (do9Var = m.a).getLayout()) != null) {
                    qq9 qq9Var = this.s;
                    int left = qq9Var.getLeft();
                    tt9 tt9Var = this.x;
                    arrayList.add(new qt9(layout, do9Var.getPaddingLeft() + do9Var.getLeft() + m.getLeft() + ((wt9Var.getLeft() + (tt9Var.getLeft() + left)) - qq9Var.getScrollX()), do9Var.getPaddingTop() + do9Var.getTop() + m.getTop() + wt9Var.getTop() + tt9Var.getTop() + qq9Var.getTop(), this.J.b(qhcVar) + 10, qhcVar));
                }
            }
        }
    }

    public final void i(boolean z) {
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
                    i = Math.min(i, this.J.a((qhc) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    qhc qhcVar = (qhc) it2.next();
                    i = Math.max(i, hee.n(qhcVar) + this.J.a(qhcVar));
                }
            }
            linkedHashSet.clear();
            hee heeVar = this.J;
            if (heeVar.b == 0 || (i2 = heeVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = heeVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    rhc rhcVar = new rhc();
                    ArrayList<qhc> arrayList = new ArrayList<>();
                    rhcVar.cells = arrayList;
                    arrayList.add(hee.f());
                    pageblocktable.rows.add(rhcVar);
                } else {
                    ArrayList<rhc> arrayList2 = pageblocktable.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        rhc rhcVar2 = arrayList2.get(i5);
                        i5++;
                        rhc rhcVar3 = rhcVar2;
                        ArrayList<qhc> arrayList3 = rhcVar3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            rhcVar3.cells = arrayList3;
                        }
                        arrayList3.add(hee.f());
                    }
                }
                heeVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[heeVar.b];
                ArrayList arrayList4 = heeVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    qhc qhcVar2 = (qhc) obj;
                    int b = heeVar.b(qhcVar2);
                    int a = heeVar.a(qhcVar2);
                    int o = hee.o(qhcVar2);
                    int i8 = qhcVar2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < heeVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(qhcVar2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = heeVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(hee.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                heeVar.j(identityHashMap, i3);
                heeVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, jhe
    public final void invalidate() {
        super.invalidate();
        wt9 wt9Var = this.w;
        if (wt9Var != null) {
            wt9Var.invalidate();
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
                    i = Math.min(i, this.J.b((qhc) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    qhc qhcVar = (qhc) it2.next();
                    i = Math.max(i, hee.o(qhcVar) + this.J.b(qhcVar));
                }
            }
            linkedHashSet.clear();
            hee heeVar = this.J;
            int i3 = heeVar.b;
            if (i3 == 0 || heeVar.c == 0) {
                rhc rhcVar = new rhc();
                rhcVar.cells = new ArrayList<>();
                int max = Math.max(heeVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    rhcVar.cells.add(hee.f());
                }
                heeVar.a.rows.add(rhcVar);
                heeVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[heeVar.c];
                ArrayList arrayList = heeVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    qhc qhcVar2 = (qhc) obj;
                    int b = heeVar.b(qhcVar2);
                    int a = heeVar.a(qhcVar2);
                    int o = hee.o(qhcVar2);
                    int i7 = qhcVar2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < heeVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(qhcVar2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < heeVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(hee.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                heeVar.j(identityHashMap, heeVar.b + i10);
                heeVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(qhc qhcVar) {
        int indexOf;
        hee heeVar = this.J;
        if (heeVar != null && (indexOf = heeVar.g.indexOf(qhcVar)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final do9 m(int i) {
        xt9 m;
        if (i == 0) {
            return this.r;
        }
        qhc g = g(i);
        if (g == null || (m = this.w.m(g)) == null) {
            return null;
        }
        return m.a;
    }

    public final qhc o(int i, int i2) {
        if (this.J == null) {
            return null;
        }
        qq9 qq9Var = this.s;
        int left = i - qq9Var.getLeft();
        tt9 tt9Var = this.x;
        int left2 = left - tt9Var.getLeft();
        wt9 wt9Var = this.w;
        int scrollX = qq9Var.getScrollX() + (left2 - wt9Var.getLeft());
        int top = ((i2 - qq9Var.getTop()) - tt9Var.getTop()) - wt9Var.getTop();
        for (int i3 = 0; i3 < wt9Var.getChildCount(); i3++) {
            View childAt = wt9Var.getChildAt(i3);
            if (childAt instanceof xt9) {
                xt9 xt9Var = (xt9) childAt;
                if (scrollX >= xt9Var.getLeft() && scrollX < xt9Var.getRight() && top >= xt9Var.getTop() && top < xt9Var.getBottom()) {
                    return xt9Var.b;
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
        int d = hwh.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        do9 do9Var = this.r;
        int measuredHeight = do9Var.getMeasuredHeight();
        nm0 nm0Var = this.a;
        int i8 = 0;
        if (nm0Var != null && (i5 = nm0Var.l) > 0) {
            i8 = nm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        do9Var.layout(nm.M(16.0f) + d, i8, h50.d(16.0f, i9, nm.M(16.0f) + d), i10);
        int M = nm.M(9.0f) + i10;
        qq9 qq9Var = this.s;
        qq9Var.layout(d, M, i9, qq9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - hwh.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (nm.M(16.0f) << 1)), TLObject.FLAG_30);
        do9 do9Var = this.r;
        do9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = do9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        qq9 qq9Var = this.s;
        qq9Var.measure(makeMeasureSpec2, 0);
        nm0 nm0Var = this.a;
        int M = (nm0Var == null || (i4 = nm0Var.l) <= 0) ? 0 : nm.M(((i4 - 1) << 4) + 10);
        nm0 nm0Var2 = this.a;
        if (nm0Var2 != null && (i3 = nm0Var2.m) > 0) {
            i5 = nm.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, qq9Var.getMeasuredHeight() + nm.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J == null) {
            return -1;
        }
        qq9 qq9Var = this.s;
        int left = i - qq9Var.getLeft();
        tt9 tt9Var = this.x;
        int left2 = left - tt9Var.getLeft();
        wt9 wt9Var = this.w;
        int scrollX = qq9Var.getScrollX() + (left2 - wt9Var.getLeft());
        int top = ((i2 - qq9Var.getTop()) - tt9Var.getTop()) - wt9Var.getTop();
        hee heeVar = wt9Var.a;
        if (heeVar == null || top < (i3 = wt9Var.f[heeVar.b])) {
            return -1;
        }
        if (top >= nm.M(4.0f) + nm.M(16.0f) + i3) {
            return -1;
        }
        if (wt9Var.u()) {
            int j = wt9Var.j();
            int q = wt9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = wt9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        qhc a2 = wt9Var.a();
        if (a2 == null || (a = wt9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = wt9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, wt9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final xt9 q(do9 do9Var) {
        for (ViewParent parent = do9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof xt9) {
                return (xt9) parent;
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
        qq9 qq9Var = this.s;
        int left = i - qq9Var.getLeft();
        tt9 tt9Var = this.x;
        int left2 = left - tt9Var.getLeft();
        wt9 wt9Var = this.w;
        int scrollX = qq9Var.getScrollX() + (left2 - wt9Var.getLeft());
        int top = ((i2 - qq9Var.getTop()) - tt9Var.getTop()) - wt9Var.getTop();
        if (wt9Var.a == null || scrollX < (wt9Var.e[0] - nm.M(16.0f)) - nm.M(4.0f) || scrollX >= wt9Var.e[0]) {
            return -1;
        }
        if (wt9Var.v()) {
            int k = wt9Var.k();
            int r = wt9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = wt9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        qhc a = wt9Var.a();
        if (a == null || (b = wt9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = wt9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, wt9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        hee heeVar = this.J;
        if (heeVar == null || (i3 = heeVar.b) == 0 || heeVar.c == 0) {
            return;
        }
        qhc qhcVar = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
        if (qhcVar != null) {
            post(new or9(this, qhcVar, (byte) 2));
        }
    }

    public void setCellSelectionListener(rt9 rt9Var) {
        this.M = rt9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            wt9 wt9Var = this.w;
            if (i >= wt9Var.getChildCount()) {
                return;
            }
            View childAt = wt9Var.getChildAt(i);
            if (childAt instanceof xt9) {
                ((xt9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        hee heeVar = this.J;
        if (heeVar == null || heeVar.g.isEmpty()) {
            return false;
        }
        xt9 m = this.w.m((qhc) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        do9 do9Var = m.a;
        do9Var.P();
        do9Var.setSelection(0);
        return true;
    }

    public final boolean u(xt9 xt9Var, boolean z) {
        int indexOf;
        hee heeVar = this.J;
        if (heeVar == null || (indexOf = heeVar.g.indexOf(xt9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.J.g.size()) {
            return false;
        }
        xt9 m = this.w.m((qhc) this.J.g.get(i));
        if (m == null) {
            return false;
        }
        do9 do9Var = m.a;
        do9Var.P();
        do9Var.setSelection(do9Var.length());
        return true;
    }

    @Override // tie
    public final void updateColors() {
        wt9 wt9Var;
        do9 do9Var = this.r;
        do9Var.updateColors();
        int i = aje.A6;
        wie wieVar = this.n;
        int u0 = aje.u0(i, wieVar);
        do9Var.setTextColor(u0);
        do9Var.setHintTextColor(aje.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            wt9Var = this.w;
            if (i2 >= wt9Var.getChildCount()) {
                break;
            }
            View childAt = wt9Var.getChildAt(i2);
            if (childAt instanceof xt9) {
                ((xt9) childAt).a.updateColors();
            }
            i2++;
        }
        wt9Var.b();
        try {
            if (getBackground() instanceof uo9) {
                ((uo9) getBackground()).a(aje.u0(aje.X5, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void v() {
        z();
        rt9 rt9Var = this.M;
        if (rt9Var != null) {
            mq9 mq9Var = ((np9) rt9Var).a;
            if (this == mq9Var.t4) {
                if (this.L.isEmpty()) {
                    mq9Var.R2();
                } else {
                    if (mq9Var.M3) {
                        return;
                    }
                    mq9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        nm0 nm0Var = this.a;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = ju9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        wt9 wt9Var = this.w;
        wt9Var.s();
        wt9Var.requestLayout();
        wt9Var.invalidate();
        A();
        up9 up9Var = this.I;
        if (up9Var == null || this.a == null) {
            return;
        }
        up9Var.a();
    }

    public final void y(qhc qhcVar, qhc qhcVar2) {
        int i;
        hee heeVar = this.J;
        if (heeVar == null || qhcVar == null) {
            return;
        }
        int b = heeVar.b(qhcVar);
        int a = this.J.a(qhcVar);
        int b2 = this.J.b(qhcVar2);
        int a2 = this.J.a(qhcVar2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.J.b - 1;
        int i3 = qhcVar.rowspan;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = (b + i3) - 1;
        int i5 = qhcVar2.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
        int i6 = this.J.c - 1;
        int i7 = qhcVar.colspan;
        if (i7 == 0) {
            i7 = 1;
        }
        int i8 = (a + i7) - 1;
        int i9 = qhcVar2.colspan;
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
                    hee heeVar2 = this.J;
                    qhc qhcVar3 = heeVar2.d[min][min2];
                    int i11 = heeVar2.e[min][min2];
                    int i12 = heeVar2.f[min][min2];
                    int min5 = Math.min(heeVar2.b - 1, (hee.o(qhcVar3) + i11) - 1);
                    int i13 = this.J.c - 1;
                    int i14 = qhcVar3.colspan;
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
        setTranslationZ((!this.L.isEmpty() || this.w.hasFocus()) ? nm.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
