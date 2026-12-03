// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mob {
    public final boolean a;
    public ys9 d;
    public ys9 f;
    public ys9 h;
    public int[] j;
    public int[] l;
    public kob[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ wob x;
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
    public final sob v = new sob(0);
    public final sob w = new sob(-100000);

    public mob(wob wobVar, boolean z) {
        this.x = wobVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, qob qobVar, sob sobVar, boolean z) {
        if (qobVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((kob) obj).a.equals(qobVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new kob(qobVar, sobVar));
        }
    }

    public static boolean m(int[] iArr, kob kobVar) {
        if (!kobVar.c) {
            return false;
        }
        qob qobVar = kobVar.a;
        int i = qobVar.a;
        int i2 = qobVar.b;
        int i3 = iArr[i] + kobVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(ys9 ys9Var, boolean z) {
        for (sob sobVar : (sob[]) ((Object[]) ys9Var.d)) {
            sobVar.a = TLObject.FLAG_31;
        }
        nob[] nobVarArr = (nob[]) ((Object[]) f().d);
        for (int i = 0; i < nobVarArr.length; i++) {
            int d = nobVarArr[i].d(z);
            sob sobVar2 = (sob) ((Object[]) ys9Var.d)[((int[]) ys9Var.b)[i]];
            int i2 = sobVar2.a;
            if (!z) {
                d = -d;
            }
            sobVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        wob wobVar = this.x;
        int childCount = wobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            pob e = wobVar.e(i);
            rob robVar = e.a;
            boolean z2 = this.a;
            qob qobVar = (z2 ? robVar.b : robVar.a).b;
            int i2 = z ? qobVar.a : qobVar.b;
            iArr[i2] = Math.max(iArr[i2], wobVar.g(e, z2, z));
        }
    }

    public final ys9 c(boolean z) {
        qob qobVar;
        lob lobVar = new lob(qob.class, sob.class);
        tob[] tobVarArr = (tob[]) ((Object[]) f().c);
        int length = tobVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                qobVar = tobVarArr[i].b;
            } else {
                qob qobVar2 = tobVarArr[i].b;
                qobVar = new qob(qobVar2.b, qobVar2.a);
            }
            sob sobVar = new sob();
            sobVar.a = TLObject.FLAG_31;
            lobVar.add(Pair.create(qobVar, sobVar));
        }
        return lobVar.h();
    }

    public final kob[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ys9 ys9Var = this.f;
            if (ys9Var == null) {
                ys9Var = c(true);
                this.f = ys9Var;
            }
            if (!this.g) {
                a(ys9Var, true);
                this.g = true;
            }
            ys9 ys9Var2 = this.f;
            int i = 0;
            while (true) {
                qob[] qobVarArr = (qob[]) ((Object[]) ys9Var2.c);
                if (i >= qobVarArr.length) {
                    break;
                }
                j(arrayList, qobVarArr[i], ((sob[]) ((Object[]) ys9Var2.d))[i], false);
                i++;
            }
            ys9 ys9Var3 = this.h;
            if (ys9Var3 == null) {
                ys9Var3 = c(false);
                this.h = ys9Var3;
            }
            if (!this.i) {
                a(ys9Var3, false);
                this.i = true;
            }
            ys9 ys9Var4 = this.h;
            int i2 = 0;
            while (true) {
                qob[] qobVarArr2 = (qob[]) ((Object[]) ys9Var4.c);
                if (i2 >= qobVarArr2.length) {
                    break;
                }
                j(arrayList2, qobVarArr2[i2], ((sob[]) ((Object[]) ys9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new qob(i3, i4), new sob(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new qob(0, e), this.v, false);
            j(arrayList2, new qob(e, 0), this.w, false);
            kob[] q = q(arrayList);
            kob[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(kob[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (kob[]) objArr;
        }
        if (!this.o) {
            ys9 ys9Var5 = this.f;
            if (ys9Var5 == null) {
                ys9Var5 = c(true);
                this.f = ys9Var5;
            }
            if (!this.g) {
                a(ys9Var5, true);
                this.g = true;
            }
            ys9 ys9Var6 = this.h;
            if (ys9Var6 == null) {
                ys9Var6 = c(false);
                this.h = ys9Var6;
            }
            if (!this.i) {
                a(ys9Var6, false);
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
        wob.h("Table grid count out of bounds");
        throw null;
    }

    public final ys9 f() {
        tob tobVar;
        int i;
        Object jobVar;
        ys9 ys9Var = this.d;
        boolean z = this.a;
        wob wobVar = this.x;
        if (ys9Var == null) {
            lob lobVar = new lob(tob.class, nob.class);
            int childCount = wobVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                rob robVar = wobVar.e(i2).a;
                tob tobVar2 = z ? robVar.b : robVar.a;
                tob tobVar3 = tob.e;
                switch (tobVar2.a(z).a) {
                    case 3:
                        jobVar = new job();
                        break;
                    default:
                        jobVar = new nob();
                        break;
                }
                lobVar.add(Pair.create(tobVar2, jobVar));
            }
            ys9Var = lobVar.h();
            this.d = ys9Var;
        }
        if (!this.e) {
            for (nob nobVar : (nob[]) ((Object[]) ys9Var.d)) {
                nobVar.c();
            }
            int childCount2 = wobVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                pob e = wobVar.e(i3);
                rob robVar2 = e.a;
                if (z) {
                    tobVar = robVar2.b;
                    i = e.k;
                } else {
                    tobVar = robVar2.a;
                    i = e.l;
                }
                int f = wobVar.f(e, z, false) + wobVar.f(e, z, true) + i;
                float f2 = tobVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                ys9 ys9Var2 = this.d;
                nob nobVar2 = (nob) ((Object[]) ys9Var2.d)[((int[]) ys9Var2.b)[i3]];
                nobVar2.c &= (tobVar.c == wob.U && f2 == 0.0f) ? 0 : 2;
                int a = tobVar.a(z).a(e, i4);
                nobVar2.b(a, i4 - a);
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
            wob wobVar = this.x;
            if (!z2) {
                int childCount = wobVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    rob robVar = wobVar.e(i).a;
                    if ((z3 ? robVar.b : robVar.a).d != 0.0f) {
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
                    iArr2 = new int[wobVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (wobVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = wobVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        rob robVar2 = wobVar.e(i2).a;
                        f += (z3 ? robVar2.b : robVar2.a).d;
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
        wob wobVar = this.x;
        int childCount = wobVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            rob robVar = wobVar.e(i4).a;
            qob qobVar = (this.a ? robVar.b : robVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, qobVar.a), qobVar.b), qobVar.a());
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
        sob sobVar = this.w;
        sob sobVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            sobVar2.a = 0;
            sobVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            sobVar2.a = 0;
            sobVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        sobVar2.a = size;
        sobVar.a = -size;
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
            wob.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        wob wobVar = this.x;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            rob robVar = wobVar.e(i2).a;
            float f2 = (this.a ? robVar.b : robVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(kob[] kobVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < kobVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (kob kobVar : kobVarArr) {
                    z2 |= m(iArr, kobVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[kobVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = kobVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, kobVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= kobVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    kob kobVar2 = kobVarArr[i5];
                    qob qobVar = kobVar2.a;
                    if (qobVar.a >= qobVar.b) {
                        kobVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final kob[] q(ArrayList arrayList) {
        b8c b8cVar = new b8c(this, (kob[]) arrayList.toArray(new kob[0]));
        int length = ((kob[][]) b8cVar.d).length;
        for (int i = 0; i < length; i++) {
            b8cVar.w(i);
        }
        return (kob[]) b8cVar.c;
    }
}
