// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ma6 implements Iterable {
    public final ia6 a;
    public final la4 c;
    public final la6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ma6(ia6 ia6Var, Interpolator interpolator, long j) {
        this.a = ia6Var;
        this.d = new la6(this, ia6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new la4(0, new ej4(this, (byte) 12), interpolator, j);
        }
    }

    public final void c(float f) {
        la6 la6Var = this.d;
        boolean z = la6Var.a.v(f) || (la6Var.c.a(f) || (la6Var.g.a(f) || (la6Var.f.a(f) || (la6Var.e.a(f) || (la6Var.d.a(f) || la6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ja6 ja6Var = (ja6) obj;
            boolean z2 = ja6Var.f.a(f) || (ja6Var.e.a(f) || (ja6Var.d.a(f) || ja6Var.c.a(f)));
            Object obj2 = ja6Var.a;
            if (obj2 instanceof kkf) {
                z2 = ((kkf) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.k1();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final ja6 g(int i) {
        return (ja6) this.b.get(i);
    }

    public final void h(boolean z) {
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
            ja6 ja6Var = (ja6) obj;
            Object obj2 = ja6Var.a;
            jkf jkfVar = ja6Var.f;
            kkf kkfVar = ja6Var.e;
            if (obj2 instanceof ka6) {
                ka6 ka6Var = (ka6) obj2;
                boolean z2 = ja6Var.b == 0;
                arrayList2.size();
                int b = ka6Var.b(z2);
                int width = ka6Var.getWidth();
                int height = ka6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || ja6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    kkfVar.d(i, i2, i6, i7);
                    jkfVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (kkfVar.b(f, f2, f3, f4)) {
                        k();
                        kkfVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (jkfVar.b(f5)) {
                        k();
                        jkfVar.c = f5;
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
                Object obj4 = ((ja6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((ja6) obj5).a;
        }
        la6 la6Var = this.d;
        if (!z) {
            la6Var.f.d(i);
            la6Var.g.d(i2);
            la6Var.d.d(i3);
            la6Var.e.d(i4);
            la6Var.a.a();
            return;
        }
        jkf jkfVar2 = la6Var.f;
        ia6 ia6Var = la6Var.a;
        jkf jkfVar3 = la6Var.e;
        jkf jkfVar4 = la6Var.d;
        jkf jkfVar5 = la6Var.g;
        float f6 = i;
        if (jkfVar2.b(f6)) {
            k();
            la6Var.f.c = f6;
        }
        float f7 = i2;
        if (jkfVar5.b(f7)) {
            k();
            jkfVar5.c = f7;
        }
        float f8 = i3;
        if (jkfVar4.b(f8)) {
            k();
            jkfVar4.c = f8;
        }
        float f9 = i4;
        if (jkfVar3.b(f9)) {
            k();
            jkfVar3.c = f9;
        }
        if (ia6Var.r()) {
            k();
            ia6Var.y();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        la4 la4Var = this.c;
        if (la4Var == null) {
            l(false);
            return;
        }
        la4Var.b();
        l(false);
        la4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ja6 ja6Var = (ja6) arrayList.get(size);
            ja6Var.a(z);
            if (ja6Var.c() == 0.0f && ja6Var.h) {
                arrayList.remove(size);
                Object obj = ja6Var.a;
                if (obj instanceof pg3) {
                    ((pg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        la6 la6Var = this.d;
        la6Var.b.c(z);
        la6Var.d.c(z);
        la6Var.e.c(z);
        la6Var.f.c(z);
        la6Var.g.c(z);
        la6Var.c.c(z);
        la6Var.a.k(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        la4 la4Var = this.c;
        la6 la6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (la4Var != null) {
                la4Var.b();
                l(false);
                la4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((ja6) arrayList2.get(size)).a;
                if (obj instanceof pg3) {
                    ((pg3) obj).a();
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
                    ja6 ja6Var = new ja6(arrayList.size(), it.next(), true);
                    arrayList2.add(ja6Var);
                    arrayList.add(ja6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            la6Var.a(size2, false);
            h(false);
            this.a.k1();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((ja6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((ja6) obj2).d.b(0.0f)) {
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
                    ja6 ja6Var2 = (ja6) obj3;
                    if (ja6Var2.d.b(0.0f)) {
                        k();
                        ja6Var2.d.c = 0.0f;
                        ja6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, ja6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        la6Var.a(arrayList.size(), true);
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
                ja6 ja6Var3 = (ja6) arrayList2.get(i6);
                Object obj4 = ja6Var3.a;
                jkf jkfVar = ja6Var3.d;
                jkf jkfVar2 = ja6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (jkfVar2.b(f)) {
                        k();
                        jkfVar2.c = f;
                    }
                    if (ja6Var3.b != indexOf) {
                        ja6Var3.b = indexOf;
                        z5 = z5 || !ja6Var3.h;
                        z6 = true;
                    }
                    if (jkfVar.b(1.0f)) {
                        k();
                        jkfVar.c = 1.0f;
                        ja6Var3.h = false;
                        arrayList.add(ja6Var3);
                        la6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (jkfVar.b(0.0f)) {
                    k();
                    jkfVar.c = 0.0f;
                    ja6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(ja6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, ja6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        h58.d();
                        return;
                    }
                    la6Var.a(arrayList.size(), true);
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
                            if (((ja6) obj6).a == null) {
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
                            if (obj5.equals(((ja6) obj7).a)) {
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
                        ja6 ja6Var4 = new ja6(i7, obj5, false);
                        ja6Var4.d.c = 1.0f;
                        ja6Var4.h = false;
                        arrayList2.add(ja6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, ja6Var4);
                        if (binarySearch3 >= 0) {
                            qf6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, ja6Var4);
                            la6Var.a(arrayList.size(), true);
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
        h(z2);
        if (this.f) {
            this.f = false;
            if (la4Var != null) {
                la4Var.a(1.0f);
                return;
            }
            return;
        }
        if (la4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                ja6 ja6Var5 = (ja6) obj8;
                jkf jkfVar3 = ja6Var5.d;
                jkfVar3.b = jkfVar3.a;
                jkf jkfVar4 = ja6Var5.c;
                jkfVar4.b = jkfVar4.a;
            }
        }
    }
}
