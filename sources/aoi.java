// default package

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aoi extends oa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aoi(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oa9
    public final void a() {
        switch (this.a) {
            case 2:
                ((iti) this.b).b();
                break;
        }
    }

    @Override // oa9
    public final void c() {
        switch (this.a) {
            case 2:
                ((iti) this.b).b();
                break;
        }
    }

    @Override // oa9
    public final void d() {
        switch (this.a) {
            case 2:
                ((iti) this.b).b();
                break;
        }
    }

    @Override // oa9
    public final void e() {
        switch (this.a) {
            case 2:
                ((iti) this.b).b();
                break;
        }
    }

    @Override // oa9
    public final void g() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                cu6 cu6Var = (cu6) obj;
                long e = cu6Var.e();
                if (e != cu6Var.a) {
                    cu6Var.a = e;
                    cu6Var.c();
                    if (cu6Var.a != 0) {
                        cu6Var.d();
                        break;
                    }
                }
                break;
            case 2:
                ((iti) obj).b();
                break;
        }
    }

    @Override // oa9
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                abb abbVar = ((ie1) this.b).l;
                if (abbVar != null) {
                    kui R = ((ll2) abbVar.b).R();
                    oki okiVar = new oki(str);
                    okiVar.b = j;
                    okiVar.c = i;
                    okiVar.d = j2;
                    okiVar.e = j3;
                    mmi mmiVar = new mmi(okiVar);
                    mmiVar.f = R.h;
                    R.d.add(mmiVar);
                    break;
                }
                break;
        }
    }

    @Override // oa9
    public final void i(int[] iArr) {
        switch (this.a) {
            case 1:
                cu6 cu6Var = (cu6) this.b;
                ArrayList c = me1.c(iArr);
                if (!((ArrayList) cu6Var.d).equals(c)) {
                    cu6Var.i();
                    ((boi) cu6Var.f).evictAll();
                    ((ArrayList) cu6Var.g).clear();
                    cu6Var.d = c;
                    cu6.b(cu6Var);
                    cu6Var.g();
                    cu6Var.f();
                    break;
                }
                break;
        }
    }

    @Override // oa9
    public final void j(int[] iArr, int i) {
        int i2;
        switch (this.a) {
            case 1:
                cu6 cu6Var = (cu6) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) cu6Var.d).size();
                } else {
                    i2 = ((SparseIntArray) cu6Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((cu6) this.b).d();
                        return;
                    }
                }
                ((cu6) this.b).i();
                ((ArrayList) ((cu6) this.b).d).addAll(i2, me1.c(iArr));
                cu6.b((cu6) this.b);
                cu6 cu6Var2 = (cu6) this.b;
                synchronized (((Set) cu6Var2.m)) {
                    Iterator it = ((Set) cu6Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((cu6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override // oa9
    public final void k(nv6[] nv6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                cu6 cu6Var = (cu6) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) cu6Var.e;
                ArrayList arrayList = (ArrayList) cu6Var.g;
                arrayList.clear();
                int i = 0;
                for (nv6 nv6Var : nv6VarArr) {
                    int i2 = nv6Var.b;
                    ((boi) cu6Var.f).put(Integer.valueOf(i2), nv6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        cu6Var.d();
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
                cu6Var.i();
                me1.e(arrayList2);
                cu6Var.h();
                cu6Var.f();
                break;
        }
    }

    @Override // oa9
    public final void l(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((boi) ((cu6) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((cu6) this.b).e).get(i, -1);
                    cu6 cu6Var = (cu6) this.b;
                    if (i2 == -1) {
                        cu6Var.d();
                        return;
                    } else {
                        ((SparseIntArray) cu6Var.e).delete(i);
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Collections.sort(arrayList);
                ((cu6) this.b).i();
                ((ArrayList) ((cu6) this.b).d).removeAll(me1.c(iArr));
                cu6.b((cu6) this.b);
                cu6 cu6Var2 = (cu6) this.b;
                me1.e(arrayList);
                synchronized (((Set) cu6Var2.m)) {
                    Iterator it = ((Set) cu6Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((cu6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override // oa9
    public final void m(ArrayList arrayList, ArrayList arrayList2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                if (i == 0) {
                    ((ArrayList) ((cu6) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    cu6 cu6Var = (cu6) this.b;
                    if (isEmpty) {
                        dg6 dg6Var = (dg6) cu6Var.b;
                        Log.w(dg6Var.a, dg6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) cu6Var.e).get(i, -1) == -1) {
                        cu6 cu6Var2 = (cu6) this.b;
                        ((SparseIntArray) cu6Var2.e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((cu6) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((cu6) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((cu6) this.b).i();
                cu6 cu6Var3 = (cu6) this.b;
                cu6Var3.d = arrayList;
                cu6.b(cu6Var3);
                cu6 cu6Var4 = (cu6) this.b;
                synchronized (((Set) cu6Var4.m)) {
                    Iterator it = ((Set) cu6Var4.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((cu6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override // oa9
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                cu6 cu6Var = (cu6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((boi) cu6Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) cu6Var.e).get(i2, -1);
                    if (i3 == -1) {
                        cu6Var.d();
                        break;
                    } else {
                        i = tm6.i(i3, i, 1, arrayList);
                    }
                }
                Collections.sort(arrayList);
                cu6Var.i();
                me1.e(arrayList);
                cu6Var.h();
                cu6Var.f();
                break;
        }
    }

    @Override // oa9
    public final void o() {
        switch (this.a) {
            case 1:
                ((cu6) this.b).d();
                break;
        }
    }
}
