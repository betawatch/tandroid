// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lk6 implements jf0 {
    public final zq9 a;
    public final int b;

    public lk6(int i, zq9 zq9Var) {
        this.b = i;
        this.a = zq9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static lk6 b(int i, ye8 ye8Var) {
        jf0 rwbVar;
        String str;
        int i2 = 4;
        ime.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = ye8Var.c;
        int i4 = -2;
        int i5 = 0;
        while (ye8Var.a() > 8) {
            int o = ye8Var.o();
            int o2 = ye8Var.b + ye8Var.o();
            ye8Var.M(o2);
            if (o != 1414744396) {
                of0 of0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            ye8Var.O(i2);
                            int o3 = ye8Var.o();
                            int o4 = ye8Var.o();
                            ye8Var.O(i2);
                            int o5 = ye8Var.o();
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
                                hx4 hx4Var = new hx4();
                                hx4Var.z = o3;
                                hx4Var.A = o4;
                                hx4Var.s = zt7.n(str);
                                rwbVar = new rwb(new ix4(hx4Var));
                                break;
                            } else {
                                j19.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                rwbVar = of0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = ye8Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = ye8Var.t();
                                    int o6 = ye8Var.o();
                                    ye8Var.O(6);
                                    int t3 = ye8Var.t();
                                    String str3 = ayc.a;
                                    int H = ayc.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = ye8Var.a() > 0 ? ye8Var.t() : 0;
                                    hx4 hx4Var2 = new hx4();
                                    hx4Var2.s = zt7.n(str2);
                                    hx4Var2.M = t2;
                                    hx4Var2.O = o6;
                                    if (str2.equals("audio/raw") && H != 0) {
                                        hx4Var2.P = H;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        ye8Var.k(0, t4, bArr);
                                        hx4Var2.v = b16.u(bArr);
                                    }
                                    rwbVar = new rwb(new ix4(hx4Var2));
                                    break;
                                } else {
                                    j19.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                j3e.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ayc.M(i4)));
                            }
                            rwbVar = of0Var;
                        }
                    case 1751742049:
                        int o7 = ye8Var.o();
                        ye8Var.O(8);
                        int o8 = ye8Var.o();
                        int o9 = ye8Var.o();
                        ye8Var.O(i2);
                        ye8Var.o();
                        ye8Var.O(12);
                        rwbVar = new nf0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = ye8Var.o();
                        ye8Var.O(12);
                        ye8Var.o();
                        int o11 = ye8Var.o();
                        int o12 = ye8Var.o();
                        ye8Var.O(i2);
                        int o13 = ye8Var.o();
                        int o14 = ye8Var.o();
                        ye8Var.O(i2);
                        of0Var = new of0(o10, o11, o12, o13, o14, ye8Var.o());
                        rwbVar = of0Var;
                        break;
                    case 1852994675:
                        rwbVar = new twb(ye8Var.y(ye8Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        rwbVar = of0Var;
                        break;
                }
            } else {
                rwbVar = b(ye8Var.o(), ye8Var);
            }
            if (rwbVar != null) {
                if (rwbVar.getType() == 1752331379) {
                    i4 = ((of0) rwbVar).a();
                }
                int i6 = i5 + 1;
                int b = v06.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = rwbVar;
                i5 = i6;
            }
            ye8Var.N(o2);
            ye8Var.M(i3);
            i2 = 4;
        }
        return new lk6(i, b16.o(i5, objArr));
    }

    public final jf0 a(Class cls) {
        bw4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            jf0 jf0Var = (jf0) listIterator.next();
            if (jf0Var.getClass() == cls) {
                return jf0Var;
            }
        }
        return null;
    }

    @Override // jf0
    public final int getType() {
        return this.b;
    }
}
