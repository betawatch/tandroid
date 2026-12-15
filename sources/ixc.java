// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ixc implements mob {
    public static final k73 e;
    public final p68 a = new p68();
    public final p68 b = new p68();
    public final hxc c;
    public Inflater d;

    static {
        uu5 uu5Var = wu5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, fi9.e);
    }

    public ixc(List list) {
        int i;
        hxc hxcVar = new hxc();
        this.c = hxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = gmc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                hxcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = hxcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        zpd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    zpd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        hxcVar.g = Integer.parseInt(split2[0]);
                        hxcVar.h = Integer.parseInt(split2[1]);
                        hxcVar.d = true;
                    } catch (RuntimeException e3) {
                        zpd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // mob
    public final /* synthetic */ cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // mob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, lob lobVar, ew2 ew2Var) {
        k73 k73Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        h73 h73Var;
        long j2;
        long j3;
        fi9 fi9Var;
        Rect rect;
        p68 p68Var = this.a;
        p68Var.L(i + i2, bArr);
        p68Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        p68 p68Var2 = this.b;
        if (gmc.R(p68Var, p68Var2, inflater)) {
            p68Var.L(p68Var2.c, p68Var2.a);
        }
        hxc hxcVar = this.c;
        long j4 = -9223372036854775807L;
        hxcVar.b = -9223372036854775807L;
        hxcVar.c = -9223372036854775807L;
        boolean z4 = false;
        hxcVar.e = false;
        hxcVar.i = null;
        hxcVar.j = -1;
        hxcVar.k = -1;
        int a = p68Var.a();
        if (a < 2 || p68Var.H() != a) {
            k73Var = e;
        } else {
            if (hxcVar.f == null) {
                zpd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (hxcVar.d) {
                int i3 = p68Var.b - 2;
                p68Var.N(p68Var.H() + i3);
                while (true) {
                    if (p68Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = p68Var.b;
                        int H = p68Var.H() * 10000;
                        int H2 = p68Var.H() + i3;
                        z = (H2 == i4 || H2 >= p68Var.c) ? z4 : true;
                        int i5 = z ? H2 : p68Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (p68Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = hxcVar.a;
                            boolean z6 = z4;
                            int A = p68Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        hxcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        hxcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (p68Var.a() >= 2) {
                                            int A2 = p68Var.A();
                                            int A3 = p68Var.A();
                                            iArr[3] = hxc.a(hxcVar.f, A2 >> 4);
                                            iArr[2] = hxc.a(hxcVar.f, A2 & 15);
                                            iArr[1] = hxc.a(hxcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = hxc.a(hxcVar.f, A3 & 15);
                                            hxcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            zpd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (p68Var.a() >= 2) {
                                            if (!hxcVar.e) {
                                                zpd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = p68Var.A();
                                                int A5 = p68Var.A();
                                                iArr[3] = hxc.c(iArr[3], A4 >> 4);
                                                iArr[2] = hxc.c(iArr[2], A4 & 15);
                                                iArr[1] = hxc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = hxc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            zpd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (p68Var.a() >= 6) {
                                            int A6 = p68Var.A();
                                            int A7 = p68Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | p68Var.A();
                                            int A9 = p68Var.A();
                                            int A10 = p68Var.A();
                                            hxcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | p68Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            zpd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (p68Var.a() >= 4) {
                                            hxcVar.j = p68Var.H();
                                            hxcVar.k = p68Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            zpd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        zs8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            p68Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (hxcVar.f != null || !hxcVar.d || !hxcVar.e || (rect = hxcVar.i) == null || hxcVar.j == -1 || hxcVar.k == -1 || rect.width() < 2 || hxcVar.i.height() < 2) {
                            h73Var = null;
                        } else {
                            Rect rect2 = hxcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            nf1 nf1Var = new nf1();
                            p68Var.N(hxcVar.j);
                            nf1Var.k(p68Var);
                            hxcVar.b(nf1Var, true, rect2, iArr2);
                            p68Var.N(hxcVar.k);
                            nf1Var.k(p68Var);
                            hxcVar.b(nf1Var, z2, rect2, iArr2);
                            h73Var = new h73(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / hxcVar.h, 0, 0, rect2.left / hxcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / hxcVar.g, rect2.height() / hxcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = hxcVar.c;
                        if (j2 == j) {
                            long j6 = hxcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (h73Var == null) {
                            fi9Var = wu5.u(h73Var);
                        } else {
                            uu5 uu5Var = wu5.b;
                            fi9Var = fi9.e;
                        }
                        k73Var = new k73(hxcVar.b, j3, fi9Var);
                    }
                }
            } else {
                zpd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (hxcVar.f != null) {
            }
            h73Var = null;
            j2 = hxcVar.c;
            if (j2 == j) {
            }
            if (h73Var == null) {
            }
            k73Var = new k73(hxcVar.b, j3, fi9Var);
        }
        ew2Var.accept(k73Var);
    }

    @Override // mob
    public final int p() {
        return 2;
    }

    @Override // mob
    public final void reset() {
    }
}
