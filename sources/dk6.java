// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dk6 implements hf0 {
    public final up9 a;
    public final int b;

    public dk6(int i, up9 up9Var) {
        this.b = i;
        this.a = up9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static dk6 b(int i, td8 td8Var) {
        hf0 mvbVar;
        String str;
        int i2 = 4;
        l4g.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = td8Var.c;
        int i4 = -2;
        int i5 = 0;
        while (td8Var.a() > 8) {
            int o = td8Var.o();
            int o2 = td8Var.b + td8Var.o();
            td8Var.M(o2);
            if (o != 1414744396) {
                mf0 mf0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            td8Var.O(i2);
                            int o3 = td8Var.o();
                            int o4 = td8Var.o();
                            td8Var.O(i2);
                            int o5 = td8Var.o();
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
                                ax4 ax4Var = new ax4();
                                ax4Var.z = o3;
                                ax4Var.A = o4;
                                ax4Var.s = ht7.n(str);
                                mvbVar = new mvb(new bx4(ax4Var));
                                break;
                            } else {
                                g09.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                mvbVar = mf0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = td8Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = td8Var.t();
                                    int o6 = td8Var.o();
                                    td8Var.O(6);
                                    int t3 = td8Var.t();
                                    String str3 = ufe.a;
                                    int H = ufe.H(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = td8Var.a() > 0 ? td8Var.t() : 0;
                                    ax4 ax4Var2 = new ax4();
                                    ax4Var2.s = ht7.n(str2);
                                    ax4Var2.M = t2;
                                    ax4Var2.O = o6;
                                    if (str2.equals("audio/raw") && H != 0) {
                                        ax4Var2.P = H;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        td8Var.k(0, t4, bArr);
                                        ax4Var2.v = r06.u(bArr);
                                    }
                                    mvbVar = new mvb(new bx4(ax4Var2));
                                    break;
                                } else {
                                    g09.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                flf.g("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(ufe.M(i4)));
                            }
                            mvbVar = mf0Var;
                        }
                    case 1751742049:
                        int o7 = td8Var.o();
                        td8Var.O(8);
                        int o8 = td8Var.o();
                        int o9 = td8Var.o();
                        td8Var.O(i2);
                        td8Var.o();
                        td8Var.O(12);
                        mvbVar = new lf0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = td8Var.o();
                        td8Var.O(12);
                        td8Var.o();
                        int o11 = td8Var.o();
                        int o12 = td8Var.o();
                        td8Var.O(i2);
                        int o13 = td8Var.o();
                        int o14 = td8Var.o();
                        td8Var.O(i2);
                        mf0Var = new mf0(o10, o11, o12, o13, o14, td8Var.o());
                        mvbVar = mf0Var;
                        break;
                    case 1852994675:
                        mvbVar = new ovb(td8Var.y(td8Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        mvbVar = mf0Var;
                        break;
                }
            } else {
                mvbVar = b(td8Var.o(), td8Var);
            }
            if (mvbVar != null) {
                if (mvbVar.getType() == 1752331379) {
                    i4 = ((mf0) mvbVar).a();
                }
                int i6 = i5 + 1;
                int b = l06.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = mvbVar;
                i5 = i6;
            }
            td8Var.N(o2);
            td8Var.M(i3);
            i2 = 4;
        }
        return new dk6(i, r06.o(i5, objArr));
    }

    public final hf0 a(Class cls) {
        uv4 listIterator = this.a.listIterator(0);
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
