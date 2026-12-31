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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gg7 extends jh0 implements ss7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile gg7[] C5 = new gg7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final bm6 A0;
    public final bm6 A1;
    public String A2;
    public Set A3;
    public final ac7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final ic6 B4;
    public final LongSparseIntArray C0;
    public final bm6 C1;
    public boolean C2;
    public ync C3;
    public p71 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final bm6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final bm6 F0;
    public final HashMap F1;
    public final uj6 F2;
    public String F3;
    public final xa7 F4;
    public final bm6 G0;
    public final bm6 G1;
    public final xa7 G2;
    public HashMap G3;
    public final xa7 G4;
    public final ArrayList H;
    public int H0;
    public final bm6 H1;
    public long H2;
    public HashMap H3;
    public final bm6 H4;
    public final ArrayList I;
    public long I0;
    public final bm6 I1;
    public int I2;
    public boolean I3;
    public final bm6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final bm6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final bm6 K1;
    public boolean K2;
    public a01 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final bm6 L1;
    public String L2;
    public a01 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final bm6 M1;
    public final bm6 M2;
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
    public final bm6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public vue P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final mf7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public yq Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final df7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final bm6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final bm6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public bm6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public bm6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final bm6 V0;
    public je7 V1;
    public int V2;
    public boolean V3;
    public pxb V4;
    public final bm6 W;
    public final bm6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final bm6 X;
    public final bm6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final bm6 Y;
    public final bm6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public bm6 Y4;
    public final LongSparseIntArray Z;
    public final bm6 Z0;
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
    public final bm6 b5;
    public final ConcurrentHashMap c;
    public bm6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public bm6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final xa7 d5;
    public final ConcurrentHashMap e;
    public final bm6[] e0;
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
    public cld f5;
    public final LongSparseIntArray g0;
    public final bm6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final ff7 g5;
    public final HashMap h;
    public int h0;
    public final bm6 h1;
    public boolean h2;
    public int h3;
    public qu2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final bm6 i1;
    public volatile long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public t8b j0;
    public final bm6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public px9 k0;
    public VoIPDebugToSend k1;
    public ynd k2;
    public int k3;
    public xa7 k4;
    public bed k5;
    public tff l0;
    public final bm6 l1;
    public fmd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final r5f m4;
    public final HashSet m5;
    public final ArrayList n;
    public e17 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final e71 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public tcd o2;
    public int o3;
    public final ecf o4;
    public final xa7 o5;
    public final bm6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public td p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public oc q4;
    public final HashMap q5;
    public final bm6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final us r4;
    public ag7 r5;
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
    public kmd u5;
    public final LongSparseIntArray v0;
    public final bm6 v1;
    public qub v2;
    public String v3;
    public final HashMap v4;
    public final je7 v5;
    public final SparseArray w;
    public final bm6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public rfd w5;
    public final bm6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public mf7 x4;
    public final gf7 x5;
    public final ArrayList y;
    public final bm6 y0;
    public final bm6 y1;
    public int y2;
    public String y3;
    public final ac7 y4;
    public final bm6 z0;
    public final bm6 z1;
    public String z2;
    public String z3;
    public final ac7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gg7(int i) {
        super(i);
        SharedPreferences l;
        int[] a;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        byte b = 3;
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new bm6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new bm6();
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
        this.Q = new mf7[2];
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new bm6();
        this.X = new bm6();
        this.Y = new bm6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new bm6();
        this.d0 = new bm6();
        this.e0 = new bm6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new bm6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new bm6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new bm6();
        this.z0 = new bm6();
        this.A0 = new bm6();
        Object[] objArr = 0;
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new bm6();
        this.G0 = new bm6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new bm6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new bm6();
        this.W0 = new bm6();
        this.X0 = new bm6();
        this.Y0 = new bm6();
        this.Z0 = new bm6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new bm6();
        this.h1 = new bm6();
        this.i1 = new bm6();
        this.j1 = new bm6();
        this.l1 = new bm6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new bm6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new bm6();
        this.z1 = new bm6();
        this.A1 = new bm6();
        this.B1 = new HashMap();
        this.C1 = new bm6();
        this.D1 = new HashMap();
        this.E1 = new bm6();
        this.F1 = new HashMap();
        this.G1 = new bm6();
        this.H1 = new bm6();
        this.I1 = new bm6();
        this.J1 = new bm6();
        this.K1 = new bm6();
        this.L1 = new bm6();
        this.M1 = new bm6();
        this.N1 = new ArrayList();
        this.O1 = new bm6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        byte b2 = 1;
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new uj6((byte) 7);
        this.G2 = new xa7(this, (byte) 4);
        this.M2 = new bm6();
        this.N2 = new HashMap();
        this.R2 = new df7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new us(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new ac7(this, 0 == true ? 1 : 0);
        this.z4 = new ac7(this, b2);
        this.A4 = new ac7(this, (byte) 2);
        this.B4 = new ic6(this, (byte) 20);
        this.F4 = new xa7(this, (byte) 8);
        this.G4 = new xa7(this, (byte) 12);
        this.H4 = new bm6();
        this.I4 = new bm6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new bm6();
        this.T4 = new HashSet();
        this.b5 = new bm6();
        this.c5 = new HashSet();
        byte b3 = 14;
        this.d5 = new xa7(this, b3);
        this.g5 = new ff7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new xa7(this, (byte) 15);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new je7(this, (byte) 9);
        this.x5 = new gf7(this);
        sq5.z();
        getMessagesStorage();
        getLocationController();
        pm.h3(new je7(this, b3));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = vp1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = vp1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = vp1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", ws7.d3);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", ws7.d3);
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
        this.Y3 = (HashSet) Collection.-EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new q10(b3)).collect(Collectors.toCollection(new sm1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 == null || string2.length() == 0) {
            a = pj5.a();
        } else {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new vn((byte) 8)).toArray();
            } catch (Exception e) {
                qe4.g(e, true);
                a = pj5.a();
            }
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = a01.e(0, this.d4.getString("peerColors", ""));
        this.L3 = a01.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z = n21.a;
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
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new sf(b2)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new q10((byte) 11)).toArray(new ra7((byte) 0));
        us usVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        usVar.getClass();
        String[] strArr = us.Y3;
        SharedPreferences.Editor editor = null;
        for (int i3 = 0; i3 < 5; i3++) {
            String str2 = strArr[i3];
            if (sharedPreferences2.contains(str2)) {
                editor = editor == null ? sharedPreferences2.edit() : editor;
                editor.remove(str2);
            }
        }
        if (editor != null) {
            editor.apply();
        }
        Iterator it = ((HashMap) usVar.a.b).values().iterator();
        while (it.hasNext()) {
            ((ls2) it.next()).d(sharedPreferences2);
        }
        this.r4.T0.a(new xa7(this, objArr == true ? 1 : 0));
        this.r4.L1.a(new xa7(this, b2));
        xa7 xa7Var = new xa7(this, b);
        this.r4.Q3.a(xa7Var);
        this.r4.R3.a(xa7Var);
        this.r4.S3.a(new uj6((byte) 6));
        this.r4.J0.a(new xa7(this, (byte) 7));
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
        pm.h3(new xa7(this, (byte) 2));
        n21.h = this.d4.getString("googleAuthClientId", n21.h);
        if (this.d4.contains("dcDomainName2")) {
            this.w3 = this.d4.getString("dcDomainName2", "apv3.stel.com");
        } else {
            this.w3 = objArr2 == true ? "tapv3.stel.com" : "apv3.stel.com";
        }
        if (this.d4.contains("webFileDatacenterId")) {
            this.x3 = this.d4.getInt("webFileDatacenterId", 4);
        } else {
            this.x3 = objArr2 == true ? (byte) 2 : (byte) 4;
        }
        SparseIntArray sparseIntArray = this.J0;
        String string3 = this.d4.getString("premiumFeaturesTypesToPosition", null);
        sparseIntArray.clear();
        if (string3 != null) {
            String[] split = string3.split("_");
            for (int i4 = 0; i4 < split.length; i4++) {
                sparseIntArray.put(Integer.parseInt(split[i4]), i4);
            }
        }
        SparseIntArray sparseIntArray2 = this.K0;
        String string4 = this.d4.getString("businessFeaturesTypesToPosition", null);
        sparseIntArray2.clear();
        if (string4 != null) {
            String[] split2 = string4.split("_");
            for (int i5 = 0; i5 < split2.length; i5++) {
                sparseIntArray2.put(Integer.parseInt(split2[i5]), i5);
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
            this.G3.put("🎯", new qf7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i6 = 0; i6 < readInt32; i6++) {
                        this.G3.put(serializedData.readString(true), new qf7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        String string6 = this.d4.getString("emojiSounds", null);
        if (string6 != null) {
            try {
                byte[] decode2 = Base64.decode(string6, 0);
                if (decode2 != null) {
                    SerializedData serializedData2 = new SerializedData(decode2);
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i7 = 0; i7 < readInt322; i7++) {
                        HashMap hashMap = this.H3;
                        String readString = serializedData2.readString(true);
                        long readInt64 = serializedData2.readInt64(true);
                        long readInt642 = serializedData2.readInt64(true);
                        byte[] readByteArray = serializedData2.readByteArray(true);
                        rf7 rf7Var = new rf7();
                        rf7Var.a = readInt64;
                        rf7Var.b = readInt642;
                        rf7Var.c = readByteArray;
                        hashMap.put(readString, rf7Var);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                qe4.g(e3, true);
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
                    for (int i8 = 0; i8 < readInt323; i8++) {
                        this.D3.add(serializedData3.readString(true));
                    }
                    serializedData3.cleanup();
                }
            } catch (Exception e4) {
                qe4.g(e4, true);
            }
        }
        pm.i3(new xa7(this, (byte) 8), 2000L);
        byte b4 = 9;
        pm.i3(new je7(this, b4), 2000L);
        pm.i3(new xa7(this, b4), 400L);
        r5f r5fVar = new r5f(i);
        r5fVar.a = new bm6();
        r5fVar.b = new bm6();
        r5fVar.c = new LongSparseIntArray();
        r5fVar.d = new LongSparseIntArray();
        r5fVar.e = new bm6();
        r5fVar.f = new bm6();
        r5fVar.h = new LongSparseLongArray();
        r5fVar.n = new LongSparseIntArray();
        new LongSparseIntArray();
        r5fVar.r = new LongSparseIntArray();
        r5fVar.s = new bm6();
        this.m4 = r5fVar;
        this.n4 = new e71(i);
        this.o4 = new ecf(this);
        Utilities.e.b(new xa7(this, (byte) 10));
    }

    public static ArrayList A0(g8d g8dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (g8dVar != null) {
            if (cls.isInstance(g8dVar.update)) {
                a2d a2dVar = g8dVar.update;
                g8dVar.update = null;
                arrayList.add((a2d) cls.cast(a2dVar));
            }
            if (g8dVar.updates != null) {
                int i = 0;
                while (i < g8dVar.updates.size()) {
                    if (cls.isInstance(g8dVar.updates.get(i))) {
                        arrayList.add((a2d) cls.cast(g8dVar.updates.remove(i)));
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
        fac facVar;
        int i;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            z77 z77Var = (z77) arrayList.get(i3);
            if (z77Var != null && (facVar = z77Var.k) != null && (i = facVar.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean J2(s8d s8dVar) {
        return (s8dVar == null || !s8dVar.premium || O2(s8dVar)) ? false : true;
    }

    public static boolean O2(s8d s8dVar) {
        if (s8dVar == null) {
            return false;
        }
        if (s8dVar.support) {
            return true;
        }
        long j = s8dVar.id;
        return j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000;
    }

    public static boolean S2(t8d t8dVar) {
        if (t8dVar != null) {
            return t8dVar.noforwards_peer_enabled || t8dVar.noforwards_my_enabled;
        }
        return false;
    }

    public static long T1(qqc qqcVar) {
        if (qqcVar == null) {
            return 0L;
        }
        long j = qqcVar.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (!(qqcVar instanceof vqc)) {
            if (!(qqcVar instanceof uqc)) {
                return 0L;
            }
            long j2 = ((uqc) qqcVar).document_id;
            qqcVar.tag_long_id = j2;
            return j2;
        }
        int i = 0;
        String substring = Utilities.a(((vqc) qqcVar).emoticon).substring(0, 16);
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
        qqcVar.tag_long_id = j3;
        return j3;
    }

    public static long W1(a2d a2dVar) {
        if (a2dVar instanceof e5d) {
            return ((e5d) a2dVar).message.peer_id.channel_id;
        }
        if (a2dVar instanceof v3d) {
            return ((v3d) a2dVar).message.peer_id.channel_id;
        }
        if (a2dVar instanceof i6d) {
            return ((i6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof p2d) {
            return ((p2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof o2d) {
            return ((o2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof s2d) {
            return ((s2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof r2d) {
            return ((r2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof n2d) {
            return ((n2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof m2d) {
            return ((m2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof v2d) {
            return ((v2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof h3d) {
            return ((h3d) a2dVar).channel_id;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).peer.channel_id;
        }
        if (a2dVar instanceof h6d) {
            return ((h6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof y5d) {
            return ((y5d) a2dVar).peer.channel_id;
        }
        if (a2dVar instanceof z5d) {
            return ((z5d) a2dVar).peer.channel_id;
        }
        if (a2dVar instanceof f6d) {
            return ((f6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof g6d) {
            return ((g6d) a2dVar).channel_id;
        }
        if (a2dVar instanceof t2d) {
            return ((t2d) a2dVar).channel_id;
        }
        if (a2dVar instanceof w5d) {
            return ((w5d) a2dVar).channel_id;
        }
        if (a2dVar instanceof u2d) {
            return ((u2d) a2dVar).channel_id;
        }
        if (!n21.a) {
            return 0L;
        }
        qe4.d("trying to get unknown update channel_id for " + a2dVar);
        return 0L;
    }

    public static int X1(a2d a2dVar) {
        if (a2dVar instanceof k3d) {
            return ((k3d) a2dVar).pts;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).pts;
        }
        if (a2dVar instanceof e5d) {
            return ((e5d) a2dVar).pts;
        }
        if (a2dVar instanceof n6d) {
            return ((n6d) a2dVar).pts;
        }
        if (a2dVar instanceof h5d) {
            return ((h5d) a2dVar).pts;
        }
        if (a2dVar instanceof y3d) {
            return ((y3d) a2dVar).pts;
        }
        if (a2dVar instanceof e8d) {
            return ((e8d) a2dVar).pts;
        }
        if (a2dVar instanceof m6d) {
            return ((m6d) a2dVar).pts;
        }
        if (a2dVar instanceof v2d) {
            return ((v2d) a2dVar).pts;
        }
        if (a2dVar instanceof h3d) {
            return ((h3d) a2dVar).pts;
        }
        if (a2dVar instanceof v3d) {
            return ((v3d) a2dVar).pts;
        }
        if (a2dVar instanceof o6d) {
            return ((o6d) a2dVar).pts;
        }
        if (a2dVar instanceof s2d) {
            return ((s2d) a2dVar).pts;
        }
        if (a2dVar instanceof f4d) {
            return ((f4d) a2dVar).pts;
        }
        if (a2dVar instanceof w5d) {
            return ((w5d) a2dVar).pts;
        }
        if (a2dVar instanceof a6d) {
            return ((a6d) a2dVar).pts;
        }
        if (a2dVar instanceof z4d) {
            return ((z4d) a2dVar).pts;
        }
        return 0;
    }

    public static /* synthetic */ String X2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new ra7((byte) 1)).collect(Collectors.joining(","));
    }

    public static int Y1(a2d a2dVar) {
        if (a2dVar instanceof k3d) {
            return ((k3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof e5d) {
            return ((e5d) a2dVar).pts_count;
        }
        if (a2dVar instanceof n6d) {
            return ((n6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof h5d) {
            return ((h5d) a2dVar).pts_count;
        }
        if (a2dVar instanceof y3d) {
            return ((y3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof e8d) {
            return ((e8d) a2dVar).pts_count;
        }
        if (a2dVar instanceof m6d) {
            return ((m6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof v2d) {
            return ((v2d) a2dVar).pts_count;
        }
        if (a2dVar instanceof h3d) {
            return ((h3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof v3d) {
            return ((v3d) a2dVar).pts_count;
        }
        if (a2dVar instanceof o6d) {
            return ((o6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof f4d) {
            return ((f4d) a2dVar).pts_count;
        }
        if (a2dVar instanceof w5d) {
            return ((w5d) a2dVar).pts_count;
        }
        if (a2dVar instanceof a6d) {
            return ((a6d) a2dVar).pts_count;
        }
        if (a2dVar instanceof z4d) {
            return ((z4d) a2dVar).pts_count;
        }
        return 0;
    }

    public static int Z1(a2d a2dVar) {
        if ((a2dVar instanceof h5d) || (a2dVar instanceof o6d) || (a2dVar instanceof m6d) || (a2dVar instanceof n6d) || (a2dVar instanceof k3d) || (a2dVar instanceof e8d) || (a2dVar instanceof y3d) || (a2dVar instanceof f4d) || (a2dVar instanceof a6d) || (a2dVar instanceof z4d)) {
            return 0;
        }
        if (a2dVar instanceof f5d) {
            return 1;
        }
        if ((a2dVar instanceof e5d) || (a2dVar instanceof h3d) || (a2dVar instanceof v3d) || (a2dVar instanceof v2d) || (a2dVar instanceof w5d)) {
            return 2;
        }
        if (a2dVar instanceof l3d) {
            return ((l3d) a2dVar).peer instanceof snc ? 2 : 0;
        }
        return 3;
    }

    public static String d2(s8d s8dVar) {
        String str = s8dVar.first_name;
        if (str != null && str.length() > 0) {
            return pm.E2(s8dVar.first_name);
        }
        String str2 = s8dVar.last_name;
        return (str2 == null || str2.length() <= 0) ? "" : pm.E2(s8dVar.last_name);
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

    public static kbd h2(vue vueVar) {
        kbd kbdVar = new kbd();
        kbdVar.blur = vueVar.i;
        kbdVar.motion = vueVar.j;
        int i = vueVar.d;
        if (i != 0) {
            kbdVar.background_color = i & 16777215;
            int i2 = kbdVar.flags;
            kbdVar.intensity = (int) (vueVar.k * 100.0f);
            kbdVar.flags = i2 | 9;
        } else {
            float f = vueVar.k;
            if (f > 0.0f) {
                kbdVar.intensity = (int) (f * 100.0f);
                kbdVar.flags |= 8;
            }
        }
        int i3 = vueVar.e;
        if (i3 != 0) {
            kbdVar.second_background_color = i3 & 16777215;
            kbdVar.rotation = pm.u1(vueVar.h, true);
            kbdVar.flags |= 16;
        }
        int i4 = vueVar.f;
        if (i4 != 0) {
            kbdVar.third_background_color = i4 & 16777215;
            kbdVar.flags |= 32;
        }
        int i5 = vueVar.g;
        if (i5 != 0) {
            kbdVar.fourth_background_color = i5 & 16777215;
            kbdVar.flags |= 64;
        }
        return kbdVar;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((scd) arrayList.get(i)).domain.toLowerCase();
            if (TextUtils.equals(lowerCase2, lowerCase)) {
                return true;
            }
            if (lowerCase.endsWith("." + lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static c0c k1(iqb iqbVar) {
        if (!gd2.T(iqbVar)) {
            return new e0c();
        }
        if (iqbVar.access_hash != 0 || iqbVar.fromMessageDialogId == 0 || iqbVar.fromMessageId == 0) {
            d0c d0cVar = new d0c();
            d0cVar.channel_id = iqbVar.id;
            d0cVar.access_hash = iqbVar.access_hash;
            return d0cVar;
        }
        f0c f0cVar = new f0c();
        f0cVar.channel_id = iqbVar.id;
        f0cVar.peer = w1(zhf.w0).n1(iqbVar.fromMessageDialogId);
        f0cVar.msg_id = iqbVar.fromMessageId;
        return f0cVar;
    }

    public static void k5(String str, e eVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
        String M0 = rf6.M0(2131751377, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        HashMap hashMap = new HashMap();
        int i = ave.F5;
        hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
        hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
        alertDialog$Builder.l(R.raw.not_available, 52, eVar.getThemedColor(i), hashMap);
        bfVar.a0 = true;
        alertDialog$Builder.j(rf6.M0(2131751964, null), null);
        bfVar.X = str;
        eVar.showDialog(bfVar);
    }

    public static void l0(ArrayList arrayList, scd scdVar) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            scd scdVar2 = (scd) arrayList.get(i);
            if (scdVar2 == scdVar ? true : (scdVar2 == null || scdVar == null) ? false : TextUtils.equals(scdVar2.domain.toLowerCase(), scdVar.domain.toLowerCase())) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static t3c l1(int i) {
        t3c t3cVar = new t3c();
        t3cVar.id = i;
        return t3cVar;
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static h4c o1(iqb iqbVar) {
        if (!gd2.T(iqbVar)) {
            n4c n4cVar = new n4c();
            n4cVar.chat_id = iqbVar.id;
            return n4cVar;
        }
        if (iqbVar == null || iqbVar.access_hash != 0 || iqbVar.fromMessageDialogId == 0 || iqbVar.fromMessageId == 0) {
            j4c j4cVar = new j4c();
            j4cVar.channel_id = iqbVar.id;
            j4cVar.access_hash = iqbVar.access_hash;
            return j4cVar;
        }
        k4c k4cVar = new k4c();
        k4cVar.channel_id = iqbVar.id;
        k4cVar.peer = w1(zhf.w0).n1(iqbVar.fromMessageDialogId);
        k4cVar.msg_id = iqbVar.fromMessageId;
        return k4cVar;
    }

    public static twb q0(nxc nxcVar) {
        twb twbVar = new twb();
        twbVar.collectible_id = nxcVar.id;
        vwc vwcVar = (vwc) l0b.i(nxcVar.attributes, vwc.class);
        twc twcVar = (twc) l0b.i(nxcVar.attributes, twc.class);
        zwc zwcVar = (zwc) l0b.i(nxcVar.attributes, zwc.class);
        twbVar.title = nxcVar.title + " #" + nxcVar.num;
        if (vwcVar != null) {
            twbVar.document_id = vwcVar.document.id;
        }
        if (zwcVar != null) {
            twbVar.pattern_document_id = zwcVar.document.id;
        }
        if (twcVar != null) {
            twbVar.center_color = twcVar.center_color;
            twbVar.edge_color = twcVar.edge_color;
            twbVar.text_color = twcVar.text_color;
            twbVar.pattern_color = twcVar.pattern_color;
        }
        return twbVar;
    }

    public static h4c q1(s8d s8dVar) {
        if (s8dVar == null || s8dVar.access_hash != 0 || s8dVar.fromMessageDialogId == 0 || s8dVar.fromMessageId == 0) {
            r4c r4cVar = new r4c();
            r4cVar.user_id = s8dVar.id;
            r4cVar.access_hash = s8dVar.access_hash;
            return r4cVar;
        }
        s4c s4cVar = new s4c();
        s4cVar.user_id = s8dVar.id;
        s4cVar.peer = w1(zhf.w0).n1(s8dVar.fromMessageDialogId);
        s4cVar.msg_id = s8dVar.fromMessageId;
        return s4cVar;
    }

    public static h4c r1(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return q1((s8d) tLObject);
        }
        if (tLObject instanceof iqb) {
            return o1((iqb) tLObject);
        }
        return null;
    }

    public static v2c s5(mfc mfcVar) {
        byte b = 0;
        if (mfcVar instanceof rfc) {
            y2c y2cVar = new y2c();
            d1c d1cVar = new d1c(b);
            y2cVar.id = d1cVar;
            TLRPC.Document document = mfcVar.document;
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            d1cVar.file_reference = document.file_reference;
            return y2cVar;
        }
        if (!(mfcVar instanceof fgc)) {
            return null;
        }
        f3c f3cVar = new f3c();
        x4c x4cVar = new x4c(b);
        f3cVar.id = x4cVar;
        TLRPC.Photo photo = mfcVar.photo;
        x4cVar.id = photo.id;
        x4cVar.access_hash = photo.access_hash;
        x4cVar.file_reference = photo.file_reference;
        return f3cVar;
    }

    public static boolean t0(mfc mfcVar, mfc mfcVar2) {
        return mfcVar instanceof rfc ? (mfcVar2 instanceof rfc) && mfcVar.document.id == mfcVar2.document.id : (mfcVar2 instanceof fgc) && mfcVar.photo.id == mfcVar2.photo.id;
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            if (s8dVar.access_hash == 0 && s8dVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    fac facVar = (fac) arrayList.get(i);
                    if (nth.n(facVar.from_id) == s8dVar.id) {
                        s8dVar.fromMessageDialogId = j;
                        s8dVar.fromMessageId = facVar.id;
                        return;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            if (iqbVar.access_hash == 0 && iqbVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    fac facVar2 = (fac) arrayList.get(i);
                    if (nth.n(facVar2.from_id) == (-iqbVar.id)) {
                        iqbVar.fromMessageDialogId = j;
                        iqbVar.fromMessageId = facVar2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static d8c v1(vue vueVar) {
        if (vueVar.l <= 0) {
            g8c g8cVar = new g8c();
            g8cVar.slug = vueVar.c;
            return g8cVar;
        }
        e8c e8cVar = new e8c();
        e8cVar.id = vueVar.l;
        e8cVar.access_hash = vueVar.m;
        return e8cVar;
    }

    public static gg7 w1(int i) {
        gg7 gg7Var;
        gg7 gg7Var2 = C5[i];
        if (gg7Var2 != null) {
            return gg7Var2;
        }
        synchronized (D5[i]) {
            gg7Var = C5[i];
            if (gg7Var == null) {
                gg7[] gg7VarArr = C5;
                gg7 gg7Var3 = new gg7(i);
                gg7VarArr[i] = gg7Var3;
                gg7Var = gg7Var3;
            }
        }
        return gg7Var;
    }

    public static ArrayList z0(g8d g8dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (g8dVar != null) {
            if (cls.isInstance(g8dVar.update)) {
                arrayList.add((a2d) cls.cast(g8dVar.update));
            }
            if (g8dVar.updates != null) {
                for (int i = 0; i < g8dVar.updates.size(); i++) {
                    a2d a2dVar = g8dVar.updates.get(i);
                    if (cls.isInstance(a2dVar)) {
                        arrayList.add((a2d) cls.cast(a2dVar));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j, String str, bo2 bo2Var) {
        u8e u8eVar;
        if (gd2.S(this.currentAccount, j)) {
            m2e m2eVar = new m2e();
            m2eVar.channel = j1(j);
            m2eVar.title = str;
            u8eVar = m2eVar;
        } else {
            u8e u8eVar2 = new u8e();
            u8eVar2.chat_id = j;
            u8eVar2.title = str;
            u8eVar = u8eVar2;
        }
        getConnectionsManager().sendRequest(u8eVar, new pa7(this, bo2Var, (byte) 1), 64);
    }

    public final boolean A2(z77 z77Var) {
        return z77Var != null && z2(z77.E0(z77Var.k));
    }

    public final void A3(long j, int i, long j2) {
        TLRPC.EncryptedChat c1;
        if (j2 == 0 || j == 0) {
            return;
        }
        if ((i > 0 || i == Integer.MIN_VALUE) && nth.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j2));
            getSecretChatHelper().u(c1, arrayList, null);
            if (i > 0) {
                int currentTime = getConnectionsManager().getCurrentTime();
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new tg7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
            }
        }
    }

    public final void A4(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (j == 0) {
            ync yncVar = this.C3;
            int i = ws7.u1;
            if (yncVar != null && TextUtils.equals(str, yncVar.suggestion)) {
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
        q6e q6eVar = new q6e();
        q6eVar.suggestion = str;
        if (j == 0) {
            q6eVar.peer = new p4c();
        } else {
            q6eVar.peer = n1(j);
        }
        getConnectionsManager().sendRequest(q6eVar, new mf1((byte) 2));
    }

    public final void A5(rwb rwbVar, nxc nxcVar) {
        z5(0L, rwbVar, nxcVar, null);
    }

    public final void B() {
        if (this.m0 || !S1().h.isEmpty()) {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                m5(null);
                getNotificationCenter().k(ws7.r, new Object[0]);
            }
        } else {
            y4(1);
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.w;
        wi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.r;
        wi7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        int i3 = messagesStorage3.n;
        wi7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.K();
        F4(true, i, i2, i3, messagesStorage4.s);
        vu7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        vu7.o0.b(new ju7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new e9e((byte) 4), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        us usVar = this.r4;
        return (usVar.p3.f() == 0 || usVar.q3.f() == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B3(long j, int i, c0c c0cVar, int i2, long j2, boolean z) {
        long j3;
        NativeByteBuffer nativeByteBuffer;
        if (i == 0 || i2 < 0) {
            return;
        }
        c0c j1 = (nth.y(j) && c0cVar == null) ? j1(j) : c0cVar;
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
                qe4.g(e, true);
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
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lg7(messagesStorage, currentTime2, currentTime2, i2, i, j));
        }
        if (j1 != null) {
            gde gdeVar = new gde();
            gdeVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(gdeVar, new ma7(this, j3, (byte) 6));
        } else {
            c3e c3eVar = new c3e();
            c3eVar.channel = j1;
            c3eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(c3eVar, new ma7(this, j3, (byte) 5));
        }
    }

    public final void B4(p99 p99Var, String str) {
        int i;
        p99 p99Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long s;
        String str2;
        bm6 bm6Var = this.Y4;
        if (bm6Var != null) {
            long j2 = 0;
            sod sodVar = (sod) bm6Var.f(0L);
            if (sodVar == null) {
                bm6 bm6Var2 = this.Y4;
                sod sodVar2 = new sod();
                bm6Var2.k(0L, sodVar2);
                sodVar = sodVar2;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i = 1;
                if (i4 >= sodVar.tags.size()) {
                    p99Var2 = p99Var;
                    z = false;
                    z2 = false;
                    break;
                }
                dtc dtcVar = sodVar.tags.get(i4);
                p99Var2 = p99Var;
                if (p99Var2.f(dtcVar.reaction)) {
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = dtcVar.title;
                    if (isEmpty) {
                        z = str3 != null;
                        dtcVar.flags &= -2;
                        dtcVar.title = null;
                    } else {
                        z = !TextUtils.equals(str3, str);
                        dtcVar.flags |= 1;
                        dtcVar.title = str;
                    }
                    z2 = true;
                } else {
                    i4++;
                }
            }
            if (!z2) {
                dtc dtcVar2 = new dtc();
                dtcVar2.reaction = p99Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    dtcVar2.title = str;
                }
                dtcVar2.count = 1;
                sodVar.tags.add(dtcVar2);
                z = true;
            }
            if (z) {
                hge hgeVar = new hge();
                hgeVar.reaction = p99Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    hgeVar.title = str;
                }
                getConnectionsManager().sendRequest(hgeVar, null);
                Collections.sort(sodVar.tags, new ic6(this, (byte) 24));
                long j3 = 0;
                int i5 = 0;
                while (i5 < sodVar.tags.size()) {
                    dtc dtcVar3 = sodVar.tags.get(i5);
                    if (dtcVar3.count <= 0) {
                        j = j2;
                    } else {
                        qqc qqcVar = dtcVar3.reaction;
                        int i6 = -1;
                        j = j2;
                        int i7 = 16;
                        if (qqcVar instanceof vqc) {
                            String substring = Utilities.a(((vqc) qqcVar).emoticon).substring(i3, 16);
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
                            s = cw6.s(j4, j5);
                        } else {
                            long j6 = j3;
                            i2 = i;
                            s = qqcVar instanceof uqc ? cw6.s(j6, ((uqc) qqcVar).document_id) : j6;
                        }
                        if ((dtcVar3.flags & i2) != 0 && (str2 = dtcVar3.title) != null) {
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
                            s = cw6.s(s, j7);
                        }
                        j3 = cw6.s(s, dtcVar3.count);
                    }
                    i5++;
                    j2 = j;
                    i3 = 0;
                    i = 1;
                }
                sodVar.hash = j3;
                M4(j2, sodVar);
                getNotificationCenter().k(ws7.n3, Long.valueOf(j2));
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
            xa7 xa7Var = this.k4;
            if (xa7Var != null) {
                this.j4 = -1L;
                this.i4 = -1L;
                pm.r(xa7Var);
                return;
            }
            return;
        }
        long longValue = l.longValue() + 2;
        long j = currentTimeMillis;
        if (j + longValue != this.j4 + this.i4) {
            pm.r(this.k4);
            this.j4 = j;
            this.i4 = longValue;
            xa7 xa7Var2 = new xa7(this, (byte) 5);
            this.k4 = xa7Var2;
            pm.i3(xa7Var2, longValue * 1000);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(Bundle bundle, e eVar, z77 z77Var, uq1 uq1Var) {
        s8d s8dVar;
        iqb iqbVar;
        zae zaeVar;
        if (eVar == null) {
            return true;
        }
        long j = bundle.getLong("user_id", 0L);
        long j2 = bundle.getLong("chat_id", 0L);
        int i = bundle.getInt("message_id", 0);
        bf bfVar = null;
        if (j != 0) {
            s8dVar = b2(Long.valueOf(j));
            iqbVar = null;
        } else if (j2 != 0) {
            iqbVar = O0(Long.valueOf(j2));
            s8dVar = null;
        } else {
            s8dVar = null;
            iqbVar = null;
        }
        if (s8dVar == null && iqbVar == null) {
            return true;
        }
        String I1 = iqbVar != null ? I1(iqbVar.restriction_reason) : I1(s8dVar.restriction_reason);
        if (I1 != null) {
            k5(I1, eVar);
            return false;
        }
        if (i == 0 || z77Var == null || iqbVar == null || iqbVar.access_hash != 0) {
            if (i == 0 || z77Var == null || uq1Var == null) {
                return true;
            }
            uq1Var.d();
            uq1Var.b = s0(-j2, i, new c27(uq1Var, eVar, bundle, false, (byte) 4));
            return false;
        }
        long E0 = z77.E0(z77Var.k);
        if (nth.B(E0)) {
            return true;
        }
        if (uq1Var != null) {
            uq1Var.d();
        } else {
            bfVar = new bf(3, null, eVar.getParentActivity());
        }
        if (E0 < 0) {
            iqbVar = O0(Long.valueOf(-E0));
        }
        if (E0 > 0 || !gd2.T(iqbVar)) {
            zae zaeVar2 = new zae();
            zaeVar2.id.add(l1(z77Var.j1()));
            zaeVar = zaeVar2;
        } else {
            iqb O0 = O0(Long.valueOf(-E0));
            u2e u2eVar = new u2e();
            u2eVar.channel = k1(O0);
            u2eVar.id.add(l1(z77Var.j1()));
            zaeVar = u2eVar;
        }
        int sendRequest = getConnectionsManager().sendRequest(zaeVar, new zo0(this, (Object) bfVar, (Object) uq1Var, (Object) eVar, (Object) bundle, (byte) 10));
        if (bfVar == null) {
            uq1Var.b = new t85((Object) this, sendRequest, (Object) eVar, (byte) 14);
            uq1Var.d();
            return false;
        }
        bfVar.setOnCancelListener(new xg(this, sendRequest, eVar, (byte) 2));
        eVar.setVisibleDialog(bfVar);
        bfVar.show();
        return false;
    }

    public final void C0(long j, boolean z) {
        iqb O0 = O0(Long.valueOf(j));
        if (O0 == null || !gd2.S(this.currentAccount, j)) {
            return;
        }
        if ((gd2.r0(O0) && !z) || O0.creator || gd2.p0(O0)) {
            return;
        }
        whc whcVar = new whc();
        whcVar.flags = 256;
        int i = getUserConfig().i();
        whcVar.id = i;
        whcVar.local_id = i;
        if (!(O0 instanceof gtb) || z) {
            whcVar.date = getConnectionsManager().getCurrentTime();
        } else {
            whcVar.date = O0.date;
        }
        wnc wncVar = new wnc();
        whcVar.from_id = wncVar;
        wncVar.user_id = getUserConfig().e();
        snc sncVar = new snc();
        whcVar.peer_id = sncVar;
        sncVar.channel_id = j;
        whcVar.dialog_id = -j;
        whcVar.post = true;
        rac racVar = new rac();
        whcVar.action = racVar;
        racVar.users.add(Long.valueOf(getUserConfig().e()));
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(whcVar);
        arrayList.add(new z77(this.currentAccount, whcVar, true, false));
        getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
        pm.h3(new za7(this, j, arrayList, (byte) 4));
    }

    public final bnc C1(long j) {
        if (j >= 0) {
            wnc wncVar = new wnc();
            wncVar.user_id = j;
            return wncVar;
        }
        long j2 = -j;
        if (gd2.T(O0(Long.valueOf(j2)))) {
            snc sncVar = new snc();
            sncVar.channel_id = j2;
            return sncVar;
        }
        unc uncVar = new unc();
        uncVar.chat_id = j2;
        return uncVar;
    }

    public final boolean C2(long j) {
        ArrayList arrayList = this.N0;
        return !arrayList.isEmpty() && arrayList.contains(Long.valueOf(j));
    }

    public final void C3(z77 z77Var) {
        if (z77Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (z77Var.k.mentioned) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new mh7(messagesStorage, z77Var.j1(), -z77Var.k.peer_id.channel_id, z77.E0(z77Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(z77Var.j1()));
        long E0 = z77.E0(z77Var.k);
        getMessagesStorage().X0(0, 0, E0, arrayList);
        byte b = 2;
        getNotificationCenter().k(ws7.E0, Long.valueOf(E0), arrayList);
        int j1 = z77Var.j1();
        fac facVar = z77Var.k;
        if (j1 < 0) {
            A3(z77.E0(facVar), TLObject.FLAG_31, z77Var.k.random_id);
            return;
        }
        if (facVar.peer_id.channel_id == 0) {
            gde gdeVar = new gde();
            gdeVar.id.add(Integer.valueOf(z77Var.j1()));
            getConnectionsManager().sendRequest(gdeVar, new ja7(this, (byte) 3));
        } else {
            c3e c3eVar = new c3e();
            c3eVar.channel = j1(z77Var.k.peer_id.channel_id);
            c3eVar.id.add(Integer.valueOf(z77Var.j1()));
            getConnectionsManager().sendRequest(c3eVar, new mf1(b));
        }
    }

    public final void C4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        lde ldeVar = new lde();
        ldeVar.order = new ArrayList<>();
        ldeVar.folder_id = i;
        byte b = 1;
        ldeVar.force = true;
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
                qub qubVar = (qub) Y0.get(i3);
                if (!(qubVar instanceof gvb)) {
                    boolean z = qubVar.pinned;
                    long j2 = qubVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(qubVar.pinnedNum));
                        if (!nth.B(qubVar.id)) {
                            h4c n1 = n1(qubVar.id);
                            iqb O0 = getMessagesController().O0(Long.valueOf(-qubVar.id));
                            if (gd2.Y(O0)) {
                                a1c a1cVar = new a1c();
                                a1cVar.community = getMessagesController().j1(O0.id);
                                ldeVar.order.add(a1cVar);
                                objectSize = a1cVar.getObjectSize();
                            } else {
                                z0c z0cVar = new z0c();
                                z0cVar.peer = n1;
                                ldeVar.order.add(z0cVar);
                                objectSize = z0cVar.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ch7(messagesStorage, arrayList2, arrayList3, b));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(ldeVar.order.size());
                int size2 = ldeVar.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ldeVar.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                qe4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(ldeVar, new ma7(this, j, (byte) 7));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            ldeVar.order = arrayList;
        }
        getConnectionsManager().sendRequest(ldeVar, new ma7(this, j, (byte) 7));
    }

    public final void C5(long j, rwb rwbVar) {
        int g = nth.g(rwbVar);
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
        int i = ws7.W;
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
        bm6 bm6Var = (bm6) this.v1.f(j);
        if (bm6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) bm6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return rf6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return rf6.M0(2131752131, null);
            }
        }
        lqb P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= P0.participants.participants.size()) {
                    break;
                }
                ksb ksbVar = P0.participants.participants.get(i);
                if (ksbVar.user_id == j2) {
                    String str2 = ksbVar.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((ksbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (ksbVar instanceof osb) {
                        return rf6.M0(2131752130, null);
                    }
                    if (ksbVar instanceof msb) {
                        return rf6.M0(2131752131, null);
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

    public final boolean D2(iqb iqbVar, s8d s8dVar) {
        rsb rsbVar;
        ArrayList<ksb> arrayList;
        if (iqbVar != null && s8dVar != null) {
            if (iif.D(s8dVar)) {
                return !gd2.r0(iqbVar);
            }
            lqb P0 = P0(iqbVar.id);
            if (P0 != null && (rsbVar = P0.participants) != null && (arrayList = rsbVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ksb ksbVar = arrayList.get(i);
                    if (ksbVar != null && ksbVar.user_id == s8dVar.id) {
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
        r5f r5fVar = this.m4;
        if (j2 == 0) {
            qub qubVar = (qub) this.W.f(j);
            if (qubVar != null) {
                qubVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = r5fVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    fyb fybVar = (fyb) m.get(i);
                    if (fybVar != null) {
                        fybVar.unread_poll_votes_count = 0;
                    }
                }
                r5fVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            fyb g = r5fVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                r5fVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        hde hdeVar = new hde();
        hdeVar.peer = n1(j);
        if (j2 != 0 && !F2(j)) {
            hdeVar.top_msg_id = (int) j2;
            hdeVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(hdeVar, new mf1((byte) 2));
        ws7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void D4(int i, long j, boolean z) {
        e0b e0bVar = new e0b(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(e0bVar)) {
            return;
        }
        hashSet.add(e0bVar);
        this.n5.add(new Pair(e0bVar, new AtomicBoolean(z)));
        xa7 xa7Var = this.o5;
        pm.r(xa7Var);
        pm.h3(xa7Var);
    }

    public final void D5(mf7 mf7Var) {
        mf7 mf7Var2;
        TLRPC.EncryptedChat c1;
        iqb O0;
        ArrayList arrayList = this.y;
        if (mf7Var != null) {
            ArrayList arrayList2 = mf7Var.k;
            ArrayList arrayList3 = mf7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = mf7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                qub qubVar = (qub) arrayList.get(i);
                boolean z = qubVar instanceof fvb;
                if ((qubVar instanceof evb) || z) {
                    long j = qubVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (nth.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        mf7Var2 = mf7Var;
                        if (mf7Var2.b(getAccountInstance(), j2, qubVar, false)) {
                            if (x(qubVar)) {
                                arrayList3.add(qubVar);
                            }
                            arrayList2.add(qubVar);
                        }
                        i++;
                        mf7Var = mf7Var2;
                    }
                }
                mf7Var2 = mf7Var;
                i++;
                mf7Var = mf7Var2;
            }
            G3(mf7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void E(long j, boolean z) {
        iqb O0 = O0(Long.valueOf(j));
        if (!gd2.T(O0) || O0.creator) {
            return;
        }
        bm6 bm6Var = this.W0;
        if (bm6Var.h(j) < 0) {
            if (gd2.p0(O0)) {
                z = false;
            }
            boolean z2 = z;
            bm6Var.k(j, Boolean.TRUE);
            v2e v2eVar = new v2e();
            v2eVar.channel = j1(j);
            v2eVar.participant = n1(getUserConfig().e());
            getConnectionsManager().sendRequest(v2eVar, new lb7((byte) 0, j, this, O0, z2));
        }
    }

    public final oc E0() {
        oc ocVar = this.q4;
        if (ocVar != null) {
            return ocVar;
        }
        oc ocVar2 = new oc(this.currentAccount);
        this.q4 = ocVar2;
        return ocVar2;
    }

    public final String E1(long j, boolean z) {
        if (j >= 0) {
            s8d b2 = b2(Long.valueOf(j));
            return z ? pm.G2(pm.E2(iif.k(b2, true))) : pm.G2(pm.E2(iif.r(b2)));
        }
        iqb O0 = O0(Long.valueOf(-j));
        return pm.G2(pm.E2(O0 == null ? "" : O0.title));
    }

    public final boolean E2(qub qubVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (hashMap.isEmpty()) {
            return false;
        }
        if (hashMap.containsKey(Long.valueOf(qubVar.id)) || hashMap.containsKey(Long.valueOf(j))) {
            return true;
        }
        if (!(qubVar instanceof fvb)) {
            return false;
        }
        for (Long l : hashMap.keySet()) {
            if (l.longValue() > 0) {
                s8d b2 = b2(l);
                if (b2 != null) {
                    j2 = b2.linked_community_id;
                }
                j2 = 0;
            } else {
                iqb O0 = O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    j2 = O0.linked_community_id;
                }
                j2 = 0;
            }
            if (j2 != 0 && (-j2) == qubVar.id) {
                return true;
            }
        }
        return false;
    }

    public final void E3(long j, long j2) {
        long j3;
        ArrayList m;
        r5f r5fVar = this.m4;
        if (j2 == 0) {
            qub qubVar = (qub) this.W.f(j);
            if (qubVar != null) {
                qubVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = r5fVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    fyb fybVar = (fyb) m.get(i);
                    if (fybVar != null) {
                        fybVar.unread_reactions_count = 0;
                    }
                }
                r5fVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            fyb g = r5fVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                r5fVar.z(j4, true);
            }
        }
        getMessagesStorage().q2(0, j, j2, false);
        ide ideVar = new ide();
        ideVar.peer = n1(j);
        byte b = 2;
        if (j2 != 0) {
            if (F2(j)) {
                ideVar.saved_peer_id = n1(j2);
                ideVar.flags |= 2;
            } else {
                ideVar.top_msg_id = (int) j2;
                ideVar.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(ideVar, new mf1(b));
        ws7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void E4(long j, s8d s8dVar, iqb iqbVar, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (s8dVar == null && iqbVar == null && encryptedChat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.commit();
        byte b = 2;
        if (nth.B(j)) {
            if (encryptedChat == null || encryptedChat.access_hash == 0) {
                return;
            }
            rde rdeVar = new rde();
            e1c e1cVar = new e1c();
            rdeVar.peer = e1cVar;
            e1cVar.chat_id = encryptedChat.id;
            e1cVar.access_hash = encryptedChat.access_hash;
            getConnectionsManager().sendRequest(rdeVar, new mf1(b), 2);
            return;
        }
        if (!z) {
            yde ydeVar = new yde();
            if (iqbVar != null) {
                ydeVar.peer = n1(-iqbVar.id);
            } else if (s8dVar != null) {
                ydeVar.peer = n1(s8dVar.id);
            }
            getConnectionsManager().sendRequest(ydeVar, new mf1(b), 2);
            return;
        }
        lxd lxdVar = new lxd();
        if (iqbVar != null) {
            lxdVar.peer = n1(-iqbVar.id);
        } else if (s8dVar != null) {
            lxdVar.peer = n1(s8dVar.id);
        }
        lxdVar.message = "";
        lxdVar.reason = irc.b;
        getConnectionsManager().sendRequest(lxdVar, new mf1(b), 2);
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
        z77 z77Var;
        boolean z;
        gg7 gg7Var;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        iqb O0;
        b69 b69Var;
        fac facVar;
        z77 z77Var2;
        lqb P0;
        c2c c2cVar;
        fac facVar2;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        boolean z6 = i == 1;
        Object[] objArr = i == 5;
        Object[] objArr2 = i == 9;
        boolean B = nth.B(j);
        if (z6 || objArr == true || objArr2 == true) {
            j2 = 0;
            z77Var = null;
            z = false;
        } else {
            if (!zo6.y("dialog_bar_replied", j, this.c4, false)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    z77 z77Var3 = (z77) arrayList.get(i3);
                    if (z77Var3 != null && !z77Var3.r1 && (facVar2 = z77Var3.k) != null && facVar2.out && !(facVar2 instanceof whc) && facVar2.peer_id != null && z77.E0(facVar2) == j) {
                        x3(j);
                        break;
                    }
                    i3++;
                }
            }
            boolean z7 = false;
            z = false;
            long j3 = 0;
            z77 z77Var4 = null;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                z77 z77Var5 = (z77) arrayList.get(i4);
                if (z77Var4 != null) {
                    if (!B) {
                        if (z77Var5.j1() <= z77Var4.j1()) {
                            if (z77Var5.j1() < 0) {
                            }
                            facVar = z77Var5.k;
                        }
                    }
                }
                facVar = z77Var5.k;
                long j4 = facVar.peer_id.channel_id;
                if (j4 != 0) {
                    j3 = j4;
                }
                z77Var4 = z77Var5;
                if ((facVar.action instanceof zbc) && (P0 = P0(facVar.peer_id.channel_id)) != null && ((c2cVar = P0.call) == null || c2cVar.id != z77Var5.k.action.call.id)) {
                    h3(0, z77Var5.k.peer_id.channel_id, true);
                }
                if (!z7 && !z77Var5.b4()) {
                    z7 = true;
                }
                if (z77Var5.b4() && !z77Var5.B4() && !z77.z3(z77Var5.k)) {
                    if (z77Var5.Z3()) {
                        if (z77.j3(z77Var5.k.media.document) ? getMessagesController().r4.c1.f : true) {
                            cw6 mediaDataController = getMediaDataController();
                            fac facVar3 = z77Var5.k;
                            mediaDataController.c(facVar3.media.document, facVar3.date, z77Var5.Y1);
                        }
                    } else if (!z77Var5.S2() && (z77Var5.G4() || z77Var5.V2())) {
                        cw6 mediaDataController2 = getMediaDataController();
                        fac facVar4 = z77Var5.k;
                        z77Var2 = z77Var5;
                        mediaDataController2.d(0, z77Var2, facVar4.media.document, facVar4.date, false);
                        if (z77Var2.b4() && z77Var2.D4()) {
                            z = true;
                        }
                    }
                }
                z77Var2 = z77Var5;
                if (z77Var2.b4()) {
                    z = true;
                }
            }
            z77Var = z77Var4;
            j2 = j3;
        }
        getMediaDataController().a1(arrayList, j, i, 0L, null, 0, null);
        final long j5 = j;
        if (i == 5) {
            c69 f = c69.f(this.currentAccount);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                z77 z77Var6 = (z77) obj;
                if (z77Var6.B4() && f.c(z77.N1(z77Var6.k)) == null && z77.O1(z77Var6.k) != null && f.d(z77.O1(z77Var6.k)) == null) {
                    String O1 = z77.O1(z77Var6.k);
                    ArrayList arrayList2 = f.c;
                    int size2 = arrayList2.size();
                    int i6 = size;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            b69Var = null;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        int i8 = i7 + 1;
                        b69Var = (b69) obj2;
                        if (TextUtils.equals(O1, b69Var.b)) {
                            break;
                        }
                        i7 = i8;
                    }
                    if (b69Var == null) {
                        b69Var = new b69();
                        b69Var.g = true;
                        b69Var.b = z77.O1(z77Var6.k);
                        b69Var.a = -1;
                        b69Var.e = z77Var6;
                        b69Var.d = z77Var6.j1();
                        f.c.add(b69Var);
                    }
                    b69Var.h.add(Integer.valueOf(z77Var6.j1()));
                    pm.h3(new nv8(f, (byte) 14));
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
                z77 z77Var7 = (z77) obj3;
                if (z77Var7.j1() > 0 && (z77Var7.k.action instanceof xbc)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(z77Var7);
                }
            }
            if (arrayList3 != null) {
                getNotificationCenter().k(ws7.o0, Long.valueOf(j5), arrayList3);
            }
        }
        getNotificationCenter().k(1, Long.valueOf(j5), arrayList, Boolean.valueOf(z6), Integer.valueOf(i));
        if (z77Var != null && !z6) {
            evb evbVar = (evb) this.W.f(j5);
            if (!(z77Var.k.action instanceof ebc)) {
                if (evbVar == null) {
                    iqb O02 = O0(Long.valueOf(j2));
                    if ((j2 == 0 || O02 != null) && (O02 == null || (!gd2.r0(O02) && !O02.min))) {
                        if (n21.a) {
                            StringBuilder o = qp8.o(j5, "not found dialog with id ", " dictCount = ");
                            o.append(this.W.m());
                            o.append(" allCount = ");
                            o.append(this.y.size());
                            qe4.b(o.toString());
                        }
                        final evb evbVar2 = new evb();
                        evbVar2.id = j5;
                        final int j1 = z77Var.j1();
                        evbVar2.top_message = j1;
                        evbVar2.last_message_date = z77Var.k.date;
                        evbVar2.flags = gd2.T(O02) ? 1 : 0;
                        if (this.g0.get(j5, 0) > 0) {
                            evbVar2.unread_count = this.g0.get(j5);
                            this.g0.delete(j5);
                            t2(j5, 0L, null);
                            if (m0()) {
                                z3 = true;
                                this.W.k(j5, evbVar2);
                                this.y.add(evbVar2);
                                ArrayList arrayList4 = new ArrayList();
                                for (i2 = 0; i2 < arrayList.size(); i2++) {
                                    z77 z77Var8 = (z77) arrayList.get(i2);
                                    if (z77Var8 != null && (z77Var8.j1() == z77Var.j1() || (z77Var8.L2() && z77Var.L2() && z77Var8.i1() == z77Var.i1()))) {
                                        arrayList4.add(z77Var8);
                                        if (z77Var8.k.peer_id.channel_id == 0) {
                                            this.a0.put(z77Var8.j1(), z77Var8);
                                            long j6 = z77Var8.k.random_id;
                                            if (j6 != 0) {
                                                this.Y.k(j6, z77Var8);
                                            }
                                        }
                                    }
                                }
                                this.X.k(j5, arrayList4);
                                this.o4.f(j5);
                                if (z3) {
                                    m5(null);
                                    getNotificationCenter().k(ws7.r, new Object[0]);
                                }
                                wi7 messagesStorage = getMessagesStorage();
                                pi7 pi7Var = new pi7() { // from class: ze7
                                    @Override // pi7
                                    public final void a(int i10) {
                                        gg7 gg7Var2 = gg7.this;
                                        if (i10 != -1) {
                                            if (i10 != 0) {
                                                evbVar2.folder_id = i10;
                                                gg7Var2.m5(null);
                                                gg7Var2.getNotificationCenter().k(ws7.r, Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (j1 > 0) {
                                            long j7 = j5;
                                            if (nth.B(j7)) {
                                                return;
                                            }
                                            gg7Var2.q3(gg7Var2.n1(j7), 0L);
                                        }
                                    }
                                };
                                gg7Var = this;
                                j5 = j;
                                messagesStorage.a.b(new xh7(messagesStorage, j, pi7Var, (byte) 1));
                                z2 = true;
                            }
                        }
                        z3 = false;
                        this.W.k(j5, evbVar2);
                        this.y.add(evbVar2);
                        ArrayList arrayList42 = new ArrayList();
                        while (i2 < arrayList.size()) {
                        }
                        this.X.k(j5, arrayList42);
                        this.o4.f(j5);
                        if (z3) {
                        }
                        wi7 messagesStorage2 = getMessagesStorage();
                        pi7 pi7Var2 = new pi7() { // from class: ze7
                            @Override // pi7
                            public final void a(int i10) {
                                gg7 gg7Var2 = gg7.this;
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        evbVar2.folder_id = i10;
                                        gg7Var2.m5(null);
                                        gg7Var2.getNotificationCenter().k(ws7.r, Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                if (j1 > 0) {
                                    long j7 = j5;
                                    if (nth.B(j7)) {
                                        return;
                                    }
                                    gg7Var2.q3(gg7Var2.n1(j7), 0L);
                                }
                            }
                        };
                        gg7Var = this;
                        j5 = j;
                        messagesStorage2.a.b(new xh7(messagesStorage2, j, pi7Var2, (byte) 1));
                        z2 = true;
                    }
                } else {
                    gg7Var = this;
                    if ((evbVar.top_message <= 0 || z77Var.j1() <= 0 || z77Var.j1() <= evbVar.top_message) && ((evbVar.top_message >= 0 || z77Var.j1() >= 0 || z77Var.j1() >= evbVar.top_message) && gg7Var.X.h(j5) >= 0 && evbVar.top_message >= 0 && evbVar.last_message_date > z77Var.k.date)) {
                        z2 = false;
                    } else {
                        z77 z77Var9 = (z77) gg7Var.a0.get(evbVar.top_message);
                        if (z77Var9 != null && z77Var9.k.peer_id.channel_id == 0) {
                            gg7Var.a0.remove(evbVar.top_message);
                        }
                        if (z77Var9 != null) {
                            long j7 = z77Var9.k.random_id;
                            if (j7 != 0) {
                                gg7Var.Y.l(j7);
                            }
                        }
                        evbVar.top_message = z77Var.j1();
                        evbVar.last_message_date = z77Var.k.date;
                        ArrayList arrayList5 = new ArrayList(1);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            z77 z77Var10 = (z77) arrayList.get(i10);
                            if (z77Var10 != null && (z77Var10.j1() == z77Var.j1() || (z77Var10.L2() && z77Var.L2() && z77Var10.i1() == z77Var.i1()))) {
                                arrayList5.add(z77Var10);
                            }
                        }
                        gg7Var.X.k(j5, arrayList5);
                        gg7Var.o4.f(j5);
                        if (z77Var.k.peer_id.channel_id == 0) {
                            gg7Var.a0.put(z77Var.j1(), z77Var);
                            long j8 = z77Var.k.random_id;
                            if (j8 != 0) {
                                gg7Var.Y.k(j8, z77Var);
                            }
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    gg7Var.m5(null);
                }
                if (z) {
                    gg7Var.getMediaDataController().y0(j5);
                }
                return z2;
            }
            if (evbVar != null) {
                this.y.remove(evbVar);
                this.I.remove(evbVar);
                this.J.remove(evbVar);
                this.L.remove(evbVar);
                this.K.remove(evbVar);
                this.M.remove(evbVar);
                this.P.remove(evbVar);
                int i11 = 0;
                while (true) {
                    mf7[] mf7VarArr = this.Q;
                    if (i11 >= mf7VarArr.length) {
                        break;
                    }
                    mf7 mf7Var = mf7VarArr[i11];
                    if (mf7Var != null) {
                        mf7Var.k.remove(evbVar);
                        this.Q[i11].l.remove(evbVar);
                    }
                    i11++;
                }
                this.w4.remove(evbVar);
                this.N.remove(evbVar);
                this.O.remove(evbVar);
                this.H.remove(evbVar);
                this.W.l(evbVar.id);
                this.U.remove(Long.valueOf(evbVar.id));
                this.V.remove(Long.valueOf(evbVar.id));
                int i12 = this.X1.get(evbVar.folder_id, 0);
                if (i12 > 0) {
                    this.X1.put(evbVar.folder_id, i12 - 1);
                }
                this.X.l(evbVar.id);
                ArrayList arrayList6 = (ArrayList) this.w.get(evbVar.folder_id);
                if (arrayList6 != null) {
                    arrayList6.remove(evbVar);
                }
                w4(evbVar);
                z77 z77Var11 = (z77) this.a0.get(evbVar.top_message);
                if (z77Var11 != null && z77Var11.k.peer_id.channel_id == 0) {
                    this.a0.remove(evbVar.top_message);
                }
                if (z77Var11 != null) {
                    long j9 = z77Var11.k.random_id;
                    if (j9 != 0) {
                        this.Y.l(j9);
                    }
                }
                z4 = false;
                evbVar.top_message = 0;
                getNotificationsController().Q(evbVar.id);
                getNotificationCenter().k(ws7.R0, new Object[0]);
            } else {
                z4 = false;
            }
            if (!nth.y(j5)) {
                return z4;
            }
            ed2 i1 = i1(-j5, z4, null);
            if (i1 != null && (O0 = O0(Long.valueOf(z77Var.k.action.channel_id))) != null) {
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
            if7 if7Var = (if7) sparseArray.get(i);
            if (if7Var != null) {
                if (if7Var.a) {
                    return;
                }
                if (System.currentTimeMillis() - if7Var.b <= this.r4.K1.f() * 1000 && !z) {
                    return;
                }
            }
            if (if7Var == null) {
                if7Var = new if7();
                if7Var.a = true;
                sparseArray.put(i, if7Var);
            }
            if7Var.a = false;
            g4e g4eVar = new g4e();
            q0c q0cVar = new q0c();
            g4eVar.chatlist = q0cVar;
            q0cVar.filter_id = i;
            getConnectionsManager().sendRequest(g4eVar, new ue7((Object) this, i, (Object) if7Var, (byte) 10));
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

    public final nnc F1(long j) {
        nnc nncVar;
        t8d c2 = c2(j);
        return (c2 == null || (nncVar = c2.settings) == null) ? (nnc) this.l1.f(j) : nncVar;
    }

    public final boolean F2(long j) {
        iqb O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.monoforum;
    }

    public final boolean F3(iqb iqbVar, s8d s8dVar, jqb jqbVar) {
        rsb rsbVar;
        ArrayList<ksb> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (jqbVar == null) {
            return true;
        }
        jqb jqbVar2 = null;
        if (iqbVar != null && s8dVar != null) {
            if (iif.D(s8dVar)) {
                jqbVar2 = iqbVar.admin_rights;
            } else {
                lqb P0 = P0(iqbVar.id);
                if (P0 != null && (rsbVar = P0.participants) != null && (arrayList = rsbVar.participants) != null) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ksb ksbVar = arrayList.get(i);
                        if (ksbVar == null || ksbVar.user_id != s8dVar.id) {
                            i++;
                        } else if ((ksbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant) != null) {
                            jqbVar2 = channelParticipant.admin_rights;
                        }
                    }
                }
            }
        }
        if ((!jqbVar.change_info || (jqbVar2 != null && jqbVar2.change_info)) && ((!jqbVar.post_messages || (jqbVar2 != null && jqbVar2.post_messages)) && ((!jqbVar.edit_messages || (jqbVar2 != null && jqbVar2.edit_messages)) && ((!jqbVar.delete_messages || (jqbVar2 != null && jqbVar2.delete_messages)) && ((!jqbVar.ban_users || (jqbVar2 != null && jqbVar2.ban_users)) && ((!jqbVar.invite_users || (jqbVar2 != null && jqbVar2.invite_users)) && ((!jqbVar.pin_messages || (jqbVar2 != null && jqbVar2.pin_messages)) && ((!jqbVar.add_admins || (jqbVar2 != null && jqbVar2.add_admins)) && ((!jqbVar.anonymous || (jqbVar2 != null && jqbVar2.anonymous)) && ((!jqbVar.manage_call || (jqbVar2 != null && jqbVar2.manage_call)) && ((!jqbVar.other || (jqbVar2 != null && jqbVar2.other)) && (!jqbVar.manage_linked_peers || (jqbVar2 != null && jqbVar2.manage_linked_peers))))))))))))) {
            if (!jqbVar.manage_topics) {
                return true;
            }
            if (jqbVar2 != null && jqbVar2.manage_topics) {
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
        fmd fmdVar;
        fmd fmdVar2;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        int i5;
        bm6 bm6Var;
        s8d s8dVar;
        gg7 gg7Var;
        Integer num;
        iqb iqbVar;
        ArrayList arrayList;
        fac facVar;
        int i6;
        iqb iqbVar2;
        ArrayList arrayList2;
        final gg7 gg7Var2 = this;
        Integer num2 = 0;
        if (z) {
            if (gg7Var2.j2) {
                return;
            }
            gg7Var2.getUserConfig().x(1, false);
            gg7Var2.j2 = true;
            final byte b = 0;
            gg7Var2.getConnectionsManager().sendRequest(new ibe(), new RequestDelegate(gg7Var2) { // from class: kc7
                public final /* synthetic */ gg7 b;

                {
                    this.b = gg7Var2;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (b) {
                        case 0:
                            if (tLObject != null) {
                                gg7 gg7Var3 = this.b;
                                gg7Var3.k2 = (ynd) tLObject;
                                for (int i7 = 0; i7 < gg7Var3.k2.dialogs.size(); i7++) {
                                    gg7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                gg7Var3.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (jxbVar == null) {
                                gg7 gg7Var4 = this.b;
                                gg7Var4.l2 = (fmd) tLObject;
                                gg7Var4.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            w9e w9eVar = new w9e();
            w9eVar.limit = 100;
            w9eVar.exclude_pinned = true;
            w9eVar.offset_peer = new p4c();
            final byte b2 = 1;
            getConnectionsManager().sendRequest(w9eVar, new RequestDelegate(this) { // from class: kc7
                public final /* synthetic */ gg7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (b2) {
                        case 0:
                            if (tLObject != null) {
                                gg7 gg7Var3 = this.b;
                                gg7Var3.k2 = (ynd) tLObject;
                                for (int i7 = 0; i7 < gg7Var3.k2.dialogs.size(); i7++) {
                                    gg7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                gg7Var3.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (jxbVar == null) {
                                gg7 gg7Var4 = this.b;
                                gg7Var4.l2 = (fmd) tLObject;
                                gg7Var4.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (gg7Var2.k2 == null || (fmdVar = gg7Var2.l2) == null) {
            return;
        }
        int size = fmdVar.messages.size();
        final int size2 = gg7Var2.l2.dialogs.size();
        gg7Var2.v0(gg7Var2.k2);
        gg7Var2.l2.dialogs.addAll(gg7Var2.k2.dialogs);
        gg7Var2.l2.messages.addAll(gg7Var2.k2.messages);
        gg7Var2.l2.users.addAll(gg7Var2.k2.users);
        gg7Var2.l2.chats.addAll(gg7Var2.k2.chats);
        bm6 bm6Var2 = new bm6();
        final bm6 bm6Var3 = new bm6();
        bm6 bm6Var4 = new bm6();
        bm6 bm6Var5 = new bm6();
        for (int i7 = 0; i7 < gg7Var2.l2.users.size(); i7++) {
            s8d s8dVar2 = gg7Var2.l2.users.get(i7);
            bm6Var4.k(s8dVar2.id, s8dVar2);
        }
        for (int i8 = 0; i8 < gg7Var2.l2.chats.size(); i8++) {
            iqb iqbVar3 = gg7Var2.l2.chats.get(i8);
            bm6Var5.k(iqbVar3.id, iqbVar3);
        }
        int i9 = 0;
        fac facVar2 = null;
        while (i9 < gg7Var2.l2.messages.size()) {
            fac facVar3 = gg7Var2.l2.messages.get(i9);
            if (i9 < size && (facVar2 == null || facVar3.date < facVar2.date)) {
                facVar2 = facVar3;
            }
            bnc bncVar = facVar3.peer_id;
            int i10 = i9;
            long j = bncVar.channel_id;
            if (j != 0) {
                iqb iqbVar4 = (iqb) bm6Var5.f(j);
                if (iqbVar4 != null && iqbVar4.left) {
                }
                z77 z77Var = new z77(gg7Var2.currentAccount, facVar3, bm6Var4, bm6Var5, false, true);
                long E0 = z77.E0(z77Var.k);
                arrayList2 = (ArrayList) bm6Var3.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                arrayList2.add(z77Var);
                bm6Var3.k(E0, arrayList2);
            } else {
                long j2 = bncVar.chat_id;
                if (j2 != 0 && (iqbVar2 = (iqb) bm6Var5.f(j2)) != null && iqbVar2.migrated_to != null) {
                }
                z77 z77Var2 = new z77(gg7Var2.currentAccount, facVar3, bm6Var4, bm6Var5, false, true);
                long E02 = z77.E0(z77Var2.k);
                arrayList2 = (ArrayList) bm6Var3.f(E02);
                if (arrayList2 == null) {
                }
                arrayList2.add(z77Var2);
                bm6Var3.k(E02, arrayList2);
            }
            i9 = i10 + 1;
        }
        int i11 = 0;
        while (true) {
            int size3 = gg7Var2.l2.dialogs.size();
            fmdVar2 = gg7Var2.l2;
            concurrentHashMap = gg7Var2.V;
            concurrentHashMap2 = gg7Var2.U;
            if (i11 >= size3) {
                break;
            }
            qub qubVar = fmdVar2.dialogs.get(i11);
            nth.w(qubVar);
            long j3 = qubVar.id;
            if (j3 != 0) {
                if (qubVar.last_message_date == 0 && (arrayList = (ArrayList) bm6Var3.f(j3)) != null) {
                    int i12 = TLObject.FLAG_31;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        z77 z77Var3 = (z77) arrayList.get(i13);
                        if (z77Var3 != null && (facVar = z77Var3.k) != null && (i6 = facVar.date) > i12) {
                            i12 = i6;
                        }
                    }
                    if (i12 > Integer.MIN_VALUE) {
                        qubVar.last_message_date = i12;
                    }
                }
                boolean x = nth.x(qubVar);
                long j4 = qubVar.id;
                if (x) {
                    iqb iqbVar5 = (iqb) bm6Var5.f(-j4);
                    if (iqbVar5 == null || !iqbVar5.left) {
                        gg7Var = this;
                        num = num2;
                        gg7Var.U0.put(-qubVar.id, qubVar.pts);
                    }
                } else {
                    gg7Var = this;
                    num = num2;
                    if (nth.y(j4) && (iqbVar = (iqb) bm6Var5.f(-qubVar.id)) != null && iqbVar.migrated_to != null) {
                        i11++;
                        gg7Var2 = gg7Var;
                        num2 = num;
                    }
                }
                bm6Var2.k(qubVar.id, qubVar);
                Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(qubVar.id));
                if (num3 == null) {
                    num3 = num;
                }
                concurrentHashMap2.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num3.intValue(), qubVar.read_inbox_max_id)));
                Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar.id));
                if (num4 == null) {
                    num4 = num;
                }
                concurrentHashMap.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num4.intValue(), qubVar.read_outbox_max_id)));
                i11++;
                gg7Var2 = gg7Var;
                num2 = num;
            }
            gg7Var = this;
            num = num2;
            i11++;
            gg7Var2 = gg7Var;
            num2 = num;
        }
        sq5.T(fmdVar2.messages);
        int i14 = 0;
        while (i14 < gg7Var2.l2.messages.size()) {
            fac facVar4 = gg7Var2.l2.messages.get(i14);
            gac gacVar = facVar4.action;
            if ((gacVar instanceof wac) && (s8dVar = (s8d) bm6Var4.f(gacVar.user_id)) != null && s8dVar.bot) {
                facVar4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                facVar4.flags |= 64;
            }
            gac gacVar2 = facVar4.action;
            if ((gacVar2 instanceof ebc) || (gacVar2 instanceof oac)) {
                i5 = size;
                bm6Var = bm6Var2;
                facVar4.unread = false;
                facVar4.media_unread = false;
            } else {
                ConcurrentHashMap concurrentHashMap3 = facVar4.out ? concurrentHashMap : concurrentHashMap2;
                Integer num5 = (Integer) concurrentHashMap3.get(Long.valueOf(facVar4.dialog_id));
                if (num5 == null) {
                    i5 = size;
                    bm6Var = bm6Var2;
                    num5 = Integer.valueOf(gg7Var2.getMessagesStorage().W(facVar4.dialog_id, facVar4.out));
                    concurrentHashMap3.put(Long.valueOf(facVar4.dialog_id), num5);
                } else {
                    i5 = size;
                    bm6Var = bm6Var2;
                }
                facVar4.unread = num5.intValue() < facVar4.id;
            }
            i14++;
            size = i5;
            bm6Var2 = bm6Var;
        }
        final int i15 = size;
        final bm6 bm6Var6 = bm6Var2;
        final wi7 messagesStorage = gg7Var2.getMessagesStorage();
        final fmd fmdVar3 = gg7Var2.l2;
        final fac facVar5 = facVar2;
        messagesStorage.a.b(new Runnable(fmdVar3, size2, i, i2, i3, i4, facVar5, i15, bm6Var6, bm6Var3) { // from class: yg7
            public final /* synthetic */ fmd b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int h;
            public final /* synthetic */ fac n;
            public final /* synthetic */ bm6 r;
            public final /* synthetic */ bm6 s;

            {
                this.r = bm6Var6;
                this.s = bm6Var3;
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
                wi7 wi7Var = wi7.this;
                final fmd fmdVar4 = this.b;
                int i16 = this.c;
                int i17 = this.d;
                final int i18 = this.e;
                final int i19 = this.f;
                final int i20 = this.h;
                fac facVar6 = this.n;
                bm6 bm6Var7 = this.r;
                final bm6 bm6Var8 = this.s;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = fmdVar4.dialogs.size() - i16;
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    int i21 = i16;
                    while (i21 < fmdVar4.dialogs.size()) {
                        arrayList6.add(Long.valueOf(fmdVar4.dialogs.get(i21).id));
                        i21++;
                        bm6Var7 = bm6Var7;
                    }
                    final bm6 bm6Var9 = bm6Var7;
                    int i22 = 0;
                    SQLiteCursor queryFinalized = wi7Var.b.queryFinalized("SELECT did, pinned FROM dialogs WHERE 1", new Object[0]);
                    int i23 = 0;
                    while (queryFinalized.next()) {
                        try {
                            fac facVar7 = facVar6;
                            long longValue = queryFinalized.longValue(i22);
                            int i24 = i17;
                            int intValue = queryFinalized.intValue(1);
                            if (!nth.B(longValue)) {
                                arrayList4.add(Long.valueOf(longValue));
                                if (intValue > 0) {
                                    i23 = Math.max(intValue, i23);
                                    longSparseIntArray.put(longValue, intValue);
                                    arrayList5.add(Long.valueOf(longValue));
                                }
                            }
                            facVar6 = facVar7;
                            i17 = i24;
                            i22 = 0;
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z2 = true;
                            try {
                                wi7Var.p(e, z2);
                                SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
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
                                sQLiteDatabase = wi7Var.b;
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
                            sQLiteDatabase = wi7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    int i25 = i17;
                    fac facVar8 = facVar6;
                    Collections.sort(arrayList5, new bh4(longSparseIntArray, (byte) 2));
                    while (arrayList5.size() < size4) {
                        arrayList5.add(0, 0L);
                    }
                    queryFinalized.dispose();
                    String str = "(" + TextUtils.join(",", arrayList4) + ")";
                    wi7Var.b.beginTransaction();
                    wi7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM dialogs WHERE did IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM polls_v2 WHERE 1").stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM widget_state WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM widget_heights WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM media_v4 WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM messages_holes WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid IN " + str).stepThis().dispose();
                    wi7Var.b.commitTransaction();
                    int i26 = 0;
                    while (i26 < size4) {
                        qub qubVar2 = fmdVar4.dialogs.get(i16 + i26);
                        if (!(qubVar2 instanceof evb) || qubVar2.pinned) {
                            int indexOf = arrayList5.indexOf(Long.valueOf(qubVar2.id));
                            int indexOf2 = arrayList6.indexOf(Long.valueOf(qubVar2.id));
                            if (indexOf == -1 || indexOf2 == -1) {
                                arrayList3 = arrayList6;
                            } else if (indexOf == indexOf2) {
                                arrayList3 = arrayList6;
                                int i27 = longSparseIntArray.get(qubVar2.id, -1);
                                if (i27 != -1) {
                                    qubVar2.pinnedNum = i27;
                                }
                            } else {
                                arrayList3 = arrayList6;
                                int i28 = longSparseIntArray.get(((Long) arrayList5.get(indexOf2)).longValue(), -1);
                                if (i28 != -1) {
                                    qubVar2.pinnedNum = i28;
                                }
                            }
                            if (qubVar2.pinnedNum == 0) {
                                qubVar2.pinnedNum = (size4 - i26) + i23;
                            }
                        } else {
                            arrayList3 = arrayList6;
                        }
                        i26++;
                        arrayList6 = arrayList3;
                    }
                    wi7Var.k1(fmdVar4, 0);
                    wi7Var.H1(i25, i18, i19, i20);
                    int m = wi7Var.getUserConfig().m(0) + fmdVar4.dialogs.size();
                    int i29 = facVar8.id;
                    int i30 = facVar8.date;
                    bnc bncVar2 = facVar8.peer_id;
                    long j11 = bncVar2.channel_id;
                    if (j11 != 0) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= fmdVar4.chats.size()) {
                                j10 = 0;
                                break;
                            }
                            iqb iqbVar6 = fmdVar4.chats.get(i31);
                            if (iqbVar6.id == j11) {
                                j10 = iqbVar6.access_hash;
                                break;
                            }
                            i31++;
                        }
                        j7 = j11;
                        j8 = j10;
                        j5 = 0;
                        j6 = 0;
                    } else {
                        long j12 = bncVar2.chat_id;
                        if (j12 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= fmdVar4.chats.size()) {
                                    j9 = 0;
                                    break;
                                }
                                iqb iqbVar7 = fmdVar4.chats.get(i32);
                                if (iqbVar7.id == j12) {
                                    j9 = iqbVar7.access_hash;
                                    break;
                                }
                                i32++;
                            }
                            j6 = j12;
                            j8 = j9;
                            j5 = 0;
                            j7 = 0;
                        } else {
                            long j13 = bncVar2.user_id;
                            if (j13 != 0) {
                                for (int i33 = 0; i33 < fmdVar4.users.size(); i33++) {
                                    s8d s8dVar3 = fmdVar4.users.get(i33);
                                    if (s8dVar3.id == j13) {
                                        j5 = j13;
                                        j8 = s8dVar3.access_hash;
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
                        wi7Var.getUserConfig().w(i37, i35, i36, j5, j6, j7, j8);
                        wi7Var.getUserConfig().y(i37, m);
                        i34 = i37 + 1;
                        i29 = i35;
                        i30 = i36;
                    }
                    wi7Var.getUserConfig().w = false;
                    wi7Var.getUserConfig().u(false);
                    final gg7 messagesController = wi7Var.getMessagesController();
                    messagesController.getClass();
                    Utilities.d.b(new Runnable() { // from class: ie7
                        @Override // java.lang.Runnable
                        public final void run() {
                            gg7 gg7Var3 = gg7.this;
                            gg7Var3.d2 = false;
                            gg7Var3.getMessagesStorage().P1(i18);
                            gg7Var3.getMessagesStorage().O1(i19);
                            gg7Var3.getMessagesStorage().Q1(i20);
                            gg7Var3.Z0();
                            pm.h3(new h17(gg7Var3, fmdVar4, bm6Var9, bm6Var8, (byte) 8));
                        }
                    });
                    SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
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
        gg7Var2.k2 = null;
        gg7Var2.l2 = null;
    }

    public final void F5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.L0.size(); i++) {
                ((mf7) this.L0.get(i)).p = false;
            }
        } else {
            if (!((mf7) this.L0.get(0)).d()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= this.L0.size()) {
                        break;
                    }
                    if (((mf7) this.L0.get(i2)).d()) {
                        this.L0.add(0, (mf7) this.L0.remove(i2));
                        break;
                    }
                    i2++;
                }
            }
            t3();
        }
        getMessagesStorage().E1();
        getNotificationCenter().k(ws7.P2, new Object[0]);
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
        bm6 bm6Var = this.T1;
        bm6 clone = bm6Var != null ? bm6Var.clone() : null;
        bm6 bm6Var2 = this.U1;
        pm.h3(new la7(this, clone, bm6Var2 != null ? bm6Var2.clone() : null, b));
        return true;
    }

    public final cld G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new ae7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        bm6 bm6Var;
        s8d b2;
        t9d t9dVar;
        if ((!z || !nth.D(j) || (b2 = b2(Long.valueOf(j))) == null || (t9dVar = b2.status) == null || t9dVar.expires >= 0) && (bm6Var = (bm6) this.c0.f(j)) != null) {
            return (CharSequence) bm6Var.f(j2);
        }
        return null;
    }

    public final boolean G2(long j) {
        iqb O0 = O0(Long.valueOf(-j));
        return gd2.p0(O0) && gd2.A(this.currentAccount, O0, 24);
    }

    public final void G3(mf7 mf7Var, ArrayList arrayList) {
        if (!this.S || mf7Var == null || mf7Var.d() || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(50, arrayList.size());
        long j = 1;
        for (int i = 0; i < min; i++) {
            j = (j * 31) + ((qub) arrayList.get(i)).id;
        }
        int i2 = mf7Var.a;
        SparseArray sparseArray = this.T;
        Long l = (Long) sparseArray.get(i2);
        if (l == null || l.longValue() != j) {
            sparseArray.put(mf7Var.a, Long.valueOf(j));
            ArrayList arrayList2 = new ArrayList(min);
            for (int i3 = 0; i3 < min; i3++) {
                qub qubVar = (qub) arrayList.get(i3);
                arrayList2.add(new Pair(Long.valueOf(qubVar.id), Integer.valueOf(qubVar.last_message_date)));
            }
            wi7 messagesStorage = getMessagesStorage();
            int i4 = mf7Var.a;
            messagesStorage.getClass();
            if (arrayList2.isEmpty()) {
                return;
            }
            messagesStorage.a.b(new fh7(messagesStorage, i4, arrayList2, (byte) 3));
        }
    }

    public final boolean G4(long j) {
        if (j == 0 || !pm.S1()) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
            return true;
        }
        if (!w2((qub) this.W.f(j))) {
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
        bm6 bm6Var = new bm6();
        bm6 bm6Var2 = new bm6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (!it3.hasNext()) {
                this.h0 = bm6Var.m();
                pm.h3(new la7(this, bm6Var, bm6Var2, (byte) 1));
                return;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Long l = (Long) entry.getKey();
            boolean B = nth.B(l.longValue());
            Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                Integer num = (Integer) entry2.getKey();
                ArrayList arrayList = (ArrayList) entry2.getValue();
                bm6 bm6Var3 = new bm6();
                bm6 bm6Var4 = new bm6();
                bm6Var.k(l.longValue(), bm6Var3);
                bm6Var2.k(l.longValue(), bm6Var4);
                if (l.longValue() > 0 || B || arrayList.size() == i4) {
                    it = it3;
                    it2 = it4;
                    xf7 xf7Var = (xf7) arrayList.get(0);
                    s8d b2 = b2(Long.valueOf(xf7Var.b));
                    if (b2 == null) {
                        it3 = it;
                        it4 = it2;
                        i4 = 1;
                    } else {
                        boolean z = l.longValue() < 0 && !B;
                        uuc uucVar = xf7Var.c;
                        if (uucVar instanceof dvc) {
                            str = z ? rf6.a0("IsRecordingAudio", null, 2131748741, d2(b2)) : rf6.M0(2131745882, null);
                            i = 1;
                        } else {
                            if (uucVar instanceof evc) {
                                str = z ? rf6.a0("IsRecordingRound", null, 2131748740, d2(b2)) : rf6.M0(2131745881, null);
                            } else if (uucVar instanceof nvc) {
                                str = z ? rf6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : rf6.M0(2131745098, null);
                            } else {
                                if (uucVar instanceof kvc) {
                                    a03 = z ? rf6.a0("IsSendingAudio", null, 2131748736, d2(b2)) : rf6.M0(2131745105, null);
                                } else if (uucVar instanceof ovc) {
                                    a03 = z ? rf6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : rf6.M0(2131745098, null);
                                } else if (uucVar instanceof fvc) {
                                    a03 = z ? rf6.a0("IsRecordingVideo", null, 2131748739, d2(b2)) : rf6.M0(2131745878, null);
                                } else if (uucVar instanceof lvc) {
                                    a03 = z ? rf6.a0("IsSendingFile", null, 2131748735, d2(b2)) : rf6.M0(2131745104, null);
                                } else if (uucVar instanceof mvc) {
                                    a03 = z ? rf6.a0("IsSendingPhoto", null, 2131748733, d2(b2)) : rf6.M0(2131745101, null);
                                } else if (uucVar instanceof avc) {
                                    i = 3;
                                    str = z ? rf6.a0("IsSendingGame", null, 2131748734, d2(b2)) : rf6.M0(2131745103, null);
                                } else {
                                    if (uucVar instanceof bvc) {
                                        a0 = z ? rf6.a0("IsSelectingLocation", null, 2131748737, d2(b2)) : rf6.M0(2131745169, null);
                                    } else if (uucVar instanceof wuc) {
                                        a0 = z ? rf6.a0("IsSelectingContact", null, 2131748738, d2(b2)) : rf6.M0(2131745170, null);
                                    } else {
                                        if (uucVar instanceof zuc) {
                                            String str2 = ((zuc) uucVar).emoticon;
                                            a02 = z ? rf6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b2), str2) : rf6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                        } else if (uucVar instanceof xuc) {
                                            a02 = z ? rf6.a0("IsChoosingSticker", null, 2131748743, d2(b2)) : rf6.M0(2131752029, null);
                                        } else {
                                            a0 = z ? rf6.a0("IsTypingGroup", null, 2131748730, d2(b2)) : rf6.M0(2131743331, null);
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
                        s8d b22 = b2(Long.valueOf(((xf7) obj).b));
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
                            a04 = rf6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                        } else if (arrayList.size() > 2) {
                            try {
                                a04 = String.format(rf6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                            } catch (Exception unused) {
                                a04 = "LOC_ERR: AndMoreTypingGroup";
                            }
                        } else {
                            a04 = rf6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                        }
                        str = a04;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        str = null;
                    }
                }
                if (str != null) {
                    Paint paint = ave.D0;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setTypeface(pm.o());
                        paint.setTextSize(pm.M(14.0f));
                    }
                    bm6Var3.k(num.intValue(), wx3.m(str, paint.getFontMetricsInt(), false, null, 0));
                    bm6Var4.k(num.intValue(), Integer.valueOf(i2));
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
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new mg7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        if (!getUserConfig().o() || this.B0) {
            return;
        }
        this.B0 = true;
        c5e c5eVar = new c5e();
        c5eVar.offset = z ? 0 : this.C0.size();
        c5eVar.limit = z ? 20 : 100;
        getConnectionsManager().sendRequest(c5eVar, new vj1((Object) this, z, (Object) c5eVar, (byte) 8));
    }

    public final Integer H1(long j, long j2) {
        bm6 bm6Var = (bm6) this.d0.f(j);
        if (bm6Var == null) {
            return null;
        }
        return (Integer) bm6Var.f(j2);
    }

    public final boolean H2(long j) {
        iqb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        return gd2.V(O0) && O0.in_news;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H4(z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        wi7 messagesStorage = getMessagesStorage();
        long E0 = z77.E0(z77Var.k);
        int T0 = z77Var.T0();
        messagesStorage.getClass();
        bm6 bm6Var = new bm6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        bm6Var.k(E0, arrayList);
        Object[] objArr = 0;
        messagesStorage.L(new kd7((Object) messagesStorage, (Object) bm6Var, false, (byte) 2));
        t5e t5eVar = new t5e();
        t5eVar.peer = n1(z77.E0(z77Var.k));
        fac facVar = z77Var.k;
        t5eVar.receiver_id = s1(facVar != null ? facVar.ephemeralReceiverBotId : 0L);
        t5eVar.id = z77Var.T0();
        getConnectionsManager().sendRequestTyped(t5eVar, new dr0(objArr == true ? 1 : 0));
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
                z77 z77Var = (z77) obj;
                if (z77Var.D3() && !arrayList2.contains(Long.valueOf(z77Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(z77Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((xf7) arrayList4.get(i2)).b))) {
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

    public final void I(iqb iqbVar, s8d s8dVar, uf7 uf7Var) {
        ksb ksbVar;
        ArrayList<ksb> arrayList;
        if (iqbVar.megagroup || gd2.T(iqbVar)) {
            v2e v2eVar = new v2e();
            v2eVar.channel = j1(iqbVar.id);
            v2eVar.participant = q1(s8dVar);
            getConnectionsManager().sendRequest(v2eVar, new zg5(uf7Var, (byte) 10));
            return;
        }
        lqb P0 = P0(iqbVar.id);
        if (P0 == null) {
            uf7Var.a(false, null, null);
            return;
        }
        rsb rsbVar = P0.participants;
        if (rsbVar != null && (arrayList = rsbVar.participants) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ksbVar = P0.participants.participants.get(i);
                if (ksbVar != null && ksbVar.user_id == s8dVar.id) {
                    break;
                }
            }
        }
        ksbVar = null;
        boolean z = ksbVar != null;
        rsb rsbVar2 = P0.participants;
        uf7Var.a(z, (rsbVar2 == null || rsbVar2.admin_id != s8dVar.id) ? null : ce2.l0(true), null);
    }

    public final e17 I0() {
        e17 e17Var = this.n0;
        if (e17Var != null) {
            return e17Var;
        }
        synchronized (D5[this.currentAccount]) {
            e17 e17Var2 = this.n0;
            if (e17Var2 != null) {
                return e17Var2;
            }
            e17 e17Var3 = new e17(this.currentAccount);
            this.n0 = e17Var3;
            return e17Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rrc rrcVar = (rrc) arrayList.get(i);
            Set set = this.Q3;
            if ((set == null || !set.contains(rrcVar.reason)) && !"sensitive".equals(rrcVar.reason)) {
                if (!"all".equals(rrcVar.platform)) {
                    if ("android".equals(rrcVar.platform) || "android-ios".equals(rrcVar.platform) || "ios-android".equals(rrcVar.platform)) {
                        a.t();
                        if (!n21.a()) {
                        }
                    }
                    if (!"android-all".equals(rrcVar.platform)) {
                    }
                }
                return rrcVar.text;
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
        bm6 bm6Var = (bm6) this.v1.f(j);
        if (bm6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) bm6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        lqb P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                ksb ksbVar = P0.participants.participants.get(i);
                gkb.a(ksbVar, j2, str2);
                if (ksbVar.user_id == j2) {
                    if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        ksbVar.rank = str2;
                    }
                }
            }
        }
        ws7.f(this.currentAccount).k(2, 0);
        ws7.f(this.currentAccount).k(ws7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        wi7 c0 = wi7.c0(this.currentAccount);
        c0.a.b(new wg7(c0, -j, j2, str2, (byte) 0));
    }

    public final void J(qub qubVar, h4c h4cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (nth.B(qubVar.id)) {
            return;
        }
        long j2 = qubVar.id;
        bm6 bm6Var = this.Z0;
        if (bm6Var.h(j2) < 0) {
            rae raeVar = new rae();
            if (h4cVar == null) {
                h4cVar = n1(qubVar.id);
            }
            raeVar.peer = h4cVar;
            raeVar.limit = 1;
            bm6Var.k(qubVar.id, Boolean.TRUE);
            if (n21.a) {
                qp8.r(qubVar.id, new StringBuilder("checkLastDialogMessage for "));
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(raeVar.peer.getObjectSize() + 60);
                } catch (Exception e) {
                    nativeByteBuffer = null;
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(14);
                    nativeByteBuffer.writeInt64(qubVar.id);
                    nativeByteBuffer.writeInt32(qubVar.top_message);
                    nativeByteBuffer.writeInt32(qubVar.read_inbox_max_id);
                    nativeByteBuffer.writeInt32(qubVar.read_outbox_max_id);
                    nativeByteBuffer.writeInt32(qubVar.unread_count);
                    nativeByteBuffer.writeInt32(qubVar.last_message_date);
                    nativeByteBuffer.writeInt32(qubVar.pts);
                    nativeByteBuffer.writeInt32(qubVar.flags);
                    nativeByteBuffer.writeBool(qubVar.pinned);
                    nativeByteBuffer.writeInt32(qubVar.pinnedNum);
                    nativeByteBuffer.writeInt32(qubVar.unread_mentions_count);
                    nativeByteBuffer.writeBool(qubVar.unread_mark);
                    nativeByteBuffer.writeInt32(qubVar.folder_id);
                    raeVar.peer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    qe4.g(exc, true);
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(raeVar, new ec7((Object) this, (Object) qubVar, j, (byte) 13));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(raeVar, new ec7((Object) this, (Object) qubVar, j, (byte) 13));
        }
    }

    public final int J0() {
        boolean p = getUserConfig().p();
        us usVar = this.r4;
        return (p ? usVar.z1 : usVar.y1).f();
    }

    public final px9 J1() {
        px9 px9Var = this.k0;
        if (px9Var != null) {
            return px9Var;
        }
        synchronized (D5[this.currentAccount]) {
            px9 px9Var2 = this.k0;
            if (px9Var2 != null) {
                return px9Var2;
            }
            px9 px9Var3 = new px9(this.currentAccount);
            this.k0 = px9Var3;
            return px9Var3;
        }
    }

    public final boolean J3() {
        return getUserConfig().p() || this.r4.v0.f;
    }

    public final void J4(Object obj, TLRPC.Document document) {
        if (obj != null) {
            byte b = 0;
            if (z77.G3(document, false)) {
                jee jeeVar = new jee();
                d1c d1cVar = new d1c(b);
                jeeVar.id = d1cVar;
                d1cVar.id = document.id;
                d1cVar.access_hash = document.access_hash;
                byte[] bArr = document.file_reference;
                d1cVar.file_reference = bArr;
                if (bArr == null) {
                    d1cVar.file_reference = new byte[0];
                }
                jeeVar.unsave = false;
                getConnectionsManager().sendRequest(jeeVar, new ub5(this, obj, jeeVar, (byte) 21));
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
        bm6 bm6Var = this.Y4;
        if (bm6Var == null) {
            return;
        }
        sod sodVar = (sod) bm6Var.f(j);
        long j3 = 0;
        if (sodVar == null) {
            if (j == 0) {
                return;
            }
            bm6 bm6Var2 = this.Y4;
            sod sodVar2 = new sod();
            bm6Var2.k(j, sodVar2);
            sodVar = sodVar2;
        }
        Collections.sort(sodVar.tags, new ic6(this, (byte) 25));
        int i3 = 0;
        long j4 = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 1;
            if (i4 >= sodVar.tags.size()) {
                sodVar.hash = j4;
                M4(j, sodVar);
                getNotificationCenter().k(ws7.n3, Long.valueOf(j));
                return;
            }
            dtc dtcVar = sodVar.tags.get(i4);
            if (dtcVar.count <= 0) {
                j2 = j3;
                i = i4;
            } else {
                qqc qqcVar = dtcVar.reaction;
                j2 = j3;
                if (qqcVar instanceof vqc) {
                    String substring = Utilities.a(((vqc) qqcVar).emoticon).substring(i3, 16);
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
                            j4 = cw6.s(j4, j5);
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
                    if (qqcVar instanceof uqc) {
                        j4 = cw6.s(j4, ((uqc) qqcVar).document_id);
                    }
                }
                if (j == j2 && (dtcVar.flags & 1) != 0 && (str = dtcVar.title) != null) {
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
                    j4 = cw6.s(j4, j6);
                }
                j4 = cw6.s(j4, dtcVar.count);
            }
            i4 = i + 1;
            j3 = j2;
            i3 = 0;
        }
    }

    public final void K(boolean z) {
        a01 a01Var;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((a01Var = this.K3) == null || a01Var.k() || z)) {
                this.Z4 = true;
                w6e w6eVar = new w6e();
                a01 a01Var2 = this.K3;
                w6eVar.hash = a01Var2 != null ? a01Var2.c : 0;
                if (a01Var2 != null && a01Var2.k()) {
                    w6eVar.hash = 0;
                }
                getConnectionsManager().sendRequest(w6eVar, new ja7(this, (byte) 22));
            }
            if (this.a5) {
                return;
            }
            a01 a01Var3 = this.L3;
            if (a01Var3 == null || a01Var3.k() || z) {
                this.a5 = true;
                x6e x6eVar = new x6e();
                a01 a01Var4 = this.L3;
                x6eVar.hash = a01Var4 != null ? a01Var4.c : 0;
                if (a01Var4 != null && a01Var4.k()) {
                    x6eVar.hash = 0;
                }
                getConnectionsManager().sendRequest(x6eVar, new ja7(this, (byte) 23));
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final ag7 K1() {
        ag7 ag7Var = this.r5;
        if (ag7Var != null) {
            return ag7Var;
        }
        ag7 ag7Var2 = new ag7(this.currentAccount);
        this.r5 = ag7Var2;
        return ag7Var2;
    }

    public final boolean K2(long j, boolean z) {
        qub qubVar = this.v2;
        if (qubVar == null || qubVar.id != j) {
            return false;
        }
        return !z || this.w2;
    }

    public final void K3(mf7 mf7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == mf7Var) {
                m5(null);
                getNotificationCenter().k(ws7.r, Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K4(long j, nnc nncVar) {
        if (nncVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (nncVar.business_bot_id != 0) {
            edit.putLong(zo6.n(j, "dialog_botid"), nncVar.business_bot_id);
            edit.putString("dialog_boturl" + j, nncVar.business_bot_manage_url);
            edit.putInt("dialog_botflags" + j, (nncVar.business_bot_paused ? 1 : 0) + (nncVar.business_bot_can_reply ? 2 : 0));
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(zo6.n(j, "dialog_bar_paying_"), nncVar.charge_paid_message_stars);
        Object[] objArr = nncVar.spam && j > 0 && !v2(j);
        boolean i4 = i4(edit, j, nncVar.spam);
        int i = ws7.S0;
        int i2 = ws7.r;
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
        boolean z = nncVar.flags == 0;
        if (n21.a) {
            StringBuilder o = qp8.o(j, "peer settings loaded for ", " add = ");
            o.append(nncVar.add_contact);
            o.append(" block = ");
            o.append(nncVar.block_contact);
            o.append(" spam = ");
            o.append(nncVar.report_spam);
            o.append(" share = ");
            o.append(nncVar.share_contact);
            o.append(" geo = ");
            o.append(nncVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(nncVar.geo_distance);
            o.append(" invite = ");
            o.append(nncVar.invite_members);
            qe4.b(o.toString());
        }
        edit.putInt(zo6.n(j, "dialog_bar_vis3"), z ? 1 : 2);
        edit.putBoolean("dialog_bar_share" + j, nncVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, nncVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, nncVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, nncVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, nncVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, nncVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, nncVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, nncVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, nncVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, nncVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, nncVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((nncVar.flags & 64) != 0) {
                edit.putInt(zo6.n(j, "dialog_bar_distance"), nncVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            nncVar.business_bot_id = 1271266957L;
            nncVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, nncVar);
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
            this.t2 = getConnectionsManager().sendRequest(new ewd((byte) 27), new xi((Object) this, i, (Object) string, (Object) string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                pm.h3(new je7(this, (byte) 15));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(final long j, final int i, long j2, c0c c0cVar) {
        int i2;
        int i3;
        c0c c0cVar2;
        NativeByteBuffer nativeByteBuffer;
        final long j3 = j2;
        if (hoa.n(this.currentAccount).a || ((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue()) {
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
                    pm.h3(new ce7(this, j, b2));
                    return;
                }
            }
            if (i4 == 0) {
                pm.h3(new ce7(this, j, (byte) 4));
                return;
            } else {
                i2 = 100;
                i3 = i4;
            }
        } else if (longSparseIntArray.get(j) != 0) {
            pm.h3(new ce7(this, j, b));
            return;
        } else {
            i3 = 1;
            i2 = 1;
        }
        if (c0cVar == null) {
            iqb O0 = O0(Long.valueOf(j));
            if (O0 == null && (O0 = getMessagesStorage().S(j)) != null) {
                f4(true, O0);
            }
            c0cVar2 = k1(O0);
        } else {
            c0cVar2 = c0cVar;
        }
        if (c0cVar2.access_hash == 0) {
            if (j3 != 0) {
                getMessagesStorage().w1(j3);
            }
            pm.h3(new ce7(this, j, (byte) 5));
            return;
        }
        if (j3 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(c0cVar2.getObjectSize() + 16);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(25);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                c0cVar2.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                qe4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                this.V0.k(j, Boolean.TRUE);
                cne cneVar = new cne();
                cneVar.channel = c0cVar2;
                cneVar.filter = new bqb();
                cneVar.pts = i3;
                cneVar.limit = i2;
                cneVar.force = i != 3;
                if (n21.a) {
                }
                getConnectionsManager().sendRequest(cneVar, new RequestDelegate() { // from class: af7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        iqb iqbVar;
                        gg7 gg7Var = gg7.this;
                        long j4 = j;
                        long j5 = j3;
                        if (tLObject == null) {
                            if (jxbVar != null) {
                                pm.h3(new wb7(gg7Var, jxbVar, j4, (byte) 0));
                                gg7Var.V0.e(j4);
                                if (j5 != 0) {
                                    gg7Var.getMessagesStorage().w1(j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        qtd qtdVar = (qtd) tLObject;
                        bm6 bm6Var = new bm6();
                        int i5 = 0;
                        for (int i6 = 0; i6 < qtdVar.users.size(); i6++) {
                            s8d s8dVar = qtdVar.users.get(i6);
                            bm6Var.k(s8dVar.id, s8dVar);
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= qtdVar.chats.size()) {
                                iqbVar = null;
                                break;
                            }
                            iqbVar = qtdVar.chats.get(i7);
                            if (iqbVar.id == j4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        iqb iqbVar2 = iqbVar;
                        ArrayList arrayList = new ArrayList();
                        if (!qtdVar.other_updates.isEmpty()) {
                            while (i5 < qtdVar.other_updates.size()) {
                                a2d a2dVar = qtdVar.other_updates.get(i5);
                                if (a2dVar instanceof v4d) {
                                    arrayList.add((v4d) a2dVar);
                                    qtdVar.other_updates.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                        }
                        gg7Var.getMessagesStorage().s1(qtdVar.users, qtdVar.chats, true, true);
                        pm.h3(new a27(gg7Var, qtdVar, (byte) 13));
                        gg7Var.getMessagesStorage().a.b(new eb7(gg7Var, arrayList, j4, qtdVar, iqbVar2, bm6Var, i, j5));
                    }
                });
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        }
        this.V0.k(j, Boolean.TRUE);
        cne cneVar2 = new cne();
        cneVar2.channel = c0cVar2;
        cneVar2.filter = new bqb();
        cneVar2.pts = i3;
        cneVar2.limit = i2;
        cneVar2.force = i != 3;
        if (n21.a) {
            qe4.b("start getChannelDifference with pts = " + i3 + " channelId = " + j);
        }
        getConnectionsManager().sendRequest(cneVar2, new RequestDelegate() { // from class: af7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                iqb iqbVar;
                gg7 gg7Var = gg7.this;
                long j4 = j;
                long j5 = j3;
                if (tLObject == null) {
                    if (jxbVar != null) {
                        pm.h3(new wb7(gg7Var, jxbVar, j4, (byte) 0));
                        gg7Var.V0.e(j4);
                        if (j5 != 0) {
                            gg7Var.getMessagesStorage().w1(j5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                qtd qtdVar = (qtd) tLObject;
                bm6 bm6Var = new bm6();
                int i5 = 0;
                for (int i6 = 0; i6 < qtdVar.users.size(); i6++) {
                    s8d s8dVar = qtdVar.users.get(i6);
                    bm6Var.k(s8dVar.id, s8dVar);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= qtdVar.chats.size()) {
                        iqbVar = null;
                        break;
                    }
                    iqbVar = qtdVar.chats.get(i7);
                    if (iqbVar.id == j4) {
                        break;
                    } else {
                        i7++;
                    }
                }
                iqb iqbVar2 = iqbVar;
                ArrayList arrayList = new ArrayList();
                if (!qtdVar.other_updates.isEmpty()) {
                    while (i5 < qtdVar.other_updates.size()) {
                        a2d a2dVar = qtdVar.other_updates.get(i5);
                        if (a2dVar instanceof v4d) {
                            arrayList.add((v4d) a2dVar);
                            qtdVar.other_updates.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                }
                gg7Var.getMessagesStorage().s1(qtdVar.users, qtdVar.chats, true, true);
                pm.h3(new a27(gg7Var, qtdVar, (byte) 13));
                gg7Var.getMessagesStorage().a.b(new eb7(gg7Var, arrayList, j4, qtdVar, iqbVar2, bm6Var, i, j5));
            }
        });
    }

    public final sod L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            bm6 bm6Var = this.Y4;
            if (bm6Var == null) {
                return null;
            }
            return (sod) bm6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new ce7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        return bool != null && bool.booleanValue() == z;
    }

    public final void L3(e eVar, s8d s8dVar, String str, int i, t11 t11Var, boolean z, boolean z2) {
        if (s8dVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (t11Var != null) {
            t11Var.b = new an1(zArr, (byte) 5);
            t11Var.d();
        }
        qlb[] qlbVarArr = {r1};
        cc7 cc7Var = new cc7(this, eVar, t11Var, zArr, s8dVar, str, z, z2, qlbVarArr);
        cw6 mediaDataController = getMediaDataController();
        long j = s8dVar.id;
        qlb qlbVar = (qlb) mediaDataController.B1.get(j + "_" + j);
        if (s8dVar.bot_has_main_app) {
            cc7Var.run();
        } else {
            if (qlbVar != null) {
                cc7Var.run();
                return;
            }
            cw6 mediaDataController2 = getMediaDataController();
            long j2 = s8dVar.id;
            mediaDataController2.K0(j2, j2, false, i, new dc7(this, zArr, qlbVarArr, s8dVar, i, cc7Var));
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
            String str2 = arrayList.get(i) instanceof a9c ? ((a9c) arrayList.get(i)).value : null;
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
                    case ws7.S /* 30 */:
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

    public final boolean L5(long j, p99 p99Var, boolean z) {
        if (this.Y4 == null) {
            return false;
        }
        int i = 0;
        boolean z2 = false;
        while (i < 2) {
            long j2 = i == 0 ? 0L : j;
            if (i != 1 || j2 != 0) {
                sod sodVar = (sod) this.Y4.f(j2);
                if (sodVar == null) {
                    if (j2 != 0) {
                        bm6 bm6Var = this.Y4;
                        sodVar = new sod();
                        bm6Var.k(j2, sodVar);
                    }
                }
                int i2 = 0;
                boolean z3 = false;
                while (i2 < sodVar.tags.size()) {
                    dtc dtcVar = sodVar.tags.get(i2);
                    if (p99Var.f(dtcVar.reaction)) {
                        int i3 = dtcVar.count;
                        int max = Math.max(0, (z ? 1 : -1) + i3);
                        dtcVar.count = max;
                        if (max <= 0) {
                            sodVar.tags.remove(i2);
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
                    dtc dtcVar2 = new dtc();
                    dtcVar2.reaction = p99Var.g();
                    dtcVar2.count = 1;
                    sodVar.tags.add(dtcVar2);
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

    public final void M0(iqb iqbVar, s8d s8dVar, yjf yjfVar) {
        if (iqbVar == null) {
            yjfVar.a(null);
            return;
        }
        v2e v2eVar = new v2e();
        v2eVar.channel = j1(iqbVar.id);
        v2eVar.participant = q1(s8dVar);
        getConnectionsManager().sendRequest(v2eVar, new th1(yjfVar, (byte) 1));
    }

    public final void M1() {
        L1(0L, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (n21.a() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M2(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                rrc rrcVar = (rrc) arrayList.get(i);
                Set set = this.Q3;
                if (set == null || !set.contains(rrcVar.reason)) {
                    if (!"all".equals(rrcVar.platform)) {
                        if ("android".equals(rrcVar.platform) || "android-ios".equals(rrcVar.platform) || "ios-android".equals(rrcVar.platform)) {
                            a.t();
                        }
                        if (!"android-all".equals(rrcVar.platform)) {
                            continue;
                        }
                    }
                    if ("sensitive".equals(rrcVar.reason)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M3(String str, final e eVar, final int i, final t11 t11Var) {
        iqb iqbVar;
        s8d s8dVar;
        if (str == null || eVar == null) {
            return;
        }
        TLObject g2 = g2(str);
        if (g2 instanceof s8d) {
            s8dVar = (s8d) g2;
            if (!s8dVar.min) {
                iqbVar = null;
            }
            s8dVar = null;
            iqbVar = null;
        } else {
            if (g2 instanceof iqb) {
                iqb iqbVar2 = (iqb) g2;
                if (!iqbVar2.min) {
                    iqbVar = iqbVar2;
                    s8dVar = null;
                }
            }
            s8dVar = null;
            iqbVar = null;
        }
        if (s8dVar != null) {
            N3(s8dVar, null, eVar, i);
            return;
        }
        if (iqbVar != null) {
            N3(null, iqbVar, eVar, 1);
            return;
        }
        if (eVar.getParentActivity() != null) {
            final bf[] bfVarArr = {new bf(3, null, eVar.getParentActivity())};
            final boolean[] zArr = {false};
            getMessagesController().e2().A(str, null, new yjf() { // from class: nc7
                @Override // yjf
                public final void a(Object obj) {
                    Long l = (Long) obj;
                    t11 t11Var2 = t11Var;
                    bf[] bfVarArr2 = bfVarArr;
                    try {
                        if (t11Var2 != null) {
                            t11Var2.b();
                        } else {
                            bfVarArr2[0].dismiss();
                        }
                    } catch (Exception unused) {
                    }
                    bfVarArr2[0] = null;
                    e eVar2 = eVar;
                    eVar2.setVisibleDialog(null);
                    if (zArr[0]) {
                        return;
                    }
                    if (l != null) {
                        long longValue = l.longValue();
                        gg7 gg7Var = gg7.this;
                        if (longValue < 0) {
                            gg7Var.N3(null, gg7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                            return;
                        } else {
                            gg7Var.N3(gg7Var.b2(l), null, eVar2, i);
                            return;
                        }
                    }
                    if (eVar2.getParentActivity() != null) {
                        try {
                            if (eVar2 instanceof wu1) {
                                ((wu1) eVar2).gc();
                            }
                            j41.b0(eVar2).t(rf6.M0(2131747670, null), null).j();
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                }
            });
            if (t11Var == null) {
                pm.i3(new dk6(bfVarArr, zArr, eVar, (byte) 27), 500L);
            } else {
                t11Var.b = new an1(zArr, (byte) 6);
                t11Var.d();
            }
        }
    }

    public final void M4(long j, sod sodVar) {
        getMessagesStorage().a.b(new ag6((Object) this, j, (Object) sodVar, (byte) 8));
    }

    public final void M5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        int i4;
        long j3;
        bm6 bm6Var;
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
            yf7 yf7Var = (yf7) arrayList2.get(i6);
            if (yf7Var.f <= elapsedRealtime) {
                P(yf7Var);
                arrayList2.remove(i6);
                this.O1.l(yf7Var.a);
                i6--;
                size--;
            }
            i6++;
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            yf7 yf7Var2 = (yf7) arrayList.get(i7);
            if (yf7Var2.f <= elapsedRealtime) {
                P(yf7Var2);
                arrayList.remove(i7);
                this.Q1.remove(yf7Var2.a + "_" + yf7Var2.b);
                i7 += -1;
                size2 += -1;
            }
            i7++;
        }
        hoa n = hoa.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            joa joaVar = n.R;
            if (!joaVar.b || !joaVar.c.isEmpty()) {
                joaVar.l();
            }
            if (n.x) {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                hfd hfdVar = n.c;
                if (n.r() && n.e() && (i5 = hfdVar.next_check) != 0 && (hfdVar.flags & 256) != 0 && currentTime >= i5 && n.r != i5) {
                    n.r = i5;
                    n.D();
                    n.d("daily", true);
                }
            } else {
                n.x = true;
                pm.h3(new doa(b));
                n.v("launch: " + w4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + hoa.g(n.c));
                if (n.r()) {
                    n.d("launch", n.a || n.p());
                } else {
                    hfd hfdVar2 = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (hfdVar2 != null && (hfdVar2.required || hfdVar2.restricted || hfdVar2.limited))) {
                        n.u(null);
                    }
                }
            }
        }
        if (n.a) {
            return;
        }
        byte b2 = 11;
        byte b3 = 2;
        long j4 = 1000;
        long j5 = 0;
        if (getUserConfig().o()) {
            if (this.f4 || getConnectionsManager().getPauseTime() != 0 || !a.w || a.I) {
                if (this.J2 != 2 && !this.K2 && Math.abs(System.currentTimeMillis() - getConnectionsManager().getPauseTime()) >= 2000) {
                    this.J2 = (byte) 2;
                    if (this.I2 != 0) {
                        getConnectionsManager().cancelRequest(this.I2, true);
                    }
                    izd izdVar = new izd();
                    izdVar.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(izdVar, new ja7(this, (byte) 12));
                }
            } else if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                this.J2 = (byte) 1;
                if (this.I2 != 0) {
                    getConnectionsManager().cancelRequest(this.I2, true);
                }
                izd izdVar2 = new izd();
                izdVar2.offline = false;
                this.I2 = getConnectionsManager().sendRequest(izdVar2, new ja7(this, b2));
            }
            if (this.S0.m() != 0) {
                for (int i8 = 0; i8 < this.S0.m(); i8++) {
                    long j6 = this.S0.j(i8);
                    if (Math.abs(currentTimeMillis - this.T0.valueAt(i8)) >= 1500) {
                        if (n21.a) {
                            qe4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        U3(0, j6);
                    }
                }
            }
            for (int i9 = 0; i9 < 3; i9++) {
                if (a2(i9) != 0 && Math.abs(currentTimeMillis - a2(i9)) >= 1500) {
                    if (n21.a) {
                        qe4.b(i9 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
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
                    bm6Var = this.F0;
                    if (i10 >= m) {
                        break;
                    }
                    long j7 = bm6Var.j(i10);
                    bbe bbeVar = new bbe();
                    bbeVar.id = new ArrayList<>();
                    bbeVar.peer = n1(j7);
                    bbeVar.id = (ArrayList) this.F0.n(i10);
                    bbeVar.increment = i10 == 0;
                    getConnectionsManager().sendRequest(bbeVar, new ec7((Object) this, j7, (Object) bbeVar, (byte) 6));
                    i10++;
                    currentTime2 = currentTime2;
                    j4 = j4;
                }
                j = j4;
                i2 = currentTime2;
                bm6Var.b();
            } else {
                j = 1000;
                i2 = currentTime2;
            }
            if (this.H0 > 0) {
                pm.h3(new gb7(this, i2, b3));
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
                pm.h3(new xa7(this, (byte) 21));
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
                        longSparseIntArray.put(keyAt2, (int) (elapsedRealtime2 + 300));
                    } else {
                        longSparseIntArray.delete(keyAt2);
                        i13--;
                    }
                    ebe ebeVar = new ebe();
                    j3 = j5;
                    ebeVar.peer = n1(-keyAt2);
                    getConnectionsManager().sendRequest(ebeVar, new ma7(this, keyAt2, b2));
                } else {
                    j3 = j5;
                }
                i13++;
                j5 = j3;
            }
        }
        long j8 = j5;
        if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
            j2 = currentTimeMillis;
            i3 = 1;
        } else {
            ArrayList arrayList4 = new ArrayList(this.b0.keySet());
            int i14 = 0;
            int i15 = 0;
            while (i14 < arrayList4.size()) {
                Long l = (Long) arrayList4.get(i14);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                if (concurrentHashMap != null) {
                    ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                    int i16 = 0;
                    while (i16 < arrayList5.size()) {
                        Integer num = (Integer) arrayList5.get(i16);
                        ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                        if (arrayList6 != null) {
                            int i17 = 0;
                            while (i17 < arrayList6.size()) {
                                xf7 xf7Var = (xf7) arrayList6.get(i17);
                                int i18 = i;
                                int i19 = i16;
                                long j9 = currentTimeMillis;
                                if (xf7Var.a + (xf7Var.c instanceof avc ? 30000 : 5900) < j9) {
                                    arrayList6.remove(xf7Var);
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
                        i = i20;
                        currentTimeMillis = j10;
                    }
                }
                long j11 = currentTimeMillis;
                int i22 = i;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.b0.remove(l);
                    arrayList4.remove(i14);
                    i14--;
                }
                i14++;
                i = i22;
                currentTimeMillis = j11;
            }
            j2 = currentTimeMillis;
            i3 = i;
            G5();
            if (i15 != 0) {
                pm.h3(new xa7(this, (byte) 22));
            }
        }
        if (ave.o == i3 && Math.abs(j2 - y5) >= 60) {
            pm.h3(this.F2);
            y5 = j2;
        }
        if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
            pm.h3(this.G2);
            z5 = j2;
        }
        if (this.i2 != j8 && getUserConfig().o() && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
            this.i2 = SystemClock.elapsedRealtime();
            PushListenerController.sendRegistrationToServer(oia.e, oia.f);
        }
        getLocationController().t();
        L(false);
        if (this.D2 > getConnectionsManager().getCurrentTime() || this.C2 || !getUserConfig().o()) {
            return;
        }
        this.C2 = true;
        getConnectionsManager().sendRequest(new ewd((byte) 29), new ja7(this, (byte) 2));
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
        getMessagesStorage().a.b(new Runnable() { // from class: oa7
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
                gg7 gg7Var;
                int i;
                final long j3;
                long j4;
                int i2;
                final gg7 gg7Var2;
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
                gg7 gg7Var3 = gg7.this;
                String str5 = str3;
                final long j7 = j;
                String str6 = str4;
                try {
                    if (j6 == 0) {
                        try {
                            SQLiteDatabase sQLiteDatabase = gg7Var3.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            gg7Var = gg7Var3;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id, state FROM " + str5 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7, new Object[0]);
                            i = 0;
                        } catch (SQLiteException e) {
                            e = e;
                            gg7Var = gg7Var3;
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
                        gg7Var = gg7Var3;
                        SQLiteDatabase sQLiteDatabase2 = gg7Var.getMessagesStorage().b;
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
                            SQLiteDatabase sQLiteDatabase3 = gg7Var.getMessagesStorage().b;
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
                        SQLiteDatabase sQLiteDatabase4 = gg7Var.getMessagesStorage().b;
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
                        gg7Var2 = gg7Var;
                        if (i722 != 0) {
                            i2 = i822;
                            mc7 mc7Var = new mc7(gg7Var2, j3, j5, i2, arrayList, (byte) 1);
                            arrayList = arrayList;
                            j4 = j5;
                            pm.h3(mc7Var);
                        }
                    } else if (j6 == 0) {
                        gbe gbeVar = new gbe();
                        z0c z0cVar = new z0c();
                        gg7Var2 = gg7Var;
                        z0cVar.peer = gg7Var2.n1(j7);
                        gbeVar.peers.add(z0cVar);
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(gg7Var2.currentAccount);
                        final byte b = 3;
                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: lc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                switch (b) {
                                    case 0:
                                        if (tLObject != null) {
                                            ynd yndVar = (ynd) tLObject;
                                            pm.h3(new mc7(gg7Var2, j7, yndVar.dialogs.size() != 0 ? yndVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            pm.h3(new ab7(gg7Var2, j7, j6, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            bnd bndVar = (bnd) tLObject;
                                            pm.h3(new mc7(gg7Var2, j7, j6, bndVar.topics.size() != 0 ? bndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            ynd yndVar2 = (ynd) tLObject;
                                            pm.h3(new mc7(gg7Var2, j7, yndVar2.dialogs.size() != 0 ? yndVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            lod lodVar = (lod) tLObject;
                                            pm.h3(new mc7(gg7Var2, j7, j6, lodVar.dialogs.size() != 0 ? lodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            bnd bndVar2 = (bnd) tLObject;
                                            pm.h3(new mc7(gg7Var2, j7, j6, bndVar2.topics.size() != 0 ? bndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        arrayList = arrayList;
                        j5 = j7;
                        j3 = j6;
                        connectionsManager.sendRequest(gbeVar, requestDelegate);
                    } else {
                        gg7Var2 = gg7Var;
                        if (gg7Var2.F2(j7)) {
                            ube ubeVar = new ube();
                            ubeVar.ids.add(gg7Var2.n1(j6));
                            ubeVar.parent_peer = gg7Var2.n1(j7);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(gg7Var2.currentAccount);
                            final byte b2 = 4;
                            RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: lc7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, jxb jxbVar) {
                                    switch (b2) {
                                        case 0:
                                            if (tLObject != null) {
                                                ynd yndVar = (ynd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, yndVar.dialogs.size() != 0 ? yndVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                pm.h3(new ab7(gg7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                bnd bndVar = (bnd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, j6, bndVar.topics.size() != 0 ? bndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                ynd yndVar2 = (ynd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, yndVar2.dialogs.size() != 0 ? yndVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                lod lodVar = (lod) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, j6, lodVar.dialogs.size() != 0 ? lodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                bnd bndVar2 = (bnd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, j6, bndVar2.topics.size() != 0 ? bndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager2.sendRequest(ubeVar, requestDelegate2);
                        } else {
                            oae oaeVar = new oae();
                            oaeVar.topics.add(Integer.valueOf((int) j6));
                            oaeVar.peer = gg7Var2.getMessagesController().n1(j7);
                            ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(gg7Var2.currentAccount);
                            final byte b3 = 5;
                            RequestDelegate requestDelegate3 = new RequestDelegate() { // from class: lc7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, jxb jxbVar) {
                                    switch (b3) {
                                        case 0:
                                            if (tLObject != null) {
                                                ynd yndVar = (ynd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, yndVar.dialogs.size() != 0 ? yndVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                pm.h3(new ab7(gg7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                bnd bndVar = (bnd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, j6, bndVar.topics.size() != 0 ? bndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                ynd yndVar2 = (ynd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, yndVar2.dialogs.size() != 0 ? yndVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                lod lodVar = (lod) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, j6, lodVar.dialogs.size() != 0 ? lodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                bnd bndVar2 = (bnd) tLObject;
                                                pm.h3(new mc7(gg7Var2, j7, j6, bndVar2.topics.size() != 0 ? bndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager3.sendRequest(oaeVar, requestDelegate3);
                        }
                    }
                    j4 = j5;
                    i2 = i822;
                } else {
                    j3 = j6;
                    j4 = j7;
                    i2 = i822;
                    gg7Var2 = gg7Var;
                }
                if (z2) {
                    if (i922 == 0) {
                        if (i722 != 0) {
                            pm.h3(new mc7(gg7Var2, j3, j4, i2, arrayList, (byte) 0));
                            return;
                        }
                        return;
                    }
                    if (j6 == 0) {
                        gbe gbeVar2 = new gbe();
                        z0c z0cVar2 = new z0c();
                        z0cVar2.peer = gg7Var2.n1(j4);
                        gbeVar2.peers.add(z0cVar2);
                        final byte b4 = 0;
                        final gg7 gg7Var4 = gg7Var2;
                        final long j8 = j4;
                        ConnectionsManager.getInstance(gg7Var2.currentAccount).sendRequest(gbeVar2, new RequestDelegate() { // from class: lc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            ynd yndVar = (ynd) tLObject;
                                            pm.h3(new mc7(gg7Var4, j8, yndVar.dialogs.size() != 0 ? yndVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            pm.h3(new ab7(gg7Var4, j8, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            bnd bndVar = (bnd) tLObject;
                                            pm.h3(new mc7(gg7Var4, j8, j3, bndVar.topics.size() != 0 ? bndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            ynd yndVar2 = (ynd) tLObject;
                                            pm.h3(new mc7(gg7Var4, j8, yndVar2.dialogs.size() != 0 ? yndVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            lod lodVar = (lod) tLObject;
                                            pm.h3(new mc7(gg7Var4, j8, j3, lodVar.dialogs.size() != 0 ? lodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            bnd bndVar2 = (bnd) tLObject;
                                            pm.h3(new mc7(gg7Var4, j8, j3, bndVar2.topics.size() != 0 ? bndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final long j9 = j4;
                    if (gg7Var2.F2(j9)) {
                        ube ubeVar2 = new ube();
                        ubeVar2.ids.add(gg7Var2.n1(j3));
                        ubeVar2.parent_peer = gg7Var2.n1(j9);
                        final gg7 gg7Var5 = gg7Var2;
                        final byte b5 = 1;
                        ConnectionsManager.getInstance(gg7Var2.currentAccount).sendRequest(ubeVar2, new RequestDelegate() { // from class: lc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                switch (b5) {
                                    case 0:
                                        if (tLObject != null) {
                                            ynd yndVar = (ynd) tLObject;
                                            pm.h3(new mc7(gg7Var5, j9, yndVar.dialogs.size() != 0 ? yndVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            pm.h3(new ab7(gg7Var5, j9, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            bnd bndVar = (bnd) tLObject;
                                            pm.h3(new mc7(gg7Var5, j9, j3, bndVar.topics.size() != 0 ? bndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            ynd yndVar2 = (ynd) tLObject;
                                            pm.h3(new mc7(gg7Var5, j9, yndVar2.dialogs.size() != 0 ? yndVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            lod lodVar = (lod) tLObject;
                                            pm.h3(new mc7(gg7Var5, j9, j3, lodVar.dialogs.size() != 0 ? lodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            bnd bndVar2 = (bnd) tLObject;
                                            pm.h3(new mc7(gg7Var5, j9, j3, bndVar2.topics.size() != 0 ? bndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    oae oaeVar2 = new oae();
                    oaeVar2.topics.add(Integer.valueOf((int) j3));
                    oaeVar2.peer = gg7Var2.getMessagesController().n1(j9);
                    final gg7 gg7Var6 = gg7Var2;
                    final byte b6 = 2;
                    ConnectionsManager.getInstance(gg7Var2.currentAccount).sendRequest(oaeVar2, new RequestDelegate() { // from class: lc7
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            switch (b6) {
                                case 0:
                                    if (tLObject != null) {
                                        ynd yndVar = (ynd) tLObject;
                                        pm.h3(new mc7(gg7Var6, j9, yndVar.dialogs.size() != 0 ? yndVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 6));
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tLObject != null) {
                                        pm.h3(new ab7(gg7Var6, j9, j3, arrayList));
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (tLObject != null) {
                                        bnd bndVar = (bnd) tLObject;
                                        pm.h3(new mc7(gg7Var6, j9, j3, bndVar.topics.size() != 0 ? bndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (tLObject != null) {
                                        ynd yndVar2 = (ynd) tLObject;
                                        pm.h3(new mc7(gg7Var6, j9, yndVar2.dialogs.size() != 0 ? yndVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 5));
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (tLObject != null) {
                                        lod lodVar = (lod) tLObject;
                                        pm.h3(new mc7(gg7Var6, j9, j3, lodVar.dialogs.size() != 0 ? lodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                        break;
                                    }
                                    break;
                                default:
                                    if (tLObject != null) {
                                        bnd bndVar2 = (bnd) tLObject;
                                        pm.h3(new mc7(gg7Var6, j9, j3, bndVar2.topics.size() != 0 ? bndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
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
    public final hf7 N0(long j) {
        hf7 hf7Var;
        q2e q2eVar;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            hf7Var = (hf7) this.W4.get(Long.valueOf(j));
            if (hf7Var == null || hf7Var.a == p) {
                return hf7Var;
            }
        } else {
            hf7Var = null;
        }
        if (j > 0) {
            i1e i1eVar = new i1e();
            i1eVar.bot = s1(j);
            q2eVar = i1eVar;
        } else {
            q2e q2eVar2 = new q2e();
            if (j != 0) {
                q2eVar2.channel = j1(-j);
            }
            q2eVar = q2eVar2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(q2eVar, new et6(this, p, j, (byte) 1));
        return hf7Var;
    }

    public final String N1(qqc qqcVar) {
        sod sodVar;
        boolean z;
        bm6 bm6Var = this.Y4;
        if (bm6Var == null || (sodVar = (sod) bm6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < sodVar.tags.size(); i++) {
            qqc qqcVar2 = sodVar.tags.get(i).reaction;
            Paint paint = q99.T;
            if (qqcVar instanceof vqc) {
                if (qqcVar2 instanceof vqc) {
                    z = TextUtils.equals(((vqc) qqcVar).emoticon, ((vqc) qqcVar2).emoticon);
                }
                z = false;
            } else {
                if ((qqcVar instanceof uqc) && (qqcVar2 instanceof uqc) && ((uqc) qqcVar).document_id == ((uqc) qqcVar2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return sodVar.tags.get(i).title;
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
    public final void N3(s8d s8dVar, iqb iqbVar, e eVar, int i) {
        String I1;
        boolean z;
        if ((s8dVar == null && iqbVar == null) || eVar == null) {
            return;
        }
        boolean z2 = false;
        if (iqbVar != null) {
            I1 = I1(iqbVar.restriction_reason);
        } else {
            I1 = I1(s8dVar.restriction_reason);
            if (i != 3 && s8dVar.bot) {
                if (LaunchActivity.R().getLastStoryViewer() == null) {
                    i = 1;
                    z = true;
                } else {
                    z = false;
                    i = 1;
                }
                e R = LaunchActivity.R();
                boolean z3 = !(R instanceof jl3) || (R instanceof hn6);
                if (I1 == null) {
                    k5(I1, eVar);
                    return;
                }
                Bundle bundle = new Bundle();
                if (iqbVar != null) {
                    bundle.putLong("chat_id", iqbVar.id);
                } else {
                    bundle.putLong("user_id", s8dVar.id);
                }
                if (i == 0) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                if (i == 2) {
                    if (!gd2.c0(iqbVar)) {
                        eVar.presentFragment(new wu1(bundle), !z3, true);
                        return;
                    } else {
                        HashSet hashSet = l6f.v1;
                        eVar.presentFragment(l6f.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle), !z3, true);
                        return;
                    }
                }
                if (!gd2.c0(iqbVar)) {
                    wu1 wu1Var = new wu1(bundle);
                    if (z && !z3) {
                        z2 = true;
                    }
                    eVar.presentFragment(wu1Var, z2);
                    return;
                }
                HashSet hashSet2 = l6f.v1;
                e N0 = l6f.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle);
                if (z && !z3) {
                    z2 = true;
                }
                eVar.presentFragment(N0, z2);
                return;
            }
        }
        z = false;
        e R2 = LaunchActivity.R();
        if (R2 instanceof jl3) {
        }
        if (I1 == null) {
        }
    }

    public final void N4(zue zueVar, yue yueVar, boolean z, boolean z2) {
        c1d c1dVar = yueVar != null ? yueVar.r : zueVar.J;
        if (c1dVar != null) {
            byd bydVar = new byd();
            t7c t7cVar = new t7c();
            t7cVar.id = c1dVar.id;
            t7cVar.access_hash = c1dVar.access_hash;
            bydVar.theme = t7cVar;
            bydVar.unsave = z2;
            getConnectionsManager().sendRequest(bydVar, new mf1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (z2) {
            return;
        }
        l2(zueVar, yueVar, z);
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
        uv2 contactsController = getContactsController();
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
        Utilities.e.b(new yu2(contactsController, (byte) 4));
        MediaController.x().j();
        vu7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        byte b2 = 2;
        vu7.o0.b(new ju7(notificationsController, b2));
        hba sendMessagesHelper = getSendMessagesHelper();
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
        sendMessagesHelper.K.r();
        t1a secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        ih6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        ih6.s();
        Utilities.d.b(new ah6(locationController, b2));
        cw6 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new uj6(b3));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        pm.h3(new rv6(mediaDataController, b3));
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
            l85.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            q75 q75Var = cVar.o;
            if (q75Var != null) {
                q75Var.b();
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
            v85 v85Var = cVar.t;
            if (v85Var != null) {
                v85Var.h();
                cVar.t = null;
            }
            pm.r(cVar.I);
            pm.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        h85 h85Var = h85.y[i4];
        if (h85Var != null) {
            int i5 = h85Var.a;
            if (h85Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(h85Var.e, true);
                h85Var.e = -1;
            }
            h85Var.b();
            pm.r(h85Var.h);
            pm.r(h85Var.i);
            h85Var.g = -1;
            h85Var.f = null;
            h85Var.r();
            h85Var.m = -1L;
            h85Var.j = 0;
            h85Var.l = false;
            h85Var.b = null;
            h85Var.c = 0L;
            h85Var.d = 0L;
            h85Var.k = 0;
            h85Var.v.clear();
            h85.m(i5).edit().clear().apply();
        }
        h85.m(i4).edit().clear().apply();
        t8b t8bVar = this.j0;
        if (t8bVar != null) {
            t8bVar.p();
        }
        tff tffVar = this.l0;
        if (tffVar != null) {
            tffVar.a();
        }
        Utilities.d.b(new coa(hoa.n(this.currentAccount), b));
        this.s3 = false;
        jl3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        zo6.k(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        mf7[] mf7VarArr = this.Q;
        mf7VarArr[1] = null;
        mf7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new je7(this, (byte) 11));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            bm6[] bm6VarArr = this.e0;
            if (i8 >= bm6VarArr.length) {
                break;
            }
            bm6 bm6Var = bm6VarArr[i8];
            if (bm6Var != null) {
                bm6Var.b();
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
        this.i2 = 0L;
        this.e2 = true;
        this.L2 = null;
        this.O2 = null;
        this.P2 = null;
        this.N2.clear();
        this.W0.b();
        this.I2 = 0;
        this.J2 = (byte) 0;
        Utilities.d.b(new je7(this, (byte) 12));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        pm.h3(new je7(this, (byte) 13));
    }

    public final iqb O0(Long l) {
        return (iqb) this.b.get(l);
    }

    public final khd O1(long j) {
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
                Object obj = l85.g;
            } else {
                synchronized (l85.g) {
                    ArrayList o = l85.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new l85(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && oia.f.length() == 0) {
                uyd uydVar = new uyd();
                uydVar.other_uids = new ArrayList<>();
                uydVar.token = oia.f;
                uydVar.token_type = oia.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    zhf h = zhf.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        uydVar.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(uydVar, new mf1(b));
            }
            ewd ewdVar = new ewd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            hoa n = hoa.n(this.currentAccount);
            Utilities.d.b(new pv6((Object) n, n.R.f(), (Object) new a27(connectionsManager, ewdVar, (byte) 29), (byte) 25));
        } else {
            getConnectionsManager().cleanup(i == 2);
        }
        getUserConfig().b();
        sc4.a(sc4.k.e(this.currentAccount, 0, 0, false));
        i9i.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(ws7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ss7 ss7Var = (ss7) arrayList2.get(i5);
                if (ss7Var instanceof vs7) {
                    ss7Var = (ss7) ((vs7) ss7Var).b.get();
                }
                if (ss7Var != null) {
                    arrayList.add(ss7Var);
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
        if (zhf.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    i7 = -1;
                    break;
                } else if (zhf.h(i7).o()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                zhf.w0 = i7;
                zhf.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(ws7.J2, new Object[0]);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new wh7(messagesStorage, z, b2));
        O();
        uv2 contactsController = getContactsController();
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
                        s8d f = zhf.h(i9).f();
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
    public final void O4(zue zueVar, yue yueVar) {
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
        if (zueVar != null) {
            if (yueVar != 0) {
                File j1 = pm.j1();
                j1.mkdirs();
                Locale locale = Locale.US;
                File file = new File(j1, yueVar.b.k() + "_" + yueVar.a + ".attheme");
                SparseIntArray T0 = ave.T0(null, yueVar.b.d, null);
                SparseIntArray clone = T0.clone();
                yueVar.d(T0, clone);
                if (TextUtils.isEmpty(yueVar.o)) {
                    z = true;
                    i = 0;
                    str3 = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (yueVar.q) {
                        sb.append("motion");
                    }
                    int i2 = clone.get(ave.ye);
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    int i3 = clone.get(ave.ze);
                    if (i3 == 0) {
                        i3 = 0;
                    }
                    int i4 = clone.get(ave.Ae);
                    if (i4 == 0) {
                        i4 = 0;
                    }
                    int i5 = clone.get(ave.Be);
                    if (i5 == 0) {
                        i5 = 0;
                    }
                    int i6 = clone.get(ave.Ce);
                    if (i6 == 0) {
                        i6 = 45;
                    }
                    i = 0;
                    String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i2 >> 16)) & 255), Integer.valueOf(((byte) (i2 >> 8)) & 255), Byte.valueOf((byte) (i2 & ws7.d4))).toLowerCase();
                    if (i3 != 0) {
                        c = 2;
                        z = true;
                        str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i3 >> 16)) & 255), Integer.valueOf(((byte) (i3 >> 8)) & 255), Byte.valueOf((byte) (i3 & ws7.d4))).toLowerCase();
                    } else {
                        z = true;
                        c = 2;
                        str4 = null;
                    }
                    if (i4 != 0) {
                        Integer valueOf = Integer.valueOf(((byte) (i4 >> 16)) & 255);
                        Integer valueOf2 = Integer.valueOf(((byte) (i4 >> 8)) & 255);
                        Byte valueOf3 = Byte.valueOf((byte) (i4 & ws7.d4));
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
                        Byte valueOf6 = Byte.valueOf((byte) (i5 & ws7.d4));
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
                            lowerCase = of4.s(lowerCase, "-", str4) + "&rotation=" + i6;
                        } else if (str6 != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(lowerCase);
                            sb2.append("~");
                            sb2.append(str4);
                            sb2.append("~");
                            sb2.append(str5);
                            lowerCase = c50.k(sb2, "~", str6);
                        } else {
                            lowerCase = lowerCase + "~" + str4 + "~" + str5;
                        }
                    }
                    str3 = "https://attheme.org?slug=" + yueVar.o + "&intensity=" + ((int) (yueVar.p * 100.0f)) + "&bg_color=" + lowerCase;
                    if (sb.length() > 0) {
                        StringBuilder l = c50.l(str3, "&mode=");
                        l.append(sb.toString());
                        str3 = l.toString();
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                for (int i7 = i; i7 < clone.size(); i7++) {
                    int keyAt = clone.keyAt(i7);
                    int valueAt = clone.valueAt(i7);
                    if (str3 == null || (ave.ye != keyAt && ave.ze != keyAt && ave.Ae != keyAt && ave.Be != keyAt)) {
                        os2.w(sb3, keyAt, "=", valueAt, "\n");
                    }
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        try {
                            fileOutputStream2.write(pm.k1(sb3.toString()));
                            if (!TextUtils.isEmpty(str3)) {
                                try {
                                    fileOutputStream2.write(pm.k1("WLS=" + str3 + "\n"));
                                } catch (Exception e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    z2 = z;
                                    try {
                                        qe4.g(e, z2);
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
                                qe4.g(e2, z);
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
                                qe4.g(e3, true);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        z2 = true;
                        qe4.g(e, z2);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e5) {
                                qe4.g(e5, z2);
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
                str = zueVar.b;
            }
            str2 = str;
            if (str2 == null || this.N2.containsKey(str2)) {
                return;
            }
            this.N2.put(str2, yueVar != 0 ? yueVar : zueVar);
            Utilities.e.b(new h17(this, str2, yueVar, zueVar, (byte) 9));
        }
    }

    public final void O5(boolean z, boolean z2) {
        rfd rfdVar = this.w5;
        if (rfdVar != null) {
            rfdVar.open_external_browser = z;
            rfdVar.display_close_button = z2;
            j5(rfdVar);
        }
        lzd lzdVar = new lzd();
        lzdVar.open_external_browser = z;
        lzdVar.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(lzdVar, new mc((byte) 0), new mb7(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(yf7 yf7Var) {
        ede edeVar;
        byte b = 2;
        if (yf7Var.b != 0 && yf7Var.c == 0) {
            bde bdeVar = new bde();
            bdeVar.msg_id = (int) yf7Var.b;
            bdeVar.peer = n1(yf7Var.a);
            bdeVar.read_max_id = yf7Var.d;
            getConnectionsManager().sendRequest(bdeVar, new mf1(b));
            return;
        }
        boolean B = nth.B(yf7Var.a);
        long j = yf7Var.a;
        byte b2 = 1;
        if (B) {
            TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
            byte[] bArr = c1.auth_key;
            if (bArr == null || bArr.length <= 1 || !(c1 instanceof TLRPC.TL_encryptedChat)) {
                return;
            }
            cde cdeVar = new cde();
            e1c e1cVar = new e1c();
            cdeVar.peer = e1cVar;
            e1cVar.chat_id = c1.id;
            e1cVar.access_hash = c1.access_hash;
            cdeVar.max_date = yf7Var.e;
            getConnectionsManager().sendRequest(cdeVar, new mf1(b));
            return;
        }
        h4c n1 = n1(j);
        if (yf7Var.c != 0) {
            jde jdeVar = new jde();
            jdeVar.parent_peer = n1(yf7Var.a);
            jdeVar.peer = n1(yf7Var.c);
            jdeVar.max_id = yf7Var.d;
            edeVar = jdeVar;
        } else if (n1 instanceof j4c) {
            b3e b3eVar = new b3e();
            b3eVar.channel = j1(-yf7Var.a);
            b3eVar.max_id = yf7Var.d;
            edeVar = b3eVar;
        } else {
            ede edeVar2 = new ede();
            edeVar2.peer = n1;
            edeVar2.max_id = yf7Var.d;
            edeVar = edeVar2;
        }
        getConnectionsManager().sendRequest(edeVar, new ja7(this, b2));
    }

    public final lqb P0(long j) {
        return (lqb) this.h1.f(j);
    }

    public final khd P1(long j, boolean z) {
        iqb O0;
        bm6 bm6Var = z ? this.A1 : this.z1;
        cg7 cg7Var = (cg7) bm6Var.f(j);
        if (cg7Var != null) {
            return cg7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !gd2.k(O0))) {
            return null;
        }
        cg7 cg7Var2 = new cg7();
        bm6Var.k(j, cg7Var2);
        x2e x2eVar = new x2e();
        x2eVar.peer = n1(j);
        x2eVar.for_live_stories = z;
        getConnectionsManager().sendRequest(x2eVar, new yt0(this, bm6Var, j, cg7Var2, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        return sharedPreferences.getInt(str, 0) == 2 && (zo6.y("dialog_bar_report", j, sharedPreferences, false) || zo6.y("dialog_bar_block", j, sharedPreferences, false));
    }

    public final boolean P3(long j, boolean z, h4c h4cVar, long j2) {
        NativeByteBuffer nativeByteBuffer;
        long B;
        qub qubVar = (qub) this.W.f(j);
        if (qubVar != null) {
            if (qubVar.pinned == z) {
                return true;
            }
            int i = qubVar.folder_id;
            ArrayList Y0 = Y0(i);
            qubVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    qub qubVar2 = (qub) Y0.get(i3);
                    if (!(qubVar2 instanceof gvb)) {
                        if (!qubVar2.pinned) {
                            if (qubVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(qubVar2.pinnedNum, i2);
                        }
                    }
                }
                qubVar.pinnedNum = i2 + 1;
            } else {
                qubVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            m5(null);
            if (!z && !Y0.isEmpty() && c50.g(1, Y0) == qubVar && !this.Z1.get(i)) {
                of4.w(1, Y0);
            }
            getNotificationCenter().k(ws7.r, new Object[0]);
            if (!nth.B(j) && j2 != -1) {
                rfe rfeVar = new rfe();
                rfeVar.pinned = z;
                h4c n1 = h4cVar == null ? n1(j) : h4cVar;
                if (!(n1 instanceof p4c)) {
                    z0c z0cVar = new z0c();
                    z0cVar.peer = n1;
                    rfeVar.peer = z0cVar;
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
                            qe4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(rfeVar, new ma7(this, B, (byte) 10));
                            wi7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new xg7(messagesStorage, qubVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(rfeVar, new ma7(this, B, (byte) 10));
                }
            }
            wi7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new xg7(messagesStorage2, qubVar.pinnedNum, j, (byte) 3));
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

    public final void Q(Activity activity, iqb iqbVar, e eVar, ni7 ni7Var) {
        z1e z1eVar = new z1e();
        z1eVar.channel = k1(iqbVar);
        bf bfVar = activity != null ? new bf(3, null, activity) : null;
        int sendRequest = getConnectionsManager().sendRequest(z1eVar, new bp0((Object) this, (Object) activity, (Object) bfVar, (Object) ni7Var, (Object) eVar, (Object) z1eVar, (byte) 3));
        if (bfVar != null) {
            bfVar.setOnCancelListener(new ad7(this, sendRequest, (byte) 1));
            try {
                bfVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        lqb P0 = w1(this.currentAccount).P0(-j);
        return (P0 == null || (!(P0 instanceof lrb) ? (P0.flags2 & TLObject.FLAG_13) != 0 : (P0.flags & TLObject.FLAG_20) != 0)) ? this.r4.B3.f() : P0.reactions_limit;
    }

    public final long Q1(long j) {
        if (j > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            t8d c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return nth.j(R2(b2.id));
            }
        } else if (j < 0) {
            long j2 = -j;
            iqb O0 = O0(Long.valueOf(j2));
            if (gd2.N(O0)) {
                return 0L;
            }
            if (gd2.p0(O0) && gd2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            lqb P0 = P0(j2);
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
        if (j != 0 && !nth.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && zo6.y("dialog_bar_report", j, sharedPreferences, false) && !zo6.y("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void Q3(iqb iqbVar, s8d s8dVar, int i, boolean z, boolean z2, boolean z3) {
        if (iqbVar == null && s8dVar == null) {
            return;
        }
        gge ggeVar = new gge();
        ggeVar.peer = n1(iqbVar != null ? -iqbVar.id : s8dVar.id);
        ggeVar.id = i;
        ggeVar.unpin = z;
        ggeVar.silent = !z3;
        ggeVar.pm_oneside = z2;
        getConnectionsManager().sendRequest(ggeVar, new ee7(this, i, iqbVar, s8dVar, z));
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
    public final void Q4(File file, vue vueVar, boolean z, long j) {
        cyd cydVar;
        NativeByteBuffer nativeByteBuffer;
        ibd mbdVar;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        NativeByteBuffer nativeByteBuffer2 = null;
        if (this.O2 != null) {
            File e = k4g.e(vueVar.b);
            if (file != null && (file.getAbsolutePath().equals(this.O2) || file.equals(e))) {
                this.P2 = vueVar;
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
            this.P2 = vueVar;
            getFileLoader().k0(false, 16777216, this.O2, true);
        } else if (!"d".equals(vueVar.c) && !"c".equals(vueVar.c) && vueVar.l > 0 && !"t".equals(vueVar.c)) {
            d8c v1 = v1(vueVar);
            kbd h2 = h2(vueVar);
            if (z) {
                hxd hxdVar = new hxd();
                hxdVar.wallpaper = v1;
                hxdVar.settings = h2;
                cydVar = hxdVar;
            } else {
                cyd cydVar2 = new cyd();
                cydVar2.wallpaper = v1;
                cydVar2.settings = h2;
                cydVar = cydVar2;
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(1024);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    nativeByteBuffer.writeInt32(21);
                    nativeByteBuffer.writeBool(vueVar.i);
                    nativeByteBuffer.writeBool(vueVar.j);
                    nativeByteBuffer.writeInt32(vueVar.d);
                    nativeByteBuffer.writeInt32(vueVar.e);
                    nativeByteBuffer.writeInt32(vueVar.h);
                    nativeByteBuffer.writeDouble(vueVar.k);
                    nativeByteBuffer.writeBool(z);
                    nativeByteBuffer.writeString(vueVar.c);
                    nativeByteBuffer.writeString(vueVar.b);
                    nativeByteBuffer.limit(nativeByteBuffer.position());
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer2 = nativeByteBuffer;
                    qe4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(cydVar, new ma7(this, j, b));
                    if ("c".equals(vueVar.c)) {
                    }
                    if ("c".equals(vueVar.c)) {
                    }
                    j2 = vueVar.l;
                    if (j2 != 0) {
                    }
                    mbdVar.dark = vk7.j(vueVar.d, vueVar.e, vueVar.f, vueVar.g);
                    mbdVar.flags |= 4;
                    jbd kbdVar = new kbd();
                    mbdVar.settings = kbdVar;
                    kbdVar.blur = vueVar.i;
                    kbdVar.motion = vueVar.j;
                    i = vueVar.d;
                    if (i != 0) {
                    }
                    i2 = vueVar.e;
                    if (i2 != 0) {
                    }
                    i3 = vueVar.f;
                    if (i3 != 0) {
                    }
                    i4 = vueVar.g;
                    if (i4 != 0) {
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mbdVar);
                    getMessagesStorage().v1(-3, arrayList);
                    getMessagesStorage().q0();
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(cydVar, new ma7(this, j, b));
        }
        if (!("c".equals(vueVar.c) && vueVar.f == 0) && vueVar.l <= 0) {
            if ("c".equals(vueVar.c)) {
                mbdVar = new mbd();
                mbdVar.slug = vueVar.c;
                mbdVar.document = new TLRPC.TL_documentEmpty();
            } else {
                mbdVar = new nbd();
            }
            j2 = vueVar.l;
            if (j2 != 0) {
                long nextLong = Utilities.b.nextLong();
                mbdVar.id = nextLong;
                if (nextLong > 0) {
                    mbdVar.id = -nextLong;
                }
            } else {
                mbdVar.id = j2;
            }
            mbdVar.dark = vk7.j(vueVar.d, vueVar.e, vueVar.f, vueVar.g);
            mbdVar.flags |= 4;
            jbd kbdVar2 = new kbd();
            mbdVar.settings = kbdVar2;
            kbdVar2.blur = vueVar.i;
            kbdVar2.motion = vueVar.j;
            i = vueVar.d;
            if (i != 0) {
                kbdVar2.background_color = i;
                int i5 = kbdVar2.flags;
                kbdVar2.intensity = (int) (vueVar.k * 100.0f);
                kbdVar2.flags = i5 | 9;
            }
            i2 = vueVar.e;
            if (i2 != 0) {
                kbdVar2.second_background_color = i2;
                kbdVar2.rotation = pm.u1(vueVar.h, true);
                kbdVar2 = mbdVar.settings;
                kbdVar2.flags |= 16;
            }
            i3 = vueVar.f;
            if (i3 != 0) {
                kbdVar2.third_background_color = i3;
                kbdVar2.flags |= 32;
            }
            i4 = vueVar.g;
            if (i4 != 0) {
                kbdVar2.fourth_background_color = i4;
                kbdVar2.flags |= 64;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(mbdVar);
            getMessagesStorage().v1(-3, arrayList2);
            getMessagesStorage().q0();
        }
    }

    public final void R(Context context, long j, e eVar, qi7 qi7Var, sa2 sa2Var) {
        yce yceVar = new yce();
        yceVar.chat_id = j;
        bf bfVar = context != null ? new bf(3, null, context) : null;
        int sendRequest = getConnectionsManager().sendRequest(yceVar, new zc7(this, context, bfVar, qi7Var, j, sa2Var, eVar, yceVar));
        if (bfVar != null) {
            bfVar.setOnCancelListener(new ad7(this, sendRequest, (byte) 0));
            try {
                bfVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final kf7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        kf7 kf7Var = (kf7) longSparseArray.get(j);
        if (kf7Var != null) {
            return kf7Var;
        }
        kf7 kf7Var2 = new kf7(this.currentAccount, j);
        longSparseArray.put(j, kf7Var2);
        return kf7Var2;
    }

    public final dg7 R1(long j) {
        bm6 bm6Var = this.y1;
        dg7 dg7Var = (dg7) bm6Var.f(j);
        if (dg7Var != null && (dg7Var.d || Math.abs(SystemClock.elapsedRealtime() - dg7Var.c) <= 300000)) {
            return dg7Var;
        }
        if (j >= 0 ? !iif.v(b2(Long.valueOf(j))) : !gd2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        dg7 dg7Var2 = new dg7();
        dg7Var2.d = true;
        bm6Var.k(j, dg7Var2);
        ece eceVar = new ece();
        eceVar.peer = n1(j);
        getConnectionsManager().sendRequest(eceVar, new ec7((Object) this, j, (Object) dg7Var2, (byte) 0));
        return null;
    }

    public final nrc R2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            nrc nrcVar = (nrc) this.b5.f(j);
            if (nrcVar != null) {
                return nrcVar;
            }
            s8d b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                t8d c2 = c2(j);
                if (c2 != null) {
                    return iif.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                xa7 xa7Var = this.d5;
                pm.r(xa7Var);
                pm.i3(xa7Var, 60L);
            }
        }
        return null;
    }

    public final boolean R3() {
        return this.r4.s3.f && !getUserConfig().p();
    }

    public final void R4(s8d s8dVar, String str) {
        if (s8dVar == null) {
            return;
        }
        mfe mfeVar = new mfe();
        mfeVar.bot = u1(s8dVar);
        mfeVar.peer = n1(s8dVar.id);
        mfeVar.start_param = str;
        mfeVar.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(mfeVar, new ja7(this, (byte) 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        Object[] objArr = 0;
        if (i == 0 && !z) {
            v7e v7eVar = new v7e();
            v7eVar.users = new ArrayList<>();
            v7eVar.title = str;
            if (i2 >= 0) {
                v7eVar.ttl_period = i2;
                v7eVar.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                s8d b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    v7eVar.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(v7eVar, new ub5(this, eVar, v7eVar, (byte) 19), 2);
        }
        if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        }
        a2e a2eVar = new a2e();
        a2eVar.title = str;
        if (str2 == null) {
            str2 = "";
        }
        a2eVar.about = str2;
        a2eVar.for_import = z;
        if (z || i == 4 || i == 5) {
            a2eVar.megagroup = true;
        } else {
            a2eVar.broadcast = true;
        }
        a2eVar.forum = i == 5;
        if (location != null) {
            b2c b2cVar = new b2c(objArr == true ? 1 : 0);
            a2eVar.geo_point = b2cVar;
            b2cVar.lat = location.getLatitude();
            a2eVar.geo_point._long = location.getLongitude();
            a2eVar.address = str3;
            a2eVar.flags |= 4;
        }
        return getConnectionsManager().sendRequest(a2eVar, new ub5(this, eVar, a2eVar, (byte) 20), 2);
    }

    public final rd6 S0(long j) {
        iqb O0;
        rd6 rd6Var = new rd6();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qub qubVar = (qub) arrayList.get(i);
                long j2 = qubVar.id;
                if (j2 >= 0 || (O0 = O0(Long.valueOf(-j2))) == null || !(O0.forum || (O0.monoforum && gd2.A(this.currentAccount, O0, 24)))) {
                    int i2 = rd6Var.a;
                    int i3 = qubVar.unread_count;
                    rd6Var.a = i2 + i3;
                    rd6Var.b += qubVar.unread_mentions_count;
                    rd6Var.c += qubVar.unread_reactions_count;
                    rd6Var.d += qubVar.unread_poll_votes_count;
                    boolean z = rd6Var.e;
                    if (!z && i3 > 0) {
                        rd6Var.e = z | (!t2(qubVar.id, 0L, null));
                    }
                } else {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i4 = rd6Var.a;
                    int[] iArr = r5f.w;
                    int i5 = iArr[0];
                    rd6Var.a = i4 + i5;
                    rd6Var.b += iArr[1];
                    rd6Var.c += iArr[2];
                    rd6Var.d += iArr[4];
                    boolean z2 = rd6Var.e;
                    if (!z2 && i5 > 0) {
                        rd6Var.e = z2 | (iArr[3] != 0);
                    }
                }
            }
        }
        return rd6Var;
    }

    public final t8b S1() {
        t8b t8bVar = this.j0;
        if (t8bVar != null) {
            return t8bVar;
        }
        synchronized (D5[this.currentAccount]) {
            t8b t8bVar2 = this.j0;
            if (t8bVar2 != null) {
                return t8bVar2;
            }
            t8b t8bVar3 = new t8b(this.currentAccount);
            this.j0 = t8bVar3;
            return t8bVar3;
        }
    }

    public final boolean S3() {
        return this.r4.s3.f;
    }

    public final void S4(final TLMethod tLMethod, final ArrayList arrayList, final gmd gmdVar, final gmd gmdVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() { // from class: me7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                boolean z = tLObject instanceof wld;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final gmd gmdVar3 = gmdVar;
                final gmd gmdVar4 = gmdVar2;
                if (z) {
                    arrayList6.addAll(((wld) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((s8d) vector.objects.get(i));
                    }
                } else if (tLObject instanceof ynd) {
                    ynd yndVar = (ynd) tLObject;
                    gmdVar3.dialogs.addAll(yndVar.dialogs);
                    gmdVar3.messages.addAll(yndVar.messages);
                    gmdVar4.dialogs.addAll(yndVar.dialogs);
                    gmdVar4.messages.addAll(yndVar.messages);
                    arrayList7.addAll(yndVar.users);
                    arrayList6.addAll(yndVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final wi7 messagesStorage = gg7.this.getMessagesStorage();
                    tq3 tq3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    tq3Var.b(new Runnable() { // from class: bi7
                        @Override // java.lang.Runnable
                        public final void run() {
                            wi7.this.e1(gmdVar3, gmdVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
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
            nativeByteBuffer.writeInt32(ws7.m1);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            qe4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(yjf yjfVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (yjfVar != null) {
                yjfVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (yjfVar != null) {
            arrayList.add(yjfVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new ewd((byte) 6), new ja7(this, (byte) 25));
    }

    public final boolean T2(boolean z) {
        rfd rfdVar = this.w5;
        if (rfdVar == null) {
            return false;
        }
        return (z ? rfdVar.external_exceptions : rfdVar.inapp_exceptions).size() >= (getConnectionsManager().isTestBackend() ? 5 : 100);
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
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new mh7(messagesStorage, 0, j, j2, (byte) 5));
        f8e f8eVar = new f8e();
        f8eVar.peer = n1(j);
        f8eVar.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(f8eVar, new dr0((byte) 0));
    }

    public final qub U0(long j) {
        return (qub) this.W.f(j);
    }

    public final td U1() {
        td tdVar = this.p4;
        if (tdVar != null) {
            return tdVar;
        }
        td tdVar2 = new td(this.currentAccount);
        this.p4 = tdVar2;
        return tdVar2;
    }

    public final boolean U2() {
        rfd rfdVar = this.w5;
        return (rfdVar == null || rfdVar.open_external_browser) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        r0.l(r12);
        r6.delete(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
    
        if (n21.a == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        qe4.b("UPDATES CHANNEL " + r12 + " QUEUE PROCEED - OK");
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
        bm6 bm6Var = this.S0;
        ArrayList arrayList = (ArrayList) bm6Var.f(j);
        if (arrayList == null) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i2 = longSparseIntArray.get(j);
        if (!arrayList.isEmpty() && i2 != 0) {
            Collections.sort(arrayList, new ic6((byte) 19));
            if (i == 2) {
                longSparseIntArray.put(j, ((g8d) arrayList.get(0)).pts);
            }
            boolean z = false;
            while (true) {
                int size = arrayList.size();
                LongSparseLongArray longSparseLongArray = this.T0;
                if (size > 0) {
                    g8d g8dVar = (g8d) arrayList.get(0);
                    int i3 = g8dVar.pts;
                    boolean z2 = i3 <= i2 ? 2 : g8dVar.pts_count + i2 != i3;
                    if (!z2) {
                        d4(g8dVar, true);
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
                            if (n21.a) {
                                qe4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - getChannelDifference ");
                            }
                            longSparseLongArray.delete(j);
                            bm6Var.l(j);
                            K0(j);
                            return;
                        }
                        if (n21.a) {
                            qe4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - will wait more time");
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
            bm6Var.l(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (gd2.M(O0(java.lang.Long.valueOf(r14)), P0(r14), false) != r12) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        if (r11.status.expires > (getConnectionsManager().getCurrentTime() - 30)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U4(final int i, int i2, final long j, final long j2, String str) {
        iqb O0;
        if (i >= 0) {
            bm6[] bm6VarArr = this.e0;
            if (i < bm6VarArr.length && j != 0) {
                long e = zhf.h(zhf.w0).e();
                if (j != e) {
                    if (j < 0) {
                        long j3 = -j;
                    } else {
                        s8d b2 = b2(Long.valueOf(j));
                        if (b2 != null) {
                            if (b2.id != getUserConfig().e()) {
                                t9d t9dVar = b2.status;
                                if (t9dVar != null && t9dVar.expires != -100) {
                                    if (!this.f0.containsKey(Long.valueOf(b2.id))) {
                                    }
                                }
                            }
                        }
                        bm6 bm6Var = bm6VarArr[i];
                        if (bm6Var == null) {
                            bm6Var = new bm6();
                            bm6VarArr[i] = bm6Var;
                        }
                        bm6 bm6Var2 = (bm6) bm6Var.f(j);
                        if (bm6Var2 == null) {
                            bm6Var2 = new bm6();
                            bm6Var.k(j, bm6Var2);
                        }
                        if (bm6Var2.f(j2) == null) {
                            if (!nth.B(j)) {
                                lfe lfeVar = new lfe();
                                if (j2 != 0) {
                                    lfeVar.top_msg_id = (int) j2;
                                    lfeVar.flags |= 1;
                                }
                                h4c n1 = n1(j);
                                lfeVar.peer = n1;
                                if ((!(n1 instanceof j4c) || ((O0 = O0(Long.valueOf(n1.channel_id))) != null && O0.megagroup)) && lfeVar.peer != null) {
                                    if (i == 0) {
                                        lfeVar.action = new jvc();
                                    } else if (i == 1) {
                                        lfeVar.action = new dvc();
                                    } else if (i == 2) {
                                        lfeVar.action = new vuc();
                                    } else if (i == 3) {
                                        lfeVar.action = new lvc();
                                    } else if (i == 4) {
                                        lfeVar.action = new mvc();
                                    } else if (i == 5) {
                                        lfeVar.action = new ovc();
                                    } else if (i == 6) {
                                        lfeVar.action = new avc();
                                    } else if (i == 7) {
                                        lfeVar.action = new evc();
                                    } else if (i == 8) {
                                        lfeVar.action = new nvc();
                                    } else if (i == 9) {
                                        lfeVar.action = new kvc();
                                    } else if (i == 10) {
                                        lfeVar.action = new xuc();
                                    } else if (i == 11) {
                                        zuc zucVar = new zuc();
                                        zucVar.emoticon = str;
                                        lfeVar.action = zucVar;
                                    }
                                    bm6Var2.k(j2, Boolean.TRUE);
                                    final byte b = 0;
                                    int sendRequest = getConnectionsManager().sendRequest(lfeVar, new RequestDelegate(this) { // from class: hb7
                                        public final /* synthetic */ gg7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            switch (b) {
                                                case 0:
                                                    final byte b3 = 0;
                                                    final gg7 gg7Var = this.b;
                                                    final byte b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    pm.h3(new Runnable() { // from class: xb7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b3) {
                                                                case 0:
                                                                    gg7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    gg7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 1;
                                                    final gg7 gg7Var2 = this.b;
                                                    final byte b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    pm.h3(new Runnable() { // from class: xb7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    gg7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    gg7Var2.y(j6, b6, j7);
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
                                    ife ifeVar = new ife();
                                    e1c e1cVar = new e1c();
                                    ifeVar.peer = e1cVar;
                                    e1cVar.chat_id = c1.id;
                                    e1cVar.access_hash = c1.access_hash;
                                    ifeVar.typing = true;
                                    bm6Var2.k(j2, Boolean.TRUE);
                                    final byte b3 = 1;
                                    int sendRequest2 = getConnectionsManager().sendRequest(ifeVar, new RequestDelegate(this) { // from class: hb7
                                        public final /* synthetic */ gg7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            switch (b3) {
                                                case 0:
                                                    final byte b32 = 0;
                                                    final gg7 gg7Var = this.b;
                                                    final int b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    pm.h3(new Runnable() { // from class: xb7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b32) {
                                                                case 0:
                                                                    gg7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    gg7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 1;
                                                    final gg7 gg7Var2 = this.b;
                                                    final int b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    pm.h3(new Runnable() { // from class: xb7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    gg7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    gg7Var2.y(j6, b6, j7);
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

    public final tff V1() {
        tff tffVar = this.l0;
        if (tffVar != null) {
            return tffVar;
        }
        synchronized (D5[this.currentAccount]) {
            tff tffVar2 = this.l0;
            if (tffVar2 != null) {
                return tffVar2;
            }
            tff tffVar3 = new tff(this.currentAccount);
            this.l0 = tffVar3;
            return tffVar3;
        }
    }

    public final boolean V2(String str) {
        rfd rfdVar = this.w5;
        if (rfdVar != null && str != null) {
            String L0 = pm.L0(str, false);
            if (L0 == null) {
                L0 = pm.L0("//".concat(str), false);
            }
            if (!(rfdVar.open_external_browser ? !i2(L0, rfdVar.inapp_exceptions) : i2(L0, rfdVar.external_exceptions))) {
                return true;
            }
        }
        return false;
    }

    public final boolean V3(fac facVar) {
        ygc ygcVar;
        if (facVar == null || nth.n(facVar.peer_id) != getUserConfig().e() || (ygcVar = facVar.reactions) == null || !ygcVar.reactions_as_tags || ygcVar.results == null) {
            return false;
        }
        long Y1 = z77.Y1(getUserConfig().e(), facVar);
        boolean z = false;
        for (int i = 0; i < facVar.reactions.results.size(); i++) {
            if (L5(Y1, p99.e(facVar.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void V4(int i, long j) {
        i3e i3eVar = new i3e();
        i3eVar.boosts = i;
        i3eVar.channel = j1(j);
        getConnectionsManager().sendRequest(i3eVar, new ma7(this, j, (byte) 15));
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
    public final void W(long j, int i, int i2, int i3, boolean z, h4c h4cVar, long j2) {
        bm6 bm6Var;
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
        iqb O0;
        int i11;
        ArrayList arrayList2;
        int i12 = i;
        if (i2 == 2) {
            if (j == getUserConfig().e()) {
                J1().b();
            }
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xg7(messagesStorage, i2, j, (byte) 0));
            return;
        }
        long j4 = j;
        int i13 = 0;
        while (true) {
            bm6Var = this.z1;
            if (i13 >= bm6Var.m()) {
                break;
            }
            cg7 cg7Var = (cg7) bm6Var.n(i13);
            if (cg7Var.a != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= cg7Var.a.chats.size()) {
                        break;
                    }
                    if (cg7Var.a.chats.get(i14).id == (-j4)) {
                        cg7Var.a.chats.remove(i14);
                        break;
                    }
                    i14++;
                }
                for (int i15 = 0; i15 < cg7Var.a.peers.size(); i15++) {
                    long j5 = -j4;
                    if (cg7Var.a.peers.get(i15).peer.channel_id == j5 || cg7Var.a.peers.get(i15).peer.chat_id == j5) {
                        cg7Var.a.peers.remove(i15);
                        break;
                    }
                }
            }
            i13++;
        }
        bm6Var.l(j4);
        this.A1.l(j4);
        if (i12 == 1 && i3 == 0) {
            wi7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new ag6((Object) messagesStorage2, j, (Object) new od7(this, j4, i2, z, h4cVar, j2), (byte) 17));
            return;
        }
        if (i2 == 0 || i2 == 3) {
            cw6 mediaDataController = getMediaDataController();
            Pattern pattern = cw6.X1;
            mediaDataController.m2(0, j4);
        }
        if (i12 != 0) {
            if (n21.a) {
                qe4.b("delete dialog with id " + j4);
            }
            if (j4 == getUserConfig().e()) {
                J1().b();
            }
            wi7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new xg7(messagesStorage3, i2, j4, (byte) 0));
            if (nth.D(j4) || i2 != 1) {
                r16 = 1;
                long j6 = -j4;
                r5f r5fVar = this.m4;
                i7 = 0;
                r5fVar.getUserConfig().j().edit().remove("topics_end_reached_" + j6).apply();
                r5fVar.a.l(j6);
                r5fVar.b.l(j6);
                r5fVar.d.delete(j6);
                r5fVar.b(j6);
                r5fVar.getNotificationCenter().k(ws7.z5, Long.valueOf(j6), Boolean.TRUE);
            } else {
                i7 = 0;
                r16 = 1;
            }
            qub qubVar = (qub) this.W.f(j4);
            if (i2 == 0 || i2 == 3) {
                ws7 notificationCenter = getNotificationCenter();
                Long valueOf = Long.valueOf(j4);
                Integer valueOf2 = Integer.valueOf(i7);
                Object[] objArr = new Object[2];
                objArr[i7] = valueOf;
                objArr[r16] = valueOf2;
                notificationCenter.k(ws7.A1, objArr);
                getNotificationsController().f(j4, 0L);
                if (oz5.E1 == this.currentAccount && (arrayList = oz5.B1) != null && j4 <= 0) {
                    int size = arrayList.size();
                    int i16 = i7;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (z77.G1((bnc) oz5.B1.get(i16)) == j4) {
                            oz5.B1.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (oz5.B1.isEmpty()) {
                        oz5.B1 = null;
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
            if (qubVar != null) {
                if (i12 == 2) {
                    i10 = i7;
                    i8 = Math.max(Math.max(Math.max(i10, qubVar.top_message), qubVar.read_inbox_max_id), qubVar.read_outbox_max_id);
                } else {
                    i10 = i7;
                    i8 = i3;
                }
                if (i4 == 0 || i4 == 3) {
                    qub qubVar2 = this.v2;
                    j3 = 0;
                    z4 = (qubVar2 == null || qubVar2.id != j4) ? false : r16;
                    if (z4) {
                        boolean z6 = r16;
                        this.w2 = z6;
                        long j7 = qubVar2.id;
                        if (j7 < 0 && (O0 = O0(Long.valueOf(-j7))) != null) {
                            O0.left = z6;
                        }
                        m5(null);
                    } else {
                        v4(qubVar);
                        int i17 = qubVar.folder_id;
                        SparseIntArray sparseIntArray = this.X1;
                        int i18 = sparseIntArray.get(i17, 0);
                        if (i18 > 0) {
                            sparseIntArray.put(qubVar.folder_id, i18 - 1);
                        }
                    }
                } else {
                    qubVar.unread_count = i10;
                    j3 = 0;
                    z4 = false;
                }
                if (!z4) {
                    long j8 = qubVar.id;
                    bm6 bm6Var2 = this.X;
                    ArrayList arrayList3 = (ArrayList) bm6Var2.f(j8);
                    bm6Var2.l(qubVar.id);
                    bm6 bm6Var3 = this.Y;
                    SparseArray sparseArray = this.a0;
                    if (arrayList3 == null || arrayList3.size() <= 0 || arrayList3.get(0) == null) {
                        i11 = qubVar.top_message;
                        z77 z77Var = (z77) sparseArray.get(i11);
                        if (z77Var != null && z77Var.k.peer_id.channel_id == j3) {
                            sparseArray.remove(qubVar.top_message);
                        }
                        if (z77Var != null) {
                            long j9 = z77Var.k.random_id;
                            if (j9 != j3) {
                                bm6Var3.l(j9);
                            }
                        }
                    } else {
                        i11 = ((z77) arrayList3.get(0)).j1();
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            z77 z77Var2 = (z77) arrayList3.get(i19);
                            if (z77Var2 != null && z77Var2.j1() > i11) {
                                i11 = z77Var2.j1();
                            }
                            if (z77Var2 != null) {
                                arrayList2 = arrayList3;
                                if (z77Var2.k.peer_id.channel_id == j3) {
                                    sparseArray.remove(z77Var2.j1());
                                }
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if (z77Var2 != null) {
                                long j10 = z77Var2.k.random_id;
                                if (j10 != j3) {
                                    bm6Var3.l(j10);
                                }
                            }
                            i19++;
                            arrayList3 = arrayList2;
                        }
                    }
                    if (i4 != 1 || nth.B(j4) || i11 <= 0) {
                        qubVar.top_message = 0;
                    } else {
                        whc whcVar = new whc();
                        whcVar.id = qubVar.top_message;
                        whcVar.out = getUserConfig().e() == j4;
                        wnc wncVar = new wnc();
                        whcVar.from_id = wncVar;
                        wncVar.user_id = getUserConfig().e();
                        whcVar.flags |= 256;
                        whcVar.action = new bcc();
                        whcVar.date = qubVar.last_message_date;
                        whcVar.dialog_id = j4;
                        whcVar.peer_id = C1(j);
                        boolean contains = this.q0.contains(Long.valueOf(whcVar.dialog_id));
                        ArrayList t = zo6.t(new z77(this.currentAccount, whcVar, contains, contains));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(whcVar);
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
                int i20 = ws7.r;
                if (z4) {
                    getNotificationCenter().k(i20, Boolean.TRUE);
                } else {
                    getNotificationCenter().k(i20, new Object[0]);
                    getNotificationCenter().k(ws7.g0, Long.valueOf(j4), Boolean.FALSE, null);
                }
            }
            getMessagesStorage().a.b(new ce7(this, j4, (byte) 15));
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
        if (nth.B(j4)) {
            int i21 = (int) (j & 4294967295L);
            if (i4 == 1) {
                getSecretChatHelper().r(c1(Integer.valueOf(i21)), null);
                return;
            } else {
                getSecretChatHelper().f(i21, z);
                return;
            }
        }
        h4c n1 = h4cVar == null ? n1(j) : h4cVar;
        boolean z7 = n1 instanceof j4c;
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
                    qe4.g(e, z3);
                    B = getMessagesStorage().B(nativeByteBuffer);
                    if (!z7) {
                    }
                }
                B = getMessagesStorage().B(nativeByteBuffer);
                if (!z7) {
                    c8e c8eVar = new c8e();
                    c8eVar.peer = n1;
                    if (i5 > 0) {
                        i22 = i5;
                    }
                    c8eVar.max_id = i22;
                    c8eVar.just_clear = i4 != 0 ? true : z2;
                    c8eVar.revoke = z;
                    getConnectionsManager().sendRequest(c8eVar, new td7(this, B, j4, i4, i5, z, n1), 64);
                    return;
                }
                if (i4 == 0) {
                    if (B != j3) {
                        getMessagesStorage().w1(B);
                        return;
                    }
                    return;
                }
                d2e d2eVar = new d2e();
                d0c d0cVar = new d0c();
                d2eVar.channel = d0cVar;
                d2eVar.for_everyone = z;
                d0cVar.channel_id = n1.channel_id;
                d0cVar.access_hash = n1.access_hash;
                if (i5 <= 0) {
                    i5 = Integer.MAX_VALUE;
                }
                d2eVar.max_id = i5;
                getConnectionsManager().sendRequest(d2eVar, new ma7(this, B, b), 64);
                return;
            }
        }
        B = j2;
        if (!z7) {
        }
    }

    public final pf7 W0(long j) {
        bm6 bm6Var = this.I4;
        pf7 pf7Var = (pf7) bm6Var.f(j);
        if (pf7Var != null) {
            return pf7Var;
        }
        pf7 pf7Var2 = new pf7(this, j);
        bm6Var.k(j, pf7Var2);
        return pf7Var2;
    }

    public final boolean W2() {
        if (U2()) {
            return false;
        }
        rfd rfdVar = this.w5;
        return rfdVar == null || rfdVar.display_close_button;
    }

    public final void W3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        pm.h3(new dk6(this, longSparseIntArray, longSparseIntArray2, (byte) 28));
    }

    public final void W4(int i, long j) {
        this.d4.edit().putInt("chatPendingRequests" + j, i).apply();
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, encryptedChat, j, z, i2, false, 0L, null, i);
    }

    public final int X0(qub qubVar) {
        if (qubVar == null) {
            return 0;
        }
        int i = qubVar.unread_count;
        iqb O0 = O0(Long.valueOf(-qubVar.id));
        if (O0 == null || !(O0.forum || O0.monoforum)) {
            return i;
        }
        this.m4.i(-qubVar.id);
        return r5f.w[0];
    }

    public final void X3(long j, ihd ihdVar) {
        bm6 bm6Var = new bm6(ihdVar.participants.size());
        boolean z = false;
        for (int i = 0; i < ihdVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
            bm6Var.k(z77.G1(channelParticipant.peer), channelParticipant);
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ag6((Object) messagesStorage, j, (Object) bm6Var, (byte) 10));
        pm.h3(new q71((Object) this, j, (Object) bm6Var, z, (byte) 5));
    }

    public final void X4(boolean z) {
        bed bedVar = this.k5;
        if (bedVar != null) {
            if (!bedVar.sensitive_can_change) {
                return;
            } else {
                bedVar.sensitive_enabled = z;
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
        kyd kydVar = new kyd();
        kydVar.sensitive_enabled = z;
        getConnectionsManager().sendRequest(kydVar, new mf1((byte) 4));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, encryptedChat, j, z, i, z2, j2, tLMethod, i2, false, 0);
    }

    public final ArrayList Y0(int i) {
        ArrayList arrayList = (ArrayList) this.w.get(i);
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0ac4, code lost:
    
        if (getConnectionsManager().getCurrentTime() > r6) goto L427;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y2(ijd ijdVar) {
        int i;
        boolean z;
        char c;
        z8c z8cVar;
        int i2;
        boolean z2;
        int i3;
        int i4;
        z8c z8cVar2;
        boolean z3;
        long parseLong;
        boolean z4;
        int i5;
        boolean L4;
        HashMap hashMap;
        z8c z8cVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        int intValue;
        char c2;
        int i10;
        String str;
        int i11;
        char c3;
        int i12;
        HashMap hashMap2;
        int i13;
        int i14;
        if (ijdVar != null) {
            u8c u8cVar = ijdVar.config;
            if (u8cVar instanceof z8c) {
                z8c z8cVar4 = (z8c) u8cVar;
                SharedPreferences.Editor edit = this.d4.edit();
                this.Q3 = new HashSet();
                this.d4.edit().remove("ignoreRestrictionReasons").apply();
                boolean a = this.r4.a(edit, z8cVar4);
                int size = z8cVar4.value.size();
                boolean z6 = a;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                z8c z8cVar5 = null;
                boolean z7 = false;
                while (i15 < size) {
                    t8c t8cVar = z8cVar4.value.get(i15);
                    String str2 = t8cVar.key;
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -2031587591:
                            if (str2.equals("telegram_antispam_user_id")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1688620344:
                            if (str2.equals("dialog_filters_tooltip")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1318497457:
                            if (str2.equals("ignore_restriction_reasons")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1133154193:
                            if (str2.equals("lite_app_options")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1086302656:
                            if (str2.equals("lite_device_class")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1032177933:
                            if (str2.equals("emojies_send_dice")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -538467216:
                            if (str2.equals("ton_stakedice_stake_suggested_amounts")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -381432266:
                            if (str2.equals("premium_promo_order")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -297801185:
                            if (str2.equals("business_promo_order")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -232883529:
                            if (str2.equals("emojies_send_dice_success")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 59202071:
                            if (str2.equals("stargifts_craft_attribute_permilles")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 222975416:
                            if (str2.equals("gif_search_emojies")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 280936278:
                            if (str2.equals("stories_posting")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 812427767:
                            if (str2.equals("login_google_oauth_client_id")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 992898905:
                            if (str2.equals("inapp_update_check_delay")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1181024400:
                            if (str2.equals("stars_groupcall_message_limits")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1366527782:
                            if (str2.equals("transcribe_audio_trial_cooldown_until")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1468149675:
                            if (str2.equals("transcribe_audio_trial_weekly_number")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1520575749:
                            if (str2.equals("whitelisted_bots")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1620518362:
                            if (str2.equals("android_database_migration")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1637671355:
                            if (str2.equals("web_app_allowed_protocols")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1850325103:
                            if (str2.equals("emojies_sounds")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1953570861:
                            if (str2.equals("starref_start_param_prefixes")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    String str3 = ",";
                    switch (c) {
                        case 0:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar2 = t8cVar.value;
                            if (u8cVar2 instanceof a9c) {
                                try {
                                    parseLong = Long.parseLong(((a9c) u8cVar2).value);
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                if (parseLong != this.R3) {
                                    this.R3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    z8cVar5 = z8cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case 1:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar3 = t8cVar.value;
                            if ((u8cVar3 instanceof w8c) && (z4 = ((w8c) u8cVar3).value) != this.s3) {
                                this.s3 = z4;
                                edit.putBoolean("showFiltersTooltip", z4);
                                getNotificationCenter().k(ws7.S2, new Object[0]);
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 2:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            HashSet hashSet = new HashSet();
                            u8c u8cVar4 = t8cVar.value;
                            if (u8cVar4 instanceof v8c) {
                                v8c v8cVar = (v8c) u8cVar4;
                                int size2 = v8cVar.value.size();
                                for (int i18 = 0; i18 < size2; i18++) {
                                    u8c u8cVar5 = v8cVar.value.get(i18);
                                    if (u8cVar5 instanceof a9c) {
                                        hashSet.add(((a9c) u8cVar5).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.Q3.equals(hashSet)) {
                                this.Q3 = hashSet;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet);
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 3:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar6 = t8cVar.value;
                            if (u8cVar6 instanceof z8c) {
                                z8cVar5 = (z8c) u8cVar6;
                                z6 = z2;
                                z7 = z3;
                                i17 = i4;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 4:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar7 = t8cVar.value;
                            if ((u8cVar7 instanceof y8c) && (i5 = (int) ((y8c) u8cVar7).value) > 0) {
                                oia.v(i5 - 1);
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 5:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            HashSet hashSet2 = new HashSet();
                            u8c u8cVar8 = t8cVar.value;
                            if (u8cVar8 instanceof v8c) {
                                v8c v8cVar2 = (v8c) u8cVar8;
                                int size3 = v8cVar2.value.size();
                                for (int i19 = 0; i19 < size3; i19++) {
                                    u8c u8cVar9 = v8cVar2.value.get(i19);
                                    if (u8cVar9 instanceof a9c) {
                                        hashSet2.add(((a9c) u8cVar9).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.E3.equals(hashSet2)) {
                                this.E3 = hashSet2;
                                edit.putStringSet("diceEmojies", hashSet2);
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 6:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar10 = t8cVar.value;
                            if (u8cVar10 instanceof v8c) {
                                v8c v8cVar3 = (v8c) u8cVar10;
                                long[] jArr = new long[v8cVar3.value.size()];
                                for (int i20 = 0; i20 < v8cVar3.value.size(); i20++) {
                                    if (v8cVar3.value.get(i20) instanceof y8c) {
                                        jArr[i20] = (long) ((y8c) v8cVar3.value.get(i20)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.a4)) {
                                    this.a4 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new yc7()).collect(Collectors.joining(",")));
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    z8cVar5 = z8cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case 7:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar11 = t8cVar.value;
                            if (u8cVar11 instanceof v8c) {
                                L4 = L4("premiumFeaturesTypesToPosition", this.J0, edit, ((v8c) u8cVar11).value);
                                z6 = z2 | L4;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case '\b':
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar12 = t8cVar.value;
                            if (u8cVar12 instanceof v8c) {
                                L4 = L4("businessFeaturesTypesToPosition", this.K0, edit, ((v8c) u8cVar12).value);
                                z6 = z2 | L4;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case '\t':
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            try {
                                hashMap = new HashMap();
                                u8c u8cVar13 = t8cVar.value;
                                if (u8cVar13 instanceof z8c) {
                                    z8c z8cVar6 = (z8c) u8cVar13;
                                    int size4 = z8cVar6.value.size();
                                    int i21 = 0;
                                    while (i21 < size4) {
                                        t8c t8cVar2 = z8cVar6.value.get(i21);
                                        u8c u8cVar14 = t8cVar2.value;
                                        if (u8cVar14 instanceof z8c) {
                                            z8c z8cVar7 = (z8c) u8cVar14;
                                            int size5 = z8cVar7.value.size();
                                            int i22 = 0;
                                            int i23 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            int i24 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            while (i22 < size5) {
                                                t8c t8cVar3 = z8cVar7.value.get(i22);
                                                z8c z8cVar8 = z8cVar6;
                                                if (t8cVar3.value instanceof y8c) {
                                                    i8 = size4;
                                                    if ("value".equals(t8cVar3.key)) {
                                                        i9 = size5;
                                                        i24 = (int) ((y8c) t8cVar3.value).value;
                                                    } else {
                                                        i9 = size5;
                                                        if ("frame_start".equals(t8cVar3.key)) {
                                                            i23 = (int) ((y8c) t8cVar3.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i8 = size4;
                                                    i9 = size5;
                                                }
                                                i22++;
                                                size5 = i9;
                                                z8cVar6 = z8cVar8;
                                                size4 = i8;
                                            }
                                            z8cVar3 = z8cVar6;
                                            i6 = size4;
                                            if (i23 != Integer.MAX_VALUE && (i7 = i24) != Integer.MAX_VALUE) {
                                                hashMap.put(t8cVar2.key.replace("️", ""), new qf7(i23, i7));
                                            }
                                        } else {
                                            z8cVar3 = z8cVar6;
                                            i6 = size4;
                                        }
                                        i21++;
                                        z8cVar6 = z8cVar3;
                                        size4 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                            if (!this.G3.equals(hashMap)) {
                                this.G3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.G3.size());
                                for (Map.Entry entry : this.G3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    qf7 qf7Var = (qf7) entry.getValue();
                                    serializedData.writeInt32(qf7Var.a);
                                    serializedData.writeInt32(qf7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case '\n':
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar15 = t8cVar.value;
                            if (u8cVar15 instanceof v8c) {
                                v8c v8cVar4 = (v8c) u8cVar15;
                                int[][] iArr = new int[v8cVar4.value.size()][];
                                for (int i25 = 0; i25 < v8cVar4.value.size(); i25++) {
                                    if (v8cVar4.value.get(i25) instanceof v8c) {
                                        v8c v8cVar5 = (v8c) v8cVar4.value.get(i25);
                                        iArr[i25] = new int[v8cVar5.value.size()];
                                        for (int i26 = 0; i26 < v8cVar5.value.size(); i26++) {
                                            if (v8cVar5.value.get(i26) instanceof y8c) {
                                                iArr[i25][i26] = (int) ((y8c) v8cVar5.value.get(i26)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.b4)) {
                                    this.b4 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new q10((byte) 13)).collect(Collectors.joining(",,")));
                                    z7 = z3;
                                    i17 = i4;
                                    z8cVar5 = z8cVar2;
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 11:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            ArrayList arrayList = new ArrayList();
                            u8c u8cVar16 = t8cVar.value;
                            if (u8cVar16 instanceof v8c) {
                                v8c v8cVar6 = (v8c) u8cVar16;
                                int size6 = v8cVar6.value.size();
                                for (int i27 = 0; i27 < size6; i27++) {
                                    u8c u8cVar17 = v8cVar6.value.get(i27);
                                    if (u8cVar17 instanceof a9c) {
                                        arrayList.add(((a9c) u8cVar17).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.D3.equals(arrayList)) {
                                this.D3 = arrayList;
                                SerializedData serializedData2 = new SerializedData();
                                serializedData2.writeInt32(this.D3.size());
                                int size7 = this.D3.size();
                                for (int i28 = 0; i28 < size7; i28++) {
                                    serializedData2.writeString((String) this.D3.get(i28));
                                }
                                edit.putString("gifSearchEmojies", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case '\f':
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar18 = t8cVar.value;
                            if (u8cVar18 instanceof a9c) {
                                a9c a9cVar = (a9c) u8cVar18;
                                if (!TextUtils.equals(a9cVar.value, this.X3)) {
                                    String str4 = a9cVar.value;
                                    this.X3 = str4;
                                    edit.putString("storiesPosting", str4);
                                    z6 = true;
                                    z7 = true;
                                    i17 = i4;
                                    z8cVar5 = z8cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case '\r':
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar19 = t8cVar.value;
                            if (u8cVar19 instanceof a9c) {
                                String str5 = ((a9c) u8cVar19).value;
                                if (!Objects.equals(n21.h, str5)) {
                                    n21.h = str5;
                                    edit.putString("googleAuthClientId", str5);
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    z8cVar5 = z8cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case 14:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar20 = t8cVar.value;
                            if (u8cVar20 instanceof y8c) {
                                double d = ((y8c) u8cVar20).value;
                                if (d != this.m3) {
                                    int i29 = (int) d;
                                    this.m3 = i29;
                                    edit.putInt("updateCheckDelay", i29);
                                }
                                z6 = z2;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                break;
                            } else {
                                if ((u8cVar20 instanceof a9c) && (intValue = Utilities.A(((a9c) u8cVar20).value).intValue()) != this.m3) {
                                    this.m3 = intValue;
                                    edit.putInt("updateCheckDelay", intValue);
                                }
                                z6 = z2;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                            }
                            z6 = true;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 15:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar21 = t8cVar.value;
                            if (u8cVar21 instanceof v8c) {
                                v8c v8cVar7 = (v8c) u8cVar21;
                                int size8 = v8cVar7.value.size() * 7;
                                int[] iArr2 = new int[size8];
                                int i30 = 0;
                                while (i30 < v8cVar7.value.size()) {
                                    u8c u8cVar22 = v8cVar7.value.get(i30);
                                    if (u8cVar22 instanceof z8c) {
                                        ArrayList<t8c> arrayList2 = ((z8c) u8cVar22).value;
                                        int size9 = arrayList2.size();
                                        int i31 = 0;
                                        while (i31 < size9) {
                                            int i32 = i31 + 1;
                                            t8c t8cVar4 = arrayList2.get(i31);
                                            u8c u8cVar23 = t8cVar4.value;
                                            if (u8cVar23 instanceof y8c) {
                                                int i33 = (int) ((y8c) u8cVar23).value;
                                                String str6 = t8cVar4.key;
                                                str6.getClass();
                                                switch (str6.hashCode()) {
                                                    case -1544802595:
                                                        if (str6.equals("text_length_max")) {
                                                            c3 = 0;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case -1186480213:
                                                        if (str6.equals("pin_period")) {
                                                            c3 = 1;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 109757537:
                                                        if (str6.equals("stars")) {
                                                            c3 = 2;
                                                            break;
                                                        }
                                                        c3 = 65535;
                                                        break;
                                                    case 1686749675:
                                                        if (str6.equals("emoji_max")) {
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
                                                        i12 = 2;
                                                        break;
                                                    case 1:
                                                        i12 = 1;
                                                        break;
                                                    case 2:
                                                        i12 = 0;
                                                        break;
                                                    case 3:
                                                        i12 = 3;
                                                        break;
                                                    default:
                                                        i12 = -1;
                                                        break;
                                                }
                                                if (i12 >= 0) {
                                                    iArr2[(i30 * 7) + i12] = i33;
                                                }
                                            } else if (u8cVar23 instanceof a9c) {
                                                String str7 = ((a9c) u8cVar23).value;
                                                String str8 = t8cVar4.key;
                                                str8.getClass();
                                                switch (str8.hashCode()) {
                                                    case -1354842834:
                                                        if (str8.equals("color1")) {
                                                            c2 = 0;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -1354842833:
                                                        if (str8.equals("color2")) {
                                                            c2 = 1;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -628825439:
                                                        if (str8.equals("color_bg")) {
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
                                                        i10 = 4;
                                                        break;
                                                    case 1:
                                                        i10 = 5;
                                                        break;
                                                    case 2:
                                                        i10 = 6;
                                                        break;
                                                    default:
                                                        i10 = -1;
                                                        break;
                                                }
                                                if (i10 >= 0) {
                                                    try {
                                                        str = str3;
                                                        i11 = i30;
                                                        try {
                                                            iArr2[(i11 * 7) + i10] = (int) Long.parseLong("FF" + str7, 16);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            qe4.g(e, true);
                                                            i31 = i32;
                                                            i30 = i11;
                                                            str3 = str;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        str = str3;
                                                        i11 = i30;
                                                    }
                                                    i31 = i32;
                                                    i30 = i11;
                                                    str3 = str;
                                                }
                                            }
                                            str = str3;
                                            i11 = i30;
                                            i31 = i32;
                                            i30 = i11;
                                            str3 = str;
                                        }
                                    }
                                    i30++;
                                    str3 = str3;
                                }
                                String str9 = str3;
                                int[] iArr3 = this.Z3;
                                if (iArr3 != null && size8 == iArr3.length) {
                                    for (int i34 = 0; i34 < size8; i34++) {
                                        if (iArr2[i34] == iArr3[i34]) {
                                        }
                                    }
                                }
                                this.Z3 = iArr2;
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new ra7((byte) 1)).collect(Collectors.joining(str9)));
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 16:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar24 = t8cVar.value;
                            if (u8cVar24 instanceof y8c) {
                                i17 = (int) ((y8c) u8cVar24).value;
                                z6 = z2;
                                z7 = z3;
                                z8cVar5 = z8cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case 17:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar25 = t8cVar.value;
                            if (u8cVar25 instanceof y8c) {
                                i16 = (int) ((y8c) u8cVar25).value;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 18:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            HashSet hashSet3 = new HashSet();
                            u8c u8cVar26 = t8cVar.value;
                            if (u8cVar26 instanceof v8c) {
                                ArrayList<u8c> arrayList3 = ((v8c) u8cVar26).value;
                                for (int i35 = 0; i35 < arrayList3.size(); i35++) {
                                    if (arrayList3.get(i35) instanceof y8c) {
                                        hashSet3.add(Long.valueOf((long) ((y8c) arrayList3.get(i35)).value));
                                    }
                                }
                            }
                            if (!hashSet3.equals(this.Y3)) {
                                this.Y3 = hashSet3;
                                edit.putStringSet("whitelistedBots", (Set) Collection.-EL.stream(hashSet3).map(new q10((byte) 12)).collect(Collectors.toCollection(new sm1((byte) 1))));
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 19:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            u8c u8cVar27 = t8cVar.value;
                            if (u8cVar27 instanceof w8c) {
                                w8c w8cVar = (w8c) u8cVar27;
                                if (w8cVar.value != this.t3) {
                                    this.t3 = w8cVar.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.t3);
                                    if (this.t3) {
                                        wi7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.b(new sg7(messagesStorage, (byte) 21));
                                    }
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    z8cVar5 = z8cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                        case 20:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            HashSet hashSet4 = new HashSet();
                            u8c u8cVar28 = t8cVar.value;
                            if (u8cVar28 instanceof v8c) {
                                v8c v8cVar8 = (v8c) u8cVar28;
                                int size10 = v8cVar8.value.size();
                                for (int i36 = 0; i36 < size10; i36++) {
                                    u8c u8cVar29 = v8cVar8.value.get(i36);
                                    if (u8cVar29 instanceof a9c) {
                                        hashSet4.add(((a9c) u8cVar29).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.P3.equals(hashSet4)) {
                                this.P3 = hashSet4;
                                edit.putStringSet("webAppAllowedProtocols", hashSet4);
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 21:
                            z8cVar = z8cVar4;
                            try {
                                hashMap2 = new HashMap();
                                u8c u8cVar30 = t8cVar.value;
                                if (u8cVar30 instanceof z8c) {
                                    z8c z8cVar9 = (z8c) u8cVar30;
                                    int size11 = z8cVar9.value.size();
                                    int i37 = 0;
                                    while (i37 < size11) {
                                        i2 = size;
                                        try {
                                            t8c t8cVar5 = z8cVar9.value.get(i37);
                                            z8c z8cVar10 = z8cVar9;
                                            u8c u8cVar31 = t8cVar5.value;
                                            int i38 = size11;
                                            if (u8cVar31 instanceof z8c) {
                                                z8c z8cVar11 = (z8c) u8cVar31;
                                                int size12 = z8cVar11.value.size();
                                                z2 = z6;
                                                i3 = i15;
                                                i4 = i17;
                                                z8cVar2 = z8cVar5;
                                                z3 = z7;
                                                i13 = i37;
                                                long j = 0;
                                                long j2 = 0;
                                                int i39 = 0;
                                                String str10 = null;
                                                while (i39 < size12) {
                                                    int i40 = size12;
                                                    try {
                                                        t8c t8cVar6 = z8cVar11.value.get(i39);
                                                        z8c z8cVar12 = z8cVar11;
                                                        if (t8cVar6.value instanceof a9c) {
                                                            i14 = i39;
                                                            if ("id".equals(t8cVar6.key)) {
                                                                j2 = Utilities.B(((a9c) t8cVar6.value).value).longValue();
                                                            } else if ("access_hash".equals(t8cVar6.key)) {
                                                                j = Utilities.B(((a9c) t8cVar6.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(t8cVar6.key)) {
                                                                str10 = ((a9c) t8cVar6.value).value;
                                                            }
                                                        } else {
                                                            i14 = i39;
                                                        }
                                                        i39 = i14 + 1;
                                                        size12 = i40;
                                                        z8cVar11 = z8cVar12;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        qe4.g(e, true);
                                                        z6 = z2;
                                                        z7 = z3;
                                                        i17 = i4;
                                                        z8cVar5 = z8cVar2;
                                                        i15 = i3 + 1;
                                                        z8cVar4 = z8cVar;
                                                        size = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str10 != null) {
                                                    String replace = t8cVar5.key.replace("️", "");
                                                    rf7 rf7Var = new rf7();
                                                    rf7Var.a = j2;
                                                    rf7Var.b = j;
                                                    rf7Var.c = Base64.decode(str10, 8);
                                                    hashMap2.put(replace, rf7Var);
                                                }
                                            } else {
                                                z2 = z6;
                                                i3 = i15;
                                                i4 = i17;
                                                z8cVar2 = z8cVar5;
                                                z3 = z7;
                                                i13 = i37;
                                            }
                                            i37 = i13 + 1;
                                            z8cVar9 = z8cVar10;
                                            size11 = i38;
                                            size = i2;
                                            z6 = z2;
                                            z7 = z3;
                                            i17 = i4;
                                            z8cVar5 = z8cVar2;
                                            i15 = i3;
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = z6;
                                            i3 = i15;
                                            i4 = i17;
                                            z8cVar2 = z8cVar5;
                                            z3 = z7;
                                            qe4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i17 = i4;
                                            z8cVar5 = z8cVar2;
                                            i15 = i3 + 1;
                                            z8cVar4 = z8cVar;
                                            size = i2;
                                        }
                                    }
                                }
                                i2 = size;
                                z2 = z6;
                                i3 = i15;
                                i4 = i17;
                                z8cVar2 = z8cVar5;
                                z3 = z7;
                            } catch (Exception e7) {
                                e = e7;
                                i2 = size;
                            }
                            if (!this.H3.equals(hashMap2)) {
                                this.H3 = hashMap2;
                                SerializedData serializedData3 = new SerializedData();
                                serializedData3.writeInt32(this.H3.size());
                                for (Map.Entry entry2 : this.H3.entrySet()) {
                                    serializedData3.writeString((String) entry2.getKey());
                                    rf7 rf7Var2 = (rf7) entry2.getValue();
                                    serializedData3.writeInt64(rf7Var2.a);
                                    serializedData3.writeInt64(rf7Var2.b);
                                    serializedData3.writeByteArray(rf7Var2.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                z8cVar5 = z8cVar2;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        case 22:
                            HashSet hashSet5 = new HashSet();
                            u8c u8cVar32 = t8cVar.value;
                            if (u8cVar32 instanceof v8c) {
                                v8c v8cVar9 = (v8c) u8cVar32;
                                int size13 = v8cVar9.value.size();
                                int i41 = 0;
                                while (i41 < size13) {
                                    u8c u8cVar33 = v8cVar9.value.get(i41);
                                    z8c z8cVar13 = z8cVar4;
                                    if (u8cVar33 instanceof a9c) {
                                        hashSet5.add(((a9c) u8cVar33).value.toLowerCase());
                                    }
                                    i41++;
                                    z8cVar4 = z8cVar13;
                                }
                            }
                            z8cVar = z8cVar4;
                            if (!this.S3.equals(hashSet5)) {
                                this.S3 = hashSet5;
                                edit.putStringSet("starrefStartParamPrefixes", hashSet5);
                                i2 = size;
                                i3 = i15;
                                z6 = true;
                                break;
                            }
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                        default:
                            z8cVar = z8cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            z8cVar2 = z8cVar5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            z8cVar5 = z8cVar2;
                            break;
                    }
                    i15 = i3 + 1;
                    z8cVar4 = z8cVar;
                    size = i2;
                }
                boolean z8 = z6;
                int i42 = i17;
                z8c z8cVar14 = z8cVar5;
                boolean z9 = z7;
                if (i16 != this.M3) {
                    this.M3 = i16;
                    edit.putInt("transcribeAudioTrialWeeklyNumber", i16);
                    if (this.O3 <= 0) {
                        if (i42 != 0) {
                            i = i42;
                        } else {
                            i = i42;
                        }
                        this.O3 = i16;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i16);
                        z = true;
                    } else {
                        i = i42;
                    }
                    if (this.O3 > i16) {
                        this.O3 = i16;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i16);
                    }
                    z = true;
                } else {
                    i = i42;
                    z = z8;
                }
                if (i != this.N3) {
                    this.N3 = i;
                    edit.putInt("transcribeAudioTrialCooldownUntil", i);
                    pm.h3(new xa7(this, (byte) 2));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    pm.h3(new xa7(this, (byte) 19));
                }
                if (z8cVar14 != null) {
                    for (int i43 = 0; i43 < z8cVar14.value.size(); i43++) {
                        t8c t8cVar7 = z8cVar14.value.get(i43);
                        if ("settings_mask".equals(t8cVar7.key)) {
                            u8c u8cVar34 = t8cVar7.value;
                            if (u8cVar34 instanceof v8c) {
                                ArrayList<u8c> arrayList4 = ((v8c) u8cVar34).value;
                                try {
                                    a3i.a = (int) ((y8c) arrayList4.get(0)).value;
                                    a3i.b = (int) ((y8c) arrayList4.get(1)).value;
                                    a3i.c = (int) ((y8c) arrayList4.get(2)).value;
                                } catch (Exception e8) {
                                    qe4.g(e8, true);
                                }
                            }
                        }
                        if ("battery_low".equals(t8cVar7.key)) {
                            u8c u8cVar35 = t8cVar7.value;
                            if (u8cVar35 instanceof v8c) {
                                ArrayList<u8c> arrayList5 = ((v8c) u8cVar35).value;
                                try {
                                    a3i.d = (int) ((y8c) arrayList5.get(0)).value;
                                    a3i.e = (int) ((y8c) arrayList5.get(1)).value;
                                    a3i.f = (int) ((y8c) arrayList5.get(2)).value;
                                } catch (Exception e9) {
                                    qe4.g(e9, true);
                                }
                            }
                        }
                    }
                    a3i.g();
                }
                this.r4.b();
                if (z9) {
                    pm.h3(new xa7(this, (byte) 20));
                }
                Utilities.d.b(new coa(hoa.n(this.currentAccount), (byte) 2));
            }
        }
        pm.r(this.F4);
        pm.i3(this.F4, 240010L);
    }

    public final void Y3(final fmd fmdVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() { // from class: pc7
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
                bm6 bm6Var;
                fmd fmdVar2;
                bm6 bm6Var2;
                SparseArray sparseArray2;
                fac facVar;
                byte b;
                int i5;
                bm6 bm6Var3;
                ConcurrentHashMap concurrentHashMap;
                ConcurrentHashMap concurrentHashMap2;
                bm6 bm6Var4;
                boolean z6;
                bm6 bm6Var5;
                bm6 bm6Var6;
                ConcurrentHashMap concurrentHashMap3;
                bm6 bm6Var7;
                ConcurrentHashMap concurrentHashMap4;
                SparseArray sparseArray3;
                bm6 bm6Var8;
                int i6;
                bm6 bm6Var9;
                boolean z7;
                iqb iqbVar;
                ConcurrentHashMap concurrentHashMap5;
                byte b2;
                bm6 bm6Var10;
                fac facVar2;
                int i7;
                fmd fmdVar3;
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
                bm6 bm6Var11;
                bm6 bm6Var12;
                bm6 bm6Var13;
                ArrayList arrayList3;
                int i15;
                final gg7 gg7Var = gg7.this;
                final int i16 = i;
                final byte b4 = i4;
                final fmd fmdVar4 = fmdVar;
                final boolean z8 = z3;
                final ArrayList arrayList4 = arrayList2;
                final boolean z9 = z;
                final int i17 = i3;
                ArrayList arrayList5 = arrayList;
                int i18 = i2;
                boolean z10 = z2;
                ConcurrentHashMap concurrentHashMap6 = gg7Var.V;
                ConcurrentHashMap concurrentHashMap7 = gg7Var.U;
                boolean z11 = gg7Var.L4;
                byte b5 = 2;
                if (gg7Var.g2) {
                    z4 = z10;
                } else {
                    z4 = z10;
                    bm6 bm6Var14 = null;
                    Utilities.d.b(new la7(gg7Var, bm6Var14, bm6Var14, b5));
                    gg7Var.g2 = true;
                }
                if (n21.a) {
                    StringBuilder p = os2.p("loaded folderId ", i16, " loadType ", b4, " count ");
                    p.append(fmdVar4.dialogs.size());
                    qe4.b(p.toString());
                }
                boolean z12 = b4 == z11 || b4 == 4;
                if (!z12 && !z8) {
                    gg7Var.o(fmdVar4.dialogs);
                }
                if (b4 == 4 && fmdVar4.dialogs.isEmpty()) {
                    pm.h3(new xa7(gg7Var, (byte) 24));
                    return;
                }
                final long[] g = gg7Var.getUserConfig().g(i16);
                if (b4 == z11 && fmdVar4.dialogs.size() == 0) {
                    pm.h3(new Runnable() { // from class: qd7
                        @Override // java.lang.Runnable
                        public final void run() {
                            gg7 gg7Var2 = gg7.this;
                            SparseBooleanArray sparseBooleanArray = gg7Var2.a2;
                            SparseBooleanArray sparseBooleanArray2 = gg7Var2.Z1;
                            gg7Var2.o4(fmdVar4.users, true);
                            ArrayList arrayList6 = arrayList4;
                            if (arrayList6 != null) {
                                for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                    long j8 = ((t8d) arrayList6.get(i19)).id;
                                    gg7Var2.g1.k(j8, (t8d) arrayList6.get(i19));
                                    gg7Var2.o4.X(j8);
                                }
                            }
                            SparseBooleanArray sparseBooleanArray3 = gg7Var2.Y1;
                            int i20 = i16;
                            sparseBooleanArray3.put(i20, false);
                            if (z9) {
                                sparseBooleanArray2.put(i20, false);
                                sparseBooleanArray.put(i20, false);
                            } else if (g[0] == 2147483647L) {
                                if (i20 == 0) {
                                    gg7Var2.R = TLObject.FLAG_31;
                                }
                                sparseBooleanArray2.put(i20, true);
                                sparseBooleanArray.put(i20, true);
                            } else {
                                gg7Var2.g3(i20, 0, i17, false, null);
                            }
                            gg7Var2.getNotificationCenter().k(ws7.r, new Object[0]);
                        }
                    });
                    return;
                }
                long[] jArr = g;
                ArrayList arrayList6 = arrayList5;
                int i19 = i16;
                bm6 bm6Var15 = new bm6();
                bm6 bm6Var16 = new bm6();
                bm6 bm6Var17 = new bm6();
                bm6 bm6Var18 = new bm6();
                int i20 = 0;
                while (i20 < fmdVar4.users.size()) {
                    s8d s8dVar = fmdVar4.users.get(i20);
                    bm6Var17.k(s8dVar.id, s8dVar);
                    i20++;
                    concurrentHashMap6 = concurrentHashMap6;
                    concurrentHashMap7 = concurrentHashMap7;
                }
                ConcurrentHashMap concurrentHashMap8 = concurrentHashMap6;
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap7;
                int i21 = 0;
                bm6 bm6Var19 = bm6Var17;
                while (i21 < fmdVar4.chats.size()) {
                    iqb iqbVar2 = fmdVar4.chats.get(i21);
                    bm6Var18.k(iqbVar2.id, iqbVar2);
                    i21++;
                    jArr = jArr;
                    bm6Var19 = bm6Var19;
                }
                long[] jArr2 = jArr;
                bm6 bm6Var20 = bm6Var19;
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
                    gg7Var.X1.put(i19, i18 + i17);
                }
                ArrayList arrayList7 = new ArrayList();
                fac facVar3 = null;
                int i23 = 0;
                bm6 bm6Var21 = bm6Var18;
                while (i23 < fmdVar4.messages.size()) {
                    fac facVar4 = fmdVar4.messages.get(i23);
                    ArrayList arrayList8 = arrayList6;
                    int i24 = facVar4.date;
                    bm6 bm6Var22 = bm6Var15;
                    if (i24 == 0) {
                        i15 = i23;
                        bm6Var12 = bm6Var21;
                        bm6Var13 = bm6Var20;
                    } else {
                        if (facVar3 == null || i24 < facVar3.date) {
                            facVar3 = facVar4;
                        }
                        bnc bncVar = facVar4.peer_id;
                        int i25 = i23;
                        fac facVar5 = facVar3;
                        long j8 = bncVar.channel_id;
                        if (j8 != 0) {
                            iqb iqbVar3 = (iqb) bm6Var21.f(j8);
                            if (iqbVar3 != null && iqbVar3.left) {
                                long j9 = gg7Var.x2;
                                if (j9 != 0) {
                                }
                                i15 = i25;
                                bm6Var12 = bm6Var21;
                                bm6Var13 = bm6Var20;
                            }
                            bm6Var12 = bm6Var21;
                            z77 z77Var = new z77(gg7Var.currentAccount, facVar4, bm6Var20, bm6Var12, false, false);
                            bm6Var13 = bm6Var20;
                            arrayList7.add(z77Var);
                            long E0 = z77.E0(z77Var.k);
                            arrayList3 = (ArrayList) bm6Var16.f(E0);
                            if (arrayList3 != null) {
                                i15 = i25;
                                arrayList3 = new ArrayList(1);
                            } else {
                                i15 = i25;
                            }
                            arrayList3.add(z77Var);
                            bm6Var16.k(E0, arrayList3);
                        } else {
                            long j10 = bncVar.chat_id;
                            if (j10 != 0) {
                                iqb iqbVar4 = (iqb) bm6Var21.f(j10);
                                if (iqbVar4 != null) {
                                }
                            }
                            bm6Var12 = bm6Var21;
                            z77 z77Var2 = new z77(gg7Var.currentAccount, facVar4, bm6Var20, bm6Var12, false, false);
                            bm6Var13 = bm6Var20;
                            arrayList7.add(z77Var2);
                            long E02 = z77.E0(z77Var2.k);
                            arrayList3 = (ArrayList) bm6Var16.f(E02);
                            if (arrayList3 != null) {
                            }
                            arrayList3.add(z77Var2);
                            bm6Var16.k(E02, arrayList3);
                        }
                        facVar3 = facVar5;
                    }
                    i23 = i15 + 1;
                    bm6Var20 = bm6Var13;
                    bm6Var21 = bm6Var12;
                    arrayList6 = arrayList8;
                    bm6Var15 = bm6Var22;
                }
                final ArrayList arrayList9 = arrayList6;
                bm6 bm6Var23 = bm6Var15;
                bm6 bm6Var24 = bm6Var21;
                bm6 bm6Var25 = bm6Var20;
                if (z8 || z4 || jArr2[0] == -1 || b4 != 0) {
                    bm6Var = bm6Var25;
                    fmdVar2 = fmdVar4;
                    bm6Var2 = bm6Var16;
                    sparseArray2 = sparseArray;
                    facVar = facVar3;
                    b = z11 ? 1 : 0;
                    i5 = i18;
                    bm6Var3 = bm6Var24;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    bm6Var4 = bm6Var23;
                    z6 = true;
                } else {
                    int m = gg7Var.getUserConfig().m(i19);
                    z6 = true;
                    int size2 = fmdVar4.dialogs.size() - 1;
                    fac facVar6 = null;
                    bm6 bm6Var26 = bm6Var16;
                    while (size2 >= 0 && facVar6 == null) {
                        qub qubVar = fmdVar4.dialogs.get(size2);
                        if (qubVar.pinned || qubVar.top_message == 0) {
                            i13 = m;
                            i14 = i19;
                        } else {
                            long n = nth.n(qubVar.peer);
                            i13 = m;
                            i14 = i19;
                            int i26 = 0;
                            bm6Var26 = bm6Var26;
                            while (i26 < fmdVar4.messages.size()) {
                                fac facVar7 = fmdVar4.messages.get(i26);
                                int i27 = i26;
                                bm6Var11 = bm6Var26;
                                if (facVar7.id == qubVar.top_message && facVar7.date != 0 && z77.E0(facVar7) == n) {
                                    facVar6 = facVar7;
                                    break;
                                } else {
                                    i26 = i27 + 1;
                                    bm6Var26 = bm6Var11;
                                }
                            }
                        }
                        bm6Var11 = bm6Var26;
                        size2--;
                        m = i13;
                        i19 = i14;
                        bm6Var26 = bm6Var11;
                    }
                    int i28 = m;
                    int i29 = i19;
                    bm6 bm6Var27 = bm6Var26;
                    fac facVar8 = facVar6 == null ? facVar3 : facVar6;
                    if (facVar8 == null || facVar8.id == jArr2[0]) {
                        SparseArray sparseArray6 = sparseArray;
                        fmdVar3 = fmdVar4;
                        i8 = Integer.MAX_VALUE;
                        facVar = facVar3;
                        b3 = z11 ? 1 : 0;
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                        i9 = i28;
                        i10 = 0;
                        sparseArray4 = sparseArray6;
                        j4 = 0;
                    } else {
                        int size3 = fmdVar4.dialogs.size() + i28;
                        int i30 = facVar8.id;
                        int i31 = facVar8.date;
                        long j11 = facVar8.peer_id.channel_id;
                        if (j11 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= fmdVar4.chats.size()) {
                                    i12 = size3;
                                    j7 = 0;
                                    break;
                                }
                                iqb iqbVar5 = fmdVar4.chats.get(i32);
                                int i33 = i32;
                                i12 = size3;
                                if (iqbVar5.id == j11) {
                                    j7 = iqbVar5.access_hash;
                                    break;
                                } else {
                                    i32 = i33 + 1;
                                    size3 = i12;
                                }
                            }
                            fmdVar3 = fmdVar4;
                            sparseArray4 = sparseArray;
                            facVar = facVar3;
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
                            bnc bncVar2 = facVar3.peer_id;
                            long j13 = bncVar2.chat_id;
                            if (j13 != 0) {
                                int i34 = 0;
                                while (true) {
                                    if (i34 >= fmdVar4.chats.size()) {
                                        i11 = i30;
                                        sparseArray5 = sparseArray;
                                        j6 = 0;
                                        break;
                                    }
                                    iqb iqbVar6 = fmdVar4.chats.get(i34);
                                    i11 = i30;
                                    sparseArray5 = sparseArray;
                                    if (iqbVar6.id == j13) {
                                        j6 = iqbVar6.access_hash;
                                        break;
                                    } else {
                                        i34++;
                                        sparseArray = sparseArray5;
                                        i30 = i11;
                                    }
                                }
                                fmdVar3 = fmdVar4;
                                i10 = i31;
                                sparseArray4 = sparseArray5;
                                facVar = facVar3;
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
                                long j15 = bncVar2.user_id;
                                if (j15 != 0) {
                                    int i36 = 0;
                                    while (true) {
                                        if (i36 >= fmdVar4.users.size()) {
                                            j5 = 0;
                                            break;
                                        }
                                        s8d s8dVar2 = fmdVar4.users.get(i36);
                                        if (s8dVar2.id == j15) {
                                            j5 = s8dVar2.access_hash;
                                            break;
                                        }
                                        i36++;
                                    }
                                    fmdVar3 = fmdVar4;
                                    sparseArray4 = sparseArray7;
                                    facVar = facVar3;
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
                                    fmdVar3 = fmdVar4;
                                    i10 = i31;
                                    sparseArray4 = sparseArray7;
                                    facVar = facVar3;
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
                    bm6Var = bm6Var25;
                    i5 = i18;
                    b = b3;
                    sparseArray2 = sparseArray4;
                    bm6Var3 = bm6Var24;
                    bm6Var2 = bm6Var27;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    bm6Var4 = bm6Var23;
                    fmdVar2 = fmdVar3;
                    gg7Var.getUserConfig().w(i29, i8, i10, j, j4, j2, j3);
                    i19 = i29;
                    gg7Var.getUserConfig().y(i19, i9);
                    gg7Var.getUserConfig().u(false);
                }
                final ArrayList arrayList10 = new ArrayList();
                final fmd fmdVar5 = fmdVar2;
                int i37 = 0;
                while (i37 < fmdVar5.dialogs.size()) {
                    qub qubVar2 = fmdVar5.dialogs.get(i37);
                    nth.w(qubVar2);
                    long j17 = qubVar2.id;
                    if (j17 == 0) {
                        i6 = i19;
                        concurrentHashMap5 = concurrentHashMap2;
                        b2 = b;
                        bm6Var10 = bm6Var4;
                        bm6Var8 = bm6Var2;
                        bm6Var9 = bm6Var3;
                        sparseArray3 = sparseArray2;
                    } else {
                        sparseArray3 = sparseArray2;
                        if (nth.B(j17) && sparseArray3 != null && sparseArray3.get((int) (qubVar2.id & 4294967295L)) == null) {
                            i6 = i19;
                            concurrentHashMap5 = concurrentHashMap2;
                            b2 = b;
                            bm6Var10 = bm6Var4;
                            bm6Var8 = bm6Var2;
                            bm6Var9 = bm6Var3;
                        } else {
                            long j18 = gg7Var.x2;
                            if (j18 != 0 && j18 == qubVar2.id) {
                                gg7Var.v2 = qubVar2;
                            }
                            if (qubVar2.last_message_date == 0) {
                                bm6Var8 = bm6Var2;
                                ArrayList arrayList11 = (ArrayList) bm6Var8.f(qubVar2.id);
                                if (arrayList11 != null) {
                                    int i38 = Integer.MIN_VALUE;
                                    for (int i39 = 0; i39 < arrayList11.size(); i39++) {
                                        z77 z77Var3 = (z77) arrayList11.get(i39);
                                        if (z77Var3 != null && (facVar2 = z77Var3.k) != null && (i7 = facVar2.date) > i38) {
                                            i38 = i7;
                                        }
                                    }
                                    if (i38 > Integer.MIN_VALUE) {
                                        qubVar2.last_message_date = i38;
                                    }
                                }
                            } else {
                                bm6Var8 = bm6Var2;
                            }
                            boolean x = nth.x(qubVar2);
                            long j19 = qubVar2.id;
                            if (x) {
                                bm6Var9 = bm6Var3;
                                iqb iqbVar7 = (iqb) bm6Var9.f(-j19);
                                if (iqbVar7 != null) {
                                    z7 = iqbVar7.megagroup;
                                    if (gd2.r0(iqbVar7)) {
                                        long j20 = gg7Var.x2;
                                        i6 = i19;
                                        if (j20 != 0) {
                                        }
                                        concurrentHashMap5 = concurrentHashMap2;
                                        b2 = b;
                                        bm6Var10 = bm6Var4;
                                    } else {
                                        i6 = i19;
                                    }
                                } else {
                                    i6 = i19;
                                    z7 = z6;
                                }
                                gg7Var.U0.put(-qubVar2.id, qubVar2.pts);
                                bm6Var10 = bm6Var4;
                                bm6Var10.k(qubVar2.id, qubVar2);
                                byte b6 = b;
                                if (z7 && b4 == b6 && ((qubVar2.read_outbox_max_id == 0 || qubVar2.read_inbox_max_id == 0) && qubVar2.top_message != 0)) {
                                    arrayList10.add(qubVar2);
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                Integer num = (Integer) concurrentHashMap5.get(Long.valueOf(qubVar2.id));
                                b2 = b6;
                                concurrentHashMap5.put(Long.valueOf(qubVar2.id), Integer.valueOf(Math.max((num != null ? 0 : num).intValue(), qubVar2.read_inbox_max_id)));
                                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar2.id));
                                concurrentHashMap.put(Long.valueOf(qubVar2.id), Integer.valueOf(Math.max((num2 != null ? 0 : num2).intValue(), qubVar2.read_outbox_max_id)));
                            } else {
                                i6 = i19;
                                bm6Var9 = bm6Var3;
                                if (!nth.y(j19) || (iqbVar = (iqb) bm6Var9.f(-qubVar2.id)) == null || (iqbVar.migrated_to == null && !gd2.r0(iqbVar))) {
                                    z7 = z6;
                                    bm6Var10 = bm6Var4;
                                    bm6Var10.k(qubVar2.id, qubVar2);
                                    byte b62 = b;
                                    if (z7) {
                                        arrayList10.add(qubVar2);
                                    }
                                    concurrentHashMap5 = concurrentHashMap2;
                                    Integer num3 = (Integer) concurrentHashMap5.get(Long.valueOf(qubVar2.id));
                                    b2 = b62;
                                    concurrentHashMap5.put(Long.valueOf(qubVar2.id), Integer.valueOf(Math.max((num3 != null ? 0 : num3).intValue(), qubVar2.read_inbox_max_id)));
                                    Integer num22 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar2.id));
                                    concurrentHashMap.put(Long.valueOf(qubVar2.id), Integer.valueOf(Math.max((num22 != null ? 0 : num22).intValue(), qubVar2.read_outbox_max_id)));
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                b2 = b;
                                bm6Var10 = bm6Var4;
                            }
                        }
                    }
                    i37++;
                    concurrentHashMap2 = concurrentHashMap5;
                    bm6Var2 = bm6Var8;
                    sparseArray2 = sparseArray3;
                    bm6Var4 = bm6Var10;
                    bm6Var3 = bm6Var9;
                    i19 = i6;
                    b = b2;
                }
                final int i40 = i19;
                ConcurrentHashMap concurrentHashMap10 = concurrentHashMap2;
                final bm6 bm6Var28 = bm6Var4;
                bm6 bm6Var29 = bm6Var2;
                final bm6 bm6Var30 = bm6Var3;
                if (z12) {
                    bm6Var5 = bm6Var29;
                } else {
                    sq5.T(fmdVar5.messages);
                    int i41 = 0;
                    while (i41 < fmdVar5.messages.size()) {
                        fac facVar9 = fmdVar5.messages.get(i41);
                        gac gacVar = facVar9.action;
                        if (gacVar instanceof wac) {
                            bm6Var6 = bm6Var;
                            s8d s8dVar3 = (s8d) bm6Var6.f(gacVar.user_id);
                            if (s8dVar3 != null && s8dVar3.bot) {
                                facVar9.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                facVar9.flags |= 64;
                            }
                        } else {
                            bm6Var6 = bm6Var;
                        }
                        gac gacVar2 = facVar9.action;
                        if ((gacVar2 instanceof ebc) || (gacVar2 instanceof oac)) {
                            concurrentHashMap3 = concurrentHashMap10;
                            bm6Var7 = bm6Var29;
                            bm6Var = bm6Var6;
                            facVar9.unread = false;
                            facVar9.media_unread = false;
                        } else {
                            if (facVar9.out) {
                                concurrentHashMap3 = concurrentHashMap10;
                                concurrentHashMap4 = concurrentHashMap;
                            } else {
                                concurrentHashMap4 = concurrentHashMap10;
                                concurrentHashMap3 = concurrentHashMap4;
                            }
                            Integer num4 = (Integer) concurrentHashMap4.get(Long.valueOf(facVar9.dialog_id));
                            if (num4 == null) {
                                bm6Var7 = bm6Var29;
                                bm6Var = bm6Var6;
                                num4 = Integer.valueOf(gg7Var.getMessagesStorage().W(facVar9.dialog_id, facVar9.out));
                                concurrentHashMap4.put(Long.valueOf(facVar9.dialog_id), num4);
                            } else {
                                bm6Var7 = bm6Var29;
                                bm6Var = bm6Var6;
                            }
                            facVar9.unread = num4.intValue() < facVar9.id ? z6 : false;
                        }
                        i41++;
                        bm6Var29 = bm6Var7;
                        concurrentHashMap10 = concurrentHashMap3;
                    }
                    bm6Var5 = bm6Var29;
                    gg7Var.getMessagesStorage().j1(fmdVar5, b4 == gg7Var.N4 ? 3 : 0);
                }
                if (b4 == gg7Var.M4) {
                    iqb iqbVar8 = fmdVar5.chats.get(0);
                    gg7Var.K0(iqbVar8.id);
                    pm.h3(new ib7(gg7Var, iqbVar8, (byte) 2));
                }
                final boolean z13 = z4;
                final boolean z14 = z12;
                final fac facVar10 = facVar;
                final bm6 bm6Var31 = bm6Var5;
                final int i42 = i5;
                pm.h3(new Runnable() { // from class: rd7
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
                        fmd fmdVar6;
                        long j21;
                        gg7 gg7Var2;
                        long j22;
                        ArrayList arrayList12;
                        gg7 gg7Var3;
                        h4c n4cVar;
                        SparseBooleanArray sparseBooleanArray2;
                        int i45;
                        int i46;
                        fmd fmdVar7;
                        int i47;
                        bm6 bm6Var32;
                        ArrayList arrayList13;
                        byte b9;
                        bm6 bm6Var33;
                        bm6 bm6Var34;
                        int i48;
                        int i49;
                        int i50;
                        ArrayList arrayList14;
                        int i51;
                        int i52;
                        bm6 bm6Var35;
                        gg7 gg7Var4 = gg7.this;
                        SparseBooleanArray sparseBooleanArray3 = gg7Var4.a2;
                        byte b10 = gg7Var4.M4;
                        byte b11 = gg7Var4.N4;
                        SparseBooleanArray sparseBooleanArray4 = gg7Var4.Z1;
                        bm6 bm6Var36 = gg7Var4.X;
                        ArrayList arrayList15 = gg7Var4.y;
                        bm6 bm6Var37 = gg7Var4.Y;
                        SparseArray sparseArray8 = gg7Var4.a0;
                        bm6 bm6Var38 = gg7Var4.W;
                        ecf ecfVar = gg7Var4.o4;
                        byte b12 = b4;
                        if (b12 == 4) {
                            gg7Var4.S = true;
                        } else {
                            fac facVar11 = facVar10;
                            if (facVar11 != null) {
                                gg7Var4.R = Math.min(gg7Var4.R, facVar11.date);
                            } else {
                                gg7Var4.R = TLObject.FLAG_31;
                            }
                        }
                        boolean z16 = z14;
                        fmd fmdVar8 = fmdVar5;
                        if (!z16) {
                            gg7Var4.n(fmdVar8.dialogs);
                            gg7Var4.getMediaDataController().N0();
                        }
                        gg7Var4.o4(fmdVar8.users, z16);
                        gg7Var4.h4(fmdVar8.chats, z16);
                        ArrayList arrayList16 = arrayList4;
                        if (arrayList16 != null) {
                            int i53 = 0;
                            while (i53 < arrayList16.size()) {
                                SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                                long j23 = ((t8d) arrayList16.get(i53)).id;
                                gg7Var4.g1.k(j23, (t8d) arrayList16.get(i53));
                                ecfVar.X(j23);
                                i53++;
                                sparseBooleanArray4 = sparseBooleanArray5;
                                bm6Var37 = bm6Var37;
                                arrayList16 = arrayList16;
                            }
                        }
                        SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                        bm6 bm6Var39 = bm6Var37;
                        ArrayList arrayList17 = arrayList9;
                        if (arrayList17 != null) {
                            for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList17.get(i54);
                                if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                    int i55 = encryptedChat2.layer;
                                    Typeface typeface = pm.a;
                                    if ((i55 & 65535) < 151) {
                                        gg7Var4.getSecretChatHelper().w(encryptedChat2, null);
                                    }
                                }
                                gg7Var4.k4(encryptedChat2, true);
                            }
                        }
                        boolean z17 = z13;
                        int i56 = i40;
                        if (!z17 && b12 != b11 && b12 != b10 && b12 != 4) {
                            gg7Var4.Y1.put(i56, false);
                        }
                        gg7Var4.W1 = true;
                        int i57 = (!z17 || arrayList15.isEmpty()) ? 0 : ((qub) c50.g(1, arrayList15)).last_message_date;
                        int i58 = 0;
                        int i59 = 0;
                        boolean z18 = false;
                        while (true) {
                            bm6 bm6Var40 = bm6Var28;
                            i43 = i58;
                            b7 = b10;
                            b8 = b11;
                            if (i59 >= bm6Var40.m()) {
                                break;
                            }
                            long j24 = bm6Var40.j(i59);
                            qub qubVar3 = (qub) bm6Var40.n(i59);
                            qub qubVar4 = (qub) bm6Var38.f(j24);
                            if (!z17 || qubVar4 == null) {
                                i45 = i59;
                            } else {
                                i45 = i59;
                                qubVar4.folder_id = qubVar3.folder_id;
                            }
                            if (!z17 || i57 == 0 || qubVar3.last_message_date >= i57) {
                                if (z16) {
                                    i46 = i57;
                                    fmdVar7 = fmdVar8;
                                } else {
                                    fmdVar7 = fmdVar8;
                                    i46 = i57;
                                    gg7Var4.getMediaDataController().D1(qubVar3.id, 0L, qubVar3.draft);
                                    if (qubVar3.draft instanceof tvb) {
                                        gg7Var4.getMediaDataController().V1(qubVar3.id, 0L, qubVar3.draft, null, false);
                                    }
                                }
                                int i60 = qubVar3.folder_id != i56 ? i43 + 1 : i43;
                                ArrayList arrayList18 = (ArrayList) bm6Var31.f(qubVar3.id);
                                if (qubVar4 == null) {
                                    bm6Var38.k(j24, qubVar3);
                                    bm6Var36.k(j24, arrayList18);
                                    if (arrayList18 != null) {
                                        int i61 = 0;
                                        while (i61 < arrayList18.size()) {
                                            z77 z77Var4 = (z77) arrayList18.get(i61);
                                            if (z77Var4 != null && z77Var4.k.peer_id.channel_id == 0) {
                                                sparseArray8.put(z77Var4.j1(), z77Var4);
                                                long j25 = z77Var4.k.random_id;
                                                if (j25 != 0) {
                                                    i52 = i56;
                                                    bm6Var35 = bm6Var39;
                                                    bm6Var35.k(j25, z77Var4);
                                                    i61++;
                                                    bm6Var39 = bm6Var35;
                                                    i56 = i52;
                                                }
                                            }
                                            i52 = i56;
                                            bm6Var35 = bm6Var39;
                                            i61++;
                                            bm6Var39 = bm6Var35;
                                            i56 = i52;
                                        }
                                    }
                                    i47 = i56;
                                    bm6Var32 = bm6Var39;
                                    if (ecfVar.z(j24)) {
                                        ecfVar.g(j24);
                                    }
                                    bm6Var33 = bm6Var36;
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    i58 = i60;
                                    z18 = true;
                                } else {
                                    i47 = i56;
                                    bm6Var32 = bm6Var39;
                                    if (!z16) {
                                        qubVar4.notify_settings = qubVar3.notify_settings;
                                    }
                                    qubVar4.pinned = qubVar3.pinned;
                                    qubVar4.pinnedNum = qubVar3.pinnedNum;
                                    ArrayList arrayList19 = (ArrayList) bm6Var36.f(j24);
                                    int i62 = 0;
                                    while (arrayList19 != null) {
                                        b9 = b12;
                                        if (i62 < arrayList19.size()) {
                                            if (arrayList19.get(i62) == null || !((z77) arrayList19.get(i62)).Z) {
                                                i62++;
                                                b12 = b9;
                                            }
                                        } else if (qubVar4.top_message <= 0) {
                                            bm6Var38.k(j24, qubVar3);
                                            bm6Var36.k(j24, arrayList18);
                                            int i63 = 0;
                                            while (i63 < arrayList19.size()) {
                                                z77 z77Var5 = (z77) arrayList19.get(i63);
                                                if (z77Var5 == null) {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                } else {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                    if (z77Var5.k.peer_id.channel_id == 0) {
                                                        sparseArray8.remove(z77Var5.j1());
                                                    }
                                                    long j26 = z77Var5.k.random_id;
                                                    if (j26 != 0) {
                                                        bm6Var32.l(j26);
                                                    }
                                                }
                                                i63 = i51 + 1;
                                                arrayList15 = arrayList14;
                                            }
                                            arrayList13 = arrayList15;
                                            if (arrayList18 != null) {
                                                int i64 = 0;
                                                while (i64 < arrayList18.size()) {
                                                    z77 z77Var6 = (z77) arrayList18.get(i64);
                                                    if (z77Var6 == null || z77Var6.k.peer_id.channel_id != 0) {
                                                        i49 = i64;
                                                    } else {
                                                        int i65 = 0;
                                                        while (true) {
                                                            if (i65 >= arrayList19.size()) {
                                                                i49 = i64;
                                                                break;
                                                            }
                                                            z77 z77Var7 = (z77) arrayList19.get(i65);
                                                            i49 = i64;
                                                            if (z77Var7 != null) {
                                                                i50 = i65;
                                                                if (z77Var7.j1() == z77Var6.j1()) {
                                                                    z77Var6.Z = z77Var7.Z;
                                                                    break;
                                                                }
                                                            } else {
                                                                i50 = i65;
                                                            }
                                                            i65 = i50 + 1;
                                                            i64 = i49;
                                                        }
                                                        sparseArray8.put(z77Var6.j1(), z77Var6);
                                                        long j27 = z77Var6.k.random_id;
                                                        if (j27 != 0) {
                                                            bm6Var32.k(j27, z77Var6);
                                                        }
                                                    }
                                                    i64 = i49 + 1;
                                                }
                                            }
                                            if (ecfVar.z(j24)) {
                                                ecfVar.g(j24);
                                            }
                                            bm6Var33 = bm6Var36;
                                            i58 = i60;
                                        }
                                        arrayList13 = arrayList15;
                                        break;
                                    }
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    if (qubVar3.top_message < qubVar4.top_message) {
                                        if ((arrayList19 == null) == (arrayList18 == null)) {
                                            if (arrayList19 != null) {
                                                if (arrayList18 != null) {
                                                }
                                            }
                                            bm6Var33 = bm6Var36;
                                            i58 = i60;
                                        }
                                    }
                                    bm6Var38.k(j24, qubVar3);
                                    bm6Var36.k(j24, arrayList18);
                                    if (arrayList19 != null) {
                                        for (int i66 = 0; i66 < arrayList19.size(); i66++) {
                                            z77 z77Var8 = (z77) arrayList19.get(i66);
                                            if (z77Var8 != null) {
                                                if (z77Var8.k.peer_id.channel_id == 0) {
                                                    sparseArray8.remove(z77Var8.j1());
                                                }
                                                long j28 = z77Var8.k.random_id;
                                                if (j28 != 0) {
                                                    bm6Var32.l(j28);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList18 != null) {
                                        int i67 = 0;
                                        while (i67 < arrayList18.size()) {
                                            z77 z77Var9 = (z77) arrayList18.get(i67);
                                            if (z77Var9 == null || z77Var9.k.peer_id.channel_id != 0) {
                                                bm6Var34 = bm6Var36;
                                                i48 = i67;
                                            } else {
                                                int i68 = 0;
                                                while (arrayList19 != null && i68 < arrayList19.size()) {
                                                    z77 z77Var10 = (z77) arrayList19.get(i68);
                                                    bm6Var34 = bm6Var36;
                                                    if (z77Var10 != null) {
                                                        i48 = i67;
                                                        if (z77Var10.j1() == z77Var9.j1()) {
                                                            z77Var9.Z = z77Var10.Z;
                                                            break;
                                                        }
                                                    } else {
                                                        i48 = i67;
                                                    }
                                                    i68++;
                                                    bm6Var36 = bm6Var34;
                                                    i67 = i48;
                                                }
                                                bm6Var34 = bm6Var36;
                                                i48 = i67;
                                                sparseArray8.put(z77Var9.j1(), z77Var9);
                                                long j29 = z77Var9.k.random_id;
                                                if (j29 != 0) {
                                                    bm6Var32.k(j29, z77Var9);
                                                }
                                            }
                                            i67 = i48 + 1;
                                            bm6Var36 = bm6Var34;
                                        }
                                    }
                                    bm6Var33 = bm6Var36;
                                    if (ecfVar.z(j24)) {
                                        ecfVar.g(j24);
                                    }
                                    i58 = i60;
                                }
                            } else {
                                i47 = i56;
                                bm6Var33 = bm6Var36;
                                i46 = i57;
                                fmdVar7 = fmdVar8;
                                bm6Var32 = bm6Var39;
                                i58 = i43;
                                arrayList13 = arrayList15;
                                b9 = b12;
                            }
                            i59 = i45 + 1;
                            arrayList15 = arrayList13;
                            b12 = b9;
                            b10 = b7;
                            b11 = b8;
                            bm6Var36 = bm6Var33;
                            fmdVar8 = fmdVar7;
                            i57 = i46;
                            bm6Var39 = bm6Var32;
                            i56 = i47;
                        }
                        int i69 = i56;
                        byte b13 = b12;
                        fmd fmdVar9 = fmdVar8;
                        long j30 = 0;
                        ArrayList arrayList20 = arrayList15;
                        arrayList20.clear();
                        int m2 = bm6Var38.m();
                        for (int i70 = 0; i70 < m2; i70++) {
                            qub qubVar5 = (qub) bm6Var38.n(i70);
                            if (gg7Var4.z0.h(qubVar5.id) < 0) {
                                arrayList20.add(qubVar5);
                            }
                        }
                        gg7Var4.m5(z17 ? bm6Var30 : null);
                        bm6 bm6Var41 = gg7Var4.getMediaDataController().x1;
                        int m3 = bm6Var41.m();
                        int i71 = 0;
                        while (i71 < m3) {
                            long j31 = j30;
                            svb svbVar = (svb) ((bm6) bm6Var41.n(i71)).f(j31);
                            if (svbVar != null) {
                                gg7Var4.j4(bm6Var41.j(i71), svbVar);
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
                            fmdVar6 = fmdVar9;
                        } else {
                            fmdVar6 = fmdVar9;
                            z15 = z19;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            sparseBooleanArray.put(i44, (fmdVar6.dialogs.size() == 0 || fmdVar6.dialogs.size() != i72) && b13 == 0);
                            if (i43 > 0 && i43 < 20 && i44 == 0) {
                                sparseBooleanArray.put(1, true);
                                if (gg7Var4.getUserConfig().g(i44)[0] == 2147483647L) {
                                    sparseBooleanArray2 = sparseBooleanArray3;
                                    sparseBooleanArray2.put(1, true);
                                    if (!z15) {
                                        sparseBooleanArray2.put(i44, (fmdVar6.dialogs.size() == 0 || fmdVar6.dialogs.size() != i72) && b13 == 0);
                                    }
                                }
                            }
                            sparseBooleanArray2 = sparseBooleanArray3;
                            if (!z15) {
                            }
                        }
                        int m4 = gg7Var4.getUserConfig().m(i44);
                        long[] g2 = gg7Var4.getUserConfig().g(i44);
                        if (!z15 && !z17 && m4 < 400) {
                            long j33 = g2[0];
                            if (j33 != -1 && j33 != 2147483647L) {
                                j21 = j32;
                                gg7Var4.g3(i44, 0, 100, false, null);
                                gg7Var4.getNotificationCenter().k(ws7.r, new Object[0]);
                                if (!z17) {
                                    gg7Var4.getUserConfig().N = i42;
                                    gg7Var4.getUserConfig().u(false);
                                    gg7Var4.c2 = false;
                                    gg7Var4.getNotificationCenter().k(ws7.R0, new Object[0]);
                                } else if (!z18 && b13 == gg7Var4.L4 && sparseBooleanArray.get(i44)) {
                                    gg7Var4.g3(i44, 0, i72, false, null);
                                }
                                int i73 = gg7Var4.getUserConfig().N;
                                int i74 = gg7Var4.getUserConfig().O;
                                long j34 = gg7Var4.getUserConfig().P;
                                long j35 = gg7Var4.getUserConfig().Q;
                                long j36 = gg7Var4.getUserConfig().R;
                                long j37 = gg7Var4.getUserConfig().S;
                                if (!gg7Var4.c2 || i73 == -1) {
                                    gg7Var2 = gg7Var4;
                                    j22 = j21;
                                } else {
                                    gg7Var4.c2 = true;
                                    j22 = j21;
                                    w9e w9eVar = new w9e();
                                    w9eVar.exclude_pinned = true;
                                    w9eVar.limit = 100;
                                    w9eVar.offset_id = i73;
                                    w9eVar.offset_date = i74;
                                    if (n21.a) {
                                        StringBuilder n2 = loa.n(i73, "start migrate with id ", " date ");
                                        gg7Var3 = gg7Var4;
                                        n2.append(rf6.D0().y0().format(i74 * 1000));
                                        qe4.b(n2.toString());
                                    } else {
                                        gg7Var3 = gg7Var4;
                                    }
                                    if (i73 == 0) {
                                        w9eVar.offset_peer = new p4c();
                                    } else {
                                        if (j36 != j22) {
                                            n4cVar = new j4c();
                                            w9eVar.offset_peer = n4cVar;
                                            n4cVar.channel_id = j36;
                                        } else if (j34 != j22) {
                                            n4cVar = new r4c();
                                            w9eVar.offset_peer = n4cVar;
                                            n4cVar.user_id = j34;
                                        } else {
                                            n4cVar = new n4c();
                                            w9eVar.offset_peer = n4cVar;
                                            n4cVar.chat_id = j35;
                                        }
                                        n4cVar.access_hash = j37;
                                    }
                                    gg7Var2 = gg7Var3;
                                    gg7Var3.getConnectionsManager().sendRequest(w9eVar, new jb7(gg7Var2, i73, (byte) 2));
                                }
                                arrayList12 = arrayList10;
                                if (!arrayList12.isEmpty()) {
                                    gg7Var2.r4(arrayList12, j22);
                                }
                                if (!gg7Var2.b2 && !gg7Var2.getUserConfig().x) {
                                    gg7Var2.b2 = true;
                                    gg7Var2.getConnectionsManager().sendRequest(new v9e(), new ja7(gg7Var2, (byte) 17));
                                }
                                if (fmdVar6.dialogs == null) {
                                    for (int i75 = 0; i75 < fmdVar6.dialogs.size(); i75++) {
                                        long j38 = fmdVar6.dialogs.get(i75).id;
                                        if (gg7Var2.z2(j38) || gg7Var2.G2(j38)) {
                                            gg7Var2.m4.o(0, -j38, true);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j21 = j32;
                        gg7Var4.getNotificationCenter().k(ws7.r, new Object[0]);
                        if (!z17) {
                        }
                        int i732 = gg7Var4.getUserConfig().N;
                        int i742 = gg7Var4.getUserConfig().O;
                        long j342 = gg7Var4.getUserConfig().P;
                        long j352 = gg7Var4.getUserConfig().Q;
                        long j362 = gg7Var4.getUserConfig().R;
                        long j372 = gg7Var4.getUserConfig().S;
                        if (gg7Var4.c2) {
                        }
                        gg7Var2 = gg7Var4;
                        j22 = j21;
                        arrayList12 = arrayList10;
                        if (!arrayList12.isEmpty()) {
                        }
                        if (!gg7Var2.b2) {
                            gg7Var2.b2 = true;
                            gg7Var2.getConnectionsManager().sendRequest(new v9e(), new ja7(gg7Var2, (byte) 17));
                        }
                        if (fmdVar6.dialogs == null) {
                        }
                    }
                });
            }
        });
    }

    public final void Y4(long j, int i, ArrayList arrayList, int i2, Boolean bool, y82 y82Var, x82 x82Var) {
        efe efeVar = new efe();
        efeVar.peer = n1(-j);
        if (i == 2 || arrayList.isEmpty()) {
            efeVar.available_reactions = new btb();
        } else if (i == 0) {
            efeVar.available_reactions = new atb();
        } else {
            ctb ctbVar = new ctb();
            efeVar.available_reactions = ctbVar;
            ctbVar.reactions.addAll(arrayList);
        }
        if (bool != null) {
            efeVar.flags |= 2;
            efeVar.paid_enabled = bool.booleanValue();
        }
        efeVar.flags |= 1;
        efeVar.reactions_limit = i2;
        getConnectionsManager().sendRequest(efeVar, new ds2(this, j, efeVar, x82Var, y82Var, (byte) 1));
        lqb P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof mqb) {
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
        d8e d8eVar;
        boolean z4;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        long B2;
        e2e e2eVar;
        boolean z6;
        NativeByteBuffer nativeByteBuffer6;
        NativeByteBuffer nativeByteBuffer7;
        long B3;
        i8e i8eVar;
        boolean z7;
        NativeByteBuffer nativeByteBuffer8;
        NativeByteBuffer nativeByteBuffer9;
        boolean z8;
        long B4;
        m8e m8eVar;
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
            if (j5 == 0 || !nth.y(j5)) {
                j4 = 0;
            } else {
                iqb O0 = O0(Long.valueOf(-j5));
                j4 = gd2.T(O0) ? O0.id : 0L;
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
                    c69 f = c69.f(this.currentAccount);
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
                            b69 b69Var = (b69) arrayList5.get(i7);
                            c2 = c3;
                            if (b69Var.h.contains(num2)) {
                                b69Var.h.remove(num2);
                                if (b69Var.a() <= 0) {
                                    arrayList5.remove(b69Var);
                                }
                                ws7.f(f.a).k(ws7.H1, new Object[0]);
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
                            z77 z77Var = (z77) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                            if (z77Var != null) {
                                z77Var.Z = true;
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
                    ws7 notificationCenter = getNotificationCenter();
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
                    notificationCenter.k(ws7.v, objArr);
                }
            }
            j3 = j4;
            ws7 notificationCenter2 = getNotificationCenter();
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
            notificationCenter2.k(ws7.v, objArr2);
        } else {
            i4 = i2;
            b = 3;
            j3 = tLMethod instanceof e2e ? ((e2e) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z9) {
            if (tLMethod instanceof m8e) {
                m8eVar = (m8e) tLMethod;
                B4 = j2;
                b2 = 1;
            } else {
                m8e m8eVar2 = new m8e();
                m8eVar2.id = arrayList3;
                m8eVar2.peer = n1(j5);
                try {
                    nativeByteBuffer9 = new NativeByteBuffer(m8eVar2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z7 = true;
                    nativeByteBuffer8 = null;
                }
                try {
                    nativeByteBuffer9.writeInt32(24);
                    nativeByteBuffer9.writeInt64(j5);
                    m8eVar2.serializeToStream(nativeByteBuffer9);
                    z8 = true;
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer8 = nativeByteBuffer9;
                    z7 = true;
                    qe4.g(e, z7);
                    nativeByteBuffer9 = nativeByteBuffer8;
                    z8 = z7;
                    B4 = getMessagesStorage().B(nativeByteBuffer9);
                    m8eVar = m8eVar2;
                    b2 = z8;
                    getConnectionsManager().sendRequest(m8eVar, new ma7(this, B4, b2));
                    return;
                }
                B4 = getMessagesStorage().B(nativeByteBuffer9);
                m8eVar = m8eVar2;
                b2 = z8;
            }
            getConnectionsManager().sendRequest(m8eVar, new ma7(this, B4, b2));
            return;
        }
        if (z10) {
            if (tLMethod instanceof i8e) {
                i8eVar = (i8e) tLMethod;
                B3 = j2;
            } else {
                i8e i8eVar2 = new i8e();
                i8eVar2.id = new ArrayList<>();
                i8eVar2.id = arrayList3;
                i8eVar2.shortcut_id = i4;
                try {
                    nativeByteBuffer7 = new NativeByteBuffer(i8eVar2.getObjectSize() + 16);
                    try {
                        nativeByteBuffer7.writeInt32(ws7.n1);
                        nativeByteBuffer7.writeInt64(j5);
                        nativeByteBuffer7.writeInt32(i4);
                        i8eVar2.serializeToStream(nativeByteBuffer7);
                    } catch (Exception e3) {
                        e = e3;
                        nativeByteBuffer6 = nativeByteBuffer7;
                        z6 = true;
                        qe4.g(e, z6);
                        nativeByteBuffer7 = nativeByteBuffer6;
                        B3 = getMessagesStorage().B(nativeByteBuffer7);
                        i8eVar = i8eVar2;
                        getConnectionsManager().sendRequest(i8eVar, new ma7(this, B3, (byte) 2));
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    z6 = true;
                    nativeByteBuffer6 = null;
                }
                B3 = getMessagesStorage().B(nativeByteBuffer7);
                i8eVar = i8eVar2;
            }
            getConnectionsManager().sendRequest(i8eVar, new ma7(this, B3, (byte) 2));
            return;
        }
        if (j3 != 0) {
            if (tLMethod != null) {
                e2eVar = (e2e) tLMethod;
                B2 = j2;
            } else {
                e2e e2eVar2 = new e2e();
                e2eVar2.id = arrayList3;
                e2eVar2.channel = j1(j3);
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(e2eVar2.getObjectSize() + 12);
                } catch (Exception e5) {
                    e = e5;
                    z4 = true;
                    nativeByteBuffer4 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(24);
                    nativeByteBuffer5.writeInt64(j5);
                    e2eVar2.serializeToStream(nativeByteBuffer5);
                } catch (Exception e6) {
                    e = e6;
                    nativeByteBuffer4 = nativeByteBuffer5;
                    z4 = true;
                    qe4.g(e, z4);
                    nativeByteBuffer5 = nativeByteBuffer4;
                    B2 = getMessagesStorage().B(nativeByteBuffer5);
                    e2eVar = e2eVar2;
                    getConnectionsManager().sendRequest(e2eVar, new db7(this, j3, B2, (byte) 0));
                    return;
                }
                B2 = getMessagesStorage().B(nativeByteBuffer5);
                e2eVar = e2eVar2;
            }
            getConnectionsManager().sendRequest(e2eVar, new db7(this, j3, B2, (byte) 0));
            return;
        }
        if (arrayList2 == null || encryptedChat == null || arrayList2.isEmpty()) {
            nativeByteBuffer = null;
        } else {
            nativeByteBuffer = null;
            getSecretChatHelper().t(encryptedChat, arrayList2, null);
        }
        if (tLMethod instanceof d8e) {
            d8eVar = (d8e) tLMethod;
            B = j2;
        } else {
            d8e d8eVar2 = new d8e();
            d8eVar2.id = arrayList3;
            d8eVar2.revoke = z;
            try {
                nativeByteBuffer3 = new NativeByteBuffer(d8eVar2.getObjectSize() + 12);
                try {
                    nativeByteBuffer3.writeInt32(24);
                    nativeByteBuffer3.writeInt64(j5);
                    d8eVar2.serializeToStream(nativeByteBuffer3);
                } catch (Exception e7) {
                    e = e7;
                    nativeByteBuffer2 = nativeByteBuffer3;
                    qe4.g(e, true);
                    nativeByteBuffer3 = nativeByteBuffer2;
                    B = getMessagesStorage().B(nativeByteBuffer3);
                    d8eVar = d8eVar2;
                    getConnectionsManager().sendRequest(d8eVar, new ma7(this, B, b));
                }
            } catch (Exception e8) {
                e = e8;
                nativeByteBuffer2 = nativeByteBuffer;
            }
            B = getMessagesStorage().B(nativeByteBuffer3);
            d8eVar = d8eVar2;
        }
        getConnectionsManager().sendRequest(d8eVar, new ma7(this, B, b));
    }

    public final void Z0() {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.r;
        wi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.n;
        wi7 messagesStorage3 = getMessagesStorage();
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
    /* JADX WARN: Type inference failed for: r10v12, types: [z77] */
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
    public final void Z3(final pnd pndVar, final int i, long j, final long j2, final int i2, final int i3, final int i4, final boolean z, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final boolean z2, final int i11, long j3, final int i12, final boolean z3, final int i13, final boolean z4, final boolean z6, final uze uzeVar) {
        long j4;
        long j5;
        boolean z7;
        boolean z8;
        bm6 bm6Var;
        bm6 bm6Var2;
        int i14;
        int i15;
        uze uzeVar2;
        gg7 gg7Var;
        bm6 bm6Var3;
        bm6 bm6Var4;
        long j6;
        int size;
        long j7;
        long j8;
        int i16;
        bm6 bm6Var5;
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
        bm6 bm6Var6;
        bm6 bm6Var7;
        long j9;
        final long j10;
        long s;
        ArrayList<fac> arrayList;
        gg7 gg7Var2 = this;
        pnd pndVar2 = pndVar;
        final long j11 = j;
        if (n21.a) {
            StringBuilder sb = new StringBuilder("processLoadedMessages size ");
            sb.append(pndVar2.messages.size());
            sb.append(" in chat ");
            sb.append(j11);
            sb.append(" topic_id ");
            sb.append(j3);
            sb.append(" count ");
            j4 = 0;
            os2.w(sb, i2, " max_id ", i3, " cache ");
            sb.append(z);
            sb.append(" guid ");
            sb.append(i5);
            sb.append(" load_type ");
            os2.w(sb, i10, " last_message_id ", i7, " index ");
            os2.w(sb, i12, " firstUnread ", i6, " unread_count ");
            os2.w(sb, i8, " last_date ", i9, " queryFromServer ");
            sb.append(z3);
            sb.append(" isTopic ");
            sb.append(z6);
            sb.append(" mode ");
            c50.q(i11, sb);
        } else {
            j4 = 0;
        }
        tze d = uze.d(uzeVar, "processLoadedMessages");
        if (i11 == 0 && (arrayList = pndVar2.messages) != null && !zo6.y("dialog_bar_replied", j11, gg7Var2.c4, false)) {
            int i20 = 0;
            while (true) {
                if (i20 >= arrayList.size()) {
                    break;
                }
                fac facVar = arrayList.get(i20);
                if (facVar != null && facVar.out && !(facVar instanceof whc) && facVar.peer_id != null && z77.E0(facVar) == j11) {
                    gg7Var2.x3(j11);
                    break;
                }
                i20++;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (pndVar2 instanceof qnd) {
            long j12 = -j11;
            if (i11 == 0 && j3 == j4) {
                LongSparseIntArray longSparseIntArray = gg7Var2.U0;
                if (longSparseIntArray.get(j12) == 0 && gg7Var2.getMessagesStorage().Q(j12) == 0) {
                    longSparseIntArray.put(j12, pndVar2.pts);
                    if (gg7Var2.w0.h(j12) < 0 || gg7Var2.v0.indexOfKey(j12) >= 0) {
                        j5 = j3;
                        z7 = true;
                        gg7Var2.K0(j12);
                    } else {
                        z7 = true;
                        j5 = j3;
                        L0(j12, 2, 0L, null);
                        gg7Var2 = this;
                    }
                    z8 = z7;
                    if (!z) {
                        sq5.T(pndVar2.messages);
                    }
                    boolean z12 = (i4 == 0 || i3 != 0) ? false : z7;
                    bm6Var = new bm6();
                    bm6Var2 = new bm6();
                    for (i14 = 0; i14 < pndVar2.users.size(); i14++) {
                        s8d s8dVar = pndVar2.users.get(i14);
                        u0(j11, s8dVar, pndVar2.messages);
                        bm6Var.k(s8dVar.id, s8dVar);
                    }
                    for (i15 = 0; i15 < pndVar2.chats.size(); i15++) {
                        iqb iqbVar = pndVar2.chats.get(i15);
                        u0(j11, iqbVar, pndVar2.messages);
                        bm6Var2.k(iqbVar.id, iqbVar);
                    }
                    bm6 bm6Var8 = gg7Var2.L1;
                    bm6 bm6Var9 = gg7Var2.K1;
                    bm6 bm6Var10 = gg7Var2.J1;
                    bm6 bm6Var11 = gg7Var2.I1;
                    bm6 bm6Var12 = gg7Var2.H1;
                    boolean z13 = z12;
                    boolean z14 = i11 == 1 ? !(i11 != 5 ? i11 != 9 ? i11 != 3 ? i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) bm6Var8.g(j11, 0L)).longValue() <= 60000 && !(z && z6)) : i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) bm6Var9.g(j5, 0L)).longValue() <= 60000 && !z) : SystemClock.elapsedRealtime() - ((Long) bm6Var10.g(j11, 0L)).longValue() <= 60000 : SystemClock.elapsedRealtime() - ((Long) bm6Var11.g(j5, 0L)).longValue() <= 60000) : SystemClock.elapsedRealtime() - ((Long) bm6Var12.g(j11, 0L)).longValue() > 60000;
                    if (nth.B(j11) && z && z14) {
                        if (i11 == 1) {
                            bm6Var12.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 5) {
                            bm6Var11.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 9) {
                            bm6Var10.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 3) {
                            bm6Var9.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 0) {
                            bm6Var8.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i11 == 1) {
                            int size2 = pndVar2.messages.size();
                            long j13 = 0;
                            for (int i21 = 0; i21 < size2; i21++) {
                                int i22 = pndVar2.messages.get(i21).id;
                                if (i22 >= 0) {
                                    j13 = cw6.s(cw6.s(cw6.s(j13, i22), r6.edit_date), r6.date);
                                }
                            }
                            j10 = j13;
                            bm6Var7 = bm6Var;
                            j9 = 0;
                        } else if (i11 == 0 || i11 == 3) {
                            bm6Var7 = bm6Var;
                            j9 = 0;
                            int size3 = pndVar2.messages.size();
                            long j14 = 0;
                            for (int i23 = 0; i23 < size3; i23++) {
                                fac facVar2 = pndVar2.messages.get(i23);
                                if (facVar2.id >= 0) {
                                    long s2 = cw6.s(cw6.s(j14, Math.abs(nth.n(facVar2.peer_id))), facVar2.id);
                                    if (facVar2.pinned) {
                                        s2 = cw6.s(s2, 1L);
                                    }
                                    int i24 = facVar2.date;
                                    if ((facVar2.flags & 32768) != 0) {
                                        i24 = facVar2.edit_date;
                                    }
                                    j14 = cw6.s(s2, i24);
                                }
                            }
                            j10 = j14;
                        } else if (i11 == 5) {
                            int size4 = pndVar2.messages.size();
                            int i25 = 0;
                            long j15 = 0;
                            while (i25 < size4) {
                                fac facVar3 = pndVar2.messages.get(i25);
                                int i26 = facVar3.id;
                                bm6 bm6Var13 = bm6Var;
                                if (i26 < 0) {
                                    s = j15;
                                } else {
                                    long s3 = cw6.s(j15, i26);
                                    s = (facVar3.flags & 32768) != 0 ? cw6.s(s3, facVar3.edit_date) : cw6.s(s3, 0L);
                                }
                                i25++;
                                j15 = s;
                                bm6Var = bm6Var13;
                            }
                            bm6Var7 = bm6Var;
                            j9 = 0;
                            j10 = j15;
                        } else {
                            bm6Var7 = bm6Var;
                            j9 = 0;
                            j10 = 0;
                        }
                        bm6Var4 = bm6Var2;
                        j6 = j9;
                        bm6Var3 = bm6Var7;
                        final long j16 = j5;
                        Runnable runnable = new Runnable() { // from class: ld7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i27 = i10;
                                boolean z15 = z3;
                                int i28 = i6;
                                gg7.this.k3(j11, j2, false, i2, (i27 == 2 && z15) ? i28 : i3, i4, false, 0, i5, i27, i7, i11, j16, i12, i28, i8, i9, z15, i13, true, z4, z6, uzeVar, j10);
                            }
                        };
                        gg7Var = this;
                        j11 = j11;
                        uzeVar2 = uzeVar;
                        pm.h3(runnable);
                        pndVar2 = pndVar;
                        if (pndVar2.messages.isEmpty()) {
                            return;
                        }
                    } else {
                        uzeVar2 = uzeVar;
                        gg7Var = gg7Var2;
                        bm6Var3 = bm6Var;
                        bm6Var4 = bm6Var2;
                        j6 = 0;
                    }
                    size = pndVar2.messages.size();
                    if (z) {
                        Long valueOf = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap = gg7Var.U;
                        Integer num2 = (Integer) concurrentHashMap.get(valueOf);
                        if (num2 == null) {
                            z10 = false;
                            num2 = Integer.valueOf(gg7Var.getMessagesStorage().W(j11, false));
                            concurrentHashMap.put(Long.valueOf(j11), num2);
                        } else {
                            z10 = false;
                        }
                        Long valueOf2 = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap2 = gg7Var.V;
                        Integer num3 = (Integer) concurrentHashMap2.get(valueOf2);
                        if (num3 == null) {
                            z11 = true;
                            num3 = Integer.valueOf(gg7Var.getMessagesStorage().W(j11, true));
                            concurrentHashMap2.put(Long.valueOf(j11), num3);
                        } else {
                            z11 = true;
                        }
                        for (?? r5 = z10; r5 < size; r5++) {
                            fac facVar4 = pndVar2.messages.get(r5);
                            if (i11 == 0) {
                                gac gacVar = facVar4.action;
                                num = num2;
                                if (gacVar instanceof wac) {
                                    bm6Var6 = bm6Var3;
                                    s8d s8dVar2 = (s8d) bm6Var6.f(gacVar.user_id);
                                    if (s8dVar2 != null && s8dVar2.bot) {
                                        facVar4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                        facVar4.flags |= 64;
                                    }
                                } else {
                                    bm6Var6 = bm6Var3;
                                }
                                gac gacVar2 = facVar4.action;
                                if ((gacVar2 instanceof ebc) || (gacVar2 instanceof oac)) {
                                    facVar4.unread = z10;
                                    facVar4.media_unread = z10;
                                } else if (j3 == j6) {
                                    facVar4.unread = (facVar4.out ? num3 : num).intValue() < facVar4.id ? z11 : z10;
                                } else {
                                    facVar4.unread = z11;
                                }
                            } else {
                                num = num2;
                                bm6Var6 = bm6Var3;
                            }
                            num2 = num;
                            bm6Var3 = bm6Var6;
                        }
                        bm6 bm6Var14 = bm6Var3;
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
                                bm6Var5 = bm6Var14;
                                i16 = i11;
                                b = 2;
                                z9 = z10;
                                if (i16 == i17) {
                                    px9 J1 = gg7Var.J1();
                                    boolean p = J1.p(pndVar2.messages);
                                    if (pndVar2 instanceof tnd) {
                                        if (!J1.q(pndVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    } else if (pndVar2 instanceof rnd) {
                                        if (!J1.q(pndVar2.messages.size(), j7, z9)) {
                                        }
                                        p = true;
                                    } else if (pndVar2 instanceof qnd) {
                                        if (!J1.q(pndVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    }
                                    if (p) {
                                        pm.h3(new lx9(J1, b));
                                    }
                                }
                            }
                        }
                        bm6Var5 = bm6Var14;
                        pnd pndVar3 = pndVar2;
                        z9 = z10;
                        long j17 = j11;
                        b = 2;
                        i17 = i19;
                        gg7Var.getMessagesStorage().n1(i10, i3, i11, j17, j3, pndVar3, z8);
                        pndVar2 = pndVar3;
                        j7 = j3;
                        i16 = i11;
                        j8 = j17;
                        if (i16 == i17) {
                        }
                    } else {
                        j7 = j3;
                        j8 = j11;
                        i16 = i11;
                        bm6Var5 = bm6Var3;
                        b = 2;
                        i17 = 3;
                        z9 = false;
                    }
                    if (z4 && nth.B(j8)) {
                        final pnd pndVar4 = pndVar2;
                        final gg7 gg7Var3 = gg7Var;
                        pm.h3(new Runnable() { // from class: md7
                            @Override // java.lang.Runnable
                            public final void run() {
                                gg7.this.getNotificationCenter().k(ws7.G, Integer.valueOf(i5), Integer.valueOf(pndVar4.messages.size()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i7));
                            }
                        });
                        return;
                    }
                    final gg7 gg7Var4 = gg7Var;
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    r10 = z9;
                    while (true) {
                        i18 = z9;
                        if (r10 < size) {
                            break;
                        }
                        fac facVar5 = pndVar2.messages.get(r10);
                        facVar5.dialog_id = j8;
                        byte b2 = b;
                        z77 z77Var = new z77(gg7Var4.currentAccount, facVar5, null, null, null, bm6Var5, bm6Var4, true, false, 0L, false, false, i16 == i17 ? 1 : i18, 0);
                        int i27 = i17;
                        z77Var.r1 = i16 != 1 ? i18 : 1;
                        arrayList2.add(z77Var);
                        if (z) {
                            if (facVar5.legacy && facVar5.layer < 240) {
                                arrayList3.add(Integer.valueOf(facVar5.id));
                            } else if ((z77.s1(facVar5) instanceof lgc) && z77.s1(facVar5).bytes != null) {
                                if (z77.s1(facVar5).bytes.length != 0 && (z77.s1(facVar5).bytes.length != 1 || z77.s1(facVar5).bytes[i18] >= 240)) {
                                    if (z77.s1(facVar5).bytes.length == 4) {
                                        byte[] bArr = z77.s1(facVar5).bytes;
                                        Pattern pattern = Utilities.a;
                                    }
                                }
                                if (!z77.q3(facVar5)) {
                                    arrayList3.add(Integer.valueOf(facVar5.id));
                                }
                            }
                            if (z77.s1(facVar5) instanceof ogc) {
                                if (!(z77.s1(facVar5).webpage instanceof jdd) || z77.s1(facVar5).webpage.date > gg7Var4.getConnectionsManager().getCurrentTime()) {
                                    if (z77.s1(facVar5).webpage instanceof TLRPC.TL_webPageUrlPending) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(z77.s1(facVar5).webpage.url);
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                            hashMap.put(z77.s1(facVar5).webpage.url, arrayList4);
                                        }
                                        arrayList4.add(z77Var);
                                    }
                                } else if (!z77.q3(facVar5)) {
                                    arrayList3.add(Integer.valueOf(facVar5.id));
                                }
                            }
                        }
                        pndVar2 = pndVar;
                        b = b2;
                        z9 = i18;
                        i17 = i27;
                        r10++;
                    }
                    gg7Var4.getFileLoader().m(arrayList2);
                    if (oia.o() == b) {
                        for (int i28 = i18; i28 < arrayList2.size(); i28++) {
                            ((z77) arrayList2.get(i28)).R();
                        }
                    }
                    if (n21.a) {
                        qe4.b("process time=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " count=" + arrayList2.size() + " for dialog  " + j8);
                    }
                    if (i16 != 9) {
                        Collections.sort(arrayList2, new ic6((byte) 21));
                        if (!arrayList2.isEmpty()) {
                            ((z77) c50.g(1, arrayList2)).k.welcomeTemplateFirst = true;
                            gg7Var4.M2.k(j8, arrayList2);
                        }
                    } else if (i16 == 1) {
                        Collections.sort(arrayList2, new ic6((byte) 22));
                    } else if (i16 == 5) {
                        Collections.sort(arrayList2, new ic6((byte) 23));
                        int i29 = i18;
                        while (i29 < arrayList2.size()) {
                            ?? r102 = (z77) arrayList2.get(i29);
                            if (r102.r4()) {
                                int i30 = r102.k.reply_to.reply_to_msg_id;
                                int i31 = i18;
                                while (true) {
                                    if (i31 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (i29 == i31 || arrayList2.get(i31) == r102 || ((z77) arrayList2.get(i31)).j1() != i30) {
                                        i31++;
                                        i18 = i18;
                                    } else {
                                        r102.C = (z77) arrayList2.get(i31);
                                        r102.m();
                                        gac gacVar3 = r102.k.action;
                                        if (gacVar3 instanceof scc) {
                                            r102.r0(null, null);
                                        } else if (gacVar3 instanceof kbc) {
                                            r102.n0(null);
                                        } else {
                                            r15 = i18;
                                            if (gacVar3 instanceof ncc) {
                                                r102.q0(null, r15);
                                            } else if (gacVar3 instanceof occ) {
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
                    uze.a(d);
                    final tze d2 = uze.d(uzeVar2, "processLoadedMessages: runOnUIThread");
                    final long j18 = j8;
                    final long j19 = j7;
                    final uze uzeVar3 = uzeVar2;
                    pm.h3(new Runnable() { // from class: nd7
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
                            final gg7 gg7Var5;
                            long j20;
                            long j21;
                            HashMap hashMap2;
                            zae zaeVar;
                            uze.a(d2);
                            uze uzeVar4 = uzeVar3;
                            tze d3 = uze.d(uzeVar4, "processLoadedMessages: post runOnUIThread");
                            pnd pndVar5 = pndVar;
                            ArrayList<s8d> arrayList5 = pndVar5.users;
                            gg7 gg7Var6 = gg7.this;
                            final boolean z15 = z;
                            gg7Var6.o4(arrayList5, z15);
                            gg7Var6.h4(pndVar5.chats, z15);
                            ArrayList<TLRPC.Document> arrayList6 = pndVar5.animatedEmoji;
                            final boolean z16 = z4;
                            if (arrayList6 != null && z16) {
                                en.g(gg7Var6.currentAccount).d(pndVar5.animatedEmoji);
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
                                    while (i39 < pndVar5.messages.size()) {
                                        fac facVar6 = pndVar5.messages.get(i39);
                                        char c4 = c3;
                                        if ((!facVar6.out || facVar6.from_scheduled) && (i34 = facVar6.id) > i38 && i34 < i32) {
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
                                ws7 notificationCenter = gg7Var6.getNotificationCenter();
                                Long valueOf3 = Long.valueOf(j22);
                                Integer valueOf4 = Integer.valueOf(arrayList7.size());
                                i35 = 1;
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf3;
                                objArr[1] = valueOf4;
                                objArr[c2] = Boolean.FALSE;
                                notificationCenter.k(ws7.t1, objArr);
                            } else {
                                i35 = 1;
                            }
                            boolean B = nth.B(j22);
                            final int i41 = i5;
                            final boolean z18 = z2;
                            final int i42 = i7;
                            final int i43 = i8;
                            final int i44 = i9;
                            final int i45 = i12;
                            final int i46 = i3;
                            final int i47 = i13;
                            if (B || i36 == 5) {
                                gg7Var5 = gg7Var6;
                                j20 = j22;
                                ws7 notificationCenter2 = gg7Var5.getNotificationCenter();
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
                                notificationCenter2.k(ws7.C, objArr2);
                            } else {
                                final tze d4 = uze.d(uzeVar4, "loadReplyMessagesForMessages");
                                cw6 mediaDataController = gg7Var6.getMediaDataController();
                                final int i48 = i;
                                final long j23 = j19;
                                final boolean z19 = z6;
                                gg7Var5 = gg7Var6;
                                Runnable runnable2 = new Runnable() { // from class: wd7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        uze.a(d4);
                                        gg7 gg7Var7 = gg7.this;
                                        boolean z20 = z16;
                                        int i49 = i41;
                                        boolean z21 = z15;
                                        boolean z22 = z18;
                                        int i50 = i42;
                                        if (!z20) {
                                            gg7Var7.getNotificationCenter().k(ws7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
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
                                        ne7 ne7Var = new ne7(gg7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                                        if (!z21 && i59 == 0) {
                                            final long j25 = j23;
                                            if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                                final wi7 messagesStorage = gg7Var7.getMessagesStorage();
                                                final se7 se7Var = new se7(gg7Var7, arrayList8, ne7Var, (byte) 0);
                                                final long e = messagesStorage.getUserConfig().e();
                                                messagesStorage.a.b(new Runnable() { // from class: ci7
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
                                                        wi7 wi7Var = wi7.this;
                                                        long j26 = j25;
                                                        rnd rndVar = new rnd();
                                                        try {
                                                            arrayList9 = new ArrayList();
                                                            arrayList10 = new ArrayList();
                                                            SQLiteDatabase sQLiteDatabase = wi7Var.b;
                                                            long j27 = j24;
                                                            if (j26 != 0) {
                                                                try {
                                                                    Locale locale = Locale.US;
                                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    sQLiteCursor2 = null;
                                                                    try {
                                                                        rndVar.messages.clear();
                                                                        wi7Var.p(e, true);
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        se7Var.a(rndVar);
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
                                                                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                        if (TLdeserialize == null) {
                                                                            byteBufferValue.reuse();
                                                                        } else {
                                                                            TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                            TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                            long j28 = e;
                                                                            if (j27 == j28) {
                                                                                TLdeserialize.out = true;
                                                                            }
                                                                            kvd.b(TLdeserialize, byteBufferValue, j28);
                                                                            byteBufferValue.reuse();
                                                                            z77.c6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                            TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                            TLdeserialize.dialog_id = j27;
                                                                            if (TLdeserialize.ttl == 0) {
                                                                                TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                            }
                                                                            rndVar.messages.add(TLdeserialize);
                                                                            wi7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                                        }
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    rndVar.messages.clear();
                                                                    wi7Var.p(e, true);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    se7Var.a(rndVar);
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
                                                                wi7Var.o0(arrayList9, rndVar.users, false);
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                wi7Var.T(TextUtils.join(",", arrayList10), rndVar.chats);
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            rndVar.messages.clear();
                                                            wi7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            se7Var.a(rndVar);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                        se7Var.a(rndVar);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        ne7Var.run();
                                    }
                                };
                                j20 = j22;
                                mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, uzeVar4);
                            }
                            ArrayList arrayList8 = arrayList3;
                            if (!arrayList8.isEmpty()) {
                                bm6 bm6Var15 = gg7Var5.M1;
                                if (!arrayList8.isEmpty()) {
                                    int i49 = i35;
                                    final boolean z20 = i36 == i49 ? i49 : 0;
                                    final ArrayList arrayList9 = new ArrayList();
                                    iqb O0 = nth.y(j20) ? gg7Var5.O0(Long.valueOf(-j20)) : null;
                                    ArrayList arrayList10 = (ArrayList) bm6Var15.f(j20);
                                    for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                                        Integer num4 = (Integer) arrayList8.get(i50);
                                        if (arrayList10 == null || !arrayList10.contains(num4)) {
                                            arrayList9.add(num4);
                                        }
                                    }
                                    if (!arrayList9.isEmpty()) {
                                        if (arrayList10 == null) {
                                            arrayList10 = zo6.s(bm6Var15, j20);
                                        }
                                        arrayList10.addAll(arrayList9);
                                        if (gd2.T(O0)) {
                                            u2e u2eVar = new u2e();
                                            u2eVar.channel = gg7.k1(O0);
                                            u2eVar.id = gg7.m1(arrayList9);
                                            zaeVar = u2eVar;
                                        } else {
                                            zae zaeVar2 = new zae();
                                            zaeVar2.id = gg7.m1(arrayList9);
                                            zaeVar = zaeVar2;
                                        }
                                        ConnectionsManager connectionsManager = gg7Var5.getConnectionsManager();
                                        final long j24 = j20;
                                        final gg7 gg7Var7 = gg7Var5;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: oe7
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, jxb jxbVar) {
                                                gg7 gg7Var8 = gg7.this;
                                                ConcurrentHashMap concurrentHashMap3 = gg7Var8.V;
                                                ConcurrentHashMap concurrentHashMap4 = gg7Var8.U;
                                                if (jxbVar != null) {
                                                    return;
                                                }
                                                pnd pndVar6 = (pnd) tLObject;
                                                bm6 bm6Var16 = new bm6();
                                                for (int i51 = 0; i51 < pndVar6.users.size(); i51++) {
                                                    s8d s8dVar3 = pndVar6.users.get(i51);
                                                    bm6Var16.k(s8dVar3.id, s8dVar3);
                                                }
                                                bm6 bm6Var17 = new bm6();
                                                for (int i52 = 0; i52 < pndVar6.chats.size(); i52++) {
                                                    iqb iqbVar2 = pndVar6.chats.get(i52);
                                                    bm6Var17.k(iqbVar2.id, iqbVar2);
                                                }
                                                long j25 = j24;
                                                Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                                if (num5 == null) {
                                                    num5 = Integer.valueOf(gg7Var8.getMessagesStorage().W(j25, false));
                                                    concurrentHashMap4.put(Long.valueOf(j25), num5);
                                                }
                                                Integer num6 = num5;
                                                Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                                boolean z21 = true;
                                                if (num7 == null) {
                                                    num7 = Integer.valueOf(gg7Var8.getMessagesStorage().W(j25, true));
                                                    concurrentHashMap3.put(Long.valueOf(j25), num7);
                                                }
                                                Integer num8 = num7;
                                                ArrayList arrayList11 = new ArrayList();
                                                int i53 = 0;
                                                while (true) {
                                                    int size5 = pndVar6.messages.size();
                                                    ArrayList<fac> arrayList12 = pndVar6.messages;
                                                    if (i53 >= size5) {
                                                        sq5.T(arrayList12);
                                                        gg7Var8.getMessagesStorage().n1(-1, 0, i36, j25, 0L, pndVar6, false);
                                                        pm.h3(new dd7(gg7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                                        return;
                                                    }
                                                    fac facVar7 = arrayList12.get(i53);
                                                    facVar7.dialog_id = j25;
                                                    if (!z20) {
                                                        facVar7.unread = (facVar7.out ? num8 : num6).intValue() < facVar7.id ? z21 : false;
                                                    }
                                                    ArrayList arrayList13 = arrayList11;
                                                    arrayList13.add(new z77(gg7Var8.currentAccount, facVar7, bm6Var16, bm6Var17, true, true));
                                                    i53++;
                                                    arrayList11 = arrayList13;
                                                    z21 = true;
                                                }
                                            }
                                        };
                                        j21 = j24;
                                        i36 = i36;
                                        connectionsManager.sendRequest(zaeVar, requestDelegate);
                                        hashMap2 = hashMap;
                                        if (!hashMap2.isEmpty()) {
                                            gg7Var5.t4(j21, hashMap2, i36);
                                        }
                                        uze.a(d3);
                                        uze.b(uzeVar4);
                                    }
                                }
                            }
                            j21 = j20;
                            hashMap2 = hashMap;
                            if (!hashMap2.isEmpty()) {
                            }
                            uze.a(d3);
                            uze.b(uzeVar4);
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
        bm6Var = new bm6();
        bm6Var2 = new bm6();
        while (i14 < pndVar2.users.size()) {
        }
        while (i15 < pndVar2.chats.size()) {
        }
        bm6 bm6Var82 = gg7Var2.L1;
        bm6 bm6Var92 = gg7Var2.K1;
        bm6 bm6Var102 = gg7Var2.J1;
        bm6 bm6Var112 = gg7Var2.I1;
        bm6 bm6Var122 = gg7Var2.H1;
        boolean z132 = z12;
        if (i11 == 1) {
        }
        if (nth.B(j11)) {
        }
        uzeVar2 = uzeVar;
        gg7Var = gg7Var2;
        bm6Var3 = bm6Var;
        bm6Var4 = bm6Var2;
        j6 = 0;
        size = pndVar2.messages.size();
        if (z) {
        }
        if (z4) {
        }
        final gg7 gg7Var42 = gg7Var;
        final ArrayList arrayList22 = new ArrayList();
        final ArrayList arrayList32 = new ArrayList();
        final HashMap hashMap2 = new HashMap();
        r10 = z9;
        while (true) {
            i18 = z9;
            if (r10 < size) {
            }
            pndVar2 = pndVar;
            b = b2;
            z9 = i18;
            i17 = i27;
            r10++;
        }
        gg7Var42.getFileLoader().m(arrayList22);
        if (oia.o() == b) {
        }
        if (n21.a) {
        }
        if (i16 != 9) {
        }
        uze.a(d);
        final tze d22 = uze.d(uzeVar2, "processLoadedMessages: runOnUIThread");
        final long j182 = j8;
        final long j192 = j7;
        final uze uzeVar32 = uzeVar2;
        pm.h3(new Runnable() { // from class: nd7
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
                final gg7 gg7Var5;
                long j20;
                long j21;
                HashMap hashMap22;
                zae zaeVar;
                uze.a(d22);
                uze uzeVar4 = uzeVar32;
                tze d3 = uze.d(uzeVar4, "processLoadedMessages: post runOnUIThread");
                pnd pndVar5 = pndVar;
                ArrayList<s8d> arrayList5 = pndVar5.users;
                gg7 gg7Var6 = gg7.this;
                final boolean z15 = z;
                gg7Var6.o4(arrayList5, z15);
                gg7Var6.h4(pndVar5.chats, z15);
                ArrayList<TLRPC.Document> arrayList6 = pndVar5.animatedEmoji;
                final boolean z16 = z4;
                if (arrayList6 != null && z16) {
                    en.g(gg7Var6.currentAccount).d(pndVar5.animatedEmoji);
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
                        while (i39 < pndVar5.messages.size()) {
                            fac facVar6 = pndVar5.messages.get(i39);
                            char c4 = c3;
                            if ((!facVar6.out || facVar6.from_scheduled) && (i34 = facVar6.id) > i38 && i34 < i32) {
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
                    ws7 notificationCenter = gg7Var6.getNotificationCenter();
                    Long valueOf3 = Long.valueOf(j22);
                    Integer valueOf4 = Integer.valueOf(arrayList7.size());
                    i35 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf3;
                    objArr[1] = valueOf4;
                    objArr[c2] = Boolean.FALSE;
                    notificationCenter.k(ws7.t1, objArr);
                } else {
                    i35 = 1;
                }
                boolean B = nth.B(j22);
                final int i41 = i5;
                final boolean z18 = z2;
                final int i42 = i7;
                final int i43 = i8;
                final int i44 = i9;
                final int i45 = i12;
                final int i46 = i3;
                final int i47 = i13;
                if (B || i36 == 5) {
                    gg7Var5 = gg7Var6;
                    j20 = j22;
                    ws7 notificationCenter2 = gg7Var5.getNotificationCenter();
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
                    notificationCenter2.k(ws7.C, objArr2);
                } else {
                    final tze d4 = uze.d(uzeVar4, "loadReplyMessagesForMessages");
                    cw6 mediaDataController = gg7Var6.getMediaDataController();
                    final int i48 = i;
                    final long j23 = j192;
                    final boolean z19 = z6;
                    gg7Var5 = gg7Var6;
                    Runnable runnable2 = new Runnable() { // from class: wd7
                        @Override // java.lang.Runnable
                        public final void run() {
                            uze.a(d4);
                            gg7 gg7Var7 = gg7.this;
                            boolean z20 = z16;
                            int i49 = i41;
                            boolean z21 = z15;
                            boolean z22 = z18;
                            int i50 = i42;
                            if (!z20) {
                                gg7Var7.getNotificationCenter().k(ws7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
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
                            ne7 ne7Var = new ne7(gg7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                            if (!z21 && i59 == 0) {
                                final long j25 = j23;
                                if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                    final wi7 messagesStorage = gg7Var7.getMessagesStorage();
                                    final se7 se7Var = new se7(gg7Var7, arrayList8, ne7Var, (byte) 0);
                                    final long e = messagesStorage.getUserConfig().e();
                                    messagesStorage.a.b(new Runnable() { // from class: ci7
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
                                            wi7 wi7Var = wi7.this;
                                            long j26 = j25;
                                            rnd rndVar = new rnd();
                                            try {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                                                long j27 = j24;
                                                if (j26 != 0) {
                                                    try {
                                                        Locale locale = Locale.US;
                                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        sQLiteCursor2 = null;
                                                        try {
                                                            rndVar.messages.clear();
                                                            wi7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            se7Var.a(rndVar);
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
                                                            fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            if (TLdeserialize == null) {
                                                                byteBufferValue.reuse();
                                                            } else {
                                                                TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                long j28 = e;
                                                                if (j27 == j28) {
                                                                    TLdeserialize.out = true;
                                                                }
                                                                kvd.b(TLdeserialize, byteBufferValue, j28);
                                                                byteBufferValue.reuse();
                                                                z77.c6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                TLdeserialize.dialog_id = j27;
                                                                if (TLdeserialize.ttl == 0) {
                                                                    TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                }
                                                                rndVar.messages.add(TLdeserialize);
                                                                wi7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        rndVar.messages.clear();
                                                        wi7Var.p(e, true);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        se7Var.a(rndVar);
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
                                                    wi7Var.o0(arrayList9, rndVar.users, false);
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    wi7Var.T(TextUtils.join(",", arrayList10), rndVar.chats);
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                rndVar.messages.clear();
                                                wi7Var.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                se7Var.a(rndVar);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                if (sQLiteCursor2 != null) {
                                                }
                                                throw th;
                                            }
                                            se7Var.a(rndVar);
                                        }
                                    });
                                    return;
                                }
                            }
                            ne7Var.run();
                        }
                    };
                    j20 = j22;
                    mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, uzeVar4);
                }
                ArrayList arrayList8 = arrayList32;
                if (!arrayList8.isEmpty()) {
                    bm6 bm6Var15 = gg7Var5.M1;
                    if (!arrayList8.isEmpty()) {
                        int i49 = i35;
                        final boolean z20 = i36 == i49 ? i49 : 0;
                        final ArrayList arrayList9 = new ArrayList();
                        iqb O0 = nth.y(j20) ? gg7Var5.O0(Long.valueOf(-j20)) : null;
                        ArrayList arrayList10 = (ArrayList) bm6Var15.f(j20);
                        for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                            Integer num4 = (Integer) arrayList8.get(i50);
                            if (arrayList10 == null || !arrayList10.contains(num4)) {
                                arrayList9.add(num4);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList10 == null) {
                                arrayList10 = zo6.s(bm6Var15, j20);
                            }
                            arrayList10.addAll(arrayList9);
                            if (gd2.T(O0)) {
                                u2e u2eVar = new u2e();
                                u2eVar.channel = gg7.k1(O0);
                                u2eVar.id = gg7.m1(arrayList9);
                                zaeVar = u2eVar;
                            } else {
                                zae zaeVar2 = new zae();
                                zaeVar2.id = gg7.m1(arrayList9);
                                zaeVar = zaeVar2;
                            }
                            ConnectionsManager connectionsManager = gg7Var5.getConnectionsManager();
                            final long j24 = j20;
                            final gg7 gg7Var7 = gg7Var5;
                            RequestDelegate requestDelegate = new RequestDelegate() { // from class: oe7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, jxb jxbVar) {
                                    gg7 gg7Var8 = gg7.this;
                                    ConcurrentHashMap concurrentHashMap3 = gg7Var8.V;
                                    ConcurrentHashMap concurrentHashMap4 = gg7Var8.U;
                                    if (jxbVar != null) {
                                        return;
                                    }
                                    pnd pndVar6 = (pnd) tLObject;
                                    bm6 bm6Var16 = new bm6();
                                    for (int i51 = 0; i51 < pndVar6.users.size(); i51++) {
                                        s8d s8dVar3 = pndVar6.users.get(i51);
                                        bm6Var16.k(s8dVar3.id, s8dVar3);
                                    }
                                    bm6 bm6Var17 = new bm6();
                                    for (int i52 = 0; i52 < pndVar6.chats.size(); i52++) {
                                        iqb iqbVar2 = pndVar6.chats.get(i52);
                                        bm6Var17.k(iqbVar2.id, iqbVar2);
                                    }
                                    long j25 = j24;
                                    Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                    if (num5 == null) {
                                        num5 = Integer.valueOf(gg7Var8.getMessagesStorage().W(j25, false));
                                        concurrentHashMap4.put(Long.valueOf(j25), num5);
                                    }
                                    Integer num6 = num5;
                                    Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                    boolean z21 = true;
                                    if (num7 == null) {
                                        num7 = Integer.valueOf(gg7Var8.getMessagesStorage().W(j25, true));
                                        concurrentHashMap3.put(Long.valueOf(j25), num7);
                                    }
                                    Integer num8 = num7;
                                    ArrayList arrayList11 = new ArrayList();
                                    int i53 = 0;
                                    while (true) {
                                        int size5 = pndVar6.messages.size();
                                        ArrayList<fac> arrayList12 = pndVar6.messages;
                                        if (i53 >= size5) {
                                            sq5.T(arrayList12);
                                            gg7Var8.getMessagesStorage().n1(-1, 0, i36, j25, 0L, pndVar6, false);
                                            pm.h3(new dd7(gg7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                            return;
                                        }
                                        fac facVar7 = arrayList12.get(i53);
                                        facVar7.dialog_id = j25;
                                        if (!z20) {
                                            facVar7.unread = (facVar7.out ? num8 : num6).intValue() < facVar7.id ? z21 : false;
                                        }
                                        ArrayList arrayList13 = arrayList11;
                                        arrayList13.add(new z77(gg7Var8.currentAccount, facVar7, bm6Var16, bm6Var17, true, true));
                                        i53++;
                                        arrayList11 = arrayList13;
                                        z21 = true;
                                    }
                                }
                            };
                            j21 = j24;
                            i36 = i36;
                            connectionsManager.sendRequest(zaeVar, requestDelegate);
                            hashMap22 = hashMap2;
                            if (!hashMap22.isEmpty()) {
                                gg7Var5.t4(j21, hashMap22, i36);
                            }
                            uze.a(d3);
                            uze.b(uzeVar4);
                        }
                    }
                }
                j21 = j20;
                hashMap22 = hashMap2;
                if (!hashMap22.isEmpty()) {
                }
                uze.a(d3);
                uze.b(uzeVar4);
            }
        });
    }

    public final void Z4(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        r8e r8eVar = new r8e();
        r8eVar.peer = n1(-j);
        r8eVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(r8eVar, new mc((byte) 0), new de7(this, j, eVar, r8eVar, z));
    }

    public final void a(long j, boolean z) {
        qub qubVar = (qub) this.W.f(j);
        if (qubVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, qubVar);
        } else {
            this.z0.k(j, qubVar);
            this.y.remove(qubVar);
            m5(null);
        }
        getNotificationCenter().k(ws7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new ab7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (hoa.n(this.currentAccount).a) {
            return;
        }
        p4(oia.e, oia.f);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        if (messagesStorage.r == 0) {
            f3();
            return;
        }
        if (z || !this.d2) {
            byte b = 1;
            this.d2 = true;
            dne dneVar = new dne();
            dneVar.pts = i;
            dneVar.date = i2;
            dneVar.qts = i3;
            if (this.e2) {
                dneVar.flags |= 1;
                if (a.n()) {
                    dneVar.pts_total_limit = 5000;
                } else {
                    dneVar.pts_total_limit = 1000;
                }
                this.e2 = false;
            }
            if (dneVar.date == 0) {
                dneVar.date = getConnectionsManager().getCurrentTime();
            }
            if (n21.a) {
                StringBuilder p = os2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                qe4.b(p.toString());
                qe4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(dneVar, new mr6(this, i2, i3, b));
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

    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a9, code lost:
    
        if (r5 == r15) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x06ad, code lost:
    
        if (r3 == r8) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0827, code lost:
    
        if (r4.id != r2.id) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x0c83, code lost:
    
        if (r0.getCallState() == 0) goto L553;
     */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x16ff  */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x1855  */
    /* JADX WARN: Removed duplicated region for block: B:1098:0x18e7  */
    /* JADX WARN: Removed duplicated region for block: B:1112:0x1946  */
    /* JADX WARN: Removed duplicated region for block: B:1114:0x1956  */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x195a  */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x1960  */
    /* JADX WARN: Removed duplicated region for block: B:1128:0x199c  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x19af  */
    /* JADX WARN: Removed duplicated region for block: B:1134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x1953  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0d6b  */
    /* JADX WARN: Removed duplicated region for block: B:999:0x16e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, bm6 bm6Var, int i2, LongSparseIntArray longSparseIntArray, bm6 bm6Var2, bm6 bm6Var3, ArrayList arrayList5, bm6 bm6Var4, bm6 bm6Var5, hm2 hm2Var, bm6 bm6Var6, boolean z, ArrayList arrayList6, ArrayList arrayList7, bm6 bm6Var7, bm6 bm6Var8, bm6 bm6Var9, ArrayList arrayList8) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        bm6 bm6Var10;
        boolean z3;
        bm6 bm6Var11;
        int i9;
        int i10;
        int i11;
        z77 z77Var;
        int i12;
        boolean z4;
        bm6 bm6Var12;
        int i13;
        int i14;
        long j;
        char c;
        boolean z6;
        int i15;
        int i16;
        int i17;
        int i18;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        ArrayList arrayList11;
        int i27;
        int i28;
        int i29;
        ConferenceCall conferenceCall;
        lqb P0;
        t8d t8dVar;
        xmb xmbVar;
        long j2;
        int i30;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        lqb P02;
        c2c c2cVar;
        int i31;
        ed2 i1;
        SharedPreferences.Editor editor;
        long j4;
        long j5;
        Boolean bool;
        Boolean bool2;
        s8d s8dVar;
        q9d q9dVar;
        boolean z10;
        int i32;
        long j6;
        ArrayList<sad> arrayList12;
        int i33;
        String str;
        gg7 gg7Var = this;
        ArrayList arrayList13 = arrayList;
        ArrayList arrayList14 = arrayList2;
        int i34 = ws7.z;
        int i35 = ws7.y;
        int i36 = ws7.l0;
        int i37 = ws7.o0;
        int i38 = ws7.G0;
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
                a2d a2dVar = (a2d) arrayList13.get(i40);
                int i42 = i34;
                if (a2dVar instanceof v4d) {
                    i15 = i35;
                    i16 = i36;
                    gg7Var.getMessagesStorage().a.b(new a27(gg7Var, (v4d) a2dVar, (byte) 7));
                } else {
                    i15 = i35;
                    i16 = i36;
                    int i43 = 5;
                    if (a2dVar instanceof c6d) {
                        c6d c6dVar = (c6d) a2dVar;
                        xpc xpcVar = c6dVar.key;
                        if (xpcVar == xpc.y) {
                            gg7Var.getContactsController().M(0, c6dVar.rules);
                        } else if (xpcVar == xpc.d) {
                            gg7Var.getContactsController().M(1, c6dVar.rules);
                        } else if (xpcVar == xpc.h) {
                            gg7Var.getContactsController().M(2, c6dVar.rules);
                        } else if (xpcVar == xpc.r) {
                            gg7Var.getContactsController().M(3, c6dVar.rules);
                        } else if (xpcVar == xpc.s) {
                            gg7Var.getContactsController().M(4, c6dVar.rules);
                        } else if (xpcVar == xpc.e) {
                            gg7Var.getContactsController().M(5, c6dVar.rules);
                        } else if (xpcVar == xpc.n) {
                            gg7Var.getContactsController().M(6, c6dVar.rules);
                        } else if (xpcVar == xpc.b) {
                            gg7Var.getContactsController().M(7, c6dVar.rules);
                        } else if (xpcVar == xpc.H) {
                            gg7Var.getContactsController().M(8, c6dVar.rules);
                        } else if (xpcVar == xpc.a) {
                            gg7Var.getContactsController().M(9, c6dVar.rules);
                        } else if (xpcVar == xpc.c) {
                            gg7Var.getContactsController().M(11, c6dVar.rules);
                        } else if (xpcVar == xpc.x) {
                            gg7Var.getContactsController().M(12, c6dVar.rules);
                        }
                    } else if (a2dVar instanceof f7d) {
                        ry4.c(gg7Var.currentAccount).h((f7d) a2dVar);
                    } else if (a2dVar instanceof g7d) {
                        ry4.c(gg7Var.currentAccount).i((g7d) a2dVar);
                    } else if (a2dVar instanceof i7d) {
                        qu0.g(gg7Var.currentAccount).q((i7d) a2dVar);
                    } else {
                        if (a2dVar instanceof w7d) {
                            w7d w7dVar = (w7d) a2dVar;
                            s8d b2 = gg7Var.b2(Long.valueOf(w7dVar.user_id));
                            t9d t9dVar = w7dVar.status;
                            if (t9dVar instanceof bad) {
                                t9dVar.expires = -100;
                            } else if (t9dVar instanceof x9d) {
                                t9dVar.expires = -101;
                            } else if (t9dVar instanceof v9d) {
                                t9dVar.expires = -102;
                            }
                            i17 = size;
                            if (b2 != null) {
                                b2.id = w7dVar.user_id;
                                b2.status = t9dVar;
                            }
                            ead eadVar = new ead();
                            eadVar.id = w7dVar.user_id;
                            eadVar.status = w7dVar.status;
                            arrayList16.add(eadVar);
                            if (w7dVar.user_id == gg7Var.getUserConfig().e()) {
                                gg7Var.getNotificationsController().Y(w7dVar.status.expires);
                            }
                        } else {
                            i17 = size;
                            if (a2dVar instanceof a5d) {
                                a5d a5dVar = (a5d) a2dVar;
                                l0b.t(gg7Var.currentAccount).a0(a5dVar.channel_id, nth.n(a5dVar.saved_peer_id), a5dVar.exception);
                            } else if (a2dVar instanceof s5d) {
                                gf2.e(gg7Var.currentAccount).m((s5d) a2dVar);
                            } else if (a2dVar instanceof t7d) {
                                t7d t7dVar = (t7d) a2dVar;
                                s8d b22 = gg7Var.b2(Long.valueOf(t7dVar.user_id));
                                if (b22 != null) {
                                    b22.id = t7dVar.user_id;
                                    b22.emoji_status = t7dVar.emoji_status;
                                    if (iif.D(b22)) {
                                        gg7Var.getNotificationCenter().k(ws7.v5, b22);
                                    }
                                }
                                ead eadVar2 = new ead();
                                eadVar2.id = t7dVar.user_id;
                                eadVar2.emoji_status = t7dVar.emoji_status;
                                arrayList15.add(eadVar2);
                            } else if (a2dVar instanceof u7d) {
                                u7d u7dVar = (u7d) a2dVar;
                                s8d b23 = gg7Var.b2(Long.valueOf(u7dVar.user_id));
                                if (b23 != null) {
                                    if (!iif.y(b23)) {
                                        b23.first_name = u7dVar.first_name;
                                        b23.last_name = u7dVar.last_name;
                                    }
                                    if (b23.usernames != null) {
                                        for (int i44 = 0; i44 < b23.usernames.size(); i44++) {
                                            sad sadVar = b23.usernames.get(i44);
                                            if (sadVar != null && !TextUtils.isEmpty(sadVar.username)) {
                                                gg7Var.e.remove(sadVar.username);
                                            }
                                        }
                                    }
                                    int i45 = 0;
                                    while (true) {
                                        int size2 = u7dVar.usernames.size();
                                        arrayList12 = u7dVar.usernames;
                                        if (i45 >= size2) {
                                            break;
                                        }
                                        String str2 = arrayList12.get(i45).username;
                                        if (!TextUtils.isEmpty(str2) && u7dVar.usernames.get(i45).active) {
                                            gg7Var.e.put(str2, b23);
                                        }
                                        i45++;
                                    }
                                    if (arrayList12 != null) {
                                        int size3 = arrayList12.size();
                                        i33 = 1;
                                        str = null;
                                        if (size3 > 1) {
                                            b23.username = null;
                                            b23.usernames = u7dVar.usernames;
                                        }
                                    } else {
                                        i33 = 1;
                                        str = null;
                                    }
                                    ArrayList<sad> arrayList17 = u7dVar.usernames;
                                    b23.username = (arrayList17 == null || arrayList17.size() != i33) ? str : u7dVar.usernames.get(0).username;
                                    b23.usernames.clear();
                                }
                                ead eadVar3 = new ead();
                                eadVar3.id = u7dVar.user_id;
                                eadVar3.first_name = u7dVar.first_name;
                                eadVar3.last_name = u7dVar.last_name;
                                ArrayList<sad> arrayList18 = u7dVar.usernames;
                                eadVar3.username = (arrayList18 == null || arrayList18.size() != 1) ? null : u7dVar.usernames.get(0).username;
                                arrayList15.add(eadVar3);
                            } else {
                                if (a2dVar instanceof s3d) {
                                    s3d s3dVar = (s3d) a2dVar;
                                    avb avbVar = s3dVar.peer;
                                    i18 = i17;
                                    i19 = i40;
                                    i20 = i37;
                                    i21 = i38;
                                    arrayList9 = arrayList15;
                                    i22 = i42;
                                    i23 = i15;
                                    i24 = i16;
                                    arrayList10 = arrayList16;
                                    if (!gg7Var.P3(avbVar instanceof bvb ? nth.n(((bvb) avbVar).peer) : 0L, s3dVar.pinned, null, -1L)) {
                                        gg7Var.getUserConfig().x(s3dVar.folder_id, false);
                                        gg7Var.getUserConfig().u(false);
                                        gg7Var.m3(s3dVar.folder_id);
                                    }
                                    i27 = i39;
                                } else {
                                    i18 = i17;
                                    arrayList9 = arrayList15;
                                    arrayList10 = arrayList16;
                                    i19 = i40;
                                    i20 = i37;
                                    i21 = i38;
                                    i22 = i42;
                                    i23 = i15;
                                    i24 = i16;
                                    byte b = 2;
                                    if (a2dVar instanceof x5d) {
                                        x5d x5dVar = (x5d) a2dVar;
                                        gg7Var.getUserConfig().x(x5dVar.folder_id, false);
                                        gg7Var.getUserConfig().u(false);
                                        if (x5dVar.order != null) {
                                            ArrayList arrayList19 = new ArrayList();
                                            ArrayList<avb> arrayList20 = x5dVar.order;
                                            int size4 = arrayList20.size();
                                            int i46 = 0;
                                            while (i46 < size4) {
                                                avb avbVar2 = arrayList20.get(i46);
                                                if (avbVar2 instanceof bvb) {
                                                    bnc bncVar = ((bvb) avbVar2).peer;
                                                    i32 = i39;
                                                    long j7 = bncVar.user_id;
                                                    if (j7 != 0) {
                                                        j6 = j7;
                                                    } else {
                                                        long j8 = bncVar.chat_id;
                                                        j6 = j8 != 0 ? -j8 : -bncVar.channel_id;
                                                    }
                                                } else {
                                                    i32 = i39;
                                                    j6 = 0;
                                                }
                                                i46 = emg.f(i46, 1, j6, arrayList19);
                                                i39 = i32;
                                            }
                                        }
                                        i25 = i39;
                                        gg7Var.m3(x5dVar.folder_id);
                                    } else {
                                        i25 = i39;
                                        if (a2dVar instanceof l5d) {
                                            l5d l5dVar = (l5d) a2dVar;
                                            long n = nth.n(l5dVar.peer);
                                            int i47 = l5dVar.story_id;
                                            thc thcVar = new thc();
                                            thcVar.id = -i47;
                                            thcVar.dialog_id = n;
                                            thcVar.peer_id = gg7Var.C1(n);
                                            thcVar.date = gg7Var.getConnectionsManager().getCurrentTime();
                                            s8d b24 = gg7Var.getMessagesController().b2(Long.valueOf(thcVar.dialog_id));
                                            if (b24 == null || !A1(gg7Var.currentAccount).getBoolean("EnableReactionsPreview", true)) {
                                                z10 = false;
                                                thcVar.message = rf6.Z(2131746054, new Object[0]);
                                            } else {
                                                p99 a = p99.e(l5dVar.reaction).a();
                                                if (a.f != null) {
                                                    thcVar.message = rf6.Z(2131746055, iif.j(b24), a.f);
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                    thcVar.message = rf6.Z(2131746054, new Object[0]);
                                                }
                                            }
                                            ArrayList arrayList21 = new ArrayList();
                                            z77 z77Var2 = new z77(gg7Var.currentAccount, thcVar, z10, z10);
                                            z77Var2.J = true;
                                            z77Var2.a = (byte) 1;
                                            if (b24 == null || iif.z(b24)) {
                                                z77Var2.c = rf6.L0(2131746053);
                                            } else {
                                                z77Var2.c = iif.j(b24);
                                            }
                                            arrayList21.add(z77Var2);
                                            gg7Var.getNotificationsController().N(arrayList21, true, false, null);
                                        } else if (a2dVar instanceof h7d) {
                                            h7d h7dVar = (h7d) a2dVar;
                                            boolean z11 = h7dVar.balance instanceof zxc;
                                            l0b.v(gg7Var.currentAccount, z11).j0(h7dVar.balance);
                                            l0b.v(gg7Var.currentAccount, z11).Q(false);
                                        } else {
                                            if (a2dVar instanceof s7d) {
                                                s7d s7dVar = (s7d) a2dVar;
                                                s8d b25 = gg7Var.b2(Long.valueOf(s7dVar.user_id));
                                                if (arrayList14 != null) {
                                                    for (int i48 = 0; i48 < arrayList14.size(); i48++) {
                                                        s8dVar = (s8d) arrayList14.get(i48);
                                                        if (s8dVar != null && s8dVar.id == s7dVar.user_id) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                s8dVar = null;
                                                if (s8dVar == null || (q9dVar = s8dVar.photo) == null) {
                                                    arrayList11 = arrayList9;
                                                } else {
                                                    if (b25 != null) {
                                                        b25.photo = q9dVar;
                                                    }
                                                    ead eadVar4 = new ead();
                                                    eadVar4.id = s8dVar.id;
                                                    eadVar4.photo = s8dVar.photo;
                                                    arrayList11 = arrayList9;
                                                    arrayList11.add(eadVar4);
                                                }
                                                if (iif.D(b25)) {
                                                    i26 = i24;
                                                    gg7Var.getNotificationCenter().k(i26, new Object[0]);
                                                } else {
                                                    i26 = i24;
                                                }
                                            } else {
                                                i26 = i24;
                                                arrayList11 = arrayList9;
                                                if (a2dVar instanceof v7d) {
                                                    v7d v7dVar = (v7d) a2dVar;
                                                    s8d b26 = gg7Var.b2(Long.valueOf(v7dVar.user_id));
                                                    if (b26 != null) {
                                                        b26.phone = v7dVar.phone;
                                                        Utilities.h.b(new nb7(gg7Var, b26, b));
                                                        if (iif.D(b26)) {
                                                            gg7Var.getNotificationCenter().k(i26, new Object[0]);
                                                        }
                                                    }
                                                    ead eadVar5 = new ead();
                                                    eadVar5.id = v7dVar.user_id;
                                                    eadVar5.phone = v7dVar.phone;
                                                    arrayList11.add(eadVar5);
                                                } else {
                                                    byte b3 = 18;
                                                    if (a2dVar instanceof m5d) {
                                                        m5d m5dVar = (m5d) a2dVar;
                                                        if (m5dVar.notify_settings instanceof lnc) {
                                                            i41 |= 32;
                                                            if (editor2 == null) {
                                                                editor2 = gg7Var.c4.edit();
                                                            }
                                                            SharedPreferences.Editor editor3 = editor2;
                                                            gg7Var.getConnectionsManager().getCurrentTime();
                                                            kjc kjcVar = m5dVar.peer;
                                                            if (kjcVar instanceof pjc) {
                                                                editor = editor3;
                                                                bnc bncVar2 = ((pjc) kjcVar).peer;
                                                                long j9 = bncVar2.user_id;
                                                                if (j9 != 0) {
                                                                    j4 = j9;
                                                                } else {
                                                                    long j10 = bncVar2.chat_id;
                                                                    j4 = j10 != 0 ? -j10 : -bncVar2.channel_id;
                                                                }
                                                                j5 = 0;
                                                            } else if (kjcVar instanceof ojc) {
                                                                ojc ojcVar = (ojc) kjcVar;
                                                                bnc bncVar3 = ojcVar.peer;
                                                                j4 = bncVar3.user_id;
                                                                if (j4 == 0) {
                                                                    long j11 = bncVar3.chat_id;
                                                                    j4 = j11 != 0 ? -j11 : -bncVar3.channel_id;
                                                                }
                                                                editor = editor3;
                                                                j5 = ojcVar.top_msg_id;
                                                            } else {
                                                                if (kjcVar instanceof mjc) {
                                                                    knc kncVar = m5dVar.notify_settings;
                                                                    if ((kncVar.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewGroup", kncVar.show_previews);
                                                                    }
                                                                    if ((m5dVar.notify_settings.flags & 4) != 0) {
                                                                        int i49 = gg7Var.c4.getInt("EnableGroup2", 0);
                                                                        int i50 = m5dVar.notify_settings.mute_until;
                                                                        if (i49 != i50) {
                                                                            editor3.putInt("EnableGroup2", i50);
                                                                            editor3.putBoolean("overwrite_group", true);
                                                                            pm.h3(new xa7(gg7Var, (byte) 16));
                                                                        }
                                                                    }
                                                                    editor = editor3;
                                                                    gg7Var.getNotificationsController().k0.a(m5dVar.notify_settings.android_sound, editor, 0L, 0L, 0);
                                                                } else {
                                                                    if (kjcVar instanceof qjc) {
                                                                        knc kncVar2 = m5dVar.notify_settings;
                                                                        if ((kncVar2.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewAll", kncVar2.show_previews);
                                                                        }
                                                                        int i51 = m5dVar.notify_settings.flags;
                                                                        Boolean valueOf = gg7Var.c4.contains("EnableAllStories") ? Boolean.valueOf(gg7Var.c4.getBoolean("EnableAllStories", true)) : null;
                                                                        Boolean valueOf2 = gg7Var.c4.contains("EnableHideStoriesSenders") ? Boolean.valueOf(gg7Var.c4.getBoolean("EnableHideStoriesSenders", true)) : null;
                                                                        knc kncVar3 = m5dVar.notify_settings;
                                                                        if ((kncVar3.flags & 64) != 0) {
                                                                            boolean z12 = !kncVar3.stories_muted;
                                                                            bool = Boolean.valueOf(z12);
                                                                            editor3.putBoolean("EnableAllStories", z12);
                                                                        } else {
                                                                            bool = null;
                                                                        }
                                                                        knc kncVar4 = m5dVar.notify_settings;
                                                                        if ((kncVar4.flags & 128) != 0) {
                                                                            boolean z13 = kncVar4.stories_hide_sender;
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
                                                                                gg7Var.getNotificationsController().k0.a(m5dVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                                if ((m5dVar.notify_settings.flags & 4) != 0) {
                                                                                    int i52 = gg7Var.c4.getInt("EnableAll2", 0);
                                                                                    int i53 = m5dVar.notify_settings.mute_until;
                                                                                    if (i52 != i53) {
                                                                                        editor3.putInt("EnableAll2", i53);
                                                                                        editor3.putBoolean("overwrite_private", true);
                                                                                        pm.h3(new xa7(gg7Var, (byte) 17));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        editor3.putBoolean("overwrite_stories", true);
                                                                        gg7Var.getNotificationsController().k0.a(m5dVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                        if ((m5dVar.notify_settings.flags & 4) != 0) {
                                                                        }
                                                                    } else if (kjcVar instanceof ljc) {
                                                                        knc kncVar5 = m5dVar.notify_settings;
                                                                        if ((kncVar5.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewChannel", kncVar5.show_previews);
                                                                        }
                                                                        if ((m5dVar.notify_settings.flags & 4) != 0) {
                                                                            int i54 = gg7Var.c4.getInt("EnableChannel2", 0);
                                                                            int i55 = m5dVar.notify_settings.mute_until;
                                                                            if (i54 != i55) {
                                                                                editor3.putInt("EnableChannel2", i55);
                                                                                editor3.putBoolean("overwrite_channel", true);
                                                                                pm.h3(new xa7(gg7Var, b3));
                                                                            }
                                                                        }
                                                                        editor = editor3;
                                                                        gg7Var.getNotificationsController().k0.a(m5dVar.notify_settings.android_sound, editor, 0L, 0L, 2);
                                                                    }
                                                                    editor = editor3;
                                                                }
                                                                wi7 messagesStorage = gg7Var.getMessagesStorage();
                                                                messagesStorage.a.b(new sg7(messagesStorage, (byte) 14));
                                                                editor2 = editor;
                                                            }
                                                            long j12 = j4;
                                                            jv7 jv7Var = gg7Var.getNotificationsController().k0;
                                                            knc kncVar6 = m5dVar.notify_settings;
                                                            jv7Var.getClass();
                                                            if (kncVar6 != null) {
                                                                Utilities.e.b(new k50((Object) jv7Var, j12, j5, (Object) kncVar6, (byte) 12));
                                                            }
                                                            wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                                                            messagesStorage2.a.b(new sg7(messagesStorage2, (byte) 14));
                                                            editor2 = editor;
                                                        }
                                                    } else if (a2dVar instanceof d7d) {
                                                        hoa.n(gg7Var.currentAccount).A((d7d) a2dVar);
                                                    } else if (a2dVar instanceof c5d) {
                                                        gg7Var.V1().b((c5d) a2dVar);
                                                    } else if (a2dVar instanceof d5d) {
                                                        gg7Var.V1().c((d5d) a2dVar);
                                                    } else {
                                                        if (a2dVar instanceof m2d) {
                                                            m2d m2dVar = (m2d) a2dVar;
                                                            qub qubVar = (qub) gg7Var.W.f(-m2dVar.channel_id);
                                                            iqb O0 = gg7Var.O0(Long.valueOf(m2dVar.channel_id));
                                                            if (O0 != null) {
                                                                if (qubVar == null && (O0 instanceof gtb) && !O0.left) {
                                                                    Utilities.d.b(new a27(gg7Var, m2dVar, b3));
                                                                } else if (gd2.r0(O0) && qubVar != null && !gg7Var.H2(qubVar.id)) {
                                                                    qub qubVar2 = gg7Var.v2;
                                                                    if (qubVar2 != null) {
                                                                        i16 = i26;
                                                                    } else {
                                                                        i16 = i26;
                                                                    }
                                                                    gg7Var.V(0, qubVar.id, false);
                                                                    if ((!(O0 instanceof htb) || O0.kicked) && (i1 = gg7Var.i1(O0.id, false, null)) != null) {
                                                                        i4d i4dVar = new i4d();
                                                                        i4dVar.peer = gg7Var.C1(-O0.id);
                                                                        ezb ezbVar = new ezb();
                                                                        i4dVar.call = ezbVar;
                                                                        tyb tybVar = i1.b;
                                                                        ezbVar.id = tybVar.id;
                                                                        ezbVar.access_hash = tybVar.access_hash;
                                                                        i1.p(ezbVar);
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(i4dVar.call);
                                                                        }
                                                                    }
                                                                }
                                                                i16 = i26;
                                                                if (!(O0 instanceof htb)) {
                                                                }
                                                                i4d i4dVar2 = new i4d();
                                                                i4dVar2.peer = gg7Var.C1(-O0.id);
                                                                ezb ezbVar2 = new ezb();
                                                                i4dVar2.call = ezbVar2;
                                                                tyb tybVar2 = i1.b;
                                                                ezbVar2.id = tybVar2.id;
                                                                ezbVar2.access_hash = tybVar2.access_hash;
                                                                i1.p(ezbVar2);
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                }
                                                            } else {
                                                                i16 = i26;
                                                            }
                                                            i30 = i25 | TLObject.FLAG_13;
                                                            gg7Var.h3(0, m2dVar.channel_id, true);
                                                        } else {
                                                            i16 = i26;
                                                            i27 = i25;
                                                            if (a2dVar instanceof w2d) {
                                                                w2d w2dVar = (w2d) a2dVar;
                                                                iqb O02 = gg7Var.O0(Long.valueOf(w2dVar.chat_id));
                                                                if (O02 != null && ((O02 instanceof ztb) || O02.kicked)) {
                                                                    ed2 i110 = gg7Var.i1(O02.id, false, null);
                                                                    if (i110 != null) {
                                                                        i4d i4dVar3 = new i4d();
                                                                        i4dVar3.peer = gg7Var.C1(-O02.id);
                                                                        ezb ezbVar3 = new ezb();
                                                                        i4dVar3.call = ezbVar3;
                                                                        tyb tybVar3 = i110.b;
                                                                        ezbVar3.id = tybVar3.id;
                                                                        ezbVar3.access_hash = tybVar3.access_hash;
                                                                        i110.p(ezbVar3);
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(i4dVar3.call);
                                                                        }
                                                                    }
                                                                    qub qubVar3 = (qub) gg7Var.W.f(-O02.id);
                                                                    if (qubVar3 != null) {
                                                                        i31 = 0;
                                                                        gg7Var.V(0, qubVar3.id, false);
                                                                        i30 = i27 | TLObject.FLAG_13;
                                                                        gg7Var.h3(i31, w2dVar.chat_id, true);
                                                                    }
                                                                }
                                                                i31 = 0;
                                                                i30 = i27 | TLObject.FLAG_13;
                                                                gg7Var.h3(i31, w2dVar.chat_id, true);
                                                            } else {
                                                                if (a2dVar instanceof x2d) {
                                                                    x2d x2dVar = (x2d) a2dVar;
                                                                    bnc bncVar4 = x2dVar.peer;
                                                                    long j13 = bncVar4.channel_id;
                                                                    if (j13 == 0) {
                                                                        j13 = bncVar4.chat_id;
                                                                    }
                                                                    iqb O03 = gg7Var.O0(Long.valueOf(j13));
                                                                    if (O03 != null) {
                                                                        O03.default_banned_rights = x2dVar.default_banned_rights;
                                                                        pm.h3(new ib7(gg7Var, O03, (byte) 1));
                                                                    }
                                                                } else if (a2dVar instanceof e2d) {
                                                                    e2d e2dVar = (e2d) a2dVar;
                                                                    gg7Var.getMediaDataController().n2(z77.G1(e2dVar.peer), e2dVar);
                                                                } else if (a2dVar instanceof j7d) {
                                                                    gg7Var.getMediaDataController().d1(0, false, true);
                                                                } else if (a2dVar instanceof k7d) {
                                                                    k7d k7dVar = (k7d) a2dVar;
                                                                    if (k7dVar.masks) {
                                                                        i43 = 1;
                                                                    } else if (!k7dVar.emojis) {
                                                                        i43 = 0;
                                                                    }
                                                                    gg7Var.getMediaDataController().T1(i43, k7dVar.order);
                                                                } else {
                                                                    boolean z14 = a2dVar instanceof t6d;
                                                                    if (z14) {
                                                                        gg7Var.getMediaDataController().Y0(true);
                                                                    } else if (z14) {
                                                                        gg7Var.getMediaDataController().c1(true);
                                                                    } else if (a2dVar instanceof x6d) {
                                                                        gg7Var.L1(0L, true);
                                                                    } else if (a2dVar instanceof b7d) {
                                                                        c.F(gg7Var.currentAccount).c0((b7d) a2dVar);
                                                                    } else if (a2dVar instanceof y7d) {
                                                                        c.F(gg7Var.currentAccount).d0((y7d) a2dVar);
                                                                    } else if (a2dVar instanceof z7d) {
                                                                        c.F(gg7Var.currentAccount).e0((z7d) a2dVar);
                                                                    } else if (a2dVar instanceof b8d) {
                                                                        c.F(gg7Var.currentAccount).g.p(((b8d) a2dVar).session);
                                                                    } else if (a2dVar instanceof e4d) {
                                                                        gg7Var.getMediaDataController().Z0(false, false, true, 2);
                                                                    } else if (a2dVar instanceof f3d) {
                                                                        gg7Var.getContactsController().l();
                                                                    } else if (a2dVar instanceof k5d) {
                                                                        gg7Var.getMediaDataController().b(((k5d) a2dVar).stickerset);
                                                                    } else if (a2dVar instanceof w6d) {
                                                                        gg7Var.e4.edit().putLong("lastGifLoadTime", 0L).commit();
                                                                    } else if (a2dVar instanceof u6d) {
                                                                        gg7Var.e4.edit().putLong("lastStickersLoadTime", 0L).commit();
                                                                    } else {
                                                                        if (a2dVar instanceof u3d) {
                                                                            u3d u3dVar = (u3d) a2dVar;
                                                                            bnc bncVar5 = u3dVar.peer;
                                                                            long j14 = bncVar5.user_id;
                                                                            if (j14 == 0) {
                                                                                long j15 = bncVar5.channel_id;
                                                                                j14 = j15 != 0 ? -j15 : -bncVar5.chat_id;
                                                                            }
                                                                            long j16 = j14;
                                                                            bnc bncVar6 = u3dVar.saved_peer_id;
                                                                            long n2 = bncVar6 != null ? nth.n(bncVar6) : u3dVar.top_msg_id;
                                                                            gg7Var.getMediaDataController().D1(j16, n2, u3dVar.draft);
                                                                            gg7Var.getMediaDataController().V1(j16, n2, u3dVar.draft, null, true);
                                                                            i29 = i23;
                                                                            i28 = i21;
                                                                            z2 = true;
                                                                        } else if (a2dVar instanceof l7d) {
                                                                            gg7Var.S1().h0(((l7d) a2dVar).stealth_mode);
                                                                        } else if (a2dVar instanceof k6d) {
                                                                            gg7Var.getMediaDataController().g1(false, false);
                                                                        } else if (a2dVar instanceof j6d) {
                                                                            gg7Var.getMediaDataController().g1(true, false);
                                                                        } else if (a2dVar instanceof b5d) {
                                                                            b5d b5dVar = (b5d) a2dVar;
                                                                            gg7Var.getMediaDataController().k1(b5dVar.stickerset, b5dVar.emojis, b5dVar.masks);
                                                                        } else if (a2dVar instanceof y5d) {
                                                                            y5d y5dVar = (y5d) a2dVar;
                                                                            long j17 = -nth.n(y5dVar.peer);
                                                                            ArrayList h = gg7Var.m4.h(j17);
                                                                            h.remove(Integer.valueOf(y5dVar.topic_id));
                                                                            if (y5dVar.pinned) {
                                                                                h.add(0, Integer.valueOf(y5dVar.topic_id));
                                                                            }
                                                                            gg7Var.m4.a(j17, h, true);
                                                                        } else {
                                                                            boolean z15 = false;
                                                                            if (a2dVar instanceof z5d) {
                                                                                z5d z5dVar = (z5d) a2dVar;
                                                                                long n3 = nth.n(z5dVar.peer);
                                                                                ArrayList<Integer> arrayList22 = z5dVar.order;
                                                                                r5f r5fVar = gg7Var.m4;
                                                                                long j18 = -n3;
                                                                                if (arrayList22 != null) {
                                                                                    r5fVar.a(j18, arrayList22, true);
                                                                                } else {
                                                                                    r5fVar.getClass();
                                                                                    pm.h3(new lp2((Object) r5fVar, j18, z15, (byte) 6));
                                                                                }
                                                                            } else if (a2dVar instanceof x3d) {
                                                                                x3d x3dVar = (x3d) a2dVar;
                                                                                gg7Var.m4.s(nth.n(x3dVar.peer), x3dVar);
                                                                            } else if (a2dVar instanceof n4d) {
                                                                                n4d n4dVar = (n4d) a2dVar;
                                                                                ed2 ed2Var = (ed2) gg7Var.i1.f(n4dVar.call.id);
                                                                                if (ed2Var != null) {
                                                                                    ed2Var.q(n4dVar, false);
                                                                                }
                                                                                if (VoIPService.getSharedInstance() != null) {
                                                                                    VoIPService.getSharedInstance().onGroupCallParticipantsUpdate(n4dVar);
                                                                                }
                                                                            } else if (a2dVar instanceof i4d) {
                                                                                i4d i4dVar4 = (i4d) a2dVar;
                                                                                if (i4dVar4.live_story) {
                                                                                    gg7Var.getNotificationCenter().k(ws7.y2, Long.valueOf(nth.n(i4dVar4.peer)), i4dVar4.call);
                                                                                }
                                                                                ed2 ed2Var2 = (ed2) gg7Var.i1.f(i4dVar4.call.id);
                                                                                if (ed2Var2 != null) {
                                                                                    ed2Var2.p(i4dVar4.call);
                                                                                    iqb O04 = gg7Var.O0(Long.valueOf(ed2Var2.c));
                                                                                    if (O04 != null) {
                                                                                        O04.call_active = i4dVar4.call instanceof dzb;
                                                                                    }
                                                                                } else {
                                                                                    bnc bncVar7 = i4dVar4.peer;
                                                                                    if (bncVar7 != null && (P02 = gg7Var.P0((j3 = -nth.n(bncVar7)))) != null && ((c2cVar = P02.call) == null || c2cVar.id != i4dVar4.call.id)) {
                                                                                        gg7Var.h3(0, j3, true);
                                                                                    }
                                                                                }
                                                                                if (VoIPService.getSharedInstance() != null) {
                                                                                    VoIPService.getSharedInstance().onGroupCallUpdated(i4dVar4.call);
                                                                                }
                                                                            } else if (a2dVar instanceof u5d) {
                                                                                znc zncVar = ((u5d) a2dVar).phone_call;
                                                                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                                                                if (n21.a) {
                                                                                    qe4.b("Received call in update: " + zncVar);
                                                                                    qp8.r(zncVar.id, new StringBuilder("call id "));
                                                                                }
                                                                                VoIPDebugToSend voIPDebugToSend = gg7Var.k1;
                                                                                if (voIPDebugToSend != null && (zncVar instanceof koc)) {
                                                                                    koc kocVar = (koc) zncVar;
                                                                                    voIPDebugToSend.done(kocVar.id, kocVar.need_debug);
                                                                                }
                                                                                if (zncVar instanceof moc) {
                                                                                    if ((gg7Var.f3 / 1000) + zncVar.date >= gg7Var.getConnectionsManager().getCurrentTime()) {
                                                                                        if (bu7.c(a.b).a()) {
                                                                                            z7 = false;
                                                                                        } else if (!a.x && a.w) {
                                                                                            z7 = true;
                                                                                        } else if (n21.a) {
                                                                                            qe4.b("Ignoring incoming call because notifications are disabled in system");
                                                                                        }
                                                                                        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                                                                                        try {
                                                                                        } catch (Throwable th) {
                                                                                            qe4.f(th);
                                                                                        }
                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                            if (re.b(a.b, "android.permission.READ_PHONE_STATE") == 0) {
                                                                                                z9 = telephonyManager.getCallStateForSubscription() == 0;
                                                                                            }
                                                                                            z8 = true;
                                                                                            qe4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                            if (sharedInstance != null && VoIPService.callIShouldHavePutIntoIntent == null && z8) {
                                                                                                if (n21.a) {
                                                                                                    qp8.r(zncVar.id, new StringBuilder("Starting service for call "));
                                                                                                }
                                                                                                VoIPService.callIShouldHavePutIntoIntent = zncVar;
                                                                                                qe4.d("set VoIPService.callIShouldHavePutIntoIntent = " + zncVar);
                                                                                                Intent intent = new Intent(a.b, (Class<?>) VoIPService.class);
                                                                                                intent.putExtra("is_outgoing", false);
                                                                                                intent.putExtra("user_id", zncVar.participant_id == gg7Var.getUserConfig().e() ? zncVar.admin_id : zncVar.participant_id);
                                                                                                intent.putExtra("account", gg7Var.currentAccount);
                                                                                                intent.putExtra("notifications_disabled", z7);
                                                                                                try {
                                                                                                    int i56 = Build.VERSION.SDK_INT;
                                                                                                    if (i56 >= 33) {
                                                                                                        intent.putExtra("accept", true);
                                                                                                        VoIPPreNotificationService.show(a.b, intent, zncVar);
                                                                                                    } else if (z7 || i56 < 26) {
                                                                                                        a.b.startService(intent);
                                                                                                    } else {
                                                                                                        a.b.startForegroundService(intent);
                                                                                                    }
                                                                                                    if (a.x || !a.w) {
                                                                                                        gg7Var.f4 = true;
                                                                                                    }
                                                                                                } catch (Throwable th2) {
                                                                                                    qe4.f(th2);
                                                                                                }
                                                                                            } else if (sharedInstance != null || sharedInstance.getAccount() == gg7Var.currentAccount || sharedInstance.getUser() == null || sharedInstance.getUser().id != gg7Var.getUserConfig().e()) {
                                                                                                if (n21.a) {
                                                                                                    qe4.b("Auto-declining call " + zncVar.id + " because there's already active one");
                                                                                                }
                                                                                                rje rjeVar = new rje();
                                                                                                v4c v4cVar = new v4c();
                                                                                                rjeVar.peer = v4cVar;
                                                                                                v4cVar.access_hash = zncVar.access_hash;
                                                                                                v4cVar.id = zncVar.id;
                                                                                                rjeVar.reason = new boc();
                                                                                                qe4.d("discardCall " + rjeVar.reason);
                                                                                                gg7Var.getConnectionsManager().sendRequest(rjeVar, new ja7(gg7Var, (byte) 10));
                                                                                            }
                                                                                        }
                                                                                        z8 = z9;
                                                                                        qe4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                        if (sharedInstance != null) {
                                                                                        }
                                                                                        if (sharedInstance != null) {
                                                                                        }
                                                                                        if (n21.a) {
                                                                                        }
                                                                                        rje rjeVar2 = new rje();
                                                                                        v4c v4cVar2 = new v4c();
                                                                                        rjeVar2.peer = v4cVar2;
                                                                                        v4cVar2.access_hash = zncVar.access_hash;
                                                                                        v4cVar2.id = zncVar.id;
                                                                                        rjeVar2.reason = new boc();
                                                                                        qe4.d("discardCall " + rjeVar2.reason);
                                                                                        gg7Var.getConnectionsManager().sendRequest(rjeVar2, new ja7(gg7Var, (byte) 10));
                                                                                    } else if (n21.a) {
                                                                                        qe4.b("ignoring too old call");
                                                                                    }
                                                                                } else if (sharedInstance == null || sharedInstance.getAccount() != gg7Var.currentAccount || zncVar == null) {
                                                                                    if (zncVar instanceof koc) {
                                                                                        VoIPPreNotificationService.dismiss(a.b, false);
                                                                                    }
                                                                                    if (VoIPService.callIShouldHavePutIntoIntent != null) {
                                                                                        if (n21.a) {
                                                                                            qe4.b("Updated the call while the service is starting");
                                                                                        }
                                                                                        if (zncVar.id == VoIPService.callIShouldHavePutIntoIntent.id) {
                                                                                            if (zncVar instanceof koc) {
                                                                                                zncVar = null;
                                                                                            }
                                                                                            VoIPService.callIShouldHavePutIntoIntent = zncVar;
                                                                                            qe4.d("(2) set VoIPService.callIShouldHavePutIntoIntent = " + VoIPService.callIShouldHavePutIntoIntent);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    sharedInstance.onCallUpdated(zncVar);
                                                                                }
                                                                            } else if (a2dVar instanceof t3d) {
                                                                                t3d t3dVar = (t3d) a2dVar;
                                                                                avb avbVar3 = t3dVar.peer;
                                                                                if (avbVar3 instanceof bvb) {
                                                                                    bnc bncVar8 = ((bvb) avbVar3).peer;
                                                                                    long j19 = bncVar8.user_id;
                                                                                    if (j19 != 0) {
                                                                                        j2 = j19;
                                                                                    } else {
                                                                                        long j20 = bncVar8.chat_id;
                                                                                        j2 = j20 != 0 ? -j20 : -bncVar8.channel_id;
                                                                                    }
                                                                                } else {
                                                                                    j2 = 0;
                                                                                }
                                                                                gg7Var.getMessagesStorage().M1(j2, t3dVar.unread);
                                                                                qub qubVar4 = (qub) gg7Var.W.f(j2);
                                                                                if (qubVar4 != null) {
                                                                                    boolean z16 = qubVar4.unread_mark;
                                                                                    boolean z17 = t3dVar.unread;
                                                                                    if (z16 != z17) {
                                                                                        qubVar4.unread_mark = z17;
                                                                                        if (qubVar4.unread_count == 0) {
                                                                                            gg7Var.s2(j2, 0L);
                                                                                        }
                                                                                        i30 = i27 | 256;
                                                                                        i41 |= 64;
                                                                                    }
                                                                                }
                                                                                i30 = i27;
                                                                            } else if (a2dVar instanceof w4d) {
                                                                                w4d w4dVar = (w4d) a2dVar;
                                                                                gg7Var.getNotificationCenter().k(ws7.h1, Long.valueOf(w4dVar.poll_id), w4dVar.poll, w4dVar.results);
                                                                            } else if (a2dVar instanceof r5d) {
                                                                                r5d r5dVar = (r5d) a2dVar;
                                                                                bnc bncVar9 = r5dVar.peer;
                                                                                gg7Var.K4(bncVar9 instanceof wnc ? bncVar9.user_id : -(bncVar9 instanceof unc ? bncVar9.chat_id : bncVar9.channel_id), r5dVar.settings);
                                                                            } else if (a2dVar instanceof q5d) {
                                                                                gg7Var.getNotificationCenter().k(ws7.k1, a2dVar);
                                                                            } else if (a2dVar instanceof y4d) {
                                                                                y4d y4dVar = (y4d) a2dVar;
                                                                                long G1 = z77.G1(y4dVar.peer);
                                                                                long A = l0b.t(gg7Var.currentAccount).A(y4dVar.msg_id, G1);
                                                                                if (A != 0) {
                                                                                    z77.g(gg7Var.currentAccount, y4dVar.reactions, (int) A, l0b.t(gg7Var.currentAccount).y(e0b.a(y4dVar.msg_id, G1), y4dVar.reactions), true);
                                                                                }
                                                                                gg7Var.getNotificationCenter().k(ws7.q1, Long.valueOf(G1), Integer.valueOf(y4dVar.msg_id), y4dVar.reactions);
                                                                            } else if (a2dVar instanceof u4d) {
                                                                                u4d u4dVar = (u4d) a2dVar;
                                                                                gg7Var.getNotificationCenter().k(ws7.r1, Long.valueOf(nth.n(u4dVar.peer)), Integer.valueOf(u4dVar.msg_id), u4dVar.extended_media);
                                                                            } else if (a2dVar instanceof p7d) {
                                                                                ave.I1(null, null, ((p7d) a2dVar).theme, gg7Var.currentAccount, true);
                                                                            } else if (a2dVar instanceof p3d) {
                                                                                gg7Var.n3(true, null);
                                                                            } else if (a2dVar instanceof q3d) {
                                                                                gg7Var.n3(true, null);
                                                                            } else if (a2dVar instanceof r3d) {
                                                                                gg7Var.n3(true, null);
                                                                            } else if (a2dVar instanceof s6d) {
                                                                                gg7Var.getNotificationCenter().k(ws7.E1, new Object[0]);
                                                                            } else if (a2dVar instanceof f8d) {
                                                                                gg7Var.getNotificationCenter().k(ws7.B1, Long.valueOf(((f8d) a2dVar).query_id));
                                                                            } else if (a2dVar instanceof d2d) {
                                                                                gg7Var.getMediaDataController().H0();
                                                                            } else if (a2dVar instanceof p4d) {
                                                                                p4d p4dVar = (p4d) a2dVar;
                                                                                pr0.b(gg7Var.currentAccount).a(nth.n(p4dVar.peer), p4dVar.query_id, p4dVar.result);
                                                                            } else if (a2dVar instanceof f2d) {
                                                                                f2d f2dVar = (f2d) a2dVar;
                                                                                gg7Var.getNotificationCenter().k(ws7.U2, Long.valueOf(f2dVar.bot_id), f2dVar.button);
                                                                            } else {
                                                                                if (a2dVar instanceof g2d) {
                                                                                    g2d g2dVar = (g2d) a2dVar;
                                                                                    t8d c2 = gg7Var.c2(g2dVar.bot_id);
                                                                                    if (c2 != null) {
                                                                                        c2.bot_profile_widget = g2dVar.widget;
                                                                                        gg7Var.getMessagesStorage().r2(c2, true);
                                                                                        i28 = i21;
                                                                                        gg7Var.getNotificationCenter().k(i28, Long.valueOf(g2dVar.bot_id), c2);
                                                                                    } else {
                                                                                        i28 = i21;
                                                                                    }
                                                                                } else {
                                                                                    i28 = i21;
                                                                                    if (a2dVar instanceof h2d) {
                                                                                        h2d h2dVar = (h2d) a2dVar;
                                                                                        t8d c22 = gg7Var.c2(h2dVar.bot_id);
                                                                                        if (c22 != null && (xmbVar = c22.bot_profile_widget) != null) {
                                                                                            xmbVar.chat_data = h2dVar.chat_data;
                                                                                            gg7Var.getMessagesStorage().r2(c22, true);
                                                                                        }
                                                                                        q9g.t(gg7Var.currentAccount, h2dVar.chat_data, h2dVar.bot_id);
                                                                                    } else if (a2dVar instanceof f6d) {
                                                                                        f6d f6dVar = (f6d) a2dVar;
                                                                                        i29 = i23;
                                                                                        gg7Var.getNotificationCenter().k(i29, Long.valueOf(-f6dVar.channel_id), Integer.valueOf(f6dVar.top_msg_id), Integer.valueOf(f6dVar.read_max_id), 0);
                                                                                        if (f6dVar.broadcast_id != 0) {
                                                                                            gg7Var.getMessagesStorage().l2(f6dVar.read_max_id, 0, f6dVar.broadcast_id, f6dVar.broadcast_post);
                                                                                            gg7Var.getNotificationCenter().k(ws7.A, Long.valueOf(f6dVar.broadcast_id), Integer.valueOf(f6dVar.broadcast_post), Integer.valueOf(f6dVar.read_max_id));
                                                                                        }
                                                                                    } else {
                                                                                        i29 = i23;
                                                                                        if (a2dVar instanceof g6d) {
                                                                                            g6d g6dVar = (g6d) a2dVar;
                                                                                            gg7Var.getNotificationCenter().k(i29, Long.valueOf(-g6dVar.channel_id), Integer.valueOf(g6dVar.top_msg_id), 0, Integer.valueOf(g6dVar.read_max_id));
                                                                                        } else if (a2dVar instanceof p6d) {
                                                                                            p6d p6dVar = (p6d) a2dVar;
                                                                                            gg7Var.getNotificationCenter().k(i22, Long.valueOf(-p6dVar.channel_id), Long.valueOf(nth.n(p6dVar.saved_peer_id)), Integer.valueOf(p6dVar.read_max_id), 0);
                                                                                            gg7Var.getMessagesStorage().l2(p6dVar.read_max_id, 0, p6dVar.channel_id, nth.n(p6dVar.saved_peer_id));
                                                                                        } else {
                                                                                            if (a2dVar instanceof q6d) {
                                                                                                q6d q6dVar = (q6d) a2dVar;
                                                                                                gg7Var.getNotificationCenter().k(i22, Long.valueOf(-q6dVar.channel_id), Long.valueOf(nth.n(q6dVar.saved_peer_id)), 0, Integer.valueOf(q6dVar.read_max_id));
                                                                                            } else if (a2dVar instanceof p5d) {
                                                                                                p5d p5dVar = (p5d) a2dVar;
                                                                                                long G12 = z77.G1(p5dVar.peer);
                                                                                                if (G12 > 0) {
                                                                                                    t8d c23 = gg7Var.c2(G12);
                                                                                                    if (c23 != null) {
                                                                                                        int i57 = p5dVar.ttl_period;
                                                                                                        c23.ttl_period = i57;
                                                                                                        int i58 = c23.flags;
                                                                                                        if (i57 == 0) {
                                                                                                            c23.flags = i58 & (-16385);
                                                                                                        } else {
                                                                                                            c23.flags = i58 | TLObject.FLAG_14;
                                                                                                        }
                                                                                                    }
                                                                                                    t8dVar = c23;
                                                                                                    P0 = null;
                                                                                                } else {
                                                                                                    P0 = gg7Var.P0(-G12);
                                                                                                    if (P0 != null) {
                                                                                                        int i59 = p5dVar.ttl_period;
                                                                                                        P0.ttl_period = i59;
                                                                                                        boolean z18 = P0 instanceof mqb;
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
                                                                                                    t8dVar = null;
                                                                                                }
                                                                                                if (P0 != null) {
                                                                                                    ws7 notificationCenter = gg7Var.getNotificationCenter();
                                                                                                    int i61 = ws7.V;
                                                                                                    Boolean bool3 = Boolean.FALSE;
                                                                                                    notificationCenter.k(i61, P0, 0, bool3, bool3);
                                                                                                    gg7Var.getMessagesStorage().U1(P0, false);
                                                                                                } else if (t8dVar != null) {
                                                                                                    gg7Var.getNotificationCenter().k(i28, Long.valueOf(G12), t8dVar);
                                                                                                    gg7Var.getMessagesStorage().r2(t8dVar, false);
                                                                                                }
                                                                                                wi7 messagesStorage3 = gg7Var.getMessagesStorage();
                                                                                                messagesStorage3.a.b(new xg7(messagesStorage3, p5dVar.ttl_period, G12, (byte) 1));
                                                                                                qub qubVar5 = (qub) gg7Var.W.f(G12);
                                                                                                if (qubVar5 != null) {
                                                                                                    qubVar5.ttl_period = p5dVar.ttl_period;
                                                                                                    gg7Var.getNotificationCenter().k(2, 0);
                                                                                                }
                                                                                            } else if (a2dVar instanceof t5d) {
                                                                                                gg7Var.getMemberRequestsController().b((t5d) a2dVar);
                                                                                            } else if (a2dVar instanceof y6d) {
                                                                                                gg7Var.getMediaDataController().D0.g(true);
                                                                                            } else if (a2dVar instanceof q7d) {
                                                                                                q7d q7dVar = (q7d) a2dVar;
                                                                                                if (n21.a) {
                                                                                                    StringBuilder sb = new StringBuilder("Transcription update received, pending=");
                                                                                                    sb.append(q7dVar.pending);
                                                                                                    sb.append(" id=");
                                                                                                    sb.append(q7dVar.transcription_id);
                                                                                                    sb.append(" text=");
                                                                                                    dd8.q(q7dVar.text, sb);
                                                                                                }
                                                                                                if ((!q7dVar.pending || !TextUtils.isEmpty(q7dVar.text)) && (q7dVar.pending || !k9f.h(null, q7dVar.transcription_id, q7dVar.text))) {
                                                                                                    gg7Var.getMessagesStorage().i2(q7dVar.msg_id, nth.n(q7dVar.peer), q7dVar.transcription_id, q7dVar.text, !q7dVar.pending);
                                                                                                    gg7Var.getNotificationCenter().k(ws7.C1, null, Long.valueOf(q7dVar.transcription_id), q7dVar.text, null, Boolean.valueOf(!q7dVar.pending));
                                                                                                }
                                                                                            } else if (a2dVar instanceof a7d) {
                                                                                                a7d a7dVar = (a7d) a2dVar;
                                                                                                gg7Var.S1().t0(nth.n(a7dVar.peer), a7dVar.story_id, a7dVar.reaction);
                                                                                            } else if (a2dVar instanceof u2d) {
                                                                                                u2d u2dVar = (u2d) a2dVar;
                                                                                                lqb P03 = gg7Var.P0(u2dVar.channel_id);
                                                                                                if (P03 != null) {
                                                                                                    boolean z19 = P03.view_forum_as_messages;
                                                                                                    boolean z20 = u2dVar.enabled;
                                                                                                    if (z19 != z20) {
                                                                                                        P03.view_forum_as_messages = z20;
                                                                                                        int i62 = P03.flags2;
                                                                                                        if (z20) {
                                                                                                            P03.flags2 = i62 | 64;
                                                                                                        } else {
                                                                                                            P03.flags2 = i62 & (-65);
                                                                                                        }
                                                                                                        gg7Var.getMessagesStorage().U1(P03, false);
                                                                                                    }
                                                                                                } else {
                                                                                                    gg7Var.getMessagesController().h3(0, u2dVar.channel_id, true);
                                                                                                }
                                                                                                qub U0 = gg7Var.U0(-u2dVar.channel_id);
                                                                                                if (U0 != null) {
                                                                                                    boolean z21 = U0.view_forum_as_messages;
                                                                                                    boolean z22 = u2dVar.enabled;
                                                                                                    if (z21 != z22) {
                                                                                                        U0.view_forum_as_messages = z22;
                                                                                                        wi7 messagesStorage4 = gg7Var.getMessagesStorage();
                                                                                                        messagesStorage4.a.b(new sh7(messagesStorage4, -u2dVar.channel_id, u2dVar.enabled, (byte) 1));
                                                                                                    }
                                                                                                } else {
                                                                                                    wi7 messagesStorage5 = gg7Var.getMessagesStorage();
                                                                                                    messagesStorage5.a.b(new sh7(messagesStorage5, -u2dVar.channel_id, u2dVar.enabled, (byte) 1));
                                                                                                }
                                                                                            } else if ((a2dVar instanceof b6d) || (a2dVar instanceof v6d)) {
                                                                                                i22 = i22;
                                                                                                gg7Var.J1().h(a2dVar);
                                                                                            } else if (!c69.f(gg7Var.currentAccount).j(a2dVar, null, 0)) {
                                                                                                if (a2dVar instanceof n5d) {
                                                                                                    SharedPreferences.Editor edit = gg7Var.d4.edit();
                                                                                                    long currentTimeMillis = System.currentTimeMillis();
                                                                                                    gg7Var.T3 = currentTimeMillis;
                                                                                                    SharedPreferences.Editor putLong = edit.putLong("paidReactionsAnonymousTime", currentTimeMillis);
                                                                                                    long a2 = tbi.a(((n5d) a2dVar).privacy);
                                                                                                    gg7Var.U3 = Long.valueOf(a2);
                                                                                                    putLong.putLong("paidReactionsDialogId", a2).apply();
                                                                                                    gg7Var.l5 = false;
                                                                                                } else if (a2dVar instanceof l6d) {
                                                                                                    gg7Var.getNotificationCenter().k(ws7.S, a2dVar);
                                                                                                } else if (a2dVar instanceof g4d) {
                                                                                                    ir7.a(gg7Var.currentAccount, ((g4d) a2dVar).settings);
                                                                                                } else if (a2dVar instanceof j4d) {
                                                                                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                                                                                    if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                                                                                                        conferenceCall.applyUpdate(null, (j4d) a2dVar, true, null);
                                                                                                    }
                                                                                                } else if (a2dVar instanceof b3d) {
                                                                                                    b3d b3dVar = (b3d) a2dVar;
                                                                                                    i22 = i22;
                                                                                                    gg7Var.I5(b3dVar.chat_id, b3dVar.user_id, b3dVar.rank);
                                                                                                } else {
                                                                                                    i22 = i22;
                                                                                                    if (a2dVar instanceof b2d) {
                                                                                                        gg7Var.E0().a(((b2d) a2dVar).settings);
                                                                                                    } else if (a2dVar instanceof c2d) {
                                                                                                        td tdVar = gg7Var.p4;
                                                                                                        if (tdVar != null) {
                                                                                                            tdVar.a();
                                                                                                        }
                                                                                                    } else if (a2dVar instanceof d8d) {
                                                                                                        gg7Var.s((d8d) a2dVar);
                                                                                                    } else if (a2dVar instanceof c8d) {
                                                                                                        gg7Var.r((c8d) a2dVar);
                                                                                                    } else {
                                                                                                        a aVar = a.a;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i22 = i22;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i29 = i23;
                                                                            }
                                                                        }
                                                                        arrayList13 = arrayList;
                                                                        arrayList14 = arrayList2;
                                                                        arrayList15 = arrayList11;
                                                                        i38 = i28;
                                                                        i35 = i29;
                                                                        size = i18;
                                                                        i36 = i16;
                                                                        i34 = i22;
                                                                        i37 = i20;
                                                                        arrayList16 = arrayList10;
                                                                        i40 = i19 + 1;
                                                                        i39 = i27;
                                                                    }
                                                                }
                                                                i29 = i23;
                                                                i28 = i21;
                                                                arrayList13 = arrayList;
                                                                arrayList14 = arrayList2;
                                                                arrayList15 = arrayList11;
                                                                i38 = i28;
                                                                i35 = i29;
                                                                size = i18;
                                                                i36 = i16;
                                                                i34 = i22;
                                                                i37 = i20;
                                                                arrayList16 = arrayList10;
                                                                i40 = i19 + 1;
                                                                i39 = i27;
                                                            }
                                                        }
                                                        i27 = i30;
                                                        i29 = i23;
                                                        i28 = i21;
                                                        arrayList13 = arrayList;
                                                        arrayList14 = arrayList2;
                                                        arrayList15 = arrayList11;
                                                        i38 = i28;
                                                        i35 = i29;
                                                        size = i18;
                                                        i36 = i16;
                                                        i34 = i22;
                                                        i37 = i20;
                                                        arrayList16 = arrayList10;
                                                        i40 = i19 + 1;
                                                        i39 = i27;
                                                    }
                                                }
                                            }
                                            i16 = i26;
                                            i27 = i25;
                                            i29 = i23;
                                            i28 = i21;
                                            arrayList13 = arrayList;
                                            arrayList14 = arrayList2;
                                            arrayList15 = arrayList11;
                                            i38 = i28;
                                            i35 = i29;
                                            size = i18;
                                            i36 = i16;
                                            i34 = i22;
                                            i37 = i20;
                                            arrayList16 = arrayList10;
                                            i40 = i19 + 1;
                                            i39 = i27;
                                        }
                                    }
                                    i27 = i25;
                                }
                                i29 = i23;
                                i16 = i24;
                                i28 = i21;
                                arrayList11 = arrayList9;
                                arrayList13 = arrayList;
                                arrayList14 = arrayList2;
                                arrayList15 = arrayList11;
                                i38 = i28;
                                i35 = i29;
                                size = i18;
                                i36 = i16;
                                i34 = i22;
                                i37 = i20;
                                arrayList16 = arrayList10;
                                i40 = i19 + 1;
                                i39 = i27;
                            }
                        }
                        i18 = i17;
                        arrayList11 = arrayList15;
                        arrayList10 = arrayList16;
                        i19 = i40;
                        i27 = i39;
                        i20 = i37;
                        i28 = i38;
                        i22 = i42;
                        i29 = i15;
                        arrayList13 = arrayList;
                        arrayList14 = arrayList2;
                        arrayList15 = arrayList11;
                        i38 = i28;
                        i35 = i29;
                        size = i18;
                        i36 = i16;
                        i34 = i22;
                        i37 = i20;
                        arrayList16 = arrayList10;
                        i40 = i19 + 1;
                        i39 = i27;
                    }
                }
                arrayList10 = arrayList16;
                i18 = size;
                i19 = i40;
                i27 = i39;
                i20 = i37;
                i28 = i38;
                i22 = i42;
                i29 = i15;
                arrayList11 = arrayList15;
                arrayList13 = arrayList;
                arrayList14 = arrayList2;
                arrayList15 = arrayList11;
                i38 = i28;
                i35 = i29;
                size = i18;
                i36 = i16;
                i34 = i22;
                i37 = i20;
                arrayList16 = arrayList10;
                i40 = i19 + 1;
                i39 = i27;
            }
            ArrayList arrayList23 = arrayList15;
            ArrayList arrayList24 = arrayList16;
            i7 = i39;
            i3 = i37;
            i4 = i38;
            i5 = 3;
            i6 = 9;
            if (editor2 != null) {
                editor2.commit();
                z6 = false;
                gg7Var.getNotificationCenter().k(ws7.h0, new Object[0]);
            } else {
                z6 = false;
            }
            gg7Var.getMessagesStorage().s2(arrayList24, true);
            gg7Var.getMessagesStorage().s2(arrayList23, z6);
            i8 = i41;
        } else {
            i3 = i37;
            i4 = i38;
            i5 = 3;
            i6 = 9;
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
                fac facVar = (fac) obj;
                long G13 = z77.G1(facVar.peer_id);
                long G14 = z77.G1(facVar.from_id);
                t8d c24 = gg7Var.c2(G13);
                if (c24 != null) {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof hcc) {
                        if (((hcc) gacVar).new_value) {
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
                        ws7 notificationCenter2 = gg7Var.getNotificationCenter();
                        Object[] objArr = new Object[2];
                        objArr[0] = Long.valueOf(G13);
                        objArr[c] = c24;
                        notificationCenter2.k(i4, objArr);
                        gg7Var.getMessagesStorage().r2(c24, false);
                    }
                }
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            for (int i64 = 0; i64 < size6; i64++) {
                gg7Var.getMediaDataController().w0(((Long) arrayList4.get(i64)).longValue());
            }
        }
        if (bm6Var != null) {
            int m = bm6Var.m();
            for (int i65 = 0; i65 < m; i65++) {
                ed2 ed2Var3 = (ed2) gg7Var.j1.f(bm6Var.j(i65));
                if (ed2Var3 != null) {
                    gg7Var.getAccountInstance();
                    ed2Var3.r(i2, (ArrayList) bm6Var.n(i65));
                }
            }
        }
        if (longSparseIntArray != null) {
            int size7 = longSparseIntArray.size();
            for (int i66 = 0; i66 < size7; i66++) {
                zaa A2 = gg7Var.getSendMessagesHelper().A(longSparseIntArray.keyAt(i66));
                if (A2 != null) {
                    A2.b(longSparseIntArray.valueAt(i66));
                }
            }
        }
        if (bm6Var2 != null) {
            int i67 = 1;
            gg7Var.getNotificationCenter().k(ws7.y0, bm6Var2);
            int i68 = 0;
            for (int i69 = i5; i68 < i69; i69 = 3) {
                if (i68 == i67) {
                    bm6Var12 = gg7Var.E1;
                    i13 = 1;
                } else if (i68 == 2) {
                    bm6Var12 = gg7Var.G1;
                    i13 = 3;
                } else {
                    bm6Var12 = gg7Var.C1;
                    i13 = 0;
                }
                int m2 = bm6Var2.m();
                int i70 = 0;
                while (i70 < m2) {
                    long j21 = bm6Var2.j(i70);
                    ArrayList arrayList25 = (ArrayList) bm6Var12.f(j21);
                    bm6Var12.l(j21);
                    if (arrayList25 != null) {
                        tcd tcdVar = (tcd) bm6Var2.n(i70);
                        ArrayList arrayList26 = new ArrayList();
                        if ((tcdVar instanceof edd) || (tcdVar instanceof fdd)) {
                            int size8 = arrayList25.size();
                            j = 0;
                            for (int i71 = 0; i71 < size8; i71++) {
                                ((z77) arrayList25.get(i71)).k.media.webpage = tcdVar;
                                if (i71 == 0) {
                                    j = ((z77) arrayList25.get(i71)).D0();
                                    sq5.S(((z77) arrayList25.get(i71)).k);
                                }
                                arrayList26.add(((z77) arrayList25.get(i71)).k);
                            }
                        } else {
                            bm6Var12.k(tcdVar.id, arrayList25);
                            j = 0;
                        }
                        if (!arrayList26.isEmpty()) {
                            gg7Var.getMessagesStorage().o1(gg7Var.getDownloadController().l(), i13, 0L, arrayList26, true);
                            ws7 notificationCenter3 = gg7Var.getNotificationCenter();
                            Object[] objArr2 = {Long.valueOf(j), arrayList25};
                            i14 = i3;
                            notificationCenter3.k(i14, objArr2);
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
                mf7[] mf7VarArr = gg7Var.Q;
                if (i73 >= mf7VarArr.length) {
                    break;
                }
                mf7 mf7Var = mf7VarArr[i73];
                if (mf7Var != null && (mf7Var.g & i8) != 0) {
                    z2 = true;
                    break;
                }
                i73++;
            }
            if (!z2 && (i8 & 64) != 0 && gg7Var.m0()) {
                z2 = true;
            }
        }
        if (bm6Var3 != null) {
            int m3 = bm6Var3.m();
            boolean z23 = false;
            for (int i74 = 0; i74 < m3; i74++) {
                if (gg7Var.E5(0, bm6Var3.j(i74), (ArrayList) bm6Var3.n(i74))) {
                    z23 = true;
                }
            }
            if (gg7Var.p(arrayList5) || (!z23 && z2)) {
                gg7Var.m5(null);
            }
        } else {
            boolean p = gg7Var.p(arrayList5);
            if (!z2 && !p) {
                bm6Var10 = bm6Var4;
                z3 = false;
                if (bm6Var10 != null) {
                    int m4 = bm6Var10.m();
                    for (int i75 = 0; i75 < m4; i75++) {
                        gg7Var.E5(1, bm6Var10.j(i75), (ArrayList) bm6Var10.n(i75));
                    }
                }
                bm6Var11 = bm6Var5;
                if (bm6Var11 != null) {
                    int m5 = bm6Var11.m();
                    boolean z24 = z3;
                    int i76 = 0;
                    while (i76 < m5) {
                        long j22 = bm6Var11.j(i76);
                        ArrayList arrayList27 = (ArrayList) bm6Var11.n(i76);
                        int size9 = arrayList27.size();
                        SparseBooleanArray sparseBooleanArray = null;
                        int i77 = 0;
                        while (i77 < size9) {
                            z77 z77Var3 = (z77) arrayList27.get(i77);
                            if (j22 > 0) {
                                if (sparseBooleanArray == null) {
                                    sparseBooleanArray = new SparseBooleanArray();
                                }
                                int j1 = z77Var3.j1();
                                fac facVar2 = z77Var3.k;
                                if (facVar2 == null) {
                                    i12 = m5;
                                } else {
                                    ygc ygcVar = facVar2.reactions;
                                    i12 = m5;
                                    if (ygcVar != null) {
                                        for (int i78 = 0; i78 < ygcVar.recent_reactions.size(); i78++) {
                                            if (ygcVar.recent_reactions.get(i78).unread) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                sparseBooleanArray.put(j1, z4);
                                fac facVar3 = z77Var3.k;
                                if ((facVar3 instanceof whc) && (facVar3.action instanceof gbc) && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().processMessageUpdate(z77Var3);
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
                            gg7Var = this;
                        } else {
                            gg7Var = this;
                        }
                        ArrayList arrayList28 = (ArrayList) gg7Var.X.f(j22);
                        if (arrayList28 != null) {
                            for (int i80 = 0; i80 < arrayList28.size(); i80++) {
                                z77 z77Var4 = (z77) arrayList28.get(i80);
                                int size10 = arrayList27.size();
                                for (int i81 = 0; i81 < size10; i81++) {
                                    z77 z77Var5 = (z77) arrayList27.get(i81);
                                    if (z77Var4.j1() == z77Var5.j1()) {
                                        arrayList28.set(i80, z77Var5);
                                        bnc bncVar10 = z77Var5.k.peer_id;
                                        if (bncVar10 != null && bncVar10.channel_id == 0) {
                                            gg7Var.a0.put(z77Var5.j1(), z77Var5);
                                        }
                                    } else if (z77Var4.D0() == z77Var5.D0() && (z77Var4.k.action instanceof scc) && (z77Var = z77Var4.C) != null && z77Var.j1() == z77Var5.j1()) {
                                        z77Var4.C = z77Var5;
                                        z77Var4.r0(null, null);
                                    }
                                    z24 = true;
                                    break;
                                }
                            }
                        }
                        gg7Var.getMediaDataController().a1(arrayList27, j22, 0, 0L, null, 0, null);
                        gg7Var.getNotificationCenter().k(i72, Long.valueOf(j22), arrayList27, Boolean.FALSE);
                        i76++;
                        m5 = i79;
                        bm6Var11 = bm6Var5;
                    }
                    z3 = z24;
                }
                if (hm2Var != null) {
                    int m6 = ((bm6) ((oh2) hm2Var.b).d).m();
                    for (int i82 = 0; i82 < m6; i82++) {
                        gg7Var.getNotificationCenter().k(1, Long.valueOf(((bm6) ((oh2) hm2Var.b).d).j(i82)), ((bm6) ((oh2) hm2Var.b).d).n(i82), Boolean.FALSE, Integer.valueOf(i6));
                    }
                    int m7 = ((bm6) ((oh2) hm2Var.c).d).m();
                    for (int i83 = 0; i83 < m7; i83++) {
                        gg7Var.getNotificationCenter().k(i72, Long.valueOf(((bm6) ((oh2) hm2Var.c).d).j(i83)), ((bm6) ((oh2) hm2Var.c).d).n(i83), Boolean.FALSE);
                    }
                }
                if (bm6Var6 != null) {
                    int m8 = bm6Var6.m();
                    for (int i84 = 0; i84 < m8; i84++) {
                        long j23 = bm6Var6.j(i84);
                        ArrayList arrayList29 = (ArrayList) bm6Var6.n(i84);
                        if (arrayList29 != null) {
                            ArrayList arrayList30 = new ArrayList(arrayList29.size());
                            int size11 = arrayList29.size();
                            int i85 = 0;
                            while (i85 < size11) {
                                Object obj2 = arrayList29.get(i85);
                                i85++;
                                arrayList30.add(Integer.valueOf((((Integer) obj2).intValue() & (-1879048193)) | 1610612736));
                            }
                            gg7Var.getNotificationCenter().k(ws7.v, arrayList30, Long.valueOf(-j23), Boolean.FALSE);
                        }
                    }
                }
                if (z3) {
                    i9 = 0;
                } else {
                    i9 = 0;
                    gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
                }
                if (z) {
                    i7 |= 64;
                }
                if (arrayList6 != null) {
                    i7 |= ws7.M1;
                }
                if (arrayList7 != null) {
                    int size12 = arrayList7.size();
                    for (int i86 = i9; i86 < size12; i86++) {
                        gg7Var.getMessagesStorage().V1((rsb) arrayList7.get(i86));
                    }
                }
                if (bm6Var7 != null && bm6Var8 == null && bm6Var9 == null) {
                    i11 = 2;
                    i10 = 1;
                } else {
                    i10 = 1;
                    i11 = 2;
                    gg7Var.getNotificationCenter().k(ws7.Q0, bm6Var7, bm6Var8, bm6Var9, Boolean.TRUE);
                }
                if (i7 != 0) {
                    ws7 notificationCenter4 = gg7Var.getNotificationCenter();
                    Object[] objArr3 = new Object[i10];
                    objArr3[0] = Integer.valueOf(i7);
                    notificationCenter4.k(i11, objArr3);
                }
                if (arrayList8 == null) {
                    sq5.z().M(arrayList8);
                    return;
                }
                return;
            }
            gg7Var.m5(null);
        }
        bm6Var10 = bm6Var4;
        z3 = true;
        if (bm6Var10 != null) {
        }
        bm6Var11 = bm6Var5;
        if (bm6Var11 != null) {
        }
        if (hm2Var != null) {
        }
        if (bm6Var6 != null) {
        }
        if (z3) {
        }
        if (z) {
        }
        if (arrayList6 != null) {
        }
        if (arrayList7 != null) {
        }
        if (bm6Var7 != null) {
        }
        i10 = 1;
        i11 = 2;
        gg7Var.getNotificationCenter().k(ws7.Q0, bm6Var7, bm6Var8, bm6Var9, Boolean.TRUE);
        if (i7 != 0) {
        }
        if (arrayList8 == null) {
        }
    }

    public final void a4(int i, int i2, long j) {
        if (n21.a) {
            qp8.r(j, os2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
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
            if (n21.a) {
                qe4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xg7(messagesStorage, i, j, (byte) 5));
            return;
        }
        if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (n21.a) {
                qe4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            eg7 eg7Var = new eg7();
            eg7Var.pts = i;
            eg7Var.pts_count = i2;
            eg7Var.chat_id = j;
            bm6 bm6Var = this.S0;
            ArrayList arrayList = (ArrayList) bm6Var.f(j);
            if (arrayList == null) {
                arrayList = zo6.s(bm6Var, j);
            }
            arrayList.add(eg7Var);
        }
    }

    public final void a5(int i, long j) {
        t8d t8dVar;
        jfe jfeVar = new jfe();
        jfeVar.peer = n1(j);
        jfeVar.period = i;
        getConnectionsManager().sendRequest(jfeVar, new ja7(this, (byte) 7));
        qub qubVar = (qub) getMessagesController().W.f(j);
        if (qubVar != null) {
            qubVar.ttl_period = i;
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xg7(messagesStorage, i, j, (byte) 1));
        lqb lqbVar = null;
        if (j > 0) {
            t8dVar = c2(j);
            if (t8dVar != null) {
                t8dVar.ttl_period = i;
                t8dVar.flags |= TLObject.FLAG_14;
            }
        } else {
            lqb P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof mqb;
                int i2 = P0.flags;
                if (z) {
                    P0.flags = i2 | 16777216;
                } else {
                    P0.flags = i2 | TLObject.FLAG_14;
                }
            }
            lqbVar = P0;
            t8dVar = null;
        }
        if (lqbVar != null) {
            ws7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ws7.V, lqbVar, 0, bool, bool);
        } else if (t8dVar != null) {
            getNotificationCenter().k(ws7.G0, Long.valueOf(j), t8dVar);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, zn1 zn1Var) {
        c8e c8eVar = new c8e();
        c8eVar.peer = n1(j);
        c8eVar.flags = 12;
        c8eVar.min_date = i;
        c8eVar.max_date = i2;
        c8eVar.revoke = z;
        getConnectionsManager().sendRequest(c8eVar, new td7(this, j, i, i2, j2, z, zn1Var));
    }

    public final alb b1(long j) {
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

    public final s8d b2(Long l) {
        return l.longValue() == 0 ? zhf.h(this.currentAccount).f() : (s8d) this.d.get(l);
    }

    public final int b3(final long j, final long j2, final boolean z, boolean z2, final rjf rjfVar) {
        t4e t4eVar = new t4e();
        t4eVar.community = j1(j2);
        t4eVar.peer = n1(j);
        t4eVar.deleted = z;
        t4eVar.visible = !z2;
        t4eVar.hidden = z2;
        return getConnectionsManager().sendRequestTyped(t4eVar, new mc((byte) 0), new rjf() { // from class: re7
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                iqb O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                gg7 gg7Var = gg7.this;
                long j3 = j;
                rjf rjfVar2 = rjfVar;
                if (jxbVar != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", jxbVar.text) && (O0 = gg7Var.O0(Long.valueOf(-j3))) != null) {
                    gg7Var.b3(j3, O0.linked_community_id, true, false, rjfVar2);
                    return;
                }
                boolean d = loa.d(flb.b, tLEnumObject);
                long j4 = j2;
                if (d) {
                    boolean z3 = z;
                    if (j3 > 0) {
                        s8d b2 = gg7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            b2.linked_community_id = z3 ? 0L : j4;
                            b2.flags2 = o3h.b(b2.flags2, TLObject.FLAG_21, !z3);
                        }
                    } else {
                        iqb O02 = gg7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            O02.linked_community_id = z3 ? 0L : j4;
                            O02.flags2 = o3h.b(O02.flags2, TLObject.FLAG_20, !z3);
                        }
                    }
                }
                gg7Var.h3(0, j4, true);
                rjfVar2.a(tLEnumObject, jxbVar);
            }
        });
    }

    public final void b4(int i, int i2, int i3) {
        if (n21.a) {
            c50.q(i3, os2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            if (messagesStorage.r + i3 == i) {
                if (n21.a) {
                    qe4.b("APPLY PTS");
                }
                getMessagesStorage().P1(i);
                wi7 messagesStorage2 = getMessagesStorage();
                wi7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.K();
                int i4 = messagesStorage3.w;
                wi7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.K();
                int i5 = messagesStorage4.r;
                wi7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.K();
                int i6 = messagesStorage5.n;
                wi7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.K();
                messagesStorage2.G1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            wi7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.K();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (n21.a) {
                    qe4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                eg7 eg7Var = new eg7();
                eg7Var.pts = i;
                eg7Var.pts_count = i3;
                this.b1.add(eg7Var);
            }
        }
    }

    public final void b5(mf7 mf7Var, boolean z) {
        if (mf7Var != null) {
            Integer valueOf = Integer.valueOf(mf7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = mf7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                P4();
                m5(null);
                getNotificationCenter().k(ws7.Q2, Integer.valueOf(mf7Var.a));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(ArrayList arrayList, int i, int i2, ArrayList arrayList2, long j) {
        byte b;
        long j2;
        NativeByteBuffer nativeByteBuffer;
        qub qubVar;
        boolean[] zArr;
        int i3;
        int i4;
        int i5 = i;
        m6e m6eVar = new m6e();
        m6eVar.folder_peers = new ArrayList<>();
        boolean[] zArr2 = null;
        if (j == 0) {
            long e = getUserConfig().e();
            int size = arrayList.size();
            int i6 = 0;
            boolean z = false;
            int i7 = 0;
            boolean[] zArr3 = null;
            while (i6 < size) {
                long longValue = ((Long) arrayList.get(i6)).longValue();
                if ((nth.y(longValue) || nth.D(longValue) || nth.B(longValue)) && !((i5 == 1 && (longValue == e || longValue == 777000 || K2(longValue, false))) || (qubVar = (qub) this.W.f(longValue)) == null)) {
                    qubVar.folder_id = i5;
                    if (i2 > 0) {
                        qubVar.pinned = true;
                        qubVar.pinnedNum = i2;
                    } else {
                        qubVar.pinned = false;
                        qubVar.pinnedNum = 0;
                    }
                    if (zArr3 == null) {
                        boolean[] zArr4 = new boolean[1];
                        this.m0 = true;
                        r0(i5, zArr4);
                        zArr = zArr4;
                    } else {
                        zArr = zArr3;
                    }
                    if (nth.B(longValue)) {
                        i3 = size;
                        int i8 = i5;
                        i4 = i6;
                        getMessagesStorage().N1(null, null, longValue, i8);
                        i5 = i8;
                    } else {
                        i3 = size;
                        i4 = i6;
                        w1c w1cVar = new w1c();
                        w1cVar.folder_id = i5;
                        w1cVar.peer = n1(longValue);
                        m6eVar.folder_peers.add(w1cVar);
                        i7 = w1cVar.getObjectSize() + i7;
                    }
                    zArr3 = zArr;
                    z = true;
                } else {
                    i3 = size;
                    i4 = i6;
                }
                i6 = i4 + 1;
                size = i3;
            }
            b = 12;
            if (!z) {
                return 0;
            }
            m5(null);
            getNotificationCenter().k(ws7.r, new Object[0]);
            if (i7 != 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(i7 + 12);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    nativeByteBuffer.writeInt32(17);
                    nativeByteBuffer.writeInt32(i5);
                    nativeByteBuffer.writeInt32(m6eVar.folder_peers.size());
                    int size2 = m6eVar.folder_peers.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        m6eVar.folder_peers.get(i9).serializeToStream(nativeByteBuffer);
                    }
                } catch (Exception e3) {
                    e = e3;
                    zArr2 = nativeByteBuffer;
                    qe4.g(e, true);
                    nativeByteBuffer = zArr2;
                    j2 = getMessagesStorage().B(nativeByteBuffer);
                    zArr2 = zArr3;
                    if (!m6eVar.folder_peers.isEmpty()) {
                    }
                    if (zArr2 != null) {
                    }
                }
                j2 = getMessagesStorage().B(nativeByteBuffer);
            } else {
                j2 = 0;
            }
            zArr2 = zArr3;
        } else {
            b = 12;
            m6eVar.folder_peers = arrayList2;
            j2 = j;
        }
        if (!m6eVar.folder_peers.isEmpty()) {
            getConnectionsManager().sendRequest(m6eVar, new ma7(this, j2, b));
            getMessagesStorage().N1(null, m6eVar.folder_peers, 0L, i5);
        }
        if (zArr2 != null) {
            return 0;
        }
        return zArr2[0] ? 2 : 1;
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new zb7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final t8d c2(long j) {
        return (t8d) this.g1.f(j);
    }

    public final void c3(boolean z) {
        pm.r(this.F4);
        df7 df7Var = this.R2;
        if (z) {
            df7Var.d(this.currentAccount, 0);
        }
        df7Var.c(this.currentAccount, 0, new ae7(this, (byte) 1));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v28 org.telegram.messenger.support.LongSparseIntArray, still in use, count: 2, list:
          (r0v28 org.telegram.messenger.support.LongSparseIntArray) from 0x1c50: IF  (r0v28 org.telegram.messenger.support.LongSparseIntArray) == (null org.telegram.messenger.support.LongSparseIntArray)  -> B:1279:0x1c52 A[HIDDEN]
          (r0v28 org.telegram.messenger.support.LongSparseIntArray) from 0x1c57: PHI (r0v7 org.telegram.messenger.support.LongSparseIntArray) = (r0v28 org.telegram.messenger.support.LongSparseIntArray) binds: [B:1278:0x1c50] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Removed duplicated region for block: B:1028:0x16f5  */
    /* JADX WARN: Removed duplicated region for block: B:1046:0x170d  */
    /* JADX WARN: Removed duplicated region for block: B:1066:0x175c  */
    /* JADX WARN: Removed duplicated region for block: B:1069:0x176e  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x177e  */
    /* JADX WARN: Removed duplicated region for block: B:1075:0x1788  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x1794  */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x1762  */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x17c0  */
    /* JADX WARN: Removed duplicated region for block: B:1090:0x17c6  */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x17d1  */
    /* JADX WARN: Removed duplicated region for block: B:1106:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x188e  */
    /* JADX WARN: Removed duplicated region for block: B:1134:0x18bb  */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x18c6  */
    /* JADX WARN: Removed duplicated region for block: B:1139:0x18d8  */
    /* JADX WARN: Removed duplicated region for block: B:1147:0x191a  */
    /* JADX WARN: Removed duplicated region for block: B:1155:0x195a  */
    /* JADX WARN: Removed duplicated region for block: B:1160:0x1932  */
    /* JADX WARN: Removed duplicated region for block: B:1173:0x1905  */
    /* JADX WARN: Removed duplicated region for block: B:1175:0x190c  */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x18cc  */
    /* JADX WARN: Removed duplicated region for block: B:1177:0x18be  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x15f6  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x14f4  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x1502  */
    /* JADX WARN: Removed duplicated region for block: B:956:0x15c9  */
    /* JADX WARN: Removed duplicated region for block: B:964:0x15fb  */
    /* JADX WARN: Removed duplicated region for block: B:985:0x1669  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c4(java.util.ArrayList r100, final java.util.ArrayList r101, final java.util.ArrayList r102, boolean r103, final int r104) {
        /*
            Method dump skipped, instructions count: 7740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gg7.c4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void c5(long j, long j2) {
        this.d4.edit().putLong(zo6.n(j, "forumlasttopic"), j2).apply();
    }

    public final void d(int i, qub qubVar) {
        if (H2(qubVar.id)) {
            return;
        }
        int i2 = qubVar instanceof gvb ? 0 : qubVar.folder_id;
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(qubVar);
            return;
        }
        if (i != -2) {
            arrayList.add(i, qubVar);
        } else if (arrayList.isEmpty() || !(arrayList.get(0) instanceof gvb)) {
            arrayList.add(0, qubVar);
        } else {
            arrayList.add(1, qubVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final long j, h4c h4cVar, boolean z, final gg1 gg1Var) {
        z7e z7eVar;
        iqb O0 = O0(Long.valueOf(j));
        final boolean z2 = (h4cVar instanceof r4c) && iif.D(getMessagesController().b2(Long.valueOf(h4cVar.user_id)));
        final boolean T = gd2.T(O0);
        if (!T) {
            z7e z7eVar2 = new z7e();
            z7eVar2.chat_id = j;
            z7eVar2.user_id = t1(h4cVar);
            z7eVar2.revoke_history = true;
            z7eVar = z7eVar2;
        } else if (z2) {
            boolean z3 = O0.creator;
            a3e a3eVar = new a3e();
            a3eVar.channel = k1(O0);
            z7eVar = a3eVar;
        } else {
            h2e h2eVar = new h2e();
            h2eVar.channel = k1(O0);
            h2eVar.participant = h4cVar;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
            h2eVar.banned_rights = tL_chatBannedRights;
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
            z7eVar = h2eVar;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(z7eVar, new RequestDelegate() { // from class: ve7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                if (jxbVar == null) {
                    gg7 gg7Var = gg7.this;
                    gg7Var.d4((g8d) tLObject, false);
                    if (T && !z2) {
                        pm.i3(new ce7(gg7Var, j, (byte) 22), 1000L);
                    }
                    gg1 gg1Var2 = gg1Var;
                    if (gg1Var2 != null) {
                        pm.h3(gg1Var2);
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
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new dd7((Object) messagesStorage, i, (Object) arrayList, (Object) countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (arrayList.size() != 2) {
            return encryptedChat;
        }
        TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
        s8d s8dVar = (s8d) arrayList.get(1);
        k4(encryptedChat2, false);
        n4(s8dVar, true, false);
        return encryptedChat2;
    }

    public final void d3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new yh7(messagesStorage, j, (byte) 6));
            return;
        }
        w2e w2eVar = new w2e();
        w2eVar.channel = j1(j);
        w2eVar.limit = 100;
        byte b = 0;
        w2eVar.filter = new dqb(b);
        getConnectionsManager().sendRequest(w2eVar, new ma7(this, j, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:305:0x05ff, code lost:
    
        if (r3.w == r36.seq_start) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0623, code lost:
    
        if (n21.a == false) goto L267;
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
        c50.q(r36.seq_start, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0643, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updates, seq: ");
        r3 = r0.getMessagesStorage();
        r3.K();
        r2.append(r3.w);
        r2.append(r10);
        c50.q(r36.seq, r2);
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
    
        if (n21.a == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x068e, code lost:
    
        qe4.b("add TL_updates/Combined to queue");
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
    
        if (n21.a == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x04ae, code lost:
    
        qe4.b("need get channel diff inner TL_updates, channel_id = " + r11);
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
        r1.a.b(new xg7(r1, r9.pts, r11, 5));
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
    
        if (n21.a == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0508, code lost:
    
        qe4.b(r1 + " need get channel diff, pts: " + r2 + r10 + r9.pts + " count = " + r9.pts_count + " channelId = " + r11);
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
    
        if (n21.a == false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x058d, code lost:
    
        qe4.b("add to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0590, code lost:
    
        r1 = r19;
        r2 = (java.util.ArrayList) r1.f(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0598, code lost:
    
        if (r2 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x059a, code lost:
    
        r2 = zo6.s(r1, r11);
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
    public final void d4(g8d g8dVar, boolean z) {
        String str;
        bm6 bm6Var;
        ArrayList arrayList;
        long j;
        s8d s8dVar;
        iqb iqbVar;
        boolean z2;
        long j2;
        bm6 bm6Var2;
        boolean z3;
        s8d s8dVar2;
        boolean z4;
        String str2;
        s8d s8dVar3;
        iqb iqbVar2;
        boolean z6;
        byte b;
        boolean z7;
        boolean z8;
        t9d t9dVar;
        int i;
        iqb O0;
        int i2;
        bm6 bm6Var3;
        ArrayList arrayList2;
        boolean z9;
        String str3;
        bm6 bm6Var4;
        int i3;
        bm6 bm6Var5;
        long j3;
        boolean z10;
        l8d l8dVar;
        long j4;
        a2d a2dVar;
        int X1;
        int Y1;
        long j5;
        boolean z11;
        long j6;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        gg7 gg7Var = this;
        boolean z12 = g8dVar instanceof l8d;
        byte b2 = 7;
        byte b3 = 0;
        int i4 = 1;
        if (z12 || (g8dVar instanceof m8d)) {
            int i5 = 0;
            boolean z13 = false;
            while (i5 < g8dVar.updates.size()) {
                a2d a2dVar2 = g8dVar.updates.get(i5);
                if (a2dVar2 instanceof v4d) {
                    gg7Var.getMessagesStorage().a.b(new a27(gg7Var, (v4d) a2dVar2, b2));
                    g8dVar.updates.remove(i5);
                    i5--;
                    z13 = true;
                }
                i5++;
            }
            if (z13) {
                gg7Var.getMessagesStorage().a.b(new xe7(gg7Var, g8dVar, z, b3));
                return;
            }
        }
        boolean z14 = g8dVar instanceof h8d;
        bm6 bm6Var6 = gg7Var.S0;
        if (!z14) {
            boolean z15 = g8dVar instanceof i8d;
            ArrayList arrayList6 = gg7Var.b1;
            String str4 = " ";
            if (z15) {
                str = " ";
                bm6Var = bm6Var6;
                arrayList = arrayList6;
                j = g8dVar.from_id;
            } else if (g8dVar instanceof j8d) {
                j = g8dVar.user_id;
                str = " ";
                bm6Var = bm6Var6;
                arrayList = arrayList6;
            } else {
                boolean z16 = g8dVar instanceof m8d;
                LongSparseIntArray longSparseIntArray = gg7Var.U0;
                if (z16 || z12) {
                    int i6 = 0;
                    bm6 bm6Var7 = null;
                    while (i6 < g8dVar.chats.size()) {
                        iqb iqbVar3 = g8dVar.chats.get(i6);
                        if ((iqbVar3 instanceof gtb) && iqbVar3.min) {
                            arrayList5 = arrayList6;
                            iqb O02 = gg7Var.O0(Long.valueOf(iqbVar3.id));
                            if (O02 == null || O02.min) {
                                O02 = gg7Var.getMessagesStorage().S(g8dVar.chat_id);
                                gg7Var.f4(true, O02);
                            }
                            if (O02 == null || O02.min) {
                                if (bm6Var7 == null) {
                                    bm6Var7 = new bm6();
                                }
                                bm6Var7.k(iqbVar3.id, iqbVar3);
                            }
                        } else {
                            arrayList5 = arrayList6;
                        }
                        i6++;
                        arrayList6 = arrayList5;
                    }
                    ArrayList arrayList7 = arrayList6;
                    if (bm6Var7 != null) {
                        for (int i7 = 0; i7 < g8dVar.updates.size(); i7++) {
                            a2d a2dVar3 = g8dVar.updates.get(i7);
                            if (a2dVar3 instanceof e5d) {
                                long j7 = ((e5d) a2dVar3).message.peer_id.channel_id;
                                if (bm6Var7.h(j7) >= 0) {
                                    if (n21.a) {
                                        qe4.b("need get diff because of min channel " + j7);
                                    }
                                    i2 = 1;
                                    if (i2 != 0) {
                                        gg7Var.getMessagesStorage().s1(g8dVar.users, g8dVar.chats, true, true);
                                        Collections.sort(g8dVar.updates, gg7Var.B4);
                                        int i8 = i2;
                                        z9 = false;
                                        arrayList2 = null;
                                        while (true) {
                                            if (g8dVar.updates.size() <= 0) {
                                                str3 = str4;
                                                bm6Var4 = bm6Var6;
                                                i3 = i8;
                                                break;
                                            }
                                            a2d a2dVar4 = g8dVar.updates.get(b3);
                                            if (Z1(a2dVar4) != 0) {
                                                str3 = str4;
                                                bm6Var5 = bm6Var6;
                                                i3 = i8;
                                                ArrayList arrayList8 = arrayList7;
                                                long j8 = 0;
                                                if (Z1(a2dVar4) != 1) {
                                                    long j9 = 0;
                                                    if (Z1(a2dVar4) != 2) {
                                                        bm6Var4 = bm6Var5;
                                                        break;
                                                    }
                                                    long W1 = W1(a2dVar4);
                                                    int i9 = longSparseIntArray.get(W1);
                                                    if (i9 == 0) {
                                                        i9 = gg7Var.getMessagesStorage().Q(W1);
                                                        if (i9 == 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                if (i10 >= g8dVar.chats.size()) {
                                                                    j5 = W1;
                                                                    z11 = false;
                                                                    break;
                                                                }
                                                                iqb iqbVar4 = g8dVar.chats.get(i10);
                                                                j5 = W1;
                                                                if (iqbVar4.id == j5) {
                                                                    gg7Var.p3(j9, iqbVar4);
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
                                                            l8dVar = new l8d();
                                                            l8dVar.updates.add(a2dVar4);
                                                            l8dVar.pts = X1(a2dVar4);
                                                            l8dVar.pts_count = Y1(a2dVar4);
                                                            while (true) {
                                                                if (1 < g8dVar.updates.size()) {
                                                                    j4 = j3;
                                                                    break;
                                                                }
                                                                a2dVar = g8dVar.updates.get(1);
                                                                X1 = X1(a2dVar);
                                                                Y1 = Y1(a2dVar);
                                                                j4 = j3;
                                                                if (Z1(a2dVar) != 2 || j4 != W1(a2dVar) || l8dVar.pts + Y1 != X1) {
                                                                    break;
                                                                }
                                                                l8dVar.updates.add(a2dVar);
                                                                l8dVar.pts = X1;
                                                                l8dVar.pts_count += Y1;
                                                                g8dVar.updates.remove(1);
                                                                j3 = j4;
                                                            }
                                                            gg7Var = this;
                                                            arrayList7 = arrayList8;
                                                            bm6Var4 = bm6Var5;
                                                            long j10 = j4;
                                                            if (n21.a) {
                                                                qe4.b("need load unknown channel = " + j10);
                                                            }
                                                            i8 = i3;
                                                            if (g8dVar.updates.size() > 0) {
                                                            }
                                                        } else {
                                                            j3 = W1;
                                                            longSparseIntArray.put(j3, i9);
                                                        }
                                                    } else {
                                                        j3 = W1;
                                                    }
                                                    z10 = false;
                                                    l8dVar = new l8d();
                                                    l8dVar.updates.add(a2dVar4);
                                                    l8dVar.pts = X1(a2dVar4);
                                                    l8dVar.pts_count = Y1(a2dVar4);
                                                    while (true) {
                                                        if (1 < g8dVar.updates.size()) {
                                                        }
                                                        l8dVar.updates.add(a2dVar);
                                                        l8dVar.pts = X1;
                                                        l8dVar.pts_count += Y1;
                                                        g8dVar.updates.remove(1);
                                                        j3 = j4;
                                                    }
                                                    gg7Var = this;
                                                    arrayList7 = arrayList8;
                                                    bm6Var4 = bm6Var5;
                                                    long j102 = j4;
                                                    if (n21.a) {
                                                    }
                                                    i8 = i3;
                                                    if (g8dVar.updates.size() > 0) {
                                                    }
                                                } else {
                                                    l8d l8dVar2 = new l8d();
                                                    l8dVar2.updates.add(a2dVar4);
                                                    l8dVar2.pts = a2dVar4 instanceof f5d ? ((f5d) a2dVar4).qts : 0;
                                                    while (true) {
                                                        if (1 >= g8dVar.updates.size()) {
                                                            j6 = j8;
                                                            break;
                                                        }
                                                        a2d a2dVar5 = g8dVar.updates.get(1);
                                                        int i11 = a2dVar5 instanceof f5d ? ((f5d) a2dVar5).qts : 0;
                                                        j6 = j8;
                                                        if (Z1(a2dVar5) != 1 || l8dVar2.pts + 1 != i11) {
                                                            break;
                                                        }
                                                        l8dVar2.updates.add(a2dVar5);
                                                        l8dVar2.pts = i11;
                                                        g8dVar.updates.remove(1);
                                                        j8 = j6;
                                                    }
                                                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                                                    messagesStorage.K();
                                                    if (messagesStorage.s != 0) {
                                                        wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                                                        messagesStorage2.K();
                                                        if (l8dVar2.updates.size() + messagesStorage2.s != l8dVar2.pts) {
                                                            wi7 messagesStorage3 = gg7Var.getMessagesStorage();
                                                            messagesStorage3.K();
                                                            if (messagesStorage3.r != l8dVar2.pts) {
                                                                if (n21.a) {
                                                                    StringBuilder sb = new StringBuilder();
                                                                    sb.append(a2dVar4);
                                                                    sb.append(" need get diff, qts: ");
                                                                    wi7 messagesStorage4 = gg7Var.getMessagesStorage();
                                                                    messagesStorage4.K();
                                                                    sb.append(messagesStorage4.s);
                                                                    sb.append(str3);
                                                                    c50.q(l8dVar2.pts, sb);
                                                                }
                                                                if (gg7Var.d2 || gg7Var.f1 == j6 || Math.abs(System.currentTimeMillis() - gg7Var.f1) <= 1500) {
                                                                    if (gg7Var.f1 == j6) {
                                                                        gg7Var.f1 = System.currentTimeMillis();
                                                                    }
                                                                    if (n21.a) {
                                                                        qe4.b("add to queue");
                                                                    }
                                                                    gg7Var.c1.add(l8dVar2);
                                                                } else {
                                                                    arrayList3 = arrayList8;
                                                                    i8 = 1;
                                                                    arrayList7 = arrayList3;
                                                                    bm6Var4 = bm6Var5;
                                                                    if (g8dVar.updates.size() > 0) {
                                                                        break;
                                                                    }
                                                                    g8dVar.updates.remove(0);
                                                                    bm6Var6 = bm6Var4;
                                                                    b3 = 0;
                                                                    str4 = str3;
                                                                    i4 = 1;
                                                                }
                                                            }
                                                            arrayList3 = arrayList8;
                                                            i8 = i3;
                                                            arrayList7 = arrayList3;
                                                            bm6Var4 = bm6Var5;
                                                            if (g8dVar.updates.size() > 0) {
                                                            }
                                                        }
                                                    }
                                                    arrayList3 = arrayList8;
                                                    gg7Var.c4(l8dVar2.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date);
                                                    gg7Var.getMessagesStorage().Q1(l8dVar2.pts);
                                                    i8 = i3;
                                                    z9 = true;
                                                    arrayList7 = arrayList3;
                                                    bm6Var4 = bm6Var5;
                                                    if (g8dVar.updates.size() > 0) {
                                                    }
                                                }
                                            } else {
                                                l8d l8dVar3 = new l8d();
                                                l8dVar3.updates.add(a2dVar4);
                                                l8dVar3.pts = X1(a2dVar4);
                                                l8dVar3.pts_count = Y1(a2dVar4);
                                                while (i4 < g8dVar.updates.size()) {
                                                    a2d a2dVar6 = g8dVar.updates.get(i4);
                                                    int X12 = X1(a2dVar6);
                                                    int Y12 = Y1(a2dVar6);
                                                    if (Z1(a2dVar6) != 0 || l8dVar3.pts + Y12 != X12) {
                                                        break;
                                                    }
                                                    l8dVar3.updates.add(a2dVar6);
                                                    l8dVar3.pts = X12;
                                                    l8dVar3.pts_count += Y12;
                                                    g8dVar.updates.remove(i4);
                                                }
                                                wi7 messagesStorage5 = gg7Var.getMessagesStorage();
                                                messagesStorage5.K();
                                                if (messagesStorage5.r + l8dVar3.pts_count == l8dVar3.pts) {
                                                    bm6Var5 = bm6Var6;
                                                    str3 = str4;
                                                    i3 = i8;
                                                    if (gg7Var.c4(l8dVar3.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date)) {
                                                        gg7Var.getMessagesStorage().P1(l8dVar3.pts);
                                                        arrayList4 = arrayList7;
                                                    } else {
                                                        if (n21.a) {
                                                            StringBuilder sb2 = new StringBuilder("need get diff inner TL_updates, pts: ");
                                                            wi7 messagesStorage6 = gg7Var.getMessagesStorage();
                                                            messagesStorage6.K();
                                                            sb2.append(messagesStorage6.r);
                                                            sb2.append(str3);
                                                            c50.q(g8dVar.seq, sb2);
                                                        }
                                                        arrayList4 = arrayList7;
                                                        i3 = 1;
                                                    }
                                                } else {
                                                    str3 = str4;
                                                    bm6Var5 = bm6Var6;
                                                    i3 = i8;
                                                    wi7 messagesStorage7 = gg7Var.getMessagesStorage();
                                                    messagesStorage7.K();
                                                    if (messagesStorage7.r != l8dVar3.pts) {
                                                        if (n21.a) {
                                                            StringBuilder sb3 = new StringBuilder();
                                                            sb3.append(a2dVar4);
                                                            sb3.append(" need get diff, pts: ");
                                                            wi7 messagesStorage8 = gg7Var.getMessagesStorage();
                                                            messagesStorage8.K();
                                                            sb3.append(messagesStorage8.r);
                                                            sb3.append(str3);
                                                            sb3.append(l8dVar3.pts);
                                                            sb3.append(" count = ");
                                                            c50.q(l8dVar3.pts_count, sb3);
                                                        }
                                                        if (gg7Var.d2 || gg7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - gg7Var.e1) <= 1500) {
                                                            if (gg7Var.e1 == 0) {
                                                                gg7Var.e1 = System.currentTimeMillis();
                                                            }
                                                            if (n21.a) {
                                                                qe4.b("add to queue");
                                                            }
                                                            arrayList4 = arrayList7;
                                                            arrayList4.add(l8dVar3);
                                                        }
                                                        arrayList4 = arrayList7;
                                                        i3 = 1;
                                                    }
                                                    arrayList4 = arrayList7;
                                                }
                                                arrayList7 = arrayList4;
                                            }
                                            bm6Var4 = bm6Var5;
                                            i8 = i3;
                                            if (g8dVar.updates.size() > 0) {
                                            }
                                        }
                                        i8 = i3;
                                        boolean z17 = g8dVar instanceof m8d;
                                        if (z17) {
                                            wi7 messagesStorage9 = gg7Var.getMessagesStorage();
                                            messagesStorage9.K();
                                            if (messagesStorage9.w + 1 != g8dVar.seq_start) {
                                                wi7 messagesStorage10 = gg7Var.getMessagesStorage();
                                                messagesStorage10.K();
                                            }
                                            bm6Var3 = bm6Var4;
                                            gg7Var.c4(g8dVar.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date);
                                            if (g8dVar.seq != 0) {
                                                if (g8dVar.date != 0) {
                                                    gg7Var.getMessagesStorage().O1(g8dVar.date);
                                                }
                                                gg7Var.getMessagesStorage().R1(g8dVar.seq);
                                            }
                                            i4 = i8;
                                        } else {
                                            wi7 messagesStorage11 = gg7Var.getMessagesStorage();
                                            messagesStorage11.K();
                                            int i12 = messagesStorage11.w + 1;
                                            int i13 = g8dVar.seq;
                                            if (i12 != i13 && i13 != 0) {
                                                wi7 messagesStorage12 = gg7Var.getMessagesStorage();
                                                messagesStorage12.K();
                                            }
                                            bm6Var3 = bm6Var4;
                                            gg7Var.c4(g8dVar.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date);
                                            if (g8dVar.seq != 0) {
                                            }
                                            i4 = i8;
                                        }
                                        gg7Var.getSecretChatHelper().m();
                                        if (!z) {
                                            int i14 = 0;
                                            while (i14 < bm6Var2.m()) {
                                                bm6 bm6Var8 = bm6Var2;
                                                long j11 = bm6Var8.j(i14);
                                                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j11))) {
                                                    gg7Var.U3(0, j11);
                                                } else {
                                                    gg7Var.K0(j11);
                                                }
                                                i14++;
                                                bm6Var2 = bm6Var8;
                                            }
                                            if (i4 != 0) {
                                                gg7Var.Z0();
                                            } else {
                                                for (int i15 = 0; i15 < 3; i15++) {
                                                    gg7Var.e4(i15, 0);
                                                }
                                            }
                                        }
                                        if (z8) {
                                            kde kdeVar = new kde();
                                            wi7 messagesStorage13 = gg7Var.getMessagesStorage();
                                            messagesStorage13.K();
                                            kdeVar.max_qts = messagesStorage13.s;
                                            gg7Var.getConnectionsManager().sendRequest(kdeVar, null);
                                        }
                                        if (b3 != 0) {
                                            pm.h3(new je7(gg7Var, (byte) 10));
                                        }
                                        wi7 messagesStorage14 = gg7Var.getMessagesStorage();
                                        wi7 messagesStorage15 = gg7Var.getMessagesStorage();
                                        messagesStorage15.K();
                                        int i16 = messagesStorage15.w;
                                        wi7 messagesStorage16 = gg7Var.getMessagesStorage();
                                        messagesStorage16.K();
                                        int i17 = messagesStorage16.r;
                                        wi7 messagesStorage17 = gg7Var.getMessagesStorage();
                                        messagesStorage17.K();
                                        int i18 = messagesStorage17.n;
                                        wi7 messagesStorage18 = gg7Var.getMessagesStorage();
                                        messagesStorage18.K();
                                        messagesStorage14.G1(i16, i17, i18, messagesStorage18.s);
                                    }
                                    bm6Var3 = bm6Var6;
                                    i4 = i2;
                                    arrayList2 = null;
                                    z9 = false;
                                    bm6Var2 = bm6Var3;
                                    z8 = z9;
                                    b3 = 0;
                                    gg7Var.getSecretChatHelper().m();
                                    if (!z) {
                                    }
                                    if (z8) {
                                    }
                                    if (b3 != 0) {
                                    }
                                    wi7 messagesStorage142 = gg7Var.getMessagesStorage();
                                    wi7 messagesStorage152 = gg7Var.getMessagesStorage();
                                    messagesStorage152.K();
                                    int i162 = messagesStorage152.w;
                                    wi7 messagesStorage162 = gg7Var.getMessagesStorage();
                                    messagesStorage162.K();
                                    int i172 = messagesStorage162.r;
                                    wi7 messagesStorage172 = gg7Var.getMessagesStorage();
                                    messagesStorage172.K();
                                    int i182 = messagesStorage172.n;
                                    wi7 messagesStorage182 = gg7Var.getMessagesStorage();
                                    messagesStorage182.K();
                                    messagesStorage142.G1(i162, i172, i182, messagesStorage182.s);
                                }
                            }
                        }
                    }
                    i2 = 0;
                    if (i2 != 0) {
                    }
                    bm6Var2 = bm6Var3;
                    z8 = z9;
                    b3 = 0;
                    gg7Var.getSecretChatHelper().m();
                    if (!z) {
                    }
                    if (z8) {
                    }
                    if (b3 != 0) {
                    }
                    wi7 messagesStorage1422 = gg7Var.getMessagesStorage();
                    wi7 messagesStorage1522 = gg7Var.getMessagesStorage();
                    messagesStorage1522.K();
                    int i1622 = messagesStorage1522.w;
                    wi7 messagesStorage1622 = gg7Var.getMessagesStorage();
                    messagesStorage1622.K();
                    int i1722 = messagesStorage1622.r;
                    wi7 messagesStorage1722 = gg7Var.getMessagesStorage();
                    messagesStorage1722.K();
                    int i1822 = messagesStorage1722.n;
                    wi7 messagesStorage1822 = gg7Var.getMessagesStorage();
                    messagesStorage1822.K();
                    messagesStorage1422.G1(i1622, i1722, i1822, messagesStorage1822.s);
                }
                if (g8dVar instanceof n8d) {
                    if (n21.a) {
                        qe4.b("need get diff TL_updatesTooLong");
                    }
                    z8 = false;
                    bm6Var2 = bm6Var6;
                    arrayList2 = null;
                    gg7Var.getSecretChatHelper().m();
                    if (!z) {
                    }
                    if (z8) {
                    }
                    if (b3 != 0) {
                    }
                    wi7 messagesStorage14222 = gg7Var.getMessagesStorage();
                    wi7 messagesStorage15222 = gg7Var.getMessagesStorage();
                    messagesStorage15222.K();
                    int i16222 = messagesStorage15222.w;
                    wi7 messagesStorage16222 = gg7Var.getMessagesStorage();
                    messagesStorage16222.K();
                    int i17222 = messagesStorage16222.r;
                    wi7 messagesStorage17222 = gg7Var.getMessagesStorage();
                    messagesStorage17222.K();
                    int i18222 = messagesStorage17222.n;
                    wi7 messagesStorage18222 = gg7Var.getMessagesStorage();
                    messagesStorage18222.K();
                    messagesStorage14222.G1(i16222, i17222, i18222, messagesStorage18222.s);
                }
                if (g8dVar instanceof fg7) {
                    gg7Var.getMessagesStorage().R1(g8dVar.seq);
                } else if (g8dVar instanceof eg7) {
                    long j12 = g8dVar.chat_id;
                    if (j12 != 0) {
                        longSparseIntArray.put(j12, g8dVar.pts);
                        wi7 messagesStorage19 = gg7Var.getMessagesStorage();
                        messagesStorage19.a.b(new xg7(messagesStorage19, g8dVar.pts, g8dVar.chat_id, (byte) 5));
                    } else {
                        gg7Var.getMessagesStorage().P1(g8dVar.pts);
                    }
                }
            }
            long j13 = j;
            s8d b22 = gg7Var.b2(Long.valueOf(j13));
            qe4.b("update message short userId = " + j13);
            if (b22 == null || b22.min) {
                b22 = gg7Var.getMessagesStorage().l0(j13);
                if (b22 != null && b22.min) {
                    b22 = null;
                }
                gg7Var.n4(b22, true, false);
            }
            jfc jfcVar = g8dVar.fwd_from;
            if (jfcVar != null) {
                bnc bncVar = jfcVar.from_id;
                if (bncVar instanceof wnc) {
                    s8dVar = gg7Var.b2(Long.valueOf(bncVar.user_id));
                    if (s8dVar == null) {
                        s8dVar = gg7Var.getMessagesStorage().l0(g8dVar.fwd_from.from_id.user_id);
                        gg7Var.n4(s8dVar, true, false);
                    }
                    iqbVar = null;
                } else {
                    if (bncVar instanceof snc) {
                        O0 = gg7Var.O0(Long.valueOf(bncVar.channel_id));
                        if (O0 == null) {
                            O0 = gg7Var.getMessagesStorage().S(g8dVar.fwd_from.from_id.channel_id);
                            gg7Var.f4(true, O0);
                        }
                    } else if (bncVar instanceof unc) {
                        O0 = gg7Var.O0(Long.valueOf(bncVar.chat_id));
                        if (O0 == null) {
                            O0 = gg7Var.getMessagesStorage().S(g8dVar.fwd_from.from_id.chat_id);
                            gg7Var.f4(true, O0);
                        }
                    }
                    iqbVar = O0;
                    s8dVar = null;
                }
                z2 = true;
                j2 = g8dVar.via_bot_id;
                if (j2 == 0) {
                    s8dVar2 = gg7Var.b2(Long.valueOf(j2));
                    if (s8dVar2 == null) {
                        bm6Var2 = bm6Var;
                        s8dVar2 = gg7Var.getMessagesStorage().l0(g8dVar.via_bot_id);
                        gg7Var.n4(s8dVar2, true, false);
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    z3 = true;
                } else {
                    bm6Var2 = bm6Var;
                    z3 = false;
                    s8dVar2 = null;
                }
                z4 = g8dVar instanceof j8d;
                if (z4) {
                    str2 = " count = ";
                    iqb O03 = gg7Var.O0(Long.valueOf(g8dVar.chat_id));
                    if (O03 == null) {
                        s8dVar3 = s8dVar;
                        iqbVar2 = iqbVar;
                        O03 = gg7Var.getMessagesStorage().S(g8dVar.chat_id);
                        gg7Var.f4(true, O03);
                    } else {
                        s8dVar3 = s8dVar;
                        iqbVar2 = iqbVar;
                    }
                    z6 = O03 == null || b22 == null || (z2 && s8dVar3 == null && iqbVar2 == null) || (z3 && s8dVar2 == null);
                } else {
                    z6 = b22 == null || (z2 && s8dVar == null && iqbVar == null) || (z3 && s8dVar2 == null);
                    str2 = " count = ";
                }
                if (!z6 && !g8dVar.entities.isEmpty()) {
                    i = 0;
                    while (true) {
                        if (i < g8dVar.entities.size()) {
                            break;
                        }
                        fec fecVar = g8dVar.entities.get(i);
                        if (fecVar instanceof wec) {
                            long j14 = ((wec) fecVar).user_id;
                            s8d b23 = gg7Var.b2(Long.valueOf(j14));
                            if (b23 == null || b23.min) {
                                s8d l0 = gg7Var.getMessagesStorage().l0(j14);
                                if (l0 != null && l0.min) {
                                    l0 = null;
                                }
                                if (l0 == null) {
                                    z6 = true;
                                    break;
                                }
                                gg7Var.n4(b22, true, false);
                            }
                        }
                        i++;
                    }
                }
                if (!g8dVar.out || b22 == null || (t9dVar = b22.status) == null || t9dVar.expires > 0 || Math.abs(gg7Var.getConnectionsManager().getCurrentTime() - g8dVar.date) >= 30) {
                    b = 0;
                } else {
                    gg7Var.f0.put(Long.valueOf(b22.id), Integer.valueOf(g8dVar.date));
                    b = 1;
                }
                if (z6) {
                    wi7 messagesStorage20 = gg7Var.getMessagesStorage();
                    messagesStorage20.K();
                    if (messagesStorage20.r + g8dVar.pts_count == g8dVar.pts) {
                        thc thcVar = new thc();
                        thcVar.id = g8dVar.id;
                        long e = gg7Var.getUserConfig().e();
                        if (z4) {
                            wnc wncVar = new wnc();
                            thcVar.from_id = wncVar;
                            if (g8dVar.out) {
                                wncVar.user_id = e;
                            } else {
                                wncVar.user_id = j13;
                            }
                            wnc wncVar2 = new wnc();
                            thcVar.peer_id = wncVar2;
                            wncVar2.user_id = j13;
                            thcVar.dialog_id = j13;
                        } else {
                            wnc wncVar3 = new wnc();
                            thcVar.from_id = wncVar3;
                            wncVar3.user_id = j13;
                            unc uncVar = new unc();
                            thcVar.peer_id = uncVar;
                            long j15 = g8dVar.chat_id;
                            uncVar.chat_id = j15;
                            thcVar.dialog_id = -j15;
                        }
                        thcVar.fwd_from = g8dVar.fwd_from;
                        thcVar.silent = g8dVar.silent;
                        thcVar.out = g8dVar.out;
                        thcVar.mentioned = g8dVar.mentioned;
                        thcVar.media_unread = g8dVar.media_unread;
                        thcVar.entities = g8dVar.entities;
                        thcVar.message = g8dVar.message;
                        thcVar.date = g8dVar.date;
                        thcVar.via_bot_id = g8dVar.via_bot_id;
                        thcVar.flags = g8dVar.flags | 256;
                        thcVar.reply_to = g8dVar.reply_to;
                        thcVar.ttl_period = g8dVar.ttl_period;
                        thcVar.media = new vfc();
                        ConcurrentHashMap concurrentHashMap = thcVar.out ? gg7Var.V : gg7Var.U;
                        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(thcVar.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(gg7Var.getMessagesStorage().W(thcVar.dialog_id, thcVar.out));
                            concurrentHashMap.put(Long.valueOf(thcVar.dialog_id), num);
                        }
                        thcVar.unread = num.intValue() < thcVar.id;
                        if (thcVar.dialog_id == e) {
                            thcVar.unread = false;
                            thcVar.media_unread = false;
                            z7 = true;
                            thcVar.out = true;
                        } else {
                            z7 = true;
                        }
                        gg7Var.getMessagesStorage().P1(g8dVar.pts);
                        boolean contains = gg7Var.q0.contains(Long.valueOf(thcVar.dialog_id));
                        z77 z77Var = new z77(gg7Var.currentAccount, thcVar, contains, contains);
                        ArrayList t = zo6.t(z77Var);
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(thcVar);
                        if (z4) {
                            boolean z18 = (g8dVar.out || !gg7Var.H5(t, g8dVar.user_id)) ? false : z7;
                            if (z18) {
                                gg7Var.G5();
                            }
                            q71 q71Var = new q71((byte) 7, j13, (ss7) this, (Object) t, z18);
                            gg7Var = this;
                            t = t;
                            pm.h3(q71Var);
                        } else {
                            boolean H5 = gg7Var.H5(t, -g8dVar.chat_id);
                            if (H5) {
                                gg7Var.G5();
                            }
                            gg7Var = this;
                            pm.h3(new gi((Object) this, H5, (Object) g8dVar, (Object) t, (byte) 29));
                        }
                        if (!z77Var.k.out) {
                            gg7Var.getMessagesStorage().a.b(new ta7(gg7Var, t, (byte) 7));
                        }
                        gg7Var.getMessagesStorage().p1(arrayList9, false, true, false, 0, false, 0, 0L);
                    } else {
                        wi7 messagesStorage21 = gg7Var.getMessagesStorage();
                        messagesStorage21.K();
                        if (messagesStorage21.r != g8dVar.pts) {
                            if (n21.a) {
                                StringBuilder sb4 = new StringBuilder("need get diff short message, pts: ");
                                wi7 messagesStorage22 = gg7Var.getMessagesStorage();
                                messagesStorage22.K();
                                sb4.append(messagesStorage22.r);
                                sb4.append(str);
                                sb4.append(g8dVar.pts);
                                sb4.append(str2);
                                c50.q(g8dVar.pts_count, sb4);
                            }
                            if (gg7Var.d2 || gg7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - gg7Var.e1) <= 1500) {
                                if (gg7Var.e1 == 0) {
                                    gg7Var.e1 = System.currentTimeMillis();
                                }
                                if (n21.a) {
                                    qe4.b("add to queue");
                                }
                                arrayList.add(g8dVar);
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
                gg7Var.getSecretChatHelper().m();
                if (!z) {
                }
                if (z8) {
                }
                if (b3 != 0) {
                }
                wi7 messagesStorage142222 = gg7Var.getMessagesStorage();
                wi7 messagesStorage152222 = gg7Var.getMessagesStorage();
                messagesStorage152222.K();
                int i162222 = messagesStorage152222.w;
                wi7 messagesStorage162222 = gg7Var.getMessagesStorage();
                messagesStorage162222.K();
                int i172222 = messagesStorage162222.r;
                wi7 messagesStorage172222 = gg7Var.getMessagesStorage();
                messagesStorage172222.K();
                int i182222 = messagesStorage172222.n;
                wi7 messagesStorage182222 = gg7Var.getMessagesStorage();
                messagesStorage182222.K();
                messagesStorage142222.G1(i162222, i172222, i182222, messagesStorage182222.s);
            }
            s8dVar = null;
            iqbVar = null;
            z2 = false;
            j2 = g8dVar.via_bot_id;
            if (j2 == 0) {
            }
            z4 = g8dVar instanceof j8d;
            if (z4) {
            }
            if (!z6) {
                i = 0;
                while (true) {
                    if (i < g8dVar.entities.size()) {
                    }
                    i++;
                }
            }
            if (g8dVar.out) {
            }
            b = 0;
            if (z6) {
            }
            b3 = b;
            z8 = false;
            arrayList2 = null;
            gg7Var.getSecretChatHelper().m();
            if (!z) {
            }
            if (z8) {
            }
            if (b3 != 0) {
            }
            wi7 messagesStorage1422222 = gg7Var.getMessagesStorage();
            wi7 messagesStorage1522222 = gg7Var.getMessagesStorage();
            messagesStorage1522222.K();
            int i1622222 = messagesStorage1522222.w;
            wi7 messagesStorage1622222 = gg7Var.getMessagesStorage();
            messagesStorage1622222.K();
            int i1722222 = messagesStorage1622222.r;
            wi7 messagesStorage1722222 = gg7Var.getMessagesStorage();
            messagesStorage1722222.K();
            int i1822222 = messagesStorage1722222.n;
            wi7 messagesStorage1822222 = gg7Var.getMessagesStorage();
            messagesStorage1822222.K();
            messagesStorage1422222.G1(i1622222, i1722222, i1822222, messagesStorage1822222.s);
        }
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(g8dVar.update);
        gg7Var.c4(arrayList10, null, null, false, g8dVar.date);
        z8 = false;
        i4 = 0;
        bm6Var2 = bm6Var6;
        arrayList2 = null;
        gg7Var.getSecretChatHelper().m();
        if (!z) {
        }
        if (z8) {
        }
        if (b3 != 0) {
        }
        wi7 messagesStorage14222222 = gg7Var.getMessagesStorage();
        wi7 messagesStorage15222222 = gg7Var.getMessagesStorage();
        messagesStorage15222222.K();
        int i16222222 = messagesStorage15222222.w;
        wi7 messagesStorage16222222 = gg7Var.getMessagesStorage();
        messagesStorage16222222.K();
        int i17222222 = messagesStorage16222222.r;
        wi7 messagesStorage17222222 = gg7Var.getMessagesStorage();
        messagesStorage17222222.K();
        int i18222222 = messagesStorage17222222.n;
        wi7 messagesStorage18222222 = gg7Var.getMessagesStorage();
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
                        ((z77) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            } else if (arrayList.contains(Long.valueOf(j))) {
                return;
            } else {
                arrayList.add(Long.valueOf(j));
            }
        }
        Utilities.d.b(new vm1(this, z, z2, j, (byte) 3));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        zue zueVar;
        k1c k1cVar;
        yue yueVar;
        k1c k1cVar2;
        c1d c1dVar;
        s7c s7cVar;
        gg7 gg7Var = this;
        int i3 = ws7.W1;
        HashMap hashMap = gg7Var.N2;
        dlb dlbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            k1c k1cVar3 = (k1c) objArr[1];
            String str2 = gg7Var.L2;
            if (str2 == null || !str2.equals(str)) {
                String str3 = gg7Var.O2;
                if (str3 == null || !str3.equals(str)) {
                    Object obj = hashMap.get(str);
                    if (obj instanceof zue) {
                        zueVar = (zue) obj;
                        if (str.equals(zueVar.L)) {
                            zueVar.N = k1cVar3;
                            zueVar.L = null;
                        } else if (str.equals(zueVar.M)) {
                            zueVar.O = k1cVar3;
                            zueVar.M = null;
                        }
                        k1cVar = zueVar.N;
                        k1cVar2 = zueVar.O;
                        yueVar = null;
                    } else if (obj instanceof yue) {
                        yue yueVar2 = (yue) obj;
                        if (str.equals(yueVar2.u)) {
                            yueVar2.w = k1cVar3;
                            yueVar2.u = null;
                        } else if (str.equals(yueVar2.v)) {
                            yueVar2.x = k1cVar3;
                            yueVar2.v = null;
                        }
                        zue zueVar2 = yueVar2.b;
                        k1c k1cVar4 = yueVar2.w;
                        k1cVar2 = yueVar2.x;
                        yueVar = yueVar2;
                        zueVar = zueVar2;
                        k1cVar = k1cVar4;
                    } else {
                        zueVar = null;
                        k1cVar = null;
                        yueVar = null;
                        k1cVar2 = null;
                    }
                    hashMap.remove(str);
                    if (k1cVar2 != null && k1cVar != null) {
                        new File(str);
                        nzd nzdVar = new nzd();
                        nzdVar.mime_type = "application/x-tgtheme-android";
                        nzdVar.file_name = "theme.attheme";
                        nzdVar.file = k1cVar2;
                        k1cVar2.name = "theme.attheme";
                        nzdVar.thumb = k1cVar;
                        k1cVar.name = "theme-preview.jpg";
                        if (yueVar != null) {
                            yueVar.x = null;
                            yueVar.w = null;
                            c1dVar = yueVar.r;
                            s7c s7cVar2 = new s7c();
                            s7cVar2.message_colors = new ArrayList<>();
                            String str4 = zueVar.a;
                            int i4 = ave.a;
                            if ("Blue".equals(str4)) {
                                dlbVar = dlb.b;
                            } else if ("Day".equals(str4)) {
                                dlbVar = dlb.c;
                            } else if ("Dark Blue".equals(str4)) {
                                dlbVar = dlb.e;
                            } else if ("Arctic Blue".equals(str4)) {
                                dlbVar = dlb.a;
                            } else if ("Night".equals(str4)) {
                                dlbVar = dlb.d;
                            }
                            s7cVar2.base_theme = dlbVar;
                            s7cVar2.accent_color = yueVar.c;
                            int i5 = yueVar.d;
                            if (i5 != 0) {
                                s7cVar2.flags |= 8;
                                s7cVar2.outbox_accent_color = i5;
                            }
                            int i6 = yueVar.e;
                            if (i6 != 0) {
                                s7cVar2.message_colors.add(Integer.valueOf(i6));
                                s7cVar2.flags |= 1;
                                int i7 = yueVar.f;
                                if (i7 != 0) {
                                    s7cVar2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = yueVar.g;
                                    if (i8 != 0) {
                                        s7cVar2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = yueVar.h;
                                        if (i9 != 0) {
                                            s7cVar2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                s7cVar2.message_colors_animated = yueVar.i;
                            }
                            s7cVar2.flags |= 2;
                            s7cVar2.wallpaper_settings = new kbd();
                            if (TextUtils.isEmpty(yueVar.o)) {
                                f8c f8cVar = new f8c();
                                f8cVar.id = 0L;
                                s7cVar2.wallpaper = f8cVar;
                            } else {
                                g8c g8cVar = new g8c();
                                g8cVar.slug = yueVar.o;
                                s7cVar2.wallpaper = g8cVar;
                                jbd jbdVar = s7cVar2.wallpaper_settings;
                                jbdVar.intensity = (int) (yueVar.p * 100.0f);
                                jbdVar.flags |= 8;
                            }
                            jbd jbdVar2 = s7cVar2.wallpaper_settings;
                            jbdVar2.motion = yueVar.q;
                            long j = yueVar.j;
                            if (j != 0) {
                                jbdVar2.background_color = (int) j;
                                jbdVar2.flags |= 1;
                            }
                            long j2 = yueVar.k;
                            if (j2 != 0) {
                                jbdVar2.second_background_color = (int) j2;
                                jbdVar2.flags |= 16;
                                jbdVar2.rotation = pm.u1(yueVar.n, true);
                            }
                            long j3 = yueVar.l;
                            if (j3 != 0) {
                                jbd jbdVar3 = s7cVar2.wallpaper_settings;
                                jbdVar3.third_background_color = (int) j3;
                                jbdVar3.flags |= 32;
                            }
                            long j4 = yueVar.m;
                            if (j4 != 0) {
                                jbd jbdVar4 = s7cVar2.wallpaper_settings;
                                jbdVar4.fourth_background_color = (int) j4;
                                jbdVar4.flags |= 64;
                            }
                            s7cVar = s7cVar2;
                        } else {
                            zueVar.O = null;
                            zueVar.N = null;
                            c1dVar = zueVar.J;
                            s7cVar = null;
                        }
                        zue zueVar3 = zueVar;
                        gg7Var = this;
                        getConnectionsManager().sendRequest(nzdVar, new zo0(gg7Var, (Object) c1dVar, (Object) zueVar3, (Object) s7cVar, (Object) yueVar, (byte) 9));
                    }
                } else {
                    ozd ozdVar = new ozd();
                    ozdVar.file = k1cVar3;
                    ozdVar.mime_type = "image/jpeg";
                    vue vueVar = gg7Var.P2;
                    String str5 = gg7Var.O2;
                    kbd kbdVar = new kbd();
                    kbdVar.blur = vueVar.i;
                    kbdVar.motion = vueVar.j;
                    ozdVar.settings = kbdVar;
                    vue vueVar2 = gg7Var.P2;
                    vueVar2.r = 1.0f;
                    vueVar2.s = new ArrayList();
                    gg7Var.P2.s.add(Integer.valueOf(gg7Var.getConnectionsManager().sendRequest(ozdVar, new gv0((Object) gg7Var, (Object) vueVar, (Object) kbdVar, str5, (byte) 10))));
                }
                gg7Var = this;
            } else {
                cle cleVar = new cle();
                cleVar.file = k1cVar3;
                cleVar.flags |= 1;
                gg7Var.getConnectionsManager().sendRequest(cleVar, new ja7(gg7Var, (byte) 5));
            }
        } else if (i == ws7.X1) {
            String str6 = (String) objArr[0];
            String str7 = gg7Var.L2;
            if (str7 == null || !str7.equals(str6)) {
                String str8 = gg7Var.O2;
                if (str8 == null || !str8.equals(str6)) {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof zue;
                    int i10 = ws7.O2;
                    if (z) {
                        zue zueVar4 = (zue) remove;
                        zueVar4.O = null;
                        zueVar4.N = null;
                        gg7Var.getNotificationCenter().k(i10, zueVar4, null);
                    } else if (remove instanceof yue) {
                        yue yueVar3 = (yue) remove;
                        yueVar3.u = null;
                        gg7Var.getNotificationCenter().k(i10, yueVar3.b, yueVar3);
                    }
                } else {
                    gg7Var.O2 = null;
                    gg7Var.P2 = null;
                }
            } else {
                gg7Var.L2 = null;
            }
        }
        if (i == ws7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = gg7Var.O2;
            if (str10 == null || !str10.equals(str9)) {
                return;
            }
            gg7Var.P2.r = ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue();
            return;
        }
        int i11 = ws7.J;
        SparseArray sparseArray = gg7Var.a0;
        if (i != i11) {
            if (i != ws7.n0) {
                if (i == ws7.o5) {
                    gg7Var.c3(false);
                    gg7Var.getContactsController().J(true);
                    if ((!gg7Var.W3 || gg7Var.getUserConfig().p()) && !gg7Var.getUserConfig().p()) {
                        return;
                    }
                    gg7Var.getNotificationCenter().k(ws7.s3, new Object[0]);
                    return;
                }
                return;
            }
            fac facVar = (fac) objArr[0];
            if (facVar.peer_id.channel_id != 0 || (z77Var = (z77) sparseArray.get(facVar.id)) == null) {
                return;
            }
            z77Var.k.media = z77.s1(facVar);
            if (z77.s1(facVar).ttl_seconds != 0) {
                if ((z77.s1(facVar).photo instanceof TLRPC.TL_photoEmpty) || (z77.s1(facVar).document instanceof TLRPC.TL_documentEmpty)) {
                    z77Var.b6();
                    gg7Var.getNotificationCenter().k(ws7.h0, new Object[0]);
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
        ArrayList arrayList = (ArrayList) gg7Var.X.f(l.longValue());
        for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
            z77 z77Var2 = (z77) arrayList.get(i12);
            if (z77Var2 != null && (z77Var2.j1() == num.intValue() || z77Var2.k.local_id == num.intValue())) {
                z77Var2.k.id = num2.intValue();
                z77Var2.k.send_state = 0;
            }
            z77 z77Var3 = (z77) sparseArray.get(num.intValue());
            if (z77Var3 != null) {
                sparseArray.remove(num.intValue());
                sparseArray.put(num2.intValue(), z77Var3);
            }
        }
        qub qubVar = (qub) gg7Var.W.f(l.longValue());
        if (qubVar != null && qubVar.top_message == num.intValue()) {
            qubVar.top_message = num2.intValue();
            gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
        }
        if (nth.y(l.longValue())) {
            lqb lqbVar = (lqb) gg7Var.h1.f(-l.longValue());
            iqb O0 = gg7Var.O0(Long.valueOf(-l.longValue()));
            if (O0 == null || gd2.N(O0) || z77.t3(num2.intValue()) || lqbVar == null || lqbVar.slowmode_seconds == 0) {
                return;
            }
            lqbVar.slowmode_next_send_date = gg7Var.getConnectionsManager().getCurrentTime() + lqbVar.slowmode_seconds;
            lqbVar.flags |= 262144;
            gg7Var.getMessagesStorage().U1(lqbVar, false);
        }
    }

    public final void e(z77 z77Var, b1d b1dVar) {
        z77 z77Var2 = z77Var;
        if (z77Var2 == null || z77Var2.k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(z77Var2);
        hba sendMessagesHelper = getSendMessagesHelper();
        long E0 = z77.E0(z77Var2.k);
        boolean z = !z77.z3(z77Var2.k);
        fac facVar = z77Var2.k;
        if (facVar.suggested_post == null) {
            z77Var2 = null;
        }
        sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, z77Var2, -1, 0L, nth.n(facVar.saved_peer_id), ha7.b(b1dVar));
    }

    public final void e0(long j, s8d s8dVar) {
        f0(j, s8dVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return uv2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        iqb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final yq e2() {
        yq yqVar = this.Q2;
        if (yqVar != null) {
            return yqVar;
        }
        yq yqVar2 = new yq(this.currentAccount, (byte) 20);
        this.Q2 = yqVar2;
        return yqVar2;
    }

    public final void e3(Long l, c14 c14Var, int i) {
        HashSet hashSet = this.s1;
        if (c14Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        w2e w2eVar = new w2e();
        l.getClass();
        w2eVar.channel = k1(O0(l));
        w2eVar.filter = new dqb((byte) 3);
        w2eVar.offset = 0;
        w2eVar.limit = i;
        getConnectionsManager().sendRequest(w2eVar, new ub5(this, l, c14Var, (byte) 22));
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
            ic6 ic6Var = new ic6(this, (byte) 27);
            arrayList = this.a1;
            Collections.sort(arrayList, ic6Var);
        } else if (i == 1) {
            ic6 ic6Var2 = new ic6((byte) 28);
            arrayList = this.b1;
            Collections.sort(arrayList, ic6Var2);
        } else if (i == 2) {
            ic6 ic6Var3 = new ic6((byte) 29);
            arrayList = this.c1;
            Collections.sort(arrayList, ic6Var3);
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i2 == 2) {
                g8d g8dVar = (g8d) arrayList.get(0);
                if (i == 0) {
                    getMessagesStorage().R1(g8dVar instanceof m8d ? g8dVar.seq_start : g8dVar.seq);
                } else if (i == 1) {
                    getMessagesStorage().P1(g8dVar.pts);
                } else {
                    getMessagesStorage().Q1(g8dVar.pts);
                }
            }
            boolean z2 = false;
            while (arrayList.size() > 0) {
                g8d g8dVar2 = (g8d) arrayList.get(0);
                if (i == 0) {
                    int i3 = g8dVar2 instanceof m8d ? g8dVar2.seq_start : g8dVar2.seq;
                    wi7 messagesStorage = getMessagesStorage();
                    messagesStorage.K();
                    if (messagesStorage.w + 1 != i3) {
                        wi7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.K();
                        if (messagesStorage2.w != i3) {
                            wi7 messagesStorage3 = getMessagesStorage();
                            messagesStorage3.K();
                        }
                    }
                    z = false;
                } else if (i == 1) {
                    int i4 = g8dVar2.pts;
                    wi7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.K();
                    if (i4 > messagesStorage4.r) {
                        wi7 messagesStorage5 = getMessagesStorage();
                        messagesStorage5.K();
                    }
                    z = 2;
                } else {
                    if (i == 2) {
                        int i5 = g8dVar2.pts;
                        wi7 messagesStorage6 = getMessagesStorage();
                        messagesStorage6.K();
                        if (i5 > messagesStorage6.s) {
                            wi7 messagesStorage7 = getMessagesStorage();
                            messagesStorage7.K();
                        }
                        z = 2;
                    }
                    z = false;
                }
                if (!z) {
                    d4(g8dVar2, true);
                    arrayList.remove(0);
                    z2 = true;
                } else {
                    if (z) {
                        if (a2(i) == 0 || (!z2 && Math.abs(System.currentTimeMillis() - a2(i)) > 1500)) {
                            if (n21.a) {
                                qe4.b("HOLE IN UPDATES QUEUE - getDifference");
                            }
                            h5(i, 0L);
                            arrayList.clear();
                            Z0();
                            return;
                        }
                        if (n21.a) {
                            qe4.b("HOLE IN UPDATES QUEUE - will wait more time");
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
            if (n21.a) {
                qe4.b("UPDATES QUEUE PROCEED - OK");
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

    public final void f(iqb iqbVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pm.h3(new ib7(this, iqbVar, (byte) 0));
        } else {
            g(iqbVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(long j, s8d s8dVar, iqb iqbVar, boolean z, boolean z2) {
        h4c q1;
        z7e z7eVar;
        z7e z7eVar2;
        if (s8dVar != null) {
            q1 = q1(s8dVar);
        } else if (iqbVar == null) {
            return;
        } else {
            q1 = o1(iqbVar);
        }
        iqb O0 = O0(Long.valueOf(j));
        boolean T = gd2.T(O0);
        if (T) {
            if (!iif.D(s8dVar)) {
                if (gd2.Y(O0)) {
                    s4e s4eVar = new s4e();
                    s4eVar.participant = q1;
                    s4eVar.community = k1(O0);
                    z7eVar2 = s4eVar;
                } else {
                    h2e h2eVar = new h2e();
                    h2eVar.channel = k1(O0);
                    h2eVar.participant = q1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    h2eVar.banned_rights = tL_chatBannedRights;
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
                    z7eVar2 = h2eVar;
                }
                z7eVar = z7eVar2;
            } else if (O0.creator && z) {
                c2e c2eVar = new c2e();
                c2eVar.channel = k1(O0);
                z7eVar = c2eVar;
            } else {
                a3e a3eVar = new a3e();
                a3eVar.channel = k1(O0);
                z7eVar = a3eVar;
            }
        } else if (z) {
            y7e y7eVar = new y7e();
            y7eVar.chat_id = j;
            getConnectionsManager().sendRequest(y7eVar, new mf1((byte) 2));
            return;
        } else {
            z7e z7eVar3 = new z7e();
            z7eVar3.chat_id = j;
            z7eVar3.user_id = u1(s8dVar);
            z7eVar3.revoke_history = true;
            z7eVar = z7eVar3;
        }
        if (iif.D(s8dVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(z7eVar, new lb7(this, T, s8dVar, j), 64);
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
        if (hoa.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new e9e((byte) 11), new ja7(this, (byte) 24));
    }

    public final void f4(boolean z, iqb iqbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        if (iqbVar != null) {
            Long valueOf = Long.valueOf(iqbVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            iqb iqbVar2 = (iqb) concurrentHashMap.get(valueOf);
            if (iqbVar2 != iqbVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (iqbVar2 != null && !TextUtils.isEmpty(iqbVar2.username)) {
                    concurrentHashMap2.remove(iqbVar2.username.toLowerCase());
                }
                if (iqbVar2 != null && iqbVar2.usernames != null) {
                    for (int i5 = 0; i5 < iqbVar2.usernames.size(); i5++) {
                        sad sadVar = iqbVar2.usernames.get(i5);
                        if (sadVar != null && !TextUtils.isEmpty(sadVar.username)) {
                            concurrentHashMap2.remove(sadVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(iqbVar.username)) {
                    concurrentHashMap2.put(iqbVar.username.toLowerCase(), iqbVar);
                }
                if (iqbVar.usernames != null) {
                    for (int i6 = 0; i6 < iqbVar.usernames.size(); i6++) {
                        sad sadVar2 = iqbVar.usernames.get(i6);
                        if (sadVar2 != null && !TextUtils.isEmpty(sadVar2.username) && sadVar2.active) {
                            concurrentHashMap2.put(sadVar2.username.toLowerCase(), iqbVar);
                        }
                    }
                }
                C5(-iqbVar.id, iqbVar.emoji_status);
                if (iqbVar2 != null && iqbVar2.access_hash == 0) {
                    long j = iqbVar.fromMessageDialogId;
                    if (j != 0 && (i4 = iqbVar.fromMessageId) != 0) {
                        iqbVar2.fromMessageDialogId = j;
                        iqbVar2.fromMessageId = i4;
                    }
                }
                byte b = 3;
                byte b2 = 4;
                if (!iqbVar.min) {
                    if (!z) {
                        if (iqbVar2 != null) {
                            if (iqbVar.version != iqbVar2.version) {
                                this.u1.delete(iqbVar.id);
                            }
                            int i7 = iqbVar2.participants_count;
                            if (i7 != 0 && iqbVar.participants_count == 0) {
                                iqbVar.participants_count = i7;
                                iqbVar.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = iqbVar2.banned_rights;
                            int i8 = tL_chatBannedRights != null ? tL_chatBannedRights.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = iqbVar.banned_rights;
                            int i9 = tL_chatBannedRights2 != null ? tL_chatBannedRights2.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = iqbVar2.default_banned_rights;
                            int i10 = tL_chatBannedRights3 != null ? tL_chatBannedRights3.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = iqbVar.default_banned_rights;
                            int i11 = tL_chatBannedRights4 != null ? tL_chatBannedRights4.flags : 0;
                            iqbVar2.default_banned_rights = tL_chatBannedRights4;
                            int i12 = iqbVar2.flags;
                            if (tL_chatBannedRights4 == null) {
                                i2 = i12 & (-262145);
                                iqbVar2.flags = i2;
                            } else {
                                i2 = i12 | 262144;
                                iqbVar2.flags = i2;
                            }
                            iqbVar2.banned_rights = tL_chatBannedRights2;
                            if (tL_chatBannedRights2 == null) {
                                i3 = i2 & (-32769);
                                iqbVar2.flags = i3;
                            } else {
                                i3 = i2 | 32768;
                                iqbVar2.flags = i3;
                            }
                            jqb jqbVar = iqbVar.admin_rights;
                            iqbVar2.admin_rights = jqbVar;
                            if (jqbVar == null) {
                                iqbVar2.flags = i3 & (-16385);
                            } else {
                                iqbVar2.flags = i3 | TLObject.FLAG_14;
                            }
                            if (iqbVar.stories_hidden_min) {
                                iqbVar.stories_hidden = iqbVar2.stories_hidden;
                            }
                            if (i8 != i9 || i10 != i11) {
                                pm.h3(new ib7(this, iqbVar, b));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    } else if (iqbVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    } else if (iqbVar2.min) {
                        iqbVar.title = iqbVar2.title;
                        iqbVar.photo = iqbVar2.photo;
                        iqbVar.broadcast = iqbVar2.broadcast;
                        iqbVar.verified = iqbVar2.verified;
                        iqbVar.megagroup = iqbVar2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = iqbVar2.default_banned_rights;
                        if (tL_chatBannedRights5 != null) {
                            iqbVar.default_banned_rights = tL_chatBannedRights5;
                            iqbVar.flags |= 262144;
                        }
                        jqb jqbVar2 = iqbVar2.admin_rights;
                        if (jqbVar2 != null) {
                            iqbVar.admin_rights = jqbVar2;
                            iqbVar.flags |= TLObject.FLAG_14;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights6 = iqbVar2.banned_rights;
                        if (tL_chatBannedRights6 != null) {
                            iqbVar.banned_rights = tL_chatBannedRights6;
                            iqbVar.flags |= 32768;
                        }
                        String str = iqbVar2.username;
                        if (str != null) {
                            iqbVar.username = str;
                            i = iqbVar.flags | 64;
                            iqbVar.flags = i;
                        } else {
                            i = iqbVar.flags & (-65);
                            iqbVar.flags = i;
                            iqbVar.username = null;
                        }
                        int i13 = iqbVar2.participants_count;
                        if (i13 != 0 && iqbVar.participants_count == 0) {
                            iqbVar.participants_count = i13;
                            iqbVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    }
                    f(iqbVar);
                } else if (iqbVar2 == null) {
                    concurrentHashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                    f(iqbVar);
                } else if (!z) {
                    LruCache lruCache = (LruCache) e2().c;
                    String str2 = iqbVar2.username;
                    if (str2 != null && !TextUtils.equals(str2, iqbVar.username)) {
                        lruCache.remove(iqbVar2.username);
                        String str3 = iqbVar.username;
                        if (str3 != null) {
                            lruCache.put(str3, new hif(-iqbVar.id));
                        }
                    }
                    iqbVar2.title = iqbVar.title;
                    iqbVar2.photo = iqbVar.photo;
                    iqbVar2.broadcast = iqbVar.broadcast;
                    iqbVar2.verified = iqbVar.verified;
                    iqbVar2.megagroup = iqbVar.megagroup;
                    iqbVar2.call_not_empty = iqbVar.call_not_empty;
                    iqbVar2.call_active = iqbVar.call_active;
                    iqbVar2.monoforum = iqbVar.monoforum;
                    iqbVar2.broadcast_messages_allowed = iqbVar.broadcast_messages_allowed;
                    if ((iqbVar.flags2 & 262144) != 0) {
                        iqbVar2.linked_monoforum_id = iqbVar.linked_monoforum_id;
                        iqbVar2.flags2 |= 262144;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = iqbVar.default_banned_rights;
                    if (tL_chatBannedRights7 != null) {
                        iqbVar2.default_banned_rights = tL_chatBannedRights7;
                        iqbVar2.flags |= 262144;
                    }
                    jqb jqbVar3 = iqbVar.admin_rights;
                    if (jqbVar3 != null) {
                        iqbVar2.admin_rights = jqbVar3;
                        iqbVar2.flags |= TLObject.FLAG_14;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = iqbVar.banned_rights;
                    if (tL_chatBannedRights8 != null) {
                        iqbVar2.banned_rights = tL_chatBannedRights8;
                        iqbVar2.flags |= 32768;
                    }
                    String str4 = iqbVar.username;
                    if (str4 != null) {
                        iqbVar2.username = str4;
                        iqbVar2.flags |= 64;
                    } else {
                        iqbVar2.flags &= -65;
                        iqbVar2.username = null;
                    }
                    int i14 = iqbVar.participants_count;
                    if (i14 != 0) {
                        iqbVar2.participants_count = i14;
                    }
                    f(iqbVar2);
                    boolean z2 = iqbVar2.forum;
                    boolean z3 = iqbVar.forum;
                    if (z2 != z3) {
                        iqbVar2.forum = z3;
                        int i15 = iqbVar2.flags;
                        if (z3) {
                            iqbVar2.flags = i15 | TLObject.FLAG_30;
                        } else {
                            iqbVar2.flags = i15 & (-1073741825);
                        }
                        getNotificationCenter().k(ws7.A5, Long.valueOf(iqbVar.id), Boolean.valueOf(iqbVar.forum), Boolean.valueOf(iqbVar.forum_tabs), Boolean.valueOf(iqbVar.forum_sidebar));
                    }
                }
                if (iqbVar2 != null && iqbVar2.forum != iqbVar.forum) {
                    pm.h3(new ib7(this, iqbVar, b2));
                }
                if (iqbVar2 != null && iqbVar2.collapsed_in_dialogs != iqbVar.collapsed_in_dialogs) {
                    pm.h3(new ib7(this, iqbVar, (byte) 5));
                }
                if (iqbVar instanceof bub) {
                    long j2 = iqbVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().J0(j2, false, null, false, false, 0);
                        h3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void f5(long j, s8d s8dVar, iqb iqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, p11 p11Var) {
        if ((s8dVar == null && iqbVar == null) || tL_chatBannedRights == null) {
            return;
        }
        h2e h2eVar = new h2e();
        h2eVar.channel = j1(j);
        if (s8dVar != null) {
            h2eVar.participant = q1(s8dVar);
        } else {
            h2eVar.participant = o1(iqbVar);
        }
        h2eVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(h2eVar, new sb5(this, j, p11Var, eVar, h2eVar, z));
    }

    public final void g(iqb iqbVar) {
        Long valueOf = Long.valueOf(iqbVar.id);
        HashMap hashMap = this.h;
        iqb iqbVar2 = (iqb) hashMap.get(valueOf);
        boolean z = iqbVar.call_active;
        int i = ws7.B2;
        if (z && iqbVar.call_not_empty && iqbVar.migrated_to == null && !gd2.r0(iqbVar)) {
            if (iqbVar2 == null) {
                hashMap.put(Long.valueOf(iqbVar.id), iqbVar);
                getNotificationCenter().k(i, new Object[0]);
                return;
            }
            return;
        }
        if (iqbVar2 == null) {
            return;
        }
        hashMap.remove(Long.valueOf(iqbVar.id));
        getNotificationCenter().k(i, new Object[0]);
    }

    public final void g0(long j, int i, long j2) {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new mh7(messagesStorage, i, j, j2, (byte) 5));
        e8e e8eVar = new e8e();
        e8eVar.peer = n1(j);
        e8eVar.participant = n1(j2);
        e8eVar.msg_id = i;
        getConnectionsManager().sendRequestTyped(e8eVar, new mc((byte) 0), new mb7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (TLObject) this.e.get(str.toLowerCase());
    }

    public final void g3(int i, int i2, int i3, boolean z, gb7 gb7Var) {
        long j;
        h4c n4cVar;
        bm6 bm6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (sparseBooleanArray.get(i) || this.j2) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i4 = ws7.r;
        getNotificationCenter().k(i4, new Object[0]);
        if (n21.a) {
            StringBuilder p = os2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
            p.append(i3);
            p.append(" cache = ");
            p.append(z);
            qe4.b(p.toString());
        }
        long[] jArr = null;
        if (z) {
            wi7 messagesStorage = getMessagesStorage();
            int i5 = i2 == 0 ? 0 : this.X1.get(i, 0);
            boolean z2 = i == 0 && i2 == 0;
            if (z2 && (m = (bm6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                jArr = new long[m];
                for (int i6 = 0; i6 < m; i6++) {
                    if (((bm6) bm6Var.n(i6)).f(0L) != null) {
                        jArr[i6] = bm6Var.j(i6);
                    }
                }
            }
            messagesStorage.a.b(new tg7(messagesStorage, i, i5, i3, jArr, z2));
            return;
        }
        w9e w9eVar = new w9e();
        w9eVar.limit = i3;
        w9eVar.exclude_pinned = true;
        if (i != 0) {
            w9eVar.flags |= 2;
            w9eVar.folder_id = i;
        }
        long[] g = getUserConfig().g(i);
        long j2 = g[0];
        if (j2 == -1) {
            ArrayList Y0 = Y0(i);
            int size = Y0.size() - 1;
            while (true) {
                if (size < 0) {
                    w9eVar.offset_peer = new p4c();
                    break;
                }
                qub qubVar = (qub) Y0.get(size);
                if (!qubVar.pinned && !nth.B(qubVar.id) && qubVar.top_message > 0) {
                    ArrayList arrayList = (ArrayList) this.X.f(qubVar.id);
                    z77 z77Var = null;
                    if (arrayList != null) {
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            z77 z77Var2 = (z77) arrayList.get(i7);
                            if (z77Var2 != null && (z77Var == null || z77Var2.j1() > z77Var.j1())) {
                                z77Var = (z77) arrayList.get(i7);
                            }
                        }
                    }
                    if (z77Var != null && z77Var.j1() > 0) {
                        fac facVar = z77Var.k;
                        w9eVar.offset_date = facVar.date;
                        w9eVar.offset_id = facVar.id;
                        bnc bncVar = facVar.peer_id;
                        long j3 = bncVar.channel_id;
                        if (j3 == 0) {
                            j3 = bncVar.chat_id;
                            if (j3 == 0) {
                                j = bncVar.user_id;
                                w9eVar.offset_peer = n1(j);
                            }
                        }
                        j = -j3;
                        w9eVar.offset_peer = n1(j);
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
            w9eVar.offset_id = i8;
            w9eVar.offset_date = (int) g[1];
            if (i8 == 0) {
                w9eVar.offset_peer = new p4c();
            } else {
                if (g[4] != 0) {
                    n4cVar = new j4c();
                    w9eVar.offset_peer = n4cVar;
                    n4cVar.channel_id = g[4];
                } else if (g[2] != 0) {
                    r4c r4cVar = new r4c();
                    w9eVar.offset_peer = r4cVar;
                    r4cVar.user_id = g[2];
                    n4cVar = r4cVar;
                } else {
                    n4cVar = new n4c();
                    w9eVar.offset_peer = n4cVar;
                    n4cVar.chat_id = g[3];
                }
                n4cVar.access_hash = g[5];
            }
        }
        getConnectionsManager().sendRequest(w9eVar, new uc7(this, i, i3, gb7Var, (byte) 0));
    }

    public final void g4(lqb lqbVar) {
        this.h1.k(lqbVar.id, lqbVar);
        this.o4.X(-lqbVar.id);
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
        tL_userForeign_old2.photo = new s9d();
        n4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new s9d();
        n4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, h4c h4cVar) {
        long m = nth.m(h4cVar);
        int[] iArr = {i};
        sc2 sc2Var = new sc2(this, m, j, h4cVar, i, iArr);
        if (iArr[0] > 0 || m != 0) {
            sc2Var.run();
            return;
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ag6((Object) messagesStorage, j, (Object) new cu1(iArr, sc2Var, (byte) 1), (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.V.get(java.lang.Long.valueOf(r2)) == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h3(final int i, final long j, boolean z) {
        pae paeVar;
        boolean z2 = this.u1.get(j, 0L) > 0;
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.q1;
        if (hashSet.contains(valueOf)) {
            return;
        }
        if (z || !z2) {
            hashSet.add(Long.valueOf(j));
            final long j2 = -j;
            final iqb O0 = O0(Long.valueOf(j));
            if (gd2.T(O0)) {
                s2e s2eVar = new s2e();
                s2eVar.channel = k1(O0);
                d3(j, !z2);
                paeVar = s2eVar;
            } else {
                pae paeVar2 = new pae();
                paeVar2.chat_id = j;
                if (this.U.get(Long.valueOf(j2)) != null) {
                    paeVar = paeVar2;
                }
                r4(null, j2);
                paeVar = paeVar2;
            }
            int sendRequest = getConnectionsManager().sendRequest(paeVar, new RequestDelegate() { // from class: le7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    gg7 gg7Var = gg7.this;
                    ConcurrentHashMap concurrentHashMap = gg7Var.V;
                    ConcurrentHashMap concurrentHashMap2 = gg7Var.U;
                    long j3 = j;
                    if (jxbVar != null) {
                        pm.h3(new wb7(gg7Var, jxbVar, j3, (byte) 1));
                        return;
                    }
                    qld qldVar = (qld) tLObject;
                    gg7Var.getMessagesStorage().s1(qldVar.users, qldVar.chats, true, true);
                    gg7Var.getMessagesStorage().U1(qldVar.full_chat, false);
                    t8b S1 = gg7Var.S1();
                    qnc qncVar = qldVar.full_chat.stories;
                    long j4 = j2;
                    S1.p0(j4, qncVar);
                    gf2.e(gg7Var.currentAccount).p(-j3, qldVar.full_chat.wallpaper);
                    if (gd2.T(O0)) {
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            num = Integer.valueOf(gg7Var.getMessagesStorage().W(j4, false));
                        }
                        concurrentHashMap2.put(Long.valueOf(j4), Integer.valueOf(Math.max(qldVar.full_chat.read_inbox_max_id, num.intValue())));
                        if (qldVar.full_chat.read_inbox_max_id > num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            h6d h6dVar = new h6d();
                            h6dVar.channel_id = j3;
                            lqb lqbVar = qldVar.full_chat;
                            h6dVar.max_id = lqbVar.read_inbox_max_id;
                            h6dVar.still_unread_count = lqbVar.unread_count;
                            arrayList.add(h6dVar);
                            gg7Var.c4(arrayList, null, null, false, 0);
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(gg7Var.getMessagesStorage().W(j4, true));
                        }
                        concurrentHashMap.put(Long.valueOf(j4), Integer.valueOf(Math.max(qldVar.full_chat.read_outbox_max_id, num2.intValue())));
                        if (qldVar.full_chat.read_outbox_max_id > num2.intValue()) {
                            ArrayList arrayList2 = new ArrayList();
                            i6d i6dVar = new i6d();
                            i6dVar.channel_id = j3;
                            i6dVar.max_id = qldVar.full_chat.read_outbox_max_id;
                            arrayList2.add(i6dVar);
                            gg7Var.c4(arrayList2, null, null, false, 0);
                        }
                    }
                    pm.h3(new tc2(gg7Var, j3, qldVar, i, j4));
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
            f4(z, (iqb) arrayList.get(i));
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
        bm6 bm6Var = this.G0;
        SparseArray sparseArray = (SparseArray) bm6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            bm6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((z77) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            z77 z77Var = (z77) arrayList.get(i4);
            if (z77Var.D == 17) {
                mfc mfcVar = z77Var.k.media;
                if (mfcVar instanceof hgc) {
                    soc socVar = ((hgc) mfcVar).poll;
                    if (!socVar.closed && (i = socVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = z77Var.j1();
                    z77 z77Var2 = (z77) sparseArray.get(j1);
                    if (z77Var2 != null) {
                        z77Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, z77Var);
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

    public final void i0(iqb iqbVar, s8d s8dVar, iqb iqbVar2) {
        U(-iqbVar.id, s8dVar != null ? s8dVar.id : iqbVar2 != null ? iqbVar2.id : 0L);
    }

    public final ed2 i1(long j, boolean z, j56 j56Var) {
        c2c c2cVar;
        lqb P0 = P0(j);
        if (P0 == null || (c2cVar = P0.call) == null) {
            return null;
        }
        ed2 ed2Var = (ed2) this.i1.f(c2cVar.id);
        if (ed2Var == null && z) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.r1;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                if (P0.call != null) {
                    wje wjeVar = new wje();
                    wjeVar.call = P0.call;
                    wjeVar.limit = 20;
                    getConnectionsManager().sendRequest(wjeVar, new ec7((Object) this, j, (Object) j56Var, (byte) 11));
                }
            }
        }
        if (ed2Var == null || !(ed2Var.b instanceof ezb)) {
            return ed2Var;
        }
        return null;
    }

    public final void i3(s8d s8dVar, int i, boolean z, yjf yjfVar) {
        if (s8dVar != null) {
            HashSet hashSet = this.m1;
            if (yjfVar == null) {
                if (hashSet.contains(Long.valueOf(s8dVar.id))) {
                    return;
                }
                if (!z && this.n1.get(s8dVar.id) > 0) {
                    return;
                }
            }
            hashSet.add(Long.valueOf(s8dVar.id));
            lne lneVar = new lne();
            lneVar.id = u1(s8dVar);
            long j = s8dVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                r4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(lneVar, new vc7(this, s8dVar, j, yjfVar, i)), i);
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

    public final void i5(final long j, final s8d s8dVar, jqb jqbVar, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final sf7 sf7Var) {
        if (s8dVar == null || jqbVar == null) {
            return;
        }
        final iqb O0 = O0(Long.valueOf(j));
        final boolean Y = gd2.Y(O0);
        if (gd2.T(O0)) {
            final g2e g2eVar = new g2e();
            g2eVar.channel = k1(O0);
            g2eVar.user_id = u1(s8dVar);
            g2eVar.admin_rights = jqbVar;
            if (!TextUtils.isEmpty(str)) {
                g2eVar.rank = str;
            }
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: wc7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    gg7 gg7Var = gg7.this;
                    if (jxbVar == null) {
                        gg7Var.d4((g8d) tLObject, false);
                        pm.i3(new fe7(gg7Var, j, runnable, (byte) 0), 1000L);
                        return;
                    }
                    boolean equals = "USER_PRIVACY_RESTRICTED".equals(jxbVar.text);
                    sf7 sf7Var2 = sf7Var;
                    if (equals) {
                        iqb iqbVar = O0;
                        if (!gd2.Y(iqbVar) && gd2.y(3, iqbVar)) {
                            pm.h3(new vd7((ss7) gg7Var, (Object) s8dVar, (Object) iqbVar, (Object) sf7Var2, jxbVar, (byte) 1));
                            return;
                        }
                    }
                    pm.h3(new ge7(gg7Var, jxbVar, eVar, g2eVar, z, Y));
                    if (sf7Var2 != null) {
                        pm.h3(new he7(sf7Var2, jxbVar, (byte) 0));
                    }
                }
            };
            if (s8dVar.bot || !z2) {
                getConnectionsManager().sendRequest(g2eVar, requestDelegate);
                return;
            } else {
                k(j, s8dVar, str2, eVar, true, new dk6(this, g2eVar, requestDelegate, (byte) 29), sf7Var);
                return;
            }
        }
        q8e q8eVar = new q8e();
        q8eVar.chat_id = j;
        q8eVar.user_id = u1(s8dVar);
        byte b = 0;
        boolean z4 = z3 || jqbVar.change_info || jqbVar.delete_messages || jqbVar.ban_users || jqbVar.invite_users || jqbVar.pin_messages || jqbVar.add_admins || jqbVar.manage_call;
        q8eVar.is_admin = z4;
        ij3 ij3Var = new ij3(this, j, runnable, eVar, q8eVar, sf7Var);
        if (z4 || z2 || !TextUtils.isEmpty(str2)) {
            k(j, s8dVar, str2, eVar, true, new xc7(this, q8eVar, ij3Var, b), sf7Var);
        } else {
            getConnectionsManager().sendRequest(q8eVar, ij3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(final long j, final s8d s8dVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final sf7 sf7Var, final yjf yjfVar, boolean z2) {
        final boolean z3;
        j7e j7eVar;
        if (s8dVar == null) {
            if (sf7Var != null) {
                sf7Var.i(null);
            }
            if (yjfVar != null) {
                yjfVar.a(null);
                return;
            }
            return;
        }
        final iqb O0 = O0(Long.valueOf(j));
        final boolean T = gd2.T(O0);
        final boolean z4 = T && O0.megagroup;
        final w7c u1 = u1(s8dVar);
        if (str != null && (!T || z4)) {
            mfe mfeVar = new mfe();
            mfeVar.bot = u1;
            if (T) {
                mfeVar.peer = n1(-j);
            } else {
                n4c n4cVar = new n4c();
                mfeVar.peer = n4cVar;
                n4cVar.chat_id = j;
            }
            mfeVar.start_param = str;
            mfeVar.random_id = Utilities.b.nextLong();
            z3 = z2;
            j7eVar = mfeVar;
        } else if (!T) {
            z3 = z2;
            j7e j7eVar2 = new j7e();
            j7eVar2.chat_id = j;
            j7eVar2.fwd_limit = i;
            j7eVar2.user_id = u1;
            j7eVar = j7eVar2;
        } else if (u1 instanceof b8c) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.n;
            if (arrayList.contains(valueOf)) {
                if (sf7Var != null) {
                    sf7Var.i(null);
                    return;
                }
                return;
            } else {
                z2e z2eVar = new z2e();
                z2eVar.channel = j1(j);
                z3 = z2;
                z2eVar.for_news = z3;
                arrayList.add(Long.valueOf(j));
                j7eVar = z2eVar;
            }
        } else {
            z3 = z2;
            y2e y2eVar = new y2e();
            y2eVar.channel = j1(j);
            y2eVar.users.add(u1);
            j7eVar = y2eVar;
        }
        final j7e j7eVar3 = j7eVar;
        getConnectionsManager().sendRequest(j7eVar3, new RequestDelegate() { // from class: sb7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                g8d g8dVar;
                boolean z6;
                s8d s8dVar2;
                byte b;
                gg7 gg7Var;
                e eVar2;
                gg7 gg7Var2 = gg7.this;
                boolean z7 = T;
                w7c w7cVar = u1;
                long j2 = j;
                if (z7 && (w7cVar instanceof b8c)) {
                    pm.h3(new ce7(gg7Var2, j2, (byte) 10));
                }
                yjf yjfVar2 = yjfVar;
                Runnable runnable2 = runnable;
                s8d s8dVar3 = s8dVar;
                if (jxbVar != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(jxbVar.text)) {
                        pm.h3(new a27(yjfVar2, runnable2, (byte) 21));
                        return;
                    }
                    if ("PRIVACY_PREMIUM_REQUIRED".equals(jxbVar.text)) {
                        lnd lndVar = new lnd();
                        lndVar.updates = new l8d();
                        cjc cjcVar = new cjc();
                        cjcVar.user_id = s8dVar3.id;
                        cjcVar.premium_would_allow_invite = true;
                        cjcVar.premium_required_for_pm = true;
                        lndVar.missing_invitees.add(cjcVar);
                        pm.h3(new dd7(gg7Var2, yjfVar2, lndVar, j2, (byte) 0));
                        return;
                    }
                    pm.h3(new ap0(yjfVar2, (byte) 10));
                    if ("USER_ALREADY_PARTICIPANT".equals(jxbVar.text) && z) {
                        if (runnable2 != null) {
                            pm.h3(runnable2);
                            return;
                        }
                        return;
                    }
                    sf7 sf7Var2 = sf7Var;
                    e eVar3 = eVar;
                    TLMethod tLMethod = j7eVar3;
                    boolean z8 = z4;
                    if (sf7Var2 != null) {
                        vu6 vu6Var = new vu6(gg7Var2, sf7Var2, jxbVar, eVar3, tLMethod, z7, z8);
                        gg7Var = gg7Var2;
                        eVar2 = eVar3;
                        pm.h3(vu6Var);
                    } else {
                        gg7Var = gg7Var2;
                        eVar2 = eVar3;
                    }
                    pm.h3(new ed7(gg7Var, sf7Var2, jxbVar, eVar2, tLMethod, z7, z8, w7cVar, (byte) 0));
                    return;
                }
                lnd lndVar2 = null;
                if (tLObject instanceof tld) {
                    g8dVar = ((tld) tLObject).updates;
                } else {
                    if (tLObject instanceof uld) {
                        pm.h3(new bf2(gg7Var2, (uld) tLObject, j2, (byte) 3));
                        return;
                    }
                    if (tLObject instanceof lnd) {
                        lndVar2 = (lnd) tLObject;
                        g8dVar = lndVar2.updates;
                    } else {
                        if (!(tLObject instanceof g8d)) {
                            qe4.d("unexpected " + tLObject + " in addUserToChat");
                            pm.h3(new ap0(yjfVar2, (byte) 11));
                            return;
                        }
                        g8dVar = (g8d) tLObject;
                    }
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= g8dVar.updates.size()) {
                        z6 = false;
                        break;
                    }
                    a2d a2dVar = g8dVar.updates.get(i2);
                    if ((a2dVar instanceof e5d) && (((e5d) a2dVar).message.action instanceof rac)) {
                        z6 = true;
                        break;
                    }
                    i2++;
                }
                gg7Var2.d4(g8dVar, false);
                if (lndVar2 != null && !lndVar2.missing_invitees.isEmpty()) {
                    pm.h3(new fd7((Object) gg7Var2, (Object) g8dVar, (Object) yjfVar2, (Object) lndVar2, j2, (byte) 0));
                    return;
                }
                g8d g8dVar2 = g8dVar;
                if (z7) {
                    if (!z3 && !z6 && (w7cVar instanceof b8c)) {
                        gg7Var2.C0(j2, true);
                    }
                    pm.i3(new ce7(gg7Var2, j2, (byte) 13), 1000L);
                }
                if (z7 && (w7cVar instanceof b8c)) {
                    pm.h3(new ce7(gg7Var2, j2, (byte) 11));
                    s8dVar2 = s8dVar3;
                    b = 1;
                    gg7Var2.getMessagesStorage().Y1(-j2, j2, new ArrayList(), null);
                } else {
                    s8dVar2 = s8dVar3;
                    b = 1;
                }
                if (runnable2 != null) {
                    pm.h3(new xc7(gg7Var2, g8dVar2, runnable2, b));
                }
                if (yjfVar2 != null) {
                    pm.h3(new ap0(yjfVar2, (byte) 9));
                }
                if (iif.D(s8dVar2) && !gd2.V(O0) && z6) {
                    pm.h3(new ce7(gg7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(iqb iqbVar, s8d s8dVar, iqb iqbVar2, int i) {
        long j = s8dVar != null ? s8dVar.id : iqbVar2 != null ? iqbVar2.id : 0L;
        if (i == 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zg7(messagesStorage, -iqbVar.id, j, (byte) 3));
        }
        f2e f2eVar = new f2e();
        f2eVar.channel = k1(iqbVar);
        f2eVar.participant = s8dVar != null ? q1(s8dVar) : o1(iqbVar2);
        getConnectionsManager().sendRequest(f2eVar, new gv0((Object) this, (Object) iqbVar, (Object) s8dVar, (Object) iqbVar2, (byte) 11));
    }

    public final c0c j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, s8d s8dVar, iqb iqbVar) {
        if (s8dVar == null && iqbVar == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.remove("dialog_bar_invite" + j);
        edit.commit();
        if (nth.B(j)) {
            return;
        }
        sce sceVar = new sce();
        if (s8dVar != null) {
            sceVar.peer = n1(s8dVar.id);
        } else {
            sceVar.peer = n1(-iqbVar.id);
        }
        getConnectionsManager().sendRequest(sceVar, new mf1((byte) 2));
    }

    public final void j3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        k3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, j3 != 0 ? i8 : 0, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void j4(long j, svb svbVar) {
        bm6 bm6Var = this.W;
        if (bm6Var.h(j) < 0) {
            if (!gd2.o0(this.currentAccount, j) || gd2.z(this.currentAccount, 24, j)) {
                cw6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                if (size > 0) {
                    qub qubVar = (qub) arrayList.get(size - 1);
                    if (svbVar.date < nth.i(qubVar, mediaDataController.U(qubVar.id, 0L))) {
                        return;
                    }
                }
                evb evbVar = new evb();
                evbVar.id = j;
                evbVar.draft = svbVar;
                evbVar.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                evbVar.flags = (j >= 0 || !gd2.T(O0(Long.valueOf(-j)))) ? 0 : 1;
                bm6Var.k(j, evbVar);
                arrayList.add(evbVar);
                m5(null);
            }
        }
    }

    public final void j5(rfd rfdVar) {
        this.w5 = rfdVar;
        int i = this.currentAccount;
        long j = rfdVar.hash;
        this.x5.g(i, null, rfdVar);
        getNotificationCenter().k(ws7.a6, new Object[0]);
    }

    public final void k(long j, s8d s8dVar, String str, e eVar, boolean z, Runnable runnable, sf7 sf7Var) {
        j(j, s8dVar, 0, str, eVar, z, runnable, sf7Var, null, false);
    }

    public final void k0(x4c x4cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (x4cVar != null) {
            yke ykeVar = new yke();
            ykeVar.id = new ArrayList<>();
            ykeVar.id.add(x4cVar);
            W0(e).e(x4cVar.id);
            getConnectionsManager().sendRequest(ykeVar, null);
            return;
        }
        pf7 W0 = W0(e);
        ArrayList arrayList = W0.b;
        if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
            W0.e(photo.id);
        }
        ale aleVar = new ale();
        aleVar.id = new x4c((byte) 1);
        s8d b2 = b2(Long.valueOf(getUserConfig().e()));
        if (b2 == null) {
            b2 = getUserConfig().f();
        }
        if (b2 == null) {
            return;
        }
        if (b2.photo != null) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zg7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
        }
        getNotificationCenter().k(ws7.l0, new Object[0]);
        getNotificationCenter().k(2, Integer.valueOf(A5));
        getConnectionsManager().sendRequest(aleVar, new ma7(this, e, (byte) 4));
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        a7e a7eVar = new a7e();
        a7eVar.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(a7eVar, new mf1((byte) 2));
        Utilities.d.b(new xa7(this, (byte) 23));
        z4();
    }

    public final void k3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, uze uzeVar, long j4) {
        int i14;
        uze uzeVar2;
        fyb g;
        if (n21.a) {
            StringBuilder o = qp8.o(j, "load messages in chat ", " topic_id ");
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
            qe4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (n21.a && uzeVar == null && i8 == 0) {
            uzeVar2 = new uze("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            uzeVar2 = uzeVar;
        }
        if ((j3 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || nth.B(j))) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new gh7(messagesStorage, uze.d(uzeVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), uzeVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        uze uzeVar3 = uzeVar2;
        iqb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            w5e w5eVar = new w5e();
            w5eVar.peer = n1(j);
            w5eVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(w5eVar, new rjf() { // from class: qc7
                @Override // rjf
                public final void a(Object obj, Object obj2) {
                    qid qidVar = (qid) obj;
                    if (qidVar == null || (qidVar instanceof sid)) {
                        return;
                    }
                    rnd rndVar = new rnd();
                    ArrayList<fxb> arrayList = qidVar.messages;
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        fxb fxbVar = arrayList.get(i15);
                        i15++;
                        rndVar.messages.add(u54.b(fxbVar));
                    }
                    gg7.this.Z3(rndVar, rndVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                }
            }), i5);
            return;
        }
        if (i8 == 5) {
            nbe nbeVar = new nbe();
            nbeVar.shortcut_id = (int) j3;
            nbeVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(nbeVar, new rc7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
            return;
        }
        if (j3 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                ybe ybeVar = new ybe();
                ybeVar.peer = n1(j);
                ybeVar.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(ybeVar, new rc7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!gd2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final gbe gbeVar = new gbe();
                h4c n1 = n1(j);
                z0c z0cVar = new z0c();
                z0cVar.peer = n1;
                gbeVar.peers.add(z0cVar);
                getConnectionsManager().sendRequest(gbeVar, new RequestDelegate() { // from class: tc7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, jxb jxbVar) {
                        gg7 gg7Var = gg7.this;
                        int i15 = i5;
                        if (tLObject == null) {
                            pm.h3(new l76(gg7Var, i15, gbeVar, jxbVar, (byte) 7));
                            return;
                        }
                        ynd yndVar = (ynd) tLObject;
                        if (yndVar.dialogs.isEmpty()) {
                            return;
                        }
                        qub qubVar = yndVar.dialogs.get(0);
                        if (qubVar.top_message != 0) {
                            gmd gmdVar = new gmd();
                            gmdVar.chats = yndVar.chats;
                            gmdVar.users = yndVar.users;
                            gmdVar.dialogs = yndVar.dialogs;
                            gmdVar.messages = yndVar.messages;
                            gg7Var.getMessagesStorage().j1(gmdVar, 2);
                        }
                        gg7Var.k3(j, j2, z, i, i2, i3, false, i4, i15, i6, qubVar.top_message, 0, j3, i9, i10, qubVar.unread_count, i12, z3, qubVar.unread_mentions_count, false, z6, z7, null, 0L);
                    }
                });
                return;
            }
            rae raeVar = new rae();
            raeVar.peer = n1(j);
            if (i6 == 4) {
                raeVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                raeVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                raeVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                raeVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && gd2.T(O0)) {
                raeVar.add_offset = -1;
                raeVar.limit++;
            }
            raeVar.limit = i;
            raeVar.offset_id = i2;
            raeVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(raeVar, new sc7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, raeVar, (byte) 2)), i5);
            return;
        }
        if (i8 == 3 || gd2.p0(O0)) {
            wbe wbeVar = new wbe();
            wbeVar.peer = n1(j3);
            if (gd2.p0(O0)) {
                wbeVar.parent_peer = n1(j);
            }
            if (i6 == 4) {
                wbeVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                wbeVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                wbeVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                wbeVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && gd2.T(O0)) {
                wbeVar.add_offset = -1;
                wbeVar.limit++;
            }
            wbeVar.limit = i;
            wbeVar.offset_id = i2;
            wbeVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(wbeVar, new sc7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, wbeVar, (byte) 0)), i5);
            return;
        }
        if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            k3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, uzeVar3, 0L);
            return;
        }
        if (i8 == 0) {
            rbe rbeVar = new rbe();
            rbeVar.peer = n1(j);
            rbeVar.msg_id = (int) j3;
            rbeVar.offset_date = i3;
            if (i6 == 4) {
                rbeVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                rbeVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                rbeVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                rbeVar.add_offset = (-i) + 10;
            } else if (j < 0 && i2 != 0 && gd2.T(O0)) {
                rbeVar.add_offset = -1;
                rbeVar.limit++;
            }
            rbeVar.limit = i;
            rbeVar.offset_id = i2;
            rbeVar.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(rbeVar, new sc7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, rbeVar)), i5);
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

    public final void l(iqb iqbVar, e eVar, ArrayList arrayList, int i, au2 au2Var, au2 au2Var2, ky7 ky7Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        lnd lndVar = new lnd();
        lndVar.updates = new l8d();
        iqb iqbVar2 = iqbVar;
        long j = iqbVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            s8d s8dVar = (s8d) arrayList.get(i2);
            j(j, s8dVar, i, null, eVar, false, new a27(au2Var, s8dVar, (byte) 26), new jk6(au2Var2, s8dVar, (byte) 13), new dc7(this, lndVar, iArr, size, iqbVar2, ky7Var), false);
            n4(s8dVar, false, false);
            iqbVar2 = iqbVar;
        }
    }

    public final void l2(zue zueVar, yue yueVar, boolean z) {
        c1d c1dVar;
        String str;
        if (yueVar != null) {
            c1dVar = yueVar.r;
            str = yueVar.o;
        } else {
            c1dVar = zueVar.J;
            str = zueVar.e;
        }
        boolean z2 = yueVar == null && zueVar.h;
        boolean z3 = yueVar != null ? yueVar.q : zueVar.n;
        gxd gxdVar = new gxd();
        gxdVar.dark = z;
        if (c1dVar != null) {
            gxdVar.format = "android";
            t7c t7cVar = new t7c();
            t7cVar.id = c1dVar.id;
            t7cVar.access_hash = c1dVar.access_hash;
            gxdVar.theme = t7cVar;
        }
        byte b = 2;
        getConnectionsManager().sendRequest(gxdVar, new mf1(b));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hxd hxdVar = new hxd();
        g8c g8cVar = new g8c();
        g8cVar.slug = str;
        hxdVar.wallpaper = g8cVar;
        kbd kbdVar = new kbd();
        hxdVar.settings = kbdVar;
        kbdVar.blur = z2;
        kbdVar.motion = z3;
        getConnectionsManager().sendRequest(hxdVar, new mf1(b));
    }

    public final void l3(s8d s8dVar, iqb iqbVar, boolean z) {
        long j;
        if (s8dVar != null) {
            j = s8dVar.id;
        } else if (iqbVar == null) {
            return;
        } else {
            j = -iqbVar.id;
        }
        bm6 bm6Var = this.p0;
        if (bm6Var.h(j) < 0) {
            if (n21.a) {
                qe4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (n21.a) {
                    qe4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            bm6Var.k(j, Boolean.TRUE);
            hbe hbeVar = new hbe();
            if (s8dVar != null) {
                hbeVar.peer = n1(s8dVar.id);
            } else {
                hbeVar.peer = n1(-iqbVar.id);
            }
            getConnectionsManager().sendRequest(hbeVar, new ma7(this, j, (byte) 17));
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
        tyd tydVar = new tyd();
        tydVar.flags |= 1;
        tydVar.open_external_browser = z;
        tydVar.url = str;
        getConnectionsManager().sendRequestTyped(tydVar, new mb7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            mf7[] mf7VarArr = this.Q;
            if (i >= mf7VarArr.length) {
                return p2();
            }
            if (w0(mf7VarArr[i])) {
                return true;
            }
            i++;
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(ws7.I5, Integer.valueOf(i));
    }

    public final void m3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            byte b = 0;
            if (getUserConfig().j().getBoolean("2pinnedDialogsLoaded" + i, false)) {
                return;
            }
            sparseIntArray.put(i, 1);
            ibe ibeVar = new ibe();
            ibeVar.folder_id = i;
            getConnectionsManager().sendRequest(ibeVar, new jb7(this, i, b));
        }
    }

    public final void m4(long j, ed2 ed2Var) {
        this.i1.k(ed2Var.b.id, ed2Var);
        this.j1.k(j, ed2Var);
        lqb P0 = P0(j);
        if (P0 != null) {
            P0.call = ed2Var.h(ed2Var.a);
        }
        getNotificationCenter().k(ws7.x2, Long.valueOf(j), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
        h3(0, j, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x031c, code lost:
    
        if (r6 < r29.R) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04d6, code lost:
    
        if ((r3 > r19 ? gd2.v0(r2, w1(r2).b2(java.lang.Long.valueOf(r3))) : gd2.X(r2, w1(r2).O0(java.lang.Long.valueOf(-r3)))) == false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(bm6 bm6Var) {
        boolean z;
        TLRPC.EncryptedChat c1;
        iqb O0;
        ArrayList arrayList;
        TLRPC.EncryptedChat c12;
        s8d f;
        qub qubVar;
        long j;
        long j2;
        jqb jqbVar;
        iqb iqbVar;
        boolean z2;
        boolean z3;
        jqb jqbVar2;
        jqb jqbVar3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        fac facVar;
        int i;
        iqb O02;
        LongSparseIntArray longSparseIntArray;
        bm6 bm6Var2;
        LongSparseIntArray longSparseIntArray2;
        if (bm6Var == null && a.x) {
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
        bm6 bm6Var3 = this.W;
        LongSparseIntArray longSparseIntArray3 = this.P4;
        longSparseIntArray3.clear();
        LongSparseIntArray longSparseIntArray4 = this.Q4;
        longSparseIntArray4.clear();
        bm6 bm6Var4 = this.S4;
        bm6Var4.b();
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
            qub qubVar2 = (qub) arrayList2.get(i2);
            if (qubVar2 instanceof fvb) {
                long j3 = qubVar2.community_id;
                iqb O03 = O0(Long.valueOf(j3));
                if ((O03 == null || O03.collapsed_in_dialogs) && bm6Var4.f(j3) == null) {
                    bm6Var4.k(j3, qubVar2);
                    i2++;
                } else {
                    arrayList2.remove(i2);
                    i2--;
                    size--;
                    i2++;
                }
            } else {
                long j4 = qubVar2.id;
                if (j4 < 0) {
                    iqb O04 = O0(Long.valueOf(-j4));
                    if (gd2.Y(O04)) {
                        arrayList2.remove(i2);
                        i2--;
                        size--;
                    } else if (gd2.X(this.currentAccount, O04)) {
                        long j5 = O04.linked_community_id;
                        longSparseIntArray3.put(j5, Math.max(longSparseIntArray3.get(j5), qubVar2.last_message_date));
                        longSparseIntArray4.put(j5, X0(qubVar2) + longSparseIntArray4.get(j5));
                        if (qubVar2.unread_mark) {
                            longSparseIntArray5.put(j5, 1);
                        }
                    }
                } else if (j4 > 0) {
                    s8d b2 = b2(Long.valueOf(j4));
                    if (gd2.v0(this.currentAccount, b2)) {
                        long j6 = b2.linked_community_id;
                        longSparseIntArray3.put(j6, Math.max(longSparseIntArray3.get(j6), qubVar2.last_message_date));
                        longSparseIntArray4.put(j6, X0(qubVar2) + longSparseIntArray4.get(j6));
                        if (qubVar2.unread_mark) {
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
        gmd gmdVar = null;
        while (i3 < size2) {
            boolean z4 = z;
            long keyAt = longSparseIntArray3.keyAt(i3);
            int valueAt = longSparseIntArray3.valueAt(i3);
            long j8 = j7;
            int i4 = longSparseIntArray4.get(keyAt);
            boolean z6 = longSparseIntArray5.get(keyAt) > 0 ? z4 : false;
            LongSparseIntArray longSparseIntArray6 = longSparseIntArray3;
            qub qubVar3 = (qub) bm6Var4.f(keyAt);
            if (qubVar3 != null) {
                qubVar3.unread_count = i4;
                qubVar3.last_message_date = valueAt;
                qubVar3.unread_mark = z6;
                longSparseIntArray = longSparseIntArray4;
                bm6Var2 = bm6Var4;
                longSparseIntArray2 = longSparseIntArray5;
            } else {
                longSparseIntArray = longSparseIntArray4;
                long j9 = -keyAt;
                bm6Var2 = bm6Var4;
                qub qubVar4 = (qub) bm6Var3.f(j9);
                longSparseIntArray2 = longSparseIntArray5;
                if (qubVar4 instanceof fvb) {
                    qubVar4.unread_count = i4;
                    qubVar4.last_message_date = valueAt;
                    qubVar4.unread_mark = z6;
                    arrayList2.add(qubVar4);
                } else {
                    fvb fvbVar = new fvb();
                    fvbVar.community_id = keyAt;
                    if (qubVar4 != null) {
                        fvbVar.pinned = qubVar4.pinned;
                        fvbVar.pinnedNum = qubVar4.pinnedNum;
                        fvbVar.notify_settings = qubVar4.notify_settings;
                    } else {
                        fvbVar.notify_settings = new lnc();
                    }
                    fvbVar.unread_mark = z6;
                    fvbVar.last_message_date = valueAt;
                    fvbVar.unread_count = i4;
                    nth.w(fvbVar);
                    bm6Var3.k(j9, fvbVar);
                    arrayList2.add(fvbVar);
                    if (qubVar4 == null) {
                        if (gmdVar == null) {
                            gmdVar = new gmd();
                        }
                        gmdVar.dialogs.add(fvbVar);
                    }
                }
            }
            i3++;
            z = z4;
            j7 = j8;
            longSparseIntArray4 = longSparseIntArray;
            longSparseIntArray3 = longSparseIntArray6;
            longSparseIntArray5 = longSparseIntArray2;
            bm6Var4 = bm6Var2;
        }
        boolean z7 = z;
        long j10 = j7;
        if (gmdVar != null) {
            getMessagesStorage().j1(gmdVar, 2);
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
        mf7[] mf7VarArr = this.Q;
        if (mf7VarArr[0] != null || mf7VarArr[z7 ? 1 : 0] != null) {
            int i7 = 0;
            while (true) {
                mf7[] mf7VarArr2 = this.Q;
                if (i7 >= mf7VarArr2.length) {
                    break;
                }
                mf7 mf7Var = mf7VarArr2[i7];
                this.x4 = mf7Var;
                if (mf7Var != null) {
                    ArrayList arrayList5 = mf7Var.k;
                    ArrayList arrayList6 = mf7Var.l;
                    arrayList5.clear();
                    arrayList6.clear();
                    boolean w0 = w0(this.x4);
                    try {
                        Collections.sort(this.y, this.y4);
                    } catch (Exception e2) {
                        qe4.g(e2, z7);
                    }
                    int size3 = this.y.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        qub qubVar5 = (qub) this.y.get(i8);
                        boolean z8 = qubVar5 instanceof fvb;
                        if ((qubVar5 instanceof evb) || z8) {
                            long j11 = qubVar5.id;
                            if (!z8 || (O0 = O0(Long.valueOf(-j11))) == null || O0.collapsed_in_dialogs) {
                                if (nth.B(j11) && (c1 = c1(Integer.valueOf((int) (j11 & 4294967295L)))) != null) {
                                    j11 = c1.user_id;
                                }
                                if (this.x4.b(getAccountInstance(), j11, qubVar5, w0 && E2(qubVar5, j11))) {
                                    if (x(qubVar5)) {
                                        arrayList6.add(qubVar5);
                                    }
                                    arrayList5.add(qubVar5);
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
        qub qubVar6 = this.v2;
        if (qubVar6 != null) {
            long j12 = qubVar6.id;
            if (j12 < j10 && (O02 = O0(Long.valueOf(-j12))) != null && !O02.left) {
                this.w2 = false;
            }
        }
        int size4 = this.y.size();
        boolean z9 = false;
        int i9 = 0;
        while (i9 < size4) {
            qub qubVar7 = (qub) this.y.get(i9);
            if (qubVar7 instanceof evb) {
                ArrayList arrayList7 = (ArrayList) this.X.f(qubVar7.id);
                if (arrayList7 != null) {
                    int i10 = Integer.MIN_VALUE;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        z77 z77Var = (z77) arrayList7.get(i11);
                        if (z77Var != null && (facVar = z77Var.k) != null && (i = facVar.date) > i10) {
                            i10 = i;
                        }
                    }
                    if (i10 > Integer.MIN_VALUE) {
                    }
                }
                if (!nth.B(qubVar7.id)) {
                    this.I.add(qubVar7);
                    boolean x = nth.x(qubVar7);
                    long j13 = qubVar7.id;
                    if (x) {
                        iqb O05 = O0(Long.valueOf(-j13));
                        if (O05 != null && ((z2 = O05.creator) || (((z3 = O05.megagroup) && (((jqbVar3 = O05.admin_rights) != null && (jqbVar3.post_messages || jqbVar3.add_admins)) || (tL_chatBannedRights = O05.default_banned_rights) == null || !tL_chatBannedRights.invite_users)) || (!z3 && (jqbVar2 = O05.admin_rights) != null && jqbVar2.add_admins)))) {
                            if (!z2) {
                                boolean z10 = O05.megagroup;
                                jqb jqbVar4 = O05.admin_rights;
                                if (!z10 ? jqbVar4 == null : jqbVar4 == null) {
                                    this.J.add(qubVar7);
                                }
                            }
                            if (O05.megagroup) {
                                this.L.add(qubVar7);
                            } else {
                                this.K.add(qubVar7);
                            }
                        }
                        if (O05 == null || !O05.megagroup) {
                            this.M.add(qubVar7);
                        } else {
                            this.P.add(qubVar7);
                        }
                    } else if (j13 < j10) {
                        if (bm6Var == null || (iqbVar = (iqb) bm6Var.f(-j13)) == null || iqbVar.migrated_to == null) {
                            iqb O06 = O0(Long.valueOf(-qubVar7.id));
                            if (O06 != null && (((jqbVar = O06.admin_rights) != null && (jqbVar.add_admins || jqbVar.invite_users)) || O06.creator)) {
                                if (O06.creator) {
                                    this.L.add(qubVar7);
                                } else {
                                    this.J.add(qubVar7);
                                }
                            }
                            this.P.add(qubVar7);
                        } else {
                            this.y.remove(i9);
                            i9--;
                            size4--;
                        }
                    } else if (j13 != e) {
                        this.N.add(qubVar7);
                        if (!iif.A(qubVar7.id) && qubVar7.id != 489000) {
                            this.O.add(qubVar7);
                        }
                    }
                }
                if (x(qubVar7) && qubVar7.folder_id == 0) {
                    long j14 = qubVar7.id;
                    ArrayList arrayList8 = this.H;
                    if (j14 == e) {
                        arrayList8.add(0, qubVar7);
                        z9 = true;
                    } else {
                        arrayList8.add(qubVar7);
                    }
                }
                boolean z11 = z9;
                if (!H2(qubVar7.id) && (X0(qubVar7) != 0 || qubVar7.unread_mark)) {
                    t2(qubVar7.id, 0L, null);
                }
                qubVar = this.v2;
                if (qubVar == null && qubVar7.id == qubVar.id && this.w2) {
                    this.y.remove(i9);
                    i9--;
                    size4--;
                } else {
                    bm6 bm6Var5 = this.x;
                    j = qubVar7.id;
                    if (j <= j10) {
                        s8d b22 = b2(Long.valueOf(j));
                        if (b22 != null) {
                            j2 = b22.linked_community_id;
                            if (j2 != j10) {
                                ArrayList arrayList9 = (ArrayList) bm6Var5.f(j2);
                                if (arrayList9 == null) {
                                    arrayList9 = zo6.s(bm6Var5, j2);
                                }
                                arrayList9.add(qubVar7);
                                int i12 = this.currentAccount;
                                long j15 = qubVar7.id;
                            }
                        }
                        d(-1, qubVar7);
                    } else {
                        iqb O07 = O0(Long.valueOf(-j));
                        if (O07 != null) {
                            j2 = O07.linked_community_id;
                            if (j2 != j10) {
                            }
                        }
                        d(-1, qubVar7);
                    }
                }
                z9 = z11;
            } else {
                if (qubVar7 instanceof fvb) {
                    iqb O08 = O0(Long.valueOf(-qubVar7.id));
                    if (O08 != null && O08.collapsed_in_dialogs) {
                        this.H.add(qubVar7);
                    }
                }
                boolean z112 = z9;
                if (!H2(qubVar7.id)) {
                    t2(qubVar7.id, 0L, null);
                }
                qubVar = this.v2;
                if (qubVar == null) {
                }
                bm6 bm6Var52 = this.x;
                j = qubVar7.id;
                if (j <= j10) {
                }
                z9 = z112;
            }
            i9++;
        }
        qub qubVar8 = this.v2;
        if (qubVar8 != null && this.w2) {
            this.y.add(0, qubVar8);
            d(-2, this.v2);
        }
        if (!z9 && (f = getUserConfig().f()) != null) {
            evb evbVar = new evb();
            evbVar.id = f.id;
            evbVar.notify_settings = new lnc();
            wnc wncVar = new wnc();
            evbVar.peer = wncVar;
            wncVar.user_id = f.id;
            this.H.add(0, evbVar);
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
            mf7[] mf7VarArr3 = this.Q;
            if (i15 >= mf7VarArr3.length) {
                break;
            }
            mf7 mf7Var2 = mf7VarArr3[i15];
            if (y2(mf7Var2)) {
                ArrayList arrayList10 = mf7Var2.k;
                for (int size5 = arrayList10.size() - 1; size5 >= 0; size5--) {
                    qub qubVar9 = (qub) arrayList10.get(size5);
                    if (!w2(qubVar9)) {
                        if (!E2(qubVar9, (!nth.B(qubVar9.id) || (c12 = c1(Integer.valueOf((int) (qubVar9.id & 4294967295L)))) == null) ? qubVar9.id : c12.user_id)) {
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
            qub qubVar10 = (qub) arrayList.get(i16);
            if ((qubVar10 instanceof gvb) || w2(qubVar10) || E2(qubVar10, qubVar10.id)) {
                this.w4.add(qubVar10);
            }
        }
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            qub qubVar = (qub) arrayList.get(i);
            if (qubVar.peer != null && (qubVar.notify_settings instanceof lnc)) {
                jv7 jv7Var = getNotificationsController().k0;
                jv7Var.getClass();
                long G1 = z77.G1(qubVar.peer);
                if ((qubVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(zo6.n(G1, "silent_"), qubVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(jv7Var.a);
                knc kncVar = qubVar.notify_settings;
                if ((kncVar.flags & 4) == 0) {
                    edit.remove("notify2_" + G1);
                } else if (kncVar.mute_until <= connectionsManager.getCurrentTime()) {
                    edit.putInt("notify2_" + G1, 0);
                } else if (qubVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                    edit.putInt("notify2_" + G1, 2);
                    qubVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                } else {
                    edit.putInt("notify2_" + G1, 3);
                    edit.putInt(zo6.n(G1, "notifyuntil_"), qubVar.notify_settings.mute_until);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new gb7(this, i, (byte) 1));
        if (sparseArray != null) {
            pm.h3(new ag6((Object) this, j, (Object) sparseArray, (byte) 4));
        }
    }

    public final h4c n1(long j) {
        if (j == getUserConfig().e()) {
            return new q4c();
        }
        if (j >= 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.access_hash == 0) {
                long j2 = b2.fromMessageDialogId;
                if (j2 != 0 && j2 != j && b2.fromMessageId != 0) {
                    s4c s4cVar = new s4c();
                    s4cVar.user_id = j;
                    s4cVar.peer = n1(b2.fromMessageDialogId);
                    s4cVar.msg_id = b2.fromMessageId;
                    return s4cVar;
                }
            }
            r4c r4cVar = new r4c();
            r4cVar.user_id = j;
            if (b2 != null) {
                r4cVar.access_hash = b2.access_hash;
            }
            return r4cVar;
        }
        long j3 = -j;
        iqb O0 = O0(Long.valueOf(j3));
        if (!gd2.T(O0)) {
            n4c n4cVar = new n4c();
            n4cVar.chat_id = j3;
            return n4cVar;
        }
        if (O0 != null && O0.access_hash == 0) {
            long j4 = O0.fromMessageDialogId;
            if (j4 != 0 && j4 != j && O0.fromMessageId != 0) {
                k4c k4cVar = new k4c();
                k4cVar.channel_id = j3;
                k4cVar.peer = n1(O0.fromMessageDialogId);
                k4cVar.msg_id = O0.fromMessageId;
                return k4cVar;
            }
        }
        j4c j4cVar = new j4c();
        j4cVar.channel_id = j3;
        j4cVar.access_hash = O0.access_hash;
        return j4cVar;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(boolean z, p71 p71Var) {
        if (p71Var != null) {
            this.C4 = p71Var;
        }
        if (getUserConfig().o()) {
            if (z) {
                getUserConfig().T = false;
                getUserConfig().u(false);
            } else if (getUserConfig().T) {
                return;
            }
            getConnectionsManager().sendRequest(new e9e((byte) 2), new ja7(this, (byte) 21));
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
    public final boolean n4(s8d s8dVar, boolean z, boolean z2) {
        boolean z3;
        s8d s8dVar2;
        ConcurrentHashMap concurrentHashMap;
        t9d t9dVar;
        t9d t9dVar2;
        long j;
        int i;
        String str;
        int i2;
        String str2;
        byte b = 0;
        if (s8dVar != null) {
            if (z) {
                long j2 = s8dVar.id;
                if (j2 / 1000 != 333 && j2 != 777000) {
                    z3 = true;
                    Long valueOf = Long.valueOf(s8dVar.id);
                    ConcurrentHashMap concurrentHashMap2 = this.d;
                    s8dVar2 = (s8d) concurrentHashMap2.get(valueOf);
                    if (s8dVar2 == s8dVar || z2) {
                        concurrentHashMap = this.e;
                        if (s8dVar2 != null && !TextUtils.isEmpty(s8dVar2.username)) {
                            concurrentHashMap.remove(s8dVar2.username.toLowerCase());
                        }
                        if (s8dVar2 != null && s8dVar2.usernames != null) {
                            for (i2 = 0; i2 < s8dVar2.usernames.size(); i2++) {
                                sad sadVar = s8dVar2.usernames.get(i2);
                                if (sadVar != null && (str2 = sadVar.username) != null) {
                                    concurrentHashMap.remove(str2.toLowerCase());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(s8dVar.username)) {
                            concurrentHashMap.put(s8dVar.username.toLowerCase(), s8dVar);
                        }
                        if (s8dVar.usernames != null) {
                            for (int i3 = 0; i3 < s8dVar.usernames.size(); i3++) {
                                sad sadVar2 = s8dVar.usernames.get(i3);
                                if (sadVar2 != null && (str = sadVar2.username) != null && sadVar2.active) {
                                    concurrentHashMap.put(str.toLowerCase(), s8dVar);
                                }
                            }
                        }
                        C5(s8dVar.id, s8dVar.emoji_status);
                        if (s8dVar2 != null && s8dVar2.access_hash == 0) {
                            j = s8dVar.fromMessageDialogId;
                            if (j != 0 && (i = s8dVar.fromMessageId) != 0) {
                                s8dVar2.fromMessageDialogId = j;
                                s8dVar2.fromMessageId = i;
                            }
                        }
                        if (!s8dVar.min) {
                            if (s8dVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(s8dVar.id), s8dVar);
                                return false;
                            }
                            if (!z3) {
                                e2().D(s8dVar2, s8dVar);
                                if (s8dVar.bot) {
                                    String str3 = s8dVar.username;
                                    if (str3 != null) {
                                        s8dVar2.username = str3;
                                        s8dVar2.flags |= 8;
                                    } else {
                                        s8dVar2.flags &= -9;
                                        s8dVar2.username = null;
                                    }
                                }
                                if (s8dVar.apply_min_photo) {
                                    q9d q9dVar = s8dVar.photo;
                                    if (q9dVar != null) {
                                        s8dVar2.photo = q9dVar;
                                        s8dVar2.flags |= 32;
                                        return false;
                                    }
                                    s8dVar2.flags &= -33;
                                    s8dVar2.photo = null;
                                    return false;
                                }
                            }
                        } else if (!z3) {
                            concurrentHashMap2.put(Long.valueOf(s8dVar.id), s8dVar);
                            if (s8dVar.id == getUserConfig().e()) {
                                getUserConfig().v(s8dVar);
                                getUserConfig().u(true);
                            }
                            e2().D(s8dVar2, s8dVar);
                            if (s8dVar.bot) {
                                Long valueOf2 = Long.valueOf(s8dVar.id);
                                ConcurrentHashMap concurrentHashMap3 = this.o1;
                                Integer num = (Integer) concurrentHashMap3.get(valueOf2);
                                if (num != null && s8dVar.bot_info_version > num.intValue()) {
                                    concurrentHashMap3.put(Long.valueOf(s8dVar.id), Integer.valueOf(s8dVar.bot_info_version));
                                    pm.h3(new nb7(this, s8dVar, b));
                                }
                            }
                            if (s8dVar2 != null && (t9dVar = s8dVar.status) != null && (t9dVar2 = s8dVar2.status) != null && t9dVar.expires != t9dVar2.expires) {
                                return true;
                            }
                        } else {
                            if (s8dVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(s8dVar.id), s8dVar);
                                return false;
                            }
                            if (s8dVar2.min) {
                                if (s8dVar2.bot) {
                                    String str4 = s8dVar2.username;
                                    if (str4 != null) {
                                        s8dVar.username = str4;
                                        s8dVar.flags |= 8;
                                    } else {
                                        s8dVar.flags &= -9;
                                        s8dVar.username = null;
                                    }
                                }
                                if (s8dVar2.apply_min_photo) {
                                    q9d q9dVar2 = s8dVar2.photo;
                                    if (q9dVar2 != null) {
                                        s8dVar.photo = q9dVar2;
                                        s8dVar.flags |= 32;
                                    } else {
                                        s8dVar.flags &= -33;
                                        s8dVar.photo = null;
                                    }
                                }
                                concurrentHashMap2.put(Long.valueOf(s8dVar.id), s8dVar);
                            }
                        }
                    }
                }
            }
            z3 = false;
            Long valueOf3 = Long.valueOf(s8dVar.id);
            ConcurrentHashMap concurrentHashMap22 = this.d;
            s8dVar2 = (s8d) concurrentHashMap22.get(valueOf3);
            if (s8dVar2 == s8dVar) {
            }
            concurrentHashMap = this.e;
            if (s8dVar2 != null) {
                concurrentHashMap.remove(s8dVar2.username.toLowerCase());
            }
            if (s8dVar2 != null) {
                while (i2 < s8dVar2.usernames.size()) {
                }
            }
            if (!TextUtils.isEmpty(s8dVar.username)) {
            }
            if (s8dVar.usernames != null) {
            }
            C5(s8dVar.id, s8dVar.emoji_status);
            if (s8dVar2 != null) {
                j = s8dVar.fromMessageDialogId;
                if (j != 0) {
                    s8dVar2.fromMessageDialogId = j;
                    s8dVar2.fromMessageId = i;
                }
            }
            if (!s8dVar.min) {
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
            qub qubVar = (qub) arrayList.get(i);
            if (qubVar instanceof evb) {
                bnc bncVar = qubVar.peer;
                if (bncVar instanceof wnc) {
                    long j = bncVar.user_id;
                    if (v2(j) != qubVar.spam) {
                        if (editor == null) {
                            editor = this.c4.edit();
                        }
                        i4(editor, j, qubVar.spam);
                        if (qubVar.spam) {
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
            pm.h3(new ta7(this, arrayList2, (byte) 3));
        }
    }

    public final void o0(boolean z) {
        t8d c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().r2(c2, false);
            if (z) {
                ryd rydVar = new ryd();
                rydVar.enabled = false;
                getConnectionsManager().sendRequest(rydVar, null);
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
        getConnectionsManager().sendRequest(new hce(), new ja7(this, (byte) 13));
    }

    public final void o4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            if (n4((s8d) arrayList.get(i), z, false)) {
                z2 = true;
            }
        }
        if (z2) {
            pm.h3(new je7(this, (byte) 8));
        }
    }

    public final void o5(iqb iqbVar, int i, boolean z, in1 in1Var) {
        if (iqbVar == null) {
            return;
        }
        Utilities.d.b(new wl3(this, iqbVar, z, i, in1Var));
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            f4d f4dVar = (f4d) arrayList.get(i);
            int size2 = f4dVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                eyb eybVar = f4dVar.folder_peers.get(i2);
                qub qubVar = (qub) this.W.f(nth.n(eybVar.peer));
                if (qubVar != null) {
                    int i3 = qubVar.folder_id;
                    int i4 = eybVar.folder_id;
                    if (i3 != i4) {
                        qubVar.pinned = false;
                        qubVar.pinnedNum = 0;
                        qubVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().N1(((f4d) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().w1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new di7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final h4c p1(bnc bncVar) {
        if (bncVar instanceof unc) {
            n4c n4cVar = new n4c();
            n4cVar.chat_id = bncVar.chat_id;
            return n4cVar;
        }
        if (!(bncVar instanceof snc)) {
            s8d b2 = b2(Long.valueOf(bncVar.user_id));
            if (b2 == null || b2.access_hash != 0 || b2.fromMessageDialogId == 0 || b2.fromMessageId == 0) {
                r4c r4cVar = new r4c();
                r4cVar.user_id = bncVar.user_id;
                if (b2 != null) {
                    r4cVar.access_hash = b2.access_hash;
                }
                return r4cVar;
            }
            s4c s4cVar = new s4c();
            s4cVar.user_id = bncVar.user_id;
            s4cVar.peer = n1(b2.fromMessageDialogId);
            s4cVar.msg_id = b2.fromMessageId;
            return s4cVar;
        }
        iqb O0 = O0(Long.valueOf(bncVar.channel_id));
        if (O0 != null && O0.access_hash == 0) {
            long j = O0.fromMessageDialogId;
            if (j != 0 && j != bncVar.channel_id && O0.fromMessageId != 0) {
                k4c k4cVar = new k4c();
                k4cVar.channel_id = bncVar.channel_id;
                k4cVar.peer = n1(O0.fromMessageDialogId);
                k4cVar.msg_id = O0.fromMessageId;
                return k4cVar;
            }
        }
        j4c j4cVar = new j4c();
        j4cVar.channel_id = bncVar.channel_id;
        if (O0 != null) {
            j4cVar.access_hash = O0.access_hash;
        }
        return j4cVar;
    }

    public final boolean p2() {
        return this.L0.size() > 1 && this.u4.contains(0);
    }

    public final void p3(long j, iqb iqbVar) {
        h4c j4cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (iqbVar instanceof gtb) {
            long j2 = iqbVar.id;
            bm6 bm6Var = this.X0;
            if (bm6Var.h(j2) < 0) {
                long j3 = iqbVar.access_hash;
                if (j3 == 0 && iqbVar.fromMessageDialogId != 0 && iqbVar.fromMessageId != 0) {
                    j4cVar = new k4c();
                    j4cVar.channel_id = iqbVar.id;
                    j4cVar.peer = n1(iqbVar.fromMessageDialogId);
                    j4cVar.msg_id = iqbVar.fromMessageId;
                } else if (j3 == 0) {
                    if (j != 0) {
                        getMessagesStorage().w1(j);
                        return;
                    }
                    return;
                } else {
                    j4cVar = new j4c();
                    j4cVar.channel_id = iqbVar.id;
                    j4cVar.access_hash = iqbVar.access_hash;
                }
                bm6Var.k(iqbVar.id, Boolean.TRUE);
                gbe gbeVar = new gbe();
                z0c z0cVar = new z0c();
                z0cVar.peer = j4cVar;
                gbeVar.peers.add(z0cVar);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(iqbVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        iqbVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        qe4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(gbeVar, new ec7((Object) this, j, (Object) iqbVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(gbeVar, new ec7((Object) this, j, (Object) iqbVar, (byte) 5));
            }
        }
    }

    public final void p4(int i, String str) {
        if (TextUtils.isEmpty(str) || this.h2 || getUserConfig().e() == 0) {
            return;
        }
        if (getUserConfig().d && str.equals(oia.f)) {
            return;
        }
        this.h2 = true;
        this.i2 = SystemClock.elapsedRealtime();
        if (oia.k == null) {
            oia.k = new byte[256];
            Utilities.b.nextBytes(oia.k);
            oia.z();
        }
        ixd ixdVar = new ixd();
        ixdVar.other_uids = new ArrayList<>();
        ixdVar.token_type = i;
        ixdVar.token = str;
        byte b = 0;
        ixdVar.no_muted = false;
        ixdVar.secret = oia.k;
        for (int i2 = 0; i2 < 4; i2++) {
            zhf h = zhf.h(i2);
            if (i2 != this.currentAccount && h.o()) {
                long e = h.e();
                ixdVar.other_uids.add(Long.valueOf(e));
                if (n21.a) {
                    c50.q(this.currentAccount, qp8.o(e, "add other uid = ", " for account "));
                }
            }
        }
        getConnectionsManager().sendRequest(ixdVar, new ue7(this, i, str, b));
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

    public final void q(ArrayList arrayList, ArrayList arrayList2, ync yncVar) {
        this.A3 = arrayList != null ? new HashSet(arrayList) : new HashSet();
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = yncVar;
        getNotificationCenter().k(ws7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(iqb iqbVar) {
        iqb O0;
        if (iqbVar == null) {
            return false;
        }
        c0c c0cVar = iqbVar.migrated_to;
        return (c0cVar == null || (O0 = O0(Long.valueOf(c0cVar.channel_id))) == null) ? iqbVar.noforwards : O0.noforwards;
    }

    public final void q3(h4c h4cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (h4cVar != null) {
            long m = nth.m(h4cVar);
            bm6 bm6Var = this.Y0;
            if (bm6Var.h(m) >= 0) {
                return;
            }
            bm6Var.k(m, Boolean.TRUE);
            if (n21.a) {
                qe4.b("load unknown dialog " + m);
            }
            gbe gbeVar = new gbe();
            z0c z0cVar = new z0c();
            z0cVar.peer = h4cVar;
            gbeVar.peers.add(z0cVar);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    h4cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    qe4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(gbeVar, new db7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(gbeVar, new db7(this, j, m, (byte) 1));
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
            if (w2((qub) this.W.f(j)) || !m0()) {
                return;
            }
            m5(null);
            getNotificationCenter().k(ws7.R2, Long.valueOf(j));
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

    public final void r(c8d c8dVar) {
        rfd rfdVar = this.w5;
        if (rfdVar == null) {
            return;
        }
        if (c8dVar.delete) {
            if (o3h.a(c8dVar.flags, 1)) {
                boolean z = c8dVar.open_external_browser;
                rfd rfdVar2 = this.w5;
                if (z) {
                    l0(rfdVar2.external_exceptions, c8dVar.exception);
                } else {
                    l0(rfdVar2.inapp_exceptions, c8dVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, c8dVar.exception);
                l0(this.w5.inapp_exceptions, c8dVar.exception);
            }
        } else if (c8dVar.open_external_browser) {
            ArrayList<scd> arrayList = rfdVar.external_exceptions;
            scd scdVar = c8dVar.exception;
            l0(arrayList, scdVar);
            arrayList.add(scdVar);
            l0(this.w5.inapp_exceptions, c8dVar.exception);
        } else {
            ArrayList<scd> arrayList2 = rfdVar.inapp_exceptions;
            scd scdVar2 = c8dVar.exception;
            l0(arrayList2, scdVar2);
            arrayList2.add(scdVar2);
            l0(this.w5.external_exceptions, c8dVar.exception);
        }
        j5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        bm6 bm6Var = this.W;
        if (((qub) bm6Var.f(j)) instanceof gvb) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        gvb gvbVar = new gvb();
        gvbVar.id = j;
        gvbVar.peer = new wnc();
        dyb dybVar = new dyb();
        gvbVar.folder = dybVar;
        dybVar.id = i;
        dybVar.title = rf6.M0(2131754089, null);
        gvbVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            qub qubVar = (qub) arrayList.get(i2);
            if (qubVar.pinned) {
                i3 = Math.max(qubVar.pinnedNum, i3);
            } else if (qubVar.id != this.x2) {
                break;
            }
            i2++;
        }
        gvbVar.pinnedNum = i3 + 1;
        gmd gmdVar = new gmd();
        gmdVar.dialogs.add(gvbVar);
        getMessagesStorage().j1(gmdVar, 1);
        bm6Var.k(j, gvbVar);
        arrayList.add(0, gvbVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return gd2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(int i, s8d s8dVar, boolean z) {
        wi7 messagesStorage = getMessagesStorage();
        if (s8dVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new vs1((Object) messagesStorage, (Object) s8dVar, z, i, (byte) 9));
        }
    }

    public final void r4(ArrayList arrayList, long j) {
        if (j == 0 && (arrayList == null || arrayList.isEmpty())) {
            return;
        }
        gbe gbeVar = new gbe();
        bm6 bm6Var = this.H4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                h4c n1 = n1(((qub) arrayList.get(i)).id);
                if (!(n1 instanceof j4c) || n1.access_hash != 0) {
                    z0c z0cVar = new z0c();
                    z0cVar.peer = n1;
                    long m = nth.m(n1);
                    Long l = (Long) bm6Var.f(m);
                    if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                        gbeVar.peers.add(z0cVar);
                        bm6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
        } else {
            h4c n12 = n1(j);
            if ((n12 instanceof j4c) && n12.access_hash == 0) {
                return;
            }
            z0c z0cVar2 = new z0c();
            z0cVar2.peer = n12;
            long m2 = nth.m(n12);
            Long l2 = (Long) bm6Var.f(m2);
            if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                gbeVar.peers.add(z0cVar2);
                bm6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (gbeVar.peers.isEmpty()) {
            return;
        }
        getConnectionsManager().sendRequest(gbeVar, new ja7(this, (byte) 26));
    }

    public final boolean r5(s8d s8dVar) {
        if (s8dVar != null && s8dVar.id == this.r4.u3.f()) {
            return true;
        }
        String str = (String) this.r4.e2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode == -318452137) {
                return str.equals("premium") && s8dVar != null && s8dVar.premium;
            }
            if (hashCode == 270940796) {
                str.equals("disabled");
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void s(d8d d8dVar) {
        rfd rfdVar = this.w5;
        if (rfdVar == null) {
            return;
        }
        rfdVar.open_external_browser = d8dVar.open_external_browser;
        rfdVar.display_close_button = d8dVar.display_close_button;
        j5(rfdVar);
    }

    public final Runnable s0(long j, int i, vf7 vf7Var) {
        int i2;
        int i3;
        gg7 gg7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        long j2 = nth.y(j) ? -j : 0L;
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new eb7(this, zArr, messagesStorage, j2, runnableArr, j, i2, vf7Var));
            return new fb7(zArr, runnableArr, (byte) 0);
        }
        int i4 = pm.S1() ? 30 : 20;
        int i5 = i2;
        ef7 ef7Var = new ef7(this, generateClassGuid, i4, i5, j, vf7Var);
        getNotificationCenter().a(ef7Var, ws7.G);
        getNotificationCenter().a(ef7Var, ws7.H);
        if (i5 != 0) {
            gg7Var = this;
            i3 = generateClassGuid;
            gg7Var.k3(j, 0L, true, i4, i5, 0, true, 0, i3, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i3 = generateClassGuid;
            gg7Var = this;
            gg7Var.k3(j, 0L, true, i4, i5, 0, true, 0, i3, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new gb7(gg7Var, i3, (byte) 0);
    }

    public final w7c s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3() {
        pm.r(this.v5);
        rfd rfdVar = this.w5;
        gf7 gf7Var = this.x5;
        if (rfdVar == null) {
            gf7Var.e(this.currentAccount, null, new mb7(this, (byte) 0));
        }
        gf7Var.d(this.currentAccount, null);
        gf7Var.c(this.currentAccount, null, new ae7(this, (byte) 2));
    }

    public final void s4(h4c h4cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                h4cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                qe4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                kce kceVar = new kce();
                kceVar.peer = h4cVar;
                kceVar.limit = 1;
                getConnectionsManager().sendRequest(kceVar, new ec7((Object) this, (Object) h4cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        kce kceVar2 = new kce();
        kceVar2.peer = h4cVar;
        kceVar2.limit = 1;
        getConnectionsManager().sendRequest(kceVar2, new ec7((Object) this, (Object) h4cVar, j22, (byte) 12));
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        wfe wfeVar = new wfe();
        wfeVar.reject = z;
        wfeVar.peer = getMessagesController().n1(j);
        wfeVar.msg_id = i;
        if (i2 > 0) {
            wfeVar.schedule_date = i2;
            wfeVar.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            wfeVar.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(wfeVar, new xu(this, j, i));
    }

    public final w7c t1(h4c h4cVar) {
        if (h4cVar == null) {
            return new y7c();
        }
        if (h4cVar instanceof q4c) {
            return new b8c();
        }
        if (h4cVar.access_hash == 0) {
            s8d b2 = b2(Long.valueOf(h4cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                z7c z7cVar = new z7c();
                z7cVar.user_id = h4cVar.user_id;
                z7cVar.peer = n1(b2.fromMessageDialogId);
                z7cVar.msg_id = b2.fromMessageId;
                return z7cVar;
            }
        }
        x7c x7cVar = new x7c();
        x7cVar.user_id = h4cVar.user_id;
        x7cVar.access_hash = h4cVar.access_hash;
        return x7cVar;
    }

    public final boolean t2(long j, long j2, iqb iqbVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(vu7.r(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (iqbVar != null) {
                if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            return j2 != 0 ? t2(j, 0L, iqbVar) : !getNotificationsController().A(j, bool, false, false);
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            if (sharedPreferences.getInt("notifyuntil_" + vu7.r(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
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
            us usVar = this.r4;
            if (size > usVar.r1.f()) {
                int size2 = (this.L0.size() - 1) - usVar.r1.f();
                ArrayList arrayList = new ArrayList(this.L0);
                Collections.reverse(arrayList);
                z = false;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i < size2) {
                        if (!((mf7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((mf7) arrayList.get(i)).p = true;
                    } else {
                        if (((mf7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((mf7) arrayList.get(i)).p = false;
                    }
                }
                if (z) {
                    return;
                }
                getNotificationCenter().k(ws7.P2, new Object[0]);
                return;
            }
        }
        z = false;
        if (z) {
        }
    }

    public final void t4(long j, HashMap hashMap, int i) {
        HashMap hashMap2;
        bm6 bm6Var;
        boolean z = i == 1;
        boolean z2 = i == 3;
        if (z) {
            hashMap2 = this.D1;
            bm6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            bm6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            bm6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        bm6 bm6Var2 = bm6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            pce pceVar = new pce();
            pceVar.message = str;
            getConnectionsManager().sendRequest(pceVar, new l65(this, hashMap3, str, bm6Var2, j, i));
        }
    }

    public final void t5(long j, boolean z, boolean z2, boolean z3) {
        p3e p3eVar = new p3e();
        p3eVar.channel = j1(j);
        p3eVar.enabled = z;
        p3eVar.tabs = z2;
        p3eVar.sidebar = z3;
        getConnectionsManager().sendRequest(p3eVar, new ja7(this, (byte) 19), 64);
        getNotificationCenter().k(ws7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void u(long j) {
        iqb O0;
        s8d s8dVar = null;
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            s8dVar = b2;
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
        if (s8dVar != null) {
            if (s8dVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(ws7.i0, new Object[0]);
        x4e x4eVar = new x4e();
        if (s8dVar != null) {
            x4eVar.id = q1(s8dVar);
        } else {
            x4eVar.id = o1(O0);
        }
        getConnectionsManager().sendRequest(x4eVar, new mf1((byte) 2));
    }

    public final w7c u1(s8d s8dVar) {
        if (s8dVar == null) {
            return new y7c();
        }
        if (s8dVar.id == getUserConfig().e()) {
            return new b8c();
        }
        if (s8dVar.access_hash != 0 || s8dVar.fromMessageDialogId == 0 || s8dVar.fromMessageId == 0) {
            x7c x7cVar = new x7c();
            x7cVar.user_id = s8dVar.id;
            x7cVar.access_hash = s8dVar.access_hash;
            return x7cVar;
        }
        z7c z7cVar = new z7c();
        z7cVar.user_id = s8dVar.id;
        z7cVar.peer = n1(s8dVar.fromMessageDialogId);
        z7cVar.msg_id = s8dVar.fromMessageId;
        return z7cVar;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + vu7.r(j, j2, false), true);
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
            if (nth.B(j)) {
                if (i3 != 0) {
                    TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                    wi7 messagesStorage = getMessagesStorage();
                    byte b = 0;
                    messagesStorage.a.b(new lg7(messagesStorage, j, i, i5, messagesStorage.K, i2, b));
                    getMessagesStorage().a.b(new pb7(this, j, i3, z, i4, i2, b));
                    if (c1 != null && c1.ttl > 0) {
                        int max = Math.max(getConnectionsManager().getCurrentTime(), i3);
                        wi7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.a.b(new tg7(messagesStorage2, c1.id, (ArrayList) null, 0, i3, max));
                    }
                    long j3 = (j2 == 0 || !F2(j)) ? 0L : j2;
                    if (z4) {
                        Utilities.d.b(new qb7(this, j2, j, j3, z2, i3, i));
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
            wi7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new lg7(messagesStorage3, j, i, i5, messagesStorage3.K, i2, (byte) 0));
            getMessagesStorage().a.b(new ob7(this, j, i4, i, z, (byte) 0));
        }
    }

    public final void u4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.Z.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((fac) arrayList.get(i)).id <= i2) {
                    arrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public final void u5(long j, boolean z) {
        t3e t3eVar = new t3e();
        t3eVar.channel = j1(j);
        t3eVar.enabled = z;
        getConnectionsManager().sendRequest(t3eVar, new ja7(this, (byte) 14), 64);
    }

    public final sca v(long j) {
        ArrayList<eub> arrayList;
        lqb P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                eub eubVar = arrayList.get(i2);
                i2++;
                eub eubVar2 = eubVar;
                long n = nth.n(eubVar2.peer);
                iqb O0 = O0(Long.valueOf(-n));
                s8d b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new lf7(O0, eubVar2, U0(n), b2));
                }
            }
        }
        sca scaVar = new sca((byte) 10);
        ArrayList arrayList3 = (ArrayList) scaVar.d;
        ArrayList arrayList4 = (ArrayList) scaVar.e;
        ArrayList arrayList5 = (ArrayList) scaVar.c;
        ArrayList arrayList6 = (ArrayList) scaVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            lf7 lf7Var = (lf7) obj;
            int c = qoh.c(lf7Var.b, lf7Var.a, lf7Var.d, lf7Var.c);
            if (c == 1) {
                arrayList6.add(lf7Var);
            } else if (c == 2) {
                arrayList5.add(lf7Var);
            } else if (c == 4) {
                arrayList4.add(lf7Var);
            } else if (c == 3) {
                arrayList3.add(lf7Var);
            }
        }
        ac7 ac7Var = this.A4;
        Collections.sort(arrayList6, ac7Var);
        Collections.sort(arrayList5, ac7Var);
        Collections.sort(arrayList3, ac7Var);
        Collections.sort(arrayList4, ac7Var);
        return scaVar;
    }

    public final void v0(ynd yndVar) {
        h4c r4cVar;
        int size = yndVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            qub qubVar = yndVar.dialogs.get(i2);
            if (qubVar instanceof gvb) {
                gvb gvbVar = (gvb) qubVar;
                long n = nth.n(qubVar.peer);
                if (gvbVar.top_message != 0 && n != 0) {
                    int size2 = yndVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        fac facVar = yndVar.messages.get(i3);
                        if (n == z77.E0(facVar) && qubVar.top_message == facVar.id) {
                            evb evbVar = new evb();
                            evbVar.peer = qubVar.peer;
                            evbVar.top_message = qubVar.top_message;
                            evbVar.folder_id = gvbVar.folder.id;
                            evbVar.flags |= 16;
                            yndVar.dialogs.add(evbVar);
                            bnc bncVar = qubVar.peer;
                            if (bncVar instanceof snc) {
                                r4cVar = new j4c();
                                r4cVar.channel_id = qubVar.peer.channel_id;
                                int size3 = yndVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    iqb iqbVar = yndVar.chats.get(i);
                                    if (iqbVar.id == r4cVar.channel_id) {
                                        r4cVar.access_hash = iqbVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (!(bncVar instanceof unc)) {
                                r4cVar = new r4c();
                                r4cVar.user_id = qubVar.peer.user_id;
                                int size4 = yndVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    s8d s8dVar = yndVar.users.get(i);
                                    if (s8dVar.id == r4cVar.user_id) {
                                        r4cVar.access_hash = s8dVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                r4cVar = new n4c();
                                r4cVar.chat_id = qubVar.peer.chat_id;
                            }
                            q3(r4cVar, 0L);
                            return;
                        }
                    }
                    return;
                }
                yndVar.dialogs.remove(gvbVar);
            }
        }
    }

    public final boolean v2(long j) {
        return j > 0 && zo6.y("dialog_bar_spam", j, this.c4, false);
    }

    public final void v3(long j, h4c h4cVar, long j2) {
        gg7 gg7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        qub qubVar = (qub) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (qubVar != null) {
            qubVar.unread_mark = true;
            if (qubVar.unread_count == 0) {
                gg7Var = this;
                j3 = j;
                gg7Var.t2(j3, 0L, null);
            } else {
                gg7Var = this;
                j3 = j;
            }
            gg7Var.getNotificationCenter().k(2, 256);
            gg7Var.getMessagesStorage().M1(j3, true);
            if (gg7Var.m0()) {
                gg7Var.m5(null);
                gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
            }
        } else {
            gg7Var = this;
            j3 = j;
        }
        if (nth.B(j3)) {
            return;
        }
        xce xceVar = new xce();
        xceVar.unread = true;
        if (h4cVar == null) {
            h4cVar = gg7Var.n1(j3);
        }
        if (h4cVar instanceof p4c) {
            return;
        }
        z0c z0cVar = new z0c();
        z0cVar.peer = h4cVar;
        xceVar.peer = z0cVar;
        if (j2 == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + 12);
            } catch (Exception e) {
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(9);
                nativeByteBuffer.writeInt64(j3);
                h4cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                qe4.g(exc, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = gg7Var.getMessagesStorage().B(nativeByteBuffer);
                gg7Var.getConnectionsManager().sendRequest(xceVar, new ma7(gg7Var, j2, (byte) 8));
            }
            j2 = gg7Var.getMessagesStorage().B(nativeByteBuffer);
        }
        gg7Var.getConnectionsManager().sendRequest(xceVar, new ma7(gg7Var, j2, (byte) 8));
    }

    public final void v4(qub qubVar) {
        if (qubVar == null) {
            return;
        }
        long j = qubVar.id;
        if (this.I.remove(qubVar) && nth.x(qubVar)) {
            Utilities.d.b(new ce7(this, j, (byte) 7));
        }
        this.y.remove(qubVar);
        this.K.remove(qubVar);
        this.L.remove(qubVar);
        this.J.remove(qubVar);
        this.M.remove(qubVar);
        this.P.remove(qubVar);
        this.N.remove(qubVar);
        this.O.remove(qubVar);
        this.H.remove(qubVar);
        int i = 0;
        while (true) {
            mf7[] mf7VarArr = this.Q;
            if (i >= mf7VarArr.length) {
                break;
            }
            mf7 mf7Var = mf7VarArr[i];
            if (mf7Var != null) {
                mf7Var.k.remove(qubVar);
                this.Q[i].l.remove(qubVar);
            }
            i++;
        }
        this.w4.remove(qubVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(qubVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(qubVar);
        }
        w4(qubVar);
    }

    public final void v5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        q3e q3eVar = new q3e();
        q3eVar.channel = j1(j);
        q3eVar.enabled = z;
        q3eVar.apply_to_invites = z2;
        if (z3) {
            q3eVar.guard_bot = j2 != 0 ? s1(j2) : new y7c();
        }
        getConnectionsManager().sendRequest(q3eVar, new RequestDelegate() { // from class: be7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    gg7 gg7Var = gg7.this;
                    gg7Var.d4((g8d) tLObject, false);
                    pm.i3(new qe7(gg7Var, z3, j, j2, (byte) 0), 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
                if (jxbVar == null || "CHAT_NOT_MODIFIED".equals(jxbVar.text)) {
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

    public final boolean w0(mf7 mf7Var) {
        if (mf7Var == null) {
            return false;
        }
        if ((mf7Var.g & 64) == 0) {
            return this.u4.contains(Integer.valueOf(mf7Var.a));
        }
        return true;
    }

    public final boolean w2(qub qubVar) {
        if (qubVar != null) {
            if (!qubVar.unread_mark) {
                boolean z = qubVar instanceof fvb;
                long j = qubVar.id;
                if (z) {
                    rd6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    iqb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
                    if (O0 != null && (O0.forum || (O0.monoforum && gd2.A(this.currentAccount, O0, 24)))) {
                        long j2 = O0.id;
                        r5f r5fVar = this.m4;
                        if (r5fVar.m(j2) != null) {
                            r5fVar.i(O0.id);
                            int[] iArr = r5f.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !O0.monoforum)) {
                            }
                        } else if (qubVar.unread_count > 0 || (qubVar.unread_mentions_count > 0 && !O0.monoforum)) {
                        }
                    } else if (qubVar.unread_count > 0 || (qubVar.unread_mentions_count > 0 && !gd2.p0(O0))) {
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
                z77 z77Var = (z77) arrayList2.get(i);
                if (z77Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (z77Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                                z77Var.Z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void w4(qub qubVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = qubVar.id;
        bm6 bm6Var = this.x;
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 == 0 || (arrayList2 = (ArrayList) bm6Var.f(j2)) == null) {
                    return;
                }
                arrayList2.remove(qubVar);
                return;
            }
            return;
        }
        iqb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 == 0 || (arrayList = (ArrayList) bm6Var.f(j3)) == null) {
                return;
            }
            arrayList.remove(qubVar);
        }
    }

    public final void w5(long j, int i, boolean z, xo2 xo2Var) {
        sfe sfeVar = new sfe();
        sfeVar.peer = n1(j);
        sfeVar.enabled = z;
        if (i > 0) {
            sfeVar.request_msg_id = i;
            sfeVar.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(sfeVar, null, new cd7(this, xo2Var, (byte) 0), 64);
    }

    public final boolean x(qub qubVar) {
        if (qubVar == null) {
            return false;
        }
        if (nth.B(qubVar.id)) {
            return true;
        }
        boolean x = nth.x(qubVar);
        long j = qubVar.id;
        if (!x) {
            if (j > 0) {
                return !gd2.v0(this.currentAccount, b2(Long.valueOf(j)));
            }
            return true;
        }
        iqb O0 = O0(Long.valueOf(-j));
        if (gd2.X(this.currentAccount, O0)) {
            return false;
        }
        return (O0 == null || !O0.megagroup) ? gd2.N(O0) && gd2.w(5, O0) : !O0.gigagroup || gd2.N(O0);
    }

    public final dpd x0(dpd dpdVar) {
        if (R3() && dpdVar != null) {
            int i = 0;
            for (int i2 = 0; i2 < dpdVar.documents.size(); i2++) {
                try {
                    if (z77.k4(dpdVar.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dpdVar.getObjectSize());
                        dpdVar.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        hpd hpdVar = new hpd();
                        nativeByteBuffer.readInt32(true);
                        hpdVar.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < hpdVar.documents.size()) {
                            try {
                                if (z77.k4(hpdVar.documents.get(i))) {
                                    hpdVar.documents.remove(i);
                                    hpdVar.packs.remove(i);
                                    i--;
                                    if (hpdVar.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                dpdVar = hpdVar;
                                e.printStackTrace();
                                return dpdVar;
                            }
                        }
                        return hpdVar;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return dpdVar;
        }
        return dpdVar;
    }

    public final int x1() {
        boolean p = getUserConfig().p();
        us usVar = this.r4;
        return (p ? usVar.y0 : usVar.x0).f();
    }

    public final boolean x2(long j, boolean z) {
        return (z ? this.u0 : this.t0).contains(Long.valueOf(j));
    }

    public final void x3(long j) {
        this.c4.edit().putBoolean("dialog_bar_replied" + j, true).apply();
        pm.h3(new ce7(this, j, (byte) 8));
    }

    public final void x4(mf7 mf7Var) {
        this.L0.remove(mf7Var);
        this.O0.remove(mf7Var.a);
        Integer valueOf = Integer.valueOf(mf7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            P4();
        }
        if (hashSet.contains(0)) {
            m5(null);
        }
        getNotificationCenter().k(ws7.P2, new Object[0]);
    }

    public final void x5(long j, boolean z) {
        r4e r4eVar = new r4e();
        r4eVar.community = j1(j);
        r4eVar.collapsed = z;
        iqb O0 = O0(Long.valueOf(j));
        byte b = 2;
        byte b2 = 0;
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            f4(true, O0);
            m5(null);
            getNotificationCenter().k(ws7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(ws7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(r4eVar, new mc(b2), new dr0(b));
    }

    public final void y(long j, int i, long j2) {
        bm6 bm6Var;
        bm6 bm6Var2;
        if (i >= 0) {
            bm6[] bm6VarArr = this.e0;
            if (i >= bm6VarArr.length || (bm6Var = bm6VarArr[i]) == null || (bm6Var2 = (bm6) bm6Var.f(j)) == null) {
                return;
            }
            bm6Var2.l(j2);
            if (bm6Var2.m() == 0) {
                bm6Var.l(j);
            }
        }
    }

    public final ArrayList y0(ArrayList arrayList) {
        if (!R3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            dpd x0 = w1(this.currentAccount).x0((dpd) arrayList.get(i));
            if (x0 == null) {
                arrayList.remove(i);
                i--;
            } else {
                arrayList.set(i, x0);
            }
            i++;
        }
        return arrayList;
    }

    public final iqb y1(long j) {
        iqb O0;
        iqb O02;
        iqb O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l == null || (O0 = O0(l)) == null) {
            return null;
        }
        return O0;
    }

    public final boolean y2(mf7 mf7Var) {
        if (mf7Var == null || (mf7Var.g & 64) != 0) {
            return false;
        }
        return this.u4.contains(Integer.valueOf(mf7Var.a));
    }

    public final void y3(long j, int i, long j2) {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new mh7(messagesStorage, i, -j, j2, (byte) 0));
        if (j == 0) {
            gde gdeVar = new gde();
            gdeVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(gdeVar, new ja7(this, (byte) 18));
        } else {
            c3e c3eVar = new c3e();
            c3eVar.channel = j1(j);
            c3eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(c3eVar, new mf1((byte) 2));
        }
    }

    public final void y4(int i) {
        long j = i | 2305843009213693952L;
        bm6 bm6Var = this.W;
        qub qubVar = (qub) bm6Var.f(j);
        if (qubVar == null) {
            return;
        }
        bm6Var.l(j);
        this.y.remove(qubVar);
        m5(null);
        getNotificationCenter().k(ws7.r, new Object[0]);
        getNotificationCenter().k(ws7.f0, Integer.valueOf(i));
    }

    public final void y5(Runnable runnable, long j) {
        iqb O0;
        r5e r5eVar = new r5e();
        s8d s8dVar = null;
        if (j > 0) {
            s8d b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            s8dVar = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (s8dVar != null) {
            r5eVar.id = q1(s8dVar);
        } else {
            r5eVar.id = o1(O0);
        }
        getNotificationCenter().k(ws7.i0, new Object[0]);
        getConnectionsManager().sendRequest(r5eVar, new zg5(runnable, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j, j0c j0cVar, k1c k1cVar, k1c k1cVar2, dbd dbdVar, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, u65 u65Var) {
        i0c i0cVar;
        t8e t8eVar;
        if (j0cVar != null) {
            i0cVar = j0cVar;
        } else if (k1cVar == null && k1cVar2 == null && dbdVar == null) {
            i0cVar = new k0c();
        } else {
            l0c l0cVar = new l0c();
            if (k1cVar != null) {
                l0cVar.file = k1cVar;
                l0cVar.flags |= 1;
            }
            if (k1cVar2 != null) {
                l0cVar.video = k1cVar2;
                int i = l0cVar.flags;
                l0cVar.video_start_ts = d;
                l0cVar.flags = i | 6;
            }
            if (dbdVar != null) {
                l0cVar.video_emoji_markup = dbdVar;
                l0cVar.flags |= 8;
            }
            i0cVar = l0cVar;
        }
        if (gd2.S(this.currentAccount, j)) {
            l2e l2eVar = new l2e();
            l2eVar.channel = j1(j);
            l2eVar.photo = i0cVar;
            t8eVar = l2eVar;
        } else {
            t8e t8eVar2 = new t8e();
            t8eVar2.chat_id = j;
            t8eVar2.photo = i0cVar;
            t8eVar = t8eVar2;
        }
        getConnectionsManager().sendRequest(t8eVar, new na7(this, j0cVar, fileLocation, fileLocation2, str, j, u65Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final au2 au2Var) {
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
        getMessagesStorage().a.b(new Runnable() { // from class: bd7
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
                lce lceVar;
                SQLiteCursor queryFinalized;
                int i2;
                String str5 = str4;
                String str6 = str3;
                long j3 = j2;
                gg7 gg7Var = gg7.this;
                long j4 = j;
                boolean z6 = z;
                au2 au2Var2 = au2Var;
                try {
                    if (j3 != 0) {
                        SQLiteDatabase sQLiteDatabase = gg7Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id FROM " + str5 + " WHERE state = 1 AND dialog_id = " + j4 + " AND topic_id = " + j3 + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = gg7Var.getMessagesStorage().b;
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
                                wi7 messagesStorage = gg7Var.getMessagesStorage();
                                messagesStorage.getClass();
                                messagesStorage.L(new mh7(messagesStorage, j4, j3, i2, (byte) 7));
                            }
                            if (z2) {
                                wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                                messagesStorage2.getClass();
                                messagesStorage2.L(new mh7(messagesStorage2, j4, j3, i2, (byte) 6));
                            }
                            pm.h3(new xd7(au2Var2, i2, (byte) 0));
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
                    mce mceVar = new mce();
                    mceVar.peer = gg7Var.getMessagesController().n1(j4);
                    mceVar.limit = 1;
                    mceVar.add_offset = i3 - 1;
                    lceVar = mceVar;
                    lceVar = mceVar;
                    if (gg7Var.F2(j4) && j3 != 0) {
                        mceVar.saved_peer_id = gg7Var.n1(j3);
                        lceVar = mceVar;
                    }
                } else {
                    lce lceVar2 = new lce();
                    lceVar2.peer = gg7Var.getMessagesController().n1(j4);
                    lceVar2.limit = 1;
                    lceVar2.add_offset = i3 - 1;
                    lceVar = lceVar2;
                }
                gg7Var.getConnectionsManager().sendRequestTyped(lceVar, new mc((byte) 0), new tw4(au2Var2, (byte) 19));
            }
        });
    }

    public final boolean z2(long j) {
        if (j >= 0) {
            return iif.w(b2(Long.valueOf(j)));
        }
        iqb O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.forum;
    }

    public final void z3(long j, long j2) {
        if (nth.B(j) || j == getUserConfig().e()) {
            return;
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new mh7(messagesStorage, j2, j, 0, (byte) 1));
        fde fdeVar = new fde();
        fdeVar.peer = n1(j);
        if (j2 != 0) {
            fdeVar.top_msg_id = (int) j2;
            fdeVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(fdeVar, null);
    }

    public final void z4() {
        qub qubVar = this.v2;
        if (qubVar == null) {
            return;
        }
        long j = qubVar.id;
        if (j < 0) {
            iqb O0 = O0(Long.valueOf(-j));
            if (gd2.r0(O0) || O0.restricted) {
                v4(this.v2);
            }
        } else {
            v4(qubVar);
        }
        this.v2 = null;
        m5(null);
        getNotificationCenter().k(ws7.r, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z5(long j, rwb rwbVar, nxc nxcVar, y78 y78Var) {
        z3e z3eVar;
        boolean z = j == 0 || j == getUserConfig().e();
        if (z) {
            this.D4++;
            this.E4++;
        }
        rwb q0 = ((rwbVar instanceof wwb) && qp8.B(nxcVar)) ? q0(nxcVar) : rwbVar;
        if (z) {
            dzd dzdVar = new dzd();
            dzdVar.emoji_status = rwbVar;
            s8d f = getUserConfig().f();
            z3eVar = dzdVar;
            if (f != null) {
                f.emoji_status = q0;
                getNotificationCenter().k(ws7.v5, f);
                z3eVar = dzdVar;
            }
        } else {
            z3e z3eVar2 = new z3e();
            long j2 = -j;
            z3eVar2.channel = j1(j2);
            z3eVar2.emoji_status = rwbVar;
            iqb O0 = O0(Long.valueOf(j2));
            z3eVar = z3eVar2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = q0;
                f4(true, O0);
                z3eVar = z3eVar2;
            }
        }
        getMessagesController().C5(j, q0);
        getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
        getConnectionsManager().sendRequest(z3eVar, new vj1((Object) this, z, (Object) y78Var, (byte) 9));
    }
}
