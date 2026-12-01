// default package

import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p71 {
    public final boolean a;
    public long k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public ArrayList b = new ArrayList();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final HashSet i = new HashSet();
    public final HashSet j = new HashSet();
    public final HashSet l = new HashSet();

    public p71(boolean z) {
        this.a = z;
    }

    public final void a(int i, boolean z) {
        if (this.a) {
            if (!z) {
                if (i == 0) {
                    this.m = false;
                    return;
                }
                if (i == 1) {
                    this.n = false;
                    return;
                }
                if (i == 2) {
                    this.o = false;
                    return;
                } else if (i == 3) {
                    this.p = false;
                    return;
                } else {
                    if (i == 4) {
                        this.q = false;
                        return;
                    }
                    return;
                }
            }
            ArrayList arrayList = this.d;
            if (i == 0) {
                this.m = b(i, arrayList);
                return;
            }
            if (i == 1) {
                this.n = b(i, arrayList);
                return;
            }
            if (i == 2) {
                this.o = b(i, this.e);
                return;
            }
            if (i == 3) {
                this.p = b(i, this.f);
            } else if (i == 4) {
                this.q = b(i, this.g);
            } else if (i == 7) {
                b(i, this.h);
            }
        }
    }

    public final boolean b(int i, ArrayList arrayList) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((o71) arrayList.get(i2)).d == i && !this.j.contains(arrayList.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public final void c() {
        if (this.a) {
            return;
        }
        HashSet hashSet = this.i;
        hashSet.clear();
        HashSet hashSet2 = this.j;
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            long j = ((o71) it.next()).b;
            if (j != 0) {
                hashSet.add(Long.valueOf(j));
            }
        }
        HashSet hashSet3 = this.l;
        hashSet3.clear();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            f71 f71Var = (f71) this.c.get(((Long) it2.next()).longValue());
            if (f71Var != null) {
                SparseArray sparseArray = f71Var.d;
                int i = 0;
                while (true) {
                    if (i >= sparseArray.size()) {
                        hashSet3.add(Long.valueOf(f71Var.a));
                        break;
                    }
                    ArrayList arrayList = ((g71) sparseArray.valueAt(i)).b;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!hashSet2.contains((o71) obj)) {
                            break;
                        }
                    }
                    i++;
                }
            }
        }
    }

    public final void d() {
        this.k = 0L;
        this.j.clear();
        this.l.clear();
    }

    public final ArrayList e(int i) {
        if (i == 0 || i == 1) {
            return this.d;
        }
        if (i == 2) {
            return this.e;
        }
        if (i == 3) {
            return this.f;
        }
        if (i == 4) {
            return this.g;
        }
        if (i == 7) {
            return this.h;
        }
        return null;
    }

    public final long f(int i) {
        if (i == 0) {
            return this.r;
        }
        if (i == 1) {
            return this.s;
        }
        if (i == 2) {
            return this.t;
        }
        if (i == 3) {
            return this.u;
        }
        if (i == 4) {
            return this.v;
        }
        return -1L;
    }

    public final void g(o71 o71Var, boolean z) {
        long j = o71Var.c;
        if (!z) {
            j = -j;
        }
        byte b = o71Var.d;
        if (b == 0) {
            this.r += j;
            return;
        }
        if (b == 1) {
            this.s += j;
            return;
        }
        if (b == 2) {
            this.t += j;
        } else if (b == 3) {
            this.u += j;
        } else if (b == 4) {
            this.v += j;
        }
    }

    public final boolean h() {
        if (this.d.isEmpty() && this.e.isEmpty() && this.f.isEmpty()) {
            return this.a || this.b.isEmpty();
        }
        return false;
    }

    public final void i(o71 o71Var) {
        HashSet hashSet = this.j;
        if (hashSet.contains(o71Var)) {
            hashSet.remove(o71Var);
            g(o71Var, false);
            this.k -= o71Var.c;
            a(o71Var.d, false);
        } else {
            hashSet.add(o71Var);
            g(o71Var, true);
            this.k += o71Var.c;
            a(o71Var.d, true);
        }
        c();
    }
}
