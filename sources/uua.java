// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uua extends s5f {
    public final c38 a = new c38();
    public final ze1 b = new ze1();
    public ryb c;

    @Override // s5f
    public final zj7 b(bk7 bk7Var, ByteBuffer byteBuffer) {
        xj7 wuaVar;
        long j;
        ryb rybVar = this.c;
        if (rybVar == null || bk7Var.r != rybVar.e()) {
            ryb rybVar2 = new ryb(bk7Var.e);
            this.c = rybVar2;
            rybVar2.a(bk7Var.e - bk7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        c38 c38Var = this.a;
        c38Var.L(limit, array);
        ze1 ze1Var = this.b;
        ze1Var.j(limit, array);
        ze1Var.n(39);
        long f = (ze1Var.f(1) << 32) | ze1Var.f(32);
        ze1Var.n(20);
        int f2 = ze1Var.f(12);
        int f3 = ze1Var.f(8);
        c38Var.O(14);
        if (f3 == 0) {
            wuaVar = new wua();
        } else if (f3 == 255) {
            long C = c38Var.C();
            int i = f2 - 4;
            c38Var.k(0, i, new byte[i]);
            wuaVar = new dt8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = c38Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                c38Var.C();
                boolean z = (c38Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = c38Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        c38Var.C();
                    } else {
                        int A3 = c38Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            c38Var.A();
                            c38Var.C();
                            arrayList3.add(new qaf((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        c38Var.A();
                        c38Var.C();
                    }
                    c38Var.H();
                    c38Var.A();
                    c38Var.A();
                }
                arrayList.add(new ef1(arrayList2));
            }
            wuaVar = new xua(arrayList);
        } else if (f3 == 5) {
            ryb rybVar3 = this.c;
            c38Var.C();
            boolean z4 = (c38Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = c38Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : dt8.d(f, c38Var);
                if (!z5) {
                    int A5 = c38Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        c38Var.A();
                        rybVar3.b(!z7 ? dt8.d(f, c38Var) : -9223372036854775807L);
                        arrayList4.add(new khe());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    c38Var.A();
                    c38Var.C();
                }
                c38Var.H();
                c38Var.A();
                c38Var.A();
                j = d;
            }
            wuaVar = new vua(j, rybVar3.b(j), list);
        } else if (f3 != 6) {
            wuaVar = null;
        } else {
            ryb rybVar4 = this.c;
            long d2 = dt8.d(f, c38Var);
            wuaVar = new dt8(d2, rybVar4.b(d2), (byte) 1);
        }
        return wuaVar == null ? new zj7(new xj7[0]) : new zj7(wuaVar);
    }
}
