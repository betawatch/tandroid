// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r6b extends clf {
    public final jd8 a = new jd8();
    public final eg1 b = new eg1();
    public pbc c;

    @Override // clf
    public final es7 b(gs7 gs7Var, ByteBuffer byteBuffer) {
        cs7 t6bVar;
        long j;
        pbc pbcVar = this.c;
        if (pbcVar == null || gs7Var.r != pbcVar.e()) {
            pbc pbcVar2 = new pbc(gs7Var.e);
            this.c = pbcVar2;
            pbcVar2.a(gs7Var.e - gs7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        jd8 jd8Var = this.a;
        jd8Var.L(limit, array);
        eg1 eg1Var = this.b;
        eg1Var.j(limit, array);
        eg1Var.n(39);
        long f = (eg1Var.f(1) << 32) | eg1Var.f(32);
        eg1Var.n(20);
        int f2 = eg1Var.f(12);
        int f3 = eg1Var.f(8);
        jd8Var.O(14);
        if (f3 == 0) {
            t6bVar = new t6b();
        } else if (f3 == 255) {
            long C = jd8Var.C();
            int i = f2 - 4;
            jd8Var.k(0, i, new byte[i]);
            t6bVar = new n39(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = jd8Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                jd8Var.C();
                boolean z = (jd8Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = jd8Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        jd8Var.C();
                    } else {
                        int A3 = jd8Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            jd8Var.A();
                            jd8Var.C();
                            arrayList3.add(new ewe());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        jd8Var.A();
                        jd8Var.C();
                    }
                    jd8Var.H();
                    jd8Var.A();
                    jd8Var.A();
                }
                arrayList.add(new jg1(arrayList2));
            }
            t6bVar = new u6b(arrayList);
        } else if (f3 == 5) {
            pbc pbcVar3 = this.c;
            jd8Var.C();
            boolean z4 = (jd8Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = jd8Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : n39.d(f, jd8Var);
                if (!z5) {
                    int A5 = jd8Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        jd8Var.A();
                        pbcVar3.b(!z7 ? n39.d(f, jd8Var) : -9223372036854775807L);
                        arrayList4.add(new bt7());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    jd8Var.A();
                    jd8Var.C();
                }
                jd8Var.H();
                jd8Var.A();
                jd8Var.A();
                j = d;
            }
            t6bVar = new s6b(j, pbcVar3.b(j), list);
        } else if (f3 != 6) {
            t6bVar = null;
        } else {
            pbc pbcVar4 = this.c;
            long d2 = n39.d(f, jd8Var);
            t6bVar = new n39(d2, pbcVar4.b(d2), (byte) 1);
        }
        return t6bVar == null ? new es7(new cs7[0]) : new es7(t6bVar);
    }
}
