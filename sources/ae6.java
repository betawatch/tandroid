// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ae6 implements oe0 {
    public final oh9 a;
    public final int b;

    public ae6(int i, oh9 oh9Var) {
        this.b = i;
        this.a = oh9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ae6 b(int i, z68 z68Var) {
        oe0 wkbVar;
        String str;
        int i2 = 4;
        ebh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = z68Var.c;
        int i4 = -2;
        int i5 = 0;
        while (z68Var.a() > 8) {
            int o = z68Var.o();
            int o2 = z68Var.b + z68Var.o();
            z68Var.M(o2);
            if (o != 1414744396) {
                te0 te0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            z68Var.O(i2);
                            int o3 = z68Var.o();
                            int o4 = z68Var.o();
                            z68Var.O(i2);
                            int o5 = z68Var.o();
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
                                ct4 ct4Var = new ct4();
                                ct4Var.z = o3;
                                ct4Var.A = o4;
                                ct4Var.s = sm7.n(str);
                                wkbVar = new wkb(new dt4(ct4Var));
                                break;
                            } else {
                                vs8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                wkbVar = te0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = z68Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = z68Var.t();
                                    int o6 = z68Var.o();
                                    z68Var.O(6);
                                    int t3 = z68Var.t();
                                    String str3 = t7f.a;
                                    int H = t7f.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = z68Var.a() > 0 ? z68Var.t() : 0;
                                    ct4 ct4Var2 = new ct4();
                                    ct4Var2.s = sm7.n(str2);
                                    ct4Var2.M = t2;
                                    ct4Var2.O = o6;
                                    if (str2.equals("audio/raw") && H != 0) {
                                        ct4Var2.P = H;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        z68Var.k(0, t4, bArr);
                                        ct4Var2.v = dv5.u(bArr);
                                    }
                                    wkbVar = new wkb(new dt4(ct4Var2));
                                    break;
                                } else {
                                    vs8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                cdg.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(t7f.M(i4)));
                            }
                            wkbVar = te0Var;
                        }
                    case 1751742049:
                        int o7 = z68Var.o();
                        z68Var.O(8);
                        int o8 = z68Var.o();
                        int o9 = z68Var.o();
                        z68Var.O(i2);
                        z68Var.o();
                        z68Var.O(12);
                        wkbVar = new se0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = z68Var.o();
                        z68Var.O(12);
                        z68Var.o();
                        int o11 = z68Var.o();
                        int o12 = z68Var.o();
                        z68Var.O(i2);
                        int o13 = z68Var.o();
                        int o14 = z68Var.o();
                        z68Var.O(i2);
                        te0Var = new te0(o10, o11, o12, o13, o14, z68Var.o());
                        wkbVar = te0Var;
                        break;
                    case 1852994675:
                        wkbVar = new ykb(z68Var.y(z68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        wkbVar = te0Var;
                        break;
                }
            } else {
                wkbVar = b(z68Var.o(), z68Var);
            }
            if (wkbVar != null) {
                if (wkbVar.getType() == 1752331379) {
                    i4 = ((te0) wkbVar).a();
                }
                int i6 = i5 + 1;
                int b = xu5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = wkbVar;
                i5 = i6;
            }
            z68Var.N(o2);
            z68Var.M(i3);
            i2 = 4;
        }
        return new ae6(i, dv5.o(i5, objArr));
    }

    public final oe0 a(Class cls) {
        xr4 listIterator = this.a.listIterator(0);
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
