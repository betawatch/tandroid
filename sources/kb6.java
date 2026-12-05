// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kb6 implements Iterable {
    public final gb6 a;
    public final ta4 c;
    public final jb6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public kb6(gb6 gb6Var, Interpolator interpolator, long j) {
        this.a = gb6Var;
        this.d = new jb6(this, gb6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ta4(0, new qj4((Object) this, (byte) 11), interpolator, j);
        }
    }

    public final void h(float f) {
        jb6 jb6Var = this.d;
        boolean z = jb6Var.a.r(f) || (jb6Var.c.a(f) || (jb6Var.g.a(f) || (jb6Var.f.a(f) || (jb6Var.e.a(f) || (jb6Var.d.a(f) || jb6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hb6 hb6Var = (hb6) obj;
            boolean z2 = hb6Var.f.a(f) || (hb6Var.e.a(f) || (hb6Var.d.a(f) || hb6Var.c.a(f)));
            Object obj2 = hb6Var.a;
            if (obj2 instanceof rkc) {
                z2 = ((rkc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.E();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final hb6 i(int i) {
        return (hb6) this.b.get(i);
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
            hb6 hb6Var = (hb6) obj;
            Object obj2 = hb6Var.a;
            qkc qkcVar = hb6Var.f;
            rkc rkcVar = hb6Var.e;
            if (obj2 instanceof ib6) {
                ib6 ib6Var = (ib6) obj2;
                boolean z2 = hb6Var.b == 0;
                arrayList2.size();
                int b = ib6Var.b(z2);
                int width = ib6Var.getWidth();
                int height = ib6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || hb6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    rkcVar.d(i, i2, i6, i7);
                    qkcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (rkcVar.b(f, f2, f3, f4)) {
                        k();
                        rkcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (qkcVar.b(f5)) {
                        k();
                        qkcVar.c = f5;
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
                Object obj4 = ((hb6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((hb6) obj5).a;
        }
        jb6 jb6Var = this.d;
        if (!z) {
            jb6Var.f.d(i);
            jb6Var.g.d(i2);
            jb6Var.d.d(i3);
            jb6Var.e.d(i4);
            jb6Var.a.d();
            return;
        }
        qkc qkcVar2 = jb6Var.f;
        gb6 gb6Var = jb6Var.a;
        qkc qkcVar3 = jb6Var.e;
        qkc qkcVar4 = jb6Var.d;
        qkc qkcVar5 = jb6Var.g;
        float f6 = i;
        if (qkcVar2.b(f6)) {
            k();
            jb6Var.f.c = f6;
        }
        float f7 = i2;
        if (qkcVar5.b(f7)) {
            k();
            qkcVar5.c = f7;
        }
        float f8 = i3;
        if (qkcVar4.b(f8)) {
            k();
            qkcVar4.c = f8;
        }
        float f9 = i4;
        if (qkcVar3.b(f9)) {
            k();
            qkcVar3.c = f9;
        }
        if (gb6Var.q()) {
            k();
            gb6Var.u();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ta4 ta4Var = this.c;
        if (ta4Var == null) {
            l(false);
            return;
        }
        ta4Var.b();
        l(false);
        ta4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hb6 hb6Var = (hb6) arrayList.get(size);
            hb6Var.a(z);
            if (hb6Var.c() == 0.0f && hb6Var.h) {
                arrayList.remove(size);
                Object obj = hb6Var.a;
                if (obj instanceof ug3) {
                    ((ug3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        jb6 jb6Var = this.d;
        jb6Var.b.c(z);
        jb6Var.d.c(z);
        jb6Var.e.c(z);
        jb6Var.f.c(z);
        jb6Var.g.c(z);
        jb6Var.c.c(z);
        jb6Var.a.l(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ta4 ta4Var = this.c;
        jb6 jb6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ta4Var != null) {
                ta4Var.b();
                l(false);
                ta4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((hb6) arrayList2.get(size)).a;
                if (obj instanceof ug3) {
                    ((ug3) obj).a();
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
                    hb6 hb6Var = new hb6(arrayList.size(), it.next(), true);
                    arrayList2.add(hb6Var);
                    arrayList.add(hb6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            jb6Var.a(size2, false);
            j(false);
            this.a.E();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((hb6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((hb6) obj2).d.b(0.0f)) {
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
                    hb6 hb6Var2 = (hb6) obj3;
                    if (hb6Var2.d.b(0.0f)) {
                        k();
                        hb6Var2.d.c = 0.0f;
                        hb6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, hb6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        jb6Var.a(arrayList.size(), true);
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
                hb6 hb6Var3 = (hb6) arrayList2.get(i6);
                Object obj4 = hb6Var3.a;
                qkc qkcVar = hb6Var3.d;
                qkc qkcVar2 = hb6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (qkcVar2.b(f)) {
                        k();
                        qkcVar2.c = f;
                    }
                    if (hb6Var3.b != indexOf) {
                        hb6Var3.b = indexOf;
                        z5 = z5 || !hb6Var3.h;
                        z6 = true;
                    }
                    if (qkcVar.b(1.0f)) {
                        k();
                        qkcVar.c = 1.0f;
                        hb6Var3.h = false;
                        arrayList.add(hb6Var3);
                        jb6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (qkcVar.b(0.0f)) {
                    k();
                    qkcVar.c = 0.0f;
                    hb6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(hb6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, hb6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        ab8.i();
                        return;
                    }
                    jb6Var.a(arrayList.size(), true);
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
                            if (((hb6) obj6).a == null) {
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
                            if (obj5.equals(((hb6) obj7).a)) {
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
                        hb6 hb6Var4 = new hb6(i7, obj5, false);
                        hb6Var4.d.c = 1.0f;
                        hb6Var4.h = false;
                        arrayList2.add(hb6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, hb6Var4);
                        if (binarySearch3 >= 0) {
                            zf6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, hb6Var4);
                            jb6Var.a(arrayList.size(), true);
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
            if (ta4Var != null) {
                ta4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ta4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                hb6 hb6Var5 = (hb6) obj8;
                qkc qkcVar3 = hb6Var5.d;
                qkcVar3.b = qkcVar3.a;
                qkc qkcVar4 = hb6Var5.c;
                qkcVar4.b = qkcVar4.a;
            }
        }
    }
}
