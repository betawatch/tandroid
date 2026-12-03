// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jtc implements okb {
    public static final p63 e;
    public final d38 a = new d38();
    public final d38 b = new d38();
    public final itc c;
    public Inflater d;

    static {
        is5 is5Var = ks5.b;
        e = new p63(-9223372036854775807L, -9223372036854775807L, te9.e);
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
                        amd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    amd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        itcVar.g = Integer.parseInt(split2[0]);
                        itcVar.h = Integer.parseInt(split2[1]);
                        itcVar.d = true;
                    } catch (RuntimeException e3) {
                        amd.g("VobsubParser", "Parsing IDX failed", e3);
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
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, lv2 lv2Var) {
        p63 p63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        m63 m63Var;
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
            p63Var = e;
        } else {
            if (itcVar.f == null) {
                amd.f("VobsubParser", "Skipping SPU (no palette)");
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
                                            amd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (d38Var.a() >= 2) {
                                            if (!itcVar.e) {
                                                amd.f("VobsubParser", "Ignoring alpha command before color command");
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
                                            amd.f("VobsubParser", "Incomplete alpha command");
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
                                            amd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (d38Var.a() >= 4) {
                                            itcVar.j = d38Var.H();
                                            itcVar.k = d38Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            amd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        a10.p(A, "Unrecognized command: ", "VobsubParser");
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
                            m63Var = null;
                        } else {
                            Rect rect2 = itcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            af1 af1Var = new af1();
                            d38Var.N(itcVar.j);
                            af1Var.k(d38Var);
                            itcVar.b(af1Var, true, rect2, iArr2);
                            d38Var.N(itcVar.k);
                            af1Var.k(d38Var);
                            itcVar.b(af1Var, z2, rect2, iArr2);
                            m63Var = new m63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / itcVar.h, 0, 0, rect2.left / itcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / itcVar.g, rect2.height() / itcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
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
                        if (m63Var == null) {
                            te9Var = ks5.u(m63Var);
                        } else {
                            is5 is5Var = ks5.b;
                            te9Var = te9.e;
                        }
                        p63Var = new p63(itcVar.b, j3, te9Var);
                    }
                }
            } else {
                amd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (itcVar.f != null) {
            }
            m63Var = null;
            j2 = itcVar.c;
            if (j2 == j) {
            }
            if (m63Var == null) {
            }
            p63Var = new p63(itcVar.b, j3, te9Var);
        }
        lv2Var.accept(p63Var);
    }

    @Override // okb
    public final int K() {
        return 2;
    }

    @Override // okb
    public final /* synthetic */ ekb s(int i, int i2, byte[] bArr) {
        return ep9.c(this, bArr, i2);
    }

    @Override // okb
    public final void reset() {
    }
}
