// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class osc implements vjb {
    public static final v53 e;
    public final n28 a = new n28();
    public final n28 b = new n28();
    public final nsc c;
    public Inflater d;

    static {
        mr5 mr5Var = or5.b;
        e = new v53(-9223372036854775807L, -9223372036854775807L, de9.e);
    }

    public osc(List list) {
        int i;
        nsc nscVar = new nsc();
        this.c = nscVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = mhc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                nscVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = nscVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        bld.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    bld.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        nscVar.g = Integer.parseInt(split2[0]);
                        nscVar.h = Integer.parseInt(split2[1]);
                        nscVar.d = true;
                    } catch (RuntimeException e3) {
                        bld.g("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // vjb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(byte[] bArr, int i, int i2, ujb ujbVar, ru2 ru2Var) {
        v53 v53Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        s53 s53Var;
        long j2;
        long j3;
        de9 de9Var;
        Rect rect;
        n28 n28Var = this.a;
        n28Var.L(i + i2, bArr);
        n28Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        n28 n28Var2 = this.b;
        if (mhc.R(n28Var, n28Var2, inflater)) {
            n28Var.L(n28Var2.c, n28Var2.a);
        }
        nsc nscVar = this.c;
        long j4 = -9223372036854775807L;
        nscVar.b = -9223372036854775807L;
        nscVar.c = -9223372036854775807L;
        boolean z4 = false;
        nscVar.e = false;
        nscVar.i = null;
        nscVar.j = -1;
        nscVar.k = -1;
        int a = n28Var.a();
        if (a < 2 || n28Var.H() != a) {
            v53Var = e;
        } else {
            if (nscVar.f == null) {
                bld.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (nscVar.d) {
                int i3 = n28Var.b - 2;
                n28Var.N(n28Var.H() + i3);
                while (true) {
                    if (n28Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = n28Var.b;
                        int H = n28Var.H() * 10000;
                        int H2 = n28Var.H() + i3;
                        z = (H2 == i4 || H2 >= n28Var.c) ? z4 : true;
                        int i5 = z ? H2 : n28Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (n28Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = nscVar.a;
                            boolean z6 = z4;
                            int A = n28Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        nscVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        nscVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (n28Var.a() >= 2) {
                                            int A2 = n28Var.A();
                                            int A3 = n28Var.A();
                                            iArr[3] = nsc.a(nscVar.f, A2 >> 4);
                                            iArr[2] = nsc.a(nscVar.f, A2 & 15);
                                            iArr[1] = nsc.a(nscVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = nsc.a(nscVar.f, A3 & 15);
                                            nscVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            bld.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (n28Var.a() >= 2) {
                                            if (!nscVar.e) {
                                                bld.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = n28Var.A();
                                                int A5 = n28Var.A();
                                                iArr[3] = nsc.c(iArr[3], A4 >> 4);
                                                iArr[2] = nsc.c(iArr[2], A4 & 15);
                                                iArr[1] = nsc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = nsc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            bld.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (n28Var.a() >= 6) {
                                            int A6 = n28Var.A();
                                            int A7 = n28Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | n28Var.A();
                                            int A9 = n28Var.A();
                                            int A10 = n28Var.A();
                                            nscVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | n28Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            bld.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (n28Var.a() >= 4) {
                                            nscVar.j = n28Var.H();
                                            nscVar.k = n28Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            bld.f("VobsubParser", "Incomplete offsets command");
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
                            n28Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (nscVar.f != null || !nscVar.d || !nscVar.e || (rect = nscVar.i) == null || nscVar.j == -1 || nscVar.k == -1 || rect.width() < 2 || nscVar.i.height() < 2) {
                            s53Var = null;
                        } else {
                            Rect rect2 = nscVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ne1 ne1Var = new ne1();
                            n28Var.N(nscVar.j);
                            ne1Var.k(n28Var);
                            nscVar.b(ne1Var, true, rect2, iArr2);
                            n28Var.N(nscVar.k);
                            ne1Var.k(n28Var);
                            nscVar.b(ne1Var, z2, rect2, iArr2);
                            s53Var = new s53(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / nscVar.h, 0, 0, rect2.left / nscVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / nscVar.g, rect2.height() / nscVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = nscVar.c;
                        if (j2 == j) {
                            long j6 = nscVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (s53Var == null) {
                            de9Var = or5.u(s53Var);
                        } else {
                            mr5 mr5Var = or5.b;
                            de9Var = de9.e;
                        }
                        v53Var = new v53(nscVar.b, j3, de9Var);
                    }
                }
            } else {
                bld.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (nscVar.f != null) {
            }
            s53Var = null;
            j2 = nscVar.c;
            if (j2 == j) {
            }
            if (s53Var == null) {
            }
            v53Var = new v53(nscVar.b, j3, de9Var);
        }
        ru2Var.accept(v53Var);
    }

    @Override // vjb
    public final int L() {
        return 2;
    }

    @Override // vjb
    public final /* synthetic */ ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
    }

    @Override // vjb
    public final void reset() {
    }
}
