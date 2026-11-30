// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jrc implements pib {
    public static final a53 e;
    public final i18 a = new i18();
    public final i18 b = new i18();
    public final irc c;
    public Inflater d;

    static {
        qq5 qq5Var = sq5.b;
        e = new a53(-9223372036854775807L, -9223372036854775807L, yc9.e);
    }

    public jrc(List list) {
        int i;
        irc ircVar = new irc();
        this.c = ircVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = egc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                ircVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = ircVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        xjd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    xjd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        ircVar.g = Integer.parseInt(split2[0]);
                        ircVar.h = Integer.parseInt(split2[1]);
                        ircVar.d = true;
                    } catch (RuntimeException e3) {
                        xjd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // pib
    public final /* synthetic */ fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // pib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, oib oibVar, xt2 xt2Var) {
        a53 a53Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        x43 x43Var;
        long j2;
        long j3;
        yc9 yc9Var;
        Rect rect;
        i18 i18Var = this.a;
        i18Var.L(i + i2, bArr);
        i18Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        i18 i18Var2 = this.b;
        if (egc.R(i18Var, i18Var2, inflater)) {
            i18Var.L(i18Var2.c, i18Var2.a);
        }
        irc ircVar = this.c;
        long j4 = -9223372036854775807L;
        ircVar.b = -9223372036854775807L;
        ircVar.c = -9223372036854775807L;
        boolean z4 = false;
        ircVar.e = false;
        ircVar.i = null;
        ircVar.j = -1;
        ircVar.k = -1;
        int a = i18Var.a();
        if (a < 2 || i18Var.H() != a) {
            a53Var = e;
        } else {
            if (ircVar.f == null) {
                xjd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (ircVar.d) {
                int i3 = i18Var.b - 2;
                i18Var.N(i18Var.H() + i3);
                while (true) {
                    if (i18Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = i18Var.b;
                        int H = i18Var.H() * 10000;
                        int H2 = i18Var.H() + i3;
                        z = (H2 == i4 || H2 >= i18Var.c) ? z4 : true;
                        int i5 = z ? H2 : i18Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (i18Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = ircVar.a;
                            boolean z6 = z4;
                            int A = i18Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        ircVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        ircVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (i18Var.a() >= 2) {
                                            int A2 = i18Var.A();
                                            int A3 = i18Var.A();
                                            iArr[3] = irc.a(ircVar.f, A2 >> 4);
                                            iArr[2] = irc.a(ircVar.f, A2 & 15);
                                            iArr[1] = irc.a(ircVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = irc.a(ircVar.f, A3 & 15);
                                            ircVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            xjd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (i18Var.a() >= 2) {
                                            if (!ircVar.e) {
                                                xjd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = i18Var.A();
                                                int A5 = i18Var.A();
                                                iArr[3] = irc.c(iArr[3], A4 >> 4);
                                                iArr[2] = irc.c(iArr[2], A4 & 15);
                                                iArr[1] = irc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = irc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            xjd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (i18Var.a() >= 6) {
                                            int A6 = i18Var.A();
                                            int A7 = i18Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | i18Var.A();
                                            int A9 = i18Var.A();
                                            int A10 = i18Var.A();
                                            ircVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | i18Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            xjd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (i18Var.a() >= 4) {
                                            ircVar.j = i18Var.H();
                                            ircVar.k = i18Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            xjd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        b00.p(A, "Unrecognized command: ", "VobsubParser");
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
                            i18Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (ircVar.f != null || !ircVar.d || !ircVar.e || (rect = ircVar.i) == null || ircVar.j == -1 || ircVar.k == -1 || rect.width() < 2 || ircVar.i.height() < 2) {
                            x43Var = null;
                        } else {
                            Rect rect2 = ircVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            ae1 ae1Var = new ae1();
                            i18Var.N(ircVar.j);
                            ae1Var.k(i18Var);
                            ircVar.b(ae1Var, true, rect2, iArr2);
                            i18Var.N(ircVar.k);
                            ae1Var.k(i18Var);
                            ircVar.b(ae1Var, z2, rect2, iArr2);
                            x43Var = new x43(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / ircVar.h, 0, 0, rect2.left / ircVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / ircVar.g, rect2.height() / ircVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = ircVar.c;
                        if (j2 == j) {
                            long j6 = ircVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (x43Var == null) {
                            yc9Var = sq5.u(x43Var);
                        } else {
                            qq5 qq5Var = sq5.b;
                            yc9Var = yc9.e;
                        }
                        a53Var = new a53(ircVar.b, j3, yc9Var);
                    }
                }
            } else {
                xjd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (ircVar.f != null) {
            }
            x43Var = null;
            j2 = ircVar.c;
            if (j2 == j) {
            }
            if (x43Var == null) {
            }
            a53Var = new a53(ircVar.b, j3, yc9Var);
        }
        xt2Var.accept(a53Var);
    }

    @Override // pib
    public final int r() {
        return 2;
    }

    @Override // pib
    public final void reset() {
    }
}
