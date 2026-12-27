// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h7b extends n5h {
    public final td8 a = new td8();
    public final wg1 b = new wg1();
    public lvd c;

    @Override // n5h
    public final ys7 b(at7 at7Var, ByteBuffer byteBuffer) {
        ws7 j7bVar;
        long j;
        lvd lvdVar = this.c;
        if (lvdVar == null || at7Var.r != lvdVar.e()) {
            lvd lvdVar2 = new lvd(at7Var.e);
            this.c = lvdVar2;
            lvdVar2.a(at7Var.e - at7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        td8 td8Var = this.a;
        td8Var.L(limit, array);
        wg1 wg1Var = this.b;
        wg1Var.j(limit, array);
        wg1Var.n(39);
        long f = (wg1Var.f(1) << 32) | wg1Var.f(32);
        wg1Var.n(20);
        int f2 = wg1Var.f(12);
        int f3 = wg1Var.f(8);
        td8Var.O(14);
        if (f3 == 0) {
            j7bVar = new j7b();
        } else if (f3 == 255) {
            long C = td8Var.C();
            int i = f2 - 4;
            td8Var.k(0, i, new byte[i]);
            j7bVar = new w39(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = td8Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                td8Var.C();
                boolean z = (td8Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = td8Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        td8Var.C();
                    } else {
                        int A3 = td8Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            td8Var.A();
                            td8Var.C();
                            arrayList3.add(new jgg());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        td8Var.A();
                        td8Var.C();
                    }
                    td8Var.H();
                    td8Var.A();
                    td8Var.A();
                }
                arrayList.add(new zk8(arrayList2));
            }
            j7bVar = new k7b(arrayList);
        } else if (f3 == 5) {
            lvd lvdVar3 = this.c;
            td8Var.C();
            boolean z4 = (td8Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = td8Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : w39.d(f, td8Var);
                if (!z5) {
                    int A5 = td8Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        td8Var.A();
                        lvdVar3.b(!z7 ? w39.d(f, td8Var) : -9223372036854775807L);
                        arrayList4.add(new vt7());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    td8Var.A();
                    td8Var.C();
                }
                td8Var.H();
                td8Var.A();
                td8Var.A();
                j = d;
            }
            j7bVar = new i7b(j, lvdVar3.b(j), list);
        } else if (f3 != 6) {
            j7bVar = null;
        } else {
            lvd lvdVar4 = this.c;
            long d2 = w39.d(f, td8Var);
            j7bVar = new w39(d2, lvdVar4.b(d2), (byte) 1);
        }
        return j7bVar == null ? new ys7(new ws7[0]) : new ys7(j7bVar);
    }
}
