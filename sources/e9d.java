// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e9d implements uxb {
    public static final p93 e;
    public final yd8 a = new yd8();
    public final yd8 b = new yd8();
    public final d9d c;
    public Inflater d;

    static {
        zv4 zv4Var = x06.b;
        e = new p93(-9223372036854775807L, -9223372036854775807L, zp9.e);
    }

    public e9d(List list) {
        int i;
        d9d d9dVar = new d9d();
        this.c = d9dVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = swc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                d9dVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = d9dVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        b2e.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    b2e.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        d9dVar.g = Integer.parseInt(split2[0]);
                        d9dVar.h = Integer.parseInt(split2[1]);
                        d9dVar.d = true;
                    } catch (RuntimeException e3) {
                        b2e.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // uxb
    public final /* synthetic */ kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // uxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(byte[] bArr, int i, int i2, txb txbVar, ly2 ly2Var) {
        p93 p93Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        m93 m93Var;
        long j2;
        long j3;
        zp9 zp9Var;
        Rect rect;
        yd8 yd8Var = this.a;
        yd8Var.L(i + i2, bArr);
        yd8Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        yd8 yd8Var2 = this.b;
        if (swc.V(yd8Var, yd8Var2, inflater)) {
            yd8Var.L(yd8Var2.c, yd8Var2.a);
        }
        d9d d9dVar = this.c;
        long j4 = -9223372036854775807L;
        d9dVar.b = -9223372036854775807L;
        d9dVar.c = -9223372036854775807L;
        boolean z4 = false;
        d9dVar.e = false;
        d9dVar.i = null;
        d9dVar.j = -1;
        d9dVar.k = -1;
        int a = yd8Var.a();
        if (a < 2 || yd8Var.H() != a) {
            p93Var = e;
        } else {
            if (d9dVar.f == null) {
                b2e.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (d9dVar.d) {
                int i3 = yd8Var.b - 2;
                yd8Var.N(yd8Var.H() + i3);
                while (true) {
                    if (yd8Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = yd8Var.b;
                        int H = yd8Var.H() * 10000;
                        int H2 = yd8Var.H() + i3;
                        z = (H2 == i4 || H2 >= yd8Var.c) ? z4 : true;
                        int i5 = z ? H2 : yd8Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (yd8Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = d9dVar.a;
                            boolean z6 = z4;
                            int A = yd8Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        d9dVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        d9dVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (yd8Var.a() >= 2) {
                                            int A2 = yd8Var.A();
                                            int A3 = yd8Var.A();
                                            iArr[3] = d9d.a(d9dVar.f, A2 >> 4);
                                            iArr[2] = d9d.a(d9dVar.f, A2 & 15);
                                            iArr[1] = d9d.a(d9dVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = d9d.a(d9dVar.f, A3 & 15);
                                            d9dVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            b2e.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (yd8Var.a() >= 2) {
                                            if (!d9dVar.e) {
                                                b2e.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = yd8Var.A();
                                                int A5 = yd8Var.A();
                                                iArr[3] = d9d.c(iArr[3], A4 >> 4);
                                                iArr[2] = d9d.c(iArr[2], A4 & 15);
                                                iArr[1] = d9d.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = d9d.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            b2e.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (yd8Var.a() >= 6) {
                                            int A6 = yd8Var.A();
                                            int A7 = yd8Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | yd8Var.A();
                                            int A9 = yd8Var.A();
                                            int A10 = yd8Var.A();
                                            d9dVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | yd8Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            b2e.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (yd8Var.a() >= 4) {
                                            d9dVar.j = yd8Var.H();
                                            d9dVar.k = yd8Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            b2e.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        k09.q(A, "Unrecognized command: ", "VobsubParser");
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
                            yd8Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (d9dVar.f != null || !d9dVar.d || !d9dVar.e || (rect = d9dVar.i) == null || d9dVar.j == -1 || d9dVar.k == -1 || rect.width() < 2 || d9dVar.i.height() < 2) {
                            m93Var = null;
                        } else {
                            Rect rect2 = d9dVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            bh1 bh1Var = new bh1();
                            yd8Var.N(d9dVar.j);
                            bh1Var.k(yd8Var);
                            d9dVar.b(bh1Var, true, rect2, iArr2);
                            yd8Var.N(d9dVar.k);
                            bh1Var.k(yd8Var);
                            d9dVar.b(bh1Var, z2, rect2, iArr2);
                            m93Var = new m93(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / d9dVar.h, 0, 0, rect2.left / d9dVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / d9dVar.g, rect2.height() / d9dVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = d9dVar.c;
                        if (j2 == j) {
                            long j6 = d9dVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (m93Var == null) {
                            zp9Var = x06.u(m93Var);
                        } else {
                            zv4 zv4Var = x06.b;
                            zp9Var = zp9.e;
                        }
                        p93Var = new p93(d9dVar.b, j3, zp9Var);
                    }
                }
            } else {
                b2e.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (d9dVar.f != null) {
            }
            m93Var = null;
            j2 = d9dVar.c;
            if (j2 == j) {
            }
            if (m93Var == null) {
            }
            p93Var = new p93(d9dVar.b, j3, zp9Var);
        }
        ly2Var.accept(p93Var);
    }

    @Override // uxb
    public final int t() {
        return 2;
    }

    @Override // uxb
    public final void reset() {
    }
}
