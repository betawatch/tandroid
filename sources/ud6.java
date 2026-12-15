// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ud6 implements Iterable {
    public final qd6 a;
    public final rb4 c;
    public final td6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ud6(qd6 qd6Var, Interpolator interpolator, long j) {
        this.a = qd6Var;
        this.d = new td6(this, qd6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new rb4(0, new yl4((Object) this, (byte) 12), interpolator, j);
        }
    }

    public final void h(float f) {
        td6 td6Var = this.d;
        boolean z = td6Var.a.p(f) || (td6Var.c.a(f) || (td6Var.g.a(f) || (td6Var.f.a(f) || (td6Var.e.a(f) || (td6Var.d.a(f) || td6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rd6 rd6Var = (rd6) obj;
            boolean z2 = rd6Var.f.a(f) || (rd6Var.e.a(f) || (rd6Var.d.a(f) || rd6Var.c.a(f)));
            Object obj2 = rd6Var.a;
            if (obj2 instanceof onc) {
                z2 = ((onc) obj2).a(f) || z2;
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

    public final rd6 i(int i) {
        return (rd6) this.b.get(i);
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
            rd6 rd6Var = (rd6) obj;
            Object obj2 = rd6Var.a;
            nnc nncVar = rd6Var.f;
            onc oncVar = rd6Var.e;
            if (obj2 instanceof sd6) {
                sd6 sd6Var = (sd6) obj2;
                boolean z2 = rd6Var.b == 0;
                arrayList2.size();
                int b = sd6Var.b(z2);
                int width = sd6Var.getWidth();
                int height = sd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || rd6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    oncVar.d(i, i2, i6, i7);
                    nncVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (oncVar.b(f, f2, f3, f4)) {
                        k();
                        oncVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (nncVar.b(f5)) {
                        k();
                        nncVar.c = f5;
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
                Object obj4 = ((rd6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((rd6) obj5).a;
        }
        td6 td6Var = this.d;
        if (!z) {
            td6Var.f.d(i);
            td6Var.g.d(i2);
            td6Var.d.d(i3);
            td6Var.e.d(i4);
            td6Var.a.e();
            return;
        }
        nnc nncVar2 = td6Var.f;
        qd6 qd6Var = td6Var.a;
        nnc nncVar3 = td6Var.e;
        nnc nncVar4 = td6Var.d;
        nnc nncVar5 = td6Var.g;
        float f6 = i;
        if (nncVar2.b(f6)) {
            k();
            td6Var.f.c = f6;
        }
        float f7 = i2;
        if (nncVar5.b(f7)) {
            k();
            nncVar5.c = f7;
        }
        float f8 = i3;
        if (nncVar4.b(f8)) {
            k();
            nncVar4.c = f8;
        }
        float f9 = i4;
        if (nncVar3.b(f9)) {
            k();
            nncVar3.c = f9;
        }
        if (qd6Var.j()) {
            k();
            qd6Var.r();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        rb4 rb4Var = this.c;
        if (rb4Var == null) {
            l(false);
            return;
        }
        rb4Var.b();
        l(false);
        rb4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rd6 rd6Var = (rd6) arrayList.get(size);
            rd6Var.a(z);
            if (rd6Var.c() == 0.0f && rd6Var.h) {
                arrayList.remove(size);
                Object obj = rd6Var.a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        td6 td6Var = this.d;
        td6Var.b.c(z);
        td6Var.d.c(z);
        td6Var.e.c(z);
        td6Var.f.c(z);
        td6Var.g.c(z);
        td6Var.c.c(z);
        td6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        rb4 rb4Var = this.c;
        td6 td6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (rb4Var != null) {
                rb4Var.b();
                l(false);
                rb4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((rd6) arrayList2.get(size)).a;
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
                    rd6 rd6Var = new rd6(arrayList.size(), it.next(), true);
                    arrayList2.add(rd6Var);
                    arrayList.add(rd6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            td6Var.a(size2, false);
            j(false);
            this.a.C();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((rd6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((rd6) obj2).d.b(0.0f)) {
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
                    rd6 rd6Var2 = (rd6) obj3;
                    if (rd6Var2.d.b(0.0f)) {
                        k();
                        rd6Var2.d.c = 0.0f;
                        rd6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, rd6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        td6Var.a(arrayList.size(), true);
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
                rd6 rd6Var3 = (rd6) arrayList2.get(i6);
                Object obj4 = rd6Var3.a;
                nnc nncVar = rd6Var3.d;
                nnc nncVar2 = rd6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (nncVar2.b(f)) {
                        k();
                        nncVar2.c = f;
                    }
                    if (rd6Var3.b != indexOf) {
                        rd6Var3.b = indexOf;
                        z5 = z5 || !rd6Var3.h;
                        z6 = true;
                    }
                    if (nncVar.b(1.0f)) {
                        k();
                        nncVar.c = 1.0f;
                        rd6Var3.h = false;
                        arrayList.add(rd6Var3);
                        td6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (nncVar.b(0.0f)) {
                    k();
                    nncVar.c = 0.0f;
                    rd6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(rd6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, rd6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        ld8.h();
                        return;
                    }
                    td6Var.a(arrayList.size(), true);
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
                            if (((rd6) obj6).a == null) {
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
                            if (obj5.equals(((rd6) obj7).a)) {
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
                        rd6 rd6Var4 = new rd6(i7, obj5, false);
                        rd6Var4.d.c = 1.0f;
                        rd6Var4.h = false;
                        arrayList2.add(rd6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, rd6Var4);
                        if (binarySearch3 >= 0) {
                            ji6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, rd6Var4);
                            td6Var.a(arrayList.size(), true);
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
            if (rb4Var != null) {
                rb4Var.a(1.0f);
                return;
            }
            return;
        }
        if (rb4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                rd6 rd6Var5 = (rd6) obj8;
                nnc nncVar3 = rd6Var5.d;
                nncVar3.b = nncVar3.a;
                nnc nncVar4 = rd6Var5.c;
                nncVar4.b = nncVar4.a;
            }
        }
    }
}
