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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mk7 extends ph0 implements ax7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile mk7[] C5 = new mk7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final sp6 A0;
    public final sp6 A1;
    public String A2;
    public Set A3;
    public final fg7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final wf6 B4;
    public final LongSparseIntArray C0;
    public final sp6 C1;
    public boolean C2;
    public nlc C3;
    public b81 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final sp6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final sp6 F0;
    public final HashMap F1;
    public final ln6 F2;
    public String F3;
    public final ze7 F4;
    public final sp6 G0;
    public final sp6 G1;
    public final ze7 G2;
    public HashMap G3;
    public final ze7 G4;
    public final ArrayList H;
    public int H0;
    public final sp6 H1;
    public long H2;
    public HashMap H3;
    public final sp6 H4;
    public final ArrayList I;
    public long I0;
    public final sp6 I1;
    public int I2;
    public boolean I3;
    public final sp6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final sp6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final sp6 K1;
    public boolean K2;
    public l01 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final sp6 L1;
    public String L2;
    public l01 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final sp6 M1;
    public final sp6 M2;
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
    public final sp6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public tle P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final sj7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public eaf Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final jj7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final sp6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final sp6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public sp6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public sp6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final sp6 V0;
    public ei7 V1;
    public int V2;
    public boolean V3;
    public s2c V4;
    public final sp6 W;
    public final sp6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final sp6 X;
    public final sp6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final sp6 Y;
    public final sp6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public sp6 Y4;
    public final LongSparseIntArray Z;
    public final sp6 Z0;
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
    public final sp6 b5;
    public final ConcurrentHashMap c;
    public sp6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public sp6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final ze7 d5;
    public final ConcurrentHashMap e;
    public final sp6[] e0;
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
    public wcd f5;
    public final LongSparseIntArray g0;
    public final sp6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final lj7 g5;
    public final HashMap h;
    public int h0;
    public final sp6 h1;
    public boolean h2;
    public int h3;
    public fw2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final sp6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public xfb j0;
    public final sp6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public n3a k0;
    public VoIPDebugToSend k1;
    public ofd k2;
    public int k3;
    public ze7 k4;
    public z5d k5;
    public o7f l0;
    public final sp6 l1;
    public ydd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final wwe m4;
    public final HashSet m5;
    public final ArrayList n;
    public li1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final q71 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public d5d o2;
    public int o3;
    public final x3f o4;
    public final ze7 o5;
    public final sp6 p0;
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
    public final sp6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ss r4;
    public gk7 r5;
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
    public ded u5;
    public final LongSparseIntArray v0;
    public final sp6 v1;
    public g0c v2;
    public String v3;
    public final HashMap v4;
    public final ei7 v5;
    public final SparseArray w;
    public final sp6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public p7d w5;
    public final sp6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public sj7 x4;
    public final mj7 x5;
    public final ArrayList y;
    public final sp6 y0;
    public final sp6 y1;
    public int y2;
    public String y3;
    public final fg7 y4;
    public final sp6 z0;
    public final sp6 z1;
    public String z2;
    public String z3;
    public final fg7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mk7(int i) {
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
        this.r = new sp6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new sp6();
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
        this.Q = new sj7[2];
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new sp6();
        this.X = new sp6();
        this.Y = new sp6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new sp6();
        this.d0 = new sp6();
        this.e0 = new sp6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new sp6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new sp6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new sp6();
        this.z0 = new sp6();
        this.A0 = new sp6();
        Object[] objArr = 0;
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new sp6();
        this.G0 = new sp6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new sp6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new sp6();
        this.W0 = new sp6();
        this.X0 = new sp6();
        this.Y0 = new sp6();
        this.Z0 = new sp6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new sp6();
        this.h1 = new sp6();
        this.i1 = new sp6();
        this.j1 = new sp6();
        this.l1 = new sp6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new sp6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new sp6();
        this.z1 = new sp6();
        this.A1 = new sp6();
        this.B1 = new HashMap();
        this.C1 = new sp6();
        this.D1 = new HashMap();
        this.E1 = new sp6();
        this.F1 = new HashMap();
        this.G1 = new sp6();
        this.H1 = new sp6();
        this.I1 = new sp6();
        this.J1 = new sp6();
        this.K1 = new sp6();
        this.L1 = new sp6();
        this.M1 = new sp6();
        this.N1 = new ArrayList();
        this.O1 = new sp6();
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
        this.F2 = new ln6((byte) 7);
        this.G2 = new ze7(this, (byte) 9);
        this.M2 = new sp6();
        this.N2 = new HashMap();
        this.R2 = new jj7(this);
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
        this.y4 = new fg7(this, 0 == true ? 1 : 0);
        this.z4 = new fg7(this, b);
        this.A4 = new fg7(this, (byte) 2);
        this.B4 = new wf6(this, (byte) 20);
        this.F4 = new ze7(this, (byte) 12);
        this.G4 = new ze7(this, (byte) 16);
        this.H4 = new sp6();
        this.I4 = new sp6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new sp6();
        this.T4 = new HashSet();
        this.b5 = new sp6();
        this.c5 = new HashSet();
        this.d5 = new ze7(this, (byte) 17);
        this.g5 = new lj7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        byte b2 = 18;
        this.o5 = new ze7(this, b2);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new ei7(this, (byte) 13);
        this.x5 = new mj7(this);
        zt5.z();
        getMessagesStorage();
        getLocationController();
        nm.h3(new ei7(this, b2));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = oq1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = oq1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = oq1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", ex7.d3);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", ex7.d3);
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
        this.Y3 = (HashSet) Collection.-EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new v10((byte) 14)).collect(Collectors.toCollection(new ln1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        byte b3 = 8;
        if (string2 == null || string2.length() == 0) {
            a = tm5.a();
        } else {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new tn(b3)).toArray();
            } catch (Exception e) {
                ug4.g(e, true);
                a = tm5.a();
            }
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = l01.e(0, this.d4.getString("peerColors", ""));
        this.L3 = l01.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z = z21.a;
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
        byte b4 = 11;
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new v10(b4)).toArray(new ue7((byte) 0));
        ss ssVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        ssVar.getClass();
        String[] strArr = ss.Y3;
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
            ((bu2) it.next()).d(sharedPreferences2);
        }
        this.r4.T0.a(new ze7(this, objArr == true ? 1 : 0));
        this.r4.L1.a(new ze7(this, b));
        ze7 ze7Var = new ze7(this, (byte) 7);
        this.r4.Q3.a(ze7Var);
        this.r4.R3.a(ze7Var);
        this.r4.S3.a(new ln6((byte) 6));
        this.r4.J0.a(new ze7(this, b4));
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
        nm.h3(new ze7(this, b3));
        z21.h = this.d4.getString("googleAuthClientId", z21.h);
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
            this.G3.put("🎯", new wj7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i7 = 0; i7 < readInt32; i7++) {
                        this.G3.put(serializedData.readString(true), new wj7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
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
                        xj7 xj7Var = new xj7();
                        xj7Var.a = readInt64;
                        xj7Var.b = readInt642;
                        xj7Var.c = readByteArray;
                        hashMap.put(readString, xj7Var);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                ug4.g(e3, true);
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
                ug4.g(e4, true);
            }
        }
        nm.i3(new ze7(this, (byte) 12), 2000L);
        byte b5 = 13;
        nm.i3(new ei7(this, b5), 2000L);
        nm.i3(new ze7(this, b5), 400L);
        wwe wweVar = new wwe(i);
        wweVar.a = new sp6();
        wweVar.b = new sp6();
        wweVar.c = new LongSparseIntArray();
        wweVar.d = new LongSparseIntArray();
        wweVar.e = new sp6();
        wweVar.f = new sp6();
        wweVar.h = new LongSparseLongArray();
        wweVar.n = new LongSparseIntArray();
        new LongSparseIntArray();
        wweVar.r = new LongSparseIntArray();
        wweVar.s = new sp6();
        this.m4 = wweVar;
        this.n4 = new q71(i);
        this.o4 = new x3f(this);
        Utilities.e.b(new ze7(this, (byte) 14));
    }

    public static ArrayList A0(y1d y1dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (y1dVar != null) {
            if (cls.isInstance(y1dVar.update)) {
                rvc rvcVar = y1dVar.update;
                y1dVar.update = null;
                arrayList.add((rvc) cls.cast(rvcVar));
            }
            if (y1dVar.updates != null) {
                int i = 0;
                while (i < y1dVar.updates.size()) {
                    if (cls.isInstance(y1dVar.updates.get(i))) {
                        arrayList.add((rvc) cls.cast(y1dVar.updates.remove(i)));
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

    public static int H3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            dc7 dc7Var = (dc7) arrayList.get(i3);
            if (dc7Var != null && (message = dc7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean J2(k2d k2dVar) {
        return (k2dVar == null || !k2dVar.premium || O2(k2dVar)) ? false : true;
    }

    public static boolean O2(k2d k2dVar) {
        if (k2dVar == null) {
            return false;
        }
        if (k2dVar.support) {
            return true;
        }
        long j = k2dVar.id;
        return j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000;
    }

    public static boolean S2(l2d l2dVar) {
        if (l2dVar != null) {
            return l2dVar.noforwards_peer_enabled || l2dVar.noforwards_my_enabled;
        }
        return false;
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

    public static long W1(rvc rvcVar) {
        if (rvcVar instanceof wyc) {
            return ((wyc) rvcVar).message.peer_id.channel_id;
        }
        if (rvcVar instanceof mxc) {
            return ((mxc) rvcVar).message.peer_id.channel_id;
        }
        if (rvcVar instanceof a0d) {
            return ((a0d) rvcVar).channel_id;
        }
        if (rvcVar instanceof gwc) {
            return ((gwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof fwc) {
            return ((fwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof jwc) {
            return ((jwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof iwc) {
            return ((iwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof ewc) {
            return ((ewc) rvcVar).channel_id;
        }
        if (rvcVar instanceof dwc) {
            return ((dwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof mwc) {
            return ((mwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof ywc) {
            return ((ywc) rvcVar).channel_id;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).peer.channel_id;
        }
        if (rvcVar instanceof zzc) {
            return ((zzc) rvcVar).channel_id;
        }
        if (rvcVar instanceof qzc) {
            return ((qzc) rvcVar).peer.channel_id;
        }
        if (rvcVar instanceof rzc) {
            return ((rzc) rvcVar).peer.channel_id;
        }
        if (rvcVar instanceof xzc) {
            return ((xzc) rvcVar).channel_id;
        }
        if (rvcVar instanceof yzc) {
            return ((yzc) rvcVar).channel_id;
        }
        if (rvcVar instanceof kwc) {
            return ((kwc) rvcVar).channel_id;
        }
        if (rvcVar instanceof ozc) {
            return ((ozc) rvcVar).channel_id;
        }
        if (rvcVar instanceof lwc) {
            return ((lwc) rvcVar).channel_id;
        }
        if (!z21.a) {
            return 0L;
        }
        ug4.d("trying to get unknown update channel_id for " + rvcVar);
        return 0L;
    }

    public static int X1(rvc rvcVar) {
        if (rvcVar instanceof bxc) {
            return ((bxc) rvcVar).pts;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).pts;
        }
        if (rvcVar instanceof wyc) {
            return ((wyc) rvcVar).pts;
        }
        if (rvcVar instanceof f0d) {
            return ((f0d) rvcVar).pts;
        }
        if (rvcVar instanceof zyc) {
            return ((zyc) rvcVar).pts;
        }
        if (rvcVar instanceof pxc) {
            return ((pxc) rvcVar).pts;
        }
        if (rvcVar instanceof w1d) {
            return ((w1d) rvcVar).pts;
        }
        if (rvcVar instanceof e0d) {
            return ((e0d) rvcVar).pts;
        }
        if (rvcVar instanceof mwc) {
            return ((mwc) rvcVar).pts;
        }
        if (rvcVar instanceof ywc) {
            return ((ywc) rvcVar).pts;
        }
        if (rvcVar instanceof mxc) {
            return ((mxc) rvcVar).pts;
        }
        if (rvcVar instanceof g0d) {
            return ((g0d) rvcVar).pts;
        }
        if (rvcVar instanceof jwc) {
            return ((jwc) rvcVar).pts;
        }
        if (rvcVar instanceof xxc) {
            return ((xxc) rvcVar).pts;
        }
        if (rvcVar instanceof ozc) {
            return ((ozc) rvcVar).pts;
        }
        if (rvcVar instanceof szc) {
            return ((szc) rvcVar).pts;
        }
        if (rvcVar instanceof ryc) {
            return ((ryc) rvcVar).pts;
        }
        return 0;
    }

    public static /* synthetic */ String X2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new ue7((byte) 1)).collect(Collectors.joining(","));
    }

    public static int Y1(rvc rvcVar) {
        if (rvcVar instanceof bxc) {
            return ((bxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof wyc) {
            return ((wyc) rvcVar).pts_count;
        }
        if (rvcVar instanceof f0d) {
            return ((f0d) rvcVar).pts_count;
        }
        if (rvcVar instanceof zyc) {
            return ((zyc) rvcVar).pts_count;
        }
        if (rvcVar instanceof pxc) {
            return ((pxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof w1d) {
            return ((w1d) rvcVar).pts_count;
        }
        if (rvcVar instanceof e0d) {
            return ((e0d) rvcVar).pts_count;
        }
        if (rvcVar instanceof mwc) {
            return ((mwc) rvcVar).pts_count;
        }
        if (rvcVar instanceof ywc) {
            return ((ywc) rvcVar).pts_count;
        }
        if (rvcVar instanceof mxc) {
            return ((mxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof g0d) {
            return ((g0d) rvcVar).pts_count;
        }
        if (rvcVar instanceof xxc) {
            return ((xxc) rvcVar).pts_count;
        }
        if (rvcVar instanceof ozc) {
            return ((ozc) rvcVar).pts_count;
        }
        if (rvcVar instanceof szc) {
            return ((szc) rvcVar).pts_count;
        }
        if (rvcVar instanceof ryc) {
            return ((ryc) rvcVar).pts_count;
        }
        return 0;
    }

    public static int Z1(rvc rvcVar) {
        if ((rvcVar instanceof zyc) || (rvcVar instanceof g0d) || (rvcVar instanceof e0d) || (rvcVar instanceof f0d) || (rvcVar instanceof bxc) || (rvcVar instanceof w1d) || (rvcVar instanceof pxc) || (rvcVar instanceof xxc) || (rvcVar instanceof szc) || (rvcVar instanceof ryc)) {
            return 0;
        }
        if (rvcVar instanceof xyc) {
            return 1;
        }
        if ((rvcVar instanceof wyc) || (rvcVar instanceof ywc) || (rvcVar instanceof mxc) || (rvcVar instanceof mwc) || (rvcVar instanceof ozc)) {
            return 2;
        }
        if (rvcVar instanceof cxc) {
            return ((cxc) rvcVar).peer instanceof hlc ? 2 : 0;
        }
        return 3;
    }

    public static String d2(k2d k2dVar) {
        String str = k2dVar.first_name;
        if (str != null && str.length() > 0) {
            return nm.E2(k2dVar.first_name);
        }
        String str2 = k2dVar.last_name;
        return (str2 == null || str2.length() <= 0) ? "" : nm.E2(k2dVar.last_name);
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

    public static o4d h2(tle tleVar) {
        o4d o4dVar = new o4d();
        o4dVar.blur = tleVar.i;
        o4dVar.motion = tleVar.j;
        int i = tleVar.d;
        if (i != 0) {
            o4dVar.background_color = i & 16777215;
            int i2 = o4dVar.flags;
            o4dVar.intensity = (int) (tleVar.k * 100.0f);
            o4dVar.flags = i2 | 9;
        } else {
            float f = tleVar.k;
            if (f > 0.0f) {
                o4dVar.intensity = (int) (f * 100.0f);
                o4dVar.flags |= 8;
            }
        }
        int i3 = tleVar.e;
        if (i3 != 0) {
            o4dVar.second_background_color = i3 & 16777215;
            o4dVar.rotation = nm.u1(tleVar.h, true);
            o4dVar.flags |= 16;
        }
        int i4 = tleVar.f;
        if (i4 != 0) {
            o4dVar.third_background_color = i4 & 16777215;
            o4dVar.flags |= 32;
        }
        int i5 = tleVar.g;
        if (i5 != 0) {
            o4dVar.fourth_background_color = i5 & 16777215;
            o4dVar.flags |= 64;
        }
        return o4dVar;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((c5d) arrayList.get(i)).domain.toLowerCase();
            if (TextUtils.equals(lowerCase2, lowerCase)) {
                return true;
            }
            if (lowerCase.endsWith("." + lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static y4c k1(bxb bxbVar) {
        if (!qe2.T(bxbVar)) {
            return new a5c();
        }
        if (bxbVar.access_hash != 0 || bxbVar.fromMessageDialogId == 0 || bxbVar.fromMessageId == 0) {
            z4c z4cVar = new z4c();
            z4cVar.channel_id = bxbVar.id;
            z4cVar.access_hash = bxbVar.access_hash;
            return z4cVar;
        }
        b5c b5cVar = new b5c();
        b5cVar.channel_id = bxbVar.id;
        b5cVar.peer = w1(t9f.w0).n1(bxbVar.fromMessageDialogId);
        b5cVar.msg_id = bxbVar.fromMessageId;
        return b5cVar;
    }

    public static void k5(String str, e eVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
        String M0 = fj6.M0(2131751377, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        HashMap hashMap = new HashMap();
        int i = yle.F5;
        hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
        hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
        alertDialog$Builder.l(R.raw.not_available, 52, eVar.getThemedColor(i), hashMap);
        zeVar.a0 = true;
        alertDialog$Builder.j(fj6.M0(2131751964, null), null);
        zeVar.X = str;
        eVar.showDialog(zeVar);
    }

    public static void l0(ArrayList arrayList, c5d c5dVar) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            c5d c5dVar2 = (c5d) arrayList.get(i);
            if (c5dVar2 == c5dVar ? true : (c5dVar2 == null || c5dVar == null) ? false : TextUtils.equals(c5dVar2.domain.toLowerCase(), c5dVar.domain.toLowerCase())) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static s7c l1(int i) {
        s7c s7cVar = new s7c();
        s7cVar.id = i;
        return s7cVar;
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static g8c o1(bxb bxbVar) {
        if (!qe2.T(bxbVar)) {
            m8c m8cVar = new m8c();
            m8cVar.chat_id = bxbVar.id;
            return m8cVar;
        }
        if (bxbVar == null || bxbVar.access_hash != 0 || bxbVar.fromMessageDialogId == 0 || bxbVar.fromMessageId == 0) {
            i8c i8cVar = new i8c();
            i8cVar.channel_id = bxbVar.id;
            i8cVar.access_hash = bxbVar.access_hash;
            return i8cVar;
        }
        j8c j8cVar = new j8c();
        j8cVar.channel_id = bxbVar.id;
        j8cVar.peer = w1(t9f.w0).n1(bxbVar.fromMessageDialogId);
        j8cVar.msg_id = bxbVar.fromMessageId;
        return j8cVar;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        lsc lscVar = (lsc) h7b.i(tL_starGiftUnique.attributes, lsc.class);
        jsc jscVar = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
        psc pscVar = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (lscVar != null) {
            tL_emojiStatusCollectible.document_id = lscVar.document.id;
        }
        if (pscVar != null) {
            tL_emojiStatusCollectible.pattern_document_id = pscVar.document.id;
        }
        if (jscVar != null) {
            tL_emojiStatusCollectible.center_color = jscVar.center_color;
            tL_emojiStatusCollectible.edge_color = jscVar.edge_color;
            tL_emojiStatusCollectible.text_color = jscVar.text_color;
            tL_emojiStatusCollectible.pattern_color = jscVar.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static g8c q1(k2d k2dVar) {
        if (k2dVar == null || k2dVar.access_hash != 0 || k2dVar.fromMessageDialogId == 0 || k2dVar.fromMessageId == 0) {
            q8c q8cVar = new q8c();
            q8cVar.user_id = k2dVar.id;
            q8cVar.access_hash = k2dVar.access_hash;
            return q8cVar;
        }
        r8c r8cVar = new r8c();
        r8cVar.user_id = k2dVar.id;
        r8cVar.peer = w1(t9f.w0).n1(k2dVar.fromMessageDialogId);
        r8cVar.msg_id = k2dVar.fromMessageId;
        return r8cVar;
    }

    public static g8c r1(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return q1((k2d) tLObject);
        }
        if (tLObject instanceof bxb) {
            return o1((bxb) tLObject);
        }
        return null;
    }

    public static TLRPC.InputMedia s5(TLRPC.MessageMedia messageMedia) {
        byte b = 0;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            z5c z5cVar = new z5c(b);
            tL_inputMediaDocument.id = z5cVar;
            TLRPC.Document document = messageMedia.document;
            z5cVar.id = document.id;
            z5cVar.access_hash = document.access_hash;
            z5cVar.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return null;
        }
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
        w8c w8cVar = new w8c(b);
        tL_inputMediaPhoto.id = w8cVar;
        TLRPC.Photo photo = messageMedia.photo;
        w8cVar.id = photo.id;
        w8cVar.access_hash = photo.access_hash;
        w8cVar.file_reference = photo.file_reference;
        return tL_inputMediaPhoto;
    }

    public static boolean t0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
        return messageMedia instanceof TLRPC.TL_messageMediaDocument ? (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && messageMedia.document.id == messageMedia2.document.id : (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo.id == messageMedia2.photo.id;
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            if (k2dVar.access_hash == 0 && k2dVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (gj3.n(message.from_id) == k2dVar.id) {
                        k2dVar.fromMessageDialogId = j;
                        k2dVar.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            if (bxbVar.access_hash == 0 && bxbVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (gj3.n(message2.from_id) == (-bxbVar.id)) {
                        bxbVar.fromMessageDialogId = j;
                        bxbVar.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static zbc v1(tle tleVar) {
        if (tleVar.l <= 0) {
            ccc cccVar = new ccc();
            cccVar.slug = tleVar.c;
            return cccVar;
        }
        acc accVar = new acc();
        accVar.id = tleVar.l;
        accVar.access_hash = tleVar.m;
        return accVar;
    }

    public static mk7 w1(int i) {
        mk7 mk7Var;
        mk7 mk7Var2 = C5[i];
        if (mk7Var2 != null) {
            return mk7Var2;
        }
        synchronized (D5[i]) {
            mk7Var = C5[i];
            if (mk7Var == null) {
                mk7[] mk7VarArr = C5;
                mk7 mk7Var3 = new mk7(i);
                mk7VarArr[i] = mk7Var3;
                mk7Var = mk7Var3;
            }
        }
        return mk7Var;
    }

    public static ArrayList z0(y1d y1dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (y1dVar != null) {
            if (cls.isInstance(y1dVar.update)) {
                arrayList.add((rvc) cls.cast(y1dVar.update));
            }
            if (y1dVar.updates != null) {
                for (int i = 0; i < y1dVar.updates.size(); i++) {
                    rvc rvcVar = y1dVar.updates.get(i);
                    if (cls.isInstance(rvcVar)) {
                        arrayList.add((rvc) cls.cast(rvcVar));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j, String str, pp2 pp2Var) {
        tzd tzdVar;
        if (qe2.S(this.currentAccount, j)) {
            ktd ktdVar = new ktd();
            ktdVar.channel = j1(j);
            ktdVar.title = str;
            tzdVar = ktdVar;
        } else {
            tzd tzdVar2 = new tzd();
            tzdVar2.chat_id = j;
            tzdVar2.title = str;
            tzdVar = tzdVar2;
        }
        getConnectionsManager().sendRequest(tzdVar, new se7(this, pp2Var, (byte) 1), 64);
    }

    public final boolean A2(dc7 dc7Var) {
        return dc7Var != null && z2(dc7.E0(dc7Var.k));
    }

    public final void A3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 == 0 || j == 0) {
            return;
        }
        if ((i > 0 || i == Integer.MIN_VALUE) && gj3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j2));
            getSecretChatHelper().u(c1, arrayList, null);
            if (i > 0) {
                int currentTime = getConnectionsManager().getCurrentTime();
                cn7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new yk7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
            }
        }
    }

    public final void A4(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (j == 0) {
            nlc nlcVar = this.C3;
            int i = ex7.u1;
            if (nlcVar != null && TextUtils.equals(str, nlcVar.suggestion)) {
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
        oxd oxdVar = new oxd();
        oxdVar.suggestion = str;
        if (j == 0) {
            oxdVar.peer = new o8c();
        } else {
            oxdVar.peer = n1(j);
        }
        getConnectionsManager().sendRequest(oxdVar, new bg1((byte) 2));
    }

    public final void A5(TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        z5(0L, emojiStatus, tL_starGiftUnique, null);
    }

    public final void B() {
        if (this.m0 || !S1().h.isEmpty()) {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                m5(null);
                getNotificationCenter().k(ex7.r, new Object[0]);
            }
        } else {
            y4(1);
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.w;
        cn7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.r;
        cn7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        int i3 = messagesStorage3.n;
        cn7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.K();
        F4(true, i, i2, i3, messagesStorage4.s);
        dz7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        dz7.o0.b(new ry7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new r0e((byte) 3), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ss ssVar = this.r4;
        return (ssVar.p3.f() == 0 || ssVar.q3.f() == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B3(long j, int i, y4c y4cVar, int i2, long j2, boolean z) {
        long j3;
        NativeByteBuffer nativeByteBuffer;
        if (i == 0 || i2 < 0) {
            return;
        }
        y4c j1 = (gj3.y(j) && y4cVar == null) ? j1(j) : y4cVar;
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
                ug4.g(e, true);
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
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new sk7(messagesStorage, currentTime2, currentTime2, i2, i, j));
        }
        if (j1 != null) {
            f4e f4eVar = new f4e();
            f4eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(f4eVar, new pe7(this, j3, (byte) 6));
        } else {
            aud audVar = new aud();
            audVar.channel = j1;
            audVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(audVar, new pe7(this, j3, (byte) 5));
        }
    }

    public final void B4(af9 af9Var, String str) {
        int i;
        af9 af9Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long s;
        String str2;
        sp6 sp6Var = this.Y4;
        if (sp6Var != null) {
            long j2 = 0;
            jgd jgdVar = (jgd) sp6Var.f(0L);
            if (jgdVar == null) {
                sp6 sp6Var2 = this.Y4;
                jgd jgdVar2 = new jgd();
                sp6Var2.k(0L, jgdVar2);
                jgdVar = jgdVar2;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i = 1;
                if (i4 >= jgdVar.tags.size()) {
                    af9Var2 = af9Var;
                    z = false;
                    z2 = false;
                    break;
                }
                uoc uocVar = jgdVar.tags.get(i4);
                af9Var2 = af9Var;
                if (af9Var2.f(uocVar.reaction)) {
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = uocVar.title;
                    if (isEmpty) {
                        z = str3 != null;
                        uocVar.flags &= -2;
                        uocVar.title = null;
                    } else {
                        z = !TextUtils.equals(str3, str);
                        uocVar.flags |= 1;
                        uocVar.title = str;
                    }
                    z2 = true;
                } else {
                    i4++;
                }
            }
            if (!z2) {
                uoc uocVar2 = new uoc();
                uocVar2.reaction = af9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    uocVar2.title = str;
                }
                uocVar2.count = 1;
                jgdVar.tags.add(uocVar2);
                z = true;
            }
            if (z) {
                g7e g7eVar = new g7e();
                g7eVar.reaction = af9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    g7eVar.title = str;
                }
                getConnectionsManager().sendRequest(g7eVar, null);
                Collections.sort(jgdVar.tags, new wf6(this, (byte) 24));
                long j3 = 0;
                int i5 = 0;
                while (i5 < jgdVar.tags.size()) {
                    uoc uocVar3 = jgdVar.tags.get(i5);
                    if (uocVar3.count <= 0) {
                        j = j2;
                    } else {
                        TLRPC.Reaction reaction = uocVar3.reaction;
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
                            s = zz6.s(j4, j5);
                        } else {
                            long j6 = j3;
                            i2 = i;
                            s = reaction instanceof TLRPC.TL_reactionCustomEmoji ? zz6.s(j6, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id) : j6;
                        }
                        if ((uocVar3.flags & i2) != 0 && (str2 = uocVar3.title) != null) {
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
                            s = zz6.s(s, j7);
                        }
                        j3 = zz6.s(s, uocVar3.count);
                    }
                    i5++;
                    j2 = j;
                    i3 = 0;
                    i = 1;
                }
                jgdVar.hash = j3;
                M4(j2, jgdVar);
                getNotificationCenter().k(ex7.n3, Long.valueOf(j2));
            }
        }
    }

    public final void B5() {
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
            ze7 ze7Var = this.k4;
            if (ze7Var != null) {
                this.j4 = -1L;
                this.i4 = -1L;
                nm.r(ze7Var);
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
            ze7 ze7Var2 = new ze7(this, (byte) 10);
            this.k4 = ze7Var2;
            nm.i3(ze7Var2, longValue * 1000);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(Bundle bundle, e eVar, dc7 dc7Var, nr1 nr1Var) {
        k2d k2dVar;
        bxb bxbVar;
        ze zeVar;
        y1e y1eVar;
        byte b = 1;
        if (eVar != null) {
            long j = bundle.getLong("user_id", 0L);
            long j2 = bundle.getLong("chat_id", 0L);
            int i = bundle.getInt("message_id", 0);
            if (j != 0) {
                k2dVar = b2(Long.valueOf(j));
                bxbVar = null;
            } else if (j2 != 0) {
                bxbVar = O0(Long.valueOf(j2));
                k2dVar = null;
            } else {
                k2dVar = null;
                bxbVar = null;
            }
            if (k2dVar != null || bxbVar != null) {
                String I1 = bxbVar != null ? I1(bxbVar.restriction_reason) : I1(k2dVar.restriction_reason);
                if (I1 != null) {
                    k5(I1, eVar);
                    return false;
                }
                if (i != 0 && dc7Var != null && bxbVar != null && bxbVar.access_hash == 0) {
                    long E0 = dc7.E0(dc7Var.k);
                    if (!gj3.B(E0)) {
                        if (nr1Var != null) {
                            nr1Var.d();
                            zeVar = null;
                        } else {
                            zeVar = new ze(3, null, eVar.getParentActivity());
                        }
                        if (E0 < 0) {
                            bxbVar = O0(Long.valueOf(-E0));
                        }
                        if (E0 > 0 || !qe2.T(bxbVar)) {
                            y1e y1eVar2 = new y1e();
                            y1eVar2.id.add(l1(dc7Var.j1()));
                            y1eVar = y1eVar2;
                        } else {
                            bxb O0 = O0(Long.valueOf(-E0));
                            std stdVar = new std();
                            stdVar.channel = k1(O0);
                            stdVar.id.add(l1(dc7Var.j1()));
                            y1eVar = stdVar;
                        }
                        int sendRequest = getConnectionsManager().sendRequest(y1eVar, new hp0(this, (Object) zeVar, (Object) nr1Var, (Object) eVar, (Object) bundle, (byte) 10));
                        if (zeVar == null) {
                            nr1Var.b = new nb5((Object) this, sendRequest, (Object) eVar, (byte) 14);
                            nr1Var.d();
                            return false;
                        }
                        zeVar.setOnCancelListener(new wg(this, sendRequest, eVar, (byte) 2));
                        eVar.setVisibleDialog(zeVar);
                        zeVar.show();
                        return false;
                    }
                } else if (i != 0 && dc7Var != null && nr1Var != null) {
                    nr1Var.d();
                    nr1Var.b = s0(-j2, i, new cc7(nr1Var, eVar, bundle, b));
                    return false;
                }
            }
        }
        return true;
    }

    public final void C0(long j, boolean z) {
        bxb O0 = O0(Long.valueOf(j));
        if (O0 == null || !qe2.S(this.currentAccount, j)) {
            return;
        }
        if ((qe2.r0(O0) && !z) || O0.creator || qe2.p0(O0)) {
            return;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.flags = 256;
        int i = getUserConfig().i();
        tL_messageService.id = i;
        tL_messageService.local_id = i;
        if (!(O0 instanceof fzb) || z) {
            tL_messageService.date = getConnectionsManager().getCurrentTime();
        } else {
            tL_messageService.date = O0.date;
        }
        llc llcVar = new llc();
        tL_messageService.from_id = llcVar;
        llcVar.user_id = getUserConfig().e();
        hlc hlcVar = new hlc();
        tL_messageService.peer_id = hlcVar;
        hlcVar.channel_id = j;
        tL_messageService.dialog_id = -j;
        tL_messageService.post = true;
        jec jecVar = new jec();
        tL_messageService.action = jecVar;
        jecVar.users.add(Long.valueOf(getUserConfig().e()));
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(tL_messageService);
        arrayList.add(new dc7(this.currentAccount, tL_messageService, true, false));
        getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
        nm.h3(new cf7(this, j, arrayList, (byte) 4));
    }

    public final ukc C1(long j) {
        if (j >= 0) {
            llc llcVar = new llc();
            llcVar.user_id = j;
            return llcVar;
        }
        long j2 = -j;
        if (qe2.T(O0(Long.valueOf(j2)))) {
            hlc hlcVar = new hlc();
            hlcVar.channel_id = j2;
            return hlcVar;
        }
        jlc jlcVar = new jlc();
        jlcVar.chat_id = j2;
        return jlcVar;
    }

    public final boolean C2(long j) {
        ArrayList arrayList = this.N0;
        return !arrayList.isEmpty() && arrayList.contains(Long.valueOf(j));
    }

    public final void C3(dc7 dc7Var) {
        if (dc7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (dc7Var.k.mentioned) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ql7(messagesStorage, dc7Var.j1(), -dc7Var.k.peer_id.channel_id, dc7.E0(dc7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(dc7Var.j1()));
        long E0 = dc7.E0(dc7Var.k);
        getMessagesStorage().X0(0, 0, E0, arrayList);
        byte b = 2;
        byte b2 = 1;
        getNotificationCenter().k(ex7.E0, Long.valueOf(E0), arrayList);
        int j1 = dc7Var.j1();
        TLRPC.Message message = dc7Var.k;
        if (j1 < 0) {
            A3(dc7.E0(message), TLObject.FLAG_31, dc7Var.k.random_id);
            return;
        }
        if (message.peer_id.channel_id == 0) {
            f4e f4eVar = new f4e();
            f4eVar.id.add(Integer.valueOf(dc7Var.j1()));
            getConnectionsManager().sendRequest(f4eVar, new re7(this, b2));
        } else {
            aud audVar = new aud();
            audVar.channel = j1(dc7Var.k.peer_id.channel_id);
            audVar.id.add(Integer.valueOf(dc7Var.j1()));
            getConnectionsManager().sendRequest(audVar, new bg1(b));
        }
    }

    public final void C4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        k4e k4eVar = new k4e();
        k4eVar.order = new ArrayList<>();
        k4eVar.folder_id = i;
        byte b = 1;
        k4eVar.force = true;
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
                g0c g0cVar = (g0c) Y0.get(i3);
                if (!(g0cVar instanceof s0c)) {
                    boolean z = g0cVar.pinned;
                    long j2 = g0cVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(g0cVar.pinnedNum));
                        if (!gj3.B(g0cVar.id)) {
                            g8c n1 = n1(g0cVar.id);
                            bxb O0 = getMessagesController().O0(Long.valueOf(-g0cVar.id));
                            if (qe2.Y(O0)) {
                                w5c w5cVar = new w5c();
                                w5cVar.community = getMessagesController().j1(O0.id);
                                k4eVar.order.add(w5cVar);
                                objectSize = w5cVar.getObjectSize();
                            } else {
                                v5c v5cVar = new v5c();
                                v5cVar.peer = n1;
                                k4eVar.order.add(v5cVar);
                                objectSize = v5cVar.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gl7(messagesStorage, arrayList2, arrayList3, b));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(k4eVar.order.size());
                int size2 = k4eVar.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    k4eVar.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                ug4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(k4eVar, new pe7(this, j, (byte) 7));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            k4eVar.order = arrayList;
        }
        getConnectionsManager().sendRequest(k4eVar, new pe7(this, j, (byte) 7));
    }

    public final void C5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = gj3.g(emojiStatus);
        ConcurrentHashMap concurrentHashMap = this.l4;
        if (g != 0) {
            concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(g));
        } else if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        } else {
            concurrentHashMap.remove(Long.valueOf(j));
        }
        B5();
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
        int i = ex7.W;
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
        sp6 sp6Var = (sp6) this.v1.f(j);
        if (sp6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) sp6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return fj6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return fj6.M0(2131752131, null);
            }
        }
        dxb P0 = P0(j);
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
                        return fj6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return fj6.M0(2131752131, null);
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

    public final boolean D2(bxb bxbVar, k2d k2dVar) {
        tyb tybVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (bxbVar != null && k2dVar != null) {
            if (faf.D(k2dVar)) {
                return !qe2.r0(bxbVar);
            }
            dxb P0 = P0(bxbVar.id);
            if (P0 != null && (tybVar = P0.participants) != null && (arrayList = tybVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == k2dVar.id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D3(long j, long j2) {
        long j3;
        ArrayList m;
        wwe wweVar = this.m4;
        if (j2 == 0) {
            g0c g0cVar = (g0c) this.W.f(j);
            if (g0cVar != null) {
                g0cVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = wweVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                wweVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = wweVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                wweVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        g4e g4eVar = new g4e();
        g4eVar.peer = n1(j);
        if (j2 != 0 && !F2(j)) {
            g4eVar.top_msg_id = (int) j2;
            g4eVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(g4eVar, new bg1((byte) 2));
        ex7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void D4(int i, long j, boolean z) {
        a7b a7bVar = new a7b(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(a7bVar)) {
            return;
        }
        hashSet.add(a7bVar);
        this.n5.add(new Pair(a7bVar, new AtomicBoolean(z)));
        ze7 ze7Var = this.o5;
        nm.r(ze7Var);
        nm.h3(ze7Var);
    }

    public final void D5(sj7 sj7Var) {
        sj7 sj7Var2;
        TLRPC.EncryptedChat c1;
        bxb O0;
        ArrayList arrayList = this.y;
        if (sj7Var != null) {
            ArrayList arrayList2 = sj7Var.k;
            ArrayList arrayList3 = sj7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = sj7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                g0c g0cVar = (g0c) arrayList.get(i);
                boolean z = g0cVar instanceof r0c;
                if ((g0cVar instanceof q0c) || z) {
                    long j = g0cVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (gj3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        sj7Var2 = sj7Var;
                        if (sj7Var2.b(getAccountInstance(), j2, g0cVar, false)) {
                            if (x(g0cVar)) {
                                arrayList3.add(g0cVar);
                            }
                            arrayList2.add(g0cVar);
                        }
                        i++;
                        sj7Var = sj7Var2;
                    }
                }
                sj7Var2 = sj7Var;
                i++;
                sj7Var = sj7Var2;
            }
            G3(sj7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void E(long j, boolean z) {
        bxb O0 = O0(Long.valueOf(j));
        if (!qe2.T(O0) || O0.creator) {
            return;
        }
        sp6 sp6Var = this.W0;
        if (sp6Var.h(j) < 0) {
            if (qe2.p0(O0)) {
                z = false;
            }
            boolean z2 = z;
            sp6Var.k(j, Boolean.TRUE);
            ttd ttdVar = new ttd();
            ttdVar.channel = j1(j);
            ttdVar.participant = n1(getUserConfig().e());
            getConnectionsManager().sendRequest(ttdVar, new rf7((byte) 0, j, this, O0, z2));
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
            k2d b2 = b2(Long.valueOf(j));
            return z ? nm.G2(nm.E2(faf.k(b2, true))) : nm.G2(nm.E2(faf.r(b2)));
        }
        bxb O0 = O0(Long.valueOf(-j));
        return nm.G2(nm.E2(O0 == null ? "" : O0.title));
    }

    public final boolean E2(g0c g0cVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (hashMap.isEmpty()) {
            return false;
        }
        if (hashMap.containsKey(Long.valueOf(g0cVar.id)) || hashMap.containsKey(Long.valueOf(j))) {
            return true;
        }
        if (!(g0cVar instanceof r0c)) {
            return false;
        }
        for (Long l : hashMap.keySet()) {
            if (l.longValue() > 0) {
                k2d b2 = b2(l);
                if (b2 != null) {
                    j2 = b2.linked_community_id;
                }
                j2 = 0;
            } else {
                bxb O0 = O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    j2 = O0.linked_community_id;
                }
                j2 = 0;
            }
            if (j2 != 0 && (-j2) == g0cVar.id) {
                return true;
            }
        }
        return false;
    }

    public final void E3(long j, long j2) {
        long j3;
        ArrayList m;
        wwe wweVar = this.m4;
        if (j2 == 0) {
            g0c g0cVar = (g0c) this.W.f(j);
            if (g0cVar != null) {
                g0cVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = wweVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                wweVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = wweVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                wweVar.z(j4, true);
            }
        }
        getMessagesStorage().q2(0, j, j2, false);
        h4e h4eVar = new h4e();
        h4eVar.peer = n1(j);
        byte b = 2;
        if (j2 != 0) {
            if (F2(j)) {
                h4eVar.saved_peer_id = n1(j2);
                h4eVar.flags |= 2;
            } else {
                h4eVar.top_msg_id = (int) j2;
                h4eVar.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(h4eVar, new bg1(b));
        ex7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void E4(long j, k2d k2dVar, bxb bxbVar, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (k2dVar == null && bxbVar == null && encryptedChat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.commit();
        byte b = 2;
        if (gj3.B(j)) {
            if (encryptedChat == null || encryptedChat.access_hash == 0) {
                return;
            }
            q4e q4eVar = new q4e();
            a6c a6cVar = new a6c();
            q4eVar.peer = a6cVar;
            a6cVar.chat_id = encryptedChat.id;
            a6cVar.access_hash = encryptedChat.access_hash;
            getConnectionsManager().sendRequest(q4eVar, new bg1(b), 2);
            return;
        }
        if (!z) {
            x4e x4eVar = new x4e();
            if (bxbVar != null) {
                x4eVar.peer = n1(-bxbVar.id);
            } else if (k2dVar != null) {
                x4eVar.peer = n1(k2dVar.id);
            }
            getConnectionsManager().sendRequest(x4eVar, new bg1(b), 2);
            return;
        }
        jod jodVar = new jod();
        if (bxbVar != null) {
            jodVar.peer = n1(-bxbVar.id);
        } else if (k2dVar != null) {
            jodVar.peer = n1(k2dVar.id);
        }
        jodVar.message = "";
        jodVar.reason = foc.b;
        getConnectionsManager().sendRequest(jodVar, new bg1(b), 2);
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
    public final boolean E5(int i, long j, ArrayList arrayList) {
        long j2;
        dc7 dc7Var;
        boolean z;
        mk7 mk7Var;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        bxb O0;
        ib9 ib9Var;
        TLRPC.Message message;
        dc7 dc7Var2;
        dxb P0;
        y6c y6cVar;
        TLRPC.Message message2;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        boolean z6 = i == 1;
        Object[] objArr = i == 5;
        Object[] objArr2 = i == 9;
        boolean B = gj3.B(j);
        if (z6 || objArr == true || objArr2 == true) {
            j2 = 0;
            dc7Var = null;
            z = false;
        } else {
            if (!zt6.y("dialog_bar_replied", j, this.c4, false)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    dc7 dc7Var3 = (dc7) arrayList.get(i3);
                    if (dc7Var3 != null && !dc7Var3.r1 && (message2 = dc7Var3.k) != null && message2.out && !(message2 instanceof TLRPC.TL_messageService) && message2.peer_id != null && dc7.E0(message2) == j) {
                        x3(j);
                        break;
                    }
                    i3++;
                }
            }
            boolean z7 = false;
            z = false;
            long j3 = 0;
            dc7 dc7Var4 = null;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                dc7 dc7Var5 = (dc7) arrayList.get(i4);
                if (dc7Var4 != null) {
                    if (!B) {
                        if (dc7Var5.j1() <= dc7Var4.j1()) {
                            if (dc7Var5.j1() < 0) {
                            }
                            message = dc7Var5.k;
                        }
                    }
                }
                message = dc7Var5.k;
                long j4 = message.peer_id.channel_id;
                if (j4 != 0) {
                    j3 = j4;
                }
                dc7Var4 = dc7Var5;
                if ((message.action instanceof ofc) && (P0 = P0(message.peer_id.channel_id)) != null && ((y6cVar = P0.call) == null || y6cVar.id != dc7Var5.k.action.call.id)) {
                    h3(0, dc7Var5.k.peer_id.channel_id, true);
                }
                if (!z7 && !dc7Var5.b4()) {
                    z7 = true;
                }
                if (dc7Var5.b4() && !dc7Var5.B4() && !dc7.z3(dc7Var5.k)) {
                    if (dc7Var5.Z3()) {
                        if (dc7.j3(dc7Var5.k.media.document) ? getMessagesController().r4.c1.f : true) {
                            zz6 mediaDataController = getMediaDataController();
                            TLRPC.Message message3 = dc7Var5.k;
                            mediaDataController.c(message3.media.document, message3.date, dc7Var5.Y1);
                        }
                    } else if (!dc7Var5.S2() && (dc7Var5.G4() || dc7Var5.V2())) {
                        zz6 mediaDataController2 = getMediaDataController();
                        TLRPC.Message message4 = dc7Var5.k;
                        dc7Var2 = dc7Var5;
                        mediaDataController2.d(0, dc7Var2, message4.media.document, message4.date, false);
                        if (dc7Var2.b4() && dc7Var2.D4()) {
                            z = true;
                        }
                    }
                }
                dc7Var2 = dc7Var5;
                if (dc7Var2.b4()) {
                    z = true;
                }
            }
            dc7Var = dc7Var4;
            j2 = j3;
        }
        getMediaDataController().a1(arrayList, j, i, 0L, null, 0, null);
        final long j5 = j;
        if (i == 5) {
            jb9 f = jb9.f(this.currentAccount);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                dc7 dc7Var6 = (dc7) obj;
                if (dc7Var6.B4() && f.c(dc7.N1(dc7Var6.k)) == null && dc7.O1(dc7Var6.k) != null && f.d(dc7.O1(dc7Var6.k)) == null) {
                    String O1 = dc7.O1(dc7Var6.k);
                    ArrayList arrayList2 = f.c;
                    int size2 = arrayList2.size();
                    int i6 = size;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            ib9Var = null;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        int i8 = i7 + 1;
                        ib9Var = (ib9) obj2;
                        if (TextUtils.equals(O1, ib9Var.b)) {
                            break;
                        }
                        i7 = i8;
                    }
                    if (ib9Var == null) {
                        ib9Var = new ib9();
                        ib9Var.g = true;
                        ib9Var.b = dc7.O1(dc7Var6.k);
                        ib9Var.a = -1;
                        ib9Var.e = dc7Var6;
                        ib9Var.d = dc7Var6.j1();
                        f.c.add(ib9Var);
                    }
                    ib9Var.h.add(Integer.valueOf(dc7Var6.j1()));
                    nm.h3(new gz8(f, (byte) 17));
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
                dc7 dc7Var7 = (dc7) obj3;
                if (dc7Var7.j1() > 0 && (dc7Var7.k.action instanceof mfc)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(dc7Var7);
                }
            }
            if (arrayList3 != null) {
                getNotificationCenter().k(ex7.o0, Long.valueOf(j5), arrayList3);
            }
        }
        getNotificationCenter().k(1, Long.valueOf(j5), arrayList, Boolean.valueOf(z6), Integer.valueOf(i));
        if (dc7Var != null && !z6) {
            q0c q0cVar = (q0c) this.W.f(j5);
            if (!(dc7Var.k.action instanceof wec)) {
                if (q0cVar == null) {
                    bxb O02 = O0(Long.valueOf(j2));
                    if ((j2 == 0 || O02 != null) && (O02 == null || (!qe2.r0(O02) && !O02.min))) {
                        if (z21.a) {
                            StringBuilder o = nu8.o(j5, "not found dialog with id ", " dictCount = ");
                            o.append(this.W.m());
                            o.append(" allCount = ");
                            o.append(this.y.size());
                            ug4.b(o.toString());
                        }
                        final q0c q0cVar2 = new q0c();
                        q0cVar2.id = j5;
                        final int j1 = dc7Var.j1();
                        q0cVar2.top_message = j1;
                        q0cVar2.last_message_date = dc7Var.k.date;
                        q0cVar2.flags = qe2.T(O02) ? 1 : 0;
                        if (this.g0.get(j5, 0) > 0) {
                            q0cVar2.unread_count = this.g0.get(j5);
                            this.g0.delete(j5);
                            t2(j5, 0L, null);
                            if (m0()) {
                                z3 = true;
                                this.W.k(j5, q0cVar2);
                                this.y.add(q0cVar2);
                                ArrayList arrayList4 = new ArrayList();
                                for (i2 = 0; i2 < arrayList.size(); i2++) {
                                    dc7 dc7Var8 = (dc7) arrayList.get(i2);
                                    if (dc7Var8 != null && (dc7Var8.j1() == dc7Var.j1() || (dc7Var8.L2() && dc7Var.L2() && dc7Var8.i1() == dc7Var.i1()))) {
                                        arrayList4.add(dc7Var8);
                                        if (dc7Var8.k.peer_id.channel_id == 0) {
                                            this.a0.put(dc7Var8.j1(), dc7Var8);
                                            long j6 = dc7Var8.k.random_id;
                                            if (j6 != 0) {
                                                this.Y.k(j6, dc7Var8);
                                            }
                                        }
                                    }
                                }
                                this.X.k(j5, arrayList4);
                                this.o4.f(j5);
                                if (z3) {
                                    m5(null);
                                    getNotificationCenter().k(ex7.r, new Object[0]);
                                }
                                cn7 messagesStorage = getMessagesStorage();
                                vm7 vm7Var = new vm7() { // from class: ej7
                                    @Override // vm7
                                    public final void a(int i10) {
                                        mk7 mk7Var2 = mk7.this;
                                        if (i10 != -1) {
                                            if (i10 != 0) {
                                                q0cVar2.folder_id = i10;
                                                mk7Var2.m5(null);
                                                mk7Var2.getNotificationCenter().k(ex7.r, Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (j1 > 0) {
                                            long j7 = j5;
                                            if (gj3.B(j7)) {
                                                return;
                                            }
                                            mk7Var2.q3(mk7Var2.n1(j7), 0L);
                                        }
                                    }
                                };
                                mk7Var = this;
                                j5 = j;
                                messagesStorage.a.b(new bm7(messagesStorage, j, vm7Var, (byte) 1));
                                z2 = true;
                            }
                        }
                        z3 = false;
                        this.W.k(j5, q0cVar2);
                        this.y.add(q0cVar2);
                        ArrayList arrayList42 = new ArrayList();
                        while (i2 < arrayList.size()) {
                        }
                        this.X.k(j5, arrayList42);
                        this.o4.f(j5);
                        if (z3) {
                        }
                        cn7 messagesStorage2 = getMessagesStorage();
                        vm7 vm7Var2 = new vm7() { // from class: ej7
                            @Override // vm7
                            public final void a(int i10) {
                                mk7 mk7Var2 = mk7.this;
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        q0cVar2.folder_id = i10;
                                        mk7Var2.m5(null);
                                        mk7Var2.getNotificationCenter().k(ex7.r, Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                if (j1 > 0) {
                                    long j7 = j5;
                                    if (gj3.B(j7)) {
                                        return;
                                    }
                                    mk7Var2.q3(mk7Var2.n1(j7), 0L);
                                }
                            }
                        };
                        mk7Var = this;
                        j5 = j;
                        messagesStorage2.a.b(new bm7(messagesStorage2, j, vm7Var2, (byte) 1));
                        z2 = true;
                    }
                } else {
                    mk7Var = this;
                    if ((q0cVar.top_message <= 0 || dc7Var.j1() <= 0 || dc7Var.j1() <= q0cVar.top_message) && ((q0cVar.top_message >= 0 || dc7Var.j1() >= 0 || dc7Var.j1() >= q0cVar.top_message) && mk7Var.X.h(j5) >= 0 && q0cVar.top_message >= 0 && q0cVar.last_message_date > dc7Var.k.date)) {
                        z2 = false;
                    } else {
                        dc7 dc7Var9 = (dc7) mk7Var.a0.get(q0cVar.top_message);
                        if (dc7Var9 != null && dc7Var9.k.peer_id.channel_id == 0) {
                            mk7Var.a0.remove(q0cVar.top_message);
                        }
                        if (dc7Var9 != null) {
                            long j7 = dc7Var9.k.random_id;
                            if (j7 != 0) {
                                mk7Var.Y.l(j7);
                            }
                        }
                        q0cVar.top_message = dc7Var.j1();
                        q0cVar.last_message_date = dc7Var.k.date;
                        ArrayList arrayList5 = new ArrayList(1);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            dc7 dc7Var10 = (dc7) arrayList.get(i10);
                            if (dc7Var10 != null && (dc7Var10.j1() == dc7Var.j1() || (dc7Var10.L2() && dc7Var.L2() && dc7Var10.i1() == dc7Var.i1()))) {
                                arrayList5.add(dc7Var10);
                            }
                        }
                        mk7Var.X.k(j5, arrayList5);
                        mk7Var.o4.f(j5);
                        if (dc7Var.k.peer_id.channel_id == 0) {
                            mk7Var.a0.put(dc7Var.j1(), dc7Var);
                            long j8 = dc7Var.k.random_id;
                            if (j8 != 0) {
                                mk7Var.Y.k(j8, dc7Var);
                            }
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    mk7Var.m5(null);
                }
                if (z) {
                    mk7Var.getMediaDataController().y0(j5);
                }
                return z2;
            }
            if (q0cVar != null) {
                this.y.remove(q0cVar);
                this.I.remove(q0cVar);
                this.J.remove(q0cVar);
                this.L.remove(q0cVar);
                this.K.remove(q0cVar);
                this.M.remove(q0cVar);
                this.P.remove(q0cVar);
                int i11 = 0;
                while (true) {
                    sj7[] sj7VarArr = this.Q;
                    if (i11 >= sj7VarArr.length) {
                        break;
                    }
                    sj7 sj7Var = sj7VarArr[i11];
                    if (sj7Var != null) {
                        sj7Var.k.remove(q0cVar);
                        this.Q[i11].l.remove(q0cVar);
                    }
                    i11++;
                }
                this.w4.remove(q0cVar);
                this.N.remove(q0cVar);
                this.O.remove(q0cVar);
                this.H.remove(q0cVar);
                this.W.l(q0cVar.id);
                this.U.remove(Long.valueOf(q0cVar.id));
                this.V.remove(Long.valueOf(q0cVar.id));
                int i12 = this.X1.get(q0cVar.folder_id, 0);
                if (i12 > 0) {
                    this.X1.put(q0cVar.folder_id, i12 - 1);
                }
                this.X.l(q0cVar.id);
                ArrayList arrayList6 = (ArrayList) this.w.get(q0cVar.folder_id);
                if (arrayList6 != null) {
                    arrayList6.remove(q0cVar);
                }
                w4(q0cVar);
                dc7 dc7Var11 = (dc7) this.a0.get(q0cVar.top_message);
                if (dc7Var11 != null && dc7Var11.k.peer_id.channel_id == 0) {
                    this.a0.remove(q0cVar.top_message);
                }
                if (dc7Var11 != null) {
                    long j9 = dc7Var11.k.random_id;
                    if (j9 != 0) {
                        this.Y.l(j9);
                    }
                }
                z4 = false;
                q0cVar.top_message = 0;
                getNotificationsController().N(q0cVar.id);
                getNotificationCenter().k(ex7.R0, new Object[0]);
            } else {
                z4 = false;
            }
            if (!gj3.y(j5)) {
                return z4;
            }
            oe2 i1 = i1(-j5, z4, null);
            if (i1 != null && (O0 = O0(Long.valueOf(dc7Var.k.action.channel_id))) != null) {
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

    public final void F(int i, boolean z) {
        if (i >= 0) {
            SparseArray sparseArray = this.i0;
            oj7 oj7Var = (oj7) sparseArray.get(i);
            if (oj7Var != null) {
                if (oj7Var.a) {
                    return;
                }
                if (System.currentTimeMillis() - oj7Var.b <= this.r4.K1.f() * 1000 && !z) {
                    return;
                }
            }
            if (oj7Var == null) {
                oj7Var = new oj7();
                oj7Var.a = true;
                sparseArray.put(i, oj7Var);
            }
            oj7Var.a = false;
            evd evdVar = new evd();
            m5c m5cVar = new m5c();
            evdVar.chatlist = m5cVar;
            m5cVar.filter_id = i;
            getConnectionsManager().sendRequest(evdVar, new zi7((Object) this, i, (Object) oj7Var, (byte) 10));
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

    public final clc F1(long j) {
        clc clcVar;
        l2d c2 = c2(j);
        return (c2 == null || (clcVar = c2.settings) == null) ? (clc) this.l1.f(j) : clcVar;
    }

    public final boolean F2(long j) {
        bxb O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.monoforum;
    }

    public final boolean F3(bxb bxbVar, k2d k2dVar, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        tyb tybVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights == null) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
        if (bxbVar != null && k2dVar != null) {
            if (faf.D(k2dVar)) {
                tL_chatAdminRights2 = bxbVar.admin_rights;
            } else {
                dxb P0 = P0(bxbVar.id);
                if (P0 != null && (tybVar = P0.participants) != null && (arrayList = tybVar.participants) != null) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                        if (chatParticipant == null || chatParticipant.user_id != k2dVar.id) {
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
    public final void F4(boolean z, final int i, final int i2, final int i3, final int i4) {
        ydd yddVar;
        ydd yddVar2;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        int i5;
        sp6 sp6Var;
        k2d k2dVar;
        mk7 mk7Var;
        Integer num;
        bxb bxbVar;
        ArrayList arrayList;
        TLRPC.Message message;
        int i6;
        bxb bxbVar2;
        ArrayList arrayList2;
        final mk7 mk7Var2 = this;
        Integer num2 = 0;
        if (z) {
            if (mk7Var2.j2) {
                return;
            }
            mk7Var2.getUserConfig().x(1, false);
            mk7Var2.j2 = true;
            final byte b = 0;
            mk7Var2.getConnectionsManager().sendRequest(new h2e(), new RequestDelegate(mk7Var2) { // from class: lg7
                public final /* synthetic */ mk7 b;

                {
                    this.b = mk7Var2;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            if (tLObject != null) {
                                mk7 mk7Var3 = this.b;
                                mk7Var3.k2 = (ofd) tLObject;
                                for (int i7 = 0; i7 < mk7Var3.k2.dialogs.size(); i7++) {
                                    mk7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                mk7Var3.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                mk7 mk7Var4 = this.b;
                                mk7Var4.l2 = (ydd) tLObject;
                                mk7Var4.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            v0e v0eVar = new v0e();
            v0eVar.limit = 100;
            v0eVar.exclude_pinned = true;
            v0eVar.offset_peer = new o8c();
            final byte b2 = 1;
            getConnectionsManager().sendRequest(v0eVar, new RequestDelegate(this) { // from class: lg7
                public final /* synthetic */ mk7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            if (tLObject != null) {
                                mk7 mk7Var3 = this.b;
                                mk7Var3.k2 = (ofd) tLObject;
                                for (int i7 = 0; i7 < mk7Var3.k2.dialogs.size(); i7++) {
                                    mk7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                mk7Var3.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                mk7 mk7Var4 = this.b;
                                mk7Var4.l2 = (ydd) tLObject;
                                mk7Var4.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (mk7Var2.k2 == null || (yddVar = mk7Var2.l2) == null) {
            return;
        }
        int size = yddVar.messages.size();
        final int size2 = mk7Var2.l2.dialogs.size();
        mk7Var2.v0(mk7Var2.k2);
        mk7Var2.l2.dialogs.addAll(mk7Var2.k2.dialogs);
        mk7Var2.l2.messages.addAll(mk7Var2.k2.messages);
        mk7Var2.l2.users.addAll(mk7Var2.k2.users);
        mk7Var2.l2.chats.addAll(mk7Var2.k2.chats);
        sp6 sp6Var2 = new sp6();
        final sp6 sp6Var3 = new sp6();
        sp6 sp6Var4 = new sp6();
        sp6 sp6Var5 = new sp6();
        for (int i7 = 0; i7 < mk7Var2.l2.users.size(); i7++) {
            k2d k2dVar2 = mk7Var2.l2.users.get(i7);
            sp6Var4.k(k2dVar2.id, k2dVar2);
        }
        for (int i8 = 0; i8 < mk7Var2.l2.chats.size(); i8++) {
            bxb bxbVar3 = mk7Var2.l2.chats.get(i8);
            sp6Var5.k(bxbVar3.id, bxbVar3);
        }
        int i9 = 0;
        TLRPC.Message message2 = null;
        while (i9 < mk7Var2.l2.messages.size()) {
            TLRPC.Message message3 = mk7Var2.l2.messages.get(i9);
            if (i9 < size && (message2 == null || message3.date < message2.date)) {
                message2 = message3;
            }
            ukc ukcVar = message3.peer_id;
            int i10 = i9;
            long j = ukcVar.channel_id;
            if (j != 0) {
                bxb bxbVar4 = (bxb) sp6Var5.f(j);
                if (bxbVar4 != null && bxbVar4.left) {
                }
                dc7 dc7Var = new dc7(mk7Var2.currentAccount, message3, sp6Var4, sp6Var5, false, true);
                long E0 = dc7.E0(dc7Var.k);
                arrayList2 = (ArrayList) sp6Var3.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                arrayList2.add(dc7Var);
                sp6Var3.k(E0, arrayList2);
            } else {
                long j2 = ukcVar.chat_id;
                if (j2 != 0 && (bxbVar2 = (bxb) sp6Var5.f(j2)) != null && bxbVar2.migrated_to != null) {
                }
                dc7 dc7Var2 = new dc7(mk7Var2.currentAccount, message3, sp6Var4, sp6Var5, false, true);
                long E02 = dc7.E0(dc7Var2.k);
                arrayList2 = (ArrayList) sp6Var3.f(E02);
                if (arrayList2 == null) {
                }
                arrayList2.add(dc7Var2);
                sp6Var3.k(E02, arrayList2);
            }
            i9 = i10 + 1;
        }
        int i11 = 0;
        while (true) {
            int size3 = mk7Var2.l2.dialogs.size();
            yddVar2 = mk7Var2.l2;
            concurrentHashMap = mk7Var2.V;
            concurrentHashMap2 = mk7Var2.U;
            if (i11 >= size3) {
                break;
            }
            g0c g0cVar = yddVar2.dialogs.get(i11);
            gj3.w(g0cVar);
            long j3 = g0cVar.id;
            if (j3 != 0) {
                if (g0cVar.last_message_date == 0 && (arrayList = (ArrayList) sp6Var3.f(j3)) != null) {
                    int i12 = TLObject.FLAG_31;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        dc7 dc7Var3 = (dc7) arrayList.get(i13);
                        if (dc7Var3 != null && (message = dc7Var3.k) != null && (i6 = message.date) > i12) {
                            i12 = i6;
                        }
                    }
                    if (i12 > Integer.MIN_VALUE) {
                        g0cVar.last_message_date = i12;
                    }
                }
                boolean x = gj3.x(g0cVar);
                long j4 = g0cVar.id;
                if (x) {
                    bxb bxbVar5 = (bxb) sp6Var5.f(-j4);
                    if (bxbVar5 == null || !bxbVar5.left) {
                        mk7Var = this;
                        num = num2;
                        mk7Var.U0.put(-g0cVar.id, g0cVar.pts);
                    }
                } else {
                    mk7Var = this;
                    num = num2;
                    if (gj3.y(j4) && (bxbVar = (bxb) sp6Var5.f(-g0cVar.id)) != null && bxbVar.migrated_to != null) {
                        i11++;
                        mk7Var2 = mk7Var;
                        num2 = num;
                    }
                }
                sp6Var2.k(g0cVar.id, g0cVar);
                Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(g0cVar.id));
                if (num3 == null) {
                    num3 = num;
                }
                concurrentHashMap2.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num3.intValue(), g0cVar.read_inbox_max_id)));
                Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar.id));
                if (num4 == null) {
                    num4 = num;
                }
                concurrentHashMap.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num4.intValue(), g0cVar.read_outbox_max_id)));
                i11++;
                mk7Var2 = mk7Var;
                num2 = num;
            }
            mk7Var = this;
            num = num2;
            i11++;
            mk7Var2 = mk7Var;
            num2 = num;
        }
        zt5.T(yddVar2.messages);
        int i14 = 0;
        while (i14 < mk7Var2.l2.messages.size()) {
            TLRPC.Message message4 = mk7Var2.l2.messages.get(i14);
            aec aecVar = message4.action;
            if ((aecVar instanceof oec) && (k2dVar = (k2d) sp6Var4.f(aecVar.user_id)) != null && k2dVar.bot) {
                message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                message4.flags |= 64;
            }
            aec aecVar2 = message4.action;
            if ((aecVar2 instanceof wec) || (aecVar2 instanceof gec)) {
                i5 = size;
                sp6Var = sp6Var2;
                message4.unread = false;
                message4.media_unread = false;
            } else {
                ConcurrentHashMap concurrentHashMap3 = message4.out ? concurrentHashMap : concurrentHashMap2;
                Integer num5 = (Integer) concurrentHashMap3.get(Long.valueOf(message4.dialog_id));
                if (num5 == null) {
                    i5 = size;
                    sp6Var = sp6Var2;
                    num5 = Integer.valueOf(mk7Var2.getMessagesStorage().W(message4.dialog_id, message4.out));
                    concurrentHashMap3.put(Long.valueOf(message4.dialog_id), num5);
                } else {
                    i5 = size;
                    sp6Var = sp6Var2;
                }
                message4.unread = num5.intValue() < message4.id;
            }
            i14++;
            size = i5;
            sp6Var2 = sp6Var;
        }
        final int i15 = size;
        final sp6 sp6Var6 = sp6Var2;
        final cn7 messagesStorage = mk7Var2.getMessagesStorage();
        final ydd yddVar3 = mk7Var2.l2;
        final TLRPC.Message message5 = message2;
        messagesStorage.a.b(new Runnable(yddVar3, size2, i, i2, i3, i4, message5, i15, sp6Var6, sp6Var3) { // from class: ml7
            public final /* synthetic */ ydd b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int h;
            public final /* synthetic */ TLRPC.Message n;
            public final /* synthetic */ sp6 r;
            public final /* synthetic */ sp6 s;

            {
                this.r = sp6Var6;
                this.s = sp6Var3;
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
                cn7 cn7Var = cn7.this;
                final ydd yddVar4 = this.b;
                int i16 = this.c;
                int i17 = this.d;
                final int i18 = this.e;
                final int i19 = this.f;
                final int i20 = this.h;
                TLRPC.Message message6 = this.n;
                sp6 sp6Var7 = this.r;
                final sp6 sp6Var8 = this.s;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = yddVar4.dialogs.size() - i16;
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    int i21 = i16;
                    while (i21 < yddVar4.dialogs.size()) {
                        arrayList6.add(Long.valueOf(yddVar4.dialogs.get(i21).id));
                        i21++;
                        sp6Var7 = sp6Var7;
                    }
                    final sp6 sp6Var9 = sp6Var7;
                    int i22 = 0;
                    SQLiteCursor queryFinalized = cn7Var.b.queryFinalized("SELECT did, pinned FROM dialogs WHERE 1", new Object[0]);
                    int i23 = 0;
                    while (queryFinalized.next()) {
                        try {
                            TLRPC.Message message7 = message6;
                            long longValue = queryFinalized.longValue(i22);
                            int i24 = i17;
                            int intValue = queryFinalized.intValue(1);
                            if (!gj3.B(longValue)) {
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
                                cn7Var.p(e, z2);
                                SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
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
                                sQLiteDatabase = cn7Var.b;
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
                            sQLiteDatabase = cn7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    int i25 = i17;
                    TLRPC.Message message8 = message6;
                    Collections.sort(arrayList5, new hj4(longSparseIntArray, (byte) 2));
                    while (arrayList5.size() < size4) {
                        arrayList5.add(0, 0L);
                    }
                    queryFinalized.dispose();
                    String str = "(" + TextUtils.join(",", arrayList4) + ")";
                    cn7Var.b.beginTransaction();
                    cn7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM dialogs WHERE did IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM polls_v2 WHERE 1").stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM widget_state WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM widget_heights WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM media_v4 WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM messages_holes WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid IN " + str).stepThis().dispose();
                    cn7Var.b.commitTransaction();
                    int i26 = 0;
                    while (i26 < size4) {
                        g0c g0cVar2 = yddVar4.dialogs.get(i16 + i26);
                        if (!(g0cVar2 instanceof q0c) || g0cVar2.pinned) {
                            int indexOf = arrayList5.indexOf(Long.valueOf(g0cVar2.id));
                            int indexOf2 = arrayList6.indexOf(Long.valueOf(g0cVar2.id));
                            if (indexOf == -1 || indexOf2 == -1) {
                                arrayList3 = arrayList6;
                            } else if (indexOf == indexOf2) {
                                arrayList3 = arrayList6;
                                int i27 = longSparseIntArray.get(g0cVar2.id, -1);
                                if (i27 != -1) {
                                    g0cVar2.pinnedNum = i27;
                                }
                            } else {
                                arrayList3 = arrayList6;
                                int i28 = longSparseIntArray.get(((Long) arrayList5.get(indexOf2)).longValue(), -1);
                                if (i28 != -1) {
                                    g0cVar2.pinnedNum = i28;
                                }
                            }
                            if (g0cVar2.pinnedNum == 0) {
                                g0cVar2.pinnedNum = (size4 - i26) + i23;
                            }
                        } else {
                            arrayList3 = arrayList6;
                        }
                        i26++;
                        arrayList6 = arrayList3;
                    }
                    cn7Var.k1(yddVar4, 0);
                    cn7Var.H1(i25, i18, i19, i20);
                    int m = cn7Var.getUserConfig().m(0) + yddVar4.dialogs.size();
                    int i29 = message8.id;
                    int i30 = message8.date;
                    ukc ukcVar2 = message8.peer_id;
                    long j11 = ukcVar2.channel_id;
                    if (j11 != 0) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= yddVar4.chats.size()) {
                                j10 = 0;
                                break;
                            }
                            bxb bxbVar6 = yddVar4.chats.get(i31);
                            if (bxbVar6.id == j11) {
                                j10 = bxbVar6.access_hash;
                                break;
                            }
                            i31++;
                        }
                        j7 = j11;
                        j8 = j10;
                        j5 = 0;
                        j6 = 0;
                    } else {
                        long j12 = ukcVar2.chat_id;
                        if (j12 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= yddVar4.chats.size()) {
                                    j9 = 0;
                                    break;
                                }
                                bxb bxbVar7 = yddVar4.chats.get(i32);
                                if (bxbVar7.id == j12) {
                                    j9 = bxbVar7.access_hash;
                                    break;
                                }
                                i32++;
                            }
                            j6 = j12;
                            j8 = j9;
                            j5 = 0;
                            j7 = 0;
                        } else {
                            long j13 = ukcVar2.user_id;
                            if (j13 != 0) {
                                for (int i33 = 0; i33 < yddVar4.users.size(); i33++) {
                                    k2d k2dVar3 = yddVar4.users.get(i33);
                                    if (k2dVar3.id == j13) {
                                        j5 = j13;
                                        j8 = k2dVar3.access_hash;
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
                        cn7Var.getUserConfig().w(i37, i35, i36, j5, j6, j7, j8);
                        cn7Var.getUserConfig().y(i37, m);
                        i34 = i37 + 1;
                        i29 = i35;
                        i30 = i36;
                    }
                    cn7Var.getUserConfig().w = false;
                    cn7Var.getUserConfig().u(false);
                    final mk7 messagesController = cn7Var.getMessagesController();
                    messagesController.getClass();
                    Utilities.d.b(new Runnable() { // from class: si7
                        @Override // java.lang.Runnable
                        public final void run() {
                            mk7 mk7Var3 = mk7.this;
                            mk7Var3.d2 = false;
                            mk7Var3.getMessagesStorage().P1(i18);
                            mk7Var3.getMessagesStorage().O1(i19);
                            mk7Var3.getMessagesStorage().Q1(i20);
                            mk7Var3.Z0();
                            nm.h3(new f57(mk7Var3, yddVar4, sp6Var9, sp6Var8, (byte) 8));
                        }
                    });
                    SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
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
        mk7Var2.k2 = null;
        mk7Var2.l2 = null;
    }

    public final void F5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.L0.size(); i++) {
                ((sj7) this.L0.get(i)).p = false;
            }
        } else {
            if (!((sj7) this.L0.get(0)).d()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= this.L0.size()) {
                        break;
                    }
                    if (((sj7) this.L0.get(i2)).d()) {
                        this.L0.add(0, (sj7) this.L0.remove(i2));
                        break;
                    }
                    i2++;
                }
            }
            t3();
        }
        getMessagesStorage().E1();
        getNotificationCenter().k(ex7.P2, new Object[0]);
        S1().x.b();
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
        sp6 sp6Var = this.T1;
        sp6 clone = sp6Var != null ? sp6Var.clone() : null;
        sp6 sp6Var2 = this.U1;
        nm.h3(new gj7(this, clone, sp6Var2 != null ? sp6Var2.clone() : null, b));
        return true;
    }

    public final wcd G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new hi7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        sp6 sp6Var;
        k2d b2;
        h3d h3dVar;
        if ((!z || !gj3.D(j) || (b2 = b2(Long.valueOf(j))) == null || (h3dVar = b2.status) == null || h3dVar.expires >= 0) && (sp6Var = (sp6) this.c0.f(j)) != null) {
            return (CharSequence) sp6Var.f(j2);
        }
        return null;
    }

    public final boolean G2(long j) {
        bxb O0 = O0(Long.valueOf(-j));
        return qe2.p0(O0) && qe2.A(this.currentAccount, O0, 24);
    }

    public final void G3(sj7 sj7Var, ArrayList arrayList) {
        if (!this.S || sj7Var == null || sj7Var.d() || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(50, arrayList.size());
        long j = 1;
        for (int i = 0; i < min; i++) {
            j = (j * 31) + ((g0c) arrayList.get(i)).id;
        }
        int i2 = sj7Var.a;
        SparseArray sparseArray = this.T;
        Long l = (Long) sparseArray.get(i2);
        if (l == null || l.longValue() != j) {
            sparseArray.put(sj7Var.a, Long.valueOf(j));
            ArrayList arrayList2 = new ArrayList(min);
            for (int i3 = 0; i3 < min; i3++) {
                g0c g0cVar = (g0c) arrayList.get(i3);
                arrayList2.add(new Pair(Long.valueOf(g0cVar.id), Integer.valueOf(g0cVar.last_message_date)));
            }
            cn7 messagesStorage = getMessagesStorage();
            int i4 = sj7Var.a;
            messagesStorage.getClass();
            if (arrayList2.isEmpty()) {
                return;
            }
            messagesStorage.a.b(new jl7(messagesStorage, i4, arrayList2, (byte) 3));
        }
    }

    public final boolean G4(long j) {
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
        if (!w2((g0c) this.W.f(j))) {
            return false;
        }
        hashMap.put(Long.valueOf(j), 1);
        return true;
    }

    public final void G5() {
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
        sp6 sp6Var = new sp6();
        sp6 sp6Var2 = new sp6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (!it3.hasNext()) {
                this.h0 = sp6Var.m();
                nm.h3(new gj7(this, sp6Var, sp6Var2, (byte) 1));
                return;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Long l = (Long) entry.getKey();
            boolean B = gj3.B(l.longValue());
            Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                Integer num = (Integer) entry2.getKey();
                ArrayList arrayList = (ArrayList) entry2.getValue();
                sp6 sp6Var3 = new sp6();
                sp6 sp6Var4 = new sp6();
                sp6Var.k(l.longValue(), sp6Var3);
                sp6Var2.k(l.longValue(), sp6Var4);
                if (l.longValue() > 0 || B || arrayList.size() == i4) {
                    it = it3;
                    it2 = it4;
                    dk7 dk7Var = (dk7) arrayList.get(0);
                    k2d b2 = b2(Long.valueOf(dk7Var.b));
                    if (b2 == null) {
                        it3 = it;
                        it4 = it2;
                        i4 = 1;
                    } else {
                        boolean z = l.longValue() < 0 && !B;
                        lqc lqcVar = dk7Var.c;
                        if (lqcVar instanceof uqc) {
                            str = z ? fj6.a0("IsRecordingAudio", null, 2131748741, d2(b2)) : fj6.M0(2131745882, null);
                            i = 1;
                        } else {
                            if (lqcVar instanceof vqc) {
                                str = z ? fj6.a0("IsRecordingRound", null, 2131748740, d2(b2)) : fj6.M0(2131745881, null);
                            } else if (lqcVar instanceof erc) {
                                str = z ? fj6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : fj6.M0(2131745098, null);
                            } else {
                                if (lqcVar instanceof brc) {
                                    a03 = z ? fj6.a0("IsSendingAudio", null, 2131748736, d2(b2)) : fj6.M0(2131745105, null);
                                } else if (lqcVar instanceof frc) {
                                    a03 = z ? fj6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : fj6.M0(2131745098, null);
                                } else if (lqcVar instanceof wqc) {
                                    a03 = z ? fj6.a0("IsRecordingVideo", null, 2131748739, d2(b2)) : fj6.M0(2131745878, null);
                                } else if (lqcVar instanceof crc) {
                                    a03 = z ? fj6.a0("IsSendingFile", null, 2131748735, d2(b2)) : fj6.M0(2131745104, null);
                                } else if (lqcVar instanceof drc) {
                                    a03 = z ? fj6.a0("IsSendingPhoto", null, 2131748733, d2(b2)) : fj6.M0(2131745101, null);
                                } else if (lqcVar instanceof rqc) {
                                    i = 3;
                                    str = z ? fj6.a0("IsSendingGame", null, 2131748734, d2(b2)) : fj6.M0(2131745103, null);
                                } else {
                                    if (lqcVar instanceof sqc) {
                                        a0 = z ? fj6.a0("IsSelectingLocation", null, 2131748737, d2(b2)) : fj6.M0(2131745169, null);
                                    } else if (lqcVar instanceof nqc) {
                                        a0 = z ? fj6.a0("IsSelectingContact", null, 2131748738, d2(b2)) : fj6.M0(2131745170, null);
                                    } else {
                                        if (lqcVar instanceof qqc) {
                                            String str2 = ((qqc) lqcVar).emoticon;
                                            a02 = z ? fj6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b2), str2) : fj6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                        } else if (lqcVar instanceof oqc) {
                                            a02 = z ? fj6.a0("IsChoosingSticker", null, 2131748743, d2(b2)) : fj6.M0(2131752029, null);
                                        } else {
                                            a0 = z ? fj6.a0("IsTypingGroup", null, 2131748730, d2(b2)) : fj6.M0(2131743333, null);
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
                        k2d b22 = b2(Long.valueOf(((dk7) obj).b));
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
                            a04 = fj6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                        } else if (arrayList.size() > 2) {
                            try {
                                a04 = String.format(fj6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                            } catch (Exception unused) {
                                a04 = "LOC_ERR: AndMoreTypingGroup";
                            }
                        } else {
                            a04 = fj6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                        }
                        str = a04;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        str = null;
                    }
                }
                if (str != null) {
                    Paint paint = yle.D0;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setTypeface(nm.o());
                        paint.setTextSize(nm.M(14.0f));
                    }
                    sp6Var3.k(num.intValue(), oz3.m(str, paint.getFontMetricsInt(), false, null, 0));
                    sp6Var4.k(num.intValue(), Integer.valueOf(i2));
                }
                it3 = it;
                it4 = it2;
                i4 = 1;
            }
        }
    }

    public final void H(int i) {
        if (i == 0) {
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new tk7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        if (!getUserConfig().o() || this.B0) {
            return;
        }
        this.B0 = true;
        awd awdVar = new awd();
        awdVar.offset = z ? 0 : this.C0.size();
        awdVar.limit = z ? 20 : 100;
        getConnectionsManager().sendRequest(awdVar, new mk1((Object) this, z, (Object) awdVar, (byte) 8));
    }

    public final Integer H1(long j, long j2) {
        sp6 sp6Var = (sp6) this.d0.f(j);
        if (sp6Var == null) {
            return null;
        }
        return (Integer) sp6Var.f(j2);
    }

    public final boolean H2(long j) {
        bxb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        return qe2.V(O0) && O0.in_news;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H4(dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        long E0 = dc7.E0(dc7Var.k);
        int T0 = dc7Var.T0();
        messagesStorage.getClass();
        sp6 sp6Var = new sp6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        sp6Var.k(E0, arrayList);
        Object[] objArr = 0;
        messagesStorage.L(new lh7((Object) messagesStorage, (Object) sp6Var, false, (byte) 2));
        rwd rwdVar = new rwd();
        rwdVar.peer = n1(dc7.E0(dc7Var.k));
        TLRPC.Message message = dc7Var.k;
        rwdVar.receiver_id = s1(message != null ? message.ephemeralReceiverBotId : 0L);
        rwdVar.id = dc7Var.T0();
        getConnectionsManager().sendRequestTyped(rwdVar, new lr0(objArr == true ? 1 : 0));
    }

    public final boolean H5(ArrayList arrayList, long j) {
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
                dc7 dc7Var = (dc7) obj;
                if (dc7Var.D3() && !arrayList2.contains(Long.valueOf(dc7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(dc7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((dk7) arrayList4.get(i2)).b))) {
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

    public final void I(bxb bxbVar, k2d k2dVar, ak7 ak7Var) {
        TLRPC.ChatParticipant chatParticipant;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (bxbVar.megagroup || qe2.T(bxbVar)) {
            ttd ttdVar = new ttd();
            ttdVar.channel = j1(bxbVar.id);
            ttdVar.participant = q1(k2dVar);
            getConnectionsManager().sendRequest(ttdVar, new yj5(ak7Var, (byte) 10));
            return;
        }
        dxb P0 = P0(bxbVar.id);
        if (P0 == null) {
            ak7Var.a(false, null, null);
            return;
        }
        tyb tybVar = P0.participants;
        if (tybVar != null && (arrayList = tybVar.participants) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant != null && chatParticipant.user_id == k2dVar.id) {
                    break;
                }
            }
        }
        chatParticipant = null;
        boolean z = chatParticipant != null;
        tyb tybVar2 = P0.participants;
        ak7Var.a(z, (tybVar2 == null || tybVar2.admin_id != k2dVar.id) ? null : mf2.m0(true), null);
    }

    public final li1 I0() {
        li1 li1Var = this.n0;
        if (li1Var != null) {
            return li1Var;
        }
        synchronized (D5[this.currentAccount]) {
            li1 li1Var2 = this.n0;
            if (li1Var2 != null) {
                return li1Var2;
            }
            li1 li1Var3 = new li1(this.currentAccount);
            this.n0 = li1Var3;
            return li1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ooc oocVar = (ooc) arrayList.get(i);
            Set set = this.Q3;
            if ((set == null || !set.contains(oocVar.reason)) && !"sensitive".equals(oocVar.reason)) {
                if (!"all".equals(oocVar.platform)) {
                    if ("android".equals(oocVar.platform) || "android-ios".equals(oocVar.platform) || "ios-android".equals(oocVar.platform)) {
                        a.t();
                        if (!z21.a()) {
                        }
                    }
                    if (!"android-all".equals(oocVar.platform)) {
                    }
                }
                return oocVar.text;
            }
        }
        return null;
    }

    public final boolean I2(long j) {
        return j > 0 ? S2(c2(j)) : q2(O0(Long.valueOf(-j)));
    }

    public final boolean I3() {
        String str = (String) this.r4.u0.g;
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

    public final boolean I4() {
        String str = (String) this.r4.s0.g;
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

    public final void I5(long j, long j2, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        String str2 = str;
        O0(Long.valueOf(j));
        sp6 sp6Var = (sp6) this.v1.f(j);
        if (sp6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) sp6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        dxb P0 = P0(j);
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
        ex7.f(this.currentAccount).k(2, 0);
        ex7.f(this.currentAccount).k(ex7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.a.b(new bl7(c0, -j, j2, str2, (byte) 0));
    }

    public final void J(g0c g0cVar, g8c g8cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (gj3.B(g0cVar.id)) {
            return;
        }
        long j2 = g0cVar.id;
        sp6 sp6Var = this.Z0;
        if (sp6Var.h(j2) < 0) {
            q1e q1eVar = new q1e();
            if (g8cVar == null) {
                g8cVar = n1(g0cVar.id);
            }
            q1eVar.peer = g8cVar;
            q1eVar.limit = 1;
            sp6Var.k(g0cVar.id, Boolean.TRUE);
            if (z21.a) {
                nu8.r(g0cVar.id, new StringBuilder("checkLastDialogMessage for "));
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(q1eVar.peer.getObjectSize() + 60);
                } catch (Exception e) {
                    nativeByteBuffer = null;
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(14);
                    nativeByteBuffer.writeInt64(g0cVar.id);
                    nativeByteBuffer.writeInt32(g0cVar.top_message);
                    nativeByteBuffer.writeInt32(g0cVar.read_inbox_max_id);
                    nativeByteBuffer.writeInt32(g0cVar.read_outbox_max_id);
                    nativeByteBuffer.writeInt32(g0cVar.unread_count);
                    nativeByteBuffer.writeInt32(g0cVar.last_message_date);
                    nativeByteBuffer.writeInt32(g0cVar.pts);
                    nativeByteBuffer.writeInt32(g0cVar.flags);
                    nativeByteBuffer.writeBool(g0cVar.pinned);
                    nativeByteBuffer.writeInt32(g0cVar.pinnedNum);
                    nativeByteBuffer.writeInt32(g0cVar.unread_mentions_count);
                    nativeByteBuffer.writeBool(g0cVar.unread_mark);
                    nativeByteBuffer.writeInt32(g0cVar.folder_id);
                    q1eVar.peer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    ug4.g(exc, true);
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(q1eVar, new eg7((Object) this, (Object) g0cVar, j, (byte) 13));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(q1eVar, new eg7((Object) this, (Object) g0cVar, j, (byte) 13));
        }
    }

    public final int J0() {
        boolean p = getUserConfig().p();
        ss ssVar = this.r4;
        return (p ? ssVar.z1 : ssVar.y1).f();
    }

    public final n3a J1() {
        n3a n3aVar = this.k0;
        if (n3aVar != null) {
            return n3aVar;
        }
        synchronized (D5[this.currentAccount]) {
            n3a n3aVar2 = this.k0;
            if (n3aVar2 != null) {
                return n3aVar2;
            }
            n3a n3aVar3 = new n3a(this.currentAccount);
            this.k0 = n3aVar3;
            return n3aVar3;
        }
    }

    public final boolean J3() {
        return getUserConfig().p() || this.r4.v0.f;
    }

    public final void J4(Object obj, TLRPC.Document document) {
        if (obj != null) {
            byte b = 0;
            if (dc7.G3(document, false)) {
                i5e i5eVar = new i5e();
                z5c z5cVar = new z5c(b);
                i5eVar.id = z5cVar;
                z5cVar.id = document.id;
                z5cVar.access_hash = document.access_hash;
                byte[] bArr = document.file_reference;
                z5cVar.file_reference = bArr;
                if (bArr == null) {
                    z5cVar.file_reference = new byte[0];
                }
                i5eVar.unsave = false;
                getConnectionsManager().sendRequest(i5eVar, new oe5(this, obj, i5eVar, (byte) 21));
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
    public final void J5(long j) {
        long j2;
        int i;
        int i2;
        String str;
        sp6 sp6Var = this.Y4;
        if (sp6Var == null) {
            return;
        }
        jgd jgdVar = (jgd) sp6Var.f(j);
        long j3 = 0;
        if (jgdVar == null) {
            if (j == 0) {
                return;
            }
            sp6 sp6Var2 = this.Y4;
            jgd jgdVar2 = new jgd();
            sp6Var2.k(j, jgdVar2);
            jgdVar = jgdVar2;
        }
        Collections.sort(jgdVar.tags, new wf6(this, (byte) 25));
        int i3 = 0;
        long j4 = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 1;
            if (i4 >= jgdVar.tags.size()) {
                jgdVar.hash = j4;
                M4(j, jgdVar);
                getNotificationCenter().k(ex7.n3, Long.valueOf(j));
                return;
            }
            uoc uocVar = jgdVar.tags.get(i4);
            if (uocVar.count <= 0) {
                j2 = j3;
                i = i4;
            } else {
                TLRPC.Reaction reaction = uocVar.reaction;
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
                            j4 = zz6.s(j4, j5);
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
                        j4 = zz6.s(j4, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                    }
                }
                if (j == j2 && (uocVar.flags & 1) != 0 && (str = uocVar.title) != null) {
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
                    j4 = zz6.s(j4, j6);
                }
                j4 = zz6.s(j4, uocVar.count);
            }
            i4 = i + 1;
            j3 = j2;
            i3 = 0;
        }
    }

    public final void K(boolean z) {
        l01 l01Var;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((l01Var = this.K3) == null || l01Var.k() || z)) {
                this.Z4 = true;
                uxd uxdVar = new uxd();
                l01 l01Var2 = this.K3;
                uxdVar.hash = l01Var2 != null ? l01Var2.c : 0;
                if (l01Var2 != null && l01Var2.k()) {
                    uxdVar.hash = 0;
                }
                getConnectionsManager().sendRequest(uxdVar, new re7(this, (byte) 20));
            }
            if (this.a5) {
                return;
            }
            l01 l01Var3 = this.L3;
            if (l01Var3 == null || l01Var3.k() || z) {
                this.a5 = true;
                vxd vxdVar = new vxd();
                l01 l01Var4 = this.L3;
                vxdVar.hash = l01Var4 != null ? l01Var4.c : 0;
                if (l01Var4 != null && l01Var4.k()) {
                    vxdVar.hash = 0;
                }
                getConnectionsManager().sendRequest(vxdVar, new re7(this, (byte) 21));
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final gk7 K1() {
        gk7 gk7Var = this.r5;
        if (gk7Var != null) {
            return gk7Var;
        }
        gk7 gk7Var2 = new gk7(this.currentAccount);
        this.r5 = gk7Var2;
        return gk7Var2;
    }

    public final boolean K2(long j, boolean z) {
        g0c g0cVar = this.v2;
        if (g0cVar == null || g0cVar.id != j) {
            return false;
        }
        return !z || this.w2;
    }

    public final void K3(sj7 sj7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == sj7Var) {
                m5(null);
                getNotificationCenter().k(ex7.r, Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K4(long j, clc clcVar) {
        if (clcVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (clcVar.business_bot_id != 0) {
            edit.putLong(zt6.n(j, "dialog_botid"), clcVar.business_bot_id);
            edit.putString("dialog_boturl" + j, clcVar.business_bot_manage_url);
            edit.putInt("dialog_botflags" + j, (clcVar.business_bot_paused ? 1 : 0) + (clcVar.business_bot_can_reply ? 2 : 0));
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(zt6.n(j, "dialog_bar_paying_"), clcVar.charge_paid_message_stars);
        Object[] objArr = clcVar.spam && j > 0 && !v2(j);
        boolean i4 = i4(edit, j, clcVar.spam);
        int i = ex7.S0;
        int i2 = ex7.r;
        if (objArr == false) {
            if (sharedPreferences.getInt("dialog_bar_vis3" + j, 0) == 3) {
                edit.apply();
                if (i4) {
                    getNotificationCenter().k(i2, new Object[0]);
                }
                getNotificationCenter().k(i, Long.valueOf(j));
                return;
            }
        }
        boolean z = clcVar.flags == 0;
        if (z21.a) {
            StringBuilder o = nu8.o(j, "peer settings loaded for ", " add = ");
            o.append(clcVar.add_contact);
            o.append(" block = ");
            o.append(clcVar.block_contact);
            o.append(" spam = ");
            o.append(clcVar.report_spam);
            o.append(" share = ");
            o.append(clcVar.share_contact);
            o.append(" geo = ");
            o.append(clcVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(clcVar.geo_distance);
            o.append(" invite = ");
            o.append(clcVar.invite_members);
            ug4.b(o.toString());
        }
        edit.putInt(zt6.n(j, "dialog_bar_vis3"), z ? 1 : 2);
        edit.putBoolean("dialog_bar_share" + j, clcVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, clcVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, clcVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, clcVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, clcVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, clcVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, clcVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, clcVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, clcVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, clcVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, clcVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((clcVar.flags & 64) != 0) {
                edit.putInt(zt6.n(j, "dialog_bar_distance"), clcVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            clcVar.business_bot_id = 1271266957L;
            clcVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, clcVar);
        if (i4) {
            getNotificationCenter().k(i2, new Object[0]);
        }
        getNotificationCenter().k(i, Long.valueOf(j));
    }

    public final void K5(HashSet hashSet) {
        J5(0L);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            J5(((Long) it.next()).longValue());
        }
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
            this.t2 = getConnectionsManager().sendRequest(new cnd((byte) 26), new vi((Object) this, i, (Object) string, (Object) string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                nm.h3(new ei7(this, (byte) 19));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(final long j, final int i, long j2, y4c y4cVar) {
        int i2;
        int i3;
        y4c y4cVar2;
        NativeByteBuffer nativeByteBuffer;
        final long j3 = j2;
        if (yua.n(this.currentAccount).a || ((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue()) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        byte b = 2;
        byte b2 = 3;
        if (i != 1) {
            int i4 = longSparseIntArray.get(j);
            if (i4 == 0) {
                i4 = getMessagesStorage().Q(j);
                if (i4 != 0) {
                    this.U0.put(j, i4);
                } else if (i == 2 || i == 3) {
                    nm.h3(new ki7(this, j, b2));
                    return;
                }
            }
            if (i4 == 0) {
                nm.h3(new ki7(this, j, (byte) 4));
                return;
            } else {
                i2 = 100;
                i3 = i4;
            }
        } else if (longSparseIntArray.get(j) != 0) {
            nm.h3(new ki7(this, j, b));
            return;
        } else {
            i3 = 1;
            i2 = 1;
        }
        if (y4cVar == null) {
            bxb O0 = O0(Long.valueOf(j));
            if (O0 == null && (O0 = getMessagesStorage().S(j)) != null) {
                f4(O0, true);
            }
            y4cVar2 = k1(O0);
        } else {
            y4cVar2 = y4cVar;
        }
        if (y4cVar2.access_hash == 0) {
            if (j3 != 0) {
                getMessagesStorage().w1(j3);
            }
            nm.h3(new ki7(this, j, (byte) 5));
            return;
        }
        if (j3 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(y4cVar2.getObjectSize() + 16);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(25);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                y4cVar2.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                ug4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                this.V0.k(j, Boolean.TRUE);
                bee beeVar = new bee();
                beeVar.channel = y4cVar2;
                beeVar.filter = new uwb();
                beeVar.pts = i3;
                beeVar.limit = i2;
                beeVar.force = i != 3;
                if (z21.a) {
                }
                getConnectionsManager().sendRequest(beeVar, new RequestDelegate() { // from class: fj7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        bxb bxbVar;
                        mk7 mk7Var = mk7.this;
                        long j4 = j;
                        long j5 = j3;
                        if (tLObject == null) {
                            if (tL_error != null) {
                                nm.h3(new rg7(mk7Var, tL_error, j4, (byte) 0));
                                mk7Var.V0.e(j4);
                                if (j5 != 0) {
                                    mk7Var.getMessagesStorage().w1(j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        vkd vkdVar = (vkd) tLObject;
                        sp6 sp6Var = new sp6();
                        int i5 = 0;
                        for (int i6 = 0; i6 < vkdVar.users.size(); i6++) {
                            k2d k2dVar = vkdVar.users.get(i6);
                            sp6Var.k(k2dVar.id, k2dVar);
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= vkdVar.chats.size()) {
                                bxbVar = null;
                                break;
                            }
                            bxbVar = vkdVar.chats.get(i7);
                            if (bxbVar.id == j4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        bxb bxbVar2 = bxbVar;
                        ArrayList arrayList = new ArrayList();
                        if (!vkdVar.other_updates.isEmpty()) {
                            while (i5 < vkdVar.other_updates.size()) {
                                rvc rvcVar = vkdVar.other_updates.get(i5);
                                if (rvcVar instanceof nyc) {
                                    arrayList.add((nyc) rvcVar);
                                    vkdVar.other_updates.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                        }
                        mk7Var.getMessagesStorage().s1(vkdVar.users, vkdVar.chats, true, true);
                        nm.h3(new y57(mk7Var, vkdVar, (byte) 17));
                        mk7Var.getMessagesStorage().a.b(new jf7(mk7Var, arrayList, j4, vkdVar, bxbVar2, sp6Var, i, j5));
                    }
                });
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        }
        this.V0.k(j, Boolean.TRUE);
        bee beeVar2 = new bee();
        beeVar2.channel = y4cVar2;
        beeVar2.filter = new uwb();
        beeVar2.pts = i3;
        beeVar2.limit = i2;
        beeVar2.force = i != 3;
        if (z21.a) {
            ug4.b("start getChannelDifference with pts = " + i3 + " channelId = " + j);
        }
        getConnectionsManager().sendRequest(beeVar2, new RequestDelegate() { // from class: fj7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bxb bxbVar;
                mk7 mk7Var = mk7.this;
                long j4 = j;
                long j5 = j3;
                if (tLObject == null) {
                    if (tL_error != null) {
                        nm.h3(new rg7(mk7Var, tL_error, j4, (byte) 0));
                        mk7Var.V0.e(j4);
                        if (j5 != 0) {
                            mk7Var.getMessagesStorage().w1(j5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                vkd vkdVar = (vkd) tLObject;
                sp6 sp6Var = new sp6();
                int i5 = 0;
                for (int i6 = 0; i6 < vkdVar.users.size(); i6++) {
                    k2d k2dVar = vkdVar.users.get(i6);
                    sp6Var.k(k2dVar.id, k2dVar);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= vkdVar.chats.size()) {
                        bxbVar = null;
                        break;
                    }
                    bxbVar = vkdVar.chats.get(i7);
                    if (bxbVar.id == j4) {
                        break;
                    } else {
                        i7++;
                    }
                }
                bxb bxbVar2 = bxbVar;
                ArrayList arrayList = new ArrayList();
                if (!vkdVar.other_updates.isEmpty()) {
                    while (i5 < vkdVar.other_updates.size()) {
                        rvc rvcVar = vkdVar.other_updates.get(i5);
                        if (rvcVar instanceof nyc) {
                            arrayList.add((nyc) rvcVar);
                            vkdVar.other_updates.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                }
                mk7Var.getMessagesStorage().s1(vkdVar.users, vkdVar.chats, true, true);
                nm.h3(new y57(mk7Var, vkdVar, (byte) 17));
                mk7Var.getMessagesStorage().a.b(new jf7(mk7Var, arrayList, j4, vkdVar, bxbVar2, sp6Var, i, j5));
            }
        });
    }

    public final jgd L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            sp6 sp6Var = this.Y4;
            if (sp6Var == null) {
                return null;
            }
            return (jgd) sp6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new ki7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        return bool != null && bool.booleanValue() == z;
    }

    public final void L3(e eVar, k2d k2dVar, String str, int i, e21 e21Var, boolean z, boolean z2) {
        if (k2dVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (e21Var != null) {
            e21Var.b = new zn1(zArr, (byte) 5);
            e21Var.d();
        }
        wsb[] wsbVarArr = {r1};
        cg7 cg7Var = new cg7(this, eVar, e21Var, zArr, k2dVar, str, z, z2, wsbVarArr);
        zz6 mediaDataController = getMediaDataController();
        long j = k2dVar.id;
        wsb wsbVar = (wsb) mediaDataController.B1.get(j + "_" + j);
        if (k2dVar.bot_has_main_app) {
            cg7Var.run();
        } else {
            if (wsbVar != null) {
                cg7Var.run();
                return;
            }
            zz6 mediaDataController2 = getMediaDataController();
            long j2 = k2dVar.id;
            mediaDataController2.K0(j2, j2, false, i, new dg7(this, zArr, wsbVarArr, k2dVar, i, cg7Var));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean L4(String str, SparseIntArray sparseIntArray, SharedPreferences.Editor editor, ArrayList arrayList) {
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
            String str2 = arrayList.get(i) instanceof vcc ? ((vcc) arrayList.get(i)).value : null;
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
                    case ex7.S /* 30 */:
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

    public final boolean L5(long j, af9 af9Var, boolean z) {
        if (this.Y4 == null) {
            return false;
        }
        int i = 0;
        boolean z2 = false;
        while (i < 2) {
            long j2 = i == 0 ? 0L : j;
            if (i != 1 || j2 != 0) {
                jgd jgdVar = (jgd) this.Y4.f(j2);
                if (jgdVar == null) {
                    if (j2 != 0) {
                        sp6 sp6Var = this.Y4;
                        jgdVar = new jgd();
                        sp6Var.k(j2, jgdVar);
                    }
                }
                int i2 = 0;
                boolean z3 = false;
                while (i2 < jgdVar.tags.size()) {
                    uoc uocVar = jgdVar.tags.get(i2);
                    if (af9Var.f(uocVar.reaction)) {
                        int i3 = uocVar.count;
                        int max = Math.max(0, (z ? 1 : -1) + i3);
                        uocVar.count = max;
                        if (max <= 0) {
                            jgdVar.tags.remove(i2);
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
                    uoc uocVar2 = new uoc();
                    uocVar2.reaction = af9Var.g();
                    uocVar2.count = 1;
                    jgdVar.tags.add(uocVar2);
                    z2 = true;
                }
            }
            i++;
        }
        return z2;
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(bxb bxbVar, k2d k2dVar, ubf ubfVar) {
        if (bxbVar == null) {
            ubfVar.a(null);
            return;
        }
        ttd ttdVar = new ttd();
        ttdVar.channel = j1(bxbVar.id);
        ttdVar.participant = q1(k2dVar);
        getConnectionsManager().sendRequest(ttdVar, new ii1(ubfVar, (byte) 1));
    }

    public final void M1() {
        L1(0L, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (z21.a() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M2(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ooc oocVar = (ooc) arrayList.get(i);
                Set set = this.Q3;
                if (set == null || !set.contains(oocVar.reason)) {
                    if (!"all".equals(oocVar.platform)) {
                        if ("android".equals(oocVar.platform) || "android-ios".equals(oocVar.platform) || "ios-android".equals(oocVar.platform)) {
                            a.t();
                        }
                        if (!"android-all".equals(oocVar.platform)) {
                            continue;
                        }
                    }
                    if ("sensitive".equals(oocVar.reason)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M3(String str, final e eVar, final int i, final e21 e21Var) {
        bxb bxbVar;
        k2d k2dVar;
        if (str == null || eVar == null) {
            return;
        }
        TLObject g2 = g2(str);
        if (g2 instanceof k2d) {
            k2dVar = (k2d) g2;
            if (!k2dVar.min) {
                bxbVar = null;
            }
            k2dVar = null;
            bxbVar = null;
        } else {
            if (g2 instanceof bxb) {
                bxb bxbVar2 = (bxb) g2;
                if (!bxbVar2.min) {
                    bxbVar = bxbVar2;
                    k2dVar = null;
                }
            }
            k2dVar = null;
            bxbVar = null;
        }
        if (k2dVar != null) {
            N3(k2dVar, null, eVar, i);
            return;
        }
        if (bxbVar != null) {
            N3(null, bxbVar, eVar, 1);
            return;
        }
        if (eVar.getParentActivity() != null) {
            final ze[] zeVarArr = {new ze(3, null, eVar.getParentActivity())};
            final boolean[] zArr = {false};
            getMessagesController().e2().a(str, null, new ubf() { // from class: pg7
                @Override // ubf
                public final void a(Object obj) {
                    Long l = (Long) obj;
                    e21 e21Var2 = e21Var;
                    ze[] zeVarArr2 = zeVarArr;
                    try {
                        if (e21Var2 != null) {
                            e21Var2.b();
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
                        mk7 mk7Var = mk7.this;
                        if (longValue < 0) {
                            mk7Var.N3(null, mk7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                            return;
                        } else {
                            mk7Var.N3(mk7Var.b2(l), null, eVar2, i);
                            return;
                        }
                    }
                    if (eVar2.getParentActivity() != null) {
                        try {
                            if (eVar2 instanceof yv1) {
                                ((yv1) eVar2).gc();
                            }
                            v41.b0(eVar2).t(fj6.M0(2131747670, null), null).j();
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                }
            });
            if (e21Var == null) {
                nm.i3(new un6(zeVarArr, zArr, eVar, (byte) 26), 500L);
            } else {
                e21Var.b = new zn1(zArr, (byte) 6);
                e21Var.d();
            }
        }
    }

    public final void M4(long j, jgd jgdVar) {
        getMessagesStorage().a.b(new oj6((Object) this, j, (Object) jgdVar, (byte) 8));
    }

    public final void M5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        sp6 sp6Var;
        int i5;
        long currentTimeMillis = System.currentTimeMillis();
        byte b = 0;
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
            ek7 ek7Var = (ek7) arrayList2.get(i6);
            if (ek7Var.f <= elapsedRealtime) {
                P(ek7Var);
                arrayList2.remove(i6);
                this.O1.l(ek7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            ek7 ek7Var2 = (ek7) arrayList.get(i7);
            if (ek7Var2.f <= elapsedRealtime) {
                P(ek7Var2);
                arrayList.remove(i7);
                this.Q1.remove(ek7Var2.a + "_" + ek7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        yua n = yua.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            ava avaVar = n.R;
            if (!avaVar.c || !avaVar.b.isEmpty()) {
                avaVar.l();
            }
            if (n.x) {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                f7d f7dVar = n.c;
                if (n.r() && n.e() && (i5 = f7dVar.next_check) != 0 && (f7dVar.flags & 256) != 0 && currentTime >= i5 && n.r != i5) {
                    n.r = i5;
                    n.D();
                    n.d("daily", true);
                }
            } else {
                n.x = true;
                nm.h3(new uua(b));
                n.v("launch: " + u4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + yua.g(n.c));
                if (n.r()) {
                    n.d("launch", n.a || n.p());
                } else {
                    f7d f7dVar2 = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (f7dVar2 != null && (f7dVar2.required || f7dVar2.restricted || f7dVar2.limited))) {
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
                    gqd gqdVar = new gqd();
                    gqdVar.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(gqdVar, new re7(this, (byte) 10));
                }
            } else if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                this.J2 = (byte) 1;
                if (this.I2 != 0) {
                    getConnectionsManager().cancelRequest(this.I2, true);
                }
                gqd gqdVar2 = new gqd();
                gqdVar2.offline = false;
                this.I2 = getConnectionsManager().sendRequest(gqdVar2, new re7(this, (byte) 9));
            }
            if (this.S0.m() != 0) {
                for (int i8 = 0; i8 < this.S0.m(); i8++) {
                    long j6 = this.S0.j(i8);
                    if (Math.abs(currentTimeMillis - this.T0.valueAt(i8)) >= 1500) {
                        if (z21.a) {
                            ug4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        U3(0, j6);
                    }
                }
            }
            for (int i9 = 0; i9 < 3; i9++) {
                if (a2(i9) != 0 && Math.abs(currentTimeMillis - a2(i9)) >= 1500) {
                    if (z21.a) {
                        ug4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                    }
                    e4(i9, 0);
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
                    sp6Var = this.F0;
                    if (i10 >= m) {
                        break;
                    }
                    long j7 = sp6Var.j(i10);
                    a2e a2eVar = new a2e();
                    a2eVar.id = new ArrayList<>();
                    a2eVar.peer = n1(j7);
                    a2eVar.id = (ArrayList) this.F0.n(i10);
                    a2eVar.increment = i10 == 0;
                    getConnectionsManager().sendRequest(a2eVar, new eg7((Object) this, j7, (Object) a2eVar, (byte) 6));
                    i10++;
                    currentTime2 = currentTime2;
                    j4 = j4;
                }
                j = j4;
                i2 = currentTime2;
                sp6Var.b();
            } else {
                j = 1000;
                i2 = currentTime2;
            }
            if (this.H0 > 0) {
                nm.h3(new lf7(this, i2, b2));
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
                nm.h3(new ze7(this, (byte) 25));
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
                    d2e d2eVar = new d2e();
                    d2eVar.peer = n1(-keyAt2);
                    getConnectionsManager().sendRequest(d2eVar, new pe7(this, keyAt2, (byte) 12));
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
                    int i16 = b;
                    while (i16 < arrayList5.size()) {
                        Integer num = (Integer) arrayList5.get(i16);
                        ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                        long j8 = j5;
                        if (arrayList6 != null) {
                            int i17 = b;
                            while (i17 < arrayList6.size()) {
                                dk7 dk7Var = (dk7) arrayList6.get(i17);
                                int i18 = i;
                                int i19 = i16;
                                long j9 = currentTimeMillis;
                                if (dk7Var.a + (dk7Var.c instanceof rqc ? 30000 : 5900) < j9) {
                                    arrayList6.remove(dk7Var);
                                    i17--;
                                    i15 = i18;
                                }
                                i17++;
                                i = i18;
                                i16 = i19;
                                currentTimeMillis = j9;
                            }
                        }
                        long j10 = currentTimeMillis;
                        int i20 = i;
                        int i21 = i16;
                        if (arrayList6 == null || arrayList6.isEmpty()) {
                            concurrentHashMap.remove(num);
                            arrayList5.remove(i21);
                            i4 = i21 - 1;
                        } else {
                            i4 = i21;
                        }
                        i16 = i4 + 1;
                        j5 = j8;
                        i = i20;
                        currentTimeMillis = j10;
                        b = 0;
                    }
                }
                long j11 = currentTimeMillis;
                int i22 = i;
                long j12 = j5;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.b0.remove(l);
                    arrayList4.remove(i14);
                    i14--;
                }
                i14++;
                j5 = j12;
                i = i22;
                currentTimeMillis = j11;
                b = 0;
            }
            j2 = currentTimeMillis;
            i3 = i;
            j3 = j5;
            G5();
            if (i15 != 0) {
                nm.h3(new ze7(this, (byte) 26));
            }
        }
        if (yle.o == i3 && Math.abs(j2 - y5) >= 60) {
            nm.h3(this.F2);
            y5 = j2;
        }
        if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
            nm.h3(this.G2);
            z5 = j2;
        }
        if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
            PushListenerController.sendRegistrationToServer(apa.e, apa.f);
        }
        getLocationController().t();
        L(false);
        if (this.D2 > getConnectionsManager().getCurrentTime() || this.C2 || !getUserConfig().o()) {
            return;
        }
        this.C2 = true;
        getConnectionsManager().sendRequest(new cnd((byte) 28), new re7(this, (byte) 0));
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
        getMessagesStorage().a.b(new Runnable() { // from class: qe7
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
                mk7 mk7Var;
                int i;
                final long j3;
                long j4;
                int i2;
                final mk7 mk7Var2;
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
                mk7 mk7Var3 = mk7.this;
                String str5 = str3;
                final long j7 = j;
                String str6 = str4;
                try {
                    if (j6 == 0) {
                        try {
                            SQLiteDatabase sQLiteDatabase = mk7Var3.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            mk7Var = mk7Var3;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id, state FROM " + str5 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7, new Object[0]);
                            i = 0;
                        } catch (SQLiteException e) {
                            e = e;
                            mk7Var = mk7Var3;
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
                        mk7Var = mk7Var3;
                        SQLiteDatabase sQLiteDatabase2 = mk7Var.getMessagesStorage().b;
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
                            SQLiteDatabase sQLiteDatabase3 = mk7Var.getMessagesStorage().b;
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
                        SQLiteDatabase sQLiteDatabase4 = mk7Var.getMessagesStorage().b;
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
                        mk7Var2 = mk7Var;
                        if (i722 != 0) {
                            i2 = i822;
                            ng7 ng7Var = new ng7(mk7Var2, j3, j5, i2, arrayList, (byte) 1);
                            arrayList = arrayList;
                            j4 = j5;
                            nm.h3(ng7Var);
                        }
                    } else if (j6 == 0) {
                        f2e f2eVar = new f2e();
                        v5c v5cVar = new v5c();
                        mk7Var2 = mk7Var;
                        v5cVar.peer = mk7Var2.n1(j7);
                        f2eVar.peers.add(v5cVar);
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mk7Var2.currentAccount);
                        final byte b = 3;
                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: mg7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b) {
                                    case 0:
                                        if (tLObject != null) {
                                            ofd ofdVar = (ofd) tLObject;
                                            nm.h3(new ng7(mk7Var2, j7, ofdVar.dialogs.size() != 0 ? ofdVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            nm.h3(new df7(mk7Var2, j7, j6, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            ued uedVar = (ued) tLObject;
                                            nm.h3(new ng7(mk7Var2, j7, j6, uedVar.topics.size() != 0 ? uedVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            ofd ofdVar2 = (ofd) tLObject;
                                            nm.h3(new ng7(mk7Var2, j7, ofdVar2.dialogs.size() != 0 ? ofdVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            cgd cgdVar = (cgd) tLObject;
                                            nm.h3(new ng7(mk7Var2, j7, j6, cgdVar.dialogs.size() != 0 ? cgdVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            ued uedVar2 = (ued) tLObject;
                                            nm.h3(new ng7(mk7Var2, j7, j6, uedVar2.topics.size() != 0 ? uedVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        arrayList = arrayList;
                        j5 = j7;
                        j3 = j6;
                        connectionsManager.sendRequest(f2eVar, requestDelegate);
                    } else {
                        mk7Var2 = mk7Var;
                        if (mk7Var2.F2(j7)) {
                            t2e t2eVar = new t2e();
                            t2eVar.ids.add(mk7Var2.n1(j6));
                            t2eVar.parent_peer = mk7Var2.n1(j7);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(mk7Var2.currentAccount);
                            final byte b2 = 4;
                            RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: mg7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b2) {
                                        case 0:
                                            if (tLObject != null) {
                                                ofd ofdVar = (ofd) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, ofdVar.dialogs.size() != 0 ? ofdVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                nm.h3(new df7(mk7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                ued uedVar = (ued) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, j6, uedVar.topics.size() != 0 ? uedVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                ofd ofdVar2 = (ofd) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, ofdVar2.dialogs.size() != 0 ? ofdVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                cgd cgdVar = (cgd) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, j6, cgdVar.dialogs.size() != 0 ? cgdVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                ued uedVar2 = (ued) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, j6, uedVar2.topics.size() != 0 ? uedVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager2.sendRequest(t2eVar, requestDelegate2);
                        } else {
                            n1e n1eVar = new n1e();
                            n1eVar.topics.add(Integer.valueOf((int) j6));
                            n1eVar.peer = mk7Var2.getMessagesController().n1(j7);
                            ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(mk7Var2.currentAccount);
                            final byte b3 = 5;
                            RequestDelegate requestDelegate3 = new RequestDelegate() { // from class: mg7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b3) {
                                        case 0:
                                            if (tLObject != null) {
                                                ofd ofdVar = (ofd) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, ofdVar.dialogs.size() != 0 ? ofdVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                nm.h3(new df7(mk7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                ued uedVar = (ued) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, j6, uedVar.topics.size() != 0 ? uedVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                ofd ofdVar2 = (ofd) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, ofdVar2.dialogs.size() != 0 ? ofdVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                cgd cgdVar = (cgd) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, j6, cgdVar.dialogs.size() != 0 ? cgdVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                ued uedVar2 = (ued) tLObject;
                                                nm.h3(new ng7(mk7Var2, j7, j6, uedVar2.topics.size() != 0 ? uedVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager3.sendRequest(n1eVar, requestDelegate3);
                        }
                    }
                    j4 = j5;
                    i2 = i822;
                } else {
                    j3 = j6;
                    j4 = j7;
                    i2 = i822;
                    mk7Var2 = mk7Var;
                }
                if (z2) {
                    if (i922 == 0) {
                        if (i722 != 0) {
                            nm.h3(new ng7(mk7Var2, j3, j4, i2, arrayList, (byte) 0));
                            return;
                        }
                        return;
                    }
                    if (j6 == 0) {
                        f2e f2eVar2 = new f2e();
                        v5c v5cVar2 = new v5c();
                        v5cVar2.peer = mk7Var2.n1(j4);
                        f2eVar2.peers.add(v5cVar2);
                        final byte b4 = 0;
                        final mk7 mk7Var4 = mk7Var2;
                        final long j8 = j4;
                        ConnectionsManager.getInstance(mk7Var2.currentAccount).sendRequest(f2eVar2, new RequestDelegate() { // from class: mg7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            ofd ofdVar = (ofd) tLObject;
                                            nm.h3(new ng7(mk7Var4, j8, ofdVar.dialogs.size() != 0 ? ofdVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            nm.h3(new df7(mk7Var4, j8, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            ued uedVar = (ued) tLObject;
                                            nm.h3(new ng7(mk7Var4, j8, j3, uedVar.topics.size() != 0 ? uedVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            ofd ofdVar2 = (ofd) tLObject;
                                            nm.h3(new ng7(mk7Var4, j8, ofdVar2.dialogs.size() != 0 ? ofdVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            cgd cgdVar = (cgd) tLObject;
                                            nm.h3(new ng7(mk7Var4, j8, j3, cgdVar.dialogs.size() != 0 ? cgdVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            ued uedVar2 = (ued) tLObject;
                                            nm.h3(new ng7(mk7Var4, j8, j3, uedVar2.topics.size() != 0 ? uedVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final long j9 = j4;
                    if (mk7Var2.F2(j9)) {
                        t2e t2eVar2 = new t2e();
                        t2eVar2.ids.add(mk7Var2.n1(j3));
                        t2eVar2.parent_peer = mk7Var2.n1(j9);
                        final mk7 mk7Var5 = mk7Var2;
                        final byte b5 = 1;
                        ConnectionsManager.getInstance(mk7Var2.currentAccount).sendRequest(t2eVar2, new RequestDelegate() { // from class: mg7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b5) {
                                    case 0:
                                        if (tLObject != null) {
                                            ofd ofdVar = (ofd) tLObject;
                                            nm.h3(new ng7(mk7Var5, j9, ofdVar.dialogs.size() != 0 ? ofdVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            nm.h3(new df7(mk7Var5, j9, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            ued uedVar = (ued) tLObject;
                                            nm.h3(new ng7(mk7Var5, j9, j3, uedVar.topics.size() != 0 ? uedVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            ofd ofdVar2 = (ofd) tLObject;
                                            nm.h3(new ng7(mk7Var5, j9, ofdVar2.dialogs.size() != 0 ? ofdVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            cgd cgdVar = (cgd) tLObject;
                                            nm.h3(new ng7(mk7Var5, j9, j3, cgdVar.dialogs.size() != 0 ? cgdVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            ued uedVar2 = (ued) tLObject;
                                            nm.h3(new ng7(mk7Var5, j9, j3, uedVar2.topics.size() != 0 ? uedVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    n1e n1eVar2 = new n1e();
                    n1eVar2.topics.add(Integer.valueOf((int) j3));
                    n1eVar2.peer = mk7Var2.getMessagesController().n1(j9);
                    final mk7 mk7Var6 = mk7Var2;
                    final byte b6 = 2;
                    ConnectionsManager.getInstance(mk7Var2.currentAccount).sendRequest(n1eVar2, new RequestDelegate() { // from class: mg7
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (b6) {
                                case 0:
                                    if (tLObject != null) {
                                        ofd ofdVar = (ofd) tLObject;
                                        nm.h3(new ng7(mk7Var6, j9, ofdVar.dialogs.size() != 0 ? ofdVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tLObject != null) {
                                        nm.h3(new df7(mk7Var6, j9, j3, arrayList));
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (tLObject != null) {
                                        ued uedVar = (ued) tLObject;
                                        nm.h3(new ng7(mk7Var6, j9, j3, uedVar.topics.size() != 0 ? uedVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (tLObject != null) {
                                        ofd ofdVar2 = (ofd) tLObject;
                                        nm.h3(new ng7(mk7Var6, j9, ofdVar2.dialogs.size() != 0 ? ofdVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (tLObject != null) {
                                        cgd cgdVar = (cgd) tLObject;
                                        nm.h3(new ng7(mk7Var6, j9, j3, cgdVar.dialogs.size() != 0 ? cgdVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                        break;
                                    }
                                    break;
                                default:
                                    if (tLObject != null) {
                                        ued uedVar2 = (ued) tLObject;
                                        nm.h3(new ng7(mk7Var6, j9, j3, uedVar2.topics.size() != 0 ? uedVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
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
    public final nj7 N0(long j) {
        nj7 nj7Var;
        otd otdVar;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            nj7Var = (nj7) this.W4.get(Long.valueOf(j));
            if (nj7Var == null || nj7Var.a == p) {
                return nj7Var;
            }
        } else {
            nj7Var = null;
        }
        if (j > 0) {
            gsd gsdVar = new gsd();
            gsdVar.bot = s1(j);
            otdVar = gsdVar;
        } else {
            otd otdVar2 = new otd();
            if (j != 0) {
                otdVar2.channel = j1(-j);
            }
            otdVar = otdVar2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(otdVar, new cx6(this, p, j, (byte) 1));
        return nj7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        jgd jgdVar;
        boolean z;
        sp6 sp6Var = this.Y4;
        if (sp6Var == null || (jgdVar = (jgd) sp6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < jgdVar.tags.size(); i++) {
            TLRPC.Reaction reaction2 = jgdVar.tags.get(i).reaction;
            Paint paint = bf9.T;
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
                return jgdVar.tags.get(i).title;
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N3(k2d k2dVar, bxb bxbVar, e eVar, int i) {
        String I1;
        boolean z;
        if ((k2dVar == null && bxbVar == null) || eVar == null) {
            return;
        }
        boolean z2 = false;
        if (bxbVar != null) {
            I1 = I1(bxbVar.restriction_reason);
        } else {
            I1 = I1(k2dVar.restriction_reason);
            if (i != 3 && k2dVar.bot) {
                if (LaunchActivity.R().getLastStoryViewer() == null) {
                    i = 1;
                    z = true;
                } else {
                    z = false;
                    i = 1;
                }
                e R = LaunchActivity.R();
                boolean z3 = !(R instanceof an3) || (R instanceof yq6);
                if (I1 == null) {
                    k5(I1, eVar);
                    return;
                }
                Bundle bundle = new Bundle();
                if (bxbVar != null) {
                    bundle.putLong("chat_id", bxbVar.id);
                } else {
                    bundle.putLong("user_id", k2dVar.id);
                }
                if (i == 0) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                if (i == 2) {
                    if (!qe2.c0(bxbVar)) {
                        eVar.presentFragment(new yv1(bundle), !z3, true);
                        return;
                    } else {
                        HashSet hashSet = xxe.v1;
                        eVar.presentFragment(xxe.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle), !z3, true);
                        return;
                    }
                }
                if (!qe2.c0(bxbVar)) {
                    yv1 yv1Var = new yv1(bundle);
                    if (z && !z3) {
                        z2 = true;
                    }
                    eVar.presentFragment(yv1Var, z2);
                    return;
                }
                HashSet hashSet2 = xxe.v1;
                e N0 = xxe.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle);
                if (z && !z3) {
                    z2 = true;
                }
                eVar.presentFragment(N0, z2);
                return;
            }
        }
        z = false;
        e R2 = LaunchActivity.R();
        if (R2 instanceof an3) {
        }
        if (I1 == null) {
        }
    }

    public final void N4(xle xleVar, wle wleVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme = wleVar != null ? wleVar.r : xleVar.J;
        if (tL_theme != null) {
            zod zodVar = new zod();
            pbc pbcVar = new pbc();
            pbcVar.id = tL_theme.id;
            pbcVar.access_hash = tL_theme.access_hash;
            zodVar.theme = pbcVar;
            zodVar.unsave = z2;
            getConnectionsManager().sendRequest(zodVar, new bg1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (z2) {
            return;
        }
        l2(xleVar, wleVar, z);
    }

    public final void N5(String str, TLObject tLObject, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.e;
        concurrentHashMap.remove(str);
        if (z) {
            concurrentHashMap.put(str.toLowerCase(), tLObject);
        }
    }

    public final void O() {
        jx2 contactsController = getContactsController();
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
        Utilities.e.b(new nw2(contactsController, (byte) 4));
        MediaController.x().j();
        dz7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        byte b2 = 2;
        dz7.o0.b(new ry7(notificationsController, b2));
        oha sendMessagesHelper = getSendMessagesHelper();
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
        t7a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        zk6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        zk6.s();
        Utilities.d.b(new qk6(locationController, b2));
        zz6 mediaDataController = getMediaDataController();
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
        byte b3 = 5;
        if (Build.VERSION.SDK_INT >= 25) {
            Utilities.e.b(new ln6(b3));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        nm.h3(new mz6(mediaDataController, b3));
        mediaDataController.x1.b();
        mediaDataController.y1.b();
        mediaDataController.z1.edit().clear().apply();
        mediaDataController.u1.b();
        mediaDataController.l().edit().clear().apply();
        mediaDataController.B1.clear();
        mediaDataController.D1.clear();
        mediaDataController.E1.b();
        getColorPalette().a();
        this.o4.k();
        J1().a();
        c cVar = c.U[this.currentAccount];
        if (cVar != null) {
            fb5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            ka5 ka5Var = cVar.o;
            if (ka5Var != null) {
                ka5Var.b();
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
            pb5 pb5Var = cVar.t;
            if (pb5Var != null) {
                pb5Var.h();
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
        bb5 bb5Var = bb5.y[i4];
        if (bb5Var != null) {
            int i5 = bb5Var.a;
            if (bb5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(bb5Var.e, true);
                bb5Var.e = -1;
            }
            bb5Var.b();
            nm.r(bb5Var.h);
            nm.r(bb5Var.i);
            bb5Var.g = -1;
            bb5Var.f = null;
            bb5Var.r();
            bb5Var.m = -1L;
            bb5Var.j = 0;
            bb5Var.l = false;
            bb5Var.b = null;
            bb5Var.c = 0L;
            bb5Var.d = 0L;
            bb5Var.k = 0;
            bb5Var.v.clear();
            bb5.m(i5).edit().clear().apply();
        }
        bb5.m(i4).edit().clear().apply();
        xfb xfbVar = this.j0;
        if (xfbVar != null) {
            xfbVar.p();
        }
        o7f o7fVar = this.l0;
        if (o7fVar != null) {
            o7fVar.a();
        }
        Utilities.d.b(new tua(yua.n(this.currentAccount), b));
        this.s3 = false;
        an3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        zt6.j(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        sj7[] sj7VarArr = this.Q;
        sj7VarArr[1] = null;
        sj7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new ei7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            sp6[] sp6VarArr = this.e0;
            if (i8 >= sp6VarArr.length) {
                break;
            }
            sp6 sp6Var = sp6VarArr[i8];
            if (sp6Var != null) {
                sp6Var.b();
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
        Utilities.d.b(new ei7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        nm.h3(new ei7(this, (byte) 17));
    }

    public final bxb O0(Long l) {
        return (bxb) this.b.get(l);
    }

    public final i9d O1(long j) {
        return P1(j, false);
    }

    public final void O3(int i) {
        ArrayList arrayList;
        byte b = 2;
        boolean z = false;
        byte b2 = 1;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = fb5.g;
            } else {
                synchronized (fb5.g) {
                    ArrayList o = fb5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new fb5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && apa.f.length() == 0) {
                spd spdVar = new spd();
                spdVar.other_uids = new ArrayList<>();
                spdVar.token = apa.f;
                spdVar.token_type = apa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    t9f h = t9f.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        spdVar.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(spdVar, new bg1(b));
            }
            cnd cndVar = new cnd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            yua n = yua.n(this.currentAccount);
            Utilities.d.b(new kz6((Object) n, n.R.f(), (Object) new y57(connectionsManager, cndVar, (byte) 29), (byte) 25));
        } else {
            getConnectionsManager().cleanup(i == 2);
        }
        getUserConfig().b();
        ve4.a(ve4.k.d(this.currentAccount, 0, 0, false));
        f1i.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(ex7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ax7 ax7Var = (ax7) arrayList2.get(i5);
                if (ax7Var instanceof dx7) {
                    ax7Var = (ax7) ((dx7) ax7Var).b.get();
                }
                if (ax7Var != null) {
                    arrayList.add(ax7Var);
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
        if (t9f.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    i7 = -1;
                    break;
                } else if (t9f.h(i7).o()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                t9f.w0 = i7;
                t9f.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.J();
                }
            }
        }
        getNotificationCenter().k(ex7.J2, new Object[0]);
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zl7(messagesStorage, z, b2));
        O();
        jx2 contactsController = getContactsController();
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
                        k2d f = t9f.h(i9).f();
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
    public final void O4(xle xleVar, wle wleVar) {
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
        if (xleVar != null) {
            if (wleVar != 0) {
                File j1 = nm.j1();
                j1.mkdirs();
                Locale locale = Locale.US;
                File file = new File(j1, wleVar.b.k() + "_" + wleVar.a + ".attheme");
                SparseIntArray T0 = yle.T0(null, wleVar.b.d, null);
                SparseIntArray clone = T0.clone();
                wleVar.d(T0, clone);
                if (TextUtils.isEmpty(wleVar.o)) {
                    z = true;
                    i = 0;
                    str3 = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (wleVar.q) {
                        sb.append("motion");
                    }
                    int i2 = clone.get(yle.ye);
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    int i3 = clone.get(yle.ze);
                    if (i3 == 0) {
                        i3 = 0;
                    }
                    int i4 = clone.get(yle.Ae);
                    if (i4 == 0) {
                        i4 = 0;
                    }
                    int i5 = clone.get(yle.Be);
                    if (i5 == 0) {
                        i5 = 0;
                    }
                    int i6 = clone.get(yle.Ce);
                    if (i6 == 0) {
                        i6 = 45;
                    }
                    i = 0;
                    String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i2 >> 16)) & 255), Integer.valueOf(((byte) (i2 >> 8)) & 255), Byte.valueOf((byte) (i2 & ex7.d4))).toLowerCase();
                    if (i3 != 0) {
                        c = 2;
                        z = true;
                        str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i3 >> 16)) & 255), Integer.valueOf(((byte) (i3 >> 8)) & 255), Byte.valueOf((byte) (i3 & ex7.d4))).toLowerCase();
                    } else {
                        z = true;
                        c = 2;
                        str4 = null;
                    }
                    if (i4 != 0) {
                        Integer valueOf = Integer.valueOf(((byte) (i4 >> 16)) & 255);
                        Integer valueOf2 = Integer.valueOf(((byte) (i4 >> 8)) & 255);
                        Byte valueOf3 = Byte.valueOf((byte) (i4 & ex7.d4));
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
                        Byte valueOf6 = Byte.valueOf((byte) (i5 & ex7.d4));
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
                            lowerCase = sh4.r(lowerCase, "-", str4) + "&rotation=" + i6;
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
                    str3 = "https://attheme.org?slug=" + wleVar.o + "&intensity=" + ((int) (wleVar.p * 100.0f)) + "&bg_color=" + lowerCase;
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
                    if (str3 == null || (yle.ye != keyAt && yle.ze != keyAt && yle.Ae != keyAt && yle.Be != keyAt)) {
                        eu2.w(sb3, keyAt, "=", valueAt, "\n");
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
                                        ug4.g(e, z2);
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
                                ug4.g(e2, z);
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
                                ug4.g(e3, true);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        z2 = true;
                        ug4.g(e, z2);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e5) {
                                ug4.g(e5, z2);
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
                str = xleVar.b;
            }
            str2 = str;
            if (str2 == null || this.N2.containsKey(str2)) {
                return;
            }
            this.N2.put(str2, wleVar != 0 ? wleVar : xleVar);
            Utilities.e.b(new f57(this, str2, wleVar, xleVar, (byte) 9));
        }
    }

    public final void O5(boolean z, boolean z2) {
        p7d p7dVar = this.w5;
        if (p7dVar != null) {
            p7dVar.open_external_browser = z;
            p7dVar.display_close_button = z2;
            j5(p7dVar);
        }
        jqd jqdVar = new jqd();
        jqdVar.open_external_browser = z;
        jqdVar.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(jqdVar, new lc((byte) 0), new sf7(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ek7 ek7Var) {
        d4e d4eVar;
        byte b = 2;
        if (ek7Var.b != 0 && ek7Var.c == 0) {
            a4e a4eVar = new a4e();
            a4eVar.msg_id = (int) ek7Var.b;
            a4eVar.peer = n1(ek7Var.a);
            a4eVar.read_max_id = ek7Var.d;
            getConnectionsManager().sendRequest(a4eVar, new bg1(b));
            return;
        }
        boolean B = gj3.B(ek7Var.a);
        long j = ek7Var.a;
        if (B) {
            TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
            byte[] bArr = c1.auth_key;
            if (bArr == null || bArr.length <= 1 || !(c1 instanceof TLRPC.TL_encryptedChat)) {
                return;
            }
            b4e b4eVar = new b4e();
            a6c a6cVar = new a6c();
            b4eVar.peer = a6cVar;
            a6cVar.chat_id = c1.id;
            a6cVar.access_hash = c1.access_hash;
            b4eVar.max_date = ek7Var.e;
            getConnectionsManager().sendRequest(b4eVar, new bg1(b));
            return;
        }
        g8c n1 = n1(j);
        if (ek7Var.c != 0) {
            i4e i4eVar = new i4e();
            i4eVar.parent_peer = n1(ek7Var.a);
            i4eVar.peer = n1(ek7Var.c);
            i4eVar.max_id = ek7Var.d;
            d4eVar = i4eVar;
        } else if (n1 instanceof i8c) {
            ztd ztdVar = new ztd();
            ztdVar.channel = j1(-ek7Var.a);
            ztdVar.max_id = ek7Var.d;
            d4eVar = ztdVar;
        } else {
            d4e d4eVar2 = new d4e();
            d4eVar2.peer = n1;
            d4eVar2.max_id = ek7Var.d;
            d4eVar = d4eVar2;
        }
        getConnectionsManager().sendRequest(d4eVar, new re7(this, (byte) 26));
    }

    public final dxb P0(long j) {
        return (dxb) this.h1.f(j);
    }

    public final i9d P1(long j, boolean z) {
        bxb O0;
        sp6 sp6Var = z ? this.A1 : this.z1;
        ik7 ik7Var = (ik7) sp6Var.f(j);
        if (ik7Var != null) {
            return ik7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !qe2.k(O0))) {
            return null;
        }
        ik7 ik7Var2 = new ik7();
        sp6Var.k(j, ik7Var2);
        vtd vtdVar = new vtd();
        vtdVar.peer = n1(j);
        vtdVar.for_live_stories = z;
        getConnectionsManager().sendRequest(vtdVar, new ju0(this, sp6Var, j, ik7Var2, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        return sharedPreferences.getInt(str, 0) == 2 && (zt6.y("dialog_bar_report", j, sharedPreferences, false) || zt6.y("dialog_bar_block", j, sharedPreferences, false));
    }

    public final boolean P3(long j, boolean z, g8c g8cVar, long j2) {
        NativeByteBuffer nativeByteBuffer;
        long B;
        g0c g0cVar = (g0c) this.W.f(j);
        if (g0cVar != null) {
            if (g0cVar.pinned == z) {
                return true;
            }
            int i = g0cVar.folder_id;
            ArrayList Y0 = Y0(i);
            g0cVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    g0c g0cVar2 = (g0c) Y0.get(i3);
                    if (!(g0cVar2 instanceof s0c)) {
                        if (!g0cVar2.pinned) {
                            if (g0cVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(g0cVar2.pinnedNum, i2);
                        }
                    }
                }
                g0cVar.pinnedNum = i2 + 1;
            } else {
                g0cVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            m5(null);
            if (!z && !Y0.isEmpty() && h50.g(1, Y0) == g0cVar && !this.Z1.get(i)) {
                sh4.v(1, Y0);
            }
            getNotificationCenter().k(ex7.r, new Object[0]);
            if (!gj3.B(j) && j2 != -1) {
                q6e q6eVar = new q6e();
                q6eVar.pinned = z;
                g8c n1 = g8cVar == null ? n1(j) : g8cVar;
                if (!(n1 instanceof o8c)) {
                    v5c v5cVar = new v5c();
                    v5cVar.peer = n1;
                    q6eVar.peer = v5cVar;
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
                            ug4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(q6eVar, new pe7(this, B, (byte) 10));
                            cn7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new cl7(messagesStorage, g0cVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(q6eVar, new pe7(this, B, (byte) 10));
                }
            }
            cn7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new cl7(messagesStorage2, g0cVar.pinnedNum, j, (byte) 3));
            return true;
        }
        return false;
    }

    public final void P4() {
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

    public final void Q(Activity activity, bxb bxbVar, e eVar, tm7 tm7Var) {
        xsd xsdVar = new xsd();
        xsdVar.channel = k1(bxbVar);
        ze zeVar = activity != null ? new ze(3, null, activity) : null;
        int sendRequest = getConnectionsManager().sendRequest(xsdVar, new ip0((Object) this, (Object) activity, (Object) zeVar, (Object) tm7Var, (Object) eVar, (Object) xsdVar, (byte) 3));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new dh7(this, sendRequest, (byte) 1));
            try {
                zeVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        dxb P0 = w1(this.currentAccount).P0(-j);
        return (P0 == null || (!(P0 instanceof yxb) ? (P0.flags2 & TLObject.FLAG_13) != 0 : (P0.flags & TLObject.FLAG_20) != 0)) ? this.r4.B3.f() : P0.reactions_limit;
    }

    public final long Q1(long j) {
        if (j > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            l2d c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return gj3.j(R2(b2.id));
            }
        } else if (j < 0) {
            long j2 = -j;
            bxb O0 = O0(Long.valueOf(j2));
            if (qe2.N(O0)) {
                return 0L;
            }
            if (qe2.p0(O0) && qe2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            dxb P0 = P0(j2);
            if (P0 != null) {
                return P0.send_paid_messages_stars;
            }
            if (O0 != null) {
                return O0.send_paid_messages_stars;
            }
        }
        return 0L;
    }

    public final boolean Q2(long j) {
        if (j != 0 && !gj3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && zt6.y("dialog_bar_report", j, sharedPreferences, false) && !zt6.y("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void Q3(bxb bxbVar, k2d k2dVar, int i, boolean z, boolean z2, boolean z3) {
        if (bxbVar == null && k2dVar == null) {
            return;
        }
        f7e f7eVar = new f7e();
        f7eVar.peer = n1(bxbVar != null ? -bxbVar.id : k2dVar.id);
        f7eVar.id = i;
        f7eVar.unpin = z;
        f7eVar.silent = !z3;
        f7eVar.pm_oneside = z2;
        getConnectionsManager().sendRequest(f7eVar, new ni7(this, i, bxbVar, k2dVar, z));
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
    public final void Q4(File file, tle tleVar, boolean z, long j) {
        apd apdVar;
        NativeByteBuffer nativeByteBuffer;
        m4d q4dVar;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        NativeByteBuffer nativeByteBuffer2 = null;
        if (this.O2 != null) {
            File e = qwf.e(tleVar.b);
            if (file != null && (file.getAbsolutePath().equals(this.O2) || file.equals(e))) {
                this.P2 = tleVar;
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
            this.P2 = tleVar;
            getFileLoader().k0(false, 16777216, this.O2, true);
        } else if (!"d".equals(tleVar.c) && !"c".equals(tleVar.c) && tleVar.l > 0 && !"t".equals(tleVar.c)) {
            zbc v1 = v1(tleVar);
            o4d h2 = h2(tleVar);
            if (z) {
                fod fodVar = new fod();
                fodVar.wallpaper = v1;
                fodVar.settings = h2;
                apdVar = fodVar;
            } else {
                apd apdVar2 = new apd();
                apdVar2.wallpaper = v1;
                apdVar2.settings = h2;
                apdVar = apdVar2;
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(1024);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    nativeByteBuffer.writeInt32(21);
                    nativeByteBuffer.writeBool(tleVar.i);
                    nativeByteBuffer.writeBool(tleVar.j);
                    nativeByteBuffer.writeInt32(tleVar.d);
                    nativeByteBuffer.writeInt32(tleVar.e);
                    nativeByteBuffer.writeInt32(tleVar.h);
                    nativeByteBuffer.writeDouble(tleVar.k);
                    nativeByteBuffer.writeBool(z);
                    nativeByteBuffer.writeString(tleVar.c);
                    nativeByteBuffer.writeString(tleVar.b);
                    nativeByteBuffer.limit(nativeByteBuffer.position());
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer2 = nativeByteBuffer;
                    ug4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(apdVar, new pe7(this, j, b));
                    if ("c".equals(tleVar.c)) {
                    }
                    if ("c".equals(tleVar.c)) {
                    }
                    j2 = tleVar.l;
                    if (j2 != 0) {
                    }
                    q4dVar.dark = bp7.j(tleVar.d, tleVar.e, tleVar.f, tleVar.g);
                    q4dVar.flags |= 4;
                    n4d o4dVar = new o4d();
                    q4dVar.settings = o4dVar;
                    o4dVar.blur = tleVar.i;
                    o4dVar.motion = tleVar.j;
                    i = tleVar.d;
                    if (i != 0) {
                    }
                    i2 = tleVar.e;
                    if (i2 != 0) {
                    }
                    i3 = tleVar.f;
                    if (i3 != 0) {
                    }
                    i4 = tleVar.g;
                    if (i4 != 0) {
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(q4dVar);
                    getMessagesStorage().v1(-3, arrayList);
                    getMessagesStorage().q0();
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(apdVar, new pe7(this, j, b));
        }
        if (!("c".equals(tleVar.c) && tleVar.f == 0) && tleVar.l <= 0) {
            if ("c".equals(tleVar.c)) {
                q4dVar = new q4d();
                q4dVar.slug = tleVar.c;
                q4dVar.document = new TLRPC.TL_documentEmpty();
            } else {
                q4dVar = new r4d();
            }
            j2 = tleVar.l;
            if (j2 != 0) {
                long nextLong = Utilities.b.nextLong();
                q4dVar.id = nextLong;
                if (nextLong > 0) {
                    q4dVar.id = -nextLong;
                }
            } else {
                q4dVar.id = j2;
            }
            q4dVar.dark = bp7.j(tleVar.d, tleVar.e, tleVar.f, tleVar.g);
            q4dVar.flags |= 4;
            n4d o4dVar2 = new o4d();
            q4dVar.settings = o4dVar2;
            o4dVar2.blur = tleVar.i;
            o4dVar2.motion = tleVar.j;
            i = tleVar.d;
            if (i != 0) {
                o4dVar2.background_color = i;
                int i5 = o4dVar2.flags;
                o4dVar2.intensity = (int) (tleVar.k * 100.0f);
                o4dVar2.flags = i5 | 9;
            }
            i2 = tleVar.e;
            if (i2 != 0) {
                o4dVar2.second_background_color = i2;
                o4dVar2.rotation = nm.u1(tleVar.h, true);
                o4dVar2 = q4dVar.settings;
                o4dVar2.flags |= 16;
            }
            i3 = tleVar.f;
            if (i3 != 0) {
                o4dVar2.third_background_color = i3;
                o4dVar2.flags |= 32;
            }
            i4 = tleVar.g;
            if (i4 != 0) {
                o4dVar2.fourth_background_color = i4;
                o4dVar2.flags |= 64;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(q4dVar);
            getMessagesStorage().v1(-3, arrayList2);
            getMessagesStorage().q0();
        }
    }

    public final void R(Context context, long j, e eVar, wm7 wm7Var, ac2 ac2Var) {
        x3e x3eVar = new x3e();
        x3eVar.chat_id = j;
        ze zeVar = context != null ? new ze(3, null, context) : null;
        int sendRequest = getConnectionsManager().sendRequest(x3eVar, new ch7(this, context, zeVar, wm7Var, j, ac2Var, eVar, x3eVar));
        if (zeVar != null) {
            zeVar.setOnCancelListener(new dh7(this, sendRequest, (byte) 0));
            try {
                zeVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final qj7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        qj7 qj7Var = (qj7) longSparseArray.get(j);
        if (qj7Var != null) {
            return qj7Var;
        }
        qj7 qj7Var2 = new qj7(this.currentAccount, j);
        longSparseArray.put(j, qj7Var2);
        return qj7Var2;
    }

    public final jk7 R1(long j) {
        sp6 sp6Var = this.y1;
        jk7 jk7Var = (jk7) sp6Var.f(j);
        if (jk7Var != null && (jk7Var.d || Math.abs(SystemClock.elapsedRealtime() - jk7Var.c) <= 300000)) {
            return jk7Var;
        }
        if (j >= 0 ? !faf.v(b2(Long.valueOf(j))) : !qe2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        jk7 jk7Var2 = new jk7();
        jk7Var2.d = true;
        sp6Var.k(j, jk7Var2);
        d3e d3eVar = new d3e();
        d3eVar.peer = n1(j);
        getConnectionsManager().sendRequest(d3eVar, new eg7((Object) this, j, (Object) jk7Var2, (byte) 0));
        return null;
    }

    public final koc R2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            koc kocVar = (koc) this.b5.f(j);
            if (kocVar != null) {
                return kocVar;
            }
            k2d b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                l2d c2 = c2(j);
                if (c2 != null) {
                    return faf.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                ze7 ze7Var = this.d5;
                nm.r(ze7Var);
                nm.i3(ze7Var, 60L);
            }
        }
        return null;
    }

    public final boolean R3() {
        return this.r4.s3.f && !getUserConfig().p();
    }

    public final void R4(k2d k2dVar, String str) {
        if (k2dVar == null) {
            return;
        }
        l6e l6eVar = new l6e();
        l6eVar.bot = u1(k2dVar);
        l6eVar.peer = n1(k2dVar.id);
        l6eVar.start_param = str;
        l6eVar.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(l6eVar, new re7(this, (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        Object[] objArr = 0;
        if (i == 0 && !z) {
            uyd uydVar = new uyd();
            uydVar.users = new ArrayList<>();
            uydVar.title = str;
            if (i2 >= 0) {
                uydVar.ttl_period = i2;
                uydVar.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                k2d b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    uydVar.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(uydVar, new oe5(this, eVar, uydVar, (byte) 19), 2);
        }
        if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        }
        ysd ysdVar = new ysd();
        ysdVar.title = str;
        if (str2 == null) {
            str2 = "";
        }
        ysdVar.about = str2;
        ysdVar.for_import = z;
        if (z || i == 4 || i == 5) {
            ysdVar.megagroup = true;
        } else {
            ysdVar.broadcast = true;
        }
        ysdVar.forum = i == 5;
        if (location != null) {
            x6c x6cVar = new x6c(objArr == true ? 1 : 0);
            ysdVar.geo_point = x6cVar;
            x6cVar.lat = location.getLatitude();
            ysdVar.geo_point._long = location.getLongitude();
            ysdVar.address = str3;
            ysdVar.flags |= 4;
        }
        return getConnectionsManager().sendRequest(ysdVar, new oe5(this, eVar, ysdVar, (byte) 20), 2);
    }

    public final fh6 S0(long j) {
        bxb O0;
        fh6 fh6Var = new fh6();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                g0c g0cVar = (g0c) arrayList.get(i);
                long j2 = g0cVar.id;
                if (j2 >= 0 || (O0 = O0(Long.valueOf(-j2))) == null || !(O0.forum || (O0.monoforum && qe2.A(this.currentAccount, O0, 24)))) {
                    int i2 = fh6Var.a;
                    int i3 = g0cVar.unread_count;
                    fh6Var.a = i2 + i3;
                    fh6Var.b += g0cVar.unread_mentions_count;
                    fh6Var.c += g0cVar.unread_reactions_count;
                    fh6Var.d += g0cVar.unread_poll_votes_count;
                    boolean z = fh6Var.e;
                    if (!z && i3 > 0) {
                        fh6Var.e = z | (!t2(g0cVar.id, 0L, null));
                    }
                } else {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i4 = fh6Var.a;
                    int[] iArr = wwe.w;
                    int i5 = iArr[0];
                    fh6Var.a = i4 + i5;
                    fh6Var.b += iArr[1];
                    fh6Var.c += iArr[2];
                    fh6Var.d += iArr[4];
                    boolean z2 = fh6Var.e;
                    if (!z2 && i5 > 0) {
                        fh6Var.e = z2 | (iArr[3] != 0);
                    }
                }
            }
        }
        return fh6Var;
    }

    public final xfb S1() {
        xfb xfbVar = this.j0;
        if (xfbVar != null) {
            return xfbVar;
        }
        synchronized (D5[this.currentAccount]) {
            xfb xfbVar2 = this.j0;
            if (xfbVar2 != null) {
                return xfbVar2;
            }
            xfb xfbVar3 = new xfb(this.currentAccount);
            this.j0 = xfbVar3;
            return xfbVar3;
        }
    }

    public final boolean S3() {
        return this.r4.s3.f;
    }

    public final void S4(final TLMethod tLMethod, final ArrayList arrayList, final zdd zddVar, final zdd zddVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() { // from class: ti7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof pdd;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final zdd zddVar3 = zddVar;
                final zdd zddVar4 = zddVar2;
                if (z) {
                    arrayList6.addAll(((pdd) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((k2d) vector.objects.get(i));
                    }
                } else if (tLObject instanceof ofd) {
                    ofd ofdVar = (ofd) tLObject;
                    zddVar3.dialogs.addAll(ofdVar.dialogs);
                    zddVar3.messages.addAll(ofdVar.messages);
                    zddVar4.dialogs.addAll(ofdVar.dialogs);
                    zddVar4.messages.addAll(ofdVar.messages);
                    arrayList7.addAll(ofdVar.users);
                    arrayList6.addAll(ofdVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final cn7 messagesStorage = mk7.this.getMessagesStorage();
                    js3 js3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    js3Var.b(new Runnable() { // from class: gm7
                        @Override // java.lang.Runnable
                        public final void run() {
                            cn7.this.e1(zddVar3, zddVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
                        }
                    });
                }
            }
        });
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
            nativeByteBuffer.writeInt32(ex7.m1);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            ug4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(ubf ubfVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (ubfVar != null) {
                ubfVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (ubfVar != null) {
            arrayList.add(ubfVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new cnd((byte) 6), new re7(this, (byte) 23));
    }

    public final boolean T2(boolean z) {
        p7d p7dVar = this.w5;
        if (p7dVar == null) {
            return false;
        }
        return (z ? p7dVar.external_exceptions : p7dVar.inapp_exceptions).size() >= (getConnectionsManager().isTestBackend() ? 5 : 100);
    }

    public final void T3() {
        int i = this.g4;
        if (i < 2) {
            this.g4 = i + 1;
            SharedPreferences sharedPreferences = this.d4;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putInt("transcribeButtonPressed", this.g4).apply();
            }
        }
    }

    public final void T4(long j, long j2) {
        U4(2, 0, j, j2, null);
    }

    public final void U(long j, long j2) {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new ql7(messagesStorage, 0, j, j2, (byte) 5));
        ezd ezdVar = new ezd();
        ezdVar.peer = n1(j);
        ezdVar.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(ezdVar, new lr0((byte) 0));
    }

    public final g0c U0(long j) {
        return (g0c) this.W.f(j);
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

    public final boolean U2() {
        p7d p7dVar = this.w5;
        return (p7dVar == null || p7dVar.open_external_browser) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        r0.l(r12);
        r6.delete(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
    
        if (z21.a == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        ug4.b("UPDATES CHANNEL " + r12 + " QUEUE PROCEED - OK");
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
    public final void U3(int i, long j) {
        sp6 sp6Var = this.S0;
        ArrayList arrayList = (ArrayList) sp6Var.f(j);
        if (arrayList == null) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i2 = longSparseIntArray.get(j);
        if (!arrayList.isEmpty() && i2 != 0) {
            Collections.sort(arrayList, new wf6((byte) 19));
            if (i == 2) {
                longSparseIntArray.put(j, ((y1d) arrayList.get(0)).pts);
            }
            boolean z = false;
            while (true) {
                int size = arrayList.size();
                LongSparseLongArray longSparseLongArray = this.T0;
                if (size > 0) {
                    y1d y1dVar = (y1d) arrayList.get(0);
                    int i3 = y1dVar.pts;
                    boolean z2 = i3 <= i2 ? 2 : y1dVar.pts_count + i2 != i3;
                    if (!z2) {
                        d4(y1dVar, true);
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
                            if (z21.a) {
                                ug4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - getChannelDifference ");
                            }
                            longSparseLongArray.delete(j);
                            sp6Var.l(j);
                            K0(j);
                            return;
                        }
                        if (z21.a) {
                            ug4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - will wait more time");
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
            sp6Var.l(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (qe2.M(O0(java.lang.Long.valueOf(r14)), P0(r14), false) != r12) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        if (r11.status.expires > (getConnectionsManager().getCurrentTime() - 30)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U4(final int i, int i2, final long j, final long j2, String str) {
        bxb O0;
        if (i >= 0) {
            sp6[] sp6VarArr = this.e0;
            if (i < sp6VarArr.length && j != 0) {
                long e = t9f.h(t9f.w0).e();
                if (j != e) {
                    if (j < 0) {
                        long j3 = -j;
                    } else {
                        k2d b2 = b2(Long.valueOf(j));
                        if (b2 != null) {
                            if (b2.id != getUserConfig().e()) {
                                h3d h3dVar = b2.status;
                                if (h3dVar != null && h3dVar.expires != -100) {
                                    if (!this.f0.containsKey(Long.valueOf(b2.id))) {
                                    }
                                }
                            }
                        }
                        sp6 sp6Var = sp6VarArr[i];
                        if (sp6Var == null) {
                            sp6Var = new sp6();
                            sp6VarArr[i] = sp6Var;
                        }
                        sp6 sp6Var2 = (sp6) sp6Var.f(j);
                        if (sp6Var2 == null) {
                            sp6Var2 = new sp6();
                            sp6Var.k(j, sp6Var2);
                        }
                        if (sp6Var2.f(j2) == null) {
                            if (!gj3.B(j)) {
                                k6e k6eVar = new k6e();
                                if (j2 != 0) {
                                    k6eVar.top_msg_id = (int) j2;
                                    k6eVar.flags |= 1;
                                }
                                g8c n1 = n1(j);
                                k6eVar.peer = n1;
                                if ((!(n1 instanceof i8c) || ((O0 = O0(Long.valueOf(n1.channel_id))) != null && O0.megagroup)) && k6eVar.peer != null) {
                                    if (i == 0) {
                                        k6eVar.action = new arc();
                                    } else if (i == 1) {
                                        k6eVar.action = new uqc();
                                    } else if (i == 2) {
                                        k6eVar.action = new mqc();
                                    } else if (i == 3) {
                                        k6eVar.action = new crc();
                                    } else if (i == 4) {
                                        k6eVar.action = new drc();
                                    } else if (i == 5) {
                                        k6eVar.action = new frc();
                                    } else if (i == 6) {
                                        k6eVar.action = new rqc();
                                    } else if (i == 7) {
                                        k6eVar.action = new vqc();
                                    } else if (i == 8) {
                                        k6eVar.action = new erc();
                                    } else if (i == 9) {
                                        k6eVar.action = new brc();
                                    } else if (i == 10) {
                                        k6eVar.action = new oqc();
                                    } else if (i == 11) {
                                        qqc qqcVar = new qqc();
                                        qqcVar.emoticon = str;
                                        k6eVar.action = qqcVar;
                                    }
                                    sp6Var2.k(j2, Boolean.TRUE);
                                    final byte b = 0;
                                    int sendRequest = getConnectionsManager().sendRequest(k6eVar, new RequestDelegate(this) { // from class: nf7
                                        public final /* synthetic */ mk7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b) {
                                                case 0:
                                                    final byte b3 = 1;
                                                    final mk7 mk7Var = this.b;
                                                    final byte b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    nm.h3(new Runnable() { // from class: og7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b3) {
                                                                case 0:
                                                                    mk7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    mk7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final mk7 mk7Var2 = this.b;
                                                    final byte b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    nm.h3(new Runnable() { // from class: og7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    mk7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    mk7Var2.y(j6, b6, j7);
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
                                    h6e h6eVar = new h6e();
                                    a6c a6cVar = new a6c();
                                    h6eVar.peer = a6cVar;
                                    a6cVar.chat_id = c1.id;
                                    a6cVar.access_hash = c1.access_hash;
                                    h6eVar.typing = true;
                                    sp6Var2.k(j2, Boolean.TRUE);
                                    final byte b3 = 1;
                                    int sendRequest2 = getConnectionsManager().sendRequest(h6eVar, new RequestDelegate(this) { // from class: nf7
                                        public final /* synthetic */ mk7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b3) {
                                                case 0:
                                                    final byte b32 = 1;
                                                    final mk7 mk7Var = this.b;
                                                    final int b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    nm.h3(new Runnable() { // from class: og7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b32) {
                                                                case 0:
                                                                    mk7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    mk7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final mk7 mk7Var2 = this.b;
                                                    final int b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    nm.h3(new Runnable() { // from class: og7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    mk7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    mk7Var2.y(j6, b6, j7);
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

    public final void V(int i, long j, boolean z) {
        W(j, 1, i, 0, z, null, 0L);
    }

    public final ArrayList V0() {
        ArrayList arrayList = this.M0;
        return arrayList != null ? arrayList : this.L0;
    }

    public final o7f V1() {
        o7f o7fVar = this.l0;
        if (o7fVar != null) {
            return o7fVar;
        }
        synchronized (D5[this.currentAccount]) {
            o7f o7fVar2 = this.l0;
            if (o7fVar2 != null) {
                return o7fVar2;
            }
            o7f o7fVar3 = new o7f(this.currentAccount);
            this.l0 = o7fVar3;
            return o7fVar3;
        }
    }

    public final boolean V2(String str) {
        p7d p7dVar = this.w5;
        if (p7dVar != null && str != null) {
            String L0 = nm.L0(str, false);
            if (L0 == null) {
                L0 = nm.L0("//".concat(str), false);
            }
            if (!(p7dVar.open_external_browser ? !i2(L0, p7dVar.inapp_exceptions) : i2(L0, p7dVar.external_exceptions))) {
                return true;
            }
        }
        return false;
    }

    public final boolean V3(TLRPC.Message message) {
        iic iicVar;
        if (message == null || gj3.n(message.peer_id) != getUserConfig().e() || (iicVar = message.reactions) == null || !iicVar.reactions_as_tags || iicVar.results == null) {
            return false;
        }
        long Y1 = dc7.Y1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (L5(Y1, af9.e(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void V4(int i, long j) {
        gud gudVar = new gud();
        gudVar.boosts = i;
        gudVar.channel = j1(j);
        getConnectionsManager().sendRequest(gudVar, new pe7(this, j, (byte) 15));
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
    public final void W(long j, int i, int i2, int i3, boolean z, g8c g8cVar, long j2) {
        sp6 sp6Var;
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
        bxb O0;
        int i11;
        ArrayList arrayList2;
        int i12 = i;
        if (i2 == 2) {
            if (j == getUserConfig().e()) {
                J1().b();
            }
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cl7(messagesStorage, i2, j, (byte) 0));
            return;
        }
        long j4 = j;
        int i13 = 0;
        while (true) {
            sp6Var = this.z1;
            if (i13 >= sp6Var.m()) {
                break;
            }
            ik7 ik7Var = (ik7) sp6Var.n(i13);
            if (ik7Var.a != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= ik7Var.a.chats.size()) {
                        break;
                    }
                    if (ik7Var.a.chats.get(i14).id == (-j4)) {
                        ik7Var.a.chats.remove(i14);
                        break;
                    }
                    i14++;
                }
                for (int i15 = 0; i15 < ik7Var.a.peers.size(); i15++) {
                    long j5 = -j4;
                    if (ik7Var.a.peers.get(i15).peer.channel_id == j5 || ik7Var.a.peers.get(i15).peer.chat_id == j5) {
                        ik7Var.a.peers.remove(i15);
                        break;
                    }
                }
            }
            i13++;
        }
        sp6Var.l(j4);
        this.A1.l(j4);
        if (i12 == 1 && i3 == 0) {
            cn7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new oj6((Object) messagesStorage2, j, (Object) new th7(this, j4, i2, z, g8cVar, j2), (byte) 18));
            return;
        }
        if (i2 == 0 || i2 == 3) {
            zz6 mediaDataController = getMediaDataController();
            Pattern pattern = zz6.X1;
            mediaDataController.m2(0, j4);
        }
        if (i12 != 0) {
            if (z21.a) {
                ug4.b("delete dialog with id " + j4);
            }
            if (j4 == getUserConfig().e()) {
                J1().b();
            }
            cn7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new cl7(messagesStorage3, i2, j4, (byte) 0));
            if (gj3.D(j4) || i2 != 1) {
                r16 = 1;
                long j6 = -j4;
                wwe wweVar = this.m4;
                i7 = 0;
                wweVar.getUserConfig().j().edit().remove("topics_end_reached_" + j6).apply();
                wweVar.a.l(j6);
                wweVar.b.l(j6);
                wweVar.d.delete(j6);
                wweVar.b(j6);
                wweVar.getNotificationCenter().k(ex7.z5, Long.valueOf(j6), Boolean.TRUE);
            } else {
                i7 = 0;
                r16 = 1;
            }
            g0c g0cVar = (g0c) this.W.f(j4);
            if (i2 == 0 || i2 == 3) {
                ex7 notificationCenter = getNotificationCenter();
                Long valueOf = Long.valueOf(j4);
                Integer valueOf2 = Integer.valueOf(i7);
                Object[] objArr = new Object[2];
                objArr[i7] = valueOf;
                objArr[r16] = valueOf2;
                notificationCenter.k(ex7.A1, objArr);
                getNotificationsController().f(j4, 0L);
                if (z26.E1 == this.currentAccount && (arrayList = z26.B1) != null && j4 <= 0) {
                    int size = arrayList.size();
                    int i16 = i7;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (dc7.G1((ukc) z26.B1.get(i16)) == j4) {
                            z26.B1.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (z26.B1.isEmpty()) {
                        z26.B1 = null;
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
            if (g0cVar != null) {
                if (i12 == 2) {
                    i10 = i7;
                    i8 = Math.max(Math.max(Math.max(i10, g0cVar.top_message), g0cVar.read_inbox_max_id), g0cVar.read_outbox_max_id);
                } else {
                    i10 = i7;
                    i8 = i3;
                }
                if (i4 == 0 || i4 == 3) {
                    g0c g0cVar2 = this.v2;
                    j3 = 0;
                    z4 = (g0cVar2 == null || g0cVar2.id != j4) ? false : r16;
                    if (z4) {
                        boolean z6 = r16;
                        this.w2 = z6;
                        long j7 = g0cVar2.id;
                        if (j7 < 0 && (O0 = O0(Long.valueOf(-j7))) != null) {
                            O0.left = z6;
                        }
                        m5(null);
                    } else {
                        v4(g0cVar);
                        int i17 = g0cVar.folder_id;
                        SparseIntArray sparseIntArray = this.X1;
                        int i18 = sparseIntArray.get(i17, 0);
                        if (i18 > 0) {
                            sparseIntArray.put(g0cVar.folder_id, i18 - 1);
                        }
                    }
                } else {
                    g0cVar.unread_count = i10;
                    j3 = 0;
                    z4 = false;
                }
                if (!z4) {
                    long j8 = g0cVar.id;
                    sp6 sp6Var2 = this.X;
                    ArrayList arrayList3 = (ArrayList) sp6Var2.f(j8);
                    sp6Var2.l(g0cVar.id);
                    sp6 sp6Var3 = this.Y;
                    SparseArray sparseArray = this.a0;
                    if (arrayList3 == null || arrayList3.size() <= 0 || arrayList3.get(0) == null) {
                        i11 = g0cVar.top_message;
                        dc7 dc7Var = (dc7) sparseArray.get(i11);
                        if (dc7Var != null && dc7Var.k.peer_id.channel_id == j3) {
                            sparseArray.remove(g0cVar.top_message);
                        }
                        if (dc7Var != null) {
                            long j9 = dc7Var.k.random_id;
                            if (j9 != j3) {
                                sp6Var3.l(j9);
                            }
                        }
                    } else {
                        i11 = ((dc7) arrayList3.get(0)).j1();
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            dc7 dc7Var2 = (dc7) arrayList3.get(i19);
                            if (dc7Var2 != null && dc7Var2.j1() > i11) {
                                i11 = dc7Var2.j1();
                            }
                            if (dc7Var2 != null) {
                                arrayList2 = arrayList3;
                                if (dc7Var2.k.peer_id.channel_id == j3) {
                                    sparseArray.remove(dc7Var2.j1());
                                }
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if (dc7Var2 != null) {
                                long j10 = dc7Var2.k.random_id;
                                if (j10 != j3) {
                                    sp6Var3.l(j10);
                                }
                            }
                            i19++;
                            arrayList3 = arrayList2;
                        }
                    }
                    if (i4 != 1 || gj3.B(j4) || i11 <= 0) {
                        g0cVar.top_message = 0;
                    } else {
                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                        tL_messageService.id = g0cVar.top_message;
                        tL_messageService.out = getUserConfig().e() == j4;
                        llc llcVar = new llc();
                        tL_messageService.from_id = llcVar;
                        llcVar.user_id = getUserConfig().e();
                        tL_messageService.flags |= 256;
                        tL_messageService.action = new qfc();
                        tL_messageService.date = g0cVar.last_message_date;
                        tL_messageService.dialog_id = j4;
                        tL_messageService.peer_id = C1(j);
                        boolean contains = this.q0.contains(Long.valueOf(tL_messageService.dialog_id));
                        ArrayList t = zt6.t(new dc7(this.currentAccount, tL_messageService, contains, contains));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(tL_messageService);
                        E5(0, j4, t);
                        getMessagesStorage().p1(arrayList4, false, true, false, 0, false, 0, 0L);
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
                int i20 = ex7.r;
                if (z4) {
                    getNotificationCenter().k(i20, Boolean.TRUE);
                } else {
                    getNotificationCenter().k(i20, new Object[0]);
                    getNotificationCenter().k(ex7.g0, Long.valueOf(j4), Boolean.FALSE, null);
                }
            }
            getMessagesStorage().a.b(new ki7(this, j4, (byte) 15));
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
        if (gj3.B(j4)) {
            int i21 = (int) (j & 4294967295L);
            if (i4 == 1) {
                getSecretChatHelper().r(c1(Integer.valueOf(i21)), null);
                return;
            } else {
                getSecretChatHelper().f(i21, z);
                return;
            }
        }
        g8c n1 = g8cVar == null ? n1(j) : g8cVar;
        boolean z7 = n1 instanceof i8c;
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
                    ug4.g(e, z3);
                    B = getMessagesStorage().B(nativeByteBuffer);
                    if (!z7) {
                    }
                }
                B = getMessagesStorage().B(nativeByteBuffer);
                if (!z7) {
                    bzd bzdVar = new bzd();
                    bzdVar.peer = n1;
                    if (i5 > 0) {
                        i22 = i5;
                    }
                    bzdVar.max_id = i22;
                    bzdVar.just_clear = i4 != 0 ? true : z2;
                    bzdVar.revoke = z;
                    getConnectionsManager().sendRequest(bzdVar, new xh7(this, B, j4, i4, i5, z, n1), 64);
                    return;
                }
                if (i4 == 0) {
                    if (B != j3) {
                        getMessagesStorage().w1(B);
                        return;
                    }
                    return;
                }
                btd btdVar = new btd();
                z4c z4cVar = new z4c();
                btdVar.channel = z4cVar;
                btdVar.for_everyone = z;
                z4cVar.channel_id = n1.channel_id;
                z4cVar.access_hash = n1.access_hash;
                if (i5 <= 0) {
                    i5 = Integer.MAX_VALUE;
                }
                btdVar.max_id = i5;
                getConnectionsManager().sendRequest(btdVar, new pe7(this, B, b), 64);
                return;
            }
        }
        B = j2;
        if (!z7) {
        }
    }

    public final vj7 W0(long j) {
        sp6 sp6Var = this.I4;
        vj7 vj7Var = (vj7) sp6Var.f(j);
        if (vj7Var != null) {
            return vj7Var;
        }
        vj7 vj7Var2 = new vj7(this, j);
        sp6Var.k(j, vj7Var2);
        return vj7Var2;
    }

    public final boolean W2() {
        if (U2()) {
            return false;
        }
        p7d p7dVar = this.w5;
        return p7dVar == null || p7dVar.display_close_button;
    }

    public final void W3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        nm.h3(new un6(this, longSparseIntArray, longSparseIntArray2, (byte) 28));
    }

    public final void W4(int i, long j) {
        this.d4.edit().putInt("chatPendingRequests" + j, i).apply();
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(g0c g0cVar) {
        if (g0cVar == null) {
            return 0;
        }
        int i = g0cVar.unread_count;
        bxb O0 = O0(Long.valueOf(-g0cVar.id));
        if (O0 == null || !(O0.forum || O0.monoforum)) {
            return i;
        }
        this.m4.i(-g0cVar.id);
        return wwe.w[0];
    }

    public final void X3(long j, g9d g9dVar) {
        sp6 sp6Var = new sp6(g9dVar.participants.size());
        boolean z = false;
        for (int i = 0; i < g9dVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
            sp6Var.k(dc7.G1(channelParticipant.peer), channelParticipant);
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new oj6((Object) messagesStorage, j, (Object) sp6Var, (byte) 11));
        nm.h3(new c81((Object) this, j, (Object) sp6Var, z, (byte) 5));
    }

    public final void X4(boolean z) {
        z5d z5dVar = this.k5;
        if (z5dVar != null) {
            if (!z5dVar.sensitive_can_change) {
                return;
            } else {
                z5dVar.sensitive_enabled = z;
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
        ipd ipdVar = new ipd();
        ipdVar.sensitive_enabled = z;
        getConnectionsManager().sendRequest(ipdVar, new bg1((byte) 4));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final ArrayList Y0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0ac6, code lost:
    
        if (getConnectionsManager().getCurrentTime() > r6) goto L431;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y2(fbd fbdVar) {
        int i;
        boolean z;
        char c;
        ucc uccVar;
        int i2;
        boolean z2;
        int i3;
        int i4;
        ucc uccVar2;
        boolean z3;
        long parseLong;
        boolean z4;
        int i5;
        boolean L4;
        HashMap hashMap;
        ucc uccVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int intValue;
        char c2;
        int i11;
        int i12;
        ArrayList<occ> arrayList;
        char c3;
        int i13;
        HashMap hashMap2;
        occ occVar;
        ucc uccVar4;
        pcc pccVar;
        int i14;
        int i15;
        int i16;
        if (fbdVar != null) {
            pcc pccVar2 = fbdVar.config;
            if (pccVar2 instanceof ucc) {
                ucc uccVar5 = (ucc) pccVar2;
                SharedPreferences.Editor edit = this.d4.edit();
                this.Q3 = new HashSet();
                this.d4.edit().remove("ignoreRestrictionReasons").apply();
                boolean a = this.r4.a(edit, uccVar5);
                int size = uccVar5.value.size();
                boolean z6 = a;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                ucc uccVar6 = null;
                boolean z7 = false;
                while (i17 < size) {
                    occ occVar2 = uccVar5.value.get(i17);
                    String str = occVar2.key;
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
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar3 = occVar2.value;
                            if (pccVar3 instanceof vcc) {
                                try {
                                    parseLong = Long.parseLong(((vcc) pccVar3).value);
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                if (parseLong != this.R3) {
                                    this.R3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    uccVar6 = uccVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case 1:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar4 = occVar2.value;
                            if ((pccVar4 instanceof rcc) && (z4 = ((rcc) pccVar4).value) != this.s3) {
                                this.s3 = z4;
                                edit.putBoolean("showFiltersTooltip", z4);
                                getNotificationCenter().k(ex7.S2, new Object[0]);
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 2:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            HashSet hashSet = new HashSet();
                            pcc pccVar5 = occVar2.value;
                            if (pccVar5 instanceof qcc) {
                                qcc qccVar = (qcc) pccVar5;
                                int size2 = qccVar.value.size();
                                for (int i20 = 0; i20 < size2; i20++) {
                                    pcc pccVar6 = qccVar.value.get(i20);
                                    if (pccVar6 instanceof vcc) {
                                        hashSet.add(((vcc) pccVar6).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.Q3.equals(hashSet)) {
                                this.Q3 = hashSet;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet);
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 3:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar7 = occVar2.value;
                            if (pccVar7 instanceof ucc) {
                                uccVar6 = (ucc) pccVar7;
                                z6 = z2;
                                z7 = z3;
                                i19 = i4;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 4:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar8 = occVar2.value;
                            if ((pccVar8 instanceof tcc) && (i5 = (int) ((tcc) pccVar8).value) > 0) {
                                apa.v(i5 - 1);
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 5:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            HashSet hashSet2 = new HashSet();
                            pcc pccVar9 = occVar2.value;
                            if (pccVar9 instanceof qcc) {
                                qcc qccVar2 = (qcc) pccVar9;
                                int size3 = qccVar2.value.size();
                                for (int i21 = 0; i21 < size3; i21++) {
                                    pcc pccVar10 = qccVar2.value.get(i21);
                                    if (pccVar10 instanceof vcc) {
                                        hashSet2.add(((vcc) pccVar10).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.E3.equals(hashSet2)) {
                                this.E3 = hashSet2;
                                edit.putStringSet("diceEmojies", hashSet2);
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 6:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar11 = occVar2.value;
                            if (pccVar11 instanceof qcc) {
                                qcc qccVar3 = (qcc) pccVar11;
                                long[] jArr = new long[qccVar3.value.size()];
                                for (int i22 = 0; i22 < qccVar3.value.size(); i22++) {
                                    if (qccVar3.value.get(i22) instanceof tcc) {
                                        jArr[i22] = (long) ((tcc) qccVar3.value.get(i22)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.a4)) {
                                    this.a4 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new bh7()).collect(Collectors.joining(",")));
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    uccVar6 = uccVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case 7:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar12 = occVar2.value;
                            if (pccVar12 instanceof qcc) {
                                L4 = L4("premiumFeaturesTypesToPosition", this.J0, edit, ((qcc) pccVar12).value);
                                z6 = z2 | L4;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case '\b':
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar13 = occVar2.value;
                            if (pccVar13 instanceof qcc) {
                                L4 = L4("businessFeaturesTypesToPosition", this.K0, edit, ((qcc) pccVar13).value);
                                z6 = z2 | L4;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case '\t':
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            try {
                                hashMap = new HashMap();
                                pcc pccVar14 = occVar2.value;
                                if (pccVar14 instanceof ucc) {
                                    ucc uccVar7 = (ucc) pccVar14;
                                    int size4 = uccVar7.value.size();
                                    int i23 = 0;
                                    while (i23 < size4) {
                                        occ occVar3 = uccVar7.value.get(i23);
                                        pcc pccVar15 = occVar3.value;
                                        if (pccVar15 instanceof ucc) {
                                            ucc uccVar8 = (ucc) pccVar15;
                                            int size5 = uccVar8.value.size();
                                            int i24 = 0;
                                            int i25 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            int i26 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            while (i24 < size5) {
                                                occ occVar4 = uccVar8.value.get(i24);
                                                ucc uccVar9 = uccVar7;
                                                if (occVar4.value instanceof tcc) {
                                                    i9 = size4;
                                                    if ("value".equals(occVar4.key)) {
                                                        i10 = i23;
                                                        i26 = (int) ((tcc) occVar4.value).value;
                                                    } else {
                                                        i10 = i23;
                                                        if ("frame_start".equals(occVar4.key)) {
                                                            i25 = (int) ((tcc) occVar4.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i9 = size4;
                                                    i10 = i23;
                                                }
                                                i24++;
                                                uccVar7 = uccVar9;
                                                size4 = i9;
                                                i23 = i10;
                                            }
                                            uccVar3 = uccVar7;
                                            i6 = size4;
                                            i7 = i23;
                                            if (i25 != Integer.MAX_VALUE && (i8 = i26) != Integer.MAX_VALUE) {
                                                hashMap.put(occVar3.key.replace("️", ""), new wj7(i25, i8));
                                            }
                                        } else {
                                            uccVar3 = uccVar7;
                                            i6 = size4;
                                            i7 = i23;
                                        }
                                        i23 = i7 + 1;
                                        uccVar7 = uccVar3;
                                        size4 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                            if (!this.G3.equals(hashMap)) {
                                this.G3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.G3.size());
                                for (Map.Entry entry : this.G3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    wj7 wj7Var = (wj7) entry.getValue();
                                    serializedData.writeInt32(wj7Var.a);
                                    serializedData.writeInt32(wj7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case '\n':
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar16 = occVar2.value;
                            if (pccVar16 instanceof qcc) {
                                qcc qccVar4 = (qcc) pccVar16;
                                int[][] iArr = new int[qccVar4.value.size()][];
                                for (int i27 = 0; i27 < qccVar4.value.size(); i27++) {
                                    if (qccVar4.value.get(i27) instanceof qcc) {
                                        qcc qccVar5 = (qcc) qccVar4.value.get(i27);
                                        iArr[i27] = new int[qccVar5.value.size()];
                                        for (int i28 = 0; i28 < qccVar5.value.size(); i28++) {
                                            if (qccVar5.value.get(i28) instanceof tcc) {
                                                iArr[i27][i28] = (int) ((tcc) qccVar5.value.get(i28)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.b4)) {
                                    this.b4 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new v10((byte) 13)).collect(Collectors.joining(",,")));
                                    z7 = z3;
                                    i19 = i4;
                                    uccVar6 = uccVar2;
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 11:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            ArrayList arrayList2 = new ArrayList();
                            pcc pccVar17 = occVar2.value;
                            if (pccVar17 instanceof qcc) {
                                qcc qccVar6 = (qcc) pccVar17;
                                int size6 = qccVar6.value.size();
                                for (int i29 = 0; i29 < size6; i29++) {
                                    pcc pccVar18 = qccVar6.value.get(i29);
                                    if (pccVar18 instanceof vcc) {
                                        arrayList2.add(((vcc) pccVar18).value.replace("️", ""));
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
                                uccVar6 = uccVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case '\f':
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar19 = occVar2.value;
                            if (pccVar19 instanceof vcc) {
                                vcc vccVar = (vcc) pccVar19;
                                if (!TextUtils.equals(vccVar.value, this.X3)) {
                                    String str2 = vccVar.value;
                                    this.X3 = str2;
                                    edit.putString("storiesPosting", str2);
                                    z6 = true;
                                    z7 = true;
                                    i19 = i4;
                                    uccVar6 = uccVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case '\r':
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar20 = occVar2.value;
                            if (pccVar20 instanceof vcc) {
                                String str3 = ((vcc) pccVar20).value;
                                if (!Objects.equals(z21.h, str3)) {
                                    z21.h = str3;
                                    edit.putString("googleAuthClientId", str3);
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    uccVar6 = uccVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case 14:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar21 = occVar2.value;
                            if (pccVar21 instanceof tcc) {
                                double d = ((tcc) pccVar21).value;
                                if (d != this.m3) {
                                    int i31 = (int) d;
                                    this.m3 = i31;
                                    edit.putInt("updateCheckDelay", i31);
                                }
                                z6 = z2;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                break;
                            } else {
                                if ((pccVar21 instanceof vcc) && (intValue = Utilities.A(((vcc) pccVar21).value).intValue()) != this.m3) {
                                    this.m3 = intValue;
                                    edit.putInt("updateCheckDelay", intValue);
                                }
                                z6 = z2;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                            }
                            z6 = true;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 15:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar22 = occVar2.value;
                            if (pccVar22 instanceof qcc) {
                                qcc qccVar7 = (qcc) pccVar22;
                                int size8 = qccVar7.value.size() * 7;
                                int[] iArr2 = new int[size8];
                                int i32 = 0;
                                while (i32 < qccVar7.value.size()) {
                                    pcc pccVar23 = qccVar7.value.get(i32);
                                    if (pccVar23 instanceof ucc) {
                                        ArrayList<occ> arrayList3 = ((ucc) pccVar23).value;
                                        int size9 = arrayList3.size();
                                        int i33 = 0;
                                        while (i33 < size9) {
                                            int i34 = i33 + 1;
                                            occ occVar5 = arrayList3.get(i33);
                                            pcc pccVar24 = occVar5.value;
                                            if (pccVar24 instanceof tcc) {
                                                int i35 = (int) ((tcc) pccVar24).value;
                                                String str4 = occVar5.key;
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
                                            } else if (pccVar24 instanceof vcc) {
                                                String str5 = ((vcc) pccVar24).value;
                                                String str6 = occVar5.key;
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
                                                        ug4.g(e, true);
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
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new ue7((byte) 1)).collect(Collectors.joining(",")));
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 16:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar25 = occVar2.value;
                            if (pccVar25 instanceof tcc) {
                                i19 = (int) ((tcc) pccVar25).value;
                                z6 = z2;
                                z7 = z3;
                                uccVar6 = uccVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case 17:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar26 = occVar2.value;
                            if (pccVar26 instanceof tcc) {
                                i18 = (int) ((tcc) pccVar26).value;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 18:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            HashSet hashSet3 = new HashSet();
                            pcc pccVar27 = occVar2.value;
                            if (pccVar27 instanceof qcc) {
                                ArrayList<pcc> arrayList4 = ((qcc) pccVar27).value;
                                for (int i37 = 0; i37 < arrayList4.size(); i37++) {
                                    if (arrayList4.get(i37) instanceof tcc) {
                                        hashSet3.add(Long.valueOf((long) ((tcc) arrayList4.get(i37)).value));
                                    }
                                }
                            }
                            if (!hashSet3.equals(this.Y3)) {
                                this.Y3 = hashSet3;
                                edit.putStringSet("whitelistedBots", (Set) Collection.-EL.stream(hashSet3).map(new v10((byte) 12)).collect(Collectors.toCollection(new ln1((byte) 1))));
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 19:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            pcc pccVar28 = occVar2.value;
                            if (pccVar28 instanceof rcc) {
                                rcc rccVar = (rcc) pccVar28;
                                if (rccVar.value != this.t3) {
                                    this.t3 = rccVar.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.t3);
                                    if (this.t3) {
                                        cn7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.b(new rk7(messagesStorage, (byte) 21));
                                    }
                                    z6 = true;
                                    z7 = z3;
                                    i19 = i4;
                                    uccVar6 = uccVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                        case 20:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            HashSet hashSet4 = new HashSet();
                            pcc pccVar29 = occVar2.value;
                            if (pccVar29 instanceof qcc) {
                                qcc qccVar8 = (qcc) pccVar29;
                                int size10 = qccVar8.value.size();
                                for (int i38 = 0; i38 < size10; i38++) {
                                    pcc pccVar30 = qccVar8.value.get(i38);
                                    if (pccVar30 instanceof vcc) {
                                        hashSet4.add(((vcc) pccVar30).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.P3.equals(hashSet4)) {
                                this.P3 = hashSet4;
                                edit.putStringSet("webAppAllowedProtocols", hashSet4);
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 21:
                            uccVar = uccVar5;
                            try {
                                hashMap2 = new HashMap();
                                pcc pccVar31 = occVar2.value;
                                if (pccVar31 instanceof ucc) {
                                    ucc uccVar10 = (ucc) pccVar31;
                                    int size11 = uccVar10.value.size();
                                    int i39 = 0;
                                    while (i39 < size11) {
                                        i2 = size;
                                        try {
                                            occVar = uccVar10.value.get(i39);
                                            uccVar4 = uccVar10;
                                            pccVar = occVar.value;
                                            z2 = z6;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = z6;
                                            i3 = i17;
                                            i4 = i19;
                                            uccVar2 = uccVar6;
                                            z3 = z7;
                                            ug4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i19 = i4;
                                            uccVar6 = uccVar2;
                                            i17 = i3 + 1;
                                            uccVar5 = uccVar;
                                            size = i2;
                                        }
                                        try {
                                            if (pccVar instanceof ucc) {
                                                ucc uccVar11 = (ucc) pccVar;
                                                int size12 = uccVar11.value.size();
                                                i3 = i17;
                                                i4 = i19;
                                                uccVar2 = uccVar6;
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
                                                        occ occVar6 = uccVar11.value.get(i40);
                                                        ucc uccVar12 = uccVar11;
                                                        if (occVar6.value instanceof vcc) {
                                                            i16 = i40;
                                                            if ("id".equals(occVar6.key)) {
                                                                j2 = Utilities.B(((vcc) occVar6.value).value).longValue();
                                                            } else if ("access_hash".equals(occVar6.key)) {
                                                                j = Utilities.B(((vcc) occVar6.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(occVar6.key)) {
                                                                str7 = ((vcc) occVar6.value).value;
                                                            }
                                                        } else {
                                                            i16 = i40;
                                                        }
                                                        i40 = i16 + 1;
                                                        size12 = i41;
                                                        uccVar11 = uccVar12;
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        ug4.g(e, true);
                                                        z6 = z2;
                                                        z7 = z3;
                                                        i19 = i4;
                                                        uccVar6 = uccVar2;
                                                        i17 = i3 + 1;
                                                        uccVar5 = uccVar;
                                                        size = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str7 != null) {
                                                    String replace = occVar.key.replace("️", "");
                                                    xj7 xj7Var = new xj7();
                                                    xj7Var.a = j2;
                                                    xj7Var.b = j;
                                                    xj7Var.c = Base64.decode(str7, 8);
                                                    hashMap2.put(replace, xj7Var);
                                                }
                                            } else {
                                                i3 = i17;
                                                i4 = i19;
                                                uccVar2 = uccVar6;
                                                z3 = z7;
                                                i14 = size11;
                                                i15 = i39;
                                            }
                                            i39 = i15 + 1;
                                            uccVar10 = uccVar4;
                                            size11 = i14;
                                            size = i2;
                                            z6 = z2;
                                            i17 = i3;
                                            z7 = z3;
                                            i19 = i4;
                                            uccVar6 = uccVar2;
                                        } catch (Exception e7) {
                                            e = e7;
                                            i3 = i17;
                                            i4 = i19;
                                            uccVar2 = uccVar6;
                                            z3 = z7;
                                            ug4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i19 = i4;
                                            uccVar6 = uccVar2;
                                            i17 = i3 + 1;
                                            uccVar5 = uccVar;
                                            size = i2;
                                        }
                                    }
                                }
                                i2 = size;
                                z2 = z6;
                                i3 = i17;
                                i4 = i19;
                                uccVar2 = uccVar6;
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
                                    xj7 xj7Var2 = (xj7) entry2.getValue();
                                    serializedData3.writeInt64(xj7Var2.a);
                                    serializedData3.writeInt64(xj7Var2.b);
                                    serializedData3.writeByteArray(xj7Var2.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z6 = true;
                                z7 = z3;
                                i19 = i4;
                                uccVar6 = uccVar2;
                            }
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        case 22:
                            HashSet hashSet5 = new HashSet();
                            pcc pccVar32 = occVar2.value;
                            if (pccVar32 instanceof qcc) {
                                qcc qccVar9 = (qcc) pccVar32;
                                int size13 = qccVar9.value.size();
                                int i42 = 0;
                                while (i42 < size13) {
                                    pcc pccVar33 = qccVar9.value.get(i42);
                                    ucc uccVar13 = uccVar5;
                                    if (pccVar33 instanceof vcc) {
                                        hashSet5.add(((vcc) pccVar33).value.toLowerCase());
                                    }
                                    i42++;
                                    uccVar5 = uccVar13;
                                }
                            }
                            uccVar = uccVar5;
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
                            uccVar2 = uccVar6;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                        default:
                            uccVar = uccVar5;
                            i2 = size;
                            z2 = z6;
                            i3 = i17;
                            i4 = i19;
                            uccVar2 = uccVar6;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i19 = i4;
                            uccVar6 = uccVar2;
                            break;
                    }
                    i17 = i3 + 1;
                    uccVar5 = uccVar;
                    size = i2;
                }
                boolean z8 = z6;
                int i43 = i19;
                ucc uccVar14 = uccVar6;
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
                    nm.h3(new ze7(this, (byte) 8));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    nm.h3(new ze7(this, (byte) 23));
                }
                if (uccVar14 != null) {
                    for (int i44 = 0; i44 < uccVar14.value.size(); i44++) {
                        occ occVar7 = uccVar14.value.get(i44);
                        if ("settings_mask".equals(occVar7.key)) {
                            pcc pccVar34 = occVar7.value;
                            if (pccVar34 instanceof qcc) {
                                ArrayList<pcc> arrayList5 = ((qcc) pccVar34).value;
                                try {
                                    tuh.a = (int) ((tcc) arrayList5.get(0)).value;
                                    tuh.b = (int) ((tcc) arrayList5.get(1)).value;
                                    tuh.c = (int) ((tcc) arrayList5.get(2)).value;
                                } catch (Exception e9) {
                                    ug4.g(e9, true);
                                }
                            }
                        }
                        if ("battery_low".equals(occVar7.key)) {
                            pcc pccVar35 = occVar7.value;
                            if (pccVar35 instanceof qcc) {
                                ArrayList<pcc> arrayList6 = ((qcc) pccVar35).value;
                                try {
                                    tuh.d = (int) ((tcc) arrayList6.get(0)).value;
                                    tuh.e = (int) ((tcc) arrayList6.get(1)).value;
                                    tuh.f = (int) ((tcc) arrayList6.get(2)).value;
                                } catch (Exception e10) {
                                    ug4.g(e10, true);
                                }
                            }
                        }
                    }
                    tuh.g();
                }
                this.r4.b();
                if (z9) {
                    nm.h3(new ze7(this, (byte) 24));
                }
                Utilities.d.b(new tua(yua.n(this.currentAccount), (byte) 2));
            }
        }
        nm.r(this.F4);
        nm.i3(this.F4, 240010L);
    }

    public final void Y3(final ydd yddVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() { // from class: tg7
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
                sp6 sp6Var;
                ydd yddVar2;
                sp6 sp6Var2;
                SparseArray sparseArray2;
                TLRPC.Message message;
                byte b;
                int i5;
                sp6 sp6Var3;
                ConcurrentHashMap concurrentHashMap;
                ConcurrentHashMap concurrentHashMap2;
                sp6 sp6Var4;
                boolean z6;
                sp6 sp6Var5;
                sp6 sp6Var6;
                ConcurrentHashMap concurrentHashMap3;
                sp6 sp6Var7;
                ConcurrentHashMap concurrentHashMap4;
                SparseArray sparseArray3;
                sp6 sp6Var8;
                int i6;
                sp6 sp6Var9;
                boolean z7;
                bxb bxbVar;
                ConcurrentHashMap concurrentHashMap5;
                byte b2;
                sp6 sp6Var10;
                TLRPC.Message message2;
                int i7;
                ydd yddVar3;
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
                sp6 sp6Var11;
                sp6 sp6Var12;
                sp6 sp6Var13;
                ArrayList arrayList3;
                int i15;
                final mk7 mk7Var = mk7.this;
                final int i16 = i;
                final byte b4 = i4;
                final ydd yddVar4 = yddVar;
                final boolean z8 = z3;
                final ArrayList arrayList4 = arrayList2;
                final boolean z9 = z;
                final int i17 = i3;
                ArrayList arrayList5 = arrayList;
                int i18 = i2;
                boolean z10 = z2;
                ConcurrentHashMap concurrentHashMap6 = mk7Var.V;
                ConcurrentHashMap concurrentHashMap7 = mk7Var.U;
                boolean z11 = mk7Var.L4;
                byte b5 = 2;
                if (mk7Var.g2) {
                    z4 = z10;
                } else {
                    z4 = z10;
                    sp6 sp6Var14 = null;
                    Utilities.d.b(new gj7(mk7Var, sp6Var14, sp6Var14, b5));
                    mk7Var.g2 = true;
                }
                if (z21.a) {
                    StringBuilder p = eu2.p("loaded folderId ", i16, " loadType ", b4, " count ");
                    p.append(yddVar4.dialogs.size());
                    ug4.b(p.toString());
                }
                boolean z12 = b4 == z11 || b4 == 4;
                if (!z12 && !z8) {
                    mk7Var.o(yddVar4.dialogs);
                }
                if (b4 == 4 && yddVar4.dialogs.isEmpty()) {
                    nm.h3(new ze7(mk7Var, (byte) 28));
                    return;
                }
                final long[] g = mk7Var.getUserConfig().g(i16);
                if (b4 == z11 && yddVar4.dialogs.size() == 0) {
                    nm.h3(new Runnable() { // from class: vh7
                        @Override // java.lang.Runnable
                        public final void run() {
                            mk7 mk7Var2 = mk7.this;
                            SparseBooleanArray sparseBooleanArray = mk7Var2.a2;
                            SparseBooleanArray sparseBooleanArray2 = mk7Var2.Z1;
                            mk7Var2.o4(yddVar4.users, true);
                            ArrayList arrayList6 = arrayList4;
                            if (arrayList6 != null) {
                                for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                    long j8 = ((l2d) arrayList6.get(i19)).id;
                                    mk7Var2.g1.k(j8, (l2d) arrayList6.get(i19));
                                    mk7Var2.o4.X(j8);
                                }
                            }
                            SparseBooleanArray sparseBooleanArray3 = mk7Var2.Y1;
                            int i20 = i16;
                            sparseBooleanArray3.put(i20, false);
                            if (z9) {
                                sparseBooleanArray2.put(i20, false);
                                sparseBooleanArray.put(i20, false);
                            } else if (g[0] == 2147483647L) {
                                if (i20 == 0) {
                                    mk7Var2.R = TLObject.FLAG_31;
                                }
                                sparseBooleanArray2.put(i20, true);
                                sparseBooleanArray.put(i20, true);
                            } else {
                                mk7Var2.g3(i20, 0, i17, false, null);
                            }
                            mk7Var2.getNotificationCenter().k(ex7.r, new Object[0]);
                        }
                    });
                    return;
                }
                long[] jArr = g;
                ArrayList arrayList6 = arrayList5;
                int i19 = i16;
                sp6 sp6Var15 = new sp6();
                sp6 sp6Var16 = new sp6();
                sp6 sp6Var17 = new sp6();
                sp6 sp6Var18 = new sp6();
                int i20 = 0;
                while (i20 < yddVar4.users.size()) {
                    k2d k2dVar = yddVar4.users.get(i20);
                    sp6Var17.k(k2dVar.id, k2dVar);
                    i20++;
                    concurrentHashMap6 = concurrentHashMap6;
                    concurrentHashMap7 = concurrentHashMap7;
                }
                ConcurrentHashMap concurrentHashMap8 = concurrentHashMap6;
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap7;
                int i21 = 0;
                sp6 sp6Var19 = sp6Var17;
                while (i21 < yddVar4.chats.size()) {
                    bxb bxbVar2 = yddVar4.chats.get(i21);
                    sp6Var18.k(bxbVar2.id, bxbVar2);
                    i21++;
                    jArr = jArr;
                    sp6Var19 = sp6Var19;
                }
                long[] jArr2 = jArr;
                sp6 sp6Var20 = sp6Var19;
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
                    mk7Var.X1.put(i19, i18 + i17);
                }
                ArrayList arrayList7 = new ArrayList();
                TLRPC.Message message3 = null;
                int i23 = 0;
                sp6 sp6Var21 = sp6Var18;
                while (i23 < yddVar4.messages.size()) {
                    TLRPC.Message message4 = yddVar4.messages.get(i23);
                    ArrayList arrayList8 = arrayList6;
                    int i24 = message4.date;
                    sp6 sp6Var22 = sp6Var15;
                    if (i24 == 0) {
                        i15 = i23;
                        sp6Var12 = sp6Var21;
                        sp6Var13 = sp6Var20;
                    } else {
                        if (message3 == null || i24 < message3.date) {
                            message3 = message4;
                        }
                        ukc ukcVar = message4.peer_id;
                        int i25 = i23;
                        TLRPC.Message message5 = message3;
                        long j8 = ukcVar.channel_id;
                        if (j8 != 0) {
                            bxb bxbVar3 = (bxb) sp6Var21.f(j8);
                            if (bxbVar3 != null && bxbVar3.left) {
                                long j9 = mk7Var.x2;
                                if (j9 != 0) {
                                }
                                i15 = i25;
                                sp6Var12 = sp6Var21;
                                sp6Var13 = sp6Var20;
                            }
                            sp6Var12 = sp6Var21;
                            dc7 dc7Var = new dc7(mk7Var.currentAccount, message4, sp6Var20, sp6Var12, false, false);
                            sp6Var13 = sp6Var20;
                            arrayList7.add(dc7Var);
                            long E0 = dc7.E0(dc7Var.k);
                            arrayList3 = (ArrayList) sp6Var16.f(E0);
                            if (arrayList3 != null) {
                                i15 = i25;
                                arrayList3 = new ArrayList(1);
                            } else {
                                i15 = i25;
                            }
                            arrayList3.add(dc7Var);
                            sp6Var16.k(E0, arrayList3);
                        } else {
                            long j10 = ukcVar.chat_id;
                            if (j10 != 0) {
                                bxb bxbVar4 = (bxb) sp6Var21.f(j10);
                                if (bxbVar4 != null) {
                                }
                            }
                            sp6Var12 = sp6Var21;
                            dc7 dc7Var2 = new dc7(mk7Var.currentAccount, message4, sp6Var20, sp6Var12, false, false);
                            sp6Var13 = sp6Var20;
                            arrayList7.add(dc7Var2);
                            long E02 = dc7.E0(dc7Var2.k);
                            arrayList3 = (ArrayList) sp6Var16.f(E02);
                            if (arrayList3 != null) {
                            }
                            arrayList3.add(dc7Var2);
                            sp6Var16.k(E02, arrayList3);
                        }
                        message3 = message5;
                    }
                    i23 = i15 + 1;
                    sp6Var20 = sp6Var13;
                    sp6Var21 = sp6Var12;
                    arrayList6 = arrayList8;
                    sp6Var15 = sp6Var22;
                }
                final ArrayList arrayList9 = arrayList6;
                sp6 sp6Var23 = sp6Var15;
                sp6 sp6Var24 = sp6Var21;
                sp6 sp6Var25 = sp6Var20;
                if (z8 || z4 || jArr2[0] == -1 || b4 != 0) {
                    sp6Var = sp6Var25;
                    yddVar2 = yddVar4;
                    sp6Var2 = sp6Var16;
                    sparseArray2 = sparseArray;
                    message = message3;
                    b = z11 ? 1 : 0;
                    i5 = i18;
                    sp6Var3 = sp6Var24;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    sp6Var4 = sp6Var23;
                    z6 = true;
                } else {
                    int m = mk7Var.getUserConfig().m(i19);
                    z6 = true;
                    int size2 = yddVar4.dialogs.size() - 1;
                    TLRPC.Message message6 = null;
                    sp6 sp6Var26 = sp6Var16;
                    while (size2 >= 0 && message6 == null) {
                        g0c g0cVar = yddVar4.dialogs.get(size2);
                        if (g0cVar.pinned || g0cVar.top_message == 0) {
                            i13 = m;
                            i14 = i19;
                        } else {
                            long n = gj3.n(g0cVar.peer);
                            i13 = m;
                            i14 = i19;
                            int i26 = 0;
                            sp6Var26 = sp6Var26;
                            while (i26 < yddVar4.messages.size()) {
                                TLRPC.Message message7 = yddVar4.messages.get(i26);
                                int i27 = i26;
                                sp6Var11 = sp6Var26;
                                if (message7.id == g0cVar.top_message && message7.date != 0 && dc7.E0(message7) == n) {
                                    message6 = message7;
                                    break;
                                } else {
                                    i26 = i27 + 1;
                                    sp6Var26 = sp6Var11;
                                }
                            }
                        }
                        sp6Var11 = sp6Var26;
                        size2--;
                        m = i13;
                        i19 = i14;
                        sp6Var26 = sp6Var11;
                    }
                    int i28 = m;
                    int i29 = i19;
                    sp6 sp6Var27 = sp6Var26;
                    TLRPC.Message message8 = message6 == null ? message3 : message6;
                    if (message8 == null || message8.id == jArr2[0]) {
                        SparseArray sparseArray6 = sparseArray;
                        yddVar3 = yddVar4;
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
                        int size3 = yddVar4.dialogs.size() + i28;
                        int i30 = message8.id;
                        int i31 = message8.date;
                        long j11 = message8.peer_id.channel_id;
                        if (j11 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= yddVar4.chats.size()) {
                                    i12 = size3;
                                    j7 = 0;
                                    break;
                                }
                                bxb bxbVar5 = yddVar4.chats.get(i32);
                                int i33 = i32;
                                i12 = size3;
                                if (bxbVar5.id == j11) {
                                    j7 = bxbVar5.access_hash;
                                    break;
                                } else {
                                    i32 = i33 + 1;
                                    size3 = i12;
                                }
                            }
                            yddVar3 = yddVar4;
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
                            ukc ukcVar2 = message3.peer_id;
                            long j13 = ukcVar2.chat_id;
                            if (j13 != 0) {
                                int i34 = 0;
                                while (true) {
                                    if (i34 >= yddVar4.chats.size()) {
                                        i11 = i30;
                                        sparseArray5 = sparseArray;
                                        j6 = 0;
                                        break;
                                    }
                                    bxb bxbVar6 = yddVar4.chats.get(i34);
                                    i11 = i30;
                                    sparseArray5 = sparseArray;
                                    if (bxbVar6.id == j13) {
                                        j6 = bxbVar6.access_hash;
                                        break;
                                    } else {
                                        i34++;
                                        sparseArray = sparseArray5;
                                        i30 = i11;
                                    }
                                }
                                yddVar3 = yddVar4;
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
                                long j15 = ukcVar2.user_id;
                                if (j15 != 0) {
                                    int i36 = 0;
                                    while (true) {
                                        if (i36 >= yddVar4.users.size()) {
                                            j5 = 0;
                                            break;
                                        }
                                        k2d k2dVar2 = yddVar4.users.get(i36);
                                        if (k2dVar2.id == j15) {
                                            j5 = k2dVar2.access_hash;
                                            break;
                                        }
                                        i36++;
                                    }
                                    yddVar3 = yddVar4;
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
                                    yddVar3 = yddVar4;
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
                    sp6Var = sp6Var25;
                    i5 = i18;
                    b = b3;
                    sparseArray2 = sparseArray4;
                    sp6Var3 = sp6Var24;
                    sp6Var2 = sp6Var27;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    sp6Var4 = sp6Var23;
                    yddVar2 = yddVar3;
                    mk7Var.getUserConfig().w(i29, i8, i10, j, j4, j2, j3);
                    i19 = i29;
                    mk7Var.getUserConfig().y(i19, i9);
                    mk7Var.getUserConfig().u(false);
                }
                final ArrayList arrayList10 = new ArrayList();
                final ydd yddVar5 = yddVar2;
                int i37 = 0;
                while (i37 < yddVar5.dialogs.size()) {
                    g0c g0cVar2 = yddVar5.dialogs.get(i37);
                    gj3.w(g0cVar2);
                    long j17 = g0cVar2.id;
                    if (j17 == 0) {
                        i6 = i19;
                        concurrentHashMap5 = concurrentHashMap2;
                        b2 = b;
                        sp6Var10 = sp6Var4;
                        sp6Var8 = sp6Var2;
                        sp6Var9 = sp6Var3;
                        sparseArray3 = sparseArray2;
                    } else {
                        sparseArray3 = sparseArray2;
                        if (gj3.B(j17) && sparseArray3 != null && sparseArray3.get((int) (g0cVar2.id & 4294967295L)) == null) {
                            i6 = i19;
                            concurrentHashMap5 = concurrentHashMap2;
                            b2 = b;
                            sp6Var10 = sp6Var4;
                            sp6Var8 = sp6Var2;
                            sp6Var9 = sp6Var3;
                        } else {
                            long j18 = mk7Var.x2;
                            if (j18 != 0 && j18 == g0cVar2.id) {
                                mk7Var.v2 = g0cVar2;
                            }
                            if (g0cVar2.last_message_date == 0) {
                                sp6Var8 = sp6Var2;
                                ArrayList arrayList11 = (ArrayList) sp6Var8.f(g0cVar2.id);
                                if (arrayList11 != null) {
                                    int i38 = Integer.MIN_VALUE;
                                    for (int i39 = 0; i39 < arrayList11.size(); i39++) {
                                        dc7 dc7Var3 = (dc7) arrayList11.get(i39);
                                        if (dc7Var3 != null && (message2 = dc7Var3.k) != null && (i7 = message2.date) > i38) {
                                            i38 = i7;
                                        }
                                    }
                                    if (i38 > Integer.MIN_VALUE) {
                                        g0cVar2.last_message_date = i38;
                                    }
                                }
                            } else {
                                sp6Var8 = sp6Var2;
                            }
                            boolean x = gj3.x(g0cVar2);
                            long j19 = g0cVar2.id;
                            if (x) {
                                sp6Var9 = sp6Var3;
                                bxb bxbVar7 = (bxb) sp6Var9.f(-j19);
                                if (bxbVar7 != null) {
                                    z7 = bxbVar7.megagroup;
                                    if (qe2.r0(bxbVar7)) {
                                        long j20 = mk7Var.x2;
                                        i6 = i19;
                                        if (j20 != 0) {
                                        }
                                        concurrentHashMap5 = concurrentHashMap2;
                                        b2 = b;
                                        sp6Var10 = sp6Var4;
                                    } else {
                                        i6 = i19;
                                    }
                                } else {
                                    i6 = i19;
                                    z7 = z6;
                                }
                                mk7Var.U0.put(-g0cVar2.id, g0cVar2.pts);
                                sp6Var10 = sp6Var4;
                                sp6Var10.k(g0cVar2.id, g0cVar2);
                                byte b6 = b;
                                if (z7 && b4 == b6 && ((g0cVar2.read_outbox_max_id == 0 || g0cVar2.read_inbox_max_id == 0) && g0cVar2.top_message != 0)) {
                                    arrayList10.add(g0cVar2);
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                Integer num = (Integer) concurrentHashMap5.get(Long.valueOf(g0cVar2.id));
                                b2 = b6;
                                concurrentHashMap5.put(Long.valueOf(g0cVar2.id), Integer.valueOf(Math.max((num != null ? 0 : num).intValue(), g0cVar2.read_inbox_max_id)));
                                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar2.id));
                                concurrentHashMap.put(Long.valueOf(g0cVar2.id), Integer.valueOf(Math.max((num2 != null ? 0 : num2).intValue(), g0cVar2.read_outbox_max_id)));
                            } else {
                                i6 = i19;
                                sp6Var9 = sp6Var3;
                                if (!gj3.y(j19) || (bxbVar = (bxb) sp6Var9.f(-g0cVar2.id)) == null || (bxbVar.migrated_to == null && !qe2.r0(bxbVar))) {
                                    z7 = z6;
                                    sp6Var10 = sp6Var4;
                                    sp6Var10.k(g0cVar2.id, g0cVar2);
                                    byte b62 = b;
                                    if (z7) {
                                        arrayList10.add(g0cVar2);
                                    }
                                    concurrentHashMap5 = concurrentHashMap2;
                                    Integer num3 = (Integer) concurrentHashMap5.get(Long.valueOf(g0cVar2.id));
                                    b2 = b62;
                                    concurrentHashMap5.put(Long.valueOf(g0cVar2.id), Integer.valueOf(Math.max((num3 != null ? 0 : num3).intValue(), g0cVar2.read_inbox_max_id)));
                                    Integer num22 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar2.id));
                                    concurrentHashMap.put(Long.valueOf(g0cVar2.id), Integer.valueOf(Math.max((num22 != null ? 0 : num22).intValue(), g0cVar2.read_outbox_max_id)));
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                b2 = b;
                                sp6Var10 = sp6Var4;
                            }
                        }
                    }
                    i37++;
                    concurrentHashMap2 = concurrentHashMap5;
                    sp6Var2 = sp6Var8;
                    sparseArray2 = sparseArray3;
                    sp6Var4 = sp6Var10;
                    sp6Var3 = sp6Var9;
                    i19 = i6;
                    b = b2;
                }
                final int i40 = i19;
                ConcurrentHashMap concurrentHashMap10 = concurrentHashMap2;
                final sp6 sp6Var28 = sp6Var4;
                sp6 sp6Var29 = sp6Var2;
                final sp6 sp6Var30 = sp6Var3;
                if (z12) {
                    sp6Var5 = sp6Var29;
                } else {
                    zt5.T(yddVar5.messages);
                    int i41 = 0;
                    while (i41 < yddVar5.messages.size()) {
                        TLRPC.Message message9 = yddVar5.messages.get(i41);
                        aec aecVar = message9.action;
                        if (aecVar instanceof oec) {
                            sp6Var6 = sp6Var;
                            k2d k2dVar3 = (k2d) sp6Var6.f(aecVar.user_id);
                            if (k2dVar3 != null && k2dVar3.bot) {
                                message9.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                message9.flags |= 64;
                            }
                        } else {
                            sp6Var6 = sp6Var;
                        }
                        aec aecVar2 = message9.action;
                        if ((aecVar2 instanceof wec) || (aecVar2 instanceof gec)) {
                            concurrentHashMap3 = concurrentHashMap10;
                            sp6Var7 = sp6Var29;
                            sp6Var = sp6Var6;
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
                                sp6Var7 = sp6Var29;
                                sp6Var = sp6Var6;
                                num4 = Integer.valueOf(mk7Var.getMessagesStorage().W(message9.dialog_id, message9.out));
                                concurrentHashMap4.put(Long.valueOf(message9.dialog_id), num4);
                            } else {
                                sp6Var7 = sp6Var29;
                                sp6Var = sp6Var6;
                            }
                            message9.unread = num4.intValue() < message9.id ? z6 : false;
                        }
                        i41++;
                        sp6Var29 = sp6Var7;
                        concurrentHashMap10 = concurrentHashMap3;
                    }
                    sp6Var5 = sp6Var29;
                    mk7Var.getMessagesStorage().j1(yddVar5, b4 == mk7Var.N4 ? 3 : 0);
                }
                if (b4 == mk7Var.M4) {
                    bxb bxbVar8 = yddVar5.chats.get(0);
                    mk7Var.K0(bxbVar8.id);
                    nm.h3(new of7(mk7Var, bxbVar8, (byte) 2));
                }
                final boolean z13 = z4;
                final boolean z14 = z12;
                final TLRPC.Message message10 = message;
                final sp6 sp6Var31 = sp6Var5;
                final int i42 = i5;
                nm.h3(new Runnable() { // from class: wh7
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
                        ydd yddVar6;
                        long j21;
                        mk7 mk7Var2;
                        long j22;
                        ArrayList arrayList12;
                        mk7 mk7Var3;
                        g8c m8cVar;
                        SparseBooleanArray sparseBooleanArray2;
                        int i45;
                        int i46;
                        ydd yddVar7;
                        int i47;
                        sp6 sp6Var32;
                        ArrayList arrayList13;
                        byte b9;
                        sp6 sp6Var33;
                        sp6 sp6Var34;
                        int i48;
                        int i49;
                        int i50;
                        ArrayList arrayList14;
                        int i51;
                        int i52;
                        sp6 sp6Var35;
                        mk7 mk7Var4 = mk7.this;
                        SparseBooleanArray sparseBooleanArray3 = mk7Var4.a2;
                        byte b10 = mk7Var4.M4;
                        byte b11 = mk7Var4.N4;
                        SparseBooleanArray sparseBooleanArray4 = mk7Var4.Z1;
                        sp6 sp6Var36 = mk7Var4.X;
                        ArrayList arrayList15 = mk7Var4.y;
                        sp6 sp6Var37 = mk7Var4.Y;
                        SparseArray sparseArray8 = mk7Var4.a0;
                        sp6 sp6Var38 = mk7Var4.W;
                        x3f x3fVar = mk7Var4.o4;
                        byte b12 = b4;
                        if (b12 == 4) {
                            mk7Var4.S = true;
                        } else {
                            TLRPC.Message message11 = message10;
                            if (message11 != null) {
                                mk7Var4.R = Math.min(mk7Var4.R, message11.date);
                            } else {
                                mk7Var4.R = TLObject.FLAG_31;
                            }
                        }
                        boolean z16 = z14;
                        ydd yddVar8 = yddVar5;
                        if (!z16) {
                            mk7Var4.n(yddVar8.dialogs);
                            mk7Var4.getMediaDataController().N0();
                        }
                        mk7Var4.o4(yddVar8.users, z16);
                        mk7Var4.h4(yddVar8.chats, z16);
                        ArrayList arrayList16 = arrayList4;
                        if (arrayList16 != null) {
                            int i53 = 0;
                            while (i53 < arrayList16.size()) {
                                SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                                long j23 = ((l2d) arrayList16.get(i53)).id;
                                mk7Var4.g1.k(j23, (l2d) arrayList16.get(i53));
                                x3fVar.X(j23);
                                i53++;
                                sparseBooleanArray4 = sparseBooleanArray5;
                                sp6Var37 = sp6Var37;
                                arrayList16 = arrayList16;
                            }
                        }
                        SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                        sp6 sp6Var39 = sp6Var37;
                        ArrayList arrayList17 = arrayList9;
                        if (arrayList17 != null) {
                            for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList17.get(i54);
                                if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                    int i55 = encryptedChat2.layer;
                                    Typeface typeface = nm.a;
                                    if ((i55 & 65535) < 151) {
                                        mk7Var4.getSecretChatHelper().w(encryptedChat2, null);
                                    }
                                }
                                mk7Var4.k4(encryptedChat2, true);
                            }
                        }
                        boolean z17 = z13;
                        int i56 = i40;
                        if (!z17 && b12 != b11 && b12 != b10 && b12 != 4) {
                            mk7Var4.Y1.put(i56, false);
                        }
                        mk7Var4.W1 = true;
                        int i57 = (!z17 || arrayList15.isEmpty()) ? 0 : ((g0c) h50.g(1, arrayList15)).last_message_date;
                        int i58 = 0;
                        int i59 = 0;
                        boolean z18 = false;
                        while (true) {
                            sp6 sp6Var40 = sp6Var28;
                            i43 = i58;
                            b7 = b10;
                            b8 = b11;
                            if (i59 >= sp6Var40.m()) {
                                break;
                            }
                            long j24 = sp6Var40.j(i59);
                            g0c g0cVar3 = (g0c) sp6Var40.n(i59);
                            g0c g0cVar4 = (g0c) sp6Var38.f(j24);
                            if (!z17 || g0cVar4 == null) {
                                i45 = i59;
                            } else {
                                i45 = i59;
                                g0cVar4.folder_id = g0cVar3.folder_id;
                            }
                            if (!z17 || i57 == 0 || g0cVar3.last_message_date >= i57) {
                                if (z16) {
                                    i46 = i57;
                                    yddVar7 = yddVar8;
                                } else {
                                    yddVar7 = yddVar8;
                                    i46 = i57;
                                    mk7Var4.getMediaDataController().D1(g0cVar3.id, 0L, g0cVar3.draft);
                                    if (g0cVar3.draft instanceof e1c) {
                                        mk7Var4.getMediaDataController().V1(g0cVar3.id, 0L, g0cVar3.draft, null, false);
                                    }
                                }
                                int i60 = g0cVar3.folder_id != i56 ? i43 + 1 : i43;
                                ArrayList arrayList18 = (ArrayList) sp6Var31.f(g0cVar3.id);
                                if (g0cVar4 == null) {
                                    sp6Var38.k(j24, g0cVar3);
                                    sp6Var36.k(j24, arrayList18);
                                    if (arrayList18 != null) {
                                        int i61 = 0;
                                        while (i61 < arrayList18.size()) {
                                            dc7 dc7Var4 = (dc7) arrayList18.get(i61);
                                            if (dc7Var4 != null && dc7Var4.k.peer_id.channel_id == 0) {
                                                sparseArray8.put(dc7Var4.j1(), dc7Var4);
                                                long j25 = dc7Var4.k.random_id;
                                                if (j25 != 0) {
                                                    i52 = i56;
                                                    sp6Var35 = sp6Var39;
                                                    sp6Var35.k(j25, dc7Var4);
                                                    i61++;
                                                    sp6Var39 = sp6Var35;
                                                    i56 = i52;
                                                }
                                            }
                                            i52 = i56;
                                            sp6Var35 = sp6Var39;
                                            i61++;
                                            sp6Var39 = sp6Var35;
                                            i56 = i52;
                                        }
                                    }
                                    i47 = i56;
                                    sp6Var32 = sp6Var39;
                                    if (x3fVar.z(j24)) {
                                        x3fVar.g(j24);
                                    }
                                    sp6Var33 = sp6Var36;
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    i58 = i60;
                                    z18 = true;
                                } else {
                                    i47 = i56;
                                    sp6Var32 = sp6Var39;
                                    if (!z16) {
                                        g0cVar4.notify_settings = g0cVar3.notify_settings;
                                    }
                                    g0cVar4.pinned = g0cVar3.pinned;
                                    g0cVar4.pinnedNum = g0cVar3.pinnedNum;
                                    ArrayList arrayList19 = (ArrayList) sp6Var36.f(j24);
                                    int i62 = 0;
                                    while (arrayList19 != null) {
                                        b9 = b12;
                                        if (i62 < arrayList19.size()) {
                                            if (arrayList19.get(i62) == null || !((dc7) arrayList19.get(i62)).Z) {
                                                i62++;
                                                b12 = b9;
                                            }
                                        } else if (g0cVar4.top_message <= 0) {
                                            sp6Var38.k(j24, g0cVar3);
                                            sp6Var36.k(j24, arrayList18);
                                            int i63 = 0;
                                            while (i63 < arrayList19.size()) {
                                                dc7 dc7Var5 = (dc7) arrayList19.get(i63);
                                                if (dc7Var5 == null) {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                } else {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                    if (dc7Var5.k.peer_id.channel_id == 0) {
                                                        sparseArray8.remove(dc7Var5.j1());
                                                    }
                                                    long j26 = dc7Var5.k.random_id;
                                                    if (j26 != 0) {
                                                        sp6Var32.l(j26);
                                                    }
                                                }
                                                i63 = i51 + 1;
                                                arrayList15 = arrayList14;
                                            }
                                            arrayList13 = arrayList15;
                                            if (arrayList18 != null) {
                                                int i64 = 0;
                                                while (i64 < arrayList18.size()) {
                                                    dc7 dc7Var6 = (dc7) arrayList18.get(i64);
                                                    if (dc7Var6 == null || dc7Var6.k.peer_id.channel_id != 0) {
                                                        i49 = i64;
                                                    } else {
                                                        int i65 = 0;
                                                        while (true) {
                                                            if (i65 >= arrayList19.size()) {
                                                                i49 = i64;
                                                                break;
                                                            }
                                                            dc7 dc7Var7 = (dc7) arrayList19.get(i65);
                                                            i49 = i64;
                                                            if (dc7Var7 != null) {
                                                                i50 = i65;
                                                                if (dc7Var7.j1() == dc7Var6.j1()) {
                                                                    dc7Var6.Z = dc7Var7.Z;
                                                                    break;
                                                                }
                                                            } else {
                                                                i50 = i65;
                                                            }
                                                            i65 = i50 + 1;
                                                            i64 = i49;
                                                        }
                                                        sparseArray8.put(dc7Var6.j1(), dc7Var6);
                                                        long j27 = dc7Var6.k.random_id;
                                                        if (j27 != 0) {
                                                            sp6Var32.k(j27, dc7Var6);
                                                        }
                                                    }
                                                    i64 = i49 + 1;
                                                }
                                            }
                                            if (x3fVar.z(j24)) {
                                                x3fVar.g(j24);
                                            }
                                            sp6Var33 = sp6Var36;
                                            i58 = i60;
                                        }
                                        arrayList13 = arrayList15;
                                        break;
                                    }
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    if (g0cVar3.top_message < g0cVar4.top_message) {
                                        if ((arrayList19 == null) == (arrayList18 == null)) {
                                            if (arrayList19 != null) {
                                                if (arrayList18 != null) {
                                                }
                                            }
                                            sp6Var33 = sp6Var36;
                                            i58 = i60;
                                        }
                                    }
                                    sp6Var38.k(j24, g0cVar3);
                                    sp6Var36.k(j24, arrayList18);
                                    if (arrayList19 != null) {
                                        for (int i66 = 0; i66 < arrayList19.size(); i66++) {
                                            dc7 dc7Var8 = (dc7) arrayList19.get(i66);
                                            if (dc7Var8 != null) {
                                                if (dc7Var8.k.peer_id.channel_id == 0) {
                                                    sparseArray8.remove(dc7Var8.j1());
                                                }
                                                long j28 = dc7Var8.k.random_id;
                                                if (j28 != 0) {
                                                    sp6Var32.l(j28);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList18 != null) {
                                        int i67 = 0;
                                        while (i67 < arrayList18.size()) {
                                            dc7 dc7Var9 = (dc7) arrayList18.get(i67);
                                            if (dc7Var9 == null || dc7Var9.k.peer_id.channel_id != 0) {
                                                sp6Var34 = sp6Var36;
                                                i48 = i67;
                                            } else {
                                                int i68 = 0;
                                                while (arrayList19 != null && i68 < arrayList19.size()) {
                                                    dc7 dc7Var10 = (dc7) arrayList19.get(i68);
                                                    sp6Var34 = sp6Var36;
                                                    if (dc7Var10 != null) {
                                                        i48 = i67;
                                                        if (dc7Var10.j1() == dc7Var9.j1()) {
                                                            dc7Var9.Z = dc7Var10.Z;
                                                            break;
                                                        }
                                                    } else {
                                                        i48 = i67;
                                                    }
                                                    i68++;
                                                    sp6Var36 = sp6Var34;
                                                    i67 = i48;
                                                }
                                                sp6Var34 = sp6Var36;
                                                i48 = i67;
                                                sparseArray8.put(dc7Var9.j1(), dc7Var9);
                                                long j29 = dc7Var9.k.random_id;
                                                if (j29 != 0) {
                                                    sp6Var32.k(j29, dc7Var9);
                                                }
                                            }
                                            i67 = i48 + 1;
                                            sp6Var36 = sp6Var34;
                                        }
                                    }
                                    sp6Var33 = sp6Var36;
                                    if (x3fVar.z(j24)) {
                                        x3fVar.g(j24);
                                    }
                                    i58 = i60;
                                }
                            } else {
                                i47 = i56;
                                sp6Var33 = sp6Var36;
                                i46 = i57;
                                yddVar7 = yddVar8;
                                sp6Var32 = sp6Var39;
                                i58 = i43;
                                arrayList13 = arrayList15;
                                b9 = b12;
                            }
                            i59 = i45 + 1;
                            arrayList15 = arrayList13;
                            b12 = b9;
                            b10 = b7;
                            b11 = b8;
                            sp6Var36 = sp6Var33;
                            yddVar8 = yddVar7;
                            i57 = i46;
                            sp6Var39 = sp6Var32;
                            i56 = i47;
                        }
                        int i69 = i56;
                        byte b13 = b12;
                        ydd yddVar9 = yddVar8;
                        long j30 = 0;
                        ArrayList arrayList20 = arrayList15;
                        arrayList20.clear();
                        int m2 = sp6Var38.m();
                        for (int i70 = 0; i70 < m2; i70++) {
                            g0c g0cVar5 = (g0c) sp6Var38.n(i70);
                            if (mk7Var4.z0.h(g0cVar5.id) < 0) {
                                arrayList20.add(g0cVar5);
                            }
                        }
                        mk7Var4.m5(z17 ? sp6Var30 : null);
                        sp6 sp6Var41 = mk7Var4.getMediaDataController().x1;
                        int m3 = sp6Var41.m();
                        int i71 = 0;
                        while (i71 < m3) {
                            long j31 = j30;
                            d1c d1cVar = (d1c) ((sp6) sp6Var41.n(i71)).f(j31);
                            if (d1cVar != null) {
                                mk7Var4.j4(sp6Var41.j(i71), d1cVar);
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
                            yddVar6 = yddVar9;
                        } else {
                            yddVar6 = yddVar9;
                            z15 = z19;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            sparseBooleanArray.put(i44, (yddVar6.dialogs.size() == 0 || yddVar6.dialogs.size() != i72) && b13 == 0);
                            if (i43 > 0 && i43 < 20 && i44 == 0) {
                                sparseBooleanArray.put(1, true);
                                if (mk7Var4.getUserConfig().g(i44)[0] == 2147483647L) {
                                    sparseBooleanArray2 = sparseBooleanArray3;
                                    sparseBooleanArray2.put(1, true);
                                    if (!z15) {
                                        sparseBooleanArray2.put(i44, (yddVar6.dialogs.size() == 0 || yddVar6.dialogs.size() != i72) && b13 == 0);
                                    }
                                }
                            }
                            sparseBooleanArray2 = sparseBooleanArray3;
                            if (!z15) {
                            }
                        }
                        int m4 = mk7Var4.getUserConfig().m(i44);
                        long[] g2 = mk7Var4.getUserConfig().g(i44);
                        if (!z15 && !z17 && m4 < 400) {
                            long j33 = g2[0];
                            if (j33 != -1 && j33 != 2147483647L) {
                                j21 = j32;
                                mk7Var4.g3(i44, 0, 100, false, null);
                                mk7Var4.getNotificationCenter().k(ex7.r, new Object[0]);
                                if (!z17) {
                                    mk7Var4.getUserConfig().N = i42;
                                    mk7Var4.getUserConfig().u(false);
                                    mk7Var4.c2 = false;
                                    mk7Var4.getNotificationCenter().k(ex7.R0, new Object[0]);
                                } else if (!z18 && b13 == mk7Var4.L4 && sparseBooleanArray.get(i44)) {
                                    mk7Var4.g3(i44, 0, i72, false, null);
                                }
                                int i73 = mk7Var4.getUserConfig().N;
                                int i74 = mk7Var4.getUserConfig().O;
                                long j34 = mk7Var4.getUserConfig().P;
                                long j35 = mk7Var4.getUserConfig().Q;
                                long j36 = mk7Var4.getUserConfig().R;
                                long j37 = mk7Var4.getUserConfig().S;
                                if (!mk7Var4.c2 || i73 == -1) {
                                    mk7Var2 = mk7Var4;
                                    j22 = j21;
                                } else {
                                    mk7Var4.c2 = true;
                                    j22 = j21;
                                    v0e v0eVar = new v0e();
                                    v0eVar.exclude_pinned = true;
                                    v0eVar.limit = 100;
                                    v0eVar.offset_id = i73;
                                    v0eVar.offset_date = i74;
                                    if (z21.a) {
                                        StringBuilder m5 = mob.m(i73, "start migrate with id ", " date ");
                                        mk7Var3 = mk7Var4;
                                        m5.append(fj6.D0().y0().format(i74 * 1000));
                                        ug4.b(m5.toString());
                                    } else {
                                        mk7Var3 = mk7Var4;
                                    }
                                    if (i73 == 0) {
                                        v0eVar.offset_peer = new o8c();
                                    } else {
                                        if (j36 != j22) {
                                            m8cVar = new i8c();
                                            v0eVar.offset_peer = m8cVar;
                                            m8cVar.channel_id = j36;
                                        } else if (j34 != j22) {
                                            m8cVar = new q8c();
                                            v0eVar.offset_peer = m8cVar;
                                            m8cVar.user_id = j34;
                                        } else {
                                            m8cVar = new m8c();
                                            v0eVar.offset_peer = m8cVar;
                                            m8cVar.chat_id = j35;
                                        }
                                        m8cVar.access_hash = j37;
                                    }
                                    mk7Var2 = mk7Var3;
                                    mk7Var3.getConnectionsManager().sendRequest(v0eVar, new pf7(mk7Var2, i73, (byte) 2));
                                }
                                arrayList12 = arrayList10;
                                if (!arrayList12.isEmpty()) {
                                    mk7Var2.r4(arrayList12, j22);
                                }
                                if (!mk7Var2.b2 && !mk7Var2.getUserConfig().x) {
                                    mk7Var2.b2 = true;
                                    mk7Var2.getConnectionsManager().sendRequest(new u0e(), new re7(mk7Var2, (byte) 15));
                                }
                                if (yddVar6.dialogs == null) {
                                    for (int i75 = 0; i75 < yddVar6.dialogs.size(); i75++) {
                                        long j38 = yddVar6.dialogs.get(i75).id;
                                        if (mk7Var2.z2(j38) || mk7Var2.G2(j38)) {
                                            mk7Var2.m4.o(0, -j38, true);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j21 = j32;
                        mk7Var4.getNotificationCenter().k(ex7.r, new Object[0]);
                        if (!z17) {
                        }
                        int i732 = mk7Var4.getUserConfig().N;
                        int i742 = mk7Var4.getUserConfig().O;
                        long j342 = mk7Var4.getUserConfig().P;
                        long j352 = mk7Var4.getUserConfig().Q;
                        long j362 = mk7Var4.getUserConfig().R;
                        long j372 = mk7Var4.getUserConfig().S;
                        if (mk7Var4.c2) {
                        }
                        mk7Var2 = mk7Var4;
                        j22 = j21;
                        arrayList12 = arrayList10;
                        if (!arrayList12.isEmpty()) {
                        }
                        if (!mk7Var2.b2) {
                            mk7Var2.b2 = true;
                            mk7Var2.getConnectionsManager().sendRequest(new u0e(), new re7(mk7Var2, (byte) 15));
                        }
                        if (yddVar6.dialogs == null) {
                        }
                    }
                });
            }
        });
    }

    public final void Y4(long j, int i, ArrayList arrayList, int i2, Boolean bool, fa2 fa2Var, ea2 ea2Var) {
        d6e d6eVar = new d6e();
        d6eVar.peer = n1(-j);
        if (i == 2 || arrayList.isEmpty()) {
            d6eVar.available_reactions = new azb();
        } else if (i == 0) {
            d6eVar.available_reactions = new zyb();
        } else {
            bzb bzbVar = new bzb();
            d6eVar.available_reactions = bzbVar;
            bzbVar.reactions.addAll(arrayList);
        }
        if (bool != null) {
            d6eVar.flags |= 2;
            d6eVar.paid_enabled = bool.booleanValue();
        }
        d6eVar.flags |= 1;
        d6eVar.reactions_limit = i2;
        getConnectionsManager().sendRequest(d6eVar, new ut2(this, j, d6eVar, ea2Var, fa2Var, (byte) 1));
        dxb P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof exb) {
                P0.flags2 |= TLObject.FLAG_13;
            } else {
                P0.flags |= TLObject.FLAG_20;
            }
            P0.reactions_limit = i2;
            if (bool != null) {
                P0.paid_reactions_available = bool.booleanValue();
            }
            getMessagesStorage().U1(P0, false);
        }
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
        czd czdVar;
        boolean z4;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long B2;
        ctd ctdVar;
        boolean z6;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long B3;
        hzd hzdVar;
        boolean z7;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z8;
        long B4;
        lzd lzdVar;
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
            if (j5 == 0 || !gj3.y(j5)) {
                j4 = 0;
            } else {
                bxb O0 = O0(Long.valueOf(-j5));
                j4 = qe2.T(O0) ? O0.id : 0L;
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
                getMessagesStorage().U0(j5, arrayList, true, false, 1, 0);
                j5 = j;
                i4 = i2;
                c = 5;
            } else if (z10) {
                if (i == 5) {
                    jb9 f = jb9.f(this.currentAccount);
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
                            ib9 ib9Var = (ib9) arrayList5.get(i7);
                            c2 = c3;
                            if (ib9Var.h.contains(num2)) {
                                ib9Var.h.remove(num2);
                                if (ib9Var.a() <= 0) {
                                    arrayList5.remove(ib9Var);
                                }
                                ex7.f(f.a).k(ex7.H1, new Object[0]);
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
                getMessagesStorage().U0(j5, arrayList, true, false, 5, i4);
            } else {
                c = 5;
                if (z11) {
                    j5 = j;
                    i4 = i2;
                    getMessagesStorage().U0(j5, arrayList, true, false, 9, i4);
                } else {
                    if (j4 == 0) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            dc7 dc7Var = (dc7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                            if (dc7Var != null) {
                                dc7Var.Z = true;
                            }
                        }
                    } else {
                        w3(arrayList, j);
                    }
                    i4 = i2;
                    getMessagesStorage().U0(j, arrayList, true, z, 0, i4);
                    j5 = j;
                    j3 = j4;
                    getMessagesStorage().Y1(j5, j3, arrayList, null);
                    ex7 notificationCenter = getNotificationCenter();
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
                    notificationCenter.k(ex7.v, objArr);
                }
            }
            j3 = j4;
            ex7 notificationCenter2 = getNotificationCenter();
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
            notificationCenter2.k(ex7.v, objArr2);
        } else {
            i4 = i2;
            b = 3;
            j3 = tLMethod instanceof ctd ? ((ctd) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z9) {
            if (tLMethod instanceof lzd) {
                lzdVar = (lzd) tLMethod;
                B4 = j2;
                b2 = 1;
            } else {
                lzd lzdVar2 = new lzd();
                lzdVar2.id = arrayList3;
                lzdVar2.peer = n1(j5);
                try {
                    nativeByteBuffer9 = new NativeByteBuffer(lzdVar2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z7 = true;
                    nativeByteBuffer8 = null;
                }
                try {
                    nativeByteBuffer9.writeInt32(24);
                    nativeByteBuffer9.writeInt64(j5);
                    lzdVar2.serializeToStream(nativeByteBuffer9);
                    z8 = true;
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer8 = nativeByteBuffer9;
                    z7 = true;
                    ug4.g(e, z7);
                    nativeByteBuffer9 = nativeByteBuffer8;
                    z8 = z7;
                    B4 = getMessagesStorage().B(nativeByteBuffer9);
                    lzdVar = lzdVar2;
                    b2 = z8;
                    getConnectionsManager().sendRequest(lzdVar, new pe7(this, B4, b2));
                    return;
                }
                B4 = getMessagesStorage().B(nativeByteBuffer9);
                lzdVar = lzdVar2;
                b2 = z8;
            }
            getConnectionsManager().sendRequest(lzdVar, new pe7(this, B4, b2));
            return;
        }
        if (z10) {
            if (tLMethod instanceof hzd) {
                hzdVar = (hzd) tLMethod;
                B3 = j2;
            } else {
                hzd hzdVar2 = new hzd();
                hzdVar2.id = new ArrayList<>();
                hzdVar2.id = arrayList3;
                hzdVar2.shortcut_id = i4;
                try {
                    nativeByteBuffer7 = new NativeByteBuffer(hzdVar2.getObjectSize() + 16);
                    try {
                        nativeByteBuffer7.writeInt32(ex7.n1);
                        nativeByteBuffer7.writeInt64(j5);
                        nativeByteBuffer7.writeInt32(i4);
                        hzdVar2.serializeToStream(nativeByteBuffer7);
                    } catch (Exception e3) {
                        e = e3;
                        nativeByteBuffer6 = nativeByteBuffer7;
                        z6 = true;
                        ug4.g(e, z6);
                        nativeByteBuffer7 = nativeByteBuffer6;
                        B3 = getMessagesStorage().B(nativeByteBuffer7);
                        hzdVar = hzdVar2;
                        getConnectionsManager().sendRequest(hzdVar, new pe7(this, B3, (byte) 2));
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    z6 = true;
                    nativeByteBuffer6 = null;
                }
                B3 = getMessagesStorage().B(nativeByteBuffer7);
                hzdVar = hzdVar2;
            }
            getConnectionsManager().sendRequest(hzdVar, new pe7(this, B3, (byte) 2));
            return;
        }
        if (j3 != 0) {
            if (tLMethod != null) {
                ctdVar = (ctd) tLMethod;
                B2 = j2;
            } else {
                ctd ctdVar2 = new ctd();
                ctdVar2.id = arrayList3;
                ctdVar2.channel = j1(j3);
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(ctdVar2.getObjectSize() + 12);
                } catch (Exception e5) {
                    e = e5;
                    z4 = true;
                    nativeByteBuffer4 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(24);
                    nativeByteBuffer5.writeInt64(j5);
                    ctdVar2.serializeToStream(nativeByteBuffer5);
                } catch (Exception e6) {
                    e = e6;
                    nativeByteBuffer4 = nativeByteBuffer5;
                    z4 = true;
                    ug4.g(e, z4);
                    nativeByteBuffer5 = nativeByteBuffer4;
                    B2 = getMessagesStorage().B(nativeByteBuffer5);
                    ctdVar = ctdVar2;
                    getConnectionsManager().sendRequest(ctdVar, new if7(this, j3, B2, (byte) 0));
                    return;
                }
                B2 = getMessagesStorage().B(nativeByteBuffer5);
                ctdVar = ctdVar2;
            }
            getConnectionsManager().sendRequest(ctdVar, new if7(this, j3, B2, (byte) 0));
            return;
        }
        if (arrayList2 == null || encryptedChat == null || arrayList2.isEmpty()) {
            nativeByteBuffer = null;
        } else {
            nativeByteBuffer = null;
            getSecretChatHelper().t(encryptedChat, arrayList2, null);
        }
        if (tLMethod instanceof czd) {
            czdVar = (czd) tLMethod;
            B = j2;
        } else {
            czd czdVar2 = new czd();
            czdVar2.id = arrayList3;
            czdVar2.revoke = z;
            try {
                nativeByteBuffer3 = new NativeByteBuffer(czdVar2.getObjectSize() + 12);
                try {
                    nativeByteBuffer3.writeInt32(24);
                    nativeByteBuffer3.writeInt64(j5);
                    czdVar2.serializeToStream(nativeByteBuffer3);
                } catch (Exception e7) {
                    e = e7;
                    nativeByteBuffer2 = nativeByteBuffer3;
                    ug4.g(e, true);
                    nativeByteBuffer3 = nativeByteBuffer2;
                    B = getMessagesStorage().B(nativeByteBuffer3);
                    czdVar = czdVar2;
                    getConnectionsManager().sendRequest(czdVar, new pe7(this, B, b));
                }
            } catch (Exception e8) {
                e = e8;
                nativeByteBuffer2 = nativeByteBuffer;
            }
            B = getMessagesStorage().B(nativeByteBuffer3);
            czdVar = czdVar2;
        }
        getConnectionsManager().sendRequest(czdVar, new pe7(this, B, b));
    }

    public final void Z0() {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.r;
        cn7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.n;
        cn7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        a1(i, i2, messagesStorage3.s, false);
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
    
        if ((((((r7[r24] & 255) << 24) + ((r7[r54] & 255) << 16)) + ((r7[1] & 255) << 8)) + (r7[r18] & 255)) < 240) goto L265;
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
    /* JADX WARN: Type inference failed for: r10v12, types: [dc7] */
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
    public final void Z3(final ifd ifdVar, final int i, long j, final long j2, final int i2, final int i3, final int i4, final boolean z, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final boolean z2, final int i11, long j3, final int i12, final boolean z3, final int i13, final boolean z4, final boolean z6, final xqe xqeVar) {
        long j4;
        long j5;
        boolean z7;
        boolean z8;
        sp6 sp6Var;
        sp6 sp6Var2;
        int i14;
        int i15;
        xqe xqeVar2;
        mk7 mk7Var;
        sp6 sp6Var3;
        sp6 sp6Var4;
        long j6;
        int size;
        long j7;
        long j8;
        int i16;
        sp6 sp6Var5;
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
        sp6 sp6Var6;
        sp6 sp6Var7;
        long j9;
        final long j10;
        long s;
        ArrayList<TLRPC.Message> arrayList;
        mk7 mk7Var2 = this;
        ifd ifdVar2 = ifdVar;
        final long j11 = j;
        if (z21.a) {
            StringBuilder sb = new StringBuilder("processLoadedMessages size ");
            sb.append(ifdVar2.messages.size());
            sb.append(" in chat ");
            sb.append(j11);
            sb.append(" topic_id ");
            sb.append(j3);
            sb.append(" count ");
            j4 = 0;
            eu2.w(sb, i2, " max_id ", i3, " cache ");
            sb.append(z);
            sb.append(" guid ");
            sb.append(i5);
            sb.append(" load_type ");
            eu2.w(sb, i10, " last_message_id ", i7, " index ");
            eu2.w(sb, i12, " firstUnread ", i6, " unread_count ");
            eu2.w(sb, i8, " last_date ", i9, " queryFromServer ");
            sb.append(z3);
            sb.append(" isTopic ");
            sb.append(z6);
            sb.append(" mode ");
            h50.q(i11, sb);
        } else {
            j4 = 0;
        }
        wqe d = xqe.d(xqeVar, "processLoadedMessages");
        if (i11 == 0 && (arrayList = ifdVar2.messages) != null && !zt6.y("dialog_bar_replied", j11, mk7Var2.c4, false)) {
            int i20 = 0;
            while (true) {
                if (i20 >= arrayList.size()) {
                    break;
                }
                TLRPC.Message message = arrayList.get(i20);
                if (message != null && message.out && !(message instanceof TLRPC.TL_messageService) && message.peer_id != null && dc7.E0(message) == j11) {
                    mk7Var2.x3(j11);
                    break;
                }
                i20++;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (ifdVar2 instanceof jfd) {
            long j12 = -j11;
            if (i11 == 0 && j3 == j4) {
                LongSparseIntArray longSparseIntArray = mk7Var2.U0;
                if (longSparseIntArray.get(j12) == 0 && mk7Var2.getMessagesStorage().Q(j12) == 0) {
                    longSparseIntArray.put(j12, ifdVar2.pts);
                    if (mk7Var2.w0.h(j12) < 0 || mk7Var2.v0.indexOfKey(j12) >= 0) {
                        j5 = j3;
                        z7 = true;
                        mk7Var2.K0(j12);
                    } else {
                        z7 = true;
                        j5 = j3;
                        L0(j12, 2, 0L, null);
                        mk7Var2 = this;
                    }
                    z8 = z7;
                    if (!z) {
                        zt5.T(ifdVar2.messages);
                    }
                    boolean z12 = (i4 == 0 || i3 != 0) ? false : z7;
                    sp6Var = new sp6();
                    sp6Var2 = new sp6();
                    for (i14 = 0; i14 < ifdVar2.users.size(); i14++) {
                        k2d k2dVar = ifdVar2.users.get(i14);
                        u0(j11, k2dVar, ifdVar2.messages);
                        sp6Var.k(k2dVar.id, k2dVar);
                    }
                    for (i15 = 0; i15 < ifdVar2.chats.size(); i15++) {
                        bxb bxbVar = ifdVar2.chats.get(i15);
                        u0(j11, bxbVar, ifdVar2.messages);
                        sp6Var2.k(bxbVar.id, bxbVar);
                    }
                    sp6 sp6Var8 = mk7Var2.L1;
                    sp6 sp6Var9 = mk7Var2.K1;
                    sp6 sp6Var10 = mk7Var2.J1;
                    sp6 sp6Var11 = mk7Var2.I1;
                    sp6 sp6Var12 = mk7Var2.H1;
                    boolean z13 = z12;
                    boolean z14 = i11 == 1 ? !(i11 != 5 ? i11 != 9 ? i11 != 3 ? i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) sp6Var8.g(j11, 0L)).longValue() <= 60000 && !(z && z6)) : i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) sp6Var9.g(j5, 0L)).longValue() <= 60000 && !z) : SystemClock.elapsedRealtime() - ((Long) sp6Var10.g(j11, 0L)).longValue() <= 60000 : SystemClock.elapsedRealtime() - ((Long) sp6Var11.g(j5, 0L)).longValue() <= 60000) : SystemClock.elapsedRealtime() - ((Long) sp6Var12.g(j11, 0L)).longValue() > 60000;
                    if (gj3.B(j11) && z && z14) {
                        if (i11 == 1) {
                            sp6Var12.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 5) {
                            sp6Var11.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 9) {
                            sp6Var10.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 3) {
                            sp6Var9.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 0) {
                            sp6Var8.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i11 == 1) {
                            int size2 = ifdVar2.messages.size();
                            long j13 = 0;
                            for (int i21 = 0; i21 < size2; i21++) {
                                int i22 = ifdVar2.messages.get(i21).id;
                                if (i22 >= 0) {
                                    j13 = zz6.s(zz6.s(zz6.s(j13, i22), r6.edit_date), r6.date);
                                }
                            }
                            j10 = j13;
                            sp6Var7 = sp6Var;
                            j9 = 0;
                        } else if (i11 == 0 || i11 == 3) {
                            sp6Var7 = sp6Var;
                            j9 = 0;
                            int size3 = ifdVar2.messages.size();
                            long j14 = 0;
                            for (int i23 = 0; i23 < size3; i23++) {
                                TLRPC.Message message2 = ifdVar2.messages.get(i23);
                                if (message2.id >= 0) {
                                    long s2 = zz6.s(zz6.s(j14, Math.abs(gj3.n(message2.peer_id))), message2.id);
                                    if (message2.pinned) {
                                        s2 = zz6.s(s2, 1L);
                                    }
                                    int i24 = message2.date;
                                    if ((message2.flags & 32768) != 0) {
                                        i24 = message2.edit_date;
                                    }
                                    j14 = zz6.s(s2, i24);
                                }
                            }
                            j10 = j14;
                        } else if (i11 == 5) {
                            int size4 = ifdVar2.messages.size();
                            int i25 = 0;
                            long j15 = 0;
                            while (i25 < size4) {
                                TLRPC.Message message3 = ifdVar2.messages.get(i25);
                                int i26 = message3.id;
                                sp6 sp6Var13 = sp6Var;
                                if (i26 < 0) {
                                    s = j15;
                                } else {
                                    long s3 = zz6.s(j15, i26);
                                    s = (message3.flags & 32768) != 0 ? zz6.s(s3, message3.edit_date) : zz6.s(s3, 0L);
                                }
                                i25++;
                                j15 = s;
                                sp6Var = sp6Var13;
                            }
                            sp6Var7 = sp6Var;
                            j9 = 0;
                            j10 = j15;
                        } else {
                            sp6Var7 = sp6Var;
                            j9 = 0;
                            j10 = 0;
                        }
                        sp6Var4 = sp6Var2;
                        j6 = j9;
                        sp6Var3 = sp6Var7;
                        final long j16 = j5;
                        Runnable runnable = new Runnable() { // from class: mh7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i27 = i10;
                                boolean z15 = z3;
                                int i28 = i6;
                                mk7.this.k3(j11, j2, false, i2, (i27 == 2 && z15) ? i28 : i3, i4, false, 0, i5, i27, i7, i11, j16, i12, i28, i8, i9, z15, i13, true, z4, z6, xqeVar, j10);
                            }
                        };
                        mk7Var = this;
                        j11 = j11;
                        xqeVar2 = xqeVar;
                        nm.h3(runnable);
                        ifdVar2 = ifdVar;
                        if (ifdVar2.messages.isEmpty()) {
                            return;
                        }
                    } else {
                        xqeVar2 = xqeVar;
                        mk7Var = mk7Var2;
                        sp6Var3 = sp6Var;
                        sp6Var4 = sp6Var2;
                        j6 = 0;
                    }
                    size = ifdVar2.messages.size();
                    if (z) {
                        Long valueOf = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap = mk7Var.U;
                        Integer num2 = (Integer) concurrentHashMap.get(valueOf);
                        if (num2 == null) {
                            z10 = false;
                            num2 = Integer.valueOf(mk7Var.getMessagesStorage().W(j11, false));
                            concurrentHashMap.put(Long.valueOf(j11), num2);
                        } else {
                            z10 = false;
                        }
                        Long valueOf2 = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap2 = mk7Var.V;
                        Integer num3 = (Integer) concurrentHashMap2.get(valueOf2);
                        if (num3 == null) {
                            z11 = true;
                            num3 = Integer.valueOf(mk7Var.getMessagesStorage().W(j11, true));
                            concurrentHashMap2.put(Long.valueOf(j11), num3);
                        } else {
                            z11 = true;
                        }
                        for (?? r5 = z10; r5 < size; r5++) {
                            TLRPC.Message message4 = ifdVar2.messages.get(r5);
                            if (i11 == 0) {
                                aec aecVar = message4.action;
                                num = num2;
                                if (aecVar instanceof oec) {
                                    sp6Var6 = sp6Var3;
                                    k2d k2dVar2 = (k2d) sp6Var6.f(aecVar.user_id);
                                    if (k2dVar2 != null && k2dVar2.bot) {
                                        message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                        message4.flags |= 64;
                                    }
                                } else {
                                    sp6Var6 = sp6Var3;
                                }
                                aec aecVar2 = message4.action;
                                if ((aecVar2 instanceof wec) || (aecVar2 instanceof gec)) {
                                    message4.unread = z10;
                                    message4.media_unread = z10;
                                } else if (j3 == j6) {
                                    message4.unread = (message4.out ? num3 : num).intValue() < message4.id ? z11 : z10;
                                } else {
                                    message4.unread = z11;
                                }
                            } else {
                                num = num2;
                                sp6Var6 = sp6Var3;
                            }
                            num2 = num;
                            sp6Var3 = sp6Var6;
                        }
                        sp6 sp6Var14 = sp6Var3;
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
                                sp6Var5 = sp6Var14;
                                i16 = i11;
                                b = 2;
                                z9 = z10;
                                if (i16 == i17) {
                                    n3a J1 = mk7Var.J1();
                                    boolean p = J1.p(ifdVar2.messages);
                                    if (ifdVar2 instanceof mfd) {
                                        if (!J1.q(ifdVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    } else if (ifdVar2 instanceof kfd) {
                                        if (!J1.q(ifdVar2.messages.size(), j7, z9)) {
                                        }
                                        p = true;
                                    } else if (ifdVar2 instanceof jfd) {
                                        if (!J1.q(ifdVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    }
                                    if (p) {
                                        nm.h3(new j3a(J1, b));
                                    }
                                }
                            }
                        }
                        sp6Var5 = sp6Var14;
                        ifd ifdVar3 = ifdVar2;
                        z9 = z10;
                        long j17 = j11;
                        b = 2;
                        i17 = i19;
                        mk7Var.getMessagesStorage().n1(i10, i3, i11, j17, j3, ifdVar3, z8);
                        ifdVar2 = ifdVar3;
                        j7 = j3;
                        i16 = i11;
                        j8 = j17;
                        if (i16 == i17) {
                        }
                    } else {
                        j7 = j3;
                        j8 = j11;
                        i16 = i11;
                        sp6Var5 = sp6Var3;
                        b = 2;
                        i17 = 3;
                        z9 = false;
                    }
                    if (z4 && gj3.B(j8)) {
                        final ifd ifdVar4 = ifdVar2;
                        final mk7 mk7Var3 = mk7Var;
                        nm.h3(new Runnable() { // from class: nh7
                            @Override // java.lang.Runnable
                            public final void run() {
                                mk7.this.getNotificationCenter().k(ex7.G, Integer.valueOf(i5), Integer.valueOf(ifdVar4.messages.size()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i7));
                            }
                        });
                        return;
                    }
                    final mk7 mk7Var4 = mk7Var;
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    r10 = z9;
                    while (true) {
                        i18 = z9;
                        if (r10 < size) {
                            break;
                        }
                        TLRPC.Message message5 = ifdVar2.messages.get(r10);
                        message5.dialog_id = j8;
                        byte b2 = b;
                        dc7 dc7Var = new dc7(mk7Var4.currentAccount, message5, null, null, null, sp6Var5, sp6Var4, true, false, 0L, false, false, i16 == i17 ? 1 : i18, 0);
                        int i27 = i17;
                        dc7Var.r1 = i16 != 1 ? i18 : 1;
                        arrayList2.add(dc7Var);
                        if (z) {
                            if (message5.legacy && message5.layer < 240) {
                                arrayList3.add(Integer.valueOf(message5.id));
                            } else if ((dc7.s1(message5) instanceof TLRPC.TL_messageMediaUnsupported) && dc7.s1(message5).bytes != null) {
                                if (dc7.s1(message5).bytes.length != 0 && (dc7.s1(message5).bytes.length != 1 || dc7.s1(message5).bytes[i18] >= 240)) {
                                    if (dc7.s1(message5).bytes.length == 4) {
                                        byte[] bArr = dc7.s1(message5).bytes;
                                        Pattern pattern = Utilities.a;
                                    }
                                }
                                if (!dc7.q3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                            if (dc7.s1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (!(dc7.s1(message5).webpage instanceof j5d) || dc7.s1(message5).webpage.date > mk7Var4.getConnectionsManager().getCurrentTime()) {
                                    if (dc7.s1(message5).webpage instanceof TLRPC.TL_webPageUrlPending) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(dc7.s1(message5).webpage.url);
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                            hashMap.put(dc7.s1(message5).webpage.url, arrayList4);
                                        }
                                        arrayList4.add(dc7Var);
                                    }
                                } else if (!dc7.q3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                        }
                        ifdVar2 = ifdVar;
                        b = b2;
                        z9 = i18;
                        i17 = i27;
                        r10++;
                    }
                    mk7Var4.getFileLoader().m(arrayList2);
                    if (apa.o() == b) {
                        for (int i28 = i18; i28 < arrayList2.size(); i28++) {
                            ((dc7) arrayList2.get(i28)).R();
                        }
                    }
                    if (z21.a) {
                        ug4.b("process time=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " count=" + arrayList2.size() + " for dialog  " + j8);
                    }
                    if (i16 != 9) {
                        Collections.sort(arrayList2, new wf6((byte) 21));
                        if (!arrayList2.isEmpty()) {
                            ((dc7) h50.g(1, arrayList2)).k.welcomeTemplateFirst = true;
                            mk7Var4.M2.k(j8, arrayList2);
                        }
                    } else if (i16 == 1) {
                        Collections.sort(arrayList2, new wf6((byte) 22));
                    } else if (i16 == 5) {
                        Collections.sort(arrayList2, new wf6((byte) 23));
                        int i29 = i18;
                        while (i29 < arrayList2.size()) {
                            ?? r102 = (dc7) arrayList2.get(i29);
                            if (r102.r4()) {
                                int i30 = r102.k.reply_to.reply_to_msg_id;
                                int i31 = i18;
                                while (true) {
                                    if (i31 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (i29 == i31 || arrayList2.get(i31) == r102 || ((dc7) arrayList2.get(i31)).j1() != i30) {
                                        i31++;
                                        i18 = i18;
                                    } else {
                                        r102.C = (dc7) arrayList2.get(i31);
                                        r102.m();
                                        aec aecVar3 = r102.k.action;
                                        if (aecVar3 instanceof hgc) {
                                            r102.r0(null, null);
                                        } else if (aecVar3 instanceof cfc) {
                                            r102.n0(null);
                                        } else {
                                            r15 = i18;
                                            if (aecVar3 instanceof cgc) {
                                                r102.q0(null, r15);
                                            } else if (aecVar3 instanceof dgc) {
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
                    xqe.a(d);
                    final wqe d2 = xqe.d(xqeVar2, "processLoadedMessages: runOnUIThread");
                    final long j18 = j8;
                    final long j19 = j7;
                    final xqe xqeVar3 = xqeVar2;
                    nm.h3(new Runnable() { // from class: oh7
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
                            final mk7 mk7Var5;
                            long j20;
                            long j21;
                            HashMap hashMap2;
                            y1e y1eVar;
                            xqe.a(d2);
                            xqe xqeVar4 = xqeVar3;
                            wqe d3 = xqe.d(xqeVar4, "processLoadedMessages: post runOnUIThread");
                            ifd ifdVar5 = ifdVar;
                            ArrayList<k2d> arrayList5 = ifdVar5.users;
                            mk7 mk7Var6 = mk7.this;
                            final boolean z15 = z;
                            mk7Var6.o4(arrayList5, z15);
                            mk7Var6.h4(ifdVar5.chats, z15);
                            ArrayList<TLRPC.Document> arrayList6 = ifdVar5.animatedEmoji;
                            final boolean z16 = z4;
                            if (arrayList6 != null && z16) {
                                cn.g(mk7Var6.currentAccount).d(ifdVar5.animatedEmoji);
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
                                    while (i39 < ifdVar5.messages.size()) {
                                        TLRPC.Message message6 = ifdVar5.messages.get(i39);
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
                                ex7 notificationCenter = mk7Var6.getNotificationCenter();
                                Long valueOf3 = Long.valueOf(j22);
                                Integer valueOf4 = Integer.valueOf(arrayList7.size());
                                i35 = 1;
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf3;
                                objArr[1] = valueOf4;
                                objArr[c2] = Boolean.FALSE;
                                notificationCenter.k(ex7.t1, objArr);
                            } else {
                                i35 = 1;
                            }
                            boolean B = gj3.B(j22);
                            final int i41 = i5;
                            final boolean z18 = z2;
                            final int i42 = i7;
                            final int i43 = i8;
                            final int i44 = i9;
                            final int i45 = i12;
                            final int i46 = i3;
                            final int i47 = i13;
                            if (B || i36 == 5) {
                                mk7Var5 = mk7Var6;
                                j20 = j22;
                                ex7 notificationCenter2 = mk7Var5.getNotificationCenter();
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
                                notificationCenter2.k(ex7.C, objArr2);
                            } else {
                                final wqe d4 = xqe.d(xqeVar4, "loadReplyMessagesForMessages");
                                zz6 mediaDataController = mk7Var6.getMediaDataController();
                                final int i48 = i;
                                final long j23 = j19;
                                final boolean z19 = z6;
                                mk7Var5 = mk7Var6;
                                Runnable runnable2 = new Runnable() { // from class: fi7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        xqe.a(d4);
                                        mk7 mk7Var7 = mk7.this;
                                        boolean z20 = z16;
                                        int i49 = i41;
                                        boolean z21 = z15;
                                        boolean z22 = z18;
                                        int i50 = i42;
                                        if (!z20) {
                                            mk7Var7.getNotificationCenter().k(ex7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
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
                                        ui7 ui7Var = new ui7(mk7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                                        if (!z21 && i59 == 0) {
                                            final long j25 = j23;
                                            if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                                final cn7 messagesStorage = mk7Var7.getMessagesStorage();
                                                final xi7 xi7Var = new xi7(mk7Var7, arrayList8, ui7Var, (byte) 0);
                                                final long e = messagesStorage.getUserConfig().e();
                                                messagesStorage.a.b(new Runnable() { // from class: hm7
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
                                                        cn7 cn7Var = cn7.this;
                                                        long j26 = j25;
                                                        kfd kfdVar = new kfd();
                                                        try {
                                                            arrayList9 = new ArrayList();
                                                            arrayList10 = new ArrayList();
                                                            SQLiteDatabase sQLiteDatabase = cn7Var.b;
                                                            long j27 = j24;
                                                            if (j26 != 0) {
                                                                try {
                                                                    Locale locale = Locale.US;
                                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    sQLiteCursor2 = null;
                                                                    try {
                                                                        kfdVar.messages.clear();
                                                                        cn7Var.p(e, true);
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        xi7Var.a(kfdVar);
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
                                                                            dc7.c6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                            TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                            TLdeserialize.dialog_id = j27;
                                                                            if (TLdeserialize.ttl == 0) {
                                                                                TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                            }
                                                                            kfdVar.messages.add(TLdeserialize);
                                                                            cn7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                                        }
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    kfdVar.messages.clear();
                                                                    cn7Var.p(e, true);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    xi7Var.a(kfdVar);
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
                                                                cn7Var.o0(arrayList9, kfdVar.users, false);
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                cn7Var.T(TextUtils.join(",", arrayList10), kfdVar.chats);
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            kfdVar.messages.clear();
                                                            cn7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            xi7Var.a(kfdVar);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                        xi7Var.a(kfdVar);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        ui7Var.run();
                                    }
                                };
                                j20 = j22;
                                mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, xqeVar4);
                            }
                            ArrayList arrayList8 = arrayList3;
                            if (!arrayList8.isEmpty()) {
                                sp6 sp6Var15 = mk7Var5.M1;
                                if (!arrayList8.isEmpty()) {
                                    int i49 = i35;
                                    final boolean z20 = i36 == i49 ? i49 : 0;
                                    final ArrayList arrayList9 = new ArrayList();
                                    bxb O0 = gj3.y(j20) ? mk7Var5.O0(Long.valueOf(-j20)) : null;
                                    ArrayList arrayList10 = (ArrayList) sp6Var15.f(j20);
                                    for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                                        Integer num4 = (Integer) arrayList8.get(i50);
                                        if (arrayList10 == null || !arrayList10.contains(num4)) {
                                            arrayList9.add(num4);
                                        }
                                    }
                                    if (!arrayList9.isEmpty()) {
                                        if (arrayList10 == null) {
                                            arrayList10 = zt6.s(sp6Var15, j20);
                                        }
                                        arrayList10.addAll(arrayList9);
                                        if (qe2.T(O0)) {
                                            std stdVar = new std();
                                            stdVar.channel = mk7.k1(O0);
                                            stdVar.id = mk7.m1(arrayList9);
                                            y1eVar = stdVar;
                                        } else {
                                            y1e y1eVar2 = new y1e();
                                            y1eVar2.id = mk7.m1(arrayList9);
                                            y1eVar = y1eVar2;
                                        }
                                        ConnectionsManager connectionsManager = mk7Var5.getConnectionsManager();
                                        final long j24 = j20;
                                        final mk7 mk7Var7 = mk7Var5;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: vi7
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                mk7 mk7Var8 = mk7.this;
                                                ConcurrentHashMap concurrentHashMap3 = mk7Var8.V;
                                                ConcurrentHashMap concurrentHashMap4 = mk7Var8.U;
                                                if (tL_error != null) {
                                                    return;
                                                }
                                                ifd ifdVar6 = (ifd) tLObject;
                                                sp6 sp6Var16 = new sp6();
                                                for (int i51 = 0; i51 < ifdVar6.users.size(); i51++) {
                                                    k2d k2dVar3 = ifdVar6.users.get(i51);
                                                    sp6Var16.k(k2dVar3.id, k2dVar3);
                                                }
                                                sp6 sp6Var17 = new sp6();
                                                for (int i52 = 0; i52 < ifdVar6.chats.size(); i52++) {
                                                    bxb bxbVar2 = ifdVar6.chats.get(i52);
                                                    sp6Var17.k(bxbVar2.id, bxbVar2);
                                                }
                                                long j25 = j24;
                                                Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                                if (num5 == null) {
                                                    num5 = Integer.valueOf(mk7Var8.getMessagesStorage().W(j25, false));
                                                    concurrentHashMap4.put(Long.valueOf(j25), num5);
                                                }
                                                Integer num6 = num5;
                                                Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                                boolean z21 = true;
                                                if (num7 == null) {
                                                    num7 = Integer.valueOf(mk7Var8.getMessagesStorage().W(j25, true));
                                                    concurrentHashMap3.put(Long.valueOf(j25), num7);
                                                }
                                                Integer num8 = num7;
                                                ArrayList arrayList11 = new ArrayList();
                                                int i53 = 0;
                                                while (true) {
                                                    int size5 = ifdVar6.messages.size();
                                                    ArrayList<TLRPC.Message> arrayList12 = ifdVar6.messages;
                                                    if (i53 >= size5) {
                                                        zt5.T(arrayList12);
                                                        mk7Var8.getMessagesStorage().n1(-1, 0, i36, j25, 0L, ifdVar6, false);
                                                        nm.h3(new qh7((Object) mk7Var8, j25, (Object) arrayList9, (Object) arrayList11, (byte) 17));
                                                        return;
                                                    }
                                                    TLRPC.Message message7 = arrayList12.get(i53);
                                                    message7.dialog_id = j25;
                                                    if (!z20) {
                                                        message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                                    }
                                                    ArrayList arrayList13 = arrayList11;
                                                    arrayList13.add(new dc7(mk7Var8.currentAccount, message7, sp6Var16, sp6Var17, true, true));
                                                    i53++;
                                                    arrayList11 = arrayList13;
                                                    z21 = true;
                                                }
                                            }
                                        };
                                        j21 = j24;
                                        i36 = i36;
                                        connectionsManager.sendRequest(y1eVar, requestDelegate);
                                        hashMap2 = hashMap;
                                        if (!hashMap2.isEmpty()) {
                                            mk7Var5.t4(j21, hashMap2, i36);
                                        }
                                        xqe.a(d3);
                                        xqe.b(xqeVar4);
                                    }
                                }
                            }
                            j21 = j20;
                            hashMap2 = hashMap;
                            if (!hashMap2.isEmpty()) {
                            }
                            xqe.a(d3);
                            xqe.b(xqeVar4);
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
        sp6Var = new sp6();
        sp6Var2 = new sp6();
        while (i14 < ifdVar2.users.size()) {
        }
        while (i15 < ifdVar2.chats.size()) {
        }
        sp6 sp6Var82 = mk7Var2.L1;
        sp6 sp6Var92 = mk7Var2.K1;
        sp6 sp6Var102 = mk7Var2.J1;
        sp6 sp6Var112 = mk7Var2.I1;
        sp6 sp6Var122 = mk7Var2.H1;
        boolean z132 = z12;
        if (i11 == 1) {
        }
        if (gj3.B(j11)) {
        }
        xqeVar2 = xqeVar;
        mk7Var = mk7Var2;
        sp6Var3 = sp6Var;
        sp6Var4 = sp6Var2;
        j6 = 0;
        size = ifdVar2.messages.size();
        if (z) {
        }
        if (z4) {
        }
        final mk7 mk7Var42 = mk7Var;
        final ArrayList arrayList22 = new ArrayList();
        final ArrayList arrayList32 = new ArrayList();
        final HashMap hashMap2 = new HashMap();
        r10 = z9;
        while (true) {
            i18 = z9;
            if (r10 < size) {
            }
            ifdVar2 = ifdVar;
            b = b2;
            z9 = i18;
            i17 = i27;
            r10++;
        }
        mk7Var42.getFileLoader().m(arrayList22);
        if (apa.o() == b) {
        }
        if (z21.a) {
        }
        if (i16 != 9) {
        }
        xqe.a(d);
        final wqe d22 = xqe.d(xqeVar2, "processLoadedMessages: runOnUIThread");
        final long j182 = j8;
        final long j192 = j7;
        final xqe xqeVar32 = xqeVar2;
        nm.h3(new Runnable() { // from class: oh7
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
                final mk7 mk7Var5;
                long j20;
                long j21;
                HashMap hashMap22;
                y1e y1eVar;
                xqe.a(d22);
                xqe xqeVar4 = xqeVar32;
                wqe d3 = xqe.d(xqeVar4, "processLoadedMessages: post runOnUIThread");
                ifd ifdVar5 = ifdVar;
                ArrayList<k2d> arrayList5 = ifdVar5.users;
                mk7 mk7Var6 = mk7.this;
                final boolean z15 = z;
                mk7Var6.o4(arrayList5, z15);
                mk7Var6.h4(ifdVar5.chats, z15);
                ArrayList<TLRPC.Document> arrayList6 = ifdVar5.animatedEmoji;
                final boolean z16 = z4;
                if (arrayList6 != null && z16) {
                    cn.g(mk7Var6.currentAccount).d(ifdVar5.animatedEmoji);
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
                        while (i39 < ifdVar5.messages.size()) {
                            TLRPC.Message message6 = ifdVar5.messages.get(i39);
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
                    ex7 notificationCenter = mk7Var6.getNotificationCenter();
                    Long valueOf3 = Long.valueOf(j22);
                    Integer valueOf4 = Integer.valueOf(arrayList7.size());
                    i35 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf3;
                    objArr[1] = valueOf4;
                    objArr[c2] = Boolean.FALSE;
                    notificationCenter.k(ex7.t1, objArr);
                } else {
                    i35 = 1;
                }
                boolean B = gj3.B(j22);
                final int i41 = i5;
                final boolean z18 = z2;
                final int i42 = i7;
                final int i43 = i8;
                final int i44 = i9;
                final int i45 = i12;
                final int i46 = i3;
                final int i47 = i13;
                if (B || i36 == 5) {
                    mk7Var5 = mk7Var6;
                    j20 = j22;
                    ex7 notificationCenter2 = mk7Var5.getNotificationCenter();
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
                    notificationCenter2.k(ex7.C, objArr2);
                } else {
                    final wqe d4 = xqe.d(xqeVar4, "loadReplyMessagesForMessages");
                    zz6 mediaDataController = mk7Var6.getMediaDataController();
                    final int i48 = i;
                    final long j23 = j192;
                    final boolean z19 = z6;
                    mk7Var5 = mk7Var6;
                    Runnable runnable2 = new Runnable() { // from class: fi7
                        @Override // java.lang.Runnable
                        public final void run() {
                            xqe.a(d4);
                            mk7 mk7Var7 = mk7.this;
                            boolean z20 = z16;
                            int i49 = i41;
                            boolean z21 = z15;
                            boolean z22 = z18;
                            int i50 = i42;
                            if (!z20) {
                                mk7Var7.getNotificationCenter().k(ex7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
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
                            ui7 ui7Var = new ui7(mk7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                            if (!z21 && i59 == 0) {
                                final long j25 = j23;
                                if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                    final cn7 messagesStorage = mk7Var7.getMessagesStorage();
                                    final xi7 xi7Var = new xi7(mk7Var7, arrayList8, ui7Var, (byte) 0);
                                    final long e = messagesStorage.getUserConfig().e();
                                    messagesStorage.a.b(new Runnable() { // from class: hm7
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
                                            cn7 cn7Var = cn7.this;
                                            long j26 = j25;
                                            kfd kfdVar = new kfd();
                                            try {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                                                long j27 = j24;
                                                if (j26 != 0) {
                                                    try {
                                                        Locale locale = Locale.US;
                                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        sQLiteCursor2 = null;
                                                        try {
                                                            kfdVar.messages.clear();
                                                            cn7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            xi7Var.a(kfdVar);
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
                                                                dc7.c6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                TLdeserialize.dialog_id = j27;
                                                                if (TLdeserialize.ttl == 0) {
                                                                    TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                }
                                                                kfdVar.messages.add(TLdeserialize);
                                                                cn7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        kfdVar.messages.clear();
                                                        cn7Var.p(e, true);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        xi7Var.a(kfdVar);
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
                                                    cn7Var.o0(arrayList9, kfdVar.users, false);
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    cn7Var.T(TextUtils.join(",", arrayList10), kfdVar.chats);
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                kfdVar.messages.clear();
                                                cn7Var.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                xi7Var.a(kfdVar);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                if (sQLiteCursor2 != null) {
                                                }
                                                throw th;
                                            }
                                            xi7Var.a(kfdVar);
                                        }
                                    });
                                    return;
                                }
                            }
                            ui7Var.run();
                        }
                    };
                    j20 = j22;
                    mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, xqeVar4);
                }
                ArrayList arrayList8 = arrayList32;
                if (!arrayList8.isEmpty()) {
                    sp6 sp6Var15 = mk7Var5.M1;
                    if (!arrayList8.isEmpty()) {
                        int i49 = i35;
                        final boolean z20 = i36 == i49 ? i49 : 0;
                        final ArrayList arrayList9 = new ArrayList();
                        bxb O0 = gj3.y(j20) ? mk7Var5.O0(Long.valueOf(-j20)) : null;
                        ArrayList arrayList10 = (ArrayList) sp6Var15.f(j20);
                        for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                            Integer num4 = (Integer) arrayList8.get(i50);
                            if (arrayList10 == null || !arrayList10.contains(num4)) {
                                arrayList9.add(num4);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList10 == null) {
                                arrayList10 = zt6.s(sp6Var15, j20);
                            }
                            arrayList10.addAll(arrayList9);
                            if (qe2.T(O0)) {
                                std stdVar = new std();
                                stdVar.channel = mk7.k1(O0);
                                stdVar.id = mk7.m1(arrayList9);
                                y1eVar = stdVar;
                            } else {
                                y1e y1eVar2 = new y1e();
                                y1eVar2.id = mk7.m1(arrayList9);
                                y1eVar = y1eVar2;
                            }
                            ConnectionsManager connectionsManager = mk7Var5.getConnectionsManager();
                            final long j24 = j20;
                            final mk7 mk7Var7 = mk7Var5;
                            RequestDelegate requestDelegate = new RequestDelegate() { // from class: vi7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    mk7 mk7Var8 = mk7.this;
                                    ConcurrentHashMap concurrentHashMap3 = mk7Var8.V;
                                    ConcurrentHashMap concurrentHashMap4 = mk7Var8.U;
                                    if (tL_error != null) {
                                        return;
                                    }
                                    ifd ifdVar6 = (ifd) tLObject;
                                    sp6 sp6Var16 = new sp6();
                                    for (int i51 = 0; i51 < ifdVar6.users.size(); i51++) {
                                        k2d k2dVar3 = ifdVar6.users.get(i51);
                                        sp6Var16.k(k2dVar3.id, k2dVar3);
                                    }
                                    sp6 sp6Var17 = new sp6();
                                    for (int i52 = 0; i52 < ifdVar6.chats.size(); i52++) {
                                        bxb bxbVar2 = ifdVar6.chats.get(i52);
                                        sp6Var17.k(bxbVar2.id, bxbVar2);
                                    }
                                    long j25 = j24;
                                    Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                    if (num5 == null) {
                                        num5 = Integer.valueOf(mk7Var8.getMessagesStorage().W(j25, false));
                                        concurrentHashMap4.put(Long.valueOf(j25), num5);
                                    }
                                    Integer num6 = num5;
                                    Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                    boolean z21 = true;
                                    if (num7 == null) {
                                        num7 = Integer.valueOf(mk7Var8.getMessagesStorage().W(j25, true));
                                        concurrentHashMap3.put(Long.valueOf(j25), num7);
                                    }
                                    Integer num8 = num7;
                                    ArrayList arrayList11 = new ArrayList();
                                    int i53 = 0;
                                    while (true) {
                                        int size5 = ifdVar6.messages.size();
                                        ArrayList<TLRPC.Message> arrayList12 = ifdVar6.messages;
                                        if (i53 >= size5) {
                                            zt5.T(arrayList12);
                                            mk7Var8.getMessagesStorage().n1(-1, 0, i36, j25, 0L, ifdVar6, false);
                                            nm.h3(new qh7((Object) mk7Var8, j25, (Object) arrayList9, (Object) arrayList11, (byte) 17));
                                            return;
                                        }
                                        TLRPC.Message message7 = arrayList12.get(i53);
                                        message7.dialog_id = j25;
                                        if (!z20) {
                                            message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                        }
                                        ArrayList arrayList13 = arrayList11;
                                        arrayList13.add(new dc7(mk7Var8.currentAccount, message7, sp6Var16, sp6Var17, true, true));
                                        i53++;
                                        arrayList11 = arrayList13;
                                        z21 = true;
                                    }
                                }
                            };
                            j21 = j24;
                            i36 = i36;
                            connectionsManager.sendRequest(y1eVar, requestDelegate);
                            hashMap22 = hashMap2;
                            if (!hashMap22.isEmpty()) {
                                mk7Var5.t4(j21, hashMap22, i36);
                            }
                            xqe.a(d3);
                            xqe.b(xqeVar4);
                        }
                    }
                }
                j21 = j20;
                hashMap22 = hashMap2;
                if (!hashMap22.isEmpty()) {
                }
                xqe.a(d3);
                xqe.b(xqeVar4);
            }
        });
    }

    public final void Z4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        qzd qzdVar = new qzd();
        qzdVar.peer = n1(-j);
        qzdVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(qzdVar, new lc((byte) 0), new mi7(this, j, eVar, qzdVar, z));
    }

    public final void a(long j, boolean z) {
        g0c g0cVar = (g0c) this.W.f(j);
        if (g0cVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, g0cVar);
        } else {
            this.z0.k(j, g0cVar);
            this.y.remove(g0cVar);
            m5(null);
        }
        getNotificationCenter().k(ex7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new df7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (yua.n(this.currentAccount).a) {
            return;
        }
        p4(apa.e, apa.f);
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        if (messagesStorage.r == 0) {
            f3();
            return;
        }
        if (z || !this.d2) {
            byte b = 1;
            this.d2 = true;
            cee ceeVar = new cee();
            ceeVar.pts = i;
            ceeVar.date = i2;
            ceeVar.qts = i3;
            if (this.e2) {
                ceeVar.flags |= 1;
                if (a.n()) {
                    ceeVar.pts_total_limit = 5000;
                } else {
                    ceeVar.pts_total_limit = 1000;
                }
                this.e2 = false;
            }
            if (ceeVar.date == 0) {
                ceeVar.date = getConnectionsManager().getCurrentTime();
            }
            if (z21.a) {
                StringBuilder p = eu2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                ug4.b(p.toString());
                ug4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(ceeVar, new jv6(this, i2, i3, b));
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

    /* JADX WARN: Code restructure failed: missing block: B:306:0x06a0, code lost:
    
        if (r5 == r15) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x06a4, code lost:
    
        if (r3 == r8) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0820, code lost:
    
        if (r3.id != r2.id) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x0c7b, code lost:
    
        if (r0.getCallState() == 0) goto L554;
     */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x16fb  */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x1851  */
    /* JADX WARN: Removed duplicated region for block: B:1098:0x18cb  */
    /* JADX WARN: Removed duplicated region for block: B:1112:0x192a  */
    /* JADX WARN: Removed duplicated region for block: B:1114:0x193a  */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x193e  */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x1944  */
    /* JADX WARN: Removed duplicated region for block: B:1128:0x1980  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1993  */
    /* JADX WARN: Removed duplicated region for block: B:1134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x1937  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0d63  */
    /* JADX WARN: Removed duplicated region for block: B:999:0x16df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, sp6 sp6Var, int i2, LongSparseIntArray longSparseIntArray, sp6 sp6Var2, sp6 sp6Var3, ArrayList arrayList5, sp6 sp6Var4, sp6 sp6Var5, u74 u74Var, sp6 sp6Var6, boolean z, ArrayList arrayList6, ArrayList arrayList7, sp6 sp6Var7, sp6 sp6Var8, sp6 sp6Var9, ArrayList arrayList8) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        sp6 sp6Var10;
        boolean z3;
        sp6 sp6Var11;
        int i9;
        int i10;
        int i11;
        dc7 dc7Var;
        int i12;
        boolean z4;
        sp6 sp6Var12;
        int i13;
        int i14;
        long j;
        char c;
        boolean z6;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        ArrayList arrayList11;
        int i26;
        int i27;
        int i28;
        int i29;
        ConferenceCall conferenceCall;
        char c2;
        dxb P0;
        l2d l2dVar;
        vtb vtbVar;
        long j2;
        int i30;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        dxb P02;
        y6c y6cVar;
        int i31;
        oe2 i1;
        SharedPreferences.Editor editor;
        long j4;
        long j5;
        Boolean bool;
        Boolean bool2;
        k2d k2dVar;
        TLRPC.UserProfilePhoto userProfilePhoto;
        boolean z10;
        int i32;
        long j6;
        String str;
        ArrayList<a4d> arrayList12;
        int i33;
        mk7 mk7Var = this;
        ArrayList arrayList13 = arrayList;
        ArrayList arrayList14 = arrayList2;
        int i34 = ex7.z;
        int i35 = ex7.y;
        int i36 = ex7.l0;
        int i37 = ex7.o0;
        int i38 = ex7.G0;
        if (arrayList13 != null) {
            ArrayList arrayList15 = new ArrayList();
            ArrayList arrayList16 = new ArrayList();
            int size = arrayList13.size();
            int i39 = i;
            int i40 = 0;
            SharedPreferences.Editor editor2 = null;
            int i41 = 0;
            z2 = false;
            while (i40 < size) {
                rvc rvcVar = (rvc) arrayList13.get(i40);
                int i42 = i34;
                if (rvcVar instanceof nyc) {
                    i15 = i35;
                    i16 = i36;
                    mk7Var.getMessagesStorage().a.b(new y57(mk7Var, (nyc) rvcVar, (byte) 7));
                } else {
                    i15 = i35;
                    i16 = i36;
                    int i43 = 5;
                    if (rvcVar instanceof uzc) {
                        uzc uzcVar = (uzc) rvcVar;
                        bnc bncVar = uzcVar.key;
                        if (bncVar == bnc.y) {
                            mk7Var.getContactsController().M(0, uzcVar.rules);
                        } else if (bncVar == bnc.d) {
                            mk7Var.getContactsController().M(1, uzcVar.rules);
                        } else if (bncVar == bnc.h) {
                            mk7Var.getContactsController().M(2, uzcVar.rules);
                        } else if (bncVar == bnc.r) {
                            mk7Var.getContactsController().M(3, uzcVar.rules);
                        } else if (bncVar == bnc.s) {
                            mk7Var.getContactsController().M(4, uzcVar.rules);
                        } else if (bncVar == bnc.e) {
                            mk7Var.getContactsController().M(5, uzcVar.rules);
                        } else if (bncVar == bnc.n) {
                            mk7Var.getContactsController().M(6, uzcVar.rules);
                        } else if (bncVar == bnc.b) {
                            mk7Var.getContactsController().M(7, uzcVar.rules);
                        } else if (bncVar == bnc.H) {
                            mk7Var.getContactsController().M(8, uzcVar.rules);
                        } else if (bncVar == bnc.a) {
                            mk7Var.getContactsController().M(9, uzcVar.rules);
                        } else if (bncVar == bnc.c) {
                            mk7Var.getContactsController().M(11, uzcVar.rules);
                        } else if (bncVar == bnc.x) {
                            mk7Var.getContactsController().M(12, uzcVar.rules);
                        }
                    } else if (rvcVar instanceof x0d) {
                        h15.c(mk7Var.currentAccount).h((x0d) rvcVar);
                    } else if (rvcVar instanceof y0d) {
                        h15.c(mk7Var.currentAccount).i((y0d) rvcVar);
                    } else if (rvcVar instanceof a1d) {
                        bv0.g(mk7Var.currentAccount).q((a1d) rvcVar);
                    } else {
                        if (rvcVar instanceof o1d) {
                            o1d o1dVar = (o1d) rvcVar;
                            k2d b2 = mk7Var.b2(Long.valueOf(o1dVar.user_id));
                            h3d h3dVar = o1dVar.status;
                            if (h3dVar instanceof p3d) {
                                h3dVar.expires = -100;
                            } else if (h3dVar instanceof l3d) {
                                h3dVar.expires = -101;
                            } else if (h3dVar instanceof j3d) {
                                h3dVar.expires = -102;
                            }
                            i17 = size;
                            if (b2 != null) {
                                b2.id = o1dVar.user_id;
                                b2.status = h3dVar;
                            }
                            s3d s3dVar = new s3d();
                            s3dVar.id = o1dVar.user_id;
                            s3dVar.status = o1dVar.status;
                            arrayList16.add(s3dVar);
                            if (o1dVar.user_id == mk7Var.getUserConfig().e()) {
                                mk7Var.getNotificationsController().V(o1dVar.status.expires);
                            }
                        } else {
                            i17 = size;
                            if (rvcVar instanceof syc) {
                                syc sycVar = (syc) rvcVar;
                                h7b.t(mk7Var.currentAccount).a0(sycVar.channel_id, gj3.n(sycVar.saved_peer_id), sycVar.exception);
                            } else if (rvcVar instanceof kzc) {
                                tg2.e(mk7Var.currentAccount).m((kzc) rvcVar);
                            } else if (rvcVar instanceof l1d) {
                                l1d l1dVar = (l1d) rvcVar;
                                k2d b22 = mk7Var.b2(Long.valueOf(l1dVar.user_id));
                                if (b22 != null) {
                                    b22.id = l1dVar.user_id;
                                    b22.emoji_status = l1dVar.emoji_status;
                                    if (faf.D(b22)) {
                                        mk7Var.getNotificationCenter().k(ex7.v5, b22);
                                    }
                                }
                                s3d s3dVar2 = new s3d();
                                s3dVar2.id = l1dVar.user_id;
                                s3dVar2.emoji_status = l1dVar.emoji_status;
                                arrayList15.add(s3dVar2);
                            } else if (rvcVar instanceof m1d) {
                                m1d m1dVar = (m1d) rvcVar;
                                k2d b23 = mk7Var.b2(Long.valueOf(m1dVar.user_id));
                                if (b23 != null) {
                                    if (!faf.y(b23)) {
                                        b23.first_name = m1dVar.first_name;
                                        b23.last_name = m1dVar.last_name;
                                    }
                                    if (b23.usernames != null) {
                                        for (int i44 = 0; i44 < b23.usernames.size(); i44++) {
                                            a4d a4dVar = b23.usernames.get(i44);
                                            if (a4dVar != null && !TextUtils.isEmpty(a4dVar.username)) {
                                                mk7Var.e.remove(a4dVar.username);
                                            }
                                        }
                                    }
                                    int i45 = 0;
                                    while (true) {
                                        int size2 = m1dVar.usernames.size();
                                        arrayList12 = m1dVar.usernames;
                                        if (i45 >= size2) {
                                            break;
                                        }
                                        String str2 = arrayList12.get(i45).username;
                                        if (!TextUtils.isEmpty(str2) && m1dVar.usernames.get(i45).active) {
                                            mk7Var.e.put(str2, b23);
                                        }
                                        i45++;
                                    }
                                    if (arrayList12 != null) {
                                        int size3 = arrayList12.size();
                                        i33 = 1;
                                        if (size3 > 1) {
                                            str = null;
                                            b23.username = null;
                                            b23.usernames = m1dVar.usernames;
                                        }
                                    } else {
                                        i33 = 1;
                                    }
                                    str = null;
                                    ArrayList<a4d> arrayList17 = m1dVar.usernames;
                                    b23.username = (arrayList17 == null || arrayList17.size() != i33) ? null : m1dVar.usernames.get(0).username;
                                    b23.usernames.clear();
                                } else {
                                    str = null;
                                }
                                s3d s3dVar3 = new s3d();
                                s3dVar3.id = m1dVar.user_id;
                                s3dVar3.first_name = m1dVar.first_name;
                                s3dVar3.last_name = m1dVar.last_name;
                                ArrayList<a4d> arrayList18 = m1dVar.usernames;
                                s3dVar3.username = (arrayList18 == null || arrayList18.size() != 1) ? str : m1dVar.usernames.get(0).username;
                                arrayList15.add(s3dVar3);
                            } else {
                                if (rvcVar instanceof jxc) {
                                    jxc jxcVar = (jxc) rvcVar;
                                    m0c m0cVar = jxcVar.peer;
                                    arrayList9 = arrayList15;
                                    i18 = i40;
                                    i19 = i37;
                                    i20 = i38;
                                    arrayList10 = arrayList16;
                                    i21 = i42;
                                    i22 = i15;
                                    i23 = i16;
                                    if (!mk7Var.P3(m0cVar instanceof n0c ? gj3.n(((n0c) m0cVar).peer) : 0L, jxcVar.pinned, null, -1L)) {
                                        mk7Var.getUserConfig().x(jxcVar.folder_id, false);
                                        mk7Var.getUserConfig().u(false);
                                        mk7Var.m3(jxcVar.folder_id);
                                    }
                                    i26 = i39;
                                } else {
                                    arrayList9 = arrayList15;
                                    arrayList10 = arrayList16;
                                    i18 = i40;
                                    i19 = i37;
                                    i20 = i38;
                                    i21 = i42;
                                    i22 = i15;
                                    i23 = i16;
                                    byte b = 2;
                                    if (rvcVar instanceof pzc) {
                                        pzc pzcVar = (pzc) rvcVar;
                                        mk7Var.getUserConfig().x(pzcVar.folder_id, false);
                                        mk7Var.getUserConfig().u(false);
                                        if (pzcVar.order != null) {
                                            ArrayList arrayList19 = new ArrayList();
                                            ArrayList<m0c> arrayList20 = pzcVar.order;
                                            int size4 = arrayList20.size();
                                            int i46 = 0;
                                            while (i46 < size4) {
                                                m0c m0cVar2 = arrayList20.get(i46);
                                                if (m0cVar2 instanceof n0c) {
                                                    ukc ukcVar = ((n0c) m0cVar2).peer;
                                                    i32 = i39;
                                                    long j7 = ukcVar.user_id;
                                                    if (j7 != 0) {
                                                        j6 = j7;
                                                    } else {
                                                        long j8 = ukcVar.chat_id;
                                                        j6 = j8 != 0 ? -j8 : -ukcVar.channel_id;
                                                    }
                                                } else {
                                                    i32 = i39;
                                                    j6 = 0;
                                                }
                                                i46 = zkg.f(i46, 1, j6, arrayList19);
                                                i39 = i32;
                                            }
                                        }
                                        i24 = i39;
                                        mk7Var.m3(pzcVar.folder_id);
                                    } else {
                                        i24 = i39;
                                        if (rvcVar instanceof dzc) {
                                            dzc dzcVar = (dzc) rvcVar;
                                            long n = gj3.n(dzcVar.peer);
                                            int i47 = dzcVar.story_id;
                                            TLRPC.Message message = new TLRPC.Message();
                                            message.id = -i47;
                                            message.dialog_id = n;
                                            message.peer_id = mk7Var.C1(n);
                                            message.date = mk7Var.getConnectionsManager().getCurrentTime();
                                            k2d b24 = mk7Var.getMessagesController().b2(Long.valueOf(message.dialog_id));
                                            if (b24 == null || !A1(mk7Var.currentAccount).getBoolean("EnableReactionsPreview", true)) {
                                                z10 = false;
                                                message.message = fj6.Z(2131746054, new Object[0]);
                                            } else {
                                                af9 a = af9.e(dzcVar.reaction).a();
                                                if (a.f != null) {
                                                    message.message = fj6.Z(2131746055, faf.j(b24), a.f);
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                    message.message = fj6.Z(2131746054, new Object[0]);
                                                }
                                            }
                                            ArrayList arrayList21 = new ArrayList();
                                            dc7 dc7Var2 = new dc7(mk7Var.currentAccount, message, z10, z10);
                                            dc7Var2.J = true;
                                            dc7Var2.a = (byte) 1;
                                            if (b24 == null || faf.z(b24)) {
                                                dc7Var2.c = fj6.L0(2131746053);
                                            } else {
                                                dc7Var2.c = faf.j(b24);
                                            }
                                            arrayList21.add(dc7Var2);
                                            mk7Var.getNotificationsController().K(arrayList21, true, false, null);
                                        } else if (rvcVar instanceof z0d) {
                                            z0d z0dVar = (z0d) rvcVar;
                                            boolean z11 = z0dVar.balance instanceof TL_stars.TL_starsTonAmount;
                                            h7b.v(mk7Var.currentAccount, z11).j0(z0dVar.balance);
                                            h7b.v(mk7Var.currentAccount, z11).Q(false);
                                        } else {
                                            if (rvcVar instanceof k1d) {
                                                k1d k1dVar = (k1d) rvcVar;
                                                k2d b25 = mk7Var.b2(Long.valueOf(k1dVar.user_id));
                                                if (arrayList14 != null) {
                                                    for (int i48 = 0; i48 < arrayList14.size(); i48++) {
                                                        k2dVar = (k2d) arrayList14.get(i48);
                                                        if (k2dVar != null && k2dVar.id == k1dVar.user_id) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                k2dVar = null;
                                                if (k2dVar == null || (userProfilePhoto = k2dVar.photo) == null) {
                                                    arrayList11 = arrayList9;
                                                } else {
                                                    if (b25 != null) {
                                                        b25.photo = userProfilePhoto;
                                                    }
                                                    s3d s3dVar4 = new s3d();
                                                    s3dVar4.id = k2dVar.id;
                                                    s3dVar4.photo = k2dVar.photo;
                                                    arrayList11 = arrayList9;
                                                    arrayList11.add(s3dVar4);
                                                }
                                                if (faf.D(b25)) {
                                                    i25 = i23;
                                                    mk7Var.getNotificationCenter().k(i25, new Object[0]);
                                                } else {
                                                    i25 = i23;
                                                }
                                            } else {
                                                i25 = i23;
                                                arrayList11 = arrayList9;
                                                if (rvcVar instanceof n1d) {
                                                    n1d n1dVar = (n1d) rvcVar;
                                                    k2d b26 = mk7Var.b2(Long.valueOf(n1dVar.user_id));
                                                    if (b26 != null) {
                                                        b26.phone = n1dVar.phone;
                                                        Utilities.h.b(new gf7(mk7Var, b26, b));
                                                        if (faf.D(b26)) {
                                                            mk7Var.getNotificationCenter().k(i25, new Object[0]);
                                                        }
                                                    }
                                                    s3d s3dVar5 = new s3d();
                                                    s3dVar5.id = n1dVar.user_id;
                                                    s3dVar5.phone = n1dVar.phone;
                                                    arrayList11.add(s3dVar5);
                                                } else {
                                                    byte b3 = 19;
                                                    if (rvcVar instanceof ezc) {
                                                        ezc ezcVar = (ezc) rvcVar;
                                                        if (ezcVar.notify_settings instanceof alc) {
                                                            i41 |= 32;
                                                            if (editor2 == null) {
                                                                editor2 = mk7Var.c4.edit();
                                                            }
                                                            SharedPreferences.Editor editor3 = editor2;
                                                            mk7Var.getConnectionsManager().getCurrentTime();
                                                            mjc mjcVar = ezcVar.peer;
                                                            if (mjcVar instanceof rjc) {
                                                                editor = editor3;
                                                                ukc ukcVar2 = ((rjc) mjcVar).peer;
                                                                long j9 = ukcVar2.user_id;
                                                                if (j9 != 0) {
                                                                    j4 = j9;
                                                                } else {
                                                                    long j10 = ukcVar2.chat_id;
                                                                    j4 = j10 != 0 ? -j10 : -ukcVar2.channel_id;
                                                                }
                                                                j5 = 0;
                                                            } else if (mjcVar instanceof qjc) {
                                                                qjc qjcVar = (qjc) mjcVar;
                                                                ukc ukcVar3 = qjcVar.peer;
                                                                j4 = ukcVar3.user_id;
                                                                if (j4 == 0) {
                                                                    long j11 = ukcVar3.chat_id;
                                                                    if (j11 == 0) {
                                                                        j11 = ukcVar3.channel_id;
                                                                    }
                                                                    j4 = -j11;
                                                                }
                                                                editor = editor3;
                                                                j5 = qjcVar.top_msg_id;
                                                            } else {
                                                                if (mjcVar instanceof ojc) {
                                                                    zkc zkcVar = ezcVar.notify_settings;
                                                                    if ((zkcVar.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewGroup", zkcVar.show_previews);
                                                                    }
                                                                    if ((ezcVar.notify_settings.flags & 4) != 0) {
                                                                        int i49 = mk7Var.c4.getInt("EnableGroup2", 0);
                                                                        int i50 = ezcVar.notify_settings.mute_until;
                                                                        if (i49 != i50) {
                                                                            editor3.putInt("EnableGroup2", i50);
                                                                            editor3.putBoolean("overwrite_group", true);
                                                                            nm.h3(new ze7(mk7Var, b3));
                                                                        }
                                                                    }
                                                                    editor = editor3;
                                                                    mk7Var.getNotificationsController().k0.a(ezcVar.notify_settings.android_sound, editor, 0L, 0L, 0);
                                                                } else {
                                                                    if (mjcVar instanceof sjc) {
                                                                        zkc zkcVar2 = ezcVar.notify_settings;
                                                                        if ((zkcVar2.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewAll", zkcVar2.show_previews);
                                                                        }
                                                                        int i51 = ezcVar.notify_settings.flags;
                                                                        Boolean valueOf = mk7Var.c4.contains("EnableAllStories") ? Boolean.valueOf(mk7Var.c4.getBoolean("EnableAllStories", true)) : null;
                                                                        Boolean valueOf2 = mk7Var.c4.contains("EnableHideStoriesSenders") ? Boolean.valueOf(mk7Var.c4.getBoolean("EnableHideStoriesSenders", true)) : null;
                                                                        zkc zkcVar3 = ezcVar.notify_settings;
                                                                        if ((zkcVar3.flags & 64) != 0) {
                                                                            boolean z12 = !zkcVar3.stories_muted;
                                                                            bool = Boolean.valueOf(z12);
                                                                            editor3.putBoolean("EnableAllStories", z12);
                                                                        } else {
                                                                            bool = null;
                                                                        }
                                                                        zkc zkcVar4 = ezcVar.notify_settings;
                                                                        if ((zkcVar4.flags & 128) != 0) {
                                                                            boolean z13 = zkcVar4.stories_hide_sender;
                                                                            bool2 = Boolean.valueOf(z13);
                                                                            editor3.putBoolean("EnableHideStoriesSenders", z13);
                                                                        } else {
                                                                            bool2 = null;
                                                                        }
                                                                        if ((valueOf == null) == (bool == null)) {
                                                                            if ((valueOf2 == null) == (bool2 == null)) {
                                                                                if (valueOf != null) {
                                                                                }
                                                                                if (valueOf2 != null) {
                                                                                }
                                                                                mk7Var.getNotificationsController().k0.a(ezcVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                                if ((ezcVar.notify_settings.flags & 4) != 0) {
                                                                                    int i52 = mk7Var.c4.getInt("EnableAll2", 0);
                                                                                    int i53 = ezcVar.notify_settings.mute_until;
                                                                                    if (i52 != i53) {
                                                                                        editor3.putInt("EnableAll2", i53);
                                                                                        editor3.putBoolean("overwrite_private", true);
                                                                                        nm.h3(new ze7(mk7Var, (byte) 20));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        editor3.putBoolean("overwrite_stories", true);
                                                                        mk7Var.getNotificationsController().k0.a(ezcVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                        if ((ezcVar.notify_settings.flags & 4) != 0) {
                                                                        }
                                                                    } else if (mjcVar instanceof njc) {
                                                                        zkc zkcVar5 = ezcVar.notify_settings;
                                                                        if ((zkcVar5.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewChannel", zkcVar5.show_previews);
                                                                        }
                                                                        if ((ezcVar.notify_settings.flags & 4) != 0) {
                                                                            int i54 = mk7Var.c4.getInt("EnableChannel2", 0);
                                                                            int i55 = ezcVar.notify_settings.mute_until;
                                                                            if (i54 != i55) {
                                                                                editor3.putInt("EnableChannel2", i55);
                                                                                editor3.putBoolean("overwrite_channel", true);
                                                                                nm.h3(new ze7(mk7Var, (byte) 21));
                                                                            }
                                                                        }
                                                                        editor = editor3;
                                                                        mk7Var.getNotificationsController().k0.a(ezcVar.notify_settings.android_sound, editor, 0L, 0L, 2);
                                                                    }
                                                                    editor = editor3;
                                                                }
                                                                cn7 messagesStorage = mk7Var.getMessagesStorage();
                                                                messagesStorage.a.b(new rk7(messagesStorage, (byte) 14));
                                                                editor2 = editor;
                                                            }
                                                            long j12 = j4;
                                                            rz7 rz7Var = mk7Var.getNotificationsController().k0;
                                                            zkc zkcVar6 = ezcVar.notify_settings;
                                                            rz7Var.getClass();
                                                            if (zkcVar6 != null) {
                                                                Utilities.e.b(new p50((Object) rz7Var, j12, j5, (Object) zkcVar6, (byte) 12));
                                                            }
                                                            cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                                                            messagesStorage2.a.b(new rk7(messagesStorage2, (byte) 14));
                                                            editor2 = editor;
                                                        }
                                                    } else if (rvcVar instanceof v0d) {
                                                        yua.n(mk7Var.currentAccount).A((v0d) rvcVar);
                                                    } else if (rvcVar instanceof uyc) {
                                                        mk7Var.V1().b((uyc) rvcVar);
                                                    } else if (rvcVar instanceof vyc) {
                                                        mk7Var.V1().c((vyc) rvcVar);
                                                    } else {
                                                        if (rvcVar instanceof dwc) {
                                                            dwc dwcVar = (dwc) rvcVar;
                                                            g0c g0cVar = (g0c) mk7Var.W.f(-dwcVar.channel_id);
                                                            bxb O0 = mk7Var.O0(Long.valueOf(dwcVar.channel_id));
                                                            if (O0 != null) {
                                                                if (g0cVar == null && (O0 instanceof fzb) && !O0.left) {
                                                                    Utilities.d.b(new y57(mk7Var, dwcVar, b3));
                                                                } else if (qe2.r0(O0) && g0cVar != null && !mk7Var.H2(g0cVar.id)) {
                                                                    g0c g0cVar2 = mk7Var.v2;
                                                                    if (g0cVar2 != null) {
                                                                        i16 = i25;
                                                                    } else {
                                                                        i16 = i25;
                                                                    }
                                                                    mk7Var.V(0, g0cVar.id, false);
                                                                    if ((!(O0 instanceof gzb) || O0.kicked) && (i1 = mk7Var.i1(O0.id, false, null)) != null) {
                                                                        ayc aycVar = new ayc();
                                                                        aycVar.peer = mk7Var.C1(-O0.id);
                                                                        b4c b4cVar = new b4c();
                                                                        aycVar.call = b4cVar;
                                                                        r3c r3cVar = i1.b;
                                                                        b4cVar.id = r3cVar.id;
                                                                        b4cVar.access_hash = r3cVar.access_hash;
                                                                        i1.p(b4cVar);
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(aycVar.call);
                                                                        }
                                                                    }
                                                                }
                                                                i16 = i25;
                                                                if (!(O0 instanceof gzb)) {
                                                                }
                                                                ayc aycVar2 = new ayc();
                                                                aycVar2.peer = mk7Var.C1(-O0.id);
                                                                b4c b4cVar2 = new b4c();
                                                                aycVar2.call = b4cVar2;
                                                                r3c r3cVar2 = i1.b;
                                                                b4cVar2.id = r3cVar2.id;
                                                                b4cVar2.access_hash = r3cVar2.access_hash;
                                                                i1.p(b4cVar2);
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                }
                                                            } else {
                                                                i16 = i25;
                                                            }
                                                            i30 = i24 | TLObject.FLAG_13;
                                                            mk7Var.h3(0, dwcVar.channel_id, true);
                                                        } else {
                                                            i16 = i25;
                                                            i26 = i24;
                                                            if (rvcVar instanceof nwc) {
                                                                nwc nwcVar = (nwc) rvcVar;
                                                                bxb O02 = mk7Var.O0(Long.valueOf(nwcVar.chat_id));
                                                                if (O02 != null && ((O02 instanceof pzb) || O02.kicked)) {
                                                                    oe2 i110 = mk7Var.i1(O02.id, false, null);
                                                                    if (i110 != null) {
                                                                        ayc aycVar3 = new ayc();
                                                                        aycVar3.peer = mk7Var.C1(-O02.id);
                                                                        b4c b4cVar3 = new b4c();
                                                                        aycVar3.call = b4cVar3;
                                                                        r3c r3cVar3 = i110.b;
                                                                        b4cVar3.id = r3cVar3.id;
                                                                        b4cVar3.access_hash = r3cVar3.access_hash;
                                                                        i110.p(b4cVar3);
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(aycVar3.call);
                                                                        }
                                                                    }
                                                                    g0c g0cVar3 = (g0c) mk7Var.W.f(-O02.id);
                                                                    if (g0cVar3 != null) {
                                                                        i31 = 0;
                                                                        mk7Var.V(0, g0cVar3.id, false);
                                                                        i30 = i26 | TLObject.FLAG_13;
                                                                        mk7Var.h3(i31, nwcVar.chat_id, true);
                                                                    }
                                                                }
                                                                i31 = 0;
                                                                i30 = i26 | TLObject.FLAG_13;
                                                                mk7Var.h3(i31, nwcVar.chat_id, true);
                                                            } else {
                                                                if (rvcVar instanceof owc) {
                                                                    owc owcVar = (owc) rvcVar;
                                                                    ukc ukcVar4 = owcVar.peer;
                                                                    long j13 = ukcVar4.channel_id;
                                                                    if (j13 == 0) {
                                                                        j13 = ukcVar4.chat_id;
                                                                    }
                                                                    bxb O03 = mk7Var.O0(Long.valueOf(j13));
                                                                    if (O03 != null) {
                                                                        O03.default_banned_rights = owcVar.default_banned_rights;
                                                                        nm.h3(new of7(mk7Var, O03, (byte) 1));
                                                                    }
                                                                } else if (rvcVar instanceof vvc) {
                                                                    vvc vvcVar = (vvc) rvcVar;
                                                                    mk7Var.getMediaDataController().n2(dc7.G1(vvcVar.peer), vvcVar);
                                                                } else if (rvcVar instanceof b1d) {
                                                                    mk7Var.getMediaDataController().d1(0, false, true);
                                                                } else if (rvcVar instanceof c1d) {
                                                                    c1d c1dVar = (c1d) rvcVar;
                                                                    if (c1dVar.masks) {
                                                                        i43 = 1;
                                                                    } else if (!c1dVar.emojis) {
                                                                        i43 = 0;
                                                                    }
                                                                    mk7Var.getMediaDataController().T1(i43, c1dVar.order);
                                                                } else {
                                                                    boolean z14 = rvcVar instanceof l0d;
                                                                    if (z14) {
                                                                        mk7Var.getMediaDataController().Y0(true);
                                                                    } else if (z14) {
                                                                        mk7Var.getMediaDataController().c1(true);
                                                                    } else if (rvcVar instanceof p0d) {
                                                                        mk7Var.L1(0L, true);
                                                                    } else if (rvcVar instanceof t0d) {
                                                                        c.F(mk7Var.currentAccount).c0((t0d) rvcVar);
                                                                    } else if (rvcVar instanceof q1d) {
                                                                        c.F(mk7Var.currentAccount).d0((q1d) rvcVar);
                                                                    } else if (rvcVar instanceof r1d) {
                                                                        c.F(mk7Var.currentAccount).e0((r1d) rvcVar);
                                                                    } else if (rvcVar instanceof t1d) {
                                                                        c.F(mk7Var.currentAccount).g.p(((t1d) rvcVar).session);
                                                                    } else if (rvcVar instanceof vxc) {
                                                                        mk7Var.getMediaDataController().Z0(false, false, true, 2);
                                                                    } else if (rvcVar instanceof wwc) {
                                                                        mk7Var.getContactsController().l();
                                                                    } else if (rvcVar instanceof czc) {
                                                                        mk7Var.getMediaDataController().b(((czc) rvcVar).stickerset);
                                                                    } else if (rvcVar instanceof o0d) {
                                                                        mk7Var.e4.edit().putLong("lastGifLoadTime", 0L).commit();
                                                                    } else if (rvcVar instanceof m0d) {
                                                                        mk7Var.e4.edit().putLong("lastStickersLoadTime", 0L).commit();
                                                                    } else {
                                                                        if (rvcVar instanceof lxc) {
                                                                            lxc lxcVar = (lxc) rvcVar;
                                                                            ukc ukcVar5 = lxcVar.peer;
                                                                            long j14 = ukcVar5.user_id;
                                                                            if (j14 == 0) {
                                                                                long j15 = ukcVar5.channel_id;
                                                                                j14 = j15 != 0 ? -j15 : -ukcVar5.chat_id;
                                                                            }
                                                                            long j16 = j14;
                                                                            ukc ukcVar6 = lxcVar.saved_peer_id;
                                                                            long n2 = ukcVar6 != null ? gj3.n(ukcVar6) : lxcVar.top_msg_id;
                                                                            mk7Var.getMediaDataController().D1(j16, n2, lxcVar.draft);
                                                                            mk7Var.getMediaDataController().V1(j16, n2, lxcVar.draft, null, true);
                                                                            i28 = i22;
                                                                            i27 = i20;
                                                                            z2 = true;
                                                                        } else if (rvcVar instanceof d1d) {
                                                                            mk7Var.S1().h0(((d1d) rvcVar).stealth_mode);
                                                                        } else if (rvcVar instanceof c0d) {
                                                                            mk7Var.getMediaDataController().g1(false, false);
                                                                        } else if (rvcVar instanceof b0d) {
                                                                            mk7Var.getMediaDataController().g1(true, false);
                                                                        } else if (rvcVar instanceof tyc) {
                                                                            tyc tycVar = (tyc) rvcVar;
                                                                            mk7Var.getMediaDataController().k1(tycVar.stickerset, tycVar.emojis, tycVar.masks);
                                                                        } else if (rvcVar instanceof qzc) {
                                                                            qzc qzcVar = (qzc) rvcVar;
                                                                            long j17 = -gj3.n(qzcVar.peer);
                                                                            ArrayList h = mk7Var.m4.h(j17);
                                                                            h.remove(Integer.valueOf(qzcVar.topic_id));
                                                                            if (qzcVar.pinned) {
                                                                                h.add(0, Integer.valueOf(qzcVar.topic_id));
                                                                            }
                                                                            mk7Var.m4.a(j17, h, true);
                                                                        } else {
                                                                            boolean z15 = false;
                                                                            if (rvcVar instanceof rzc) {
                                                                                rzc rzcVar = (rzc) rvcVar;
                                                                                long n3 = gj3.n(rzcVar.peer);
                                                                                ArrayList<Integer> arrayList22 = rzcVar.order;
                                                                                wwe wweVar = mk7Var.m4;
                                                                                long j18 = -n3;
                                                                                if (arrayList22 != null) {
                                                                                    wweVar.a(j18, arrayList22, true);
                                                                                } else {
                                                                                    wweVar.getClass();
                                                                                    nm.h3(new ar2((Object) wweVar, j18, z15, (byte) 6));
                                                                                }
                                                                            } else if (rvcVar instanceof oxc) {
                                                                                oxc oxcVar = (oxc) rvcVar;
                                                                                mk7Var.m4.s(gj3.n(oxcVar.peer), oxcVar);
                                                                            } else if (rvcVar instanceof fyc) {
                                                                                fyc fycVar = (fyc) rvcVar;
                                                                                oe2 oe2Var = (oe2) mk7Var.i1.f(fycVar.call.id);
                                                                                if (oe2Var != null) {
                                                                                    oe2Var.q(fycVar, false);
                                                                                }
                                                                                if (VoIPService.getSharedInstance() != null) {
                                                                                    VoIPService.getSharedInstance().onGroupCallParticipantsUpdate(fycVar);
                                                                                }
                                                                            } else if (rvcVar instanceof ayc) {
                                                                                ayc aycVar4 = (ayc) rvcVar;
                                                                                if (aycVar4.live_story) {
                                                                                    mk7Var.getNotificationCenter().k(ex7.y2, Long.valueOf(gj3.n(aycVar4.peer)), aycVar4.call);
                                                                                }
                                                                                oe2 oe2Var2 = (oe2) mk7Var.i1.f(aycVar4.call.id);
                                                                                if (oe2Var2 != null) {
                                                                                    oe2Var2.p(aycVar4.call);
                                                                                    bxb O04 = mk7Var.O0(Long.valueOf(oe2Var2.c));
                                                                                    if (O04 != null) {
                                                                                        O04.call_active = aycVar4.call instanceof a4c;
                                                                                    }
                                                                                } else {
                                                                                    ukc ukcVar7 = aycVar4.peer;
                                                                                    if (ukcVar7 != null && (P02 = mk7Var.P0((j3 = -gj3.n(ukcVar7)))) != null && ((y6cVar = P02.call) == null || y6cVar.id != aycVar4.call.id)) {
                                                                                        mk7Var.h3(0, j3, true);
                                                                                    }
                                                                                }
                                                                                if (VoIPService.getSharedInstance() != null) {
                                                                                    VoIPService.getSharedInstance().onGroupCallUpdated(aycVar4.call);
                                                                                }
                                                                            } else if (rvcVar instanceof mzc) {
                                                                                olc olcVar = ((mzc) rvcVar).phone_call;
                                                                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                                                                if (z21.a) {
                                                                                    ug4.b("Received call in update: " + olcVar);
                                                                                    nu8.r(olcVar.id, new StringBuilder("call id "));
                                                                                }
                                                                                VoIPDebugToSend voIPDebugToSend = mk7Var.k1;
                                                                                if (voIPDebugToSend != null && (olcVar instanceof ylc)) {
                                                                                    ylc ylcVar = (ylc) olcVar;
                                                                                    voIPDebugToSend.done(ylcVar.id, ylcVar.need_debug);
                                                                                }
                                                                                if (olcVar instanceof amc) {
                                                                                    if ((mk7Var.f3 / 1000) + olcVar.date >= mk7Var.getConnectionsManager().getCurrentTime()) {
                                                                                        if (jy7.c(a.b).a()) {
                                                                                            z7 = false;
                                                                                        } else if (!a.x && a.w) {
                                                                                            z7 = true;
                                                                                        } else if (z21.a) {
                                                                                            ug4.b("Ignoring incoming call because notifications are disabled in system");
                                                                                        }
                                                                                        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                                                                                        try {
                                                                                        } catch (Throwable th) {
                                                                                            ug4.f(th);
                                                                                        }
                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                            if (pe.b(a.b, "android.permission.READ_PHONE_STATE") == 0) {
                                                                                                z9 = telephonyManager.getCallStateForSubscription() == 0;
                                                                                            }
                                                                                            z8 = true;
                                                                                            ug4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                            if (sharedInstance != null && VoIPService.callIShouldHavePutIntoIntent == null && z8) {
                                                                                                if (z21.a) {
                                                                                                    nu8.r(olcVar.id, new StringBuilder("Starting service for call "));
                                                                                                }
                                                                                                VoIPService.callIShouldHavePutIntoIntent = olcVar;
                                                                                                ug4.d("set VoIPService.callIShouldHavePutIntoIntent = " + olcVar);
                                                                                                Intent intent = new Intent(a.b, (Class<?>) VoIPService.class);
                                                                                                intent.putExtra("is_outgoing", false);
                                                                                                intent.putExtra("user_id", olcVar.participant_id == mk7Var.getUserConfig().e() ? olcVar.admin_id : olcVar.participant_id);
                                                                                                intent.putExtra("account", mk7Var.currentAccount);
                                                                                                intent.putExtra("notifications_disabled", z7);
                                                                                                try {
                                                                                                    int i56 = Build.VERSION.SDK_INT;
                                                                                                    if (i56 >= 33) {
                                                                                                        intent.putExtra("accept", true);
                                                                                                        VoIPPreNotificationService.show(a.b, intent, olcVar);
                                                                                                    } else if (z7 || i56 < 26) {
                                                                                                        a.b.startService(intent);
                                                                                                    } else {
                                                                                                        a.b.startForegroundService(intent);
                                                                                                    }
                                                                                                    if (a.x || !a.w) {
                                                                                                        mk7Var.f4 = true;
                                                                                                    }
                                                                                                } catch (Throwable th2) {
                                                                                                    ug4.f(th2);
                                                                                                }
                                                                                            } else if (sharedInstance != null || sharedInstance.getAccount() == mk7Var.currentAccount || sharedInstance.getUser() == null || sharedInstance.getUser().id != mk7Var.getUserConfig().e()) {
                                                                                                if (z21.a) {
                                                                                                    ug4.b("Auto-declining call " + olcVar.id + " because there's already active one");
                                                                                                }
                                                                                                qae qaeVar = new qae();
                                                                                                u8c u8cVar = new u8c();
                                                                                                qaeVar.peer = u8cVar;
                                                                                                u8cVar.access_hash = olcVar.access_hash;
                                                                                                u8cVar.id = olcVar.id;
                                                                                                qaeVar.reason = new qlc();
                                                                                                ug4.d("discardCall " + qaeVar.reason);
                                                                                                mk7Var.getConnectionsManager().sendRequest(qaeVar, new re7(mk7Var, (byte) 8));
                                                                                            }
                                                                                        }
                                                                                        z8 = z9;
                                                                                        ug4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                        if (sharedInstance != null) {
                                                                                        }
                                                                                        if (sharedInstance != null) {
                                                                                        }
                                                                                        if (z21.a) {
                                                                                        }
                                                                                        qae qaeVar2 = new qae();
                                                                                        u8c u8cVar2 = new u8c();
                                                                                        qaeVar2.peer = u8cVar2;
                                                                                        u8cVar2.access_hash = olcVar.access_hash;
                                                                                        u8cVar2.id = olcVar.id;
                                                                                        qaeVar2.reason = new qlc();
                                                                                        ug4.d("discardCall " + qaeVar2.reason);
                                                                                        mk7Var.getConnectionsManager().sendRequest(qaeVar2, new re7(mk7Var, (byte) 8));
                                                                                    } else if (z21.a) {
                                                                                        ug4.b("ignoring too old call");
                                                                                    }
                                                                                } else if (sharedInstance == null || sharedInstance.getAccount() != mk7Var.currentAccount || olcVar == null) {
                                                                                    if (olcVar instanceof ylc) {
                                                                                        VoIPPreNotificationService.dismiss(a.b, false);
                                                                                    }
                                                                                    if (VoIPService.callIShouldHavePutIntoIntent != null) {
                                                                                        if (z21.a) {
                                                                                            ug4.b("Updated the call while the service is starting");
                                                                                        }
                                                                                        if (olcVar.id == VoIPService.callIShouldHavePutIntoIntent.id) {
                                                                                            if (olcVar instanceof ylc) {
                                                                                                olcVar = null;
                                                                                            }
                                                                                            VoIPService.callIShouldHavePutIntoIntent = olcVar;
                                                                                            ug4.d("(2) set VoIPService.callIShouldHavePutIntoIntent = " + VoIPService.callIShouldHavePutIntoIntent);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    sharedInstance.onCallUpdated(olcVar);
                                                                                }
                                                                            } else if (rvcVar instanceof kxc) {
                                                                                kxc kxcVar = (kxc) rvcVar;
                                                                                m0c m0cVar3 = kxcVar.peer;
                                                                                if (m0cVar3 instanceof n0c) {
                                                                                    ukc ukcVar8 = ((n0c) m0cVar3).peer;
                                                                                    long j19 = ukcVar8.user_id;
                                                                                    if (j19 != 0) {
                                                                                        j2 = j19;
                                                                                    } else {
                                                                                        long j20 = ukcVar8.chat_id;
                                                                                        j2 = j20 != 0 ? -j20 : -ukcVar8.channel_id;
                                                                                    }
                                                                                } else {
                                                                                    j2 = 0;
                                                                                }
                                                                                mk7Var.getMessagesStorage().M1(j2, kxcVar.unread);
                                                                                g0c g0cVar4 = (g0c) mk7Var.W.f(j2);
                                                                                if (g0cVar4 != null) {
                                                                                    boolean z16 = g0cVar4.unread_mark;
                                                                                    boolean z17 = kxcVar.unread;
                                                                                    if (z16 != z17) {
                                                                                        g0cVar4.unread_mark = z17;
                                                                                        if (g0cVar4.unread_count == 0) {
                                                                                            mk7Var.s2(j2, 0L);
                                                                                        }
                                                                                        i30 = i26 | 256;
                                                                                        i41 |= 64;
                                                                                    }
                                                                                }
                                                                                i30 = i26;
                                                                            } else if (rvcVar instanceof oyc) {
                                                                                oyc oycVar = (oyc) rvcVar;
                                                                                mk7Var.getNotificationCenter().k(ex7.h1, Long.valueOf(oycVar.poll_id), oycVar.poll, oycVar.results);
                                                                            } else if (rvcVar instanceof jzc) {
                                                                                jzc jzcVar = (jzc) rvcVar;
                                                                                ukc ukcVar9 = jzcVar.peer;
                                                                                mk7Var.K4(ukcVar9 instanceof llc ? ukcVar9.user_id : -(ukcVar9 instanceof jlc ? ukcVar9.chat_id : ukcVar9.channel_id), jzcVar.settings);
                                                                            } else if (rvcVar instanceof izc) {
                                                                                mk7Var.getNotificationCenter().k(ex7.k1, rvcVar);
                                                                            } else if (rvcVar instanceof qyc) {
                                                                                qyc qycVar = (qyc) rvcVar;
                                                                                long G1 = dc7.G1(qycVar.peer);
                                                                                long A = h7b.t(mk7Var.currentAccount).A(qycVar.msg_id, G1);
                                                                                if (A != 0) {
                                                                                    dc7.g(mk7Var.currentAccount, qycVar.reactions, (int) A, h7b.t(mk7Var.currentAccount).y(a7b.a(qycVar.msg_id, G1), qycVar.reactions), true);
                                                                                }
                                                                                mk7Var.getNotificationCenter().k(ex7.q1, Long.valueOf(G1), Integer.valueOf(qycVar.msg_id), qycVar.reactions);
                                                                            } else if (rvcVar instanceof myc) {
                                                                                myc mycVar = (myc) rvcVar;
                                                                                mk7Var.getNotificationCenter().k(ex7.r1, Long.valueOf(gj3.n(mycVar.peer)), Integer.valueOf(mycVar.msg_id), mycVar.extended_media);
                                                                            } else if (rvcVar instanceof h1d) {
                                                                                yle.I1(null, null, ((h1d) rvcVar).theme, mk7Var.currentAccount, true);
                                                                            } else if (rvcVar instanceof gxc) {
                                                                                mk7Var.n3(true, null);
                                                                            } else if (rvcVar instanceof hxc) {
                                                                                mk7Var.n3(true, null);
                                                                            } else if (rvcVar instanceof ixc) {
                                                                                mk7Var.n3(true, null);
                                                                            } else if (rvcVar instanceof k0d) {
                                                                                mk7Var.getNotificationCenter().k(ex7.E1, new Object[0]);
                                                                            } else if (rvcVar instanceof x1d) {
                                                                                mk7Var.getNotificationCenter().k(ex7.B1, Long.valueOf(((x1d) rvcVar).query_id));
                                                                            } else if (rvcVar instanceof uvc) {
                                                                                mk7Var.getMediaDataController().H0();
                                                                            } else if (rvcVar instanceof hyc) {
                                                                                hyc hycVar = (hyc) rvcVar;
                                                                                xr0.b(mk7Var.currentAccount).a(gj3.n(hycVar.peer), hycVar.query_id, hycVar.result);
                                                                            } else if (rvcVar instanceof wvc) {
                                                                                wvc wvcVar = (wvc) rvcVar;
                                                                                mk7Var.getNotificationCenter().k(ex7.U2, Long.valueOf(wvcVar.bot_id), wvcVar.button);
                                                                            } else {
                                                                                if (rvcVar instanceof xvc) {
                                                                                    xvc xvcVar = (xvc) rvcVar;
                                                                                    l2d c22 = mk7Var.c2(xvcVar.bot_id);
                                                                                    if (c22 != null) {
                                                                                        c22.bot_profile_widget = xvcVar.widget;
                                                                                        mk7Var.getMessagesStorage().r2(c22, true);
                                                                                        i27 = i20;
                                                                                        mk7Var.getNotificationCenter().k(i27, Long.valueOf(xvcVar.bot_id), c22);
                                                                                    } else {
                                                                                        i27 = i20;
                                                                                    }
                                                                                } else {
                                                                                    i27 = i20;
                                                                                    if (rvcVar instanceof yvc) {
                                                                                        yvc yvcVar = (yvc) rvcVar;
                                                                                        l2d c23 = mk7Var.c2(yvcVar.bot_id);
                                                                                        if (c23 != null && (vtbVar = c23.bot_profile_widget) != null) {
                                                                                            vtbVar.chat_data = yvcVar.chat_data;
                                                                                            mk7Var.getMessagesStorage().r2(c23, true);
                                                                                        }
                                                                                        z1g.t(mk7Var.currentAccount, yvcVar.chat_data, yvcVar.bot_id);
                                                                                    } else if (rvcVar instanceof xzc) {
                                                                                        xzc xzcVar = (xzc) rvcVar;
                                                                                        i28 = i22;
                                                                                        mk7Var.getNotificationCenter().k(i28, Long.valueOf(-xzcVar.channel_id), Integer.valueOf(xzcVar.top_msg_id), Integer.valueOf(xzcVar.read_max_id), 0);
                                                                                        if (xzcVar.broadcast_id != 0) {
                                                                                            mk7Var.getMessagesStorage().l2(xzcVar.read_max_id, 0, xzcVar.broadcast_id, xzcVar.broadcast_post);
                                                                                            mk7Var.getNotificationCenter().k(ex7.A, Long.valueOf(xzcVar.broadcast_id), Integer.valueOf(xzcVar.broadcast_post), Integer.valueOf(xzcVar.read_max_id));
                                                                                        }
                                                                                    } else {
                                                                                        i28 = i22;
                                                                                        if (rvcVar instanceof yzc) {
                                                                                            yzc yzcVar = (yzc) rvcVar;
                                                                                            mk7Var.getNotificationCenter().k(i28, Long.valueOf(-yzcVar.channel_id), Integer.valueOf(yzcVar.top_msg_id), 0, Integer.valueOf(yzcVar.read_max_id));
                                                                                        } else {
                                                                                            if (rvcVar instanceof h0d) {
                                                                                                h0d h0dVar = (h0d) rvcVar;
                                                                                                i29 = i21;
                                                                                                mk7Var.getNotificationCenter().k(i29, Long.valueOf(-h0dVar.channel_id), Long.valueOf(gj3.n(h0dVar.saved_peer_id)), Integer.valueOf(h0dVar.read_max_id), 0);
                                                                                                mk7Var.getMessagesStorage().l2(h0dVar.read_max_id, 0, h0dVar.channel_id, gj3.n(h0dVar.saved_peer_id));
                                                                                            } else {
                                                                                                i29 = i21;
                                                                                                if (rvcVar instanceof i0d) {
                                                                                                    i0d i0dVar = (i0d) rvcVar;
                                                                                                    mk7Var.getNotificationCenter().k(i29, Long.valueOf(-i0dVar.channel_id), Long.valueOf(gj3.n(i0dVar.saved_peer_id)), 0, Integer.valueOf(i0dVar.read_max_id));
                                                                                                } else if (rvcVar instanceof hzc) {
                                                                                                    hzc hzcVar = (hzc) rvcVar;
                                                                                                    long G12 = dc7.G1(hzcVar.peer);
                                                                                                    if (G12 > 0) {
                                                                                                        l2d c24 = mk7Var.c2(G12);
                                                                                                        if (c24 != null) {
                                                                                                            int i57 = hzcVar.ttl_period;
                                                                                                            c24.ttl_period = i57;
                                                                                                            int i58 = c24.flags;
                                                                                                            if (i57 == 0) {
                                                                                                                c24.flags = i58 & (-16385);
                                                                                                            } else {
                                                                                                                c24.flags = i58 | TLObject.FLAG_14;
                                                                                                            }
                                                                                                        }
                                                                                                        l2dVar = c24;
                                                                                                        c2 = 3;
                                                                                                        P0 = null;
                                                                                                    } else {
                                                                                                        c2 = 3;
                                                                                                        P0 = mk7Var.P0(-G12);
                                                                                                        if (P0 != null) {
                                                                                                            int i59 = hzcVar.ttl_period;
                                                                                                            P0.ttl_period = i59;
                                                                                                            boolean z18 = P0 instanceof exb;
                                                                                                            int i60 = P0.flags;
                                                                                                            if (z18) {
                                                                                                                if (i59 == 0) {
                                                                                                                    P0.flags = i60 & (-16777217);
                                                                                                                } else {
                                                                                                                    P0.flags = i60 | 16777216;
                                                                                                                }
                                                                                                            } else if (i59 == 0) {
                                                                                                                P0.flags = i60 & (-16385);
                                                                                                            } else {
                                                                                                                P0.flags = i60 | TLObject.FLAG_14;
                                                                                                            }
                                                                                                        }
                                                                                                        l2dVar = null;
                                                                                                    }
                                                                                                    if (P0 != null) {
                                                                                                        ex7 notificationCenter = mk7Var.getNotificationCenter();
                                                                                                        int i61 = ex7.V;
                                                                                                        Object[] objArr = new Object[4];
                                                                                                        objArr[0] = P0;
                                                                                                        objArr[1] = 0;
                                                                                                        Boolean bool3 = Boolean.FALSE;
                                                                                                        objArr[2] = bool3;
                                                                                                        objArr[c2] = bool3;
                                                                                                        notificationCenter.k(i61, objArr);
                                                                                                        mk7Var.getMessagesStorage().U1(P0, false);
                                                                                                    } else if (l2dVar != null) {
                                                                                                        mk7Var.getNotificationCenter().k(i27, Long.valueOf(G12), l2dVar);
                                                                                                        mk7Var.getMessagesStorage().r2(l2dVar, false);
                                                                                                    }
                                                                                                    cn7 messagesStorage3 = mk7Var.getMessagesStorage();
                                                                                                    messagesStorage3.a.b(new cl7(messagesStorage3, hzcVar.ttl_period, G12, (byte) 1));
                                                                                                    g0c g0cVar5 = (g0c) mk7Var.W.f(G12);
                                                                                                    if (g0cVar5 != null) {
                                                                                                        g0cVar5.ttl_period = hzcVar.ttl_period;
                                                                                                        mk7Var.getNotificationCenter().k(2, 0);
                                                                                                    }
                                                                                                } else if (rvcVar instanceof lzc) {
                                                                                                    mk7Var.getMemberRequestsController().b((lzc) rvcVar);
                                                                                                } else if (rvcVar instanceof q0d) {
                                                                                                    mk7Var.getMediaDataController().D0.g(true);
                                                                                                } else if (rvcVar instanceof i1d) {
                                                                                                    i1d i1dVar = (i1d) rvcVar;
                                                                                                    if (z21.a) {
                                                                                                        StringBuilder sb = new StringBuilder("Transcription update received, pending=");
                                                                                                        sb.append(i1dVar.pending);
                                                                                                        sb.append(" id=");
                                                                                                        sb.append(i1dVar.transcription_id);
                                                                                                        sb.append(" text=");
                                                                                                        y69.r(i1dVar.text, sb);
                                                                                                    }
                                                                                                    if ((!i1dVar.pending || !TextUtils.isEmpty(i1dVar.text)) && (i1dVar.pending || !a1f.h(null, i1dVar.transcription_id, i1dVar.text))) {
                                                                                                        mk7Var.getMessagesStorage().i2(i1dVar.msg_id, gj3.n(i1dVar.peer), i1dVar.transcription_id, i1dVar.text, !i1dVar.pending);
                                                                                                        mk7Var.getNotificationCenter().k(ex7.C1, null, Long.valueOf(i1dVar.transcription_id), i1dVar.text, null, Boolean.valueOf(!i1dVar.pending));
                                                                                                    }
                                                                                                } else if (rvcVar instanceof s0d) {
                                                                                                    s0d s0dVar = (s0d) rvcVar;
                                                                                                    mk7Var.S1().t0(gj3.n(s0dVar.peer), s0dVar.story_id, s0dVar.reaction);
                                                                                                } else if (rvcVar instanceof lwc) {
                                                                                                    lwc lwcVar = (lwc) rvcVar;
                                                                                                    dxb P03 = mk7Var.P0(lwcVar.channel_id);
                                                                                                    if (P03 != null) {
                                                                                                        boolean z19 = P03.view_forum_as_messages;
                                                                                                        boolean z20 = lwcVar.enabled;
                                                                                                        if (z19 != z20) {
                                                                                                            P03.view_forum_as_messages = z20;
                                                                                                            int i62 = P03.flags2;
                                                                                                            if (z20) {
                                                                                                                P03.flags2 = i62 | 64;
                                                                                                            } else {
                                                                                                                P03.flags2 = i62 & (-65);
                                                                                                            }
                                                                                                            mk7Var.getMessagesStorage().U1(P03, false);
                                                                                                        }
                                                                                                    } else {
                                                                                                        mk7Var.getMessagesController().h3(0, lwcVar.channel_id, true);
                                                                                                    }
                                                                                                    g0c U0 = mk7Var.U0(-lwcVar.channel_id);
                                                                                                    if (U0 != null) {
                                                                                                        boolean z21 = U0.view_forum_as_messages;
                                                                                                        boolean z22 = lwcVar.enabled;
                                                                                                        if (z21 != z22) {
                                                                                                            U0.view_forum_as_messages = z22;
                                                                                                            cn7 messagesStorage4 = mk7Var.getMessagesStorage();
                                                                                                            messagesStorage4.a.b(new xl7(messagesStorage4, -lwcVar.channel_id, lwcVar.enabled, (byte) 1));
                                                                                                        }
                                                                                                    } else {
                                                                                                        cn7 messagesStorage5 = mk7Var.getMessagesStorage();
                                                                                                        messagesStorage5.a.b(new xl7(messagesStorage5, -lwcVar.channel_id, lwcVar.enabled, (byte) 1));
                                                                                                    }
                                                                                                } else if ((rvcVar instanceof tzc) || (rvcVar instanceof n0d)) {
                                                                                                    i21 = i29;
                                                                                                    mk7Var.J1().h(rvcVar);
                                                                                                } else if (!jb9.f(mk7Var.currentAccount).j(rvcVar, null, 0)) {
                                                                                                    if (rvcVar instanceof fzc) {
                                                                                                        SharedPreferences.Editor edit = mk7Var.d4.edit();
                                                                                                        long currentTimeMillis = System.currentTimeMillis();
                                                                                                        mk7Var.T3 = currentTimeMillis;
                                                                                                        SharedPreferences.Editor putLong = edit.putLong("paidReactionsAnonymousTime", currentTimeMillis);
                                                                                                        long dialogId = ((fzc) rvcVar).privacy.getDialogId();
                                                                                                        mk7Var.U3 = Long.valueOf(dialogId);
                                                                                                        putLong.putLong("paidReactionsDialogId", dialogId).apply();
                                                                                                        mk7Var.l5 = false;
                                                                                                    } else if (rvcVar instanceof d0d) {
                                                                                                        mk7Var.getNotificationCenter().k(ex7.S, rvcVar);
                                                                                                    } else if (rvcVar instanceof yxc) {
                                                                                                        rv7.a(mk7Var.currentAccount, ((yxc) rvcVar).settings);
                                                                                                    } else if (rvcVar instanceof byc) {
                                                                                                        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                                                                                        if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                                                                                                            conferenceCall.applyUpdate(null, (byc) rvcVar, true, null);
                                                                                                        }
                                                                                                    } else if (rvcVar instanceof swc) {
                                                                                                        swc swcVar = (swc) rvcVar;
                                                                                                        i21 = i29;
                                                                                                        mk7Var.I5(swcVar.chat_id, swcVar.user_id, swcVar.rank);
                                                                                                    } else {
                                                                                                        i21 = i29;
                                                                                                        if (rvcVar instanceof svc) {
                                                                                                            mk7Var.E0().a(((svc) rvcVar).settings);
                                                                                                        } else if (rvcVar instanceof tvc) {
                                                                                                            rd rdVar = mk7Var.p4;
                                                                                                            if (rdVar != null) {
                                                                                                                rdVar.a();
                                                                                                            }
                                                                                                        } else if (rvcVar instanceof v1d) {
                                                                                                            mk7Var.s((v1d) rvcVar);
                                                                                                        } else if (rvcVar instanceof u1d) {
                                                                                                            mk7Var.r((u1d) rvcVar);
                                                                                                        } else {
                                                                                                            a aVar = a.a;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i21 = i29;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i28 = i22;
                                                                            }
                                                                        }
                                                                        arrayList13 = arrayList;
                                                                        arrayList14 = arrayList2;
                                                                        arrayList15 = arrayList11;
                                                                        i38 = i27;
                                                                        i35 = i28;
                                                                        i36 = i16;
                                                                        size = i17;
                                                                        i34 = i21;
                                                                        i37 = i19;
                                                                        arrayList16 = arrayList10;
                                                                        i40 = i18 + 1;
                                                                        i39 = i26;
                                                                    }
                                                                }
                                                                i28 = i22;
                                                                i27 = i20;
                                                                arrayList13 = arrayList;
                                                                arrayList14 = arrayList2;
                                                                arrayList15 = arrayList11;
                                                                i38 = i27;
                                                                i35 = i28;
                                                                i36 = i16;
                                                                size = i17;
                                                                i34 = i21;
                                                                i37 = i19;
                                                                arrayList16 = arrayList10;
                                                                i40 = i18 + 1;
                                                                i39 = i26;
                                                            }
                                                        }
                                                        i26 = i30;
                                                        i28 = i22;
                                                        i27 = i20;
                                                        arrayList13 = arrayList;
                                                        arrayList14 = arrayList2;
                                                        arrayList15 = arrayList11;
                                                        i38 = i27;
                                                        i35 = i28;
                                                        i36 = i16;
                                                        size = i17;
                                                        i34 = i21;
                                                        i37 = i19;
                                                        arrayList16 = arrayList10;
                                                        i40 = i18 + 1;
                                                        i39 = i26;
                                                    }
                                                }
                                            }
                                            i16 = i25;
                                            i26 = i24;
                                            i28 = i22;
                                            i27 = i20;
                                            arrayList13 = arrayList;
                                            arrayList14 = arrayList2;
                                            arrayList15 = arrayList11;
                                            i38 = i27;
                                            i35 = i28;
                                            i36 = i16;
                                            size = i17;
                                            i34 = i21;
                                            i37 = i19;
                                            arrayList16 = arrayList10;
                                            i40 = i18 + 1;
                                            i39 = i26;
                                        }
                                    }
                                    i26 = i24;
                                }
                                i28 = i22;
                                i16 = i23;
                                i27 = i20;
                                arrayList11 = arrayList9;
                                arrayList13 = arrayList;
                                arrayList14 = arrayList2;
                                arrayList15 = arrayList11;
                                i38 = i27;
                                i35 = i28;
                                i36 = i16;
                                size = i17;
                                i34 = i21;
                                i37 = i19;
                                arrayList16 = arrayList10;
                                i40 = i18 + 1;
                                i39 = i26;
                            }
                        }
                        arrayList11 = arrayList15;
                        arrayList10 = arrayList16;
                        i18 = i40;
                        i26 = i39;
                        i19 = i37;
                        i27 = i38;
                        i21 = i42;
                        i28 = i15;
                        arrayList13 = arrayList;
                        arrayList14 = arrayList2;
                        arrayList15 = arrayList11;
                        i38 = i27;
                        i35 = i28;
                        i36 = i16;
                        size = i17;
                        i34 = i21;
                        i37 = i19;
                        arrayList16 = arrayList10;
                        i40 = i18 + 1;
                        i39 = i26;
                    }
                }
                arrayList10 = arrayList16;
                i17 = size;
                i18 = i40;
                i26 = i39;
                i19 = i37;
                i27 = i38;
                i21 = i42;
                i28 = i15;
                arrayList11 = arrayList15;
                arrayList13 = arrayList;
                arrayList14 = arrayList2;
                arrayList15 = arrayList11;
                i38 = i27;
                i35 = i28;
                i36 = i16;
                size = i17;
                i34 = i21;
                i37 = i19;
                arrayList16 = arrayList10;
                i40 = i18 + 1;
                i39 = i26;
            }
            ArrayList arrayList23 = arrayList15;
            ArrayList arrayList24 = arrayList16;
            i7 = i39;
            i3 = i37;
            i4 = i38;
            i5 = 9;
            i6 = 3;
            if (editor2 != null) {
                editor2.commit();
                z6 = false;
                mk7Var.getNotificationCenter().k(ex7.h0, new Object[0]);
            } else {
                z6 = false;
            }
            mk7Var.getMessagesStorage().s2(arrayList24, true);
            mk7Var.getMessagesStorage().s2(arrayList23, z6);
            i8 = i41;
        } else {
            i3 = i37;
            i4 = i38;
            i5 = 9;
            i6 = 3;
            i7 = i;
            i8 = 0;
            z2 = false;
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i63 = 0;
            while (i63 < size5) {
                Object obj = arrayList3.get(i63);
                i63++;
                TLRPC.Message message2 = (TLRPC.Message) obj;
                long G13 = dc7.G1(message2.peer_id);
                long G14 = dc7.G1(message2.from_id);
                l2d c25 = mk7Var.c2(G13);
                if (c25 != null) {
                    aec aecVar = message2.action;
                    if (aecVar instanceof wfc) {
                        if (((wfc) aecVar).new_value) {
                            c = 1;
                            if (G14 == G13) {
                                c25.noforwards_peer_enabled = true;
                            } else {
                                c25.noforwards_my_enabled = true;
                            }
                        } else {
                            c25.noforwards_peer_enabled = false;
                            c25.noforwards_my_enabled = false;
                            c = 1;
                        }
                        ex7 notificationCenter2 = mk7Var.getNotificationCenter();
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = Long.valueOf(G13);
                        objArr2[c] = c25;
                        notificationCenter2.k(i4, objArr2);
                        mk7Var.getMessagesStorage().r2(c25, false);
                    }
                }
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            for (int i64 = 0; i64 < size6; i64++) {
                mk7Var.getMediaDataController().w0(((Long) arrayList4.get(i64)).longValue());
            }
        }
        if (sp6Var != null) {
            int m = sp6Var.m();
            for (int i65 = 0; i65 < m; i65++) {
                oe2 oe2Var3 = (oe2) mk7Var.j1.f(sp6Var.j(i65));
                if (oe2Var3 != null) {
                    mk7Var.getAccountInstance();
                    oe2Var3.r(i2, (ArrayList) sp6Var.n(i65));
                }
            }
        }
        if (longSparseIntArray != null) {
            int size7 = longSparseIntArray.size();
            for (int i66 = 0; i66 < size7; i66++) {
                fha A2 = mk7Var.getSendMessagesHelper().A(longSparseIntArray.keyAt(i66));
                if (A2 != null) {
                    A2.b(longSparseIntArray.valueAt(i66));
                }
            }
        }
        if (sp6Var2 != null) {
            int i67 = 1;
            mk7Var.getNotificationCenter().k(ex7.y0, sp6Var2);
            int i68 = 0;
            for (int i69 = i6; i68 < i69; i69 = 3) {
                if (i68 == i67) {
                    sp6Var12 = mk7Var.E1;
                    i13 = 1;
                } else if (i68 == 2) {
                    sp6Var12 = mk7Var.G1;
                    i13 = 3;
                } else {
                    sp6Var12 = mk7Var.C1;
                    i13 = 0;
                }
                int m2 = sp6Var2.m();
                int i70 = 0;
                while (i70 < m2) {
                    long j21 = sp6Var2.j(i70);
                    ArrayList arrayList25 = (ArrayList) sp6Var12.f(j21);
                    sp6Var12.l(j21);
                    if (arrayList25 != null) {
                        d5d d5dVar = (d5d) sp6Var2.n(i70);
                        ArrayList arrayList26 = new ArrayList();
                        if ((d5dVar instanceof e5d) || (d5dVar instanceof f5d)) {
                            int size8 = arrayList25.size();
                            j = 0;
                            for (int i71 = 0; i71 < size8; i71++) {
                                ((dc7) arrayList25.get(i71)).k.media.webpage = d5dVar;
                                if (i71 == 0) {
                                    j = ((dc7) arrayList25.get(i71)).D0();
                                    zt5.S(((dc7) arrayList25.get(i71)).k);
                                }
                                arrayList26.add(((dc7) arrayList25.get(i71)).k);
                            }
                        } else {
                            sp6Var12.k(d5dVar.id, arrayList25);
                            j = 0;
                        }
                        if (!arrayList26.isEmpty()) {
                            mk7Var.getMessagesStorage().o1(mk7Var.getDownloadController().l(), i13, 0L, arrayList26, true);
                            ex7 notificationCenter3 = mk7Var.getNotificationCenter();
                            Object[] objArr3 = {Long.valueOf(j), arrayList25};
                            i14 = i3;
                            notificationCenter3.k(i14, objArr3);
                            i70++;
                            i3 = i14;
                        }
                    }
                    i14 = i3;
                    i70++;
                    i3 = i14;
                }
                i68++;
                i67 = 1;
            }
        }
        int i72 = i3;
        if (i8 != 0) {
            int i73 = 0;
            while (true) {
                sj7[] sj7VarArr = mk7Var.Q;
                if (i73 >= sj7VarArr.length) {
                    break;
                }
                sj7 sj7Var = sj7VarArr[i73];
                if (sj7Var != null && (sj7Var.g & i8) != 0) {
                    z2 = true;
                    break;
                }
                i73++;
            }
            if (!z2 && (i8 & 64) != 0 && mk7Var.m0()) {
                z2 = true;
            }
        }
        if (sp6Var3 != null) {
            int m3 = sp6Var3.m();
            boolean z23 = false;
            for (int i74 = 0; i74 < m3; i74++) {
                if (mk7Var.E5(0, sp6Var3.j(i74), (ArrayList) sp6Var3.n(i74))) {
                    z23 = true;
                }
            }
            if (mk7Var.p(arrayList5) || (!z23 && z2)) {
                mk7Var.m5(null);
            }
        } else {
            boolean p = mk7Var.p(arrayList5);
            if (!z2 && !p) {
                sp6Var10 = sp6Var4;
                z3 = false;
                if (sp6Var10 != null) {
                    int m4 = sp6Var10.m();
                    for (int i75 = 0; i75 < m4; i75++) {
                        mk7Var.E5(1, sp6Var10.j(i75), (ArrayList) sp6Var10.n(i75));
                    }
                }
                sp6Var11 = sp6Var5;
                if (sp6Var11 != null) {
                    int m5 = sp6Var11.m();
                    boolean z24 = z3;
                    int i76 = 0;
                    while (i76 < m5) {
                        long j22 = sp6Var11.j(i76);
                        ArrayList arrayList27 = (ArrayList) sp6Var11.n(i76);
                        int size9 = arrayList27.size();
                        SparseBooleanArray sparseBooleanArray = null;
                        int i77 = 0;
                        while (i77 < size9) {
                            dc7 dc7Var3 = (dc7) arrayList27.get(i77);
                            if (j22 > 0) {
                                if (sparseBooleanArray == null) {
                                    sparseBooleanArray = new SparseBooleanArray();
                                }
                                int j1 = dc7Var3.j1();
                                TLRPC.Message message3 = dc7Var3.k;
                                if (message3 == null) {
                                    i12 = m5;
                                } else {
                                    iic iicVar = message3.reactions;
                                    i12 = m5;
                                    if (iicVar != null) {
                                        for (int i78 = 0; i78 < iicVar.recent_reactions.size(); i78++) {
                                            if (iicVar.recent_reactions.get(i78).unread) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                sparseBooleanArray.put(j1, z4);
                                TLRPC.Message message4 = dc7Var3.k;
                                if ((message4 instanceof TLRPC.TL_messageService) && (message4.action instanceof yec) && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().processMessageUpdate(dc7Var3);
                                }
                            } else {
                                i12 = m5;
                            }
                            i77++;
                            m5 = i12;
                        }
                        int i79 = m5;
                        if (j22 > 0) {
                            N(j22, 0L, sparseBooleanArray, true);
                            mk7Var = this;
                        } else {
                            mk7Var = this;
                        }
                        ArrayList arrayList28 = (ArrayList) mk7Var.X.f(j22);
                        if (arrayList28 != null) {
                            for (int i80 = 0; i80 < arrayList28.size(); i80++) {
                                dc7 dc7Var4 = (dc7) arrayList28.get(i80);
                                int size10 = arrayList27.size();
                                for (int i81 = 0; i81 < size10; i81++) {
                                    dc7 dc7Var5 = (dc7) arrayList27.get(i81);
                                    if (dc7Var4.j1() == dc7Var5.j1()) {
                                        arrayList28.set(i80, dc7Var5);
                                        ukc ukcVar10 = dc7Var5.k.peer_id;
                                        if (ukcVar10 != null && ukcVar10.channel_id == 0) {
                                            mk7Var.a0.put(dc7Var5.j1(), dc7Var5);
                                        }
                                    } else if (dc7Var4.D0() == dc7Var5.D0() && (dc7Var4.k.action instanceof hgc) && (dc7Var = dc7Var4.C) != null && dc7Var.j1() == dc7Var5.j1()) {
                                        dc7Var4.C = dc7Var5;
                                        dc7Var4.r0(null, null);
                                    }
                                    z24 = true;
                                    break;
                                }
                            }
                        }
                        mk7Var.getMediaDataController().a1(arrayList27, j22, 0, 0L, null, 0, null);
                        mk7Var.getNotificationCenter().k(i72, Long.valueOf(j22), arrayList27, Boolean.FALSE);
                        i76++;
                        m5 = i79;
                        sp6Var11 = sp6Var5;
                    }
                    z3 = z24;
                }
                if (u74Var != null) {
                    int m6 = u74Var.a.c.m();
                    for (int i82 = 0; i82 < m6; i82++) {
                        mk7Var.getNotificationCenter().k(1, Long.valueOf(u74Var.a.c.j(i82)), u74Var.a.c.n(i82), Boolean.FALSE, Integer.valueOf(i5));
                    }
                    int m7 = u74Var.b.c.m();
                    for (int i83 = 0; i83 < m7; i83++) {
                        mk7Var.getNotificationCenter().k(i72, Long.valueOf(u74Var.b.c.j(i83)), u74Var.b.c.n(i83), Boolean.FALSE);
                    }
                }
                if (sp6Var6 != null) {
                    int m8 = sp6Var6.m();
                    for (int i84 = 0; i84 < m8; i84++) {
                        long j23 = sp6Var6.j(i84);
                        ArrayList arrayList29 = (ArrayList) sp6Var6.n(i84);
                        if (arrayList29 != null) {
                            ArrayList arrayList30 = new ArrayList(arrayList29.size());
                            int size11 = arrayList29.size();
                            int i85 = 0;
                            while (i85 < size11) {
                                Object obj2 = arrayList29.get(i85);
                                i85++;
                                arrayList30.add(Integer.valueOf((((Integer) obj2).intValue() & (-1879048193)) | 1610612736));
                            }
                            mk7Var.getNotificationCenter().k(ex7.v, arrayList30, Long.valueOf(-j23), Boolean.FALSE);
                        }
                    }
                }
                if (z3) {
                    i9 = 0;
                } else {
                    i9 = 0;
                    mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
                }
                if (z) {
                    i7 |= 64;
                }
                if (arrayList6 != null) {
                    i7 |= ex7.M1;
                }
                if (arrayList7 != null) {
                    int size12 = arrayList7.size();
                    for (int i86 = i9; i86 < size12; i86++) {
                        mk7Var.getMessagesStorage().V1((tyb) arrayList7.get(i86));
                    }
                }
                if (sp6Var7 != null && sp6Var8 == null && sp6Var9 == null) {
                    i11 = 2;
                    i10 = 1;
                } else {
                    i10 = 1;
                    i11 = 2;
                    mk7Var.getNotificationCenter().k(ex7.Q0, sp6Var7, sp6Var8, sp6Var9, Boolean.TRUE);
                }
                if (i7 != 0) {
                    ex7 notificationCenter4 = mk7Var.getNotificationCenter();
                    Object[] objArr4 = new Object[i10];
                    objArr4[0] = Integer.valueOf(i7);
                    notificationCenter4.k(i11, objArr4);
                }
                if (arrayList8 == null) {
                    zt5.z().M(arrayList8);
                    return;
                }
                return;
            }
            mk7Var.m5(null);
        }
        sp6Var10 = sp6Var4;
        z3 = true;
        if (sp6Var10 != null) {
        }
        sp6Var11 = sp6Var5;
        if (sp6Var11 != null) {
        }
        if (u74Var != null) {
        }
        if (sp6Var6 != null) {
        }
        if (z3) {
        }
        if (z) {
        }
        if (arrayList6 != null) {
        }
        if (arrayList7 != null) {
        }
        if (sp6Var7 != null) {
        }
        i10 = 1;
        i11 = 2;
        mk7Var.getNotificationCenter().k(ex7.Q0, sp6Var7, sp6Var8, sp6Var9, Boolean.TRUE);
        if (i7 != 0) {
        }
        if (arrayList8 == null) {
        }
    }

    public final void a4(int i, int i2, long j) {
        if (z21.a) {
            nu8.r(j, eu2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i3 = longSparseIntArray.get(j);
        if (i3 == 0) {
            i3 = getMessagesStorage().Q(j);
            if (i3 == 0) {
                i3 = 1;
            }
            longSparseIntArray.put(j, i3);
        }
        if (i3 + i2 == i) {
            if (z21.a) {
                ug4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cl7(messagesStorage, i, j, (byte) 5));
            return;
        }
        if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (z21.a) {
                ug4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            kk7 kk7Var = new kk7();
            kk7Var.pts = i;
            kk7Var.pts_count = i2;
            kk7Var.chat_id = j;
            sp6 sp6Var = this.S0;
            ArrayList arrayList = (ArrayList) sp6Var.f(j);
            if (arrayList == null) {
                arrayList = zt6.s(sp6Var, j);
            }
            arrayList.add(kk7Var);
        }
    }

    public final void a5(int i, long j) {
        l2d l2dVar;
        i6e i6eVar = new i6e();
        i6eVar.peer = n1(j);
        i6eVar.period = i;
        getConnectionsManager().sendRequest(i6eVar, new re7(this, (byte) 5));
        g0c g0cVar = (g0c) getMessagesController().W.f(j);
        if (g0cVar != null) {
            g0cVar.ttl_period = i;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new cl7(messagesStorage, i, j, (byte) 1));
        dxb dxbVar = null;
        if (j > 0) {
            l2dVar = c2(j);
            if (l2dVar != null) {
                l2dVar.ttl_period = i;
                l2dVar.flags |= TLObject.FLAG_14;
            }
        } else {
            dxb P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof exb;
                int i2 = P0.flags;
                if (z) {
                    P0.flags = i2 | 16777216;
                } else {
                    P0.flags = i2 | TLObject.FLAG_14;
                }
            }
            dxbVar = P0;
            l2dVar = null;
        }
        if (dxbVar != null) {
            ex7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ex7.V, dxbVar, 0, bool, bool);
        } else if (l2dVar != null) {
            getNotificationCenter().k(ex7.G0, Long.valueOf(j), l2dVar);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, so1 so1Var) {
        bzd bzdVar = new bzd();
        bzdVar.peer = n1(j);
        bzdVar.flags = 12;
        bzdVar.min_date = i;
        bzdVar.max_date = i2;
        bzdVar.revoke = z;
        getConnectionsManager().sendRequest(bzdVar, new xh7(this, j, i, i2, j2, z, so1Var));
    }

    public final ksb b1(long j) {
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

    public final k2d b2(Long l) {
        return l.longValue() == 0 ? t9f.h(this.currentAccount).f() : (k2d) this.d.get(l);
    }

    public final int b3(final long j, final long j2, final boolean z, boolean z2, final nbf nbfVar) {
        rvd rvdVar = new rvd();
        rvdVar.community = j1(j2);
        rvdVar.peer = n1(j);
        rvdVar.deleted = z;
        rvdVar.visible = !z2;
        rvdVar.hidden = z2;
        return getConnectionsManager().sendRequestTyped(rvdVar, new lc((byte) 0), new nbf() { // from class: wi7
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                bxb O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                mk7 mk7Var = mk7.this;
                long j3 = j;
                nbf nbfVar2 = nbfVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = mk7Var.O0(Long.valueOf(-j3))) != null) {
                    mk7Var.b3(j3, O0.linked_community_id, true, false, nbfVar2);
                    return;
                }
                boolean d = mob.d(psb.b, tLEnumObject);
                long j4 = j2;
                if (d) {
                    boolean z3 = z;
                    if (j3 > 0) {
                        k2d b2 = mk7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            b2.linked_community_id = z3 ? 0L : j4;
                            b2.flags2 = uvg.b(b2.flags2, TLObject.FLAG_21, !z3);
                        }
                    } else {
                        bxb O02 = mk7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            O02.linked_community_id = z3 ? 0L : j4;
                            O02.flags2 = uvg.b(O02.flags2, TLObject.FLAG_20, !z3);
                        }
                    }
                }
                mk7Var.h3(0, j4, true);
                nbfVar2.a(tLEnumObject, tL_error);
            }
        });
    }

    public final void b4(int i, int i2, int i3) {
        if (z21.a) {
            h50.q(i3, eu2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            if (messagesStorage.r + i3 == i) {
                if (z21.a) {
                    ug4.b("APPLY PTS");
                }
                getMessagesStorage().P1(i);
                cn7 messagesStorage2 = getMessagesStorage();
                cn7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.K();
                int i4 = messagesStorage3.w;
                cn7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.K();
                int i5 = messagesStorage4.r;
                cn7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.K();
                int i6 = messagesStorage5.n;
                cn7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.K();
                messagesStorage2.G1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            cn7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.K();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (z21.a) {
                    ug4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                kk7 kk7Var = new kk7();
                kk7Var.pts = i;
                kk7Var.pts_count = i3;
                this.b1.add(kk7Var);
            }
        }
    }

    public final void b5(sj7 sj7Var, boolean z) {
        if (sj7Var != null) {
            Integer valueOf = Integer.valueOf(sj7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = sj7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                P4();
                m5(null);
                getNotificationCenter().k(ex7.Q2, Integer.valueOf(sj7Var.a));
            }
        }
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
        g0c g0cVar;
        boolean[] zArr2;
        int i3;
        int i4;
        int i5 = i;
        kxd kxdVar = new kxd();
        kxdVar.folder_peers = new ArrayList<>();
        if (j == 0) {
            long e = getUserConfig().e();
            int size = arrayList.size();
            int i6 = 0;
            boolean z = false;
            int i7 = 0;
            boolean[] zArr3 = null;
            while (i6 < size) {
                long longValue = ((Long) arrayList.get(i6)).longValue();
                if ((gj3.y(longValue) || gj3.D(longValue) || gj3.B(longValue)) && !((i5 == 1 && (longValue == e || longValue == 777000 || K2(longValue, false))) || (g0cVar = (g0c) this.W.f(longValue)) == null)) {
                    g0cVar.folder_id = i5;
                    if (i2 > 0) {
                        g0cVar.pinned = true;
                        g0cVar.pinnedNum = i2;
                    } else {
                        g0cVar.pinned = false;
                        g0cVar.pinnedNum = 0;
                    }
                    if (zArr3 == null) {
                        boolean[] zArr4 = new boolean[1];
                        this.m0 = true;
                        r0(i5, zArr4);
                        zArr2 = zArr4;
                    } else {
                        zArr2 = zArr3;
                    }
                    if (gj3.B(longValue)) {
                        i3 = size;
                        int i8 = i5;
                        i4 = i6;
                        getMessagesStorage().N1(null, null, longValue, i8);
                        i5 = i8;
                    } else {
                        i3 = size;
                        i4 = i6;
                        s6c s6cVar = new s6c();
                        s6cVar.folder_id = i5;
                        s6cVar.peer = n1(longValue);
                        kxdVar.folder_peers.add(s6cVar);
                        i7 = s6cVar.getObjectSize() + i7;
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
            m5(null);
            getNotificationCenter().k(ex7.r, new Object[0]);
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
                    nativeByteBuffer2.writeInt32(kxdVar.folder_peers.size());
                    int size2 = kxdVar.folder_peers.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        kxdVar.folder_peers.get(i9).serializeToStream(nativeByteBuffer2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer = nativeByteBuffer2;
                    ug4.g(e, true);
                    nativeByteBuffer2 = nativeByteBuffer;
                    j2 = getMessagesStorage().B(nativeByteBuffer2);
                    zArr = zArr3;
                    if (!kxdVar.folder_peers.isEmpty()) {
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
            kxdVar.folder_peers = arrayList2;
            zArr = null;
            j2 = j;
        }
        if (!kxdVar.folder_peers.isEmpty()) {
            getConnectionsManager().sendRequest(kxdVar, new pe7(this, j2, (byte) 11));
            getMessagesStorage().N1(null, kxdVar.folder_peers, 0L, i5);
        }
        if (zArr != null) {
            return 0;
        }
        return zArr[0] ? 2 : 1;
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new ag7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final l2d c2(long j) {
        return (l2d) this.g1.f(j);
    }

    public final void c3(boolean z) {
        nm.r(this.F4);
        jj7 jj7Var = this.R2;
        if (z) {
            jj7Var.d(this.currentAccount, 0);
        }
        jj7Var.c(this.currentAccount, 0, new hi7(this, (byte) 1));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v28 org.telegram.messenger.support.LongSparseIntArray, still in use, count: 2, list:
          (r0v28 org.telegram.messenger.support.LongSparseIntArray) from 0x1c2b: IF  (r0v28 org.telegram.messenger.support.LongSparseIntArray) == (null org.telegram.messenger.support.LongSparseIntArray)  -> B:1278:0x1c2d A[HIDDEN]
          (r0v28 org.telegram.messenger.support.LongSparseIntArray) from 0x1c32: PHI (r0v7 org.telegram.messenger.support.LongSparseIntArray) = (r0v28 org.telegram.messenger.support.LongSparseIntArray) binds: [B:1277:0x1c2b] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Removed duplicated region for block: B:1027:0x16f6  */
    /* JADX WARN: Removed duplicated region for block: B:1045:0x170e  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x175d  */
    /* JADX WARN: Removed duplicated region for block: B:1068:0x176f  */
    /* JADX WARN: Removed duplicated region for block: B:1071:0x177f  */
    /* JADX WARN: Removed duplicated region for block: B:1074:0x1789  */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x1795  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x1763  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x17c1  */
    /* JADX WARN: Removed duplicated region for block: B:1089:0x17c7  */
    /* JADX WARN: Removed duplicated region for block: B:1092:0x17d2  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x182d  */
    /* JADX WARN: Removed duplicated region for block: B:1126:0x188f  */
    /* JADX WARN: Removed duplicated region for block: B:1133:0x18bc  */
    /* JADX WARN: Removed duplicated region for block: B:1135:0x18c7  */
    /* JADX WARN: Removed duplicated region for block: B:1138:0x18d9  */
    /* JADX WARN: Removed duplicated region for block: B:1146:0x191b  */
    /* JADX WARN: Removed duplicated region for block: B:1154:0x195b  */
    /* JADX WARN: Removed duplicated region for block: B:1159:0x1933  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x1906  */
    /* JADX WARN: Removed duplicated region for block: B:1174:0x190d  */
    /* JADX WARN: Removed duplicated region for block: B:1175:0x18cd  */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x18bf  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x15f7  */
    /* JADX WARN: Removed duplicated region for block: B:872:0x14f5  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x1503  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x15ca  */
    /* JADX WARN: Removed duplicated region for block: B:963:0x15fc  */
    /* JADX WARN: Removed duplicated region for block: B:984:0x166a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c4(java.util.ArrayList r110, final java.util.ArrayList r111, final java.util.ArrayList r112, boolean r113, final int r114) {
        /*
            Method dump skipped, instructions count: 7703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mk7.c4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void c5(long j, long j2) {
        this.d4.edit().putLong(zt6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void d(int i, g0c g0cVar) {
        if (H2(g0cVar.id)) {
            return;
        }
        int i2 = g0cVar instanceof s0c ? 0 : g0cVar.folder_id;
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(g0cVar);
            return;
        }
        if (i != -2) {
            arrayList.add(i, g0cVar);
        } else if (arrayList.isEmpty() || !(arrayList.get(0) instanceof s0c)) {
            arrayList.add(0, g0cVar);
        } else {
            arrayList.add(1, g0cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final long j, g8c g8cVar, boolean z, final vg1 vg1Var) {
        yyd yydVar;
        bxb O0 = O0(Long.valueOf(j));
        final boolean z2 = (g8cVar instanceof q8c) && faf.D(getMessagesController().b2(Long.valueOf(g8cVar.user_id)));
        final boolean T = qe2.T(O0);
        if (!T) {
            yyd yydVar2 = new yyd();
            yydVar2.chat_id = j;
            yydVar2.user_id = t1(g8cVar);
            yydVar2.revoke_history = true;
            yydVar = yydVar2;
        } else if (z2) {
            boolean z3 = O0.creator;
            ytd ytdVar = new ytd();
            ytdVar.channel = k1(O0);
            yydVar = ytdVar;
        } else {
            ftd ftdVar = new ftd();
            ftdVar.channel = k1(O0);
            ftdVar.participant = g8cVar;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
            ftdVar.banned_rights = tL_chatBannedRights;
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
            yydVar = ftdVar;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(yydVar, new RequestDelegate() { // from class: bj7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    mk7 mk7Var = mk7.this;
                    mk7Var.d4((y1d) tLObject, false);
                    if (T && !z2) {
                        nm.i3(new ki7(mk7Var, j, (byte) 22), 1000L);
                    }
                    vg1 vg1Var2 = vg1Var;
                    if (vg1Var2 != null) {
                        nm.h3(vg1Var2);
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
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new qh7((Object) messagesStorage, i, (Object) arrayList, (Object) countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (arrayList.size() != 2) {
            return encryptedChat;
        }
        TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
        k2d k2dVar = (k2d) arrayList.get(1);
        k4(encryptedChat2, false);
        n4(k2dVar, true, false);
        return encryptedChat2;
    }

    public final void d3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cm7(messagesStorage, j, (byte) 6));
            return;
        }
        utd utdVar = new utd();
        utdVar.channel = j1(j);
        utdVar.limit = 100;
        byte b = 0;
        utdVar.filter = new wwb(b);
        getConnectionsManager().sendRequest(utdVar, new pe7(this, j, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:305:0x05ff, code lost:
    
        if (r3.w == r36.seq_start) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0623, code lost:
    
        if (z21.a == false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0625, code lost:
    
        if (r2 == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0627, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updatesCombined, seq: ");
        r3 = r0.getMessagesStorage();
        r3.K();
        r2.append(r3.w);
        r2.append(r10);
        h50.q(r36.seq_start, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0643, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updates, seq: ");
        r3 = r0.getMessagesStorage();
        r3.K();
        r2.append(r3.w);
        r2.append(r10);
        h50.q(r36.seq, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0660, code lost:
    
        if (r0.d2 != false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0668, code lost:
    
        if (r0.d1 == 0) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0677, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r0.d1) <= 1500) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0679, code lost:
    
        r9 = r1;
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0682, code lost:
    
        if (r0.d1 != 0) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0684, code lost:
    
        r0.d1 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x068c, code lost:
    
        if (z21.a == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x068e, code lost:
    
        ug4.b("add TL_updates/Combined to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0693, code lost:
    
        r0.a1.add(r36);
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x061f, code lost:
    
        if (r4 != r3.w) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x048e, code lost:
    
        r0 = r9.pts_count + r2;
        r3 = r9.pts;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0493, code lost:
    
        if (r0 != r3) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0495, code lost:
    
        r0 = r35;
        r20 = r2;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x04a8, code lost:
    
        if (r0.c4(r9.updates, r36.users, r36.chats, false, r36.date) != false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x04ac, code lost:
    
        if (z21.a == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x04ae, code lost:
    
        ug4.b("need get channel diff inner TL_updates, channel_id = " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x04bf, code lost:
    
        if (r13 != null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x04c1, code lost:
    
        r13 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x04d0, code lost:
    
        if (r13.contains(java.lang.Long.valueOf(r11)) != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x04d2, code lost:
    
        r13.add(java.lang.Long.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x04db, code lost:
    
        r8.put(r11, r9.pts);
        r1 = r0.getMessagesStorage();
        r1.a.b(new cl7(r1, r9.pts, r11, 5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x04fc, code lost:
    
        r0 = r35;
        r20 = r2;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0502, code lost:
    
        if (r2 == r3) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0506, code lost:
    
        if (z21.a == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0508, code lost:
    
        ug4.b(r1 + " need get channel diff, pts: " + r2 + r10 + r9.pts + " count = " + r9.pts_count + " channelId = " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0537, code lost:
    
        r1 = r0.T0;
        r2 = r1.get(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x054b, code lost:
    
        if (((java.lang.Boolean) r0.V0.g(r11, java.lang.Boolean.FALSE)).booleanValue() != false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0551, code lost:
    
        if (r2 == 0) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x055e, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r2) <= 1500) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0560, code lost:
    
        if (r13 != null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0562, code lost:
    
        r13 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0571, code lost:
    
        if (r13.contains(java.lang.Long.valueOf(r11)) != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0573, code lost:
    
        r13.add(java.lang.Long.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x0580, code lost:
    
        if (r2 != 0) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0582, code lost:
    
        r1.put(r11, java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x058b, code lost:
    
        if (z21.a == false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x058d, code lost:
    
        ug4.b("add to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0590, code lost:
    
        r1 = r19;
        r2 = (java.util.ArrayList) r1.f(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0598, code lost:
    
        if (r2 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x059a, code lost:
    
        r2 = zt6.s(r1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x059e, code lost:
    
        r2.add(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0846 A[EDGE_INSN: B:101:0x0846->B:102:0x0846 BREAK  A[LOOP:2: B:80:0x0805->B:89:0x0843], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05ca A[LOOP:5: B:272:0x0192->B:298:0x05ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05df A[EDGE_INSN: B:299:0x05df->B:300:0x05df BREAK  A[LOOP:5: B:272:0x0192->B:298:0x05ca], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x048a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x080d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d4(y1d y1dVar, boolean z) {
        String str;
        sp6 sp6Var;
        ArrayList arrayList;
        long j;
        k2d k2dVar;
        bxb bxbVar;
        boolean z2;
        long j2;
        sp6 sp6Var2;
        boolean z3;
        k2d k2dVar2;
        boolean z4;
        String str2;
        k2d k2dVar3;
        bxb bxbVar2;
        boolean z6;
        byte b;
        boolean z7;
        boolean z8;
        h3d h3dVar;
        int i;
        bxb O0;
        int i2;
        sp6 sp6Var3;
        ArrayList arrayList2;
        boolean z9;
        String str3;
        sp6 sp6Var4;
        int i3;
        sp6 sp6Var5;
        long j3;
        boolean z10;
        d2d d2dVar;
        long j4;
        rvc rvcVar;
        int X1;
        int Y1;
        long j5;
        boolean z11;
        long j6;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        mk7 mk7Var = this;
        boolean z12 = y1dVar instanceof d2d;
        byte b2 = 7;
        byte b3 = 0;
        int i4 = 1;
        if (z12 || (y1dVar instanceof e2d)) {
            int i5 = 0;
            boolean z13 = false;
            while (i5 < y1dVar.updates.size()) {
                rvc rvcVar2 = y1dVar.updates.get(i5);
                if (rvcVar2 instanceof nyc) {
                    mk7Var.getMessagesStorage().a.b(new y57(mk7Var, (nyc) rvcVar2, b2));
                    y1dVar.updates.remove(i5);
                    i5--;
                    z13 = true;
                }
                i5++;
            }
            if (z13) {
                mk7Var.getMessagesStorage().a.b(new cj7(mk7Var, y1dVar, z, b3));
                return;
            }
        }
        boolean z14 = y1dVar instanceof z1d;
        sp6 sp6Var6 = mk7Var.S0;
        if (!z14) {
            boolean z15 = y1dVar instanceof a2d;
            ArrayList arrayList6 = mk7Var.b1;
            String str4 = " ";
            if (z15) {
                str = " ";
                sp6Var = sp6Var6;
                arrayList = arrayList6;
                j = y1dVar.from_id;
            } else if (y1dVar instanceof b2d) {
                j = y1dVar.user_id;
                str = " ";
                sp6Var = sp6Var6;
                arrayList = arrayList6;
            } else {
                boolean z16 = y1dVar instanceof e2d;
                LongSparseIntArray longSparseIntArray = mk7Var.U0;
                if (z16 || z12) {
                    int i6 = 0;
                    sp6 sp6Var7 = null;
                    while (i6 < y1dVar.chats.size()) {
                        bxb bxbVar3 = y1dVar.chats.get(i6);
                        if ((bxbVar3 instanceof fzb) && bxbVar3.min) {
                            arrayList5 = arrayList6;
                            bxb O02 = mk7Var.O0(Long.valueOf(bxbVar3.id));
                            if (O02 == null || O02.min) {
                                O02 = mk7Var.getMessagesStorage().S(y1dVar.chat_id);
                                mk7Var.f4(O02, true);
                            }
                            if (O02 == null || O02.min) {
                                if (sp6Var7 == null) {
                                    sp6Var7 = new sp6();
                                }
                                sp6Var7.k(bxbVar3.id, bxbVar3);
                            }
                        } else {
                            arrayList5 = arrayList6;
                        }
                        i6++;
                        arrayList6 = arrayList5;
                    }
                    ArrayList arrayList7 = arrayList6;
                    if (sp6Var7 != null) {
                        for (int i7 = 0; i7 < y1dVar.updates.size(); i7++) {
                            rvc rvcVar3 = y1dVar.updates.get(i7);
                            if (rvcVar3 instanceof wyc) {
                                long j7 = ((wyc) rvcVar3).message.peer_id.channel_id;
                                if (sp6Var7.h(j7) >= 0) {
                                    if (z21.a) {
                                        ug4.b("need get diff because of min channel " + j7);
                                    }
                                    i2 = 1;
                                    if (i2 != 0) {
                                        mk7Var.getMessagesStorage().s1(y1dVar.users, y1dVar.chats, true, true);
                                        Collections.sort(y1dVar.updates, mk7Var.B4);
                                        int i8 = i2;
                                        z9 = false;
                                        arrayList2 = null;
                                        while (true) {
                                            if (y1dVar.updates.size() <= 0) {
                                                str3 = str4;
                                                sp6Var4 = sp6Var6;
                                                i3 = i8;
                                                break;
                                            }
                                            rvc rvcVar4 = y1dVar.updates.get(b3);
                                            if (Z1(rvcVar4) != 0) {
                                                str3 = str4;
                                                sp6Var5 = sp6Var6;
                                                i3 = i8;
                                                ArrayList arrayList8 = arrayList7;
                                                long j8 = 0;
                                                if (Z1(rvcVar4) != 1) {
                                                    long j9 = 0;
                                                    if (Z1(rvcVar4) != 2) {
                                                        sp6Var4 = sp6Var5;
                                                        break;
                                                    }
                                                    long W1 = W1(rvcVar4);
                                                    int i9 = longSparseIntArray.get(W1);
                                                    if (i9 == 0) {
                                                        i9 = mk7Var.getMessagesStorage().Q(W1);
                                                        if (i9 == 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                if (i10 >= y1dVar.chats.size()) {
                                                                    j5 = W1;
                                                                    z11 = false;
                                                                    break;
                                                                }
                                                                bxb bxbVar4 = y1dVar.chats.get(i10);
                                                                j5 = W1;
                                                                if (bxbVar4.id == j5) {
                                                                    mk7Var.p3(j9, bxbVar4);
                                                                    z11 = true;
                                                                    break;
                                                                } else {
                                                                    i10++;
                                                                    W1 = j5;
                                                                    j9 = 0;
                                                                }
                                                            }
                                                            z10 = z11;
                                                            j3 = j5;
                                                            d2dVar = new d2d();
                                                            d2dVar.updates.add(rvcVar4);
                                                            d2dVar.pts = X1(rvcVar4);
                                                            d2dVar.pts_count = Y1(rvcVar4);
                                                            while (true) {
                                                                if (1 < y1dVar.updates.size()) {
                                                                    j4 = j3;
                                                                    break;
                                                                }
                                                                rvcVar = y1dVar.updates.get(1);
                                                                X1 = X1(rvcVar);
                                                                Y1 = Y1(rvcVar);
                                                                j4 = j3;
                                                                if (Z1(rvcVar) != 2 || j4 != W1(rvcVar) || d2dVar.pts + Y1 != X1) {
                                                                    break;
                                                                }
                                                                d2dVar.updates.add(rvcVar);
                                                                d2dVar.pts = X1;
                                                                d2dVar.pts_count += Y1;
                                                                y1dVar.updates.remove(1);
                                                                j3 = j4;
                                                            }
                                                            mk7Var = this;
                                                            arrayList7 = arrayList8;
                                                            sp6Var4 = sp6Var5;
                                                            long j10 = j4;
                                                            if (z21.a) {
                                                                ug4.b("need load unknown channel = " + j10);
                                                            }
                                                            i8 = i3;
                                                            if (y1dVar.updates.size() > 0) {
                                                            }
                                                        } else {
                                                            j3 = W1;
                                                            longSparseIntArray.put(j3, i9);
                                                        }
                                                    } else {
                                                        j3 = W1;
                                                    }
                                                    z10 = false;
                                                    d2dVar = new d2d();
                                                    d2dVar.updates.add(rvcVar4);
                                                    d2dVar.pts = X1(rvcVar4);
                                                    d2dVar.pts_count = Y1(rvcVar4);
                                                    while (true) {
                                                        if (1 < y1dVar.updates.size()) {
                                                        }
                                                        d2dVar.updates.add(rvcVar);
                                                        d2dVar.pts = X1;
                                                        d2dVar.pts_count += Y1;
                                                        y1dVar.updates.remove(1);
                                                        j3 = j4;
                                                    }
                                                    mk7Var = this;
                                                    arrayList7 = arrayList8;
                                                    sp6Var4 = sp6Var5;
                                                    long j102 = j4;
                                                    if (z21.a) {
                                                    }
                                                    i8 = i3;
                                                    if (y1dVar.updates.size() > 0) {
                                                    }
                                                } else {
                                                    d2d d2dVar2 = new d2d();
                                                    d2dVar2.updates.add(rvcVar4);
                                                    d2dVar2.pts = rvcVar4 instanceof xyc ? ((xyc) rvcVar4).qts : 0;
                                                    while (true) {
                                                        if (1 >= y1dVar.updates.size()) {
                                                            j6 = j8;
                                                            break;
                                                        }
                                                        rvc rvcVar5 = y1dVar.updates.get(1);
                                                        int i11 = rvcVar5 instanceof xyc ? ((xyc) rvcVar5).qts : 0;
                                                        j6 = j8;
                                                        if (Z1(rvcVar5) != 1 || d2dVar2.pts + 1 != i11) {
                                                            break;
                                                        }
                                                        d2dVar2.updates.add(rvcVar5);
                                                        d2dVar2.pts = i11;
                                                        y1dVar.updates.remove(1);
                                                        j8 = j6;
                                                    }
                                                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                                                    messagesStorage.K();
                                                    if (messagesStorage.s != 0) {
                                                        cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                                                        messagesStorage2.K();
                                                        if (d2dVar2.updates.size() + messagesStorage2.s != d2dVar2.pts) {
                                                            cn7 messagesStorage3 = mk7Var.getMessagesStorage();
                                                            messagesStorage3.K();
                                                            if (messagesStorage3.r != d2dVar2.pts) {
                                                                if (z21.a) {
                                                                    StringBuilder sb = new StringBuilder();
                                                                    sb.append(rvcVar4);
                                                                    sb.append(" need get diff, qts: ");
                                                                    cn7 messagesStorage4 = mk7Var.getMessagesStorage();
                                                                    messagesStorage4.K();
                                                                    sb.append(messagesStorage4.s);
                                                                    sb.append(str3);
                                                                    h50.q(d2dVar2.pts, sb);
                                                                }
                                                                if (mk7Var.d2 || mk7Var.f1 == j6 || Math.abs(System.currentTimeMillis() - mk7Var.f1) <= 1500) {
                                                                    if (mk7Var.f1 == j6) {
                                                                        mk7Var.f1 = System.currentTimeMillis();
                                                                    }
                                                                    if (z21.a) {
                                                                        ug4.b("add to queue");
                                                                    }
                                                                    mk7Var.c1.add(d2dVar2);
                                                                } else {
                                                                    arrayList3 = arrayList8;
                                                                    i8 = 1;
                                                                    arrayList7 = arrayList3;
                                                                    sp6Var4 = sp6Var5;
                                                                    if (y1dVar.updates.size() > 0) {
                                                                        break;
                                                                    }
                                                                    y1dVar.updates.remove(0);
                                                                    sp6Var6 = sp6Var4;
                                                                    b3 = 0;
                                                                    str4 = str3;
                                                                    i4 = 1;
                                                                }
                                                            }
                                                            arrayList3 = arrayList8;
                                                            i8 = i3;
                                                            arrayList7 = arrayList3;
                                                            sp6Var4 = sp6Var5;
                                                            if (y1dVar.updates.size() > 0) {
                                                            }
                                                        }
                                                    }
                                                    arrayList3 = arrayList8;
                                                    mk7Var.c4(d2dVar2.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                                                    mk7Var.getMessagesStorage().Q1(d2dVar2.pts);
                                                    i8 = i3;
                                                    z9 = true;
                                                    arrayList7 = arrayList3;
                                                    sp6Var4 = sp6Var5;
                                                    if (y1dVar.updates.size() > 0) {
                                                    }
                                                }
                                            } else {
                                                d2d d2dVar3 = new d2d();
                                                d2dVar3.updates.add(rvcVar4);
                                                d2dVar3.pts = X1(rvcVar4);
                                                d2dVar3.pts_count = Y1(rvcVar4);
                                                while (i4 < y1dVar.updates.size()) {
                                                    rvc rvcVar6 = y1dVar.updates.get(i4);
                                                    int X12 = X1(rvcVar6);
                                                    int Y12 = Y1(rvcVar6);
                                                    if (Z1(rvcVar6) != 0 || d2dVar3.pts + Y12 != X12) {
                                                        break;
                                                    }
                                                    d2dVar3.updates.add(rvcVar6);
                                                    d2dVar3.pts = X12;
                                                    d2dVar3.pts_count += Y12;
                                                    y1dVar.updates.remove(i4);
                                                }
                                                cn7 messagesStorage5 = mk7Var.getMessagesStorage();
                                                messagesStorage5.K();
                                                if (messagesStorage5.r + d2dVar3.pts_count == d2dVar3.pts) {
                                                    sp6Var5 = sp6Var6;
                                                    str3 = str4;
                                                    i3 = i8;
                                                    if (mk7Var.c4(d2dVar3.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date)) {
                                                        mk7Var.getMessagesStorage().P1(d2dVar3.pts);
                                                        arrayList4 = arrayList7;
                                                    } else {
                                                        if (z21.a) {
                                                            StringBuilder sb2 = new StringBuilder("need get diff inner TL_updates, pts: ");
                                                            cn7 messagesStorage6 = mk7Var.getMessagesStorage();
                                                            messagesStorage6.K();
                                                            sb2.append(messagesStorage6.r);
                                                            sb2.append(str3);
                                                            h50.q(y1dVar.seq, sb2);
                                                        }
                                                        arrayList4 = arrayList7;
                                                        i3 = 1;
                                                    }
                                                } else {
                                                    str3 = str4;
                                                    sp6Var5 = sp6Var6;
                                                    i3 = i8;
                                                    cn7 messagesStorage7 = mk7Var.getMessagesStorage();
                                                    messagesStorage7.K();
                                                    if (messagesStorage7.r != d2dVar3.pts) {
                                                        if (z21.a) {
                                                            StringBuilder sb3 = new StringBuilder();
                                                            sb3.append(rvcVar4);
                                                            sb3.append(" need get diff, pts: ");
                                                            cn7 messagesStorage8 = mk7Var.getMessagesStorage();
                                                            messagesStorage8.K();
                                                            sb3.append(messagesStorage8.r);
                                                            sb3.append(str3);
                                                            sb3.append(d2dVar3.pts);
                                                            sb3.append(" count = ");
                                                            h50.q(d2dVar3.pts_count, sb3);
                                                        }
                                                        if (mk7Var.d2 || mk7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - mk7Var.e1) <= 1500) {
                                                            if (mk7Var.e1 == 0) {
                                                                mk7Var.e1 = System.currentTimeMillis();
                                                            }
                                                            if (z21.a) {
                                                                ug4.b("add to queue");
                                                            }
                                                            arrayList4 = arrayList7;
                                                            arrayList4.add(d2dVar3);
                                                        }
                                                        arrayList4 = arrayList7;
                                                        i3 = 1;
                                                    }
                                                    arrayList4 = arrayList7;
                                                }
                                                arrayList7 = arrayList4;
                                            }
                                            sp6Var4 = sp6Var5;
                                            i8 = i3;
                                            if (y1dVar.updates.size() > 0) {
                                            }
                                        }
                                        i8 = i3;
                                        boolean z17 = y1dVar instanceof e2d;
                                        if (z17) {
                                            cn7 messagesStorage9 = mk7Var.getMessagesStorage();
                                            messagesStorage9.K();
                                            if (messagesStorage9.w + 1 != y1dVar.seq_start) {
                                                cn7 messagesStorage10 = mk7Var.getMessagesStorage();
                                                messagesStorage10.K();
                                            }
                                            sp6Var3 = sp6Var4;
                                            mk7Var.c4(y1dVar.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                                            if (y1dVar.seq != 0) {
                                                if (y1dVar.date != 0) {
                                                    mk7Var.getMessagesStorage().O1(y1dVar.date);
                                                }
                                                mk7Var.getMessagesStorage().R1(y1dVar.seq);
                                            }
                                            i4 = i8;
                                        } else {
                                            cn7 messagesStorage11 = mk7Var.getMessagesStorage();
                                            messagesStorage11.K();
                                            int i12 = messagesStorage11.w + 1;
                                            int i13 = y1dVar.seq;
                                            if (i12 != i13 && i13 != 0) {
                                                cn7 messagesStorage12 = mk7Var.getMessagesStorage();
                                                messagesStorage12.K();
                                            }
                                            sp6Var3 = sp6Var4;
                                            mk7Var.c4(y1dVar.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                                            if (y1dVar.seq != 0) {
                                            }
                                            i4 = i8;
                                        }
                                        mk7Var.getSecretChatHelper().m();
                                        if (!z) {
                                            int i14 = 0;
                                            while (i14 < sp6Var2.m()) {
                                                sp6 sp6Var8 = sp6Var2;
                                                long j11 = sp6Var8.j(i14);
                                                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j11))) {
                                                    mk7Var.U3(0, j11);
                                                } else {
                                                    mk7Var.K0(j11);
                                                }
                                                i14++;
                                                sp6Var2 = sp6Var8;
                                            }
                                            if (i4 != 0) {
                                                mk7Var.Z0();
                                            } else {
                                                for (int i15 = 0; i15 < 3; i15++) {
                                                    mk7Var.e4(i15, 0);
                                                }
                                            }
                                        }
                                        if (z8) {
                                            j4e j4eVar = new j4e();
                                            cn7 messagesStorage13 = mk7Var.getMessagesStorage();
                                            messagesStorage13.K();
                                            j4eVar.max_qts = messagesStorage13.s;
                                            mk7Var.getConnectionsManager().sendRequest(j4eVar, null);
                                        }
                                        if (b3 != 0) {
                                            nm.h3(new ei7(mk7Var, (byte) 14));
                                        }
                                        cn7 messagesStorage14 = mk7Var.getMessagesStorage();
                                        cn7 messagesStorage15 = mk7Var.getMessagesStorage();
                                        messagesStorage15.K();
                                        int i16 = messagesStorage15.w;
                                        cn7 messagesStorage16 = mk7Var.getMessagesStorage();
                                        messagesStorage16.K();
                                        int i17 = messagesStorage16.r;
                                        cn7 messagesStorage17 = mk7Var.getMessagesStorage();
                                        messagesStorage17.K();
                                        int i18 = messagesStorage17.n;
                                        cn7 messagesStorage18 = mk7Var.getMessagesStorage();
                                        messagesStorage18.K();
                                        messagesStorage14.G1(i16, i17, i18, messagesStorage18.s);
                                    }
                                    sp6Var3 = sp6Var6;
                                    i4 = i2;
                                    arrayList2 = null;
                                    z9 = false;
                                    sp6Var2 = sp6Var3;
                                    z8 = z9;
                                    b3 = 0;
                                    mk7Var.getSecretChatHelper().m();
                                    if (!z) {
                                    }
                                    if (z8) {
                                    }
                                    if (b3 != 0) {
                                    }
                                    cn7 messagesStorage142 = mk7Var.getMessagesStorage();
                                    cn7 messagesStorage152 = mk7Var.getMessagesStorage();
                                    messagesStorage152.K();
                                    int i162 = messagesStorage152.w;
                                    cn7 messagesStorage162 = mk7Var.getMessagesStorage();
                                    messagesStorage162.K();
                                    int i172 = messagesStorage162.r;
                                    cn7 messagesStorage172 = mk7Var.getMessagesStorage();
                                    messagesStorage172.K();
                                    int i182 = messagesStorage172.n;
                                    cn7 messagesStorage182 = mk7Var.getMessagesStorage();
                                    messagesStorage182.K();
                                    messagesStorage142.G1(i162, i172, i182, messagesStorage182.s);
                                }
                            }
                        }
                    }
                    i2 = 0;
                    if (i2 != 0) {
                    }
                    sp6Var2 = sp6Var3;
                    z8 = z9;
                    b3 = 0;
                    mk7Var.getSecretChatHelper().m();
                    if (!z) {
                    }
                    if (z8) {
                    }
                    if (b3 != 0) {
                    }
                    cn7 messagesStorage1422 = mk7Var.getMessagesStorage();
                    cn7 messagesStorage1522 = mk7Var.getMessagesStorage();
                    messagesStorage1522.K();
                    int i1622 = messagesStorage1522.w;
                    cn7 messagesStorage1622 = mk7Var.getMessagesStorage();
                    messagesStorage1622.K();
                    int i1722 = messagesStorage1622.r;
                    cn7 messagesStorage1722 = mk7Var.getMessagesStorage();
                    messagesStorage1722.K();
                    int i1822 = messagesStorage1722.n;
                    cn7 messagesStorage1822 = mk7Var.getMessagesStorage();
                    messagesStorage1822.K();
                    messagesStorage1422.G1(i1622, i1722, i1822, messagesStorage1822.s);
                }
                if (y1dVar instanceof f2d) {
                    if (z21.a) {
                        ug4.b("need get diff TL_updatesTooLong");
                    }
                    z8 = false;
                    sp6Var2 = sp6Var6;
                    arrayList2 = null;
                    mk7Var.getSecretChatHelper().m();
                    if (!z) {
                    }
                    if (z8) {
                    }
                    if (b3 != 0) {
                    }
                    cn7 messagesStorage14222 = mk7Var.getMessagesStorage();
                    cn7 messagesStorage15222 = mk7Var.getMessagesStorage();
                    messagesStorage15222.K();
                    int i16222 = messagesStorage15222.w;
                    cn7 messagesStorage16222 = mk7Var.getMessagesStorage();
                    messagesStorage16222.K();
                    int i17222 = messagesStorage16222.r;
                    cn7 messagesStorage17222 = mk7Var.getMessagesStorage();
                    messagesStorage17222.K();
                    int i18222 = messagesStorage17222.n;
                    cn7 messagesStorage18222 = mk7Var.getMessagesStorage();
                    messagesStorage18222.K();
                    messagesStorage14222.G1(i16222, i17222, i18222, messagesStorage18222.s);
                }
                if (y1dVar instanceof lk7) {
                    mk7Var.getMessagesStorage().R1(y1dVar.seq);
                } else if (y1dVar instanceof kk7) {
                    long j12 = y1dVar.chat_id;
                    if (j12 != 0) {
                        longSparseIntArray.put(j12, y1dVar.pts);
                        cn7 messagesStorage19 = mk7Var.getMessagesStorage();
                        messagesStorage19.a.b(new cl7(messagesStorage19, y1dVar.pts, y1dVar.chat_id, (byte) 5));
                    } else {
                        mk7Var.getMessagesStorage().P1(y1dVar.pts);
                    }
                }
            }
            long j13 = j;
            k2d b22 = mk7Var.b2(Long.valueOf(j13));
            ug4.b("update message short userId = " + j13);
            if (b22 == null || b22.min) {
                b22 = mk7Var.getMessagesStorage().l0(j13);
                if (b22 != null && b22.min) {
                    b22 = null;
                }
                mk7Var.n4(b22, true, false);
            }
            zhc zhcVar = y1dVar.fwd_from;
            if (zhcVar != null) {
                ukc ukcVar = zhcVar.from_id;
                if (ukcVar instanceof llc) {
                    k2dVar = mk7Var.b2(Long.valueOf(ukcVar.user_id));
                    if (k2dVar == null) {
                        k2dVar = mk7Var.getMessagesStorage().l0(y1dVar.fwd_from.from_id.user_id);
                        mk7Var.n4(k2dVar, true, false);
                    }
                    bxbVar = null;
                } else {
                    if (ukcVar instanceof hlc) {
                        O0 = mk7Var.O0(Long.valueOf(ukcVar.channel_id));
                        if (O0 == null) {
                            O0 = mk7Var.getMessagesStorage().S(y1dVar.fwd_from.from_id.channel_id);
                            mk7Var.f4(O0, true);
                        }
                    } else if (ukcVar instanceof jlc) {
                        O0 = mk7Var.O0(Long.valueOf(ukcVar.chat_id));
                        if (O0 == null) {
                            O0 = mk7Var.getMessagesStorage().S(y1dVar.fwd_from.from_id.chat_id);
                            mk7Var.f4(O0, true);
                        }
                    }
                    bxbVar = O0;
                    k2dVar = null;
                }
                z2 = true;
                j2 = y1dVar.via_bot_id;
                if (j2 == 0) {
                    k2dVar2 = mk7Var.b2(Long.valueOf(j2));
                    if (k2dVar2 == null) {
                        sp6Var2 = sp6Var;
                        k2dVar2 = mk7Var.getMessagesStorage().l0(y1dVar.via_bot_id);
                        mk7Var.n4(k2dVar2, true, false);
                    } else {
                        sp6Var2 = sp6Var;
                    }
                    z3 = true;
                } else {
                    sp6Var2 = sp6Var;
                    z3 = false;
                    k2dVar2 = null;
                }
                z4 = y1dVar instanceof b2d;
                if (z4) {
                    str2 = " count = ";
                    bxb O03 = mk7Var.O0(Long.valueOf(y1dVar.chat_id));
                    if (O03 == null) {
                        k2dVar3 = k2dVar;
                        bxbVar2 = bxbVar;
                        O03 = mk7Var.getMessagesStorage().S(y1dVar.chat_id);
                        mk7Var.f4(O03, true);
                    } else {
                        k2dVar3 = k2dVar;
                        bxbVar2 = bxbVar;
                    }
                    z6 = O03 == null || b22 == null || (z2 && k2dVar3 == null && bxbVar2 == null) || (z3 && k2dVar2 == null);
                } else {
                    z6 = b22 == null || (z2 && k2dVar == null && bxbVar == null) || (z3 && k2dVar2 == null);
                    str2 = " count = ";
                }
                if (!z6 && !y1dVar.entities.isEmpty()) {
                    i = 0;
                    while (true) {
                        if (i < y1dVar.entities.size()) {
                            break;
                        }
                        TLRPC.MessageEntity messageEntity = y1dVar.entities.get(i);
                        if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            long j14 = ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id;
                            k2d b23 = mk7Var.b2(Long.valueOf(j14));
                            if (b23 == null || b23.min) {
                                k2d l0 = mk7Var.getMessagesStorage().l0(j14);
                                if (l0 != null && l0.min) {
                                    l0 = null;
                                }
                                if (l0 == null) {
                                    z6 = true;
                                    break;
                                }
                                mk7Var.n4(b22, true, false);
                            }
                        }
                        i++;
                    }
                }
                if (!y1dVar.out || b22 == null || (h3dVar = b22.status) == null || h3dVar.expires > 0 || Math.abs(mk7Var.getConnectionsManager().getCurrentTime() - y1dVar.date) >= 30) {
                    b = 0;
                } else {
                    mk7Var.f0.put(Long.valueOf(b22.id), Integer.valueOf(y1dVar.date));
                    b = 1;
                }
                if (z6) {
                    cn7 messagesStorage20 = mk7Var.getMessagesStorage();
                    messagesStorage20.K();
                    if (messagesStorage20.r + y1dVar.pts_count == y1dVar.pts) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = y1dVar.id;
                        long e = mk7Var.getUserConfig().e();
                        if (z4) {
                            llc llcVar = new llc();
                            tL_message.from_id = llcVar;
                            if (y1dVar.out) {
                                llcVar.user_id = e;
                            } else {
                                llcVar.user_id = j13;
                            }
                            llc llcVar2 = new llc();
                            tL_message.peer_id = llcVar2;
                            llcVar2.user_id = j13;
                            tL_message.dialog_id = j13;
                        } else {
                            llc llcVar3 = new llc();
                            tL_message.from_id = llcVar3;
                            llcVar3.user_id = j13;
                            jlc jlcVar = new jlc();
                            tL_message.peer_id = jlcVar;
                            long j15 = y1dVar.chat_id;
                            jlcVar.chat_id = j15;
                            tL_message.dialog_id = -j15;
                        }
                        tL_message.fwd_from = y1dVar.fwd_from;
                        tL_message.silent = y1dVar.silent;
                        tL_message.out = y1dVar.out;
                        tL_message.mentioned = y1dVar.mentioned;
                        tL_message.media_unread = y1dVar.media_unread;
                        tL_message.entities = y1dVar.entities;
                        tL_message.message = y1dVar.message;
                        tL_message.date = y1dVar.date;
                        tL_message.via_bot_id = y1dVar.via_bot_id;
                        tL_message.flags = y1dVar.flags | 256;
                        tL_message.reply_to = y1dVar.reply_to;
                        tL_message.ttl_period = y1dVar.ttl_period;
                        tL_message.media = new TLRPC.TL_messageMediaEmpty();
                        ConcurrentHashMap concurrentHashMap = tL_message.out ? mk7Var.V : mk7Var.U;
                        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(tL_message.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(mk7Var.getMessagesStorage().W(tL_message.dialog_id, tL_message.out));
                            concurrentHashMap.put(Long.valueOf(tL_message.dialog_id), num);
                        }
                        tL_message.unread = num.intValue() < tL_message.id;
                        if (tL_message.dialog_id == e) {
                            tL_message.unread = false;
                            tL_message.media_unread = false;
                            z7 = true;
                            tL_message.out = true;
                        } else {
                            z7 = true;
                        }
                        mk7Var.getMessagesStorage().P1(y1dVar.pts);
                        boolean contains = mk7Var.q0.contains(Long.valueOf(tL_message.dialog_id));
                        dc7 dc7Var = new dc7(mk7Var.currentAccount, tL_message, contains, contains);
                        ArrayList t = zt6.t(dc7Var);
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(tL_message);
                        if (z4) {
                            boolean z18 = (y1dVar.out || !mk7Var.H5(t, y1dVar.user_id)) ? false : z7;
                            if (z18) {
                                mk7Var.G5();
                            }
                            c81 c81Var = new c81((byte) 7, j13, (ax7) this, (Object) t, z18);
                            mk7Var = this;
                            t = t;
                            nm.h3(c81Var);
                        } else {
                            boolean H5 = mk7Var.H5(t, -y1dVar.chat_id);
                            if (H5) {
                                mk7Var.G5();
                            }
                            mk7Var = this;
                            nm.h3(new di((Object) this, H5, (Object) y1dVar, (Object) t, (byte) 29));
                        }
                        if (!dc7Var.k.out) {
                            mk7Var.getMessagesStorage().a.b(new we7(mk7Var, t, (byte) 7));
                        }
                        mk7Var.getMessagesStorage().p1(arrayList9, false, true, false, 0, false, 0, 0L);
                    } else {
                        cn7 messagesStorage21 = mk7Var.getMessagesStorage();
                        messagesStorage21.K();
                        if (messagesStorage21.r != y1dVar.pts) {
                            if (z21.a) {
                                StringBuilder sb4 = new StringBuilder("need get diff short message, pts: ");
                                cn7 messagesStorage22 = mk7Var.getMessagesStorage();
                                messagesStorage22.K();
                                sb4.append(messagesStorage22.r);
                                sb4.append(str);
                                sb4.append(y1dVar.pts);
                                sb4.append(str2);
                                h50.q(y1dVar.pts_count, sb4);
                            }
                            if (mk7Var.d2 || mk7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - mk7Var.e1) <= 1500) {
                                if (mk7Var.e1 == 0) {
                                    mk7Var.e1 = System.currentTimeMillis();
                                }
                                if (z21.a) {
                                    ug4.b("add to queue");
                                }
                                arrayList.add(y1dVar);
                            } else {
                                i4 = 1;
                            }
                        }
                    }
                    i4 = 0;
                } else {
                    i4 = 1;
                }
                b3 = b;
                z8 = false;
                arrayList2 = null;
                mk7Var.getSecretChatHelper().m();
                if (!z) {
                }
                if (z8) {
                }
                if (b3 != 0) {
                }
                cn7 messagesStorage142222 = mk7Var.getMessagesStorage();
                cn7 messagesStorage152222 = mk7Var.getMessagesStorage();
                messagesStorage152222.K();
                int i162222 = messagesStorage152222.w;
                cn7 messagesStorage162222 = mk7Var.getMessagesStorage();
                messagesStorage162222.K();
                int i172222 = messagesStorage162222.r;
                cn7 messagesStorage172222 = mk7Var.getMessagesStorage();
                messagesStorage172222.K();
                int i182222 = messagesStorage172222.n;
                cn7 messagesStorage182222 = mk7Var.getMessagesStorage();
                messagesStorage182222.K();
                messagesStorage142222.G1(i162222, i172222, i182222, messagesStorage182222.s);
            }
            k2dVar = null;
            bxbVar = null;
            z2 = false;
            j2 = y1dVar.via_bot_id;
            if (j2 == 0) {
            }
            z4 = y1dVar instanceof b2d;
            if (z4) {
            }
            if (!z6) {
                i = 0;
                while (true) {
                    if (i < y1dVar.entities.size()) {
                    }
                    i++;
                }
            }
            if (y1dVar.out) {
            }
            b = 0;
            if (z6) {
            }
            b3 = b;
            z8 = false;
            arrayList2 = null;
            mk7Var.getSecretChatHelper().m();
            if (!z) {
            }
            if (z8) {
            }
            if (b3 != 0) {
            }
            cn7 messagesStorage1422222 = mk7Var.getMessagesStorage();
            cn7 messagesStorage1522222 = mk7Var.getMessagesStorage();
            messagesStorage1522222.K();
            int i1622222 = messagesStorage1522222.w;
            cn7 messagesStorage1622222 = mk7Var.getMessagesStorage();
            messagesStorage1622222.K();
            int i1722222 = messagesStorage1622222.r;
            cn7 messagesStorage1722222 = mk7Var.getMessagesStorage();
            messagesStorage1722222.K();
            int i1822222 = messagesStorage1722222.n;
            cn7 messagesStorage1822222 = mk7Var.getMessagesStorage();
            messagesStorage1822222.K();
            messagesStorage1422222.G1(i1622222, i1722222, i1822222, messagesStorage1822222.s);
        }
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(y1dVar.update);
        mk7Var.c4(arrayList10, null, null, false, y1dVar.date);
        z8 = false;
        i4 = 0;
        sp6Var2 = sp6Var6;
        arrayList2 = null;
        mk7Var.getSecretChatHelper().m();
        if (!z) {
        }
        if (z8) {
        }
        if (b3 != 0) {
        }
        cn7 messagesStorage14222222 = mk7Var.getMessagesStorage();
        cn7 messagesStorage15222222 = mk7Var.getMessagesStorage();
        messagesStorage15222222.K();
        int i16222222 = messagesStorage15222222.w;
        cn7 messagesStorage16222222 = mk7Var.getMessagesStorage();
        messagesStorage16222222.K();
        int i17222222 = messagesStorage16222222.r;
        cn7 messagesStorage17222222 = mk7Var.getMessagesStorage();
        messagesStorage17222222.K();
        int i18222222 = messagesStorage17222222.n;
        cn7 messagesStorage18222222 = mk7Var.getMessagesStorage();
        messagesStorage18222222.K();
        messagesStorage14222222.G1(i16222222, i17222222, i18222222, messagesStorage18222222.s);
    }

    public final void d5(long j, boolean z, boolean z2) {
        if (!z) {
            ArrayList arrayList = this.s0;
            if (!z2) {
                arrayList.remove(Long.valueOf(j));
                SparseArray sparseArray = (SparseArray) this.G0.f(j);
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        ((dc7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            } else if (arrayList.contains(Long.valueOf(j))) {
                return;
            } else {
                arrayList.add(Long.valueOf(j));
            }
        }
        Utilities.d.b(new on1(this, z, z2, j, (byte) 3));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j;
        dc7 dc7Var;
        xle xleVar;
        g6c g6cVar;
        wle wleVar;
        g6c g6cVar2;
        TLRPC.TL_theme tL_theme;
        obc obcVar;
        mk7 mk7Var = this;
        int i3 = ex7.W1;
        byte b = 3;
        HashMap hashMap = mk7Var.N2;
        nsb nsbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            g6c g6cVar3 = (g6c) objArr[1];
            String str2 = mk7Var.L2;
            if (str2 == null || !str2.equals(str)) {
                String str3 = mk7Var.O2;
                if (str3 == null || !str3.equals(str)) {
                    Object obj = hashMap.get(str);
                    if (obj instanceof xle) {
                        xleVar = (xle) obj;
                        if (str.equals(xleVar.L)) {
                            xleVar.N = g6cVar3;
                            xleVar.L = null;
                        } else if (str.equals(xleVar.M)) {
                            xleVar.O = g6cVar3;
                            xleVar.M = null;
                        }
                        g6cVar = xleVar.N;
                        g6cVar2 = xleVar.O;
                        wleVar = null;
                    } else if (obj instanceof wle) {
                        wle wleVar2 = (wle) obj;
                        if (str.equals(wleVar2.u)) {
                            wleVar2.w = g6cVar3;
                            wleVar2.u = null;
                        } else if (str.equals(wleVar2.v)) {
                            wleVar2.x = g6cVar3;
                            wleVar2.v = null;
                        }
                        xle xleVar2 = wleVar2.b;
                        g6c g6cVar4 = wleVar2.w;
                        g6cVar2 = wleVar2.x;
                        wleVar = wleVar2;
                        xleVar = xleVar2;
                        g6cVar = g6cVar4;
                    } else {
                        xleVar = null;
                        g6cVar = null;
                        wleVar = null;
                        g6cVar2 = null;
                    }
                    hashMap.remove(str);
                    if (g6cVar2 != null && g6cVar != null) {
                        new File(str);
                        lqd lqdVar = new lqd();
                        lqdVar.mime_type = "application/x-tgtheme-android";
                        lqdVar.file_name = "theme.attheme";
                        lqdVar.file = g6cVar2;
                        g6cVar2.name = "theme.attheme";
                        lqdVar.thumb = g6cVar;
                        g6cVar.name = "theme-preview.jpg";
                        if (wleVar != null) {
                            wleVar.x = null;
                            wleVar.w = null;
                            tL_theme = wleVar.r;
                            obc obcVar2 = new obc();
                            obcVar2.message_colors = new ArrayList<>();
                            String str4 = xleVar.a;
                            int i4 = yle.a;
                            if ("Blue".equals(str4)) {
                                nsbVar = nsb.b;
                            } else if ("Day".equals(str4)) {
                                nsbVar = nsb.c;
                            } else if ("Dark Blue".equals(str4)) {
                                nsbVar = nsb.e;
                            } else if ("Arctic Blue".equals(str4)) {
                                nsbVar = nsb.a;
                            } else if ("Night".equals(str4)) {
                                nsbVar = nsb.d;
                            }
                            obcVar2.base_theme = nsbVar;
                            obcVar2.accent_color = wleVar.c;
                            int i5 = wleVar.d;
                            if (i5 != 0) {
                                obcVar2.flags |= 8;
                                obcVar2.outbox_accent_color = i5;
                            }
                            int i6 = wleVar.e;
                            if (i6 != 0) {
                                obcVar2.message_colors.add(Integer.valueOf(i6));
                                obcVar2.flags |= 1;
                                int i7 = wleVar.f;
                                if (i7 != 0) {
                                    obcVar2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = wleVar.g;
                                    if (i8 != 0) {
                                        obcVar2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = wleVar.h;
                                        if (i9 != 0) {
                                            obcVar2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                obcVar2.message_colors_animated = wleVar.i;
                            }
                            obcVar2.flags |= 2;
                            obcVar2.wallpaper_settings = new o4d();
                            if (TextUtils.isEmpty(wleVar.o)) {
                                bcc bccVar = new bcc();
                                bccVar.id = 0L;
                                obcVar2.wallpaper = bccVar;
                            } else {
                                ccc cccVar = new ccc();
                                cccVar.slug = wleVar.o;
                                obcVar2.wallpaper = cccVar;
                                n4d n4dVar = obcVar2.wallpaper_settings;
                                n4dVar.intensity = (int) (wleVar.p * 100.0f);
                                n4dVar.flags |= 8;
                            }
                            n4d n4dVar2 = obcVar2.wallpaper_settings;
                            n4dVar2.motion = wleVar.q;
                            j = 0;
                            long j2 = wleVar.j;
                            if (j2 != 0) {
                                n4dVar2.background_color = (int) j2;
                                n4dVar2.flags |= 1;
                            }
                            long j3 = wleVar.k;
                            if (j3 != 0) {
                                n4dVar2.second_background_color = (int) j3;
                                n4dVar2.flags |= 16;
                                n4dVar2.rotation = nm.u1(wleVar.n, true);
                            }
                            long j4 = wleVar.l;
                            if (j4 != 0) {
                                n4d n4dVar3 = obcVar2.wallpaper_settings;
                                n4dVar3.third_background_color = (int) j4;
                                n4dVar3.flags |= 32;
                            }
                            long j5 = wleVar.m;
                            if (j5 != 0) {
                                n4d n4dVar4 = obcVar2.wallpaper_settings;
                                n4dVar4.fourth_background_color = (int) j5;
                                n4dVar4.flags |= 64;
                            }
                            obcVar = obcVar2;
                        } else {
                            j = 0;
                            xleVar.O = null;
                            xleVar.N = null;
                            tL_theme = xleVar.J;
                            obcVar = null;
                        }
                        xle xleVar3 = xleVar;
                        mk7Var = this;
                        getConnectionsManager().sendRequest(lqdVar, new hp0(mk7Var, (Object) tL_theme, (Object) xleVar3, (Object) obcVar, (Object) wleVar, (byte) 9));
                    }
                } else {
                    mqd mqdVar = new mqd();
                    mqdVar.file = g6cVar3;
                    mqdVar.mime_type = "image/jpeg";
                    tle tleVar = mk7Var.P2;
                    String str5 = mk7Var.O2;
                    o4d o4dVar = new o4d();
                    o4dVar.blur = tleVar.i;
                    o4dVar.motion = tleVar.j;
                    mqdVar.settings = o4dVar;
                    tle tleVar2 = mk7Var.P2;
                    tleVar2.r = 1.0f;
                    tleVar2.s = new ArrayList();
                    mk7Var.P2.s.add(Integer.valueOf(mk7Var.getConnectionsManager().sendRequest(mqdVar, new rv0((Object) mk7Var, (Object) tleVar, (Object) o4dVar, str5, (byte) 10))));
                }
                mk7Var = this;
            } else {
                bce bceVar = new bce();
                bceVar.file = g6cVar3;
                bceVar.flags |= 1;
                mk7Var.getConnectionsManager().sendRequest(bceVar, new re7(mk7Var, b));
            }
            j = 0;
        } else {
            j = 0;
            if (i == ex7.X1) {
                String str6 = (String) objArr[0];
                String str7 = mk7Var.L2;
                if (str7 == null || !str7.equals(str6)) {
                    String str8 = mk7Var.O2;
                    if (str8 == null || !str8.equals(str6)) {
                        Object remove = hashMap.remove(str6);
                        boolean z = remove instanceof xle;
                        int i10 = ex7.O2;
                        if (z) {
                            xle xleVar4 = (xle) remove;
                            xleVar4.O = null;
                            xleVar4.N = null;
                            mk7Var.getNotificationCenter().k(i10, xleVar4, null);
                        } else if (remove instanceof wle) {
                            wle wleVar3 = (wle) remove;
                            wleVar3.u = null;
                            mk7Var.getNotificationCenter().k(i10, wleVar3.b, wleVar3);
                        }
                    } else {
                        mk7Var.O2 = null;
                        mk7Var.P2 = null;
                    }
                } else {
                    mk7Var.L2 = null;
                }
            }
        }
        if (i == ex7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = mk7Var.O2;
            if (str10 == null || !str10.equals(str9)) {
                return;
            }
            mk7Var.P2.r = ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue();
            return;
        }
        int i11 = ex7.J;
        SparseArray sparseArray = mk7Var.a0;
        if (i != i11) {
            if (i != ex7.n0) {
                if (i == ex7.o5) {
                    mk7Var.c3(false);
                    mk7Var.getContactsController().J(true);
                    if ((!mk7Var.W3 || mk7Var.getUserConfig().p()) && !mk7Var.getUserConfig().p()) {
                        return;
                    }
                    mk7Var.getNotificationCenter().k(ex7.s3, new Object[0]);
                    return;
                }
                return;
            }
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id != j || (dc7Var = (dc7) sparseArray.get(message.id)) == null) {
                return;
            }
            dc7Var.k.media = dc7.s1(message);
            if (dc7.s1(message).ttl_seconds != 0) {
                if ((dc7.s1(message).photo instanceof TLRPC.TL_photoEmpty) || (dc7.s1(message).document instanceof TLRPC.TL_documentEmpty)) {
                    dc7Var.b6();
                    mk7Var.getNotificationCenter().k(ex7.h0, new Object[0]);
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
        ArrayList arrayList = (ArrayList) mk7Var.X.f(l.longValue());
        for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
            dc7 dc7Var2 = (dc7) arrayList.get(i12);
            if (dc7Var2 != null && (dc7Var2.j1() == num.intValue() || dc7Var2.k.local_id == num.intValue())) {
                dc7Var2.k.id = num2.intValue();
                dc7Var2.k.send_state = 0;
            }
            dc7 dc7Var3 = (dc7) sparseArray.get(num.intValue());
            if (dc7Var3 != null) {
                sparseArray.remove(num.intValue());
                sparseArray.put(num2.intValue(), dc7Var3);
            }
        }
        g0c g0cVar = (g0c) mk7Var.W.f(l.longValue());
        if (g0cVar != null && g0cVar.top_message == num.intValue()) {
            g0cVar.top_message = num2.intValue();
            mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
        }
        if (gj3.y(l.longValue())) {
            dxb dxbVar = (dxb) mk7Var.h1.f(-l.longValue());
            bxb O0 = mk7Var.O0(Long.valueOf(-l.longValue()));
            if (O0 == null || qe2.N(O0) || dc7.t3(num2.intValue()) || dxbVar == null || dxbVar.slowmode_seconds == 0) {
                return;
            }
            dxbVar.slowmode_next_send_date = mk7Var.getConnectionsManager().getCurrentTime() + dxbVar.slowmode_seconds;
            dxbVar.flags |= 262144;
            mk7Var.getMessagesStorage().U1(dxbVar, false);
        }
    }

    public final void e(dc7 dc7Var, zuc zucVar) {
        dc7 dc7Var2 = dc7Var;
        if (dc7Var2 == null || dc7Var2.k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(dc7Var2);
        oha sendMessagesHelper = getSendMessagesHelper();
        long E0 = dc7.E0(dc7Var2.k);
        boolean z = !dc7.z3(dc7Var2.k);
        TLRPC.Message message = dc7Var2.k;
        if (message.suggested_post == null) {
            dc7Var2 = null;
        }
        sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, dc7Var2, -1, 0L, gj3.n(message.saved_peer_id), ne7.b(zucVar));
    }

    public final void e0(long j, k2d k2dVar) {
        f0(j, k2dVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return jx2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        bxb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final eaf e2() {
        eaf eafVar = this.Q2;
        if (eafVar != null) {
            return eafVar;
        }
        eaf eafVar2 = new eaf(this.currentAccount);
        this.Q2 = eafVar2;
        return eafVar2;
    }

    public final void e3(Long l, w24 w24Var, int i) {
        HashSet hashSet = this.s1;
        if (w24Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        utd utdVar = new utd();
        l.getClass();
        utdVar.channel = k1(O0(l));
        utdVar.filter = new wwb((byte) 3);
        utdVar.offset = 0;
        utdVar.limit = i;
        getConnectionsManager().sendRequest(utdVar, new oe5(this, l, w24Var, (byte) 22));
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
    public final void e4(int i, int i2) {
        ArrayList arrayList;
        boolean z;
        if (i == 0) {
            wf6 wf6Var = new wf6(this, (byte) 27);
            arrayList = this.a1;
            Collections.sort(arrayList, wf6Var);
        } else if (i == 1) {
            wf6 wf6Var2 = new wf6((byte) 28);
            arrayList = this.b1;
            Collections.sort(arrayList, wf6Var2);
        } else if (i == 2) {
            wf6 wf6Var3 = new wf6((byte) 29);
            arrayList = this.c1;
            Collections.sort(arrayList, wf6Var3);
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i2 == 2) {
                y1d y1dVar = (y1d) arrayList.get(0);
                if (i == 0) {
                    getMessagesStorage().R1(y1dVar instanceof e2d ? y1dVar.seq_start : y1dVar.seq);
                } else if (i == 1) {
                    getMessagesStorage().P1(y1dVar.pts);
                } else {
                    getMessagesStorage().Q1(y1dVar.pts);
                }
            }
            boolean z2 = false;
            while (arrayList.size() > 0) {
                y1d y1dVar2 = (y1d) arrayList.get(0);
                if (i == 0) {
                    int i3 = y1dVar2 instanceof e2d ? y1dVar2.seq_start : y1dVar2.seq;
                    cn7 messagesStorage = getMessagesStorage();
                    messagesStorage.K();
                    if (messagesStorage.w + 1 != i3) {
                        cn7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.K();
                        if (messagesStorage2.w != i3) {
                            cn7 messagesStorage3 = getMessagesStorage();
                            messagesStorage3.K();
                        }
                    }
                    z = false;
                } else if (i == 1) {
                    int i4 = y1dVar2.pts;
                    cn7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.K();
                    if (i4 > messagesStorage4.r) {
                        cn7 messagesStorage5 = getMessagesStorage();
                        messagesStorage5.K();
                    }
                    z = 2;
                } else {
                    if (i == 2) {
                        int i5 = y1dVar2.pts;
                        cn7 messagesStorage6 = getMessagesStorage();
                        messagesStorage6.K();
                        if (i5 > messagesStorage6.s) {
                            cn7 messagesStorage7 = getMessagesStorage();
                            messagesStorage7.K();
                        }
                        z = 2;
                    }
                    z = false;
                }
                if (!z) {
                    d4(y1dVar2, true);
                    arrayList.remove(0);
                    z2 = true;
                } else {
                    if (z) {
                        if (a2(i) == 0 || (!z2 && Math.abs(System.currentTimeMillis() - a2(i)) > 1500)) {
                            if (z21.a) {
                                ug4.b("HOLE IN UPDATES QUEUE - getDifference");
                            }
                            h5(i, 0L);
                            arrayList.clear();
                            Z0();
                            return;
                        }
                        if (z21.a) {
                            ug4.b("HOLE IN UPDATES QUEUE - will wait more time");
                        }
                        if (z2) {
                            h5(i, System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    arrayList.remove(0);
                }
            }
            arrayList.clear();
            if (z21.a) {
                ug4.b("UPDATES QUEUE PROCEED - OK");
            }
        }
        h5(i, 0L);
    }

    public final void e5(long j, boolean z, boolean z2) {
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

    public final void f(bxb bxbVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            nm.h3(new of7(this, bxbVar, (byte) 0));
        } else {
            g(bxbVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(long j, k2d k2dVar, bxb bxbVar, boolean z, boolean z2) {
        g8c q1;
        yyd yydVar;
        yyd yydVar2;
        if (k2dVar != null) {
            q1 = q1(k2dVar);
        } else if (bxbVar == null) {
            return;
        } else {
            q1 = o1(bxbVar);
        }
        bxb O0 = O0(Long.valueOf(j));
        boolean T = qe2.T(O0);
        if (T) {
            if (!faf.D(k2dVar)) {
                if (qe2.Y(O0)) {
                    qvd qvdVar = new qvd();
                    qvdVar.participant = q1;
                    qvdVar.community = k1(O0);
                    yydVar2 = qvdVar;
                } else {
                    ftd ftdVar = new ftd();
                    ftdVar.channel = k1(O0);
                    ftdVar.participant = q1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    ftdVar.banned_rights = tL_chatBannedRights;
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
                    yydVar2 = ftdVar;
                }
                yydVar = yydVar2;
            } else if (O0.creator && z) {
                atd atdVar = new atd();
                atdVar.channel = k1(O0);
                yydVar = atdVar;
            } else {
                ytd ytdVar = new ytd();
                ytdVar.channel = k1(O0);
                yydVar = ytdVar;
            }
        } else if (z) {
            xyd xydVar = new xyd();
            xydVar.chat_id = j;
            getConnectionsManager().sendRequest(xydVar, new bg1((byte) 2));
            return;
        } else {
            yyd yydVar3 = new yyd();
            yydVar3.chat_id = j;
            yydVar3.user_id = u1(k2dVar);
            yydVar3.revoke_history = true;
            yydVar = yydVar3;
        }
        if (faf.D(k2dVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(yydVar, new rf7(this, T, k2dVar, j), 64);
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

    public final void f3() {
        if (yua.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new r0e((byte) 10), new re7(this, (byte) 22));
    }

    public final void f4(bxb bxbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (bxbVar != null) {
            Long valueOf = Long.valueOf(bxbVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            bxb bxbVar2 = (bxb) concurrentHashMap.get(valueOf);
            if (bxbVar2 != bxbVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (bxbVar2 != null && !TextUtils.isEmpty(bxbVar2.username)) {
                    concurrentHashMap2.remove(bxbVar2.username.toLowerCase());
                }
                if (bxbVar2 != null && bxbVar2.usernames != null) {
                    for (int i5 = 0; i5 < bxbVar2.usernames.size(); i5++) {
                        a4d a4dVar = bxbVar2.usernames.get(i5);
                        if (a4dVar != null && !TextUtils.isEmpty(a4dVar.username)) {
                            concurrentHashMap2.remove(a4dVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(bxbVar.username)) {
                    concurrentHashMap2.put(bxbVar.username.toLowerCase(), bxbVar);
                }
                if (bxbVar.usernames != null) {
                    for (int i6 = 0; i6 < bxbVar.usernames.size(); i6++) {
                        a4d a4dVar2 = bxbVar.usernames.get(i6);
                        if (a4dVar2 != null && !TextUtils.isEmpty(a4dVar2.username) && a4dVar2.active) {
                            concurrentHashMap2.put(a4dVar2.username.toLowerCase(), bxbVar);
                        }
                    }
                }
                C5(-bxbVar.id, bxbVar.emoji_status);
                if (bxbVar2 != null && bxbVar2.access_hash == 0) {
                    long j = bxbVar.fromMessageDialogId;
                    if (j != 0 && (i4 = bxbVar.fromMessageId) != 0) {
                        bxbVar2.fromMessageDialogId = j;
                        bxbVar2.fromMessageId = i4;
                    }
                }
                byte b = 3;
                byte b2 = 4;
                if (!bxbVar.min) {
                    if (!z) {
                        if (bxbVar2 != null) {
                            if (bxbVar.version != bxbVar2.version) {
                                this.u1.delete(bxbVar.id);
                            }
                            int i7 = bxbVar2.participants_count;
                            if (i7 != 0 && bxbVar.participants_count == 0) {
                                bxbVar.participants_count = i7;
                                bxbVar.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = bxbVar2.banned_rights;
                            int i8 = tL_chatBannedRights != null ? tL_chatBannedRights.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bxbVar.banned_rights;
                            int i9 = tL_chatBannedRights2 != null ? tL_chatBannedRights2.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bxbVar2.default_banned_rights;
                            int i10 = tL_chatBannedRights3 != null ? tL_chatBannedRights3.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = bxbVar.default_banned_rights;
                            int i11 = tL_chatBannedRights4 != null ? tL_chatBannedRights4.flags : 0;
                            bxbVar2.default_banned_rights = tL_chatBannedRights4;
                            int i12 = bxbVar2.flags;
                            if (tL_chatBannedRights4 == null) {
                                i2 = i12 & (-262145);
                                bxbVar2.flags = i2;
                            } else {
                                i2 = i12 | 262144;
                                bxbVar2.flags = i2;
                            }
                            bxbVar2.banned_rights = tL_chatBannedRights2;
                            if (tL_chatBannedRights2 == null) {
                                i3 = i2 & (-32769);
                                bxbVar2.flags = i3;
                            } else {
                                i3 = i2 | 32768;
                                bxbVar2.flags = i3;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                            bxbVar2.admin_rights = tL_chatAdminRights;
                            if (tL_chatAdminRights == null) {
                                bxbVar2.flags = i3 & (-16385);
                            } else {
                                bxbVar2.flags = i3 | TLObject.FLAG_14;
                            }
                            if (bxbVar.stories_hidden_min) {
                                bxbVar.stories_hidden = bxbVar2.stories_hidden;
                            }
                            if (i8 != i9 || i10 != i11) {
                                nm.h3(new of7(this, bxbVar, b));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    } else if (bxbVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    } else if (bxbVar2.min) {
                        bxbVar.title = bxbVar2.title;
                        bxbVar.photo = bxbVar2.photo;
                        bxbVar.broadcast = bxbVar2.broadcast;
                        bxbVar.verified = bxbVar2.verified;
                        bxbVar.megagroup = bxbVar2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = bxbVar2.default_banned_rights;
                        if (tL_chatBannedRights5 != null) {
                            bxbVar.default_banned_rights = tL_chatBannedRights5;
                            bxbVar.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = bxbVar2.admin_rights;
                        if (tL_chatAdminRights2 != null) {
                            bxbVar.admin_rights = tL_chatAdminRights2;
                            bxbVar.flags |= TLObject.FLAG_14;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights6 = bxbVar2.banned_rights;
                        if (tL_chatBannedRights6 != null) {
                            bxbVar.banned_rights = tL_chatBannedRights6;
                            bxbVar.flags |= 32768;
                        }
                        String str = bxbVar2.username;
                        if (str != null) {
                            bxbVar.username = str;
                            i = bxbVar.flags | 64;
                            bxbVar.flags = i;
                        } else {
                            i = bxbVar.flags & (-65);
                            bxbVar.flags = i;
                            bxbVar.username = null;
                        }
                        int i13 = bxbVar2.participants_count;
                        if (i13 != 0 && bxbVar.participants_count == 0) {
                            bxbVar.participants_count = i13;
                            bxbVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    }
                    f(bxbVar);
                } else if (bxbVar2 == null) {
                    concurrentHashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                    f(bxbVar);
                } else if (!z) {
                    LruCache lruCache = e2().b;
                    String str2 = bxbVar2.username;
                    if (str2 != null && !TextUtils.equals(str2, bxbVar.username)) {
                        lruCache.remove(bxbVar2.username);
                        String str3 = bxbVar.username;
                        if (str3 != null) {
                            lruCache.put(str3, new daf(-bxbVar.id));
                        }
                    }
                    bxbVar2.title = bxbVar.title;
                    bxbVar2.photo = bxbVar.photo;
                    bxbVar2.broadcast = bxbVar.broadcast;
                    bxbVar2.verified = bxbVar.verified;
                    bxbVar2.megagroup = bxbVar.megagroup;
                    bxbVar2.call_not_empty = bxbVar.call_not_empty;
                    bxbVar2.call_active = bxbVar.call_active;
                    bxbVar2.monoforum = bxbVar.monoforum;
                    bxbVar2.broadcast_messages_allowed = bxbVar.broadcast_messages_allowed;
                    if ((bxbVar.flags2 & 262144) != 0) {
                        bxbVar2.linked_monoforum_id = bxbVar.linked_monoforum_id;
                        bxbVar2.flags2 |= 262144;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = bxbVar.default_banned_rights;
                    if (tL_chatBannedRights7 != null) {
                        bxbVar2.default_banned_rights = tL_chatBannedRights7;
                        bxbVar2.flags |= 262144;
                    }
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = bxbVar.admin_rights;
                    if (tL_chatAdminRights3 != null) {
                        bxbVar2.admin_rights = tL_chatAdminRights3;
                        bxbVar2.flags |= TLObject.FLAG_14;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = bxbVar.banned_rights;
                    if (tL_chatBannedRights8 != null) {
                        bxbVar2.banned_rights = tL_chatBannedRights8;
                        bxbVar2.flags |= 32768;
                    }
                    String str4 = bxbVar.username;
                    if (str4 != null) {
                        bxbVar2.username = str4;
                        bxbVar2.flags |= 64;
                    } else {
                        bxbVar2.flags &= -65;
                        bxbVar2.username = null;
                    }
                    int i14 = bxbVar.participants_count;
                    if (i14 != 0) {
                        bxbVar2.participants_count = i14;
                    }
                    f(bxbVar2);
                    boolean z2 = bxbVar2.forum;
                    boolean z3 = bxbVar.forum;
                    if (z2 != z3) {
                        bxbVar2.forum = z3;
                        int i15 = bxbVar2.flags;
                        if (z3) {
                            bxbVar2.flags = i15 | TLObject.FLAG_30;
                        } else {
                            bxbVar2.flags = i15 & (-1073741825);
                        }
                        getNotificationCenter().k(ex7.A5, Long.valueOf(bxbVar.id), Boolean.valueOf(bxbVar.forum), Boolean.valueOf(bxbVar.forum_tabs), Boolean.valueOf(bxbVar.forum_sidebar));
                    }
                }
                if (bxbVar2 != null && bxbVar2.forum != bxbVar.forum) {
                    nm.h3(new of7(this, bxbVar, b2));
                }
                if (bxbVar2 != null && bxbVar2.collapsed_in_dialogs != bxbVar.collapsed_in_dialogs) {
                    nm.h3(new of7(this, bxbVar, (byte) 5));
                }
                if (bxbVar instanceof rzb) {
                    long j2 = bxbVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().J0(j2, false, null, false, false, 0);
                        h3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void f5(long j, k2d k2dVar, bxb bxbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, a21 a21Var) {
        if ((k2dVar == null && bxbVar == null) || tL_chatBannedRights == null) {
            return;
        }
        ftd ftdVar = new ftd();
        ftdVar.channel = j1(j);
        if (k2dVar != null) {
            ftdVar.participant = q1(k2dVar);
        } else {
            ftdVar.participant = o1(bxbVar);
        }
        ftdVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(ftdVar, new ne5(this, j, a21Var, eVar, ftdVar, z));
    }

    public final void g(bxb bxbVar) {
        Long valueOf = Long.valueOf(bxbVar.id);
        HashMap hashMap = this.h;
        bxb bxbVar2 = (bxb) hashMap.get(valueOf);
        boolean z = bxbVar.call_active;
        int i = ex7.B2;
        if (z && bxbVar.call_not_empty && bxbVar.migrated_to == null && !qe2.r0(bxbVar)) {
            if (bxbVar2 == null) {
                hashMap.put(Long.valueOf(bxbVar.id), bxbVar);
                getNotificationCenter().k(i, new Object[0]);
                return;
            }
            return;
        }
        if (bxbVar2 == null) {
            return;
        }
        hashMap.remove(Long.valueOf(bxbVar.id));
        getNotificationCenter().k(i, new Object[0]);
    }

    public final void g0(long j, int i, long j2) {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new ql7(messagesStorage, i, j, j2, (byte) 5));
        dzd dzdVar = new dzd();
        dzdVar.peer = n1(j);
        dzdVar.participant = n1(j2);
        dzdVar.msg_id = i;
        getConnectionsManager().sendRequestTyped(dzdVar, new lc((byte) 0), new sf7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (TLObject) this.e.get(str.toLowerCase());
    }

    public final void g3(int i, int i2, int i3, boolean z, lf7 lf7Var) {
        long j;
        g8c m8cVar;
        sp6 sp6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (sparseBooleanArray.get(i) || this.j2) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i4 = ex7.r;
        getNotificationCenter().k(i4, new Object[0]);
        if (z21.a) {
            StringBuilder p = eu2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
            p.append(i3);
            p.append(" cache = ");
            p.append(z);
            ug4.b(p.toString());
        }
        long[] jArr = null;
        if (z) {
            cn7 messagesStorage = getMessagesStorage();
            int i5 = i2 == 0 ? 0 : this.X1.get(i, 0);
            boolean z2 = i == 0 && i2 == 0;
            if (z2 && (m = (sp6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                jArr = new long[m];
                for (int i6 = 0; i6 < m; i6++) {
                    if (((sp6) sp6Var.n(i6)).f(0L) != null) {
                        jArr[i6] = sp6Var.j(i6);
                    }
                }
            }
            messagesStorage.a.b(new yk7(messagesStorage, i, i5, i3, jArr, z2));
            return;
        }
        v0e v0eVar = new v0e();
        v0eVar.limit = i3;
        v0eVar.exclude_pinned = true;
        if (i != 0) {
            v0eVar.flags |= 2;
            v0eVar.folder_id = i;
        }
        long[] g = getUserConfig().g(i);
        long j2 = g[0];
        if (j2 == -1) {
            ArrayList Y0 = Y0(i);
            int size = Y0.size() - 1;
            while (true) {
                if (size < 0) {
                    v0eVar.offset_peer = new o8c();
                    break;
                }
                g0c g0cVar = (g0c) Y0.get(size);
                if (!g0cVar.pinned && !gj3.B(g0cVar.id) && g0cVar.top_message > 0) {
                    ArrayList arrayList = (ArrayList) this.X.f(g0cVar.id);
                    dc7 dc7Var = null;
                    if (arrayList != null) {
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            dc7 dc7Var2 = (dc7) arrayList.get(i7);
                            if (dc7Var2 != null && (dc7Var == null || dc7Var2.j1() > dc7Var.j1())) {
                                dc7Var = (dc7) arrayList.get(i7);
                            }
                        }
                    }
                    if (dc7Var != null && dc7Var.j1() > 0) {
                        TLRPC.Message message = dc7Var.k;
                        v0eVar.offset_date = message.date;
                        v0eVar.offset_id = message.id;
                        ukc ukcVar = message.peer_id;
                        long j3 = ukcVar.channel_id;
                        if (j3 == 0) {
                            j3 = ukcVar.chat_id;
                            if (j3 == 0) {
                                j = ukcVar.user_id;
                                v0eVar.offset_peer = n1(j);
                            }
                        }
                        j = -j3;
                        v0eVar.offset_peer = n1(j);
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
            v0eVar.offset_id = i8;
            v0eVar.offset_date = (int) g[1];
            if (i8 == 0) {
                v0eVar.offset_peer = new o8c();
            } else {
                if (g[4] != 0) {
                    m8cVar = new i8c();
                    v0eVar.offset_peer = m8cVar;
                    m8cVar.channel_id = g[4];
                } else if (g[2] != 0) {
                    q8c q8cVar = new q8c();
                    v0eVar.offset_peer = q8cVar;
                    q8cVar.user_id = g[2];
                    m8cVar = q8cVar;
                } else {
                    m8cVar = new m8c();
                    v0eVar.offset_peer = m8cVar;
                    m8cVar.chat_id = g[3];
                }
                m8cVar.access_hash = g[5];
            }
        }
        getConnectionsManager().sendRequest(v0eVar, new yg7(this, i, i3, lf7Var, (byte) 0));
    }

    public final void g4(dxb dxbVar) {
        this.h1.k(dxbVar.id, dxbVar);
        this.o4.X(-dxbVar.id);
    }

    public final void g5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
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
        n4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new TLRPC.TL_userProfilePhotoEmpty();
        n4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, g8c g8cVar) {
        long m = gj3.m(g8cVar);
        int[] iArr = {i};
        ce2 ce2Var = new ce2(this, m, j, g8cVar, i, iArr);
        if (iArr[0] > 0 || m != 0) {
            ce2Var.run();
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new oj6((Object) messagesStorage, j, (Object) new av1(iArr, ce2Var, (byte) 1), (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.V.get(java.lang.Long.valueOf(r2)) == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h3(final int i, final long j, boolean z) {
        o1e o1eVar;
        boolean z2 = this.u1.get(j, 0L) > 0;
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.q1;
        if (hashSet.contains(valueOf)) {
            return;
        }
        if (z || !z2) {
            hashSet.add(Long.valueOf(j));
            final long j2 = -j;
            final bxb O0 = O0(Long.valueOf(j));
            if (qe2.T(O0)) {
                qtd qtdVar = new qtd();
                qtdVar.channel = k1(O0);
                d3(j, !z2);
                o1eVar = qtdVar;
            } else {
                o1e o1eVar2 = new o1e();
                o1eVar2.chat_id = j;
                if (this.U.get(Long.valueOf(j2)) != null) {
                    o1eVar = o1eVar2;
                }
                r4(null, j2);
                o1eVar = o1eVar2;
            }
            int sendRequest = getConnectionsManager().sendRequest(o1eVar, new RequestDelegate() { // from class: qi7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    mk7 mk7Var = mk7.this;
                    ConcurrentHashMap concurrentHashMap = mk7Var.V;
                    ConcurrentHashMap concurrentHashMap2 = mk7Var.U;
                    long j3 = j;
                    if (tL_error != null) {
                        nm.h3(new rg7(mk7Var, tL_error, j3, (byte) 1));
                        return;
                    }
                    jdd jddVar = (jdd) tLObject;
                    mk7Var.getMessagesStorage().s1(jddVar.users, jddVar.chats, true, true);
                    mk7Var.getMessagesStorage().U1(jddVar.full_chat, false);
                    xfb S1 = mk7Var.S1();
                    flc flcVar = jddVar.full_chat.stories;
                    long j4 = j2;
                    S1.p0(j4, flcVar);
                    tg2.e(mk7Var.currentAccount).p(-j3, jddVar.full_chat.wallpaper);
                    if (qe2.T(O0)) {
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            num = Integer.valueOf(mk7Var.getMessagesStorage().W(j4, false));
                        }
                        concurrentHashMap2.put(Long.valueOf(j4), Integer.valueOf(Math.max(jddVar.full_chat.read_inbox_max_id, num.intValue())));
                        if (jddVar.full_chat.read_inbox_max_id > num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            zzc zzcVar = new zzc();
                            zzcVar.channel_id = j3;
                            dxb dxbVar = jddVar.full_chat;
                            zzcVar.max_id = dxbVar.read_inbox_max_id;
                            zzcVar.still_unread_count = dxbVar.unread_count;
                            arrayList.add(zzcVar);
                            mk7Var.c4(arrayList, null, null, false, 0);
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(mk7Var.getMessagesStorage().W(j4, true));
                        }
                        concurrentHashMap.put(Long.valueOf(j4), Integer.valueOf(Math.max(jddVar.full_chat.read_outbox_max_id, num2.intValue())));
                        if (jddVar.full_chat.read_outbox_max_id > num2.intValue()) {
                            ArrayList arrayList2 = new ArrayList();
                            a0d a0dVar = new a0d();
                            a0dVar.channel_id = j3;
                            a0dVar.max_id = jddVar.full_chat.read_outbox_max_id;
                            arrayList2.add(a0dVar);
                            mk7Var.c4(arrayList2, null, null, false, 0);
                        }
                    }
                    nm.h3(new de2(mk7Var, j3, jddVar, i, j4));
                }
            });
            if (i != 0) {
                getConnectionsManager().bindRequestToGuid(sendRequest, i);
            }
        }
    }

    public final void h4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f4((bxb) arrayList.get(i), z);
        }
    }

    public final void h5(int i, long j) {
        if (i == 0) {
            this.d1 = j;
        } else if (i == 1) {
            this.e1 = j;
        } else if (i == 2) {
            this.f1 = j;
        }
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        sp6 sp6Var = this.G0;
        SparseArray sparseArray = (SparseArray) sp6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            sp6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((dc7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            dc7 dc7Var = (dc7) arrayList.get(i4);
            if (dc7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = dc7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    gmc gmcVar = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!gmcVar.closed && (i = gmcVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = dc7Var.j1();
                    dc7 dc7Var2 = (dc7) sparseArray.get(j1);
                    if (dc7Var2 != null) {
                        dc7Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, dc7Var);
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

    public final void i0(bxb bxbVar, k2d k2dVar, bxb bxbVar2) {
        U(-bxbVar.id, k2dVar != null ? k2dVar.id : bxbVar2 != null ? bxbVar2.id : 0L);
    }

    public final oe2 i1(long j, boolean z, u86 u86Var) {
        y6c y6cVar;
        dxb P0 = P0(j);
        if (P0 == null || (y6cVar = P0.call) == null) {
            return null;
        }
        oe2 oe2Var = (oe2) this.i1.f(y6cVar.id);
        if (oe2Var == null && z) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.r1;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                if (P0.call != null) {
                    vae vaeVar = new vae();
                    vaeVar.call = P0.call;
                    vaeVar.limit = 20;
                    getConnectionsManager().sendRequest(vaeVar, new eg7((Object) this, j, (Object) u86Var, (byte) 11));
                }
            }
        }
        if (oe2Var == null || !(oe2Var.b instanceof b4c)) {
            return oe2Var;
        }
        return null;
    }

    public final void i3(k2d k2dVar, int i, boolean z, ubf ubfVar) {
        if (k2dVar != null) {
            HashSet hashSet = this.m1;
            if (ubfVar == null) {
                if (hashSet.contains(Long.valueOf(k2dVar.id))) {
                    return;
                }
                if (!z && this.n1.get(k2dVar.id) > 0) {
                    return;
                }
            }
            hashSet.add(Long.valueOf(k2dVar.id));
            kee keeVar = new kee();
            keeVar.id = u1(k2dVar);
            long j = k2dVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                r4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(keeVar, new zg7(this, k2dVar, j, ubfVar, i)), i);
        }
    }

    public final boolean i4(SharedPreferences.Editor editor, long j, boolean z) {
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

    public final void i5(final long j, final k2d k2dVar, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final yj7 yj7Var) {
        if (k2dVar == null || tL_chatAdminRights == null) {
            return;
        }
        final bxb O0 = O0(Long.valueOf(j));
        final boolean Y = qe2.Y(O0);
        if (qe2.T(O0)) {
            final etd etdVar = new etd();
            etdVar.channel = k1(O0);
            etdVar.user_id = u1(k2dVar);
            etdVar.admin_rights = tL_chatAdminRights;
            if (!TextUtils.isEmpty(str)) {
                etdVar.rank = str;
            }
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: jh7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b = 0;
                    mk7 mk7Var = mk7.this;
                    if (tL_error == null) {
                        mk7Var.d4((y1d) tLObject, false);
                        nm.i3(new zh7(mk7Var, j, runnable, (byte) 0), 1000L);
                        return;
                    }
                    boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                    yj7 yj7Var2 = yj7Var;
                    if (equals) {
                        bxb bxbVar = O0;
                        if (!qe2.Y(bxbVar) && qe2.y(3, bxbVar)) {
                            nm.h3(new yh7((ax7) mk7Var, (Object) k2dVar, (Object) bxbVar, (Object) yj7Var2, tL_error, (byte) 1));
                            return;
                        }
                    }
                    nm.h3(new ai7(mk7Var, tL_error, eVar, etdVar, z, Y));
                    if (yj7Var2 != null) {
                        nm.h3(new bi7(yj7Var2, tL_error, b));
                    }
                }
            };
            if (k2dVar.bot || !z2) {
                getConnectionsManager().sendRequest(etdVar, requestDelegate);
                return;
            } else {
                k(j, k2dVar, str2, eVar, true, new un6(this, etdVar, requestDelegate, (byte) 29), yj7Var);
                return;
            }
        }
        pzd pzdVar = new pzd();
        pzdVar.chat_id = j;
        pzdVar.user_id = u1(k2dVar);
        byte b = 0;
        boolean z4 = z3 || tL_chatAdminRights.change_info || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || tL_chatAdminRights.pin_messages || tL_chatAdminRights.add_admins || tL_chatAdminRights.manage_call;
        pzdVar.is_admin = z4;
        zk3 zk3Var = new zk3(this, j, runnable, eVar, pzdVar, yj7Var);
        if (z4 || z2 || !TextUtils.isEmpty(str2)) {
            k(j, k2dVar, str2, eVar, true, new kh7(this, pzdVar, zk3Var, b), yj7Var);
        } else {
            getConnectionsManager().sendRequest(pzdVar, zk3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(final long j, final k2d k2dVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final yj7 yj7Var, final ubf ubfVar, boolean z2) {
        final boolean z3;
        iyd iydVar;
        if (k2dVar == null) {
            if (yj7Var != null) {
                yj7Var.b(null);
            }
            if (ubfVar != null) {
                ubfVar.a(null);
                return;
            }
            return;
        }
        final bxb O0 = O0(Long.valueOf(j));
        final boolean T = qe2.T(O0);
        final boolean z4 = T && O0.megagroup;
        final sbc u1 = u1(k2dVar);
        if (str != null && (!T || z4)) {
            l6e l6eVar = new l6e();
            l6eVar.bot = u1;
            if (T) {
                l6eVar.peer = n1(-j);
            } else {
                m8c m8cVar = new m8c();
                l6eVar.peer = m8cVar;
                m8cVar.chat_id = j;
            }
            l6eVar.start_param = str;
            l6eVar.random_id = Utilities.b.nextLong();
            z3 = z2;
            iydVar = l6eVar;
        } else if (!T) {
            z3 = z2;
            iyd iydVar2 = new iyd();
            iydVar2.chat_id = j;
            iydVar2.fwd_limit = i;
            iydVar2.user_id = u1;
            iydVar = iydVar2;
        } else if (u1 instanceof xbc) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.n;
            if (arrayList.contains(valueOf)) {
                if (yj7Var != null) {
                    yj7Var.b(null);
                    return;
                }
                return;
            } else {
                xtd xtdVar = new xtd();
                xtdVar.channel = j1(j);
                z3 = z2;
                xtdVar.for_news = z3;
                arrayList.add(Long.valueOf(j));
                iydVar = xtdVar;
            }
        } else {
            z3 = z2;
            wtd wtdVar = new wtd();
            wtdVar.channel = j1(j);
            wtdVar.users.add(u1);
            iydVar = wtdVar;
        }
        final iyd iydVar3 = iydVar;
        getConnectionsManager().sendRequest(iydVar3, new RequestDelegate() { // from class: xf7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                y1d y1dVar;
                boolean z6;
                k2d k2dVar2;
                byte b;
                mk7 mk7Var;
                e eVar2;
                mk7 mk7Var2 = mk7.this;
                boolean z7 = T;
                sbc sbcVar = u1;
                long j2 = j;
                if (z7 && (sbcVar instanceof xbc)) {
                    nm.h3(new ki7(mk7Var2, j2, (byte) 11));
                }
                ubf ubfVar2 = ubfVar;
                Runnable runnable2 = runnable;
                k2d k2dVar3 = k2dVar;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        nm.h3(new y57(ubfVar2, runnable2, (byte) 24));
                        return;
                    }
                    if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        efd efdVar = new efd();
                        efdVar.updates = new d2d();
                        ejc ejcVar = new ejc();
                        ejcVar.user_id = k2dVar3.id;
                        ejcVar.premium_would_allow_invite = true;
                        ejcVar.premium_required_for_pm = true;
                        efdVar.missing_invitees.add(ejcVar);
                        nm.h3(new qh7((Object) mk7Var2, (Object) ubfVar2, (Object) efdVar, j2, (byte) 0));
                        return;
                    }
                    nm.h3(new gp0(ubfVar2, (byte) 10));
                    if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                        if (runnable2 != null) {
                            nm.h3(runnable2);
                            return;
                        }
                        return;
                    }
                    yj7 yj7Var2 = yj7Var;
                    e eVar3 = eVar;
                    TLMethod tLMethod = iydVar3;
                    boolean z8 = z4;
                    if (yj7Var2 != null) {
                        ry6 ry6Var = new ry6(mk7Var2, yj7Var2, tL_error, eVar3, tLMethod, z7, z8);
                        mk7Var = mk7Var2;
                        eVar2 = eVar3;
                        nm.h3(ry6Var);
                    } else {
                        mk7Var = mk7Var2;
                        eVar2 = eVar3;
                    }
                    nm.h3(new rh7(mk7Var, yj7Var2, tL_error, eVar2, tLMethod, z7, z8, sbcVar, (byte) 0));
                    return;
                }
                efd efdVar2 = null;
                if (tLObject instanceof mdd) {
                    y1dVar = ((mdd) tLObject).updates;
                } else {
                    if (tLObject instanceof ndd) {
                        nm.h3(new og2(mk7Var2, (ndd) tLObject, j2, (byte) 3));
                        return;
                    }
                    if (tLObject instanceof efd) {
                        efdVar2 = (efd) tLObject;
                        y1dVar = efdVar2.updates;
                    } else {
                        if (!(tLObject instanceof y1d)) {
                            ug4.d("unexpected " + tLObject + " in addUserToChat");
                            nm.h3(new gp0(ubfVar2, (byte) 11));
                            return;
                        }
                        y1dVar = (y1d) tLObject;
                    }
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= y1dVar.updates.size()) {
                        z6 = false;
                        break;
                    }
                    rvc rvcVar = y1dVar.updates.get(i2);
                    if ((rvcVar instanceof wyc) && (((wyc) rvcVar).message.action instanceof jec)) {
                        z6 = true;
                        break;
                    }
                    i2++;
                }
                mk7Var2.d4(y1dVar, false);
                if (efdVar2 != null && !efdVar2.missing_invitees.isEmpty()) {
                    nm.h3(new sh7((Object) mk7Var2, (Object) y1dVar, (Object) ubfVar2, (Object) efdVar2, j2, (byte) 0));
                    return;
                }
                y1d y1dVar2 = y1dVar;
                if (z7) {
                    if (!z3 && !z6 && (sbcVar instanceof xbc)) {
                        mk7Var2.C0(j2, true);
                    }
                    nm.i3(new ki7(mk7Var2, j2, (byte) 14), 1000L);
                }
                if (z7 && (sbcVar instanceof xbc)) {
                    nm.h3(new ki7(mk7Var2, j2, (byte) 12));
                    k2dVar2 = k2dVar3;
                    b = 1;
                    mk7Var2.getMessagesStorage().Y1(-j2, j2, new ArrayList(), null);
                } else {
                    k2dVar2 = k2dVar3;
                    b = 1;
                }
                if (runnable2 != null) {
                    nm.h3(new kh7(mk7Var2, y1dVar2, runnable2, b));
                }
                if (ubfVar2 != null) {
                    nm.h3(new gp0(ubfVar2, (byte) 9));
                }
                if (faf.D(k2dVar2) && !qe2.V(O0) && z6) {
                    nm.h3(new ki7(mk7Var2, j2, (byte) 13));
                }
            }
        });
    }

    public final void j0(bxb bxbVar, k2d k2dVar, bxb bxbVar2, int i) {
        long j = k2dVar != null ? k2dVar.id : bxbVar2 != null ? bxbVar2.id : 0L;
        if (i == 0) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new dl7(messagesStorage, -bxbVar.id, j, (byte) 3));
        }
        dtd dtdVar = new dtd();
        dtdVar.channel = k1(bxbVar);
        dtdVar.participant = k2dVar != null ? q1(k2dVar) : o1(bxbVar2);
        getConnectionsManager().sendRequest(dtdVar, new rv0((Object) this, (Object) bxbVar, (Object) k2dVar, (Object) bxbVar2, (byte) 11));
    }

    public final y4c j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, k2d k2dVar, bxb bxbVar) {
        if (k2dVar == null && bxbVar == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.remove("dialog_bar_invite" + j);
        edit.commit();
        if (gj3.B(j)) {
            return;
        }
        r3e r3eVar = new r3e();
        if (k2dVar != null) {
            r3eVar.peer = n1(k2dVar.id);
        } else {
            r3eVar.peer = n1(-bxbVar.id);
        }
        getConnectionsManager().sendRequest(r3eVar, new bg1((byte) 2));
    }

    public final void j3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        k3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, j3 != 0 ? i8 : 0, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void j4(long j, d1c d1cVar) {
        sp6 sp6Var = this.W;
        if (sp6Var.h(j) < 0) {
            if (!qe2.o0(this.currentAccount, j) || qe2.z(this.currentAccount, 24, j)) {
                zz6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                if (size > 0) {
                    g0c g0cVar = (g0c) arrayList.get(size - 1);
                    if (d1cVar.date < gj3.i(g0cVar, mediaDataController.U(g0cVar.id, 0L))) {
                        return;
                    }
                }
                q0c q0cVar = new q0c();
                q0cVar.id = j;
                q0cVar.draft = d1cVar;
                q0cVar.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                q0cVar.flags = (j >= 0 || !qe2.T(O0(Long.valueOf(-j)))) ? 0 : 1;
                sp6Var.k(j, q0cVar);
                arrayList.add(q0cVar);
                m5(null);
            }
        }
    }

    public final void j5(p7d p7dVar) {
        this.w5 = p7dVar;
        int i = this.currentAccount;
        long j = p7dVar.hash;
        this.x5.g(i, null, p7dVar);
        getNotificationCenter().k(ex7.a6, new Object[0]);
    }

    public final void k(long j, k2d k2dVar, String str, e eVar, boolean z, Runnable runnable, yj7 yj7Var) {
        j(j, k2dVar, 0, str, eVar, z, runnable, yj7Var, null, false);
    }

    public final void k0(w8c w8cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (w8cVar != null) {
            xbe xbeVar = new xbe();
            xbeVar.id = new ArrayList<>();
            xbeVar.id.add(w8cVar);
            W0(e).e(w8cVar.id);
            getConnectionsManager().sendRequest(xbeVar, null);
            return;
        }
        vj7 W0 = W0(e);
        ArrayList arrayList = W0.b;
        if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
            W0.e(photo.id);
        }
        zbe zbeVar = new zbe();
        zbeVar.id = new w8c((byte) 1);
        k2d b2 = b2(Long.valueOf(getUserConfig().e()));
        if (b2 == null) {
            b2 = getUserConfig().f();
        }
        if (b2 == null) {
            return;
        }
        if (b2.photo != null) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new dl7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
        }
        getNotificationCenter().k(ex7.l0, new Object[0]);
        getNotificationCenter().k(2, Integer.valueOf(A5));
        getConnectionsManager().sendRequest(zbeVar, new pe7(this, e, (byte) 4));
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        zxd zxdVar = new zxd();
        zxdVar.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(zxdVar, new bg1((byte) 2));
        Utilities.d.b(new ze7(this, (byte) 27));
        z4();
    }

    public final void k3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, xqe xqeVar, long j4) {
        int i14;
        xqe xqeVar2;
        TLRPC.TL_forumTopic g;
        if (z21.a) {
            StringBuilder o = nu8.o(j, "load messages in chat ", " topic_id ");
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
            ug4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (z21.a && xqeVar == null && i8 == 0) {
            xqeVar2 = new xqe("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            xqeVar2 = xqeVar;
        }
        if ((j3 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || gj3.B(j))) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new kl7(messagesStorage, xqe.d(xqeVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), xqeVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        xqe xqeVar3 = xqeVar2;
        bxb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            uwd uwdVar = new uwd();
            uwdVar.peer = n1(j);
            uwdVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(uwdVar, new nbf() { // from class: ug7
                @Override // nbf
                public final void a(Object obj, Object obj2) {
                    nad nadVar = (nad) obj;
                    if (nadVar == null || (nadVar instanceof pad)) {
                        return;
                    }
                    kfd kfdVar = new kfd();
                    ArrayList<k2c> arrayList = nadVar.messages;
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        k2c k2cVar = arrayList.get(i15);
                        i15++;
                        kfdVar.messages.add(v74.b(k2cVar));
                    }
                    mk7.this.Z3(kfdVar, kfdVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                }
            }), i5);
            return;
        }
        if (i8 == 5) {
            m2e m2eVar = new m2e();
            m2eVar.shortcut_id = (int) j3;
            m2eVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(m2eVar, new vg7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
            return;
        }
        if (j3 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                x2e x2eVar = new x2e();
                x2eVar.peer = n1(j);
                x2eVar.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(x2eVar, new vg7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!qe2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final f2e f2eVar = new f2e();
                g8c n1 = n1(j);
                v5c v5cVar = new v5c();
                v5cVar.peer = n1;
                f2eVar.peers.add(v5cVar);
                getConnectionsManager().sendRequest(f2eVar, new RequestDelegate() { // from class: xg7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        mk7 mk7Var = mk7.this;
                        int i15 = i5;
                        if (tLObject == null) {
                            nm.h3(new ya6(mk7Var, i15, f2eVar, tL_error, (byte) 9));
                            return;
                        }
                        ofd ofdVar = (ofd) tLObject;
                        if (ofdVar.dialogs.isEmpty()) {
                            return;
                        }
                        g0c g0cVar = ofdVar.dialogs.get(0);
                        if (g0cVar.top_message != 0) {
                            zdd zddVar = new zdd();
                            zddVar.chats = ofdVar.chats;
                            zddVar.users = ofdVar.users;
                            zddVar.dialogs = ofdVar.dialogs;
                            zddVar.messages = ofdVar.messages;
                            mk7Var.getMessagesStorage().j1(zddVar, 2);
                        }
                        mk7Var.k3(j, j2, z, i, i2, i3, false, i4, i15, i6, g0cVar.top_message, 0, j3, i9, i10, g0cVar.unread_count, i12, z3, g0cVar.unread_mentions_count, false, z6, z7, null, 0L);
                    }
                });
                return;
            }
            q1e q1eVar = new q1e();
            q1eVar.peer = n1(j);
            if (i6 == 4) {
                q1eVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                q1eVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                q1eVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                q1eVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && qe2.T(O0)) {
                q1eVar.add_offset = -1;
                q1eVar.limit++;
            }
            q1eVar.limit = i;
            q1eVar.offset_id = i2;
            q1eVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(q1eVar, new wg7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, q1eVar, (byte) 2)), i5);
            return;
        }
        if (i8 == 3 || qe2.p0(O0)) {
            v2e v2eVar = new v2e();
            v2eVar.peer = n1(j3);
            if (qe2.p0(O0)) {
                v2eVar.parent_peer = n1(j);
            }
            if (i6 == 4) {
                v2eVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                v2eVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                v2eVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                v2eVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && qe2.T(O0)) {
                v2eVar.add_offset = -1;
                v2eVar.limit++;
            }
            v2eVar.limit = i;
            v2eVar.offset_id = i2;
            v2eVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(v2eVar, new wg7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, v2eVar, (byte) 0)), i5);
            return;
        }
        if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            k3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, xqeVar3, 0L);
            return;
        }
        if (i8 == 0) {
            q2e q2eVar = new q2e();
            q2eVar.peer = n1(j);
            q2eVar.msg_id = (int) j3;
            q2eVar.offset_date = i3;
            if (i6 == 4) {
                q2eVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                q2eVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                q2eVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                q2eVar.add_offset = (-i) + 10;
            } else if (j < 0 && i2 != 0 && qe2.T(O0)) {
                q2eVar.add_offset = -1;
                q2eVar.limit++;
            }
            q2eVar.limit = i;
            q2eVar.offset_id = i2;
            q2eVar.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(q2eVar, new wg7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, q2eVar)), i5);
        }
    }

    public final void k4(TLRPC.EncryptedChat encryptedChat, boolean z) {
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

    public final void l(bxb bxbVar, e eVar, ArrayList arrayList, int i, pv2 pv2Var, pv2 pv2Var2, s28 s28Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        efd efdVar = new efd();
        efdVar.updates = new d2d();
        bxb bxbVar2 = bxbVar;
        long j = bxbVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            k2d k2dVar = (k2d) arrayList.get(i2);
            j(j, k2dVar, i, null, eVar, false, new y57(pv2Var, k2dVar, (byte) 27), new ao6(pv2Var2, k2dVar, (byte) 14), new dg7(this, efdVar, iArr, size, bxbVar2, s28Var), false);
            n4(k2dVar, false, false);
            bxbVar2 = bxbVar;
        }
    }

    public final void l2(xle xleVar, wle wleVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        if (wleVar != null) {
            tL_theme = wleVar.r;
            str = wleVar.o;
        } else {
            tL_theme = xleVar.J;
            str = xleVar.e;
        }
        boolean z2 = wleVar == null && xleVar.h;
        boolean z3 = wleVar != null ? wleVar.q : xleVar.n;
        eod eodVar = new eod();
        eodVar.dark = z;
        if (tL_theme != null) {
            eodVar.format = "android";
            pbc pbcVar = new pbc();
            pbcVar.id = tL_theme.id;
            pbcVar.access_hash = tL_theme.access_hash;
            eodVar.theme = pbcVar;
        }
        byte b = 2;
        getConnectionsManager().sendRequest(eodVar, new bg1(b));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fod fodVar = new fod();
        ccc cccVar = new ccc();
        cccVar.slug = str;
        fodVar.wallpaper = cccVar;
        o4d o4dVar = new o4d();
        fodVar.settings = o4dVar;
        o4dVar.blur = z2;
        o4dVar.motion = z3;
        getConnectionsManager().sendRequest(fodVar, new bg1(b));
    }

    public final void l3(k2d k2dVar, bxb bxbVar, boolean z) {
        long j;
        if (k2dVar != null) {
            j = k2dVar.id;
        } else if (bxbVar == null) {
            return;
        } else {
            j = -bxbVar.id;
        }
        sp6 sp6Var = this.p0;
        if (sp6Var.h(j) < 0) {
            if (z21.a) {
                ug4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (z21.a) {
                    ug4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            sp6Var.k(j, Boolean.TRUE);
            g2e g2eVar = new g2e();
            if (k2dVar != null) {
                g2eVar.peer = n1(k2dVar.id);
            } else {
                g2eVar.peer = n1(-bxbVar.id);
            }
            getConnectionsManager().sendRequest(g2eVar, new pe7(this, j, (byte) 17));
        }
    }

    public final void l4(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k4((TLRPC.EncryptedChat) arrayList.get(i), true);
        }
    }

    public final boolean l5() {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            return this.k5.sensitive_enabled;
        }
        Set set = this.Q3;
        return set == null || set.contains("sensitive");
    }

    public final void m(String str, boolean z) {
        rpd rpdVar = new rpd();
        rpdVar.flags |= 1;
        rpdVar.open_external_browser = z;
        rpdVar.url = str;
        getConnectionsManager().sendRequestTyped(rpdVar, new sf7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            sj7[] sj7VarArr = this.Q;
            if (i >= sj7VarArr.length) {
                return p2();
            }
            if (w0(sj7VarArr[i])) {
                return true;
            }
            i++;
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(ex7.I5, Integer.valueOf(i));
    }

    public final void m3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            byte b = 0;
            if (getUserConfig().j().getBoolean("2pinnedDialogsLoaded" + i, false)) {
                return;
            }
            sparseIntArray.put(i, 1);
            h2e h2eVar = new h2e();
            h2eVar.folder_id = i;
            getConnectionsManager().sendRequest(h2eVar, new pf7(this, i, b));
        }
    }

    public final void m4(long j, oe2 oe2Var) {
        this.i1.k(oe2Var.b.id, oe2Var);
        this.j1.k(j, oe2Var);
        dxb P0 = P0(j);
        if (P0 != null) {
            P0.call = oe2Var.h(oe2Var.a);
        }
        getNotificationCenter().k(ex7.x2, Long.valueOf(j), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
        h3(0, j, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x031c, code lost:
    
        if (r6 < r29.R) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04d6, code lost:
    
        if ((r3 > r19 ? qe2.v0(r2, w1(r2).b2(java.lang.Long.valueOf(r3))) : qe2.X(r2, w1(r2).O0(java.lang.Long.valueOf(-r3)))) == false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(sp6 sp6Var) {
        boolean z;
        TLRPC.EncryptedChat c1;
        bxb O0;
        ArrayList arrayList;
        TLRPC.EncryptedChat c12;
        k2d f;
        g0c g0cVar;
        long j;
        long j2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        bxb bxbVar;
        boolean z2;
        boolean z3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Message message;
        int i;
        bxb O02;
        LongSparseIntArray longSparseIntArray;
        sp6 sp6Var2;
        LongSparseIntArray longSparseIntArray2;
        if (sp6Var == null && a.x) {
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
        sp6 sp6Var3 = this.W;
        LongSparseIntArray longSparseIntArray3 = this.P4;
        longSparseIntArray3.clear();
        LongSparseIntArray longSparseIntArray4 = this.Q4;
        longSparseIntArray4.clear();
        sp6 sp6Var4 = this.S4;
        sp6Var4.b();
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
            g0c g0cVar2 = (g0c) arrayList2.get(i2);
            if (g0cVar2 instanceof r0c) {
                long j3 = g0cVar2.community_id;
                bxb O03 = O0(Long.valueOf(j3));
                if ((O03 == null || O03.collapsed_in_dialogs) && sp6Var4.f(j3) == null) {
                    sp6Var4.k(j3, g0cVar2);
                    i2++;
                } else {
                    arrayList2.remove(i2);
                    i2--;
                    size--;
                    i2++;
                }
            } else {
                long j4 = g0cVar2.id;
                if (j4 < 0) {
                    bxb O04 = O0(Long.valueOf(-j4));
                    if (qe2.Y(O04)) {
                        arrayList2.remove(i2);
                        i2--;
                        size--;
                    } else if (qe2.X(this.currentAccount, O04)) {
                        long j5 = O04.linked_community_id;
                        longSparseIntArray3.put(j5, Math.max(longSparseIntArray3.get(j5), g0cVar2.last_message_date));
                        longSparseIntArray4.put(j5, X0(g0cVar2) + longSparseIntArray4.get(j5));
                        if (g0cVar2.unread_mark) {
                            longSparseIntArray5.put(j5, 1);
                        }
                    }
                } else if (j4 > 0) {
                    k2d b2 = b2(Long.valueOf(j4));
                    if (qe2.v0(this.currentAccount, b2)) {
                        long j6 = b2.linked_community_id;
                        longSparseIntArray3.put(j6, Math.max(longSparseIntArray3.get(j6), g0cVar2.last_message_date));
                        longSparseIntArray4.put(j6, X0(g0cVar2) + longSparseIntArray4.get(j6));
                        if (g0cVar2.unread_mark) {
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
        zdd zddVar = null;
        while (i3 < size2) {
            boolean z4 = z;
            long keyAt = longSparseIntArray3.keyAt(i3);
            int valueAt = longSparseIntArray3.valueAt(i3);
            long j8 = j7;
            int i4 = longSparseIntArray4.get(keyAt);
            boolean z6 = longSparseIntArray5.get(keyAt) > 0 ? z4 : false;
            LongSparseIntArray longSparseIntArray6 = longSparseIntArray3;
            g0c g0cVar3 = (g0c) sp6Var4.f(keyAt);
            if (g0cVar3 != null) {
                g0cVar3.unread_count = i4;
                g0cVar3.last_message_date = valueAt;
                g0cVar3.unread_mark = z6;
                longSparseIntArray = longSparseIntArray4;
                sp6Var2 = sp6Var4;
                longSparseIntArray2 = longSparseIntArray5;
            } else {
                longSparseIntArray = longSparseIntArray4;
                long j9 = -keyAt;
                sp6Var2 = sp6Var4;
                g0c g0cVar4 = (g0c) sp6Var3.f(j9);
                longSparseIntArray2 = longSparseIntArray5;
                if (g0cVar4 instanceof r0c) {
                    g0cVar4.unread_count = i4;
                    g0cVar4.last_message_date = valueAt;
                    g0cVar4.unread_mark = z6;
                    arrayList2.add(g0cVar4);
                } else {
                    r0c r0cVar = new r0c();
                    r0cVar.community_id = keyAt;
                    if (g0cVar4 != null) {
                        r0cVar.pinned = g0cVar4.pinned;
                        r0cVar.pinnedNum = g0cVar4.pinnedNum;
                        r0cVar.notify_settings = g0cVar4.notify_settings;
                    } else {
                        r0cVar.notify_settings = new alc();
                    }
                    r0cVar.unread_mark = z6;
                    r0cVar.last_message_date = valueAt;
                    r0cVar.unread_count = i4;
                    gj3.w(r0cVar);
                    sp6Var3.k(j9, r0cVar);
                    arrayList2.add(r0cVar);
                    if (g0cVar4 == null) {
                        if (zddVar == null) {
                            zddVar = new zdd();
                        }
                        zddVar.dialogs.add(r0cVar);
                    }
                }
            }
            i3++;
            z = z4;
            j7 = j8;
            longSparseIntArray4 = longSparseIntArray;
            longSparseIntArray3 = longSparseIntArray6;
            longSparseIntArray5 = longSparseIntArray2;
            sp6Var4 = sp6Var2;
        }
        boolean z7 = z;
        long j10 = j7;
        if (zddVar != null) {
            getMessagesStorage().j1(zddVar, 2);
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
        sj7[] sj7VarArr = this.Q;
        if (sj7VarArr[0] != null || sj7VarArr[z7 ? 1 : 0] != null) {
            int i7 = 0;
            while (true) {
                sj7[] sj7VarArr2 = this.Q;
                if (i7 >= sj7VarArr2.length) {
                    break;
                }
                sj7 sj7Var = sj7VarArr2[i7];
                this.x4 = sj7Var;
                if (sj7Var != null) {
                    ArrayList arrayList5 = sj7Var.k;
                    ArrayList arrayList6 = sj7Var.l;
                    arrayList5.clear();
                    arrayList6.clear();
                    boolean w0 = w0(this.x4);
                    try {
                        Collections.sort(this.y, this.y4);
                    } catch (Exception e2) {
                        ug4.g(e2, z7);
                    }
                    int size3 = this.y.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        g0c g0cVar5 = (g0c) this.y.get(i8);
                        boolean z8 = g0cVar5 instanceof r0c;
                        if ((g0cVar5 instanceof q0c) || z8) {
                            long j11 = g0cVar5.id;
                            if (!z8 || (O0 = O0(Long.valueOf(-j11))) == null || O0.collapsed_in_dialogs) {
                                if (gj3.B(j11) && (c1 = c1(Integer.valueOf((int) (j11 & 4294967295L)))) != null) {
                                    j11 = c1.user_id;
                                }
                                if (this.x4.b(getAccountInstance(), j11, g0cVar5, w0 && E2(g0cVar5, j11))) {
                                    if (x(g0cVar5)) {
                                        arrayList6.add(g0cVar5);
                                    }
                                    arrayList5.add(g0cVar5);
                                }
                            }
                        }
                    }
                    G3(this.x4, arrayList5);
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
        g0c g0cVar6 = this.v2;
        if (g0cVar6 != null) {
            long j12 = g0cVar6.id;
            if (j12 < j10 && (O02 = O0(Long.valueOf(-j12))) != null && !O02.left) {
                this.w2 = false;
            }
        }
        int size4 = this.y.size();
        boolean z9 = false;
        int i9 = 0;
        while (i9 < size4) {
            g0c g0cVar7 = (g0c) this.y.get(i9);
            if (g0cVar7 instanceof q0c) {
                ArrayList arrayList7 = (ArrayList) this.X.f(g0cVar7.id);
                if (arrayList7 != null) {
                    int i10 = Integer.MIN_VALUE;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        dc7 dc7Var = (dc7) arrayList7.get(i11);
                        if (dc7Var != null && (message = dc7Var.k) != null && (i = message.date) > i10) {
                            i10 = i;
                        }
                    }
                    if (i10 > Integer.MIN_VALUE) {
                    }
                }
                if (!gj3.B(g0cVar7.id)) {
                    this.I.add(g0cVar7);
                    boolean x = gj3.x(g0cVar7);
                    long j13 = g0cVar7.id;
                    if (x) {
                        bxb O05 = O0(Long.valueOf(-j13));
                        if (O05 != null && ((z2 = O05.creator) || (((z3 = O05.megagroup) && (((tL_chatAdminRights3 = O05.admin_rights) != null && (tL_chatAdminRights3.post_messages || tL_chatAdminRights3.add_admins)) || (tL_chatBannedRights = O05.default_banned_rights) == null || !tL_chatBannedRights.invite_users)) || (!z3 && (tL_chatAdminRights2 = O05.admin_rights) != null && tL_chatAdminRights2.add_admins)))) {
                            if (!z2) {
                                boolean z10 = O05.megagroup;
                                TLRPC.TL_chatAdminRights tL_chatAdminRights4 = O05.admin_rights;
                                if (!z10 ? tL_chatAdminRights4 == null : tL_chatAdminRights4 == null) {
                                    this.J.add(g0cVar7);
                                }
                            }
                            if (O05.megagroup) {
                                this.L.add(g0cVar7);
                            } else {
                                this.K.add(g0cVar7);
                            }
                        }
                        if (O05 == null || !O05.megagroup) {
                            this.M.add(g0cVar7);
                        } else {
                            this.P.add(g0cVar7);
                        }
                    } else if (j13 < j10) {
                        if (sp6Var == null || (bxbVar = (bxb) sp6Var.f(-j13)) == null || bxbVar.migrated_to == null) {
                            bxb O06 = O0(Long.valueOf(-g0cVar7.id));
                            if (O06 != null && (((tL_chatAdminRights = O06.admin_rights) != null && (tL_chatAdminRights.add_admins || tL_chatAdminRights.invite_users)) || O06.creator)) {
                                if (O06.creator) {
                                    this.L.add(g0cVar7);
                                } else {
                                    this.J.add(g0cVar7);
                                }
                            }
                            this.P.add(g0cVar7);
                        } else {
                            this.y.remove(i9);
                            i9--;
                            size4--;
                        }
                    } else if (j13 != e) {
                        this.N.add(g0cVar7);
                        if (!faf.A(g0cVar7.id) && g0cVar7.id != 489000) {
                            this.O.add(g0cVar7);
                        }
                    }
                }
                if (x(g0cVar7) && g0cVar7.folder_id == 0) {
                    long j14 = g0cVar7.id;
                    ArrayList arrayList8 = this.H;
                    if (j14 == e) {
                        arrayList8.add(0, g0cVar7);
                        z9 = true;
                    } else {
                        arrayList8.add(g0cVar7);
                    }
                }
                boolean z11 = z9;
                if (!H2(g0cVar7.id) && (X0(g0cVar7) != 0 || g0cVar7.unread_mark)) {
                    t2(g0cVar7.id, 0L, null);
                }
                g0cVar = this.v2;
                if (g0cVar == null && g0cVar7.id == g0cVar.id && this.w2) {
                    this.y.remove(i9);
                    i9--;
                    size4--;
                } else {
                    sp6 sp6Var5 = this.x;
                    j = g0cVar7.id;
                    if (j <= j10) {
                        k2d b22 = b2(Long.valueOf(j));
                        if (b22 != null) {
                            j2 = b22.linked_community_id;
                            if (j2 != j10) {
                                ArrayList arrayList9 = (ArrayList) sp6Var5.f(j2);
                                if (arrayList9 == null) {
                                    arrayList9 = zt6.s(sp6Var5, j2);
                                }
                                arrayList9.add(g0cVar7);
                                int i12 = this.currentAccount;
                                long j15 = g0cVar7.id;
                            }
                        }
                        d(-1, g0cVar7);
                    } else {
                        bxb O07 = O0(Long.valueOf(-j));
                        if (O07 != null) {
                            j2 = O07.linked_community_id;
                            if (j2 != j10) {
                            }
                        }
                        d(-1, g0cVar7);
                    }
                }
                z9 = z11;
            } else {
                if (g0cVar7 instanceof r0c) {
                    bxb O08 = O0(Long.valueOf(-g0cVar7.id));
                    if (O08 != null && O08.collapsed_in_dialogs) {
                        this.H.add(g0cVar7);
                    }
                }
                boolean z112 = z9;
                if (!H2(g0cVar7.id)) {
                    t2(g0cVar7.id, 0L, null);
                }
                g0cVar = this.v2;
                if (g0cVar == null) {
                }
                sp6 sp6Var52 = this.x;
                j = g0cVar7.id;
                if (j <= j10) {
                }
                z9 = z112;
            }
            i9++;
        }
        g0c g0cVar8 = this.v2;
        if (g0cVar8 != null && this.w2) {
            this.y.add(0, g0cVar8);
            d(-2, this.v2);
        }
        if (!z9 && (f = getUserConfig().f()) != null) {
            q0c q0cVar = new q0c();
            q0cVar.id = f.id;
            q0cVar.notify_settings = new alc();
            llc llcVar = new llc();
            q0cVar.peer = llcVar;
            llcVar.user_id = f.id;
            this.H.add(0, q0cVar);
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
            sj7[] sj7VarArr3 = this.Q;
            if (i15 >= sj7VarArr3.length) {
                break;
            }
            sj7 sj7Var2 = sj7VarArr3[i15];
            if (y2(sj7Var2)) {
                ArrayList arrayList10 = sj7Var2.k;
                for (int size5 = arrayList10.size() - 1; size5 >= 0; size5--) {
                    g0c g0cVar9 = (g0c) arrayList10.get(size5);
                    if (!w2(g0cVar9)) {
                        if (!E2(g0cVar9, (!gj3.B(g0cVar9.id) || (c12 = c1(Integer.valueOf((int) (g0cVar9.id & 4294967295L)))) == null) ? g0cVar9.id : c12.user_id)) {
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
            g0c g0cVar10 = (g0c) arrayList.get(i16);
            if ((g0cVar10 instanceof s0c) || w2(g0cVar10) || E2(g0cVar10, g0cVar10.id)) {
                this.w4.add(g0cVar10);
            }
        }
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            g0c g0cVar = (g0c) arrayList.get(i);
            if (g0cVar.peer != null && (g0cVar.notify_settings instanceof alc)) {
                rz7 rz7Var = getNotificationsController().k0;
                rz7Var.getClass();
                long G1 = dc7.G1(g0cVar.peer);
                if ((g0cVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(zt6.n(G1, "silent_"), g0cVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rz7Var.a);
                zkc zkcVar = g0cVar.notify_settings;
                if ((zkcVar.flags & 4) == 0) {
                    edit.remove("notify2_" + G1);
                } else if (zkcVar.mute_until <= connectionsManager.getCurrentTime()) {
                    edit.putInt("notify2_" + G1, 0);
                } else if (g0cVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                    edit.putInt("notify2_" + G1, 2);
                    g0cVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                } else {
                    edit.putInt("notify2_" + G1, 3);
                    edit.putInt(zt6.n(G1, "notifyuntil_"), g0cVar.notify_settings.mute_until);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new lf7(this, i, (byte) 1));
        if (sparseArray != null) {
            nm.h3(new oj6((Object) this, j, (Object) sparseArray, (byte) 4));
        }
    }

    public final g8c n1(long j) {
        if (j == getUserConfig().e()) {
            return new p8c();
        }
        if (j >= 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.access_hash == 0) {
                long j2 = b2.fromMessageDialogId;
                if (j2 != 0 && j2 != j && b2.fromMessageId != 0) {
                    r8c r8cVar = new r8c();
                    r8cVar.user_id = j;
                    r8cVar.peer = n1(b2.fromMessageDialogId);
                    r8cVar.msg_id = b2.fromMessageId;
                    return r8cVar;
                }
            }
            q8c q8cVar = new q8c();
            q8cVar.user_id = j;
            if (b2 != null) {
                q8cVar.access_hash = b2.access_hash;
            }
            return q8cVar;
        }
        long j3 = -j;
        bxb O0 = O0(Long.valueOf(j3));
        if (!qe2.T(O0)) {
            m8c m8cVar = new m8c();
            m8cVar.chat_id = j3;
            return m8cVar;
        }
        if (O0 != null && O0.access_hash == 0) {
            long j4 = O0.fromMessageDialogId;
            if (j4 != 0 && j4 != j && O0.fromMessageId != 0) {
                j8c j8cVar = new j8c();
                j8cVar.channel_id = j3;
                j8cVar.peer = n1(O0.fromMessageDialogId);
                j8cVar.msg_id = O0.fromMessageId;
                return j8cVar;
            }
        }
        i8c i8cVar = new i8c();
        i8cVar.channel_id = j3;
        i8cVar.access_hash = O0.access_hash;
        return i8cVar;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(boolean z, b81 b81Var) {
        if (b81Var != null) {
            this.C4 = b81Var;
        }
        if (getUserConfig().o()) {
            if (z) {
                getUserConfig().T = false;
                getUserConfig().u(false);
            } else if (getUserConfig().T) {
                return;
            }
            getConnectionsManager().sendRequest(new r0e((byte) 1), new re7(this, (byte) 19));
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
    public final boolean n4(k2d k2dVar, boolean z, boolean z2) {
        boolean z3;
        k2d k2dVar2;
        ConcurrentHashMap concurrentHashMap;
        h3d h3dVar;
        h3d h3dVar2;
        long j;
        int i;
        String str;
        int i2;
        String str2;
        if (k2dVar != null) {
            byte b = 1;
            if (z) {
                long j2 = k2dVar.id;
                if (j2 / 1000 != 333 && j2 != 777000) {
                    z3 = true;
                    Long valueOf = Long.valueOf(k2dVar.id);
                    ConcurrentHashMap concurrentHashMap2 = this.d;
                    k2dVar2 = (k2d) concurrentHashMap2.get(valueOf);
                    if (k2dVar2 == k2dVar || z2) {
                        concurrentHashMap = this.e;
                        if (k2dVar2 != null && !TextUtils.isEmpty(k2dVar2.username)) {
                            concurrentHashMap.remove(k2dVar2.username.toLowerCase());
                        }
                        if (k2dVar2 != null && k2dVar2.usernames != null) {
                            for (i2 = 0; i2 < k2dVar2.usernames.size(); i2++) {
                                a4d a4dVar = k2dVar2.usernames.get(i2);
                                if (a4dVar != null && (str2 = a4dVar.username) != null) {
                                    concurrentHashMap.remove(str2.toLowerCase());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(k2dVar.username)) {
                            concurrentHashMap.put(k2dVar.username.toLowerCase(), k2dVar);
                        }
                        if (k2dVar.usernames != null) {
                            for (int i3 = 0; i3 < k2dVar.usernames.size(); i3++) {
                                a4d a4dVar2 = k2dVar.usernames.get(i3);
                                if (a4dVar2 != null && (str = a4dVar2.username) != null && a4dVar2.active) {
                                    concurrentHashMap.put(str.toLowerCase(), k2dVar);
                                }
                            }
                        }
                        C5(k2dVar.id, k2dVar.emoji_status);
                        if (k2dVar2 != null && k2dVar2.access_hash == 0) {
                            j = k2dVar.fromMessageDialogId;
                            if (j != 0 && (i = k2dVar.fromMessageId) != 0) {
                                k2dVar2.fromMessageDialogId = j;
                                k2dVar2.fromMessageId = i;
                            }
                        }
                        if (!k2dVar.min) {
                            if (k2dVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(k2dVar.id), k2dVar);
                                return false;
                            }
                            if (!z3) {
                                e2().b(k2dVar2, k2dVar);
                                if (k2dVar.bot) {
                                    String str3 = k2dVar.username;
                                    if (str3 != null) {
                                        k2dVar2.username = str3;
                                        k2dVar2.flags |= 8;
                                    } else {
                                        k2dVar2.flags &= -9;
                                        k2dVar2.username = null;
                                    }
                                }
                                if (k2dVar.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                                    if (userProfilePhoto != null) {
                                        k2dVar2.photo = userProfilePhoto;
                                        k2dVar2.flags |= 32;
                                        return false;
                                    }
                                    k2dVar2.flags &= -33;
                                    k2dVar2.photo = null;
                                    return false;
                                }
                            }
                        } else if (!z3) {
                            concurrentHashMap2.put(Long.valueOf(k2dVar.id), k2dVar);
                            if (k2dVar.id == getUserConfig().e()) {
                                getUserConfig().v(k2dVar);
                                getUserConfig().u(true);
                            }
                            e2().b(k2dVar2, k2dVar);
                            if (k2dVar.bot) {
                                Long valueOf2 = Long.valueOf(k2dVar.id);
                                ConcurrentHashMap concurrentHashMap3 = this.o1;
                                Integer num = (Integer) concurrentHashMap3.get(valueOf2);
                                if (num != null && k2dVar.bot_info_version > num.intValue()) {
                                    concurrentHashMap3.put(Long.valueOf(k2dVar.id), Integer.valueOf(k2dVar.bot_info_version));
                                    nm.h3(new gf7(this, k2dVar, b));
                                }
                            }
                            if (k2dVar2 != null && (h3dVar = k2dVar.status) != null && (h3dVar2 = k2dVar2.status) != null && h3dVar.expires != h3dVar2.expires) {
                                return true;
                            }
                        } else {
                            if (k2dVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(k2dVar.id), k2dVar);
                                return false;
                            }
                            if (k2dVar2.min) {
                                if (k2dVar2.bot) {
                                    String str4 = k2dVar2.username;
                                    if (str4 != null) {
                                        k2dVar.username = str4;
                                        k2dVar.flags |= 8;
                                    } else {
                                        k2dVar.flags &= -9;
                                        k2dVar.username = null;
                                    }
                                }
                                if (k2dVar2.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto2 = k2dVar2.photo;
                                    if (userProfilePhoto2 != null) {
                                        k2dVar.photo = userProfilePhoto2;
                                        k2dVar.flags |= 32;
                                    } else {
                                        k2dVar.flags &= -33;
                                        k2dVar.photo = null;
                                    }
                                }
                                concurrentHashMap2.put(Long.valueOf(k2dVar.id), k2dVar);
                            }
                        }
                    }
                }
            }
            z3 = false;
            Long valueOf3 = Long.valueOf(k2dVar.id);
            ConcurrentHashMap concurrentHashMap22 = this.d;
            k2dVar2 = (k2d) concurrentHashMap22.get(valueOf3);
            if (k2dVar2 == k2dVar) {
            }
            concurrentHashMap = this.e;
            if (k2dVar2 != null) {
                concurrentHashMap.remove(k2dVar2.username.toLowerCase());
            }
            if (k2dVar2 != null) {
                while (i2 < k2dVar2.usernames.size()) {
                }
            }
            if (!TextUtils.isEmpty(k2dVar.username)) {
            }
            if (k2dVar.usernames != null) {
            }
            C5(k2dVar.id, k2dVar.emoji_status);
            if (k2dVar2 != null) {
                j = k2dVar.fromMessageDialogId;
                if (j != 0) {
                    k2dVar2.fromMessageDialogId = j;
                    k2dVar2.fromMessageId = i;
                }
            }
            if (!k2dVar.min) {
            }
        }
        return false;
    }

    public final boolean n5() {
        return !this.r4.g3.f;
    }

    public final void o(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            g0c g0cVar = (g0c) arrayList.get(i);
            if (g0cVar instanceof q0c) {
                ukc ukcVar = g0cVar.peer;
                if (ukcVar instanceof llc) {
                    long j = ukcVar.user_id;
                    if (v2(j) != g0cVar.spam) {
                        if (editor == null) {
                            editor = this.c4.edit();
                        }
                        i4(editor, j, g0cVar.spam);
                        if (g0cVar.spam) {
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
            nm.h3(new we7(this, arrayList2, (byte) 3));
        }
    }

    public final void o0(boolean z) {
        l2d c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().r2(c2, false);
            if (z) {
                ppd ppdVar = new ppd();
                ppdVar.enabled = false;
                getConnectionsManager().sendRequest(ppdVar, null);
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
        i3(b2(Long.valueOf(j)), i, true, null);
    }

    public final void o3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new g3e(), new re7(this, (byte) 11));
    }

    public final void o4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            if (n4((k2d) arrayList.get(i), z, false)) {
                z2 = true;
            }
        }
        if (z2) {
            nm.h3(new ei7(this, (byte) 12));
        }
    }

    public final void o5(bxb bxbVar, int i, boolean z, do1 do1Var) {
        if (bxbVar == null) {
            return;
        }
        Utilities.d.b(new nn3(this, bxbVar, z, i, do1Var));
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            xxc xxcVar = (xxc) arrayList.get(i);
            int size2 = xxcVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                h3c h3cVar = xxcVar.folder_peers.get(i2);
                g0c g0cVar = (g0c) this.W.f(gj3.n(h3cVar.peer));
                if (g0cVar != null) {
                    int i3 = g0cVar.folder_id;
                    int i4 = h3cVar.folder_id;
                    if (i3 != i4) {
                        g0cVar.pinned = false;
                        g0cVar.pinnedNum = 0;
                        g0cVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().N1(((xxc) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().w1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new im7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final g8c p1(ukc ukcVar) {
        if (ukcVar instanceof jlc) {
            m8c m8cVar = new m8c();
            m8cVar.chat_id = ukcVar.chat_id;
            return m8cVar;
        }
        if (!(ukcVar instanceof hlc)) {
            k2d b2 = b2(Long.valueOf(ukcVar.user_id));
            if (b2 == null || b2.access_hash != 0 || b2.fromMessageDialogId == 0 || b2.fromMessageId == 0) {
                q8c q8cVar = new q8c();
                q8cVar.user_id = ukcVar.user_id;
                if (b2 != null) {
                    q8cVar.access_hash = b2.access_hash;
                }
                return q8cVar;
            }
            r8c r8cVar = new r8c();
            r8cVar.user_id = ukcVar.user_id;
            r8cVar.peer = n1(b2.fromMessageDialogId);
            r8cVar.msg_id = b2.fromMessageId;
            return r8cVar;
        }
        bxb O0 = O0(Long.valueOf(ukcVar.channel_id));
        if (O0 != null && O0.access_hash == 0) {
            long j = O0.fromMessageDialogId;
            if (j != 0 && j != ukcVar.channel_id && O0.fromMessageId != 0) {
                j8c j8cVar = new j8c();
                j8cVar.channel_id = ukcVar.channel_id;
                j8cVar.peer = n1(O0.fromMessageDialogId);
                j8cVar.msg_id = O0.fromMessageId;
                return j8cVar;
            }
        }
        i8c i8cVar = new i8c();
        i8cVar.channel_id = ukcVar.channel_id;
        if (O0 != null) {
            i8cVar.access_hash = O0.access_hash;
        }
        return i8cVar;
    }

    public final boolean p2() {
        return this.L0.size() > 1 && this.u4.contains(0);
    }

    public final void p3(long j, bxb bxbVar) {
        g8c i8cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (bxbVar instanceof fzb) {
            long j2 = bxbVar.id;
            sp6 sp6Var = this.X0;
            if (sp6Var.h(j2) < 0) {
                long j3 = bxbVar.access_hash;
                if (j3 == 0 && bxbVar.fromMessageDialogId != 0 && bxbVar.fromMessageId != 0) {
                    i8cVar = new j8c();
                    i8cVar.channel_id = bxbVar.id;
                    i8cVar.peer = n1(bxbVar.fromMessageDialogId);
                    i8cVar.msg_id = bxbVar.fromMessageId;
                } else if (j3 == 0) {
                    if (j != 0) {
                        getMessagesStorage().w1(j);
                        return;
                    }
                    return;
                } else {
                    i8cVar = new i8c();
                    i8cVar.channel_id = bxbVar.id;
                    i8cVar.access_hash = bxbVar.access_hash;
                }
                sp6Var.k(bxbVar.id, Boolean.TRUE);
                f2e f2eVar = new f2e();
                v5c v5cVar = new v5c();
                v5cVar.peer = i8cVar;
                f2eVar.peers.add(v5cVar);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(bxbVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        bxbVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        ug4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(f2eVar, new eg7((Object) this, j, (Object) bxbVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(f2eVar, new eg7((Object) this, j, (Object) bxbVar, (byte) 5));
            }
        }
    }

    public final void p4(int i, String str) {
        if (TextUtils.isEmpty(str) || this.h2 || getUserConfig().e() == 0) {
            return;
        }
        if (getUserConfig().d && str.equals(apa.f)) {
            return;
        }
        this.h2 = true;
        this.i2 = SystemClock.elapsedRealtime();
        if (apa.k == null) {
            apa.k = new byte[256];
            Utilities.b.nextBytes(apa.k);
            apa.z();
        }
        god godVar = new god();
        godVar.other_uids = new ArrayList<>();
        godVar.token_type = i;
        godVar.token = str;
        byte b = 0;
        godVar.no_muted = false;
        godVar.secret = apa.k;
        for (int i2 = 0; i2 < 4; i2++) {
            t9f h = t9f.h(i2);
            if (i2 != this.currentAccount && h.o()) {
                long e = h.e();
                godVar.other_uids.add(Long.valueOf(e));
                if (z21.a) {
                    h50.q(this.currentAccount, nu8.o(e, "add other uid = ", " for account "));
                }
            }
        }
        getConnectionsManager().sendRequest(godVar, new zi7(this, i, str, b));
    }

    public final boolean p5() {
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

    public final void q(ArrayList arrayList, ArrayList arrayList2, nlc nlcVar) {
        this.A3 = arrayList != null ? new HashSet(arrayList) : new HashSet();
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = nlcVar;
        getNotificationCenter().k(ex7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(bxb bxbVar) {
        bxb O0;
        if (bxbVar == null) {
            return false;
        }
        y4c y4cVar = bxbVar.migrated_to;
        return (y4cVar == null || (O0 = O0(Long.valueOf(y4cVar.channel_id))) == null) ? bxbVar.noforwards : O0.noforwards;
    }

    public final void q3(g8c g8cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (g8cVar != null) {
            long m = gj3.m(g8cVar);
            sp6 sp6Var = this.Y0;
            if (sp6Var.h(m) >= 0) {
                return;
            }
            sp6Var.k(m, Boolean.TRUE);
            if (z21.a) {
                ug4.b("load unknown dialog " + m);
            }
            f2e f2eVar = new f2e();
            v5c v5cVar = new v5c();
            v5cVar.peer = g8cVar;
            f2eVar.peers.add(v5cVar);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    g8cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    ug4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(f2eVar, new if7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(f2eVar, new if7(this, j, m, (byte) 1));
        }
    }

    public final void q4(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            if (num.intValue() > 1) {
                hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() - 1));
                return;
            }
            hashMap.remove(Long.valueOf(j));
            if (w2((g0c) this.W.f(j)) || !m0()) {
                return;
            }
            m5(null);
            getNotificationCenter().k(ex7.R2, Long.valueOf(j));
        }
    }

    public final boolean q5() {
        String str = (String) this.r4.e2.g;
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

    public final void r(u1d u1dVar) {
        p7d p7dVar = this.w5;
        if (p7dVar == null) {
            return;
        }
        if (u1dVar.delete) {
            if (uvg.a(u1dVar.flags, 1)) {
                boolean z = u1dVar.open_external_browser;
                p7d p7dVar2 = this.w5;
                if (z) {
                    l0(p7dVar2.external_exceptions, u1dVar.exception);
                } else {
                    l0(p7dVar2.inapp_exceptions, u1dVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, u1dVar.exception);
                l0(this.w5.inapp_exceptions, u1dVar.exception);
            }
        } else if (u1dVar.open_external_browser) {
            ArrayList<c5d> arrayList = p7dVar.external_exceptions;
            c5d c5dVar = u1dVar.exception;
            l0(arrayList, c5dVar);
            arrayList.add(c5dVar);
            l0(this.w5.inapp_exceptions, u1dVar.exception);
        } else {
            ArrayList<c5d> arrayList2 = p7dVar.inapp_exceptions;
            c5d c5dVar2 = u1dVar.exception;
            l0(arrayList2, c5dVar2);
            arrayList2.add(c5dVar2);
            l0(this.w5.external_exceptions, u1dVar.exception);
        }
        j5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        sp6 sp6Var = this.W;
        if (((g0c) sp6Var.f(j)) instanceof s0c) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        s0c s0cVar = new s0c();
        s0cVar.id = j;
        s0cVar.peer = new llc();
        g3c g3cVar = new g3c();
        s0cVar.folder = g3cVar;
        g3cVar.id = i;
        g3cVar.title = fj6.M0(2131754089, null);
        s0cVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            g0c g0cVar = (g0c) arrayList.get(i2);
            if (g0cVar.pinned) {
                i3 = Math.max(g0cVar.pinnedNum, i3);
            } else if (g0cVar.id != this.x2) {
                break;
            }
            i2++;
        }
        s0cVar.pinnedNum = i3 + 1;
        zdd zddVar = new zdd();
        zddVar.dialogs.add(s0cVar);
        getMessagesStorage().j1(zddVar, 1);
        sp6Var.k(j, s0cVar);
        arrayList.add(0, s0cVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return qe2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(int i, k2d k2dVar, boolean z) {
        cn7 messagesStorage = getMessagesStorage();
        if (k2dVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new tt1((Object) messagesStorage, (Object) k2dVar, z, i, (byte) 9));
        }
    }

    public final void r4(ArrayList arrayList, long j) {
        if (j == 0 && (arrayList == null || arrayList.isEmpty())) {
            return;
        }
        f2e f2eVar = new f2e();
        sp6 sp6Var = this.H4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                g8c n1 = n1(((g0c) arrayList.get(i)).id);
                if (!(n1 instanceof i8c) || n1.access_hash != 0) {
                    v5c v5cVar = new v5c();
                    v5cVar.peer = n1;
                    long m = gj3.m(n1);
                    Long l = (Long) sp6Var.f(m);
                    if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                        f2eVar.peers.add(v5cVar);
                        sp6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
        } else {
            g8c n12 = n1(j);
            if ((n12 instanceof i8c) && n12.access_hash == 0) {
                return;
            }
            v5c v5cVar2 = new v5c();
            v5cVar2.peer = n12;
            long m2 = gj3.m(n12);
            Long l2 = (Long) sp6Var.f(m2);
            if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                f2eVar.peers.add(v5cVar2);
                sp6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (f2eVar.peers.isEmpty()) {
            return;
        }
        getConnectionsManager().sendRequest(f2eVar, new re7(this, (byte) 24));
    }

    public final boolean r5(k2d k2dVar) {
        if (k2dVar != null && k2dVar.id == this.r4.u3.f()) {
            return true;
        }
        String str = (String) this.r4.e2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode == -318452137) {
                return str.equals("premium") && k2dVar != null && k2dVar.premium;
            }
            if (hashCode == 270940796) {
                str.equals("disabled");
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void s(v1d v1dVar) {
        p7d p7dVar = this.w5;
        if (p7dVar == null) {
            return;
        }
        p7dVar.open_external_browser = v1dVar.open_external_browser;
        p7dVar.display_close_button = v1dVar.display_close_button;
        j5(p7dVar);
    }

    public final Runnable s0(long j, int i, bk7 bk7Var) {
        int i2;
        int i3;
        mk7 mk7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        long j2 = gj3.y(j) ? -j : 0L;
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new jf7(this, zArr, messagesStorage, j2, runnableArr, j, i2, bk7Var));
            return new kf7(zArr, runnableArr, (byte) 0);
        }
        int i4 = nm.S1() ? 30 : 20;
        int i5 = i2;
        kj7 kj7Var = new kj7(this, generateClassGuid, i4, i5, j, bk7Var);
        getNotificationCenter().a(kj7Var, ex7.G);
        getNotificationCenter().a(kj7Var, ex7.H);
        if (i5 != 0) {
            mk7Var = this;
            i3 = generateClassGuid;
            mk7Var.k3(j, 0L, true, i4, i5, 0, true, 0, i3, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i3 = generateClassGuid;
            mk7Var = this;
            mk7Var.k3(j, 0L, true, i4, i5, 0, true, 0, i3, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new lf7(mk7Var, i3, (byte) 0);
    }

    public final sbc s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3() {
        nm.r(this.v5);
        p7d p7dVar = this.w5;
        mj7 mj7Var = this.x5;
        if (p7dVar == null) {
            mj7Var.e(this.currentAccount, null, new sf7(this, (byte) 0));
        }
        mj7Var.d(this.currentAccount, null);
        mj7Var.c(this.currentAccount, null, new hi7(this, (byte) 2));
    }

    public final void s4(g8c g8cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                g8cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                ug4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                j3e j3eVar = new j3e();
                j3eVar.peer = g8cVar;
                j3eVar.limit = 1;
                getConnectionsManager().sendRequest(j3eVar, new eg7((Object) this, (Object) g8cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        j3e j3eVar2 = new j3e();
        j3eVar2.peer = g8cVar;
        j3eVar2.limit = 1;
        getConnectionsManager().sendRequest(j3eVar2, new eg7((Object) this, (Object) g8cVar, j22, (byte) 12));
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        v6e v6eVar = new v6e();
        v6eVar.reject = z;
        v6eVar.peer = getMessagesController().n1(j);
        v6eVar.msg_id = i;
        if (i2 > 0) {
            v6eVar.schedule_date = i2;
            v6eVar.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            v6eVar.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(v6eVar, new wu(this, j, i));
    }

    public final sbc t1(g8c g8cVar) {
        if (g8cVar == null) {
            return new ubc();
        }
        if (g8cVar instanceof p8c) {
            return new xbc();
        }
        if (g8cVar.access_hash == 0) {
            k2d b2 = b2(Long.valueOf(g8cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                vbc vbcVar = new vbc();
                vbcVar.user_id = g8cVar.user_id;
                vbcVar.peer = n1(b2.fromMessageDialogId);
                vbcVar.msg_id = b2.fromMessageId;
                return vbcVar;
            }
        }
        tbc tbcVar = new tbc();
        tbcVar.user_id = g8cVar.user_id;
        tbcVar.access_hash = g8cVar.access_hash;
        return tbcVar;
    }

    public final boolean t2(long j, long j2, bxb bxbVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(dz7.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (bxbVar != null) {
                if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            return j2 != 0 ? t2(j, 0L, bxbVar) : !getNotificationsController().x(j, bool, false, false);
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            if (sharedPreferences.getInt("notifyuntil_" + dz7.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t3() {
        boolean z;
        if (!getUserConfig().p()) {
            int size = this.L0.size() - 1;
            ss ssVar = this.r4;
            if (size > ssVar.r1.f()) {
                int size2 = (this.L0.size() - 1) - ssVar.r1.f();
                ArrayList arrayList = new ArrayList(this.L0);
                Collections.reverse(arrayList);
                z = false;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i < size2) {
                        if (!((sj7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((sj7) arrayList.get(i)).p = true;
                    } else {
                        if (((sj7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((sj7) arrayList.get(i)).p = false;
                    }
                }
                if (z) {
                    return;
                }
                getNotificationCenter().k(ex7.P2, new Object[0]);
                return;
            }
        }
        z = false;
        if (z) {
        }
    }

    public final void t4(long j, HashMap hashMap, int i) {
        HashMap hashMap2;
        sp6 sp6Var;
        boolean z = i == 1;
        boolean z2 = i == 3;
        if (z) {
            hashMap2 = this.D1;
            sp6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            sp6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            sp6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        sp6 sp6Var2 = sp6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            o3e o3eVar = new o3e();
            o3eVar.message = str;
            getConnectionsManager().sendRequest(o3eVar, new g95(this, hashMap3, str, sp6Var2, j, i));
        }
    }

    public final void t5(long j, boolean z, boolean z2, boolean z3) {
        nud nudVar = new nud();
        nudVar.channel = j1(j);
        nudVar.enabled = z;
        nudVar.tabs = z2;
        nudVar.sidebar = z3;
        getConnectionsManager().sendRequest(nudVar, new re7(this, (byte) 17), 64);
        getNotificationCenter().k(ex7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void u(long j) {
        bxb O0;
        k2d k2dVar = null;
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            k2dVar = b2;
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
        if (k2dVar != null) {
            if (k2dVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(ex7.i0, new Object[0]);
        vvd vvdVar = new vvd();
        if (k2dVar != null) {
            vvdVar.id = q1(k2dVar);
        } else {
            vvdVar.id = o1(O0);
        }
        getConnectionsManager().sendRequest(vvdVar, new bg1((byte) 2));
    }

    public final sbc u1(k2d k2dVar) {
        if (k2dVar == null) {
            return new ubc();
        }
        if (k2dVar.id == getUserConfig().e()) {
            return new xbc();
        }
        if (k2dVar.access_hash != 0 || k2dVar.fromMessageDialogId == 0 || k2dVar.fromMessageId == 0) {
            tbc tbcVar = new tbc();
            tbcVar.user_id = k2dVar.id;
            tbcVar.access_hash = k2dVar.access_hash;
            return tbcVar;
        }
        vbc vbcVar = new vbc();
        vbcVar.user_id = k2dVar.id;
        vbcVar.peer = n1(k2dVar.fromMessageDialogId);
        vbcVar.msg_id = k2dVar.fromMessageId;
        return vbcVar;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + dz7.p(j, j2, false), true);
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
    public final void u3(long j, int i, int i2, int i3, boolean z, long j2, int i4, boolean z2, int i5) {
        boolean z3 = false;
        boolean z4 = true;
        if (j2 == 0) {
            boolean z6 = getNotificationsController().X;
            if (gj3.B(j)) {
                if (i3 != 0) {
                    TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                    cn7 messagesStorage = getMessagesStorage();
                    byte b = 0;
                    messagesStorage.a.b(new sk7(messagesStorage, j, i, i5, messagesStorage.K, i2, b));
                    getMessagesStorage().a.b(new uf7(this, j, i3, z, i4, i2, b));
                    if (c1 != null && c1.ttl > 0) {
                        int max = Math.max(getConnectionsManager().getCurrentTime(), i3);
                        cn7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.a.b(new yk7(messagesStorage2, c1.id, (ArrayList) null, 0, i3, max));
                    }
                    long j3 = (j2 == 0 || !F2(j)) ? 0L : j2;
                    if (z4) {
                        Utilities.d.b(new vf7(this, j2, j, j3, z2, i3, i));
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
            cn7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new sk7(messagesStorage3, j, i, i5, messagesStorage3.K, i2, (byte) 0));
            getMessagesStorage().a.b(new tf7(this, j, i4, i, z, (byte) 0));
        }
    }

    public final void u4(ArrayList arrayList, long j) {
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

    public final void u5(long j, boolean z) {
        rud rudVar = new rud();
        rudVar.channel = j1(j);
        rudVar.enabled = z;
        getConnectionsManager().sendRequest(rudVar, new re7(this, (byte) 12), 64);
    }

    public final zia v(long j) {
        ArrayList<uzb> arrayList;
        dxb P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                uzb uzbVar = arrayList.get(i2);
                i2++;
                uzb uzbVar2 = uzbVar;
                long n = gj3.n(uzbVar2.peer);
                bxb O0 = O0(Long.valueOf(-n));
                k2d b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new rj7(O0, uzbVar2, U0(n), b2));
                }
            }
        }
        zia ziaVar = new zia((byte) 10);
        ArrayList arrayList3 = (ArrayList) ziaVar.d;
        ArrayList arrayList4 = (ArrayList) ziaVar.e;
        ArrayList arrayList5 = (ArrayList) ziaVar.c;
        ArrayList arrayList6 = (ArrayList) ziaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            rj7 rj7Var = (rj7) obj;
            int c = dr2.c(rj7Var.b, rj7Var.a, rj7Var.d, rj7Var.c);
            if (c == 1) {
                arrayList6.add(rj7Var);
            } else if (c == 2) {
                arrayList5.add(rj7Var);
            } else if (c == 4) {
                arrayList4.add(rj7Var);
            } else if (c == 3) {
                arrayList3.add(rj7Var);
            }
        }
        fg7 fg7Var = this.A4;
        Collections.sort(arrayList6, fg7Var);
        Collections.sort(arrayList5, fg7Var);
        Collections.sort(arrayList3, fg7Var);
        Collections.sort(arrayList4, fg7Var);
        return ziaVar;
    }

    public final void v0(ofd ofdVar) {
        g8c q8cVar;
        int size = ofdVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            g0c g0cVar = ofdVar.dialogs.get(i2);
            if (g0cVar instanceof s0c) {
                s0c s0cVar = (s0c) g0cVar;
                long n = gj3.n(g0cVar.peer);
                if (s0cVar.top_message != 0 && n != 0) {
                    int size2 = ofdVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = ofdVar.messages.get(i3);
                        if (n == dc7.E0(message) && g0cVar.top_message == message.id) {
                            q0c q0cVar = new q0c();
                            q0cVar.peer = g0cVar.peer;
                            q0cVar.top_message = g0cVar.top_message;
                            q0cVar.folder_id = s0cVar.folder.id;
                            q0cVar.flags |= 16;
                            ofdVar.dialogs.add(q0cVar);
                            ukc ukcVar = g0cVar.peer;
                            if (ukcVar instanceof hlc) {
                                q8cVar = new i8c();
                                q8cVar.channel_id = g0cVar.peer.channel_id;
                                int size3 = ofdVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    bxb bxbVar = ofdVar.chats.get(i);
                                    if (bxbVar.id == q8cVar.channel_id) {
                                        q8cVar.access_hash = bxbVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (!(ukcVar instanceof jlc)) {
                                q8cVar = new q8c();
                                q8cVar.user_id = g0cVar.peer.user_id;
                                int size4 = ofdVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    k2d k2dVar = ofdVar.users.get(i);
                                    if (k2dVar.id == q8cVar.user_id) {
                                        q8cVar.access_hash = k2dVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                q8cVar = new m8c();
                                q8cVar.chat_id = g0cVar.peer.chat_id;
                            }
                            q3(q8cVar, 0L);
                            return;
                        }
                    }
                    return;
                }
                ofdVar.dialogs.remove(s0cVar);
            }
        }
    }

    public final boolean v2(long j) {
        return j > 0 && zt6.y("dialog_bar_spam", j, this.c4, false);
    }

    public final void v3(long j, g8c g8cVar, long j2) {
        mk7 mk7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        g0c g0cVar = (g0c) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (g0cVar != null) {
            g0cVar.unread_mark = true;
            if (g0cVar.unread_count == 0) {
                mk7Var = this;
                j3 = j;
                mk7Var.t2(j3, 0L, null);
            } else {
                mk7Var = this;
                j3 = j;
            }
            mk7Var.getNotificationCenter().k(2, 256);
            mk7Var.getMessagesStorage().M1(j3, true);
            if (mk7Var.m0()) {
                mk7Var.m5(null);
                mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
            }
        } else {
            mk7Var = this;
            j3 = j;
        }
        if (gj3.B(j3)) {
            return;
        }
        w3e w3eVar = new w3e();
        w3eVar.unread = true;
        if (g8cVar == null) {
            g8cVar = mk7Var.n1(j3);
        }
        if (g8cVar instanceof o8c) {
            return;
        }
        v5c v5cVar = new v5c();
        v5cVar.peer = g8cVar;
        w3eVar.peer = v5cVar;
        if (j2 == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + 12);
            } catch (Exception e) {
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(9);
                nativeByteBuffer.writeInt64(j3);
                g8cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                ug4.g(exc, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = mk7Var.getMessagesStorage().B(nativeByteBuffer);
                mk7Var.getConnectionsManager().sendRequest(w3eVar, new pe7(mk7Var, j2, (byte) 8));
            }
            j2 = mk7Var.getMessagesStorage().B(nativeByteBuffer);
        }
        mk7Var.getConnectionsManager().sendRequest(w3eVar, new pe7(mk7Var, j2, (byte) 8));
    }

    public final void v4(g0c g0cVar) {
        if (g0cVar == null) {
            return;
        }
        long j = g0cVar.id;
        if (this.I.remove(g0cVar) && gj3.x(g0cVar)) {
            Utilities.d.b(new ki7(this, j, (byte) 7));
        }
        this.y.remove(g0cVar);
        this.K.remove(g0cVar);
        this.L.remove(g0cVar);
        this.J.remove(g0cVar);
        this.M.remove(g0cVar);
        this.P.remove(g0cVar);
        this.N.remove(g0cVar);
        this.O.remove(g0cVar);
        this.H.remove(g0cVar);
        int i = 0;
        while (true) {
            sj7[] sj7VarArr = this.Q;
            if (i >= sj7VarArr.length) {
                break;
            }
            sj7 sj7Var = sj7VarArr[i];
            if (sj7Var != null) {
                sj7Var.k.remove(g0cVar);
                this.Q[i].l.remove(g0cVar);
            }
            i++;
        }
        this.w4.remove(g0cVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(g0cVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(g0cVar);
        }
        w4(g0cVar);
    }

    public final void v5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        oud oudVar = new oud();
        oudVar.channel = j1(j);
        oudVar.enabled = z;
        oudVar.apply_to_invites = z2;
        if (z3) {
            oudVar.guard_bot = j2 != 0 ? s1(j2) : new ubc();
        }
        getConnectionsManager().sendRequest(oudVar, new RequestDelegate() { // from class: ji7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    mk7 mk7Var = mk7.this;
                    mk7Var.d4((y1d) tLObject, false);
                    nm.i3(new ri7(mk7Var, z3, j, j2, (byte) 0), 100L);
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

    public final boolean w() {
        return getUserConfig().a0 && !I3();
    }

    public final boolean w0(sj7 sj7Var) {
        if (sj7Var == null) {
            return false;
        }
        if ((sj7Var.g & 64) == 0) {
            return this.u4.contains(Integer.valueOf(sj7Var.a));
        }
        return true;
    }

    public final boolean w2(g0c g0cVar) {
        if (g0cVar != null) {
            if (!g0cVar.unread_mark) {
                boolean z = g0cVar instanceof r0c;
                long j = g0cVar.id;
                if (z) {
                    fh6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    bxb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
                    if (O0 != null && (O0.forum || (O0.monoforum && qe2.A(this.currentAccount, O0, 24)))) {
                        long j2 = O0.id;
                        wwe wweVar = this.m4;
                        if (wweVar.m(j2) != null) {
                            wweVar.i(O0.id);
                            int[] iArr = wwe.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !O0.monoforum)) {
                            }
                        } else if (g0cVar.unread_count > 0 || (g0cVar.unread_mentions_count > 0 && !O0.monoforum)) {
                        }
                    } else if (g0cVar.unread_count > 0 || (g0cVar.unread_mentions_count > 0 && !qe2.p0(O0))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void w3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                dc7 dc7Var = (dc7) arrayList2.get(i);
                if (dc7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (dc7Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                                dc7Var.Z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void w4(g0c g0cVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = g0cVar.id;
        sp6 sp6Var = this.x;
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 == 0 || (arrayList2 = (ArrayList) sp6Var.f(j2)) == null) {
                    return;
                }
                arrayList2.remove(g0cVar);
                return;
            }
            return;
        }
        bxb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 == 0 || (arrayList = (ArrayList) sp6Var.f(j3)) == null) {
                return;
            }
            arrayList.remove(g0cVar);
        }
    }

    public final void w5(long j, int i, boolean z, mq2 mq2Var) {
        r6e r6eVar = new r6e();
        r6eVar.peer = n1(j);
        r6eVar.enabled = z;
        if (i > 0) {
            r6eVar.request_msg_id = i;
            r6eVar.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(r6eVar, null, new fh7(this, mq2Var, (byte) 0), 64);
    }

    public final boolean x(g0c g0cVar) {
        if (g0cVar == null) {
            return false;
        }
        if (gj3.B(g0cVar.id)) {
            return true;
        }
        boolean x = gj3.x(g0cVar);
        long j = g0cVar.id;
        if (!x) {
            if (j > 0) {
                return !qe2.v0(this.currentAccount, b2(Long.valueOf(j)));
            }
            return true;
        }
        bxb O0 = O0(Long.valueOf(-j));
        if (qe2.X(this.currentAccount, O0)) {
            return false;
        }
        return (O0 == null || !O0.megagroup) ? qe2.N(O0) && qe2.w(5, O0) : !O0.gigagroup || qe2.N(O0);
    }

    public final ArrayList x0(ArrayList arrayList) {
        if (!R3()) {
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
        return (p ? ssVar.y0 : ssVar.x0).f();
    }

    public final boolean x2(long j, boolean z) {
        return (z ? this.u0 : this.t0).contains(Long.valueOf(j));
    }

    public final void x3(long j) {
        this.c4.edit().putBoolean("dialog_bar_replied" + j, true).apply();
        nm.h3(new ki7(this, j, (byte) 8));
    }

    public final void x4(sj7 sj7Var) {
        this.L0.remove(sj7Var);
        this.O0.remove(sj7Var.a);
        Integer valueOf = Integer.valueOf(sj7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            P4();
        }
        if (hashSet.contains(0)) {
            m5(null);
        }
        getNotificationCenter().k(ex7.P2, new Object[0]);
    }

    public final void x5(long j, boolean z) {
        pvd pvdVar = new pvd();
        pvdVar.community = j1(j);
        pvdVar.collapsed = z;
        bxb O0 = O0(Long.valueOf(j));
        byte b = 2;
        byte b2 = 0;
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            f4(O0, true);
            m5(null);
            getNotificationCenter().k(ex7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(ex7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(pvdVar, new lc(b2), new lr0(b));
    }

    public final void y(long j, int i, long j2) {
        sp6 sp6Var;
        sp6 sp6Var2;
        if (i >= 0) {
            sp6[] sp6VarArr = this.e0;
            if (i >= sp6VarArr.length || (sp6Var = sp6VarArr[i]) == null || (sp6Var2 = (sp6) sp6Var.f(j)) == null) {
                return;
            }
            sp6Var2.l(j2);
            if (sp6Var2.m() == 0) {
                sp6Var.l(j);
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (R3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (dc7.k4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (dc7.k4(tL_messages_stickerSet2.documents.get(i))) {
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

    public final bxb y1(long j) {
        bxb O0;
        bxb O02;
        bxb O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l == null || (O0 = O0(l)) == null) {
            return null;
        }
        return O0;
    }

    public final boolean y2(sj7 sj7Var) {
        if (sj7Var == null || (sj7Var.g & 64) != 0) {
            return false;
        }
        return this.u4.contains(Integer.valueOf(sj7Var.a));
    }

    public final void y3(long j, int i, long j2) {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ql7(messagesStorage, i, -j, j2, (byte) 0));
        if (j == 0) {
            f4e f4eVar = new f4e();
            f4eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(f4eVar, new re7(this, (byte) 16));
        } else {
            aud audVar = new aud();
            audVar.channel = j1(j);
            audVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(audVar, new bg1((byte) 2));
        }
    }

    public final void y4(int i) {
        long j = i | 2305843009213693952L;
        sp6 sp6Var = this.W;
        g0c g0cVar = (g0c) sp6Var.f(j);
        if (g0cVar == null) {
            return;
        }
        sp6Var.l(j);
        this.y.remove(g0cVar);
        m5(null);
        getNotificationCenter().k(ex7.r, new Object[0]);
        getNotificationCenter().k(ex7.f0, Integer.valueOf(i));
    }

    public final void y5(Runnable runnable, long j) {
        bxb O0;
        pwd pwdVar = new pwd();
        k2d k2dVar = null;
        if (j > 0) {
            k2d b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            k2dVar = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (k2dVar != null) {
            pwdVar.id = q1(k2dVar);
        } else {
            pwdVar.id = o1(O0);
        }
        getNotificationCenter().k(ex7.i0, new Object[0]);
        getConnectionsManager().sendRequest(pwdVar, new yj5(runnable, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j, f5c f5cVar, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, s45 s45Var) {
        e5c e5cVar;
        szd szdVar;
        if (f5cVar != null) {
            e5cVar = f5cVar;
        } else if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            e5cVar = new g5c();
        } else {
            h5c h5cVar = new h5c();
            if (g6cVar != null) {
                h5cVar.file = g6cVar;
                h5cVar.flags |= 1;
            }
            if (g6cVar2 != null) {
                h5cVar.video = g6cVar2;
                int i = h5cVar.flags;
                h5cVar.video_start_ts = d;
                h5cVar.flags = i | 6;
            }
            if (videoSize != null) {
                h5cVar.video_emoji_markup = videoSize;
                h5cVar.flags |= 8;
            }
            e5cVar = h5cVar;
        }
        if (qe2.S(this.currentAccount, j)) {
            jtd jtdVar = new jtd();
            jtdVar.channel = j1(j);
            jtdVar.photo = e5cVar;
            szdVar = jtdVar;
        } else {
            szd szdVar2 = new szd();
            szdVar2.chat_id = j;
            szdVar2.photo = e5cVar;
            szdVar = szdVar2;
        }
        getConnectionsManager().sendRequest(szdVar, new mf7(this, f5cVar, fileLocation, fileLocation2, str, j, s45Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final pv2 pv2Var) {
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
        getMessagesStorage().a.b(new Runnable() { // from class: eh7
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
                k3e k3eVar;
                SQLiteCursor queryFinalized;
                int i2;
                String str5 = str4;
                String str6 = str3;
                long j3 = j2;
                mk7 mk7Var = mk7.this;
                long j4 = j;
                boolean z6 = z;
                pv2 pv2Var2 = pv2Var;
                try {
                    if (j3 != 0) {
                        SQLiteDatabase sQLiteDatabase = mk7Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id FROM " + str5 + " WHERE state = 1 AND dialog_id = " + j4 + " AND topic_id = " + j3 + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = mk7Var.getMessagesStorage().b;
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
                                cn7 messagesStorage = mk7Var.getMessagesStorage();
                                messagesStorage.getClass();
                                messagesStorage.L(new ql7(messagesStorage, j4, j3, i2, (byte) 7));
                            }
                            if (z2) {
                                cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                                messagesStorage2.getClass();
                                messagesStorage2.L(new ql7(messagesStorage2, j4, j3, i2, (byte) 6));
                            }
                            nm.h3(new gi7(pv2Var2, i2, (byte) 0));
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
                    l3e l3eVar = new l3e();
                    l3eVar.peer = mk7Var.getMessagesController().n1(j4);
                    l3eVar.limit = 1;
                    l3eVar.add_offset = i3 - 1;
                    k3eVar = l3eVar;
                    k3eVar = l3eVar;
                    if (mk7Var.F2(j4) && j3 != 0) {
                        l3eVar.saved_peer_id = mk7Var.n1(j3);
                        k3eVar = l3eVar;
                    }
                } else {
                    k3e k3eVar2 = new k3e();
                    k3eVar2.peer = mk7Var.getMessagesController().n1(j4);
                    k3eVar2.limit = 1;
                    k3eVar2.add_offset = i3 - 1;
                    k3eVar = k3eVar2;
                }
                mk7Var.getConnectionsManager().sendRequestTyped(k3eVar, new lc((byte) 0), new jz4(pv2Var2, (byte) 19));
            }
        });
    }

    public final boolean z2(long j) {
        if (j >= 0) {
            return faf.w(b2(Long.valueOf(j)));
        }
        bxb O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.forum;
    }

    public final void z3(long j, long j2) {
        if (gj3.B(j) || j == getUserConfig().e()) {
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ql7(messagesStorage, j2, j, 0, (byte) 1));
        e4e e4eVar = new e4e();
        e4eVar.peer = n1(j);
        if (j2 != 0) {
            e4eVar.top_msg_id = (int) j2;
            e4eVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(e4eVar, null);
    }

    public final void z4() {
        g0c g0cVar = this.v2;
        if (g0cVar == null) {
            return;
        }
        long j = g0cVar.id;
        if (j < 0) {
            bxb O0 = O0(Long.valueOf(-j));
            if (qe2.r0(O0) || O0.restricted) {
                v4(this.v2);
            }
        } else {
            v4(g0cVar);
        }
        this.v2 = null;
        m5(null);
        getNotificationCenter().k(ex7.r, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, oc8 oc8Var) {
        xud xudVar;
        boolean z = j == 0 || j == getUserConfig().e();
        if (z) {
            this.D4++;
            this.E4++;
        }
        TLRPC.EmojiStatus q0 = ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && nu8.B(tL_starGiftUnique)) ? q0(tL_starGiftUnique) : emojiStatus;
        if (z) {
            bqd bqdVar = new bqd();
            bqdVar.emoji_status = emojiStatus;
            k2d f = getUserConfig().f();
            xudVar = bqdVar;
            if (f != null) {
                f.emoji_status = q0;
                getNotificationCenter().k(ex7.v5, f);
                xudVar = bqdVar;
            }
        } else {
            xud xudVar2 = new xud();
            long j2 = -j;
            xudVar2.channel = j1(j2);
            xudVar2.emoji_status = emojiStatus;
            bxb O0 = O0(Long.valueOf(j2));
            xudVar = xudVar2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = q0;
                f4(O0, true);
                xudVar = xudVar2;
            }
        }
        getMessagesController().C5(j, q0);
        getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
        getConnectionsManager().sendRequest(xudVar, new mk1((Object) this, z, (Object) oc8Var, (byte) 9));
    }
}
