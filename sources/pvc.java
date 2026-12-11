// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pvc implements bnb {
    public static final w63 e;
    public final o58 a = new o58();
    public final o58 b = new o58();
    public final ovc c;
    public Inflater d;

    static {
        zt5 zt5Var = bu5.b;
        e = new w63(-9223372036854775807L, -9223372036854775807L, dh9.e);
    }

    public pvc(List list) {
        int i;
        ovc ovcVar = new ovc();
        this.c = ovcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = nkc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                ovcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = ovcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        hod.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    hod.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        ovcVar.g = Integer.parseInt(split2[0]);
                        ovcVar.h = Integer.parseInt(split2[1]);
                        ovcVar.d = true;
                    } catch (RuntimeException e3) {
                        hod.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // bnb
    public final /* synthetic */ rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // bnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(byte[] bArr, int i, int i2, anb anbVar, sv2 sv2Var) {
        w63 w63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        t63 t63Var;
        long j2;
        long j3;
        dh9 dh9Var;
        Rect rect;
        o58 o58Var = this.a;
        o58Var.L(i + i2, bArr);
        o58Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        o58 o58Var2 = this.b;
        if (nkc.R(o58Var, o58Var2, inflater)) {
            o58Var.L(o58Var2.c, o58Var2.a);
        }
        ovc ovcVar = this.c;
        long j4 = -9223372036854775807L;
        ovcVar.b = -9223372036854775807L;
        ovcVar.c = -9223372036854775807L;
        boolean z4 = false;
        ovcVar.e = false;
        ovcVar.i = null;
        ovcVar.j = -1;
        ovcVar.k = -1;
        int a = o58Var.a();
        if (a < 2 || o58Var.H() != a) {
            w63Var = e;
        } else {
            if (ovcVar.f == null) {
                hod.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (ovcVar.d) {
                int i3 = o58Var.b - 2;
                o58Var.N(o58Var.H() + i3);
                while (true) {
                    if (o58Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = o58Var.b;
                        int H = o58Var.H() * 10000;
                        int H2 = o58Var.H() + i3;
                        z = (H2 == i4 || H2 >= o58Var.c) ? z4 : true;
                        int i5 = z ? H2 : o58Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (o58Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = ovcVar.a;
                            boolean z6 = z4;
                            int A = o58Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        ovcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        ovcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (o58Var.a() >= 2) {
                                            int A2 = o58Var.A();
                                            int A3 = o58Var.A();
                                            iArr[3] = ovc.a(ovcVar.f, A2 >> 4);
                                            iArr[2] = ovc.a(ovcVar.f, A2 & 15);
                                            iArr[1] = ovc.a(ovcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = ovc.a(ovcVar.f, A3 & 15);
                                            ovcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            hod.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (o58Var.a() >= 2) {
                                            if (!ovcVar.e) {
                                                hod.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = o58Var.A();
                                                int A5 = o58Var.A();
                                                iArr[3] = ovc.c(iArr[3], A4 >> 4);
                                                iArr[2] = ovc.c(iArr[2], A4 & 15);
                                                iArr[1] = ovc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = ovc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            hod.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (o58Var.a() >= 6) {
                                            int A6 = o58Var.A();
                                            int A7 = o58Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | o58Var.A();
                                            int A9 = o58Var.A();
                                            int A10 = o58Var.A();
                                            ovcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | o58Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            hod.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (o58Var.a() >= 4) {
                                            ovcVar.j = o58Var.H();
                                            ovcVar.k = o58Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            hod.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        j10.p(A, "Unrecognized command: ", "VobsubParser");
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
                            o58Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (ovcVar.f != null || !ovcVar.d || !ovcVar.e || (rect = ovcVar.i) == null || ovcVar.j == -1 || ovcVar.k == -1 || rect.width() < 2 || ovcVar.i.height() < 2) {
                            t63Var = null;
                        } else {
                            Rect rect2 = ovcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            jf1 jf1Var = new jf1();
                            o58Var.N(ovcVar.j);
                            jf1Var.k(o58Var);
                            ovcVar.b(jf1Var, true, rect2, iArr2);
                            o58Var.N(ovcVar.k);
                            jf1Var.k(o58Var);
                            ovcVar.b(jf1Var, z2, rect2, iArr2);
                            t63Var = new t63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / ovcVar.h, 0, 0, rect2.left / ovcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / ovcVar.g, rect2.height() / ovcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = ovcVar.c;
                        if (j2 == j) {
                            long j6 = ovcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (t63Var == null) {
                            dh9Var = bu5.u(t63Var);
                        } else {
                            zt5 zt5Var = bu5.b;
                            dh9Var = dh9.e;
                        }
                        w63Var = new w63(ovcVar.b, j3, dh9Var);
                    }
                }
            } else {
                hod.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (ovcVar.f != null) {
            }
            t63Var = null;
            j2 = ovcVar.c;
            if (j2 == j) {
            }
            if (t63Var == null) {
            }
            w63Var = new w63(ovcVar.b, j3, dh9Var);
        }
        sv2Var.accept(w63Var);
    }

    @Override // bnb
    public final int s() {
        return 2;
    }

    @Override // bnb
    public final void reset() {
    }
}
