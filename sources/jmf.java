// default package

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jmf extends df9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jmf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // df9
    public final void a() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                break;
        }
    }

    @Override // df9
    public final void c() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                break;
        }
    }

    @Override // df9
    public final void d() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                break;
        }
    }

    @Override // df9
    public final void e() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                break;
        }
    }

    @Override // df9
    public final void g() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                xx6 xx6Var = (xx6) obj;
                long d = xx6Var.d();
                if (d != xx6Var.b) {
                    xx6Var.b = d;
                    xx6Var.b();
                    if (xx6Var.b != 0) {
                        xx6Var.c();
                        break;
                    }
                }
                break;
            case 2:
                ((rrf) obj).b();
                break;
        }
    }

    @Override // df9
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                mhe mheVar = ((me1) this.b).l;
                if (mheVar != null) {
                    tsf M = ((rn2) mheVar.b).M();
                    vif vifVar = new vif(str);
                    vifVar.b = j;
                    vifVar.c = i;
                    vifVar.d = j2;
                    vifVar.e = j3;
                    ukf ukfVar = new ukf(vifVar);
                    ukfVar.f = M.h;
                    M.d.add(ukfVar);
                    break;
                }
                break;
        }
    }

    @Override // df9
    public final void i(int[] iArr) {
        switch (this.a) {
            case 1:
                xx6 xx6Var = (xx6) this.b;
                ArrayList c = qe1.c(iArr);
                if (!xx6Var.d.equals(c)) {
                    xx6Var.h();
                    xx6Var.f.evictAll();
                    xx6Var.g.clear();
                    xx6Var.d = c;
                    xx6.a(xx6Var);
                    xx6Var.f();
                    xx6Var.e();
                    break;
                }
                break;
        }
    }

    @Override // df9
    public final void j(int[] iArr, int i) {
        int i2;
        switch (this.a) {
            case 1:
                xx6 xx6Var = (xx6) this.b;
                if (i == 0) {
                    i2 = xx6Var.d.size();
                } else {
                    i2 = xx6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((xx6) this.b).c();
                        return;
                    }
                }
                ((xx6) this.b).h();
                ((xx6) this.b).d.addAll(i2, qe1.c(iArr));
                xx6.a((xx6) this.b);
                xx6 xx6Var2 = (xx6) this.b;
                synchronized (xx6Var2.m) {
                    Iterator it = xx6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((xx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override // df9
    public final void k(ay6[] ay6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                xx6 xx6Var = (xx6) this.b;
                SparseIntArray sparseIntArray = xx6Var.e;
                ArrayList arrayList = xx6Var.g;
                arrayList.clear();
                int i = 0;
                for (ay6 ay6Var : ay6VarArr) {
                    int i2 = ay6Var.b;
                    xx6Var.f.put(Integer.valueOf(i2), ay6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        xx6Var.c();
                        break;
                    } else {
                        hashSet.add(Integer.valueOf(i3));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    int i4 = sparseIntArray.get(((Integer) obj).intValue(), -1);
                    if (i4 != -1) {
                        hashSet.add(Integer.valueOf(i4));
                    }
                }
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(hashSet);
                Collections.sort(arrayList2);
                xx6Var.h();
                qe1.e(arrayList2);
                xx6Var.g();
                xx6Var.e();
                break;
        }
    }

    @Override // df9
    public final void l(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((xx6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((xx6) this.b).e.get(i, -1);
                    xx6 xx6Var = (xx6) this.b;
                    if (i2 == -1) {
                        xx6Var.c();
                        return;
                    } else {
                        xx6Var.e.delete(i);
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Collections.sort(arrayList);
                ((xx6) this.b).h();
                ((xx6) this.b).d.removeAll(qe1.c(iArr));
                xx6.a((xx6) this.b);
                xx6 xx6Var2 = (xx6) this.b;
                qe1.e(arrayList);
                synchronized (xx6Var2.m) {
                    Iterator it = xx6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((xx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override // df9
    public final void m(ArrayList arrayList, ArrayList arrayList2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                if (i == 0) {
                    ((xx6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    xx6 xx6Var = (xx6) this.b;
                    if (isEmpty) {
                        ii6 ii6Var = xx6Var.a;
                        Log.w(ii6Var.a, ii6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (xx6Var.e.get(i, -1) == -1) {
                        xx6 xx6Var2 = (xx6) this.b;
                        xx6Var2.e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((xx6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((xx6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((xx6) this.b).h();
                xx6 xx6Var3 = (xx6) this.b;
                xx6Var3.d = arrayList;
                xx6.a(xx6Var3);
                xx6 xx6Var4 = (xx6) this.b;
                synchronized (xx6Var4.m) {
                    Iterator it = xx6Var4.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((xx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override // df9
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                xx6 xx6Var = (xx6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    xx6Var.f.remove(Integer.valueOf(i2));
                    int i3 = xx6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        xx6Var.c();
                        break;
                    } else {
                        i = ig4.g(i3, i, 1, arrayList);
                    }
                }
                Collections.sort(arrayList);
                xx6Var.h();
                qe1.e(arrayList);
                xx6Var.g();
                xx6Var.e();
                break;
        }
    }

    @Override // df9
    public final void o() {
        switch (this.a) {
            case 1:
                ((xx6) this.b).c();
                break;
        }
    }
}
