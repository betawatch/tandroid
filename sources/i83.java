// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i83 implements sj4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final j5 i;
    public final ry6 j;
    public final e49 k;
    public final List l;
    public final cu5 m;

    public i83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, e49 e49Var, j5 j5Var, ry6 ry6Var, ArrayList arrayList, List list) {
        cu5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = e49Var;
        this.i = j5Var;
        this.j = ry6Var;
        this.l = arrayList;
        if (list == null) {
            au5 au5Var = cu5.b;
            q = mh9.e;
        } else {
            q = cu5.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((sh6) nze.b(list)).a;
    }

    @Override // sj4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new glb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            glb glbVar = (glb) linkedList.peek();
            glbVar.getClass();
            if (glbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                pe8 b = b(i2);
                List list2 = b.c;
                glb glbVar2 = (glb) linkedList.poll();
                glbVar2.getClass();
                int i3 = glbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = glbVar2.b;
                    ha haVar = (ha) list2.get(i4);
                    List list3 = haVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((ak9) list3.get(glbVar2.c));
                        glbVar2 = (glb) linkedList.poll();
                        glbVar2.getClass();
                        i = glbVar2.a;
                        j = j2;
                        if (i != i3 || glbVar2.b != i4) {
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
                linkedList.addFirst(glbVar2);
                arrayList.add(new pe8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new i83(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final pe8 b(int i) {
        return (pe8) this.l.get(i);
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
            j2 = ((pe8) list.get(i)).b;
        } else {
            j = ((pe8) list.get(i + 1)).b;
            j2 = ((pe8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return wkc.T(c(i));
    }
}
