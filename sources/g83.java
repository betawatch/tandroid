// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g83 implements sj4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final j5 i;
    public final fy6 j;
    public final t39 k;
    public final List l;
    public final bu5 m;

    public g83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, t39 t39Var, j5 j5Var, fy6 fy6Var, ArrayList arrayList, List list) {
        bu5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = t39Var;
        this.i = j5Var;
        this.j = fy6Var;
        this.l = arrayList;
        if (list == null) {
            zt5 zt5Var = bu5.b;
            q = dh9.e;
        } else {
            q = bu5.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((rh6) eze.b(list)).a;
    }

    @Override // sj4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new blb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            blb blbVar = (blb) linkedList.peek();
            blbVar.getClass();
            if (blbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                ge8 b = b(i2);
                List list2 = b.c;
                blb blbVar2 = (blb) linkedList.poll();
                blbVar2.getClass();
                int i3 = blbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = blbVar2.b;
                    ha haVar = (ha) list2.get(i4);
                    List list3 = haVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((rj9) list3.get(blbVar2.c));
                        blbVar2 = (blb) linkedList.poll();
                        blbVar2.getClass();
                        i = blbVar2.a;
                        j = j2;
                        if (i != i3 || blbVar2.b != i4) {
                            break;
                        }
                        j2 = j;
                    }
                    arrayList2.add(new ha(haVar.a, haVar.b, arrayList3, haVar.d, haVar.e, haVar.f));
                    if (i != i3) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(blbVar2);
                arrayList.add(new ge8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new g83(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final ge8 b(int i) {
        return (ge8) this.l.get(i);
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
            j2 = ((ge8) list.get(i)).b;
        } else {
            j = ((ge8) list.get(i + 1)).b;
            j2 = ((ge8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return nkc.T(c(i));
    }
}
