// default package

import android.util.Pair;
import j$.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.video.HevcConfigurationBox;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class g01 {
    public static final Pair a = new Pair(0, 10);

    static {
        vr5.w((byte) -66, (byte) 122, (byte) -49, (byte) -53, (byte) -105, (byte) -87, (byte) 66, (byte) -24, (byte) -100, (byte) 113, (byte) -103, (byte) -108, (byte) -111, (byte) -29, (byte) -81, (byte) -84);
    }

    public static ByteBuffer a(qq4 qq4Var) {
        List list = qq4Var.w;
        a7i.e("csd-0 and/or csd-1 not found in the format for avcC box.", list.size() >= 2);
        byte[] bArr = (byte[]) list.get(0);
        a7i.e("csd-0 is empty for avcC box.", bArr.length > 0);
        byte[] bArr2 = (byte[]) list.get(1);
        a7i.e("csd-1 is empty for avcC box.", bArr2.length > 0);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        ByteBuffer wrap2 = ByteBuffer.wrap(bArr2);
        ByteBuffer allocate = ByteBuffer.allocate(wrap2.limit() + wrap.limit() + ws7.d3);
        allocate.put((byte) 1);
        wd9 a2 = f0h.a(wrap);
        a7i.e("SPS data not found in csd0 for avcC box.", !a2.isEmpty());
        ByteBuffer byteBuffer = (ByteBuffer) a2.get(0);
        int remaining = byteBuffer.remaining();
        byte[] bArr3 = new byte[remaining];
        byteBuffer.get(bArr3);
        byteBuffer.rewind();
        co7 k = jpg.k(0, remaining, bArr3);
        allocate.put((byte) k.a);
        allocate.put((byte) k.b);
        allocate.put((byte) k.c);
        allocate.put((byte) -1);
        allocate.put((byte) -31);
        allocate.putShort((short) byteBuffer.remaining());
        allocate.put(byteBuffer);
        byteBuffer.rewind();
        wd9 a3 = f0h.a(wrap2);
        a7i.p("PPS data not found in csd1 for avcC box.", !a3.isEmpty());
        allocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) a3.get(0);
        allocate.putShort((short) byteBuffer2.remaining());
        allocate.put(byteBuffer2);
        byteBuffer2.rewind();
        allocate.flip();
        return f4h.c("avcC", allocate);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ByteBuffer b(qq4 qq4Var) {
        char c;
        int i;
        int i2;
        ByteBuffer c2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = qq4Var.t;
        String str2 = qq4Var.l;
        List list = qq4Var.w;
        str.getClass();
        byte b = 8;
        char c3 = 1;
        r14 = true;
        boolean z = true;
        int i7 = 0;
        switch (str.hashCode()) {
            case -1851077871:
                if (str.equals("video/dolby-vision")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1662735862:
                if (str.equals("video/av01")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1003765268:
                if (str.equals("audio/vorbis")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1331836563:
                if (str.equals("video/apv")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1504698186:
                if (str.equals("audio/iamf")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                Pair h = h(qq4Var);
                a7i.l(h, "Can't identify Dolby vision profile");
                ByteBuffer k = ((Integer) h.first).intValue() <= 8 ? k(qq4Var) : a(qq4Var);
                int intValue = ((Integer) h.first).intValue();
                int intValue2 = ((Integer) h.second).intValue();
                byte[] bArr = zk2.a;
                byte[] bArr2 = new byte[24];
                if (intValue == 8) {
                    i = 4;
                    i2 = 0;
                } else if (intValue == 9) {
                    i = 2;
                    i2 = 1;
                } else {
                    i = 0;
                    i2 = 0;
                }
                bArr2[0] = 1;
                bArr2[1] = 0;
                byte b2 = (byte) ((intValue & ws7.K1) << 1);
                bArr2[2] = b2;
                bArr2[2] = (byte) ((b2 | ((intValue2 >> 5) & 1)) & ws7.d4);
                byte b3 = (byte) ((intValue2 & 31) << 3);
                bArr2[3] = b3;
                byte b4 = (byte) (b3 | 4);
                bArr2[3] = b4;
                byte b5 = b4;
                bArr2[3] = b5;
                bArr2[3] = (byte) (b5 | 1);
                byte b6 = (byte) (i << 4);
                bArr2[4] = b6;
                bArr2[4] = (byte) (b6 | (i2 << 2));
                int intValue3 = ((Integer) h.first).intValue();
                if (intValue3 == 5) {
                    c2 = f4h.c("dvcC", ByteBuffer.wrap(bArr2));
                } else {
                    if (intValue3 != 8 && intValue3 != 9) {
                        qf6.j(loa.k(intValue3, "Unsupported Dolby Vision profile "));
                        return null;
                    }
                    c2 = f4h.c("dvvC", ByteBuffer.wrap(bArr2));
                }
                return f4h.a(k, c2);
            case 1:
                ByteBuffer allocate = ByteBuffer.allocate(7);
                allocate.put("    ".getBytes(StandardCharsets.UTF_8));
                allocate.put((byte) 0);
                Pair pair = a;
                if (str2 != null) {
                    List p0 = k49.L('.').p0(str2);
                    if (p0.size() >= 3) {
                        try {
                            pair = new Pair(Integer.valueOf(Integer.parseInt((String) p0.get(1))), Integer.valueOf(Integer.parseInt((String) p0.get(2))));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                allocate.put(((Integer) pair.second).byteValue());
                allocate.put(((Integer) pair.first).byteValue());
                allocate.flip();
                return f4h.c("d263", allocate);
            case 2:
                return f4h.c("av1C", ByteBuffer.wrap((byte[]) list.get(0)));
            case 3:
                return k(qq4Var);
            case 4:
                return d((short) -31745);
            case 5:
            case 6:
                return f(qq4Var);
            case 7:
                return ByteBuffer.allocate(0);
            case '\b':
                return f(qq4Var);
            case '\t':
                a7i.e("csd-0 is not found in the format for apvC box", !list.isEmpty());
                byte[] bArr3 = (byte[]) list.get(0);
                a7i.e("csd-0 is empty for apvC box.", bArr3.length > 0);
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr3.length + 4);
                allocate2.putInt(0);
                allocate2.put(bArr3);
                allocate2.flip();
                return f4h.c("apvC", allocate2);
            case '\n':
                return a(qq4Var);
            case 11:
                return d((short) -32257);
            case '\f':
                a7i.c(list.size(), "Expected only 1 byte array of initialization data for IAMF codec, but found %s.", list.size() == 1);
                ByteBuffer wrap = ByteBuffer.wrap((byte[]) list.get(0));
                int remaining = wrap.remaining();
                if (remaining < 0) {
                    qf6.j("Value must be non-negative.");
                    return null;
                }
                int i8 = remaining;
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    i8 >>>= 7;
                    if (i8 == 0) {
                        byte[] bArr4 = new byte[i10];
                        int i11 = remaining;
                        while (true) {
                            byte b7 = (byte) (i11 & ws7.K1);
                            i11 >>>= 7;
                            if (i11 != 0) {
                                b7 = (byte) (b7 | 128);
                            }
                            int i12 = i7 + 1;
                            bArr4[i7] = b7;
                            if (i11 == 0) {
                                ByteBuffer allocate3 = ByteBuffer.allocate(i9 + 2 + remaining);
                                allocate3.put((byte) 1);
                                allocate3.put(bArr4);
                                allocate3.put(wrap);
                                allocate3.flip();
                                return f4h.c("iacb", allocate3);
                            }
                            i7 = i12;
                        }
                    } else {
                        i9 = i10;
                    }
                }
            case '\r':
                a7i.e("csd-0 not found in the format for dOps box.", !list.isEmpty());
                byte[] bArr5 = zk2.a;
                a7i.e("csd-0 must be present for Opus.", !list.isEmpty());
                byte[] bArr6 = (byte[]) list.get(0);
                a7i.f(bArr6.length >= 8);
                h48 h48Var = new h48(bArr6);
                int length = bArr6.length;
                String y = h48Var.y(8, StandardCharsets.UTF_8);
                if (y.equals("AOPUSHDR")) {
                    a7i.f(bArr6.length >= 24);
                    long p = h48Var.p();
                    a7i.f(16 + p <= ((long) bArr6.length));
                    length = (int) p;
                    i3 = 16;
                } else {
                    a7i.f(y.equals("OpusHead"));
                    i3 = 0;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr6, i3, length + i3);
                a7i.f(copyOfRange.length >= 8);
                ByteBuffer allocate4 = ByteBuffer.allocate(copyOfRange.length);
                allocate4.put(copyOfRange, 8, copyOfRange.length - 8);
                if (allocate4.get(0) != 0 && allocate4.get(0) != 1) {
                    z = false;
                }
                a7i.q(z);
                allocate4.put(0, (byte) 0);
                allocate4.flip();
                return f4h.c("dOps", allocate4);
            case 14:
                jm2 jm2Var = qq4Var.L;
                a7i.e("csd-0 is not found in the format for vpcC box", !list.isEmpty());
                byte[] bArr7 = (byte[]) list.get(0);
                a7i.e("csd-0 for vp9 is invalid.", bArr7.length > 3);
                if (h1i.c(bArr7) == 16777216) {
                    return f4h.c("vpcC", ByteBuffer.wrap(bArr7));
                }
                ByteBuffer allocate5 = ByteBuffer.allocate(ws7.d3);
                allocate5.putInt(16777216);
                if (jm2Var == null || (i4 = jm2Var.b) == -1) {
                    i4 = 0;
                }
                byte b8 = 0;
                byte b9 = 0;
                byte b10 = 10;
                for (int i13 = 0; i13 < bArr7.length; i13 += 3) {
                    byte b11 = bArr7[i13];
                    int i14 = i13 + 2;
                    if (b11 == 1) {
                        b8 = bArr7[i14];
                    } else if (b11 == 2) {
                        b10 = bArr7[i14];
                    } else if (b11 == 3) {
                        b = bArr7[i14];
                    } else if (b11 == 4) {
                        b9 = bArr7[i14];
                    }
                }
                ByteBuffer allocate6 = ByteBuffer.allocate(3);
                allocate6.put(b8);
                allocate6.put(b10);
                allocate6.put((byte) ((b << 4) | (b9 << 1) | i4));
                allocate6.flip();
                allocate5.put(allocate6);
                if (jm2Var != null) {
                    int i15 = jm2Var.a;
                    char c4 = i15 != 2 ? i15 != 6 ? (char) 1 : '\t' : (char) 5;
                    i5 = jm2.d(jm2Var.c);
                    i6 = i15 != 2 ? i15 != 6 ? 1 : 9 : 6;
                    c3 = c4;
                } else {
                    i5 = 1;
                    i6 = 1;
                }
                allocate5.put((byte) c3);
                allocate5.put((byte) i5);
                allocate5.put((byte) i6);
                allocate5.putShort((short) 0);
                allocate5.flip();
                return f4h.c("vpcC", allocate5);
            default:
                qf6.j("Unsupported format: ".concat(str));
                return null;
        }
    }

    public static String c(qq4 qq4Var) {
        String str;
        int i;
        str = qq4Var.t;
        i = qq4Var.Q;
        str.getClass();
        switch (str) {
            case "video/dolby-vision":
                Pair h = h(qq4Var);
                a7i.l(h, "Dolby Vision profile and level is not found.");
                int intValue = ((Integer) h.first).intValue();
                if (intValue == 5) {
                    return "dvh1";
                }
                if (intValue == 8) {
                    return "hvc1";
                }
                if (intValue == 9) {
                    return "avc1";
                }
                throw new IllegalArgumentException("Unsupported profile " + h.first + " for format: " + str);
            case "video/3gpp":
                return "s263";
            case "video/av01":
                return "av01";
            case "video/hevc":
                return "hvc1";
            case "audio/amr-wb":
                return "sawb";
            case "audio/vorbis":
            case "audio/mp4a-latm":
                return "mp4a";
            case "audio/raw":
                if (i == 2) {
                    return "sowt";
                }
                if (i == 268435456) {
                    return "twos";
                }
                qf6.j(loa.k(i, "Unsupported PCM encoding: "));
                return null;
            case "video/mp4v-es":
                return "mp4v-es";
            case "video/apv":
                return "apv1";
            case "video/avc":
                return "avc1";
            case "audio/3gpp":
                return "samr";
            case "audio/iamf":
                return "iamf";
            case "audio/opus":
                return "Opus";
            case "video/x-vnd.on2.vp9":
                return "vp09";
            default:
                qf6.j("Unsupported format: ".concat(str));
                return null;
        }
    }

    public static ByteBuffer d(short s) {
        ByteBuffer allocate = ByteBuffer.allocate(ws7.d3);
        allocate.put("    ".getBytes(StandardCharsets.UTF_8));
        allocate.put((byte) 0);
        allocate.putShort(s);
        allocate.put((byte) 0);
        allocate.put((byte) 1);
        allocate.flip();
        return f4h.c("damr", allocate);
    }

    public static ByteBuffer e(long j, long j2) {
        ByteBuffer allocate = ByteBuffer.allocate(20);
        allocate.putLong(j);
        allocate.putLong(j2);
        allocate.putShort((short) 1);
        allocate.putShort((short) 0);
        allocate.flip();
        return allocate;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ByteBuffer f(qq4 qq4Var) {
        ByteBuffer wrap;
        Byte b;
        List list = qq4Var.w;
        a7i.e("csd-0 not found in the format for esds box.", !list.isEmpty());
        byte[] bArr = (byte[]) list.get(0);
        a7i.e("csd-0 is empty for esds box.", bArr.length > 0);
        String str = qq4Var.t;
        str.getClass();
        if (str.equals("audio/vorbis")) {
            byte[] bArr2 = zk2.a;
            a7i.e("csd-0 and csd-1 must be present for Vorbis.", list.size() > 1);
            byte[] bArr3 = (byte[]) list.get(0);
            byte[] bArr4 = (byte[]) list.get(1);
            int length = bArr3.length;
            int length2 = bArr4.length;
            int i = length / ws7.d4;
            byte[] bArr5 = new byte[i + 1];
            Arrays.fill(bArr5, (byte) -1);
            bArr5[i] = (byte) (length % ws7.d4);
            byte[] bArr6 = {23};
            Arrays.fill(bArr6, (byte) -1);
            wrap = ByteBuffer.allocate(i + 3 + length + 23 + length2);
            wrap.put((byte) 2);
            wrap.put(bArr5);
            wrap.put(bArr6);
            wrap.put(bArr3);
            wrap.put(new byte[]{3, 118, 111, 114, 98, 105, 115, 7, 0, 0, 0, 97, 110, 100, 114, 111, 105, 100, 0, 0, 0, 0, 1});
            wrap.put(bArr4);
            wrap.flip();
        } else {
            wrap = ByteBuffer.wrap(bArr);
        }
        int i2 = qq4Var.j;
        int i3 = qq4Var.i;
        boolean m = rj7.m(str);
        int remaining = wrap.remaining();
        ByteBuffer i4 = i(remaining);
        ByteBuffer i5 = i(i4.remaining() + remaining + 14);
        ByteBuffer i6 = i(i5.remaining() + i4.remaining() + remaining + 21);
        ByteBuffer allocate = ByteBuffer.allocate(remaining + ws7.d3);
        allocate.putInt(0);
        allocate.put((byte) 3);
        allocate.put(i6);
        allocate.putShort((short) 0);
        allocate.put(m ? (byte) 31 : (byte) 0);
        allocate.put((byte) 4);
        allocate.put(i5);
        switch (str) {
            case "audio/vorbis":
                b = (byte) -35;
                break;
            case "audio/mp4a-latm":
                b = (byte) 64;
                break;
            case "video/mp4v-es":
                b = (byte) 32;
                break;
            default:
                b = null;
                break;
        }
        b.getClass();
        allocate.put(b.byteValue());
        allocate.put((byte) ((m ? 16 : 20) | 1));
        allocate.putShort((short) (((m ? 96000 : 768) >> 8) & 65535));
        allocate.put((byte) 0);
        if (i2 == -1) {
            i2 = 0;
        }
        allocate.putInt(i2);
        allocate.putInt(i3 != -1 ? i3 : 0);
        allocate.put((byte) 5);
        allocate.put(i4);
        allocate.put(wrap);
        wrap.rewind();
        allocate.put((byte) 6);
        allocate.put((byte) 1);
        allocate.put((byte) 2);
        allocate.flip();
        return f4h.c("esds", allocate);
    }

    public static ByteBuffer g() {
        ArrayList arrayList = new ArrayList();
        String str = pjf.a;
        arrayList.add(ByteBuffer.wrap("isom".getBytes(StandardCharsets.UTF_8)));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(131072);
        allocate.flip();
        arrayList.add(allocate);
        String[] strArr = {"isom", "iso2", "mp41"};
        for (int i = 0; i < 3; i++) {
            arrayList.add(ByteBuffer.wrap(strArr[i].getBytes(StandardCharsets.UTF_8)));
        }
        return f4h.b("ftyp", arrayList);
    }

    public static Pair h(qq4 qq4Var) {
        String str = qq4Var.l;
        a7i.l(str, "Codec string is null for Dolby Vision format.");
        List p0 = k49.L('.').p0(str);
        if (p0.size() < 3) {
            log.g("Boxes", "Invalid Dolby Vision codec string: ".concat(str));
            return null;
        }
        return Pair.create(Integer.valueOf(Integer.parseInt((String) p0.get(1))), Integer.valueOf(Integer.parseInt((String) p0.get(2))));
    }

    public static ByteBuffer i(int i) {
        ArrayDeque arrayDeque = new ArrayDeque();
        int i2 = 0;
        while (true) {
            arrayDeque.push(Byte.valueOf((byte) (i2 | (i & ws7.K1))));
            i >>= 7;
            if (i <= 0) {
                break;
            }
            i2 = 128;
        }
        ByteBuffer allocate = ByteBuffer.allocate(arrayDeque.size());
        while (!arrayDeque.isEmpty()) {
            allocate.put(((Byte) arrayDeque.removeFirst()).byteValue());
        }
        allocate.flip();
        return allocate;
    }

    public static ByteBuffer j(String str, String str2) {
        ByteBuffer allocate = ByteBuffer.allocate(ws7.d3);
        allocate.putInt(0);
        allocate.putInt(0);
        String str3 = pjf.a;
        Charset charset = StandardCharsets.UTF_8;
        allocate.put(str.getBytes(charset));
        allocate.putInt(0);
        allocate.putInt(0);
        allocate.putInt(0);
        allocate.put(str2.getBytes(charset));
        allocate.put((byte) 0);
        allocate.flip();
        return f4h.c("hdlr", allocate);
    }

    public static ByteBuffer k(qq4 qq4Var) {
        List list = qq4Var.w;
        a7i.e("csd-0 not found in the format for hvcC box.", !list.isEmpty());
        byte[] bArr = (byte[]) list.get(0);
        a7i.e("csd-0 is empty for hvcC box.", bArr.length > 0);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        ByteBuffer allocate = ByteBuffer.allocate(wrap.limit() + ws7.d3);
        wd9 a2 = f0h.a(wrap);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < a2.d; i++) {
            ByteBuffer byteBuffer = (ByteBuffer) a2.get(i);
            ByteBuffer allocate2 = ByteBuffer.allocate(byteBuffer.limit());
            int i2 = 0;
            for (int i3 = 0; i3 < byteBuffer.limit(); i3++) {
                if (byteBuffer.get(i3) != 3 || i2 < 2) {
                    allocate2.put(byteBuffer.get(i3));
                }
                i2 = byteBuffer.get(i3) == 0 ? i2 + 1 : 0;
            }
            allocate2.flip();
            arrayList.add(allocate2);
        }
        allocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) arrayList.get(0);
        if (byteBuffer2.get(byteBuffer2.position()) != 64) {
            qf6.j("First NALU in csd-0 is not the VPS.");
            return null;
        }
        allocate.put(byteBuffer2.get(6));
        allocate.putInt(byteBuffer2.getInt(7));
        allocate.putInt(byteBuffer2.getInt(11));
        allocate.putShort(byteBuffer2.getShort(15));
        allocate.put(byteBuffer2.get(17));
        allocate.putShort((short) -4096);
        allocate.put((byte) -4);
        int i4 = a2.d;
        ByteBuffer byteBuffer3 = (ByteBuffer) a2.get(1);
        int remaining = byteBuffer3.remaining();
        byte[] bArr2 = new byte[remaining];
        byteBuffer3.get(bArr2);
        byteBuffer3.rewind();
        zn7 i5 = jpg.i(bArr2, 0, remaining, null);
        byte b = (byte) (i5.c | ws7.a4);
        byte b2 = (byte) (i5.d | ws7.W3);
        byte b3 = (byte) (i5.e | ws7.W3);
        allocate.put(b);
        allocate.put(b2);
        allocate.put(b3);
        allocate.putShort((short) 0);
        allocate.put((byte) 15);
        allocate.put((byte) i4);
        for (int i6 = 0; i6 < i4; i6++) {
            ByteBuffer byteBuffer4 = (ByteBuffer) a2.get(i6);
            allocate.put((byte) ((byteBuffer4.get(0) >> 1) & 63));
            allocate.putShort((short) 1);
            allocate.putShort((short) byteBuffer4.limit());
            allocate.put(byteBuffer4);
        }
        allocate.flip();
        return f4h.c(HevcConfigurationBox.TYPE, allocate);
    }

    public static ByteBuffer l(ArrayList arrayList, r7g r7gVar) {
        ByteBuffer c;
        ByteBuffer b;
        long j;
        int i;
        String str;
        String str2;
        HashSet hashSet;
        int i2;
        HashMap hashMap;
        int i3;
        int i4;
        long j2;
        ByteBuffer byteBuffer;
        long j3;
        int i5;
        ByteBuffer allocate;
        int i6;
        int i7;
        ByteBuffer c2;
        char c3;
        ByteBuffer c4;
        ByteBuffer b2;
        String str3;
        String str4;
        String str5;
        ByteBuffer byteBuffer2;
        ByteBuffer b3;
        int i8;
        int i9;
        HashMap hashMap2;
        byte[] k0;
        long j4;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        int i10;
        ByteBuffer allocate2;
        short s;
        short s2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ByteBuffer byteBuffer5;
        ByteBuffer allocate3;
        ArrayList arrayList4 = arrayList;
        nl7 nl7Var = (nl7) r7gVar.d;
        HashSet hashSet2 = (HashSet) r7gVar.c;
        int i11 = (int) nl7Var.a;
        int i12 = (int) nl7Var.b;
        long j5 = Long.MAX_VALUE;
        for (int i13 = 0; i13 < arrayList4.size(); i13++) {
            d8f d8fVar = (d8f) arrayList4.get(i13);
            if (!d8fVar.c.isEmpty()) {
                j5 = Math.min(((e21) d8fVar.c.get(0)).a, j5);
            }
        }
        if (j5 == Long.MAX_VALUE) {
            j5 = -9223372036854775807L;
        }
        if (j5 == -9223372036854775807L) {
            return ByteBuffer.allocate(0);
        }
        HashMap hashMap3 = new HashMap();
        int i14 = 1;
        for (int i15 = 0; i15 < arrayList4.size(); i15++) {
            d8f d8fVar2 = (d8f) arrayList4.get(i15);
            if (!d8fVar2.c.isEmpty()) {
                hashMap3.put(Integer.valueOf(d8fVar2.a), Integer.valueOf(i14));
                i14++;
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int i16 = 1;
        long j6 = 0;
        long j7 = 0;
        int i17 = 0;
        while (true) {
            int i18 = 4;
            if (i17 >= arrayList4.size()) {
                HashSet hashSet3 = hashSet2;
                ArrayList arrayList7 = arrayList5;
                int i19 = i16;
                ByteBuffer allocate4 = ByteBuffer.allocate(ws7.d3);
                allocate4.putInt(0);
                allocate4.putInt(i11);
                allocate4.putInt(i12);
                allocate4.putInt(10000);
                allocate4.putInt((int) n(j6, 10000L));
                allocate4.putInt(65536);
                allocate4.putShort((short) 256);
                allocate4.putShort((short) 0);
                allocate4.putInt(0);
                allocate4.putInt(0);
                int[] iArr = {65536, 0, 0, 0, 65536, 0, 0, 0, TLObject.FLAG_30};
                for (int i20 = 0; i20 < 9; i20++) {
                    allocate4.putInt(iArr[i20]);
                }
                for (int i21 = 0; i21 < 6; i21++) {
                    allocate4.putInt(0);
                }
                allocate4.putInt(i19);
                allocate4.flip();
                ByteBuffer c5 = f4h.c("mvhd", allocate4);
                kl7 kl7Var = (kl7) r7gVar.b;
                if (kl7Var == null) {
                    c = ByteBuffer.allocate(0);
                } else {
                    Object[] objArr = {Float.valueOf(kl7Var.a), Float.valueOf(kl7Var.b)};
                    String str6 = pjf.a;
                    String format = String.format(Locale.US, "%+.4f%+.4f/", objArr);
                    ByteBuffer allocate5 = ByteBuffer.allocate(format.length() + 4);
                    allocate5.putShort((short) (allocate5.capacity() - 4));
                    allocate5.putShort((short) 5575);
                    allocate5.put(format.getBytes(StandardCharsets.UTF_8));
                    a7i.q(allocate5.limit() == allocate5.capacity());
                    allocate5.flip();
                    c = f4h.c("udta", f4h.d(new byte[]{-87, 120, 121, 122}, allocate5));
                }
                if (hashSet3.isEmpty()) {
                    b = ByteBuffer.allocate(0);
                } else {
                    ByteBuffer j8 = j("mdta", "");
                    ArrayList arrayList8 = new ArrayList(hashSet3);
                    int i22 = 0;
                    for (int i23 = 0; i23 < arrayList8.size(); i23++) {
                        i22 += ((eq6) arrayList8.get(i23)).a.length() + 8;
                    }
                    ByteBuffer allocate6 = ByteBuffer.allocate(i22 + 8);
                    allocate6.putInt(0);
                    allocate6.putInt(arrayList8.size());
                    for (int i24 = 0; i24 < arrayList8.size(); i24++) {
                        String str7 = ((eq6) arrayList8.get(i24)).a;
                        String str8 = pjf.a;
                        allocate6.put(f4h.c("mdta", ByteBuffer.wrap(str7.getBytes(StandardCharsets.UTF_8))));
                    }
                    allocate6.flip();
                    ByteBuffer c6 = f4h.c("keys", allocate6);
                    ArrayList arrayList9 = new ArrayList(hashSet3);
                    int i25 = 0;
                    for (int i26 = 0; i26 < arrayList9.size(); i26++) {
                        i25 += ((eq6) arrayList9.get(i26)).b.length + 24;
                    }
                    ByteBuffer allocate7 = ByteBuffer.allocate(i25);
                    int i27 = 0;
                    while (i27 < arrayList9.size()) {
                        int i28 = i27 + 1;
                        eq6 eq6Var = (eq6) arrayList9.get(i27);
                        ByteBuffer allocate8 = ByteBuffer.allocate(eq6Var.b.length + 8);
                        allocate8.putInt(eq6Var.d);
                        allocate8.putInt(eq6Var.c);
                        allocate8.put(eq6Var.b);
                        allocate8.flip();
                        ByteBuffer c7 = f4h.c("data", allocate8);
                        allocate7.putInt(c7.remaining() + 8);
                        allocate7.putInt(i28);
                        allocate7.put(c7);
                        i27 = i28;
                    }
                    allocate7.flip();
                    b = f4h.b("meta", Arrays.asList(j8, c6, f4h.c("ilst", allocate7)));
                }
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(c5);
                arrayList10.add(c);
                arrayList10.add(b);
                arrayList10.addAll(arrayList7);
                return f4h.b("moov", arrayList10);
            }
            d8f d8fVar3 = (d8f) arrayList4.get(i17);
            if (d8fVar3.c.isEmpty()) {
                i9 = i12;
                hashSet = hashSet2;
                i8 = i11;
                hashMap2 = hashMap3;
                arrayList2 = arrayList5;
                j = j5;
                i = i17;
                arrayList3 = arrayList6;
            } else {
                qq4 qq4Var = d8fVar3.b;
                ArrayList arrayList11 = d8fVar3.c;
                j = j5;
                if ((Objects.equals(qq4Var.t, "video/av01") || Objects.equals(d8fVar3.b.t, "video/x-vnd.on2.vp9")) && qq4Var.w.isEmpty()) {
                    pq4 a2 = qq4Var.a();
                    byte[] bArr = d8fVar3.j;
                    bArr.getClass();
                    a2.v = vr5.u(bArr);
                    qq4Var = new qq4(a2);
                }
                String str9 = qq4Var.d;
                int i29 = qq4Var.B;
                int i30 = qq4Var.A;
                String str10 = str9;
                String str11 = qq4Var.t;
                if (str10 == null) {
                    i = i17;
                    str2 = "meta";
                    str = null;
                } else {
                    Locale forLanguageTag = Locale.forLanguageTag(str10);
                    if (!forLanguageTag.getISO3Language().isEmpty()) {
                        str10 = forLanguageTag.getISO3Language();
                    }
                    i = i17;
                    str = str10;
                    str2 = "meta";
                }
                int a3 = d8fVar3.a();
                String str12 = str;
                int i31 = i16;
                long j9 = d8fVar3.k;
                hashSet = hashSet2;
                ArrayList arrayList12 = arrayList6;
                ArrayList arrayList13 = new ArrayList(arrayList11.size());
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = new ArrayList(arrayList11.size());
                int i32 = i12;
                if (arrayList11.isEmpty()) {
                    i2 = i11;
                    hashMap = hashMap3;
                    i3 = i29;
                    i4 = i30;
                } else {
                    long j10 = j7;
                    boolean z = false;
                    int i33 = 0;
                    while (i33 < arrayList11.size()) {
                        boolean z2 = z;
                        long j11 = ((e21) arrayList11.get(i33)).a;
                        arrayList13.add(Long.valueOf(j11));
                        z = j11 < j10 ? true : z2;
                        i33++;
                        j10 = j11;
                    }
                    if (z) {
                        Collections.sort(arrayList13);
                    }
                    long longValue = ((Long) arrayList13.get(0)).longValue();
                    i2 = i11;
                    int i34 = 1;
                    while (true) {
                        hashMap = hashMap3;
                        if (i34 >= arrayList13.size()) {
                            break;
                        }
                        ArrayList arrayList16 = arrayList13;
                        long longValue2 = ((Long) arrayList13.get(i34)).longValue();
                        int i35 = i29;
                        int i36 = i30;
                        long j12 = a3;
                        long n = n(longValue2, j12) - n(longValue, j12);
                        a7i.p("Only 32-bit sample duration is allowed", n <= 2147483647L);
                        i34 = zo6.h((int) n, i34, 1, arrayList15);
                        longValue = longValue2;
                        hashMap3 = hashMap;
                        arrayList13 = arrayList16;
                        i29 = i35;
                        i30 = i36;
                    }
                    i3 = i29;
                    i4 = i30;
                    if (j9 != -9223372036854775807L) {
                        long j13 = a3;
                        j2 = n(j9, j13) - n(longValue, j13);
                        a7i.p("Only 32-bit sample duration is allowed", j2 <= 2147483647L);
                    } else {
                        j2 = -1;
                    }
                    int i37 = (int) j2;
                    if (i37 == -1) {
                        i37 = arrayList15.size() < 2 ? 0 : ((Integer) m1i.c(arrayList15)).intValue();
                    }
                    arrayList15.add(Integer.valueOf(i37));
                }
                long j14 = j7;
                for (int i38 = 0; i38 < arrayList15.size(); i38++) {
                    j14 += ((Integer) arrayList15.get(i38)).intValue();
                }
                long j15 = arrayList11.isEmpty() ? j7 : ((e21) arrayList11.get(0)).a;
                long g0 = pjf.g0(j14, 1000000L, d8fVar3.a(), RoundingMode.HALF_UP);
                long j16 = j14;
                if (j15 < j7) {
                    g0 -= Math.abs(j15);
                }
                int h = rj7.h(str11);
                ByteBuffer allocate9 = ByteBuffer.allocate((arrayList15.size() << 3) + ws7.d3);
                allocate9.putInt(0);
                int position = allocate9.position();
                allocate9.putInt(0);
                long j17 = j15;
                int i39 = -1;
                int i40 = 0;
                int i41 = 0;
                long j18 = -1;
                while (i40 < arrayList15.size()) {
                    int intValue = ((Integer) arrayList15.get(i40)).intValue();
                    long j19 = j16;
                    long j20 = intValue;
                    if (j18 != j20) {
                        i39 = allocate9.position();
                        allocate9.putInt(1);
                        allocate9.putInt(intValue);
                        i41++;
                        j18 = j20;
                    } else {
                        allocate9.putInt(i39, allocate9.getInt(i39) + 1);
                    }
                    i40++;
                    j16 = j19;
                }
                long j21 = j16;
                allocate9.putInt(position, i41);
                allocate9.flip();
                ByteBuffer c8 = f4h.c("stts", allocate9);
                if (rj7.m(str11)) {
                    int a4 = d8fVar3.a();
                    ArrayList arrayList17 = new ArrayList(arrayList11.size());
                    if (arrayList11.isEmpty()) {
                        byteBuffer = c8;
                        j3 = g0;
                    } else {
                        long j22 = ((e21) arrayList11.get(0)).a;
                        long j23 = j7;
                        long j24 = j23;
                        boolean z3 = false;
                        int i42 = 0;
                        while (i42 < arrayList11.size()) {
                            long j25 = j22;
                            long j26 = ((e21) arrayList11.get(i42)).a - j25;
                            long j27 = g0;
                            long n2 = n(j26, a4) - j23;
                            ByteBuffer byteBuffer6 = c8;
                            a7i.p("Only 32-bit composition offset is allowed", n2 <= 2147483647L);
                            int i43 = a4;
                            j23 += ((Integer) arrayList15.get(i42)).intValue();
                            arrayList17.add(Integer.valueOf((int) n2));
                            if (j26 < j24) {
                                z3 = true;
                            }
                            i42++;
                            a4 = i43;
                            j24 = j26;
                            j22 = j25;
                            g0 = j27;
                            c8 = byteBuffer6;
                        }
                        byteBuffer = c8;
                        j3 = g0;
                        if (!z3) {
                            arrayList17.clear();
                        }
                    }
                    if (arrayList17.isEmpty()) {
                        allocate = ByteBuffer.allocate(0);
                    } else {
                        ByteBuffer allocate10 = ByteBuffer.allocate((arrayList17.size() << 3) + 8);
                        allocate10.putInt(16777216);
                        int position2 = allocate10.position();
                        allocate10.putInt(0);
                        int i44 = 0;
                        int i45 = -1;
                        int i46 = -1;
                        for (int i47 = 0; i47 < arrayList17.size(); i47++) {
                            int intValue2 = ((Integer) arrayList17.get(i47)).intValue();
                            if (i45 != intValue2) {
                                int position3 = allocate10.position();
                                allocate10.putInt(1);
                                allocate10.putInt(intValue2);
                                i44++;
                                i46 = position3;
                                i45 = intValue2;
                            } else {
                                allocate10.putInt(i46, allocate10.getInt(i46) + 1);
                            }
                        }
                        allocate10.putInt(position2, i44);
                        allocate10.flip();
                        allocate = f4h.c("ctts", allocate10);
                    }
                    i5 = 0;
                } else {
                    byteBuffer = c8;
                    j3 = g0;
                    i5 = 0;
                    allocate = ByteBuffer.allocate(0);
                }
                ByteBuffer allocate11 = ByteBuffer.allocate((arrayList11.size() << 2) + ws7.d3);
                allocate11.putInt(i5);
                allocate11.putInt(i5);
                allocate11.putInt(arrayList11.size());
                for (int i48 = 0; i48 < arrayList11.size(); i48++) {
                    allocate11.putInt(((e21) arrayList11.get(i48)).b);
                }
                allocate11.flip();
                ByteBuffer c9 = f4h.c("stsz", allocate11);
                ArrayList arrayList18 = d8fVar3.e;
                ByteBuffer allocate12 = ByteBuffer.allocate((arrayList18.size() * 12) + ws7.d3);
                allocate12.putInt(0);
                int position4 = allocate12.position();
                allocate12.putInt(0);
                int i49 = 1;
                int i50 = 0;
                int i51 = -1;
                for (int i52 = 0; i52 < arrayList18.size(); i52++) {
                    int intValue3 = ((Integer) arrayList18.get(i52)).intValue();
                    if (intValue3 != i51) {
                        allocate12.putInt(i49);
                        allocate12.putInt(intValue3);
                        allocate12.putInt(1);
                        i50++;
                        i51 = intValue3;
                    }
                    i49++;
                }
                allocate12.putInt(position4, i50);
                allocate12.flip();
                ByteBuffer c10 = f4h.c("stsc", allocate12);
                ArrayList arrayList19 = d8fVar3.d;
                ByteBuffer allocate13 = ByteBuffer.allocate((arrayList19.size() << 3) + 8);
                allocate13.putInt(0);
                allocate13.putInt(arrayList19.size());
                for (int i53 = 0; i53 < arrayList19.size(); i53++) {
                    allocate13.putLong(((Long) arrayList19.get(i53)).longValue());
                }
                allocate13.flip();
                ByteBuffer c11 = f4h.c("co64", allocate13);
                if (h == -1 || h == 5) {
                    i6 = i3;
                    i7 = i4;
                    ByteBuffer allocate14 = ByteBuffer.allocate(ws7.d3);
                    allocate14.putInt(0);
                    allocate14.flip();
                    c2 = f4h.c("nmhd", allocate14);
                    if ("application/x-itut-t35".equals(str11)) {
                        List list = qq4Var.w;
                        a7i.f(list.size() == 1);
                        ByteBuffer allocate15 = ByteBuffer.allocate(ws7.d3);
                        allocate15.putInt(0);
                        allocate15.putShort((short) 0);
                        allocate15.putShort((short) 1);
                        if (((byte[]) list.get(0)).length > 255) {
                            qf6.j("t35_identifier cannot be longer than 255 bytes.");
                            return null;
                        }
                        allocate15.put((byte) ((byte[]) list.get(0)).length);
                        allocate15.put((byte[]) list.get(0));
                        allocate15.flip();
                        c4 = f4h.c("it35", allocate15);
                        c3 = 0;
                    } else {
                        ByteBuffer allocate16 = ByteBuffer.allocate(ws7.d3);
                        str11.getClass();
                        String str13 = pjf.a;
                        byte[] bytes = str11.getBytes(StandardCharsets.UTF_8);
                        c3 = 0;
                        allocate16.putInt(0);
                        allocate16.putShort((short) 0);
                        allocate16.putShort((short) 1);
                        allocate16.put(bytes);
                        allocate16.put((byte) 0);
                        allocate16.put(bytes);
                        allocate16.put((byte) 0);
                        allocate16.flip();
                        c4 = f4h.c("mett", allocate16);
                    }
                    ByteBuffer[] byteBufferArr = new ByteBuffer[5];
                    byteBufferArr[c3] = m(c4);
                    byteBufferArr[1] = byteBuffer;
                    byteBufferArr[2] = c9;
                    byteBufferArr[3] = c10;
                    byteBufferArr[4] = c11;
                    b2 = f4h.b("stbl", Arrays.asList(byteBufferArr));
                    str3 = "MetaHandle";
                    str4 = str2;
                } else if (h == 1) {
                    i6 = i3;
                    i7 = i4;
                    ByteBuffer allocate17 = ByteBuffer.allocate(ws7.d3);
                    allocate17.putInt(0);
                    allocate17.putShort((short) 0);
                    allocate17.putShort((short) 0);
                    allocate17.flip();
                    c2 = f4h.c("smhd", allocate17);
                    String c12 = c(qq4Var);
                    ByteBuffer b4 = b(qq4Var);
                    ByteBuffer allocate18 = ByteBuffer.allocate(b4.remaining() + ws7.d3);
                    allocate18.putInt(0);
                    allocate18.putShort((short) 0);
                    allocate18.putShort((short) 1);
                    allocate18.putInt(0);
                    allocate18.putInt(0);
                    boolean equals = Objects.equals(str11, "audio/iamf");
                    allocate18.putShort((short) (equals ? 0 : qq4Var.N));
                    allocate18.putShort((short) 16);
                    allocate18.putShort((short) 0);
                    allocate18.putShort((short) 0);
                    allocate18.putInt((equals ? 0 : qq4Var.P) << 16);
                    allocate18.put(b4);
                    allocate18.flip();
                    b2 = f4h.b("stbl", Arrays.asList(m(f4h.c(c12, allocate18)), byteBuffer, c9, c10, c11));
                    str4 = "soun";
                    str3 = "SoundHandle";
                } else {
                    if (h != 2) {
                        qf6.j("Unsupported track type");
                        return null;
                    }
                    ByteBuffer allocate19 = ByteBuffer.allocate(ws7.d3);
                    allocate19.putInt(0);
                    allocate19.putShort((short) 0);
                    allocate19.putShort((short) 0);
                    allocate19.putShort((short) 0);
                    allocate19.putShort((short) 0);
                    allocate19.flip();
                    c2 = f4h.c("vmhd", allocate19);
                    ByteBuffer b5 = b(qq4Var);
                    jm2 jm2Var = qq4Var.L;
                    String c13 = c(qq4Var);
                    ByteBuffer allocate20 = ByteBuffer.allocate(b5.limit() + ws7.d3);
                    allocate20.putInt(0);
                    allocate20.putShort((short) 0);
                    allocate20.putShort((short) 1);
                    allocate20.putShort((short) 0);
                    allocate20.putShort((short) 0);
                    allocate20.putInt(0);
                    allocate20.putInt(0);
                    allocate20.putInt(0);
                    i7 = i4;
                    allocate20.putShort(i7 != -1 ? (short) i7 : (short) 0);
                    i6 = i3;
                    allocate20.putShort(i6 != -1 ? (short) i6 : (short) 0);
                    allocate20.putInt(4718592);
                    allocate20.putInt(4718592);
                    allocate20.putInt(0);
                    allocate20.putShort((short) 1);
                    ByteBuffer byteBuffer7 = allocate;
                    long j28 = j7;
                    allocate20.putLong(j28);
                    allocate20.putLong(j28);
                    allocate20.putLong(j28);
                    allocate20.putLong(j28);
                    allocate20.putShort((short) 24);
                    allocate20.putShort((short) -1);
                    allocate20.put(b5);
                    if (jm2Var != null && c13.equals("vp09")) {
                        byte[] bArr2 = jm2Var.d;
                        if (bArr2 != null) {
                            ByteBuffer allocate21 = ByteBuffer.allocate(ws7.d3);
                            allocate21.putInt(0);
                            allocate21.put(bArr2);
                            allocate21.flip();
                            allocate3 = f4h.c("SmDm", allocate21);
                        } else {
                            allocate3 = ByteBuffer.allocate(0);
                        }
                        allocate20.put(allocate3);
                    }
                    ByteBuffer allocate22 = ByteBuffer.allocate(8);
                    allocate22.putInt(65536);
                    allocate22.putInt(65536);
                    allocate22.rewind();
                    allocate20.put(f4h.c("pasp", allocate22));
                    if (jm2Var != null) {
                        int i54 = jm2Var.a;
                        ByteBuffer allocate23 = ByteBuffer.allocate(20);
                        allocate23.put((byte) 110);
                        allocate23.put((byte) 99);
                        allocate23.put((byte) 108);
                        allocate23.put((byte) 120);
                        short s3 = (short) (i54 != 2 ? i54 != 6 ? 1 : 9 : 5);
                        short d = (short) jm2.d(jm2Var.c);
                        byteBuffer5 = c10;
                        short s4 = (short) (i54 != 2 ? i54 != 6 ? 1 : 9 : 6);
                        byte b6 = jm2Var.b == 1 ? Byte.MIN_VALUE : (byte) 0;
                        allocate23.putShort(s3);
                        allocate23.putShort(d);
                        allocate23.putShort(s4);
                        allocate23.put(b6);
                        allocate23.flip();
                        allocate20.put(f4h.c("colr", allocate23));
                    } else {
                        byteBuffer5 = c10;
                    }
                    allocate20.flip();
                    ByteBuffer m = m(f4h.c(c13, allocate20));
                    ByteBuffer allocate24 = ByteBuffer.allocate((arrayList11.size() << 2) + ws7.d3);
                    allocate24.putInt(0);
                    int position5 = allocate24.position();
                    allocate24.putInt(arrayList11.size());
                    int i55 = 1;
                    int i56 = 0;
                    for (int i57 = 0; i57 < arrayList11.size(); i57++) {
                        if ((((e21) arrayList11.get(i57)).c & 1) > 0) {
                            allocate24.putInt(i55);
                            i56++;
                        }
                        i55++;
                    }
                    allocate24.putInt(position5, i56);
                    allocate24.flip();
                    b2 = f4h.b("stbl", Arrays.asList(m, byteBuffer, byteBuffer7, c9, byteBuffer5, c11, f4h.c("stss", allocate24)));
                    str4 = "vide";
                    str3 = "VideoHandle";
                }
                HashMap hashMap4 = new HashMap();
                for (Map.Entry entry : d8fVar3.h.entrySet()) {
                    ArrayList arrayList20 = new ArrayList();
                    for (Integer num : (List) entry.getValue()) {
                        HashMap hashMap5 = hashMap;
                        if (hashMap5.containsKey(num)) {
                            arrayList20.add((Integer) hashMap5.get(num));
                        }
                        hashMap = hashMap5;
                    }
                    HashMap hashMap6 = hashMap;
                    if (!arrayList20.isEmpty()) {
                        hashMap4.put((Integer) entry.getKey(), arrayList20);
                    }
                    hashMap = hashMap6;
                }
                HashMap hashMap7 = hashMap;
                if (hashMap4.isEmpty()) {
                    b3 = ByteBuffer.allocate(0);
                    str5 = str11;
                    byteBuffer2 = b2;
                } else {
                    ArrayList arrayList21 = new ArrayList();
                    for (Map.Entry entry2 : hashMap4.entrySet()) {
                        int intValue4 = ((Integer) entry2.getKey()).intValue();
                        List list2 = (List) entry2.getValue();
                        ByteBuffer allocate25 = ByteBuffer.allocate(list2.size() << 2);
                        for (int i58 = 0; i58 < list2.size(); i58++) {
                            allocate25.putInt(((Integer) list2.get(i58)).intValue());
                        }
                        allocate25.flip();
                        ByteBuffer byteBuffer8 = b2;
                        byte[] bArr3 = new byte[i18];
                        bArr3[0] = (byte) (intValue4 >> 24);
                        bArr3[1] = (byte) (intValue4 >> 16);
                        bArr3[2] = (byte) (intValue4 >> 8);
                        bArr3[3] = (byte) intValue4;
                        arrayList21.add(f4h.d(bArr3, allocate25));
                        str11 = str11;
                        b2 = byteBuffer8;
                        i18 = 4;
                    }
                    str5 = str11;
                    byteBuffer2 = b2;
                    b3 = f4h.b("tref", arrayList21);
                }
                int i59 = ((ml7) r7gVar.a).a;
                ByteBuffer allocate26 = ByteBuffer.allocate(ws7.d3);
                allocate26.putInt(7);
                i8 = i2;
                allocate26.putInt(i8);
                i9 = i32;
                allocate26.putInt(i9);
                allocate26.putInt(i31);
                allocate26.putInt(0);
                String str14 = str3;
                int i60 = i7;
                hashMap2 = hashMap7;
                long j29 = j3;
                allocate26.putInt((int) n(j29, 10000L));
                allocate26.putInt(0);
                allocate26.putInt(0);
                allocate26.putInt(0);
                allocate26.putShort(rj7.i(str5) ? (short) 256 : (short) 0);
                allocate26.putShort((short) 0);
                if (i59 == 0) {
                    k0 = pjf.k0(65536, 0, 0, 0, 65536, 0, 0, 0, TLObject.FLAG_30);
                } else if (i59 == 90) {
                    k0 = pjf.k0(0, 65536, 0, -65536, 0, 0, 0, 0, TLObject.FLAG_30);
                } else if (i59 == 180) {
                    k0 = pjf.k0(-65536, 0, 0, 0, -65536, 0, 0, 0, TLObject.FLAG_30);
                } else {
                    if (i59 != 270) {
                        qf6.j(loa.k(i59, "invalid orientation "));
                        return null;
                    }
                    k0 = pjf.k0(0, -65536, 0, 65536, 0, 0, 0, 0, TLObject.FLAG_30);
                }
                allocate26.put(k0);
                int i61 = i60;
                if (i61 == -1) {
                    i61 = 0;
                }
                if (i6 == -1) {
                    i6 = 0;
                }
                allocate26.putInt(i61 << 16);
                allocate26.putInt(i6 << 16);
                allocate26.flip();
                ByteBuffer c14 = f4h.c("tkhd", allocate26);
                long a5 = d8fVar3.a();
                if (j > 0) {
                    j7 = 0;
                    j4 = j17 - j;
                } else {
                    j7 = 0;
                    j4 = j17;
                }
                if (j4 != j7) {
                    ByteBuffer allocate27 = ByteBuffer.allocate(50);
                    byteBuffer3 = c14;
                    allocate27.putInt(16777216);
                    if (j4 > j7) {
                        allocate27.putInt(2);
                        allocate27.put(e(n(j4, 10000L), -1L));
                        allocate27.put(e(n(j29, 10000L), j7));
                        byteBuffer4 = b3;
                    } else {
                        byteBuffer4 = b3;
                        allocate27.putInt(1);
                        allocate27.put(e(n(j29, 10000L), n(Math.abs(j4), a5)));
                    }
                    allocate27.flip();
                    allocate2 = f4h.c("edts", f4h.c("elst", allocate27));
                    i10 = 0;
                } else {
                    byteBuffer3 = c14;
                    byteBuffer4 = b3;
                    i10 = 0;
                    allocate2 = ByteBuffer.allocate(0);
                }
                int a6 = d8fVar3.a();
                ByteBuffer allocate28 = ByteBuffer.allocate(ws7.d3);
                allocate28.putInt(i10);
                allocate28.putInt(i8);
                allocate28.putInt(i9);
                allocate28.putInt(a6);
                allocate28.putInt((int) j21);
                if (str12 != null) {
                    byte[] bytes2 = str12.getBytes(StandardCharsets.UTF_8);
                    if (bytes2.length == 3) {
                        s2 = 0;
                        s = (short) (((bytes2[2] & 31) + ((bytes2[1] & 31) << 5) + ((bytes2[0] & 31) << 10)) & 32767);
                        allocate28.putShort(s);
                        allocate28.putShort(s2);
                        allocate28.flip();
                        ByteBuffer c15 = f4h.c("mdhd", allocate28);
                        ByteBuffer j30 = j(str4, str14);
                        ByteBuffer allocate29 = ByteBuffer.allocate(4);
                        allocate29.putInt(1);
                        allocate29.flip();
                        ByteBuffer[] byteBufferArr2 = new ByteBuffer[1];
                        byteBufferArr2[s2] = f4h.c("url ", allocate29);
                        ByteBuffer allocate30 = ByteBuffer.allocate(8);
                        allocate30.putInt(s2);
                        allocate30.putInt(1);
                        allocate30.flip();
                        ArrayList arrayList22 = new ArrayList();
                        arrayList22.add(allocate30);
                        Collections.addAll(arrayList22, byteBufferArr2);
                        ByteBuffer b7 = f4h.b("trak", Arrays.asList(byteBuffer3, byteBuffer4, allocate2, f4h.b("mdia", Arrays.asList(c15, j30, f4h.b("minf", Arrays.asList(c2, f4h.c("dinf", f4h.b("dref", arrayList22)), byteBuffer2))))));
                        arrayList2 = arrayList14;
                        arrayList2.add(b7);
                        j6 = Math.max(j6, j29);
                        ByteBuffer allocate31 = ByteBuffer.allocate(24);
                        allocate31.putInt(0);
                        allocate31.putInt(i31);
                        allocate31.putInt(1);
                        allocate31.putInt(0);
                        allocate31.putInt(0);
                        allocate31.putInt(0);
                        allocate31.flip();
                        arrayList3 = arrayList12;
                        arrayList3.add(f4h.c("trex", allocate31));
                        i16 = i31 + 1;
                    }
                }
                s = 0;
                s2 = 0;
                allocate28.putShort(s);
                allocate28.putShort(s2);
                allocate28.flip();
                ByteBuffer c152 = f4h.c("mdhd", allocate28);
                ByteBuffer j302 = j(str4, str14);
                ByteBuffer allocate292 = ByteBuffer.allocate(4);
                allocate292.putInt(1);
                allocate292.flip();
                ByteBuffer[] byteBufferArr22 = new ByteBuffer[1];
                byteBufferArr22[s2] = f4h.c("url ", allocate292);
                ByteBuffer allocate302 = ByteBuffer.allocate(8);
                allocate302.putInt(s2);
                allocate302.putInt(1);
                allocate302.flip();
                ArrayList arrayList222 = new ArrayList();
                arrayList222.add(allocate302);
                Collections.addAll(arrayList222, byteBufferArr22);
                ByteBuffer b72 = f4h.b("trak", Arrays.asList(byteBuffer3, byteBuffer4, allocate2, f4h.b("mdia", Arrays.asList(c152, j302, f4h.b("minf", Arrays.asList(c2, f4h.c("dinf", f4h.b("dref", arrayList222)), byteBuffer2))))));
                arrayList2 = arrayList14;
                arrayList2.add(b72);
                j6 = Math.max(j6, j29);
                ByteBuffer allocate312 = ByteBuffer.allocate(24);
                allocate312.putInt(0);
                allocate312.putInt(i31);
                allocate312.putInt(1);
                allocate312.putInt(0);
                allocate312.putInt(0);
                allocate312.putInt(0);
                allocate312.flip();
                arrayList3 = arrayList12;
                arrayList3.add(f4h.c("trex", allocate312));
                i16 = i31 + 1;
            }
            i17 = i + 1;
            arrayList4 = arrayList;
            arrayList5 = arrayList2;
            arrayList6 = arrayList3;
            i11 = i8;
            i12 = i9;
            j5 = j;
            hashSet2 = hashSet;
            hashMap3 = hashMap2;
        }
    }

    public static ByteBuffer m(ByteBuffer byteBuffer) {
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.limit() + ws7.d3);
        allocate.putInt(0);
        allocate.putInt(1);
        allocate.put(byteBuffer);
        allocate.flip();
        return f4h.c("stsd", allocate);
    }

    public static long n(long j, long j2) {
        return pjf.g0(j, j2, 1000000L, RoundingMode.HALF_UP);
    }
}
