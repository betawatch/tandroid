// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n8b extends pnf {
    public final ye8 a = new ye8();
    public final dh1 b = new dh1();
    public udc c;

    @Override // pnf
    public final qt7 b(st7 st7Var, ByteBuffer byteBuffer) {
        ot7 p8bVar;
        long j;
        udc udcVar = this.c;
        if (udcVar == null || st7Var.r != udcVar.e()) {
            udc udcVar2 = new udc(st7Var.e);
            this.c = udcVar2;
            udcVar2.a(st7Var.e - st7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ye8 ye8Var = this.a;
        ye8Var.L(limit, array);
        dh1 dh1Var = this.b;
        dh1Var.j(limit, array);
        dh1Var.n(39);
        long f = (dh1Var.f(1) << 32) | dh1Var.f(32);
        dh1Var.n(20);
        int f2 = dh1Var.f(12);
        int f3 = dh1Var.f(8);
        ye8Var.O(14);
        if (f3 == 0) {
            p8bVar = new p8b();
        } else if (f3 == 255) {
            long C = ye8Var.C();
            int i = f2 - 4;
            ye8Var.k(0, i, new byte[i]);
            p8bVar = new a59(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = ye8Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                ye8Var.C();
                boolean z = (ye8Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = ye8Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        ye8Var.C();
                    } else {
                        int A3 = ye8Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            ye8Var.A();
                            ye8Var.C();
                            arrayList3.add(new sye());
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        ye8Var.A();
                        ye8Var.C();
                    }
                    ye8Var.H();
                    ye8Var.A();
                    ye8Var.A();
                }
                arrayList.add(new r39(arrayList2));
            }
            p8bVar = new q8b(arrayList);
        } else if (f3 == 5) {
            udc udcVar3 = this.c;
            ye8Var.C();
            boolean z4 = (ye8Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = ye8Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : a59.d(f, ye8Var);
                if (!z5) {
                    int A5 = ye8Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        ye8Var.A();
                        udcVar3.b(!z7 ? a59.d(f, ye8Var) : -9223372036854775807L);
                        arrayList4.add(new nu7());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    ye8Var.A();
                    ye8Var.C();
                }
                ye8Var.H();
                ye8Var.A();
                ye8Var.A();
                j = d;
            }
            p8bVar = new o8b(j, udcVar3.b(j), list);
        } else if (f3 != 6) {
            p8bVar = null;
        } else {
            udc udcVar4 = this.c;
            long d2 = a59.d(f, ye8Var);
            p8bVar = new a59(d2, udcVar4.b(d2), (byte) 1);
        }
        return p8bVar == null ? new qt7(new ot7[0]) : new qt7(p8bVar);
    }
}
