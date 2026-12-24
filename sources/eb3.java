// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eb3 implements cp4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final z53 i;
    public final l67 j;
    public final ld9 k;
    public final List l;
    public final b16 m;

    public eb3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ld9 ld9Var, z53 z53Var, l67 l67Var, ArrayList arrayList, List list) {
        b16 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = ld9Var;
        this.i = z53Var;
        this.j = l67Var;
        this.l = arrayList;
        if (list == null) {
            bw4 bw4Var = b16.b;
            q = zq9.e;
        } else {
            q = b16.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((fp6) xef.c(list)).a;
    }

    @Override // cp4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new swb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            swb swbVar = (swb) linkedList.peek();
            swbVar.getClass();
            if (swbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                qn8 b = b(i2);
                List list2 = b.c;
                swb swbVar2 = (swb) linkedList.poll();
                swbVar2.getClass();
                int i3 = swbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = swbVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((nt9) list3.get(swbVar2.c));
                        swbVar2 = (swb) linkedList.poll();
                        swbVar2.getClass();
                        i = swbVar2.a;
                        j = j2;
                        if (i != i3 || swbVar2.b != i4) {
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
                linkedList.addFirst(swbVar2);
                arrayList.add(new qn8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new eb3(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final qn8 b(int i) {
        return (qn8) this.l.get(i);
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
            j2 = ((qn8) list.get(i)).b;
        } else {
            j = ((qn8) list.get(i + 1)).b;
            j2 = ((qn8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return ayc.X(c(i));
    }
}
