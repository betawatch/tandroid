// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ee6 implements oe0 {
    public final gj9 a;
    public final int b;

    public ee6(int i, gj9 gj9Var) {
        this.b = i;
        this.a = gj9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ee6 b(int i, r88 r88Var) {
        oe0 rmbVar;
        String str;
        int i2 = 4;
        seh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = r88Var.c;
        int i4 = -2;
        int i5 = 0;
        while (r88Var.a() > 8) {
            int o = r88Var.o();
            int o2 = r88Var.b + r88Var.o();
            r88Var.M(o2);
            if (o != 1414744396) {
                te0 te0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            r88Var.O(i2);
                            int o3 = r88Var.o();
                            int o4 = r88Var.o();
                            r88Var.O(i2);
                            int o5 = r88Var.o();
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
                                dt4 dt4Var = new dt4();
                                dt4Var.z = o3;
                                dt4Var.A = o4;
                                dt4Var.s = xn7.n(str);
                                rmbVar = new rmb(new et4(dt4Var));
                                break;
                            } else {
                                nu8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                rmbVar = te0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = r88Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = r88Var.t();
                                    int o6 = r88Var.o();
                                    r88Var.O(6);
                                    int t3 = r88Var.t();
                                    String str3 = lbf.a;
                                    int H = lbf.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = r88Var.a() > 0 ? r88Var.t() : 0;
                                    dt4 dt4Var2 = new dt4();
                                    dt4Var2.s = xn7.n(str2);
                                    dt4Var2.M = t2;
                                    dt4Var2.O = o6;
                                    if (str2.equals("audio/raw") && H != 0) {
                                        dt4Var2.P = H;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        r88Var.k(0, t4, bArr);
                                        dt4Var2.v = fv5.u(bArr);
                                    }
                                    rmbVar = new rmb(new et4(dt4Var2));
                                    break;
                                } else {
                                    nu8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                tgg.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(lbf.M(i4)));
                            }
                            rmbVar = te0Var;
                        }
                    case 1751742049:
                        int o7 = r88Var.o();
                        r88Var.O(8);
                        int o8 = r88Var.o();
                        int o9 = r88Var.o();
                        r88Var.O(i2);
                        r88Var.o();
                        r88Var.O(12);
                        rmbVar = new se0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = r88Var.o();
                        r88Var.O(12);
                        r88Var.o();
                        int o11 = r88Var.o();
                        int o12 = r88Var.o();
                        r88Var.O(i2);
                        int o13 = r88Var.o();
                        int o14 = r88Var.o();
                        r88Var.O(i2);
                        te0Var = new te0(o10, o11, o12, o13, o14, r88Var.o());
                        rmbVar = te0Var;
                        break;
                    case 1852994675:
                        rmbVar = new tmb(r88Var.y(r88Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        rmbVar = te0Var;
                        break;
                }
            } else {
                rmbVar = b(r88Var.o(), r88Var);
            }
            if (rmbVar != null) {
                if (rmbVar.getType() == 1752331379) {
                    i4 = ((te0) rmbVar).a();
                }
                int i6 = i5 + 1;
                int b = zu5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = rmbVar;
                i5 = i6;
            }
            r88Var.N(o2);
            r88Var.M(i3);
            i2 = 4;
        }
        return new ee6(i, fv5.o(i5, objArr));
    }

    public final oe0 a(Class cls) {
        yr4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            oe0 oe0Var = (oe0) listIterator.next();
            if (oe0Var.getClass() == cls) {
                return oe0Var;
            }
        }
        return null;
    }

    @Override // oe0
    public final int getType() {
        return this.b;
    }
}
