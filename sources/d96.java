// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d96 implements pd0 {
    public final bc9 a;
    public final int b;

    public d96(int i, bc9 bc9Var) {
        this.b = i;
        this.a = bc9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static d96 b(int i, n08 n08Var) {
        pd0 rfbVar;
        String str;
        int i2 = 4;
        qzd.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = n08Var.c;
        int i4 = -2;
        int i5 = 0;
        while (n08Var.a() > 8) {
            int o = n08Var.o();
            int o2 = n08Var.b + n08Var.o();
            n08Var.M(o2);
            if (o != 1414744396) {
                ud0 ud0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            n08Var.O(i2);
                            int o3 = n08Var.o();
                            int o4 = n08Var.o();
                            n08Var.O(i2);
                            int o5 = n08Var.o();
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
                                mp4Var.s = hi7.n(str);
                                rfbVar = new rfb(new np4(mp4Var));
                                break;
                            } else {
                                b10.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                rfbVar = ud0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = n08Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = n08Var.t();
                                    int o6 = n08Var.o();
                                    n08Var.O(6);
                                    int t3 = n08Var.t();
                                    String str3 = ifc.a;
                                    int F = ifc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = n08Var.a() > 0 ? n08Var.t() : 0;
                                    mp4 mp4Var2 = new mp4();
                                    mp4Var2.s = hi7.n(str2);
                                    mp4Var2.M = t2;
                                    mp4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        mp4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        n08Var.k(0, t4, bArr);
                                        mp4Var2.v = kq5.u(bArr);
                                    }
                                    rfbVar = new rfb(new np4(mp4Var2));
                                    break;
                                } else {
                                    b10.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                rid.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ifc.K(i4)));
                            }
                            rfbVar = ud0Var;
                        }
                    case 1751742049:
                        int o7 = n08Var.o();
                        n08Var.O(8);
                        int o8 = n08Var.o();
                        int o9 = n08Var.o();
                        n08Var.O(i2);
                        n08Var.o();
                        n08Var.O(12);
                        rfbVar = new td0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = n08Var.o();
                        n08Var.O(12);
                        n08Var.o();
                        int o11 = n08Var.o();
                        int o12 = n08Var.o();
                        n08Var.O(i2);
                        int o13 = n08Var.o();
                        int o14 = n08Var.o();
                        n08Var.O(i2);
                        ud0Var = new ud0(o10, o11, o12, o13, o14, n08Var.o());
                        rfbVar = ud0Var;
                        break;
                    case 1852994675:
                        rfbVar = new tfb(n08Var.y(n08Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        rfbVar = ud0Var;
                        break;
                }
            } else {
                rfbVar = b(n08Var.o(), n08Var);
            }
            if (rfbVar != null) {
                if (rfbVar.getType() == 1752331379) {
                    i4 = ((ud0) rfbVar).a();
                }
                int i6 = i5 + 1;
                int b = dq5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = rfbVar;
                i5 = i6;
            }
            n08Var.N(o2);
            n08Var.M(i3);
            i2 = 4;
        }
        return new d96(i, kq5.o(i5, objArr));
    }

    public final pd0 a(Class cls) {
        iq5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            pd0 pd0Var = (pd0) listIterator.next();
            if (pd0Var.getClass() == cls) {
                return pd0Var;
            }
        }
        return null;
    }

    @Override // pd0
    public final int getType() {
        return this.b;
    }
}
