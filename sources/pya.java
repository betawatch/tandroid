// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pya extends y9f {
    public final p68 a = new p68();
    public final nf1 b = new nf1();
    public u2c c;

    @Override // y9f
    public final hm7 b(jm7 jm7Var, ByteBuffer byteBuffer) {
        fm7 ryaVar;
        long j;
        u2c u2cVar = this.c;
        if (u2cVar == null || jm7Var.r != u2cVar.e()) {
            u2c u2cVar2 = new u2c(jm7Var.e);
            this.c = u2cVar2;
            u2cVar2.a(jm7Var.e - jm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        p68 p68Var = this.a;
        p68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        p68Var.O(14);
        if (f3 == 0) {
            ryaVar = new rya();
        } else if (f3 == 255) {
            long C = p68Var.C();
            int i = f2 - 4;
            p68Var.k(0, i, new byte[i]);
            ryaVar = new ow8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = p68Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                p68Var.C();
                boolean z = (p68Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = p68Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        p68Var.C();
                    } else {
                        int A3 = p68Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            p68Var.A();
                            p68Var.C();
                            arrayList3.add(new oef((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        p68Var.A();
                        p68Var.C();
                    }
                    p68Var.H();
                    p68Var.A();
                    p68Var.A();
                }
                arrayList.add(new uz8(arrayList2));
            }
            ryaVar = new sya(arrayList);
        } else if (f3 == 5) {
            u2c u2cVar3 = this.c;
            p68Var.C();
            boolean z4 = (p68Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = p68Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : ow8.d(f, p68Var);
                if (!z5) {
                    int A5 = p68Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        p68Var.A();
                        u2cVar3.b(!z7 ? ow8.d(f, p68Var) : -9223372036854775807L);
                        arrayList4.add(new kle());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    p68Var.A();
                    p68Var.C();
                }
                p68Var.H();
                p68Var.A();
                p68Var.A();
                j = d;
            }
            ryaVar = new qya(j, u2cVar3.b(j), list);
        } else if (f3 != 6) {
            ryaVar = null;
        } else {
            u2c u2cVar4 = this.c;
            long d2 = ow8.d(f, p68Var);
            ryaVar = new ow8(d2, u2cVar4.b(d2), (byte) 1);
        }
        return ryaVar == null ? new hm7(new fm7[0]) : new hm7(ryaVar);
    }
}
