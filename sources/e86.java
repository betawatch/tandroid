// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e86 implements Iterable {
    public final a86 a;
    public final c94 c;
    public final d86 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public e86(a86 a86Var, Interpolator interpolator, long j) {
        this.a = a86Var;
        this.d = new d86(this, a86Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new c94(0, new ui4((Object) this, (byte) 10), interpolator, j);
        }
    }

    public final void h(float f) {
        d86 d86Var = this.d;
        boolean z = d86Var.a.n(f) || (d86Var.c.a(f) || (d86Var.g.a(f) || (d86Var.f.a(f) || (d86Var.e.a(f) || (d86Var.d.a(f) || d86Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b86 b86Var = (b86) obj;
            boolean z2 = b86Var.f.a(f) || (b86Var.e.a(f) || (b86Var.d.a(f) || b86Var.c.a(f)));
            Object obj2 = b86Var.a;
            if (obj2 instanceof sfc) {
                z2 = ((sfc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.H();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final b86 i(int i) {
        return (b86) this.b.get(i);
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
            b86 b86Var = (b86) obj;
            Object obj2 = b86Var.a;
            rfc rfcVar = b86Var.f;
            sfc sfcVar = b86Var.e;
            if (obj2 instanceof c86) {
                c86 c86Var = (c86) obj2;
                boolean z2 = b86Var.b == 0;
                arrayList2.size();
                int b = c86Var.b(z2);
                int width = c86Var.getWidth();
                int height = c86Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || b86Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    sfcVar.d(i, i2, i6, i7);
                    rfcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (sfcVar.b(f, f2, f3, f4)) {
                        k();
                        sfcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (rfcVar.b(f5)) {
                        k();
                        rfcVar.c = f5;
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
                Object obj4 = ((b86) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((b86) obj5).a;
        }
        d86 d86Var = this.d;
        if (!z) {
            d86Var.f.d(i);
            d86Var.g.d(i2);
            d86Var.d.d(i3);
            d86Var.e.d(i4);
            d86Var.a.c();
            return;
        }
        rfc rfcVar2 = d86Var.f;
        a86 a86Var = d86Var.a;
        rfc rfcVar3 = d86Var.e;
        rfc rfcVar4 = d86Var.d;
        rfc rfcVar5 = d86Var.g;
        float f6 = i;
        if (rfcVar2.b(f6)) {
            k();
            d86Var.f.c = f6;
        }
        float f7 = i2;
        if (rfcVar5.b(f7)) {
            k();
            rfcVar5.c = f7;
        }
        float f8 = i3;
        if (rfcVar4.b(f8)) {
            k();
            rfcVar4.c = f8;
        }
        float f9 = i4;
        if (rfcVar3.b(f9)) {
            k();
            rfcVar3.c = f9;
        }
        if (a86Var.m()) {
            k();
            a86Var.p();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        c94 c94Var = this.c;
        if (c94Var == null) {
            l(false);
            return;
        }
        c94Var.b();
        l(false);
        c94Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b86 b86Var = (b86) arrayList.get(size);
            b86Var.a(z);
            if (b86Var.c() == 0.0f && b86Var.h) {
                arrayList.remove(size);
                Object obj = b86Var.a;
                if (obj instanceof ef3) {
                    ((ef3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        d86 d86Var = this.d;
        d86Var.b.c(z);
        d86Var.d.c(z);
        d86Var.e.c(z);
        d86Var.f.c(z);
        d86Var.g.c(z);
        d86Var.c.c(z);
        d86Var.a.j(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        c94 c94Var = this.c;
        d86 d86Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (c94Var != null) {
                c94Var.b();
                l(false);
                c94Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((b86) arrayList2.get(size)).a;
                if (obj instanceof ef3) {
                    ((ef3) obj).a();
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
                    b86 b86Var = new b86(arrayList.size(), it.next(), true);
                    arrayList2.add(b86Var);
                    arrayList.add(b86Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            d86Var.a(size2, false);
            j(false);
            this.a.H();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((b86) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((b86) obj2).d.b(0.0f)) {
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
                    b86 b86Var2 = (b86) obj3;
                    if (b86Var2.d.b(0.0f)) {
                        k();
                        b86Var2.d.c = 0.0f;
                        b86Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, b86Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        d86Var.a(arrayList.size(), true);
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
                b86 b86Var3 = (b86) arrayList2.get(i6);
                Object obj4 = b86Var3.a;
                rfc rfcVar = b86Var3.d;
                rfc rfcVar2 = b86Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (rfcVar2.b(f)) {
                        k();
                        rfcVar2.c = f;
                    }
                    if (b86Var3.b != indexOf) {
                        b86Var3.b = indexOf;
                        z5 = z5 || !b86Var3.h;
                        z6 = true;
                    }
                    if (rfcVar.b(1.0f)) {
                        k();
                        rfcVar.c = 1.0f;
                        b86Var3.h = false;
                        arrayList.add(b86Var3);
                        d86Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (rfcVar.b(0.0f)) {
                    k();
                    rfcVar.c = 0.0f;
                    b86Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(b86Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, b86Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        q09.c();
                        return;
                    }
                    d86Var.a(arrayList.size(), true);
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
                            if (((b86) obj6).a == null) {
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
                            if (obj5.equals(((b86) obj7).a)) {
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
                        b86 b86Var4 = new b86(i7, obj5, false);
                        b86Var4.d.c = 1.0f;
                        b86Var4.h = false;
                        arrayList2.add(b86Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, b86Var4);
                        if (binarySearch3 >= 0) {
                            kr5.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, b86Var4);
                            d86Var.a(arrayList.size(), true);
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
            if (c94Var != null) {
                c94Var.a(1.0f);
                return;
            }
            return;
        }
        if (c94Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                b86 b86Var5 = (b86) obj8;
                rfc rfcVar3 = b86Var5.d;
                rfcVar3.b = rfcVar3.a;
                rfc rfcVar4 = b86Var5.c;
                rfcVar4.b = rfcVar4.a;
            }
        }
    }
}
