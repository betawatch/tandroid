// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s1a {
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
    public final q1a n = new q1a(this, 4);
    public final xo6 p = new xo6();

    public s1a(int i) {
        this.a = i;
        this.b = gj7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            r1a r1aVar = (r1a) arrayList.get(i);
            if (r1aVar.b) {
                arrayList2.add(Long.valueOf(r1aVar.a));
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
            r1a r1aVar = (r1a) arrayList.get(i);
            if (r1aVar.b) {
                r1aVar.b = false;
                arrayList3.add(r1aVar);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            r1a r1aVar2 = (r1a) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(r1aVar2.a));
            if (indexOf >= 0) {
                r1aVar2.k = indexOf;
                r1aVar2.b = true;
                arrayList4.add(r1aVar2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new yk7((byte) 26));
        Collections.sort(arrayList4, new yk7((byte) 27));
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
            xl7 b0 = xl7.b0(i);
            b0.a.b(new or9(this, b0, (byte) 17));
        }
        this.b = true;
        gj7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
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
        long e = b6f.h(this.a).e();
        ArrayList arrayList = this.j;
        return (arrayList.size() == 1 && ((r1a) arrayList.get(0)).a == e) ? false : true;
    }

    public final void f(long j, d8f d8fVar) {
        r1a r1aVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i >= arrayList.size()) {
                r1aVar = null;
                break;
            }
            r1aVar = (r1a) arrayList.get(i);
            if (r1aVar.a == j) {
                break;
            } else {
                i++;
            }
        }
        if (r1aVar != null && r1aVar.e > 0 && r1aVar.i) {
            if (d8fVar != null) {
                d8fVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        xo6 xo6Var = this.p;
        ArrayList arrayList2 = (ArrayList) xo6Var.f(j);
        if (arrayList2 != null) {
            if (d8fVar != null) {
                arrayList2.add(d8fVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (d8fVar != null) {
            arrayList3.add(d8fVar);
        }
        xo6Var.k(j, arrayList3);
        yzd yzdVar = new yzd();
        int i2 = this.a;
        yzdVar.peer = gj7.w1(i2).n1(j);
        yzdVar.limit = 1;
        yzdVar.hash = 0L;
        yzdVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
        yzdVar.offset_date = ConnectionsManager.DEFAULT_DATACENTER_ID;
        yzdVar.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(yzdVar, new vw2(this, j, (byte) 4));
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
            q1a q1aVar = new q1a(this, (byte) 3);
            if (z2) {
                return;
            }
            this.k = true;
            long e = b6f.h(i).e();
            xl7 b0 = xl7.b0(i);
            b0.a.b(new o99((Object) this, (Object) b0, e, (Object) q1aVar, (byte) 2));
            return;
        }
        if (z) {
            return;
        }
        this.d = true;
        vzd vzdVar = new vzd();
        ArrayList arrayList = this.i;
        r1a r1aVar = arrayList.isEmpty() ? null : (r1a) h50.g(1, arrayList);
        if (r1aVar != null) {
            vzdVar.offset_id = r1aVar.c;
            vzdVar.offset_date = r1aVar.c();
            vzdVar.offset_peer = gj7.w1(i).n1(r1aVar.a);
        } else {
            vzdVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            vzdVar.offset_date = 0;
            vzdVar.offset_peer = new x5c();
        }
        vzdVar.limit = 20;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        ArrayList arrayList3 = this.j;
        arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + vzdVar.limit, arrayList3.size())));
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            r1a r1aVar2 = (r1a) arrayList2.get(i2);
            long s = sy6.s(vzdVar.hash, r1aVar2.b ? 1L : 0L);
            vzdVar.hash = s;
            long s2 = sy6.s(s, Math.abs(r1aVar2.a));
            vzdVar.hash = s2;
            long s3 = sy6.s(s2, r1aVar2.c);
            vzdVar.hash = s3;
            vzdVar.hash = sy6.s(s3, r1aVar2.c());
        }
        ConnectionsManager.getInstance(i).sendRequest(vzdVar, new eh7(this, arrayList2, (byte) 21));
    }

    public final void h(zsc zscVar) {
        boolean z = false;
        if (zscVar instanceof uxc) {
            uxc uxcVar = (uxc) zscVar;
            eyb eybVar = uxcVar.peer;
            if (eybVar instanceof fyb) {
                long n = fj3.n(((fyb) eybVar).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, uxcVar.pinned, false);
            }
        } else if (zscVar instanceof axc) {
            axc axcVar = (axc) zscVar;
            ArrayList arrayList2 = new ArrayList(axcVar.order.size());
            for (int i = 0; i < axcVar.order.size(); i++) {
                eyb eybVar2 = axcVar.order.get(i);
                if (eybVar2 instanceof fyb) {
                    arrayList2.add(Long.valueOf(fj3.n(((fyb) eybVar2).peer)));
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
            if (((r1a) arrayList.get(i2)).a == j) {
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
            if (((r1a) arrayList2.get(i4)).a == j) {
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
            if (((r1a) arrayList3.get(i)).a == j) {
                arrayList3.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void k() {
        l();
        q1a q1aVar = this.n;
        nm.r(q1aVar);
        nm.i3(q1aVar, 450L);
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
            r1a r1aVar = (r1a) arrayList.get(i);
            if (r1aVar.b && !hashSet.contains(Long.valueOf(r1aVar.a)) && !r1aVar.d()) {
                arrayList3.add(r1aVar);
                hashSet.add(Long.valueOf(r1aVar.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            r1a r1aVar2 = (r1a) arrayList2.get(i2);
            if (r1aVar2.b && !hashSet.contains(Long.valueOf(r1aVar2.a)) && !r1aVar2.d()) {
                arrayList3.add(r1aVar2);
                hashSet.add(Long.valueOf(r1aVar2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            r1a r1aVar3 = (r1a) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(r1aVar3.a)) && !r1aVar3.d()) {
                arrayList4.add(r1aVar3);
                hashSet.add(Long.valueOf(r1aVar3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                r1a r1aVar4 = (r1a) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(r1aVar4.a)) && !r1aVar4.d()) {
                    arrayList4.add(r1aVar4);
                    hashSet.add(Long.valueOf(r1aVar4.a));
                }
            }
        }
        Collections.sort(arrayList4, new yk7((byte) 28));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        yv7.f(i5).k(yv7.m3, new Object[0]);
        if (e() || !gj7.w1(i5).V3) {
            return;
        }
        gj7.w1(i5).i5(false);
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
        if (arrayList2.size() <= (b6f.h(i).p() ? gj7.w1(i).r4.y2.f() : gj7.w1(i).r4.x2.f()) && !j(d, arrayList2)) {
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
        p1e p1eVar = new p1e();
        p1eVar.order = new ArrayList<>();
        p1eVar.force = true;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            int i2 = this.a;
            if (i >= size) {
                ConnectionsManager.getInstance(i2).sendRequest(p1eVar, null);
                k();
                return;
            } else {
                long longValue = ((Long) arrayList.get(i)).longValue();
                e3c e3cVar = new e3c();
                e3cVar.peer = gj7.w1(i2).n1(longValue);
                p1eVar.order.add(e3cVar);
                i++;
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        ArrayList arrayList2;
        xo6 xo6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        xo6 xo6Var2 = new xo6();
        xo6 xo6Var3 = new xo6();
        int i3 = this.a;
        long e = b6f.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long Y1 = xa7.Y1(e, message);
            if (Y1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) xo6Var2.f(Y1);
                if (message2 == null || message2.id < message.id) {
                    xo6Var2.k(Y1, message);
                }
                Integer num = (Integer) xo6Var3.f(Y1);
                xo6Var3.k(Y1, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < xo6Var2.m()) {
            long j = xo6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) xo6Var2.n(i5);
            Integer num2 = (Integer) xo6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 >= arrayList2.size()) {
                    xo6Var = xo6Var2;
                    z = false;
                    break;
                }
                r1a r1aVar = (r1a) arrayList2.get(i6);
                xo6Var = xo6Var2;
                if (r1aVar.a == j) {
                    int i7 = r1aVar.c;
                    int i8 = message3.id;
                    if (i7 < i8 || (i8 < 0 && message3.date > r1aVar.c())) {
                        if (r1aVar.c < message3.id) {
                            int i9 = 0;
                            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                if (((TLRPC.Message) arrayList.get(i10)).id > r1aVar.c) {
                                    i9++;
                                }
                            }
                            r1aVar.e += i9;
                        }
                        xa7 xa7Var = new xa7(i3, message3, false, false);
                        r1aVar.d = xa7Var;
                        r1aVar.c = xa7Var.j1();
                        z3 = true;
                    }
                    int i11 = r1aVar.e;
                    if (num2 != null) {
                        i11 = Math.max(num2.intValue(), i11);
                    }
                    num2 = Integer.valueOf(i11);
                    z = true;
                } else {
                    i6++;
                    xo6Var2 = xo6Var;
                }
            }
            if (!z) {
                r1a a = r1a.a(i3, message3);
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
                r1a r1aVar2 = (r1a) arrayList3.get(i12);
                if (r1aVar2.a == j) {
                    int i13 = r1aVar2.c;
                    int i14 = message3.id;
                    if (i13 < i14 || (i14 < 0 && message3.date > r1aVar2.c())) {
                        if (r1aVar2.c < message3.id) {
                            int i15 = 0;
                            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                if (((TLRPC.Message) arrayList.get(i16)).id > r1aVar2.c) {
                                    i15++;
                                }
                            }
                            r1aVar2.e += i15;
                        }
                        i = 0;
                        xa7 xa7Var2 = new xa7(i3, message3, false, false);
                        r1aVar2.d = xa7Var2;
                        r1aVar2.c = xa7Var2.j1();
                        z3 = true;
                    } else {
                        i = 0;
                    }
                    int i17 = r1aVar2.e;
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
                r1a a2 = r1a.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            xo6Var2 = xo6Var;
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
            r1a r1aVar = (r1a) arrayList.get(i2);
            if (r1aVar.a != j) {
                i2++;
            } else if (r1aVar.e != i || (!r1aVar.i && z)) {
                r1aVar.e = i;
                r1aVar.i = true;
                return true;
            }
        }
        return false;
    }
}
