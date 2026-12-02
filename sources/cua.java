// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cua extends v4f {
    public final n28 a = new n28();
    public final ne1 b = new ne1();
    public zxb c;

    @Override // v4f
    public final gj7 b(ij7 ij7Var, ByteBuffer byteBuffer) {
        ej7 euaVar;
        long j;
        zxb zxbVar = this.c;
        if (zxbVar == null || ij7Var.r != zxbVar.e()) {
            zxb zxbVar2 = new zxb(ij7Var.e);
            this.c = zxbVar2;
            zxbVar2.a(ij7Var.e - ij7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        n28 n28Var = this.a;
        n28Var.L(limit, array);
        ne1 ne1Var = this.b;
        ne1Var.j(limit, array);
        ne1Var.n(39);
        long f = (ne1Var.f(1) << 32) | ne1Var.f(32);
        ne1Var.n(20);
        int f2 = ne1Var.f(12);
        int f3 = ne1Var.f(8);
        n28Var.O(14);
        if (f3 == 0) {
            euaVar = new eua();
        } else if (f3 == 255) {
            long C = n28Var.C();
            int i = f2 - 4;
            n28Var.k(0, i, new byte[i]);
            euaVar = new ps8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = n28Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                n28Var.C();
                boolean z = (n28Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = n28Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        n28Var.C();
                    } else {
                        int A3 = n28Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            n28Var.A();
                            n28Var.C();
                            arrayList3.add(new r9f((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        n28Var.A();
                        n28Var.C();
                    }
                    n28Var.H();
                    n28Var.A();
                    n28Var.A();
                }
                arrayList.add(new bc9(arrayList2));
            }
            euaVar = new fua(arrayList);
        } else if (f3 == 5) {
            zxb zxbVar3 = this.c;
            n28Var.C();
            boolean z4 = (n28Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = n28Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : ps8.d(f, n28Var);
                if (!z5) {
                    int A5 = n28Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        n28Var.A();
                        zxbVar3.b(!z7 ? ps8.d(f, n28Var) : -9223372036854775807L);
                        arrayList4.add(new nge());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    n28Var.A();
                    n28Var.C();
                }
                n28Var.H();
                n28Var.A();
                n28Var.A();
                j = d;
            }
            euaVar = new dua(j, zxbVar3.b(j), list);
        } else if (f3 != 6) {
            euaVar = null;
        } else {
            zxb zxbVar4 = this.c;
            long d2 = ps8.d(f, n28Var);
            euaVar = new ps8(d2, zxbVar4.b(d2), (byte) 1);
        }
        return euaVar == null ? new gj7(new ej7[0]) : new gj7(euaVar);
    }
}
