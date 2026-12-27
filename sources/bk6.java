// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bk6 implements Iterable {
    public final xj6 a;
    public final bg4 c;
    public final ak6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public bk6(xj6 xj6Var, Interpolator interpolator, long j) {
        this.a = xj6Var;
        this.d = new ak6(this, xj6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new bg4(0, new kc5(this, (byte) 6), interpolator, j);
        }
    }

    public final void c(float f) {
        ak6 ak6Var = this.d;
        boolean z = ak6Var.a.i(f) || (ak6Var.c.a(f) || (ak6Var.g.a(f) || (ak6Var.f.a(f) || (ak6Var.e.a(f) || (ak6Var.d.a(f) || ak6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yj6 yj6Var = (yj6) obj;
            boolean z2 = yj6Var.f.a(f) || (yj6Var.e.a(f) || (yj6Var.d.a(f) || yj6Var.c.a(f)));
            Object obj2 = yj6Var.a;
            if (obj2 instanceof cie) {
                z2 = ((cie) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.A();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final yj6 g(int i) {
        return (yj6) this.b.get(i);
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
            yj6 yj6Var = (yj6) obj;
            Object obj2 = yj6Var.a;
            bie bieVar = yj6Var.f;
            cie cieVar = yj6Var.e;
            if (obj2 instanceof zj6) {
                zj6 zj6Var = (zj6) obj2;
                boolean z2 = yj6Var.b == 0;
                arrayList2.size();
                int b = zj6Var.b(z2);
                int width = zj6Var.getWidth();
                int height = zj6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || yj6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    cieVar.d(i, i2, i6, i7);
                    bieVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (cieVar.b(f, f2, f3, f4)) {
                        k();
                        cieVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (bieVar.b(f5)) {
                        k();
                        bieVar.c = f5;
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
                Object obj4 = ((yj6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((yj6) obj5).a;
        }
        ak6 ak6Var = this.d;
        if (!z) {
            ak6Var.f.d(i);
            ak6Var.g.d(i2);
            ak6Var.d.d(i3);
            ak6Var.e.d(i4);
            ak6Var.a.a();
            return;
        }
        bie bieVar2 = ak6Var.f;
        xj6 xj6Var = ak6Var.a;
        bie bieVar3 = ak6Var.e;
        bie bieVar4 = ak6Var.d;
        bie bieVar5 = ak6Var.g;
        float f6 = i;
        if (bieVar2.b(f6)) {
            k();
            ak6Var.f.c = f6;
        }
        float f7 = i2;
        if (bieVar5.b(f7)) {
            k();
            bieVar5.c = f7;
        }
        float f8 = i3;
        if (bieVar4.b(f8)) {
            k();
            bieVar4.c = f8;
        }
        float f9 = i4;
        if (bieVar3.b(f9)) {
            k();
            bieVar3.c = f9;
        }
        if (xj6Var.h()) {
            k();
            xj6Var.k();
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
        bg4 bg4Var = this.c;
        if (bg4Var == null) {
            l(false);
            return;
        }
        bg4Var.b();
        l(false);
        bg4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yj6 yj6Var = (yj6) arrayList.get(size);
            yj6Var.a(z);
            if (yj6Var.c() == 0.0f && yj6Var.h) {
                arrayList.remove(size);
                Object obj = yj6Var.a;
                if (obj instanceof dl3) {
                    ((dl3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ak6 ak6Var = this.d;
        ak6Var.b.c(z);
        ak6Var.d.c(z);
        ak6Var.e.c(z);
        ak6Var.f.c(z);
        ak6Var.g.c(z);
        ak6Var.c.c(z);
        ak6Var.a.g(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        bg4 bg4Var = this.c;
        ak6 ak6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (bg4Var != null) {
                bg4Var.b();
                l(false);
                bg4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((yj6) arrayList2.get(size)).a;
                if (obj instanceof dl3) {
                    ((dl3) obj).a();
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
                    yj6 yj6Var = new yj6(arrayList.size(), it.next(), true);
                    arrayList2.add(yj6Var);
                    arrayList.add(yj6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ak6Var.a(size2, false);
            h(false);
            this.a.A();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((yj6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((yj6) obj2).d.b(0.0f)) {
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
                    yj6 yj6Var2 = (yj6) obj3;
                    if (yj6Var2.d.b(0.0f)) {
                        k();
                        yj6Var2.d.c = 0.0f;
                        yj6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, yj6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        ak6Var.a(arrayList.size(), true);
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
                yj6 yj6Var3 = (yj6) arrayList2.get(i6);
                Object obj4 = yj6Var3.a;
                bie bieVar = yj6Var3.d;
                bie bieVar2 = yj6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (bieVar2.b(f)) {
                        k();
                        bieVar2.c = f;
                    }
                    if (yj6Var3.b != indexOf) {
                        yj6Var3.b = indexOf;
                        z5 = z5 || !yj6Var3.h;
                        z6 = true;
                    }
                    if (bieVar.b(1.0f)) {
                        k();
                        bieVar.c = 1.0f;
                        yj6Var3.h = false;
                        arrayList.add(yj6Var3);
                        ak6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (bieVar.b(0.0f)) {
                    k();
                    bieVar.c = 0.0f;
                    yj6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(yj6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, yj6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        lf8.d();
                        return;
                    }
                    ak6Var.a(arrayList.size(), true);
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
                            if (((yj6) obj6).a == null) {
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
                            if (obj5.equals(((yj6) obj7).a)) {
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
                        yj6 yj6Var4 = new yj6(i7, obj5, false);
                        yj6Var4.d.c = 1.0f;
                        yj6Var4.h = false;
                        arrayList2.add(yj6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, yj6Var4);
                        if (binarySearch3 >= 0) {
                            po6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, yj6Var4);
                            ak6Var.a(arrayList.size(), true);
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
            if (bg4Var != null) {
                bg4Var.a(1.0f);
                return;
            }
            return;
        }
        if (bg4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                yj6 yj6Var5 = (yj6) obj8;
                bie bieVar3 = yj6Var5.d;
                bieVar3.b = bieVar3.a;
                bie bieVar4 = yj6Var5.c;
                bieVar4.b = bieVar4.a;
            }
        }
    }
}
