// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e8d implements ywb {
    public static final n83 e;
    public final jd8 a = new jd8();
    public final jd8 b = new jd8();
    public final d8d c;
    public Inflater d;

    static {
        xu4 xu4Var = uz5.b;
        e = new n83(-9223372036854775807L, -9223372036854775807L, hp9.e);
    }

    public e8d(List list) {
        int i;
        d8d d8dVar = new d8d();
        this.c = d8dVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ovc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                d8dVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = d8dVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        v0e.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    v0e.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        d8dVar.g = Integer.parseInt(split2[0]);
                        d8dVar.h = Integer.parseInt(split2[1]);
                        d8dVar.d = true;
                    } catch (RuntimeException e3) {
                        v0e.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // ywb
    public final /* synthetic */ owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // ywb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(byte[] bArr, int i, int i2, xwb xwbVar, kx2 kx2Var) {
        n83 n83Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        k83 k83Var;
        long j2;
        long j3;
        hp9 hp9Var;
        Rect rect;
        jd8 jd8Var = this.a;
        jd8Var.L(i + i2, bArr);
        jd8Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        jd8 jd8Var2 = this.b;
        if (ovc.V(jd8Var, jd8Var2, inflater)) {
            jd8Var.L(jd8Var2.c, jd8Var2.a);
        }
        d8d d8dVar = this.c;
        long j4 = -9223372036854775807L;
        d8dVar.b = -9223372036854775807L;
        d8dVar.c = -9223372036854775807L;
        boolean z4 = false;
        d8dVar.e = false;
        d8dVar.i = null;
        d8dVar.j = -1;
        d8dVar.k = -1;
        int a = jd8Var.a();
        if (a < 2 || jd8Var.H() != a) {
            n83Var = e;
        } else {
            if (d8dVar.f == null) {
                v0e.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (d8dVar.d) {
                int i3 = jd8Var.b - 2;
                jd8Var.N(jd8Var.H() + i3);
                while (true) {
                    if (jd8Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = jd8Var.b;
                        int H = jd8Var.H() * 10000;
                        int H2 = jd8Var.H() + i3;
                        z = (H2 == i4 || H2 >= jd8Var.c) ? z4 : true;
                        int i5 = z ? H2 : jd8Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (jd8Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = d8dVar.a;
                            boolean z6 = z4;
                            int A = jd8Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        d8dVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        d8dVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (jd8Var.a() >= 2) {
                                            int A2 = jd8Var.A();
                                            int A3 = jd8Var.A();
                                            iArr[3] = d8d.a(d8dVar.f, A2 >> 4);
                                            iArr[2] = d8d.a(d8dVar.f, A2 & 15);
                                            iArr[1] = d8d.a(d8dVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = d8d.a(d8dVar.f, A3 & 15);
                                            d8dVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            v0e.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (jd8Var.a() >= 2) {
                                            if (!d8dVar.e) {
                                                v0e.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = jd8Var.A();
                                                int A5 = jd8Var.A();
                                                iArr[3] = d8d.c(iArr[3], A4 >> 4);
                                                iArr[2] = d8d.c(iArr[2], A4 & 15);
                                                iArr[1] = d8d.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = d8d.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            v0e.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (jd8Var.a() >= 6) {
                                            int A6 = jd8Var.A();
                                            int A7 = jd8Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | jd8Var.A();
                                            int A9 = jd8Var.A();
                                            int A10 = jd8Var.A();
                                            d8dVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | jd8Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            v0e.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (jd8Var.a() >= 4) {
                                            d8dVar.j = jd8Var.H();
                                            d8dVar.k = jd8Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            v0e.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        wz8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            jd8Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (d8dVar.f != null || !d8dVar.d || !d8dVar.e || (rect = d8dVar.i) == null || d8dVar.j == -1 || d8dVar.k == -1 || rect.width() < 2 || d8dVar.i.height() < 2) {
                            k83Var = null;
                        } else {
                            Rect rect2 = d8dVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            eg1 eg1Var = new eg1();
                            jd8Var.N(d8dVar.j);
                            eg1Var.k(jd8Var);
                            d8dVar.b(eg1Var, true, rect2, iArr2);
                            jd8Var.N(d8dVar.k);
                            eg1Var.k(jd8Var);
                            d8dVar.b(eg1Var, z2, rect2, iArr2);
                            k83Var = new k83(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / d8dVar.h, 0, 0, rect2.left / d8dVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / d8dVar.g, rect2.height() / d8dVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = d8dVar.c;
                        if (j2 == j) {
                            long j6 = d8dVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (k83Var == null) {
                            hp9Var = uz5.u(k83Var);
                        } else {
                            xu4 xu4Var = uz5.b;
                            hp9Var = hp9.e;
                        }
                        n83Var = new n83(d8dVar.b, j3, hp9Var);
                    }
                }
            } else {
                v0e.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (d8dVar.f != null) {
            }
            k83Var = null;
            j2 = d8dVar.c;
            if (j2 == j) {
            }
            if (k83Var == null) {
            }
            n83Var = new n83(d8dVar.b, j3, hp9Var);
        }
        kx2Var.accept(n83Var);
    }

    @Override // ywb
    public final int r() {
        return 2;
    }

    @Override // ywb
    public final void reset() {
    }
}
