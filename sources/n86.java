// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n86 implements ie0 {
    public final da9 a;
    public final int b;

    public n86(int i, da9 da9Var) {
        this.b = i;
        this.a = da9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static n86 b(int i, r18 r18Var) {
        ie0 z9bVar;
        String str;
        int i2 = 4;
        inh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = r18Var.c;
        int i4 = -2;
        int i5 = 0;
        while (r18Var.a() > 8) {
            int o = r18Var.o();
            int o2 = r18Var.b + r18Var.o();
            r18Var.M(o2);
            if (o != 1414744396) {
                ne0 ne0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            r18Var.O(i2);
                            int o3 = r18Var.o();
                            int o4 = r18Var.o();
                            r18Var.O(i2);
                            int o5 = r18Var.o();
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
                                vo4 vo4Var = new vo4();
                                vo4Var.z = o3;
                                vo4Var.A = o4;
                                vo4Var.s = ch7.n(str);
                                z9bVar = new z9b(new wo4(vo4Var));
                                break;
                            } else {
                                qm8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                z9bVar = ne0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = r18Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = r18Var.t();
                                    int o6 = r18Var.o();
                                    r18Var.O(6);
                                    int t3 = r18Var.t();
                                    String str3 = ojf.a;
                                    int H = ojf.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = r18Var.a() > 0 ? r18Var.t() : 0;
                                    vo4 vo4Var2 = new vo4();
                                    vo4Var2.s = ch7.n(str2);
                                    vo4Var2.M = t2;
                                    vo4Var2.O = o6;
                                    if (str2.equals("audio/raw") && H != 0) {
                                        vo4Var2.P = H;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        r18Var.k(0, t4, bArr);
                                        vo4Var2.v = xp5.u(bArr);
                                    }
                                    z9bVar = new z9b(new wo4(vo4Var2));
                                    break;
                                } else {
                                    qm8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                dog.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ojf.M(i4)));
                            }
                            z9bVar = ne0Var;
                        }
                    case 1751742049:
                        int o7 = r18Var.o();
                        r18Var.O(8);
                        int o8 = r18Var.o();
                        int o9 = r18Var.o();
                        r18Var.O(i2);
                        r18Var.o();
                        r18Var.O(12);
                        z9bVar = new me0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = r18Var.o();
                        r18Var.O(12);
                        r18Var.o();
                        int o11 = r18Var.o();
                        int o12 = r18Var.o();
                        r18Var.O(i2);
                        int o13 = r18Var.o();
                        int o14 = r18Var.o();
                        r18Var.O(i2);
                        ne0Var = new ne0(o10, o11, o12, o13, o14, r18Var.o());
                        z9bVar = ne0Var;
                        break;
                    case 1852994675:
                        z9bVar = new bab(r18Var.y(r18Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        z9bVar = ne0Var;
                        break;
                }
            } else {
                z9bVar = b(r18Var.o(), r18Var);
            }
            if (z9bVar != null) {
                if (z9bVar.getType() == 1752331379) {
                    i4 = ((ne0) z9bVar).a();
                }
                int i6 = i5 + 1;
                int b = sp5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = z9bVar;
                i5 = i6;
            }
            r18Var.N(o2);
            r18Var.M(i3);
            i2 = 4;
        }
        return new n86(i, xp5.o(i5, objArr));
    }

    public final ie0 a(Class cls) {
        sn4 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            ie0 ie0Var = (ie0) listIterator.next();
            if (ie0Var.getClass() == cls) {
                return ie0Var;
            }
        }
        return null;
    }

    @Override // ie0
    public final int getType() {
        return this.b;
    }
}
