// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ht9 {
    public final int a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean o;
    public final ArrayList c = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final dt9 n = new dt9(this, 4);
    public final xj6 p = new xj6();

    public ht9(int i) {
        this.a = i;
        this.b = rd7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            gt9 gt9Var = (gt9) arrayList.get(i);
            if (gt9Var.b) {
                arrayList2.add(Long.valueOf(gt9Var.a));
            }
        }
        return arrayList2;
    }

    public static boolean j(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() == arrayList2.size()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (Objects.equals(arrayList.get(i), arrayList2.get(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean n(ArrayList arrayList, ArrayList arrayList2) {
        if (j(arrayList2, d(arrayList))) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        while (i < arrayList.size()) {
            gt9 gt9Var = (gt9) arrayList.get(i);
            if (gt9Var.b) {
                gt9Var.b = false;
                arrayList3.add(gt9Var);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            gt9 gt9Var2 = (gt9) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(gt9Var2.a));
            if (indexOf >= 0) {
                gt9Var2.k = indexOf;
                gt9Var2.b = true;
                arrayList4.add(gt9Var2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new pe7((byte) 29));
        Collections.sort(arrayList4, new et9((byte) 0));
        arrayList.addAll(0, arrayList4);
        return true;
    }

    public final void a() {
        this.c.clear();
        this.i.clear();
        this.e = false;
        this.g = 0;
        this.h = 0;
        this.f = false;
        this.l = true;
        boolean z = this.o;
        int i = this.a;
        if (!z) {
            this.o = true;
            hg7 c0 = hg7.c0(i);
            c0.a.b(new hf9(this, c0, (byte) 22));
        }
        this.b = true;
        rd7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
    }

    public final void b() {
        this.g = 0;
        this.j.clear();
        this.i.clear();
        this.c.clear();
        k();
    }

    public final int c() {
        return this.f ? this.j.size() : this.e ? this.g - this.h : this.c.size();
    }

    public final boolean e() {
        if (c() <= 0) {
            return false;
        }
        long e = yhf.h(this.a).e();
        ArrayList arrayList = this.j;
        return (arrayList.size() == 1 && ((gt9) arrayList.get(0)).a == e) ? false : true;
    }

    public final void f(long j, xjf xjfVar) {
        gt9 gt9Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i >= arrayList.size()) {
                gt9Var = null;
                break;
            }
            gt9Var = (gt9) arrayList.get(i);
            if (gt9Var.a == j) {
                break;
            } else {
                i++;
            }
        }
        if (gt9Var != null && gt9Var.e > 0 && gt9Var.i) {
            if (xjfVar != null) {
                xjfVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        xj6 xj6Var = this.p;
        ArrayList arrayList2 = (ArrayList) xj6Var.f(j);
        if (arrayList2 != null) {
            if (xjfVar != null) {
                arrayList2.add(xjfVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (xjfVar != null) {
            arrayList3.add(xjfVar);
        }
        xj6Var.k(j, arrayList3);
        bce bceVar = new bce();
        int i2 = this.a;
        bceVar.peer = rd7.w1(i2).n1(j);
        bceVar.limit = 1;
        bceVar.hash = 0L;
        bceVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bceVar.offset_date = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bceVar.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(bceVar, new ju2(this, j, (byte) 5));
    }

    public final void g(boolean z) {
        boolean z2;
        this.m = z;
        if (this.d || this.f || (z2 = this.k)) {
            return;
        }
        boolean z3 = this.l;
        int i = this.a;
        if (!z3) {
            dt9 dt9Var = new dt9(this, (byte) 3);
            if (z2) {
                return;
            }
            this.k = true;
            long e = yhf.h(i).e();
            hg7 c0 = hg7.c0(i);
            c0.a.b(new n29((Object) this, (Object) c0, e, (Object) dt9Var, (byte) 2));
            return;
        }
        if (z) {
            return;
        }
        this.d = true;
        ybe ybeVar = new ybe();
        ArrayList arrayList = this.i;
        gt9 gt9Var = arrayList.isEmpty() ? null : (gt9) b50.g(1, arrayList);
        if (gt9Var != null) {
            ybeVar.offset_id = gt9Var.c;
            ybeVar.offset_date = gt9Var.c();
            ybeVar.offset_peer = rd7.w1(i).n1(gt9Var.a);
        } else {
            ybeVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            ybeVar.offset_date = 0;
            ybeVar.offset_peer = new z2c();
        }
        ybeVar.limit = 20;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        ArrayList arrayList3 = this.j;
        arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + ybeVar.limit, arrayList3.size())));
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            gt9 gt9Var2 = (gt9) arrayList2.get(i2);
            long s = ut6.s(ybeVar.hash, gt9Var2.b ? 1L : 0L);
            ybeVar.hash = s;
            long s2 = ut6.s(s, Math.abs(gt9Var2.a));
            ybeVar.hash = s2;
            long s3 = ut6.s(s2, gt9Var2.c);
            ybeVar.hash = s3;
            ybeVar.hash = ut6.s(s3, gt9Var2.c());
        }
        ConnectionsManager.getInstance(i).sendRequest(ybeVar, new c87(this, arrayList2, (byte) 22));
    }

    public final void h(e2d e2dVar) {
        boolean z = false;
        if (e2dVar instanceof z6d) {
            z6d z6dVar = (z6d) e2dVar;
            urb urbVar = z6dVar.peer;
            if (urbVar instanceof vrb) {
                long n = pth.n(((vrb) urbVar).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, z6dVar.pinned, false);
            }
        } else if (e2dVar instanceof f6d) {
            f6d f6dVar = (f6d) e2dVar;
            ArrayList arrayList2 = new ArrayList(f6dVar.order.size());
            for (int i = 0; i < f6dVar.order.size(); i++) {
                urb urbVar2 = f6dVar.order.get(i);
                if (urbVar2 instanceof vrb) {
                    arrayList2.add(Long.valueOf(pth.n(((vrb) urbVar2).peer)));
                }
            }
            boolean n2 = n(this.i, arrayList2);
            boolean n3 = n(this.c, arrayList2);
            if (n2 || n3) {
                z = true;
            }
        }
        if (z) {
            k();
        }
    }

    public final int i(long j) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (((gt9) arrayList.get(i2)).a == j) {
                arrayList.remove(i2);
                i3++;
                i2--;
            }
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i4 >= arrayList2.size()) {
                break;
            }
            if (((gt9) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i >= arrayList3.size()) {
                return Math.max(i3, i5);
            }
            if (((gt9) arrayList3.get(i)).a == j) {
                arrayList3.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void k() {
        l();
        dt9 dt9Var = this.n;
        pm.r(dt9Var);
        pm.i3(dt9Var, 450L);
    }

    public final void l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.j;
        arrayList3.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            gt9 gt9Var = (gt9) arrayList.get(i);
            if (gt9Var.b && !hashSet.contains(Long.valueOf(gt9Var.a)) && !gt9Var.d()) {
                arrayList3.add(gt9Var);
                hashSet.add(Long.valueOf(gt9Var.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            gt9 gt9Var2 = (gt9) arrayList2.get(i2);
            if (gt9Var2.b && !hashSet.contains(Long.valueOf(gt9Var2.a)) && !gt9Var2.d()) {
                arrayList3.add(gt9Var2);
                hashSet.add(Long.valueOf(gt9Var2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            gt9 gt9Var3 = (gt9) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(gt9Var3.a)) && !gt9Var3.d()) {
                arrayList4.add(gt9Var3);
                hashSet.add(Long.valueOf(gt9Var3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                gt9 gt9Var4 = (gt9) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(gt9Var4.a)) && !gt9Var4.d()) {
                    arrayList4.add(gt9Var4);
                    hashSet.add(Long.valueOf(gt9Var4.a));
                }
            }
        }
        Collections.sort(arrayList4, new et9((byte) 1));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        jq7.f(i5).k(jq7.m3, new Object[0]);
        if (e() || !rd7.w1(i5).V3) {
            return;
        }
        rd7.w1(i5).g5(false);
    }

    public final boolean m(ArrayList arrayList, boolean z, boolean z2) {
        ArrayList d = d(this.j);
        ArrayList arrayList2 = new ArrayList(d);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Long l = (Long) arrayList.get(size);
            l.getClass();
            if (!z) {
                arrayList2.remove(l);
            } else if (!arrayList2.contains(l)) {
                arrayList2.add(0, l);
            }
        }
        int i = this.a;
        if (arrayList2.size() <= (yhf.h(i).p() ? rd7.w1(i).r4.A2.f() : rd7.w1(i).r4.z2.f()) && !j(d, arrayList2)) {
            if (z2) {
                o(arrayList2);
                return true;
            }
            boolean n = n(this.i, arrayList2);
            boolean n2 = n(this.c, arrayList2);
            if (n || n2) {
                return true;
            }
        }
        return false;
    }

    public final void o(ArrayList arrayList) {
        boolean n = n(this.i, arrayList);
        boolean n2 = n(this.c, arrayList);
        if (!n && !n2) {
            return;
        }
        tde tdeVar = new tde();
        tdeVar.order = new ArrayList<>();
        tdeVar.force = true;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            int i2 = this.a;
            if (i >= size) {
                ConnectionsManager.getInstance(i2).sendRequest(tdeVar, null);
                k();
                return;
            } else {
                long longValue = ((Long) arrayList.get(i)).longValue();
                ezb ezbVar = new ezb();
                ezbVar.peer = rd7.w1(i2).n1(longValue);
                tdeVar.order.add(ezbVar);
                i++;
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        ArrayList arrayList2;
        xj6 xj6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        xj6 xj6Var2 = new xj6();
        xj6 xj6Var3 = new xj6();
        int i3 = this.a;
        long e = yhf.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            a9c a9cVar = (a9c) arrayList.get(i4);
            long Y1 = n57.Y1(e, a9cVar);
            if (Y1 == e || (a9cVar.id >= 0 && (a9cVar.send_state == 0 || a9cVar.fwd_from == null))) {
                a9c a9cVar2 = (a9c) xj6Var2.f(Y1);
                if (a9cVar2 == null || a9cVar2.id < a9cVar.id) {
                    xj6Var2.k(Y1, a9cVar);
                }
                Integer num = (Integer) xj6Var3.f(Y1);
                xj6Var3.k(Y1, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < xj6Var2.m()) {
            long j = xj6Var2.j(i5);
            a9c a9cVar3 = (a9c) xj6Var2.n(i5);
            Integer num2 = (Integer) xj6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 >= arrayList2.size()) {
                    xj6Var = xj6Var2;
                    z = false;
                    break;
                }
                gt9 gt9Var = (gt9) arrayList2.get(i6);
                xj6Var = xj6Var2;
                if (gt9Var.a == j) {
                    int i7 = gt9Var.c;
                    int i8 = a9cVar3.id;
                    if (i7 < i8 || (i8 < 0 && a9cVar3.date > gt9Var.c())) {
                        if (gt9Var.c < a9cVar3.id) {
                            int i9 = 0;
                            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                if (((a9c) arrayList.get(i10)).id > gt9Var.c) {
                                    i9++;
                                }
                            }
                            gt9Var.e += i9;
                        }
                        n57 n57Var = new n57(i3, a9cVar3, false, false);
                        gt9Var.d = n57Var;
                        gt9Var.c = n57Var.j1();
                        z3 = true;
                    }
                    int i11 = gt9Var.e;
                    if (num2 != null) {
                        i11 = Math.max(num2.intValue(), i11);
                    }
                    num2 = Integer.valueOf(i11);
                    z = true;
                } else {
                    i6++;
                    xj6Var2 = xj6Var;
                }
            }
            if (!z) {
                gt9 a = gt9.a(i3, a9cVar3);
                if (num2 != null) {
                    a.e = num2.intValue();
                }
                arrayList2.add(a);
                z3 = true;
            }
            int i12 = 0;
            while (true) {
                arrayList3 = this.i;
                if (i12 >= arrayList3.size()) {
                    i = 0;
                    z2 = false;
                    break;
                }
                gt9 gt9Var2 = (gt9) arrayList3.get(i12);
                if (gt9Var2.a == j) {
                    int i13 = gt9Var2.c;
                    int i14 = a9cVar3.id;
                    if (i13 < i14 || (i14 < 0 && a9cVar3.date > gt9Var2.c())) {
                        if (gt9Var2.c < a9cVar3.id) {
                            int i15 = 0;
                            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                if (((a9c) arrayList.get(i16)).id > gt9Var2.c) {
                                    i15++;
                                }
                            }
                            gt9Var2.e += i15;
                        }
                        i = 0;
                        n57 n57Var2 = new n57(i3, a9cVar3, false, false);
                        gt9Var2.d = n57Var2;
                        gt9Var2.c = n57Var2.j1();
                        z3 = true;
                    } else {
                        i = 0;
                    }
                    int i17 = gt9Var2.e;
                    if (num2 != null) {
                        i17 = Math.max(num2.intValue(), i17);
                    }
                    num2 = Integer.valueOf(i17);
                    z2 = true;
                } else {
                    i12++;
                }
            }
            if (!z2) {
                gt9 a2 = gt9.a(i3, a9cVar3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            xj6Var2 = xj6Var;
        }
        return z3;
    }

    public final boolean q(int i, long j, boolean z) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i2 >= arrayList.size()) {
                break;
            }
            gt9 gt9Var = (gt9) arrayList.get(i2);
            if (gt9Var.a != j) {
                i2++;
            } else if (gt9Var.e != i || (!gt9Var.i && z)) {
                gt9Var.e = i;
                gt9Var.i = true;
                return true;
            }
        }
        return false;
    }
}
