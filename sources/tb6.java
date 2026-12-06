// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tb6 implements sd0 {
    public final ig9 a;
    public final int b;

    public tb6(int i, ig9 ig9Var) {
        this.b = i;
        this.a = ig9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static tb6 b(int i, r48 r48Var) {
        sd0 jkbVar;
        String str;
        int i2 = 4;
        z4e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = r48Var.c;
        int i4 = -2;
        int i5 = 0;
        while (r48Var.a() > 8) {
            int o = r48Var.o();
            int o2 = r48Var.b + r48Var.o();
            r48Var.M(o2);
            if (o != 1414744396) {
                xd0 xd0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            r48Var.O(i2);
                            int o3 = r48Var.o();
                            int o4 = r48Var.o();
                            r48Var.O(i2);
                            int o5 = r48Var.o();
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
                                nr4 nr4Var = new nr4();
                                nr4Var.z = o3;
                                nr4Var.A = o4;
                                nr4Var.s = al7.n(str);
                                jkbVar = new jkb(new or4(nr4Var));
                                break;
                            } else {
                                f10.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                jkbVar = xd0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = r48Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = r48Var.t();
                                    int o6 = r48Var.o();
                                    r48Var.O(6);
                                    int t3 = r48Var.t();
                                    String str3 = dkc.a;
                                    int F = dkc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = r48Var.a() > 0 ? r48Var.t() : 0;
                                    nr4 nr4Var2 = new nr4();
                                    nr4Var2.s = al7.n(str2);
                                    nr4Var2.M = t2;
                                    nr4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        nr4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        r48Var.k(0, t4, bArr);
                                        nr4Var2.v = ys5.u(bArr);
                                    }
                                    jkbVar = new jkb(new or4(nr4Var2));
                                    break;
                                } else {
                                    f10.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                vnd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(dkc.K(i4)));
                            }
                            jkbVar = xd0Var;
                        }
                    case 1751742049:
                        int o7 = r48Var.o();
                        r48Var.O(8);
                        int o8 = r48Var.o();
                        int o9 = r48Var.o();
                        r48Var.O(i2);
                        r48Var.o();
                        r48Var.O(12);
                        jkbVar = new wd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = r48Var.o();
                        r48Var.O(12);
                        r48Var.o();
                        int o11 = r48Var.o();
                        int o12 = r48Var.o();
                        r48Var.O(i2);
                        int o13 = r48Var.o();
                        int o14 = r48Var.o();
                        r48Var.O(i2);
                        xd0Var = new xd0(o10, o11, o12, o13, o14, r48Var.o());
                        jkbVar = xd0Var;
                        break;
                    case 1852994675:
                        jkbVar = new lkb(r48Var.y(r48Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        jkbVar = xd0Var;
                        break;
                }
            } else {
                jkbVar = b(r48Var.o(), r48Var);
            }
            if (jkbVar != null) {
                if (jkbVar.getType() == 1752331379) {
                    i4 = ((xd0) jkbVar).a();
                }
                int i6 = i5 + 1;
                int b = rs5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = jkbVar;
                i5 = i6;
            }
            r48Var.N(o2);
            r48Var.M(i3);
            i2 = 4;
        }
        return new tb6(i, ys5.o(i5, objArr));
    }

    public final sd0 a(Class cls) {
        ws5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            sd0 sd0Var = (sd0) listIterator.next();
            if (sd0Var.getClass() == cls) {
                return sd0Var;
            }
        }
        return null;
    }

    @Override // sd0
    public final int getType() {
        return this.b;
    }
}
