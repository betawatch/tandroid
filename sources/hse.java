// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hse implements nxb {
    public static final h93 e;
    public final td8 a = new td8();
    public final td8 b = new td8();
    public final gse c;
    public Inflater d;

    static {
        uv4 uv4Var = r06.b;
        e = new h93(-9223372036854775807L, -9223372036854775807L, up9.e);
    }

    public hse(List list) {
        int i;
        gse gseVar = new gse();
        this.c = gseVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ufe.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                gseVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = gseVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        flf.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    flf.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        gseVar.g = Integer.parseInt(split2[0]);
                        gseVar.h = Integer.parseInt(split2[1]);
                        gseVar.d = true;
                    } catch (RuntimeException e3) {
                        flf.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // nxb
    public final /* synthetic */ dxb p(int i, int i2, byte[] bArr) {
        return uwb.d(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // nxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(byte[] bArr, int i, int i2, mxb mxbVar, ey2 ey2Var) {
        h93 h93Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        e93 e93Var;
        long j2;
        long j3;
        up9 up9Var;
        Rect rect;
        td8 td8Var = this.a;
        td8Var.L(i + i2, bArr);
        td8Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        td8 td8Var2 = this.b;
        if (ufe.V(td8Var, td8Var2, inflater)) {
            td8Var.L(td8Var2.c, td8Var2.a);
        }
        gse gseVar = this.c;
        long j4 = -9223372036854775807L;
        gseVar.b = -9223372036854775807L;
        gseVar.c = -9223372036854775807L;
        boolean z4 = false;
        gseVar.e = false;
        gseVar.i = null;
        gseVar.j = -1;
        gseVar.k = -1;
        int a = td8Var.a();
        if (a < 2 || td8Var.H() != a) {
            h93Var = e;
        } else {
            if (gseVar.f == null) {
                flf.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (gseVar.d) {
                int i3 = td8Var.b - 2;
                td8Var.N(td8Var.H() + i3);
                while (true) {
                    if (td8Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = td8Var.b;
                        int H = td8Var.H() * 10000;
                        int H2 = td8Var.H() + i3;
                        z = (H2 == i4 || H2 >= td8Var.c) ? z4 : true;
                        int i5 = z ? H2 : td8Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (td8Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = gseVar.a;
                            boolean z6 = z4;
                            int A = td8Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        gseVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        gseVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (td8Var.a() >= 2) {
                                            int A2 = td8Var.A();
                                            int A3 = td8Var.A();
                                            iArr[3] = gse.a(gseVar.f, A2 >> 4);
                                            iArr[2] = gse.a(gseVar.f, A2 & 15);
                                            iArr[1] = gse.a(gseVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = gse.a(gseVar.f, A3 & 15);
                                            gseVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            flf.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (td8Var.a() >= 2) {
                                            if (!gseVar.e) {
                                                flf.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = td8Var.A();
                                                int A5 = td8Var.A();
                                                iArr[3] = gse.c(iArr[3], A4 >> 4);
                                                iArr[2] = gse.c(iArr[2], A4 & 15);
                                                iArr[1] = gse.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = gse.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            flf.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (td8Var.a() >= 6) {
                                            int A6 = td8Var.A();
                                            int A7 = td8Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | td8Var.A();
                                            int A9 = td8Var.A();
                                            int A10 = td8Var.A();
                                            gseVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | td8Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            flf.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (td8Var.a() >= 4) {
                                            gseVar.j = td8Var.H();
                                            gseVar.k = td8Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            flf.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        g09.q(A, "Unrecognized command: ", "VobsubParser");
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
                            td8Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (gseVar.f != null || !gseVar.d || !gseVar.e || (rect = gseVar.i) == null || gseVar.j == -1 || gseVar.k == -1 || rect.width() < 2 || gseVar.i.height() < 2) {
                            e93Var = null;
                        } else {
                            Rect rect2 = gseVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            wg1 wg1Var = new wg1();
                            td8Var.N(gseVar.j);
                            wg1Var.k(td8Var);
                            gseVar.b(wg1Var, true, rect2, iArr2);
                            td8Var.N(gseVar.k);
                            wg1Var.k(td8Var);
                            gseVar.b(wg1Var, z2, rect2, iArr2);
                            e93Var = new e93(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / gseVar.h, 0, 0, rect2.left / gseVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / gseVar.g, rect2.height() / gseVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = gseVar.c;
                        if (j2 == j) {
                            long j6 = gseVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (e93Var == null) {
                            up9Var = r06.u(e93Var);
                        } else {
                            uv4 uv4Var = r06.b;
                            up9Var = up9.e;
                        }
                        h93Var = new h93(gseVar.b, j3, up9Var);
                    }
                }
            } else {
                flf.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (gseVar.f != null) {
            }
            e93Var = null;
            j2 = gseVar.c;
            if (j2 == j) {
            }
            if (e93Var == null) {
            }
            h93Var = new h93(gseVar.b, j3, up9Var);
        }
        ey2Var.accept(h93Var);
    }

    @Override // nxb
    public final int w() {
        return 2;
    }

    @Override // nxb
    public final void reset() {
    }
}
