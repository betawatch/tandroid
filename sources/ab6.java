// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ab6 implements Iterable {
    public final wa6 a;
    public final ua4 c;
    public final za6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ab6(wa6 wa6Var, Interpolator interpolator, long j) {
        this.a = wa6Var;
        this.d = new za6(this, wa6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ua4(0, new gj4((Object) this, (byte) 11), interpolator, j);
        }
    }

    public final void h(float f) {
        za6 za6Var = this.d;
        boolean z = za6Var.a.r(f) || (za6Var.c.a(f) || (za6Var.g.a(f) || (za6Var.f.a(f) || (za6Var.e.a(f) || (za6Var.d.a(f) || za6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xa6 xa6Var = (xa6) obj;
            boolean z2 = xa6Var.f.a(f) || (xa6Var.e.a(f) || (xa6Var.d.a(f) || xa6Var.c.a(f)));
            Object obj2 = xa6Var.a;
            if (obj2 instanceof cjc) {
                z2 = ((cjc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.K();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final xa6 i(int i) {
        return (xa6) this.b.get(i);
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
            xa6 xa6Var = (xa6) obj;
            Object obj2 = xa6Var.a;
            bjc bjcVar = xa6Var.f;
            cjc cjcVar = xa6Var.e;
            if (obj2 instanceof ya6) {
                ya6 ya6Var = (ya6) obj2;
                boolean z2 = xa6Var.b == 0;
                arrayList2.size();
                int b = ya6Var.b(z2);
                int width = ya6Var.getWidth();
                int height = ya6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || xa6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    cjcVar.d(i, i2, i6, i7);
                    bjcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (cjcVar.b(f, f2, f3, f4)) {
                        k();
                        cjcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (bjcVar.b(f5)) {
                        k();
                        bjcVar.c = f5;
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
                Object obj4 = ((xa6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((xa6) obj5).a;
        }
        za6 za6Var = this.d;
        if (!z) {
            za6Var.f.d(i);
            za6Var.g.d(i2);
            za6Var.d.d(i3);
            za6Var.e.d(i4);
            za6Var.a.d();
            return;
        }
        bjc bjcVar2 = za6Var.f;
        wa6 wa6Var = za6Var.a;
        bjc bjcVar3 = za6Var.e;
        bjc bjcVar4 = za6Var.d;
        bjc bjcVar5 = za6Var.g;
        float f6 = i;
        if (bjcVar2.b(f6)) {
            k();
            za6Var.f.c = f6;
        }
        float f7 = i2;
        if (bjcVar5.b(f7)) {
            k();
            bjcVar5.c = f7;
        }
        float f8 = i3;
        if (bjcVar4.b(f8)) {
            k();
            bjcVar4.c = f8;
        }
        float f9 = i4;
        if (bjcVar3.b(f9)) {
            k();
            bjcVar3.c = f9;
        }
        if (wa6Var.q()) {
            k();
            wa6Var.u();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ua4 ua4Var = this.c;
        if (ua4Var == null) {
            l(false);
            return;
        }
        ua4Var.b();
        l(false);
        ua4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xa6 xa6Var = (xa6) arrayList.get(size);
            xa6Var.a(z);
            if (xa6Var.c() == 0.0f && xa6Var.h) {
                arrayList.remove(size);
                Object obj = xa6Var.a;
                if (obj instanceof vg3) {
                    ((vg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        za6 za6Var = this.d;
        za6Var.b.c(z);
        za6Var.d.c(z);
        za6Var.e.c(z);
        za6Var.f.c(z);
        za6Var.g.c(z);
        za6Var.c.c(z);
        za6Var.a.l(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ua4 ua4Var = this.c;
        za6 za6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ua4Var != null) {
                ua4Var.b();
                l(false);
                ua4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((xa6) arrayList2.get(size)).a;
                if (obj instanceof vg3) {
                    ((vg3) obj).a();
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
                    xa6 xa6Var = new xa6(arrayList.size(), it.next(), true);
                    arrayList2.add(xa6Var);
                    arrayList.add(xa6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            za6Var.a(size2, false);
            j(false);
            this.a.K();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((xa6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((xa6) obj2).d.b(0.0f)) {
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
                    xa6 xa6Var2 = (xa6) obj3;
                    if (xa6Var2.d.b(0.0f)) {
                        k();
                        xa6Var2.d.c = 0.0f;
                        xa6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, xa6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        za6Var.a(arrayList.size(), true);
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
                xa6 xa6Var3 = (xa6) arrayList2.get(i6);
                Object obj4 = xa6Var3.a;
                bjc bjcVar = xa6Var3.d;
                bjc bjcVar2 = xa6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (bjcVar2.b(f)) {
                        k();
                        bjcVar2.c = f;
                    }
                    if (xa6Var3.b != indexOf) {
                        xa6Var3.b = indexOf;
                        z5 = z5 || !xa6Var3.h;
                        z6 = true;
                    }
                    if (bjcVar.b(1.0f)) {
                        k();
                        bjcVar.c = 1.0f;
                        xa6Var3.h = false;
                        arrayList.add(xa6Var3);
                        za6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (bjcVar.b(0.0f)) {
                    k();
                    bjcVar.c = 0.0f;
                    xa6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(xa6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, xa6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        zf8.d();
                        return;
                    }
                    za6Var.a(arrayList.size(), true);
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
                            if (((xa6) obj6).a == null) {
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
                            if (obj5.equals(((xa6) obj7).a)) {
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
                        xa6 xa6Var4 = new xa6(i7, obj5, false);
                        xa6Var4.d.c = 1.0f;
                        xa6Var4.h = false;
                        arrayList2.add(xa6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, xa6Var4);
                        if (binarySearch3 >= 0) {
                            pf6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, xa6Var4);
                            za6Var.a(arrayList.size(), true);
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
            if (ua4Var != null) {
                ua4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ua4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                xa6 xa6Var5 = (xa6) obj8;
                bjc bjcVar3 = xa6Var5.d;
                bjcVar3.b = bjcVar3.a;
                bjc bjcVar4 = xa6Var5.c;
                bjcVar4.b = bjcVar4.a;
            }
        }
    }
}
