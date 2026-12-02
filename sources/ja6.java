// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ja6 implements zc0 {
    public final de9 a;
    public final int b;

    public ja6(int i, de9 de9Var) {
        this.b = i;
        this.a = de9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ja6 b(int i, n28 n28Var) {
        zc0 uhbVar;
        String str;
        int i2 = 4;
        f2e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = n28Var.c;
        int i4 = -2;
        int i5 = 0;
        while (n28Var.a() > 8) {
            int o = n28Var.o();
            int o2 = n28Var.b + n28Var.o();
            n28Var.M(o2);
            if (o != 1414744396) {
                ed0 ed0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            n28Var.O(i2);
                            int o3 = n28Var.o();
                            int o4 = n28Var.o();
                            n28Var.O(i2);
                            int o5 = n28Var.o();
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
                                iq4 iq4Var = new iq4();
                                iq4Var.z = o3;
                                iq4Var.A = o4;
                                iq4Var.s = pj7.n(str);
                                uhbVar = new uhb(new jq4(iq4Var));
                                break;
                            } else {
                                m00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                uhbVar = ed0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = n28Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = n28Var.t();
                                    int o6 = n28Var.o();
                                    n28Var.O(6);
                                    int t3 = n28Var.t();
                                    String str3 = mhc.a;
                                    int F = mhc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = n28Var.a() > 0 ? n28Var.t() : 0;
                                    iq4 iq4Var2 = new iq4();
                                    iq4Var2.s = pj7.n(str2);
                                    iq4Var2.M = t2;
                                    iq4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        iq4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        n28Var.k(0, t4, bArr);
                                        iq4Var2.v = or5.u(bArr);
                                    }
                                    uhbVar = new uhb(new jq4(iq4Var2));
                                    break;
                                } else {
                                    m00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                bld.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(mhc.K(i4)));
                            }
                            uhbVar = ed0Var;
                        }
                    case 1751742049:
                        int o7 = n28Var.o();
                        n28Var.O(8);
                        int o8 = n28Var.o();
                        int o9 = n28Var.o();
                        n28Var.O(i2);
                        n28Var.o();
                        n28Var.O(12);
                        uhbVar = new dd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = n28Var.o();
                        n28Var.O(12);
                        n28Var.o();
                        int o11 = n28Var.o();
                        int o12 = n28Var.o();
                        n28Var.O(i2);
                        int o13 = n28Var.o();
                        int o14 = n28Var.o();
                        n28Var.O(i2);
                        ed0Var = new ed0(o10, o11, o12, o13, o14, n28Var.o());
                        uhbVar = ed0Var;
                        break;
                    case 1852994675:
                        uhbVar = new whb(n28Var.y(n28Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        uhbVar = ed0Var;
                        break;
                }
            } else {
                uhbVar = b(n28Var.o(), n28Var);
            }
            if (uhbVar != null) {
                if (uhbVar.getType() == 1752331379) {
                    i4 = ((ed0) uhbVar).a();
                }
                int i6 = i5 + 1;
                int b = hr5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = uhbVar;
                i5 = i6;
            }
            n28Var.N(o2);
            n28Var.M(i3);
            i2 = 4;
        }
        return new ja6(i, or5.o(i5, objArr));
    }

    public final zc0 a(Class cls) {
        mr5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            zc0 zc0Var = (zc0) listIterator.next();
            if (zc0Var.getClass() == cls) {
                return zc0Var;
            }
        }
        return null;
    }

    @Override // zc0
    public final int getType() {
        return this.b;
    }
}
