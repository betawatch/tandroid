// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iwa extends l7f {
    public final l48 a = new l48();
    public final af1 b = new af1();
    public h0c c;

    @Override // l7f
    public final lk7 b(nk7 nk7Var, ByteBuffer byteBuffer) {
        jk7 kwaVar;
        long j;
        h0c h0cVar = this.c;
        if (h0cVar == null || nk7Var.r != h0cVar.e()) {
            h0c h0cVar2 = new h0c(nk7Var.e);
            this.c = h0cVar2;
            h0cVar2.a(nk7Var.e - nk7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        l48 l48Var = this.a;
        l48Var.L(limit, array);
        af1 af1Var = this.b;
        af1Var.j(limit, array);
        af1Var.n(39);
        long f = (af1Var.f(1) << 32) | af1Var.f(32);
        af1Var.n(20);
        int f2 = af1Var.f(12);
        int f3 = af1Var.f(8);
        l48Var.O(14);
        if (f3 == 0) {
            kwaVar = new kwa();
        } else if (f3 == 255) {
            long C = l48Var.C();
            int i = f2 - 4;
            l48Var.k(0, i, new byte[i]);
            kwaVar = new nu8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = l48Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                l48Var.C();
                boolean z = (l48Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = l48Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        l48Var.C();
                    } else {
                        int A3 = l48Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            l48Var.A();
                            l48Var.C();
                            arrayList3.add(new fcf((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        l48Var.A();
                        l48Var.C();
                    }
                    l48Var.H();
                    l48Var.A();
                    l48Var.A();
                }
                arrayList.add(new e59(arrayList2));
            }
            kwaVar = new lwa(arrayList);
        } else if (f3 == 5) {
            h0c h0cVar3 = this.c;
            l48Var.C();
            boolean z4 = (l48Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = l48Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : nu8.d(f, l48Var);
                if (!z5) {
                    int A5 = l48Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        l48Var.A();
                        h0cVar3.b(!z7 ? nu8.d(f, l48Var) : -9223372036854775807L);
                        arrayList4.add(new aje());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    l48Var.A();
                    l48Var.C();
                }
                l48Var.H();
                l48Var.A();
                l48Var.A();
                j = d;
            }
            kwaVar = new jwa(j, h0cVar3.b(j), list);
        } else if (f3 != 6) {
            kwaVar = null;
        } else {
            h0c h0cVar4 = this.c;
            long d2 = nu8.d(f, l48Var);
            kwaVar = new nu8(d2, h0cVar4.b(d2), (byte) 1);
        }
        return kwaVar == null ? new lk7(new jk7[0]) : new lk7(kwaVar);
    }
}
