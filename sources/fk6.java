// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fk6 implements Iterable {
    public final bk6 a;
    public final gg4 c;
    public final ek6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public fk6(bk6 bk6Var, Interpolator interpolator, long j) {
        this.a = bk6Var;
        this.d = new ek6(this, bk6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new gg4(0, new jo4((Object) this, (byte) 14), interpolator, j);
        }
    }

    public final void c(float f) {
        ek6 ek6Var = this.d;
        boolean z = ek6Var.a.k(f) || (ek6Var.c.a(f) || (ek6Var.g.a(f) || (ek6Var.f.a(f) || (ek6Var.e.a(f) || (ek6Var.d.a(f) || ek6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ck6 ck6Var = (ck6) obj;
            boolean z2 = ck6Var.f.a(f) || (ck6Var.e.a(f) || (ck6Var.d.a(f) || ck6Var.c.a(f)));
            Object obj2 = ck6Var.a;
            if (obj2 instanceof oxc) {
                z2 = ((oxc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.I();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final ck6 g(int i) {
        return (ck6) this.b.get(i);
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
            ck6 ck6Var = (ck6) obj;
            Object obj2 = ck6Var.a;
            nxc nxcVar = ck6Var.f;
            oxc oxcVar = ck6Var.e;
            if (obj2 instanceof dk6) {
                dk6 dk6Var = (dk6) obj2;
                boolean z2 = ck6Var.b == 0;
                arrayList2.size();
                int b = dk6Var.b(z2);
                int width = dk6Var.getWidth();
                int height = dk6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || ck6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    oxcVar.d(i, i2, i6, i7);
                    nxcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (oxcVar.b(f, f2, f3, f4)) {
                        k();
                        oxcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (nxcVar.b(f5)) {
                        k();
                        nxcVar.c = f5;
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
                Object obj4 = ((ck6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((ck6) obj5).a;
        }
        ek6 ek6Var = this.d;
        if (!z) {
            ek6Var.f.d(i);
            ek6Var.g.d(i2);
            ek6Var.d.d(i3);
            ek6Var.e.d(i4);
            ek6Var.a.c();
            return;
        }
        nxc nxcVar2 = ek6Var.f;
        bk6 bk6Var = ek6Var.a;
        nxc nxcVar3 = ek6Var.e;
        nxc nxcVar4 = ek6Var.d;
        nxc nxcVar5 = ek6Var.g;
        float f6 = i;
        if (nxcVar2.b(f6)) {
            k();
            ek6Var.f.c = f6;
        }
        float f7 = i2;
        if (nxcVar5.b(f7)) {
            k();
            nxcVar5.c = f7;
        }
        float f8 = i3;
        if (nxcVar4.b(f8)) {
            k();
            nxcVar4.c = f8;
        }
        float f9 = i4;
        if (nxcVar3.b(f9)) {
            k();
            nxcVar3.c = f9;
        }
        if (bk6Var.j()) {
            k();
            bk6Var.o();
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
        gg4 gg4Var = this.c;
        if (gg4Var == null) {
            l(false);
            return;
        }
        gg4Var.b();
        l(false);
        gg4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ck6 ck6Var = (ck6) arrayList.get(size);
            ck6Var.a(z);
            if (ck6Var.c() == 0.0f && ck6Var.h) {
                arrayList.remove(size);
                Object obj = ck6Var.a;
                if (obj instanceof il3) {
                    ((il3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ek6 ek6Var = this.d;
        ek6Var.b.c(z);
        ek6Var.d.c(z);
        ek6Var.e.c(z);
        ek6Var.f.c(z);
        ek6Var.g.c(z);
        ek6Var.c.c(z);
        ek6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        gg4 gg4Var = this.c;
        ek6 ek6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (gg4Var != null) {
                gg4Var.b();
                l(false);
                gg4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((ck6) arrayList2.get(size)).a;
                if (obj instanceof il3) {
                    ((il3) obj).a();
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
                    ck6 ck6Var = new ck6(arrayList.size(), it.next(), true);
                    arrayList2.add(ck6Var);
                    arrayList.add(ck6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ek6Var.a(size2, false);
            h(false);
            this.a.I();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((ck6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((ck6) obj2).d.b(0.0f)) {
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
                    ck6 ck6Var2 = (ck6) obj3;
                    if (ck6Var2.d.b(0.0f)) {
                        k();
                        ck6Var2.d.c = 0.0f;
                        ck6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, ck6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        ek6Var.a(arrayList.size(), true);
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
                ck6 ck6Var3 = (ck6) arrayList2.get(i6);
                Object obj4 = ck6Var3.a;
                nxc nxcVar = ck6Var3.d;
                nxc nxcVar2 = ck6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (nxcVar2.b(f)) {
                        k();
                        nxcVar2.c = f;
                    }
                    if (ck6Var3.b != indexOf) {
                        ck6Var3.b = indexOf;
                        z5 = z5 || !ck6Var3.h;
                        z6 = true;
                    }
                    if (nxcVar.b(1.0f)) {
                        k();
                        nxcVar.c = 1.0f;
                        ck6Var3.h = false;
                        arrayList.add(ck6Var3);
                        ek6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (nxcVar.b(0.0f)) {
                    k();
                    nxcVar.c = 0.0f;
                    ck6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(ck6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, ck6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        qe8.d();
                        return;
                    }
                    ek6Var.a(arrayList.size(), true);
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
                            if (((ck6) obj6).a == null) {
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
                            if (obj5.equals(((ck6) obj7).a)) {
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
                        ck6 ck6Var4 = new ck6(i7, obj5, false);
                        ck6Var4.d.c = 1.0f;
                        ck6Var4.h = false;
                        arrayList2.add(ck6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, ck6Var4);
                        if (binarySearch3 >= 0) {
                            to6.k("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, ck6Var4);
                            ek6Var.a(arrayList.size(), true);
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
            if (gg4Var != null) {
                gg4Var.a(1.0f);
                return;
            }
            return;
        }
        if (gg4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                ck6 ck6Var5 = (ck6) obj8;
                nxc nxcVar3 = ck6Var5.d;
                nxcVar3.b = nxcVar3.a;
                nxc nxcVar4 = ck6Var5.c;
                nxcVar4.b = nxcVar4.a;
            }
        }
    }
}
