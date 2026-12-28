// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ikf implements xmb {
    public static final m63 e;
    public final z68 a = new z68();
    public final z68 b = new z68();
    public final hkf c;
    public Inflater d;

    static {
        xr4 xr4Var = dv5.b;
        e = new m63(-9223372036854775807L, -9223372036854775807L, oh9.e);
    }

    public ikf(List list) {
        int i;
        hkf hkfVar = new hkf();
        this.c = hkfVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = t7f.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                hkfVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = hkfVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        cdg.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    cdg.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        hkfVar.g = Integer.parseInt(split2[0]);
                        hkfVar.h = Integer.parseInt(split2[1]);
                        hkfVar.d = true;
                    } catch (RuntimeException e3) {
                        cdg.h("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // xmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(byte[] bArr, int i, int i2, wmb wmbVar, nv2 nv2Var) {
        m63 m63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        j63 j63Var;
        long j2;
        long j3;
        oh9 oh9Var;
        Rect rect;
        z68 z68Var = this.a;
        z68Var.L(i + i2, bArr);
        z68Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        z68 z68Var2 = this.b;
        if (t7f.V(z68Var, z68Var2, inflater)) {
            z68Var.L(z68Var2.c, z68Var2.a);
        }
        hkf hkfVar = this.c;
        long j4 = -9223372036854775807L;
        hkfVar.b = -9223372036854775807L;
        hkfVar.c = -9223372036854775807L;
        boolean z4 = false;
        hkfVar.e = false;
        hkfVar.i = null;
        hkfVar.j = -1;
        hkfVar.k = -1;
        int a = z68Var.a();
        if (a < 2 || z68Var.H() != a) {
            m63Var = e;
        } else {
            if (hkfVar.f == null) {
                cdg.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (hkfVar.d) {
                int i3 = z68Var.b - 2;
                z68Var.N(z68Var.H() + i3);
                while (true) {
                    if (z68Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = z68Var.b;
                        int H = z68Var.H() * 10000;
                        int H2 = z68Var.H() + i3;
                        z = (H2 == i4 || H2 >= z68Var.c) ? z4 : true;
                        int i5 = z ? H2 : z68Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (z68Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = hkfVar.a;
                            boolean z6 = z4;
                            int A = z68Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        hkfVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        hkfVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (z68Var.a() >= 2) {
                                            int A2 = z68Var.A();
                                            int A3 = z68Var.A();
                                            iArr[3] = hkf.a(hkfVar.f, A2 >> 4);
                                            iArr[2] = hkf.a(hkfVar.f, A2 & 15);
                                            iArr[1] = hkf.a(hkfVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = hkf.a(hkfVar.f, A3 & 15);
                                            hkfVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            cdg.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (z68Var.a() >= 2) {
                                            if (!hkfVar.e) {
                                                cdg.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = z68Var.A();
                                                int A5 = z68Var.A();
                                                iArr[3] = hkf.c(iArr[3], A4 >> 4);
                                                iArr[2] = hkf.c(iArr[2], A4 & 15);
                                                iArr[1] = hkf.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = hkf.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            cdg.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (z68Var.a() >= 6) {
                                            int A6 = z68Var.A();
                                            int A7 = z68Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | z68Var.A();
                                            int A9 = z68Var.A();
                                            int A10 = z68Var.A();
                                            hkfVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | z68Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            cdg.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (z68Var.a() >= 4) {
                                            hkfVar.j = z68Var.H();
                                            hkfVar.k = z68Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            cdg.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        vs8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            z68Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (hkfVar.f != null || !hkfVar.d || !hkfVar.e || (rect = hkfVar.i) == null || hkfVar.j == -1 || hkfVar.k == -1 || rect.width() < 2 || hkfVar.i.height() < 2) {
                            j63Var = null;
                        } else {
                            Rect rect2 = hkfVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            of1 of1Var = new of1();
                            z68Var.N(hkfVar.j);
                            of1Var.k(z68Var);
                            hkfVar.b(of1Var, true, rect2, iArr2);
                            z68Var.N(hkfVar.k);
                            of1Var.k(z68Var);
                            hkfVar.b(of1Var, z2, rect2, iArr2);
                            j63Var = new j63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / hkfVar.h, 0, 0, rect2.left / hkfVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / hkfVar.g, rect2.height() / hkfVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = hkfVar.c;
                        if (j2 == j) {
                            long j6 = hkfVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (j63Var == null) {
                            oh9Var = dv5.u(j63Var);
                        } else {
                            xr4 xr4Var = dv5.b;
                            oh9Var = oh9.e;
                        }
                        m63Var = new m63(hkfVar.b, j3, oh9Var);
                    }
                }
            } else {
                cdg.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (hkfVar.f != null) {
            }
            j63Var = null;
            j2 = hkfVar.c;
            if (j2 == j) {
            }
            if (j63Var == null) {
            }
            m63Var = new m63(hkfVar.b, j3, oh9Var);
        }
        nv2Var.accept(m63Var);
    }

    @Override // xmb
    public final /* synthetic */ nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    @Override // xmb
    public final int r0() {
        return 2;
    }

    @Override // xmb
    public final void reset() {
    }
}
