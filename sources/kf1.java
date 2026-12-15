// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kf1 extends rf1 {
    public final byte i;
    public final boolean j;
    public final boolean k;
    public List o;
    public List p;
    public byte q;
    public byte r;
    public boolean s;
    public boolean t;
    public byte u;
    public byte v;
    public boolean x;
    public long y;
    public static final int[] z = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, ov7.B3, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, ov7.I3, 93, ov7.M3, ov7.R3, ov7.Y3, 97, 98, 99, 100, 101, ov7.m1, ov7.n1, ov7.o1, ov7.p1, ov7.q1, ov7.r1, ov7.s1, ov7.t1, ov7.u1, ov7.v1, ov7.w1, ov7.x1, ov7.y1, ov7.z1, ov7.A1, ov7.B1, ov7.C1, ov7.D1, ov7.E1, ov7.F1, ov7.G1, 231, ov7.V3, ov7.m3, ov7.P3, 9632};
    public static final int[] D = {ov7.D2, ov7.F2, ov7.S2, ov7.U2, 8482, ov7.r2, ov7.s2, 9834, ov7.A3, 32, ov7.H3, ov7.C3, ov7.J3, TLRPC.LAYER, ov7.S3, ov7.Z3};
    public static final int[] E = {ov7.W2, ov7.e3, ov7.o3, ov7.u3, ov7.w3, ov7.a4, 8216, ov7.q2, 42, 39, 8212, ov7.y2, 8480, 8226, 8220, 8221, ov7.V2, ov7.X2, ov7.c3, ov7.d3, ov7.f3, 203, ov7.K3, ov7.j3, ov7.k3, ov7.N3, 212, ov7.t3, ov7.X3, ov7.v3, ov7.A2, ov7.Q2};
    public static final int[] F = {ov7.Y2, ov7.D3, ov7.i3, ov7.h3, ov7.L3, ov7.n3, ov7.Q3, ov7.p3, ov7.T3, 123, ov7.I1, 92, 94, 95, ov7.H1, ov7.J1, ov7.Z2, ov7.E3, ov7.q3, ov7.U3, ov7.z3, ov7.u2, ov7.t2, 9474, ov7.a3, ov7.F3, ov7.s3, ov7.W3, 9484, 9488, 9492, 9496};
    public static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final p68 h = new p68();
    public final ArrayList m = new ArrayList();
    public jf1 n = new jf1(0, 4);
    public int w = 0;
    public final long l = 16000000;

    public kf1(String str, int i) {
        this.i = "application/x-mp4-cea-608".equals(str) ? (byte) 2 : (byte) 3;
        if (i == 1) {
            this.k = false;
            this.j = false;
        } else if (i == 2) {
            this.k = true;
            this.j = false;
        } else if (i == 3) {
            this.k = false;
            this.j = true;
        } else if (i != 4) {
            zpd.f("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.k = false;
            this.j = false;
        } else {
            this.k = true;
            this.j = true;
        }
        l(0);
        k();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // rf1
    public final pv2 f() {
        List list = this.o;
        this.p = list;
        list.getClass();
        return new pv2(list);
    }

    @Override // rf1, ic3
    public final void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        l(0);
        this.r = (byte) 4;
        this.n.h = (byte) 4;
        k();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[SYNTHETIC] */
    @Override // rf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(pf1 pf1Var) {
        boolean z2;
        ByteBuffer byteBuffer = pf1Var.c;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        p68 p68Var = this.h;
        p68Var.L(limit, array);
        boolean z3 = false;
        while (true) {
            int a = p68Var.a();
            byte b = this.i;
            if (a < b) {
                if (z3) {
                    byte b2 = this.q;
                    if (b2 == 1 || b2 == 3) {
                        this.o = j();
                        this.y = this.e;
                        return;
                    }
                    return;
                }
                return;
            }
            int A2 = b == 2 ? -4 : p68Var.A();
            int A3 = p68Var.A();
            int A4 = p68Var.A();
            if ((A2 & 2) == 0 && (A2 & 1) == this.j) {
                byte b3 = (byte) (A3 & ov7.K1);
                byte b4 = (byte) (A4 & ov7.K1);
                if (b3 != 0 || b4 != 0) {
                    boolean z4 = this.s;
                    if ((A2 & 4) == 4) {
                        boolean[] zArr = G;
                        if (zArr[A3] && zArr[A4]) {
                            z2 = true;
                            this.s = z2;
                            if (z2 || (b3 & 240) != 16) {
                                this.t = false;
                            } else if (this.t && this.u == b3 && this.v == b4) {
                                this.t = false;
                            } else {
                                this.t = true;
                                this.u = b3;
                                this.v = b4;
                            }
                            if (!z2) {
                                if (1 <= b3 && b3 <= 15) {
                                    this.x = false;
                                } else if ((b3 & 246) == 20) {
                                    if (b4 != 32 && b4 != 47) {
                                        switch (b4) {
                                            default:
                                                switch (b4) {
                                                    case 42:
                                                    case 43:
                                                        this.x = false;
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                                this.x = true;
                                                break;
                                        }
                                    }
                                    this.x = true;
                                }
                                if (this.x) {
                                    int i = b3 & 224;
                                    if (i == 0) {
                                        this.w = (b3 >> 3) & 1;
                                    }
                                    if (this.w == this.k) {
                                        if (i == 0) {
                                            int i2 = b3 & 247;
                                            if (i2 == 17 && (b4 & 240) == 48) {
                                                this.n.a((char) D[b4 & 15]);
                                            } else {
                                                int i3 = b3 & 246;
                                                if (i3 == 18 && (b4 & 224) == 32) {
                                                    this.n.b();
                                                    int i4 = b4 & 31;
                                                    this.n.a((char) ((b3 & 1) == 0 ? E[i4] : F[i4]));
                                                } else if (i2 == 17 && (b4 & 240) == 32) {
                                                    this.n.a(' ');
                                                    boolean z5 = (b4 & 1) == 1;
                                                    jf1 jf1Var = this.n;
                                                    jf1Var.a.add(new if1((b4 >> 1) & 7, jf1Var.c.length(), z5));
                                                } else if ((b3 & 240) == 16 && (b4 & 192) == 64) {
                                                    int i5 = z[b3 & 7];
                                                    if ((b4 & 32) != 0) {
                                                        i5++;
                                                    }
                                                    jf1 jf1Var2 = this.n;
                                                    if (i5 != jf1Var2.d) {
                                                        if (this.q != 1 && !jf1Var2.e()) {
                                                            jf1 jf1Var3 = new jf1(this.q, this.r);
                                                            this.n = jf1Var3;
                                                            this.m.add(jf1Var3);
                                                        }
                                                        jf1Var2 = this.n;
                                                        jf1Var2.d = i5;
                                                    }
                                                    boolean z6 = (b4 & 16) == 16;
                                                    boolean z7 = (b4 & 1) == 1;
                                                    int i6 = (b4 >> 1) & 7;
                                                    jf1Var2.a.add(new if1(z6 ? 8 : i6, jf1Var2.c.length(), z7));
                                                    if (z6) {
                                                        this.n.e = A[i6];
                                                    }
                                                } else if (i2 == 23 && b4 >= 33 && b4 <= 35) {
                                                    this.n.f = b4 - 32;
                                                } else if (i3 == 20 && (b4 & 240) == 32) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                byte b5 = this.q;
                                                                if (b5 != 0) {
                                                                    if (b4 == 33) {
                                                                        this.n.b();
                                                                        break;
                                                                    } else {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b5 == 1 || b5 == 3) {
                                                                                    k();
                                                                                    break;
                                                                                }
                                                                            case 45:
                                                                                if (b5 == 1 && !this.n.e()) {
                                                                                    jf1 jf1Var4 = this.n;
                                                                                    ArrayList arrayList = jf1Var4.b;
                                                                                    arrayList.add(jf1Var4.d());
                                                                                    jf1Var4.c.setLength(0);
                                                                                    jf1Var4.a.clear();
                                                                                    int min = Math.min((int) jf1Var4.h, jf1Var4.d);
                                                                                    while (arrayList.size() >= min) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            }
                                        } else {
                                            jf1 jf1Var5 = this.n;
                                            int[] iArr = C;
                                            jf1Var5.a((char) iArr[(b3 & Byte.MAX_VALUE) - 32]);
                                            if ((b4 & 224) != 0) {
                                                this.n.a((char) iArr[(b4 & Byte.MAX_VALUE) - 32]);
                                            }
                                        }
                                        z3 = true;
                                    }
                                }
                            } else if (z4) {
                                k();
                                z3 = true;
                            }
                        }
                    }
                    z2 = false;
                    this.s = z2;
                    if (z2) {
                    }
                    this.t = false;
                    if (!z2) {
                    }
                }
            }
        }
    }

    @Override // ic3
    public final String getName() {
        return "Cea608Decoder";
    }

    @Override // rf1, ic3
    /* renamed from: h */
    public final job c() {
        job jobVar;
        job c = super.c();
        if (c != null) {
            return c;
        }
        long j = this.l;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.y;
        if (j2 == -9223372036854775807L || this.e - j2 < j || (jobVar = (job) this.b.pollFirst()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        pv2 f = f();
        long j3 = this.e;
        jobVar.timeUs = j3;
        jobVar.a = f;
        jobVar.b = j3;
        return jobVar;
    }

    @Override // rf1
    public final boolean i() {
        return this.o != this.p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            h73 c = ((jf1) arrayList.get(i2)).c(TLObject.FLAG_31);
            arrayList2.add(c);
            if (c != null) {
                i = Math.min(i, c.i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            h73 h73Var = (h73) arrayList2.get(i3);
            if (h73Var != null) {
                if (h73Var.i != i) {
                    h73Var = ((jf1) arrayList.get(i3)).c(i);
                    h73Var.getClass();
                }
                arrayList3.add(h73Var);
            }
        }
        return arrayList3;
    }

    public final void k() {
        jf1 jf1Var = this.n;
        jf1Var.g = this.q;
        jf1Var.a.clear();
        jf1Var.b.clear();
        jf1Var.c.setLength(0);
        jf1Var.d = 15;
        jf1Var.e = 0;
        jf1Var.f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i) {
        byte b = this.q;
        if (b == i) {
            return;
        }
        this.q = i;
        if (i != 3) {
            k();
            if (b == 3 || i == 1 || i == 0) {
                this.o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((jf1) arrayList.get(i2)).g = i;
            i2++;
        }
    }

    @Override // rf1, ic3
    public final void release() {
    }
}
