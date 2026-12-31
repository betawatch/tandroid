// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gwf implements uhb {
    public static final y43 e;
    public final h48 a = new h48();
    public final h48 b = new h48();
    public final fwf c;
    public Inflater d;

    static {
        mp4 mp4Var = vr5.b;
        e = new y43(-9223372036854775807L, -9223372036854775807L, wd9.e);
    }

    public gwf(List list) {
        int i;
        fwf fwfVar = new fwf();
        this.c = fwfVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = pjf.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                fwfVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = fwfVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        log.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    log.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        fwfVar.g = Integer.parseInt(split2[0]);
                        fwfVar.h = Integer.parseInt(split2[1]);
                        fwfVar.d = true;
                    } catch (RuntimeException e3) {
                        log.h("VobsubParser", "Parsing IDX failed", e3);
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
    @Override // uhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        y43 y43Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        v43 v43Var;
        long j2;
        long j3;
        wd9 wd9Var;
        Rect rect;
        h48 h48Var = this.a;
        h48Var.L(i + i2, bArr);
        h48Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        h48 h48Var2 = this.b;
        if (pjf.V(h48Var, h48Var2, inflater)) {
            h48Var.L(h48Var2.c, h48Var2.a);
        }
        fwf fwfVar = this.c;
        long j4 = -9223372036854775807L;
        fwfVar.b = -9223372036854775807L;
        fwfVar.c = -9223372036854775807L;
        boolean z4 = false;
        fwfVar.e = false;
        fwfVar.i = null;
        fwfVar.j = -1;
        fwfVar.k = -1;
        int a = h48Var.a();
        if (a < 2 || h48Var.H() != a) {
            y43Var = e;
        } else {
            if (fwfVar.f == null) {
                log.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (fwfVar.d) {
                int i3 = h48Var.b - 2;
                h48Var.N(h48Var.H() + i3);
                while (true) {
                    if (h48Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = h48Var.b;
                        int H = h48Var.H() * 10000;
                        int H2 = h48Var.H() + i3;
                        z = (H2 == i4 || H2 >= h48Var.c) ? z4 : true;
                        int i5 = z ? H2 : h48Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (h48Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = fwfVar.a;
                            boolean z6 = z4;
                            int A = h48Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        fwfVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        fwfVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (h48Var.a() >= 2) {
                                            int A2 = h48Var.A();
                                            int A3 = h48Var.A();
                                            iArr[3] = fwf.a(fwfVar.f, A2 >> 4);
                                            iArr[2] = fwf.a(fwfVar.f, A2 & 15);
                                            iArr[1] = fwf.a(fwfVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = fwf.a(fwfVar.f, A3 & 15);
                                            fwfVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            log.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (h48Var.a() >= 2) {
                                            if (!fwfVar.e) {
                                                log.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = h48Var.A();
                                                int A5 = h48Var.A();
                                                iArr[3] = fwf.c(iArr[3], A4 >> 4);
                                                iArr[2] = fwf.c(iArr[2], A4 & 15);
                                                iArr[1] = fwf.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = fwf.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            log.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (h48Var.a() >= 6) {
                                            int A6 = h48Var.A();
                                            int A7 = h48Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | h48Var.A();
                                            int A9 = h48Var.A();
                                            int A10 = h48Var.A();
                                            fwfVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | h48Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            log.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (h48Var.a() >= 4) {
                                            fwfVar.j = h48Var.H();
                                            fwfVar.k = h48Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            log.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        qp8.q(A, "Unrecognized command: ", "VobsubParser");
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
                            h48Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (fwfVar.f != null || !fwfVar.d || !fwfVar.e || (rect = fwfVar.i) == null || fwfVar.j == -1 || fwfVar.k == -1 || rect.width() < 2 || fwfVar.i.height() < 2) {
                            v43Var = null;
                        } else {
                            Rect rect2 = fwfVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            af1 af1Var = new af1();
                            h48Var.N(fwfVar.j);
                            af1Var.k(h48Var);
                            fwfVar.b(af1Var, true, rect2, iArr2);
                            h48Var.N(fwfVar.k);
                            af1Var.k(h48Var);
                            fwfVar.b(af1Var, z2, rect2, iArr2);
                            v43Var = new v43(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / fwfVar.h, 0, 0, rect2.left / fwfVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / fwfVar.g, rect2.height() / fwfVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = fwfVar.c;
                        if (j2 == j) {
                            long j6 = fwfVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (v43Var == null) {
                            wd9Var = vr5.u(v43Var);
                        } else {
                            mp4 mp4Var = vr5.b;
                            wd9Var = wd9.e;
                        }
                        y43Var = new y43(fwfVar.b, j3, wd9Var);
                    }
                }
            } else {
                log.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (fwfVar.f != null) {
            }
            v43Var = null;
            j2 = fwfVar.c;
            if (j2 == j) {
            }
            if (v43Var == null) {
            }
            y43Var = new y43(fwfVar.b, j3, wd9Var);
        }
        zt2Var.accept(y43Var);
    }

    @Override // uhb
    public final int b1() {
        return 2;
    }

    @Override // uhb
    public final /* synthetic */ khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override // uhb
    public final void reset() {
    }
}
