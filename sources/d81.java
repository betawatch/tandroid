// default package

import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d81 {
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

    public d81(boolean z) {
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
            if (((c81) arrayList.get(i2)).d == i && !this.j.contains(arrayList.get(i2))) {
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
            long j = ((c81) it.next()).b;
            if (j != 0) {
                hashSet.add(Long.valueOf(j));
            }
        }
        HashSet hashSet3 = this.l;
        hashSet3.clear();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            t71 t71Var = (t71) this.c.get(((Long) it2.next()).longValue());
            if (t71Var != null) {
                SparseArray sparseArray = t71Var.d;
                int i = 0;
                while (true) {
                    if (i >= sparseArray.size()) {
                        hashSet3.add(Long.valueOf(t71Var.a));
                        break;
                    }
                    ArrayList arrayList = ((u71) sparseArray.valueAt(i)).b;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!hashSet2.contains((c81) obj)) {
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

    public final void g(c81 c81Var, boolean z) {
        long j = c81Var.c;
        if (!z) {
            j = -j;
        }
        byte b = c81Var.d;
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

    public final void i(c81 c81Var) {
        HashSet hashSet = this.j;
        if (hashSet.contains(c81Var)) {
            hashSet.remove(c81Var);
            g(c81Var, false);
            this.k -= c81Var.c;
            a(c81Var.d, false);
        } else {
            hashSet.add(c81Var);
            g(c81Var, true);
            this.k += c81Var.c;
            a(c81Var.d, true);
        }
        c();
    }
}
