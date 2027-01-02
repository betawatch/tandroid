// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ewf implements mcb {
    public static final v33 e;
    public final r18 a = new r18();
    public final r18 b = new r18();
    public final dwf c;
    public Inflater d;

    static {
        sn4 sn4Var = xp5.b;
        e = new v33(-9223372036854775807L, -9223372036854775807L, da9.e);
    }

    public ewf(List list) {
        int i;
        dwf dwfVar = new dwf();
        this.c = dwfVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ojf.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                dwfVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = dwfVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        dog.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    dog.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        dwfVar.g = Integer.parseInt(split2[0]);
                        dwfVar.h = Integer.parseInt(split2[1]);
                        dwfVar.d = true;
                    } catch (RuntimeException e3) {
                        dog.h("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // mcb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(byte[] bArr, int i, int i2, lcb lcbVar, ct2 ct2Var) {
        v33 v33Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        s33 s33Var;
        long j2;
        long j3;
        da9 da9Var;
        Rect rect;
        r18 r18Var = this.a;
        r18Var.L(i + i2, bArr);
        r18Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        r18 r18Var2 = this.b;
        if (ojf.V(r18Var, r18Var2, inflater)) {
            r18Var.L(r18Var2.c, r18Var2.a);
        }
        dwf dwfVar = this.c;
        long j4 = -9223372036854775807L;
        dwfVar.b = -9223372036854775807L;
        dwfVar.c = -9223372036854775807L;
        boolean z4 = false;
        dwfVar.e = false;
        dwfVar.i = null;
        dwfVar.j = -1;
        dwfVar.k = -1;
        int a = r18Var.a();
        if (a < 2 || r18Var.H() != a) {
            v33Var = e;
        } else {
            if (dwfVar.f == null) {
                dog.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (dwfVar.d) {
                int i3 = r18Var.b - 2;
                r18Var.N(r18Var.H() + i3);
                while (true) {
                    if (r18Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = r18Var.b;
                        int H = r18Var.H() * 10000;
                        int H2 = r18Var.H() + i3;
                        z = (H2 == i4 || H2 >= r18Var.c) ? z4 : true;
                        int i5 = z ? H2 : r18Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (r18Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = dwfVar.a;
                            boolean z6 = z4;
                            int A = r18Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        dwfVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        dwfVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (r18Var.a() >= 2) {
                                            int A2 = r18Var.A();
                                            int A3 = r18Var.A();
                                            iArr[3] = dwf.a(dwfVar.f, A2 >> 4);
                                            iArr[2] = dwf.a(dwfVar.f, A2 & 15);
                                            iArr[1] = dwf.a(dwfVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = dwf.a(dwfVar.f, A3 & 15);
                                            dwfVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            dog.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (r18Var.a() >= 2) {
                                            if (!dwfVar.e) {
                                                dog.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = r18Var.A();
                                                int A5 = r18Var.A();
                                                iArr[3] = dwf.c(iArr[3], A4 >> 4);
                                                iArr[2] = dwf.c(iArr[2], A4 & 15);
                                                iArr[1] = dwf.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = dwf.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            dog.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (r18Var.a() >= 6) {
                                            int A6 = r18Var.A();
                                            int A7 = r18Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | r18Var.A();
                                            int A9 = r18Var.A();
                                            int A10 = r18Var.A();
                                            dwfVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | r18Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            dog.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (r18Var.a() >= 4) {
                                            dwfVar.j = r18Var.H();
                                            dwfVar.k = r18Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            dog.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        qm8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            r18Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (dwfVar.f != null || !dwfVar.d || !dwfVar.e || (rect = dwfVar.i) == null || dwfVar.j == -1 || dwfVar.k == -1 || rect.width() < 2 || dwfVar.i.height() < 2) {
                            s33Var = null;
                        } else {
                            Rect rect2 = dwfVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ue1 ue1Var = new ue1();
                            r18Var.N(dwfVar.j);
                            ue1Var.k(r18Var);
                            dwfVar.b(ue1Var, true, rect2, iArr2);
                            r18Var.N(dwfVar.k);
                            ue1Var.k(r18Var);
                            dwfVar.b(ue1Var, z2, rect2, iArr2);
                            s33Var = new s33(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / dwfVar.h, 0, 0, rect2.left / dwfVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / dwfVar.g, rect2.height() / dwfVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = dwfVar.c;
                        if (j2 == j) {
                            long j6 = dwfVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (s33Var == null) {
                            da9Var = xp5.u(s33Var);
                        } else {
                            sn4 sn4Var = xp5.b;
                            da9Var = da9.e;
                        }
                        v33Var = new v33(dwfVar.b, j3, da9Var);
                    }
                }
            } else {
                dog.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (dwfVar.f != null) {
            }
            s33Var = null;
            j2 = dwfVar.c;
            if (j2 == j) {
            }
            if (s33Var == null) {
            }
            v33Var = new v33(dwfVar.b, j3, da9Var);
        }
        ct2Var.accept(v33Var);
    }

    @Override // mcb
    public final int r0() {
        return 2;
    }

    @Override // mcb
    public final /* synthetic */ ccb w(int i, int i2, byte[] bArr) {
        return dja.c(this, bArr, i2);
    }

    @Override // mcb
    public final void reset() {
    }
}
