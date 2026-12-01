// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class msc implements ujb {
    public static final v53 e;
    public final m28 a = new m28();
    public final m28 b = new m28();
    public final lsc c;
    public Inflater d;

    static {
        nr5 nr5Var = pr5.b;
        e = new v53(-9223372036854775807L, -9223372036854775807L, ce9.e);
    }

    public msc(List list) {
        int i;
        lsc lscVar = new lsc();
        this.c = lscVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = jhc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                lscVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = lscVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        ald.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    ald.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        lscVar.g = Integer.parseInt(split2[0]);
                        lscVar.h = Integer.parseInt(split2[1]);
                        lscVar.d = true;
                    } catch (RuntimeException e3) {
                        ald.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // ujb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(byte[] bArr, int i, int i2, tjb tjbVar, ru2 ru2Var) {
        v53 v53Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        s53 s53Var;
        long j2;
        long j3;
        ce9 ce9Var;
        Rect rect;
        m28 m28Var = this.a;
        m28Var.L(i + i2, bArr);
        m28Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        m28 m28Var2 = this.b;
        if (jhc.R(m28Var, m28Var2, inflater)) {
            m28Var.L(m28Var2.c, m28Var2.a);
        }
        lsc lscVar = this.c;
        long j4 = -9223372036854775807L;
        lscVar.b = -9223372036854775807L;
        lscVar.c = -9223372036854775807L;
        boolean z4 = false;
        lscVar.e = false;
        lscVar.i = null;
        lscVar.j = -1;
        lscVar.k = -1;
        int a = m28Var.a();
        if (a < 2 || m28Var.H() != a) {
            v53Var = e;
        } else {
            if (lscVar.f == null) {
                ald.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (lscVar.d) {
                int i3 = m28Var.b - 2;
                m28Var.N(m28Var.H() + i3);
                while (true) {
                    if (m28Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = m28Var.b;
                        int H = m28Var.H() * 10000;
                        int H2 = m28Var.H() + i3;
                        z = (H2 == i4 || H2 >= m28Var.c) ? z4 : true;
                        int i5 = z ? H2 : m28Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (m28Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = lscVar.a;
                            boolean z6 = z4;
                            int A = m28Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        lscVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        lscVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (m28Var.a() >= 2) {
                                            int A2 = m28Var.A();
                                            int A3 = m28Var.A();
                                            iArr[3] = lsc.a(lscVar.f, A2 >> 4);
                                            iArr[2] = lsc.a(lscVar.f, A2 & 15);
                                            iArr[1] = lsc.a(lscVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = lsc.a(lscVar.f, A3 & 15);
                                            lscVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            ald.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (m28Var.a() >= 2) {
                                            if (!lscVar.e) {
                                                ald.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = m28Var.A();
                                                int A5 = m28Var.A();
                                                iArr[3] = lsc.c(iArr[3], A4 >> 4);
                                                iArr[2] = lsc.c(iArr[2], A4 & 15);
                                                iArr[1] = lsc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = lsc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            ald.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (m28Var.a() >= 6) {
                                            int A6 = m28Var.A();
                                            int A7 = m28Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | m28Var.A();
                                            int A9 = m28Var.A();
                                            int A10 = m28Var.A();
                                            lscVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | m28Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            ald.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (m28Var.a() >= 4) {
                                            lscVar.j = m28Var.H();
                                            lscVar.k = m28Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            ald.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        m00.p(A, "Unrecognized command: ", "VobsubParser");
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
                            m28Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (lscVar.f != null || !lscVar.d || !lscVar.e || (rect = lscVar.i) == null || lscVar.j == -1 || lscVar.k == -1 || rect.width() < 2 || lscVar.i.height() < 2) {
                            s53Var = null;
                        } else {
                            Rect rect2 = lscVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ne1 ne1Var = new ne1();
                            m28Var.N(lscVar.j);
                            ne1Var.k(m28Var);
                            lscVar.b(ne1Var, true, rect2, iArr2);
                            m28Var.N(lscVar.k);
                            ne1Var.k(m28Var);
                            lscVar.b(ne1Var, z2, rect2, iArr2);
                            s53Var = new s53(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / lscVar.h, 0, 0, rect2.left / lscVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / lscVar.g, rect2.height() / lscVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = lscVar.c;
                        if (j2 == j) {
                            long j6 = lscVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (s53Var == null) {
                            ce9Var = pr5.u(s53Var);
                        } else {
                            nr5 nr5Var = pr5.b;
                            ce9Var = ce9.e;
                        }
                        v53Var = new v53(lscVar.b, j3, ce9Var);
                    }
                }
            } else {
                ald.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (lscVar.f != null) {
            }
            s53Var = null;
            j2 = lscVar.c;
            if (j2 == j) {
            }
            if (s53Var == null) {
            }
            v53Var = new v53(lscVar.b, j3, ce9Var);
        }
        ru2Var.accept(v53Var);
    }

    @Override // ujb
    public final int L() {
        return 2;
    }

    @Override // ujb
    public final /* synthetic */ kjb s(int i, int i2, byte[] bArr) {
        return mm9.c(this, bArr, i2);
    }

    @Override // ujb
    public final void reset() {
    }
}
