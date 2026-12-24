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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class c17 extends r07 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public d6b A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public jda I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public l3d O1;
    public l3d P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public b17 T1;
    public u0d U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final s8b f1;
    public final byte g1;
    public final boolean h1;
    public final f1d i1;
    public final o11 j1;
    public final vs4 k1;
    public final bm2 l1;
    public final long m1;
    public final g1d n1;
    public final PriorityQueue o1;
    public lf0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public k3d u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public cw8 z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c17(a17 a17Var) {
        super(r0.getApplicationContext(), 2, a17Var.c);
        Context context = a17Var.a;
        Context applicationContext = context.getApplicationContext();
        this.d1 = applicationContext;
        this.g1 = a17Var.g;
        this.u1 = null;
        this.f1 = new s8b(a17Var.e, a17Var.f);
        this.e1 = this.u1 == null;
        this.i1 = new f1d(applicationContext, this, a17Var.d);
        this.j1 = new o11();
        this.k1 = new vs4(new xs6(this, (byte) 5));
        HashSet hashSet = t67.a;
        this.h1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.A1 = d6b.c;
        this.C1 = 1;
        this.D1 = 0;
        this.O1 = l3d.d;
        this.S1 = 0;
        this.P1 = null;
        this.Q1 = -1000;
        this.V1 = -9223372036854775807L;
        this.l1 = new bm2((byte) 7);
        this.o1 = new PriorityQueue();
        this.m1 = -15000L;
        this.n1 = new g1d();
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
        synchronized (c17.class) {
            if (!Z1) {
                HashSet hashSet = t67.a;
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
    public static int K0(o07 o07Var, ix4 ix4Var) {
        int i = ix4Var.A;
        int i2 = ix4Var.B;
        if (i != -1 && i2 != -1) {
            String str = ix4Var.t;
            str.getClass();
            char c = 1;
            if ("video/dolby-vision".equals(str)) {
                Pair c2 = ip2.c(ix4Var);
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
                    HashSet hashSet = t67.a;
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !o07Var.f)))) {
                        return (((ayc.g(i2, 16) * ayc.g(i, 16)) << 8) * 3) / 4;
                    }
                    break;
                case 6:
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List L0(Context context, ix4 ix4Var, boolean z, boolean z2) {
        List e;
        String str = ix4Var.t;
        if (str == null) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !f36.b(context)) {
            String c = x07.c(ix4Var);
            if (c == null) {
                bw4 bw4Var2 = b16.b;
                e = zq9.e;
            } else {
                e = x07.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return x07.g(ix4Var, z, z2);
    }

    public static int M0(o07 o07Var, ix4 ix4Var) {
        int i = ix4Var.u;
        List list = ix4Var.w;
        if (i == -1) {
            return K0(o07Var, ix4Var);
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return ix4Var.u + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if ((r7 + 1) >= 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        if (r7 < 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ef, code lost:
    
        r2 = ((d78) r3.get(r7)).b.limit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fc, code lost:
    
        r2 = r5.position();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    @Override // r07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(bf3 bf3Var) {
        boolean z;
        ByteBuffer byteBuffer;
        e78 e78Var;
        x16 x16Var;
        boolean z2 = false;
        if (!P0(bf3Var)) {
            boolean z3 = bf3Var.e < this.x;
            g1d g1dVar = this.n1;
            if (g1dVar != null) {
                long j = g1dVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((r2 - r6) * g1dVar.c) + g1dVar.b);
                if (j != -9223372036854775807L && j < this.m1) {
                    z = true;
                    if ((!z3 || z) && !bf3Var.hasSupplementalData()) {
                        if (bf3Var.notDependedOn()) {
                            bm2 bm2Var = this.l1;
                            if (bm2Var != null) {
                                ByteBuffer byteBuffer2 = (ByteBuffer) bm2Var.b;
                                o07 o07Var = this.m0;
                                o07Var.getClass();
                                if (o07Var.b.equals("video/av01") && (byteBuffer = bf3Var.c) != null) {
                                    boolean z4 = z3 || this.X1 <= 0;
                                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                    asReadOnlyBuffer.flip();
                                    if (byteBuffer2.hasRemaining()) {
                                        bm2Var.g0(ujf.b(byteBuffer2));
                                        byteBuffer2.position(byteBuffer2.limit());
                                    }
                                    ArrayList b = ujf.b(asReadOnlyBuffer);
                                    bm2Var.g0(b);
                                    int size = b.size() - 1;
                                    int i = 0;
                                    while (size >= 0) {
                                        d78 d78Var = (d78) b.get(size);
                                        byte b2 = d78Var.a;
                                        if (b2 != 2 && b2 != 15) {
                                            if ((b2 == 3 && !z4) || ((b2 != 6 && b2 != 3) || (e78Var = (e78) bm2Var.c) == null)) {
                                                break;
                                            }
                                            try {
                                                x16Var = new x16(e78Var, d78Var);
                                            } catch (c78 unused) {
                                                x16Var = null;
                                            }
                                            if (x16Var != null) {
                                                if (x16Var.b) {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        if (((d78) b.get(size)).a == 6 || ((d78) b.get(size)).a == 3) {
                                            i++;
                                        }
                                        size--;
                                    }
                                    int limit = asReadOnlyBuffer.limit();
                                    if (limit == 0) {
                                        bf3Var.clear();
                                    } else if (limit != asReadOnlyBuffer.limit()) {
                                        lf0 lf0Var = this.p1;
                                        lf0Var.getClass();
                                        if (lf0Var.c + limit < asReadOnlyBuffer.capacity() && !bf3Var.getFlag(TLObject.FLAG_30)) {
                                            ByteBuffer byteBuffer3 = bf3Var.c;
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
                                this.o1.add(Long.valueOf(bf3Var.e));
                            }
                            return z2;
                        }
                        bf3Var.clear();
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
            if (bf3Var.notDependedOn()) {
            }
            z2 = true;
            if (z2) {
            }
            return z2;
        }
        return false;
    }

    @Override // r07, qj0
    public final void B(long j, long j2) {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            try {
                k3dVar.p(j, j2);
            } catch (j3d e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override // r07
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            ix4 ix4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((ix4Var != null && ix4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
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

    @Override // r07
    public final boolean C0(o07 o07Var) {
        return O0(o07Var);
    }

    @Override // r07
    public final boolean D0() {
        o07 o07Var = this.m0;
        if (this.u1 != null && o07Var != null) {
            String str = o07Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override // r07, qj0
    public final void E(float f, float f2) {
        super.E(f, f2);
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.e(f);
        } else {
            this.i1.g(f);
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.c(f);
        }
    }

    @Override // r07
    public final int F0(ix4 ix4Var) {
        boolean z;
        byte b = 0;
        if (!zt7.m(ix4Var.t)) {
            return dg9.b(0, 0, 0, 0);
        }
        boolean z2 = ix4Var.x != null;
        Context context = this.d1;
        List L0 = L0(context, ix4Var, z2, false);
        if (z2 && L0.isEmpty()) {
            L0 = L0(context, ix4Var, false, false);
        }
        if (L0.isEmpty()) {
            return dg9.b(1, 0, 0, 0);
        }
        int i = ix4Var.X;
        if (i != 0 && i != 2) {
            return dg9.b(2, 0, 0, 0);
        }
        o07 o07Var = (o07) L0.get(0);
        boolean e = o07Var.e(context, ix4Var);
        if (!e) {
            for (int i2 = 1; i2 < L0.size(); i2++) {
                o07 o07Var2 = (o07) L0.get(i2);
                if (o07Var2.e(context, ix4Var)) {
                    z = false;
                    e = true;
                    o07Var = o07Var2;
                    break;
                }
            }
        }
        z = true;
        int i3 = e ? 4 : 3;
        int i4 = o07Var.f(ix4Var) ? 16 : 8;
        int i5 = o07Var.g ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(ix4Var.t) && !f36.b(context)) {
            i6 = 256;
        }
        if (e) {
            List L02 = L0(context, ix4Var, z2, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = x07.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new i21(new s07(context, ix4Var, b), (byte) 6));
                o07 o07Var3 = (o07) arrayList.get(0);
                if (o07Var3.e(context, ix4Var) && o07Var3.f(ix4Var)) {
                    b = 32;
                }
            }
        }
        return i3 | i4 | b | i5 | i6;
    }

    @Override // qj0
    public final boolean I(long j) {
        if (this.K0 == -9223372036854775807L || j < this.J1) {
            return false;
        }
        long j2 = this.T0;
        return j2 == -9223372036854775807L || j > j2;
    }

    @Override // r07
    public final ff3 M(o07 o07Var, ix4 ix4Var, ix4 ix4Var2, boolean z) {
        int i;
        ff3 b = o07Var.b(ix4Var, ix4Var2);
        float f = ix4Var.F;
        float f2 = ix4Var2.F;
        int i2 = b.e;
        lf0 lf0Var = this.p1;
        lf0Var.getClass();
        if (ix4Var2.A > lf0Var.a || ix4Var2.B > lf0Var.b) {
            i2 |= 256;
        }
        if (M0(o07Var, ix4Var2) > lf0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!o07Var.f || !z))) {
            if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r10)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        return new ff3(o07Var.a, ix4Var, ix4Var2, i3 != 0 ? (byte) 0 : b.d, i3);
    }

    @Override // r07
    public final n07 N(IllegalStateException illegalStateException, o07 o07Var) {
        Surface surface = this.y1;
        y07 y07Var = new y07(illegalStateException, o07Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return y07Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface N0(o07 o07Var) {
        boolean z;
        bw8 bw8Var;
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            return k3dVar.a();
        }
        Surface surface = this.y1;
        if (surface != null) {
            return surface;
        }
        cw8 cw8Var = null;
        if (V0(o07Var)) {
            return null;
        }
        alf.q(W0(o07Var));
        cw8 cw8Var2 = this.z1;
        if (cw8Var2 != null && cw8Var2.a != o07Var.f) {
            if (cw8Var2 != null) {
                cw8Var2.release();
                this.z1 = null;
            } else {
                cw8Var = cw8Var2;
            }
            cw8Var2 = cw8Var;
        }
        if (cw8Var2 != null) {
            return cw8Var2;
        }
        Context context = this.d1;
        boolean z2 = o07Var.f;
        boolean z3 = false;
        if (!z2) {
            int i = cw8.d;
        } else if (!cw8.b(context)) {
            z = false;
            alf.q(z);
            bw8Var = new bw8("ExoPlayer:PlaceholderSurface");
            int i2 = !z2 ? cw8.d : 0;
            bw8Var.start();
            Handler handler = new Handler(bw8Var.getLooper(), bw8Var);
            bw8Var.b = handler;
            bw8Var.a = new vz3(handler);
            synchronized (bw8Var) {
                bw8Var.b.obtainMessage(1, i2, 0).sendToTarget();
                while (bw8Var.e == null && bw8Var.d == null && bw8Var.c == null) {
                    try {
                        bw8Var.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = bw8Var.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = bw8Var.c;
            if (error != null) {
                throw error;
            }
            cw8 cw8Var3 = bw8Var.e;
            cw8Var3.getClass();
            this.z1 = cw8Var3;
            return cw8Var3;
        }
        z = true;
        alf.q(z);
        bw8Var = new bw8("ExoPlayer:PlaceholderSurface");
        if (!z2) {
        }
        bw8Var.start();
        Handler handler2 = new Handler(bw8Var.getLooper(), bw8Var);
        bw8Var.b = handler2;
        bw8Var.a = new vz3(handler2);
        synchronized (bw8Var) {
        }
    }

    public final boolean O0(o07 o07Var) {
        if (this.u1 != null) {
            return true;
        }
        Surface surface = this.y1;
        return (surface != null && surface.isValid()) || V0(o07Var) || W0(o07Var);
    }

    public final boolean P0(bf3 bf3Var) {
        if (k() || bf3Var.isLastSample()) {
            return true;
        }
        long j = this.L;
        return j == -9223372036854775807L || j - (bf3Var.e - this.S0.c) <= 100000;
    }

    public final void Q0() {
        if (this.F1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E1;
            int i = this.F1;
            s8b s8bVar = this.f1;
            Handler handler = (Handler) s8bVar.b;
            if (handler != null) {
                handler.post(new v2d(s8bVar, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        k07 k07Var;
        if (!this.R1 || (k07Var = this.f0) == null) {
            return;
        }
        this.T1 = new b17(this, k07Var);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            k07Var.setParameters(bundle);
        }
    }

    public final void S0(k07 k07Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        k07Var.i(i, j);
        Trace.endSection();
        this.R0.e++;
        this.G1 = 0;
        if (this.u1 == null) {
            l3d l3dVar = this.O1;
            boolean equals = l3dVar.equals(l3d.d);
            s8b s8bVar = this.f1;
            if (!equals && !l3dVar.equals(this.P1)) {
                this.P1 = l3dVar;
                s8bVar.F(l3dVar);
            }
            f1d f1dVar = this.i1;
            boolean z = f1dVar.e != 3;
            f1dVar.e = 3;
            f1dVar.k.getClass();
            f1dVar.g = ayc.X(SystemClock.elapsedRealtime());
            if (!z || (surface = this.y1) == null) {
                return;
            }
            s8bVar.D(surface);
            this.B1 = true;
        }
    }

    public final void T0(Object obj) {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.y1;
        s8b s8bVar = this.f1;
        if (surface2 == surface) {
            if (surface != null) {
                l3d l3dVar = this.P1;
                if (l3dVar != null) {
                    s8bVar.F(l3dVar);
                }
                Surface surface3 = this.y1;
                if (surface3 == null || !this.B1) {
                    return;
                }
                s8bVar.D(surface3);
                return;
            }
            return;
        }
        this.y1 = surface;
        k3d k3dVar = this.u1;
        f1d f1dVar = this.i1;
        if (k3dVar == null) {
            f1dVar.f(surface);
        }
        boolean z = false;
        this.B1 = false;
        byte b = this.n;
        k07 k07Var = this.f0;
        if (k07Var != null) {
            if (this.u1 == null) {
                o07 o07Var = this.m0;
                o07Var.getClass();
                if (!O0(o07Var) || this.q1) {
                    t0();
                    d0();
                } else {
                    Surface N0 = N0(o07Var);
                    if (N0 != null) {
                        try {
                            k07Var.n(N0);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            throw new g0c(th);
                        }
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            w5c.e();
                            return;
                        }
                        k07Var.g();
                    }
                }
            }
            z = true;
        }
        if (surface != null) {
            l3d l3dVar2 = this.P1;
            if (l3dVar2 != null) {
                s8bVar.F(l3dVar2);
            }
        } else {
            this.P1 = null;
            k3d k3dVar2 = this.u1;
            if (k3dVar2 != null) {
                k3dVar2.l();
            }
        }
        if (b == 2) {
            k3d k3dVar3 = this.u1;
            if (k3dVar3 != null) {
                k3dVar3.q(z);
            } else {
                f1dVar.c(z);
            }
        }
        R0();
    }

    @Override // r07
    public final int U(bf3 bf3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.I1 != null || this.R1) && bf3Var.e < this.x && !P0(bf3Var)) ? 32 : 0;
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
        ye3 ye3Var = this.R0;
        if (z2) {
            int i3 = ye3Var.d + F;
            ye3Var.f += this.H1;
            ye3Var.d = i3 + i + i2;
        } else {
            ye3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.n(false);
        }
        return true;
    }

    @Override // r07
    public final float V(float f, ix4 ix4Var, ix4[] ix4VarArr) {
        o07 o07Var;
        float f2 = -1.0f;
        for (ix4 ix4Var2 : ix4VarArr) {
            float f3 = ix4Var2.F;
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
        if (this.I1 == null || (o07Var = this.m0) == null) {
            return f4;
        }
        int i = ix4Var.A;
        int i2 = ix4Var.B;
        float f5 = -3.4028235E38f;
        if (o07Var.i) {
            float f6 = o07Var.l;
            if (f6 != -3.4028235E38f && o07Var.j == i && o07Var.k == i2) {
                f5 = f6;
            } else {
                f5 = 1024.0f;
                if (!o07Var.g(i, i2, 1024.0d)) {
                    float f7 = 0.0f;
                    while (true) {
                        float f8 = f5 - f7;
                        if (Math.abs(f8) <= 5.0f) {
                            break;
                        }
                        float f9 = (f8 / 2.0f) + f7;
                        if (o07Var.g(i, i2, f9)) {
                            f7 = f9;
                        } else {
                            f5 = f9;
                        }
                    }
                    f5 = f7;
                }
                o07Var.l = f5;
                o07Var.j = i;
                o07Var.k = i2;
            }
        }
        return f4 != -1.0f ? Math.max(f4, f5) : f5;
    }

    public boolean V0(o07 o07Var) {
        return Build.VERSION.SDK_INT >= 35 && o07Var.h;
    }

    @Override // r07
    public final ArrayList W(ix4 ix4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, ix4Var, z, z2);
        HashMap hashMap = x07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i21(new s07(context, ix4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(o07 o07Var) {
        if (this.R1 || J0(o07Var.a)) {
            return false;
        }
        return !o07Var.f || cw8.b(this.d1);
    }

    public final void X0(k07 k07Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        k07Var.f(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        ye3 ye3Var = this.R0;
        ye3Var.h += i;
        int i3 = i + i2;
        ye3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        ye3Var.i = Math.max(i4, ye3Var.i);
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
    @Override // r07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fr Z(o07 o07Var, ix4 ix4Var, MediaCrypto mediaCrypto, float f) {
        tq2 tq2Var;
        int i;
        lf0 lf0Var;
        int i2;
        int i3;
        Point point;
        int i4;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i5;
        boolean z;
        Pair c;
        int K0;
        String str = o07Var.c;
        ix4[] ix4VarArr = this.s;
        ix4VarArr.getClass();
        int i6 = ix4Var.A;
        float f2 = ix4Var.F;
        tq2 tq2Var2 = ix4Var.L;
        int i7 = ix4Var.B;
        int M0 = M0(o07Var, ix4Var);
        if (ix4VarArr.length == 1) {
            if (M0 != -1 && (K0 = K0(o07Var, ix4Var)) != -1) {
                M0 = Math.min((int) (M0 * 1.5f), K0);
            }
            lf0Var = new lf0(i6, i7, M0);
            tq2Var = tq2Var2;
            i = i7;
        } else {
            int length = ix4VarArr.length;
            int i8 = i6;
            int i9 = i7;
            int i10 = 0;
            boolean z2 = false;
            while (i10 < length) {
                ix4 ix4Var2 = ix4VarArr[i10];
                ix4[] ix4VarArr2 = ix4VarArr;
                if (tq2Var2 != null && ix4Var2.L == null) {
                    hx4 a = ix4Var2.a();
                    a.K = tq2Var2;
                    ix4Var2 = new ix4(a);
                }
                ff3 b = o07Var.b(ix4Var, ix4Var2);
                int i11 = length;
                int i12 = ix4Var2.B;
                if (b.d != 0) {
                    int i13 = ix4Var2.A;
                    i5 = i10;
                    z2 |= i13 == -1 || i12 == -1;
                    i8 = Math.max(i8, i13);
                    i9 = Math.max(i9, i12);
                    M0 = Math.max(M0, M0(o07Var, ix4Var2));
                } else {
                    i5 = i10;
                }
                length = i11;
                i10 = i5 + 1;
                ix4VarArr = ix4VarArr2;
            }
            if (z2) {
                j3e.g("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i8 + "x" + i9);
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
                    tq2Var = tq2Var2;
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
                    MediaCodecInfo.CodecCapabilities codecCapabilities = o07Var.d;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i4 = i3;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i4 = i3;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(ayc.g(i17, widthAlignment) * widthAlignment, ayc.g(i15, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i = i7;
                        if (o07Var.g(point.x, point.y, f2)) {
                            break;
                        }
                    } else {
                        i = i7;
                    }
                    i14 = i16 + 1;
                    i7 = i;
                    tq2Var2 = tq2Var;
                    i2 = i18;
                    i3 = i4;
                }
                if (point != null) {
                    i8 = Math.max(i8, point.x);
                    i9 = Math.max(i9, point.y);
                    hx4 a3 = ix4Var.a();
                    a3.z = i8;
                    a3.A = i9;
                    M0 = Math.max(M0, K0(o07Var, new ix4(a3)));
                    j3e.g("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i8 + "x" + i9);
                }
            } else {
                tq2Var = tq2Var2;
                i = i7;
            }
            lf0Var = new lf0(i8, i9, M0);
        }
        this.p1 = lf0Var;
        int i19 = this.R1 ? this.S1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i6);
        mediaFormat.setInteger("height", i);
        ue.B(mediaFormat, ix4Var.w);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        ue.s(mediaFormat, "rotation-degrees", ix4Var.G);
        ue.r(mediaFormat, tq2Var);
        if ("video/dolby-vision".equals(ix4Var.t) && (c = ip2.c(ix4Var)) != null) {
            ue.s(mediaFormat, "profile", ((Integer) c.first).intValue());
        }
        mediaFormat.setInteger("max-width", lf0Var.a);
        mediaFormat.setInteger("max-height", lf0Var.b);
        ue.s(mediaFormat, "max-input-size", lf0Var.c);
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
        Surface N0 = N0(o07Var);
        if (this.u1 != null && !ayc.Q(this.d1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new fr(o07Var, mediaFormat, ix4Var, N0, mediaCrypto, null);
    }

    public final void Z0(long j) {
        ye3 ye3Var = this.R0;
        ye3Var.k += j;
        ye3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override // r07
    public final void a0(bf3 bf3Var) {
        ByteBuffer byteBuffer = bf3Var.f;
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
                k07 k07Var = this.f0;
                k07Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putByteArray("hdr10-plus-info", bArr);
                k07Var.setParameters(bundle);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 37) {
            byte[] bArr2 = ip2.a;
            int remaining = byteBuffer.remaining();
            byte[] bArr3 = ip2.d;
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
                    k07 k07Var2 = this.f0;
                    k07Var2.getClass();
                    k07Var2.setParameters(bundle2);
                }
            }
        }
    }

    @Override // r07, qj0, mx8
    public final void d(int i, Object obj) {
        if (i == 1) {
            T0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            u0d u0dVar = (u0d) obj;
            this.U1 = u0dVar;
            k3d k3dVar = this.u1;
            if (k3dVar != null) {
                k3dVar.s(u0dVar);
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
            k07 k07Var = this.f0;
            if (k07Var != null) {
                k07Var.m(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.D1 = intValue3;
            k3d k3dVar2 = this.u1;
            if (k3dVar2 != null) {
                k3dVar2.k(intValue3);
                return;
            }
            k1d k1dVar = this.i1.b;
            if (k1dVar.i != intValue3) {
                k1dVar.i = intValue3;
                k1dVar.c(true);
                return;
            }
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(e1d.a)) {
                k3d k3dVar3 = this.u1;
                if (k3dVar3 == null || !k3dVar3.u()) {
                    return;
                }
                this.u1.d();
                return;
            }
            this.x1 = list;
            k3d k3dVar4 = this.u1;
            if (k3dVar4 != null) {
                k3dVar4.o(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            d6b d6bVar = (d6b) obj;
            if (d6bVar.a == 0 || d6bVar.b == 0) {
                return;
            }
            this.A1 = d6bVar;
            k3d k3dVar5 = this.u1;
            if (k3dVar5 != null) {
                Surface surface = this.y1;
                surface.getClass();
                k3dVar5.f(surface, d6bVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.Q1 = ((Integer) obj).intValue();
                k07 k07Var2 = this.f0;
                if (k07Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.Q1));
                    k07Var2.setParameters(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.y1;
                T0(null);
                obj.getClass();
                ((c17) obj).d(1, surface2);
                break;
            case 18:
                boolean z = this.I1 != null;
                jda jdaVar = (jda) obj;
                this.I1 = jdaVar;
                if (z != (jdaVar != null)) {
                    G0(this.g0);
                    break;
                }
                break;
            default:
                super.d(i, obj);
                break;
        }
    }

    @Override // qj0
    public final void f() {
        k3d k3dVar = this.u1;
        if (k3dVar == null) {
            f1d f1dVar = this.i1;
            if (f1dVar.e == 0) {
                f1dVar.e = 1;
                return;
            }
            return;
        }
        int i = this.w1;
        if (i == 0 || i == 1) {
            this.w1 = 0;
        } else {
            k3dVar.w();
        }
    }

    @Override // r07
    public final boolean f0(ix4 ix4Var) {
        k3d k3dVar = this.u1;
        if (k3dVar == null || k3dVar.u()) {
            return true;
        }
        try {
            return this.u1.m(ix4Var);
        } catch (j3d e) {
            throw this.e(e, ix4Var, false, 7000);
        }
    }

    @Override // r07
    public final void g0(Exception exc) {
        j3e.e("MediaCodecVideoRenderer", "Video codec error", exc);
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new fxc(s8bVar, exc, (byte) 19));
        }
    }

    @Override // r07
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new g60((Object) s8bVar, (Object) str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        o07 o07Var = this.m0;
        o07Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(o07Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = o07Var.d;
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
            o07 o07Var2 = this.m0;
            o07Var2.getClass();
            if (o07Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.r1 = z2;
        R0();
    }

    @Override // qj0
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override // r07
    public final void i0(gp2 gp2Var) {
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new fxc(s8bVar, gp2Var, (byte) 17));
        }
    }

    @Override // r07
    public final void j0(String str) {
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new fxc(s8bVar, str, (byte) 20));
        }
    }

    @Override // r07
    public final ff3 k0(aj4 aj4Var) {
        ff3 k0 = super.k0(aj4Var);
        this.t1 = false;
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new d0d(s8bVar, ix4Var, k0, (byte) 3));
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
        return k0;
    }

    @Override // qj0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        k3d k3dVar = this.u1;
        return k3dVar == null || k3dVar.c();
    }

    @Override // r07
    public final void l0(ix4 ix4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        k07 k07Var = this.f0;
        if (k07Var != null) {
            k07Var.m(this.C1);
        }
        if (this.R1) {
            i = ix4Var.A;
            integer = ix4Var.B;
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
        float f = ix4Var.I;
        int i2 = ix4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new l3d(f, i, integer);
        k3d k3dVar = this.u1;
        if (k3dVar == null || !this.W1) {
            float f2 = ix4Var.F;
            vs4 vs4Var = this.k1;
            vs4Var.f = f2;
            vs4Var.a.c();
            vs4Var.b.c();
            vs4Var.c = false;
            vs4Var.d = -9223372036854775807L;
            vs4Var.e = 0;
            vs4Var.c();
        } else {
            if (i <= 0 || integer <= 0) {
                return;
            }
            hx4 a = ix4Var.a();
            a.z = i;
            a.A = integer;
            a.H = f;
            ix4 ix4Var2 = new ix4(a);
            int i4 = this.w1;
            List list = this.x1;
            if (list == null) {
                bw4 bw4Var = b16.b;
                list = zq9.e;
            }
            k3dVar.v(i4, this.S0.b, ix4Var2, list);
            this.w1 = 2;
        }
        this.W1 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() < r6.v0) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m() {
        boolean z;
        k3d k3dVar;
        if (this.X != null) {
            if (!n() && this.x0 < 0) {
                if (this.v0 != -9223372036854775807L) {
                    this.h.getClass();
                }
            }
            z = true;
            k3dVar = this.u1;
            if (k3dVar == null) {
                return k3dVar.r(z);
            }
            if (z && (this.f0 == null || this.R1)) {
                return true;
            }
            return this.i1.b(z);
        }
        z = false;
        k3dVar = this.u1;
        if (k3dVar == null) {
        }
    }

    @Override // r07
    public final void n0(long j) {
        super.n0(j);
        if (this.R1) {
            return;
        }
        this.H1--;
    }

    @Override // r07, qj0
    public final void o() {
        s8b s8bVar = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.o();
        } finally {
            s8bVar.u(this.R0);
            s8bVar.F(l3d.d);
        }
    }

    @Override // r07
    public final void o0() {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.b();
            long j = this.V1;
            if (j == -9223372036854775807L) {
                j = this.S0.b;
                this.V1 = j;
            }
            this.u1.j(-j);
        } else {
            this.i1.e(2);
        }
        this.W1 = true;
        R0();
    }

    @Override // r07
    public final void p0(bf3 bf3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        tq2 tq2Var;
        o07 o07Var = this.m0;
        o07Var.getClass();
        String str = o07Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = bf3Var.c) != null) {
            ix4 ix4Var = this.g0;
            boolean z = (ix4Var == null || (tq2Var = ix4Var.L) == null || tq2Var.e <= 8) ? false : true;
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                m11.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                m11.b(byteBuffer2, true);
            }
            bm2 bm2Var = this.l1;
            if (bm2Var != null && bf3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) bm2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = bf3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = bf3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = bdf.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = bdf.a(byteBuffer4, i3, limit2);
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
        int U = U(bf3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        k3d k3dVar;
        this.R0 = new ye3();
        gs9 gs9Var = this.d;
        gs9Var.getClass();
        boolean z3 = gs9Var.b;
        byte b = 0;
        alf.q((z3 && this.S1 == 0) ? false : true);
        if (this.R1 != z3) {
            this.R1 = z3;
            t0();
        }
        ye3 ye3Var = this.R0;
        s8b s8bVar = this.f1;
        Handler handler = (Handler) s8bVar.b;
        if (handler != null) {
            handler.post(new w2d(s8bVar, ye3Var, b));
        }
        boolean z4 = this.v1;
        f1d f1dVar = this.i1;
        if (!z4) {
            if (this.x1 != null && this.u1 == null) {
                kt3 kt3Var = new kt3(this.d1, f1dVar);
                kt3Var.a = true;
                long j = this.m1;
                kt3Var.c = j != -9223372036854775807L ? -j : -9223372036854775807L;
                f1c f1cVar = this.h;
                f1cVar.getClass();
                kt3Var.g = f1cVar;
                alf.q(!kt3Var.b);
                if (((ex7) kt3Var.f) == null) {
                    kt3Var.f = new ex7();
                }
                yw8 yw8Var = new yw8(kt3Var);
                kt3Var.b = true;
                if (1 >= yw8Var.z) {
                    yw8Var.z = 1;
                }
                SparseArray sparseArray = yw8Var.c;
                if (ayc.l(sparseArray, 0)) {
                    k3dVar = (k3d) sparseArray.get(0);
                } else {
                    vw8 vw8Var = new vw8(yw8Var, yw8Var.a);
                    yw8Var.h.add(vw8Var);
                    sparseArray.put(0, vw8Var);
                    k3dVar = vw8Var;
                }
                this.u1 = k3dVar;
            }
            this.v1 = true;
        }
        k3d k3dVar2 = this.u1;
        if (k3dVar2 == null) {
            f1c f1cVar2 = this.h;
            f1cVar2.getClass();
            f1dVar.k = f1cVar2;
            f1dVar.e(!z2 ? 1 : 0);
            return;
        }
        k3dVar2.t(new ei3(this));
        u0d u0dVar = this.U1;
        if (u0dVar != null) {
            this.u1.s(u0dVar);
        }
        if (this.y1 != null && !this.A1.equals(d6b.c)) {
            this.u1.f(this.y1, this.A1);
        }
        this.u1.k(this.D1);
        this.u1.e(this.d0);
        List list = this.x1;
        if (list != null) {
            this.u1.o(list);
        }
        this.w1 = !z2 ? 1 : 0;
        this.V0 = true;
    }

    @Override // r07, qj0
    public final void r(long j, boolean z, boolean z2) {
        k3d k3dVar = this.u1;
        if (k3dVar != null && !z) {
            k3dVar.n(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        k3d k3dVar2 = this.u1;
        f1d f1dVar = this.i1;
        if (k3dVar2 == null) {
            f1dVar.b.b();
            f1dVar.f = -9223372036854775807L;
            f1dVar.e = Math.min(f1dVar.e, 1);
            f1dVar.h = -9223372036854775807L;
            f1dVar.m = false;
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
        if (z) {
            k3d k3dVar3 = this.u1;
            if (k3dVar3 != null) {
                k3dVar3.q(false);
            } else {
                f1dVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override // r07
    public final boolean r0(long j, long j2, k07 k07Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ix4 ix4Var) {
        vs4 vs4Var;
        k07Var.getClass();
        long j4 = j3 - this.S0.c;
        boolean z3 = this.i1.h != -9223372036854775807L;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.o1;
            Long l = (Long) priorityQueue.peek();
            vs4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            vs4Var.b(1000 * l.longValue());
            if (l.longValue() < this.x || z3) {
                i5++;
            } else {
                i4++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        vs4Var.b(j3 * 1000);
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            if (!z || z2) {
                return k3dVar.g(j3, new z07(this, k07Var, i, j4));
            }
            X0(k07Var, i);
            return true;
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, vs4Var.a(), vs4Var.h, this.j1);
        o11 o11Var = this.j1;
        g1d g1dVar = this.n1;
        if (g1dVar != null && a != 5 && a != 4) {
            g1dVar.a(j3, o11Var.a);
        }
        if (a == 0) {
            this.h.getClass();
            long nanoTime = System.nanoTime();
            u0d u0dVar = this.U1;
            if (u0dVar != null) {
                u0dVar.a(j4, nanoTime, ix4Var, this.h0);
            }
            S0(k07Var, i, nanoTime);
            Z0(o11Var.a);
            return true;
        }
        if (a == 1) {
            long j5 = o11Var.b;
            long j6 = o11Var.a;
            if (j5 == this.N1) {
                X0(k07Var, i);
            } else {
                u0d u0dVar2 = this.U1;
                if (u0dVar2 != null) {
                    u0dVar2.a(j4, j5, ix4Var, this.h0);
                }
                S0(k07Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        if (a == 2) {
            Trace.beginSection("dropVideoBuffer");
            k07Var.f(i);
            Trace.endSection();
            Y0(0, 1);
            Z0(o11Var.a);
            return true;
        }
        if (a == 3) {
            X0(k07Var, i);
            Z0(o11Var.a);
            return true;
        }
        if (a == 4 || a == 5) {
            return false;
        }
        w5c.h(String.valueOf(a));
        return false;
    }

    @Override // qj0
    public final void t() {
        k3d k3dVar = this.u1;
        if (k3dVar == null || !this.e1) {
            return;
        }
        k3dVar.release();
    }

    @Override // r07
    public final void u0() {
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.b();
        } else {
            long j = this.S0.h;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qj0
    public final void v() {
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                ax2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            cw8 cw8Var = this.z1;
            if (cw8Var != null) {
                cw8Var.release();
                this.z1 = null;
            }
        }
    }

    @Override // qj0
    public final void w() {
        this.F1 = 0;
        this.h.getClass();
        this.E1 = SystemClock.elapsedRealtime();
        this.L1 = 0L;
        this.M1 = 0;
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.i();
        } else {
            this.i1.d();
        }
    }

    @Override // r07
    public final void w0() {
        super.w0();
        this.o1.clear();
        this.H1 = 0;
        this.X1 = 0;
        this.K1 = false;
        bm2 bm2Var = this.l1;
        if (bm2Var != null) {
            bm2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) bm2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // qj0
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            s8b s8bVar = this.f1;
            Handler handler = (Handler) s8bVar.b;
            if (handler != null) {
                handler.post(new v2d(s8bVar, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        k3d k3dVar = this.u1;
        if (k3dVar != null) {
            k3dVar.h();
        } else {
            f1d f1dVar = this.i1;
            f1dVar.d = false;
            f1dVar.h = -9223372036854775807L;
            k1d k1dVar = f1dVar.b;
            k1dVar.d = false;
            h1d h1dVar = k1dVar.c;
            if (h1dVar != null) {
                h1dVar.b();
            }
            k1dVar.a();
        }
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
    }

    @Override // r07, qj0
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        super.y(ix4VarArr, j, j2, fd7Var);
        g1d g1dVar = this.n1;
        if (g1dVar != null) {
            g1dVar.b();
        }
    }
}
