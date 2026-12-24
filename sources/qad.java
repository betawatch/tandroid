// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qad implements azb {
    public static final r93 e;
    public final ye8 a = new ye8();
    public final ye8 b = new ye8();
    public final pad c;
    public Inflater d;

    static {
        bw4 bw4Var = b16.b;
        e = new r93(-9223372036854775807L, -9223372036854775807L, zq9.e);
    }

    public qad(List list) {
        int i;
        pad padVar = new pad();
        this.c = padVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ayc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                padVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = padVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        j3e.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    j3e.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        padVar.g = Integer.parseInt(split2[0]);
                        padVar.h = Integer.parseInt(split2[1]);
                        padVar.d = true;
                    } catch (RuntimeException e3) {
                        j3e.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // azb
    public final /* synthetic */ pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // azb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(byte[] bArr, int i, int i2, zyb zybVar, ny2 ny2Var) {
        r93 r93Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        o93 o93Var;
        long j2;
        long j3;
        zq9 zq9Var;
        Rect rect;
        ye8 ye8Var = this.a;
        ye8Var.L(i + i2, bArr);
        ye8Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        ye8 ye8Var2 = this.b;
        if (ayc.V(ye8Var, ye8Var2, inflater)) {
            ye8Var.L(ye8Var2.c, ye8Var2.a);
        }
        pad padVar = this.c;
        long j4 = -9223372036854775807L;
        padVar.b = -9223372036854775807L;
        padVar.c = -9223372036854775807L;
        boolean z4 = false;
        padVar.e = false;
        padVar.i = null;
        padVar.j = -1;
        padVar.k = -1;
        int a = ye8Var.a();
        if (a < 2 || ye8Var.H() != a) {
            r93Var = e;
        } else {
            if (padVar.f == null) {
                j3e.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (padVar.d) {
                int i3 = ye8Var.b - 2;
                ye8Var.N(ye8Var.H() + i3);
                while (true) {
                    if (ye8Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = ye8Var.b;
                        int H = ye8Var.H() * 10000;
                        int H2 = ye8Var.H() + i3;
                        z = (H2 == i4 || H2 >= ye8Var.c) ? z4 : true;
                        int i5 = z ? H2 : ye8Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (ye8Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = padVar.a;
                            boolean z6 = z4;
                            int A = ye8Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        padVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        padVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (ye8Var.a() >= 2) {
                                            int A2 = ye8Var.A();
                                            int A3 = ye8Var.A();
                                            iArr[3] = pad.a(padVar.f, A2 >> 4);
                                            iArr[2] = pad.a(padVar.f, A2 & 15);
                                            iArr[1] = pad.a(padVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = pad.a(padVar.f, A3 & 15);
                                            padVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            j3e.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (ye8Var.a() >= 2) {
                                            if (!padVar.e) {
                                                j3e.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = ye8Var.A();
                                                int A5 = ye8Var.A();
                                                iArr[3] = pad.c(iArr[3], A4 >> 4);
                                                iArr[2] = pad.c(iArr[2], A4 & 15);
                                                iArr[1] = pad.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = pad.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            j3e.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (ye8Var.a() >= 6) {
                                            int A6 = ye8Var.A();
                                            int A7 = ye8Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | ye8Var.A();
                                            int A9 = ye8Var.A();
                                            int A10 = ye8Var.A();
                                            padVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | ye8Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            j3e.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (ye8Var.a() >= 4) {
                                            padVar.j = ye8Var.H();
                                            padVar.k = ye8Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            j3e.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        j19.q(A, "Unrecognized command: ", "VobsubParser");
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
                            ye8Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (padVar.f != null || !padVar.d || !padVar.e || (rect = padVar.i) == null || padVar.j == -1 || padVar.k == -1 || rect.width() < 2 || padVar.i.height() < 2) {
                            o93Var = null;
                        } else {
                            Rect rect2 = padVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            dh1 dh1Var = new dh1();
                            ye8Var.N(padVar.j);
                            dh1Var.k(ye8Var);
                            padVar.b(dh1Var, true, rect2, iArr2);
                            ye8Var.N(padVar.k);
                            dh1Var.k(ye8Var);
                            padVar.b(dh1Var, z2, rect2, iArr2);
                            o93Var = new o93(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / padVar.h, 0, 0, rect2.left / padVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / padVar.g, rect2.height() / padVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = padVar.c;
                        if (j2 == j) {
                            long j6 = padVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (o93Var == null) {
                            zq9Var = b16.u(o93Var);
                        } else {
                            bw4 bw4Var = b16.b;
                            zq9Var = zq9.e;
                        }
                        r93Var = new r93(padVar.b, j3, zq9Var);
                    }
                }
            } else {
                j3e.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (padVar.f != null) {
            }
            o93Var = null;
            j2 = padVar.c;
            if (j2 == j) {
            }
            if (o93Var == null) {
            }
            r93Var = new r93(padVar.b, j3, zq9Var);
        }
        ny2Var.accept(r93Var);
    }

    @Override // azb
    public final int t() {
        return 2;
    }

    @Override // azb
    public final void reset() {
    }
}
