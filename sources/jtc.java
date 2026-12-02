// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jtc implements okb {
    public static final o63 e;
    public final d38 a = new d38();
    public final d38 b = new d38();
    public final itc c;
    public Inflater d;

    static {
        hs5 hs5Var = js5.b;
        e = new o63(-9223372036854775807L, -9223372036854775807L, te9.e);
    }

    public jtc(List list) {
        int i;
        itc itcVar = new itc();
        this.c = itcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = hic.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                itcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = itcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        bmd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    bmd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        itcVar.g = Integer.parseInt(split2[0]);
                        itcVar.h = Integer.parseInt(split2[1]);
                        itcVar.d = true;
                    } catch (RuntimeException e3) {
                        bmd.g("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // okb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, kv2 kv2Var) {
        o63 o63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        l63 l63Var;
        long j2;
        long j3;
        te9 te9Var;
        Rect rect;
        d38 d38Var = this.a;
        d38Var.L(i + i2, bArr);
        d38Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        d38 d38Var2 = this.b;
        if (hic.R(d38Var, d38Var2, inflater)) {
            d38Var.L(d38Var2.c, d38Var2.a);
        }
        itc itcVar = this.c;
        long j4 = -9223372036854775807L;
        itcVar.b = -9223372036854775807L;
        itcVar.c = -9223372036854775807L;
        boolean z4 = false;
        itcVar.e = false;
        itcVar.i = null;
        itcVar.j = -1;
        itcVar.k = -1;
        int a = d38Var.a();
        if (a < 2 || d38Var.H() != a) {
            o63Var = e;
        } else {
            if (itcVar.f == null) {
                bmd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (itcVar.d) {
                int i3 = d38Var.b - 2;
                d38Var.N(d38Var.H() + i3);
                while (true) {
                    if (d38Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = d38Var.b;
                        int H = d38Var.H() * 10000;
                        int H2 = d38Var.H() + i3;
                        z = (H2 == i4 || H2 >= d38Var.c) ? z4 : true;
                        int i5 = z ? H2 : d38Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (d38Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = itcVar.a;
                            boolean z6 = z4;
                            int A = d38Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        itcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        itcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (d38Var.a() >= 2) {
                                            int A2 = d38Var.A();
                                            int A3 = d38Var.A();
                                            iArr[3] = itc.a(itcVar.f, A2 >> 4);
                                            iArr[2] = itc.a(itcVar.f, A2 & 15);
                                            iArr[1] = itc.a(itcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = itc.a(itcVar.f, A3 & 15);
                                            itcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            bmd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (d38Var.a() >= 2) {
                                            if (!itcVar.e) {
                                                bmd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = d38Var.A();
                                                int A5 = d38Var.A();
                                                iArr[3] = itc.c(iArr[3], A4 >> 4);
                                                iArr[2] = itc.c(iArr[2], A4 & 15);
                                                iArr[1] = itc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = itc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            bmd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (d38Var.a() >= 6) {
                                            int A6 = d38Var.A();
                                            int A7 = d38Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | d38Var.A();
                                            int A9 = d38Var.A();
                                            int A10 = d38Var.A();
                                            itcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | d38Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            bmd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (d38Var.a() >= 4) {
                                            itcVar.j = d38Var.H();
                                            itcVar.k = d38Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            bmd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        z00.p(A, "Unrecognized command: ", "VobsubParser");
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
                            d38Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (itcVar.f != null || !itcVar.d || !itcVar.e || (rect = itcVar.i) == null || itcVar.j == -1 || itcVar.k == -1 || rect.width() < 2 || itcVar.i.height() < 2) {
                            l63Var = null;
                        } else {
                            Rect rect2 = itcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ze1 ze1Var = new ze1();
                            d38Var.N(itcVar.j);
                            ze1Var.k(d38Var);
                            itcVar.b(ze1Var, true, rect2, iArr2);
                            d38Var.N(itcVar.k);
                            ze1Var.k(d38Var);
                            itcVar.b(ze1Var, z2, rect2, iArr2);
                            l63Var = new l63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / itcVar.h, 0, 0, rect2.left / itcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / itcVar.g, rect2.height() / itcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = itcVar.c;
                        if (j2 == j) {
                            long j6 = itcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (l63Var == null) {
                            te9Var = js5.u(l63Var);
                        } else {
                            hs5 hs5Var = js5.b;
                            te9Var = te9.e;
                        }
                        o63Var = new o63(itcVar.b, j3, te9Var);
                    }
                }
            } else {
                bmd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (itcVar.f != null) {
            }
            l63Var = null;
            j2 = itcVar.c;
            if (j2 == j) {
            }
            if (l63Var == null) {
            }
            o63Var = new o63(itcVar.b, j3, te9Var);
        }
        kv2Var.accept(o63Var);
    }

    @Override // okb
    public final int K() {
        return 2;
    }

    @Override // okb
    public final /* synthetic */ ekb s(int i, int i2, byte[] bArr) {
        return dn9.c(this, bArr, i2);
    }

    @Override // okb
    public final void reset() {
    }
}
