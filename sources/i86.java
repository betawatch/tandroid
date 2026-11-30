// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i86 implements pc0 {
    public final rb9 a;
    public final int b;

    public i86(int i, rb9 rb9Var) {
        this.b = i;
        this.a = rb9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static i86 b(int i, b08 b08Var) {
        pc0 ifbVar;
        String str;
        int i2 = 4;
        xyd.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = b08Var.c;
        int i4 = -2;
        int i5 = 0;
        while (b08Var.a() > 8) {
            int o = b08Var.o();
            int o2 = b08Var.b + b08Var.o();
            b08Var.M(o2);
            if (o != 1414744396) {
                uc0 uc0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            b08Var.O(i2);
                            int o3 = b08Var.o();
                            int o4 = b08Var.o();
                            b08Var.O(i2);
                            int o5 = b08Var.o();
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
                                hp4 hp4Var = new hp4();
                                hp4Var.z = o3;
                                hp4Var.A = o4;
                                hp4Var.s = lh7.n(str);
                                ifbVar = new ifb(new ip4(hp4Var));
                                break;
                            } else {
                                b00.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                ifbVar = uc0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = b08Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = b08Var.t();
                                    int o6 = b08Var.o();
                                    b08Var.O(6);
                                    int t3 = b08Var.t();
                                    String str3 = xec.a;
                                    int F = xec.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = b08Var.a() > 0 ? b08Var.t() : 0;
                                    hp4 hp4Var2 = new hp4();
                                    hp4Var2.s = lh7.n(str2);
                                    hp4Var2.M = t2;
                                    hp4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        hp4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        b08Var.k(0, t4, bArr);
                                        hp4Var2.v = op5.u(bArr);
                                    }
                                    ifbVar = new ifb(new ip4(hp4Var2));
                                    break;
                                } else {
                                    b00.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                bid.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(xec.K(i4)));
                            }
                            ifbVar = uc0Var;
                        }
                    case 1751742049:
                        int o7 = b08Var.o();
                        b08Var.O(8);
                        int o8 = b08Var.o();
                        int o9 = b08Var.o();
                        b08Var.O(i2);
                        b08Var.o();
                        b08Var.O(12);
                        ifbVar = new tc0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = b08Var.o();
                        b08Var.O(12);
                        b08Var.o();
                        int o11 = b08Var.o();
                        int o12 = b08Var.o();
                        b08Var.O(i2);
                        int o13 = b08Var.o();
                        int o14 = b08Var.o();
                        b08Var.O(i2);
                        uc0Var = new uc0(o10, o11, o12, o13, o14, b08Var.o());
                        ifbVar = uc0Var;
                        break;
                    case 1852994675:
                        ifbVar = new kfb(b08Var.y(b08Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        ifbVar = uc0Var;
                        break;
                }
            } else {
                ifbVar = b(b08Var.o(), b08Var);
            }
            if (ifbVar != null) {
                if (ifbVar.getType() == 1752331379) {
                    i4 = ((uc0) ifbVar).a();
                }
                int i6 = i5 + 1;
                int b = hp5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = ifbVar;
                i5 = i6;
            }
            b08Var.N(o2);
            b08Var.M(i3);
            i2 = 4;
        }
        return new i86(i, op5.o(i5, objArr));
    }

    public final pc0 a(Class cls) {
        mp5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            pc0 pc0Var = (pc0) listIterator.next();
            if (pc0Var.getClass() == cls) {
                return pc0Var;
            }
        }
        return null;
    }

    @Override // pc0
    public final int getType() {
        return this.b;
    }
}
