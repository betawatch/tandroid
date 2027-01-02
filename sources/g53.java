// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g53 implements zg4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final r24 i;
    public final iu6 j;
    public final mx8 k;
    public final List l;
    public final xp5 m;

    public g53(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, mx8 mx8Var, r24 r24Var, iu6 iu6Var, ArrayList arrayList, List list) {
        xp5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = mx8Var;
        this.i = r24Var;
        this.j = iu6Var;
        this.l = arrayList;
        if (list == null) {
            sn4 sn4Var = xp5.b;
            q = da9.e;
        } else {
            q = xp5.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((ud6) p1i.c(list)).a;
    }

    @Override // zg4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new aab(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            aab aabVar = (aab) linkedList.peek();
            aabVar.getClass();
            if (aabVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                m98 b = b(i2);
                List list2 = b.c;
                aab aabVar2 = (aab) linkedList.poll();
                aabVar2.getClass();
                int i3 = aabVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = aabVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((pc9) list3.get(aabVar2.c));
                        aabVar2 = (aab) linkedList.poll();
                        aabVar2.getClass();
                        i = aabVar2.a;
                        j = j2;
                        if (i != i3 || aabVar2.b != i4) {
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
                linkedList.addFirst(aabVar2);
                arrayList.add(new m98(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new g53(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final m98 b(int i) {
        return (m98) this.l.get(i);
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
            j2 = ((m98) list.get(i)).b;
        } else {
            j = ((m98) list.get(i + 1)).b;
            j2 = ((m98) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return ojf.X(c(i));
    }
}
