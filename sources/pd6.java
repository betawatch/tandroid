// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pd6 implements Iterable {
    public final ld6 a;
    public final ob4 c;
    public final od6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public pd6(ld6 ld6Var, Interpolator interpolator, long j) {
        this.a = ld6Var;
        this.d = new od6(this, ld6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ob4(0, new vl4((Object) this, (byte) 12), interpolator, j);
        }
    }

    public final void h(float f) {
        od6 od6Var = this.d;
        boolean z = od6Var.a.p(f) || (od6Var.c.a(f) || (od6Var.g.a(f) || (od6Var.f.a(f) || (od6Var.e.a(f) || (od6Var.d.a(f) || od6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            md6 md6Var = (md6) obj;
            boolean z2 = md6Var.f.a(f) || (md6Var.e.a(f) || (md6Var.d.a(f) || md6Var.c.a(f)));
            Object obj2 = md6Var.a;
            if (obj2 instanceof cnc) {
                z2 = ((cnc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.C();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final md6 i(int i) {
        return (md6) this.b.get(i);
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
            md6 md6Var = (md6) obj;
            Object obj2 = md6Var.a;
            bnc bncVar = md6Var.f;
            cnc cncVar = md6Var.e;
            if (obj2 instanceof nd6) {
                nd6 nd6Var = (nd6) obj2;
                boolean z2 = md6Var.b == 0;
                arrayList2.size();
                int b = nd6Var.b(z2);
                int width = nd6Var.getWidth();
                int height = nd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || md6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    cncVar.d(i, i2, i6, i7);
                    bncVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (cncVar.b(f, f2, f3, f4)) {
                        k();
                        cncVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (bncVar.b(f5)) {
                        k();
                        bncVar.c = f5;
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
                Object obj4 = ((md6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((md6) obj5).a;
        }
        od6 od6Var = this.d;
        if (!z) {
            od6Var.f.d(i);
            od6Var.g.d(i2);
            od6Var.d.d(i3);
            od6Var.e.d(i4);
            od6Var.a.e();
            return;
        }
        bnc bncVar2 = od6Var.f;
        ld6 ld6Var = od6Var.a;
        bnc bncVar3 = od6Var.e;
        bnc bncVar4 = od6Var.d;
        bnc bncVar5 = od6Var.g;
        float f6 = i;
        if (bncVar2.b(f6)) {
            k();
            od6Var.f.c = f6;
        }
        float f7 = i2;
        if (bncVar5.b(f7)) {
            k();
            bncVar5.c = f7;
        }
        float f8 = i3;
        if (bncVar4.b(f8)) {
            k();
            bncVar4.c = f8;
        }
        float f9 = i4;
        if (bncVar3.b(f9)) {
            k();
            bncVar3.c = f9;
        }
        if (ld6Var.j()) {
            k();
            ld6Var.r();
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
            md6 md6Var = (md6) arrayList.get(size);
            md6Var.a(z);
            if (md6Var.c() == 0.0f && md6Var.h) {
                arrayList.remove(size);
                Object obj = md6Var.a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        od6 od6Var = this.d;
        od6Var.b.c(z);
        od6Var.d.c(z);
        od6Var.e.c(z);
        od6Var.f.c(z);
        od6Var.g.c(z);
        od6Var.c.c(z);
        od6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ob4 ob4Var = this.c;
        od6 od6Var = this.d;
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
                Object obj = ((md6) arrayList2.get(size)).a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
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
                    md6 md6Var = new md6(arrayList.size(), it.next(), true);
                    arrayList2.add(md6Var);
                    arrayList.add(md6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            od6Var.a(size2, false);
            j(false);
            this.a.C();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((md6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((md6) obj2).d.b(0.0f)) {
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
                    md6 md6Var2 = (md6) obj3;
                    if (md6Var2.d.b(0.0f)) {
                        k();
                        md6Var2.d.c = 0.0f;
                        md6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, md6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        od6Var.a(arrayList.size(), true);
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
                md6 md6Var3 = (md6) arrayList2.get(i6);
                Object obj4 = md6Var3.a;
                bnc bncVar = md6Var3.d;
                bnc bncVar2 = md6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (bncVar2.b(f)) {
                        k();
                        bncVar2.c = f;
                    }
                    if (md6Var3.b != indexOf) {
                        md6Var3.b = indexOf;
                        z5 = z5 || !md6Var3.h;
                        z6 = true;
                    }
                    if (bncVar.b(1.0f)) {
                        k();
                        bncVar.c = 1.0f;
                        md6Var3.h = false;
                        arrayList.add(md6Var3);
                        od6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (bncVar.b(0.0f)) {
                    k();
                    bncVar.c = 0.0f;
                    md6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(md6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, md6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        fd8.h();
                        return;
                    }
                    od6Var.a(arrayList.size(), true);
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
                            if (((md6) obj6).a == null) {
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
                            if (obj5.equals(((md6) obj7).a)) {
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
                        md6 md6Var4 = new md6(i7, obj5, false);
                        md6Var4.d.c = 1.0f;
                        md6Var4.h = false;
                        arrayList2.add(md6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, md6Var4);
                        if (binarySearch3 >= 0) {
                            ei6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, md6Var4);
                            od6Var.a(arrayList.size(), true);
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
                md6 md6Var5 = (md6) obj8;
                bnc bncVar3 = md6Var5.d;
                bncVar3.b = bncVar3.a;
                bnc bncVar4 = md6Var5.c;
                bncVar4.b = bncVar4.a;
            }
        }
    }
}
