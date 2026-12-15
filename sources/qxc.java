// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qxc implements tob {
    public static final k73 e;
    public final s68 a = new s68();
    public final s68 b = new s68();
    public final pxc c;
    public Inflater d;

    static {
        wu5 wu5Var = yu5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, ii9.e);
    }

    public qxc(List list) {
        int i;
        pxc pxcVar = new pxc();
        this.c = pxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = nmc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                pxcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = pxcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        jqd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    jqd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        pxcVar.g = Integer.parseInt(split2[0]);
                        pxcVar.h = Integer.parseInt(split2[1]);
                        pxcVar.d = true;
                    } catch (RuntimeException e3) {
                        jqd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // tob
    public final /* synthetic */ job j(int i, int i2, byte[] bArr) {
        return ps9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // tob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, sob sobVar, ew2 ew2Var) {
        k73 k73Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        h73 h73Var;
        long j2;
        long j3;
        ii9 ii9Var;
        Rect rect;
        s68 s68Var = this.a;
        s68Var.L(i + i2, bArr);
        s68Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        s68 s68Var2 = this.b;
        if (nmc.R(s68Var, s68Var2, inflater)) {
            s68Var.L(s68Var2.c, s68Var2.a);
        }
        pxc pxcVar = this.c;
        long j4 = -9223372036854775807L;
        pxcVar.b = -9223372036854775807L;
        pxcVar.c = -9223372036854775807L;
        boolean z4 = false;
        pxcVar.e = false;
        pxcVar.i = null;
        pxcVar.j = -1;
        pxcVar.k = -1;
        int a = s68Var.a();
        if (a < 2 || s68Var.H() != a) {
            k73Var = e;
        } else {
            if (pxcVar.f == null) {
                jqd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (pxcVar.d) {
                int i3 = s68Var.b - 2;
                s68Var.N(s68Var.H() + i3);
                while (true) {
                    if (s68Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = s68Var.b;
                        int H = s68Var.H() * 10000;
                        int H2 = s68Var.H() + i3;
                        z = (H2 == i4 || H2 >= s68Var.c) ? z4 : true;
                        int i5 = z ? H2 : s68Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (s68Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = pxcVar.a;
                            boolean z6 = z4;
                            int A = s68Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        pxcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        pxcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (s68Var.a() >= 2) {
                                            int A2 = s68Var.A();
                                            int A3 = s68Var.A();
                                            iArr[3] = pxc.a(pxcVar.f, A2 >> 4);
                                            iArr[2] = pxc.a(pxcVar.f, A2 & 15);
                                            iArr[1] = pxc.a(pxcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = pxc.a(pxcVar.f, A3 & 15);
                                            pxcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            jqd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (s68Var.a() >= 2) {
                                            if (!pxcVar.e) {
                                                jqd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = s68Var.A();
                                                int A5 = s68Var.A();
                                                iArr[3] = pxc.c(iArr[3], A4 >> 4);
                                                iArr[2] = pxc.c(iArr[2], A4 & 15);
                                                iArr[1] = pxc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = pxc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            jqd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (s68Var.a() >= 6) {
                                            int A6 = s68Var.A();
                                            int A7 = s68Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | s68Var.A();
                                            int A9 = s68Var.A();
                                            int A10 = s68Var.A();
                                            pxcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | s68Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            jqd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (s68Var.a() >= 4) {
                                            pxcVar.j = s68Var.H();
                                            pxcVar.k = s68Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            jqd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        ct8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            s68Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (pxcVar.f != null || !pxcVar.d || !pxcVar.e || (rect = pxcVar.i) == null || pxcVar.j == -1 || pxcVar.k == -1 || rect.width() < 2 || pxcVar.i.height() < 2) {
                            h73Var = null;
                        } else {
                            Rect rect2 = pxcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            nf1 nf1Var = new nf1();
                            s68Var.N(pxcVar.j);
                            nf1Var.k(s68Var);
                            pxcVar.b(nf1Var, true, rect2, iArr2);
                            s68Var.N(pxcVar.k);
                            nf1Var.k(s68Var);
                            pxcVar.b(nf1Var, z2, rect2, iArr2);
                            h73Var = new h73(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / pxcVar.h, 0, 0, rect2.left / pxcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / pxcVar.g, rect2.height() / pxcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = pxcVar.c;
                        if (j2 == j) {
                            long j6 = pxcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (h73Var == null) {
                            ii9Var = yu5.u(h73Var);
                        } else {
                            wu5 wu5Var = yu5.b;
                            ii9Var = ii9.e;
                        }
                        k73Var = new k73(pxcVar.b, j3, ii9Var);
                    }
                }
            } else {
                jqd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (pxcVar.f != null) {
            }
            h73Var = null;
            j2 = pxcVar.c;
            if (j2 == j) {
            }
            if (h73Var == null) {
            }
            k73Var = new k73(pxcVar.b, j3, ii9Var);
        }
        ew2Var.accept(k73Var);
    }

    @Override // tob
    public final int p() {
        return 2;
    }

    @Override // tob
    public final void reset() {
    }
}
