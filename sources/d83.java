// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d83 implements oj4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final j5 i;
    public final mx6 j;
    public final t29 k;
    public final List l;
    public final ys5 m;

    public d83(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, t29 t29Var, j5 j5Var, mx6 mx6Var, ArrayList arrayList, List list) {
        ys5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = t29Var;
        this.i = j5Var;
        this.j = mx6Var;
        this.l = arrayList;
        if (list == null) {
            ws5 ws5Var = ys5.b;
            q = ig9.e;
        } else {
            q = ys5.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((ng6) sye.b(list)).a;
    }

    @Override // oj4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new kkb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            kkb kkbVar = (kkb) linkedList.peek();
            kkbVar.getClass();
            if (kkbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                kd8 b = b(i2);
                List list2 = b.c;
                kkb kkbVar2 = (kkb) linkedList.poll();
                kkbVar2.getClass();
                int i3 = kkbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = kkbVar2.b;
                    ha haVar = (ha) list2.get(i4);
                    List list3 = haVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((wi9) list3.get(kkbVar2.c));
                        kkbVar2 = (kkb) linkedList.poll();
                        kkbVar2.getClass();
                        i = kkbVar2.a;
                        j = j2;
                        if (i != i3 || kkbVar2.b != i4) {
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
                linkedList.addFirst(kkbVar2);
                arrayList.add(new kd8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new d83(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final kd8 b(int i) {
        return (kd8) this.l.get(i);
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
            j2 = ((kd8) list.get(i)).b;
        } else {
            j = ((kd8) list.get(i + 1)).b;
            j2 = ((kd8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return dkc.T(c(i));
    }
}
