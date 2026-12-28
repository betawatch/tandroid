// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.stream.Collectors;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gj7 extends ph0 implements uv7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile gj7[] C5 = new gj7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final xo6 A0;
    public final xo6 A1;
    public String A2;
    public Set A3;
    public final ye7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final uf6 B4;
    public final LongSparseIntArray C0;
    public final xo6 C1;
    public boolean C2;
    public vic C3;
    public a81 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final xo6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final xo6 F0;
    public final HashMap F1;
    public final yt6 F2;
    public String F3;
    public final sd7 F4;
    public final xo6 G0;
    public final xo6 G1;
    public final sd7 G2;
    public HashMap G3;
    public final sd7 G4;
    public final ArrayList H;
    public int H0;
    public final xo6 H1;
    public long H2;
    public HashMap H3;
    public final xo6 H4;
    public final ArrayList I;
    public long I0;
    public final xo6 I1;
    public int I2;
    public boolean I3;
    public final xo6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final xo6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final xo6 K1;
    public boolean K2;
    public l01 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final xo6 L1;
    public String L2;
    public l01 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final xo6 M1;
    public final xo6 M2;
    public int M3;
    public final byte M4;
    public final ArrayList N;
    public final ArrayList N0;
    public final ArrayList N1;
    public final HashMap N2;
    public int N3;
    public final byte N4;
    public final ArrayList O;
    public final SparseArray O0;
    public final xo6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public vie P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final ni7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public m6f Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final ei7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final xo6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final xo6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public xo6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public xo6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final xo6 V0;
    public yg7 V1;
    public int V2;
    public boolean V3;
    public b0c V4;
    public final xo6 W;
    public final xo6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final xo6 X;
    public final xo6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final xo6 Y;
    public final xo6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public xo6 Y4;
    public final LongSparseIntArray Z;
    public final xo6 Z0;
    public final SparseBooleanArray Z1;
    public int Z2;
    public int[] Z3;
    public boolean Z4;
    public int a;
    public final SparseArray a0;
    public final ArrayList a1;
    public final SparseBooleanArray a2;
    public boolean a3;
    public long[] a4;
    public boolean a5;
    public final ConcurrentHashMap b;
    public final ConcurrentHashMap b0;
    public final ArrayList b1;
    public boolean b2;
    public int b3;
    public int[][] b4;
    public final xo6 b5;
    public final ConcurrentHashMap c;
    public xo6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public xo6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final sd7 d5;
    public final ConcurrentHashMap e;
    public final xo6[] e0;
    public long e1;
    public boolean e2;
    public int e3;
    public final SharedPreferences e4;
    public boolean e5;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap f0;
    public long f1;
    public boolean f2;
    public int f3;
    public volatile boolean f4;
    public cad f5;
    public final LongSparseIntArray g0;
    public final xo6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final gi7 g5;
    public final HashMap h;
    public int h0;
    public final xo6 h1;
    public boolean h2;
    public int h3;
    public ew2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final xo6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public deb j0;
    public final xo6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public s1a k0;
    public VoIPDebugToSend k1;
    public vcd k2;
    public int k3;
    public sd7 k4;
    public f3d k5;
    public w3f l0;
    public final xo6 l1;
    public ebd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final tte m4;
    public final HashSet m5;
    public final ArrayList n;
    public ki1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final p71 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public j2d o2;
    public int o3;
    public final i0f o4;
    public final sd7 o5;
    public final xo6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public rd p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public nc q4;
    public final HashMap q5;
    public final xo6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ss r4;
    public aj7 r5;
    public final ArrayList s;
    public final ArrayList s0;
    public final HashSet s1;
    public boolean s2;
    public boolean s3;
    public boolean s4;
    public boolean s5;
    public final ArrayList t0;
    public final HashSet t1;
    public int t2;
    public volatile boolean t3;
    public final SparseArray t4;
    public ArrayList t5;
    public final ArrayList u0;
    public final LongSparseLongArray u1;
    public int u2;
    public String u3;
    public final HashSet u4;
    public jbd u5;
    public final LongSparseIntArray v0;
    public final xo6 v1;
    public yxb v2;
    public String v3;
    public final HashMap v4;
    public final yg7 v5;
    public final SparseArray w;
    public final xo6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public v4d w5;
    public final xo6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public ni7 x4;
    public final hi7 x5;
    public final ArrayList y;
    public final xo6 y0;
    public final xo6 y1;
    public int y2;
    public String y3;
    public final ye7 y4;
    public final xo6 z0;
    public final xo6 z1;
    public String z2;
    public String z3;
    public final ye7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gj7(int i) {
        super(i);
        SharedPreferences l;
        int[] a;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new xo6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new xo6();
        this.y = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ni7[2];
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new xo6();
        this.X = new xo6();
        this.Y = new xo6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new xo6();
        this.d0 = new xo6();
        this.e0 = new xo6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new xo6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new xo6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new xo6();
        this.z0 = new xo6();
        this.A0 = new xo6();
        Object[] objArr = 0;
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new xo6();
        this.G0 = new xo6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new xo6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new xo6();
        this.W0 = new xo6();
        this.X0 = new xo6();
        this.Y0 = new xo6();
        this.Z0 = new xo6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new xo6();
        this.h1 = new xo6();
        this.i1 = new xo6();
        this.j1 = new xo6();
        this.l1 = new xo6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new xo6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new xo6();
        this.z1 = new xo6();
        this.A1 = new xo6();
        this.B1 = new HashMap();
        this.C1 = new xo6();
        this.D1 = new HashMap();
        this.E1 = new xo6();
        this.F1 = new HashMap();
        this.G1 = new xo6();
        this.H1 = new xo6();
        this.I1 = new xo6();
        this.J1 = new xo6();
        this.K1 = new xo6();
        this.L1 = new xo6();
        this.M1 = new xo6();
        this.N1 = new ArrayList();
        this.O1 = new xo6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        byte b = 1;
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new yt6((byte) 3);
        this.G2 = new sd7(this, (byte) 9);
        this.M2 = new xo6();
        this.N2 = new HashMap();
        this.R2 = new ei7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new ss(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new ye7(this, 0 == true ? 1 : 0);
        this.z4 = new ye7(this, b);
        this.A4 = new ye7(this, (byte) 2);
        byte b2 = 17;
        this.B4 = new uf6(this, b2);
        this.F4 = new sd7(this, (byte) 12);
        this.G4 = new sd7(this, (byte) 16);
        this.H4 = new xo6();
        this.I4 = new xo6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new xo6();
        this.T4 = new HashSet();
        this.b5 = new xo6();
        this.c5 = new HashSet();
        this.d5 = new sd7(this, b2);
        this.g5 = new gi7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        byte b3 = 18;
        this.o5 = new sd7(this, b3);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new yg7(this, (byte) 13);
        this.x5 = new hi7(this);
        xt5.z();
        getMessagesStorage();
        getLocationController();
        nm.h3(new yg7(this, b3));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = mq1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = mq1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = mq1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", yv7.d3);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", yv7.d3);
        this.b3 = l.getInt("maxRecentStickersCount", 30);
        this.c3 = l.getInt("maxFaveStickersCount", 5);
        this.W2 = l.getInt("maxEditTime", 3600);
        this.X2 = l.getInt("ratingDecay", 2419200);
        this.S2 = l.getString("linkPrefix", "t.me");
        hashSet.clear();
        String string = l.getString("unreadOnlyFilters", null);
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException unused) {
                }
            }
        }
        this.e3 = this.d4.getInt("callReceiveTimeout", 20000);
        this.f3 = this.d4.getInt("callRingTimeout", 90000);
        this.g3 = this.d4.getInt("callConnectTimeout", 30000);
        this.h3 = this.d4.getInt("callPacketTimeout", 10000);
        this.m3 = this.d4.getInt("updateCheckDelay", 86400);
        this.i3 = this.d4.getInt("maxFolderPinnedDialogsCountDefault", 100);
        this.j3 = this.d4.getInt("maxFolderPinnedDialogsCountPremium", 100);
        this.o3 = this.d4.getInt("maxMessageLength", TLObject.FLAG_12);
        this.p3 = this.d4.getInt("maxCaptionLength", 1024);
        this.k3 = this.d4.getInt("mapProvider", 0);
        this.l3 = this.d4.getInt("availableMapProviders", 3);
        this.n3 = this.d4.getString("pk", null);
        this.z3 = this.d4.getString("installReferer", null);
        this.Y2 = this.d4.getInt("revokeTimeLimit", ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.Z2 = this.d4.getInt("revokeTimePmLimit", ConnectionsManager.DEFAULT_DATACENTER_ID);
        this.a3 = this.d4.getBoolean("canRevokePmInbox", this.a3);
        this.r3 = this.d4.getBoolean("preloadFeaturedStickers", false);
        this.x2 = this.d4.getLong("proxy_dialog", 0L);
        this.r2 = this.d4.getInt("nextPromoInfoCheckTime", 0);
        this.y2 = this.d4.getInt("promo_dialog_type", 0);
        this.z2 = this.d4.getString("promo_psa_message", null);
        this.A2 = this.d4.getString("promo_psa_type", null);
        this.B2 = this.d4.getString("proxyDialogAddress", null);
        this.u3 = this.d4.getString("gifSearchBot", "gif");
        this.v3 = this.d4.getString("imageSearchBot", "pic");
        this.q3 = this.d4.getBoolean("blockedCountry", false);
        this.y3 = this.d4.getString("suggestedLangCode", "en");
        this.s3 = this.d4.getBoolean("showFiltersTooltip", false);
        this.t3 = this.d4.getBoolean("databaseMigrationEnabled", true);
        this.A3 = this.d4.getStringSet("pendingSuggestions", null);
        this.B3 = this.d4.getStringSet("dismissedSuggestions", null);
        this.g4 = this.d4.getInt("transcribeButtonPressed", 0);
        this.R3 = this.d4.getLong("telegramAntispamUserId", -1L);
        Object[] objArr2 = ConnectionsManager.native_isTestBackend(this.currentAccount) != 0;
        this.Y3 = (HashSet) Collection.-EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new v10((byte) 14)).collect(Collectors.toCollection(new kn1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        byte b4 = 8;
        if (string2 == null || string2.length() == 0) {
            a = rm5.a();
        } else {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new tn(b4)).toArray();
            } catch (Exception e) {
                tg4.g(e, true);
                a = rm5.a();
            }
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = l01.e(0, this.d4.getString("peerColors", ""));
        this.L3 = l01.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z = y21.a;
        int i2 = sharedPreferences.getInt("transcribeAudioTrialWeeklyNumber", 0);
        this.M3 = i2;
        this.O3 = this.d4.getInt("transcribeAudioTrialCurrentNumber", i2);
        this.N3 = this.d4.getInt("transcribeAudioTrialCooldownUntil", 0);
        this.W3 = this.d4.getBoolean("storyQualityFull", true);
        this.V3 = this.d4.getBoolean("savedViewAsChats", false);
        this.s4 = this.d4.getBoolean("folderTags", false);
        this.P3 = this.d4.getStringSet("webAppAllowedProtocols", new HashSet(Arrays.asList("http", "https")));
        this.Q3 = this.d4.getStringSet("ignoreRestrictionReasons", new HashSet(Arrays.asList(new String[0])));
        this.S3 = this.d4.getStringSet("starrefStartParamPrefixes", new HashSet(Arrays.asList("_tgr_")));
        this.T3 = this.d4.getLong("paidReactionsAnonymousTime", 0L);
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new pf(b)).toArray();
        byte b5 = 11;
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new v10(b5)).toArray(new nd7((byte) 0));
        ss ssVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        ssVar.getClass();
        String[] strArr = ss.W3;
        int i3 = 0;
        SharedPreferences.Editor editor = null;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            String str2 = strArr[i3];
            if (sharedPreferences2.contains(str2)) {
                SharedPreferences.Editor edit = editor == null ? sharedPreferences2.edit() : editor;
                edit.remove(str2);
                editor = edit;
            }
            i3++;
        }
        if (editor != null) {
            editor.apply();
        }
        Iterator it = ((HashMap) ssVar.a.b).values().iterator();
        while (it.hasNext()) {
            ((au2) it.next()).d(sharedPreferences2);
        }
        this.r4.R0.a(new sd7(this, objArr == true ? 1 : 0));
        this.r4.J1.a(new sd7(this, b));
        sd7 sd7Var = new sd7(this, (byte) 7);
        this.r4.O3.a(sd7Var);
        this.r4.P3.a(sd7Var);
        this.r4.Q3.a(new yt6((byte) 2));
        this.r4.I0.a(new sd7(this, b5));
        System.currentTimeMillis();
        this.U3 = null;
        if (System.currentTimeMillis() - this.T3 < 7200000) {
            boolean contains = this.d4.contains("paidReactionsDialogId");
            SharedPreferences sharedPreferences3 = this.d4;
            if (contains) {
                this.U3 = Long.valueOf(sharedPreferences3.getLong("paidReactionsDialogId", 0L));
            } else {
                this.U3 = Long.valueOf(sharedPreferences3.getBoolean("paidReactionsAnonymous", false) ? 2666000L : 0L);
            }
        }
        nm.h3(new sd7(this, b4));
        y21.h = this.d4.getString("googleAuthClientId", y21.h);
        if (this.d4.contains("dcDomainName2")) {
            this.w3 = this.d4.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.w3 = objArr2 == true ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.d4.contains("webFileDatacenterId")) {
            this.x3 = this.d4.getInt("webFileDatacenterId", 4);
        } else {
            this.x3 = objArr2 != false ? 2 : 4;
        }
        SparseIntArray sparseIntArray = this.J0;
        String string3 = this.d4.getString("premiumFeaturesTypesToPosition", null);
        sparseIntArray.clear();
        if (string3 != null) {
            String[] split = string3.split("_");
            for (int i5 = 0; i5 < split.length; i5++) {
                sparseIntArray.put(Integer.parseInt(split[i5]), i5);
            }
        }
        SparseIntArray sparseIntArray2 = this.K0;
        String string4 = this.d4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i6 = 0; i6 < split2.length; i6++) {
                sparseIntArray2.put(Integer.parseInt(split2[i6]), i6);
            }
        }
        if (this.A3 != null) {
            this.A3 = new HashSet(this.A3);
        } else {
            this.A3 = new HashSet();
        }
        if (this.B3 != null) {
            this.B3 = new HashSet(this.B3);
        } else {
            this.B3 = new HashSet();
        }
        this.F3 = this.d4.getString("autologinToken", null);
        Set<String> stringSet = this.d4.getStringSet("diceEmojies", null);
        if (stringSet == null) {
            HashSet hashSet2 = new HashSet();
            this.E3 = hashSet2;
            hashSet2.add("🎲");
            this.E3.add("🎯");
        } else {
            this.E3 = new HashSet(stringSet);
        }
        String string5 = this.d4.getString("diceSuccess", null);
        if (string5 == null) {
            this.G3.put("🎯", new ri7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.G3.put(serializedData.readString(true), new ri7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
        String string6 = this.d4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i8 = 0; i8 < readInt322; i8++) {
                        HashMap hashMap = this.H3;
                        String readString = serializedData2.readString(true);
                        long readInt64 = serializedData2.readInt64(true);
                        long readInt642 = serializedData2.readInt64(true);
                        byte[] readByteArray = serializedData2.readByteArray(true);
                        si7 si7Var = new si7();
                        si7Var.a = readInt64;
                        si7Var.b = readInt642;
                        si7Var.c = readByteArray;
                        hashMap.put(readString, si7Var);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
            }
        }
        String string7 = this.d4.getString("gifSearchEmojies", null);
        if (string7 == null) {
            this.D3.add("👍");
            this.D3.add("👎");
            this.D3.add("😍");
            this.D3.add("😂");
            this.D3.add("😮");
            this.D3.add("🙄");
            this.D3.add("😥");
            this.D3.add("😡");
            this.D3.add("🥳");
            this.D3.add("😎");
        } else {
            try {
                byte[] decode3 = Base64.decode(string7, 0);
                if (decode3 != null) {
                    SerializedData serializedData3 = new SerializedData(decode3);
                    int readInt323 = serializedData3.readInt32(true);
                    for (int i9 = 0; i9 < readInt323; i9++) {
                        this.D3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                tg4.g(e4, true);
            }
        }
        nm.i3(new sd7(this, (byte) 12), 2000L);
        byte b6 = 13;
        nm.i3(new yg7(this, b6), 2000L);
        nm.i3(new sd7(this, b6), 400L);
        tte tteVar = new tte(i);
        tteVar.a = new xo6();
        tteVar.b = new xo6();
        tteVar.c = new LongSparseIntArray();
        tteVar.d = new LongSparseIntArray();
        tteVar.e = new xo6();
        tteVar.f = new xo6();
        tteVar.h = new LongSparseLongArray();
        tteVar.n = new LongSparseIntArray();
        new LongSparseIntArray();
        tteVar.r = new LongSparseIntArray();
        tteVar.s = new xo6();
        this.m4 = tteVar;
        this.n4 = new p71(i);
        this.o4 = new i0f(this);
        Utilities.e.b(new sd7(this, (byte) 14));
    }

    public static ArrayList A0(ezc ezcVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (ezcVar != null) {
            if (cls.isInstance(ezcVar.update)) {
                zsc zscVar = ezcVar.update;
                ezcVar.update = null;
                arrayList.add((zsc) cls.cast(zscVar));
            }
            if (ezcVar.updates != null) {
                int i = 0;
                while (i < ezcVar.updates.size()) {
                    if (cls.isInstance(ezcVar.updates.get(i))) {
                        arrayList.add((zsc) cls.cast(ezcVar.updates.remove(i)));
                        i--;
                    }
                    i++;
                }
            }
        }
        return arrayList;
    }

    public static SharedPreferences A1(int i) {
        return w1(i).c4;
    }

    public static boolean J2(qzc qzcVar) {
        return (qzcVar == null || !qzcVar.premium || O2(qzcVar)) ? false : true;
    }

    public static int J3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            xa7 xa7Var = (xa7) arrayList.get(i3);
            if (xa7Var != null && (message = xa7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean O2(qzc qzcVar) {
        if (qzcVar == null) {
            return false;
        }
        if (qzcVar.support) {
            return true;
        }
        long j = qzcVar.id;
        return j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000;
    }

    public static long T1(TLRPC.Reaction reaction) {
        if (reaction == null) {
            return 0L;
        }
        long j = reaction.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (!(reaction instanceof TLRPC.TL_reactionEmoji)) {
            if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                return 0L;
            }
            long j2 = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            reaction.tag_long_id = j2;
            return j2;
        }
        int i = 0;
        String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(0, 16);
        int length = substring.length();
        if (length == 0) {
            throw new NumberFormatException("empty string");
        }
        if (substring.charAt(0) == '+' && length > 1) {
            i = 1;
        }
        long j3 = 0;
        while (i < length) {
            int digit = Character.digit(substring.charAt(i), 16);
            if (digit == -1) {
                throw new NumberFormatException(substring.toString());
            }
            if (j3 < 0 || j3 > 1152921504606846975L || (j3 == 1152921504606846975L && digit > 15)) {
                throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
            }
            j3 = (j3 << 4) + digit;
            i++;
        }
        reaction.tag_long_id = j3;
        return j3;
    }

    public static boolean U2(rzc rzcVar) {
        if (rzcVar != null) {
            return rzcVar.noforwards_peer_enabled || rzcVar.noforwards_my_enabled;
        }
        return false;
    }

    public static long W1(zsc zscVar) {
        if (zscVar instanceof dwc) {
            return ((dwc) zscVar).message.peer_id.channel_id;
        }
        if (zscVar instanceof uuc) {
            return ((uuc) zscVar).message.peer_id.channel_id;
        }
        if (zscVar instanceof hxc) {
            return ((hxc) zscVar).channel_id;
        }
        if (zscVar instanceof otc) {
            return ((otc) zscVar).channel_id;
        }
        if (zscVar instanceof ntc) {
            return ((ntc) zscVar).channel_id;
        }
        if (zscVar instanceof rtc) {
            return ((rtc) zscVar).channel_id;
        }
        if (zscVar instanceof qtc) {
            return ((qtc) zscVar).channel_id;
        }
        if (zscVar instanceof mtc) {
            return ((mtc) zscVar).channel_id;
        }
        if (zscVar instanceof ltc) {
            return ((ltc) zscVar).channel_id;
        }
        if (zscVar instanceof utc) {
            return ((utc) zscVar).channel_id;
        }
        if (zscVar instanceof guc) {
            return ((guc) zscVar).channel_id;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).peer.channel_id;
        }
        if (zscVar instanceof gxc) {
            return ((gxc) zscVar).channel_id;
        }
        if (zscVar instanceof xwc) {
            return ((xwc) zscVar).peer.channel_id;
        }
        if (zscVar instanceof ywc) {
            return ((ywc) zscVar).peer.channel_id;
        }
        if (zscVar instanceof exc) {
            return ((exc) zscVar).channel_id;
        }
        if (zscVar instanceof fxc) {
            return ((fxc) zscVar).channel_id;
        }
        if (zscVar instanceof stc) {
            return ((stc) zscVar).channel_id;
        }
        if (zscVar instanceof vwc) {
            return ((vwc) zscVar).channel_id;
        }
        if (zscVar instanceof ttc) {
            return ((ttc) zscVar).channel_id;
        }
        if (!y21.a) {
            return 0L;
        }
        tg4.d("trying to get unknown update channel_id for " + zscVar);
        return 0L;
    }

    public static int X1(zsc zscVar) {
        if (zscVar instanceof juc) {
            return ((juc) zscVar).pts;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).pts;
        }
        if (zscVar instanceof dwc) {
            return ((dwc) zscVar).pts;
        }
        if (zscVar instanceof mxc) {
            return ((mxc) zscVar).pts;
        }
        if (zscVar instanceof gwc) {
            return ((gwc) zscVar).pts;
        }
        if (zscVar instanceof xuc) {
            return ((xuc) zscVar).pts;
        }
        if (zscVar instanceof czc) {
            return ((czc) zscVar).pts;
        }
        if (zscVar instanceof lxc) {
            return ((lxc) zscVar).pts;
        }
        if (zscVar instanceof utc) {
            return ((utc) zscVar).pts;
        }
        if (zscVar instanceof guc) {
            return ((guc) zscVar).pts;
        }
        if (zscVar instanceof uuc) {
            return ((uuc) zscVar).pts;
        }
        if (zscVar instanceof nxc) {
            return ((nxc) zscVar).pts;
        }
        if (zscVar instanceof rtc) {
            return ((rtc) zscVar).pts;
        }
        if (zscVar instanceof evc) {
            return ((evc) zscVar).pts;
        }
        if (zscVar instanceof vwc) {
            return ((vwc) zscVar).pts;
        }
        if (zscVar instanceof zwc) {
            return ((zwc) zscVar).pts;
        }
        if (zscVar instanceof yvc) {
            return ((yvc) zscVar).pts;
        }
        return 0;
    }

    public static int Y1(zsc zscVar) {
        if (zscVar instanceof juc) {
            return ((juc) zscVar).pts_count;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).pts_count;
        }
        if (zscVar instanceof dwc) {
            return ((dwc) zscVar).pts_count;
        }
        if (zscVar instanceof mxc) {
            return ((mxc) zscVar).pts_count;
        }
        if (zscVar instanceof gwc) {
            return ((gwc) zscVar).pts_count;
        }
        if (zscVar instanceof xuc) {
            return ((xuc) zscVar).pts_count;
        }
        if (zscVar instanceof czc) {
            return ((czc) zscVar).pts_count;
        }
        if (zscVar instanceof lxc) {
            return ((lxc) zscVar).pts_count;
        }
        if (zscVar instanceof utc) {
            return ((utc) zscVar).pts_count;
        }
        if (zscVar instanceof guc) {
            return ((guc) zscVar).pts_count;
        }
        if (zscVar instanceof uuc) {
            return ((uuc) zscVar).pts_count;
        }
        if (zscVar instanceof nxc) {
            return ((nxc) zscVar).pts_count;
        }
        if (zscVar instanceof evc) {
            return ((evc) zscVar).pts_count;
        }
        if (zscVar instanceof vwc) {
            return ((vwc) zscVar).pts_count;
        }
        if (zscVar instanceof zwc) {
            return ((zwc) zscVar).pts_count;
        }
        if (zscVar instanceof yvc) {
            return ((yvc) zscVar).pts_count;
        }
        return 0;
    }

    public static int Z1(zsc zscVar) {
        if ((zscVar instanceof gwc) || (zscVar instanceof nxc) || (zscVar instanceof lxc) || (zscVar instanceof mxc) || (zscVar instanceof juc) || (zscVar instanceof czc) || (zscVar instanceof xuc) || (zscVar instanceof evc) || (zscVar instanceof zwc) || (zscVar instanceof yvc)) {
            return 0;
        }
        if (zscVar instanceof ewc) {
            return 1;
        }
        if ((zscVar instanceof dwc) || (zscVar instanceof guc) || (zscVar instanceof uuc) || (zscVar instanceof utc) || (zscVar instanceof vwc)) {
            return 2;
        }
        if (zscVar instanceof kuc) {
            return ((kuc) zscVar).peer instanceof pic ? 2 : 0;
        }
        return 3;
    }

    public static /* synthetic */ String Z2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new nd7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String d2(qzc qzcVar) {
        String str = qzcVar.first_name;
        if (str != null && str.length() > 0) {
            return nm.E2(qzcVar.first_name);
        }
        String str2 = qzcVar.last_name;
        return (str2 == null || str2.length() <= 0) ? "" : nm.E2(qzcVar.last_name);
    }

    public static SharedPreferences f1() {
        return w1(0).e4;
    }

    public static SharedPreferences g1() {
        return w1(0).d4;
    }

    public static SharedPreferences h1() {
        return w1(0).c4;
    }

    public static u1d h2(vie vieVar) {
        u1d u1dVar = new u1d();
        u1dVar.blur = vieVar.i;
        u1dVar.motion = vieVar.j;
        int i = vieVar.d;
        if (i != 0) {
            u1dVar.background_color = i & 16777215;
            int i2 = u1dVar.flags;
            u1dVar.intensity = (int) (vieVar.k * 100.0f);
            u1dVar.flags = i2 | 9;
        } else {
            float f = vieVar.k;
            if (f > 0.0f) {
                u1dVar.intensity = (int) (f * 100.0f);
                u1dVar.flags |= 8;
            }
        }
        int i3 = vieVar.e;
        if (i3 != 0) {
            u1dVar.second_background_color = i3 & 16777215;
            u1dVar.rotation = nm.u1(vieVar.h, true);
            u1dVar.flags |= 16;
        }
        int i4 = vieVar.f;
        if (i4 != 0) {
            u1dVar.third_background_color = i4 & 16777215;
            u1dVar.flags |= 32;
        }
        int i5 = vieVar.g;
        if (i5 != 0) {
            u1dVar.fourth_background_color = i5 & 16777215;
            u1dVar.flags |= 64;
        }
        return u1dVar;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((i2d) arrayList.get(i)).domain.toLowerCase();
            if (TextUtils.equals(lowerCase2, lowerCase)) {
                return true;
            }
            if (lowerCase.endsWith("." + lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static h2c k1(tub tubVar) {
        if (!pe2.T(tubVar)) {
            return new j2c();
        }
        if (tubVar.access_hash != 0 || tubVar.fromMessageDialogId == 0 || tubVar.fromMessageId == 0) {
            i2c i2cVar = new i2c();
            i2cVar.channel_id = tubVar.id;
            i2cVar.access_hash = tubVar.access_hash;
            return i2cVar;
        }
        k2c k2cVar = new k2c();
        k2cVar.channel_id = tubVar.id;
        k2cVar.peer = w1(b6f.w0).n1(tubVar.fromMessageDialogId);
        k2cVar.msg_id = tubVar.fromMessageId;
        return k2cVar;
    }

    public static void l0(ArrayList arrayList, i2d i2dVar) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            i2d i2dVar2 = (i2d) arrayList.get(i);
            if (i2dVar2 == i2dVar ? true : (i2dVar2 == null || i2dVar == null) ? false : TextUtils.equals(i2dVar2.domain.toLowerCase(), i2dVar.domain.toLowerCase())) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static b5c l1(int i) {
        b5c b5cVar = new b5c();
        b5cVar.id = i;
        return b5cVar;
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static void m5(String str, e eVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
        String M0 = ki6.M0(2131751377, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        HashMap hashMap = new HashMap();
        int i = aje.F5;
        hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
        hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
        alertDialog$Builder.l(R.raw.not_available, 52, eVar.getThemedColor(i), hashMap);
        zeVar.a0 = true;
        alertDialog$Builder.j(ki6.M0(2131751964, null), null);
        zeVar.X = str;
        eVar.showDialog(zeVar);
    }

    public static p5c o1(tub tubVar) {
        if (!pe2.T(tubVar)) {
            v5c v5cVar = new v5c();
            v5cVar.chat_id = tubVar.id;
            return v5cVar;
        }
        if (tubVar == null || tubVar.access_hash != 0 || tubVar.fromMessageDialogId == 0 || tubVar.fromMessageId == 0) {
            r5c r5cVar = new r5c();
            r5cVar.channel_id = tubVar.id;
            r5cVar.access_hash = tubVar.access_hash;
            return r5cVar;
        }
        s5c s5cVar = new s5c();
        s5cVar.channel_id = tubVar.id;
        s5cVar.peer = w1(b6f.w0).n1(tubVar.fromMessageDialogId);
        s5cVar.msg_id = tubVar.fromMessageId;
        return s5cVar;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        tpc tpcVar = (tpc) o5b.i(tL_starGiftUnique.attributes, tpc.class);
        rpc rpcVar = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
        xpc xpcVar = (xpc) o5b.i(tL_starGiftUnique.attributes, xpc.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (tpcVar != null) {
            tL_emojiStatusCollectible.document_id = tpcVar.document.id;
        }
        if (xpcVar != null) {
            tL_emojiStatusCollectible.pattern_document_id = xpcVar.document.id;
        }
        if (rpcVar != null) {
            tL_emojiStatusCollectible.center_color = rpcVar.center_color;
            tL_emojiStatusCollectible.edge_color = rpcVar.edge_color;
            tL_emojiStatusCollectible.text_color = rpcVar.text_color;
            tL_emojiStatusCollectible.pattern_color = rpcVar.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static p5c q1(qzc qzcVar) {
        if (qzcVar == null || qzcVar.access_hash != 0 || qzcVar.fromMessageDialogId == 0 || qzcVar.fromMessageId == 0) {
            z5c z5cVar = new z5c();
            z5cVar.user_id = qzcVar.id;
            z5cVar.access_hash = qzcVar.access_hash;
            return z5cVar;
        }
        a6c a6cVar = new a6c();
        a6cVar.user_id = qzcVar.id;
        a6cVar.peer = w1(b6f.w0).n1(qzcVar.fromMessageDialogId);
        a6cVar.msg_id = qzcVar.fromMessageId;
        return a6cVar;
    }

    public static p5c r1(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return q1((qzc) tLObject);
        }
        if (tLObject instanceof tub) {
            return o1((tub) tLObject);
        }
        return null;
    }

    public static boolean t0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
        return messageMedia instanceof TLRPC.TL_messageMediaDocument ? (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && messageMedia.document.id == messageMedia2.document.id : (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo.id == messageMedia2.photo.id;
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            if (qzcVar.access_hash == 0 && qzcVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (fj3.n(message.from_id) == qzcVar.id) {
                        qzcVar.fromMessageDialogId = j;
                        qzcVar.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            if (tubVar.access_hash == 0 && tubVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (fj3.n(message2.from_id) == (-tubVar.id)) {
                        tubVar.fromMessageDialogId = j;
                        tubVar.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputMedia u5(TLRPC.MessageMedia messageMedia) {
        byte b = 0;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            i3c i3cVar = new i3c(b);
            tL_inputMediaDocument.id = i3cVar;
            TLRPC.Document document = messageMedia.document;
            i3cVar.id = document.id;
            i3cVar.access_hash = document.access_hash;
            i3cVar.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return null;
        }
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
        f6c f6cVar = new f6c(b);
        tL_inputMediaPhoto.id = f6cVar;
        TLRPC.Photo photo = messageMedia.photo;
        f6cVar.id = photo.id;
        f6cVar.access_hash = photo.access_hash;
        f6cVar.file_reference = photo.file_reference;
        return tL_inputMediaPhoto;
    }

    public static i9c v1(vie vieVar) {
        if (vieVar.l <= 0) {
            l9c l9cVar = new l9c();
            l9cVar.slug = vieVar.c;
            return l9cVar;
        }
        j9c j9cVar = new j9c();
        j9cVar.id = vieVar.l;
        j9cVar.access_hash = vieVar.m;
        return j9cVar;
    }

    public static gj7 w1(int i) {
        gj7 gj7Var;
        gj7 gj7Var2 = C5[i];
        if (gj7Var2 != null) {
            return gj7Var2;
        }
        synchronized (D5[i]) {
            gj7Var = C5[i];
            if (gj7Var == null) {
                gj7[] gj7VarArr = C5;
                gj7 gj7Var3 = new gj7(i);
                gj7VarArr[i] = gj7Var3;
                gj7Var = gj7Var3;
            }
        }
        return gj7Var;
    }

    public static ArrayList z0(ezc ezcVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (ezcVar != null) {
            if (cls.isInstance(ezcVar.update)) {
                arrayList.add((zsc) cls.cast(ezcVar.update));
            }
            if (ezcVar.updates != null) {
                for (int i = 0; i < ezcVar.updates.size(); i++) {
                    zsc zscVar = ezcVar.updates.get(i);
                    if (cls.isInstance(zscVar)) {
                        arrayList.add((zsc) cls.cast(zscVar));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j, String str, op2 op2Var) {
        ywd ywdVar;
        if (pe2.S(this.currentAccount, j)) {
            pqd pqdVar = new pqd();
            pqdVar.channel = j1(j);
            pqdVar.title = str;
            ywdVar = pqdVar;
        } else {
            ywd ywdVar2 = new ywd();
            ywdVar2.chat_id = j;
            ywdVar2.title = str;
            ywdVar = ywdVar2;
        }
        getConnectionsManager().sendRequest(ywdVar, new eh7(this, op2Var, (byte) 0), 64);
    }

    public final boolean A2(xa7 xa7Var) {
        return xa7Var != null && z2(xa7.E0(xa7Var.k));
    }

    public final void A3(long j, int i, long j2) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new lk7(messagesStorage, i, -j, j2, (byte) 0));
        if (j == 0) {
            i1e i1eVar = new i1e();
            i1eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(i1eVar, new ld7(this, (byte) 16));
        } else {
            frd frdVar = new frd();
            frdVar.channel = j1(j);
            frdVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(frdVar, new ag1((byte) 2));
        }
    }

    public final void A4(int i) {
        long j = i | 2305843009213693952L;
        xo6 xo6Var = this.W;
        yxb yxbVar = (yxb) xo6Var.f(j);
        if (yxbVar == null) {
            return;
        }
        xo6Var.l(j);
        this.y.remove(yxbVar);
        o5(null);
        getNotificationCenter().k(yv7.r, new Object[0]);
        getNotificationCenter().k(yv7.f0, Integer.valueOf(i));
    }

    public final void A5(Runnable runnable, long j) {
        tub O0;
        utd utdVar = new utd();
        qzc qzcVar = null;
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            qzcVar = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (qzcVar != null) {
            utdVar.id = q1(qzcVar);
        } else {
            utdVar.id = o1(O0);
        }
        getNotificationCenter().k(yv7.i0, new Object[0]);
        getConnectionsManager().sendRequest(utdVar, new wj5(runnable, (byte) 9));
    }

    public final void B() {
        if (this.m0 || !S1().h.isEmpty()) {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                o5(null);
                getNotificationCenter().k(yv7.r, new Object[0]);
            }
        } else {
            A4(1);
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.w;
        xl7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.r;
        xl7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        int i3 = messagesStorage3.n;
        xl7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.J();
        H4(true, i, i2, i3, messagesStorage4.s);
        xx7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        xx7.o0.b(new lx7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new wxd((byte) 3), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ss ssVar = this.r4;
        return (ssVar.n3.f() == 0 || ssVar.o3.f() == 0) ? false : true;
    }

    public final void B3(long j, long j2) {
        if (fj3.B(j) || j == getUserConfig().e()) {
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new lk7(messagesStorage, j2, j, 0, (byte) 1));
        h1e h1eVar = new h1e();
        h1eVar.peer = n1(j);
        if (j2 != 0) {
            h1eVar.top_msg_id = (int) j2;
            h1eVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(h1eVar, null);
    }

    public final void B4() {
        yxb yxbVar = this.v2;
        if (yxbVar == null) {
            return;
        }
        long j = yxbVar.id;
        if (j < 0) {
            tub O0 = O0(Long.valueOf(-j));
            if (pe2.r0(O0) || O0.restricted) {
                x4(this.v2);
            }
        } else {
            x4(yxbVar);
        }
        this.v2 = null;
        o5(null);
        getNotificationCenter().k(yv7.r, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, wu7 wu7Var) {
        csd csdVar;
        boolean z = j == 0 || j == getUserConfig().e();
        if (z) {
            this.D4++;
            this.E4++;
        }
        TLRPC.EmojiStatus q0 = ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && vs8.B(tL_starGiftUnique)) ? q0(tL_starGiftUnique) : emojiStatus;
        if (z) {
            gnd gndVar = new gnd();
            gndVar.emoji_status = emojiStatus;
            qzc f = getUserConfig().f();
            csdVar = gndVar;
            if (f != null) {
                f.emoji_status = q0;
                getNotificationCenter().k(yv7.v5, f);
                csdVar = gndVar;
            }
        } else {
            csd csdVar2 = new csd();
            long j2 = -j;
            csdVar2.channel = j1(j2);
            csdVar2.emoji_status = emojiStatus;
            tub O0 = O0(Long.valueOf(j2));
            csdVar = csdVar2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = q0;
                h4(O0, true);
                csdVar = csdVar2;
            }
        }
        getMessagesController().E5(j, q0);
        getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
        getConnectionsManager().sendRequest(csdVar, new lk1((Object) this, z, (Object) wu7Var, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(Bundle bundle, e eVar, xa7 xa7Var, lr1 lr1Var) {
        qzc qzcVar;
        tub tubVar;
        ze zeVar;
        bzd bzdVar;
        byte b = 1;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                qzcVar = b2(Long.valueOf(j));
                tubVar = null;
            } else if (j2 != 0) {
                tubVar = O0(Long.valueOf(j2));
                qzcVar = null;
            } else {
                qzcVar = null;
                tubVar = null;
            }
            if (qzcVar != null || tubVar != null) {
                String I1 = tubVar != null ? I1(tubVar.restriction_reason) : I1(qzcVar.restriction_reason);
                if (I1 != null) {
                    m5(I1, eVar);
                    return false;
                }
                if (i != 0 && xa7Var != null && tubVar != null && tubVar.access_hash == 0) {
                    long E0 = xa7.E0(xa7Var.k);
                    if (!fj3.B(E0)) {
                        if (lr1Var != null) {
                            lr1Var.d();
                            zeVar = null;
                        } else {
                            zeVar = new ze(3, null, eVar.getParentActivity());
                        }
                        if (E0 < 0) {
                            tubVar = O0(Long.valueOf(-E0));
                        }
                        if (E0 > 0 || !pe2.T(tubVar)) {
                            bzd bzdVar2 = new bzd();
                            bzdVar2.id.add(l1(xa7Var.j1()));
                            bzdVar = bzdVar2;
                        } else {
                            tub O0 = O0(Long.valueOf(-E0));
                            xqd xqdVar = new xqd();
                            xqdVar.channel = k1(O0);
                            xqdVar.id.add(l1(xa7Var.j1()));
                            bzdVar = xqdVar;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(bzdVar, new hp0(this, (Object) zeVar, (Object) lr1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (zeVar == null) {
                            lr1Var.b = new lb5((Object) this, sendRequest, (Object) eVar, (byte) 14);
                            lr1Var.d();
                            return false;
                        }
                        zeVar.setOnCancelListener(new wg(this, sendRequest, eVar, (byte) 2));
                        eVar.setVisibleDialog(zeVar);
                        zeVar.show();
                        return false;
                    }
                } else if (i != 0 && xa7Var != null && lr1Var != null) {
                    lr1Var.d();
                    lr1Var.b = s0(-j2, i, new wa7(lr1Var, eVar, bundle, b));
                    return false;
                }
            }
        }
        return true;
    }

    public final void C0(long j, boolean z) {
        tub O0 = O0(Long.valueOf(j));
        if (O0 == null || !pe2.S(this.currentAccount, j)) {
            return;
        }
        if ((pe2.r0(O0) && !z) || O0.creator || pe2.p0(O0)) {
            return;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.flags = 256;
        int i = getUserConfig().i();
        tL_messageService.id = i;
        tL_messageService.local_id = i;
        if (!(O0 instanceof xwb) || z) {
            tL_messageService.date = getConnectionsManager().getCurrentTime();
        } else {
            tL_messageService.date = O0.date;
        }
        tic ticVar = new tic();
        tL_messageService.from_id = ticVar;
        ticVar.user_id = getUserConfig().e();
        pic picVar = new pic();
        tL_messageService.peer_id = picVar;
        picVar.channel_id = j;
        tL_messageService.dialog_id = -j;
        tL_messageService.post = true;
        rbc rbcVar = new rbc();
        tL_messageService.action = rbcVar;
        rbcVar.users.add(Long.valueOf(getUserConfig().e()));
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(tL_messageService);
        arrayList.add(new xa7(this.currentAccount, tL_messageService, true, false));
        getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
        nm.h3(new vd7(this, j, arrayList, (byte) 4));
    }

    public final cic C1(long j) {
        if (j >= 0) {
            tic ticVar = new tic();
            ticVar.user_id = j;
            return ticVar;
        }
        long j2 = -j;
        if (pe2.T(O0(Long.valueOf(j2)))) {
            pic picVar = new pic();
            picVar.channel_id = j2;
            return picVar;
        }
        ric ricVar = new ric();
        ricVar.chat_id = j2;
        return ricVar;
    }

    public final boolean C2(long j) {
        ArrayList arrayList = this.N0;
        return !arrayList.isEmpty() && arrayList.contains(Long.valueOf(j));
    }

    public final void C3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 == 0 || j == 0) {
            return;
        }
        if ((i > 0 || i == Integer.MIN_VALUE) && fj3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j2));
            getSecretChatHelper().u(c1, arrayList, null);
            if (i > 0) {
                int currentTime = getConnectionsManager().getCurrentTime();
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new sj7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
            }
        }
    }

    public final void C4(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (j == 0) {
            vic vicVar = this.C3;
            int i = yv7.u1;
            if (vicVar != null && TextUtils.equals(str, vicVar.suggestion)) {
                this.C3 = null;
                getNotificationCenter().k(i, new Object[0]);
            } else {
                if (!this.A3.remove(str) && this.B3.contains(str)) {
                    return;
                }
                this.B3.add(str);
                SharedPreferences.Editor edit = this.d4.edit();
                edit.putStringSet("pendingSuggestions", this.A3);
                edit.putStringSet("dismissedSuggestions", this.B3);
                edit.commit();
                getNotificationCenter().k(i, new Object[0]);
            }
        }
        tud tudVar = new tud();
        tudVar.suggestion = str;
        if (j == 0) {
            tudVar.peer = new x5c();
        } else {
            tudVar.peer = n1(j);
        }
        getConnectionsManager().sendRequest(tudVar, new ag1((byte) 2));
    }

    public final void C5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        B5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void D(long j, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1809401834:
                if (str.equals("USER_BANNED_IN_CHANNEL")) {
                    c = 0;
                    break;
                }
                break;
            case -795226617:
                if (str.equals("CHANNEL_PRIVATE")) {
                    c = 1;
                    break;
                }
                break;
            case -471086771:
                if (str.equals("CHANNEL_PUBLIC_GROUP_NA")) {
                    c = 2;
                    break;
                }
                break;
        }
        int i = yv7.W;
        switch (c) {
            case 0:
                getNotificationCenter().k(i, Long.valueOf(j), 2);
                break;
            case 1:
                getNotificationCenter().k(i, Long.valueOf(j), 0);
                break;
            case 2:
                getNotificationCenter().k(i, Long.valueOf(j), 1);
                break;
        }
    }

    public final String D0(long j, long j2) {
        TLRPC.ChannelParticipant channelParticipant;
        TLRPC.ChannelParticipant channelParticipant2;
        if (j == j2) {
            return "";
        }
        xo6 xo6Var = (xo6) this.v1.f(j);
        if (xo6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) xo6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return ki6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return ki6.M0(2131752131, null);
            }
        }
        vub P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= P0.participants.participants.size()) {
                    break;
                }
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    String str2 = chatParticipant.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        return ki6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return ki6.M0(2131752131, null);
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public final String D1(long j) {
        return E1(j, false);
    }

    public final boolean D2(tub tubVar, qzc qzcVar) {
        lwb lwbVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (tubVar != null && qzcVar != null) {
            if (n6f.D(qzcVar)) {
                return !pe2.r0(tubVar);
            }
            vub P0 = P0(tubVar.id);
            if (P0 != null && (lwbVar = P0.participants) != null && (arrayList = lwbVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == qzcVar.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(long j, int i, h2c h2cVar, int i2, long j2, boolean z) {
        long j3;
        NativeByteBuffer nativeByteBuffer;
        if (i == 0 || i2 < 0) {
            return;
        }
        h2c j1 = (fj3.y(j) && h2cVar == null) ? j1(j) : h2cVar;
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(20 + (j1 != null ? j1.getObjectSize() : 0));
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(z ? 23 : 101);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(i2);
                if (j1 != null) {
                    j1.serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tg4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                int currentTime = getConnectionsManager().getCurrentTime();
                if (z) {
                }
                if (j1 != null) {
                }
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        } else {
            j3 = j2;
        }
        int currentTime2 = getConnectionsManager().getCurrentTime();
        if (z) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new mj7(messagesStorage, currentTime2, currentTime2, i2, i, j));
        }
        if (j1 != null) {
            i1e i1eVar = new i1e();
            i1eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(i1eVar, new jd7(this, j3, (byte) 6));
        } else {
            frd frdVar = new frd();
            frdVar.channel = j1;
            frdVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(frdVar, new jd7(this, j3, (byte) 5));
        }
    }

    public final void D4(id9 id9Var, String str) {
        int i;
        id9 id9Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long s;
        String str2;
        xo6 xo6Var = this.Y4;
        if (xo6Var != null) {
            long j2 = 0;
            pdd pddVar = (pdd) xo6Var.f(0L);
            if (pddVar == null) {
                xo6 xo6Var2 = this.Y4;
                pdd pddVar2 = new pdd();
                xo6Var2.k(0L, pddVar2);
                pddVar = pddVar2;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i = 1;
                if (i4 >= pddVar.tags.size()) {
                    id9Var2 = id9Var;
                    z = false;
                    z2 = false;
                    break;
                }
                cmc cmcVar = pddVar.tags.get(i4);
                id9Var2 = id9Var;
                if (id9Var2.f(cmcVar.reaction)) {
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = cmcVar.title;
                    if (isEmpty) {
                        z = str3 != null;
                        cmcVar.flags &= -2;
                        cmcVar.title = null;
                    } else {
                        z = !TextUtils.equals(str3, str);
                        cmcVar.flags |= 1;
                        cmcVar.title = str;
                    }
                    z2 = true;
                } else {
                    i4++;
                }
            }
            if (!z2) {
                cmc cmcVar2 = new cmc();
                cmcVar2.reaction = id9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    cmcVar2.title = str;
                }
                cmcVar2.count = 1;
                pddVar.tags.add(cmcVar2);
                z = true;
            }
            if (z) {
                j4e j4eVar = new j4e();
                j4eVar.reaction = id9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    j4eVar.title = str;
                }
                getConnectionsManager().sendRequest(j4eVar, null);
                Collections.sort(pddVar.tags, new uf6(this, (byte) 21));
                long j3 = 0;
                int i5 = 0;
                while (i5 < pddVar.tags.size()) {
                    cmc cmcVar3 = pddVar.tags.get(i5);
                    if (cmcVar3.count <= 0) {
                        j = j2;
                    } else {
                        TLRPC.Reaction reaction = cmcVar3.reaction;
                        int i6 = -1;
                        j = j2;
                        int i7 = 16;
                        if (reaction instanceof TLRPC.TL_reactionEmoji) {
                            String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(i3, 16);
                            int length = substring.length();
                            if (length == 0) {
                                throw new NumberFormatException("empty string");
                            }
                            int i8 = (substring.charAt(i3) != '+' || length <= i) ? i3 : i;
                            long j4 = j3;
                            long j5 = j;
                            while (i8 < length) {
                                int digit = Character.digit(substring.charAt(i8), 16);
                                if (digit == i6) {
                                    throw new NumberFormatException(substring.toString());
                                }
                                if (j5 < j || j5 > 1152921504606846975L || (j5 == 1152921504606846975L && digit > 15)) {
                                    throw new NumberFormatException("Too large for unsigned long: ".concat(substring.toString()));
                                }
                                j5 = (j5 << 4) + digit;
                                i8++;
                                i = i;
                                substring = substring;
                                i6 = -1;
                            }
                            i2 = i;
                            s = sy6.s(j4, j5);
                        } else {
                            long j6 = j3;
                            i2 = i;
                            s = reaction instanceof TLRPC.TL_reactionCustomEmoji ? sy6.s(j6, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id) : j6;
                        }
                        if ((cmcVar3.flags & i2) != 0 && (str2 = cmcVar3.title) != null) {
                            String substring2 = Utilities.a(str2).substring(0, 16);
                            int length2 = substring2.length();
                            if (length2 == 0) {
                                throw new NumberFormatException("empty string");
                            }
                            int i9 = (substring2.charAt(0) != '+' || length2 <= i2) ? 0 : 1;
                            long j7 = j;
                            while (i9 < length2) {
                                int digit2 = Character.digit(substring2.charAt(i9), i7);
                                if (digit2 == -1) {
                                    throw new NumberFormatException(substring2.toString());
                                }
                                if (j7 < j || j7 > 1152921504606846975L || (j7 == 1152921504606846975L && digit2 > 15)) {
                                    throw new NumberFormatException("Too large for unsigned long: ".concat(substring2.toString()));
                                }
                                j7 = (j7 << 4) + digit2;
                                i9++;
                                substring2 = substring2;
                                i7 = 16;
                            }
                            s = sy6.s(s, j7);
                        }
                        j3 = sy6.s(s, cmcVar3.count);
                    }
                    i5++;
                    j2 = j;
                    i3 = 0;
                    i = 1;
                }
                pddVar.hash = j3;
                O4(j2, pddVar);
                getNotificationCenter().k(yv7.n3, Long.valueOf(j2));
            }
        }
    }

    public final void D5() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ConcurrentHashMap concurrentHashMap = this.l4;
        Iterator it = concurrentHashMap.keySet().iterator();
        Long l = null;
        while (it.hasNext()) {
            if (((Integer) concurrentHashMap.get(it.next())).intValue() > currentTimeMillis) {
                l = Long.valueOf(Math.min(l == null ? Long.MAX_VALUE : l.longValue(), r6 - currentTimeMillis));
            } else {
                it.remove();
            }
        }
        if (l == null) {
            sd7 sd7Var = this.k4;
            if (sd7Var != null) {
                this.j4 = -1L;
                this.i4 = -1L;
                nm.r(sd7Var);
                return;
            }
            return;
        }
        long longValue = l.longValue() + 2;
        long j = currentTimeMillis;
        if (j + longValue != this.j4 + this.i4) {
            nm.r(this.k4);
            this.j4 = j;
            this.i4 = longValue;
            sd7 sd7Var2 = new sd7(this, (byte) 10);
            this.k4 = sd7Var2;
            nm.i3(sd7Var2, longValue * 1000);
        }
    }

    public final void E(long j, boolean z) {
        tub O0 = O0(Long.valueOf(j));
        if (!pe2.T(O0) || O0.creator) {
            return;
        }
        xo6 xo6Var = this.W0;
        if (xo6Var.h(j) < 0) {
            if (pe2.p0(O0)) {
                z = false;
            }
            boolean z2 = z;
            xo6Var.k(j, Boolean.TRUE);
            yqd yqdVar = new yqd();
            yqdVar.channel = j1(j);
            yqdVar.participant = n1(getUserConfig().e());
            getConnectionsManager().sendRequest(yqdVar, new ke7((byte) 0, j, this, O0, z2));
        }
    }

    public final nc E0() {
        nc ncVar = this.q4;
        if (ncVar != null) {
            return ncVar;
        }
        nc ncVar2 = new nc(this.currentAccount);
        this.q4 = ncVar2;
        return ncVar2;
    }

    public final String E1(long j, boolean z) {
        if (j >= 0) {
            qzc b2 = b2(Long.valueOf(j));
            return z ? nm.G2(nm.E2(n6f.k(b2, true))) : nm.G2(nm.E2(n6f.r(b2)));
        }
        tub O0 = O0(Long.valueOf(-j));
        return nm.G2(nm.E2(O0 == null ? "" : O0.title));
    }

    public final boolean E2(yxb yxbVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (hashMap.isEmpty()) {
            return false;
        }
        if (hashMap.containsKey(Long.valueOf(yxbVar.id)) || hashMap.containsKey(Long.valueOf(j))) {
            return true;
        }
        if (!(yxbVar instanceof jyb)) {
            return false;
        }
        for (Long l : hashMap.keySet()) {
            if (l.longValue() > 0) {
                qzc b2 = b2(l);
                if (b2 != null) {
                    j2 = b2.linked_community_id;
                }
                j2 = 0;
            } else {
                tub O0 = O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    j2 = O0.linked_community_id;
                }
                j2 = 0;
            }
            if (j2 != 0 && (-j2) == yxbVar.id) {
                return true;
            }
        }
        return false;
    }

    public final void E3(xa7 xa7Var) {
        if (xa7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (xa7Var.k.mentioned) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lk7(messagesStorage, xa7Var.j1(), -xa7Var.k.peer_id.channel_id, xa7.E0(xa7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(xa7Var.j1()));
        long E0 = xa7.E0(xa7Var.k);
        getMessagesStorage().W0(0, 0, E0, arrayList);
        byte b = 2;
        byte b2 = 1;
        getNotificationCenter().k(yv7.E0, Long.valueOf(E0), arrayList);
        int j1 = xa7Var.j1();
        TLRPC.Message message = xa7Var.k;
        if (j1 < 0) {
            C3(xa7.E0(message), TLObject.FLAG_31, xa7Var.k.random_id);
            return;
        }
        if (message.peer_id.channel_id == 0) {
            i1e i1eVar = new i1e();
            i1eVar.id.add(Integer.valueOf(xa7Var.j1()));
            getConnectionsManager().sendRequest(i1eVar, new ld7(this, b2));
        } else {
            frd frdVar = new frd();
            frdVar.channel = j1(xa7Var.k.peer_id.channel_id);
            frdVar.id.add(Integer.valueOf(xa7Var.j1()));
            getConnectionsManager().sendRequest(frdVar, new ag1(b));
        }
    }

    public final void E4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        n1e n1eVar = new n1e();
        n1eVar.order = new ArrayList<>();
        n1eVar.folder_id = i;
        byte b = 1;
        n1eVar.force = true;
        if (j == 0) {
            ArrayList Y0 = Y0(i);
            if (Y0.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = Y0.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                yxb yxbVar = (yxb) Y0.get(i3);
                if (!(yxbVar instanceof kyb)) {
                    boolean z = yxbVar.pinned;
                    long j2 = yxbVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(yxbVar.pinnedNum));
                        if (!fj3.B(yxbVar.id)) {
                            p5c n1 = n1(yxbVar.id);
                            tub O0 = getMessagesController().O0(Long.valueOf(-yxbVar.id));
                            if (pe2.Y(O0)) {
                                f3c f3cVar = new f3c();
                                f3cVar.community = getMessagesController().j1(O0.id);
                                n1eVar.order.add(f3cVar);
                                objectSize = f3cVar.getObjectSize();
                            } else {
                                e3c e3cVar = new e3c();
                                e3cVar.peer = n1;
                                n1eVar.order.add(e3cVar);
                                objectSize = e3cVar.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new bk7(messagesStorage, arrayList2, arrayList3, b));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(n1eVar.order.size());
                int size2 = n1eVar.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    n1eVar.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tg4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(n1eVar, new jd7(this, j, (byte) 7));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            n1eVar.order = arrayList;
        }
        getConnectionsManager().sendRequest(n1eVar, new jd7(this, j, (byte) 7));
    }

    public final void E5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = fj3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.l4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        D5();
    }

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            ji7 ji7Var = (ji7) sparseArray.get(i);
            if (ji7Var != null) {
                if (ji7Var.a) {
                    return;
                }
                if (System.currentTimeMillis() - ji7Var.b <= this.r4.I1.f() * 1000 && !z) {
                    return;
                }
            }
            if (ji7Var == null) {
                ji7Var = new ji7();
                ji7Var.a = true;
                sparseArray.put(i, ji7Var);
            }
            ji7Var.a = false;
            jsd jsdVar = new jsd();
            v2c v2cVar = new v2c();
            jsdVar.chatlist = v2cVar;
            v2cVar.filter_id = i;
            getConnectionsManager().sendRequest(jsdVar, new uh7((Object) this, i, (Object) ji7Var, (byte) 10));
        }
    }

    public final int F0() {
        int i = 0;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.w;
            if (i >= sparseArray.size()) {
                return i2;
            }
            List list = (List) sparseArray.get(sparseArray.keyAt(i));
            if (list != null) {
                i2 = list.size() + i2;
            }
            i++;
        }
    }

    public final kic F1(long j) {
        kic kicVar;
        rzc c2 = c2(j);
        return (c2 == null || (kicVar = c2.settings) == null) ? (kic) this.l1.f(j) : kicVar;
    }

    public final boolean F2(long j) {
        tub O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.monoforum;
    }

    public final void F3(long j, long j2) {
        long j3;
        ArrayList m;
        tte tteVar = this.m4;
        if (j2 == 0) {
            yxb yxbVar = (yxb) this.W.f(j);
            if (yxbVar != null) {
                yxbVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = tteVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                tteVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = tteVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                tteVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        j1e j1eVar = new j1e();
        j1eVar.peer = n1(j);
        if (j2 != 0 && !F2(j)) {
            j1eVar.top_msg_id = (int) j2;
            j1eVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(j1eVar, new ag1((byte) 2));
        yv7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void F4(int i, long j, boolean z) {
        h5b h5bVar = new h5b(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(h5bVar)) {
            return;
        }
        hashSet.add(h5bVar);
        this.n5.add(new Pair(h5bVar, new AtomicBoolean(z)));
        sd7 sd7Var = this.o5;
        nm.r(sd7Var);
        nm.h3(sd7Var);
    }

    public final void F5(ni7 ni7Var) {
        ni7 ni7Var2;
        TLRPC.EncryptedChat c1;
        tub O0;
        ArrayList arrayList = this.y;
        if (ni7Var != null) {
            ArrayList arrayList2 = ni7Var.k;
            ArrayList arrayList3 = ni7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = ni7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                yxb yxbVar = (yxb) arrayList.get(i);
                boolean z = yxbVar instanceof jyb;
                if ((yxbVar instanceof iyb) || z) {
                    long j = yxbVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (fj3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        ni7Var2 = ni7Var;
                        if (ni7Var2.b(getAccountInstance(), j2, yxbVar, false)) {
                            if (x(yxbVar)) {
                                arrayList3.add(yxbVar);
                            }
                            arrayList2.add(yxbVar);
                        }
                        i++;
                        ni7Var = ni7Var2;
                    }
                }
                ni7Var2 = ni7Var;
                i++;
                ni7Var = ni7Var2;
            }
            I3(ni7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final boolean G(boolean z) {
        int i;
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 0;
        if ((this.T1 == null && this.U1 == null) || (!z && ((i = this.S1) == 0 || i > currentTime))) {
            return false;
        }
        this.S1 = 0;
        if (this.V1 != null && !z) {
            Utilities.d.a(this.V1);
        }
        this.V1 = null;
        xo6 xo6Var = this.T1;
        xo6 clone = xo6Var != null ? xo6Var.clone() : null;
        xo6 xo6Var2 = this.U1;
        nm.h3(new bi7(this, clone, xo6Var2 != null ? xo6Var2.clone() : null, b));
        return true;
    }

    public final cad G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new bh7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        xo6 xo6Var;
        qzc b2;
        n0d n0dVar;
        if ((!z || !fj3.D(j) || (b2 = b2(Long.valueOf(j))) == null || (n0dVar = b2.status) == null || n0dVar.expires >= 0) && (xo6Var = (xo6) this.c0.f(j)) != null) {
            return (CharSequence) xo6Var.f(j2);
        }
        return null;
    }

    public final boolean G2(long j) {
        tub O0 = O0(Long.valueOf(-j));
        return pe2.p0(O0) && pe2.A(this.currentAccount, O0, 24);
    }

    public final void G3(long j, long j2) {
        long j3;
        ArrayList m;
        tte tteVar = this.m4;
        if (j2 == 0) {
            yxb yxbVar = (yxb) this.W.f(j);
            if (yxbVar != null) {
                yxbVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = tteVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                tteVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = tteVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                tteVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        k1e k1eVar = new k1e();
        k1eVar.peer = n1(j);
        byte b = 2;
        if (j2 != 0) {
            if (F2(j)) {
                k1eVar.saved_peer_id = n1(j2);
                k1eVar.flags |= 2;
            } else {
                k1eVar.top_msg_id = (int) j2;
                k1eVar.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(k1eVar, new ag1(b));
        yv7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void G4(long j, qzc qzcVar, tub tubVar, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (qzcVar == null && tubVar == null && encryptedChat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.commit();
        byte b = 2;
        if (fj3.B(j)) {
            if (encryptedChat == null || encryptedChat.access_hash == 0) {
                return;
            }
            t1e t1eVar = new t1e();
            j3c j3cVar = new j3c();
            t1eVar.peer = j3cVar;
            j3cVar.chat_id = encryptedChat.id;
            j3cVar.access_hash = encryptedChat.access_hash;
            getConnectionsManager().sendRequest(t1eVar, new ag1(b), 2);
            return;
        }
        if (!z) {
            a2e a2eVar = new a2e();
            if (tubVar != null) {
                a2eVar.peer = n1(-tubVar.id);
            } else if (qzcVar != null) {
                a2eVar.peer = n1(qzcVar.id);
            }
            getConnectionsManager().sendRequest(a2eVar, new ag1(b), 2);
            return;
        }
        old oldVar = new old();
        if (tubVar != null) {
            oldVar.peer = n1(-tubVar.id);
        } else if (qzcVar != null) {
            oldVar.peer = n1(qzcVar.id);
        }
        oldVar.message = "";
        oldVar.reason = nlc.b;
        getConnectionsManager().sendRequest(oldVar, new ag1(b), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00a1, code lost:
    
        if (r15.j1() >= r6.j1()) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0097, code lost:
    
        if (r6.j1() < 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ab, code lost:
    
        if (r11.date > r6.k.date) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G5(int i, long j, ArrayList arrayList) {
        long j2;
        xa7 xa7Var;
        boolean z;
        gj7 gj7Var;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        tub O0;
        p99 p99Var;
        TLRPC.Message message;
        xa7 xa7Var2;
        vub P0;
        h4c h4cVar;
        TLRPC.Message message2;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        boolean z6 = i == 1;
        Object[] objArr = i == 5;
        Object[] objArr2 = i == 9;
        boolean B = fj3.B(j);
        if (z6 || objArr == true || objArr2 == true) {
            j2 = 0;
            xa7Var = null;
            z = false;
        } else {
            if (!ss6.y("dialog_bar_replied", j, this.c4, false)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    xa7 xa7Var3 = (xa7) arrayList.get(i3);
                    if (xa7Var3 != null && !xa7Var3.r1 && (message2 = xa7Var3.k) != null && message2.out && !(message2 instanceof TLRPC.TL_messageService) && message2.peer_id != null && xa7.E0(message2) == j) {
                        z3(j);
                        break;
                    }
                    i3++;
                }
            }
            boolean z7 = false;
            z = false;
            long j3 = 0;
            xa7 xa7Var4 = null;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                xa7 xa7Var5 = (xa7) arrayList.get(i4);
                if (xa7Var4 != null) {
                    if (!B) {
                        if (xa7Var5.j1() <= xa7Var4.j1()) {
                            if (xa7Var5.j1() < 0) {
                            }
                            message = xa7Var5.k;
                        }
                    }
                }
                message = xa7Var5.k;
                long j4 = message.peer_id.channel_id;
                if (j4 != 0) {
                    j3 = j4;
                }
                xa7Var4 = xa7Var5;
                if ((message.action instanceof wcc) && (P0 = P0(message.peer_id.channel_id)) != null && ((h4cVar = P0.call) == null || h4cVar.id != xa7Var5.k.action.call.id)) {
                    j3(0, xa7Var5.k.peer_id.channel_id, true);
                }
                if (!z7 && !xa7Var5.a4()) {
                    z7 = true;
                }
                if (xa7Var5.a4() && !xa7Var5.A4() && !xa7.y3(xa7Var5.k)) {
                    if (xa7Var5.Y3()) {
                        if (xa7.i3(xa7Var5.k.media.document) ? getMessagesController().r4.a1.f : true) {
                            sy6 mediaDataController = getMediaDataController();
                            TLRPC.Message message3 = xa7Var5.k;
                            mediaDataController.c(message3.media.document, message3.date, xa7Var5.Y1);
                        }
                    } else if (!xa7Var5.R2() && (xa7Var5.F4() || xa7Var5.U2())) {
                        sy6 mediaDataController2 = getMediaDataController();
                        TLRPC.Message message4 = xa7Var5.k;
                        xa7Var2 = xa7Var5;
                        mediaDataController2.d(0, xa7Var2, message4.media.document, message4.date, false);
                        if (xa7Var2.a4() && xa7Var2.C4()) {
                            z = true;
                        }
                    }
                }
                xa7Var2 = xa7Var5;
                if (xa7Var2.a4()) {
                    z = true;
                }
            }
            xa7Var = xa7Var4;
            j2 = j3;
        }
        getMediaDataController().a1(arrayList, j, i, 0L, null, 0, null);
        final long j5 = j;
        if (i == 5) {
            q99 f = q99.f(this.currentAccount);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                xa7 xa7Var6 = (xa7) obj;
                if (xa7Var6.A4() && f.c(xa7.N1(xa7Var6.k)) == null && xa7.O1(xa7Var6.k) != null && f.d(xa7.O1(xa7Var6.k)) == null) {
                    String O1 = xa7.O1(xa7Var6.k);
                    ArrayList arrayList2 = f.c;
                    int size2 = arrayList2.size();
                    int i6 = size;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            p99Var = null;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        int i8 = i7 + 1;
                        p99Var = (p99) obj2;
                        if (TextUtils.equals(O1, p99Var.b)) {
                            break;
                        }
                        i7 = i8;
                    }
                    if (p99Var == null) {
                        p99Var = new p99();
                        p99Var.g = true;
                        p99Var.b = xa7.O1(xa7Var6.k);
                        p99Var.a = -1;
                        p99Var.e = xa7Var6;
                        p99Var.d = xa7Var6.j1();
                        f.c.add(p99Var);
                    }
                    p99Var.h.add(Integer.valueOf(xa7Var6.j1()));
                    nm.h3(new qy8(f, (byte) 15));
                    size = i6;
                }
            }
        }
        if (i == 0) {
            int size3 = arrayList.size();
            ArrayList arrayList3 = null;
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList.get(i9);
                i9++;
                xa7 xa7Var7 = (xa7) obj3;
                if (xa7Var7.j1() > 0 && (xa7Var7.k.action instanceof ucc)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(xa7Var7);
                }
            }
            if (arrayList3 != null) {
                getNotificationCenter().k(yv7.o0, Long.valueOf(j5), arrayList3);
            }
        }
        getNotificationCenter().k(1, Long.valueOf(j5), arrayList, Boolean.valueOf(z6), Integer.valueOf(i));
        if (xa7Var != null && !z6) {
            iyb iybVar = (iyb) this.W.f(j5);
            if (!(xa7Var.k.action instanceof ecc)) {
                if (iybVar == null) {
                    tub O02 = O0(Long.valueOf(j2));
                    if ((j2 == 0 || O02 != null) && (O02 == null || (!pe2.r0(O02) && !O02.min))) {
                        if (y21.a) {
                            StringBuilder o = vs8.o(j5, "not found dialog with id ", " dictCount = ");
                            o.append(this.W.m());
                            o.append(" allCount = ");
                            o.append(this.y.size());
                            tg4.b(o.toString());
                        }
                        final iyb iybVar2 = new iyb();
                        iybVar2.id = j5;
                        final int j1 = xa7Var.j1();
                        iybVar2.top_message = j1;
                        iybVar2.last_message_date = xa7Var.k.date;
                        iybVar2.flags = pe2.T(O02) ? 1 : 0;
                        if (this.g0.get(j5, 0) > 0) {
                            iybVar2.unread_count = this.g0.get(j5);
                            this.g0.delete(j5);
                            t2(j5, 0L, null);
                            if (m0()) {
                                z3 = true;
                                this.W.k(j5, iybVar2);
                                this.y.add(iybVar2);
                                ArrayList arrayList4 = new ArrayList();
                                for (i2 = 0; i2 < arrayList.size(); i2++) {
                                    xa7 xa7Var8 = (xa7) arrayList.get(i2);
                                    if (xa7Var8 != null && (xa7Var8.j1() == xa7Var.j1() || (xa7Var8.K2() && xa7Var.K2() && xa7Var8.i1() == xa7Var.i1()))) {
                                        arrayList4.add(xa7Var8);
                                        if (xa7Var8.k.peer_id.channel_id == 0) {
                                            this.a0.put(xa7Var8.j1(), xa7Var8);
                                            long j6 = xa7Var8.k.random_id;
                                            if (j6 != 0) {
                                                this.Y.k(j6, xa7Var8);
                                            }
                                        }
                                    }
                                }
                                this.X.k(j5, arrayList4);
                                this.o4.d(j5);
                                if (z3) {
                                    o5(null);
                                    getNotificationCenter().k(yv7.r, new Object[0]);
                                }
                                xl7 messagesStorage = getMessagesStorage();
                                ql7 ql7Var = new ql7() { // from class: zh7
                                    @Override // ql7
                                    public final void a(int i10) {
                                        gj7 gj7Var2 = gj7.this;
                                        if (i10 != -1) {
                                            if (i10 != 0) {
                                                iybVar2.folder_id = i10;
                                                gj7Var2.o5(null);
                                                gj7Var2.getNotificationCenter().k(yv7.r, Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (j1 > 0) {
                                            long j7 = j5;
                                            if (fj3.B(j7)) {
                                                return;
                                            }
                                            gj7Var2.s3(gj7Var2.n1(j7), 0L);
                                        }
                                    }
                                };
                                gj7Var = this;
                                j5 = j;
                                messagesStorage.a.b(new vk7(messagesStorage, j, ql7Var, (byte) 1));
                                z2 = true;
                            }
                        }
                        z3 = false;
                        this.W.k(j5, iybVar2);
                        this.y.add(iybVar2);
                        ArrayList arrayList42 = new ArrayList();
                        while (i2 < arrayList.size()) {
                        }
                        this.X.k(j5, arrayList42);
                        this.o4.d(j5);
                        if (z3) {
                        }
                        xl7 messagesStorage2 = getMessagesStorage();
                        ql7 ql7Var2 = new ql7() { // from class: zh7
                            @Override // ql7
                            public final void a(int i10) {
                                gj7 gj7Var2 = gj7.this;
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        iybVar2.folder_id = i10;
                                        gj7Var2.o5(null);
                                        gj7Var2.getNotificationCenter().k(yv7.r, Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                if (j1 > 0) {
                                    long j7 = j5;
                                    if (fj3.B(j7)) {
                                        return;
                                    }
                                    gj7Var2.s3(gj7Var2.n1(j7), 0L);
                                }
                            }
                        };
                        gj7Var = this;
                        j5 = j;
                        messagesStorage2.a.b(new vk7(messagesStorage2, j, ql7Var2, (byte) 1));
                        z2 = true;
                    }
                } else {
                    gj7Var = this;
                    if ((iybVar.top_message <= 0 || xa7Var.j1() <= 0 || xa7Var.j1() <= iybVar.top_message) && ((iybVar.top_message >= 0 || xa7Var.j1() >= 0 || xa7Var.j1() >= iybVar.top_message) && gj7Var.X.h(j5) >= 0 && iybVar.top_message >= 0 && iybVar.last_message_date > xa7Var.k.date)) {
                        z2 = false;
                    } else {
                        xa7 xa7Var9 = (xa7) gj7Var.a0.get(iybVar.top_message);
                        if (xa7Var9 != null && xa7Var9.k.peer_id.channel_id == 0) {
                            gj7Var.a0.remove(iybVar.top_message);
                        }
                        if (xa7Var9 != null) {
                            long j7 = xa7Var9.k.random_id;
                            if (j7 != 0) {
                                gj7Var.Y.l(j7);
                            }
                        }
                        iybVar.top_message = xa7Var.j1();
                        iybVar.last_message_date = xa7Var.k.date;
                        ArrayList arrayList5 = new ArrayList(1);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            xa7 xa7Var10 = (xa7) arrayList.get(i10);
                            if (xa7Var10 != null && (xa7Var10.j1() == xa7Var.j1() || (xa7Var10.K2() && xa7Var.K2() && xa7Var10.i1() == xa7Var.i1()))) {
                                arrayList5.add(xa7Var10);
                            }
                        }
                        gj7Var.X.k(j5, arrayList5);
                        gj7Var.o4.d(j5);
                        if (xa7Var.k.peer_id.channel_id == 0) {
                            gj7Var.a0.put(xa7Var.j1(), xa7Var);
                            long j8 = xa7Var.k.random_id;
                            if (j8 != 0) {
                                gj7Var.Y.k(j8, xa7Var);
                            }
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    gj7Var.o5(null);
                }
                if (z) {
                    gj7Var.getMediaDataController().y0(j5);
                }
                return z2;
            }
            if (iybVar != null) {
                this.y.remove(iybVar);
                this.I.remove(iybVar);
                this.J.remove(iybVar);
                this.L.remove(iybVar);
                this.K.remove(iybVar);
                this.M.remove(iybVar);
                this.P.remove(iybVar);
                int i11 = 0;
                while (true) {
                    ni7[] ni7VarArr = this.Q;
                    if (i11 >= ni7VarArr.length) {
                        break;
                    }
                    ni7 ni7Var = ni7VarArr[i11];
                    if (ni7Var != null) {
                        ni7Var.k.remove(iybVar);
                        this.Q[i11].l.remove(iybVar);
                    }
                    i11++;
                }
                this.w4.remove(iybVar);
                this.N.remove(iybVar);
                this.O.remove(iybVar);
                this.H.remove(iybVar);
                this.W.l(iybVar.id);
                this.U.remove(Long.valueOf(iybVar.id));
                this.V.remove(Long.valueOf(iybVar.id));
                int i12 = this.X1.get(iybVar.folder_id, 0);
                if (i12 > 0) {
                    this.X1.put(iybVar.folder_id, i12 - 1);
                }
                this.X.l(iybVar.id);
                ArrayList arrayList6 = (ArrayList) this.w.get(iybVar.folder_id);
                if (arrayList6 != null) {
                    arrayList6.remove(iybVar);
                }
                y4(iybVar);
                xa7 xa7Var11 = (xa7) this.a0.get(iybVar.top_message);
                if (xa7Var11 != null && xa7Var11.k.peer_id.channel_id == 0) {
                    this.a0.remove(iybVar.top_message);
                }
                if (xa7Var11 != null) {
                    long j9 = xa7Var11.k.random_id;
                    if (j9 != 0) {
                        this.Y.l(j9);
                    }
                }
                z4 = false;
                iybVar.top_message = 0;
                getNotificationsController().N(iybVar.id);
                getNotificationCenter().k(yv7.R0, new Object[0]);
            } else {
                z4 = false;
            }
            if (!fj3.y(j5)) {
                return z4;
            }
            ne2 i1 = i1(-j5, z4, null);
            if (i1 != null && (O0 = O0(Long.valueOf(xa7Var.k.action.channel_id))) != null) {
                i1.c = O0.id;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null && sharedInstance.getAccount() == i1.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-i1.c)) {
                    sharedInstance.migrateToChat(O0);
                    return false;
                }
            }
        }
        return false;
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new nj7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        if (!getUserConfig().o() || this.B0) {
            return;
        }
        this.B0 = true;
        ftd ftdVar = new ftd();
        ftdVar.offset = z ? 0 : this.C0.size();
        ftdVar.limit = z ? 20 : 100;
        getConnectionsManager().sendRequest(ftdVar, new lk1((Object) this, z, (Object) ftdVar, (byte) 8));
    }

    public final Integer H1(long j, long j2) {
        xo6 xo6Var = (xo6) this.d0.f(j);
        if (xo6Var == null) {
            return null;
        }
        return (Integer) xo6Var.f(j2);
    }

    public final boolean H2(long j) {
        tub O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        return pe2.V(O0) && O0.in_news;
    }

    public final boolean H3(tub tubVar, qzc qzcVar, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        lwb lwbVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights == null) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
        if (tubVar != null && qzcVar != null) {
            if (n6f.D(qzcVar)) {
                tL_chatAdminRights2 = tubVar.admin_rights;
            } else {
                vub P0 = P0(tubVar.id);
                if (P0 != null && (lwbVar = P0.participants) != null && (arrayList = lwbVar.participants) != null) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                        if (chatParticipant == null || chatParticipant.user_id != qzcVar.id) {
                            i++;
                        } else if ((chatParticipant instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant) != null) {
                            tL_chatAdminRights2 = channelParticipant.admin_rights;
                        }
                    }
                }
            }
        }
        if ((!tL_chatAdminRights.change_info || (tL_chatAdminRights2 != null && tL_chatAdminRights2.change_info)) && ((!tL_chatAdminRights.post_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.post_messages)) && ((!tL_chatAdminRights.edit_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.edit_messages)) && ((!tL_chatAdminRights.delete_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.delete_messages)) && ((!tL_chatAdminRights.ban_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.ban_users)) && ((!tL_chatAdminRights.invite_users || (tL_chatAdminRights2 != null && tL_chatAdminRights2.invite_users)) && ((!tL_chatAdminRights.pin_messages || (tL_chatAdminRights2 != null && tL_chatAdminRights2.pin_messages)) && ((!tL_chatAdminRights.add_admins || (tL_chatAdminRights2 != null && tL_chatAdminRights2.add_admins)) && ((!tL_chatAdminRights.anonymous || (tL_chatAdminRights2 != null && tL_chatAdminRights2.anonymous)) && ((!tL_chatAdminRights.manage_call || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_call)) && ((!tL_chatAdminRights.other || (tL_chatAdminRights2 != null && tL_chatAdminRights2.other)) && (!tL_chatAdminRights.manage_linked_peers || (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_linked_peers))))))))))))) {
            if (!tL_chatAdminRights.manage_topics) {
                return true;
            }
            if (tL_chatAdminRights2 != null && tL_chatAdminRights2.manage_topics) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H4(boolean z, final int i, final int i2, final int i3, final int i4) {
        ebd ebdVar;
        ebd ebdVar2;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        int i5;
        xo6 xo6Var;
        qzc qzcVar;
        gj7 gj7Var;
        Integer num;
        tub tubVar;
        ArrayList arrayList;
        TLRPC.Message message;
        int i6;
        tub tubVar2;
        ArrayList arrayList2;
        final gj7 gj7Var2 = this;
        Integer num2 = 0;
        if (z) {
            if (gj7Var2.j2) {
                return;
            }
            gj7Var2.getUserConfig().x(1, false);
            gj7Var2.j2 = true;
            final byte b = 0;
            gj7Var2.getConnectionsManager().sendRequest(new kzd(), new RequestDelegate(gj7Var2) { // from class: ef7
                public final /* synthetic */ gj7 b;

                {
                    this.b = gj7Var2;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            if (tLObject != null) {
                                gj7 gj7Var3 = this.b;
                                gj7Var3.k2 = (vcd) tLObject;
                                for (int i7 = 0; i7 < gj7Var3.k2.dialogs.size(); i7++) {
                                    gj7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                gj7Var3.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                gj7 gj7Var4 = this.b;
                                gj7Var4.l2 = (ebd) tLObject;
                                gj7Var4.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            ayd aydVar = new ayd();
            aydVar.limit = 100;
            aydVar.exclude_pinned = true;
            aydVar.offset_peer = new x5c();
            final byte b2 = 1;
            getConnectionsManager().sendRequest(aydVar, new RequestDelegate(this) { // from class: ef7
                public final /* synthetic */ gj7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            if (tLObject != null) {
                                gj7 gj7Var3 = this.b;
                                gj7Var3.k2 = (vcd) tLObject;
                                for (int i7 = 0; i7 < gj7Var3.k2.dialogs.size(); i7++) {
                                    gj7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                gj7Var3.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                gj7 gj7Var4 = this.b;
                                gj7Var4.l2 = (ebd) tLObject;
                                gj7Var4.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (gj7Var2.k2 == null || (ebdVar = gj7Var2.l2) == null) {
            return;
        }
        int size = ebdVar.messages.size();
        final int size2 = gj7Var2.l2.dialogs.size();
        gj7Var2.v0(gj7Var2.k2);
        gj7Var2.l2.dialogs.addAll(gj7Var2.k2.dialogs);
        gj7Var2.l2.messages.addAll(gj7Var2.k2.messages);
        gj7Var2.l2.users.addAll(gj7Var2.k2.users);
        gj7Var2.l2.chats.addAll(gj7Var2.k2.chats);
        xo6 xo6Var2 = new xo6();
        final xo6 xo6Var3 = new xo6();
        xo6 xo6Var4 = new xo6();
        xo6 xo6Var5 = new xo6();
        for (int i7 = 0; i7 < gj7Var2.l2.users.size(); i7++) {
            qzc qzcVar2 = gj7Var2.l2.users.get(i7);
            xo6Var4.k(qzcVar2.id, qzcVar2);
        }
        for (int i8 = 0; i8 < gj7Var2.l2.chats.size(); i8++) {
            tub tubVar3 = gj7Var2.l2.chats.get(i8);
            xo6Var5.k(tubVar3.id, tubVar3);
        }
        int i9 = 0;
        TLRPC.Message message2 = null;
        while (i9 < gj7Var2.l2.messages.size()) {
            TLRPC.Message message3 = gj7Var2.l2.messages.get(i9);
            if (i9 < size && (message2 == null || message3.date < message2.date)) {
                message2 = message3;
            }
            cic cicVar = message3.peer_id;
            int i10 = i9;
            long j = cicVar.channel_id;
            if (j != 0) {
                tub tubVar4 = (tub) xo6Var5.f(j);
                if (tubVar4 != null && tubVar4.left) {
                }
                xa7 xa7Var = new xa7(gj7Var2.currentAccount, message3, xo6Var4, xo6Var5, false, true);
                long E0 = xa7.E0(xa7Var.k);
                arrayList2 = (ArrayList) xo6Var3.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                arrayList2.add(xa7Var);
                xo6Var3.k(E0, arrayList2);
            } else {
                long j2 = cicVar.chat_id;
                if (j2 != 0 && (tubVar2 = (tub) xo6Var5.f(j2)) != null && tubVar2.migrated_to != null) {
                }
                xa7 xa7Var2 = new xa7(gj7Var2.currentAccount, message3, xo6Var4, xo6Var5, false, true);
                long E02 = xa7.E0(xa7Var2.k);
                arrayList2 = (ArrayList) xo6Var3.f(E02);
                if (arrayList2 == null) {
                }
                arrayList2.add(xa7Var2);
                xo6Var3.k(E02, arrayList2);
            }
            i9 = i10 + 1;
        }
        int i11 = 0;
        while (true) {
            int size3 = gj7Var2.l2.dialogs.size();
            ebdVar2 = gj7Var2.l2;
            concurrentHashMap = gj7Var2.V;
            concurrentHashMap2 = gj7Var2.U;
            if (i11 >= size3) {
                break;
            }
            yxb yxbVar = ebdVar2.dialogs.get(i11);
            fj3.w(yxbVar);
            long j3 = yxbVar.id;
            if (j3 != 0) {
                if (yxbVar.last_message_date == 0 && (arrayList = (ArrayList) xo6Var3.f(j3)) != null) {
                    int i12 = TLObject.FLAG_31;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        xa7 xa7Var3 = (xa7) arrayList.get(i13);
                        if (xa7Var3 != null && (message = xa7Var3.k) != null && (i6 = message.date) > i12) {
                            i12 = i6;
                        }
                    }
                    if (i12 > Integer.MIN_VALUE) {
                        yxbVar.last_message_date = i12;
                    }
                }
                boolean x = fj3.x(yxbVar);
                long j4 = yxbVar.id;
                if (x) {
                    tub tubVar5 = (tub) xo6Var5.f(-j4);
                    if (tubVar5 == null || !tubVar5.left) {
                        gj7Var = this;
                        num = num2;
                        gj7Var.U0.put(-yxbVar.id, yxbVar.pts);
                    }
                } else {
                    gj7Var = this;
                    num = num2;
                    if (fj3.y(j4) && (tubVar = (tub) xo6Var5.f(-yxbVar.id)) != null && tubVar.migrated_to != null) {
                        i11++;
                        gj7Var2 = gj7Var;
                        num2 = num;
                    }
                }
                xo6Var2.k(yxbVar.id, yxbVar);
                Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                if (num3 == null) {
                    num3 = num;
                }
                concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num3.intValue(), yxbVar.read_inbox_max_id)));
                Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                if (num4 == null) {
                    num4 = num;
                }
                concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num4.intValue(), yxbVar.read_outbox_max_id)));
                i11++;
                gj7Var2 = gj7Var;
                num2 = num;
            }
            gj7Var = this;
            num = num2;
            i11++;
            gj7Var2 = gj7Var;
            num2 = num;
        }
        xt5.T(ebdVar2.messages);
        int i14 = 0;
        while (i14 < gj7Var2.l2.messages.size()) {
            TLRPC.Message message4 = gj7Var2.l2.messages.get(i14);
            ibc ibcVar = message4.action;
            if ((ibcVar instanceof wbc) && (qzcVar = (qzc) xo6Var4.f(ibcVar.user_id)) != null && qzcVar.bot) {
                message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                message4.flags |= 64;
            }
            ibc ibcVar2 = message4.action;
            if ((ibcVar2 instanceof ecc) || (ibcVar2 instanceof obc)) {
                i5 = size;
                xo6Var = xo6Var2;
                message4.unread = false;
                message4.media_unread = false;
            } else {
                ConcurrentHashMap concurrentHashMap3 = message4.out ? concurrentHashMap : concurrentHashMap2;
                Integer num5 = (Integer) concurrentHashMap3.get(Long.valueOf(message4.dialog_id));
                if (num5 == null) {
                    i5 = size;
                    xo6Var = xo6Var2;
                    num5 = Integer.valueOf(gj7Var2.getMessagesStorage().V(message4.dialog_id, message4.out));
                    concurrentHashMap3.put(Long.valueOf(message4.dialog_id), num5);
                } else {
                    i5 = size;
                    xo6Var = xo6Var2;
                }
                message4.unread = num5.intValue() < message4.id;
            }
            i14++;
            size = i5;
            xo6Var2 = xo6Var;
        }
        final int i15 = size;
        final xo6 xo6Var6 = xo6Var2;
        final xl7 messagesStorage = gj7Var2.getMessagesStorage();
        final ebd ebdVar3 = gj7Var2.l2;
        final TLRPC.Message message5 = message2;
        messagesStorage.a.b(new Runnable(ebdVar3, size2, i, i2, i3, i4, message5, i15, xo6Var6, xo6Var3) { // from class: gk7
            public final /* synthetic */ ebd b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int h;
            public final /* synthetic */ TLRPC.Message n;
            public final /* synthetic */ xo6 r;
            public final /* synthetic */ xo6 s;

            {
                this.r = xo6Var6;
                this.s = xo6Var3;
            }

            /* JADX WARN: Removed duplicated region for block: B:123:0x03c6  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x03cb  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SQLiteCursor sQLiteCursor;
                boolean z2;
                SQLiteDatabase sQLiteDatabase;
                long j5;
                long j6;
                long j7;
                long j8;
                long j9;
                long j10;
                ArrayList arrayList3;
                xl7 xl7Var = xl7.this;
                final ebd ebdVar4 = this.b;
                int i16 = this.c;
                int i17 = this.d;
                final int i18 = this.e;
                final int i19 = this.f;
                final int i20 = this.h;
                TLRPC.Message message6 = this.n;
                xo6 xo6Var7 = this.r;
                final xo6 xo6Var8 = this.s;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = ebdVar4.dialogs.size() - i16;
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    int i21 = i16;
                    while (i21 < ebdVar4.dialogs.size()) {
                        arrayList6.add(Long.valueOf(ebdVar4.dialogs.get(i21).id));
                        i21++;
                        xo6Var7 = xo6Var7;
                    }
                    final xo6 xo6Var9 = xo6Var7;
                    int i22 = 0;
                    SQLiteCursor queryFinalized = xl7Var.b.queryFinalized("SELECT did, pinned FROM dialogs WHERE 1", new Object[0]);
                    int i23 = 0;
                    while (queryFinalized.next()) {
                        try {
                            TLRPC.Message message7 = message6;
                            long longValue = queryFinalized.longValue(i22);
                            int i24 = i17;
                            int intValue = queryFinalized.intValue(1);
                            if (!fj3.B(longValue)) {
                                arrayList4.add(Long.valueOf(longValue));
                                if (intValue > 0) {
                                    i23 = Math.max(intValue, i23);
                                    longSparseIntArray.put(longValue, intValue);
                                    arrayList5.add(Long.valueOf(longValue));
                                }
                            }
                            message6 = message7;
                            i17 = i24;
                            i22 = 0;
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z2 = true;
                            try {
                                xl7Var.p(e, z2);
                                SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteDatabase = xl7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            sQLiteDatabase = xl7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    int i25 = i17;
                    TLRPC.Message message8 = message6;
                    Collections.sort(arrayList5, new gj4(longSparseIntArray, (byte) 2));
                    while (arrayList5.size() < size4) {
                        arrayList5.add(0, 0L);
                    }
                    queryFinalized.dispose();
                    String str = "(" + TextUtils.join(",", arrayList4) + ")";
                    xl7Var.b.beginTransaction();
                    xl7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM dialogs WHERE did IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM polls_v2 WHERE 1").stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM widget_state WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM widget_heights WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM media_v4 WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM messages_holes WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid IN " + str).stepThis().dispose();
                    xl7Var.b.commitTransaction();
                    int i26 = 0;
                    while (i26 < size4) {
                        yxb yxbVar2 = ebdVar4.dialogs.get(i16 + i26);
                        if (!(yxbVar2 instanceof iyb) || yxbVar2.pinned) {
                            int indexOf = arrayList5.indexOf(Long.valueOf(yxbVar2.id));
                            int indexOf2 = arrayList6.indexOf(Long.valueOf(yxbVar2.id));
                            if (indexOf == -1 || indexOf2 == -1) {
                                arrayList3 = arrayList6;
                            } else if (indexOf == indexOf2) {
                                arrayList3 = arrayList6;
                                int i27 = longSparseIntArray.get(yxbVar2.id, -1);
                                if (i27 != -1) {
                                    yxbVar2.pinnedNum = i27;
                                }
                            } else {
                                arrayList3 = arrayList6;
                                int i28 = longSparseIntArray.get(((Long) arrayList5.get(indexOf2)).longValue(), -1);
                                if (i28 != -1) {
                                    yxbVar2.pinnedNum = i28;
                                }
                            }
                            if (yxbVar2.pinnedNum == 0) {
                                yxbVar2.pinnedNum = (size4 - i26) + i23;
                            }
                        } else {
                            arrayList3 = arrayList6;
                        }
                        i26++;
                        arrayList6 = arrayList3;
                    }
                    xl7Var.j1(ebdVar4, 0);
                    xl7Var.G1(i25, i18, i19, i20);
                    int m = xl7Var.getUserConfig().m(0) + ebdVar4.dialogs.size();
                    int i29 = message8.id;
                    int i30 = message8.date;
                    cic cicVar2 = message8.peer_id;
                    long j11 = cicVar2.channel_id;
                    if (j11 != 0) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= ebdVar4.chats.size()) {
                                j10 = 0;
                                break;
                            }
                            tub tubVar6 = ebdVar4.chats.get(i31);
                            if (tubVar6.id == j11) {
                                j10 = tubVar6.access_hash;
                                break;
                            }
                            i31++;
                        }
                        j7 = j11;
                        j8 = j10;
                        j5 = 0;
                        j6 = 0;
                    } else {
                        long j12 = cicVar2.chat_id;
                        if (j12 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= ebdVar4.chats.size()) {
                                    j9 = 0;
                                    break;
                                }
                                tub tubVar7 = ebdVar4.chats.get(i32);
                                if (tubVar7.id == j12) {
                                    j9 = tubVar7.access_hash;
                                    break;
                                }
                                i32++;
                            }
                            j6 = j12;
                            j8 = j9;
                            j5 = 0;
                            j7 = 0;
                        } else {
                            long j13 = cicVar2.user_id;
                            if (j13 != 0) {
                                for (int i33 = 0; i33 < ebdVar4.users.size(); i33++) {
                                    qzc qzcVar3 = ebdVar4.users.get(i33);
                                    if (qzcVar3.id == j13) {
                                        j5 = j13;
                                        j8 = qzcVar3.access_hash;
                                        j6 = 0;
                                        j7 = 0;
                                        break;
                                    }
                                }
                                j5 = j13;
                                j6 = 0;
                            } else {
                                j5 = 0;
                                j6 = 0;
                            }
                            j7 = j6;
                            j8 = j7;
                        }
                    }
                    int i34 = 0;
                    while (i34 < 2) {
                        int i35 = i29;
                        int i36 = i30;
                        int i37 = i34;
                        xl7Var.getUserConfig().w(i37, i35, i36, j5, j6, j7, j8);
                        xl7Var.getUserConfig().y(i37, m);
                        i34 = i37 + 1;
                        i29 = i35;
                        i30 = i36;
                    }
                    xl7Var.getUserConfig().w = false;
                    xl7Var.getUserConfig().u(false);
                    final gj7 messagesController = xl7Var.getMessagesController();
                    messagesController.getClass();
                    Utilities.d.b(new Runnable() { // from class: nh7
                        @Override // java.lang.Runnable
                        public final void run() {
                            gj7 gj7Var3 = gj7.this;
                            gj7Var3.d2 = false;
                            gj7Var3.getMessagesStorage().O1(i18);
                            gj7Var3.getMessagesStorage().N1(i19);
                            gj7Var3.getMessagesStorage().P1(i20);
                            gj7Var3.Z0();
                            nm.h3(new t47(gj7Var3, ebdVar4, xo6Var9, xo6Var8, (byte) 7));
                        }
                    });
                    SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.commitTransaction();
                    }
                } catch (Exception e2) {
                    e = e2;
                    z2 = true;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
            }
        });
        gj7Var2.k2 = null;
        gj7Var2.l2 = null;
    }

    public final void H5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.L0.size(); i++) {
                ((ni7) this.L0.get(i)).p = false;
            }
        } else {
            if (!((ni7) this.L0.get(0)).d()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= this.L0.size()) {
                        break;
                    }
                    if (((ni7) this.L0.get(i2)).d()) {
                        this.L0.add(0, (ni7) this.L0.remove(i2));
                        break;
                    }
                    i2++;
                }
            }
            v3();
        }
        getMessagesStorage().D1();
        getNotificationCenter().k(yv7.P2, new Object[0]);
        S1().x.b();
    }

    public final void I(tub tubVar, qzc qzcVar, vi7 vi7Var) {
        TLRPC.ChatParticipant chatParticipant;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (tubVar.megagroup || pe2.T(tubVar)) {
            yqd yqdVar = new yqd();
            yqdVar.channel = j1(tubVar.id);
            yqdVar.participant = q1(qzcVar);
            getConnectionsManager().sendRequest(yqdVar, new wj5(vi7Var, (byte) 10));
            return;
        }
        vub P0 = P0(tubVar.id);
        if (P0 == null) {
            vi7Var.a(false, null, null);
            return;
        }
        lwb lwbVar = P0.participants;
        if (lwbVar != null && (arrayList = lwbVar.participants) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant != null && chatParticipant.user_id == qzcVar.id) {
                    break;
                }
            }
        }
        chatParticipant = null;
        boolean z = chatParticipant != null;
        lwb lwbVar2 = P0.participants;
        vi7Var.a(z, (lwbVar2 == null || lwbVar2.admin_id != qzcVar.id) ? null : lf2.m0(true), null);
    }

    public final ki1 I0() {
        ki1 ki1Var = this.n0;
        if (ki1Var != null) {
            return ki1Var;
        }
        synchronized (D5[this.currentAccount]) {
            ki1 ki1Var2 = this.n0;
            if (ki1Var2 != null) {
                return ki1Var2;
            }
            ki1 ki1Var3 = new ki1(this.currentAccount);
            this.n0 = ki1Var3;
            return ki1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wlc wlcVar = (wlc) arrayList.get(i);
            Set set = this.Q3;
            if ((set == null || !set.contains(wlcVar.reason)) && !"sensitive".equals(wlcVar.reason)) {
                if (!"all".equals(wlcVar.platform)) {
                    if ("android".equals(wlcVar.platform) || "android-ios".equals(wlcVar.platform) || "ios-android".equals(wlcVar.platform)) {
                        a.t();
                        if (!y21.a()) {
                        }
                    }
                    if (!"android-all".equals(wlcVar.platform)) {
                    }
                }
                return wlcVar.text;
            }
        }
        return null;
    }

    public final boolean I2(long j) {
        return j > 0 ? U2(c2(j)) : q2(O0(Long.valueOf(-j)));
    }

    public final void I3(ni7 ni7Var, ArrayList arrayList) {
        if (!this.S || ni7Var == null || ni7Var.d() || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(50, arrayList.size());
        long j = 1;
        for (int i = 0; i < min; i++) {
            j = (j * 31) + ((yxb) arrayList.get(i)).id;
        }
        int i2 = ni7Var.a;
        SparseArray sparseArray = this.T;
        Long l = (Long) sparseArray.get(i2);
        if (l == null || l.longValue() != j) {
            sparseArray.put(ni7Var.a, Long.valueOf(j));
            ArrayList arrayList2 = new ArrayList(min);
            for (int i3 = 0; i3 < min; i3++) {
                yxb yxbVar = (yxb) arrayList.get(i3);
                arrayList2.add(new Pair(Long.valueOf(yxbVar.id), Integer.valueOf(yxbVar.last_message_date)));
            }
            xl7 messagesStorage = getMessagesStorage();
            int i4 = ni7Var.a;
            messagesStorage.getClass();
            if (arrayList2.isEmpty()) {
                return;
            }
            messagesStorage.a.b(new dk7(messagesStorage, i4, arrayList2, (byte) 3));
        }
    }

    public final boolean I4(long j) {
        if (j == 0 || !nm.S1()) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
            return true;
        }
        if (!w2((yxb) this.W.f(j))) {
            return false;
        }
        hashMap.put(Long.valueOf(j), 1);
        return true;
    }

    public final void I5() {
        Iterator it;
        Iterator it2;
        String a0;
        String a02;
        String str;
        int i;
        String a03;
        int i2;
        int i3;
        String a04;
        xo6 xo6Var = new xo6();
        xo6 xo6Var2 = new xo6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (!it3.hasNext()) {
                this.h0 = xo6Var.m();
                nm.h3(new bi7(this, xo6Var, xo6Var2, (byte) 1));
                return;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Long l = (Long) entry.getKey();
            boolean B = fj3.B(l.longValue());
            Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                Integer num = (Integer) entry2.getKey();
                ArrayList arrayList = (ArrayList) entry2.getValue();
                xo6 xo6Var3 = new xo6();
                xo6 xo6Var4 = new xo6();
                xo6Var.k(l.longValue(), xo6Var3);
                xo6Var2.k(l.longValue(), xo6Var4);
                if (l.longValue() > 0 || B || arrayList.size() == i4) {
                    it = it3;
                    it2 = it4;
                    yi7 yi7Var = (yi7) arrayList.get(0);
                    qzc b2 = b2(Long.valueOf(yi7Var.b));
                    if (b2 == null) {
                        it3 = it;
                        it4 = it2;
                        i4 = 1;
                    } else {
                        boolean z = l.longValue() < 0 && !B;
                        tnc tncVar = yi7Var.c;
                        if (tncVar instanceof coc) {
                            str = z ? ki6.a0("IsRecordingAudio", null, 2131748741, d2(b2)) : ki6.M0(2131745915, null);
                            i = 1;
                        } else {
                            if (tncVar instanceof doc) {
                                str = z ? ki6.a0("IsRecordingRound", null, 2131748740, d2(b2)) : ki6.M0(2131745914, null);
                            } else if (tncVar instanceof moc) {
                                str = z ? ki6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : ki6.M0(2131745131, null);
                            } else {
                                if (tncVar instanceof joc) {
                                    a03 = z ? ki6.a0("IsSendingAudio", null, 2131748736, d2(b2)) : ki6.M0(2131745138, null);
                                } else if (tncVar instanceof noc) {
                                    a03 = z ? ki6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : ki6.M0(2131745131, null);
                                } else if (tncVar instanceof eoc) {
                                    a03 = z ? ki6.a0("IsRecordingVideo", null, 2131748739, d2(b2)) : ki6.M0(2131745911, null);
                                } else if (tncVar instanceof koc) {
                                    a03 = z ? ki6.a0("IsSendingFile", null, 2131748735, d2(b2)) : ki6.M0(2131745137, null);
                                } else if (tncVar instanceof loc) {
                                    a03 = z ? ki6.a0("IsSendingPhoto", null, 2131748733, d2(b2)) : ki6.M0(2131745134, null);
                                } else if (tncVar instanceof znc) {
                                    i = 3;
                                    str = z ? ki6.a0("IsSendingGame", null, 2131748734, d2(b2)) : ki6.M0(2131745136, null);
                                } else {
                                    if (tncVar instanceof aoc) {
                                        a0 = z ? ki6.a0("IsSelectingLocation", null, 2131748737, d2(b2)) : ki6.M0(2131745202, null);
                                    } else if (tncVar instanceof vnc) {
                                        a0 = z ? ki6.a0("IsSelectingContact", null, 2131748738, d2(b2)) : ki6.M0(2131745203, null);
                                    } else {
                                        if (tncVar instanceof ync) {
                                            String str2 = ((ync) tncVar).emoticon;
                                            a02 = z ? ki6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b2), str2) : ki6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                        } else if (tncVar instanceof wnc) {
                                            a02 = z ? ki6.a0("IsChoosingSticker", null, 2131748743, d2(b2)) : ki6.M0(2131752029, null);
                                        } else {
                                            a0 = z ? ki6.a0("IsTypingGroup", null, 2131748730, d2(b2)) : ki6.M0(2131743367, null);
                                        }
                                        str = a02;
                                        i = 5;
                                    }
                                    str = a0;
                                    i = 0;
                                }
                                str = a03;
                                i = 2;
                            }
                            i = 4;
                        }
                        i2 = i;
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        if (i5 >= size) {
                            it = it3;
                            it2 = it4;
                            i3 = i6;
                            break;
                        }
                        Object obj = arrayList.get(i5);
                        i5++;
                        it = it3;
                        it2 = it4;
                        qzc b22 = b2(Long.valueOf(((yi7) obj).b));
                        if (b22 != null) {
                            if (sb.length() != 0) {
                                sb.append(", ");
                            }
                            sb.append(d2(b22));
                            i6++;
                        }
                        i3 = i6;
                        if (i3 == 2) {
                            break;
                        }
                        i6 = i3;
                        it3 = it;
                        it4 = it2;
                    }
                    if (sb.length() != 0) {
                        if (i3 == 1) {
                            a04 = ki6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                        } else if (arrayList.size() > 2) {
                            try {
                                a04 = String.format(ki6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                            } catch (Exception unused) {
                                a04 = "LOC_ERR: AndMoreTypingGroup";
                            }
                        } else {
                            a04 = ki6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                        }
                        str = a04;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        str = null;
                    }
                }
                if (str != null) {
                    Paint paint = aje.D0;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setTypeface(nm.o());
                        paint.setTextSize(nm.M(14.0f));
                    }
                    xo6Var3.k(num.intValue(), nz3.m(str, paint.getFontMetricsInt(), false, null, 0));
                    xo6Var4.k(num.intValue(), Integer.valueOf(i2));
                }
                it3 = it;
                it4 = it2;
                i4 = 1;
            }
        }
    }

    public final void J(yxb yxbVar, p5c p5cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (fj3.B(yxbVar.id)) {
            return;
        }
        long j2 = yxbVar.id;
        xo6 xo6Var = this.Z0;
        if (xo6Var.h(j2) < 0) {
            vyd vydVar = new vyd();
            if (p5cVar == null) {
                p5cVar = n1(yxbVar.id);
            }
            vydVar.peer = p5cVar;
            vydVar.limit = 1;
            xo6Var.k(yxbVar.id, Boolean.TRUE);
            if (y21.a) {
                vs8.r(yxbVar.id, new StringBuilder("checkLastDialogMessage for "));
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(vydVar.peer.getObjectSize() + 60);
                } catch (Exception e) {
                    nativeByteBuffer = null;
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(14);
                    nativeByteBuffer.writeInt64(yxbVar.id);
                    nativeByteBuffer.writeInt32(yxbVar.top_message);
                    nativeByteBuffer.writeInt32(yxbVar.read_inbox_max_id);
                    nativeByteBuffer.writeInt32(yxbVar.read_outbox_max_id);
                    nativeByteBuffer.writeInt32(yxbVar.unread_count);
                    nativeByteBuffer.writeInt32(yxbVar.last_message_date);
                    nativeByteBuffer.writeInt32(yxbVar.pts);
                    nativeByteBuffer.writeInt32(yxbVar.flags);
                    nativeByteBuffer.writeBool(yxbVar.pinned);
                    nativeByteBuffer.writeInt32(yxbVar.pinnedNum);
                    nativeByteBuffer.writeInt32(yxbVar.unread_mentions_count);
                    nativeByteBuffer.writeBool(yxbVar.unread_mark);
                    nativeByteBuffer.writeInt32(yxbVar.folder_id);
                    vydVar.peer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    tg4.g(exc, true);
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(vydVar, new xe7((Object) this, (Object) yxbVar, j, (byte) 13));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(vydVar, new xe7((Object) this, (Object) yxbVar, j, (byte) 13));
        }
    }

    public final int J0() {
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        return (p ? ssVar.x1 : ssVar.w1).f();
    }

    public final s1a J1() {
        s1a s1aVar = this.k0;
        if (s1aVar != null) {
            return s1aVar;
        }
        synchronized (D5[this.currentAccount]) {
            s1a s1aVar2 = this.k0;
            if (s1aVar2 != null) {
                return s1aVar2;
            }
            s1a s1aVar3 = new s1a(this.currentAccount);
            this.k0 = s1aVar3;
            return s1aVar3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J4(xa7 xa7Var) {
        if (xa7Var == null) {
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        long E0 = xa7.E0(xa7Var.k);
        int T0 = xa7Var.T0();
        messagesStorage.getClass();
        xo6 xo6Var = new xo6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        xo6Var.k(E0, arrayList);
        Object[] objArr = 0;
        messagesStorage.K(new eg7((Object) messagesStorage, (Object) xo6Var, false, (byte) 2));
        wtd wtdVar = new wtd();
        wtdVar.peer = n1(xa7.E0(xa7Var.k));
        TLRPC.Message message = xa7Var.k;
        wtdVar.receiver_id = s1(message != null ? message.ephemeralReceiverBotId : 0L);
        wtdVar.id = xa7Var.T0();
        getConnectionsManager().sendRequestTyped(wtdVar, new lr0(objArr == true ? 1 : 0));
    }

    public final boolean J5(ArrayList arrayList, long j) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.b0;
        if (j > 0) {
            if (((ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j))) != null) {
                concurrentHashMap.remove(Long.valueOf(j));
                return true;
            }
        } else if (j < 0) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xa7 xa7Var = (xa7) obj;
                if (xa7Var.C3() && !arrayList2.contains(Long.valueOf(xa7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(xa7Var.k.from_id.user_id));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j));
            if (concurrentHashMap2 != null) {
                ArrayList arrayList3 = null;
                z = false;
                for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    ArrayList arrayList4 = (ArrayList) entry.getValue();
                    int i2 = 0;
                    while (i2 < arrayList4.size()) {
                        if (arrayList2.contains(Long.valueOf(((yi7) arrayList4.get(i2)).b))) {
                            arrayList4.remove(i2);
                            i2--;
                            if (arrayList4.isEmpty()) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(num);
                            }
                            z = true;
                        }
                        i2++;
                    }
                }
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        concurrentHashMap2.remove(arrayList3.get(i3));
                    }
                    if (concurrentHashMap2.isEmpty()) {
                        concurrentHashMap.remove(Long.valueOf(j));
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final void K(boolean z) {
        l01 l01Var;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((l01Var = this.K3) == null || l01Var.k() || z)) {
                this.Z4 = true;
                zud zudVar = new zud();
                l01 l01Var2 = this.K3;
                zudVar.hash = l01Var2 != null ? l01Var2.c : 0;
                if (l01Var2 != null && l01Var2.k()) {
                    zudVar.hash = 0;
                }
                getConnectionsManager().sendRequest(zudVar, new ld7(this, (byte) 20));
            }
            if (this.a5) {
                return;
            }
            l01 l01Var3 = this.L3;
            if (l01Var3 == null || l01Var3.k() || z) {
                this.a5 = true;
                avd avdVar = new avd();
                l01 l01Var4 = this.L3;
                avdVar.hash = l01Var4 != null ? l01Var4.c : 0;
                if (l01Var4 != null && l01Var4.k()) {
                    avdVar.hash = 0;
                }
                getConnectionsManager().sendRequest(avdVar, new ld7(this, (byte) 21));
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final aj7 K1() {
        aj7 aj7Var = this.r5;
        if (aj7Var != null) {
            return aj7Var;
        }
        aj7 aj7Var2 = new aj7(this.currentAccount);
        this.r5 = aj7Var2;
        return aj7Var2;
    }

    public final boolean K2(long j, boolean z) {
        yxb yxbVar = this.v2;
        if (yxbVar == null || yxbVar.id != j) {
            return false;
        }
        return !z || this.w2;
    }

    public final boolean K3() {
        String str = (String) this.r4.t0.g;
        if (str == null) {
            return false;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                }
            } else if (str.equals("premium")) {
                return getUserConfig().p();
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final boolean K4() {
        String str = (String) this.r4.r0.g;
        int hashCode = str.hashCode();
        if (hashCode == -1609594047) {
            return str.equals("enabled");
        }
        if (hashCode == -318452137) {
            if (str.equals("premium")) {
                return getUserConfig().p();
            }
            return false;
        }
        if (hashCode != 270940796) {
            return false;
        }
        str.equals("disabled");
        return false;
    }

    public final void K5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        O0(Long.valueOf(j));
        xo6 xo6Var = (xo6) this.v1.f(j);
        if (xo6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) xo6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        vub P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                chatParticipant.setRank(j2, str2);
                if (chatParticipant.user_id == j2) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        chatParticipant.rank = str2;
                    }
                }
            }
        }
        yv7.f(this.currentAccount).k(2, 0);
        yv7.f(this.currentAccount).k(yv7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        xl7 b0 = xl7.b0(this.currentAccount);
        b0.a.b(new vj7(b0, -j, j2, str2, (byte) 0));
    }

    public final void L(boolean z) {
        String str;
        boolean z2 = false;
        if (z && this.s2) {
            this.s2 = false;
        }
        if ((z || this.r2 <= getConnectionsManager().getCurrentTime()) && !this.s2) {
            if (this.t2 != 0) {
                getConnectionsManager().cancelRequest(this.t2, true);
                this.t2 = 0;
            }
            SharedPreferences g1 = g1();
            g1.getBoolean("proxy_enabled", false);
            String string = g1.getString("proxy_ip", "");
            String string2 = g1.getString("proxy_secret", "");
            if (this.x2 != 0 && this.y2 == 0 && (str = this.B2) != null) {
                if (!str.equals(string + string2)) {
                    z2 = true;
                }
            }
            int i = this.u2 + 1;
            this.u2 = i;
            this.s2 = true;
            this.t2 = getConnectionsManager().sendRequest(new hkd((byte) 26), new vi((Object) this, i, (Object) string, (Object) string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                nm.h3(new yg7(this, (byte) 19));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(final long j, final int i, long j2, h2c h2cVar) {
        int i2;
        int i3;
        h2c h2cVar2;
        NativeByteBuffer nativeByteBuffer;
        final long j3 = j2;
        if (eta.n(this.currentAccount).a || ((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue()) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        byte b = 2;
        byte b2 = 3;
        if (i != 1) {
            int i4 = longSparseIntArray.get(j);
            if (i4 == 0) {
                i4 = getMessagesStorage().P(j);
                if (i4 != 0) {
                    this.U0.put(j, i4);
                } else if (i == 2 || i == 3) {
                    nm.h3(new fh7(this, j, b2));
                    return;
                }
            }
            if (i4 == 0) {
                nm.h3(new fh7(this, j, (byte) 4));
                return;
            } else {
                i2 = 100;
                i3 = i4;
            }
        } else if (longSparseIntArray.get(j) != 0) {
            nm.h3(new fh7(this, j, b));
            return;
        } else {
            i3 = 1;
            i2 = 1;
        }
        if (h2cVar == null) {
            tub O0 = O0(Long.valueOf(j));
            if (O0 == null && (O0 = getMessagesStorage().R(j)) != null) {
                h4(O0, true);
            }
            h2cVar2 = k1(O0);
        } else {
            h2cVar2 = h2cVar;
        }
        if (h2cVar2.access_hash == 0) {
            if (j3 != 0) {
                getMessagesStorage().v1(j3);
            }
            nm.h3(new fh7(this, j, (byte) 5));
            return;
        }
        if (j3 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(h2cVar2.getObjectSize() + 16);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(25);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                h2cVar2.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tg4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                this.V0.k(j, Boolean.TRUE);
                ebe ebeVar = new ebe();
                ebeVar.channel = h2cVar2;
                ebeVar.filter = new mub();
                ebeVar.pts = i3;
                ebeVar.limit = i2;
                ebeVar.force = i != 3;
                if (y21.a) {
                }
                getConnectionsManager().sendRequest(ebeVar, new RequestDelegate() { // from class: ai7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        tub tubVar;
                        gj7 gj7Var = gj7.this;
                        long j4 = j;
                        long j5 = j3;
                        if (tLObject == null) {
                            if (tL_error != null) {
                                nm.h3(new kf7(gj7Var, tL_error, j4, (byte) 0));
                                gj7Var.V0.e(j4);
                                if (j5 != 0) {
                                    gj7Var.getMessagesStorage().v1(j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        bid bidVar = (bid) tLObject;
                        xo6 xo6Var = new xo6();
                        int i5 = 0;
                        for (int i6 = 0; i6 < bidVar.users.size(); i6++) {
                            qzc qzcVar = bidVar.users.get(i6);
                            xo6Var.k(qzcVar.id, qzcVar);
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= bidVar.chats.size()) {
                                tubVar = null;
                                break;
                            }
                            tubVar = bidVar.chats.get(i7);
                            if (tubVar.id == j4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        tub tubVar2 = tubVar;
                        ArrayList arrayList = new ArrayList();
                        if (!bidVar.other_updates.isEmpty()) {
                            while (i5 < bidVar.other_updates.size()) {
                                zsc zscVar = bidVar.other_updates.get(i5);
                                if (zscVar instanceof uvc) {
                                    arrayList.add((uvc) zscVar);
                                    bidVar.other_updates.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                        }
                        gj7Var.getMessagesStorage().r1(bidVar.users, bidVar.chats, true, true);
                        nm.h3(new d77(gj7Var, bidVar, (byte) 14));
                        gj7Var.getMessagesStorage().a.b(new ce7(gj7Var, arrayList, j4, bidVar, tubVar2, xo6Var, i, j5));
                    }
                });
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        }
        this.V0.k(j, Boolean.TRUE);
        ebe ebeVar2 = new ebe();
        ebeVar2.channel = h2cVar2;
        ebeVar2.filter = new mub();
        ebeVar2.pts = i3;
        ebeVar2.limit = i2;
        ebeVar2.force = i != 3;
        if (y21.a) {
            tg4.b("start getChannelDifference with pts = " + i3 + " channelId = " + j);
        }
        getConnectionsManager().sendRequest(ebeVar2, new RequestDelegate() { // from class: ai7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                tub tubVar;
                gj7 gj7Var = gj7.this;
                long j4 = j;
                long j5 = j3;
                if (tLObject == null) {
                    if (tL_error != null) {
                        nm.h3(new kf7(gj7Var, tL_error, j4, (byte) 0));
                        gj7Var.V0.e(j4);
                        if (j5 != 0) {
                            gj7Var.getMessagesStorage().v1(j5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                bid bidVar = (bid) tLObject;
                xo6 xo6Var = new xo6();
                int i5 = 0;
                for (int i6 = 0; i6 < bidVar.users.size(); i6++) {
                    qzc qzcVar = bidVar.users.get(i6);
                    xo6Var.k(qzcVar.id, qzcVar);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= bidVar.chats.size()) {
                        tubVar = null;
                        break;
                    }
                    tubVar = bidVar.chats.get(i7);
                    if (tubVar.id == j4) {
                        break;
                    } else {
                        i7++;
                    }
                }
                tub tubVar2 = tubVar;
                ArrayList arrayList = new ArrayList();
                if (!bidVar.other_updates.isEmpty()) {
                    while (i5 < bidVar.other_updates.size()) {
                        zsc zscVar = bidVar.other_updates.get(i5);
                        if (zscVar instanceof uvc) {
                            arrayList.add((uvc) zscVar);
                            bidVar.other_updates.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                }
                gj7Var.getMessagesStorage().r1(bidVar.users, bidVar.chats, true, true);
                nm.h3(new d77(gj7Var, bidVar, (byte) 14));
                gj7Var.getMessagesStorage().a.b(new ce7(gj7Var, arrayList, j4, bidVar, tubVar2, xo6Var, i, j5));
            }
        });
    }

    public final pdd L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            xo6 xo6Var = this.Y4;
            if (xo6Var == null) {
                return null;
            }
            return (pdd) xo6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new fh7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        return bool != null && bool.booleanValue() == z;
    }

    public final boolean L3() {
        return getUserConfig().p() || this.r4.u0.f;
    }

    public final void L4(Object obj, TLRPC.Document document) {
        if (obj != null) {
            byte b = 0;
            if (xa7.F3(document, false)) {
                l2e l2eVar = new l2e();
                i3c i3cVar = new i3c(b);
                l2eVar.id = i3cVar;
                i3cVar.id = document.id;
                i3cVar.access_hash = document.access_hash;
                byte[] bArr = document.file_reference;
                i3cVar.file_reference = bArr;
                if (bArr == null) {
                    i3cVar.file_reference = new byte[0];
                }
                l2eVar.unsave = false;
                getConnectionsManager().sendRequest(l2eVar, new me5(this, obj, l2eVar, (byte) 18));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
    
        throw new java.lang.NumberFormatException("Too large for unsigned long: ".concat(r12.toString()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0143, code lost:
    
        throw new java.lang.NumberFormatException("Too large for unsigned long: ".concat(r4.toString()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L5(long j) {
        long j2;
        int i;
        int i2;
        String str;
        xo6 xo6Var = this.Y4;
        if (xo6Var == null) {
            return;
        }
        pdd pddVar = (pdd) xo6Var.f(j);
        long j3 = 0;
        if (pddVar == null) {
            if (j == 0) {
                return;
            }
            xo6 xo6Var2 = this.Y4;
            pdd pddVar2 = new pdd();
            xo6Var2.k(j, pddVar2);
            pddVar = pddVar2;
        }
        Collections.sort(pddVar.tags, new uf6(this, (byte) 22));
        int i3 = 0;
        long j4 = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 1;
            if (i4 >= pddVar.tags.size()) {
                pddVar.hash = j4;
                O4(j, pddVar);
                getNotificationCenter().k(yv7.n3, Long.valueOf(j));
                return;
            }
            cmc cmcVar = pddVar.tags.get(i4);
            if (cmcVar.count <= 0) {
                j2 = j3;
                i = i4;
            } else {
                TLRPC.Reaction reaction = cmcVar.reaction;
                j2 = j3;
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    String substring = Utilities.a(((TLRPC.TL_reactionEmoji) reaction).emoticon).substring(i3, 16);
                    int length = substring.length();
                    if (length == 0) {
                        throw new NumberFormatException("empty string");
                    }
                    int i6 = (substring.charAt(i3) != '+' || length <= 1) ? i3 : 1;
                    i = i4;
                    long j5 = j2;
                    while (true) {
                        i2 = i5;
                        if (i6 >= length) {
                            j4 = sy6.s(j4, j5);
                            break;
                        }
                        int digit = Character.digit(substring.charAt(i6), 16);
                        if (digit == -1) {
                            throw new NumberFormatException(substring.toString());
                        }
                        if (j5 < j2 || j5 > 1152921504606846975L || (j5 == 1152921504606846975L && digit > 15)) {
                            break loop0;
                        }
                        j5 = (j5 << 4) + digit;
                        i6++;
                        i5 = i2;
                    }
                } else {
                    i = i4;
                    i2 = 1;
                    if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                        j4 = sy6.s(j4, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                    }
                }
                if (j == j2 && (cmcVar.flags & 1) != 0 && (str = cmcVar.title) != null) {
                    String substring2 = Utilities.a(str).substring(0, 16);
                    int length2 = substring2.length();
                    if (length2 == 0) {
                        throw new NumberFormatException("empty string");
                    }
                    long j6 = j2;
                    for (int i7 = (substring2.charAt(0) != '+' || length2 <= i2) ? 0 : 1; i7 < length2; i7++) {
                        int digit2 = Character.digit(substring2.charAt(i7), 16);
                        if (digit2 == -1) {
                            throw new NumberFormatException(substring2.toString());
                        }
                        if (j6 < j2 || j6 > 1152921504606846975L || (j6 == 1152921504606846975L && digit2 > 15)) {
                            break loop0;
                        }
                        j6 = (j6 << 4) + digit2;
                    }
                    j4 = sy6.s(j4, j6);
                }
                j4 = sy6.s(j4, cmcVar.count);
            }
            i4 = i + 1;
            j3 = j2;
            i3 = 0;
        }
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(tub tubVar, qzc qzcVar, d8f d8fVar) {
        if (tubVar == null) {
            d8fVar.a(null);
            return;
        }
        yqd yqdVar = new yqd();
        yqdVar.channel = j1(tubVar.id);
        yqdVar.participant = q1(qzcVar);
        getConnectionsManager().sendRequest(yqdVar, new hi1(d8fVar, (byte) 1));
    }

    public final void M1() {
        L1(0L, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (y21.a() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M2(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                wlc wlcVar = (wlc) arrayList.get(i);
                Set set = this.Q3;
                if (set == null || !set.contains(wlcVar.reason)) {
                    if (!"all".equals(wlcVar.platform)) {
                        if ("android".equals(wlcVar.platform) || "android-ios".equals(wlcVar.platform) || "ios-android".equals(wlcVar.platform)) {
                            a.t();
                        }
                        if (!"android-all".equals(wlcVar.platform)) {
                            continue;
                        }
                    }
                    if ("sensitive".equals(wlcVar.reason)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M3(ni7 ni7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == ni7Var) {
                o5(null);
                getNotificationCenter().k(yv7.r, Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M4(long j, kic kicVar) {
        if (kicVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (kicVar.business_bot_id != 0) {
            edit.putLong(ss6.n(j, "dialog_botid"), kicVar.business_bot_id);
            edit.putString("dialog_boturl" + j, kicVar.business_bot_manage_url);
            edit.putInt("dialog_botflags" + j, (kicVar.business_bot_paused ? 1 : 0) + (kicVar.business_bot_can_reply ? 2 : 0));
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(ss6.n(j, "dialog_bar_paying_"), kicVar.charge_paid_message_stars);
        Object[] objArr = kicVar.spam && j > 0 && !v2(j);
        boolean k4 = k4(edit, j, kicVar.spam);
        int i = yv7.S0;
        int i2 = yv7.r;
        if (objArr == false) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (k4) {
                    getNotificationCenter().k(i2, new Object[0]);
                }
                getNotificationCenter().k(i, Long.valueOf(j));
                return;
            }
        }
        boolean z = kicVar.flags == 0;
        if (y21.a) {
            StringBuilder o = vs8.o(j, "peer settings loaded for ", " add = ");
            o.append(kicVar.add_contact);
            o.append(" block = ");
            o.append(kicVar.block_contact);
            o.append(" spam = ");
            o.append(kicVar.report_spam);
            o.append(" share = ");
            o.append(kicVar.share_contact);
            o.append(" geo = ");
            o.append(kicVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(kicVar.geo_distance);
            o.append(" invite = ");
            o.append(kicVar.invite_members);
            tg4.b(o.toString());
        }
        edit.putInt(ss6.n(j, "dialog_bar_vis3"), z ? 1 : 2);
        edit.putBoolean("dialog_bar_share" + j, kicVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, kicVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, kicVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, kicVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, kicVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, kicVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, kicVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, kicVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, kicVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, kicVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, kicVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((kicVar.flags & 64) != 0) {
                edit.putInt(ss6.n(j, "dialog_bar_distance"), kicVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            kicVar.business_bot_id = 1271266957L;
            kicVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, kicVar);
        if (k4) {
            getNotificationCenter().k(i2, new Object[0]);
        }
        getNotificationCenter().k(i, Long.valueOf(j));
    }

    public final void M5(HashSet hashSet) {
        L5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            L5(((Long) it.next()).longValue());
        }
    }

    public final void N(final long j, final long j2, final SparseBooleanArray sparseBooleanArray, final boolean z) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.b(new Runnable() { // from class: kd7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0197  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x025f  */
            /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0256  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SparseBooleanArray sparseBooleanArray2;
                gj7 gj7Var;
                int i;
                final long j3;
                long j4;
                int i2;
                final gj7 gj7Var2;
                long j5;
                int i3;
                int i4;
                SparseBooleanArray sparseBooleanArray3;
                SQLiteCursor queryFinalized;
                final ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                while (true) {
                    sparseBooleanArray2 = sparseBooleanArray;
                    if (i5 >= sparseBooleanArray2.size()) {
                        break;
                    }
                    int keyAt = sparseBooleanArray2.keyAt(i5);
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(keyAt);
                    i5++;
                }
                SparseBooleanArray sparseBooleanArray4 = new SparseBooleanArray();
                final long j6 = j2;
                gj7 gj7Var3 = gj7.this;
                String str5 = str3;
                final long j7 = j;
                String str6 = str4;
                try {
                    if (j6 == 0) {
                        try {
                            SQLiteDatabase sQLiteDatabase = gj7Var3.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            gj7Var = gj7Var3;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id, state FROM " + str5 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7, new Object[0]);
                            i = 0;
                        } catch (SQLiteException e) {
                            e = e;
                            gj7Var = gj7Var3;
                            i = 0;
                            e.printStackTrace();
                            int i6 = i;
                            int i7 = i6;
                            int i8 = i7;
                            SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                            while (i < sparseBooleanArray2.size()) {
                            }
                            int i9 = i6;
                            if (z) {
                            }
                            if (z2) {
                            }
                        }
                    } else {
                        gj7Var = gj7Var3;
                        SQLiteDatabase sQLiteDatabase2 = gj7Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        i = 0;
                        try {
                            queryFinalized = sQLiteDatabase2.queryFinalized("SELECT message_id, state FROM " + str6 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7 + " AND topic_id = " + j6, new Object[0]);
                        } catch (SQLiteException e2) {
                            e = e2;
                            e.printStackTrace();
                            int i62 = i;
                            int i72 = i62;
                            int i82 = i72;
                            SparseBooleanArray sparseBooleanArray52 = sparseBooleanArray4;
                            while (i < sparseBooleanArray2.size()) {
                            }
                            int i92 = i62;
                            if (z) {
                            }
                            if (z2) {
                            }
                        }
                    }
                    while (queryFinalized.next()) {
                        sparseBooleanArray4.put(queryFinalized.intValue(i), queryFinalized.intValue(1) == 1 ? 1 : i);
                    }
                    queryFinalized.dispose();
                } catch (SQLiteException e3) {
                    e = e3;
                }
                int i622 = i;
                int i722 = i622;
                int i822 = i722;
                SparseBooleanArray sparseBooleanArray522 = sparseBooleanArray4;
                while (i < sparseBooleanArray2.size()) {
                    int keyAt2 = sparseBooleanArray2.keyAt(i);
                    boolean valueAt = sparseBooleanArray2.valueAt(i);
                    if (sparseBooleanArray522.indexOfKey(keyAt2) >= 0) {
                        i3 = i622;
                        if (sparseBooleanArray522.get(keyAt2) != valueAt) {
                            i822 += valueAt ? 1 : -1;
                            i722 = 1;
                        }
                    } else {
                        i3 = 1;
                    }
                    if (valueAt) {
                        arrayList.add(Integer.valueOf(keyAt2));
                    }
                    if (j6 == 0) {
                        i4 = i;
                        try {
                            SQLiteDatabase sQLiteDatabase3 = gj7Var.getMessagesStorage().b;
                            Locale locale3 = Locale.US;
                            sparseBooleanArray3 = sparseBooleanArray522;
                            try {
                                SQLitePreparedStatement executeFast = sQLiteDatabase3.executeFast("REPLACE INTO " + str5 + " VALUES(?, ?, ?)");
                                executeFast.requery();
                                executeFast.bindInteger(1, keyAt2);
                                executeFast.bindInteger(2, valueAt ? 1 : 0);
                                executeFast.bindLong(3, j7);
                                executeFast.step();
                                executeFast.dispose();
                            } catch (SQLiteException e4) {
                                e = e4;
                                e.printStackTrace();
                                i = i4 + 1;
                                i622 = i3;
                                sparseBooleanArray522 = sparseBooleanArray3;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                            sparseBooleanArray3 = sparseBooleanArray522;
                        }
                    } else {
                        i4 = i;
                        sparseBooleanArray3 = sparseBooleanArray522;
                        SQLiteDatabase sQLiteDatabase4 = gj7Var.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase4.executeFast("REPLACE INTO " + str6 + " VALUES(?, ?, ?, ?)");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, keyAt2);
                        executeFast2.bindInteger(2, valueAt ? 1 : 0);
                        executeFast2.bindLong(3, j7);
                        executeFast2.bindLong(4, j6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    i = i4 + 1;
                    i622 = i3;
                    sparseBooleanArray522 = sparseBooleanArray3;
                }
                int i922 = i622;
                if (z) {
                    if (i922 == 0) {
                        j3 = j6;
                        j5 = j7;
                        gj7Var2 = gj7Var;
                        if (i722 != 0) {
                            i2 = i822;
                            gf7 gf7Var = new gf7(gj7Var2, j3, j5, i2, arrayList, (byte) 1);
                            arrayList = arrayList;
                            j4 = j5;
                            nm.h3(gf7Var);
                        }
                    } else if (j6 == 0) {
                        izd izdVar = new izd();
                        e3c e3cVar = new e3c();
                        gj7Var2 = gj7Var;
                        e3cVar.peer = gj7Var2.n1(j7);
                        izdVar.peers.add(e3cVar);
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(gj7Var2.currentAccount);
                        final byte b = 3;
                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: ff7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b) {
                                    case 0:
                                        if (tLObject != null) {
                                            vcd vcdVar = (vcd) tLObject;
                                            nm.h3(new gf7(gj7Var2, j7, vcdVar.dialogs.size() != 0 ? vcdVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            nm.h3(new wd7(gj7Var2, j7, j6, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            acd acdVar = (acd) tLObject;
                                            nm.h3(new gf7(gj7Var2, j7, j6, acdVar.topics.size() != 0 ? acdVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            vcd vcdVar2 = (vcd) tLObject;
                                            nm.h3(new gf7(gj7Var2, j7, vcdVar2.dialogs.size() != 0 ? vcdVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            idd iddVar = (idd) tLObject;
                                            nm.h3(new gf7(gj7Var2, j7, j6, iddVar.dialogs.size() != 0 ? iddVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            acd acdVar2 = (acd) tLObject;
                                            nm.h3(new gf7(gj7Var2, j7, j6, acdVar2.topics.size() != 0 ? acdVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        arrayList = arrayList;
                        j5 = j7;
                        j3 = j6;
                        connectionsManager.sendRequest(izdVar, requestDelegate);
                    } else {
                        gj7Var2 = gj7Var;
                        if (gj7Var2.F2(j7)) {
                            wzd wzdVar = new wzd();
                            wzdVar.ids.add(gj7Var2.n1(j6));
                            wzdVar.parent_peer = gj7Var2.n1(j7);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(gj7Var2.currentAccount);
                            final byte b2 = 4;
                            RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: ff7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b2) {
                                        case 0:
                                            if (tLObject != null) {
                                                vcd vcdVar = (vcd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, vcdVar.dialogs.size() != 0 ? vcdVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                nm.h3(new wd7(gj7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                acd acdVar = (acd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, j6, acdVar.topics.size() != 0 ? acdVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                vcd vcdVar2 = (vcd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, vcdVar2.dialogs.size() != 0 ? vcdVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                idd iddVar = (idd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, j6, iddVar.dialogs.size() != 0 ? iddVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                acd acdVar2 = (acd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, j6, acdVar2.topics.size() != 0 ? acdVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager2.sendRequest(wzdVar, requestDelegate2);
                        } else {
                            syd sydVar = new syd();
                            sydVar.topics.add(Integer.valueOf((int) j6));
                            sydVar.peer = gj7Var2.getMessagesController().n1(j7);
                            ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(gj7Var2.currentAccount);
                            final byte b3 = 5;
                            RequestDelegate requestDelegate3 = new RequestDelegate() { // from class: ff7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b3) {
                                        case 0:
                                            if (tLObject != null) {
                                                vcd vcdVar = (vcd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, vcdVar.dialogs.size() != 0 ? vcdVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                nm.h3(new wd7(gj7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                acd acdVar = (acd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, j6, acdVar.topics.size() != 0 ? acdVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                vcd vcdVar2 = (vcd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, vcdVar2.dialogs.size() != 0 ? vcdVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                idd iddVar = (idd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, j6, iddVar.dialogs.size() != 0 ? iddVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                acd acdVar2 = (acd) tLObject;
                                                nm.h3(new gf7(gj7Var2, j7, j6, acdVar2.topics.size() != 0 ? acdVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager3.sendRequest(sydVar, requestDelegate3);
                        }
                    }
                    j4 = j5;
                    i2 = i822;
                } else {
                    j3 = j6;
                    j4 = j7;
                    i2 = i822;
                    gj7Var2 = gj7Var;
                }
                if (z2) {
                    if (i922 == 0) {
                        if (i722 != 0) {
                            nm.h3(new gf7(gj7Var2, j3, j4, i2, arrayList, (byte) 0));
                            return;
                        }
                        return;
                    }
                    if (j6 == 0) {
                        izd izdVar2 = new izd();
                        e3c e3cVar2 = new e3c();
                        e3cVar2.peer = gj7Var2.n1(j4);
                        izdVar2.peers.add(e3cVar2);
                        final byte b4 = 0;
                        final gj7 gj7Var4 = gj7Var2;
                        final long j8 = j4;
                        ConnectionsManager.getInstance(gj7Var2.currentAccount).sendRequest(izdVar2, new RequestDelegate() { // from class: ff7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            vcd vcdVar = (vcd) tLObject;
                                            nm.h3(new gf7(gj7Var4, j8, vcdVar.dialogs.size() != 0 ? vcdVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            nm.h3(new wd7(gj7Var4, j8, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            acd acdVar = (acd) tLObject;
                                            nm.h3(new gf7(gj7Var4, j8, j3, acdVar.topics.size() != 0 ? acdVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            vcd vcdVar2 = (vcd) tLObject;
                                            nm.h3(new gf7(gj7Var4, j8, vcdVar2.dialogs.size() != 0 ? vcdVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            idd iddVar = (idd) tLObject;
                                            nm.h3(new gf7(gj7Var4, j8, j3, iddVar.dialogs.size() != 0 ? iddVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            acd acdVar2 = (acd) tLObject;
                                            nm.h3(new gf7(gj7Var4, j8, j3, acdVar2.topics.size() != 0 ? acdVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final long j9 = j4;
                    if (gj7Var2.F2(j9)) {
                        wzd wzdVar2 = new wzd();
                        wzdVar2.ids.add(gj7Var2.n1(j3));
                        wzdVar2.parent_peer = gj7Var2.n1(j9);
                        final gj7 gj7Var5 = gj7Var2;
                        final byte b5 = 1;
                        ConnectionsManager.getInstance(gj7Var2.currentAccount).sendRequest(wzdVar2, new RequestDelegate() { // from class: ff7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b5) {
                                    case 0:
                                        if (tLObject != null) {
                                            vcd vcdVar = (vcd) tLObject;
                                            nm.h3(new gf7(gj7Var5, j9, vcdVar.dialogs.size() != 0 ? vcdVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            nm.h3(new wd7(gj7Var5, j9, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            acd acdVar = (acd) tLObject;
                                            nm.h3(new gf7(gj7Var5, j9, j3, acdVar.topics.size() != 0 ? acdVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            vcd vcdVar2 = (vcd) tLObject;
                                            nm.h3(new gf7(gj7Var5, j9, vcdVar2.dialogs.size() != 0 ? vcdVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            idd iddVar = (idd) tLObject;
                                            nm.h3(new gf7(gj7Var5, j9, j3, iddVar.dialogs.size() != 0 ? iddVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            acd acdVar2 = (acd) tLObject;
                                            nm.h3(new gf7(gj7Var5, j9, j3, acdVar2.topics.size() != 0 ? acdVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    syd sydVar2 = new syd();
                    sydVar2.topics.add(Integer.valueOf((int) j3));
                    sydVar2.peer = gj7Var2.getMessagesController().n1(j9);
                    final gj7 gj7Var6 = gj7Var2;
                    final byte b6 = 2;
                    ConnectionsManager.getInstance(gj7Var2.currentAccount).sendRequest(sydVar2, new RequestDelegate() { // from class: ff7
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (b6) {
                                case 0:
                                    if (tLObject != null) {
                                        vcd vcdVar = (vcd) tLObject;
                                        nm.h3(new gf7(gj7Var6, j9, vcdVar.dialogs.size() != 0 ? vcdVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tLObject != null) {
                                        nm.h3(new wd7(gj7Var6, j9, j3, arrayList));
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (tLObject != null) {
                                        acd acdVar = (acd) tLObject;
                                        nm.h3(new gf7(gj7Var6, j9, j3, acdVar.topics.size() != 0 ? acdVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (tLObject != null) {
                                        vcd vcdVar2 = (vcd) tLObject;
                                        nm.h3(new gf7(gj7Var6, j9, vcdVar2.dialogs.size() != 0 ? vcdVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (tLObject != null) {
                                        idd iddVar = (idd) tLObject;
                                        nm.h3(new gf7(gj7Var6, j9, j3, iddVar.dialogs.size() != 0 ? iddVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                        break;
                                    }
                                    break;
                                default:
                                    if (tLObject != null) {
                                        acd acdVar2 = (acd) tLObject;
                                        nm.h3(new gf7(gj7Var6, j9, j3, acdVar2.topics.size() != 0 ? acdVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ii7 N0(long j) {
        ii7 ii7Var;
        tqd tqdVar;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            ii7Var = (ii7) this.W4.get(Long.valueOf(j));
            if (ii7Var == null || ii7Var.a == p) {
                return ii7Var;
            }
        } else {
            ii7Var = null;
        }
        if (j > 0) {
            lpd lpdVar = new lpd();
            lpdVar.bot = s1(j);
            tqdVar = lpdVar;
        } else {
            tqd tqdVar2 = new tqd();
            if (j != 0) {
                tqdVar2.channel = j1(-j);
            }
            tqdVar = tqdVar2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(tqdVar, new wv6(this, p, j, (byte) 1));
        return ii7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        pdd pddVar;
        boolean z;
        xo6 xo6Var = this.Y4;
        if (xo6Var == null || (pddVar = (pdd) xo6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < pddVar.tags.size(); i++) {
            TLRPC.Reaction reaction2 = pddVar.tags.get(i).reaction;
            Paint paint = jd9.T;
            if (reaction instanceof TLRPC.TL_reactionEmoji) {
                if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                    z = TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                }
                z = false;
            } else {
                if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return pddVar.tags.get(i).title;
            }
        }
        return null;
    }

    public final boolean N2() {
        if (c2(getUserConfig().e()) == null) {
            return false;
        }
        return !r2.sponsored_enabled;
    }

    public final void N3(e eVar, qzc qzcVar, String str, int i, d21 d21Var, boolean z, boolean z2) {
        if (qzcVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (d21Var != null) {
            d21Var.b = new yn1(zArr, (byte) 5);
            d21Var.d();
        }
        oqb[] oqbVarArr = {r1};
        ve7 ve7Var = new ve7(this, eVar, d21Var, zArr, qzcVar, str, z, z2, oqbVarArr);
        sy6 mediaDataController = getMediaDataController();
        long j = qzcVar.id;
        oqb oqbVar = (oqb) mediaDataController.B1.get(j + "_" + j);
        if (qzcVar.bot_has_main_app) {
            ve7Var.run();
        } else {
            if (oqbVar != null) {
                ve7Var.run();
                return;
            }
            sy6 mediaDataController2 = getMediaDataController();
            long j2 = qzcVar.id;
            mediaDataController2.K0(j2, j2, false, i, new we7(this, zArr, oqbVarArr, qzcVar, i, ve7Var));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean N4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
        char c;
        StringBuilder sb = new StringBuilder();
        sparseIntArray.clear();
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= arrayList.size()) {
                int length = sb.length();
                SharedPreferences sharedPreferences = this.d4;
                if (length <= 0) {
                    editor.remove(str);
                    return sharedPreferences.getString(str, null) != null;
                }
                String sb2 = sb.toString();
                boolean z = !sb2.equals(sharedPreferences.getString(str, null));
                editor.putString(str, sb2);
                return z;
            }
            String str2 = arrayList.get(i) instanceof eac ? ((eac) arrayList.get(i)).value : null;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -2145993328:
                        if (str2.equals("animated_userpics")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -2080028929:
                        if (str2.equals("infinite_reactions")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -2022719725:
                        if (str2.equals("stories__caption")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1975141450:
                        if (str2.equals("away_message")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1953490480:
                        if (str2.equals("business_hours")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1952597715:
                        if (str2.equals("business_intro")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1949982086:
                        if (str2.equals("business_links")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1924078036:
                        if (str2.equals("stories__quality")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1919626711:
                        if (str2.equals("stories__save_stories_to_gallery")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1884266413:
                        if (str2.equals("stories")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1833928446:
                        if (str2.equals("effects")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1777612460:
                        if (str2.equals("business_location")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1761847571:
                        if (str2.equals("peer_colors")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1755514268:
                        if (str2.equals("voice_to_text")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1529105743:
                        if (str2.equals("wallpapers")) {
                            c = 14;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1516580016:
                        if (str2.equals("message_privacy")) {
                            c = 15;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1425144150:
                        if (str2.equals("animated_emoji")) {
                            c = 16;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1225497630:
                        if (str2.equals("translations")) {
                            c = 17;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1146830912:
                        if (str2.equals("business")) {
                            c = 18;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1040323278:
                        if (str2.equals("no_ads")) {
                            c = 19;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1023650261:
                        if (str2.equals("more_upload")) {
                            c = 20;
                            break;
                        }
                        c = 65535;
                        break;
                    case -969043445:
                        if (str2.equals("emoji_status")) {
                            c = 21;
                            break;
                        }
                        c = 65535;
                        break;
                    case -730864243:
                        if (str2.equals("profile_badge")) {
                            c = 22;
                            break;
                        }
                        c = 65535;
                        break;
                    case -448825858:
                        if (str2.equals("faster_download")) {
                            c = 23;
                            break;
                        }
                        c = 65535;
                        break;
                    case -294265343:
                        if (str2.equals("greeting_message")) {
                            c = 24;
                            break;
                        }
                        c = 65535;
                        break;
                    case -165039170:
                        if (str2.equals("premium_stickers")) {
                            c = 25;
                            break;
                        }
                        c = 65535;
                        break;
                    case -96210874:
                        if (str2.equals("double_limits")) {
                            c = 26;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3565638:
                        if (str2.equals("todo")) {
                            c = 27;
                            break;
                        }
                        c = 65535;
                        break;
                    case 98352451:
                        if (str2.equals("gifts")) {
                            c = 28;
                            break;
                        }
                        c = 65535;
                        break;
                    case 110781770:
                        if (str2.equals("folder_tags")) {
                            c = 29;
                            break;
                        }
                        c = 65535;
                        break;
                    case 234735554:
                        if (str2.equals("stories__expiration_durations")) {
                            c = 30;
                            break;
                        }
                        c = 65535;
                        break;
                    case 388416338:
                        if (str2.equals("stories__stealth_mode")) {
                            c = 31;
                            break;
                        }
                        c = 65535;
                        break;
                    case 480338102:
                        if (str2.equals("quick_replies")) {
                            c = ' ';
                            break;
                        }
                        c = 65535;
                        break;
                    case 622623867:
                        if (str2.equals("ai_compose")) {
                            c = '!';
                            break;
                        }
                        c = 65535;
                        break;
                    case 629542059:
                        if (str2.equals("business_bots")) {
                            c = '\"';
                            break;
                        }
                        c = 65535;
                        break;
                    case 705083174:
                        if (str2.equals("stories__priority_order")) {
                            c = '#';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1054743185:
                        if (str2.equals("pm_noforwards")) {
                            c = '$';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1080006662:
                        if (str2.equals("stories__links_and_formatting")) {
                            c = '%';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1219849581:
                        if (str2.equals("advanced_chat_management")) {
                            c = '&';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1438966047:
                        if (str2.equals("stories__permanent_views_history")) {
                            c = '\'';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1488814760:
                        if (str2.equals("rich_formatting")) {
                            c = '(';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1537309393:
                        if (str2.equals("saved_tags")) {
                            c = ')';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1832801148:
                        if (str2.equals("app_icons")) {
                            c = '*';
                            break;
                        }
                        c = 65535;
                        break;
                    case 2013274756:
                        if (str2.equals("last_seen")) {
                            c = '+';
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
                        i2 = 7;
                        break;
                    case 1:
                        i2 = 4;
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 33;
                        break;
                    case 4:
                        i2 = 30;
                        break;
                    case 5:
                        i2 = 36;
                        break;
                    case 6:
                        i2 = 37;
                        break;
                    case 7:
                        i2 = 25;
                        break;
                    case '\b':
                        i2 = 18;
                        break;
                    case '\t':
                        i2 = 14;
                        break;
                    case '\n':
                        i2 = 38;
                        break;
                    case 11:
                        i2 = 29;
                        break;
                    case '\f':
                        i2 = 23;
                        break;
                    case '\r':
                        i2 = 8;
                        break;
                    case 14:
                        i2 = 22;
                        break;
                    case 15:
                        i2 = 27;
                        break;
                    case 16:
                        i2 = 11;
                        break;
                    case 17:
                        i2 = 13;
                        break;
                    case 18:
                        i2 = 28;
                        break;
                    case 19:
                        i2 = 3;
                        break;
                    case 20:
                        break;
                    case 21:
                        i2 = 12;
                        break;
                    case 22:
                        i2 = 6;
                        break;
                    case 23:
                        i2 = 2;
                        break;
                    case 24:
                        i2 = 32;
                        break;
                    case 25:
                        i2 = 5;
                        break;
                    case 26:
                        i2 = 0;
                        break;
                    case 27:
                        i2 = 39;
                        break;
                    case 28:
                        i2 = 40;
                        break;
                    case 29:
                        i2 = 35;
                        break;
                    case yv7.S /* 30 */:
                        i2 = 17;
                        break;
                    case 31:
                        i2 = 15;
                        break;
                    case ' ':
                        i2 = 31;
                        break;
                    case '!':
                        i2 = 42;
                        break;
                    case '\"':
                        i2 = 34;
                        break;
                    case '#':
                        i2 = 20;
                        break;
                    case '$':
                        i2 = 41;
                        break;
                    case '%':
                        i2 = 19;
                        break;
                    case '&':
                        i2 = 9;
                        break;
                    case '\'':
                        i2 = 16;
                        break;
                    case '(':
                        i2 = 43;
                        break;
                    case ')':
                        i2 = 24;
                        break;
                    case '*':
                        i2 = 10;
                        break;
                    case '+':
                        i2 = 26;
                        break;
                    default:
                        i2 = -1;
                        break;
                }
                if (i2 >= 0) {
                    sparseIntArray.put(i2, i);
                    if (sb.length() > 0) {
                        sb.append('_');
                    }
                    sb.append(i2);
                }
            }
            i++;
        }
    }

    public final boolean N5(long j, id9 id9Var, boolean z) {
        if (this.Y4 == null) {
            return false;
        }
        int i = 0;
        boolean z2 = false;
        while (i < 2) {
            long j2 = i == 0 ? 0L : j;
            if (i != 1 || j2 != 0) {
                pdd pddVar = (pdd) this.Y4.f(j2);
                if (pddVar == null) {
                    if (j2 != 0) {
                        xo6 xo6Var = this.Y4;
                        pddVar = new pdd();
                        xo6Var.k(j2, pddVar);
                    }
                }
                int i2 = 0;
                boolean z3 = false;
                while (i2 < pddVar.tags.size()) {
                    cmc cmcVar = pddVar.tags.get(i2);
                    if (id9Var.f(cmcVar.reaction)) {
                        int i3 = cmcVar.count;
                        int max = Math.max(0, (z ? 1 : -1) + i3);
                        cmcVar.count = max;
                        if (max <= 0) {
                            pddVar.tags.remove(i2);
                            i2--;
                        } else if (max == i3) {
                            z3 = true;
                        }
                        z2 = true;
                        z3 = true;
                    }
                    i2++;
                }
                if (!z3 && z) {
                    cmc cmcVar2 = new cmc();
                    cmcVar2.reaction = id9Var.g();
                    cmcVar2.count = 1;
                    pddVar.tags.add(cmcVar2);
                    z2 = true;
                }
            }
            i++;
        }
        return z2;
    }

    public final void O() {
        hx2 contactsController = getContactsController();
        contactsController.c0.clear();
        contactsController.d0.clear();
        contactsController.e0.clear();
        contactsController.i0.clear();
        contactsController.j0.clear();
        contactsController.k0.clear();
        contactsController.m0.clear();
        contactsController.l0.clear();
        contactsController.n0.clear();
        contactsController.x.clear();
        contactsController.o0.clear();
        contactsController.p0.clear();
        contactsController.f0.clear();
        contactsController.g0.clear();
        contactsController.h0.clear();
        byte b = 0;
        contactsController.b = false;
        contactsController.e = false;
        contactsController.n = false;
        contactsController.h = false;
        contactsController.r = false;
        contactsController.w = "";
        contactsController.J = (byte) 0;
        contactsController.K = (byte) 0;
        contactsController.L = 0;
        Arrays.fill(contactsController.M, 0);
        contactsController.N = null;
        contactsController.O = null;
        contactsController.P = null;
        contactsController.Q = null;
        contactsController.R = null;
        contactsController.S = null;
        contactsController.T = null;
        contactsController.Y = null;
        contactsController.Z = null;
        contactsController.U = null;
        contactsController.V = null;
        Utilities.e.b(new mw2(contactsController, (byte) 4));
        MediaController.x().j();
        xx7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        byte b2 = 2;
        xx7.o0.b(new lx7(notificationsController, b2));
        vfa sendMessagesHelper = getSendMessagesHelper();
        sendMessagesHelper.a.clear();
        sendMessagesHelper.b.clear();
        sendMessagesHelper.c.clear();
        sendMessagesHelper.d.clear();
        sendMessagesHelper.f.b();
        sendMessagesHelper.e.clear();
        sendMessagesHelper.h.b();
        sendMessagesHelper.n.clear();
        sendMessagesHelper.r.clear();
        sendMessagesHelper.w.clear();
        sendMessagesHelper.y.clear();
        sendMessagesHelper.H.b();
        sendMessagesHelper.I.clear();
        sendMessagesHelper.J.clear();
        sendMessagesHelper.K.q();
        y5a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        ek6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        ek6.s();
        Utilities.d.b(new vj6(locationController, b2));
        sy6 mediaDataController = getMediaDataController();
        int i = 0;
        while (true) {
            ArrayList[] arrayListArr = mediaDataController.j0;
            if (i >= arrayListArr.length) {
                break;
            }
            ArrayList arrayList = arrayListArr[i];
            if (arrayList != null) {
                arrayList.clear();
            }
            mediaDataController.k0[i] = false;
            mediaDataController.l0[i] = false;
            i++;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            mediaDataController.b0[i2] = 0;
            mediaDataController.c0[i2] = 0;
            mediaDataController.K[i2].clear();
            mediaDataController.Z[i2] = false;
            mediaDataController.a0[i2] = false;
        }
        mediaDataController.t1.b();
        int[] iArr = mediaDataController.u0;
        iArr[0] = 0;
        long[] jArr = mediaDataController.t0;
        jArr[0] = 0;
        byte b3 = 1;
        iArr[1] = 0;
        jArr[1] = 0;
        mediaDataController.h0.clear();
        mediaDataController.i0.clear();
        mediaDataController.g0.b();
        mediaDataController.x0[0].b();
        mediaDataController.w0[0].clear();
        mediaDataController.x0[1].b();
        mediaDataController.w0[1].clear();
        mediaDataController.y0[0].clear();
        mediaDataController.y0[1].clear();
        mediaDataController.m0.clear();
        mediaDataController.M.b();
        mediaDataController.N.b();
        mediaDataController.R.clear();
        mediaDataController.U.clear();
        mediaDataController.V.b();
        mediaDataController.W.clear();
        boolean[] zArr = mediaDataController.A0;
        zArr[0] = false;
        boolean[] zArr2 = mediaDataController.B0;
        zArr2[0] = false;
        zArr[1] = false;
        zArr2[1] = false;
        mediaDataController.n0 = false;
        mediaDataController.o0 = false;
        mediaDataController.F1.clear();
        if (Build.VERSION.SDK_INT >= 25) {
            Utilities.e.b(new yt6(b3));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        nm.h3(new fy6(mediaDataController, (byte) 5));
        mediaDataController.x1.b();
        mediaDataController.y1.b();
        mediaDataController.z1.edit().clear().apply();
        mediaDataController.u1.b();
        mediaDataController.l().edit().clear().apply();
        mediaDataController.B1.clear();
        mediaDataController.D1.clear();
        mediaDataController.E1.b();
        getColorPalette().a();
        this.o4.i();
        J1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            db5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            ja5 ja5Var = cVar.o;
            if (ja5Var != null) {
                ja5Var.b();
            }
            int i3 = cVar.a;
            if (cVar.D >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.D, true);
                cVar.D = -1;
            }
            if (cVar.E >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.E, true);
                cVar.E = -1;
            }
            if (cVar.F >= 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(cVar.F, true);
                cVar.F = -1;
            }
            cVar.y0();
            cVar.H.clear();
            nb5 nb5Var = cVar.t;
            if (nb5Var != null) {
                nb5Var.h();
                cVar.t = null;
            }
            nm.r(cVar.I);
            nm.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        za5 za5Var = za5.y[i4];
        if (za5Var != null) {
            int i5 = za5Var.a;
            if (za5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(za5Var.e, true);
                za5Var.e = -1;
            }
            za5Var.b();
            nm.r(za5Var.h);
            nm.r(za5Var.i);
            za5Var.g = -1;
            za5Var.f = null;
            za5Var.r();
            za5Var.m = -1L;
            za5Var.j = 0;
            za5Var.l = false;
            za5Var.b = null;
            za5Var.c = 0L;
            za5Var.d = 0L;
            za5Var.k = 0;
            za5Var.v.clear();
            za5.m(i5).edit().clear().apply();
        }
        za5.m(i4).edit().clear().apply();
        deb debVar = this.j0;
        if (debVar != null) {
            debVar.p();
        }
        w3f w3fVar = this.l0;
        if (w3fVar != null) {
            w3fVar.a();
        }
        Utilities.d.b(new zsa(eta.n(this.currentAccount), b));
        this.s3 = false;
        zm3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        ss6.j(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("shortcut_widget", 0);
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        AppWidgetManager appWidgetManager = null;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("account") && ((Integer) entry.getValue()).intValue() == this.currentAccount) {
                Integer A = Utilities.A(key);
                int intValue = A.intValue();
                if (editor == null) {
                    editor = sharedPreferences.edit();
                    appWidgetManager = AppWidgetManager.getInstance(a.b);
                }
                editor.putBoolean("deleted" + intValue, true);
                if (sharedPreferences.getInt(TeXSymbolParser.TYPE_ATTR + intValue, 0) == 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(A);
                } else {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(A);
                }
            }
        }
        if (editor != null) {
            editor.commit();
        }
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ChatsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList2.get(i6)).intValue());
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ContactsWidgetProvider.a(a.b, appWidgetManager, ((Integer) arrayList3.get(i7)).intValue());
            }
        }
        this.H1.b();
        this.I1.b();
        this.J1.b();
        this.K1.b();
        this.L1.b();
        this.B1.clear();
        this.C1.b();
        this.D1.clear();
        this.E1.b();
        this.F1.clear();
        this.G1.b();
        this.y1.b();
        this.z1.b();
        this.A1.b();
        this.W.b();
        this.U.clear();
        this.m2.clear();
        this.V.clear();
        this.r.b();
        this.g1.b();
        this.h1.b();
        this.h.clear();
        this.r1.clear();
        this.j1.b();
        this.w.clear();
        this.x.b();
        this.Q4.clear();
        this.P4.clear();
        this.S4.b();
        this.R4.clear();
        this.n.clear();
        this.x1.clear();
        this.F0.b();
        this.G0.b();
        this.H0 = 0;
        this.I.clear();
        this.H.clear();
        this.w4.clear();
        this.v4.clear();
        this.y.clear();
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.S = false;
        this.T.clear();
        this.J.clear();
        this.K.clear();
        this.L.clear();
        this.M.clear();
        this.P.clear();
        this.N.clear();
        this.O.clear();
        this.a0.clear();
        this.Y.b();
        this.v1.b();
        this.w1.clear();
        this.d.clear();
        this.e.clear();
        this.Q2 = null;
        this.b5.b();
        this.c5.clear();
        this.b.clear();
        this.X.b();
        this.Z.clear();
        this.b0.clear();
        this.c0.b();
        this.d0.b();
        this.f0.clear();
        this.p0.b();
        this.z0.b();
        this.A0.b();
        this.h0 = 0;
        ni7[] ni7VarArr = this.Q;
        ni7VarArr[1] = null;
        ni7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new yg7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            xo6[] xo6VarArr = this.e0;
            if (i8 >= xo6VarArr.length) {
                break;
            }
            xo6 xo6Var = xo6VarArr[i8];
            if (xo6Var != null) {
                xo6Var.b();
            }
            i8++;
        }
        this.m1.clear();
        this.n1.clear();
        this.o1.clear();
        this.M1.b();
        this.q1.clear();
        this.s1.clear();
        this.t1.clear();
        this.u1.clear();
        this.W1 = false;
        this.X1.clear();
        this.Y1.clear();
        this.Z1.clear();
        this.a2.clear();
        this.C2 = false;
        this.D2 = 0;
        this.r2 = 0;
        this.s2 = false;
        this.b2 = false;
        this.S1 = 0;
        this.T1 = null;
        this.U1 = null;
        this.R1 = false;
        this.B0 = false;
        this.D0 = -1;
        this.E0 = false;
        this.g2 = false;
        this.f2 = false;
        this.j2 = false;
        this.H2 = 0L;
        this.K2 = false;
        this.h2 = false;
        this.e2 = true;
        this.L2 = null;
        this.O2 = null;
        this.P2 = null;
        this.N2.clear();
        this.W0.b();
        this.I2 = 0;
        this.J2 = (byte) 0;
        Utilities.d.b(new yg7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        nm.h3(new yg7(this, (byte) 17));
    }

    public final tub O0(Long l) {
        return (tub) this.b.get(l);
    }

    public final o6d O1(long j) {
        return P1(j, false);
    }

    public final void O3(String str, final e eVar, final int i, final d21 d21Var) {
        tub tubVar;
        qzc qzcVar;
        if (str == null || eVar == null) {
            return;
        }
        TLObject g2 = g2(str);
        if (g2 instanceof qzc) {
            qzcVar = (qzc) g2;
            if (!qzcVar.min) {
                tubVar = null;
            }
            qzcVar = null;
            tubVar = null;
        } else {
            if (g2 instanceof tub) {
                tub tubVar2 = (tub) g2;
                if (!tubVar2.min) {
                    tubVar = tubVar2;
                    qzcVar = null;
                }
            }
            qzcVar = null;
            tubVar = null;
        }
        if (qzcVar != null) {
            P3(qzcVar, null, eVar, i);
            return;
        }
        if (tubVar != null) {
            P3(null, tubVar, eVar, 1);
            return;
        }
        if (eVar.getParentActivity() != null) {
            final ze[] zeVarArr = {new ze(3, null, eVar.getParentActivity())};
            final boolean[] zArr = {false};
            getMessagesController().e2().a(str, null, new d8f() { // from class: if7
                @Override // d8f
                public final void a(Object obj) {
                    Long l = (Long) obj;
                    d21 d21Var2 = d21Var;
                    ze[] zeVarArr2 = zeVarArr;
                    try {
                        if (d21Var2 != null) {
                            d21Var2.b();
                        } else {
                            zeVarArr2[0].dismiss();
                        }
                    } catch (Exception unused) {
                    }
                    zeVarArr2[0] = null;
                    e eVar2 = eVar;
                    eVar2.setVisibleDialog(null);
                    if (zArr[0]) {
                        return;
                    }
                    if (l != null) {
                        long longValue = l.longValue();
                        gj7 gj7Var = gj7.this;
                        if (longValue < 0) {
                            gj7Var.P3(null, gj7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                            return;
                        } else {
                            gj7Var.P3(gj7Var.b2(l), null, eVar2, i);
                            return;
                        }
                    }
                    if (eVar2.getParentActivity() != null) {
                        try {
                            if (eVar2 instanceof yv1) {
                                ((yv1) eVar2).ec();
                            }
                            u41.b0(eVar2).t(ki6.M0(2131747703, null), null).j();
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                }
            });
            if (d21Var == null) {
                nm.i3(new in6((Object) zeVarArr, (Object) zArr, (Object) eVar, (byte) 25), 500L);
            } else {
                d21Var.b = new yn1(zArr, (byte) 6);
                d21Var.d();
            }
        }
    }

    public final void O4(long j, pdd pddVar) {
        getMessagesStorage().a.b(new ti6((Object) this, j, (Object) pddVar, (byte) 8));
    }

    public final void O5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long j3;
        xo6 xo6Var;
        int i4;
        long currentTimeMillis = System.currentTimeMillis();
        int i5 = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i6 = 0;
        while (true) {
            i = 1;
            if (i6 >= size) {
                break;
            }
            zi7 zi7Var = (zi7) arrayList2.get(i6);
            if (zi7Var.f <= elapsedRealtime) {
                P(zi7Var);
                arrayList2.remove(i6);
                this.O1.l(zi7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            zi7 zi7Var2 = (zi7) arrayList.get(i7);
            if (zi7Var2.f <= elapsedRealtime) {
                P(zi7Var2);
                arrayList.remove(i7);
                this.Q1.remove(zi7Var2.a + "_" + zi7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        eta n = eta.n(this.currentAccount);
        byte b = 26;
        if (n.getUserConfig().o()) {
            gta gtaVar = n.R;
            if (!gtaVar.c || !gtaVar.b.isEmpty()) {
                gtaVar.l();
            }
            if (n.x) {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                l4d l4dVar = n.c;
                if (n.r() && n.e() && (i4 = l4dVar.next_check) != 0 && (l4dVar.flags & 256) != 0 && currentTime >= i4 && n.r != i4) {
                    n.r = i4;
                    n.D();
                    n.d("daily", true);
                }
            } else {
                n.x = true;
                nm.h3(new yt6(b));
                n.v("launch: " + u4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + eta.g(n.c));
                if (n.r()) {
                    n.d("launch", n.a || n.p());
                } else {
                    l4d l4dVar2 = n.c;
                    if (n.getMessagesController().r4.B.f || n.a || (l4dVar2 != null && (l4dVar2.required || l4dVar2.restricted || l4dVar2.limited))) {
                        n.u(null);
                    }
                }
            }
        }
        if (n.a) {
            return;
        }
        byte b2 = 2;
        long j4 = 1000;
        long j5 = 0;
        if (getUserConfig().o()) {
            if (this.f4 || getConnectionsManager().getPauseTime() != 0 || !a.w || a.I) {
                if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    lnd lndVar = new lnd();
                    lndVar.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(lndVar, new ld7(this, (byte) 10));
                }
            } else if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                this.J2 = (byte) 1;
                if (this.I2 != 0) {
                    getConnectionsManager().cancelRequest(this.I2, true);
                }
                lnd lndVar2 = new lnd();
                lndVar2.offline = false;
                this.I2 = getConnectionsManager().sendRequest(lndVar2, new ld7(this, (byte) 9));
            }
            if (this.S0.m() != 0) {
                for (int i8 = 0; i8 < this.S0.m(); i8++) {
                    long j6 = this.S0.j(i8);
                    if (Math.abs(currentTimeMillis - this.T0.valueAt(i8)) >= 1500) {
                        if (y21.a) {
                            tg4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        W3(0, j6);
                    }
                }
            }
            for (int i9 = 0; i9 < 3; i9++) {
                if (a2(i9) != 0 && Math.abs(currentTimeMillis - a2(i9)) >= 1500) {
                    if (y21.a) {
                        tg4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                    }
                    g4(i9, 0);
                }
            }
        }
        int currentTime2 = getConnectionsManager().getCurrentTime();
        if (Math.abs(System.currentTimeMillis() - this.I0) >= 5000) {
            this.I0 = System.currentTimeMillis();
            if (this.F0.m() != 0) {
                int i10 = 0;
                while (true) {
                    int m = this.F0.m();
                    xo6Var = this.F0;
                    if (i10 >= m) {
                        break;
                    }
                    long j7 = xo6Var.j(i10);
                    dzd dzdVar = new dzd();
                    dzdVar.id = new ArrayList<>();
                    dzdVar.peer = n1(j7);
                    dzdVar.id = (ArrayList) this.F0.n(i10);
                    dzdVar.increment = i10 == 0;
                    getConnectionsManager().sendRequest(dzdVar, new xe7((Object) this, j7, (Object) dzdVar, (byte) 6));
                    i10++;
                    currentTime2 = currentTime2;
                    j4 = j4;
                }
                j = j4;
                i2 = currentTime2;
                xo6Var.b();
            } else {
                j = 1000;
                i2 = currentTime2;
            }
            if (this.H0 > 0) {
                nm.h3(new ee7(this, i2, b2));
            }
        } else {
            j = 1000;
            i2 = currentTime2;
        }
        if (!this.f0.isEmpty()) {
            ArrayList arrayList3 = null;
            for (Map.Entry entry : this.f0.entrySet()) {
                if (((Integer) entry.getValue()).intValue() < i2 - 30) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add((Long) entry.getKey());
                }
            }
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj = arrayList3.get(i11);
                    i11++;
                    this.f0.remove((Long) obj);
                }
                nm.h3(new sd7(this, (byte) 25));
            }
        }
        if (this.v0.size() != 0) {
            int i12 = 0;
            while (i12 < this.v0.size()) {
                long keyAt = this.v0.keyAt(i12);
                if (this.v0.valueAt(i12) < System.currentTimeMillis() / j) {
                    this.v0.delete(keyAt);
                    i12--;
                    if (this.w0.h(keyAt) >= 0) {
                        K0(keyAt);
                    }
                }
                i12++;
            }
        }
        if (this.x0.size() != 0) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
            int i13 = 0;
            while (i13 < this.x0.size()) {
                long keyAt2 = this.x0.keyAt(i13);
                if (this.x0.valueAt(i13) < elapsedRealtime2) {
                    int h = this.w0.h(keyAt2);
                    LongSparseIntArray longSparseIntArray = this.x0;
                    if (h >= 0) {
                        longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                    } else {
                        longSparseIntArray.delete(keyAt2);
                        i13--;
                    }
                    gzd gzdVar = new gzd();
                    gzdVar.peer = n1(-keyAt2);
                    getConnectionsManager().sendRequest(gzdVar, new jd7(this, keyAt2, (byte) 12));
                }
                i13++;
            }
        }
        if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
            j2 = currentTimeMillis;
            i3 = 1;
            j3 = 0;
        } else {
            ArrayList arrayList4 = new ArrayList(this.b0.keySet());
            int i14 = 0;
            int i15 = 0;
            while (i14 < arrayList4.size()) {
                Long l = (Long) arrayList4.get(i14);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                if (concurrentHashMap != null) {
                    ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                    int i16 = i5;
                    while (i16 < arrayList5.size()) {
                        Integer num = (Integer) arrayList5.get(i16);
                        ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                        long j8 = j5;
                        if (arrayList6 != null) {
                            int i17 = i5;
                            while (i17 < arrayList6.size()) {
                                yi7 yi7Var = (yi7) arrayList6.get(i17);
                                int i18 = i;
                                long j9 = currentTimeMillis;
                                if (yi7Var.a + (yi7Var.c instanceof znc ? 30000 : 5900) < j9) {
                                    arrayList6.remove(yi7Var);
                                    i17--;
                                    i15 = i18;
                                }
                                i17++;
                                i = i18;
                                currentTimeMillis = j9;
                            }
                        }
                        long j10 = currentTimeMillis;
                        int i19 = i;
                        if (arrayList6 == null || arrayList6.isEmpty()) {
                            concurrentHashMap.remove(num);
                            arrayList5.remove(i16);
                            i16--;
                        }
                        i16++;
                        j5 = j8;
                        i = i19;
                        currentTimeMillis = j10;
                        i5 = 0;
                    }
                }
                long j11 = currentTimeMillis;
                int i20 = i;
                long j12 = j5;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.b0.remove(l);
                    arrayList4.remove(i14);
                    i14--;
                }
                i14++;
                j5 = j12;
                i = i20;
                currentTimeMillis = j11;
                i5 = 0;
            }
            j2 = currentTimeMillis;
            i3 = i;
            j3 = j5;
            I5();
            if (i15 != 0) {
                nm.h3(new sd7(this, (byte) 26));
            }
        }
        if (aje.o == i3 && Math.abs(j2 - y5) >= 60) {
            nm.h3(this.F2);
            y5 = j2;
        }
        if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
            nm.h3(this.G2);
            z5 = j2;
        }
        if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
            PushListenerController.sendRegistrationToServer(fna.e, fna.f);
        }
        getLocationController().t();
        L(false);
        if (this.D2 > getConnectionsManager().getCurrentTime() || this.C2 || !getUserConfig().o()) {
            return;
        }
        this.C2 = true;
        getConnectionsManager().sendRequest(new hkd((byte) 28), new ld7(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(zi7 zi7Var) {
        g1e g1eVar;
        byte b = 2;
        if (zi7Var.b != 0 && zi7Var.c == 0) {
            d1e d1eVar = new d1e();
            d1eVar.msg_id = (int) zi7Var.b;
            d1eVar.peer = n1(zi7Var.a);
            d1eVar.read_max_id = zi7Var.d;
            getConnectionsManager().sendRequest(d1eVar, new ag1(b));
            return;
        }
        boolean B = fj3.B(zi7Var.a);
        long j = zi7Var.a;
        if (B) {
            TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
            byte[] bArr = c1.auth_key;
            if (bArr == null || bArr.length <= 1 || !(c1 instanceof TLRPC.TL_encryptedChat)) {
                return;
            }
            e1e e1eVar = new e1e();
            j3c j3cVar = new j3c();
            e1eVar.peer = j3cVar;
            j3cVar.chat_id = c1.id;
            j3cVar.access_hash = c1.access_hash;
            e1eVar.max_date = zi7Var.e;
            getConnectionsManager().sendRequest(e1eVar, new ag1(b));
            return;
        }
        p5c n1 = n1(j);
        if (zi7Var.c != 0) {
            l1e l1eVar = new l1e();
            l1eVar.parent_peer = n1(zi7Var.a);
            l1eVar.peer = n1(zi7Var.c);
            l1eVar.max_id = zi7Var.d;
            g1eVar = l1eVar;
        } else if (n1 instanceof r5c) {
            erd erdVar = new erd();
            erdVar.channel = j1(-zi7Var.a);
            erdVar.max_id = zi7Var.d;
            g1eVar = erdVar;
        } else {
            g1e g1eVar2 = new g1e();
            g1eVar2.peer = n1;
            g1eVar2.max_id = zi7Var.d;
            g1eVar = g1eVar2;
        }
        getConnectionsManager().sendRequest(g1eVar, new ld7(this, (byte) 26));
    }

    public final vub P0(long j) {
        return (vub) this.h1.f(j);
    }

    public final o6d P1(long j, boolean z) {
        tub O0;
        xo6 xo6Var = z ? this.A1 : this.z1;
        cj7 cj7Var = (cj7) xo6Var.f(j);
        if (cj7Var != null) {
            return cj7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !pe2.k(O0))) {
            return null;
        }
        cj7 cj7Var2 = new cj7();
        xo6Var.k(j, cj7Var2);
        ard ardVar = new ard();
        ardVar.peer = n1(j);
        ardVar.for_live_stories = z;
        getConnectionsManager().sendRequest(ardVar, new ju0(this, xo6Var, j, cj7Var2, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        return sharedPreferences.getInt(str, 0) == 2 && (ss6.y("dialog_bar_report", j, sharedPreferences, false) || ss6.y("dialog_bar_block", j, sharedPreferences, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P3(qzc qzcVar, tub tubVar, e eVar, int i) {
        String I1;
        boolean z;
        if ((qzcVar == null && tubVar == null) || eVar == null) {
            return;
        }
        boolean z2 = false;
        if (tubVar != null) {
            I1 = I1(tubVar.restriction_reason);
        } else {
            I1 = I1(qzcVar.restriction_reason);
            if (i != 3 && qzcVar.bot) {
                if (LaunchActivity.R().getLastStoryViewer() == null) {
                    i = 1;
                    z = true;
                } else {
                    z = false;
                    i = 1;
                }
                e R = LaunchActivity.R();
                boolean z3 = !(R instanceof zm3) || (R instanceof dq6);
                if (I1 == null) {
                    m5(I1, eVar);
                    return;
                }
                Bundle bundle = new Bundle();
                if (tubVar != null) {
                    bundle.putLong("chat_id", tubVar.id);
                } else {
                    bundle.putLong("user_id", qzcVar.id);
                }
                if (i == 0) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                if (i == 2) {
                    if (!pe2.c0(tubVar)) {
                        eVar.presentFragment(new yv1(bundle), !z3, true);
                        return;
                    } else {
                        HashSet hashSet = uue.v1;
                        eVar.presentFragment(uue.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle), !z3, true);
                        return;
                    }
                }
                if (!pe2.c0(tubVar)) {
                    yv1 yv1Var = new yv1(bundle);
                    if (z && !z3) {
                        z2 = true;
                    }
                    eVar.presentFragment(yv1Var, z2);
                    return;
                }
                HashSet hashSet2 = uue.v1;
                e N0 = uue.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle);
                if (z && !z3) {
                    z2 = true;
                }
                eVar.presentFragment(N0, z2);
                return;
            }
        }
        z = false;
        e R2 = LaunchActivity.R();
        if (R2 instanceof zm3) {
        }
        if (I1 == null) {
        }
    }

    public final void P4(zie zieVar, yie yieVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme = yieVar != null ? yieVar.r : zieVar.J;
        if (tL_theme != null) {
            emd emdVar = new emd();
            y8c y8cVar = new y8c();
            y8cVar.id = tL_theme.id;
            y8cVar.access_hash = tL_theme.access_hash;
            emdVar.theme = y8cVar;
            emdVar.unsave = z2;
            getConnectionsManager().sendRequest(emdVar, new ag1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (z2) {
            return;
        }
        l2(zieVar, yieVar, z);
    }

    public final void P5(String str, TLObject tLObject, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.e;
        concurrentHashMap.remove(str);
        if (z) {
            concurrentHashMap.put(str.toLowerCase(), tLObject);
        }
    }

    public final void Q(Activity activity, tub tubVar, e eVar, ol7 ol7Var) {
        cqd cqdVar = new cqd();
        cqdVar.channel = k1(tubVar);
        ze zeVar = activity != null ? new ze(3, null, activity) : null;
        int sendRequest = getConnectionsManager().sendRequest(cqdVar, new ip0((Object) this, (Object) activity, (Object) zeVar, (Object) ol7Var, (Object) eVar, (Object) cqdVar, (byte) 3));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new wf7(this, sendRequest, (byte) 1));
            try {
                zeVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        vub P0 = w1(this.currentAccount).P0(-j);
        return (P0 == null || (!(P0 instanceof qvb) ? (P0.flags2 & TLObject.FLAG_13) != 0 : (P0.flags & TLObject.FLAG_20) != 0)) ? this.r4.z3.f() : P0.reactions_limit;
    }

    public final long Q1(long j) {
        if (j > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            rzc c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return fj3.j(T2(b2.id));
            }
        } else if (j < 0) {
            long j2 = -j;
            tub O0 = O0(Long.valueOf(j2));
            if (pe2.N(O0)) {
                return 0L;
            }
            if (pe2.p0(O0) && pe2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            vub P0 = P0(j2);
            if (P0 != null) {
                return P0.send_paid_messages_stars;
            }
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean Q2() {
        return !"disabled".equals((String) this.r4.a3.g);
    }

    public final void Q3(int i) {
        ArrayList arrayList;
        byte b = 2;
        boolean z = false;
        byte b2 = 1;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = db5.g;
            } else {
                synchronized (db5.g) {
                    ArrayList o = db5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new db5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && fna.f.length() == 0) {
                xmd xmdVar = new xmd();
                xmdVar.other_uids = new ArrayList<>();
                xmdVar.token = fna.f;
                xmdVar.token_type = fna.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    b6f h = b6f.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        xmdVar.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(xmdVar, new ag1(b));
            }
            hkd hkdVar = new hkd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            eta n = eta.n(this.currentAccount);
            Utilities.d.b(new dy6((Object) n, n.R.f(), (Object) new d77(connectionsManager, hkdVar, (byte) 26), (byte) 25));
        } else {
            getConnectionsManager().cleanup(i == 2);
        }
        getUserConfig().b();
        ue4.a(ue4.k.d(this.currentAccount, 0, 0, false));
        nxh.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(yv7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                uv7 uv7Var = (uv7) arrayList2.get(i5);
                if (uv7Var instanceof xv7) {
                    uv7Var = (uv7) ((xv7) uv7Var).b.get();
                }
                if (uv7Var != null) {
                    arrayList.add(uv7Var);
                }
            }
        }
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (arrayList.get(i6) instanceof LaunchActivity) {
                    break;
                }
            }
        }
        if (b6f.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    i7 = -1;
                    break;
                } else if (b6f.h(i7).o()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                b6f.w0 = i7;
                b6f.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.J();
                }
            }
        }
        getNotificationCenter().k(yv7.J2, new Object[0]);
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tk7(messagesStorage, z, b2));
        O();
        hx2 contactsController = getContactsController();
        contactsController.getClass();
        try {
            contactsController.a = null;
            AccountManager accountManager = AccountManager.get(a.b);
            Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
            for (int i8 = 0; i8 < accountsByType.length; i8++) {
                Account account = accountsByType[i8];
                int i9 = 0;
                while (true) {
                    if (i9 >= 4) {
                        try {
                            accountManager.removeAccount(accountsByType[i8], null, null);
                            break;
                        } catch (Exception unused) {
                        }
                    } else {
                        qzc f = b6f.h(i9).f();
                        if (f != null) {
                            if (!account.name.equals("" + f.id)) {
                            }
                        }
                        i9++;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0279 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0267 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(zie zieVar, yie yieVar) {
        String str;
        String str2;
        boolean z;
        int i;
        String str3;
        Throwable th;
        FileOutputStream fileOutputStream;
        boolean z2;
        char c;
        String str4;
        String str5;
        String str6;
        if (zieVar != null) {
            if (yieVar != 0) {
                File j1 = nm.j1();
                j1.mkdirs();
                Locale locale = Locale.US;
                File file = new File(j1, yieVar.b.k() + "_" + yieVar.a + ".attheme");
                SparseIntArray T0 = aje.T0(null, yieVar.b.d, null);
                SparseIntArray clone = T0.clone();
                yieVar.d(T0, clone);
                if (TextUtils.isEmpty(yieVar.o)) {
                    z = true;
                    i = 0;
                    str3 = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (yieVar.q) {
                        sb.append("motion");
                    }
                    int i2 = clone.get(aje.ye);
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    int i3 = clone.get(aje.ze);
                    if (i3 == 0) {
                        i3 = 0;
                    }
                    int i4 = clone.get(aje.Ae);
                    if (i4 == 0) {
                        i4 = 0;
                    }
                    int i5 = clone.get(aje.Be);
                    if (i5 == 0) {
                        i5 = 0;
                    }
                    int i6 = clone.get(aje.Ce);
                    if (i6 == 0) {
                        i6 = 45;
                    }
                    i = 0;
                    String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i2 >> 16)) & 255), Integer.valueOf(((byte) (i2 >> 8)) & 255), Byte.valueOf((byte) (i2 & yv7.d4))).toLowerCase();
                    if (i3 != 0) {
                        c = 2;
                        z = true;
                        str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i3 >> 16)) & 255), Integer.valueOf(((byte) (i3 >> 8)) & 255), Byte.valueOf((byte) (i3 & yv7.d4))).toLowerCase();
                    } else {
                        z = true;
                        c = 2;
                        str4 = null;
                    }
                    if (i4 != 0) {
                        Integer valueOf = Integer.valueOf(((byte) (i4 >> 16)) & 255);
                        Integer valueOf2 = Integer.valueOf(((byte) (i4 >> 8)) & 255);
                        Byte valueOf3 = Byte.valueOf((byte) (i4 & yv7.d4));
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf;
                        objArr[z ? 1 : 0] = valueOf2;
                        objArr[c] = valueOf3;
                        str5 = String.format("%02x%02x%02x", objArr).toLowerCase();
                    } else {
                        str5 = null;
                    }
                    if (i5 != 0) {
                        Integer valueOf4 = Integer.valueOf(((byte) (i5 >> 16)) & 255);
                        Integer valueOf5 = Integer.valueOf(((byte) (i5 >> 8)) & 255);
                        Byte valueOf6 = Byte.valueOf((byte) (i5 & yv7.d4));
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = valueOf4;
                        objArr2[z ? 1 : 0] = valueOf5;
                        objArr2[c] = valueOf6;
                        str6 = String.format("%02x%02x%02x", objArr2).toLowerCase();
                    } else {
                        str6 = null;
                    }
                    if (str4 != null) {
                        if (str5 == null) {
                            lowerCase = rh4.r(lowerCase, "-", str4) + "&rotation=" + i6;
                        } else if (str6 != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(lowerCase);
                            sb2.append("~");
                            sb2.append(str4);
                            sb2.append("~");
                            sb2.append(str5);
                            lowerCase = h50.k(sb2, "~", str6);
                        } else {
                            lowerCase = lowerCase + "~" + str4 + "~" + str5;
                        }
                    }
                    str3 = "https://attheme.org?slug=" + yieVar.o + "&intensity=" + ((int) (yieVar.p * 100.0f)) + "&bg_color=" + lowerCase;
                    if (sb.length() > 0) {
                        StringBuilder l = h50.l(str3, "&mode=");
                        l.append(sb.toString());
                        str3 = l.toString();
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                for (int i7 = i; i7 < clone.size(); i7++) {
                    int keyAt = clone.keyAt(i7);
                    int valueAt = clone.valueAt(i7);
                    if (str3 == null || (aje.ye != keyAt && aje.ze != keyAt && aje.Ae != keyAt && aje.Be != keyAt)) {
                        du2.w(sb3, keyAt, "=", valueAt, "\n");
                    }
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        try {
                            fileOutputStream2.write(nm.k1(sb3.toString()));
                            if (!TextUtils.isEmpty(str3)) {
                                try {
                                    fileOutputStream2.write(nm.k1("WLS=" + str3 + "\n"));
                                } catch (Exception e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    z2 = z;
                                    try {
                                        tg4.g(e, z2);
                                        if (fileOutputStream != null) {
                                        }
                                        str = file.getAbsolutePath();
                                        str2 = str;
                                        if (str2 == null) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (fileOutputStream != null) {
                                        }
                                    }
                                }
                            }
                            try {
                                fileOutputStream2.close();
                            } catch (Exception e2) {
                                tg4.g(e2, z);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        z2 = true;
                        tg4.g(e, z2);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e5) {
                                tg4.g(e5, z2);
                            }
                        }
                        str = file.getAbsolutePath();
                        str2 = str;
                        if (str2 == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
                str = file.getAbsolutePath();
            } else {
                str = zieVar.b;
            }
            str2 = str;
            if (str2 == null || this.N2.containsKey(str2)) {
                return;
            }
            this.N2.put(str2, yieVar != 0 ? yieVar : zieVar);
            Utilities.e.b(new t47(this, str2, yieVar, zieVar, (byte) 8));
        }
    }

    public final void Q5(boolean z, boolean z2) {
        v4d v4dVar = this.w5;
        if (v4dVar != null) {
            v4dVar.open_external_browser = z;
            v4dVar.display_close_button = z2;
            l5(v4dVar);
        }
        ond ondVar = new ond();
        ondVar.open_external_browser = z;
        ondVar.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(ondVar, new lc((byte) 0), new le7(this, (byte) 1));
    }

    public final void R(Context context, long j, e eVar, rl7 rl7Var, zb2 zb2Var) {
        a1e a1eVar = new a1e();
        a1eVar.chat_id = j;
        ze zeVar = context != null ? new ze(3, null, context) : null;
        int sendRequest = getConnectionsManager().sendRequest(a1eVar, new vf7(this, context, zeVar, rl7Var, j, zb2Var, eVar, a1eVar));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new wf7(this, sendRequest, (byte) 0));
            try {
                zeVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final li7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        li7 li7Var = (li7) longSparseArray.get(j);
        if (li7Var != null) {
            return li7Var;
        }
        li7 li7Var2 = new li7(this.currentAccount, j);
        longSparseArray.put(j, li7Var2);
        return li7Var2;
    }

    public final dj7 R1(long j) {
        xo6 xo6Var = this.y1;
        dj7 dj7Var = (dj7) xo6Var.f(j);
        if (dj7Var != null && (dj7Var.d || Math.abs(SystemClock.elapsedRealtime() - dj7Var.c) <= 300000)) {
            return dj7Var;
        }
        if (j >= 0 ? !n6f.v(b2(Long.valueOf(j))) : !pe2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        dj7 dj7Var2 = new dj7();
        dj7Var2.d = true;
        xo6Var.k(j, dj7Var2);
        g0e g0eVar = new g0e();
        g0eVar.peer = n1(j);
        getConnectionsManager().sendRequest(g0eVar, new xe7((Object) this, j, (Object) dj7Var2, (byte) 0));
        return null;
    }

    public final boolean R2() {
        return !"disabled".equals((String) this.r4.Z2.g);
    }

    public final boolean R3(long j, boolean z, p5c p5cVar, long j2) {
        NativeByteBuffer nativeByteBuffer;
        long B;
        yxb yxbVar = (yxb) this.W.f(j);
        if (yxbVar != null) {
            if (yxbVar.pinned == z) {
                return true;
            }
            int i = yxbVar.folder_id;
            ArrayList Y0 = Y0(i);
            yxbVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    yxb yxbVar2 = (yxb) Y0.get(i3);
                    if (!(yxbVar2 instanceof kyb)) {
                        if (!yxbVar2.pinned) {
                            if (yxbVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(yxbVar2.pinnedNum, i2);
                        }
                    }
                }
                yxbVar.pinnedNum = i2 + 1;
            } else {
                yxbVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            o5(null);
            if (!z && !Y0.isEmpty() && h50.g(1, Y0) == yxbVar && !this.Z1.get(i)) {
                rh4.v(1, Y0);
            }
            getNotificationCenter().k(yv7.r, new Object[0]);
            if (!fj3.B(j) && j2 != -1) {
                t3e t3eVar = new t3e();
                t3eVar.pinned = z;
                p5c n1 = p5cVar == null ? n1(j) : p5cVar;
                if (!(n1 instanceof x5c)) {
                    e3c e3cVar = new e3c();
                    e3cVar.peer = n1;
                    t3eVar.peer = e3cVar;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(n1.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            nativeByteBuffer.writeBool(z);
                            n1.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            tg4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(t3eVar, new jd7(this, B, (byte) 10));
                            xl7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new wj7(messagesStorage, yxbVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(t3eVar, new jd7(this, B, (byte) 10));
                }
            }
            xl7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new wj7(messagesStorage2, yxbVar.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void R4() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.u4.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(num);
        }
        this.d4.edit().putString("unreadOnlyFilters", sb.toString()).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        Object[] objArr = 0;
        if (i == 0 && !z) {
            zvd zvdVar = new zvd();
            zvdVar.users = new ArrayList<>();
            zvdVar.title = str;
            if (i2 >= 0) {
                zvdVar.ttl_period = i2;
                zvdVar.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                qzc b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    zvdVar.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(zvdVar, new me5(this, eVar, zvdVar, (byte) 16), 2);
        }
        if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        }
        dqd dqdVar = new dqd();
        dqdVar.title = str;
        if (str2 == null) {
            str2 = "";
        }
        dqdVar.about = str2;
        dqdVar.for_import = z;
        if (z || i == 4 || i == 5) {
            dqdVar.megagroup = true;
        } else {
            dqdVar.broadcast = true;
        }
        dqdVar.forum = i == 5;
        if (location != null) {
            g4c g4cVar = new g4c(objArr == true ? 1 : 0);
            dqdVar.geo_point = g4cVar;
            g4cVar.lat = location.getLatitude();
            dqdVar.geo_point._long = location.getLongitude();
            dqdVar.address = str3;
            dqdVar.flags |= 4;
        }
        return getConnectionsManager().sendRequest(dqdVar, new me5(this, eVar, dqdVar, (byte) 17), 2);
    }

    public final bh6 S0(long j) {
        tub O0;
        bh6 bh6Var = new bh6();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                yxb yxbVar = (yxb) arrayList.get(i);
                long j2 = yxbVar.id;
                if (j2 >= 0 || (O0 = O0(Long.valueOf(-j2))) == null || !(O0.forum || (O0.monoforum && pe2.A(this.currentAccount, O0, 24)))) {
                    int i2 = bh6Var.a;
                    int i3 = yxbVar.unread_count;
                    bh6Var.a = i2 + i3;
                    bh6Var.b += yxbVar.unread_mentions_count;
                    bh6Var.c += yxbVar.unread_reactions_count;
                    bh6Var.d += yxbVar.unread_poll_votes_count;
                    boolean z = bh6Var.e;
                    if (!z && i3 > 0) {
                        bh6Var.e = z | (!t2(yxbVar.id, 0L, null));
                    }
                } else {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i4 = bh6Var.a;
                    int[] iArr = tte.w;
                    int i5 = iArr[0];
                    bh6Var.a = i4 + i5;
                    bh6Var.b += iArr[1];
                    bh6Var.c += iArr[2];
                    bh6Var.d += iArr[4];
                    boolean z2 = bh6Var.e;
                    if (!z2 && i5 > 0) {
                        bh6Var.e = z2 | (iArr[3] != 0);
                    }
                }
            }
        }
        return bh6Var;
    }

    public final deb S1() {
        deb debVar = this.j0;
        if (debVar != null) {
            return debVar;
        }
        synchronized (D5[this.currentAccount]) {
            deb debVar2 = this.j0;
            if (debVar2 != null) {
                return debVar2;
            }
            deb debVar3 = new deb(this.currentAccount);
            this.j0 = debVar3;
            return debVar3;
        }
    }

    public final boolean S2(long j) {
        if (j != 0 && !fj3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && ss6.y("dialog_bar_report", j, sharedPreferences, false) && !ss6.y("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void S3(tub tubVar, qzc qzcVar, int i, boolean z, boolean z2, boolean z3) {
        if (tubVar == null && qzcVar == null) {
            return;
        }
        i4e i4eVar = new i4e();
        i4eVar.peer = n1(tubVar != null ? -tubVar.id : qzcVar.id);
        i4eVar.id = i;
        i4eVar.unpin = z;
        i4eVar.silent = !z3;
        i4eVar.pm_oneside = z2;
        getConnectionsManager().sendRequest(i4eVar, new ih7(this, i, tubVar, qzcVar, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S4(File file, vie vieVar, boolean z, long j) {
        fmd fmdVar;
        NativeByteBuffer nativeByteBuffer;
        s1d w1dVar;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        NativeByteBuffer nativeByteBuffer2 = null;
        if (this.O2 != null) {
            File e = wsf.e(vieVar.b);
            if (file != null && (file.getAbsolutePath().equals(this.O2) || file.equals(e))) {
                this.P2 = vieVar;
                return;
            } else {
                getFileLoader().b(this.O2, false);
                this.O2 = null;
                this.P2 = null;
            }
        }
        byte b = 9;
        if (file != null) {
            this.O2 = file.getAbsolutePath();
            this.P2 = vieVar;
            getFileLoader().k0(false, 16777216, this.O2, true);
        } else if (!"d".equals(vieVar.c) && !"c".equals(vieVar.c) && vieVar.l > 0 && !"t".equals(vieVar.c)) {
            i9c v1 = v1(vieVar);
            u1d h2 = h2(vieVar);
            if (z) {
                kld kldVar = new kld();
                kldVar.wallpaper = v1;
                kldVar.settings = h2;
                fmdVar = kldVar;
            } else {
                fmd fmdVar2 = new fmd();
                fmdVar2.wallpaper = v1;
                fmdVar2.settings = h2;
                fmdVar = fmdVar2;
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(1024);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    nativeByteBuffer.writeInt32(21);
                    nativeByteBuffer.writeBool(vieVar.i);
                    nativeByteBuffer.writeBool(vieVar.j);
                    nativeByteBuffer.writeInt32(vieVar.d);
                    nativeByteBuffer.writeInt32(vieVar.e);
                    nativeByteBuffer.writeInt32(vieVar.h);
                    nativeByteBuffer.writeDouble(vieVar.k);
                    nativeByteBuffer.writeBool(z);
                    nativeByteBuffer.writeString(vieVar.c);
                    nativeByteBuffer.writeString(vieVar.b);
                    nativeByteBuffer.limit(nativeByteBuffer.position());
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer2 = nativeByteBuffer;
                    tg4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(fmdVar, new jd7(this, j, b));
                    if ("c".equals(vieVar.c)) {
                    }
                    if ("c".equals(vieVar.c)) {
                    }
                    j2 = vieVar.l;
                    if (j2 != 0) {
                    }
                    w1dVar.dark = wn7.j(vieVar.d, vieVar.e, vieVar.f, vieVar.g);
                    w1dVar.flags |= 4;
                    t1d u1dVar = new u1d();
                    w1dVar.settings = u1dVar;
                    u1dVar.blur = vieVar.i;
                    u1dVar.motion = vieVar.j;
                    i = vieVar.d;
                    if (i != 0) {
                    }
                    i2 = vieVar.e;
                    if (i2 != 0) {
                    }
                    i3 = vieVar.f;
                    if (i3 != 0) {
                    }
                    i4 = vieVar.g;
                    if (i4 != 0) {
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(w1dVar);
                    getMessagesStorage().u1(-3, arrayList);
                    getMessagesStorage().p0();
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(fmdVar, new jd7(this, j, b));
        }
        if (!("c".equals(vieVar.c) && vieVar.f == 0) && vieVar.l <= 0) {
            if ("c".equals(vieVar.c)) {
                w1dVar = new w1d();
                w1dVar.slug = vieVar.c;
                w1dVar.document = new TLRPC.TL_documentEmpty();
            } else {
                w1dVar = new x1d();
            }
            j2 = vieVar.l;
            if (j2 != 0) {
                long nextLong = Utilities.b.nextLong();
                w1dVar.id = nextLong;
                if (nextLong > 0) {
                    w1dVar.id = -nextLong;
                }
            } else {
                w1dVar.id = j2;
            }
            w1dVar.dark = wn7.j(vieVar.d, vieVar.e, vieVar.f, vieVar.g);
            w1dVar.flags |= 4;
            t1d u1dVar2 = new u1d();
            w1dVar.settings = u1dVar2;
            u1dVar2.blur = vieVar.i;
            u1dVar2.motion = vieVar.j;
            i = vieVar.d;
            if (i != 0) {
                u1dVar2.background_color = i;
                int i5 = u1dVar2.flags;
                u1dVar2.intensity = (int) (vieVar.k * 100.0f);
                u1dVar2.flags = i5 | 9;
            }
            i2 = vieVar.e;
            if (i2 != 0) {
                u1dVar2.second_background_color = i2;
                u1dVar2.rotation = nm.u1(vieVar.h, true);
                u1dVar2 = w1dVar.settings;
                u1dVar2.flags |= 16;
            }
            i3 = vieVar.f;
            if (i3 != 0) {
                u1dVar2.third_background_color = i3;
                u1dVar2.flags |= 32;
            }
            i4 = vieVar.g;
            if (i4 != 0) {
                u1dVar2.fourth_background_color = i4;
                u1dVar2.flags |= 64;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(w1dVar);
            getMessagesStorage().u1(-3, arrayList2);
            getMessagesStorage().p0();
        }
    }

    public final long T(int i, long j) {
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2 = null;
        try {
            nativeByteBuffer = new NativeByteBuffer(16);
        } catch (Exception e) {
            e = e;
        }
        try {
            nativeByteBuffer.writeInt32(yv7.m1);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            tg4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(d8f d8fVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (d8fVar != null) {
                d8fVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (d8fVar != null) {
            arrayList.add(d8fVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new hkd((byte) 6), new ld7(this, (byte) 23));
    }

    public final slc T2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            slc slcVar = (slc) this.b5.f(j);
            if (slcVar != null) {
                return slcVar;
            }
            qzc b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                rzc c2 = c2(j);
                if (c2 != null) {
                    return n6f.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                sd7 sd7Var = this.d5;
                nm.r(sd7Var);
                nm.i3(sd7Var, 60L);
            }
        }
        return null;
    }

    public final boolean T3() {
        return this.r4.q3.f && !getUserConfig().p();
    }

    public final void T4(qzc qzcVar, String str) {
        if (qzcVar == null) {
            return;
        }
        o3e o3eVar = new o3e();
        o3eVar.bot = u1(qzcVar);
        o3eVar.peer = n1(qzcVar.id);
        o3eVar.start_param = str;
        o3eVar.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(o3eVar, new ld7(this, (byte) 2));
    }

    public final void U(long j, long j2) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new lk7(messagesStorage, 0, j, j2, (byte) 5));
        jwd jwdVar = new jwd();
        jwdVar.peer = n1(j);
        jwdVar.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(jwdVar, new lr0((byte) 0));
    }

    public final yxb U0(long j) {
        return (yxb) this.W.f(j);
    }

    public final rd U1() {
        rd rdVar = this.p4;
        if (rdVar != null) {
            return rdVar;
        }
        rd rdVar2 = new rd(this.currentAccount);
        this.p4 = rdVar2;
        return rdVar2;
    }

    public final boolean U3() {
        return this.r4.q3.f;
    }

    public final void U4(final TLMethod tLMethod, final ArrayList arrayList, final fbd fbdVar, final fbd fbdVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() { // from class: oh7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof vad;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final fbd fbdVar3 = fbdVar;
                final fbd fbdVar4 = fbdVar2;
                if (z) {
                    arrayList6.addAll(((vad) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((qzc) vector.objects.get(i));
                    }
                } else if (tLObject instanceof vcd) {
                    vcd vcdVar = (vcd) tLObject;
                    fbdVar3.dialogs.addAll(vcdVar.dialogs);
                    fbdVar3.messages.addAll(vcdVar.messages);
                    fbdVar4.dialogs.addAll(vcdVar.dialogs);
                    fbdVar4.messages.addAll(vcdVar.messages);
                    arrayList7.addAll(vcdVar.users);
                    arrayList6.addAll(vcdVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final xl7 messagesStorage = gj7.this.getMessagesStorage();
                    is3 is3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    is3Var.b(new Runnable() { // from class: bl7
                        @Override // java.lang.Runnable
                        public final void run() {
                            xl7.this.d1(fbdVar3, fbdVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
    }

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final ArrayList V0() {
        ArrayList arrayList = this.M0;
        return arrayList != null ? arrayList : this.L0;
    }

    public final w3f V1() {
        w3f w3fVar = this.l0;
        if (w3fVar != null) {
            return w3fVar;
        }
        synchronized (D5[this.currentAccount]) {
            w3f w3fVar2 = this.l0;
            if (w3fVar2 != null) {
                return w3fVar2;
            }
            w3f w3fVar3 = new w3f(this.currentAccount);
            this.l0 = w3fVar3;
            return w3fVar3;
        }
    }

    public final boolean V2(boolean z) {
        v4d v4dVar = this.w5;
        if (v4dVar == null) {
            return false;
        }
        return (z ? v4dVar.external_exceptions : v4dVar.inapp_exceptions).size() >= (getConnectionsManager().isTestBackend() ? 5 : 100);
    }

    public final void V3() {
        int i = this.g4;
        if (i < 2) {
            this.g4 = i + 1;
            SharedPreferences sharedPreferences = this.d4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.g4).apply();
            }
        }
    }

    public final void V4(long j, long j2) {
        W4(2, 0, j, j2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04fa  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(long j, int i, int i2, int i3, boolean z, p5c p5cVar, long j2) {
        xo6 xo6Var;
        int i4;
        long j3;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        NativeByteBuffer nativeByteBuffer;
        long B;
        ?? r16;
        int i7;
        ArrayList arrayList;
        int i8;
        int i9;
        boolean z4;
        int i10;
        tub O0;
        int i11;
        ArrayList arrayList2;
        int i12 = i;
        if (i2 == 2) {
            if (j == getUserConfig().e()) {
                J1().b();
            }
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wj7(messagesStorage, i2, j, (byte) 0));
            return;
        }
        long j4 = j;
        int i13 = 0;
        while (true) {
            xo6Var = this.z1;
            if (i13 >= xo6Var.m()) {
                break;
            }
            cj7 cj7Var = (cj7) xo6Var.n(i13);
            if (cj7Var.a != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= cj7Var.a.chats.size()) {
                        break;
                    }
                    if (cj7Var.a.chats.get(i14).id == (-j4)) {
                        cj7Var.a.chats.remove(i14);
                        break;
                    }
                    i14++;
                }
                for (int i15 = 0; i15 < cj7Var.a.peers.size(); i15++) {
                    long j5 = -j4;
                    if (cj7Var.a.peers.get(i15).peer.channel_id == j5 || cj7Var.a.peers.get(i15).peer.chat_id == j5) {
                        cj7Var.a.peers.remove(i15);
                        break;
                    }
                }
            }
            i13++;
        }
        xo6Var.l(j4);
        this.A1.l(j4);
        if (i12 == 1 && i3 == 0) {
            xl7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new ti6((Object) messagesStorage2, j, (Object) new ng7(this, j4, i2, z, p5cVar, j2), (byte) 18));
            return;
        }
        if (i2 == 0 || i2 == 3) {
            sy6 mediaDataController = getMediaDataController();
            Pattern pattern = sy6.X1;
            mediaDataController.m2(0, j4);
        }
        if (i12 != 0) {
            if (y21.a) {
                tg4.b("delete dialog with id " + j4);
            }
            if (j4 == getUserConfig().e()) {
                J1().b();
            }
            xl7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new wj7(messagesStorage3, i2, j4, (byte) 0));
            if (fj3.D(j4) || i2 != 1) {
                r16 = 1;
                long j6 = -j4;
                tte tteVar = this.m4;
                i7 = 0;
                tteVar.getUserConfig().j().edit().remove("topics_end_reached_" + j6).apply();
                tteVar.a.l(j6);
                tteVar.b.l(j6);
                tteVar.d.delete(j6);
                tteVar.b(j6);
                tteVar.getNotificationCenter().k(yv7.z5, Long.valueOf(j6), Boolean.TRUE);
            } else {
                i7 = 0;
                r16 = 1;
            }
            yxb yxbVar = (yxb) this.W.f(j4);
            if (i2 == 0 || i2 == 3) {
                yv7 notificationCenter = getNotificationCenter();
                Long valueOf = Long.valueOf(j4);
                Integer valueOf2 = Integer.valueOf(i7);
                Object[] objArr = new Object[2];
                objArr[i7] = valueOf;
                objArr[r16] = valueOf2;
                notificationCenter.k(yv7.A1, objArr);
                getNotificationsController().f(j4, 0L);
                if (y26.E1 == this.currentAccount && (arrayList = y26.B1) != null && j4 <= 0) {
                    int size = arrayList.size();
                    int i16 = i7;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (xa7.G1((cic) y26.B1.get(i16)) == j4) {
                            y26.B1.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (y26.B1.isEmpty()) {
                        y26.B1 = null;
                    }
                }
            }
            if (i2 == 0) {
                i4 = i2;
                getMediaDataController().G(j, 0L, false);
                j4 = j;
                if (v2(j)) {
                    this.c4.edit().remove("dialog_bar_spam" + j4).apply();
                }
            } else {
                i4 = i2;
            }
            if (yxbVar != null) {
                if (i12 == 2) {
                    i10 = i7;
                    i8 = Math.max(Math.max(Math.max(i10, yxbVar.top_message), yxbVar.read_inbox_max_id), yxbVar.read_outbox_max_id);
                } else {
                    i10 = i7;
                    i8 = i3;
                }
                if (i4 == 0 || i4 == 3) {
                    yxb yxbVar2 = this.v2;
                    j3 = 0;
                    z4 = (yxbVar2 == null || yxbVar2.id != j4) ? false : r16;
                    if (z4) {
                        boolean z6 = r16;
                        this.w2 = z6;
                        long j7 = yxbVar2.id;
                        if (j7 < 0 && (O0 = O0(Long.valueOf(-j7))) != null) {
                            O0.left = z6;
                        }
                        o5(null);
                    } else {
                        x4(yxbVar);
                        int i17 = yxbVar.folder_id;
                        SparseIntArray sparseIntArray = this.X1;
                        int i18 = sparseIntArray.get(i17, 0);
                        if (i18 > 0) {
                            sparseIntArray.put(yxbVar.folder_id, i18 - 1);
                        }
                    }
                } else {
                    yxbVar.unread_count = i10;
                    j3 = 0;
                    z4 = false;
                }
                if (!z4) {
                    long j8 = yxbVar.id;
                    xo6 xo6Var2 = this.X;
                    ArrayList arrayList3 = (ArrayList) xo6Var2.f(j8);
                    xo6Var2.l(yxbVar.id);
                    xo6 xo6Var3 = this.Y;
                    SparseArray sparseArray = this.a0;
                    if (arrayList3 == null || arrayList3.size() <= 0 || arrayList3.get(0) == null) {
                        i11 = yxbVar.top_message;
                        xa7 xa7Var = (xa7) sparseArray.get(i11);
                        if (xa7Var != null && xa7Var.k.peer_id.channel_id == j3) {
                            sparseArray.remove(yxbVar.top_message);
                        }
                        if (xa7Var != null) {
                            long j9 = xa7Var.k.random_id;
                            if (j9 != j3) {
                                xo6Var3.l(j9);
                            }
                        }
                    } else {
                        i11 = ((xa7) arrayList3.get(0)).j1();
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            xa7 xa7Var2 = (xa7) arrayList3.get(i19);
                            if (xa7Var2 != null && xa7Var2.j1() > i11) {
                                i11 = xa7Var2.j1();
                            }
                            if (xa7Var2 != null) {
                                arrayList2 = arrayList3;
                                if (xa7Var2.k.peer_id.channel_id == j3) {
                                    sparseArray.remove(xa7Var2.j1());
                                }
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if (xa7Var2 != null) {
                                long j10 = xa7Var2.k.random_id;
                                if (j10 != j3) {
                                    xo6Var3.l(j10);
                                }
                            }
                            i19++;
                            arrayList3 = arrayList2;
                        }
                    }
                    if (i4 != 1 || fj3.B(j4) || i11 <= 0) {
                        yxbVar.top_message = 0;
                    } else {
                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                        tL_messageService.id = yxbVar.top_message;
                        tL_messageService.out = getUserConfig().e() == j4;
                        tic ticVar = new tic();
                        tL_messageService.from_id = ticVar;
                        ticVar.user_id = getUserConfig().e();
                        tL_messageService.flags |= 256;
                        tL_messageService.action = new ycc();
                        tL_messageService.date = yxbVar.last_message_date;
                        tL_messageService.dialog_id = j4;
                        tL_messageService.peer_id = C1(j);
                        boolean contains = this.q0.contains(Long.valueOf(tL_messageService.dialog_id));
                        ArrayList t = ss6.t(new xa7(this.currentAccount, tL_messageService, contains, contains));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(tL_messageService);
                        G5(0, j4, t);
                        getMessagesStorage().o1(arrayList4, false, true, false, 0, false, 0, 0L);
                    }
                }
                i9 = 2;
            } else {
                j3 = 0;
                i8 = i3;
                i9 = 2;
                z4 = false;
            }
            i12 = i;
            if (i12 == i9) {
                Integer num = (Integer) this.U.get(Long.valueOf(j4));
                if (num != null) {
                    i8 = Math.max(num.intValue(), i8);
                }
                Integer num2 = (Integer) this.V.get(Long.valueOf(j4));
                if (num2 != null) {
                    i8 = Math.max(num2.intValue(), i8);
                }
            }
            if (!this.o0) {
                int i20 = yv7.r;
                if (z4) {
                    getNotificationCenter().k(i20, Boolean.TRUE);
                } else {
                    getNotificationCenter().k(i20, new Object[0]);
                    getNotificationCenter().k(yv7.g0, Long.valueOf(j4), Boolean.FALSE, null);
                }
            }
            getMessagesStorage().a.b(new fh7(this, j4, (byte) 15));
            i5 = i8;
            i6 = 3;
        } else {
            i4 = i2;
            j3 = 0;
            i5 = i3;
            i6 = 3;
        }
        if (i4 == i6) {
            return;
        }
        if (fj3.B(j4)) {
            int i21 = (int) (j & 4294967295L);
            if (i4 == 1) {
                getSecretChatHelper().r(c1(Integer.valueOf(i21)), null);
                return;
            } else {
                getSecretChatHelper().f(i21, z);
                return;
            }
        }
        p5c n1 = p5cVar == null ? n1(j) : p5cVar;
        boolean z7 = n1 instanceof r5c;
        byte b = 13;
        int i22 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (z7 && i4 == 0) {
            z2 = false;
        } else {
            if (i5 <= 0 || i5 == Integer.MAX_VALUE) {
                z2 = false;
            } else {
                LongSparseIntArray longSparseIntArray = this.Z;
                z2 = false;
                longSparseIntArray.put(j4, Math.max(longSparseIntArray.get(j4, 0), i5));
            }
            if (j2 == j3) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(n1.getObjectSize() + 28);
                } catch (Exception e) {
                    e = e;
                    z3 = true;
                    nativeByteBuffer = null;
                }
                try {
                    nativeByteBuffer.writeInt32(13);
                    nativeByteBuffer.writeInt64(j4);
                    nativeByteBuffer.writeBool(i12 != 0 ? true : z2);
                    nativeByteBuffer.writeInt32(i4);
                    nativeByteBuffer.writeInt32(i5);
                    nativeByteBuffer.writeBool(z);
                    n1.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    z3 = true;
                    tg4.g(e, z3);
                    B = getMessagesStorage().B(nativeByteBuffer);
                    if (!z7) {
                    }
                }
                B = getMessagesStorage().B(nativeByteBuffer);
                if (!z7) {
                    gwd gwdVar = new gwd();
                    gwdVar.peer = n1;
                    if (i5 > 0) {
                        i22 = i5;
                    }
                    gwdVar.max_id = i22;
                    gwdVar.just_clear = i4 != 0 ? true : z2;
                    gwdVar.revoke = z;
                    getConnectionsManager().sendRequest(gwdVar, new rg7(this, B, j4, i4, i5, z, n1), 64);
                    return;
                }
                if (i4 == 0) {
                    if (B != j3) {
                        getMessagesStorage().v1(B);
                        return;
                    }
                    return;
                }
                gqd gqdVar = new gqd();
                i2c i2cVar = new i2c();
                gqdVar.channel = i2cVar;
                gqdVar.for_everyone = z;
                i2cVar.channel_id = n1.channel_id;
                i2cVar.access_hash = n1.access_hash;
                if (i5 <= 0) {
                    i5 = Integer.MAX_VALUE;
                }
                gqdVar.max_id = i5;
                getConnectionsManager().sendRequest(gqdVar, new jd7(this, B, b), 64);
                return;
            }
        }
        B = j2;
        if (!z7) {
        }
    }

    public final qi7 W0(long j) {
        xo6 xo6Var = this.I4;
        qi7 qi7Var = (qi7) xo6Var.f(j);
        if (qi7Var != null) {
            return qi7Var;
        }
        qi7 qi7Var2 = new qi7(this, j);
        xo6Var.k(j, qi7Var2);
        return qi7Var2;
    }

    public final boolean W2() {
        v4d v4dVar = this.w5;
        return (v4dVar == null || v4dVar.open_external_browser) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        r0.l(r12);
        r6.delete(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
    
        if (y21.a == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        tg4.b("UPDATES CHANNEL " + r12 + " QUEUE PROCEED - OK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ed, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W3(int i, long j) {
        xo6 xo6Var = this.S0;
        ArrayList arrayList = (ArrayList) xo6Var.f(j);
        if (arrayList == null) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i2 = longSparseIntArray.get(j);
        if (!arrayList.isEmpty() && i2 != 0) {
            Collections.sort(arrayList, new uf6((byte) 16));
            if (i == 2) {
                longSparseIntArray.put(j, ((ezc) arrayList.get(0)).pts);
            }
            boolean z = false;
            while (true) {
                int size = arrayList.size();
                LongSparseLongArray longSparseLongArray = this.T0;
                if (size > 0) {
                    ezc ezcVar = (ezc) arrayList.get(0);
                    int i3 = ezcVar.pts;
                    boolean z2 = i3 <= i2 ? 2 : ezcVar.pts_count + i2 != i3;
                    if (!z2) {
                        f4(ezcVar, true);
                        if (arrayList.size() <= 0) {
                            break;
                        }
                        arrayList.remove(0);
                        z = true;
                    } else if (!z2) {
                        if (arrayList.size() <= 0) {
                            break;
                        } else {
                            arrayList.remove(0);
                        }
                    } else {
                        long j2 = longSparseLongArray.get(j);
                        if (j2 == 0 || (!z && Math.abs(System.currentTimeMillis() - j2) > 1500)) {
                            if (y21.a) {
                                tg4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - getChannelDifference ");
                            }
                            longSparseLongArray.delete(j);
                            xo6Var.l(j);
                            K0(j);
                            return;
                        }
                        if (y21.a) {
                            tg4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - will wait more time");
                        }
                        if (z) {
                            longSparseLongArray.put(j, System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                } else {
                    break;
                }
            }
        } else {
            xo6Var.l(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (pe2.M(O0(java.lang.Long.valueOf(r14)), P0(r14), false) != r12) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        if (r11.status.expires > (getConnectionsManager().getCurrentTime() - 30)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W4(final int i, int i2, final long j, final long j2, String str) {
        tub O0;
        if (i >= 0) {
            xo6[] xo6VarArr = this.e0;
            if (i < xo6VarArr.length && j != 0) {
                long e = b6f.h(b6f.w0).e();
                if (j != e) {
                    if (j < 0) {
                        long j3 = -j;
                    } else {
                        qzc b2 = b2(Long.valueOf(j));
                        if (b2 != null) {
                            if (b2.id != getUserConfig().e()) {
                                n0d n0dVar = b2.status;
                                if (n0dVar != null && n0dVar.expires != -100) {
                                    if (!this.f0.containsKey(Long.valueOf(b2.id))) {
                                    }
                                }
                            }
                        }
                        xo6 xo6Var = xo6VarArr[i];
                        if (xo6Var == null) {
                            xo6Var = new xo6();
                            xo6VarArr[i] = xo6Var;
                        }
                        xo6 xo6Var2 = (xo6) xo6Var.f(j);
                        if (xo6Var2 == null) {
                            xo6Var2 = new xo6();
                            xo6Var.k(j, xo6Var2);
                        }
                        if (xo6Var2.f(j2) == null) {
                            if (!fj3.B(j)) {
                                n3e n3eVar = new n3e();
                                if (j2 != 0) {
                                    n3eVar.top_msg_id = (int) j2;
                                    n3eVar.flags |= 1;
                                }
                                p5c n1 = n1(j);
                                n3eVar.peer = n1;
                                if ((!(n1 instanceof r5c) || ((O0 = O0(Long.valueOf(n1.channel_id))) != null && O0.megagroup)) && n3eVar.peer != null) {
                                    if (i == 0) {
                                        n3eVar.action = new ioc();
                                    } else if (i == 1) {
                                        n3eVar.action = new coc();
                                    } else if (i == 2) {
                                        n3eVar.action = new unc();
                                    } else if (i == 3) {
                                        n3eVar.action = new koc();
                                    } else if (i == 4) {
                                        n3eVar.action = new loc();
                                    } else if (i == 5) {
                                        n3eVar.action = new noc();
                                    } else if (i == 6) {
                                        n3eVar.action = new znc();
                                    } else if (i == 7) {
                                        n3eVar.action = new doc();
                                    } else if (i == 8) {
                                        n3eVar.action = new moc();
                                    } else if (i == 9) {
                                        n3eVar.action = new joc();
                                    } else if (i == 10) {
                                        n3eVar.action = new wnc();
                                    } else if (i == 11) {
                                        ync yncVar = new ync();
                                        yncVar.emoticon = str;
                                        n3eVar.action = yncVar;
                                    }
                                    xo6Var2.k(j2, Boolean.TRUE);
                                    final byte b = 0;
                                    int sendRequest = getConnectionsManager().sendRequest(n3eVar, new RequestDelegate(this) { // from class: ge7
                                        public final /* synthetic */ gj7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b) {
                                                case 0:
                                                    final byte b3 = 1;
                                                    final gj7 gj7Var = this.b;
                                                    final byte b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    nm.h3(new Runnable() { // from class: hf7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b3) {
                                                                case 0:
                                                                    gj7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    gj7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final gj7 gj7Var2 = this.b;
                                                    final byte b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    nm.h3(new Runnable() { // from class: hf7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    gj7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    gj7Var2.y(j6, b6, j7);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    }, 2);
                                    if (i2 != 0) {
                                        getConnectionsManager().bindRequestToGuid(sendRequest, i2);
                                        return true;
                                    }
                                    return true;
                                }
                            } else if (i == 0) {
                                TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                                byte[] bArr = c1.auth_key;
                                if (bArr != null && bArr.length > 1 && (c1 instanceof TLRPC.TL_encryptedChat)) {
                                    k3e k3eVar = new k3e();
                                    j3c j3cVar = new j3c();
                                    k3eVar.peer = j3cVar;
                                    j3cVar.chat_id = c1.id;
                                    j3cVar.access_hash = c1.access_hash;
                                    k3eVar.typing = true;
                                    xo6Var2.k(j2, Boolean.TRUE);
                                    final byte b3 = 1;
                                    int sendRequest2 = getConnectionsManager().sendRequest(k3eVar, new RequestDelegate(this) { // from class: ge7
                                        public final /* synthetic */ gj7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b3) {
                                                case 0:
                                                    final byte b32 = 1;
                                                    final gj7 gj7Var = this.b;
                                                    final int b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    nm.h3(new Runnable() { // from class: hf7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b32) {
                                                                case 0:
                                                                    gj7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    gj7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final gj7 gj7Var2 = this.b;
                                                    final int b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    nm.h3(new Runnable() { // from class: hf7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    gj7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    gj7Var2.y(j6, b6, j7);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                            }
                                        }
                                    }, 2);
                                    if (i2 != 0) {
                                        getConnectionsManager().bindRequestToGuid(sendRequest2, i2);
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(yxb yxbVar) {
        if (yxbVar == null) {
            return 0;
        }
        int i = yxbVar.unread_count;
        tub O0 = O0(Long.valueOf(-yxbVar.id));
        if (O0 == null || !(O0.forum || O0.monoforum)) {
            return i;
        }
        this.m4.i(-yxbVar.id);
        return tte.w[0];
    }

    public final boolean X2(String str) {
        v4d v4dVar = this.w5;
        if (v4dVar != null && str != null) {
            String L0 = nm.L0(str, false);
            if (L0 == null) {
                L0 = nm.L0("//".concat(str), false);
            }
            if (!(v4dVar.open_external_browser ? !i2(L0, v4dVar.inapp_exceptions) : i2(L0, v4dVar.external_exceptions))) {
                return true;
            }
        }
        return false;
    }

    public final boolean X3(TLRPC.Message message) {
        qfc qfcVar;
        if (message == null || fj3.n(message.peer_id) != getUserConfig().e() || (qfcVar = message.reactions) == null || !qfcVar.reactions_as_tags || qfcVar.results == null) {
            return false;
        }
        long Y1 = xa7.Y1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (N5(Y1, id9.e(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void X4(int i, long j) {
        lrd lrdVar = new lrd();
        lrdVar.boosts = i;
        lrdVar.channel = j1(j);
        getConnectionsManager().sendRequest(lrdVar, new jd7(this, j, (byte) 15));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final ArrayList Y0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public final boolean Y2() {
        if (W2()) {
            return false;
        }
        v4d v4dVar = this.w5;
        return v4dVar == null || v4dVar.display_close_button;
    }

    public final void Y3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        nm.h3(new in6((Object) this, (Object) longSparseIntArray, (Object) longSparseIntArray2, (byte) 27));
    }

    public final void Y4(int i, long j) {
        this.d4.edit().putInt("chatPendingRequests" + j, i).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2, boolean z3, int i3) {
        int i4;
        byte b;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        NativeByteBuffer nativeByteBuffer3;
        long B;
        hwd hwdVar;
        boolean z4;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long B2;
        hqd hqdVar;
        boolean z6;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long B3;
        mwd mwdVar;
        boolean z7;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z8;
        long B4;
        qwd qwdVar;
        byte b2;
        long j4;
        char c;
        char c2;
        long j5 = j;
        boolean z9 = i == 1;
        char c3 = 5;
        boolean z10 = i == 5;
        boolean z11 = i == 9;
        if ((arrayList == null || arrayList.isEmpty()) && j2 == 0) {
            return;
        }
        if (j2 == 0) {
            if (j5 == 0 || !fj3.y(j5)) {
                j4 = 0;
            } else {
                tub O0 = O0(Long.valueOf(-j5));
                j4 = pe2.T(O0) ? O0.id : 0L;
            }
            if (z2) {
                arrayList3 = null;
            } else {
                ArrayList<Integer> arrayList4 = new ArrayList<>();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Integer num = (Integer) arrayList.get(i5);
                    if (num.intValue() > 0) {
                        arrayList4.add(num);
                    }
                }
                arrayList3 = arrayList4;
            }
            if (z9) {
                getMessagesStorage().T0(j5, arrayList, true, false, 1, 0);
                j5 = j;
                i4 = i2;
                c = 5;
            } else if (z10) {
                if (i == 5) {
                    q99 f = q99.f(this.currentAccount);
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        Integer num2 = (Integer) obj;
                        num2.getClass();
                        ArrayList arrayList5 = f.c;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList5.size()) {
                                c2 = c3;
                                break;
                            }
                            p99 p99Var = (p99) arrayList5.get(i7);
                            c2 = c3;
                            if (p99Var.h.contains(num2)) {
                                p99Var.h.remove(num2);
                                if (p99Var.a() <= 0) {
                                    arrayList5.remove(p99Var);
                                }
                                yv7.f(f.a).k(yv7.H1, new Object[0]);
                            } else {
                                i7++;
                                c3 = c2;
                            }
                        }
                        c3 = c2;
                    }
                }
                c = c3;
                j5 = j;
                i4 = i2;
                getMessagesStorage().T0(j5, arrayList, true, false, 5, i4);
            } else {
                c = 5;
                if (z11) {
                    j5 = j;
                    i4 = i2;
                    getMessagesStorage().T0(j5, arrayList, true, false, 9, i4);
                } else {
                    if (j4 == 0) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            xa7 xa7Var = (xa7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                            if (xa7Var != null) {
                                xa7Var.Z = true;
                            }
                        }
                    } else {
                        y3(arrayList, j);
                    }
                    i4 = i2;
                    getMessagesStorage().T0(j, arrayList, true, z, 0, i4);
                    j5 = j;
                    j3 = j4;
                    getMessagesStorage().X1(j5, j3, arrayList, null);
                    yv7 notificationCenter = getNotificationCenter();
                    Long valueOf = Long.valueOf(j3);
                    Boolean valueOf2 = Boolean.valueOf(z9);
                    Boolean valueOf3 = Boolean.valueOf(z3);
                    Integer valueOf4 = Integer.valueOf(i3);
                    Object[] objArr = new Object[6];
                    objArr[0] = arrayList;
                    objArr[1] = valueOf;
                    objArr[2] = valueOf2;
                    b = 3;
                    objArr[3] = Boolean.FALSE;
                    objArr[4] = valueOf3;
                    objArr[c] = valueOf4;
                    notificationCenter.k(yv7.v, objArr);
                }
            }
            j3 = j4;
            yv7 notificationCenter2 = getNotificationCenter();
            Long valueOf5 = Long.valueOf(j3);
            Boolean valueOf22 = Boolean.valueOf(z9);
            Boolean valueOf32 = Boolean.valueOf(z3);
            Integer valueOf42 = Integer.valueOf(i3);
            Object[] objArr2 = new Object[6];
            objArr2[0] = arrayList;
            objArr2[1] = valueOf5;
            objArr2[2] = valueOf22;
            b = 3;
            objArr2[3] = Boolean.FALSE;
            objArr2[4] = valueOf32;
            objArr2[c] = valueOf42;
            notificationCenter2.k(yv7.v, objArr2);
        } else {
            i4 = i2;
            b = 3;
            j3 = tLMethod instanceof hqd ? ((hqd) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z9) {
            if (tLMethod instanceof qwd) {
                qwdVar = (qwd) tLMethod;
                B4 = j2;
                b2 = 1;
            } else {
                qwd qwdVar2 = new qwd();
                qwdVar2.id = arrayList3;
                qwdVar2.peer = n1(j5);
                try {
                    nativeByteBuffer9 = new NativeByteBuffer(qwdVar2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z7 = true;
                    nativeByteBuffer8 = null;
                }
                try {
                    nativeByteBuffer9.writeInt32(24);
                    nativeByteBuffer9.writeInt64(j5);
                    qwdVar2.serializeToStream(nativeByteBuffer9);
                    z8 = true;
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer8 = nativeByteBuffer9;
                    z7 = true;
                    tg4.g(e, z7);
                    nativeByteBuffer9 = nativeByteBuffer8;
                    z8 = z7;
                    B4 = getMessagesStorage().B(nativeByteBuffer9);
                    qwdVar = qwdVar2;
                    b2 = z8;
                    getConnectionsManager().sendRequest(qwdVar, new jd7(this, B4, b2));
                    return;
                }
                B4 = getMessagesStorage().B(nativeByteBuffer9);
                qwdVar = qwdVar2;
                b2 = z8;
            }
            getConnectionsManager().sendRequest(qwdVar, new jd7(this, B4, b2));
            return;
        }
        if (z10) {
            if (tLMethod instanceof mwd) {
                mwdVar = (mwd) tLMethod;
                B3 = j2;
            } else {
                mwd mwdVar2 = new mwd();
                mwdVar2.id = new ArrayList<>();
                mwdVar2.id = arrayList3;
                mwdVar2.shortcut_id = i4;
                try {
                    nativeByteBuffer7 = new NativeByteBuffer(mwdVar2.getObjectSize() + 16);
                    try {
                        nativeByteBuffer7.writeInt32(yv7.n1);
                        nativeByteBuffer7.writeInt64(j5);
                        nativeByteBuffer7.writeInt32(i4);
                        mwdVar2.serializeToStream(nativeByteBuffer7);
                    } catch (Exception e3) {
                        e = e3;
                        nativeByteBuffer6 = nativeByteBuffer7;
                        z6 = true;
                        tg4.g(e, z6);
                        nativeByteBuffer7 = nativeByteBuffer6;
                        B3 = getMessagesStorage().B(nativeByteBuffer7);
                        mwdVar = mwdVar2;
                        getConnectionsManager().sendRequest(mwdVar, new jd7(this, B3, (byte) 2));
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    z6 = true;
                    nativeByteBuffer6 = null;
                }
                B3 = getMessagesStorage().B(nativeByteBuffer7);
                mwdVar = mwdVar2;
            }
            getConnectionsManager().sendRequest(mwdVar, new jd7(this, B3, (byte) 2));
            return;
        }
        if (j3 != 0) {
            if (tLMethod != null) {
                hqdVar = (hqd) tLMethod;
                B2 = j2;
            } else {
                hqd hqdVar2 = new hqd();
                hqdVar2.id = arrayList3;
                hqdVar2.channel = j1(j3);
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(hqdVar2.getObjectSize() + 12);
                } catch (Exception e5) {
                    e = e5;
                    z4 = true;
                    nativeByteBuffer4 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(24);
                    nativeByteBuffer5.writeInt64(j5);
                    hqdVar2.serializeToStream(nativeByteBuffer5);
                } catch (Exception e6) {
                    e = e6;
                    nativeByteBuffer4 = nativeByteBuffer5;
                    z4 = true;
                    tg4.g(e, z4);
                    nativeByteBuffer5 = nativeByteBuffer4;
                    B2 = getMessagesStorage().B(nativeByteBuffer5);
                    hqdVar = hqdVar2;
                    getConnectionsManager().sendRequest(hqdVar, new be7(this, j3, B2, (byte) 0));
                    return;
                }
                B2 = getMessagesStorage().B(nativeByteBuffer5);
                hqdVar = hqdVar2;
            }
            getConnectionsManager().sendRequest(hqdVar, new be7(this, j3, B2, (byte) 0));
            return;
        }
        if (arrayList2 == null || encryptedChat == null || arrayList2.isEmpty()) {
            nativeByteBuffer = null;
        } else {
            nativeByteBuffer = null;
            getSecretChatHelper().t(encryptedChat, arrayList2, null);
        }
        if (tLMethod instanceof hwd) {
            hwdVar = (hwd) tLMethod;
            B = j2;
        } else {
            hwd hwdVar2 = new hwd();
            hwdVar2.id = arrayList3;
            hwdVar2.revoke = z;
            try {
                nativeByteBuffer3 = new NativeByteBuffer(hwdVar2.getObjectSize() + 12);
                try {
                    nativeByteBuffer3.writeInt32(24);
                    nativeByteBuffer3.writeInt64(j5);
                    hwdVar2.serializeToStream(nativeByteBuffer3);
                } catch (Exception e7) {
                    e = e7;
                    nativeByteBuffer2 = nativeByteBuffer3;
                    tg4.g(e, true);
                    nativeByteBuffer3 = nativeByteBuffer2;
                    B = getMessagesStorage().B(nativeByteBuffer3);
                    hwdVar = hwdVar2;
                    getConnectionsManager().sendRequest(hwdVar, new jd7(this, B, b));
                }
            } catch (Exception e8) {
                e = e8;
                nativeByteBuffer2 = nativeByteBuffer;
            }
            B = getMessagesStorage().B(nativeByteBuffer3);
            hwdVar = hwdVar2;
        }
        getConnectionsManager().sendRequest(hwdVar, new jd7(this, B, b));
    }

    public final void Z0() {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.r;
        xl7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.n;
        xl7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(long j, m6d m6dVar) {
        xo6 xo6Var = new xo6(m6dVar.participants.size());
        boolean z = false;
        for (int i = 0; i < m6dVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
            xo6Var.k(xa7.G1(channelParticipant.peer), channelParticipant);
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ti6((Object) messagesStorage, j, (Object) xo6Var, (byte) 11));
        nm.h3(new b81((Object) this, j, (Object) xo6Var, z, (byte) 5));
    }

    public final void Z4(boolean z) {
        f3d f3dVar = this.k5;
        if (f3dVar != null) {
            if (!f3dVar.sensitive_can_change) {
                return;
            } else {
                f3dVar.sensitive_enabled = z;
            }
        }
        if (this.Q3 == null) {
            this.Q3 = new HashSet();
        }
        Set set = this.Q3;
        if (z) {
            set.add("sensitive");
        } else {
            set.remove("sensitive");
        }
        SharedPreferences sharedPreferences = this.d4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", this.Q3).apply();
        }
        nmd nmdVar = new nmd();
        nmdVar.sensitive_enabled = z;
        getConnectionsManager().sendRequest(nmdVar, new ag1((byte) 4));
    }

    public final void a(long j, boolean z) {
        yxb yxbVar = (yxb) this.W.f(j);
        if (yxbVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, yxbVar);
        } else {
            this.z0.k(j, yxbVar);
            this.y.remove(yxbVar);
            o5(null);
        }
        getNotificationCenter().k(yv7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new wd7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (eta.n(this.currentAccount).a) {
            return;
        }
        r4(fna.e, fna.f);
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        if (messagesStorage.r == 0) {
            h3();
            return;
        }
        if (z || !this.d2) {
            byte b = 1;
            this.d2 = true;
            fbe fbeVar = new fbe();
            fbeVar.pts = i;
            fbeVar.date = i2;
            fbeVar.qts = i3;
            if (this.e2) {
                fbeVar.flags |= 1;
                if (a.n()) {
                    fbeVar.pts_total_limit = 5000;
                } else {
                    fbeVar.pts_total_limit = 1000;
                }
                this.e2 = false;
            }
            if (fbeVar.date == 0) {
                fbeVar.date = getConnectionsManager().getCurrentTime();
            }
            if (y21.a) {
                StringBuilder p = du2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                tg4.b(p.toString());
                tg4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(fbeVar, new du6(this, i2, i3, b));
        }
    }

    public final long a2(int i) {
        if (i == 0) {
            return this.d1;
        }
        if (i == 1) {
            return this.e1;
        }
        if (i == 2) {
            return this.f1;
        }
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0ac6, code lost:
    
        if (getConnectionsManager().getCurrentTime() > r6) goto L431;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a3(l8d l8dVar) {
        int i;
        boolean z;
        char c;
        dac dacVar;
        int i2;
        boolean z2;
        int i3;
        int i4;
        dac dacVar2;
        boolean z3;
        long parseLong;
        boolean z4;
        int i5;
        boolean N4;
        HashMap hashMap;
        dac dacVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int intValue;
        char c2;
        int i11;
        int i12;
        ArrayList<x9c> arrayList;
        char c3;
        int i13;
        HashMap hashMap2;
        x9c x9cVar;
        dac dacVar4;
        y9c y9cVar;
        int i14;
        int i15;
        int i16;
        if (l8dVar != null) {
            y9c y9cVar2 = l8dVar.config;
            if (y9cVar2 instanceof dac) {
                dac dacVar5 = (dac) y9cVar2;
                SharedPreferences.Editor edit = this.d4.edit();
                this.Q3 = new HashSet();
                this.d4.edit().remove("ignoreRestrictionReasons").apply();
                boolean a = this.r4.a(edit, dacVar5);
                int size = dacVar5.value.size();
                boolean z6 = a;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                dac dacVar6 = null;
                boolean z7 = false;
                while (i17 < size) {
                    x9c x9cVar2 = dacVar5.value.get(i17);
                    String str = x9cVar2.key;
                    str.getClass();
                    switch (str.hashCode()) {
                        case -2031587591:
                            if (str.equals("telegram_antispam_user_id")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1688620344:
                            if (str.equals("dialog_filters_tooltip")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1318497457:
                            if (str.equals("ignore_restriction_reasons")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1133154193:
                            if (str.equals("lite_app_options")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1086302656:
                            if (str.equals("lite_device_class")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1032177933:
                            if (str.equals("emojies_send_dice")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -538467216:
                            if (str.equals("ton_stakedice_stake_suggested_amounts")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -381432266:
                            if (str.equals("premium_promo_order")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -297801185:
                            if (str.equals("business_promo_order")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -232883529:
                            if (str.equals("emojies_send_dice_success")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 59202071:
                            if (str.equals("stargifts_craft_attribute_permilles")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 222975416:
                            if (str.equals("gif_search_emojies")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 280936278:
                            if (str.equals("stories_posting")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 812427767:
                            if (str.equals("login_google_oauth_client_id")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 992898905:
                            if (str.equals("inapp_update_check_delay")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1181024400:
                            if (str.equals("stars_groupcall_message_limits")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1366527782:
                            if (str.equals("transcribe_audio_trial_cooldown_until")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1468149675:
                            if (str.equals("transcribe_audio_trial_weekly_number")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1520575749:
                            if (str.equals("whitelisted_bots")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1620518362:
                            if (str.equals("android_database_migration")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1637671355:
                            if (str.equals("web_app_allowed_protocols")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1850325103:
                            if (str.equals("emojies_sounds")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1953570861:
                            if (str.equals("starref_start_param_prefixes")) {
                                c = 22;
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
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar3 = x9cVar2.value;
                            if (y9cVar3 instanceof eac) {
                                try {
                                    parseLong = Long.parseLong(((eac) y9cVar3).value);
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                if (parseLong != this.R3) {
                                    this.R3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    dacVar6 = dacVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case 1:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar4 = x9cVar2.value;
                            if ((y9cVar4 instanceof aac) && (z4 = ((aac) y9cVar4).value) != this.s3) {
                                this.s3 = z4;
                                edit.putBoolean("showFiltersTooltip", z4);
                                getNotificationCenter().k(yv7.S2, new Object[0]);
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 2:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            HashSet hashSet = new HashSet();
                            y9c y9cVar5 = x9cVar2.value;
                            if (y9cVar5 instanceof z9c) {
                                z9c z9cVar = (z9c) y9cVar5;
                                int size2 = z9cVar.value.size();
                                for (int i20 = 0; i20 < size2; i20++) {
                                    y9c y9cVar6 = z9cVar.value.get(i20);
                                    if (y9cVar6 instanceof eac) {
                                        hashSet.add(((eac) y9cVar6).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.Q3.equals(hashSet)) {
                                this.Q3 = hashSet;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet);
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 3:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar7 = x9cVar2.value;
                            if (y9cVar7 instanceof dac) {
                                dacVar6 = (dac) y9cVar7;
                                z6 = z2;
                                z7 = z3;
                                i19 = i4;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 4:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar8 = x9cVar2.value;
                            if ((y9cVar8 instanceof cac) && (i5 = (int) ((cac) y9cVar8).value) > 0) {
                                fna.v(i5 - 1);
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 5:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            HashSet hashSet2 = new HashSet();
                            y9c y9cVar9 = x9cVar2.value;
                            if (y9cVar9 instanceof z9c) {
                                z9c z9cVar2 = (z9c) y9cVar9;
                                int size3 = z9cVar2.value.size();
                                for (int i21 = 0; i21 < size3; i21++) {
                                    y9c y9cVar10 = z9cVar2.value.get(i21);
                                    if (y9cVar10 instanceof eac) {
                                        hashSet2.add(((eac) y9cVar10).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.E3.equals(hashSet2)) {
                                this.E3 = hashSet2;
                                edit.putStringSet("diceEmojies", hashSet2);
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 6:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar11 = x9cVar2.value;
                            if (y9cVar11 instanceof z9c) {
                                z9c z9cVar3 = (z9c) y9cVar11;
                                long[] jArr = new long[z9cVar3.value.size()];
                                for (int i22 = 0; i22 < z9cVar3.value.size(); i22++) {
                                    if (z9cVar3.value.get(i22) instanceof cac) {
                                        jArr[i22] = (long) ((cac) z9cVar3.value.get(i22)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.a4)) {
                                    this.a4 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new uf7()).collect(Collectors.joining(",")));
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    dacVar6 = dacVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case 7:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar12 = x9cVar2.value;
                            if (y9cVar12 instanceof z9c) {
                                N4 = N4("premiumFeaturesTypesToPosition", this.J0, edit, ((z9c) y9cVar12).value);
                                z6 = z2 | N4;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case '\b':
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar13 = x9cVar2.value;
                            if (y9cVar13 instanceof z9c) {
                                N4 = N4("businessFeaturesTypesToPosition", this.K0, edit, ((z9c) y9cVar13).value);
                                z6 = z2 | N4;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case '\t':
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            try {
                                hashMap = new HashMap();
                                y9c y9cVar14 = x9cVar2.value;
                                if (y9cVar14 instanceof dac) {
                                    dac dacVar7 = (dac) y9cVar14;
                                    int size4 = dacVar7.value.size();
                                    int i23 = 0;
                                    while (i23 < size4) {
                                        x9c x9cVar3 = dacVar7.value.get(i23);
                                        y9c y9cVar15 = x9cVar3.value;
                                        if (y9cVar15 instanceof dac) {
                                            dac dacVar8 = (dac) y9cVar15;
                                            int size5 = dacVar8.value.size();
                                            int i24 = 0;
                                            int i25 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            int i26 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            while (i24 < size5) {
                                                x9c x9cVar4 = dacVar8.value.get(i24);
                                                dac dacVar9 = dacVar7;
                                                if (x9cVar4.value instanceof cac) {
                                                    i9 = size4;
                                                    if ("value".equals(x9cVar4.key)) {
                                                        i10 = i23;
                                                        i26 = (int) ((cac) x9cVar4.value).value;
                                                    } else {
                                                        i10 = i23;
                                                        if ("frame_start".equals(x9cVar4.key)) {
                                                            i25 = (int) ((cac) x9cVar4.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i9 = size4;
                                                    i10 = i23;
                                                }
                                                i24++;
                                                dacVar7 = dacVar9;
                                                size4 = i9;
                                                i23 = i10;
                                            }
                                            dacVar3 = dacVar7;
                                            i6 = size4;
                                            i7 = i23;
                                            if (i25 != Integer.MAX_VALUE && (i8 = i26) != Integer.MAX_VALUE) {
                                                hashMap.put(x9cVar3.key.replace("️", ""), new ri7(i25, i8));
                                            }
                                        } else {
                                            dacVar3 = dacVar7;
                                            i6 = size4;
                                            i7 = i23;
                                        }
                                        i23 = i7 + 1;
                                        dacVar7 = dacVar3;
                                        size4 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                tg4.g(e2, true);
                            }
                            if (!this.G3.equals(hashMap)) {
                                this.G3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.G3.size());
                                for (Map.Entry entry : this.G3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    ri7 ri7Var = (ri7) entry.getValue();
                                    serializedData.writeInt32(ri7Var.a);
                                    serializedData.writeInt32(ri7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case '\n':
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar16 = x9cVar2.value;
                            if (y9cVar16 instanceof z9c) {
                                z9c z9cVar4 = (z9c) y9cVar16;
                                int[][] iArr = new int[z9cVar4.value.size()][];
                                for (int i27 = 0; i27 < z9cVar4.value.size(); i27++) {
                                    if (z9cVar4.value.get(i27) instanceof z9c) {
                                        z9c z9cVar5 = (z9c) z9cVar4.value.get(i27);
                                        iArr[i27] = new int[z9cVar5.value.size()];
                                        for (int i28 = 0; i28 < z9cVar5.value.size(); i28++) {
                                            if (z9cVar5.value.get(i28) instanceof cac) {
                                                iArr[i27][i28] = (int) ((cac) z9cVar5.value.get(i28)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.b4)) {
                                    this.b4 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new v10((byte) 13)).collect(Collectors.joining(",,")));
                                    z7 = z3;
                                    i19 = i4;
                                    dacVar6 = dacVar2;
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 11:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            ArrayList arrayList2 = new ArrayList();
                            y9c y9cVar17 = x9cVar2.value;
                            if (y9cVar17 instanceof z9c) {
                                z9c z9cVar6 = (z9c) y9cVar17;
                                int size6 = z9cVar6.value.size();
                                for (int i29 = 0; i29 < size6; i29++) {
                                    y9c y9cVar18 = z9cVar6.value.get(i29);
                                    if (y9cVar18 instanceof eac) {
                                        arrayList2.add(((eac) y9cVar18).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.D3.equals(arrayList2)) {
                                this.D3 = arrayList2;
                                SerializedData serializedData2 = new SerializedData();
                                serializedData2.writeInt32(this.D3.size());
                                int size7 = this.D3.size();
                                for (int i30 = 0; i30 < size7; i30++) {
                                    serializedData2.writeString((String) this.D3.get(i30));
                                }
                                edit.putString("gifSearchEmojies", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case '\f':
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar19 = x9cVar2.value;
                            if (y9cVar19 instanceof eac) {
                                eac eacVar = (eac) y9cVar19;
                                if (!TextUtils.equals(eacVar.value, this.X3)) {
                                    String str2 = eacVar.value;
                                    this.X3 = str2;
                                    edit.putString("storiesPosting", str2);
                                    z6 = true;
                                    z7 = true;
                                    i19 = i4;
                                    dacVar6 = dacVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case '\r':
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar20 = x9cVar2.value;
                            if (y9cVar20 instanceof eac) {
                                String str3 = ((eac) y9cVar20).value;
                                if (!Objects.equals(y21.h, str3)) {
                                    y21.h = str3;
                                    edit.putString("googleAuthClientId", str3);
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    dacVar6 = dacVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case 14:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar21 = x9cVar2.value;
                            if (y9cVar21 instanceof cac) {
                                double d = ((cac) y9cVar21).value;
                                if (d != this.m3) {
                                    int i31 = (int) d;
                                    this.m3 = i31;
                                    edit.putInt("updateCheckDelay", i31);
                                }
                                z6 = z2;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                break;
                            } else {
                                if ((y9cVar21 instanceof eac) && (intValue = Utilities.A(((eac) y9cVar21).value).intValue()) != this.m3) {
                                    this.m3 = intValue;
                                    edit.putInt("updateCheckDelay", intValue);
                                }
                                z6 = z2;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                            }
                            z6 = true;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 15:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar22 = x9cVar2.value;
                            if (y9cVar22 instanceof z9c) {
                                z9c z9cVar7 = (z9c) y9cVar22;
                                int size8 = z9cVar7.value.size() * 7;
                                int[] iArr2 = new int[size8];
                                int i32 = 0;
                                while (i32 < z9cVar7.value.size()) {
                                    y9c y9cVar23 = z9cVar7.value.get(i32);
                                    if (y9cVar23 instanceof dac) {
                                        ArrayList<x9c> arrayList3 = ((dac) y9cVar23).value;
                                        int size9 = arrayList3.size();
                                        int i33 = 0;
                                        while (i33 < size9) {
                                            int i34 = i33 + 1;
                                            x9c x9cVar5 = arrayList3.get(i33);
                                            y9c y9cVar24 = x9cVar5.value;
                                            if (y9cVar24 instanceof cac) {
                                                int i35 = (int) ((cac) y9cVar24).value;
                                                String str4 = x9cVar5.key;
                                                str4.getClass();
                                                switch (str4.hashCode()) {
                                                    case -1544802595:
                                                        if (str4.equals("text_length_max")) {
                                                            c3 = 0;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case -1186480213:
                                                        if (str4.equals("pin_period")) {
                                                            c3 = 1;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 109757537:
                                                        if (str4.equals("stars")) {
                                                            c3 = 2;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 1686749675:
                                                        if (str4.equals("emoji_max")) {
                                                            c3 = 3;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    default:
                                                        c3 = 65535;
                                                        break;
                                                }
                                                switch (c3) {
                                                    case 0:
                                                        i13 = 2;
                                                        break;
                                                    case 1:
                                                        i13 = 1;
                                                        break;
                                                    case 2:
                                                        i13 = 0;
                                                        break;
                                                    case 3:
                                                        i13 = 3;
                                                        break;
                                                    default:
                                                        i13 = -1;
                                                        break;
                                                }
                                                if (i13 >= 0) {
                                                    iArr2[(i32 * 7) + i13] = i35;
                                                }
                                            } else if (y9cVar24 instanceof eac) {
                                                String str5 = ((eac) y9cVar24).value;
                                                String str6 = x9cVar5.key;
                                                str6.getClass();
                                                switch (str6.hashCode()) {
                                                    case -1354842834:
                                                        if (str6.equals("color1")) {
                                                            c2 = 0;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -1354842833:
                                                        if (str6.equals("color2")) {
                                                            c2 = 1;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -628825439:
                                                        if (str6.equals("color_bg")) {
                                                            c2 = 2;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    default:
                                                        c2 = 65535;
                                                        break;
                                                }
                                                switch (c2) {
                                                    case 0:
                                                        i11 = 4;
                                                        break;
                                                    case 1:
                                                        i11 = 5;
                                                        break;
                                                    case 2:
                                                        i11 = 6;
                                                        break;
                                                    default:
                                                        i11 = -1;
                                                        break;
                                                }
                                                if (i11 >= 0) {
                                                    try {
                                                        i12 = i32;
                                                        arrayList = arrayList3;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        i12 = i32;
                                                        arrayList = arrayList3;
                                                    }
                                                    try {
                                                        iArr2[(i12 * 7) + i11] = (int) Long.parseLong("FF" + str5, 16);
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        tg4.g(e, true);
                                                        i33 = i34;
                                                        i32 = i12;
                                                        arrayList3 = arrayList;
                                                    }
                                                    i33 = i34;
                                                    i32 = i12;
                                                    arrayList3 = arrayList;
                                                }
                                            }
                                            i12 = i32;
                                            arrayList = arrayList3;
                                            i33 = i34;
                                            i32 = i12;
                                            arrayList3 = arrayList;
                                        }
                                    }
                                    i32++;
                                }
                                int[] iArr3 = this.Z3;
                                if (iArr3 != null && size8 == iArr3.length) {
                                    for (int i36 = 0; i36 < size8; i36++) {
                                        if (iArr2[i36] == iArr3[i36]) {
                                        }
                                    }
                                }
                                this.Z3 = iArr2;
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new nd7((byte) 1)).collect(Collectors.joining(",")));
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 16:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar25 = x9cVar2.value;
                            if (y9cVar25 instanceof cac) {
                                i19 = (int) ((cac) y9cVar25).value;
                                z6 = z2;
                                z7 = z3;
                                dacVar6 = dacVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case 17:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar26 = x9cVar2.value;
                            if (y9cVar26 instanceof cac) {
                                i18 = (int) ((cac) y9cVar26).value;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 18:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            HashSet hashSet3 = new HashSet();
                            y9c y9cVar27 = x9cVar2.value;
                            if (y9cVar27 instanceof z9c) {
                                ArrayList<y9c> arrayList4 = ((z9c) y9cVar27).value;
                                for (int i37 = 0; i37 < arrayList4.size(); i37++) {
                                    if (arrayList4.get(i37) instanceof cac) {
                                        hashSet3.add(Long.valueOf((long) ((cac) arrayList4.get(i37)).value));
                                    }
                                }
                            }
                            if (!hashSet3.equals(this.Y3)) {
                                this.Y3 = hashSet3;
                                edit.putStringSet("whitelistedBots", (Set) Collection.-EL.stream(hashSet3).map(new v10((byte) 12)).collect(Collectors.toCollection(new kn1((byte) 1))));
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 19:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            y9c y9cVar28 = x9cVar2.value;
                            if (y9cVar28 instanceof aac) {
                                aac aacVar = (aac) y9cVar28;
                                if (aacVar.value != this.t3) {
                                    this.t3 = aacVar.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.t3);
                                    if (this.t3) {
                                        xl7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.b(new lj7(messagesStorage, (byte) 21));
                                    }
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    dacVar6 = dacVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                        case 20:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            HashSet hashSet4 = new HashSet();
                            y9c y9cVar29 = x9cVar2.value;
                            if (y9cVar29 instanceof z9c) {
                                z9c z9cVar8 = (z9c) y9cVar29;
                                int size10 = z9cVar8.value.size();
                                for (int i38 = 0; i38 < size10; i38++) {
                                    y9c y9cVar30 = z9cVar8.value.get(i38);
                                    if (y9cVar30 instanceof eac) {
                                        hashSet4.add(((eac) y9cVar30).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.P3.equals(hashSet4)) {
                                this.P3 = hashSet4;
                                edit.putStringSet("webAppAllowedProtocols", hashSet4);
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 21:
                            dacVar = dacVar5;
                            try {
                                hashMap2 = new HashMap();
                                y9c y9cVar31 = x9cVar2.value;
                                if (y9cVar31 instanceof dac) {
                                    dac dacVar10 = (dac) y9cVar31;
                                    int size11 = dacVar10.value.size();
                                    int i39 = 0;
                                    while (i39 < size11) {
                                        i2 = size;
                                        try {
                                            x9cVar = dacVar10.value.get(i39);
                                            dacVar4 = dacVar10;
                                            y9cVar = x9cVar.value;
                                            z2 = z6;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = z6;
                                            i3 = i17;
                                            i4 = i19;
                                            dacVar2 = dacVar6;
                                            z3 = z7;
                                            tg4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i19 = i4;
                                            dacVar6 = dacVar2;
                                            i17 = i3 + 1;
                                            dacVar5 = dacVar;
                                            size = i2;
                                        }
                                        try {
                                            if (y9cVar instanceof dac) {
                                                dac dacVar11 = (dac) y9cVar;
                                                int size12 = dacVar11.value.size();
                                                i3 = i17;
                                                i4 = i19;
                                                dacVar2 = dacVar6;
                                                z3 = z7;
                                                i14 = size11;
                                                i15 = i39;
                                                long j = 0;
                                                long j2 = 0;
                                                int i40 = 0;
                                                String str7 = null;
                                                while (i40 < size12) {
                                                    int i41 = size12;
                                                    try {
                                                        x9c x9cVar6 = dacVar11.value.get(i40);
                                                        dac dacVar12 = dacVar11;
                                                        if (x9cVar6.value instanceof eac) {
                                                            i16 = i40;
                                                            if ("id".equals(x9cVar6.key)) {
                                                                j2 = Utilities.B(((eac) x9cVar6.value).value).longValue();
                                                            } else if ("access_hash".equals(x9cVar6.key)) {
                                                                j = Utilities.B(((eac) x9cVar6.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(x9cVar6.key)) {
                                                                str7 = ((eac) x9cVar6.value).value;
                                                            }
                                                        } else {
                                                            i16 = i40;
                                                        }
                                                        i40 = i16 + 1;
                                                        size12 = i41;
                                                        dacVar11 = dacVar12;
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        tg4.g(e, true);
                                                        z6 = z2;
                                                        z7 = z3;
                                                        i19 = i4;
                                                        dacVar6 = dacVar2;
                                                        i17 = i3 + 1;
                                                        dacVar5 = dacVar;
                                                        size = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str7 != null) {
                                                    String replace = x9cVar.key.replace("️", "");
                                                    si7 si7Var = new si7();
                                                    si7Var.a = j2;
                                                    si7Var.b = j;
                                                    si7Var.c = Base64.decode(str7, 8);
                                                    hashMap2.put(replace, si7Var);
                                                }
                                            } else {
                                                i3 = i17;
                                                i4 = i19;
                                                dacVar2 = dacVar6;
                                                z3 = z7;
                                                i14 = size11;
                                                i15 = i39;
                                            }
                                            i39 = i15 + 1;
                                            dacVar10 = dacVar4;
                                            size11 = i14;
                                            size = i2;
                                            z6 = z2;
                                            i17 = i3;
                                            z7 = z3;
                                            i19 = i4;
                                            dacVar6 = dacVar2;
                                        } catch (Exception e7) {
                                            e = e7;
                                            i3 = i17;
                                            i4 = i19;
                                            dacVar2 = dacVar6;
                                            z3 = z7;
                                            tg4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i19 = i4;
                                            dacVar6 = dacVar2;
                                            i17 = i3 + 1;
                                            dacVar5 = dacVar;
                                            size = i2;
                                        }
                                    }
                                }
                                i2 = size;
                                z2 = z6;
                                i3 = i17;
                                i4 = i19;
                                dacVar2 = dacVar6;
                                z3 = z7;
                            } catch (Exception e8) {
                                e = e8;
                                i2 = size;
                            }
                            if (!this.H3.equals(hashMap2)) {
                                this.H3 = hashMap2;
                                SerializedData serializedData3 = new SerializedData();
                                serializedData3.writeInt32(this.H3.size());
                                for (Map.Entry entry2 : this.H3.entrySet()) {
                                    serializedData3.writeString((String) entry2.getKey());
                                    si7 si7Var2 = (si7) entry2.getValue();
                                    serializedData3.writeInt64(si7Var2.a);
                                    serializedData3.writeInt64(si7Var2.b);
                                    serializedData3.writeByteArray(si7Var2.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                dacVar6 = dacVar2;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        case 22:
                            HashSet hashSet5 = new HashSet();
                            y9c y9cVar32 = x9cVar2.value;
                            if (y9cVar32 instanceof z9c) {
                                z9c z9cVar9 = (z9c) y9cVar32;
                                int size13 = z9cVar9.value.size();
                                int i42 = 0;
                                while (i42 < size13) {
                                    y9c y9cVar33 = z9cVar9.value.get(i42);
                                    dac dacVar13 = dacVar5;
                                    if (y9cVar33 instanceof eac) {
                                        hashSet5.add(((eac) y9cVar33).value.toLowerCase());
                                    }
                                    i42++;
                                    dacVar5 = dacVar13;
                                }
                            }
                            dacVar = dacVar5;
                            if (!this.S3.equals(hashSet5)) {
                                this.S3 = hashSet5;
                                edit.putStringSet("starrefStartParamPrefixes", hashSet5);
                                i2 = size;
                                i3 = i17;
                                z6 = true;
                                break;
                            }
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                        default:
                            dacVar = dacVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            dacVar2 = dacVar6;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            dacVar6 = dacVar2;
                            break;
                    }
                    i17 = i3 + 1;
                    dacVar5 = dacVar;
                    size = i2;
                }
                boolean z8 = z6;
                int i43 = i19;
                dac dacVar14 = dacVar6;
                boolean z9 = z7;
                if (i18 != this.M3) {
                    this.M3 = i18;
                    edit.putInt("transcribeAudioTrialWeeklyNumber", i18);
                    if (this.O3 <= 0) {
                        if (i43 != 0) {
                            i = i43;
                        } else {
                            i = i43;
                        }
                        this.O3 = i18;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i18);
                        z = true;
                    } else {
                        i = i43;
                    }
                    if (this.O3 > i18) {
                        this.O3 = i18;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i18);
                    }
                    z = true;
                } else {
                    i = i43;
                    z = z8;
                }
                if (i != this.N3) {
                    this.N3 = i;
                    edit.putInt("transcribeAudioTrialCooldownUntil", i);
                    nm.h3(new sd7(this, (byte) 8));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    nm.h3(new sd7(this, (byte) 23));
                }
                if (dacVar14 != null) {
                    for (int i44 = 0; i44 < dacVar14.value.size(); i44++) {
                        x9c x9cVar7 = dacVar14.value.get(i44);
                        if ("settings_mask".equals(x9cVar7.key)) {
                            y9c y9cVar34 = x9cVar7.value;
                            if (y9cVar34 instanceof z9c) {
                                ArrayList<y9c> arrayList5 = ((z9c) y9cVar34).value;
                                try {
                                    crh.a = (int) ((cac) arrayList5.get(0)).value;
                                    crh.b = (int) ((cac) arrayList5.get(1)).value;
                                    crh.c = (int) ((cac) arrayList5.get(2)).value;
                                } catch (Exception e9) {
                                    tg4.g(e9, true);
                                }
                            }
                        }
                        if ("battery_low".equals(x9cVar7.key)) {
                            y9c y9cVar35 = x9cVar7.value;
                            if (y9cVar35 instanceof z9c) {
                                ArrayList<y9c> arrayList6 = ((z9c) y9cVar35).value;
                                try {
                                    crh.d = (int) ((cac) arrayList6.get(0)).value;
                                    crh.e = (int) ((cac) arrayList6.get(1)).value;
                                    crh.f = (int) ((cac) arrayList6.get(2)).value;
                                } catch (Exception e10) {
                                    tg4.g(e10, true);
                                }
                            }
                        }
                    }
                    crh.g();
                }
                this.r4.b();
                if (z9) {
                    nm.h3(new sd7(this, (byte) 24));
                }
                Utilities.d.b(new zsa(eta.n(this.currentAccount), (byte) 2));
            }
        }
        nm.r(this.F4);
        nm.i3(this.F4, 240010L);
    }

    public final void a4(final ebd ebdVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() { // from class: mf7
            /* JADX WARN: Code restructure failed: missing block: B:185:0x048a, code lost:
            
                if (r9 == r3.id) goto L198;
             */
            /* JADX WARN: Code restructure failed: missing block: B:64:0x0183, code lost:
            
                if (r8 == (-r0.id)) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:78:0x0196, code lost:
            
                if (r0.migrated_to != null) goto L71;
             */
            /* JADX WARN: Removed duplicated region for block: B:199:0x04f0  */
            /* JADX WARN: Removed duplicated region for block: B:203:0x051c  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x051f  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x04f5  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01c5  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z4;
                SparseArray sparseArray;
                xo6 xo6Var;
                ebd ebdVar2;
                xo6 xo6Var2;
                SparseArray sparseArray2;
                TLRPC.Message message;
                byte b;
                int i5;
                xo6 xo6Var3;
                ConcurrentHashMap concurrentHashMap;
                ConcurrentHashMap concurrentHashMap2;
                xo6 xo6Var4;
                boolean z6;
                xo6 xo6Var5;
                xo6 xo6Var6;
                ConcurrentHashMap concurrentHashMap3;
                xo6 xo6Var7;
                ConcurrentHashMap concurrentHashMap4;
                SparseArray sparseArray3;
                xo6 xo6Var8;
                int i6;
                xo6 xo6Var9;
                boolean z7;
                tub tubVar;
                ConcurrentHashMap concurrentHashMap5;
                byte b2;
                xo6 xo6Var10;
                TLRPC.Message message2;
                int i7;
                ebd ebdVar3;
                int i8;
                byte b3;
                long j;
                long j2;
                long j3;
                int i9;
                int i10;
                SparseArray sparseArray4;
                long j4;
                long j5;
                int i11;
                SparseArray sparseArray5;
                long j6;
                int i12;
                long j7;
                int i13;
                int i14;
                xo6 xo6Var11;
                xo6 xo6Var12;
                xo6 xo6Var13;
                ArrayList arrayList3;
                int i15;
                final gj7 gj7Var = gj7.this;
                final int i16 = i;
                final byte b4 = i4;
                final ebd ebdVar4 = ebdVar;
                final boolean z8 = z3;
                final ArrayList arrayList4 = arrayList2;
                final boolean z9 = z;
                final int i17 = i3;
                ArrayList arrayList5 = arrayList;
                int i18 = i2;
                boolean z10 = z2;
                ConcurrentHashMap concurrentHashMap6 = gj7Var.V;
                ConcurrentHashMap concurrentHashMap7 = gj7Var.U;
                boolean z11 = gj7Var.L4;
                byte b5 = 2;
                if (gj7Var.g2) {
                    z4 = z10;
                } else {
                    z4 = z10;
                    xo6 xo6Var14 = null;
                    Utilities.d.b(new bi7(gj7Var, xo6Var14, xo6Var14, b5));
                    gj7Var.g2 = true;
                }
                if (y21.a) {
                    StringBuilder p = du2.p("loaded folderId ", i16, " loadType ", b4, " count ");
                    p.append(ebdVar4.dialogs.size());
                    tg4.b(p.toString());
                }
                boolean z12 = b4 == z11 || b4 == 4;
                if (!z12 && !z8) {
                    gj7Var.o(ebdVar4.dialogs);
                }
                if (b4 == 4 && ebdVar4.dialogs.isEmpty()) {
                    nm.h3(new sd7(gj7Var, (byte) 28));
                    return;
                }
                final long[] g = gj7Var.getUserConfig().g(i16);
                if (b4 == z11 && ebdVar4.dialogs.size() == 0) {
                    nm.h3(new Runnable() { // from class: pg7
                        @Override // java.lang.Runnable
                        public final void run() {
                            gj7 gj7Var2 = gj7.this;
                            SparseBooleanArray sparseBooleanArray = gj7Var2.a2;
                            SparseBooleanArray sparseBooleanArray2 = gj7Var2.Z1;
                            gj7Var2.q4(ebdVar4.users, true);
                            ArrayList arrayList6 = arrayList4;
                            if (arrayList6 != null) {
                                for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                    long j8 = ((rzc) arrayList6.get(i19)).id;
                                    gj7Var2.g1.k(j8, (rzc) arrayList6.get(i19));
                                    gj7Var2.o4.O(j8);
                                }
                            }
                            SparseBooleanArray sparseBooleanArray3 = gj7Var2.Y1;
                            int i20 = i16;
                            sparseBooleanArray3.put(i20, false);
                            if (z9) {
                                sparseBooleanArray2.put(i20, false);
                                sparseBooleanArray.put(i20, false);
                            } else if (g[0] == 2147483647L) {
                                if (i20 == 0) {
                                    gj7Var2.R = TLObject.FLAG_31;
                                }
                                sparseBooleanArray2.put(i20, true);
                                sparseBooleanArray.put(i20, true);
                            } else {
                                gj7Var2.i3(i20, 0, i17, false, null);
                            }
                            gj7Var2.getNotificationCenter().k(yv7.r, new Object[0]);
                        }
                    });
                    return;
                }
                long[] jArr = g;
                ArrayList arrayList6 = arrayList5;
                int i19 = i16;
                xo6 xo6Var15 = new xo6();
                xo6 xo6Var16 = new xo6();
                xo6 xo6Var17 = new xo6();
                xo6 xo6Var18 = new xo6();
                int i20 = 0;
                while (i20 < ebdVar4.users.size()) {
                    qzc qzcVar = ebdVar4.users.get(i20);
                    xo6Var17.k(qzcVar.id, qzcVar);
                    i20++;
                    concurrentHashMap6 = concurrentHashMap6;
                    concurrentHashMap7 = concurrentHashMap7;
                }
                ConcurrentHashMap concurrentHashMap8 = concurrentHashMap6;
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap7;
                int i21 = 0;
                xo6 xo6Var19 = xo6Var17;
                while (i21 < ebdVar4.chats.size()) {
                    tub tubVar2 = ebdVar4.chats.get(i21);
                    xo6Var18.k(tubVar2.id, tubVar2);
                    i21++;
                    jArr = jArr;
                    xo6Var19 = xo6Var19;
                }
                long[] jArr2 = jArr;
                xo6 xo6Var20 = xo6Var19;
                if (arrayList6 != null) {
                    sparseArray = new SparseArray();
                    int size = arrayList6.size();
                    for (int i22 = 0; i22 < size; i22++) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(i22);
                        sparseArray.put(encryptedChat.id, encryptedChat);
                    }
                } else {
                    sparseArray = null;
                }
                if (b4 == z11) {
                    gj7Var.X1.put(i19, i18 + i17);
                }
                ArrayList arrayList7 = new ArrayList();
                TLRPC.Message message3 = null;
                int i23 = 0;
                xo6 xo6Var21 = xo6Var18;
                while (i23 < ebdVar4.messages.size()) {
                    TLRPC.Message message4 = ebdVar4.messages.get(i23);
                    ArrayList arrayList8 = arrayList6;
                    int i24 = message4.date;
                    xo6 xo6Var22 = xo6Var15;
                    if (i24 == 0) {
                        i15 = i23;
                        xo6Var12 = xo6Var21;
                        xo6Var13 = xo6Var20;
                    } else {
                        if (message3 == null || i24 < message3.date) {
                            message3 = message4;
                        }
                        cic cicVar = message4.peer_id;
                        int i25 = i23;
                        TLRPC.Message message5 = message3;
                        long j8 = cicVar.channel_id;
                        if (j8 != 0) {
                            tub tubVar3 = (tub) xo6Var21.f(j8);
                            if (tubVar3 != null && tubVar3.left) {
                                long j9 = gj7Var.x2;
                                if (j9 != 0) {
                                }
                                i15 = i25;
                                xo6Var12 = xo6Var21;
                                xo6Var13 = xo6Var20;
                            }
                            xo6Var12 = xo6Var21;
                            xa7 xa7Var = new xa7(gj7Var.currentAccount, message4, xo6Var20, xo6Var12, false, false);
                            xo6Var13 = xo6Var20;
                            arrayList7.add(xa7Var);
                            long E0 = xa7.E0(xa7Var.k);
                            arrayList3 = (ArrayList) xo6Var16.f(E0);
                            if (arrayList3 != null) {
                                i15 = i25;
                                arrayList3 = new ArrayList(1);
                            } else {
                                i15 = i25;
                            }
                            arrayList3.add(xa7Var);
                            xo6Var16.k(E0, arrayList3);
                        } else {
                            long j10 = cicVar.chat_id;
                            if (j10 != 0) {
                                tub tubVar4 = (tub) xo6Var21.f(j10);
                                if (tubVar4 != null) {
                                }
                            }
                            xo6Var12 = xo6Var21;
                            xa7 xa7Var2 = new xa7(gj7Var.currentAccount, message4, xo6Var20, xo6Var12, false, false);
                            xo6Var13 = xo6Var20;
                            arrayList7.add(xa7Var2);
                            long E02 = xa7.E0(xa7Var2.k);
                            arrayList3 = (ArrayList) xo6Var16.f(E02);
                            if (arrayList3 != null) {
                            }
                            arrayList3.add(xa7Var2);
                            xo6Var16.k(E02, arrayList3);
                        }
                        message3 = message5;
                    }
                    i23 = i15 + 1;
                    xo6Var20 = xo6Var13;
                    xo6Var21 = xo6Var12;
                    arrayList6 = arrayList8;
                    xo6Var15 = xo6Var22;
                }
                final ArrayList arrayList9 = arrayList6;
                xo6 xo6Var23 = xo6Var15;
                xo6 xo6Var24 = xo6Var21;
                xo6 xo6Var25 = xo6Var20;
                if (z8 || z4 || jArr2[0] == -1 || b4 != 0) {
                    xo6Var = xo6Var25;
                    ebdVar2 = ebdVar4;
                    xo6Var2 = xo6Var16;
                    sparseArray2 = sparseArray;
                    message = message3;
                    b = z11 ? 1 : 0;
                    i5 = i18;
                    xo6Var3 = xo6Var24;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    xo6Var4 = xo6Var23;
                    z6 = true;
                } else {
                    int m = gj7Var.getUserConfig().m(i19);
                    z6 = true;
                    int size2 = ebdVar4.dialogs.size() - 1;
                    TLRPC.Message message6 = null;
                    xo6 xo6Var26 = xo6Var16;
                    while (size2 >= 0 && message6 == null) {
                        yxb yxbVar = ebdVar4.dialogs.get(size2);
                        if (yxbVar.pinned || yxbVar.top_message == 0) {
                            i13 = m;
                            i14 = i19;
                        } else {
                            long n = fj3.n(yxbVar.peer);
                            i13 = m;
                            i14 = i19;
                            int i26 = 0;
                            xo6Var26 = xo6Var26;
                            while (i26 < ebdVar4.messages.size()) {
                                TLRPC.Message message7 = ebdVar4.messages.get(i26);
                                int i27 = i26;
                                xo6Var11 = xo6Var26;
                                if (message7.id == yxbVar.top_message && message7.date != 0 && xa7.E0(message7) == n) {
                                    message6 = message7;
                                    break;
                                } else {
                                    i26 = i27 + 1;
                                    xo6Var26 = xo6Var11;
                                }
                            }
                        }
                        xo6Var11 = xo6Var26;
                        size2--;
                        m = i13;
                        i19 = i14;
                        xo6Var26 = xo6Var11;
                    }
                    int i28 = m;
                    int i29 = i19;
                    xo6 xo6Var27 = xo6Var26;
                    TLRPC.Message message8 = message6 == null ? message3 : message6;
                    if (message8 == null || message8.id == jArr2[0]) {
                        SparseArray sparseArray6 = sparseArray;
                        ebdVar3 = ebdVar4;
                        i8 = Integer.MAX_VALUE;
                        message = message3;
                        b3 = z11 ? 1 : 0;
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                        i9 = i28;
                        i10 = 0;
                        sparseArray4 = sparseArray6;
                        j4 = 0;
                    } else {
                        int size3 = ebdVar4.dialogs.size() + i28;
                        int i30 = message8.id;
                        int i31 = message8.date;
                        long j11 = message8.peer_id.channel_id;
                        if (j11 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= ebdVar4.chats.size()) {
                                    i12 = size3;
                                    j7 = 0;
                                    break;
                                }
                                tub tubVar5 = ebdVar4.chats.get(i32);
                                int i33 = i32;
                                i12 = size3;
                                if (tubVar5.id == j11) {
                                    j7 = tubVar5.access_hash;
                                    break;
                                } else {
                                    i32 = i33 + 1;
                                    size3 = i12;
                                }
                            }
                            ebdVar3 = ebdVar4;
                            sparseArray4 = sparseArray;
                            message = message3;
                            b3 = z11 ? 1 : 0;
                            j2 = j11;
                            j4 = 0;
                            long j12 = j7;
                            i8 = i30;
                            i10 = i31;
                            i9 = i12;
                            j = 0;
                            j3 = j12;
                        } else {
                            cic cicVar2 = message3.peer_id;
                            long j13 = cicVar2.chat_id;
                            if (j13 != 0) {
                                int i34 = 0;
                                while (true) {
                                    if (i34 >= ebdVar4.chats.size()) {
                                        i11 = i30;
                                        sparseArray5 = sparseArray;
                                        j6 = 0;
                                        break;
                                    }
                                    tub tubVar6 = ebdVar4.chats.get(i34);
                                    i11 = i30;
                                    sparseArray5 = sparseArray;
                                    if (tubVar6.id == j13) {
                                        j6 = tubVar6.access_hash;
                                        break;
                                    } else {
                                        i34++;
                                        sparseArray = sparseArray5;
                                        i30 = i11;
                                    }
                                }
                                ebdVar3 = ebdVar4;
                                i10 = i31;
                                sparseArray4 = sparseArray5;
                                message = message3;
                                j4 = j13;
                                j = 0;
                                int i35 = i11;
                                b3 = z11 ? 1 : 0;
                                j2 = 0;
                                long j14 = j6;
                                i9 = size3;
                                j3 = j14;
                                i8 = i35;
                            } else {
                                SparseArray sparseArray7 = sparseArray;
                                long j15 = cicVar2.user_id;
                                if (j15 != 0) {
                                    int i36 = 0;
                                    while (true) {
                                        if (i36 >= ebdVar4.users.size()) {
                                            j5 = 0;
                                            break;
                                        }
                                        qzc qzcVar2 = ebdVar4.users.get(i36);
                                        if (qzcVar2.id == j15) {
                                            j5 = qzcVar2.access_hash;
                                            break;
                                        }
                                        i36++;
                                    }
                                    ebdVar3 = ebdVar4;
                                    sparseArray4 = sparseArray7;
                                    message = message3;
                                    j4 = 0;
                                    long j16 = j5;
                                    i10 = i31;
                                    j = j15;
                                    i9 = size3;
                                    i8 = i30;
                                    j3 = j16;
                                    b3 = z11 ? 1 : 0;
                                    j2 = 0;
                                } else {
                                    ebdVar3 = ebdVar4;
                                    i10 = i31;
                                    sparseArray4 = sparseArray7;
                                    message = message3;
                                    i9 = size3;
                                    i8 = i30;
                                    j = 0;
                                    j4 = 0;
                                    j3 = 0;
                                    b3 = z11 ? 1 : 0;
                                    j2 = 0;
                                }
                            }
                        }
                    }
                    xo6Var = xo6Var25;
                    i5 = i18;
                    b = b3;
                    sparseArray2 = sparseArray4;
                    xo6Var3 = xo6Var24;
                    xo6Var2 = xo6Var27;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    xo6Var4 = xo6Var23;
                    ebdVar2 = ebdVar3;
                    gj7Var.getUserConfig().w(i29, i8, i10, j, j4, j2, j3);
                    i19 = i29;
                    gj7Var.getUserConfig().y(i19, i9);
                    gj7Var.getUserConfig().u(false);
                }
                final ArrayList arrayList10 = new ArrayList();
                final ebd ebdVar5 = ebdVar2;
                int i37 = 0;
                while (i37 < ebdVar5.dialogs.size()) {
                    yxb yxbVar2 = ebdVar5.dialogs.get(i37);
                    fj3.w(yxbVar2);
                    long j17 = yxbVar2.id;
                    if (j17 == 0) {
                        i6 = i19;
                        concurrentHashMap5 = concurrentHashMap2;
                        b2 = b;
                        xo6Var10 = xo6Var4;
                        xo6Var8 = xo6Var2;
                        xo6Var9 = xo6Var3;
                        sparseArray3 = sparseArray2;
                    } else {
                        sparseArray3 = sparseArray2;
                        if (fj3.B(j17) && sparseArray3 != null && sparseArray3.get((int) (yxbVar2.id & 4294967295L)) == null) {
                            i6 = i19;
                            concurrentHashMap5 = concurrentHashMap2;
                            b2 = b;
                            xo6Var10 = xo6Var4;
                            xo6Var8 = xo6Var2;
                            xo6Var9 = xo6Var3;
                        } else {
                            long j18 = gj7Var.x2;
                            if (j18 != 0 && j18 == yxbVar2.id) {
                                gj7Var.v2 = yxbVar2;
                            }
                            if (yxbVar2.last_message_date == 0) {
                                xo6Var8 = xo6Var2;
                                ArrayList arrayList11 = (ArrayList) xo6Var8.f(yxbVar2.id);
                                if (arrayList11 != null) {
                                    int i38 = Integer.MIN_VALUE;
                                    for (int i39 = 0; i39 < arrayList11.size(); i39++) {
                                        xa7 xa7Var3 = (xa7) arrayList11.get(i39);
                                        if (xa7Var3 != null && (message2 = xa7Var3.k) != null && (i7 = message2.date) > i38) {
                                            i38 = i7;
                                        }
                                    }
                                    if (i38 > Integer.MIN_VALUE) {
                                        yxbVar2.last_message_date = i38;
                                    }
                                }
                            } else {
                                xo6Var8 = xo6Var2;
                            }
                            boolean x = fj3.x(yxbVar2);
                            long j19 = yxbVar2.id;
                            if (x) {
                                xo6Var9 = xo6Var3;
                                tub tubVar7 = (tub) xo6Var9.f(-j19);
                                if (tubVar7 != null) {
                                    z7 = tubVar7.megagroup;
                                    if (pe2.r0(tubVar7)) {
                                        long j20 = gj7Var.x2;
                                        i6 = i19;
                                        if (j20 != 0) {
                                        }
                                        concurrentHashMap5 = concurrentHashMap2;
                                        b2 = b;
                                        xo6Var10 = xo6Var4;
                                    } else {
                                        i6 = i19;
                                    }
                                } else {
                                    i6 = i19;
                                    z7 = z6;
                                }
                                gj7Var.U0.put(-yxbVar2.id, yxbVar2.pts);
                                xo6Var10 = xo6Var4;
                                xo6Var10.k(yxbVar2.id, yxbVar2);
                                byte b6 = b;
                                if (z7 && b4 == b6 && ((yxbVar2.read_outbox_max_id == 0 || yxbVar2.read_inbox_max_id == 0) && yxbVar2.top_message != 0)) {
                                    arrayList10.add(yxbVar2);
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                Integer num = (Integer) concurrentHashMap5.get(Long.valueOf(yxbVar2.id));
                                b2 = b6;
                                concurrentHashMap5.put(Long.valueOf(yxbVar2.id), Integer.valueOf(Math.max((num != null ? 0 : num).intValue(), yxbVar2.read_inbox_max_id)));
                                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar2.id));
                                concurrentHashMap.put(Long.valueOf(yxbVar2.id), Integer.valueOf(Math.max((num2 != null ? 0 : num2).intValue(), yxbVar2.read_outbox_max_id)));
                            } else {
                                i6 = i19;
                                xo6Var9 = xo6Var3;
                                if (!fj3.y(j19) || (tubVar = (tub) xo6Var9.f(-yxbVar2.id)) == null || (tubVar.migrated_to == null && !pe2.r0(tubVar))) {
                                    z7 = z6;
                                    xo6Var10 = xo6Var4;
                                    xo6Var10.k(yxbVar2.id, yxbVar2);
                                    byte b62 = b;
                                    if (z7) {
                                        arrayList10.add(yxbVar2);
                                    }
                                    concurrentHashMap5 = concurrentHashMap2;
                                    Integer num3 = (Integer) concurrentHashMap5.get(Long.valueOf(yxbVar2.id));
                                    b2 = b62;
                                    concurrentHashMap5.put(Long.valueOf(yxbVar2.id), Integer.valueOf(Math.max((num3 != null ? 0 : num3).intValue(), yxbVar2.read_inbox_max_id)));
                                    Integer num22 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar2.id));
                                    concurrentHashMap.put(Long.valueOf(yxbVar2.id), Integer.valueOf(Math.max((num22 != null ? 0 : num22).intValue(), yxbVar2.read_outbox_max_id)));
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                b2 = b;
                                xo6Var10 = xo6Var4;
                            }
                        }
                    }
                    i37++;
                    concurrentHashMap2 = concurrentHashMap5;
                    xo6Var2 = xo6Var8;
                    sparseArray2 = sparseArray3;
                    xo6Var4 = xo6Var10;
                    xo6Var3 = xo6Var9;
                    i19 = i6;
                    b = b2;
                }
                final int i40 = i19;
                ConcurrentHashMap concurrentHashMap10 = concurrentHashMap2;
                final xo6 xo6Var28 = xo6Var4;
                xo6 xo6Var29 = xo6Var2;
                final xo6 xo6Var30 = xo6Var3;
                if (z12) {
                    xo6Var5 = xo6Var29;
                } else {
                    xt5.T(ebdVar5.messages);
                    int i41 = 0;
                    while (i41 < ebdVar5.messages.size()) {
                        TLRPC.Message message9 = ebdVar5.messages.get(i41);
                        ibc ibcVar = message9.action;
                        if (ibcVar instanceof wbc) {
                            xo6Var6 = xo6Var;
                            qzc qzcVar3 = (qzc) xo6Var6.f(ibcVar.user_id);
                            if (qzcVar3 != null && qzcVar3.bot) {
                                message9.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                message9.flags |= 64;
                            }
                        } else {
                            xo6Var6 = xo6Var;
                        }
                        ibc ibcVar2 = message9.action;
                        if ((ibcVar2 instanceof ecc) || (ibcVar2 instanceof obc)) {
                            concurrentHashMap3 = concurrentHashMap10;
                            xo6Var7 = xo6Var29;
                            xo6Var = xo6Var6;
                            message9.unread = false;
                            message9.media_unread = false;
                        } else {
                            if (message9.out) {
                                concurrentHashMap3 = concurrentHashMap10;
                                concurrentHashMap4 = concurrentHashMap;
                            } else {
                                concurrentHashMap4 = concurrentHashMap10;
                                concurrentHashMap3 = concurrentHashMap4;
                            }
                            Integer num4 = (Integer) concurrentHashMap4.get(Long.valueOf(message9.dialog_id));
                            if (num4 == null) {
                                xo6Var7 = xo6Var29;
                                xo6Var = xo6Var6;
                                num4 = Integer.valueOf(gj7Var.getMessagesStorage().V(message9.dialog_id, message9.out));
                                concurrentHashMap4.put(Long.valueOf(message9.dialog_id), num4);
                            } else {
                                xo6Var7 = xo6Var29;
                                xo6Var = xo6Var6;
                            }
                            message9.unread = num4.intValue() < message9.id ? z6 : false;
                        }
                        i41++;
                        xo6Var29 = xo6Var7;
                        concurrentHashMap10 = concurrentHashMap3;
                    }
                    xo6Var5 = xo6Var29;
                    gj7Var.getMessagesStorage().i1(ebdVar5, b4 == gj7Var.N4 ? 3 : 0);
                }
                if (b4 == gj7Var.M4) {
                    tub tubVar8 = ebdVar5.chats.get(0);
                    gj7Var.K0(tubVar8.id);
                    nm.h3(new he7(gj7Var, tubVar8, (byte) 2));
                }
                final boolean z13 = z4;
                final boolean z14 = z12;
                final TLRPC.Message message10 = message;
                final xo6 xo6Var31 = xo6Var5;
                final int i42 = i5;
                nm.h3(new Runnable() { // from class: qg7
                    /* JADX WARN: Code restructure failed: missing block: B:112:0x02e0, code lost:
                    
                        if (r14.size() == r8.size()) goto L140;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:277:0x045d  */
                    /* JADX WARN: Removed duplicated region for block: B:297:0x04bf  */
                    /* JADX WARN: Removed duplicated region for block: B:311:0x05a9  */
                    /* JADX WARN: Removed duplicated region for block: B:319:0x05d4  */
                    /* JADX WARN: Removed duplicated region for block: B:333:0x05fe A[ORIG_RETURN, RETURN] */
                    /* JADX WARN: Removed duplicated region for block: B:344:0x04dc  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int i43;
                        byte b7;
                        byte b8;
                        boolean z15;
                        SparseBooleanArray sparseBooleanArray;
                        int i44;
                        ebd ebdVar6;
                        long j21;
                        gj7 gj7Var2;
                        long j22;
                        ArrayList arrayList12;
                        gj7 gj7Var3;
                        p5c v5cVar;
                        SparseBooleanArray sparseBooleanArray2;
                        int i45;
                        int i46;
                        ebd ebdVar7;
                        int i47;
                        xo6 xo6Var32;
                        ArrayList arrayList13;
                        byte b9;
                        xo6 xo6Var33;
                        xo6 xo6Var34;
                        int i48;
                        int i49;
                        int i50;
                        ArrayList arrayList14;
                        int i51;
                        int i52;
                        xo6 xo6Var35;
                        gj7 gj7Var4 = gj7.this;
                        SparseBooleanArray sparseBooleanArray3 = gj7Var4.a2;
                        byte b10 = gj7Var4.M4;
                        byte b11 = gj7Var4.N4;
                        SparseBooleanArray sparseBooleanArray4 = gj7Var4.Z1;
                        xo6 xo6Var36 = gj7Var4.X;
                        ArrayList arrayList15 = gj7Var4.y;
                        xo6 xo6Var37 = gj7Var4.Y;
                        SparseArray sparseArray8 = gj7Var4.a0;
                        xo6 xo6Var38 = gj7Var4.W;
                        i0f i0fVar = gj7Var4.o4;
                        byte b12 = b4;
                        if (b12 == 4) {
                            gj7Var4.S = true;
                        } else {
                            TLRPC.Message message11 = message10;
                            if (message11 != null) {
                                gj7Var4.R = Math.min(gj7Var4.R, message11.date);
                            } else {
                                gj7Var4.R = TLObject.FLAG_31;
                            }
                        }
                        boolean z16 = z14;
                        ebd ebdVar8 = ebdVar5;
                        if (!z16) {
                            gj7Var4.n(ebdVar8.dialogs);
                            gj7Var4.getMediaDataController().N0();
                        }
                        gj7Var4.q4(ebdVar8.users, z16);
                        gj7Var4.j4(ebdVar8.chats, z16);
                        ArrayList arrayList16 = arrayList4;
                        if (arrayList16 != null) {
                            int i53 = 0;
                            while (i53 < arrayList16.size()) {
                                SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                                long j23 = ((rzc) arrayList16.get(i53)).id;
                                gj7Var4.g1.k(j23, (rzc) arrayList16.get(i53));
                                i0fVar.O(j23);
                                i53++;
                                sparseBooleanArray4 = sparseBooleanArray5;
                                xo6Var37 = xo6Var37;
                                arrayList16 = arrayList16;
                            }
                        }
                        SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                        xo6 xo6Var39 = xo6Var37;
                        ArrayList arrayList17 = arrayList9;
                        if (arrayList17 != null) {
                            for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList17.get(i54);
                                if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                    int i55 = encryptedChat2.layer;
                                    Typeface typeface = nm.a;
                                    if ((i55 & 65535) < 151) {
                                        gj7Var4.getSecretChatHelper().w(encryptedChat2, null);
                                    }
                                }
                                gj7Var4.m4(encryptedChat2, true);
                            }
                        }
                        boolean z17 = z13;
                        int i56 = i40;
                        if (!z17 && b12 != b11 && b12 != b10 && b12 != 4) {
                            gj7Var4.Y1.put(i56, false);
                        }
                        gj7Var4.W1 = true;
                        int i57 = (!z17 || arrayList15.isEmpty()) ? 0 : ((yxb) h50.g(1, arrayList15)).last_message_date;
                        int i58 = 0;
                        int i59 = 0;
                        boolean z18 = false;
                        while (true) {
                            xo6 xo6Var40 = xo6Var28;
                            i43 = i58;
                            b7 = b10;
                            b8 = b11;
                            if (i59 >= xo6Var40.m()) {
                                break;
                            }
                            long j24 = xo6Var40.j(i59);
                            yxb yxbVar3 = (yxb) xo6Var40.n(i59);
                            yxb yxbVar4 = (yxb) xo6Var38.f(j24);
                            if (!z17 || yxbVar4 == null) {
                                i45 = i59;
                            } else {
                                i45 = i59;
                                yxbVar4.folder_id = yxbVar3.folder_id;
                            }
                            if (!z17 || i57 == 0 || yxbVar3.last_message_date >= i57) {
                                if (z16) {
                                    i46 = i57;
                                    ebdVar7 = ebdVar8;
                                } else {
                                    ebdVar7 = ebdVar8;
                                    i46 = i57;
                                    gj7Var4.getMediaDataController().D1(yxbVar3.id, 0L, yxbVar3.draft);
                                    if (yxbVar3.draft instanceof nyb) {
                                        gj7Var4.getMediaDataController().V1(yxbVar3.id, 0L, yxbVar3.draft, null, false);
                                    }
                                }
                                int i60 = yxbVar3.folder_id != i56 ? i43 + 1 : i43;
                                ArrayList arrayList18 = (ArrayList) xo6Var31.f(yxbVar3.id);
                                if (yxbVar4 == null) {
                                    xo6Var38.k(j24, yxbVar3);
                                    xo6Var36.k(j24, arrayList18);
                                    if (arrayList18 != null) {
                                        int i61 = 0;
                                        while (i61 < arrayList18.size()) {
                                            xa7 xa7Var4 = (xa7) arrayList18.get(i61);
                                            if (xa7Var4 != null && xa7Var4.k.peer_id.channel_id == 0) {
                                                sparseArray8.put(xa7Var4.j1(), xa7Var4);
                                                long j25 = xa7Var4.k.random_id;
                                                if (j25 != 0) {
                                                    i52 = i56;
                                                    xo6Var35 = xo6Var39;
                                                    xo6Var35.k(j25, xa7Var4);
                                                    i61++;
                                                    xo6Var39 = xo6Var35;
                                                    i56 = i52;
                                                }
                                            }
                                            i52 = i56;
                                            xo6Var35 = xo6Var39;
                                            i61++;
                                            xo6Var39 = xo6Var35;
                                            i56 = i52;
                                        }
                                    }
                                    i47 = i56;
                                    xo6Var32 = xo6Var39;
                                    if (i0fVar.w(j24)) {
                                        i0fVar.e(j24);
                                    }
                                    xo6Var33 = xo6Var36;
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    i58 = i60;
                                    z18 = true;
                                } else {
                                    i47 = i56;
                                    xo6Var32 = xo6Var39;
                                    if (!z16) {
                                        yxbVar4.notify_settings = yxbVar3.notify_settings;
                                    }
                                    yxbVar4.pinned = yxbVar3.pinned;
                                    yxbVar4.pinnedNum = yxbVar3.pinnedNum;
                                    ArrayList arrayList19 = (ArrayList) xo6Var36.f(j24);
                                    int i62 = 0;
                                    while (arrayList19 != null) {
                                        b9 = b12;
                                        if (i62 < arrayList19.size()) {
                                            if (arrayList19.get(i62) == null || !((xa7) arrayList19.get(i62)).Z) {
                                                i62++;
                                                b12 = b9;
                                            }
                                        } else if (yxbVar4.top_message <= 0) {
                                            xo6Var38.k(j24, yxbVar3);
                                            xo6Var36.k(j24, arrayList18);
                                            int i63 = 0;
                                            while (i63 < arrayList19.size()) {
                                                xa7 xa7Var5 = (xa7) arrayList19.get(i63);
                                                if (xa7Var5 == null) {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                } else {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                    if (xa7Var5.k.peer_id.channel_id == 0) {
                                                        sparseArray8.remove(xa7Var5.j1());
                                                    }
                                                    long j26 = xa7Var5.k.random_id;
                                                    if (j26 != 0) {
                                                        xo6Var32.l(j26);
                                                    }
                                                }
                                                i63 = i51 + 1;
                                                arrayList15 = arrayList14;
                                            }
                                            arrayList13 = arrayList15;
                                            if (arrayList18 != null) {
                                                int i64 = 0;
                                                while (i64 < arrayList18.size()) {
                                                    xa7 xa7Var6 = (xa7) arrayList18.get(i64);
                                                    if (xa7Var6 == null || xa7Var6.k.peer_id.channel_id != 0) {
                                                        i49 = i64;
                                                    } else {
                                                        int i65 = 0;
                                                        while (true) {
                                                            if (i65 >= arrayList19.size()) {
                                                                i49 = i64;
                                                                break;
                                                            }
                                                            xa7 xa7Var7 = (xa7) arrayList19.get(i65);
                                                            i49 = i64;
                                                            if (xa7Var7 != null) {
                                                                i50 = i65;
                                                                if (xa7Var7.j1() == xa7Var6.j1()) {
                                                                    xa7Var6.Z = xa7Var7.Z;
                                                                    break;
                                                                }
                                                            } else {
                                                                i50 = i65;
                                                            }
                                                            i65 = i50 + 1;
                                                            i64 = i49;
                                                        }
                                                        sparseArray8.put(xa7Var6.j1(), xa7Var6);
                                                        long j27 = xa7Var6.k.random_id;
                                                        if (j27 != 0) {
                                                            xo6Var32.k(j27, xa7Var6);
                                                        }
                                                    }
                                                    i64 = i49 + 1;
                                                }
                                            }
                                            if (i0fVar.w(j24)) {
                                                i0fVar.e(j24);
                                            }
                                            xo6Var33 = xo6Var36;
                                            i58 = i60;
                                        }
                                        arrayList13 = arrayList15;
                                        break;
                                    }
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    if (yxbVar3.top_message < yxbVar4.top_message) {
                                        if ((arrayList19 == null) == (arrayList18 == null)) {
                                            if (arrayList19 != null) {
                                                if (arrayList18 != null) {
                                                }
                                            }
                                            xo6Var33 = xo6Var36;
                                            i58 = i60;
                                        }
                                    }
                                    xo6Var38.k(j24, yxbVar3);
                                    xo6Var36.k(j24, arrayList18);
                                    if (arrayList19 != null) {
                                        for (int i66 = 0; i66 < arrayList19.size(); i66++) {
                                            xa7 xa7Var8 = (xa7) arrayList19.get(i66);
                                            if (xa7Var8 != null) {
                                                if (xa7Var8.k.peer_id.channel_id == 0) {
                                                    sparseArray8.remove(xa7Var8.j1());
                                                }
                                                long j28 = xa7Var8.k.random_id;
                                                if (j28 != 0) {
                                                    xo6Var32.l(j28);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList18 != null) {
                                        int i67 = 0;
                                        while (i67 < arrayList18.size()) {
                                            xa7 xa7Var9 = (xa7) arrayList18.get(i67);
                                            if (xa7Var9 == null || xa7Var9.k.peer_id.channel_id != 0) {
                                                xo6Var34 = xo6Var36;
                                                i48 = i67;
                                            } else {
                                                int i68 = 0;
                                                while (arrayList19 != null && i68 < arrayList19.size()) {
                                                    xa7 xa7Var10 = (xa7) arrayList19.get(i68);
                                                    xo6Var34 = xo6Var36;
                                                    if (xa7Var10 != null) {
                                                        i48 = i67;
                                                        if (xa7Var10.j1() == xa7Var9.j1()) {
                                                            xa7Var9.Z = xa7Var10.Z;
                                                            break;
                                                        }
                                                    } else {
                                                        i48 = i67;
                                                    }
                                                    i68++;
                                                    xo6Var36 = xo6Var34;
                                                    i67 = i48;
                                                }
                                                xo6Var34 = xo6Var36;
                                                i48 = i67;
                                                sparseArray8.put(xa7Var9.j1(), xa7Var9);
                                                long j29 = xa7Var9.k.random_id;
                                                if (j29 != 0) {
                                                    xo6Var32.k(j29, xa7Var9);
                                                }
                                            }
                                            i67 = i48 + 1;
                                            xo6Var36 = xo6Var34;
                                        }
                                    }
                                    xo6Var33 = xo6Var36;
                                    if (i0fVar.w(j24)) {
                                        i0fVar.e(j24);
                                    }
                                    i58 = i60;
                                }
                            } else {
                                i47 = i56;
                                xo6Var33 = xo6Var36;
                                i46 = i57;
                                ebdVar7 = ebdVar8;
                                xo6Var32 = xo6Var39;
                                i58 = i43;
                                arrayList13 = arrayList15;
                                b9 = b12;
                            }
                            i59 = i45 + 1;
                            arrayList15 = arrayList13;
                            b12 = b9;
                            b10 = b7;
                            b11 = b8;
                            xo6Var36 = xo6Var33;
                            ebdVar8 = ebdVar7;
                            i57 = i46;
                            xo6Var39 = xo6Var32;
                            i56 = i47;
                        }
                        int i69 = i56;
                        byte b13 = b12;
                        ebd ebdVar9 = ebdVar8;
                        long j30 = 0;
                        ArrayList arrayList20 = arrayList15;
                        arrayList20.clear();
                        int m2 = xo6Var38.m();
                        for (int i70 = 0; i70 < m2; i70++) {
                            yxb yxbVar5 = (yxb) xo6Var38.n(i70);
                            if (gj7Var4.z0.h(yxbVar5.id) < 0) {
                                arrayList20.add(yxbVar5);
                            }
                        }
                        gj7Var4.o5(z17 ? xo6Var30 : null);
                        xo6 xo6Var41 = gj7Var4.getMediaDataController().x1;
                        int m3 = xo6Var41.m();
                        int i71 = 0;
                        while (i71 < m3) {
                            long j31 = j30;
                            myb mybVar = (myb) ((xo6) xo6Var41.n(i71)).f(j31);
                            if (mybVar != null) {
                                gj7Var4.l4(xo6Var41.j(i71), mybVar);
                            }
                            i71++;
                            j30 = j31;
                        }
                        long j32 = j30;
                        int i72 = i17;
                        boolean z19 = z8;
                        if (b13 == b7 || b13 == b8 || b13 == 4 || z17) {
                            z15 = z19;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            ebdVar6 = ebdVar9;
                        } else {
                            ebdVar6 = ebdVar9;
                            z15 = z19;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            sparseBooleanArray.put(i44, (ebdVar6.dialogs.size() == 0 || ebdVar6.dialogs.size() != i72) && b13 == 0);
                            if (i43 > 0 && i43 < 20 && i44 == 0) {
                                sparseBooleanArray.put(1, true);
                                if (gj7Var4.getUserConfig().g(i44)[0] == 2147483647L) {
                                    sparseBooleanArray2 = sparseBooleanArray3;
                                    sparseBooleanArray2.put(1, true);
                                    if (!z15) {
                                        sparseBooleanArray2.put(i44, (ebdVar6.dialogs.size() == 0 || ebdVar6.dialogs.size() != i72) && b13 == 0);
                                    }
                                }
                            }
                            sparseBooleanArray2 = sparseBooleanArray3;
                            if (!z15) {
                            }
                        }
                        int m4 = gj7Var4.getUserConfig().m(i44);
                        long[] g2 = gj7Var4.getUserConfig().g(i44);
                        if (!z15 && !z17 && m4 < 400) {
                            long j33 = g2[0];
                            if (j33 != -1 && j33 != 2147483647L) {
                                j21 = j32;
                                gj7Var4.i3(i44, 0, 100, false, null);
                                gj7Var4.getNotificationCenter().k(yv7.r, new Object[0]);
                                if (!z17) {
                                    gj7Var4.getUserConfig().N = i42;
                                    gj7Var4.getUserConfig().u(false);
                                    gj7Var4.c2 = false;
                                    gj7Var4.getNotificationCenter().k(yv7.R0, new Object[0]);
                                } else if (!z18 && b13 == gj7Var4.L4 && sparseBooleanArray.get(i44)) {
                                    gj7Var4.i3(i44, 0, i72, false, null);
                                }
                                int i73 = gj7Var4.getUserConfig().N;
                                int i74 = gj7Var4.getUserConfig().O;
                                long j34 = gj7Var4.getUserConfig().P;
                                long j35 = gj7Var4.getUserConfig().Q;
                                long j36 = gj7Var4.getUserConfig().R;
                                long j37 = gj7Var4.getUserConfig().S;
                                if (!gj7Var4.c2 || i73 == -1) {
                                    gj7Var2 = gj7Var4;
                                    j22 = j21;
                                } else {
                                    gj7Var4.c2 = true;
                                    j22 = j21;
                                    ayd aydVar = new ayd();
                                    aydVar.exclude_pinned = true;
                                    aydVar.limit = 100;
                                    aydVar.offset_id = i73;
                                    aydVar.offset_date = i74;
                                    if (y21.a) {
                                        StringBuilder m5 = emb.m(i73, "start migrate with id ", " date ");
                                        gj7Var3 = gj7Var4;
                                        m5.append(ki6.D0().y0().format(i74 * 1000));
                                        tg4.b(m5.toString());
                                    } else {
                                        gj7Var3 = gj7Var4;
                                    }
                                    if (i73 == 0) {
                                        aydVar.offset_peer = new x5c();
                                    } else {
                                        if (j36 != j22) {
                                            v5cVar = new r5c();
                                            aydVar.offset_peer = v5cVar;
                                            v5cVar.channel_id = j36;
                                        } else if (j34 != j22) {
                                            v5cVar = new z5c();
                                            aydVar.offset_peer = v5cVar;
                                            v5cVar.user_id = j34;
                                        } else {
                                            v5cVar = new v5c();
                                            aydVar.offset_peer = v5cVar;
                                            v5cVar.chat_id = j35;
                                        }
                                        v5cVar.access_hash = j37;
                                    }
                                    gj7Var2 = gj7Var3;
                                    gj7Var3.getConnectionsManager().sendRequest(aydVar, new ie7(gj7Var2, i73, (byte) 2));
                                }
                                arrayList12 = arrayList10;
                                if (!arrayList12.isEmpty()) {
                                    gj7Var2.t4(arrayList12, j22);
                                }
                                if (!gj7Var2.b2 && !gj7Var2.getUserConfig().x) {
                                    gj7Var2.b2 = true;
                                    gj7Var2.getConnectionsManager().sendRequest(new zxd(), new ld7(gj7Var2, (byte) 15));
                                }
                                if (ebdVar6.dialogs == null) {
                                    for (int i75 = 0; i75 < ebdVar6.dialogs.size(); i75++) {
                                        long j38 = ebdVar6.dialogs.get(i75).id;
                                        if (gj7Var2.z2(j38) || gj7Var2.G2(j38)) {
                                            gj7Var2.m4.o(0, -j38, true);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j21 = j32;
                        gj7Var4.getNotificationCenter().k(yv7.r, new Object[0]);
                        if (!z17) {
                        }
                        int i732 = gj7Var4.getUserConfig().N;
                        int i742 = gj7Var4.getUserConfig().O;
                        long j342 = gj7Var4.getUserConfig().P;
                        long j352 = gj7Var4.getUserConfig().Q;
                        long j362 = gj7Var4.getUserConfig().R;
                        long j372 = gj7Var4.getUserConfig().S;
                        if (gj7Var4.c2) {
                        }
                        gj7Var2 = gj7Var4;
                        j22 = j21;
                        arrayList12 = arrayList10;
                        if (!arrayList12.isEmpty()) {
                        }
                        if (!gj7Var2.b2) {
                            gj7Var2.b2 = true;
                            gj7Var2.getConnectionsManager().sendRequest(new zxd(), new ld7(gj7Var2, (byte) 15));
                        }
                        if (ebdVar6.dialogs == null) {
                        }
                    }
                });
            }
        });
    }

    public final void a5(long j, int i, ArrayList arrayList, int i2, Boolean bool, ea2 ea2Var, da2 da2Var) {
        g3e g3eVar = new g3e();
        g3eVar.peer = n1(-j);
        if (i == 2 || arrayList.isEmpty()) {
            g3eVar.available_reactions = new swb();
        } else if (i == 0) {
            g3eVar.available_reactions = new rwb();
        } else {
            twb twbVar = new twb();
            g3eVar.available_reactions = twbVar;
            twbVar.reactions.addAll(arrayList);
        }
        if (bool != null) {
            g3eVar.flags |= 2;
            g3eVar.paid_enabled = bool.booleanValue();
        }
        g3eVar.flags |= 1;
        g3eVar.reactions_limit = i2;
        getConnectionsManager().sendRequest(g3eVar, new tt2(this, j, g3eVar, da2Var, ea2Var, (byte) 1));
        vub P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof wub) {
                P0.flags2 |= TLObject.FLAG_13;
            } else {
                P0.flags |= TLObject.FLAG_20;
            }
            P0.reactions_limit = i2;
            if (bool != null) {
                P0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().T1(P0, false);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, qo1 qo1Var) {
        gwd gwdVar = new gwd();
        gwdVar.peer = n1(j);
        gwdVar.flags = 12;
        gwdVar.min_date = i;
        gwdVar.max_date = i2;
        gwdVar.revoke = z;
        getConnectionsManager().sendRequest(gwdVar, new rg7(this, j, i, i2, j2, z, qo1Var));
    }

    public final cqb b1(long j) {
        G0();
        if (this.f5 == null) {
            return null;
        }
        for (int i = 0; i < this.f5.effects.size(); i++) {
            if (this.f5.effects.get(i).id == j) {
                return this.f5.effects.get(i);
            }
        }
        return null;
    }

    public final qzc b2(Long l) {
        return l.longValue() == 0 ? b6f.h(this.currentAccount).f() : (qzc) this.d.get(l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x04ac, code lost:
    
        if (r4 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04d0, code lost:
    
        r4 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x04bf, code lost:
    
        if (r4 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04ce, code lost:
    
        if (r4 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x05d1, code lost:
    
        if ((((((r7[r24] & 255) << 24) + ((r7[r54] & 255) << 16)) + ((r7[1] & 255) << 8)) + (r7[r18] & 255)) < 239) goto L265;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x064f A[EDGE_INSN: B:227:0x064f->B:228:0x064f BREAK  A[LOOP:5: B:172:0x0519->B:197:0x0643], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c A[LOOP:1: B:54:0x0144->B:56:0x014c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016a A[LOOP:2: B:59:0x0162->B:61:0x016a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0398  */
    /* JADX WARN: Type inference failed for: r10v12, types: [xa7] */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int] */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r44v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v2 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b4(final pcd pcdVar, final int i, long j, final long j2, final int i2, final int i3, final int i4, final boolean z, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final boolean z2, final int i11, long j3, final int i12, final boolean z3, final int i13, final boolean z4, final boolean z6, final wne wneVar) {
        long j4;
        long j5;
        boolean z7;
        boolean z8;
        xo6 xo6Var;
        xo6 xo6Var2;
        int i14;
        int i15;
        wne wneVar2;
        gj7 gj7Var;
        xo6 xo6Var3;
        xo6 xo6Var4;
        long j6;
        int size;
        long j7;
        long j8;
        int i16;
        xo6 xo6Var5;
        byte b;
        int i17;
        boolean z9;
        ?? r10;
        int i18;
        ?? r15;
        boolean z10;
        boolean z11;
        char c;
        int i19;
        Integer num;
        xo6 xo6Var6;
        xo6 xo6Var7;
        long j9;
        final long j10;
        long s;
        ArrayList<TLRPC.Message> arrayList;
        gj7 gj7Var2 = this;
        pcd pcdVar2 = pcdVar;
        final long j11 = j;
        if (y21.a) {
            StringBuilder sb = new StringBuilder("processLoadedMessages size ");
            sb.append(pcdVar2.messages.size());
            sb.append(" in chat ");
            sb.append(j11);
            sb.append(" topic_id ");
            sb.append(j3);
            sb.append(" count ");
            j4 = 0;
            du2.w(sb, i2, " max_id ", i3, " cache ");
            sb.append(z);
            sb.append(" guid ");
            sb.append(i5);
            sb.append(" load_type ");
            du2.w(sb, i10, " last_message_id ", i7, " index ");
            du2.w(sb, i12, " firstUnread ", i6, " unread_count ");
            du2.w(sb, i8, " last_date ", i9, " queryFromServer ");
            sb.append(z3);
            sb.append(" isTopic ");
            sb.append(z6);
            sb.append(" mode ");
            h50.q(i11, sb);
        } else {
            j4 = 0;
        }
        vne d = wne.d(wneVar, "processLoadedMessages");
        if (i11 == 0 && (arrayList = pcdVar2.messages) != null && !ss6.y("dialog_bar_replied", j11, gj7Var2.c4, false)) {
            int i20 = 0;
            while (true) {
                if (i20 >= arrayList.size()) {
                    break;
                }
                TLRPC.Message message = arrayList.get(i20);
                if (message != null && message.out && !(message instanceof TLRPC.TL_messageService) && message.peer_id != null && xa7.E0(message) == j11) {
                    gj7Var2.z3(j11);
                    break;
                }
                i20++;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (pcdVar2 instanceof qcd) {
            long j12 = -j11;
            if (i11 == 0 && j3 == j4) {
                LongSparseIntArray longSparseIntArray = gj7Var2.U0;
                if (longSparseIntArray.get(j12) == 0 && gj7Var2.getMessagesStorage().P(j12) == 0) {
                    longSparseIntArray.put(j12, pcdVar2.pts);
                    if (gj7Var2.w0.h(j12) < 0 || gj7Var2.v0.indexOfKey(j12) >= 0) {
                        j5 = j3;
                        z7 = true;
                        gj7Var2.K0(j12);
                    } else {
                        z7 = true;
                        j5 = j3;
                        L0(j12, 2, 0L, null);
                        gj7Var2 = this;
                    }
                    z8 = z7;
                    if (!z) {
                        xt5.T(pcdVar2.messages);
                    }
                    boolean z12 = (i4 == 0 || i3 != 0) ? false : z7;
                    xo6Var = new xo6();
                    xo6Var2 = new xo6();
                    for (i14 = 0; i14 < pcdVar2.users.size(); i14++) {
                        qzc qzcVar = pcdVar2.users.get(i14);
                        u0(j11, qzcVar, pcdVar2.messages);
                        xo6Var.k(qzcVar.id, qzcVar);
                    }
                    for (i15 = 0; i15 < pcdVar2.chats.size(); i15++) {
                        tub tubVar = pcdVar2.chats.get(i15);
                        u0(j11, tubVar, pcdVar2.messages);
                        xo6Var2.k(tubVar.id, tubVar);
                    }
                    xo6 xo6Var8 = gj7Var2.L1;
                    xo6 xo6Var9 = gj7Var2.K1;
                    xo6 xo6Var10 = gj7Var2.J1;
                    xo6 xo6Var11 = gj7Var2.I1;
                    xo6 xo6Var12 = gj7Var2.H1;
                    boolean z13 = z12;
                    boolean z14 = i11 == 1 ? !(i11 != 5 ? i11 != 9 ? i11 != 3 ? i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) xo6Var8.g(j11, 0L)).longValue() <= 60000 && !(z && z6)) : i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) xo6Var9.g(j5, 0L)).longValue() <= 60000 && !z) : SystemClock.elapsedRealtime() - ((Long) xo6Var10.g(j11, 0L)).longValue() <= 60000 : SystemClock.elapsedRealtime() - ((Long) xo6Var11.g(j5, 0L)).longValue() <= 60000) : SystemClock.elapsedRealtime() - ((Long) xo6Var12.g(j11, 0L)).longValue() > 60000;
                    if (fj3.B(j11) && z && z14) {
                        if (i11 == 1) {
                            xo6Var12.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 5) {
                            xo6Var11.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 9) {
                            xo6Var10.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 3) {
                            xo6Var9.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 0) {
                            xo6Var8.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i11 == 1) {
                            int size2 = pcdVar2.messages.size();
                            long j13 = 0;
                            for (int i21 = 0; i21 < size2; i21++) {
                                int i22 = pcdVar2.messages.get(i21).id;
                                if (i22 >= 0) {
                                    j13 = sy6.s(sy6.s(sy6.s(j13, i22), r6.edit_date), r6.date);
                                }
                            }
                            j10 = j13;
                            xo6Var7 = xo6Var;
                            j9 = 0;
                        } else if (i11 == 0 || i11 == 3) {
                            xo6Var7 = xo6Var;
                            j9 = 0;
                            int size3 = pcdVar2.messages.size();
                            long j14 = 0;
                            for (int i23 = 0; i23 < size3; i23++) {
                                TLRPC.Message message2 = pcdVar2.messages.get(i23);
                                if (message2.id >= 0) {
                                    long s2 = sy6.s(sy6.s(j14, Math.abs(fj3.n(message2.peer_id))), message2.id);
                                    if (message2.pinned) {
                                        s2 = sy6.s(s2, 1L);
                                    }
                                    int i24 = message2.date;
                                    if ((message2.flags & 32768) != 0) {
                                        i24 = message2.edit_date;
                                    }
                                    j14 = sy6.s(s2, i24);
                                }
                            }
                            j10 = j14;
                        } else if (i11 == 5) {
                            int size4 = pcdVar2.messages.size();
                            int i25 = 0;
                            long j15 = 0;
                            while (i25 < size4) {
                                TLRPC.Message message3 = pcdVar2.messages.get(i25);
                                int i26 = message3.id;
                                xo6 xo6Var13 = xo6Var;
                                if (i26 < 0) {
                                    s = j15;
                                } else {
                                    long s3 = sy6.s(j15, i26);
                                    s = (message3.flags & 32768) != 0 ? sy6.s(s3, message3.edit_date) : sy6.s(s3, 0L);
                                }
                                i25++;
                                j15 = s;
                                xo6Var = xo6Var13;
                            }
                            xo6Var7 = xo6Var;
                            j9 = 0;
                            j10 = j15;
                        } else {
                            xo6Var7 = xo6Var;
                            j9 = 0;
                            j10 = 0;
                        }
                        xo6Var4 = xo6Var2;
                        j6 = j9;
                        xo6Var3 = xo6Var7;
                        final long j16 = j5;
                        Runnable runnable = new Runnable() { // from class: fg7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i27 = i10;
                                boolean z15 = z3;
                                int i28 = i6;
                                gj7.this.m3(j11, j2, false, i2, (i27 == 2 && z15) ? i28 : i3, i4, false, 0, i5, i27, i7, i11, j16, i12, i28, i8, i9, z15, i13, true, z4, z6, wneVar, j10);
                            }
                        };
                        gj7Var = this;
                        j11 = j11;
                        wneVar2 = wneVar;
                        nm.h3(runnable);
                        pcdVar2 = pcdVar;
                        if (pcdVar2.messages.isEmpty()) {
                            return;
                        }
                    } else {
                        wneVar2 = wneVar;
                        gj7Var = gj7Var2;
                        xo6Var3 = xo6Var;
                        xo6Var4 = xo6Var2;
                        j6 = 0;
                    }
                    size = pcdVar2.messages.size();
                    if (z) {
                        Long valueOf = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap = gj7Var.U;
                        Integer num2 = (Integer) concurrentHashMap.get(valueOf);
                        if (num2 == null) {
                            z10 = false;
                            num2 = Integer.valueOf(gj7Var.getMessagesStorage().V(j11, false));
                            concurrentHashMap.put(Long.valueOf(j11), num2);
                        } else {
                            z10 = false;
                        }
                        Long valueOf2 = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap2 = gj7Var.V;
                        Integer num3 = (Integer) concurrentHashMap2.get(valueOf2);
                        if (num3 == null) {
                            z11 = true;
                            num3 = Integer.valueOf(gj7Var.getMessagesStorage().V(j11, true));
                            concurrentHashMap2.put(Long.valueOf(j11), num3);
                        } else {
                            z11 = true;
                        }
                        for (?? r5 = z10; r5 < size; r5++) {
                            TLRPC.Message message4 = pcdVar2.messages.get(r5);
                            if (i11 == 0) {
                                ibc ibcVar = message4.action;
                                num = num2;
                                if (ibcVar instanceof wbc) {
                                    xo6Var6 = xo6Var3;
                                    qzc qzcVar2 = (qzc) xo6Var6.f(ibcVar.user_id);
                                    if (qzcVar2 != null && qzcVar2.bot) {
                                        message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                        message4.flags |= 64;
                                    }
                                } else {
                                    xo6Var6 = xo6Var3;
                                }
                                ibc ibcVar2 = message4.action;
                                if ((ibcVar2 instanceof ecc) || (ibcVar2 instanceof obc)) {
                                    message4.unread = z10;
                                    message4.media_unread = z10;
                                } else if (j3 == j6) {
                                    message4.unread = (message4.out ? num3 : num).intValue() < message4.id ? z11 : z10;
                                } else {
                                    message4.unread = z11;
                                }
                            } else {
                                num = num2;
                                xo6Var6 = xo6Var3;
                            }
                            num2 = num;
                            xo6Var3 = xo6Var6;
                        }
                        xo6 xo6Var14 = xo6Var3;
                        if (j3 == j6 || z6) {
                            c = '\b';
                            i19 = 3;
                        } else {
                            c = '\b';
                            i19 = 3;
                            if (i11 != 8 && i11 != 3 && i11 != 5 && i11 != 9) {
                                i17 = 3;
                                j8 = j11;
                                j7 = j3;
                                xo6Var5 = xo6Var14;
                                i16 = i11;
                                b = 2;
                                z9 = z10;
                                if (i16 == i17) {
                                    s1a J1 = gj7Var.J1();
                                    boolean p = J1.p(pcdVar2.messages);
                                    if (pcdVar2 instanceof tcd) {
                                        if (!J1.q(pcdVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    } else if (pcdVar2 instanceof rcd) {
                                        if (!J1.q(pcdVar2.messages.size(), j7, z9)) {
                                        }
                                        p = true;
                                    } else if (pcdVar2 instanceof qcd) {
                                        if (!J1.q(pcdVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    }
                                    if (p) {
                                        nm.h3(new q1a(J1, b));
                                    }
                                }
                            }
                        }
                        xo6Var5 = xo6Var14;
                        pcd pcdVar3 = pcdVar2;
                        z9 = z10;
                        long j17 = j11;
                        b = 2;
                        i17 = i19;
                        gj7Var.getMessagesStorage().m1(i10, i3, i11, j17, j3, pcdVar3, z8);
                        pcdVar2 = pcdVar3;
                        j7 = j3;
                        i16 = i11;
                        j8 = j17;
                        if (i16 == i17) {
                        }
                    } else {
                        j7 = j3;
                        j8 = j11;
                        i16 = i11;
                        xo6Var5 = xo6Var3;
                        b = 2;
                        i17 = 3;
                        z9 = false;
                    }
                    if (z4 && fj3.B(j8)) {
                        final pcd pcdVar4 = pcdVar2;
                        final gj7 gj7Var3 = gj7Var;
                        nm.h3(new Runnable() { // from class: gg7
                            @Override // java.lang.Runnable
                            public final void run() {
                                gj7.this.getNotificationCenter().k(yv7.G, Integer.valueOf(i5), Integer.valueOf(pcdVar4.messages.size()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i7));
                            }
                        });
                        return;
                    }
                    final gj7 gj7Var4 = gj7Var;
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    r10 = z9;
                    while (true) {
                        i18 = z9;
                        if (r10 < size) {
                            break;
                        }
                        TLRPC.Message message5 = pcdVar2.messages.get(r10);
                        message5.dialog_id = j8;
                        byte b2 = b;
                        xa7 xa7Var = new xa7(gj7Var4.currentAccount, message5, null, null, null, xo6Var5, xo6Var4, true, false, 0L, false, false, i16 == i17 ? 1 : i18, 0);
                        int i27 = i17;
                        xa7Var.r1 = i16 != 1 ? i18 : 1;
                        arrayList2.add(xa7Var);
                        if (z) {
                            if (message5.legacy && message5.layer < 239) {
                                arrayList3.add(Integer.valueOf(message5.id));
                            } else if ((xa7.s1(message5) instanceof TLRPC.TL_messageMediaUnsupported) && xa7.s1(message5).bytes != null) {
                                if (xa7.s1(message5).bytes.length != 0 && (xa7.s1(message5).bytes.length != 1 || xa7.s1(message5).bytes[i18] >= 239)) {
                                    if (xa7.s1(message5).bytes.length == 4) {
                                        byte[] bArr = xa7.s1(message5).bytes;
                                        Pattern pattern = Utilities.a;
                                    }
                                }
                                if (!xa7.p3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                            if (xa7.s1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (!(xa7.s1(message5).webpage instanceof p2d) || xa7.s1(message5).webpage.date > gj7Var4.getConnectionsManager().getCurrentTime()) {
                                    if (xa7.s1(message5).webpage instanceof TLRPC.TL_webPageUrlPending) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(xa7.s1(message5).webpage.url);
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                            hashMap.put(xa7.s1(message5).webpage.url, arrayList4);
                                        }
                                        arrayList4.add(xa7Var);
                                    }
                                } else if (!xa7.p3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                        }
                        pcdVar2 = pcdVar;
                        b = b2;
                        z9 = i18;
                        i17 = i27;
                        r10++;
                    }
                    gj7Var4.getFileLoader().m(arrayList2);
                    if (fna.o() == b) {
                        for (int i28 = i18; i28 < arrayList2.size(); i28++) {
                            ((xa7) arrayList2.get(i28)).R();
                        }
                    }
                    if (y21.a) {
                        tg4.b("process time=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " count=" + arrayList2.size() + " for dialog  " + j8);
                    }
                    if (i16 != 9) {
                        Collections.sort(arrayList2, new uf6((byte) 18));
                        if (!arrayList2.isEmpty()) {
                            ((xa7) h50.g(1, arrayList2)).k.welcomeTemplateFirst = true;
                            gj7Var4.M2.k(j8, arrayList2);
                        }
                    } else if (i16 == 1) {
                        Collections.sort(arrayList2, new uf6((byte) 19));
                    } else if (i16 == 5) {
                        Collections.sort(arrayList2, new uf6((byte) 20));
                        int i29 = i18;
                        while (i29 < arrayList2.size()) {
                            ?? r102 = (xa7) arrayList2.get(i29);
                            if (r102.q4()) {
                                int i30 = r102.k.reply_to.reply_to_msg_id;
                                int i31 = i18;
                                while (true) {
                                    if (i31 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (i29 == i31 || arrayList2.get(i31) == r102 || ((xa7) arrayList2.get(i31)).j1() != i30) {
                                        i31++;
                                        i18 = i18;
                                    } else {
                                        r102.C = (xa7) arrayList2.get(i31);
                                        r102.m();
                                        ibc ibcVar3 = r102.k.action;
                                        if (ibcVar3 instanceof pdc) {
                                            r102.r0(null, null);
                                        } else if (ibcVar3 instanceof kcc) {
                                            r102.n0(null);
                                        } else {
                                            r15 = i18;
                                            if (ibcVar3 instanceof kdc) {
                                                r102.q0(null, r15);
                                            } else if (ibcVar3 instanceof ldc) {
                                                r102.q0(null, true);
                                            }
                                        }
                                    }
                                }
                            }
                            r15 = i18;
                            i29++;
                            i18 = r15;
                        }
                    }
                    wne.a(d);
                    final vne d2 = wne.d(wneVar2, "processLoadedMessages: runOnUIThread");
                    final long j18 = j8;
                    final long j19 = j7;
                    final wne wneVar3 = wneVar2;
                    nm.h3(new Runnable() { // from class: hg7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x0244  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            char c2;
                            int i32;
                            final int i33;
                            int i34;
                            int i35;
                            final gj7 gj7Var5;
                            long j20;
                            long j21;
                            HashMap hashMap2;
                            bzd bzdVar;
                            wne.a(d2);
                            wne wneVar4 = wneVar3;
                            vne d3 = wne.d(wneVar4, "processLoadedMessages: post runOnUIThread");
                            pcd pcdVar5 = pcdVar;
                            ArrayList<qzc> arrayList5 = pcdVar5.users;
                            gj7 gj7Var6 = gj7.this;
                            final boolean z15 = z;
                            gj7Var6.q4(arrayList5, z15);
                            gj7Var6.j4(pcdVar5.chats, z15);
                            ArrayList<TLRPC.Document> arrayList6 = pcdVar5.animatedEmoji;
                            final boolean z16 = z4;
                            if (arrayList6 != null && z16) {
                                cn.g(gj7Var6.currentAccount).d(pcdVar5.animatedEmoji);
                            }
                            char c3 = 2;
                            final int i36 = i11;
                            final int i37 = i10;
                            if (i36 == 1) {
                                c2 = 2;
                                i33 = 0;
                            } else {
                                boolean z17 = z3;
                                int i38 = i6;
                                if (z17 && i37 == 2) {
                                    i32 = Integer.MAX_VALUE;
                                    int i39 = 0;
                                    while (i39 < pcdVar5.messages.size()) {
                                        TLRPC.Message message6 = pcdVar5.messages.get(i39);
                                        char c4 = c3;
                                        if ((!message6.out || message6.from_scheduled) && (i34 = message6.id) > i38 && i34 < i32) {
                                            i32 = i34;
                                        }
                                        i39++;
                                        c3 = c4;
                                    }
                                    c2 = c3;
                                } else {
                                    c2 = 2;
                                    i32 = Integer.MAX_VALUE;
                                }
                                i33 = i32 == Integer.MAX_VALUE ? i38 : i32;
                            }
                            final int i40 = i2;
                            final long j22 = j18;
                            final ArrayList arrayList7 = arrayList2;
                            if (i36 == 1 && i40 == 1) {
                                yv7 notificationCenter = gj7Var6.getNotificationCenter();
                                Long valueOf3 = Long.valueOf(j22);
                                Integer valueOf4 = Integer.valueOf(arrayList7.size());
                                i35 = 1;
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf3;
                                objArr[1] = valueOf4;
                                objArr[c2] = Boolean.FALSE;
                                notificationCenter.k(yv7.t1, objArr);
                            } else {
                                i35 = 1;
                            }
                            boolean B = fj3.B(j22);
                            final int i41 = i5;
                            final boolean z18 = z2;
                            final int i42 = i7;
                            final int i43 = i8;
                            final int i44 = i9;
                            final int i45 = i12;
                            final int i46 = i3;
                            final int i47 = i13;
                            if (B || i36 == 5) {
                                gj7Var5 = gj7Var6;
                                j20 = j22;
                                yv7 notificationCenter2 = gj7Var5.getNotificationCenter();
                                Long valueOf5 = Long.valueOf(j20);
                                Integer valueOf6 = Integer.valueOf(i40);
                                Boolean valueOf7 = Boolean.valueOf(z15);
                                Integer valueOf8 = Integer.valueOf(i33);
                                Integer valueOf9 = Integer.valueOf(i42);
                                Integer valueOf10 = Integer.valueOf(i43);
                                Integer valueOf11 = Integer.valueOf(i44);
                                Integer valueOf12 = Integer.valueOf(i37);
                                Boolean valueOf13 = Boolean.valueOf(z18);
                                Integer valueOf14 = Integer.valueOf(i41);
                                Integer valueOf15 = Integer.valueOf(i45);
                                Integer valueOf16 = Integer.valueOf(i46);
                                Integer valueOf17 = Integer.valueOf(i47);
                                Integer valueOf18 = Integer.valueOf(i36);
                                i35 = i35;
                                Object[] objArr2 = new Object[15];
                                objArr2[0] = valueOf5;
                                objArr2[i35] = valueOf6;
                                objArr2[c2] = arrayList7;
                                objArr2[3] = valueOf7;
                                objArr2[4] = valueOf8;
                                objArr2[5] = valueOf9;
                                objArr2[6] = valueOf10;
                                objArr2[7] = valueOf11;
                                objArr2[8] = valueOf12;
                                objArr2[9] = valueOf13;
                                objArr2[10] = valueOf14;
                                objArr2[11] = valueOf15;
                                objArr2[12] = valueOf16;
                                objArr2[13] = valueOf17;
                                objArr2[14] = valueOf18;
                                notificationCenter2.k(yv7.C, objArr2);
                            } else {
                                final vne d4 = wne.d(wneVar4, "loadReplyMessagesForMessages");
                                sy6 mediaDataController = gj7Var6.getMediaDataController();
                                final int i48 = i;
                                final long j23 = j19;
                                final boolean z19 = z6;
                                gj7Var5 = gj7Var6;
                                Runnable runnable2 = new Runnable() { // from class: zg7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        wne.a(d4);
                                        gj7 gj7Var7 = gj7.this;
                                        boolean z20 = z16;
                                        int i49 = i41;
                                        boolean z21 = z15;
                                        boolean z22 = z18;
                                        int i50 = i42;
                                        if (!z20) {
                                            gj7Var7.getNotificationCenter().k(yv7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
                                            return;
                                        }
                                        final long j24 = j22;
                                        int i51 = i40;
                                        ArrayList arrayList8 = arrayList7;
                                        int i52 = i33;
                                        int i53 = i43;
                                        int i54 = i44;
                                        int i55 = i37;
                                        int i56 = i45;
                                        int i57 = i46;
                                        int i58 = i47;
                                        int i59 = i36;
                                        ph7 ph7Var = new ph7(gj7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                                        if (!z21 && i59 == 0) {
                                            final long j25 = j23;
                                            if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                                final xl7 messagesStorage = gj7Var7.getMessagesStorage();
                                                final sh7 sh7Var = new sh7(gj7Var7, arrayList8, ph7Var, (byte) 0);
                                                final long e = messagesStorage.getUserConfig().e();
                                                messagesStorage.a.b(new Runnable() { // from class: cl7
                                                    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
                                                    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
                                                    @Override // java.lang.Runnable
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final void run() {
                                                        SQLiteCursor sQLiteCursor;
                                                        SQLiteCursor sQLiteCursor2;
                                                        ArrayList arrayList9;
                                                        ArrayList arrayList10;
                                                        SQLiteCursor queryFinalized;
                                                        xl7 xl7Var = xl7.this;
                                                        long j26 = j25;
                                                        rcd rcdVar = new rcd();
                                                        try {
                                                            arrayList9 = new ArrayList();
                                                            arrayList10 = new ArrayList();
                                                            SQLiteDatabase sQLiteDatabase = xl7Var.b;
                                                            long j27 = j24;
                                                            if (j26 != 0) {
                                                                try {
                                                                    Locale locale = Locale.US;
                                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    sQLiteCursor2 = null;
                                                                    try {
                                                                        rcdVar.messages.clear();
                                                                        xl7Var.p(e, true);
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        sh7Var.a(rcdVar);
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    sQLiteCursor2 = null;
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            } else {
                                                                Locale locale2 = Locale.US;
                                                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_v2 WHERE uid = " + j27 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                            }
                                                            SQLiteCursor sQLiteCursor3 = queryFinalized;
                                                            while (sQLiteCursor3.next()) {
                                                                try {
                                                                    NativeByteBuffer byteBufferValue = sQLiteCursor3.byteBufferValue(1);
                                                                    if (byteBufferValue != null) {
                                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                        if (TLdeserialize == null) {
                                                                            byteBufferValue.reuse();
                                                                        } else {
                                                                            TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                            TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                            long j28 = e;
                                                                            if (j27 == j28) {
                                                                                TLdeserialize.out = true;
                                                                            }
                                                                            TLdeserialize.readAttachPath(byteBufferValue, j28);
                                                                            byteBufferValue.reuse();
                                                                            xa7.b6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                            TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                            TLdeserialize.dialog_id = j27;
                                                                            if (TLdeserialize.ttl == 0) {
                                                                                TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                            }
                                                                            rcdVar.messages.add(TLdeserialize);
                                                                            xl7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                                        }
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    rcdVar.messages.clear();
                                                                    xl7Var.p(e, true);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    sh7Var.a(rcdVar);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            sQLiteCursor = null;
                                                            sQLiteCursor3.dispose();
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            sQLiteCursor = null;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            sQLiteCursor = null;
                                                        }
                                                        try {
                                                            if (!arrayList9.isEmpty()) {
                                                                xl7Var.n0(arrayList9, rcdVar.users, false);
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                xl7Var.S(TextUtils.join(",", arrayList10), rcdVar.chats);
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            rcdVar.messages.clear();
                                                            xl7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            sh7Var.a(rcdVar);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                        sh7Var.a(rcdVar);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        ph7Var.run();
                                    }
                                };
                                j20 = j22;
                                mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, wneVar4);
                            }
                            ArrayList arrayList8 = arrayList3;
                            if (!arrayList8.isEmpty()) {
                                xo6 xo6Var15 = gj7Var5.M1;
                                if (!arrayList8.isEmpty()) {
                                    int i49 = i35;
                                    final boolean z20 = i36 == i49 ? i49 : 0;
                                    final ArrayList arrayList9 = new ArrayList();
                                    tub O0 = fj3.y(j20) ? gj7Var5.O0(Long.valueOf(-j20)) : null;
                                    ArrayList arrayList10 = (ArrayList) xo6Var15.f(j20);
                                    for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                                        Integer num4 = (Integer) arrayList8.get(i50);
                                        if (arrayList10 == null || !arrayList10.contains(num4)) {
                                            arrayList9.add(num4);
                                        }
                                    }
                                    if (!arrayList9.isEmpty()) {
                                        if (arrayList10 == null) {
                                            arrayList10 = ss6.s(xo6Var15, j20);
                                        }
                                        arrayList10.addAll(arrayList9);
                                        if (pe2.T(O0)) {
                                            xqd xqdVar = new xqd();
                                            xqdVar.channel = gj7.k1(O0);
                                            xqdVar.id = gj7.m1(arrayList9);
                                            bzdVar = xqdVar;
                                        } else {
                                            bzd bzdVar2 = new bzd();
                                            bzdVar2.id = gj7.m1(arrayList9);
                                            bzdVar = bzdVar2;
                                        }
                                        ConnectionsManager connectionsManager = gj7Var5.getConnectionsManager();
                                        final long j24 = j20;
                                        final gj7 gj7Var7 = gj7Var5;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: qh7
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                gj7 gj7Var8 = gj7.this;
                                                ConcurrentHashMap concurrentHashMap3 = gj7Var8.V;
                                                ConcurrentHashMap concurrentHashMap4 = gj7Var8.U;
                                                if (tL_error != null) {
                                                    return;
                                                }
                                                pcd pcdVar6 = (pcd) tLObject;
                                                xo6 xo6Var16 = new xo6();
                                                for (int i51 = 0; i51 < pcdVar6.users.size(); i51++) {
                                                    qzc qzcVar3 = pcdVar6.users.get(i51);
                                                    xo6Var16.k(qzcVar3.id, qzcVar3);
                                                }
                                                xo6 xo6Var17 = new xo6();
                                                for (int i52 = 0; i52 < pcdVar6.chats.size(); i52++) {
                                                    tub tubVar2 = pcdVar6.chats.get(i52);
                                                    xo6Var17.k(tubVar2.id, tubVar2);
                                                }
                                                long j25 = j24;
                                                Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                                if (num5 == null) {
                                                    num5 = Integer.valueOf(gj7Var8.getMessagesStorage().V(j25, false));
                                                    concurrentHashMap4.put(Long.valueOf(j25), num5);
                                                }
                                                Integer num6 = num5;
                                                Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                                boolean z21 = true;
                                                if (num7 == null) {
                                                    num7 = Integer.valueOf(gj7Var8.getMessagesStorage().V(j25, true));
                                                    concurrentHashMap3.put(Long.valueOf(j25), num7);
                                                }
                                                Integer num8 = num7;
                                                ArrayList arrayList11 = new ArrayList();
                                                int i53 = 0;
                                                while (true) {
                                                    int size5 = pcdVar6.messages.size();
                                                    ArrayList<TLRPC.Message> arrayList12 = pcdVar6.messages;
                                                    if (i53 >= size5) {
                                                        xt5.T(arrayList12);
                                                        gj7Var8.getMessagesStorage().m1(-1, 0, i36, j25, 0L, pcdVar6, false);
                                                        nm.h3(new kg7((Object) gj7Var8, j25, (Object) arrayList9, (Object) arrayList11, (byte) 17));
                                                        return;
                                                    }
                                                    TLRPC.Message message7 = arrayList12.get(i53);
                                                    message7.dialog_id = j25;
                                                    if (!z20) {
                                                        message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                                    }
                                                    ArrayList arrayList13 = arrayList11;
                                                    arrayList13.add(new xa7(gj7Var8.currentAccount, message7, xo6Var16, xo6Var17, true, true));
                                                    i53++;
                                                    arrayList11 = arrayList13;
                                                    z21 = true;
                                                }
                                            }
                                        };
                                        j21 = j24;
                                        i36 = i36;
                                        connectionsManager.sendRequest(bzdVar, requestDelegate);
                                        hashMap2 = hashMap;
                                        if (!hashMap2.isEmpty()) {
                                            gj7Var5.v4(j21, hashMap2, i36);
                                        }
                                        wne.a(d3);
                                        wne.b(wneVar4);
                                    }
                                }
                            }
                            j21 = j20;
                            hashMap2 = hashMap;
                            if (!hashMap2.isEmpty()) {
                            }
                            wne.a(d3);
                            wne.b(wneVar4);
                        }
                    });
                }
            }
        }
        j5 = j3;
        z7 = true;
        z8 = false;
        if (!z) {
        }
        if (i4 == 0) {
        }
        xo6Var = new xo6();
        xo6Var2 = new xo6();
        while (i14 < pcdVar2.users.size()) {
        }
        while (i15 < pcdVar2.chats.size()) {
        }
        xo6 xo6Var82 = gj7Var2.L1;
        xo6 xo6Var92 = gj7Var2.K1;
        xo6 xo6Var102 = gj7Var2.J1;
        xo6 xo6Var112 = gj7Var2.I1;
        xo6 xo6Var122 = gj7Var2.H1;
        boolean z132 = z12;
        if (i11 == 1) {
        }
        if (fj3.B(j11)) {
        }
        wneVar2 = wneVar;
        gj7Var = gj7Var2;
        xo6Var3 = xo6Var;
        xo6Var4 = xo6Var2;
        j6 = 0;
        size = pcdVar2.messages.size();
        if (z) {
        }
        if (z4) {
        }
        final gj7 gj7Var42 = gj7Var;
        final ArrayList arrayList22 = new ArrayList();
        final ArrayList arrayList32 = new ArrayList();
        final HashMap hashMap2 = new HashMap();
        r10 = z9;
        while (true) {
            i18 = z9;
            if (r10 < size) {
            }
            pcdVar2 = pcdVar;
            b = b2;
            z9 = i18;
            i17 = i27;
            r10++;
        }
        gj7Var42.getFileLoader().m(arrayList22);
        if (fna.o() == b) {
        }
        if (y21.a) {
        }
        if (i16 != 9) {
        }
        wne.a(d);
        final vne d22 = wne.d(wneVar2, "processLoadedMessages: runOnUIThread");
        final long j182 = j8;
        final long j192 = j7;
        final wne wneVar32 = wneVar2;
        nm.h3(new Runnable() { // from class: hg7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0244  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                char c2;
                int i32;
                final int i33;
                int i34;
                int i35;
                final gj7 gj7Var5;
                long j20;
                long j21;
                HashMap hashMap22;
                bzd bzdVar;
                wne.a(d22);
                wne wneVar4 = wneVar32;
                vne d3 = wne.d(wneVar4, "processLoadedMessages: post runOnUIThread");
                pcd pcdVar5 = pcdVar;
                ArrayList<qzc> arrayList5 = pcdVar5.users;
                gj7 gj7Var6 = gj7.this;
                final boolean z15 = z;
                gj7Var6.q4(arrayList5, z15);
                gj7Var6.j4(pcdVar5.chats, z15);
                ArrayList<TLRPC.Document> arrayList6 = pcdVar5.animatedEmoji;
                final boolean z16 = z4;
                if (arrayList6 != null && z16) {
                    cn.g(gj7Var6.currentAccount).d(pcdVar5.animatedEmoji);
                }
                char c3 = 2;
                final int i36 = i11;
                final int i37 = i10;
                if (i36 == 1) {
                    c2 = 2;
                    i33 = 0;
                } else {
                    boolean z17 = z3;
                    int i38 = i6;
                    if (z17 && i37 == 2) {
                        i32 = Integer.MAX_VALUE;
                        int i39 = 0;
                        while (i39 < pcdVar5.messages.size()) {
                            TLRPC.Message message6 = pcdVar5.messages.get(i39);
                            char c4 = c3;
                            if ((!message6.out || message6.from_scheduled) && (i34 = message6.id) > i38 && i34 < i32) {
                                i32 = i34;
                            }
                            i39++;
                            c3 = c4;
                        }
                        c2 = c3;
                    } else {
                        c2 = 2;
                        i32 = Integer.MAX_VALUE;
                    }
                    i33 = i32 == Integer.MAX_VALUE ? i38 : i32;
                }
                final int i40 = i2;
                final long j22 = j182;
                final ArrayList arrayList7 = arrayList22;
                if (i36 == 1 && i40 == 1) {
                    yv7 notificationCenter = gj7Var6.getNotificationCenter();
                    Long valueOf3 = Long.valueOf(j22);
                    Integer valueOf4 = Integer.valueOf(arrayList7.size());
                    i35 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf3;
                    objArr[1] = valueOf4;
                    objArr[c2] = Boolean.FALSE;
                    notificationCenter.k(yv7.t1, objArr);
                } else {
                    i35 = 1;
                }
                boolean B = fj3.B(j22);
                final int i41 = i5;
                final boolean z18 = z2;
                final int i42 = i7;
                final int i43 = i8;
                final int i44 = i9;
                final int i45 = i12;
                final int i46 = i3;
                final int i47 = i13;
                if (B || i36 == 5) {
                    gj7Var5 = gj7Var6;
                    j20 = j22;
                    yv7 notificationCenter2 = gj7Var5.getNotificationCenter();
                    Long valueOf5 = Long.valueOf(j20);
                    Integer valueOf6 = Integer.valueOf(i40);
                    Boolean valueOf7 = Boolean.valueOf(z15);
                    Integer valueOf8 = Integer.valueOf(i33);
                    Integer valueOf9 = Integer.valueOf(i42);
                    Integer valueOf10 = Integer.valueOf(i43);
                    Integer valueOf11 = Integer.valueOf(i44);
                    Integer valueOf12 = Integer.valueOf(i37);
                    Boolean valueOf13 = Boolean.valueOf(z18);
                    Integer valueOf14 = Integer.valueOf(i41);
                    Integer valueOf15 = Integer.valueOf(i45);
                    Integer valueOf16 = Integer.valueOf(i46);
                    Integer valueOf17 = Integer.valueOf(i47);
                    Integer valueOf18 = Integer.valueOf(i36);
                    i35 = i35;
                    Object[] objArr2 = new Object[15];
                    objArr2[0] = valueOf5;
                    objArr2[i35] = valueOf6;
                    objArr2[c2] = arrayList7;
                    objArr2[3] = valueOf7;
                    objArr2[4] = valueOf8;
                    objArr2[5] = valueOf9;
                    objArr2[6] = valueOf10;
                    objArr2[7] = valueOf11;
                    objArr2[8] = valueOf12;
                    objArr2[9] = valueOf13;
                    objArr2[10] = valueOf14;
                    objArr2[11] = valueOf15;
                    objArr2[12] = valueOf16;
                    objArr2[13] = valueOf17;
                    objArr2[14] = valueOf18;
                    notificationCenter2.k(yv7.C, objArr2);
                } else {
                    final vne d4 = wne.d(wneVar4, "loadReplyMessagesForMessages");
                    sy6 mediaDataController = gj7Var6.getMediaDataController();
                    final int i48 = i;
                    final long j23 = j192;
                    final boolean z19 = z6;
                    gj7Var5 = gj7Var6;
                    Runnable runnable2 = new Runnable() { // from class: zg7
                        @Override // java.lang.Runnable
                        public final void run() {
                            wne.a(d4);
                            gj7 gj7Var7 = gj7.this;
                            boolean z20 = z16;
                            int i49 = i41;
                            boolean z21 = z15;
                            boolean z22 = z18;
                            int i50 = i42;
                            if (!z20) {
                                gj7Var7.getNotificationCenter().k(yv7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
                                return;
                            }
                            final long j24 = j22;
                            int i51 = i40;
                            ArrayList arrayList8 = arrayList7;
                            int i52 = i33;
                            int i53 = i43;
                            int i54 = i44;
                            int i55 = i37;
                            int i56 = i45;
                            int i57 = i46;
                            int i58 = i47;
                            int i59 = i36;
                            ph7 ph7Var = new ph7(gj7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                            if (!z21 && i59 == 0) {
                                final long j25 = j23;
                                if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                    final xl7 messagesStorage = gj7Var7.getMessagesStorage();
                                    final sh7 sh7Var = new sh7(gj7Var7, arrayList8, ph7Var, (byte) 0);
                                    final long e = messagesStorage.getUserConfig().e();
                                    messagesStorage.a.b(new Runnable() { // from class: cl7
                                        /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
                                        /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
                                        @Override // java.lang.Runnable
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final void run() {
                                            SQLiteCursor sQLiteCursor;
                                            SQLiteCursor sQLiteCursor2;
                                            ArrayList arrayList9;
                                            ArrayList arrayList10;
                                            SQLiteCursor queryFinalized;
                                            xl7 xl7Var = xl7.this;
                                            long j26 = j25;
                                            rcd rcdVar = new rcd();
                                            try {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                                                long j27 = j24;
                                                if (j26 != 0) {
                                                    try {
                                                        Locale locale = Locale.US;
                                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        sQLiteCursor2 = null;
                                                        try {
                                                            rcdVar.messages.clear();
                                                            xl7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            sh7Var.a(rcdVar);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        sQLiteCursor2 = null;
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    Locale locale2 = Locale.US;
                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_v2 WHERE uid = " + j27 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                }
                                                SQLiteCursor sQLiteCursor3 = queryFinalized;
                                                while (sQLiteCursor3.next()) {
                                                    try {
                                                        NativeByteBuffer byteBufferValue = sQLiteCursor3.byteBufferValue(1);
                                                        if (byteBufferValue != null) {
                                                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            if (TLdeserialize == null) {
                                                                byteBufferValue.reuse();
                                                            } else {
                                                                TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                long j28 = e;
                                                                if (j27 == j28) {
                                                                    TLdeserialize.out = true;
                                                                }
                                                                TLdeserialize.readAttachPath(byteBufferValue, j28);
                                                                byteBufferValue.reuse();
                                                                xa7.b6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                TLdeserialize.dialog_id = j27;
                                                                if (TLdeserialize.ttl == 0) {
                                                                    TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                }
                                                                rcdVar.messages.add(TLdeserialize);
                                                                xl7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        rcdVar.messages.clear();
                                                        xl7Var.p(e, true);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        sh7Var.a(rcdVar);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                sQLiteCursor = null;
                                                sQLiteCursor3.dispose();
                                            } catch (Exception e4) {
                                                e = e4;
                                                sQLiteCursor = null;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor = null;
                                            }
                                            try {
                                                if (!arrayList9.isEmpty()) {
                                                    xl7Var.n0(arrayList9, rcdVar.users, false);
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    xl7Var.S(TextUtils.join(",", arrayList10), rcdVar.chats);
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                rcdVar.messages.clear();
                                                xl7Var.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                sh7Var.a(rcdVar);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                if (sQLiteCursor2 != null) {
                                                }
                                                throw th;
                                            }
                                            sh7Var.a(rcdVar);
                                        }
                                    });
                                    return;
                                }
                            }
                            ph7Var.run();
                        }
                    };
                    j20 = j22;
                    mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, wneVar4);
                }
                ArrayList arrayList8 = arrayList32;
                if (!arrayList8.isEmpty()) {
                    xo6 xo6Var15 = gj7Var5.M1;
                    if (!arrayList8.isEmpty()) {
                        int i49 = i35;
                        final boolean z20 = i36 == i49 ? i49 : 0;
                        final ArrayList arrayList9 = new ArrayList();
                        tub O0 = fj3.y(j20) ? gj7Var5.O0(Long.valueOf(-j20)) : null;
                        ArrayList arrayList10 = (ArrayList) xo6Var15.f(j20);
                        for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                            Integer num4 = (Integer) arrayList8.get(i50);
                            if (arrayList10 == null || !arrayList10.contains(num4)) {
                                arrayList9.add(num4);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList10 == null) {
                                arrayList10 = ss6.s(xo6Var15, j20);
                            }
                            arrayList10.addAll(arrayList9);
                            if (pe2.T(O0)) {
                                xqd xqdVar = new xqd();
                                xqdVar.channel = gj7.k1(O0);
                                xqdVar.id = gj7.m1(arrayList9);
                                bzdVar = xqdVar;
                            } else {
                                bzd bzdVar2 = new bzd();
                                bzdVar2.id = gj7.m1(arrayList9);
                                bzdVar = bzdVar2;
                            }
                            ConnectionsManager connectionsManager = gj7Var5.getConnectionsManager();
                            final long j24 = j20;
                            final gj7 gj7Var7 = gj7Var5;
                            RequestDelegate requestDelegate = new RequestDelegate() { // from class: qh7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    gj7 gj7Var8 = gj7.this;
                                    ConcurrentHashMap concurrentHashMap3 = gj7Var8.V;
                                    ConcurrentHashMap concurrentHashMap4 = gj7Var8.U;
                                    if (tL_error != null) {
                                        return;
                                    }
                                    pcd pcdVar6 = (pcd) tLObject;
                                    xo6 xo6Var16 = new xo6();
                                    for (int i51 = 0; i51 < pcdVar6.users.size(); i51++) {
                                        qzc qzcVar3 = pcdVar6.users.get(i51);
                                        xo6Var16.k(qzcVar3.id, qzcVar3);
                                    }
                                    xo6 xo6Var17 = new xo6();
                                    for (int i52 = 0; i52 < pcdVar6.chats.size(); i52++) {
                                        tub tubVar2 = pcdVar6.chats.get(i52);
                                        xo6Var17.k(tubVar2.id, tubVar2);
                                    }
                                    long j25 = j24;
                                    Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                    if (num5 == null) {
                                        num5 = Integer.valueOf(gj7Var8.getMessagesStorage().V(j25, false));
                                        concurrentHashMap4.put(Long.valueOf(j25), num5);
                                    }
                                    Integer num6 = num5;
                                    Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                    boolean z21 = true;
                                    if (num7 == null) {
                                        num7 = Integer.valueOf(gj7Var8.getMessagesStorage().V(j25, true));
                                        concurrentHashMap3.put(Long.valueOf(j25), num7);
                                    }
                                    Integer num8 = num7;
                                    ArrayList arrayList11 = new ArrayList();
                                    int i53 = 0;
                                    while (true) {
                                        int size5 = pcdVar6.messages.size();
                                        ArrayList<TLRPC.Message> arrayList12 = pcdVar6.messages;
                                        if (i53 >= size5) {
                                            xt5.T(arrayList12);
                                            gj7Var8.getMessagesStorage().m1(-1, 0, i36, j25, 0L, pcdVar6, false);
                                            nm.h3(new kg7((Object) gj7Var8, j25, (Object) arrayList9, (Object) arrayList11, (byte) 17));
                                            return;
                                        }
                                        TLRPC.Message message7 = arrayList12.get(i53);
                                        message7.dialog_id = j25;
                                        if (!z20) {
                                            message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                        }
                                        ArrayList arrayList13 = arrayList11;
                                        arrayList13.add(new xa7(gj7Var8.currentAccount, message7, xo6Var16, xo6Var17, true, true));
                                        i53++;
                                        arrayList11 = arrayList13;
                                        z21 = true;
                                    }
                                }
                            };
                            j21 = j24;
                            i36 = i36;
                            connectionsManager.sendRequest(bzdVar, requestDelegate);
                            hashMap22 = hashMap2;
                            if (!hashMap22.isEmpty()) {
                                gj7Var5.v4(j21, hashMap22, i36);
                            }
                            wne.a(d3);
                            wne.b(wneVar4);
                        }
                    }
                }
                j21 = j20;
                hashMap22 = hashMap2;
                if (!hashMap22.isEmpty()) {
                }
                wne.a(d3);
                wne.b(wneVar4);
            }
        });
    }

    public final void b5(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        vwd vwdVar = new vwd();
        vwdVar.peer = n1(-j);
        vwdVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(vwdVar, new lc((byte) 0), new hh7(this, j, eVar, vwdVar, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(ArrayList arrayList, int i, int i2, ArrayList arrayList2, long j) {
        boolean[] zArr;
        long j2;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        yxb yxbVar;
        boolean[] zArr2;
        int i3;
        int i4;
        int i5 = i;
        pud pudVar = new pud();
        pudVar.folder_peers = new ArrayList<>();
        if (j == 0) {
            long e = getUserConfig().e();
            int size = arrayList.size();
            int i6 = 0;
            boolean z = false;
            int i7 = 0;
            boolean[] zArr3 = null;
            while (i6 < size) {
                long longValue = ((Long) arrayList.get(i6)).longValue();
                if ((fj3.y(longValue) || fj3.D(longValue) || fj3.B(longValue)) && !((i5 == 1 && (longValue == e || longValue == 777000 || K2(longValue, false))) || (yxbVar = (yxb) this.W.f(longValue)) == null)) {
                    yxbVar.folder_id = i5;
                    if (i2 > 0) {
                        yxbVar.pinned = true;
                        yxbVar.pinnedNum = i2;
                    } else {
                        yxbVar.pinned = false;
                        yxbVar.pinnedNum = 0;
                    }
                    if (zArr3 == null) {
                        boolean[] zArr4 = new boolean[1];
                        this.m0 = true;
                        r0(i5, zArr4);
                        zArr2 = zArr4;
                    } else {
                        zArr2 = zArr3;
                    }
                    if (fj3.B(longValue)) {
                        i3 = size;
                        int i8 = i5;
                        i4 = i6;
                        getMessagesStorage().M1(null, null, longValue, i8);
                        i5 = i8;
                    } else {
                        i3 = size;
                        i4 = i6;
                        b4c b4cVar = new b4c();
                        b4cVar.folder_id = i5;
                        b4cVar.peer = n1(longValue);
                        pudVar.folder_peers.add(b4cVar);
                        i7 = b4cVar.getObjectSize() + i7;
                    }
                    z = true;
                    zArr3 = zArr2;
                } else {
                    i3 = size;
                    i4 = i6;
                }
                i6 = i4 + 1;
                size = i3;
            }
            if (!z) {
                return 0;
            }
            o5(null);
            getNotificationCenter().k(yv7.r, new Object[0]);
            if (i7 != 0) {
                try {
                    nativeByteBuffer2 = new NativeByteBuffer(i7 + 12);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer = null;
                }
                try {
                    nativeByteBuffer2.writeInt32(17);
                    nativeByteBuffer2.writeInt32(i5);
                    nativeByteBuffer2.writeInt32(pudVar.folder_peers.size());
                    int size2 = pudVar.folder_peers.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        pudVar.folder_peers.get(i9).serializeToStream(nativeByteBuffer2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer = nativeByteBuffer2;
                    tg4.g(e, true);
                    nativeByteBuffer2 = nativeByteBuffer;
                    j2 = getMessagesStorage().B(nativeByteBuffer2);
                    zArr = zArr3;
                    if (!pudVar.folder_peers.isEmpty()) {
                    }
                    if (zArr != null) {
                    }
                }
                j2 = getMessagesStorage().B(nativeByteBuffer2);
            } else {
                j2 = 0;
            }
            zArr = zArr3;
        } else {
            pudVar.folder_peers = arrayList2;
            zArr = null;
            j2 = j;
        }
        if (!pudVar.folder_peers.isEmpty()) {
            getConnectionsManager().sendRequest(pudVar, new jd7(this, j2, (byte) 11));
            getMessagesStorage().M1(null, pudVar.folder_peers, 0L, i5);
        }
        if (zArr != null) {
            return 0;
        }
        return zArr[0] ? 2 : 1;
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new te7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final rzc c2(long j) {
        return (rzc) this.g1.f(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x06a0, code lost:
    
        if (r3 == r6) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x06a4, code lost:
    
        if (r5 == r8) goto L291;
     */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x1869  */
    /* JADX WARN: Removed duplicated region for block: B:1092:0x18e4  */
    /* JADX WARN: Removed duplicated region for block: B:1106:0x1944  */
    /* JADX WARN: Removed duplicated region for block: B:1108:0x1954  */
    /* JADX WARN: Removed duplicated region for block: B:1110:0x1958  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x195e  */
    /* JADX WARN: Removed duplicated region for block: B:1122:0x199a  */
    /* JADX WARN: Removed duplicated region for block: B:1125:0x19ad  */
    /* JADX WARN: Removed duplicated region for block: B:1128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1130:0x1951  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:991:0x16f4  */
    /* JADX WARN: Removed duplicated region for block: B:997:0x1710  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, xo6 xo6Var, int i2, LongSparseIntArray longSparseIntArray, xo6 xo6Var2, xo6 xo6Var3, ArrayList arrayList5, xo6 xo6Var4, xo6 xo6Var5, t74 t74Var, xo6 xo6Var6, boolean z, ArrayList arrayList6, ArrayList arrayList7, xo6 xo6Var7, xo6 xo6Var8, xo6 xo6Var9, ArrayList arrayList8) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        xo6 xo6Var10;
        boolean z4;
        xo6 xo6Var11;
        int i8;
        int i9;
        int i10;
        xa7 xa7Var;
        int i11;
        boolean z6;
        xo6 xo6Var12;
        int i12;
        int i13;
        long j;
        char c;
        boolean z7;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList11;
        int i24;
        int i25;
        ConferenceCall conferenceCall;
        vub P0;
        long j2;
        rzc rzcVar;
        nrb nrbVar;
        long j3;
        long j4;
        boolean z8;
        boolean z9;
        long j5;
        vub P02;
        int i26;
        int i27;
        yxb yxbVar;
        ne2 i1;
        SharedPreferences.Editor editor;
        long j6;
        long j7;
        boolean z10;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        qzc qzcVar;
        TLRPC.UserProfilePhoto userProfilePhoto;
        boolean z11;
        long j8;
        String str;
        ArrayList<g1d> arrayList12;
        int i28;
        gj7 gj7Var = this;
        ArrayList arrayList13 = arrayList;
        int i29 = yv7.z;
        int i30 = yv7.y;
        int i31 = yv7.l0;
        int i32 = yv7.o0;
        int i33 = yv7.G0;
        if (arrayList13 != null) {
            ArrayList arrayList14 = new ArrayList();
            ArrayList arrayList15 = new ArrayList();
            int size = arrayList13.size();
            i6 = i;
            int i34 = 0;
            SharedPreferences.Editor editor2 = null;
            i7 = 0;
            z2 = false;
            while (i34 < size) {
                zsc zscVar = (zsc) arrayList13.get(i34);
                int i35 = i29;
                if (zscVar instanceof uvc) {
                    i14 = i30;
                    i15 = i31;
                    gj7Var.getMessagesStorage().a.b(new d77(gj7Var, (uvc) zscVar, (byte) 4));
                } else {
                    i14 = i30;
                    i15 = i31;
                    if (zscVar instanceof bxc) {
                        bxc bxcVar = (bxc) zscVar;
                        jkc jkcVar = bxcVar.key;
                        if (jkcVar == jkc.y) {
                            gj7Var.getContactsController().M(0, bxcVar.rules);
                        } else if (jkcVar == jkc.d) {
                            gj7Var.getContactsController().M(1, bxcVar.rules);
                        } else if (jkcVar == jkc.h) {
                            gj7Var.getContactsController().M(2, bxcVar.rules);
                        } else if (jkcVar == jkc.r) {
                            gj7Var.getContactsController().M(3, bxcVar.rules);
                        } else if (jkcVar == jkc.s) {
                            gj7Var.getContactsController().M(4, bxcVar.rules);
                        } else if (jkcVar == jkc.e) {
                            gj7Var.getContactsController().M(5, bxcVar.rules);
                        } else if (jkcVar == jkc.n) {
                            gj7Var.getContactsController().M(6, bxcVar.rules);
                        } else if (jkcVar == jkc.b) {
                            gj7Var.getContactsController().M(7, bxcVar.rules);
                        } else if (jkcVar == jkc.H) {
                            gj7Var.getContactsController().M(8, bxcVar.rules);
                        } else if (jkcVar == jkc.a) {
                            gj7Var.getContactsController().M(9, bxcVar.rules);
                        } else if (jkcVar == jkc.c) {
                            gj7Var.getContactsController().M(11, bxcVar.rules);
                        } else if (jkcVar == jkc.x) {
                            gj7Var.getContactsController().M(12, bxcVar.rules);
                        }
                    } else if (zscVar instanceof eyc) {
                        g15.c(gj7Var.currentAccount).h((eyc) zscVar);
                    } else if (zscVar instanceof fyc) {
                        g15.c(gj7Var.currentAccount).i((fyc) zscVar);
                    } else if (zscVar instanceof hyc) {
                        bv0.g(gj7Var.currentAccount).q((hyc) zscVar);
                    } else {
                        if (zscVar instanceof uyc) {
                            uyc uycVar = (uyc) zscVar;
                            qzc b2 = gj7Var.b2(Long.valueOf(uycVar.user_id));
                            n0d n0dVar = uycVar.status;
                            if (n0dVar instanceof v0d) {
                                n0dVar.expires = -100;
                            } else if (n0dVar instanceof r0d) {
                                n0dVar.expires = -101;
                            } else if (n0dVar instanceof p0d) {
                                n0dVar.expires = -102;
                            }
                            i16 = size;
                            if (b2 != null) {
                                b2.id = uycVar.user_id;
                                b2.status = n0dVar;
                            }
                            y0d y0dVar = new y0d();
                            y0dVar.id = uycVar.user_id;
                            y0dVar.status = uycVar.status;
                            arrayList15.add(y0dVar);
                            if (uycVar.user_id == gj7Var.getUserConfig().e()) {
                                gj7Var.getNotificationsController().V(uycVar.status.expires);
                            }
                        } else {
                            i16 = size;
                            if (zscVar instanceof zvc) {
                                zvc zvcVar = (zvc) zscVar;
                                o5b.t(gj7Var.currentAccount).a0(zvcVar.channel_id, fj3.n(zvcVar.saved_peer_id), zvcVar.exception);
                            } else if (zscVar instanceof rwc) {
                                sg2.e(gj7Var.currentAccount).m((rwc) zscVar);
                            } else if (zscVar instanceof ryc) {
                                ryc rycVar = (ryc) zscVar;
                                qzc b22 = gj7Var.b2(Long.valueOf(rycVar.user_id));
                                if (b22 != null) {
                                    b22.id = rycVar.user_id;
                                    b22.emoji_status = rycVar.emoji_status;
                                    if (n6f.D(b22)) {
                                        gj7Var.getNotificationCenter().k(yv7.v5, b22);
                                    }
                                }
                                y0d y0dVar2 = new y0d();
                                y0dVar2.id = rycVar.user_id;
                                y0dVar2.emoji_status = rycVar.emoji_status;
                                arrayList14.add(y0dVar2);
                            } else if (zscVar instanceof syc) {
                                syc sycVar = (syc) zscVar;
                                qzc b23 = gj7Var.b2(Long.valueOf(sycVar.user_id));
                                if (b23 != null) {
                                    if (!n6f.y(b23)) {
                                        b23.first_name = sycVar.first_name;
                                        b23.last_name = sycVar.last_name;
                                    }
                                    if (b23.usernames != null) {
                                        for (int i36 = 0; i36 < b23.usernames.size(); i36++) {
                                            g1d g1dVar = b23.usernames.get(i36);
                                            if (g1dVar != null && !TextUtils.isEmpty(g1dVar.username)) {
                                                gj7Var.e.remove(g1dVar.username);
                                            }
                                        }
                                    }
                                    int i37 = 0;
                                    while (true) {
                                        int size2 = sycVar.usernames.size();
                                        arrayList12 = sycVar.usernames;
                                        if (i37 >= size2) {
                                            break;
                                        }
                                        String str2 = arrayList12.get(i37).username;
                                        if (!TextUtils.isEmpty(str2) && sycVar.usernames.get(i37).active) {
                                            gj7Var.e.put(str2, b23);
                                        }
                                        i37++;
                                    }
                                    if (arrayList12 != null) {
                                        int size3 = arrayList12.size();
                                        i28 = 1;
                                        if (size3 > 1) {
                                            str = null;
                                            b23.username = null;
                                            b23.usernames = sycVar.usernames;
                                        }
                                    } else {
                                        i28 = 1;
                                    }
                                    str = null;
                                    ArrayList<g1d> arrayList16 = sycVar.usernames;
                                    b23.username = (arrayList16 == null || arrayList16.size() != i28) ? null : sycVar.usernames.get(0).username;
                                    b23.usernames.clear();
                                } else {
                                    str = null;
                                }
                                y0d y0dVar3 = new y0d();
                                y0dVar3.id = sycVar.user_id;
                                y0dVar3.first_name = sycVar.first_name;
                                y0dVar3.last_name = sycVar.last_name;
                                ArrayList<g1d> arrayList17 = sycVar.usernames;
                                y0dVar3.username = (arrayList17 == null || arrayList17.size() != 1) ? str : sycVar.usernames.get(0).username;
                                arrayList14.add(y0dVar3);
                            } else {
                                if (zscVar instanceof ruc) {
                                    ruc rucVar = (ruc) zscVar;
                                    eyb eybVar = rucVar.peer;
                                    i17 = i34;
                                    i18 = i32;
                                    i19 = i33;
                                    i20 = i35;
                                    i21 = i14;
                                    i22 = i15;
                                    arrayList9 = arrayList14;
                                    arrayList10 = arrayList15;
                                    if (!gj7Var.R3(eybVar instanceof fyb ? fj3.n(((fyb) eybVar).peer) : 0L, rucVar.pinned, null, -1L)) {
                                        gj7Var.getUserConfig().x(rucVar.folder_id, false);
                                        gj7Var.getUserConfig().u(false);
                                        gj7Var.o3(rucVar.folder_id);
                                    }
                                } else {
                                    arrayList9 = arrayList14;
                                    arrayList10 = arrayList15;
                                    i17 = i34;
                                    i18 = i32;
                                    i19 = i33;
                                    i20 = i35;
                                    i21 = i14;
                                    i22 = i15;
                                    int i38 = 1;
                                    if (zscVar instanceof wwc) {
                                        wwc wwcVar = (wwc) zscVar;
                                        gj7Var.getUserConfig().x(wwcVar.folder_id, false);
                                        gj7Var.getUserConfig().u(false);
                                        if (wwcVar.order != null) {
                                            ArrayList arrayList18 = new ArrayList();
                                            ArrayList<eyb> arrayList19 = wwcVar.order;
                                            int size4 = arrayList19.size();
                                            int i39 = 0;
                                            while (i39 < size4) {
                                                eyb eybVar2 = arrayList19.get(i39);
                                                if (eybVar2 instanceof fyb) {
                                                    cic cicVar = ((fyb) eybVar2).peer;
                                                    long j9 = cicVar.user_id;
                                                    if (j9 != 0) {
                                                        j8 = j9;
                                                    } else {
                                                        long j10 = cicVar.chat_id;
                                                        j8 = j10 != 0 ? -j10 : -cicVar.channel_id;
                                                    }
                                                    i38 = 1;
                                                } else {
                                                    j8 = 0;
                                                }
                                                i39 = fhg.f(i39, i38, j8, arrayList18);
                                            }
                                        }
                                        gj7Var.o3(wwcVar.folder_id);
                                    } else if (zscVar instanceof kwc) {
                                        kwc kwcVar = (kwc) zscVar;
                                        long n = fj3.n(kwcVar.peer);
                                        int i40 = kwcVar.story_id;
                                        TLRPC.Message message = new TLRPC.Message();
                                        message.id = -i40;
                                        message.dialog_id = n;
                                        message.peer_id = gj7Var.C1(n);
                                        message.date = gj7Var.getConnectionsManager().getCurrentTime();
                                        qzc b24 = gj7Var.getMessagesController().b2(Long.valueOf(message.dialog_id));
                                        if (b24 == null || !A1(gj7Var.currentAccount).getBoolean("EnableReactionsPreview", true)) {
                                            z11 = false;
                                            message.message = ki6.Z(2131746087, new Object[0]);
                                        } else {
                                            id9 a = id9.e(kwcVar.reaction).a();
                                            if (a.f != null) {
                                                message.message = ki6.Z(2131746088, n6f.j(b24), a.f);
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                                message.message = ki6.Z(2131746087, new Object[0]);
                                            }
                                        }
                                        ArrayList arrayList20 = new ArrayList();
                                        xa7 xa7Var2 = new xa7(gj7Var.currentAccount, message, z11, z11);
                                        xa7Var2.J = true;
                                        xa7Var2.a = (byte) 1;
                                        if (b24 == null || n6f.z(b24)) {
                                            xa7Var2.c = ki6.L0(2131746086);
                                        } else {
                                            xa7Var2.c = n6f.j(b24);
                                        }
                                        arrayList20.add(xa7Var2);
                                        gj7Var.getNotificationsController().K(arrayList20, true, false, null);
                                    } else {
                                        byte b = 2;
                                        if (zscVar instanceof gyc) {
                                            gyc gycVar = (gyc) zscVar;
                                            boolean z12 = gycVar.balance instanceof TL_stars.TL_starsTonAmount;
                                            o5b.v(gj7Var.currentAccount, z12).j0(gycVar.balance);
                                            o5b.v(gj7Var.currentAccount, z12).Q(false);
                                        } else {
                                            if (zscVar instanceof qyc) {
                                                qyc qycVar = (qyc) zscVar;
                                                qzc b25 = gj7Var.b2(Long.valueOf(qycVar.user_id));
                                                if (arrayList2 != null) {
                                                    for (int i41 = 0; i41 < arrayList2.size(); i41++) {
                                                        qzcVar = (qzc) arrayList2.get(i41);
                                                        if (qzcVar != null && qzcVar.id == qycVar.user_id) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                qzcVar = null;
                                                if (qzcVar == null || (userProfilePhoto = qzcVar.photo) == null) {
                                                    arrayList11 = arrayList9;
                                                } else {
                                                    if (b25 != null) {
                                                        b25.photo = userProfilePhoto;
                                                    }
                                                    y0d y0dVar4 = new y0d();
                                                    y0dVar4.id = qzcVar.id;
                                                    y0dVar4.photo = qzcVar.photo;
                                                    arrayList11 = arrayList9;
                                                    arrayList11.add(y0dVar4);
                                                }
                                                if (n6f.D(b25)) {
                                                    i23 = i22;
                                                    gj7Var.getNotificationCenter().k(i23, new Object[0]);
                                                } else {
                                                    i23 = i22;
                                                }
                                            } else {
                                                i23 = i22;
                                                arrayList11 = arrayList9;
                                                if (zscVar instanceof tyc) {
                                                    tyc tycVar = (tyc) zscVar;
                                                    qzc b26 = gj7Var.b2(Long.valueOf(tycVar.user_id));
                                                    if (b26 != null) {
                                                        b26.phone = tycVar.phone;
                                                        Utilities.h.b(new zd7(gj7Var, b26, b));
                                                        if (n6f.D(b26)) {
                                                            gj7Var.getNotificationCenter().k(i23, new Object[0]);
                                                        }
                                                    }
                                                    y0d y0dVar5 = new y0d();
                                                    y0dVar5.id = tycVar.user_id;
                                                    y0dVar5.phone = tycVar.phone;
                                                    arrayList11.add(y0dVar5);
                                                } else if (zscVar instanceof lwc) {
                                                    lwc lwcVar = (lwc) zscVar;
                                                    if (lwcVar.notify_settings instanceof iic) {
                                                        i7 |= 32;
                                                        if (editor2 == null) {
                                                            editor2 = gj7Var.c4.edit();
                                                        }
                                                        SharedPreferences.Editor editor3 = editor2;
                                                        gj7Var.getConnectionsManager().getCurrentTime();
                                                        ugc ugcVar = lwcVar.peer;
                                                        if (ugcVar instanceof zgc) {
                                                            editor = editor3;
                                                            cic cicVar2 = ((zgc) ugcVar).peer;
                                                            long j11 = cicVar2.user_id;
                                                            if (j11 != 0) {
                                                                j6 = j11;
                                                            } else {
                                                                long j12 = cicVar2.chat_id;
                                                                j6 = j12 != 0 ? -j12 : -cicVar2.channel_id;
                                                            }
                                                            j7 = 0;
                                                        } else if (ugcVar instanceof ygc) {
                                                            ygc ygcVar = (ygc) ugcVar;
                                                            cic cicVar3 = ygcVar.peer;
                                                            j6 = cicVar3.user_id;
                                                            if (j6 == 0) {
                                                                long j13 = cicVar3.chat_id;
                                                                j6 = j13 != 0 ? -j13 : -cicVar3.channel_id;
                                                            }
                                                            editor = editor3;
                                                            j7 = ygcVar.top_msg_id;
                                                        } else {
                                                            if (ugcVar instanceof wgc) {
                                                                hic hicVar = lwcVar.notify_settings;
                                                                if ((hicVar.flags & 1) != 0) {
                                                                    editor3.putBoolean("EnablePreviewGroup", hicVar.show_previews);
                                                                }
                                                                if ((lwcVar.notify_settings.flags & 4) != 0) {
                                                                    int i42 = gj7Var.c4.getInt("EnableGroup2", 0);
                                                                    int i43 = lwcVar.notify_settings.mute_until;
                                                                    if (i42 != i43) {
                                                                        editor3.putInt("EnableGroup2", i43);
                                                                        editor3.putBoolean("overwrite_group", true);
                                                                        nm.h3(new sd7(gj7Var, (byte) 19));
                                                                    }
                                                                }
                                                                editor = editor3;
                                                                gj7Var.getNotificationsController().k0.a(lwcVar.notify_settings.android_sound, editor, 0L, 0L, 0);
                                                            } else {
                                                                if (ugcVar instanceof ahc) {
                                                                    hic hicVar2 = lwcVar.notify_settings;
                                                                    if ((hicVar2.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewAll", hicVar2.show_previews);
                                                                    }
                                                                    int i44 = lwcVar.notify_settings.flags;
                                                                    if (gj7Var.c4.contains("EnableAllStories")) {
                                                                        z10 = true;
                                                                        bool = Boolean.valueOf(gj7Var.c4.getBoolean("EnableAllStories", true));
                                                                    } else {
                                                                        z10 = true;
                                                                        bool = null;
                                                                    }
                                                                    Boolean valueOf = gj7Var.c4.contains("EnableHideStoriesSenders") ? Boolean.valueOf(gj7Var.c4.getBoolean("EnableHideStoriesSenders", z10)) : null;
                                                                    hic hicVar3 = lwcVar.notify_settings;
                                                                    if ((hicVar3.flags & 64) != 0) {
                                                                        boolean z13 = !hicVar3.stories_muted;
                                                                        Boolean valueOf2 = Boolean.valueOf(z13);
                                                                        editor3.putBoolean("EnableAllStories", z13);
                                                                        bool2 = valueOf2;
                                                                    } else {
                                                                        bool2 = null;
                                                                    }
                                                                    hic hicVar4 = lwcVar.notify_settings;
                                                                    if ((hicVar4.flags & 128) != 0) {
                                                                        boolean z14 = hicVar4.stories_hide_sender;
                                                                        bool3 = Boolean.valueOf(z14);
                                                                        editor3.putBoolean("EnableHideStoriesSenders", z14);
                                                                    } else {
                                                                        bool3 = null;
                                                                    }
                                                                    if ((bool == null) == (bool2 == null)) {
                                                                        if ((valueOf == null) == (bool3 == null)) {
                                                                            if (bool != null) {
                                                                            }
                                                                            if (valueOf != null) {
                                                                            }
                                                                            gj7Var.getNotificationsController().k0.a(lwcVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                            if ((lwcVar.notify_settings.flags & 4) != 0) {
                                                                                int i45 = gj7Var.c4.getInt("EnableAll2", 0);
                                                                                int i46 = lwcVar.notify_settings.mute_until;
                                                                                if (i45 != i46) {
                                                                                    editor3.putInt("EnableAll2", i46);
                                                                                    editor3.putBoolean("overwrite_private", true);
                                                                                    nm.h3(new sd7(gj7Var, (byte) 20));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    editor3.putBoolean("overwrite_stories", true);
                                                                    gj7Var.getNotificationsController().k0.a(lwcVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                    if ((lwcVar.notify_settings.flags & 4) != 0) {
                                                                    }
                                                                } else if (ugcVar instanceof vgc) {
                                                                    hic hicVar5 = lwcVar.notify_settings;
                                                                    if ((hicVar5.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewChannel", hicVar5.show_previews);
                                                                    }
                                                                    if ((lwcVar.notify_settings.flags & 4) != 0) {
                                                                        int i47 = gj7Var.c4.getInt("EnableChannel2", 0);
                                                                        int i48 = lwcVar.notify_settings.mute_until;
                                                                        if (i47 != i48) {
                                                                            editor3.putInt("EnableChannel2", i48);
                                                                            editor3.putBoolean("overwrite_channel", true);
                                                                            nm.h3(new sd7(gj7Var, (byte) 21));
                                                                        }
                                                                    }
                                                                    editor = editor3;
                                                                    gj7Var.getNotificationsController().k0.a(lwcVar.notify_settings.android_sound, editor, 0L, 0L, 2);
                                                                }
                                                                editor = editor3;
                                                            }
                                                            xl7 messagesStorage = gj7Var.getMessagesStorage();
                                                            messagesStorage.a.b(new lj7(messagesStorage, (byte) 14));
                                                            editor2 = editor;
                                                        }
                                                        long j14 = j6;
                                                        ly7 ly7Var = gj7Var.getNotificationsController().k0;
                                                        hic hicVar6 = lwcVar.notify_settings;
                                                        ly7Var.getClass();
                                                        if (hicVar6 != null) {
                                                            Utilities.e.b(new p50((Object) ly7Var, j14, j7, (Object) hicVar6, (byte) 12));
                                                        }
                                                        xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                                                        messagesStorage2.a.b(new lj7(messagesStorage2, (byte) 14));
                                                        editor2 = editor;
                                                    }
                                                } else if (zscVar instanceof cyc) {
                                                    eta.n(gj7Var.currentAccount).A((cyc) zscVar);
                                                } else if (zscVar instanceof bwc) {
                                                    gj7Var.V1().b((bwc) zscVar);
                                                } else if (zscVar instanceof cwc) {
                                                    gj7Var.V1().c((cwc) zscVar);
                                                } else if (zscVar instanceof ltc) {
                                                    ltc ltcVar = (ltc) zscVar;
                                                    yxb yxbVar2 = (yxb) gj7Var.W.f(-ltcVar.channel_id);
                                                    tub O0 = gj7Var.O0(Long.valueOf(ltcVar.channel_id));
                                                    if (O0 != null) {
                                                        if (yxbVar2 == null && (O0 instanceof xwb) && !O0.left) {
                                                            Utilities.d.b(new d77(gj7Var, ltcVar, (byte) 16));
                                                        } else if (pe2.r0(O0) && yxbVar2 != null && !gj7Var.H2(yxbVar2.id) && ((yxbVar = gj7Var.v2) == null || yxbVar.id != yxbVar2.id)) {
                                                            gj7Var.V(0, yxbVar2.id, false);
                                                        }
                                                        if (((O0 instanceof ywb) || O0.kicked) && (i1 = gj7Var.i1(O0.id, false, null)) != null) {
                                                            hvc hvcVar = new hvc();
                                                            hvcVar.peer = gj7Var.C1(-O0.id);
                                                            k1c k1cVar = new k1c();
                                                            hvcVar.call = k1cVar;
                                                            a1c a1cVar = i1.b;
                                                            k1cVar.id = a1cVar.id;
                                                            k1cVar.access_hash = a1cVar.access_hash;
                                                            i1.p(k1cVar);
                                                            if (VoIPService.getSharedInstance() != null) {
                                                                VoIPService.getSharedInstance().onGroupCallUpdated(hvcVar.call);
                                                            }
                                                        }
                                                    }
                                                    i6 |= TLObject.FLAG_13;
                                                    gj7Var.j3(0, ltcVar.channel_id, true);
                                                } else if (zscVar instanceof vtc) {
                                                    vtc vtcVar = (vtc) zscVar;
                                                    tub O02 = gj7Var.O0(Long.valueOf(vtcVar.chat_id));
                                                    if (O02 != null && ((O02 instanceof hxb) || O02.kicked)) {
                                                        ne2 i110 = gj7Var.i1(O02.id, false, null);
                                                        if (i110 != null) {
                                                            hvc hvcVar2 = new hvc();
                                                            hvcVar2.peer = gj7Var.C1(-O02.id);
                                                            k1c k1cVar2 = new k1c();
                                                            hvcVar2.call = k1cVar2;
                                                            a1c a1cVar2 = i110.b;
                                                            k1cVar2.id = a1cVar2.id;
                                                            k1cVar2.access_hash = a1cVar2.access_hash;
                                                            i110.p(k1cVar2);
                                                            if (VoIPService.getSharedInstance() != null) {
                                                                VoIPService.getSharedInstance().onGroupCallUpdated(hvcVar2.call);
                                                            }
                                                        }
                                                        yxb yxbVar3 = (yxb) gj7Var.W.f(-O02.id);
                                                        if (yxbVar3 != null) {
                                                            i27 = 0;
                                                            gj7Var.V(0, yxbVar3.id, false);
                                                            i6 |= TLObject.FLAG_13;
                                                            gj7Var.j3(i27, vtcVar.chat_id, true);
                                                        }
                                                    }
                                                    i27 = 0;
                                                    i6 |= TLObject.FLAG_13;
                                                    gj7Var.j3(i27, vtcVar.chat_id, true);
                                                } else if (zscVar instanceof wtc) {
                                                    wtc wtcVar = (wtc) zscVar;
                                                    cic cicVar4 = wtcVar.peer;
                                                    long j15 = cicVar4.channel_id;
                                                    if (j15 == 0) {
                                                        j15 = cicVar4.chat_id;
                                                    }
                                                    tub O03 = gj7Var.O0(Long.valueOf(j15));
                                                    if (O03 != null) {
                                                        O03.default_banned_rights = wtcVar.default_banned_rights;
                                                        nm.h3(new he7(gj7Var, O03, (byte) 1));
                                                    }
                                                } else if (zscVar instanceof dtc) {
                                                    dtc dtcVar = (dtc) zscVar;
                                                    gj7Var.getMediaDataController().n2(xa7.G1(dtcVar.peer), dtcVar);
                                                } else if (zscVar instanceof iyc) {
                                                    gj7Var.getMediaDataController().d1(0, false, true);
                                                } else if (zscVar instanceof jyc) {
                                                    jyc jycVar = (jyc) zscVar;
                                                    gj7Var.getMediaDataController().T1(jycVar.masks ? 1 : jycVar.emojis ? 5 : 0, jycVar.order);
                                                } else {
                                                    boolean z15 = zscVar instanceof sxc;
                                                    if (z15) {
                                                        gj7Var.getMediaDataController().Y0(true);
                                                    } else if (z15) {
                                                        gj7Var.getMediaDataController().c1(true);
                                                    } else if (zscVar instanceof wxc) {
                                                        gj7Var.L1(0L, true);
                                                    } else if (zscVar instanceof ayc) {
                                                        c.F(gj7Var.currentAccount).c0((ayc) zscVar);
                                                    } else if (zscVar instanceof wyc) {
                                                        c.F(gj7Var.currentAccount).d0((wyc) zscVar);
                                                    } else if (zscVar instanceof xyc) {
                                                        c.F(gj7Var.currentAccount).e0((xyc) zscVar);
                                                    } else if (zscVar instanceof zyc) {
                                                        c.F(gj7Var.currentAccount).g.p(((zyc) zscVar).session);
                                                    } else if (zscVar instanceof dvc) {
                                                        gj7Var.getMediaDataController().Z0(false, false, true, 2);
                                                    } else if (zscVar instanceof euc) {
                                                        gj7Var.getContactsController().l();
                                                    } else if (zscVar instanceof jwc) {
                                                        gj7Var.getMediaDataController().b(((jwc) zscVar).stickerset);
                                                    } else if (zscVar instanceof vxc) {
                                                        gj7Var.e4.edit().putLong("lastGifLoadTime", 0L).commit();
                                                    } else if (zscVar instanceof txc) {
                                                        gj7Var.e4.edit().putLong("lastStickersLoadTime", 0L).commit();
                                                    } else {
                                                        if (zscVar instanceof tuc) {
                                                            tuc tucVar = (tuc) zscVar;
                                                            cic cicVar5 = tucVar.peer;
                                                            long j16 = cicVar5.user_id;
                                                            if (j16 == 0) {
                                                                long j17 = cicVar5.channel_id;
                                                                j16 = j17 != 0 ? -j17 : -cicVar5.chat_id;
                                                            }
                                                            long j18 = j16;
                                                            cic cicVar6 = tucVar.saved_peer_id;
                                                            long n2 = cicVar6 != null ? fj3.n(cicVar6) : tucVar.top_msg_id;
                                                            gj7Var.getMediaDataController().D1(j18, n2, tucVar.draft);
                                                            gj7Var.getMediaDataController().V1(j18, n2, tucVar.draft, null, true);
                                                            i14 = i21;
                                                            i24 = i19;
                                                            z2 = true;
                                                        } else if (zscVar instanceof kyc) {
                                                            gj7Var.S1().h0(((kyc) zscVar).stealth_mode);
                                                        } else if (zscVar instanceof jxc) {
                                                            gj7Var.getMediaDataController().g1(false, false);
                                                        } else if (zscVar instanceof ixc) {
                                                            gj7Var.getMediaDataController().g1(true, false);
                                                        } else if (zscVar instanceof awc) {
                                                            awc awcVar = (awc) zscVar;
                                                            gj7Var.getMediaDataController().k1(awcVar.stickerset, awcVar.emojis, awcVar.masks);
                                                        } else if (zscVar instanceof xwc) {
                                                            xwc xwcVar = (xwc) zscVar;
                                                            long j19 = -fj3.n(xwcVar.peer);
                                                            ArrayList h = gj7Var.m4.h(j19);
                                                            h.remove(Integer.valueOf(xwcVar.topic_id));
                                                            if (xwcVar.pinned) {
                                                                h.add(0, Integer.valueOf(xwcVar.topic_id));
                                                            }
                                                            gj7Var.m4.a(j19, h, true);
                                                        } else {
                                                            boolean z16 = false;
                                                            if (zscVar instanceof ywc) {
                                                                ywc ywcVar = (ywc) zscVar;
                                                                long n3 = fj3.n(ywcVar.peer);
                                                                ArrayList<Integer> arrayList21 = ywcVar.order;
                                                                tte tteVar = gj7Var.m4;
                                                                long j20 = -n3;
                                                                if (arrayList21 != null) {
                                                                    tteVar.a(j20, arrayList21, true);
                                                                } else {
                                                                    tteVar.getClass();
                                                                    nm.h3(new zq2((Object) tteVar, j20, z16, (byte) 6));
                                                                }
                                                            } else if (zscVar instanceof wuc) {
                                                                wuc wucVar = (wuc) zscVar;
                                                                gj7Var.m4.s(fj3.n(wucVar.peer), wucVar);
                                                            } else if (zscVar instanceof mvc) {
                                                                mvc mvcVar = (mvc) zscVar;
                                                                ne2 ne2Var = (ne2) gj7Var.i1.f(mvcVar.call.id);
                                                                if (ne2Var != null) {
                                                                    ne2Var.q(mvcVar, false);
                                                                }
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                    VoIPService.getSharedInstance().onGroupCallParticipantsUpdate(mvcVar);
                                                                }
                                                            } else if (zscVar instanceof hvc) {
                                                                hvc hvcVar3 = (hvc) zscVar;
                                                                if (hvcVar3.live_story) {
                                                                    gj7Var.getNotificationCenter().k(yv7.y2, Long.valueOf(fj3.n(hvcVar3.peer)), hvcVar3.call);
                                                                }
                                                                ne2 ne2Var2 = (ne2) gj7Var.i1.f(hvcVar3.call.id);
                                                                if (ne2Var2 != null) {
                                                                    ne2Var2.p(hvcVar3.call);
                                                                    tub O04 = gj7Var.O0(Long.valueOf(ne2Var2.c));
                                                                    if (O04 != null) {
                                                                        O04.call_active = hvcVar3.call instanceof j1c;
                                                                    }
                                                                } else {
                                                                    cic cicVar7 = hvcVar3.peer;
                                                                    if (cicVar7 != null && (P02 = gj7Var.P0((j5 = -fj3.n(cicVar7)))) != null) {
                                                                        h4c h4cVar = P02.call;
                                                                        if (h4cVar == null) {
                                                                            i26 = 0;
                                                                        } else if (h4cVar.id != hvcVar3.call.id) {
                                                                            i26 = 0;
                                                                        }
                                                                        gj7Var.j3(i26, j5, true);
                                                                    }
                                                                }
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                    VoIPService.getSharedInstance().onGroupCallUpdated(hvcVar3.call);
                                                                }
                                                            } else if (zscVar instanceof twc) {
                                                                wic wicVar = ((twc) zscVar).phone_call;
                                                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                                                if (y21.a) {
                                                                    tg4.b("Received call in update: " + wicVar);
                                                                    vs8.r(wicVar.id, new StringBuilder("call id "));
                                                                }
                                                                VoIPDebugToSend voIPDebugToSend = gj7Var.k1;
                                                                if (voIPDebugToSend != null && (wicVar instanceof gjc)) {
                                                                    gjc gjcVar = (gjc) wicVar;
                                                                    voIPDebugToSend.done(gjcVar.id, gjcVar.need_debug);
                                                                }
                                                                if (wicVar instanceof ijc) {
                                                                    if ((gj7Var.f3 / 1000) + wicVar.date >= gj7Var.getConnectionsManager().getCurrentTime()) {
                                                                        if (dx7.c(a.b).a()) {
                                                                            z8 = false;
                                                                        } else if (!a.x && a.w) {
                                                                            z8 = true;
                                                                        } else if (y21.a) {
                                                                            tg4.b("Ignoring incoming call because notifications are disabled in system");
                                                                        }
                                                                        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                                                                        try {
                                                                        } catch (Throwable th) {
                                                                            tg4.f(th);
                                                                        }
                                                                        if (Build.VERSION.SDK_INT < 31 ? telephonyManager.getCallState() != 0 : pe.b(a.b, "android.permission.READ_PHONE_STATE") == 0 && telephonyManager.getCallStateForSubscription() != 0) {
                                                                            z9 = false;
                                                                            tg4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z9);
                                                                            if (sharedInstance != null && VoIPService.callIShouldHavePutIntoIntent == null && z9) {
                                                                                if (y21.a) {
                                                                                    vs8.r(wicVar.id, new StringBuilder("Starting service for call "));
                                                                                }
                                                                                VoIPService.callIShouldHavePutIntoIntent = wicVar;
                                                                                tg4.d("set VoIPService.callIShouldHavePutIntoIntent = " + wicVar);
                                                                                Intent intent = new Intent(a.b, (Class<?>) VoIPService.class);
                                                                                intent.putExtra("is_outgoing", false);
                                                                                intent.putExtra("user_id", wicVar.participant_id == gj7Var.getUserConfig().e() ? wicVar.admin_id : wicVar.participant_id);
                                                                                intent.putExtra("account", gj7Var.currentAccount);
                                                                                intent.putExtra("notifications_disabled", z8);
                                                                                try {
                                                                                    int i49 = Build.VERSION.SDK_INT;
                                                                                    if (i49 >= 33) {
                                                                                        intent.putExtra("accept", true);
                                                                                        VoIPPreNotificationService.show(a.b, intent, wicVar);
                                                                                    } else if (z8 || i49 < 26) {
                                                                                        a.b.startService(intent);
                                                                                    } else {
                                                                                        a.b.startForegroundService(intent);
                                                                                    }
                                                                                    if (a.x || !a.w) {
                                                                                        gj7Var.f4 = true;
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    tg4.f(th2);
                                                                                }
                                                                            } else if (sharedInstance != null || sharedInstance.getAccount() == gj7Var.currentAccount || sharedInstance.getUser() == null || sharedInstance.getUser().id != gj7Var.getUserConfig().e()) {
                                                                                if (y21.a) {
                                                                                    tg4.b("Auto-declining call " + wicVar.id + " because there's already active one");
                                                                                }
                                                                                t7e t7eVar = new t7e();
                                                                                d6c d6cVar = new d6c();
                                                                                t7eVar.peer = d6cVar;
                                                                                d6cVar.access_hash = wicVar.access_hash;
                                                                                d6cVar.id = wicVar.id;
                                                                                t7eVar.reason = new yic();
                                                                                tg4.d("discardCall " + t7eVar.reason);
                                                                                gj7Var.getConnectionsManager().sendRequest(t7eVar, new ld7(gj7Var, (byte) 8));
                                                                            }
                                                                        }
                                                                        z9 = true;
                                                                        tg4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z9);
                                                                        if (sharedInstance != null) {
                                                                        }
                                                                        if (sharedInstance != null) {
                                                                        }
                                                                        if (y21.a) {
                                                                        }
                                                                        t7e t7eVar2 = new t7e();
                                                                        d6c d6cVar2 = new d6c();
                                                                        t7eVar2.peer = d6cVar2;
                                                                        d6cVar2.access_hash = wicVar.access_hash;
                                                                        d6cVar2.id = wicVar.id;
                                                                        t7eVar2.reason = new yic();
                                                                        tg4.d("discardCall " + t7eVar2.reason);
                                                                        gj7Var.getConnectionsManager().sendRequest(t7eVar2, new ld7(gj7Var, (byte) 8));
                                                                    } else if (y21.a) {
                                                                        tg4.b("ignoring too old call");
                                                                    }
                                                                } else if (sharedInstance == null || sharedInstance.getAccount() != gj7Var.currentAccount || wicVar == null) {
                                                                    if (wicVar instanceof gjc) {
                                                                        VoIPPreNotificationService.dismiss(a.b, false);
                                                                    }
                                                                    if (VoIPService.callIShouldHavePutIntoIntent != null) {
                                                                        if (y21.a) {
                                                                            tg4.b("Updated the call while the service is starting");
                                                                        }
                                                                        if (wicVar.id == VoIPService.callIShouldHavePutIntoIntent.id) {
                                                                            if (wicVar instanceof gjc) {
                                                                                wicVar = null;
                                                                            }
                                                                            VoIPService.callIShouldHavePutIntoIntent = wicVar;
                                                                            tg4.d("(2) set VoIPService.callIShouldHavePutIntoIntent = " + VoIPService.callIShouldHavePutIntoIntent);
                                                                        }
                                                                    }
                                                                } else {
                                                                    sharedInstance.onCallUpdated(wicVar);
                                                                }
                                                            } else if (zscVar instanceof suc) {
                                                                suc sucVar = (suc) zscVar;
                                                                eyb eybVar3 = sucVar.peer;
                                                                if (eybVar3 instanceof fyb) {
                                                                    cic cicVar8 = ((fyb) eybVar3).peer;
                                                                    long j21 = cicVar8.user_id;
                                                                    if (j21 != 0) {
                                                                        j4 = j21;
                                                                    } else {
                                                                        long j22 = cicVar8.chat_id;
                                                                        j4 = j22 != 0 ? -j22 : -cicVar8.channel_id;
                                                                    }
                                                                } else {
                                                                    j4 = 0;
                                                                }
                                                                gj7Var.getMessagesStorage().L1(j4, sucVar.unread);
                                                                yxb yxbVar4 = (yxb) gj7Var.W.f(j4);
                                                                if (yxbVar4 != null) {
                                                                    boolean z17 = yxbVar4.unread_mark;
                                                                    boolean z18 = sucVar.unread;
                                                                    if (z17 != z18) {
                                                                        yxbVar4.unread_mark = z18;
                                                                        if (yxbVar4.unread_count == 0) {
                                                                            gj7Var.s2(j4, 0L);
                                                                        }
                                                                        i6 |= 256;
                                                                        i7 |= 64;
                                                                    }
                                                                }
                                                            } else if (zscVar instanceof vvc) {
                                                                vvc vvcVar = (vvc) zscVar;
                                                                gj7Var.getNotificationCenter().k(yv7.h1, Long.valueOf(vvcVar.poll_id), vvcVar.poll, vvcVar.results);
                                                            } else if (zscVar instanceof qwc) {
                                                                qwc qwcVar = (qwc) zscVar;
                                                                cic cicVar9 = qwcVar.peer;
                                                                gj7Var.M4(cicVar9 instanceof tic ? cicVar9.user_id : -(cicVar9 instanceof ric ? cicVar9.chat_id : cicVar9.channel_id), qwcVar.settings);
                                                            } else if (zscVar instanceof pwc) {
                                                                gj7Var.getNotificationCenter().k(yv7.k1, zscVar);
                                                            } else if (zscVar instanceof xvc) {
                                                                xvc xvcVar = (xvc) zscVar;
                                                                long G1 = xa7.G1(xvcVar.peer);
                                                                long A = o5b.t(gj7Var.currentAccount).A(xvcVar.msg_id, G1);
                                                                if (A != 0) {
                                                                    j3 = G1;
                                                                    xa7.g(gj7Var.currentAccount, xvcVar.reactions, (int) A, o5b.t(gj7Var.currentAccount).y(h5b.a(xvcVar.msg_id, G1), xvcVar.reactions), true);
                                                                } else {
                                                                    j3 = G1;
                                                                }
                                                                gj7Var.getNotificationCenter().k(yv7.q1, Long.valueOf(j3), Integer.valueOf(xvcVar.msg_id), xvcVar.reactions);
                                                            } else if (zscVar instanceof tvc) {
                                                                tvc tvcVar = (tvc) zscVar;
                                                                gj7Var.getNotificationCenter().k(yv7.r1, Long.valueOf(fj3.n(tvcVar.peer)), Integer.valueOf(tvcVar.msg_id), tvcVar.extended_media);
                                                            } else if (zscVar instanceof nyc) {
                                                                aje.I1(null, null, ((nyc) zscVar).theme, gj7Var.currentAccount, true);
                                                            } else if (zscVar instanceof ouc) {
                                                                gj7Var.p3(true, null);
                                                            } else if (zscVar instanceof puc) {
                                                                gj7Var.p3(true, null);
                                                            } else if (zscVar instanceof quc) {
                                                                gj7Var.p3(true, null);
                                                            } else if (zscVar instanceof rxc) {
                                                                gj7Var.getNotificationCenter().k(yv7.E1, new Object[0]);
                                                            } else if (zscVar instanceof dzc) {
                                                                gj7Var.getNotificationCenter().k(yv7.B1, Long.valueOf(((dzc) zscVar).query_id));
                                                            } else if (zscVar instanceof ctc) {
                                                                gj7Var.getMediaDataController().H0();
                                                            } else if (zscVar instanceof ovc) {
                                                                ovc ovcVar = (ovc) zscVar;
                                                                xr0.b(gj7Var.currentAccount).a(fj3.n(ovcVar.peer), ovcVar.query_id, ovcVar.result);
                                                            } else if (zscVar instanceof etc) {
                                                                etc etcVar = (etc) zscVar;
                                                                gj7Var.getNotificationCenter().k(yv7.U2, Long.valueOf(etcVar.bot_id), etcVar.button);
                                                            } else {
                                                                if (zscVar instanceof ftc) {
                                                                    ftc ftcVar = (ftc) zscVar;
                                                                    rzc c2 = gj7Var.c2(ftcVar.bot_id);
                                                                    if (c2 != null) {
                                                                        c2.bot_profile_widget = ftcVar.widget;
                                                                        gj7Var.getMessagesStorage().q2(c2, true);
                                                                        i24 = i19;
                                                                        gj7Var.getNotificationCenter().k(i24, Long.valueOf(ftcVar.bot_id), c2);
                                                                    } else {
                                                                        i24 = i19;
                                                                    }
                                                                } else {
                                                                    i24 = i19;
                                                                    if (zscVar instanceof gtc) {
                                                                        gtc gtcVar = (gtc) zscVar;
                                                                        rzc c22 = gj7Var.c2(gtcVar.bot_id);
                                                                        if (c22 != null && (nrbVar = c22.bot_profile_widget) != null) {
                                                                            nrbVar.chat_data = gtcVar.chat_data;
                                                                            gj7Var.getMessagesStorage().q2(c22, true);
                                                                        }
                                                                        fyf.t(gj7Var.currentAccount, gtcVar.chat_data, gtcVar.bot_id);
                                                                    } else {
                                                                        if (zscVar instanceof exc) {
                                                                            exc excVar = (exc) zscVar;
                                                                            i25 = i21;
                                                                            gj7Var.getNotificationCenter().k(i25, Long.valueOf(-excVar.channel_id), Integer.valueOf(excVar.top_msg_id), Integer.valueOf(excVar.read_max_id), 0);
                                                                            if (excVar.broadcast_id != 0) {
                                                                                gj7Var.getMessagesStorage().k2(excVar.read_max_id, 0, excVar.broadcast_id, excVar.broadcast_post);
                                                                                gj7Var.getNotificationCenter().k(yv7.A, Long.valueOf(excVar.broadcast_id), Integer.valueOf(excVar.broadcast_post), Integer.valueOf(excVar.read_max_id));
                                                                            }
                                                                        } else {
                                                                            i25 = i21;
                                                                            if (zscVar instanceof fxc) {
                                                                                fxc fxcVar = (fxc) zscVar;
                                                                                gj7Var.getNotificationCenter().k(i25, Long.valueOf(-fxcVar.channel_id), Integer.valueOf(fxcVar.top_msg_id), 0, Integer.valueOf(fxcVar.read_max_id));
                                                                            } else if (zscVar instanceof oxc) {
                                                                                oxc oxcVar = (oxc) zscVar;
                                                                                i14 = i25;
                                                                                gj7Var.getNotificationCenter().k(i20, Long.valueOf(-oxcVar.channel_id), Long.valueOf(fj3.n(oxcVar.saved_peer_id)), Integer.valueOf(oxcVar.read_max_id), 0);
                                                                                gj7Var.getMessagesStorage().k2(oxcVar.read_max_id, 0, oxcVar.channel_id, fj3.n(oxcVar.saved_peer_id));
                                                                            } else {
                                                                                i14 = i25;
                                                                                if (zscVar instanceof pxc) {
                                                                                    pxc pxcVar = (pxc) zscVar;
                                                                                    gj7Var.getNotificationCenter().k(i20, Long.valueOf(-pxcVar.channel_id), Long.valueOf(fj3.n(pxcVar.saved_peer_id)), 0, Integer.valueOf(pxcVar.read_max_id));
                                                                                } else if (zscVar instanceof owc) {
                                                                                    owc owcVar = (owc) zscVar;
                                                                                    long G12 = xa7.G1(owcVar.peer);
                                                                                    if (G12 > 0) {
                                                                                        rzc c23 = gj7Var.c2(G12);
                                                                                        if (c23 != null) {
                                                                                            int i50 = owcVar.ttl_period;
                                                                                            c23.ttl_period = i50;
                                                                                            int i51 = c23.flags;
                                                                                            if (i50 == 0) {
                                                                                                c23.flags = i51 & (-16385);
                                                                                            } else {
                                                                                                c23.flags = i51 | TLObject.FLAG_14;
                                                                                            }
                                                                                        }
                                                                                        j2 = G12;
                                                                                        rzcVar = c23;
                                                                                        P0 = null;
                                                                                    } else {
                                                                                        P0 = gj7Var.P0(-G12);
                                                                                        if (P0 != null) {
                                                                                            int i52 = owcVar.ttl_period;
                                                                                            P0.ttl_period = i52;
                                                                                            boolean z19 = P0 instanceof wub;
                                                                                            j2 = G12;
                                                                                            int i53 = P0.flags;
                                                                                            if (z19) {
                                                                                                if (i52 == 0) {
                                                                                                    P0.flags = i53 & (-16777217);
                                                                                                } else {
                                                                                                    P0.flags = i53 | 16777216;
                                                                                                }
                                                                                            } else if (i52 == 0) {
                                                                                                P0.flags = i53 & (-16385);
                                                                                            } else {
                                                                                                P0.flags = i53 | TLObject.FLAG_14;
                                                                                            }
                                                                                        } else {
                                                                                            j2 = G12;
                                                                                        }
                                                                                        rzcVar = null;
                                                                                    }
                                                                                    if (P0 != null) {
                                                                                        yv7 notificationCenter = gj7Var.getNotificationCenter();
                                                                                        int i54 = yv7.V;
                                                                                        Boolean bool4 = Boolean.FALSE;
                                                                                        notificationCenter.k(i54, P0, 0, bool4, bool4);
                                                                                        gj7Var.getMessagesStorage().T1(P0, false);
                                                                                    } else if (rzcVar != null) {
                                                                                        gj7Var.getNotificationCenter().k(i24, Long.valueOf(j2), rzcVar);
                                                                                        gj7Var.getMessagesStorage().q2(rzcVar, false);
                                                                                    }
                                                                                    xl7 messagesStorage3 = gj7Var.getMessagesStorage();
                                                                                    messagesStorage3.a.b(new wj7(messagesStorage3, owcVar.ttl_period, j2, (byte) 1));
                                                                                    yxb yxbVar5 = (yxb) gj7Var.W.f(j2);
                                                                                    if (yxbVar5 != null) {
                                                                                        yxbVar5.ttl_period = owcVar.ttl_period;
                                                                                        gj7Var.getNotificationCenter().k(2, 0);
                                                                                    }
                                                                                } else if (zscVar instanceof swc) {
                                                                                    gj7Var.getMemberRequestsController().b((swc) zscVar);
                                                                                } else if (zscVar instanceof xxc) {
                                                                                    gj7Var.getMediaDataController().D0.g(true);
                                                                                } else if (zscVar instanceof oyc) {
                                                                                    oyc oycVar = (oyc) zscVar;
                                                                                    if (y21.a) {
                                                                                        StringBuilder sb = new StringBuilder("Transcription update received, pending=");
                                                                                        sb.append(oycVar.pending);
                                                                                        sb.append(" id=");
                                                                                        sb.append(oycVar.transcription_id);
                                                                                        sb.append(" text=");
                                                                                        g59.r(oycVar.text, sb);
                                                                                    }
                                                                                    if ((!oycVar.pending || !TextUtils.isEmpty(oycVar.text)) && (oycVar.pending || !xxe.h(null, oycVar.transcription_id, oycVar.text))) {
                                                                                        gj7Var.getMessagesStorage().h2(oycVar.msg_id, fj3.n(oycVar.peer), oycVar.transcription_id, oycVar.text, !oycVar.pending);
                                                                                        gj7Var.getNotificationCenter().k(yv7.C1, null, Long.valueOf(oycVar.transcription_id), oycVar.text, null, Boolean.valueOf(!oycVar.pending));
                                                                                    }
                                                                                } else if (zscVar instanceof zxc) {
                                                                                    zxc zxcVar = (zxc) zscVar;
                                                                                    gj7Var.S1().t0(fj3.n(zxcVar.peer), zxcVar.story_id, zxcVar.reaction);
                                                                                } else if (zscVar instanceof ttc) {
                                                                                    ttc ttcVar = (ttc) zscVar;
                                                                                    vub P03 = gj7Var.P0(ttcVar.channel_id);
                                                                                    if (P03 != null) {
                                                                                        boolean z20 = P03.view_forum_as_messages;
                                                                                        boolean z21 = ttcVar.enabled;
                                                                                        if (z20 != z21) {
                                                                                            P03.view_forum_as_messages = z21;
                                                                                            int i55 = P03.flags2;
                                                                                            if (z21) {
                                                                                                P03.flags2 = i55 | 64;
                                                                                            } else {
                                                                                                P03.flags2 = i55 & (-65);
                                                                                            }
                                                                                            gj7Var.getMessagesStorage().T1(P03, false);
                                                                                        }
                                                                                    } else {
                                                                                        gj7Var.getMessagesController().j3(0, ttcVar.channel_id, true);
                                                                                    }
                                                                                    yxb U0 = gj7Var.U0(-ttcVar.channel_id);
                                                                                    if (U0 != null) {
                                                                                        boolean z22 = U0.view_forum_as_messages;
                                                                                        boolean z23 = ttcVar.enabled;
                                                                                        if (z22 != z23) {
                                                                                            U0.view_forum_as_messages = z23;
                                                                                            xl7 messagesStorage4 = gj7Var.getMessagesStorage();
                                                                                            messagesStorage4.a.b(new rk7(messagesStorage4, -ttcVar.channel_id, ttcVar.enabled, (byte) 1));
                                                                                        }
                                                                                    } else {
                                                                                        xl7 messagesStorage5 = gj7Var.getMessagesStorage();
                                                                                        messagesStorage5.a.b(new rk7(messagesStorage5, -ttcVar.channel_id, ttcVar.enabled, (byte) 1));
                                                                                    }
                                                                                } else if ((zscVar instanceof axc) || (zscVar instanceof uxc)) {
                                                                                    i20 = i20;
                                                                                    gj7Var.J1().h(zscVar);
                                                                                } else if (!q99.f(gj7Var.currentAccount).j(zscVar, null, 0)) {
                                                                                    if (zscVar instanceof mwc) {
                                                                                        SharedPreferences.Editor edit = gj7Var.d4.edit();
                                                                                        long currentTimeMillis = System.currentTimeMillis();
                                                                                        gj7Var.T3 = currentTimeMillis;
                                                                                        SharedPreferences.Editor putLong = edit.putLong("paidReactionsAnonymousTime", currentTimeMillis);
                                                                                        long dialogId = ((mwc) zscVar).privacy.getDialogId();
                                                                                        gj7Var.U3 = Long.valueOf(dialogId);
                                                                                        putLong.putLong("paidReactionsDialogId", dialogId).apply();
                                                                                        gj7Var.l5 = false;
                                                                                    } else if (zscVar instanceof kxc) {
                                                                                        gj7Var.getNotificationCenter().k(yv7.S, zscVar);
                                                                                    } else if (zscVar instanceof fvc) {
                                                                                        ju7.a(gj7Var.currentAccount, ((fvc) zscVar).settings);
                                                                                    } else if (zscVar instanceof ivc) {
                                                                                        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                                                                        if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                                                                                            conferenceCall.applyUpdate(null, (ivc) zscVar, true, null);
                                                                                        }
                                                                                    } else if (zscVar instanceof auc) {
                                                                                        auc aucVar = (auc) zscVar;
                                                                                        i20 = i20;
                                                                                        gj7Var.K5(aucVar.chat_id, aucVar.user_id, aucVar.rank);
                                                                                    } else {
                                                                                        i20 = i20;
                                                                                        if (zscVar instanceof atc) {
                                                                                            gj7Var.E0().a(((atc) zscVar).settings);
                                                                                        } else if (zscVar instanceof btc) {
                                                                                            rd rdVar = gj7Var.p4;
                                                                                            if (rdVar != null) {
                                                                                                rdVar.a();
                                                                                            }
                                                                                        } else if (zscVar instanceof bzc) {
                                                                                            gj7Var.s((bzc) zscVar);
                                                                                        } else if (zscVar instanceof azc) {
                                                                                            gj7Var.r((azc) zscVar);
                                                                                        } else {
                                                                                            a aVar = a.a;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i20 = i20;
                                                                            }
                                                                        }
                                                                        i14 = i25;
                                                                    }
                                                                }
                                                                i14 = i21;
                                                            }
                                                        }
                                                        arrayList13 = arrayList;
                                                        i33 = i24;
                                                        arrayList14 = arrayList11;
                                                        i31 = i23;
                                                        i30 = i14;
                                                        size = i16;
                                                        i29 = i20;
                                                        i32 = i18;
                                                        arrayList15 = arrayList10;
                                                        i34 = i17 + 1;
                                                    }
                                                }
                                            }
                                            i14 = i21;
                                            i24 = i19;
                                            arrayList13 = arrayList;
                                            i33 = i24;
                                            arrayList14 = arrayList11;
                                            i31 = i23;
                                            i30 = i14;
                                            size = i16;
                                            i29 = i20;
                                            i32 = i18;
                                            arrayList15 = arrayList10;
                                            i34 = i17 + 1;
                                        }
                                    }
                                }
                                i14 = i21;
                                i23 = i22;
                                i24 = i19;
                                arrayList11 = arrayList9;
                                arrayList13 = arrayList;
                                i33 = i24;
                                arrayList14 = arrayList11;
                                i31 = i23;
                                i30 = i14;
                                size = i16;
                                i29 = i20;
                                i32 = i18;
                                arrayList15 = arrayList10;
                                i34 = i17 + 1;
                            }
                        }
                        arrayList11 = arrayList14;
                        arrayList10 = arrayList15;
                        i17 = i34;
                        i18 = i32;
                        i24 = i33;
                        i20 = i35;
                        i23 = i15;
                        arrayList13 = arrayList;
                        i33 = i24;
                        arrayList14 = arrayList11;
                        i31 = i23;
                        i30 = i14;
                        size = i16;
                        i29 = i20;
                        i32 = i18;
                        arrayList15 = arrayList10;
                        i34 = i17 + 1;
                    }
                }
                i16 = size;
                arrayList11 = arrayList14;
                arrayList10 = arrayList15;
                i17 = i34;
                i18 = i32;
                i24 = i33;
                i20 = i35;
                i23 = i15;
                arrayList13 = arrayList;
                i33 = i24;
                arrayList14 = arrayList11;
                i31 = i23;
                i30 = i14;
                size = i16;
                i29 = i20;
                i32 = i18;
                arrayList15 = arrayList10;
                i34 = i17 + 1;
            }
            ArrayList arrayList22 = arrayList14;
            ArrayList arrayList23 = arrayList15;
            i3 = i32;
            i4 = i33;
            i5 = 9;
            if (editor2 != null) {
                editor2.commit();
                z7 = false;
                gj7Var.getNotificationCenter().k(yv7.h0, new Object[0]);
            } else {
                z7 = false;
            }
            gj7Var.getMessagesStorage().r2(arrayList23, true);
            gj7Var.getMessagesStorage().r2(arrayList22, z7);
        } else {
            i3 = i32;
            i4 = i33;
            i5 = 9;
            i6 = i;
            i7 = 0;
            z2 = false;
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i56 = 0;
            while (i56 < size5) {
                Object obj = arrayList3.get(i56);
                i56++;
                TLRPC.Message message2 = (TLRPC.Message) obj;
                long G13 = xa7.G1(message2.peer_id);
                long G14 = xa7.G1(message2.from_id);
                rzc c24 = gj7Var.c2(G13);
                if (c24 != null) {
                    ibc ibcVar = message2.action;
                    if (ibcVar instanceof edc) {
                        if (((edc) ibcVar).new_value) {
                            c = 1;
                            if (G14 == G13) {
                                c24.noforwards_peer_enabled = true;
                            } else {
                                c24.noforwards_my_enabled = true;
                            }
                        } else {
                            c24.noforwards_peer_enabled = false;
                            c24.noforwards_my_enabled = false;
                            c = 1;
                        }
                        yv7 notificationCenter2 = gj7Var.getNotificationCenter();
                        Object[] objArr = new Object[2];
                        objArr[0] = Long.valueOf(G13);
                        objArr[c] = c24;
                        notificationCenter2.k(i4, objArr);
                        gj7Var.getMessagesStorage().q2(c24, false);
                    }
                }
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            for (int i57 = 0; i57 < size6; i57++) {
                gj7Var.getMediaDataController().w0(((Long) arrayList4.get(i57)).longValue());
            }
        }
        if (xo6Var != null) {
            int m = xo6Var.m();
            for (int i58 = 0; i58 < m; i58++) {
                ne2 ne2Var3 = (ne2) gj7Var.j1.f(xo6Var.j(i58));
                if (ne2Var3 != null) {
                    gj7Var.getAccountInstance();
                    ne2Var3.r(i2, (ArrayList) xo6Var.n(i58));
                }
            }
        }
        if (longSparseIntArray != null) {
            int size7 = longSparseIntArray.size();
            for (int i59 = 0; i59 < size7; i59++) {
                mfa A2 = gj7Var.getSendMessagesHelper().A(longSparseIntArray.keyAt(i59));
                if (A2 != null) {
                    A2.b(longSparseIntArray.valueAt(i59));
                }
            }
        }
        if (xo6Var2 != null) {
            int i60 = 1;
            gj7Var.getNotificationCenter().k(yv7.y0, xo6Var2);
            int i61 = 0;
            while (i61 < 3) {
                if (i61 == i60) {
                    xo6Var12 = gj7Var.E1;
                    i12 = 1;
                } else if (i61 == 2) {
                    xo6Var12 = gj7Var.G1;
                    i12 = 3;
                } else {
                    xo6Var12 = gj7Var.C1;
                    i12 = 0;
                }
                int m2 = xo6Var2.m();
                int i62 = 0;
                while (i62 < m2) {
                    long j23 = xo6Var2.j(i62);
                    ArrayList arrayList24 = (ArrayList) xo6Var12.f(j23);
                    xo6Var12.l(j23);
                    if (arrayList24 != null) {
                        j2d j2dVar = (j2d) xo6Var2.n(i62);
                        ArrayList arrayList25 = new ArrayList();
                        if ((j2dVar instanceof k2d) || (j2dVar instanceof l2d)) {
                            int size8 = arrayList24.size();
                            j = 0;
                            for (int i63 = 0; i63 < size8; i63++) {
                                ((xa7) arrayList24.get(i63)).k.media.webpage = j2dVar;
                                if (i63 == 0) {
                                    j = ((xa7) arrayList24.get(i63)).D0();
                                    xt5.S(((xa7) arrayList24.get(i63)).k);
                                }
                                arrayList25.add(((xa7) arrayList24.get(i63)).k);
                            }
                        } else {
                            xo6Var12.k(j2dVar.id, arrayList24);
                            j = 0;
                        }
                        if (!arrayList25.isEmpty()) {
                            gj7Var.getMessagesStorage().n1(gj7Var.getDownloadController().l(), i12, 0L, arrayList25, true);
                            i13 = i3;
                            gj7Var.getNotificationCenter().k(i13, Long.valueOf(j), arrayList24);
                            i62++;
                            i3 = i13;
                        }
                    }
                    i13 = i3;
                    i62++;
                    i3 = i13;
                }
                i61++;
                i60 = 1;
            }
        }
        int i64 = i3;
        if (i7 != 0) {
            int i65 = 0;
            while (true) {
                ni7[] ni7VarArr = gj7Var.Q;
                if (i65 >= ni7VarArr.length) {
                    z3 = z2;
                    break;
                }
                ni7 ni7Var = ni7VarArr[i65];
                if (ni7Var != null && (ni7Var.g & i7) != 0) {
                    z3 = true;
                    break;
                }
                i65++;
            }
            if (!z3 && (i7 & 64) != 0 && gj7Var.m0()) {
                z3 = true;
            }
        } else {
            z3 = z2;
        }
        if (xo6Var3 != null) {
            int m3 = xo6Var3.m();
            boolean z24 = false;
            for (int i66 = 0; i66 < m3; i66++) {
                if (gj7Var.G5(0, xo6Var3.j(i66), (ArrayList) xo6Var3.n(i66))) {
                    z24 = true;
                }
            }
            if (gj7Var.p(arrayList5) || (!z24 && z3)) {
                gj7Var.o5(null);
            }
        } else {
            boolean p = gj7Var.p(arrayList5);
            if (!z3 && !p) {
                xo6Var10 = xo6Var4;
                z4 = false;
                if (xo6Var10 != null) {
                    int m4 = xo6Var10.m();
                    for (int i67 = 0; i67 < m4; i67++) {
                        gj7Var.G5(1, xo6Var10.j(i67), (ArrayList) xo6Var10.n(i67));
                    }
                }
                xo6Var11 = xo6Var5;
                if (xo6Var11 != null) {
                    int m5 = xo6Var11.m();
                    boolean z25 = z4;
                    int i68 = 0;
                    while (i68 < m5) {
                        long j24 = xo6Var11.j(i68);
                        ArrayList arrayList26 = (ArrayList) xo6Var11.n(i68);
                        int size9 = arrayList26.size();
                        SparseBooleanArray sparseBooleanArray = null;
                        int i69 = 0;
                        while (i69 < size9) {
                            xa7 xa7Var3 = (xa7) arrayList26.get(i69);
                            if (j24 > 0) {
                                if (sparseBooleanArray == null) {
                                    sparseBooleanArray = new SparseBooleanArray();
                                }
                                int j1 = xa7Var3.j1();
                                TLRPC.Message message3 = xa7Var3.k;
                                if (message3 == null) {
                                    i11 = m5;
                                } else {
                                    qfc qfcVar = message3.reactions;
                                    i11 = m5;
                                    if (qfcVar != null) {
                                        for (int i70 = 0; i70 < qfcVar.recent_reactions.size(); i70++) {
                                            if (qfcVar.recent_reactions.get(i70).unread) {
                                                z6 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                z6 = false;
                                sparseBooleanArray.put(j1, z6);
                                TLRPC.Message message4 = xa7Var3.k;
                                if ((message4 instanceof TLRPC.TL_messageService) && (message4.action instanceof gcc) && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().processMessageUpdate(xa7Var3);
                                }
                            } else {
                                i11 = m5;
                            }
                            i69++;
                            m5 = i11;
                        }
                        int i71 = m5;
                        if (j24 > 0) {
                            N(j24, 0L, sparseBooleanArray, true);
                            gj7Var = this;
                        } else {
                            gj7Var = this;
                        }
                        ArrayList arrayList27 = (ArrayList) gj7Var.X.f(j24);
                        if (arrayList27 != null) {
                            boolean z26 = z25;
                            for (int i72 = 0; i72 < arrayList27.size(); i72++) {
                                xa7 xa7Var4 = (xa7) arrayList27.get(i72);
                                int size10 = arrayList26.size();
                                for (int i73 = 0; i73 < size10; i73++) {
                                    xa7 xa7Var5 = (xa7) arrayList26.get(i73);
                                    if (xa7Var4.j1() == xa7Var5.j1()) {
                                        arrayList27.set(i72, xa7Var5);
                                        cic cicVar10 = xa7Var5.k.peer_id;
                                        if (cicVar10 != null && cicVar10.channel_id == 0) {
                                            gj7Var.a0.put(xa7Var5.j1(), xa7Var5);
                                        }
                                    } else if (xa7Var4.D0() == xa7Var5.D0() && (xa7Var4.k.action instanceof pdc) && (xa7Var = xa7Var4.C) != null && xa7Var.j1() == xa7Var5.j1()) {
                                        xa7Var4.C = xa7Var5;
                                        xa7Var4.r0(null, null);
                                    }
                                    z26 = true;
                                    break;
                                }
                            }
                            z25 = z26;
                        }
                        gj7Var.getMediaDataController().a1(arrayList26, j24, 0, 0L, null, 0, null);
                        gj7Var.getNotificationCenter().k(i64, Long.valueOf(j24), arrayList26, Boolean.FALSE);
                        i68++;
                        m5 = i71;
                        xo6Var11 = xo6Var5;
                    }
                    z4 = z25;
                }
                if (t74Var != null) {
                    int m6 = t74Var.a.c.m();
                    for (int i74 = 0; i74 < m6; i74++) {
                        gj7Var.getNotificationCenter().k(1, Long.valueOf(t74Var.a.c.j(i74)), t74Var.a.c.n(i74), Boolean.FALSE, Integer.valueOf(i5));
                    }
                    int m7 = t74Var.b.c.m();
                    for (int i75 = 0; i75 < m7; i75++) {
                        gj7Var.getNotificationCenter().k(i64, Long.valueOf(t74Var.b.c.j(i75)), t74Var.b.c.n(i75), Boolean.FALSE);
                    }
                }
                if (xo6Var6 != null) {
                    int m8 = xo6Var6.m();
                    for (int i76 = 0; i76 < m8; i76++) {
                        long j25 = xo6Var6.j(i76);
                        ArrayList arrayList28 = (ArrayList) xo6Var6.n(i76);
                        if (arrayList28 != null) {
                            ArrayList arrayList29 = new ArrayList(arrayList28.size());
                            int size11 = arrayList28.size();
                            int i77 = 0;
                            while (i77 < size11) {
                                Object obj2 = arrayList28.get(i77);
                                i77++;
                                arrayList29.add(Integer.valueOf((((Integer) obj2).intValue() & (-1879048193)) | 1610612736));
                            }
                            gj7Var.getNotificationCenter().k(yv7.v, arrayList29, Long.valueOf(-j25), Boolean.FALSE);
                        }
                    }
                }
                if (z4) {
                    i8 = 0;
                } else {
                    i8 = 0;
                    gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
                }
                if (z) {
                    i6 |= 64;
                }
                if (arrayList6 != null) {
                    i6 |= yv7.M1;
                }
                if (arrayList7 != null) {
                    int size12 = arrayList7.size();
                    for (int i78 = i8; i78 < size12; i78++) {
                        gj7Var.getMessagesStorage().U1((lwb) arrayList7.get(i78));
                    }
                }
                if (xo6Var7 != null && xo6Var8 == null && xo6Var9 == null) {
                    i9 = 1;
                    i10 = 2;
                } else {
                    i9 = 1;
                    i10 = 2;
                    gj7Var.getNotificationCenter().k(yv7.Q0, xo6Var7, xo6Var8, xo6Var9, Boolean.TRUE);
                }
                if (i6 != 0) {
                    yv7 notificationCenter3 = gj7Var.getNotificationCenter();
                    Object[] objArr2 = new Object[i9];
                    objArr2[0] = Integer.valueOf(i6);
                    notificationCenter3.k(i10, objArr2);
                }
                if (arrayList8 == null) {
                    xt5.z().M(arrayList8);
                    return;
                }
                return;
            }
            gj7Var.o5(null);
        }
        xo6Var10 = xo6Var4;
        z4 = true;
        if (xo6Var10 != null) {
        }
        xo6Var11 = xo6Var5;
        if (xo6Var11 != null) {
        }
        if (t74Var != null) {
        }
        if (xo6Var6 != null) {
        }
        if (z4) {
        }
        if (z) {
        }
        if (arrayList6 != null) {
        }
        if (arrayList7 != null) {
        }
        if (xo6Var7 != null) {
        }
        i9 = 1;
        i10 = 2;
        gj7Var.getNotificationCenter().k(yv7.Q0, xo6Var7, xo6Var8, xo6Var9, Boolean.TRUE);
        if (i6 != 0) {
        }
        if (arrayList8 == null) {
        }
    }

    public final void c4(int i, int i2, long j) {
        if (y21.a) {
            vs8.r(j, du2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().P(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (y21.a) {
                tg4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wj7(messagesStorage, i, j, (byte) 5));
            return;
        }
        if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (y21.a) {
                tg4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            ej7 ej7Var = new ej7();
            ej7Var.pts = i;
            ej7Var.pts_count = i2;
            ej7Var.chat_id = j;
            xo6 xo6Var = this.S0;
            ArrayList arrayList = (ArrayList) xo6Var.f(j);
            if (arrayList == null) {
                arrayList = ss6.s(xo6Var, j);
            }
            arrayList.add(ej7Var);
        }
    }

    public final void c5(int i, long j) {
        rzc rzcVar;
        l3e l3eVar = new l3e();
        l3eVar.peer = n1(j);
        l3eVar.period = i;
        getConnectionsManager().sendRequest(l3eVar, new ld7(this, (byte) 5));
        yxb yxbVar = (yxb) getMessagesController().W.f(j);
        if (yxbVar != null) {
            yxbVar.ttl_period = i;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wj7(messagesStorage, i, j, (byte) 1));
        vub vubVar = null;
        if (j > 0) {
            rzcVar = c2(j);
            if (rzcVar != null) {
                rzcVar.ttl_period = i;
                rzcVar.flags |= TLObject.FLAG_14;
            }
        } else {
            vub P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof wub;
                int i2 = P0.flags;
                if (z) {
                    P0.flags = i2 | 16777216;
                } else {
                    P0.flags = i2 | TLObject.FLAG_14;
                }
            }
            vubVar = P0;
            rzcVar = null;
        }
        if (vubVar != null) {
            yv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(yv7.V, vubVar, 0, bool, bool);
        } else if (rzcVar != null) {
            getNotificationCenter().k(yv7.G0, Long.valueOf(j), rzcVar);
        }
    }

    public final void d(int i, yxb yxbVar) {
        if (H2(yxbVar.id)) {
            return;
        }
        int i2 = yxbVar instanceof kyb ? 0 : yxbVar.folder_id;
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(yxbVar);
            return;
        }
        if (i != -2) {
            arrayList.add(i, yxbVar);
        } else if (arrayList.isEmpty() || !(arrayList.get(0) instanceof kyb)) {
            arrayList.add(0, yxbVar);
        } else {
            arrayList.add(1, yxbVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final long j, p5c p5cVar, boolean z, final ug1 ug1Var) {
        dwd dwdVar;
        tub O0 = O0(Long.valueOf(j));
        final boolean z2 = (p5cVar instanceof z5c) && n6f.D(getMessagesController().b2(Long.valueOf(p5cVar.user_id)));
        final boolean T = pe2.T(O0);
        if (!T) {
            dwd dwdVar2 = new dwd();
            dwdVar2.chat_id = j;
            dwdVar2.user_id = t1(p5cVar);
            dwdVar2.revoke_history = true;
            dwdVar = dwdVar2;
        } else if (z2) {
            boolean z3 = O0.creator;
            drd drdVar = new drd();
            drdVar.channel = k1(O0);
            dwdVar = drdVar;
        } else {
            kqd kqdVar = new kqd();
            kqdVar.channel = k1(O0);
            kqdVar.participant = p5cVar;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
            kqdVar.banned_rights = tL_chatBannedRights;
            tL_chatBannedRights.view_messages = true;
            tL_chatBannedRights.send_media = true;
            tL_chatBannedRights.send_messages = true;
            tL_chatBannedRights.send_stickers = true;
            tL_chatBannedRights.send_gifs = true;
            tL_chatBannedRights.send_games = true;
            tL_chatBannedRights.send_inline = true;
            tL_chatBannedRights.embed_links = true;
            tL_chatBannedRights.pin_messages = true;
            tL_chatBannedRights.send_polls = true;
            tL_chatBannedRights.invite_users = true;
            tL_chatBannedRights.change_info = true;
            tL_chatBannedRights.edit_rank = true;
            tL_chatBannedRights.send_reactions = true;
            dwdVar = kqdVar;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(dwdVar, new RequestDelegate() { // from class: wh7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    gj7 gj7Var = gj7.this;
                    gj7Var.f4((ezc) tLObject, false);
                    if (T && !z2) {
                        nm.i3(new fh7(gj7Var, j, (byte) 22), 1000L);
                    }
                    ug1 ug1Var2 = ug1Var;
                    if (ug1Var2 != null) {
                        nm.h3(ug1Var2);
                    }
                }
            }
        }, 64);
    }

    public final TLRPC.EncryptedChat d1(int i, boolean z) {
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c.get(Integer.valueOf(i));
        if (encryptedChat != null) {
            if (!z) {
                return encryptedChat;
            }
            if (!(encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) && !(encryptedChat instanceof TLRPC.TL_encryptedChatRequested)) {
                return encryptedChat;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ArrayList arrayList = new ArrayList();
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new kg7((Object) messagesStorage, i, (Object) arrayList, (Object) countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (arrayList.size() != 2) {
            return encryptedChat;
        }
        TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
        qzc qzcVar = (qzc) arrayList.get(1);
        m4(encryptedChat2, false);
        p4(qzcVar, true, false);
        return encryptedChat2;
    }

    public final int d3(final long j, final long j2, final boolean z, boolean z2, final w7f w7fVar) {
        wsd wsdVar = new wsd();
        wsdVar.community = j1(j2);
        wsdVar.peer = n1(j);
        wsdVar.deleted = z;
        wsdVar.visible = !z2;
        wsdVar.hidden = z2;
        return getConnectionsManager().sendRequestTyped(wsdVar, new lc((byte) 0), new w7f() { // from class: rh7
            @Override // w7f
            public final void a(Object obj, Object obj2) {
                tub O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                gj7 gj7Var = gj7.this;
                long j3 = j;
                w7f w7fVar2 = w7fVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = gj7Var.O0(Long.valueOf(-j3))) != null) {
                    gj7Var.d3(j3, O0.linked_community_id, true, false, w7fVar2);
                    return;
                }
                boolean d = emb.d(hqb.b, tLEnumObject);
                long j4 = j2;
                if (d) {
                    boolean z3 = z;
                    if (j3 > 0) {
                        qzc b2 = gj7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            b2.linked_community_id = z3 ? 0L : j4;
                            b2.flags2 = esg.b(b2.flags2, TLObject.FLAG_21, !z3);
                        }
                    } else {
                        tub O02 = gj7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            O02.linked_community_id = z3 ? 0L : j4;
                            O02.flags2 = esg.b(O02.flags2, TLObject.FLAG_20, !z3);
                        }
                    }
                }
                gj7Var.j3(0, j4, true);
                w7fVar2.a(tLEnumObject, tL_error);
            }
        });
    }

    public final void d4(int i, int i2, int i3) {
        if (y21.a) {
            h50.q(i3, du2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.J();
            if (messagesStorage.r + i3 == i) {
                if (y21.a) {
                    tg4.b("APPLY PTS");
                }
                getMessagesStorage().O1(i);
                xl7 messagesStorage2 = getMessagesStorage();
                xl7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.J();
                int i4 = messagesStorage3.w;
                xl7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.J();
                int i5 = messagesStorage4.r;
                xl7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.J();
                int i6 = messagesStorage5.n;
                xl7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.J();
                messagesStorage2.F1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            xl7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.J();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (y21.a) {
                    tg4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                ej7 ej7Var = new ej7();
                ej7Var.pts = i;
                ej7Var.pts_count = i3;
                this.b1.add(ej7Var);
            }
        }
    }

    public final void d5(ni7 ni7Var, boolean z) {
        if (ni7Var != null) {
            Integer valueOf = Integer.valueOf(ni7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = ni7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                R4();
                o5(null);
                getNotificationCenter().k(yv7.Q2, Integer.valueOf(ni7Var.a));
            }
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j;
        xa7 xa7Var;
        zie zieVar;
        p3c p3cVar;
        yie yieVar;
        p3c p3cVar2;
        TLRPC.TL_theme tL_theme;
        x8c x8cVar;
        gj7 gj7Var = this;
        int i3 = yv7.W1;
        byte b = 3;
        HashMap hashMap = gj7Var.N2;
        fqb fqbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            p3c p3cVar3 = (p3c) objArr[1];
            String str2 = gj7Var.L2;
            if (str2 == null || !str2.equals(str)) {
                String str3 = gj7Var.O2;
                if (str3 == null || !str3.equals(str)) {
                    Object obj = hashMap.get(str);
                    if (obj instanceof zie) {
                        zieVar = (zie) obj;
                        if (str.equals(zieVar.L)) {
                            zieVar.N = p3cVar3;
                            zieVar.L = null;
                        } else if (str.equals(zieVar.M)) {
                            zieVar.O = p3cVar3;
                            zieVar.M = null;
                        }
                        p3cVar = zieVar.N;
                        p3cVar2 = zieVar.O;
                        yieVar = null;
                    } else if (obj instanceof yie) {
                        yie yieVar2 = (yie) obj;
                        if (str.equals(yieVar2.u)) {
                            yieVar2.w = p3cVar3;
                            yieVar2.u = null;
                        } else if (str.equals(yieVar2.v)) {
                            yieVar2.x = p3cVar3;
                            yieVar2.v = null;
                        }
                        zie zieVar2 = yieVar2.b;
                        p3c p3cVar4 = yieVar2.w;
                        p3cVar2 = yieVar2.x;
                        yieVar = yieVar2;
                        zieVar = zieVar2;
                        p3cVar = p3cVar4;
                    } else {
                        zieVar = null;
                        p3cVar = null;
                        yieVar = null;
                        p3cVar2 = null;
                    }
                    hashMap.remove(str);
                    if (p3cVar2 != null && p3cVar != null) {
                        new File(str);
                        qnd qndVar = new qnd();
                        qndVar.mime_type = "application/x-tgtheme-android";
                        qndVar.file_name = "theme.attheme";
                        qndVar.file = p3cVar2;
                        p3cVar2.name = "theme.attheme";
                        qndVar.thumb = p3cVar;
                        p3cVar.name = "theme-preview.jpg";
                        if (yieVar != null) {
                            yieVar.x = null;
                            yieVar.w = null;
                            tL_theme = yieVar.r;
                            x8c x8cVar2 = new x8c();
                            x8cVar2.message_colors = new ArrayList<>();
                            String str4 = zieVar.a;
                            int i4 = aje.a;
                            if ("Blue".equals(str4)) {
                                fqbVar = fqb.b;
                            } else if ("Day".equals(str4)) {
                                fqbVar = fqb.c;
                            } else if ("Dark Blue".equals(str4)) {
                                fqbVar = fqb.e;
                            } else if ("Arctic Blue".equals(str4)) {
                                fqbVar = fqb.a;
                            } else if ("Night".equals(str4)) {
                                fqbVar = fqb.d;
                            }
                            x8cVar2.base_theme = fqbVar;
                            x8cVar2.accent_color = yieVar.c;
                            int i5 = yieVar.d;
                            if (i5 != 0) {
                                x8cVar2.flags |= 8;
                                x8cVar2.outbox_accent_color = i5;
                            }
                            int i6 = yieVar.e;
                            if (i6 != 0) {
                                x8cVar2.message_colors.add(Integer.valueOf(i6));
                                x8cVar2.flags |= 1;
                                int i7 = yieVar.f;
                                if (i7 != 0) {
                                    x8cVar2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = yieVar.g;
                                    if (i8 != 0) {
                                        x8cVar2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = yieVar.h;
                                        if (i9 != 0) {
                                            x8cVar2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                x8cVar2.message_colors_animated = yieVar.i;
                            }
                            x8cVar2.flags |= 2;
                            x8cVar2.wallpaper_settings = new u1d();
                            if (TextUtils.isEmpty(yieVar.o)) {
                                k9c k9cVar = new k9c();
                                k9cVar.id = 0L;
                                x8cVar2.wallpaper = k9cVar;
                            } else {
                                l9c l9cVar = new l9c();
                                l9cVar.slug = yieVar.o;
                                x8cVar2.wallpaper = l9cVar;
                                t1d t1dVar = x8cVar2.wallpaper_settings;
                                t1dVar.intensity = (int) (yieVar.p * 100.0f);
                                t1dVar.flags |= 8;
                            }
                            t1d t1dVar2 = x8cVar2.wallpaper_settings;
                            t1dVar2.motion = yieVar.q;
                            j = 0;
                            long j2 = yieVar.j;
                            if (j2 != 0) {
                                t1dVar2.background_color = (int) j2;
                                t1dVar2.flags |= 1;
                            }
                            long j3 = yieVar.k;
                            if (j3 != 0) {
                                t1dVar2.second_background_color = (int) j3;
                                t1dVar2.flags |= 16;
                                t1dVar2.rotation = nm.u1(yieVar.n, true);
                            }
                            long j4 = yieVar.l;
                            if (j4 != 0) {
                                t1d t1dVar3 = x8cVar2.wallpaper_settings;
                                t1dVar3.third_background_color = (int) j4;
                                t1dVar3.flags |= 32;
                            }
                            long j5 = yieVar.m;
                            if (j5 != 0) {
                                t1d t1dVar4 = x8cVar2.wallpaper_settings;
                                t1dVar4.fourth_background_color = (int) j5;
                                t1dVar4.flags |= 64;
                            }
                            x8cVar = x8cVar2;
                        } else {
                            j = 0;
                            zieVar.O = null;
                            zieVar.N = null;
                            tL_theme = zieVar.J;
                            x8cVar = null;
                        }
                        zie zieVar3 = zieVar;
                        gj7Var = this;
                        getConnectionsManager().sendRequest(qndVar, new hp0(gj7Var, (Object) tL_theme, (Object) zieVar3, (Object) x8cVar, (Object) yieVar, (byte) 9));
                    }
                } else {
                    rnd rndVar = new rnd();
                    rndVar.file = p3cVar3;
                    rndVar.mime_type = "image/jpeg";
                    vie vieVar = gj7Var.P2;
                    String str5 = gj7Var.O2;
                    u1d u1dVar = new u1d();
                    u1dVar.blur = vieVar.i;
                    u1dVar.motion = vieVar.j;
                    rndVar.settings = u1dVar;
                    vie vieVar2 = gj7Var.P2;
                    vieVar2.r = 1.0f;
                    vieVar2.s = new ArrayList();
                    gj7Var.P2.s.add(Integer.valueOf(gj7Var.getConnectionsManager().sendRequest(rndVar, new rv0((Object) gj7Var, (Object) vieVar, (Object) u1dVar, str5, (byte) 10))));
                }
                gj7Var = this;
            } else {
                e9e e9eVar = new e9e();
                e9eVar.file = p3cVar3;
                e9eVar.flags |= 1;
                gj7Var.getConnectionsManager().sendRequest(e9eVar, new ld7(gj7Var, b));
            }
            j = 0;
        } else {
            j = 0;
            if (i == yv7.X1) {
                String str6 = (String) objArr[0];
                String str7 = gj7Var.L2;
                if (str7 == null || !str7.equals(str6)) {
                    String str8 = gj7Var.O2;
                    if (str8 == null || !str8.equals(str6)) {
                        Object remove = hashMap.remove(str6);
                        boolean z = remove instanceof zie;
                        int i10 = yv7.O2;
                        if (z) {
                            zie zieVar4 = (zie) remove;
                            zieVar4.O = null;
                            zieVar4.N = null;
                            gj7Var.getNotificationCenter().k(i10, zieVar4, null);
                        } else if (remove instanceof yie) {
                            yie yieVar3 = (yie) remove;
                            yieVar3.u = null;
                            gj7Var.getNotificationCenter().k(i10, yieVar3.b, yieVar3);
                        }
                    } else {
                        gj7Var.O2 = null;
                        gj7Var.P2 = null;
                    }
                } else {
                    gj7Var.L2 = null;
                }
            }
        }
        if (i == yv7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = gj7Var.O2;
            if (str10 == null || !str10.equals(str9)) {
                return;
            }
            gj7Var.P2.r = ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue();
            return;
        }
        int i11 = yv7.J;
        SparseArray sparseArray = gj7Var.a0;
        if (i != i11) {
            if (i != yv7.n0) {
                if (i == yv7.o5) {
                    gj7Var.e3(false);
                    gj7Var.getContactsController().J(true);
                    if ((!gj7Var.W3 || gj7Var.getUserConfig().p()) && !gj7Var.getUserConfig().p()) {
                        return;
                    }
                    gj7Var.getNotificationCenter().k(yv7.s3, new Object[0]);
                    return;
                }
                return;
            }
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id != j || (xa7Var = (xa7) sparseArray.get(message.id)) == null) {
                return;
            }
            xa7Var.k.media = xa7.s1(message);
            if (xa7.s1(message).ttl_seconds != 0) {
                if ((xa7.s1(message).photo instanceof TLRPC.TL_photoEmpty) || (xa7.s1(message).document instanceof TLRPC.TL_documentEmpty)) {
                    xa7Var.a6();
                    gj7Var.getNotificationCenter().k(yv7.h0, new Object[0]);
                    return;
                }
                return;
            }
            return;
        }
        if (((Boolean) objArr[6]).booleanValue()) {
            return;
        }
        Integer num = (Integer) objArr[0];
        Integer num2 = (Integer) objArr[1];
        Long l = (Long) objArr[3];
        ArrayList arrayList = (ArrayList) gj7Var.X.f(l.longValue());
        for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
            xa7 xa7Var2 = (xa7) arrayList.get(i12);
            if (xa7Var2 != null && (xa7Var2.j1() == num.intValue() || xa7Var2.k.local_id == num.intValue())) {
                xa7Var2.k.id = num2.intValue();
                xa7Var2.k.send_state = 0;
            }
            xa7 xa7Var3 = (xa7) sparseArray.get(num.intValue());
            if (xa7Var3 != null) {
                sparseArray.remove(num.intValue());
                sparseArray.put(num2.intValue(), xa7Var3);
            }
        }
        yxb yxbVar = (yxb) gj7Var.W.f(l.longValue());
        if (yxbVar != null && yxbVar.top_message == num.intValue()) {
            yxbVar.top_message = num2.intValue();
            gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
        }
        if (fj3.y(l.longValue())) {
            vub vubVar = (vub) gj7Var.h1.f(-l.longValue());
            tub O0 = gj7Var.O0(Long.valueOf(-l.longValue()));
            if (O0 == null || pe2.N(O0) || xa7.s3(num2.intValue()) || vubVar == null || vubVar.slowmode_seconds == 0) {
                return;
            }
            vubVar.slowmode_next_send_date = gj7Var.getConnectionsManager().getCurrentTime() + vubVar.slowmode_seconds;
            vubVar.flags |= 262144;
            gj7Var.getMessagesStorage().T1(vubVar, false);
        }
    }

    public final void e(xa7 xa7Var, gsc gscVar) {
        xa7 xa7Var2 = xa7Var;
        if (xa7Var2 == null || xa7Var2.k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(xa7Var2);
        vfa sendMessagesHelper = getSendMessagesHelper();
        long E0 = xa7.E0(xa7Var2.k);
        boolean z = !xa7.y3(xa7Var2.k);
        TLRPC.Message message = xa7Var2.k;
        if (message.suggested_post == null) {
            xa7Var2 = null;
        }
        sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, xa7Var2, -1, 0L, fj3.n(message.saved_peer_id), hd7.b(gscVar));
    }

    public final void e0(long j, qzc qzcVar) {
        f0(j, qzcVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return hx2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        tub O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final m6f e2() {
        m6f m6fVar = this.Q2;
        if (m6fVar != null) {
            return m6fVar;
        }
        m6f m6fVar2 = new m6f(this.currentAccount);
        this.Q2 = m6fVar2;
        return m6fVar2;
    }

    public final void e3(boolean z) {
        nm.r(this.F4);
        ei7 ei7Var = this.R2;
        if (z) {
            ei7Var.d(this.currentAccount, 0);
        }
        ei7Var.c(this.currentAccount, 0, new bh7(this, (byte) 1));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 org.telegram.messenger.support.LongSparseIntArray, still in use, count: 2, list:
          (r0v27 org.telegram.messenger.support.LongSparseIntArray) from 0x1cd5: IF  (r0v27 org.telegram.messenger.support.LongSparseIntArray) == (null org.telegram.messenger.support.LongSparseIntArray)  -> B:1296:0x1cd7 A[HIDDEN]
          (r0v27 org.telegram.messenger.support.LongSparseIntArray) from 0x1cdc: PHI (r0v7 org.telegram.messenger.support.LongSparseIntArray) = (r0v27 org.telegram.messenger.support.LongSparseIntArray) binds: [B:1295:0x1cd5] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:1002:0x16f5  */
    /* JADX WARN: Removed duplicated region for block: B:1045:0x177d  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x1798  */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x1853  */
    /* JADX WARN: Removed duplicated region for block: B:1106:0x1859  */
    /* JADX WARN: Removed duplicated region for block: B:1109:0x1864  */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x18c4  */
    /* JADX WARN: Removed duplicated region for block: B:1142:0x192d  */
    /* JADX WARN: Removed duplicated region for block: B:1148:0x1958  */
    /* JADX WARN: Removed duplicated region for block: B:1150:0x1963  */
    /* JADX WARN: Removed duplicated region for block: B:1154:0x1979  */
    /* JADX WARN: Removed duplicated region for block: B:1162:0x19c0  */
    /* JADX WARN: Removed duplicated region for block: B:1170:0x1a01  */
    /* JADX WARN: Removed duplicated region for block: B:1175:0x19d8  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x19ab  */
    /* JADX WARN: Removed duplicated region for block: B:1190:0x19b2  */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x1986  */
    /* JADX WARN: Removed duplicated region for block: B:1192:0x196c  */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x195b  */
    /* JADX WARN: Removed duplicated region for block: B:1204:0x1673  */
    /* JADX WARN: Removed duplicated region for block: B:889:0x155d  */
    /* JADX WARN: Removed duplicated region for block: B:891:0x156b  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x1613  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x1646  */
    /* JADX WARN: Removed duplicated region for block: B:981:0x1678  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e4(java.util.ArrayList r98, final java.util.ArrayList r99, final java.util.ArrayList r100, boolean r101, final int r102) {
        /*
            Method dump skipped, instructions count: 7873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gj7.e4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void e5(long j, long j2) {
        this.d4.edit().putLong(ss6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void f(tub tubVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            nm.h3(new he7(this, tubVar, (byte) 0));
        } else {
            g(tubVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(long j, qzc qzcVar, tub tubVar, boolean z, boolean z2) {
        p5c q1;
        dwd dwdVar;
        dwd dwdVar2;
        if (qzcVar != null) {
            q1 = q1(qzcVar);
        } else if (tubVar == null) {
            return;
        } else {
            q1 = o1(tubVar);
        }
        tub O0 = O0(Long.valueOf(j));
        boolean T = pe2.T(O0);
        if (T) {
            if (!n6f.D(qzcVar)) {
                if (pe2.Y(O0)) {
                    vsd vsdVar = new vsd();
                    vsdVar.participant = q1;
                    vsdVar.community = k1(O0);
                    dwdVar2 = vsdVar;
                } else {
                    kqd kqdVar = new kqd();
                    kqdVar.channel = k1(O0);
                    kqdVar.participant = q1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    kqdVar.banned_rights = tL_chatBannedRights;
                    tL_chatBannedRights.view_messages = true;
                    tL_chatBannedRights.send_media = true;
                    tL_chatBannedRights.send_messages = true;
                    tL_chatBannedRights.send_stickers = true;
                    tL_chatBannedRights.send_gifs = true;
                    tL_chatBannedRights.send_games = true;
                    tL_chatBannedRights.send_inline = true;
                    tL_chatBannedRights.embed_links = true;
                    tL_chatBannedRights.pin_messages = true;
                    tL_chatBannedRights.send_polls = true;
                    tL_chatBannedRights.invite_users = true;
                    tL_chatBannedRights.change_info = true;
                    tL_chatBannedRights.edit_rank = true;
                    tL_chatBannedRights.send_reactions = true;
                    dwdVar2 = kqdVar;
                }
                dwdVar = dwdVar2;
            } else if (O0.creator && z) {
                fqd fqdVar = new fqd();
                fqdVar.channel = k1(O0);
                dwdVar = fqdVar;
            } else {
                drd drdVar = new drd();
                drdVar.channel = k1(O0);
                dwdVar = drdVar;
            }
        } else if (z) {
            cwd cwdVar = new cwd();
            cwdVar.chat_id = j;
            getConnectionsManager().sendRequest(cwdVar, new ag1((byte) 2));
            return;
        } else {
            dwd dwdVar3 = new dwd();
            dwdVar3.chat_id = j;
            dwdVar3.user_id = u1(qzcVar);
            dwdVar3.revoke_history = true;
            dwdVar = dwdVar3;
        }
        if (n6f.D(qzcVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(dwdVar, new ke7(this, T, qzcVar, j), 64);
    }

    public final TLObject f2(long j) {
        Long valueOf = Long.valueOf(j);
        ConcurrentHashMap concurrentHashMap = this.d;
        if (concurrentHashMap.containsKey(valueOf)) {
            return (TLObject) concurrentHashMap.get(Long.valueOf(j));
        }
        long j2 = -j;
        Long valueOf2 = Long.valueOf(j2);
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2.containsKey(valueOf2)) {
            return (TLObject) concurrentHashMap2.get(Long.valueOf(j2));
        }
        return null;
    }

    public final void f3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wk7(messagesStorage, j, (byte) 6));
            return;
        }
        zqd zqdVar = new zqd();
        zqdVar.channel = j1(j);
        zqdVar.limit = 100;
        byte b = 0;
        zqdVar.filter = new oub(b);
        getConnectionsManager().sendRequest(zqdVar, new jd7(this, j, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:303:0x060b, code lost:
    
        if (r3.w == r37.seq_start) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x062f, code lost:
    
        if (y21.a == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0631, code lost:
    
        if (r2 == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0633, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updatesCombined, seq: ");
        r3 = r0.getMessagesStorage();
        r3.J();
        r2.append(r3.w);
        r2.append(r9);
        h50.q(r37.seq_start, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x064f, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updates, seq: ");
        r3 = r0.getMessagesStorage();
        r3.J();
        r2.append(r3.w);
        r2.append(r9);
        h50.q(r37.seq, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x066c, code lost:
    
        if (r0.d2 != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0674, code lost:
    
        if (r0.d1 == 0) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0683, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r0.d1) <= 1500) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0685, code lost:
    
        r8 = r1;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x068e, code lost:
    
        if (r0.d1 != 0) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0690, code lost:
    
        r0.d1 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0698, code lost:
    
        if (y21.a == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x069a, code lost:
    
        tg4.b("add TL_updates/Combined to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x069f, code lost:
    
        r0.a1.add(r37);
        r8 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x062b, code lost:
    
        if (r4 != r3.w) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x049a, code lost:
    
        r0 = r8.pts_count + r2;
        r3 = r8.pts;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x049f, code lost:
    
        if (r0 != r3) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x04a1, code lost:
    
        r0 = r36;
        r21 = r2;
        r10 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x04b4, code lost:
    
        if (r0.e4(r8.updates, r37.users, r37.chats, false, r37.date) != false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x04b8, code lost:
    
        if (y21.a == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x04ba, code lost:
    
        tg4.b("need get channel diff inner TL_updates, channel_id = " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x04cb, code lost:
    
        if (r12 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x04cd, code lost:
    
        r12 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x04dc, code lost:
    
        if (r12.contains(java.lang.Long.valueOf(r10)) != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x04de, code lost:
    
        r12.add(java.lang.Long.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x04e7, code lost:
    
        r15.put(r10, r8.pts);
        r1 = r0.getMessagesStorage();
        r1.a.b(new wj7(r1, r8.pts, r10, 5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0508, code lost:
    
        r0 = r36;
        r21 = r2;
        r10 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x050e, code lost:
    
        if (r2 == r3) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0512, code lost:
    
        if (y21.a == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0514, code lost:
    
        tg4.b(r1 + " need get channel diff, pts: " + r2 + r9 + r8.pts + " count = " + r8.pts_count + " channelId = " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0543, code lost:
    
        r1 = r0.T0;
        r2 = r1.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0557, code lost:
    
        if (((java.lang.Boolean) r0.V0.g(r10, java.lang.Boolean.FALSE)).booleanValue() != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x055d, code lost:
    
        if (r2 == 0) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x056a, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r2) <= 1500) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x056c, code lost:
    
        if (r12 != null) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x056e, code lost:
    
        r12 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x057d, code lost:
    
        if (r12.contains(java.lang.Long.valueOf(r10)) != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x057f, code lost:
    
        r12.add(java.lang.Long.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x058c, code lost:
    
        if (r2 != 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x058e, code lost:
    
        r1.put(r10, java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0597, code lost:
    
        if (y21.a == false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0599, code lost:
    
        tg4.b("add to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x059c, code lost:
    
        r1 = r20;
        r2 = (java.util.ArrayList) r1.f(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x05a4, code lost:
    
        if (r2 != null) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x05a6, code lost:
    
        r2 = ss6.s(r1, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x05aa, code lost:
    
        r2.add(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05d6 A[LOOP:5: B:270:0x019e->B:296:0x05d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05eb A[EDGE_INSN: B:297:0x05eb->B:298:0x05eb BREAK  A[LOOP:5: B:270:0x019e->B:296:0x05d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0ab1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0854 A[EDGE_INSN: B:99:0x0854->B:100:0x0854 BREAK  A[LOOP:2: B:78:0x0813->B:87:0x0851], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f4(ezc ezcVar, boolean z) {
        String str;
        xo6 xo6Var;
        ArrayList arrayList;
        long j;
        long j2;
        qzc qzcVar;
        tub tubVar;
        boolean z2;
        long j3;
        qzc qzcVar2;
        tub tubVar2;
        boolean z3;
        qzc qzcVar3;
        boolean z4;
        boolean z6;
        boolean z7;
        qzc qzcVar4;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList2;
        n0d n0dVar;
        int i;
        tub O0;
        int i2;
        boolean z12;
        String str2;
        xo6 xo6Var2;
        int i3;
        xo6 xo6Var3;
        long j4;
        boolean z13;
        jzc jzcVar;
        long j5;
        zsc zscVar;
        int X1;
        int Y1;
        long j6;
        boolean z14;
        long j7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        gj7 gj7Var = this;
        boolean z15 = ezcVar instanceof jzc;
        byte b = 0;
        int i4 = 1;
        if (z15 || (ezcVar instanceof kzc)) {
            int i5 = 0;
            boolean z16 = false;
            while (i5 < ezcVar.updates.size()) {
                zsc zscVar2 = ezcVar.updates.get(i5);
                if (zscVar2 instanceof uvc) {
                    gj7Var.getMessagesStorage().a.b(new d77(gj7Var, (uvc) zscVar2, (byte) 4));
                    ezcVar.updates.remove(i5);
                    i5--;
                    z16 = true;
                }
                i5++;
            }
            if (z16) {
                gj7Var.getMessagesStorage().a.b(new xh7(gj7Var, ezcVar, z, b));
                return;
            }
        }
        boolean z17 = ezcVar instanceof fzc;
        xo6 xo6Var4 = gj7Var.S0;
        if (!z17) {
            boolean z18 = ezcVar instanceof gzc;
            ArrayList arrayList6 = gj7Var.b1;
            String str3 = " ";
            if (z18) {
                str = " ";
                xo6Var = xo6Var4;
                arrayList = arrayList6;
                j = 1500;
                j2 = ezcVar.from_id;
            } else {
                if (!(ezcVar instanceof hzc)) {
                    boolean z19 = ezcVar instanceof kzc;
                    LongSparseIntArray longSparseIntArray = gj7Var.U0;
                    if (z19 || z15) {
                        int i6 = 0;
                        xo6 xo6Var5 = null;
                        while (i6 < ezcVar.chats.size()) {
                            tub tubVar3 = ezcVar.chats.get(i6);
                            if ((tubVar3 instanceof xwb) && tubVar3.min) {
                                arrayList5 = arrayList6;
                                tub O02 = gj7Var.O0(Long.valueOf(tubVar3.id));
                                if (O02 == null || O02.min) {
                                    O02 = gj7Var.getMessagesStorage().R(ezcVar.chat_id);
                                    gj7Var.h4(O02, true);
                                }
                                if (O02 == null || O02.min) {
                                    if (xo6Var5 == null) {
                                        xo6Var5 = new xo6();
                                    }
                                    xo6Var5.k(tubVar3.id, tubVar3);
                                }
                            } else {
                                arrayList5 = arrayList6;
                            }
                            i6++;
                            arrayList6 = arrayList5;
                        }
                        ArrayList arrayList7 = arrayList6;
                        if (xo6Var5 != null) {
                            for (int i7 = 0; i7 < ezcVar.updates.size(); i7++) {
                                zsc zscVar3 = ezcVar.updates.get(i7);
                                if (zscVar3 instanceof dwc) {
                                    long j8 = ((dwc) zscVar3).message.peer_id.channel_id;
                                    if (xo6Var5.h(j8) >= 0) {
                                        if (y21.a) {
                                            tg4.b("need get diff because of min channel " + j8);
                                        }
                                        i2 = 1;
                                        if (i2 != 0) {
                                            gj7Var.getMessagesStorage().r1(ezcVar.users, ezcVar.chats, true, true);
                                            Collections.sort(ezcVar.updates, gj7Var.B4);
                                            int i8 = i2;
                                            z12 = false;
                                            arrayList2 = null;
                                            while (true) {
                                                if (ezcVar.updates.size() <= 0) {
                                                    str2 = str3;
                                                    xo6Var2 = xo6Var4;
                                                    i3 = i8;
                                                    break;
                                                }
                                                zsc zscVar4 = ezcVar.updates.get(b);
                                                if (Z1(zscVar4) != 0) {
                                                    str2 = str3;
                                                    xo6Var3 = xo6Var4;
                                                    i3 = i8;
                                                    ArrayList arrayList8 = arrayList7;
                                                    long j9 = 0;
                                                    if (Z1(zscVar4) != 1) {
                                                        long j10 = 0;
                                                        if (Z1(zscVar4) != 2) {
                                                            xo6Var2 = xo6Var3;
                                                            break;
                                                        }
                                                        long W1 = W1(zscVar4);
                                                        int i9 = longSparseIntArray.get(W1);
                                                        if (i9 == 0) {
                                                            i9 = gj7Var.getMessagesStorage().P(W1);
                                                            if (i9 == 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    if (i10 >= ezcVar.chats.size()) {
                                                                        j6 = W1;
                                                                        z14 = false;
                                                                        break;
                                                                    }
                                                                    tub tubVar4 = ezcVar.chats.get(i10);
                                                                    j6 = W1;
                                                                    if (tubVar4.id == j6) {
                                                                        gj7Var.r3(j10, tubVar4);
                                                                        z14 = true;
                                                                        break;
                                                                    } else {
                                                                        i10++;
                                                                        W1 = j6;
                                                                        j10 = 0;
                                                                    }
                                                                }
                                                                z13 = z14;
                                                                j4 = j6;
                                                                jzcVar = new jzc();
                                                                jzcVar.updates.add(zscVar4);
                                                                jzcVar.pts = X1(zscVar4);
                                                                jzcVar.pts_count = Y1(zscVar4);
                                                                while (true) {
                                                                    if (1 < ezcVar.updates.size()) {
                                                                        j5 = j4;
                                                                        break;
                                                                    }
                                                                    zscVar = ezcVar.updates.get(1);
                                                                    X1 = X1(zscVar);
                                                                    Y1 = Y1(zscVar);
                                                                    j5 = j4;
                                                                    if (Z1(zscVar) != 2 || j5 != W1(zscVar) || jzcVar.pts + Y1 != X1) {
                                                                        break;
                                                                    }
                                                                    jzcVar.updates.add(zscVar);
                                                                    jzcVar.pts = X1;
                                                                    jzcVar.pts_count += Y1;
                                                                    ezcVar.updates.remove(1);
                                                                    j4 = j5;
                                                                }
                                                                gj7Var = this;
                                                                arrayList7 = arrayList8;
                                                                xo6Var2 = xo6Var3;
                                                                long j11 = j5;
                                                                if (y21.a) {
                                                                    tg4.b("need load unknown channel = " + j11);
                                                                }
                                                                i8 = i3;
                                                                if (ezcVar.updates.size() > 0) {
                                                                }
                                                            } else {
                                                                j4 = W1;
                                                                longSparseIntArray.put(j4, i9);
                                                            }
                                                        } else {
                                                            j4 = W1;
                                                        }
                                                        z13 = false;
                                                        jzcVar = new jzc();
                                                        jzcVar.updates.add(zscVar4);
                                                        jzcVar.pts = X1(zscVar4);
                                                        jzcVar.pts_count = Y1(zscVar4);
                                                        while (true) {
                                                            if (1 < ezcVar.updates.size()) {
                                                            }
                                                            jzcVar.updates.add(zscVar);
                                                            jzcVar.pts = X1;
                                                            jzcVar.pts_count += Y1;
                                                            ezcVar.updates.remove(1);
                                                            j4 = j5;
                                                        }
                                                        gj7Var = this;
                                                        arrayList7 = arrayList8;
                                                        xo6Var2 = xo6Var3;
                                                        long j112 = j5;
                                                        if (y21.a) {
                                                        }
                                                        i8 = i3;
                                                        if (ezcVar.updates.size() > 0) {
                                                        }
                                                    } else {
                                                        jzc jzcVar2 = new jzc();
                                                        jzcVar2.updates.add(zscVar4);
                                                        jzcVar2.pts = zscVar4 instanceof ewc ? ((ewc) zscVar4).qts : 0;
                                                        while (true) {
                                                            if (1 >= ezcVar.updates.size()) {
                                                                j7 = j9;
                                                                break;
                                                            }
                                                            zsc zscVar5 = ezcVar.updates.get(1);
                                                            int i11 = zscVar5 instanceof ewc ? ((ewc) zscVar5).qts : 0;
                                                            j7 = j9;
                                                            if (Z1(zscVar5) != 1 || jzcVar2.pts + 1 != i11) {
                                                                break;
                                                            }
                                                            jzcVar2.updates.add(zscVar5);
                                                            jzcVar2.pts = i11;
                                                            ezcVar.updates.remove(1);
                                                            j9 = j7;
                                                        }
                                                        xl7 messagesStorage = gj7Var.getMessagesStorage();
                                                        messagesStorage.J();
                                                        if (messagesStorage.s != 0) {
                                                            xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                                                            messagesStorage2.J();
                                                            if (jzcVar2.updates.size() + messagesStorage2.s != jzcVar2.pts) {
                                                                xl7 messagesStorage3 = gj7Var.getMessagesStorage();
                                                                messagesStorage3.J();
                                                                if (messagesStorage3.r != jzcVar2.pts) {
                                                                    if (y21.a) {
                                                                        StringBuilder sb = new StringBuilder();
                                                                        sb.append(zscVar4);
                                                                        sb.append(" need get diff, qts: ");
                                                                        xl7 messagesStorage4 = gj7Var.getMessagesStorage();
                                                                        messagesStorage4.J();
                                                                        sb.append(messagesStorage4.s);
                                                                        sb.append(str2);
                                                                        h50.q(jzcVar2.pts, sb);
                                                                    }
                                                                    if (gj7Var.d2 || gj7Var.f1 == j7 || Math.abs(System.currentTimeMillis() - gj7Var.f1) <= 1500) {
                                                                        if (gj7Var.f1 == j7) {
                                                                            gj7Var.f1 = System.currentTimeMillis();
                                                                        }
                                                                        if (y21.a) {
                                                                            tg4.b("add to queue");
                                                                        }
                                                                        gj7Var.c1.add(jzcVar2);
                                                                    } else {
                                                                        arrayList3 = arrayList8;
                                                                        i8 = 1;
                                                                        arrayList7 = arrayList3;
                                                                        xo6Var2 = xo6Var3;
                                                                        if (ezcVar.updates.size() > 0) {
                                                                            break;
                                                                        }
                                                                        ezcVar.updates.remove(0);
                                                                        xo6Var4 = xo6Var2;
                                                                        b = 0;
                                                                        str3 = str2;
                                                                        i4 = 1;
                                                                    }
                                                                }
                                                                arrayList3 = arrayList8;
                                                                i8 = i3;
                                                                arrayList7 = arrayList3;
                                                                xo6Var2 = xo6Var3;
                                                                if (ezcVar.updates.size() > 0) {
                                                                }
                                                            }
                                                        }
                                                        arrayList3 = arrayList8;
                                                        gj7Var.e4(jzcVar2.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                                                        gj7Var.getMessagesStorage().P1(jzcVar2.pts);
                                                        i8 = i3;
                                                        z12 = true;
                                                        arrayList7 = arrayList3;
                                                        xo6Var2 = xo6Var3;
                                                        if (ezcVar.updates.size() > 0) {
                                                        }
                                                    }
                                                } else {
                                                    jzc jzcVar3 = new jzc();
                                                    jzcVar3.updates.add(zscVar4);
                                                    jzcVar3.pts = X1(zscVar4);
                                                    jzcVar3.pts_count = Y1(zscVar4);
                                                    while (i4 < ezcVar.updates.size()) {
                                                        zsc zscVar6 = ezcVar.updates.get(i4);
                                                        int X12 = X1(zscVar6);
                                                        int Y12 = Y1(zscVar6);
                                                        if (Z1(zscVar6) != 0 || jzcVar3.pts + Y12 != X12) {
                                                            break;
                                                        }
                                                        jzcVar3.updates.add(zscVar6);
                                                        jzcVar3.pts = X12;
                                                        jzcVar3.pts_count += Y12;
                                                        ezcVar.updates.remove(i4);
                                                    }
                                                    xl7 messagesStorage5 = gj7Var.getMessagesStorage();
                                                    messagesStorage5.J();
                                                    if (messagesStorage5.r + jzcVar3.pts_count == jzcVar3.pts) {
                                                        xo6Var3 = xo6Var4;
                                                        str2 = str3;
                                                        i3 = i8;
                                                        if (gj7Var.e4(jzcVar3.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date)) {
                                                            gj7Var.getMessagesStorage().O1(jzcVar3.pts);
                                                            arrayList4 = arrayList7;
                                                        } else {
                                                            if (y21.a) {
                                                                StringBuilder sb2 = new StringBuilder("need get diff inner TL_updates, pts: ");
                                                                xl7 messagesStorage6 = gj7Var.getMessagesStorage();
                                                                messagesStorage6.J();
                                                                sb2.append(messagesStorage6.r);
                                                                sb2.append(str2);
                                                                h50.q(ezcVar.seq, sb2);
                                                            }
                                                            arrayList4 = arrayList7;
                                                            i3 = 1;
                                                        }
                                                    } else {
                                                        str2 = str3;
                                                        xo6Var3 = xo6Var4;
                                                        i3 = i8;
                                                        xl7 messagesStorage7 = gj7Var.getMessagesStorage();
                                                        messagesStorage7.J();
                                                        if (messagesStorage7.r != jzcVar3.pts) {
                                                            if (y21.a) {
                                                                StringBuilder sb3 = new StringBuilder();
                                                                sb3.append(zscVar4);
                                                                sb3.append(" need get diff, pts: ");
                                                                xl7 messagesStorage8 = gj7Var.getMessagesStorage();
                                                                messagesStorage8.J();
                                                                sb3.append(messagesStorage8.r);
                                                                sb3.append(str2);
                                                                sb3.append(jzcVar3.pts);
                                                                sb3.append(" count = ");
                                                                h50.q(jzcVar3.pts_count, sb3);
                                                            }
                                                            if (gj7Var.d2 || gj7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - gj7Var.e1) <= 1500) {
                                                                if (gj7Var.e1 == 0) {
                                                                    gj7Var.e1 = System.currentTimeMillis();
                                                                }
                                                                if (y21.a) {
                                                                    tg4.b("add to queue");
                                                                }
                                                                arrayList4 = arrayList7;
                                                                arrayList4.add(jzcVar3);
                                                            }
                                                            arrayList4 = arrayList7;
                                                            i3 = 1;
                                                        }
                                                        arrayList4 = arrayList7;
                                                    }
                                                    arrayList7 = arrayList4;
                                                }
                                                xo6Var2 = xo6Var3;
                                                i8 = i3;
                                                if (ezcVar.updates.size() > 0) {
                                                }
                                            }
                                            i8 = i3;
                                            boolean z20 = ezcVar instanceof kzc;
                                            if (z20) {
                                                xl7 messagesStorage9 = gj7Var.getMessagesStorage();
                                                messagesStorage9.J();
                                                if (messagesStorage9.w + 1 != ezcVar.seq_start) {
                                                    xl7 messagesStorage10 = gj7Var.getMessagesStorage();
                                                    messagesStorage10.J();
                                                }
                                                xo6Var = xo6Var2;
                                                gj7Var.e4(ezcVar.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                                                if (ezcVar.seq != 0) {
                                                    if (ezcVar.date != 0) {
                                                        gj7Var.getMessagesStorage().N1(ezcVar.date);
                                                    }
                                                    gj7Var.getMessagesStorage().Q1(ezcVar.seq);
                                                }
                                                i4 = i8;
                                            } else {
                                                xl7 messagesStorage11 = gj7Var.getMessagesStorage();
                                                messagesStorage11.J();
                                                int i12 = messagesStorage11.w + 1;
                                                int i13 = ezcVar.seq;
                                                if (i12 != i13 && i13 != 0) {
                                                    xl7 messagesStorage12 = gj7Var.getMessagesStorage();
                                                    messagesStorage12.J();
                                                }
                                                xo6Var = xo6Var2;
                                                gj7Var.e4(ezcVar.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                                                if (ezcVar.seq != 0) {
                                                }
                                                i4 = i8;
                                            }
                                        } else {
                                            xo6Var = xo6Var4;
                                            i4 = i2;
                                            arrayList2 = null;
                                            z12 = false;
                                        }
                                        z11 = z12;
                                        z9 = false;
                                    }
                                }
                            }
                        }
                        i2 = 0;
                        if (i2 != 0) {
                        }
                        z11 = z12;
                        z9 = false;
                    } else if (ezcVar instanceof lzc) {
                        if (y21.a) {
                            tg4.b("need get diff TL_updatesTooLong");
                        }
                        z11 = false;
                        arrayList2 = null;
                        xo6Var = xo6Var4;
                        z9 = false;
                    } else if (ezcVar instanceof fj7) {
                        gj7Var.getMessagesStorage().Q1(ezcVar.seq);
                    } else if (ezcVar instanceof ej7) {
                        long j12 = ezcVar.chat_id;
                        if (j12 != 0) {
                            longSparseIntArray.put(j12, ezcVar.pts);
                            xl7 messagesStorage13 = gj7Var.getMessagesStorage();
                            messagesStorage13.a.b(new wj7(messagesStorage13, ezcVar.pts, ezcVar.chat_id, (byte) 5));
                        } else {
                            gj7Var.getMessagesStorage().O1(ezcVar.pts);
                        }
                    }
                    gj7Var.getSecretChatHelper().m();
                    if (!z) {
                        for (int i14 = 0; i14 < xo6Var.m(); i14++) {
                            long j13 = xo6Var.j(i14);
                            if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j13))) {
                                gj7Var.W3(0, j13);
                            } else {
                                gj7Var.K0(j13);
                            }
                        }
                        if (i4 != 0) {
                            gj7Var.Z0();
                        } else {
                            for (int i15 = 0; i15 < 3; i15++) {
                                gj7Var.g4(i15, 0);
                            }
                        }
                    }
                    if (z11) {
                        m1e m1eVar = new m1e();
                        xl7 messagesStorage14 = gj7Var.getMessagesStorage();
                        messagesStorage14.J();
                        m1eVar.max_qts = messagesStorage14.s;
                        gj7Var.getConnectionsManager().sendRequest(m1eVar, null);
                    }
                    if (z9) {
                        nm.h3(new yg7(gj7Var, (byte) 14));
                    }
                    xl7 messagesStorage15 = gj7Var.getMessagesStorage();
                    xl7 messagesStorage16 = gj7Var.getMessagesStorage();
                    messagesStorage16.J();
                    int i16 = messagesStorage16.w;
                    xl7 messagesStorage17 = gj7Var.getMessagesStorage();
                    messagesStorage17.J();
                    int i17 = messagesStorage17.r;
                    xl7 messagesStorage18 = gj7Var.getMessagesStorage();
                    messagesStorage18.J();
                    int i18 = messagesStorage18.n;
                    xl7 messagesStorage19 = gj7Var.getMessagesStorage();
                    messagesStorage19.J();
                    messagesStorage15.F1(i16, i17, i18, messagesStorage19.s);
                }
                j2 = ezcVar.user_id;
                str = " ";
                xo6Var = xo6Var4;
                arrayList = arrayList6;
                j = 1500;
            }
            long j14 = j2;
            qzc b2 = gj7Var.b2(Long.valueOf(j14));
            tg4.b("update message short userId = " + j14);
            if (b2 == null || b2.min) {
                b2 = gj7Var.getMessagesStorage().k0(j14);
                if (b2 != null && b2.min) {
                    b2 = null;
                }
                gj7Var.p4(b2, true, false);
            }
            hfc hfcVar = ezcVar.fwd_from;
            if (hfcVar != null) {
                cic cicVar = hfcVar.from_id;
                if (cicVar instanceof tic) {
                    qzcVar = gj7Var.b2(Long.valueOf(cicVar.user_id));
                    if (qzcVar == null) {
                        qzcVar = gj7Var.getMessagesStorage().k0(ezcVar.fwd_from.from_id.user_id);
                        gj7Var.p4(qzcVar, true, false);
                    }
                    tubVar = null;
                } else {
                    if (cicVar instanceof pic) {
                        O0 = gj7Var.O0(Long.valueOf(cicVar.channel_id));
                        if (O0 == null) {
                            O0 = gj7Var.getMessagesStorage().R(ezcVar.fwd_from.from_id.channel_id);
                            gj7Var.h4(O0, true);
                        }
                    } else if (cicVar instanceof ric) {
                        O0 = gj7Var.O0(Long.valueOf(cicVar.chat_id));
                        if (O0 == null) {
                            O0 = gj7Var.getMessagesStorage().R(ezcVar.fwd_from.from_id.chat_id);
                            gj7Var.h4(O0, true);
                        }
                    }
                    tubVar = O0;
                    qzcVar = null;
                }
                z2 = true;
                j3 = ezcVar.via_bot_id;
                if (j3 == 0) {
                    qzcVar3 = gj7Var.b2(Long.valueOf(j3));
                    if (qzcVar3 == null) {
                        qzcVar2 = qzcVar;
                        tubVar2 = tubVar;
                        qzcVar3 = gj7Var.getMessagesStorage().k0(ezcVar.via_bot_id);
                        gj7Var.p4(qzcVar3, true, false);
                    } else {
                        qzcVar2 = qzcVar;
                        tubVar2 = tubVar;
                    }
                    z3 = true;
                } else {
                    qzcVar2 = qzcVar;
                    tubVar2 = tubVar;
                    z3 = false;
                    qzcVar3 = null;
                }
                z4 = ezcVar instanceof hzc;
                if (z4) {
                    boolean z21 = z3;
                    z6 = z4;
                    tub O03 = gj7Var.O0(Long.valueOf(ezcVar.chat_id));
                    if (O03 == null) {
                        z7 = z2;
                        qzcVar4 = qzcVar3;
                        O03 = gj7Var.getMessagesStorage().R(ezcVar.chat_id);
                        gj7Var.h4(O03, true);
                    } else {
                        z7 = z2;
                        qzcVar4 = qzcVar3;
                    }
                    z8 = O03 == null || b2 == null || (z7 && qzcVar2 == null && tubVar2 == null) || (z21 && qzcVar4 == null);
                } else {
                    z8 = b2 == null || (z2 && qzcVar2 == null && tubVar2 == null) || (z3 && qzcVar3 == null);
                    z6 = z4;
                }
                if (!z8 && !ezcVar.entities.isEmpty()) {
                    i = 0;
                    while (true) {
                        if (i < ezcVar.entities.size()) {
                            break;
                        }
                        TLRPC.MessageEntity messageEntity = ezcVar.entities.get(i);
                        if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            long j15 = ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id;
                            qzc b22 = gj7Var.b2(Long.valueOf(j15));
                            if (b22 == null || b22.min) {
                                qzc k0 = gj7Var.getMessagesStorage().k0(j15);
                                if (k0 != null && k0.min) {
                                    k0 = null;
                                }
                                if (k0 == null) {
                                    z8 = true;
                                    break;
                                }
                                gj7Var.p4(b2, true, false);
                            }
                        }
                        i++;
                    }
                }
                if (!ezcVar.out || b2 == null || (n0dVar = b2.status) == null || n0dVar.expires > 0 || Math.abs(gj7Var.getConnectionsManager().getCurrentTime() - ezcVar.date) >= 30) {
                    z9 = false;
                } else {
                    gj7Var.f0.put(Long.valueOf(b2.id), Integer.valueOf(ezcVar.date));
                    z9 = true;
                }
                if (z8) {
                    xl7 messagesStorage20 = gj7Var.getMessagesStorage();
                    messagesStorage20.J();
                    if (messagesStorage20.r + ezcVar.pts_count == ezcVar.pts) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = ezcVar.id;
                        long e = gj7Var.getUserConfig().e();
                        if (z6) {
                            tic ticVar = new tic();
                            tL_message.from_id = ticVar;
                            if (ezcVar.out) {
                                ticVar.user_id = e;
                            } else {
                                ticVar.user_id = j14;
                            }
                            tic ticVar2 = new tic();
                            tL_message.peer_id = ticVar2;
                            ticVar2.user_id = j14;
                            tL_message.dialog_id = j14;
                        } else {
                            tic ticVar3 = new tic();
                            tL_message.from_id = ticVar3;
                            ticVar3.user_id = j14;
                            ric ricVar = new ric();
                            tL_message.peer_id = ricVar;
                            long j16 = ezcVar.chat_id;
                            ricVar.chat_id = j16;
                            tL_message.dialog_id = -j16;
                        }
                        tL_message.fwd_from = ezcVar.fwd_from;
                        tL_message.silent = ezcVar.silent;
                        tL_message.out = ezcVar.out;
                        tL_message.mentioned = ezcVar.mentioned;
                        tL_message.media_unread = ezcVar.media_unread;
                        tL_message.entities = ezcVar.entities;
                        tL_message.message = ezcVar.message;
                        tL_message.date = ezcVar.date;
                        tL_message.via_bot_id = ezcVar.via_bot_id;
                        tL_message.flags = ezcVar.flags | 256;
                        tL_message.reply_to = ezcVar.reply_to;
                        tL_message.ttl_period = ezcVar.ttl_period;
                        tL_message.media = new TLRPC.TL_messageMediaEmpty();
                        ConcurrentHashMap concurrentHashMap = tL_message.out ? gj7Var.V : gj7Var.U;
                        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(tL_message.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(gj7Var.getMessagesStorage().V(tL_message.dialog_id, tL_message.out));
                            concurrentHashMap.put(Long.valueOf(tL_message.dialog_id), num);
                        }
                        tL_message.unread = num.intValue() < tL_message.id;
                        if (tL_message.dialog_id == e) {
                            tL_message.unread = false;
                            tL_message.media_unread = false;
                            z10 = true;
                            tL_message.out = true;
                        } else {
                            z10 = true;
                        }
                        gj7Var.getMessagesStorage().O1(ezcVar.pts);
                        boolean contains = gj7Var.q0.contains(Long.valueOf(tL_message.dialog_id));
                        xa7 xa7Var = new xa7(gj7Var.currentAccount, tL_message, contains, contains);
                        ArrayList t = ss6.t(xa7Var);
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(tL_message);
                        if (z6) {
                            boolean z22 = (ezcVar.out || !gj7Var.J5(t, ezcVar.user_id)) ? false : z10;
                            if (z22) {
                                gj7Var.I5();
                            }
                            b81 b81Var = new b81((byte) 7, j14, (uv7) this, (Object) t, z22);
                            gj7Var = this;
                            t = t;
                            nm.h3(b81Var);
                        } else {
                            boolean J5 = gj7Var.J5(t, -ezcVar.chat_id);
                            if (J5) {
                                gj7Var.I5();
                            }
                            gj7Var = this;
                            nm.h3(new di((Object) this, J5, (Object) ezcVar, (Object) t, (byte) 29));
                        }
                        if (!xa7Var.k.out) {
                            gj7Var.getMessagesStorage().a.b(new pd7(gj7Var, t, (byte) 7));
                        }
                        gj7Var.getMessagesStorage().o1(arrayList9, false, true, false, 0, false, 0, 0L);
                    } else {
                        xl7 messagesStorage21 = gj7Var.getMessagesStorage();
                        messagesStorage21.J();
                        if (messagesStorage21.r != ezcVar.pts) {
                            if (y21.a) {
                                StringBuilder sb4 = new StringBuilder("need get diff short message, pts: ");
                                xl7 messagesStorage22 = gj7Var.getMessagesStorage();
                                messagesStorage22.J();
                                sb4.append(messagesStorage22.r);
                                sb4.append(str);
                                sb4.append(ezcVar.pts);
                                sb4.append(" count = ");
                                h50.q(ezcVar.pts_count, sb4);
                            }
                            if (gj7Var.d2 || gj7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - gj7Var.e1) <= j) {
                                if (gj7Var.e1 == 0) {
                                    gj7Var.e1 = System.currentTimeMillis();
                                }
                                if (y21.a) {
                                    tg4.b("add to queue");
                                }
                                arrayList.add(ezcVar);
                            } else {
                                i4 = 1;
                            }
                        }
                    }
                    i4 = 0;
                } else {
                    i4 = 1;
                }
                z11 = false;
                arrayList2 = null;
                gj7Var.getSecretChatHelper().m();
                if (!z) {
                }
                if (z11) {
                }
                if (z9) {
                }
                xl7 messagesStorage152 = gj7Var.getMessagesStorage();
                xl7 messagesStorage162 = gj7Var.getMessagesStorage();
                messagesStorage162.J();
                int i162 = messagesStorage162.w;
                xl7 messagesStorage172 = gj7Var.getMessagesStorage();
                messagesStorage172.J();
                int i172 = messagesStorage172.r;
                xl7 messagesStorage182 = gj7Var.getMessagesStorage();
                messagesStorage182.J();
                int i182 = messagesStorage182.n;
                xl7 messagesStorage192 = gj7Var.getMessagesStorage();
                messagesStorage192.J();
                messagesStorage152.F1(i162, i172, i182, messagesStorage192.s);
            }
            qzcVar = null;
            tubVar = null;
            z2 = false;
            j3 = ezcVar.via_bot_id;
            if (j3 == 0) {
            }
            z4 = ezcVar instanceof hzc;
            if (z4) {
            }
            if (!z8) {
                i = 0;
                while (true) {
                    if (i < ezcVar.entities.size()) {
                    }
                    i++;
                }
            }
            if (ezcVar.out) {
            }
            z9 = false;
            if (z8) {
            }
            z11 = false;
            arrayList2 = null;
            gj7Var.getSecretChatHelper().m();
            if (!z) {
            }
            if (z11) {
            }
            if (z9) {
            }
            xl7 messagesStorage1522 = gj7Var.getMessagesStorage();
            xl7 messagesStorage1622 = gj7Var.getMessagesStorage();
            messagesStorage1622.J();
            int i1622 = messagesStorage1622.w;
            xl7 messagesStorage1722 = gj7Var.getMessagesStorage();
            messagesStorage1722.J();
            int i1722 = messagesStorage1722.r;
            xl7 messagesStorage1822 = gj7Var.getMessagesStorage();
            messagesStorage1822.J();
            int i1822 = messagesStorage1822.n;
            xl7 messagesStorage1922 = gj7Var.getMessagesStorage();
            messagesStorage1922.J();
            messagesStorage1522.F1(i1622, i1722, i1822, messagesStorage1922.s);
        }
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(ezcVar.update);
        gj7Var.e4(arrayList10, null, null, false, ezcVar.date);
        z11 = false;
        i4 = 0;
        arrayList2 = null;
        xo6Var = xo6Var4;
        z9 = false;
        gj7Var.getSecretChatHelper().m();
        if (!z) {
        }
        if (z11) {
        }
        if (z9) {
        }
        xl7 messagesStorage15222 = gj7Var.getMessagesStorage();
        xl7 messagesStorage16222 = gj7Var.getMessagesStorage();
        messagesStorage16222.J();
        int i16222 = messagesStorage16222.w;
        xl7 messagesStorage17222 = gj7Var.getMessagesStorage();
        messagesStorage17222.J();
        int i17222 = messagesStorage17222.r;
        xl7 messagesStorage18222 = gj7Var.getMessagesStorage();
        messagesStorage18222.J();
        int i18222 = messagesStorage18222.n;
        xl7 messagesStorage19222 = gj7Var.getMessagesStorage();
        messagesStorage19222.J();
        messagesStorage15222.F1(i16222, i17222, i18222, messagesStorage19222.s);
    }

    public final void f5(long j, boolean z, boolean z2) {
        if (!z) {
            ArrayList arrayList = this.s0;
            if (!z2) {
                arrayList.remove(Long.valueOf(j));
                SparseArray sparseArray = (SparseArray) this.G0.f(j);
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        ((xa7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            } else if (arrayList.contains(Long.valueOf(j))) {
                return;
            } else {
                arrayList.add(Long.valueOf(j));
            }
        }
        Utilities.d.b(new nn1(this, z, z2, j, (byte) 3));
    }

    public final void g(tub tubVar) {
        Long valueOf = Long.valueOf(tubVar.id);
        HashMap hashMap = this.h;
        tub tubVar2 = (tub) hashMap.get(valueOf);
        boolean z = tubVar.call_active;
        int i = yv7.B2;
        if (z && tubVar.call_not_empty && tubVar.migrated_to == null && !pe2.r0(tubVar)) {
            if (tubVar2 == null) {
                hashMap.put(Long.valueOf(tubVar.id), tubVar);
                getNotificationCenter().k(i, new Object[0]);
                return;
            }
            return;
        }
        if (tubVar2 == null) {
            return;
        }
        hashMap.remove(Long.valueOf(tubVar.id));
        getNotificationCenter().k(i, new Object[0]);
    }

    public final void g0(long j, int i, long j2) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new lk7(messagesStorage, i, j, j2, (byte) 5));
        iwd iwdVar = new iwd();
        iwdVar.peer = n1(j);
        iwdVar.participant = n1(j2);
        iwdVar.msg_id = i;
        getConnectionsManager().sendRequestTyped(iwdVar, new lc((byte) 0), new le7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (TLObject) this.e.get(str.toLowerCase());
    }

    public final void g3(Long l, v24 v24Var, int i) {
        HashSet hashSet = this.s1;
        if (v24Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        zqd zqdVar = new zqd();
        l.getClass();
        zqdVar.channel = k1(O0(l));
        zqdVar.filter = new oub((byte) 3);
        zqdVar.offset = 0;
        zqdVar.limit = i;
        getConnectionsManager().sendRequest(zqdVar, new me5(this, l, v24Var, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (r8.w < r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c3, code lost:
    
        if ((r7.r + r6.pts_count) == r6.pts) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00e9, code lost:
    
        if ((r6.updates.size() + r7.s) != r6.pts) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g4(int i, int i2) {
        ArrayList arrayList;
        boolean z;
        if (i == 0) {
            uf6 uf6Var = new uf6(this, (byte) 24);
            arrayList = this.a1;
            Collections.sort(arrayList, uf6Var);
        } else if (i == 1) {
            uf6 uf6Var2 = new uf6((byte) 25);
            arrayList = this.b1;
            Collections.sort(arrayList, uf6Var2);
        } else if (i == 2) {
            uf6 uf6Var3 = new uf6((byte) 26);
            arrayList = this.c1;
            Collections.sort(arrayList, uf6Var3);
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i2 == 2) {
                ezc ezcVar = (ezc) arrayList.get(0);
                if (i == 0) {
                    getMessagesStorage().Q1(ezcVar instanceof kzc ? ezcVar.seq_start : ezcVar.seq);
                } else if (i == 1) {
                    getMessagesStorage().O1(ezcVar.pts);
                } else {
                    getMessagesStorage().P1(ezcVar.pts);
                }
            }
            boolean z2 = false;
            while (arrayList.size() > 0) {
                ezc ezcVar2 = (ezc) arrayList.get(0);
                if (i == 0) {
                    int i3 = ezcVar2 instanceof kzc ? ezcVar2.seq_start : ezcVar2.seq;
                    xl7 messagesStorage = getMessagesStorage();
                    messagesStorage.J();
                    if (messagesStorage.w + 1 != i3) {
                        xl7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.J();
                        if (messagesStorage2.w != i3) {
                            xl7 messagesStorage3 = getMessagesStorage();
                            messagesStorage3.J();
                        }
                    }
                    z = false;
                } else if (i == 1) {
                    int i4 = ezcVar2.pts;
                    xl7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.J();
                    if (i4 > messagesStorage4.r) {
                        xl7 messagesStorage5 = getMessagesStorage();
                        messagesStorage5.J();
                    }
                    z = 2;
                } else {
                    if (i == 2) {
                        int i5 = ezcVar2.pts;
                        xl7 messagesStorage6 = getMessagesStorage();
                        messagesStorage6.J();
                        if (i5 > messagesStorage6.s) {
                            xl7 messagesStorage7 = getMessagesStorage();
                            messagesStorage7.J();
                        }
                        z = 2;
                    }
                    z = false;
                }
                if (!z) {
                    f4(ezcVar2, true);
                    arrayList.remove(0);
                    z2 = true;
                } else {
                    if (z) {
                        if (a2(i) == 0 || (!z2 && Math.abs(System.currentTimeMillis() - a2(i)) > 1500)) {
                            if (y21.a) {
                                tg4.b("HOLE IN UPDATES QUEUE - getDifference");
                            }
                            j5(i, 0L);
                            arrayList.clear();
                            Z0();
                            return;
                        }
                        if (y21.a) {
                            tg4.b("HOLE IN UPDATES QUEUE - will wait more time");
                        }
                        if (z2) {
                            j5(i, System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    arrayList.remove(0);
                }
            }
            arrayList.clear();
            if (y21.a) {
                tg4.b("UPDATES QUEUE PROCEED - OK");
            }
        }
        j5(i, 0L);
    }

    public final void g5(long j, boolean z, boolean z2) {
        ArrayList arrayList = z ? this.u0 : this.t0;
        if (!z2) {
            arrayList.remove(Long.valueOf(j));
        } else {
            if (arrayList.contains(Long.valueOf(j))) {
                return;
            }
            arrayList.add(Long.valueOf(j));
        }
    }

    public final void h() {
        TLRPC.TL_userForeign_old2 tL_userForeign_old2 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old2.phone = "333";
        tL_userForeign_old2.id = 333000L;
        tL_userForeign_old2.first_name = "Telegram";
        tL_userForeign_old2.last_name = "";
        tL_userForeign_old2.status = null;
        tL_userForeign_old2.photo = new TLRPC.TL_userProfilePhotoEmpty();
        p4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        p4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, p5c p5cVar) {
        long m = fj3.m(p5cVar);
        int[] iArr = {i};
        be2 be2Var = new be2(this, m, j, p5cVar, i, iArr);
        if (iArr[0] > 0 || m != 0) {
            be2Var.run();
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ti6((Object) messagesStorage, j, (Object) new zu1(iArr, be2Var, (byte) 1), (byte) 19));
    }

    public final void h3() {
        if (eta.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new wxd((byte) 10), new ld7(this, (byte) 22));
    }

    public final void h4(tub tubVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (tubVar != null) {
            Long valueOf = Long.valueOf(tubVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            tub tubVar2 = (tub) concurrentHashMap.get(valueOf);
            if (tubVar2 != tubVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (tubVar2 != null && !TextUtils.isEmpty(tubVar2.username)) {
                    concurrentHashMap2.remove(tubVar2.username.toLowerCase());
                }
                if (tubVar2 != null && tubVar2.usernames != null) {
                    for (int i5 = 0; i5 < tubVar2.usernames.size(); i5++) {
                        g1d g1dVar = tubVar2.usernames.get(i5);
                        if (g1dVar != null && !TextUtils.isEmpty(g1dVar.username)) {
                            concurrentHashMap2.remove(g1dVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(tubVar.username)) {
                    concurrentHashMap2.put(tubVar.username.toLowerCase(), tubVar);
                }
                if (tubVar.usernames != null) {
                    for (int i6 = 0; i6 < tubVar.usernames.size(); i6++) {
                        g1d g1dVar2 = tubVar.usernames.get(i6);
                        if (g1dVar2 != null && !TextUtils.isEmpty(g1dVar2.username) && g1dVar2.active) {
                            concurrentHashMap2.put(g1dVar2.username.toLowerCase(), tubVar);
                        }
                    }
                }
                E5(-tubVar.id, tubVar.emoji_status);
                if (tubVar2 != null && tubVar2.access_hash == 0) {
                    long j = tubVar.fromMessageDialogId;
                    if (j != 0 && (i4 = tubVar.fromMessageId) != 0) {
                        tubVar2.fromMessageDialogId = j;
                        tubVar2.fromMessageId = i4;
                    }
                }
                byte b = 3;
                byte b2 = 4;
                if (!tubVar.min) {
                    if (!z) {
                        if (tubVar2 != null) {
                            if (tubVar.version != tubVar2.version) {
                                this.u1.delete(tubVar.id);
                            }
                            int i7 = tubVar2.participants_count;
                            if (i7 != 0 && tubVar.participants_count == 0) {
                                tubVar.participants_count = i7;
                                tubVar.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = tubVar2.banned_rights;
                            int i8 = tL_chatBannedRights != null ? tL_chatBannedRights.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = tubVar.banned_rights;
                            int i9 = tL_chatBannedRights2 != null ? tL_chatBannedRights2.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tubVar2.default_banned_rights;
                            int i10 = tL_chatBannedRights3 != null ? tL_chatBannedRights3.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = tubVar.default_banned_rights;
                            int i11 = tL_chatBannedRights4 != null ? tL_chatBannedRights4.flags : 0;
                            tubVar2.default_banned_rights = tL_chatBannedRights4;
                            int i12 = tubVar2.flags;
                            if (tL_chatBannedRights4 == null) {
                                i2 = i12 & (-262145);
                                tubVar2.flags = i2;
                            } else {
                                i2 = i12 | 262144;
                                tubVar2.flags = i2;
                            }
                            tubVar2.banned_rights = tL_chatBannedRights2;
                            if (tL_chatBannedRights2 == null) {
                                i3 = i2 & (-32769);
                                tubVar2.flags = i3;
                            } else {
                                i3 = i2 | 32768;
                                tubVar2.flags = i3;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
                            tubVar2.admin_rights = tL_chatAdminRights;
                            if (tL_chatAdminRights == null) {
                                tubVar2.flags = i3 & (-16385);
                            } else {
                                tubVar2.flags = i3 | TLObject.FLAG_14;
                            }
                            if (tubVar.stories_hidden_min) {
                                tubVar.stories_hidden = tubVar2.stories_hidden;
                            }
                            if (i8 != i9 || i10 != i11) {
                                nm.h3(new he7(this, tubVar, b));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    } else if (tubVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    } else if (tubVar2.min) {
                        tubVar.title = tubVar2.title;
                        tubVar.photo = tubVar2.photo;
                        tubVar.broadcast = tubVar2.broadcast;
                        tubVar.verified = tubVar2.verified;
                        tubVar.megagroup = tubVar2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = tubVar2.default_banned_rights;
                        if (tL_chatBannedRights5 != null) {
                            tubVar.default_banned_rights = tL_chatBannedRights5;
                            tubVar.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tubVar2.admin_rights;
                        if (tL_chatAdminRights2 != null) {
                            tubVar.admin_rights = tL_chatAdminRights2;
                            tubVar.flags |= TLObject.FLAG_14;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights6 = tubVar2.banned_rights;
                        if (tL_chatBannedRights6 != null) {
                            tubVar.banned_rights = tL_chatBannedRights6;
                            tubVar.flags |= 32768;
                        }
                        String str = tubVar2.username;
                        if (str != null) {
                            tubVar.username = str;
                            i = tubVar.flags | 64;
                            tubVar.flags = i;
                        } else {
                            i = tubVar.flags & (-65);
                            tubVar.flags = i;
                            tubVar.username = null;
                        }
                        int i13 = tubVar2.participants_count;
                        if (i13 != 0 && tubVar.participants_count == 0) {
                            tubVar.participants_count = i13;
                            tubVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    }
                    f(tubVar);
                } else if (tubVar2 == null) {
                    concurrentHashMap.put(Long.valueOf(tubVar.id), tubVar);
                    f(tubVar);
                } else if (!z) {
                    LruCache lruCache = e2().b;
                    String str2 = tubVar2.username;
                    if (str2 != null && !TextUtils.equals(str2, tubVar.username)) {
                        lruCache.remove(tubVar2.username);
                        String str3 = tubVar.username;
                        if (str3 != null) {
                            lruCache.put(str3, new l6f(-tubVar.id));
                        }
                    }
                    tubVar2.title = tubVar.title;
                    tubVar2.photo = tubVar.photo;
                    tubVar2.broadcast = tubVar.broadcast;
                    tubVar2.verified = tubVar.verified;
                    tubVar2.megagroup = tubVar.megagroup;
                    tubVar2.call_not_empty = tubVar.call_not_empty;
                    tubVar2.call_active = tubVar.call_active;
                    tubVar2.monoforum = tubVar.monoforum;
                    tubVar2.broadcast_messages_allowed = tubVar.broadcast_messages_allowed;
                    if ((tubVar.flags2 & 262144) != 0) {
                        tubVar2.linked_monoforum_id = tubVar.linked_monoforum_id;
                        tubVar2.flags2 |= 262144;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = tubVar.default_banned_rights;
                    if (tL_chatBannedRights7 != null) {
                        tubVar2.default_banned_rights = tL_chatBannedRights7;
                        tubVar2.flags |= 262144;
                    }
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tubVar.admin_rights;
                    if (tL_chatAdminRights3 != null) {
                        tubVar2.admin_rights = tL_chatAdminRights3;
                        tubVar2.flags |= TLObject.FLAG_14;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = tubVar.banned_rights;
                    if (tL_chatBannedRights8 != null) {
                        tubVar2.banned_rights = tL_chatBannedRights8;
                        tubVar2.flags |= 32768;
                    }
                    String str4 = tubVar.username;
                    if (str4 != null) {
                        tubVar2.username = str4;
                        tubVar2.flags |= 64;
                    } else {
                        tubVar2.flags &= -65;
                        tubVar2.username = null;
                    }
                    int i14 = tubVar.participants_count;
                    if (i14 != 0) {
                        tubVar2.participants_count = i14;
                    }
                    f(tubVar2);
                    boolean z2 = tubVar2.forum;
                    boolean z3 = tubVar.forum;
                    if (z2 != z3) {
                        tubVar2.forum = z3;
                        int i15 = tubVar2.flags;
                        if (z3) {
                            tubVar2.flags = i15 | TLObject.FLAG_30;
                        } else {
                            tubVar2.flags = i15 & (-1073741825);
                        }
                        getNotificationCenter().k(yv7.A5, Long.valueOf(tubVar.id), Boolean.valueOf(tubVar.forum), Boolean.valueOf(tubVar.forum_tabs), Boolean.valueOf(tubVar.forum_sidebar));
                    }
                }
                if (tubVar2 != null && tubVar2.forum != tubVar.forum) {
                    nm.h3(new he7(this, tubVar, b2));
                }
                if (tubVar2 != null && tubVar2.collapsed_in_dialogs != tubVar.collapsed_in_dialogs) {
                    nm.h3(new he7(this, tubVar, (byte) 5));
                }
                if (tubVar instanceof jxb) {
                    long j2 = tubVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().I0(j2, false, null, false, false, 0);
                        j3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void h5(long j, qzc qzcVar, tub tubVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, z11 z11Var) {
        if ((qzcVar == null && tubVar == null) || tL_chatBannedRights == null) {
            return;
        }
        kqd kqdVar = new kqd();
        kqdVar.channel = j1(j);
        if (qzcVar != null) {
            kqdVar.participant = q1(qzcVar);
        } else {
            kqdVar.participant = o1(tubVar);
        }
        kqdVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(kqdVar, new le5(this, j, z11Var, eVar, kqdVar, z));
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        xo6 xo6Var = this.G0;
        SparseArray sparseArray = (SparseArray) xo6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            xo6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((xa7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            xa7 xa7Var = (xa7) arrayList.get(i4);
            if (xa7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    ojc ojcVar = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!ojcVar.closed && (i = ojcVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = xa7Var.j1();
                    xa7 xa7Var2 = (xa7) sparseArray.get(j1);
                    if (xa7Var2 != null) {
                        xa7Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, xa7Var);
                    }
                }
            }
        }
        if (z) {
            this.I0 = 0L;
        } else if (i3 < 5) {
            this.I0 = Math.min(this.I0, System.currentTimeMillis() - ((5 - i3) * 1000));
        }
    }

    public final void i0(tub tubVar, qzc qzcVar, tub tubVar2) {
        U(-tubVar.id, qzcVar != null ? qzcVar.id : tubVar2 != null ? tubVar2.id : 0L);
    }

    public final ne2 i1(long j, boolean z, r86 r86Var) {
        h4c h4cVar;
        vub P0 = P0(j);
        if (P0 == null || (h4cVar = P0.call) == null) {
            return null;
        }
        ne2 ne2Var = (ne2) this.i1.f(h4cVar.id);
        if (ne2Var == null && z) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.r1;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                if (P0.call != null) {
                    y7e y7eVar = new y7e();
                    y7eVar.call = P0.call;
                    y7eVar.limit = 20;
                    getConnectionsManager().sendRequest(y7eVar, new xe7((Object) this, j, (Object) r86Var, (byte) 11));
                }
            }
        }
        if (ne2Var == null || !(ne2Var.b instanceof k1c)) {
            return ne2Var;
        }
        return null;
    }

    public final void i3(int i, int i2, int i3, boolean z, ee7 ee7Var) {
        long j;
        p5c v5cVar;
        xo6 xo6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (sparseBooleanArray.get(i) || this.j2) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i4 = yv7.r;
        getNotificationCenter().k(i4, new Object[0]);
        if (y21.a) {
            StringBuilder p = du2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
            p.append(i3);
            p.append(" cache = ");
            p.append(z);
            tg4.b(p.toString());
        }
        long[] jArr = null;
        if (z) {
            xl7 messagesStorage = getMessagesStorage();
            int i5 = i2 == 0 ? 0 : this.X1.get(i, 0);
            boolean z2 = i == 0 && i2 == 0;
            if (z2 && (m = (xo6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                jArr = new long[m];
                for (int i6 = 0; i6 < m; i6++) {
                    if (((xo6) xo6Var.n(i6)).f(0L) != null) {
                        jArr[i6] = xo6Var.j(i6);
                    }
                }
            }
            messagesStorage.a.b(new sj7(messagesStorage, i, i5, i3, jArr, z2));
            return;
        }
        ayd aydVar = new ayd();
        aydVar.limit = i3;
        aydVar.exclude_pinned = true;
        if (i != 0) {
            aydVar.flags |= 2;
            aydVar.folder_id = i;
        }
        long[] g = getUserConfig().g(i);
        long j2 = g[0];
        if (j2 == -1) {
            ArrayList Y0 = Y0(i);
            int size = Y0.size() - 1;
            while (true) {
                if (size < 0) {
                    aydVar.offset_peer = new x5c();
                    break;
                }
                yxb yxbVar = (yxb) Y0.get(size);
                if (!yxbVar.pinned && !fj3.B(yxbVar.id) && yxbVar.top_message > 0) {
                    ArrayList arrayList = (ArrayList) this.X.f(yxbVar.id);
                    xa7 xa7Var = null;
                    if (arrayList != null) {
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            xa7 xa7Var2 = (xa7) arrayList.get(i7);
                            if (xa7Var2 != null && (xa7Var == null || xa7Var2.j1() > xa7Var.j1())) {
                                xa7Var = (xa7) arrayList.get(i7);
                            }
                        }
                    }
                    if (xa7Var != null && xa7Var.j1() > 0) {
                        TLRPC.Message message = xa7Var.k;
                        aydVar.offset_date = message.date;
                        aydVar.offset_id = message.id;
                        cic cicVar = message.peer_id;
                        long j3 = cicVar.channel_id;
                        if (j3 == 0) {
                            j3 = cicVar.chat_id;
                            if (j3 == 0) {
                                j = cicVar.user_id;
                                aydVar.offset_peer = n1(j);
                            }
                        }
                        j = -j3;
                        aydVar.offset_peer = n1(j);
                    }
                }
                size--;
            }
        } else {
            if (j2 == 2147483647L) {
                this.Z1.put(i, true);
                this.a2.put(i, true);
                sparseBooleanArray.put(i, false);
                getNotificationCenter().k(i4, new Object[0]);
                return;
            }
            int i8 = (int) j2;
            aydVar.offset_id = i8;
            aydVar.offset_date = (int) g[1];
            if (i8 == 0) {
                aydVar.offset_peer = new x5c();
            } else {
                if (g[4] != 0) {
                    v5cVar = new r5c();
                    aydVar.offset_peer = v5cVar;
                    v5cVar.channel_id = g[4];
                } else if (g[2] != 0) {
                    z5c z5cVar = new z5c();
                    aydVar.offset_peer = z5cVar;
                    z5cVar.user_id = g[2];
                    v5cVar = z5cVar;
                } else {
                    v5cVar = new v5c();
                    aydVar.offset_peer = v5cVar;
                    v5cVar.chat_id = g[3];
                }
                v5cVar.access_hash = g[5];
            }
        }
        getConnectionsManager().sendRequest(aydVar, new rf7(this, i, i3, ee7Var, (byte) 0));
    }

    public final void i4(vub vubVar) {
        this.h1.k(vubVar.id, vubVar);
        this.o4.O(-vubVar.id);
    }

    public final void i5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(final long j, final qzc qzcVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final ti7 ti7Var, final d8f d8fVar, boolean z2) {
        final boolean z3;
        nvd nvdVar;
        if (qzcVar == null) {
            if (ti7Var != null) {
                ti7Var.b(null);
            }
            if (d8fVar != null) {
                d8fVar.a(null);
                return;
            }
            return;
        }
        final tub O0 = O0(Long.valueOf(j));
        final boolean T = pe2.T(O0);
        final boolean z4 = T && O0.megagroup;
        final b9c u1 = u1(qzcVar);
        if (str != null && (!T || z4)) {
            o3e o3eVar = new o3e();
            o3eVar.bot = u1;
            if (T) {
                o3eVar.peer = n1(-j);
            } else {
                v5c v5cVar = new v5c();
                o3eVar.peer = v5cVar;
                v5cVar.chat_id = j;
            }
            o3eVar.start_param = str;
            o3eVar.random_id = Utilities.b.nextLong();
            z3 = z2;
            nvdVar = o3eVar;
        } else if (!T) {
            z3 = z2;
            nvd nvdVar2 = new nvd();
            nvdVar2.chat_id = j;
            nvdVar2.fwd_limit = i;
            nvdVar2.user_id = u1;
            nvdVar = nvdVar2;
        } else if (u1 instanceof g9c) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.n;
            if (arrayList.contains(valueOf)) {
                if (ti7Var != null) {
                    ti7Var.b(null);
                    return;
                }
                return;
            } else {
                crd crdVar = new crd();
                crdVar.channel = j1(j);
                z3 = z2;
                crdVar.for_news = z3;
                arrayList.add(Long.valueOf(j));
                nvdVar = crdVar;
            }
        } else {
            z3 = z2;
            brd brdVar = new brd();
            brdVar.channel = j1(j);
            brdVar.users.add(u1);
            nvdVar = brdVar;
        }
        final nvd nvdVar3 = nvdVar;
        getConnectionsManager().sendRequest(nvdVar3, new RequestDelegate() { // from class: qe7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ezc ezcVar;
                boolean z6;
                qzc qzcVar2;
                gj7 gj7Var;
                e eVar2;
                gj7 gj7Var2 = gj7.this;
                boolean z7 = T;
                b9c b9cVar = u1;
                long j2 = j;
                if (z7 && (b9cVar instanceof g9c)) {
                    nm.h3(new fh7(gj7Var2, j2, (byte) 11));
                }
                d8f d8fVar2 = d8fVar;
                Runnable runnable2 = runnable;
                qzc qzcVar3 = qzcVar;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        nm.h3(new d77(d8fVar2, runnable2, (byte) 21));
                        return;
                    }
                    if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        kcd kcdVar = new kcd();
                        kcdVar.updates = new jzc();
                        mgc mgcVar = new mgc();
                        mgcVar.user_id = qzcVar3.id;
                        mgcVar.premium_would_allow_invite = true;
                        mgcVar.premium_required_for_pm = true;
                        kcdVar.missing_invitees.add(mgcVar);
                        nm.h3(new kg7((Object) gj7Var2, (Object) d8fVar2, (Object) kcdVar, j2, (byte) 0));
                        return;
                    }
                    nm.h3(new gp0(d8fVar2, (byte) 10));
                    if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                        if (runnable2 != null) {
                            nm.h3(runnable2);
                            return;
                        }
                        return;
                    }
                    ti7 ti7Var2 = ti7Var;
                    e eVar3 = eVar;
                    TLMethod tLMethod = nvdVar3;
                    boolean z8 = z4;
                    if (ti7Var2 != null) {
                        lx6 lx6Var = new lx6(gj7Var2, ti7Var2, tL_error, eVar3, tLMethod, z7, z8);
                        gj7Var = gj7Var2;
                        eVar2 = eVar3;
                        nm.h3(lx6Var);
                    } else {
                        gj7Var = gj7Var2;
                        eVar2 = eVar3;
                    }
                    nm.h3(new lg7(gj7Var, ti7Var2, tL_error, eVar2, tLMethod, z7, z8, b9cVar, (byte) 0));
                    return;
                }
                kcd kcdVar2 = null;
                if (tLObject instanceof sad) {
                    ezcVar = ((sad) tLObject).updates;
                } else {
                    if (tLObject instanceof tad) {
                        nm.h3(new ng2(gj7Var2, (tad) tLObject, j2, (byte) 3));
                        return;
                    }
                    if (tLObject instanceof kcd) {
                        kcdVar2 = (kcd) tLObject;
                        ezcVar = kcdVar2.updates;
                    } else {
                        if (!(tLObject instanceof ezc)) {
                            tg4.d("unexpected " + tLObject + " in addUserToChat");
                            nm.h3(new gp0(d8fVar2, (byte) 11));
                            return;
                        }
                        ezcVar = (ezc) tLObject;
                    }
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= ezcVar.updates.size()) {
                        z6 = false;
                        break;
                    }
                    zsc zscVar = ezcVar.updates.get(i2);
                    if ((zscVar instanceof dwc) && (((dwc) zscVar).message.action instanceof rbc)) {
                        z6 = true;
                        break;
                    }
                    i2++;
                }
                gj7Var2.f4(ezcVar, false);
                if (kcdVar2 != null && !kcdVar2.missing_invitees.isEmpty()) {
                    nm.h3(new mg7((Object) gj7Var2, (Object) ezcVar, (Object) d8fVar2, (Object) kcdVar2, j2, (byte) 0));
                    return;
                }
                ezc ezcVar2 = ezcVar;
                if (z7) {
                    if (!z3 && !z6 && (b9cVar instanceof g9c)) {
                        gj7Var2.C0(j2, true);
                    }
                    nm.i3(new fh7(gj7Var2, j2, (byte) 14), 1000L);
                }
                if (z7 && (b9cVar instanceof g9c)) {
                    nm.h3(new fh7(gj7Var2, j2, (byte) 12));
                    qzcVar2 = qzcVar3;
                    gj7Var2.getMessagesStorage().X1(-j2, j2, new ArrayList(), null);
                } else {
                    qzcVar2 = qzcVar3;
                }
                if (runnable2 != null) {
                    nm.h3(new jg7(gj7Var2, ezcVar2, runnable2, (byte) 0));
                }
                if (d8fVar2 != null) {
                    nm.h3(new gp0(d8fVar2, (byte) 9));
                }
                if (n6f.D(qzcVar2) && !pe2.V(O0) && z6) {
                    nm.h3(new fh7(gj7Var2, j2, (byte) 13));
                }
            }
        });
    }

    public final void j0(tub tubVar, qzc qzcVar, tub tubVar2, int i) {
        long j = qzcVar != null ? qzcVar.id : tubVar2 != null ? tubVar2.id : 0L;
        if (i == 0) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xj7(messagesStorage, -tubVar.id, j, (byte) 3));
        }
        iqd iqdVar = new iqd();
        iqdVar.channel = k1(tubVar);
        iqdVar.participant = qzcVar != null ? q1(qzcVar) : o1(tubVar2);
        getConnectionsManager().sendRequest(iqdVar, new rv0((Object) this, (Object) tubVar, (Object) qzcVar, (Object) tubVar2, (byte) 11));
    }

    public final h2c j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, qzc qzcVar, tub tubVar) {
        if (qzcVar == null && tubVar == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.remove("dialog_bar_invite" + j);
        edit.commit();
        if (fj3.B(j)) {
            return;
        }
        u0e u0eVar = new u0e();
        if (qzcVar != null) {
            u0eVar.peer = n1(qzcVar.id);
        } else {
            u0eVar.peer = n1(-tubVar.id);
        }
        getConnectionsManager().sendRequest(u0eVar, new ag1((byte) 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.V.get(java.lang.Long.valueOf(r2)) == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j3(final int i, final long j, boolean z) {
        tyd tydVar;
        boolean z2 = this.u1.get(j, 0L) > 0;
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.q1;
        if (hashSet.contains(valueOf)) {
            return;
        }
        if (z || !z2) {
            hashSet.add(Long.valueOf(j));
            final long j2 = -j;
            final tub O0 = O0(Long.valueOf(j));
            if (pe2.T(O0)) {
                vqd vqdVar = new vqd();
                vqdVar.channel = k1(O0);
                f3(j, !z2);
                tydVar = vqdVar;
            } else {
                tyd tydVar2 = new tyd();
                tydVar2.chat_id = j;
                if (this.U.get(Long.valueOf(j2)) != null) {
                    tydVar = tydVar2;
                }
                t4(null, j2);
                tydVar = tydVar2;
            }
            int sendRequest = getConnectionsManager().sendRequest(tydVar, new RequestDelegate() { // from class: lh7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    gj7 gj7Var = gj7.this;
                    ConcurrentHashMap concurrentHashMap = gj7Var.V;
                    ConcurrentHashMap concurrentHashMap2 = gj7Var.U;
                    long j3 = j;
                    if (tL_error != null) {
                        nm.h3(new kf7(gj7Var, tL_error, j3, (byte) 1));
                        return;
                    }
                    pad padVar = (pad) tLObject;
                    gj7Var.getMessagesStorage().r1(padVar.users, padVar.chats, true, true);
                    gj7Var.getMessagesStorage().T1(padVar.full_chat, false);
                    deb S1 = gj7Var.S1();
                    nic nicVar = padVar.full_chat.stories;
                    long j4 = j2;
                    S1.p0(j4, nicVar);
                    sg2.e(gj7Var.currentAccount).p(-j3, padVar.full_chat.wallpaper);
                    if (pe2.T(O0)) {
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            num = Integer.valueOf(gj7Var.getMessagesStorage().V(j4, false));
                        }
                        concurrentHashMap2.put(Long.valueOf(j4), Integer.valueOf(Math.max(padVar.full_chat.read_inbox_max_id, num.intValue())));
                        if (padVar.full_chat.read_inbox_max_id > num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            gxc gxcVar = new gxc();
                            gxcVar.channel_id = j3;
                            vub vubVar = padVar.full_chat;
                            gxcVar.max_id = vubVar.read_inbox_max_id;
                            gxcVar.still_unread_count = vubVar.unread_count;
                            arrayList.add(gxcVar);
                            gj7Var.e4(arrayList, null, null, false, 0);
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(gj7Var.getMessagesStorage().V(j4, true));
                        }
                        concurrentHashMap.put(Long.valueOf(j4), Integer.valueOf(Math.max(padVar.full_chat.read_outbox_max_id, num2.intValue())));
                        if (padVar.full_chat.read_outbox_max_id > num2.intValue()) {
                            ArrayList arrayList2 = new ArrayList();
                            hxc hxcVar = new hxc();
                            hxcVar.channel_id = j3;
                            hxcVar.max_id = padVar.full_chat.read_outbox_max_id;
                            arrayList2.add(hxcVar);
                            gj7Var.e4(arrayList2, null, null, false, 0);
                        }
                    }
                    nm.h3(new ce2(gj7Var, j3, padVar, i, j4));
                }
            });
            if (i != 0) {
                getConnectionsManager().bindRequestToGuid(sendRequest, i);
            }
        }
    }

    public final void j4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h4((tub) arrayList.get(i), z);
        }
    }

    public final void j5(int i, long j) {
        if (i == 0) {
            this.d1 = j;
        } else if (i == 1) {
            this.e1 = j;
        } else if (i == 2) {
            this.f1 = j;
        }
    }

    public final void k(long j, qzc qzcVar, String str, e eVar, boolean z, Runnable runnable, ti7 ti7Var) {
        j(j, qzcVar, 0, str, eVar, z, runnable, ti7Var, null, false);
    }

    public final void k0(f6c f6cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (f6cVar != null) {
            a9e a9eVar = new a9e();
            a9eVar.id = new ArrayList<>();
            a9eVar.id.add(f6cVar);
            W0(e).e(f6cVar.id);
            getConnectionsManager().sendRequest(a9eVar, null);
            return;
        }
        qi7 W0 = W0(e);
        ArrayList arrayList = W0.b;
        if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
            W0.e(photo.id);
        }
        c9e c9eVar = new c9e();
        c9eVar.id = new f6c((byte) 1);
        qzc b2 = b2(Long.valueOf(getUserConfig().e()));
        if (b2 == null) {
            b2 = getUserConfig().f();
        }
        if (b2 == null) {
            return;
        }
        if (b2.photo != null) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xj7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
        }
        getNotificationCenter().k(yv7.l0, new Object[0]);
        getNotificationCenter().k(2, Integer.valueOf(A5));
        getConnectionsManager().sendRequest(c9eVar, new jd7(this, e, (byte) 4));
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        evd evdVar = new evd();
        evdVar.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(evdVar, new ag1((byte) 2));
        Utilities.d.b(new sd7(this, (byte) 27));
        B4();
    }

    public final void k3(qzc qzcVar, int i, boolean z, d8f d8fVar) {
        if (qzcVar != null) {
            HashSet hashSet = this.m1;
            if (d8fVar == null) {
                if (hashSet.contains(Long.valueOf(qzcVar.id))) {
                    return;
                }
                if (!z && this.n1.get(qzcVar.id) > 0) {
                    return;
                }
            }
            hashSet.add(Long.valueOf(qzcVar.id));
            nbe nbeVar = new nbe();
            nbeVar.id = u1(qzcVar);
            long j = qzcVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                t4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(nbeVar, new sf7(this, qzcVar, j, d8fVar, i)), i);
        }
    }

    public final boolean k4(SharedPreferences.Editor editor, long j, boolean z) {
        if (j <= 0 || v2(j) == z) {
            return false;
        }
        if (z) {
            editor.putBoolean("dialog_bar_spam" + j, true);
        } else {
            editor.remove("dialog_bar_spam" + j);
        }
        return true;
    }

    public final void k5(final long j, final qzc qzcVar, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final ti7 ti7Var) {
        if (qzcVar == null || tL_chatAdminRights == null) {
            return;
        }
        final tub O0 = O0(Long.valueOf(j));
        final boolean Y = pe2.Y(O0);
        if (pe2.T(O0)) {
            final jqd jqdVar = new jqd();
            jqdVar.channel = k1(O0);
            jqdVar.user_id = u1(qzcVar);
            jqdVar.admin_rights = tL_chatAdminRights;
            if (!TextUtils.isEmpty(str)) {
                jqdVar.rank = str;
            }
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: dg7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b = 0;
                    gj7 gj7Var = gj7.this;
                    if (tL_error == null) {
                        gj7Var.f4((ezc) tLObject, false);
                        nm.i3(new tg7(gj7Var, j, runnable, (byte) 0), 1000L);
                        return;
                    }
                    boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                    ti7 ti7Var2 = ti7Var;
                    if (equals) {
                        tub tubVar = O0;
                        if (!pe2.Y(tubVar) && pe2.y(3, tubVar)) {
                            nm.h3(new sg7((uv7) gj7Var, (Object) qzcVar, (Object) tubVar, (Object) ti7Var2, tL_error, (byte) 1));
                            return;
                        }
                    }
                    nm.h3(new ug7(gj7Var, tL_error, eVar, jqdVar, z, Y));
                    if (ti7Var2 != null) {
                        nm.h3(new vg7(ti7Var2, tL_error, b));
                    }
                }
            };
            if (qzcVar.bot || !z2) {
                getConnectionsManager().sendRequest(jqdVar, requestDelegate);
                return;
            } else {
                k(j, qzcVar, str2, eVar, true, new in6((Object) this, (Object) jqdVar, (Object) requestDelegate, (byte) 28), ti7Var);
                return;
            }
        }
        uwd uwdVar = new uwd();
        uwdVar.chat_id = j;
        uwdVar.user_id = u1(qzcVar);
        boolean z4 = z3 || tL_chatAdminRights.change_info || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || tL_chatAdminRights.pin_messages || tL_chatAdminRights.add_admins || tL_chatAdminRights.manage_call;
        uwdVar.is_admin = z4;
        yk3 yk3Var = new yk3(this, j, runnable, eVar, uwdVar, ti7Var);
        if (z4 || z2 || !TextUtils.isEmpty(str2)) {
            k(j, qzcVar, str2, eVar, true, new in6((Object) this, (Object) uwdVar, (Object) yk3Var, (byte) 29), ti7Var);
        } else {
            getConnectionsManager().sendRequest(uwdVar, yk3Var);
        }
    }

    public final void l(tub tubVar, e eVar, ArrayList arrayList, int i, ov2 ov2Var, ov2 ov2Var2, o28 o28Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        kcd kcdVar = new kcd();
        kcdVar.updates = new jzc();
        tub tubVar2 = tubVar;
        long j = tubVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            qzc qzcVar = (qzc) arrayList.get(i2);
            j(j, qzcVar, i, null, eVar, false, new d77(ov2Var, qzcVar, (byte) 24), new ln6(ov2Var2, qzcVar, (byte) 13), new we7(this, kcdVar, iArr, size, tubVar2, o28Var), false);
            p4(qzcVar, false, false);
            tubVar2 = tubVar;
        }
    }

    public final void l2(zie zieVar, yie yieVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        if (yieVar != null) {
            tL_theme = yieVar.r;
            str = yieVar.o;
        } else {
            tL_theme = zieVar.J;
            str = zieVar.e;
        }
        boolean z2 = yieVar == null && zieVar.h;
        boolean z3 = yieVar != null ? yieVar.q : zieVar.n;
        jld jldVar = new jld();
        jldVar.dark = z;
        if (tL_theme != null) {
            jldVar.format = "android";
            y8c y8cVar = new y8c();
            y8cVar.id = tL_theme.id;
            y8cVar.access_hash = tL_theme.access_hash;
            jldVar.theme = y8cVar;
        }
        byte b = 2;
        getConnectionsManager().sendRequest(jldVar, new ag1(b));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kld kldVar = new kld();
        l9c l9cVar = new l9c();
        l9cVar.slug = str;
        kldVar.wallpaper = l9cVar;
        u1d u1dVar = new u1d();
        kldVar.settings = u1dVar;
        u1dVar.blur = z2;
        u1dVar.motion = z3;
        getConnectionsManager().sendRequest(kldVar, new ag1(b));
    }

    public final void l3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        m3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, j3 != 0 ? i8 : 0, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void l4(long j, myb mybVar) {
        xo6 xo6Var = this.W;
        if (xo6Var.h(j) < 0) {
            if (!pe2.o0(this.currentAccount, j) || pe2.z(this.currentAccount, 24, j)) {
                sy6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                if (size > 0) {
                    yxb yxbVar = (yxb) arrayList.get(size - 1);
                    if (mybVar.date < fj3.i(yxbVar, mediaDataController.U(yxbVar.id, 0L))) {
                        return;
                    }
                }
                iyb iybVar = new iyb();
                iybVar.id = j;
                iybVar.draft = mybVar;
                iybVar.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                iybVar.flags = (j >= 0 || !pe2.T(O0(Long.valueOf(-j)))) ? 0 : 1;
                xo6Var.k(j, iybVar);
                arrayList.add(iybVar);
                o5(null);
            }
        }
    }

    public final void l5(v4d v4dVar) {
        this.w5 = v4dVar;
        int i = this.currentAccount;
        long j = v4dVar.hash;
        this.x5.g(i, null, v4dVar);
        getNotificationCenter().k(yv7.a6, new Object[0]);
    }

    public final void m(String str, boolean z) {
        wmd wmdVar = new wmd();
        wmdVar.flags |= 1;
        wmdVar.open_external_browser = z;
        wmdVar.url = str;
        getConnectionsManager().sendRequestTyped(wmdVar, new le7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            ni7[] ni7VarArr = this.Q;
            if (i >= ni7VarArr.length) {
                return p2();
            }
            if (w0(ni7VarArr[i])) {
                return true;
            }
            i++;
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(yv7.I5, Integer.valueOf(i));
    }

    public final void m3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, wne wneVar, long j4) {
        int i14;
        wne wneVar2;
        TLRPC.TL_forumTopic g;
        if (y21.a) {
            StringBuilder o = vs8.o(j, "load messages in chat ", " topic_id ");
            o.append(j3);
            o.append(" count ");
            o.append(i);
            o.append(" max_id ");
            o.append(i2);
            o.append(" cache ");
            o.append(z2);
            o.append(" mindate = ");
            i14 = i4;
            o.append(i14);
            o.append(" guid ");
            o.append(i5);
            o.append(" load_type ");
            o.append(i6);
            o.append(" last_message_id ");
            o.append(i7);
            o.append(" mode ");
            o.append(i8);
            o.append(" index ");
            o.append(i9);
            o.append(" firstUnread ");
            o.append(i10);
            o.append(" unread_count ");
            o.append(i11);
            o.append(" last_date ");
            o.append(i12);
            o.append(" queryFromServer ");
            o.append(z3);
            o.append(" isTopic ");
            o.append(z7);
            tg4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (y21.a && wneVar == null && i8 == 0) {
            wneVar2 = new wne("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            wneVar2 = wneVar;
        }
        if ((j3 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || fj3.B(j))) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new ek7(messagesStorage, wne.d(wneVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), wneVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        wne wneVar3 = wneVar2;
        tub O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            ztd ztdVar = new ztd();
            ztdVar.peer = n1(j);
            ztdVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(ztdVar, new w7f() { // from class: nf7
                @Override // w7f
                public final void a(Object obj, Object obj2) {
                    t7d t7dVar = (t7d) obj;
                    if (t7dVar == null || (t7dVar instanceof v7d)) {
                        return;
                    }
                    rcd rcdVar = new rcd();
                    ArrayList<tzb> arrayList = t7dVar.messages;
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        tzb tzbVar = arrayList.get(i15);
                        i15++;
                        rcdVar.messages.add(u74.b(tzbVar));
                    }
                    gj7.this.b4(rcdVar, rcdVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                }
            }), i5);
            return;
        }
        if (i8 == 5) {
            pzd pzdVar = new pzd();
            pzdVar.shortcut_id = (int) j3;
            pzdVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(pzdVar, new of7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
            return;
        }
        if (j3 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                a0e a0eVar = new a0e();
                a0eVar.peer = n1(j);
                a0eVar.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(a0eVar, new of7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!pe2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final izd izdVar = new izd();
                p5c n1 = n1(j);
                e3c e3cVar = new e3c();
                e3cVar.peer = n1;
                izdVar.peers.add(e3cVar);
                getConnectionsManager().sendRequest(izdVar, new RequestDelegate() { // from class: qf7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        gj7 gj7Var = gj7.this;
                        int i15 = i5;
                        if (tLObject == null) {
                            nm.h3(new ua6(gj7Var, i15, izdVar, tL_error, (byte) 9));
                            return;
                        }
                        vcd vcdVar = (vcd) tLObject;
                        if (vcdVar.dialogs.isEmpty()) {
                            return;
                        }
                        yxb yxbVar = vcdVar.dialogs.get(0);
                        if (yxbVar.top_message != 0) {
                            fbd fbdVar = new fbd();
                            fbdVar.chats = vcdVar.chats;
                            fbdVar.users = vcdVar.users;
                            fbdVar.dialogs = vcdVar.dialogs;
                            fbdVar.messages = vcdVar.messages;
                            gj7Var.getMessagesStorage().i1(fbdVar, 2);
                        }
                        gj7Var.m3(j, j2, z, i, i2, i3, false, i4, i15, i6, yxbVar.top_message, 0, j3, i9, i10, yxbVar.unread_count, i12, z3, yxbVar.unread_mentions_count, false, z6, z7, null, 0L);
                    }
                });
                return;
            }
            vyd vydVar = new vyd();
            vydVar.peer = n1(j);
            if (i6 == 4) {
                vydVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                vydVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                vydVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                vydVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && pe2.T(O0)) {
                vydVar.add_offset = -1;
                vydVar.limit++;
            }
            vydVar.limit = i;
            vydVar.offset_id = i2;
            vydVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(vydVar, new pf7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, vydVar, (byte) 2)), i5);
            return;
        }
        if (i8 == 3 || pe2.p0(O0)) {
            yzd yzdVar = new yzd();
            yzdVar.peer = n1(j3);
            if (pe2.p0(O0)) {
                yzdVar.parent_peer = n1(j);
            }
            if (i6 == 4) {
                yzdVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                yzdVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                yzdVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                yzdVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && pe2.T(O0)) {
                yzdVar.add_offset = -1;
                yzdVar.limit++;
            }
            yzdVar.limit = i;
            yzdVar.offset_id = i2;
            yzdVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(yzdVar, new pf7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, yzdVar, (byte) 0)), i5);
            return;
        }
        if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            m3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, wneVar3, 0L);
            return;
        }
        if (i8 == 0) {
            tzd tzdVar = new tzd();
            tzdVar.peer = n1(j);
            tzdVar.msg_id = (int) j3;
            tzdVar.offset_date = i3;
            if (i6 == 4) {
                tzdVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                tzdVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                tzdVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                tzdVar.add_offset = (-i) + 10;
            } else if (j < 0 && i2 != 0 && pe2.T(O0)) {
                tzdVar.add_offset = -1;
                tzdVar.limit++;
            }
            tzdVar.limit = i;
            tzdVar.offset_id = i2;
            tzdVar.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tzdVar, new pf7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, tzdVar)), i5);
        }
    }

    public final void m4(TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (encryptedChat == null) {
            return;
        }
        int i = encryptedChat.id;
        ConcurrentHashMap concurrentHashMap = this.c;
        if (z) {
            concurrentHashMap.putIfAbsent(Integer.valueOf(i), encryptedChat);
        } else {
            concurrentHashMap.put(Integer.valueOf(i), encryptedChat);
        }
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            yxb yxbVar = (yxb) arrayList.get(i);
            if (yxbVar.peer != null && (yxbVar.notify_settings instanceof iic)) {
                ly7 ly7Var = getNotificationsController().k0;
                ly7Var.getClass();
                long G1 = xa7.G1(yxbVar.peer);
                if ((yxbVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(ss6.n(G1, "silent_"), yxbVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ly7Var.a);
                hic hicVar = yxbVar.notify_settings;
                if ((hicVar.flags & 4) == 0) {
                    edit.remove("notify2_" + G1);
                } else if (hicVar.mute_until <= connectionsManager.getCurrentTime()) {
                    edit.putInt("notify2_" + G1, 0);
                } else if (yxbVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                    edit.putInt("notify2_" + G1, 2);
                    yxbVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                } else {
                    edit.putInt("notify2_" + G1, 3);
                    edit.putInt(ss6.n(G1, "notifyuntil_"), yxbVar.notify_settings.mute_until);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new ee7(this, i, (byte) 1));
        if (sparseArray != null) {
            nm.h3(new ti6((Object) this, j, (Object) sparseArray, (byte) 4));
        }
    }

    public final p5c n1(long j) {
        if (j == getUserConfig().e()) {
            return new y5c();
        }
        if (j >= 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.access_hash == 0) {
                long j2 = b2.fromMessageDialogId;
                if (j2 != 0 && j2 != j && b2.fromMessageId != 0) {
                    a6c a6cVar = new a6c();
                    a6cVar.user_id = j;
                    a6cVar.peer = n1(b2.fromMessageDialogId);
                    a6cVar.msg_id = b2.fromMessageId;
                    return a6cVar;
                }
            }
            z5c z5cVar = new z5c();
            z5cVar.user_id = j;
            if (b2 != null) {
                z5cVar.access_hash = b2.access_hash;
            }
            return z5cVar;
        }
        long j3 = -j;
        tub O0 = O0(Long.valueOf(j3));
        if (!pe2.T(O0)) {
            v5c v5cVar = new v5c();
            v5cVar.chat_id = j3;
            return v5cVar;
        }
        if (O0 != null && O0.access_hash == 0) {
            long j4 = O0.fromMessageDialogId;
            if (j4 != 0 && j4 != j && O0.fromMessageId != 0) {
                s5c s5cVar = new s5c();
                s5cVar.channel_id = j3;
                s5cVar.peer = n1(O0.fromMessageDialogId);
                s5cVar.msg_id = O0.fromMessageId;
                return s5cVar;
            }
        }
        r5c r5cVar = new r5c();
        r5cVar.channel_id = j3;
        r5cVar.access_hash = O0.access_hash;
        return r5cVar;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(qzc qzcVar, tub tubVar, boolean z) {
        long j;
        if (qzcVar != null) {
            j = qzcVar.id;
        } else if (tubVar == null) {
            return;
        } else {
            j = -tubVar.id;
        }
        xo6 xo6Var = this.p0;
        if (xo6Var.h(j) < 0) {
            if (y21.a) {
                tg4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (y21.a) {
                    tg4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            xo6Var.k(j, Boolean.TRUE);
            jzd jzdVar = new jzd();
            if (qzcVar != null) {
                jzdVar.peer = n1(qzcVar.id);
            } else {
                jzdVar.peer = n1(-tubVar.id);
            }
            getConnectionsManager().sendRequest(jzdVar, new jd7(this, j, (byte) 17));
        }
    }

    public final void n4(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m4((TLRPC.EncryptedChat) arrayList.get(i), true);
        }
    }

    public final boolean n5() {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            return this.k5.sensitive_enabled;
        }
        Set set = this.Q3;
        return set == null || set.contains("sensitive");
    }

    public final void o(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            yxb yxbVar = (yxb) arrayList.get(i);
            if (yxbVar instanceof iyb) {
                cic cicVar = yxbVar.peer;
                if (cicVar instanceof tic) {
                    long j = cicVar.user_id;
                    if (v2(j) != yxbVar.spam) {
                        if (editor == null) {
                            editor = this.c4.edit();
                        }
                        k4(editor, j, yxbVar.spam);
                        if (yxbVar.spam) {
                            editor.remove("dialog_bar_vis3" + j);
                        }
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(Long.valueOf(j));
                    }
                }
            }
        }
        if (editor != null) {
            editor.apply();
        }
        if (arrayList2 != null) {
            nm.h3(new pd7(this, arrayList2, (byte) 3));
        }
    }

    public final void o0(boolean z) {
        rzc c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().q2(c2, false);
            if (z) {
                umd umdVar = new umd();
                umdVar.enabled = false;
                getConnectionsManager().sendRequest(umdVar, null);
            }
        }
    }

    public final void o2(int i, long j) {
        if (this.m1.contains(Long.valueOf(j))) {
            return;
        }
        LongSparseLongArray longSparseLongArray = this.n1;
        int indexOfKey = longSparseLongArray.indexOfKey(j);
        if (indexOfKey >= 0) {
            longSparseLongArray.removeAt(indexOfKey);
        }
        k3(b2(Long.valueOf(j)), i, true, null);
    }

    public final void o3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            byte b = 0;
            if (getUserConfig().j().getBoolean("2pinnedDialogsLoaded" + i, false)) {
                return;
            }
            sparseIntArray.put(i, 1);
            kzd kzdVar = new kzd();
            kzdVar.folder_id = i;
            getConnectionsManager().sendRequest(kzdVar, new ie7(this, i, b));
        }
    }

    public final void o4(long j, ne2 ne2Var) {
        this.i1.k(ne2Var.b.id, ne2Var);
        this.j1.k(j, ne2Var);
        vub P0 = P0(j);
        if (P0 != null) {
            P0.call = ne2Var.h(ne2Var.a);
        }
        getNotificationCenter().k(yv7.x2, Long.valueOf(j), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
        j3(0, j, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x031c, code lost:
    
        if (r6 < r29.R) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04d6, code lost:
    
        if ((r3 > r19 ? pe2.v0(r2, w1(r2).b2(java.lang.Long.valueOf(r3))) : pe2.X(r2, w1(r2).O0(java.lang.Long.valueOf(-r3)))) == false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o5(xo6 xo6Var) {
        boolean z;
        TLRPC.EncryptedChat c1;
        tub O0;
        ArrayList arrayList;
        TLRPC.EncryptedChat c12;
        qzc f;
        yxb yxbVar;
        long j;
        long j2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        tub tubVar;
        boolean z2;
        boolean z3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Message message;
        int i;
        tub O02;
        LongSparseIntArray longSparseIntArray;
        xo6 xo6Var2;
        LongSparseIntArray longSparseIntArray2;
        if (xo6Var == null && a.x) {
            return;
        }
        this.I.clear();
        this.J.clear();
        this.L.clear();
        this.K.clear();
        this.M.clear();
        this.P.clear();
        this.N.clear();
        this.O.clear();
        this.H.clear();
        xo6 xo6Var3 = this.W;
        LongSparseIntArray longSparseIntArray3 = this.P4;
        longSparseIntArray3.clear();
        LongSparseIntArray longSparseIntArray4 = this.Q4;
        longSparseIntArray4.clear();
        xo6 xo6Var4 = this.S4;
        xo6Var4.b();
        LongSparseIntArray longSparseIntArray5 = this.R4;
        longSparseIntArray5.clear();
        ArrayList arrayList2 = this.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= size) {
                break;
            }
            yxb yxbVar2 = (yxb) arrayList2.get(i2);
            if (yxbVar2 instanceof jyb) {
                long j3 = yxbVar2.community_id;
                tub O03 = O0(Long.valueOf(j3));
                if ((O03 == null || O03.collapsed_in_dialogs) && xo6Var4.f(j3) == null) {
                    xo6Var4.k(j3, yxbVar2);
                    i2++;
                } else {
                    arrayList2.remove(i2);
                    i2--;
                    size--;
                    i2++;
                }
            } else {
                long j4 = yxbVar2.id;
                if (j4 < 0) {
                    tub O04 = O0(Long.valueOf(-j4));
                    if (pe2.Y(O04)) {
                        arrayList2.remove(i2);
                        i2--;
                        size--;
                    } else if (pe2.X(this.currentAccount, O04)) {
                        long j5 = O04.linked_community_id;
                        longSparseIntArray3.put(j5, Math.max(longSparseIntArray3.get(j5), yxbVar2.last_message_date));
                        longSparseIntArray4.put(j5, X0(yxbVar2) + longSparseIntArray4.get(j5));
                        if (yxbVar2.unread_mark) {
                            longSparseIntArray5.put(j5, 1);
                        }
                    }
                } else if (j4 > 0) {
                    qzc b2 = b2(Long.valueOf(j4));
                    if (pe2.v0(this.currentAccount, b2)) {
                        long j6 = b2.linked_community_id;
                        longSparseIntArray3.put(j6, Math.max(longSparseIntArray3.get(j6), yxbVar2.last_message_date));
                        longSparseIntArray4.put(j6, X0(yxbVar2) + longSparseIntArray4.get(j6));
                        if (yxbVar2.unread_mark) {
                            longSparseIntArray5.put(j6, 1);
                        }
                    }
                }
                i2++;
            }
        }
        long j7 = 0;
        int size2 = longSparseIntArray3.size();
        int i3 = 0;
        fbd fbdVar = null;
        while (i3 < size2) {
            boolean z4 = z;
            long keyAt = longSparseIntArray3.keyAt(i3);
            int valueAt = longSparseIntArray3.valueAt(i3);
            long j8 = j7;
            int i4 = longSparseIntArray4.get(keyAt);
            boolean z6 = longSparseIntArray5.get(keyAt) > 0 ? z4 : false;
            LongSparseIntArray longSparseIntArray6 = longSparseIntArray3;
            yxb yxbVar3 = (yxb) xo6Var4.f(keyAt);
            if (yxbVar3 != null) {
                yxbVar3.unread_count = i4;
                yxbVar3.last_message_date = valueAt;
                yxbVar3.unread_mark = z6;
                longSparseIntArray = longSparseIntArray4;
                xo6Var2 = xo6Var4;
                longSparseIntArray2 = longSparseIntArray5;
            } else {
                longSparseIntArray = longSparseIntArray4;
                long j9 = -keyAt;
                xo6Var2 = xo6Var4;
                yxb yxbVar4 = (yxb) xo6Var3.f(j9);
                longSparseIntArray2 = longSparseIntArray5;
                if (yxbVar4 instanceof jyb) {
                    yxbVar4.unread_count = i4;
                    yxbVar4.last_message_date = valueAt;
                    yxbVar4.unread_mark = z6;
                    arrayList2.add(yxbVar4);
                } else {
                    jyb jybVar = new jyb();
                    jybVar.community_id = keyAt;
                    if (yxbVar4 != null) {
                        jybVar.pinned = yxbVar4.pinned;
                        jybVar.pinnedNum = yxbVar4.pinnedNum;
                        jybVar.notify_settings = yxbVar4.notify_settings;
                    } else {
                        jybVar.notify_settings = new iic();
                    }
                    jybVar.unread_mark = z6;
                    jybVar.last_message_date = valueAt;
                    jybVar.unread_count = i4;
                    fj3.w(jybVar);
                    xo6Var3.k(j9, jybVar);
                    arrayList2.add(jybVar);
                    if (yxbVar4 == null) {
                        if (fbdVar == null) {
                            fbdVar = new fbd();
                        }
                        fbdVar.dialogs.add(jybVar);
                    }
                }
            }
            i3++;
            z = z4;
            j7 = j8;
            longSparseIntArray4 = longSparseIntArray;
            longSparseIntArray3 = longSparseIntArray6;
            longSparseIntArray5 = longSparseIntArray2;
            xo6Var4 = xo6Var2;
        }
        boolean z7 = z;
        long j10 = j7;
        if (fbdVar != null) {
            getMessagesStorage().i1(fbdVar, 2);
        }
        for (int i5 = 0; i5 < this.w.size(); i5++) {
            ArrayList arrayList3 = (ArrayList) this.w.valueAt(i5);
            if (arrayList3 != null) {
                arrayList3.clear();
            }
        }
        for (int i6 = 0; i6 < this.x.m(); i6++) {
            ArrayList arrayList4 = (ArrayList) this.x.n(i6);
            if (arrayList4 != null) {
                arrayList4.clear();
            }
        }
        long e = getUserConfig().e();
        ni7[] ni7VarArr = this.Q;
        if (ni7VarArr[0] != null || ni7VarArr[z7 ? 1 : 0] != null) {
            int i7 = 0;
            while (true) {
                ni7[] ni7VarArr2 = this.Q;
                if (i7 >= ni7VarArr2.length) {
                    break;
                }
                ni7 ni7Var = ni7VarArr2[i7];
                this.x4 = ni7Var;
                if (ni7Var != null) {
                    ArrayList arrayList5 = ni7Var.k;
                    ArrayList arrayList6 = ni7Var.l;
                    arrayList5.clear();
                    arrayList6.clear();
                    boolean w0 = w0(this.x4);
                    try {
                        Collections.sort(this.y, this.y4);
                    } catch (Exception e2) {
                        tg4.g(e2, z7);
                    }
                    int size3 = this.y.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        yxb yxbVar5 = (yxb) this.y.get(i8);
                        boolean z8 = yxbVar5 instanceof jyb;
                        if ((yxbVar5 instanceof iyb) || z8) {
                            long j11 = yxbVar5.id;
                            if (!z8 || (O0 = O0(Long.valueOf(-j11))) == null || O0.collapsed_in_dialogs) {
                                if (fj3.B(j11) && (c1 = c1(Integer.valueOf((int) (j11 & 4294967295L)))) != null) {
                                    j11 = c1.user_id;
                                }
                                if (this.x4.b(getAccountInstance(), j11, yxbVar5, w0 && E2(yxbVar5, j11))) {
                                    if (x(yxbVar5)) {
                                        arrayList6.add(yxbVar5);
                                    }
                                    arrayList5.add(yxbVar5);
                                }
                            }
                        }
                    }
                    I3(this.x4, arrayList5);
                }
                i7++;
                z7 = true;
            }
        }
        try {
            Collections.sort(this.y, this.z4);
        } catch (Exception unused) {
        }
        this.w2 = true;
        yxb yxbVar6 = this.v2;
        if (yxbVar6 != null) {
            long j12 = yxbVar6.id;
            if (j12 < j10 && (O02 = O0(Long.valueOf(-j12))) != null && !O02.left) {
                this.w2 = false;
            }
        }
        int size4 = this.y.size();
        boolean z9 = false;
        int i9 = 0;
        while (i9 < size4) {
            yxb yxbVar7 = (yxb) this.y.get(i9);
            if (yxbVar7 instanceof iyb) {
                ArrayList arrayList7 = (ArrayList) this.X.f(yxbVar7.id);
                if (arrayList7 != null) {
                    int i10 = Integer.MIN_VALUE;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        xa7 xa7Var = (xa7) arrayList7.get(i11);
                        if (xa7Var != null && (message = xa7Var.k) != null && (i = message.date) > i10) {
                            i10 = i;
                        }
                    }
                    if (i10 > Integer.MIN_VALUE) {
                    }
                }
                if (!fj3.B(yxbVar7.id)) {
                    this.I.add(yxbVar7);
                    boolean x = fj3.x(yxbVar7);
                    long j13 = yxbVar7.id;
                    if (x) {
                        tub O05 = O0(Long.valueOf(-j13));
                        if (O05 != null && ((z2 = O05.creator) || (((z3 = O05.megagroup) && (((tL_chatAdminRights3 = O05.admin_rights) != null && (tL_chatAdminRights3.post_messages || tL_chatAdminRights3.add_admins)) || (tL_chatBannedRights = O05.default_banned_rights) == null || !tL_chatBannedRights.invite_users)) || (!z3 && (tL_chatAdminRights2 = O05.admin_rights) != null && tL_chatAdminRights2.add_admins)))) {
                            if (!z2) {
                                boolean z10 = O05.megagroup;
                                TLRPC.TL_chatAdminRights tL_chatAdminRights4 = O05.admin_rights;
                                if (!z10 ? tL_chatAdminRights4 == null : tL_chatAdminRights4 == null) {
                                    this.J.add(yxbVar7);
                                }
                            }
                            if (O05.megagroup) {
                                this.L.add(yxbVar7);
                            } else {
                                this.K.add(yxbVar7);
                            }
                        }
                        if (O05 == null || !O05.megagroup) {
                            this.M.add(yxbVar7);
                        } else {
                            this.P.add(yxbVar7);
                        }
                    } else if (j13 < j10) {
                        if (xo6Var == null || (tubVar = (tub) xo6Var.f(-j13)) == null || tubVar.migrated_to == null) {
                            tub O06 = O0(Long.valueOf(-yxbVar7.id));
                            if (O06 != null && (((tL_chatAdminRights = O06.admin_rights) != null && (tL_chatAdminRights.add_admins || tL_chatAdminRights.invite_users)) || O06.creator)) {
                                if (O06.creator) {
                                    this.L.add(yxbVar7);
                                } else {
                                    this.J.add(yxbVar7);
                                }
                            }
                            this.P.add(yxbVar7);
                        } else {
                            this.y.remove(i9);
                            i9--;
                            size4--;
                        }
                    } else if (j13 != e) {
                        this.N.add(yxbVar7);
                        if (!n6f.A(yxbVar7.id) && yxbVar7.id != 489000) {
                            this.O.add(yxbVar7);
                        }
                    }
                }
                if (x(yxbVar7) && yxbVar7.folder_id == 0) {
                    long j14 = yxbVar7.id;
                    ArrayList arrayList8 = this.H;
                    if (j14 == e) {
                        arrayList8.add(0, yxbVar7);
                        z9 = true;
                    } else {
                        arrayList8.add(yxbVar7);
                    }
                }
                boolean z11 = z9;
                if (!H2(yxbVar7.id) && (X0(yxbVar7) != 0 || yxbVar7.unread_mark)) {
                    t2(yxbVar7.id, 0L, null);
                }
                yxbVar = this.v2;
                if (yxbVar == null && yxbVar7.id == yxbVar.id && this.w2) {
                    this.y.remove(i9);
                    i9--;
                    size4--;
                } else {
                    xo6 xo6Var5 = this.x;
                    j = yxbVar7.id;
                    if (j <= j10) {
                        qzc b22 = b2(Long.valueOf(j));
                        if (b22 != null) {
                            j2 = b22.linked_community_id;
                            if (j2 != j10) {
                                ArrayList arrayList9 = (ArrayList) xo6Var5.f(j2);
                                if (arrayList9 == null) {
                                    arrayList9 = ss6.s(xo6Var5, j2);
                                }
                                arrayList9.add(yxbVar7);
                                int i12 = this.currentAccount;
                                long j15 = yxbVar7.id;
                            }
                        }
                        d(-1, yxbVar7);
                    } else {
                        tub O07 = O0(Long.valueOf(-j));
                        if (O07 != null) {
                            j2 = O07.linked_community_id;
                            if (j2 != j10) {
                            }
                        }
                        d(-1, yxbVar7);
                    }
                }
                z9 = z11;
            } else {
                if (yxbVar7 instanceof jyb) {
                    tub O08 = O0(Long.valueOf(-yxbVar7.id));
                    if (O08 != null && O08.collapsed_in_dialogs) {
                        this.H.add(yxbVar7);
                    }
                }
                boolean z112 = z9;
                if (!H2(yxbVar7.id)) {
                    t2(yxbVar7.id, 0L, null);
                }
                yxbVar = this.v2;
                if (yxbVar == null) {
                }
                xo6 xo6Var52 = this.x;
                j = yxbVar7.id;
                if (j <= j10) {
                }
                z9 = z112;
            }
            i9++;
        }
        yxb yxbVar8 = this.v2;
        if (yxbVar8 != null && this.w2) {
            this.y.add(0, yxbVar8);
            d(-2, this.v2);
        }
        if (!z9 && (f = getUserConfig().f()) != null) {
            iyb iybVar = new iyb();
            iybVar.id = f.id;
            iybVar.notify_settings = new iic();
            tic ticVar = new tic();
            iybVar.peer = ticVar;
            ticVar.user_id = f.id;
            this.H.add(0, iybVar);
        }
        for (int i13 = 0; i13 < this.w.size(); i13++) {
            int keyAt2 = this.w.keyAt(i13);
            if (((ArrayList) this.w.valueAt(i13)).isEmpty()) {
                this.w.remove(keyAt2);
            }
        }
        for (int i14 = 0; i14 < this.x.m(); i14++) {
            long j16 = this.x.j(i14);
            if (((ArrayList) this.x.n(i14)).isEmpty()) {
                this.x.l(j16);
            }
        }
        this.m0 = this.w.get(1, null) != null;
        int i15 = 0;
        while (true) {
            ni7[] ni7VarArr3 = this.Q;
            if (i15 >= ni7VarArr3.length) {
                break;
            }
            ni7 ni7Var2 = ni7VarArr3[i15];
            if (y2(ni7Var2)) {
                ArrayList arrayList10 = ni7Var2.k;
                for (int size5 = arrayList10.size() - 1; size5 >= 0; size5--) {
                    yxb yxbVar9 = (yxb) arrayList10.get(size5);
                    if (!w2(yxbVar9)) {
                        if (!E2(yxbVar9, (!fj3.B(yxbVar9.id) || (c12 = c1(Integer.valueOf((int) (yxbVar9.id & 4294967295L)))) == null) ? yxbVar9.id : c12.user_id)) {
                            arrayList10.remove(size5);
                        }
                    }
                }
            }
            i15++;
        }
        this.w4.clear();
        if (!p2() || (arrayList = (ArrayList) this.w.get(0)) == null) {
            return;
        }
        int size6 = arrayList.size();
        for (int i16 = 0; i16 < size6; i16++) {
            yxb yxbVar10 = (yxb) arrayList.get(i16);
            if ((yxbVar10 instanceof kyb) || w2(yxbVar10) || E2(yxbVar10, yxbVar10.id)) {
                this.w4.add(yxbVar10);
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            evc evcVar = (evc) arrayList.get(i);
            int size2 = evcVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                q0c q0cVar = evcVar.folder_peers.get(i2);
                yxb yxbVar = (yxb) this.W.f(fj3.n(q0cVar.peer));
                if (yxbVar != null) {
                    int i3 = yxbVar.folder_id;
                    int i4 = q0cVar.folder_id;
                    if (i3 != i4) {
                        yxbVar.pinned = false;
                        yxbVar.pinnedNum = 0;
                        yxbVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().M1(((evc) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().v1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new dl7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final p5c p1(cic cicVar) {
        if (cicVar instanceof ric) {
            v5c v5cVar = new v5c();
            v5cVar.chat_id = cicVar.chat_id;
            return v5cVar;
        }
        if (!(cicVar instanceof pic)) {
            qzc b2 = b2(Long.valueOf(cicVar.user_id));
            if (b2 == null || b2.access_hash != 0 || b2.fromMessageDialogId == 0 || b2.fromMessageId == 0) {
                z5c z5cVar = new z5c();
                z5cVar.user_id = cicVar.user_id;
                if (b2 != null) {
                    z5cVar.access_hash = b2.access_hash;
                }
                return z5cVar;
            }
            a6c a6cVar = new a6c();
            a6cVar.user_id = cicVar.user_id;
            a6cVar.peer = n1(b2.fromMessageDialogId);
            a6cVar.msg_id = b2.fromMessageId;
            return a6cVar;
        }
        tub O0 = O0(Long.valueOf(cicVar.channel_id));
        if (O0 != null && O0.access_hash == 0) {
            long j = O0.fromMessageDialogId;
            if (j != 0 && j != cicVar.channel_id && O0.fromMessageId != 0) {
                s5c s5cVar = new s5c();
                s5cVar.channel_id = cicVar.channel_id;
                s5cVar.peer = n1(O0.fromMessageDialogId);
                s5cVar.msg_id = O0.fromMessageId;
                return s5cVar;
            }
        }
        r5c r5cVar = new r5c();
        r5cVar.channel_id = cicVar.channel_id;
        if (O0 != null) {
            r5cVar.access_hash = O0.access_hash;
        }
        return r5cVar;
    }

    public final boolean p2() {
        return this.L0.size() > 1 && this.u4.contains(0);
    }

    public final void p3(boolean z, a81 a81Var) {
        if (a81Var != null) {
            this.C4 = a81Var;
        }
        if (getUserConfig().o()) {
            if (z) {
                getUserConfig().T = false;
                getUserConfig().u(false);
            } else if (getUserConfig().T) {
                return;
            }
            getConnectionsManager().sendRequest(new wxd((byte) 1), new ld7(this, (byte) 19));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p4(qzc qzcVar, boolean z, boolean z2) {
        boolean z3;
        qzc qzcVar2;
        ConcurrentHashMap concurrentHashMap;
        n0d n0dVar;
        n0d n0dVar2;
        long j;
        int i;
        String str;
        int i2;
        String str2;
        if (qzcVar != null) {
            byte b = 1;
            if (z) {
                long j2 = qzcVar.id;
                if (j2 / 1000 != 333 && j2 != 777000) {
                    z3 = true;
                    Long valueOf = Long.valueOf(qzcVar.id);
                    ConcurrentHashMap concurrentHashMap2 = this.d;
                    qzcVar2 = (qzc) concurrentHashMap2.get(valueOf);
                    if (qzcVar2 == qzcVar || z2) {
                        concurrentHashMap = this.e;
                        if (qzcVar2 != null && !TextUtils.isEmpty(qzcVar2.username)) {
                            concurrentHashMap.remove(qzcVar2.username.toLowerCase());
                        }
                        if (qzcVar2 != null && qzcVar2.usernames != null) {
                            for (i2 = 0; i2 < qzcVar2.usernames.size(); i2++) {
                                g1d g1dVar = qzcVar2.usernames.get(i2);
                                if (g1dVar != null && (str2 = g1dVar.username) != null) {
                                    concurrentHashMap.remove(str2.toLowerCase());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(qzcVar.username)) {
                            concurrentHashMap.put(qzcVar.username.toLowerCase(), qzcVar);
                        }
                        if (qzcVar.usernames != null) {
                            for (int i3 = 0; i3 < qzcVar.usernames.size(); i3++) {
                                g1d g1dVar2 = qzcVar.usernames.get(i3);
                                if (g1dVar2 != null && (str = g1dVar2.username) != null && g1dVar2.active) {
                                    concurrentHashMap.put(str.toLowerCase(), qzcVar);
                                }
                            }
                        }
                        E5(qzcVar.id, qzcVar.emoji_status);
                        if (qzcVar2 != null && qzcVar2.access_hash == 0) {
                            j = qzcVar.fromMessageDialogId;
                            if (j != 0 && (i = qzcVar.fromMessageId) != 0) {
                                qzcVar2.fromMessageDialogId = j;
                                qzcVar2.fromMessageId = i;
                            }
                        }
                        if (!qzcVar.min) {
                            if (qzcVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(qzcVar.id), qzcVar);
                                return false;
                            }
                            if (!z3) {
                                e2().b(qzcVar2, qzcVar);
                                if (qzcVar.bot) {
                                    String str3 = qzcVar.username;
                                    if (str3 != null) {
                                        qzcVar2.username = str3;
                                        qzcVar2.flags |= 8;
                                    } else {
                                        qzcVar2.flags &= -9;
                                        qzcVar2.username = null;
                                    }
                                }
                                if (qzcVar.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                                    if (userProfilePhoto != null) {
                                        qzcVar2.photo = userProfilePhoto;
                                        qzcVar2.flags |= 32;
                                        return false;
                                    }
                                    qzcVar2.flags &= -33;
                                    qzcVar2.photo = null;
                                    return false;
                                }
                            }
                        } else if (!z3) {
                            concurrentHashMap2.put(Long.valueOf(qzcVar.id), qzcVar);
                            if (qzcVar.id == getUserConfig().e()) {
                                getUserConfig().v(qzcVar);
                                getUserConfig().u(true);
                            }
                            e2().b(qzcVar2, qzcVar);
                            if (qzcVar.bot) {
                                Long valueOf2 = Long.valueOf(qzcVar.id);
                                ConcurrentHashMap concurrentHashMap3 = this.o1;
                                Integer num = (Integer) concurrentHashMap3.get(valueOf2);
                                if (num != null && qzcVar.bot_info_version > num.intValue()) {
                                    concurrentHashMap3.put(Long.valueOf(qzcVar.id), Integer.valueOf(qzcVar.bot_info_version));
                                    nm.h3(new zd7(this, qzcVar, b));
                                }
                            }
                            if (qzcVar2 != null && (n0dVar = qzcVar.status) != null && (n0dVar2 = qzcVar2.status) != null && n0dVar.expires != n0dVar2.expires) {
                                return true;
                            }
                        } else {
                            if (qzcVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(qzcVar.id), qzcVar);
                                return false;
                            }
                            if (qzcVar2.min) {
                                if (qzcVar2.bot) {
                                    String str4 = qzcVar2.username;
                                    if (str4 != null) {
                                        qzcVar.username = str4;
                                        qzcVar.flags |= 8;
                                    } else {
                                        qzcVar.flags &= -9;
                                        qzcVar.username = null;
                                    }
                                }
                                if (qzcVar2.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto2 = qzcVar2.photo;
                                    if (userProfilePhoto2 != null) {
                                        qzcVar.photo = userProfilePhoto2;
                                        qzcVar.flags |= 32;
                                    } else {
                                        qzcVar.flags &= -33;
                                        qzcVar.photo = null;
                                    }
                                }
                                concurrentHashMap2.put(Long.valueOf(qzcVar.id), qzcVar);
                            }
                        }
                    }
                }
            }
            z3 = false;
            Long valueOf3 = Long.valueOf(qzcVar.id);
            ConcurrentHashMap concurrentHashMap22 = this.d;
            qzcVar2 = (qzc) concurrentHashMap22.get(valueOf3);
            if (qzcVar2 == qzcVar) {
            }
            concurrentHashMap = this.e;
            if (qzcVar2 != null) {
                concurrentHashMap.remove(qzcVar2.username.toLowerCase());
            }
            if (qzcVar2 != null) {
                while (i2 < qzcVar2.usernames.size()) {
                }
            }
            if (!TextUtils.isEmpty(qzcVar.username)) {
            }
            if (qzcVar.usernames != null) {
            }
            E5(qzcVar.id, qzcVar.emoji_status);
            if (qzcVar2 != null) {
                j = qzcVar.fromMessageDialogId;
                if (j != 0) {
                    qzcVar2.fromMessageDialogId = j;
                    qzcVar2.fromMessageId = i;
                }
            }
            if (!qzcVar.min) {
            }
        }
        return false;
    }

    public final boolean p5() {
        return !this.r4.e3.f;
    }

    public final void q(ArrayList arrayList, ArrayList arrayList2, vic vicVar) {
        this.A3 = arrayList != null ? new HashSet(arrayList) : new HashSet();
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = vicVar;
        getNotificationCenter().k(yv7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(tub tubVar) {
        tub O0;
        if (tubVar == null) {
            return false;
        }
        h2c h2cVar = tubVar.migrated_to;
        return (h2cVar == null || (O0 = O0(Long.valueOf(h2cVar.channel_id))) == null) ? tubVar.noforwards : O0.noforwards;
    }

    public final void q3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new j0e(), new ld7(this, (byte) 11));
    }

    public final void q4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            if (p4((qzc) arrayList.get(i), z, false)) {
                z2 = true;
            }
        }
        if (z2) {
            nm.h3(new yg7(this, (byte) 12));
        }
    }

    public final void q5(tub tubVar, int i, boolean z, co1 co1Var) {
        if (tubVar == null) {
            return;
        }
        Utilities.d.b(new mn3(this, tubVar, z, i, co1Var));
    }

    public final void r(azc azcVar) {
        v4d v4dVar = this.w5;
        if (v4dVar == null) {
            return;
        }
        if (azcVar.delete) {
            if (esg.a(azcVar.flags, 1)) {
                boolean z = azcVar.open_external_browser;
                v4d v4dVar2 = this.w5;
                if (z) {
                    l0(v4dVar2.external_exceptions, azcVar.exception);
                } else {
                    l0(v4dVar2.inapp_exceptions, azcVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, azcVar.exception);
                l0(this.w5.inapp_exceptions, azcVar.exception);
            }
        } else if (azcVar.open_external_browser) {
            ArrayList<i2d> arrayList = v4dVar.external_exceptions;
            i2d i2dVar = azcVar.exception;
            l0(arrayList, i2dVar);
            arrayList.add(i2dVar);
            l0(this.w5.inapp_exceptions, azcVar.exception);
        } else {
            ArrayList<i2d> arrayList2 = v4dVar.inapp_exceptions;
            i2d i2dVar2 = azcVar.exception;
            l0(arrayList2, i2dVar2);
            arrayList2.add(i2dVar2);
            l0(this.w5.external_exceptions, azcVar.exception);
        }
        l5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        xo6 xo6Var = this.W;
        if (((yxb) xo6Var.f(j)) instanceof kyb) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        kyb kybVar = new kyb();
        kybVar.id = j;
        kybVar.peer = new tic();
        p0c p0cVar = new p0c();
        kybVar.folder = p0cVar;
        p0cVar.id = i;
        p0cVar.title = ki6.M0(2131754089, null);
        kybVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            yxb yxbVar = (yxb) arrayList.get(i2);
            if (yxbVar.pinned) {
                i3 = Math.max(yxbVar.pinnedNum, i3);
            } else if (yxbVar.id != this.x2) {
                break;
            }
            i2++;
        }
        kybVar.pinnedNum = i3 + 1;
        fbd fbdVar = new fbd();
        fbdVar.dialogs.add(kybVar);
        getMessagesStorage().i1(fbdVar, 1);
        xo6Var.k(j, kybVar);
        arrayList.add(0, kybVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return pe2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(long j, tub tubVar) {
        p5c r5cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (tubVar instanceof xwb) {
            long j2 = tubVar.id;
            xo6 xo6Var = this.X0;
            if (xo6Var.h(j2) < 0) {
                long j3 = tubVar.access_hash;
                if (j3 == 0 && tubVar.fromMessageDialogId != 0 && tubVar.fromMessageId != 0) {
                    r5cVar = new s5c();
                    r5cVar.channel_id = tubVar.id;
                    r5cVar.peer = n1(tubVar.fromMessageDialogId);
                    r5cVar.msg_id = tubVar.fromMessageId;
                } else if (j3 == 0) {
                    if (j != 0) {
                        getMessagesStorage().v1(j);
                        return;
                    }
                    return;
                } else {
                    r5cVar = new r5c();
                    r5cVar.channel_id = tubVar.id;
                    r5cVar.access_hash = tubVar.access_hash;
                }
                xo6Var.k(tubVar.id, Boolean.TRUE);
                izd izdVar = new izd();
                e3c e3cVar = new e3c();
                e3cVar.peer = r5cVar;
                izdVar.peers.add(e3cVar);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(tubVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        tubVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        tg4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(izdVar, new xe7((Object) this, j, (Object) tubVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(izdVar, new xe7((Object) this, j, (Object) tubVar, (byte) 5));
            }
        }
    }

    public final void r4(int i, String str) {
        if (TextUtils.isEmpty(str) || this.h2 || getUserConfig().e() == 0) {
            return;
        }
        if (getUserConfig().d && str.equals(fna.f)) {
            return;
        }
        this.h2 = true;
        this.i2 = SystemClock.elapsedRealtime();
        if (fna.k == null) {
            fna.k = new byte[256];
            Utilities.b.nextBytes(fna.k);
            fna.z();
        }
        lld lldVar = new lld();
        lldVar.other_uids = new ArrayList<>();
        lldVar.token_type = i;
        lldVar.token = str;
        byte b = 0;
        lldVar.no_muted = false;
        lldVar.secret = fna.k;
        for (int i2 = 0; i2 < 4; i2++) {
            b6f h = b6f.h(i2);
            if (i2 != this.currentAccount && h.o()) {
                long e = h.e();
                lldVar.other_uids.add(Long.valueOf(e));
                if (y21.a) {
                    h50.q(this.currentAccount, vs8.o(e, "add other uid = ", " for account "));
                }
            }
        }
        getConnectionsManager().sendRequest(lldVar, new uh7(this, i, str, b));
    }

    public final boolean r5() {
        String str = this.X3;
        int hashCode = str.hashCode();
        if (hashCode == -1609594047) {
            return str.equals("enabled");
        }
        if (hashCode == -318452137) {
            if (str.equals("premium")) {
                return getUserConfig().p();
            }
            return false;
        }
        if (hashCode != 270940796) {
            return false;
        }
        str.equals("disabled");
        return false;
    }

    public final void s(bzc bzcVar) {
        v4d v4dVar = this.w5;
        if (v4dVar == null) {
            return;
        }
        v4dVar.open_external_browser = bzcVar.open_external_browser;
        v4dVar.display_close_button = bzcVar.display_close_button;
        l5(v4dVar);
    }

    public final Runnable s0(long j, int i, wi7 wi7Var) {
        int i2;
        int i3;
        gj7 gj7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        long j2 = fj3.y(j) ? -j : 0L;
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ce7(this, zArr, messagesStorage, j2, runnableArr, j, i2, wi7Var));
            return new de7(zArr, runnableArr, (byte) 0);
        }
        int i4 = nm.S1() ? 30 : 20;
        int i5 = i2;
        fi7 fi7Var = new fi7(this, generateClassGuid, i4, i5, j, wi7Var);
        getNotificationCenter().a(fi7Var, yv7.G);
        getNotificationCenter().a(fi7Var, yv7.H);
        if (i5 != 0) {
            gj7Var = this;
            i3 = generateClassGuid;
            gj7Var.m3(j, 0L, true, i4, i5, 0, true, 0, i3, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i3 = generateClassGuid;
            gj7Var = this;
            gj7Var.m3(j, 0L, true, i4, i5, 0, true, 0, i3, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new ee7(gj7Var, i3, (byte) 0);
    }

    public final b9c s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3(p5c p5cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (p5cVar != null) {
            long m = fj3.m(p5cVar);
            xo6 xo6Var = this.Y0;
            if (xo6Var.h(m) >= 0) {
                return;
            }
            xo6Var.k(m, Boolean.TRUE);
            if (y21.a) {
                tg4.b("load unknown dialog " + m);
            }
            izd izdVar = new izd();
            e3c e3cVar = new e3c();
            e3cVar.peer = p5cVar;
            izdVar.peers.add(e3cVar);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    p5cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    tg4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(izdVar, new be7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(izdVar, new be7(this, j, m, (byte) 1));
        }
    }

    public final void s4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (w2((yxb) this.W.f(j)) || !m0()) {
                return;
            }
            o5(null);
            getNotificationCenter().k(yv7.R2, Long.valueOf(j));
        }
    }

    public final boolean s5() {
        String str = (String) this.r4.c2.g;
        int hashCode = str.hashCode();
        if (hashCode == -1609594047) {
            return str.equals("enabled");
        }
        if (hashCode == -318452137) {
            if (str.equals("premium")) {
                return getUserConfig().p();
            }
            return false;
        }
        if (hashCode != 270940796) {
            return false;
        }
        str.equals("disabled");
        return false;
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        y3e y3eVar = new y3e();
        y3eVar.reject = z;
        y3eVar.peer = getMessagesController().n1(j);
        y3eVar.msg_id = i;
        if (i2 > 0) {
            y3eVar.schedule_date = i2;
            y3eVar.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            y3eVar.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(y3eVar, new wu(this, j, i));
    }

    public final b9c t1(p5c p5cVar) {
        if (p5cVar == null) {
            return new d9c();
        }
        if (p5cVar instanceof y5c) {
            return new g9c();
        }
        if (p5cVar.access_hash == 0) {
            qzc b2 = b2(Long.valueOf(p5cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                e9c e9cVar = new e9c();
                e9cVar.user_id = p5cVar.user_id;
                e9cVar.peer = n1(b2.fromMessageDialogId);
                e9cVar.msg_id = b2.fromMessageId;
                return e9cVar;
            }
        }
        c9c c9cVar = new c9c();
        c9cVar.user_id = p5cVar.user_id;
        c9cVar.access_hash = p5cVar.access_hash;
        return c9cVar;
    }

    public final boolean t2(long j, long j2, tub tubVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(xx7.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (tubVar != null) {
                if (pe2.T(tubVar) && !tubVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            return j2 != 0 ? t2(j, 0L, tubVar) : !getNotificationsController().x(j, bool, false, false);
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            if (sharedPreferences.getInt("notifyuntil_" + xx7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                return true;
            }
        }
        return false;
    }

    public final void t3(int i, qzc qzcVar, boolean z) {
        xl7 messagesStorage = getMessagesStorage();
        if (qzcVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new rt1((Object) messagesStorage, (Object) qzcVar, z, i, (byte) 9));
        }
    }

    public final void t4(ArrayList arrayList, long j) {
        if (j == 0 && (arrayList == null || arrayList.isEmpty())) {
            return;
        }
        izd izdVar = new izd();
        xo6 xo6Var = this.H4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                p5c n1 = n1(((yxb) arrayList.get(i)).id);
                if (!(n1 instanceof r5c) || n1.access_hash != 0) {
                    e3c e3cVar = new e3c();
                    e3cVar.peer = n1;
                    long m = fj3.m(n1);
                    Long l = (Long) xo6Var.f(m);
                    if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                        izdVar.peers.add(e3cVar);
                        xo6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
        } else {
            p5c n12 = n1(j);
            if ((n12 instanceof r5c) && n12.access_hash == 0) {
                return;
            }
            e3c e3cVar2 = new e3c();
            e3cVar2.peer = n12;
            long m2 = fj3.m(n12);
            Long l2 = (Long) xo6Var.f(m2);
            if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                izdVar.peers.add(e3cVar2);
                xo6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (izdVar.peers.isEmpty()) {
            return;
        }
        getConnectionsManager().sendRequest(izdVar, new ld7(this, (byte) 24));
    }

    public final boolean t5(qzc qzcVar) {
        if (qzcVar != null && qzcVar.id == this.r4.s3.f()) {
            return true;
        }
        String str = (String) this.r4.c2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode == -318452137) {
                return str.equals("premium") && qzcVar != null && qzcVar.premium;
            }
            if (hashCode == 270940796) {
                str.equals("disabled");
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void u(long j) {
        tub O0;
        qzc qzcVar = null;
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            qzcVar = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        LongSparseIntArray longSparseIntArray = this.C0;
        if (longSparseIntArray.indexOfKey(j) >= 0) {
            return;
        }
        longSparseIntArray.put(j, 1);
        if (qzcVar != null) {
            if (qzcVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(yv7.i0, new Object[0]);
        atd atdVar = new atd();
        if (qzcVar != null) {
            atdVar.id = q1(qzcVar);
        } else {
            atdVar.id = o1(O0);
        }
        getConnectionsManager().sendRequest(atdVar, new ag1((byte) 2));
    }

    public final b9c u1(qzc qzcVar) {
        if (qzcVar == null) {
            return new d9c();
        }
        if (qzcVar.id == getUserConfig().e()) {
            return new g9c();
        }
        if (qzcVar.access_hash != 0 || qzcVar.fromMessageDialogId == 0 || qzcVar.fromMessageId == 0) {
            c9c c9cVar = new c9c();
            c9cVar.user_id = qzcVar.id;
            c9cVar.access_hash = qzcVar.access_hash;
            return c9cVar;
        }
        e9c e9cVar = new e9c();
        e9cVar.user_id = qzcVar.id;
        e9cVar.peer = n1(qzcVar.fromMessageDialogId);
        e9cVar.msg_id = qzcVar.fromMessageId;
        return e9cVar;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + xx7.p(j, j2, false), true);
    }

    public final void u3() {
        nm.r(this.v5);
        v4d v4dVar = this.w5;
        hi7 hi7Var = this.x5;
        if (v4dVar == null) {
            hi7Var.e(this.currentAccount, null, new le7(this, (byte) 0));
        }
        hi7Var.d(this.currentAccount, null);
        hi7Var.c(this.currentAccount, null, new bh7(this, (byte) 2));
    }

    public final void u4(p5c p5cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                p5cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                tg4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                m0e m0eVar = new m0e();
                m0eVar.peer = p5cVar;
                m0eVar.limit = 1;
                getConnectionsManager().sendRequest(m0eVar, new xe7((Object) this, (Object) p5cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        m0e m0eVar2 = new m0e();
        m0eVar2.peer = p5cVar;
        m0eVar2.limit = 1;
        getConnectionsManager().sendRequest(m0eVar2, new xe7((Object) this, (Object) p5cVar, j22, (byte) 12));
    }

    public final fha v(long j) {
        ArrayList<mxb> arrayList;
        vub P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                mxb mxbVar = arrayList.get(i2);
                i2++;
                mxb mxbVar2 = mxbVar;
                long n = fj3.n(mxbVar2.peer);
                tub O0 = O0(Long.valueOf(-n));
                qzc b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new mi7(O0, mxbVar2, U0(n), b2));
                }
            }
        }
        fha fhaVar = new fha((byte) 10);
        ArrayList arrayList3 = (ArrayList) fhaVar.d;
        ArrayList arrayList4 = (ArrayList) fhaVar.e;
        ArrayList arrayList5 = (ArrayList) fhaVar.c;
        ArrayList arrayList6 = (ArrayList) fhaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            mi7 mi7Var = (mi7) obj;
            int c = cr2.c(mi7Var.b, mi7Var.a, mi7Var.d, mi7Var.c);
            if (c == 1) {
                arrayList6.add(mi7Var);
            } else if (c == 2) {
                arrayList5.add(mi7Var);
            } else if (c == 4) {
                arrayList4.add(mi7Var);
            } else if (c == 3) {
                arrayList3.add(mi7Var);
            }
        }
        ye7 ye7Var = this.A4;
        Collections.sort(arrayList6, ye7Var);
        Collections.sort(arrayList5, ye7Var);
        Collections.sort(arrayList3, ye7Var);
        Collections.sort(arrayList4, ye7Var);
        return fhaVar;
    }

    public final void v0(vcd vcdVar) {
        p5c z5cVar;
        int size = vcdVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            yxb yxbVar = vcdVar.dialogs.get(i2);
            if (yxbVar instanceof kyb) {
                kyb kybVar = (kyb) yxbVar;
                long n = fj3.n(yxbVar.peer);
                if (kybVar.top_message != 0 && n != 0) {
                    int size2 = vcdVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = vcdVar.messages.get(i3);
                        if (n == xa7.E0(message) && yxbVar.top_message == message.id) {
                            iyb iybVar = new iyb();
                            iybVar.peer = yxbVar.peer;
                            iybVar.top_message = yxbVar.top_message;
                            iybVar.folder_id = kybVar.folder.id;
                            iybVar.flags |= 16;
                            vcdVar.dialogs.add(iybVar);
                            cic cicVar = yxbVar.peer;
                            if (cicVar instanceof pic) {
                                z5cVar = new r5c();
                                z5cVar.channel_id = yxbVar.peer.channel_id;
                                int size3 = vcdVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    tub tubVar = vcdVar.chats.get(i);
                                    if (tubVar.id == z5cVar.channel_id) {
                                        z5cVar.access_hash = tubVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (!(cicVar instanceof ric)) {
                                z5cVar = new z5c();
                                z5cVar.user_id = yxbVar.peer.user_id;
                                int size4 = vcdVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    qzc qzcVar = vcdVar.users.get(i);
                                    if (qzcVar.id == z5cVar.user_id) {
                                        z5cVar.access_hash = qzcVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                z5cVar = new v5c();
                                z5cVar.chat_id = yxbVar.peer.chat_id;
                            }
                            s3(z5cVar, 0L);
                            return;
                        }
                    }
                    return;
                }
                vcdVar.dialogs.remove(kybVar);
            }
        }
    }

    public final boolean v2(long j) {
        return j > 0 && ss6.y("dialog_bar_spam", j, this.c4, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v3() {
        boolean z;
        if (!getUserConfig().p()) {
            int size = this.L0.size() - 1;
            ss ssVar = this.r4;
            if (size > ssVar.p1.f()) {
                int size2 = (this.L0.size() - 1) - ssVar.p1.f();
                ArrayList arrayList = new ArrayList(this.L0);
                Collections.reverse(arrayList);
                z = false;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i < size2) {
                        if (!((ni7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((ni7) arrayList.get(i)).p = true;
                    } else {
                        if (((ni7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((ni7) arrayList.get(i)).p = false;
                    }
                }
                if (z) {
                    return;
                }
                getNotificationCenter().k(yv7.P2, new Object[0]);
                return;
            }
        }
        z = false;
        if (z) {
        }
    }

    public final void v4(long j, HashMap hashMap, int i) {
        HashMap hashMap2;
        xo6 xo6Var;
        boolean z = i == 1;
        boolean z2 = i == 3;
        if (z) {
            hashMap2 = this.D1;
            xo6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            xo6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            xo6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        xo6 xo6Var2 = xo6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            r0e r0eVar = new r0e();
            r0eVar.message = str;
            getConnectionsManager().sendRequest(r0eVar, new f95(this, hashMap3, str, xo6Var2, j, i));
        }
    }

    public final void v5(long j, boolean z, boolean z2, boolean z3) {
        srd srdVar = new srd();
        srdVar.channel = j1(j);
        srdVar.enabled = z;
        srdVar.tabs = z2;
        srdVar.sidebar = z3;
        getConnectionsManager().sendRequest(srdVar, new ld7(this, (byte) 17), 64);
        getNotificationCenter().k(yv7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final boolean w() {
        return getUserConfig().a0 && !K3();
    }

    public final boolean w0(ni7 ni7Var) {
        if (ni7Var == null) {
            return false;
        }
        if ((ni7Var.g & 64) == 0) {
            return this.u4.contains(Integer.valueOf(ni7Var.a));
        }
        return true;
    }

    public final boolean w2(yxb yxbVar) {
        if (yxbVar != null) {
            if (!yxbVar.unread_mark) {
                boolean z = yxbVar instanceof jyb;
                long j = yxbVar.id;
                if (z) {
                    bh6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    tub O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
                    if (O0 != null && (O0.forum || (O0.monoforum && pe2.A(this.currentAccount, O0, 24)))) {
                        long j2 = O0.id;
                        tte tteVar = this.m4;
                        if (tteVar.m(j2) != null) {
                            tteVar.i(O0.id);
                            int[] iArr = tte.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !O0.monoforum)) {
                            }
                        } else if (yxbVar.unread_count > 0 || (yxbVar.unread_mentions_count > 0 && !O0.monoforum)) {
                        }
                    } else if (yxbVar.unread_count > 0 || (yxbVar.unread_mentions_count > 0 && !pe2.p0(O0))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007a, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r20 != Integer.MAX_VALUE) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0010, code lost:
    
        if (r20 != Integer.MAX_VALUE) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x007c, code lost:
    
        r16 = r15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w3(long j, int i, int i2, int i3, boolean z, long j2, int i4, boolean z2, int i5) {
        boolean z3 = false;
        boolean z4 = true;
        if (j2 == 0) {
            boolean z6 = getNotificationsController().X;
            if (fj3.B(j)) {
                if (i3 != 0) {
                    TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                    xl7 messagesStorage = getMessagesStorage();
                    byte b = 0;
                    messagesStorage.a.b(new mj7(messagesStorage, j, i, i5, messagesStorage.K, i2, b));
                    getMessagesStorage().a.b(new ne7(this, j, i3, z, i4, i2, b));
                    if (c1 != null && c1.ttl > 0) {
                        int max = Math.max(getConnectionsManager().getCurrentTime(), i3);
                        xl7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.a.b(new sj7(messagesStorage2, c1.id, (ArrayList) null, 0, i3, max));
                    }
                    long j3 = (j2 == 0 || !F2(j)) ? 0L : j2;
                    if (z4) {
                        Utilities.d.b(new oe7(this, j2, j, j3, z2, i3, i));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 0) {
                return;
            }
            Integer num = (Integer) this.U.get(Long.valueOf(j));
            if (num == null) {
                num = 0;
            }
            this.U.put(Long.valueOf(j), Integer.valueOf(Math.max(num.intValue(), i)));
            xl7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new mj7(messagesStorage3, j, i, i5, messagesStorage3.K, i2, (byte) 0));
            getMessagesStorage().a.b(new me7(this, j, i4, i, z, (byte) 0));
        }
    }

    public final void w4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.Z.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((TLRPC.Message) arrayList.get(i)).id <= i2) {
                    arrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public final void w5(long j, boolean z) {
        wrd wrdVar = new wrd();
        wrdVar.channel = j1(j);
        wrdVar.enabled = z;
        getConnectionsManager().sendRequest(wrdVar, new ld7(this, (byte) 12), 64);
    }

    public final boolean x(yxb yxbVar) {
        if (yxbVar == null) {
            return false;
        }
        if (fj3.B(yxbVar.id)) {
            return true;
        }
        boolean x = fj3.x(yxbVar);
        long j = yxbVar.id;
        if (!x) {
            if (j > 0) {
                return !pe2.v0(this.currentAccount, b2(Long.valueOf(j)));
            }
            return true;
        }
        tub O0 = O0(Long.valueOf(-j));
        if (pe2.X(this.currentAccount, O0)) {
            return false;
        }
        return (O0 == null || !O0.megagroup) ? pe2.N(O0) && pe2.w(5, O0) : !O0.gigagroup || pe2.N(O0);
    }

    public final ArrayList x0(ArrayList arrayList) {
        if (!T3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.TL_messages_stickerSet y0 = w1(this.currentAccount).y0((TLRPC.TL_messages_stickerSet) arrayList.get(i));
            if (y0 == null) {
                arrayList.remove(i);
                i--;
            } else {
                arrayList.set(i, y0);
            }
            i++;
        }
        return arrayList;
    }

    public final int x1() {
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        return (p ? ssVar.x0 : ssVar.w0).f();
    }

    public final boolean x2(long j, boolean z) {
        return (z ? this.u0 : this.t0).contains(Long.valueOf(j));
    }

    public final void x3(long j, p5c p5cVar, long j2) {
        gj7 gj7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        yxb yxbVar = (yxb) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (yxbVar != null) {
            yxbVar.unread_mark = true;
            if (yxbVar.unread_count == 0) {
                gj7Var = this;
                j3 = j;
                gj7Var.t2(j3, 0L, null);
            } else {
                gj7Var = this;
                j3 = j;
            }
            gj7Var.getNotificationCenter().k(2, 256);
            gj7Var.getMessagesStorage().L1(j3, true);
            if (gj7Var.m0()) {
                gj7Var.o5(null);
                gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
            }
        } else {
            gj7Var = this;
            j3 = j;
        }
        if (fj3.B(j3)) {
            return;
        }
        z0e z0eVar = new z0e();
        z0eVar.unread = true;
        if (p5cVar == null) {
            p5cVar = gj7Var.n1(j3);
        }
        if (p5cVar instanceof x5c) {
            return;
        }
        e3c e3cVar = new e3c();
        e3cVar.peer = p5cVar;
        z0eVar.peer = e3cVar;
        if (j2 == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + 12);
            } catch (Exception e) {
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(9);
                nativeByteBuffer.writeInt64(j3);
                p5cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tg4.g(exc, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = gj7Var.getMessagesStorage().B(nativeByteBuffer);
                gj7Var.getConnectionsManager().sendRequest(z0eVar, new jd7(gj7Var, j2, (byte) 8));
            }
            j2 = gj7Var.getMessagesStorage().B(nativeByteBuffer);
        }
        gj7Var.getConnectionsManager().sendRequest(z0eVar, new jd7(gj7Var, j2, (byte) 8));
    }

    public final void x4(yxb yxbVar) {
        if (yxbVar == null) {
            return;
        }
        long j = yxbVar.id;
        if (this.I.remove(yxbVar) && fj3.x(yxbVar)) {
            Utilities.d.b(new fh7(this, j, (byte) 7));
        }
        this.y.remove(yxbVar);
        this.K.remove(yxbVar);
        this.L.remove(yxbVar);
        this.J.remove(yxbVar);
        this.M.remove(yxbVar);
        this.P.remove(yxbVar);
        this.N.remove(yxbVar);
        this.O.remove(yxbVar);
        this.H.remove(yxbVar);
        int i = 0;
        while (true) {
            ni7[] ni7VarArr = this.Q;
            if (i >= ni7VarArr.length) {
                break;
            }
            ni7 ni7Var = ni7VarArr[i];
            if (ni7Var != null) {
                ni7Var.k.remove(yxbVar);
                this.Q[i].l.remove(yxbVar);
            }
            i++;
        }
        this.w4.remove(yxbVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(yxbVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(yxbVar);
        }
        y4(yxbVar);
    }

    public final void x5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        trd trdVar = new trd();
        trdVar.channel = j1(j);
        trdVar.enabled = z;
        trdVar.apply_to_invites = z2;
        if (z3) {
            trdVar.guard_bot = j2 != 0 ? s1(j2) : new d9c();
        }
        getConnectionsManager().sendRequest(trdVar, new RequestDelegate() { // from class: dh7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    gj7 gj7Var = gj7.this;
                    gj7Var.f4((ezc) tLObject, false);
                    nm.i3(new mh7(gj7Var, z3, j, j2, (byte) 0), 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
                if (tL_error == null || "CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                } else {
                    Runnable runnable4 = runnable2;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                }
            }
        }, 64);
    }

    public final void y(long j, int i, long j2) {
        xo6 xo6Var;
        xo6 xo6Var2;
        if (i >= 0) {
            xo6[] xo6VarArr = this.e0;
            if (i >= xo6VarArr.length || (xo6Var = xo6VarArr[i]) == null || (xo6Var2 = (xo6) xo6Var.f(j)) == null) {
                return;
            }
            xo6Var2.l(j2);
            if (xo6Var2.m() == 0) {
                xo6Var.l(j);
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (T3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (xa7.j4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (xa7.j4(tL_messages_stickerSet2.documents.get(i))) {
                                    tL_messages_stickerSet2.documents.remove(i);
                                    tL_messages_stickerSet2.packs.remove(i);
                                    i--;
                                    if (tL_messages_stickerSet2.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                tL_messages_stickerSet = tL_messages_stickerSet2;
                                e.printStackTrace();
                                return tL_messages_stickerSet;
                            }
                        }
                        return tL_messages_stickerSet2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return tL_messages_stickerSet;
        }
        return tL_messages_stickerSet;
    }

    public final tub y1(long j) {
        tub O0;
        tub O02;
        tub O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l == null || (O0 = O0(l)) == null) {
            return null;
        }
        return O0;
    }

    public final boolean y2(ni7 ni7Var) {
        if (ni7Var == null || (ni7Var.g & 64) != 0) {
            return false;
        }
        return this.u4.contains(Integer.valueOf(ni7Var.a));
    }

    public final void y3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                xa7 xa7Var = (xa7) arrayList2.get(i);
                if (xa7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (xa7Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                                xa7Var.Z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void y4(yxb yxbVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = yxbVar.id;
        xo6 xo6Var = this.x;
        if (j > 0) {
            qzc b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 == 0 || (arrayList2 = (ArrayList) xo6Var.f(j2)) == null) {
                    return;
                }
                arrayList2.remove(yxbVar);
                return;
            }
            return;
        }
        tub O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 == 0 || (arrayList = (ArrayList) xo6Var.f(j3)) == null) {
                return;
            }
            arrayList.remove(yxbVar);
        }
    }

    public final void y5(long j, int i, boolean z, lq2 lq2Var) {
        u3e u3eVar = new u3e();
        u3eVar.peer = n1(j);
        u3eVar.enabled = z;
        if (i > 0) {
            u3eVar.request_msg_id = i;
            u3eVar.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(u3eVar, null, new yf7(this, lq2Var, (byte) 0), 64);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j, o2c o2cVar, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, r45 r45Var) {
        n2c n2cVar;
        xwd xwdVar;
        if (o2cVar != null) {
            n2cVar = o2cVar;
        } else if (p3cVar == null && p3cVar2 == null && videoSize == null) {
            n2cVar = new p2c();
        } else {
            q2c q2cVar = new q2c();
            if (p3cVar != null) {
                q2cVar.file = p3cVar;
                q2cVar.flags |= 1;
            }
            if (p3cVar2 != null) {
                q2cVar.video = p3cVar2;
                int i = q2cVar.flags;
                q2cVar.video_start_ts = d;
                q2cVar.flags = i | 6;
            }
            if (videoSize != null) {
                q2cVar.video_emoji_markup = videoSize;
                q2cVar.flags |= 8;
            }
            n2cVar = q2cVar;
        }
        if (pe2.S(this.currentAccount, j)) {
            oqd oqdVar = new oqd();
            oqdVar.channel = j1(j);
            oqdVar.photo = n2cVar;
            xwdVar = oqdVar;
        } else {
            xwd xwdVar2 = new xwd();
            xwdVar2.chat_id = j;
            xwdVar2.photo = n2cVar;
            xwdVar = xwdVar2;
        }
        getConnectionsManager().sendRequest(xwdVar, new fe7(this, o2cVar, fileLocation, fileLocation2, str, j, r45Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final ov2 ov2Var) {
        String str;
        String str2;
        if (z) {
            str = "reaction_mentions";
            str2 = "reaction_mentions_topics";
        } else {
            str = "poll_votes_mentions";
            str2 = "poll_votes_mentions_topics";
        }
        final String str3 = str;
        final String str4 = str2;
        final boolean z2 = !z;
        getMessagesStorage().a.b(new Runnable() { // from class: xf7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z3;
                boolean z4;
                n0e n0eVar;
                SQLiteCursor queryFinalized;
                int i2;
                String str5 = str4;
                String str6 = str3;
                long j3 = j2;
                gj7 gj7Var = gj7.this;
                long j4 = j;
                boolean z6 = z;
                ov2 ov2Var2 = ov2Var;
                try {
                    if (j3 != 0) {
                        SQLiteDatabase sQLiteDatabase = gj7Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id FROM " + str5 + " WHERE state = 1 AND dialog_id = " + j4 + " AND topic_id = " + j3 + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = gj7Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase2.queryFinalized("SELECT message_id FROM " + str6 + " WHERE state = 1 AND dialog_id = " + j4 + " LIMIT 1", new Object[0]);
                    }
                    if (queryFinalized.next()) {
                        i2 = queryFinalized.intValue(0);
                        z4 = false;
                    } else {
                        i2 = 0;
                        z4 = true;
                    }
                    try {
                        queryFinalized.dispose();
                        if (i2 != 0) {
                            if (z6) {
                                xl7 messagesStorage = gj7Var.getMessagesStorage();
                                messagesStorage.getClass();
                                messagesStorage.K(new lk7(messagesStorage, j4, j3, i2, (byte) 7));
                            }
                            if (z2) {
                                xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                                messagesStorage2.getClass();
                                messagesStorage2.K(new lk7(messagesStorage2, j4, j3, i2, (byte) 6));
                            }
                            nm.h3(new ah7(ov2Var2, i2, (byte) 0));
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        z3 = z4;
                        e.printStackTrace();
                        z4 = z3;
                        if (z4) {
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    z3 = true;
                }
                if (z4) {
                    return;
                }
                int i3 = i;
                if (z6) {
                    o0e o0eVar = new o0e();
                    o0eVar.peer = gj7Var.getMessagesController().n1(j4);
                    o0eVar.limit = 1;
                    o0eVar.add_offset = i3 - 1;
                    n0eVar = o0eVar;
                    n0eVar = o0eVar;
                    if (gj7Var.F2(j4) && j3 != 0) {
                        o0eVar.saved_peer_id = gj7Var.n1(j3);
                        n0eVar = o0eVar;
                    }
                } else {
                    n0e n0eVar2 = new n0e();
                    n0eVar2.peer = gj7Var.getMessagesController().n1(j4);
                    n0eVar2.limit = 1;
                    n0eVar2.add_offset = i3 - 1;
                    n0eVar = n0eVar2;
                }
                gj7Var.getConnectionsManager().sendRequestTyped(n0eVar, new lc((byte) 0), new iz4(ov2Var2, (byte) 19));
            }
        });
    }

    public final boolean z2(long j) {
        if (j >= 0) {
            return n6f.w(b2(Long.valueOf(j)));
        }
        tub O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.forum;
    }

    public final void z3(long j) {
        this.c4.edit().putBoolean("dialog_bar_replied" + j, true).apply();
        nm.h3(new fh7(this, j, (byte) 8));
    }

    public final void z4(ni7 ni7Var) {
        this.L0.remove(ni7Var);
        this.O0.remove(ni7Var.a);
        Integer valueOf = Integer.valueOf(ni7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            R4();
        }
        if (hashSet.contains(0)) {
            o5(null);
        }
        getNotificationCenter().k(yv7.P2, new Object[0]);
    }

    public final void z5(long j, boolean z) {
        usd usdVar = new usd();
        usdVar.community = j1(j);
        usdVar.collapsed = z;
        tub O0 = O0(Long.valueOf(j));
        byte b = 2;
        byte b2 = 0;
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            h4(O0, true);
            o5(null);
            getNotificationCenter().k(yv7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(yv7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(usdVar, new lc(b2), new lr0(b));
    }
}
