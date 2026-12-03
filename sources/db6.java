// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class db6 implements md0 {
    public final te9 a;
    public final int b;

    public db6(int i, te9 te9Var) {
        this.b = i;
        this.a = te9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static db6 b(int i, d38 d38Var) {
        md0 nibVar;
        String str;
        int i2 = 4;
        f3e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = d38Var.c;
        int i4 = -2;
        int i5 = 0;
        while (d38Var.a() > 8) {
            int o = d38Var.o();
            int o2 = d38Var.b + d38Var.o();
            d38Var.M(o2);
            if (o != 1414744396) {
                rd0 rd0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            d38Var.O(i2);
                            int o3 = d38Var.o();
                            int o4 = d38Var.o();
                            d38Var.O(i2);
                            int o5 = d38Var.o();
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
                                cr4 cr4Var = new cr4();
                                cr4Var.z = o3;
                                cr4Var.A = o4;
                                cr4Var.s = jk7.n(str);
                                nibVar = new nib(new dr4(cr4Var));
                                break;
                            } else {
                                z00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                nibVar = rd0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = d38Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = d38Var.t();
                                    int o6 = d38Var.o();
                                    d38Var.O(6);
                                    int t3 = d38Var.t();
                                    String str3 = hic.a;
                                    int F = hic.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = d38Var.a() > 0 ? d38Var.t() : 0;
                                    cr4 cr4Var2 = new cr4();
                                    cr4Var2.s = jk7.n(str2);
                                    cr4Var2.M = t2;
                                    cr4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        cr4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        d38Var.k(0, t4, bArr);
                                        cr4Var2.v = js5.u(bArr);
                                    }
                                    nibVar = new nib(new dr4(cr4Var2));
                                    break;
                                } else {
                                    z00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                bmd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(hic.K(i4)));
                            }
                            nibVar = rd0Var;
                        }
                    case 1751742049:
                        int o7 = d38Var.o();
                        d38Var.O(8);
                        int o8 = d38Var.o();
                        int o9 = d38Var.o();
                        d38Var.O(i2);
                        d38Var.o();
                        d38Var.O(12);
                        nibVar = new qd0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = d38Var.o();
                        d38Var.O(12);
                        d38Var.o();
                        int o11 = d38Var.o();
                        int o12 = d38Var.o();
                        d38Var.O(i2);
                        int o13 = d38Var.o();
                        int o14 = d38Var.o();
                        d38Var.O(i2);
                        rd0Var = new rd0(o10, o11, o12, o13, o14, d38Var.o());
                        nibVar = rd0Var;
                        break;
                    case 1852994675:
                        nibVar = new pib(d38Var.y(d38Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        nibVar = rd0Var;
                        break;
                }
            } else {
                nibVar = b(d38Var.o(), d38Var);
            }
            if (nibVar != null) {
                if (nibVar.getType() == 1752331379) {
                    i4 = ((rd0) nibVar).a();
                }
                int i6 = i5 + 1;
                int b = cs5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = nibVar;
                i5 = i6;
            }
            d38Var.N(o2);
            d38Var.M(i3);
            i2 = 4;
        }
        return new db6(i, js5.o(i5, objArr));
    }

    public final md0 a(Class cls) {
        hs5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            md0 md0Var = (md0) listIterator.next();
            if (md0Var.getClass() == cls) {
                return md0Var;
            }
        }
        return null;
    }

    @Override // md0
    public final int getType() {
        return this.b;
    }
}
