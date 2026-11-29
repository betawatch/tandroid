// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jqc implements shb {
    public static final w53 e;
    public final n08 a = new n08();
    public final n08 b = new n08();
    public final iqc c;
    public Inflater d;

    static {
        iq5 iq5Var = kq5.b;
        e = new w53(-9223372036854775807L, -9223372036854775807L, bc9.e);
    }

    public jqc(List list) {
        int i;
        iqc iqcVar = new iqc();
        this.c = iqcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ifc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                iqcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = iqcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        rid.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    rid.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        iqcVar.g = Integer.parseInt(split2[0]);
                        iqcVar.h = Integer.parseInt(split2[1]);
                        iqcVar.d = true;
                    } catch (RuntimeException e3) {
                        rid.g("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // shb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(byte[] bArr, int i, int i2, rhb rhbVar, tu2 tu2Var) {
        w53 w53Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        t53 t53Var;
        long j2;
        long j3;
        bc9 bc9Var;
        Rect rect;
        n08 n08Var = this.a;
        n08Var.L(i + i2, bArr);
        n08Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        n08 n08Var2 = this.b;
        if (ifc.R(n08Var, n08Var2, inflater)) {
            n08Var.L(n08Var2.c, n08Var2.a);
        }
        iqc iqcVar = this.c;
        long j4 = -9223372036854775807L;
        iqcVar.b = -9223372036854775807L;
        iqcVar.c = -9223372036854775807L;
        boolean z4 = false;
        iqcVar.e = false;
        iqcVar.i = null;
        iqcVar.j = -1;
        iqcVar.k = -1;
        int a = n08Var.a();
        if (a < 2 || n08Var.H() != a) {
            w53Var = e;
        } else {
            if (iqcVar.f == null) {
                rid.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (iqcVar.d) {
                int i3 = n08Var.b - 2;
                n08Var.N(n08Var.H() + i3);
                while (true) {
                    if (n08Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = n08Var.b;
                        int H = n08Var.H() * 10000;
                        int H2 = n08Var.H() + i3;
                        z = (H2 == i4 || H2 >= n08Var.c) ? z4 : true;
                        int i5 = z ? H2 : n08Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (n08Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = iqcVar.a;
                            boolean z6 = z4;
                            int A = n08Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        iqcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        iqcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (n08Var.a() >= 2) {
                                            int A2 = n08Var.A();
                                            int A3 = n08Var.A();
                                            iArr[3] = iqc.a(iqcVar.f, A2 >> 4);
                                            iArr[2] = iqc.a(iqcVar.f, A2 & 15);
                                            iArr[1] = iqc.a(iqcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = iqc.a(iqcVar.f, A3 & 15);
                                            iqcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            rid.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (n08Var.a() >= 2) {
                                            if (!iqcVar.e) {
                                                rid.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = n08Var.A();
                                                int A5 = n08Var.A();
                                                iArr[3] = iqc.c(iArr[3], A4 >> 4);
                                                iArr[2] = iqc.c(iArr[2], A4 & 15);
                                                iArr[1] = iqc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = iqc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            rid.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (n08Var.a() >= 6) {
                                            int A6 = n08Var.A();
                                            int A7 = n08Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | n08Var.A();
                                            int A9 = n08Var.A();
                                            int A10 = n08Var.A();
                                            iqcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | n08Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            rid.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (n08Var.a() >= 4) {
                                            iqcVar.j = n08Var.H();
                                            iqcVar.k = n08Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            rid.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        b10.p(A, "Unrecognized command: ", "VobsubParser");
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
                            n08Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (iqcVar.f != null || !iqcVar.d || !iqcVar.e || (rect = iqcVar.i) == null || iqcVar.j == -1 || iqcVar.k == -1 || rect.width() < 2 || iqcVar.i.height() < 2) {
                            t53Var = null;
                        } else {
                            Rect rect2 = iqcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ze1 ze1Var = new ze1();
                            n08Var.N(iqcVar.j);
                            ze1Var.k(n08Var);
                            iqcVar.b(ze1Var, true, rect2, iArr2);
                            n08Var.N(iqcVar.k);
                            ze1Var.k(n08Var);
                            iqcVar.b(ze1Var, z2, rect2, iArr2);
                            t53Var = new t53(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / iqcVar.h, 0, 0, rect2.left / iqcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / iqcVar.g, rect2.height() / iqcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = iqcVar.c;
                        if (j2 == j) {
                            long j6 = iqcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (t53Var == null) {
                            bc9Var = kq5.u(t53Var);
                        } else {
                            iq5 iq5Var = kq5.b;
                            bc9Var = bc9.e;
                        }
                        w53Var = new w53(iqcVar.b, j3, bc9Var);
                    }
                }
            } else {
                rid.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (iqcVar.f != null) {
            }
            t53Var = null;
            j2 = iqcVar.c;
            if (j2 == j) {
            }
            if (t53Var == null) {
            }
            w53Var = new w53(iqcVar.b, j3, bc9Var);
        }
        tu2Var.accept(w53Var);
    }

    @Override // shb
    public final int V() {
        return 2;
    }

    @Override // shb
    public final /* synthetic */ ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    @Override // shb
    public final void reset() {
    }
}
