// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rd6 implements Iterable {
    public final nd6 a;
    public final qb4 c;
    public final qd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public rd6(nd6 nd6Var, Interpolator interpolator, long j) {
        this.a = nd6Var;
        this.d = new qd6(this, nd6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new qb4(0, new xl4((Object) this, (byte) 12), interpolator, j);
        }
    }

    public final void h(float f) {
        qd6 qd6Var = this.d;
        boolean z = qd6Var.a.p(f) || (qd6Var.c.a(f) || (qd6Var.g.a(f) || (qd6Var.f.a(f) || (qd6Var.e.a(f) || (qd6Var.d.a(f) || qd6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            od6 od6Var = (od6) obj;
            boolean z2 = od6Var.f.a(f) || (od6Var.e.a(f) || (od6Var.d.a(f) || od6Var.c.a(f)));
            Object obj2 = od6Var.a;
            if (obj2 instanceof jnc) {
                z2 = ((jnc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.C();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final od6 i(int i) {
        return (od6) this.b.get(i);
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
            od6 od6Var = (od6) obj;
            Object obj2 = od6Var.a;
            inc incVar = od6Var.f;
            jnc jncVar = od6Var.e;
            if (obj2 instanceof pd6) {
                pd6 pd6Var = (pd6) obj2;
                boolean z2 = od6Var.b == 0;
                arrayList2.size();
                int b = pd6Var.b(z2);
                int width = pd6Var.getWidth();
                int height = pd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || od6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    jncVar.d(i, i2, i6, i7);
                    incVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (jncVar.b(f, f2, f3, f4)) {
                        k();
                        jncVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (incVar.b(f5)) {
                        k();
                        incVar.c = f5;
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
                Object obj4 = ((od6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((od6) obj5).a;
        }
        qd6 qd6Var = this.d;
        if (!z) {
            qd6Var.f.d(i);
            qd6Var.g.d(i2);
            qd6Var.d.d(i3);
            qd6Var.e.d(i4);
            qd6Var.a.e();
            return;
        }
        inc incVar2 = qd6Var.f;
        nd6 nd6Var = qd6Var.a;
        inc incVar3 = qd6Var.e;
        inc incVar4 = qd6Var.d;
        inc incVar5 = qd6Var.g;
        float f6 = i;
        if (incVar2.b(f6)) {
            k();
            qd6Var.f.c = f6;
        }
        float f7 = i2;
        if (incVar5.b(f7)) {
            k();
            incVar5.c = f7;
        }
        float f8 = i3;
        if (incVar4.b(f8)) {
            k();
            incVar4.c = f8;
        }
        float f9 = i4;
        if (incVar3.b(f9)) {
            k();
            incVar3.c = f9;
        }
        if (nd6Var.j()) {
            k();
            nd6Var.r();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        qb4 qb4Var = this.c;
        if (qb4Var == null) {
            l(false);
            return;
        }
        qb4Var.b();
        l(false);
        qb4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            od6 od6Var = (od6) arrayList.get(size);
            od6Var.a(z);
            if (od6Var.c() == 0.0f && od6Var.h) {
                arrayList.remove(size);
                Object obj = od6Var.a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        qd6 qd6Var = this.d;
        qd6Var.b.c(z);
        qd6Var.d.c(z);
        qd6Var.e.c(z);
        qd6Var.f.c(z);
        qd6Var.g.c(z);
        qd6Var.c.c(z);
        qd6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        qb4 qb4Var = this.c;
        qd6 qd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (qb4Var != null) {
                qb4Var.b();
                l(false);
                qb4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((od6) arrayList2.get(size)).a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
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
                    od6 od6Var = new od6(arrayList.size(), it.next(), true);
                    arrayList2.add(od6Var);
                    arrayList.add(od6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            qd6Var.a(size2, false);
            j(false);
            this.a.C();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((od6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((od6) obj2).d.b(0.0f)) {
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
                    od6 od6Var2 = (od6) obj3;
                    if (od6Var2.d.b(0.0f)) {
                        k();
                        od6Var2.d.c = 0.0f;
                        od6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, od6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        qd6Var.a(arrayList.size(), true);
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
                od6 od6Var3 = (od6) arrayList2.get(i6);
                Object obj4 = od6Var3.a;
                inc incVar = od6Var3.d;
                inc incVar2 = od6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (incVar2.b(f)) {
                        k();
                        incVar2.c = f;
                    }
                    if (od6Var3.b != indexOf) {
                        od6Var3.b = indexOf;
                        z5 = z5 || !od6Var3.h;
                        z6 = true;
                    }
                    if (incVar.b(1.0f)) {
                        k();
                        incVar.c = 1.0f;
                        od6Var3.h = false;
                        arrayList.add(od6Var3);
                        qd6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (incVar.b(0.0f)) {
                    k();
                    incVar.c = 0.0f;
                    od6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(od6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, od6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        id8.h();
                        return;
                    }
                    qd6Var.a(arrayList.size(), true);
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
                            if (((od6) obj6).a == null) {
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
                            if (obj5.equals(((od6) obj7).a)) {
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
                        od6 od6Var4 = new od6(i7, obj5, false);
                        od6Var4.d.c = 1.0f;
                        od6Var4.h = false;
                        arrayList2.add(od6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, od6Var4);
                        if (binarySearch3 >= 0) {
                            gi6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, od6Var4);
                            qd6Var.a(arrayList.size(), true);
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
            if (qb4Var != null) {
                qb4Var.a(1.0f);
                return;
            }
            return;
        }
        if (qb4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                od6 od6Var5 = (od6) obj8;
                inc incVar3 = od6Var5.d;
                incVar3.b = incVar3.a;
                inc incVar4 = od6Var5.c;
                incVar4.b = incVar4.a;
            }
        }
    }
}
