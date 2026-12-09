// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uc6 implements Iterable {
    public final qc6 a;
    public final bb4 c;
    public final tc6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public uc6(qc6 qc6Var, Interpolator interpolator, long j) {
        this.a = qc6Var;
        this.d = new tc6(this, qc6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new bb4(0, new so4((Object) this, (byte) 11), interpolator, j);
        }
    }

    public final void h(float f) {
        tc6 tc6Var = this.d;
        boolean z = tc6Var.a.v(f) || (tc6Var.c.a(f) || (tc6Var.g.a(f) || (tc6Var.f.a(f) || (tc6Var.e.a(f) || (tc6Var.d.a(f) || tc6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rc6 rc6Var = (rc6) obj;
            boolean z2 = rc6Var.f.a(f) || (rc6Var.e.a(f) || (rc6Var.d.a(f) || rc6Var.c.a(f)));
            Object obj2 = rc6Var.a;
            if (obj2 instanceof slc) {
                z2 = ((slc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.q0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final rc6 i(int i) {
        return (rc6) this.b.get(i);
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
            rc6 rc6Var = (rc6) obj;
            Object obj2 = rc6Var.a;
            rlc rlcVar = rc6Var.f;
            slc slcVar = rc6Var.e;
            if (obj2 instanceof sc6) {
                sc6 sc6Var = (sc6) obj2;
                boolean z2 = rc6Var.b == 0;
                arrayList2.size();
                int b = sc6Var.b(z2);
                int width = sc6Var.getWidth();
                int height = sc6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || rc6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    slcVar.d(i, i2, i6, i7);
                    rlcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (slcVar.b(f, f2, f3, f4)) {
                        k();
                        slcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (rlcVar.b(f5)) {
                        k();
                        rlcVar.c = f5;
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
                Object obj4 = ((rc6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((rc6) obj5).a;
        }
        tc6 tc6Var = this.d;
        if (!z) {
            tc6Var.f.d(i);
            tc6Var.g.d(i2);
            tc6Var.d.d(i3);
            tc6Var.e.d(i4);
            tc6Var.a.a();
            return;
        }
        rlc rlcVar2 = tc6Var.f;
        qc6 qc6Var = tc6Var.a;
        rlc rlcVar3 = tc6Var.e;
        rlc rlcVar4 = tc6Var.d;
        rlc rlcVar5 = tc6Var.g;
        float f6 = i;
        if (rlcVar2.b(f6)) {
            k();
            tc6Var.f.c = f6;
        }
        float f7 = i2;
        if (rlcVar5.b(f7)) {
            k();
            rlcVar5.c = f7;
        }
        float f8 = i3;
        if (rlcVar4.b(f8)) {
            k();
            rlcVar4.c = f8;
        }
        float f9 = i4;
        if (rlcVar3.b(f9)) {
            k();
            rlcVar3.c = f9;
        }
        if (qc6Var.u()) {
            k();
            qc6Var.z();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        bb4 bb4Var = this.c;
        if (bb4Var == null) {
            l(false);
            return;
        }
        bb4Var.b();
        l(false);
        bb4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rc6 rc6Var = (rc6) arrayList.get(size);
            rc6Var.a(z);
            if (rc6Var.c() == 0.0f && rc6Var.h) {
                arrayList.remove(size);
                Object obj = rc6Var.a;
                if (obj instanceof fh3) {
                    ((fh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        tc6 tc6Var = this.d;
        tc6Var.b.c(z);
        tc6Var.d.c(z);
        tc6Var.e.c(z);
        tc6Var.f.c(z);
        tc6Var.g.c(z);
        tc6Var.c.c(z);
        tc6Var.a.s(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        bb4 bb4Var = this.c;
        tc6 tc6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (bb4Var != null) {
                bb4Var.b();
                l(false);
                bb4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((rc6) arrayList2.get(size)).a;
                if (obj instanceof fh3) {
                    ((fh3) obj).a();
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
                    rc6 rc6Var = new rc6(arrayList.size(), it.next(), true);
                    arrayList2.add(rc6Var);
                    arrayList.add(rc6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            tc6Var.a(size2, false);
            j(false);
            this.a.q0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((rc6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((rc6) obj2).d.b(0.0f)) {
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
                    rc6 rc6Var2 = (rc6) obj3;
                    if (rc6Var2.d.b(0.0f)) {
                        k();
                        rc6Var2.d.c = 0.0f;
                        rc6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, rc6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        tc6Var.a(arrayList.size(), true);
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
                rc6 rc6Var3 = (rc6) arrayList2.get(i6);
                Object obj4 = rc6Var3.a;
                rlc rlcVar = rc6Var3.d;
                rlc rlcVar2 = rc6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (rlcVar2.b(f)) {
                        k();
                        rlcVar2.c = f;
                    }
                    if (rc6Var3.b != indexOf) {
                        rc6Var3.b = indexOf;
                        z5 = z5 || !rc6Var3.h;
                        z6 = true;
                    }
                    if (rlcVar.b(1.0f)) {
                        k();
                        rlcVar.c = 1.0f;
                        rc6Var3.h = false;
                        arrayList.add(rc6Var3);
                        tc6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (rlcVar.b(0.0f)) {
                    k();
                    rlcVar.c = 0.0f;
                    rc6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(rc6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, rc6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        mc8.i();
                        return;
                    }
                    tc6Var.a(arrayList.size(), true);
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
                            if (((rc6) obj6).a == null) {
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
                            if (obj5.equals(((rc6) obj7).a)) {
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
                        rc6 rc6Var4 = new rc6(i7, obj5, false);
                        rc6Var4.d.c = 1.0f;
                        rc6Var4.h = false;
                        arrayList2.add(rc6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, rc6Var4);
                        if (binarySearch3 >= 0) {
                            jh6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, rc6Var4);
                            tc6Var.a(arrayList.size(), true);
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
            if (bb4Var != null) {
                bb4Var.a(1.0f);
                return;
            }
            return;
        }
        if (bb4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                rc6 rc6Var5 = (rc6) obj8;
                rlc rlcVar3 = rc6Var5.d;
                rlcVar3.b = rlcVar3.a;
                rlc rlcVar4 = rc6Var5.c;
                rlcVar4.b = rlcVar4.a;
            }
        }
    }
}
