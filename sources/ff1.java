// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ff1 extends jf1 {
    public final r48 h = new r48();
    public final ef1 i = new ef1();
    public int j = -1;
    public final int k;
    public final df1[] l;
    public df1 m;
    public List n;
    public List o;
    public ef1 p;
    public int q;

    public ff1(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = mm2.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new df1[8];
        int i2 = 0;
        while (true) {
            df1[] df1VarArr = this.l;
            if (i2 >= 8) {
                this.m = df1VarArr[0];
                return;
            } else {
                df1VarArr[i2] = new df1();
                i2++;
            }
        }
    }

    @Override // jf1
    public final kf1 f() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new kf1(list);
    }

    @Override // jf1, rb3
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        l();
        this.p = null;
    }

    @Override // jf1
    public final void g(hf1 hf1Var) {
        ef1 ef1Var;
        ByteBuffer byteBuffer = hf1Var.c;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r48 r48Var = this.h;
        r48Var.L(limit, array);
        while (r48Var.a() >= 3) {
            int A = r48Var.A();
            int i = A & 3;
            boolean z = (A & 4) == 4;
            byte A2 = (byte) r48Var.A();
            byte A3 = (byte) r48Var.A();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        j();
                        int i2 = (A2 & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            l();
                            vnd.f("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = A2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        ef1Var = new ef1(i2, i4);
                        this.p = ef1Var;
                        byte[] bArr = ef1Var.b;
                        ef1Var.e = 1;
                        bArr[0] = A3;
                    } else {
                        u4f.f(i == 2);
                        ef1 ef1Var2 = this.p;
                        if (ef1Var2 == null) {
                            vnd.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = ef1Var2.b;
                            int i5 = ef1Var2.e;
                            int i6 = i5 + 1;
                            ef1Var2.e = i6;
                            bArr2[i5] = A2;
                            ef1Var2.e = i5 + 2;
                            bArr2[i6] = A3;
                            ef1Var = ef1Var2;
                        }
                    }
                    if (ef1Var.e == (ef1Var.d << 1) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // rb3
    public final String getName() {
        return "Cea708Decoder";
    }

    @Override // jf1
    public final boolean i() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void j() {
        boolean z;
        int i;
        int i2;
        ef1 ef1Var = this.p;
        if (ef1Var == null) {
            return;
        }
        if (ef1Var.e != (ef1Var.d << 1) - 1) {
            vnd.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.d << 1) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        ef1 ef1Var2 = this.p;
        byte[] bArr = ef1Var2.b;
        int i3 = ef1Var2.e;
        ef1 ef1Var3 = this.i;
        ef1Var3.j(i3, bArr);
        boolean z2 = false;
        while (true) {
            if (ef1Var3.b() > 0) {
                int i4 = 3;
                int f = ef1Var3.f(3);
                int f2 = ef1Var3.f(5);
                int i5 = 2;
                if (f == 7) {
                    ef1Var3.n(2);
                    f = ef1Var3.f(6);
                    if (f < 7) {
                        f10.p(f, "Invalid extended service number: ", "Cea708Decoder");
                    }
                }
                if (f2 == 0) {
                    if (f != 0) {
                        vnd.f("Cea708Decoder", "serviceNumber is non-zero (" + f + ") when blockSize is 0");
                    }
                } else if (f != this.k) {
                    ef1Var3.o(f2);
                } else {
                    int i6 = (ef1Var3.c << 3) + ef1Var3.d + (f2 << 3);
                    while ((ef1Var3.c << i4) + ef1Var3.d < i6) {
                        int f3 = ef1Var3.f(8);
                        if (f3 == 16) {
                            z = true;
                            int f4 = ef1Var3.f(8);
                            if (f4 <= 31) {
                                if (f4 > 7) {
                                    if (f4 <= 15) {
                                        ef1Var3.n(8);
                                    } else if (f4 <= 23) {
                                        ef1Var3.n(16);
                                    } else if (f4 <= 31) {
                                        ef1Var3.n(24);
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
                                        case yt7.n0 /* 51 */:
                                            this.m.a((char) 8220);
                                            break;
                                        case yt7.o0 /* 52 */:
                                            this.m.a((char) 8221);
                                            break;
                                        case yt7.p0 /* 53 */:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (f4) {
                                                case yt7.C1 /* 118 */:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case yt7.D1 /* 119 */:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case yt7.E1 /* 120 */:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case yt7.F1 /* 121 */:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case yt7.G1 /* 122 */:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case yt7.H1 /* 124 */:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case yt7.I1 /* 125 */:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case yt7.J1 /* 126 */:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case yt7.K1 /* 127 */:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    f10.p(f4, "Invalid G2 character: ", "Cea708Decoder");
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
                                        f10.p(f4, "Invalid G3 character: ", "Cea708Decoder");
                                        this.m.a('_');
                                    }
                                    z2 = true;
                                } else {
                                    f10.p(f4, "Invalid extended command: ", "Cea708Decoder");
                                }
                            } else if (f4 <= 135) {
                                ef1Var3.n(32);
                            } else if (f4 <= 143) {
                                ef1Var3.n(40);
                            } else if (f4 <= 159) {
                                i = 2;
                                ef1Var3.n(2);
                                i2 = 3;
                                ef1Var3.n(ef1Var3.f(6) << 3);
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
                                                    f10.p(f3, "Invalid C0 command: ", "Cea708Decoder");
                                                    break;
                                                } else {
                                                    vnd.f("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + f3);
                                                    ef1Var3.n(16);
                                                    break;
                                                }
                                            } else {
                                                vnd.f("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + f3);
                                                ef1Var3.n(8);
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
                            df1 df1Var = this.m;
                            if (f3 == 127) {
                                df1Var.a((char) 9835);
                            } else {
                                df1Var.a((char) (f3 & yt7.d4));
                            }
                            i2 = i4;
                            i = i5;
                            z2 = true;
                        } else {
                            if (f3 <= 159) {
                                df1[] df1VarArr = this.l;
                                switch (f3) {
                                    case 128:
                                    case yt7.M1 /* 129 */:
                                    case yt7.N1 /* 130 */:
                                    case yt7.O1 /* 131 */:
                                    case yt7.P1 /* 132 */:
                                    case yt7.Q1 /* 133 */:
                                    case yt7.R1 /* 134 */:
                                    case yt7.S1 /* 135 */:
                                        z = true;
                                        int i7 = f3 - 128;
                                        if (this.q != i7) {
                                            this.q = i7;
                                            this.m = df1VarArr[i7];
                                            break;
                                        }
                                        break;
                                    case 136:
                                        z = true;
                                        for (int i8 = 1; i8 <= 8; i8++) {
                                            if (ef1Var3.e()) {
                                                df1 df1Var2 = df1VarArr[8 - i8];
                                                df1Var2.a.clear();
                                                df1Var2.b.clear();
                                                df1Var2.o = -1;
                                                df1Var2.p = -1;
                                                df1Var2.q = -1;
                                                df1Var2.s = -1;
                                                df1Var2.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (ef1Var3.e()) {
                                                df1VarArr[8 - i9].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case yt7.T1 /* 138 */:
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (ef1Var3.e()) {
                                                df1VarArr[8 - i10].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case yt7.U1 /* 139 */:
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (ef1Var3.e()) {
                                                df1VarArr[8 - i11].d = !r1.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case yt7.V1 /* 140 */:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (ef1Var3.e()) {
                                                df1VarArr[8 - i12].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case yt7.W1 /* 141 */:
                                        ef1Var3.n(8);
                                        z = true;
                                        break;
                                    case yt7.X1 /* 142 */:
                                        z = true;
                                        break;
                                    case yt7.Y1 /* 143 */:
                                        l();
                                        z = true;
                                        break;
                                    case yt7.Z1 /* 144 */:
                                        int i13 = i5;
                                        if (this.m.c) {
                                            ef1Var3.f(4);
                                            ef1Var3.f(i13);
                                            ef1Var3.f(i13);
                                            boolean e = ef1Var3.e();
                                            boolean e2 = ef1Var3.e();
                                            ef1Var3.f(3);
                                            ef1Var3.f(3);
                                            this.m.e(e, e2);
                                        } else {
                                            ef1Var3.n(16);
                                        }
                                        z = true;
                                        break;
                                    case yt7.a2 /* 145 */:
                                        if (this.m.c) {
                                            int c = df1.c(ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2));
                                            int c2 = df1.c(ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2));
                                            ef1Var3.n(2);
                                            df1.c(ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2), 0);
                                            this.m.f(c, c2);
                                        } else {
                                            ef1Var3.n(24);
                                        }
                                        z = true;
                                        break;
                                    case yt7.b2 /* 146 */:
                                        if (this.m.c) {
                                            ef1Var3.n(4);
                                            int f5 = ef1Var3.f(4);
                                            ef1Var3.n(2);
                                            ef1Var3.f(6);
                                            df1 df1Var3 = this.m;
                                            if (df1Var3.u != f5) {
                                                df1Var3.a('\n');
                                            }
                                            df1Var3.u = f5;
                                        } else {
                                            ef1Var3.n(16);
                                        }
                                        z = true;
                                        break;
                                    case yt7.c2 /* 147 */:
                                    case yt7.d2 /* 148 */:
                                    case yt7.e2 /* 149 */:
                                    case yt7.f2 /* 150 */:
                                    default:
                                        f10.p(f3, "Invalid C1 command: ", "Cea708Decoder");
                                        z = true;
                                        break;
                                    case yt7.g2 /* 151 */:
                                        if (this.m.c) {
                                            int c3 = df1.c(ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2));
                                            ef1Var3.f(2);
                                            df1.c(ef1Var3.f(2), ef1Var3.f(2), ef1Var3.f(2), 0);
                                            ef1Var3.e();
                                            ef1Var3.e();
                                            ef1Var3.f(2);
                                            ef1Var3.f(2);
                                            int f6 = ef1Var3.f(2);
                                            ef1Var3.n(8);
                                            df1 df1Var4 = this.m;
                                            df1Var4.n = c3;
                                            df1Var4.k = f6;
                                        } else {
                                            ef1Var3.n(32);
                                        }
                                        z = true;
                                        break;
                                    case yt7.h2 /* 152 */:
                                    case yt7.i2 /* 153 */:
                                    case yt7.j2 /* 154 */:
                                    case yt7.k2 /* 155 */:
                                    case yt7.l2 /* 156 */:
                                    case yt7.m2 /* 157 */:
                                    case yt7.n2 /* 158 */:
                                    case yt7.o2 /* 159 */:
                                        int i14 = f3 - 152;
                                        df1 df1Var5 = df1VarArr[i14];
                                        ef1Var3.n(i5);
                                        boolean e3 = ef1Var3.e();
                                        ef1Var3.n(i5);
                                        int f7 = ef1Var3.f(i4);
                                        boolean e4 = ef1Var3.e();
                                        int f8 = ef1Var3.f(7);
                                        int f9 = ef1Var3.f(8);
                                        int f10 = ef1Var3.f(4);
                                        int f11 = ef1Var3.f(4);
                                        ef1Var3.n(i5);
                                        ef1Var3.n(6);
                                        ef1Var3.n(i5);
                                        int f12 = ef1Var3.f(3);
                                        int f13 = ef1Var3.f(3);
                                        ArrayList arrayList = df1Var5.a;
                                        df1Var5.c = true;
                                        df1Var5.d = e3;
                                        df1Var5.e = f7;
                                        df1Var5.f = e4;
                                        df1Var5.g = f8;
                                        df1Var5.h = f9;
                                        df1Var5.i = f10;
                                        int i15 = f11 + 1;
                                        if (df1Var5.j != i15) {
                                            df1Var5.j = i15;
                                            while (true) {
                                                if (arrayList.size() >= df1Var5.j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (f12 != 0 && df1Var5.l != f12) {
                                            df1Var5.l = f12;
                                            int i16 = f12 - 1;
                                            int i17 = df1.B[i16];
                                            boolean z3 = df1.A[i16];
                                            int i18 = df1.y[i16];
                                            int i19 = df1.z[i16];
                                            int i20 = df1.x[i16];
                                            df1Var5.n = i17;
                                            df1Var5.k = i20;
                                        }
                                        if (f13 != 0 && df1Var5.m != f13) {
                                            df1Var5.m = f13;
                                            int i21 = f13 - 1;
                                            int i22 = df1.D[i21];
                                            int i23 = df1.C[i21];
                                            df1Var5.e(false, false);
                                            df1Var5.f(df1.v, df1.E[i21]);
                                        }
                                        if (this.q != i14) {
                                            this.q = i14;
                                            this.m = df1VarArr[i14];
                                        }
                                        z = true;
                                        break;
                                }
                            } else {
                                z = true;
                                if (f3 <= 255) {
                                    this.m.a((char) (f3 & yt7.d4));
                                } else {
                                    f10.p(f3, "Invalid base command: ", "Cea708Decoder");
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
            df1[] df1VarArr = this.l;
            df1 df1Var = df1VarArr[i];
            if (df1Var.c && (!df1Var.a.isEmpty() || df1Var.b.length() != 0)) {
                df1 df1Var2 = df1VarArr[i];
                if (df1Var2.d) {
                    ArrayList arrayList2 = df1Var2.a;
                    cf1 cf1Var = null;
                    if (df1Var2.c && (!arrayList2.isEmpty() || df1Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) df1Var2.b());
                        int i3 = df1Var2.k;
                        if (i3 != 0) {
                            if (i3 == 1) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else if (i3 == 2) {
                                alignment = Layout.Alignment.ALIGN_CENTER;
                            } else if (i3 != 3) {
                                ql4.e(df1Var2.k, "Unexpected justification value: ");
                                return null;
                            }
                            Layout.Alignment alignment2 = alignment;
                            z = df1Var2.f;
                            int i4 = df1Var2.h;
                            int i5 = df1Var2.g;
                            if (z) {
                                f = i4 / 209.0f;
                                f2 = i5 / 74.0f;
                            } else {
                                f = i4 / 99.0f;
                                f2 = i5 / 99.0f;
                            }
                            float f3 = (f * 0.9f) + 0.05f;
                            float f4 = (f2 * 0.9f) + 0.05f;
                            int i6 = df1Var2.i;
                            int i7 = i6 / 3;
                            int i8 = i7 != 0 ? 0 : i7 == 1 ? 1 : 2;
                            int i9 = i6 % 3;
                            int i10 = i9 != 0 ? 0 : i9 == 1 ? 1 : 2;
                            int i11 = df1Var2.n;
                            cf1Var = new cf1(spannableStringBuilder, alignment2, f4, i8, f3, i10, i11 == df1.w, i11, df1Var2.e);
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        Layout.Alignment alignment22 = alignment;
                        z = df1Var2.f;
                        int i42 = df1Var2.h;
                        int i52 = df1Var2.g;
                        if (z) {
                        }
                        float f32 = (f * 0.9f) + 0.05f;
                        float f42 = (f2 * 0.9f) + 0.05f;
                        int i62 = df1Var2.i;
                        int i72 = i62 / 3;
                        if (i72 != 0) {
                        }
                        int i92 = i62 % 3;
                        if (i92 != 0) {
                        }
                        int i112 = df1Var2.n;
                        cf1Var = new cf1(spannableStringBuilder, alignment22, f42, i8, f32, i10, i112 == df1.w, i112, df1Var2.e);
                    }
                    if (cf1Var != null) {
                        arrayList.add(cf1Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, cf1.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList3.add(((cf1) arrayList.get(i12)).a);
        }
        return DesugarCollections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
