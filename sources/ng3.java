// default package

import android.util.Pair;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ng3 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final xyc c = new xyc();
    public ei3 d;
    public byte e;
    public int f;
    public long g;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0653, code lost:
    
        if (r4 == 0) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0688, code lost:
    
        r27 = r0;
        r18 = r3;
        r5 = r4;
        r16 = r6;
        r21 = r7;
        r38 = r13;
        r3 = -1;
        r4 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x0686, code lost:
    
        if (r4 != 0) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0a6b, code lost:
    
        if (r3.u() == r12.getLeastSignificantBits()) goto L547;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0af8  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0ce5  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0cfc  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0ae7  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0ad8  */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r5v126, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v129 */
    /* JADX WARN: Type inference failed for: r5v130, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r5v131 */
    /* JADX WARN: Type inference failed for: r5v137 */
    /* JADX WARN: Type inference failed for: r5v139 */
    /* JADX WARN: Type inference failed for: r5v145 */
    /* JADX WARN: Type inference failed for: r5v146, types: [java.lang.Exception] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(xg3 xg3Var) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        String str;
        int i3;
        int b;
        String str2;
        char c;
        int i4;
        SparseArray sparseArray;
        String str3;
        wz6 wz6Var;
        List singletonList;
        int i5;
        ?? r5;
        String str4;
        int i6;
        String str5;
        String str6;
        int i7;
        long r;
        Pair pair;
        String str7;
        String str8;
        String str9;
        int i8;
        int i9;
        List list;
        int i10;
        int i11;
        int i12;
        String str10;
        int i13;
        int i14;
        int i15;
        List u;
        int E;
        int H;
        int i16;
        String str11;
        hx4 hx4Var;
        int i17;
        int i18;
        byte[] bArr;
        int i19;
        int i20;
        String str12;
        int i21;
        this.d.getClass();
        while (true) {
            ArrayDeque arrayDeque = this.b;
            mg3 mg3Var = (mg3) arrayDeque.peek();
            if (mg3Var != null) {
                i = 8;
                if (xg3Var.d >= mg3Var.b) {
                    ei3 ei3Var = this.d;
                    int i22 = ((mg3) arrayDeque.pop()).a;
                    wz6 wz6Var2 = (wz6) ei3Var.a;
                    Map map = wz6.w0;
                    SparseArray sparseArray2 = wz6Var2.F;
                    SparseArray sparseArray3 = wz6Var2.c;
                    wz6Var2.q0.getClass();
                    if (i22 == 128) {
                        sz6 sz6Var = wz6Var2.A;
                        sz6Var.getClass();
                        if (sz6Var.f != null || (str2 = sz6Var.h) == null) {
                            return true;
                        }
                        sz6Var.f = str2;
                        String str13 = sz6Var.i;
                        if (str13 == null) {
                            return true;
                        }
                        sz6Var.g = str13;
                        return true;
                    }
                    if (i22 != 160) {
                        if (i22 == 174) {
                            vz6 vz6Var = wz6Var2.B;
                            vz6Var.getClass();
                            String str14 = vz6Var.c;
                            if (str14 == null) {
                                throw bf8.a("CodecId is missing in TrackEntry element", null);
                            }
                            switch (str14) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "S_TEXT/SSA":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_ALAC":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    int i23 = vz6Var.d;
                                    switch (str14.hashCode()) {
                                        case -2095576542:
                                            if (str14.equals("V_MPEG4/ISO/AP")) {
                                                c = 0;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -2095575984:
                                            if (str14.equals("V_MPEG4/ISO/SP")) {
                                                c = 1;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -1985379776:
                                            if (str14.equals("A_MS/ACM")) {
                                                c = 2;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -1784763192:
                                            if (str14.equals("A_TRUEHD")) {
                                                c = 3;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -1730367663:
                                            if (str14.equals("A_VORBIS")) {
                                                c = 4;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -1482641358:
                                            if (str14.equals("A_MPEG/L2")) {
                                                c = 5;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -1482641357:
                                            if (str14.equals("A_MPEG/L3")) {
                                                c = 6;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -1373388978:
                                            if (str14.equals("V_MS/VFW/FOURCC")) {
                                                c = 7;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -933872740:
                                            if (str14.equals("S_DVBSUB")) {
                                                c = '\b';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -538363189:
                                            if (str14.equals("V_MPEG4/ISO/ASP")) {
                                                c = '\t';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -538363109:
                                            if (str14.equals("V_MPEG4/ISO/AVC")) {
                                                c = '\n';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -425012669:
                                            if (str14.equals("S_VOBSUB")) {
                                                c = 11;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -356037306:
                                            if (str14.equals("A_DTS/LOSSLESS")) {
                                                c = '\f';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 62923557:
                                            if (str14.equals("A_AAC")) {
                                                c = '\r';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 62923603:
                                            if (str14.equals("A_AC3")) {
                                                c = 14;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 62927045:
                                            if (str14.equals("A_DTS")) {
                                                c = 15;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 82318131:
                                            if (str14.equals("V_AV1")) {
                                                c = 16;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 82338133:
                                            if (str14.equals("V_VP8")) {
                                                c = 17;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 82338134:
                                            if (str14.equals("V_VP9")) {
                                                c = 18;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 99146302:
                                            if (str14.equals("S_HDMV/PGS")) {
                                                c = 19;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 444813526:
                                            if (str14.equals("V_THEORA")) {
                                                c = 20;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 542569478:
                                            if (str14.equals("A_DTS/EXPRESS")) {
                                                c = 21;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 635596514:
                                            if (str14.equals("A_PCM/FLOAT/IEEE")) {
                                                c = 22;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 725948237:
                                            if (str14.equals("A_PCM/INT/BIG")) {
                                                c = 23;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 725957860:
                                            if (str14.equals("A_PCM/INT/LIT")) {
                                                c = 24;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 738597099:
                                            if (str14.equals("S_TEXT/ASS")) {
                                                c = 25;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 738614379:
                                            if (str14.equals("S_TEXT/SSA")) {
                                                c = 26;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 855502857:
                                            if (str14.equals("V_MPEGH/ISO/HEVC")) {
                                                c = 27;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1045209816:
                                            if (str14.equals("S_TEXT/WEBVTT")) {
                                                c = 28;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1422270023:
                                            if (str14.equals("S_TEXT/UTF8")) {
                                                c = 29;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1809237540:
                                            if (str14.equals("V_MPEG2")) {
                                                c = 30;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1950640843:
                                            if (str14.equals("A_ALAC")) {
                                                c = 31;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1950749482:
                                            if (str14.equals("A_EAC3")) {
                                                c = ' ';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1950789798:
                                            if (str14.equals("A_FLAC")) {
                                                c = '!';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1951062397:
                                            if (str14.equals("A_OPUS")) {
                                                c = '\"';
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        default:
                                            c = 65535;
                                            break;
                                    }
                                    String str15 = "video/x-unknown";
                                    char c2 = c;
                                    ?? r52 = "MatroskaExtractor";
                                    switch (c2) {
                                        case 0:
                                        case 1:
                                        case '\t':
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str3 = "video/webm";
                                            byte[] bArr2 = vz6Var.m;
                                            str15 = "video/mp4v-es";
                                            wz6Var = wz6Var2;
                                            singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            if (vz6Var.P == null) {
                                                i16 = i6;
                                                jw3 c3 = jw3.c(new ye8(vz6Var.P));
                                                if (c3 != null) {
                                                    str11 = "video/dolby-vision";
                                                    str8 = c3.b;
                                                    int i24 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                    hx4Var = new hx4();
                                                    if (zt7.i(str11)) {
                                                        hx4Var.M = vz6Var.Q;
                                                        hx4Var.N = vz6Var.S;
                                                        hx4Var.O = vz6Var.T;
                                                        hx4Var.P = i5;
                                                    } else if (zt7.m(str11)) {
                                                        if (vz6Var.t == 0) {
                                                            int i25 = vz6Var.r;
                                                            i17 = -1;
                                                            if (i25 == -1) {
                                                                i25 = vz6Var.o;
                                                            }
                                                            vz6Var.r = i25;
                                                            int i26 = vz6Var.s;
                                                            if (i26 == -1) {
                                                                i26 = vz6Var.p;
                                                            }
                                                            vz6Var.s = i26;
                                                        } else {
                                                            i17 = -1;
                                                        }
                                                        float f = (vz6Var.r == i17 || (i20 = vz6Var.s) == i17) ? -1.0f : (vz6Var.p * r5) / (vz6Var.o * i20);
                                                        if (i8 == -1 && i13 == -1) {
                                                            if (i14 == -1 || vz6Var.C != -1) {
                                                                i8 = vz6Var.A;
                                                                i13 = vz6Var.B;
                                                                i14 = vz6Var.C;
                                                            } else {
                                                                i8 = vz6Var.A;
                                                                i13 = vz6Var.B;
                                                            }
                                                        }
                                                        int i27 = i13;
                                                        int i28 = i14;
                                                        int i29 = i8;
                                                        int i30 = (i7 == -1 && (i7 = vz6Var.q) == -1) ? 8 : i7;
                                                        if (i15 != -1) {
                                                            i18 = i15;
                                                        } else {
                                                            int i31 = vz6Var.q;
                                                            i18 = i31 != -1 ? i31 : 8;
                                                        }
                                                        if (vz6Var.F == -1.0f || vz6Var.G == -1.0f || vz6Var.H == -1.0f || vz6Var.I == -1.0f || vz6Var.J == -1.0f || vz6Var.K == -1.0f || vz6Var.L == -1.0f || vz6Var.M == -1.0f || vz6Var.N == -1.0f || vz6Var.O == -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            byte[] bArr3 = new byte[25];
                                                            ByteBuffer order = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                                            order.put((byte) 0);
                                                            order.putShort((short) ((vz6Var.F * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.G * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.H * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.I * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.J * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.K * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.L * 50000.0f) + 0.5f));
                                                            order.putShort((short) ((vz6Var.M * 50000.0f) + 0.5f));
                                                            order.putShort((short) (vz6Var.N + 0.5f));
                                                            order.putShort((short) (vz6Var.O + 0.5f));
                                                            order.putShort((short) vz6Var.D);
                                                            order.putShort((short) vz6Var.E);
                                                            bArr = bArr3;
                                                        }
                                                        tq2 tq2Var = new tq2(i29, i28, i27, bArr, i30, i18);
                                                        String str16 = vz6Var.b;
                                                        int intValue = (str16 == null || !map.containsKey(str16)) ? -1 : ((Integer) map.get(vz6Var.b)).intValue();
                                                        if (vz6Var.u == 0 && Float.compare(vz6Var.v, 0.0f) == 0 && Float.compare(vz6Var.w, 0.0f) == 0) {
                                                            if (Float.compare(vz6Var.x, 0.0f) == 0) {
                                                                i19 = 0;
                                                            } else if (Float.compare(vz6Var.x, 90.0f) == 0) {
                                                                i19 = 90;
                                                            } else if (Float.compare(vz6Var.x, -180.0f) == 0 || Float.compare(vz6Var.x, 180.0f) == 0) {
                                                                i19 = j38.J2;
                                                            } else if (Float.compare(vz6Var.x, -90.0f) == 0) {
                                                                i19 = j38.s4;
                                                            }
                                                            hx4Var.z = vz6Var.o;
                                                            hx4Var.A = vz6Var.p;
                                                            hx4Var.H = f;
                                                            hx4Var.F = i19;
                                                            hx4Var.I = vz6Var.y;
                                                            hx4Var.J = vz6Var.z;
                                                            hx4Var.K = tq2Var;
                                                        }
                                                        i19 = intValue;
                                                        hx4Var.z = vz6Var.o;
                                                        hx4Var.A = vz6Var.p;
                                                        hx4Var.H = f;
                                                        hx4Var.F = i19;
                                                        hx4Var.I = vz6Var.y;
                                                        hx4Var.J = vz6Var.z;
                                                        hx4Var.K = tq2Var;
                                                    } else if (!"application/x-subrip".equals(str11) && !"text/x-ssa".equals(str11) && !"text/vtt".equals(str11) && !"application/vobsub".equals(str11) && !"application/pgs".equals(str11) && !"application/dvbsubs".equals(str11)) {
                                                        throw bf8.a("Unexpected MIME type.", null);
                                                    }
                                                    str12 = vz6Var.b;
                                                    if (str12 != null && !map.containsKey(str12)) {
                                                        hx4Var.b = vz6Var.b;
                                                    }
                                                    hx4Var.a = Integer.toString(i4);
                                                    hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                    hx4Var.s = zt7.n(str11);
                                                    hx4Var.t = i16;
                                                    hx4Var.d = vz6Var.c0;
                                                    hx4Var.e = i24;
                                                    hx4Var.v = singletonList;
                                                    hx4Var.k = str8;
                                                    hx4Var.w = vz6Var.n;
                                                    vz6Var.e0 = new ix4(hx4Var);
                                                    wz6Var2 = wz6Var;
                                                    vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                    sparseArray.put(vz6Var.d, vz6Var);
                                                    break;
                                                }
                                            } else {
                                                i16 = i6;
                                            }
                                            str11 = str6;
                                            int i242 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                                hx4Var.b = vz6Var.b;
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 2:
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str3 = "video/webm";
                                            ye8 ye8Var = new ye8(vz6Var.a(vz6Var.c));
                                            try {
                                                int t = ye8Var.t();
                                                if (t != 1) {
                                                    if (t == 65534) {
                                                        ye8Var.N(20);
                                                        int s = ye8Var.s();
                                                        if ((s >> 18) == 0 && (s == 0 || Integer.bitCount(s) == vz6Var.Q)) {
                                                            vz6Var.S = s == 0 ? -1 : s << 2;
                                                        }
                                                        long u2 = ye8Var.u();
                                                        UUID uuid = wz6.v0;
                                                        if (u2 == uuid.getMostSignificantBits()) {
                                                            break;
                                                        }
                                                    }
                                                    j3e.g("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    wz6Var = wz6Var2;
                                                    str6 = "audio/x-unknown";
                                                    i7 = -1;
                                                    i6 = -1;
                                                    i5 = -1;
                                                    i13 = -1;
                                                    i14 = -1;
                                                    i8 = -1;
                                                    i15 = -1;
                                                    str8 = null;
                                                    singletonList = null;
                                                    if (vz6Var.P == null) {
                                                    }
                                                    str11 = str6;
                                                    int i2422 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                    hx4Var = new hx4();
                                                    if (zt7.i(str11)) {
                                                    }
                                                    str12 = vz6Var.b;
                                                    if (str12 != null) {
                                                    }
                                                    hx4Var.a = Integer.toString(i4);
                                                    hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                    hx4Var.s = zt7.n(str11);
                                                    hx4Var.t = i16;
                                                    hx4Var.d = vz6Var.c0;
                                                    hx4Var.e = i2422;
                                                    hx4Var.v = singletonList;
                                                    hx4Var.k = str8;
                                                    hx4Var.w = vz6Var.n;
                                                    vz6Var.e0 = new ix4(hx4Var);
                                                    wz6Var2 = wz6Var;
                                                    vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                    sparseArray.put(vz6Var.d, vz6Var);
                                                    break;
                                                }
                                                int i32 = vz6Var.R;
                                                String str17 = ayc.a;
                                                int H2 = ayc.H(i32, ByteOrder.LITTLE_ENDIAN);
                                                if (H2 == 0) {
                                                    j3e.g("MatroskaExtractor", "Unsupported PCM bit depth: " + vz6Var.R + ". Setting mimeType to audio/x-unknown");
                                                    wz6Var = wz6Var2;
                                                    str6 = "audio/x-unknown";
                                                    i7 = -1;
                                                    i6 = -1;
                                                    i5 = -1;
                                                    i13 = -1;
                                                    i14 = -1;
                                                    i8 = -1;
                                                    i15 = -1;
                                                    str8 = null;
                                                    singletonList = null;
                                                    if (vz6Var.P == null) {
                                                    }
                                                    str11 = str6;
                                                    int i24222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                    hx4Var = new hx4();
                                                    if (zt7.i(str11)) {
                                                    }
                                                    str12 = vz6Var.b;
                                                    if (str12 != null) {
                                                    }
                                                    hx4Var.a = Integer.toString(i4);
                                                    hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                    hx4Var.s = zt7.n(str11);
                                                    hx4Var.t = i16;
                                                    hx4Var.d = vz6Var.c0;
                                                    hx4Var.e = i24222;
                                                    hx4Var.v = singletonList;
                                                    hx4Var.k = str8;
                                                    hx4Var.w = vz6Var.n;
                                                    vz6Var.e0 = new ix4(hx4Var);
                                                    wz6Var2 = wz6Var;
                                                    vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                    sparseArray.put(vz6Var.d, vz6Var);
                                                } else {
                                                    wz6Var = wz6Var2;
                                                    i5 = H2;
                                                    str6 = "audio/raw";
                                                    i7 = -1;
                                                    i6 = -1;
                                                    i13 = -1;
                                                    i14 = -1;
                                                    i8 = -1;
                                                    i15 = -1;
                                                    str8 = null;
                                                    singletonList = null;
                                                    if (vz6Var.P == null) {
                                                    }
                                                    str11 = str6;
                                                    int i242222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                    hx4Var = new hx4();
                                                    if (zt7.i(str11)) {
                                                    }
                                                    str12 = vz6Var.b;
                                                    if (str12 != null) {
                                                    }
                                                    hx4Var.a = Integer.toString(i4);
                                                    hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                    hx4Var.s = zt7.n(str11);
                                                    hx4Var.t = i16;
                                                    hx4Var.d = vz6Var.c0;
                                                    hx4Var.e = i242222;
                                                    hx4Var.v = singletonList;
                                                    hx4Var.k = str8;
                                                    hx4Var.w = vz6Var.n;
                                                    vz6Var.e0 = new ix4(hx4Var);
                                                    wz6Var2 = wz6Var;
                                                    vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                    sparseArray.put(vz6Var.d, vz6Var);
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw bf8.a("Error parsing MS/ACM codec private", null);
                                            }
                                            break;
                                        case 3:
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str3 = "video/webm";
                                            vz6Var.W = new mrc();
                                            str15 = "audio/true-hd";
                                            wz6Var = wz6Var2;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 4:
                                            str3 = "video/webm";
                                            byte[] a = vz6Var.a(str14);
                                            try {
                                                r5 = a[0];
                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                r5 = 0;
                                            }
                                            try {
                                                if (r5 != 2) {
                                                    throw bf8.a("Error parsing vorbis codec private", null);
                                                }
                                                int i33 = 0;
                                                int i34 = 1;
                                                while (true) {
                                                    i4 = i23;
                                                    int i35 = a[i34] & j38.d4;
                                                    if (i35 != 255) {
                                                        int i36 = i34 + 1;
                                                        int i37 = i33 + i35;
                                                        int i38 = 0;
                                                        while (true) {
                                                            int i39 = i36;
                                                            int i40 = a[i39] & j38.d4;
                                                            if (i40 != 255) {
                                                                int i41 = i39 + 1;
                                                                int i42 = i38 + i40;
                                                                if (a[i41] != 1) {
                                                                    throw bf8.a("Error parsing vorbis codec private", null);
                                                                }
                                                                byte[] bArr4 = new byte[i37];
                                                                System.arraycopy(a, i41, bArr4, 0, i37);
                                                                int i43 = i41 + i37;
                                                                if (a[i43] != 3) {
                                                                    throw bf8.a("Error parsing vorbis codec private", null);
                                                                }
                                                                int i44 = i43 + i42;
                                                                if (a[i44] != 5) {
                                                                    throw bf8.a("Error parsing vorbis codec private", null);
                                                                }
                                                                byte[] bArr5 = new byte[a.length - i44];
                                                                sparseArray = sparseArray3;
                                                                System.arraycopy(a, i44, bArr5, 0, a.length - i44);
                                                                ArrayList arrayList = new ArrayList(2);
                                                                arrayList.add(bArr4);
                                                                arrayList.add(bArr5);
                                                                str4 = "audio/vorbis";
                                                                i6 = TLObject.FLAG_13;
                                                                wz6Var = wz6Var2;
                                                                singletonList = arrayList;
                                                                str6 = str4;
                                                                i7 = -1;
                                                                i5 = -1;
                                                                i13 = -1;
                                                                i14 = -1;
                                                                i8 = -1;
                                                                i15 = -1;
                                                                str8 = null;
                                                                if (vz6Var.P == null) {
                                                                }
                                                                str11 = str6;
                                                                int i24222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                                hx4Var = new hx4();
                                                                if (zt7.i(str11)) {
                                                                }
                                                                str12 = vz6Var.b;
                                                                if (str12 != null) {
                                                                }
                                                                hx4Var.a = Integer.toString(i4);
                                                                hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                                hx4Var.s = zt7.n(str11);
                                                                hx4Var.t = i16;
                                                                hx4Var.d = vz6Var.c0;
                                                                hx4Var.e = i24222222;
                                                                hx4Var.v = singletonList;
                                                                hx4Var.k = str8;
                                                                hx4Var.w = vz6Var.n;
                                                                vz6Var.e0 = new ix4(hx4Var);
                                                                wz6Var2 = wz6Var;
                                                                vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                                sparseArray.put(vz6Var.d, vz6Var);
                                                                break;
                                                            } else {
                                                                i38 += j38.d4;
                                                                i36 = i39 + 1;
                                                            }
                                                        }
                                                    } else {
                                                        i33 += j38.d4;
                                                        i34++;
                                                        i23 = i4;
                                                    }
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                throw bf8.a("Error parsing vorbis codec private", r5);
                                            }
                                            break;
                                        case 5:
                                            str3 = "video/webm";
                                            str5 = "audio/mpeg-L2";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str5;
                                            i7 = -1;
                                            i6 = TLObject.FLAG_12;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 6:
                                            str3 = "video/webm";
                                            str5 = "audio/mpeg";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str5;
                                            i7 = -1;
                                            i6 = TLObject.FLAG_12;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 7:
                                            str3 = "video/webm";
                                            ye8 ye8Var2 = new ye8(vz6Var.a(vz6Var.c));
                                            try {
                                                ye8Var2.O(16);
                                                r = ye8Var2.r();
                                            } catch (ArrayIndexOutOfBoundsException unused4) {
                                                r52 = 0;
                                            }
                                            try {
                                                if (r == 1482049860) {
                                                    pair = new Pair("video/divx", null);
                                                } else if (r == 859189832) {
                                                    pair = new Pair("video/3gpp", null);
                                                } else {
                                                    if (r == 826496599) {
                                                        byte[] bArr6 = ye8Var2.a;
                                                        for (int i45 = ye8Var2.b + 20; i45 < bArr6.length - 4; i45++) {
                                                            if (bArr6[i45] == 0 && bArr6[i45 + 1] == 0 && bArr6[i45 + 2] == 1 && bArr6[i45 + 3] == 15) {
                                                                pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i45, bArr6.length)));
                                                            }
                                                        }
                                                        throw bf8.a("Failed to find FourCC VC1 initialization data", null);
                                                    }
                                                    j3e.g("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                    str7 = null;
                                                    pair = new Pair("video/x-unknown", null);
                                                    wz6Var = wz6Var2;
                                                    str8 = str7;
                                                    i4 = i23;
                                                    sparseArray = sparseArray3;
                                                    str6 = (String) pair.first;
                                                    singletonList = (List) pair.second;
                                                    i7 = -1;
                                                    i6 = -1;
                                                    i5 = -1;
                                                    i13 = -1;
                                                    i14 = -1;
                                                    i8 = -1;
                                                    i15 = -1;
                                                    if (vz6Var.P == null) {
                                                    }
                                                    str11 = str6;
                                                    int i24222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                    hx4Var = new hx4();
                                                    if (zt7.i(str11)) {
                                                    }
                                                    str12 = vz6Var.b;
                                                    if (str12 != null) {
                                                    }
                                                    hx4Var.a = Integer.toString(i4);
                                                    hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                    hx4Var.s = zt7.n(str11);
                                                    hx4Var.t = i16;
                                                    hx4Var.d = vz6Var.c0;
                                                    hx4Var.e = i24222222222;
                                                    hx4Var.v = singletonList;
                                                    hx4Var.k = str8;
                                                    hx4Var.w = vz6Var.n;
                                                    vz6Var.e0 = new ix4(hx4Var);
                                                    wz6Var2 = wz6Var;
                                                    vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                    sparseArray.put(vz6Var.d, vz6Var);
                                                    break;
                                                }
                                                str7 = null;
                                                wz6Var = wz6Var2;
                                                str8 = str7;
                                                i4 = i23;
                                                sparseArray = sparseArray3;
                                                str6 = (String) pair.first;
                                                singletonList = (List) pair.second;
                                                i7 = -1;
                                                i6 = -1;
                                                i5 = -1;
                                                i13 = -1;
                                                i14 = -1;
                                                i8 = -1;
                                                i15 = -1;
                                                if (vz6Var.P == null) {
                                                }
                                                str11 = str6;
                                                int i242222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                hx4Var = new hx4();
                                                if (zt7.i(str11)) {
                                                }
                                                str12 = vz6Var.b;
                                                if (str12 != null) {
                                                }
                                                hx4Var.a = Integer.toString(i4);
                                                hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                hx4Var.s = zt7.n(str11);
                                                hx4Var.t = i16;
                                                hx4Var.d = vz6Var.c0;
                                                hx4Var.e = i242222222222;
                                                hx4Var.v = singletonList;
                                                hx4Var.k = str8;
                                                hx4Var.w = vz6Var.n;
                                                vz6Var.e0 = new ix4(hx4Var);
                                                wz6Var2 = wz6Var;
                                                vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                sparseArray.put(vz6Var.d, vz6Var);
                                            } catch (ArrayIndexOutOfBoundsException unused5) {
                                                throw bf8.a("Error parsing FourCC private data", r52);
                                            }
                                            break;
                                        case '\b':
                                            str3 = "video/webm";
                                            byte[] bArr7 = new byte[4];
                                            System.arraycopy(vz6Var.a(str14), 0, bArr7, 0, 4);
                                            wz6Var = wz6Var2;
                                            singletonList = b16.u(bArr7);
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "application/dvbsubs";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case '\n':
                                            str3 = "video/webm";
                                            gf0 a2 = gf0.a(new ye8(vz6Var.a(vz6Var.c)));
                                            ArrayList arrayList2 = a2.a;
                                            vz6Var.f0 = a2.b;
                                            str9 = a2.l;
                                            i8 = a2.g;
                                            i9 = a2.i;
                                            list = arrayList2;
                                            i10 = a2.h;
                                            i11 = a2.e;
                                            i12 = a2.f;
                                            str10 = "video/avc";
                                            wz6Var = wz6Var2;
                                            sparseArray = sparseArray3;
                                            i14 = i10;
                                            str6 = str10;
                                            str8 = str9;
                                            singletonList = list;
                                            i5 = -1;
                                            i4 = i23;
                                            i13 = i9;
                                            i15 = i12;
                                            i7 = i11;
                                            i6 = -1;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 11:
                                            str3 = "video/webm";
                                            wz6Var = wz6Var2;
                                            singletonList = b16.u(vz6Var.a(str14));
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "application/vobsub";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case '\f':
                                            str3 = "video/webm";
                                            str15 = "audio/vnd.dts.hd";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case '\r':
                                            str3 = "video/webm";
                                            List singletonList2 = Collections.singletonList(vz6Var.a(str14));
                                            byte[] bArr8 = vz6Var.m;
                                            g1 j = bs2.j(new dh1(bArr8.length, bArr8), false);
                                            vz6Var.T = j.a;
                                            vz6Var.Q = j.b;
                                            wz6Var = wz6Var2;
                                            singletonList = singletonList2;
                                            str8 = j.c;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "audio/mp4a-latm";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 14:
                                            str3 = "video/webm";
                                            str15 = "audio/ac3";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 15:
                                            str3 = "video/webm";
                                            vz6Var.X = true;
                                            str15 = "audio/vnd.dts";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 16:
                                            str3 = "video/webm";
                                            byte[] bArr9 = vz6Var.m;
                                            str15 = "video/av01";
                                            if (bArr9 != null) {
                                                u = b16.u(bArr9);
                                                qd0 b2 = qd0.b(vz6Var.m);
                                                if (b2 != null) {
                                                    int i46 = b2.b;
                                                    int i47 = b2.d;
                                                    int i48 = b2.c;
                                                    i7 = b2.a;
                                                    singletonList = u;
                                                    wz6Var = wz6Var2;
                                                    str8 = b2.e;
                                                    sparseArray = sparseArray3;
                                                    str6 = "video/av01";
                                                    i14 = i48;
                                                    i6 = -1;
                                                    i15 = i7;
                                                    i4 = i23;
                                                    i13 = i47;
                                                    i8 = i46;
                                                    i5 = -1;
                                                    if (vz6Var.P == null) {
                                                    }
                                                    str11 = str6;
                                                    int i24222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                    hx4Var = new hx4();
                                                    if (zt7.i(str11)) {
                                                    }
                                                    str12 = vz6Var.b;
                                                    if (str12 != null) {
                                                    }
                                                    hx4Var.a = Integer.toString(i4);
                                                    hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                    hx4Var.s = zt7.n(str11);
                                                    hx4Var.t = i16;
                                                    hx4Var.d = vz6Var.c0;
                                                    hx4Var.e = i24222222222222222222;
                                                    hx4Var.v = singletonList;
                                                    hx4Var.k = str8;
                                                    hx4Var.w = vz6Var.n;
                                                    vz6Var.e0 = new ix4(hx4Var);
                                                    wz6Var2 = wz6Var;
                                                    vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                    sparseArray.put(vz6Var.d, vz6Var);
                                                    break;
                                                }
                                                wz6Var = wz6Var2;
                                                singletonList = u;
                                                i4 = i23;
                                                sparseArray = sparseArray3;
                                                str6 = str15;
                                                i7 = -1;
                                                i6 = -1;
                                                i5 = -1;
                                                i13 = -1;
                                                i14 = -1;
                                                i8 = -1;
                                                i15 = -1;
                                                str8 = null;
                                                if (vz6Var.P == null) {
                                                }
                                                str11 = str6;
                                                int i242222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                hx4Var = new hx4();
                                                if (zt7.i(str11)) {
                                                }
                                                str12 = vz6Var.b;
                                                if (str12 != null) {
                                                }
                                                hx4Var.a = Integer.toString(i4);
                                                hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                hx4Var.s = zt7.n(str11);
                                                hx4Var.t = i16;
                                                hx4Var.d = vz6Var.c0;
                                                hx4Var.e = i242222222222222222222;
                                                hx4Var.v = singletonList;
                                                hx4Var.k = str8;
                                                hx4Var.w = vz6Var.n;
                                                vz6Var.e0 = new ix4(hx4Var);
                                                wz6Var2 = wz6Var;
                                                vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                sparseArray.put(vz6Var.d, vz6Var);
                                            }
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 17:
                                            str3 = "video/webm";
                                            str15 = "video/x-vnd.on2.vp8";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 18:
                                            str3 = "video/webm";
                                            byte[] bArr10 = vz6Var.m;
                                            u = bArr10 == null ? null : b16.u(bArr10);
                                            str15 = "video/x-vnd.on2.vp9";
                                            wz6Var = wz6Var2;
                                            singletonList = u;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 19:
                                            str3 = "video/webm";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "application/pgs";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 20:
                                            str3 = "video/webm";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 21:
                                            str3 = "video/webm";
                                            str15 = "audio/vnd.dts.hd;profile=lbr";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 22:
                                            str3 = "video/webm";
                                            int i49 = vz6Var.R;
                                            String str18 = ayc.a;
                                            E = ayc.E(i49, ByteOrder.LITTLE_ENDIAN);
                                            if (E == 0) {
                                                j3e.g("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + vz6Var.R + ". Setting mimeType to audio/x-unknown");
                                                wz6Var = wz6Var2;
                                                i4 = i23;
                                                sparseArray = sparseArray3;
                                                str6 = "audio/x-unknown";
                                                i7 = -1;
                                                i6 = -1;
                                                i5 = -1;
                                                i13 = -1;
                                                i14 = -1;
                                                i8 = -1;
                                                i15 = -1;
                                                str8 = null;
                                                singletonList = null;
                                                if (vz6Var.P == null) {
                                                }
                                                str11 = str6;
                                                int i2422222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                hx4Var = new hx4();
                                                if (zt7.i(str11)) {
                                                }
                                                str12 = vz6Var.b;
                                                if (str12 != null) {
                                                }
                                                hx4Var.a = Integer.toString(i4);
                                                hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                hx4Var.s = zt7.n(str11);
                                                hx4Var.t = i16;
                                                hx4Var.d = vz6Var.c0;
                                                hx4Var.e = i2422222222222222222222222222;
                                                hx4Var.v = singletonList;
                                                hx4Var.k = str8;
                                                hx4Var.w = vz6Var.n;
                                                vz6Var.e0 = new ix4(hx4Var);
                                                wz6Var2 = wz6Var;
                                                vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                sparseArray.put(vz6Var.d, vz6Var);
                                                break;
                                            }
                                            wz6Var = wz6Var2;
                                            i5 = E;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "audio/raw";
                                            i7 = -1;
                                            i6 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 23:
                                            str3 = "video/webm";
                                            E = ayc.H(vz6Var.R, ByteOrder.BIG_ENDIAN);
                                            if (E == 0) {
                                                j3e.g("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + vz6Var.R + ". Setting mimeType to audio/x-unknown");
                                                wz6Var = wz6Var2;
                                                i4 = i23;
                                                sparseArray = sparseArray3;
                                                str6 = "audio/x-unknown";
                                                i7 = -1;
                                                i6 = -1;
                                                i5 = -1;
                                                i13 = -1;
                                                i14 = -1;
                                                i8 = -1;
                                                i15 = -1;
                                                str8 = null;
                                                singletonList = null;
                                                if (vz6Var.P == null) {
                                                }
                                                str11 = str6;
                                                int i242222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                hx4Var = new hx4();
                                                if (zt7.i(str11)) {
                                                }
                                                str12 = vz6Var.b;
                                                if (str12 != null) {
                                                }
                                                hx4Var.a = Integer.toString(i4);
                                                hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                hx4Var.s = zt7.n(str11);
                                                hx4Var.t = i16;
                                                hx4Var.d = vz6Var.c0;
                                                hx4Var.e = i242222222222222222222222222222;
                                                hx4Var.v = singletonList;
                                                hx4Var.k = str8;
                                                hx4Var.w = vz6Var.n;
                                                vz6Var.e0 = new ix4(hx4Var);
                                                wz6Var2 = wz6Var;
                                                vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                sparseArray.put(vz6Var.d, vz6Var);
                                                break;
                                            }
                                            wz6Var = wz6Var2;
                                            i5 = E;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "audio/raw";
                                            i7 = -1;
                                            i6 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 24:
                                            str3 = "video/webm";
                                            int i50 = vz6Var.R;
                                            String str19 = ayc.a;
                                            E = ayc.H(i50, ByteOrder.LITTLE_ENDIAN);
                                            if (E == 0) {
                                                j3e.g("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + vz6Var.R + ". Setting mimeType to audio/x-unknown");
                                                wz6Var = wz6Var2;
                                                i4 = i23;
                                                sparseArray = sparseArray3;
                                                str6 = "audio/x-unknown";
                                                i7 = -1;
                                                i6 = -1;
                                                i5 = -1;
                                                i13 = -1;
                                                i14 = -1;
                                                i8 = -1;
                                                i15 = -1;
                                                str8 = null;
                                                singletonList = null;
                                                if (vz6Var.P == null) {
                                                }
                                                str11 = str6;
                                                int i24222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                                hx4Var = new hx4();
                                                if (zt7.i(str11)) {
                                                }
                                                str12 = vz6Var.b;
                                                if (str12 != null) {
                                                }
                                                hx4Var.a = Integer.toString(i4);
                                                hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                                hx4Var.s = zt7.n(str11);
                                                hx4Var.t = i16;
                                                hx4Var.d = vz6Var.c0;
                                                hx4Var.e = i24222222222222222222222222222222;
                                                hx4Var.v = singletonList;
                                                hx4Var.k = str8;
                                                hx4Var.w = vz6Var.n;
                                                vz6Var.e0 = new ix4(hx4Var);
                                                wz6Var2 = wz6Var;
                                                vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                                sparseArray.put(vz6Var.d, vz6Var);
                                                break;
                                            }
                                            wz6Var = wz6Var2;
                                            i5 = E;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "audio/raw";
                                            i7 = -1;
                                            i6 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 25:
                                        case 26:
                                            str3 = "video/webm";
                                            wz6Var = wz6Var2;
                                            singletonList = b16.v(wz6.s0, vz6Var.a(str14));
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "text/x-ssa";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 27:
                                            str3 = "video/webm";
                                            ls5 a3 = ls5.a(new ye8(vz6Var.a(vz6Var.c)), false, null);
                                            List list2 = a3.a;
                                            vz6Var.f0 = a3.b;
                                            str9 = a3.n;
                                            i8 = a3.h;
                                            i9 = a3.j;
                                            list = list2;
                                            i10 = a3.i;
                                            i11 = a3.f;
                                            i12 = a3.g;
                                            str10 = "video/hevc";
                                            wz6Var = wz6Var2;
                                            sparseArray = sparseArray3;
                                            i14 = i10;
                                            str6 = str10;
                                            str8 = str9;
                                            singletonList = list;
                                            i5 = -1;
                                            i4 = i23;
                                            i13 = i9;
                                            i15 = i12;
                                            i7 = i11;
                                            i6 = -1;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 28:
                                            str3 = "video/webm";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "text/vtt";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 29:
                                            str3 = "video/webm";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = "application/x-subrip";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case j38.S /* 30 */:
                                            str3 = "video/webm";
                                            str15 = "video/mpeg2";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i24222222222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i24222222222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case 31:
                                            str3 = "video/webm";
                                            u = Collections.singletonList(vz6Var.a(str14));
                                            int i51 = vz6Var.R;
                                            String str20 = ayc.a;
                                            H = ayc.H(i51, ByteOrder.LITTLE_ENDIAN);
                                            str15 = "audio/alac";
                                            break;
                                        case ' ':
                                            str3 = "video/webm";
                                            str15 = "audio/eac3";
                                            wz6Var = wz6Var2;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str15;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i242222222222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i242222222222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        case '!':
                                            str3 = "video/webm";
                                            u = Collections.singletonList(vz6Var.a(str14));
                                            int i52 = vz6Var.R;
                                            String str21 = ayc.a;
                                            H = ayc.H(i52, ByteOrder.LITTLE_ENDIAN);
                                            str15 = "audio/flac";
                                            break;
                                        case '\"':
                                            ArrayList arrayList3 = new ArrayList(3);
                                            arrayList3.add(vz6Var.a(vz6Var.c));
                                            ByteBuffer allocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            str3 = "video/webm";
                                            arrayList3.add(allocate.order(byteOrder).putLong(vz6Var.U).array());
                                            arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(vz6Var.V).array());
                                            str4 = "audio/opus";
                                            i6 = 5760;
                                            wz6Var = wz6Var2;
                                            singletonList = arrayList3;
                                            i4 = i23;
                                            sparseArray = sparseArray3;
                                            str6 = str4;
                                            i7 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i8 = -1;
                                            i15 = -1;
                                            str8 = null;
                                            if (vz6Var.P == null) {
                                            }
                                            str11 = str6;
                                            int i2422222222222222222222222222222222222222 = (vz6Var.b0 ? 1 : 0) | (vz6Var.a0 ? 2 : 0);
                                            hx4Var = new hx4();
                                            if (zt7.i(str11)) {
                                            }
                                            str12 = vz6Var.b;
                                            if (str12 != null) {
                                            }
                                            hx4Var.a = Integer.toString(i4);
                                            hx4Var.r = zt7.n(vz6Var.a ? str3 : "video/x-matroska");
                                            hx4Var.s = zt7.n(str11);
                                            hx4Var.t = i16;
                                            hx4Var.d = vz6Var.c0;
                                            hx4Var.e = i2422222222222222222222222222222222222222;
                                            hx4Var.v = singletonList;
                                            hx4Var.k = str8;
                                            hx4Var.w = vz6Var.n;
                                            vz6Var.e0 = new ix4(hx4Var);
                                            wz6Var2 = wz6Var;
                                            vz6Var.d0 = wz6Var2.q0.n1(vz6Var.d, vz6Var.f);
                                            sparseArray.put(vz6Var.d, vz6Var);
                                            break;
                                        default:
                                            throw bf8.a("Unrecognized codec identifier.", null);
                                    }
                            }
                            wz6Var2.B = null;
                            return true;
                        }
                        if (i22 == 17849) {
                            for (int i53 = 0; i53 < sparseArray3.size(); i53++) {
                                wz6Var2.q((vz6) sparseArray3.valueAt(i53));
                            }
                        } else {
                            if (i22 == 19899) {
                                int i54 = wz6Var2.D;
                                if (i54 != -1) {
                                    long j2 = wz6Var2.E;
                                    if (j2 != -1) {
                                        if (i54 == 475249515) {
                                            wz6Var2.N = j2;
                                            return true;
                                        }
                                        if (i54 == 374648427) {
                                            wz6Var2.P = j2;
                                            return true;
                                        }
                                    }
                                }
                                throw bf8.a("Mandatory element SeekID or SeekPosition not found", null);
                            }
                            if (i22 == 25152) {
                                wz6Var2.h(i22);
                                vz6 vz6Var2 = wz6Var2.B;
                                if (vz6Var2.j) {
                                    umc umcVar = vz6Var2.l;
                                    if (umcVar == null) {
                                        throw bf8.a("Encrypted Track found but ContentEncKeyID was not found", null);
                                    }
                                    vz6Var2.n = new dy3(null, true, new cy3(r81.b, null, "video/webm", umcVar.b));
                                    return true;
                                }
                            } else if (i22 == 28032) {
                                wz6Var2.h(i22);
                                vz6 vz6Var3 = wz6Var2.B;
                                if (vz6Var3.j && vz6Var3.k != null) {
                                    throw bf8.a("Combining encryption and compression is not supported", null);
                                }
                            } else if (i22 == 357149030) {
                                if (wz6Var2.v == -9223372036854775807L) {
                                    wz6Var2.v = 1000000L;
                                }
                                long j3 = wz6Var2.w;
                                if (j3 != -9223372036854775807L) {
                                    wz6Var2.x = wz6Var2.p(j3);
                                    return true;
                                }
                            } else {
                                if (i22 == 374648427) {
                                    if (sparseArray3.size() == 0) {
                                        throw bf8.a("No valid tracks were found", null);
                                    }
                                    boolean z3 = !wz6Var2.e || wz6Var2.N == -1 || wz6Var2.C;
                                    int i55 = -1;
                                    int i56 = -1;
                                    int i57 = -1;
                                    int i58 = -1;
                                    for (int i59 = 0; i59 < sparseArray3.size(); i59++) {
                                        vz6 vz6Var4 = (vz6) sparseArray3.valueAt(i59);
                                        int i60 = vz6Var4.f;
                                        if (i60 == 2) {
                                            if (vz6Var4.b0) {
                                                i55 = vz6Var4.d;
                                            }
                                            if (i56 == -1) {
                                                i56 = vz6Var4.d;
                                            }
                                        } else if (i60 == 1) {
                                            if (vz6Var4.b0) {
                                                i57 = vz6Var4.d;
                                            }
                                            if (i58 == -1) {
                                                i58 = vz6Var4.d;
                                            }
                                        }
                                        if (z3 && !vz6Var4.X) {
                                            wz6Var2.q(vz6Var4);
                                            vz6Var4.d0.getClass();
                                            vmc vmcVar = vz6Var4.d0;
                                            ix4 ix4Var = vz6Var4.e0;
                                            ix4Var.getClass();
                                            vmcVar.g(ix4Var);
                                        }
                                    }
                                    if (i55 != -1) {
                                        wz6Var2.L = i55;
                                    } else if (i56 != -1) {
                                        wz6Var2.L = i56;
                                    } else if (i57 != -1) {
                                        wz6Var2.L = i57;
                                    } else if (i58 != -1) {
                                        wz6Var2.L = i58;
                                    } else {
                                        wz6Var2.L = sparseArray3.size() > 0 ? ((vz6) sparseArray3.valueAt(0)).d : -1;
                                    }
                                    wz6Var2.S = true;
                                    if (wz6Var2.R != -1) {
                                        wz6Var2.m();
                                    }
                                    if (!z3) {
                                        return true;
                                    }
                                    wz6Var2.l();
                                    return true;
                                }
                                if (i22 != 475249515) {
                                    if (i22 == 182) {
                                        sz6 sz6Var2 = wz6Var2.A;
                                        sz6Var2.getClass();
                                        long j4 = sz6Var2.a;
                                        if (j4 != 0) {
                                            wz6Var2.d.put(j4, sz6Var2);
                                        }
                                        wz6Var2.A = null;
                                        return true;
                                    }
                                    if (i22 == 183 && !wz6Var2.C) {
                                        wz6Var2.g(i22);
                                        if (wz6Var2.H != -9223372036854775807L && (i21 = wz6Var2.I) != -1 && wz6Var2.J != -1) {
                                            List list3 = (List) sparseArray2.get(i21);
                                            if (list3 == null) {
                                                list3 = new ArrayList();
                                                sparseArray2.put(wz6Var2.I, list3);
                                            }
                                            list3.add(new tz6(wz6Var2.H, wz6Var2.u + wz6Var2.J, wz6Var2.K));
                                            return true;
                                        }
                                    }
                                    return true;
                                }
                                if (!wz6Var2.C) {
                                    int i61 = 0;
                                    while (true) {
                                        if (i61 < sparseArray2.size()) {
                                            if (((List) sparseArray2.valueAt(i61)).isEmpty()) {
                                                i61++;
                                            } else if (wz6Var2.x != -9223372036854775807L) {
                                                for (int i62 = 0; i62 < sparseArray2.size(); i62++) {
                                                    Collections.sort((List) sparseArray2.valueAt(i62));
                                                }
                                                wz6Var2.q0.A1(new uz6(sparseArray2, wz6Var2.x, wz6Var2.L, wz6Var2.u, wz6Var2.t));
                                            }
                                        }
                                    }
                                    wz6Var2.q0.A1(new kf0(wz6Var2.x));
                                    wz6Var2.C = true;
                                    wz6Var2.G = false;
                                    for (int i63 = 0; i63 < sparseArray3.size(); i63++) {
                                        vz6 vz6Var5 = (vz6) sparseArray3.valueAt(i63);
                                        if (!vz6Var5.X) {
                                            wz6Var2.q(vz6Var5);
                                            vz6Var5.d0.getClass();
                                            vmc vmcVar2 = vz6Var5.d0;
                                            ix4 ix4Var2 = vz6Var5.e0;
                                            ix4Var2.getClass();
                                            vmcVar2.g(ix4Var2);
                                        }
                                    }
                                    wz6Var2.l();
                                    return true;
                                }
                            }
                        }
                    } else if (wz6Var2.V == 2) {
                        vz6 vz6Var6 = (vz6) sparseArray3.get(wz6Var2.b0);
                        vz6Var6.d0.getClass();
                        if (wz6Var2.g0 > 0 && "A_OPUS".equals(vz6Var6.c)) {
                            ye8 ye8Var3 = wz6Var2.r;
                            byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(wz6Var2.g0).array();
                            ye8Var3.getClass();
                            ye8Var3.L(array.length, array);
                        }
                        int i64 = 0;
                        for (int i65 = 0; i65 < wz6Var2.Z; i65++) {
                            i64 += wz6Var2.a0[i65];
                        }
                        int i66 = 0;
                        while (i66 < wz6Var2.Z) {
                            long j5 = wz6Var2.W + ((vz6Var6.g * i66) / 1000);
                            int i67 = wz6Var2.d0;
                            if (i66 == 0 && !wz6Var2.f0) {
                                i67 |= 1;
                            }
                            int i68 = wz6Var2.a0[i66];
                            int i69 = i64 - i68;
                            wz6Var2.i(vz6Var6, j5, i67, i68, i69);
                            i66++;
                            i64 = i69;
                        }
                        wz6Var2.V = (byte) 0;
                        return true;
                    }
                    return true;
                }
                z = true;
            } else {
                z = true;
                i = 8;
            }
            byte b3 = this.e;
            xyc xycVar = this.c;
            if (b3 == 0) {
                int i70 = 4;
                int i71 = 0;
                long e = xycVar.e(xg3Var, z, false, 4);
                if (e == -2) {
                    xg3Var.t();
                    while (true) {
                        byte[] bArr11 = this.a;
                        xg3Var.e(i71, i70, bArr11);
                        byte b4 = bArr11[i71];
                        int i72 = i;
                        int i73 = 0;
                        while (true) {
                            if (i73 >= i72) {
                                i3 = -1;
                            } else if ((xyc.d[i73] & b4) != 0) {
                                i3 = i73 + 1;
                            } else {
                                i73++;
                                i72 = 8;
                            }
                        }
                        if (i3 != -1 && i3 <= 4) {
                            b = (int) xyc.b(i3, false, bArr11);
                            Object obj = this.d.a;
                            if (b == 357149030 || b == 272869232 || b == 524531317 || b == 475249515 || b == 374648427) {
                            }
                        }
                        xg3Var.v(1);
                        i70 = 4;
                        i71 = 0;
                        i = 8;
                    }
                    xg3Var.v(i3);
                    e = b;
                }
                z = true;
                z2 = false;
                if (e == -1) {
                    return false;
                }
                this.f = (int) e;
                this.e = (byte) 1;
                b3 = 1;
            } else {
                z2 = false;
            }
            if (b3 == z) {
                this.g = xycVar.e(xg3Var, z2, z, 8);
                this.e = (byte) 2;
            }
            ei3 ei3Var2 = this.d;
            int i74 = this.f;
            Object obj2 = ei3Var2.a;
            switch (i74) {
                case 128:
                case j38.Y1 /* 143 */:
                case j38.p2 /* 160 */:
                case j38.v2 /* 166 */:
                case j38.D2 /* 174 */:
                case j38.L2 /* 182 */:
                case j38.M2 /* 183 */:
                case j38.Q2 /* 187 */:
                case j38.A3 /* 224 */:
                case j38.B3 /* 225 */:
                case 16868:
                case 17849:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 272869232:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    i2 = 1;
                    break;
                case j38.O1 /* 131 */:
                case 136:
                case 137:
                case j38.a2 /* 145 */:
                case j38.b2 /* 146 */:
                case j38.h2 /* 152 */:
                case j38.k2 /* 155 */:
                case j38.o2 /* 159 */:
                case j38.F2 /* 176 */:
                case j38.I2 /* 179 */:
                case j38.P2 /* 186 */:
                case 215:
                case j38.H3 /* 231 */:
                case j38.N3 /* 238 */:
                case 240:
                case 241:
                case j38.V3 /* 247 */:
                case j38.Z3 /* 251 */:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21938:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 29636:
                case 29637:
                case 30114:
                case 30321:
                case 2352003:
                case 2807729:
                    i2 = 2;
                    break;
                case j38.Q1 /* 133 */:
                case j38.R1 /* 134 */:
                case 17026:
                case 17276:
                case 21358:
                case 2274716:
                    i2 = 3;
                    break;
                case j38.q2 /* 161 */:
                case j38.s2 /* 163 */:
                case j38.u2 /* 165 */:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    i2 = 4;
                    break;
                case j38.K2 /* 181 */:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    i2 = 5;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 != 0) {
                if (i2 == 1) {
                    long position = xg3Var.getPosition();
                    arrayDeque.push(new mg3(this.f, this.g + position));
                    this.d.Z0(position, this.f, this.g);
                    this.e = (byte) 0;
                    return true;
                }
                if (i2 == 2) {
                    long j6 = this.g;
                    if (j6 <= 8) {
                        ei3Var2.J0(i74, b(xg3Var, (int) j6));
                        this.e = (byte) 0;
                        return true;
                    }
                    throw bf8.a("Invalid integer size: " + this.g, null);
                }
                if (i2 == 3) {
                    byte b5 = 0;
                    long j7 = this.g;
                    if (j7 > 2147483647L) {
                        throw bf8.a("String element size: " + this.g, null);
                    }
                    int i75 = (int) j7;
                    if (i75 == 0) {
                        str = "";
                    } else {
                        byte[] bArr12 = new byte[i75];
                        xg3Var.readFully(bArr12, 0, i75);
                        while (i75 > 0 && bArr12[i75 - 1] == 0) {
                            i75--;
                        }
                        b5 = 0;
                        str = new String(bArr12, 0, i75);
                    }
                    ei3Var2.a1(i74, str);
                    this.e = b5;
                    return true;
                }
                if (i2 == 4) {
                    ei3Var2.d(i74, (int) this.g, xg3Var);
                    this.e = (byte) 0;
                    return true;
                }
                if (i2 != 5) {
                    throw bf8.a("Invalid element type " + i2, null);
                }
                long j8 = this.g;
                if (j8 != 4 && j8 != 8) {
                    throw bf8.a("Invalid float size: " + this.g, null);
                }
                int i76 = (int) j8;
                double intBitsToFloat = i76 == 4 ? Float.intBitsToFloat((int) r5) : Double.longBitsToDouble(b(xg3Var, i76));
                wz6 wz6Var3 = (wz6) ei3Var2.a;
                if (i74 == 181) {
                    wz6Var3.h(i74);
                    wz6Var3.B.T = (int) intBitsToFloat;
                } else if (i74 != 17545) {
                    switch (i74) {
                        case 21969:
                            wz6Var3.h(i74);
                            wz6Var3.B.F = (float) intBitsToFloat;
                            break;
                        case 21970:
                            wz6Var3.h(i74);
                            wz6Var3.B.G = (float) intBitsToFloat;
                            break;
                        case 21971:
                            wz6Var3.h(i74);
                            wz6Var3.B.H = (float) intBitsToFloat;
                            break;
                        case 21972:
                            wz6Var3.h(i74);
                            wz6Var3.B.I = (float) intBitsToFloat;
                            break;
                        case 21973:
                            wz6Var3.h(i74);
                            wz6Var3.B.J = (float) intBitsToFloat;
                            break;
                        case 21974:
                            wz6Var3.h(i74);
                            wz6Var3.B.K = (float) intBitsToFloat;
                            break;
                        case 21975:
                            wz6Var3.h(i74);
                            wz6Var3.B.L = (float) intBitsToFloat;
                            break;
                        case 21976:
                            wz6Var3.h(i74);
                            wz6Var3.B.M = (float) intBitsToFloat;
                            break;
                        case 21977:
                            wz6Var3.h(i74);
                            wz6Var3.B.N = (float) intBitsToFloat;
                            break;
                        case 21978:
                            wz6Var3.h(i74);
                            wz6Var3.B.O = (float) intBitsToFloat;
                            break;
                        default:
                            switch (i74) {
                                case 30323:
                                    wz6Var3.h(i74);
                                    wz6Var3.B.v = (float) intBitsToFloat;
                                    break;
                                case 30324:
                                    wz6Var3.h(i74);
                                    wz6Var3.B.w = (float) intBitsToFloat;
                                    break;
                                case 30325:
                                    wz6Var3.h(i74);
                                    wz6Var3.B.x = (float) intBitsToFloat;
                                    break;
                            }
                    }
                } else {
                    wz6Var3.w = (long) intBitsToFloat;
                }
                this.e = (byte) 0;
                return true;
            }
            xg3Var.v((int) this.g);
            this.e = (byte) 0;
        }
    }

    public final long b(xg3 xg3Var, int i) {
        xg3Var.f(this.a, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (r5[i2] & 255);
        }
        return j;
    }
}
