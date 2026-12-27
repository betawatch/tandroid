// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fk6 implements hf0 {
    public final tq9 a;
    public final int b;

    public fk6(int i, tq9 tq9Var) {
        this.b = i;
        this.a = tq9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static fk6 b(int i, te8 te8Var) {
        hf0 kwbVar;
        String str;
        int i2 = 4;
        u5g.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = te8Var.c;
        int i4 = -2;
        int i5 = 0;
        while (te8Var.a() > 8) {
            int o = te8Var.o();
            int o2 = te8Var.b + te8Var.o();
            te8Var.M(o2);
            if (o != 1414744396) {
                mf0 mf0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            te8Var.O(i2);
                            int o3 = te8Var.o();
                            int o4 = te8Var.o();
                            te8Var.O(i2);
                            int o5 = te8Var.o();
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
                                bx4 bx4Var = new bx4();
                                bx4Var.z = o3;
                                bx4Var.A = o4;
                                bx4Var.s = vt7.n(str);
                                kwbVar = new kwb(new cx4(bx4Var));
                                break;
                            } else {
                                g19.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                kwbVar = mf0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = te8Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = te8Var.t();
                                    int o6 = te8Var.o();
                                    te8Var.O(6);
                                    int t3 = te8Var.t();
                                    String str3 = ghe.a;
                                    int H = ghe.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = te8Var.a() > 0 ? te8Var.t() : 0;
                                    bx4 bx4Var2 = new bx4();
                                    bx4Var2.s = vt7.n(str2);
                                    bx4Var2.M = t2;
                                    bx4Var2.O = o6;
                                    if (str2.equals("audio/raw") && H != 0) {
                                        bx4Var2.P = H;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        te8Var.k(0, t4, bArr);
                                        bx4Var2.v = t06.u(bArr);
                                    }
                                    kwbVar = new kwb(new cx4(bx4Var2));
                                    break;
                                } else {
                                    g19.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                rmf.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ghe.M(i4)));
                            }
                            kwbVar = mf0Var;
                        }
                    case 1751742049:
                        int o7 = te8Var.o();
                        te8Var.O(8);
                        int o8 = te8Var.o();
                        int o9 = te8Var.o();
                        te8Var.O(i2);
                        te8Var.o();
                        te8Var.O(12);
                        kwbVar = new lf0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = te8Var.o();
                        te8Var.O(12);
                        te8Var.o();
                        int o11 = te8Var.o();
                        int o12 = te8Var.o();
                        te8Var.O(i2);
                        int o13 = te8Var.o();
                        int o14 = te8Var.o();
                        te8Var.O(i2);
                        mf0Var = new mf0(o10, o11, o12, o13, o14, te8Var.o());
                        kwbVar = mf0Var;
                        break;
                    case 1852994675:
                        kwbVar = new mwb(te8Var.y(te8Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        kwbVar = mf0Var;
                        break;
                }
            } else {
                kwbVar = b(te8Var.o(), te8Var);
            }
            if (kwbVar != null) {
                if (kwbVar.getType() == 1752331379) {
                    i4 = ((mf0) kwbVar).a();
                }
                int i6 = i5 + 1;
                int b = n06.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = kwbVar;
                i5 = i6;
            }
            te8Var.N(o2);
            te8Var.M(i3);
            i2 = 4;
        }
        return new fk6(i, t06.o(i5, objArr));
    }

    public final hf0 a(Class cls) {
        vv4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            hf0 hf0Var = (hf0) listIterator.next();
            if (hf0Var.getClass() == cls) {
                return hf0Var;
            }
        }
        return null;
    }

    @Override // hf0
    public final int getType() {
        return this.b;
    }
}
