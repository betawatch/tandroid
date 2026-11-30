// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class r65 extends a66 {
    public boolean I;
    public int J;
    public int[] K;
    public View[] L;
    public final SparseIntArray M;
    public final SparseIntArray N;
    public yo O;
    public final Rect P;

    public r65(int i) {
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new id3((byte) 1);
        this.P = new Rect();
        x1(i);
    }

    @Override // y99
    public int H(wh2 wh2Var, ka9 ka9Var) {
        if (!this.o) {
            return this.J;
        }
        if (ka9Var.b() < 1) {
            return 0;
        }
        return s1(ka9Var.b() - 1, wh2Var, ka9Var) + 1;
    }

    @Override // a66
    public final View P0(wh2 wh2Var, ka9 ka9Var, int i, int i2, int i3) {
        F0();
        int j = this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = y99.G(q);
            if (G >= 0 && G < i3 && t1(G, wh2Var, ka9Var) == 0) {
                if (((z99) q.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = q;
                    }
                } else {
                    if (this.q.d(q) < f && this.q.a(q) >= j) {
                        return q;
                    }
                    if (view == null) {
                        view = q;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d8, code lost:
    
        if (r13 == (r2 > r15)) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ff, code lost:
    
        if (r13 == (r2 > r8)) goto L73;
     */
    @Override // a66, y99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View Q(View view, int i, wh2 wh2Var, ka9 ka9Var) {
        View G;
        int r;
        int i2;
        int i3;
        View view2;
        View view3;
        int i4;
        int i5;
        wh2 wh2Var2 = wh2Var;
        ka9 ka9Var2 = ka9Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (G = recyclerView.G(view)) == null || ((ArrayList) this.a.d).contains(G)) {
            G = null;
        }
        if (G != null) {
            q65 q65Var = (q65) G.getLayoutParams();
            int i6 = q65Var.e;
            int i7 = q65Var.f + i6;
            if (super.Q(view, i, wh2Var, ka9Var) != null) {
                if ((E0(i) == 1) != this.v) {
                    i3 = r() - 1;
                    r = -1;
                    i2 = -1;
                } else {
                    r = r();
                    i2 = 1;
                    i3 = 0;
                }
                boolean z = this.o && X0();
                int s1 = s1(i3, wh2Var2, ka9Var2);
                View view4 = null;
                int i8 = -1;
                int i9 = -1;
                int i10 = 0;
                int i11 = i3;
                int i12 = 0;
                View view5 = null;
                while (true) {
                    view2 = view5;
                    if (i11 == r) {
                        break;
                    }
                    int s12 = s1(i11, wh2Var2, ka9Var2);
                    View q = q(i11);
                    if (q == G) {
                        break;
                    }
                    if (q.hasFocusable() && s12 != s1) {
                        if (view4 != null) {
                            break;
                        }
                        view3 = G;
                        i5 = i10;
                        i4 = r;
                    } else {
                        q65 q65Var2 = (q65) q.getLayoutParams();
                        int i13 = q65Var2.e;
                        view3 = G;
                        int i14 = q65Var2.f + i13;
                        if (q.hasFocusable() && i13 == i6 && i14 == i7) {
                            return q;
                        }
                        if (!(q.hasFocusable() && view4 == null) && (q.hasFocusable() || view2 != null)) {
                            i4 = r;
                            int min = Math.min(i14, i7) - Math.max(i13, i6);
                            if (q.hasFocusable()) {
                                if (min <= i10) {
                                    if (min == i10) {
                                    }
                                    i5 = i10;
                                }
                                i5 = i10;
                            } else {
                                if (view4 == null) {
                                    i5 = i10;
                                    if (!(this.c.p0(q) && this.d.p0(q))) {
                                        if (min <= i12) {
                                            if (min == i12) {
                                            }
                                        }
                                    }
                                }
                                i5 = i10;
                            }
                        } else {
                            i5 = i10;
                            i4 = r;
                        }
                        boolean hasFocusable = q.hasFocusable();
                        int i15 = q65Var2.e;
                        if (hasFocusable) {
                            i10 = Math.min(i14, i7) - Math.max(i13, i6);
                            view4 = q;
                            i9 = i15;
                            view5 = view2;
                        } else {
                            i12 = Math.min(i14, i7) - Math.max(i13, i6);
                            i8 = i15;
                            i10 = i5;
                            view5 = q;
                        }
                        i11 += i2;
                        wh2Var2 = wh2Var;
                        ka9Var2 = ka9Var;
                        G = view3;
                        r = i4;
                    }
                    view5 = view2;
                    i10 = i5;
                    i11 += i2;
                    wh2Var2 = wh2Var;
                    ka9Var2 = ka9Var;
                    G = view3;
                    r = i4;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    @Override // y99
    public void S(wh2 wh2Var, ka9 ka9Var, View view, v4 v4Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof q65)) {
            T(view, v4Var);
            return;
        }
        q65 q65Var = (q65) layoutParams;
        int s1 = s1(q65Var.b(), wh2Var, ka9Var);
        boolean z = this.o;
        int i = q65Var.e;
        int i2 = q65Var.f;
        if (z) {
            int i3 = this.J;
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(s1, 1, i, i2, i3 > 1 && i2 == i3, false));
        } else {
            int i4 = this.J;
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, s1, 1, i4 > 1 && i2 == i4, false));
        }
    }

    @Override // y99
    public void U(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // y99
    public void V(RecyclerView recyclerView) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // y99
    public void W(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // y99
    public void X(RecyclerView recyclerView, int i, int i2) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r21.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        return;
     */
    @Override // a66
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Y0(wh2 wh2Var, ka9 ka9Var, y56 y56Var, x56 x56Var) {
        int i;
        int i2;
        int i3;
        int s;
        int i4;
        View c;
        int i5 = this.q.i();
        int i6 = 0;
        boolean z = i5 != 1073741824;
        int i7 = r() > 0 ? this.K[this.J] : 0;
        if (z) {
            y1();
        }
        boolean z2 = y56Var.e == 1;
        int i8 = this.J;
        if (!z2) {
            i8 = t1(y56Var.d, wh2Var, ka9Var) + u1(y56Var.d, wh2Var, ka9Var);
        }
        int i9 = 0;
        while (i9 < this.J && y56Var.b(ka9Var) && i8 > 0) {
            int i10 = y56Var.d;
            int u1 = u1(i10, wh2Var, ka9Var);
            if (u1 > this.J) {
                kr5.i(ck9.l(ks2.p("Item at position ", i10, " requires ", u1, " spans but GridLayoutManager has only "), this.J, " spans."));
                return;
            }
            i8 -= u1;
            if (i8 < 0 || (c = y56Var.c(wh2Var)) == null) {
                break;
            }
            this.L[i9] = c;
            i9++;
        }
        o1(i9, wh2Var, ka9Var, z2);
        float f = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            View view = this.L[i12];
            if (y56Var.k == null) {
                if (z2) {
                    a(-1, view, false);
                } else {
                    a(0, view, false);
                }
            } else if (z2) {
                a(-1, view, true);
            } else {
                a(0, view, true);
            }
            c(view, this.P);
            v1(i5, view, false);
            int b = this.q.b(view);
            if (b > i11) {
                i11 = b;
            }
            float c2 = (this.q.c(view) * 1.0f) / ((q65) view.getLayoutParams()).f;
            if (c2 > f) {
                f = c2;
            }
        }
        if (z) {
            this.K = p1(this.J, Math.max(Math.round(f * this.J), i7), this.K);
            i11 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                View view2 = this.L[i13];
                v1(TLObject.FLAG_30, view2, true);
                int b2 = this.q.b(view2);
                if (b2 > i11) {
                    i11 = b2;
                }
            }
        }
        for (int i14 = 0; i14 < i9; i14++) {
            View view3 = this.L[i14];
            if (this.q.b(view3) != i11) {
                q65 q65Var = (q65) view3.getLayoutParams();
                Rect rect = q65Var.b;
                int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) q65Var).topMargin + ((ViewGroup.MarginLayoutParams) q65Var).bottomMargin;
                int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) q65Var).leftMargin + ((ViewGroup.MarginLayoutParams) q65Var).rightMargin;
                int r1 = r1(q65Var.e, q65Var.f);
                if (this.o) {
                    i4 = y99.s(false, r1, TLObject.FLAG_30, i16, ((ViewGroup.MarginLayoutParams) q65Var).width);
                    s = View.MeasureSpec.makeMeasureSpec(i11 - i15, TLObject.FLAG_30);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, TLObject.FLAG_30);
                    s = y99.s(false, r1, TLObject.FLAG_30, i15, ((ViewGroup.MarginLayoutParams) q65Var).height);
                    i4 = makeMeasureSpec;
                }
                w1(i4, s, view3, true);
            }
        }
        x56Var.a = i11;
        boolean z3 = this.o;
        int i17 = y56Var.f;
        int i18 = y56Var.b;
        if (!z3) {
            if (i17 == -1) {
                i = i18 - i11;
                i2 = i18;
                i18 = 0;
            } else {
                int i19 = i11 + i18;
                i = i18;
                i18 = 0;
                i2 = i19;
            }
            i3 = i18;
        } else if (i17 == -1) {
            int i20 = i18 - i11;
            i3 = i18;
            i2 = 0;
            i18 = i20;
            i = 0;
        } else {
            i3 = i11 + i18;
            i = 0;
            i2 = 0;
        }
        while (true) {
            View[] viewArr = this.L;
            if (i6 >= i9) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view4 = viewArr[i6];
            q65 q65Var2 = (q65) view4.getLayoutParams();
            if (!this.o) {
                i18 = E() + this.K[q65Var2.e];
                i3 = this.q.c(view4) + i18;
            } else if (X0()) {
                int C = C() + this.K[this.J - q65Var2.e];
                i2 = C;
                i = C - this.q.c(view4);
            } else {
                i = C() + this.K[q65Var2.e];
                i2 = this.q.c(view4) + i;
            }
            y99.N(view4, i, i18, i2, i3);
            if (q65Var2.a.j() || q65Var2.a.m()) {
                x56Var.c = true;
            }
            x56Var.d |= view4.hasFocusable();
            i6++;
        }
    }

    @Override // y99
    public void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.O.j();
        ((SparseIntArray) this.O.b).clear();
    }

    @Override // a66
    public final void Z0(wh2 wh2Var, ka9 ka9Var, w56 w56Var, int i) {
        y1();
        if (ka9Var.b() > 0 && !ka9Var.g) {
            boolean z = i == 1;
            int t1 = t1(w56Var.b, wh2Var, ka9Var);
            if (z) {
                while (t1 > 0) {
                    int i2 = w56Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    w56Var.b = i3;
                    t1 = t1(i3, wh2Var, ka9Var);
                }
            } else {
                int b = ka9Var.b() - 1;
                int i4 = w56Var.b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int t12 = t1(i5, wh2Var, ka9Var);
                    if (t12 <= t1) {
                        break;
                    }
                    i4 = i5;
                    t1 = t12;
                }
                w56Var.b = i4;
            }
        }
        q1();
    }

    @Override // a66, y99
    public void a0(wh2 wh2Var, ka9 ka9Var) {
        boolean z = ka9Var.g;
        SparseIntArray sparseIntArray = this.N;
        SparseIntArray sparseIntArray2 = this.M;
        if (z) {
            int r = r();
            for (int i = 0; i < r; i++) {
                q65 q65Var = (q65) q(i).getLayoutParams();
                int b = q65Var.b();
                sparseIntArray2.put(b, q65Var.f);
                sparseIntArray.put(b, q65Var.e);
            }
        }
        super.a0(wh2Var, ka9Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // a66, y99
    public final void b0(ka9 ka9Var) {
        super.b0(ka9Var);
        this.I = false;
    }

    @Override // y99
    public final boolean f(z99 z99Var) {
        return z99Var instanceof q65;
    }

    @Override // a66, y99
    public final int h(ka9 ka9Var) {
        return B0(ka9Var);
    }

    @Override // a66, y99
    public final int i(ka9 ka9Var) {
        return C0(ka9Var);
    }

    @Override // a66, y99
    public int k(ka9 ka9Var) {
        return B0(ka9Var);
    }

    @Override // a66
    public final void k1(boolean z) {
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // a66, y99
    public int l(ka9 ka9Var) {
        return C0(ka9Var);
    }

    @Override // a66, y99
    public final int l0(int i, wh2 wh2Var, ka9 ka9Var) {
        y1();
        q1();
        return super.l0(i, wh2Var, ka9Var);
    }

    @Override // y99
    public final z99 n() {
        return !this.o ? new q65(-2, -1) : new q65(-1, -2);
    }

    @Override // a66, y99
    public int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        y1();
        q1();
        return super.n0(i, wh2Var, ka9Var);
    }

    @Override // y99
    public final z99 o(Context context, AttributeSet attributeSet) {
        q65 q65Var = new q65(context, attributeSet);
        q65Var.e = -1;
        q65Var.f = 0;
        return q65Var;
    }

    public final void o1(int i, wh2 wh2Var, ka9 ka9Var, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i4 = 1;
            i3 = i;
            i2 = 0;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.L[i2];
            q65 q65Var = (q65) view.getLayoutParams();
            int u1 = u1(((z99) view.getLayoutParams()).b(), wh2Var, ka9Var);
            q65Var.f = u1;
            q65Var.e = i5;
            i5 += u1;
            i2 += i4;
        }
    }

    @Override // y99
    public final z99 p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            q65 q65Var = new q65((ViewGroup.MarginLayoutParams) layoutParams);
            q65Var.e = -1;
            q65Var.f = 0;
            return q65Var;
        }
        q65 q65Var2 = new q65(layoutParams);
        q65Var2.e = -1;
        q65Var2.f = 0;
        return q65Var2;
    }

    public int[] p1(int i, int i2, int[] iArr) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override // y99
    public final void q0(Rect rect, int i, int i2) {
        int g;
        int g2;
        if (this.K == null) {
            super.q0(rect, i, i2);
        }
        int D = D() + C();
        int B = B() + E();
        if (this.o) {
            int height = rect.height() + B;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = zjc.a;
            g2 = y99.g(i2, height, recyclerView.getMinimumHeight());
            int[] iArr = this.K;
            g = y99.g(i, iArr[iArr.length - 1] + D, this.b.getMinimumWidth());
        } else {
            int width = rect.width() + D;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = zjc.a;
            g = y99.g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.K;
            g2 = y99.g(i2, iArr2[iArr2.length - 1] + B, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(g, g2);
    }

    public final void q1() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    public final int r1(int i, int i2) {
        if (!this.o || !X0()) {
            int[] iArr = this.K;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.K;
        int i3 = this.J - i;
        return iArr2[i3] - iArr2[i3 - i2];
    }

    public final int s1(int i, wh2 wh2Var, ka9 ka9Var) {
        if (!ka9Var.g) {
            return this.O.g(i, this.J);
        }
        int b = wh2Var.b(i);
        if (b != -1) {
            return this.O.g(b, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    public final int t1(int i, wh2 wh2Var, ka9 ka9Var) {
        if (!ka9Var.g) {
            return this.O.h(i, this.J);
        }
        int i2 = this.N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = wh2Var.b(i);
        if (b != -1) {
            return this.O.h(b, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // y99
    public int u(wh2 wh2Var, ka9 ka9Var) {
        if (this.o) {
            return this.J;
        }
        if (ka9Var.b() < 1) {
            return 0;
        }
        return s1(ka9Var.b() - 1, wh2Var, ka9Var) + 1;
    }

    public final int u1(int i, wh2 wh2Var, ka9 ka9Var) {
        if (!ka9Var.g) {
            return this.O.i(i);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = wh2Var.b(i);
        if (b != -1) {
            return this.O.i(b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public void v1(int i, View view, boolean z) {
        int i2;
        int i3;
        q65 q65Var = (q65) view.getLayoutParams();
        Rect rect = q65Var.b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) q65Var).topMargin + ((ViewGroup.MarginLayoutParams) q65Var).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) q65Var).leftMargin + ((ViewGroup.MarginLayoutParams) q65Var).rightMargin;
        int r1 = r1(q65Var.e, q65Var.f);
        if (this.o) {
            i3 = y99.s(false, r1, i, i5, ((ViewGroup.MarginLayoutParams) q65Var).width);
            i2 = y99.s(true, this.q.k(), this.l, i4, ((ViewGroup.MarginLayoutParams) q65Var).height);
        } else {
            int s = y99.s(false, r1, i, i4, ((ViewGroup.MarginLayoutParams) q65Var).height);
            int s2 = y99.s(true, this.q.k(), this.k, i5, ((ViewGroup.MarginLayoutParams) q65Var).width);
            i2 = s;
            i3 = s2;
        }
        w1(i3, i2, view, z);
    }

    public final void w1(int i, int i2, View view, boolean z) {
        z99 z99Var = (z99) view.getLayoutParams();
        if (z ? (this.g && y99.M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) z99Var).width) && y99.M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) z99Var).height)) ? false : true : t0(view, i, i2, z99Var)) {
            view.measure(i, i2);
        }
    }

    @Override // a66, y99
    public boolean x0() {
        return this.B == null && !this.I;
    }

    public final void x1(int i) {
        if (i == this.J) {
            return;
        }
        this.I = true;
        if (i < 1) {
            kr5.i(ck9.k(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.J = i;
        this.O.j();
        k0();
    }

    public final void y1() {
        int B;
        int E;
        if (this.o) {
            B = this.m - D();
            E = C();
        } else {
            B = this.n - B();
            E = E();
        }
        int i = B - E;
        this.K = p1(this.J, i, this.K);
    }

    @Override // a66
    public final void z0(ka9 ka9Var, y56 y56Var, on onVar) {
        int i = this.J;
        for (int i2 = 0; i2 < this.J && y56Var.b(ka9Var) && i > 0; i2++) {
            int i3 = y56Var.d;
            onVar.b(i3, Math.max(0, y56Var.g));
            i -= this.O.i(i3);
            y56Var.d += y56Var.e;
        }
    }

    public r65(int i, boolean z) {
        super(1, z);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new id3((byte) 1);
        this.P = new Rect();
        x1(i);
    }
}
