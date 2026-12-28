// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class exa extends pxh {
    public final z68 a = new z68();
    public final of1 b = new of1();
    public aoe c;

    @Override // pxh
    public final jm7 b(lm7 lm7Var, ByteBuffer byteBuffer) {
        hm7 gxaVar;
        long j;
        aoe aoeVar = this.c;
        if (aoeVar == null || lm7Var.r != aoeVar.e()) {
            aoe aoeVar2 = new aoe(lm7Var.e);
            this.c = aoeVar2;
            aoeVar2.a(lm7Var.e - lm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        z68 z68Var = this.a;
        z68Var.L(limit, array);
        of1 of1Var = this.b;
        of1Var.j(limit, array);
        of1Var.n(39);
        long f = (of1Var.f(1) << 32) | of1Var.f(32);
        of1Var.n(20);
        int f2 = of1Var.f(12);
        int f3 = of1Var.f(8);
        z68Var.O(14);
        if (f3 == 0) {
            gxaVar = new gxa();
        } else if (f3 == 255) {
            long C = z68Var.C();
            int i = f2 - 4;
            z68Var.k(0, i, new byte[i]);
            gxaVar = new hw8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = z68Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                z68Var.C();
                boolean z = (z68Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = z68Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        z68Var.C();
                    } else {
                        int A3 = z68Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            z68Var.A();
                            z68Var.C();
                            arrayList3.add(new q7i((byte) 27));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        z68Var.A();
                        z68Var.C();
                    }
                    z68Var.H();
                    z68Var.A();
                    z68Var.A();
                }
                arrayList.add(new f98(arrayList2));
            }
            gxaVar = new hxa(arrayList);
        } else if (f3 == 5) {
            aoe aoeVar3 = this.c;
            z68Var.C();
            boolean z4 = (z68Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = z68Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : hw8.d(f, z68Var);
                if (!z5) {
                    int A5 = z68Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        z68Var.A();
                        aoeVar3.b(!z7 ? hw8.d(f, z68Var) : -9223372036854775807L);
                        arrayList4.add(new k4i((byte) 27));
                    }
                    list = arrayList4;
                }
                if (z6) {
                    z68Var.A();
                    z68Var.C();
                }
                z68Var.H();
                z68Var.A();
                z68Var.A();
                j = d;
            }
            gxaVar = new fxa(j, aoeVar3.b(j), list);
        } else if (f3 != 6) {
            gxaVar = null;
        } else {
            aoe aoeVar4 = this.c;
            long d2 = hw8.d(f, z68Var);
            gxaVar = new hw8(d2, aoeVar4.b(d2), (byte) 1);
        }
        return gxaVar == null ? new jm7(new hm7[0]) : new jm7(gxaVar);
    }
}
