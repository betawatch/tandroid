// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j86 implements Iterable {
    public final f86 a;
    public final t84 c;
    public final i86 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public j86(f86 f86Var, Interpolator interpolator, long j) {
        this.a = f86Var;
        this.d = new i86(this, f86Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new t84(0, new kg4(this), interpolator, j);
        }
    }

    public final void c(float f) {
        i86 i86Var = this.d;
        boolean z = i86Var.a.k(f) || (i86Var.c.a(f) || (i86Var.g.a(f) || (i86Var.f.a(f) || (i86Var.e.a(f) || (i86Var.d.a(f) || i86Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g86 g86Var = (g86) obj;
            boolean z2 = g86Var.f.a(f) || (g86Var.e.a(f) || (g86Var.d.a(f) || g86Var.c.a(f)));
            Object obj2 = g86Var.a;
            if (obj2 instanceof jkf) {
                z2 = ((jkf) obj2).a(f) || z2;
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

    public final g86 g(int i) {
        return (g86) this.b.get(i);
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
            g86 g86Var = (g86) obj;
            Object obj2 = g86Var.a;
            ikf ikfVar = g86Var.f;
            jkf jkfVar = g86Var.e;
            if (obj2 instanceof h86) {
                h86 h86Var = (h86) obj2;
                boolean z2 = g86Var.b == 0;
                arrayList2.size();
                int b = h86Var.b(z2);
                int width = h86Var.getWidth();
                int height = h86Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || g86Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    jkfVar.d(i, i2, i6, i7);
                    ikfVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (jkfVar.b(f, f2, f3, f4)) {
                        k();
                        jkfVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (ikfVar.b(f5)) {
                        k();
                        ikfVar.c = f5;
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
                Object obj4 = ((g86) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((g86) obj5).a;
        }
        i86 i86Var = this.d;
        if (!z) {
            i86Var.f.d(i);
            i86Var.g.d(i2);
            i86Var.d.d(i3);
            i86Var.e.d(i4);
            i86Var.a.c();
            return;
        }
        ikf ikfVar2 = i86Var.f;
        f86 f86Var = i86Var.a;
        ikf ikfVar3 = i86Var.e;
        ikf ikfVar4 = i86Var.d;
        ikf ikfVar5 = i86Var.g;
        float f6 = i;
        if (ikfVar2.b(f6)) {
            k();
            i86Var.f.c = f6;
        }
        float f7 = i2;
        if (ikfVar5.b(f7)) {
            k();
            ikfVar5.c = f7;
        }
        float f8 = i3;
        if (ikfVar4.b(f8)) {
            k();
            ikfVar4.c = f8;
        }
        float f9 = i4;
        if (ikfVar3.b(f9)) {
            k();
            ikfVar3.c = f9;
        }
        if (f86Var.j()) {
            k();
            f86Var.n();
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
        t84 t84Var = this.c;
        if (t84Var == null) {
            l(false);
            return;
        }
        t84Var.b();
        l(false);
        t84Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g86 g86Var = (g86) arrayList.get(size);
            g86Var.a(z);
            if (g86Var.c() == 0.0f && g86Var.h) {
                arrayList.remove(size);
                Object obj = g86Var.a;
                if (obj instanceof mf3) {
                    ((mf3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        i86 i86Var = this.d;
        i86Var.b.c(z);
        i86Var.d.c(z);
        i86Var.e.c(z);
        i86Var.f.c(z);
        i86Var.g.c(z);
        i86Var.c.c(z);
        i86Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        t84 t84Var = this.c;
        i86 i86Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (t84Var != null) {
                t84Var.b();
                l(false);
                t84Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((g86) arrayList2.get(size)).a;
                if (obj instanceof mf3) {
                    ((mf3) obj).a();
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
                    g86 g86Var = new g86(arrayList.size(), it.next(), true);
                    arrayList2.add(g86Var);
                    arrayList.add(g86Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            i86Var.a(size2, false);
            h(false);
            this.a.I();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((g86) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((g86) obj2).d.b(0.0f)) {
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
                    g86 g86Var2 = (g86) obj3;
                    if (g86Var2.d.b(0.0f)) {
                        k();
                        g86Var2.d.c = 0.0f;
                        g86Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, g86Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        i86Var.a(arrayList.size(), true);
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
                g86 g86Var3 = (g86) arrayList2.get(i6);
                Object obj4 = g86Var3.a;
                ikf ikfVar = g86Var3.d;
                ikf ikfVar2 = g86Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (ikfVar2.b(f)) {
                        k();
                        ikfVar2.c = f;
                    }
                    if (g86Var3.b != indexOf) {
                        g86Var3.b = indexOf;
                        z5 = z5 || !g86Var3.h;
                        z6 = true;
                    }
                    if (ikfVar.b(1.0f)) {
                        k();
                        ikfVar.c = 1.0f;
                        g86Var3.h = false;
                        arrayList.add(g86Var3);
                        i86Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (ikfVar.b(0.0f)) {
                    k();
                    ikfVar.c = 0.0f;
                    g86Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(g86Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, g86Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        r28.d();
                        return;
                    }
                    i86Var.a(arrayList.size(), true);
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
                            if (((g86) obj6).a == null) {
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
                            if (obj5.equals(((g86) obj7).a)) {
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
                        g86 g86Var4 = new g86(i7, obj5, false);
                        g86Var4.d.c = 1.0f;
                        g86Var4.h = false;
                        arrayList2.add(g86Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, g86Var4);
                        if (binarySearch3 >= 0) {
                            ld6.l("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, g86Var4);
                            i86Var.a(arrayList.size(), true);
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
            if (t84Var != null) {
                t84Var.a(1.0f);
                return;
            }
            return;
        }
        if (t84Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                g86 g86Var5 = (g86) obj8;
                ikf ikfVar3 = g86Var5.d;
                ikfVar3.b = ikfVar3.a;
                ikf ikfVar4 = g86Var5.c;
                ikfVar4.b = ikfVar4.a;
            }
        }
    }
}
