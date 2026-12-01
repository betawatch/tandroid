// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bua extends u4f {
    public final m28 a = new m28();
    public final ne1 b = new ne1();
    public xxb c;

    @Override // u4f
    public final gj7 b(ij7 ij7Var, ByteBuffer byteBuffer) {
        ej7 duaVar;
        long j;
        xxb xxbVar = this.c;
        if (xxbVar == null || ij7Var.r != xxbVar.e()) {
            xxb xxbVar2 = new xxb(ij7Var.e);
            this.c = xxbVar2;
            xxbVar2.a(ij7Var.e - ij7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        m28 m28Var = this.a;
        m28Var.L(limit, array);
        ne1 ne1Var = this.b;
        ne1Var.j(limit, array);
        ne1Var.n(39);
        long f = (ne1Var.f(1) << 32) | ne1Var.f(32);
        ne1Var.n(20);
        int f2 = ne1Var.f(12);
        int f3 = ne1Var.f(8);
        m28Var.O(14);
        if (f3 == 0) {
            duaVar = new dua();
        } else if (f3 == 255) {
            long C = m28Var.C();
            int i = f2 - 4;
            m28Var.k(0, i, new byte[i]);
            duaVar = new os8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = m28Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                m28Var.C();
                boolean z = (m28Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = m28Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        m28Var.C();
                    } else {
                        int A3 = m28Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            m28Var.A();
                            m28Var.C();
                            arrayList3.add(new q9f((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        m28Var.A();
                        m28Var.C();
                    }
                    m28Var.H();
                    m28Var.A();
                    m28Var.A();
                }
                arrayList.add(new ac9(arrayList2));
            }
            duaVar = new eua(arrayList);
        } else if (f3 == 5) {
            xxb xxbVar3 = this.c;
            m28Var.C();
            boolean z4 = (m28Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = m28Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : os8.d(f, m28Var);
                if (!z5) {
                    int A5 = m28Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        m28Var.A();
                        xxbVar3.b(!z7 ? os8.d(f, m28Var) : -9223372036854775807L);
                        arrayList4.add(new mge());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    m28Var.A();
                    m28Var.C();
                }
                m28Var.H();
                m28Var.A();
                m28Var.A();
                j = d;
            }
            duaVar = new cua(j, xxbVar3.b(j), list);
        } else if (f3 != 6) {
            duaVar = null;
        } else {
            xxb xxbVar4 = this.c;
            long d2 = os8.d(f, m28Var);
            duaVar = new os8(d2, xxbVar4.b(d2), (byte) 1);
        }
        return duaVar == null ? new gj7(new ej7[0]) : new gj7(duaVar);
    }
}
