// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h96 implements Iterable {
    public final d96 a;
    public final e94 c;
    public final g96 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public h96(d96 d96Var, Interpolator interpolator, long j) {
        this.a = d96Var;
        this.d = new g96(this, d96Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new e94(0, new yj3((Object) this, (byte) 14), interpolator, j);
        }
    }

    public final void h(float f) {
        g96 g96Var = this.d;
        boolean z = g96Var.a.n(f) || (g96Var.c.a(f) || (g96Var.g.a(f) || (g96Var.f.a(f) || (g96Var.e.a(f) || (g96Var.d.a(f) || g96Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e96 e96Var = (e96) obj;
            boolean z2 = e96Var.f.a(f) || (e96Var.e.a(f) || (e96Var.d.a(f) || e96Var.c.a(f)));
            Object obj2 = e96Var.a;
            if (obj2 instanceof zgc) {
                z2 = ((zgc) obj2).a(f) || z2;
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

    public final e96 i(int i) {
        return (e96) this.b.get(i);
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
            e96 e96Var = (e96) obj;
            Object obj2 = e96Var.a;
            ygc ygcVar = e96Var.f;
            zgc zgcVar = e96Var.e;
            if (obj2 instanceof f96) {
                f96 f96Var = (f96) obj2;
                boolean z2 = e96Var.b == 0;
                arrayList2.size();
                int b = f96Var.b(z2);
                int width = f96Var.getWidth();
                int height = f96Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || e96Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    zgcVar.d(i, i2, i6, i7);
                    ygcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (zgcVar.b(f, f2, f3, f4)) {
                        k();
                        zgcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (ygcVar.b(f5)) {
                        k();
                        ygcVar.c = f5;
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
                Object obj4 = ((e96) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((e96) obj5).a;
        }
        g96 g96Var = this.d;
        if (!z) {
            g96Var.f.d(i);
            g96Var.g.d(i2);
            g96Var.d.d(i3);
            g96Var.e.d(i4);
            g96Var.a.c();
            return;
        }
        ygc ygcVar2 = g96Var.f;
        d96 d96Var = g96Var.a;
        ygc ygcVar3 = g96Var.e;
        ygc ygcVar4 = g96Var.d;
        ygc ygcVar5 = g96Var.g;
        float f6 = i;
        if (ygcVar2.b(f6)) {
            k();
            g96Var.f.c = f6;
        }
        float f7 = i2;
        if (ygcVar5.b(f7)) {
            k();
            ygcVar5.c = f7;
        }
        float f8 = i3;
        if (ygcVar4.b(f8)) {
            k();
            ygcVar4.c = f8;
        }
        float f9 = i4;
        if (ygcVar3.b(f9)) {
            k();
            ygcVar3.c = f9;
        }
        if (d96Var.l()) {
            k();
            d96Var.p();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        e94 e94Var = this.c;
        if (e94Var == null) {
            l(false);
            return;
        }
        e94Var.b();
        l(false);
        e94Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e96 e96Var = (e96) arrayList.get(size);
            e96Var.a(z);
            if (e96Var.c() == 0.0f && e96Var.h) {
                arrayList.remove(size);
                Object obj = e96Var.a;
                if (obj instanceof hf3) {
                    ((hf3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        g96 g96Var = this.d;
        g96Var.b.c(z);
        g96Var.d.c(z);
        g96Var.e.c(z);
        g96Var.f.c(z);
        g96Var.g.c(z);
        g96Var.c.c(z);
        g96Var.a.k(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        e94 e94Var = this.c;
        g96 g96Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (e94Var != null) {
                e94Var.b();
                l(false);
                e94Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((e96) arrayList2.get(size)).a;
                if (obj instanceof hf3) {
                    ((hf3) obj).a();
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
                    e96 e96Var = new e96(arrayList.size(), it.next(), true);
                    arrayList2.add(e96Var);
                    arrayList.add(e96Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            g96Var.a(size2, false);
            j(false);
            this.a.A();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((e96) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((e96) obj2).d.b(0.0f)) {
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
                    e96 e96Var2 = (e96) obj3;
                    if (e96Var2.d.b(0.0f)) {
                        k();
                        e96Var2.d.c = 0.0f;
                        e96Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, e96Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        g96Var.a(arrayList.size(), true);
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
                e96 e96Var3 = (e96) arrayList2.get(i6);
                Object obj4 = e96Var3.a;
                ygc ygcVar = e96Var3.d;
                ygc ygcVar2 = e96Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (ygcVar2.b(f)) {
                        k();
                        ygcVar2.c = f;
                    }
                    if (e96Var3.b != indexOf) {
                        e96Var3.b = indexOf;
                        z5 = z5 || !e96Var3.h;
                        z6 = true;
                    }
                    if (ygcVar.b(1.0f)) {
                        k();
                        ygcVar.c = 1.0f;
                        e96Var3.h = false;
                        arrayList.add(e96Var3);
                        g96Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (ygcVar.b(0.0f)) {
                    k();
                    ygcVar.c = 0.0f;
                    e96Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(e96Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, e96Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        vd8.d();
                        return;
                    }
                    g96Var.a(arrayList.size(), true);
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
                            if (((e96) obj6).a == null) {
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
                            if (obj5.equals(((e96) obj7).a)) {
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
                        e96 e96Var4 = new e96(i7, obj5, false);
                        e96Var4.d.c = 1.0f;
                        e96Var4.h = false;
                        arrayList2.add(e96Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, e96Var4);
                        if (binarySearch3 >= 0) {
                            wd6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, e96Var4);
                            g96Var.a(arrayList.size(), true);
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
            if (e94Var != null) {
                e94Var.a(1.0f);
                return;
            }
            return;
        }
        if (e94Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                e96 e96Var5 = (e96) obj8;
                ygc ygcVar3 = e96Var5.d;
                ygcVar3.b = ygcVar3.a;
                ygc ygcVar4 = e96Var5.c;
                ygcVar4.b = ygcVar4.a;
            }
        }
    }
}
