// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class txc implements wob {
    public static final k73 e;
    public final t68 a = new t68();
    public final t68 b = new t68();
    public final sxc c;
    public Inflater d;

    static {
        xu5 xu5Var = zu5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, ji9.e);
    }

    public txc(List list) {
        int i;
        sxc sxcVar = new sxc();
        this.c = sxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = pmc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                sxcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = sxcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        lqd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    lqd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        sxcVar.g = Integer.parseInt(split2[0]);
                        sxcVar.h = Integer.parseInt(split2[1]);
                        sxcVar.d = true;
                    } catch (RuntimeException e3) {
                        lqd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // wob
    public final /* synthetic */ mob j(int i, int i2, byte[] bArr) {
        return qs9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // wob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, vob vobVar, ew2 ew2Var) {
        k73 k73Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        h73 h73Var;
        long j2;
        long j3;
        ji9 ji9Var;
        Rect rect;
        t68 t68Var = this.a;
        t68Var.L(i + i2, bArr);
        t68Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        t68 t68Var2 = this.b;
        if (pmc.R(t68Var, t68Var2, inflater)) {
            t68Var.L(t68Var2.c, t68Var2.a);
        }
        sxc sxcVar = this.c;
        long j4 = -9223372036854775807L;
        sxcVar.b = -9223372036854775807L;
        sxcVar.c = -9223372036854775807L;
        boolean z4 = false;
        sxcVar.e = false;
        sxcVar.i = null;
        sxcVar.j = -1;
        sxcVar.k = -1;
        int a = t68Var.a();
        if (a < 2 || t68Var.H() != a) {
            k73Var = e;
        } else {
            if (sxcVar.f == null) {
                lqd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (sxcVar.d) {
                int i3 = t68Var.b - 2;
                t68Var.N(t68Var.H() + i3);
                while (true) {
                    if (t68Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = t68Var.b;
                        int H = t68Var.H() * 10000;
                        int H2 = t68Var.H() + i3;
                        z = (H2 == i4 || H2 >= t68Var.c) ? z4 : true;
                        int i5 = z ? H2 : t68Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (t68Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = sxcVar.a;
                            boolean z6 = z4;
                            int A = t68Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        sxcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        sxcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (t68Var.a() >= 2) {
                                            int A2 = t68Var.A();
                                            int A3 = t68Var.A();
                                            iArr[3] = sxc.a(sxcVar.f, A2 >> 4);
                                            iArr[2] = sxc.a(sxcVar.f, A2 & 15);
                                            iArr[1] = sxc.a(sxcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = sxc.a(sxcVar.f, A3 & 15);
                                            sxcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            lqd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (t68Var.a() >= 2) {
                                            if (!sxcVar.e) {
                                                lqd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = t68Var.A();
                                                int A5 = t68Var.A();
                                                iArr[3] = sxc.c(iArr[3], A4 >> 4);
                                                iArr[2] = sxc.c(iArr[2], A4 & 15);
                                                iArr[1] = sxc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = sxc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            lqd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (t68Var.a() >= 6) {
                                            int A6 = t68Var.A();
                                            int A7 = t68Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | t68Var.A();
                                            int A9 = t68Var.A();
                                            int A10 = t68Var.A();
                                            sxcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | t68Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            lqd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (t68Var.a() >= 4) {
                                            sxcVar.j = t68Var.H();
                                            sxcVar.k = t68Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            lqd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        dt8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            t68Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (sxcVar.f != null || !sxcVar.d || !sxcVar.e || (rect = sxcVar.i) == null || sxcVar.j == -1 || sxcVar.k == -1 || rect.width() < 2 || sxcVar.i.height() < 2) {
                            h73Var = null;
                        } else {
                            Rect rect2 = sxcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            nf1 nf1Var = new nf1();
                            t68Var.N(sxcVar.j);
                            nf1Var.k(t68Var);
                            sxcVar.b(nf1Var, true, rect2, iArr2);
                            t68Var.N(sxcVar.k);
                            nf1Var.k(t68Var);
                            sxcVar.b(nf1Var, z2, rect2, iArr2);
                            h73Var = new h73(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / sxcVar.h, 0, 0, rect2.left / sxcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / sxcVar.g, rect2.height() / sxcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = sxcVar.c;
                        if (j2 == j) {
                            long j6 = sxcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (h73Var == null) {
                            ji9Var = zu5.u(h73Var);
                        } else {
                            xu5 xu5Var = zu5.b;
                            ji9Var = ji9.e;
                        }
                        k73Var = new k73(sxcVar.b, j3, ji9Var);
                    }
                }
            } else {
                lqd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (sxcVar.f != null) {
            }
            h73Var = null;
            j2 = sxcVar.c;
            if (j2 == j) {
            }
            if (h73Var == null) {
            }
            k73Var = new k73(sxcVar.b, j3, ji9Var);
        }
        ew2Var.accept(k73Var);
    }

    @Override // wob
    public final int p() {
        return 2;
    }

    @Override // wob
    public final void reset() {
    }
}
