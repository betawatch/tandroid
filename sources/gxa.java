// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gxa extends c8f {
    public final o58 a = new o58();
    public final jf1 b = new jf1();
    public d1c c;

    @Override // c8f
    public final kl7 b(ml7 ml7Var, ByteBuffer byteBuffer) {
        il7 ixaVar;
        long j;
        d1c d1cVar = this.c;
        if (d1cVar == null || ml7Var.r != d1cVar.e()) {
            d1c d1cVar2 = new d1c(ml7Var.e);
            this.c = d1cVar2;
            d1cVar2.a(ml7Var.e - ml7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        o58 o58Var = this.a;
        o58Var.L(limit, array);
        jf1 jf1Var = this.b;
        jf1Var.j(limit, array);
        jf1Var.n(39);
        long f = (jf1Var.f(1) << 32) | jf1Var.f(32);
        jf1Var.n(20);
        int f2 = jf1Var.f(12);
        int f3 = jf1Var.f(8);
        o58Var.O(14);
        if (f3 == 0) {
            ixaVar = new ixa();
        } else if (f3 == 255) {
            long C = o58Var.C();
            int i = f2 - 4;
            o58Var.k(0, i, new byte[i]);
            ixaVar = new pv8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = o58Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                o58Var.C();
                boolean z = (o58Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = o58Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        o58Var.C();
                    } else {
                        int A3 = o58Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            o58Var.A();
                            o58Var.C();
                            arrayList3.add(new wcf((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        o58Var.A();
                        o58Var.C();
                    }
                    o58Var.H();
                    o58Var.A();
                    o58Var.A();
                }
                arrayList.add(new tf8(arrayList2));
            }
            ixaVar = new jxa(arrayList);
        } else if (f3 == 5) {
            d1c d1cVar3 = this.c;
            o58Var.C();
            boolean z4 = (o58Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = o58Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : pv8.d(f, o58Var);
                if (!z5) {
                    int A5 = o58Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        o58Var.A();
                        d1cVar3.b(!z7 ? pv8.d(f, o58Var) : -9223372036854775807L);
                        arrayList4.add(new rje());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    o58Var.A();
                    o58Var.C();
                }
                o58Var.H();
                o58Var.A();
                o58Var.A();
                j = d;
            }
            ixaVar = new hxa(j, d1cVar3.b(j), list);
        } else if (f3 != 6) {
            ixaVar = null;
        } else {
            d1c d1cVar4 = this.c;
            long d2 = pv8.d(f, o58Var);
            ixaVar = new pv8(d2, d1cVar4.b(d2), (byte) 1);
        }
        return ixaVar == null ? new kl7(new il7[0]) : new kl7(ixaVar);
    }
}
