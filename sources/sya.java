// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sya extends iaf {
    public final s68 a = new s68();
    public final nf1 b = new nf1();
    public c3c c;

    @Override // iaf
    public final km7 b(mm7 mm7Var, ByteBuffer byteBuffer) {
        im7 uyaVar;
        long j;
        c3c c3cVar = this.c;
        if (c3cVar == null || mm7Var.r != c3cVar.e()) {
            c3c c3cVar2 = new c3c(mm7Var.e);
            this.c = c3cVar2;
            c3cVar2.a(mm7Var.e - mm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        s68 s68Var = this.a;
        s68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        s68Var.O(14);
        if (f3 == 0) {
            uyaVar = new uya();
        } else if (f3 == 255) {
            long C = s68Var.C();
            int i = f2 - 4;
            s68Var.k(0, i, new byte[i]);
            uyaVar = new rw8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = s68Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                s68Var.C();
                boolean z = (s68Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = s68Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        s68Var.C();
                    } else {
                        int A3 = s68Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            s68Var.A();
                            s68Var.C();
                            arrayList3.add(new yef((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        s68Var.A();
                        s68Var.C();
                    }
                    s68Var.H();
                    s68Var.A();
                    s68Var.A();
                }
                arrayList.add(new zz8(arrayList2));
            }
            uyaVar = new vya(arrayList);
        } else if (f3 == 5) {
            c3c c3cVar3 = this.c;
            s68Var.C();
            boolean z4 = (s68Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = s68Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : rw8.d(f, s68Var);
                if (!z5) {
                    int A5 = s68Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        s68Var.A();
                        c3cVar3.b(!z7 ? rw8.d(f, s68Var) : -9223372036854775807L);
                        arrayList4.add(new ule());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    s68Var.A();
                    s68Var.C();
                }
                s68Var.H();
                s68Var.A();
                s68Var.A();
                j = d;
            }
            uyaVar = new tya(j, c3cVar3.b(j), list);
        } else if (f3 != 6) {
            uyaVar = null;
        } else {
            c3c c3cVar4 = this.c;
            long d2 = rw8.d(f, s68Var);
            uyaVar = new rw8(d2, c3cVar4.b(d2), (byte) 1);
        }
        return uyaVar == null ? new km7(new im7[0]) : new km7(uyaVar);
    }
}
