// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mxa extends l8f {
    public final z58 a = new z58();
    public final kf1 b = new kf1();
    public i1c c;

    @Override // l8f
    public final xl7 b(zl7 zl7Var, ByteBuffer byteBuffer) {
        vl7 oxaVar;
        long j;
        i1c i1cVar = this.c;
        if (i1cVar == null || zl7Var.r != i1cVar.e()) {
            i1c i1cVar2 = new i1c(zl7Var.e);
            this.c = i1cVar2;
            i1cVar2.a(zl7Var.e - zl7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        z58 z58Var = this.a;
        z58Var.L(limit, array);
        kf1 kf1Var = this.b;
        kf1Var.j(limit, array);
        kf1Var.n(39);
        long f = (kf1Var.f(1) << 32) | kf1Var.f(32);
        kf1Var.n(20);
        int f2 = kf1Var.f(12);
        int f3 = kf1Var.f(8);
        z58Var.O(14);
        if (f3 == 0) {
            oxaVar = new oxa();
        } else if (f3 == 255) {
            long C = z58Var.C();
            int i = f2 - 4;
            z58Var.k(0, i, new byte[i]);
            oxaVar = new yv8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = z58Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                z58Var.C();
                boolean z = (z58Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = z58Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        z58Var.C();
                    } else {
                        int A3 = z58Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            z58Var.A();
                            z58Var.C();
                            arrayList3.add(new edf((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        z58Var.A();
                        z58Var.C();
                    }
                    z58Var.H();
                    z58Var.A();
                    z58Var.A();
                }
                arrayList.add(new wl8(arrayList2));
            }
            oxaVar = new pxa(arrayList);
        } else if (f3 == 5) {
            i1c i1cVar3 = this.c;
            z58Var.C();
            boolean z4 = (z58Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = z58Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : yv8.d(f, z58Var);
                if (!z5) {
                    int A5 = z58Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        z58Var.A();
                        i1cVar3.b(!z7 ? yv8.d(f, z58Var) : -9223372036854775807L);
                        arrayList4.add(new yje());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    z58Var.A();
                    z58Var.C();
                }
                z58Var.H();
                z58Var.A();
                z58Var.A();
                j = d;
            }
            oxaVar = new nxa(j, i1cVar3.b(j), list);
        } else if (f3 != 6) {
            oxaVar = null;
        } else {
            i1c i1cVar4 = this.c;
            long d2 = yv8.d(f, z58Var);
            oxaVar = new yv8(d2, i1cVar4.b(d2), (byte) 1);
        }
        return oxaVar == null ? new xl7(new vl7[0]) : new xl7(oxaVar);
    }
}
