// default package

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class flh extends fq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ flh(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fq9
    public final void a() {
        switch (this.a) {
            case 2:
                ((oqh) this.b).b();
                break;
        }
    }

    @Override // fq9
    public final void c() {
        switch (this.a) {
            case 2:
                ((oqh) this.b).b();
                break;
        }
    }

    @Override // fq9
    public final void d() {
        switch (this.a) {
            case 2:
                ((oqh) this.b).b();
                break;
        }
    }

    @Override // fq9
    public final void e() {
        switch (this.a) {
            case 2:
                ((oqh) this.b).b();
                break;
        }
    }

    @Override // fq9
    public final void g() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                k57 k57Var = (k57) obj;
                long e = k57Var.e();
                if (e != k57Var.a) {
                    k57Var.a = e;
                    k57Var.c();
                    if (k57Var.a != 0) {
                        k57Var.d();
                        break;
                    }
                }
                break;
            case 2:
                ((oqh) obj).b();
                break;
        }
    }

    @Override // fq9
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                hde hdeVar = ((kg1) this.b).l;
                if (hdeVar != null) {
                    qrh L = ((iq2) hdeVar.b).L();
                    rhh rhhVar = new rhh(str);
                    rhhVar.b = j;
                    rhhVar.c = i;
                    rhhVar.d = j2;
                    rhhVar.e = j3;
                    qjh qjhVar = new qjh(rhhVar);
                    qjhVar.f = L.h;
                    L.d.add(qjhVar);
                    break;
                }
                break;
        }
    }

    @Override // fq9
    public final void i(int[] iArr) {
        switch (this.a) {
            case 1:
                k57 k57Var = (k57) this.b;
                ArrayList c = og1.c(iArr);
                if (!((ArrayList) k57Var.d).equals(c)) {
                    k57Var.i();
                    ((glh) k57Var.f).evictAll();
                    ((ArrayList) k57Var.g).clear();
                    k57Var.d = c;
                    k57.b(k57Var);
                    k57Var.g();
                    k57Var.f();
                    break;
                }
                break;
        }
    }

    @Override // fq9
    public final void j(int[] iArr, int i) {
        int i2;
        switch (this.a) {
            case 1:
                k57 k57Var = (k57) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) k57Var.d).size();
                } else {
                    i2 = ((SparseIntArray) k57Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((k57) this.b).d();
                        return;
                    }
                }
                ((k57) this.b).i();
                ((ArrayList) ((k57) this.b).d).addAll(i2, og1.c(iArr));
                k57.b((k57) this.b);
                k57 k57Var2 = (k57) this.b;
                synchronized (((Set) k57Var2.m)) {
                    Iterator it = ((Set) k57Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((k57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override // fq9
    public final void k(u67[] u67VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                k57 k57Var = (k57) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) k57Var.e;
                ArrayList arrayList = (ArrayList) k57Var.g;
                arrayList.clear();
                int i = 0;
                for (u67 u67Var : u67VarArr) {
                    int i2 = u67Var.b;
                    ((glh) k57Var.f).put(Integer.valueOf(i2), u67Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        k57Var.d();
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
                k57Var.i();
                og1.e(arrayList2);
                k57Var.h();
                k57Var.f();
                break;
        }
    }

    @Override // fq9
    public final void l(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((glh) ((k57) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((k57) this.b).e).get(i, -1);
                    k57 k57Var = (k57) this.b;
                    if (i2 == -1) {
                        k57Var.d();
                        return;
                    } else {
                        ((SparseIntArray) k57Var.e).delete(i);
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Collections.sort(arrayList);
                ((k57) this.b).i();
                ((ArrayList) ((k57) this.b).d).removeAll(og1.c(iArr));
                k57.b((k57) this.b);
                k57 k57Var2 = (k57) this.b;
                og1.e(arrayList);
                synchronized (((Set) k57Var2.m)) {
                    Iterator it = ((Set) k57Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((k57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override // fq9
    public final void m(ArrayList arrayList, ArrayList arrayList2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                if (i == 0) {
                    ((ArrayList) ((k57) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    k57 k57Var = (k57) this.b;
                    if (isEmpty) {
                        jr6 jr6Var = (jr6) k57Var.b;
                        Log.w(jr6Var.a, jr6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) k57Var.e).get(i, -1) == -1) {
                        k57 k57Var2 = (k57) this.b;
                        ((SparseIntArray) k57Var2.e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((k57) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((k57) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((k57) this.b).i();
                k57 k57Var3 = (k57) this.b;
                k57Var3.d = arrayList;
                k57.b(k57Var3);
                k57 k57Var4 = (k57) this.b;
                synchronized (((Set) k57Var4.m)) {
                    Iterator it = ((Set) k57Var4.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((k57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override // fq9
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                k57 k57Var = (k57) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((glh) k57Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) k57Var.e).get(i2, -1);
                    if (i3 == -1) {
                        k57Var.d();
                        break;
                    } else {
                        i = cz6.f(i3, i, 1, arrayList);
                    }
                }
                Collections.sort(arrayList);
                k57Var.i();
                og1.e(arrayList);
                k57Var.h();
                k57Var.f();
                break;
        }
    }

    @Override // fq9
    public final void o() {
        switch (this.a) {
            case 1:
                ((k57) this.b).d();
                break;
        }
    }
}
