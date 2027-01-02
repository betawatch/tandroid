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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rd7 extends ih0 implements fq7 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile rd7[] C5 = new rd7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final xj6 A0;
    public final xj6 A1;
    public String A2;
    public Set A3;
    public final n97 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final ia6 B4;
    public final LongSparseIntArray C0;
    public final xj6 C1;
    public boolean C2;
    public wmc C3;
    public j71 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final xj6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final xj6 F0;
    public final HashMap F1;
    public final ph6 F2;
    public String F3;
    public final i87 F4;
    public final xj6 G0;
    public final xj6 G1;
    public final i87 G2;
    public HashMap G3;
    public final i87 G4;
    public final ArrayList H;
    public int H0;
    public final xj6 H1;
    public long H2;
    public HashMap H3;
    public final xj6 H4;
    public final ArrayList I;
    public long I0;
    public final xj6 I1;
    public int I2;
    public boolean I3;
    public final xj6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final xj6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final xj6 K1;
    public boolean K2;
    public vz0 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final xj6 L1;
    public String L2;
    public vz0 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final xj6 M1;
    public final xj6 M2;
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
    public final xj6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public zue P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final xc7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public yq Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final oc7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final xj6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final xj6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public xj6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public xj6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final xj6 V0;
    public vb7 V1;
    public int V2;
    public boolean V3;
    public ivb V4;
    public final xj6 W;
    public final xj6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final xj6 X;
    public final xj6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final xj6 Y;
    public final xj6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public xj6 Y4;
    public final LongSparseIntArray Z;
    public final xj6 Z0;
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
    public final xj6 b5;
    public final ConcurrentHashMap c;
    public xj6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public xj6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final i87 d5;
    public final ConcurrentHashMap e;
    public final xj6[] e0;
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
    public gld f5;
    public final LongSparseIntArray g0;
    public final xj6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final qc7 g5;
    public final HashMap h;
    public int h0;
    public final xj6 h1;
    public boolean h2;
    public int h3;
    public st2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final xj6 i1;
    public volatile long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public o3b j0;
    public final xj6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public ht9 k0;
    public VoIPDebugToSend k1;
    public dod k2;
    public int k3;
    public i87 k4;
    public eed k5;
    public sff l0;
    public final xj6 l1;
    public jmd l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final t5f m4;
    public final HashSet m5;
    public final ArrayList n;
    public xy6 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final y61 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public xcd o2;
    public int o3;
    public final fcf o4;
    public final i87 o5;
    public final xj6 p0;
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
    public final xj6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final us r4;
    public ld7 r5;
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
    public pmd u5;
    public final LongSparseIntArray v0;
    public final xj6 v1;
    public krb v2;
    public String v3;
    public final HashMap v4;
    public final vb7 v5;
    public final SparseArray w;
    public final xj6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public ufd w5;
    public final xj6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public xc7 x4;
    public final rc7 x5;
    public final ArrayList y;
    public final xj6 y0;
    public final xj6 y1;
    public int y2;
    public String y3;
    public final n97 y4;
    public final xj6 z0;
    public final xj6 z1;
    public String z2;
    public String z3;
    public final n97 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rd7(int i) {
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
        this.r = new xj6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new xj6();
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
        this.Q = new xc7[2];
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new xj6();
        this.X = new xj6();
        this.Y = new xj6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new xj6();
        this.d0 = new xj6();
        this.e0 = new xj6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new xj6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new xj6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new xj6();
        this.z0 = new xj6();
        this.A0 = new xj6();
        Object[] objArr = 0;
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new xj6();
        this.G0 = new xj6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new xj6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new xj6();
        this.W0 = new xj6();
        this.X0 = new xj6();
        this.Y0 = new xj6();
        this.Z0 = new xj6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new xj6();
        this.h1 = new xj6();
        this.i1 = new xj6();
        this.j1 = new xj6();
        this.l1 = new xj6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new xj6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new xj6();
        this.z1 = new xj6();
        this.A1 = new xj6();
        this.B1 = new HashMap();
        this.C1 = new xj6();
        this.D1 = new HashMap();
        this.E1 = new xj6();
        this.F1 = new HashMap();
        this.G1 = new xj6();
        this.H1 = new xj6();
        this.I1 = new xj6();
        this.J1 = new xj6();
        this.K1 = new xj6();
        this.L1 = new xj6();
        this.M1 = new xj6();
        this.N1 = new ArrayList();
        this.O1 = new xj6();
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
        this.F2 = new ph6((byte) 7);
        this.G2 = new i87(this, (byte) 4);
        this.M2 = new xj6();
        this.N2 = new HashMap();
        this.R2 = new oc7(this);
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
        this.y4 = new n97(this, 0 == true ? 1 : 0);
        this.z4 = new n97(this, b2);
        this.A4 = new n97(this, (byte) 2);
        this.B4 = new ia6(this, (byte) 20);
        this.F4 = new i87(this, (byte) 8);
        this.G4 = new i87(this, (byte) 12);
        this.H4 = new xj6();
        this.I4 = new xj6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new xj6();
        this.T4 = new HashSet();
        this.b5 = new xj6();
        this.c5 = new HashSet();
        byte b3 = 14;
        this.d5 = new i87(this, b3);
        this.g5 = new qc7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new i87(this, (byte) 15);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new vb7(this, (byte) 9);
        this.x5 = new rc7(this);
        uo5.z();
        getMessagesStorage();
        getLocationController();
        pm.h3(new vb7(this, b3));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = op1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = op1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = op1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", jq7.d3);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", jq7.d3);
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
        this.Y3 = (HashSet) Collection.-EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new p10(b3)).collect(Collectors.toCollection(new lm1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 == null || string2.length() == 0) {
            a = czh.a();
        } else {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new vn((byte) 8)).toArray();
            } catch (Exception e) {
                xc4.g(e, true);
                a = czh.a();
            }
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = vz0.e(0, this.d4.getString("peerColors", ""));
        this.L3 = vz0.e(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z = i21.a;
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
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new pf(b2)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new p10((byte) 11)).toArray(new e87((byte) 0));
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
            ((pr2) it.next()).d(sharedPreferences2);
        }
        this.r4.T0.a(new i87(this, objArr == true ? 1 : 0));
        this.r4.L1.a(new i87(this, b2));
        i87 i87Var = new i87(this, b);
        this.r4.Q3.a(i87Var);
        this.r4.R3.a(i87Var);
        this.r4.S3.a(new ph6((byte) 6));
        this.r4.J0.a(new i87(this, (byte) 7));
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
        pm.h3(new i87(this, (byte) 2));
        i21.h = this.d4.getString("googleAuthClientId", i21.h);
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
            this.G3.put("🎯", new bd7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i6 = 0; i6 < readInt32; i6++) {
                        this.G3.put(serializedData.readString(true), new bd7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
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
                        cd7 cd7Var = new cd7();
                        cd7Var.a = readInt64;
                        cd7Var.b = readInt642;
                        cd7Var.c = readByteArray;
                        hashMap.put(readString, cd7Var);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                xc4.g(e3, true);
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
                xc4.g(e4, true);
            }
        }
        pm.i3(new i87(this, (byte) 8), 2000L);
        byte b4 = 9;
        pm.i3(new vb7(this, b4), 2000L);
        pm.i3(new i87(this, b4), 400L);
        t5f t5fVar = new t5f(i);
        t5fVar.a = new xj6();
        t5fVar.b = new xj6();
        t5fVar.c = new LongSparseIntArray();
        t5fVar.d = new LongSparseIntArray();
        t5fVar.e = new xj6();
        t5fVar.f = new xj6();
        t5fVar.h = new LongSparseLongArray();
        t5fVar.n = new LongSparseIntArray();
        new LongSparseIntArray();
        t5fVar.r = new LongSparseIntArray();
        t5fVar.s = new xj6();
        this.m4 = t5fVar;
        this.n4 = new y61(i);
        this.o4 = new fcf(this);
        Utilities.e.b(new i87(this, (byte) 10));
    }

    public static ArrayList A0(k8d k8dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (k8dVar != null) {
            if (cls.isInstance(k8dVar.update)) {
                e2d e2dVar = k8dVar.update;
                k8dVar.update = null;
                arrayList.add((e2d) cls.cast(e2dVar));
            }
            if (k8dVar.updates != null) {
                int i = 0;
                while (i < k8dVar.updates.size()) {
                    if (cls.isInstance(k8dVar.updates.get(i))) {
                        arrayList.add((e2d) cls.cast(k8dVar.updates.remove(i)));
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
        a9c a9cVar;
        int i;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            n57 n57Var = (n57) arrayList.get(i3);
            if (n57Var != null && (a9cVar = n57Var.k) != null && (i = a9cVar.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean J2(w8d w8dVar) {
        return (w8dVar == null || !w8dVar.premium || O2(w8dVar)) ? false : true;
    }

    public static boolean O2(w8d w8dVar) {
        if (w8dVar == null) {
            return false;
        }
        if (w8dVar.support) {
            return true;
        }
        long j = w8dVar.id;
        return j == 777000 || j == 333000 || j == 4240000 || j == 4244000 || j == 4245000 || j == 4246000 || j == 410000 || j == 420000 || j == 431000 || j == 431415000 || j == 434000 || j == 4243000 || j == 439000 || j == 449000 || j == 450000 || j == 452000 || j == 454000 || j == 4254000 || j == 455000 || j == 460000 || j == 470000 || j == 479000 || j == 796000 || j == 482000 || j == 490000 || j == 496000 || j == 497000 || j == 498000 || j == 4298000;
    }

    public static boolean S2(x8d x8dVar) {
        if (x8dVar != null) {
            return x8dVar.noforwards_peer_enabled || x8dVar.noforwards_my_enabled;
        }
        return false;
    }

    public static long T1(zpc zpcVar) {
        if (zpcVar == null) {
            return 0L;
        }
        long j = zpcVar.tag_long_id;
        if (j != 0) {
            return j;
        }
        if (!(zpcVar instanceof eqc)) {
            if (!(zpcVar instanceof dqc)) {
                return 0L;
            }
            long j2 = ((dqc) zpcVar).document_id;
            zpcVar.tag_long_id = j2;
            return j2;
        }
        int i = 0;
        String substring = Utilities.a(((eqc) zpcVar).emoticon).substring(0, 16);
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
        zpcVar.tag_long_id = j3;
        return j3;
    }

    public static long W1(e2d e2dVar) {
        if (e2dVar instanceof i5d) {
            return ((i5d) e2dVar).message.peer_id.channel_id;
        }
        if (e2dVar instanceof z3d) {
            return ((z3d) e2dVar).message.peer_id.channel_id;
        }
        if (e2dVar instanceof m6d) {
            return ((m6d) e2dVar).channel_id;
        }
        if (e2dVar instanceof t2d) {
            return ((t2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof s2d) {
            return ((s2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof w2d) {
            return ((w2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof v2d) {
            return ((v2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof r2d) {
            return ((r2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof q2d) {
            return ((q2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof z2d) {
            return ((z2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof l3d) {
            return ((l3d) e2dVar).channel_id;
        }
        if (e2dVar instanceof p3d) {
            return ((p3d) e2dVar).peer.channel_id;
        }
        if (e2dVar instanceof l6d) {
            return ((l6d) e2dVar).channel_id;
        }
        if (e2dVar instanceof c6d) {
            return ((c6d) e2dVar).peer.channel_id;
        }
        if (e2dVar instanceof d6d) {
            return ((d6d) e2dVar).peer.channel_id;
        }
        if (e2dVar instanceof j6d) {
            return ((j6d) e2dVar).channel_id;
        }
        if (e2dVar instanceof k6d) {
            return ((k6d) e2dVar).channel_id;
        }
        if (e2dVar instanceof x2d) {
            return ((x2d) e2dVar).channel_id;
        }
        if (e2dVar instanceof a6d) {
            return ((a6d) e2dVar).channel_id;
        }
        if (e2dVar instanceof y2d) {
            return ((y2d) e2dVar).channel_id;
        }
        if (!i21.a) {
            return 0L;
        }
        xc4.d("trying to get unknown update channel_id for " + e2dVar);
        return 0L;
    }

    public static int X1(e2d e2dVar) {
        if (e2dVar instanceof o3d) {
            return ((o3d) e2dVar).pts;
        }
        if (e2dVar instanceof p3d) {
            return ((p3d) e2dVar).pts;
        }
        if (e2dVar instanceof i5d) {
            return ((i5d) e2dVar).pts;
        }
        if (e2dVar instanceof r6d) {
            return ((r6d) e2dVar).pts;
        }
        if (e2dVar instanceof l5d) {
            return ((l5d) e2dVar).pts;
        }
        if (e2dVar instanceof c4d) {
            return ((c4d) e2dVar).pts;
        }
        if (e2dVar instanceof i8d) {
            return ((i8d) e2dVar).pts;
        }
        if (e2dVar instanceof q6d) {
            return ((q6d) e2dVar).pts;
        }
        if (e2dVar instanceof z2d) {
            return ((z2d) e2dVar).pts;
        }
        if (e2dVar instanceof l3d) {
            return ((l3d) e2dVar).pts;
        }
        if (e2dVar instanceof z3d) {
            return ((z3d) e2dVar).pts;
        }
        if (e2dVar instanceof s6d) {
            return ((s6d) e2dVar).pts;
        }
        if (e2dVar instanceof w2d) {
            return ((w2d) e2dVar).pts;
        }
        if (e2dVar instanceof j4d) {
            return ((j4d) e2dVar).pts;
        }
        if (e2dVar instanceof a6d) {
            return ((a6d) e2dVar).pts;
        }
        if (e2dVar instanceof e6d) {
            return ((e6d) e2dVar).pts;
        }
        if (e2dVar instanceof d5d) {
            return ((d5d) e2dVar).pts;
        }
        return 0;
    }

    public static /* synthetic */ String X2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new e87((byte) 1)).collect(Collectors.joining(","));
    }

    public static int Y1(e2d e2dVar) {
        if (e2dVar instanceof o3d) {
            return ((o3d) e2dVar).pts_count;
        }
        if (e2dVar instanceof p3d) {
            return ((p3d) e2dVar).pts_count;
        }
        if (e2dVar instanceof i5d) {
            return ((i5d) e2dVar).pts_count;
        }
        if (e2dVar instanceof r6d) {
            return ((r6d) e2dVar).pts_count;
        }
        if (e2dVar instanceof l5d) {
            return ((l5d) e2dVar).pts_count;
        }
        if (e2dVar instanceof c4d) {
            return ((c4d) e2dVar).pts_count;
        }
        if (e2dVar instanceof i8d) {
            return ((i8d) e2dVar).pts_count;
        }
        if (e2dVar instanceof q6d) {
            return ((q6d) e2dVar).pts_count;
        }
        if (e2dVar instanceof z2d) {
            return ((z2d) e2dVar).pts_count;
        }
        if (e2dVar instanceof l3d) {
            return ((l3d) e2dVar).pts_count;
        }
        if (e2dVar instanceof z3d) {
            return ((z3d) e2dVar).pts_count;
        }
        if (e2dVar instanceof s6d) {
            return ((s6d) e2dVar).pts_count;
        }
        if (e2dVar instanceof j4d) {
            return ((j4d) e2dVar).pts_count;
        }
        if (e2dVar instanceof a6d) {
            return ((a6d) e2dVar).pts_count;
        }
        if (e2dVar instanceof e6d) {
            return ((e6d) e2dVar).pts_count;
        }
        if (e2dVar instanceof d5d) {
            return ((d5d) e2dVar).pts_count;
        }
        return 0;
    }

    public static int Z1(e2d e2dVar) {
        if ((e2dVar instanceof l5d) || (e2dVar instanceof s6d) || (e2dVar instanceof q6d) || (e2dVar instanceof r6d) || (e2dVar instanceof o3d) || (e2dVar instanceof i8d) || (e2dVar instanceof c4d) || (e2dVar instanceof j4d) || (e2dVar instanceof e6d) || (e2dVar instanceof d5d)) {
            return 0;
        }
        if (e2dVar instanceof j5d) {
            return 1;
        }
        if ((e2dVar instanceof i5d) || (e2dVar instanceof l3d) || (e2dVar instanceof z3d) || (e2dVar instanceof z2d) || (e2dVar instanceof a6d)) {
            return 2;
        }
        if (e2dVar instanceof p3d) {
            return ((p3d) e2dVar).peer instanceof qmc ? 2 : 0;
        }
        return 3;
    }

    public static String d2(w8d w8dVar) {
        String str = w8dVar.first_name;
        if (str != null && str.length() > 0) {
            return pm.E2(w8dVar.first_name);
        }
        String str2 = w8dVar.last_name;
        return (str2 == null || str2.length() <= 0) ? "" : pm.E2(w8dVar.last_name);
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

    public static obd h2(zue zueVar) {
        obd obdVar = new obd();
        obdVar.blur = zueVar.i;
        obdVar.motion = zueVar.j;
        int i = zueVar.d;
        if (i != 0) {
            obdVar.background_color = i & 16777215;
            int i2 = obdVar.flags;
            obdVar.intensity = (int) (zueVar.k * 100.0f);
            obdVar.flags = i2 | 9;
        } else {
            float f = zueVar.k;
            if (f > 0.0f) {
                obdVar.intensity = (int) (f * 100.0f);
                obdVar.flags |= 8;
            }
        }
        int i3 = zueVar.e;
        if (i3 != 0) {
            obdVar.second_background_color = i3 & 16777215;
            obdVar.rotation = pm.u1(zueVar.h, true);
            obdVar.flags |= 16;
        }
        int i4 = zueVar.f;
        if (i4 != 0) {
            obdVar.third_background_color = i4 & 16777215;
            obdVar.flags |= 32;
        }
        int i5 = zueVar.g;
        if (i5 != 0) {
            obdVar.fourth_background_color = i5 & 16777215;
            obdVar.flags |= 64;
        }
        return obdVar;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((wcd) arrayList.get(i)).domain.toLowerCase();
            if (TextUtils.equals(lowerCase2, lowerCase)) {
                return true;
            }
            if (lowerCase.endsWith("." + lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static hyb k1(jlb jlbVar) {
        if (!lc2.T(jlbVar)) {
            return new jyb();
        }
        if (jlbVar.access_hash != 0 || jlbVar.fromMessageDialogId == 0 || jlbVar.fromMessageId == 0) {
            iyb iybVar = new iyb();
            iybVar.channel_id = jlbVar.id;
            iybVar.access_hash = jlbVar.access_hash;
            return iybVar;
        }
        kyb kybVar = new kyb();
        kybVar.channel_id = jlbVar.id;
        kybVar.peer = w1(yhf.w0).n1(jlbVar.fromMessageDialogId);
        kybVar.msg_id = jlbVar.fromMessageId;
        return kybVar;
    }

    public static void k5(String str, e eVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getParentActivity());
        String M0 = md6.M0(2131751377, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        HashMap hashMap = new HashMap();
        int i = eve.F5;
        hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
        hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
        alertDialog$Builder.l(R.raw.not_available, 52, eVar.getThemedColor(i), hashMap);
        bfVar.a0 = true;
        alertDialog$Builder.j(md6.M0(2131751964, null), null);
        bfVar.X = str;
        eVar.showDialog(bfVar);
    }

    public static void l0(ArrayList arrayList, wcd wcdVar) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            wcd wcdVar2 = (wcd) arrayList.get(i);
            if (wcdVar2 == wcdVar ? true : (wcdVar2 == null || wcdVar == null) ? false : TextUtils.equals(wcdVar2.domain.toLowerCase(), wcdVar.domain.toLowerCase())) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static d2c l1(int i) {
        d2c d2cVar = new d2c();
        d2cVar.id = i;
        return d2cVar;
    }

    public static ArrayList m1(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(l1(((Integer) arrayList.get(i)).intValue()));
        }
        return arrayList2;
    }

    public static r2c o1(jlb jlbVar) {
        if (!lc2.T(jlbVar)) {
            x2c x2cVar = new x2c();
            x2cVar.chat_id = jlbVar.id;
            return x2cVar;
        }
        if (jlbVar == null || jlbVar.access_hash != 0 || jlbVar.fromMessageDialogId == 0 || jlbVar.fromMessageId == 0) {
            t2c t2cVar = new t2c();
            t2cVar.channel_id = jlbVar.id;
            t2cVar.access_hash = jlbVar.access_hash;
            return t2cVar;
        }
        u2c u2cVar = new u2c();
        u2cVar.channel_id = jlbVar.id;
        u2cVar.peer = w1(yhf.w0).n1(jlbVar.fromMessageDialogId);
        u2cVar.msg_id = jlbVar.fromMessageId;
        return u2cVar;
    }

    public static ztb q0(kxc kxcVar) {
        ztb ztbVar = new ztb();
        ztbVar.collectible_id = kxcVar.id;
        swc swcVar = (swc) nva.i(kxcVar.attributes, swc.class);
        qwc qwcVar = (qwc) nva.i(kxcVar.attributes, qwc.class);
        wwc wwcVar = (wwc) nva.i(kxcVar.attributes, wwc.class);
        ztbVar.title = kxcVar.title + " #" + kxcVar.num;
        if (swcVar != null) {
            ztbVar.document_id = swcVar.document.id;
        }
        if (wwcVar != null) {
            ztbVar.pattern_document_id = wwcVar.document.id;
        }
        if (qwcVar != null) {
            ztbVar.center_color = qwcVar.center_color;
            ztbVar.edge_color = qwcVar.edge_color;
            ztbVar.text_color = qwcVar.text_color;
            ztbVar.pattern_color = qwcVar.pattern_color;
        }
        return ztbVar;
    }

    public static r2c q1(w8d w8dVar) {
        if (w8dVar == null || w8dVar.access_hash != 0 || w8dVar.fromMessageDialogId == 0 || w8dVar.fromMessageId == 0) {
            b3c b3cVar = new b3c();
            b3cVar.user_id = w8dVar.id;
            b3cVar.access_hash = w8dVar.access_hash;
            return b3cVar;
        }
        c3c c3cVar = new c3c();
        c3cVar.user_id = w8dVar.id;
        c3cVar.peer = w1(yhf.w0).n1(w8dVar.fromMessageDialogId);
        c3cVar.msg_id = w8dVar.fromMessageId;
        return c3cVar;
    }

    public static r2c r1(TLObject tLObject) {
        if (tLObject instanceof w8d) {
            return q1((w8d) tLObject);
        }
        if (tLObject instanceof jlb) {
            return o1((jlb) tLObject);
        }
        return null;
    }

    public static c1c s5(fec fecVar) {
        byte b = 0;
        if (fecVar instanceof kec) {
            f1c f1cVar = new f1c();
            izb izbVar = new izb(b);
            f1cVar.id = izbVar;
            dsb dsbVar = fecVar.document;
            izbVar.id = dsbVar.id;
            izbVar.access_hash = dsbVar.access_hash;
            izbVar.file_reference = dsbVar.file_reference;
            return f1cVar;
        }
        if (!(fecVar instanceof zec)) {
            return null;
        }
        o1c o1cVar = new o1c();
        h3c h3cVar = new h3c(b);
        o1cVar.id = h3cVar;
        TLRPC.Photo photo = fecVar.photo;
        h3cVar.id = photo.id;
        h3cVar.access_hash = photo.access_hash;
        h3cVar.file_reference = photo.file_reference;
        return o1cVar;
    }

    public static boolean t0(fec fecVar, fec fecVar2) {
        return fecVar instanceof kec ? (fecVar2 instanceof kec) && fecVar.document.id == fecVar2.document.id : (fecVar2 instanceof zec) && fecVar.photo.id == fecVar2.photo.id;
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof w8d) {
            w8d w8dVar = (w8d) tLObject;
            if (w8dVar.access_hash == 0 && w8dVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    a9c a9cVar = (a9c) arrayList.get(i);
                    if (pth.n(a9cVar.from_id) == w8dVar.id) {
                        w8dVar.fromMessageDialogId = j;
                        w8dVar.fromMessageId = a9cVar.id;
                        return;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (tLObject instanceof jlb) {
            jlb jlbVar = (jlb) tLObject;
            if (jlbVar.access_hash == 0 && jlbVar.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    a9c a9cVar2 = (a9c) arrayList.get(i);
                    if (pth.n(a9cVar2.from_id) == (-jlbVar.id)) {
                        jlbVar.fromMessageDialogId = j;
                        jlbVar.fromMessageId = a9cVar2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static n6c v1(zue zueVar) {
        if (zueVar.l <= 0) {
            q6c q6cVar = new q6c();
            q6cVar.slug = zueVar.c;
            return q6cVar;
        }
        o6c o6cVar = new o6c();
        o6cVar.id = zueVar.l;
        o6cVar.access_hash = zueVar.m;
        return o6cVar;
    }

    public static rd7 w1(int i) {
        rd7 rd7Var;
        rd7 rd7Var2 = C5[i];
        if (rd7Var2 != null) {
            return rd7Var2;
        }
        synchronized (D5[i]) {
            rd7Var = C5[i];
            if (rd7Var == null) {
                rd7[] rd7VarArr = C5;
                rd7 rd7Var3 = new rd7(i);
                rd7VarArr[i] = rd7Var3;
                rd7Var = rd7Var3;
            }
        }
        return rd7Var;
    }

    public static ArrayList z0(k8d k8dVar, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (k8dVar != null) {
            if (cls.isInstance(k8dVar.update)) {
                arrayList.add((e2d) cls.cast(k8dVar.update));
            }
            if (k8dVar.updates != null) {
                for (int i = 0; i < k8dVar.updates.size(); i++) {
                    e2d e2dVar = k8dVar.updates.get(i);
                    if (cls.isInstance(e2dVar)) {
                        arrayList.add((e2d) cls.cast(e2dVar));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j, String str, fn2 fn2Var) {
        z8e z8eVar;
        if (lc2.S(this.currentAccount, j)) {
            r2e r2eVar = new r2e();
            r2eVar.channel = j1(j);
            r2eVar.title = str;
            z8eVar = r2eVar;
        } else {
            z8e z8eVar2 = new z8e();
            z8eVar2.chat_id = j;
            z8eVar2.title = str;
            z8eVar = z8eVar2;
        }
        getConnectionsManager().sendRequest(z8eVar, new c87(this, fn2Var, (byte) 1), 64);
    }

    public final boolean A2(n57 n57Var) {
        return n57Var != null && z2(n57.E0(n57Var.k));
    }

    public final void A3(long j, int i, long j2) {
        eub c1;
        if (j2 == 0 || j == 0) {
            return;
        }
        if ((i > 0 || i == Integer.MIN_VALUE) && pth.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j2));
            getSecretChatHelper().u(c1, arrayList, null);
            if (i > 0) {
                int currentTime = getConnectionsManager().getCurrentTime();
                hg7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ee7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
            }
        }
    }

    public final void A4(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (j == 0) {
            wmc wmcVar = this.C3;
            int i = jq7.u1;
            if (wmcVar != null && TextUtils.equals(str, wmcVar.suggestion)) {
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
        v6e v6eVar = new v6e();
        v6eVar.suggestion = str;
        if (j == 0) {
            v6eVar.peer = new z2c();
        } else {
            v6eVar.peer = n1(j);
        }
        getConnectionsManager().sendRequest(v6eVar, new gf1((byte) 2));
    }

    public final void A5(xtb xtbVar, kxc kxcVar) {
        z5(0L, xtbVar, kxcVar, null);
    }

    public final void B() {
        if (this.m0 || !S1().h.isEmpty()) {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                m5(null);
                getNotificationCenter().k(jq7.r, new Object[0]);
            }
        } else {
            y4(1);
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.w;
        hg7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.r;
        hg7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.K();
        int i3 = messagesStorage3.n;
        hg7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.K();
        F4(true, i, i2, i3, messagesStorage4.s);
        is7 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        is7.o0.b(new wr7(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new j9e((byte) 4), null);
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
    public final void B3(long j, int i, hyb hybVar, int i2, long j2, boolean z) {
        long j3;
        NativeByteBuffer nativeByteBuffer;
        if (i == 0 || i2 < 0) {
            return;
        }
        hyb j1 = (pth.y(j) && hybVar == null) ? j1(j) : hybVar;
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
                xc4.g(e, true);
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
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new wd7(messagesStorage, currentTime2, currentTime2, i2, i, j));
        }
        if (j1 != null) {
            mde mdeVar = new mde();
            mdeVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(mdeVar, new z77(this, j3, (byte) 3));
        } else {
            h3e h3eVar = new h3e();
            h3eVar.channel = j1;
            h3eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(h3eVar, new z77(this, j3, (byte) 2));
        }
    }

    public final void B4(a69 a69Var, String str) {
        int i;
        a69 a69Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long s;
        String str2;
        xj6 xj6Var = this.Y4;
        if (xj6Var != null) {
            long j2 = 0;
            xod xodVar = (xod) xj6Var.f(0L);
            if (xodVar == null) {
                xj6 xj6Var2 = this.Y4;
                xod xodVar2 = new xod();
                xj6Var2.k(0L, xodVar2);
                xodVar = xodVar2;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i = 1;
                if (i4 >= xodVar.tags.size()) {
                    a69Var2 = a69Var;
                    z = false;
                    z2 = false;
                    break;
                }
                atc atcVar = xodVar.tags.get(i4);
                a69Var2 = a69Var;
                if (a69Var2.f(atcVar.reaction)) {
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = atcVar.title;
                    if (isEmpty) {
                        z = str3 != null;
                        atcVar.flags &= -2;
                        atcVar.title = null;
                    } else {
                        z = !TextUtils.equals(str3, str);
                        atcVar.flags |= 1;
                        atcVar.title = str;
                    }
                    z2 = true;
                } else {
                    i4++;
                }
            }
            if (!z2) {
                atc atcVar2 = new atc();
                atcVar2.reaction = a69Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    atcVar2.title = str;
                }
                atcVar2.count = 1;
                xodVar.tags.add(atcVar2);
                z = true;
            }
            if (z) {
                pge pgeVar = new pge();
                pgeVar.reaction = a69Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    pgeVar.title = str;
                }
                getConnectionsManager().sendRequest(pgeVar, null);
                Collections.sort(xodVar.tags, new ia6(this, (byte) 24));
                long j3 = 0;
                int i5 = 0;
                while (i5 < xodVar.tags.size()) {
                    atc atcVar3 = xodVar.tags.get(i5);
                    if (atcVar3.count <= 0) {
                        j = j2;
                    } else {
                        zpc zpcVar = atcVar3.reaction;
                        int i6 = -1;
                        j = j2;
                        int i7 = 16;
                        if (zpcVar instanceof eqc) {
                            String substring = Utilities.a(((eqc) zpcVar).emoticon).substring(i3, 16);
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
                            s = ut6.s(j4, j5);
                        } else {
                            long j6 = j3;
                            i2 = i;
                            s = zpcVar instanceof dqc ? ut6.s(j6, ((dqc) zpcVar).document_id) : j6;
                        }
                        if ((atcVar3.flags & i2) != 0 && (str2 = atcVar3.title) != null) {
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
                            s = ut6.s(s, j7);
                        }
                        j3 = ut6.s(s, atcVar3.count);
                    }
                    i5++;
                    j2 = j;
                    i3 = 0;
                    i = 1;
                }
                xodVar.hash = j3;
                M4(j2, xodVar);
                getNotificationCenter().k(jq7.n3, Long.valueOf(j2));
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
            i87 i87Var = this.k4;
            if (i87Var != null) {
                this.j4 = -1L;
                this.i4 = -1L;
                pm.r(i87Var);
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
            i87 i87Var2 = new i87(this, (byte) 5);
            this.k4 = i87Var2;
            pm.i3(i87Var2, longValue * 1000);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(Bundle bundle, e eVar, n57 n57Var, nq1 nq1Var) {
        w8d w8dVar;
        jlb jlbVar;
        ebe ebeVar;
        if (eVar == null) {
            return true;
        }
        long j = bundle.getLong("user_id", 0L);
        long j2 = bundle.getLong("chat_id", 0L);
        int i = bundle.getInt("message_id", 0);
        bf bfVar = null;
        if (j != 0) {
            w8dVar = b2(Long.valueOf(j));
            jlbVar = null;
        } else if (j2 != 0) {
            jlbVar = O0(Long.valueOf(j2));
            w8dVar = null;
        } else {
            w8dVar = null;
            jlbVar = null;
        }
        if (w8dVar == null && jlbVar == null) {
            return true;
        }
        String I1 = jlbVar != null ? I1(jlbVar.restriction_reason) : I1(w8dVar.restriction_reason);
        if (I1 != null) {
            k5(I1, eVar);
            return false;
        }
        if (i == 0 || n57Var == null || jlbVar == null || jlbVar.access_hash != 0) {
            if (i == 0 || n57Var == null || nq1Var == null) {
                return true;
            }
            nq1Var.d();
            nq1Var.b = s0(-j2, i, new lu6(nq1Var, eVar, bundle, false, (byte) 5));
            return false;
        }
        long E0 = n57.E0(n57Var.k);
        if (pth.B(E0)) {
            return true;
        }
        if (nq1Var != null) {
            nq1Var.d();
        } else {
            bfVar = new bf(3, null, eVar.getParentActivity());
        }
        if (E0 < 0) {
            jlbVar = O0(Long.valueOf(-E0));
        }
        if (E0 > 0 || !lc2.T(jlbVar)) {
            ebe ebeVar2 = new ebe();
            ebeVar2.id.add(l1(n57Var.j1()));
            ebeVar = ebeVar2;
        } else {
            jlb O0 = O0(Long.valueOf(-E0));
            z2e z2eVar = new z2e();
            z2eVar.channel = k1(O0);
            z2eVar.id.add(l1(n57Var.j1()));
            ebeVar = z2eVar;
        }
        int sendRequest = getConnectionsManager().sendRequest(ebeVar, new wo0(this, (Object) bfVar, (Object) nq1Var, (Object) eVar, (Object) bundle, (byte) 11));
        if (bfVar == null) {
            nq1Var.b = new x65((Object) this, sendRequest, (Object) eVar, (byte) 14);
            nq1Var.d();
            return false;
        }
        bfVar.setOnCancelListener(new ah(this, sendRequest, eVar, (byte) 2));
        eVar.setVisibleDialog(bfVar);
        bfVar.show();
        return false;
    }

    public final void C0(long j, boolean z) {
        jlb O0 = O0(Long.valueOf(j));
        if (O0 == null || !lc2.S(this.currentAccount, j)) {
            return;
        }
        if ((lc2.r0(O0) && !z) || O0.creator || lc2.p0(O0)) {
            return;
        }
        ogc ogcVar = new ogc();
        ogcVar.flags = 256;
        int i = getUserConfig().i();
        ogcVar.id = i;
        ogcVar.local_id = i;
        if (!(O0 instanceof mob) || z) {
            ogcVar.date = getConnectionsManager().getCurrentTime();
        } else {
            ogcVar.date = O0.date;
        }
        umc umcVar = new umc();
        ogcVar.from_id = umcVar;
        umcVar.user_id = getUserConfig().e();
        qmc qmcVar = new qmc();
        ogcVar.peer_id = qmcVar;
        qmcVar.channel_id = j;
        ogcVar.dialog_id = -j;
        ogcVar.post = true;
        m9c m9cVar = new m9c();
        ogcVar.action = m9cVar;
        m9cVar.users.add(Long.valueOf(getUserConfig().e()));
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(ogcVar);
        arrayList.add(new n57(this.currentAccount, ogcVar, true, false));
        getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
        pm.h3(new m87(this, j, arrayList, (byte) 4));
    }

    public final ylc C1(long j) {
        if (j >= 0) {
            umc umcVar = new umc();
            umcVar.user_id = j;
            return umcVar;
        }
        long j2 = -j;
        if (lc2.T(O0(Long.valueOf(j2)))) {
            qmc qmcVar = new qmc();
            qmcVar.channel_id = j2;
            return qmcVar;
        }
        smc smcVar = new smc();
        smcVar.chat_id = j2;
        return smcVar;
    }

    public final boolean C2(long j) {
        ArrayList arrayList = this.N0;
        return !arrayList.isEmpty() && arrayList.contains(Long.valueOf(j));
    }

    public final void C3(n57 n57Var) {
        if (n57Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (n57Var.k.mentioned) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xe7(messagesStorage, n57Var.j1(), -n57Var.k.peer_id.channel_id, n57.E0(n57Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(n57Var.j1()));
        long E0 = n57.E0(n57Var.k);
        getMessagesStorage().X0(0, 0, E0, arrayList);
        byte b = 2;
        getNotificationCenter().k(jq7.E0, Long.valueOf(E0), arrayList);
        int j1 = n57Var.j1();
        a9c a9cVar = n57Var.k;
        if (j1 < 0) {
            A3(n57.E0(a9cVar), TLObject.FLAG_31, n57Var.k.random_id);
            return;
        }
        if (a9cVar.peer_id.channel_id == 0) {
            mde mdeVar = new mde();
            mdeVar.id.add(Integer.valueOf(n57Var.j1()));
            getConnectionsManager().sendRequest(mdeVar, new w77(this, (byte) 3));
        } else {
            h3e h3eVar = new h3e();
            h3eVar.channel = j1(n57Var.k.peer_id.channel_id);
            h3eVar.id.add(Integer.valueOf(n57Var.j1()));
            getConnectionsManager().sendRequest(h3eVar, new gf1(b));
        }
    }

    public final void C4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        rde rdeVar = new rde();
        rdeVar.order = new ArrayList<>();
        rdeVar.folder_id = i;
        byte b = 1;
        rdeVar.force = true;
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
                krb krbVar = (krb) Y0.get(i3);
                if (!(krbVar instanceof asb)) {
                    boolean z = krbVar.pinned;
                    long j2 = krbVar.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(krbVar.pinnedNum));
                        if (!pth.B(krbVar.id)) {
                            r2c n1 = n1(krbVar.id);
                            jlb O0 = getMessagesController().O0(Long.valueOf(-krbVar.id));
                            if (lc2.Y(O0)) {
                                fzb fzbVar = new fzb();
                                fzbVar.community = getMessagesController().j1(O0.id);
                                rdeVar.order.add(fzbVar);
                                objectSize = fzbVar.getObjectSize();
                            } else {
                                ezb ezbVar = new ezb();
                                ezbVar.peer = n1;
                                rdeVar.order.add(ezbVar);
                                objectSize = ezbVar.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ne7(messagesStorage, arrayList2, arrayList3, b));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(rdeVar.order.size());
                int size2 = rdeVar.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    rdeVar.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                xc4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(rdeVar, new z77(this, j, (byte) 4));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            rdeVar.order = arrayList;
        }
        getConnectionsManager().sendRequest(rdeVar, new z77(this, j, (byte) 4));
    }

    public final void C5(long j, xtb xtbVar) {
        int g = pth.g(xtbVar);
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
        int i = jq7.W;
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
        xj6 xj6Var = (xj6) this.v1.f(j);
        if (xj6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) xj6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return md6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return md6.M0(2131752131, null);
            }
        }
        nlb P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            int i = 0;
            while (true) {
                if (i >= P0.participants.participants.size()) {
                    break;
                }
                qnb qnbVar = P0.participants.participants.get(i);
                if (qnbVar.user_id == j2) {
                    String str2 = qnbVar.rank;
                    if (str2 != null) {
                        return str2;
                    }
                    if ((qnbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant) != null) {
                        return channelParticipant.rank;
                    }
                    if (qnbVar instanceof unb) {
                        return md6.M0(2131752130, null);
                    }
                    if (qnbVar instanceof snb) {
                        return md6.M0(2131752131, null);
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

    public final boolean D2(jlb jlbVar, w8d w8dVar) {
        xnb xnbVar;
        ArrayList<qnb> arrayList;
        if (jlbVar != null && w8dVar != null) {
            if (hif.D(w8dVar)) {
                return !lc2.r0(jlbVar);
            }
            nlb P0 = P0(jlbVar.id);
            if (P0 != null && (xnbVar = P0.participants) != null && (arrayList = xnbVar.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    qnb qnbVar = arrayList.get(i);
                    if (qnbVar != null && qnbVar.user_id == w8dVar.id) {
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
        t5f t5fVar = this.m4;
        if (j2 == 0) {
            krb krbVar = (krb) this.W.f(j);
            if (krbVar != null) {
                krbVar.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = t5fVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    xvb xvbVar = (xvb) m.get(i);
                    if (xvbVar != null) {
                        xvbVar.unread_poll_votes_count = 0;
                    }
                }
                t5fVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            xvb g = t5fVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                t5fVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        nde ndeVar = new nde();
        ndeVar.peer = n1(j);
        if (j2 != 0 && !F2(j)) {
            ndeVar.top_msg_id = (int) j2;
            ndeVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(ndeVar, new gf1((byte) 2));
        jq7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void D4(int i, long j, boolean z) {
        gva gvaVar = new gva(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(gvaVar)) {
            return;
        }
        hashSet.add(gvaVar);
        this.n5.add(new Pair(gvaVar, new AtomicBoolean(z)));
        i87 i87Var = this.o5;
        pm.r(i87Var);
        pm.h3(i87Var);
    }

    public final void D5(xc7 xc7Var) {
        xc7 xc7Var2;
        eub c1;
        jlb O0;
        ArrayList arrayList = this.y;
        if (xc7Var != null) {
            ArrayList arrayList2 = xc7Var.k;
            ArrayList arrayList3 = xc7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = xc7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                krb krbVar = (krb) arrayList.get(i);
                boolean z = krbVar instanceof zrb;
                if ((krbVar instanceof yrb) || z) {
                    long j = krbVar.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (pth.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        xc7Var2 = xc7Var;
                        if (xc7Var2.b(getAccountInstance(), j2, krbVar, false)) {
                            if (x(krbVar)) {
                                arrayList3.add(krbVar);
                            }
                            arrayList2.add(krbVar);
                        }
                        i++;
                        xc7Var = xc7Var2;
                    }
                }
                xc7Var2 = xc7Var;
                i++;
                xc7Var = xc7Var2;
            }
            G3(xc7Var, arrayList2);
            try {
                Collections.sort(arrayList, this.z4);
            } catch (Exception unused) {
            }
        }
    }

    public final void E(long j, boolean z) {
        jlb O0 = O0(Long.valueOf(j));
        if (!lc2.T(O0) || O0.creator) {
            return;
        }
        xj6 xj6Var = this.W0;
        if (xj6Var.h(j) < 0) {
            if (lc2.p0(O0)) {
                z = false;
            }
            boolean z2 = z;
            xj6Var.k(j, Boolean.TRUE);
            a3e a3eVar = new a3e();
            a3eVar.channel = j1(j);
            a3eVar.participant = n1(getUserConfig().e());
            getConnectionsManager().sendRequest(a3eVar, new x87((byte) 0, j, this, O0, z2));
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
            w8d b2 = b2(Long.valueOf(j));
            return z ? pm.G2(pm.E2(hif.k(b2, true))) : pm.G2(pm.E2(hif.r(b2)));
        }
        jlb O0 = O0(Long.valueOf(-j));
        return pm.G2(pm.E2(O0 == null ? "" : O0.title));
    }

    public final boolean E2(krb krbVar, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (hashMap.isEmpty()) {
            return false;
        }
        if (hashMap.containsKey(Long.valueOf(krbVar.id)) || hashMap.containsKey(Long.valueOf(j))) {
            return true;
        }
        if (!(krbVar instanceof zrb)) {
            return false;
        }
        for (Long l : hashMap.keySet()) {
            if (l.longValue() > 0) {
                w8d b2 = b2(l);
                if (b2 != null) {
                    j2 = b2.linked_community_id;
                }
                j2 = 0;
            } else {
                jlb O0 = O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    j2 = O0.linked_community_id;
                }
                j2 = 0;
            }
            if (j2 != 0 && (-j2) == krbVar.id) {
                return true;
            }
        }
        return false;
    }

    public final void E3(long j, long j2) {
        long j3;
        ArrayList m;
        t5f t5fVar = this.m4;
        if (j2 == 0) {
            krb krbVar = (krb) this.W.f(j);
            if (krbVar != null) {
                krbVar.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = t5fVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    xvb xvbVar = (xvb) m.get(i);
                    if (xvbVar != null) {
                        xvbVar.unread_reactions_count = 0;
                    }
                }
                t5fVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            xvb g = t5fVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                t5fVar.z(j4, true);
            }
        }
        getMessagesStorage().q2(0, j, j2, false);
        ode odeVar = new ode();
        odeVar.peer = n1(j);
        if (j2 != 0) {
            if (F2(j)) {
                odeVar.saved_peer_id = n1(j2);
            } else {
                odeVar.top_msg_id = (int) j2;
                odeVar.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(odeVar, new gf1((byte) 2));
        jq7.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void E4(long j, w8d w8dVar, jlb jlbVar, eub eubVar, boolean z) {
        if (w8dVar == null && jlbVar == null && eubVar == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.commit();
        byte b = 2;
        if (pth.B(j)) {
            if (eubVar == null || eubVar.access_hash == 0) {
                return;
            }
            xde xdeVar = new xde();
            jzb jzbVar = new jzb();
            xdeVar.peer = jzbVar;
            jzbVar.chat_id = eubVar.id;
            jzbVar.access_hash = eubVar.access_hash;
            getConnectionsManager().sendRequest(xdeVar, new gf1(b), 2);
            return;
        }
        if (!z) {
            eee eeeVar = new eee();
            if (jlbVar != null) {
                eeeVar.peer = n1(-jlbVar.id);
            } else if (w8dVar != null) {
                eeeVar.peer = n1(w8dVar.id);
            }
            getConnectionsManager().sendRequest(eeeVar, new gf1(b), 2);
            return;
        }
        qxd qxdVar = new qxd();
        if (jlbVar != null) {
            qxdVar.peer = n1(-jlbVar.id);
        } else if (w8dVar != null) {
            qxdVar.peer = n1(w8dVar.id);
        }
        qxdVar.message = "";
        qxdVar.reason = zqc.b;
        getConnectionsManager().sendRequest(qxdVar, new gf1(b), 2);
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
        n57 n57Var;
        boolean z;
        rd7 rd7Var;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        jlb O0;
        o29 o29Var;
        a9c a9cVar;
        n57 n57Var2;
        nlb P0;
        j0c j0cVar;
        a9c a9cVar2;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        boolean z6 = i == 1;
        Object[] objArr = i == 5;
        Object[] objArr2 = i == 9;
        boolean B = pth.B(j);
        if (z6 || objArr == true || objArr2 == true) {
            j2 = 0;
            n57Var = null;
            z = false;
        } else {
            if (!tm6.z("dialog_bar_replied", j, this.c4, false)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    n57 n57Var3 = (n57) arrayList.get(i3);
                    if (n57Var3 != null && !n57Var3.r1 && (a9cVar2 = n57Var3.k) != null && a9cVar2.out && !(a9cVar2 instanceof ogc) && a9cVar2.peer_id != null && n57.E0(a9cVar2) == j) {
                        x3(j);
                        break;
                    }
                    i3++;
                }
            }
            boolean z7 = false;
            z = false;
            long j3 = 0;
            n57 n57Var4 = null;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                n57 n57Var5 = (n57) arrayList.get(i4);
                if (n57Var4 != null) {
                    if (!B) {
                        if (n57Var5.j1() <= n57Var4.j1()) {
                            if (n57Var5.j1() < 0) {
                            }
                            a9cVar = n57Var5.k;
                        }
                    }
                }
                a9cVar = n57Var5.k;
                long j4 = a9cVar.peer_id.channel_id;
                if (j4 != 0) {
                    j3 = j4;
                }
                n57Var4 = n57Var5;
                if ((a9cVar.action instanceof tac) && (P0 = P0(a9cVar.peer_id.channel_id)) != null && ((j0cVar = P0.call) == null || j0cVar.id != n57Var5.k.action.call.id)) {
                    h3(0, n57Var5.k.peer_id.channel_id, true);
                }
                if (!z7 && !n57Var5.b4()) {
                    z7 = true;
                }
                if (n57Var5.b4() && !n57Var5.B4() && !n57.z3(n57Var5.k)) {
                    if (n57Var5.Z3()) {
                        if (n57.j3(n57Var5.k.media.document) ? getMessagesController().r4.c1.f : true) {
                            ut6 mediaDataController = getMediaDataController();
                            a9c a9cVar3 = n57Var5.k;
                            mediaDataController.c(a9cVar3.media.document, a9cVar3.date, n57Var5.Y1);
                        }
                    } else if (!n57Var5.S2() && (n57Var5.G4() || n57Var5.V2())) {
                        ut6 mediaDataController2 = getMediaDataController();
                        a9c a9cVar4 = n57Var5.k;
                        n57Var2 = n57Var5;
                        mediaDataController2.d(0, n57Var2, a9cVar4.media.document, a9cVar4.date, false);
                        if (n57Var2.b4() && n57Var2.D4()) {
                            z = true;
                        }
                    }
                }
                n57Var2 = n57Var5;
                if (n57Var2.b4()) {
                    z = true;
                }
            }
            n57Var = n57Var4;
            j2 = j3;
        }
        getMediaDataController().a1(arrayList, j, i, 0L, null, 0, null);
        final long j5 = j;
        if (i == 5) {
            p29 f = p29.f(this.currentAccount);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                n57 n57Var6 = (n57) obj;
                if (n57Var6.B4() && f.c(n57.N1(n57Var6.k)) == null && n57.O1(n57Var6.k) != null && f.d(n57.O1(n57Var6.k)) == null) {
                    String O1 = n57.O1(n57Var6.k);
                    ArrayList arrayList2 = f.c;
                    int size2 = arrayList2.size();
                    int i6 = size;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            o29Var = null;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        int i8 = i7 + 1;
                        o29Var = (o29) obj2;
                        if (TextUtils.equals(O1, o29Var.b)) {
                            break;
                        }
                        i7 = i8;
                    }
                    if (o29Var == null) {
                        o29Var = new o29();
                        o29Var.g = true;
                        o29Var.b = n57.O1(n57Var6.k);
                        o29Var.a = -1;
                        o29Var.e = n57Var6;
                        o29Var.d = n57Var6.j1();
                        f.c.add(o29Var);
                    }
                    o29Var.h.add(Integer.valueOf(n57Var6.j1()));
                    pm.h3(new xs8(f, (byte) 13));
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
                n57 n57Var7 = (n57) obj3;
                if (n57Var7.j1() > 0 && (n57Var7.k.action instanceof rac)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(n57Var7);
                }
            }
            if (arrayList3 != null) {
                getNotificationCenter().k(jq7.o0, Long.valueOf(j5), arrayList3);
            }
        }
        getNotificationCenter().k(1, Long.valueOf(j5), arrayList, Boolean.valueOf(z6), Integer.valueOf(i));
        if (n57Var != null && !z6) {
            yrb yrbVar = (yrb) this.W.f(j5);
            if (!(n57Var.k.action instanceof z9c)) {
                if (yrbVar == null) {
                    jlb O02 = O0(Long.valueOf(j2));
                    if ((j2 == 0 || O02 != null) && (O02 == null || (!lc2.r0(O02) && !O02.min))) {
                        if (i21.a) {
                            StringBuilder o = qm8.o(j5, "not found dialog with id ", " dictCount = ");
                            o.append(this.W.m());
                            o.append(" allCount = ");
                            o.append(this.y.size());
                            xc4.b(o.toString());
                        }
                        final yrb yrbVar2 = new yrb();
                        yrbVar2.id = j5;
                        final int j1 = n57Var.j1();
                        yrbVar2.top_message = j1;
                        yrbVar2.last_message_date = n57Var.k.date;
                        yrbVar2.flags = lc2.T(O02) ? 1 : 0;
                        if (this.g0.get(j5, 0) > 0) {
                            yrbVar2.unread_count = this.g0.get(j5);
                            this.g0.delete(j5);
                            t2(j5, 0L, null);
                            if (m0()) {
                                z3 = true;
                                this.W.k(j5, yrbVar2);
                                this.y.add(yrbVar2);
                                ArrayList arrayList4 = new ArrayList();
                                for (i2 = 0; i2 < arrayList.size(); i2++) {
                                    n57 n57Var8 = (n57) arrayList.get(i2);
                                    if (n57Var8 != null && (n57Var8.j1() == n57Var.j1() || (n57Var8.L2() && n57Var.L2() && n57Var8.i1() == n57Var.i1()))) {
                                        arrayList4.add(n57Var8);
                                        if (n57Var8.k.peer_id.channel_id == 0) {
                                            this.a0.put(n57Var8.j1(), n57Var8);
                                            long j6 = n57Var8.k.random_id;
                                            if (j6 != 0) {
                                                this.Y.k(j6, n57Var8);
                                            }
                                        }
                                    }
                                }
                                this.X.k(j5, arrayList4);
                                this.o4.f(j5);
                                if (z3) {
                                    m5(null);
                                    getNotificationCenter().k(jq7.r, new Object[0]);
                                }
                                hg7 messagesStorage = getMessagesStorage();
                                ag7 ag7Var = new ag7() { // from class: lc7
                                    @Override // ag7
                                    public final void a(int i10) {
                                        rd7 rd7Var2 = rd7.this;
                                        if (i10 != -1) {
                                            if (i10 != 0) {
                                                yrbVar2.folder_id = i10;
                                                rd7Var2.m5(null);
                                                rd7Var2.getNotificationCenter().k(jq7.r, Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (j1 > 0) {
                                            long j7 = j5;
                                            if (pth.B(j7)) {
                                                return;
                                            }
                                            rd7Var2.q3(rd7Var2.n1(j7), 0L);
                                        }
                                    }
                                };
                                rd7Var = this;
                                j5 = j;
                                messagesStorage.a.b(new if7(messagesStorage, j, ag7Var, (byte) 1));
                                z2 = true;
                            }
                        }
                        z3 = false;
                        this.W.k(j5, yrbVar2);
                        this.y.add(yrbVar2);
                        ArrayList arrayList42 = new ArrayList();
                        while (i2 < arrayList.size()) {
                        }
                        this.X.k(j5, arrayList42);
                        this.o4.f(j5);
                        if (z3) {
                        }
                        hg7 messagesStorage2 = getMessagesStorage();
                        ag7 ag7Var2 = new ag7() { // from class: lc7
                            @Override // ag7
                            public final void a(int i10) {
                                rd7 rd7Var2 = rd7.this;
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        yrbVar2.folder_id = i10;
                                        rd7Var2.m5(null);
                                        rd7Var2.getNotificationCenter().k(jq7.r, Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                if (j1 > 0) {
                                    long j7 = j5;
                                    if (pth.B(j7)) {
                                        return;
                                    }
                                    rd7Var2.q3(rd7Var2.n1(j7), 0L);
                                }
                            }
                        };
                        rd7Var = this;
                        j5 = j;
                        messagesStorage2.a.b(new if7(messagesStorage2, j, ag7Var2, (byte) 1));
                        z2 = true;
                    }
                } else {
                    rd7Var = this;
                    if ((yrbVar.top_message <= 0 || n57Var.j1() <= 0 || n57Var.j1() <= yrbVar.top_message) && ((yrbVar.top_message >= 0 || n57Var.j1() >= 0 || n57Var.j1() >= yrbVar.top_message) && rd7Var.X.h(j5) >= 0 && yrbVar.top_message >= 0 && yrbVar.last_message_date > n57Var.k.date)) {
                        z2 = false;
                    } else {
                        n57 n57Var9 = (n57) rd7Var.a0.get(yrbVar.top_message);
                        if (n57Var9 != null && n57Var9.k.peer_id.channel_id == 0) {
                            rd7Var.a0.remove(yrbVar.top_message);
                        }
                        if (n57Var9 != null) {
                            long j7 = n57Var9.k.random_id;
                            if (j7 != 0) {
                                rd7Var.Y.l(j7);
                            }
                        }
                        yrbVar.top_message = n57Var.j1();
                        yrbVar.last_message_date = n57Var.k.date;
                        ArrayList arrayList5 = new ArrayList(1);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            n57 n57Var10 = (n57) arrayList.get(i10);
                            if (n57Var10 != null && (n57Var10.j1() == n57Var.j1() || (n57Var10.L2() && n57Var.L2() && n57Var10.i1() == n57Var.i1()))) {
                                arrayList5.add(n57Var10);
                            }
                        }
                        rd7Var.X.k(j5, arrayList5);
                        rd7Var.o4.f(j5);
                        if (n57Var.k.peer_id.channel_id == 0) {
                            rd7Var.a0.put(n57Var.j1(), n57Var);
                            long j8 = n57Var.k.random_id;
                            if (j8 != 0) {
                                rd7Var.Y.k(j8, n57Var);
                            }
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    rd7Var.m5(null);
                }
                if (z) {
                    rd7Var.getMediaDataController().y0(j5);
                }
                return z2;
            }
            if (yrbVar != null) {
                this.y.remove(yrbVar);
                this.I.remove(yrbVar);
                this.J.remove(yrbVar);
                this.L.remove(yrbVar);
                this.K.remove(yrbVar);
                this.M.remove(yrbVar);
                this.P.remove(yrbVar);
                int i11 = 0;
                while (true) {
                    xc7[] xc7VarArr = this.Q;
                    if (i11 >= xc7VarArr.length) {
                        break;
                    }
                    xc7 xc7Var = xc7VarArr[i11];
                    if (xc7Var != null) {
                        xc7Var.k.remove(yrbVar);
                        this.Q[i11].l.remove(yrbVar);
                    }
                    i11++;
                }
                this.w4.remove(yrbVar);
                this.N.remove(yrbVar);
                this.O.remove(yrbVar);
                this.H.remove(yrbVar);
                this.W.l(yrbVar.id);
                this.U.remove(Long.valueOf(yrbVar.id));
                this.V.remove(Long.valueOf(yrbVar.id));
                int i12 = this.X1.get(yrbVar.folder_id, 0);
                if (i12 > 0) {
                    this.X1.put(yrbVar.folder_id, i12 - 1);
                }
                this.X.l(yrbVar.id);
                ArrayList arrayList6 = (ArrayList) this.w.get(yrbVar.folder_id);
                if (arrayList6 != null) {
                    arrayList6.remove(yrbVar);
                }
                w4(yrbVar);
                n57 n57Var11 = (n57) this.a0.get(yrbVar.top_message);
                if (n57Var11 != null && n57Var11.k.peer_id.channel_id == 0) {
                    this.a0.remove(yrbVar.top_message);
                }
                if (n57Var11 != null) {
                    long j9 = n57Var11.k.random_id;
                    if (j9 != 0) {
                        this.Y.l(j9);
                    }
                }
                z4 = false;
                yrbVar.top_message = 0;
                getNotificationsController().S(yrbVar.id);
                getNotificationCenter().k(jq7.R0, new Object[0]);
            } else {
                z4 = false;
            }
            if (!pth.y(j5)) {
                return z4;
            }
            jc2 i1 = i1(-j5, z4, null);
            if (i1 != null && (O0 = O0(Long.valueOf(n57Var.k.action.channel_id))) != null) {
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
            tc7 tc7Var = (tc7) sparseArray.get(i);
            if (tc7Var != null) {
                if (tc7Var.a) {
                    return;
                }
                if (System.currentTimeMillis() - tc7Var.b <= this.r4.K1.f() * 1000 && !z) {
                    return;
                }
            }
            if (tc7Var == null) {
                tc7Var = new tc7();
                tc7Var.a = true;
                sparseArray.put(i, tc7Var);
            }
            tc7Var.a = false;
            l4e l4eVar = new l4e();
            vyb vybVar = new vyb();
            l4eVar.chatlist = vybVar;
            vybVar.filter_id = i;
            getConnectionsManager().sendRequest(l4eVar, new gc7((Object) this, i, (Object) tc7Var, (byte) 10));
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

    public final kmc F1(long j) {
        kmc kmcVar;
        x8d c2 = c2(j);
        return (c2 == null || (kmcVar = c2.settings) == null) ? (kmc) this.l1.f(j) : kmcVar;
    }

    public final boolean F2(long j) {
        jlb O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.monoforum;
    }

    public final boolean F3(jlb jlbVar, w8d w8dVar, klb klbVar) {
        xnb xnbVar;
        ArrayList<qnb> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (klbVar == null) {
            return true;
        }
        klb klbVar2 = null;
        if (jlbVar != null && w8dVar != null) {
            if (hif.D(w8dVar)) {
                klbVar2 = jlbVar.admin_rights;
            } else {
                nlb P0 = P0(jlbVar.id);
                if (P0 != null && (xnbVar = P0.participants) != null && (arrayList = xnbVar.participants) != null) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        qnb qnbVar = arrayList.get(i);
                        if (qnbVar == null || qnbVar.user_id != w8dVar.id) {
                            i++;
                        } else if ((qnbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant) != null) {
                            klbVar2 = channelParticipant.admin_rights;
                        }
                    }
                }
            }
        }
        if ((!klbVar.change_info || (klbVar2 != null && klbVar2.change_info)) && ((!klbVar.post_messages || (klbVar2 != null && klbVar2.post_messages)) && ((!klbVar.edit_messages || (klbVar2 != null && klbVar2.edit_messages)) && ((!klbVar.delete_messages || (klbVar2 != null && klbVar2.delete_messages)) && ((!klbVar.ban_users || (klbVar2 != null && klbVar2.ban_users)) && ((!klbVar.invite_users || (klbVar2 != null && klbVar2.invite_users)) && ((!klbVar.pin_messages || (klbVar2 != null && klbVar2.pin_messages)) && ((!klbVar.add_admins || (klbVar2 != null && klbVar2.add_admins)) && ((!klbVar.anonymous || (klbVar2 != null && klbVar2.anonymous)) && ((!klbVar.manage_call || (klbVar2 != null && klbVar2.manage_call)) && ((!klbVar.other || (klbVar2 != null && klbVar2.other)) && (!klbVar.manage_linked_peers || (klbVar2 != null && klbVar2.manage_linked_peers))))))))))))) {
            if (!klbVar.manage_topics) {
                return true;
            }
            if (klbVar2 != null && klbVar2.manage_topics) {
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
        jmd jmdVar;
        jmd jmdVar2;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        int i5;
        xj6 xj6Var;
        w8d w8dVar;
        rd7 rd7Var;
        Integer num;
        jlb jlbVar;
        ArrayList arrayList;
        a9c a9cVar;
        int i6;
        jlb jlbVar2;
        ArrayList arrayList2;
        final rd7 rd7Var2 = this;
        Integer num2 = 0;
        if (z) {
            if (rd7Var2.j2) {
                return;
            }
            rd7Var2.getUserConfig().x(1, false);
            rd7Var2.j2 = true;
            final byte b = 0;
            rd7Var2.getConnectionsManager().sendRequest(new nbe(), new RequestDelegate(rd7Var2) { // from class: x97
                public final /* synthetic */ rd7 b;

                {
                    this.b = rd7Var2;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b) {
                        case 0:
                            if (tLObject != null) {
                                rd7 rd7Var3 = this.b;
                                rd7Var3.k2 = (dod) tLObject;
                                for (int i7 = 0; i7 < rd7Var3.k2.dialogs.size(); i7++) {
                                    rd7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                rd7Var3.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (bvbVar == null) {
                                rd7 rd7Var4 = this.b;
                                rd7Var4.l2 = (jmd) tLObject;
                                rd7Var4.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            bae baeVar = new bae();
            baeVar.limit = 100;
            baeVar.exclude_pinned = true;
            baeVar.offset_peer = new z2c();
            final byte b2 = 1;
            getConnectionsManager().sendRequest(baeVar, new RequestDelegate(this) { // from class: x97
                public final /* synthetic */ rd7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    switch (b2) {
                        case 0:
                            if (tLObject != null) {
                                rd7 rd7Var3 = this.b;
                                rd7Var3.k2 = (dod) tLObject;
                                for (int i7 = 0; i7 < rd7Var3.k2.dialogs.size(); i7++) {
                                    rd7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                rd7Var3.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (bvbVar == null) {
                                rd7 rd7Var4 = this.b;
                                rd7Var4.l2 = (jmd) tLObject;
                                rd7Var4.F4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (rd7Var2.k2 == null || (jmdVar = rd7Var2.l2) == null) {
            return;
        }
        int size = jmdVar.messages.size();
        final int size2 = rd7Var2.l2.dialogs.size();
        rd7Var2.v0(rd7Var2.k2);
        rd7Var2.l2.dialogs.addAll(rd7Var2.k2.dialogs);
        rd7Var2.l2.messages.addAll(rd7Var2.k2.messages);
        rd7Var2.l2.users.addAll(rd7Var2.k2.users);
        rd7Var2.l2.chats.addAll(rd7Var2.k2.chats);
        xj6 xj6Var2 = new xj6();
        final xj6 xj6Var3 = new xj6();
        xj6 xj6Var4 = new xj6();
        xj6 xj6Var5 = new xj6();
        for (int i7 = 0; i7 < rd7Var2.l2.users.size(); i7++) {
            w8d w8dVar2 = rd7Var2.l2.users.get(i7);
            xj6Var4.k(w8dVar2.id, w8dVar2);
        }
        for (int i8 = 0; i8 < rd7Var2.l2.chats.size(); i8++) {
            jlb jlbVar3 = rd7Var2.l2.chats.get(i8);
            xj6Var5.k(jlbVar3.id, jlbVar3);
        }
        int i9 = 0;
        a9c a9cVar2 = null;
        while (i9 < rd7Var2.l2.messages.size()) {
            a9c a9cVar3 = rd7Var2.l2.messages.get(i9);
            if (i9 < size && (a9cVar2 == null || a9cVar3.date < a9cVar2.date)) {
                a9cVar2 = a9cVar3;
            }
            ylc ylcVar = a9cVar3.peer_id;
            int i10 = i9;
            long j = ylcVar.channel_id;
            if (j != 0) {
                jlb jlbVar4 = (jlb) xj6Var5.f(j);
                if (jlbVar4 != null && jlbVar4.left) {
                }
                n57 n57Var = new n57(rd7Var2.currentAccount, a9cVar3, xj6Var4, xj6Var5, false, true);
                long E0 = n57.E0(n57Var.k);
                arrayList2 = (ArrayList) xj6Var3.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                arrayList2.add(n57Var);
                xj6Var3.k(E0, arrayList2);
            } else {
                long j2 = ylcVar.chat_id;
                if (j2 != 0 && (jlbVar2 = (jlb) xj6Var5.f(j2)) != null && jlbVar2.migrated_to != null) {
                }
                n57 n57Var2 = new n57(rd7Var2.currentAccount, a9cVar3, xj6Var4, xj6Var5, false, true);
                long E02 = n57.E0(n57Var2.k);
                arrayList2 = (ArrayList) xj6Var3.f(E02);
                if (arrayList2 == null) {
                }
                arrayList2.add(n57Var2);
                xj6Var3.k(E02, arrayList2);
            }
            i9 = i10 + 1;
        }
        int i11 = 0;
        while (true) {
            int size3 = rd7Var2.l2.dialogs.size();
            jmdVar2 = rd7Var2.l2;
            concurrentHashMap = rd7Var2.V;
            concurrentHashMap2 = rd7Var2.U;
            if (i11 >= size3) {
                break;
            }
            krb krbVar = jmdVar2.dialogs.get(i11);
            pth.w(krbVar);
            long j3 = krbVar.id;
            if (j3 != 0) {
                if (krbVar.last_message_date == 0 && (arrayList = (ArrayList) xj6Var3.f(j3)) != null) {
                    int i12 = TLObject.FLAG_31;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        n57 n57Var3 = (n57) arrayList.get(i13);
                        if (n57Var3 != null && (a9cVar = n57Var3.k) != null && (i6 = a9cVar.date) > i12) {
                            i12 = i6;
                        }
                    }
                    if (i12 > Integer.MIN_VALUE) {
                        krbVar.last_message_date = i12;
                    }
                }
                boolean x = pth.x(krbVar);
                long j4 = krbVar.id;
                if (x) {
                    jlb jlbVar5 = (jlb) xj6Var5.f(-j4);
                    if (jlbVar5 == null || !jlbVar5.left) {
                        rd7Var = this;
                        num = num2;
                        rd7Var.U0.put(-krbVar.id, krbVar.pts);
                    }
                } else {
                    rd7Var = this;
                    num = num2;
                    if (pth.y(j4) && (jlbVar = (jlb) xj6Var5.f(-krbVar.id)) != null && jlbVar.migrated_to != null) {
                        i11++;
                        rd7Var2 = rd7Var;
                        num2 = num;
                    }
                }
                xj6Var2.k(krbVar.id, krbVar);
                Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(krbVar.id));
                if (num3 == null) {
                    num3 = num;
                }
                concurrentHashMap2.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num3.intValue(), krbVar.read_inbox_max_id)));
                Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar.id));
                if (num4 == null) {
                    num4 = num;
                }
                concurrentHashMap.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num4.intValue(), krbVar.read_outbox_max_id)));
                i11++;
                rd7Var2 = rd7Var;
                num2 = num;
            }
            rd7Var = this;
            num = num2;
            i11++;
            rd7Var2 = rd7Var;
            num2 = num;
        }
        uo5.T(jmdVar2.messages);
        int i14 = 0;
        while (i14 < rd7Var2.l2.messages.size()) {
            a9c a9cVar4 = rd7Var2.l2.messages.get(i14);
            b9c b9cVar = a9cVar4.action;
            if ((b9cVar instanceof r9c) && (w8dVar = (w8d) xj6Var4.f(b9cVar.user_id)) != null && w8dVar.bot) {
                a9cVar4.reply_markup = new wqc();
                a9cVar4.flags |= 64;
            }
            b9c b9cVar2 = a9cVar4.action;
            if ((b9cVar2 instanceof z9c) || (b9cVar2 instanceof j9c)) {
                i5 = size;
                xj6Var = xj6Var2;
                a9cVar4.unread = false;
                a9cVar4.media_unread = false;
            } else {
                ConcurrentHashMap concurrentHashMap3 = a9cVar4.out ? concurrentHashMap : concurrentHashMap2;
                Integer num5 = (Integer) concurrentHashMap3.get(Long.valueOf(a9cVar4.dialog_id));
                if (num5 == null) {
                    i5 = size;
                    xj6Var = xj6Var2;
                    num5 = Integer.valueOf(rd7Var2.getMessagesStorage().W(a9cVar4.dialog_id, a9cVar4.out));
                    concurrentHashMap3.put(Long.valueOf(a9cVar4.dialog_id), num5);
                } else {
                    i5 = size;
                    xj6Var = xj6Var2;
                }
                a9cVar4.unread = num5.intValue() < a9cVar4.id;
            }
            i14++;
            size = i5;
            xj6Var2 = xj6Var;
        }
        final int i15 = size;
        final xj6 xj6Var6 = xj6Var2;
        final hg7 messagesStorage = rd7Var2.getMessagesStorage();
        final jmd jmdVar3 = rd7Var2.l2;
        final a9c a9cVar5 = a9cVar2;
        messagesStorage.a.b(new Runnable(jmdVar3, size2, i, i2, i3, i4, a9cVar5, i15, xj6Var6, xj6Var3) { // from class: je7
            public final /* synthetic */ jmd b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int h;
            public final /* synthetic */ a9c n;
            public final /* synthetic */ xj6 r;
            public final /* synthetic */ xj6 s;

            {
                this.r = xj6Var6;
                this.s = xj6Var3;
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
                hg7 hg7Var = hg7.this;
                final jmd jmdVar4 = this.b;
                int i16 = this.c;
                int i17 = this.d;
                final int i18 = this.e;
                final int i19 = this.f;
                final int i20 = this.h;
                a9c a9cVar6 = this.n;
                xj6 xj6Var7 = this.r;
                final xj6 xj6Var8 = this.s;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = jmdVar4.dialogs.size() - i16;
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    int i21 = i16;
                    while (i21 < jmdVar4.dialogs.size()) {
                        arrayList6.add(Long.valueOf(jmdVar4.dialogs.get(i21).id));
                        i21++;
                        xj6Var7 = xj6Var7;
                    }
                    final xj6 xj6Var9 = xj6Var7;
                    int i22 = 0;
                    SQLiteCursor queryFinalized = hg7Var.b.queryFinalized("SELECT did, pinned FROM dialogs WHERE 1", new Object[0]);
                    int i23 = 0;
                    while (queryFinalized.next()) {
                        try {
                            a9c a9cVar7 = a9cVar6;
                            long longValue = queryFinalized.longValue(i22);
                            int i24 = i17;
                            int intValue = queryFinalized.intValue(1);
                            if (!pth.B(longValue)) {
                                arrayList4.add(Long.valueOf(longValue));
                                if (intValue > 0) {
                                    i23 = Math.max(intValue, i23);
                                    longSparseIntArray.put(longValue, intValue);
                                    arrayList5.add(Long.valueOf(longValue));
                                }
                            }
                            a9cVar6 = a9cVar7;
                            i17 = i24;
                            i22 = 0;
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z2 = true;
                            try {
                                hg7Var.p(e, z2);
                                SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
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
                                sQLiteDatabase = hg7Var.b;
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
                            sQLiteDatabase = hg7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    int i25 = i17;
                    a9c a9cVar8 = a9cVar6;
                    Collections.sort(arrayList5, new if4(longSparseIntArray, (byte) 2));
                    while (arrayList5.size() < size4) {
                        arrayList5.add(0, 0L);
                    }
                    queryFinalized.dispose();
                    String str = "(" + TextUtils.join(",", arrayList4) + ")";
                    hg7Var.b.beginTransaction();
                    hg7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM dialogs WHERE did IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM polls_v2 WHERE 1").stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM widget_state WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM widget_heights WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM media_v4 WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM messages_holes WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid IN " + str).stepThis().dispose();
                    hg7Var.b.commitTransaction();
                    int i26 = 0;
                    while (i26 < size4) {
                        krb krbVar2 = jmdVar4.dialogs.get(i16 + i26);
                        if (!(krbVar2 instanceof yrb) || krbVar2.pinned) {
                            int indexOf = arrayList5.indexOf(Long.valueOf(krbVar2.id));
                            int indexOf2 = arrayList6.indexOf(Long.valueOf(krbVar2.id));
                            if (indexOf == -1 || indexOf2 == -1) {
                                arrayList3 = arrayList6;
                            } else if (indexOf == indexOf2) {
                                arrayList3 = arrayList6;
                                int i27 = longSparseIntArray.get(krbVar2.id, -1);
                                if (i27 != -1) {
                                    krbVar2.pinnedNum = i27;
                                }
                            } else {
                                arrayList3 = arrayList6;
                                int i28 = longSparseIntArray.get(((Long) arrayList5.get(indexOf2)).longValue(), -1);
                                if (i28 != -1) {
                                    krbVar2.pinnedNum = i28;
                                }
                            }
                            if (krbVar2.pinnedNum == 0) {
                                krbVar2.pinnedNum = (size4 - i26) + i23;
                            }
                        } else {
                            arrayList3 = arrayList6;
                        }
                        i26++;
                        arrayList6 = arrayList3;
                    }
                    hg7Var.k1(jmdVar4, 0);
                    hg7Var.H1(i25, i18, i19, i20);
                    int m = hg7Var.getUserConfig().m(0) + jmdVar4.dialogs.size();
                    int i29 = a9cVar8.id;
                    int i30 = a9cVar8.date;
                    ylc ylcVar2 = a9cVar8.peer_id;
                    long j11 = ylcVar2.channel_id;
                    if (j11 != 0) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= jmdVar4.chats.size()) {
                                j10 = 0;
                                break;
                            }
                            jlb jlbVar6 = jmdVar4.chats.get(i31);
                            if (jlbVar6.id == j11) {
                                j10 = jlbVar6.access_hash;
                                break;
                            }
                            i31++;
                        }
                        j7 = j11;
                        j8 = j10;
                        j5 = 0;
                        j6 = 0;
                    } else {
                        long j12 = ylcVar2.chat_id;
                        if (j12 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= jmdVar4.chats.size()) {
                                    j9 = 0;
                                    break;
                                }
                                jlb jlbVar7 = jmdVar4.chats.get(i32);
                                if (jlbVar7.id == j12) {
                                    j9 = jlbVar7.access_hash;
                                    break;
                                }
                                i32++;
                            }
                            j6 = j12;
                            j8 = j9;
                            j5 = 0;
                            j7 = 0;
                        } else {
                            long j13 = ylcVar2.user_id;
                            if (j13 != 0) {
                                for (int i33 = 0; i33 < jmdVar4.users.size(); i33++) {
                                    w8d w8dVar3 = jmdVar4.users.get(i33);
                                    if (w8dVar3.id == j13) {
                                        j5 = j13;
                                        j8 = w8dVar3.access_hash;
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
                        hg7Var.getUserConfig().w(i37, i35, i36, j5, j6, j7, j8);
                        hg7Var.getUserConfig().y(i37, m);
                        i34 = i37 + 1;
                        i29 = i35;
                        i30 = i36;
                    }
                    hg7Var.getUserConfig().w = false;
                    hg7Var.getUserConfig().u(false);
                    final rd7 messagesController = hg7Var.getMessagesController();
                    messagesController.getClass();
                    Utilities.d.b(new Runnable() { // from class: ub7
                        @Override // java.lang.Runnable
                        public final void run() {
                            rd7 rd7Var3 = rd7.this;
                            rd7Var3.d2 = false;
                            rd7Var3.getMessagesStorage().P1(i18);
                            rd7Var3.getMessagesStorage().O1(i19);
                            rd7Var3.getMessagesStorage().Q1(i20);
                            rd7Var3.Z0();
                            pm.h3(new az6(rd7Var3, jmdVar4, xj6Var9, xj6Var8, (byte) 8));
                        }
                    });
                    SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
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
        rd7Var2.k2 = null;
        rd7Var2.l2 = null;
    }

    public final void F5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.L0.size(); i++) {
                ((xc7) this.L0.get(i)).p = false;
            }
        } else {
            if (!((xc7) this.L0.get(0)).d()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= this.L0.size()) {
                        break;
                    }
                    if (((xc7) this.L0.get(i2)).d()) {
                        this.L0.add(0, (xc7) this.L0.remove(i2));
                        break;
                    }
                    i2++;
                }
            }
            t3();
        }
        getMessagesStorage().E1();
        getNotificationCenter().k(jq7.P2, new Object[0]);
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
        xj6 xj6Var = this.T1;
        xj6 clone = xj6Var != null ? xj6Var.clone() : null;
        xj6 xj6Var2 = this.U1;
        pm.h3(new y77(this, clone, xj6Var2 != null ? xj6Var2.clone() : null, b));
        return true;
    }

    public final gld G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new nb7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        xj6 xj6Var;
        w8d b2;
        x9d x9dVar;
        if ((!z || !pth.D(j) || (b2 = b2(Long.valueOf(j))) == null || (x9dVar = b2.status) == null || x9dVar.expires >= 0) && (xj6Var = (xj6) this.c0.f(j)) != null) {
            return (CharSequence) xj6Var.f(j2);
        }
        return null;
    }

    public final boolean G2(long j) {
        jlb O0 = O0(Long.valueOf(-j));
        return lc2.p0(O0) && lc2.A(this.currentAccount, O0, 24);
    }

    public final void G3(xc7 xc7Var, ArrayList arrayList) {
        if (!this.S || xc7Var == null || xc7Var.d() || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(50, arrayList.size());
        long j = 1;
        for (int i = 0; i < min; i++) {
            j = (j * 31) + ((krb) arrayList.get(i)).id;
        }
        int i2 = xc7Var.a;
        SparseArray sparseArray = this.T;
        Long l = (Long) sparseArray.get(i2);
        if (l == null || l.longValue() != j) {
            sparseArray.put(xc7Var.a, Long.valueOf(j));
            ArrayList arrayList2 = new ArrayList(min);
            for (int i3 = 0; i3 < min; i3++) {
                krb krbVar = (krb) arrayList.get(i3);
                arrayList2.add(new Pair(Long.valueOf(krbVar.id), Integer.valueOf(krbVar.last_message_date)));
            }
            hg7 messagesStorage = getMessagesStorage();
            int i4 = xc7Var.a;
            messagesStorage.getClass();
            if (arrayList2.isEmpty()) {
                return;
            }
            messagesStorage.a.b(new qe7(messagesStorage, i4, arrayList2, (byte) 3));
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
        if (!w2((krb) this.W.f(j))) {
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
        xj6 xj6Var = new xj6();
        xj6 xj6Var2 = new xj6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (!it3.hasNext()) {
                this.h0 = xj6Var.m();
                pm.h3(new y77(this, xj6Var, xj6Var2, (byte) 1));
                return;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Long l = (Long) entry.getKey();
            boolean B = pth.B(l.longValue());
            Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                Integer num = (Integer) entry2.getKey();
                ArrayList arrayList = (ArrayList) entry2.getValue();
                xj6 xj6Var3 = new xj6();
                xj6 xj6Var4 = new xj6();
                xj6Var.k(l.longValue(), xj6Var3);
                xj6Var2.k(l.longValue(), xj6Var4);
                if (l.longValue() > 0 || B || arrayList.size() == i4) {
                    it = it3;
                    it2 = it4;
                    id7 id7Var = (id7) arrayList.get(0);
                    w8d b2 = b2(Long.valueOf(id7Var.b));
                    if (b2 == null) {
                        it3 = it;
                        it4 = it2;
                        i4 = 1;
                    } else {
                        boolean z = l.longValue() < 0 && !B;
                        muc mucVar = id7Var.c;
                        if (mucVar instanceof vuc) {
                            str = z ? md6.a0("IsRecordingAudio", null, 2131748741, d2(b2)) : md6.M0(2131745882, null);
                            i = 1;
                        } else {
                            if (mucVar instanceof wuc) {
                                str = z ? md6.a0("IsRecordingRound", null, 2131748740, d2(b2)) : md6.M0(2131745881, null);
                            } else if (mucVar instanceof ivc) {
                                str = z ? md6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : md6.M0(2131745098, null);
                            } else {
                                if (mucVar instanceof cvc) {
                                    a03 = z ? md6.a0("IsSendingAudio", null, 2131748736, d2(b2)) : md6.M0(2131745105, null);
                                } else if (mucVar instanceof kvc) {
                                    a03 = z ? md6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : md6.M0(2131745098, null);
                                } else if (mucVar instanceof xuc) {
                                    a03 = z ? md6.a0("IsRecordingVideo", null, 2131748739, d2(b2)) : md6.M0(2131745878, null);
                                } else if (mucVar instanceof evc) {
                                    a03 = z ? md6.a0("IsSendingFile", null, 2131748735, d2(b2)) : md6.M0(2131745104, null);
                                } else if (mucVar instanceof gvc) {
                                    a03 = z ? md6.a0("IsSendingPhoto", null, 2131748733, d2(b2)) : md6.M0(2131745101, null);
                                } else if (mucVar instanceof suc) {
                                    i = 3;
                                    str = z ? md6.a0("IsSendingGame", null, 2131748734, d2(b2)) : md6.M0(2131745103, null);
                                } else {
                                    if (mucVar instanceof tuc) {
                                        a0 = z ? md6.a0("IsSelectingLocation", null, 2131748737, d2(b2)) : md6.M0(2131745169, null);
                                    } else if (mucVar instanceof ouc) {
                                        a0 = z ? md6.a0("IsSelectingContact", null, 2131748738, d2(b2)) : md6.M0(2131745170, null);
                                    } else {
                                        if (mucVar instanceof ruc) {
                                            String str2 = ((ruc) mucVar).emoticon;
                                            a02 = z ? md6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b2), str2) : md6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                        } else if (mucVar instanceof puc) {
                                            a02 = z ? md6.a0("IsChoosingSticker", null, 2131748743, d2(b2)) : md6.M0(2131752029, null);
                                        } else {
                                            a0 = z ? md6.a0("IsTypingGroup", null, 2131748730, d2(b2)) : md6.M0(2131743269, null);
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
                        w8d b22 = b2(Long.valueOf(((id7) obj).b));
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
                            a04 = md6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                        } else if (arrayList.size() > 2) {
                            try {
                                a04 = String.format(md6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                            } catch (Exception unused) {
                                a04 = "LOC_ERR: AndMoreTypingGroup";
                            }
                        } else {
                            a04 = md6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                        }
                        str = a04;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        str = null;
                    }
                }
                if (str != null) {
                    Paint paint = eve.D0;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setTypeface(pm.o());
                        paint.setTextSize(pm.M(14.0f));
                    }
                    xj6Var3.k(num.intValue(), lw3.m(str, paint.getFontMetricsInt(), false, null, 0));
                    xj6Var4.k(num.intValue(), Integer.valueOf(i2));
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
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xd7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        if (!getUserConfig().o() || this.B0) {
            return;
        }
        this.B0 = true;
        h5e h5eVar = new h5e();
        h5eVar.offset = z ? 0 : this.C0.size();
        h5eVar.limit = z ? 20 : 100;
        getConnectionsManager().sendRequest(h5eVar, new oj1((Object) this, z, (Object) h5eVar, (byte) 8));
    }

    public final Integer H1(long j, long j2) {
        xj6 xj6Var = (xj6) this.d0.f(j);
        if (xj6Var == null) {
            return null;
        }
        return (Integer) xj6Var.f(j2);
    }

    public final boolean H2(long j) {
        jlb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        return lc2.V(O0) && O0.in_news;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H4(n57 n57Var) {
        if (n57Var == null) {
            return;
        }
        hg7 messagesStorage = getMessagesStorage();
        long E0 = n57.E0(n57Var.k);
        int T0 = n57Var.T0();
        messagesStorage.getClass();
        xj6 xj6Var = new xj6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        xj6Var.k(E0, arrayList);
        Object[] objArr = 0;
        messagesStorage.L(new xa7((Object) messagesStorage, (Object) xj6Var, false, (byte) 2));
        y5e y5eVar = new y5e();
        y5eVar.peer = n1(n57.E0(n57Var.k));
        a9c a9cVar = n57Var.k;
        y5eVar.receiver_id = s1(a9cVar != null ? a9cVar.ephemeralReceiverBotId : 0L);
        y5eVar.id = n57Var.T0();
        getConnectionsManager().sendRequestTyped(y5eVar, new ar0(objArr == true ? 1 : 0));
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
                n57 n57Var = (n57) obj;
                if (n57Var.D3() && !arrayList2.contains(Long.valueOf(n57Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(n57Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((id7) arrayList4.get(i2)).b))) {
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

    public final void I(jlb jlbVar, w8d w8dVar, fd7 fd7Var) {
        qnb qnbVar;
        ArrayList<qnb> arrayList;
        if (jlbVar.megagroup || lc2.T(jlbVar)) {
            a3e a3eVar = new a3e();
            a3eVar.channel = j1(jlbVar.id);
            a3eVar.participant = q1(w8dVar);
            getConnectionsManager().sendRequest(a3eVar, new df5(fd7Var, (byte) 10));
            return;
        }
        nlb P0 = P0(jlbVar.id);
        if (P0 == null) {
            fd7Var.a(false, null, null);
            return;
        }
        xnb xnbVar = P0.participants;
        if (xnbVar != null && (arrayList = xnbVar.participants) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qnbVar = P0.participants.participants.get(i);
                if (qnbVar != null && qnbVar.user_id == w8dVar.id) {
                    break;
                }
            }
        }
        qnbVar = null;
        boolean z = qnbVar != null;
        xnb xnbVar2 = P0.participants;
        fd7Var.a(z, (xnbVar2 == null || xnbVar2.admin_id != w8dVar.id) ? null : hd2.k0(true), null);
    }

    public final xy6 I0() {
        xy6 xy6Var = this.n0;
        if (xy6Var != null) {
            return xy6Var;
        }
        synchronized (D5[this.currentAccount]) {
            xy6 xy6Var2 = this.n0;
            if (xy6Var2 != null) {
                return xy6Var2;
            }
            xy6 xy6Var3 = new xy6(this.currentAccount);
            this.n0 = xy6Var3;
            return xy6Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            nrc nrcVar = (nrc) arrayList.get(i);
            Set set = this.Q3;
            if ((set == null || !set.contains(nrcVar.reason)) && !"sensitive".equals(nrcVar.reason)) {
                if (!"all".equals(nrcVar.platform)) {
                    if ("android".equals(nrcVar.platform) || "android-ios".equals(nrcVar.platform) || "ios-android".equals(nrcVar.platform)) {
                        a.t();
                        if (!i21.a()) {
                        }
                    }
                    if (!"android-all".equals(nrcVar.platform)) {
                    }
                }
                return nrcVar.text;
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
        xj6 xj6Var = (xj6) this.v1.f(j);
        if (xj6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) xj6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        nlb P0 = P0(j);
        if (P0 != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                qnb qnbVar = P0.participants.participants.get(i);
                yeb.a(qnbVar, j2, str2);
                if (qnbVar.user_id == j2) {
                    if (qnbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant;
                        if (channelParticipant2 != null) {
                            channelParticipant2.rank = str2;
                        }
                    } else {
                        qnbVar.rank = str2;
                    }
                }
            }
        }
        jq7.f(this.currentAccount).k(2, 0);
        jq7.f(this.currentAccount).k(jq7.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        hg7 c0 = hg7.c0(this.currentAccount);
        c0.a.b(new he7(c0, -j, j2, str2, (byte) 0));
    }

    public final void J(krb krbVar, r2c r2cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (pth.B(krbVar.id)) {
            return;
        }
        long j2 = krbVar.id;
        xj6 xj6Var = this.Z0;
        if (xj6Var.h(j2) < 0) {
            wae waeVar = new wae();
            if (r2cVar == null) {
                r2cVar = n1(krbVar.id);
            }
            waeVar.peer = r2cVar;
            waeVar.limit = 1;
            xj6Var.k(krbVar.id, Boolean.TRUE);
            if (i21.a) {
                qm8.r(krbVar.id, new StringBuilder("checkLastDialogMessage for "));
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(waeVar.peer.getObjectSize() + 60);
                } catch (Exception e) {
                    nativeByteBuffer = null;
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(14);
                    nativeByteBuffer.writeInt64(krbVar.id);
                    nativeByteBuffer.writeInt32(krbVar.top_message);
                    nativeByteBuffer.writeInt32(krbVar.read_inbox_max_id);
                    nativeByteBuffer.writeInt32(krbVar.read_outbox_max_id);
                    nativeByteBuffer.writeInt32(krbVar.unread_count);
                    nativeByteBuffer.writeInt32(krbVar.last_message_date);
                    nativeByteBuffer.writeInt32(krbVar.pts);
                    nativeByteBuffer.writeInt32(krbVar.flags);
                    tm6.c(nativeByteBuffer, krbVar.pinned);
                    nativeByteBuffer.writeInt32(krbVar.pinnedNum);
                    nativeByteBuffer.writeInt32(krbVar.unread_mentions_count);
                    tm6.c(nativeByteBuffer, krbVar.unread_mark);
                    nativeByteBuffer.writeInt32(krbVar.folder_id);
                    waeVar.peer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    xc4.g(exc, true);
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(waeVar, new r97((Object) this, (Object) krbVar, j, (byte) 13));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(waeVar, new r97((Object) this, (Object) krbVar, j, (byte) 13));
        }
    }

    public final int J0() {
        boolean p = getUserConfig().p();
        us usVar = this.r4;
        return (p ? usVar.z1 : usVar.y1).f();
    }

    public final ht9 J1() {
        ht9 ht9Var = this.k0;
        if (ht9Var != null) {
            return ht9Var;
        }
        synchronized (D5[this.currentAccount]) {
            ht9 ht9Var2 = this.k0;
            if (ht9Var2 != null) {
                return ht9Var2;
            }
            ht9 ht9Var3 = new ht9(this.currentAccount);
            this.k0 = ht9Var3;
            return ht9Var3;
        }
    }

    public final boolean J3() {
        return getUserConfig().p() || this.r4.v0.f;
    }

    public final void J4(dsb dsbVar, Object obj) {
        if (obj != null) {
            byte b = 0;
            if (n57.F3(dsbVar, false)) {
                pee peeVar = new pee();
                izb izbVar = new izb(b);
                peeVar.id = izbVar;
                izbVar.id = dsbVar.id;
                izbVar.access_hash = dsbVar.access_hash;
                byte[] bArr = dsbVar.file_reference;
                izbVar.file_reference = bArr;
                if (bArr == null) {
                    izbVar.file_reference = new byte[0];
                }
                peeVar.unsave = false;
                getConnectionsManager().sendRequest(peeVar, new y95(this, obj, peeVar, (byte) 22));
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
        xj6 xj6Var = this.Y4;
        if (xj6Var == null) {
            return;
        }
        xod xodVar = (xod) xj6Var.f(j);
        long j3 = 0;
        if (xodVar == null) {
            if (j == 0) {
                return;
            }
            xj6 xj6Var2 = this.Y4;
            xod xodVar2 = new xod();
            xj6Var2.k(j, xodVar2);
            xodVar = xodVar2;
        }
        Collections.sort(xodVar.tags, new ia6(this, (byte) 25));
        int i3 = 0;
        long j4 = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 1;
            if (i4 >= xodVar.tags.size()) {
                xodVar.hash = j4;
                M4(j, xodVar);
                getNotificationCenter().k(jq7.n3, Long.valueOf(j));
                return;
            }
            atc atcVar = xodVar.tags.get(i4);
            if (atcVar.count <= 0) {
                j2 = j3;
                i = i4;
            } else {
                zpc zpcVar = atcVar.reaction;
                j2 = j3;
                if (zpcVar instanceof eqc) {
                    String substring = Utilities.a(((eqc) zpcVar).emoticon).substring(i3, 16);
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
                            j4 = ut6.s(j4, j5);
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
                    if (zpcVar instanceof dqc) {
                        j4 = ut6.s(j4, ((dqc) zpcVar).document_id);
                    }
                }
                if (j == j2 && (atcVar.flags & 1) != 0 && (str = atcVar.title) != null) {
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
                    j4 = ut6.s(j4, j6);
                }
                j4 = ut6.s(j4, atcVar.count);
            }
            i4 = i + 1;
            j3 = j2;
            i3 = 0;
        }
    }

    public final void K(boolean z) {
        vz0 vz0Var;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((vz0Var = this.K3) == null || vz0Var.k() || z)) {
                this.Z4 = true;
                b7e b7eVar = new b7e();
                vz0 vz0Var2 = this.K3;
                b7eVar.hash = vz0Var2 != null ? vz0Var2.c : 0;
                if (vz0Var2 != null && vz0Var2.k()) {
                    b7eVar.hash = 0;
                }
                getConnectionsManager().sendRequest(b7eVar, new w77(this, (byte) 22));
            }
            if (this.a5) {
                return;
            }
            vz0 vz0Var3 = this.L3;
            if (vz0Var3 == null || vz0Var3.k() || z) {
                this.a5 = true;
                c7e c7eVar = new c7e();
                vz0 vz0Var4 = this.L3;
                c7eVar.hash = vz0Var4 != null ? vz0Var4.c : 0;
                if (vz0Var4 != null && vz0Var4.k()) {
                    c7eVar.hash = 0;
                }
                getConnectionsManager().sendRequest(c7eVar, new w77(this, (byte) 23));
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final ld7 K1() {
        ld7 ld7Var = this.r5;
        if (ld7Var != null) {
            return ld7Var;
        }
        ld7 ld7Var2 = new ld7(this.currentAccount);
        this.r5 = ld7Var2;
        return ld7Var2;
    }

    public final boolean K2(long j, boolean z) {
        krb krbVar = this.v2;
        if (krbVar == null || krbVar.id != j) {
            return false;
        }
        return !z || this.w2;
    }

    public final void K3(xc7 xc7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == xc7Var) {
                m5(null);
                getNotificationCenter().k(jq7.r, Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K4(long j, kmc kmcVar) {
        if (kmcVar == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (kmcVar.business_bot_id != 0) {
            edit.putLong(tm6.o(j, "dialog_botid"), kmcVar.business_bot_id);
            edit.putString("dialog_boturl" + j, kmcVar.business_bot_manage_url);
            edit.putInt("dialog_botflags" + j, (kmcVar.business_bot_paused ? 1 : 0) + (kmcVar.business_bot_can_reply ? 2 : 0));
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(tm6.o(j, "dialog_bar_paying_"), kmcVar.charge_paid_message_stars);
        Object[] objArr = kmcVar.spam && j > 0 && !v2(j);
        boolean i4 = i4(edit, j, kmcVar.spam);
        int i = jq7.S0;
        int i2 = jq7.r;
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
        boolean z = kmcVar.flags == 0;
        if (i21.a) {
            StringBuilder o = qm8.o(j, "peer settings loaded for ", " add = ");
            o.append(kmcVar.add_contact);
            o.append(" block = ");
            o.append(kmcVar.block_contact);
            o.append(" spam = ");
            o.append(kmcVar.report_spam);
            o.append(" share = ");
            o.append(kmcVar.share_contact);
            o.append(" geo = ");
            o.append(kmcVar.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(kmcVar.geo_distance);
            o.append(" invite = ");
            o.append(kmcVar.invite_members);
            xc4.b(o.toString());
        }
        edit.putInt(tm6.o(j, "dialog_bar_vis3"), z ? 1 : 2);
        edit.putBoolean("dialog_bar_share" + j, kmcVar.share_contact);
        edit.putBoolean("dialog_bar_report" + j, kmcVar.report_spam);
        edit.putBoolean("dialog_bar_add" + j, kmcVar.add_contact);
        edit.putBoolean("dialog_bar_block" + j, kmcVar.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, kmcVar.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, kmcVar.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, kmcVar.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, kmcVar.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, kmcVar.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, kmcVar.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, kmcVar.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((kmcVar.flags & 64) != 0) {
                edit.putInt(tm6.o(j, "dialog_bar_distance"), kmcVar.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            kmcVar.business_bot_id = 1271266957L;
            kmcVar.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, kmcVar);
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
            this.t2 = getConnectionsManager().sendRequest(new jwd((byte) 27), new wi((Object) this, i, (Object) string, (Object) string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                pm.h3(new vb7(this, (byte) 15));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(final long j, final int i, long j2, hyb hybVar) {
        int i2;
        int i3;
        hyb hybVar2;
        NativeByteBuffer nativeByteBuffer;
        final long j3 = j2;
        if (lja.n(this.currentAccount).a || ((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue()) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        Object[] objArr = 0;
        byte b = 2;
        byte b2 = 1;
        if (i != 1) {
            int i4 = longSparseIntArray.get(j);
            if (i4 == 0) {
                i4 = getMessagesStorage().Q(j);
                if (i4 != 0) {
                    this.U0.put(j, i4);
                } else if (i == 2 || i == 3) {
                    pm.h3(new u77(this, j, objArr == true ? 1 : 0));
                    return;
                }
            }
            if (i4 == 0) {
                pm.h3(new u77(this, j, b2));
                return;
            } else {
                i2 = 100;
                i3 = i4;
            }
        } else if (longSparseIntArray.get(j) != 0) {
            pm.h3(new u77(this, j, (byte) 5));
            return;
        } else {
            i3 = 1;
            i2 = 1;
        }
        if (hybVar == null) {
            jlb O0 = O0(Long.valueOf(j));
            if (O0 == null && (O0 = getMessagesStorage().S(j)) != null) {
                f4(true, O0);
            }
            hybVar2 = k1(O0);
        } else {
            hybVar2 = hybVar;
        }
        if (hybVar2.access_hash == 0) {
            if (j3 != 0) {
                getMessagesStorage().w1(j3);
            }
            pm.h3(new u77(this, j, b));
            return;
        }
        if (j3 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(hybVar2.getObjectSize() + 16);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(25);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                hybVar2.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                xc4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                this.V0.k(j, Boolean.TRUE);
                kne kneVar = new kne();
                kneVar.channel = hybVar2;
                kneVar.filter = new clb();
                kneVar.pts = i3;
                kneVar.limit = i2;
                kneVar.force = i != 3;
                if (i21.a) {
                }
                getConnectionsManager().sendRequest(kneVar, new RequestDelegate() { // from class: v77
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        jlb jlbVar;
                        rd7 rd7Var = rd7.this;
                        long j4 = j;
                        long j5 = j3;
                        if (tLObject == null) {
                            if (bvbVar != null) {
                                pm.h3(new i97(rd7Var, bvbVar, j4, (byte) 0));
                                rd7Var.V0.e(j4);
                                if (j5 != 0) {
                                    rd7Var.getMessagesStorage().w1(j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        vtd vtdVar = (vtd) tLObject;
                        xj6 xj6Var = new xj6();
                        int i5 = 0;
                        for (int i6 = 0; i6 < vtdVar.users.size(); i6++) {
                            w8d w8dVar = vtdVar.users.get(i6);
                            xj6Var.k(w8dVar.id, w8dVar);
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= vtdVar.chats.size()) {
                                jlbVar = null;
                                break;
                            }
                            jlbVar = vtdVar.chats.get(i7);
                            if (jlbVar.id == j4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        jlb jlbVar2 = jlbVar;
                        ArrayList arrayList = new ArrayList();
                        if (!vtdVar.other_updates.isEmpty()) {
                            while (i5 < vtdVar.other_updates.size()) {
                                e2d e2dVar = vtdVar.other_updates.get(i5);
                                if (e2dVar instanceof z4d) {
                                    arrayList.add((z4d) e2dVar);
                                    vtdVar.other_updates.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                        }
                        rd7Var.getMessagesStorage().s1(vtdVar.users, vtdVar.chats, true, true);
                        pm.h3(new tz6(rd7Var, vtdVar, (byte) 13));
                        rd7Var.getMessagesStorage().a.b(new q87(rd7Var, arrayList, j4, vtdVar, jlbVar2, xj6Var, i, j5));
                    }
                });
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        }
        this.V0.k(j, Boolean.TRUE);
        kne kneVar2 = new kne();
        kneVar2.channel = hybVar2;
        kneVar2.filter = new clb();
        kneVar2.pts = i3;
        kneVar2.limit = i2;
        kneVar2.force = i != 3;
        if (i21.a) {
            xc4.b("start getChannelDifference with pts = " + i3 + " channelId = " + j);
        }
        getConnectionsManager().sendRequest(kneVar2, new RequestDelegate() { // from class: v77
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                jlb jlbVar;
                rd7 rd7Var = rd7.this;
                long j4 = j;
                long j5 = j3;
                if (tLObject == null) {
                    if (bvbVar != null) {
                        pm.h3(new i97(rd7Var, bvbVar, j4, (byte) 0));
                        rd7Var.V0.e(j4);
                        if (j5 != 0) {
                            rd7Var.getMessagesStorage().w1(j5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                vtd vtdVar = (vtd) tLObject;
                xj6 xj6Var = new xj6();
                int i5 = 0;
                for (int i6 = 0; i6 < vtdVar.users.size(); i6++) {
                    w8d w8dVar = vtdVar.users.get(i6);
                    xj6Var.k(w8dVar.id, w8dVar);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= vtdVar.chats.size()) {
                        jlbVar = null;
                        break;
                    }
                    jlbVar = vtdVar.chats.get(i7);
                    if (jlbVar.id == j4) {
                        break;
                    } else {
                        i7++;
                    }
                }
                jlb jlbVar2 = jlbVar;
                ArrayList arrayList = new ArrayList();
                if (!vtdVar.other_updates.isEmpty()) {
                    while (i5 < vtdVar.other_updates.size()) {
                        e2d e2dVar = vtdVar.other_updates.get(i5);
                        if (e2dVar instanceof z4d) {
                            arrayList.add((z4d) e2dVar);
                            vtdVar.other_updates.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                }
                rd7Var.getMessagesStorage().s1(vtdVar.users, vtdVar.chats, true, true);
                pm.h3(new tz6(rd7Var, vtdVar, (byte) 13));
                rd7Var.getMessagesStorage().a.b(new q87(rd7Var, arrayList, j4, vtdVar, jlbVar2, xj6Var, i, j5));
            }
        });
    }

    public final xod L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            xj6 xj6Var = this.Y4;
            if (xj6Var == null) {
                return null;
            }
            return (xod) xj6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new u77(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        return bool != null && bool.booleanValue() == z;
    }

    public final void L3(e eVar, w8d w8dVar, String str, int i, o11 o11Var, boolean z, boolean z2) {
        if (w8dVar == null) {
            return;
        }
        boolean[] zArr = {false};
        if (o11Var != null) {
            o11Var.b = new tm1(zArr, (byte) 5);
            o11Var.d();
        }
        igb[] igbVarArr = {r1};
        p97 p97Var = new p97(this, eVar, o11Var, zArr, w8dVar, str, z, z2, igbVarArr);
        ut6 mediaDataController = getMediaDataController();
        long j = w8dVar.id;
        igb igbVar = (igb) mediaDataController.B1.get(j + "_" + j);
        if (w8dVar.bot_has_main_app) {
            p97Var.run();
        } else {
            if (igbVar != null) {
                p97Var.run();
                return;
            }
            ut6 mediaDataController2 = getMediaDataController();
            long j2 = w8dVar.id;
            mediaDataController2.K0(j2, j2, false, i, new q97(this, zArr, igbVarArr, w8dVar, i, p97Var));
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
            String str2 = arrayList.get(i) instanceof k7c ? ((k7c) arrayList.get(i)).value : null;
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
                    case jq7.S /* 30 */:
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

    public final boolean L5(long j, a69 a69Var, boolean z) {
        if (this.Y4 == null) {
            return false;
        }
        int i = 0;
        boolean z2 = false;
        while (i < 2) {
            long j2 = i == 0 ? 0L : j;
            if (i != 1 || j2 != 0) {
                xod xodVar = (xod) this.Y4.f(j2);
                if (xodVar == null) {
                    if (j2 != 0) {
                        xj6 xj6Var = this.Y4;
                        xodVar = new xod();
                        xj6Var.k(j2, xodVar);
                    }
                }
                int i2 = 0;
                boolean z3 = false;
                while (i2 < xodVar.tags.size()) {
                    atc atcVar = xodVar.tags.get(i2);
                    if (a69Var.f(atcVar.reaction)) {
                        int i3 = atcVar.count;
                        int max = Math.max(0, (z ? 1 : -1) + i3);
                        atcVar.count = max;
                        if (max <= 0) {
                            xodVar.tags.remove(i2);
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
                    atc atcVar2 = new atc();
                    atcVar2.reaction = a69Var.g();
                    atcVar2.count = 1;
                    xodVar.tags.add(atcVar2);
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

    public final void M0(jlb jlbVar, w8d w8dVar, xjf xjfVar) {
        if (jlbVar == null) {
            xjfVar.a(null);
            return;
        }
        a3e a3eVar = new a3e();
        a3eVar.channel = j1(jlbVar.id);
        a3eVar.participant = q1(w8dVar);
        getConnectionsManager().sendRequest(a3eVar, new nh1(xjfVar, (byte) 1));
    }

    public final void M1() {
        L1(0L, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (i21.a() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M2(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                nrc nrcVar = (nrc) arrayList.get(i);
                Set set = this.Q3;
                if (set == null || !set.contains(nrcVar.reason)) {
                    if (!"all".equals(nrcVar.platform)) {
                        if ("android".equals(nrcVar.platform) || "android-ios".equals(nrcVar.platform) || "ios-android".equals(nrcVar.platform)) {
                            a.t();
                        }
                        if (!"android-all".equals(nrcVar.platform)) {
                            continue;
                        }
                    }
                    if ("sensitive".equals(nrcVar.reason)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M3(String str, final e eVar, final int i, final o11 o11Var) {
        jlb jlbVar;
        w8d w8dVar;
        if (str == null || eVar == null) {
            return;
        }
        TLObject g2 = g2(str);
        if (g2 instanceof w8d) {
            w8dVar = (w8d) g2;
            if (!w8dVar.min) {
                jlbVar = null;
            }
            w8dVar = null;
            jlbVar = null;
        } else {
            if (g2 instanceof jlb) {
                jlb jlbVar2 = (jlb) g2;
                if (!jlbVar2.min) {
                    jlbVar = jlbVar2;
                    w8dVar = null;
                }
            }
            w8dVar = null;
            jlbVar = null;
        }
        if (w8dVar != null) {
            N3(w8dVar, null, eVar, i);
            return;
        }
        if (jlbVar != null) {
            N3(null, jlbVar, eVar, 1);
            return;
        }
        if (eVar.getParentActivity() != null) {
            final bf[] bfVarArr = {new bf(3, null, eVar.getParentActivity())};
            final boolean[] zArr = {false};
            getMessagesController().e2().Q(str, null, new xjf() { // from class: aa7
                @Override // xjf
                public final void a(Object obj) {
                    Long l = (Long) obj;
                    o11 o11Var2 = o11Var;
                    bf[] bfVarArr2 = bfVarArr;
                    try {
                        if (o11Var2 != null) {
                            o11Var2.b();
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
                        rd7 rd7Var = rd7.this;
                        if (longValue < 0) {
                            rd7Var.N3(null, rd7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                            return;
                        } else {
                            rd7Var.N3(rd7Var.b2(l), null, eVar2, i);
                            return;
                        }
                    }
                    if (eVar2.getParentActivity() != null) {
                        try {
                            if (eVar2 instanceof ku1) {
                                ((ku1) eVar2).gc();
                            }
                            d41.b0(eVar2).t(md6.M0(2131747670, null), null).j();
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                }
            });
            if (o11Var == null) {
                pm.i3(new yh6(bfVarArr, zArr, eVar, (byte) 27), 500L);
            } else {
                o11Var.b = new tm1(zArr, (byte) 6);
                o11Var.d();
            }
        }
    }

    public final void M4(long j, xod xodVar) {
        getMessagesStorage().a.b(new vd6((Object) this, j, (Object) xodVar, (byte) 8));
    }

    public final void M5() {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long j3;
        xj6 xj6Var;
        int i4;
        long currentTimeMillis = System.currentTimeMillis();
        byte b = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i5 = 0;
        while (true) {
            i = 1;
            if (i5 >= size) {
                break;
            }
            jd7 jd7Var = (jd7) arrayList2.get(i5);
            if (jd7Var.f <= elapsedRealtime) {
                P(jd7Var);
                arrayList2.remove(i5);
                this.O1.l(jd7Var.a);
                i5--;
                size--;
            }
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            jd7 jd7Var2 = (jd7) arrayList.get(i6);
            if (jd7Var2.f <= elapsedRealtime) {
                P(jd7Var2);
                arrayList.remove(i6);
                this.Q1.remove(jd7Var2.a + "_" + jd7Var2.b);
                i6 += -1;
                size2 += -1;
            }
            i6++;
        }
        lja n = lja.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            nja njaVar = n.R;
            if (!njaVar.b || !njaVar.c.isEmpty()) {
                njaVar.l();
            }
            if (n.x) {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                kfd kfdVar = n.c;
                if (n.r() && n.e() && (i4 = kfdVar.next_check) != 0 && (kfdVar.flags & 256) != 0 && currentTime >= i4 && n.r != i4) {
                    n.r = i4;
                    n.D();
                    n.d("daily", true);
                }
            } else {
                n.x = true;
                pm.h3(new hja(b));
                n.v("launch: " + w4.q(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + lja.g(n.c));
                if (n.r()) {
                    n.d("launch", n.a || n.p());
                } else {
                    kfd kfdVar2 = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (kfdVar2 != null && (kfdVar2.required || kfdVar2.restricted || kfdVar2.limited))) {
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
                    nzd nzdVar = new nzd();
                    nzdVar.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(nzdVar, new w77(this, (byte) 12));
                }
            } else if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                this.J2 = (byte) 1;
                if (this.I2 != 0) {
                    getConnectionsManager().cancelRequest(this.I2, true);
                }
                nzd nzdVar2 = new nzd();
                nzdVar2.offline = false;
                this.I2 = getConnectionsManager().sendRequest(nzdVar2, new w77(this, (byte) 11));
            }
            if (this.S0.m() != 0) {
                for (int i7 = 0; i7 < this.S0.m(); i7++) {
                    long j6 = this.S0.j(i7);
                    if (Math.abs(currentTimeMillis - this.T0.valueAt(i7)) >= 1500) {
                        if (i21.a) {
                            xc4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        U3(0, j6);
                    }
                }
            }
            for (int i8 = 0; i8 < 3; i8++) {
                if (a2(i8) != 0 && Math.abs(currentTimeMillis - a2(i8)) >= 1500) {
                    if (i21.a) {
                        xc4.b(i8 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                    }
                    e4(i8, 0);
                }
            }
        }
        int currentTime2 = getConnectionsManager().getCurrentTime();
        if (Math.abs(System.currentTimeMillis() - this.I0) >= 5000) {
            this.I0 = System.currentTimeMillis();
            if (this.F0.m() != 0) {
                int i9 = 0;
                while (true) {
                    int m = this.F0.m();
                    xj6Var = this.F0;
                    if (i9 >= m) {
                        break;
                    }
                    long j7 = xj6Var.j(i9);
                    gbe gbeVar = new gbe();
                    gbeVar.id = new ArrayList<>();
                    gbeVar.peer = n1(j7);
                    gbeVar.id = (ArrayList) this.F0.n(i9);
                    gbeVar.increment = i9 == 0;
                    getConnectionsManager().sendRequest(gbeVar, new r97((Object) this, j7, (Object) gbeVar, (byte) 6));
                    i9++;
                    currentTime2 = currentTime2;
                    j4 = j4;
                }
                j = j4;
                i2 = currentTime2;
                xj6Var.b();
            } else {
                j = 1000;
                i2 = currentTime2;
            }
            if (this.H0 > 0) {
                pm.h3(new s87(this, i2, b2));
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
                int i10 = 0;
                while (i10 < size3) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    this.f0.remove((Long) obj);
                }
                pm.h3(new i87(this, (byte) 21));
            }
        }
        if (this.v0.size() != 0) {
            int i11 = 0;
            while (i11 < this.v0.size()) {
                long keyAt = this.v0.keyAt(i11);
                if (this.v0.valueAt(i11) < System.currentTimeMillis() / j) {
                    this.v0.delete(keyAt);
                    i11--;
                    if (this.w0.h(keyAt) >= 0) {
                        K0(keyAt);
                    }
                }
                i11++;
            }
        }
        if (this.x0.size() != 0) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime() / j;
            int i12 = 0;
            while (i12 < this.x0.size()) {
                long keyAt2 = this.x0.keyAt(i12);
                if (this.x0.valueAt(i12) < elapsedRealtime2) {
                    int h = this.w0.h(keyAt2);
                    LongSparseIntArray longSparseIntArray = this.x0;
                    if (h >= 0) {
                        j3 = j5;
                        longSparseIntArray.put(keyAt2, (int) (elapsedRealtime2 + 300));
                    } else {
                        j3 = j5;
                        longSparseIntArray.delete(keyAt2);
                        i12--;
                    }
                    jbe jbeVar = new jbe();
                    jbeVar.peer = n1(-keyAt2);
                    getConnectionsManager().sendRequest(jbeVar, new z77(this, keyAt2, (byte) 8));
                } else {
                    j3 = j5;
                }
                i12++;
                j5 = j3;
            }
        }
        long j8 = j5;
        if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
            j2 = currentTimeMillis;
            i3 = 1;
        } else {
            ArrayList arrayList4 = new ArrayList(this.b0.keySet());
            int i13 = 0;
            int i14 = 0;
            while (i13 < arrayList4.size()) {
                Long l = (Long) arrayList4.get(i13);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                if (concurrentHashMap != null) {
                    ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                    int i15 = b;
                    while (i15 < arrayList5.size()) {
                        Integer num = (Integer) arrayList5.get(i15);
                        ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                        if (arrayList6 != null) {
                            int i16 = b;
                            while (i16 < arrayList6.size()) {
                                id7 id7Var = (id7) arrayList6.get(i16);
                                long j9 = currentTimeMillis;
                                int i17 = i;
                                if (id7Var.a + (id7Var.c instanceof suc ? 30000 : 5900) < j9) {
                                    arrayList6.remove(id7Var);
                                    i16--;
                                    i14 = i17;
                                }
                                i16++;
                                currentTimeMillis = j9;
                                i = i17;
                            }
                        }
                        long j10 = currentTimeMillis;
                        int i18 = i;
                        if (arrayList6 == null || arrayList6.isEmpty()) {
                            concurrentHashMap.remove(num);
                            arrayList5.remove(i15);
                            i15--;
                        }
                        i15++;
                        currentTimeMillis = j10;
                        i = i18;
                        b = 0;
                    }
                }
                long j11 = currentTimeMillis;
                int i19 = i;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.b0.remove(l);
                    arrayList4.remove(i13);
                    i13--;
                }
                i13++;
                currentTimeMillis = j11;
                i = i19;
                b = 0;
            }
            j2 = currentTimeMillis;
            i3 = i;
            G5();
            if (i14 != 0) {
                pm.h3(new i87(this, (byte) 22));
            }
        }
        if (eve.o == i3 && Math.abs(j2 - y5) >= 60) {
            pm.h3(this.F2);
            y5 = j2;
        }
        if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
            pm.h3(this.G2);
            z5 = j2;
        }
        if (this.i2 != j8 && getUserConfig().o() && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
            this.i2 = SystemClock.elapsedRealtime();
            PushListenerController.sendRegistrationToServer(yda.e, yda.f);
        }
        getLocationController().t();
        L(false);
        if (this.D2 > getConnectionsManager().getCurrentTime() || this.C2 || !getUserConfig().o()) {
            return;
        }
        this.C2 = true;
        getConnectionsManager().sendRequest(new jwd((byte) 29), new w77(this, (byte) 2));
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
        getMessagesStorage().a.b(new Runnable() { // from class: b87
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
                rd7 rd7Var;
                int i;
                final long j3;
                long j4;
                int i2;
                final rd7 rd7Var2;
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
                rd7 rd7Var3 = rd7.this;
                String str5 = str3;
                final long j7 = j;
                String str6 = str4;
                try {
                    if (j6 == 0) {
                        try {
                            SQLiteDatabase sQLiteDatabase = rd7Var3.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            rd7Var = rd7Var3;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id, state FROM " + str5 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7, new Object[0]);
                            i = 0;
                        } catch (SQLiteException e) {
                            e = e;
                            rd7Var = rd7Var3;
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
                        rd7Var = rd7Var3;
                        SQLiteDatabase sQLiteDatabase2 = rd7Var.getMessagesStorage().b;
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
                            SQLiteDatabase sQLiteDatabase3 = rd7Var.getMessagesStorage().b;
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
                        SQLiteDatabase sQLiteDatabase4 = rd7Var.getMessagesStorage().b;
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
                        rd7Var2 = rd7Var;
                        if (i722 != 0) {
                            i2 = i822;
                            z97 z97Var = new z97(rd7Var2, j3, j5, i2, arrayList, (byte) 1);
                            arrayList = arrayList;
                            j4 = j5;
                            pm.h3(z97Var);
                        }
                    } else if (j6 == 0) {
                        lbe lbeVar = new lbe();
                        ezb ezbVar = new ezb();
                        rd7Var2 = rd7Var;
                        ezbVar.peer = rd7Var2.n1(j7);
                        lbeVar.peers.add(ezbVar);
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rd7Var2.currentAccount);
                        final byte b = 3;
                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: y97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                switch (b) {
                                    case 0:
                                        if (tLObject != null) {
                                            dod dodVar = (dod) tLObject;
                                            pm.h3(new z97(rd7Var2, j7, dodVar.dialogs.size() != 0 ? dodVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            pm.h3(new n87(rd7Var2, j7, j6, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            gnd gndVar = (gnd) tLObject;
                                            pm.h3(new z97(rd7Var2, j7, j6, gndVar.topics.size() != 0 ? gndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            dod dodVar2 = (dod) tLObject;
                                            pm.h3(new z97(rd7Var2, j7, dodVar2.dialogs.size() != 0 ? dodVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            qod qodVar = (qod) tLObject;
                                            pm.h3(new z97(rd7Var2, j7, j6, qodVar.dialogs.size() != 0 ? qodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            gnd gndVar2 = (gnd) tLObject;
                                            pm.h3(new z97(rd7Var2, j7, j6, gndVar2.topics.size() != 0 ? gndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        arrayList = arrayList;
                        j5 = j7;
                        j3 = j6;
                        connectionsManager.sendRequest(lbeVar, requestDelegate);
                    } else {
                        rd7Var2 = rd7Var;
                        if (rd7Var2.F2(j7)) {
                            zbe zbeVar = new zbe();
                            zbeVar.ids.add(rd7Var2.n1(j6));
                            zbeVar.parent_peer = rd7Var2.n1(j7);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(rd7Var2.currentAccount);
                            final byte b2 = 4;
                            RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: y97
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, bvb bvbVar) {
                                    switch (b2) {
                                        case 0:
                                            if (tLObject != null) {
                                                dod dodVar = (dod) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, dodVar.dialogs.size() != 0 ? dodVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                pm.h3(new n87(rd7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                gnd gndVar = (gnd) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, j6, gndVar.topics.size() != 0 ? gndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                dod dodVar2 = (dod) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, dodVar2.dialogs.size() != 0 ? dodVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                qod qodVar = (qod) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, j6, qodVar.dialogs.size() != 0 ? qodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                gnd gndVar2 = (gnd) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, j6, gndVar2.topics.size() != 0 ? gndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager2.sendRequest(zbeVar, requestDelegate2);
                        } else {
                            tae taeVar = new tae();
                            taeVar.topics.add(Integer.valueOf((int) j6));
                            taeVar.peer = rd7Var2.getMessagesController().n1(j7);
                            ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(rd7Var2.currentAccount);
                            final byte b3 = 5;
                            RequestDelegate requestDelegate3 = new RequestDelegate() { // from class: y97
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, bvb bvbVar) {
                                    switch (b3) {
                                        case 0:
                                            if (tLObject != null) {
                                                dod dodVar = (dod) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, dodVar.dialogs.size() != 0 ? dodVar.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                pm.h3(new n87(rd7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                gnd gndVar = (gnd) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, j6, gndVar.topics.size() != 0 ? gndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                dod dodVar2 = (dod) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, dodVar2.dialogs.size() != 0 ? dodVar2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                qod qodVar = (qod) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, j6, qodVar.dialogs.size() != 0 ? qodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                gnd gndVar2 = (gnd) tLObject;
                                                pm.h3(new z97(rd7Var2, j7, j6, gndVar2.topics.size() != 0 ? gndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager3.sendRequest(taeVar, requestDelegate3);
                        }
                    }
                    j4 = j5;
                    i2 = i822;
                } else {
                    j3 = j6;
                    j4 = j7;
                    i2 = i822;
                    rd7Var2 = rd7Var;
                }
                if (z2) {
                    if (i922 == 0) {
                        if (i722 != 0) {
                            pm.h3(new z97(rd7Var2, j3, j4, i2, arrayList, (byte) 0));
                            return;
                        }
                        return;
                    }
                    if (j6 == 0) {
                        lbe lbeVar2 = new lbe();
                        ezb ezbVar2 = new ezb();
                        ezbVar2.peer = rd7Var2.n1(j4);
                        lbeVar2.peers.add(ezbVar2);
                        final byte b4 = 0;
                        final rd7 rd7Var4 = rd7Var2;
                        final long j8 = j4;
                        ConnectionsManager.getInstance(rd7Var2.currentAccount).sendRequest(lbeVar2, new RequestDelegate() { // from class: y97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            dod dodVar = (dod) tLObject;
                                            pm.h3(new z97(rd7Var4, j8, dodVar.dialogs.size() != 0 ? dodVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            pm.h3(new n87(rd7Var4, j8, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            gnd gndVar = (gnd) tLObject;
                                            pm.h3(new z97(rd7Var4, j8, j3, gndVar.topics.size() != 0 ? gndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            dod dodVar2 = (dod) tLObject;
                                            pm.h3(new z97(rd7Var4, j8, dodVar2.dialogs.size() != 0 ? dodVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            qod qodVar = (qod) tLObject;
                                            pm.h3(new z97(rd7Var4, j8, j3, qodVar.dialogs.size() != 0 ? qodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            gnd gndVar2 = (gnd) tLObject;
                                            pm.h3(new z97(rd7Var4, j8, j3, gndVar2.topics.size() != 0 ? gndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final long j9 = j4;
                    if (rd7Var2.F2(j9)) {
                        zbe zbeVar2 = new zbe();
                        zbeVar2.ids.add(rd7Var2.n1(j3));
                        zbeVar2.parent_peer = rd7Var2.n1(j9);
                        final rd7 rd7Var5 = rd7Var2;
                        final byte b5 = 1;
                        ConnectionsManager.getInstance(rd7Var2.currentAccount).sendRequest(zbeVar2, new RequestDelegate() { // from class: y97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                switch (b5) {
                                    case 0:
                                        if (tLObject != null) {
                                            dod dodVar = (dod) tLObject;
                                            pm.h3(new z97(rd7Var5, j9, dodVar.dialogs.size() != 0 ? dodVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            pm.h3(new n87(rd7Var5, j9, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            gnd gndVar = (gnd) tLObject;
                                            pm.h3(new z97(rd7Var5, j9, j3, gndVar.topics.size() != 0 ? gndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            dod dodVar2 = (dod) tLObject;
                                            pm.h3(new z97(rd7Var5, j9, dodVar2.dialogs.size() != 0 ? dodVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            qod qodVar = (qod) tLObject;
                                            pm.h3(new z97(rd7Var5, j9, j3, qodVar.dialogs.size() != 0 ? qodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            gnd gndVar2 = (gnd) tLObject;
                                            pm.h3(new z97(rd7Var5, j9, j3, gndVar2.topics.size() != 0 ? gndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    tae taeVar2 = new tae();
                    taeVar2.topics.add(Integer.valueOf((int) j3));
                    taeVar2.peer = rd7Var2.getMessagesController().n1(j9);
                    final rd7 rd7Var6 = rd7Var2;
                    final byte b6 = 2;
                    ConnectionsManager.getInstance(rd7Var2.currentAccount).sendRequest(taeVar2, new RequestDelegate() { // from class: y97
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, bvb bvbVar) {
                            switch (b6) {
                                case 0:
                                    if (tLObject != null) {
                                        dod dodVar = (dod) tLObject;
                                        pm.h3(new z97(rd7Var6, j9, dodVar.dialogs.size() != 0 ? dodVar.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 6));
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tLObject != null) {
                                        pm.h3(new n87(rd7Var6, j9, j3, arrayList));
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (tLObject != null) {
                                        gnd gndVar = (gnd) tLObject;
                                        pm.h3(new z97(rd7Var6, j9, j3, gndVar.topics.size() != 0 ? gndVar.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (tLObject != null) {
                                        dod dodVar2 = (dod) tLObject;
                                        pm.h3(new z97(rd7Var6, j9, dodVar2.dialogs.size() != 0 ? dodVar2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 5));
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (tLObject != null) {
                                        qod qodVar = (qod) tLObject;
                                        pm.h3(new z97(rd7Var6, j9, j3, qodVar.dialogs.size() != 0 ? qodVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 3));
                                        break;
                                    }
                                    break;
                                default:
                                    if (tLObject != null) {
                                        gnd gndVar2 = (gnd) tLObject;
                                        pm.h3(new z97(rd7Var6, j9, j3, gndVar2.topics.size() != 0 ? gndVar2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 2));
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
    public final sc7 N0(long j) {
        sc7 sc7Var;
        v2e v2eVar;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            sc7Var = (sc7) this.W4.get(Long.valueOf(j));
            if (sc7Var == null || sc7Var.a == p) {
                return sc7Var;
            }
        } else {
            sc7Var = null;
        }
        if (j > 0) {
            n1e n1eVar = new n1e();
            n1eVar.bot = s1(j);
            v2eVar = n1eVar;
        } else {
            v2e v2eVar2 = new v2e();
            if (j != 0) {
                v2eVar2.channel = j1(-j);
            }
            v2eVar = v2eVar2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(v2eVar, new zq6(this, p, j, (byte) 1));
        return sc7Var;
    }

    public final String N1(zpc zpcVar) {
        xod xodVar;
        boolean z;
        xj6 xj6Var = this.Y4;
        if (xj6Var == null || (xodVar = (xod) xj6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < xodVar.tags.size(); i++) {
            zpc zpcVar2 = xodVar.tags.get(i).reaction;
            Paint paint = b69.T;
            if (zpcVar instanceof eqc) {
                if (zpcVar2 instanceof eqc) {
                    z = TextUtils.equals(((eqc) zpcVar).emoticon, ((eqc) zpcVar2).emoticon);
                }
                z = false;
            } else {
                if ((zpcVar instanceof dqc) && (zpcVar2 instanceof dqc) && ((dqc) zpcVar).document_id == ((dqc) zpcVar2).document_id) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                return xodVar.tags.get(i).title;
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
    public final void N3(w8d w8dVar, jlb jlbVar, e eVar, int i) {
        String I1;
        boolean z;
        if ((w8dVar == null && jlbVar == null) || eVar == null) {
            return;
        }
        boolean z2 = false;
        if (jlbVar != null) {
            I1 = I1(jlbVar.restriction_reason);
        } else {
            I1 = I1(w8dVar.restriction_reason);
            if (i != 3 && w8dVar.bot) {
                if (LaunchActivity.R().getLastStoryViewer() == null) {
                    i = 1;
                    z = true;
                } else {
                    z = false;
                    i = 1;
                }
                e R = LaunchActivity.R();
                boolean z3 = !(R instanceof dk3) || (R instanceof dl6);
                if (I1 == null) {
                    k5(I1, eVar);
                    return;
                }
                Bundle bundle = new Bundle();
                if (jlbVar != null) {
                    bundle.putLong("chat_id", jlbVar.id);
                } else {
                    bundle.putLong("user_id", w8dVar.id);
                }
                if (i == 0) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                if (i == 2) {
                    if (!lc2.c0(jlbVar)) {
                        eVar.presentFragment(new ku1(bundle), !z3, true);
                        return;
                    } else {
                        HashSet hashSet = n6f.v1;
                        eVar.presentFragment(n6f.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle), !z3, true);
                        return;
                    }
                }
                if (!lc2.c0(jlbVar)) {
                    ku1 ku1Var = new ku1(bundle);
                    if (z && !z3) {
                        z2 = true;
                    }
                    eVar.presentFragment(ku1Var, z2);
                    return;
                }
                HashSet hashSet2 = n6f.v1;
                e N0 = n6f.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle);
                if (z && !z3) {
                    z2 = true;
                }
                eVar.presentFragment(N0, z2);
                return;
            }
        }
        z = false;
        e R2 = LaunchActivity.R();
        if (R2 instanceof dk3) {
        }
        if (I1 == null) {
        }
    }

    public final void N4(dve dveVar, cve cveVar, boolean z, boolean z2) {
        i1d i1dVar = cveVar != null ? cveVar.r : dveVar.J;
        if (i1dVar != null) {
            gyd gydVar = new gyd();
            d6c d6cVar = new d6c();
            d6cVar.id = i1dVar.id;
            d6cVar.access_hash = i1dVar.access_hash;
            gydVar.theme = d6cVar;
            gydVar.unsave = z2;
            getConnectionsManager().sendRequest(gydVar, new gf1((byte) 2));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (z2) {
            return;
        }
        l2(dveVar, cveVar, z);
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
        wu2 contactsController = getContactsController();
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
        Utilities.e.b(new au2(contactsController, (byte) 4));
        MediaController.x().j();
        is7 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        byte b2 = 2;
        is7.o0.b(new wr7(notificationsController, b2));
        u6a sendMessagesHelper = getSendMessagesHelper();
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
        jx9 secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        df6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        df6.s();
        Utilities.d.b(new ve6(locationController, b2));
        ut6 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new ph6(b3));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        pm.h3(new kt6(mediaDataController, b3));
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
            p65.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            u55 u55Var = cVar.o;
            if (u55Var != null) {
                u55Var.b();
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
            z65 z65Var = cVar.t;
            if (z65Var != null) {
                z65Var.h();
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
        l65 l65Var = l65.y[i4];
        if (l65Var != null) {
            int i5 = l65Var.a;
            if (l65Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(l65Var.e, true);
                l65Var.e = -1;
            }
            l65Var.b();
            pm.r(l65Var.h);
            pm.r(l65Var.i);
            l65Var.g = -1;
            l65Var.f = null;
            l65Var.r();
            l65Var.m = -1L;
            l65Var.j = 0;
            l65Var.l = false;
            l65Var.b = null;
            l65Var.c = 0L;
            l65Var.d = 0L;
            l65Var.k = 0;
            l65Var.v.clear();
            l65.m(i5).edit().clear().apply();
        }
        l65.m(i4).edit().clear().apply();
        o3b o3bVar = this.j0;
        if (o3bVar != null) {
            o3bVar.p();
        }
        sff sffVar = this.l0;
        if (sffVar != null) {
            sffVar.a();
        }
        Utilities.d.b(new gja(lja.n(this.currentAccount), b));
        this.s3 = false;
        dk3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        tm6.l(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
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
        xc7[] xc7VarArr = this.Q;
        xc7VarArr[1] = null;
        xc7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new vb7(this, (byte) 11));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            xj6[] xj6VarArr = this.e0;
            if (i8 >= xj6VarArr.length) {
                break;
            }
            xj6 xj6Var = xj6VarArr[i8];
            if (xj6Var != null) {
                xj6Var.b();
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
        Utilities.d.b(new vb7(this, (byte) 12));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        pm.h3(new vb7(this, (byte) 13));
    }

    public final jlb O0(Long l) {
        return (jlb) this.b.get(l);
    }

    public final ohd O1(long j) {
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
                Object obj = p65.g;
            } else {
                synchronized (p65.g) {
                    ArrayList o = p65.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new p65(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && yda.f.length() == 0) {
                zyd zydVar = new zyd();
                zydVar.other_uids = new ArrayList<>();
                zydVar.token = yda.f;
                zydVar.token_type = yda.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    yhf h = yhf.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        zydVar.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(zydVar, new gf1(b));
            }
            jwd jwdVar = new jwd((byte) 16);
            ConnectionsManager connectionsManager = getConnectionsManager();
            lja n = lja.n(this.currentAccount);
            Utilities.d.b(new pq6((Object) n, n.R.f(), (Object) new tz6(connectionsManager, jwdVar, (byte) 29), (byte) 25));
        } else {
            getConnectionsManager().cleanup(i == 2);
        }
        getUserConfig().b();
        ab4.a(ab4.k.n0(this.currentAccount, 0, 0, false));
        xai.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(jq7.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                fq7 fq7Var = (fq7) arrayList2.get(i5);
                if (fq7Var instanceof iq7) {
                    fq7Var = (fq7) ((iq7) fq7Var).b.get();
                }
                if (fq7Var != null) {
                    arrayList.add(fq7Var);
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
        if (yhf.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    i7 = -1;
                    break;
                } else if (yhf.h(i7).o()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                yhf.w0 = i7;
                yhf.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(jq7.J2, new Object[0]);
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new hf7(messagesStorage, z, b2));
        O();
        wu2 contactsController = getContactsController();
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
                        w8d f = yhf.h(i9).f();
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
    public final void O4(dve dveVar, cve cveVar) {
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
        if (dveVar != null) {
            if (cveVar != 0) {
                File j1 = pm.j1();
                j1.mkdirs();
                Locale locale = Locale.US;
                File file = new File(j1, cveVar.b.k() + "_" + cveVar.a + ".attheme");
                SparseIntArray T0 = eve.T0(null, cveVar.b.d, null);
                SparseIntArray clone = T0.clone();
                cveVar.d(T0, clone);
                if (TextUtils.isEmpty(cveVar.o)) {
                    z = true;
                    i = 0;
                    str3 = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (cveVar.q) {
                        sb.append("motion");
                    }
                    int i2 = clone.get(eve.ye);
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    int i3 = clone.get(eve.ze);
                    if (i3 == 0) {
                        i3 = 0;
                    }
                    int i4 = clone.get(eve.Ae);
                    if (i4 == 0) {
                        i4 = 0;
                    }
                    int i5 = clone.get(eve.Be);
                    if (i5 == 0) {
                        i5 = 0;
                    }
                    int i6 = clone.get(eve.Ce);
                    if (i6 == 0) {
                        i6 = 45;
                    }
                    i = 0;
                    String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i2 >> 16)) & 255), Integer.valueOf(((byte) (i2 >> 8)) & 255), Byte.valueOf((byte) (i2 & jq7.d4))).toLowerCase();
                    if (i3 != 0) {
                        c = 2;
                        z = true;
                        str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i3 >> 16)) & 255), Integer.valueOf(((byte) (i3 >> 8)) & 255), Byte.valueOf((byte) (i3 & jq7.d4))).toLowerCase();
                    } else {
                        z = true;
                        c = 2;
                        str4 = null;
                    }
                    if (i4 != 0) {
                        Integer valueOf = Integer.valueOf(((byte) (i4 >> 16)) & 255);
                        Integer valueOf2 = Integer.valueOf(((byte) (i4 >> 8)) & 255);
                        Byte valueOf3 = Byte.valueOf((byte) (i4 & jq7.d4));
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
                        Byte valueOf6 = Byte.valueOf((byte) (i5 & jq7.d4));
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
                            lowerCase = vd4.s(lowerCase, "-", str4) + "&rotation=" + i6;
                        } else if (str6 != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(lowerCase);
                            sb2.append("~");
                            sb2.append(str4);
                            sb2.append("~");
                            sb2.append(str5);
                            lowerCase = b50.k(sb2, "~", str6);
                        } else {
                            lowerCase = lowerCase + "~" + str4 + "~" + str5;
                        }
                    }
                    str3 = "https://attheme.org?slug=" + cveVar.o + "&intensity=" + ((int) (cveVar.p * 100.0f)) + "&bg_color=" + lowerCase;
                    if (sb.length() > 0) {
                        StringBuilder l = b50.l(str3, "&mode=");
                        l.append(sb.toString());
                        str3 = l.toString();
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                for (int i7 = i; i7 < clone.size(); i7++) {
                    int keyAt = clone.keyAt(i7);
                    int valueAt = clone.valueAt(i7);
                    if (str3 == null || (eve.ye != keyAt && eve.ze != keyAt && eve.Ae != keyAt && eve.Be != keyAt)) {
                        sr2.v(sb3, keyAt, "=", valueAt, "\n");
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
                                        xc4.g(e, z2);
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
                                xc4.g(e2, z);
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
                                xc4.g(e3, true);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        z2 = true;
                        xc4.g(e, z2);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e5) {
                                xc4.g(e5, z2);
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
                str = dveVar.b;
            }
            str2 = str;
            if (str2 == null || this.N2.containsKey(str2)) {
                return;
            }
            this.N2.put(str2, cveVar != 0 ? cveVar : dveVar);
            Utilities.e.b(new az6(this, str2, cveVar, dveVar, (byte) 9));
        }
    }

    public final void O5(boolean z, boolean z2) {
        ufd ufdVar = this.w5;
        if (ufdVar != null) {
            ufdVar.open_external_browser = z;
            ufdVar.display_close_button = z2;
            j5(ufdVar);
        }
        qzd qzdVar = new qzd();
        qzdVar.open_external_browser = z;
        qzdVar.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(qzdVar, new mc((byte) 0), new y87(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(jd7 jd7Var) {
        kde kdeVar;
        byte b = 2;
        if (jd7Var.b != 0 && jd7Var.c == 0) {
            hde hdeVar = new hde();
            hdeVar.msg_id = (int) jd7Var.b;
            hdeVar.peer = n1(jd7Var.a);
            hdeVar.read_max_id = jd7Var.d;
            getConnectionsManager().sendRequest(hdeVar, new gf1(b));
            return;
        }
        boolean B = pth.B(jd7Var.a);
        long j = jd7Var.a;
        byte b2 = 1;
        if (B) {
            eub c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
            byte[] bArr = c1.auth_key;
            if (bArr == null || bArr.length <= 1 || !(c1 instanceof fub)) {
                return;
            }
            ide ideVar = new ide();
            jzb jzbVar = new jzb();
            ideVar.peer = jzbVar;
            jzbVar.chat_id = c1.id;
            jzbVar.access_hash = c1.access_hash;
            ideVar.max_date = jd7Var.e;
            getConnectionsManager().sendRequest(ideVar, new gf1(b));
            return;
        }
        r2c n1 = n1(j);
        if (jd7Var.c != 0) {
            pde pdeVar = new pde();
            pdeVar.parent_peer = n1(jd7Var.a);
            pdeVar.peer = n1(jd7Var.c);
            pdeVar.max_id = jd7Var.d;
            kdeVar = pdeVar;
        } else if (n1 instanceof t2c) {
            g3e g3eVar = new g3e();
            g3eVar.channel = j1(-jd7Var.a);
            g3eVar.max_id = jd7Var.d;
            kdeVar = g3eVar;
        } else {
            kde kdeVar2 = new kde();
            kdeVar2.peer = n1;
            kdeVar2.max_id = jd7Var.d;
            kdeVar = kdeVar2;
        }
        getConnectionsManager().sendRequest(kdeVar, new w77(this, b2));
    }

    public final nlb P0(long j) {
        return (nlb) this.h1.f(j);
    }

    public final ohd P1(long j, boolean z) {
        jlb O0;
        xj6 xj6Var = z ? this.A1 : this.z1;
        nd7 nd7Var = (nd7) xj6Var.f(j);
        if (nd7Var != null) {
            return nd7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !lc2.k(O0))) {
            return null;
        }
        nd7 nd7Var2 = new nd7();
        xj6Var.k(j, nd7Var2);
        c3e c3eVar = new c3e();
        c3eVar.peer = n1(j);
        c3eVar.for_live_stories = z;
        getConnectionsManager().sendRequest(c3eVar, new vt0(this, xj6Var, j, nd7Var2, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        return sharedPreferences.getInt(str, 0) == 2 && (tm6.z("dialog_bar_report", j, sharedPreferences, false) || tm6.z("dialog_bar_block", j, sharedPreferences, false));
    }

    public final boolean P3(long j, boolean z, r2c r2cVar, long j2) {
        NativeByteBuffer nativeByteBuffer;
        long B;
        krb krbVar = (krb) this.W.f(j);
        if (krbVar != null) {
            if (krbVar.pinned == z) {
                return true;
            }
            int i = krbVar.folder_id;
            ArrayList Y0 = Y0(i);
            krbVar.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    krb krbVar2 = (krb) Y0.get(i3);
                    if (!(krbVar2 instanceof asb)) {
                        if (!krbVar2.pinned) {
                            if (krbVar2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(krbVar2.pinnedNum, i2);
                        }
                    }
                }
                krbVar.pinnedNum = i2 + 1;
            } else {
                krbVar.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            m5(null);
            if (!z && !Y0.isEmpty() && b50.g(1, Y0) == krbVar && !this.Z1.get(i)) {
                vd4.w(1, Y0);
            }
            getNotificationCenter().k(jq7.r, new Object[0]);
            if (!pth.B(j) && j2 != -1) {
                zfe zfeVar = new zfe();
                zfeVar.pinned = z;
                r2c n1 = r2cVar == null ? n1(j) : r2cVar;
                if (!(n1 instanceof z2c)) {
                    ezb ezbVar = new ezb();
                    ezbVar.peer = n1;
                    zfeVar.peer = ezbVar;
                    if (j2 == 0) {
                        try {
                            nativeByteBuffer = new NativeByteBuffer(n1.getObjectSize() + 16);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            nativeByteBuffer.writeInt32(4);
                            nativeByteBuffer.writeInt64(j);
                            tm6.c(nativeByteBuffer, z);
                            n1.serializeToStream(nativeByteBuffer);
                        } catch (Exception e2) {
                            e = e2;
                            nativeByteBuffer2 = nativeByteBuffer;
                            xc4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(zfeVar, new z77(this, B, (byte) 7));
                            hg7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new ie7(messagesStorage, krbVar.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(zfeVar, new z77(this, B, (byte) 7));
                }
            }
            hg7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new ie7(messagesStorage2, krbVar.pinnedNum, j, (byte) 3));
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

    public final void Q(Activity activity, jlb jlbVar, e eVar, yf7 yf7Var) {
        e2e e2eVar = new e2e();
        e2eVar.channel = k1(jlbVar);
        bf bfVar = activity != null ? new bf(3, null, activity) : null;
        int sendRequest = getConnectionsManager().sendRequest(e2eVar, new yo0((Object) this, (Object) activity, (Object) bfVar, (Object) yf7Var, (Object) eVar, (Object) e2eVar, (byte) 3));
        if (bfVar != null) {
            bfVar.setOnCancelListener(new na7(this, sendRequest, (byte) 1));
            try {
                bfVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        nlb P0 = w1(this.currentAccount).P0(-j);
        return (P0 == null || (!(P0 instanceof rmb) ? (P0.flags2 & TLObject.FLAG_13) != 0 : (P0.flags & TLObject.FLAG_20) != 0)) ? this.r4.B3.f() : P0.reactions_limit;
    }

    public final long Q1(long j) {
        if (j > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            x8d c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            w8d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return pth.j(R2(b2.id));
            }
        } else if (j < 0) {
            long j2 = -j;
            jlb O0 = O0(Long.valueOf(j2));
            if (lc2.N(O0)) {
                return 0L;
            }
            if (lc2.p0(O0) && lc2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            nlb P0 = P0(j2);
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
        if (j != 0 && !pth.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && tm6.z("dialog_bar_report", j, sharedPreferences, false) && !tm6.z("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void Q3(jlb jlbVar, w8d w8dVar, int i, boolean z, boolean z2, boolean z3) {
        if (jlbVar == null && w8dVar == null) {
            return;
        }
        oge ogeVar = new oge();
        ogeVar.peer = n1(jlbVar != null ? -jlbVar.id : w8dVar.id);
        ogeVar.id = i;
        ogeVar.unpin = z;
        ogeVar.silent = !z3;
        ogeVar.pm_oneside = z2;
        getConnectionsManager().sendRequest(ogeVar, new qb7(this, i, jlbVar, w8dVar, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(File file, zue zueVar, boolean z, long j) {
        hyd hydVar;
        NativeByteBuffer nativeByteBuffer;
        mbd qbdVar;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        NativeByteBuffer nativeByteBuffer2 = null;
        if (this.O2 != null) {
            File e = h4g.e(zueVar.b);
            if (file != null && (file.getAbsolutePath().equals(this.O2) || file.equals(e))) {
                this.P2 = zueVar;
                return;
            } else {
                getFileLoader().b(this.O2, false);
                this.O2 = null;
                this.P2 = null;
            }
        }
        if (file != null) {
            this.O2 = file.getAbsolutePath();
            this.P2 = zueVar;
            getFileLoader().k0(false, 16777216, this.O2, true);
        } else if (!"d".equals(zueVar.c) && !"c".equals(zueVar.c) && zueVar.l > 0 && !"t".equals(zueVar.c)) {
            n6c v1 = v1(zueVar);
            obd h2 = h2(zueVar);
            if (z) {
                mxd mxdVar = new mxd();
                mxdVar.wallpaper = v1;
                mxdVar.settings = h2;
                hydVar = mxdVar;
            } else {
                hyd hydVar2 = new hyd();
                hydVar2.wallpaper = v1;
                hydVar2.settings = h2;
                hydVar = hydVar2;
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(1024);
                    try {
                        nativeByteBuffer.writeInt32(21);
                        tm6.c(nativeByteBuffer, zueVar.i);
                        tm6.c(nativeByteBuffer, zueVar.j);
                        nativeByteBuffer.writeInt32(zueVar.d);
                        nativeByteBuffer.writeInt32(zueVar.e);
                        nativeByteBuffer.writeInt32(zueVar.h);
                        nativeByteBuffer.writeDouble(zueVar.k);
                        tm6.c(nativeByteBuffer, z);
                        nativeByteBuffer.writeString(zueVar.c);
                        nativeByteBuffer.writeString(zueVar.b);
                        nativeByteBuffer.limit(nativeByteBuffer.position());
                    } catch (Exception e2) {
                        e = e2;
                        nativeByteBuffer2 = nativeByteBuffer;
                        xc4.g(e, true);
                        nativeByteBuffer = nativeByteBuffer2;
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(hydVar, new z77(this, j, (byte) 6));
                        if ("c".equals(zueVar.c)) {
                        }
                        if ("c".equals(zueVar.c)) {
                        }
                        j2 = zueVar.l;
                        if (j2 != 0) {
                        }
                        qbdVar.dark = gi7.j(zueVar.d, zueVar.e, zueVar.f, zueVar.g);
                        qbdVar.flags |= 4;
                        nbd obdVar = new obd();
                        qbdVar.settings = obdVar;
                        obdVar.blur = zueVar.i;
                        obdVar.motion = zueVar.j;
                        i = zueVar.d;
                        if (i != 0) {
                        }
                        i2 = zueVar.e;
                        if (i2 != 0) {
                        }
                        i3 = zueVar.f;
                        if (i3 != 0) {
                        }
                        i4 = zueVar.g;
                        if (i4 != 0) {
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(qbdVar);
                        getMessagesStorage().v1(-3, arrayList);
                        getMessagesStorage().q0();
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(hydVar, new z77(this, j, (byte) 6));
        }
        if (!("c".equals(zueVar.c) && zueVar.f == 0) && zueVar.l <= 0) {
            if ("c".equals(zueVar.c)) {
                qbdVar = new qbd();
                qbdVar.slug = zueVar.c;
                qbdVar.document = new ssb();
            } else {
                qbdVar = new rbd();
            }
            j2 = zueVar.l;
            if (j2 != 0) {
                long nextLong = Utilities.b.nextLong();
                qbdVar.id = nextLong;
                if (nextLong > 0) {
                    qbdVar.id = -nextLong;
                }
            } else {
                qbdVar.id = j2;
            }
            qbdVar.dark = gi7.j(zueVar.d, zueVar.e, zueVar.f, zueVar.g);
            qbdVar.flags |= 4;
            nbd obdVar2 = new obd();
            qbdVar.settings = obdVar2;
            obdVar2.blur = zueVar.i;
            obdVar2.motion = zueVar.j;
            i = zueVar.d;
            if (i != 0) {
                obdVar2.background_color = i;
                int i5 = obdVar2.flags;
                obdVar2.intensity = (int) (zueVar.k * 100.0f);
                obdVar2.flags = i5 | 9;
            }
            i2 = zueVar.e;
            if (i2 != 0) {
                obdVar2.second_background_color = i2;
                obdVar2.rotation = pm.u1(zueVar.h, true);
                obdVar2 = qbdVar.settings;
                obdVar2.flags |= 16;
            }
            i3 = zueVar.f;
            if (i3 != 0) {
                obdVar2.third_background_color = i3;
                obdVar2.flags |= 32;
            }
            i4 = zueVar.g;
            if (i4 != 0) {
                obdVar2.fourth_background_color = i4;
                obdVar2.flags |= 64;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(qbdVar);
            getMessagesStorage().v1(-3, arrayList2);
            getMessagesStorage().q0();
        }
    }

    public final void R(Context context, long j, e eVar, bg7 bg7Var, x92 x92Var) {
        ede edeVar = new ede();
        edeVar.chat_id = j;
        bf bfVar = context != null ? new bf(3, null, context) : null;
        int sendRequest = getConnectionsManager().sendRequest(edeVar, new ma7(this, context, bfVar, bg7Var, j, x92Var, eVar, edeVar));
        if (bfVar != null) {
            bfVar.setOnCancelListener(new na7(this, sendRequest, (byte) 0));
            try {
                bfVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final vc7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        vc7 vc7Var = (vc7) longSparseArray.get(j);
        if (vc7Var != null) {
            return vc7Var;
        }
        vc7 vc7Var2 = new vc7(this.currentAccount, j);
        longSparseArray.put(j, vc7Var2);
        return vc7Var2;
    }

    public final od7 R1(long j) {
        xj6 xj6Var = this.y1;
        od7 od7Var = (od7) xj6Var.f(j);
        if (od7Var != null && (od7Var.d || Math.abs(SystemClock.elapsedRealtime() - od7Var.c) <= 300000)) {
            return od7Var;
        }
        if (j >= 0 ? !hif.v(b2(Long.valueOf(j))) : !lc2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        od7 od7Var2 = new od7();
        od7Var2.d = true;
        xj6Var.k(j, od7Var2);
        kce kceVar = new kce();
        kceVar.peer = n1(j);
        getConnectionsManager().sendRequest(kceVar, new r97((Object) this, j, (Object) od7Var2, (byte) 0));
        return null;
    }

    public final jrc R2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            jrc jrcVar = (jrc) this.b5.f(j);
            if (jrcVar != null) {
                return jrcVar;
            }
            w8d b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                x8d c2 = c2(j);
                if (c2 != null) {
                    return hif.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                i87 i87Var = this.d5;
                pm.r(i87Var);
                pm.i3(i87Var, 60L);
            }
        }
        return null;
    }

    public final boolean R3() {
        return this.r4.s3.f && !getUserConfig().p();
    }

    public final void R4(w8d w8dVar, String str) {
        if (w8dVar == null) {
            return;
        }
        ufe ufeVar = new ufe();
        ufeVar.bot = u1(w8dVar);
        ufeVar.peer = n1(w8dVar.id);
        ufeVar.start_param = str;
        ufeVar.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(ufeVar, new w77(this, (byte) 4));
    }

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        if (i == 0 && !z) {
            a8e a8eVar = new a8e();
            a8eVar.users = new ArrayList<>();
            a8eVar.title = str;
            if (i2 >= 0) {
                a8eVar.ttl_period = i2;
                a8eVar.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                w8d b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    a8eVar.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(a8eVar, new y95(this, eVar, a8eVar, (byte) 19), 2);
        }
        if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        }
        f2e f2eVar = new f2e();
        f2eVar.title = str;
        if (str2 == null) {
            str2 = "";
        }
        f2eVar.about = str2;
        f2eVar.for_import = z;
        if (z || i == 4 || i == 5) {
            f2eVar.megagroup = true;
        } else {
            f2eVar.broadcast = true;
        }
        f2eVar.forum = i == 5;
        if (location != null) {
            h0c h0cVar = new h0c();
            f2eVar.geo_point = h0cVar;
            h0cVar.lat = location.getLatitude();
            f2eVar.geo_point._long = location.getLongitude();
            f2eVar.address = str3;
            f2eVar.flags |= 4;
        }
        return getConnectionsManager().sendRequest(f2eVar, new y95(this, eVar, f2eVar, (byte) 20), 2);
    }

    public final pb6 S0(long j) {
        jlb O0;
        pb6 pb6Var = new pb6();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                krb krbVar = (krb) arrayList.get(i);
                long j2 = krbVar.id;
                if (j2 >= 0 || (O0 = O0(Long.valueOf(-j2))) == null || !(O0.forum || (O0.monoforum && lc2.A(this.currentAccount, O0, 24)))) {
                    int i2 = pb6Var.a;
                    int i3 = krbVar.unread_count;
                    pb6Var.a = i2 + i3;
                    pb6Var.b += krbVar.unread_mentions_count;
                    pb6Var.c += krbVar.unread_reactions_count;
                    pb6Var.d += krbVar.unread_poll_votes_count;
                    boolean z = pb6Var.e;
                    if (!z && i3 > 0) {
                        pb6Var.e = z | (!t2(krbVar.id, 0L, null));
                    }
                } else {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i4 = pb6Var.a;
                    int[] iArr = t5f.w;
                    int i5 = iArr[0];
                    pb6Var.a = i4 + i5;
                    pb6Var.b += iArr[1];
                    pb6Var.c += iArr[2];
                    pb6Var.d += iArr[4];
                    boolean z2 = pb6Var.e;
                    if (!z2 && i5 > 0) {
                        pb6Var.e = z2 | (iArr[3] != 0);
                    }
                }
            }
        }
        return pb6Var;
    }

    public final o3b S1() {
        o3b o3bVar = this.j0;
        if (o3bVar != null) {
            return o3bVar;
        }
        synchronized (D5[this.currentAccount]) {
            o3b o3bVar2 = this.j0;
            if (o3bVar2 != null) {
                return o3bVar2;
            }
            o3b o3bVar3 = new o3b(this.currentAccount);
            this.j0 = o3bVar3;
            return o3bVar3;
        }
    }

    public final boolean S3() {
        return this.r4.s3.f;
    }

    public final void S4(final TLMethod tLMethod, final ArrayList arrayList, final lmd lmdVar, final lmd lmdVar2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() { // from class: yb7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                boolean z = tLObject instanceof amd;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final lmd lmdVar3 = lmdVar;
                final lmd lmdVar4 = lmdVar2;
                if (z) {
                    arrayList6.addAll(((amd) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((w8d) vector.objects.get(i));
                    }
                } else if (tLObject instanceof dod) {
                    dod dodVar = (dod) tLObject;
                    lmdVar3.dialogs.addAll(dodVar.dialogs);
                    lmdVar3.messages.addAll(dodVar.messages);
                    lmdVar4.dialogs.addAll(dodVar.dialogs);
                    lmdVar4.messages.addAll(dodVar.messages);
                    arrayList7.addAll(dodVar.users);
                    arrayList6.addAll(dodVar.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final hg7 messagesStorage = rd7.this.getMessagesStorage();
                    kp3 kp3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    kp3Var.b(new Runnable() { // from class: mf7
                        @Override // java.lang.Runnable
                        public final void run() {
                            hg7.this.e1(lmdVar3, lmdVar4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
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
            nativeByteBuffer.writeInt32(jq7.m1);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            xc4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(xjf xjfVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (xjfVar != null) {
                xjfVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (xjfVar != null) {
            arrayList.add(xjfVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new jwd((byte) 6), new w77(this, (byte) 25));
    }

    public final boolean T2(boolean z) {
        ufd ufdVar = this.w5;
        if (ufdVar == null) {
            return false;
        }
        return (z ? ufdVar.external_exceptions : ufdVar.inapp_exceptions).size() >= (getConnectionsManager().isTestBackend() ? 5 : 100);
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
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new xe7(messagesStorage, 0, j, j2, (byte) 5));
        k8e k8eVar = new k8e();
        k8eVar.peer = n1(j);
        k8eVar.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(k8eVar, new ar0((byte) 0));
    }

    public final krb U0(long j) {
        return (krb) this.W.f(j);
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
        ufd ufdVar = this.w5;
        return (ufdVar == null || ufdVar.open_external_browser) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        r0.l(r12);
        r6.delete(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
    
        if (i21.a == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        xc4.b("UPDATES CHANNEL " + r12 + " QUEUE PROCEED - OK");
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
        xj6 xj6Var = this.S0;
        ArrayList arrayList = (ArrayList) xj6Var.f(j);
        if (arrayList == null) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i2 = longSparseIntArray.get(j);
        if (!arrayList.isEmpty() && i2 != 0) {
            Collections.sort(arrayList, new ia6((byte) 19));
            if (i == 2) {
                longSparseIntArray.put(j, ((k8d) arrayList.get(0)).pts);
            }
            boolean z = false;
            while (true) {
                int size = arrayList.size();
                LongSparseLongArray longSparseLongArray = this.T0;
                if (size > 0) {
                    k8d k8dVar = (k8d) arrayList.get(0);
                    int i3 = k8dVar.pts;
                    boolean z2 = i3 <= i2 ? 2 : k8dVar.pts_count + i2 != i3;
                    if (!z2) {
                        d4(k8dVar, true);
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
                            if (i21.a) {
                                xc4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - getChannelDifference ");
                            }
                            longSparseLongArray.delete(j);
                            xj6Var.l(j);
                            K0(j);
                            return;
                        }
                        if (i21.a) {
                            xc4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - will wait more time");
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
            xj6Var.l(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (lc2.M(O0(java.lang.Long.valueOf(r14)), P0(r14), false) != r12) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        if (r11.status.expires > (getConnectionsManager().getCurrentTime() - 30)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U4(final int i, int i2, final long j, final long j2, String str) {
        jlb O0;
        if (i >= 0) {
            xj6[] xj6VarArr = this.e0;
            if (i < xj6VarArr.length && j != 0) {
                long e = yhf.h(yhf.w0).e();
                if (j != e) {
                    if (j < 0) {
                        long j3 = -j;
                    } else {
                        w8d b2 = b2(Long.valueOf(j));
                        if (b2 != null) {
                            if (b2.id != getUserConfig().e()) {
                                x9d x9dVar = b2.status;
                                if (x9dVar != null && x9dVar.expires != -100) {
                                    if (!this.f0.containsKey(Long.valueOf(b2.id))) {
                                    }
                                }
                            }
                        }
                        xj6 xj6Var = xj6VarArr[i];
                        if (xj6Var == null) {
                            xj6Var = new xj6();
                            xj6VarArr[i] = xj6Var;
                        }
                        xj6 xj6Var2 = (xj6) xj6Var.f(j);
                        if (xj6Var2 == null) {
                            xj6Var2 = new xj6();
                            xj6Var.k(j, xj6Var2);
                        }
                        if (xj6Var2.f(j2) == null) {
                            if (!pth.B(j)) {
                                tfe tfeVar = new tfe();
                                if (j2 != 0) {
                                    tfeVar.top_msg_id = (int) j2;
                                    tfeVar.flags |= 1;
                                }
                                r2c n1 = n1(j);
                                tfeVar.peer = n1;
                                if ((!(n1 instanceof t2c) || ((O0 = O0(Long.valueOf(n1.channel_id))) != null && O0.megagroup)) && tfeVar.peer != null) {
                                    if (i == 0) {
                                        tfeVar.action = new bvc();
                                    } else if (i == 1) {
                                        tfeVar.action = new vuc();
                                    } else if (i == 2) {
                                        tfeVar.action = new nuc();
                                    } else if (i == 3) {
                                        tfeVar.action = new evc();
                                    } else if (i == 4) {
                                        tfeVar.action = new gvc();
                                    } else if (i == 5) {
                                        tfeVar.action = new kvc();
                                    } else if (i == 6) {
                                        tfeVar.action = new suc();
                                    } else if (i == 7) {
                                        tfeVar.action = new wuc();
                                    } else if (i == 8) {
                                        tfeVar.action = new ivc();
                                    } else if (i == 9) {
                                        tfeVar.action = new cvc();
                                    } else if (i == 10) {
                                        tfeVar.action = new puc();
                                    } else if (i == 11) {
                                        ruc rucVar = new ruc();
                                        rucVar.emoticon = str;
                                        tfeVar.action = rucVar;
                                    }
                                    xj6Var2.k(j2, Boolean.TRUE);
                                    final byte b = 0;
                                    int sendRequest = getConnectionsManager().sendRequest(tfeVar, new RequestDelegate(this) { // from class: t87
                                        public final /* synthetic */ rd7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            switch (b) {
                                                case 0:
                                                    final byte b3 = 0;
                                                    final rd7 rd7Var = this.b;
                                                    final byte b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    pm.h3(new Runnable() { // from class: j97
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b3) {
                                                                case 0:
                                                                    rd7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    rd7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 1;
                                                    final rd7 rd7Var2 = this.b;
                                                    final byte b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    pm.h3(new Runnable() { // from class: j97
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    rd7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    rd7Var2.y(j6, b6, j7);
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
                                eub c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                                byte[] bArr = c1.auth_key;
                                if (bArr != null && bArr.length > 1 && (c1 instanceof fub)) {
                                    qfe qfeVar = new qfe();
                                    jzb jzbVar = new jzb();
                                    qfeVar.peer = jzbVar;
                                    jzbVar.chat_id = c1.id;
                                    jzbVar.access_hash = c1.access_hash;
                                    qfeVar.typing = true;
                                    xj6Var2.k(j2, Boolean.TRUE);
                                    final byte b3 = 1;
                                    int sendRequest2 = getConnectionsManager().sendRequest(qfeVar, new RequestDelegate(this) { // from class: t87
                                        public final /* synthetic */ rd7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            switch (b3) {
                                                case 0:
                                                    final byte b32 = 0;
                                                    final rd7 rd7Var = this.b;
                                                    final int b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    pm.h3(new Runnable() { // from class: j97
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b32) {
                                                                case 0:
                                                                    rd7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    rd7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 1;
                                                    final rd7 rd7Var2 = this.b;
                                                    final int b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    pm.h3(new Runnable() { // from class: j97
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    rd7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    rd7Var2.y(j6, b6, j7);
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

    public final sff V1() {
        sff sffVar = this.l0;
        if (sffVar != null) {
            return sffVar;
        }
        synchronized (D5[this.currentAccount]) {
            sff sffVar2 = this.l0;
            if (sffVar2 != null) {
                return sffVar2;
            }
            sff sffVar3 = new sff(this.currentAccount);
            this.l0 = sffVar3;
            return sffVar3;
        }
    }

    public final boolean V2(String str) {
        ufd ufdVar = this.w5;
        if (ufdVar != null && str != null) {
            String L0 = pm.L0(str, false);
            if (L0 == null) {
                L0 = pm.L0("//".concat(str), false);
            }
            if (!(ufdVar.open_external_browser ? !i2(L0, ufdVar.inapp_exceptions) : i2(L0, ufdVar.external_exceptions))) {
                return true;
            }
        }
        return false;
    }

    public final boolean V3(a9c a9cVar) {
        sfc sfcVar;
        if (a9cVar == null || pth.n(a9cVar.peer_id) != getUserConfig().e() || (sfcVar = a9cVar.reactions) == null || !sfcVar.reactions_as_tags || sfcVar.results == null) {
            return false;
        }
        long Y1 = n57.Y1(getUserConfig().e(), a9cVar);
        boolean z = false;
        for (int i = 0; i < a9cVar.reactions.results.size(); i++) {
            if (L5(Y1, a69.e(a9cVar.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void V4(int i, long j) {
        n3e n3eVar = new n3e();
        n3eVar.boosts = i;
        n3eVar.channel = j1(j);
        getConnectionsManager().sendRequest(n3eVar, new z77(this, j, (byte) 12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04fc  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(long j, int i, int i2, int i3, boolean z, r2c r2cVar, long j2) {
        xj6 xj6Var;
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
        jlb O0;
        int i11;
        ArrayList arrayList2;
        int i12 = i;
        if (i2 == 2) {
            if (j == getUserConfig().e()) {
                J1().b();
            }
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ie7(messagesStorage, i2, j, (byte) 0));
            return;
        }
        long j4 = j;
        int i13 = 0;
        while (true) {
            xj6Var = this.z1;
            if (i13 >= xj6Var.m()) {
                break;
            }
            nd7 nd7Var = (nd7) xj6Var.n(i13);
            if (nd7Var.a != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= nd7Var.a.chats.size()) {
                        break;
                    }
                    if (nd7Var.a.chats.get(i14).id == (-j4)) {
                        nd7Var.a.chats.remove(i14);
                        break;
                    }
                    i14++;
                }
                for (int i15 = 0; i15 < nd7Var.a.peers.size(); i15++) {
                    long j5 = -j4;
                    if (nd7Var.a.peers.get(i15).peer.channel_id == j5 || nd7Var.a.peers.get(i15).peer.chat_id == j5) {
                        nd7Var.a.peers.remove(i15);
                        break;
                    }
                }
            }
            i13++;
        }
        xj6Var.l(j4);
        this.A1.l(j4);
        if (i12 == 1 && i3 == 0) {
            hg7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new vd6((Object) messagesStorage2, j, (Object) new bb7(this, j4, i2, z, r2cVar, j2), (byte) 17));
            return;
        }
        if (i2 == 0 || i2 == 3) {
            ut6 mediaDataController = getMediaDataController();
            Pattern pattern = ut6.X1;
            mediaDataController.m2(0, j4);
        }
        if (i12 != 0) {
            if (i21.a) {
                xc4.b("delete dialog with id " + j4);
            }
            if (j4 == getUserConfig().e()) {
                J1().b();
            }
            hg7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new ie7(messagesStorage3, i2, j4, (byte) 0));
            if (pth.D(j4) || i2 != 1) {
                r16 = 1;
                long j6 = -j4;
                t5f t5fVar = this.m4;
                i7 = 0;
                t5fVar.getUserConfig().j().edit().remove("topics_end_reached_" + j6).apply();
                t5fVar.a.l(j6);
                t5fVar.b.l(j6);
                t5fVar.d.delete(j6);
                t5fVar.b(j6);
                t5fVar.getNotificationCenter().k(jq7.z5, Long.valueOf(j6), Boolean.TRUE);
            } else {
                i7 = 0;
                r16 = 1;
            }
            krb krbVar = (krb) this.W.f(j4);
            if (i2 == 0 || i2 == 3) {
                jq7 notificationCenter = getNotificationCenter();
                Long valueOf = Long.valueOf(j4);
                Integer valueOf2 = Integer.valueOf(i7);
                Object[] objArr = new Object[2];
                objArr[i7] = valueOf;
                objArr[r16] = valueOf2;
                notificationCenter.k(jq7.A1, objArr);
                getNotificationsController().f(j4, 0L);
                if (mx5.E1 == this.currentAccount && (arrayList = mx5.B1) != null && j4 <= 0) {
                    int size = arrayList.size();
                    int i16 = i7;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (n57.G1((ylc) mx5.B1.get(i16)) == j4) {
                            mx5.B1.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (mx5.B1.isEmpty()) {
                        mx5.B1 = null;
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
            if (krbVar != null) {
                if (i12 == 2) {
                    i10 = i7;
                    i8 = Math.max(Math.max(Math.max(i10, krbVar.top_message), krbVar.read_inbox_max_id), krbVar.read_outbox_max_id);
                } else {
                    i10 = i7;
                    i8 = i3;
                }
                if (i4 == 0 || i4 == 3) {
                    krb krbVar2 = this.v2;
                    j3 = 0;
                    z4 = (krbVar2 == null || krbVar2.id != j4) ? false : r16;
                    if (z4) {
                        boolean z6 = r16;
                        this.w2 = z6;
                        long j7 = krbVar2.id;
                        if (j7 < 0 && (O0 = O0(Long.valueOf(-j7))) != null) {
                            O0.left = z6;
                        }
                        m5(null);
                    } else {
                        v4(krbVar);
                        int i17 = krbVar.folder_id;
                        SparseIntArray sparseIntArray = this.X1;
                        int i18 = sparseIntArray.get(i17, 0);
                        if (i18 > 0) {
                            sparseIntArray.put(krbVar.folder_id, i18 - 1);
                        }
                    }
                } else {
                    krbVar.unread_count = i10;
                    j3 = 0;
                    z4 = false;
                }
                if (!z4) {
                    long j8 = krbVar.id;
                    xj6 xj6Var2 = this.X;
                    ArrayList arrayList3 = (ArrayList) xj6Var2.f(j8);
                    xj6Var2.l(krbVar.id);
                    xj6 xj6Var3 = this.Y;
                    SparseArray sparseArray = this.a0;
                    if (arrayList3 == null || arrayList3.size() <= 0 || arrayList3.get(0) == null) {
                        i11 = krbVar.top_message;
                        n57 n57Var = (n57) sparseArray.get(i11);
                        if (n57Var != null && n57Var.k.peer_id.channel_id == j3) {
                            sparseArray.remove(krbVar.top_message);
                        }
                        if (n57Var != null) {
                            long j9 = n57Var.k.random_id;
                            if (j9 != j3) {
                                xj6Var3.l(j9);
                            }
                        }
                    } else {
                        i11 = ((n57) arrayList3.get(0)).j1();
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            n57 n57Var2 = (n57) arrayList3.get(i19);
                            if (n57Var2 != null && n57Var2.j1() > i11) {
                                i11 = n57Var2.j1();
                            }
                            if (n57Var2 != null) {
                                arrayList2 = arrayList3;
                                if (n57Var2.k.peer_id.channel_id == j3) {
                                    sparseArray.remove(n57Var2.j1());
                                }
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if (n57Var2 != null) {
                                long j10 = n57Var2.k.random_id;
                                if (j10 != j3) {
                                    xj6Var3.l(j10);
                                }
                            }
                            i19++;
                            arrayList3 = arrayList2;
                        }
                    }
                    if (i4 != 1 || pth.B(j4) || i11 <= 0) {
                        krbVar.top_message = 0;
                    } else {
                        ogc ogcVar = new ogc();
                        ogcVar.id = krbVar.top_message;
                        ogcVar.out = getUserConfig().e() == j4;
                        umc umcVar = new umc();
                        ogcVar.from_id = umcVar;
                        umcVar.user_id = getUserConfig().e();
                        ogcVar.flags |= 256;
                        ogcVar.action = new vac();
                        ogcVar.date = krbVar.last_message_date;
                        ogcVar.dialog_id = j4;
                        ogcVar.peer_id = C1(j);
                        boolean contains = this.q0.contains(Long.valueOf(ogcVar.dialog_id));
                        ArrayList u = tm6.u(new n57(this.currentAccount, ogcVar, contains, contains));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(ogcVar);
                        E5(0, j4, u);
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
                int i20 = jq7.r;
                if (z4) {
                    getNotificationCenter().k(i20, Boolean.TRUE);
                } else {
                    getNotificationCenter().k(i20, new Object[0]);
                    getNotificationCenter().k(jq7.g0, Long.valueOf(j4), Boolean.FALSE, null);
                }
            }
            getMessagesStorage().a.b(new u77(this, j4, (byte) 15));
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
        if (pth.B(j4)) {
            int i21 = (int) (j & 4294967295L);
            if (i4 == 1) {
                getSecretChatHelper().r(c1(Integer.valueOf(i21)), null);
                return;
            } else {
                getSecretChatHelper().f(i21, z);
                return;
            }
        }
        r2c n1 = r2cVar == null ? n1(j) : r2cVar;
        boolean z7 = n1 instanceof t2c;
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
                    tm6.c(nativeByteBuffer, i12 != 0 ? true : z2);
                    nativeByteBuffer.writeInt32(i4);
                    nativeByteBuffer.writeInt32(i5);
                    tm6.c(nativeByteBuffer, z);
                    n1.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    z3 = true;
                    xc4.g(e, z3);
                    B = getMessagesStorage().B(nativeByteBuffer);
                    if (!z7) {
                    }
                }
                B = getMessagesStorage().B(nativeByteBuffer);
                if (!z7) {
                    h8e h8eVar = new h8e();
                    h8eVar.peer = n1;
                    if (i5 > 0) {
                        i22 = i5;
                    }
                    h8eVar.max_id = i22;
                    h8eVar.just_clear = i4 != 0 ? true : z2;
                    h8eVar.revoke = z;
                    getConnectionsManager().sendRequest(h8eVar, new gb7(this, B, j4, i4, i5, z, n1), 64);
                    return;
                }
                if (i4 == 0) {
                    if (B != j3) {
                        getMessagesStorage().w1(B);
                        return;
                    }
                    return;
                }
                i2e i2eVar = new i2e();
                iyb iybVar = new iyb();
                i2eVar.channel = iybVar;
                i2eVar.for_everyone = z;
                iybVar.channel_id = n1.channel_id;
                iybVar.access_hash = n1.access_hash;
                if (i5 <= 0) {
                    i5 = Integer.MAX_VALUE;
                }
                i2eVar.max_id = i5;
                getConnectionsManager().sendRequest(i2eVar, new z77(this, B, (byte) 10), 64);
                return;
            }
        }
        B = j2;
        if (!z7) {
        }
    }

    public final ad7 W0(long j) {
        xj6 xj6Var = this.I4;
        ad7 ad7Var = (ad7) xj6Var.f(j);
        if (ad7Var != null) {
            return ad7Var;
        }
        ad7 ad7Var2 = new ad7(this, j);
        xj6Var.k(j, ad7Var2);
        return ad7Var2;
    }

    public final boolean W2() {
        if (U2()) {
            return false;
        }
        ufd ufdVar = this.w5;
        return ufdVar == null || ufdVar.display_close_button;
    }

    public final void W3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        pm.h3(new yh6(this, longSparseIntArray, longSparseIntArray2, (byte) 28));
    }

    public final void W4(int i, long j) {
        this.d4.edit().putInt("chatPendingRequests" + j, i).apply();
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2, eub eubVar, long j, int i, boolean z, int i2) {
        Y(arrayList, arrayList2, eubVar, j, z, i2, false, 0L, null, i);
    }

    public final int X0(krb krbVar) {
        if (krbVar == null) {
            return 0;
        }
        int i = krbVar.unread_count;
        jlb O0 = O0(Long.valueOf(-krbVar.id));
        if (O0 == null || !(O0.forum || O0.monoforum)) {
            return i;
        }
        this.m4.i(-krbVar.id);
        return t5f.w[0];
    }

    public final void X3(long j, mhd mhdVar) {
        xj6 xj6Var = new xj6(mhdVar.participants.size());
        boolean z = false;
        for (int i = 0; i < mhdVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = mhdVar.participants.get(i);
            xj6Var.k(n57.G1(channelParticipant.peer), channelParticipant);
        }
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new vd6((Object) messagesStorage, j, (Object) xj6Var, (byte) 10));
        pm.h3(new k71((Object) this, j, (Object) xj6Var, z, (byte) 5));
    }

    public final void X4(boolean z) {
        eed eedVar = this.k5;
        if (eedVar != null) {
            if (!eedVar.sensitive_can_change) {
                return;
            } else {
                eedVar.sensitive_enabled = z;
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
        pyd pydVar = new pyd();
        pydVar.sensitive_enabled = z;
        getConnectionsManager().sendRequest(pydVar, new gf1((byte) 4));
    }

    public final void Y(ArrayList arrayList, ArrayList arrayList2, eub eubVar, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2) {
        Z(arrayList, arrayList2, eubVar, j, z, i, z2, j2, tLMethod, i2, false, 0);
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
    public final void Y2(mjd mjdVar) {
        int i;
        boolean z;
        char c;
        j7c j7cVar;
        int i2;
        boolean z2;
        int i3;
        int i4;
        j7c j7cVar2;
        boolean z3;
        long parseLong;
        boolean z4;
        int i5;
        boolean L4;
        HashMap hashMap;
        j7c j7cVar3;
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
        if (mjdVar != null) {
            e7c e7cVar = mjdVar.config;
            if (e7cVar instanceof j7c) {
                j7c j7cVar4 = (j7c) e7cVar;
                SharedPreferences.Editor edit = this.d4.edit();
                this.Q3 = new HashSet();
                this.d4.edit().remove("ignoreRestrictionReasons").apply();
                boolean a = this.r4.a(edit, j7cVar4);
                int size = j7cVar4.value.size();
                boolean z6 = a;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                j7c j7cVar5 = null;
                boolean z7 = false;
                while (i15 < size) {
                    d7c d7cVar = j7cVar4.value.get(i15);
                    String str2 = d7cVar.key;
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
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar2 = d7cVar.value;
                            if (e7cVar2 instanceof k7c) {
                                try {
                                    parseLong = Long.parseLong(((k7c) e7cVar2).value);
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                if (parseLong != this.R3) {
                                    this.R3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    j7cVar5 = j7cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case 1:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar3 = d7cVar.value;
                            if ((e7cVar3 instanceof g7c) && (z4 = ((g7c) e7cVar3).value) != this.s3) {
                                this.s3 = z4;
                                edit.putBoolean("showFiltersTooltip", z4);
                                getNotificationCenter().k(jq7.S2, new Object[0]);
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 2:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            HashSet hashSet = new HashSet();
                            e7c e7cVar4 = d7cVar.value;
                            if (e7cVar4 instanceof f7c) {
                                f7c f7cVar = (f7c) e7cVar4;
                                int size2 = f7cVar.value.size();
                                for (int i18 = 0; i18 < size2; i18++) {
                                    e7c e7cVar5 = f7cVar.value.get(i18);
                                    if (e7cVar5 instanceof k7c) {
                                        hashSet.add(((k7c) e7cVar5).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.Q3.equals(hashSet)) {
                                this.Q3 = hashSet;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet);
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 3:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar6 = d7cVar.value;
                            if (e7cVar6 instanceof j7c) {
                                j7cVar5 = (j7c) e7cVar6;
                                z6 = z2;
                                z7 = z3;
                                i17 = i4;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 4:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar7 = d7cVar.value;
                            if ((e7cVar7 instanceof i7c) && (i5 = (int) ((i7c) e7cVar7).value) > 0) {
                                yda.v(i5 - 1);
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 5:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            HashSet hashSet2 = new HashSet();
                            e7c e7cVar8 = d7cVar.value;
                            if (e7cVar8 instanceof f7c) {
                                f7c f7cVar2 = (f7c) e7cVar8;
                                int size3 = f7cVar2.value.size();
                                for (int i19 = 0; i19 < size3; i19++) {
                                    e7c e7cVar9 = f7cVar2.value.get(i19);
                                    if (e7cVar9 instanceof k7c) {
                                        hashSet2.add(((k7c) e7cVar9).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.E3.equals(hashSet2)) {
                                this.E3 = hashSet2;
                                edit.putStringSet("diceEmojies", hashSet2);
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 6:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar10 = d7cVar.value;
                            if (e7cVar10 instanceof f7c) {
                                f7c f7cVar3 = (f7c) e7cVar10;
                                long[] jArr = new long[f7cVar3.value.size()];
                                for (int i20 = 0; i20 < f7cVar3.value.size(); i20++) {
                                    if (f7cVar3.value.get(i20) instanceof i7c) {
                                        jArr[i20] = (long) ((i7c) f7cVar3.value.get(i20)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.a4)) {
                                    this.a4 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new la7()).collect(Collectors.joining(",")));
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    j7cVar5 = j7cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case 7:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar11 = d7cVar.value;
                            if (e7cVar11 instanceof f7c) {
                                L4 = L4("premiumFeaturesTypesToPosition", this.J0, edit, ((f7c) e7cVar11).value);
                                z6 = z2 | L4;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case '\b':
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar12 = d7cVar.value;
                            if (e7cVar12 instanceof f7c) {
                                L4 = L4("businessFeaturesTypesToPosition", this.K0, edit, ((f7c) e7cVar12).value);
                                z6 = z2 | L4;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case '\t':
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            try {
                                hashMap = new HashMap();
                                e7c e7cVar13 = d7cVar.value;
                                if (e7cVar13 instanceof j7c) {
                                    j7c j7cVar6 = (j7c) e7cVar13;
                                    int size4 = j7cVar6.value.size();
                                    int i21 = 0;
                                    while (i21 < size4) {
                                        d7c d7cVar2 = j7cVar6.value.get(i21);
                                        e7c e7cVar14 = d7cVar2.value;
                                        if (e7cVar14 instanceof j7c) {
                                            j7c j7cVar7 = (j7c) e7cVar14;
                                            int size5 = j7cVar7.value.size();
                                            int i22 = 0;
                                            int i23 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            int i24 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            while (i22 < size5) {
                                                d7c d7cVar3 = j7cVar7.value.get(i22);
                                                j7c j7cVar8 = j7cVar6;
                                                if (d7cVar3.value instanceof i7c) {
                                                    i8 = size4;
                                                    if ("value".equals(d7cVar3.key)) {
                                                        i9 = size5;
                                                        i24 = (int) ((i7c) d7cVar3.value).value;
                                                    } else {
                                                        i9 = size5;
                                                        if ("frame_start".equals(d7cVar3.key)) {
                                                            i23 = (int) ((i7c) d7cVar3.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i8 = size4;
                                                    i9 = size5;
                                                }
                                                i22++;
                                                size5 = i9;
                                                j7cVar6 = j7cVar8;
                                                size4 = i8;
                                            }
                                            j7cVar3 = j7cVar6;
                                            i6 = size4;
                                            if (i23 != Integer.MAX_VALUE && (i7 = i24) != Integer.MAX_VALUE) {
                                                hashMap.put(d7cVar2.key.replace("️", ""), new bd7(i23, i7));
                                            }
                                        } else {
                                            j7cVar3 = j7cVar6;
                                            i6 = size4;
                                        }
                                        i21++;
                                        j7cVar6 = j7cVar3;
                                        size4 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                            if (!this.G3.equals(hashMap)) {
                                this.G3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.G3.size());
                                for (Map.Entry entry : this.G3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    bd7 bd7Var = (bd7) entry.getValue();
                                    serializedData.writeInt32(bd7Var.a);
                                    serializedData.writeInt32(bd7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case '\n':
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar15 = d7cVar.value;
                            if (e7cVar15 instanceof f7c) {
                                f7c f7cVar4 = (f7c) e7cVar15;
                                int[][] iArr = new int[f7cVar4.value.size()][];
                                for (int i25 = 0; i25 < f7cVar4.value.size(); i25++) {
                                    if (f7cVar4.value.get(i25) instanceof f7c) {
                                        f7c f7cVar5 = (f7c) f7cVar4.value.get(i25);
                                        iArr[i25] = new int[f7cVar5.value.size()];
                                        for (int i26 = 0; i26 < f7cVar5.value.size(); i26++) {
                                            if (f7cVar5.value.get(i26) instanceof i7c) {
                                                iArr[i25][i26] = (int) ((i7c) f7cVar5.value.get(i26)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.b4)) {
                                    this.b4 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new p10((byte) 13)).collect(Collectors.joining(",,")));
                                    z7 = z3;
                                    i17 = i4;
                                    j7cVar5 = j7cVar2;
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 11:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            ArrayList arrayList = new ArrayList();
                            e7c e7cVar16 = d7cVar.value;
                            if (e7cVar16 instanceof f7c) {
                                f7c f7cVar6 = (f7c) e7cVar16;
                                int size6 = f7cVar6.value.size();
                                for (int i27 = 0; i27 < size6; i27++) {
                                    e7c e7cVar17 = f7cVar6.value.get(i27);
                                    if (e7cVar17 instanceof k7c) {
                                        arrayList.add(((k7c) e7cVar17).value.replace("️", ""));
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
                                j7cVar5 = j7cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case '\f':
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar18 = d7cVar.value;
                            if (e7cVar18 instanceof k7c) {
                                k7c k7cVar = (k7c) e7cVar18;
                                if (!TextUtils.equals(k7cVar.value, this.X3)) {
                                    String str4 = k7cVar.value;
                                    this.X3 = str4;
                                    edit.putString("storiesPosting", str4);
                                    z6 = true;
                                    z7 = true;
                                    i17 = i4;
                                    j7cVar5 = j7cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case '\r':
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar19 = d7cVar.value;
                            if (e7cVar19 instanceof k7c) {
                                String str5 = ((k7c) e7cVar19).value;
                                if (!Objects.equals(i21.h, str5)) {
                                    i21.h = str5;
                                    edit.putString("googleAuthClientId", str5);
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    j7cVar5 = j7cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case 14:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar20 = d7cVar.value;
                            if (e7cVar20 instanceof i7c) {
                                double d = ((i7c) e7cVar20).value;
                                if (d != this.m3) {
                                    int i29 = (int) d;
                                    this.m3 = i29;
                                    edit.putInt("updateCheckDelay", i29);
                                }
                                z6 = z2;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                break;
                            } else {
                                if ((e7cVar20 instanceof k7c) && (intValue = Utilities.A(((k7c) e7cVar20).value).intValue()) != this.m3) {
                                    this.m3 = intValue;
                                    edit.putInt("updateCheckDelay", intValue);
                                }
                                z6 = z2;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                            }
                            z6 = true;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 15:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar21 = d7cVar.value;
                            if (e7cVar21 instanceof f7c) {
                                f7c f7cVar7 = (f7c) e7cVar21;
                                int size8 = f7cVar7.value.size() * 7;
                                int[] iArr2 = new int[size8];
                                int i30 = 0;
                                while (i30 < f7cVar7.value.size()) {
                                    e7c e7cVar22 = f7cVar7.value.get(i30);
                                    if (e7cVar22 instanceof j7c) {
                                        ArrayList<d7c> arrayList2 = ((j7c) e7cVar22).value;
                                        int size9 = arrayList2.size();
                                        int i31 = 0;
                                        while (i31 < size9) {
                                            int i32 = i31 + 1;
                                            d7c d7cVar4 = arrayList2.get(i31);
                                            e7c e7cVar23 = d7cVar4.value;
                                            if (e7cVar23 instanceof i7c) {
                                                int i33 = (int) ((i7c) e7cVar23).value;
                                                String str6 = d7cVar4.key;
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
                                            } else if (e7cVar23 instanceof k7c) {
                                                String str7 = ((k7c) e7cVar23).value;
                                                String str8 = d7cVar4.key;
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
                                                            xc4.g(e, true);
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
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new e87((byte) 1)).collect(Collectors.joining(str9)));
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 16:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar24 = d7cVar.value;
                            if (e7cVar24 instanceof i7c) {
                                i17 = (int) ((i7c) e7cVar24).value;
                                z6 = z2;
                                z7 = z3;
                                j7cVar5 = j7cVar2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case 17:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar25 = d7cVar.value;
                            if (e7cVar25 instanceof i7c) {
                                i16 = (int) ((i7c) e7cVar25).value;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 18:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            HashSet hashSet3 = new HashSet();
                            e7c e7cVar26 = d7cVar.value;
                            if (e7cVar26 instanceof f7c) {
                                ArrayList<e7c> arrayList3 = ((f7c) e7cVar26).value;
                                for (int i35 = 0; i35 < arrayList3.size(); i35++) {
                                    if (arrayList3.get(i35) instanceof i7c) {
                                        hashSet3.add(Long.valueOf((long) ((i7c) arrayList3.get(i35)).value));
                                    }
                                }
                            }
                            if (!hashSet3.equals(this.Y3)) {
                                this.Y3 = hashSet3;
                                edit.putStringSet("whitelistedBots", (Set) Collection.-EL.stream(hashSet3).map(new p10((byte) 12)).collect(Collectors.toCollection(new lm1((byte) 1))));
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 19:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            e7c e7cVar27 = d7cVar.value;
                            if (e7cVar27 instanceof g7c) {
                                g7c g7cVar = (g7c) e7cVar27;
                                if (g7cVar.value != this.t3) {
                                    this.t3 = g7cVar.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.t3);
                                    if (this.t3) {
                                        hg7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.b(new de7(messagesStorage, (byte) 21));
                                    }
                                    z6 = true;
                                    z7 = z3;
                                    i17 = i4;
                                    j7cVar5 = j7cVar2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                        case 20:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            HashSet hashSet4 = new HashSet();
                            e7c e7cVar28 = d7cVar.value;
                            if (e7cVar28 instanceof f7c) {
                                f7c f7cVar8 = (f7c) e7cVar28;
                                int size10 = f7cVar8.value.size();
                                for (int i36 = 0; i36 < size10; i36++) {
                                    e7c e7cVar29 = f7cVar8.value.get(i36);
                                    if (e7cVar29 instanceof k7c) {
                                        hashSet4.add(((k7c) e7cVar29).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.P3.equals(hashSet4)) {
                                this.P3 = hashSet4;
                                edit.putStringSet("webAppAllowedProtocols", hashSet4);
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 21:
                            j7cVar = j7cVar4;
                            try {
                                hashMap2 = new HashMap();
                                e7c e7cVar30 = d7cVar.value;
                                if (e7cVar30 instanceof j7c) {
                                    j7c j7cVar9 = (j7c) e7cVar30;
                                    int size11 = j7cVar9.value.size();
                                    int i37 = 0;
                                    while (i37 < size11) {
                                        i2 = size;
                                        try {
                                            d7c d7cVar5 = j7cVar9.value.get(i37);
                                            j7c j7cVar10 = j7cVar9;
                                            e7c e7cVar31 = d7cVar5.value;
                                            int i38 = size11;
                                            if (e7cVar31 instanceof j7c) {
                                                j7c j7cVar11 = (j7c) e7cVar31;
                                                int size12 = j7cVar11.value.size();
                                                z2 = z6;
                                                i3 = i15;
                                                i4 = i17;
                                                j7cVar2 = j7cVar5;
                                                z3 = z7;
                                                i13 = i37;
                                                long j = 0;
                                                long j2 = 0;
                                                int i39 = 0;
                                                String str10 = null;
                                                while (i39 < size12) {
                                                    int i40 = size12;
                                                    try {
                                                        d7c d7cVar6 = j7cVar11.value.get(i39);
                                                        j7c j7cVar12 = j7cVar11;
                                                        if (d7cVar6.value instanceof k7c) {
                                                            i14 = i39;
                                                            if ("id".equals(d7cVar6.key)) {
                                                                j2 = Utilities.B(((k7c) d7cVar6.value).value).longValue();
                                                            } else if ("access_hash".equals(d7cVar6.key)) {
                                                                j = Utilities.B(((k7c) d7cVar6.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(d7cVar6.key)) {
                                                                str10 = ((k7c) d7cVar6.value).value;
                                                            }
                                                        } else {
                                                            i14 = i39;
                                                        }
                                                        i39 = i14 + 1;
                                                        size12 = i40;
                                                        j7cVar11 = j7cVar12;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        xc4.g(e, true);
                                                        z6 = z2;
                                                        z7 = z3;
                                                        i17 = i4;
                                                        j7cVar5 = j7cVar2;
                                                        i15 = i3 + 1;
                                                        j7cVar4 = j7cVar;
                                                        size = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str10 != null) {
                                                    String replace = d7cVar5.key.replace("️", "");
                                                    cd7 cd7Var = new cd7();
                                                    cd7Var.a = j2;
                                                    cd7Var.b = j;
                                                    cd7Var.c = Base64.decode(str10, 8);
                                                    hashMap2.put(replace, cd7Var);
                                                }
                                            } else {
                                                z2 = z6;
                                                i3 = i15;
                                                i4 = i17;
                                                j7cVar2 = j7cVar5;
                                                z3 = z7;
                                                i13 = i37;
                                            }
                                            i37 = i13 + 1;
                                            j7cVar9 = j7cVar10;
                                            size11 = i38;
                                            size = i2;
                                            z6 = z2;
                                            z7 = z3;
                                            i17 = i4;
                                            j7cVar5 = j7cVar2;
                                            i15 = i3;
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = z6;
                                            i3 = i15;
                                            i4 = i17;
                                            j7cVar2 = j7cVar5;
                                            z3 = z7;
                                            xc4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i17 = i4;
                                            j7cVar5 = j7cVar2;
                                            i15 = i3 + 1;
                                            j7cVar4 = j7cVar;
                                            size = i2;
                                        }
                                    }
                                }
                                i2 = size;
                                z2 = z6;
                                i3 = i15;
                                i4 = i17;
                                j7cVar2 = j7cVar5;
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
                                    cd7 cd7Var2 = (cd7) entry2.getValue();
                                    serializedData3.writeInt64(cd7Var2.a);
                                    serializedData3.writeInt64(cd7Var2.b);
                                    serializedData3.writeByteArray(cd7Var2.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z6 = true;
                                z7 = z3;
                                i17 = i4;
                                j7cVar5 = j7cVar2;
                            }
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        case 22:
                            HashSet hashSet5 = new HashSet();
                            e7c e7cVar32 = d7cVar.value;
                            if (e7cVar32 instanceof f7c) {
                                f7c f7cVar9 = (f7c) e7cVar32;
                                int size13 = f7cVar9.value.size();
                                int i41 = 0;
                                while (i41 < size13) {
                                    e7c e7cVar33 = f7cVar9.value.get(i41);
                                    j7c j7cVar13 = j7cVar4;
                                    if (e7cVar33 instanceof k7c) {
                                        hashSet5.add(((k7c) e7cVar33).value.toLowerCase());
                                    }
                                    i41++;
                                    j7cVar4 = j7cVar13;
                                }
                            }
                            j7cVar = j7cVar4;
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
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                        default:
                            j7cVar = j7cVar4;
                            i2 = size;
                            z2 = z6;
                            i3 = i15;
                            i4 = i17;
                            j7cVar2 = j7cVar5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i17 = i4;
                            j7cVar5 = j7cVar2;
                            break;
                    }
                    i15 = i3 + 1;
                    j7cVar4 = j7cVar;
                    size = i2;
                }
                boolean z8 = z6;
                int i42 = i17;
                j7c j7cVar14 = j7cVar5;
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
                    pm.h3(new i87(this, (byte) 2));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    pm.h3(new i87(this, (byte) 19));
                }
                if (j7cVar14 != null) {
                    for (int i43 = 0; i43 < j7cVar14.value.size(); i43++) {
                        d7c d7cVar7 = j7cVar14.value.get(i43);
                        if ("settings_mask".equals(d7cVar7.key)) {
                            e7c e7cVar34 = d7cVar7.value;
                            if (e7cVar34 instanceof f7c) {
                                ArrayList<e7c> arrayList4 = ((f7c) e7cVar34).value;
                                try {
                                    a3i.a = (int) ((i7c) arrayList4.get(0)).value;
                                    a3i.b = (int) ((i7c) arrayList4.get(1)).value;
                                    a3i.c = (int) ((i7c) arrayList4.get(2)).value;
                                } catch (Exception e8) {
                                    xc4.g(e8, true);
                                }
                            }
                        }
                        if ("battery_low".equals(d7cVar7.key)) {
                            e7c e7cVar35 = d7cVar7.value;
                            if (e7cVar35 instanceof f7c) {
                                ArrayList<e7c> arrayList5 = ((f7c) e7cVar35).value;
                                try {
                                    a3i.d = (int) ((i7c) arrayList5.get(0)).value;
                                    a3i.e = (int) ((i7c) arrayList5.get(1)).value;
                                    a3i.f = (int) ((i7c) arrayList5.get(2)).value;
                                } catch (Exception e9) {
                                    xc4.g(e9, true);
                                }
                            }
                        }
                    }
                    a3i.g();
                }
                this.r4.b();
                if (z9) {
                    pm.h3(new i87(this, (byte) 20));
                }
                Utilities.d.b(new gja(lja.n(this.currentAccount), (byte) 2));
            }
        }
        pm.r(this.F4);
        pm.i3(this.F4, 240010L);
    }

    public final void Y3(final jmd jmdVar, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() { // from class: ca7
            /* JADX WARN: Code restructure failed: missing block: B:185:0x0488, code lost:
            
                if (r9 == r3.id) goto L198;
             */
            /* JADX WARN: Code restructure failed: missing block: B:64:0x0183, code lost:
            
                if (r8 == (-r0.id)) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:78:0x0196, code lost:
            
                if (r0.migrated_to != null) goto L71;
             */
            /* JADX WARN: Removed duplicated region for block: B:199:0x04ee  */
            /* JADX WARN: Removed duplicated region for block: B:203:0x051a  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x051d  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x04f3  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01c5  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z4;
                SparseArray sparseArray;
                xj6 xj6Var;
                jmd jmdVar2;
                xj6 xj6Var2;
                SparseArray sparseArray2;
                a9c a9cVar;
                byte b;
                int i5;
                xj6 xj6Var3;
                ConcurrentHashMap concurrentHashMap;
                ConcurrentHashMap concurrentHashMap2;
                xj6 xj6Var4;
                boolean z6;
                xj6 xj6Var5;
                xj6 xj6Var6;
                ConcurrentHashMap concurrentHashMap3;
                xj6 xj6Var7;
                ConcurrentHashMap concurrentHashMap4;
                SparseArray sparseArray3;
                xj6 xj6Var8;
                int i6;
                xj6 xj6Var9;
                boolean z7;
                jlb jlbVar;
                ConcurrentHashMap concurrentHashMap5;
                byte b2;
                xj6 xj6Var10;
                a9c a9cVar2;
                int i7;
                jmd jmdVar3;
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
                xj6 xj6Var11;
                xj6 xj6Var12;
                xj6 xj6Var13;
                ArrayList arrayList3;
                int i15;
                final rd7 rd7Var = rd7.this;
                final int i16 = i;
                final byte b4 = i4;
                final jmd jmdVar4 = jmdVar;
                final boolean z8 = z3;
                final ArrayList arrayList4 = arrayList2;
                final boolean z9 = z;
                final int i17 = i3;
                ArrayList arrayList5 = arrayList;
                int i18 = i2;
                boolean z10 = z2;
                ConcurrentHashMap concurrentHashMap6 = rd7Var.V;
                ConcurrentHashMap concurrentHashMap7 = rd7Var.U;
                boolean z11 = rd7Var.L4;
                byte b5 = 2;
                if (rd7Var.g2) {
                    z4 = z10;
                } else {
                    z4 = z10;
                    xj6 xj6Var14 = null;
                    Utilities.d.b(new y77(rd7Var, xj6Var14, xj6Var14, b5));
                    rd7Var.g2 = true;
                }
                if (i21.a) {
                    StringBuilder p = sr2.p("loaded folderId ", i16, " loadType ", b4, " count ");
                    p.append(jmdVar4.dialogs.size());
                    xc4.b(p.toString());
                }
                boolean z12 = b4 == z11 || b4 == 4;
                if (!z12 && !z8) {
                    rd7Var.o(jmdVar4.dialogs);
                }
                if (b4 == 4 && jmdVar4.dialogs.isEmpty()) {
                    pm.h3(new i87(rd7Var, (byte) 24));
                    return;
                }
                final long[] g = rd7Var.getUserConfig().g(i16);
                if (b4 == z11 && jmdVar4.dialogs.size() == 0) {
                    pm.h3(new Runnable() { // from class: db7
                        @Override // java.lang.Runnable
                        public final void run() {
                            rd7 rd7Var2 = rd7.this;
                            SparseBooleanArray sparseBooleanArray = rd7Var2.a2;
                            SparseBooleanArray sparseBooleanArray2 = rd7Var2.Z1;
                            rd7Var2.o4(jmdVar4.users, true);
                            ArrayList arrayList6 = arrayList4;
                            if (arrayList6 != null) {
                                for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                    long j8 = ((x8d) arrayList6.get(i19)).id;
                                    rd7Var2.g1.k(j8, (x8d) arrayList6.get(i19));
                                    rd7Var2.o4.X(j8);
                                }
                            }
                            SparseBooleanArray sparseBooleanArray3 = rd7Var2.Y1;
                            int i20 = i16;
                            sparseBooleanArray3.put(i20, false);
                            if (z9) {
                                sparseBooleanArray2.put(i20, false);
                                sparseBooleanArray.put(i20, false);
                            } else if (g[0] == 2147483647L) {
                                if (i20 == 0) {
                                    rd7Var2.R = TLObject.FLAG_31;
                                }
                                sparseBooleanArray2.put(i20, true);
                                sparseBooleanArray.put(i20, true);
                            } else {
                                rd7Var2.g3(i20, 0, i17, false, null);
                            }
                            rd7Var2.getNotificationCenter().k(jq7.r, new Object[0]);
                        }
                    });
                    return;
                }
                long[] jArr = g;
                ArrayList arrayList6 = arrayList5;
                int i19 = i16;
                xj6 xj6Var15 = new xj6();
                xj6 xj6Var16 = new xj6();
                xj6 xj6Var17 = new xj6();
                xj6 xj6Var18 = new xj6();
                int i20 = 0;
                while (i20 < jmdVar4.users.size()) {
                    w8d w8dVar = jmdVar4.users.get(i20);
                    xj6Var17.k(w8dVar.id, w8dVar);
                    i20++;
                    concurrentHashMap6 = concurrentHashMap6;
                    concurrentHashMap7 = concurrentHashMap7;
                }
                ConcurrentHashMap concurrentHashMap8 = concurrentHashMap6;
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap7;
                int i21 = 0;
                xj6 xj6Var19 = xj6Var17;
                while (i21 < jmdVar4.chats.size()) {
                    jlb jlbVar2 = jmdVar4.chats.get(i21);
                    xj6Var18.k(jlbVar2.id, jlbVar2);
                    i21++;
                    jArr = jArr;
                    xj6Var19 = xj6Var19;
                }
                long[] jArr2 = jArr;
                xj6 xj6Var20 = xj6Var19;
                if (arrayList6 != null) {
                    sparseArray = new SparseArray();
                    int size = arrayList6.size();
                    for (int i22 = 0; i22 < size; i22++) {
                        eub eubVar = (eub) arrayList6.get(i22);
                        sparseArray.put(eubVar.id, eubVar);
                    }
                } else {
                    sparseArray = null;
                }
                if (b4 == z11) {
                    rd7Var.X1.put(i19, i18 + i17);
                }
                ArrayList arrayList7 = new ArrayList();
                a9c a9cVar3 = null;
                int i23 = 0;
                xj6 xj6Var21 = xj6Var18;
                while (i23 < jmdVar4.messages.size()) {
                    a9c a9cVar4 = jmdVar4.messages.get(i23);
                    ArrayList arrayList8 = arrayList6;
                    int i24 = a9cVar4.date;
                    xj6 xj6Var22 = xj6Var15;
                    if (i24 == 0) {
                        i15 = i23;
                        xj6Var12 = xj6Var21;
                        xj6Var13 = xj6Var20;
                    } else {
                        if (a9cVar3 == null || i24 < a9cVar3.date) {
                            a9cVar3 = a9cVar4;
                        }
                        ylc ylcVar = a9cVar4.peer_id;
                        int i25 = i23;
                        a9c a9cVar5 = a9cVar3;
                        long j8 = ylcVar.channel_id;
                        if (j8 != 0) {
                            jlb jlbVar3 = (jlb) xj6Var21.f(j8);
                            if (jlbVar3 != null && jlbVar3.left) {
                                long j9 = rd7Var.x2;
                                if (j9 != 0) {
                                }
                                i15 = i25;
                                xj6Var12 = xj6Var21;
                                xj6Var13 = xj6Var20;
                            }
                            xj6Var12 = xj6Var21;
                            n57 n57Var = new n57(rd7Var.currentAccount, a9cVar4, xj6Var20, xj6Var12, false, false);
                            xj6Var13 = xj6Var20;
                            arrayList7.add(n57Var);
                            long E0 = n57.E0(n57Var.k);
                            arrayList3 = (ArrayList) xj6Var16.f(E0);
                            if (arrayList3 != null) {
                                i15 = i25;
                                arrayList3 = new ArrayList(1);
                            } else {
                                i15 = i25;
                            }
                            arrayList3.add(n57Var);
                            xj6Var16.k(E0, arrayList3);
                        } else {
                            long j10 = ylcVar.chat_id;
                            if (j10 != 0) {
                                jlb jlbVar4 = (jlb) xj6Var21.f(j10);
                                if (jlbVar4 != null) {
                                }
                            }
                            xj6Var12 = xj6Var21;
                            n57 n57Var2 = new n57(rd7Var.currentAccount, a9cVar4, xj6Var20, xj6Var12, false, false);
                            xj6Var13 = xj6Var20;
                            arrayList7.add(n57Var2);
                            long E02 = n57.E0(n57Var2.k);
                            arrayList3 = (ArrayList) xj6Var16.f(E02);
                            if (arrayList3 != null) {
                            }
                            arrayList3.add(n57Var2);
                            xj6Var16.k(E02, arrayList3);
                        }
                        a9cVar3 = a9cVar5;
                    }
                    i23 = i15 + 1;
                    xj6Var20 = xj6Var13;
                    xj6Var21 = xj6Var12;
                    arrayList6 = arrayList8;
                    xj6Var15 = xj6Var22;
                }
                final ArrayList arrayList9 = arrayList6;
                xj6 xj6Var23 = xj6Var15;
                xj6 xj6Var24 = xj6Var21;
                xj6 xj6Var25 = xj6Var20;
                if (z8 || z4 || jArr2[0] == -1 || b4 != 0) {
                    xj6Var = xj6Var25;
                    jmdVar2 = jmdVar4;
                    xj6Var2 = xj6Var16;
                    sparseArray2 = sparseArray;
                    a9cVar = a9cVar3;
                    b = z11 ? 1 : 0;
                    i5 = i18;
                    xj6Var3 = xj6Var24;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    xj6Var4 = xj6Var23;
                    z6 = true;
                } else {
                    int m = rd7Var.getUserConfig().m(i19);
                    z6 = true;
                    int size2 = jmdVar4.dialogs.size() - 1;
                    a9c a9cVar6 = null;
                    xj6 xj6Var26 = xj6Var16;
                    while (size2 >= 0 && a9cVar6 == null) {
                        krb krbVar = jmdVar4.dialogs.get(size2);
                        if (krbVar.pinned || krbVar.top_message == 0) {
                            i13 = m;
                            i14 = i19;
                        } else {
                            long n = pth.n(krbVar.peer);
                            i13 = m;
                            i14 = i19;
                            int i26 = 0;
                            xj6Var26 = xj6Var26;
                            while (i26 < jmdVar4.messages.size()) {
                                a9c a9cVar7 = jmdVar4.messages.get(i26);
                                int i27 = i26;
                                xj6Var11 = xj6Var26;
                                if (a9cVar7.id == krbVar.top_message && a9cVar7.date != 0 && n57.E0(a9cVar7) == n) {
                                    a9cVar6 = a9cVar7;
                                    break;
                                } else {
                                    i26 = i27 + 1;
                                    xj6Var26 = xj6Var11;
                                }
                            }
                        }
                        xj6Var11 = xj6Var26;
                        size2--;
                        m = i13;
                        i19 = i14;
                        xj6Var26 = xj6Var11;
                    }
                    int i28 = m;
                    int i29 = i19;
                    xj6 xj6Var27 = xj6Var26;
                    a9c a9cVar8 = a9cVar6 == null ? a9cVar3 : a9cVar6;
                    if (a9cVar8 == null || a9cVar8.id == jArr2[0]) {
                        SparseArray sparseArray6 = sparseArray;
                        jmdVar3 = jmdVar4;
                        i8 = Integer.MAX_VALUE;
                        a9cVar = a9cVar3;
                        b3 = z11 ? 1 : 0;
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                        i9 = i28;
                        i10 = 0;
                        sparseArray4 = sparseArray6;
                        j4 = 0;
                    } else {
                        int size3 = jmdVar4.dialogs.size() + i28;
                        int i30 = a9cVar8.id;
                        int i31 = a9cVar8.date;
                        ylc ylcVar2 = a9cVar8.peer_id;
                        long j11 = ylcVar2.channel_id;
                        if (j11 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= jmdVar4.chats.size()) {
                                    i12 = size3;
                                    j7 = 0;
                                    break;
                                }
                                jlb jlbVar5 = jmdVar4.chats.get(i32);
                                int i33 = i32;
                                i12 = size3;
                                if (jlbVar5.id == j11) {
                                    j7 = jlbVar5.access_hash;
                                    break;
                                } else {
                                    i32 = i33 + 1;
                                    size3 = i12;
                                }
                            }
                            jmdVar3 = jmdVar4;
                            sparseArray4 = sparseArray;
                            a9cVar = a9cVar3;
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
                            long j13 = ylcVar2.chat_id;
                            if (j13 != 0) {
                                int i34 = 0;
                                while (true) {
                                    if (i34 >= jmdVar4.chats.size()) {
                                        i11 = i30;
                                        sparseArray5 = sparseArray;
                                        j6 = 0;
                                        break;
                                    }
                                    jlb jlbVar6 = jmdVar4.chats.get(i34);
                                    i11 = i30;
                                    sparseArray5 = sparseArray;
                                    if (jlbVar6.id == j13) {
                                        j6 = jlbVar6.access_hash;
                                        break;
                                    } else {
                                        i34++;
                                        sparseArray = sparseArray5;
                                        i30 = i11;
                                    }
                                }
                                jmdVar3 = jmdVar4;
                                i10 = i31;
                                sparseArray4 = sparseArray5;
                                a9cVar = a9cVar3;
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
                                long j15 = ylcVar2.user_id;
                                if (j15 != 0) {
                                    int i36 = 0;
                                    while (true) {
                                        if (i36 >= jmdVar4.users.size()) {
                                            j5 = 0;
                                            break;
                                        }
                                        w8d w8dVar2 = jmdVar4.users.get(i36);
                                        if (w8dVar2.id == j15) {
                                            j5 = w8dVar2.access_hash;
                                            break;
                                        }
                                        i36++;
                                    }
                                    jmdVar3 = jmdVar4;
                                    sparseArray4 = sparseArray7;
                                    a9cVar = a9cVar3;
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
                                    jmdVar3 = jmdVar4;
                                    i10 = i31;
                                    sparseArray4 = sparseArray7;
                                    a9cVar = a9cVar3;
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
                    xj6Var = xj6Var25;
                    i5 = i18;
                    b = b3;
                    sparseArray2 = sparseArray4;
                    xj6Var3 = xj6Var24;
                    xj6Var2 = xj6Var27;
                    concurrentHashMap = concurrentHashMap8;
                    concurrentHashMap2 = concurrentHashMap9;
                    xj6Var4 = xj6Var23;
                    jmdVar2 = jmdVar3;
                    rd7Var.getUserConfig().w(i29, i8, i10, j, j4, j2, j3);
                    i19 = i29;
                    rd7Var.getUserConfig().y(i19, i9);
                    rd7Var.getUserConfig().u(false);
                }
                final ArrayList arrayList10 = new ArrayList();
                final jmd jmdVar5 = jmdVar2;
                int i37 = 0;
                while (i37 < jmdVar5.dialogs.size()) {
                    krb krbVar2 = jmdVar5.dialogs.get(i37);
                    pth.w(krbVar2);
                    long j17 = krbVar2.id;
                    if (j17 == 0) {
                        i6 = i19;
                        concurrentHashMap5 = concurrentHashMap2;
                        b2 = b;
                        xj6Var10 = xj6Var4;
                        xj6Var8 = xj6Var2;
                        xj6Var9 = xj6Var3;
                        sparseArray3 = sparseArray2;
                    } else {
                        sparseArray3 = sparseArray2;
                        if (pth.B(j17) && sparseArray3 != null && sparseArray3.get((int) (krbVar2.id & 4294967295L)) == null) {
                            i6 = i19;
                            concurrentHashMap5 = concurrentHashMap2;
                            b2 = b;
                            xj6Var10 = xj6Var4;
                            xj6Var8 = xj6Var2;
                            xj6Var9 = xj6Var3;
                        } else {
                            long j18 = rd7Var.x2;
                            if (j18 != 0 && j18 == krbVar2.id) {
                                rd7Var.v2 = krbVar2;
                            }
                            if (krbVar2.last_message_date == 0) {
                                xj6Var8 = xj6Var2;
                                ArrayList arrayList11 = (ArrayList) xj6Var8.f(krbVar2.id);
                                if (arrayList11 != null) {
                                    int i38 = Integer.MIN_VALUE;
                                    for (int i39 = 0; i39 < arrayList11.size(); i39++) {
                                        n57 n57Var3 = (n57) arrayList11.get(i39);
                                        if (n57Var3 != null && (a9cVar2 = n57Var3.k) != null && (i7 = a9cVar2.date) > i38) {
                                            i38 = i7;
                                        }
                                    }
                                    if (i38 > Integer.MIN_VALUE) {
                                        krbVar2.last_message_date = i38;
                                    }
                                }
                            } else {
                                xj6Var8 = xj6Var2;
                            }
                            boolean x = pth.x(krbVar2);
                            long j19 = krbVar2.id;
                            if (x) {
                                xj6Var9 = xj6Var3;
                                jlb jlbVar7 = (jlb) xj6Var9.f(-j19);
                                if (jlbVar7 != null) {
                                    z7 = jlbVar7.megagroup;
                                    if (lc2.r0(jlbVar7)) {
                                        long j20 = rd7Var.x2;
                                        i6 = i19;
                                        if (j20 != 0) {
                                        }
                                        concurrentHashMap5 = concurrentHashMap2;
                                        b2 = b;
                                        xj6Var10 = xj6Var4;
                                    } else {
                                        i6 = i19;
                                    }
                                } else {
                                    i6 = i19;
                                    z7 = z6;
                                }
                                rd7Var.U0.put(-krbVar2.id, krbVar2.pts);
                                xj6Var10 = xj6Var4;
                                xj6Var10.k(krbVar2.id, krbVar2);
                                byte b6 = b;
                                if (z7 && b4 == b6 && ((krbVar2.read_outbox_max_id == 0 || krbVar2.read_inbox_max_id == 0) && krbVar2.top_message != 0)) {
                                    arrayList10.add(krbVar2);
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                Integer num = (Integer) concurrentHashMap5.get(Long.valueOf(krbVar2.id));
                                b2 = b6;
                                concurrentHashMap5.put(Long.valueOf(krbVar2.id), Integer.valueOf(Math.max((num != null ? 0 : num).intValue(), krbVar2.read_inbox_max_id)));
                                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar2.id));
                                concurrentHashMap.put(Long.valueOf(krbVar2.id), Integer.valueOf(Math.max((num2 != null ? 0 : num2).intValue(), krbVar2.read_outbox_max_id)));
                            } else {
                                i6 = i19;
                                xj6Var9 = xj6Var3;
                                if (!pth.y(j19) || (jlbVar = (jlb) xj6Var9.f(-krbVar2.id)) == null || (jlbVar.migrated_to == null && !lc2.r0(jlbVar))) {
                                    z7 = z6;
                                    xj6Var10 = xj6Var4;
                                    xj6Var10.k(krbVar2.id, krbVar2);
                                    byte b62 = b;
                                    if (z7) {
                                        arrayList10.add(krbVar2);
                                    }
                                    concurrentHashMap5 = concurrentHashMap2;
                                    Integer num3 = (Integer) concurrentHashMap5.get(Long.valueOf(krbVar2.id));
                                    b2 = b62;
                                    concurrentHashMap5.put(Long.valueOf(krbVar2.id), Integer.valueOf(Math.max((num3 != null ? 0 : num3).intValue(), krbVar2.read_inbox_max_id)));
                                    Integer num22 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar2.id));
                                    concurrentHashMap.put(Long.valueOf(krbVar2.id), Integer.valueOf(Math.max((num22 != null ? 0 : num22).intValue(), krbVar2.read_outbox_max_id)));
                                }
                                concurrentHashMap5 = concurrentHashMap2;
                                b2 = b;
                                xj6Var10 = xj6Var4;
                            }
                        }
                    }
                    i37++;
                    concurrentHashMap2 = concurrentHashMap5;
                    xj6Var2 = xj6Var8;
                    sparseArray2 = sparseArray3;
                    xj6Var4 = xj6Var10;
                    xj6Var3 = xj6Var9;
                    i19 = i6;
                    b = b2;
                }
                final int i40 = i19;
                ConcurrentHashMap concurrentHashMap10 = concurrentHashMap2;
                final xj6 xj6Var28 = xj6Var4;
                xj6 xj6Var29 = xj6Var2;
                final xj6 xj6Var30 = xj6Var3;
                if (z12) {
                    xj6Var5 = xj6Var29;
                } else {
                    uo5.T(jmdVar5.messages);
                    int i41 = 0;
                    while (i41 < jmdVar5.messages.size()) {
                        a9c a9cVar9 = jmdVar5.messages.get(i41);
                        b9c b9cVar = a9cVar9.action;
                        if (b9cVar instanceof r9c) {
                            xj6Var6 = xj6Var;
                            w8d w8dVar3 = (w8d) xj6Var6.f(b9cVar.user_id);
                            if (w8dVar3 != null && w8dVar3.bot) {
                                a9cVar9.reply_markup = new wqc();
                                a9cVar9.flags |= 64;
                            }
                        } else {
                            xj6Var6 = xj6Var;
                        }
                        b9c b9cVar2 = a9cVar9.action;
                        if ((b9cVar2 instanceof z9c) || (b9cVar2 instanceof j9c)) {
                            concurrentHashMap3 = concurrentHashMap10;
                            xj6Var7 = xj6Var29;
                            xj6Var = xj6Var6;
                            a9cVar9.unread = false;
                            a9cVar9.media_unread = false;
                        } else {
                            if (a9cVar9.out) {
                                concurrentHashMap3 = concurrentHashMap10;
                                concurrentHashMap4 = concurrentHashMap;
                            } else {
                                concurrentHashMap4 = concurrentHashMap10;
                                concurrentHashMap3 = concurrentHashMap4;
                            }
                            Integer num4 = (Integer) concurrentHashMap4.get(Long.valueOf(a9cVar9.dialog_id));
                            if (num4 == null) {
                                xj6Var7 = xj6Var29;
                                xj6Var = xj6Var6;
                                num4 = Integer.valueOf(rd7Var.getMessagesStorage().W(a9cVar9.dialog_id, a9cVar9.out));
                                concurrentHashMap4.put(Long.valueOf(a9cVar9.dialog_id), num4);
                            } else {
                                xj6Var7 = xj6Var29;
                                xj6Var = xj6Var6;
                            }
                            a9cVar9.unread = num4.intValue() < a9cVar9.id ? z6 : false;
                        }
                        i41++;
                        xj6Var29 = xj6Var7;
                        concurrentHashMap10 = concurrentHashMap3;
                    }
                    xj6Var5 = xj6Var29;
                    rd7Var.getMessagesStorage().j1(jmdVar5, b4 == rd7Var.N4 ? 3 : 0);
                }
                if (b4 == rd7Var.M4) {
                    jlb jlbVar8 = jmdVar5.chats.get(0);
                    rd7Var.K0(jlbVar8.id);
                    pm.h3(new u87(rd7Var, jlbVar8, (byte) 2));
                }
                final boolean z13 = z4;
                final boolean z14 = z12;
                final a9c a9cVar10 = a9cVar;
                final xj6 xj6Var31 = xj6Var5;
                final int i42 = i5;
                pm.h3(new Runnable() { // from class: eb7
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
                        jmd jmdVar6;
                        long j21;
                        rd7 rd7Var2;
                        long j22;
                        ArrayList arrayList12;
                        rd7 rd7Var3;
                        r2c x2cVar;
                        SparseBooleanArray sparseBooleanArray2;
                        int i45;
                        int i46;
                        jmd jmdVar7;
                        int i47;
                        xj6 xj6Var32;
                        ArrayList arrayList13;
                        byte b9;
                        xj6 xj6Var33;
                        xj6 xj6Var34;
                        int i48;
                        int i49;
                        int i50;
                        ArrayList arrayList14;
                        int i51;
                        int i52;
                        xj6 xj6Var35;
                        rd7 rd7Var4 = rd7.this;
                        SparseBooleanArray sparseBooleanArray3 = rd7Var4.a2;
                        byte b10 = rd7Var4.M4;
                        byte b11 = rd7Var4.N4;
                        SparseBooleanArray sparseBooleanArray4 = rd7Var4.Z1;
                        xj6 xj6Var36 = rd7Var4.X;
                        ArrayList arrayList15 = rd7Var4.y;
                        xj6 xj6Var37 = rd7Var4.Y;
                        SparseArray sparseArray8 = rd7Var4.a0;
                        xj6 xj6Var38 = rd7Var4.W;
                        fcf fcfVar = rd7Var4.o4;
                        byte b12 = b4;
                        if (b12 == 4) {
                            rd7Var4.S = true;
                        } else {
                            a9c a9cVar11 = a9cVar10;
                            if (a9cVar11 != null) {
                                rd7Var4.R = Math.min(rd7Var4.R, a9cVar11.date);
                            } else {
                                rd7Var4.R = TLObject.FLAG_31;
                            }
                        }
                        boolean z16 = z14;
                        jmd jmdVar8 = jmdVar5;
                        if (!z16) {
                            rd7Var4.n(jmdVar8.dialogs);
                            rd7Var4.getMediaDataController().N0();
                        }
                        rd7Var4.o4(jmdVar8.users, z16);
                        rd7Var4.h4(jmdVar8.chats, z16);
                        ArrayList arrayList16 = arrayList4;
                        if (arrayList16 != null) {
                            int i53 = 0;
                            while (i53 < arrayList16.size()) {
                                SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                                long j23 = ((x8d) arrayList16.get(i53)).id;
                                rd7Var4.g1.k(j23, (x8d) arrayList16.get(i53));
                                fcfVar.X(j23);
                                i53++;
                                sparseBooleanArray4 = sparseBooleanArray5;
                                xj6Var37 = xj6Var37;
                                arrayList16 = arrayList16;
                            }
                        }
                        SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                        xj6 xj6Var39 = xj6Var37;
                        ArrayList arrayList17 = arrayList9;
                        if (arrayList17 != null) {
                            for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                                eub eubVar2 = (eub) arrayList17.get(i54);
                                if (eubVar2 instanceof fub) {
                                    int i55 = eubVar2.layer;
                                    Typeface typeface = pm.a;
                                    if ((i55 & 65535) < 151) {
                                        rd7Var4.getSecretChatHelper().w(eubVar2, null);
                                    }
                                }
                                rd7Var4.k4(eubVar2, true);
                            }
                        }
                        boolean z17 = z13;
                        int i56 = i40;
                        if (!z17 && b12 != b11 && b12 != b10 && b12 != 4) {
                            rd7Var4.Y1.put(i56, false);
                        }
                        rd7Var4.W1 = true;
                        int i57 = (!z17 || arrayList15.isEmpty()) ? 0 : ((krb) b50.g(1, arrayList15)).last_message_date;
                        int i58 = 0;
                        int i59 = 0;
                        boolean z18 = false;
                        while (true) {
                            xj6 xj6Var40 = xj6Var28;
                            i43 = i58;
                            b7 = b10;
                            b8 = b11;
                            if (i59 >= xj6Var40.m()) {
                                break;
                            }
                            long j24 = xj6Var40.j(i59);
                            krb krbVar3 = (krb) xj6Var40.n(i59);
                            krb krbVar4 = (krb) xj6Var38.f(j24);
                            if (!z17 || krbVar4 == null) {
                                i45 = i59;
                            } else {
                                i45 = i59;
                                krbVar4.folder_id = krbVar3.folder_id;
                            }
                            if (!z17 || i57 == 0 || krbVar3.last_message_date >= i57) {
                                if (z16) {
                                    i46 = i57;
                                    jmdVar7 = jmdVar8;
                                } else {
                                    jmdVar7 = jmdVar8;
                                    i46 = i57;
                                    rd7Var4.getMediaDataController().D1(krbVar3.id, 0L, krbVar3.draft);
                                    if (krbVar3.draft instanceof zsb) {
                                        rd7Var4.getMediaDataController().V1(krbVar3.id, 0L, krbVar3.draft, null, false);
                                    }
                                }
                                int i60 = krbVar3.folder_id != i56 ? i43 + 1 : i43;
                                ArrayList arrayList18 = (ArrayList) xj6Var31.f(krbVar3.id);
                                if (krbVar4 == null) {
                                    xj6Var38.k(j24, krbVar3);
                                    xj6Var36.k(j24, arrayList18);
                                    if (arrayList18 != null) {
                                        int i61 = 0;
                                        while (i61 < arrayList18.size()) {
                                            n57 n57Var4 = (n57) arrayList18.get(i61);
                                            if (n57Var4 != null && n57Var4.k.peer_id.channel_id == 0) {
                                                sparseArray8.put(n57Var4.j1(), n57Var4);
                                                long j25 = n57Var4.k.random_id;
                                                if (j25 != 0) {
                                                    i52 = i56;
                                                    xj6Var35 = xj6Var39;
                                                    xj6Var35.k(j25, n57Var4);
                                                    i61++;
                                                    xj6Var39 = xj6Var35;
                                                    i56 = i52;
                                                }
                                            }
                                            i52 = i56;
                                            xj6Var35 = xj6Var39;
                                            i61++;
                                            xj6Var39 = xj6Var35;
                                            i56 = i52;
                                        }
                                    }
                                    i47 = i56;
                                    xj6Var32 = xj6Var39;
                                    if (fcfVar.z(j24)) {
                                        fcfVar.g(j24);
                                    }
                                    xj6Var33 = xj6Var36;
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    i58 = i60;
                                    z18 = true;
                                } else {
                                    i47 = i56;
                                    xj6Var32 = xj6Var39;
                                    if (!z16) {
                                        krbVar4.notify_settings = krbVar3.notify_settings;
                                    }
                                    krbVar4.pinned = krbVar3.pinned;
                                    krbVar4.pinnedNum = krbVar3.pinnedNum;
                                    ArrayList arrayList19 = (ArrayList) xj6Var36.f(j24);
                                    int i62 = 0;
                                    while (arrayList19 != null) {
                                        b9 = b12;
                                        if (i62 < arrayList19.size()) {
                                            if (arrayList19.get(i62) == null || !((n57) arrayList19.get(i62)).Z) {
                                                i62++;
                                                b12 = b9;
                                            }
                                        } else if (krbVar4.top_message <= 0) {
                                            xj6Var38.k(j24, krbVar3);
                                            xj6Var36.k(j24, arrayList18);
                                            int i63 = 0;
                                            while (i63 < arrayList19.size()) {
                                                n57 n57Var5 = (n57) arrayList19.get(i63);
                                                if (n57Var5 == null) {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                } else {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                    if (n57Var5.k.peer_id.channel_id == 0) {
                                                        sparseArray8.remove(n57Var5.j1());
                                                    }
                                                    long j26 = n57Var5.k.random_id;
                                                    if (j26 != 0) {
                                                        xj6Var32.l(j26);
                                                    }
                                                }
                                                i63 = i51 + 1;
                                                arrayList15 = arrayList14;
                                            }
                                            arrayList13 = arrayList15;
                                            if (arrayList18 != null) {
                                                int i64 = 0;
                                                while (i64 < arrayList18.size()) {
                                                    n57 n57Var6 = (n57) arrayList18.get(i64);
                                                    if (n57Var6 == null || n57Var6.k.peer_id.channel_id != 0) {
                                                        i49 = i64;
                                                    } else {
                                                        int i65 = 0;
                                                        while (true) {
                                                            if (i65 >= arrayList19.size()) {
                                                                i49 = i64;
                                                                break;
                                                            }
                                                            n57 n57Var7 = (n57) arrayList19.get(i65);
                                                            i49 = i64;
                                                            if (n57Var7 != null) {
                                                                i50 = i65;
                                                                if (n57Var7.j1() == n57Var6.j1()) {
                                                                    n57Var6.Z = n57Var7.Z;
                                                                    break;
                                                                }
                                                            } else {
                                                                i50 = i65;
                                                            }
                                                            i65 = i50 + 1;
                                                            i64 = i49;
                                                        }
                                                        sparseArray8.put(n57Var6.j1(), n57Var6);
                                                        long j27 = n57Var6.k.random_id;
                                                        if (j27 != 0) {
                                                            xj6Var32.k(j27, n57Var6);
                                                        }
                                                    }
                                                    i64 = i49 + 1;
                                                }
                                            }
                                            if (fcfVar.z(j24)) {
                                                fcfVar.g(j24);
                                            }
                                            xj6Var33 = xj6Var36;
                                            i58 = i60;
                                        }
                                        arrayList13 = arrayList15;
                                        break;
                                    }
                                    arrayList13 = arrayList15;
                                    b9 = b12;
                                    if (krbVar3.top_message < krbVar4.top_message) {
                                        if ((arrayList19 == null) == (arrayList18 == null)) {
                                            if (arrayList19 != null) {
                                                if (arrayList18 != null) {
                                                }
                                            }
                                            xj6Var33 = xj6Var36;
                                            i58 = i60;
                                        }
                                    }
                                    xj6Var38.k(j24, krbVar3);
                                    xj6Var36.k(j24, arrayList18);
                                    if (arrayList19 != null) {
                                        for (int i66 = 0; i66 < arrayList19.size(); i66++) {
                                            n57 n57Var8 = (n57) arrayList19.get(i66);
                                            if (n57Var8 != null) {
                                                if (n57Var8.k.peer_id.channel_id == 0) {
                                                    sparseArray8.remove(n57Var8.j1());
                                                }
                                                long j28 = n57Var8.k.random_id;
                                                if (j28 != 0) {
                                                    xj6Var32.l(j28);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList18 != null) {
                                        int i67 = 0;
                                        while (i67 < arrayList18.size()) {
                                            n57 n57Var9 = (n57) arrayList18.get(i67);
                                            if (n57Var9 == null || n57Var9.k.peer_id.channel_id != 0) {
                                                xj6Var34 = xj6Var36;
                                                i48 = i67;
                                            } else {
                                                int i68 = 0;
                                                while (arrayList19 != null && i68 < arrayList19.size()) {
                                                    n57 n57Var10 = (n57) arrayList19.get(i68);
                                                    xj6Var34 = xj6Var36;
                                                    if (n57Var10 != null) {
                                                        i48 = i67;
                                                        if (n57Var10.j1() == n57Var9.j1()) {
                                                            n57Var9.Z = n57Var10.Z;
                                                            break;
                                                        }
                                                    } else {
                                                        i48 = i67;
                                                    }
                                                    i68++;
                                                    xj6Var36 = xj6Var34;
                                                    i67 = i48;
                                                }
                                                xj6Var34 = xj6Var36;
                                                i48 = i67;
                                                sparseArray8.put(n57Var9.j1(), n57Var9);
                                                long j29 = n57Var9.k.random_id;
                                                if (j29 != 0) {
                                                    xj6Var32.k(j29, n57Var9);
                                                }
                                            }
                                            i67 = i48 + 1;
                                            xj6Var36 = xj6Var34;
                                        }
                                    }
                                    xj6Var33 = xj6Var36;
                                    if (fcfVar.z(j24)) {
                                        fcfVar.g(j24);
                                    }
                                    i58 = i60;
                                }
                            } else {
                                i47 = i56;
                                xj6Var33 = xj6Var36;
                                i46 = i57;
                                jmdVar7 = jmdVar8;
                                xj6Var32 = xj6Var39;
                                i58 = i43;
                                arrayList13 = arrayList15;
                                b9 = b12;
                            }
                            i59 = i45 + 1;
                            arrayList15 = arrayList13;
                            b12 = b9;
                            b10 = b7;
                            b11 = b8;
                            xj6Var36 = xj6Var33;
                            jmdVar8 = jmdVar7;
                            i57 = i46;
                            xj6Var39 = xj6Var32;
                            i56 = i47;
                        }
                        int i69 = i56;
                        byte b13 = b12;
                        jmd jmdVar9 = jmdVar8;
                        long j30 = 0;
                        ArrayList arrayList20 = arrayList15;
                        arrayList20.clear();
                        int m2 = xj6Var38.m();
                        for (int i70 = 0; i70 < m2; i70++) {
                            krb krbVar5 = (krb) xj6Var38.n(i70);
                            if (rd7Var4.z0.h(krbVar5.id) < 0) {
                                arrayList20.add(krbVar5);
                            }
                        }
                        rd7Var4.m5(z17 ? xj6Var30 : null);
                        xj6 xj6Var41 = rd7Var4.getMediaDataController().x1;
                        int m3 = xj6Var41.m();
                        int i71 = 0;
                        while (i71 < m3) {
                            long j31 = j30;
                            ysb ysbVar = (ysb) ((xj6) xj6Var41.n(i71)).f(j31);
                            if (ysbVar != null) {
                                rd7Var4.j4(xj6Var41.j(i71), ysbVar);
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
                            jmdVar6 = jmdVar9;
                        } else {
                            jmdVar6 = jmdVar9;
                            z15 = z19;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            sparseBooleanArray.put(i44, (jmdVar6.dialogs.size() == 0 || jmdVar6.dialogs.size() != i72) && b13 == 0);
                            if (i43 > 0 && i43 < 20 && i44 == 0) {
                                sparseBooleanArray.put(1, true);
                                if (rd7Var4.getUserConfig().g(i44)[0] == 2147483647L) {
                                    sparseBooleanArray2 = sparseBooleanArray3;
                                    sparseBooleanArray2.put(1, true);
                                    if (!z15) {
                                        sparseBooleanArray2.put(i44, (jmdVar6.dialogs.size() == 0 || jmdVar6.dialogs.size() != i72) && b13 == 0);
                                    }
                                }
                            }
                            sparseBooleanArray2 = sparseBooleanArray3;
                            if (!z15) {
                            }
                        }
                        int m4 = rd7Var4.getUserConfig().m(i44);
                        long[] g2 = rd7Var4.getUserConfig().g(i44);
                        if (!z15 && !z17 && m4 < 400) {
                            long j33 = g2[0];
                            if (j33 != -1 && j33 != 2147483647L) {
                                j21 = j32;
                                rd7Var4.g3(i44, 0, 100, false, null);
                                rd7Var4.getNotificationCenter().k(jq7.r, new Object[0]);
                                if (!z17) {
                                    rd7Var4.getUserConfig().N = i42;
                                    rd7Var4.getUserConfig().u(false);
                                    rd7Var4.c2 = false;
                                    rd7Var4.getNotificationCenter().k(jq7.R0, new Object[0]);
                                } else if (!z18 && b13 == rd7Var4.L4 && sparseBooleanArray.get(i44)) {
                                    rd7Var4.g3(i44, 0, i72, false, null);
                                }
                                int i73 = rd7Var4.getUserConfig().N;
                                int i74 = rd7Var4.getUserConfig().O;
                                long j34 = rd7Var4.getUserConfig().P;
                                long j35 = rd7Var4.getUserConfig().Q;
                                long j36 = rd7Var4.getUserConfig().R;
                                long j37 = rd7Var4.getUserConfig().S;
                                if (!rd7Var4.c2 || i73 == -1) {
                                    rd7Var2 = rd7Var4;
                                    j22 = j21;
                                } else {
                                    rd7Var4.c2 = true;
                                    j22 = j21;
                                    bae baeVar = new bae();
                                    baeVar.exclude_pinned = true;
                                    baeVar.limit = 100;
                                    baeVar.offset_id = i73;
                                    baeVar.offset_date = i74;
                                    if (i21.a) {
                                        StringBuilder m5 = dja.m(i73, "start migrate with id ", " date ");
                                        rd7Var3 = rd7Var4;
                                        m5.append(md6.D0().y0().format(i74 * 1000));
                                        xc4.b(m5.toString());
                                    } else {
                                        rd7Var3 = rd7Var4;
                                    }
                                    if (i73 == 0) {
                                        baeVar.offset_peer = new z2c();
                                    } else {
                                        if (j36 != j22) {
                                            x2cVar = new t2c();
                                            baeVar.offset_peer = x2cVar;
                                            x2cVar.channel_id = j36;
                                        } else if (j34 != j22) {
                                            x2cVar = new b3c();
                                            baeVar.offset_peer = x2cVar;
                                            x2cVar.user_id = j34;
                                        } else {
                                            x2cVar = new x2c();
                                            baeVar.offset_peer = x2cVar;
                                            x2cVar.chat_id = j35;
                                        }
                                        x2cVar.access_hash = j37;
                                    }
                                    rd7Var2 = rd7Var3;
                                    rd7Var3.getConnectionsManager().sendRequest(baeVar, new v87(rd7Var2, i73, (byte) 2));
                                }
                                arrayList12 = arrayList10;
                                if (!arrayList12.isEmpty()) {
                                    rd7Var2.r4(arrayList12, j22);
                                }
                                if (!rd7Var2.b2 && !rd7Var2.getUserConfig().x) {
                                    rd7Var2.b2 = true;
                                    rd7Var2.getConnectionsManager().sendRequest(new aae(), new w77(rd7Var2, (byte) 17));
                                }
                                if (jmdVar6.dialogs == null) {
                                    for (int i75 = 0; i75 < jmdVar6.dialogs.size(); i75++) {
                                        long j38 = jmdVar6.dialogs.get(i75).id;
                                        if (rd7Var2.z2(j38) || rd7Var2.G2(j38)) {
                                            rd7Var2.m4.o(0, -j38, true);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j21 = j32;
                        rd7Var4.getNotificationCenter().k(jq7.r, new Object[0]);
                        if (!z17) {
                        }
                        int i732 = rd7Var4.getUserConfig().N;
                        int i742 = rd7Var4.getUserConfig().O;
                        long j342 = rd7Var4.getUserConfig().P;
                        long j352 = rd7Var4.getUserConfig().Q;
                        long j362 = rd7Var4.getUserConfig().R;
                        long j372 = rd7Var4.getUserConfig().S;
                        if (rd7Var4.c2) {
                        }
                        rd7Var2 = rd7Var4;
                        j22 = j21;
                        arrayList12 = arrayList10;
                        if (!arrayList12.isEmpty()) {
                        }
                        if (!rd7Var2.b2) {
                            rd7Var2.b2 = true;
                            rd7Var2.getConnectionsManager().sendRequest(new aae(), new w77(rd7Var2, (byte) 17));
                        }
                        if (jmdVar6.dialogs == null) {
                        }
                    }
                });
            }
        });
    }

    public final void Y4(long j, int i, ArrayList arrayList, int i2, Boolean bool, h82 h82Var, g82 g82Var) {
        mfe mfeVar = new mfe();
        mfeVar.peer = n1(-j);
        if (i == 2 || arrayList.isEmpty()) {
            mfeVar.available_reactions = new hob();
        } else if (i == 0) {
            mfeVar.available_reactions = new gob();
        } else {
            iob iobVar = new iob();
            mfeVar.available_reactions = iobVar;
            iobVar.reactions.addAll(arrayList);
        }
        if (bool != null) {
            mfeVar.flags |= 2;
            mfeVar.paid_enabled = bool.booleanValue();
        }
        mfeVar.flags |= 1;
        mfeVar.reactions_limit = i2;
        getConnectionsManager().sendRequest(mfeVar, new hr2(this, j, mfeVar, g82Var, h82Var, (byte) 1));
        nlb P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof olb) {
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

    public final void Z(ArrayList arrayList, ArrayList arrayList2, eub eubVar, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2, boolean z3, int i3) {
        int i4;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        long B;
        i8e i8eVar;
        boolean z4;
        NativeByteBuffer nativeByteBuffer3;
        long B2;
        j2e j2eVar;
        boolean z6;
        NativeByteBuffer nativeByteBuffer4;
        long B3;
        n8e n8eVar;
        boolean z7;
        NativeByteBuffer nativeByteBuffer5;
        long B4;
        r8e r8eVar;
        long j4;
        ArrayList<Integer> arrayList4;
        char c;
        char c2;
        long j5 = j;
        boolean z8 = i == 1;
        char c3 = 5;
        boolean z9 = i == 5;
        boolean z10 = i == 9;
        if ((arrayList == null || arrayList.isEmpty()) && j2 == 0) {
            return;
        }
        if (j2 == 0) {
            if (j5 == 0 || !pth.y(j5)) {
                j4 = 0;
            } else {
                jlb O0 = O0(Long.valueOf(-j5));
                j4 = lc2.T(O0) ? O0.id : 0L;
            }
            if (z2) {
                arrayList4 = null;
            } else {
                ArrayList<Integer> arrayList5 = new ArrayList<>();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Integer num = (Integer) arrayList.get(i5);
                    if (num.intValue() > 0) {
                        arrayList5.add(num);
                    }
                }
                arrayList4 = arrayList5;
            }
            if (z8) {
                getMessagesStorage().U0(j5, arrayList, true, false, 1, 0);
                j5 = j;
                i4 = i2;
                c = 5;
            } else if (z9) {
                if (i == 5) {
                    p29 f = p29.f(this.currentAccount);
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        Integer num2 = (Integer) obj;
                        num2.getClass();
                        ArrayList arrayList6 = f.c;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList6.size()) {
                                c2 = c3;
                                break;
                            }
                            o29 o29Var = (o29) arrayList6.get(i7);
                            c2 = c3;
                            if (o29Var.h.contains(num2)) {
                                o29Var.h.remove(num2);
                                if (o29Var.a() <= 0) {
                                    arrayList6.remove(o29Var);
                                }
                                jq7.f(f.a).k(jq7.H1, new Object[0]);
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
                if (z10) {
                    j5 = j;
                    i4 = i2;
                    getMessagesStorage().U0(j5, arrayList, true, false, 9, i4);
                } else {
                    if (j4 == 0) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            n57 n57Var = (n57) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                            if (n57Var != null) {
                                n57Var.Z = true;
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
                    jq7 notificationCenter = getNotificationCenter();
                    Long valueOf = Long.valueOf(j3);
                    Boolean valueOf2 = Boolean.valueOf(z8);
                    Boolean valueOf3 = Boolean.valueOf(z3);
                    Integer valueOf4 = Integer.valueOf(i3);
                    Object[] objArr = new Object[6];
                    objArr[0] = arrayList;
                    objArr[1] = valueOf;
                    objArr[2] = valueOf2;
                    objArr[3] = Boolean.FALSE;
                    objArr[4] = valueOf3;
                    objArr[c] = valueOf4;
                    notificationCenter.k(jq7.v, objArr);
                    arrayList3 = arrayList4;
                }
            }
            j3 = j4;
            jq7 notificationCenter2 = getNotificationCenter();
            Long valueOf5 = Long.valueOf(j3);
            Boolean valueOf22 = Boolean.valueOf(z8);
            Boolean valueOf32 = Boolean.valueOf(z3);
            Integer valueOf42 = Integer.valueOf(i3);
            Object[] objArr2 = new Object[6];
            objArr2[0] = arrayList;
            objArr2[1] = valueOf5;
            objArr2[2] = valueOf22;
            objArr2[3] = Boolean.FALSE;
            objArr2[4] = valueOf32;
            objArr2[c] = valueOf42;
            notificationCenter2.k(jq7.v, objArr2);
            arrayList3 = arrayList4;
        } else {
            i4 = i2;
            j3 = tLMethod instanceof j2e ? ((j2e) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z8) {
            if (tLMethod instanceof r8e) {
                r8eVar = (r8e) tLMethod;
                B4 = j2;
            } else {
                r8e r8eVar2 = new r8e();
                r8eVar2.id = arrayList3;
                r8eVar2.peer = n1(j5);
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(r8eVar2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z7 = true;
                    nativeByteBuffer5 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(24);
                    nativeByteBuffer5.writeInt64(j5);
                    r8eVar2.serializeToStream(nativeByteBuffer5);
                } catch (Exception e2) {
                    e = e2;
                    z7 = true;
                    xc4.g(e, z7);
                    B4 = getMessagesStorage().B(nativeByteBuffer5);
                    r8eVar = r8eVar2;
                    getConnectionsManager().sendRequest(r8eVar, new z77(this, B4, (byte) 14));
                    return;
                }
                B4 = getMessagesStorage().B(nativeByteBuffer5);
                r8eVar = r8eVar2;
            }
            getConnectionsManager().sendRequest(r8eVar, new z77(this, B4, (byte) 14));
            return;
        }
        byte b = 16;
        if (z9) {
            if (tLMethod instanceof n8e) {
                n8eVar = (n8e) tLMethod;
                B3 = j2;
            } else {
                n8e n8eVar2 = new n8e();
                n8eVar2.id = new ArrayList<>();
                n8eVar2.id = arrayList3;
                n8eVar2.shortcut_id = i4;
                try {
                    nativeByteBuffer4 = new NativeByteBuffer(n8eVar2.getObjectSize() + 16);
                    try {
                        nativeByteBuffer4.writeInt32(jq7.n1);
                        nativeByteBuffer4.writeInt64(j5);
                        nativeByteBuffer4.writeInt32(i4);
                        n8eVar2.serializeToStream(nativeByteBuffer4);
                    } catch (Exception e3) {
                        e = e3;
                        z6 = true;
                        xc4.g(e, z6);
                        B3 = getMessagesStorage().B(nativeByteBuffer4);
                        n8eVar = n8eVar2;
                        getConnectionsManager().sendRequest(n8eVar, new z77(this, B3, (byte) 15));
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    z6 = true;
                    nativeByteBuffer4 = null;
                }
                B3 = getMessagesStorage().B(nativeByteBuffer4);
                n8eVar = n8eVar2;
            }
            getConnectionsManager().sendRequest(n8eVar, new z77(this, B3, (byte) 15));
            return;
        }
        if (j3 != 0) {
            if (tLMethod != null) {
                j2eVar = (j2e) tLMethod;
                B2 = j2;
            } else {
                j2e j2eVar2 = new j2e();
                j2eVar2.id = arrayList3;
                j2eVar2.channel = j1(j3);
                try {
                    nativeByteBuffer3 = new NativeByteBuffer(j2eVar2.getObjectSize() + 12);
                    try {
                        nativeByteBuffer3.writeInt32(24);
                        nativeByteBuffer3.writeInt64(j5);
                        j2eVar2.serializeToStream(nativeByteBuffer3);
                    } catch (Exception e5) {
                        e = e5;
                        z4 = true;
                        xc4.g(e, z4);
                        B2 = getMessagesStorage().B(nativeByteBuffer3);
                        j2eVar = j2eVar2;
                        getConnectionsManager().sendRequest(j2eVar, new k97(this, j3, B2, (byte) 1));
                        return;
                    }
                } catch (Exception e6) {
                    e = e6;
                    z4 = true;
                    nativeByteBuffer3 = null;
                }
                B2 = getMessagesStorage().B(nativeByteBuffer3);
                j2eVar = j2eVar2;
            }
            getConnectionsManager().sendRequest(j2eVar, new k97(this, j3, B2, (byte) 1));
            return;
        }
        if (arrayList2 == null || eubVar == null || arrayList2.isEmpty()) {
            nativeByteBuffer = null;
        } else {
            nativeByteBuffer = null;
            getSecretChatHelper().t(eubVar, arrayList2, null);
        }
        if (tLMethod instanceof i8e) {
            i8eVar = (i8e) tLMethod;
            B = j2;
        } else {
            i8e i8eVar2 = new i8e();
            i8eVar2.id = arrayList3;
            i8eVar2.revoke = z;
            try {
                nativeByteBuffer2 = new NativeByteBuffer(i8eVar2.getObjectSize() + 12);
            } catch (Exception e7) {
                e = e7;
                nativeByteBuffer2 = nativeByteBuffer;
            }
            try {
                nativeByteBuffer2.writeInt32(24);
                nativeByteBuffer2.writeInt64(j5);
                i8eVar2.serializeToStream(nativeByteBuffer2);
            } catch (Exception e8) {
                e = e8;
                xc4.g(e, true);
                B = getMessagesStorage().B(nativeByteBuffer2);
                i8eVar = i8eVar2;
                getConnectionsManager().sendRequest(i8eVar, new z77(this, B, b));
            }
            B = getMessagesStorage().B(nativeByteBuffer2);
            i8eVar = i8eVar2;
        }
        getConnectionsManager().sendRequest(i8eVar, new z77(this, B, b));
    }

    public final void Z0() {
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        int i = messagesStorage.r;
        hg7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        int i2 = messagesStorage2.n;
        hg7 messagesStorage3 = getMessagesStorage();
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
    /* JADX WARN: Removed duplicated region for block: B:227:0x0651 A[EDGE_INSN: B:227:0x0651->B:228:0x0651 BREAK  A[LOOP:5: B:172:0x0519->B:197:0x0645], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c A[LOOP:1: B:54:0x0144->B:56:0x014c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016a A[LOOP:2: B:59:0x0162->B:61:0x016a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0398  */
    /* JADX WARN: Type inference failed for: r10v12, types: [n57] */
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
    public final void Z3(final und undVar, final int i, long j, final long j2, final int i2, final int i3, final int i4, final boolean z, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final boolean z2, final int i11, long j3, final int i12, final boolean z3, final int i13, final boolean z4, final boolean z6, final yze yzeVar) {
        long j4;
        long j5;
        boolean z7;
        boolean z8;
        xj6 xj6Var;
        xj6 xj6Var2;
        int i14;
        int i15;
        yze yzeVar2;
        rd7 rd7Var;
        xj6 xj6Var3;
        xj6 xj6Var4;
        long j6;
        int size;
        long j7;
        long j8;
        int i16;
        xj6 xj6Var5;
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
        xj6 xj6Var6;
        xj6 xj6Var7;
        long j9;
        final long j10;
        long s;
        ArrayList<a9c> arrayList;
        rd7 rd7Var2 = this;
        und undVar2 = undVar;
        final long j11 = j;
        if (i21.a) {
            StringBuilder sb = new StringBuilder("processLoadedMessages size ");
            sb.append(undVar2.messages.size());
            sb.append(" in chat ");
            sb.append(j11);
            sb.append(" topic_id ");
            sb.append(j3);
            sb.append(" count ");
            j4 = 0;
            sr2.v(sb, i2, " max_id ", i3, " cache ");
            sb.append(z);
            sb.append(" guid ");
            sb.append(i5);
            sb.append(" load_type ");
            sr2.v(sb, i10, " last_message_id ", i7, " index ");
            sr2.v(sb, i12, " firstUnread ", i6, " unread_count ");
            sr2.v(sb, i8, " last_date ", i9, " queryFromServer ");
            sb.append(z3);
            sb.append(" isTopic ");
            sb.append(z6);
            sb.append(" mode ");
            b50.q(i11, sb);
        } else {
            j4 = 0;
        }
        xze d = yze.d(yzeVar, "processLoadedMessages");
        if (i11 == 0 && (arrayList = undVar2.messages) != null && !tm6.z("dialog_bar_replied", j11, rd7Var2.c4, false)) {
            int i20 = 0;
            while (true) {
                if (i20 >= arrayList.size()) {
                    break;
                }
                a9c a9cVar = arrayList.get(i20);
                if (a9cVar != null && a9cVar.out && !(a9cVar instanceof ogc) && a9cVar.peer_id != null && n57.E0(a9cVar) == j11) {
                    rd7Var2.x3(j11);
                    break;
                }
                i20++;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (undVar2 instanceof vnd) {
            long j12 = -j11;
            if (i11 == 0 && j3 == j4) {
                LongSparseIntArray longSparseIntArray = rd7Var2.U0;
                if (longSparseIntArray.get(j12) == 0 && rd7Var2.getMessagesStorage().Q(j12) == 0) {
                    longSparseIntArray.put(j12, undVar2.pts);
                    if (rd7Var2.w0.h(j12) < 0 || rd7Var2.v0.indexOfKey(j12) >= 0) {
                        j5 = j3;
                        z7 = true;
                        rd7Var2.K0(j12);
                    } else {
                        z7 = true;
                        j5 = j3;
                        L0(j12, 2, 0L, null);
                        rd7Var2 = this;
                    }
                    z8 = z7;
                    if (!z) {
                        uo5.T(undVar2.messages);
                    }
                    boolean z12 = (i4 == 0 || i3 != 0) ? false : z7;
                    xj6Var = new xj6();
                    xj6Var2 = new xj6();
                    for (i14 = 0; i14 < undVar2.users.size(); i14++) {
                        w8d w8dVar = undVar2.users.get(i14);
                        u0(j11, w8dVar, undVar2.messages);
                        xj6Var.k(w8dVar.id, w8dVar);
                    }
                    for (i15 = 0; i15 < undVar2.chats.size(); i15++) {
                        jlb jlbVar = undVar2.chats.get(i15);
                        u0(j11, jlbVar, undVar2.messages);
                        xj6Var2.k(jlbVar.id, jlbVar);
                    }
                    xj6 xj6Var8 = rd7Var2.L1;
                    xj6 xj6Var9 = rd7Var2.K1;
                    xj6 xj6Var10 = rd7Var2.J1;
                    xj6 xj6Var11 = rd7Var2.I1;
                    xj6 xj6Var12 = rd7Var2.H1;
                    boolean z13 = z12;
                    boolean z14 = i11 == 1 ? !(i11 != 5 ? i11 != 9 ? i11 != 3 ? i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) xj6Var8.g(j11, 0L)).longValue() <= 60000 && !(z && z6)) : i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) xj6Var9.g(j5, 0L)).longValue() <= 60000 && !z) : SystemClock.elapsedRealtime() - ((Long) xj6Var10.g(j11, 0L)).longValue() <= 60000 : SystemClock.elapsedRealtime() - ((Long) xj6Var11.g(j5, 0L)).longValue() <= 60000) : SystemClock.elapsedRealtime() - ((Long) xj6Var12.g(j11, 0L)).longValue() > 60000;
                    if (pth.B(j11) && z && z14) {
                        if (i11 == 1) {
                            xj6Var12.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 5) {
                            xj6Var11.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 9) {
                            xj6Var10.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 3) {
                            xj6Var9.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 0) {
                            xj6Var8.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i11 == 1) {
                            int size2 = undVar2.messages.size();
                            long j13 = 0;
                            for (int i21 = 0; i21 < size2; i21++) {
                                int i22 = undVar2.messages.get(i21).id;
                                if (i22 >= 0) {
                                    j13 = ut6.s(ut6.s(ut6.s(j13, i22), r6.edit_date), r6.date);
                                }
                            }
                            j10 = j13;
                            xj6Var7 = xj6Var;
                            j9 = 0;
                        } else if (i11 == 0 || i11 == 3) {
                            xj6Var7 = xj6Var;
                            j9 = 0;
                            int size3 = undVar2.messages.size();
                            long j14 = 0;
                            for (int i23 = 0; i23 < size3; i23++) {
                                a9c a9cVar2 = undVar2.messages.get(i23);
                                if (a9cVar2.id >= 0) {
                                    long s2 = ut6.s(ut6.s(j14, Math.abs(pth.n(a9cVar2.peer_id))), a9cVar2.id);
                                    if (a9cVar2.pinned) {
                                        s2 = ut6.s(s2, 1L);
                                    }
                                    int i24 = a9cVar2.date;
                                    if ((a9cVar2.flags & 32768) != 0) {
                                        i24 = a9cVar2.edit_date;
                                    }
                                    j14 = ut6.s(s2, i24);
                                }
                            }
                            j10 = j14;
                        } else if (i11 == 5) {
                            int size4 = undVar2.messages.size();
                            int i25 = 0;
                            long j15 = 0;
                            while (i25 < size4) {
                                a9c a9cVar3 = undVar2.messages.get(i25);
                                int i26 = a9cVar3.id;
                                xj6 xj6Var13 = xj6Var;
                                if (i26 < 0) {
                                    s = j15;
                                } else {
                                    long s3 = ut6.s(j15, i26);
                                    s = (a9cVar3.flags & 32768) != 0 ? ut6.s(s3, a9cVar3.edit_date) : ut6.s(s3, 0L);
                                }
                                i25++;
                                j15 = s;
                                xj6Var = xj6Var13;
                            }
                            xj6Var7 = xj6Var;
                            j9 = 0;
                            j10 = j15;
                        } else {
                            xj6Var7 = xj6Var;
                            j9 = 0;
                            j10 = 0;
                        }
                        xj6Var4 = xj6Var2;
                        j6 = j9;
                        xj6Var3 = xj6Var7;
                        final long j16 = j5;
                        Runnable runnable = new Runnable() { // from class: ya7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i27 = i10;
                                boolean z15 = z3;
                                int i28 = i6;
                                rd7.this.k3(j11, j2, false, i2, (i27 == 2 && z15) ? i28 : i3, i4, false, 0, i5, i27, i7, i11, j16, i12, i28, i8, i9, z15, i13, true, z4, z6, yzeVar, j10);
                            }
                        };
                        rd7Var = this;
                        j11 = j11;
                        yzeVar2 = yzeVar;
                        pm.h3(runnable);
                        undVar2 = undVar;
                        if (undVar2.messages.isEmpty()) {
                            return;
                        }
                    } else {
                        yzeVar2 = yzeVar;
                        rd7Var = rd7Var2;
                        xj6Var3 = xj6Var;
                        xj6Var4 = xj6Var2;
                        j6 = 0;
                    }
                    size = undVar2.messages.size();
                    if (z) {
                        Long valueOf = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap = rd7Var.U;
                        Integer num2 = (Integer) concurrentHashMap.get(valueOf);
                        if (num2 == null) {
                            z10 = false;
                            num2 = Integer.valueOf(rd7Var.getMessagesStorage().W(j11, false));
                            concurrentHashMap.put(Long.valueOf(j11), num2);
                        } else {
                            z10 = false;
                        }
                        Long valueOf2 = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap2 = rd7Var.V;
                        Integer num3 = (Integer) concurrentHashMap2.get(valueOf2);
                        if (num3 == null) {
                            z11 = true;
                            num3 = Integer.valueOf(rd7Var.getMessagesStorage().W(j11, true));
                            concurrentHashMap2.put(Long.valueOf(j11), num3);
                        } else {
                            z11 = true;
                        }
                        for (?? r5 = z10; r5 < size; r5++) {
                            a9c a9cVar4 = undVar2.messages.get(r5);
                            if (i11 == 0) {
                                b9c b9cVar = a9cVar4.action;
                                num = num2;
                                if (b9cVar instanceof r9c) {
                                    xj6Var6 = xj6Var3;
                                    w8d w8dVar2 = (w8d) xj6Var6.f(b9cVar.user_id);
                                    if (w8dVar2 != null && w8dVar2.bot) {
                                        a9cVar4.reply_markup = new wqc();
                                        a9cVar4.flags |= 64;
                                    }
                                } else {
                                    xj6Var6 = xj6Var3;
                                }
                                b9c b9cVar2 = a9cVar4.action;
                                if ((b9cVar2 instanceof z9c) || (b9cVar2 instanceof j9c)) {
                                    a9cVar4.unread = z10;
                                    a9cVar4.media_unread = z10;
                                } else if (j3 == j6) {
                                    a9cVar4.unread = (a9cVar4.out ? num3 : num).intValue() < a9cVar4.id ? z11 : z10;
                                } else {
                                    a9cVar4.unread = z11;
                                }
                            } else {
                                num = num2;
                                xj6Var6 = xj6Var3;
                            }
                            num2 = num;
                            xj6Var3 = xj6Var6;
                        }
                        xj6 xj6Var14 = xj6Var3;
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
                                xj6Var5 = xj6Var14;
                                i16 = i11;
                                b = 2;
                                z9 = z10;
                                if (i16 == i17) {
                                    ht9 J1 = rd7Var.J1();
                                    boolean p = J1.p(undVar2.messages);
                                    if (undVar2 instanceof ynd) {
                                        if (!J1.q(undVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    } else if (undVar2 instanceof wnd) {
                                        if (!J1.q(undVar2.messages.size(), j7, z9)) {
                                        }
                                        p = true;
                                    } else if (undVar2 instanceof vnd) {
                                        if (!J1.q(undVar2.count, j7, z9)) {
                                        }
                                        p = true;
                                    }
                                    if (p) {
                                        pm.h3(new dt9(J1, b));
                                    }
                                }
                            }
                        }
                        xj6Var5 = xj6Var14;
                        und undVar3 = undVar2;
                        z9 = z10;
                        long j17 = j11;
                        b = 2;
                        i17 = i19;
                        rd7Var.getMessagesStorage().n1(i10, i3, i11, j17, j3, undVar3, z8);
                        undVar2 = undVar3;
                        j7 = j3;
                        i16 = i11;
                        j8 = j17;
                        if (i16 == i17) {
                        }
                    } else {
                        j7 = j3;
                        j8 = j11;
                        i16 = i11;
                        xj6Var5 = xj6Var3;
                        b = 2;
                        i17 = 3;
                        z9 = false;
                    }
                    if (z4 && pth.B(j8)) {
                        final und undVar4 = undVar2;
                        final rd7 rd7Var3 = rd7Var;
                        pm.h3(new Runnable() { // from class: za7
                            @Override // java.lang.Runnable
                            public final void run() {
                                rd7.this.getNotificationCenter().k(jq7.G, Integer.valueOf(i5), Integer.valueOf(undVar4.messages.size()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i7));
                            }
                        });
                        return;
                    }
                    final rd7 rd7Var4 = rd7Var;
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    r10 = z9;
                    while (true) {
                        i18 = z9;
                        if (r10 < size) {
                            break;
                        }
                        a9c a9cVar5 = undVar2.messages.get(r10);
                        a9cVar5.dialog_id = j8;
                        byte b2 = b;
                        n57 n57Var = new n57(rd7Var4.currentAccount, a9cVar5, null, null, null, xj6Var5, xj6Var4, true, false, 0L, false, false, i16 == i17 ? 1 : i18, 0);
                        int i27 = i17;
                        n57Var.r1 = i16 != 1 ? i18 : 1;
                        arrayList2.add(n57Var);
                        if (z) {
                            if (a9cVar5.legacy && a9cVar5.layer < 240) {
                                arrayList3.add(Integer.valueOf(a9cVar5.id));
                            } else if ((n57.s1(a9cVar5) instanceof ffc) && n57.s1(a9cVar5).bytes != null) {
                                if (n57.s1(a9cVar5).bytes.length != 0 && (n57.s1(a9cVar5).bytes.length != 1 || n57.s1(a9cVar5).bytes[i18] >= 240)) {
                                    if (n57.s1(a9cVar5).bytes.length == 4) {
                                        byte[] bArr = n57.s1(a9cVar5).bytes;
                                        Pattern pattern = Utilities.a;
                                    }
                                }
                                if (!n57.q3(a9cVar5)) {
                                    arrayList3.add(Integer.valueOf(a9cVar5.id));
                                }
                            }
                            if (n57.s1(a9cVar5) instanceof ifc) {
                                if (!(n57.s1(a9cVar5).webpage instanceof mdd) || ((mdd) n57.s1(a9cVar5).webpage).date > rd7Var4.getConnectionsManager().getCurrentTime()) {
                                    if (n57.s1(a9cVar5).webpage instanceof TLRPC.TL_webPageUrlPending) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(n57.s1(a9cVar5).webpage.url);
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                            hashMap.put(n57.s1(a9cVar5).webpage.url, arrayList4);
                                        }
                                        arrayList4.add(n57Var);
                                    }
                                } else if (!n57.q3(a9cVar5)) {
                                    arrayList3.add(Integer.valueOf(a9cVar5.id));
                                }
                            }
                        }
                        undVar2 = undVar;
                        b = b2;
                        z9 = i18;
                        i17 = i27;
                        r10++;
                    }
                    rd7Var4.getFileLoader().m(arrayList2);
                    if (yda.o() == b) {
                        for (int i28 = i18; i28 < arrayList2.size(); i28++) {
                            ((n57) arrayList2.get(i28)).R();
                        }
                    }
                    if (i21.a) {
                        xc4.b("process time=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " count=" + arrayList2.size() + " for dialog  " + j8);
                    }
                    if (i16 != 9) {
                        Collections.sort(arrayList2, new ia6((byte) 21));
                        if (!arrayList2.isEmpty()) {
                            ((n57) b50.g(1, arrayList2)).k.welcomeTemplateFirst = true;
                            rd7Var4.M2.k(j8, arrayList2);
                        }
                    } else if (i16 == 1) {
                        Collections.sort(arrayList2, new ia6((byte) 22));
                    } else if (i16 == 5) {
                        Collections.sort(arrayList2, new ia6((byte) 23));
                        int i29 = i18;
                        while (i29 < arrayList2.size()) {
                            ?? r102 = (n57) arrayList2.get(i29);
                            if (r102.r4()) {
                                int i30 = r102.k.reply_to.reply_to_msg_id;
                                int i31 = i18;
                                while (true) {
                                    if (i31 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (i29 == i31 || arrayList2.get(i31) == r102 || ((n57) arrayList2.get(i31)).j1() != i30) {
                                        i31++;
                                        i18 = i18;
                                    } else {
                                        r102.C = (n57) arrayList2.get(i31);
                                        r102.m();
                                        b9c b9cVar3 = r102.k.action;
                                        if (b9cVar3 instanceof mbc) {
                                            r102.r0(null, null);
                                        } else if (b9cVar3 instanceof fac) {
                                            r102.n0(null);
                                        } else {
                                            r15 = i18;
                                            if (b9cVar3 instanceof hbc) {
                                                r102.q0(null, r15);
                                            } else if (b9cVar3 instanceof ibc) {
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
                    yze.a(d);
                    final xze d2 = yze.d(yzeVar2, "processLoadedMessages: runOnUIThread");
                    final long j18 = j8;
                    final long j19 = j7;
                    final yze yzeVar3 = yzeVar2;
                    pm.h3(new Runnable() { // from class: ab7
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
                            final rd7 rd7Var5;
                            long j20;
                            long j21;
                            HashMap hashMap2;
                            ebe ebeVar;
                            yze.a(d2);
                            yze yzeVar4 = yzeVar3;
                            xze d3 = yze.d(yzeVar4, "processLoadedMessages: post runOnUIThread");
                            und undVar5 = undVar;
                            ArrayList<w8d> arrayList5 = undVar5.users;
                            rd7 rd7Var6 = rd7.this;
                            final boolean z15 = z;
                            rd7Var6.o4(arrayList5, z15);
                            rd7Var6.h4(undVar5.chats, z15);
                            ArrayList<dsb> arrayList6 = undVar5.animatedEmoji;
                            final boolean z16 = z4;
                            if (arrayList6 != null && z16) {
                                en.g(rd7Var6.currentAccount).d(undVar5.animatedEmoji);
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
                                    while (i39 < undVar5.messages.size()) {
                                        a9c a9cVar6 = undVar5.messages.get(i39);
                                        char c4 = c3;
                                        if ((!a9cVar6.out || a9cVar6.from_scheduled) && (i34 = a9cVar6.id) > i38 && i34 < i32) {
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
                                jq7 notificationCenter = rd7Var6.getNotificationCenter();
                                Long valueOf3 = Long.valueOf(j22);
                                Integer valueOf4 = Integer.valueOf(arrayList7.size());
                                i35 = 1;
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf3;
                                objArr[1] = valueOf4;
                                objArr[c2] = Boolean.FALSE;
                                notificationCenter.k(jq7.t1, objArr);
                            } else {
                                i35 = 1;
                            }
                            boolean B = pth.B(j22);
                            final int i41 = i5;
                            final boolean z18 = z2;
                            final int i42 = i7;
                            final int i43 = i8;
                            final int i44 = i9;
                            final int i45 = i12;
                            final int i46 = i3;
                            final int i47 = i13;
                            if (B || i36 == 5) {
                                rd7Var5 = rd7Var6;
                                j20 = j22;
                                jq7 notificationCenter2 = rd7Var5.getNotificationCenter();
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
                                notificationCenter2.k(jq7.C, objArr2);
                            } else {
                                final xze d4 = yze.d(yzeVar4, "loadReplyMessagesForMessages");
                                ut6 mediaDataController = rd7Var6.getMediaDataController();
                                final int i48 = i;
                                final long j23 = j19;
                                final boolean z19 = z6;
                                rd7Var5 = rd7Var6;
                                Runnable runnable2 = new Runnable() { // from class: jb7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        yze.a(d4);
                                        rd7 rd7Var7 = rd7.this;
                                        boolean z20 = z16;
                                        int i49 = i41;
                                        boolean z21 = z15;
                                        boolean z22 = z18;
                                        int i50 = i42;
                                        if (!z20) {
                                            rd7Var7.getNotificationCenter().k(jq7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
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
                                        zb7 zb7Var = new zb7(rd7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                                        if (!z21 && i59 == 0) {
                                            final long j25 = j23;
                                            if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                                final hg7 messagesStorage = rd7Var7.getMessagesStorage();
                                                final ec7 ec7Var = new ec7(rd7Var7, arrayList8, zb7Var, (byte) 0);
                                                final long e = messagesStorage.getUserConfig().e();
                                                messagesStorage.a.b(new Runnable() { // from class: nf7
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
                                                        hg7 hg7Var = hg7.this;
                                                        long j26 = j25;
                                                        wnd wndVar = new wnd();
                                                        try {
                                                            arrayList9 = new ArrayList();
                                                            arrayList10 = new ArrayList();
                                                            SQLiteDatabase sQLiteDatabase = hg7Var.b;
                                                            long j27 = j24;
                                                            if (j26 != 0) {
                                                                try {
                                                                    Locale locale = Locale.US;
                                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    sQLiteCursor2 = null;
                                                                    try {
                                                                        wndVar.messages.clear();
                                                                        hg7Var.p(e, true);
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        ec7Var.a(wndVar);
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
                                                                        a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                        if (TLdeserialize == null) {
                                                                            byteBufferValue.reuse();
                                                                        } else {
                                                                            TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                            TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                            long j28 = e;
                                                                            if (j27 == j28) {
                                                                                TLdeserialize.out = true;
                                                                            }
                                                                            pvd.b(TLdeserialize, byteBufferValue, j28);
                                                                            byteBufferValue.reuse();
                                                                            n57.c6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                            TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                            TLdeserialize.dialog_id = j27;
                                                                            if (TLdeserialize.ttl == 0) {
                                                                                TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                            }
                                                                            wndVar.messages.add(TLdeserialize);
                                                                            hg7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                                        }
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    wndVar.messages.clear();
                                                                    hg7Var.p(e, true);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    ec7Var.a(wndVar);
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
                                                                hg7Var.o0(arrayList9, wndVar.users, false);
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                hg7Var.T(TextUtils.join(",", arrayList10), wndVar.chats);
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            wndVar.messages.clear();
                                                            hg7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            ec7Var.a(wndVar);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                        ec7Var.a(wndVar);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        zb7Var.run();
                                    }
                                };
                                j20 = j22;
                                mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, yzeVar4);
                            }
                            ArrayList arrayList8 = arrayList3;
                            if (!arrayList8.isEmpty()) {
                                xj6 xj6Var15 = rd7Var5.M1;
                                if (!arrayList8.isEmpty()) {
                                    int i49 = i35;
                                    final boolean z20 = i36 == i49 ? i49 : 0;
                                    final ArrayList arrayList9 = new ArrayList();
                                    jlb O0 = pth.y(j20) ? rd7Var5.O0(Long.valueOf(-j20)) : null;
                                    ArrayList arrayList10 = (ArrayList) xj6Var15.f(j20);
                                    for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                                        Integer num4 = (Integer) arrayList8.get(i50);
                                        if (arrayList10 == null || !arrayList10.contains(num4)) {
                                            arrayList9.add(num4);
                                        }
                                    }
                                    if (!arrayList9.isEmpty()) {
                                        if (arrayList10 == null) {
                                            arrayList10 = tm6.t(xj6Var15, j20);
                                        }
                                        arrayList10.addAll(arrayList9);
                                        if (lc2.T(O0)) {
                                            z2e z2eVar = new z2e();
                                            z2eVar.channel = rd7.k1(O0);
                                            z2eVar.id = rd7.m1(arrayList9);
                                            ebeVar = z2eVar;
                                        } else {
                                            ebe ebeVar2 = new ebe();
                                            ebeVar2.id = rd7.m1(arrayList9);
                                            ebeVar = ebeVar2;
                                        }
                                        ConnectionsManager connectionsManager = rd7Var5.getConnectionsManager();
                                        final long j24 = j20;
                                        final rd7 rd7Var7 = rd7Var5;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: ac7
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, bvb bvbVar) {
                                                rd7 rd7Var8 = rd7.this;
                                                ConcurrentHashMap concurrentHashMap3 = rd7Var8.V;
                                                ConcurrentHashMap concurrentHashMap4 = rd7Var8.U;
                                                if (bvbVar != null) {
                                                    return;
                                                }
                                                und undVar6 = (und) tLObject;
                                                xj6 xj6Var16 = new xj6();
                                                for (int i51 = 0; i51 < undVar6.users.size(); i51++) {
                                                    w8d w8dVar3 = undVar6.users.get(i51);
                                                    xj6Var16.k(w8dVar3.id, w8dVar3);
                                                }
                                                xj6 xj6Var17 = new xj6();
                                                for (int i52 = 0; i52 < undVar6.chats.size(); i52++) {
                                                    jlb jlbVar2 = undVar6.chats.get(i52);
                                                    xj6Var17.k(jlbVar2.id, jlbVar2);
                                                }
                                                long j25 = j24;
                                                Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                                if (num5 == null) {
                                                    num5 = Integer.valueOf(rd7Var8.getMessagesStorage().W(j25, false));
                                                    concurrentHashMap4.put(Long.valueOf(j25), num5);
                                                }
                                                Integer num6 = num5;
                                                Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                                boolean z21 = true;
                                                if (num7 == null) {
                                                    num7 = Integer.valueOf(rd7Var8.getMessagesStorage().W(j25, true));
                                                    concurrentHashMap3.put(Long.valueOf(j25), num7);
                                                }
                                                Integer num8 = num7;
                                                ArrayList arrayList11 = new ArrayList();
                                                int i53 = 0;
                                                while (true) {
                                                    int size5 = undVar6.messages.size();
                                                    ArrayList<a9c> arrayList12 = undVar6.messages;
                                                    if (i53 >= size5) {
                                                        uo5.T(arrayList12);
                                                        rd7Var8.getMessagesStorage().n1(-1, 0, i36, j25, 0L, undVar6, false);
                                                        pm.h3(new qa7(rd7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                                        return;
                                                    }
                                                    a9c a9cVar7 = arrayList12.get(i53);
                                                    a9cVar7.dialog_id = j25;
                                                    if (!z20) {
                                                        a9cVar7.unread = (a9cVar7.out ? num8 : num6).intValue() < a9cVar7.id ? z21 : false;
                                                    }
                                                    ArrayList arrayList13 = arrayList11;
                                                    arrayList13.add(new n57(rd7Var8.currentAccount, a9cVar7, xj6Var16, xj6Var17, true, true));
                                                    i53++;
                                                    arrayList11 = arrayList13;
                                                    z21 = true;
                                                }
                                            }
                                        };
                                        j21 = j24;
                                        i36 = i36;
                                        connectionsManager.sendRequest(ebeVar, requestDelegate);
                                        hashMap2 = hashMap;
                                        if (!hashMap2.isEmpty()) {
                                            rd7Var5.t4(j21, hashMap2, i36);
                                        }
                                        yze.a(d3);
                                        yze.b(yzeVar4);
                                    }
                                }
                            }
                            j21 = j20;
                            hashMap2 = hashMap;
                            if (!hashMap2.isEmpty()) {
                            }
                            yze.a(d3);
                            yze.b(yzeVar4);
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
        xj6Var = new xj6();
        xj6Var2 = new xj6();
        while (i14 < undVar2.users.size()) {
        }
        while (i15 < undVar2.chats.size()) {
        }
        xj6 xj6Var82 = rd7Var2.L1;
        xj6 xj6Var92 = rd7Var2.K1;
        xj6 xj6Var102 = rd7Var2.J1;
        xj6 xj6Var112 = rd7Var2.I1;
        xj6 xj6Var122 = rd7Var2.H1;
        boolean z132 = z12;
        if (i11 == 1) {
        }
        if (pth.B(j11)) {
        }
        yzeVar2 = yzeVar;
        rd7Var = rd7Var2;
        xj6Var3 = xj6Var;
        xj6Var4 = xj6Var2;
        j6 = 0;
        size = undVar2.messages.size();
        if (z) {
        }
        if (z4) {
        }
        final rd7 rd7Var42 = rd7Var;
        final ArrayList arrayList22 = new ArrayList();
        final ArrayList arrayList32 = new ArrayList();
        final HashMap hashMap2 = new HashMap();
        r10 = z9;
        while (true) {
            i18 = z9;
            if (r10 < size) {
            }
            undVar2 = undVar;
            b = b2;
            z9 = i18;
            i17 = i27;
            r10++;
        }
        rd7Var42.getFileLoader().m(arrayList22);
        if (yda.o() == b) {
        }
        if (i21.a) {
        }
        if (i16 != 9) {
        }
        yze.a(d);
        final xze d22 = yze.d(yzeVar2, "processLoadedMessages: runOnUIThread");
        final long j182 = j8;
        final long j192 = j7;
        final yze yzeVar32 = yzeVar2;
        pm.h3(new Runnable() { // from class: ab7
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
                final rd7 rd7Var5;
                long j20;
                long j21;
                HashMap hashMap22;
                ebe ebeVar;
                yze.a(d22);
                yze yzeVar4 = yzeVar32;
                xze d3 = yze.d(yzeVar4, "processLoadedMessages: post runOnUIThread");
                und undVar5 = undVar;
                ArrayList<w8d> arrayList5 = undVar5.users;
                rd7 rd7Var6 = rd7.this;
                final boolean z15 = z;
                rd7Var6.o4(arrayList5, z15);
                rd7Var6.h4(undVar5.chats, z15);
                ArrayList<dsb> arrayList6 = undVar5.animatedEmoji;
                final boolean z16 = z4;
                if (arrayList6 != null && z16) {
                    en.g(rd7Var6.currentAccount).d(undVar5.animatedEmoji);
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
                        while (i39 < undVar5.messages.size()) {
                            a9c a9cVar6 = undVar5.messages.get(i39);
                            char c4 = c3;
                            if ((!a9cVar6.out || a9cVar6.from_scheduled) && (i34 = a9cVar6.id) > i38 && i34 < i32) {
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
                    jq7 notificationCenter = rd7Var6.getNotificationCenter();
                    Long valueOf3 = Long.valueOf(j22);
                    Integer valueOf4 = Integer.valueOf(arrayList7.size());
                    i35 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf3;
                    objArr[1] = valueOf4;
                    objArr[c2] = Boolean.FALSE;
                    notificationCenter.k(jq7.t1, objArr);
                } else {
                    i35 = 1;
                }
                boolean B = pth.B(j22);
                final int i41 = i5;
                final boolean z18 = z2;
                final int i42 = i7;
                final int i43 = i8;
                final int i44 = i9;
                final int i45 = i12;
                final int i46 = i3;
                final int i47 = i13;
                if (B || i36 == 5) {
                    rd7Var5 = rd7Var6;
                    j20 = j22;
                    jq7 notificationCenter2 = rd7Var5.getNotificationCenter();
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
                    notificationCenter2.k(jq7.C, objArr2);
                } else {
                    final xze d4 = yze.d(yzeVar4, "loadReplyMessagesForMessages");
                    ut6 mediaDataController = rd7Var6.getMediaDataController();
                    final int i48 = i;
                    final long j23 = j192;
                    final boolean z19 = z6;
                    rd7Var5 = rd7Var6;
                    Runnable runnable2 = new Runnable() { // from class: jb7
                        @Override // java.lang.Runnable
                        public final void run() {
                            yze.a(d4);
                            rd7 rd7Var7 = rd7.this;
                            boolean z20 = z16;
                            int i49 = i41;
                            boolean z21 = z15;
                            boolean z22 = z18;
                            int i50 = i42;
                            if (!z20) {
                                rd7Var7.getNotificationCenter().k(jq7.G, Integer.valueOf(i49), Integer.valueOf(i48), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i50));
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
                            zb7 zb7Var = new zb7(rd7Var7, j24, i51, arrayList8, z21, i52, i50, i53, i54, i55, z22, i49, i56, i57, i58, i59);
                            if (!z21 && i59 == 0) {
                                final long j25 = j23;
                                if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i55 == 2 || i55 == 3 || i55 == 4)) {
                                    final hg7 messagesStorage = rd7Var7.getMessagesStorage();
                                    final ec7 ec7Var = new ec7(rd7Var7, arrayList8, zb7Var, (byte) 0);
                                    final long e = messagesStorage.getUserConfig().e();
                                    messagesStorage.a.b(new Runnable() { // from class: nf7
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
                                            hg7 hg7Var = hg7.this;
                                            long j26 = j25;
                                            wnd wndVar = new wnd();
                                            try {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                                                long j27 = j24;
                                                if (j26 != 0) {
                                                    try {
                                                        Locale locale = Locale.US;
                                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        sQLiteCursor2 = null;
                                                        try {
                                                            wndVar.messages.clear();
                                                            hg7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            ec7Var.a(wndVar);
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
                                                            a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            if (TLdeserialize == null) {
                                                                byteBufferValue.reuse();
                                                            } else {
                                                                TLdeserialize.send_state = sQLiteCursor3.intValue(2);
                                                                TLdeserialize.id = sQLiteCursor3.intValue(3);
                                                                long j28 = e;
                                                                if (j27 == j28) {
                                                                    TLdeserialize.out = true;
                                                                }
                                                                pvd.b(TLdeserialize, byteBufferValue, j28);
                                                                byteBufferValue.reuse();
                                                                n57.c6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                TLdeserialize.dialog_id = j27;
                                                                if (TLdeserialize.ttl == 0) {
                                                                    TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                }
                                                                wndVar.messages.add(TLdeserialize);
                                                                hg7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        wndVar.messages.clear();
                                                        hg7Var.p(e, true);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        ec7Var.a(wndVar);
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
                                                    hg7Var.o0(arrayList9, wndVar.users, false);
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    hg7Var.T(TextUtils.join(",", arrayList10), wndVar.chats);
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                wndVar.messages.clear();
                                                hg7Var.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                ec7Var.a(wndVar);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                if (sQLiteCursor2 != null) {
                                                }
                                                throw th;
                                            }
                                            ec7Var.a(wndVar);
                                        }
                                    });
                                    return;
                                }
                            }
                            zb7Var.run();
                        }
                    };
                    j20 = j22;
                    mediaDataController.a1(arrayList7, j20, i36, j23, runnable2, i41, yzeVar4);
                }
                ArrayList arrayList8 = arrayList32;
                if (!arrayList8.isEmpty()) {
                    xj6 xj6Var15 = rd7Var5.M1;
                    if (!arrayList8.isEmpty()) {
                        int i49 = i35;
                        final boolean z20 = i36 == i49 ? i49 : 0;
                        final ArrayList arrayList9 = new ArrayList();
                        jlb O0 = pth.y(j20) ? rd7Var5.O0(Long.valueOf(-j20)) : null;
                        ArrayList arrayList10 = (ArrayList) xj6Var15.f(j20);
                        for (int i50 = 0; i50 < arrayList8.size(); i50++) {
                            Integer num4 = (Integer) arrayList8.get(i50);
                            if (arrayList10 == null || !arrayList10.contains(num4)) {
                                arrayList9.add(num4);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList10 == null) {
                                arrayList10 = tm6.t(xj6Var15, j20);
                            }
                            arrayList10.addAll(arrayList9);
                            if (lc2.T(O0)) {
                                z2e z2eVar = new z2e();
                                z2eVar.channel = rd7.k1(O0);
                                z2eVar.id = rd7.m1(arrayList9);
                                ebeVar = z2eVar;
                            } else {
                                ebe ebeVar2 = new ebe();
                                ebeVar2.id = rd7.m1(arrayList9);
                                ebeVar = ebeVar2;
                            }
                            ConnectionsManager connectionsManager = rd7Var5.getConnectionsManager();
                            final long j24 = j20;
                            final rd7 rd7Var7 = rd7Var5;
                            RequestDelegate requestDelegate = new RequestDelegate() { // from class: ac7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, bvb bvbVar) {
                                    rd7 rd7Var8 = rd7.this;
                                    ConcurrentHashMap concurrentHashMap3 = rd7Var8.V;
                                    ConcurrentHashMap concurrentHashMap4 = rd7Var8.U;
                                    if (bvbVar != null) {
                                        return;
                                    }
                                    und undVar6 = (und) tLObject;
                                    xj6 xj6Var16 = new xj6();
                                    for (int i51 = 0; i51 < undVar6.users.size(); i51++) {
                                        w8d w8dVar3 = undVar6.users.get(i51);
                                        xj6Var16.k(w8dVar3.id, w8dVar3);
                                    }
                                    xj6 xj6Var17 = new xj6();
                                    for (int i52 = 0; i52 < undVar6.chats.size(); i52++) {
                                        jlb jlbVar2 = undVar6.chats.get(i52);
                                        xj6Var17.k(jlbVar2.id, jlbVar2);
                                    }
                                    long j25 = j24;
                                    Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                    if (num5 == null) {
                                        num5 = Integer.valueOf(rd7Var8.getMessagesStorage().W(j25, false));
                                        concurrentHashMap4.put(Long.valueOf(j25), num5);
                                    }
                                    Integer num6 = num5;
                                    Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                    boolean z21 = true;
                                    if (num7 == null) {
                                        num7 = Integer.valueOf(rd7Var8.getMessagesStorage().W(j25, true));
                                        concurrentHashMap3.put(Long.valueOf(j25), num7);
                                    }
                                    Integer num8 = num7;
                                    ArrayList arrayList11 = new ArrayList();
                                    int i53 = 0;
                                    while (true) {
                                        int size5 = undVar6.messages.size();
                                        ArrayList<a9c> arrayList12 = undVar6.messages;
                                        if (i53 >= size5) {
                                            uo5.T(arrayList12);
                                            rd7Var8.getMessagesStorage().n1(-1, 0, i36, j25, 0L, undVar6, false);
                                            pm.h3(new qa7(rd7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                            return;
                                        }
                                        a9c a9cVar7 = arrayList12.get(i53);
                                        a9cVar7.dialog_id = j25;
                                        if (!z20) {
                                            a9cVar7.unread = (a9cVar7.out ? num8 : num6).intValue() < a9cVar7.id ? z21 : false;
                                        }
                                        ArrayList arrayList13 = arrayList11;
                                        arrayList13.add(new n57(rd7Var8.currentAccount, a9cVar7, xj6Var16, xj6Var17, true, true));
                                        i53++;
                                        arrayList11 = arrayList13;
                                        z21 = true;
                                    }
                                }
                            };
                            j21 = j24;
                            i36 = i36;
                            connectionsManager.sendRequest(ebeVar, requestDelegate);
                            hashMap22 = hashMap2;
                            if (!hashMap22.isEmpty()) {
                                rd7Var5.t4(j21, hashMap22, i36);
                            }
                            yze.a(d3);
                            yze.b(yzeVar4);
                        }
                    }
                }
                j21 = j20;
                hashMap22 = hashMap2;
                if (!hashMap22.isEmpty()) {
                }
                yze.a(d3);
                yze.b(yzeVar4);
            }
        });
    }

    public final void Z4(long j, mlb mlbVar, boolean z, e eVar) {
        if (mlbVar == null) {
            return;
        }
        w8e w8eVar = new w8e();
        w8eVar.peer = n1(-j);
        w8eVar.banned_rights = mlbVar;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(w8eVar, new mc((byte) 0), new ob7(this, j, eVar, w8eVar, z));
    }

    public final void a(long j, boolean z) {
        krb krbVar = (krb) this.W.f(j);
        if (krbVar == null) {
            return;
        }
        if (z) {
            this.A0.k(j, krbVar);
        } else {
            this.z0.k(j, krbVar);
            this.y.remove(krbVar);
            m5(null);
        }
        getNotificationCenter().k(jq7.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new n87(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (lja.n(this.currentAccount).a) {
            return;
        }
        p4(yda.e, yda.f);
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        if (messagesStorage.r == 0) {
            f3();
            return;
        }
        if (z || !this.d2) {
            byte b = 1;
            this.d2 = true;
            lne lneVar = new lne();
            lneVar.pts = i;
            lneVar.date = i2;
            lneVar.qts = i3;
            if (this.e2) {
                lneVar.flags |= 1;
                if (a.n()) {
                    lneVar.pts_total_limit = 5000;
                } else {
                    lneVar.pts_total_limit = 1000;
                }
                this.e2 = false;
            }
            if (lneVar.date == 0) {
                lneVar.date = getConnectionsManager().getCurrentTime();
            }
            if (i21.a) {
                StringBuilder p = sr2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                xc4.b(p.toString());
                xc4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(lneVar, new gp6(this, i2, i3, b));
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
    public final void a3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, xj6 xj6Var, int i2, LongSparseIntArray longSparseIntArray, xj6 xj6Var2, xj6 xj6Var3, ArrayList arrayList5, xj6 xj6Var4, xj6 xj6Var5, ll2 ll2Var, xj6 xj6Var6, boolean z, ArrayList arrayList6, ArrayList arrayList7, xj6 xj6Var7, xj6 xj6Var8, xj6 xj6Var9, ArrayList arrayList8) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        xj6 xj6Var10;
        boolean z3;
        xj6 xj6Var11;
        int i9;
        int i10;
        int i11;
        n57 n57Var;
        int i12;
        boolean z4;
        xj6 xj6Var12;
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
        nlb P0;
        x8d x8dVar;
        ohb ohbVar;
        long j2;
        int i30;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        nlb P02;
        j0c j0cVar;
        int i31;
        jc2 i1;
        SharedPreferences.Editor editor;
        long j4;
        long j5;
        Boolean bool;
        Boolean bool2;
        w8d w8dVar;
        u9d u9dVar;
        boolean z10;
        int i32;
        long j6;
        ArrayList<wad> arrayList12;
        int i33;
        String str;
        rd7 rd7Var = this;
        ArrayList arrayList13 = arrayList;
        ArrayList arrayList14 = arrayList2;
        int i34 = jq7.z;
        int i35 = jq7.y;
        int i36 = jq7.l0;
        int i37 = jq7.o0;
        int i38 = jq7.G0;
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
                e2d e2dVar = (e2d) arrayList13.get(i40);
                int i42 = i34;
                if (e2dVar instanceof z4d) {
                    i15 = i35;
                    i16 = i36;
                    rd7Var.getMessagesStorage().a.b(new tz6(rd7Var, (z4d) e2dVar, (byte) 7));
                } else {
                    i15 = i35;
                    i16 = i36;
                    int i43 = 5;
                    if (e2dVar instanceof g6d) {
                        g6d g6dVar = (g6d) e2dVar;
                        gpc gpcVar = g6dVar.key;
                        if (gpcVar == gpc.y) {
                            rd7Var.getContactsController().M(0, g6dVar.rules);
                        } else if (gpcVar == gpc.d) {
                            rd7Var.getContactsController().M(1, g6dVar.rules);
                        } else if (gpcVar == gpc.h) {
                            rd7Var.getContactsController().M(2, g6dVar.rules);
                        } else if (gpcVar == gpc.r) {
                            rd7Var.getContactsController().M(3, g6dVar.rules);
                        } else if (gpcVar == gpc.s) {
                            rd7Var.getContactsController().M(4, g6dVar.rules);
                        } else if (gpcVar == gpc.e) {
                            rd7Var.getContactsController().M(5, g6dVar.rules);
                        } else if (gpcVar == gpc.n) {
                            rd7Var.getContactsController().M(6, g6dVar.rules);
                        } else if (gpcVar == gpc.b) {
                            rd7Var.getContactsController().M(7, g6dVar.rules);
                        } else if (gpcVar == gpc.H) {
                            rd7Var.getContactsController().M(8, g6dVar.rules);
                        } else if (gpcVar == gpc.a) {
                            rd7Var.getContactsController().M(9, g6dVar.rules);
                        } else if (gpcVar == gpc.c) {
                            rd7Var.getContactsController().M(11, g6dVar.rules);
                        } else if (gpcVar == gpc.x) {
                            rd7Var.getContactsController().M(12, g6dVar.rules);
                        }
                    } else if (e2dVar instanceof j7d) {
                        xw4.c(rd7Var.currentAccount).h((j7d) e2dVar);
                    } else if (e2dVar instanceof k7d) {
                        xw4.c(rd7Var.currentAccount).i((k7d) e2dVar);
                    } else if (e2dVar instanceof m7d) {
                        nu0.g(rd7Var.currentAccount).q((m7d) e2dVar);
                    } else {
                        if (e2dVar instanceof a8d) {
                            a8d a8dVar = (a8d) e2dVar;
                            w8d b2 = rd7Var.b2(Long.valueOf(a8dVar.user_id));
                            x9d x9dVar = a8dVar.status;
                            if (x9dVar instanceof fad) {
                                x9dVar.expires = -100;
                            } else if (x9dVar instanceof bad) {
                                x9dVar.expires = -101;
                            } else if (x9dVar instanceof z9d) {
                                x9dVar.expires = -102;
                            }
                            i17 = size;
                            if (b2 != null) {
                                b2.id = a8dVar.user_id;
                                b2.status = x9dVar;
                            }
                            iad iadVar = new iad();
                            iadVar.id = a8dVar.user_id;
                            iadVar.status = a8dVar.status;
                            arrayList16.add(iadVar);
                            if (a8dVar.user_id == rd7Var.getUserConfig().e()) {
                                rd7Var.getNotificationsController().a0(a8dVar.status.expires);
                            }
                        } else {
                            i17 = size;
                            if (e2dVar instanceof e5d) {
                                e5d e5dVar = (e5d) e2dVar;
                                nva.t(rd7Var.currentAccount).a0(e5dVar.channel_id, pth.n(e5dVar.saved_peer_id), e5dVar.exception);
                            } else if (e2dVar instanceof w5d) {
                                le2.e(rd7Var.currentAccount).m((w5d) e2dVar);
                            } else if (e2dVar instanceof x7d) {
                                x7d x7dVar = (x7d) e2dVar;
                                w8d b22 = rd7Var.b2(Long.valueOf(x7dVar.user_id));
                                if (b22 != null) {
                                    b22.id = x7dVar.user_id;
                                    b22.emoji_status = x7dVar.emoji_status;
                                    if (hif.D(b22)) {
                                        rd7Var.getNotificationCenter().k(jq7.v5, b22);
                                    }
                                }
                                iad iadVar2 = new iad();
                                iadVar2.id = x7dVar.user_id;
                                iadVar2.emoji_status = x7dVar.emoji_status;
                                arrayList15.add(iadVar2);
                            } else if (e2dVar instanceof y7d) {
                                y7d y7dVar = (y7d) e2dVar;
                                w8d b23 = rd7Var.b2(Long.valueOf(y7dVar.user_id));
                                if (b23 != null) {
                                    if (!hif.y(b23)) {
                                        b23.first_name = y7dVar.first_name;
                                        b23.last_name = y7dVar.last_name;
                                    }
                                    if (b23.usernames != null) {
                                        for (int i44 = 0; i44 < b23.usernames.size(); i44++) {
                                            wad wadVar = b23.usernames.get(i44);
                                            if (wadVar != null && !TextUtils.isEmpty(wadVar.username)) {
                                                rd7Var.e.remove(wadVar.username);
                                            }
                                        }
                                    }
                                    int i45 = 0;
                                    while (true) {
                                        int size2 = y7dVar.usernames.size();
                                        arrayList12 = y7dVar.usernames;
                                        if (i45 >= size2) {
                                            break;
                                        }
                                        String str2 = arrayList12.get(i45).username;
                                        if (!TextUtils.isEmpty(str2) && y7dVar.usernames.get(i45).active) {
                                            rd7Var.e.put(str2, b23);
                                        }
                                        i45++;
                                    }
                                    if (arrayList12 != null) {
                                        int size3 = arrayList12.size();
                                        i33 = 1;
                                        str = null;
                                        if (size3 > 1) {
                                            b23.username = null;
                                            b23.usernames = y7dVar.usernames;
                                        }
                                    } else {
                                        i33 = 1;
                                        str = null;
                                    }
                                    ArrayList<wad> arrayList17 = y7dVar.usernames;
                                    b23.username = (arrayList17 == null || arrayList17.size() != i33) ? str : y7dVar.usernames.get(0).username;
                                    b23.usernames.clear();
                                }
                                iad iadVar3 = new iad();
                                iadVar3.id = y7dVar.user_id;
                                iadVar3.first_name = y7dVar.first_name;
                                iadVar3.last_name = y7dVar.last_name;
                                ArrayList<wad> arrayList18 = y7dVar.usernames;
                                iadVar3.username = (arrayList18 == null || arrayList18.size() != 1) ? null : y7dVar.usernames.get(0).username;
                                arrayList15.add(iadVar3);
                            } else {
                                if (e2dVar instanceof w3d) {
                                    w3d w3dVar = (w3d) e2dVar;
                                    urb urbVar = w3dVar.peer;
                                    i18 = i17;
                                    i19 = i40;
                                    i20 = i37;
                                    i21 = i38;
                                    arrayList9 = arrayList15;
                                    i22 = i42;
                                    i23 = i15;
                                    i24 = i16;
                                    arrayList10 = arrayList16;
                                    if (!rd7Var.P3(urbVar instanceof vrb ? pth.n(((vrb) urbVar).peer) : 0L, w3dVar.pinned, null, -1L)) {
                                        rd7Var.getUserConfig().x(w3dVar.folder_id, false);
                                        rd7Var.getUserConfig().u(false);
                                        rd7Var.m3(w3dVar.folder_id);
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
                                    if (e2dVar instanceof b6d) {
                                        b6d b6dVar = (b6d) e2dVar;
                                        rd7Var.getUserConfig().x(b6dVar.folder_id, false);
                                        rd7Var.getUserConfig().u(false);
                                        if (b6dVar.order != null) {
                                            ArrayList arrayList19 = new ArrayList();
                                            ArrayList<urb> arrayList20 = b6dVar.order;
                                            int size4 = arrayList20.size();
                                            int i46 = 0;
                                            while (i46 < size4) {
                                                urb urbVar2 = arrayList20.get(i46);
                                                if (urbVar2 instanceof vrb) {
                                                    ylc ylcVar = ((vrb) urbVar2).peer;
                                                    i32 = i39;
                                                    long j7 = ylcVar.user_id;
                                                    if (j7 != 0) {
                                                        j6 = j7;
                                                    } else {
                                                        long j8 = ylcVar.chat_id;
                                                        j6 = j8 != 0 ? -j8 : -ylcVar.channel_id;
                                                    }
                                                } else {
                                                    i32 = i39;
                                                    j6 = 0;
                                                }
                                                i46 = zlg.f(i46, 1, j6, arrayList19);
                                                i39 = i32;
                                            }
                                        }
                                        i25 = i39;
                                        rd7Var.m3(b6dVar.folder_id);
                                    } else {
                                        i25 = i39;
                                        if (e2dVar instanceof p5d) {
                                            p5d p5dVar = (p5d) e2dVar;
                                            long n = pth.n(p5dVar.peer);
                                            int i47 = p5dVar.story_id;
                                            lgc lgcVar = new lgc();
                                            lgcVar.id = -i47;
                                            lgcVar.dialog_id = n;
                                            lgcVar.peer_id = rd7Var.C1(n);
                                            lgcVar.date = rd7Var.getConnectionsManager().getCurrentTime();
                                            w8d b24 = rd7Var.getMessagesController().b2(Long.valueOf(lgcVar.dialog_id));
                                            if (b24 == null || !A1(rd7Var.currentAccount).getBoolean("EnableReactionsPreview", true)) {
                                                z10 = false;
                                                lgcVar.message = md6.Z(2131746054, new Object[0]);
                                            } else {
                                                a69 a = a69.e(p5dVar.reaction).a();
                                                if (a.f != null) {
                                                    lgcVar.message = md6.Z(2131746055, hif.j(b24), a.f);
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                    lgcVar.message = md6.Z(2131746054, new Object[0]);
                                                }
                                            }
                                            ArrayList arrayList21 = new ArrayList();
                                            n57 n57Var2 = new n57(rd7Var.currentAccount, lgcVar, z10, z10);
                                            n57Var2.J = true;
                                            n57Var2.a = (byte) 1;
                                            if (b24 == null || hif.z(b24)) {
                                                n57Var2.c = md6.L0(2131746053);
                                            } else {
                                                n57Var2.c = hif.j(b24);
                                            }
                                            arrayList21.add(n57Var2);
                                            rd7Var.getNotificationsController().P(arrayList21, true, false, null);
                                        } else if (e2dVar instanceof l7d) {
                                            l7d l7dVar = (l7d) e2dVar;
                                            boolean z11 = l7dVar.balance instanceof cyc;
                                            nva.v(rd7Var.currentAccount, z11).j0(l7dVar.balance);
                                            nva.v(rd7Var.currentAccount, z11).Q(false);
                                        } else {
                                            if (e2dVar instanceof w7d) {
                                                w7d w7dVar = (w7d) e2dVar;
                                                w8d b25 = rd7Var.b2(Long.valueOf(w7dVar.user_id));
                                                if (arrayList14 != null) {
                                                    for (int i48 = 0; i48 < arrayList14.size(); i48++) {
                                                        w8dVar = (w8d) arrayList14.get(i48);
                                                        if (w8dVar != null && w8dVar.id == w7dVar.user_id) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                w8dVar = null;
                                                if (w8dVar == null || (u9dVar = w8dVar.photo) == null) {
                                                    arrayList11 = arrayList9;
                                                } else {
                                                    if (b25 != null) {
                                                        b25.photo = u9dVar;
                                                    }
                                                    iad iadVar4 = new iad();
                                                    iadVar4.id = w8dVar.id;
                                                    iadVar4.photo = w8dVar.photo;
                                                    arrayList11 = arrayList9;
                                                    arrayList11.add(iadVar4);
                                                }
                                                if (hif.D(b25)) {
                                                    i26 = i24;
                                                    rd7Var.getNotificationCenter().k(i26, new Object[0]);
                                                } else {
                                                    i26 = i24;
                                                }
                                            } else {
                                                i26 = i24;
                                                arrayList11 = arrayList9;
                                                if (e2dVar instanceof z7d) {
                                                    z7d z7dVar = (z7d) e2dVar;
                                                    w8d b26 = rd7Var.b2(Long.valueOf(z7dVar.user_id));
                                                    if (b26 != null) {
                                                        b26.phone = z7dVar.phone;
                                                        Utilities.h.b(new z87(rd7Var, b26, b));
                                                        if (hif.D(b26)) {
                                                            rd7Var.getNotificationCenter().k(i26, new Object[0]);
                                                        }
                                                    }
                                                    iad iadVar5 = new iad();
                                                    iadVar5.id = z7dVar.user_id;
                                                    iadVar5.phone = z7dVar.phone;
                                                    arrayList11.add(iadVar5);
                                                } else {
                                                    byte b3 = 18;
                                                    if (e2dVar instanceof q5d) {
                                                        q5d q5dVar = (q5d) e2dVar;
                                                        if (q5dVar.notify_settings instanceof imc) {
                                                            i41 |= 32;
                                                            if (editor2 == null) {
                                                                editor2 = rd7Var.c4.edit();
                                                            }
                                                            SharedPreferences.Editor editor3 = editor2;
                                                            rd7Var.getConnectionsManager().getCurrentTime();
                                                            cic cicVar = q5dVar.peer;
                                                            if (cicVar instanceof hic) {
                                                                editor = editor3;
                                                                ylc ylcVar2 = ((hic) cicVar).peer;
                                                                long j9 = ylcVar2.user_id;
                                                                if (j9 != 0) {
                                                                    j4 = j9;
                                                                } else {
                                                                    long j10 = ylcVar2.chat_id;
                                                                    j4 = j10 != 0 ? -j10 : -ylcVar2.channel_id;
                                                                }
                                                                j5 = 0;
                                                            } else if (cicVar instanceof gic) {
                                                                gic gicVar = (gic) cicVar;
                                                                ylc ylcVar3 = gicVar.peer;
                                                                j4 = ylcVar3.user_id;
                                                                if (j4 == 0) {
                                                                    long j11 = ylcVar3.chat_id;
                                                                    j4 = j11 != 0 ? -j11 : -ylcVar3.channel_id;
                                                                }
                                                                editor = editor3;
                                                                j5 = gicVar.top_msg_id;
                                                            } else {
                                                                if (cicVar instanceof eic) {
                                                                    hmc hmcVar = q5dVar.notify_settings;
                                                                    if ((hmcVar.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewGroup", hmcVar.show_previews);
                                                                    }
                                                                    if ((q5dVar.notify_settings.flags & 4) != 0) {
                                                                        int i49 = rd7Var.c4.getInt("EnableGroup2", 0);
                                                                        int i50 = q5dVar.notify_settings.mute_until;
                                                                        if (i49 != i50) {
                                                                            editor3.putInt("EnableGroup2", i50);
                                                                            editor3.putBoolean("overwrite_group", true);
                                                                            pm.h3(new i87(rd7Var, (byte) 16));
                                                                        }
                                                                    }
                                                                    editor = editor3;
                                                                    rd7Var.getNotificationsController().k0.c(q5dVar.notify_settings.android_sound, editor, 0L, 0L, 0);
                                                                } else {
                                                                    if (cicVar instanceof iic) {
                                                                        hmc hmcVar2 = q5dVar.notify_settings;
                                                                        if ((hmcVar2.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewAll", hmcVar2.show_previews);
                                                                        }
                                                                        int i51 = q5dVar.notify_settings.flags;
                                                                        Boolean valueOf = rd7Var.c4.contains("EnableAllStories") ? Boolean.valueOf(rd7Var.c4.getBoolean("EnableAllStories", true)) : null;
                                                                        Boolean valueOf2 = rd7Var.c4.contains("EnableHideStoriesSenders") ? Boolean.valueOf(rd7Var.c4.getBoolean("EnableHideStoriesSenders", true)) : null;
                                                                        hmc hmcVar3 = q5dVar.notify_settings;
                                                                        if ((hmcVar3.flags & 64) != 0) {
                                                                            boolean z12 = !hmcVar3.stories_muted;
                                                                            bool = Boolean.valueOf(z12);
                                                                            editor3.putBoolean("EnableAllStories", z12);
                                                                        } else {
                                                                            bool = null;
                                                                        }
                                                                        hmc hmcVar4 = q5dVar.notify_settings;
                                                                        if ((hmcVar4.flags & 128) != 0) {
                                                                            boolean z13 = hmcVar4.stories_hide_sender;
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
                                                                                rd7Var.getNotificationsController().k0.c(q5dVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                                if ((q5dVar.notify_settings.flags & 4) != 0) {
                                                                                    int i52 = rd7Var.c4.getInt("EnableAll2", 0);
                                                                                    int i53 = q5dVar.notify_settings.mute_until;
                                                                                    if (i52 != i53) {
                                                                                        editor3.putInt("EnableAll2", i53);
                                                                                        editor3.putBoolean("overwrite_private", true);
                                                                                        pm.h3(new i87(rd7Var, (byte) 17));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        editor3.putBoolean("overwrite_stories", true);
                                                                        rd7Var.getNotificationsController().k0.c(q5dVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                        if ((q5dVar.notify_settings.flags & 4) != 0) {
                                                                        }
                                                                    } else if (cicVar instanceof dic) {
                                                                        hmc hmcVar5 = q5dVar.notify_settings;
                                                                        if ((hmcVar5.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewChannel", hmcVar5.show_previews);
                                                                        }
                                                                        if ((q5dVar.notify_settings.flags & 4) != 0) {
                                                                            int i54 = rd7Var.c4.getInt("EnableChannel2", 0);
                                                                            int i55 = q5dVar.notify_settings.mute_until;
                                                                            if (i54 != i55) {
                                                                                editor3.putInt("EnableChannel2", i55);
                                                                                editor3.putBoolean("overwrite_channel", true);
                                                                                pm.h3(new i87(rd7Var, b3));
                                                                            }
                                                                        }
                                                                        editor = editor3;
                                                                        rd7Var.getNotificationsController().k0.c(q5dVar.notify_settings.android_sound, editor, 0L, 0L, 2);
                                                                    }
                                                                    editor = editor3;
                                                                }
                                                                hg7 messagesStorage = rd7Var.getMessagesStorage();
                                                                messagesStorage.a.b(new de7(messagesStorage, (byte) 14));
                                                                editor2 = editor;
                                                            }
                                                            long j12 = j4;
                                                            c50 c50Var = rd7Var.getNotificationsController().k0;
                                                            hmc hmcVar6 = q5dVar.notify_settings;
                                                            c50Var.getClass();
                                                            if (hmcVar6 != null) {
                                                                Utilities.e.b(new j50((Object) c50Var, j12, j5, (Object) hmcVar6, (byte) 12));
                                                            }
                                                            hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                                                            messagesStorage2.a.b(new de7(messagesStorage2, (byte) 14));
                                                            editor2 = editor;
                                                        }
                                                    } else if (e2dVar instanceof h7d) {
                                                        lja.n(rd7Var.currentAccount).A((h7d) e2dVar);
                                                    } else if (e2dVar instanceof g5d) {
                                                        rd7Var.V1().b((g5d) e2dVar);
                                                    } else if (e2dVar instanceof h5d) {
                                                        rd7Var.V1().c((h5d) e2dVar);
                                                    } else {
                                                        if (e2dVar instanceof q2d) {
                                                            q2d q2dVar = (q2d) e2dVar;
                                                            krb krbVar = (krb) rd7Var.W.f(-q2dVar.channel_id);
                                                            jlb O0 = rd7Var.O0(Long.valueOf(q2dVar.channel_id));
                                                            if (O0 != null) {
                                                                if (krbVar == null && (O0 instanceof mob) && !O0.left) {
                                                                    Utilities.d.b(new tz6(rd7Var, q2dVar, b3));
                                                                } else if (lc2.r0(O0) && krbVar != null && !rd7Var.H2(krbVar.id)) {
                                                                    krb krbVar2 = rd7Var.v2;
                                                                    if (krbVar2 != null) {
                                                                        i16 = i26;
                                                                    } else {
                                                                        i16 = i26;
                                                                    }
                                                                    rd7Var.V(0, krbVar.id, false);
                                                                    if ((!(O0 instanceof nob) || O0.kicked) && (i1 = rd7Var.i1(O0.id, false, null)) != null) {
                                                                        m4d m4dVar = new m4d();
                                                                        m4dVar.peer = rd7Var.C1(-O0.id);
                                                                        wwb wwbVar = new wwb();
                                                                        m4dVar.call = wwbVar;
                                                                        lwb lwbVar = i1.b;
                                                                        wwbVar.id = lwbVar.id;
                                                                        wwbVar.access_hash = lwbVar.access_hash;
                                                                        i1.p(wwbVar);
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(m4dVar.call);
                                                                        }
                                                                    }
                                                                }
                                                                i16 = i26;
                                                                if (!(O0 instanceof nob)) {
                                                                }
                                                                m4d m4dVar2 = new m4d();
                                                                m4dVar2.peer = rd7Var.C1(-O0.id);
                                                                wwb wwbVar2 = new wwb();
                                                                m4dVar2.call = wwbVar2;
                                                                lwb lwbVar2 = i1.b;
                                                                wwbVar2.id = lwbVar2.id;
                                                                wwbVar2.access_hash = lwbVar2.access_hash;
                                                                i1.p(wwbVar2);
                                                                if (VoIPService.getSharedInstance() != null) {
                                                                }
                                                            } else {
                                                                i16 = i26;
                                                            }
                                                            i30 = i25 | TLObject.FLAG_13;
                                                            rd7Var.h3(0, q2dVar.channel_id, true);
                                                        } else {
                                                            i16 = i26;
                                                            i27 = i25;
                                                            if (e2dVar instanceof a3d) {
                                                                a3d a3dVar = (a3d) e2dVar;
                                                                jlb O02 = rd7Var.O0(Long.valueOf(a3dVar.chat_id));
                                                                if (O02 != null && ((O02 instanceof fpb) || O02.kicked)) {
                                                                    jc2 i110 = rd7Var.i1(O02.id, false, null);
                                                                    if (i110 != null) {
                                                                        m4d m4dVar3 = new m4d();
                                                                        m4dVar3.peer = rd7Var.C1(-O02.id);
                                                                        wwb wwbVar3 = new wwb();
                                                                        m4dVar3.call = wwbVar3;
                                                                        lwb lwbVar3 = i110.b;
                                                                        wwbVar3.id = lwbVar3.id;
                                                                        wwbVar3.access_hash = lwbVar3.access_hash;
                                                                        i110.p(wwbVar3);
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(m4dVar3.call);
                                                                        }
                                                                    }
                                                                    krb krbVar3 = (krb) rd7Var.W.f(-O02.id);
                                                                    if (krbVar3 != null) {
                                                                        i31 = 0;
                                                                        rd7Var.V(0, krbVar3.id, false);
                                                                        i30 = i27 | TLObject.FLAG_13;
                                                                        rd7Var.h3(i31, a3dVar.chat_id, true);
                                                                    }
                                                                }
                                                                i31 = 0;
                                                                i30 = i27 | TLObject.FLAG_13;
                                                                rd7Var.h3(i31, a3dVar.chat_id, true);
                                                            } else {
                                                                if (e2dVar instanceof b3d) {
                                                                    b3d b3dVar = (b3d) e2dVar;
                                                                    ylc ylcVar4 = b3dVar.peer;
                                                                    long j13 = ylcVar4.channel_id;
                                                                    if (j13 == 0) {
                                                                        j13 = ylcVar4.chat_id;
                                                                    }
                                                                    jlb O03 = rd7Var.O0(Long.valueOf(j13));
                                                                    if (O03 != null) {
                                                                        O03.default_banned_rights = b3dVar.default_banned_rights;
                                                                        pm.h3(new u87(rd7Var, O03, (byte) 1));
                                                                    }
                                                                } else if (e2dVar instanceof i2d) {
                                                                    i2d i2dVar = (i2d) e2dVar;
                                                                    rd7Var.getMediaDataController().n2(n57.G1(i2dVar.peer), i2dVar);
                                                                } else if (e2dVar instanceof n7d) {
                                                                    rd7Var.getMediaDataController().d1(0, false, true);
                                                                } else if (e2dVar instanceof o7d) {
                                                                    o7d o7dVar = (o7d) e2dVar;
                                                                    if (o7dVar.masks) {
                                                                        i43 = 1;
                                                                    } else if (!o7dVar.emojis) {
                                                                        i43 = 0;
                                                                    }
                                                                    rd7Var.getMediaDataController().T1(i43, o7dVar.order);
                                                                } else {
                                                                    boolean z14 = e2dVar instanceof x6d;
                                                                    if (z14) {
                                                                        rd7Var.getMediaDataController().Y0(true);
                                                                    } else if (z14) {
                                                                        rd7Var.getMediaDataController().c1(true);
                                                                    } else if (e2dVar instanceof b7d) {
                                                                        rd7Var.L1(0L, true);
                                                                    } else if (e2dVar instanceof f7d) {
                                                                        c.F(rd7Var.currentAccount).c0((f7d) e2dVar);
                                                                    } else if (e2dVar instanceof c8d) {
                                                                        c.F(rd7Var.currentAccount).d0((c8d) e2dVar);
                                                                    } else if (e2dVar instanceof d8d) {
                                                                        c.F(rd7Var.currentAccount).e0((d8d) e2dVar);
                                                                    } else if (e2dVar instanceof f8d) {
                                                                        c.F(rd7Var.currentAccount).g.p(((f8d) e2dVar).session);
                                                                    } else if (e2dVar instanceof i4d) {
                                                                        rd7Var.getMediaDataController().Z0(false, false, true, 2);
                                                                    } else if (e2dVar instanceof j3d) {
                                                                        rd7Var.getContactsController().l();
                                                                    } else if (e2dVar instanceof o5d) {
                                                                        rd7Var.getMediaDataController().b(((o5d) e2dVar).stickerset);
                                                                    } else if (e2dVar instanceof a7d) {
                                                                        rd7Var.e4.edit().putLong("lastGifLoadTime", 0L).commit();
                                                                    } else if (e2dVar instanceof y6d) {
                                                                        rd7Var.e4.edit().putLong("lastStickersLoadTime", 0L).commit();
                                                                    } else {
                                                                        if (e2dVar instanceof y3d) {
                                                                            y3d y3dVar = (y3d) e2dVar;
                                                                            ylc ylcVar5 = y3dVar.peer;
                                                                            long j14 = ylcVar5.user_id;
                                                                            if (j14 == 0) {
                                                                                long j15 = ylcVar5.channel_id;
                                                                                j14 = j15 != 0 ? -j15 : -ylcVar5.chat_id;
                                                                            }
                                                                            long j16 = j14;
                                                                            ylc ylcVar6 = y3dVar.saved_peer_id;
                                                                            long n2 = ylcVar6 != null ? pth.n(ylcVar6) : y3dVar.top_msg_id;
                                                                            rd7Var.getMediaDataController().D1(j16, n2, y3dVar.draft);
                                                                            rd7Var.getMediaDataController().V1(j16, n2, y3dVar.draft, null, true);
                                                                            i29 = i23;
                                                                            i28 = i21;
                                                                            z2 = true;
                                                                        } else if (e2dVar instanceof p7d) {
                                                                            rd7Var.S1().h0(((p7d) e2dVar).stealth_mode);
                                                                        } else if (e2dVar instanceof o6d) {
                                                                            rd7Var.getMediaDataController().g1(false, false);
                                                                        } else if (e2dVar instanceof n6d) {
                                                                            rd7Var.getMediaDataController().g1(true, false);
                                                                        } else if (e2dVar instanceof f5d) {
                                                                            f5d f5dVar = (f5d) e2dVar;
                                                                            rd7Var.getMediaDataController().k1(f5dVar.stickerset, f5dVar.emojis, f5dVar.masks);
                                                                        } else if (e2dVar instanceof c6d) {
                                                                            c6d c6dVar = (c6d) e2dVar;
                                                                            long j17 = -pth.n(c6dVar.peer);
                                                                            ArrayList h = rd7Var.m4.h(j17);
                                                                            h.remove(Integer.valueOf(c6dVar.topic_id));
                                                                            if (c6dVar.pinned) {
                                                                                h.add(0, Integer.valueOf(c6dVar.topic_id));
                                                                            }
                                                                            rd7Var.m4.a(j17, h, true);
                                                                        } else {
                                                                            boolean z15 = false;
                                                                            if (e2dVar instanceof d6d) {
                                                                                d6d d6dVar = (d6d) e2dVar;
                                                                                long n3 = pth.n(d6dVar.peer);
                                                                                ArrayList<Integer> arrayList22 = d6dVar.order;
                                                                                t5f t5fVar = rd7Var.m4;
                                                                                long j18 = -n3;
                                                                                if (arrayList22 != null) {
                                                                                    t5fVar.a(j18, arrayList22, true);
                                                                                } else {
                                                                                    t5fVar.getClass();
                                                                                    pm.h3(new po2((Object) t5fVar, j18, z15, (byte) 6));
                                                                                }
                                                                            } else if (e2dVar instanceof b4d) {
                                                                                b4d b4dVar = (b4d) e2dVar;
                                                                                rd7Var.m4.s(pth.n(b4dVar.peer), b4dVar);
                                                                            } else if (e2dVar instanceof r4d) {
                                                                                r4d r4dVar = (r4d) e2dVar;
                                                                                jc2 jc2Var = (jc2) rd7Var.i1.f(r4dVar.call.id);
                                                                                if (jc2Var != null) {
                                                                                    jc2Var.q(r4dVar, false);
                                                                                }
                                                                                if (VoIPService.getSharedInstance() != null) {
                                                                                    VoIPService.getSharedInstance().onGroupCallParticipantsUpdate(r4dVar);
                                                                                }
                                                                            } else if (e2dVar instanceof m4d) {
                                                                                m4d m4dVar4 = (m4d) e2dVar;
                                                                                if (m4dVar4.live_story) {
                                                                                    rd7Var.getNotificationCenter().k(jq7.y2, Long.valueOf(pth.n(m4dVar4.peer)), m4dVar4.call);
                                                                                }
                                                                                jc2 jc2Var2 = (jc2) rd7Var.i1.f(m4dVar4.call.id);
                                                                                if (jc2Var2 != null) {
                                                                                    jc2Var2.p(m4dVar4.call);
                                                                                    jlb O04 = rd7Var.O0(Long.valueOf(jc2Var2.c));
                                                                                    if (O04 != null) {
                                                                                        O04.call_active = m4dVar4.call instanceof vwb;
                                                                                    }
                                                                                } else {
                                                                                    ylc ylcVar7 = m4dVar4.peer;
                                                                                    if (ylcVar7 != null && (P02 = rd7Var.P0((j3 = -pth.n(ylcVar7)))) != null && ((j0cVar = P02.call) == null || j0cVar.id != m4dVar4.call.id)) {
                                                                                        rd7Var.h3(0, j3, true);
                                                                                    }
                                                                                }
                                                                                if (VoIPService.getSharedInstance() != null) {
                                                                                    VoIPService.getSharedInstance().onGroupCallUpdated(m4dVar4.call);
                                                                                }
                                                                            } else if (e2dVar instanceof y5d) {
                                                                                xmc xmcVar = ((y5d) e2dVar).phone_call;
                                                                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                                                                if (i21.a) {
                                                                                    xc4.b("Received call in update: " + xmcVar);
                                                                                    qm8.r(xmcVar.id, new StringBuilder("call id "));
                                                                                }
                                                                                VoIPDebugToSend voIPDebugToSend = rd7Var.k1;
                                                                                if (voIPDebugToSend != null && (xmcVar instanceof inc)) {
                                                                                    inc incVar = (inc) xmcVar;
                                                                                    voIPDebugToSend.done(incVar.id, incVar.need_debug);
                                                                                }
                                                                                if (xmcVar instanceof knc) {
                                                                                    if ((rd7Var.f3 / 1000) + xmcVar.date >= rd7Var.getConnectionsManager().getCurrentTime()) {
                                                                                        if (or7.c(a.b).a()) {
                                                                                            z7 = false;
                                                                                        } else if (!a.x && a.w) {
                                                                                            z7 = true;
                                                                                        } else if (i21.a) {
                                                                                            xc4.b("Ignoring incoming call because notifications are disabled in system");
                                                                                        }
                                                                                        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                                                                                        try {
                                                                                        } catch (Throwable th) {
                                                                                            xc4.f(th);
                                                                                        }
                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                            if (re.b(a.b, "android.permission.READ_PHONE_STATE") == 0) {
                                                                                                z9 = telephonyManager.getCallStateForSubscription() == 0;
                                                                                            }
                                                                                            z8 = true;
                                                                                            xc4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                            if (sharedInstance != null && VoIPService.callIShouldHavePutIntoIntent == null && z8) {
                                                                                                if (i21.a) {
                                                                                                    qm8.r(xmcVar.id, new StringBuilder("Starting service for call "));
                                                                                                }
                                                                                                VoIPService.callIShouldHavePutIntoIntent = xmcVar;
                                                                                                xc4.d("set VoIPService.callIShouldHavePutIntoIntent = " + xmcVar);
                                                                                                Intent intent = new Intent(a.b, (Class<?>) VoIPService.class);
                                                                                                intent.putExtra("is_outgoing", false);
                                                                                                intent.putExtra("user_id", xmcVar.participant_id == rd7Var.getUserConfig().e() ? xmcVar.admin_id : xmcVar.participant_id);
                                                                                                intent.putExtra("account", rd7Var.currentAccount);
                                                                                                intent.putExtra("notifications_disabled", z7);
                                                                                                try {
                                                                                                    int i56 = Build.VERSION.SDK_INT;
                                                                                                    if (i56 >= 33) {
                                                                                                        intent.putExtra("accept", true);
                                                                                                        VoIPPreNotificationService.show(a.b, intent, xmcVar);
                                                                                                    } else if (z7 || i56 < 26) {
                                                                                                        a.b.startService(intent);
                                                                                                    } else {
                                                                                                        a.b.startForegroundService(intent);
                                                                                                    }
                                                                                                    if (a.x || !a.w) {
                                                                                                        rd7Var.f4 = true;
                                                                                                    }
                                                                                                } catch (Throwable th2) {
                                                                                                    xc4.f(th2);
                                                                                                }
                                                                                            } else if (sharedInstance != null || sharedInstance.getAccount() == rd7Var.currentAccount || sharedInstance.getUser() == null || sharedInstance.getUser().id != rd7Var.getUserConfig().e()) {
                                                                                                if (i21.a) {
                                                                                                    xc4.b("Auto-declining call " + xmcVar.id + " because there's already active one");
                                                                                                }
                                                                                                zje zjeVar = new zje();
                                                                                                f3c f3cVar = new f3c();
                                                                                                zjeVar.peer = f3cVar;
                                                                                                f3cVar.access_hash = xmcVar.access_hash;
                                                                                                f3cVar.id = xmcVar.id;
                                                                                                zjeVar.reason = new zmc();
                                                                                                xc4.d("discardCall " + zjeVar.reason);
                                                                                                rd7Var.getConnectionsManager().sendRequest(zjeVar, new w77(rd7Var, (byte) 10));
                                                                                            }
                                                                                        }
                                                                                        z8 = z9;
                                                                                        xc4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                        if (sharedInstance != null) {
                                                                                        }
                                                                                        if (sharedInstance != null) {
                                                                                        }
                                                                                        if (i21.a) {
                                                                                        }
                                                                                        zje zjeVar2 = new zje();
                                                                                        f3c f3cVar2 = new f3c();
                                                                                        zjeVar2.peer = f3cVar2;
                                                                                        f3cVar2.access_hash = xmcVar.access_hash;
                                                                                        f3cVar2.id = xmcVar.id;
                                                                                        zjeVar2.reason = new zmc();
                                                                                        xc4.d("discardCall " + zjeVar2.reason);
                                                                                        rd7Var.getConnectionsManager().sendRequest(zjeVar2, new w77(rd7Var, (byte) 10));
                                                                                    } else if (i21.a) {
                                                                                        xc4.b("ignoring too old call");
                                                                                    }
                                                                                } else if (sharedInstance == null || sharedInstance.getAccount() != rd7Var.currentAccount || xmcVar == null) {
                                                                                    if (xmcVar instanceof inc) {
                                                                                        VoIPPreNotificationService.dismiss(a.b, false);
                                                                                    }
                                                                                    if (VoIPService.callIShouldHavePutIntoIntent != null) {
                                                                                        if (i21.a) {
                                                                                            xc4.b("Updated the call while the service is starting");
                                                                                        }
                                                                                        if (xmcVar.id == VoIPService.callIShouldHavePutIntoIntent.id) {
                                                                                            if (xmcVar instanceof inc) {
                                                                                                xmcVar = null;
                                                                                            }
                                                                                            VoIPService.callIShouldHavePutIntoIntent = xmcVar;
                                                                                            xc4.d("(2) set VoIPService.callIShouldHavePutIntoIntent = " + VoIPService.callIShouldHavePutIntoIntent);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    sharedInstance.onCallUpdated(xmcVar);
                                                                                }
                                                                            } else if (e2dVar instanceof x3d) {
                                                                                x3d x3dVar = (x3d) e2dVar;
                                                                                urb urbVar3 = x3dVar.peer;
                                                                                if (urbVar3 instanceof vrb) {
                                                                                    ylc ylcVar8 = ((vrb) urbVar3).peer;
                                                                                    long j19 = ylcVar8.user_id;
                                                                                    if (j19 != 0) {
                                                                                        j2 = j19;
                                                                                    } else {
                                                                                        long j20 = ylcVar8.chat_id;
                                                                                        j2 = j20 != 0 ? -j20 : -ylcVar8.channel_id;
                                                                                    }
                                                                                } else {
                                                                                    j2 = 0;
                                                                                }
                                                                                rd7Var.getMessagesStorage().M1(j2, x3dVar.unread);
                                                                                krb krbVar4 = (krb) rd7Var.W.f(j2);
                                                                                if (krbVar4 != null) {
                                                                                    boolean z16 = krbVar4.unread_mark;
                                                                                    boolean z17 = x3dVar.unread;
                                                                                    if (z16 != z17) {
                                                                                        krbVar4.unread_mark = z17;
                                                                                        if (krbVar4.unread_count == 0) {
                                                                                            rd7Var.s2(j2, 0L);
                                                                                        }
                                                                                        i30 = i27 | 256;
                                                                                        i41 |= 64;
                                                                                    }
                                                                                }
                                                                                i30 = i27;
                                                                            } else if (e2dVar instanceof a5d) {
                                                                                a5d a5dVar = (a5d) e2dVar;
                                                                                rd7Var.getNotificationCenter().k(jq7.h1, Long.valueOf(a5dVar.poll_id), a5dVar.poll, a5dVar.results);
                                                                            } else if (e2dVar instanceof v5d) {
                                                                                v5d v5dVar = (v5d) e2dVar;
                                                                                ylc ylcVar9 = v5dVar.peer;
                                                                                rd7Var.K4(ylcVar9 instanceof umc ? ylcVar9.user_id : -(ylcVar9 instanceof smc ? ylcVar9.chat_id : ylcVar9.channel_id), v5dVar.settings);
                                                                            } else if (e2dVar instanceof u5d) {
                                                                                rd7Var.getNotificationCenter().k(jq7.k1, e2dVar);
                                                                            } else if (e2dVar instanceof c5d) {
                                                                                c5d c5dVar = (c5d) e2dVar;
                                                                                long G1 = n57.G1(c5dVar.peer);
                                                                                long A = nva.t(rd7Var.currentAccount).A(c5dVar.msg_id, G1);
                                                                                if (A != 0) {
                                                                                    n57.g(rd7Var.currentAccount, c5dVar.reactions, (int) A, nva.t(rd7Var.currentAccount).y(gva.a(c5dVar.msg_id, G1), c5dVar.reactions), true);
                                                                                }
                                                                                rd7Var.getNotificationCenter().k(jq7.q1, Long.valueOf(G1), Integer.valueOf(c5dVar.msg_id), c5dVar.reactions);
                                                                            } else if (e2dVar instanceof y4d) {
                                                                                y4d y4dVar = (y4d) e2dVar;
                                                                                rd7Var.getNotificationCenter().k(jq7.r1, Long.valueOf(pth.n(y4dVar.peer)), Integer.valueOf(y4dVar.msg_id), y4dVar.extended_media);
                                                                            } else if (e2dVar instanceof t7d) {
                                                                                eve.I1(null, null, ((t7d) e2dVar).theme, rd7Var.currentAccount, true);
                                                                            } else if (e2dVar instanceof t3d) {
                                                                                rd7Var.n3(true, null);
                                                                            } else if (e2dVar instanceof u3d) {
                                                                                rd7Var.n3(true, null);
                                                                            } else if (e2dVar instanceof v3d) {
                                                                                rd7Var.n3(true, null);
                                                                            } else if (e2dVar instanceof w6d) {
                                                                                rd7Var.getNotificationCenter().k(jq7.E1, new Object[0]);
                                                                            } else if (e2dVar instanceof j8d) {
                                                                                rd7Var.getNotificationCenter().k(jq7.B1, Long.valueOf(((j8d) e2dVar).query_id));
                                                                            } else if (e2dVar instanceof h2d) {
                                                                                rd7Var.getMediaDataController().H0();
                                                                            } else if (e2dVar instanceof t4d) {
                                                                                t4d t4dVar = (t4d) e2dVar;
                                                                                mr0.b(rd7Var.currentAccount).a(pth.n(t4dVar.peer), t4dVar.query_id, t4dVar.result);
                                                                            } else if (e2dVar instanceof j2d) {
                                                                                j2d j2dVar = (j2d) e2dVar;
                                                                                rd7Var.getNotificationCenter().k(jq7.U2, Long.valueOf(j2dVar.bot_id), j2dVar.button);
                                                                            } else {
                                                                                if (e2dVar instanceof k2d) {
                                                                                    k2d k2dVar = (k2d) e2dVar;
                                                                                    x8d c2 = rd7Var.c2(k2dVar.bot_id);
                                                                                    if (c2 != null) {
                                                                                        c2.bot_profile_widget = k2dVar.widget;
                                                                                        rd7Var.getMessagesStorage().r2(c2, true);
                                                                                        i28 = i21;
                                                                                        rd7Var.getNotificationCenter().k(i28, Long.valueOf(k2dVar.bot_id), c2);
                                                                                    } else {
                                                                                        i28 = i21;
                                                                                    }
                                                                                } else {
                                                                                    i28 = i21;
                                                                                    if (e2dVar instanceof l2d) {
                                                                                        l2d l2dVar = (l2d) e2dVar;
                                                                                        x8d c22 = rd7Var.c2(l2dVar.bot_id);
                                                                                        if (c22 != null && (ohbVar = c22.bot_profile_widget) != null) {
                                                                                            ohbVar.chat_data = l2dVar.chat_data;
                                                                                            rd7Var.getMessagesStorage().r2(c22, true);
                                                                                        }
                                                                                        l9g.t(rd7Var.currentAccount, l2dVar.chat_data, l2dVar.bot_id);
                                                                                    } else if (e2dVar instanceof j6d) {
                                                                                        j6d j6dVar = (j6d) e2dVar;
                                                                                        i29 = i23;
                                                                                        rd7Var.getNotificationCenter().k(i29, Long.valueOf(-j6dVar.channel_id), Integer.valueOf(j6dVar.top_msg_id), Integer.valueOf(j6dVar.read_max_id), 0);
                                                                                        if (j6dVar.broadcast_id != 0) {
                                                                                            rd7Var.getMessagesStorage().l2(j6dVar.read_max_id, 0, j6dVar.broadcast_id, j6dVar.broadcast_post);
                                                                                            rd7Var.getNotificationCenter().k(jq7.A, Long.valueOf(j6dVar.broadcast_id), Integer.valueOf(j6dVar.broadcast_post), Integer.valueOf(j6dVar.read_max_id));
                                                                                        }
                                                                                    } else {
                                                                                        i29 = i23;
                                                                                        if (e2dVar instanceof k6d) {
                                                                                            k6d k6dVar = (k6d) e2dVar;
                                                                                            rd7Var.getNotificationCenter().k(i29, Long.valueOf(-k6dVar.channel_id), Integer.valueOf(k6dVar.top_msg_id), 0, Integer.valueOf(k6dVar.read_max_id));
                                                                                        } else if (e2dVar instanceof t6d) {
                                                                                            t6d t6dVar = (t6d) e2dVar;
                                                                                            rd7Var.getNotificationCenter().k(i22, Long.valueOf(-t6dVar.channel_id), Long.valueOf(pth.n(t6dVar.saved_peer_id)), Integer.valueOf(t6dVar.read_max_id), 0);
                                                                                            rd7Var.getMessagesStorage().l2(t6dVar.read_max_id, 0, t6dVar.channel_id, pth.n(t6dVar.saved_peer_id));
                                                                                        } else {
                                                                                            if (e2dVar instanceof u6d) {
                                                                                                u6d u6dVar = (u6d) e2dVar;
                                                                                                rd7Var.getNotificationCenter().k(i22, Long.valueOf(-u6dVar.channel_id), Long.valueOf(pth.n(u6dVar.saved_peer_id)), 0, Integer.valueOf(u6dVar.read_max_id));
                                                                                            } else if (e2dVar instanceof t5d) {
                                                                                                t5d t5dVar = (t5d) e2dVar;
                                                                                                long G12 = n57.G1(t5dVar.peer);
                                                                                                if (G12 > 0) {
                                                                                                    x8d c23 = rd7Var.c2(G12);
                                                                                                    if (c23 != null) {
                                                                                                        int i57 = t5dVar.ttl_period;
                                                                                                        c23.ttl_period = i57;
                                                                                                        int i58 = c23.flags;
                                                                                                        if (i57 == 0) {
                                                                                                            c23.flags = i58 & (-16385);
                                                                                                        } else {
                                                                                                            c23.flags = i58 | TLObject.FLAG_14;
                                                                                                        }
                                                                                                    }
                                                                                                    x8dVar = c23;
                                                                                                    P0 = null;
                                                                                                } else {
                                                                                                    P0 = rd7Var.P0(-G12);
                                                                                                    if (P0 != null) {
                                                                                                        int i59 = t5dVar.ttl_period;
                                                                                                        P0.ttl_period = i59;
                                                                                                        boolean z18 = P0 instanceof olb;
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
                                                                                                    x8dVar = null;
                                                                                                }
                                                                                                if (P0 != null) {
                                                                                                    jq7 notificationCenter = rd7Var.getNotificationCenter();
                                                                                                    int i61 = jq7.V;
                                                                                                    Boolean bool3 = Boolean.FALSE;
                                                                                                    notificationCenter.k(i61, P0, 0, bool3, bool3);
                                                                                                    rd7Var.getMessagesStorage().U1(P0, false);
                                                                                                } else if (x8dVar != null) {
                                                                                                    rd7Var.getNotificationCenter().k(i28, Long.valueOf(G12), x8dVar);
                                                                                                    rd7Var.getMessagesStorage().r2(x8dVar, false);
                                                                                                }
                                                                                                hg7 messagesStorage3 = rd7Var.getMessagesStorage();
                                                                                                messagesStorage3.a.b(new ie7(messagesStorage3, t5dVar.ttl_period, G12, (byte) 1));
                                                                                                krb krbVar5 = (krb) rd7Var.W.f(G12);
                                                                                                if (krbVar5 != null) {
                                                                                                    krbVar5.ttl_period = t5dVar.ttl_period;
                                                                                                    rd7Var.getNotificationCenter().k(2, 0);
                                                                                                }
                                                                                            } else if (e2dVar instanceof x5d) {
                                                                                                rd7Var.getMemberRequestsController().b((x5d) e2dVar);
                                                                                            } else if (e2dVar instanceof c7d) {
                                                                                                rd7Var.getMediaDataController().D0.g(true);
                                                                                            } else if (e2dVar instanceof u7d) {
                                                                                                u7d u7dVar = (u7d) e2dVar;
                                                                                                if (i21.a) {
                                                                                                    StringBuilder sb = new StringBuilder("Transcription update received, pending=");
                                                                                                    sb.append(u7dVar.pending);
                                                                                                    sb.append(" id=");
                                                                                                    sb.append(u7dVar.transcription_id);
                                                                                                    sb.append(" text=");
                                                                                                    s98.q(u7dVar.text, sb);
                                                                                                }
                                                                                                if ((!u7dVar.pending || !TextUtils.isEmpty(u7dVar.text)) && (u7dVar.pending || !l9f.h(null, u7dVar.transcription_id, u7dVar.text))) {
                                                                                                    rd7Var.getMessagesStorage().i2(u7dVar.msg_id, pth.n(u7dVar.peer), u7dVar.transcription_id, u7dVar.text, !u7dVar.pending);
                                                                                                    rd7Var.getNotificationCenter().k(jq7.C1, null, Long.valueOf(u7dVar.transcription_id), u7dVar.text, null, Boolean.valueOf(!u7dVar.pending));
                                                                                                }
                                                                                            } else if (e2dVar instanceof e7d) {
                                                                                                e7d e7dVar = (e7d) e2dVar;
                                                                                                rd7Var.S1().t0(pth.n(e7dVar.peer), e7dVar.story_id, e7dVar.reaction);
                                                                                            } else if (e2dVar instanceof y2d) {
                                                                                                y2d y2dVar = (y2d) e2dVar;
                                                                                                nlb P03 = rd7Var.P0(y2dVar.channel_id);
                                                                                                if (P03 != null) {
                                                                                                    boolean z19 = P03.view_forum_as_messages;
                                                                                                    boolean z20 = y2dVar.enabled;
                                                                                                    if (z19 != z20) {
                                                                                                        P03.view_forum_as_messages = z20;
                                                                                                        int i62 = P03.flags2;
                                                                                                        if (z20) {
                                                                                                            P03.flags2 = i62 | 64;
                                                                                                        } else {
                                                                                                            P03.flags2 = i62 & (-65);
                                                                                                        }
                                                                                                        rd7Var.getMessagesStorage().U1(P03, false);
                                                                                                    }
                                                                                                } else {
                                                                                                    rd7Var.getMessagesController().h3(0, y2dVar.channel_id, true);
                                                                                                }
                                                                                                krb U0 = rd7Var.U0(-y2dVar.channel_id);
                                                                                                if (U0 != null) {
                                                                                                    boolean z21 = U0.view_forum_as_messages;
                                                                                                    boolean z22 = y2dVar.enabled;
                                                                                                    if (z21 != z22) {
                                                                                                        U0.view_forum_as_messages = z22;
                                                                                                        hg7 messagesStorage4 = rd7Var.getMessagesStorage();
                                                                                                        messagesStorage4.a.b(new df7(messagesStorage4, -y2dVar.channel_id, y2dVar.enabled, (byte) 1));
                                                                                                    }
                                                                                                } else {
                                                                                                    hg7 messagesStorage5 = rd7Var.getMessagesStorage();
                                                                                                    messagesStorage5.a.b(new df7(messagesStorage5, -y2dVar.channel_id, y2dVar.enabled, (byte) 1));
                                                                                                }
                                                                                            } else if ((e2dVar instanceof f6d) || (e2dVar instanceof z6d)) {
                                                                                                i22 = i22;
                                                                                                rd7Var.J1().h(e2dVar);
                                                                                            } else if (!p29.f(rd7Var.currentAccount).j(e2dVar, null, 0)) {
                                                                                                if (e2dVar instanceof r5d) {
                                                                                                    SharedPreferences.Editor edit = rd7Var.d4.edit();
                                                                                                    long currentTimeMillis = System.currentTimeMillis();
                                                                                                    rd7Var.T3 = currentTimeMillis;
                                                                                                    SharedPreferences.Editor putLong = edit.putLong("paidReactionsAnonymousTime", currentTimeMillis);
                                                                                                    long a2 = qci.a(((r5d) e2dVar).privacy);
                                                                                                    rd7Var.U3 = Long.valueOf(a2);
                                                                                                    putLong.putLong("paidReactionsDialogId", a2).apply();
                                                                                                    rd7Var.l5 = false;
                                                                                                } else if (e2dVar instanceof p6d) {
                                                                                                    rd7Var.getNotificationCenter().k(jq7.S, e2dVar);
                                                                                                } else if (e2dVar instanceof k4d) {
                                                                                                    vo7.a(rd7Var.currentAccount, ((k4d) e2dVar).settings);
                                                                                                } else if (e2dVar instanceof n4d) {
                                                                                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                                                                                    if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                                                                                                        conferenceCall.applyUpdate(null, (n4d) e2dVar, true, null);
                                                                                                    }
                                                                                                } else if (e2dVar instanceof f3d) {
                                                                                                    f3d f3dVar = (f3d) e2dVar;
                                                                                                    i22 = i22;
                                                                                                    rd7Var.I5(f3dVar.chat_id, f3dVar.user_id, f3dVar.rank);
                                                                                                } else {
                                                                                                    i22 = i22;
                                                                                                    if (e2dVar instanceof f2d) {
                                                                                                        rd7Var.E0().a(((f2d) e2dVar).settings);
                                                                                                    } else if (e2dVar instanceof g2d) {
                                                                                                        td tdVar = rd7Var.p4;
                                                                                                        if (tdVar != null) {
                                                                                                            tdVar.a();
                                                                                                        }
                                                                                                    } else if (e2dVar instanceof h8d) {
                                                                                                        rd7Var.s((h8d) e2dVar);
                                                                                                    } else if (e2dVar instanceof g8d) {
                                                                                                        rd7Var.r((g8d) e2dVar);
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
                rd7Var.getNotificationCenter().k(jq7.h0, new Object[0]);
            } else {
                z6 = false;
            }
            rd7Var.getMessagesStorage().s2(arrayList24, true);
            rd7Var.getMessagesStorage().s2(arrayList23, z6);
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
                a9c a9cVar = (a9c) obj;
                long G13 = n57.G1(a9cVar.peer_id);
                long G14 = n57.G1(a9cVar.from_id);
                x8d c24 = rd7Var.c2(G13);
                if (c24 != null) {
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof bbc) {
                        if (((bbc) b9cVar).new_value) {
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
                        jq7 notificationCenter2 = rd7Var.getNotificationCenter();
                        Object[] objArr = new Object[2];
                        objArr[0] = Long.valueOf(G13);
                        objArr[c] = c24;
                        notificationCenter2.k(i4, objArr);
                        rd7Var.getMessagesStorage().r2(c24, false);
                    }
                }
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            for (int i64 = 0; i64 < size6; i64++) {
                rd7Var.getMediaDataController().w0(((Long) arrayList4.get(i64)).longValue());
            }
        }
        if (xj6Var != null) {
            int m = xj6Var.m();
            for (int i65 = 0; i65 < m; i65++) {
                jc2 jc2Var3 = (jc2) rd7Var.j1.f(xj6Var.j(i65));
                if (jc2Var3 != null) {
                    rd7Var.getAccountInstance();
                    jc2Var3.r(i2, (ArrayList) xj6Var.n(i65));
                }
            }
        }
        if (longSparseIntArray != null) {
            int size7 = longSparseIntArray.size();
            for (int i66 = 0; i66 < size7; i66++) {
                n6a A2 = rd7Var.getSendMessagesHelper().A(longSparseIntArray.keyAt(i66));
                if (A2 != null) {
                    A2.b(longSparseIntArray.valueAt(i66));
                }
            }
        }
        if (xj6Var2 != null) {
            int i67 = 1;
            rd7Var.getNotificationCenter().k(jq7.y0, xj6Var2);
            int i68 = 0;
            for (int i69 = i5; i68 < i69; i69 = 3) {
                if (i68 == i67) {
                    xj6Var12 = rd7Var.E1;
                    i13 = 1;
                } else if (i68 == 2) {
                    xj6Var12 = rd7Var.G1;
                    i13 = 3;
                } else {
                    xj6Var12 = rd7Var.C1;
                    i13 = 0;
                }
                int m2 = xj6Var2.m();
                int i70 = 0;
                while (i70 < m2) {
                    long j21 = xj6Var2.j(i70);
                    ArrayList arrayList25 = (ArrayList) xj6Var12.f(j21);
                    xj6Var12.l(j21);
                    if (arrayList25 != null) {
                        xcd xcdVar = (xcd) xj6Var2.n(i70);
                        ArrayList arrayList26 = new ArrayList();
                        if ((xcdVar instanceof hdd) || (xcdVar instanceof idd)) {
                            int size8 = arrayList25.size();
                            j = 0;
                            for (int i71 = 0; i71 < size8; i71++) {
                                ((n57) arrayList25.get(i71)).k.media.webpage = xcdVar;
                                if (i71 == 0) {
                                    j = ((n57) arrayList25.get(i71)).D0();
                                    uo5.S(((n57) arrayList25.get(i71)).k);
                                }
                                arrayList26.add(((n57) arrayList25.get(i71)).k);
                            }
                        } else {
                            xj6Var12.k(xcdVar.id, arrayList25);
                            j = 0;
                        }
                        if (!arrayList26.isEmpty()) {
                            rd7Var.getMessagesStorage().o1(rd7Var.getDownloadController().l(), i13, 0L, arrayList26, true);
                            jq7 notificationCenter3 = rd7Var.getNotificationCenter();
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
                xc7[] xc7VarArr = rd7Var.Q;
                if (i73 >= xc7VarArr.length) {
                    break;
                }
                xc7 xc7Var = xc7VarArr[i73];
                if (xc7Var != null && (xc7Var.g & i8) != 0) {
                    z2 = true;
                    break;
                }
                i73++;
            }
            if (!z2 && (i8 & 64) != 0 && rd7Var.m0()) {
                z2 = true;
            }
        }
        if (xj6Var3 != null) {
            int m3 = xj6Var3.m();
            boolean z23 = false;
            for (int i74 = 0; i74 < m3; i74++) {
                if (rd7Var.E5(0, xj6Var3.j(i74), (ArrayList) xj6Var3.n(i74))) {
                    z23 = true;
                }
            }
            if (rd7Var.p(arrayList5) || (!z23 && z2)) {
                rd7Var.m5(null);
            }
        } else {
            boolean p = rd7Var.p(arrayList5);
            if (!z2 && !p) {
                xj6Var10 = xj6Var4;
                z3 = false;
                if (xj6Var10 != null) {
                    int m4 = xj6Var10.m();
                    for (int i75 = 0; i75 < m4; i75++) {
                        rd7Var.E5(1, xj6Var10.j(i75), (ArrayList) xj6Var10.n(i75));
                    }
                }
                xj6Var11 = xj6Var5;
                if (xj6Var11 != null) {
                    int m5 = xj6Var11.m();
                    boolean z24 = z3;
                    int i76 = 0;
                    while (i76 < m5) {
                        long j22 = xj6Var11.j(i76);
                        ArrayList arrayList27 = (ArrayList) xj6Var11.n(i76);
                        int size9 = arrayList27.size();
                        SparseBooleanArray sparseBooleanArray = null;
                        int i77 = 0;
                        while (i77 < size9) {
                            n57 n57Var3 = (n57) arrayList27.get(i77);
                            if (j22 > 0) {
                                if (sparseBooleanArray == null) {
                                    sparseBooleanArray = new SparseBooleanArray();
                                }
                                int j1 = n57Var3.j1();
                                a9c a9cVar2 = n57Var3.k;
                                if (a9cVar2 == null) {
                                    i12 = m5;
                                } else {
                                    sfc sfcVar = a9cVar2.reactions;
                                    i12 = m5;
                                    if (sfcVar != null) {
                                        for (int i78 = 0; i78 < sfcVar.recent_reactions.size(); i78++) {
                                            if (sfcVar.recent_reactions.get(i78).unread) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                sparseBooleanArray.put(j1, z4);
                                a9c a9cVar3 = n57Var3.k;
                                if ((a9cVar3 instanceof ogc) && (a9cVar3.action instanceof bac) && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().processMessageUpdate(n57Var3);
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
                            rd7Var = this;
                        } else {
                            rd7Var = this;
                        }
                        ArrayList arrayList28 = (ArrayList) rd7Var.X.f(j22);
                        if (arrayList28 != null) {
                            for (int i80 = 0; i80 < arrayList28.size(); i80++) {
                                n57 n57Var4 = (n57) arrayList28.get(i80);
                                int size10 = arrayList27.size();
                                for (int i81 = 0; i81 < size10; i81++) {
                                    n57 n57Var5 = (n57) arrayList27.get(i81);
                                    if (n57Var4.j1() == n57Var5.j1()) {
                                        arrayList28.set(i80, n57Var5);
                                        ylc ylcVar10 = n57Var5.k.peer_id;
                                        if (ylcVar10 != null && ylcVar10.channel_id == 0) {
                                            rd7Var.a0.put(n57Var5.j1(), n57Var5);
                                        }
                                    } else if (n57Var4.D0() == n57Var5.D0() && (n57Var4.k.action instanceof mbc) && (n57Var = n57Var4.C) != null && n57Var.j1() == n57Var5.j1()) {
                                        n57Var4.C = n57Var5;
                                        n57Var4.r0(null, null);
                                    }
                                    z24 = true;
                                    break;
                                }
                            }
                        }
                        rd7Var.getMediaDataController().a1(arrayList27, j22, 0, 0L, null, 0, null);
                        rd7Var.getNotificationCenter().k(i72, Long.valueOf(j22), arrayList27, Boolean.FALSE);
                        i76++;
                        m5 = i79;
                        xj6Var11 = xj6Var5;
                    }
                    z3 = z24;
                }
                if (ll2Var != null) {
                    int m6 = ((xj6) ((qg2) ll2Var.b).d).m();
                    for (int i82 = 0; i82 < m6; i82++) {
                        rd7Var.getNotificationCenter().k(1, Long.valueOf(((xj6) ((qg2) ll2Var.b).d).j(i82)), ((xj6) ((qg2) ll2Var.b).d).n(i82), Boolean.FALSE, Integer.valueOf(i6));
                    }
                    int m7 = ((xj6) ((qg2) ll2Var.c).d).m();
                    for (int i83 = 0; i83 < m7; i83++) {
                        rd7Var.getNotificationCenter().k(i72, Long.valueOf(((xj6) ((qg2) ll2Var.c).d).j(i83)), ((xj6) ((qg2) ll2Var.c).d).n(i83), Boolean.FALSE);
                    }
                }
                if (xj6Var6 != null) {
                    int m8 = xj6Var6.m();
                    for (int i84 = 0; i84 < m8; i84++) {
                        long j23 = xj6Var6.j(i84);
                        ArrayList arrayList29 = (ArrayList) xj6Var6.n(i84);
                        if (arrayList29 != null) {
                            ArrayList arrayList30 = new ArrayList(arrayList29.size());
                            int size11 = arrayList29.size();
                            int i85 = 0;
                            while (i85 < size11) {
                                Object obj2 = arrayList29.get(i85);
                                i85++;
                                arrayList30.add(Integer.valueOf((((Integer) obj2).intValue() & (-1879048193)) | 1610612736));
                            }
                            rd7Var.getNotificationCenter().k(jq7.v, arrayList30, Long.valueOf(-j23), Boolean.FALSE);
                        }
                    }
                }
                if (z3) {
                    i9 = 0;
                } else {
                    i9 = 0;
                    rd7Var.getNotificationCenter().k(jq7.r, new Object[0]);
                }
                if (z) {
                    i7 |= 64;
                }
                if (arrayList6 != null) {
                    i7 |= jq7.M1;
                }
                if (arrayList7 != null) {
                    int size12 = arrayList7.size();
                    for (int i86 = i9; i86 < size12; i86++) {
                        rd7Var.getMessagesStorage().V1((xnb) arrayList7.get(i86));
                    }
                }
                if (xj6Var7 != null && xj6Var8 == null && xj6Var9 == null) {
                    i11 = 2;
                    i10 = 1;
                } else {
                    i10 = 1;
                    i11 = 2;
                    rd7Var.getNotificationCenter().k(jq7.Q0, xj6Var7, xj6Var8, xj6Var9, Boolean.TRUE);
                }
                if (i7 != 0) {
                    jq7 notificationCenter4 = rd7Var.getNotificationCenter();
                    Object[] objArr3 = new Object[i10];
                    objArr3[0] = Integer.valueOf(i7);
                    notificationCenter4.k(i11, objArr3);
                }
                if (arrayList8 == null) {
                    uo5.z().M(arrayList8);
                    return;
                }
                return;
            }
            rd7Var.m5(null);
        }
        xj6Var10 = xj6Var4;
        z3 = true;
        if (xj6Var10 != null) {
        }
        xj6Var11 = xj6Var5;
        if (xj6Var11 != null) {
        }
        if (ll2Var != null) {
        }
        if (xj6Var6 != null) {
        }
        if (z3) {
        }
        if (z) {
        }
        if (arrayList6 != null) {
        }
        if (arrayList7 != null) {
        }
        if (xj6Var7 != null) {
        }
        i10 = 1;
        i11 = 2;
        rd7Var.getNotificationCenter().k(jq7.Q0, xj6Var7, xj6Var8, xj6Var9, Boolean.TRUE);
        if (i7 != 0) {
        }
        if (arrayList8 == null) {
        }
    }

    public final void a4(int i, int i2, long j) {
        if (i21.a) {
            qm8.r(j, sr2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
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
            if (i21.a) {
                xc4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ie7(messagesStorage, i, j, (byte) 5));
            return;
        }
        if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (i21.a) {
                xc4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            pd7 pd7Var = new pd7();
            pd7Var.pts = i;
            pd7Var.pts_count = i2;
            pd7Var.chat_id = j;
            xj6 xj6Var = this.S0;
            ArrayList arrayList = (ArrayList) xj6Var.f(j);
            if (arrayList == null) {
                arrayList = tm6.t(xj6Var, j);
            }
            arrayList.add(pd7Var);
        }
    }

    public final void a5(int i, long j) {
        x8d x8dVar;
        rfe rfeVar = new rfe();
        rfeVar.peer = n1(j);
        rfeVar.period = i;
        getConnectionsManager().sendRequest(rfeVar, new w77(this, (byte) 7));
        krb krbVar = (krb) getMessagesController().W.f(j);
        if (krbVar != null) {
            krbVar.ttl_period = i;
        }
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ie7(messagesStorage, i, j, (byte) 1));
        nlb nlbVar = null;
        if (j > 0) {
            x8dVar = c2(j);
            if (x8dVar != null) {
                x8dVar.ttl_period = i;
                x8dVar.flags |= TLObject.FLAG_14;
            }
        } else {
            nlb P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof olb;
                int i2 = P0.flags;
                if (z) {
                    P0.flags = i2 | 16777216;
                } else {
                    P0.flags = i2 | TLObject.FLAG_14;
                }
            }
            nlbVar = P0;
            x8dVar = null;
        }
        if (nlbVar != null) {
            jq7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(jq7.V, nlbVar, 0, bool, bool);
        } else if (x8dVar != null) {
            getNotificationCenter().k(jq7.G0, Long.valueOf(j), x8dVar);
        }
    }

    public final int b(int i, int i2, long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        return c(arrayList, i, i2, null, 0L);
    }

    public final void b0(long j, long j2, int i, int i2, boolean z, sn1 sn1Var) {
        h8e h8eVar = new h8e();
        h8eVar.peer = n1(j);
        h8eVar.flags = 12;
        h8eVar.min_date = i;
        h8eVar.max_date = i2;
        h8eVar.revoke = z;
        getConnectionsManager().sendRequest(h8eVar, new gb7(this, j, i, i2, j2, z, sn1Var));
    }

    public final sfb b1(long j) {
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

    public final w8d b2(Long l) {
        return l.longValue() == 0 ? yhf.h(this.currentAccount).f() : (w8d) this.d.get(l);
    }

    public final int b3(final long j, final long j2, final boolean z, boolean z2, final qjf qjfVar) {
        y4e y4eVar = new y4e();
        y4eVar.community = j1(j2);
        y4eVar.peer = n1(j);
        y4eVar.deleted = z;
        y4eVar.visible = !z2;
        y4eVar.hidden = z2;
        return getConnectionsManager().sendRequestTyped(y4eVar, new mc((byte) 0), new qjf() { // from class: dc7
            @Override // qjf
            public final void a(Object obj, Object obj2) {
                jlb O0;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                bvb bvbVar = (bvb) obj2;
                rd7 rd7Var = rd7.this;
                long j3 = j;
                qjf qjfVar2 = qjfVar;
                if (bvbVar != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", bvbVar.text) && (O0 = rd7Var.O0(Long.valueOf(-j3))) != null) {
                    rd7Var.b3(j3, O0.linked_community_id, true, false, qjfVar2);
                    return;
                }
                boolean b = dja.b(xfb.b, tLEnumObject);
                long j4 = j2;
                if (b) {
                    boolean z3 = z;
                    if (j3 > 0) {
                        w8d b2 = rd7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            b2.linked_community_id = z3 ? 0L : j4;
                            b2.flags2 = h3h.b(b2.flags2, TLObject.FLAG_21, !z3);
                        }
                    } else {
                        jlb O02 = rd7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            O02.linked_community_id = z3 ? 0L : j4;
                            O02.flags2 = h3h.b(O02.flags2, TLObject.FLAG_20, !z3);
                        }
                    }
                }
                rd7Var.h3(0, j4, true);
                qjfVar2.a(tLEnumObject, bvbVar);
            }
        });
    }

    public final void b4(int i, int i2, int i3) {
        if (i21.a) {
            b50.q(i3, sr2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            if (messagesStorage.r + i3 == i) {
                if (i21.a) {
                    xc4.b("APPLY PTS");
                }
                getMessagesStorage().P1(i);
                hg7 messagesStorage2 = getMessagesStorage();
                hg7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.K();
                int i4 = messagesStorage3.w;
                hg7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.K();
                int i5 = messagesStorage4.r;
                hg7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.K();
                int i6 = messagesStorage5.n;
                hg7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.K();
                messagesStorage2.G1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            hg7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.K();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (i21.a) {
                    xc4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                pd7 pd7Var = new pd7();
                pd7Var.pts = i;
                pd7Var.pts_count = i3;
                this.b1.add(pd7Var);
            }
        }
    }

    public final void b5(xc7 xc7Var, boolean z) {
        if (xc7Var != null) {
            Integer valueOf = Integer.valueOf(xc7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = xc7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                P4();
                m5(null);
                getNotificationCenter().k(jq7.Q2, Integer.valueOf(xc7Var.a));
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
        krb krbVar;
        boolean[] zArr2;
        int i3;
        int i4;
        int i5 = i;
        r6e r6eVar = new r6e();
        r6eVar.folder_peers = new ArrayList<>();
        if (j == 0) {
            long e = getUserConfig().e();
            int size = arrayList.size();
            int i6 = 0;
            boolean z = false;
            int i7 = 0;
            boolean[] zArr3 = null;
            while (i6 < size) {
                long longValue = ((Long) arrayList.get(i6)).longValue();
                if ((pth.y(longValue) || pth.D(longValue) || pth.B(longValue)) && !((i5 == 1 && (longValue == e || longValue == 777000 || K2(longValue, false))) || (krbVar = (krb) this.W.f(longValue)) == null)) {
                    krbVar.folder_id = i5;
                    if (i2 > 0) {
                        krbVar.pinned = true;
                        krbVar.pinnedNum = i2;
                    } else {
                        krbVar.pinned = false;
                        krbVar.pinnedNum = 0;
                    }
                    if (zArr3 == null) {
                        boolean[] zArr4 = new boolean[1];
                        this.m0 = true;
                        r0(i5, zArr4);
                        zArr2 = zArr4;
                    } else {
                        zArr2 = zArr3;
                    }
                    if (pth.B(longValue)) {
                        i3 = size;
                        int i8 = i5;
                        i4 = i6;
                        getMessagesStorage().N1(null, null, longValue, i8);
                        i5 = i8;
                    } else {
                        i3 = size;
                        i4 = i6;
                        c0c c0cVar = new c0c();
                        c0cVar.folder_id = i5;
                        c0cVar.peer = n1(longValue);
                        r6eVar.folder_peers.add(c0cVar);
                        i7 = c0cVar.getObjectSize() + i7;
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
            getNotificationCenter().k(jq7.r, new Object[0]);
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
                    nativeByteBuffer2.writeInt32(r6eVar.folder_peers.size());
                    int size2 = r6eVar.folder_peers.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        r6eVar.folder_peers.get(i9).serializeToStream(nativeByteBuffer2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer = nativeByteBuffer2;
                    xc4.g(e, true);
                    nativeByteBuffer2 = nativeByteBuffer;
                    j2 = getMessagesStorage().B(nativeByteBuffer2);
                    zArr = zArr3;
                    if (!r6eVar.folder_peers.isEmpty()) {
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
            r6eVar.folder_peers = arrayList2;
            zArr = null;
            j2 = j;
        }
        if (!r6eVar.folder_peers.isEmpty()) {
            getConnectionsManager().sendRequest(r6eVar, new z77(this, j2, (byte) 9));
            getMessagesStorage().N1(null, r6eVar.folder_peers, 0L, i5);
        }
        if (zArr != null) {
            return 0;
        }
        return zArr[0] ? 2 : 1;
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new m97(this, j, j2, i, i2, (byte) 0));
    }

    public final eub c1(Integer num) {
        return (eub) this.c.get(num);
    }

    public final x8d c2(long j) {
        return (x8d) this.g1.f(j);
    }

    public final void c3(boolean z) {
        pm.r(this.F4);
        oc7 oc7Var = this.R2;
        if (z) {
            oc7Var.d(this.currentAccount, 0);
        }
        oc7Var.c(this.currentAccount, 0, new nb7(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: rd7.c4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void c5(long j, long j2) {
        this.d4.edit().putLong(tm6.o(j, "forumlasttopic"), j2).apply();
    }

    public final void d(int i, krb krbVar) {
        if (H2(krbVar.id)) {
            return;
        }
        int i2 = krbVar instanceof asb ? 0 : krbVar.folder_id;
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(krbVar);
            return;
        }
        if (i != -2) {
            arrayList.add(i, krbVar);
        } else if (arrayList.isEmpty() || !(arrayList.get(0) instanceof asb)) {
            arrayList.add(0, krbVar);
        } else {
            arrayList.add(1, krbVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final long j, r2c r2cVar, boolean z, final ag1 ag1Var) {
        e8e e8eVar;
        jlb O0 = O0(Long.valueOf(j));
        final boolean z2 = (r2cVar instanceof b3c) && hif.D(getMessagesController().b2(Long.valueOf(r2cVar.user_id)));
        final boolean T = lc2.T(O0);
        if (!T) {
            e8e e8eVar2 = new e8e();
            e8eVar2.chat_id = j;
            e8eVar2.user_id = t1(r2cVar);
            e8eVar2.revoke_history = true;
            e8eVar = e8eVar2;
        } else if (z2) {
            boolean z3 = O0.creator;
            f3e f3eVar = new f3e();
            f3eVar.channel = k1(O0);
            e8eVar = f3eVar;
        } else {
            m2e m2eVar = new m2e();
            m2eVar.channel = k1(O0);
            m2eVar.participant = r2cVar;
            mlb mlbVar = new mlb();
            m2eVar.banned_rights = mlbVar;
            mlbVar.view_messages = true;
            mlbVar.send_media = true;
            mlbVar.send_messages = true;
            mlbVar.send_stickers = true;
            mlbVar.send_gifs = true;
            mlbVar.send_games = true;
            mlbVar.send_inline = true;
            mlbVar.embed_links = true;
            mlbVar.pin_messages = true;
            mlbVar.send_polls = true;
            mlbVar.invite_users = true;
            mlbVar.change_info = true;
            mlbVar.edit_rank = true;
            mlbVar.send_reactions = true;
            e8eVar = m2eVar;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(e8eVar, new RequestDelegate() { // from class: hc7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                if (bvbVar == null) {
                    rd7 rd7Var = rd7.this;
                    rd7Var.d4((k8d) tLObject, false);
                    if (T && !z2) {
                        pm.i3(new u77(rd7Var, j, (byte) 22), 1000L);
                    }
                    ag1 ag1Var2 = ag1Var;
                    if (ag1Var2 != null) {
                        pm.h3(ag1Var2);
                    }
                }
            }
        }, 64);
    }

    public final eub d1(int i, boolean z) {
        eub eubVar = (eub) this.c.get(Integer.valueOf(i));
        if (eubVar != null) {
            if (!z) {
                return eubVar;
            }
            if (!(eubVar instanceof mub) && !(eubVar instanceof jub)) {
                return eubVar;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ArrayList arrayList = new ArrayList();
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new qa7((Object) messagesStorage, i, (Object) arrayList, (Object) countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (arrayList.size() != 2) {
            return eubVar;
        }
        eub eubVar2 = (eub) arrayList.get(0);
        w8d w8dVar = (w8d) arrayList.get(1);
        k4(eubVar2, false);
        n4(w8dVar, true, false);
        return eubVar2;
    }

    public final void d3(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.w1;
        if ((SystemClock.elapsedRealtime() / 1000) - longSparseIntArray.get(j) < 60) {
            return;
        }
        longSparseIntArray.put(j, (int) (SystemClock.elapsedRealtime() / 1000));
        if (z) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new jf7(messagesStorage, j, (byte) 6));
            return;
        }
        b3e b3eVar = new b3e();
        b3eVar.channel = j1(j);
        b3eVar.limit = 100;
        byte b = 0;
        b3eVar.filter = new elb(b);
        getConnectionsManager().sendRequest(b3eVar, new z77(this, j, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:305:0x0603, code lost:
    
        if (r4.w == r3) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0627, code lost:
    
        if (i21.a == false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0629, code lost:
    
        if (r2 == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x062b, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updatesCombined, seq: ");
        r3 = r0.getMessagesStorage();
        r3.K();
        r2.append(r3.w);
        r2.append(r10);
        b50.q(((q8d) r36).seq_start, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x064a, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updates, seq: ");
        r3 = r0.getMessagesStorage();
        r3.K();
        r2.append(r3.w);
        r2.append(r10);
        b50.q(r36.seq, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0667, code lost:
    
        if (r0.d2 != false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x066f, code lost:
    
        if (r0.d1 == 0) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x067e, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r0.d1) <= 1500) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0680, code lost:
    
        r9 = r1;
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0689, code lost:
    
        if (r0.d1 != 0) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x068b, code lost:
    
        r0.d1 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0693, code lost:
    
        if (i21.a == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0695, code lost:
    
        xc4.b("add TL_updates/Combined to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x069a, code lost:
    
        r0.a1.add(r36);
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0623, code lost:
    
        if (r4 != r3.w) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0491, code lost:
    
        r0 = r9.pts_count + r2;
        r3 = r9.pts;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0496, code lost:
    
        if (r0 != r3) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0498, code lost:
    
        r0 = r35;
        r20 = r2;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x04ab, code lost:
    
        if (r0.c4(r9.updates, r36.users, r36.chats, false, r36.date) != false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x04af, code lost:
    
        if (i21.a == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x04b1, code lost:
    
        xc4.b("need get channel diff inner TL_updates, channel_id = " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x04c2, code lost:
    
        if (r13 != null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x04c4, code lost:
    
        r13 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x04d3, code lost:
    
        if (r13.contains(java.lang.Long.valueOf(r11)) != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x04d5, code lost:
    
        r13.add(java.lang.Long.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x04de, code lost:
    
        r8.put(r11, r9.pts);
        r1 = r0.getMessagesStorage();
        r1.a.b(new ie7(r1, r9.pts, r11, 5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x04ff, code lost:
    
        r0 = r35;
        r20 = r2;
        r11 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0505, code lost:
    
        if (r2 == r3) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0509, code lost:
    
        if (i21.a == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x050b, code lost:
    
        xc4.b(r1 + " need get channel diff, pts: " + r2 + r10 + r9.pts + " count = " + r9.pts_count + " channelId = " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x053a, code lost:
    
        r1 = r0.T0;
        r2 = r1.get(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x054e, code lost:
    
        if (((java.lang.Boolean) r0.V0.g(r11, java.lang.Boolean.FALSE)).booleanValue() != false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0554, code lost:
    
        if (r2 == 0) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0561, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r2) <= 1500) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0563, code lost:
    
        if (r13 != null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0565, code lost:
    
        r13 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0574, code lost:
    
        if (r13.contains(java.lang.Long.valueOf(r11)) != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0576, code lost:
    
        r13.add(java.lang.Long.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x0583, code lost:
    
        if (r2 != 0) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0585, code lost:
    
        r1.put(r11, java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x058e, code lost:
    
        if (i21.a == false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0590, code lost:
    
        xc4.b("add to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0593, code lost:
    
        r1 = r19;
        r2 = (java.util.ArrayList) r1.f(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x059b, code lost:
    
        if (r2 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x059d, code lost:
    
        r2 = tm6.t(r1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x05a1, code lost:
    
        r2.add(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0850 A[EDGE_INSN: B:101:0x0850->B:102:0x0850 BREAK  A[LOOP:2: B:80:0x080f->B:89:0x084d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05cd A[LOOP:5: B:272:0x0195->B:298:0x05cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05e2 A[EDGE_INSN: B:299:0x05e2->B:300:0x05e2 BREAK  A[LOOP:5: B:272:0x0195->B:298:0x05cd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0ab9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0ad3  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x048d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0817  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d4(k8d k8dVar, boolean z) {
        String str;
        xj6 xj6Var;
        ArrayList arrayList;
        long j;
        w8d w8dVar;
        jlb jlbVar;
        boolean z2;
        long j2;
        xj6 xj6Var2;
        boolean z3;
        w8d w8dVar2;
        boolean z4;
        String str2;
        w8d w8dVar3;
        jlb jlbVar2;
        boolean z6;
        byte b;
        boolean z7;
        boolean z8;
        x9d x9dVar;
        int i;
        jlb O0;
        int i2;
        xj6 xj6Var3;
        ArrayList arrayList2;
        boolean z9;
        String str3;
        xj6 xj6Var4;
        int i3;
        xj6 xj6Var5;
        long j3;
        boolean z10;
        p8d p8dVar;
        long j4;
        e2d e2dVar;
        int X1;
        int Y1;
        long j5;
        boolean z11;
        long j6;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        rd7 rd7Var = this;
        boolean z12 = k8dVar instanceof p8d;
        byte b2 = 7;
        byte b3 = 0;
        int i4 = 1;
        if (z12 || (k8dVar instanceof q8d)) {
            int i5 = 0;
            boolean z13 = false;
            while (i5 < k8dVar.updates.size()) {
                e2d e2dVar2 = k8dVar.updates.get(i5);
                if (e2dVar2 instanceof z4d) {
                    rd7Var.getMessagesStorage().a.b(new tz6(rd7Var, (z4d) e2dVar2, b2));
                    k8dVar.updates.remove(i5);
                    i5--;
                    z13 = true;
                }
                i5++;
            }
            if (z13) {
                rd7Var.getMessagesStorage().a.b(new jc7(rd7Var, k8dVar, z, b3));
                return;
            }
        }
        boolean z14 = k8dVar instanceof l8d;
        xj6 xj6Var6 = rd7Var.S0;
        if (!z14) {
            boolean z15 = k8dVar instanceof m8d;
            ArrayList arrayList6 = rd7Var.b1;
            String str4 = " ";
            if (z15) {
                str = " ";
                xj6Var = xj6Var6;
                arrayList = arrayList6;
                j = ((m8d) k8dVar).from_id;
            } else if (k8dVar instanceof n8d) {
                j = ((n8d) k8dVar).user_id;
                str = " ";
                xj6Var = xj6Var6;
                arrayList = arrayList6;
            } else {
                boolean z16 = k8dVar instanceof q8d;
                LongSparseIntArray longSparseIntArray = rd7Var.U0;
                if (z16 || z12) {
                    int i6 = 0;
                    xj6 xj6Var7 = null;
                    while (i6 < k8dVar.chats.size()) {
                        jlb jlbVar3 = k8dVar.chats.get(i6);
                        if ((jlbVar3 instanceof mob) && jlbVar3.min) {
                            arrayList5 = arrayList6;
                            jlb O02 = rd7Var.O0(Long.valueOf(jlbVar3.id));
                            if (O02 == null || O02.min) {
                                O02 = rd7Var.getMessagesStorage().S(k8dVar.chat_id);
                                rd7Var.f4(true, O02);
                            }
                            if (O02 == null || O02.min) {
                                if (xj6Var7 == null) {
                                    xj6Var7 = new xj6();
                                }
                                xj6Var7.k(jlbVar3.id, jlbVar3);
                            }
                        } else {
                            arrayList5 = arrayList6;
                        }
                        i6++;
                        arrayList6 = arrayList5;
                    }
                    ArrayList arrayList7 = arrayList6;
                    if (xj6Var7 != null) {
                        for (int i7 = 0; i7 < k8dVar.updates.size(); i7++) {
                            e2d e2dVar3 = k8dVar.updates.get(i7);
                            if (e2dVar3 instanceof i5d) {
                                long j7 = ((i5d) e2dVar3).message.peer_id.channel_id;
                                if (xj6Var7.h(j7) >= 0) {
                                    if (i21.a) {
                                        xc4.b("need get diff because of min channel " + j7);
                                    }
                                    i2 = 1;
                                    if (i2 != 0) {
                                        rd7Var.getMessagesStorage().s1(k8dVar.users, k8dVar.chats, true, true);
                                        Collections.sort(k8dVar.updates, rd7Var.B4);
                                        int i8 = i2;
                                        z9 = false;
                                        arrayList2 = null;
                                        while (true) {
                                            if (k8dVar.updates.size() <= 0) {
                                                str3 = str4;
                                                xj6Var4 = xj6Var6;
                                                i3 = i8;
                                                break;
                                            }
                                            e2d e2dVar4 = k8dVar.updates.get(b3);
                                            if (Z1(e2dVar4) != 0) {
                                                str3 = str4;
                                                xj6Var5 = xj6Var6;
                                                i3 = i8;
                                                ArrayList arrayList8 = arrayList7;
                                                long j8 = 0;
                                                if (Z1(e2dVar4) != 1) {
                                                    long j9 = 0;
                                                    if (Z1(e2dVar4) != 2) {
                                                        xj6Var4 = xj6Var5;
                                                        break;
                                                    }
                                                    long W1 = W1(e2dVar4);
                                                    int i9 = longSparseIntArray.get(W1);
                                                    if (i9 == 0) {
                                                        i9 = rd7Var.getMessagesStorage().Q(W1);
                                                        if (i9 == 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                if (i10 >= k8dVar.chats.size()) {
                                                                    j5 = W1;
                                                                    z11 = false;
                                                                    break;
                                                                }
                                                                jlb jlbVar4 = k8dVar.chats.get(i10);
                                                                j5 = W1;
                                                                if (jlbVar4.id == j5) {
                                                                    rd7Var.p3(j9, jlbVar4);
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
                                                            p8dVar = new p8d();
                                                            p8dVar.updates.add(e2dVar4);
                                                            p8dVar.pts = X1(e2dVar4);
                                                            p8dVar.pts_count = Y1(e2dVar4);
                                                            while (true) {
                                                                if (1 < k8dVar.updates.size()) {
                                                                    j4 = j3;
                                                                    break;
                                                                }
                                                                e2dVar = k8dVar.updates.get(1);
                                                                X1 = X1(e2dVar);
                                                                Y1 = Y1(e2dVar);
                                                                j4 = j3;
                                                                if (Z1(e2dVar) != 2 || j4 != W1(e2dVar) || p8dVar.pts + Y1 != X1) {
                                                                    break;
                                                                }
                                                                p8dVar.updates.add(e2dVar);
                                                                p8dVar.pts = X1;
                                                                p8dVar.pts_count += Y1;
                                                                k8dVar.updates.remove(1);
                                                                j3 = j4;
                                                            }
                                                            rd7Var = this;
                                                            arrayList7 = arrayList8;
                                                            xj6Var4 = xj6Var5;
                                                            long j10 = j4;
                                                            if (i21.a) {
                                                                xc4.b("need load unknown channel = " + j10);
                                                            }
                                                            i8 = i3;
                                                            if (k8dVar.updates.size() > 0) {
                                                            }
                                                        } else {
                                                            j3 = W1;
                                                            longSparseIntArray.put(j3, i9);
                                                        }
                                                    } else {
                                                        j3 = W1;
                                                    }
                                                    z10 = false;
                                                    p8dVar = new p8d();
                                                    p8dVar.updates.add(e2dVar4);
                                                    p8dVar.pts = X1(e2dVar4);
                                                    p8dVar.pts_count = Y1(e2dVar4);
                                                    while (true) {
                                                        if (1 < k8dVar.updates.size()) {
                                                        }
                                                        p8dVar.updates.add(e2dVar);
                                                        p8dVar.pts = X1;
                                                        p8dVar.pts_count += Y1;
                                                        k8dVar.updates.remove(1);
                                                        j3 = j4;
                                                    }
                                                    rd7Var = this;
                                                    arrayList7 = arrayList8;
                                                    xj6Var4 = xj6Var5;
                                                    long j102 = j4;
                                                    if (i21.a) {
                                                    }
                                                    i8 = i3;
                                                    if (k8dVar.updates.size() > 0) {
                                                    }
                                                } else {
                                                    p8d p8dVar2 = new p8d();
                                                    p8dVar2.updates.add(e2dVar4);
                                                    p8dVar2.pts = e2dVar4 instanceof j5d ? ((j5d) e2dVar4).qts : 0;
                                                    while (true) {
                                                        if (1 >= k8dVar.updates.size()) {
                                                            j6 = j8;
                                                            break;
                                                        }
                                                        e2d e2dVar5 = k8dVar.updates.get(1);
                                                        int i11 = e2dVar5 instanceof j5d ? ((j5d) e2dVar5).qts : 0;
                                                        j6 = j8;
                                                        if (Z1(e2dVar5) != 1 || p8dVar2.pts + 1 != i11) {
                                                            break;
                                                        }
                                                        p8dVar2.updates.add(e2dVar5);
                                                        p8dVar2.pts = i11;
                                                        k8dVar.updates.remove(1);
                                                        j8 = j6;
                                                    }
                                                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                                                    messagesStorage.K();
                                                    if (messagesStorage.s != 0) {
                                                        hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                                                        messagesStorage2.K();
                                                        if (p8dVar2.updates.size() + messagesStorage2.s != p8dVar2.pts) {
                                                            hg7 messagesStorage3 = rd7Var.getMessagesStorage();
                                                            messagesStorage3.K();
                                                            if (messagesStorage3.r != p8dVar2.pts) {
                                                                if (i21.a) {
                                                                    StringBuilder sb = new StringBuilder();
                                                                    sb.append(e2dVar4);
                                                                    sb.append(" need get diff, qts: ");
                                                                    hg7 messagesStorage4 = rd7Var.getMessagesStorage();
                                                                    messagesStorage4.K();
                                                                    sb.append(messagesStorage4.s);
                                                                    sb.append(str3);
                                                                    b50.q(p8dVar2.pts, sb);
                                                                }
                                                                if (rd7Var.d2 || rd7Var.f1 == j6 || Math.abs(System.currentTimeMillis() - rd7Var.f1) <= 1500) {
                                                                    if (rd7Var.f1 == j6) {
                                                                        rd7Var.f1 = System.currentTimeMillis();
                                                                    }
                                                                    if (i21.a) {
                                                                        xc4.b("add to queue");
                                                                    }
                                                                    rd7Var.c1.add(p8dVar2);
                                                                } else {
                                                                    arrayList3 = arrayList8;
                                                                    i8 = 1;
                                                                    arrayList7 = arrayList3;
                                                                    xj6Var4 = xj6Var5;
                                                                    if (k8dVar.updates.size() > 0) {
                                                                        break;
                                                                    }
                                                                    k8dVar.updates.remove(0);
                                                                    xj6Var6 = xj6Var4;
                                                                    b3 = 0;
                                                                    str4 = str3;
                                                                    i4 = 1;
                                                                }
                                                            }
                                                            arrayList3 = arrayList8;
                                                            i8 = i3;
                                                            arrayList7 = arrayList3;
                                                            xj6Var4 = xj6Var5;
                                                            if (k8dVar.updates.size() > 0) {
                                                            }
                                                        }
                                                    }
                                                    arrayList3 = arrayList8;
                                                    rd7Var.c4(p8dVar2.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date);
                                                    rd7Var.getMessagesStorage().Q1(p8dVar2.pts);
                                                    i8 = i3;
                                                    z9 = true;
                                                    arrayList7 = arrayList3;
                                                    xj6Var4 = xj6Var5;
                                                    if (k8dVar.updates.size() > 0) {
                                                    }
                                                }
                                            } else {
                                                p8d p8dVar3 = new p8d();
                                                p8dVar3.updates.add(e2dVar4);
                                                p8dVar3.pts = X1(e2dVar4);
                                                p8dVar3.pts_count = Y1(e2dVar4);
                                                while (i4 < k8dVar.updates.size()) {
                                                    e2d e2dVar6 = k8dVar.updates.get(i4);
                                                    int X12 = X1(e2dVar6);
                                                    int Y12 = Y1(e2dVar6);
                                                    if (Z1(e2dVar6) != 0 || p8dVar3.pts + Y12 != X12) {
                                                        break;
                                                    }
                                                    p8dVar3.updates.add(e2dVar6);
                                                    p8dVar3.pts = X12;
                                                    p8dVar3.pts_count += Y12;
                                                    k8dVar.updates.remove(i4);
                                                }
                                                hg7 messagesStorage5 = rd7Var.getMessagesStorage();
                                                messagesStorage5.K();
                                                if (messagesStorage5.r + p8dVar3.pts_count == p8dVar3.pts) {
                                                    xj6Var5 = xj6Var6;
                                                    str3 = str4;
                                                    i3 = i8;
                                                    if (rd7Var.c4(p8dVar3.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date)) {
                                                        rd7Var.getMessagesStorage().P1(p8dVar3.pts);
                                                        arrayList4 = arrayList7;
                                                    } else {
                                                        if (i21.a) {
                                                            StringBuilder sb2 = new StringBuilder("need get diff inner TL_updates, pts: ");
                                                            hg7 messagesStorage6 = rd7Var.getMessagesStorage();
                                                            messagesStorage6.K();
                                                            sb2.append(messagesStorage6.r);
                                                            sb2.append(str3);
                                                            b50.q(k8dVar.seq, sb2);
                                                        }
                                                        arrayList4 = arrayList7;
                                                        i3 = 1;
                                                    }
                                                } else {
                                                    str3 = str4;
                                                    xj6Var5 = xj6Var6;
                                                    i3 = i8;
                                                    hg7 messagesStorage7 = rd7Var.getMessagesStorage();
                                                    messagesStorage7.K();
                                                    if (messagesStorage7.r != p8dVar3.pts) {
                                                        if (i21.a) {
                                                            StringBuilder sb3 = new StringBuilder();
                                                            sb3.append(e2dVar4);
                                                            sb3.append(" need get diff, pts: ");
                                                            hg7 messagesStorage8 = rd7Var.getMessagesStorage();
                                                            messagesStorage8.K();
                                                            sb3.append(messagesStorage8.r);
                                                            sb3.append(str3);
                                                            sb3.append(p8dVar3.pts);
                                                            sb3.append(" count = ");
                                                            b50.q(p8dVar3.pts_count, sb3);
                                                        }
                                                        if (rd7Var.d2 || rd7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - rd7Var.e1) <= 1500) {
                                                            if (rd7Var.e1 == 0) {
                                                                rd7Var.e1 = System.currentTimeMillis();
                                                            }
                                                            if (i21.a) {
                                                                xc4.b("add to queue");
                                                            }
                                                            arrayList4 = arrayList7;
                                                            arrayList4.add(p8dVar3);
                                                        }
                                                        arrayList4 = arrayList7;
                                                        i3 = 1;
                                                    }
                                                    arrayList4 = arrayList7;
                                                }
                                                arrayList7 = arrayList4;
                                            }
                                            xj6Var4 = xj6Var5;
                                            i8 = i3;
                                            if (k8dVar.updates.size() > 0) {
                                            }
                                        }
                                        i8 = i3;
                                        boolean z17 = k8dVar instanceof q8d;
                                        if (z17) {
                                            int i12 = ((q8d) k8dVar).seq_start;
                                            hg7 messagesStorage9 = rd7Var.getMessagesStorage();
                                            messagesStorage9.K();
                                            if (messagesStorage9.w + 1 != i12) {
                                                hg7 messagesStorage10 = rd7Var.getMessagesStorage();
                                                messagesStorage10.K();
                                            }
                                            xj6Var3 = xj6Var4;
                                            rd7Var.c4(k8dVar.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date);
                                            if (k8dVar.seq != 0) {
                                                if (k8dVar.date != 0) {
                                                    rd7Var.getMessagesStorage().O1(k8dVar.date);
                                                }
                                                rd7Var.getMessagesStorage().R1(k8dVar.seq);
                                            }
                                            i4 = i8;
                                        } else {
                                            hg7 messagesStorage11 = rd7Var.getMessagesStorage();
                                            messagesStorage11.K();
                                            int i13 = messagesStorage11.w + 1;
                                            int i14 = k8dVar.seq;
                                            if (i13 != i14 && i14 != 0) {
                                                hg7 messagesStorage12 = rd7Var.getMessagesStorage();
                                                messagesStorage12.K();
                                            }
                                            xj6Var3 = xj6Var4;
                                            rd7Var.c4(k8dVar.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date);
                                            if (k8dVar.seq != 0) {
                                            }
                                            i4 = i8;
                                        }
                                        rd7Var.getSecretChatHelper().m();
                                        if (!z) {
                                            int i15 = 0;
                                            while (i15 < xj6Var2.m()) {
                                                xj6 xj6Var8 = xj6Var2;
                                                long j11 = xj6Var8.j(i15);
                                                if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j11))) {
                                                    rd7Var.U3(0, j11);
                                                } else {
                                                    rd7Var.K0(j11);
                                                }
                                                i15++;
                                                xj6Var2 = xj6Var8;
                                            }
                                            if (i4 != 0) {
                                                rd7Var.Z0();
                                            } else {
                                                for (int i16 = 0; i16 < 3; i16++) {
                                                    rd7Var.e4(i16, 0);
                                                }
                                            }
                                        }
                                        if (z8) {
                                            qde qdeVar = new qde();
                                            hg7 messagesStorage13 = rd7Var.getMessagesStorage();
                                            messagesStorage13.K();
                                            qdeVar.max_qts = messagesStorage13.s;
                                            rd7Var.getConnectionsManager().sendRequest(qdeVar, null);
                                        }
                                        if (b3 != 0) {
                                            pm.h3(new vb7(rd7Var, (byte) 10));
                                        }
                                        hg7 messagesStorage14 = rd7Var.getMessagesStorage();
                                        hg7 messagesStorage15 = rd7Var.getMessagesStorage();
                                        messagesStorage15.K();
                                        int i17 = messagesStorage15.w;
                                        hg7 messagesStorage16 = rd7Var.getMessagesStorage();
                                        messagesStorage16.K();
                                        int i18 = messagesStorage16.r;
                                        hg7 messagesStorage17 = rd7Var.getMessagesStorage();
                                        messagesStorage17.K();
                                        int i19 = messagesStorage17.n;
                                        hg7 messagesStorage18 = rd7Var.getMessagesStorage();
                                        messagesStorage18.K();
                                        messagesStorage14.G1(i17, i18, i19, messagesStorage18.s);
                                    }
                                    xj6Var3 = xj6Var6;
                                    i4 = i2;
                                    arrayList2 = null;
                                    z9 = false;
                                    xj6Var2 = xj6Var3;
                                    z8 = z9;
                                    b3 = 0;
                                    rd7Var.getSecretChatHelper().m();
                                    if (!z) {
                                    }
                                    if (z8) {
                                    }
                                    if (b3 != 0) {
                                    }
                                    hg7 messagesStorage142 = rd7Var.getMessagesStorage();
                                    hg7 messagesStorage152 = rd7Var.getMessagesStorage();
                                    messagesStorage152.K();
                                    int i172 = messagesStorage152.w;
                                    hg7 messagesStorage162 = rd7Var.getMessagesStorage();
                                    messagesStorage162.K();
                                    int i182 = messagesStorage162.r;
                                    hg7 messagesStorage172 = rd7Var.getMessagesStorage();
                                    messagesStorage172.K();
                                    int i192 = messagesStorage172.n;
                                    hg7 messagesStorage182 = rd7Var.getMessagesStorage();
                                    messagesStorage182.K();
                                    messagesStorage142.G1(i172, i182, i192, messagesStorage182.s);
                                }
                            }
                        }
                    }
                    i2 = 0;
                    if (i2 != 0) {
                    }
                    xj6Var2 = xj6Var3;
                    z8 = z9;
                    b3 = 0;
                    rd7Var.getSecretChatHelper().m();
                    if (!z) {
                    }
                    if (z8) {
                    }
                    if (b3 != 0) {
                    }
                    hg7 messagesStorage1422 = rd7Var.getMessagesStorage();
                    hg7 messagesStorage1522 = rd7Var.getMessagesStorage();
                    messagesStorage1522.K();
                    int i1722 = messagesStorage1522.w;
                    hg7 messagesStorage1622 = rd7Var.getMessagesStorage();
                    messagesStorage1622.K();
                    int i1822 = messagesStorage1622.r;
                    hg7 messagesStorage1722 = rd7Var.getMessagesStorage();
                    messagesStorage1722.K();
                    int i1922 = messagesStorage1722.n;
                    hg7 messagesStorage1822 = rd7Var.getMessagesStorage();
                    messagesStorage1822.K();
                    messagesStorage1422.G1(i1722, i1822, i1922, messagesStorage1822.s);
                }
                if (k8dVar instanceof r8d) {
                    if (i21.a) {
                        xc4.b("need get diff TL_updatesTooLong");
                    }
                    z8 = false;
                    xj6Var2 = xj6Var6;
                    arrayList2 = null;
                    rd7Var.getSecretChatHelper().m();
                    if (!z) {
                    }
                    if (z8) {
                    }
                    if (b3 != 0) {
                    }
                    hg7 messagesStorage14222 = rd7Var.getMessagesStorage();
                    hg7 messagesStorage15222 = rd7Var.getMessagesStorage();
                    messagesStorage15222.K();
                    int i17222 = messagesStorage15222.w;
                    hg7 messagesStorage16222 = rd7Var.getMessagesStorage();
                    messagesStorage16222.K();
                    int i18222 = messagesStorage16222.r;
                    hg7 messagesStorage17222 = rd7Var.getMessagesStorage();
                    messagesStorage17222.K();
                    int i19222 = messagesStorage17222.n;
                    hg7 messagesStorage18222 = rd7Var.getMessagesStorage();
                    messagesStorage18222.K();
                    messagesStorage14222.G1(i17222, i18222, i19222, messagesStorage18222.s);
                }
                if (k8dVar instanceof qd7) {
                    rd7Var.getMessagesStorage().R1(k8dVar.seq);
                } else if (k8dVar instanceof pd7) {
                    long j12 = k8dVar.chat_id;
                    if (j12 != 0) {
                        longSparseIntArray.put(j12, k8dVar.pts);
                        hg7 messagesStorage19 = rd7Var.getMessagesStorage();
                        messagesStorage19.a.b(new ie7(messagesStorage19, k8dVar.pts, k8dVar.chat_id, (byte) 5));
                    } else {
                        rd7Var.getMessagesStorage().P1(k8dVar.pts);
                    }
                }
            }
            long j13 = j;
            w8d b22 = rd7Var.b2(Long.valueOf(j13));
            xc4.b("update message short userId = " + j13);
            if (b22 == null || b22.min) {
                b22 = rd7Var.getMessagesStorage().l0(j13);
                if (b22 != null && b22.min) {
                    b22 = null;
                }
                rd7Var.n4(b22, true, false);
            }
            cec cecVar = k8dVar.fwd_from;
            if (cecVar != null) {
                ylc ylcVar = cecVar.from_id;
                if (ylcVar instanceof umc) {
                    w8dVar = rd7Var.b2(Long.valueOf(ylcVar.user_id));
                    if (w8dVar == null) {
                        w8dVar = rd7Var.getMessagesStorage().l0(k8dVar.fwd_from.from_id.user_id);
                        rd7Var.n4(w8dVar, true, false);
                    }
                    jlbVar = null;
                } else {
                    if (ylcVar instanceof qmc) {
                        O0 = rd7Var.O0(Long.valueOf(ylcVar.channel_id));
                        if (O0 == null) {
                            O0 = rd7Var.getMessagesStorage().S(k8dVar.fwd_from.from_id.channel_id);
                            rd7Var.f4(true, O0);
                        }
                    } else if (ylcVar instanceof smc) {
                        O0 = rd7Var.O0(Long.valueOf(ylcVar.chat_id));
                        if (O0 == null) {
                            O0 = rd7Var.getMessagesStorage().S(k8dVar.fwd_from.from_id.chat_id);
                            rd7Var.f4(true, O0);
                        }
                    }
                    jlbVar = O0;
                    w8dVar = null;
                }
                z2 = true;
                j2 = k8dVar.via_bot_id;
                if (j2 == 0) {
                    w8dVar2 = rd7Var.b2(Long.valueOf(j2));
                    if (w8dVar2 == null) {
                        xj6Var2 = xj6Var;
                        w8dVar2 = rd7Var.getMessagesStorage().l0(k8dVar.via_bot_id);
                        rd7Var.n4(w8dVar2, true, false);
                    } else {
                        xj6Var2 = xj6Var;
                    }
                    z3 = true;
                } else {
                    xj6Var2 = xj6Var;
                    z3 = false;
                    w8dVar2 = null;
                }
                z4 = k8dVar instanceof n8d;
                if (z4) {
                    str2 = " count = ";
                    jlb O03 = rd7Var.O0(Long.valueOf(k8dVar.chat_id));
                    if (O03 == null) {
                        w8dVar3 = w8dVar;
                        jlbVar2 = jlbVar;
                        O03 = rd7Var.getMessagesStorage().S(k8dVar.chat_id);
                        rd7Var.f4(true, O03);
                    } else {
                        w8dVar3 = w8dVar;
                        jlbVar2 = jlbVar;
                    }
                    z6 = O03 == null || b22 == null || (z2 && w8dVar3 == null && jlbVar2 == null) || (z3 && w8dVar2 == null);
                } else {
                    z6 = b22 == null || (z2 && w8dVar == null && jlbVar == null) || (z3 && w8dVar2 == null);
                    str2 = " count = ";
                }
                if (!z6 && !k8dVar.entities.isEmpty()) {
                    i = 0;
                    while (true) {
                        if (i < k8dVar.entities.size()) {
                            break;
                        }
                        wcc wccVar = k8dVar.entities.get(i);
                        if (wccVar instanceof odc) {
                            long j14 = ((odc) wccVar).user_id;
                            w8d b23 = rd7Var.b2(Long.valueOf(j14));
                            if (b23 == null || b23.min) {
                                w8d l0 = rd7Var.getMessagesStorage().l0(j14);
                                if (l0 != null && l0.min) {
                                    l0 = null;
                                }
                                if (l0 == null) {
                                    z6 = true;
                                    break;
                                }
                                rd7Var.n4(b22, true, false);
                            }
                        }
                        i++;
                    }
                }
                if (!k8dVar.out || b22 == null || (x9dVar = b22.status) == null || x9dVar.expires > 0 || Math.abs(rd7Var.getConnectionsManager().getCurrentTime() - k8dVar.date) >= 30) {
                    b = 0;
                } else {
                    rd7Var.f0.put(Long.valueOf(b22.id), Integer.valueOf(k8dVar.date));
                    b = 1;
                }
                if (z6) {
                    hg7 messagesStorage20 = rd7Var.getMessagesStorage();
                    messagesStorage20.K();
                    if (messagesStorage20.r + k8dVar.pts_count == k8dVar.pts) {
                        lgc lgcVar = new lgc();
                        lgcVar.id = k8dVar.id;
                        long e = rd7Var.getUserConfig().e();
                        if (z4) {
                            umc umcVar = new umc();
                            lgcVar.from_id = umcVar;
                            if (k8dVar.out) {
                                umcVar.user_id = e;
                            } else {
                                umcVar.user_id = j13;
                            }
                            umc umcVar2 = new umc();
                            lgcVar.peer_id = umcVar2;
                            umcVar2.user_id = j13;
                            lgcVar.dialog_id = j13;
                        } else {
                            umc umcVar3 = new umc();
                            lgcVar.from_id = umcVar3;
                            umcVar3.user_id = j13;
                            smc smcVar = new smc();
                            lgcVar.peer_id = smcVar;
                            long j15 = k8dVar.chat_id;
                            smcVar.chat_id = j15;
                            lgcVar.dialog_id = -j15;
                        }
                        lgcVar.fwd_from = k8dVar.fwd_from;
                        lgcVar.silent = k8dVar.silent;
                        lgcVar.out = k8dVar.out;
                        lgcVar.mentioned = k8dVar.mentioned;
                        lgcVar.media_unread = k8dVar.media_unread;
                        lgcVar.entities = k8dVar.entities;
                        lgcVar.message = k8dVar.message;
                        lgcVar.date = k8dVar.date;
                        lgcVar.via_bot_id = k8dVar.via_bot_id;
                        lgcVar.flags = k8dVar.flags | 256;
                        lgcVar.reply_to = k8dVar.reply_to;
                        lgcVar.ttl_period = k8dVar.ttl_period;
                        lgcVar.media = new nec();
                        ConcurrentHashMap concurrentHashMap = lgcVar.out ? rd7Var.V : rd7Var.U;
                        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(lgcVar.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(rd7Var.getMessagesStorage().W(lgcVar.dialog_id, lgcVar.out));
                            concurrentHashMap.put(Long.valueOf(lgcVar.dialog_id), num);
                        }
                        lgcVar.unread = num.intValue() < lgcVar.id;
                        if (lgcVar.dialog_id == e) {
                            lgcVar.unread = false;
                            lgcVar.media_unread = false;
                            z7 = true;
                            lgcVar.out = true;
                        } else {
                            z7 = true;
                        }
                        rd7Var.getMessagesStorage().P1(k8dVar.pts);
                        boolean contains = rd7Var.q0.contains(Long.valueOf(lgcVar.dialog_id));
                        n57 n57Var = new n57(rd7Var.currentAccount, lgcVar, contains, contains);
                        ArrayList u = tm6.u(n57Var);
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(lgcVar);
                        if (z4) {
                            boolean z18 = (k8dVar.out || !rd7Var.H5(u, ((n8d) k8dVar).user_id)) ? false : z7;
                            if (z18) {
                                rd7Var.G5();
                            }
                            k71 k71Var = new k71((byte) 7, j13, (fq7) this, (Object) u, z18);
                            rd7Var = this;
                            u = u;
                            pm.h3(k71Var);
                        } else {
                            boolean H5 = rd7Var.H5(u, -k8dVar.chat_id);
                            if (H5) {
                                rd7Var.G5();
                            }
                            rd7Var = this;
                            pm.h3(new hi((Object) this, H5, (Object) k8dVar, (Object) u, (byte) 29));
                        }
                        if (!n57Var.k.out) {
                            rd7Var.getMessagesStorage().a.b(new g87(rd7Var, u, (byte) 7));
                        }
                        rd7Var.getMessagesStorage().p1(arrayList9, false, true, false, 0, false, 0, 0L);
                    } else {
                        hg7 messagesStorage21 = rd7Var.getMessagesStorage();
                        messagesStorage21.K();
                        if (messagesStorage21.r != k8dVar.pts) {
                            if (i21.a) {
                                StringBuilder sb4 = new StringBuilder("need get diff short message, pts: ");
                                hg7 messagesStorage22 = rd7Var.getMessagesStorage();
                                messagesStorage22.K();
                                sb4.append(messagesStorage22.r);
                                sb4.append(str);
                                sb4.append(k8dVar.pts);
                                sb4.append(str2);
                                b50.q(k8dVar.pts_count, sb4);
                            }
                            if (rd7Var.d2 || rd7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - rd7Var.e1) <= 1500) {
                                if (rd7Var.e1 == 0) {
                                    rd7Var.e1 = System.currentTimeMillis();
                                }
                                if (i21.a) {
                                    xc4.b("add to queue");
                                }
                                arrayList.add(k8dVar);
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
                rd7Var.getSecretChatHelper().m();
                if (!z) {
                }
                if (z8) {
                }
                if (b3 != 0) {
                }
                hg7 messagesStorage142222 = rd7Var.getMessagesStorage();
                hg7 messagesStorage152222 = rd7Var.getMessagesStorage();
                messagesStorage152222.K();
                int i172222 = messagesStorage152222.w;
                hg7 messagesStorage162222 = rd7Var.getMessagesStorage();
                messagesStorage162222.K();
                int i182222 = messagesStorage162222.r;
                hg7 messagesStorage172222 = rd7Var.getMessagesStorage();
                messagesStorage172222.K();
                int i192222 = messagesStorage172222.n;
                hg7 messagesStorage182222 = rd7Var.getMessagesStorage();
                messagesStorage182222.K();
                messagesStorage142222.G1(i172222, i182222, i192222, messagesStorage182222.s);
            }
            w8dVar = null;
            jlbVar = null;
            z2 = false;
            j2 = k8dVar.via_bot_id;
            if (j2 == 0) {
            }
            z4 = k8dVar instanceof n8d;
            if (z4) {
            }
            if (!z6) {
                i = 0;
                while (true) {
                    if (i < k8dVar.entities.size()) {
                    }
                    i++;
                }
            }
            if (k8dVar.out) {
            }
            b = 0;
            if (z6) {
            }
            b3 = b;
            z8 = false;
            arrayList2 = null;
            rd7Var.getSecretChatHelper().m();
            if (!z) {
            }
            if (z8) {
            }
            if (b3 != 0) {
            }
            hg7 messagesStorage1422222 = rd7Var.getMessagesStorage();
            hg7 messagesStorage1522222 = rd7Var.getMessagesStorage();
            messagesStorage1522222.K();
            int i1722222 = messagesStorage1522222.w;
            hg7 messagesStorage1622222 = rd7Var.getMessagesStorage();
            messagesStorage1622222.K();
            int i1822222 = messagesStorage1622222.r;
            hg7 messagesStorage1722222 = rd7Var.getMessagesStorage();
            messagesStorage1722222.K();
            int i1922222 = messagesStorage1722222.n;
            hg7 messagesStorage1822222 = rd7Var.getMessagesStorage();
            messagesStorage1822222.K();
            messagesStorage1422222.G1(i1722222, i1822222, i1922222, messagesStorage1822222.s);
        }
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(k8dVar.update);
        rd7Var.c4(arrayList10, null, null, false, k8dVar.date);
        z8 = false;
        i4 = 0;
        xj6Var2 = xj6Var6;
        arrayList2 = null;
        rd7Var.getSecretChatHelper().m();
        if (!z) {
        }
        if (z8) {
        }
        if (b3 != 0) {
        }
        hg7 messagesStorage14222222 = rd7Var.getMessagesStorage();
        hg7 messagesStorage15222222 = rd7Var.getMessagesStorage();
        messagesStorage15222222.K();
        int i17222222 = messagesStorage15222222.w;
        hg7 messagesStorage16222222 = rd7Var.getMessagesStorage();
        messagesStorage16222222.K();
        int i18222222 = messagesStorage16222222.r;
        hg7 messagesStorage17222222 = rd7Var.getMessagesStorage();
        messagesStorage17222222.K();
        int i19222222 = messagesStorage17222222.n;
        hg7 messagesStorage18222222 = rd7Var.getMessagesStorage();
        messagesStorage18222222.K();
        messagesStorage14222222.G1(i17222222, i18222222, i19222222, messagesStorage18222222.s);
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
                        ((n57) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            } else if (arrayList.contains(Long.valueOf(j))) {
                return;
            } else {
                arrayList.add(Long.valueOf(j));
            }
        }
        Utilities.d.b(new om1(this, z, z2, j, (byte) 3));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n57 n57Var;
        dve dveVar;
        qzb qzbVar;
        cve cveVar;
        qzb qzbVar2;
        i1d i1dVar;
        c6c c6cVar;
        rd7 rd7Var = this;
        int i3 = jq7.W1;
        HashMap hashMap = rd7Var.N2;
        vfb vfbVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            qzb qzbVar3 = (qzb) objArr[1];
            String str2 = rd7Var.L2;
            if (str2 == null || !str2.equals(str)) {
                String str3 = rd7Var.O2;
                if (str3 == null || !str3.equals(str)) {
                    Object obj = hashMap.get(str);
                    if (obj instanceof dve) {
                        dveVar = (dve) obj;
                        if (str.equals(dveVar.L)) {
                            dveVar.N = qzbVar3;
                            dveVar.L = null;
                        } else if (str.equals(dveVar.M)) {
                            dveVar.O = qzbVar3;
                            dveVar.M = null;
                        }
                        qzbVar = dveVar.N;
                        qzbVar2 = dveVar.O;
                        cveVar = null;
                    } else if (obj instanceof cve) {
                        cve cveVar2 = (cve) obj;
                        if (str.equals(cveVar2.u)) {
                            cveVar2.w = qzbVar3;
                            cveVar2.u = null;
                        } else if (str.equals(cveVar2.v)) {
                            cveVar2.x = qzbVar3;
                            cveVar2.v = null;
                        }
                        dve dveVar2 = cveVar2.b;
                        qzb qzbVar4 = cveVar2.w;
                        qzbVar2 = cveVar2.x;
                        cveVar = cveVar2;
                        dveVar = dveVar2;
                        qzbVar = qzbVar4;
                    } else {
                        dveVar = null;
                        qzbVar = null;
                        cveVar = null;
                        qzbVar2 = null;
                    }
                    hashMap.remove(str);
                    if (qzbVar2 != null && qzbVar != null) {
                        new File(str);
                        szd szdVar = new szd();
                        szdVar.mime_type = "application/x-tgtheme-android";
                        szdVar.file_name = "theme.attheme";
                        szdVar.file = qzbVar2;
                        qzbVar2.name = "theme.attheme";
                        szdVar.thumb = qzbVar;
                        qzbVar.name = "theme-preview.jpg";
                        if (cveVar != null) {
                            cveVar.x = null;
                            cveVar.w = null;
                            i1dVar = cveVar.r;
                            c6c c6cVar2 = new c6c();
                            c6cVar2.message_colors = new ArrayList<>();
                            String str4 = dveVar.a;
                            int i4 = eve.a;
                            if ("Blue".equals(str4)) {
                                vfbVar = vfb.b;
                            } else if ("Day".equals(str4)) {
                                vfbVar = vfb.c;
                            } else if ("Dark Blue".equals(str4)) {
                                vfbVar = vfb.e;
                            } else if ("Arctic Blue".equals(str4)) {
                                vfbVar = vfb.a;
                            } else if ("Night".equals(str4)) {
                                vfbVar = vfb.d;
                            }
                            c6cVar2.base_theme = vfbVar;
                            c6cVar2.accent_color = cveVar.c;
                            int i5 = cveVar.d;
                            if (i5 != 0) {
                                c6cVar2.flags |= 8;
                                c6cVar2.outbox_accent_color = i5;
                            }
                            int i6 = cveVar.e;
                            if (i6 != 0) {
                                c6cVar2.message_colors.add(Integer.valueOf(i6));
                                c6cVar2.flags |= 1;
                                int i7 = cveVar.f;
                                if (i7 != 0) {
                                    c6cVar2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = cveVar.g;
                                    if (i8 != 0) {
                                        c6cVar2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = cveVar.h;
                                        if (i9 != 0) {
                                            c6cVar2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                c6cVar2.message_colors_animated = cveVar.i;
                            }
                            c6cVar2.flags |= 2;
                            c6cVar2.wallpaper_settings = new obd();
                            if (TextUtils.isEmpty(cveVar.o)) {
                                p6c p6cVar = new p6c();
                                p6cVar.id = 0L;
                                c6cVar2.wallpaper = p6cVar;
                            } else {
                                q6c q6cVar = new q6c();
                                q6cVar.slug = cveVar.o;
                                c6cVar2.wallpaper = q6cVar;
                                nbd nbdVar = c6cVar2.wallpaper_settings;
                                nbdVar.intensity = (int) (cveVar.p * 100.0f);
                                nbdVar.flags |= 8;
                            }
                            nbd nbdVar2 = c6cVar2.wallpaper_settings;
                            nbdVar2.motion = cveVar.q;
                            long j = cveVar.j;
                            if (j != 0) {
                                nbdVar2.background_color = (int) j;
                                nbdVar2.flags |= 1;
                            }
                            long j2 = cveVar.k;
                            if (j2 != 0) {
                                nbdVar2.second_background_color = (int) j2;
                                nbdVar2.flags |= 16;
                                nbdVar2.rotation = pm.u1(cveVar.n, true);
                            }
                            long j3 = cveVar.l;
                            if (j3 != 0) {
                                nbd nbdVar3 = c6cVar2.wallpaper_settings;
                                nbdVar3.third_background_color = (int) j3;
                                nbdVar3.flags |= 32;
                            }
                            long j4 = cveVar.m;
                            if (j4 != 0) {
                                nbd nbdVar4 = c6cVar2.wallpaper_settings;
                                nbdVar4.fourth_background_color = (int) j4;
                                nbdVar4.flags |= 64;
                            }
                            c6cVar = c6cVar2;
                        } else {
                            dveVar.O = null;
                            dveVar.N = null;
                            i1dVar = dveVar.J;
                            c6cVar = null;
                        }
                        dve dveVar3 = dveVar;
                        rd7Var = this;
                        getConnectionsManager().sendRequest(szdVar, new wo0(rd7Var, (Object) i1dVar, (Object) dveVar3, (Object) c6cVar, (Object) cveVar, (byte) 10));
                    }
                } else {
                    tzd tzdVar = new tzd();
                    tzdVar.file = qzbVar3;
                    tzdVar.mime_type = "image/jpeg";
                    zue zueVar = rd7Var.P2;
                    String str5 = rd7Var.O2;
                    obd obdVar = new obd();
                    obdVar.blur = zueVar.i;
                    obdVar.motion = zueVar.j;
                    tzdVar.settings = obdVar;
                    zue zueVar2 = rd7Var.P2;
                    zueVar2.r = 1.0f;
                    zueVar2.s = new ArrayList();
                    rd7Var.P2.s.add(Integer.valueOf(rd7Var.getConnectionsManager().sendRequest(tzdVar, new cv0((Object) rd7Var, (Object) zueVar, (Object) obdVar, str5, (byte) 9))));
                }
                rd7Var = this;
            } else {
                kle kleVar = new kle();
                kleVar.file = qzbVar3;
                rd7Var.getConnectionsManager().sendRequest(kleVar, new w77(rd7Var, (byte) 5));
            }
        } else if (i == jq7.X1) {
            String str6 = (String) objArr[0];
            String str7 = rd7Var.L2;
            if (str7 == null || !str7.equals(str6)) {
                String str8 = rd7Var.O2;
                if (str8 == null || !str8.equals(str6)) {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof dve;
                    int i10 = jq7.O2;
                    if (z) {
                        dve dveVar4 = (dve) remove;
                        dveVar4.O = null;
                        dveVar4.N = null;
                        rd7Var.getNotificationCenter().k(i10, dveVar4, null);
                    } else if (remove instanceof cve) {
                        cve cveVar3 = (cve) remove;
                        cveVar3.u = null;
                        rd7Var.getNotificationCenter().k(i10, cveVar3.b, cveVar3);
                    }
                } else {
                    rd7Var.O2 = null;
                    rd7Var.P2 = null;
                }
            } else {
                rd7Var.L2 = null;
            }
        }
        if (i == jq7.Y1) {
            String str9 = (String) objArr[0];
            String str10 = rd7Var.O2;
            if (str10 == null || !str10.equals(str9)) {
                return;
            }
            rd7Var.P2.r = ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue();
            return;
        }
        int i11 = jq7.J;
        SparseArray sparseArray = rd7Var.a0;
        if (i != i11) {
            if (i != jq7.n0) {
                if (i == jq7.o5) {
                    rd7Var.c3(false);
                    rd7Var.getContactsController().J(true);
                    if ((!rd7Var.W3 || rd7Var.getUserConfig().p()) && !rd7Var.getUserConfig().p()) {
                        return;
                    }
                    rd7Var.getNotificationCenter().k(jq7.s3, new Object[0]);
                    return;
                }
                return;
            }
            a9c a9cVar = (a9c) objArr[0];
            if (a9cVar.peer_id.channel_id != 0 || (n57Var = (n57) sparseArray.get(a9cVar.id)) == null) {
                return;
            }
            n57Var.k.media = n57.s1(a9cVar);
            if (n57.s1(a9cVar).ttl_seconds != 0) {
                if ((n57.s1(a9cVar).photo instanceof TLRPC.TL_photoEmpty) || (n57.s1(a9cVar).document instanceof ssb)) {
                    n57Var.b6();
                    rd7Var.getNotificationCenter().k(jq7.h0, new Object[0]);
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
        ArrayList arrayList = (ArrayList) rd7Var.X.f(l.longValue());
        for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
            n57 n57Var2 = (n57) arrayList.get(i12);
            if (n57Var2 != null && (n57Var2.j1() == num.intValue() || n57Var2.k.local_id == num.intValue())) {
                n57Var2.k.id = num2.intValue();
                n57Var2.k.send_state = 0;
            }
            n57 n57Var3 = (n57) sparseArray.get(num.intValue());
            if (n57Var3 != null) {
                sparseArray.remove(num.intValue());
                sparseArray.put(num2.intValue(), n57Var3);
            }
        }
        krb krbVar = (krb) rd7Var.W.f(l.longValue());
        if (krbVar != null && krbVar.top_message == num.intValue()) {
            krbVar.top_message = num2.intValue();
            rd7Var.getNotificationCenter().k(jq7.r, new Object[0]);
        }
        if (pth.y(l.longValue())) {
            nlb nlbVar = (nlb) rd7Var.h1.f(-l.longValue());
            jlb O0 = rd7Var.O0(Long.valueOf(-l.longValue()));
            if (O0 == null || lc2.N(O0) || n57.t3(num2.intValue()) || nlbVar == null || nlbVar.slowmode_seconds == 0) {
                return;
            }
            nlbVar.slowmode_next_send_date = rd7Var.getConnectionsManager().getCurrentTime() + nlbVar.slowmode_seconds;
            nlbVar.flags |= 262144;
            rd7Var.getMessagesStorage().U1(nlbVar, false);
        }
    }

    public final void e(n57 n57Var, g1d g1dVar) {
        n57 n57Var2 = n57Var;
        if (n57Var2 == null || n57Var2.k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(n57Var2);
        u6a sendMessagesHelper = getSendMessagesHelper();
        long E0 = n57.E0(n57Var2.k);
        boolean z = !n57.z3(n57Var2.k);
        a9c a9cVar = n57Var2.k;
        if (a9cVar.suggested_post == null) {
            n57Var2 = null;
        }
        sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, n57Var2, -1, 0L, pth.n(a9cVar.saved_peer_id), s77.b(g1dVar));
    }

    public final void e0(long j, w8d w8dVar) {
        f0(j, w8dVar, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            w8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return wu2.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        jlb O0 = O0(Long.valueOf(-j));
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
        yq yqVar2 = new yq(this.currentAccount, (byte) 22);
        this.Q2 = yqVar2;
        return yqVar2;
    }

    public final void e3(Long l, mz3 mz3Var, int i) {
        HashSet hashSet = this.s1;
        if (mz3Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        b3e b3eVar = new b3e();
        l.getClass();
        b3eVar.channel = k1(O0(l));
        b3eVar.filter = new elb((byte) 3);
        b3eVar.offset = 0;
        b3eVar.limit = i;
        getConnectionsManager().sendRequest(b3eVar, new y95(this, l, mz3Var, (byte) 21));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a8, code lost:
    
        if (r8.w < r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c8, code lost:
    
        if ((r7.r + r6.pts_count) == r6.pts) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ee, code lost:
    
        if ((r6.updates.size() + r7.s) != r6.pts) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e4(int i, int i2) {
        ArrayList arrayList;
        boolean z;
        if (i == 0) {
            ia6 ia6Var = new ia6(this, (byte) 27);
            arrayList = this.a1;
            Collections.sort(arrayList, ia6Var);
        } else if (i == 1) {
            ia6 ia6Var2 = new ia6((byte) 28);
            arrayList = this.b1;
            Collections.sort(arrayList, ia6Var2);
        } else if (i == 2) {
            ia6 ia6Var3 = new ia6((byte) 29);
            arrayList = this.c1;
            Collections.sort(arrayList, ia6Var3);
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i2 == 2) {
                k8d k8dVar = (k8d) arrayList.get(0);
                if (i == 0) {
                    getMessagesStorage().R1(k8dVar instanceof q8d ? ((q8d) k8dVar).seq_start : k8dVar.seq);
                } else if (i == 1) {
                    getMessagesStorage().P1(k8dVar.pts);
                } else {
                    getMessagesStorage().Q1(k8dVar.pts);
                }
            }
            boolean z2 = false;
            while (arrayList.size() > 0) {
                k8d k8dVar2 = (k8d) arrayList.get(0);
                if (i == 0) {
                    int i3 = k8dVar2 instanceof q8d ? ((q8d) k8dVar2).seq_start : k8dVar2.seq;
                    hg7 messagesStorage = getMessagesStorage();
                    messagesStorage.K();
                    if (messagesStorage.w + 1 != i3) {
                        hg7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.K();
                        if (messagesStorage2.w != i3) {
                            hg7 messagesStorage3 = getMessagesStorage();
                            messagesStorage3.K();
                        }
                    }
                    z = false;
                } else if (i == 1) {
                    int i4 = k8dVar2.pts;
                    hg7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.K();
                    if (i4 > messagesStorage4.r) {
                        hg7 messagesStorage5 = getMessagesStorage();
                        messagesStorage5.K();
                    }
                    z = 2;
                } else {
                    if (i == 2) {
                        int i5 = k8dVar2.pts;
                        hg7 messagesStorage6 = getMessagesStorage();
                        messagesStorage6.K();
                        if (i5 > messagesStorage6.s) {
                            hg7 messagesStorage7 = getMessagesStorage();
                            messagesStorage7.K();
                        }
                        z = 2;
                    }
                    z = false;
                }
                if (!z) {
                    d4(k8dVar2, true);
                    arrayList.remove(0);
                    z2 = true;
                } else {
                    if (z) {
                        if (a2(i) == 0 || (!z2 && Math.abs(System.currentTimeMillis() - a2(i)) > 1500)) {
                            if (i21.a) {
                                xc4.b("HOLE IN UPDATES QUEUE - getDifference");
                            }
                            h5(i, 0L);
                            arrayList.clear();
                            Z0();
                            return;
                        }
                        if (i21.a) {
                            xc4.b("HOLE IN UPDATES QUEUE - will wait more time");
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
            if (i21.a) {
                xc4.b("UPDATES QUEUE PROCEED - OK");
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

    public final void f(jlb jlbVar) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pm.h3(new u87(this, jlbVar, (byte) 0));
        } else {
            g(jlbVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(long j, w8d w8dVar, jlb jlbVar, boolean z, boolean z2) {
        r2c q1;
        e8e e8eVar;
        e8e e8eVar2;
        if (w8dVar != null) {
            q1 = q1(w8dVar);
        } else if (jlbVar == null) {
            return;
        } else {
            q1 = o1(jlbVar);
        }
        jlb O0 = O0(Long.valueOf(j));
        boolean T = lc2.T(O0);
        if (T) {
            if (!hif.D(w8dVar)) {
                if (lc2.Y(O0)) {
                    x4e x4eVar = new x4e();
                    x4eVar.participant = q1;
                    x4eVar.community = k1(O0);
                    e8eVar2 = x4eVar;
                } else {
                    m2e m2eVar = new m2e();
                    m2eVar.channel = k1(O0);
                    m2eVar.participant = q1;
                    mlb mlbVar = new mlb();
                    m2eVar.banned_rights = mlbVar;
                    mlbVar.view_messages = true;
                    mlbVar.send_media = true;
                    mlbVar.send_messages = true;
                    mlbVar.send_stickers = true;
                    mlbVar.send_gifs = true;
                    mlbVar.send_games = true;
                    mlbVar.send_inline = true;
                    mlbVar.embed_links = true;
                    mlbVar.pin_messages = true;
                    mlbVar.send_polls = true;
                    mlbVar.invite_users = true;
                    mlbVar.change_info = true;
                    mlbVar.edit_rank = true;
                    mlbVar.send_reactions = true;
                    e8eVar2 = m2eVar;
                }
                e8eVar = e8eVar2;
            } else if (O0.creator && z) {
                h2e h2eVar = new h2e();
                h2eVar.channel = k1(O0);
                e8eVar = h2eVar;
            } else {
                f3e f3eVar = new f3e();
                f3eVar.channel = k1(O0);
                e8eVar = f3eVar;
            }
        } else if (z) {
            d8e d8eVar = new d8e();
            d8eVar.chat_id = j;
            getConnectionsManager().sendRequest(d8eVar, new gf1((byte) 2));
            return;
        } else {
            e8e e8eVar3 = new e8e();
            e8eVar3.chat_id = j;
            e8eVar3.user_id = u1(w8dVar);
            e8eVar3.revoke_history = true;
            e8eVar = e8eVar3;
        }
        if (hif.D(w8dVar)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(e8eVar, new x87(this, T, w8dVar, j), 64);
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
        if (lja.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new j9e((byte) 11), new w77(this, (byte) 24));
    }

    public final void f4(boolean z, jlb jlbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        if (jlbVar != null) {
            Long valueOf = Long.valueOf(jlbVar.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            jlb jlbVar2 = (jlb) concurrentHashMap.get(valueOf);
            if (jlbVar2 != jlbVar) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (jlbVar2 != null && !TextUtils.isEmpty(jlbVar2.username)) {
                    concurrentHashMap2.remove(jlbVar2.username.toLowerCase());
                }
                if (jlbVar2 != null && jlbVar2.usernames != null) {
                    for (int i5 = 0; i5 < jlbVar2.usernames.size(); i5++) {
                        wad wadVar = jlbVar2.usernames.get(i5);
                        if (wadVar != null && !TextUtils.isEmpty(wadVar.username)) {
                            concurrentHashMap2.remove(wadVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(jlbVar.username)) {
                    concurrentHashMap2.put(jlbVar.username.toLowerCase(), jlbVar);
                }
                if (jlbVar.usernames != null) {
                    for (int i6 = 0; i6 < jlbVar.usernames.size(); i6++) {
                        wad wadVar2 = jlbVar.usernames.get(i6);
                        if (wadVar2 != null && !TextUtils.isEmpty(wadVar2.username) && wadVar2.active) {
                            concurrentHashMap2.put(wadVar2.username.toLowerCase(), jlbVar);
                        }
                    }
                }
                C5(-jlbVar.id, jlbVar.emoji_status);
                if (jlbVar2 != null && jlbVar2.access_hash == 0) {
                    long j = jlbVar.fromMessageDialogId;
                    if (j != 0 && (i4 = jlbVar.fromMessageId) != 0) {
                        jlbVar2.fromMessageDialogId = j;
                        jlbVar2.fromMessageId = i4;
                    }
                }
                byte b = 3;
                byte b2 = 4;
                if (!jlbVar.min) {
                    if (!z) {
                        if (jlbVar2 != null) {
                            if (jlbVar.version != jlbVar2.version) {
                                this.u1.delete(jlbVar.id);
                            }
                            int i7 = jlbVar2.participants_count;
                            if (i7 != 0 && jlbVar.participants_count == 0) {
                                jlbVar.participants_count = i7;
                                jlbVar.flags |= 131072;
                            }
                            mlb mlbVar = jlbVar2.banned_rights;
                            int i8 = mlbVar != null ? mlbVar.flags : 0;
                            mlb mlbVar2 = jlbVar.banned_rights;
                            int i9 = mlbVar2 != null ? mlbVar2.flags : 0;
                            mlb mlbVar3 = jlbVar2.default_banned_rights;
                            int i10 = mlbVar3 != null ? mlbVar3.flags : 0;
                            mlb mlbVar4 = jlbVar.default_banned_rights;
                            int i11 = mlbVar4 != null ? mlbVar4.flags : 0;
                            jlbVar2.default_banned_rights = mlbVar4;
                            int i12 = jlbVar2.flags;
                            if (mlbVar4 == null) {
                                i2 = i12 & (-262145);
                                jlbVar2.flags = i2;
                            } else {
                                i2 = i12 | 262144;
                                jlbVar2.flags = i2;
                            }
                            jlbVar2.banned_rights = mlbVar2;
                            if (mlbVar2 == null) {
                                i3 = i2 & (-32769);
                                jlbVar2.flags = i3;
                            } else {
                                i3 = i2 | 32768;
                                jlbVar2.flags = i3;
                            }
                            klb klbVar = jlbVar.admin_rights;
                            jlbVar2.admin_rights = klbVar;
                            if (klbVar == null) {
                                jlbVar2.flags = i3 & (-16385);
                            } else {
                                jlbVar2.flags = i3 | TLObject.FLAG_14;
                            }
                            if (jlbVar.stories_hidden_min) {
                                jlbVar.stories_hidden = jlbVar2.stories_hidden;
                            }
                            if (i8 != i9 || i10 != i11) {
                                pm.h3(new u87(this, jlbVar, b));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(jlbVar.id), jlbVar);
                    } else if (jlbVar2 == null) {
                        concurrentHashMap.put(Long.valueOf(jlbVar.id), jlbVar);
                    } else if (jlbVar2.min) {
                        jlbVar.title = jlbVar2.title;
                        jlbVar.photo = jlbVar2.photo;
                        jlbVar.broadcast = jlbVar2.broadcast;
                        jlbVar.verified = jlbVar2.verified;
                        jlbVar.megagroup = jlbVar2.megagroup;
                        mlb mlbVar5 = jlbVar2.default_banned_rights;
                        if (mlbVar5 != null) {
                            jlbVar.default_banned_rights = mlbVar5;
                            jlbVar.flags |= 262144;
                        }
                        klb klbVar2 = jlbVar2.admin_rights;
                        if (klbVar2 != null) {
                            jlbVar.admin_rights = klbVar2;
                            jlbVar.flags |= TLObject.FLAG_14;
                        }
                        mlb mlbVar6 = jlbVar2.banned_rights;
                        if (mlbVar6 != null) {
                            jlbVar.banned_rights = mlbVar6;
                            jlbVar.flags |= 32768;
                        }
                        String str = jlbVar2.username;
                        if (str != null) {
                            jlbVar.username = str;
                            i = jlbVar.flags | 64;
                            jlbVar.flags = i;
                        } else {
                            i = jlbVar.flags & (-65);
                            jlbVar.flags = i;
                            jlbVar.username = null;
                        }
                        int i13 = jlbVar2.participants_count;
                        if (i13 != 0 && jlbVar.participants_count == 0) {
                            jlbVar.participants_count = i13;
                            jlbVar.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(jlbVar.id), jlbVar);
                    }
                    f(jlbVar);
                } else if (jlbVar2 == null) {
                    concurrentHashMap.put(Long.valueOf(jlbVar.id), jlbVar);
                    f(jlbVar);
                } else if (!z) {
                    LruCache lruCache = (LruCache) e2().c;
                    String str2 = jlbVar2.username;
                    if (str2 != null && !TextUtils.equals(str2, jlbVar.username)) {
                        lruCache.remove(jlbVar2.username);
                        String str3 = jlbVar.username;
                        if (str3 != null) {
                            lruCache.put(str3, new gif(-jlbVar.id));
                        }
                    }
                    jlbVar2.title = jlbVar.title;
                    jlbVar2.photo = jlbVar.photo;
                    jlbVar2.broadcast = jlbVar.broadcast;
                    jlbVar2.verified = jlbVar.verified;
                    jlbVar2.megagroup = jlbVar.megagroup;
                    jlbVar2.call_not_empty = jlbVar.call_not_empty;
                    jlbVar2.call_active = jlbVar.call_active;
                    jlbVar2.monoforum = jlbVar.monoforum;
                    jlbVar2.broadcast_messages_allowed = jlbVar.broadcast_messages_allowed;
                    if ((jlbVar.flags2 & 262144) != 0) {
                        jlbVar2.linked_monoforum_id = jlbVar.linked_monoforum_id;
                        jlbVar2.flags2 |= 262144;
                    }
                    mlb mlbVar7 = jlbVar.default_banned_rights;
                    if (mlbVar7 != null) {
                        jlbVar2.default_banned_rights = mlbVar7;
                        jlbVar2.flags |= 262144;
                    }
                    klb klbVar3 = jlbVar.admin_rights;
                    if (klbVar3 != null) {
                        jlbVar2.admin_rights = klbVar3;
                        jlbVar2.flags |= TLObject.FLAG_14;
                    }
                    mlb mlbVar8 = jlbVar.banned_rights;
                    if (mlbVar8 != null) {
                        jlbVar2.banned_rights = mlbVar8;
                        jlbVar2.flags |= 32768;
                    }
                    String str4 = jlbVar.username;
                    if (str4 != null) {
                        jlbVar2.username = str4;
                        jlbVar2.flags |= 64;
                    } else {
                        jlbVar2.flags &= -65;
                        jlbVar2.username = null;
                    }
                    int i14 = jlbVar.participants_count;
                    if (i14 != 0) {
                        jlbVar2.participants_count = i14;
                    }
                    f(jlbVar2);
                    boolean z2 = jlbVar2.forum;
                    boolean z3 = jlbVar.forum;
                    if (z2 != z3) {
                        jlbVar2.forum = z3;
                        int i15 = jlbVar2.flags;
                        if (z3) {
                            jlbVar2.flags = i15 | TLObject.FLAG_30;
                        } else {
                            jlbVar2.flags = i15 & (-1073741825);
                        }
                        getNotificationCenter().k(jq7.A5, Long.valueOf(jlbVar.id), Boolean.valueOf(jlbVar.forum), Boolean.valueOf(jlbVar.forum_tabs), Boolean.valueOf(jlbVar.forum_sidebar));
                    }
                }
                if (jlbVar2 != null && jlbVar2.forum != jlbVar.forum) {
                    pm.h3(new u87(this, jlbVar, b2));
                }
                if (jlbVar2 != null && jlbVar2.collapsed_in_dialogs != jlbVar.collapsed_in_dialogs) {
                    pm.h3(new u87(this, jlbVar, (byte) 5));
                }
                if (jlbVar instanceof hpb) {
                    long j2 = jlbVar.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().J0(j2, false, null, false, false, 0);
                        h3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void f5(long j, w8d w8dVar, jlb jlbVar, mlb mlbVar, boolean z, e eVar, k11 k11Var) {
        if ((w8dVar == null && jlbVar == null) || mlbVar == null) {
            return;
        }
        m2e m2eVar = new m2e();
        m2eVar.channel = j1(j);
        if (w8dVar != null) {
            m2eVar.participant = q1(w8dVar);
        } else {
            m2eVar.participant = o1(jlbVar);
        }
        m2eVar.banned_rights = mlbVar;
        getConnectionsManager().sendRequest(m2eVar, new w95(this, j, k11Var, eVar, m2eVar, z));
    }

    public final void g(jlb jlbVar) {
        Long valueOf = Long.valueOf(jlbVar.id);
        HashMap hashMap = this.h;
        jlb jlbVar2 = (jlb) hashMap.get(valueOf);
        boolean z = jlbVar.call_active;
        int i = jq7.B2;
        if (z && jlbVar.call_not_empty && jlbVar.migrated_to == null && !lc2.r0(jlbVar)) {
            if (jlbVar2 == null) {
                hashMap.put(Long.valueOf(jlbVar.id), jlbVar);
                getNotificationCenter().k(i, new Object[0]);
                return;
            }
            return;
        }
        if (jlbVar2 == null) {
            return;
        }
        hashMap.remove(Long.valueOf(jlbVar.id));
        getNotificationCenter().k(i, new Object[0]);
    }

    public final void g0(long j, int i, long j2) {
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.L(new xe7(messagesStorage, i, j, j2, (byte) 5));
        j8e j8eVar = new j8e();
        j8eVar.peer = n1(j);
        j8eVar.participant = n1(j2);
        j8eVar.msg_id = i;
        getConnectionsManager().sendRequestTyped(j8eVar, new mc((byte) 0), new y87(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (TLObject) this.e.get(str.toLowerCase());
    }

    public final void g3(int i, int i2, int i3, boolean z, s87 s87Var) {
        long j;
        r2c x2cVar;
        xj6 xj6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (sparseBooleanArray.get(i) || this.j2) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i4 = jq7.r;
        getNotificationCenter().k(i4, new Object[0]);
        if (i21.a) {
            StringBuilder p = sr2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
            p.append(i3);
            p.append(" cache = ");
            p.append(z);
            xc4.b(p.toString());
        }
        long[] jArr = null;
        if (z) {
            hg7 messagesStorage = getMessagesStorage();
            int i5 = i2 == 0 ? 0 : this.X1.get(i, 0);
            boolean z2 = i == 0 && i2 == 0;
            if (z2 && (m = (xj6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                jArr = new long[m];
                for (int i6 = 0; i6 < m; i6++) {
                    if (((xj6) xj6Var.n(i6)).f(0L) != null) {
                        jArr[i6] = xj6Var.j(i6);
                    }
                }
            }
            messagesStorage.a.b(new ee7(messagesStorage, i, i5, i3, jArr, z2));
            return;
        }
        int min = Math.min(i3, 100);
        bae baeVar = new bae();
        baeVar.limit = min;
        baeVar.exclude_pinned = true;
        if (i != 0) {
            baeVar.flags |= 2;
            baeVar.folder_id = i;
        }
        long[] g = getUserConfig().g(i);
        long j2 = g[0];
        if (j2 == -1) {
            ArrayList Y0 = Y0(i);
            int size = Y0.size() - 1;
            while (true) {
                if (size < 0) {
                    baeVar.offset_peer = new z2c();
                    break;
                }
                krb krbVar = (krb) Y0.get(size);
                if (!krbVar.pinned && !pth.B(krbVar.id) && krbVar.top_message > 0) {
                    ArrayList arrayList = (ArrayList) this.X.f(krbVar.id);
                    n57 n57Var = null;
                    if (arrayList != null) {
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            n57 n57Var2 = (n57) arrayList.get(i7);
                            if (n57Var2 != null && (n57Var == null || n57Var2.j1() > n57Var.j1())) {
                                n57Var = (n57) arrayList.get(i7);
                            }
                        }
                    }
                    if (n57Var != null && n57Var.j1() > 0) {
                        a9c a9cVar = n57Var.k;
                        baeVar.offset_date = a9cVar.date;
                        baeVar.offset_id = a9cVar.id;
                        ylc ylcVar = a9cVar.peer_id;
                        long j3 = ylcVar.channel_id;
                        if (j3 == 0) {
                            j3 = ylcVar.chat_id;
                            if (j3 == 0) {
                                j = ylcVar.user_id;
                                baeVar.offset_peer = n1(j);
                            }
                        }
                        j = -j3;
                        baeVar.offset_peer = n1(j);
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
            baeVar.offset_id = i8;
            baeVar.offset_date = (int) g[1];
            if (i8 == 0) {
                baeVar.offset_peer = new z2c();
            } else {
                if (g[4] != 0) {
                    x2cVar = new t2c();
                    baeVar.offset_peer = x2cVar;
                    x2cVar.channel_id = g[4];
                } else if (g[2] != 0) {
                    b3c b3cVar = new b3c();
                    baeVar.offset_peer = b3cVar;
                    b3cVar.user_id = g[2];
                    x2cVar = b3cVar;
                } else {
                    x2cVar = new x2c();
                    baeVar.offset_peer = x2cVar;
                    x2cVar.chat_id = g[3];
                }
                x2cVar.access_hash = g[5];
            }
        }
        getConnectionsManager().sendRequest(baeVar, new ha7(this, i, min, s87Var, (byte) 0));
    }

    public final void g4(nlb nlbVar) {
        this.h1.k(nlbVar.id, nlbVar);
        this.o4.X(-nlbVar.id);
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
        tL_userForeign_old2.photo = new w9d();
        n4(tL_userForeign_old2, true, false);
        TLRPC.TL_userForeign_old2 tL_userForeign_old22 = new TLRPC.TL_userForeign_old2();
        tL_userForeign_old22.phone = "42777";
        tL_userForeign_old22.id = 777000L;
        tL_userForeign_old22.verified = true;
        tL_userForeign_old22.first_name = "Telegram";
        tL_userForeign_old22.last_name = "Notifications";
        tL_userForeign_old22.status = null;
        tL_userForeign_old22.photo = new w9d();
        n4(tL_userForeign_old22, true, false);
    }

    public final void h0(long j, int i, r2c r2cVar) {
        long m = pth.m(r2cVar);
        int[] iArr = {i};
        yb2 yb2Var = new yb2(this, m, j, r2cVar, i, iArr);
        if (iArr[0] > 0 || m != 0) {
            yb2Var.run();
            return;
        }
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new vd6((Object) messagesStorage, j, (Object) new rt1(iArr, yb2Var, (byte) 1), (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.V.get(java.lang.Long.valueOf(r2)) == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h3(final int i, final long j, boolean z) {
        uae uaeVar;
        boolean z2 = this.u1.get(j, 0L) > 0;
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.q1;
        if (hashSet.contains(valueOf)) {
            return;
        }
        if (z || !z2) {
            hashSet.add(Long.valueOf(j));
            final long j2 = -j;
            final jlb O0 = O0(Long.valueOf(j));
            if (lc2.T(O0)) {
                x2e x2eVar = new x2e();
                x2eVar.channel = k1(O0);
                d3(j, !z2);
                uaeVar = x2eVar;
            } else {
                uae uaeVar2 = new uae();
                uaeVar2.chat_id = j;
                if (this.U.get(Long.valueOf(j2)) != null) {
                    uaeVar = uaeVar2;
                }
                r4(null, j2);
                uaeVar = uaeVar2;
            }
            int sendRequest = getConnectionsManager().sendRequest(uaeVar, new RequestDelegate() { // from class: xb7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    rd7 rd7Var = rd7.this;
                    ConcurrentHashMap concurrentHashMap = rd7Var.V;
                    ConcurrentHashMap concurrentHashMap2 = rd7Var.U;
                    long j3 = j;
                    if (bvbVar != null) {
                        pm.h3(new i97(rd7Var, bvbVar, j3, (byte) 1));
                        return;
                    }
                    uld uldVar = (uld) tLObject;
                    rd7Var.getMessagesStorage().s1(uldVar.users, uldVar.chats, true, true);
                    rd7Var.getMessagesStorage().U1(uldVar.full_chat, false);
                    o3b S1 = rd7Var.S1();
                    nmc nmcVar = uldVar.full_chat.stories;
                    long j4 = j2;
                    S1.p0(j4, nmcVar);
                    le2.e(rd7Var.currentAccount).p(-j3, uldVar.full_chat.wallpaper);
                    if (lc2.T(O0)) {
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            num = Integer.valueOf(rd7Var.getMessagesStorage().W(j4, false));
                        }
                        concurrentHashMap2.put(Long.valueOf(j4), Integer.valueOf(Math.max(uldVar.full_chat.read_inbox_max_id, num.intValue())));
                        if (uldVar.full_chat.read_inbox_max_id > num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            l6d l6dVar = new l6d();
                            l6dVar.channel_id = j3;
                            nlb nlbVar = uldVar.full_chat;
                            l6dVar.max_id = nlbVar.read_inbox_max_id;
                            l6dVar.still_unread_count = nlbVar.unread_count;
                            arrayList.add(l6dVar);
                            rd7Var.c4(arrayList, null, null, false, 0);
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(rd7Var.getMessagesStorage().W(j4, true));
                        }
                        concurrentHashMap.put(Long.valueOf(j4), Integer.valueOf(Math.max(uldVar.full_chat.read_outbox_max_id, num2.intValue())));
                        if (uldVar.full_chat.read_outbox_max_id > num2.intValue()) {
                            ArrayList arrayList2 = new ArrayList();
                            m6d m6dVar = new m6d();
                            m6dVar.channel_id = j3;
                            m6dVar.max_id = uldVar.full_chat.read_outbox_max_id;
                            arrayList2.add(m6dVar);
                            rd7Var.c4(arrayList2, null, null, false, 0);
                        }
                    }
                    pm.h3(new y80(rd7Var, j3, uldVar, i, j4));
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
            f4(z, (jlb) arrayList.get(i));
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
        xj6 xj6Var = this.G0;
        SparseArray sparseArray = (SparseArray) xj6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            xj6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((n57) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            n57 n57Var = (n57) arrayList.get(i4);
            if (n57Var.D == 17) {
                fec fecVar = n57Var.k.media;
                if (fecVar instanceof bfc) {
                    aoc aocVar = ((bfc) fecVar).poll;
                    if (!aocVar.closed && (i = aocVar.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int j1 = n57Var.j1();
                    n57 n57Var2 = (n57) sparseArray.get(j1);
                    if (n57Var2 != null) {
                        n57Var2.v0 = true;
                    } else {
                        sparseArray.put(j1, n57Var);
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

    public final void i0(jlb jlbVar, w8d w8dVar, jlb jlbVar2) {
        U(-jlbVar.id, w8dVar != null ? w8dVar.id : jlbVar2 != null ? jlbVar2.id : 0L);
    }

    public final jc2 i1(long j, boolean z, e36 e36Var) {
        j0c j0cVar;
        nlb P0 = P0(j);
        if (P0 == null || (j0cVar = P0.call) == null) {
            return null;
        }
        jc2 jc2Var = (jc2) this.i1.f(j0cVar.id);
        if (jc2Var == null && z) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.r1;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                if (P0.call != null) {
                    eke ekeVar = new eke();
                    ekeVar.call = P0.call;
                    ekeVar.limit = 20;
                    getConnectionsManager().sendRequest(ekeVar, new r97((Object) this, j, (Object) e36Var, (byte) 11));
                }
            }
        }
        if (jc2Var == null || !(jc2Var.b instanceof wwb)) {
            return jc2Var;
        }
        return null;
    }

    public final void i3(w8d w8dVar, int i, boolean z, xjf xjfVar) {
        if (w8dVar != null) {
            HashSet hashSet = this.m1;
            if (xjfVar == null) {
                if (hashSet.contains(Long.valueOf(w8dVar.id))) {
                    return;
                }
                if (!z && this.n1.get(w8dVar.id) > 0) {
                    return;
                }
            }
            hashSet.add(Long.valueOf(w8dVar.id));
            tne tneVar = new tne();
            tneVar.id = u1(w8dVar);
            long j = w8dVar.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                r4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tneVar, new ia7(this, w8dVar, j, xjfVar, i)), i);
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

    public final void i5(final long j, final w8d w8dVar, klb klbVar, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final dd7 dd7Var) {
        if (w8dVar == null || klbVar == null) {
            return;
        }
        final jlb O0 = O0(Long.valueOf(j));
        final boolean Y = lc2.Y(O0);
        if (lc2.T(O0)) {
            final l2e l2eVar = new l2e();
            l2eVar.channel = k1(O0);
            l2eVar.user_id = u1(w8dVar);
            l2eVar.admin_rights = klbVar;
            if (!TextUtils.isEmpty(str)) {
                l2eVar.rank = str;
            }
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: ja7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    rd7 rd7Var = rd7.this;
                    if (bvbVar == null) {
                        rd7Var.d4((k8d) tLObject, false);
                        pm.i3(new rb7(rd7Var, j, runnable, (byte) 0), 1000L);
                        return;
                    }
                    boolean equals = "USER_PRIVACY_RESTRICTED".equals(bvbVar.text);
                    dd7 dd7Var2 = dd7Var;
                    if (equals) {
                        jlb jlbVar = O0;
                        if (!lc2.Y(jlbVar) && lc2.y(3, jlbVar)) {
                            pm.h3(new ib7((fq7) rd7Var, (Object) w8dVar, (Object) jlbVar, (Object) dd7Var2, bvbVar, (byte) 1));
                            return;
                        }
                    }
                    pm.h3(new sb7(rd7Var, bvbVar, eVar, l2eVar, z, Y));
                    if (dd7Var2 != null) {
                        pm.h3(new tb7(dd7Var2, bvbVar, (byte) 0));
                    }
                }
            };
            if (w8dVar.bot || !z2) {
                getConnectionsManager().sendRequest(l2eVar, requestDelegate);
                return;
            } else {
                k(j, w8dVar, str2, eVar, true, new yh6(this, l2eVar, requestDelegate, (byte) 29), dd7Var);
                return;
            }
        }
        v8e v8eVar = new v8e();
        v8eVar.chat_id = j;
        v8eVar.user_id = u1(w8dVar);
        byte b = 0;
        boolean z4 = z3 || klbVar.change_info || klbVar.delete_messages || klbVar.ban_users || klbVar.invite_users || klbVar.pin_messages || klbVar.add_admins || klbVar.manage_call;
        v8eVar.is_admin = z4;
        fi3 fi3Var = new fi3(this, j, runnable, eVar, v8eVar, dd7Var);
        if (z4 || z2 || !TextUtils.isEmpty(str2)) {
            k(j, w8dVar, str2, eVar, true, new ka7(this, v8eVar, fi3Var, b), dd7Var);
        } else {
            getConnectionsManager().sendRequest(v8eVar, fi3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(final long j, final w8d w8dVar, int i, String str, final e eVar, final boolean z, final Runnable runnable, final dd7 dd7Var, final xjf xjfVar, boolean z2) {
        final boolean z3;
        o7e o7eVar;
        if (w8dVar == null) {
            if (dd7Var != null) {
                dd7Var.c(null);
            }
            if (xjfVar != null) {
                xjfVar.a(null);
                return;
            }
            return;
        }
        final jlb O0 = O0(Long.valueOf(j));
        final boolean T = lc2.T(O0);
        final boolean z4 = T && O0.megagroup;
        final g6c u1 = u1(w8dVar);
        if (str != null && (!T || z4)) {
            ufe ufeVar = new ufe();
            ufeVar.bot = u1;
            if (T) {
                ufeVar.peer = n1(-j);
            } else {
                x2c x2cVar = new x2c();
                ufeVar.peer = x2cVar;
                x2cVar.chat_id = j;
            }
            ufeVar.start_param = str;
            ufeVar.random_id = Utilities.b.nextLong();
            z3 = z2;
            o7eVar = ufeVar;
        } else if (!T) {
            z3 = z2;
            o7e o7eVar2 = new o7e();
            o7eVar2.chat_id = j;
            o7eVar2.fwd_limit = i;
            o7eVar2.user_id = u1;
            o7eVar = o7eVar2;
        } else if (u1 instanceof l6c) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.n;
            if (arrayList.contains(valueOf)) {
                if (dd7Var != null) {
                    dd7Var.c(null);
                    return;
                }
                return;
            } else {
                e3e e3eVar = new e3e();
                e3eVar.channel = j1(j);
                z3 = z2;
                e3eVar.for_news = z3;
                arrayList.add(Long.valueOf(j));
                o7eVar = e3eVar;
            }
        } else {
            z3 = z2;
            d3e d3eVar = new d3e();
            d3eVar.channel = j1(j);
            d3eVar.users.add(u1);
            o7eVar = d3eVar;
        }
        final o7e o7eVar3 = o7eVar;
        getConnectionsManager().sendRequest(o7eVar3, new RequestDelegate() { // from class: e97
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                k8d k8dVar;
                boolean z6;
                w8d w8dVar2;
                byte b;
                rd7 rd7Var;
                e eVar2;
                rd7 rd7Var2 = rd7.this;
                boolean z7 = T;
                g6c g6cVar = u1;
                long j2 = j;
                if (z7 && (g6cVar instanceof l6c)) {
                    pm.h3(new u77(rd7Var2, j2, (byte) 10));
                }
                xjf xjfVar2 = xjfVar;
                Runnable runnable2 = runnable;
                w8d w8dVar3 = w8dVar;
                if (bvbVar != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(bvbVar.text)) {
                        pm.h3(new tz6(xjfVar2, runnable2, (byte) 21));
                        return;
                    }
                    if ("PRIVACY_PREMIUM_REQUIRED".equals(bvbVar.text)) {
                        qnd qndVar = new qnd();
                        qndVar.updates = new p8d();
                        uhc uhcVar = new uhc();
                        uhcVar.user_id = w8dVar3.id;
                        uhcVar.premium_would_allow_invite = true;
                        uhcVar.premium_required_for_pm = true;
                        qndVar.missing_invitees.add(uhcVar);
                        pm.h3(new qa7(rd7Var2, xjfVar2, qndVar, j2, (byte) 0));
                        return;
                    }
                    pm.h3(new xo0(xjfVar2, (byte) 10));
                    if ("USER_ALREADY_PARTICIPANT".equals(bvbVar.text) && z) {
                        if (runnable2 != null) {
                            pm.h3(runnable2);
                            return;
                        }
                        return;
                    }
                    dd7 dd7Var2 = dd7Var;
                    e eVar3 = eVar;
                    TLMethod tLMethod = o7eVar3;
                    boolean z8 = z4;
                    if (dd7Var2 != null) {
                        ns6 ns6Var = new ns6(rd7Var2, dd7Var2, bvbVar, eVar3, tLMethod, z7, z8);
                        rd7Var = rd7Var2;
                        eVar2 = eVar3;
                        pm.h3(ns6Var);
                    } else {
                        rd7Var = rd7Var2;
                        eVar2 = eVar3;
                    }
                    pm.h3(new ra7(rd7Var, dd7Var2, bvbVar, eVar2, tLMethod, z7, z8, g6cVar, (byte) 0));
                    return;
                }
                qnd qndVar2 = null;
                if (tLObject instanceof xld) {
                    k8dVar = ((xld) tLObject).updates;
                } else {
                    if (tLObject instanceof yld) {
                        pm.h3(new ge2(rd7Var2, (yld) tLObject, j2, (byte) 3));
                        return;
                    }
                    if (tLObject instanceof qnd) {
                        qndVar2 = (qnd) tLObject;
                        k8dVar = qndVar2.updates;
                    } else {
                        if (!(tLObject instanceof k8d)) {
                            xc4.d("unexpected " + tLObject + " in addUserToChat");
                            pm.h3(new xo0(xjfVar2, (byte) 11));
                            return;
                        }
                        k8dVar = (k8d) tLObject;
                    }
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= k8dVar.updates.size()) {
                        z6 = false;
                        break;
                    }
                    e2d e2dVar = k8dVar.updates.get(i2);
                    if ((e2dVar instanceof i5d) && (((i5d) e2dVar).message.action instanceof m9c)) {
                        z6 = true;
                        break;
                    }
                    i2++;
                }
                rd7Var2.d4(k8dVar, false);
                if (qndVar2 != null && !qndVar2.missing_invitees.isEmpty()) {
                    pm.h3(new sa7((Object) rd7Var2, (Object) k8dVar, (Object) xjfVar2, (Object) qndVar2, j2, (byte) 0));
                    return;
                }
                k8d k8dVar2 = k8dVar;
                if (z7) {
                    if (!z3 && !z6 && (g6cVar instanceof l6c)) {
                        rd7Var2.C0(j2, true);
                    }
                    pm.i3(new u77(rd7Var2, j2, (byte) 13), 1000L);
                }
                if (z7 && (g6cVar instanceof l6c)) {
                    pm.h3(new u77(rd7Var2, j2, (byte) 11));
                    w8dVar2 = w8dVar3;
                    b = 1;
                    rd7Var2.getMessagesStorage().Y1(-j2, j2, new ArrayList(), null);
                } else {
                    w8dVar2 = w8dVar3;
                    b = 1;
                }
                if (runnable2 != null) {
                    pm.h3(new ka7(rd7Var2, k8dVar2, runnable2, b));
                }
                if (xjfVar2 != null) {
                    pm.h3(new xo0(xjfVar2, (byte) 9));
                }
                if (hif.D(w8dVar2) && !lc2.V(O0) && z6) {
                    pm.h3(new u77(rd7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(jlb jlbVar, w8d w8dVar, jlb jlbVar2, int i) {
        long j = w8dVar != null ? w8dVar.id : jlbVar2 != null ? jlbVar2.id : 0L;
        if (i == 0) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ke7(messagesStorage, -jlbVar.id, j, (byte) 3));
        }
        k2e k2eVar = new k2e();
        k2eVar.channel = k1(jlbVar);
        k2eVar.participant = w8dVar != null ? q1(w8dVar) : o1(jlbVar2);
        getConnectionsManager().sendRequest(k2eVar, new cv0((Object) this, (Object) jlbVar, (Object) w8dVar, (Object) jlbVar2, (byte) 10));
    }

    public final hyb j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, w8d w8dVar, jlb jlbVar) {
        if (w8dVar == null && jlbVar == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.remove("dialog_bar_invite" + j);
        edit.commit();
        if (pth.B(j)) {
            return;
        }
        yce yceVar = new yce();
        if (w8dVar != null) {
            yceVar.peer = n1(w8dVar.id);
        } else {
            yceVar.peer = n1(-jlbVar.id);
        }
        getConnectionsManager().sendRequest(yceVar, new gf1((byte) 2));
    }

    public final void j3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        k3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, j3 != 0 ? i8 : 0, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void j4(long j, ysb ysbVar) {
        xj6 xj6Var = this.W;
        if (xj6Var.h(j) < 0) {
            if (!lc2.o0(this.currentAccount, j) || lc2.z(this.currentAccount, 24, j)) {
                ut6 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                if (size > 0) {
                    krb krbVar = (krb) arrayList.get(size - 1);
                    if (ysbVar.date < pth.i(krbVar, mediaDataController.U(krbVar.id, 0L))) {
                        return;
                    }
                }
                yrb yrbVar = new yrb();
                yrbVar.id = j;
                yrbVar.draft = ysbVar;
                yrbVar.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                yrbVar.flags = (j >= 0 || !lc2.T(O0(Long.valueOf(-j)))) ? 0 : 1;
                xj6Var.k(j, yrbVar);
                arrayList.add(yrbVar);
                m5(null);
            }
        }
    }

    public final void j5(ufd ufdVar) {
        this.w5 = ufdVar;
        int i = this.currentAccount;
        long j = ufdVar.hash;
        this.x5.g(i, null, ufdVar);
        getNotificationCenter().k(jq7.a6, new Object[0]);
    }

    public final void k(long j, w8d w8dVar, String str, e eVar, boolean z, Runnable runnable, dd7 dd7Var) {
        j(j, w8dVar, 0, str, eVar, z, runnable, dd7Var, null, false);
    }

    public final void k0(h3c h3cVar) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (h3cVar != null) {
            gle gleVar = new gle();
            gleVar.id = new ArrayList<>();
            gleVar.id.add(h3cVar);
            W0(e).e(h3cVar.id);
            getConnectionsManager().sendRequest(gleVar, null);
            return;
        }
        ad7 W0 = W0(e);
        ArrayList arrayList = W0.b;
        if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
            W0.e(photo.id);
        }
        ile ileVar = new ile();
        byte b = 1;
        ileVar.id = new h3c(b);
        w8d b2 = b2(Long.valueOf(getUserConfig().e()));
        if (b2 == null) {
            b2 = getUserConfig().f();
        }
        if (b2 == null) {
            return;
        }
        if (b2.photo != null) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ke7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
        }
        getNotificationCenter().k(jq7.l0, new Object[0]);
        getNotificationCenter().k(2, Integer.valueOf(A5));
        getConnectionsManager().sendRequest(ileVar, new z77(this, e, b));
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        f7e f7eVar = new f7e();
        f7eVar.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(f7eVar, new gf1((byte) 2));
        Utilities.d.b(new i87(this, (byte) 23));
        z4();
    }

    public final void k3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, yze yzeVar, long j4) {
        int i14;
        yze yzeVar2;
        xvb g;
        if (i21.a) {
            StringBuilder o = qm8.o(j, "load messages in chat ", " topic_id ");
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
            xc4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (i21.a && yzeVar == null && i8 == 0) {
            yzeVar2 = new yze("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            yzeVar2 = yzeVar;
        }
        if ((j3 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || pth.B(j))) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new re7(messagesStorage, yze.d(yzeVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), yzeVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        yze yzeVar3 = yzeVar2;
        jlb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            b6e b6eVar = new b6e();
            b6eVar.peer = n1(j);
            b6eVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(b6eVar, new qjf() { // from class: da7
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    uid uidVar = (uid) obj;
                    if (uidVar == null || (uidVar instanceof wid)) {
                        return;
                    }
                    wnd wndVar = new wnd();
                    ArrayList<xub> arrayList = ((vid) uidVar).messages;
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        xub xubVar = arrayList.get(i15);
                        i15++;
                        wndVar.messages.add(d44.b(xubVar));
                    }
                    rd7.this.Z3(wndVar, wndVar.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                }
            }), i5);
            return;
        }
        if (i8 == 5) {
            sbe sbeVar = new sbe();
            sbeVar.shortcut_id = (int) j3;
            sbeVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(sbeVar, new ea7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
            return;
        }
        if (j3 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                dce dceVar = new dce();
                dceVar.peer = n1(j);
                dceVar.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(dceVar, new ea7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!lc2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final lbe lbeVar = new lbe();
                r2c n1 = n1(j);
                ezb ezbVar = new ezb();
                ezbVar.peer = n1;
                lbeVar.peers.add(ezbVar);
                getConnectionsManager().sendRequest(lbeVar, new RequestDelegate() { // from class: ga7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        rd7 rd7Var = rd7.this;
                        int i15 = i5;
                        if (tLObject == null) {
                            pm.h3(new g56(rd7Var, i15, lbeVar, bvbVar, (byte) 7));
                            return;
                        }
                        dod dodVar = (dod) tLObject;
                        if (dodVar.dialogs.isEmpty()) {
                            return;
                        }
                        krb krbVar = dodVar.dialogs.get(0);
                        if (krbVar.top_message != 0) {
                            lmd lmdVar = new lmd();
                            lmdVar.chats = dodVar.chats;
                            lmdVar.users = dodVar.users;
                            lmdVar.dialogs = dodVar.dialogs;
                            lmdVar.messages = dodVar.messages;
                            rd7Var.getMessagesStorage().j1(lmdVar, 2);
                        }
                        rd7Var.k3(j, j2, z, i, i2, i3, false, i4, i15, i6, krbVar.top_message, 0, j3, i9, i10, krbVar.unread_count, i12, z3, krbVar.unread_mentions_count, false, z6, z7, null, 0L);
                    }
                });
                return;
            }
            wae waeVar = new wae();
            waeVar.peer = n1(j);
            if (i6 == 4) {
                waeVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                waeVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                waeVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                waeVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && lc2.T(O0)) {
                waeVar.add_offset = -1;
                waeVar.limit++;
            }
            waeVar.limit = i;
            waeVar.offset_id = i2;
            waeVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(waeVar, new fa7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, waeVar, (byte) 2)), i5);
            return;
        }
        if (i8 == 3 || lc2.p0(O0)) {
            bce bceVar = new bce();
            bceVar.peer = n1(j3);
            if (lc2.p0(O0)) {
                bceVar.parent_peer = n1(j);
            }
            if (i6 == 4) {
                bceVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                bceVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                bceVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                bceVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && lc2.T(O0)) {
                bceVar.add_offset = -1;
                bceVar.limit++;
            }
            bceVar.limit = i;
            bceVar.offset_id = i2;
            bceVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(bceVar, new fa7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, bceVar, (byte) 0)), i5);
            return;
        }
        if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            k3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, yzeVar3, 0L);
            return;
        }
        if (i8 == 0) {
            wbe wbeVar = new wbe();
            wbeVar.peer = n1(j);
            wbeVar.msg_id = (int) j3;
            wbeVar.offset_date = i3;
            if (i6 == 4) {
                wbeVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                wbeVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                wbeVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                wbeVar.add_offset = (-i) + 10;
            } else if (j < 0 && i2 != 0 && lc2.T(O0)) {
                wbeVar.add_offset = -1;
                wbeVar.limit++;
            }
            wbeVar.limit = i;
            wbeVar.offset_id = i2;
            wbeVar.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(wbeVar, new fa7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, wbeVar)), i5);
        }
    }

    public final void k4(eub eubVar, boolean z) {
        if (eubVar == null) {
            return;
        }
        int i = eubVar.id;
        ConcurrentHashMap concurrentHashMap = this.c;
        if (z) {
            concurrentHashMap.putIfAbsent(Integer.valueOf(i), eubVar);
        } else {
            concurrentHashMap.put(Integer.valueOf(i), eubVar);
        }
    }

    public final void l(jlb jlbVar, e eVar, ArrayList arrayList, int i, dt2 dt2Var, dt2 dt2Var2, uv7 uv7Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        qnd qndVar = new qnd();
        qndVar.updates = new p8d();
        jlb jlbVar2 = jlbVar;
        long j = jlbVar2.id;
        for (int i2 = 0; i2 < size; i2++) {
            w8d w8dVar = (w8d) arrayList.get(i2);
            j(j, w8dVar, i, null, eVar, false, new tz6(dt2Var, w8dVar, (byte) 26), new fi6(dt2Var2, w8dVar, (byte) 13), new q97(this, qndVar, iArr, size, jlbVar2, uv7Var), false);
            n4(w8dVar, false, false);
            jlbVar2 = jlbVar;
        }
    }

    public final void l2(dve dveVar, cve cveVar, boolean z) {
        i1d i1dVar;
        String str;
        if (cveVar != null) {
            i1dVar = cveVar.r;
            str = cveVar.o;
        } else {
            i1dVar = dveVar.J;
            str = dveVar.e;
        }
        boolean z2 = cveVar == null && dveVar.h;
        boolean z3 = cveVar != null ? cveVar.q : dveVar.n;
        lxd lxdVar = new lxd();
        lxdVar.dark = z;
        if (i1dVar != null) {
            lxdVar.format = "android";
            d6c d6cVar = new d6c();
            d6cVar.id = i1dVar.id;
            d6cVar.access_hash = i1dVar.access_hash;
            lxdVar.theme = d6cVar;
        }
        byte b = 2;
        getConnectionsManager().sendRequest(lxdVar, new gf1(b));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mxd mxdVar = new mxd();
        q6c q6cVar = new q6c();
        q6cVar.slug = str;
        mxdVar.wallpaper = q6cVar;
        obd obdVar = new obd();
        mxdVar.settings = obdVar;
        obdVar.blur = z2;
        obdVar.motion = z3;
        getConnectionsManager().sendRequest(mxdVar, new gf1(b));
    }

    public final void l3(w8d w8dVar, jlb jlbVar, boolean z) {
        long j;
        if (w8dVar != null) {
            j = w8dVar.id;
        } else if (jlbVar == null) {
            return;
        } else {
            j = -jlbVar.id;
        }
        xj6 xj6Var = this.p0;
        if (xj6Var.h(j) < 0) {
            if (i21.a) {
                xc4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (i21.a) {
                    xc4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            xj6Var.k(j, Boolean.TRUE);
            mbe mbeVar = new mbe();
            if (w8dVar != null) {
                mbeVar.peer = n1(w8dVar.id);
            } else {
                mbeVar.peer = n1(-jlbVar.id);
            }
            getConnectionsManager().sendRequest(mbeVar, new z77(this, j, (byte) 17));
        }
    }

    public final void l4(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k4((eub) arrayList.get(i), true);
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
        yyd yydVar = new yyd();
        yydVar.flags |= 1;
        yydVar.open_external_browser = z;
        yydVar.url = str;
        getConnectionsManager().sendRequestTyped(yydVar, new y87(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            xc7[] xc7VarArr = this.Q;
            if (i >= xc7VarArr.length) {
                return p2();
            }
            if (w0(xc7VarArr[i])) {
                return true;
            }
            i++;
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(jq7.I5, Integer.valueOf(i));
    }

    public final void m3(int i) {
        SparseIntArray sparseIntArray = this.m2;
        if (sparseIntArray.indexOfKey(i) < 0) {
            byte b = 0;
            if (getUserConfig().j().getBoolean("2pinnedDialogsLoaded" + i, false)) {
                return;
            }
            sparseIntArray.put(i, 1);
            nbe nbeVar = new nbe();
            nbeVar.folder_id = i;
            getConnectionsManager().sendRequest(nbeVar, new v87(this, i, b));
        }
    }

    public final void m4(long j, jc2 jc2Var) {
        this.i1.k(jc2Var.b.id, jc2Var);
        this.j1.k(j, jc2Var);
        nlb P0 = P0(j);
        if (P0 != null) {
            P0.call = jc2Var.h(jc2Var.a);
        }
        getNotificationCenter().k(jq7.x2, Long.valueOf(j), Long.valueOf(jc2Var.b.id), Boolean.FALSE);
        h3(0, j, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x031c, code lost:
    
        if (r6 < r29.R) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04d6, code lost:
    
        if ((r3 > r19 ? lc2.v0(r2, w1(r2).b2(java.lang.Long.valueOf(r3))) : lc2.X(r2, w1(r2).O0(java.lang.Long.valueOf(-r3)))) == false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(xj6 xj6Var) {
        boolean z;
        eub c1;
        jlb O0;
        ArrayList arrayList;
        eub c12;
        w8d f;
        krb krbVar;
        long j;
        long j2;
        klb klbVar;
        jlb jlbVar;
        boolean z2;
        boolean z3;
        klb klbVar2;
        klb klbVar3;
        mlb mlbVar;
        a9c a9cVar;
        int i;
        jlb O02;
        LongSparseIntArray longSparseIntArray;
        xj6 xj6Var2;
        LongSparseIntArray longSparseIntArray2;
        if (xj6Var == null && a.x) {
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
        xj6 xj6Var3 = this.W;
        LongSparseIntArray longSparseIntArray3 = this.P4;
        longSparseIntArray3.clear();
        LongSparseIntArray longSparseIntArray4 = this.Q4;
        longSparseIntArray4.clear();
        xj6 xj6Var4 = this.S4;
        xj6Var4.b();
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
            krb krbVar2 = (krb) arrayList2.get(i2);
            if (krbVar2 instanceof zrb) {
                long j3 = krbVar2.community_id;
                jlb O03 = O0(Long.valueOf(j3));
                if ((O03 == null || O03.collapsed_in_dialogs) && xj6Var4.f(j3) == null) {
                    xj6Var4.k(j3, krbVar2);
                    i2++;
                } else {
                    arrayList2.remove(i2);
                    i2--;
                    size--;
                    i2++;
                }
            } else {
                long j4 = krbVar2.id;
                if (j4 < 0) {
                    jlb O04 = O0(Long.valueOf(-j4));
                    if (lc2.Y(O04)) {
                        arrayList2.remove(i2);
                        i2--;
                        size--;
                    } else if (lc2.X(this.currentAccount, O04)) {
                        long j5 = O04.linked_community_id;
                        longSparseIntArray3.put(j5, Math.max(longSparseIntArray3.get(j5), krbVar2.last_message_date));
                        longSparseIntArray4.put(j5, X0(krbVar2) + longSparseIntArray4.get(j5));
                        if (krbVar2.unread_mark) {
                            longSparseIntArray5.put(j5, 1);
                        }
                    }
                } else if (j4 > 0) {
                    w8d b2 = b2(Long.valueOf(j4));
                    if (lc2.v0(this.currentAccount, b2)) {
                        long j6 = b2.linked_community_id;
                        longSparseIntArray3.put(j6, Math.max(longSparseIntArray3.get(j6), krbVar2.last_message_date));
                        longSparseIntArray4.put(j6, X0(krbVar2) + longSparseIntArray4.get(j6));
                        if (krbVar2.unread_mark) {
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
        lmd lmdVar = null;
        while (i3 < size2) {
            boolean z4 = z;
            long keyAt = longSparseIntArray3.keyAt(i3);
            int valueAt = longSparseIntArray3.valueAt(i3);
            long j8 = j7;
            int i4 = longSparseIntArray4.get(keyAt);
            boolean z6 = longSparseIntArray5.get(keyAt) > 0 ? z4 : false;
            LongSparseIntArray longSparseIntArray6 = longSparseIntArray3;
            krb krbVar3 = (krb) xj6Var4.f(keyAt);
            if (krbVar3 != null) {
                krbVar3.unread_count = i4;
                krbVar3.last_message_date = valueAt;
                krbVar3.unread_mark = z6;
                longSparseIntArray = longSparseIntArray4;
                xj6Var2 = xj6Var4;
                longSparseIntArray2 = longSparseIntArray5;
            } else {
                longSparseIntArray = longSparseIntArray4;
                long j9 = -keyAt;
                xj6Var2 = xj6Var4;
                krb krbVar4 = (krb) xj6Var3.f(j9);
                longSparseIntArray2 = longSparseIntArray5;
                if (krbVar4 instanceof zrb) {
                    krbVar4.unread_count = i4;
                    krbVar4.last_message_date = valueAt;
                    krbVar4.unread_mark = z6;
                    arrayList2.add(krbVar4);
                } else {
                    zrb zrbVar = new zrb();
                    zrbVar.community_id = keyAt;
                    if (krbVar4 != null) {
                        zrbVar.pinned = krbVar4.pinned;
                        zrbVar.pinnedNum = krbVar4.pinnedNum;
                        zrbVar.notify_settings = krbVar4.notify_settings;
                    } else {
                        zrbVar.notify_settings = new imc();
                    }
                    zrbVar.unread_mark = z6;
                    zrbVar.last_message_date = valueAt;
                    zrbVar.unread_count = i4;
                    pth.w(zrbVar);
                    xj6Var3.k(j9, zrbVar);
                    arrayList2.add(zrbVar);
                    if (krbVar4 == null) {
                        if (lmdVar == null) {
                            lmdVar = new lmd();
                        }
                        lmdVar.dialogs.add(zrbVar);
                    }
                }
            }
            i3++;
            z = z4;
            j7 = j8;
            longSparseIntArray4 = longSparseIntArray;
            longSparseIntArray3 = longSparseIntArray6;
            longSparseIntArray5 = longSparseIntArray2;
            xj6Var4 = xj6Var2;
        }
        boolean z7 = z;
        long j10 = j7;
        if (lmdVar != null) {
            getMessagesStorage().j1(lmdVar, 2);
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
        xc7[] xc7VarArr = this.Q;
        if (xc7VarArr[0] != null || xc7VarArr[z7 ? 1 : 0] != null) {
            int i7 = 0;
            while (true) {
                xc7[] xc7VarArr2 = this.Q;
                if (i7 >= xc7VarArr2.length) {
                    break;
                }
                xc7 xc7Var = xc7VarArr2[i7];
                this.x4 = xc7Var;
                if (xc7Var != null) {
                    ArrayList arrayList5 = xc7Var.k;
                    ArrayList arrayList6 = xc7Var.l;
                    arrayList5.clear();
                    arrayList6.clear();
                    boolean w0 = w0(this.x4);
                    try {
                        Collections.sort(this.y, this.y4);
                    } catch (Exception e2) {
                        xc4.g(e2, z7);
                    }
                    int size3 = this.y.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        krb krbVar5 = (krb) this.y.get(i8);
                        boolean z8 = krbVar5 instanceof zrb;
                        if ((krbVar5 instanceof yrb) || z8) {
                            long j11 = krbVar5.id;
                            if (!z8 || (O0 = O0(Long.valueOf(-j11))) == null || O0.collapsed_in_dialogs) {
                                if (pth.B(j11) && (c1 = c1(Integer.valueOf((int) (j11 & 4294967295L)))) != null) {
                                    j11 = c1.user_id;
                                }
                                if (this.x4.b(getAccountInstance(), j11, krbVar5, w0 && E2(krbVar5, j11))) {
                                    if (x(krbVar5)) {
                                        arrayList6.add(krbVar5);
                                    }
                                    arrayList5.add(krbVar5);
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
        krb krbVar6 = this.v2;
        if (krbVar6 != null) {
            long j12 = krbVar6.id;
            if (j12 < j10 && (O02 = O0(Long.valueOf(-j12))) != null && !O02.left) {
                this.w2 = false;
            }
        }
        int size4 = this.y.size();
        boolean z9 = false;
        int i9 = 0;
        while (i9 < size4) {
            krb krbVar7 = (krb) this.y.get(i9);
            if (krbVar7 instanceof yrb) {
                ArrayList arrayList7 = (ArrayList) this.X.f(krbVar7.id);
                if (arrayList7 != null) {
                    int i10 = Integer.MIN_VALUE;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        n57 n57Var = (n57) arrayList7.get(i11);
                        if (n57Var != null && (a9cVar = n57Var.k) != null && (i = a9cVar.date) > i10) {
                            i10 = i;
                        }
                    }
                    if (i10 > Integer.MIN_VALUE) {
                    }
                }
                if (!pth.B(krbVar7.id)) {
                    this.I.add(krbVar7);
                    boolean x = pth.x(krbVar7);
                    long j13 = krbVar7.id;
                    if (x) {
                        jlb O05 = O0(Long.valueOf(-j13));
                        if (O05 != null && ((z2 = O05.creator) || (((z3 = O05.megagroup) && (((klbVar3 = O05.admin_rights) != null && (klbVar3.post_messages || klbVar3.add_admins)) || (mlbVar = O05.default_banned_rights) == null || !mlbVar.invite_users)) || (!z3 && (klbVar2 = O05.admin_rights) != null && klbVar2.add_admins)))) {
                            if (!z2) {
                                boolean z10 = O05.megagroup;
                                klb klbVar4 = O05.admin_rights;
                                if (!z10 ? klbVar4 == null : klbVar4 == null) {
                                    this.J.add(krbVar7);
                                }
                            }
                            if (O05.megagroup) {
                                this.L.add(krbVar7);
                            } else {
                                this.K.add(krbVar7);
                            }
                        }
                        if (O05 == null || !O05.megagroup) {
                            this.M.add(krbVar7);
                        } else {
                            this.P.add(krbVar7);
                        }
                    } else if (j13 < j10) {
                        if (xj6Var == null || (jlbVar = (jlb) xj6Var.f(-j13)) == null || jlbVar.migrated_to == null) {
                            jlb O06 = O0(Long.valueOf(-krbVar7.id));
                            if (O06 != null && (((klbVar = O06.admin_rights) != null && (klbVar.add_admins || klbVar.invite_users)) || O06.creator)) {
                                if (O06.creator) {
                                    this.L.add(krbVar7);
                                } else {
                                    this.J.add(krbVar7);
                                }
                            }
                            this.P.add(krbVar7);
                        } else {
                            this.y.remove(i9);
                            i9--;
                            size4--;
                        }
                    } else if (j13 != e) {
                        this.N.add(krbVar7);
                        if (!hif.A(krbVar7.id) && krbVar7.id != 489000) {
                            this.O.add(krbVar7);
                        }
                    }
                }
                if (x(krbVar7) && krbVar7.folder_id == 0) {
                    long j14 = krbVar7.id;
                    ArrayList arrayList8 = this.H;
                    if (j14 == e) {
                        arrayList8.add(0, krbVar7);
                        z9 = true;
                    } else {
                        arrayList8.add(krbVar7);
                    }
                }
                boolean z11 = z9;
                if (!H2(krbVar7.id) && (X0(krbVar7) != 0 || krbVar7.unread_mark)) {
                    t2(krbVar7.id, 0L, null);
                }
                krbVar = this.v2;
                if (krbVar == null && krbVar7.id == krbVar.id && this.w2) {
                    this.y.remove(i9);
                    i9--;
                    size4--;
                } else {
                    xj6 xj6Var5 = this.x;
                    j = krbVar7.id;
                    if (j <= j10) {
                        w8d b22 = b2(Long.valueOf(j));
                        if (b22 != null) {
                            j2 = b22.linked_community_id;
                            if (j2 != j10) {
                                ArrayList arrayList9 = (ArrayList) xj6Var5.f(j2);
                                if (arrayList9 == null) {
                                    arrayList9 = tm6.t(xj6Var5, j2);
                                }
                                arrayList9.add(krbVar7);
                                int i12 = this.currentAccount;
                                long j15 = krbVar7.id;
                            }
                        }
                        d(-1, krbVar7);
                    } else {
                        jlb O07 = O0(Long.valueOf(-j));
                        if (O07 != null) {
                            j2 = O07.linked_community_id;
                            if (j2 != j10) {
                            }
                        }
                        d(-1, krbVar7);
                    }
                }
                z9 = z11;
            } else {
                if (krbVar7 instanceof zrb) {
                    jlb O08 = O0(Long.valueOf(-krbVar7.id));
                    if (O08 != null && O08.collapsed_in_dialogs) {
                        this.H.add(krbVar7);
                    }
                }
                boolean z112 = z9;
                if (!H2(krbVar7.id)) {
                    t2(krbVar7.id, 0L, null);
                }
                krbVar = this.v2;
                if (krbVar == null) {
                }
                xj6 xj6Var52 = this.x;
                j = krbVar7.id;
                if (j <= j10) {
                }
                z9 = z112;
            }
            i9++;
        }
        krb krbVar8 = this.v2;
        if (krbVar8 != null && this.w2) {
            this.y.add(0, krbVar8);
            d(-2, this.v2);
        }
        if (!z9 && (f = getUserConfig().f()) != null) {
            yrb yrbVar = new yrb();
            yrbVar.id = f.id;
            yrbVar.notify_settings = new imc();
            umc umcVar = new umc();
            yrbVar.peer = umcVar;
            umcVar.user_id = f.id;
            this.H.add(0, yrbVar);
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
            xc7[] xc7VarArr3 = this.Q;
            if (i15 >= xc7VarArr3.length) {
                break;
            }
            xc7 xc7Var2 = xc7VarArr3[i15];
            if (y2(xc7Var2)) {
                ArrayList arrayList10 = xc7Var2.k;
                for (int size5 = arrayList10.size() - 1; size5 >= 0; size5--) {
                    krb krbVar9 = (krb) arrayList10.get(size5);
                    if (!w2(krbVar9)) {
                        if (!E2(krbVar9, (!pth.B(krbVar9.id) || (c12 = c1(Integer.valueOf((int) (krbVar9.id & 4294967295L)))) == null) ? krbVar9.id : c12.user_id)) {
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
            krb krbVar10 = (krb) arrayList.get(i16);
            if ((krbVar10 instanceof asb) || w2(krbVar10) || E2(krbVar10, krbVar10.id)) {
                this.w4.add(krbVar10);
            }
        }
    }

    public final void n(ArrayList arrayList) {
        SharedPreferences.Editor edit = w1(this.currentAccount).c4.edit();
        for (int i = 0; i < arrayList.size(); i++) {
            krb krbVar = (krb) arrayList.get(i);
            if (krbVar.peer != null && (krbVar.notify_settings instanceof imc)) {
                c50 c50Var = getNotificationsController().k0;
                c50Var.getClass();
                long G1 = n57.G1(krbVar.peer);
                if ((krbVar.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(tm6.o(G1, "silent_"), krbVar.notify_settings.silent);
                } else {
                    edit.remove("silent_" + G1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c50Var.a);
                hmc hmcVar = krbVar.notify_settings;
                if ((hmcVar.flags & 4) == 0) {
                    edit.remove("notify2_" + G1);
                } else if (hmcVar.mute_until <= connectionsManager.getCurrentTime()) {
                    edit.putInt("notify2_" + G1, 0);
                } else if (krbVar.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                    edit.putInt("notify2_" + G1, 2);
                    krbVar.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                } else {
                    edit.putInt("notify2_" + G1, 3);
                    edit.putInt(tm6.o(G1, "notifyuntil_"), krbVar.notify_settings.mute_until);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new s87(this, i, (byte) 1));
        if (sparseArray != null) {
            pm.h3(new vd6((Object) this, j, (Object) sparseArray, (byte) 4));
        }
    }

    public final r2c n1(long j) {
        if (j == getUserConfig().e()) {
            return new a3c();
        }
        if (j >= 0) {
            w8d b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.access_hash == 0) {
                long j2 = b2.fromMessageDialogId;
                if (j2 != 0 && j2 != j && b2.fromMessageId != 0) {
                    c3c c3cVar = new c3c();
                    c3cVar.user_id = j;
                    c3cVar.peer = n1(b2.fromMessageDialogId);
                    c3cVar.msg_id = b2.fromMessageId;
                    return c3cVar;
                }
            }
            b3c b3cVar = new b3c();
            b3cVar.user_id = j;
            if (b2 != null) {
                b3cVar.access_hash = b2.access_hash;
            }
            return b3cVar;
        }
        long j3 = -j;
        jlb O0 = O0(Long.valueOf(j3));
        if (!lc2.T(O0)) {
            x2c x2cVar = new x2c();
            x2cVar.chat_id = j3;
            return x2cVar;
        }
        if (O0 != null && O0.access_hash == 0) {
            long j4 = O0.fromMessageDialogId;
            if (j4 != 0 && j4 != j && O0.fromMessageId != 0) {
                u2c u2cVar = new u2c();
                u2cVar.channel_id = j3;
                u2cVar.peer = n1(O0.fromMessageDialogId);
                u2cVar.msg_id = O0.fromMessageId;
                return u2cVar;
            }
        }
        t2c t2cVar = new t2c();
        t2cVar.channel_id = j3;
        t2cVar.access_hash = O0.access_hash;
        return t2cVar;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(boolean z, j71 j71Var) {
        if (j71Var != null) {
            this.C4 = j71Var;
        }
        if (getUserConfig().o()) {
            if (z) {
                getUserConfig().T = false;
                getUserConfig().u(false);
            } else if (getUserConfig().T) {
                return;
            }
            getConnectionsManager().sendRequest(new j9e((byte) 2), new w77(this, (byte) 21));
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
    public final boolean n4(w8d w8dVar, boolean z, boolean z2) {
        boolean z3;
        w8d w8dVar2;
        ConcurrentHashMap concurrentHashMap;
        x9d x9dVar;
        x9d x9dVar2;
        long j;
        int i;
        String str;
        int i2;
        String str2;
        byte b = 0;
        if (w8dVar != null) {
            if (z) {
                long j2 = w8dVar.id;
                if (j2 / 1000 != 333 && j2 != 777000) {
                    z3 = true;
                    Long valueOf = Long.valueOf(w8dVar.id);
                    ConcurrentHashMap concurrentHashMap2 = this.d;
                    w8dVar2 = (w8d) concurrentHashMap2.get(valueOf);
                    if (w8dVar2 == w8dVar || z2) {
                        concurrentHashMap = this.e;
                        if (w8dVar2 != null && !TextUtils.isEmpty(w8dVar2.username)) {
                            concurrentHashMap.remove(w8dVar2.username.toLowerCase());
                        }
                        if (w8dVar2 != null && w8dVar2.usernames != null) {
                            for (i2 = 0; i2 < w8dVar2.usernames.size(); i2++) {
                                wad wadVar = w8dVar2.usernames.get(i2);
                                if (wadVar != null && (str2 = wadVar.username) != null) {
                                    concurrentHashMap.remove(str2.toLowerCase());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(w8dVar.username)) {
                            concurrentHashMap.put(w8dVar.username.toLowerCase(), w8dVar);
                        }
                        if (w8dVar.usernames != null) {
                            for (int i3 = 0; i3 < w8dVar.usernames.size(); i3++) {
                                wad wadVar2 = w8dVar.usernames.get(i3);
                                if (wadVar2 != null && (str = wadVar2.username) != null && wadVar2.active) {
                                    concurrentHashMap.put(str.toLowerCase(), w8dVar);
                                }
                            }
                        }
                        C5(w8dVar.id, w8dVar.emoji_status);
                        if (w8dVar2 != null && w8dVar2.access_hash == 0) {
                            j = w8dVar.fromMessageDialogId;
                            if (j != 0 && (i = w8dVar.fromMessageId) != 0) {
                                w8dVar2.fromMessageDialogId = j;
                                w8dVar2.fromMessageId = i;
                            }
                        }
                        if (!w8dVar.min) {
                            if (w8dVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(w8dVar.id), w8dVar);
                                return false;
                            }
                            if (!z3) {
                                e2().T(w8dVar2, w8dVar);
                                if (w8dVar.bot) {
                                    String str3 = w8dVar.username;
                                    if (str3 != null) {
                                        w8dVar2.username = str3;
                                        w8dVar2.flags |= 8;
                                    } else {
                                        w8dVar2.flags &= -9;
                                        w8dVar2.username = null;
                                    }
                                }
                                if (w8dVar.apply_min_photo) {
                                    u9d u9dVar = w8dVar.photo;
                                    if (u9dVar != null) {
                                        w8dVar2.photo = u9dVar;
                                        w8dVar2.flags |= 32;
                                        return false;
                                    }
                                    w8dVar2.flags &= -33;
                                    w8dVar2.photo = null;
                                    return false;
                                }
                            }
                        } else if (!z3) {
                            concurrentHashMap2.put(Long.valueOf(w8dVar.id), w8dVar);
                            if (w8dVar.id == getUserConfig().e()) {
                                getUserConfig().v(w8dVar);
                                getUserConfig().u(true);
                            }
                            e2().T(w8dVar2, w8dVar);
                            if (w8dVar.bot) {
                                Long valueOf2 = Long.valueOf(w8dVar.id);
                                ConcurrentHashMap concurrentHashMap3 = this.o1;
                                Integer num = (Integer) concurrentHashMap3.get(valueOf2);
                                if (num != null && w8dVar.bot_info_version > num.intValue()) {
                                    concurrentHashMap3.put(Long.valueOf(w8dVar.id), Integer.valueOf(w8dVar.bot_info_version));
                                    pm.h3(new z87(this, w8dVar, b));
                                }
                            }
                            if (w8dVar2 != null && (x9dVar = w8dVar.status) != null && (x9dVar2 = w8dVar2.status) != null && x9dVar.expires != x9dVar2.expires) {
                                return true;
                            }
                        } else {
                            if (w8dVar2 == null) {
                                concurrentHashMap2.put(Long.valueOf(w8dVar.id), w8dVar);
                                return false;
                            }
                            if (w8dVar2.min) {
                                if (w8dVar2.bot) {
                                    String str4 = w8dVar2.username;
                                    if (str4 != null) {
                                        w8dVar.username = str4;
                                        w8dVar.flags |= 8;
                                    } else {
                                        w8dVar.flags &= -9;
                                        w8dVar.username = null;
                                    }
                                }
                                if (w8dVar2.apply_min_photo) {
                                    u9d u9dVar2 = w8dVar2.photo;
                                    if (u9dVar2 != null) {
                                        w8dVar.photo = u9dVar2;
                                        w8dVar.flags |= 32;
                                    } else {
                                        w8dVar.flags &= -33;
                                        w8dVar.photo = null;
                                    }
                                }
                                concurrentHashMap2.put(Long.valueOf(w8dVar.id), w8dVar);
                            }
                        }
                    }
                }
            }
            z3 = false;
            Long valueOf3 = Long.valueOf(w8dVar.id);
            ConcurrentHashMap concurrentHashMap22 = this.d;
            w8dVar2 = (w8d) concurrentHashMap22.get(valueOf3);
            if (w8dVar2 == w8dVar) {
            }
            concurrentHashMap = this.e;
            if (w8dVar2 != null) {
                concurrentHashMap.remove(w8dVar2.username.toLowerCase());
            }
            if (w8dVar2 != null) {
                while (i2 < w8dVar2.usernames.size()) {
                }
            }
            if (!TextUtils.isEmpty(w8dVar.username)) {
            }
            if (w8dVar.usernames != null) {
            }
            C5(w8dVar.id, w8dVar.emoji_status);
            if (w8dVar2 != null) {
                j = w8dVar.fromMessageDialogId;
                if (j != 0) {
                    w8dVar2.fromMessageDialogId = j;
                    w8dVar2.fromMessageId = i;
                }
            }
            if (!w8dVar.min) {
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
            krb krbVar = (krb) arrayList.get(i);
            if (krbVar instanceof yrb) {
                ylc ylcVar = krbVar.peer;
                if (ylcVar instanceof umc) {
                    long j = ylcVar.user_id;
                    if (v2(j) != krbVar.spam) {
                        if (editor == null) {
                            editor = this.c4.edit();
                        }
                        i4(editor, j, krbVar.spam);
                        if (krbVar.spam) {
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
            pm.h3(new g87(this, arrayList2, (byte) 3));
        }
    }

    public final void o0(boolean z) {
        x8d c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().r2(c2, false);
            if (z) {
                wyd wydVar = new wyd();
                wydVar.enabled = false;
                getConnectionsManager().sendRequest(wydVar, null);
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
        getConnectionsManager().sendRequest(new nce(), new w77(this, (byte) 13));
    }

    public final void o4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            if (n4((w8d) arrayList.get(i), z, false)) {
                z2 = true;
            }
        }
        if (z2) {
            pm.h3(new vb7(this, (byte) 8));
        }
    }

    public final void o5(jlb jlbVar, int i, boolean z, bn1 bn1Var) {
        if (jlbVar == null) {
            return;
        }
        Utilities.d.b(new qk3(this, jlbVar, z, i, bn1Var));
    }

    public final boolean p(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            j4d j4dVar = (j4d) arrayList.get(i);
            int size2 = j4dVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                wvb wvbVar = j4dVar.folder_peers.get(i2);
                krb krbVar = (krb) this.W.f(pth.n(wvbVar.peer));
                if (krbVar != null) {
                    int i3 = krbVar.folder_id;
                    int i4 = wvbVar.folder_id;
                    if (i3 != i4) {
                        krbVar.pinned = false;
                        krbVar.pinnedNum = 0;
                        krbVar.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().N1(((j4d) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().w1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new of7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final r2c p1(ylc ylcVar) {
        if (ylcVar instanceof smc) {
            x2c x2cVar = new x2c();
            x2cVar.chat_id = ylcVar.chat_id;
            return x2cVar;
        }
        if (!(ylcVar instanceof qmc)) {
            w8d b2 = b2(Long.valueOf(ylcVar.user_id));
            if (b2 == null || b2.access_hash != 0 || b2.fromMessageDialogId == 0 || b2.fromMessageId == 0) {
                b3c b3cVar = new b3c();
                b3cVar.user_id = ylcVar.user_id;
                if (b2 != null) {
                    b3cVar.access_hash = b2.access_hash;
                }
                return b3cVar;
            }
            c3c c3cVar = new c3c();
            c3cVar.user_id = ylcVar.user_id;
            c3cVar.peer = n1(b2.fromMessageDialogId);
            c3cVar.msg_id = b2.fromMessageId;
            return c3cVar;
        }
        jlb O0 = O0(Long.valueOf(ylcVar.channel_id));
        if (O0 != null && O0.access_hash == 0) {
            long j = O0.fromMessageDialogId;
            if (j != 0 && j != ylcVar.channel_id && O0.fromMessageId != 0) {
                u2c u2cVar = new u2c();
                u2cVar.channel_id = ylcVar.channel_id;
                u2cVar.peer = n1(O0.fromMessageDialogId);
                u2cVar.msg_id = O0.fromMessageId;
                return u2cVar;
            }
        }
        t2c t2cVar = new t2c();
        t2cVar.channel_id = ylcVar.channel_id;
        if (O0 != null) {
            t2cVar.access_hash = O0.access_hash;
        }
        return t2cVar;
    }

    public final boolean p2() {
        return this.L0.size() > 1 && this.u4.contains(0);
    }

    public final void p3(long j, jlb jlbVar) {
        r2c t2cVar;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (jlbVar instanceof mob) {
            long j2 = jlbVar.id;
            xj6 xj6Var = this.X0;
            if (xj6Var.h(j2) < 0) {
                long j3 = jlbVar.access_hash;
                if (j3 == 0 && jlbVar.fromMessageDialogId != 0 && jlbVar.fromMessageId != 0) {
                    t2cVar = new u2c();
                    t2cVar.channel_id = jlbVar.id;
                    t2cVar.peer = n1(jlbVar.fromMessageDialogId);
                    t2cVar.msg_id = jlbVar.fromMessageId;
                } else if (j3 == 0) {
                    if (j != 0) {
                        getMessagesStorage().w1(j);
                        return;
                    }
                    return;
                } else {
                    t2cVar = new t2c();
                    t2cVar.channel_id = jlbVar.id;
                    t2cVar.access_hash = jlbVar.access_hash;
                }
                xj6Var.k(jlbVar.id, Boolean.TRUE);
                lbe lbeVar = new lbe();
                ezb ezbVar = new ezb();
                ezbVar.peer = t2cVar;
                lbeVar.peers.add(ezbVar);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(jlbVar.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        jlbVar.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        xc4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(lbeVar, new r97((Object) this, j, (Object) jlbVar, (byte) 5));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(lbeVar, new r97((Object) this, j, (Object) jlbVar, (byte) 5));
            }
        }
    }

    public final void p4(int i, String str) {
        if (TextUtils.isEmpty(str) || this.h2 || getUserConfig().e() == 0) {
            return;
        }
        if (getUserConfig().d && str.equals(yda.f)) {
            return;
        }
        this.h2 = true;
        this.i2 = SystemClock.elapsedRealtime();
        if (yda.k == null) {
            yda.k = new byte[256];
            Utilities.b.nextBytes(yda.k);
            yda.z();
        }
        nxd nxdVar = new nxd();
        nxdVar.other_uids = new ArrayList<>();
        nxdVar.token_type = i;
        nxdVar.token = str;
        byte b = 0;
        nxdVar.no_muted = false;
        nxdVar.secret = yda.k;
        for (int i2 = 0; i2 < 4; i2++) {
            yhf h = yhf.h(i2);
            if (i2 != this.currentAccount && h.o()) {
                long e = h.e();
                nxdVar.other_uids.add(Long.valueOf(e));
                if (i21.a) {
                    b50.q(this.currentAccount, qm8.o(e, "add other uid = ", " for account "));
                }
            }
        }
        getConnectionsManager().sendRequest(nxdVar, new gc7(this, i, str, b));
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

    public final void q(ArrayList arrayList, ArrayList arrayList2, wmc wmcVar) {
        this.A3 = arrayList != null ? new HashSet(arrayList) : new HashSet();
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = wmcVar;
        getNotificationCenter().k(jq7.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final boolean q2(jlb jlbVar) {
        jlb O0;
        if (jlbVar == null) {
            return false;
        }
        hyb hybVar = jlbVar.migrated_to;
        return (hybVar == null || (O0 = O0(Long.valueOf(hybVar.channel_id))) == null) ? jlbVar.noforwards : O0.noforwards;
    }

    public final void q3(r2c r2cVar, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (r2cVar != null) {
            long m = pth.m(r2cVar);
            xj6 xj6Var = this.Y0;
            if (xj6Var.h(m) >= 0) {
                return;
            }
            xj6Var.k(m, Boolean.TRUE);
            if (i21.a) {
                xc4.b("load unknown dialog " + m);
            }
            lbe lbeVar = new lbe();
            ezb ezbVar = new ezb();
            ezbVar.peer = r2cVar;
            lbeVar.peers.add(ezbVar);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(r2cVar.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    r2cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    xc4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(lbeVar, new k97(this, j, m, (byte) 0));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(lbeVar, new k97(this, j, m, (byte) 0));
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
            if (w2((krb) this.W.f(j)) || !m0()) {
                return;
            }
            m5(null);
            getNotificationCenter().k(jq7.R2, Long.valueOf(j));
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

    public final void r(g8d g8dVar) {
        ufd ufdVar = this.w5;
        if (ufdVar == null) {
            return;
        }
        if (g8dVar.delete) {
            if (h3h.a(g8dVar.flags, 1)) {
                boolean z = g8dVar.open_external_browser;
                ufd ufdVar2 = this.w5;
                if (z) {
                    l0(ufdVar2.external_exceptions, g8dVar.exception);
                } else {
                    l0(ufdVar2.inapp_exceptions, g8dVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, g8dVar.exception);
                l0(this.w5.inapp_exceptions, g8dVar.exception);
            }
        } else if (g8dVar.open_external_browser) {
            ArrayList<wcd> arrayList = ufdVar.external_exceptions;
            wcd wcdVar = g8dVar.exception;
            l0(arrayList, wcdVar);
            arrayList.add(wcdVar);
            l0(this.w5.inapp_exceptions, g8dVar.exception);
        } else {
            ArrayList<wcd> arrayList2 = ufdVar.inapp_exceptions;
            wcd wcdVar2 = g8dVar.exception;
            l0(arrayList2, wcdVar2);
            arrayList2.add(wcdVar2);
            l0(this.w5.external_exceptions, g8dVar.exception);
        }
        j5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        xj6 xj6Var = this.W;
        if (((krb) xj6Var.f(j)) instanceof asb) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        asb asbVar = new asb();
        asbVar.id = j;
        asbVar.peer = new umc();
        vvb vvbVar = new vvb();
        asbVar.folder = vvbVar;
        vvbVar.id = i;
        vvbVar.title = md6.M0(2131754089, null);
        asbVar.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            krb krbVar = (krb) arrayList.get(i2);
            if (krbVar.pinned) {
                i3 = Math.max(krbVar.pinnedNum, i3);
            } else if (krbVar.id != this.x2) {
                break;
            }
            i2++;
        }
        asbVar.pinnedNum = i3 + 1;
        lmd lmdVar = new lmd();
        lmdVar.dialogs.add(asbVar);
        getMessagesStorage().j1(lmdVar, 1);
        xj6Var.k(j, asbVar);
        arrayList.add(0, asbVar);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return lc2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(int i, w8d w8dVar, boolean z) {
        hg7 messagesStorage = getMessagesStorage();
        if (w8dVar == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new ms1((Object) messagesStorage, (Object) w8dVar, z, i, (byte) 9));
        }
    }

    public final void r4(ArrayList arrayList, long j) {
        if (j == 0 && (arrayList == null || arrayList.isEmpty())) {
            return;
        }
        lbe lbeVar = new lbe();
        xj6 xj6Var = this.H4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                r2c n1 = n1(((krb) arrayList.get(i)).id);
                if (!(n1 instanceof t2c) || n1.access_hash != 0) {
                    ezb ezbVar = new ezb();
                    ezbVar.peer = n1;
                    long m = pth.m(n1);
                    Long l = (Long) xj6Var.f(m);
                    if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                        lbeVar.peers.add(ezbVar);
                        xj6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
        } else {
            r2c n12 = n1(j);
            if ((n12 instanceof t2c) && n12.access_hash == 0) {
                return;
            }
            ezb ezbVar2 = new ezb();
            ezbVar2.peer = n12;
            long m2 = pth.m(n12);
            Long l2 = (Long) xj6Var.f(m2);
            if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                lbeVar.peers.add(ezbVar2);
                xj6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (lbeVar.peers.isEmpty()) {
            return;
        }
        getConnectionsManager().sendRequest(lbeVar, new w77(this, (byte) 26));
    }

    public final boolean r5(w8d w8dVar) {
        if (w8dVar != null && w8dVar.id == this.r4.u3.f()) {
            return true;
        }
        String str = (String) this.r4.e2.g;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode == -318452137) {
                return str.equals("premium") && w8dVar != null && w8dVar.premium;
            }
            if (hashCode == 270940796) {
                str.equals("disabled");
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void s(h8d h8dVar) {
        ufd ufdVar = this.w5;
        if (ufdVar == null) {
            return;
        }
        ufdVar.open_external_browser = h8dVar.open_external_browser;
        ufdVar.display_close_button = h8dVar.display_close_button;
        j5(ufdVar);
    }

    public final Runnable s0(long j, int i, gd7 gd7Var) {
        int i2;
        int i3;
        rd7 rd7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        long j2 = pth.y(j) ? -j : 0L;
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new q87(this, zArr, messagesStorage, j2, runnableArr, j, i2, gd7Var));
            return new r87(zArr, runnableArr, (byte) 0);
        }
        int i4 = pm.S1() ? 30 : 20;
        int i5 = i2;
        pc7 pc7Var = new pc7(this, generateClassGuid, i4, i5, j, gd7Var);
        getNotificationCenter().a(pc7Var, jq7.G);
        getNotificationCenter().a(pc7Var, jq7.H);
        if (i5 != 0) {
            rd7Var = this;
            i3 = generateClassGuid;
            rd7Var.k3(j, 0L, true, i4, i5, 0, true, 0, i3, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i3 = generateClassGuid;
            rd7Var = this;
            rd7Var.k3(j, 0L, true, i4, i5, 0, true, 0, i3, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new s87(rd7Var, i3, (byte) 0);
    }

    public final g6c s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3() {
        pm.r(this.v5);
        ufd ufdVar = this.w5;
        rc7 rc7Var = this.x5;
        if (ufdVar == null) {
            rc7Var.e(this.currentAccount, null, new y87(this, (byte) 0));
        }
        rc7Var.d(this.currentAccount, null);
        rc7Var.c(this.currentAccount, null, new nb7(this, (byte) 2));
    }

    public final void s4(r2c r2cVar, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(r2cVar.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                r2cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                xc4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                qce qceVar = new qce();
                qceVar.peer = r2cVar;
                qceVar.limit = 1;
                getConnectionsManager().sendRequest(qceVar, new r97((Object) this, (Object) r2cVar, j2, (byte) 12));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        qce qceVar2 = new qce();
        qceVar2.peer = r2cVar;
        qceVar2.limit = 1;
        getConnectionsManager().sendRequest(qceVar2, new r97((Object) this, (Object) r2cVar, j22, (byte) 12));
    }

    public final void t(int i, int i2, long j, String str, boolean z) {
        String str2 = j + "_" + i;
        HashMap hashMap = this.q5;
        if (hashMap.containsKey(str2)) {
            return;
        }
        ege egeVar = new ege();
        egeVar.reject = z;
        egeVar.peer = getMessagesController().n1(j);
        egeVar.msg_id = i;
        if (i2 > 0) {
            egeVar.schedule_date = i2;
            egeVar.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            egeVar.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(egeVar, new xu(this, j, i));
    }

    public final g6c t1(r2c r2cVar) {
        if (r2cVar == null) {
            return new i6c();
        }
        if (r2cVar instanceof a3c) {
            return new l6c();
        }
        if (r2cVar.access_hash == 0) {
            w8d b2 = b2(Long.valueOf(r2cVar.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                j6c j6cVar = new j6c();
                j6cVar.user_id = r2cVar.user_id;
                j6cVar.peer = n1(b2.fromMessageDialogId);
                j6cVar.msg_id = b2.fromMessageId;
                return j6cVar;
            }
        }
        h6c h6cVar = new h6c();
        h6cVar.user_id = r2cVar.user_id;
        h6cVar.access_hash = r2cVar.access_hash;
        return h6cVar;
    }

    public final boolean t2(long j, long j2, jlb jlbVar) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(is7.r(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (jlbVar != null) {
                if (lc2.T(jlbVar) && !jlbVar.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            return j2 != 0 ? t2(j, 0L, jlbVar) : !getNotificationsController().A(j, bool, false, false);
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            if (sharedPreferences.getInt("notifyuntil_" + is7.r(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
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
                        if (!((xc7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((xc7) arrayList.get(i)).p = true;
                    } else {
                        if (((xc7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((xc7) arrayList.get(i)).p = false;
                    }
                }
                if (z) {
                    return;
                }
                getNotificationCenter().k(jq7.P2, new Object[0]);
                return;
            }
        }
        z = false;
        if (z) {
        }
    }

    public final void t4(long j, HashMap hashMap, int i) {
        HashMap hashMap2;
        xj6 xj6Var;
        boolean z = i == 1;
        boolean z2 = i == 3;
        if (z) {
            hashMap2 = this.D1;
            xj6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            xj6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            xj6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        xj6 xj6Var2 = xj6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            vce vceVar = new vce();
            vceVar.message = str;
            getConnectionsManager().sendRequest(vceVar, new p45(this, hashMap3, str, xj6Var2, j, i));
        }
    }

    public final void t5(long j, boolean z, boolean z2, boolean z3) {
        u3e u3eVar = new u3e();
        u3eVar.channel = j1(j);
        u3eVar.enabled = z;
        u3eVar.tabs = z2;
        u3eVar.sidebar = z3;
        getConnectionsManager().sendRequest(u3eVar, new w77(this, (byte) 19), 64);
        getNotificationCenter().k(jq7.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final void u(long j) {
        jlb O0;
        w8d w8dVar = null;
        if (j > 0) {
            w8d b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            w8dVar = b2;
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
        if (w8dVar != null) {
            if (w8dVar.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        getNotificationCenter().k(jq7.i0, new Object[0]);
        c5e c5eVar = new c5e();
        if (w8dVar != null) {
            c5eVar.id = q1(w8dVar);
        } else {
            c5eVar.id = o1(O0);
        }
        getConnectionsManager().sendRequest(c5eVar, new gf1((byte) 2));
    }

    public final g6c u1(w8d w8dVar) {
        if (w8dVar == null) {
            return new i6c();
        }
        if (w8dVar.id == getUserConfig().e()) {
            return new l6c();
        }
        if (w8dVar.access_hash != 0 || w8dVar.fromMessageDialogId == 0 || w8dVar.fromMessageId == 0) {
            h6c h6cVar = new h6c();
            h6cVar.user_id = w8dVar.id;
            h6cVar.access_hash = w8dVar.access_hash;
            return h6cVar;
        }
        j6c j6cVar = new j6c();
        j6cVar.user_id = w8dVar.id;
        j6cVar.peer = n1(w8dVar.fromMessageDialogId);
        j6cVar.msg_id = w8dVar.fromMessageId;
        return j6cVar;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + is7.r(j, j2, false), true);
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
            if (pth.B(j)) {
                if (i3 != 0) {
                    eub c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                    hg7 messagesStorage = getMessagesStorage();
                    byte b = 0;
                    messagesStorage.a.b(new wd7(messagesStorage, j, i, i5, messagesStorage.K, i2, b));
                    getMessagesStorage().a.b(new b97(this, j, i3, z, i4, i2, b));
                    if (c1 != null && c1.ttl > 0) {
                        int max = Math.max(getConnectionsManager().getCurrentTime(), i3);
                        hg7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.a.b(new ee7(messagesStorage2, c1.id, (ArrayList) null, 0, i3, max));
                    }
                    long j3 = (j2 == 0 || !F2(j)) ? 0L : j2;
                    if (z4) {
                        Utilities.d.b(new c97(this, j2, j, j3, z2, i3, i));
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
            hg7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new wd7(messagesStorage3, j, i, i5, messagesStorage3.K, i2, (byte) 0));
            getMessagesStorage().a.b(new a97(this, j, i4, i, z, (byte) 0));
        }
    }

    public final void u4(ArrayList arrayList, long j) {
        int i = 0;
        int i2 = this.Z.get(j, 0);
        if (i2 != 0) {
            int size = arrayList.size();
            while (i < size) {
                if (((a9c) arrayList.get(i)).id <= i2) {
                    arrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    public final void u5(long j, boolean z) {
        y3e y3eVar = new y3e();
        y3eVar.channel = j1(j);
        y3eVar.enabled = z;
        getConnectionsManager().sendRequest(y3eVar, new w77(this, (byte) 14), 64);
    }

    public final m7g v(long j) {
        ArrayList<kpb> arrayList;
        nlb P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                kpb kpbVar = arrayList.get(i2);
                i2++;
                kpb kpbVar2 = kpbVar;
                long n = pth.n(kpbVar2.peer);
                jlb O0 = O0(Long.valueOf(-n));
                w8d b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new wc7(O0, kpbVar2, U0(n), b2));
                }
            }
        }
        m7g m7gVar = new m7g((byte) 10);
        ArrayList arrayList3 = (ArrayList) m7gVar.d;
        ArrayList arrayList4 = (ArrayList) m7gVar.e;
        ArrayList arrayList5 = (ArrayList) m7gVar.c;
        ArrayList arrayList6 = (ArrayList) m7gVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            wc7 wc7Var = (wc7) obj;
            int c = noh.c(wc7Var.b, wc7Var.a, wc7Var.d, wc7Var.c);
            if (c == 1) {
                arrayList6.add(wc7Var);
            } else if (c == 2) {
                arrayList5.add(wc7Var);
            } else if (c == 4) {
                arrayList4.add(wc7Var);
            } else if (c == 3) {
                arrayList3.add(wc7Var);
            }
        }
        n97 n97Var = this.A4;
        Collections.sort(arrayList6, n97Var);
        Collections.sort(arrayList5, n97Var);
        Collections.sort(arrayList3, n97Var);
        Collections.sort(arrayList4, n97Var);
        return m7gVar;
    }

    public final void v0(dod dodVar) {
        r2c b3cVar;
        int size = dodVar.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            krb krbVar = dodVar.dialogs.get(i2);
            if (krbVar instanceof asb) {
                asb asbVar = (asb) krbVar;
                long n = pth.n(krbVar.peer);
                if (asbVar.top_message != 0 && n != 0) {
                    int size2 = dodVar.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        a9c a9cVar = dodVar.messages.get(i3);
                        if (n == n57.E0(a9cVar) && krbVar.top_message == a9cVar.id) {
                            yrb yrbVar = new yrb();
                            yrbVar.peer = krbVar.peer;
                            yrbVar.top_message = krbVar.top_message;
                            yrbVar.folder_id = asbVar.folder.id;
                            yrbVar.flags |= 16;
                            dodVar.dialogs.add(yrbVar);
                            ylc ylcVar = krbVar.peer;
                            if (ylcVar instanceof qmc) {
                                b3cVar = new t2c();
                                b3cVar.channel_id = krbVar.peer.channel_id;
                                int size3 = dodVar.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    jlb jlbVar = dodVar.chats.get(i);
                                    if (jlbVar.id == b3cVar.channel_id) {
                                        b3cVar.access_hash = jlbVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (!(ylcVar instanceof smc)) {
                                b3cVar = new b3c();
                                b3cVar.user_id = krbVar.peer.user_id;
                                int size4 = dodVar.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    w8d w8dVar = dodVar.users.get(i);
                                    if (w8dVar.id == b3cVar.user_id) {
                                        b3cVar.access_hash = w8dVar.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                b3cVar = new x2c();
                                b3cVar.chat_id = krbVar.peer.chat_id;
                            }
                            q3(b3cVar, 0L);
                            return;
                        }
                    }
                    return;
                }
                dodVar.dialogs.remove(asbVar);
            }
        }
    }

    public final boolean v2(long j) {
        return j > 0 && tm6.z("dialog_bar_spam", j, this.c4, false);
    }

    public final void v3(long j, r2c r2cVar, long j2) {
        rd7 rd7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        krb krbVar = (krb) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (krbVar != null) {
            krbVar.unread_mark = true;
            if (krbVar.unread_count == 0) {
                rd7Var = this;
                j3 = j;
                rd7Var.t2(j3, 0L, null);
            } else {
                rd7Var = this;
                j3 = j;
            }
            rd7Var.getNotificationCenter().k(2, 256);
            rd7Var.getMessagesStorage().M1(j3, true);
            if (rd7Var.m0()) {
                rd7Var.m5(null);
                rd7Var.getNotificationCenter().k(jq7.r, new Object[0]);
            }
        } else {
            rd7Var = this;
            j3 = j;
        }
        if (pth.B(j3)) {
            return;
        }
        dde ddeVar = new dde();
        ddeVar.unread = true;
        if (r2cVar == null) {
            r2cVar = rd7Var.n1(j3);
        }
        if (r2cVar instanceof z2c) {
            return;
        }
        ezb ezbVar = new ezb();
        ezbVar.peer = r2cVar;
        ddeVar.peer = ezbVar;
        if (j2 == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(r2cVar.getObjectSize() + 12);
            } catch (Exception e) {
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(9);
                nativeByteBuffer.writeInt64(j3);
                r2cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                xc4.g(exc, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = rd7Var.getMessagesStorage().B(nativeByteBuffer);
                rd7Var.getConnectionsManager().sendRequest(ddeVar, new z77(rd7Var, j2, (byte) 5));
            }
            j2 = rd7Var.getMessagesStorage().B(nativeByteBuffer);
        }
        rd7Var.getConnectionsManager().sendRequest(ddeVar, new z77(rd7Var, j2, (byte) 5));
    }

    public final void v4(krb krbVar) {
        if (krbVar == null) {
            return;
        }
        long j = krbVar.id;
        if (this.I.remove(krbVar) && pth.x(krbVar)) {
            Utilities.d.b(new u77(this, j, (byte) 7));
        }
        this.y.remove(krbVar);
        this.K.remove(krbVar);
        this.L.remove(krbVar);
        this.J.remove(krbVar);
        this.M.remove(krbVar);
        this.P.remove(krbVar);
        this.N.remove(krbVar);
        this.O.remove(krbVar);
        this.H.remove(krbVar);
        int i = 0;
        while (true) {
            xc7[] xc7VarArr = this.Q;
            if (i >= xc7VarArr.length) {
                break;
            }
            xc7 xc7Var = xc7VarArr[i];
            if (xc7Var != null) {
                xc7Var.k.remove(krbVar);
                this.Q[i].l.remove(krbVar);
            }
            i++;
        }
        this.w4.remove(krbVar);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(krbVar.folder_id);
        if (arrayList != null) {
            arrayList.remove(krbVar);
        }
        w4(krbVar);
    }

    public final void v5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        v3e v3eVar = new v3e();
        v3eVar.channel = j1(j);
        v3eVar.enabled = z;
        v3eVar.apply_to_invites = z2;
        if (z3) {
            v3eVar.guard_bot = j2 != 0 ? s1(j2) : new i6c();
        }
        getConnectionsManager().sendRequest(v3eVar, new RequestDelegate() { // from class: pb7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    rd7 rd7Var = rd7.this;
                    rd7Var.d4((k8d) tLObject, false);
                    pm.i3(new cc7(rd7Var, z3, j, j2, (byte) 0), 100L);
                    if (runnable3 != null) {
                        runnable3.run();
                        return;
                    }
                    return;
                }
                if (bvbVar == null || "CHAT_NOT_MODIFIED".equals(bvbVar.text)) {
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

    public final boolean w0(xc7 xc7Var) {
        if (xc7Var == null) {
            return false;
        }
        if ((xc7Var.g & 64) == 0) {
            return this.u4.contains(Integer.valueOf(xc7Var.a));
        }
        return true;
    }

    public final boolean w2(krb krbVar) {
        if (krbVar != null) {
            if (!krbVar.unread_mark) {
                boolean z = krbVar instanceof zrb;
                long j = krbVar.id;
                if (z) {
                    pb6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    jlb O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
                    if (O0 != null && (O0.forum || (O0.monoforum && lc2.A(this.currentAccount, O0, 24)))) {
                        long j2 = O0.id;
                        t5f t5fVar = this.m4;
                        if (t5fVar.m(j2) != null) {
                            t5fVar.i(O0.id);
                            int[] iArr = t5f.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !O0.monoforum)) {
                            }
                        } else if (krbVar.unread_count > 0 || (krbVar.unread_mentions_count > 0 && !O0.monoforum)) {
                        }
                    } else if (krbVar.unread_count > 0 || (krbVar.unread_mentions_count > 0 && !lc2.p0(O0))) {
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
                n57 n57Var = (n57) arrayList2.get(i);
                if (n57Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (n57Var.j1() == ((Integer) arrayList.get(i2)).intValue()) {
                                n57Var.Z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void w4(krb krbVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = krbVar.id;
        xj6 xj6Var = this.x;
        if (j > 0) {
            w8d b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 == 0 || (arrayList2 = (ArrayList) xj6Var.f(j2)) == null) {
                    return;
                }
                arrayList2.remove(krbVar);
                return;
            }
            return;
        }
        jlb O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 == 0 || (arrayList = (ArrayList) xj6Var.f(j3)) == null) {
                return;
            }
            arrayList.remove(krbVar);
        }
    }

    public final void w5(long j, int i, boolean z, bo2 bo2Var) {
        age ageVar = new age();
        ageVar.peer = n1(j);
        ageVar.enabled = z;
        if (i > 0) {
            ageVar.request_msg_id = i;
            ageVar.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(ageVar, null, new pa7(this, bo2Var, (byte) 0), 64);
    }

    public final boolean x(krb krbVar) {
        if (krbVar == null) {
            return false;
        }
        if (pth.B(krbVar.id)) {
            return true;
        }
        boolean x = pth.x(krbVar);
        long j = krbVar.id;
        if (!x) {
            if (j > 0) {
                return !lc2.v0(this.currentAccount, b2(Long.valueOf(j)));
            }
            return true;
        }
        jlb O0 = O0(Long.valueOf(-j));
        if (lc2.X(this.currentAccount, O0)) {
            return false;
        }
        return (O0 == null || !O0.megagroup) ? lc2.N(O0) && lc2.w(5, O0) : !O0.gigagroup || lc2.N(O0);
    }

    public final jpd x0(jpd jpdVar) {
        if (R3() && jpdVar != null) {
            int i = 0;
            for (int i2 = 0; i2 < jpdVar.documents.size(); i2++) {
                try {
                    if (n57.k4(jpdVar.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(jpdVar.getObjectSize());
                        jpdVar.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        npd npdVar = new npd();
                        nativeByteBuffer.readInt32(true);
                        npdVar.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < npdVar.documents.size()) {
                            try {
                                if (n57.k4(npdVar.documents.get(i))) {
                                    npdVar.documents.remove(i);
                                    npdVar.packs.remove(i);
                                    i--;
                                    if (npdVar.documents.isEmpty()) {
                                        return null;
                                    }
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                jpdVar = npdVar;
                                e.printStackTrace();
                                return jpdVar;
                            }
                        }
                        return npdVar;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            return jpdVar;
        }
        return jpdVar;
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
        pm.h3(new u77(this, j, (byte) 8));
    }

    public final void x4(xc7 xc7Var) {
        this.L0.remove(xc7Var);
        this.O0.remove(xc7Var.a);
        Integer valueOf = Integer.valueOf(xc7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            P4();
        }
        if (hashSet.contains(0)) {
            m5(null);
        }
        getNotificationCenter().k(jq7.P2, new Object[0]);
    }

    public final void x5(long j, boolean z) {
        w4e w4eVar = new w4e();
        w4eVar.community = j1(j);
        w4eVar.collapsed = z;
        jlb O0 = O0(Long.valueOf(j));
        byte b = 2;
        byte b2 = 0;
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            f4(true, O0);
            m5(null);
            getNotificationCenter().k(jq7.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(jq7.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(w4eVar, new mc(b2), new ar0(b));
    }

    public final void y(long j, int i, long j2) {
        xj6 xj6Var;
        xj6 xj6Var2;
        if (i >= 0) {
            xj6[] xj6VarArr = this.e0;
            if (i >= xj6VarArr.length || (xj6Var = xj6VarArr[i]) == null || (xj6Var2 = (xj6) xj6Var.f(j)) == null) {
                return;
            }
            xj6Var2.l(j2);
            if (xj6Var2.m() == 0) {
                xj6Var.l(j);
            }
        }
    }

    public final ArrayList y0(ArrayList arrayList) {
        if (!R3()) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            jpd x0 = w1(this.currentAccount).x0((jpd) arrayList.get(i));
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

    public final jlb y1(long j) {
        jlb O0;
        jlb O02;
        jlb O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l == null || (O0 = O0(l)) == null) {
            return null;
        }
        return O0;
    }

    public final boolean y2(xc7 xc7Var) {
        if (xc7Var == null || (xc7Var.g & 64) != 0) {
            return false;
        }
        return this.u4.contains(Integer.valueOf(xc7Var.a));
    }

    public final void y3(long j, int i, long j2) {
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xe7(messagesStorage, i, -j, j2, (byte) 0));
        if (j == 0) {
            mde mdeVar = new mde();
            mdeVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(mdeVar, new w77(this, (byte) 18));
        } else {
            h3e h3eVar = new h3e();
            h3eVar.channel = j1(j);
            h3eVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(h3eVar, new gf1((byte) 2));
        }
    }

    public final void y4(int i) {
        long j = i | 2305843009213693952L;
        xj6 xj6Var = this.W;
        krb krbVar = (krb) xj6Var.f(j);
        if (krbVar == null) {
            return;
        }
        xj6Var.l(j);
        this.y.remove(krbVar);
        m5(null);
        getNotificationCenter().k(jq7.r, new Object[0]);
        getNotificationCenter().k(jq7.f0, Integer.valueOf(i));
    }

    public final void y5(Runnable runnable, long j) {
        jlb O0;
        w5e w5eVar = new w5e();
        w8d w8dVar = null;
        if (j > 0) {
            w8d b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            w8dVar = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (w8dVar != null) {
            w5eVar.id = q1(w8dVar);
        } else {
            w5eVar.id = o1(O0);
        }
        getNotificationCenter().k(jq7.i0, new Object[0]);
        getConnectionsManager().sendRequest(w5eVar, new df5(runnable, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j, oyb oybVar, qzb qzbVar, qzb qzbVar2, hbd hbdVar, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, c55 c55Var) {
        nyb nybVar;
        y8e y8eVar;
        if (oybVar != null) {
            nybVar = oybVar;
        } else if (qzbVar == null && qzbVar2 == null && hbdVar == null) {
            nybVar = new pyb();
        } else {
            qyb qybVar = new qyb();
            if (qzbVar != null) {
                qybVar.file = qzbVar;
            }
            if (qzbVar2 != null) {
                qybVar.video = qzbVar2;
                qybVar.video_start_ts = d;
                qybVar.flags |= 4;
            }
            if (hbdVar != null) {
                qybVar.video_emoji_markup = hbdVar;
            }
            nybVar = qybVar;
        }
        if (lc2.S(this.currentAccount, j)) {
            q2e q2eVar = new q2e();
            q2eVar.channel = j1(j);
            q2eVar.photo = nybVar;
            y8eVar = q2eVar;
        } else {
            y8e y8eVar2 = new y8e();
            y8eVar2.chat_id = j;
            y8eVar2.photo = nybVar;
            y8eVar = y8eVar2;
        }
        getConnectionsManager().sendRequest(y8eVar, new a87(this, oybVar, fileLocation, fileLocation2, str, j, c55Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final dt2 dt2Var) {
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
            /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z3;
                boolean z4;
                rce rceVar;
                SQLiteCursor queryFinalized;
                int i2;
                String str5 = str4;
                String str6 = str3;
                long j3 = j2;
                rd7 rd7Var = rd7.this;
                long j4 = j;
                boolean z6 = z;
                dt2 dt2Var2 = dt2Var;
                try {
                    if (j3 != 0) {
                        SQLiteDatabase sQLiteDatabase = rd7Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id FROM " + str5 + " WHERE state = 1 AND dialog_id = " + j4 + " AND topic_id = " + j3 + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = rd7Var.getMessagesStorage().b;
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
                                hg7 messagesStorage = rd7Var.getMessagesStorage();
                                messagesStorage.getClass();
                                messagesStorage.L(new xe7(messagesStorage, j4, j3, i2, (byte) 7));
                            }
                            if (z2) {
                                hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                                messagesStorage2.getClass();
                                messagesStorage2.L(new xe7(messagesStorage2, j4, j3, i2, (byte) 6));
                            }
                            pm.h3(new kb7(dt2Var2, i2, (byte) 0));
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
                    sce sceVar = new sce();
                    sceVar.peer = rd7Var.getMessagesController().n1(j4);
                    sceVar.limit = 1;
                    sceVar.add_offset = i3 - 1;
                    rceVar = sceVar;
                    rceVar = sceVar;
                    if (rd7Var.F2(j4) && j3 != 0) {
                        sceVar.saved_peer_id = rd7Var.n1(j3);
                        rceVar = sceVar;
                    }
                } else {
                    rce rceVar2 = new rce();
                    rceVar2.peer = rd7Var.getMessagesController().n1(j4);
                    rceVar2.limit = 1;
                    rceVar2.add_offset = i3 - 1;
                    rceVar = rceVar2;
                }
                rd7Var.getConnectionsManager().sendRequestTyped(rceVar, new mc((byte) 0), new zu4(dt2Var2, (byte) 19));
            }
        });
    }

    public final boolean z2(long j) {
        if (j >= 0) {
            return hif.w(b2(Long.valueOf(j)));
        }
        jlb O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.forum;
    }

    public final void z3(long j, long j2) {
        if (pth.B(j) || j == getUserConfig().e()) {
            return;
        }
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new xe7(messagesStorage, j2, j, 0, (byte) 1));
        lde ldeVar = new lde();
        ldeVar.peer = n1(j);
        if (j2 != 0) {
            ldeVar.top_msg_id = (int) j2;
            ldeVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(ldeVar, null);
    }

    public final void z4() {
        krb krbVar = this.v2;
        if (krbVar == null) {
            return;
        }
        long j = krbVar.id;
        if (j < 0) {
            jlb O0 = O0(Long.valueOf(-j));
            if (lc2.r0(O0) || O0.restricted) {
                v4(this.v2);
            }
        } else {
            v4(krbVar);
        }
        this.v2 = null;
        m5(null);
        getNotificationCenter().k(jq7.r, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z5(long j, xtb xtbVar, kxc kxcVar, j58 j58Var) {
        e4e e4eVar;
        boolean z = j == 0 || j == getUserConfig().e();
        if (z) {
            this.D4++;
            this.E4++;
        }
        xtb q0 = ((xtbVar instanceof cub) && qm8.B(kxcVar)) ? q0(kxcVar) : xtbVar;
        if (z) {
            izd izdVar = new izd();
            izdVar.emoji_status = xtbVar;
            w8d f = getUserConfig().f();
            e4eVar = izdVar;
            if (f != null) {
                f.emoji_status = q0;
                getNotificationCenter().k(jq7.v5, f);
                e4eVar = izdVar;
            }
        } else {
            e4e e4eVar2 = new e4e();
            long j2 = -j;
            e4eVar2.channel = j1(j2);
            e4eVar2.emoji_status = xtbVar;
            jlb O0 = O0(Long.valueOf(j2));
            e4eVar = e4eVar2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = q0;
                f4(true, O0);
                e4eVar = e4eVar2;
            }
        }
        getMessagesController().C5(j, q0);
        getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
        getConnectionsManager().sendRequest(e4eVar, new oj1((Object) this, z, (Object) j58Var, (byte) 9));
    }
}
