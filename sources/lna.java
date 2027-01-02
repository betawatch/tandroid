// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lna extends abi {
    public final r18 a = new r18();
    public final ue1 b = new ue1();
    public c0f c;

    @Override // abi
    public final tg7 b(vg7 vg7Var, ByteBuffer byteBuffer) {
        rg7 nnaVar;
        long j;
        c0f c0fVar = this.c;
        if (c0fVar == null || vg7Var.r != c0fVar.e()) {
            c0f c0fVar2 = new c0f(vg7Var.e);
            this.c = c0fVar2;
            c0fVar2.a(vg7Var.e - vg7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r18 r18Var = this.a;
        r18Var.L(limit, array);
        ue1 ue1Var = this.b;
        ue1Var.j(limit, array);
        ue1Var.n(39);
        long f = (ue1Var.f(1) << 32) | ue1Var.f(32);
        ue1Var.n(20);
        int f2 = ue1Var.f(12);
        int f3 = ue1Var.f(8);
        r18Var.O(14);
        if (f3 == 0) {
            nnaVar = new nna();
        } else if (f3 != 255) {
            byte b = 27;
            if (f3 == 4) {
                int A = r18Var.A();
                ArrayList arrayList = new ArrayList(A);
                for (int i = 0; i < A; i++) {
                    r18Var.C();
                    boolean z = (r18Var.A() & 128) != 0;
                    ArrayList arrayList2 = new ArrayList();
                    if (!z) {
                        int A2 = r18Var.A();
                        boolean z2 = (A2 & 64) != 0;
                        boolean z3 = (A2 & 32) != 0;
                        if (z2) {
                            r18Var.C();
                        } else {
                            int A3 = r18Var.A();
                            ArrayList arrayList3 = new ArrayList(A3);
                            for (int i2 = 0; i2 < A3; i2++) {
                                r18Var.A();
                                r18Var.C();
                                arrayList3.add(new asi(b));
                            }
                            arrayList2 = arrayList3;
                        }
                        if (z3) {
                            r18Var.A();
                            r18Var.C();
                        }
                        r18Var.H();
                        r18Var.A();
                        r18Var.A();
                    }
                    arrayList.add(new i88(arrayList2));
                }
                nnaVar = new ona(arrayList);
            } else if (f3 == 5) {
                c0f c0fVar3 = this.c;
                r18Var.C();
                boolean z4 = (r18Var.A() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z4) {
                    j = -9223372036854775807L;
                } else {
                    int A4 = r18Var.A();
                    boolean z5 = (A4 & 64) != 0;
                    boolean z6 = (A4 & 32) != 0;
                    boolean z7 = (A4 & 16) != 0;
                    long d = (!z5 || z7) ? -9223372036854775807L : vp8.d(f, r18Var);
                    if (!z5) {
                        int A5 = r18Var.A();
                        ArrayList arrayList4 = new ArrayList(A5);
                        for (int i3 = 0; i3 < A5; i3++) {
                            r18Var.A();
                            c0fVar3.b(!z7 ? vp8.d(f, r18Var) : -9223372036854775807L);
                            arrayList4.add(new cri(b));
                        }
                        list = arrayList4;
                    }
                    if (z6) {
                        r18Var.A();
                        r18Var.C();
                    }
                    r18Var.H();
                    r18Var.A();
                    r18Var.A();
                    j = d;
                }
                nnaVar = new mna(j, c0fVar3.b(j), list);
            } else if (f3 != 6) {
                nnaVar = null;
            } else {
                c0f c0fVar4 = this.c;
                long d2 = vp8.d(f, r18Var);
                nnaVar = new vp8(d2, c0fVar4.b(d2), (byte) 1);
            }
        } else {
            long C = r18Var.C();
            int i4 = f2 - 4;
            r18Var.k(0, i4, new byte[i4]);
            nnaVar = new vp8(C, f, (byte) 0);
        }
        return nnaVar == null ? new tg7(new rg7[0]) : new tg7(nnaVar);
    }
}
