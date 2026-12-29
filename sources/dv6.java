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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class dv6 extends su6 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public pwa A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public e5a I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public ahf O1;
    public ahf P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public cv6 T1;
    public gef U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final uk9 f1;
    public final byte g1;
    public final boolean h1;
    public final ref i1;
    public final h01 j1;
    public final so4 k1;
    public final gj2 l1;
    public final long m1;
    public final sef n1;
    public final PriorityQueue o1;
    public qe0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public zgf u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public gp8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dv6(bv6 bv6Var) {
        super(r0.getApplicationContext(), 2, bv6Var.c);
        Context context = bv6Var.a;
        Context applicationContext = context.getApplicationContext();
        this.d1 = applicationContext;
        this.g1 = bv6Var.g;
        this.u1 = null;
        this.f1 = new uk9(bv6Var.e, bv6Var.f);
        this.e1 = this.u1 == null;
        this.i1 = new ref(applicationContext, this, bv6Var.d);
        this.j1 = new h01();
        this.k1 = new so4(new b96(this, (byte) 8));
        HashSet hashSet = v07.a;
        this.h1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.A1 = pwa.c;
        this.C1 = 1;
        this.D1 = 0;
        this.O1 = ahf.d;
        this.S1 = 0;
        this.P1 = null;
        this.Q1 = -1000;
        this.V1 = -9223372036854775807L;
        this.l1 = new gj2((byte) 8);
        this.o1 = new PriorityQueue();
        this.m1 = -15000L;
        this.n1 = new sef();
        this.I1 = null;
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
        synchronized (dv6.class) {
            if (!Z1) {
                HashSet hashSet = v07.a;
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
                    a2 = z3;
                    Z1 = true;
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
                    a2 = z3;
                    Z1 = true;
                }
                z3 = true;
                a2 = z3;
                Z1 = true;
            }
        }
        return a2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0079, code lost:
    
        if (r3.equals("video/av01") == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int K0(pu6 pu6Var, et4 et4Var) {
        int i = et4Var.A;
        int i2 = et4Var.B;
        if (i != -1 && i2 != -1) {
            String str = et4Var.t;
            str.getClass();
            char c = 1;
            if ("video/dolby-vision".equals(str)) {
                Pair c2 = mm2.c(et4Var);
                if (c2 != null) {
                    int intValue = ((Integer) c2.first).intValue();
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
                    HashSet hashSet = v07.a;
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !pu6Var.f)))) {
                        return (((lbf.g(i2, 16) * lbf.g(i, 16)) << 8) * 3) / 4;
                    }
                    break;
                case 6:
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List L0(Context context, et4 et4Var, boolean z, boolean z2) {
        List e;
        String str = et4Var.t;
        if (str == null) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !ix5.b(context)) {
            String c = yu6.c(et4Var);
            if (c == null) {
                yr4 yr4Var2 = fv5.b;
                e = gj9.e;
            } else {
                e = yu6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return yu6.g(et4Var, z, z2);
    }

    public static int M0(pu6 pu6Var, et4 et4Var) {
        int i = et4Var.u;
        List list = et4Var.w;
        if (i == -1) {
            return K0(pu6Var, et4Var);
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return et4Var.u + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if ((r7 + 1) >= 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        if (r7 < 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ef, code lost:
    
        r2 = ((x08) r3.get(r7)).b.limit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fc, code lost:
    
        r2 = r5.position();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    @Override // su6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(xb3 xb3Var) {
        boolean z;
        ByteBuffer byteBuffer;
        y08 y08Var;
        bw5 bw5Var;
        boolean z2 = false;
        if (!P0(xb3Var)) {
            boolean z3 = xb3Var.e < this.x;
            sef sefVar = this.n1;
            if (sefVar != null) {
                long j = sefVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((r2 - r6) * sefVar.c) + sefVar.b);
                if (j != -9223372036854775807L && j < this.m1) {
                    z = true;
                    if ((!z3 || z) && !xb3Var.hasSupplementalData()) {
                        if (xb3Var.notDependedOn()) {
                            gj2 gj2Var = this.l1;
                            if (gj2Var != null) {
                                ByteBuffer byteBuffer2 = (ByteBuffer) gj2Var.b;
                                pu6 pu6Var = this.m0;
                                pu6Var.getClass();
                                if (pu6Var.b.equals("video/av01") && (byteBuffer = xb3Var.c) != null) {
                                    boolean z4 = z3 || this.X1 <= 0;
                                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                    asReadOnlyBuffer.flip();
                                    if (byteBuffer2.hasRemaining()) {
                                        gj2Var.s0(nxh.b(byteBuffer2));
                                        byteBuffer2.position(byteBuffer2.limit());
                                    }
                                    ArrayList b = nxh.b(asReadOnlyBuffer);
                                    gj2Var.s0(b);
                                    int size = b.size() - 1;
                                    int i = 0;
                                    while (size >= 0) {
                                        x08 x08Var = (x08) b.get(size);
                                        byte b2 = x08Var.a;
                                        if (b2 != 2 && b2 != 15) {
                                            if ((b2 == 3 && !z4) || ((b2 != 6 && b2 != 3) || (y08Var = (y08) gj2Var.c) == null)) {
                                                break;
                                            }
                                            try {
                                                bw5Var = new bw5(y08Var, x08Var);
                                            } catch (w08 unused) {
                                                bw5Var = null;
                                            }
                                            if (bw5Var != null) {
                                                if (bw5Var.b) {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        if (((x08) b.get(size)).a == 6 || ((x08) b.get(size)).a == 3) {
                                            i++;
                                        }
                                        size--;
                                    }
                                    int limit = asReadOnlyBuffer.limit();
                                    if (limit == 0) {
                                        xb3Var.clear();
                                    } else if (limit != asReadOnlyBuffer.limit()) {
                                        qe0 qe0Var = this.p1;
                                        qe0Var.getClass();
                                        if (qe0Var.c + limit < asReadOnlyBuffer.capacity() && !xb3Var.getFlag(TLObject.FLAG_30)) {
                                            ByteBuffer byteBuffer3 = xb3Var.c;
                                            byteBuffer3.getClass();
                                            byteBuffer3.position(limit);
                                        }
                                    }
                                }
                            }
                            if (z2) {
                                if (!z3) {
                                    this.X1++;
                                }
                                this.o1.add(Long.valueOf(xb3Var.e));
                            }
                            return z2;
                        }
                        xb3Var.clear();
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
            if (xb3Var.notDependedOn()) {
            }
            z2 = true;
            if (z2) {
            }
            return z2;
        }
        return false;
    }

    @Override // su6, ui0
    public final void B(long j, long j2) {
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            try {
                zgfVar.q(j, j2);
            } catch (ygf e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override // su6
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            et4 et4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((et4Var != null && et4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.I1 != null) {
            }
            return true;
        }
        return false;
    }

    @Override // su6
    public final boolean C0(pu6 pu6Var) {
        return O0(pu6Var);
    }

    @Override // su6
    public final boolean D0() {
        pu6 pu6Var = this.m0;
        if (this.u1 != null && pu6Var != null) {
            String str = pu6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override // su6, ui0
    public final void E(float f, float f2) {
        super.E(f, f2);
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.e(f);
        } else {
            this.i1.g(f);
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.c(f);
        }
    }

    @Override // su6
    public final int F0(et4 et4Var) {
        boolean z;
        byte b = 0;
        if (!xn7.m(et4Var.t)) {
            return y69.b(0, 0, 0, 0);
        }
        boolean z2 = et4Var.x != null;
        Context context = this.d1;
        List L0 = L0(context, et4Var, z2, false);
        if (z2 && L0.isEmpty()) {
            L0 = L0(context, et4Var, false, false);
        }
        if (L0.isEmpty()) {
            return y69.b(1, 0, 0, 0);
        }
        int i = et4Var.X;
        if (i != 0 && i != 2) {
            return y69.b(2, 0, 0, 0);
        }
        pu6 pu6Var = (pu6) L0.get(0);
        boolean e = pu6Var.e(context, et4Var);
        if (!e) {
            for (int i2 = 1; i2 < L0.size(); i2++) {
                pu6 pu6Var2 = (pu6) L0.get(i2);
                if (pu6Var2.e(context, et4Var)) {
                    z = false;
                    e = true;
                    pu6Var = pu6Var2;
                    break;
                }
            }
        }
        z = true;
        int i3 = e ? 4 : 3;
        int i4 = pu6Var.f(et4Var) ? 16 : 8;
        int i5 = pu6Var.g ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(et4Var.t) && !ix5.b(context)) {
            i6 = 256;
        }
        if (e) {
            List L02 = L0(context, et4Var, z2, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = yu6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new b11(new tu6(context, et4Var, b), (byte) 7));
                pu6 pu6Var3 = (pu6) arrayList.get(0);
                if (pu6Var3.e(context, et4Var) && pu6Var3.f(et4Var)) {
                    b = 32;
                }
            }
        }
        return i3 | i4 | b | i5 | i6;
    }

    @Override // ui0
    public final boolean I(long j) {
        if (this.K0 == -9223372036854775807L || j < this.J1) {
            return false;
        }
        long j2 = this.T0;
        return j2 == -9223372036854775807L || j > j2;
    }

    @Override // su6
    public final bc3 M(pu6 pu6Var, et4 et4Var, et4 et4Var2, boolean z) {
        int i;
        bc3 b = pu6Var.b(et4Var, et4Var2);
        float f = et4Var.F;
        float f2 = et4Var2.F;
        int i2 = b.e;
        qe0 qe0Var = this.p1;
        qe0Var.getClass();
        if (et4Var2.A > qe0Var.a || et4Var2.B > qe0Var.b) {
            i2 |= 256;
        }
        if (M0(pu6Var, et4Var2) > qe0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!pu6Var.f || !z))) {
            if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r10)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        return new bc3(pu6Var.a, et4Var, et4Var2, i3 != 0 ? (byte) 0 : b.d, i3);
    }

    @Override // su6
    public final ou6 N(IllegalStateException illegalStateException, pu6 pu6Var) {
        Surface surface = this.y1;
        zu6 zu6Var = new zu6(illegalStateException, pu6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return zu6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface N0(pu6 pu6Var) {
        boolean z;
        fp8 fp8Var;
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            return zgfVar.a();
        }
        Surface surface = this.y1;
        if (surface != null) {
            return surface;
        }
        gp8 gp8Var = null;
        if (V0(pu6Var)) {
            return null;
        }
        wyh.q(W0(pu6Var));
        gp8 gp8Var2 = this.z1;
        if (gp8Var2 != null && gp8Var2.a != pu6Var.f) {
            if (gp8Var2 != null) {
                gp8Var2.release();
                this.z1 = null;
            } else {
                gp8Var = gp8Var2;
            }
            gp8Var2 = gp8Var;
        }
        if (gp8Var2 != null) {
            return gp8Var2;
        }
        Context context = this.d1;
        boolean z2 = pu6Var.f;
        boolean z3 = false;
        if (!z2) {
            int i = gp8.d;
        } else if (!gp8.b(context)) {
            z = false;
            wyh.q(z);
            fp8Var = new fp8("ExoPlayer:PlaceholderSurface");
            int i2 = !z2 ? gp8.d : 0;
            fp8Var.start();
            Handler handler = new Handler(fp8Var.getLooper(), fp8Var);
            fp8Var.b = handler;
            fp8Var.a = new pw3(handler);
            synchronized (fp8Var) {
                fp8Var.b.obtainMessage(1, i2, 0).sendToTarget();
                while (fp8Var.e == null && fp8Var.d == null && fp8Var.c == null) {
                    try {
                        fp8Var.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = fp8Var.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = fp8Var.c;
            if (error != null) {
                throw error;
            }
            gp8 gp8Var3 = fp8Var.e;
            gp8Var3.getClass();
            this.z1 = gp8Var3;
            return gp8Var3;
        }
        z = true;
        wyh.q(z);
        fp8Var = new fp8("ExoPlayer:PlaceholderSurface");
        if (!z2) {
        }
        fp8Var.start();
        Handler handler2 = new Handler(fp8Var.getLooper(), fp8Var);
        fp8Var.b = handler2;
        fp8Var.a = new pw3(handler2);
        synchronized (fp8Var) {
        }
    }

    public final boolean O0(pu6 pu6Var) {
        if (this.u1 != null) {
            return true;
        }
        Surface surface = this.y1;
        return (surface != null && surface.isValid()) || V0(pu6Var) || W0(pu6Var);
    }

    public final boolean P0(xb3 xb3Var) {
        if (k() || xb3Var.isLastSample()) {
            return true;
        }
        long j = this.L;
        return j == -9223372036854775807L || j - (xb3Var.e - this.S0.c) <= 100000;
    }

    public final void Q0() {
        if (this.F1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E1;
            int i = this.F1;
            uk9 uk9Var = this.f1;
            Handler handler = (Handler) uk9Var.b;
            if (handler != null) {
                handler.post(new jgf(uk9Var, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        lu6 lu6Var;
        if (!this.R1 || (lu6Var = this.f0) == null) {
            return;
        }
        this.T1 = new cv6(this, lu6Var);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            lu6Var.setParameters(bundle);
        }
    }

    public final void S0(lu6 lu6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        lu6Var.i(i, j);
        Trace.endSection();
        this.R0.e++;
        this.G1 = 0;
        if (this.u1 == null) {
            ahf ahfVar = this.O1;
            boolean equals = ahfVar.equals(ahf.d);
            uk9 uk9Var = this.f1;
            if (!equals && !ahfVar.equals(this.P1)) {
                this.P1 = ahfVar;
                uk9Var.N0(ahfVar);
            }
            ref refVar = this.i1;
            boolean z = refVar.e != 3;
            refVar.e = 3;
            refVar.k.getClass();
            refVar.g = lbf.X(SystemClock.elapsedRealtime());
            if (!z || (surface = this.y1) == null) {
                return;
            }
            uk9Var.M0(surface);
            this.B1 = true;
        }
    }

    public final void T0(Object obj) {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.y1;
        uk9 uk9Var = this.f1;
        if (surface2 == surface) {
            if (surface != null) {
                ahf ahfVar = this.P1;
                if (ahfVar != null) {
                    uk9Var.N0(ahfVar);
                }
                Surface surface3 = this.y1;
                if (surface3 == null || !this.B1) {
                    return;
                }
                uk9Var.M0(surface3);
                return;
            }
            return;
        }
        this.y1 = surface;
        zgf zgfVar = this.u1;
        ref refVar = this.i1;
        if (zgfVar == null) {
            refVar.f(surface);
        }
        boolean z = false;
        this.B1 = false;
        byte b = this.n;
        lu6 lu6Var = this.f0;
        if (lu6Var != null) {
            if (this.u1 == null) {
                pu6 pu6Var = this.m0;
                pu6Var.getClass();
                if (!O0(pu6Var) || this.q1) {
                    t0();
                    d0();
                } else {
                    Surface N0 = N0(pu6Var);
                    if (N0 != null) {
                        try {
                            lu6Var.n(N0);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            throw new jqb(th);
                        }
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            rfe.a();
                            return;
                        }
                        lu6Var.g();
                    }
                }
            }
            z = true;
        }
        if (surface != null) {
            ahf ahfVar2 = this.P1;
            if (ahfVar2 != null) {
                uk9Var.N0(ahfVar2);
            }
        } else {
            this.P1 = null;
            zgf zgfVar2 = this.u1;
            if (zgfVar2 != null) {
                zgfVar2.m();
            }
        }
        if (b == 2) {
            zgf zgfVar3 = this.u1;
            if (zgfVar3 != null) {
                zgfVar3.r(z);
            } else {
                refVar.c(z);
            }
        }
        R0();
    }

    @Override // su6
    public final int U(xb3 xb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.I1 != null || this.R1) && xb3Var.e < this.x && !P0(xb3Var)) ? 32 : 0;
        }
        return 0;
    }

    public final boolean U0(long j, long j2, boolean z, boolean z2) {
        int F;
        if (this.u1 != null && this.e1) {
            j2 -= -this.V1;
        }
        if (j >= -500000 || z || (F = F(j2)) == 0) {
            return false;
        }
        this.J1 = j2;
        boolean z3 = this.i1.h != -9223372036854775807L;
        PriorityQueue priorityQueue = this.o1;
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
        ub3 ub3Var = this.R0;
        if (z2) {
            int i3 = ub3Var.d + F;
            ub3Var.f += this.H1;
            ub3Var.d = i3 + i + i2;
        } else {
            ub3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.o(false);
        }
        return true;
    }

    @Override // su6
    public final float V(float f, et4 et4Var, et4[] et4VarArr) {
        pu6 pu6Var;
        float f2 = -1.0f;
        for (et4 et4Var2 : et4VarArr) {
            float f3 = et4Var2.F;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f && this.f0 != null) {
            if (this.k1.a() != -9223372036854775807L) {
                f2 = 1.0E9f / r11.a();
            }
        }
        float f4 = f2 == -1.0f ? -1.0f : f2 * f;
        if (this.I1 == null || (pu6Var = this.m0) == null) {
            return f4;
        }
        int i = et4Var.A;
        int i2 = et4Var.B;
        float f5 = -3.4028235E38f;
        if (pu6Var.i) {
            float f6 = pu6Var.l;
            if (f6 != -3.4028235E38f && pu6Var.j == i && pu6Var.k == i2) {
                f5 = f6;
            } else {
                f5 = 1024.0f;
                if (!pu6Var.g(i, i2, 1024.0d)) {
                    float f7 = 0.0f;
                    while (true) {
                        float f8 = f5 - f7;
                        if (Math.abs(f8) <= 5.0f) {
                            break;
                        }
                        float f9 = (f8 / 2.0f) + f7;
                        if (pu6Var.g(i, i2, f9)) {
                            f7 = f9;
                        } else {
                            f5 = f9;
                        }
                    }
                    f5 = f7;
                }
                pu6Var.l = f5;
                pu6Var.j = i;
                pu6Var.k = i2;
            }
        }
        return f4 != -1.0f ? Math.max(f4, f5) : f5;
    }

    public boolean V0(pu6 pu6Var) {
        return Build.VERSION.SDK_INT >= 35 && pu6Var.h;
    }

    @Override // su6
    public final ArrayList W(et4 et4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, et4Var, z, z2);
        HashMap hashMap = yu6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new b11(new tu6(context, et4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(pu6 pu6Var) {
        if (this.R1 || J0(pu6Var.a)) {
            return false;
        }
        return !pu6Var.f || gp8.b(this.d1);
    }

    public final void X0(lu6 lu6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        lu6Var.f(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        ub3 ub3Var = this.R0;
        ub3Var.h += i;
        int i3 = i + i2;
        ub3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        ub3Var.i = Math.max(i4, ub3Var.i);
        byte b = this.g1;
        if (b <= 0 || this.F1 < b) {
            return;
        }
        Q0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x012a, code lost:
    
        r15 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0127, code lost:
    
        r3 = null;
     */
    @Override // su6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qq Z(pu6 pu6Var, et4 et4Var, MediaCrypto mediaCrypto, float f) {
        xn2 xn2Var;
        int i;
        qe0 qe0Var;
        int i2;
        int i3;
        Point point;
        int i4;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i5;
        boolean z;
        Pair c;
        int K0;
        String str = pu6Var.c;
        et4[] et4VarArr = this.s;
        et4VarArr.getClass();
        int i6 = et4Var.A;
        float f2 = et4Var.F;
        xn2 xn2Var2 = et4Var.L;
        int i7 = et4Var.B;
        int M0 = M0(pu6Var, et4Var);
        if (et4VarArr.length == 1) {
            if (M0 != -1 && (K0 = K0(pu6Var, et4Var)) != -1) {
                M0 = Math.min((int) (M0 * 1.5f), K0);
            }
            qe0Var = new qe0(i6, i7, M0);
            xn2Var = xn2Var2;
            i = i7;
        } else {
            int length = et4VarArr.length;
            int i8 = i6;
            int i9 = i7;
            int i10 = 0;
            boolean z2 = false;
            while (i10 < length) {
                et4 et4Var2 = et4VarArr[i10];
                et4[] et4VarArr2 = et4VarArr;
                if (xn2Var2 != null && et4Var2.L == null) {
                    dt4 a = et4Var2.a();
                    a.K = xn2Var2;
                    et4Var2 = new et4(a);
                }
                bc3 b = pu6Var.b(et4Var, et4Var2);
                int i11 = length;
                int i12 = et4Var2.B;
                if (b.d != 0) {
                    int i13 = et4Var2.A;
                    i5 = i10;
                    z2 |= i13 == -1 || i12 == -1;
                    i8 = Math.max(i8, i13);
                    i9 = Math.max(i9, i12);
                    M0 = Math.max(M0, M0(pu6Var, et4Var2));
                } else {
                    i5 = i10;
                }
                length = i11;
                i10 = i5 + 1;
                et4VarArr = et4VarArr2;
            }
            if (z2) {
                tgg.g("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i8 + "x" + i9);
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
                    xn2Var = xn2Var2;
                    if (i14 >= 9) {
                        break;
                    }
                    int i15 = Y1[i14];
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
                    MediaCodecInfo.CodecCapabilities codecCapabilities = pu6Var.d;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i4 = i3;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i4 = i3;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(lbf.g(i17, widthAlignment) * widthAlignment, lbf.g(i15, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i = i7;
                        if (pu6Var.g(point.x, point.y, f2)) {
                            break;
                        }
                    } else {
                        i = i7;
                    }
                    i14 = i16 + 1;
                    i7 = i;
                    xn2Var2 = xn2Var;
                    i2 = i18;
                    i3 = i4;
                }
                if (point != null) {
                    i8 = Math.max(i8, point.x);
                    i9 = Math.max(i9, point.y);
                    dt4 a3 = et4Var.a();
                    a3.z = i8;
                    a3.A = i9;
                    M0 = Math.max(M0, K0(pu6Var, new et4(a3)));
                    tgg.g("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i8 + "x" + i9);
                }
            } else {
                xn2Var = xn2Var2;
                i = i7;
            }
            qe0Var = new qe0(i8, i9, M0);
        }
        this.p1 = qe0Var;
        int i19 = this.R1 ? this.S1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i6);
        mediaFormat.setInteger("height", i);
        pe.B(mediaFormat, et4Var.w);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        pe.s(mediaFormat, "rotation-degrees", et4Var.G);
        pe.r(mediaFormat, xn2Var);
        if ("video/dolby-vision".equals(et4Var.t) && (c = mm2.c(et4Var)) != null) {
            pe.s(mediaFormat, "profile", ((Integer) c.first).intValue());
        }
        mediaFormat.setInteger("max-width", qe0Var.a);
        mediaFormat.setInteger("max-height", qe0Var.b);
        pe.s(mediaFormat, "max-input-size", qe0Var.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.h1) {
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
            mediaFormat.setInteger("importance", Math.max(0, -this.Q1));
        }
        K(mediaFormat);
        Surface N0 = N0(pu6Var);
        if (this.u1 != null && !lbf.Q(this.d1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new qq(pu6Var, mediaFormat, et4Var, N0, mediaCrypto, null);
    }

    public final void Z0(long j) {
        ub3 ub3Var = this.R0;
        ub3Var.k += j;
        ub3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override // su6
    public final void a0(xb3 xb3Var) {
        ByteBuffer byteBuffer = xb3Var.f;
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
            if (this.s1) {
                byte[] bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
                byteBuffer.position(0);
                lu6 lu6Var = this.f0;
                lu6Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putByteArray("hdr10-plus-info", bArr);
                lu6Var.setParameters(bundle);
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
                this.t1 = z;
                if (z) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    lu6 lu6Var2 = this.f0;
                    lu6Var2.getClass();
                    lu6Var2.setParameters(bundle2);
                }
            }
        }
    }

    @Override // su6, ui0, pq8
    public final void d(int i, Object obj) {
        if (i == 1) {
            T0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            gef gefVar = (gef) obj;
            this.U1 = gefVar;
            zgf zgfVar = this.u1;
            if (zgfVar != null) {
                zgfVar.t(gefVar);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.S1 != intValue) {
                this.S1 = intValue;
                if (this.R1) {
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
            this.C1 = intValue2;
            lu6 lu6Var = this.f0;
            if (lu6Var != null) {
                lu6Var.m(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.D1 = intValue3;
            zgf zgfVar2 = this.u1;
            if (zgfVar2 != null) {
                zgfVar2.l(intValue3);
                return;
            }
            wef wefVar = this.i1.b;
            if (wefVar.i != intValue3) {
                wefVar.i = intValue3;
                wefVar.c(true);
                return;
            }
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(qef.a)) {
                zgf zgfVar3 = this.u1;
                if (zgfVar3 == null || !zgfVar3.u()) {
                    return;
                }
                this.u1.d();
                return;
            }
            this.x1 = list;
            zgf zgfVar4 = this.u1;
            if (zgfVar4 != null) {
                zgfVar4.p(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            pwa pwaVar = (pwa) obj;
            if (pwaVar.a == 0 || pwaVar.b == 0) {
                return;
            }
            this.A1 = pwaVar;
            zgf zgfVar5 = this.u1;
            if (zgfVar5 != null) {
                Surface surface = this.y1;
                surface.getClass();
                zgfVar5.f(surface, pwaVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.Q1 = ((Integer) obj).intValue();
                lu6 lu6Var2 = this.f0;
                if (lu6Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.Q1));
                    lu6Var2.setParameters(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.y1;
                T0(null);
                obj.getClass();
                ((dv6) obj).d(1, surface2);
                break;
            case 18:
                boolean z = this.I1 != null;
                e5a e5aVar = (e5a) obj;
                this.I1 = e5aVar;
                if (z != (e5aVar != null)) {
                    G0(this.g0);
                    break;
                }
                break;
            default:
                super.d(i, obj);
                break;
        }
    }

    @Override // ui0
    public final void f() {
        zgf zgfVar = this.u1;
        if (zgfVar == null) {
            ref refVar = this.i1;
            if (refVar.e == 0) {
                refVar.e = 1;
                return;
            }
            return;
        }
        int i = this.w1;
        if (i == 0 || i == 1) {
            this.w1 = 0;
        } else {
            zgfVar.w();
        }
    }

    @Override // su6
    public final boolean f0(et4 et4Var) {
        zgf zgfVar = this.u1;
        if (zgfVar == null || zgfVar.u()) {
            return true;
        }
        try {
            return this.u1.n(et4Var);
        } catch (ygf e) {
            throw this.e(e, et4Var, false, 7000);
        }
    }

    @Override // su6
    public final void g0(Exception exc) {
        tgg.e("MediaCodecVideoRenderer", "Video codec error", exc);
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jaf(uk9Var, exc, (byte) 22));
        }
    }

    @Override // su6
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            str2 = str;
            handler.post(new p50((Object) uk9Var, (Object) str2, j, j2, (byte) 18));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        pu6 pu6Var = this.m0;
        pu6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(pu6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = pu6Var.d;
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
        this.s1 = z;
        if (Build.VERSION.SDK_INT < 37) {
            pu6 pu6Var2 = this.m0;
            pu6Var2.getClass();
            if (pu6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.r1 = z2;
        R0();
    }

    @Override // ui0
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override // su6
    public final void i0(km2 km2Var) {
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jaf(uk9Var, km2Var, (byte) 20));
        }
    }

    @Override // su6
    public final void j0(String str) {
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new jaf(uk9Var, str, (byte) 23));
        }
    }

    @Override // su6
    public final bc3 k0(ey3 ey3Var) {
        bc3 k0 = super.k0(ey3Var);
        this.t1 = false;
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new def(uk9Var, et4Var, k0, (byte) 2));
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
        return k0;
    }

    @Override // ui0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        zgf zgfVar = this.u1;
        return zgfVar == null || zgfVar.c();
    }

    @Override // su6
    public final void l0(et4 et4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        lu6 lu6Var = this.f0;
        if (lu6Var != null) {
            lu6Var.m(this.C1);
        }
        if (this.R1) {
            i = et4Var.A;
            integer = et4Var.B;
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
        float f = et4Var.I;
        int i2 = et4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new ahf(f, i, integer);
        zgf zgfVar = this.u1;
        if (zgfVar == null || !this.W1) {
            float f2 = et4Var.F;
            so4 so4Var = this.k1;
            so4Var.f = f2;
            so4Var.a.c();
            so4Var.b.c();
            so4Var.c = false;
            so4Var.d = -9223372036854775807L;
            so4Var.e = 0;
            so4Var.c();
        } else {
            if (i <= 0 || integer <= 0) {
                return;
            }
            dt4 a = et4Var.a();
            a.z = i;
            a.A = integer;
            a.H = f;
            et4 et4Var2 = new et4(a);
            int i4 = this.w1;
            List list = this.x1;
            if (list == null) {
                yr4 yr4Var = fv5.b;
                list = gj9.e;
            }
            zgfVar.v(i4, this.S0.b, et4Var2, list);
            this.w1 = 2;
        }
        this.W1 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() < r6.v0) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m() {
        boolean z;
        zgf zgfVar;
        if (this.X != null) {
            if (!n() && this.x0 < 0) {
                if (this.v0 != -9223372036854775807L) {
                    this.h.getClass();
                }
            }
            z = true;
            zgfVar = this.u1;
            if (zgfVar == null) {
                return zgfVar.s(z);
            }
            if (z && (this.f0 == null || this.R1)) {
                return true;
            }
            return this.i1.b(z);
        }
        z = false;
        zgfVar = this.u1;
        if (zgfVar == null) {
        }
    }

    @Override // su6
    public final void n0(long j) {
        super.n0(j);
        if (this.R1) {
            return;
        }
        this.H1--;
    }

    @Override // su6
    public final void o0() {
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.b();
            long j = this.V1;
            if (j == -9223372036854775807L) {
                j = this.S0.b;
                this.V1 = j;
            }
            this.u1.k(-j);
        } else {
            this.i1.e(2);
        }
        this.W1 = true;
        R0();
    }

    @Override // su6, ui0
    public final void p() {
        uk9 uk9Var = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.p();
        } finally {
            uk9Var.o0(this.R0);
            uk9Var.N0(ahf.d);
        }
    }

    @Override // su6
    public final void p0(xb3 xb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        xn2 xn2Var;
        pu6 pu6Var = this.m0;
        pu6Var.getClass();
        String str = pu6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = xb3Var.c) != null) {
            et4 et4Var = this.g0;
            boolean z = (et4Var == null || (xn2Var = et4Var.L) == null || xn2Var.e <= 8) ? false : true;
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                f01.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                f01.b(byteBuffer2, true);
            }
            gj2 gj2Var = this.l1;
            if (gj2Var != null && xb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) gj2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = xb3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = xb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = xqh.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = xqh.a(byteBuffer4, i3, limit2);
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
        this.X1 = 0;
        int U = U(xb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        zgf zgfVar;
        this.R0 = new ub3();
        nk9 nk9Var = this.d;
        nk9Var.getClass();
        boolean z3 = nk9Var.b;
        byte b = 0;
        wyh.q((z3 && this.S1 == 0) ? false : true);
        if (this.R1 != z3) {
            this.R1 = z3;
            t0();
        }
        ub3 ub3Var = this.R0;
        uk9 uk9Var = this.f1;
        Handler handler = (Handler) uk9Var.b;
        if (handler != null) {
            handler.post(new kgf(uk9Var, ub3Var, b));
        }
        boolean z4 = this.v1;
        ref refVar = this.i1;
        if (!z4) {
            if (this.x1 != null && this.u1 == null) {
                dq3 dq3Var = new dq3(this.d1, refVar);
                dq3Var.a = true;
                long j = this.m1;
                dq3Var.c = j != -9223372036854775807L ? -j : -9223372036854775807L;
                irb irbVar = this.h;
                irbVar.getClass();
                dq3Var.g = irbVar;
                wyh.q(!dq3Var.b);
                if (((br7) dq3Var.f) == null) {
                    dq3Var.f = new br7();
                }
                bq8 bq8Var = new bq8(dq3Var);
                dq3Var.b = true;
                if (1 >= bq8Var.z) {
                    bq8Var.z = 1;
                }
                SparseArray sparseArray = bq8Var.c;
                if (lbf.l(sparseArray, 0)) {
                    zgfVar = (zgf) sparseArray.get(0);
                } else {
                    yp8 yp8Var = new yp8(bq8Var, bq8Var.a);
                    bq8Var.h.add(yp8Var);
                    sparseArray.put(0, yp8Var);
                    zgfVar = yp8Var;
                }
                this.u1 = zgfVar;
            }
            this.v1 = true;
        }
        zgf zgfVar2 = this.u1;
        if (zgfVar2 == null) {
            irb irbVar2 = this.h;
            irbVar2.getClass();
            refVar.k = irbVar2;
            refVar.e(!z2 ? 1 : 0);
            return;
        }
        zgfVar2.i(new nk4(this));
        gef gefVar = this.U1;
        if (gefVar != null) {
            this.u1.t(gefVar);
        }
        if (this.y1 != null && !this.A1.equals(pwa.c)) {
            this.u1.f(this.y1, this.A1);
        }
        this.u1.l(this.D1);
        this.u1.e(this.d0);
        List list = this.x1;
        if (list != null) {
            this.u1.p(list);
        }
        this.w1 = !z2 ? 1 : 0;
        this.V0 = true;
    }

    @Override // su6, ui0
    public final void r(long j, boolean z, boolean z2) {
        zgf zgfVar = this.u1;
        if (zgfVar != null && !z) {
            zgfVar.o(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        zgf zgfVar2 = this.u1;
        ref refVar = this.i1;
        if (zgfVar2 == null) {
            refVar.b.b();
            refVar.f = -9223372036854775807L;
            refVar.e = Math.min(refVar.e, 1);
            refVar.h = -9223372036854775807L;
            refVar.m = false;
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
        if (z) {
            zgf zgfVar3 = this.u1;
            if (zgfVar3 != null) {
                zgfVar3.r(false);
            } else {
                refVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override // su6
    public final boolean r0(long j, long j2, lu6 lu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, et4 et4Var) {
        so4 so4Var;
        lu6Var.getClass();
        long j4 = j3 - this.S0.c;
        boolean z3 = this.i1.h != -9223372036854775807L;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.o1;
            Long l = (Long) priorityQueue.peek();
            so4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            so4Var.b(1000 * l.longValue());
            if (l.longValue() < this.x || z3) {
                i5++;
            } else {
                i4++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        so4Var.b(j3 * 1000);
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            if (!z || z2) {
                return zgfVar.g(j3, new av6(this, lu6Var, i, j4));
            }
            X0(lu6Var, i);
            return true;
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, so4Var.a(), so4Var.h, this.j1);
        h01 h01Var = this.j1;
        sef sefVar = this.n1;
        if (sefVar != null && a != 5 && a != 4) {
            sefVar.a(j3, h01Var.a);
        }
        if (a == 0) {
            this.h.getClass();
            long nanoTime = System.nanoTime();
            gef gefVar = this.U1;
            if (gefVar != null) {
                gefVar.a(j4, nanoTime, et4Var, this.h0);
            }
            S0(lu6Var, i, nanoTime);
            Z0(h01Var.a);
            return true;
        }
        if (a == 1) {
            long j5 = h01Var.b;
            long j6 = h01Var.a;
            if (j5 == this.N1) {
                X0(lu6Var, i);
            } else {
                gef gefVar2 = this.U1;
                if (gefVar2 != null) {
                    gefVar2.a(j4, j5, et4Var, this.h0);
                }
                S0(lu6Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        if (a == 2) {
            Trace.beginSection("dropVideoBuffer");
            lu6Var.f(i);
            Trace.endSection();
            Y0(0, 1);
            Z0(h01Var.a);
            return true;
        }
        if (a == 3) {
            X0(lu6Var, i);
            Z0(h01Var.a);
            return true;
        }
        if (a == 4 || a == 5) {
            return false;
        }
        rfe.b(String.valueOf(a));
        return false;
    }

    @Override // ui0
    public final void t() {
        zgf zgfVar = this.u1;
        if (zgfVar == null || !this.e1) {
            return;
        }
        zgfVar.release();
    }

    @Override // su6
    public final void u0() {
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.b();
        } else {
            long j = this.S0.h;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ui0
    public final void v() {
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                eu2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            gp8 gp8Var = this.z1;
            if (gp8Var != null) {
                gp8Var.release();
                this.z1 = null;
            }
        }
    }

    @Override // ui0
    public final void w() {
        this.F1 = 0;
        this.h.getClass();
        this.E1 = SystemClock.elapsedRealtime();
        this.L1 = 0L;
        this.M1 = 0;
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.j();
        } else {
            this.i1.d();
        }
    }

    @Override // su6
    public final void w0() {
        super.w0();
        this.o1.clear();
        this.H1 = 0;
        this.X1 = 0;
        this.K1 = false;
        gj2 gj2Var = this.l1;
        if (gj2Var != null) {
            gj2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) gj2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // ui0
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            uk9 uk9Var = this.f1;
            Handler handler = (Handler) uk9Var.b;
            if (handler != null) {
                handler.post(new jgf(uk9Var, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        zgf zgfVar = this.u1;
        if (zgfVar != null) {
            zgfVar.h();
        } else {
            ref refVar = this.i1;
            refVar.d = false;
            refVar.h = -9223372036854775807L;
            wef wefVar = refVar.b;
            wefVar.d = false;
            tef tefVar = wefVar.c;
            if (tefVar != null) {
                tefVar.b();
            }
            wefVar.a();
        }
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
    }

    @Override // su6, ui0
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        super.y(et4VarArr, j, j2, h77Var);
        sef sefVar = this.n1;
        if (sefVar != null) {
            sefVar.b();
        }
    }
}
