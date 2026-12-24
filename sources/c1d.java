// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c1d implements frb {
    public static final f73 e;
    public final m88 a = new m88();
    public final m88 b = new m88();
    public final b1d c;
    public Inflater d;

    static {
        jv5 jv5Var = lv5.b;
        e = new f73(-9223372036854775807L, -9223372036854775807L, gk9.e);
    }

    public c1d(List list) {
        int i;
        b1d b1dVar = new b1d();
        this.c = b1dVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = spc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                b1dVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = b1dVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        rtd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    rtd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        b1dVar.g = Integer.parseInt(split2[0]);
                        b1dVar.h = Integer.parseInt(split2[1]);
                        b1dVar.d = true;
                    } catch (RuntimeException e3) {
                        rtd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // frb
    public final /* synthetic */ vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // frb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(byte[] bArr, int i, int i2, erb erbVar, cw2 cw2Var) {
        f73 f73Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        c73 c73Var;
        long j2;
        long j3;
        gk9 gk9Var;
        Rect rect;
        m88 m88Var = this.a;
        m88Var.L(i + i2, bArr);
        m88Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        m88 m88Var2 = this.b;
        if (spc.R(m88Var, m88Var2, inflater)) {
            m88Var.L(m88Var2.c, m88Var2.a);
        }
        b1d b1dVar = this.c;
        long j4 = -9223372036854775807L;
        b1dVar.b = -9223372036854775807L;
        b1dVar.c = -9223372036854775807L;
        boolean z4 = false;
        b1dVar.e = false;
        b1dVar.i = null;
        b1dVar.j = -1;
        b1dVar.k = -1;
        int a = m88Var.a();
        if (a < 2 || m88Var.H() != a) {
            f73Var = e;
        } else {
            if (b1dVar.f == null) {
                rtd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (b1dVar.d) {
                int i3 = m88Var.b - 2;
                m88Var.N(m88Var.H() + i3);
                while (true) {
                    if (m88Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = m88Var.b;
                        int H = m88Var.H() * 10000;
                        int H2 = m88Var.H() + i3;
                        z = (H2 == i4 || H2 >= m88Var.c) ? z4 : true;
                        int i5 = z ? H2 : m88Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (m88Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = b1dVar.a;
                            boolean z6 = z4;
                            int A = m88Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        b1dVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        b1dVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (m88Var.a() >= 2) {
                                            int A2 = m88Var.A();
                                            int A3 = m88Var.A();
                                            iArr[3] = b1d.a(b1dVar.f, A2 >> 4);
                                            iArr[2] = b1d.a(b1dVar.f, A2 & 15);
                                            iArr[1] = b1d.a(b1dVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = b1d.a(b1dVar.f, A3 & 15);
                                            b1dVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            rtd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (m88Var.a() >= 2) {
                                            if (!b1dVar.e) {
                                                rtd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = m88Var.A();
                                                int A5 = m88Var.A();
                                                iArr[3] = b1d.c(iArr[3], A4 >> 4);
                                                iArr[2] = b1d.c(iArr[2], A4 & 15);
                                                iArr[1] = b1d.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = b1d.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            rtd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (m88Var.a() >= 6) {
                                            int A6 = m88Var.A();
                                            int A7 = m88Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | m88Var.A();
                                            int A9 = m88Var.A();
                                            int A10 = m88Var.A();
                                            b1dVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | m88Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            rtd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (m88Var.a() >= 4) {
                                            b1dVar.j = m88Var.H();
                                            b1dVar.k = m88Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            rtd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        vu8.q(A, "Unrecognized command: ", "VobsubParser");
                                        break;
                                }
                                z4 = z6 ? 1 : 0;
                                z5 = z3;
                            }
                            z3 = z6 ? 1 : 0;
                            z4 = z6 ? 1 : 0;
                            z5 = z3;
                        }
                        z2 = z4;
                        if (z) {
                            m88Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (b1dVar.f != null || !b1dVar.d || !b1dVar.e || (rect = b1dVar.i) == null || b1dVar.j == -1 || b1dVar.k == -1 || rect.width() < 2 || b1dVar.i.height() < 2) {
                            c73Var = null;
                        } else {
                            Rect rect2 = b1dVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            jf1 jf1Var = new jf1();
                            m88Var.N(b1dVar.j);
                            jf1Var.k(m88Var);
                            b1dVar.b(jf1Var, true, rect2, iArr2);
                            m88Var.N(b1dVar.k);
                            jf1Var.k(m88Var);
                            b1dVar.b(jf1Var, z2, rect2, iArr2);
                            c73Var = new c73(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / b1dVar.h, 0, 0, rect2.left / b1dVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / b1dVar.g, rect2.height() / b1dVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = b1dVar.c;
                        if (j2 == j) {
                            long j6 = b1dVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (c73Var == null) {
                            gk9Var = lv5.u(c73Var);
                        } else {
                            jv5 jv5Var = lv5.b;
                            gk9Var = gk9.e;
                        }
                        f73Var = new f73(b1dVar.b, j3, gk9Var);
                    }
                }
            } else {
                rtd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (b1dVar.f != null) {
            }
            c73Var = null;
            j2 = b1dVar.c;
            if (j2 == j) {
            }
            if (c73Var == null) {
            }
            f73Var = new f73(b1dVar.b, j3, gk9Var);
        }
        cw2Var.accept(f73Var);
    }

    @Override // frb
    public final int o() {
        return 2;
    }

    @Override // frb
    public final void reset() {
    }
}
