// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ge6 implements Iterable {
    public final ce6 a;
    public final ob4 c;
    public final fe6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ge6(ce6 ce6Var, Interpolator interpolator, long j) {
        this.a = ce6Var;
        this.d = new fe6(this, ce6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ob4(0, new gm3((Object) this, (byte) 15), interpolator, j);
        }
    }

    public final void c(float f) {
        fe6 fe6Var = this.d;
        boolean z = fe6Var.a.j(f) || (fe6Var.c.a(f) || (fe6Var.g.a(f) || (fe6Var.f.a(f) || (fe6Var.e.a(f) || (fe6Var.d.a(f) || fe6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            de6 de6Var = (de6) obj;
            boolean z2 = de6Var.f.a(f) || (de6Var.e.a(f) || (de6Var.d.a(f) || de6Var.c.a(f)));
            Object obj2 = de6Var.a;
            if (obj2 instanceof oqc) {
                z2 = ((oqc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.D();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final de6 i(int i) {
        return (de6) this.b.get(i);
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
            de6 de6Var = (de6) obj;
            Object obj2 = de6Var.a;
            nqc nqcVar = de6Var.f;
            oqc oqcVar = de6Var.e;
            if (obj2 instanceof ee6) {
                ee6 ee6Var = (ee6) obj2;
                boolean z2 = de6Var.b == 0;
                arrayList2.size();
                int b = ee6Var.b(z2);
                int width = ee6Var.getWidth();
                int height = ee6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || de6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    oqcVar.d(i, i2, i6, i7);
                    nqcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (oqcVar.b(f, f2, f3, f4)) {
                        k();
                        oqcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (nqcVar.b(f5)) {
                        k();
                        nqcVar.c = f5;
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
                Object obj4 = ((de6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((de6) obj5).a;
        }
        fe6 fe6Var = this.d;
        if (!z) {
            fe6Var.f.d(i);
            fe6Var.g.d(i2);
            fe6Var.d.d(i3);
            fe6Var.e.d(i4);
            fe6Var.a.a();
            return;
        }
        nqc nqcVar2 = fe6Var.f;
        ce6 ce6Var = fe6Var.a;
        nqc nqcVar3 = fe6Var.e;
        nqc nqcVar4 = fe6Var.d;
        nqc nqcVar5 = fe6Var.g;
        float f6 = i;
        if (nqcVar2.b(f6)) {
            k();
            fe6Var.f.c = f6;
        }
        float f7 = i2;
        if (nqcVar5.b(f7)) {
            k();
            nqcVar5.c = f7;
        }
        float f8 = i3;
        if (nqcVar4.b(f8)) {
            k();
            nqcVar4.c = f8;
        }
        float f9 = i4;
        if (nqcVar3.b(f9)) {
            k();
            nqcVar3.c = f9;
        }
        if (ce6Var.i()) {
            k();
            ce6Var.n();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ob4 ob4Var = this.c;
        if (ob4Var == null) {
            l(false);
            return;
        }
        ob4Var.b();
        l(false);
        ob4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            de6 de6Var = (de6) arrayList.get(size);
            de6Var.a(z);
            if (de6Var.c() == 0.0f && de6Var.h) {
                arrayList.remove(size);
                Object obj = de6Var.a;
                if (obj instanceof nh3) {
                    ((nh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        fe6 fe6Var = this.d;
        fe6Var.b.c(z);
        fe6Var.d.c(z);
        fe6Var.e.c(z);
        fe6Var.f.c(z);
        fe6Var.g.c(z);
        fe6Var.c.c(z);
        fe6Var.a.h(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ob4 ob4Var = this.c;
        fe6 fe6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ob4Var != null) {
                ob4Var.b();
                l(false);
                ob4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((de6) arrayList2.get(size)).a;
                if (obj instanceof nh3) {
                    ((nh3) obj).a();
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
                    de6 de6Var = new de6(arrayList.size(), it.next(), true);
                    arrayList2.add(de6Var);
                    arrayList.add(de6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            fe6Var.a(size2, false);
            j(false);
            this.a.D();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((de6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((de6) obj2).d.b(0.0f)) {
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
                    de6 de6Var2 = (de6) obj3;
                    if (de6Var2.d.b(0.0f)) {
                        k();
                        de6Var2.d.c = 0.0f;
                        de6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, de6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        fe6Var.a(arrayList.size(), true);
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
                de6 de6Var3 = (de6) arrayList2.get(i6);
                Object obj4 = de6Var3.a;
                nqc nqcVar = de6Var3.d;
                nqc nqcVar2 = de6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (nqcVar2.b(f)) {
                        k();
                        nqcVar2.c = f;
                    }
                    if (de6Var3.b != indexOf) {
                        de6Var3.b = indexOf;
                        z5 = z5 || !de6Var3.h;
                        z6 = true;
                    }
                    if (nqcVar.b(1.0f)) {
                        k();
                        nqcVar.c = 1.0f;
                        de6Var3.h = false;
                        arrayList.add(de6Var3);
                        fe6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (nqcVar.b(0.0f)) {
                    k();
                    nqcVar.c = 0.0f;
                    de6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(de6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, de6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        ze8.h();
                        return;
                    }
                    fe6Var.a(arrayList.size(), true);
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
                            if (((de6) obj6).a == null) {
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
                            if (obj5.equals(((de6) obj7).a)) {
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
                        de6 de6Var4 = new de6(i7, obj5, false);
                        de6Var4.d.c = 1.0f;
                        de6Var4.h = false;
                        arrayList2.add(de6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, de6Var4);
                        if (binarySearch3 >= 0) {
                            vi6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, de6Var4);
                            fe6Var.a(arrayList.size(), true);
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
            if (ob4Var != null) {
                ob4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ob4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                de6 de6Var5 = (de6) obj8;
                nqc nqcVar3 = de6Var5.d;
                nqcVar3.b = nqcVar3.a;
                nqc nqcVar4 = de6Var5.c;
                nqcVar4.b = nqcVar4.a;
            }
        }
    }
}
