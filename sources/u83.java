// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u83 implements hk4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final j5 i;
    public final gz6 j;
    public final b59 k;
    public final List l;
    public final bv5 m;

    public u83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, b59 b59Var, j5 j5Var, gz6 gz6Var, ArrayList arrayList, List list) {
        bv5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = b59Var;
        this.i = j5Var;
        this.j = gz6Var;
        this.l = arrayList;
        if (list == null) {
            zu5 zu5Var = bv5.b;
            q = li9.e;
        } else {
            q = bv5.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((si6) p1f.b(list)).a;
    }

    @Override // hk4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new zmb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            zmb zmbVar = (zmb) linkedList.peek();
            zmbVar.getClass();
            if (zmbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                of8 b = b(i2);
                List list2 = b.c;
                zmb zmbVar2 = (zmb) linkedList.poll();
                zmbVar2.getClass();
                int i3 = zmbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = zmbVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((yk9) list3.get(zmbVar2.c));
                        zmbVar2 = (zmb) linkedList.poll();
                        zmbVar2.getClass();
                        i = zmbVar2.a;
                        j = j2;
                        if (i != i3 || zmbVar2.b != i4) {
                            break;
                        }
                        j2 = j;
                    }
                    arrayList2.add(new ia(iaVar.a, iaVar.b, arrayList3, iaVar.d, iaVar.e, iaVar.f));
                    if (i != i3) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(zmbVar2);
                arrayList.add(new of8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new u83(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final of8 b(int i) {
        return (of8) this.l.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.l;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((of8) list.get(i)).b;
        } else {
            j = ((of8) list.get(i + 1)).b;
            j2 = ((of8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return smc.T(c(i));
    }
}
