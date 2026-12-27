// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g8b extends b7h {
    public final te8 a = new te8();
    public final xg1 b = new xg1();
    public ywd c;

    @Override // b7h
    public final mt7 b(ot7 ot7Var, ByteBuffer byteBuffer) {
        kt7 i8bVar;
        long j;
        ywd ywdVar = this.c;
        if (ywdVar == null || ot7Var.r != ywdVar.e()) {
            ywd ywdVar2 = new ywd(ot7Var.e);
            this.c = ywdVar2;
            ywdVar2.a(ot7Var.e - ot7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        te8 te8Var = this.a;
        te8Var.L(limit, array);
        xg1 xg1Var = this.b;
        xg1Var.j(limit, array);
        xg1Var.n(39);
        long f = (xg1Var.f(1) << 32) | xg1Var.f(32);
        xg1Var.n(20);
        int f2 = xg1Var.f(12);
        int f3 = xg1Var.f(8);
        te8Var.O(14);
        if (f3 == 0) {
            i8bVar = new i8b();
        } else if (f3 == 255) {
            long C = te8Var.C();
            int i = f2 - 4;
            te8Var.k(0, i, new byte[i]);
            i8bVar = new v49(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = te8Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                te8Var.C();
                boolean z = (te8Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = te8Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        te8Var.C();
                    } else {
                        int A3 = te8Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            te8Var.A();
                            te8Var.C();
                            arrayList3.add(new yhg());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        te8Var.A();
                        te8Var.C();
                    }
                    te8Var.H();
                    te8Var.A();
                    te8Var.A();
                }
                arrayList.add(new zl8(arrayList2));
            }
            i8bVar = new j8b(arrayList);
        } else if (f3 == 5) {
            ywd ywdVar3 = this.c;
            te8Var.C();
            boolean z4 = (te8Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = te8Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : v49.d(f, te8Var);
                if (!z5) {
                    int A5 = te8Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        te8Var.A();
                        ywdVar3.b(!z7 ? v49.d(f, te8Var) : -9223372036854775807L);
                        arrayList4.add(new ju7());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    te8Var.A();
                    te8Var.C();
                }
                te8Var.H();
                te8Var.A();
                te8Var.A();
                j = d;
            }
            i8bVar = new h8b(j, ywdVar3.b(j), list);
        } else if (f3 != 6) {
            i8bVar = null;
        } else {
            ywd ywdVar4 = this.c;
            long d2 = v49.d(f, te8Var);
            i8bVar = new v49(d2, ywdVar4.b(d2), (byte) 1);
        }
        return i8bVar == null ? new mt7(new kt7[0]) : new mt7(i8bVar);
    }
}
