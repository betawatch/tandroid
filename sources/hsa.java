// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hsa extends k9i {
    public final h48 a = new h48();
    public final af1 b = new af1();
    public yze c;

    @Override // k9i
    public final ij7 b(kj7 kj7Var, ByteBuffer byteBuffer) {
        gj7 jsaVar;
        long j;
        yze yzeVar = this.c;
        if (yzeVar == null || kj7Var.r != yzeVar.e()) {
            yze yzeVar2 = new yze(kj7Var.e);
            this.c = yzeVar2;
            yzeVar2.a(kj7Var.e - kj7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        h48 h48Var = this.a;
        h48Var.L(limit, array);
        af1 af1Var = this.b;
        af1Var.j(limit, array);
        af1Var.n(39);
        long f = (af1Var.f(1) << 32) | af1Var.f(32);
        af1Var.n(20);
        int f2 = af1Var.f(12);
        int f3 = af1Var.f(8);
        h48Var.O(14);
        if (f3 == 0) {
            jsaVar = new jsa();
        } else if (f3 != 255) {
            byte b = 27;
            if (f3 == 4) {
                int A = h48Var.A();
                ArrayList arrayList = new ArrayList(A);
                for (int i = 0; i < A; i++) {
                    h48Var.C();
                    boolean z = (h48Var.A() & 128) != 0;
                    ArrayList arrayList2 = new ArrayList();
                    if (!z) {
                        int A2 = h48Var.A();
                        boolean z2 = (A2 & 64) != 0;
                        boolean z3 = (A2 & 32) != 0;
                        if (z2) {
                            h48Var.C();
                        } else {
                            int A3 = h48Var.A();
                            ArrayList arrayList3 = new ArrayList(A3);
                            for (int i2 = 0; i2 < A3; i2++) {
                                h48Var.A();
                                h48Var.C();
                                arrayList3.add(new hsi(b));
                            }
                            arrayList2 = arrayList3;
                        }
                        if (z3) {
                            h48Var.A();
                            h48Var.C();
                        }
                        h48Var.H();
                        h48Var.A();
                        h48Var.A();
                    }
                    arrayList.add(new m59(arrayList2));
                }
                jsaVar = new ksa(arrayList);
            } else if (f3 == 5) {
                yze yzeVar3 = this.c;
                h48Var.C();
                boolean z4 = (h48Var.A() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z4) {
                    j = -9223372036854775807L;
                } else {
                    int A4 = h48Var.A();
                    boolean z5 = (A4 & 64) != 0;
                    boolean z6 = (A4 & 32) != 0;
                    boolean z7 = (A4 & 16) != 0;
                    long d = (!z5 || z7) ? -9223372036854775807L : ys8.d(f, h48Var);
                    if (!z5) {
                        int A5 = h48Var.A();
                        ArrayList arrayList4 = new ArrayList(A5);
                        for (int i3 = 0; i3 < A5; i3++) {
                            h48Var.A();
                            yzeVar3.b(!z7 ? ys8.d(f, h48Var) : -9223372036854775807L);
                            arrayList4.add(new jri(b));
                        }
                        list = arrayList4;
                    }
                    if (z6) {
                        h48Var.A();
                        h48Var.C();
                    }
                    h48Var.H();
                    h48Var.A();
                    h48Var.A();
                    j = d;
                }
                jsaVar = new isa(j, yzeVar3.b(j), list);
            } else if (f3 != 6) {
                jsaVar = null;
            } else {
                yze yzeVar4 = this.c;
                long d2 = ys8.d(f, h48Var);
                jsaVar = new ys8(d2, yzeVar4.b(d2), (byte) 1);
            }
        } else {
            long C = h48Var.C();
            int i4 = f2 - 4;
            h48Var.k(0, i4, new byte[i4]);
            jsaVar = new ys8(C, f, (byte) 0);
        }
        return jsaVar == null ? new ij7(new gj7[0]) : new ij7(jsaVar);
    }
}
