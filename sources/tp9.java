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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class tp9 extends gj9 implements tue, zse {
    public boolean H;
    public wl9 I;
    public gqe J;
    public boolean K;
    public final LinkedHashSet L;
    public qp9 M;
    public final x72 N;
    public final wue n;
    public final gk9 r;
    public final sm9 s;
    public final vp9 w;
    public final sp9 x;
    public final ArrayList y;

    public tp9(Context context, wue wueVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new x72(this, (byte) 4);
        this.n = wueVar;
        setClipChildren(false);
        setClipToPadding(false);
        gk9 gk9Var = new gk9(context, wueVar);
        this.r = gk9Var;
        gk9Var.setAllowNewlines(false);
        gk9Var.setInputType(147457);
        gk9Var.setGravity(49);
        gk9Var.setTextSize(1, Math.max(8, oia.S0 - 2));
        gk9Var.setIncludeFontPadding(false);
        gk9Var.setMinHeight(0);
        gk9Var.setBackground(null);
        gk9Var.setPadding(pm.M(2.0f), pm.M(4.0f), pm.M(2.0f), 0);
        gk9Var.setHint(rf6.M0(2131753942, null));
        gk9Var.setCenterEmptyHint(true);
        gk9Var.setListener(new g88(this, (byte) 18));
        gk9Var.setDelegate(new s09((Object) this, (byte) 18));
        addView(gk9Var);
        sm9 sm9Var = new sm9(this, context, (byte) 1);
        this.s = sm9Var;
        sm9Var.setClipChildren(false);
        sm9Var.setClipToPadding(false);
        sm9Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        addView(sm9Var, g2i.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        vp9 vp9Var = new vp9(context, wueVar);
        this.w = vp9Var;
        sp9 sp9Var = new sp9(this, context);
        this.x = sp9Var;
        sp9Var.addView(vp9Var);
        sm9Var.addView(sp9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        boolean z = false;
        int i = 0;
        while (true) {
            vp9 vp9Var = this.w;
            if (i >= vp9Var.getChildCount()) {
                return;
            }
            View childAt = vp9Var.getChildAt(i);
            if (childAt instanceof wp9) {
                wp9 wp9Var = (wp9) childAt;
                gk9 gk9Var = wp9Var.a;
                gk9Var.setListener(new xc9(this, wp9Var, z, (byte) 4));
                gk9Var.setDelegate(new ga8((Object) this, (Object) wp9Var, (byte) 29));
            }
            i++;
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.J != null) {
            wl9 wl9Var = this.I;
            ate textSelectionHelper = wl9Var != null ? wl9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                f(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    kte kteVar = (kte) arrayList.get(i);
                    canvas.save();
                    canvas.translate(kteVar.getX(), kteVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // gj9
    public final void e(int i) {
        requestLayout();
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        tp9 tp9Var;
        gk9 gk9Var;
        Layout layout;
        if (this.J != null) {
            gk9 gk9Var2 = this.r;
            Layout layout2 = gk9Var2.getLayout();
            if (layout2 != null) {
                tp9Var = this;
                arrayList.add(new oj9(tp9Var, layout2, gk9Var2.getPaddingLeft() + gk9Var2.getLeft(), gk9Var2.getPaddingTop() + gk9Var2.getTop(), (byte) 2));
            } else {
                tp9Var = this;
            }
            int size = tp9Var.J.g.size();
            for (int i = 0; i < size; i++) {
                kmc kmcVar = (kmc) tp9Var.J.g.get(i);
                vp9 vp9Var = tp9Var.w;
                wp9 m = vp9Var.m(kmcVar);
                if (m != null && (layout = (gk9Var = m.a).getLayout()) != null) {
                    sm9 sm9Var = tp9Var.s;
                    int left = sm9Var.getLeft();
                    sp9 sp9Var = tp9Var.x;
                    arrayList.add(new pp9(layout, gk9Var.getPaddingLeft() + gk9Var.getLeft() + m.getLeft() + ((vp9Var.getLeft() + (sp9Var.getLeft() + left)) - sm9Var.getScrollX()), gk9Var.getPaddingTop() + gk9Var.getTop() + m.getTop() + vp9Var.getTop() + sp9Var.getTop() + sm9Var.getTop(), tp9Var.J.b(kmcVar) + 10, kmcVar));
                }
            }
        }
    }

    public vp9 getGrid() {
        return this.w;
    }

    public gqe getModel() {
        return this.J;
    }

    public hm0 getRow() {
        return this.a;
    }

    public Set<kmc> getSelectedCells() {
        return this.L;
    }

    public gk9 getTitleEditText() {
        return this.r;
    }

    public final kmc h(int i) {
        int i2;
        gqe gqeVar = this.J;
        if (gqeVar == null || i <= 0 || i - 1 >= gqeVar.g.size()) {
            return null;
        }
        return (kmc) this.J.g.get(i2);
    }

    @Override // android.view.View, hte
    public final void invalidate() {
        super.invalidate();
        vp9 vp9Var = this.w;
        if (vp9Var != null) {
            vp9Var.invalidate();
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
                    i = Math.min(i, this.J.a((kmc) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    kmc kmcVar = (kmc) it2.next();
                    i = Math.max(i, gqe.n(kmcVar) + this.J.a(kmcVar));
                }
            }
            linkedHashSet.clear();
            gqe gqeVar = this.J;
            if (gqeVar.b == 0 || (i2 = gqeVar.c) == 0) {
                slc slcVar = gqeVar.a;
                if (slcVar.rows.isEmpty()) {
                    lmc lmcVar = new lmc();
                    ArrayList<kmc> arrayList = new ArrayList<>();
                    lmcVar.cells = arrayList;
                    arrayList.add(gqe.f());
                    slcVar.rows.add(lmcVar);
                } else {
                    ArrayList<lmc> arrayList2 = slcVar.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        lmc lmcVar2 = arrayList2.get(i5);
                        i5++;
                        lmc lmcVar3 = lmcVar2;
                        ArrayList<kmc> arrayList3 = lmcVar3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            lmcVar3.cells = arrayList3;
                        }
                        arrayList3.add(gqe.f());
                    }
                }
                gqeVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[gqeVar.b];
                ArrayList arrayList4 = gqeVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    kmc kmcVar2 = (kmc) obj;
                    int b = gqeVar.b(kmcVar2);
                    int a = gqeVar.a(kmcVar2);
                    int o = gqe.o(kmcVar2);
                    int i8 = kmcVar2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < gqeVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(kmcVar2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = gqeVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(gqe.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                gqeVar.j(identityHashMap, i3);
                gqeVar.i();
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
                    i = Math.min(i, this.J.b((kmc) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    kmc kmcVar = (kmc) it2.next();
                    i = Math.max(i, gqe.o(kmcVar) + this.J.b(kmcVar));
                }
            }
            linkedHashSet.clear();
            gqe gqeVar = this.J;
            int i3 = gqeVar.b;
            if (i3 == 0 || gqeVar.c == 0) {
                lmc lmcVar = new lmc();
                lmcVar.cells = new ArrayList<>();
                int max = Math.max(gqeVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    lmcVar.cells.add(gqe.f());
                }
                gqeVar.a.rows.add(lmcVar);
                gqeVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[gqeVar.c];
                ArrayList arrayList = gqeVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    kmc kmcVar2 = (kmc) obj;
                    int b = gqeVar.b(kmcVar2);
                    int a = gqeVar.a(kmcVar2);
                    int o = gqe.o(kmcVar2);
                    int i7 = kmcVar2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < gqeVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(kmcVar2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < gqeVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(gqe.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                gqeVar.j(identityHashMap, gqeVar.b + i10);
                gqeVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(kmc kmcVar) {
        int indexOf;
        gqe gqeVar = this.J;
        if (gqeVar != null && (indexOf = gqeVar.g.indexOf(kmcVar)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final gk9 n(int i) {
        wp9 m;
        if (i == 0) {
            return this.r;
        }
        kmc h = h(i);
        if (h == null || (m = this.w.m(h)) == null) {
            return null;
        }
        return m.a;
    }

    public final kmc o(int i, int i2) {
        if (this.J == null) {
            return null;
        }
        sm9 sm9Var = this.s;
        int left = i - sm9Var.getLeft();
        sp9 sp9Var = this.x;
        int left2 = left - sp9Var.getLeft();
        vp9 vp9Var = this.w;
        int scrollX = sm9Var.getScrollX() + (left2 - vp9Var.getLeft());
        int top = ((i2 - sm9Var.getTop()) - sp9Var.getTop()) - vp9Var.getTop();
        for (int i3 = 0; i3 < vp9Var.getChildCount(); i3++) {
            View childAt = vp9Var.getChildAt(i3);
            if (childAt instanceof wp9) {
                wp9 wp9Var = (wp9) childAt;
                if (scrollX >= wp9Var.getLeft() && scrollX < wp9Var.getRight() && top >= wp9Var.getTop() && top < wp9Var.getBottom()) {
                    return wp9Var.b;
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
        int d = a8i.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        gk9 gk9Var = this.r;
        int measuredHeight = gk9Var.getMeasuredHeight();
        hm0 hm0Var = this.a;
        int i8 = 0;
        if (hm0Var != null && (i5 = hm0Var.l) > 0) {
            i8 = pm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        gk9Var.layout(pm.M(16.0f) + d, i8, c50.d(16.0f, i9, pm.M(16.0f) + d), i10);
        int M = pm.M(9.0f) + i10;
        sm9 sm9Var = this.s;
        sm9Var.layout(d, M, i9, sm9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - a8i.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (pm.M(16.0f) << 1)), TLObject.FLAG_30);
        gk9 gk9Var = this.r;
        gk9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = gk9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        sm9 sm9Var = this.s;
        sm9Var.measure(makeMeasureSpec2, 0);
        hm0 hm0Var = this.a;
        int M = (hm0Var == null || (i4 = hm0Var.l) <= 0) ? 0 : pm.M(((i4 - 1) << 4) + 10);
        hm0 hm0Var2 = this.a;
        if (hm0Var2 != null && (i3 = hm0Var2.m) > 0) {
            i5 = pm.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, sm9Var.getMeasuredHeight() + pm.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J == null) {
            return -1;
        }
        sm9 sm9Var = this.s;
        int left = i - sm9Var.getLeft();
        sp9 sp9Var = this.x;
        int left2 = left - sp9Var.getLeft();
        vp9 vp9Var = this.w;
        int scrollX = sm9Var.getScrollX() + (left2 - vp9Var.getLeft());
        int top = ((i2 - sm9Var.getTop()) - sp9Var.getTop()) - vp9Var.getTop();
        gqe gqeVar = vp9Var.a;
        if (gqeVar == null || top < (i3 = vp9Var.f[gqeVar.b])) {
            return -1;
        }
        if (top >= pm.M(4.0f) + pm.M(16.0f) + i3) {
            return -1;
        }
        if (vp9Var.u()) {
            int j = vp9Var.j();
            int q = vp9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = vp9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        kmc a2 = vp9Var.a();
        if (a2 == null || (a = vp9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = vp9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, vp9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final wp9 q(gk9 gk9Var) {
        for (ViewParent parent = gk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wp9) {
                return (wp9) parent;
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
        sm9 sm9Var = this.s;
        int left = i - sm9Var.getLeft();
        sp9 sp9Var = this.x;
        int left2 = left - sp9Var.getLeft();
        vp9 vp9Var = this.w;
        int scrollX = sm9Var.getScrollX() + (left2 - vp9Var.getLeft());
        int top = ((i2 - sm9Var.getTop()) - sp9Var.getTop()) - vp9Var.getTop();
        if (vp9Var.a == null || scrollX < (vp9Var.e[0] - pm.M(16.0f)) - pm.M(4.0f) || scrollX >= vp9Var.e[0]) {
            return -1;
        }
        if (vp9Var.v()) {
            int k = vp9Var.k();
            int r = vp9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = vp9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        kmc a = vp9Var.a();
        if (a == null || (b = vp9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = vp9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, vp9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        gqe gqeVar = this.J;
        if (gqeVar == null || (i3 = gqeVar.b) == 0 || gqeVar.c == 0) {
            return;
        }
        kmc kmcVar = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
        if (kmcVar != null) {
            post(new cj9(this, kmcVar, (byte) 7));
        }
    }

    public void setCellSelectionListener(qp9 qp9Var) {
        this.M = qp9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            vp9 vp9Var = this.w;
            if (i >= vp9Var.getChildCount()) {
                return;
            }
            View childAt = vp9Var.getChildAt(i);
            if (childAt instanceof wp9) {
                ((wp9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        gqe gqeVar = this.J;
        if (gqeVar == null || gqeVar.g.isEmpty()) {
            return false;
        }
        wp9 m = this.w.m((kmc) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        gk9 gk9Var = m.a;
        gk9Var.P();
        gk9Var.setSelection(0);
        return true;
    }

    public final boolean u(wp9 wp9Var, boolean z) {
        int indexOf;
        gqe gqeVar = this.J;
        if (gqeVar == null || (indexOf = gqeVar.g.indexOf(wp9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.J.g.size()) {
            return false;
        }
        wp9 m = this.w.m((kmc) this.J.g.get(i));
        if (m == null) {
            return false;
        }
        gk9 gk9Var = m.a;
        gk9Var.P();
        gk9Var.setSelection(gk9Var.length());
        return true;
    }

    @Override // tue
    public final void updateColors() {
        vp9 vp9Var;
        gk9 gk9Var = this.r;
        gk9Var.updateColors();
        int i = ave.A6;
        wue wueVar = this.n;
        int u0 = ave.u0(i, wueVar);
        gk9Var.setTextColor(u0);
        gk9Var.setHintTextColor(ave.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            vp9Var = this.w;
            if (i2 >= vp9Var.getChildCount()) {
                break;
            }
            View childAt = vp9Var.getChildAt(i2);
            if (childAt instanceof wp9) {
                ((wp9) childAt).a.updateColors();
            }
            i2++;
        }
        vp9Var.b();
        try {
            if (getBackground() instanceof wk9) {
                ((wk9) getBackground()).a(ave.u0(ave.X5, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v() {
        z();
        qp9 qp9Var = this.M;
        if (qp9Var != null) {
            om9 om9Var = ((pl9) qp9Var).a;
            if (this == om9Var.t4) {
                if (this.L.isEmpty()) {
                    om9Var.R2();
                } else {
                    if (om9Var.M3) {
                        return;
                    }
                    om9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        hm0 hm0Var = this.a;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof slc) {
                ((slc) wjcVar).title = eq9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        vp9 vp9Var = this.w;
        vp9Var.s();
        vp9Var.requestLayout();
        vp9Var.invalidate();
        A();
        wl9 wl9Var = this.I;
        if (wl9Var == null || this.a == null) {
            return;
        }
        wl9Var.a();
    }

    public final void y(kmc kmcVar, kmc kmcVar2) {
        int i;
        gqe gqeVar = this.J;
        if (gqeVar == null || kmcVar == null) {
            return;
        }
        int b = gqeVar.b(kmcVar);
        int a = this.J.a(kmcVar);
        int b2 = this.J.b(kmcVar2);
        int a2 = this.J.a(kmcVar2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.J.b - 1;
        int i3 = kmcVar.rowspan;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = (b + i3) - 1;
        int i5 = kmcVar2.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
        int i6 = this.J.c - 1;
        int i7 = kmcVar.colspan;
        if (i7 == 0) {
            i7 = 1;
        }
        int i8 = (a + i7) - 1;
        int i9 = kmcVar2.colspan;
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
                    gqe gqeVar2 = this.J;
                    kmc kmcVar3 = gqeVar2.d[min][min2];
                    int i11 = gqeVar2.e[min][min2];
                    int i12 = gqeVar2.f[min][min2];
                    int min5 = Math.min(gqeVar2.b - 1, (gqe.o(kmcVar3) + i11) - 1);
                    int i13 = this.J.c - 1;
                    int i14 = kmcVar3.colspan;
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
