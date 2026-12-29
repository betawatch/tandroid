// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ae6 implements Iterable {
    public final wd6 a;
    public final mc4 c;
    public final zd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ae6(wd6 wd6Var, Interpolator interpolator, long j) {
        this.a = wd6Var;
        this.d = new zd6(this, wd6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new mc4(0, new cf3((Object) this, (byte) 16), interpolator, j);
        }
    }

    public final void c(float f) {
        zd6 zd6Var = this.d;
        boolean z = zd6Var.a.y(f) || (zd6Var.c.a(f) || (zd6Var.g.a(f) || (zd6Var.f.a(f) || (zd6Var.e.a(f) || (zd6Var.d.a(f) || zd6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xd6 xd6Var = (xd6) obj;
            boolean z2 = xd6Var.f.a(f) || (xd6Var.e.a(f) || (xd6Var.d.a(f) || xd6Var.c.a(f)));
            Object obj2 = xd6Var.a;
            if (obj2 instanceof gcf) {
                z2 = ((gcf) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.K0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final xd6 g(int i) {
        return (xd6) this.b.get(i);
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
            xd6 xd6Var = (xd6) obj;
            Object obj2 = xd6Var.a;
            fcf fcfVar = xd6Var.f;
            gcf gcfVar = xd6Var.e;
            if (obj2 instanceof yd6) {
                yd6 yd6Var = (yd6) obj2;
                boolean z2 = xd6Var.b == 0;
                arrayList2.size();
                int b = yd6Var.b(z2);
                int width = yd6Var.getWidth();
                int height = yd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || xd6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    gcfVar.d(i, i2, i6, i7);
                    fcfVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (gcfVar.b(f, f2, f3, f4)) {
                        k();
                        gcfVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (fcfVar.b(f5)) {
                        k();
                        fcfVar.c = f5;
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
                Object obj4 = ((xd6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((xd6) obj5).a;
        }
        zd6 zd6Var = this.d;
        if (!z) {
            zd6Var.f.d(i);
            zd6Var.g.d(i2);
            zd6Var.d.d(i3);
            zd6Var.e.d(i4);
            zd6Var.a.b();
            return;
        }
        fcf fcfVar2 = zd6Var.f;
        wd6 wd6Var = zd6Var.a;
        fcf fcfVar3 = zd6Var.e;
        fcf fcfVar4 = zd6Var.d;
        fcf fcfVar5 = zd6Var.g;
        float f6 = i;
        if (fcfVar2.b(f6)) {
            k();
            zd6Var.f.c = f6;
        }
        float f7 = i2;
        if (fcfVar5.b(f7)) {
            k();
            fcfVar5.c = f7;
        }
        float f8 = i3;
        if (fcfVar4.b(f8)) {
            k();
            fcfVar4.c = f8;
        }
        float f9 = i4;
        if (fcfVar3.b(f9)) {
            k();
            fcfVar3.c = f9;
        }
        if (wd6Var.s()) {
            k();
            wd6Var.B();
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
        mc4 mc4Var = this.c;
        if (mc4Var == null) {
            l(false);
            return;
        }
        mc4Var.b();
        l(false);
        mc4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xd6 xd6Var = (xd6) arrayList.get(size);
            xd6Var.a(z);
            if (xd6Var.c() == 0.0f && xd6Var.h) {
                arrayList.remove(size);
                Object obj = xd6Var.a;
                if (obj instanceof hi3) {
                    ((hi3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        zd6 zd6Var = this.d;
        zd6Var.b.c(z);
        zd6Var.d.c(z);
        zd6Var.e.c(z);
        zd6Var.f.c(z);
        zd6Var.g.c(z);
        zd6Var.c.c(z);
        zd6Var.a.o(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        mc4 mc4Var = this.c;
        zd6 zd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (mc4Var != null) {
                mc4Var.b();
                l(false);
                mc4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((xd6) arrayList2.get(size)).a;
                if (obj instanceof hi3) {
                    ((hi3) obj).a();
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
                    xd6 xd6Var = new xd6(arrayList.size(), it.next(), true);
                    arrayList2.add(xd6Var);
                    arrayList.add(xd6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            zd6Var.a(size2, false);
            h(false);
            this.a.K0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((xd6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((xd6) obj2).d.b(0.0f)) {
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
                    xd6 xd6Var2 = (xd6) obj3;
                    if (xd6Var2.d.b(0.0f)) {
                        k();
                        xd6Var2.d.c = 0.0f;
                        xd6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, xd6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        zd6Var.a(arrayList.size(), true);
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
                xd6 xd6Var3 = (xd6) arrayList2.get(i6);
                Object obj4 = xd6Var3.a;
                fcf fcfVar = xd6Var3.d;
                fcf fcfVar2 = xd6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (fcfVar2.b(f)) {
                        k();
                        fcfVar2.c = f;
                    }
                    if (xd6Var3.b != indexOf) {
                        xd6Var3.b = indexOf;
                        z5 = z5 || !xd6Var3.h;
                        z6 = true;
                    }
                    if (fcfVar.b(1.0f)) {
                        k();
                        fcfVar.c = 1.0f;
                        xd6Var3.h = false;
                        arrayList.add(xd6Var3);
                        zd6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (fcfVar.b(0.0f)) {
                    k();
                    fcfVar.c = 0.0f;
                    xd6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(xd6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, xd6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        s98.d();
                        return;
                    }
                    zd6Var.a(arrayList.size(), true);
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
                            if (((xd6) obj6).a == null) {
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
                            if (obj5.equals(((xd6) obj7).a)) {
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
                        xd6 xd6Var4 = new xd6(i7, obj5, false);
                        xd6Var4.d.c = 1.0f;
                        xd6Var4.h = false;
                        arrayList2.add(xd6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, xd6Var4);
                        if (binarySearch3 >= 0) {
                            ej6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, xd6Var4);
                            zd6Var.a(arrayList.size(), true);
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
            if (mc4Var != null) {
                mc4Var.a(1.0f);
                return;
            }
            return;
        }
        if (mc4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                xd6 xd6Var5 = (xd6) obj8;
                fcf fcfVar3 = xd6Var5.d;
                fcfVar3.b = fcfVar3.a;
                fcf fcfVar4 = xd6Var5.c;
                fcfVar4.b = fcfVar4.a;
            }
        }
    }
}
