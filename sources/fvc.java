// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fvc implements jmb {
    public static final s63 e;
    public final r48 a = new r48();
    public final r48 b = new r48();
    public final evc c;
    public Inflater d;

    static {
        ws5 ws5Var = ys5.b;
        e = new s63(-9223372036854775807L, -9223372036854775807L, ig9.e);
    }

    public fvc(List list) {
        int i;
        evc evcVar = new evc();
        this.c = evcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = dkc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                evcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = evcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        vnd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    vnd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        evcVar.g = Integer.parseInt(split2[0]);
                        evcVar.h = Integer.parseInt(split2[1]);
                        evcVar.d = true;
                    } catch (RuntimeException e3) {
                        vnd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // jmb
    public final /* synthetic */ zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // jmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(byte[] bArr, int i, int i2, imb imbVar, ov2 ov2Var) {
        s63 s63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        p63 p63Var;
        long j2;
        long j3;
        ig9 ig9Var;
        Rect rect;
        r48 r48Var = this.a;
        r48Var.L(i + i2, bArr);
        r48Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        r48 r48Var2 = this.b;
        if (dkc.R(r48Var, r48Var2, inflater)) {
            r48Var.L(r48Var2.c, r48Var2.a);
        }
        evc evcVar = this.c;
        long j4 = -9223372036854775807L;
        evcVar.b = -9223372036854775807L;
        evcVar.c = -9223372036854775807L;
        boolean z4 = false;
        evcVar.e = false;
        evcVar.i = null;
        evcVar.j = -1;
        evcVar.k = -1;
        int a = r48Var.a();
        if (a < 2 || r48Var.H() != a) {
            s63Var = e;
        } else {
            if (evcVar.f == null) {
                vnd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (evcVar.d) {
                int i3 = r48Var.b - 2;
                r48Var.N(r48Var.H() + i3);
                while (true) {
                    if (r48Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = r48Var.b;
                        int H = r48Var.H() * 10000;
                        int H2 = r48Var.H() + i3;
                        z = (H2 == i4 || H2 >= r48Var.c) ? z4 : true;
                        int i5 = z ? H2 : r48Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (r48Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = evcVar.a;
                            boolean z6 = z4;
                            int A = r48Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        evcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        evcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (r48Var.a() >= 2) {
                                            int A2 = r48Var.A();
                                            int A3 = r48Var.A();
                                            iArr[3] = evc.a(evcVar.f, A2 >> 4);
                                            iArr[2] = evc.a(evcVar.f, A2 & 15);
                                            iArr[1] = evc.a(evcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = evc.a(evcVar.f, A3 & 15);
                                            evcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            vnd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (r48Var.a() >= 2) {
                                            if (!evcVar.e) {
                                                vnd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = r48Var.A();
                                                int A5 = r48Var.A();
                                                iArr[3] = evc.c(iArr[3], A4 >> 4);
                                                iArr[2] = evc.c(iArr[2], A4 & 15);
                                                iArr[1] = evc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = evc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            vnd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (r48Var.a() >= 6) {
                                            int A6 = r48Var.A();
                                            int A7 = r48Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | r48Var.A();
                                            int A9 = r48Var.A();
                                            int A10 = r48Var.A();
                                            evcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | r48Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            vnd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (r48Var.a() >= 4) {
                                            evcVar.j = r48Var.H();
                                            evcVar.k = r48Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            vnd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        f10.p(A, "Unrecognized command: ", "VobsubParser");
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
                            r48Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (evcVar.f != null || !evcVar.d || !evcVar.e || (rect = evcVar.i) == null || evcVar.j == -1 || evcVar.k == -1 || rect.width() < 2 || evcVar.i.height() < 2) {
                            p63Var = null;
                        } else {
                            Rect rect2 = evcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ef1 ef1Var = new ef1();
                            r48Var.N(evcVar.j);
                            ef1Var.k(r48Var);
                            evcVar.b(ef1Var, true, rect2, iArr2);
                            r48Var.N(evcVar.k);
                            ef1Var.k(r48Var);
                            evcVar.b(ef1Var, z2, rect2, iArr2);
                            p63Var = new p63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / evcVar.h, 0, 0, rect2.left / evcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / evcVar.g, rect2.height() / evcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = evcVar.c;
                        if (j2 == j) {
                            long j6 = evcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (p63Var == null) {
                            ig9Var = ys5.u(p63Var);
                        } else {
                            ws5 ws5Var = ys5.b;
                            ig9Var = ig9.e;
                        }
                        s63Var = new s63(evcVar.b, j3, ig9Var);
                    }
                }
            } else {
                vnd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (evcVar.f != null) {
            }
            p63Var = null;
            j2 = evcVar.c;
            if (j2 == j) {
            }
            if (p63Var == null) {
            }
            s63Var = new s63(evcVar.b, j3, ig9Var);
        }
        ov2Var.accept(s63Var);
    }

    @Override // jmb
    public final int u() {
        return 2;
    }

    @Override // jmb
    public final void reset() {
    }
}
