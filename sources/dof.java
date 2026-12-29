// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dof implements fpb {
    public static final n63 e;
    public final r88 a = new r88();
    public final r88 b = new r88();
    public final cof c;
    public Inflater d;

    static {
        yr4 yr4Var = fv5.b;
        e = new n63(-9223372036854775807L, -9223372036854775807L, gj9.e);
    }

    public dof(List list) {
        int i;
        cof cofVar = new cof();
        this.c = cofVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = lbf.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                cofVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = cofVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        tgg.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    tgg.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        cofVar.g = Integer.parseInt(split2[0]);
                        cofVar.h = Integer.parseInt(split2[1]);
                        cofVar.d = true;
                    } catch (RuntimeException e3) {
                        tgg.h("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // fpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        n63 n63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        k63 k63Var;
        long j2;
        long j3;
        gj9 gj9Var;
        Rect rect;
        r88 r88Var = this.a;
        r88Var.L(i + i2, bArr);
        r88Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        r88 r88Var2 = this.b;
        if (lbf.V(r88Var, r88Var2, inflater)) {
            r88Var.L(r88Var2.c, r88Var2.a);
        }
        cof cofVar = this.c;
        long j4 = -9223372036854775807L;
        cofVar.b = -9223372036854775807L;
        cofVar.c = -9223372036854775807L;
        boolean z4 = false;
        cofVar.e = false;
        cofVar.i = null;
        cofVar.j = -1;
        cofVar.k = -1;
        int a = r88Var.a();
        if (a < 2 || r88Var.H() != a) {
            n63Var = e;
        } else {
            if (cofVar.f == null) {
                tgg.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (cofVar.d) {
                int i3 = r88Var.b - 2;
                r88Var.N(r88Var.H() + i3);
                while (true) {
                    if (r88Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = r88Var.b;
                        int H = r88Var.H() * 10000;
                        int H2 = r88Var.H() + i3;
                        z = (H2 == i4 || H2 >= r88Var.c) ? z4 : true;
                        int i5 = z ? H2 : r88Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (r88Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = cofVar.a;
                            boolean z6 = z4;
                            int A = r88Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        cofVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        cofVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (r88Var.a() >= 2) {
                                            int A2 = r88Var.A();
                                            int A3 = r88Var.A();
                                            iArr[3] = cof.a(cofVar.f, A2 >> 4);
                                            iArr[2] = cof.a(cofVar.f, A2 & 15);
                                            iArr[1] = cof.a(cofVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = cof.a(cofVar.f, A3 & 15);
                                            cofVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            tgg.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (r88Var.a() >= 2) {
                                            if (!cofVar.e) {
                                                tgg.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = r88Var.A();
                                                int A5 = r88Var.A();
                                                iArr[3] = cof.c(iArr[3], A4 >> 4);
                                                iArr[2] = cof.c(iArr[2], A4 & 15);
                                                iArr[1] = cof.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = cof.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            tgg.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (r88Var.a() >= 6) {
                                            int A6 = r88Var.A();
                                            int A7 = r88Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | r88Var.A();
                                            int A9 = r88Var.A();
                                            int A10 = r88Var.A();
                                            cofVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | r88Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            tgg.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (r88Var.a() >= 4) {
                                            cofVar.j = r88Var.H();
                                            cofVar.k = r88Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            tgg.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        nu8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            r88Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (cofVar.f != null || !cofVar.d || !cofVar.e || (rect = cofVar.i) == null || cofVar.j == -1 || cofVar.k == -1 || rect.width() < 2 || cofVar.i.height() < 2) {
                            k63Var = null;
                        } else {
                            Rect rect2 = cofVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            pf1 pf1Var = new pf1();
                            r88Var.N(cofVar.j);
                            pf1Var.k(r88Var);
                            cofVar.b(pf1Var, true, rect2, iArr2);
                            r88Var.N(cofVar.k);
                            pf1Var.k(r88Var);
                            cofVar.b(pf1Var, z2, rect2, iArr2);
                            k63Var = new k63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / cofVar.h, 0, 0, rect2.left / cofVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / cofVar.g, rect2.height() / cofVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = cofVar.c;
                        if (j2 == j) {
                            long j6 = cofVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (k63Var == null) {
                            gj9Var = fv5.u(k63Var);
                        } else {
                            yr4 yr4Var = fv5.b;
                            gj9Var = gj9.e;
                        }
                        n63Var = new n63(cofVar.b, j3, gj9Var);
                    }
                }
            } else {
                tgg.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (cofVar.f != null) {
            }
            k63Var = null;
            j2 = cofVar.c;
            if (j2 == j) {
            }
            if (k63Var == null) {
            }
            n63Var = new n63(cofVar.b, j3, gj9Var);
        }
        ov2Var.accept(n63Var);
    }

    @Override // fpb
    public final int m0() {
        return 2;
    }

    @Override // fpb
    public final /* synthetic */ vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    @Override // fpb
    public final void reset() {
    }
}
