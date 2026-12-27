// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jaa {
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
    public final haa n = new haa(this, 4);
    public final dv6 p = new dv6();

    public jaa(int i) {
        this.a = i;
        this.b = wp7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            iaa iaaVar = (iaa) arrayList.get(i);
            if (iaaVar.b) {
                arrayList2.add(Long.valueOf(iaaVar.a));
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
            iaa iaaVar = (iaa) arrayList.get(i);
            if (iaaVar.b) {
                iaaVar.b = false;
                arrayList3.add(iaaVar);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            iaa iaaVar2 = (iaa) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(iaaVar2.a));
            if (indexOf >= 0) {
                iaaVar2.k = indexOf;
                iaaVar2.b = true;
                arrayList4.add(iaaVar2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new ev7((byte) 25));
        Collections.sort(arrayList4, new ev7((byte) 26));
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
            ms7 b0 = ms7.b0(i);
            b0.a.b(new wz9(this, b0, (byte) 17));
        }
        this.b = true;
        wp7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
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
        long e = aee.h(this.a).e();
        ArrayList arrayList = this.j;
        return (arrayList.size() == 1 && ((iaa) arrayList.get(0)).a == e) ? false : true;
    }

    public final void f(long j, ege egeVar) {
        iaa iaaVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i >= arrayList.size()) {
                iaaVar = null;
                break;
            }
            iaaVar = (iaa) arrayList.get(i);
            if (iaaVar.a == j) {
                break;
            } else {
                i++;
            }
        }
        if (iaaVar != null && iaaVar.e > 0 && iaaVar.i) {
            if (egeVar != null) {
                egeVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        dv6 dv6Var = this.p;
        ArrayList arrayList2 = (ArrayList) dv6Var.f(j);
        if (arrayList2 != null) {
            if (egeVar != null) {
                arrayList2.add(egeVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (egeVar != null) {
            arrayList3.add(egeVar);
        }
        dv6Var.k(j, arrayList3);
        q6d q6dVar = new q6d();
        int i2 = this.a;
        q6dVar.peer = wp7.w1(i2).n1(j);
        q6dVar.limit = 1;
        q6dVar.hash = 0L;
        q6dVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
        q6dVar.offset_date = ConnectionsManager.DEFAULT_DATACENTER_ID;
        q6dVar.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(q6dVar, new oz2(this, j, (byte) 3));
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
            haa haaVar = new haa(this, (byte) 3);
            if (z2) {
                return;
            }
            this.k = true;
            long e = aee.h(i).e();
            ms7 b0 = ms7.b0(i);
            b0.a.b(new oh9((Object) this, (Object) b0, e, (Object) haaVar, (byte) 2));
            return;
        }
        if (z) {
            return;
        }
        this.d = true;
        n6d n6dVar = new n6d();
        ArrayList arrayList = this.i;
        iaa iaaVar = arrayList.isEmpty() ? null : (iaa) w50.g(1, arrayList);
        if (iaaVar != null) {
            n6dVar.offset_id = iaaVar.c;
            n6dVar.offset_date = iaaVar.c();
            n6dVar.offset_peer = wp7.w1(i).n1(iaaVar.a);
        } else {
            n6dVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            n6dVar.offset_date = 0;
            n6dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        n6dVar.limit = 20;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        ArrayList arrayList3 = this.j;
        arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + n6dVar.limit, arrayList3.size())));
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            iaa iaaVar2 = (iaa) arrayList2.get(i2);
            long s = c57.s(n6dVar.hash, iaaVar2.b ? 1L : 0L);
            n6dVar.hash = s;
            long s2 = c57.s(s, Math.abs(iaaVar2.a));
            n6dVar.hash = s2;
            long s3 = c57.s(s2, iaaVar2.c);
            n6dVar.hash = s3;
            n6dVar.hash = c57.s(s3, iaaVar2.c());
        }
        ConnectionsManager.getInstance(i).sendRequest(n6dVar, new tn7(this, arrayList2, (byte) 21));
    }

    public final void h(p8c p8cVar) {
        boolean z = false;
        if (p8cVar instanceof kdc) {
            kdc kdcVar = (kdc) p8cVar;
            TLRPC.DialogPeer dialogPeer = kdcVar.peer;
            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                long n = cm3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, kdcVar.pinned, false);
            }
        } else if (p8cVar instanceof qcc) {
            qcc qccVar = (qcc) p8cVar;
            ArrayList arrayList2 = new ArrayList(qccVar.order.size());
            for (int i = 0; i < qccVar.order.size(); i++) {
                TLRPC.DialogPeer dialogPeer2 = qccVar.order.get(i);
                if (dialogPeer2 instanceof TLRPC.TL_dialogPeer) {
                    arrayList2.add(Long.valueOf(cm3.n(((TLRPC.TL_dialogPeer) dialogPeer2).peer)));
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
            if (((iaa) arrayList.get(i2)).a == j) {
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
            if (((iaa) arrayList2.get(i4)).a == j) {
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
            if (((iaa) arrayList3.get(i)).a == j) {
                arrayList3.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void k() {
        l();
        haa haaVar = this.n;
        an.r(haaVar);
        an.i3(haaVar, 450L);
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
            iaa iaaVar = (iaa) arrayList.get(i);
            if (iaaVar.b && !hashSet.contains(Long.valueOf(iaaVar.a)) && !iaaVar.d()) {
                arrayList3.add(iaaVar);
                hashSet.add(Long.valueOf(iaaVar.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            iaa iaaVar2 = (iaa) arrayList2.get(i2);
            if (iaaVar2.b && !hashSet.contains(Long.valueOf(iaaVar2.a)) && !iaaVar2.d()) {
                arrayList3.add(iaaVar2);
                hashSet.add(Long.valueOf(iaaVar2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iaa iaaVar3 = (iaa) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(iaaVar3.a)) && !iaaVar3.d()) {
                arrayList4.add(iaaVar3);
                hashSet.add(Long.valueOf(iaaVar3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                iaa iaaVar4 = (iaa) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(iaaVar4.a)) && !iaaVar4.d()) {
                    arrayList4.add(iaaVar4);
                    hashSet.add(Long.valueOf(iaaVar4.a));
                }
            }
        }
        Collections.sort(arrayList4, new ev7((byte) 27));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        q28.f(i5).k(q28.m3, new Object[0]);
        if (e() || !wp7.w1(i5).V3) {
            return;
        }
        wp7.w1(i5).i5(false);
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
        if (arrayList2.size() <= (aee.h(i).p() ? wp7.w1(i).r4.y2.f() : wp7.w1(i).r4.x2.f()) && !j(d, arrayList2)) {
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
        h8d h8dVar = new h8d();
        h8dVar.order = new ArrayList<>();
        h8dVar.force = true;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            int i2 = this.a;
            if (i >= size) {
                ConnectionsManager.getInstance(i2).sendRequest(h8dVar, null);
                k();
                return;
            } else {
                long longValue = ((Long) arrayList.get(i)).longValue();
                b3c b3cVar = new b3c();
                b3cVar.peer = wp7.w1(i2).n1(longValue);
                h8dVar.order.add(b3cVar);
                i++;
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        ArrayList arrayList2;
        dv6 dv6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        dv6 dv6Var2 = new dv6();
        dv6 dv6Var3 = new dv6();
        int i3 = this.a;
        long e = aee.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long X1 = hh7.X1(e, message);
            if (X1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) dv6Var2.f(X1);
                if (message2 == null || message2.id < message.id) {
                    dv6Var2.k(X1, message);
                }
                Integer num = (Integer) dv6Var3.f(X1);
                dv6Var3.k(X1, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < dv6Var2.m()) {
            long j = dv6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) dv6Var2.n(i5);
            Integer num2 = (Integer) dv6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 >= arrayList2.size()) {
                    dv6Var = dv6Var2;
                    z = false;
                    break;
                }
                iaa iaaVar = (iaa) arrayList2.get(i6);
                dv6Var = dv6Var2;
                if (iaaVar.a == j) {
                    int i7 = iaaVar.c;
                    int i8 = message3.id;
                    if (i7 < i8 || (i8 < 0 && message3.date > iaaVar.c())) {
                        if (iaaVar.c < message3.id) {
                            int i9 = 0;
                            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                if (((TLRPC.Message) arrayList.get(i10)).id > iaaVar.c) {
                                    i9++;
                                }
                            }
                            iaaVar.e += i9;
                        }
                        hh7 hh7Var = new hh7(i3, message3, false, false);
                        iaaVar.d = hh7Var;
                        iaaVar.c = hh7Var.i1();
                        z3 = true;
                    }
                    int i11 = iaaVar.e;
                    if (num2 != null) {
                        i11 = Math.max(num2.intValue(), i11);
                    }
                    num2 = Integer.valueOf(i11);
                    z = true;
                } else {
                    i6++;
                    dv6Var2 = dv6Var;
                }
            }
            if (!z) {
                iaa a = iaa.a(i3, message3);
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
                iaa iaaVar2 = (iaa) arrayList3.get(i12);
                if (iaaVar2.a == j) {
                    int i13 = iaaVar2.c;
                    int i14 = message3.id;
                    if (i13 < i14 || (i14 < 0 && message3.date > iaaVar2.c())) {
                        if (iaaVar2.c < message3.id) {
                            int i15 = 0;
                            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                if (((TLRPC.Message) arrayList.get(i16)).id > iaaVar2.c) {
                                    i15++;
                                }
                            }
                            iaaVar2.e += i15;
                        }
                        i = 0;
                        hh7 hh7Var2 = new hh7(i3, message3, false, false);
                        iaaVar2.d = hh7Var2;
                        iaaVar2.c = hh7Var2.i1();
                        z3 = true;
                    } else {
                        i = 0;
                    }
                    int i17 = iaaVar2.e;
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
                iaa a2 = iaa.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            dv6Var2 = dv6Var;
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
            iaa iaaVar = (iaa) arrayList.get(i2);
            if (iaaVar.a != j) {
                i2++;
            } else if (iaaVar.e != i || (!iaaVar.i && z)) {
                iaaVar.e = i;
                iaaVar.i = true;
                return true;
            }
        }
        return false;
    }
}
