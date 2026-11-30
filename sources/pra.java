// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pra extends w1f {
    public final b08 a = new b08();
    public final be1 b = new be1();
    public kvb c;

    @Override // w1f
    public final ch7 b(eh7 eh7Var, ByteBuffer byteBuffer) {
        ah7 rraVar;
        long j;
        kvb kvbVar = this.c;
        if (kvbVar == null || eh7Var.r != kvbVar.e()) {
            kvb kvbVar2 = new kvb(eh7Var.e);
            this.c = kvbVar2;
            kvbVar2.a(eh7Var.e - eh7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        b08 b08Var = this.a;
        b08Var.L(limit, array);
        be1 be1Var = this.b;
        be1Var.j(limit, array);
        be1Var.n(39);
        long f = (be1Var.f(1) << 32) | be1Var.f(32);
        be1Var.n(20);
        int f2 = be1Var.f(12);
        int f3 = be1Var.f(8);
        b08Var.O(14);
        if (f3 == 0) {
            rraVar = new rra();
        } else if (f3 == 255) {
            long C = b08Var.C();
            int i = f2 - 4;
            b08Var.k(0, i, new byte[i]);
            rraVar = new cq8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = b08Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                b08Var.C();
                boolean z = (b08Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = b08Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        b08Var.C();
                    } else {
                        int A3 = b08Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            b08Var.A();
                            b08Var.C();
                            arrayList3.add(new w6f((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        b08Var.A();
                        b08Var.C();
                    }
                    b08Var.H();
                    b08Var.A();
                    b08Var.A();
                }
                arrayList.add(new r29(arrayList2));
            }
            rraVar = new sra(arrayList);
        } else if (f3 == 5) {
            kvb kvbVar3 = this.c;
            b08Var.C();
            boolean z4 = (b08Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = b08Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : cq8.d(f, b08Var);
                if (!z5) {
                    int A5 = b08Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        b08Var.A();
                        kvbVar3.b(!z7 ? cq8.d(f, b08Var) : -9223372036854775807L);
                        arrayList4.add(new pde());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    b08Var.A();
                    b08Var.C();
                }
                b08Var.H();
                b08Var.A();
                b08Var.A();
                j = d;
            }
            rraVar = new qra(j, kvbVar3.b(j), list);
        } else if (f3 != 6) {
            rraVar = null;
        } else {
            kvb kvbVar4 = this.c;
            long d2 = cq8.d(f, b08Var);
            rraVar = new cq8(d2, kvbVar4.b(d2), (byte) 1);
        }
        return rraVar == null ? new ch7(new ah7[0]) : new ch7(rraVar);
    }
}
