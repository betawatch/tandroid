// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class of1 extends rf1 {
    public final v68 h = new v68();
    public final nf1 i = new nf1();
    public int j = -1;
    public final int k;
    public final mf1[] l;
    public mf1 m;
    public List n;
    public List o;
    public nf1 p;
    public int q;

    public of1(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = dn2.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new mf1[8];
        int i2 = 0;
        while (true) {
            mf1[] mf1VarArr = this.l;
            if (i2 >= 8) {
                this.m = mf1VarArr[0];
                return;
            } else {
                mf1VarArr[i2] = new mf1();
                i2++;
            }
        }
    }

    @Override // rf1
    public final pv2 f() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new pv2(list);
    }

    @Override // rf1, ic3
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        l();
        this.p = null;
    }

    @Override // rf1
    public final void g(pf1 pf1Var) {
        nf1 nf1Var;
        ByteBuffer byteBuffer = pf1Var.c;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        v68 v68Var = this.h;
        v68Var.L(limit, array);
        while (v68Var.a() >= 3) {
            int A = v68Var.A();
            int i = A & 3;
            boolean z = (A & 4) == 4;
            byte A2 = (byte) v68Var.A();
            byte A3 = (byte) v68Var.A();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        j();
                        int i2 = (A2 & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            l();
                            nqd.f("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = A2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        nf1Var = new nf1(i2, i4);
                        this.p = nf1Var;
                        byte[] bArr = nf1Var.b;
                        nf1Var.e = 1;
                        bArr[0] = A3;
                    } else {
                        o7f.f(i == 2);
                        nf1 nf1Var2 = this.p;
                        if (nf1Var2 == null) {
                            nqd.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = nf1Var2.b;
                            int i5 = nf1Var2.e;
                            int i6 = i5 + 1;
                            nf1Var2.e = i6;
                            bArr2[i5] = A2;
                            nf1Var2.e = i5 + 2;
                            bArr2[i6] = A3;
                            nf1Var = nf1Var2;
                        }
                    }
                    if (nf1Var.e == (nf1Var.d << 1) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // ic3
    public final String getName() {
        return "Cea708Decoder";
    }

    @Override // rf1
    public final boolean i() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void j() {
        boolean z;
        int i;
        int i2;
        nf1 nf1Var = this.p;
        if (nf1Var == null) {
            return;
        }
        if (nf1Var.e != (nf1Var.d << 1) - 1) {
            nqd.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.d << 1) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        nf1 nf1Var2 = this.p;
        byte[] bArr = nf1Var2.b;
        int i3 = nf1Var2.e;
        nf1 nf1Var3 = this.i;
        nf1Var3.j(i3, bArr);
        boolean z2 = false;
        while (true) {
            if (nf1Var3.b() > 0) {
                int i4 = 3;
                int f = nf1Var3.f(3);
                int f2 = nf1Var3.f(5);
                int i5 = 2;
                if (f == 7) {
                    nf1Var3.n(2);
                    f = nf1Var3.f(6);
                    if (f < 7) {
                        ft8.q(f, "Invalid extended service number: ", "Cea708Decoder");
                    }
                }
                if (f2 == 0) {
                    if (f != 0) {
                        nqd.f("Cea708Decoder", "serviceNumber is non-zero (" + f + ") when blockSize is 0");
                    }
                } else if (f != this.k) {
                    nf1Var3.o(f2);
                } else {
                    int i6 = (nf1Var3.c << 3) + nf1Var3.d + (f2 << 3);
                    while ((nf1Var3.c << i4) + nf1Var3.d < i6) {
                        int f3 = nf1Var3.f(8);
                        if (f3 == 16) {
                            z = true;
                            int f4 = nf1Var3.f(8);
                            if (f4 <= 31) {
                                if (f4 > 7) {
                                    if (f4 <= 15) {
                                        nf1Var3.n(8);
                                    } else if (f4 <= 23) {
                                        nf1Var3.n(16);
                                    } else if (f4 <= 31) {
                                        nf1Var3.n(24);
                                    }
                                }
                            } else if (f4 <= 127) {
                                if (f4 == 32) {
                                    this.m.a(' ');
                                } else if (f4 == 33) {
                                    this.m.a((char) 160);
                                } else if (f4 == 37) {
                                    this.m.a((char) 8230);
                                } else if (f4 == 42) {
                                    this.m.a((char) 352);
                                } else if (f4 == 44) {
                                    this.m.a((char) 338);
                                } else if (f4 == 63) {
                                    this.m.a((char) 376);
                                } else if (f4 == 57) {
                                    this.m.a((char) 8482);
                                } else if (f4 == 58) {
                                    this.m.a((char) 353);
                                } else if (f4 == 60) {
                                    this.m.a((char) 339);
                                } else if (f4 != 61) {
                                    switch (f4) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.m.a((char) 8217);
                                            break;
                                        case uv7.n0 /* 51 */:
                                            this.m.a((char) 8220);
                                            break;
                                        case uv7.o0 /* 52 */:
                                            this.m.a((char) 8221);
                                            break;
                                        case uv7.p0 /* 53 */:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (f4) {
                                                case uv7.C1 /* 118 */:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case uv7.D1 /* 119 */:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case uv7.E1 /* 120 */:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case uv7.F1 /* 121 */:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case uv7.G1 /* 122 */:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case uv7.H1 /* 124 */:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case uv7.I1 /* 125 */:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case uv7.J1 /* 126 */:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case uv7.K1 /* 127 */:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    ft8.q(f4, "Invalid G2 character: ", "Cea708Decoder");
                                                    break;
                                            }
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                z2 = z;
                            } else if (f4 > 159) {
                                i = 2;
                                i2 = 3;
                                if (f4 <= 255) {
                                    if (f4 == 160) {
                                        this.m.a((char) 13252);
                                    } else {
                                        ft8.q(f4, "Invalid G3 character: ", "Cea708Decoder");
                                        this.m.a('_');
                                    }
                                    z2 = true;
                                } else {
                                    ft8.q(f4, "Invalid extended command: ", "Cea708Decoder");
                                }
                            } else if (f4 <= 135) {
                                nf1Var3.n(32);
                            } else if (f4 <= 143) {
                                nf1Var3.n(40);
                            } else if (f4 <= 159) {
                                i = 2;
                                nf1Var3.n(2);
                                i2 = 3;
                                nf1Var3.n(nf1Var3.f(6) << 3);
                            }
                            i = 2;
                            i2 = 3;
                        } else if (f3 <= 31) {
                            if (f3 != 0) {
                                if (f3 == i4) {
                                    this.n = k();
                                } else if (f3 != 8) {
                                    switch (f3) {
                                        case 12:
                                            l();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (f3 < 17 || f3 > 23) {
                                                if (f3 < 24 || f3 > 31) {
                                                    ft8.q(f3, "Invalid C0 command: ", "Cea708Decoder");
                                                    break;
                                                } else {
                                                    nqd.f("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + f3);
                                                    nf1Var3.n(16);
                                                    break;
                                                }
                                            } else {
                                                nqd.f("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + f3);
                                                nf1Var3.n(8);
                                                break;
                                            }
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                            i2 = i4;
                            i = i5;
                        } else if (f3 <= 127) {
                            mf1 mf1Var = this.m;
                            if (f3 == 127) {
                                mf1Var.a((char) 9835);
                            } else {
                                mf1Var.a((char) (f3 & uv7.d4));
                            }
                            i2 = i4;
                            i = i5;
                            z2 = true;
                        } else {
                            if (f3 <= 159) {
                                mf1[] mf1VarArr = this.l;
                                switch (f3) {
                                    case 128:
                                    case uv7.M1 /* 129 */:
                                    case uv7.N1 /* 130 */:
                                    case uv7.O1 /* 131 */:
                                    case uv7.P1 /* 132 */:
                                    case uv7.Q1 /* 133 */:
                                    case uv7.R1 /* 134 */:
                                    case uv7.S1 /* 135 */:
                                        z = true;
                                        int i7 = f3 - 128;
                                        if (this.q != i7) {
                                            this.q = i7;
                                            this.m = mf1VarArr[i7];
                                            break;
                                        }
                                        break;
                                    case 136:
                                        z = true;
                                        for (int i8 = 1; i8 <= 8; i8++) {
                                            if (nf1Var3.e()) {
                                                mf1 mf1Var2 = mf1VarArr[8 - i8];
                                                mf1Var2.a.clear();
                                                mf1Var2.b.clear();
                                                mf1Var2.o = -1;
                                                mf1Var2.p = -1;
                                                mf1Var2.q = -1;
                                                mf1Var2.s = -1;
                                                mf1Var2.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (nf1Var3.e()) {
                                                mf1VarArr[8 - i9].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case uv7.T1 /* 138 */:
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (nf1Var3.e()) {
                                                mf1VarArr[8 - i10].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case uv7.U1 /* 139 */:
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (nf1Var3.e()) {
                                                mf1VarArr[8 - i11].d = !r1.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case uv7.V1 /* 140 */:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (nf1Var3.e()) {
                                                mf1VarArr[8 - i12].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case uv7.W1 /* 141 */:
                                        nf1Var3.n(8);
                                        z = true;
                                        break;
                                    case uv7.X1 /* 142 */:
                                        z = true;
                                        break;
                                    case uv7.Y1 /* 143 */:
                                        l();
                                        z = true;
                                        break;
                                    case uv7.Z1 /* 144 */:
                                        int i13 = i5;
                                        if (this.m.c) {
                                            nf1Var3.f(4);
                                            nf1Var3.f(i13);
                                            nf1Var3.f(i13);
                                            boolean e = nf1Var3.e();
                                            boolean e2 = nf1Var3.e();
                                            nf1Var3.f(3);
                                            nf1Var3.f(3);
                                            this.m.e(e, e2);
                                        } else {
                                            nf1Var3.n(16);
                                        }
                                        z = true;
                                        break;
                                    case uv7.a2 /* 145 */:
                                        if (this.m.c) {
                                            int c = mf1.c(nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2));
                                            int c2 = mf1.c(nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2));
                                            nf1Var3.n(2);
                                            mf1.c(nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2), 0);
                                            this.m.f(c, c2);
                                        } else {
                                            nf1Var3.n(24);
                                        }
                                        z = true;
                                        break;
                                    case uv7.b2 /* 146 */:
                                        if (this.m.c) {
                                            nf1Var3.n(4);
                                            int f5 = nf1Var3.f(4);
                                            nf1Var3.n(2);
                                            nf1Var3.f(6);
                                            mf1 mf1Var3 = this.m;
                                            if (mf1Var3.u != f5) {
                                                mf1Var3.a('\n');
                                            }
                                            mf1Var3.u = f5;
                                        } else {
                                            nf1Var3.n(16);
                                        }
                                        z = true;
                                        break;
                                    case uv7.c2 /* 147 */:
                                    case uv7.d2 /* 148 */:
                                    case uv7.e2 /* 149 */:
                                    case uv7.f2 /* 150 */:
                                    default:
                                        ft8.q(f3, "Invalid C1 command: ", "Cea708Decoder");
                                        z = true;
                                        break;
                                    case uv7.g2 /* 151 */:
                                        if (this.m.c) {
                                            int c3 = mf1.c(nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2));
                                            nf1Var3.f(2);
                                            mf1.c(nf1Var3.f(2), nf1Var3.f(2), nf1Var3.f(2), 0);
                                            nf1Var3.e();
                                            nf1Var3.e();
                                            nf1Var3.f(2);
                                            nf1Var3.f(2);
                                            int f6 = nf1Var3.f(2);
                                            nf1Var3.n(8);
                                            mf1 mf1Var4 = this.m;
                                            mf1Var4.n = c3;
                                            mf1Var4.k = f6;
                                        } else {
                                            nf1Var3.n(32);
                                        }
                                        z = true;
                                        break;
                                    case uv7.h2 /* 152 */:
                                    case uv7.i2 /* 153 */:
                                    case uv7.j2 /* 154 */:
                                    case uv7.k2 /* 155 */:
                                    case uv7.l2 /* 156 */:
                                    case uv7.m2 /* 157 */:
                                    case uv7.n2 /* 158 */:
                                    case uv7.o2 /* 159 */:
                                        int i14 = f3 - 152;
                                        mf1 mf1Var5 = mf1VarArr[i14];
                                        nf1Var3.n(i5);
                                        boolean e3 = nf1Var3.e();
                                        nf1Var3.n(i5);
                                        int f7 = nf1Var3.f(i4);
                                        boolean e4 = nf1Var3.e();
                                        int f8 = nf1Var3.f(7);
                                        int f9 = nf1Var3.f(8);
                                        int f10 = nf1Var3.f(4);
                                        int f11 = nf1Var3.f(4);
                                        nf1Var3.n(i5);
                                        nf1Var3.n(6);
                                        nf1Var3.n(i5);
                                        int f12 = nf1Var3.f(3);
                                        int f13 = nf1Var3.f(3);
                                        ArrayList arrayList = mf1Var5.a;
                                        mf1Var5.c = true;
                                        mf1Var5.d = e3;
                                        mf1Var5.e = f7;
                                        mf1Var5.f = e4;
                                        mf1Var5.g = f8;
                                        mf1Var5.h = f9;
                                        mf1Var5.i = f10;
                                        int i15 = f11 + 1;
                                        if (mf1Var5.j != i15) {
                                            mf1Var5.j = i15;
                                            while (true) {
                                                if (arrayList.size() >= mf1Var5.j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (f12 != 0 && mf1Var5.l != f12) {
                                            mf1Var5.l = f12;
                                            int i16 = f12 - 1;
                                            int i17 = mf1.B[i16];
                                            boolean z3 = mf1.A[i16];
                                            int i18 = mf1.y[i16];
                                            int i19 = mf1.z[i16];
                                            int i20 = mf1.x[i16];
                                            mf1Var5.n = i17;
                                            mf1Var5.k = i20;
                                        }
                                        if (f13 != 0 && mf1Var5.m != f13) {
                                            mf1Var5.m = f13;
                                            int i21 = f13 - 1;
                                            int i22 = mf1.D[i21];
                                            int i23 = mf1.C[i21];
                                            mf1Var5.e(false, false);
                                            mf1Var5.f(mf1.v, mf1.E[i21]);
                                        }
                                        if (this.q != i14) {
                                            this.q = i14;
                                            this.m = mf1VarArr[i14];
                                        }
                                        z = true;
                                        break;
                                }
                            } else {
                                z = true;
                                if (f3 <= 255) {
                                    this.m.a((char) (f3 & uv7.d4));
                                } else {
                                    ft8.q(f3, "Invalid base command: ", "Cea708Decoder");
                                    i = 2;
                                    i2 = 3;
                                }
                            }
                            z2 = z;
                            i = 2;
                            i2 = 3;
                        }
                        i5 = i;
                        i4 = i2;
                    }
                }
            }
        }
        if (z2) {
            this.n = k();
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List k() {
        Layout.Alignment alignment;
        boolean z;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            mf1[] mf1VarArr = this.l;
            mf1 mf1Var = mf1VarArr[i];
            if (mf1Var.c && (!mf1Var.a.isEmpty() || mf1Var.b.length() != 0)) {
                mf1 mf1Var2 = mf1VarArr[i];
                if (mf1Var2.d) {
                    ArrayList arrayList2 = mf1Var2.a;
                    lf1 lf1Var = null;
                    if (mf1Var2.c && (!arrayList2.isEmpty() || mf1Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) mf1Var2.b());
                        int i3 = mf1Var2.k;
                        if (i3 != 0) {
                            if (i3 == 1) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else if (i3 == 2) {
                                alignment = Layout.Alignment.ALIGN_CENTER;
                            } else if (i3 != 3) {
                                lm4.f(mf1Var2.k, "Unexpected justification value: ");
                                return null;
                            }
                            Layout.Alignment alignment2 = alignment;
                            z = mf1Var2.f;
                            int i4 = mf1Var2.h;
                            int i5 = mf1Var2.g;
                            if (z) {
                                f = i4 / 209.0f;
                                f2 = i5 / 74.0f;
                            } else {
                                f = i4 / 99.0f;
                                f2 = i5 / 99.0f;
                            }
                            float f3 = (f * 0.9f) + 0.05f;
                            float f4 = (f2 * 0.9f) + 0.05f;
                            int i6 = mf1Var2.i;
                            int i7 = i6 / 3;
                            int i8 = i7 != 0 ? 0 : i7 == 1 ? 1 : 2;
                            int i9 = i6 % 3;
                            int i10 = i9 != 0 ? 0 : i9 == 1 ? 1 : 2;
                            int i11 = mf1Var2.n;
                            lf1Var = new lf1(spannableStringBuilder, alignment2, f4, i8, f3, i10, i11 == mf1.w, i11, mf1Var2.e);
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        Layout.Alignment alignment22 = alignment;
                        z = mf1Var2.f;
                        int i42 = mf1Var2.h;
                        int i52 = mf1Var2.g;
                        if (z) {
                        }
                        float f32 = (f * 0.9f) + 0.05f;
                        float f42 = (f2 * 0.9f) + 0.05f;
                        int i62 = mf1Var2.i;
                        int i72 = i62 / 3;
                        if (i72 != 0) {
                        }
                        int i92 = i62 % 3;
                        if (i92 != 0) {
                        }
                        int i112 = mf1Var2.n;
                        lf1Var = new lf1(spannableStringBuilder, alignment22, f42, i8, f32, i10, i112 == mf1.w, i112, mf1Var2.e);
                    }
                    if (lf1Var != null) {
                        arrayList.add(lf1Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, lf1.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList3.add(((lf1) arrayList.get(i12)).a);
        }
        return DesugarCollections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
