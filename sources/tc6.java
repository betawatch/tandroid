// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tc6 implements Iterable {
    public final pc6 a;
    public final ab4 c;
    public final sc6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public tc6(pc6 pc6Var, Interpolator interpolator, long j) {
        this.a = pc6Var;
        this.d = new sc6(this, pc6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ab4(0, new fj4((Object) this, (byte) 13), interpolator, j);
        }
    }

    public final void h(float f) {
        sc6 sc6Var = this.d;
        boolean z = sc6Var.a.u(f) || (sc6Var.c.a(f) || (sc6Var.g.a(f) || (sc6Var.f.a(f) || (sc6Var.e.a(f) || (sc6Var.d.a(f) || sc6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qc6 qc6Var = (qc6) obj;
            boolean z2 = qc6Var.f.a(f) || (qc6Var.e.a(f) || (qc6Var.d.a(f) || qc6Var.c.a(f)));
            Object obj2 = qc6Var.a;
            if (obj2 instanceof jlc) {
                z2 = ((jlc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.p0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final qc6 i(int i) {
        return (qc6) this.b.get(i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void j(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            qc6 qc6Var = (qc6) obj;
            Object obj2 = qc6Var.a;
            ilc ilcVar = qc6Var.f;
            jlc jlcVar = qc6Var.e;
            if (obj2 instanceof rc6) {
                rc6 rc6Var = (rc6) obj2;
                boolean z2 = qc6Var.b == 0;
                arrayList2.size();
                int b = rc6Var.b(z2);
                int width = rc6Var.getWidth();
                int height = rc6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || qc6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    jlcVar.d(i, i2, i6, i7);
                    ilcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (jlcVar.b(f, f2, f3, f4)) {
                        k();
                        jlcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (ilcVar.b(f5)) {
                        k();
                        ilcVar.c = f5;
                    }
                }
                i3 = Math.max(i3, width);
                i4 = Math.max(i4, height);
                i2 = i7;
                i = i6;
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = this.b;
        if (z) {
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj3 = arrayList3.get(i8);
                i8++;
                Object obj4 = ((qc6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((qc6) obj5).a;
        }
        sc6 sc6Var = this.d;
        if (!z) {
            sc6Var.f.d(i);
            sc6Var.g.d(i2);
            sc6Var.d.d(i3);
            sc6Var.e.d(i4);
            sc6Var.a.a();
            return;
        }
        ilc ilcVar2 = sc6Var.f;
        pc6 pc6Var = sc6Var.a;
        ilc ilcVar3 = sc6Var.e;
        ilc ilcVar4 = sc6Var.d;
        ilc ilcVar5 = sc6Var.g;
        float f6 = i;
        if (ilcVar2.b(f6)) {
            k();
            sc6Var.f.c = f6;
        }
        float f7 = i2;
        if (ilcVar5.b(f7)) {
            k();
            ilcVar5.c = f7;
        }
        float f8 = i3;
        if (ilcVar4.b(f8)) {
            k();
            ilcVar4.c = f8;
        }
        float f9 = i4;
        if (ilcVar3.b(f9)) {
            k();
            ilcVar3.c = f9;
        }
        if (pc6Var.t()) {
            k();
            pc6Var.y();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ab4 ab4Var = this.c;
        if (ab4Var == null) {
            l(false);
            return;
        }
        ab4Var.b();
        l(false);
        ab4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qc6 qc6Var = (qc6) arrayList.get(size);
            qc6Var.a(z);
            if (qc6Var.c() == 0.0f && qc6Var.h) {
                arrayList.remove(size);
                Object obj = qc6Var.a;
                if (obj instanceof eh3) {
                    ((eh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        sc6 sc6Var = this.d;
        sc6Var.b.c(z);
        sc6Var.d.c(z);
        sc6Var.e.c(z);
        sc6Var.f.c(z);
        sc6Var.g.c(z);
        sc6Var.c.c(z);
        sc6Var.a.r(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ab4 ab4Var = this.c;
        sc6 sc6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ab4Var != null) {
                ab4Var.b();
                l(false);
                ab4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((qc6) arrayList2.get(size)).a;
                if (obj instanceof eh3) {
                    ((eh3) obj).a();
                }
            }
            arrayList2.clear();
            arrayList.clear();
            int size2 = list != null ? list.size() : 0;
            if (size2 > 0) {
                arrayList2.ensureCapacity(size2);
                arrayList.ensureCapacity(size2);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qc6 qc6Var = new qc6(arrayList.size(), it.next(), true);
                    arrayList2.add(qc6Var);
                    arrayList.add(qc6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            sc6Var.a(size2, false);
            j(false);
            this.a.p0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((qc6) arrayList.get(i2)).equals(list.get(i2))) {
                    }
                }
                isEmpty = true;
            }
            isEmpty = false;
            break;
        }
        isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            return;
        }
        k();
        if (list == null || list.isEmpty()) {
            if (!this.f) {
                int size3 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    if (((qc6) obj2).d.b(0.0f)) {
                        k();
                        break;
                    }
                }
            }
            if (this.f) {
                int size4 = arrayList2.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    qc6 qc6Var2 = (qc6) obj3;
                    if (qc6Var2.d.b(0.0f)) {
                        k();
                        qc6Var2.d.c = 0.0f;
                        qc6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, qc6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        sc6Var.a(arrayList.size(), true);
                    }
                }
            }
            z2 = true;
            z3 = false;
        } else {
            boolean z5 = false;
            int i5 = 0;
            boolean z6 = false;
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                qc6 qc6Var3 = (qc6) arrayList2.get(i6);
                Object obj4 = qc6Var3.a;
                ilc ilcVar = qc6Var3.d;
                ilc ilcVar2 = qc6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (ilcVar2.b(f)) {
                        k();
                        ilcVar2.c = f;
                    }
                    if (qc6Var3.b != indexOf) {
                        qc6Var3.b = indexOf;
                        z5 = z5 || !qc6Var3.h;
                        z6 = true;
                    }
                    if (ilcVar.b(1.0f)) {
                        k();
                        ilcVar.c = 1.0f;
                        qc6Var3.h = false;
                        arrayList.add(qc6Var3);
                        sc6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (ilcVar.b(0.0f)) {
                    k();
                    ilcVar.c = 0.0f;
                    qc6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(qc6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, qc6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        dc8.i();
                        return;
                    }
                    sc6Var.a(arrayList.size(), true);
                } else {
                    continue;
                }
            }
            if (z5) {
                Collections.sort(arrayList);
            }
            if (i5 < list.size()) {
                arrayList2.ensureCapacity((list.size() - i5) + arrayList2.size());
                int i7 = 0;
                for (Object obj5 : list) {
                    if (obj5 == null) {
                        int size5 = arrayList2.size();
                        i = 0;
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj6 = arrayList2.get(i8);
                            i8++;
                            if (((qc6) obj6).a == null) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    } else {
                        int size6 = arrayList2.size();
                        i = 0;
                        int i9 = 0;
                        while (i9 < size6) {
                            Object obj7 = arrayList2.get(i9);
                            i9++;
                            if (obj5.equals(((qc6) obj7).a)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    }
                    if (i == -1) {
                        if (i7 != arrayList2.size()) {
                            z6 = true;
                        }
                        k();
                        qc6 qc6Var4 = new qc6(i7, obj5, false);
                        qc6Var4.d.c = 1.0f;
                        qc6Var4.h = false;
                        arrayList2.add(qc6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, qc6Var4);
                        if (binarySearch3 >= 0) {
                            ih6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, qc6Var4);
                            sc6Var.a(arrayList.size(), true);
                        }
                    }
                    i7++;
                }
            }
            z3 = z6;
            z2 = true;
        }
        if (z3) {
            Collections.sort(arrayList2);
        }
        j(z2);
        if (this.f) {
            this.f = false;
            if (ab4Var != null) {
                ab4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ab4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                qc6 qc6Var5 = (qc6) obj8;
                ilc ilcVar3 = qc6Var5.d;
                ilcVar3.b = ilcVar3.a;
                ilc ilcVar4 = qc6Var5.c;
                ilcVar4.b = ilcVar4.a;
            }
        }
    }
}
