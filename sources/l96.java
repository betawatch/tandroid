// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l96 implements pc0 {
    public final yc9 a;
    public final int b;

    public l96(int i, yc9 yc9Var) {
        this.b = i;
        this.a = yc9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static l96 b(int i, i18 i18Var) {
        pc0 pgbVar;
        String str;
        int i2 = 4;
        x0e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = i18Var.c;
        int i4 = -2;
        int i5 = 0;
        while (i18Var.a() > 8) {
            int o = i18Var.o();
            int o2 = i18Var.b + i18Var.o();
            i18Var.M(o2);
            if (o != 1414744396) {
                uc0 uc0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            i18Var.O(i2);
                            int o3 = i18Var.o();
                            int o4 = i18Var.o();
                            i18Var.O(i2);
                            int o5 = i18Var.o();
                            switch (o5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                mp4 mp4Var = new mp4();
                                mp4Var.z = o3;
                                mp4Var.A = o4;
                                mp4Var.s = oi7.n(str);
                                pgbVar = new pgb(new np4(mp4Var));
                                break;
                            } else {
                                b00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                pgbVar = uc0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = i18Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = i18Var.t();
                                    int o6 = i18Var.o();
                                    i18Var.O(6);
                                    int t3 = i18Var.t();
                                    String str3 = egc.a;
                                    int F = egc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = i18Var.a() > 0 ? i18Var.t() : 0;
                                    mp4 mp4Var2 = new mp4();
                                    mp4Var2.s = oi7.n(str2);
                                    mp4Var2.M = t2;
                                    mp4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        mp4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        i18Var.k(0, t4, bArr);
                                        mp4Var2.v = sq5.u(bArr);
                                    }
                                    pgbVar = new pgb(new np4(mp4Var2));
                                    break;
                                } else {
                                    b00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                xjd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(egc.K(i4)));
                            }
                            pgbVar = uc0Var;
                        }
                    case 1751742049:
                        int o7 = i18Var.o();
                        i18Var.O(8);
                        int o8 = i18Var.o();
                        int o9 = i18Var.o();
                        i18Var.O(i2);
                        i18Var.o();
                        i18Var.O(12);
                        pgbVar = new tc0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = i18Var.o();
                        i18Var.O(12);
                        i18Var.o();
                        int o11 = i18Var.o();
                        int o12 = i18Var.o();
                        i18Var.O(i2);
                        int o13 = i18Var.o();
                        int o14 = i18Var.o();
                        i18Var.O(i2);
                        uc0Var = new uc0(o10, o11, o12, o13, o14, i18Var.o());
                        pgbVar = uc0Var;
                        break;
                    case 1852994675:
                        pgbVar = new rgb(i18Var.y(i18Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        pgbVar = uc0Var;
                        break;
                }
            } else {
                pgbVar = b(i18Var.o(), i18Var);
            }
            if (pgbVar != null) {
                if (pgbVar.getType() == 1752331379) {
                    i4 = ((uc0) pgbVar).a();
                }
                int i6 = i5 + 1;
                int b = lq5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = pgbVar;
                i5 = i6;
            }
            i18Var.N(o2);
            i18Var.M(i3);
            i2 = 4;
        }
        return new l96(i, sq5.o(i5, objArr));
    }

    public final pc0 a(Class cls) {
        qq5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            pc0 pc0Var = (pc0) listIterator.next();
            if (pc0Var.getClass() == cls) {
                return pc0Var;
            }
        }
        return null;
    }

    @Override // pc0
    public final int getType() {
        return this.b;
    }
}
