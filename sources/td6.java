// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class td6 implements yd0 {
    public final fi9 a;
    public final int b;

    public td6(int i, fi9 fi9Var) {
        this.b = i;
        this.a = fi9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static td6 b(int i, p68 p68Var) {
        yd0 mmbVar;
        String str;
        int i2 = 4;
        i7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = p68Var.c;
        int i4 = -2;
        int i5 = 0;
        while (p68Var.a() > 8) {
            int o = p68Var.o();
            int o2 = p68Var.b + p68Var.o();
            p68Var.M(o2);
            if (o != 1414744396) {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            p68Var.O(i2);
                            int o3 = p68Var.o();
                            int o4 = p68Var.o();
                            p68Var.O(i2);
                            int o5 = p68Var.o();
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
                                es4 es4Var = new es4();
                                es4Var.z = o3;
                                es4Var.A = o4;
                                es4Var.s = qm7.n(str);
                                mmbVar = new mmb(new fs4(es4Var));
                                break;
                            } else {
                                zs8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                mmbVar = de0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = p68Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = p68Var.t();
                                    int o6 = p68Var.o();
                                    p68Var.O(6);
                                    int t3 = p68Var.t();
                                    String str3 = gmc.a;
                                    int F = gmc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = p68Var.a() > 0 ? p68Var.t() : 0;
                                    es4 es4Var2 = new es4();
                                    es4Var2.s = qm7.n(str2);
                                    es4Var2.M = t2;
                                    es4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        es4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        p68Var.k(0, t4, bArr);
                                        es4Var2.v = wu5.u(bArr);
                                    }
                                    mmbVar = new mmb(new fs4(es4Var2));
                                    break;
                                } else {
                                    zs8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                zpd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(gmc.K(i4)));
                            }
                            mmbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = p68Var.o();
                        p68Var.O(8);
                        int o8 = p68Var.o();
                        int o9 = p68Var.o();
                        p68Var.O(i2);
                        p68Var.o();
                        p68Var.O(12);
                        mmbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = p68Var.o();
                        p68Var.O(12);
                        p68Var.o();
                        int o11 = p68Var.o();
                        int o12 = p68Var.o();
                        p68Var.O(i2);
                        int o13 = p68Var.o();
                        int o14 = p68Var.o();
                        p68Var.O(i2);
                        de0Var = new de0(o10, o11, o12, o13, o14, p68Var.o());
                        mmbVar = de0Var;
                        break;
                    case 1852994675:
                        mmbVar = new omb(p68Var.y(p68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        mmbVar = de0Var;
                        break;
                }
            } else {
                mmbVar = b(p68Var.o(), p68Var);
            }
            if (mmbVar != null) {
                if (mmbVar.getType() == 1752331379) {
                    i4 = ((de0) mmbVar).a();
                }
                int i6 = i5 + 1;
                int b = pu5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = mmbVar;
                i5 = i6;
            }
            p68Var.N(o2);
            p68Var.M(i3);
            i2 = 4;
        }
        return new td6(i, wu5.o(i5, objArr));
    }

    public final yd0 a(Class cls) {
        uu5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            yd0 yd0Var = (yd0) listIterator.next();
            if (yd0Var.getClass() == cls) {
                return yd0Var;
            }
        }
        return null;
    }

    @Override // yd0
    public final int getType() {
        return this.b;
    }
}
