// default package

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class sr6 extends hr6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public h2a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public foc L1;
    public foc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public rr6 Q1;
    public pmc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final bec c1;
    public final byte d1;
    public final boolean e1;
    public final rmc f1;
    public final vz0 g1;
    public final dn4 h1;
    public final e27 i1;
    public final long j1;
    public final smc k1;
    public final PriorityQueue l1;
    public ud0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public eoc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public xl8 w1;
    public gua x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sr6(qr6 qr6Var) {
        super(r0.getApplicationContext(), 2, qr6Var.c);
        Context context = qr6Var.a;
        Context applicationContext = context.getApplicationContext();
        this.a1 = applicationContext;
        this.d1 = qr6Var.g;
        this.r1 = null;
        this.c1 = new bec(qr6Var.e, qr6Var.f);
        byte b = 1;
        this.b1 = this.r1 == null;
        this.f1 = new rmc(applicationContext, this, qr6Var.d);
        this.g1 = new vz0();
        this.h1 = new dn4(new sq6(this, b));
        HashSet hashSet = ux6.a;
        this.e1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.x1 = gua.c;
        this.z1 = 1;
        this.A1 = 0;
        this.L1 = foc.d;
        this.P1 = 0;
        this.M1 = null;
        this.N1 = -1000;
        this.S1 = -9223372036854775807L;
        this.i1 = new e27((byte) 6);
        this.l1 = new PriorityQueue();
        this.j1 = -15000L;
        this.k1 = new smc();
        this.F1 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x064c, code lost:
    
        if (r0.equals("ELUGA_Ray_X") == false) goto L503;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0796, code lost:
    
        if (r13.equals("JSN-L21") != false) goto L508;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0798 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean J0(String str) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (sr6.class) {
            if (!W1) {
                HashSet hashSet = ux6.a;
                int i = Build.VERSION.SDK_INT;
                char c = 28;
                if (i <= 28) {
                    String str2 = Build.DEVICE;
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1339091551:
                            if (str2.equals("dangal")) {
                                z2 = false;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1220081023:
                            if (str2.equals("dangalFHD")) {
                                z2 = true;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1220066608:
                            if (str2.equals("dangalUHD")) {
                                z2 = 2;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1012436106:
                            if (str2.equals("oneday")) {
                                z2 = 3;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -760312546:
                            if (str2.equals("aquaman")) {
                                z2 = 4;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -64886864:
                            if (str2.equals("magnolia")) {
                                z2 = 5;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 3415681:
                            if (str2.equals("once")) {
                                z2 = 6;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 825323514:
                            if (str2.equals("machuca")) {
                                z2 = 7;
                                break;
                            }
                            z2 = -1;
                            break;
                        default:
                            z2 = -1;
                            break;
                    }
                    switch (z2) {
                        case false:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                            z3 = true;
                            break;
                    }
                    X1 = z3;
                    W1 = true;
                }
                if (i > 27 || !"HWEML".equals(Build.DEVICE)) {
                    String str3 = Build.MODEL;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -349662828:
                            if (str3.equals("AFTJMST12")) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case -321033677:
                            if (str3.equals("AFTKMST12")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case 2006354:
                            if (str3.equals("AFTA")) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        case 2006367:
                            if (str3.equals("AFTN")) {
                                z = 3;
                                break;
                            }
                            z = -1;
                            break;
                        case 2006371:
                            if (str3.equals("AFTR")) {
                                z = 4;
                                break;
                            }
                            z = -1;
                            break;
                        case 1785421873:
                            if (str3.equals("AFTEU011")) {
                                z = 5;
                                break;
                            }
                            z = -1;
                            break;
                        case 1785421876:
                            if (str3.equals("AFTEU014")) {
                                z = 6;
                                break;
                            }
                            z = -1;
                            break;
                        case 1798172390:
                            if (str3.equals("AFTSO001")) {
                                z = 7;
                                break;
                            }
                            z = -1;
                            break;
                        case 2119412532:
                            if (str3.equals("AFTEUFF014")) {
                                z = 8;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        default:
                            if (i <= 26) {
                                String str4 = Build.DEVICE;
                                str4.getClass();
                                switch (str4.hashCode()) {
                                    case -2144781245:
                                        if (str4.equals("GIONEE_SWW1609")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2144781185:
                                        if (str4.equals("GIONEE_SWW1627")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2144781160:
                                        if (str4.equals("GIONEE_SWW1631")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2097309513:
                                        if (str4.equals("K50a40")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2022874474:
                                        if (str4.equals("CP8676_I02")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1978993182:
                                        if (str4.equals("NX541J")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1978990237:
                                        if (str4.equals("NX573J")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1936688988:
                                        if (str4.equals("PGN528")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1936688066:
                                        if (str4.equals("PGN610")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1936688065:
                                        if (str4.equals("PGN611")) {
                                            c = '\t';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1931988508:
                                        if (str4.equals("AquaPowerM")) {
                                            c = '\n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1885099851:
                                        if (str4.equals("RAIJIN")) {
                                            c = 11;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1696512866:
                                        if (str4.equals("XT1663")) {
                                            c = '\f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1680025915:
                                        if (str4.equals("ComioS1")) {
                                            c = '\r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1615810839:
                                        if (str4.equals("Phantom6")) {
                                            c = 14;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1600724499:
                                        if (str4.equals("pacificrim")) {
                                            c = 15;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1554255044:
                                        if (str4.equals("vernee_M5")) {
                                            c = 16;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1481772737:
                                        if (str4.equals("panell_dl")) {
                                            c = 17;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1481772730:
                                        if (str4.equals("panell_ds")) {
                                            c = 18;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1481772729:
                                        if (str4.equals("panell_dt")) {
                                            c = 19;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1320080169:
                                        if (str4.equals("GiONEE_GBL7319")) {
                                            c = 20;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1217592143:
                                        if (str4.equals("BRAVIA_ATV2")) {
                                            c = 21;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1180384755:
                                        if (str4.equals("iris60")) {
                                            c = 22;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1139198265:
                                        if (str4.equals("Slate_Pro")) {
                                            c = 23;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1052835013:
                                        if (str4.equals("namath")) {
                                            c = 24;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -993250464:
                                        if (str4.equals("A10-70F")) {
                                            c = 25;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -993250458:
                                        if (str4.equals("A10-70L")) {
                                            c = 26;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -965403638:
                                        if (str4.equals("s905x018")) {
                                            c = 27;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -958336948:
                                        break;
                                    case -879245230:
                                        if (str4.equals("tcl_eu")) {
                                            c = 29;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -842500323:
                                        if (str4.equals("nicklaus_f")) {
                                            c = 30;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -821392978:
                                        if (str4.equals("A7000-a")) {
                                            c = 31;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -797483286:
                                        if (str4.equals("SVP-DTV15")) {
                                            c = ' ';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -794946968:
                                        if (str4.equals("watson")) {
                                            c = '!';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -788334647:
                                        if (str4.equals("whyred")) {
                                            c = '\"';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -782144577:
                                        if (str4.equals("OnePlus5T")) {
                                            c = '#';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -575125681:
                                        if (str4.equals("GiONEE_CBL7513")) {
                                            c = '$';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -521118391:
                                        if (str4.equals("GIONEE_GBL7360")) {
                                            c = '%';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -430914369:
                                        if (str4.equals("Pixi4-7_3G")) {
                                            c = '&';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -290434366:
                                        if (str4.equals("taido_row")) {
                                            c = '\'';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -282781963:
                                        if (str4.equals("BLACK-1X")) {
                                            c = '(';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -277133239:
                                        if (str4.equals("Z12_PRO")) {
                                            c = ')';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -173639913:
                                        if (str4.equals("ELUGA_A3_Pro")) {
                                            c = '*';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -56598463:
                                        if (str4.equals("woods_fn")) {
                                            c = '+';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2126:
                                        if (str4.equals("C1")) {
                                            c = ',';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2564:
                                        if (str4.equals("Q5")) {
                                            c = '-';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2715:
                                        if (str4.equals("V1")) {
                                            c = '.';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2719:
                                        if (str4.equals("V5")) {
                                            c = '/';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3091:
                                        if (str4.equals("b5")) {
                                            c = '0';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3483:
                                        if (str4.equals("mh")) {
                                            c = '1';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 73405:
                                        if (str4.equals("JGZ")) {
                                            c = '2';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 75537:
                                        if (str4.equals("M04")) {
                                            c = '3';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 75739:
                                        if (str4.equals("M5c")) {
                                            c = '4';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76779:
                                        if (str4.equals("MX6")) {
                                            c = '5';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 78669:
                                        if (str4.equals("P85")) {
                                            c = '6';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 79305:
                                        if (str4.equals("PLE")) {
                                            c = '7';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 80618:
                                        if (str4.equals("QX1")) {
                                            c = '8';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 88274:
                                        if (str4.equals("Z80")) {
                                            c = '9';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 98846:
                                        if (str4.equals("cv1")) {
                                            c = ':';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 98848:
                                        if (str4.equals("cv3")) {
                                            c = ';';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 99329:
                                        if (str4.equals("deb")) {
                                            c = '<';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 101481:
                                        if (str4.equals("flo")) {
                                            c = '=';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1513190:
                                        if (str4.equals("1601")) {
                                            c = '>';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1514184:
                                        if (str4.equals("1713")) {
                                            c = '?';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1514185:
                                        if (str4.equals("1714")) {
                                            c = '@';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133089:
                                        if (str4.equals("F01H")) {
                                            c = 'A';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133091:
                                        if (str4.equals("F01J")) {
                                            c = 'B';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133120:
                                        if (str4.equals("F02H")) {
                                            c = 'C';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133151:
                                        if (str4.equals("F03H")) {
                                            c = 'D';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133182:
                                        if (str4.equals("F04H")) {
                                            c = 'E';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133184:
                                        if (str4.equals("F04J")) {
                                            c = 'F';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2436959:
                                        if (str4.equals("P681")) {
                                            c = 'G';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2463773:
                                        if (str4.equals("Q350")) {
                                            c = 'H';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2464648:
                                        if (str4.equals("Q427")) {
                                            c = 'I';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2689555:
                                        if (str4.equals("XE2X")) {
                                            c = 'J';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3154429:
                                        if (str4.equals("fugu")) {
                                            c = 'K';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3284551:
                                        if (str4.equals("kate")) {
                                            c = 'L';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3351335:
                                        if (str4.equals("mido")) {
                                            c = 'M';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3386211:
                                        if (str4.equals("p212")) {
                                            c = 'N';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 41325051:
                                        if (str4.equals("MEIZU_M5")) {
                                            c = 'O';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 51349633:
                                        if (str4.equals("601LV")) {
                                            c = 'P';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 51350594:
                                        if (str4.equals("602LV")) {
                                            c = 'Q';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 55178625:
                                        if (str4.equals("Aura_Note_2")) {
                                            c = 'R';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 61542055:
                                        if (str4.equals("A1601")) {
                                            c = 'S';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 65355429:
                                        if (str4.equals("E5643")) {
                                            c = 'T';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66214468:
                                        if (str4.equals("F3111")) {
                                            c = 'U';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66214470:
                                        if (str4.equals("F3113")) {
                                            c = 'V';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66214473:
                                        if (str4.equals("F3116")) {
                                            c = 'W';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66215429:
                                        if (str4.equals("F3211")) {
                                            c = 'X';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66215431:
                                        if (str4.equals("F3213")) {
                                            c = 'Y';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66215433:
                                        if (str4.equals("F3215")) {
                                            c = 'Z';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66216390:
                                        if (str4.equals("F3311")) {
                                            c = '[';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76402249:
                                        if (str4.equals("PRO7S")) {
                                            c = '\\';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76404105:
                                        if (str4.equals("Q4260")) {
                                            c = ']';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76404911:
                                        if (str4.equals("Q4310")) {
                                            c = '^';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 80963634:
                                        if (str4.equals("V23GB")) {
                                            c = '_';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 82882791:
                                        if (str4.equals("X3_HK")) {
                                            c = '`';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 98715550:
                                        if (str4.equals("i9031")) {
                                            c = 'a';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 101370885:
                                        if (str4.equals("l5460")) {
                                            c = 'b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 102844228:
                                        if (str4.equals("le_x6")) {
                                            c = 'c';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 165221241:
                                        if (str4.equals("A2016a40")) {
                                            c = 'd';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 182191441:
                                        if (str4.equals("CPY83_I00")) {
                                            c = 'e';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 245388979:
                                        if (str4.equals("marino_f")) {
                                            c = 'f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 287431619:
                                        if (str4.equals("griffin")) {
                                            c = 'g';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 307593612:
                                        if (str4.equals("A7010a48")) {
                                            c = 'h';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 308517133:
                                        if (str4.equals("A7020a48")) {
                                            c = 'i';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316215098:
                                        if (str4.equals("TB3-730F")) {
                                            c = 'j';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316215116:
                                        if (str4.equals("TB3-730X")) {
                                            c = 'k';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316246811:
                                        if (str4.equals("TB3-850F")) {
                                            c = 'l';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316246818:
                                        if (str4.equals("TB3-850M")) {
                                            c = 'm';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 407160593:
                                        if (str4.equals("Pixi5-10_4G")) {
                                            c = 'n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 507412548:
                                        if (str4.equals("QM16XE_U")) {
                                            c = 'o';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 793982701:
                                        if (str4.equals("GIONEE_WBL5708")) {
                                            c = 'p';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 794038622:
                                        if (str4.equals("GIONEE_WBL7365")) {
                                            c = 'q';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 794040393:
                                        if (str4.equals("GIONEE_WBL7519")) {
                                            c = 'r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 835649806:
                                        if (str4.equals("manning")) {
                                            c = 's';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 917340916:
                                        if (str4.equals("A7000plus")) {
                                            c = 't';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 958008161:
                                        if (str4.equals("j2xlteins")) {
                                            c = 'u';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1060579533:
                                        if (str4.equals("panell_d")) {
                                            c = 'v';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1150207623:
                                        if (str4.equals("LS-5017")) {
                                            c = 'w';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1176899427:
                                        if (str4.equals("itel_S41")) {
                                            c = 'x';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1280332038:
                                        if (str4.equals("hwALE-H")) {
                                            c = 'y';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1306947716:
                                        if (str4.equals("EverStar_S")) {
                                            c = 'z';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1349174697:
                                        if (str4.equals("htc_e56ml_dtul")) {
                                            c = '{';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1522194893:
                                        if (str4.equals("woods_f")) {
                                            c = '|';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1691543273:
                                        if (str4.equals("CPH1609")) {
                                            c = '}';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1691544261:
                                        if (str4.equals("CPH1715")) {
                                            c = '~';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1709443163:
                                        if (str4.equals("iball8735_9806")) {
                                            c = 127;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1865889110:
                                        if (str4.equals("santoni")) {
                                            c = 128;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1906253259:
                                        if (str4.equals("PB2-670M")) {
                                            c = 129;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1977196784:
                                        if (str4.equals("Infinix-X572")) {
                                            c = 130;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2006372676:
                                        if (str4.equals("BRAVIA_ATV3_4K")) {
                                            c = 131;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2019281702:
                                        if (str4.equals("DM-01K")) {
                                            c = 132;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2029784656:
                                        if (str4.equals("HWBLN-H")) {
                                            c = 133;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2030379515:
                                        if (str4.equals("HWCAM-H")) {
                                            c = 134;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2033393791:
                                        if (str4.equals("ASUS_X00AD_2")) {
                                            c = 135;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2047190025:
                                        if (str4.equals("ELUGA_Note")) {
                                            c = 136;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2047252157:
                                        if (str4.equals("ELUGA_Prim")) {
                                            c = 137;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2048319463:
                                        if (str4.equals("HWVNS-H")) {
                                            c = 138;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2048855701:
                                        if (str4.equals("HWWAS-H")) {
                                            c = 139;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                }
                            }
                            break;
                        case false:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                            break;
                    }
                    X1 = z3;
                    W1 = true;
                }
                z3 = true;
                X1 = z3;
                W1 = true;
            }
        }
        return X1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0079, code lost:
    
        if (r3.equals("video/av01") == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int K0(er6 er6Var, or4 or4Var) {
        int i = or4Var.A;
        int i2 = or4Var.B;
        if (i != -1 && i2 != -1) {
            String str = or4Var.t;
            str.getClass();
            char c = 1;
            if ("video/dolby-vision".equals(str)) {
                Pair b = mm2.b(or4Var);
                if (b != null) {
                    int intValue = ((Integer) b.first).intValue();
                    if (intValue == 512 || intValue == 1 || intValue == 2) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = "video/hevc";
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (str.equals("video/3gpp")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1662735862:
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c = 6;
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
                case 1:
                case 3:
                case 5:
                    return ((i * i2) * 3) / 4;
                case 2:
                    return Math.max(TLObject.FLAG_21, ((i * i2) * 3) / 4);
                case 4:
                    HashSet hashSet = ux6.a;
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !er6Var.f)))) {
                        return (((dkc.g(i2, 16) * dkc.g(i, 16)) << 8) * 3) / 4;
                    }
                    break;
                case 6:
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List L0(Context context, or4 or4Var, boolean z, boolean z2) {
        List e;
        String str = or4Var.t;
        if (str == null) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !yu5.b(context)) {
            String c = nr6.c(or4Var);
            if (c == null) {
                ws5 ws5Var2 = ys5.b;
                e = ig9.e;
            } else {
                e = nr6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return nr6.g(or4Var, z, z2);
    }

    public static int M0(er6 er6Var, or4 or4Var) {
        int i = or4Var.u;
        List list = or4Var.w;
        if (i == -1) {
            return K0(er6Var, or4Var);
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return or4Var.u + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if ((r7 + 1) >= 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        if (r7 < 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ef, code lost:
    
        r2 = ((sx7) r3.get(r7)).b.limit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fc, code lost:
    
        r2 = r5.position();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    @Override // hr6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(wb3 wb3Var) {
        boolean z;
        ByteBuffer byteBuffer;
        tx7 tx7Var;
        st5 st5Var;
        boolean z2 = false;
        if (!P0(wb3Var)) {
            boolean z3 = wb3Var.e < this.x;
            smc smcVar = this.k1;
            if (smcVar != null) {
                long j = smcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((r2 - r6) * smcVar.c) + smcVar.b);
                if (j != -9223372036854775807L && j < this.j1) {
                    z = true;
                    if ((!z3 || z) && !wb3Var.hasSupplementalData()) {
                        if (wb3Var.notDependedOn()) {
                            e27 e27Var = this.i1;
                            if (e27Var != null) {
                                ByteBuffer byteBuffer2 = (ByteBuffer) e27Var.b;
                                er6 er6Var = this.j0;
                                er6Var.getClass();
                                if (er6Var.b.equals("video/av01") && (byteBuffer = wb3Var.c) != null) {
                                    boolean z4 = z3 || this.U1 <= 0;
                                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                    asReadOnlyBuffer.flip();
                                    if (byteBuffer2.hasRemaining()) {
                                        e27Var.V(s3f.b(byteBuffer2));
                                        byteBuffer2.position(byteBuffer2.limit());
                                    }
                                    ArrayList b = s3f.b(asReadOnlyBuffer);
                                    e27Var.V(b);
                                    int size = b.size() - 1;
                                    int i = 0;
                                    while (size >= 0) {
                                        sx7 sx7Var = (sx7) b.get(size);
                                        byte b2 = sx7Var.a;
                                        if (b2 != 2 && b2 != 15) {
                                            if ((b2 == 3 && !z4) || ((b2 != 6 && b2 != 3) || (tx7Var = (tx7) e27Var.c) == null)) {
                                                break;
                                            }
                                            try {
                                                st5Var = new st5(tx7Var, sx7Var);
                                            } catch (rx7 unused) {
                                                st5Var = null;
                                            }
                                            if (st5Var != null) {
                                                if (st5Var.b) {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        if (((sx7) b.get(size)).a == 6 || ((sx7) b.get(size)).a == 3) {
                                            i++;
                                        }
                                        size--;
                                    }
                                    int limit = asReadOnlyBuffer.limit();
                                    if (limit == 0) {
                                        wb3Var.clear();
                                    } else if (limit != asReadOnlyBuffer.limit()) {
                                        ud0 ud0Var = this.m1;
                                        ud0Var.getClass();
                                        if (ud0Var.c + limit < asReadOnlyBuffer.capacity() && !wb3Var.getFlag(TLObject.FLAG_30)) {
                                            ByteBuffer byteBuffer3 = wb3Var.c;
                                            byteBuffer3.getClass();
                                            byteBuffer3.position(limit);
                                        }
                                    }
                                }
                            }
                            if (z2) {
                                if (!z3) {
                                    this.U1++;
                                }
                                this.l1.add(Long.valueOf(wb3Var.e));
                            }
                            return z2;
                        }
                        wb3Var.clear();
                        z2 = true;
                        if (z2) {
                        }
                        return z2;
                    }
                }
            }
            z = false;
            if (!z3) {
            }
            if (wb3Var.notDependedOn()) {
            }
            z2 = true;
            if (z2) {
            }
            return z2;
        }
        return false;
    }

    @Override // hr6, yh0
    public final void B(long j, long j2) {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            try {
                eocVar.q(j, j2);
            } catch (doc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override // hr6
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            or4 or4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((or4Var != null && or4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.F1 != null) {
            }
            return true;
        }
        return false;
    }

    @Override // hr6
    public final boolean C0(er6 er6Var) {
        return O0(er6Var);
    }

    @Override // hr6
    public final boolean D0() {
        er6 er6Var = this.j0;
        if (this.r1 != null && er6Var != null) {
            String str = er6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override // hr6, yh0
    public final void E(float f, float f2) {
        super.E(f, f2);
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.d(f);
        } else {
            this.f1.g(f);
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.c(f);
        }
    }

    @Override // hr6
    public final int F0(or4 or4Var) {
        boolean z;
        byte b = 0;
        if (!al7.m(or4Var.t)) {
            return ez6.a(0, 0, 0, 0);
        }
        boolean z2 = or4Var.x != null;
        Context context = this.a1;
        List L0 = L0(context, or4Var, z2, false);
        if (z2 && L0.isEmpty()) {
            L0 = L0(context, or4Var, false, false);
        }
        if (L0.isEmpty()) {
            return ez6.a(1, 0, 0, 0);
        }
        int i = or4Var.X;
        if (i != 0 && i != 2) {
            return ez6.a(2, 0, 0, 0);
        }
        er6 er6Var = (er6) L0.get(0);
        boolean e = er6Var.e(context, or4Var);
        if (!e) {
            for (int i2 = 1; i2 < L0.size(); i2++) {
                er6 er6Var2 = (er6) L0.get(i2);
                if (er6Var2.e(context, or4Var)) {
                    z = false;
                    e = true;
                    er6Var = er6Var2;
                    break;
                }
            }
        }
        z = true;
        int i3 = e ? 4 : 3;
        int i4 = er6Var.f(or4Var) ? 16 : 8;
        int i5 = er6Var.g ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(or4Var.t) && !yu5.b(context)) {
            i6 = 256;
        }
        if (e) {
            List L02 = L0(context, or4Var, z2, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = nr6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new n01(new ir6(context, or4Var, b), (byte) 6));
                er6 er6Var3 = (er6) arrayList.get(0);
                if (er6Var3.e(context, or4Var) && er6Var3.f(or4Var)) {
                    b = 32;
                }
            }
        }
        return i3 | i4 | b | i5 | i6;
    }

    @Override // yh0
    public final boolean I(long j) {
        if (this.H0 == -9223372036854775807L || j < this.G1) {
            return false;
        }
        long j2 = this.Q0;
        return j2 == -9223372036854775807L || j > j2;
    }

    @Override // hr6
    public final ac3 M(er6 er6Var, or4 or4Var, or4 or4Var2, boolean z) {
        int i;
        ac3 b = er6Var.b(or4Var, or4Var2);
        float f = or4Var.F;
        float f2 = or4Var2.F;
        int i2 = b.e;
        ud0 ud0Var = this.m1;
        ud0Var.getClass();
        if (or4Var2.A > ud0Var.a || or4Var2.B > ud0Var.b) {
            i2 |= 256;
        }
        if (M0(er6Var, or4Var2) > ud0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!er6Var.f || !z))) {
            if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r10)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        return new ac3(er6Var.a, or4Var, or4Var2, i3 != 0 ? (byte) 0 : b.d, i3);
    }

    @Override // hr6
    public final dr6 N(IllegalStateException illegalStateException, er6 er6Var) {
        Surface surface = this.v1;
        or6 or6Var = new or6(illegalStateException, er6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return or6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface N0(er6 er6Var) {
        boolean z;
        wl8 wl8Var;
        eoc eocVar = this.r1;
        if (eocVar != null) {
            return eocVar.b();
        }
        Surface surface = this.v1;
        if (surface != null) {
            return surface;
        }
        xl8 xl8Var = null;
        if (V0(er6Var)) {
            return null;
        }
        u4f.p(W0(er6Var));
        xl8 xl8Var2 = this.w1;
        if (xl8Var2 != null && xl8Var2.a != er6Var.f) {
            if (xl8Var2 != null) {
                xl8Var2.release();
                this.w1 = null;
            } else {
                xl8Var = xl8Var2;
            }
            xl8Var2 = xl8Var;
        }
        if (xl8Var2 != null) {
            return xl8Var2;
        }
        Context context = this.a1;
        boolean z2 = er6Var.f;
        boolean z3 = false;
        if (!z2) {
            int i = xl8.d;
        } else if (!xl8.b(context)) {
            z = false;
            u4f.p(z);
            wl8Var = new wl8("ExoPlayer:PlaceholderSurface");
            int i2 = !z2 ? xl8.d : 0;
            wl8Var.start();
            Handler handler = new Handler(wl8Var.getLooper(), wl8Var);
            wl8Var.b = handler;
            wl8Var.a = new hv3(handler);
            synchronized (wl8Var) {
                wl8Var.b.obtainMessage(1, i2, 0).sendToTarget();
                while (wl8Var.e == null && wl8Var.d == null && wl8Var.c == null) {
                    try {
                        wl8Var.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = wl8Var.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = wl8Var.c;
            if (error != null) {
                throw error;
            }
            xl8 xl8Var3 = wl8Var.e;
            xl8Var3.getClass();
            this.w1 = xl8Var3;
            return xl8Var3;
        }
        z = true;
        u4f.p(z);
        wl8Var = new wl8("ExoPlayer:PlaceholderSurface");
        if (!z2) {
        }
        wl8Var.start();
        Handler handler2 = new Handler(wl8Var.getLooper(), wl8Var);
        wl8Var.b = handler2;
        wl8Var.a = new hv3(handler2);
        synchronized (wl8Var) {
        }
    }

    public final boolean O0(er6 er6Var) {
        if (this.r1 != null) {
            return true;
        }
        Surface surface = this.v1;
        return (surface != null && surface.isValid()) || V0(er6Var) || W0(er6Var);
    }

    public final boolean P0(wb3 wb3Var) {
        if (m() || wb3Var.isLastSample()) {
            return true;
        }
        long j = this.I;
        return j == -9223372036854775807L || j - (wb3Var.e - this.P0.c) <= 100000;
    }

    public final void Q0() {
        if (this.C1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.B1;
            int i = this.C1;
            bec becVar = this.c1;
            Handler handler = (Handler) becVar.b;
            if (handler != null) {
                handler.post(new rnc(becVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        ar6 ar6Var;
        if (!this.O1 || (ar6Var = this.c0) == null) {
            return;
        }
        this.Q1 = new rr6(this, ar6Var);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            ar6Var.setParameters(bundle);
        }
    }

    public final void S0(ar6 ar6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        ar6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        this.D1 = 0;
        if (this.r1 == null) {
            foc focVar = this.L1;
            boolean equals = focVar.equals(foc.d);
            bec becVar = this.c1;
            if (!equals && !focVar.equals(this.M1)) {
                this.M1 = focVar;
                becVar.v(focVar);
            }
            rmc rmcVar = this.f1;
            boolean z = rmcVar.e != 3;
            rmcVar.e = 3;
            rmcVar.k.getClass();
            rmcVar.g = dkc.T(SystemClock.elapsedRealtime());
            if (!z || (surface = this.v1) == null) {
                return;
            }
            becVar.t(surface);
            this.y1 = true;
        }
    }

    public final void T0(Object obj) {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.v1;
        bec becVar = this.c1;
        if (surface2 == surface) {
            if (surface != null) {
                foc focVar = this.M1;
                if (focVar != null) {
                    becVar.v(focVar);
                }
                Surface surface3 = this.v1;
                if (surface3 == null || !this.y1) {
                    return;
                }
                becVar.t(surface3);
                return;
            }
            return;
        }
        this.v1 = surface;
        eoc eocVar = this.r1;
        rmc rmcVar = this.f1;
        if (eocVar == null) {
            rmcVar.f(surface);
        }
        boolean z = false;
        this.y1 = false;
        byte b = this.n;
        ar6 ar6Var = this.c0;
        if (ar6Var != null) {
            if (this.r1 == null) {
                er6 er6Var = this.j0;
                er6Var.getClass();
                if (!O0(er6Var) || this.n1) {
                    t0();
                    d0();
                } else {
                    Surface N0 = N0(er6Var);
                    if (N0 != null) {
                        try {
                            ar6Var.k(N0);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            throw new nnb(th);
                        }
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            fpb.b();
                            return;
                        }
                        ar6Var.d();
                    }
                }
            }
            z = true;
        }
        if (surface != null) {
            foc focVar2 = this.M1;
            if (focVar2 != null) {
                becVar.v(focVar2);
            }
        } else {
            this.M1 = null;
            eoc eocVar2 = this.r1;
            if (eocVar2 != null) {
                eocVar2.l();
            }
        }
        if (b == 2) {
            eoc eocVar3 = this.r1;
            if (eocVar3 != null) {
                eocVar3.r(z);
            } else {
                rmcVar.c(z);
            }
        }
        R0();
    }

    @Override // hr6
    public final int U(wb3 wb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.F1 != null || this.O1) && wb3Var.e < this.x && !P0(wb3Var)) ? 32 : 0;
        }
        return 0;
    }

    public final boolean U0(long j, long j2, boolean z, boolean z2) {
        int F;
        if (this.r1 != null && this.b1) {
            j2 -= -this.S1;
        }
        if (j >= -500000 || z || (F = F(j2)) == 0) {
            return false;
        }
        this.G1 = j2;
        boolean z3 = this.f1.h != -9223372036854775807L;
        PriorityQueue priorityQueue = this.l1;
        Iterator it = priorityQueue.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() < this.x || z3) {
                i2++;
            } else {
                i++;
            }
        }
        priorityQueue.clear();
        tb3 tb3Var = this.O0;
        if (z2) {
            int i3 = tb3Var.d + F;
            tb3Var.f += this.E1;
            tb3Var.d = i3 + i + i2;
        } else {
            tb3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.o(false);
        }
        return true;
    }

    @Override // hr6
    public final float V(float f, or4 or4Var, or4[] or4VarArr) {
        er6 er6Var;
        float f2 = -1.0f;
        for (or4 or4Var2 : or4VarArr) {
            float f3 = or4Var2.F;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f && this.c0 != null) {
            if (this.h1.a() != -9223372036854775807L) {
                f2 = 1.0E9f / r11.a();
            }
        }
        float f4 = f2 == -1.0f ? -1.0f : f2 * f;
        if (this.F1 == null || (er6Var = this.j0) == null) {
            return f4;
        }
        int i = or4Var.A;
        int i2 = or4Var.B;
        float f5 = -3.4028235E38f;
        if (er6Var.i) {
            float f6 = er6Var.l;
            if (f6 != -3.4028235E38f && er6Var.j == i && er6Var.k == i2) {
                f5 = f6;
            } else {
                f5 = 1024.0f;
                if (!er6Var.g(i, i2, 1024.0d)) {
                    float f7 = 0.0f;
                    while (true) {
                        float f8 = f5 - f7;
                        if (Math.abs(f8) <= 5.0f) {
                            break;
                        }
                        float f9 = (f8 / 2.0f) + f7;
                        if (er6Var.g(i, i2, f9)) {
                            f7 = f9;
                        } else {
                            f5 = f9;
                        }
                    }
                    f5 = f7;
                }
                er6Var.l = f5;
                er6Var.j = i;
                er6Var.k = i2;
            }
        }
        return f4 != -1.0f ? Math.max(f4, f5) : f5;
    }

    public boolean V0(er6 er6Var) {
        return Build.VERSION.SDK_INT >= 35 && er6Var.h;
    }

    @Override // hr6
    public final ArrayList W(or4 or4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, or4Var, z, z2);
        HashMap hashMap = nr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new n01(new ir6(context, or4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(er6 er6Var) {
        if (this.O1 || J0(er6Var.a)) {
            return false;
        }
        return !er6Var.f || xl8.b(this.a1);
    }

    public final void X0(ar6 ar6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        ar6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        tb3 tb3Var = this.O0;
        tb3Var.h += i;
        int i3 = i + i2;
        tb3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        tb3Var.i = Math.max(i4, tb3Var.i);
        byte b = this.d1;
        if (b <= 0 || this.C1 < b) {
            return;
        }
        Q0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0127, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x012a, code lost:
    
        r15 = r9;
     */
    @Override // hr6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wp Z(er6 er6Var, or4 or4Var, MediaCrypto mediaCrypto, float f) {
        wn2 wn2Var;
        int i;
        ud0 ud0Var;
        int i2;
        int i3;
        Point point;
        int i4;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i5;
        boolean z;
        Pair b;
        int K0;
        String str = er6Var.c;
        or4[] or4VarArr = this.s;
        or4VarArr.getClass();
        int i6 = or4Var.A;
        float f2 = or4Var.F;
        wn2 wn2Var2 = or4Var.L;
        int i7 = or4Var.B;
        int M0 = M0(er6Var, or4Var);
        if (or4VarArr.length == 1) {
            if (M0 != -1 && (K0 = K0(er6Var, or4Var)) != -1) {
                M0 = Math.min((int) (M0 * 1.5f), K0);
            }
            ud0Var = new ud0(i6, i7, M0);
            wn2Var = wn2Var2;
            i = i7;
        } else {
            int length = or4VarArr.length;
            int i8 = i6;
            int i9 = i7;
            int i10 = 0;
            boolean z2 = false;
            while (i10 < length) {
                or4 or4Var2 = or4VarArr[i10];
                or4[] or4VarArr2 = or4VarArr;
                if (wn2Var2 != null && or4Var2.L == null) {
                    nr4 a = or4Var2.a();
                    a.K = wn2Var2;
                    or4Var2 = new or4(a);
                }
                ac3 b2 = er6Var.b(or4Var, or4Var2);
                int i11 = length;
                int i12 = or4Var2.B;
                if (b2.d != 0) {
                    int i13 = or4Var2.A;
                    i5 = i10;
                    z2 |= i13 == -1 || i12 == -1;
                    i8 = Math.max(i8, i13);
                    i9 = Math.max(i9, i12);
                    M0 = Math.max(M0, M0(er6Var, or4Var2));
                } else {
                    i5 = i10;
                }
                length = i11;
                i10 = i5 + 1;
                or4VarArr = or4VarArr2;
            }
            if (z2) {
                vnd.f("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i8 + "x" + i9);
                boolean z3 = i7 > i6;
                boolean z4 = z3;
                if (z3) {
                    i3 = i6;
                    i2 = i7;
                } else {
                    i2 = i6;
                    i3 = i7;
                }
                float f3 = i3 / i2;
                int i14 = 0;
                while (true) {
                    wn2Var = wn2Var2;
                    if (i14 >= 9) {
                        break;
                    }
                    int i15 = V1[i14];
                    int i16 = i14;
                    int i17 = (int) (i15 * f3);
                    if (i15 <= i2 || i17 <= i3) {
                        break;
                    }
                    if (!z4) {
                        i15 = i17;
                        i17 = i15;
                    }
                    int i18 = i2;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = er6Var.d;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i4 = i3;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i4 = i3;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(dkc.g(i17, widthAlignment) * widthAlignment, dkc.g(i15, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i = i7;
                        if (er6Var.g(point.x, point.y, f2)) {
                            break;
                        }
                    } else {
                        i = i7;
                    }
                    i14 = i16 + 1;
                    i7 = i;
                    wn2Var2 = wn2Var;
                    i2 = i18;
                    i3 = i4;
                }
                if (point != null) {
                    i8 = Math.max(i8, point.x);
                    i9 = Math.max(i9, point.y);
                    nr4 a2 = or4Var.a();
                    a2.z = i8;
                    a2.A = i9;
                    M0 = Math.max(M0, K0(er6Var, new or4(a2)));
                    vnd.f("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i8 + "x" + i9);
                }
            } else {
                wn2Var = wn2Var2;
                i = i7;
            }
            ud0Var = new ud0(i8, i9, M0);
        }
        this.m1 = ud0Var;
        int i19 = this.O1 ? this.P1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i6);
        mediaFormat.setInteger("height", i);
        z1f.b(mediaFormat, or4Var.w);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        z1f.a(mediaFormat, "rotation-degrees", or4Var.G);
        if (wn2Var != null) {
            wn2 wn2Var3 = wn2Var;
            z1f.a(mediaFormat, "color-transfer", wn2Var3.c);
            z1f.a(mediaFormat, "color-standard", wn2Var3.a);
            z1f.a(mediaFormat, "color-range", wn2Var3.b);
            byte[] bArr = wn2Var3.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(or4Var.t) && (b = mm2.b(or4Var)) != null) {
            z1f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
        }
        mediaFormat.setInteger("max-width", ud0Var.a);
        mediaFormat.setInteger("max-height", ud0Var.b);
        z1f.a(mediaFormat, "max-input-size", ud0Var.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.e1) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i19 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i19);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.N1));
        }
        K(mediaFormat);
        Surface N0 = N0(er6Var);
        if (this.r1 != null && !dkc.O(this.a1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new wp(er6Var, mediaFormat, or4Var, N0, mediaCrypto, null);
    }

    public final void Z0(long j) {
        tb3 tb3Var = this.O0;
        tb3Var.k += j;
        tb3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override // hr6
    public final void a0(wb3 wb3Var) {
        ByteBuffer byteBuffer = wb3Var.f;
        if (byteBuffer == null || byteBuffer.remaining() < 7) {
            return;
        }
        byte b = byteBuffer.get();
        short s = byteBuffer.getShort();
        short s2 = byteBuffer.getShort();
        byte b2 = byteBuffer.get();
        byte b3 = byteBuffer.get();
        byteBuffer.position(0);
        if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
            if (this.p1) {
                byte[] bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
                byteBuffer.position(0);
                ar6 ar6Var = this.c0;
                ar6Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putByteArray("hdr10-plus-info", bArr);
                ar6Var.setParameters(bundle);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 37) {
            byte[] bArr2 = mm2.a;
            int remaining = byteBuffer.remaining();
            byte[] bArr3 = mm2.d;
            if (remaining >= bArr3.length) {
                int position = byteBuffer.position();
                for (int i = 0; i < bArr3.length; i++) {
                    if (byteBuffer.get(position + i) != bArr3[i]) {
                        return;
                    }
                }
                byteBuffer.position(5);
                int remaining2 = byteBuffer.remaining();
                byte[] bArr4 = new byte[remaining2];
                byteBuffer.get(bArr4);
                byteBuffer.position(0);
                boolean z = remaining2 > 0;
                this.q1 = z;
                if (z) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    ar6 ar6Var2 = this.c0;
                    ar6Var2.getClass();
                    ar6Var2.setParameters(bundle2);
                }
            }
        }
    }

    @Override // hr6, yh0, fn8
    public final void d(int i, Object obj) {
        if (i == 1) {
            T0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            pmc pmcVar = (pmc) obj;
            this.R1 = pmcVar;
            eoc eocVar = this.r1;
            if (eocVar != null) {
                eocVar.t(pmcVar);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.P1 != intValue) {
                this.P1 = intValue;
                if (this.O1) {
                    t0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.z1 = intValue2;
            ar6 ar6Var = this.c0;
            if (ar6Var != null) {
                ar6Var.j(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.A1 = intValue3;
            eoc eocVar2 = this.r1;
            if (eocVar2 != null) {
                eocVar2.j(intValue3);
                return;
            }
            wmc wmcVar = this.f1.b;
            if (wmcVar.i != intValue3) {
                wmcVar.i = intValue3;
                wmcVar.c(true);
                return;
            }
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(qmc.a)) {
                eoc eocVar3 = this.r1;
                if (eocVar3 == null || !eocVar3.v()) {
                    return;
                }
                this.r1.u();
                return;
            }
            this.u1 = list;
            eoc eocVar4 = this.r1;
            if (eocVar4 != null) {
                eocVar4.p(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            gua guaVar = (gua) obj;
            if (guaVar.a == 0 || guaVar.b == 0) {
                return;
            }
            this.x1 = guaVar;
            eoc eocVar5 = this.r1;
            if (eocVar5 != null) {
                Surface surface = this.v1;
                surface.getClass();
                eocVar5.c(surface, guaVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.N1 = ((Integer) obj).intValue();
                ar6 ar6Var2 = this.c0;
                if (ar6Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.N1));
                    ar6Var2.setParameters(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.v1;
                T0(null);
                obj.getClass();
                ((sr6) obj).d(1, surface2);
                break;
            case 18:
                boolean z = this.F1 != null;
                h2a h2aVar = (h2a) obj;
                this.F1 = h2aVar;
                if (z != (h2aVar != null)) {
                    G0(this.d0);
                    break;
                }
                break;
            default:
                super.d(i, obj);
                break;
        }
    }

    @Override // yh0
    public final void f() {
        eoc eocVar = this.r1;
        if (eocVar == null) {
            rmc rmcVar = this.f1;
            if (rmcVar.e == 0) {
                rmcVar.e = 1;
                return;
            }
            return;
        }
        int i = this.t1;
        if (i == 0 || i == 1) {
            this.t1 = 0;
        } else {
            eocVar.w();
        }
    }

    @Override // hr6
    public final boolean f0(or4 or4Var) {
        eoc eocVar = this.r1;
        if (eocVar == null || eocVar.v()) {
            return true;
        }
        try {
            return this.r1.n(or4Var);
        } catch (doc e) {
            throw this.e(e, or4Var, false, 7000);
        }
    }

    @Override // hr6
    public final void g0(Exception exc) {
        vnd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new bnc(becVar, exc, (byte) 6));
        }
    }

    @Override // hr6
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new q40((Object) becVar, (Object) str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        er6 er6Var = this.j0;
        er6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(er6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = er6Var.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.p1 = z;
        if (Build.VERSION.SDK_INT < 37) {
            er6 er6Var2 = this.j0;
            er6Var2.getClass();
            if (er6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override // yh0
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override // hr6
    public final void i0(km2 km2Var) {
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new bnc(becVar, km2Var, (byte) 4));
        }
    }

    @Override // hr6
    public final void j0(String str) {
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new bnc(becVar, str, (byte) 7));
        }
    }

    @Override // hr6
    public final ac3 k0(xp4 xp4Var) {
        ac3 k0 = super.k0(xp4Var);
        this.q1 = false;
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new oyb((Object) becVar, (Object) or4Var, (Object) k0, (byte) 17));
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
        return k0;
    }

    @Override // hr6
    public final void l0(or4 or4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        ar6 ar6Var = this.c0;
        if (ar6Var != null) {
            ar6Var.j(this.z1);
        }
        if (this.O1) {
            i = or4Var.A;
            integer = or4Var.B;
        } else {
            mediaFormat.getClass();
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                int integer2 = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
                int integer3 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
                i = integer2;
                integer = integer3;
            } else {
                int integer4 = mediaFormat.getInteger("width");
                integer = mediaFormat.getInteger("height");
                i = integer4;
            }
        }
        float f = or4Var.I;
        int i2 = or4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new foc(f, i, integer);
        eoc eocVar = this.r1;
        if (eocVar == null || !this.T1) {
            float f2 = or4Var.F;
            dn4 dn4Var = this.h1;
            dn4Var.f = f2;
            dn4Var.a.c();
            dn4Var.b.c();
            dn4Var.c = false;
            dn4Var.d = -9223372036854775807L;
            dn4Var.e = 0;
            dn4Var.c();
        } else {
            if (i <= 0 || integer <= 0) {
                return;
            }
            nr4 a = or4Var.a();
            a.z = i;
            a.A = integer;
            a.H = f;
            or4 or4Var2 = new or4(a);
            int i4 = this.t1;
            List list = this.u1;
            if (list == null) {
                ws5 ws5Var = ys5.b;
                list = ig9.e;
            }
            eocVar.g(or4Var2, this.P0.b, i4, list);
            this.t1 = 2;
        }
        this.T1 = false;
    }

    @Override // yh0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        eoc eocVar = this.r1;
        return eocVar == null || eocVar.a();
    }

    @Override // hr6
    public final void n0(long j) {
        super.n0(j);
        if (this.O1) {
            return;
        }
        this.E1--;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() < r6.s0) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // yh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o() {
        boolean z;
        eoc eocVar;
        if (this.U != null) {
            if (!p() && this.u0 < 0) {
                if (this.s0 != -9223372036854775807L) {
                    this.h.getClass();
                }
            }
            z = true;
            eocVar = this.r1;
            if (eocVar == null) {
                return eocVar.s(z);
            }
            if (z && (this.c0 == null || this.O1)) {
                return true;
            }
            return this.f1.b(z);
        }
        z = false;
        eocVar = this.r1;
        if (eocVar == null) {
        }
    }

    @Override // hr6
    public final void o0() {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.i();
            long j = this.S1;
            if (j == -9223372036854775807L) {
                j = this.P0.b;
                this.S1 = j;
            }
            this.r1.h(-j);
        } else {
            this.f1.e(2);
        }
        this.T1 = true;
        R0();
    }

    @Override // hr6
    public final void p0(wb3 wb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        wn2 wn2Var;
        er6 er6Var = this.j0;
        er6Var.getClass();
        String str = er6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = wb3Var.c) != null) {
            or4 or4Var = this.d0;
            boolean z = (or4Var == null || (wn2Var = or4Var.L) == null || wn2Var.e <= 8) ? false : true;
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                tz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                tz0.b(byteBuffer2, true);
            }
            e27 e27Var = this.i1;
            if (e27Var != null && wb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) e27Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = wb3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = wb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = ywe.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = ywe.a(byteBuffer4, i3, limit2);
                        int i4 = 0;
                        while (i3 < i) {
                            int i5 = 0;
                            while (true) {
                                if (i3 >= i) {
                                    break;
                                }
                                int i6 = byteBuffer4.get(i3) & 255;
                                if (i6 != 3 || i4 < 2) {
                                    i4 = i6 == 0 ? i4 + 1 : 0;
                                    int i7 = i3 + 1;
                                    i5 += i6;
                                    if (i6 != 255) {
                                        if (i5 == 4) {
                                            byteBuffer4.put(i3, (byte) -2);
                                        }
                                        i3 = i7;
                                    } else {
                                        i3 = i7;
                                    }
                                } else {
                                    i3++;
                                    i4 = 0;
                                }
                            }
                            if (i3 < i) {
                                int i8 = 0;
                                while (i3 < i) {
                                    int i9 = byteBuffer4.get(i3) & 255;
                                    if (i9 != 3 || i4 < 2) {
                                        i4 = i9 == 0 ? i4 + 1 : 0;
                                        i3++;
                                        i8 += i9;
                                        if (i9 != 255) {
                                            break;
                                        }
                                    } else {
                                        i3++;
                                        i4 = 0;
                                    }
                                }
                                int i10 = 0;
                                while (i10 < i8 && i3 < i) {
                                    int i11 = i3 + 1;
                                    int i12 = byteBuffer4.get(i3) & 255;
                                    if (i12 == 3 && i4 >= 2) {
                                        i10--;
                                    } else if (i12 == 0) {
                                        i4++;
                                        i10++;
                                        i3 = i11;
                                    }
                                    i4 = 0;
                                    i10++;
                                    i3 = i11;
                                }
                            }
                        }
                    }
                    position2 = i;
                }
            }
        }
        this.U1 = 0;
        int U = U(wb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override // hr6, yh0
    public final void q() {
        bec becVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            becVar.l(this.O0);
            becVar.v(foc.d);
        }
    }

    @Override // yh0
    public final void r(boolean z, boolean z2) {
        eoc eocVar;
        this.O0 = new tb3();
        qh9 qh9Var = this.d;
        qh9Var.getClass();
        boolean z3 = qh9Var.b;
        byte b = 0;
        u4f.p((z3 && this.P1 == 0) ? false : true);
        if (this.O1 != z3) {
            this.O1 = z3;
            t0();
        }
        tb3 tb3Var = this.O0;
        bec becVar = this.c1;
        Handler handler = (Handler) becVar.b;
        if (handler != null) {
            handler.post(new snc(becVar, tb3Var, b));
        }
        boolean z4 = this.s1;
        rmc rmcVar = this.f1;
        if (!z4) {
            if (this.u1 != null && this.r1 == null) {
                yo3 yo3Var = new yo3(this.a1, rmcVar);
                yo3Var.a = true;
                long j = this.j1;
                yo3Var.c = j != -9223372036854775807L ? -j : -9223372036854775807L;
                mob mobVar = this.h;
                mobVar.getClass();
                yo3Var.g = mobVar;
                u4f.p(!yo3Var.b);
                if (((pm8) yo3Var.f) == null) {
                    yo3Var.f = new pm8();
                }
                rm8 rm8Var = new rm8(yo3Var);
                yo3Var.b = true;
                if (1 >= rm8Var.p) {
                    rm8Var.p = 1;
                }
                SparseArray sparseArray = rm8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    eocVar = (eoc) sparseArray.get(0);
                } else {
                    nm8 nm8Var = new nm8(rm8Var, rm8Var.a);
                    rm8Var.g.add(nm8Var);
                    sparseArray.put(0, nm8Var);
                    eocVar = nm8Var;
                }
                this.r1 = eocVar;
            }
            this.s1 = true;
        }
        eoc eocVar2 = this.r1;
        if (eocVar2 == null) {
            mob mobVar2 = this.h;
            mobVar2.getClass();
            rmcVar.k = mobVar2;
            rmcVar.e(!z2 ? 1 : 0);
            return;
        }
        eocVar2.k(new ad3((Object) this, (byte) 22));
        pmc pmcVar = this.R1;
        if (pmcVar != null) {
            this.r1.t(pmcVar);
        }
        if (this.v1 != null && !this.x1.equals(gua.c)) {
            this.r1.c(this.v1, this.x1);
        }
        this.r1.j(this.A1);
        this.r1.d(this.a0);
        List list = this.u1;
        if (list != null) {
            this.r1.p(list);
        }
        this.t1 = !z2 ? 1 : 0;
        this.S0 = true;
    }

    @Override // hr6
    public final boolean r0(long j, long j2, ar6 ar6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, or4 or4Var) {
        dn4 dn4Var;
        ar6Var.getClass();
        long j4 = j3 - this.P0.c;
        boolean z3 = this.f1.h != -9223372036854775807L;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.l1;
            Long l = (Long) priorityQueue.peek();
            dn4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            dn4Var.b(1000 * l.longValue());
            if (l.longValue() < this.x || z3) {
                i5++;
            } else {
                i4++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        dn4Var.b(j3 * 1000);
        eoc eocVar = this.r1;
        if (eocVar != null) {
            if (!z || z2) {
                return eocVar.m(j3, new pr6(this, ar6Var, i, j4));
            }
            X0(ar6Var, i);
            return true;
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, dn4Var.a(), dn4Var.h, this.g1);
        vz0 vz0Var = this.g1;
        smc smcVar = this.k1;
        if (smcVar != null && a != 5 && a != 4) {
            smcVar.a(j3, vz0Var.a);
        }
        if (a == 0) {
            this.h.getClass();
            long nanoTime = System.nanoTime();
            pmc pmcVar = this.R1;
            if (pmcVar != null) {
                pmcVar.b(j4, nanoTime, or4Var, this.e0);
            }
            S0(ar6Var, i, nanoTime);
            Z0(vz0Var.a);
            return true;
        }
        if (a == 1) {
            long j5 = vz0Var.b;
            long j6 = vz0Var.a;
            if (j5 == this.K1) {
                X0(ar6Var, i);
            } else {
                pmc pmcVar2 = this.R1;
                if (pmcVar2 != null) {
                    pmcVar2.b(j4, j5, or4Var, this.e0);
                }
                S0(ar6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        if (a == 2) {
            Trace.beginSection("dropVideoBuffer");
            ar6Var.c(i);
            Trace.endSection();
            Y0(0, 1);
            Z0(vz0Var.a);
            return true;
        }
        if (a == 3) {
            X0(ar6Var, i);
            Z0(vz0Var.a);
            return true;
        }
        if (a == 4 || a == 5) {
            return false;
        }
        fpb.c(String.valueOf(a));
        return false;
    }

    @Override // hr6, yh0
    public final void s(long j, boolean z, boolean z2) {
        eoc eocVar = this.r1;
        if (eocVar != null && !z) {
            eocVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        eoc eocVar2 = this.r1;
        rmc rmcVar = this.f1;
        if (eocVar2 == null) {
            rmcVar.b.b();
            rmcVar.f = -9223372036854775807L;
            rmcVar.e = Math.min(rmcVar.e, 1);
            rmcVar.h = -9223372036854775807L;
            rmcVar.m = false;
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
        if (z) {
            eoc eocVar3 = this.r1;
            if (eocVar3 != null) {
                eocVar3.r(false);
            } else {
                rmcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override // yh0
    public final void t() {
        eoc eocVar = this.r1;
        if (eocVar == null || !this.b1) {
            return;
        }
        eocVar.release();
    }

    @Override // hr6
    public final void u0() {
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.i();
        } else {
            long j = this.P0.h;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yh0
    public final void v() {
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                gu2.C(this.X, null);
                this.X = null;
            }
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            xl8 xl8Var = this.w1;
            if (xl8Var != null) {
                xl8Var.release();
                this.w1 = null;
            }
        }
    }

    @Override // yh0
    public final void w() {
        this.C1 = 0;
        this.h.getClass();
        this.B1 = SystemClock.elapsedRealtime();
        this.I1 = 0L;
        this.J1 = 0;
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.f();
        } else {
            this.f1.d();
        }
    }

    @Override // hr6
    public final void w0() {
        super.w0();
        this.l1.clear();
        this.E1 = 0;
        this.U1 = 0;
        this.H1 = false;
        e27 e27Var = this.i1;
        if (e27Var != null) {
            e27Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) e27Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // yh0
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            bec becVar = this.c1;
            Handler handler = (Handler) becVar.b;
            if (handler != null) {
                handler.post(new rnc(becVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        eoc eocVar = this.r1;
        if (eocVar != null) {
            eocVar.e();
        } else {
            rmc rmcVar = this.f1;
            rmcVar.d = false;
            rmcVar.h = -9223372036854775807L;
            wmc wmcVar = rmcVar.b;
            wmcVar.d = false;
            tmc tmcVar = wmcVar.c;
            if (tmcVar != null) {
                tmcVar.b();
            }
            wmcVar.a();
        }
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
    }

    @Override // hr6, yh0
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        super.y(or4VarArr, j, j2, j47Var);
        smc smcVar = this.k1;
        if (smcVar != null) {
            smcVar.b();
        }
    }
}
