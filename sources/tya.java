// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tya extends kaf {
    public final t68 a = new t68();
    public final nf1 b = new nf1();
    public e3c c;

    @Override // kaf
    public final lm7 b(nm7 nm7Var, ByteBuffer byteBuffer) {
        jm7 vyaVar;
        long j;
        e3c e3cVar = this.c;
        if (e3cVar == null || nm7Var.r != e3cVar.e()) {
            e3c e3cVar2 = new e3c(nm7Var.e);
            this.c = e3cVar2;
            e3cVar2.a(nm7Var.e - nm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        t68 t68Var = this.a;
        t68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        t68Var.O(14);
        if (f3 == 0) {
            vyaVar = new vya();
        } else if (f3 == 255) {
            long C = t68Var.C();
            int i = f2 - 4;
            t68Var.k(0, i, new byte[i]);
            vyaVar = new sw8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = t68Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                t68Var.C();
                boolean z = (t68Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = t68Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        t68Var.C();
                    } else {
                        int A3 = t68Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            t68Var.A();
                            t68Var.C();
                            arrayList3.add(new aff((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        t68Var.A();
                        t68Var.C();
                    }
                    t68Var.H();
                    t68Var.A();
                    t68Var.A();
                }
                arrayList.add(new a09(arrayList2));
            }
            vyaVar = new wya(arrayList);
        } else if (f3 == 5) {
            e3c e3cVar3 = this.c;
            t68Var.C();
            boolean z4 = (t68Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = t68Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : sw8.d(f, t68Var);
                if (!z5) {
                    int A5 = t68Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        t68Var.A();
                        e3cVar3.b(!z7 ? sw8.d(f, t68Var) : -9223372036854775807L);
                        arrayList4.add(new wle());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    t68Var.A();
                    t68Var.C();
                }
                t68Var.H();
                t68Var.A();
                t68Var.A();
                j = d;
            }
            vyaVar = new uya(j, e3cVar3.b(j), list);
        } else if (f3 != 6) {
            vyaVar = null;
        } else {
            e3c e3cVar4 = this.c;
            long d2 = sw8.d(f, t68Var);
            vyaVar = new sw8(d2, e3cVar4.b(d2), (byte) 1);
        }
        return vyaVar == null ? new lm7(new jm7[0]) : new lm7(vyaVar);
    }
}
