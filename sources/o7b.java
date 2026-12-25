// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o7b extends hmf {
    public final yd8 a = new yd8();
    public final bh1 b = new bh1();
    public kcc c;

    @Override // hmf
    public final ct7 b(et7 et7Var, ByteBuffer byteBuffer) {
        at7 q7bVar;
        long j;
        kcc kccVar = this.c;
        if (kccVar == null || et7Var.r != kccVar.e()) {
            kcc kccVar2 = new kcc(et7Var.e);
            this.c = kccVar2;
            kccVar2.a(et7Var.e - et7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        yd8 yd8Var = this.a;
        yd8Var.L(limit, array);
        bh1 bh1Var = this.b;
        bh1Var.j(limit, array);
        bh1Var.n(39);
        long f = (bh1Var.f(1) << 32) | bh1Var.f(32);
        bh1Var.n(20);
        int f2 = bh1Var.f(12);
        int f3 = bh1Var.f(8);
        yd8Var.O(14);
        if (f3 == 0) {
            q7bVar = new q7b();
        } else if (f3 == 255) {
            long C = yd8Var.C();
            int i = f2 - 4;
            yd8Var.k(0, i, new byte[i]);
            q7bVar = new b49(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = yd8Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                yd8Var.C();
                boolean z = (yd8Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = yd8Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        yd8Var.C();
                    } else {
                        int A3 = yd8Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            yd8Var.A();
                            yd8Var.C();
                            arrayList3.add(new jxe());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        yd8Var.A();
                        yd8Var.C();
                    }
                    yd8Var.H();
                    yd8Var.A();
                    yd8Var.A();
                }
                arrayList.add(new r29(arrayList2));
            }
            q7bVar = new r7b(arrayList);
        } else if (f3 == 5) {
            kcc kccVar3 = this.c;
            yd8Var.C();
            boolean z4 = (yd8Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = yd8Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : b49.d(f, yd8Var);
                if (!z5) {
                    int A5 = yd8Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        yd8Var.A();
                        kccVar3.b(!z7 ? b49.d(f, yd8Var) : -9223372036854775807L);
                        arrayList4.add(new zt7());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    yd8Var.A();
                    yd8Var.C();
                }
                yd8Var.H();
                yd8Var.A();
                yd8Var.A();
                j = d;
            }
            q7bVar = new p7b(j, kccVar3.b(j), list);
        } else if (f3 != 6) {
            q7bVar = null;
        } else {
            kcc kccVar4 = this.c;
            long d2 = b49.d(f, yd8Var);
            q7bVar = new b49(d2, kccVar4.b(d2), (byte) 1);
        }
        return q7bVar == null ? new ct7(new at7[0]) : new ct7(q7bVar);
    }
}
