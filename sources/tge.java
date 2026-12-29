// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tge {
    public final boolean a;
    public cc7 d;
    public cc7 f;
    public cc7 h;
    public int[] j;
    public int[] l;
    public rge[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ che x;
    public int b = TLObject.FLAG_31;
    public int c = TLObject.FLAG_31;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final zge v = new zge(0);
    public final zge w = new zge(-100000);

    public tge(che cheVar, boolean z) {
        this.x = cheVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, xge xgeVar, zge zgeVar, boolean z) {
        if (xgeVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((rge) obj).a.equals(xgeVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new rge(xgeVar, zgeVar));
        }
    }

    public static boolean m(int[] iArr, rge rgeVar) {
        if (!rgeVar.c) {
            return false;
        }
        xge xgeVar = rgeVar.a;
        int i = xgeVar.a;
        int i2 = xgeVar.b;
        int i3 = iArr[i] + rgeVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(cc7 cc7Var, boolean z) {
        for (zge zgeVar : (zge[]) ((Object[]) cc7Var.d)) {
            zgeVar.a = TLObject.FLAG_31;
        }
        uge[] ugeVarArr = (uge[]) ((Object[]) f().d);
        for (int i = 0; i < ugeVarArr.length; i++) {
            int d = ugeVarArr[i].d(z);
            zge zgeVar2 = (zge) ((Object[]) cc7Var.d)[((int[]) cc7Var.b)[i]];
            int i2 = zgeVar2.a;
            if (!z) {
                d = -d;
            }
            zgeVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        che cheVar = this.x;
        int childCount = cheVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            wge e = cheVar.e(i);
            yge ygeVar = e.a;
            boolean z2 = this.a;
            xge xgeVar = (z2 ? ygeVar.b : ygeVar.a).b;
            int i2 = z ? xgeVar.a : xgeVar.b;
            iArr[i2] = Math.max(iArr[i2], cheVar.g(e, z2, z));
        }
    }

    public final cc7 c(boolean z) {
        xge xgeVar;
        sge sgeVar = new sge(xge.class, zge.class);
        ahe[] aheVarArr = (ahe[]) ((Object[]) f().c);
        int length = aheVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                xgeVar = aheVarArr[i].b;
            } else {
                xge xgeVar2 = aheVarArr[i].b;
                xgeVar = new xge(xgeVar2.b, xgeVar2.a);
            }
            zge zgeVar = new zge();
            zgeVar.a = TLObject.FLAG_31;
            sgeVar.add(Pair.create(xgeVar, zgeVar));
        }
        return sgeVar.c();
    }

    public final rge[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            cc7 cc7Var = this.f;
            if (cc7Var == null) {
                cc7Var = c(true);
                this.f = cc7Var;
            }
            if (!this.g) {
                a(cc7Var, true);
                this.g = true;
            }
            cc7 cc7Var2 = this.f;
            int i = 0;
            while (true) {
                xge[] xgeVarArr = (xge[]) ((Object[]) cc7Var2.c);
                if (i >= xgeVarArr.length) {
                    break;
                }
                j(arrayList, xgeVarArr[i], ((zge[]) ((Object[]) cc7Var2.d))[i], false);
                i++;
            }
            cc7 cc7Var3 = this.h;
            if (cc7Var3 == null) {
                cc7Var3 = c(false);
                this.h = cc7Var3;
            }
            if (!this.i) {
                a(cc7Var3, false);
                this.i = true;
            }
            cc7 cc7Var4 = this.h;
            int i2 = 0;
            while (true) {
                xge[] xgeVarArr2 = (xge[]) ((Object[]) cc7Var4.c);
                if (i2 >= xgeVarArr2.length) {
                    break;
                }
                j(arrayList2, xgeVarArr2[i2], ((zge[]) ((Object[]) cc7Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new xge(i3, i4), new zge(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new xge(0, e), this.v, false);
            j(arrayList2, new xge(e, 0), this.w, false);
            rge[] q = q(arrayList);
            rge[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(rge[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (rge[]) objArr;
        }
        if (!this.o) {
            cc7 cc7Var5 = this.f;
            if (cc7Var5 == null) {
                cc7Var5 = c(true);
                this.f = cc7Var5;
            }
            if (!this.g) {
                a(cc7Var5, true);
                this.g = true;
            }
            cc7 cc7Var6 = this.h;
            if (cc7Var6 == null) {
                cc7Var6 = c(false);
                this.h = cc7Var6;
            }
            if (!this.i) {
                a(cc7Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        che.h("Table grid count out of bounds");
        throw null;
    }

    public final cc7 f() {
        ahe aheVar;
        int i;
        Object qgeVar;
        cc7 cc7Var = this.d;
        boolean z = this.a;
        che cheVar = this.x;
        if (cc7Var == null) {
            sge sgeVar = new sge(ahe.class, uge.class);
            int childCount = cheVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                yge ygeVar = cheVar.e(i2).a;
                ahe aheVar2 = z ? ygeVar.b : ygeVar.a;
                ahe aheVar3 = ahe.e;
                switch (aheVar2.a(z).a) {
                    case 3:
                        qgeVar = new qge();
                        break;
                    default:
                        qgeVar = new uge();
                        break;
                }
                sgeVar.add(Pair.create(aheVar2, qgeVar));
            }
            cc7Var = sgeVar.c();
            this.d = cc7Var;
        }
        if (!this.e) {
            for (uge ugeVar : (uge[]) ((Object[]) cc7Var.d)) {
                ugeVar.c();
            }
            int childCount2 = cheVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                wge e = cheVar.e(i3);
                yge ygeVar2 = e.a;
                if (z) {
                    aheVar = ygeVar2.b;
                    i = e.k;
                } else {
                    aheVar = ygeVar2.a;
                    i = e.l;
                }
                int f = cheVar.f(e, z, false) + cheVar.f(e, z, true) + i;
                float f2 = aheVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                cc7 cc7Var2 = this.d;
                uge ugeVar2 = (uge) ((Object[]) cc7Var2.d)[((int[]) cc7Var2.b)[i3]];
                ugeVar2.c &= (aheVar.c == che.a0 && f2 == 0.0f) ? 0 : 2;
                int a = aheVar.a(z).a(e, i4);
                ugeVar2.b(a, i4 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        boolean z;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            che cheVar = this.x;
            if (!z2) {
                int childCount = cheVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    yge ygeVar = cheVar.e(i).a;
                    if ((z3 ? ygeVar.b : ygeVar.a).d != 0.0f) {
                        z = true;
                        break;
                    }
                    i++;
                }
                this.r = z;
                this.s = true;
            }
            if (this.r) {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[cheVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (cheVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = cheVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        yge ygeVar2 = cheVar.e(i2).a;
                        f += (z3 ? ygeVar2.b : ygeVar2.a).d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            } else {
                p(d(), iArr, true);
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        int i = this.c;
        int i2 = TLObject.FLAG_31;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        che cheVar = this.x;
        int childCount = cheVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            yge ygeVar = cheVar.e(i4).a;
            xge xgeVar = (this.a ? ygeVar.b : ygeVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, xgeVar.a), xgeVar.b), xgeVar.a());
        }
        if (i3 != -1) {
            i2 = i3;
        }
        int max = Math.max(0, i2);
        this.c = max;
        return max;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        zge zgeVar = this.w;
        zge zgeVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            zgeVar2.a = 0;
            zgeVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            zgeVar2.a = 0;
            zgeVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        zgeVar2.a = size;
        zgeVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = TLObject.FLAG_31;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        if (i == Integer.MIN_VALUE || i >= h()) {
            this.b = i;
        } else {
            che.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        che cheVar = this.x;
        int childCount = cheVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            yge ygeVar = cheVar.e(i2).a;
            float f2 = (this.a ? ygeVar.b : ygeVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(rge[] rgeVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < rgeVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (rge rgeVar : rgeVarArr) {
                    z2 |= m(iArr, rgeVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[rgeVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = rgeVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, rgeVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= rgeVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    rge rgeVar2 = rgeVarArr[i5];
                    xge xgeVar = rgeVar2.a;
                    if (xgeVar.a >= xgeVar.b) {
                        rgeVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final rge[] q(ArrayList arrayList) {
        fs6 fs6Var = new fs6(this, (rge[]) arrayList.toArray(new rge[0]));
        int length = ((rge[][]) fs6Var.d).length;
        for (int i = 0; i < length; i++) {
            fs6Var.D(i);
        }
        return (rge[]) fs6Var.c;
    }
}
