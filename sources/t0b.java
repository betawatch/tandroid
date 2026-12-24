// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class t0b extends qdf {
    public final m88 a = new m88();
    public final jf1 b = new jf1();
    public w5c c;

    @Override // qdf
    public final pn7 b(rn7 rn7Var, ByteBuffer byteBuffer) {
        nn7 v0bVar;
        long j;
        w5c w5cVar = this.c;
        if (w5cVar == null || rn7Var.r != w5cVar.e()) {
            w5c w5cVar2 = new w5c(rn7Var.e);
            this.c = w5cVar2;
            w5cVar2.a(rn7Var.e - rn7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        m88 m88Var = this.a;
        m88Var.L(limit, array);
        jf1 jf1Var = this.b;
        jf1Var.j(limit, array);
        jf1Var.n(39);
        long f = (jf1Var.f(1) << 32) | jf1Var.f(32);
        jf1Var.n(20);
        int f2 = jf1Var.f(12);
        int f3 = jf1Var.f(8);
        m88Var.O(14);
        if (f3 == 0) {
            v0bVar = new v0b();
        } else if (f3 == 255) {
            long C = m88Var.C();
            int i = f2 - 4;
            m88Var.k(0, i, new byte[i]);
            v0bVar = new jy8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = m88Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                m88Var.C();
                boolean z = (m88Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = m88Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        m88Var.C();
                    } else {
                        int A3 = m88Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            m88Var.A();
                            m88Var.C();
                            arrayList3.add(new kif((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        m88Var.A();
                        m88Var.C();
                    }
                    m88Var.H();
                    m88Var.A();
                    m88Var.A();
                }
                arrayList.add(new of1(arrayList2));
            }
            v0bVar = new w0b(arrayList);
        } else if (f3 == 5) {
            w5c w5cVar3 = this.c;
            m88Var.C();
            boolean z4 = (m88Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = m88Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : jy8.d(f, m88Var);
                if (!z5) {
                    int A5 = m88Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        m88Var.A();
                        w5cVar3.b(!z7 ? jy8.d(f, m88Var) : -9223372036854775807L);
                        arrayList4.add(new gpe());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    m88Var.A();
                    m88Var.C();
                }
                m88Var.H();
                m88Var.A();
                m88Var.A();
                j = d;
            }
            v0bVar = new u0b(j, w5cVar3.b(j), list);
        } else if (f3 != 6) {
            v0bVar = null;
        } else {
            w5c w5cVar4 = this.c;
            long d2 = jy8.d(f, m88Var);
            v0bVar = new jy8(d2, w5cVar4.b(d2), (byte) 1);
        }
        return v0bVar == null ? new pn7(new nn7[0]) : new pn7(v0bVar);
    }
}
