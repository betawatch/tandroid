// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qwa extends q7f {
    public final r48 a = new r48();
    public final ef1 b = new ef1();
    public o0c c;

    @Override // q7f
    public final rk7 b(tk7 tk7Var, ByteBuffer byteBuffer) {
        pk7 swaVar;
        long j;
        o0c o0cVar = this.c;
        if (o0cVar == null || tk7Var.r != o0cVar.e()) {
            o0c o0cVar2 = new o0c(tk7Var.e);
            this.c = o0cVar2;
            o0cVar2.a(tk7Var.e - tk7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r48 r48Var = this.a;
        r48Var.L(limit, array);
        ef1 ef1Var = this.b;
        ef1Var.j(limit, array);
        ef1Var.n(39);
        long f = (ef1Var.f(1) << 32) | ef1Var.f(32);
        ef1Var.n(20);
        int f2 = ef1Var.f(12);
        int f3 = ef1Var.f(8);
        r48Var.O(14);
        if (f3 == 0) {
            swaVar = new swa();
        } else if (f3 == 255) {
            long C = r48Var.C();
            int i = f2 - 4;
            r48Var.k(0, i, new byte[i]);
            swaVar = new tu8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = r48Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                r48Var.C();
                boolean z = (r48Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = r48Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        r48Var.C();
                    } else {
                        int A3 = r48Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            r48Var.A();
                            r48Var.C();
                            arrayList3.add(new lcf((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        r48Var.A();
                        r48Var.C();
                    }
                    r48Var.H();
                    r48Var.A();
                    r48Var.A();
                }
                arrayList.add(new kf1(arrayList2));
            }
            swaVar = new twa(arrayList);
        } else if (f3 == 5) {
            o0c o0cVar3 = this.c;
            r48Var.C();
            boolean z4 = (r48Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = r48Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : tu8.d(f, r48Var);
                if (!z5) {
                    int A5 = r48Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        r48Var.A();
                        o0cVar3.b(!z7 ? tu8.d(f, r48Var) : -9223372036854775807L);
                        arrayList4.add(new fje());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    r48Var.A();
                    r48Var.C();
                }
                r48Var.H();
                r48Var.A();
                r48Var.A();
                j = d;
            }
            swaVar = new rwa(j, o0cVar3.b(j), list);
        } else if (f3 != 6) {
            swaVar = null;
        } else {
            o0c o0cVar4 = this.c;
            long d2 = tu8.d(f, r48Var);
            swaVar = new tu8(d2, o0cVar4.b(d2), (byte) 1);
        }
        return swaVar == null ? new rk7(new pk7[0]) : new rk7(swaVar);
    }
}
