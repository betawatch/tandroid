// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class fa6 implements Iterable {
    public final ba6 a;
    public final z94 c;
    public final ea6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public fa6(ba6 ba6Var, Interpolator interpolator, long j) {
        this.a = ba6Var;
        this.d = new ea6(this, ba6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new z94(0, new li4((Object) this, (byte) 11), interpolator, j);
        }
    }

    public final void h(float f) {
        ea6 ea6Var = this.d;
        boolean z = ea6Var.a.q(f) || (ea6Var.c.a(f) || (ea6Var.g.a(f) || (ea6Var.f.a(f) || (ea6Var.e.a(f) || (ea6Var.d.a(f) || ea6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ca6 ca6Var = (ca6) obj;
            boolean z2 = ca6Var.f.a(f) || (ca6Var.e.a(f) || (ca6Var.d.a(f) || ca6Var.c.a(f)));
            Object obj2 = ca6Var.a;
            if (obj2 instanceof hic) {
                z2 = ((hic) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.F();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final ca6 i(int i) {
        return (ca6) this.b.get(i);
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
            ca6 ca6Var = (ca6) obj;
            Object obj2 = ca6Var.a;
            gic gicVar = ca6Var.f;
            hic hicVar = ca6Var.e;
            if (obj2 instanceof da6) {
                da6 da6Var = (da6) obj2;
                boolean z2 = ca6Var.b == 0;
                arrayList2.size();
                int b = da6Var.b(z2);
                int width = da6Var.getWidth();
                int height = da6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || ca6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    hicVar.d(i, i2, i6, i7);
                    gicVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (hicVar.b(f, f2, f3, f4)) {
                        k();
                        hicVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (gicVar.b(f5)) {
                        k();
                        gicVar.c = f5;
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
                Object obj4 = ((ca6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((ca6) obj5).a;
        }
        ea6 ea6Var = this.d;
        if (!z) {
            ea6Var.f.d(i);
            ea6Var.g.d(i2);
            ea6Var.d.d(i3);
            ea6Var.e.d(i4);
            ea6Var.a.d();
            return;
        }
        gic gicVar2 = ea6Var.f;
        ba6 ba6Var = ea6Var.a;
        gic gicVar3 = ea6Var.e;
        gic gicVar4 = ea6Var.d;
        gic gicVar5 = ea6Var.g;
        float f6 = i;
        if (gicVar2.b(f6)) {
            k();
            ea6Var.f.c = f6;
        }
        float f7 = i2;
        if (gicVar5.b(f7)) {
            k();
            gicVar5.c = f7;
        }
        float f8 = i3;
        if (gicVar4.b(f8)) {
            k();
            gicVar4.c = f8;
        }
        float f9 = i4;
        if (gicVar3.b(f9)) {
            k();
            gicVar3.c = f9;
        }
        if (ba6Var.p()) {
            k();
            ba6Var.t();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        z94 z94Var = this.c;
        if (z94Var == null) {
            l(false);
            return;
        }
        z94Var.b();
        l(false);
        z94Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ca6 ca6Var = (ca6) arrayList.get(size);
            ca6Var.a(z);
            if (ca6Var.c() == 0.0f && ca6Var.h) {
                arrayList.remove(size);
                Object obj = ca6Var.a;
                if (obj instanceof bg3) {
                    ((bg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ea6 ea6Var = this.d;
        ea6Var.b.c(z);
        ea6Var.d.c(z);
        ea6Var.e.c(z);
        ea6Var.f.c(z);
        ea6Var.g.c(z);
        ea6Var.c.c(z);
        ea6Var.a.l(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        z94 z94Var = this.c;
        ea6 ea6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (z94Var != null) {
                z94Var.b();
                l(false);
                z94Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((ca6) arrayList2.get(size)).a;
                if (obj instanceof bg3) {
                    ((bg3) obj).a();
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
                    ca6 ca6Var = new ca6(arrayList.size(), it.next(), true);
                    arrayList2.add(ca6Var);
                    arrayList.add(ca6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ea6Var.a(size2, false);
            j(false);
            this.a.F();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((ca6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((ca6) obj2).d.b(0.0f)) {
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
                    ca6 ca6Var2 = (ca6) obj3;
                    if (ca6Var2.d.b(0.0f)) {
                        k();
                        ca6Var2.d.c = 0.0f;
                        ca6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, ca6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        ea6Var.a(arrayList.size(), true);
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
                ca6 ca6Var3 = (ca6) arrayList2.get(i6);
                Object obj4 = ca6Var3.a;
                gic gicVar = ca6Var3.d;
                gic gicVar2 = ca6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (gicVar2.b(f)) {
                        k();
                        gicVar2.c = f;
                    }
                    if (ca6Var3.b != indexOf) {
                        ca6Var3.b = indexOf;
                        z5 = z5 || !ca6Var3.h;
                        z6 = true;
                    }
                    if (gicVar.b(1.0f)) {
                        k();
                        gicVar.c = 1.0f;
                        ca6Var3.h = false;
                        arrayList.add(ca6Var3);
                        ea6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (gicVar.b(0.0f)) {
                    k();
                    gicVar.c = 0.0f;
                    ca6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(ca6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, ca6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        af8.d();
                        return;
                    }
                    ea6Var.a(arrayList.size(), true);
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
                            if (((ca6) obj6).a == null) {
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
                            if (obj5.equals(((ca6) obj7).a)) {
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
                        ca6 ca6Var4 = new ca6(i7, obj5, false);
                        ca6Var4.d.c = 1.0f;
                        ca6Var4.h = false;
                        arrayList2.add(ca6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, ca6Var4);
                        if (binarySearch3 >= 0) {
                            te6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, ca6Var4);
                            ea6Var.a(arrayList.size(), true);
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
            if (z94Var != null) {
                z94Var.a(1.0f);
                return;
            }
            return;
        }
        if (z94Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                ca6 ca6Var5 = (ca6) obj8;
                gic gicVar3 = ca6Var5.d;
                gicVar3.b = gicVar3.a;
                gic gicVar4 = ca6Var5.c;
                gicVar4.b = gicVar4.a;
            }
        }
    }
}
