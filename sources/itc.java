// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class itc implements nkb {
    public static final o63 e;
    public final c38 a = new c38();
    public final c38 b = new c38();
    public final htc c;
    public Inflater d;

    static {
        gs5 gs5Var = is5.b;
        e = new o63(-9223372036854775807L, -9223372036854775807L, se9.e);
    }

    public itc(List list) {
        int i;
        htc htcVar = new htc();
        this.c = htcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = gic.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                htcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = htcVar.f;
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
                        htcVar.g = Integer.parseInt(split2[0]);
                        htcVar.h = Integer.parseInt(split2[1]);
                        htcVar.d = true;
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
    @Override // nkb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        o63 o63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        l63 l63Var;
        long j2;
        long j3;
        se9 se9Var;
        Rect rect;
        c38 c38Var = this.a;
        c38Var.L(i + i2, bArr);
        c38Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        c38 c38Var2 = this.b;
        if (gic.R(c38Var, c38Var2, inflater)) {
            c38Var.L(c38Var2.c, c38Var2.a);
        }
        htc htcVar = this.c;
        long j4 = -9223372036854775807L;
        htcVar.b = -9223372036854775807L;
        htcVar.c = -9223372036854775807L;
        boolean z4 = false;
        htcVar.e = false;
        htcVar.i = null;
        htcVar.j = -1;
        htcVar.k = -1;
        int a = c38Var.a();
        if (a < 2 || c38Var.H() != a) {
            o63Var = e;
        } else {
            if (htcVar.f == null) {
                amd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (htcVar.d) {
                int i3 = c38Var.b - 2;
                c38Var.N(c38Var.H() + i3);
                while (true) {
                    if (c38Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = c38Var.b;
                        int H = c38Var.H() * 10000;
                        int H2 = c38Var.H() + i3;
                        z = (H2 == i4 || H2 >= c38Var.c) ? z4 : true;
                        int i5 = z ? H2 : c38Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (c38Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = htcVar.a;
                            boolean z6 = z4;
                            int A = c38Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        htcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        htcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (c38Var.a() >= 2) {
                                            int A2 = c38Var.A();
                                            int A3 = c38Var.A();
                                            iArr[3] = htc.a(htcVar.f, A2 >> 4);
                                            iArr[2] = htc.a(htcVar.f, A2 & 15);
                                            iArr[1] = htc.a(htcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = htc.a(htcVar.f, A3 & 15);
                                            htcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            amd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (c38Var.a() >= 2) {
                                            if (!htcVar.e) {
                                                amd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = c38Var.A();
                                                int A5 = c38Var.A();
                                                iArr[3] = htc.c(iArr[3], A4 >> 4);
                                                iArr[2] = htc.c(iArr[2], A4 & 15);
                                                iArr[1] = htc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = htc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            amd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (c38Var.a() >= 6) {
                                            int A6 = c38Var.A();
                                            int A7 = c38Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | c38Var.A();
                                            int A9 = c38Var.A();
                                            int A10 = c38Var.A();
                                            htcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | c38Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            amd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (c38Var.a() >= 4) {
                                            htcVar.j = c38Var.H();
                                            htcVar.k = c38Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            amd.f("VobsubParser", "Incomplete offsets command");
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
                            c38Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (htcVar.f != null || !htcVar.d || !htcVar.e || (rect = htcVar.i) == null || htcVar.j == -1 || htcVar.k == -1 || rect.width() < 2 || htcVar.i.height() < 2) {
                            l63Var = null;
                        } else {
                            Rect rect2 = htcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ze1 ze1Var = new ze1();
                            c38Var.N(htcVar.j);
                            ze1Var.k(c38Var);
                            htcVar.b(ze1Var, true, rect2, iArr2);
                            c38Var.N(htcVar.k);
                            ze1Var.k(c38Var);
                            htcVar.b(ze1Var, z2, rect2, iArr2);
                            l63Var = new l63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / htcVar.h, 0, 0, rect2.left / htcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / htcVar.g, rect2.height() / htcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = htcVar.c;
                        if (j2 == j) {
                            long j6 = htcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (l63Var == null) {
                            se9Var = is5.u(l63Var);
                        } else {
                            gs5 gs5Var = is5.b;
                            se9Var = se9.e;
                        }
                        o63Var = new o63(htcVar.b, j3, se9Var);
                    }
                }
            } else {
                amd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (htcVar.f != null) {
            }
            l63Var = null;
            j2 = htcVar.c;
            if (j2 == j) {
            }
            if (l63Var == null) {
            }
            o63Var = new o63(htcVar.b, j3, se9Var);
        }
        kv2Var.accept(o63Var);
    }

    @Override // nkb
    public final int K() {
        return 2;
    }

    @Override // nkb
    public final /* synthetic */ dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    @Override // nkb
    public final void reset() {
    }
}
