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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kq7 extends ii0 implements a38 {
    public static final int A5 = 1050111;
    public static final int B5 = 31;
    public static volatile kq7[] C5 = new kq7[4];
    public static final Object[] D5 = new Object[4];
    public static volatile long y5;
    public static volatile long z5;
    public final fv6 A0;
    public final fv6 A1;
    public String A2;
    public Set A3;
    public final um7 A4;
    public boolean B0;
    public final HashMap B1;
    public String B2;
    public Set B3;
    public final cm6 B4;
    public final LongSparseIntArray C0;
    public final fv6 C1;
    public boolean C2;
    public x6c C3;
    public f91 C4;
    public int D0;
    public final HashMap D1;
    public int D2;
    public ArrayList D3;
    public int D4;
    public boolean E0;
    public final fv6 E1;
    public int E2;
    public HashSet E3;
    public int E4;
    public final fv6 F0;
    public final HashMap F1;
    public final w07 F2;
    public String F3;
    public final sl7 F4;
    public final fv6 G0;
    public final fv6 G1;
    public final sl7 G2;
    public HashMap G3;
    public final sl7 G4;
    public final ArrayList H;
    public int H0;
    public final fv6 H1;
    public long H2;
    public HashMap H3;
    public final fv6 H4;
    public final ArrayList I;
    public long I0;
    public final fv6 I1;
    public int I2;
    public boolean I3;
    public final fv6 I4;
    public final ArrayList J;
    public final SparseIntArray J0;
    public final fv6 J1;
    public byte J2;
    public boolean J3;
    public long J4;
    public final ArrayList K;
    public final SparseIntArray K0;
    public final fv6 K1;
    public boolean K2;
    public bq7 K3;
    public final Set K4;
    public final ArrayList L;
    public ArrayList L0;
    public final fv6 L1;
    public String L2;
    public bq7 L3;
    public final boolean L4;
    public final ArrayList M;
    public ArrayList M0;
    public final fv6 M1;
    public final fv6 M2;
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
    public final fv6 O1;
    public String O2;
    public int O3;
    public ArrayList O4;
    public final ArrayList P;
    public boolean P0;
    public final ArrayList P1;
    public jrd P2;
    public Set P3;
    public final LongSparseIntArray P4;
    public final qp7[] Q;
    public boolean Q0;
    public final HashMap Q1;
    public yfe Q2;
    public Set Q3;
    public final LongSparseIntArray Q4;
    public int R;
    public final ArrayList R0;
    public boolean R1;
    public final hp7 R2;
    public long R3;
    public final LongSparseIntArray R4;
    public boolean S;
    public final fv6 S0;
    public int S1;
    public String S2;
    public Set S3;
    public final fv6 S4;
    public final SparseArray T;
    public final LongSparseLongArray T0;
    public fv6 T1;
    public int T2;
    public long T3;
    public final HashSet T4;
    public final ConcurrentHashMap U;
    public final LongSparseIntArray U0;
    public fv6 U1;
    public final byte U2;
    public Long U3;
    public boolean U4;
    public final ConcurrentHashMap V;
    public final fv6 V0;
    public xn7 V1;
    public int V2;
    public boolean V3;
    public a3c V4;
    public final fv6 W;
    public final fv6 W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public HashMap W4;
    public final fv6 X;
    public final fv6 X0;
    public final SparseIntArray X1;
    public int X2;
    public String X3;
    public HashSet X4;
    public final fv6 Y;
    public final fv6 Y0;
    public final SparseBooleanArray Y1;
    public int Y2;
    public HashSet Y3;
    public fv6 Y4;
    public final LongSparseIntArray Z;
    public final fv6 Z0;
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
    public final fv6 b5;
    public final ConcurrentHashMap c;
    public fv6 c0;
    public final ArrayList c1;
    public boolean c2;
    public final int c3;
    public final SharedPreferences c4;
    public final HashSet c5;
    public final ConcurrentHashMap d;
    public fv6 d0;
    public long d1;
    public boolean d2;
    public final int d3;
    public final SharedPreferences d4;
    public final sl7 d5;
    public final ConcurrentHashMap e;
    public final fv6[] e0;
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
    public TLRPC.messages_AvailableEffects f5;
    public final LongSparseIntArray g0;
    public final fv6 g1;
    public boolean g2;
    public int g3;
    public int g4;
    public final jp7 g5;
    public final HashMap h;
    public int h0;
    public final fv6 h1;
    public boolean h2;
    public int h3;
    public wy2 h4;
    public boolean h5;
    public final SparseArray i0;
    public final fv6 i1;
    public long i2;
    public final int i3;
    public long i4;
    public ArrayList i5;
    public npb j0;
    public final fv6 j1;
    public boolean j2;
    public final int j3;
    public long j4;
    public long j5;
    public iba k0;
    public VoIPDebugToSend k1;
    public TLRPC.TL_messages_peerDialogs k2;
    public int k3;
    public sl7 k4;
    public ahc k5;
    public ede l0;
    public final fv6 l1;
    public TLRPC.messages_Dialogs l2;
    public int l3;
    public final ConcurrentHashMap l4;
    public boolean l5;
    public boolean m0;
    public final HashSet m1;
    public final SparseIntArray m2;
    public int m3;
    public final u2e m4;
    public final HashSet m5;
    public final ArrayList n;
    public vj1 n0;
    public final LongSparseLongArray n1;
    public ArrayList n2;
    public String n3;
    public final t81 n4;
    public final HashSet n5;
    public boolean o0;
    public final ConcurrentHashMap o1;
    public TLRPC.WebPage o2;
    public int o3;
    public final l9e o4;
    public final sl7 o5;
    public final fv6 p0;
    public final int p1;
    public int p2;
    public int p3;
    public vd p4;
    public final LongSparseArray p5;
    public final ArrayList q0;
    public final HashSet q1;
    public boolean q2;
    public boolean q3;
    public qc q4;
    public final HashMap q5;
    public final fv6 r;
    public final ArrayList r0;
    public final HashSet r1;
    public int r2;
    public boolean r3;
    public final ft r4;
    public eq7 r5;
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
    public TLRPC.EmojiGameInfo u5;
    public final LongSparseIntArray v0;
    public final fv6 v1;
    public TLRPC.Dialog v2;
    public String v3;
    public final HashMap v4;
    public final sl7 v5;
    public final SparseArray w;
    public final fv6 w0;
    public final LongSparseIntArray w1;
    public boolean w2;
    public String w3;
    public final ArrayList w4;
    public TL_account.TL_webBrowserSettings w5;
    public final fv6 x;
    public final LongSparseIntArray x0;
    public final SparseIntArray x1;
    public long x2;
    public int x3;
    public qp7 x4;
    public final kp7 x5;
    public final ArrayList y;
    public final fv6 y0;
    public final fv6 y1;
    public int y2;
    public String y3;
    public final um7 y4;
    public final fv6 z0;
    public final fv6 z1;
    public String z2;
    public String z3;
    public final um7 z4;

    static {
        for (int i = 0; i < 4; i++) {
            D5[i] = new Object();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kq7(int i) {
        super(i);
        SharedPreferences l;
        int[] a;
        byte b = 2;
        this.b = new ConcurrentHashMap(100, 1.0f, 2);
        this.c = new ConcurrentHashMap(10, 1.0f, 2);
        byte b2 = 3;
        this.d = new ConcurrentHashMap(100, 1.0f, 3);
        this.e = new ConcurrentHashMap(100, 1.0f, 2);
        this.f = new ConcurrentHashMap(3, 1.0f, 2);
        this.h = new HashMap();
        this.n = new ArrayList();
        this.r = new fv6();
        this.s = new ArrayList();
        this.w = new SparseArray();
        this.x = new fv6();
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
        this.Q = new qp7[2];
        this.R = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.T = new SparseArray();
        this.U = new ConcurrentHashMap(100, 1.0f, 2);
        this.V = new ConcurrentHashMap(100, 1.0f, 2);
        this.W = new fv6();
        this.X = new fv6();
        this.Y = new fv6();
        this.Z = new LongSparseIntArray();
        this.a0 = new SparseArray();
        this.b0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.c0 = new fv6();
        this.d0 = new fv6();
        this.e0 = new fv6[12];
        this.f0 = new ConcurrentHashMap(20, 1.0f, 2);
        this.g0 = new LongSparseIntArray();
        this.i0 = new SparseArray();
        this.p0 = new fv6();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new LongSparseIntArray();
        this.w0 = new fv6();
        this.x0 = new LongSparseIntArray();
        this.y0 = new fv6();
        this.z0 = new fv6();
        this.A0 = new fv6();
        Object[] objArr = 0;
        this.B0 = false;
        this.C0 = new LongSparseIntArray();
        this.D0 = -1;
        this.F0 = new fv6();
        this.G0 = new fv6();
        this.J0 = new SparseIntArray();
        this.K0 = new SparseIntArray();
        this.L0 = new ArrayList();
        this.M0 = null;
        this.N0 = new ArrayList();
        this.O0 = new SparseArray();
        this.R0 = new ArrayList();
        this.S0 = new fv6();
        this.T0 = new LongSparseLongArray();
        this.U0 = new LongSparseIntArray();
        this.V0 = new fv6();
        this.W0 = new fv6();
        this.X0 = new fv6();
        this.Y0 = new fv6();
        this.Z0 = new fv6();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.g1 = new fv6();
        this.h1 = new fv6();
        this.i1 = new fv6();
        this.j1 = new fv6();
        this.l1 = new fv6();
        this.m1 = new HashSet();
        this.n1 = new LongSparseLongArray();
        this.o1 = new ConcurrentHashMap();
        this.p1 = ConnectionsManager.generateClassGuid();
        this.q1 = new HashSet();
        this.r1 = new HashSet();
        this.s1 = new HashSet();
        this.t1 = new HashSet();
        this.u1 = new LongSparseLongArray();
        this.v1 = new fv6();
        this.w1 = new LongSparseIntArray();
        this.x1 = new SparseIntArray();
        this.y1 = new fv6();
        this.z1 = new fv6();
        this.A1 = new fv6();
        this.B1 = new HashMap();
        this.C1 = new fv6();
        this.D1 = new HashMap();
        this.E1 = new fv6();
        this.F1 = new HashMap();
        this.G1 = new fv6();
        this.H1 = new fv6();
        this.I1 = new fv6();
        this.J1 = new fv6();
        this.K1 = new fv6();
        this.L1 = new fv6();
        this.M1 = new fv6();
        this.N1 = new ArrayList();
        this.O1 = new fv6();
        this.P1 = new ArrayList();
        this.Q1 = new HashMap();
        this.X1 = new SparseIntArray();
        this.Y1 = new SparseBooleanArray();
        this.Z1 = new SparseBooleanArray();
        this.a2 = new SparseBooleanArray();
        byte b3 = 1;
        this.e2 = true;
        this.m2 = new SparseIntArray();
        this.n2 = new ArrayList();
        this.F2 = new w07(b);
        this.G2 = new sl7(this, (byte) 12);
        this.M2 = new fv6();
        this.N2 = new HashMap();
        this.R2 = new hp7(this);
        this.U2 = (byte) 100;
        this.t3 = true;
        this.D3 = new ArrayList();
        this.G3 = new HashMap();
        this.H3 = new HashMap();
        this.S3 = new HashSet();
        this.l4 = new ConcurrentHashMap();
        this.r4 = new ft(this.currentAccount);
        this.t4 = new SparseArray();
        HashSet hashSet = new HashSet();
        this.u4 = hashSet;
        this.v4 = new HashMap();
        this.w4 = new ArrayList();
        this.y4 = new um7(this, 0 == true ? 1 : 0);
        this.z4 = new um7(this, b3);
        this.A4 = new um7(this, b);
        this.B4 = new cm6(this, (byte) 19);
        this.F4 = new sl7(this, (byte) 15);
        this.G4 = new sl7(this, (byte) 22);
        this.H4 = new fv6();
        this.I4 = new fv6();
        this.K4 = DesugarCollections.synchronizedSet(new HashSet());
        this.L4 = true;
        this.M4 = (byte) 2;
        this.N4 = (byte) 3;
        this.O4 = new ArrayList();
        this.P4 = new LongSparseIntArray();
        this.Q4 = new LongSparseIntArray();
        this.R4 = new LongSparseIntArray();
        this.S4 = new fv6();
        this.T4 = new HashSet();
        this.b5 = new fv6();
        this.c5 = new HashSet();
        this.d5 = new sl7(this, (byte) 25);
        this.g5 = new jp7(this);
        this.m5 = new HashSet();
        this.n5 = new HashSet();
        this.o5 = new sl7(this, (byte) 27);
        this.p5 = new LongSparseArray();
        this.q5 = new HashMap();
        this.v5 = new sl7(this, (byte) 7);
        this.x5 = new kp7(this);
        nz5.z();
        getMessagesStorage();
        getLocationController();
        byte b4 = 8;
        an.h3(new sl7(this, b4));
        h();
        if (this.currentAccount == 0) {
            this.c4 = a.b.getSharedPreferences("Notifications", 0);
            l = a.b.getSharedPreferences("mainconfig", 0);
            this.d4 = l;
            this.e4 = a.b.getSharedPreferences("emoji", 0);
        } else {
            this.c4 = xr1.l(new StringBuilder("Notifications"), this.currentAccount, a.b, 0);
            l = xr1.l(new StringBuilder("mainconfig"), this.currentAccount, a.b, 0);
            this.d4 = l;
            this.e4 = xr1.l(new StringBuilder("emoji"), this.currentAccount, a.b, 0);
        }
        System.currentTimeMillis();
        this.I3 = l.getBoolean("remoteConfigLoaded", false);
        this.J3 = l.getBoolean("fpnvAllowed", false);
        this.E2 = l.getInt("secretWebpage2", 2);
        this.T2 = l.getInt("maxGroupCount", e38.d3);
        this.V2 = l.getInt("maxMegagroupCount", 10000);
        this.d3 = l.getInt("maxRecentGifsCount", e38.d3);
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
        byte b5 = 11;
        this.Y3 = (HashSet) Collection.-EL.stream(this.d4.getStringSet("whitelistedBots", new HashSet())).map(new k20(b5)).collect(Collectors.toCollection(new vo1((byte) 1)));
        String string2 = this.d4.getString("starsGroupcallMessageLimits", null);
        if (string2 == null || string2.length() == 0) {
            a = gs5.a();
        } else {
            try {
                a = DesugarArrays.stream(string2.split(",")).mapToInt(new ho(b4)).toArray();
            } catch (Exception e) {
                mk4.g(e, true);
                a = gs5.a();
            }
        }
        this.Z3 = a;
        this.X3 = this.d4.getString("storiesPosting", "enabled");
        this.K3 = bq7.b(0, this.d4.getString("peerColors", ""));
        this.L3 = bq7.b(1, this.d4.getString("profilePeerColors", ""));
        SharedPreferences sharedPreferences = this.d4;
        boolean z = a41.a;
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
        this.a4 = DesugarArrays.stream(this.d4.getString("tonStakediceStakeSuggestedAmounts", "100000000,1000000000,2000000000,5000000000,10000000000,20000000000").split(",")).mapToLong(new zi(b3)).toArray();
        this.b4 = (int[][]) DesugarArrays.stream(this.d4.getString("stargiftsCraftAttributesPermilles", "90,,80,200,,70,190,460,,60,180,450,1000").split(",,")).map(new k20((byte) 12)).toArray(new nl7((byte) 0));
        ft ftVar = this.r4;
        SharedPreferences sharedPreferences2 = this.d4;
        ftVar.getClass();
        String[] strArr = ft.X3;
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
        Iterator it = ftVar.a.a.values().iterator();
        while (it.hasNext()) {
            ((pw2) it.next()).d(sharedPreferences2);
        }
        this.r4.S0.a(new sl7(this, objArr == true ? 1 : 0));
        this.r4.K1.a(new sl7(this, b3));
        sl7 sl7Var = new sl7(this, b5);
        this.r4.P3.a(sl7Var);
        this.r4.Q3.a(sl7Var);
        this.r4.R3.a(new w07(b2));
        this.r4.J0.a(new sl7(this, (byte) 13));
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
        an.h3(new sl7(this, (byte) 9));
        a41.h = this.d4.getString("googleAuthClientId", a41.h);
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
            this.G3.put("🎯", new up7(62, 6));
        } else {
            try {
                byte[] decode = Base64.decode(string5, 0);
                if (decode != null) {
                    SerializedData serializedData = new SerializedData(decode);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i6 = 0; i6 < readInt32; i6++) {
                        this.G3.put(serializedData.readString(true), new up7(serializedData.readInt32(true), serializedData.readInt32(true)));
                    }
                    serializedData.cleanup();
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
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
                        vp7 vp7Var = new vp7();
                        vp7Var.a = readInt64;
                        vp7Var.b = readInt642;
                        vp7Var.c = readByteArray;
                        hashMap.put(readString, vp7Var);
                    }
                    serializedData2.cleanup();
                }
            } catch (Exception e3) {
                mk4.g(e3, true);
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
                mk4.g(e4, true);
            }
        }
        an.i3(new sl7(this, (byte) 15), 2000L);
        an.i3(new sl7(this, (byte) 7), 2000L);
        an.i3(new sl7(this, (byte) 16), 400L);
        u2e u2eVar = new u2e(i);
        u2eVar.a = new fv6();
        u2eVar.b = new fv6();
        u2eVar.c = new LongSparseIntArray();
        u2eVar.d = new LongSparseIntArray();
        u2eVar.e = new fv6();
        u2eVar.f = new fv6();
        u2eVar.h = new LongSparseLongArray();
        u2eVar.n = new LongSparseIntArray();
        new LongSparseIntArray();
        u2eVar.r = new LongSparseIntArray();
        u2eVar.s = new fv6();
        this.m4 = u2eVar;
        this.n4 = new t81(i);
        this.o4 = new l9e(this);
        Utilities.e.b(new sl7(this, (byte) 17));
    }

    public static ArrayList A0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                x9c x9cVar = updates.update;
                updates.update = null;
                arrayList.add((x9c) cls.cast(x9cVar));
            }
            if (updates.updates != null) {
                int i = 0;
                while (i < updates.updates.size()) {
                    if (cls.isInstance(updates.updates.get(i))) {
                        arrayList.add((x9c) cls.cast(updates.updates.remove(i)));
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

    public static boolean J2(TLRPC.User user) {
        return (user == null || !user.premium || O2(user)) ? false : true;
    }

    public static int J3(ArrayList arrayList) {
        TLRPC.Message message;
        int i;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; arrayList != null && i3 < arrayList.size(); i3++) {
            vh7 vh7Var = (vh7) arrayList.get(i3);
            if (vh7Var != null && (message = vh7Var.k) != null && (i = message.date) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    public static boolean O2(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        if (user.support) {
            return true;
        }
        long j = user.id;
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

    public static boolean U2(TLRPC.UserFull userFull) {
        if (userFull != null) {
            return userFull.noforwards_peer_enabled || userFull.noforwards_my_enabled;
        }
        return false;
    }

    public static long W1(x9c x9cVar) {
        if (x9cVar instanceof bdc) {
            return ((bdc) x9cVar).message.peer_id.channel_id;
        }
        if (x9cVar instanceof sbc) {
            return ((sbc) x9cVar).message.peer_id.channel_id;
        }
        if (x9cVar instanceof fec) {
            return ((fec) x9cVar).channel_id;
        }
        if (x9cVar instanceof mac) {
            return ((mac) x9cVar).channel_id;
        }
        if (x9cVar instanceof lac) {
            return ((lac) x9cVar).channel_id;
        }
        if (x9cVar instanceof pac) {
            return ((pac) x9cVar).channel_id;
        }
        if (x9cVar instanceof oac) {
            return ((oac) x9cVar).channel_id;
        }
        if (x9cVar instanceof kac) {
            return ((kac) x9cVar).channel_id;
        }
        if (x9cVar instanceof jac) {
            return ((jac) x9cVar).channel_id;
        }
        if (x9cVar instanceof sac) {
            return ((sac) x9cVar).channel_id;
        }
        if (x9cVar instanceof ebc) {
            return ((ebc) x9cVar).channel_id;
        }
        if (x9cVar instanceof ibc) {
            return ((ibc) x9cVar).peer.channel_id;
        }
        if (x9cVar instanceof eec) {
            return ((eec) x9cVar).channel_id;
        }
        if (x9cVar instanceof vdc) {
            return ((vdc) x9cVar).peer.channel_id;
        }
        if (x9cVar instanceof wdc) {
            return ((wdc) x9cVar).peer.channel_id;
        }
        if (x9cVar instanceof cec) {
            return ((cec) x9cVar).channel_id;
        }
        if (x9cVar instanceof dec) {
            return ((dec) x9cVar).channel_id;
        }
        if (x9cVar instanceof qac) {
            return ((qac) x9cVar).channel_id;
        }
        if (x9cVar instanceof tdc) {
            return ((tdc) x9cVar).channel_id;
        }
        if (x9cVar instanceof rac) {
            return ((rac) x9cVar).channel_id;
        }
        if (!a41.a) {
            return 0L;
        }
        mk4.d("trying to get unknown update channel_id for " + x9cVar);
        return 0L;
    }

    public static int X1(x9c x9cVar) {
        if (x9cVar instanceof hbc) {
            return ((hbc) x9cVar).pts;
        }
        if (x9cVar instanceof ibc) {
            return ((ibc) x9cVar).pts;
        }
        if (x9cVar instanceof bdc) {
            return ((bdc) x9cVar).pts;
        }
        if (x9cVar instanceof kec) {
            return ((kec) x9cVar).pts;
        }
        if (x9cVar instanceof edc) {
            return ((edc) x9cVar).pts;
        }
        if (x9cVar instanceof vbc) {
            return ((vbc) x9cVar).pts;
        }
        if (x9cVar instanceof agc) {
            return ((agc) x9cVar).pts;
        }
        if (x9cVar instanceof jec) {
            return ((jec) x9cVar).pts;
        }
        if (x9cVar instanceof sac) {
            return ((sac) x9cVar).pts;
        }
        if (x9cVar instanceof ebc) {
            return ((ebc) x9cVar).pts;
        }
        if (x9cVar instanceof sbc) {
            return ((sbc) x9cVar).pts;
        }
        if (x9cVar instanceof lec) {
            return ((lec) x9cVar).pts;
        }
        if (x9cVar instanceof pac) {
            return ((pac) x9cVar).pts;
        }
        if (x9cVar instanceof ccc) {
            return ((ccc) x9cVar).pts;
        }
        if (x9cVar instanceof tdc) {
            return ((tdc) x9cVar).pts;
        }
        if (x9cVar instanceof xdc) {
            return ((xdc) x9cVar).pts;
        }
        if (x9cVar instanceof wcc) {
            return ((wcc) x9cVar).pts;
        }
        return 0;
    }

    public static int Y1(x9c x9cVar) {
        if (x9cVar instanceof hbc) {
            return ((hbc) x9cVar).pts_count;
        }
        if (x9cVar instanceof ibc) {
            return ((ibc) x9cVar).pts_count;
        }
        if (x9cVar instanceof bdc) {
            return ((bdc) x9cVar).pts_count;
        }
        if (x9cVar instanceof kec) {
            return ((kec) x9cVar).pts_count;
        }
        if (x9cVar instanceof edc) {
            return ((edc) x9cVar).pts_count;
        }
        if (x9cVar instanceof vbc) {
            return ((vbc) x9cVar).pts_count;
        }
        if (x9cVar instanceof agc) {
            return ((agc) x9cVar).pts_count;
        }
        if (x9cVar instanceof jec) {
            return ((jec) x9cVar).pts_count;
        }
        if (x9cVar instanceof sac) {
            return ((sac) x9cVar).pts_count;
        }
        if (x9cVar instanceof ebc) {
            return ((ebc) x9cVar).pts_count;
        }
        if (x9cVar instanceof sbc) {
            return ((sbc) x9cVar).pts_count;
        }
        if (x9cVar instanceof lec) {
            return ((lec) x9cVar).pts_count;
        }
        if (x9cVar instanceof ccc) {
            return ((ccc) x9cVar).pts_count;
        }
        if (x9cVar instanceof tdc) {
            return ((tdc) x9cVar).pts_count;
        }
        if (x9cVar instanceof xdc) {
            return ((xdc) x9cVar).pts_count;
        }
        if (x9cVar instanceof wcc) {
            return ((wcc) x9cVar).pts_count;
        }
        return 0;
    }

    public static int Z1(x9c x9cVar) {
        if ((x9cVar instanceof edc) || (x9cVar instanceof lec) || (x9cVar instanceof jec) || (x9cVar instanceof kec) || (x9cVar instanceof hbc) || (x9cVar instanceof agc) || (x9cVar instanceof vbc) || (x9cVar instanceof ccc) || (x9cVar instanceof xdc) || (x9cVar instanceof wcc)) {
            return 0;
        }
        if (x9cVar instanceof cdc) {
            return 1;
        }
        if ((x9cVar instanceof bdc) || (x9cVar instanceof ebc) || (x9cVar instanceof sbc) || (x9cVar instanceof sac) || (x9cVar instanceof tdc)) {
            return 2;
        }
        if (x9cVar instanceof ibc) {
            return ((ibc) x9cVar).peer instanceof TLRPC.TL_peerChannel ? 2 : 0;
        }
        return 3;
    }

    public static /* synthetic */ String Z2(int[] iArr) {
        return (String) DesugarArrays.stream(iArr).mapToObj(new nl7((byte) 1)).collect(Collectors.joining(","));
    }

    public static String d2(TLRPC.User user) {
        String str = user.first_name;
        if (str != null && str.length() > 0) {
            return an.E2(user.first_name);
        }
        String str2 = user.last_name;
        return (str2 == null || str2.length() <= 0) ? "" : an.E2(user.last_name);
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

    public static TLRPC.TL_wallPaperSettings h2(jrd jrdVar) {
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        tL_wallPaperSettings.blur = jrdVar.i;
        tL_wallPaperSettings.motion = jrdVar.j;
        int i = jrdVar.d;
        if (i != 0) {
            tL_wallPaperSettings.background_color = i & 16777215;
            int i2 = tL_wallPaperSettings.flags;
            tL_wallPaperSettings.intensity = (int) (jrdVar.k * 100.0f);
            tL_wallPaperSettings.flags = i2 | 9;
        } else {
            float f = jrdVar.k;
            if (f > 0.0f) {
                tL_wallPaperSettings.intensity = (int) (f * 100.0f);
                tL_wallPaperSettings.flags |= 8;
            }
        }
        int i3 = jrdVar.e;
        if (i3 != 0) {
            tL_wallPaperSettings.second_background_color = i3 & 16777215;
            tL_wallPaperSettings.rotation = an.u1(jrdVar.h, true);
            tL_wallPaperSettings.flags |= 16;
        }
        int i4 = jrdVar.f;
        if (i4 != 0) {
            tL_wallPaperSettings.third_background_color = i4 & 16777215;
            tL_wallPaperSettings.flags |= 32;
        }
        int i5 = jrdVar.g;
        if (i5 != 0) {
            tL_wallPaperSettings.fourth_background_color = i5 & 16777215;
            tL_wallPaperSettings.flags |= 64;
        }
        return tL_wallPaperSettings;
    }

    public static boolean i2(String str, ArrayList arrayList) {
        String lowerCase = str.toLowerCase();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String lowerCase2 = ((TL_account.WebDomainException) arrayList.get(i)).domain.toLowerCase();
            if (TextUtils.equals(lowerCase2, lowerCase)) {
                return true;
            }
            if (lowerCase.endsWith("." + lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static TLRPC.InputChannel k1(TLRPC.Chat chat) {
        if (!yg2.T(chat)) {
            return new TLRPC.TL_inputChannelEmpty();
        }
        if (chat.access_hash != 0 || chat.fromMessageDialogId == 0 || chat.fromMessageId == 0) {
            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
            tL_inputChannel.channel_id = chat.id;
            tL_inputChannel.access_hash = chat.access_hash;
            return tL_inputChannel;
        }
        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
        tL_inputChannelFromMessage.channel_id = chat.id;
        tL_inputChannelFromMessage.peer = w1(mfe.w0).n1(chat.fromMessageDialogId);
        tL_inputChannelFromMessage.msg_id = chat.fromMessageId;
        return tL_inputChannelFromMessage;
    }

    public static void l0(ArrayList arrayList, TL_account.WebDomainException webDomainException) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (TL_account.WebDomainException.equalsByDomain((TL_account.WebDomainException) arrayList.get(i), webDomainException)) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    public static n4c l1(int i) {
        n4c n4cVar = new n4c();
        n4cVar.id = i;
        return n4cVar;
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
        String M0 = qo6.M0(2131751377, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        HashMap hashMap = new HashMap();
        int i = ord.F5;
        hashMap.put("info1", Integer.valueOf(eVar.getThemedColor(i)));
        hashMap.put("info2", Integer.valueOf(eVar.getThemedColor(i)));
        alertDialog$Builder.l(R.raw.not_available, 52, eVar.getThemedColor(i), hashMap);
        dfVar.a0 = true;
        alertDialog$Builder.j(qo6.M0(2131751964, null), null);
        dfVar.X = str;
        eVar.showDialog(dfVar);
    }

    public static TLRPC.InputPeer o1(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return r1((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return p1((TLRPC.Chat) tLObject);
        }
        return null;
    }

    public static TLRPC.InputPeer p1(TLRPC.Chat chat) {
        if (!yg2.T(chat)) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = chat.id;
            return tL_inputPeerChat;
        }
        if (chat == null || chat.access_hash != 0 || chat.fromMessageDialogId == 0 || chat.fromMessageId == 0) {
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = chat.id;
            tL_inputPeerChannel.access_hash = chat.access_hash;
            return tL_inputPeerChannel;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.channel_id = chat.id;
        tL_inputPeerChannelFromMessage.peer = w1(mfe.w0).n1(chat.fromMessageDialogId);
        tL_inputPeerChannelFromMessage.msg_id = chat.fromMessageId;
        return tL_inputPeerChannelFromMessage;
    }

    public static TLRPC.TL_emojiStatusCollectible q0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = new TLRPC.TL_emojiStatusCollectible();
        tL_emojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        tL_emojiStatusCollectible.title = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        if (stargiftattributemodel != null) {
            tL_emojiStatusCollectible.document_id = stargiftattributemodel.document.id;
        }
        if (stargiftattributepattern != null) {
            tL_emojiStatusCollectible.pattern_document_id = stargiftattributepattern.document.id;
        }
        if (stargiftattributebackdrop != null) {
            tL_emojiStatusCollectible.center_color = stargiftattributebackdrop.center_color;
            tL_emojiStatusCollectible.edge_color = stargiftattributebackdrop.edge_color;
            tL_emojiStatusCollectible.text_color = stargiftattributebackdrop.text_color;
            tL_emojiStatusCollectible.pattern_color = stargiftattributebackdrop.pattern_color;
        }
        return tL_emojiStatusCollectible;
    }

    public static TLRPC.InputPeer r1(TLRPC.User user) {
        if (user == null || user.access_hash != 0 || user.fromMessageDialogId == 0 || user.fromMessageId == 0) {
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = user.id;
            tL_inputPeerUser.access_hash = user.access_hash;
            return tL_inputPeerUser;
        }
        TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
        tL_inputPeerUserFromMessage.user_id = user.id;
        tL_inputPeerUserFromMessage.peer = w1(mfe.w0).n1(user.fromMessageDialogId);
        tL_inputPeerUserFromMessage.msg_id = user.fromMessageId;
        return tL_inputPeerUserFromMessage;
    }

    public static boolean t0(TLRPC.MessageMedia messageMedia, TLRPC.MessageMedia messageMedia2) {
        return messageMedia instanceof TLRPC.TL_messageMediaDocument ? (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && messageMedia.document.id == messageMedia2.document.id : (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo.id == messageMedia2.photo.id;
    }

    public static void u0(long j, TLObject tLObject, ArrayList arrayList) {
        int i = 0;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (user.access_hash == 0 && user.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                    if (dm3.n(message.from_id) == user.id) {
                        user.fromMessageDialogId = j;
                        user.fromMessageId = message.id;
                        return;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            if (chat.access_hash == 0 && chat.fromMessageDialogId == 0 && arrayList != null) {
                while (i < arrayList.size()) {
                    TLRPC.Message message2 = (TLRPC.Message) arrayList.get(i);
                    if (dm3.n(message2.from_id) == (-chat.id)) {
                        chat.fromMessageDialogId = j;
                        chat.fromMessageId = message2.id;
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public static TLRPC.InputMedia u5(TLRPC.MessageMedia messageMedia) {
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputMediaDocument.id = tL_inputDocument;
            TLRPC.Document document = messageMedia.document;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            return tL_inputMediaDocument;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
            return null;
        }
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_inputMediaPhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = messageMedia.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        return tL_inputMediaPhoto;
    }

    public static TLRPC.InputWallPaper v1(jrd jrdVar) {
        if (jrdVar.l <= 0) {
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = jrdVar.c;
            return tL_inputWallPaperSlug;
        }
        TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
        tL_inputWallPaper.id = jrdVar.l;
        tL_inputWallPaper.access_hash = jrdVar.m;
        return tL_inputWallPaper;
    }

    public static kq7 w1(int i) {
        kq7 kq7Var;
        kq7 kq7Var2 = C5[i];
        if (kq7Var2 != null) {
            return kq7Var2;
        }
        synchronized (D5[i]) {
            kq7Var = C5[i];
            if (kq7Var == null) {
                kq7[] kq7VarArr = C5;
                kq7 kq7Var3 = new kq7(i);
                kq7VarArr[i] = kq7Var3;
                kq7Var = kq7Var3;
            }
        }
        return kq7Var;
    }

    public static ArrayList z0(TLRPC.Updates updates, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (updates != null) {
            if (cls.isInstance(updates.update)) {
                arrayList.add((x9c) cls.cast(updates.update));
            }
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    x9c x9cVar = updates.updates.get(i);
                    if (cls.isInstance(x9cVar)) {
                        arrayList.add((x9c) cls.cast(x9cVar));
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j, String str, ds2 ds2Var) {
        w4d w4dVar;
        if (yg2.S(this.currentAccount, j)) {
            myc mycVar = new myc();
            mycVar.channel = j1(j);
            mycVar.title = str;
            w4dVar = mycVar;
        } else {
            w4d w4dVar2 = new w4d();
            w4dVar2.chat_id = j;
            w4dVar2.title = str;
            w4dVar = w4dVar2;
        }
        getConnectionsManager().sendRequest(w4dVar, new pk7(this, ds2Var, (byte) 1), 64);
    }

    public final boolean A2(vh7 vh7Var) {
        return vh7Var != null && z2(vh7.E0(vh7Var.k));
    }

    public final void A3(long j, int i, long j2) {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new qr7(messagesStorage, i, -j, j2, (byte) 0));
        if (j == 0) {
            k9d k9dVar = new k9d();
            k9dVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(k9dVar, new ok7(this, (byte) 13));
        } else {
            czc czcVar = new czc();
            czcVar.channel = j1(j);
            czcVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(czcVar, new cj2((byte) 0));
        }
    }

    public final void A4(int i) {
        long j = i | 2305843009213693952L;
        fv6 fv6Var = this.W;
        TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var.f(j);
        if (dialog == null) {
            return;
        }
        fv6Var.l(j);
        this.y.remove(dialog);
        o5(null);
        getNotificationCenter().k(e38.r, new Object[0]);
        getNotificationCenter().k(e38.f0, Integer.valueOf(i));
    }

    public final void A5(Runnable runnable, long j) {
        TLRPC.Chat O0;
        r1d r1dVar = new r1d();
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            user = b2;
            O0 = null;
        } else {
            O0 = O0(Long.valueOf(-j));
            if (O0 == null) {
                return;
            }
        }
        this.D0--;
        this.C0.delete(j);
        if (user != null) {
            r1dVar.id = r1(user);
        } else {
            r1dVar.id = p1(O0);
        }
        getNotificationCenter().k(e38.i0, new Object[0]);
        getConnectionsManager().sendRequest(r1dVar, new lk5(runnable, (byte) 10));
    }

    public final void B() {
        if (this.m0 || !S1().h.isEmpty()) {
            boolean[] zArr = {false};
            r0(1, zArr);
            if (zArr[0]) {
                o5(null);
                getNotificationCenter().k(e38.r, new Object[0]);
            }
        } else {
            A4(1);
        }
        getNotificationCenter().k(2, 0);
    }

    public final void B0() {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.w;
        at7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.r;
        at7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        int i3 = messagesStorage3.n;
        at7 messagesStorage4 = getMessagesStorage();
        messagesStorage4.J();
        H4(true, i, i2, i3, messagesStorage4.s);
        c58 notificationsController = getNotificationsController();
        notificationsController.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        c58.o0.b(new q48(notificationsController, (byte) 7));
    }

    public final Long B1() {
        if (this.U3 == null && !this.l5) {
            this.l5 = true;
            getConnectionsManager().sendRequest(new j7d(), null);
        }
        return this.U3;
    }

    public final boolean B2() {
        ft ftVar = this.r4;
        return (ftVar.o3.f() == 0 || ftVar.p3.f() == 0) ? false : true;
    }

    public final void B3(long j, long j2) {
        if (dm3.B(j) || j == getUserConfig().e()) {
            return;
        }
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new qr7(messagesStorage, j2, j, 0, (byte) 1));
        j9d j9dVar = new j9d();
        j9dVar.peer = n1(j);
        if (j2 != 0) {
            j9dVar.top_msg_id = (int) j2;
            j9dVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(j9dVar, null);
    }

    public final void B4() {
        TLRPC.Dialog dialog = this.v2;
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (j < 0) {
            TLRPC.Chat O0 = O0(Long.valueOf(-j));
            if (yg2.r0(O0) || O0.restricted) {
                x4(this.v2);
            }
        } else {
            x4(dialog);
        }
        this.v2 = null;
        o5(null);
        getNotificationCenter().k(e38.r, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B5(long j, TLRPC.EmojiStatus emojiStatus, TL_stars.TL_starGiftUnique tL_starGiftUnique, wi8 wi8Var) {
        zzc zzcVar;
        boolean z = j == 0 || j == getUserConfig().e();
        if (z) {
            this.D4++;
            this.E4++;
        }
        TLRPC.EmojiStatus q0 = ((emojiStatus instanceof TLRPC.TL_inputEmojiStatusCollectible) && g19.B(tL_starGiftUnique)) ? q0(tL_starGiftUnique) : emojiStatus;
        if (z) {
            bvc bvcVar = new bvc();
            bvcVar.emoji_status = emojiStatus;
            TLRPC.User f = getUserConfig().f();
            zzcVar = bvcVar;
            if (f != null) {
                f.emoji_status = q0;
                getNotificationCenter().k(e38.v5, f);
                zzcVar = bvcVar;
            }
        } else {
            zzc zzcVar2 = new zzc();
            long j2 = -j;
            zzcVar2.channel = j1(j2);
            zzcVar2.emoji_status = emojiStatus;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            zzcVar = zzcVar2;
            if (O0 != null) {
                O0.flags |= 512;
                O0.emoji_status = q0;
                h4(O0, true);
                zzcVar = zzcVar2;
            }
        }
        getMessagesController().E5(j, q0);
        getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
        getConnectionsManager().sendRequest(zzcVar, new wl1((Object) this, z, (Object) wi8Var, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C(Bundle bundle, e eVar, vh7 vh7Var, xs1 xs1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        df dfVar;
        c7d c7dVar;
        if (eVar == null) {
            return true;
        }
        long j = bundle.getLong("user_id", 0L);
        long j2 = bundle.getLong("chat_id", 0L);
        int i = bundle.getInt("message_id", 0);
        if (j != 0) {
            user = b2(Long.valueOf(j));
            chat = null;
        } else if (j2 != 0) {
            chat = O0(Long.valueOf(j2));
            user = null;
        } else {
            user = null;
            chat = null;
        }
        if (user == null && chat == null) {
            return true;
        }
        String I1 = chat != null ? I1(chat.restriction_reason) : I1(user.restriction_reason);
        if (I1 != null) {
            m5(I1, eVar);
            return false;
        }
        if (i == 0 || vh7Var == null || chat == null || chat.access_hash != 0) {
            if (i == 0 || vh7Var == null || xs1Var == null) {
                return true;
            }
            xs1Var.d();
            xs1Var.b = s0(-j2, i, new t63((Object) xs1Var, (Object) eVar, (Object) bundle, (byte) 27));
            return false;
        }
        long E0 = vh7.E0(vh7Var.k);
        if (dm3.B(E0)) {
            return true;
        }
        if (xs1Var != null) {
            xs1Var.d();
            dfVar = null;
        } else {
            dfVar = new df(3, null, eVar.getParentActivity());
        }
        if (E0 < 0) {
            chat = O0(Long.valueOf(-E0));
        }
        if (E0 > 0 || !yg2.T(chat)) {
            c7d c7dVar2 = new c7d();
            c7dVar2.id.add(l1(vh7Var.i1()));
            c7dVar = c7dVar2;
        } else {
            TLRPC.Chat O0 = O0(Long.valueOf(-E0));
            uyc uycVar = new uyc();
            uycVar.channel = k1(O0);
            uycVar.id.add(l1(vh7Var.i1()));
            c7dVar = uycVar;
        }
        int sendRequest = getConnectionsManager().sendRequest(c7dVar, new dq0(this, (Object) dfVar, (Object) xs1Var, (Object) eVar, (Object) bundle, (byte) 10));
        if (dfVar == null) {
            xs1Var.b = new pf5((Object) this, sendRequest, (Object) eVar, (byte) 14);
            xs1Var.d();
            return false;
        }
        dfVar.setOnCancelListener(new zg(this, sendRequest, eVar, (byte) 2));
        eVar.setVisibleDialog(dfVar);
        dfVar.show();
        return false;
    }

    public final void C0(long j, boolean z) {
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (O0 == null || !yg2.S(this.currentAccount, j)) {
            return;
        }
        if ((yg2.r0(O0) && !z) || O0.creator || yg2.p0(O0)) {
            return;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.flags = 256;
        int i = getUserConfig().i();
        tL_messageService.id = i;
        tL_messageService.local_id = i;
        if (!(O0 instanceof TLRPC.TL_channel) || z) {
            tL_messageService.date = getConnectionsManager().getCurrentTime();
        } else {
            tL_messageService.date = O0.date;
        }
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_messageService.from_id = tL_peerUser;
        tL_peerUser.user_id = getUserConfig().e();
        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
        tL_messageService.peer_id = tL_peerChannel;
        tL_peerChannel.channel_id = j;
        tL_messageService.dialog_id = -j;
        tL_messageService.post = true;
        TLRPC.TL_messageActionChatAddUser tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
        tL_messageService.action = tL_messageActionChatAddUser;
        tL_messageActionChatAddUser.users.add(Long.valueOf(getUserConfig().e()));
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(tL_messageService);
        arrayList.add(new vh7(this.currentAccount, tL_messageService, true, false));
        getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
        an.h3(new xk7(this, j, arrayList, (byte) 4));
    }

    public final TLRPC.Peer C1(long j) {
        if (j >= 0) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = j;
            return tL_peerUser;
        }
        long j2 = -j;
        if (yg2.T(O0(Long.valueOf(j2)))) {
            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
            tL_peerChannel.channel_id = j2;
            return tL_peerChannel;
        }
        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
        tL_peerChat.chat_id = j2;
        return tL_peerChat;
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
        if ((i > 0 || i == Integer.MIN_VALUE) && dm3.B(j) && (c1 = c1(Integer.valueOf((int) (j & 4294967295L)))) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j2));
            getSecretChatHelper().u(c1, arrayList, null);
            if (i > 0) {
                int currentTime = getConnectionsManager().getCurrentTime();
                at7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new yq7(messagesStorage, c1.id, arrayList, 0, currentTime, currentTime));
            }
        }
    }

    public final void C4(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        byte b = 0;
        if (j == 0) {
            x6c x6cVar = this.C3;
            int i = e38.u1;
            if (x6cVar != null && TextUtils.equals(str, x6cVar.suggestion)) {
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
        q2d q2dVar = new q2d();
        q2dVar.suggestion = str;
        if (j == 0) {
            q2dVar.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            q2dVar.peer = n1(j);
        }
        getConnectionsManager().sendRequest(q2dVar, new cj2(b));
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
        int i = e38.W;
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
        fv6 fv6Var = (fv6) this.v1.f(j);
        if (fv6Var != null && (channelParticipant2 = (TLRPC.ChannelParticipant) fv6Var.f(j2)) != null) {
            String str = channelParticipant2.rank;
            if (str != null) {
                return str;
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                return qo6.M0(2131752130, null);
            }
            if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                return qo6.M0(2131752131, null);
            }
        }
        TLRPC.ChatFull P0 = P0(j);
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
                        return qo6.M0(2131752130, null);
                    }
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        return qo6.M0(2131752131, null);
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

    public final boolean D2(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat != null && user != null) {
            if (zfe.D(user)) {
                return !yg2.r0(chat);
            }
            TLRPC.ChatFull P0 = P0(chat.id);
            if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                    if (chatParticipant != null && chatParticipant.user_id == user.id) {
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
    public final void D3(long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2, boolean z) {
        long j3;
        NativeByteBuffer nativeByteBuffer;
        if (i == 0 || i2 < 0) {
            return;
        }
        TLRPC.InputChannel j1 = (dm3.y(j) && inputChannel == null) ? j1(j) : inputChannel;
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
                mk4.g(e, true);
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
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new qq7(messagesStorage, currentTime2, currentTime2, i2, i, j));
        }
        if (j1 != null) {
            k9d k9dVar = new k9d();
            k9dVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(k9dVar, new el7(this, j3, (byte) 4));
        } else {
            czc czcVar = new czc();
            czcVar.channel = j1;
            czcVar.id.add(Integer.valueOf(i));
            getConnectionsManager().sendRequest(czcVar, new el7(this, j3, (byte) 3));
        }
    }

    public final void D4(jm9 jm9Var, String str) {
        int i;
        jm9 jm9Var2;
        boolean z;
        boolean z2;
        long j;
        int i2;
        long s;
        String str2;
        fv6 fv6Var = this.Y4;
        if (fv6Var != null) {
            long j2 = 0;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) fv6Var.f(0L);
            if (tL_messages_savedReactionsTags == null) {
                fv6 fv6Var2 = this.Y4;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                fv6Var2.k(0L, tL_messages_savedReactionsTags2);
                tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i = 1;
                if (i4 >= tL_messages_savedReactionsTags.tags.size()) {
                    jm9Var2 = jm9Var;
                    z = false;
                    z2 = false;
                    break;
                }
                TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i4);
                jm9Var2 = jm9Var;
                if (jm9Var2.f(tL_savedReactionTag.reaction)) {
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = tL_savedReactionTag.title;
                    if (isEmpty) {
                        z = str3 != null;
                        tL_savedReactionTag.flags &= -2;
                        tL_savedReactionTag.title = null;
                    } else {
                        z = !TextUtils.equals(str3, str);
                        tL_savedReactionTag.flags |= 1;
                        tL_savedReactionTag.title = str;
                    }
                    z2 = true;
                } else {
                    i4++;
                }
            }
            if (!z2) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                tL_savedReactionTag2.reaction = jm9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    tL_savedReactionTag2.title = str;
                }
                tL_savedReactionTag2.count = 1;
                tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                z = true;
            }
            if (z) {
                lcd lcdVar = new lcd();
                lcdVar.reaction = jm9Var2.g();
                if (!TextUtils.isEmpty(str)) {
                    lcdVar.title = str;
                }
                getConnectionsManager().sendRequest(lcdVar, null);
                Collections.sort(tL_messages_savedReactionsTags.tags, new cm6(this, (byte) 20));
                long j3 = 0;
                int i5 = 0;
                while (i5 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag3 = tL_messages_savedReactionsTags.tags.get(i5);
                    if (tL_savedReactionTag3.count <= 0) {
                        j = j2;
                    } else {
                        TLRPC.Reaction reaction = tL_savedReactionTag3.reaction;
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
                            s = q57.s(j4, j5);
                        } else {
                            long j6 = j3;
                            i2 = i;
                            s = reaction instanceof TLRPC.TL_reactionCustomEmoji ? q57.s(j6, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id) : j6;
                        }
                        if ((tL_savedReactionTag3.flags & i2) != 0 && (str2 = tL_savedReactionTag3.title) != null) {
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
                            s = q57.s(s, j7);
                        }
                        j3 = q57.s(s, tL_savedReactionTag3.count);
                    }
                    i5++;
                    j2 = j;
                    i3 = 0;
                    i = 1;
                }
                tL_messages_savedReactionsTags.hash = j3;
                O4(j2, tL_messages_savedReactionsTags);
                getNotificationCenter().k(e38.n3, Long.valueOf(j2));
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
            sl7 sl7Var = this.k4;
            if (sl7Var != null) {
                this.j4 = -1L;
                this.i4 = -1L;
                an.r(sl7Var);
                return;
            }
            return;
        }
        long longValue = l.longValue() + 2;
        long j = currentTimeMillis;
        if (j + longValue != this.j4 + this.i4) {
            an.r(this.k4);
            this.j4 = j;
            this.i4 = longValue;
            sl7 sl7Var2 = new sl7(this, (byte) 10);
            this.k4 = sl7Var2;
            an.i3(sl7Var2, longValue * 1000);
        }
    }

    public final void E(long j, boolean z) {
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        if (!yg2.T(O0) || O0.creator) {
            return;
        }
        fv6 fv6Var = this.W0;
        if (fv6Var.h(j) < 0) {
            if (yg2.p0(O0)) {
                z = false;
            }
            boolean z2 = z;
            fv6Var.k(j, Boolean.TRUE);
            vyc vycVar = new vyc();
            vycVar.channel = j1(j);
            vycVar.participant = n1(getUserConfig().e());
            getConnectionsManager().sendRequest(vycVar, new ml7((byte) 0, j, this, O0, z2));
        }
    }

    public final qc E0() {
        qc qcVar = this.q4;
        if (qcVar != null) {
            return qcVar;
        }
        qc qcVar2 = new qc(this.currentAccount);
        this.q4 = qcVar2;
        return qcVar2;
    }

    public final String E1(long j, boolean z) {
        if (j >= 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            return z ? an.G2(an.E2(zfe.k(b2, true))) : an.G2(an.E2(zfe.r(b2)));
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return an.G2(an.E2(O0 == null ? "" : O0.title));
    }

    public final boolean E2(TLRPC.Dialog dialog, long j) {
        long j2;
        HashMap hashMap = this.v4;
        if (hashMap.isEmpty()) {
            return false;
        }
        if (hashMap.containsKey(Long.valueOf(dialog.id)) || hashMap.containsKey(Long.valueOf(j))) {
            return true;
        }
        if (!(dialog instanceof TLRPC.TL_dialogCommunity)) {
            return false;
        }
        for (Long l : hashMap.keySet()) {
            if (l.longValue() > 0) {
                TLRPC.User b2 = b2(l);
                if (b2 != null) {
                    j2 = b2.linked_community_id;
                }
                j2 = 0;
            } else {
                TLRPC.Chat O0 = O0(Long.valueOf(-l.longValue()));
                if (O0 != null) {
                    j2 = O0.linked_community_id;
                }
                j2 = 0;
            }
            if (j2 != 0 && (-j2) == dialog.id) {
                return true;
            }
        }
        return false;
    }

    public final void E3(vh7 vh7Var) {
        if (vh7Var.r1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (vh7Var.k.mentioned) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new qr7(messagesStorage, vh7Var.i1(), -vh7Var.k.peer_id.channel_id, vh7.E0(vh7Var.k), (byte) 0));
        }
        arrayList.add(Integer.valueOf(vh7Var.i1()));
        long E0 = vh7.E0(vh7Var.k);
        byte b = 0;
        getMessagesStorage().W0(0, 0, E0, arrayList);
        byte b2 = 1;
        getNotificationCenter().k(e38.E0, Long.valueOf(E0), arrayList);
        int i1 = vh7Var.i1();
        TLRPC.Message message = vh7Var.k;
        if (i1 < 0) {
            C3(vh7.E0(message), TLObject.FLAG_31, vh7Var.k.random_id);
            return;
        }
        if (message.peer_id.channel_id == 0) {
            k9d k9dVar = new k9d();
            k9dVar.id.add(Integer.valueOf(vh7Var.i1()));
            getConnectionsManager().sendRequest(k9dVar, new ok7(this, b2));
        } else {
            czc czcVar = new czc();
            czcVar.channel = j1(vh7Var.k.peer_id.channel_id);
            czcVar.id.add(Integer.valueOf(vh7Var.i1()));
            getConnectionsManager().sendRequest(czcVar, new cj2(b));
        }
    }

    public final void E4(int i, long j, ArrayList arrayList) {
        NativeByteBuffer nativeByteBuffer;
        int objectSize;
        p9d p9dVar = new p9d();
        p9dVar.order = new ArrayList<>();
        p9dVar.folder_id = i;
        byte b = 1;
        p9dVar.force = true;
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
                TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i3);
                if (!(dialog instanceof TLRPC.TL_dialogFolder)) {
                    boolean z = dialog.pinned;
                    long j2 = dialog.id;
                    if (!z) {
                        if (j2 != this.x2) {
                            break;
                        }
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                        arrayList3.add(Integer.valueOf(dialog.pinnedNum));
                        if (!dm3.B(dialog.id)) {
                            TLRPC.InputPeer n1 = n1(dialog.id);
                            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-dialog.id));
                            if (yg2.Y(O0)) {
                                j4c j4cVar = new j4c();
                                j4cVar.community = getMessagesController().j1(O0.id);
                                p9dVar.order.add(j4cVar);
                                objectSize = j4cVar.getObjectSize();
                            } else {
                                i4c i4cVar = new i4c();
                                i4cVar.peer = n1;
                                p9dVar.order.add(i4cVar);
                                objectSize = i4cVar.getObjectSize();
                            }
                            i2 += objectSize;
                        }
                    }
                }
            }
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new hr7(messagesStorage, arrayList2, arrayList3, b));
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(i2 + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(16);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeInt32(p9dVar.order.size());
                int size2 = p9dVar.order.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    p9dVar.order.get(i4).serializeToStream(nativeByteBuffer);
                }
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                mk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(p9dVar, new el7(this, j, (byte) 6));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        } else {
            p9dVar.order = arrayList;
        }
        getConnectionsManager().sendRequest(p9dVar, new el7(this, j, (byte) 6));
    }

    public final void E5(long j, TLRPC.EmojiStatus emojiStatus) {
        int g = dm3.g(emojiStatus);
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
            mp7 mp7Var = (mp7) sparseArray.get(i);
            if (mp7Var != null) {
                if (mp7Var.a) {
                    return;
                }
                if (System.currentTimeMillis() - mp7Var.b <= this.r4.J1.f() * 1000 && !z) {
                    return;
                }
            }
            if (mp7Var == null) {
                mp7Var = new mp7();
                mp7Var.a = true;
                sparseArray.put(i, mp7Var);
            }
            mp7Var.a = false;
            g0d g0dVar = new g0d();
            a4c a4cVar = new a4c();
            g0dVar.chatlist = a4cVar;
            a4cVar.filter_id = i;
            getConnectionsManager().sendRequest(g0dVar, new wo7((Object) this, i, (Object) mp7Var, (byte) 10));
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

    public final TLRPC.PeerSettings F1(long j) {
        TLRPC.PeerSettings peerSettings;
        TLRPC.UserFull c2 = c2(j);
        return (c2 == null || (peerSettings = c2.settings) == null) ? (TLRPC.PeerSettings) this.l1.f(j) : peerSettings;
    }

    public final boolean F2(long j) {
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.monoforum;
    }

    public final void F3(long j, long j2) {
        long j3;
        ArrayList m;
        u2e u2eVar = this.m4;
        byte b = 0;
        if (j2 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_poll_votes_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = u2eVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_poll_votes_count = 0;
                    }
                }
                u2eVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = u2eVar.g(j4, j2);
            if (g != null && g.unread_poll_votes_count > 0) {
                g.unread_poll_votes_count = 0;
                u2eVar.z(j4, true);
            }
        }
        getMessagesStorage().o2(0, j, j2, false);
        l9d l9dVar = new l9d();
        l9dVar.peer = n1(j);
        if (j2 != 0 && !F2(j)) {
            l9dVar.top_msg_id = (int) j2;
            l9dVar.flags |= 1;
        }
        getConnectionsManager().sendRequest(l9dVar, new cj2(b));
        e38.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void F4(int i, long j, boolean z) {
        lgb lgbVar = new lgb(j, i);
        HashSet hashSet = this.m5;
        if (hashSet.contains(lgbVar)) {
            return;
        }
        hashSet.add(lgbVar);
        this.n5.add(new Pair(lgbVar, new AtomicBoolean(z)));
        sl7 sl7Var = this.o5;
        an.r(sl7Var);
        an.h3(sl7Var);
    }

    public final void F5(qp7 qp7Var) {
        qp7 qp7Var2;
        TLRPC.EncryptedChat c1;
        TLRPC.Chat O0;
        ArrayList arrayList = this.y;
        if (qp7Var != null) {
            ArrayList arrayList2 = qp7Var.k;
            ArrayList arrayList3 = qp7Var.l;
            arrayList2.clear();
            arrayList3.clear();
            this.x4 = qp7Var;
            try {
                Collections.sort(arrayList, this.y4);
            } catch (Exception e) {
                mk4.g(e, true);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                if ((dialog instanceof TLRPC.TL_dialog) || z) {
                    long j = dialog.id;
                    if (!z || (O0 = O0(Long.valueOf(-j))) == null || O0.collapsed_in_dialogs) {
                        if (dm3.B(j) && (c1 = c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        long j2 = j;
                        qp7Var2 = qp7Var;
                        if (qp7Var2.b(getAccountInstance(), j2, dialog, false)) {
                            if (x(dialog)) {
                                arrayList3.add(dialog);
                            }
                            arrayList2.add(dialog);
                        }
                        i++;
                        qp7Var = qp7Var2;
                    }
                }
                qp7Var2 = qp7Var;
                i++;
                qp7Var = qp7Var2;
            }
            I3(qp7Var, arrayList2);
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
        fv6 fv6Var = this.T1;
        fv6 clone = fv6Var != null ? fv6Var.clone() : null;
        fv6 fv6Var2 = this.U1;
        an.h3(new ep7(this, clone, fv6Var2 != null ? fv6Var2.clone() : null, b));
        return true;
    }

    public final TLRPC.messages_AvailableEffects G0() {
        if (!this.e5) {
            this.e5 = true;
            this.g5.c(this.currentAccount, 0, new bp7(this, (byte) 0));
        }
        return this.f5;
    }

    public final CharSequence G1(long j, long j2, boolean z) {
        fv6 fv6Var;
        TLRPC.User b2;
        TLRPC.UserStatus userStatus;
        if ((!z || !dm3.D(j) || (b2 = b2(Long.valueOf(j))) == null || (userStatus = b2.status) == null || userStatus.expires >= 0) && (fv6Var = (fv6) this.c0.f(j)) != null) {
            return (CharSequence) fv6Var.f(j2);
        }
        return null;
    }

    public final boolean G2(long j) {
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return yg2.p0(O0) && yg2.A(this.currentAccount, O0, 24);
    }

    public final void G3(long j, long j2) {
        long j3;
        ArrayList m;
        u2e u2eVar = this.m4;
        byte b = 0;
        if (j2 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
            if (dialog != null) {
                dialog.unread_reactions_count = 0;
            }
            if ((z2(j) || G2(j)) && (m = u2eVar.m((j3 = -j))) != null) {
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        tL_forumTopic.unread_reactions_count = 0;
                    }
                }
                u2eVar.z(j3, true);
            }
        } else {
            long j4 = -j;
            TLRPC.TL_forumTopic g = u2eVar.g(j4, j2);
            if (g != null && g.unread_reactions_count > 0) {
                g.unread_reactions_count = 0;
                u2eVar.z(j4, true);
            }
        }
        getMessagesStorage().p2(0, j, j2, false);
        m9d m9dVar = new m9d();
        m9dVar.peer = n1(j);
        if (j2 != 0) {
            if (F2(j)) {
                m9dVar.saved_peer_id = n1(j2);
                m9dVar.flags |= 2;
            } else {
                m9dVar.top_msg_id = (int) j2;
                m9dVar.flags |= 1;
            }
        }
        getConnectionsManager().sendRequest(m9dVar, new cj2(b));
        e38.f(this.currentAccount).k(2, Integer.valueOf(TLObject.FLAG_20));
    }

    public final void G4(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.EncryptedChat encryptedChat, boolean z) {
        if (user == null && chat == null && encryptedChat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.commit();
        byte b = 0;
        if (dm3.B(j)) {
            if (encryptedChat == null || encryptedChat.access_hash == 0) {
                return;
            }
            v9d v9dVar = new v9d();
            l4c l4cVar = new l4c();
            v9dVar.peer = l4cVar;
            l4cVar.chat_id = encryptedChat.id;
            l4cVar.access_hash = encryptedChat.access_hash;
            getConnectionsManager().sendRequest(v9dVar, new cj2(b), 2);
            return;
        }
        if (!z) {
            cad cadVar = new cad();
            if (chat != null) {
                cadVar.peer = n1(-chat.id);
            } else if (user != null) {
                cadVar.peer = n1(user.id);
            }
            getConnectionsManager().sendRequest(cadVar, new cj2(b), 2);
            return;
        }
        jtc jtcVar = new jtc();
        if (chat != null) {
            jtcVar.peer = n1(-chat.id);
        } else if (user != null) {
            jtcVar.peer = n1(user.id);
        }
        jtcVar.message = "";
        jtcVar.reason = m7c.b;
        getConnectionsManager().sendRequest(jtcVar, new cj2(b), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00a1, code lost:
    
        if (r15.i1() >= r6.i1()) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0097, code lost:
    
        if (r6.i1() < 0) goto L55;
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
        vh7 vh7Var;
        boolean z;
        kq7 kq7Var;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        TLRPC.Chat O0;
        oi9 oi9Var;
        TLRPC.Message message;
        vh7 vh7Var2;
        TLRPC.ChatFull P0;
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.Message message2;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        boolean z6 = i == 1;
        Object[] objArr = i == 5;
        Object[] objArr2 = i == 9;
        boolean B = dm3.B(j);
        if (z6 || objArr == true || objArr2 == true) {
            j2 = 0;
            vh7Var = null;
            z = false;
        } else {
            if (!qz6.x("dialog_bar_replied", j, this.c4, false)) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    vh7 vh7Var3 = (vh7) arrayList.get(i3);
                    if (vh7Var3 != null && !vh7Var3.r1 && (message2 = vh7Var3.k) != null && message2.out && !(message2 instanceof TLRPC.TL_messageService) && message2.peer_id != null && vh7.E0(message2) == j) {
                        z3(j);
                        break;
                    }
                    i3++;
                }
            }
            boolean z7 = false;
            z = false;
            long j3 = 0;
            vh7 vh7Var4 = null;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                vh7 vh7Var5 = (vh7) arrayList.get(i4);
                if (vh7Var4 != null) {
                    if (!B) {
                        if (vh7Var5.i1() <= vh7Var4.i1()) {
                            if (vh7Var5.i1() < 0) {
                            }
                            message = vh7Var5.k;
                        }
                    }
                }
                message = vh7Var5.k;
                long j4 = message.peer_id.channel_id;
                if (j4 != 0) {
                    j3 = j4;
                }
                vh7Var4 = vh7Var5;
                if ((message.action instanceof TLRPC.TL_messageActionGroupCall) && (P0 = P0(message.peer_id.channel_id)) != null && ((inputGroupCall = P0.call) == null || inputGroupCall.id != vh7Var5.k.action.call.id)) {
                    j3(0, vh7Var5.k.peer_id.channel_id, true);
                }
                if (!z7 && !vh7Var5.Z3()) {
                    z7 = true;
                }
                if (vh7Var5.Z3() && !vh7Var5.z4() && !vh7.x3(vh7Var5.k)) {
                    if (vh7Var5.X3()) {
                        if (vh7.h3(vh7Var5.k.media.document) ? getMessagesController().r4.b1.f : true) {
                            q57 mediaDataController = getMediaDataController();
                            TLRPC.Message message3 = vh7Var5.k;
                            mediaDataController.c(message3.media.document, message3.date, vh7Var5.Y1);
                        }
                    } else if (!vh7Var5.Q2() && (vh7Var5.E4() || vh7Var5.T2())) {
                        q57 mediaDataController2 = getMediaDataController();
                        TLRPC.Message message4 = vh7Var5.k;
                        vh7Var2 = vh7Var5;
                        mediaDataController2.d(0, vh7Var2, message4.media.document, message4.date, false);
                        if (vh7Var2.Z3() && vh7Var2.B4()) {
                            z = true;
                        }
                    }
                }
                vh7Var2 = vh7Var5;
                if (vh7Var2.Z3()) {
                    z = true;
                }
            }
            vh7Var = vh7Var4;
            j2 = j3;
        }
        getMediaDataController().a1(arrayList, j, i, 0L, null, 0, null);
        final long j5 = j;
        if (i == 5) {
            pi9 f = pi9.f(this.currentAccount);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                vh7 vh7Var6 = (vh7) obj;
                if (vh7Var6.z4() && f.c(vh7.M1(vh7Var6.k)) == null && vh7.N1(vh7Var6.k) != null && f.d(vh7.N1(vh7Var6.k)) == null) {
                    String N1 = vh7.N1(vh7Var6.k);
                    ArrayList arrayList2 = f.c;
                    int size2 = arrayList2.size();
                    int i6 = size;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            oi9Var = null;
                            break;
                        }
                        Object obj2 = arrayList2.get(i7);
                        int i8 = i7 + 1;
                        oi9Var = (oi9) obj2;
                        if (TextUtils.equals(N1, oi9Var.b)) {
                            break;
                        }
                        i7 = i8;
                    }
                    if (oi9Var == null) {
                        oi9Var = new oi9();
                        oi9Var.g = true;
                        oi9Var.b = vh7.N1(vh7Var6.k);
                        oi9Var.a = -1;
                        oi9Var.e = vh7Var6;
                        oi9Var.d = vh7Var6.i1();
                        f.c.add(oi9Var);
                    }
                    oi9Var.h.add(Integer.valueOf(vh7Var6.i1()));
                    an.h3(new d99(f, (byte) 12));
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
                vh7 vh7Var7 = (vh7) obj3;
                if (vh7Var7.i1() > 0 && (vh7Var7.k.action instanceof TLRPC.TL_messageActionGramTransfer)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(vh7Var7);
                }
            }
            if (arrayList3 != null) {
                getNotificationCenter().k(e38.o0, Long.valueOf(j5), arrayList3);
            }
        }
        getNotificationCenter().k(1, Long.valueOf(j5), arrayList, Boolean.valueOf(z6), Integer.valueOf(i));
        if (vh7Var != null && !z6) {
            TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.W.f(j5);
            if (!(vh7Var.k.action instanceof TLRPC.TL_messageActionChatMigrateTo)) {
                if (tL_dialog == null) {
                    TLRPC.Chat O02 = O0(Long.valueOf(j2));
                    if ((j2 == 0 || O02 != null) && (O02 == null || (!yg2.r0(O02) && !O02.min))) {
                        if (a41.a) {
                            StringBuilder o = g19.o(j5, "not found dialog with id ", " dictCount = ");
                            o.append(this.W.m());
                            o.append(" allCount = ");
                            o.append(this.y.size());
                            mk4.b(o.toString());
                        }
                        final TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                        tL_dialog2.id = j5;
                        final int i1 = vh7Var.i1();
                        tL_dialog2.top_message = i1;
                        tL_dialog2.last_message_date = vh7Var.k.date;
                        tL_dialog2.flags = yg2.T(O02) ? 1 : 0;
                        if (this.g0.get(j5, 0) > 0) {
                            tL_dialog2.unread_count = this.g0.get(j5);
                            this.g0.delete(j5);
                            t2(j5, 0L, null);
                            if (m0()) {
                                z3 = true;
                                this.W.k(j5, tL_dialog2);
                                this.y.add(tL_dialog2);
                                ArrayList arrayList4 = new ArrayList();
                                for (i2 = 0; i2 < arrayList.size(); i2++) {
                                    vh7 vh7Var8 = (vh7) arrayList.get(i2);
                                    if (vh7Var8 != null && (vh7Var8.i1() == vh7Var.i1() || (vh7Var8.J2() && vh7Var.J2() && vh7Var8.h1() == vh7Var.h1()))) {
                                        arrayList4.add(vh7Var8);
                                        if (vh7Var8.k.peer_id.channel_id == 0) {
                                            this.a0.put(vh7Var8.i1(), vh7Var8);
                                            long j6 = vh7Var8.k.random_id;
                                            if (j6 != 0) {
                                                this.Y.k(j6, vh7Var8);
                                            }
                                        }
                                    }
                                }
                                this.X.k(j5, arrayList4);
                                this.o4.d(j5);
                                if (z3) {
                                    o5(null);
                                    getNotificationCenter().k(e38.r, new Object[0]);
                                }
                                at7 messagesStorage = getMessagesStorage();
                                ts7 ts7Var = new ts7() { // from class: dp7
                                    @Override // ts7
                                    public final void a(int i10) {
                                        kq7 kq7Var2 = kq7.this;
                                        if (i10 != -1) {
                                            if (i10 != 0) {
                                                tL_dialog2.folder_id = i10;
                                                kq7Var2.o5(null);
                                                kq7Var2.getNotificationCenter().k(e38.r, Boolean.TRUE);
                                                return;
                                            }
                                            return;
                                        }
                                        if (i1 > 0) {
                                            long j7 = j5;
                                            if (dm3.B(j7)) {
                                                return;
                                            }
                                            kq7Var2.s3(kq7Var2.n1(j7), 0L);
                                        }
                                    }
                                };
                                kq7Var = this;
                                j5 = j;
                                messagesStorage.a.b(new as7(messagesStorage, j, ts7Var, (byte) 1));
                                z2 = true;
                            }
                        }
                        z3 = false;
                        this.W.k(j5, tL_dialog2);
                        this.y.add(tL_dialog2);
                        ArrayList arrayList42 = new ArrayList();
                        while (i2 < arrayList.size()) {
                        }
                        this.X.k(j5, arrayList42);
                        this.o4.d(j5);
                        if (z3) {
                        }
                        at7 messagesStorage2 = getMessagesStorage();
                        ts7 ts7Var2 = new ts7() { // from class: dp7
                            @Override // ts7
                            public final void a(int i10) {
                                kq7 kq7Var2 = kq7.this;
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        tL_dialog2.folder_id = i10;
                                        kq7Var2.o5(null);
                                        kq7Var2.getNotificationCenter().k(e38.r, Boolean.TRUE);
                                        return;
                                    }
                                    return;
                                }
                                if (i1 > 0) {
                                    long j7 = j5;
                                    if (dm3.B(j7)) {
                                        return;
                                    }
                                    kq7Var2.s3(kq7Var2.n1(j7), 0L);
                                }
                            }
                        };
                        kq7Var = this;
                        j5 = j;
                        messagesStorage2.a.b(new as7(messagesStorage2, j, ts7Var2, (byte) 1));
                        z2 = true;
                    }
                } else {
                    kq7Var = this;
                    if ((tL_dialog.top_message <= 0 || vh7Var.i1() <= 0 || vh7Var.i1() <= tL_dialog.top_message) && ((tL_dialog.top_message >= 0 || vh7Var.i1() >= 0 || vh7Var.i1() >= tL_dialog.top_message) && kq7Var.X.h(j5) >= 0 && tL_dialog.top_message >= 0 && tL_dialog.last_message_date > vh7Var.k.date)) {
                        z2 = false;
                    } else {
                        vh7 vh7Var9 = (vh7) kq7Var.a0.get(tL_dialog.top_message);
                        if (vh7Var9 != null && vh7Var9.k.peer_id.channel_id == 0) {
                            kq7Var.a0.remove(tL_dialog.top_message);
                        }
                        if (vh7Var9 != null) {
                            long j7 = vh7Var9.k.random_id;
                            if (j7 != 0) {
                                kq7Var.Y.l(j7);
                            }
                        }
                        tL_dialog.top_message = vh7Var.i1();
                        tL_dialog.last_message_date = vh7Var.k.date;
                        ArrayList arrayList5 = new ArrayList(1);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            vh7 vh7Var10 = (vh7) arrayList.get(i10);
                            if (vh7Var10 != null && (vh7Var10.i1() == vh7Var.i1() || (vh7Var10.J2() && vh7Var.J2() && vh7Var10.h1() == vh7Var.h1()))) {
                                arrayList5.add(vh7Var10);
                            }
                        }
                        kq7Var.X.k(j5, arrayList5);
                        kq7Var.o4.d(j5);
                        if (vh7Var.k.peer_id.channel_id == 0) {
                            kq7Var.a0.put(vh7Var.i1(), vh7Var);
                            long j8 = vh7Var.k.random_id;
                            if (j8 != 0) {
                                kq7Var.Y.k(j8, vh7Var);
                            }
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    kq7Var.o5(null);
                }
                if (z) {
                    kq7Var.getMediaDataController().y0(j5);
                }
                return z2;
            }
            if (tL_dialog != null) {
                this.y.remove(tL_dialog);
                this.I.remove(tL_dialog);
                this.J.remove(tL_dialog);
                this.L.remove(tL_dialog);
                this.K.remove(tL_dialog);
                this.M.remove(tL_dialog);
                this.P.remove(tL_dialog);
                int i11 = 0;
                while (true) {
                    qp7[] qp7VarArr = this.Q;
                    if (i11 >= qp7VarArr.length) {
                        break;
                    }
                    qp7 qp7Var = qp7VarArr[i11];
                    if (qp7Var != null) {
                        qp7Var.k.remove(tL_dialog);
                        this.Q[i11].l.remove(tL_dialog);
                    }
                    i11++;
                }
                this.w4.remove(tL_dialog);
                this.N.remove(tL_dialog);
                this.O.remove(tL_dialog);
                this.H.remove(tL_dialog);
                this.W.l(tL_dialog.id);
                this.U.remove(Long.valueOf(tL_dialog.id));
                this.V.remove(Long.valueOf(tL_dialog.id));
                int i12 = this.X1.get(tL_dialog.folder_id, 0);
                if (i12 > 0) {
                    this.X1.put(tL_dialog.folder_id, i12 - 1);
                }
                this.X.l(tL_dialog.id);
                ArrayList arrayList6 = (ArrayList) this.w.get(tL_dialog.folder_id);
                if (arrayList6 != null) {
                    arrayList6.remove(tL_dialog);
                }
                y4(tL_dialog);
                vh7 vh7Var11 = (vh7) this.a0.get(tL_dialog.top_message);
                if (vh7Var11 != null && vh7Var11.k.peer_id.channel_id == 0) {
                    this.a0.remove(tL_dialog.top_message);
                }
                if (vh7Var11 != null) {
                    long j9 = vh7Var11.k.random_id;
                    if (j9 != 0) {
                        this.Y.l(j9);
                    }
                }
                z4 = false;
                tL_dialog.top_message = 0;
                getNotificationsController().N(tL_dialog.id);
                getNotificationCenter().k(e38.R0, new Object[0]);
            } else {
                z4 = false;
            }
            if (!dm3.y(j5)) {
                return z4;
            }
            wg2 i13 = i1(-j5, z4, null);
            if (i13 != null && (O0 = O0(Long.valueOf(vh7Var.k.action.channel_id))) != null) {
                i13.c = O0.id;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null && sharedInstance.getAccount() == i13.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-i13.c)) {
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
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new rq7(messagesStorage, i, (byte) 0));
    }

    public final void H0(boolean z) {
        if (!getUserConfig().o() || this.B0) {
            return;
        }
        this.B0 = true;
        c1d c1dVar = new c1d();
        c1dVar.offset = z ? 0 : this.C0.size();
        c1dVar.limit = z ? 20 : 100;
        getConnectionsManager().sendRequest(c1dVar, new wl1((Object) this, z, (Object) c1dVar, (byte) 8));
    }

    public final Integer H1(long j, long j2) {
        fv6 fv6Var = (fv6) this.d0.f(j);
        if (fv6Var == null) {
            return null;
        }
        return (Integer) fv6Var.f(j2);
    }

    public final boolean H2(long j) {
        TLRPC.Chat O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        return yg2.V(O0) && O0.in_news;
    }

    public final boolean H3(TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChannelParticipant channelParticipant;
        if (tL_chatAdminRights == null) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
        if (chat != null && user != null) {
            if (zfe.D(user)) {
                tL_chatAdminRights2 = chat.admin_rights;
            } else {
                TLRPC.ChatFull P0 = P0(chat.id);
                if (P0 != null && (chatParticipants = P0.participants) != null && (arrayList = chatParticipants.participants) != null) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        TLRPC.ChatParticipant chatParticipant = arrayList.get(i);
                        if (chatParticipant == null || chatParticipant.user_id != user.id) {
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
        TLRPC.messages_Dialogs messages_dialogs;
        TLRPC.messages_Dialogs messages_dialogs2;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        int i5;
        fv6 fv6Var;
        TLRPC.User user;
        kq7 kq7Var;
        Integer num;
        TLRPC.Chat chat;
        ArrayList arrayList;
        TLRPC.Message message;
        int i6;
        TLRPC.Chat chat2;
        ArrayList arrayList2;
        final kq7 kq7Var2 = this;
        Integer num2 = 0;
        if (z) {
            if (kq7Var2.j2) {
                return;
            }
            kq7Var2.getUserConfig().x(1, false);
            kq7Var2.j2 = true;
            final byte b = 0;
            kq7Var2.getConnectionsManager().sendRequest(new m7d(), new RequestDelegate(kq7Var2) { // from class: gm7
                public final /* synthetic */ kq7 b;

                {
                    this.b = kq7Var2;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            if (tLObject != null) {
                                kq7 kq7Var3 = this.b;
                                kq7Var3.k2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                for (int i7 = 0; i7 < kq7Var3.k2.dialogs.size(); i7++) {
                                    kq7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                kq7Var3.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                kq7 kq7Var4 = this.b;
                                kq7Var4.l2 = (TLRPC.messages_Dialogs) tLObject;
                                kq7Var4.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            y5d y5dVar = new y5d();
            y5dVar.limit = 100;
            y5dVar.exclude_pinned = true;
            y5dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            final byte b2 = 1;
            getConnectionsManager().sendRequest(y5dVar, new RequestDelegate(this) { // from class: gm7
                public final /* synthetic */ kq7 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b2) {
                        case 0:
                            if (tLObject != null) {
                                kq7 kq7Var3 = this.b;
                                kq7Var3.k2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                for (int i7 = 0; i7 < kq7Var3.k2.dialogs.size(); i7++) {
                                    kq7Var3.k2.dialogs.get(i7).pinned = true;
                                }
                                kq7Var3.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                        default:
                            if (tL_error == null) {
                                kq7 kq7Var4 = this.b;
                                kq7Var4.l2 = (TLRPC.messages_Dialogs) tLObject;
                                kq7Var4.H4(false, i, i2, i3, i4);
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (kq7Var2.k2 == null || (messages_dialogs = kq7Var2.l2) == null) {
            return;
        }
        int size = messages_dialogs.messages.size();
        final int size2 = kq7Var2.l2.dialogs.size();
        kq7Var2.v0(kq7Var2.k2);
        kq7Var2.l2.dialogs.addAll(kq7Var2.k2.dialogs);
        kq7Var2.l2.messages.addAll(kq7Var2.k2.messages);
        kq7Var2.l2.users.addAll(kq7Var2.k2.users);
        kq7Var2.l2.chats.addAll(kq7Var2.k2.chats);
        fv6 fv6Var2 = new fv6();
        final fv6 fv6Var3 = new fv6();
        fv6 fv6Var4 = new fv6();
        fv6 fv6Var5 = new fv6();
        for (int i7 = 0; i7 < kq7Var2.l2.users.size(); i7++) {
            TLRPC.User user2 = kq7Var2.l2.users.get(i7);
            fv6Var4.k(user2.id, user2);
        }
        for (int i8 = 0; i8 < kq7Var2.l2.chats.size(); i8++) {
            TLRPC.Chat chat3 = kq7Var2.l2.chats.get(i8);
            fv6Var5.k(chat3.id, chat3);
        }
        int i9 = 0;
        TLRPC.Message message2 = null;
        while (i9 < kq7Var2.l2.messages.size()) {
            TLRPC.Message message3 = kq7Var2.l2.messages.get(i9);
            if (i9 < size && (message2 == null || message3.date < message2.date)) {
                message2 = message3;
            }
            TLRPC.Peer peer = message3.peer_id;
            int i10 = i9;
            long j = peer.channel_id;
            if (j != 0) {
                TLRPC.Chat chat4 = (TLRPC.Chat) fv6Var5.f(j);
                if (chat4 != null && chat4.left) {
                }
                vh7 vh7Var = new vh7(kq7Var2.currentAccount, message3, fv6Var4, fv6Var5, false, true);
                long E0 = vh7.E0(vh7Var.k);
                arrayList2 = (ArrayList) fv6Var3.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                arrayList2.add(vh7Var);
                fv6Var3.k(E0, arrayList2);
            } else {
                long j2 = peer.chat_id;
                if (j2 != 0 && (chat2 = (TLRPC.Chat) fv6Var5.f(j2)) != null && chat2.migrated_to != null) {
                }
                vh7 vh7Var2 = new vh7(kq7Var2.currentAccount, message3, fv6Var4, fv6Var5, false, true);
                long E02 = vh7.E0(vh7Var2.k);
                arrayList2 = (ArrayList) fv6Var3.f(E02);
                if (arrayList2 == null) {
                }
                arrayList2.add(vh7Var2);
                fv6Var3.k(E02, arrayList2);
            }
            i9 = i10 + 1;
        }
        int i11 = 0;
        while (true) {
            int size3 = kq7Var2.l2.dialogs.size();
            messages_dialogs2 = kq7Var2.l2;
            concurrentHashMap = kq7Var2.V;
            concurrentHashMap2 = kq7Var2.U;
            if (i11 >= size3) {
                break;
            }
            TLRPC.Dialog dialog = messages_dialogs2.dialogs.get(i11);
            dm3.w(dialog);
            long j3 = dialog.id;
            if (j3 != 0) {
                if (dialog.last_message_date == 0 && (arrayList = (ArrayList) fv6Var3.f(j3)) != null) {
                    int i12 = TLObject.FLAG_31;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        vh7 vh7Var3 = (vh7) arrayList.get(i13);
                        if (vh7Var3 != null && (message = vh7Var3.k) != null && (i6 = message.date) > i12) {
                            i12 = i6;
                        }
                    }
                    if (i12 > Integer.MIN_VALUE) {
                        dialog.last_message_date = i12;
                    }
                }
                boolean x = dm3.x(dialog);
                long j4 = dialog.id;
                if (x) {
                    TLRPC.Chat chat5 = (TLRPC.Chat) fv6Var5.f(-j4);
                    if (chat5 == null || !chat5.left) {
                        kq7Var = this;
                        num = num2;
                        kq7Var.U0.put(-dialog.id, dialog.pts);
                    }
                } else {
                    kq7Var = this;
                    num = num2;
                    if (dm3.y(j4) && (chat = (TLRPC.Chat) fv6Var5.f(-dialog.id)) != null && chat.migrated_to != null) {
                        i11++;
                        kq7Var2 = kq7Var;
                        num2 = num;
                    }
                }
                fv6Var2.k(dialog.id, dialog);
                Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                if (num3 == null) {
                    num3 = num;
                }
                concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num3.intValue(), dialog.read_inbox_max_id)));
                Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                if (num4 == null) {
                    num4 = num;
                }
                concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num4.intValue(), dialog.read_outbox_max_id)));
                i11++;
                kq7Var2 = kq7Var;
                num2 = num;
            }
            kq7Var = this;
            num = num2;
            i11++;
            kq7Var2 = kq7Var;
            num2 = num;
        }
        nz5.T(messages_dialogs2.messages);
        int i14 = 0;
        while (i14 < kq7Var2.l2.messages.size()) {
            TLRPC.Message message4 = kq7Var2.l2.messages.get(i14);
            TLRPC.MessageAction messageAction = message4.action;
            if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) fv6Var4.f(messageAction.user_id)) != null && user.bot) {
                message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                message4.flags |= 64;
            }
            TLRPC.MessageAction messageAction2 = message4.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                i5 = size;
                fv6Var = fv6Var2;
                message4.unread = false;
                message4.media_unread = false;
            } else {
                ConcurrentHashMap concurrentHashMap3 = message4.out ? concurrentHashMap : concurrentHashMap2;
                Integer num5 = (Integer) concurrentHashMap3.get(Long.valueOf(message4.dialog_id));
                if (num5 == null) {
                    i5 = size;
                    fv6Var = fv6Var2;
                    num5 = Integer.valueOf(kq7Var2.getMessagesStorage().V(message4.dialog_id, message4.out));
                    concurrentHashMap3.put(Long.valueOf(message4.dialog_id), num5);
                } else {
                    i5 = size;
                    fv6Var = fv6Var2;
                }
                message4.unread = num5.intValue() < message4.id;
            }
            i14++;
            size = i5;
            fv6Var2 = fv6Var;
        }
        final int i15 = size;
        final fv6 fv6Var6 = fv6Var2;
        final at7 messagesStorage = kq7Var2.getMessagesStorage();
        final TLRPC.messages_Dialogs messages_dialogs3 = kq7Var2.l2;
        final TLRPC.Message message5 = message2;
        messagesStorage.a.b(new Runnable(messages_dialogs3, size2, i, i2, i3, i4, message5, i15, fv6Var6, fv6Var3) { // from class: br7
            public final /* synthetic */ TLRPC.messages_Dialogs b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int h;
            public final /* synthetic */ TLRPC.Message n;
            public final /* synthetic */ fv6 r;
            public final /* synthetic */ fv6 s;

            {
                this.r = fv6Var6;
                this.s = fv6Var3;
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
                at7 at7Var = at7.this;
                final TLRPC.messages_Dialogs messages_dialogs4 = this.b;
                int i16 = this.c;
                int i17 = this.d;
                final int i18 = this.e;
                final int i19 = this.f;
                final int i20 = this.h;
                TLRPC.Message message6 = this.n;
                fv6 fv6Var7 = this.r;
                final fv6 fv6Var8 = this.s;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = messages_dialogs4.dialogs.size() - i16;
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    int i21 = i16;
                    while (i21 < messages_dialogs4.dialogs.size()) {
                        arrayList6.add(Long.valueOf(messages_dialogs4.dialogs.get(i21).id));
                        i21++;
                        fv6Var7 = fv6Var7;
                    }
                    final fv6 fv6Var9 = fv6Var7;
                    int i22 = 0;
                    SQLiteCursor queryFinalized = at7Var.b.queryFinalized("SELECT did, pinned FROM dialogs WHERE 1", new Object[0]);
                    int i23 = 0;
                    while (queryFinalized.next()) {
                        try {
                            TLRPC.Message message7 = message6;
                            long longValue = queryFinalized.longValue(i22);
                            int i24 = i17;
                            int intValue = queryFinalized.intValue(1);
                            if (!dm3.B(longValue)) {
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
                                at7Var.p(e, z2);
                                SQLiteDatabase sQLiteDatabase2 = at7Var.b;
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
                                sQLiteDatabase = at7Var.b;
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
                            sQLiteDatabase = at7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    int i25 = i17;
                    TLRPC.Message message8 = message6;
                    Collections.sort(arrayList5, new ym4(longSparseIntArray, (byte) 2));
                    while (arrayList5.size() < size4) {
                        arrayList5.add(0, 0L);
                    }
                    queryFinalized.dispose();
                    String str = "(" + TextUtils.join(",", arrayList4) + ")";
                    at7Var.b.beginTransaction();
                    at7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM dialogs WHERE did IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM polls_v2 WHERE 1").stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM widget_state WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM widget_heights WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM media_v4 WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM messages_holes WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid IN " + str).stepThis().dispose();
                    at7Var.b.commitTransaction();
                    int i26 = 0;
                    while (i26 < size4) {
                        TLRPC.Dialog dialog2 = messages_dialogs4.dialogs.get(i16 + i26);
                        if (!(dialog2 instanceof TLRPC.TL_dialog) || dialog2.pinned) {
                            int indexOf = arrayList5.indexOf(Long.valueOf(dialog2.id));
                            int indexOf2 = arrayList6.indexOf(Long.valueOf(dialog2.id));
                            if (indexOf == -1 || indexOf2 == -1) {
                                arrayList3 = arrayList6;
                            } else if (indexOf == indexOf2) {
                                arrayList3 = arrayList6;
                                int i27 = longSparseIntArray.get(dialog2.id, -1);
                                if (i27 != -1) {
                                    dialog2.pinnedNum = i27;
                                }
                            } else {
                                arrayList3 = arrayList6;
                                int i28 = longSparseIntArray.get(((Long) arrayList5.get(indexOf2)).longValue(), -1);
                                if (i28 != -1) {
                                    dialog2.pinnedNum = i28;
                                }
                            }
                            if (dialog2.pinnedNum == 0) {
                                dialog2.pinnedNum = (size4 - i26) + i23;
                            }
                        } else {
                            arrayList3 = arrayList6;
                        }
                        i26++;
                        arrayList6 = arrayList3;
                    }
                    at7Var.j1(messages_dialogs4, 0);
                    at7Var.G1(i25, i18, i19, i20);
                    int m = at7Var.getUserConfig().m(0) + messages_dialogs4.dialogs.size();
                    int i29 = message8.id;
                    int i30 = message8.date;
                    TLRPC.Peer peer2 = message8.peer_id;
                    long j11 = peer2.channel_id;
                    if (j11 != 0) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= messages_dialogs4.chats.size()) {
                                j10 = 0;
                                break;
                            }
                            TLRPC.Chat chat6 = messages_dialogs4.chats.get(i31);
                            if (chat6.id == j11) {
                                j10 = chat6.access_hash;
                                break;
                            }
                            i31++;
                        }
                        j7 = j11;
                        j8 = j10;
                        j5 = 0;
                        j6 = 0;
                    } else {
                        long j12 = peer2.chat_id;
                        if (j12 != 0) {
                            int i32 = 0;
                            while (true) {
                                if (i32 >= messages_dialogs4.chats.size()) {
                                    j9 = 0;
                                    break;
                                }
                                TLRPC.Chat chat7 = messages_dialogs4.chats.get(i32);
                                if (chat7.id == j12) {
                                    j9 = chat7.access_hash;
                                    break;
                                }
                                i32++;
                            }
                            j6 = j12;
                            j8 = j9;
                            j5 = 0;
                            j7 = 0;
                        } else {
                            long j13 = peer2.user_id;
                            if (j13 != 0) {
                                for (int i33 = 0; i33 < messages_dialogs4.users.size(); i33++) {
                                    TLRPC.User user3 = messages_dialogs4.users.get(i33);
                                    if (user3.id == j13) {
                                        j5 = j13;
                                        j8 = user3.access_hash;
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
                        at7Var.getUserConfig().w(i37, i35, i36, j5, j6, j7, j8);
                        at7Var.getUserConfig().y(i37, m);
                        i34 = i37 + 1;
                        i29 = i35;
                        i30 = i36;
                    }
                    at7Var.getUserConfig().w = false;
                    at7Var.getUserConfig().u(false);
                    final kq7 messagesController = at7Var.getMessagesController();
                    messagesController.getClass();
                    Utilities.d.b(new Runnable() { // from class: uo7
                        @Override // java.lang.Runnable
                        public final void run() {
                            kq7 kq7Var3 = kq7.this;
                            kq7Var3.d2 = false;
                            kq7Var3.getMessagesStorage().O1(i18);
                            kq7Var3.getMessagesStorage().N1(i19);
                            kq7Var3.getMessagesStorage().P1(i20);
                            kq7Var3.Z0();
                            an.h3(new qb7(kq7Var3, messages_dialogs4, fv6Var9, fv6Var8, (byte) 7));
                        }
                    });
                    SQLiteDatabase sQLiteDatabase3 = at7Var.b;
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
        kq7Var2.k2 = null;
        kq7Var2.l2 = null;
    }

    public final void H5(boolean z) {
        if (this.L0.isEmpty()) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.L0.size(); i++) {
                ((qp7) this.L0.get(i)).p = false;
            }
        } else {
            if (!((qp7) this.L0.get(0)).d()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= this.L0.size()) {
                        break;
                    }
                    if (((qp7) this.L0.get(i2)).d()) {
                        this.L0.add(0, (qp7) this.L0.remove(i2));
                        break;
                    }
                    i2++;
                }
            }
            v3();
        }
        getMessagesStorage().D1();
        getNotificationCenter().k(e38.P2, new Object[0]);
        S1().x.b();
    }

    public final void I(TLRPC.Chat chat, TLRPC.User user, yp7 yp7Var) {
        TLRPC.ChatParticipant chatParticipant;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        if (chat.megagroup || yg2.T(chat)) {
            vyc vycVar = new vyc();
            vycVar.channel = j1(chat.id);
            vycVar.participant = r1(user);
            getConnectionsManager().sendRequest(vycVar, new lk5(yp7Var, (byte) 11));
            return;
        }
        TLRPC.ChatFull P0 = P0(chat.id);
        if (P0 == null) {
            yp7Var.a(false, null, null);
            return;
        }
        TLRPC.ChatParticipants chatParticipants = P0.participants;
        if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant != null && chatParticipant.user_id == user.id) {
                    break;
                }
            }
        }
        chatParticipant = null;
        boolean z = chatParticipant != null;
        TLRPC.ChatParticipants chatParticipants2 = P0.participants;
        yp7Var.a(z, (chatParticipants2 == null || chatParticipants2.admin_id != user.id) ? null : uh2.m0(true), null);
    }

    public final vj1 I0() {
        vj1 vj1Var = this.n0;
        if (vj1Var != null) {
            return vj1Var;
        }
        synchronized (D5[this.currentAccount]) {
            vj1 vj1Var2 = this.n0;
            if (vj1Var2 != null) {
                return vj1Var2;
            }
            vj1 vj1Var3 = new vj1(this.currentAccount);
            this.n0 = vj1Var3;
            return vj1Var3;
        }
    }

    public final String I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
            Set set = this.Q3;
            if ((set == null || !set.contains(restrictionReason.reason)) && !"sensitive".equals(restrictionReason.reason)) {
                if (!"all".equals(restrictionReason.platform)) {
                    if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                        a.t();
                        if (!a41.a()) {
                        }
                    }
                    if (!"android-all".equals(restrictionReason.platform)) {
                    }
                }
                return restrictionReason.text;
            }
        }
        return null;
    }

    public final boolean I2(long j) {
        return j > 0 ? U2(c2(j)) : q2(O0(Long.valueOf(-j)));
    }

    public final void I3(qp7 qp7Var, ArrayList arrayList) {
        if (!this.S || qp7Var == null || qp7Var.d() || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(50, arrayList.size());
        long j = 1;
        for (int i = 0; i < min; i++) {
            j = (j * 31) + ((TLRPC.Dialog) arrayList.get(i)).id;
        }
        int i2 = qp7Var.a;
        SparseArray sparseArray = this.T;
        Long l = (Long) sparseArray.get(i2);
        if (l == null || l.longValue() != j) {
            sparseArray.put(qp7Var.a, Long.valueOf(j));
            ArrayList arrayList2 = new ArrayList(min);
            for (int i3 = 0; i3 < min; i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                arrayList2.add(new Pair(Long.valueOf(dialog.id), Integer.valueOf(dialog.last_message_date)));
            }
            at7 messagesStorage = getMessagesStorage();
            int i4 = qp7Var.a;
            messagesStorage.getClass();
            if (arrayList2.isEmpty()) {
                return;
            }
            messagesStorage.a.b(new jr7(messagesStorage, i4, arrayList2, (byte) 3));
        }
    }

    public final boolean I4(long j) {
        if (j == 0 || !an.S1()) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.v4;
        Integer num = (Integer) hashMap.get(valueOf);
        if (num != null) {
            hashMap.put(Long.valueOf(j), Integer.valueOf(num.intValue() + 1));
            return true;
        }
        if (!w2((TLRPC.Dialog) this.W.f(j))) {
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
        fv6 fv6Var = new fv6();
        fv6 fv6Var2 = new fv6();
        Iterator it3 = this.b0.entrySet().iterator();
        while (true) {
            int i4 = 1;
            if (!it3.hasNext()) {
                this.h0 = fv6Var.m();
                an.h3(new ep7(this, fv6Var, fv6Var2, (byte) 1));
                return;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Long l = (Long) entry.getKey();
            boolean B = dm3.B(l.longValue());
            Iterator it4 = ((ConcurrentHashMap) entry.getValue()).entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it4.next();
                Integer num = (Integer) entry2.getKey();
                ArrayList arrayList = (ArrayList) entry2.getValue();
                fv6 fv6Var3 = new fv6();
                fv6 fv6Var4 = new fv6();
                fv6Var.k(l.longValue(), fv6Var3);
                fv6Var2.k(l.longValue(), fv6Var4);
                if (l.longValue() > 0 || B || arrayList.size() == i4) {
                    it = it3;
                    it2 = it4;
                    cq7 cq7Var = (cq7) arrayList.get(0);
                    TLRPC.User b2 = b2(Long.valueOf(cq7Var.b));
                    if (b2 == null) {
                        it3 = it;
                        it4 = it2;
                        i4 = 1;
                    } else {
                        boolean z = l.longValue() < 0 && !B;
                        TLRPC.SendMessageAction sendMessageAction = cq7Var.c;
                        if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordAudioAction) {
                            str = z ? qo6.a0("IsRecordingAudio", null, 2131748741, d2(b2)) : qo6.M0(2131745915, null);
                            i = 1;
                        } else {
                            if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordRoundAction) {
                                str = z ? qo6.a0("IsRecordingRound", null, 2131748740, d2(b2)) : qo6.M0(2131745914, null);
                            } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadRoundAction) {
                                str = z ? qo6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : qo6.M0(2131745131, null);
                            } else {
                                if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadAudioAction) {
                                    a03 = z ? qo6.a0("IsSendingAudio", null, 2131748736, d2(b2)) : qo6.M0(2131745138, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadVideoAction) {
                                    a03 = z ? qo6.a0("IsSendingVideo", null, 2131748732, d2(b2)) : qo6.M0(2131745131, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageRecordVideoAction) {
                                    a03 = z ? qo6.a0("IsRecordingVideo", null, 2131748739, d2(b2)) : qo6.M0(2131745911, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadDocumentAction) {
                                    a03 = z ? qo6.a0("IsSendingFile", null, 2131748735, d2(b2)) : qo6.M0(2131745137, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageUploadPhotoAction) {
                                    a03 = z ? qo6.a0("IsSendingPhoto", null, 2131748733, d2(b2)) : qo6.M0(2131745134, null);
                                } else if (sendMessageAction instanceof TLRPC.TL_sendMessageGamePlayAction) {
                                    i = 3;
                                    str = z ? qo6.a0("IsSendingGame", null, 2131748734, d2(b2)) : qo6.M0(2131745136, null);
                                } else {
                                    if (sendMessageAction instanceof TLRPC.TL_sendMessageGeoLocationAction) {
                                        a0 = z ? qo6.a0("IsSelectingLocation", null, 2131748737, d2(b2)) : qo6.M0(2131745202, null);
                                    } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseContactAction) {
                                        a0 = z ? qo6.a0("IsSelectingContact", null, 2131748738, d2(b2)) : qo6.M0(2131745203, null);
                                    } else {
                                        if (sendMessageAction instanceof TLRPC.TL_sendMessageEmojiInteractionSeen) {
                                            String str2 = ((TLRPC.TL_sendMessageEmojiInteractionSeen) sendMessageAction).emoticon;
                                            a02 = z ? qo6.a0("IsEnjoyngAnimations", null, 2131748742, d2(b2), str2) : qo6.a0("EnjoyngAnimations", null, 2131751048, str2);
                                        } else if (sendMessageAction instanceof TLRPC.TL_sendMessageChooseStickerAction) {
                                            a02 = z ? qo6.a0("IsChoosingSticker", null, 2131748743, d2(b2)) : qo6.M0(2131752029, null);
                                        } else {
                                            a0 = z ? qo6.a0("IsTypingGroup", null, 2131748730, d2(b2)) : qo6.M0(2131743367, null);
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
                        TLRPC.User b22 = b2(Long.valueOf(((cq7) obj).b));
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
                            a04 = qo6.a0("IsTypingGroup", null, 2131748730, sb.toString());
                        } else if (arrayList.size() > 2) {
                            try {
                                a04 = String.format(qo6.J0(arrayList.size() - 2, "AndMoreTypingGroup"), sb.toString(), Integer.valueOf(arrayList.size() - 2));
                            } catch (Exception unused) {
                                a04 = "LOC_ERR: AndMoreTypingGroup";
                            }
                        } else {
                            a04 = qo6.a0("AreTypingGroup", null, 2131754074, sb.toString());
                        }
                        str = a04;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        str = null;
                    }
                }
                if (str != null) {
                    Paint paint = ord.D0;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setTypeface(an.o());
                        paint.setTextSize(an.M(14.0f));
                    }
                    fv6Var3.k(num.intValue(), p24.m(str, paint.getFontMetricsInt(), false, null, 0));
                    fv6Var4.k(num.intValue(), Integer.valueOf(i2));
                }
                it3 = it;
                it4 = it2;
                i4 = 1;
            }
        }
    }

    public final void J(TLRPC.Dialog dialog, TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (dm3.B(dialog.id)) {
            return;
        }
        long j2 = dialog.id;
        fv6 fv6Var = this.Z0;
        if (fv6Var.h(j2) < 0) {
            u6d u6dVar = new u6d();
            if (inputPeer == null) {
                inputPeer = n1(dialog.id);
            }
            u6dVar.peer = inputPeer;
            u6dVar.limit = 1;
            fv6Var.k(dialog.id, Boolean.TRUE);
            if (a41.a) {
                g19.r(dialog.id, new StringBuilder("checkLastDialogMessage for "));
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(u6dVar.peer.getObjectSize() + 60);
                } catch (Exception e) {
                    nativeByteBuffer = null;
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(14);
                    nativeByteBuffer.writeInt64(dialog.id);
                    nativeByteBuffer.writeInt32(dialog.top_message);
                    nativeByteBuffer.writeInt32(dialog.read_inbox_max_id);
                    nativeByteBuffer.writeInt32(dialog.read_outbox_max_id);
                    nativeByteBuffer.writeInt32(dialog.unread_count);
                    nativeByteBuffer.writeInt32(dialog.last_message_date);
                    nativeByteBuffer.writeInt32(dialog.pts);
                    nativeByteBuffer.writeInt32(dialog.flags);
                    nativeByteBuffer.writeBool(dialog.pinned);
                    nativeByteBuffer.writeInt32(dialog.pinnedNum);
                    nativeByteBuffer.writeInt32(dialog.unread_mentions_count);
                    nativeByteBuffer.writeBool(dialog.unread_mark);
                    nativeByteBuffer.writeInt32(dialog.folder_id);
                    u6dVar.peer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    mk4.g(exc, true);
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(u6dVar, new zl7((Object) this, (Object) dialog, j, (byte) 12));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(u6dVar, new zl7((Object) this, (Object) dialog, j, (byte) 12));
        }
    }

    public final int J0() {
        boolean p = getUserConfig().p();
        ft ftVar = this.r4;
        return (p ? ftVar.y1 : ftVar.x1).f();
    }

    public final iba J1() {
        iba ibaVar = this.k0;
        if (ibaVar != null) {
            return ibaVar;
        }
        synchronized (D5[this.currentAccount]) {
            iba ibaVar2 = this.k0;
            if (ibaVar2 != null) {
                return ibaVar2;
            }
            iba ibaVar3 = new iba(this.currentAccount);
            this.k0 = ibaVar3;
            return ibaVar3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J4(vh7 vh7Var) {
        if (vh7Var == null) {
            return;
        }
        at7 messagesStorage = getMessagesStorage();
        long E0 = vh7.E0(vh7Var.k);
        int T0 = vh7Var.T0();
        messagesStorage.getClass();
        fv6 fv6Var = new fv6(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(T0));
        fv6Var.k(E0, arrayList);
        Object[] objArr = 0;
        messagesStorage.K(new pn7((Object) messagesStorage, (Object) fv6Var, false, (byte) 2));
        t1d t1dVar = new t1d();
        t1dVar.peer = n1(vh7.E0(vh7Var.k));
        TLRPC.Message message = vh7Var.k;
        t1dVar.receiver_id = s1(message != null ? message.ephemeralReceiverBotId : 0L);
        t1dVar.id = vh7Var.T0();
        getConnectionsManager().sendRequestTyped(t1dVar, new js0(objArr == true ? 1 : 0));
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
                vh7 vh7Var = (vh7) obj;
                if (vh7Var.B3() && !arrayList2.contains(Long.valueOf(vh7Var.k.from_id.user_id))) {
                    arrayList2.add(Long.valueOf(vh7Var.k.from_id.user_id));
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
                        if (arrayList2.contains(Long.valueOf(((cq7) arrayList4.get(i2)).b))) {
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
        bq7 bq7Var;
        if (getUserConfig().f() != null) {
            if (!this.Z4 && ((bq7Var = this.K3) == null || bq7Var.g() || z)) {
                this.Z4 = true;
                w2d w2dVar = new w2d();
                bq7 bq7Var2 = this.K3;
                w2dVar.hash = bq7Var2 != null ? bq7Var2.b : 0;
                if (bq7Var2 != null && bq7Var2.g()) {
                    w2dVar.hash = 0;
                }
                getConnectionsManager().sendRequest(w2dVar, new ok7(this, (byte) 19));
            }
            if (this.a5) {
                return;
            }
            bq7 bq7Var3 = this.L3;
            if (bq7Var3 == null || bq7Var3.g() || z) {
                this.a5 = true;
                x2d x2dVar = new x2d();
                bq7 bq7Var4 = this.L3;
                x2dVar.hash = bq7Var4 != null ? bq7Var4.b : 0;
                if (bq7Var4 != null && bq7Var4.g()) {
                    x2dVar.hash = 0;
                }
                getConnectionsManager().sendRequest(x2dVar, new ok7(this, (byte) 20));
            }
        }
    }

    public final void K0(long j) {
        L0(j, 0, 0L, null);
    }

    public final eq7 K1() {
        eq7 eq7Var = this.r5;
        if (eq7Var != null) {
            return eq7Var;
        }
        eq7 eq7Var2 = new eq7(this.currentAccount);
        this.r5 = eq7Var2;
        return eq7Var2;
    }

    public final boolean K2(long j, boolean z) {
        TLRPC.Dialog dialog = this.v2;
        if (dialog == null || dialog.id != j) {
            return false;
        }
        return !z || this.w2;
    }

    public final boolean K3() {
        String str = this.r4.u0.f;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1609594047) {
                if (hashCode != -318452137) {
                    if (hashCode == 270940796) {
                        str.equals("disabled");
                        return false;
                    }
                } else if (str.equals("premium")) {
                    return getUserConfig().p();
                }
            } else if (str.equals("enabled")) {
                return true;
            }
        }
        return false;
    }

    public final boolean K4() {
        String str = this.r4.s0.f;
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
        fv6 fv6Var = (fv6) this.v1.f(j);
        if (fv6Var != null && (channelParticipant = (TLRPC.ChannelParticipant) fv6Var.f(j2)) != null) {
            channelParticipant.rank = str2;
        }
        TLRPC.ChatFull P0 = P0(j);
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
        e38.f(this.currentAccount).k(2, 0);
        e38.f(this.currentAccount).k(e38.d4, Long.valueOf(j), Long.valueOf(j2), str2);
        at7 b0 = at7.b0(this.currentAccount);
        b0.a.b(new dr7(b0, -j, j2, str2, (byte) 0));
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
            this.t2 = getConnectionsManager().sendRequest(new z2d(), new fj((Object) this, i, (Object) string, (Object) string2, (byte) 6));
            if (z2) {
                this.x2 = 0L;
                this.B2 = null;
                this.r2 = getConnectionsManager().getCurrentTime() + 3600;
                g1().edit().putLong("proxy_dialog", this.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", this.r2).commit();
                an.h3(new xn7(this, (byte) 18));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(final long j, final int i, long j2, TLRPC.InputChannel inputChannel) {
        int i2;
        int i3;
        TLRPC.InputChannel inputChannel2;
        NativeByteBuffer nativeByteBuffer;
        final long j3 = j2;
        if (c4b.n(this.currentAccount).a || ((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue()) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        Object[] objArr = 0;
        byte b = 3;
        byte b2 = 1;
        if (i != 1) {
            int i4 = longSparseIntArray.get(j);
            byte b3 = 2;
            if (i4 == 0) {
                i4 = getMessagesStorage().P(j);
                if (i4 != 0) {
                    this.U0.put(j, i4);
                } else if (i == 2 || i == 3) {
                    an.h3(new bl7(this, j, b2));
                    return;
                }
            }
            if (i4 == 0) {
                an.h3(new bl7(this, j, b3));
                return;
            } else {
                i2 = 100;
                i3 = i4;
            }
        } else if (longSparseIntArray.get(j) != 0) {
            an.h3(new bl7(this, j, objArr == true ? 1 : 0));
            return;
        } else {
            i3 = 1;
            i2 = 1;
        }
        if (inputChannel == null) {
            TLRPC.Chat O0 = O0(Long.valueOf(j));
            if (O0 == null && (O0 = getMessagesStorage().R(j)) != null) {
                h4(O0, true);
            }
            inputChannel2 = k1(O0);
        } else {
            inputChannel2 = inputChannel;
        }
        if (inputChannel2.access_hash == 0) {
            if (j3 != 0) {
                getMessagesStorage().v1(j3);
            }
            an.h3(new bl7(this, j, b));
            return;
        }
        if (j3 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(inputChannel2.getObjectSize() + 16);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(25);
                nativeByteBuffer.writeInt64(j);
                nativeByteBuffer.writeInt32(i);
                inputChannel2.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                mk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j3 = getMessagesStorage().B(nativeByteBuffer);
                this.V0.k(j, Boolean.TRUE);
                hjd hjdVar = new hjd();
                hjdVar.channel = inputChannel2;
                hjdVar.filter = new TLRPC.TL_channelMessagesFilterEmpty();
                hjdVar.pts = i3;
                hjdVar.limit = i2;
                hjdVar.force = i != 3;
                if (a41.a) {
                }
                getConnectionsManager().sendRequest(hjdVar, new RequestDelegate() { // from class: cl7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        TLRPC.Chat chat;
                        kq7 kq7Var = kq7.this;
                        long j4 = j;
                        long j5 = j3;
                        if (tLObject == null) {
                            if (tL_error != null) {
                                an.h3(new nm7(kq7Var, tL_error, j4, (byte) 0));
                                kq7Var.V0.e(j4);
                                if (j5 != 0) {
                                    kq7Var.getMessagesStorage().v1(j5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) tLObject;
                        fv6 fv6Var = new fv6();
                        int i5 = 0;
                        for (int i6 = 0; i6 < updates_channeldifference.users.size(); i6++) {
                            TLRPC.User user = updates_channeldifference.users.get(i6);
                            fv6Var.k(user.id, user);
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= updates_channeldifference.chats.size()) {
                                chat = null;
                                break;
                            }
                            chat = updates_channeldifference.chats.get(i7);
                            if (chat.id == j4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        TLRPC.Chat chat2 = chat;
                        ArrayList arrayList = new ArrayList();
                        if (!updates_channeldifference.other_updates.isEmpty()) {
                            while (i5 < updates_channeldifference.other_updates.size()) {
                                x9c x9cVar = updates_channeldifference.other_updates.get(i5);
                                if (x9cVar instanceof scc) {
                                    arrayList.add((scc) x9cVar);
                                    updates_channeldifference.other_updates.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                        }
                        kq7Var.getMessagesStorage().r1(updates_channeldifference.users, updates_channeldifference.chats, true, true);
                        an.h3(new xd7(kq7Var, updates_channeldifference, (byte) 13));
                        kq7Var.getMessagesStorage().a.b(new gl7(kq7Var, arrayList, j4, updates_channeldifference, chat2, fv6Var, i, j5));
                    }
                });
            }
            j3 = getMessagesStorage().B(nativeByteBuffer);
        }
        this.V0.k(j, Boolean.TRUE);
        hjd hjdVar2 = new hjd();
        hjdVar2.channel = inputChannel2;
        hjdVar2.filter = new TLRPC.TL_channelMessagesFilterEmpty();
        hjdVar2.pts = i3;
        hjdVar2.limit = i2;
        hjdVar2.force = i != 3;
        if (a41.a) {
            mk4.b("start getChannelDifference with pts = " + i3 + " channelId = " + j);
        }
        getConnectionsManager().sendRequest(hjdVar2, new RequestDelegate() { // from class: cl7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Chat chat;
                kq7 kq7Var = kq7.this;
                long j4 = j;
                long j5 = j3;
                if (tLObject == null) {
                    if (tL_error != null) {
                        an.h3(new nm7(kq7Var, tL_error, j4, (byte) 0));
                        kq7Var.V0.e(j4);
                        if (j5 != 0) {
                            kq7Var.getMessagesStorage().v1(j5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) tLObject;
                fv6 fv6Var = new fv6();
                int i5 = 0;
                for (int i6 = 0; i6 < updates_channeldifference.users.size(); i6++) {
                    TLRPC.User user = updates_channeldifference.users.get(i6);
                    fv6Var.k(user.id, user);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= updates_channeldifference.chats.size()) {
                        chat = null;
                        break;
                    }
                    chat = updates_channeldifference.chats.get(i7);
                    if (chat.id == j4) {
                        break;
                    } else {
                        i7++;
                    }
                }
                TLRPC.Chat chat2 = chat;
                ArrayList arrayList = new ArrayList();
                if (!updates_channeldifference.other_updates.isEmpty()) {
                    while (i5 < updates_channeldifference.other_updates.size()) {
                        x9c x9cVar = updates_channeldifference.other_updates.get(i5);
                        if (x9cVar instanceof scc) {
                            arrayList.add((scc) x9cVar);
                            updates_channeldifference.other_updates.remove(i5);
                            i5--;
                        }
                        i5++;
                    }
                }
                kq7Var.getMessagesStorage().r1(updates_channeldifference.users, updates_channeldifference.chats, true, true);
                an.h3(new xd7(kq7Var, updates_channeldifference, (byte) 13));
                kq7Var.getMessagesStorage().a.b(new gl7(kq7Var, arrayList, j4, updates_channeldifference, chat2, fv6Var, i, j5));
            }
        });
    }

    public final TLRPC.TL_messages_savedReactionsTags L1(long j, boolean z) {
        HashSet hashSet = this.X4;
        if (hashSet != null && hashSet.contains(Long.valueOf(j)) && !z) {
            fv6 fv6Var = this.Y4;
            if (fv6Var == null) {
                return null;
            }
            return (TLRPC.TL_messages_savedReactionsTags) fv6Var.f(j);
        }
        HashSet hashSet2 = this.X4;
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            this.X4 = hashSet2;
        }
        hashSet2.add(Long.valueOf(j));
        getMessagesStorage().a.b(new bl7(this, j, (byte) 9));
        return null;
    }

    public final boolean L2(int i, long j, boolean z) {
        Boolean bool = (Boolean) this.q5.get(j + "_" + i);
        return bool != null && bool.booleanValue() == z;
    }

    public final boolean L3() {
        return getUserConfig().p() || this.r4.v0.f;
    }

    public final void L4(Object obj, TLRPC.Document document) {
        if (obj == null || !vh7.E3(document, false)) {
            return;
        }
        nad nadVar = new nad();
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        nadVar.id = tL_inputDocument;
        tL_inputDocument.id = document.id;
        tL_inputDocument.access_hash = document.access_hash;
        byte[] bArr = document.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        nadVar.unsave = false;
        getConnectionsManager().sendRequest(nadVar, new qi5(this, obj, nadVar, (byte) 21));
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
        fv6 fv6Var = this.Y4;
        if (fv6Var == null) {
            return;
        }
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) fv6Var.f(j);
        long j3 = 0;
        if (tL_messages_savedReactionsTags == null) {
            if (j == 0) {
                return;
            }
            fv6 fv6Var2 = this.Y4;
            TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
            fv6Var2.k(j, tL_messages_savedReactionsTags2);
            tL_messages_savedReactionsTags = tL_messages_savedReactionsTags2;
        }
        Collections.sort(tL_messages_savedReactionsTags.tags, new cm6(this, (byte) 21));
        int i3 = 0;
        long j4 = 0;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 1;
            if (i4 >= tL_messages_savedReactionsTags.tags.size()) {
                tL_messages_savedReactionsTags.hash = j4;
                O4(j, tL_messages_savedReactionsTags);
                getNotificationCenter().k(e38.n3, Long.valueOf(j));
                return;
            }
            TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i4);
            if (tL_savedReactionTag.count <= 0) {
                j2 = j3;
                i = i4;
            } else {
                TLRPC.Reaction reaction = tL_savedReactionTag.reaction;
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
                            j4 = q57.s(j4, j5);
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
                        j4 = q57.s(j4, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                    }
                }
                if (j == j2 && (tL_savedReactionTag.flags & 1) != 0 && (str = tL_savedReactionTag.title) != null) {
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
                    j4 = q57.s(j4, j6);
                }
                j4 = q57.s(j4, tL_savedReactionTag.count);
            }
            i4 = i + 1;
            j3 = j2;
            i3 = 0;
        }
    }

    public final void M(long j, long j2, SparseBooleanArray sparseBooleanArray) {
        N(j, j2, sparseBooleanArray, false);
    }

    public final void M0(TLRPC.Chat chat, TLRPC.User user, qhe qheVar) {
        if (chat == null) {
            qheVar.a(null);
            return;
        }
        vyc vycVar = new vyc();
        vycVar.channel = j1(chat.id);
        vycVar.participant = r1(user);
        getConnectionsManager().sendRequest(vycVar, new sj1(qheVar, (byte) 1));
    }

    public final void M1() {
        L1(0L, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (a41.a() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M2(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.RestrictionReason restrictionReason = (TLRPC.RestrictionReason) arrayList.get(i);
                Set set = this.Q3;
                if (set == null || !set.contains(restrictionReason.reason)) {
                    if (!"all".equals(restrictionReason.platform)) {
                        if ("android".equals(restrictionReason.platform) || "android-ios".equals(restrictionReason.platform) || "ios-android".equals(restrictionReason.platform)) {
                            a.t();
                        }
                        if (!"android-all".equals(restrictionReason.platform)) {
                            continue;
                        }
                    }
                    if ("sensitive".equals(restrictionReason.reason)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M3(qp7 qp7Var) {
        for (int i = 0; i < 2; i++) {
            if (this.Q[i] == qp7Var) {
                o5(null);
                getNotificationCenter().k(e38.r, Boolean.TRUE);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M4(long j, TLRPC.PeerSettings peerSettings) {
        if (peerSettings == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.c4;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (peerSettings.business_bot_id != 0) {
            edit.putLong(qz6.m(j, "dialog_botid"), peerSettings.business_bot_id);
            edit.putString("dialog_boturl" + j, peerSettings.business_bot_manage_url);
            edit.putInt("dialog_botflags" + j, (peerSettings.business_bot_paused ? 1 : 0) + (peerSettings.business_bot_can_reply ? 2 : 0));
        } else {
            edit.remove("dialog_botid" + j).remove("dialog_boturl" + j).remove("dialog_botflags" + j);
        }
        edit.putLong(qz6.m(j, "dialog_bar_paying_"), peerSettings.charge_paid_message_stars);
        Object[] objArr = peerSettings.spam && j > 0 && !v2(j);
        boolean k4 = k4(edit, j, peerSettings.spam);
        int i = e38.S0;
        int i2 = e38.r;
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
        boolean z = peerSettings.flags == 0;
        if (a41.a) {
            StringBuilder o = g19.o(j, "peer settings loaded for ", " add = ");
            o.append(peerSettings.add_contact);
            o.append(" block = ");
            o.append(peerSettings.block_contact);
            o.append(" spam = ");
            o.append(peerSettings.report_spam);
            o.append(" share = ");
            o.append(peerSettings.share_contact);
            o.append(" geo = ");
            o.append(peerSettings.report_geo);
            o.append(" hide = ");
            o.append(z);
            o.append(" distance = ");
            o.append(peerSettings.geo_distance);
            o.append(" invite = ");
            o.append(peerSettings.invite_members);
            mk4.b(o.toString());
        }
        edit.putInt(qz6.m(j, "dialog_bar_vis3"), z ? 1 : 2);
        edit.putBoolean("dialog_bar_share" + j, peerSettings.share_contact);
        edit.putBoolean("dialog_bar_report" + j, peerSettings.report_spam);
        edit.putBoolean("dialog_bar_add" + j, peerSettings.add_contact);
        edit.putBoolean("dialog_bar_block" + j, peerSettings.block_contact);
        edit.putBoolean("dialog_bar_exception" + j, peerSettings.need_contacts_exception);
        edit.putBoolean("dialog_bar_location" + j, peerSettings.report_geo);
        edit.putBoolean("dialog_bar_archived" + j, peerSettings.autoarchived);
        edit.putBoolean("dialog_bar_invite" + j, peerSettings.invite_members);
        edit.putString("dialog_bar_chat_with_admin_title" + j, peerSettings.request_chat_title);
        edit.putBoolean("dialog_bar_chat_with_channel" + j, peerSettings.request_chat_broadcast);
        edit.putInt("dialog_bar_chat_with_date" + j, peerSettings.request_chat_date);
        if (sharedPreferences.getInt("dialog_bar_distance" + j, -1) != -2) {
            if ((peerSettings.flags & 64) != 0) {
                edit.putInt(qz6.m(j, "dialog_bar_distance"), peerSettings.geo_distance);
            } else {
                edit.remove("dialog_bar_distance" + j);
            }
        }
        if (j == getUserConfig().e()) {
            peerSettings.business_bot_id = 1271266957L;
            peerSettings.business_bot_manage_url = "https://telegram.org/";
        }
        edit.apply();
        this.l1.k(j, peerSettings);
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
        getMessagesStorage().a.b(new Runnable() { // from class: nk7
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
                kq7 kq7Var;
                int i;
                final long j3;
                long j4;
                int i2;
                final kq7 kq7Var2;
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
                kq7 kq7Var3 = kq7.this;
                String str5 = str3;
                final long j7 = j;
                String str6 = str4;
                try {
                    if (j6 == 0) {
                        try {
                            SQLiteDatabase sQLiteDatabase = kq7Var3.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            kq7Var = kq7Var3;
                            queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id, state FROM " + str5 + " WHERE message_id IN (" + ((Object) sb) + ") AND dialog_id = " + j7, new Object[0]);
                            i = 0;
                        } catch (SQLiteException e) {
                            e = e;
                            kq7Var = kq7Var3;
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
                        kq7Var = kq7Var3;
                        SQLiteDatabase sQLiteDatabase2 = kq7Var.getMessagesStorage().b;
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
                            SQLiteDatabase sQLiteDatabase3 = kq7Var.getMessagesStorage().b;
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
                        SQLiteDatabase sQLiteDatabase4 = kq7Var.getMessagesStorage().b;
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
                        kq7Var2 = kq7Var;
                        if (i722 != 0) {
                            i2 = i822;
                            im7 im7Var = new im7(kq7Var2, j3, j5, i2, arrayList, (byte) 1);
                            arrayList = arrayList;
                            j4 = j5;
                            an.h3(im7Var);
                        }
                    } else if (j6 == 0) {
                        k7d k7dVar = new k7d();
                        i4c i4cVar = new i4c();
                        kq7Var2 = kq7Var;
                        i4cVar.peer = kq7Var2.n1(j7);
                        k7dVar.peers.add(i4cVar);
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(kq7Var2.currentAccount);
                        final byte b = 3;
                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: hm7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b) {
                                    case 0:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new im7(kq7Var2, j7, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            an.h3(new yk7(kq7Var2, j7, j6, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new im7(kq7Var2, j7, j6, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new im7(kq7Var2, j7, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            anc ancVar = (anc) tLObject;
                                            an.h3(new im7(kq7Var2, j7, j6, ancVar.dialogs.size() != 0 ? ancVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new im7(kq7Var2, j7, j6, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        arrayList = arrayList;
                        j5 = j7;
                        j3 = j6;
                        connectionsManager.sendRequest(k7dVar, requestDelegate);
                    } else {
                        kq7Var2 = kq7Var;
                        if (kq7Var2.F2(j7)) {
                            y7d y7dVar = new y7d();
                            y7dVar.ids.add(kq7Var2.n1(j6));
                            y7dVar.parent_peer = kq7Var2.n1(j7);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(kq7Var2.currentAccount);
                            final byte b2 = 4;
                            RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: hm7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b2) {
                                        case 0:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new im7(kq7Var2, j7, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                an.h3(new yk7(kq7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new im7(kq7Var2, j7, j6, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new im7(kq7Var2, j7, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                anc ancVar = (anc) tLObject;
                                                an.h3(new im7(kq7Var2, j7, j6, ancVar.dialogs.size() != 0 ? ancVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new im7(kq7Var2, j7, j6, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager2.sendRequest(y7dVar, requestDelegate2);
                        } else {
                            r6d r6dVar = new r6d();
                            r6dVar.topics.add(Integer.valueOf((int) j6));
                            r6dVar.peer = kq7Var2.getMessagesController().n1(j7);
                            ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(kq7Var2.currentAccount);
                            final byte b3 = 5;
                            RequestDelegate requestDelegate3 = new RequestDelegate() { // from class: hm7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    switch (b3) {
                                        case 0:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new im7(kq7Var2, j7, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j6, arrayList, (byte) 3));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (tLObject != null) {
                                                an.h3(new yk7(kq7Var2, j7, j6, arrayList));
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new im7(kq7Var2, j7, j6, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                                an.h3(new im7(kq7Var2, j7, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j6, arrayList, (byte) 2));
                                                break;
                                            }
                                            break;
                                        case 4:
                                            if (tLObject != null) {
                                                anc ancVar = (anc) tLObject;
                                                an.h3(new im7(kq7Var2, j7, j6, ancVar.dialogs.size() != 0 ? ancVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                                an.h3(new im7(kq7Var2, j7, j6, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            arrayList = arrayList;
                            j5 = j7;
                            j3 = j6;
                            connectionsManager3.sendRequest(r6dVar, requestDelegate3);
                        }
                    }
                    j4 = j5;
                    i2 = i822;
                } else {
                    j3 = j6;
                    j4 = j7;
                    i2 = i822;
                    kq7Var2 = kq7Var;
                }
                if (z2) {
                    if (i922 == 0) {
                        if (i722 != 0) {
                            an.h3(new im7(kq7Var2, j3, j4, i2, arrayList, (byte) 0));
                            return;
                        }
                        return;
                    }
                    if (j6 == 0) {
                        k7d k7dVar2 = new k7d();
                        i4c i4cVar2 = new i4c();
                        i4cVar2.peer = kq7Var2.n1(j4);
                        k7dVar2.peers.add(i4cVar2);
                        final byte b4 = 0;
                        final kq7 kq7Var4 = kq7Var2;
                        final long j8 = j4;
                        ConnectionsManager.getInstance(kq7Var2.currentAccount).sendRequest(k7dVar2, new RequestDelegate() { // from class: hm7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new im7(kq7Var4, j8, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            an.h3(new yk7(kq7Var4, j8, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new im7(kq7Var4, j8, j3, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new im7(kq7Var4, j8, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            anc ancVar = (anc) tLObject;
                                            an.h3(new im7(kq7Var4, j8, j3, ancVar.dialogs.size() != 0 ? ancVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new im7(kq7Var4, j8, j3, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final long j9 = j4;
                    if (kq7Var2.F2(j9)) {
                        y7d y7dVar2 = new y7d();
                        y7dVar2.ids.add(kq7Var2.n1(j3));
                        y7dVar2.parent_peer = kq7Var2.n1(j9);
                        final kq7 kq7Var5 = kq7Var2;
                        final byte b5 = 1;
                        ConnectionsManager.getInstance(kq7Var2.currentAccount).sendRequest(y7dVar2, new RequestDelegate() { // from class: hm7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b5) {
                                    case 0:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new im7(kq7Var5, j9, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tLObject != null) {
                                            an.h3(new yk7(kq7Var5, j9, j3, arrayList));
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new im7(kq7Var5, j9, j3, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                            an.h3(new im7(kq7Var5, j9, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (tLObject != null) {
                                            anc ancVar = (anc) tLObject;
                                            an.h3(new im7(kq7Var5, j9, j3, ancVar.dialogs.size() != 0 ? ancVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                            an.h3(new im7(kq7Var5, j9, j3, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    r6d r6dVar2 = new r6d();
                    r6dVar2.topics.add(Integer.valueOf((int) j3));
                    r6dVar2.peer = kq7Var2.getMessagesController().n1(j9);
                    final kq7 kq7Var6 = kq7Var2;
                    final byte b6 = 2;
                    ConnectionsManager.getInstance(kq7Var2.currentAccount).sendRequest(r6dVar2, new RequestDelegate() { // from class: hm7
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (b6) {
                                case 0:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                                        an.h3(new im7(kq7Var6, j9, tL_messages_peerDialogs.dialogs.size() != 0 ? tL_messages_peerDialogs.dialogs.get(0).unread_poll_votes_count : 0, j3, arrayList, (byte) 3));
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tLObject != null) {
                                        an.h3(new yk7(kq7Var6, j9, j3, arrayList));
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                                        an.h3(new im7(kq7Var6, j9, j3, tL_messages_forumTopics.topics.size() != 0 ? tL_messages_forumTopics.topics.get(0).unread_poll_votes_count : 0, arrayList, (byte) 4));
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs2 = (TLRPC.TL_messages_peerDialogs) tLObject;
                                        an.h3(new im7(kq7Var6, j9, tL_messages_peerDialogs2.dialogs.size() != 0 ? tL_messages_peerDialogs2.dialogs.get(0).unread_reactions_count : 0, j3, arrayList, (byte) 2));
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (tLObject != null) {
                                        anc ancVar = (anc) tLObject;
                                        an.h3(new im7(kq7Var6, j9, j3, ancVar.dialogs.size() != 0 ? ancVar.dialogs.get(0).unread_reactions_count : 0, arrayList, (byte) 5));
                                        break;
                                    }
                                    break;
                                default:
                                    if (tLObject != null) {
                                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject;
                                        an.h3(new im7(kq7Var6, j9, j3, tL_messages_forumTopics2.topics.size() != 0 ? tL_messages_forumTopics2.topics.get(0).unread_reactions_count : 0, arrayList, (byte) 6));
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
    public final lp7 N0(long j) {
        lp7 lp7Var;
        qyc qycVar;
        if (this.W4 == null) {
            this.W4 = new HashMap();
        }
        boolean p = getUserConfig().p();
        if (this.W4.containsKey(Long.valueOf(j))) {
            lp7Var = (lp7) this.W4.get(Long.valueOf(j));
            if (lp7Var == null || lp7Var.a == p) {
                return lp7Var;
            }
        } else {
            lp7Var = null;
        }
        if (j > 0) {
            ixc ixcVar = new ixc();
            ixcVar.bot = s1(j);
            qycVar = ixcVar;
        } else {
            qyc qycVar2 = new qyc();
            if (j != 0) {
                qycVar2.channel = j1(-j);
            }
            qycVar = qycVar2;
        }
        this.W4.put(Long.valueOf(j), null);
        getConnectionsManager().sendRequest(qycVar, new e57(this, p, j, (byte) 1));
        return lp7Var;
    }

    public final String N1(TLRPC.Reaction reaction) {
        TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags;
        boolean z;
        fv6 fv6Var = this.Y4;
        if (fv6Var == null || (tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) fv6Var.f(0L)) == null) {
            return null;
        }
        for (int i = 0; i < tL_messages_savedReactionsTags.tags.size(); i++) {
            TLRPC.Reaction reaction2 = tL_messages_savedReactionsTags.tags.get(i).reaction;
            Paint paint = km9.T;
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
                return tL_messages_savedReactionsTags.tags.get(i).title;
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

    public final void N3(e eVar, TLRPC.User user, String str, int i, f31 f31Var, boolean z, boolean z2) {
        if (user == null) {
            return;
        }
        boolean[] zArr = {false};
        if (f31Var != null) {
            f31Var.b = new jp1(zArr, (byte) 6);
            f31Var.d();
        }
        TL_bots.BotInfo[] botInfoArr = {r1};
        lm7 lm7Var = new lm7(this, eVar, f31Var, zArr, user, str, z, z2, botInfoArr);
        q57 mediaDataController = getMediaDataController();
        long j = user.id;
        TL_bots.BotInfo botInfo = (TL_bots.BotInfo) mediaDataController.B1.get(j + "_" + j);
        if (user.bot_has_main_app) {
            lm7Var.run();
        } else {
            if (botInfo != null) {
                lm7Var.run();
                return;
            }
            q57 mediaDataController2 = getMediaDataController();
            long j2 = user.id;
            mediaDataController2.K0(j2, j2, false, i, new mm7(this, zArr, botInfoArr, user, i, lm7Var));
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
            String str2 = arrayList.get(i) instanceof TLRPC.TL_jsonString ? ((TLRPC.TL_jsonString) arrayList.get(i)).value : null;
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
                    case e38.S /* 30 */:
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

    public final boolean N5(long j, jm9 jm9Var, boolean z) {
        if (this.Y4 == null) {
            return false;
        }
        int i = 0;
        boolean z2 = false;
        while (i < 2) {
            long j2 = i == 0 ? 0L : j;
            if (i != 1 || j2 != 0) {
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.Y4.f(j2);
                if (tL_messages_savedReactionsTags == null) {
                    if (j2 != 0) {
                        fv6 fv6Var = this.Y4;
                        tL_messages_savedReactionsTags = new TLRPC.TL_messages_savedReactionsTags();
                        fv6Var.k(j2, tL_messages_savedReactionsTags);
                    }
                }
                int i2 = 0;
                boolean z3 = false;
                while (i2 < tL_messages_savedReactionsTags.tags.size()) {
                    TLRPC.TL_savedReactionTag tL_savedReactionTag = tL_messages_savedReactionsTags.tags.get(i2);
                    if (jm9Var.f(tL_savedReactionTag.reaction)) {
                        int i3 = tL_savedReactionTag.count;
                        int max = Math.max(0, (z ? 1 : -1) + i3);
                        tL_savedReactionTag.count = max;
                        if (max <= 0) {
                            tL_messages_savedReactionsTags.tags.remove(i2);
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
                    TLRPC.TL_savedReactionTag tL_savedReactionTag2 = new TLRPC.TL_savedReactionTag();
                    tL_savedReactionTag2.reaction = jm9Var.g();
                    tL_savedReactionTag2.count = 1;
                    tL_messages_savedReactionsTags.tags.add(tL_savedReactionTag2);
                    z2 = true;
                }
            }
            i++;
        }
        return z2;
    }

    public final void O() {
        b03 contactsController = getContactsController();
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
        Utilities.e.b(new gz2(contactsController, (byte) 4));
        MediaController.x().j();
        c58 notificationsController = getNotificationsController();
        notificationsController.w.clear();
        notificationsController.x.clear();
        notificationsController.U = false;
        byte b2 = 2;
        c58.o0.b(new q48(notificationsController, b2));
        wpa sendMessagesHelper = getSendMessagesHelper();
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
        sendMessagesHelper.K.o();
        tfa secretChatHelper = getSecretChatHelper();
        secretChatHelper.a.clear();
        secretChatHelper.e.clear();
        secretChatHelper.b.clear();
        secretChatHelper.c.clear();
        secretChatHelper.d.clear();
        secretChatHelper.f.clear();
        secretChatHelper.h.clear();
        secretChatHelper.n = false;
        lq6 locationController = getLocationController();
        locationController.M.clear();
        locationController.N.b();
        locationController.c.b();
        locationController.K.b();
        locationController.d.b();
        lq6.s();
        Utilities.d.b(new cq6(locationController, b2));
        q57 mediaDataController = getMediaDataController();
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
            Utilities.e.b(new w07(b3));
        }
        mediaDataController.e0.clear();
        mediaDataController.r1 = false;
        mediaDataController.q1 = false;
        mediaDataController.m1.clear();
        mediaDataController.n1.clear();
        mediaDataController.o1.clear();
        mediaDataController.p1.clear();
        an.h3(new p27(mediaDataController, (byte) 5));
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
            hf5.A(cVar.N);
            cVar.K.clear();
            cVar.R.clear();
            WalletEngine2 walletEngine2 = cVar.b;
            if (walletEngine2 != null) {
                walletEngine2.close();
                cVar.b = null;
                cVar.d = null;
            }
            me5 me5Var = cVar.o;
            if (me5Var != null) {
                me5Var.b();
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
            rf5 rf5Var = cVar.t;
            if (rf5Var != null) {
                rf5Var.h();
                cVar.t = null;
            }
            an.r(cVar.I);
            an.r(cVar.J);
            synchronized (c.class) {
                if (c.U[cVar.a] == cVar) {
                    c.U[cVar.a] = null;
                }
            }
        }
        int i4 = this.currentAccount;
        df5 df5Var = df5.y[i4];
        if (df5Var != null) {
            int i5 = df5Var.a;
            if (df5Var.e >= 0) {
                ConnectionsManager.getInstance(i5).cancelRequest(df5Var.e, true);
                df5Var.e = -1;
            }
            df5Var.b();
            an.r(df5Var.h);
            an.r(df5Var.i);
            df5Var.g = -1;
            df5Var.f = null;
            df5Var.r();
            df5Var.m = -1L;
            df5Var.j = 0;
            df5Var.l = false;
            df5Var.b = null;
            df5Var.c = 0L;
            df5Var.d = 0L;
            df5Var.k = 0;
            df5Var.v.clear();
            df5.m(i5).edit().clear().apply();
        }
        df5.m(i4).edit().clear().apply();
        npb npbVar = this.j0;
        if (npbVar != null) {
            npbVar.p();
        }
        ede edeVar = this.l0;
        if (edeVar != null) {
            edeVar.a();
        }
        Utilities.d.b(new y3b(c4b.n(this.currentAccount), b));
        this.s3 = false;
        zp3.J4[this.currentAccount] = false;
        this.c4.edit().clear().commit();
        this.e4.edit().putLong("lastGifLoadTime", 0L).putLong("lastStickersLoadTime", 0L).putLong("lastStickersLoadTimeMask", 0L).putLong("lastStickersLoadTimeFavs", 0L).commit();
        qz6.i(this.d4.edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("gifhint"), "reminderhint", "soundHint", "dcDomainName2", "webFileDatacenterId").remove("themehint").remove("showFiltersTooltip").remove("transcribeButtonPressed").commit();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("shortcut_widget", 0);
        SharedPreferences.Editor editor = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        AppWidgetManager appWidgetManager = null;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("account") && ((Integer) entry.getValue()).intValue() == this.currentAccount) {
                Integer z = Utilities.z(key);
                int intValue = z.intValue();
                if (editor == null) {
                    editor = sharedPreferences.edit();
                    appWidgetManager = AppWidgetManager.getInstance(a.b);
                }
                editor.putBoolean("deleted" + intValue, true);
                if (sharedPreferences.getInt(TeXSymbolParser.TYPE_ATTR + intValue, 0) == 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(z);
                } else {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(z);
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
        qp7[] qp7VarArr = this.Q;
        qp7VarArr[1] = null;
        qp7VarArr[0] = null;
        this.L0.clear();
        this.O0.clear();
        this.P0 = false;
        this.R0.clear();
        this.Q0 = false;
        this.f4 = false;
        Utilities.d.b(new xn7(this, (byte) 15));
        this.s0.clear();
        this.t0.clear();
        this.u0.clear();
        this.C0.clear();
        int i8 = 0;
        while (true) {
            fv6[] fv6VarArr = this.e0;
            if (i8 >= fv6VarArr.length) {
                break;
            }
            fv6 fv6Var = fv6VarArr[i8];
            if (fv6Var != null) {
                fv6Var.b();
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
        Utilities.d.b(new xn7(this, (byte) 16));
        if (this.V1 != null) {
            Utilities.d.a(this.V1);
            this.V1 = null;
        }
        h();
        an.h3(new xn7(this, (byte) 17));
    }

    public final TLRPC.Chat O0(Long l) {
        return (TLRPC.Chat) this.b.get(l);
    }

    public final TLRPC.TL_channels_sendAsPeers O1(long j) {
        return P1(j, false);
    }

    public final void O3(String str, final e eVar, final int i, final f31 f31Var) {
        TLRPC.Chat chat;
        TLRPC.User user;
        if (str == null || eVar == null) {
            return;
        }
        TLObject g2 = g2(str);
        if (g2 instanceof TLRPC.User) {
            user = (TLRPC.User) g2;
            if (!user.min) {
                chat = null;
            }
            user = null;
            chat = null;
        } else {
            if (g2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) g2;
                if (!chat2.min) {
                    chat = chat2;
                    user = null;
                }
            }
            user = null;
            chat = null;
        }
        if (user != null) {
            P3(user, null, eVar, i);
            return;
        }
        if (chat != null) {
            P3(null, chat, eVar, 1);
            return;
        }
        if (eVar.getParentActivity() != null) {
            final df[] dfVarArr = {new df(3, null, eVar.getParentActivity())};
            final boolean[] zArr = {false};
            getMessagesController().e2().a(str, null, new qhe() { // from class: km7
                @Override // qhe
                public final void a(Object obj) {
                    Long l = (Long) obj;
                    f31 f31Var2 = f31Var;
                    df[] dfVarArr2 = dfVarArr;
                    try {
                        if (f31Var2 != null) {
                            f31Var2.b();
                        } else {
                            dfVarArr2[0].dismiss();
                        }
                    } catch (Exception unused) {
                    }
                    dfVarArr2[0] = null;
                    e eVar2 = eVar;
                    eVar2.setVisibleDialog(null);
                    if (zArr[0]) {
                        return;
                    }
                    if (l != null) {
                        long longValue = l.longValue();
                        kq7 kq7Var = kq7.this;
                        if (longValue < 0) {
                            kq7Var.P3(null, kq7Var.O0(Long.valueOf(-l.longValue())), eVar2, 1);
                            return;
                        } else {
                            kq7Var.P3(kq7Var.b2(l), null, eVar2, i);
                            return;
                        }
                    }
                    if (eVar2.getParentActivity() != null) {
                        try {
                            if (eVar2 instanceof rx1) {
                                ((rx1) eVar2).ec();
                            }
                            x51.b0(eVar2).t(qo6.M0(2131747703, null), null).j();
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                }
            });
            if (f31Var == null) {
                an.i3(new rt6((Object) dfVarArr, (Object) zArr, (Object) eVar, (byte) 26), 500L);
            } else {
                f31Var.b = new jp1(zArr, (byte) 5);
                f31Var.d();
            }
        }
    }

    public final void O4(long j, TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags) {
        getMessagesStorage().a.b(new zo6((Object) this, j, (Object) tL_messages_savedReactionsTags, (byte) 8));
    }

    public final void O5() {
        byte b;
        long j;
        int i;
        long j2;
        long j3;
        byte b2;
        int i2;
        fv6 fv6Var;
        int i3;
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        G(false);
        ArrayList arrayList = this.P1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.N1;
        int size = arrayList2.size();
        int i5 = 0;
        while (true) {
            b = 1;
            if (i5 >= size) {
                break;
            }
            dq7 dq7Var = (dq7) arrayList2.get(i5);
            if (dq7Var.f <= elapsedRealtime) {
                P(dq7Var);
                arrayList2.remove(i5);
                this.O1.l(dq7Var.a);
                i5--;
                size--;
            }
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            dq7 dq7Var2 = (dq7) arrayList.get(i6);
            if (dq7Var2.f <= elapsedRealtime) {
                P(dq7Var2);
                arrayList.remove(i6);
                this.Q1.remove(dq7Var2.a + "_" + dq7Var2.b);
                i6 += -1;
                size2 += -1;
            }
            i6++;
        }
        c4b n = c4b.n(this.currentAccount);
        if (n.getUserConfig().o()) {
            e4b e4bVar = n.R;
            if (!e4bVar.c || !e4bVar.b.isEmpty()) {
                e4bVar.l();
            }
            if (n.x) {
                int currentTime = n.getConnectionsManager().getCurrentTime();
                if (!n.f.isEmpty() && !n.y && currentTime >= n.s && currentTime >= n.w) {
                    n.m();
                }
                TL_account.simBindState simbindstate = n.c;
                if (n.r() && n.e() && (i3 = simbindstate.next_check) != 0 && (simbindstate.flags & 256) != 0 && currentTime >= i3 && n.r != i3) {
                    n.r = i3;
                    n.D();
                    n.d("daily", true);
                }
            } else {
                n.x = true;
                an.h3(new w07((byte) 26));
                n.v("launch: " + f4b.e(a.b) + " primary=" + n.r() + " frozen=" + n.a + " state=" + c4b.g(n.c));
                if (n.r()) {
                    n.d("launch", n.a || n.p());
                } else {
                    TL_account.simBindState simbindstate2 = n.c;
                    if (n.getMessagesController().r4.C.f || n.a || (simbindstate2 != null && (simbindstate2.required || simbindstate2.restricted || simbindstate2.limited))) {
                        n.u(null);
                    }
                }
            }
        }
        if (n.a) {
            return;
        }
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
                    gvc gvcVar = new gvc();
                    gvcVar.offline = true;
                    this.I2 = getConnectionsManager().sendRequest(gvcVar, new ok7(this, (byte) 9));
                }
            } else if (a.K != 0 && Math.abs(a.K - System.currentTimeMillis()) > 1000 && this.J2 != 1 && (this.H2 == 0 || Math.abs(System.currentTimeMillis() - this.H2) >= 55000 || this.K2)) {
                this.J2 = (byte) 1;
                if (this.I2 != 0) {
                    getConnectionsManager().cancelRequest(this.I2, true);
                }
                gvc gvcVar2 = new gvc();
                gvcVar2.offline = false;
                this.I2 = getConnectionsManager().sendRequest(gvcVar2, new ok7(this, (byte) 8));
            }
            if (this.S0.m() != 0) {
                for (int i7 = 0; i7 < this.S0.m(); i7++) {
                    long j6 = this.S0.j(i7);
                    if (Math.abs(currentTimeMillis - this.T0.valueAt(i7)) >= 1500) {
                        if (a41.a) {
                            mk4.b("QUEUE CHANNEL " + j6 + " UPDATES WAIT TIMEOUT - CHECK QUEUE");
                        }
                        W3(0, j6);
                    }
                }
            }
            for (int i8 = 0; i8 < 3; i8++) {
                if (a2(i8) != 0 && Math.abs(currentTimeMillis - a2(i8)) >= 1500) {
                    if (a41.a) {
                        mk4.b(i8 + " QUEUE UPDATES WAIT TIMEOUT - CHECK QUEUE");
                    }
                    g4(i8, 0);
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
                    fv6Var = this.F0;
                    if (i9 >= m) {
                        break;
                    }
                    long j7 = fv6Var.j(i9);
                    e7d e7dVar = new e7d();
                    e7dVar.id = new ArrayList<>();
                    e7dVar.peer = n1(j7);
                    e7dVar.id = (ArrayList) this.F0.n(i9);
                    e7dVar.increment = i9 == 0;
                    getConnectionsManager().sendRequest(e7dVar, new zl7((Object) this, j7, (Object) e7dVar, (byte) 6));
                    i9++;
                    currentTime2 = currentTime2;
                    j4 = j4;
                }
                j = j4;
                i = currentTime2;
                fv6Var.b();
            } else {
                j = 1000;
                i = currentTime2;
            }
            if (this.H0 > 0) {
                an.h3(new il7(this, i, b3));
            }
        } else {
            j = 1000;
            i = currentTime2;
        }
        if (!this.f0.isEmpty()) {
            ArrayList arrayList3 = null;
            for (Map.Entry entry : this.f0.entrySet()) {
                if (((Integer) entry.getValue()).intValue() < i - 30) {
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
                an.h3(new sl7(this, (byte) 28));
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
                        longSparseIntArray.put(keyAt2, (int) (300 + elapsedRealtime2));
                    } else {
                        longSparseIntArray.delete(keyAt2);
                        i12--;
                    }
                    h7d h7dVar = new h7d();
                    h7dVar.peer = n1(-keyAt2);
                    getConnectionsManager().sendRequest(h7dVar, new el7(this, keyAt2, (byte) 11));
                }
                i12++;
            }
        }
        if (this.b0.isEmpty() && this.h0 == this.b0.size()) {
            j2 = currentTimeMillis;
            b2 = 1;
            j3 = 0;
        } else {
            ArrayList arrayList4 = new ArrayList(this.b0.keySet());
            int i13 = 0;
            byte b4 = 0;
            while (i13 < arrayList4.size()) {
                Long l = (Long) arrayList4.get(i13);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b0.get(l);
                if (concurrentHashMap != null) {
                    ArrayList arrayList5 = new ArrayList(concurrentHashMap.keySet());
                    int i14 = i4;
                    while (i14 < arrayList5.size()) {
                        Integer num = (Integer) arrayList5.get(i14);
                        ArrayList arrayList6 = (ArrayList) concurrentHashMap.get(num);
                        long j8 = j5;
                        if (arrayList6 != null) {
                            int i15 = i4;
                            while (i15 < arrayList6.size()) {
                                cq7 cq7Var = (cq7) arrayList6.get(i15);
                                byte b5 = b;
                                int i16 = i14;
                                long j9 = currentTimeMillis;
                                if (cq7Var.a + (cq7Var.c instanceof TLRPC.TL_sendMessageGamePlayAction ? 30000 : 5900) < j9) {
                                    arrayList6.remove(cq7Var);
                                    i15--;
                                    b4 = b5;
                                }
                                i15++;
                                b = b5;
                                i14 = i16;
                                currentTimeMillis = j9;
                            }
                        }
                        long j10 = currentTimeMillis;
                        byte b6 = b;
                        int i17 = i14;
                        if (arrayList6 == null || arrayList6.isEmpty()) {
                            concurrentHashMap.remove(num);
                            arrayList5.remove(i17);
                            i2 = i17 - 1;
                        } else {
                            i2 = i17;
                        }
                        i14 = i2 + 1;
                        j5 = j8;
                        b = b6;
                        currentTimeMillis = j10;
                        i4 = 0;
                    }
                }
                long j11 = currentTimeMillis;
                byte b7 = b;
                long j12 = j5;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    this.b0.remove(l);
                    arrayList4.remove(i13);
                    i13--;
                }
                i13++;
                j5 = j12;
                b = b7;
                currentTimeMillis = j11;
                i4 = 0;
            }
            j2 = currentTimeMillis;
            byte b8 = b;
            j3 = j5;
            I5();
            if (b4 != 0) {
                b2 = b8;
                an.h3(new xn7(this, b2));
            } else {
                b2 = b8;
            }
        }
        if (ord.o == b2 && Math.abs(j2 - y5) >= 60) {
            an.h3(this.F2);
            y5 = j2;
        }
        if (getUserConfig().n0 != null && Math.abs(j2 - z5) >= 60) {
            an.h3(this.G2);
            z5 = j2;
        }
        if (this.i2 != j3 && Math.abs(SystemClock.elapsedRealtime() - this.i2) >= 10800000) {
            PushListenerController.sendRegistrationToServer(pxa.e, pxa.f);
        }
        getLocationController().t();
        L(false);
        if (this.D2 > getConnectionsManager().getCurrentTime() || this.C2 || !getUserConfig().o()) {
            return;
        }
        this.C2 = true;
        getConnectionsManager().sendRequest(new asc((byte) 20), new ok7(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(dq7 dq7Var) {
        i9d i9dVar;
        byte b = 0;
        if (dq7Var.b != 0 && dq7Var.c == 0) {
            f9d f9dVar = new f9d();
            f9dVar.msg_id = (int) dq7Var.b;
            f9dVar.peer = n1(dq7Var.a);
            f9dVar.read_max_id = dq7Var.d;
            getConnectionsManager().sendRequest(f9dVar, new cj2(b));
            return;
        }
        boolean B = dm3.B(dq7Var.a);
        long j = dq7Var.a;
        if (B) {
            TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
            byte[] bArr = c1.auth_key;
            if (bArr == null || bArr.length <= 1 || !(c1 instanceof TLRPC.TL_encryptedChat)) {
                return;
            }
            g9d g9dVar = new g9d();
            l4c l4cVar = new l4c();
            g9dVar.peer = l4cVar;
            l4cVar.chat_id = c1.id;
            l4cVar.access_hash = c1.access_hash;
            g9dVar.max_date = dq7Var.e;
            getConnectionsManager().sendRequest(g9dVar, new cj2(b));
            return;
        }
        TLRPC.InputPeer n1 = n1(j);
        if (dq7Var.c != 0) {
            n9d n9dVar = new n9d();
            n9dVar.parent_peer = n1(dq7Var.a);
            n9dVar.peer = n1(dq7Var.c);
            n9dVar.max_id = dq7Var.d;
            i9dVar = n9dVar;
        } else if (n1 instanceof TLRPC.TL_inputPeerChannel) {
            bzc bzcVar = new bzc();
            bzcVar.channel = j1(-dq7Var.a);
            bzcVar.max_id = dq7Var.d;
            i9dVar = bzcVar;
        } else {
            i9d i9dVar2 = new i9d();
            i9dVar2.peer = n1;
            i9dVar2.max_id = dq7Var.d;
            i9dVar = i9dVar2;
        }
        getConnectionsManager().sendRequest(i9dVar, new ok7(this, (byte) 25));
    }

    public final TLRPC.ChatFull P0(long j) {
        return (TLRPC.ChatFull) this.h1.f(j);
    }

    public final TLRPC.TL_channels_sendAsPeers P1(long j, boolean z) {
        TLRPC.Chat O0;
        fv6 fv6Var = z ? this.A1 : this.z1;
        gq7 gq7Var = (gq7) fv6Var.f(j);
        if (gq7Var != null) {
            return gq7Var.a;
        }
        if (!z && ((O0 = O0(Long.valueOf(-j))) == null || !yg2.k(O0))) {
            return null;
        }
        gq7 gq7Var2 = new gq7();
        fv6Var.k(j, gq7Var2);
        xyc xycVar = new xyc();
        xycVar.peer = n1(j);
        xycVar.for_live_stories = z;
        getConnectionsManager().sendRequest(xycVar, new jv0(this, fv6Var, j, gq7Var2, z));
        return null;
    }

    public final boolean P2(long j) {
        String str = "dialog_bar_vis3" + j;
        SharedPreferences sharedPreferences = this.c4;
        return sharedPreferences.getInt(str, 0) == 2 && (qz6.x("dialog_bar_report", j, sharedPreferences, false) || qz6.x("dialog_bar_block", j, sharedPreferences, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P3(TLRPC.User user, TLRPC.Chat chat, e eVar, int i) {
        String I1;
        boolean z;
        if ((user == null && chat == null) || eVar == null) {
            return;
        }
        boolean z2 = false;
        if (chat != null) {
            I1 = I1(chat.restriction_reason);
        } else {
            I1 = I1(user.restriction_reason);
            if (i != 3 && user.bot) {
                if (LaunchActivity.R().getLastStoryViewer() == null) {
                    i = 1;
                    z = true;
                } else {
                    z = false;
                    i = 1;
                }
                e R = LaunchActivity.R();
                boolean z3 = !(R instanceof zp3) || (R instanceof lw6);
                if (I1 == null) {
                    m5(I1, eVar);
                    return;
                }
                Bundle bundle = new Bundle();
                if (chat != null) {
                    bundle.putLong("chat_id", chat.id);
                } else {
                    bundle.putLong("user_id", user.id);
                }
                if (i == 0) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                    return;
                }
                if (i == 2) {
                    if (!yg2.c0(chat)) {
                        eVar.presentFragment(new rx1(bundle), !z3, true);
                        return;
                    } else {
                        HashSet hashSet = u3e.v1;
                        eVar.presentFragment(u3e.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle), !z3, true);
                        return;
                    }
                }
                if (!yg2.c0(chat)) {
                    rx1 rx1Var = new rx1(bundle);
                    if (z && !z3) {
                        z2 = true;
                    }
                    eVar.presentFragment(rx1Var, z2);
                    return;
                }
                HashSet hashSet2 = u3e.v1;
                e N0 = u3e.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle);
                if (z && !z3) {
                    z2 = true;
                }
                eVar.presentFragment(N0, z2);
                return;
            }
        }
        z = false;
        e R2 = LaunchActivity.R();
        if (R2 instanceof zp3) {
        }
        if (I1 == null) {
        }
    }

    public final void P4(nrd nrdVar, mrd mrdVar, boolean z, boolean z2) {
        TLRPC.TL_theme tL_theme = mrdVar != null ? mrdVar.r : nrdVar.J;
        if (tL_theme != null) {
            ztc ztcVar = new ztc();
            i5c i5cVar = new i5c();
            i5cVar.id = tL_theme.id;
            i5cVar.access_hash = tL_theme.access_hash;
            ztcVar.theme = i5cVar;
            ztcVar.unsave = z2;
            getConnectionsManager().sendRequest(ztcVar, new cj2((byte) 0));
            getConnectionsManager().resumeNetworkMaybe();
        }
        if (z2) {
            return;
        }
        l2(nrdVar, mrdVar, z);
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

    public final void Q(Activity activity, TLRPC.Chat chat, e eVar, rs7 rs7Var) {
        zxc zxcVar = new zxc();
        zxcVar.channel = k1(chat);
        df dfVar = activity != null ? new df(3, null, activity) : null;
        int sendRequest = getConnectionsManager().sendRequest(zxcVar, new hq0((Object) this, (Object) activity, (Object) dfVar, (Object) rs7Var, (Object) eVar, (Object) zxcVar, (byte) 3));
        if (dfVar != null) {
            dfVar.setOnCancelListener(new zm7(this, sendRequest, (byte) 1));
            try {
                dfVar.r(400L);
            } catch (Exception unused) {
            }
        }
    }

    public final int Q0(long j) {
        TLRPC.ChatFull P0 = w1(this.currentAccount).P0(-j);
        return (P0 == null || (!(P0 instanceof TLRPC.TL_chatFull) ? (P0.flags2 & TLObject.FLAG_13) != 0 : (P0.flags & TLObject.FLAG_20) != 0)) ? this.r4.A3.f() : P0.reactions_limit;
    }

    public final long Q1(long j) {
        if (j > 0) {
            if (j == getUserConfig().e()) {
                return 0L;
            }
            TLRPC.UserFull c2 = c2(j);
            if (c2 != null) {
                return c2.send_paid_messages_stars;
            }
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.send_paid_messages_stars > 0) {
                return dm3.j(T2(b2.id));
            }
        } else if (j < 0) {
            long j2 = -j;
            TLRPC.Chat O0 = O0(Long.valueOf(j2));
            if (yg2.N(O0)) {
                return 0L;
            }
            if (yg2.p0(O0) && yg2.A(this.currentAccount, O0, 24)) {
                return 0L;
            }
            TLRPC.ChatFull P0 = P0(j2);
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
        return !"disabled".equals(this.r4.b3.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q3(int i) {
        ArrayList arrayList;
        byte b = 0;
        Object[] objArr = 0;
        byte b2 = 1;
        if (i == 1) {
            Context context = a.b;
            int i2 = this.currentAccount;
            long e = getUserConfig().e();
            if (e == 0) {
                Object obj = hf5.g;
            } else {
                synchronized (hf5.g) {
                    ArrayList o = hf5.o(context, e);
                    int size = o.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = o.get(i3);
                        i3++;
                        new hf5(i2, context, (String) obj2).C();
                    }
                }
            }
            if (getUserConfig().d && pxa.f.length() == 0) {
                suc sucVar = new suc();
                sucVar.other_uids = new ArrayList<>();
                sucVar.token = pxa.f;
                sucVar.token_type = pxa.e;
                for (int i4 = 0; i4 < 4; i4++) {
                    mfe h = mfe.h(i4);
                    if (i4 != this.currentAccount && h.o()) {
                        sucVar.other_uids.add(Long.valueOf(h.e()));
                    }
                }
                getConnectionsManager().sendRequest(sucVar, new cj2(b));
            }
            pwc pwcVar = new pwc();
            ConnectionsManager connectionsManager = getConnectionsManager();
            c4b n = c4b.n(this.currentAccount);
            Utilities.d.b(new y47((Object) n, n.R.f(), (Object) new xd7(connectionsManager, pwcVar, (byte) 26), (byte) 25));
        } else {
            getConnectionsManager().cleanup(i == 2);
        }
        getUserConfig().b();
        ni4.a(ni4.k.b(this.currentAccount, 0, 0, false));
        y6h.a(this.currentAccount);
        ArrayList arrayList2 = (ArrayList) getNotificationCenter().a.get(e38.J2);
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                a38 a38Var = (a38) arrayList2.get(i5);
                if (a38Var instanceof d38) {
                    a38Var = (a38) ((d38) a38Var).b.get();
                }
                if (a38Var != null) {
                    arrayList.add(a38Var);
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
        if (mfe.w0 == this.currentAccount) {
            int i7 = 0;
            while (true) {
                if (i7 >= 4) {
                    i7 = -1;
                    break;
                } else if (mfe.h(i7).o()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                mfe.w0 = i7;
                mfe.h(0).u(false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.K();
                }
            }
        }
        getNotificationCenter().k(e38.J2, new Object[0]);
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zr7(messagesStorage, objArr == true ? 1 : 0, b2));
        O();
        b03 contactsController = getContactsController();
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
                        TLRPC.User f = mfe.h(i9).f();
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
    public final void Q4(nrd nrdVar, mrd mrdVar) {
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
        if (nrdVar != null) {
            if (mrdVar != 0) {
                File j1 = an.j1();
                j1.mkdirs();
                Locale locale = Locale.US;
                File file = new File(j1, mrdVar.b.k() + "_" + mrdVar.a + ".attheme");
                SparseIntArray T0 = ord.T0(null, mrdVar.b.d, null);
                SparseIntArray clone = T0.clone();
                mrdVar.d(T0, clone);
                if (TextUtils.isEmpty(mrdVar.o)) {
                    z = true;
                    i = 0;
                    str3 = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (mrdVar.q) {
                        sb.append("motion");
                    }
                    int i2 = clone.get(ord.ye);
                    if (i2 == 0) {
                        i2 = -1;
                    }
                    int i3 = clone.get(ord.ze);
                    if (i3 == 0) {
                        i3 = 0;
                    }
                    int i4 = clone.get(ord.Ae);
                    if (i4 == 0) {
                        i4 = 0;
                    }
                    int i5 = clone.get(ord.Be);
                    if (i5 == 0) {
                        i5 = 0;
                    }
                    int i6 = clone.get(ord.Ce);
                    if (i6 == 0) {
                        i6 = 45;
                    }
                    i = 0;
                    String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i2 >> 16)) & 255), Integer.valueOf(((byte) (i2 >> 8)) & 255), Byte.valueOf((byte) (i2 & e38.d4))).toLowerCase();
                    if (i3 != 0) {
                        c = 2;
                        z = true;
                        str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i3 >> 16)) & 255), Integer.valueOf(((byte) (i3 >> 8)) & 255), Byte.valueOf((byte) (i3 & e38.d4))).toLowerCase();
                    } else {
                        z = true;
                        c = 2;
                        str4 = null;
                    }
                    if (i4 != 0) {
                        Integer valueOf = Integer.valueOf(((byte) (i4 >> 16)) & 255);
                        Integer valueOf2 = Integer.valueOf(((byte) (i4 >> 8)) & 255);
                        Byte valueOf3 = Byte.valueOf((byte) (i4 & e38.d4));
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
                        Byte valueOf6 = Byte.valueOf((byte) (i5 & e38.d4));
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
                            lowerCase = kl4.r(lowerCase, "-", str4) + "&rotation=" + i6;
                        } else if (str6 != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(lowerCase);
                            sb2.append("~");
                            sb2.append(str4);
                            sb2.append("~");
                            sb2.append(str5);
                            lowerCase = w50.k(sb2, "~", str6);
                        } else {
                            lowerCase = lowerCase + "~" + str4 + "~" + str5;
                        }
                    }
                    str3 = "https://attheme.org?slug=" + mrdVar.o + "&intensity=" + ((int) (mrdVar.p * 100.0f)) + "&bg_color=" + lowerCase;
                    if (sb.length() > 0) {
                        StringBuilder l = w50.l(str3, "&mode=");
                        l.append(sb.toString());
                        str3 = l.toString();
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                for (int i7 = i; i7 < clone.size(); i7++) {
                    int keyAt = clone.keyAt(i7);
                    int valueAt = clone.valueAt(i7);
                    if (str3 == null || (ord.ye != keyAt && ord.ze != keyAt && ord.Ae != keyAt && ord.Be != keyAt)) {
                        sw2.w(sb3, keyAt, "=", valueAt, "\n");
                    }
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        try {
                            fileOutputStream2.write(an.k1(sb3.toString()));
                            if (!TextUtils.isEmpty(str3)) {
                                try {
                                    fileOutputStream2.write(an.k1("WLS=" + str3 + "\n"));
                                } catch (Exception e) {
                                    e = e;
                                    fileOutputStream = fileOutputStream2;
                                    z2 = z;
                                    try {
                                        mk4.g(e, z2);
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
                                mk4.g(e2, z);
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
                                mk4.g(e3, true);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileOutputStream = fileOutputStream2;
                        z2 = true;
                        mk4.g(e, z2);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e5) {
                                mk4.g(e5, z2);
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
                str = nrdVar.b;
            }
            str2 = str;
            if (str2 == null || this.N2.containsKey(str2)) {
                return;
            }
            this.N2.put(str2, mrdVar != 0 ? mrdVar : nrdVar);
            Utilities.e.b(new qb7(this, str2, mrdVar, nrdVar, (byte) 8));
        }
    }

    public final void Q5(boolean z, boolean z2) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null) {
            tL_webBrowserSettings.open_external_browser = z;
            tL_webBrowserSettings.display_close_button = z2;
            l5(tL_webBrowserSettings);
        }
        jvc jvcVar = new jvc();
        jvcVar.open_external_browser = z;
        jvcVar.display_close_button = z2;
        getConnectionsManager().sendRequestTyped(jvcVar, new oc((byte) 0), new ol7(this, (byte) 1));
    }

    public final void R(Context context, long j, e eVar, us7 us7Var, ce2 ce2Var) {
        c9d c9dVar = new c9d();
        c9dVar.chat_id = j;
        df dfVar = context != null ? new df(3, null, context) : null;
        int sendRequest = getConnectionsManager().sendRequest(c9dVar, new ym7(this, context, dfVar, us7Var, j, ce2Var, eVar, c9dVar));
        if (dfVar != null) {
            dfVar.setOnCancelListener(new zm7(this, sendRequest, (byte) 0));
            try {
                dfVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final op7 R0(long j) {
        LongSparseArray longSparseArray = this.p5;
        op7 op7Var = (op7) longSparseArray.get(j);
        if (op7Var != null) {
            return op7Var;
        }
        op7 op7Var2 = new op7(this.currentAccount, j);
        longSparseArray.put(j, op7Var2);
        return op7Var2;
    }

    public final hq7 R1(long j) {
        fv6 fv6Var = this.y1;
        hq7 hq7Var = (hq7) fv6Var.f(j);
        if (hq7Var != null && (hq7Var.d || Math.abs(SystemClock.elapsedRealtime() - hq7Var.c) <= 300000)) {
            return hq7Var;
        }
        if (j >= 0 ? !zfe.v(b2(Long.valueOf(j))) : !yg2.T(O0(Long.valueOf(-j)))) {
            return null;
        }
        hq7 hq7Var2 = new hq7();
        hq7Var2.d = true;
        fv6Var.k(j, hq7Var2);
        i8d i8dVar = new i8d();
        i8dVar.peer = n1(j);
        getConnectionsManager().sendRequest(i8dVar, new zl7((Object) this, j, (Object) hq7Var2, (byte) 0));
        return null;
    }

    public final boolean R2() {
        return !"disabled".equals(this.r4.a3.f);
    }

    public final boolean R3(long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        NativeByteBuffer nativeByteBuffer;
        long B;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog != null) {
            if (dialog.pinned == z) {
                return true;
            }
            int i = dialog.folder_id;
            ArrayList Y0 = Y0(i);
            dialog.pinned = z;
            if (z) {
                int i2 = 0;
                for (int i3 = 0; i3 < Y0.size(); i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) Y0.get(i3);
                    if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                        if (!dialog2.pinned) {
                            if (dialog2.id != this.x2) {
                                break;
                            }
                        } else {
                            i2 = Math.max(dialog2.pinnedNum, i2);
                        }
                    }
                }
                dialog.pinnedNum = i2 + 1;
            } else {
                dialog.pinnedNum = 0;
            }
            NativeByteBuffer nativeByteBuffer2 = null;
            o5(null);
            if (!z && !Y0.isEmpty() && w50.g(1, Y0) == dialog && !this.Z1.get(i)) {
                kl4.v(1, Y0);
            }
            getNotificationCenter().k(e38.r, new Object[0]);
            if (!dm3.B(j) && j2 != -1) {
                vbd vbdVar = new vbd();
                vbdVar.pinned = z;
                TLRPC.InputPeer n1 = inputPeer == null ? n1(j) : inputPeer;
                if (!(n1 instanceof TLRPC.TL_inputPeerEmpty)) {
                    i4c i4cVar = new i4c();
                    i4cVar.peer = n1;
                    vbdVar.peer = i4cVar;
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
                            mk4.g(e, true);
                            nativeByteBuffer = nativeByteBuffer2;
                            B = getMessagesStorage().B(nativeByteBuffer);
                            getConnectionsManager().sendRequest(vbdVar, new el7(this, B, (byte) 8));
                            at7 messagesStorage = getMessagesStorage();
                            messagesStorage.a.b(new cr7(messagesStorage, dialog.pinnedNum, j, (byte) 3));
                            return true;
                        }
                        B = getMessagesStorage().B(nativeByteBuffer);
                    } else {
                        B = j2;
                    }
                    getConnectionsManager().sendRequest(vbdVar, new el7(this, B, (byte) 8));
                }
            }
            at7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new cr7(messagesStorage2, dialog.pinnedNum, j, (byte) 3));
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

    public final int S(String str, ArrayList arrayList, String str2, int i, boolean z, Location location, String str3, int i2, e eVar) {
        if (i == 0 && !z) {
            x3d x3dVar = new x3d();
            x3dVar.users = new ArrayList<>();
            x3dVar.title = str;
            if (i2 >= 0) {
                x3dVar.ttl_period = i2;
                x3dVar.flags |= 1;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.User b2 = b2((Long) arrayList.get(i3));
                if (b2 != null) {
                    x3dVar.users.add(u1(b2));
                }
            }
            return getConnectionsManager().sendRequest(x3dVar, new qi5(this, eVar, x3dVar, (byte) 19), 2);
        }
        if (!z && i != 2 && i != 4 && i != 5) {
            return 0;
        }
        ayc aycVar = new ayc();
        aycVar.title = str;
        if (str2 == null) {
            str2 = "";
        }
        aycVar.about = str2;
        aycVar.for_import = z;
        if (z || i == 4 || i == 5) {
            aycVar.megagroup = true;
        } else {
            aycVar.broadcast = true;
        }
        aycVar.forum = i == 5;
        if (location != null) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            aycVar.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = location.getLatitude();
            aycVar.geo_point._long = location.getLongitude();
            aycVar.address = str3;
            aycVar.flags |= 4;
        }
        return getConnectionsManager().sendRequest(aycVar, new qi5(this, eVar, aycVar, (byte) 20), 2);
    }

    public final hn6 S0(long j) {
        TLRPC.Chat O0;
        hn6 hn6Var = new hn6();
        ArrayList arrayList = (ArrayList) this.x.f(j);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
                long j2 = dialog.id;
                if (j2 >= 0 || (O0 = O0(Long.valueOf(-j2))) == null || !(O0.forum || (O0.monoforum && yg2.A(this.currentAccount, O0, 24)))) {
                    int i2 = hn6Var.a;
                    int i3 = dialog.unread_count;
                    hn6Var.a = i2 + i3;
                    hn6Var.b += dialog.unread_mentions_count;
                    hn6Var.c += dialog.unread_reactions_count;
                    hn6Var.d += dialog.unread_poll_votes_count;
                    boolean z = hn6Var.e;
                    if (!z && i3 > 0) {
                        hn6Var.e = z | (!t2(dialog.id, 0L, null));
                    }
                } else {
                    w1(this.currentAccount).m4.i(O0.id);
                    int i4 = hn6Var.a;
                    int[] iArr = u2e.w;
                    int i5 = iArr[0];
                    hn6Var.a = i4 + i5;
                    hn6Var.b += iArr[1];
                    hn6Var.c += iArr[2];
                    hn6Var.d += iArr[4];
                    boolean z2 = hn6Var.e;
                    if (!z2 && i5 > 0) {
                        hn6Var.e = z2 | (iArr[3] != 0);
                    }
                }
            }
        }
        return hn6Var;
    }

    public final npb S1() {
        npb npbVar = this.j0;
        if (npbVar != null) {
            return npbVar;
        }
        synchronized (D5[this.currentAccount]) {
            npb npbVar2 = this.j0;
            if (npbVar2 != null) {
                return npbVar2;
            }
            npb npbVar3 = new npb(this.currentAccount);
            this.j0 = npbVar3;
            return npbVar3;
        }
    }

    public final boolean S2(long j) {
        if (j != 0 && !dm3.B(j) && j != getUserConfig().e()) {
            String str = "dialog_bar_vis3" + j;
            SharedPreferences sharedPreferences = this.c4;
            if (sharedPreferences.getInt(str, 0) == 2 && qz6.x("dialog_bar_report", j, sharedPreferences, false) && !qz6.x("dialog_bar_replied", j, sharedPreferences, false)) {
                return true;
            }
        }
        return false;
    }

    public final void S3(TLRPC.Chat chat, TLRPC.User user, int i, boolean z, boolean z2, boolean z3) {
        if (chat == null && user == null) {
            return;
        }
        kcd kcdVar = new kcd();
        kcdVar.peer = n1(chat != null ? -chat.id : user.id);
        kcdVar.id = i;
        kcdVar.unpin = z;
        kcdVar.silent = !z3;
        kcdVar.pm_oneside = z2;
        getConnectionsManager().sendRequest(kcdVar, new fo7(this, i, chat, user, z));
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
    public final void S4(File file, jrd jrdVar, boolean z, long j) {
        auc aucVar;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.WallPaper tL_wallPaper;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        NativeByteBuffer nativeByteBuffer2 = null;
        if (this.O2 != null) {
            File e = l2f.e(jrdVar.b);
            if (file != null && (file.getAbsolutePath().equals(this.O2) || file.equals(e))) {
                this.P2 = jrdVar;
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
            this.P2 = jrdVar;
            getFileLoader().k0(false, 16777216, this.O2, true);
        } else if (!"d".equals(jrdVar.c) && !"c".equals(jrdVar.c) && jrdVar.l > 0 && !"t".equals(jrdVar.c)) {
            TLRPC.InputWallPaper v1 = v1(jrdVar);
            TLRPC.TL_wallPaperSettings h2 = h2(jrdVar);
            if (z) {
                ftc ftcVar = new ftc();
                ftcVar.wallpaper = v1;
                ftcVar.settings = h2;
                aucVar = ftcVar;
            } else {
                auc aucVar2 = new auc();
                aucVar2.wallpaper = v1;
                aucVar2.settings = h2;
                aucVar = aucVar2;
            }
            if (j == 0) {
                try {
                    nativeByteBuffer = new NativeByteBuffer(1024);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    nativeByteBuffer.writeInt32(21);
                    nativeByteBuffer.writeBool(jrdVar.i);
                    nativeByteBuffer.writeBool(jrdVar.j);
                    nativeByteBuffer.writeInt32(jrdVar.d);
                    nativeByteBuffer.writeInt32(jrdVar.e);
                    nativeByteBuffer.writeInt32(jrdVar.h);
                    nativeByteBuffer.writeDouble(jrdVar.k);
                    nativeByteBuffer.writeBool(z);
                    nativeByteBuffer.writeString(jrdVar.c);
                    nativeByteBuffer.writeString(jrdVar.b);
                    nativeByteBuffer.limit(nativeByteBuffer.position());
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer2 = nativeByteBuffer;
                    mk4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(aucVar, new el7(this, j, b));
                    if ("c".equals(jrdVar.c)) {
                    }
                    if ("c".equals(jrdVar.c)) {
                    }
                    j2 = jrdVar.l;
                    if (j2 != 0) {
                    }
                    tL_wallPaper.dark = zu7.j(jrdVar.d, jrdVar.e, jrdVar.f, jrdVar.g);
                    tL_wallPaper.flags |= 4;
                    TLRPC.WallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaper.settings = tL_wallPaperSettings;
                    tL_wallPaperSettings.blur = jrdVar.i;
                    tL_wallPaperSettings.motion = jrdVar.j;
                    i = jrdVar.d;
                    if (i != 0) {
                    }
                    i2 = jrdVar.e;
                    if (i2 != 0) {
                    }
                    i3 = jrdVar.f;
                    if (i3 != 0) {
                    }
                    i4 = jrdVar.g;
                    if (i4 != 0) {
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(tL_wallPaper);
                    getMessagesStorage().u1(-3, arrayList);
                    getMessagesStorage().p0();
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(aucVar, new el7(this, j, b));
        }
        if (!("c".equals(jrdVar.c) && jrdVar.f == 0) && jrdVar.l <= 0) {
            if ("c".equals(jrdVar.c)) {
                tL_wallPaper = new TLRPC.TL_wallPaper();
                tL_wallPaper.slug = jrdVar.c;
                tL_wallPaper.document = new TLRPC.TL_documentEmpty();
            } else {
                tL_wallPaper = new TLRPC.TL_wallPaperNoFile();
            }
            j2 = jrdVar.l;
            if (j2 != 0) {
                long nextLong = Utilities.b.nextLong();
                tL_wallPaper.id = nextLong;
                if (nextLong > 0) {
                    tL_wallPaper.id = -nextLong;
                }
            } else {
                tL_wallPaper.id = j2;
            }
            tL_wallPaper.dark = zu7.j(jrdVar.d, jrdVar.e, jrdVar.f, jrdVar.g);
            tL_wallPaper.flags |= 4;
            TLRPC.WallPaperSettings tL_wallPaperSettings2 = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings2;
            tL_wallPaperSettings2.blur = jrdVar.i;
            tL_wallPaperSettings2.motion = jrdVar.j;
            i = jrdVar.d;
            if (i != 0) {
                tL_wallPaperSettings2.background_color = i;
                int i5 = tL_wallPaperSettings2.flags;
                tL_wallPaperSettings2.intensity = (int) (jrdVar.k * 100.0f);
                tL_wallPaperSettings2.flags = i5 | 9;
            }
            i2 = jrdVar.e;
            if (i2 != 0) {
                tL_wallPaperSettings2.second_background_color = i2;
                tL_wallPaperSettings2.rotation = an.u1(jrdVar.h, true);
                tL_wallPaperSettings2 = tL_wallPaper.settings;
                tL_wallPaperSettings2.flags |= 16;
            }
            i3 = jrdVar.f;
            if (i3 != 0) {
                tL_wallPaperSettings2.third_background_color = i3;
                tL_wallPaperSettings2.flags |= 32;
            }
            i4 = jrdVar.g;
            if (i4 != 0) {
                tL_wallPaperSettings2.fourth_background_color = i4;
                tL_wallPaperSettings2.flags |= 64;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(tL_wallPaper);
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
            nativeByteBuffer.writeInt32(e38.m1);
            nativeByteBuffer.writeInt64(j);
            nativeByteBuffer.writeInt32(i);
        } catch (Exception e2) {
            e = e2;
            nativeByteBuffer2 = nativeByteBuffer;
            mk4.g(e, true);
            nativeByteBuffer = nativeByteBuffer2;
            return getMessagesStorage().B(nativeByteBuffer);
        }
        return getMessagesStorage().B(nativeByteBuffer);
    }

    public final void T0(qhe qheVar) {
        if (this.k5 != null && System.currentTimeMillis() - this.j5 < 3600000) {
            if (qheVar != null) {
                qheVar.a(this.k5);
                return;
            }
            return;
        }
        ArrayList arrayList = this.i5;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i5 = arrayList;
        }
        if (qheVar != null) {
            arrayList.add(qheVar);
        }
        if (this.h5) {
            return;
        }
        this.h5 = true;
        getConnectionsManager().sendRequest(new asc((byte) 4), new ok7(this, (byte) 22));
    }

    public final TL_account.RequirementToContact T2(long j) {
        if (!getUserConfig().p() && getUserConfig().e() != j) {
            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.b5.f(j);
            if (requirementToContact != null) {
                return requirementToContact;
            }
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null || b2.contact_require_premium || b2.send_paid_messages_stars != 0) {
                TLRPC.UserFull c2 = c2(j);
                if (c2 != null) {
                    return zfe.q(c2);
                }
                s1(j);
                this.c5.add(Long.valueOf(j));
                sl7 sl7Var = this.d5;
                an.r(sl7Var);
                an.i3(sl7Var, 60L);
            }
        }
        return null;
    }

    public final boolean T3() {
        return this.r4.r3.f && !getUserConfig().p();
    }

    public final void T4(String str, TLRPC.User user) {
        if (user == null) {
            return;
        }
        qbd qbdVar = new qbd();
        qbdVar.bot = u1(user);
        qbdVar.peer = n1(user.id);
        qbdVar.start_param = str;
        qbdVar.random_id = Utilities.b.nextLong();
        getConnectionsManager().sendRequest(qbdVar, new ok7(this, (byte) 18));
    }

    public final void U(long j, long j2) {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new qr7(messagesStorage, 0, j, j2, (byte) 5));
        h4d h4dVar = new h4d();
        h4dVar.peer = n1(j);
        h4dVar.participant = n1(j2);
        getConnectionsManager().sendRequestTyped(h4dVar, new js0((byte) 0));
    }

    public final TLRPC.Dialog U0(long j) {
        return (TLRPC.Dialog) this.W.f(j);
    }

    public final vd U1() {
        vd vdVar = this.p4;
        if (vdVar != null) {
            return vdVar;
        }
        vd vdVar2 = new vd(this.currentAccount);
        this.p4 = vdVar2;
        return vdVar2;
    }

    public final boolean U3() {
        return this.r4.r3.f;
    }

    public final void U4(final TLMethod tLMethod, final ArrayList arrayList, final TLRPC.TL_messages_dialogs tL_messages_dialogs, final TLRPC.TL_messages_dialogs tL_messages_dialogs2, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final SparseArray sparseArray, final ArrayList arrayList5, final HashMap hashMap, final HashSet hashSet, final Runnable runnable) {
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() { // from class: so7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z = tLObject instanceof hlc;
                final ArrayList arrayList6 = arrayList3;
                final ArrayList arrayList7 = arrayList2;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs3 = tL_messages_dialogs;
                final TLRPC.TL_messages_dialogs tL_messages_dialogs4 = tL_messages_dialogs2;
                if (z) {
                    arrayList6.addAll(((hlc) tLObject).chats);
                } else if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        arrayList7.add((TLRPC.User) vector.objects.get(i));
                    }
                } else if (tLObject instanceof TLRPC.TL_messages_peerDialogs) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    tL_messages_dialogs3.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs3.messages.addAll(tL_messages_peerDialogs.messages);
                    tL_messages_dialogs4.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                    tL_messages_dialogs4.messages.addAll(tL_messages_peerDialogs.messages);
                    arrayList7.addAll(tL_messages_peerDialogs.users);
                    arrayList6.addAll(tL_messages_peerDialogs.chats);
                }
                ArrayList arrayList8 = arrayList;
                arrayList8.remove(tLMethod);
                if (arrayList8.isEmpty()) {
                    final at7 messagesStorage = kq7.this.getMessagesStorage();
                    jv3 jv3Var = messagesStorage.a;
                    final ArrayList arrayList9 = arrayList4;
                    final SparseArray sparseArray2 = sparseArray;
                    final ArrayList arrayList10 = arrayList5;
                    final HashMap hashMap2 = hashMap;
                    final HashSet hashSet2 = hashSet;
                    final Runnable runnable2 = runnable;
                    jv3Var.b(new Runnable() { // from class: ds7
                        @Override // java.lang.Runnable
                        public final void run() {
                            at7.this.d1(tL_messages_dialogs3, tL_messages_dialogs4, arrayList7, arrayList6, arrayList9, sparseArray2, arrayList10, hashMap2, hashSet2, runnable2);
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

    public final ede V1() {
        ede edeVar = this.l0;
        if (edeVar != null) {
            return edeVar;
        }
        synchronized (D5[this.currentAccount]) {
            ede edeVar2 = this.l0;
            if (edeVar2 != null) {
                return edeVar2;
            }
            ede edeVar3 = new ede(this.currentAccount);
            this.l0 = edeVar3;
            return edeVar3;
        }
    }

    public final boolean V2(boolean z) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return false;
        }
        return (z ? tL_webBrowserSettings.external_exceptions : tL_webBrowserSettings.inapp_exceptions).size() >= (getConnectionsManager().isTestBackend() ? 5 : 100);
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
    /* JADX WARN: Removed duplicated region for block: B:160:0x04fc  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(long j, int i, int i2, int i3, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        fv6 fv6Var;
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
        TLRPC.Chat O0;
        int i11;
        ArrayList arrayList2;
        int i12 = i;
        if (i2 == 2) {
            if (j == getUserConfig().e()) {
                J1().b();
            }
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cr7(messagesStorage, i2, j, (byte) 0));
            return;
        }
        long j4 = j;
        int i13 = 0;
        while (true) {
            fv6Var = this.z1;
            if (i13 >= fv6Var.m()) {
                break;
            }
            gq7 gq7Var = (gq7) fv6Var.n(i13);
            if (gq7Var.a != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= gq7Var.a.chats.size()) {
                        break;
                    }
                    if (gq7Var.a.chats.get(i14).id == (-j4)) {
                        gq7Var.a.chats.remove(i14);
                        break;
                    }
                    i14++;
                }
                for (int i15 = 0; i15 < gq7Var.a.peers.size(); i15++) {
                    long j5 = -j4;
                    if (gq7Var.a.peers.get(i15).peer.channel_id == j5 || gq7Var.a.peers.get(i15).peer.chat_id == j5) {
                        gq7Var.a.peers.remove(i15);
                        break;
                    }
                }
            }
            i13++;
        }
        fv6Var.l(j4);
        this.A1.l(j4);
        if (i12 == 1 && i3 == 0) {
            at7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new zo6((Object) messagesStorage2, j, (Object) new ko7(this, j4, i2, z, inputPeer, j2), (byte) 18));
            return;
        }
        if (i2 == 0 || i2 == 3) {
            q57 mediaDataController = getMediaDataController();
            Pattern pattern = q57.X1;
            mediaDataController.m2(0, j4);
        }
        if (i12 != 0) {
            if (a41.a) {
                mk4.b("delete dialog with id " + j4);
            }
            if (j4 == getUserConfig().e()) {
                J1().b();
            }
            at7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new cr7(messagesStorage3, i2, j4, (byte) 0));
            if (dm3.D(j4) || i2 != 1) {
                r16 = 1;
                long j6 = -j4;
                u2e u2eVar = this.m4;
                i7 = 0;
                u2eVar.getUserConfig().j().edit().remove("topics_end_reached_" + j6).apply();
                u2eVar.a.l(j6);
                u2eVar.b.l(j6);
                u2eVar.d.delete(j6);
                u2eVar.b(j6);
                u2eVar.getNotificationCenter().k(e38.z5, Long.valueOf(j6), Boolean.TRUE);
            } else {
                i7 = 0;
                r16 = 1;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j4);
            if (i2 == 0 || i2 == 3) {
                e38 notificationCenter = getNotificationCenter();
                Long valueOf = Long.valueOf(j4);
                Integer valueOf2 = Integer.valueOf(i7);
                Object[] objArr = new Object[2];
                objArr[i7] = valueOf;
                objArr[r16] = valueOf2;
                notificationCenter.k(e38.A1, objArr);
                getNotificationsController().f(j4, 0L);
                if (v86.E1 == this.currentAccount && (arrayList = v86.B1) != null && j4 <= 0) {
                    int size = arrayList.size();
                    int i16 = i7;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (vh7.F1((TLRPC.Peer) v86.B1.get(i16)) == j4) {
                            v86.B1.remove(i16);
                            break;
                        }
                        i16++;
                    }
                    if (v86.B1.isEmpty()) {
                        v86.B1 = null;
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
            if (dialog != null) {
                if (i12 == 2) {
                    i10 = i7;
                    i8 = Math.max(Math.max(Math.max(i10, dialog.top_message), dialog.read_inbox_max_id), dialog.read_outbox_max_id);
                } else {
                    i10 = i7;
                    i8 = i3;
                }
                if (i4 == 0 || i4 == 3) {
                    TLRPC.Dialog dialog2 = this.v2;
                    j3 = 0;
                    z4 = (dialog2 == null || dialog2.id != j4) ? false : r16;
                    if (z4) {
                        boolean z6 = r16;
                        this.w2 = z6;
                        long j7 = dialog2.id;
                        if (j7 < 0 && (O0 = O0(Long.valueOf(-j7))) != null) {
                            O0.left = z6;
                        }
                        o5(null);
                    } else {
                        x4(dialog);
                        int i17 = dialog.folder_id;
                        SparseIntArray sparseIntArray = this.X1;
                        int i18 = sparseIntArray.get(i17, 0);
                        if (i18 > 0) {
                            sparseIntArray.put(dialog.folder_id, i18 - 1);
                        }
                    }
                } else {
                    dialog.unread_count = i10;
                    j3 = 0;
                    z4 = false;
                }
                if (!z4) {
                    long j8 = dialog.id;
                    fv6 fv6Var2 = this.X;
                    ArrayList arrayList3 = (ArrayList) fv6Var2.f(j8);
                    fv6Var2.l(dialog.id);
                    fv6 fv6Var3 = this.Y;
                    SparseArray sparseArray = this.a0;
                    if (arrayList3 == null || arrayList3.size() <= 0 || arrayList3.get(0) == null) {
                        i11 = dialog.top_message;
                        vh7 vh7Var = (vh7) sparseArray.get(i11);
                        if (vh7Var != null && vh7Var.k.peer_id.channel_id == j3) {
                            sparseArray.remove(dialog.top_message);
                        }
                        if (vh7Var != null) {
                            long j9 = vh7Var.k.random_id;
                            if (j9 != j3) {
                                fv6Var3.l(j9);
                            }
                        }
                    } else {
                        i11 = ((vh7) arrayList3.get(0)).i1();
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            vh7 vh7Var2 = (vh7) arrayList3.get(i19);
                            if (vh7Var2 != null && vh7Var2.i1() > i11) {
                                i11 = vh7Var2.i1();
                            }
                            if (vh7Var2 != null) {
                                arrayList2 = arrayList3;
                                if (vh7Var2.k.peer_id.channel_id == j3) {
                                    sparseArray.remove(vh7Var2.i1());
                                }
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if (vh7Var2 != null) {
                                long j10 = vh7Var2.k.random_id;
                                if (j10 != j3) {
                                    fv6Var3.l(j10);
                                }
                            }
                            i19++;
                            arrayList3 = arrayList2;
                        }
                    }
                    if (i4 != 1 || dm3.B(j4) || i11 <= 0) {
                        dialog.top_message = 0;
                    } else {
                        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                        tL_messageService.id = dialog.top_message;
                        tL_messageService.out = getUserConfig().e() == j4;
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_messageService.from_id = tL_peerUser;
                        tL_peerUser.user_id = getUserConfig().e();
                        tL_messageService.flags |= 256;
                        tL_messageService.action = new TLRPC.TL_messageActionHistoryClear();
                        tL_messageService.date = dialog.last_message_date;
                        tL_messageService.dialog_id = j4;
                        tL_messageService.peer_id = C1(j);
                        boolean contains = this.q0.contains(Long.valueOf(tL_messageService.dialog_id));
                        ArrayList s = qz6.s(new vh7(this.currentAccount, tL_messageService, contains, contains));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(tL_messageService);
                        G5(0, j4, s);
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
                int i20 = e38.r;
                if (z4) {
                    getNotificationCenter().k(i20, Boolean.TRUE);
                } else {
                    getNotificationCenter().k(i20, new Object[0]);
                    getNotificationCenter().k(e38.g0, Long.valueOf(j4), Boolean.FALSE, null);
                }
            }
            getMessagesStorage().a.b(new bl7(this, j4, (byte) 18));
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
        if (dm3.B(j4)) {
            int i21 = (int) (j & 4294967295L);
            if (i4 == 1) {
                getSecretChatHelper().r(c1(Integer.valueOf(i21)), null);
                return;
            } else {
                getSecretChatHelper().f(i21, z);
                return;
            }
        }
        TLRPC.InputPeer n1 = inputPeer == null ? n1(j) : inputPeer;
        boolean z7 = n1 instanceof TLRPC.TL_inputPeerChannel;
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
                    mk4.g(e, z3);
                    B = getMessagesStorage().B(nativeByteBuffer);
                    if (!z7) {
                    }
                }
                B = getMessagesStorage().B(nativeByteBuffer);
                if (!z7) {
                    e4d e4dVar = new e4d();
                    e4dVar.peer = n1;
                    if (i5 > 0) {
                        i22 = i5;
                    }
                    e4dVar.max_id = i22;
                    e4dVar.just_clear = i4 != 0 ? true : z2;
                    e4dVar.revoke = z;
                    getConnectionsManager().sendRequest(e4dVar, new no7(this, B, j4, i4, i5, z, n1), 64);
                    return;
                }
                if (i4 == 0) {
                    if (B != j3) {
                        getMessagesStorage().v1(B);
                        return;
                    }
                    return;
                }
                dyc dycVar = new dyc();
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                dycVar.channel = tL_inputChannel;
                dycVar.for_everyone = z;
                tL_inputChannel.channel_id = n1.channel_id;
                tL_inputChannel.access_hash = n1.access_hash;
                if (i5 <= 0) {
                    i5 = Integer.MAX_VALUE;
                }
                dycVar.max_id = i5;
                getConnectionsManager().sendRequest(dycVar, new el7(this, B, (byte) 14), 64);
                return;
            }
        }
        B = j2;
        if (!z7) {
        }
    }

    public final tp7 W0(long j) {
        fv6 fv6Var = this.I4;
        tp7 tp7Var = (tp7) fv6Var.f(j);
        if (tp7Var != null) {
            return tp7Var;
        }
        tp7 tp7Var2 = new tp7(this, j);
        fv6Var.k(j, tp7Var2);
        return tp7Var2;
    }

    public final boolean W2() {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        return (tL_webBrowserSettings == null || tL_webBrowserSettings.open_external_browser) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        r0.l(r12);
        r6.delete(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
    
        if (a41.a == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d7, code lost:
    
        mk4.b("UPDATES CHANNEL " + r12 + " QUEUE PROCEED - OK");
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
        fv6 fv6Var = this.S0;
        ArrayList arrayList = (ArrayList) fv6Var.f(j);
        if (arrayList == null) {
            return;
        }
        LongSparseIntArray longSparseIntArray = this.U0;
        int i2 = longSparseIntArray.get(j);
        if (!arrayList.isEmpty() && i2 != 0) {
            Collections.sort(arrayList, new cm6((byte) 15));
            if (i == 2) {
                longSparseIntArray.put(j, ((TLRPC.Updates) arrayList.get(0)).pts);
            }
            boolean z = false;
            while (true) {
                int size = arrayList.size();
                LongSparseLongArray longSparseLongArray = this.T0;
                if (size > 0) {
                    TLRPC.Updates updates = (TLRPC.Updates) arrayList.get(0);
                    int i3 = updates.pts;
                    boolean z2 = i3 <= i2 ? 2 : updates.pts_count + i2 != i3;
                    if (!z2) {
                        f4(updates, true);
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
                            if (a41.a) {
                                mk4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - getChannelDifference ");
                            }
                            longSparseLongArray.delete(j);
                            fv6Var.l(j);
                            K0(j);
                            return;
                        }
                        if (a41.a) {
                            mk4.b("HOLE IN CHANNEL " + j + " UPDATES QUEUE - will wait more time");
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
            fv6Var.l(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (yg2.M(O0(java.lang.Long.valueOf(r14)), P0(r14), false) != r12) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007d, code lost:
    
        if (r11.status.expires > (getConnectionsManager().getCurrentTime() - 30)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W4(final int i, int i2, final long j, final long j2, String str) {
        TLRPC.Chat O0;
        if (i >= 0) {
            fv6[] fv6VarArr = this.e0;
            if (i < fv6VarArr.length && j != 0) {
                long e = mfe.h(mfe.w0).e();
                if (j != e) {
                    if (j < 0) {
                        long j3 = -j;
                    } else {
                        TLRPC.User b2 = b2(Long.valueOf(j));
                        if (b2 != null) {
                            if (b2.id != getUserConfig().e()) {
                                TLRPC.UserStatus userStatus = b2.status;
                                if (userStatus != null && userStatus.expires != -100) {
                                    if (!this.f0.containsKey(Long.valueOf(b2.id))) {
                                    }
                                }
                            }
                        }
                        fv6 fv6Var = fv6VarArr[i];
                        if (fv6Var == null) {
                            fv6Var = new fv6();
                            fv6VarArr[i] = fv6Var;
                        }
                        fv6 fv6Var2 = (fv6) fv6Var.f(j);
                        if (fv6Var2 == null) {
                            fv6Var2 = new fv6();
                            fv6Var.k(j, fv6Var2);
                        }
                        if (fv6Var2.f(j2) == null) {
                            if (!dm3.B(j)) {
                                pbd pbdVar = new pbd();
                                if (j2 != 0) {
                                    pbdVar.top_msg_id = (int) j2;
                                    pbdVar.flags |= 1;
                                }
                                TLRPC.InputPeer n1 = n1(j);
                                pbdVar.peer = n1;
                                if ((!(n1 instanceof TLRPC.TL_inputPeerChannel) || ((O0 = O0(Long.valueOf(n1.channel_id))) != null && O0.megagroup)) && pbdVar.peer != null) {
                                    if (i == 0) {
                                        pbdVar.action = new TLRPC.TL_sendMessageTypingAction();
                                    } else if (i == 1) {
                                        pbdVar.action = new TLRPC.TL_sendMessageRecordAudioAction();
                                    } else if (i == 2) {
                                        pbdVar.action = new TLRPC.TL_sendMessageCancelAction();
                                    } else if (i == 3) {
                                        pbdVar.action = new TLRPC.TL_sendMessageUploadDocumentAction();
                                    } else if (i == 4) {
                                        pbdVar.action = new TLRPC.TL_sendMessageUploadPhotoAction();
                                    } else if (i == 5) {
                                        pbdVar.action = new TLRPC.TL_sendMessageUploadVideoAction();
                                    } else if (i == 6) {
                                        pbdVar.action = new TLRPC.TL_sendMessageGamePlayAction();
                                    } else if (i == 7) {
                                        pbdVar.action = new TLRPC.TL_sendMessageRecordRoundAction();
                                    } else if (i == 8) {
                                        pbdVar.action = new TLRPC.TL_sendMessageUploadRoundAction();
                                    } else if (i == 9) {
                                        pbdVar.action = new TLRPC.TL_sendMessageUploadAudioAction();
                                    } else if (i == 10) {
                                        pbdVar.action = new TLRPC.TL_sendMessageChooseStickerAction();
                                    } else if (i == 11) {
                                        TLRPC.TL_sendMessageEmojiInteractionSeen tL_sendMessageEmojiInteractionSeen = new TLRPC.TL_sendMessageEmojiInteractionSeen();
                                        tL_sendMessageEmojiInteractionSeen.emoticon = str;
                                        pbdVar.action = tL_sendMessageEmojiInteractionSeen;
                                    }
                                    fv6Var2.k(j2, Boolean.TRUE);
                                    final byte b = 0;
                                    int sendRequest = getConnectionsManager().sendRequest(pbdVar, new RequestDelegate(this) { // from class: jl7
                                        public final /* synthetic */ kq7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b) {
                                                case 0:
                                                    final byte b3 = 1;
                                                    final kq7 kq7Var = this.b;
                                                    final byte b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    an.h3(new Runnable() { // from class: jm7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b3) {
                                                                case 0:
                                                                    kq7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    kq7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final kq7 kq7Var2 = this.b;
                                                    final byte b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    an.h3(new Runnable() { // from class: jm7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    kq7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    kq7Var2.y(j6, b6, j7);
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
                                    mbd mbdVar = new mbd();
                                    l4c l4cVar = new l4c();
                                    mbdVar.peer = l4cVar;
                                    l4cVar.chat_id = c1.id;
                                    l4cVar.access_hash = c1.access_hash;
                                    mbdVar.typing = true;
                                    fv6Var2.k(j2, Boolean.TRUE);
                                    final byte b3 = 1;
                                    int sendRequest2 = getConnectionsManager().sendRequest(mbdVar, new RequestDelegate(this) { // from class: jl7
                                        public final /* synthetic */ kq7 b;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.b = this;
                                        }

                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            switch (b3) {
                                                case 0:
                                                    final byte b32 = 1;
                                                    final kq7 kq7Var = this.b;
                                                    final int b4 = i;
                                                    final long j4 = j;
                                                    final long j5 = j2;
                                                    an.h3(new Runnable() { // from class: jm7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b32) {
                                                                case 0:
                                                                    kq7Var.y(j4, b4, j5);
                                                                    break;
                                                                default:
                                                                    kq7Var.y(j4, b4, j5);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 0;
                                                    final kq7 kq7Var2 = this.b;
                                                    final int b6 = i;
                                                    final long j6 = j;
                                                    final long j7 = j2;
                                                    an.h3(new Runnable() { // from class: jm7
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (b5) {
                                                                case 0:
                                                                    kq7Var2.y(j6, b6, j7);
                                                                    break;
                                                                default:
                                                                    kq7Var2.y(j6, b6, j7);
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

    public final int X0(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return 0;
        }
        int i = dialog.unread_count;
        TLRPC.Chat O0 = O0(Long.valueOf(-dialog.id));
        if (O0 == null || !(O0.forum || O0.monoforum)) {
            return i;
        }
        this.m4.i(-dialog.id);
        return u2e.w[0];
    }

    public final boolean X2(String str) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings != null && str != null) {
            String L0 = an.L0(str, false);
            if (L0 == null) {
                L0 = an.L0("//".concat(str), false);
            }
            if (!(tL_webBrowserSettings.open_external_browser ? !i2(L0, tL_webBrowserSettings.inapp_exceptions) : i2(L0, tL_webBrowserSettings.external_exceptions))) {
                return true;
            }
        }
        return false;
    }

    public final boolean X3(TLRPC.Message message) {
        TLRPC.TL_messageReactions tL_messageReactions;
        if (message == null || dm3.n(message.peer_id) != getUserConfig().e() || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags || tL_messageReactions.results == null) {
            return false;
        }
        long X1 = vh7.X1(getUserConfig().e(), message);
        boolean z = false;
        for (int i = 0; i < message.reactions.results.size(); i++) {
            if (N5(X1, jm9.d(message.reactions.results.get(i).reaction), false)) {
                z = true;
            }
        }
        return z;
    }

    public final void X4(int i, long j) {
        izc izcVar = new izc();
        izcVar.boosts = i;
        izcVar.channel = j1(j);
        getConnectionsManager().sendRequest(izcVar, new el7(this, j, (byte) 13));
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
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        return tL_webBrowserSettings == null || tL_webBrowserSettings.display_close_button;
    }

    public final void Y3(LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2) {
        an.h3(new rt6((Object) this, (Object) longSparseIntArray, (Object) longSparseIntArray2, (byte) 27));
    }

    public final void Y4(int i, long j) {
        this.d4.edit().putInt("chatPendingRequests" + j, i).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(ArrayList arrayList, ArrayList arrayList2, TLRPC.EncryptedChat encryptedChat, long j, boolean z, int i, boolean z2, long j2, TLMethod tLMethod, int i2, boolean z3, int i3) {
        int i4;
        byte b;
        byte b2;
        long j3;
        ArrayList<Integer> arrayList3;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        long B;
        f4d f4dVar;
        boolean z4;
        NativeByteBuffer nativeByteBuffer3;
        long B2;
        eyc eycVar;
        boolean z6;
        NativeByteBuffer nativeByteBuffer4;
        NativeByteBuffer nativeByteBuffer5;
        boolean z7;
        long B3;
        k4d k4dVar;
        byte b3;
        boolean z8;
        NativeByteBuffer nativeByteBuffer6;
        long B4;
        o4d o4dVar;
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
            if (j5 == 0 || !dm3.y(j5)) {
                j4 = 0;
            } else {
                TLRPC.Chat O0 = O0(Long.valueOf(-j5));
                j4 = yg2.T(O0) ? O0.id : 0L;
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
                    pi9 f = pi9.f(this.currentAccount);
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
                            oi9 oi9Var = (oi9) arrayList5.get(i7);
                            c2 = c3;
                            if (oi9Var.h.contains(num2)) {
                                oi9Var.h.remove(num2);
                                if (oi9Var.a() <= 0) {
                                    arrayList5.remove(oi9Var);
                                }
                                e38.f(f.a).k(e38.H1, new Object[0]);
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
                            vh7 vh7Var = (vh7) this.a0.get(((Integer) arrayList.get(i8)).intValue());
                            if (vh7Var != null) {
                                vh7Var.Z = true;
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
                    e38 notificationCenter = getNotificationCenter();
                    Long valueOf = Long.valueOf(j3);
                    Boolean valueOf2 = Boolean.valueOf(z9);
                    Boolean valueOf3 = Boolean.valueOf(z3);
                    Integer valueOf4 = Integer.valueOf(i3);
                    b = 0;
                    Object[] objArr = new Object[6];
                    objArr[0] = arrayList;
                    objArr[1] = valueOf;
                    b2 = 2;
                    objArr[2] = valueOf2;
                    objArr[3] = Boolean.FALSE;
                    objArr[4] = valueOf3;
                    objArr[c] = valueOf4;
                    notificationCenter.k(e38.v, objArr);
                }
            }
            j3 = j4;
            e38 notificationCenter2 = getNotificationCenter();
            Long valueOf5 = Long.valueOf(j3);
            Boolean valueOf22 = Boolean.valueOf(z9);
            Boolean valueOf32 = Boolean.valueOf(z3);
            Integer valueOf42 = Integer.valueOf(i3);
            b = 0;
            Object[] objArr2 = new Object[6];
            objArr2[0] = arrayList;
            objArr2[1] = valueOf5;
            b2 = 2;
            objArr2[2] = valueOf22;
            objArr2[3] = Boolean.FALSE;
            objArr2[4] = valueOf32;
            objArr2[c] = valueOf42;
            notificationCenter2.k(e38.v, objArr2);
        } else {
            i4 = i2;
            b = 0;
            b2 = 2;
            j3 = tLMethod instanceof eyc ? ((eyc) tLMethod).channel.channel_id : 0L;
            arrayList3 = null;
        }
        if (z2) {
            return;
        }
        if (z9) {
            if (tLMethod instanceof o4d) {
                o4dVar = (o4d) tLMethod;
                B4 = j2;
            } else {
                o4d o4dVar2 = new o4d();
                o4dVar2.id = arrayList3;
                o4dVar2.peer = n1(j5);
                try {
                    nativeByteBuffer6 = new NativeByteBuffer(o4dVar2.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                    z8 = true;
                    nativeByteBuffer6 = null;
                }
                try {
                    nativeByteBuffer6.writeInt32(24);
                    nativeByteBuffer6.writeInt64(j5);
                    o4dVar2.serializeToStream(nativeByteBuffer6);
                } catch (Exception e2) {
                    e = e2;
                    z8 = true;
                    mk4.g(e, z8);
                    B4 = getMessagesStorage().B(nativeByteBuffer6);
                    o4dVar = o4dVar2;
                    getConnectionsManager().sendRequest(o4dVar, new el7(this, B4, b));
                    return;
                }
                B4 = getMessagesStorage().B(nativeByteBuffer6);
                o4dVar = o4dVar2;
            }
            getConnectionsManager().sendRequest(o4dVar, new el7(this, B4, b));
            return;
        }
        if (z10) {
            if (tLMethod instanceof k4d) {
                k4dVar = (k4d) tLMethod;
                B3 = j2;
                b3 = 1;
            } else {
                k4d k4dVar2 = new k4d();
                k4dVar2.id = new ArrayList<>();
                k4dVar2.id = arrayList3;
                k4dVar2.shortcut_id = i4;
                try {
                    nativeByteBuffer5 = new NativeByteBuffer(k4dVar2.getObjectSize() + 16);
                } catch (Exception e3) {
                    e = e3;
                    z6 = true;
                    nativeByteBuffer4 = null;
                }
                try {
                    nativeByteBuffer5.writeInt32(e38.n1);
                    nativeByteBuffer5.writeInt64(j5);
                    nativeByteBuffer5.writeInt32(i4);
                    k4dVar2.serializeToStream(nativeByteBuffer5);
                    z7 = true;
                } catch (Exception e4) {
                    e = e4;
                    nativeByteBuffer4 = nativeByteBuffer5;
                    z6 = true;
                    mk4.g(e, z6);
                    nativeByteBuffer5 = nativeByteBuffer4;
                    z7 = z6;
                    B3 = getMessagesStorage().B(nativeByteBuffer5);
                    k4dVar = k4dVar2;
                    b3 = z7;
                    getConnectionsManager().sendRequest(k4dVar, new el7(this, B3, b3));
                    return;
                }
                B3 = getMessagesStorage().B(nativeByteBuffer5);
                k4dVar = k4dVar2;
                b3 = z7;
            }
            getConnectionsManager().sendRequest(k4dVar, new el7(this, B3, b3));
            return;
        }
        if (j3 != 0) {
            if (tLMethod != null) {
                eycVar = (eyc) tLMethod;
                B2 = j2;
            } else {
                eyc eycVar2 = new eyc();
                eycVar2.id = arrayList3;
                eycVar2.channel = j1(j3);
                try {
                    nativeByteBuffer3 = new NativeByteBuffer(eycVar2.getObjectSize() + 12);
                } catch (Exception e5) {
                    e = e5;
                    z4 = true;
                    nativeByteBuffer3 = null;
                }
                try {
                    nativeByteBuffer3.writeInt32(24);
                    nativeByteBuffer3.writeInt64(j5);
                    eycVar2.serializeToStream(nativeByteBuffer3);
                } catch (Exception e6) {
                    e = e6;
                    z4 = true;
                    mk4.g(e, z4);
                    B2 = getMessagesStorage().B(nativeByteBuffer3);
                    eycVar = eycVar2;
                    getConnectionsManager().sendRequest(eycVar, new fl7(this, j3, B2, (byte) 0));
                    return;
                }
                B2 = getMessagesStorage().B(nativeByteBuffer3);
                eycVar = eycVar2;
            }
            getConnectionsManager().sendRequest(eycVar, new fl7(this, j3, B2, (byte) 0));
            return;
        }
        if (arrayList2 == null || encryptedChat == null || arrayList2.isEmpty()) {
            nativeByteBuffer = null;
        } else {
            nativeByteBuffer = null;
            getSecretChatHelper().t(encryptedChat, arrayList2, null);
        }
        if (tLMethod instanceof f4d) {
            f4dVar = (f4d) tLMethod;
            B = j2;
        } else {
            f4d f4dVar2 = new f4d();
            f4dVar2.id = arrayList3;
            f4dVar2.revoke = z;
            try {
                nativeByteBuffer2 = new NativeByteBuffer(f4dVar2.getObjectSize() + 12);
            } catch (Exception e7) {
                e = e7;
                nativeByteBuffer2 = nativeByteBuffer;
            }
            try {
                nativeByteBuffer2.writeInt32(24);
                nativeByteBuffer2.writeInt64(j5);
                f4dVar2.serializeToStream(nativeByteBuffer2);
            } catch (Exception e8) {
                e = e8;
                mk4.g(e, true);
                B = getMessagesStorage().B(nativeByteBuffer2);
                f4dVar = f4dVar2;
                getConnectionsManager().sendRequest(f4dVar, new el7(this, B, b2));
            }
            B = getMessagesStorage().B(nativeByteBuffer2);
            f4dVar = f4dVar2;
        }
        getConnectionsManager().sendRequest(f4dVar, new el7(this, B, b2));
    }

    public final void Z0() {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        int i = messagesStorage.r;
        at7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.J();
        int i2 = messagesStorage2.n;
        at7 messagesStorage3 = getMessagesStorage();
        messagesStorage3.J();
        a1(i, i2, messagesStorage3.s, false);
    }

    public final void Z3(long j, pic picVar) {
        fv6 fv6Var = new fv6(picVar.participants.size());
        boolean z = false;
        for (int i = 0; i < picVar.participants.size(); i++) {
            TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i);
            fv6Var.k(vh7.F1(channelParticipant.peer), channelParticipant);
        }
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zo6((Object) messagesStorage, j, (Object) fv6Var, (byte) 12));
        an.h3(new g91((Object) this, j, (Object) fv6Var, z, (byte) 5));
    }

    public final void Z4(boolean z) {
        ahc ahcVar = this.k5;
        if (ahcVar != null) {
            if (!ahcVar.sensitive_can_change) {
                return;
            } else {
                ahcVar.sensitive_enabled = z;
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
        iuc iucVar = new iuc();
        iucVar.sensitive_enabled = z;
        getConnectionsManager().sendRequest(iucVar, new cj2((byte) 2));
    }

    public final void a(long j, boolean z) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        if (dialog == null) {
            return;
        }
        if (z) {
            this.A0.k(j, dialog);
        } else {
            this.z0.k(j, dialog);
            this.y.remove(dialog);
            o5(null);
        }
        getNotificationCenter().k(e38.r, Boolean.TRUE);
    }

    public final void a0(long j, long j2, ArrayList arrayList) {
        getMessagesStorage().a.b(new yk7(this, arrayList, j2, j));
    }

    public final void a1(int i, int i2, int i3, boolean z) {
        if (c4b.n(this.currentAccount).a) {
            return;
        }
        r4(pxa.e, pxa.f);
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.J();
        if (messagesStorage.r == 0) {
            h3();
            return;
        }
        if (z || !this.d2) {
            byte b = 1;
            this.d2 = true;
            ijd ijdVar = new ijd();
            ijdVar.pts = i;
            ijdVar.date = i2;
            ijdVar.qts = i3;
            if (this.e2) {
                ijdVar.flags |= 1;
                if (a.n()) {
                    ijdVar.pts_total_limit = 5000;
                } else {
                    ijdVar.pts_total_limit = 1000;
                }
                this.e2 = false;
            }
            if (ijdVar.date == 0) {
                ijdVar.date = getConnectionsManager().getCurrentTime();
            }
            if (a41.a) {
                StringBuilder p = sw2.p("start getDifference with date = ", i2, " pts = ", i, " qts = ");
                p.append(i3);
                mk4.b(p.toString());
                mk4.b("getDifference: isUpdating = true");
            }
            getConnectionsManager().setIsUpdating(true);
            getConnectionsManager().sendRequest(ijdVar, new b17(this, i2, i3, b));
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
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0abd, code lost:
    
        if (getConnectionsManager().getCurrentTime() > r6) goto L427;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a3(TLRPC.TL_help_appConfig tL_help_appConfig) {
        int i;
        boolean z;
        char c;
        TLRPC.TL_jsonObject tL_jsonObject;
        int i2;
        boolean z2;
        int i3;
        int i4;
        TLRPC.TL_jsonObject tL_jsonObject2;
        boolean z3;
        long parseLong;
        boolean z4;
        int i5;
        boolean N4;
        HashMap hashMap;
        TLRPC.TL_jsonObject tL_jsonObject3;
        int i6;
        int i7;
        int i8;
        int i9;
        int intValue;
        int i10;
        ArrayList<TLRPC.TL_jsonObjectValue> arrayList;
        char c2;
        int i11;
        int i12;
        char c3;
        int i13;
        HashMap hashMap2;
        int i14;
        int i15;
        if (tL_help_appConfig != null) {
            TLRPC.JSONValue jSONValue = tL_help_appConfig.config;
            if (jSONValue instanceof TLRPC.TL_jsonObject) {
                TLRPC.TL_jsonObject tL_jsonObject4 = (TLRPC.TL_jsonObject) jSONValue;
                SharedPreferences.Editor edit = this.d4.edit();
                this.Q3 = new HashSet();
                this.d4.edit().remove("ignoreRestrictionReasons").apply();
                boolean a = this.r4.a(edit, tL_jsonObject4);
                int size = tL_jsonObject4.value.size();
                boolean z6 = a;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                TLRPC.TL_jsonObject tL_jsonObject5 = null;
                boolean z7 = false;
                while (i16 < size) {
                    TLRPC.TL_jsonObjectValue tL_jsonObjectValue = tL_jsonObject4.value.get(i16);
                    String str = tL_jsonObjectValue.key;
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
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue2 = tL_jsonObjectValue.value;
                            if (jSONValue2 instanceof TLRPC.TL_jsonString) {
                                try {
                                    parseLong = Long.parseLong(((TLRPC.TL_jsonString) jSONValue2).value);
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                if (parseLong != this.R3) {
                                    this.R3 = parseLong;
                                    edit.putLong("telegramAntispamUserId", parseLong);
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 1:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue3 = tL_jsonObjectValue.value;
                            if ((jSONValue3 instanceof TLRPC.TL_jsonBool) && (z4 = ((TLRPC.TL_jsonBool) jSONValue3).value) != this.s3) {
                                this.s3 = z4;
                                edit.putBoolean("showFiltersTooltip", z4);
                                getNotificationCenter().k(e38.S2, new Object[0]);
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 2:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet = new HashSet();
                            TLRPC.JSONValue jSONValue4 = tL_jsonObjectValue.value;
                            if (jSONValue4 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray = (TLRPC.TL_jsonArray) jSONValue4;
                                int size2 = tL_jsonArray.value.size();
                                for (int i19 = 0; i19 < size2; i19++) {
                                    TLRPC.JSONValue jSONValue5 = tL_jsonArray.value.get(i19);
                                    if (jSONValue5 instanceof TLRPC.TL_jsonString) {
                                        hashSet.add(((TLRPC.TL_jsonString) jSONValue5).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.Q3.equals(hashSet)) {
                                this.Q3 = hashSet;
                                edit.putStringSet("ignoreRestrictionReasons", hashSet);
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 3:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue6 = tL_jsonObjectValue.value;
                            if (jSONValue6 instanceof TLRPC.TL_jsonObject) {
                                tL_jsonObject5 = (TLRPC.TL_jsonObject) jSONValue6;
                                z6 = z2;
                                z7 = z3;
                                i18 = i4;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 4:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue7 = tL_jsonObjectValue.value;
                            if ((jSONValue7 instanceof TLRPC.TL_jsonNumber) && (i5 = (int) ((TLRPC.TL_jsonNumber) jSONValue7).value) > 0) {
                                pxa.v(i5 - 1);
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 5:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet2 = new HashSet();
                            TLRPC.JSONValue jSONValue8 = tL_jsonObjectValue.value;
                            if (jSONValue8 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray2 = (TLRPC.TL_jsonArray) jSONValue8;
                                int size3 = tL_jsonArray2.value.size();
                                for (int i20 = 0; i20 < size3; i20++) {
                                    TLRPC.JSONValue jSONValue9 = tL_jsonArray2.value.get(i20);
                                    if (jSONValue9 instanceof TLRPC.TL_jsonString) {
                                        hashSet2.add(((TLRPC.TL_jsonString) jSONValue9).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.E3.equals(hashSet2)) {
                                this.E3 = hashSet2;
                                edit.putStringSet("diceEmojies", hashSet2);
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 6:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue10 = tL_jsonObjectValue.value;
                            if (jSONValue10 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray3 = (TLRPC.TL_jsonArray) jSONValue10;
                                long[] jArr = new long[tL_jsonArray3.value.size()];
                                for (int i21 = 0; i21 < tL_jsonArray3.value.size(); i21++) {
                                    if (tL_jsonArray3.value.get(i21) instanceof TLRPC.TL_jsonNumber) {
                                        jArr[i21] = (long) ((TLRPC.TL_jsonNumber) tL_jsonArray3.value.get(i21)).value;
                                    }
                                }
                                if (!Arrays.equals(jArr, this.a4)) {
                                    this.a4 = jArr;
                                    edit.putString("tonStakediceStakeSuggestedAmounts", (String) DesugarArrays.stream(jArr).mapToObj(new gn7()).collect(Collectors.joining(",")));
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 7:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue11 = tL_jsonObjectValue.value;
                            if (jSONValue11 instanceof TLRPC.TL_jsonArray) {
                                N4 = N4("premiumFeaturesTypesToPosition", this.J0, edit, ((TLRPC.TL_jsonArray) jSONValue11).value);
                                z6 = z2 | N4;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case '\b':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue12 = tL_jsonObjectValue.value;
                            if (jSONValue12 instanceof TLRPC.TL_jsonArray) {
                                N4 = N4("businessFeaturesTypesToPosition", this.K0, edit, ((TLRPC.TL_jsonArray) jSONValue12).value);
                                z6 = z2 | N4;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case '\t':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            try {
                                hashMap = new HashMap();
                                TLRPC.JSONValue jSONValue13 = tL_jsonObjectValue.value;
                                if (jSONValue13 instanceof TLRPC.TL_jsonObject) {
                                    TLRPC.TL_jsonObject tL_jsonObject6 = (TLRPC.TL_jsonObject) jSONValue13;
                                    int size4 = tL_jsonObject6.value.size();
                                    int i22 = 0;
                                    while (i22 < size4) {
                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue2 = tL_jsonObject6.value.get(i22);
                                        TLRPC.JSONValue jSONValue14 = tL_jsonObjectValue2.value;
                                        if (jSONValue14 instanceof TLRPC.TL_jsonObject) {
                                            TLRPC.TL_jsonObject tL_jsonObject7 = (TLRPC.TL_jsonObject) jSONValue14;
                                            int size5 = tL_jsonObject7.value.size();
                                            int i23 = 0;
                                            int i24 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            int i25 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                            while (i23 < size5) {
                                                TLRPC.TL_jsonObjectValue tL_jsonObjectValue3 = tL_jsonObject7.value.get(i23);
                                                TLRPC.TL_jsonObject tL_jsonObject8 = tL_jsonObject6;
                                                if (tL_jsonObjectValue3.value instanceof TLRPC.TL_jsonNumber) {
                                                    i8 = size4;
                                                    if ("value".equals(tL_jsonObjectValue3.key)) {
                                                        i9 = size5;
                                                        i25 = (int) ((TLRPC.TL_jsonNumber) tL_jsonObjectValue3.value).value;
                                                    } else {
                                                        i9 = size5;
                                                        if ("frame_start".equals(tL_jsonObjectValue3.key)) {
                                                            i24 = (int) ((TLRPC.TL_jsonNumber) tL_jsonObjectValue3.value).value;
                                                        }
                                                    }
                                                } else {
                                                    i8 = size4;
                                                    i9 = size5;
                                                }
                                                i23++;
                                                size5 = i9;
                                                tL_jsonObject6 = tL_jsonObject8;
                                                size4 = i8;
                                            }
                                            tL_jsonObject3 = tL_jsonObject6;
                                            i6 = size4;
                                            if (i24 != Integer.MAX_VALUE && (i7 = i25) != Integer.MAX_VALUE) {
                                                hashMap.put(tL_jsonObjectValue2.key.replace("️", ""), new up7(i24, i7));
                                            }
                                        } else {
                                            tL_jsonObject3 = tL_jsonObject6;
                                            i6 = size4;
                                        }
                                        i22++;
                                        tL_jsonObject6 = tL_jsonObject3;
                                        size4 = i6;
                                    }
                                }
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            if (!this.G3.equals(hashMap)) {
                                this.G3 = hashMap;
                                SerializedData serializedData = new SerializedData();
                                serializedData.writeInt32(this.G3.size());
                                for (Map.Entry entry : this.G3.entrySet()) {
                                    serializedData.writeString((String) entry.getKey());
                                    up7 up7Var = (up7) entry.getValue();
                                    serializedData.writeInt32(up7Var.a);
                                    serializedData.writeInt32(up7Var.b);
                                }
                                edit.putString("diceSuccess", Base64.encodeToString(serializedData.toByteArray(), 0));
                                serializedData.cleanup();
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case '\n':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue15 = tL_jsonObjectValue.value;
                            if (jSONValue15 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray4 = (TLRPC.TL_jsonArray) jSONValue15;
                                int[][] iArr = new int[tL_jsonArray4.value.size()][];
                                for (int i26 = 0; i26 < tL_jsonArray4.value.size(); i26++) {
                                    if (tL_jsonArray4.value.get(i26) instanceof TLRPC.TL_jsonArray) {
                                        TLRPC.TL_jsonArray tL_jsonArray5 = (TLRPC.TL_jsonArray) tL_jsonArray4.value.get(i26);
                                        iArr[i26] = new int[tL_jsonArray5.value.size()];
                                        for (int i27 = 0; i27 < tL_jsonArray5.value.size(); i27++) {
                                            if (tL_jsonArray5.value.get(i27) instanceof TLRPC.TL_jsonNumber) {
                                                iArr[i26][i27] = (int) ((TLRPC.TL_jsonNumber) tL_jsonArray5.value.get(i27)).value;
                                            }
                                        }
                                    }
                                }
                                if (!Arrays.deepEquals(iArr, this.b4)) {
                                    this.b4 = iArr;
                                    edit.putString("stargiftsCraftAttributesPermilles", (String) DesugarArrays.stream(iArr).map(new k20((byte) 14)).collect(Collectors.joining(",,")));
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 11:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            ArrayList arrayList2 = new ArrayList();
                            TLRPC.JSONValue jSONValue16 = tL_jsonObjectValue.value;
                            if (jSONValue16 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray6 = (TLRPC.TL_jsonArray) jSONValue16;
                                int size6 = tL_jsonArray6.value.size();
                                for (int i28 = 0; i28 < size6; i28++) {
                                    TLRPC.JSONValue jSONValue17 = tL_jsonArray6.value.get(i28);
                                    if (jSONValue17 instanceof TLRPC.TL_jsonString) {
                                        arrayList2.add(((TLRPC.TL_jsonString) jSONValue17).value.replace("️", ""));
                                    }
                                }
                            }
                            if (!this.D3.equals(arrayList2)) {
                                this.D3 = arrayList2;
                                SerializedData serializedData2 = new SerializedData();
                                serializedData2.writeInt32(this.D3.size());
                                int size7 = this.D3.size();
                                for (int i29 = 0; i29 < size7; i29++) {
                                    serializedData2.writeString((String) this.D3.get(i29));
                                }
                                edit.putString("gifSearchEmojies", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case '\f':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue18 = tL_jsonObjectValue.value;
                            if (jSONValue18 instanceof TLRPC.TL_jsonString) {
                                TLRPC.TL_jsonString tL_jsonString = (TLRPC.TL_jsonString) jSONValue18;
                                if (!TextUtils.equals(tL_jsonString.value, this.X3)) {
                                    String str2 = tL_jsonString.value;
                                    this.X3 = str2;
                                    edit.putString("storiesPosting", str2);
                                    z6 = true;
                                    z7 = true;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case '\r':
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue19 = tL_jsonObjectValue.value;
                            if (jSONValue19 instanceof TLRPC.TL_jsonString) {
                                String str3 = ((TLRPC.TL_jsonString) jSONValue19).value;
                                if (!Objects.equals(a41.h, str3)) {
                                    a41.h = str3;
                                    edit.putString("googleAuthClientId", str3);
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 14:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue20 = tL_jsonObjectValue.value;
                            if (jSONValue20 instanceof TLRPC.TL_jsonNumber) {
                                double d = ((TLRPC.TL_jsonNumber) jSONValue20).value;
                                if (d != this.m3) {
                                    int i30 = (int) d;
                                    this.m3 = i30;
                                    edit.putInt("updateCheckDelay", i30);
                                }
                                z6 = z2;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            } else {
                                if ((jSONValue20 instanceof TLRPC.TL_jsonString) && (intValue = Utilities.z(((TLRPC.TL_jsonString) jSONValue20).value).intValue()) != this.m3) {
                                    this.m3 = intValue;
                                    edit.putInt("updateCheckDelay", intValue);
                                }
                                z6 = z2;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                            }
                            z6 = true;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 15:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue21 = tL_jsonObjectValue.value;
                            if (jSONValue21 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray7 = (TLRPC.TL_jsonArray) jSONValue21;
                                int size8 = tL_jsonArray7.value.size() * 7;
                                int[] iArr2 = new int[size8];
                                int i31 = 0;
                                while (i31 < tL_jsonArray7.value.size()) {
                                    TLRPC.JSONValue jSONValue22 = tL_jsonArray7.value.get(i31);
                                    if (jSONValue22 instanceof TLRPC.TL_jsonObject) {
                                        ArrayList<TLRPC.TL_jsonObjectValue> arrayList3 = ((TLRPC.TL_jsonObject) jSONValue22).value;
                                        int size9 = arrayList3.size();
                                        for (int i32 = 0; i32 < size9; i32 = i12) {
                                            int i33 = i32 + 1;
                                            TLRPC.TL_jsonObjectValue tL_jsonObjectValue4 = arrayList3.get(i32);
                                            TLRPC.JSONValue jSONValue23 = tL_jsonObjectValue4.value;
                                            if (jSONValue23 instanceof TLRPC.TL_jsonNumber) {
                                                i10 = i31;
                                                arrayList = arrayList3;
                                                int i34 = (int) ((TLRPC.TL_jsonNumber) jSONValue23).value;
                                                String str4 = tL_jsonObjectValue4.key;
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
                                                    iArr2[(i10 * 7) + i13] = i34;
                                                }
                                            } else {
                                                i10 = i31;
                                                arrayList = arrayList3;
                                                if (jSONValue23 instanceof TLRPC.TL_jsonString) {
                                                    String str5 = ((TLRPC.TL_jsonString) jSONValue23).value;
                                                    String str6 = tL_jsonObjectValue4.key;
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
                                                            i12 = i33;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            i12 = i33;
                                                        }
                                                        try {
                                                            iArr2[(i10 * 7) + i11] = (int) Long.parseLong("FF" + str5, 16);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            mk4.g(e, true);
                                                            i31 = i10;
                                                            arrayList3 = arrayList;
                                                        }
                                                        i31 = i10;
                                                        arrayList3 = arrayList;
                                                    }
                                                }
                                            }
                                            i12 = i33;
                                            i31 = i10;
                                            arrayList3 = arrayList;
                                        }
                                    }
                                    i31++;
                                }
                                int[] iArr3 = this.Z3;
                                if (iArr3 != null && size8 == iArr3.length) {
                                    for (int i35 = 0; i35 < size8; i35++) {
                                        if (iArr2[i35] == iArr3[i35]) {
                                        }
                                    }
                                }
                                this.Z3 = iArr2;
                                edit.putString("starsGroupcallMessageLimits", (String) DesugarArrays.stream(iArr2).mapToObj(new nl7((byte) 1)).collect(Collectors.joining(",")));
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 16:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue24 = tL_jsonObjectValue.value;
                            if (jSONValue24 instanceof TLRPC.TL_jsonNumber) {
                                i18 = (int) ((TLRPC.TL_jsonNumber) jSONValue24).value;
                                z6 = z2;
                                z7 = z3;
                                tL_jsonObject5 = tL_jsonObject2;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 17:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue25 = tL_jsonObjectValue.value;
                            if (jSONValue25 instanceof TLRPC.TL_jsonNumber) {
                                i17 = (int) ((TLRPC.TL_jsonNumber) jSONValue25).value;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 18:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet3 = new HashSet();
                            TLRPC.JSONValue jSONValue26 = tL_jsonObjectValue.value;
                            if (jSONValue26 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList4 = ((TLRPC.TL_jsonArray) jSONValue26).value;
                                for (int i36 = 0; i36 < arrayList4.size(); i36++) {
                                    if (arrayList4.get(i36) instanceof TLRPC.TL_jsonNumber) {
                                        hashSet3.add(Long.valueOf((long) ((TLRPC.TL_jsonNumber) arrayList4.get(i36)).value));
                                    }
                                }
                            }
                            if (!hashSet3.equals(this.Y3)) {
                                this.Y3 = hashSet3;
                                edit.putStringSet("whitelistedBots", (Set) Collection.-EL.stream(hashSet3).map(new k20((byte) 13)).collect(Collectors.toCollection(new vo1((byte) 1))));
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 19:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            TLRPC.JSONValue jSONValue27 = tL_jsonObjectValue.value;
                            if (jSONValue27 instanceof TLRPC.TL_jsonBool) {
                                TLRPC.TL_jsonBool tL_jsonBool = (TLRPC.TL_jsonBool) jSONValue27;
                                if (tL_jsonBool.value != this.t3) {
                                    this.t3 = tL_jsonBool.value;
                                    edit.putBoolean("databaseMigrationEnabled", this.t3);
                                    if (this.t3) {
                                        at7 messagesStorage = getMessagesStorage();
                                        messagesStorage.a.b(new xq7(messagesStorage, (byte) 21));
                                    }
                                    z6 = true;
                                    z7 = z3;
                                    i18 = i4;
                                    tL_jsonObject5 = tL_jsonObject2;
                                    break;
                                }
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                        case 20:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            HashSet hashSet4 = new HashSet();
                            TLRPC.JSONValue jSONValue28 = tL_jsonObjectValue.value;
                            if (jSONValue28 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray8 = (TLRPC.TL_jsonArray) jSONValue28;
                                int size10 = tL_jsonArray8.value.size();
                                for (int i37 = 0; i37 < size10; i37++) {
                                    TLRPC.JSONValue jSONValue29 = tL_jsonArray8.value.get(i37);
                                    if (jSONValue29 instanceof TLRPC.TL_jsonString) {
                                        hashSet4.add(((TLRPC.TL_jsonString) jSONValue29).value.toLowerCase());
                                    }
                                }
                            }
                            if (!this.P3.equals(hashSet4)) {
                                this.P3 = hashSet4;
                                edit.putStringSet("webAppAllowedProtocols", hashSet4);
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                                z6 = true;
                                break;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 21:
                            tL_jsonObject = tL_jsonObject4;
                            try {
                                hashMap2 = new HashMap();
                                TLRPC.JSONValue jSONValue30 = tL_jsonObjectValue.value;
                                if (jSONValue30 instanceof TLRPC.TL_jsonObject) {
                                    TLRPC.TL_jsonObject tL_jsonObject9 = (TLRPC.TL_jsonObject) jSONValue30;
                                    int size11 = tL_jsonObject9.value.size();
                                    int i38 = 0;
                                    while (i38 < size11) {
                                        i2 = size;
                                        try {
                                            TLRPC.TL_jsonObjectValue tL_jsonObjectValue5 = tL_jsonObject9.value.get(i38);
                                            TLRPC.TL_jsonObject tL_jsonObject10 = tL_jsonObject9;
                                            TLRPC.JSONValue jSONValue31 = tL_jsonObjectValue5.value;
                                            int i39 = size11;
                                            if (jSONValue31 instanceof TLRPC.TL_jsonObject) {
                                                TLRPC.TL_jsonObject tL_jsonObject11 = (TLRPC.TL_jsonObject) jSONValue31;
                                                int size12 = tL_jsonObject11.value.size();
                                                z2 = z6;
                                                i3 = i16;
                                                i4 = i18;
                                                tL_jsonObject2 = tL_jsonObject5;
                                                z3 = z7;
                                                i14 = i38;
                                                long j = 0;
                                                long j2 = 0;
                                                int i40 = 0;
                                                String str7 = null;
                                                while (i40 < size12) {
                                                    int i41 = size12;
                                                    try {
                                                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue6 = tL_jsonObject11.value.get(i40);
                                                        TLRPC.TL_jsonObject tL_jsonObject12 = tL_jsonObject11;
                                                        if (tL_jsonObjectValue6.value instanceof TLRPC.TL_jsonString) {
                                                            i15 = i40;
                                                            if ("id".equals(tL_jsonObjectValue6.key)) {
                                                                j2 = Utilities.A(((TLRPC.TL_jsonString) tL_jsonObjectValue6.value).value).longValue();
                                                            } else if ("access_hash".equals(tL_jsonObjectValue6.key)) {
                                                                j = Utilities.A(((TLRPC.TL_jsonString) tL_jsonObjectValue6.value).value).longValue();
                                                            } else if ("file_reference_base64".equals(tL_jsonObjectValue6.key)) {
                                                                str7 = ((TLRPC.TL_jsonString) tL_jsonObjectValue6.value).value;
                                                            }
                                                        } else {
                                                            i15 = i40;
                                                        }
                                                        i40 = i15 + 1;
                                                        size12 = i41;
                                                        tL_jsonObject11 = tL_jsonObject12;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        mk4.g(e, true);
                                                        z6 = z2;
                                                        z7 = z3;
                                                        i18 = i4;
                                                        tL_jsonObject5 = tL_jsonObject2;
                                                        i16 = i3 + 1;
                                                        tL_jsonObject4 = tL_jsonObject;
                                                        size = i2;
                                                    }
                                                }
                                                if (j2 != 0 && j != 0 && str7 != null) {
                                                    String replace = tL_jsonObjectValue5.key.replace("️", "");
                                                    vp7 vp7Var = new vp7();
                                                    vp7Var.a = j2;
                                                    vp7Var.b = j;
                                                    vp7Var.c = Base64.decode(str7, 8);
                                                    hashMap2.put(replace, vp7Var);
                                                }
                                            } else {
                                                z2 = z6;
                                                i3 = i16;
                                                i4 = i18;
                                                tL_jsonObject2 = tL_jsonObject5;
                                                z3 = z7;
                                                i14 = i38;
                                            }
                                            i38 = i14 + 1;
                                            tL_jsonObject9 = tL_jsonObject10;
                                            size11 = i39;
                                            size = i2;
                                            z6 = z2;
                                            z7 = z3;
                                            i18 = i4;
                                            tL_jsonObject5 = tL_jsonObject2;
                                            i16 = i3;
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = z6;
                                            i3 = i16;
                                            i4 = i18;
                                            tL_jsonObject2 = tL_jsonObject5;
                                            z3 = z7;
                                            mk4.g(e, true);
                                            z6 = z2;
                                            z7 = z3;
                                            i18 = i4;
                                            tL_jsonObject5 = tL_jsonObject2;
                                            i16 = i3 + 1;
                                            tL_jsonObject4 = tL_jsonObject;
                                            size = i2;
                                        }
                                    }
                                }
                                i2 = size;
                                z2 = z6;
                                i3 = i16;
                                i4 = i18;
                                tL_jsonObject2 = tL_jsonObject5;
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
                                    vp7 vp7Var2 = (vp7) entry2.getValue();
                                    serializedData3.writeInt64(vp7Var2.a);
                                    serializedData3.writeInt64(vp7Var2.b);
                                    serializedData3.writeByteArray(vp7Var2.c);
                                }
                                edit.putString("emojiSounds", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                                z6 = true;
                                z7 = z3;
                                i18 = i4;
                                tL_jsonObject5 = tL_jsonObject2;
                            }
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        case 22:
                            HashSet hashSet5 = new HashSet();
                            TLRPC.JSONValue jSONValue32 = tL_jsonObjectValue.value;
                            if (jSONValue32 instanceof TLRPC.TL_jsonArray) {
                                TLRPC.TL_jsonArray tL_jsonArray9 = (TLRPC.TL_jsonArray) jSONValue32;
                                int size13 = tL_jsonArray9.value.size();
                                int i42 = 0;
                                while (i42 < size13) {
                                    TLRPC.JSONValue jSONValue33 = tL_jsonArray9.value.get(i42);
                                    TLRPC.TL_jsonObject tL_jsonObject13 = tL_jsonObject4;
                                    if (jSONValue33 instanceof TLRPC.TL_jsonString) {
                                        hashSet5.add(((TLRPC.TL_jsonString) jSONValue33).value.toLowerCase());
                                    }
                                    i42++;
                                    tL_jsonObject4 = tL_jsonObject13;
                                }
                            }
                            tL_jsonObject = tL_jsonObject4;
                            if (!this.S3.equals(hashSet5)) {
                                this.S3 = hashSet5;
                                edit.putStringSet("starrefStartParamPrefixes", hashSet5);
                                i2 = size;
                                i3 = i16;
                                z6 = true;
                                break;
                            }
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                        default:
                            tL_jsonObject = tL_jsonObject4;
                            i2 = size;
                            z2 = z6;
                            i3 = i16;
                            i4 = i18;
                            tL_jsonObject2 = tL_jsonObject5;
                            z3 = z7;
                            z6 = z2;
                            z7 = z3;
                            i18 = i4;
                            tL_jsonObject5 = tL_jsonObject2;
                            break;
                    }
                    i16 = i3 + 1;
                    tL_jsonObject4 = tL_jsonObject;
                    size = i2;
                }
                boolean z8 = z6;
                int i43 = i18;
                TLRPC.TL_jsonObject tL_jsonObject14 = tL_jsonObject5;
                boolean z9 = z7;
                if (i17 != this.M3) {
                    this.M3 = i17;
                    edit.putInt("transcribeAudioTrialWeeklyNumber", i17);
                    if (this.O3 <= 0) {
                        if (i43 != 0) {
                            i = i43;
                        } else {
                            i = i43;
                        }
                        this.O3 = i17;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i17);
                        z = true;
                    } else {
                        i = i43;
                    }
                    if (this.O3 > i17) {
                        this.O3 = i17;
                        edit.putInt("transcribeAudioTrialCurrentNumber", i17);
                    }
                    z = true;
                } else {
                    i = i43;
                    z = z8;
                }
                if (i != this.N3) {
                    this.N3 = i;
                    edit.putInt("transcribeAudioTrialCooldownUntil", i);
                    an.h3(new sl7(this, (byte) 9));
                    z = true;
                }
                if (z) {
                    edit.apply();
                    an.h3(new sl7(this, (byte) 23));
                }
                if (tL_jsonObject14 != null) {
                    for (int i44 = 0; i44 < tL_jsonObject14.value.size(); i44++) {
                        TLRPC.TL_jsonObjectValue tL_jsonObjectValue7 = tL_jsonObject14.value.get(i44);
                        if ("settings_mask".equals(tL_jsonObjectValue7.key)) {
                            TLRPC.JSONValue jSONValue34 = tL_jsonObjectValue7.value;
                            if (jSONValue34 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList5 = ((TLRPC.TL_jsonArray) jSONValue34).value;
                                try {
                                    il6.a = (int) ((TLRPC.TL_jsonNumber) arrayList5.get(0)).value;
                                    il6.b = (int) ((TLRPC.TL_jsonNumber) arrayList5.get(1)).value;
                                    il6.c = (int) ((TLRPC.TL_jsonNumber) arrayList5.get(2)).value;
                                } catch (Exception e8) {
                                    mk4.g(e8, true);
                                }
                            }
                        }
                        if ("battery_low".equals(tL_jsonObjectValue7.key)) {
                            TLRPC.JSONValue jSONValue35 = tL_jsonObjectValue7.value;
                            if (jSONValue35 instanceof TLRPC.TL_jsonArray) {
                                ArrayList<TLRPC.JSONValue> arrayList6 = ((TLRPC.TL_jsonArray) jSONValue35).value;
                                try {
                                    il6.d = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(0)).value;
                                    il6.e = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(1)).value;
                                    il6.f = (int) ((TLRPC.TL_jsonNumber) arrayList6.get(2)).value;
                                } catch (Exception e9) {
                                    mk4.g(e9, true);
                                }
                            }
                        }
                    }
                    il6.g();
                }
                this.r4.b();
                if (z9) {
                    an.h3(new sl7(this, (byte) 24));
                }
                Utilities.d.b(new y3b(c4b.n(this.currentAccount), (byte) 2));
            }
        }
        an.r(this.F4);
        an.i3(this.F4, 240010L);
    }

    public final void a4(final TLRPC.messages_Dialogs messages_dialogs, final ArrayList arrayList, final ArrayList arrayList2, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2, final boolean z3) {
        Utilities.d.b(new Runnable() { // from class: om7
            /* JADX WARN: Code restructure failed: missing block: B:182:0x0462, code lost:
            
                if (r6 == r4.id) goto L196;
             */
            /* JADX WARN: Code restructure failed: missing block: B:65:0x0186, code lost:
            
                if (r8 == (-r5.id)) goto L73;
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x01a2, code lost:
            
                if (r5.migrated_to != null) goto L65;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:199:0x04cb  */
            /* JADX WARN: Removed duplicated region for block: B:202:0x04f6  */
            /* JADX WARN: Removed duplicated region for block: B:205:0x04ce  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x01c8  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z4;
                int i5;
                SparseArray sparseArray;
                TLRPC.messages_Dialogs messages_dialogs2;
                fv6 fv6Var;
                TLRPC.Message message;
                byte b;
                ConcurrentHashMap concurrentHashMap;
                int i6;
                fv6 fv6Var2;
                fv6 fv6Var3;
                fv6 fv6Var4;
                fv6 fv6Var5;
                fv6 fv6Var6;
                ConcurrentHashMap concurrentHashMap2;
                ArrayList arrayList3;
                int i7;
                ConcurrentHashMap concurrentHashMap3;
                ConcurrentHashMap concurrentHashMap4;
                byte b2;
                fv6 fv6Var7;
                fv6 fv6Var8;
                fv6 fv6Var9;
                boolean z6;
                TLRPC.Chat chat;
                Integer num;
                TLRPC.Message message2;
                int i8;
                TLRPC.messages_Dialogs messages_dialogs3;
                int i9;
                fv6 fv6Var10;
                byte b3;
                ConcurrentHashMap concurrentHashMap5;
                int i10;
                long j;
                long j2;
                long j3;
                long j4;
                int i11;
                int i12;
                int i13;
                long j5;
                int i14;
                long j6;
                int i15;
                int i16;
                int i17;
                TLRPC.Message message3;
                fv6 fv6Var11;
                fv6 fv6Var12;
                ArrayList arrayList4;
                final kq7 kq7Var = kq7.this;
                final int i18 = i;
                final byte b4 = i4;
                final TLRPC.messages_Dialogs messages_dialogs4 = messages_dialogs;
                final boolean z7 = z3;
                final ArrayList arrayList5 = arrayList2;
                final boolean z8 = z;
                final int i19 = i3;
                ArrayList arrayList6 = arrayList;
                int i20 = i2;
                boolean z9 = z2;
                ConcurrentHashMap concurrentHashMap6 = kq7Var.V;
                ConcurrentHashMap concurrentHashMap7 = kq7Var.U;
                boolean z10 = kq7Var.L4;
                if (kq7Var.g2) {
                    z4 = z9;
                    i5 = 0;
                } else {
                    i5 = 0;
                    z4 = z9;
                    Utilities.d.b(new ep7(kq7Var, null, null, (byte) 2));
                    kq7Var.g2 = true;
                }
                if (a41.a) {
                    StringBuilder p = sw2.p("loaded folderId ", i18, " loadType ", b4, " count ");
                    p.append(messages_dialogs4.dialogs.size());
                    mk4.b(p.toString());
                }
                int i21 = (b4 == z10 || b4 == 4) ? 1 : i5;
                if (i21 == 0 && !z7) {
                    kq7Var.o(messages_dialogs4.dialogs);
                }
                if (b4 == 4 && messages_dialogs4.dialogs.isEmpty()) {
                    an.h3(new sl7(kq7Var, (byte) 26));
                    return;
                }
                final long[] g = kq7Var.getUserConfig().g(i18);
                if (b4 == z10 && messages_dialogs4.dialogs.size() == 0) {
                    an.h3(new Runnable() { // from class: jn7
                        @Override // java.lang.Runnable
                        public final void run() {
                            kq7 kq7Var2 = kq7.this;
                            SparseBooleanArray sparseBooleanArray = kq7Var2.a2;
                            SparseBooleanArray sparseBooleanArray2 = kq7Var2.Z1;
                            kq7Var2.q4(messages_dialogs4.users, true);
                            ArrayList arrayList7 = arrayList5;
                            if (arrayList7 != null) {
                                for (int i22 = 0; i22 < arrayList7.size(); i22++) {
                                    long j7 = ((TLRPC.UserFull) arrayList7.get(i22)).id;
                                    kq7Var2.g1.k(j7, (TLRPC.UserFull) arrayList7.get(i22));
                                    kq7Var2.o4.O(j7);
                                }
                            }
                            SparseBooleanArray sparseBooleanArray3 = kq7Var2.Y1;
                            int i23 = i18;
                            sparseBooleanArray3.put(i23, false);
                            if (z8) {
                                sparseBooleanArray2.put(i23, false);
                                sparseBooleanArray.put(i23, false);
                            } else if (g[0] == 2147483647L) {
                                if (i23 == 0) {
                                    kq7Var2.R = TLObject.FLAG_31;
                                }
                                sparseBooleanArray2.put(i23, true);
                                sparseBooleanArray.put(i23, true);
                            } else {
                                kq7Var2.i3(i23, 0, i19, false, null);
                            }
                            kq7Var2.getNotificationCenter().k(e38.r, new Object[0]);
                        }
                    });
                    return;
                }
                long[] jArr = g;
                fv6 fv6Var13 = new fv6();
                fv6 fv6Var14 = new fv6();
                fv6 fv6Var15 = new fv6();
                fv6 fv6Var16 = new fv6();
                int i22 = i5;
                while (i22 < messages_dialogs4.users.size()) {
                    TLRPC.User user = messages_dialogs4.users.get(i22);
                    fv6Var15.k(user.id, user);
                    i22++;
                    jArr = jArr;
                    fv6Var13 = fv6Var13;
                }
                fv6 fv6Var17 = fv6Var13;
                long[] jArr2 = jArr;
                int i23 = i5;
                while (i23 < messages_dialogs4.chats.size()) {
                    TLRPC.Chat chat2 = messages_dialogs4.chats.get(i23);
                    fv6Var16.k(chat2.id, chat2);
                    i23++;
                    concurrentHashMap6 = concurrentHashMap6;
                    concurrentHashMap7 = concurrentHashMap7;
                }
                ConcurrentHashMap concurrentHashMap8 = concurrentHashMap6;
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap7;
                if (arrayList6 != null) {
                    sparseArray = new SparseArray();
                    int size = arrayList6.size();
                    int i24 = i5;
                    while (i24 < size) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(i24);
                        sparseArray.put(encryptedChat.id, encryptedChat);
                        i24++;
                        arrayList6 = arrayList6;
                    }
                } else {
                    sparseArray = null;
                }
                final ArrayList arrayList7 = arrayList6;
                if (b4 == z10) {
                    kq7Var.X1.put(i18, i20 + i19);
                }
                ArrayList arrayList8 = new ArrayList();
                int i25 = i5;
                TLRPC.Message message4 = null;
                fv6 fv6Var18 = fv6Var15;
                fv6 fv6Var19 = fv6Var16;
                while (i25 < messages_dialogs4.messages.size()) {
                    TLRPC.Message message5 = messages_dialogs4.messages.get(i25);
                    int i26 = i25;
                    int i27 = message5.date;
                    ConcurrentHashMap concurrentHashMap10 = concurrentHashMap8;
                    if (i27 == 0) {
                        fv6Var11 = fv6Var18;
                        fv6Var12 = fv6Var19;
                    } else {
                        if (message4 == null || i27 < message4.date) {
                            message4 = message5;
                        }
                        TLRPC.Peer peer = message5.peer_id;
                        TLRPC.Message message6 = message4;
                        long j7 = peer.channel_id;
                        if (j7 != 0) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) fv6Var19.f(j7);
                            if (chat3 == null || !chat3.left) {
                                message3 = message6;
                            } else {
                                long j8 = kq7Var.x2;
                                message3 = message6;
                                if (j8 != 0) {
                                }
                                fv6Var11 = fv6Var18;
                                fv6Var12 = fv6Var19;
                            }
                            fv6Var11 = fv6Var18;
                            fv6Var12 = fv6Var19;
                            vh7 vh7Var = new vh7(kq7Var.currentAccount, message5, fv6Var11, fv6Var12, false, false);
                            arrayList8.add(vh7Var);
                            long E0 = vh7.E0(vh7Var.k);
                            arrayList4 = (ArrayList) fv6Var14.f(E0);
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList(1);
                            }
                            arrayList4.add(vh7Var);
                            fv6Var14.k(E0, arrayList4);
                        } else {
                            message3 = message6;
                            long j9 = peer.chat_id;
                            if (j9 != 0) {
                                TLRPC.Chat chat4 = (TLRPC.Chat) fv6Var19.f(j9);
                                if (chat4 != null) {
                                }
                            }
                            fv6Var11 = fv6Var18;
                            fv6Var12 = fv6Var19;
                            vh7 vh7Var2 = new vh7(kq7Var.currentAccount, message5, fv6Var11, fv6Var12, false, false);
                            arrayList8.add(vh7Var2);
                            long E02 = vh7.E0(vh7Var2.k);
                            arrayList4 = (ArrayList) fv6Var14.f(E02);
                            if (arrayList4 == null) {
                            }
                            arrayList4.add(vh7Var2);
                            fv6Var14.k(E02, arrayList4);
                        }
                        message4 = message3;
                    }
                    i25 = i26 + 1;
                    fv6Var18 = fv6Var11;
                    fv6Var19 = fv6Var12;
                    concurrentHashMap8 = concurrentHashMap10;
                }
                ConcurrentHashMap concurrentHashMap11 = concurrentHashMap8;
                fv6 fv6Var20 = fv6Var18;
                fv6 fv6Var21 = fv6Var19;
                if (z7 || z4 || jArr2[i5] == -1 || b4 != 0) {
                    messages_dialogs2 = messages_dialogs4;
                    fv6Var = fv6Var14;
                    message = message4;
                    b = z10 ? 1 : 0;
                    concurrentHashMap = concurrentHashMap9;
                    i6 = i20;
                    fv6Var2 = fv6Var20;
                    fv6Var3 = fv6Var21;
                    fv6Var4 = fv6Var17;
                } else {
                    int m = kq7Var.getUserConfig().m(i18);
                    int size2 = messages_dialogs4.dialogs.size() - 1;
                    TLRPC.Message message7 = null;
                    while (size2 >= 0 && message7 == null) {
                        TLRPC.Dialog dialog = messages_dialogs4.dialogs.get(size2);
                        if (dialog.pinned || dialog.top_message == 0) {
                            i15 = i18;
                            i16 = m;
                        } else {
                            long n = dm3.n(dialog.peer);
                            i15 = i18;
                            i16 = m;
                            int i28 = i5;
                            while (i28 < messages_dialogs4.messages.size()) {
                                TLRPC.Message message8 = messages_dialogs4.messages.get(i28);
                                int i29 = i28;
                                i17 = size2;
                                if (message8.id == dialog.top_message && message8.date != 0 && vh7.E0(message8) == n) {
                                    message7 = message8;
                                    break;
                                } else {
                                    i28 = i29 + 1;
                                    size2 = i17;
                                }
                            }
                        }
                        i17 = size2;
                        size2 = i17 - 1;
                        m = i16;
                        i18 = i15;
                    }
                    int i30 = i18;
                    int i31 = m;
                    if (message7 == null) {
                        message7 = message4;
                    }
                    if (message7 == null || message7.id == jArr2[i5]) {
                        messages_dialogs3 = messages_dialogs4;
                        i9 = Integer.MAX_VALUE;
                        fv6Var10 = fv6Var14;
                        message = message4;
                        b3 = z10 ? 1 : 0;
                        concurrentHashMap5 = concurrentHashMap9;
                        i10 = i5;
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                        j4 = 0;
                        i11 = i31;
                    } else {
                        int size3 = messages_dialogs4.dialogs.size() + i31;
                        int i32 = message7.id;
                        i10 = message7.date;
                        long j10 = message7.peer_id.channel_id;
                        if (j10 != 0) {
                            int i33 = i5;
                            while (true) {
                                if (i33 >= messages_dialogs4.chats.size()) {
                                    i12 = i32;
                                    i13 = size3;
                                    j6 = 0;
                                    break;
                                }
                                TLRPC.Chat chat5 = messages_dialogs4.chats.get(i33);
                                i12 = i32;
                                i13 = size3;
                                if (chat5.id == j10) {
                                    j6 = chat5.access_hash;
                                    break;
                                } else {
                                    i33++;
                                    size3 = i13;
                                    i32 = i12;
                                }
                            }
                            messages_dialogs3 = messages_dialogs4;
                            fv6Var10 = fv6Var14;
                            message = message4;
                            b3 = z10 ? 1 : 0;
                            j3 = j10;
                            j = 0;
                            j2 = 0;
                        } else {
                            i12 = i32;
                            i13 = size3;
                            TLRPC.Peer peer2 = message4.peer_id;
                            long j11 = peer2.chat_id;
                            if (j11 != 0) {
                                int i34 = i5;
                                while (true) {
                                    if (i34 >= messages_dialogs4.chats.size()) {
                                        i14 = i10;
                                        j6 = 0;
                                        break;
                                    }
                                    TLRPC.Chat chat6 = messages_dialogs4.chats.get(i34);
                                    i14 = i10;
                                    if (chat6.id == j11) {
                                        j6 = chat6.access_hash;
                                        break;
                                    } else {
                                        i34++;
                                        i10 = i14;
                                    }
                                }
                                messages_dialogs3 = messages_dialogs4;
                                fv6Var10 = fv6Var14;
                                message = message4;
                                i10 = i14;
                                b3 = z10 ? 1 : 0;
                                j2 = j11;
                                j = 0;
                                j3 = 0;
                            } else {
                                long j12 = peer2.user_id;
                                if (j12 != 0) {
                                    int i35 = i5;
                                    while (true) {
                                        if (i35 >= messages_dialogs4.users.size()) {
                                            j5 = 0;
                                            break;
                                        }
                                        TLRPC.User user2 = messages_dialogs4.users.get(i35);
                                        if (user2.id == j12) {
                                            j5 = user2.access_hash;
                                            break;
                                        }
                                        i35++;
                                    }
                                    messages_dialogs3 = messages_dialogs4;
                                    fv6Var10 = fv6Var14;
                                    message = message4;
                                    b3 = z10 ? 1 : 0;
                                    j3 = 0;
                                    i11 = i13;
                                    i9 = i12;
                                    concurrentHashMap5 = concurrentHashMap9;
                                    j4 = j5;
                                    i10 = i10;
                                    j2 = 0;
                                    j = j12;
                                } else {
                                    i11 = i13;
                                    messages_dialogs3 = messages_dialogs4;
                                    fv6Var10 = fv6Var14;
                                    message = message4;
                                    i10 = i10;
                                    b3 = z10 ? 1 : 0;
                                    j = 0;
                                    j2 = 0;
                                    j3 = 0;
                                    i9 = i12;
                                    concurrentHashMap5 = concurrentHashMap9;
                                    j4 = 0;
                                }
                            }
                        }
                        long j13 = j6;
                        i11 = i13;
                        i9 = i12;
                        concurrentHashMap5 = concurrentHashMap9;
                        j4 = j13;
                    }
                    i6 = i20;
                    fv6Var2 = fv6Var20;
                    fv6Var3 = fv6Var21;
                    concurrentHashMap = concurrentHashMap5;
                    b = b3;
                    fv6Var = fv6Var10;
                    fv6Var4 = fv6Var17;
                    messages_dialogs2 = messages_dialogs3;
                    int i36 = i11;
                    i18 = i30;
                    kq7Var.getUserConfig().w(i18, i9, i10, j, j2, j3, j4);
                    kq7Var.getUserConfig().y(i18, i36);
                    kq7Var.getUserConfig().u(false);
                }
                ArrayList arrayList9 = new ArrayList();
                final TLRPC.messages_Dialogs messages_dialogs5 = messages_dialogs2;
                int i37 = 0;
                while (i37 < messages_dialogs5.dialogs.size()) {
                    TLRPC.Dialog dialog2 = messages_dialogs5.dialogs.get(i37);
                    dm3.w(dialog2);
                    long j14 = dialog2.id;
                    if (j14 == 0 || (dm3.B(j14) && sparseArray != null && sparseArray.get((int) (dialog2.id & 4294967295L)) == null)) {
                        arrayList3 = arrayList9;
                        i7 = i18;
                        concurrentHashMap3 = concurrentHashMap11;
                        concurrentHashMap4 = concurrentHashMap;
                        b2 = b;
                        fv6Var7 = fv6Var4;
                        fv6Var8 = fv6Var;
                        fv6Var9 = fv6Var3;
                    } else {
                        long j15 = kq7Var.x2;
                        if (j15 != 0 && j15 == dialog2.id) {
                            kq7Var.v2 = dialog2;
                        }
                        if (dialog2.last_message_date == 0) {
                            fv6Var8 = fv6Var;
                            ArrayList arrayList10 = (ArrayList) fv6Var8.f(dialog2.id);
                            if (arrayList10 != null) {
                                int i38 = Integer.MIN_VALUE;
                                for (int i39 = 0; i39 < arrayList10.size(); i39++) {
                                    vh7 vh7Var3 = (vh7) arrayList10.get(i39);
                                    if (vh7Var3 != null && (message2 = vh7Var3.k) != null && (i8 = message2.date) > i38) {
                                        i38 = i8;
                                    }
                                }
                                if (i38 > Integer.MIN_VALUE) {
                                    dialog2.last_message_date = i38;
                                }
                            }
                        } else {
                            fv6Var8 = fv6Var;
                        }
                        boolean x = dm3.x(dialog2);
                        long j16 = dialog2.id;
                        if (x) {
                            fv6Var9 = fv6Var3;
                            TLRPC.Chat chat7 = (TLRPC.Chat) fv6Var9.f(-j16);
                            if (chat7 != null) {
                                z6 = chat7.megagroup;
                                if (yg2.r0(chat7)) {
                                    long j17 = kq7Var.x2;
                                    if (j17 != 0) {
                                    }
                                    arrayList3 = arrayList9;
                                    i7 = i18;
                                    concurrentHashMap3 = concurrentHashMap11;
                                    concurrentHashMap4 = concurrentHashMap;
                                    b2 = b;
                                    fv6Var7 = fv6Var4;
                                }
                            } else {
                                z6 = true;
                            }
                            kq7Var.U0.put(-dialog2.id, dialog2.pts);
                            fv6Var7 = fv6Var4;
                            fv6Var7.k(dialog2.id, dialog2);
                            byte b5 = b;
                            if (z6 && b4 == b5 && ((dialog2.read_outbox_max_id == 0 || dialog2.read_inbox_max_id == 0) && dialog2.top_message != 0)) {
                                arrayList9.add(dialog2);
                            }
                            arrayList3 = arrayList9;
                            i7 = i18;
                            concurrentHashMap4 = concurrentHashMap;
                            Integer num2 = (Integer) concurrentHashMap4.get(Long.valueOf(dialog2.id));
                            concurrentHashMap4.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max((num2 != null ? 0 : num2).intValue(), dialog2.read_inbox_max_id)));
                            concurrentHashMap3 = concurrentHashMap11;
                            num = (Integer) concurrentHashMap3.get(Long.valueOf(dialog2.id));
                            if (num == null) {
                                num = 0;
                            }
                            b2 = b5;
                            concurrentHashMap3.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max(num.intValue(), dialog2.read_outbox_max_id)));
                        } else {
                            fv6Var9 = fv6Var3;
                            if (!dm3.y(j16) || (chat = (TLRPC.Chat) fv6Var9.f(-dialog2.id)) == null || (chat.migrated_to == null && !yg2.r0(chat))) {
                                z6 = true;
                                fv6Var7 = fv6Var4;
                                fv6Var7.k(dialog2.id, dialog2);
                                byte b52 = b;
                                if (z6) {
                                    arrayList9.add(dialog2);
                                }
                                arrayList3 = arrayList9;
                                i7 = i18;
                                concurrentHashMap4 = concurrentHashMap;
                                Integer num22 = (Integer) concurrentHashMap4.get(Long.valueOf(dialog2.id));
                                concurrentHashMap4.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max((num22 != null ? 0 : num22).intValue(), dialog2.read_inbox_max_id)));
                                concurrentHashMap3 = concurrentHashMap11;
                                num = (Integer) concurrentHashMap3.get(Long.valueOf(dialog2.id));
                                if (num == null) {
                                }
                                b2 = b52;
                                concurrentHashMap3.put(Long.valueOf(dialog2.id), Integer.valueOf(Math.max(num.intValue(), dialog2.read_outbox_max_id)));
                            }
                            arrayList3 = arrayList9;
                            i7 = i18;
                            concurrentHashMap3 = concurrentHashMap11;
                            concurrentHashMap4 = concurrentHashMap;
                            b2 = b;
                            fv6Var7 = fv6Var4;
                        }
                    }
                    i37++;
                    arrayList9 = arrayList3;
                    concurrentHashMap11 = concurrentHashMap3;
                    fv6Var = fv6Var8;
                    i18 = i7;
                    fv6Var4 = fv6Var7;
                    fv6Var3 = fv6Var9;
                    concurrentHashMap = concurrentHashMap4;
                    b = b2;
                }
                final ArrayList arrayList11 = arrayList9;
                final int i40 = i18;
                ConcurrentHashMap concurrentHashMap12 = concurrentHashMap11;
                ConcurrentHashMap concurrentHashMap13 = concurrentHashMap;
                final fv6 fv6Var22 = fv6Var4;
                final fv6 fv6Var23 = fv6Var;
                final fv6 fv6Var24 = fv6Var3;
                if (i21 == 0) {
                    nz5.T(messages_dialogs5.messages);
                    int i41 = 0;
                    while (i41 < messages_dialogs5.messages.size()) {
                        TLRPC.Message message9 = messages_dialogs5.messages.get(i41);
                        TLRPC.MessageAction messageAction = message9.action;
                        if (messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) {
                            long j18 = messageAction.user_id;
                            fv6Var5 = fv6Var2;
                            TLRPC.User user3 = (TLRPC.User) fv6Var5.f(j18);
                            if (user3 != null && user3.bot) {
                                message9.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                message9.flags |= 64;
                            }
                        } else {
                            fv6Var5 = fv6Var2;
                        }
                        TLRPC.MessageAction messageAction2 = message9.action;
                        if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                            fv6Var6 = fv6Var5;
                            concurrentHashMap2 = concurrentHashMap12;
                            message9.unread = false;
                            message9.media_unread = false;
                        } else {
                            ConcurrentHashMap concurrentHashMap14 = message9.out ? concurrentHashMap12 : concurrentHashMap13;
                            Integer num3 = (Integer) concurrentHashMap14.get(Long.valueOf(message9.dialog_id));
                            if (num3 == null) {
                                fv6Var6 = fv6Var5;
                                concurrentHashMap2 = concurrentHashMap12;
                                num3 = Integer.valueOf(kq7Var.getMessagesStorage().V(message9.dialog_id, message9.out));
                                concurrentHashMap14.put(Long.valueOf(message9.dialog_id), num3);
                            } else {
                                fv6Var6 = fv6Var5;
                                concurrentHashMap2 = concurrentHashMap12;
                            }
                            message9.unread = num3.intValue() < message9.id;
                        }
                        i41++;
                        fv6Var2 = fv6Var6;
                        concurrentHashMap12 = concurrentHashMap2;
                    }
                    kq7Var.getMessagesStorage().i1(messages_dialogs5, b4 == kq7Var.N4 ? 3 : 0);
                }
                if (b4 == kq7Var.M4) {
                    TLRPC.Chat chat8 = messages_dialogs5.chats.get(0);
                    kq7Var.K0(chat8.id);
                    an.h3(new vm7(kq7Var, chat8, (byte) 1));
                }
                final boolean z11 = z4;
                final boolean z12 = i21;
                final TLRPC.Message message10 = message;
                final int i42 = i6;
                an.h3(new Runnable() { // from class: kn7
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
                        byte b6;
                        byte b7;
                        boolean z13;
                        SparseBooleanArray sparseBooleanArray;
                        int i44;
                        TLRPC.messages_Dialogs messages_dialogs6;
                        long j19;
                        kq7 kq7Var2;
                        long j20;
                        ArrayList arrayList12;
                        kq7 kq7Var3;
                        TLRPC.InputPeer tL_inputPeerChat;
                        SparseBooleanArray sparseBooleanArray2;
                        int i45;
                        int i46;
                        TLRPC.messages_Dialogs messages_dialogs7;
                        int i47;
                        fv6 fv6Var25;
                        ArrayList arrayList13;
                        byte b8;
                        fv6 fv6Var26;
                        fv6 fv6Var27;
                        int i48;
                        int i49;
                        int i50;
                        ArrayList arrayList14;
                        int i51;
                        int i52;
                        fv6 fv6Var28;
                        kq7 kq7Var4 = kq7.this;
                        SparseBooleanArray sparseBooleanArray3 = kq7Var4.a2;
                        byte b9 = kq7Var4.M4;
                        byte b10 = kq7Var4.N4;
                        SparseBooleanArray sparseBooleanArray4 = kq7Var4.Z1;
                        fv6 fv6Var29 = kq7Var4.X;
                        ArrayList arrayList15 = kq7Var4.y;
                        fv6 fv6Var30 = kq7Var4.Y;
                        SparseArray sparseArray2 = kq7Var4.a0;
                        fv6 fv6Var31 = kq7Var4.W;
                        l9e l9eVar = kq7Var4.o4;
                        byte b11 = b4;
                        if (b11 == 4) {
                            kq7Var4.S = true;
                        } else {
                            TLRPC.Message message11 = message10;
                            if (message11 != null) {
                                kq7Var4.R = Math.min(kq7Var4.R, message11.date);
                            } else {
                                kq7Var4.R = TLObject.FLAG_31;
                            }
                        }
                        boolean z14 = z12;
                        TLRPC.messages_Dialogs messages_dialogs8 = messages_dialogs5;
                        if (!z14) {
                            kq7Var4.n(messages_dialogs8.dialogs);
                            kq7Var4.getMediaDataController().N0();
                        }
                        kq7Var4.q4(messages_dialogs8.users, z14);
                        kq7Var4.j4(messages_dialogs8.chats, z14);
                        ArrayList arrayList16 = arrayList5;
                        if (arrayList16 != null) {
                            int i53 = 0;
                            while (i53 < arrayList16.size()) {
                                SparseBooleanArray sparseBooleanArray5 = sparseBooleanArray4;
                                long j21 = ((TLRPC.UserFull) arrayList16.get(i53)).id;
                                kq7Var4.g1.k(j21, (TLRPC.UserFull) arrayList16.get(i53));
                                l9eVar.O(j21);
                                i53++;
                                sparseBooleanArray4 = sparseBooleanArray5;
                                fv6Var30 = fv6Var30;
                                arrayList16 = arrayList16;
                            }
                        }
                        SparseBooleanArray sparseBooleanArray6 = sparseBooleanArray4;
                        fv6 fv6Var32 = fv6Var30;
                        ArrayList arrayList17 = arrayList7;
                        if (arrayList17 != null) {
                            for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList17.get(i54);
                                if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                    int i55 = encryptedChat2.layer;
                                    Typeface typeface = an.a;
                                    if ((i55 & 65535) < 151) {
                                        kq7Var4.getSecretChatHelper().w(encryptedChat2, null);
                                    }
                                }
                                kq7Var4.m4(encryptedChat2, true);
                            }
                        }
                        boolean z15 = z11;
                        int i56 = i40;
                        if (!z15 && b11 != b10 && b11 != b9 && b11 != 4) {
                            kq7Var4.Y1.put(i56, false);
                        }
                        kq7Var4.W1 = true;
                        int i57 = (!z15 || arrayList15.isEmpty()) ? 0 : ((TLRPC.Dialog) w50.g(1, arrayList15)).last_message_date;
                        int i58 = 0;
                        int i59 = 0;
                        boolean z16 = false;
                        while (true) {
                            fv6 fv6Var33 = fv6Var22;
                            i43 = i58;
                            b6 = b9;
                            b7 = b10;
                            if (i59 >= fv6Var33.m()) {
                                break;
                            }
                            long j22 = fv6Var33.j(i59);
                            TLRPC.Dialog dialog3 = (TLRPC.Dialog) fv6Var33.n(i59);
                            TLRPC.Dialog dialog4 = (TLRPC.Dialog) fv6Var31.f(j22);
                            if (!z15 || dialog4 == null) {
                                i45 = i59;
                            } else {
                                i45 = i59;
                                dialog4.folder_id = dialog3.folder_id;
                            }
                            if (!z15 || i57 == 0 || dialog3.last_message_date >= i57) {
                                if (z14) {
                                    i46 = i57;
                                    messages_dialogs7 = messages_dialogs8;
                                } else {
                                    messages_dialogs7 = messages_dialogs8;
                                    i46 = i57;
                                    kq7Var4.getMediaDataController().D1(dialog3.id, 0L, dialog3.draft);
                                    if (dialog3.draft instanceof TLRPC.TL_draftMessage) {
                                        kq7Var4.getMediaDataController().W1(dialog3.id, 0L, dialog3.draft, null, false);
                                    }
                                }
                                int i60 = dialog3.folder_id != i56 ? i43 + 1 : i43;
                                ArrayList arrayList18 = (ArrayList) fv6Var23.f(dialog3.id);
                                if (dialog4 == null) {
                                    fv6Var31.k(j22, dialog3);
                                    fv6Var29.k(j22, arrayList18);
                                    if (arrayList18 != null) {
                                        int i61 = 0;
                                        while (i61 < arrayList18.size()) {
                                            vh7 vh7Var4 = (vh7) arrayList18.get(i61);
                                            if (vh7Var4 != null && vh7Var4.k.peer_id.channel_id == 0) {
                                                sparseArray2.put(vh7Var4.i1(), vh7Var4);
                                                long j23 = vh7Var4.k.random_id;
                                                if (j23 != 0) {
                                                    i52 = i56;
                                                    fv6Var28 = fv6Var32;
                                                    fv6Var28.k(j23, vh7Var4);
                                                    i61++;
                                                    fv6Var32 = fv6Var28;
                                                    i56 = i52;
                                                }
                                            }
                                            i52 = i56;
                                            fv6Var28 = fv6Var32;
                                            i61++;
                                            fv6Var32 = fv6Var28;
                                            i56 = i52;
                                        }
                                    }
                                    i47 = i56;
                                    fv6Var25 = fv6Var32;
                                    if (l9eVar.w(j22)) {
                                        l9eVar.e(j22);
                                    }
                                    fv6Var26 = fv6Var29;
                                    arrayList13 = arrayList15;
                                    b8 = b11;
                                    i58 = i60;
                                    z16 = true;
                                } else {
                                    i47 = i56;
                                    fv6Var25 = fv6Var32;
                                    if (!z14) {
                                        dialog4.notify_settings = dialog3.notify_settings;
                                    }
                                    dialog4.pinned = dialog3.pinned;
                                    dialog4.pinnedNum = dialog3.pinnedNum;
                                    ArrayList arrayList19 = (ArrayList) fv6Var29.f(j22);
                                    int i62 = 0;
                                    while (arrayList19 != null) {
                                        b8 = b11;
                                        if (i62 < arrayList19.size()) {
                                            if (arrayList19.get(i62) == null || !((vh7) arrayList19.get(i62)).Z) {
                                                i62++;
                                                b11 = b8;
                                            }
                                        } else if (dialog4.top_message <= 0) {
                                            fv6Var31.k(j22, dialog3);
                                            fv6Var29.k(j22, arrayList18);
                                            int i63 = 0;
                                            while (i63 < arrayList19.size()) {
                                                vh7 vh7Var5 = (vh7) arrayList19.get(i63);
                                                if (vh7Var5 == null) {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                } else {
                                                    arrayList14 = arrayList15;
                                                    i51 = i63;
                                                    if (vh7Var5.k.peer_id.channel_id == 0) {
                                                        sparseArray2.remove(vh7Var5.i1());
                                                    }
                                                    long j24 = vh7Var5.k.random_id;
                                                    if (j24 != 0) {
                                                        fv6Var25.l(j24);
                                                    }
                                                }
                                                i63 = i51 + 1;
                                                arrayList15 = arrayList14;
                                            }
                                            arrayList13 = arrayList15;
                                            if (arrayList18 != null) {
                                                int i64 = 0;
                                                while (i64 < arrayList18.size()) {
                                                    vh7 vh7Var6 = (vh7) arrayList18.get(i64);
                                                    if (vh7Var6 == null || vh7Var6.k.peer_id.channel_id != 0) {
                                                        i49 = i64;
                                                    } else {
                                                        int i65 = 0;
                                                        while (true) {
                                                            if (i65 >= arrayList19.size()) {
                                                                i49 = i64;
                                                                break;
                                                            }
                                                            vh7 vh7Var7 = (vh7) arrayList19.get(i65);
                                                            i49 = i64;
                                                            if (vh7Var7 != null) {
                                                                i50 = i65;
                                                                if (vh7Var7.i1() == vh7Var6.i1()) {
                                                                    vh7Var6.Z = vh7Var7.Z;
                                                                    break;
                                                                }
                                                            } else {
                                                                i50 = i65;
                                                            }
                                                            i65 = i50 + 1;
                                                            i64 = i49;
                                                        }
                                                        sparseArray2.put(vh7Var6.i1(), vh7Var6);
                                                        long j25 = vh7Var6.k.random_id;
                                                        if (j25 != 0) {
                                                            fv6Var25.k(j25, vh7Var6);
                                                        }
                                                    }
                                                    i64 = i49 + 1;
                                                }
                                            }
                                            if (l9eVar.w(j22)) {
                                                l9eVar.e(j22);
                                            }
                                            fv6Var26 = fv6Var29;
                                            i58 = i60;
                                        }
                                        arrayList13 = arrayList15;
                                        break;
                                    }
                                    arrayList13 = arrayList15;
                                    b8 = b11;
                                    if (dialog3.top_message < dialog4.top_message) {
                                        if ((arrayList19 == null) == (arrayList18 == null)) {
                                            if (arrayList19 != null) {
                                                if (arrayList18 != null) {
                                                }
                                            }
                                            fv6Var26 = fv6Var29;
                                            i58 = i60;
                                        }
                                    }
                                    fv6Var31.k(j22, dialog3);
                                    fv6Var29.k(j22, arrayList18);
                                    if (arrayList19 != null) {
                                        for (int i66 = 0; i66 < arrayList19.size(); i66++) {
                                            vh7 vh7Var8 = (vh7) arrayList19.get(i66);
                                            if (vh7Var8 != null) {
                                                if (vh7Var8.k.peer_id.channel_id == 0) {
                                                    sparseArray2.remove(vh7Var8.i1());
                                                }
                                                long j26 = vh7Var8.k.random_id;
                                                if (j26 != 0) {
                                                    fv6Var25.l(j26);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList18 != null) {
                                        int i67 = 0;
                                        while (i67 < arrayList18.size()) {
                                            vh7 vh7Var9 = (vh7) arrayList18.get(i67);
                                            if (vh7Var9 == null || vh7Var9.k.peer_id.channel_id != 0) {
                                                fv6Var27 = fv6Var29;
                                                i48 = i67;
                                            } else {
                                                int i68 = 0;
                                                while (arrayList19 != null && i68 < arrayList19.size()) {
                                                    vh7 vh7Var10 = (vh7) arrayList19.get(i68);
                                                    fv6Var27 = fv6Var29;
                                                    if (vh7Var10 != null) {
                                                        i48 = i67;
                                                        if (vh7Var10.i1() == vh7Var9.i1()) {
                                                            vh7Var9.Z = vh7Var10.Z;
                                                            break;
                                                        }
                                                    } else {
                                                        i48 = i67;
                                                    }
                                                    i68++;
                                                    fv6Var29 = fv6Var27;
                                                    i67 = i48;
                                                }
                                                fv6Var27 = fv6Var29;
                                                i48 = i67;
                                                sparseArray2.put(vh7Var9.i1(), vh7Var9);
                                                long j27 = vh7Var9.k.random_id;
                                                if (j27 != 0) {
                                                    fv6Var25.k(j27, vh7Var9);
                                                }
                                            }
                                            i67 = i48 + 1;
                                            fv6Var29 = fv6Var27;
                                        }
                                    }
                                    fv6Var26 = fv6Var29;
                                    if (l9eVar.w(j22)) {
                                        l9eVar.e(j22);
                                    }
                                    i58 = i60;
                                }
                            } else {
                                i47 = i56;
                                fv6Var26 = fv6Var29;
                                i46 = i57;
                                messages_dialogs7 = messages_dialogs8;
                                fv6Var25 = fv6Var32;
                                i58 = i43;
                                arrayList13 = arrayList15;
                                b8 = b11;
                            }
                            i59 = i45 + 1;
                            arrayList15 = arrayList13;
                            b11 = b8;
                            b9 = b6;
                            b10 = b7;
                            fv6Var29 = fv6Var26;
                            messages_dialogs8 = messages_dialogs7;
                            i57 = i46;
                            fv6Var32 = fv6Var25;
                            i56 = i47;
                        }
                        int i69 = i56;
                        byte b12 = b11;
                        TLRPC.messages_Dialogs messages_dialogs9 = messages_dialogs8;
                        long j28 = 0;
                        ArrayList arrayList20 = arrayList15;
                        arrayList20.clear();
                        int m2 = fv6Var31.m();
                        for (int i70 = 0; i70 < m2; i70++) {
                            TLRPC.Dialog dialog5 = (TLRPC.Dialog) fv6Var31.n(i70);
                            if (kq7Var4.z0.h(dialog5.id) < 0) {
                                arrayList20.add(dialog5);
                            }
                        }
                        kq7Var4.o5(z15 ? fv6Var24 : null);
                        fv6 fv6Var34 = kq7Var4.getMediaDataController().x1;
                        int m3 = fv6Var34.m();
                        int i71 = 0;
                        while (i71 < m3) {
                            long j29 = j28;
                            TLRPC.DraftMessage draftMessage = (TLRPC.DraftMessage) ((fv6) fv6Var34.n(i71)).f(j29);
                            if (draftMessage != null) {
                                kq7Var4.l4(fv6Var34.j(i71), draftMessage);
                            }
                            i71++;
                            j28 = j29;
                        }
                        long j30 = j28;
                        int i72 = i19;
                        boolean z17 = z7;
                        if (b12 == b6 || b12 == b7 || b12 == 4 || z15) {
                            z13 = z17;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            messages_dialogs6 = messages_dialogs9;
                        } else {
                            messages_dialogs6 = messages_dialogs9;
                            z13 = z17;
                            sparseBooleanArray = sparseBooleanArray6;
                            i44 = i69;
                            sparseBooleanArray.put(i44, (messages_dialogs6.dialogs.size() == 0 || messages_dialogs6.dialogs.size() != i72) && b12 == 0);
                            if (i43 > 0 && i43 < 20 && i44 == 0) {
                                sparseBooleanArray.put(1, true);
                                if (kq7Var4.getUserConfig().g(i44)[0] == 2147483647L) {
                                    sparseBooleanArray2 = sparseBooleanArray3;
                                    sparseBooleanArray2.put(1, true);
                                    if (!z13) {
                                        sparseBooleanArray2.put(i44, (messages_dialogs6.dialogs.size() == 0 || messages_dialogs6.dialogs.size() != i72) && b12 == 0);
                                    }
                                }
                            }
                            sparseBooleanArray2 = sparseBooleanArray3;
                            if (!z13) {
                            }
                        }
                        int m4 = kq7Var4.getUserConfig().m(i44);
                        long[] g2 = kq7Var4.getUserConfig().g(i44);
                        if (!z13 && !z15 && m4 < 400) {
                            long j31 = g2[0];
                            if (j31 != -1 && j31 != 2147483647L) {
                                j19 = j30;
                                kq7Var4.i3(i44, 0, 100, false, null);
                                kq7Var4.getNotificationCenter().k(e38.r, new Object[0]);
                                if (!z15) {
                                    kq7Var4.getUserConfig().N = i42;
                                    kq7Var4.getUserConfig().u(false);
                                    kq7Var4.c2 = false;
                                    kq7Var4.getNotificationCenter().k(e38.R0, new Object[0]);
                                } else if (!z16 && b12 == kq7Var4.L4 && sparseBooleanArray.get(i44)) {
                                    kq7Var4.i3(i44, 0, i72, false, null);
                                }
                                int i73 = kq7Var4.getUserConfig().N;
                                int i74 = kq7Var4.getUserConfig().O;
                                long j32 = kq7Var4.getUserConfig().P;
                                long j33 = kq7Var4.getUserConfig().Q;
                                long j34 = kq7Var4.getUserConfig().R;
                                long j35 = kq7Var4.getUserConfig().S;
                                if (!kq7Var4.c2 || i73 == -1) {
                                    kq7Var2 = kq7Var4;
                                    j20 = j19;
                                } else {
                                    kq7Var4.c2 = true;
                                    j20 = j19;
                                    y5d y5dVar = new y5d();
                                    y5dVar.exclude_pinned = true;
                                    y5dVar.limit = 100;
                                    y5dVar.offset_id = i73;
                                    y5dVar.offset_date = i74;
                                    if (a41.a) {
                                        StringBuilder l = ayb.l(i73, "start migrate with id ", " date ");
                                        kq7Var3 = kq7Var4;
                                        l.append(qo6.D0().y0().format(i74 * 1000));
                                        mk4.b(l.toString());
                                    } else {
                                        kq7Var3 = kq7Var4;
                                    }
                                    if (i73 == 0) {
                                        y5dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                                    } else {
                                        if (j34 != j20) {
                                            tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                                            y5dVar.offset_peer = tL_inputPeerChat;
                                            tL_inputPeerChat.channel_id = j34;
                                        } else if (j32 != j20) {
                                            tL_inputPeerChat = new TLRPC.TL_inputPeerUser();
                                            y5dVar.offset_peer = tL_inputPeerChat;
                                            tL_inputPeerChat.user_id = j32;
                                        } else {
                                            tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                            y5dVar.offset_peer = tL_inputPeerChat;
                                            tL_inputPeerChat.chat_id = j33;
                                        }
                                        tL_inputPeerChat.access_hash = j35;
                                    }
                                    kq7Var2 = kq7Var3;
                                    kq7Var3.getConnectionsManager().sendRequest(y5dVar, new kl7(kq7Var2, i73, (byte) 2));
                                }
                                arrayList12 = arrayList11;
                                if (!arrayList12.isEmpty()) {
                                    kq7Var2.t4(arrayList12, j20);
                                }
                                if (!kq7Var2.b2 && !kq7Var2.getUserConfig().x) {
                                    kq7Var2.b2 = true;
                                    kq7Var2.getConnectionsManager().sendRequest(new x5d(), new ok7(kq7Var2, (byte) 14));
                                }
                                if (messages_dialogs6.dialogs == null) {
                                    for (int i75 = 0; i75 < messages_dialogs6.dialogs.size(); i75++) {
                                        long j36 = messages_dialogs6.dialogs.get(i75).id;
                                        if (kq7Var2.z2(j36) || kq7Var2.G2(j36)) {
                                            kq7Var2.m4.o(0, -j36, true);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        j19 = j30;
                        kq7Var4.getNotificationCenter().k(e38.r, new Object[0]);
                        if (!z15) {
                        }
                        int i732 = kq7Var4.getUserConfig().N;
                        int i742 = kq7Var4.getUserConfig().O;
                        long j322 = kq7Var4.getUserConfig().P;
                        long j332 = kq7Var4.getUserConfig().Q;
                        long j342 = kq7Var4.getUserConfig().R;
                        long j352 = kq7Var4.getUserConfig().S;
                        if (kq7Var4.c2) {
                        }
                        kq7Var2 = kq7Var4;
                        j20 = j19;
                        arrayList12 = arrayList11;
                        if (!arrayList12.isEmpty()) {
                        }
                        if (!kq7Var2.b2) {
                            kq7Var2.b2 = true;
                            kq7Var2.getConnectionsManager().sendRequest(new x5d(), new ok7(kq7Var2, (byte) 14));
                        }
                        if (messages_dialogs6.dialogs == null) {
                        }
                    }
                });
            }
        });
    }

    public final void a5(long j, int i, ArrayList arrayList, int i2, Boolean bool, gc2 gc2Var, fc2 fc2Var) {
        ibd ibdVar = new ibd();
        ibdVar.peer = n1(-j);
        if (i == 2 || arrayList.isEmpty()) {
            ibdVar.available_reactions = new g2c();
        } else if (i == 0) {
            ibdVar.available_reactions = new f2c();
        } else {
            h2c h2cVar = new h2c();
            ibdVar.available_reactions = h2cVar;
            h2cVar.reactions.addAll(arrayList);
        }
        if (bool != null) {
            ibdVar.flags |= 2;
            ibdVar.paid_enabled = bool.booleanValue();
        }
        ibdVar.flags |= 1;
        ibdVar.reactions_limit = i2;
        getConnectionsManager().sendRequest(ibdVar, new iw2(this, j, ibdVar, fc2Var, gc2Var, (byte) 1));
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null) {
            if (P0 instanceof TLRPC.TL_channelFull) {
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

    public final void b0(long j, long j2, int i, int i2, boolean z, bq1 bq1Var) {
        e4d e4dVar = new e4d();
        e4dVar.peer = n1(j);
        e4dVar.flags = 12;
        e4dVar.min_date = i;
        e4dVar.max_date = i2;
        e4dVar.revoke = z;
        getConnectionsManager().sendRequest(e4dVar, new no7(this, j, i, i2, j2, z, bq1Var));
    }

    public final TLRPC.TL_availableEffect b1(long j) {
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

    public final TLRPC.User b2(Long l) {
        return l.longValue() == 0 ? mfe.h(this.currentAccount).f() : (TLRPC.User) this.d.get(l);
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
    /* JADX WARN: Code restructure failed: missing block: B:221:0x05d3, code lost:
    
        if ((((((r7[r24] & 255) << 24) + ((r7[r16] & 255) << 16)) + ((r7[1] & 255) << 8)) + (r7[r18] & 255)) < 240) goto L265;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x064f A[EDGE_INSN: B:227:0x064f->B:228:0x064f BREAK  A[LOOP:5: B:172:0x051b->B:197:0x0645], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c A[LOOP:1: B:54:0x0144->B:56:0x014c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016a A[LOOP:2: B:59:0x0162->B:61:0x016a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0398  */
    /* JADX WARN: Type inference failed for: r10v12, types: [vh7] */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r44v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b4(final TLRPC.messages_Messages messages_messages, final int i, long j, final long j2, final int i2, final int i3, final int i4, final boolean z, final int i5, final int i6, final int i7, final int i8, final int i9, final int i10, final boolean z2, final int i11, long j3, final int i12, final boolean z3, final int i13, final boolean z4, final boolean z6, final uwd uwdVar) {
        long j4;
        long j5;
        boolean z7;
        boolean z8;
        fv6 fv6Var;
        fv6 fv6Var2;
        int i14;
        int i15;
        uwd uwdVar2;
        kq7 kq7Var;
        fv6 fv6Var3;
        fv6 fv6Var4;
        long j6;
        int size;
        long j7;
        long j8;
        int i16;
        fv6 fv6Var5;
        byte b;
        int i17;
        boolean z9;
        int i18;
        byte b2;
        ?? r15;
        boolean z10;
        boolean z11;
        char c;
        int i19;
        Integer num;
        fv6 fv6Var6;
        fv6 fv6Var7;
        long j9;
        final long j10;
        long s;
        ArrayList<TLRPC.Message> arrayList;
        kq7 kq7Var2 = this;
        TLRPC.messages_Messages messages_messages2 = messages_messages;
        final long j11 = j;
        if (a41.a) {
            StringBuilder sb = new StringBuilder("processLoadedMessages size ");
            sb.append(messages_messages2.messages.size());
            sb.append(" in chat ");
            sb.append(j11);
            sb.append(" topic_id ");
            sb.append(j3);
            sb.append(" count ");
            j4 = 0;
            sw2.w(sb, i2, " max_id ", i3, " cache ");
            sb.append(z);
            sb.append(" guid ");
            sb.append(i5);
            sb.append(" load_type ");
            sw2.w(sb, i10, " last_message_id ", i7, " index ");
            sw2.w(sb, i12, " firstUnread ", i6, " unread_count ");
            sw2.w(sb, i8, " last_date ", i9, " queryFromServer ");
            sb.append(z3);
            sb.append(" isTopic ");
            sb.append(z6);
            sb.append(" mode ");
            w50.q(i11, sb);
        } else {
            j4 = 0;
        }
        twd d = uwd.d(uwdVar, "processLoadedMessages");
        if (i11 == 0 && (arrayList = messages_messages2.messages) != null && !qz6.x("dialog_bar_replied", j11, kq7Var2.c4, false)) {
            int i20 = 0;
            while (true) {
                if (i20 >= arrayList.size()) {
                    break;
                }
                TLRPC.Message message = arrayList.get(i20);
                if (message != null && message.out && !(message instanceof TLRPC.TL_messageService) && message.peer_id != null && vh7.E0(message) == j11) {
                    kq7Var2.z3(j11);
                    break;
                }
                i20++;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (messages_messages2 instanceof TLRPC.TL_messages_channelMessages) {
            long j12 = -j11;
            if (i11 == 0 && j3 == j4) {
                LongSparseIntArray longSparseIntArray = kq7Var2.U0;
                if (longSparseIntArray.get(j12) == 0 && kq7Var2.getMessagesStorage().P(j12) == 0) {
                    longSparseIntArray.put(j12, messages_messages2.pts);
                    if (kq7Var2.w0.h(j12) < 0 || kq7Var2.v0.indexOfKey(j12) >= 0) {
                        j5 = j3;
                        z7 = true;
                        kq7Var2.K0(j12);
                    } else {
                        z7 = true;
                        j5 = j3;
                        L0(j12, 2, 0L, null);
                        kq7Var2 = this;
                    }
                    z8 = z7;
                    if (!z) {
                        nz5.T(messages_messages2.messages);
                    }
                    boolean z12 = (i4 == 0 || i3 != 0) ? false : z7;
                    fv6Var = new fv6();
                    fv6Var2 = new fv6();
                    for (i14 = 0; i14 < messages_messages2.users.size(); i14++) {
                        TLRPC.User user = messages_messages2.users.get(i14);
                        u0(j11, user, messages_messages2.messages);
                        fv6Var.k(user.id, user);
                    }
                    for (i15 = 0; i15 < messages_messages2.chats.size(); i15++) {
                        TLRPC.Chat chat = messages_messages2.chats.get(i15);
                        u0(j11, chat, messages_messages2.messages);
                        fv6Var2.k(chat.id, chat);
                    }
                    fv6 fv6Var8 = kq7Var2.L1;
                    fv6 fv6Var9 = kq7Var2.K1;
                    fv6 fv6Var10 = kq7Var2.J1;
                    fv6 fv6Var11 = kq7Var2.I1;
                    fv6 fv6Var12 = kq7Var2.H1;
                    boolean z13 = z12;
                    boolean z14 = i11 == 1 ? !(i11 != 5 ? i11 != 9 ? i11 != 3 ? i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) fv6Var8.g(j11, 0L)).longValue() <= 60000 && !(z && z6)) : i != 0 || (z13 && SystemClock.elapsedRealtime() - ((Long) fv6Var9.g(j5, 0L)).longValue() <= 60000 && !z) : SystemClock.elapsedRealtime() - ((Long) fv6Var10.g(j11, 0L)).longValue() <= 60000 : SystemClock.elapsedRealtime() - ((Long) fv6Var11.g(j5, 0L)).longValue() <= 60000) : SystemClock.elapsedRealtime() - ((Long) fv6Var12.g(j11, 0L)).longValue() > 60000;
                    if (dm3.B(j11) && z && z14) {
                        if (i11 == 1) {
                            fv6Var12.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 5) {
                            fv6Var11.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 9) {
                            fv6Var10.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 3) {
                            fv6Var9.k(j5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else if (i11 == 0) {
                            fv6Var8.k(j11, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i11 == 1) {
                            int size2 = messages_messages2.messages.size();
                            long j13 = 0;
                            for (int i21 = 0; i21 < size2; i21++) {
                                int i22 = messages_messages2.messages.get(i21).id;
                                if (i22 >= 0) {
                                    j13 = q57.s(q57.s(q57.s(j13, i22), r6.edit_date), r6.date);
                                }
                            }
                            j10 = j13;
                            fv6Var7 = fv6Var;
                            j9 = 0;
                        } else if (i11 == 0 || i11 == 3) {
                            fv6Var7 = fv6Var;
                            j9 = 0;
                            int size3 = messages_messages2.messages.size();
                            long j14 = 0;
                            for (int i23 = 0; i23 < size3; i23++) {
                                TLRPC.Message message2 = messages_messages2.messages.get(i23);
                                if (message2.id >= 0) {
                                    long s2 = q57.s(q57.s(j14, Math.abs(dm3.n(message2.peer_id))), message2.id);
                                    if (message2.pinned) {
                                        s2 = q57.s(s2, 1L);
                                    }
                                    int i24 = message2.date;
                                    if ((message2.flags & 32768) != 0) {
                                        i24 = message2.edit_date;
                                    }
                                    j14 = q57.s(s2, i24);
                                }
                            }
                            j10 = j14;
                        } else if (i11 == 5) {
                            int size4 = messages_messages2.messages.size();
                            int i25 = 0;
                            long j15 = 0;
                            while (i25 < size4) {
                                TLRPC.Message message3 = messages_messages2.messages.get(i25);
                                int i26 = message3.id;
                                fv6 fv6Var13 = fv6Var;
                                if (i26 < 0) {
                                    s = j15;
                                } else {
                                    long s3 = q57.s(j15, i26);
                                    s = (message3.flags & 32768) != 0 ? q57.s(s3, message3.edit_date) : q57.s(s3, 0L);
                                }
                                i25++;
                                j15 = s;
                                fv6Var = fv6Var13;
                            }
                            fv6Var7 = fv6Var;
                            j9 = 0;
                            j10 = j15;
                        } else {
                            fv6Var7 = fv6Var;
                            j9 = 0;
                            j10 = 0;
                        }
                        fv6Var4 = fv6Var2;
                        j6 = j9;
                        fv6Var3 = fv6Var7;
                        final long j16 = j5;
                        Runnable runnable = new Runnable() { // from class: an7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i27 = i10;
                                boolean z15 = z3;
                                int i28 = i6;
                                kq7.this.m3(j11, j2, false, i2, (i27 == 2 && z15) ? i28 : i3, i4, false, 0, i5, i27, i7, i11, j16, i12, i28, i8, i9, z15, i13, true, z4, z6, uwdVar, j10);
                            }
                        };
                        kq7Var = this;
                        j11 = j11;
                        uwdVar2 = uwdVar;
                        an.h3(runnable);
                        messages_messages2 = messages_messages;
                        if (messages_messages2.messages.isEmpty()) {
                            return;
                        }
                    } else {
                        uwdVar2 = uwdVar;
                        kq7Var = kq7Var2;
                        fv6Var3 = fv6Var;
                        fv6Var4 = fv6Var2;
                        j6 = 0;
                    }
                    size = messages_messages2.messages.size();
                    if (z) {
                        Long valueOf = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap = kq7Var.U;
                        Integer num2 = (Integer) concurrentHashMap.get(valueOf);
                        if (num2 == null) {
                            z10 = false;
                            num2 = Integer.valueOf(kq7Var.getMessagesStorage().V(j11, false));
                            concurrentHashMap.put(Long.valueOf(j11), num2);
                        } else {
                            z10 = false;
                        }
                        Long valueOf2 = Long.valueOf(j11);
                        ConcurrentHashMap concurrentHashMap2 = kq7Var.V;
                        Integer num3 = (Integer) concurrentHashMap2.get(valueOf2);
                        if (num3 == null) {
                            z11 = true;
                            num3 = Integer.valueOf(kq7Var.getMessagesStorage().V(j11, true));
                            concurrentHashMap2.put(Long.valueOf(j11), num3);
                        } else {
                            z11 = true;
                        }
                        int i27 = z10;
                        while (i27 < size) {
                            TLRPC.Message message4 = messages_messages2.messages.get(i27);
                            if (i11 == 0) {
                                TLRPC.MessageAction messageAction = message4.action;
                                num = num2;
                                if (messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) {
                                    fv6Var6 = fv6Var3;
                                    TLRPC.User user2 = (TLRPC.User) fv6Var6.f(messageAction.user_id);
                                    if (user2 != null && user2.bot) {
                                        message4.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                        message4.flags |= 64;
                                    }
                                } else {
                                    fv6Var6 = fv6Var3;
                                }
                                TLRPC.MessageAction messageAction2 = message4.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    message4.unread = z10;
                                    message4.media_unread = z10;
                                } else if (j3 == j6) {
                                    message4.unread = (message4.out ? num3 : num).intValue() < message4.id ? z11 : z10;
                                } else {
                                    message4.unread = z11;
                                }
                            } else {
                                num = num2;
                                fv6Var6 = fv6Var3;
                            }
                            i27++;
                            num2 = num;
                            fv6Var3 = fv6Var6;
                        }
                        fv6 fv6Var14 = fv6Var3;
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
                                fv6Var5 = fv6Var14;
                                i16 = i11;
                                b = 2;
                                z9 = z10;
                                if (i16 == i17) {
                                    iba J1 = kq7Var.J1();
                                    boolean p = J1.p(messages_messages2.messages);
                                    if (messages_messages2 instanceof TLRPC.TL_messages_messagesSlice) {
                                        if (!J1.q(messages_messages2.count, j7, z9)) {
                                        }
                                        p = true;
                                    } else if (messages_messages2 instanceof TLRPC.TL_messages_messages) {
                                        if (!J1.q(messages_messages2.messages.size(), j7, z9)) {
                                        }
                                        p = true;
                                    } else if (messages_messages2 instanceof TLRPC.TL_messages_channelMessages) {
                                        if (!J1.q(messages_messages2.count, j7, z9)) {
                                        }
                                        p = true;
                                    }
                                    if (p) {
                                        an.h3(new gba(J1, b));
                                    }
                                }
                            }
                        }
                        fv6Var5 = fv6Var14;
                        TLRPC.messages_Messages messages_messages3 = messages_messages2;
                        z9 = z10;
                        long j17 = j11;
                        b = 2;
                        i17 = i19;
                        kq7Var.getMessagesStorage().m1(i10, i3, i11, j17, j3, messages_messages3, z8);
                        messages_messages2 = messages_messages3;
                        j7 = j3;
                        i16 = i11;
                        j8 = j17;
                        if (i16 == i17) {
                        }
                    } else {
                        j7 = j3;
                        j8 = j11;
                        i16 = i11;
                        fv6Var5 = fv6Var3;
                        b = 2;
                        i17 = 3;
                        z9 = false;
                    }
                    if (z4 && dm3.B(j8)) {
                        final TLRPC.messages_Messages messages_messages4 = messages_messages2;
                        final kq7 kq7Var3 = kq7Var;
                        an.h3(new Runnable() { // from class: bn7
                            @Override // java.lang.Runnable
                            public final void run() {
                                kq7.this.getNotificationCenter().k(e38.G, Integer.valueOf(i5), Integer.valueOf(messages_messages4.messages.size()), Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i7));
                            }
                        });
                        return;
                    }
                    final kq7 kq7Var4 = kq7Var;
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    i18 = z9;
                    int i28 = i18;
                    while (true) {
                        b2 = 16;
                        if (i18 < size) {
                            break;
                        }
                        TLRPC.Message message5 = messages_messages2.messages.get(i18);
                        message5.dialog_id = j8;
                        byte b3 = b;
                        vh7 vh7Var = new vh7(kq7Var4.currentAccount, message5, null, null, null, fv6Var5, fv6Var4, true, false, 0L, false, false, i16 == i17 ? 1 : i28, 0);
                        int i29 = i17;
                        vh7Var.r1 = i16 != 1 ? i28 : 1;
                        arrayList2.add(vh7Var);
                        if (z) {
                            if (message5.legacy && message5.layer < 240) {
                                arrayList3.add(Integer.valueOf(message5.id));
                            } else if ((vh7.r1(message5) instanceof TLRPC.TL_messageMediaUnsupported) && vh7.r1(message5).bytes != null) {
                                if (vh7.r1(message5).bytes.length != 0 && (vh7.r1(message5).bytes.length != 1 || vh7.r1(message5).bytes[i28] >= 240)) {
                                    if (vh7.r1(message5).bytes.length == 4) {
                                        byte[] bArr = vh7.r1(message5).bytes;
                                        Pattern pattern = Utilities.a;
                                    }
                                }
                                if (!vh7.o3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                            if (vh7.r1(message5) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (!(vh7.r1(message5).webpage instanceof TLRPC.TL_webPagePending) || vh7.r1(message5).webpage.date > kq7Var4.getConnectionsManager().getCurrentTime()) {
                                    if (vh7.r1(message5).webpage instanceof TLRPC.TL_webPageUrlPending) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(vh7.r1(message5).webpage.url);
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                            hashMap.put(vh7.r1(message5).webpage.url, arrayList4);
                                        }
                                        arrayList4.add(vh7Var);
                                    }
                                } else if (!vh7.o3(message5)) {
                                    arrayList3.add(Integer.valueOf(message5.id));
                                }
                            }
                        }
                        i18++;
                        messages_messages2 = messages_messages;
                        b = b3;
                        i17 = i29;
                    }
                    kq7Var4.getFileLoader().m(arrayList2);
                    if (pxa.o() == b) {
                        for (int i30 = i28; i30 < arrayList2.size(); i30++) {
                            ((vh7) arrayList2.get(i30)).R();
                        }
                    }
                    if (a41.a) {
                        mk4.b("process time=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + " count=" + arrayList2.size() + " for dialog  " + j8);
                    }
                    if (i16 != 9) {
                        Collections.sort(arrayList2, new cm6(b2));
                        if (!arrayList2.isEmpty()) {
                            ((vh7) w50.g(1, arrayList2)).k.welcomeTemplateFirst = true;
                            kq7Var4.M2.k(j8, arrayList2);
                        }
                    } else if (i16 == 1) {
                        Collections.sort(arrayList2, new cm6((byte) 17));
                    } else if (i16 == 5) {
                        Collections.sort(arrayList2, new cm6((byte) 18));
                        int i31 = i28;
                        while (i31 < arrayList2.size()) {
                            ?? r10 = (vh7) arrayList2.get(i31);
                            if (r10.p4()) {
                                int i32 = r10.k.reply_to.reply_to_msg_id;
                                int i33 = i28;
                                while (true) {
                                    if (i33 >= arrayList2.size()) {
                                        break;
                                    }
                                    if (i31 == i33 || arrayList2.get(i33) == r10 || ((vh7) arrayList2.get(i33)).i1() != i32) {
                                        i33++;
                                        i28 = i28;
                                    } else {
                                        r10.C = (vh7) arrayList2.get(i33);
                                        r10.m();
                                        TLRPC.MessageAction messageAction3 = r10.k.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) {
                                            r10.r0(null, null);
                                        } else if (messageAction3 instanceof TLRPC.TL_messageActionGameScore) {
                                            r10.n0(null);
                                        } else {
                                            r15 = i28;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionPaymentSent) {
                                                r10.q0(null, r15);
                                            } else if (messageAction3 instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                                r10.q0(null, true);
                                            }
                                        }
                                    }
                                }
                            }
                            r15 = i28;
                            i31++;
                            i28 = r15;
                        }
                    }
                    uwd.a(d);
                    final twd d2 = uwd.d(uwdVar2, "processLoadedMessages: runOnUIThread");
                    final long j18 = j8;
                    final long j19 = j7;
                    final uwd uwdVar3 = uwdVar2;
                    an.h3(new Runnable() { // from class: cn7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x0244  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            char c2;
                            int i34;
                            final int i35;
                            int i36;
                            int i37;
                            final kq7 kq7Var5;
                            long j20;
                            long j21;
                            HashMap hashMap2;
                            c7d c7dVar;
                            uwd.a(d2);
                            uwd uwdVar4 = uwdVar3;
                            twd d3 = uwd.d(uwdVar4, "processLoadedMessages: post runOnUIThread");
                            TLRPC.messages_Messages messages_messages5 = messages_messages;
                            ArrayList<TLRPC.User> arrayList5 = messages_messages5.users;
                            kq7 kq7Var6 = kq7.this;
                            final boolean z15 = z;
                            kq7Var6.q4(arrayList5, z15);
                            kq7Var6.j4(messages_messages5.chats, z15);
                            ArrayList<TLRPC.Document> arrayList6 = messages_messages5.animatedEmoji;
                            final boolean z16 = z4;
                            if (arrayList6 != null && z16) {
                                pn.g(kq7Var6.currentAccount).d(messages_messages5.animatedEmoji);
                            }
                            char c3 = 2;
                            final int i38 = i11;
                            final int i39 = i10;
                            if (i38 == 1) {
                                c2 = 2;
                                i35 = 0;
                            } else {
                                boolean z17 = z3;
                                int i40 = i6;
                                if (z17 && i39 == 2) {
                                    i34 = Integer.MAX_VALUE;
                                    int i41 = 0;
                                    while (i41 < messages_messages5.messages.size()) {
                                        TLRPC.Message message6 = messages_messages5.messages.get(i41);
                                        char c4 = c3;
                                        if ((!message6.out || message6.from_scheduled) && (i36 = message6.id) > i40 && i36 < i34) {
                                            i34 = i36;
                                        }
                                        i41++;
                                        c3 = c4;
                                    }
                                    c2 = c3;
                                } else {
                                    c2 = 2;
                                    i34 = Integer.MAX_VALUE;
                                }
                                i35 = i34 == Integer.MAX_VALUE ? i40 : i34;
                            }
                            final int i42 = i2;
                            final long j22 = j18;
                            final ArrayList arrayList7 = arrayList2;
                            if (i38 == 1 && i42 == 1) {
                                e38 notificationCenter = kq7Var6.getNotificationCenter();
                                Long valueOf3 = Long.valueOf(j22);
                                Integer valueOf4 = Integer.valueOf(arrayList7.size());
                                i37 = 1;
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf3;
                                objArr[1] = valueOf4;
                                objArr[c2] = Boolean.FALSE;
                                notificationCenter.k(e38.t1, objArr);
                            } else {
                                i37 = 1;
                            }
                            boolean B = dm3.B(j22);
                            final int i43 = i5;
                            final boolean z18 = z2;
                            final int i44 = i7;
                            final int i45 = i8;
                            final int i46 = i9;
                            final int i47 = i12;
                            final int i48 = i3;
                            final int i49 = i13;
                            if (B || i38 == 5) {
                                kq7Var5 = kq7Var6;
                                j20 = j22;
                                e38 notificationCenter2 = kq7Var5.getNotificationCenter();
                                Long valueOf5 = Long.valueOf(j20);
                                Integer valueOf6 = Integer.valueOf(i42);
                                Boolean valueOf7 = Boolean.valueOf(z15);
                                Integer valueOf8 = Integer.valueOf(i35);
                                Integer valueOf9 = Integer.valueOf(i44);
                                Integer valueOf10 = Integer.valueOf(i45);
                                Integer valueOf11 = Integer.valueOf(i46);
                                Integer valueOf12 = Integer.valueOf(i39);
                                Boolean valueOf13 = Boolean.valueOf(z18);
                                Integer valueOf14 = Integer.valueOf(i43);
                                Integer valueOf15 = Integer.valueOf(i47);
                                Integer valueOf16 = Integer.valueOf(i48);
                                Integer valueOf17 = Integer.valueOf(i49);
                                Integer valueOf18 = Integer.valueOf(i38);
                                i37 = i37;
                                Object[] objArr2 = new Object[15];
                                objArr2[0] = valueOf5;
                                objArr2[i37] = valueOf6;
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
                                notificationCenter2.k(e38.C, objArr2);
                            } else {
                                final twd d4 = uwd.d(uwdVar4, "loadReplyMessagesForMessages");
                                q57 mediaDataController = kq7Var6.getMediaDataController();
                                final int i50 = i;
                                final long j23 = j19;
                                final boolean z19 = z6;
                                kq7Var5 = kq7Var6;
                                Runnable runnable2 = new Runnable() { // from class: wn7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        uwd.a(d4);
                                        kq7 kq7Var7 = kq7.this;
                                        boolean z20 = z16;
                                        int i51 = i43;
                                        boolean z21 = z15;
                                        boolean z22 = z18;
                                        int i52 = i44;
                                        if (!z20) {
                                            kq7Var7.getNotificationCenter().k(e38.G, Integer.valueOf(i51), Integer.valueOf(i50), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i52));
                                            return;
                                        }
                                        final long j24 = j22;
                                        int i53 = i42;
                                        ArrayList arrayList8 = arrayList7;
                                        int i54 = i35;
                                        int i55 = i45;
                                        int i56 = i46;
                                        int i57 = i39;
                                        int i58 = i47;
                                        int i59 = i48;
                                        int i60 = i49;
                                        int i61 = i38;
                                        qo7 qo7Var = new qo7(kq7Var7, j24, i53, arrayList8, z21, i54, i52, i55, i56, i57, z22, i51, i58, i59, i60, i61);
                                        if (!z21 && i61 == 0) {
                                            final long j25 = j23;
                                            if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i57 == 2 || i57 == 3 || i57 == 4)) {
                                                final at7 messagesStorage = kq7Var7.getMessagesStorage();
                                                final vo7 vo7Var = new vo7(kq7Var7, arrayList8, qo7Var, (byte) 0);
                                                final long e = messagesStorage.getUserConfig().e();
                                                messagesStorage.a.b(new Runnable() { // from class: fs7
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
                                                        at7 at7Var = at7.this;
                                                        long j26 = j25;
                                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                                        try {
                                                            arrayList9 = new ArrayList();
                                                            arrayList10 = new ArrayList();
                                                            SQLiteDatabase sQLiteDatabase = at7Var.b;
                                                            long j27 = j24;
                                                            if (j26 != 0) {
                                                                try {
                                                                    Locale locale = Locale.US;
                                                                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    sQLiteCursor2 = null;
                                                                    try {
                                                                        tL_messages_messages.messages.clear();
                                                                        at7Var.p(e, true);
                                                                        if (sQLiteCursor2 != null) {
                                                                            sQLiteCursor2.dispose();
                                                                        }
                                                                        vo7Var.a(tL_messages_messages);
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
                                                                            vh7.a6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                            TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                            TLdeserialize.dialog_id = j27;
                                                                            if (TLdeserialize.ttl == 0) {
                                                                                TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                            }
                                                                            tL_messages_messages.messages.add(TLdeserialize);
                                                                            at7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                                        }
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    sQLiteCursor2 = sQLiteCursor3;
                                                                    tL_messages_messages.messages.clear();
                                                                    at7Var.p(e, true);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    vo7Var.a(tL_messages_messages);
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
                                                                at7Var.n0(arrayList9, tL_messages_messages.users, false);
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                at7Var.S(TextUtils.join(",", arrayList10), tL_messages_messages.chats);
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            tL_messages_messages.messages.clear();
                                                            at7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            vo7Var.a(tL_messages_messages);
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            sQLiteCursor2 = sQLiteCursor;
                                                            if (sQLiteCursor2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                        vo7Var.a(tL_messages_messages);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        qo7Var.run();
                                    }
                                };
                                j20 = j22;
                                mediaDataController.a1(arrayList7, j20, i38, j23, runnable2, i43, uwdVar4);
                            }
                            ArrayList arrayList8 = arrayList3;
                            if (!arrayList8.isEmpty()) {
                                fv6 fv6Var15 = kq7Var5.M1;
                                if (!arrayList8.isEmpty()) {
                                    int i51 = i37;
                                    final boolean z20 = i38 == i51 ? i51 : 0;
                                    final ArrayList arrayList9 = new ArrayList();
                                    TLRPC.Chat O0 = dm3.y(j20) ? kq7Var5.O0(Long.valueOf(-j20)) : null;
                                    ArrayList arrayList10 = (ArrayList) fv6Var15.f(j20);
                                    for (int i52 = 0; i52 < arrayList8.size(); i52++) {
                                        Integer num4 = (Integer) arrayList8.get(i52);
                                        if (arrayList10 == null || !arrayList10.contains(num4)) {
                                            arrayList9.add(num4);
                                        }
                                    }
                                    if (!arrayList9.isEmpty()) {
                                        if (arrayList10 == null) {
                                            arrayList10 = qz6.r(fv6Var15, j20);
                                        }
                                        arrayList10.addAll(arrayList9);
                                        if (yg2.T(O0)) {
                                            uyc uycVar = new uyc();
                                            uycVar.channel = kq7.k1(O0);
                                            uycVar.id = kq7.m1(arrayList9);
                                            c7dVar = uycVar;
                                        } else {
                                            c7d c7dVar2 = new c7d();
                                            c7dVar2.id = kq7.m1(arrayList9);
                                            c7dVar = c7dVar2;
                                        }
                                        ConnectionsManager connectionsManager = kq7Var5.getConnectionsManager();
                                        final long j24 = j20;
                                        final kq7 kq7Var7 = kq7Var5;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: ro7
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                kq7 kq7Var8 = kq7.this;
                                                ConcurrentHashMap concurrentHashMap3 = kq7Var8.V;
                                                ConcurrentHashMap concurrentHashMap4 = kq7Var8.U;
                                                if (tL_error != null) {
                                                    return;
                                                }
                                                TLRPC.messages_Messages messages_messages6 = (TLRPC.messages_Messages) tLObject;
                                                fv6 fv6Var16 = new fv6();
                                                for (int i53 = 0; i53 < messages_messages6.users.size(); i53++) {
                                                    TLRPC.User user3 = messages_messages6.users.get(i53);
                                                    fv6Var16.k(user3.id, user3);
                                                }
                                                fv6 fv6Var17 = new fv6();
                                                for (int i54 = 0; i54 < messages_messages6.chats.size(); i54++) {
                                                    TLRPC.Chat chat2 = messages_messages6.chats.get(i54);
                                                    fv6Var17.k(chat2.id, chat2);
                                                }
                                                long j25 = j24;
                                                Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                                if (num5 == null) {
                                                    num5 = Integer.valueOf(kq7Var8.getMessagesStorage().V(j25, false));
                                                    concurrentHashMap4.put(Long.valueOf(j25), num5);
                                                }
                                                Integer num6 = num5;
                                                Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                                boolean z21 = true;
                                                if (num7 == null) {
                                                    num7 = Integer.valueOf(kq7Var8.getMessagesStorage().V(j25, true));
                                                    concurrentHashMap3.put(Long.valueOf(j25), num7);
                                                }
                                                Integer num8 = num7;
                                                ArrayList arrayList11 = new ArrayList();
                                                int i55 = 0;
                                                while (true) {
                                                    int size5 = messages_messages6.messages.size();
                                                    ArrayList<TLRPC.Message> arrayList12 = messages_messages6.messages;
                                                    if (i55 >= size5) {
                                                        nz5.T(arrayList12);
                                                        kq7Var8.getMessagesStorage().m1(-1, 0, i38, j25, 0L, messages_messages6, false);
                                                        an.h3(new sn7(kq7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                                        return;
                                                    }
                                                    TLRPC.Message message7 = arrayList12.get(i55);
                                                    message7.dialog_id = j25;
                                                    if (!z20) {
                                                        message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                                    }
                                                    ArrayList arrayList13 = arrayList11;
                                                    arrayList13.add(new vh7(kq7Var8.currentAccount, message7, fv6Var16, fv6Var17, true, true));
                                                    i55++;
                                                    arrayList11 = arrayList13;
                                                    z21 = true;
                                                }
                                            }
                                        };
                                        j21 = j24;
                                        i38 = i38;
                                        connectionsManager.sendRequest(c7dVar, requestDelegate);
                                        hashMap2 = hashMap;
                                        if (!hashMap2.isEmpty()) {
                                            kq7Var5.v4(j21, hashMap2, i38);
                                        }
                                        uwd.a(d3);
                                        uwd.b(uwdVar4);
                                    }
                                }
                            }
                            j21 = j20;
                            hashMap2 = hashMap;
                            if (!hashMap2.isEmpty()) {
                            }
                            uwd.a(d3);
                            uwd.b(uwdVar4);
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
        fv6Var = new fv6();
        fv6Var2 = new fv6();
        while (i14 < messages_messages2.users.size()) {
        }
        while (i15 < messages_messages2.chats.size()) {
        }
        fv6 fv6Var82 = kq7Var2.L1;
        fv6 fv6Var92 = kq7Var2.K1;
        fv6 fv6Var102 = kq7Var2.J1;
        fv6 fv6Var112 = kq7Var2.I1;
        fv6 fv6Var122 = kq7Var2.H1;
        boolean z132 = z12;
        if (i11 == 1) {
        }
        if (dm3.B(j11)) {
        }
        uwdVar2 = uwdVar;
        kq7Var = kq7Var2;
        fv6Var3 = fv6Var;
        fv6Var4 = fv6Var2;
        j6 = 0;
        size = messages_messages2.messages.size();
        if (z) {
        }
        if (z4) {
        }
        final kq7 kq7Var42 = kq7Var;
        final ArrayList arrayList22 = new ArrayList();
        final ArrayList arrayList32 = new ArrayList();
        final HashMap hashMap2 = new HashMap();
        i18 = z9;
        int i282 = i18;
        while (true) {
            b2 = 16;
            if (i18 < size) {
            }
            i18++;
            messages_messages2 = messages_messages;
            b = b3;
            i17 = i29;
        }
        kq7Var42.getFileLoader().m(arrayList22);
        if (pxa.o() == b) {
        }
        if (a41.a) {
        }
        if (i16 != 9) {
        }
        uwd.a(d);
        final twd d22 = uwd.d(uwdVar2, "processLoadedMessages: runOnUIThread");
        final long j182 = j8;
        final long j192 = j7;
        final uwd uwdVar32 = uwdVar2;
        an.h3(new Runnable() { // from class: cn7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0244  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                char c2;
                int i34;
                final int i35;
                int i36;
                int i37;
                final kq7 kq7Var5;
                long j20;
                long j21;
                HashMap hashMap22;
                c7d c7dVar;
                uwd.a(d22);
                uwd uwdVar4 = uwdVar32;
                twd d3 = uwd.d(uwdVar4, "processLoadedMessages: post runOnUIThread");
                TLRPC.messages_Messages messages_messages5 = messages_messages;
                ArrayList<TLRPC.User> arrayList5 = messages_messages5.users;
                kq7 kq7Var6 = kq7.this;
                final boolean z15 = z;
                kq7Var6.q4(arrayList5, z15);
                kq7Var6.j4(messages_messages5.chats, z15);
                ArrayList<TLRPC.Document> arrayList6 = messages_messages5.animatedEmoji;
                final boolean z16 = z4;
                if (arrayList6 != null && z16) {
                    pn.g(kq7Var6.currentAccount).d(messages_messages5.animatedEmoji);
                }
                char c3 = 2;
                final int i38 = i11;
                final int i39 = i10;
                if (i38 == 1) {
                    c2 = 2;
                    i35 = 0;
                } else {
                    boolean z17 = z3;
                    int i40 = i6;
                    if (z17 && i39 == 2) {
                        i34 = Integer.MAX_VALUE;
                        int i41 = 0;
                        while (i41 < messages_messages5.messages.size()) {
                            TLRPC.Message message6 = messages_messages5.messages.get(i41);
                            char c4 = c3;
                            if ((!message6.out || message6.from_scheduled) && (i36 = message6.id) > i40 && i36 < i34) {
                                i34 = i36;
                            }
                            i41++;
                            c3 = c4;
                        }
                        c2 = c3;
                    } else {
                        c2 = 2;
                        i34 = Integer.MAX_VALUE;
                    }
                    i35 = i34 == Integer.MAX_VALUE ? i40 : i34;
                }
                final int i42 = i2;
                final long j22 = j182;
                final ArrayList arrayList7 = arrayList22;
                if (i38 == 1 && i42 == 1) {
                    e38 notificationCenter = kq7Var6.getNotificationCenter();
                    Long valueOf3 = Long.valueOf(j22);
                    Integer valueOf4 = Integer.valueOf(arrayList7.size());
                    i37 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf3;
                    objArr[1] = valueOf4;
                    objArr[c2] = Boolean.FALSE;
                    notificationCenter.k(e38.t1, objArr);
                } else {
                    i37 = 1;
                }
                boolean B = dm3.B(j22);
                final int i43 = i5;
                final boolean z18 = z2;
                final int i44 = i7;
                final int i45 = i8;
                final int i46 = i9;
                final int i47 = i12;
                final int i48 = i3;
                final int i49 = i13;
                if (B || i38 == 5) {
                    kq7Var5 = kq7Var6;
                    j20 = j22;
                    e38 notificationCenter2 = kq7Var5.getNotificationCenter();
                    Long valueOf5 = Long.valueOf(j20);
                    Integer valueOf6 = Integer.valueOf(i42);
                    Boolean valueOf7 = Boolean.valueOf(z15);
                    Integer valueOf8 = Integer.valueOf(i35);
                    Integer valueOf9 = Integer.valueOf(i44);
                    Integer valueOf10 = Integer.valueOf(i45);
                    Integer valueOf11 = Integer.valueOf(i46);
                    Integer valueOf12 = Integer.valueOf(i39);
                    Boolean valueOf13 = Boolean.valueOf(z18);
                    Integer valueOf14 = Integer.valueOf(i43);
                    Integer valueOf15 = Integer.valueOf(i47);
                    Integer valueOf16 = Integer.valueOf(i48);
                    Integer valueOf17 = Integer.valueOf(i49);
                    Integer valueOf18 = Integer.valueOf(i38);
                    i37 = i37;
                    Object[] objArr2 = new Object[15];
                    objArr2[0] = valueOf5;
                    objArr2[i37] = valueOf6;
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
                    notificationCenter2.k(e38.C, objArr2);
                } else {
                    final twd d4 = uwd.d(uwdVar4, "loadReplyMessagesForMessages");
                    q57 mediaDataController = kq7Var6.getMediaDataController();
                    final int i50 = i;
                    final long j23 = j192;
                    final boolean z19 = z6;
                    kq7Var5 = kq7Var6;
                    Runnable runnable2 = new Runnable() { // from class: wn7
                        @Override // java.lang.Runnable
                        public final void run() {
                            uwd.a(d4);
                            kq7 kq7Var7 = kq7.this;
                            boolean z20 = z16;
                            int i51 = i43;
                            boolean z21 = z15;
                            boolean z22 = z18;
                            int i52 = i44;
                            if (!z20) {
                                kq7Var7.getNotificationCenter().k(e38.G, Integer.valueOf(i51), Integer.valueOf(i50), Boolean.valueOf(z21), Boolean.valueOf(z22), Integer.valueOf(i52));
                                return;
                            }
                            final long j24 = j22;
                            int i53 = i42;
                            ArrayList arrayList8 = arrayList7;
                            int i54 = i35;
                            int i55 = i45;
                            int i56 = i46;
                            int i57 = i39;
                            int i58 = i47;
                            int i59 = i48;
                            int i60 = i49;
                            int i61 = i38;
                            qo7 qo7Var = new qo7(kq7Var7, j24, i53, arrayList8, z21, i54, i52, i55, i56, i57, z22, i51, i58, i59, i60, i61);
                            if (!z21 && i61 == 0) {
                                final long j25 = j23;
                                if ((j25 == 0 || z19) && !arrayList8.isEmpty() && (i57 == 2 || i57 == 3 || i57 == 4)) {
                                    final at7 messagesStorage = kq7Var7.getMessagesStorage();
                                    final vo7 vo7Var = new vo7(kq7Var7, arrayList8, qo7Var, (byte) 0);
                                    final long e = messagesStorage.getUserConfig().e();
                                    messagesStorage.a.b(new Runnable() { // from class: fs7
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
                                            at7 at7Var = at7.this;
                                            long j26 = j25;
                                            TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                            try {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                SQLiteDatabase sQLiteDatabase = at7Var.b;
                                                long j27 = j24;
                                                if (j26 != 0) {
                                                    try {
                                                        Locale locale = Locale.US;
                                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT read_state, data, send_state, mid, date, ttl FROM messages_topics WHERE uid = " + j27 + " AND topic_id = " + j26 + " AND mid < 0 ORDER BY date DESC, mid ASC", new Object[0]);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        sQLiteCursor2 = null;
                                                        try {
                                                            tL_messages_messages.messages.clear();
                                                            at7Var.p(e, true);
                                                            if (sQLiteCursor2 != null) {
                                                                sQLiteCursor2.dispose();
                                                            }
                                                            vo7Var.a(tL_messages_messages);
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
                                                                vh7.a6(sQLiteCursor3.intValue(0), TLdeserialize);
                                                                TLdeserialize.date = sQLiteCursor3.intValue(4);
                                                                TLdeserialize.dialog_id = j27;
                                                                if (TLdeserialize.ttl == 0) {
                                                                    TLdeserialize.ttl = sQLiteCursor3.intValue(5);
                                                                }
                                                                tL_messages_messages.messages.add(TLdeserialize);
                                                                at7.d(TLdeserialize, arrayList9, arrayList10, null);
                                                            }
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sQLiteCursor2 = sQLiteCursor3;
                                                        tL_messages_messages.messages.clear();
                                                        at7Var.p(e, true);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        vo7Var.a(tL_messages_messages);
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
                                                    at7Var.n0(arrayList9, tL_messages_messages.users, false);
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    at7Var.S(TextUtils.join(",", arrayList10), tL_messages_messages.chats);
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                tL_messages_messages.messages.clear();
                                                at7Var.p(e, true);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                vo7Var.a(tL_messages_messages);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor2 = sQLiteCursor;
                                                if (sQLiteCursor2 != null) {
                                                }
                                                throw th;
                                            }
                                            vo7Var.a(tL_messages_messages);
                                        }
                                    });
                                    return;
                                }
                            }
                            qo7Var.run();
                        }
                    };
                    j20 = j22;
                    mediaDataController.a1(arrayList7, j20, i38, j23, runnable2, i43, uwdVar4);
                }
                ArrayList arrayList8 = arrayList32;
                if (!arrayList8.isEmpty()) {
                    fv6 fv6Var15 = kq7Var5.M1;
                    if (!arrayList8.isEmpty()) {
                        int i51 = i37;
                        final boolean z20 = i38 == i51 ? i51 : 0;
                        final ArrayList arrayList9 = new ArrayList();
                        TLRPC.Chat O0 = dm3.y(j20) ? kq7Var5.O0(Long.valueOf(-j20)) : null;
                        ArrayList arrayList10 = (ArrayList) fv6Var15.f(j20);
                        for (int i52 = 0; i52 < arrayList8.size(); i52++) {
                            Integer num4 = (Integer) arrayList8.get(i52);
                            if (arrayList10 == null || !arrayList10.contains(num4)) {
                                arrayList9.add(num4);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            if (arrayList10 == null) {
                                arrayList10 = qz6.r(fv6Var15, j20);
                            }
                            arrayList10.addAll(arrayList9);
                            if (yg2.T(O0)) {
                                uyc uycVar = new uyc();
                                uycVar.channel = kq7.k1(O0);
                                uycVar.id = kq7.m1(arrayList9);
                                c7dVar = uycVar;
                            } else {
                                c7d c7dVar2 = new c7d();
                                c7dVar2.id = kq7.m1(arrayList9);
                                c7dVar = c7dVar2;
                            }
                            ConnectionsManager connectionsManager = kq7Var5.getConnectionsManager();
                            final long j24 = j20;
                            final kq7 kq7Var7 = kq7Var5;
                            RequestDelegate requestDelegate = new RequestDelegate() { // from class: ro7
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                    kq7 kq7Var8 = kq7.this;
                                    ConcurrentHashMap concurrentHashMap3 = kq7Var8.V;
                                    ConcurrentHashMap concurrentHashMap4 = kq7Var8.U;
                                    if (tL_error != null) {
                                        return;
                                    }
                                    TLRPC.messages_Messages messages_messages6 = (TLRPC.messages_Messages) tLObject;
                                    fv6 fv6Var16 = new fv6();
                                    for (int i53 = 0; i53 < messages_messages6.users.size(); i53++) {
                                        TLRPC.User user3 = messages_messages6.users.get(i53);
                                        fv6Var16.k(user3.id, user3);
                                    }
                                    fv6 fv6Var17 = new fv6();
                                    for (int i54 = 0; i54 < messages_messages6.chats.size(); i54++) {
                                        TLRPC.Chat chat2 = messages_messages6.chats.get(i54);
                                        fv6Var17.k(chat2.id, chat2);
                                    }
                                    long j25 = j24;
                                    Integer num5 = (Integer) concurrentHashMap4.get(Long.valueOf(j25));
                                    if (num5 == null) {
                                        num5 = Integer.valueOf(kq7Var8.getMessagesStorage().V(j25, false));
                                        concurrentHashMap4.put(Long.valueOf(j25), num5);
                                    }
                                    Integer num6 = num5;
                                    Integer num7 = (Integer) concurrentHashMap3.get(Long.valueOf(j25));
                                    boolean z21 = true;
                                    if (num7 == null) {
                                        num7 = Integer.valueOf(kq7Var8.getMessagesStorage().V(j25, true));
                                        concurrentHashMap3.put(Long.valueOf(j25), num7);
                                    }
                                    Integer num8 = num7;
                                    ArrayList arrayList11 = new ArrayList();
                                    int i55 = 0;
                                    while (true) {
                                        int size5 = messages_messages6.messages.size();
                                        ArrayList<TLRPC.Message> arrayList12 = messages_messages6.messages;
                                        if (i55 >= size5) {
                                            nz5.T(arrayList12);
                                            kq7Var8.getMessagesStorage().m1(-1, 0, i38, j25, 0L, messages_messages6, false);
                                            an.h3(new sn7(kq7Var8, j25, arrayList9, arrayList11, (byte) 17));
                                            return;
                                        }
                                        TLRPC.Message message7 = arrayList12.get(i55);
                                        message7.dialog_id = j25;
                                        if (!z20) {
                                            message7.unread = (message7.out ? num8 : num6).intValue() < message7.id ? z21 : false;
                                        }
                                        ArrayList arrayList13 = arrayList11;
                                        arrayList13.add(new vh7(kq7Var8.currentAccount, message7, fv6Var16, fv6Var17, true, true));
                                        i55++;
                                        arrayList11 = arrayList13;
                                        z21 = true;
                                    }
                                }
                            };
                            j21 = j24;
                            i38 = i38;
                            connectionsManager.sendRequest(c7dVar, requestDelegate);
                            hashMap22 = hashMap2;
                            if (!hashMap22.isEmpty()) {
                                kq7Var5.v4(j21, hashMap22, i38);
                            }
                            uwd.a(d3);
                            uwd.b(uwdVar4);
                        }
                    }
                }
                j21 = j20;
                hashMap22 = hashMap2;
                if (!hashMap22.isEmpty()) {
                }
                uwd.a(d3);
                uwd.b(uwdVar4);
            }
        });
    }

    public final void b5(long j, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar) {
        if (tL_chatBannedRights == null) {
            return;
        }
        t4d t4dVar = new t4d();
        t4dVar.peer = n1(-j);
        t4dVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequestTypedAndProcessUpdates(t4dVar, new oc((byte) 0), new jo7(this, j, eVar, t4dVar, z));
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
        TLRPC.Dialog dialog;
        boolean[] zArr2;
        int i3;
        int i4;
        int i5 = i;
        m2d m2dVar = new m2d();
        m2dVar.folder_peers = new ArrayList<>();
        if (j == 0) {
            long e = getUserConfig().e();
            int size = arrayList.size();
            int i6 = 0;
            boolean z = false;
            int i7 = 0;
            boolean[] zArr3 = null;
            while (i6 < size) {
                long longValue = ((Long) arrayList.get(i6)).longValue();
                if ((dm3.y(longValue) || dm3.D(longValue) || dm3.B(longValue)) && !((i5 == 1 && (longValue == e || longValue == 777000 || K2(longValue, false))) || (dialog = (TLRPC.Dialog) this.W.f(longValue)) == null)) {
                    dialog.folder_id = i5;
                    if (i2 > 0) {
                        dialog.pinned = true;
                        dialog.pinnedNum = i2;
                    } else {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                    }
                    if (zArr3 == null) {
                        boolean[] zArr4 = new boolean[1];
                        this.m0 = true;
                        r0(i5, zArr4);
                        zArr2 = zArr4;
                    } else {
                        zArr2 = zArr3;
                    }
                    if (dm3.B(longValue)) {
                        i3 = size;
                        int i8 = i5;
                        i4 = i6;
                        getMessagesStorage().M1(null, null, longValue, i8);
                        i5 = i8;
                    } else {
                        i3 = size;
                        i4 = i6;
                        m4c m4cVar = new m4c();
                        m4cVar.folder_id = i5;
                        m4cVar.peer = n1(longValue);
                        m2dVar.folder_peers.add(m4cVar);
                        i7 = m4cVar.getObjectSize() + i7;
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
            getNotificationCenter().k(e38.r, new Object[0]);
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
                    nativeByteBuffer2.writeInt32(m2dVar.folder_peers.size());
                    int size2 = m2dVar.folder_peers.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        m2dVar.folder_peers.get(i9).serializeToStream(nativeByteBuffer2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    nativeByteBuffer = nativeByteBuffer2;
                    mk4.g(e, true);
                    nativeByteBuffer2 = nativeByteBuffer;
                    j2 = getMessagesStorage().B(nativeByteBuffer2);
                    zArr = zArr3;
                    if (!m2dVar.folder_peers.isEmpty()) {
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
            m2dVar.folder_peers = arrayList2;
            zArr = null;
            j2 = j;
        }
        if (!m2dVar.folder_peers.isEmpty()) {
            getConnectionsManager().sendRequest(m2dVar, new el7(this, j2, (byte) 10));
            getMessagesStorage().M1(null, m2dVar.folder_peers, 0L, i5);
        }
        if (zArr != null) {
            return 0;
        }
        return zArr[0] ? 2 : 1;
    }

    public final void c0(int i, int i2, long j, long j2) {
        getMessagesStorage().a.b(new xl7(this, j, j2, i, i2, (byte) 0));
    }

    public final TLRPC.EncryptedChat c1(Integer num) {
        return (TLRPC.EncryptedChat) this.c.get(num);
    }

    public final TLRPC.UserFull c2(long j) {
        return (TLRPC.UserFull) this.g1.f(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x06ad, code lost:
    
        if (r5 == r15) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x06b1, code lost:
    
        if (r3 == r8) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x082c, code lost:
    
        if (r4.id != r2.id) goto L354;
     */
    /* JADX WARN: Removed duplicated region for block: B:1070:0x1885  */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x1903  */
    /* JADX WARN: Removed duplicated region for block: B:1094:0x1964  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x1974  */
    /* JADX WARN: Removed duplicated region for block: B:1098:0x1978  */
    /* JADX WARN: Removed duplicated region for block: B:1101:0x197e  */
    /* JADX WARN: Removed duplicated region for block: B:1110:0x19be  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x19d1  */
    /* JADX WARN: Removed duplicated region for block: B:1116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1118:0x1971  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0d72  */
    /* JADX WARN: Removed duplicated region for block: B:981:0x1711  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x172d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c3(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, fv6 fv6Var, int i2, LongSparseIntArray longSparseIntArray, fv6 fv6Var2, fv6 fv6Var3, ArrayList arrayList5, fv6 fv6Var4, fv6 fv6Var5, jb4 jb4Var, fv6 fv6Var6, boolean z, ArrayList arrayList6, ArrayList arrayList7, fv6 fv6Var7, fv6 fv6Var8, fv6 fv6Var9, ArrayList arrayList8) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        fv6 fv6Var10;
        boolean z3;
        fv6 fv6Var11;
        int i8;
        char c;
        int i9;
        int i10;
        vh7 vh7Var;
        int i11;
        boolean z4;
        fv6 fv6Var12;
        int i12;
        int i13;
        long j;
        char c2;
        boolean z6;
        int i14;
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
        ConferenceCall conferenceCall;
        TLRPC.ChatFull P0;
        TLRPC.UserFull userFull;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        long j2;
        boolean z7;
        boolean z8;
        long j3;
        TLRPC.ChatFull P02;
        TLRPC.InputGroupCall inputGroupCall;
        int i29;
        wg2 i1;
        SharedPreferences.Editor editor;
        long j4;
        long j5;
        Boolean bool;
        Boolean bool2;
        TLRPC.User user;
        TLRPC.UserProfilePhoto userProfilePhoto;
        boolean z9;
        int i30;
        long j6;
        ArrayList<cgc> arrayList12;
        int i31;
        String str;
        kq7 kq7Var = this;
        ArrayList arrayList13 = arrayList;
        ArrayList arrayList14 = arrayList2;
        int i32 = e38.z;
        int i33 = e38.y;
        int i34 = e38.l0;
        int i35 = e38.o0;
        byte b = 0;
        int i36 = e38.G0;
        if (arrayList13 != null) {
            ArrayList arrayList15 = new ArrayList();
            ArrayList arrayList16 = new ArrayList();
            int size = arrayList13.size();
            int i37 = i;
            int i38 = 0;
            SharedPreferences.Editor editor2 = null;
            int i39 = 0;
            z2 = false;
            while (i38 < size) {
                x9c x9cVar = (x9c) arrayList13.get(i38);
                int i40 = i32;
                if (x9cVar instanceof scc) {
                    i14 = i33;
                    i15 = i34;
                    kq7Var.getMessagesStorage().a.b(new xd7(kq7Var, (scc) x9cVar, (byte) 5));
                } else {
                    i14 = i33;
                    i15 = i34;
                    byte b2 = 7;
                    if (x9cVar instanceof zdc) {
                        zdc zdcVar = (zdc) x9cVar;
                        d7c d7cVar = zdcVar.key;
                        if (d7cVar == d7c.y) {
                            kq7Var.getContactsController().M(0, zdcVar.rules);
                        } else if (d7cVar == d7c.d) {
                            kq7Var.getContactsController().M(1, zdcVar.rules);
                        } else if (d7cVar == d7c.h) {
                            kq7Var.getContactsController().M(2, zdcVar.rules);
                        } else if (d7cVar == d7c.r) {
                            kq7Var.getContactsController().M(3, zdcVar.rules);
                        } else if (d7cVar == d7c.s) {
                            kq7Var.getContactsController().M(4, zdcVar.rules);
                        } else if (d7cVar == d7c.e) {
                            kq7Var.getContactsController().M(5, zdcVar.rules);
                        } else if (d7cVar == d7c.n) {
                            kq7Var.getContactsController().M(6, zdcVar.rules);
                        } else if (d7cVar == d7c.b) {
                            kq7Var.getContactsController().M(7, zdcVar.rules);
                        } else if (d7cVar == d7c.H) {
                            kq7Var.getContactsController().M(8, zdcVar.rules);
                        } else if (d7cVar == d7c.a) {
                            kq7Var.getContactsController().M(9, zdcVar.rules);
                        } else if (d7cVar == d7c.c) {
                            kq7Var.getContactsController().M(11, zdcVar.rules);
                        } else if (d7cVar == d7c.x) {
                            kq7Var.getContactsController().M(12, zdcVar.rules);
                        }
                    } else if (x9cVar instanceof cfc) {
                        h55.c(kq7Var.currentAccount).h((cfc) x9cVar);
                    } else if (x9cVar instanceof dfc) {
                        h55.c(kq7Var.currentAccount).i((dfc) x9cVar);
                    } else if (x9cVar instanceof ffc) {
                        bw0.g(kq7Var.currentAccount).q((ffc) x9cVar);
                    } else {
                        if (x9cVar instanceof sfc) {
                            sfc sfcVar = (sfc) x9cVar;
                            TLRPC.User b22 = kq7Var.b2(Long.valueOf(sfcVar.user_id));
                            TLRPC.UserStatus userStatus = sfcVar.status;
                            if (userStatus instanceof TLRPC.TL_userStatusRecently) {
                                userStatus.expires = -100;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastWeek) {
                                userStatus.expires = -101;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastMonth) {
                                userStatus.expires = -102;
                            }
                            i16 = size;
                            if (b22 != null) {
                                b22.id = sfcVar.user_id;
                                b22.status = userStatus;
                            }
                            TLRPC.TL_user tL_user = new TLRPC.TL_user();
                            tL_user.id = sfcVar.user_id;
                            tL_user.status = sfcVar.status;
                            arrayList16.add(tL_user);
                            if (sfcVar.user_id == kq7Var.getUserConfig().e()) {
                                kq7Var.getNotificationsController().V(sfcVar.status.expires);
                            }
                        } else {
                            i16 = size;
                            if (x9cVar instanceof xcc) {
                                xcc xccVar = (xcc) x9cVar;
                                sgb.t(kq7Var.currentAccount).a0(xccVar.channel_id, dm3.n(xccVar.saved_peer_id), xccVar.exception);
                            } else if (x9cVar instanceof pdc) {
                                fj2.e(kq7Var.currentAccount).m((pdc) x9cVar);
                            } else if (x9cVar instanceof pfc) {
                                pfc pfcVar = (pfc) x9cVar;
                                TLRPC.User b23 = kq7Var.b2(Long.valueOf(pfcVar.user_id));
                                if (b23 != null) {
                                    b23.id = pfcVar.user_id;
                                    b23.emoji_status = pfcVar.emoji_status;
                                    if (zfe.D(b23)) {
                                        e38 notificationCenter = kq7Var.getNotificationCenter();
                                        int i41 = e38.v5;
                                        Object[] objArr = new Object[1];
                                        objArr[b] = b23;
                                        notificationCenter.k(i41, objArr);
                                    }
                                }
                                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                                tL_user2.id = pfcVar.user_id;
                                tL_user2.emoji_status = pfcVar.emoji_status;
                                arrayList15.add(tL_user2);
                            } else if (x9cVar instanceof qfc) {
                                qfc qfcVar = (qfc) x9cVar;
                                TLRPC.User b24 = kq7Var.b2(Long.valueOf(qfcVar.user_id));
                                if (b24 != null) {
                                    if (!zfe.y(b24)) {
                                        b24.first_name = qfcVar.first_name;
                                        b24.last_name = qfcVar.last_name;
                                    }
                                    if (b24.usernames != null) {
                                        for (int i42 = 0; i42 < b24.usernames.size(); i42++) {
                                            cgc cgcVar = b24.usernames.get(i42);
                                            if (cgcVar != null && !TextUtils.isEmpty(cgcVar.username)) {
                                                kq7Var.e.remove(cgcVar.username);
                                            }
                                        }
                                    }
                                    int i43 = 0;
                                    while (true) {
                                        int size2 = qfcVar.usernames.size();
                                        arrayList12 = qfcVar.usernames;
                                        if (i43 >= size2) {
                                            break;
                                        }
                                        String str2 = arrayList12.get(i43).username;
                                        if (!TextUtils.isEmpty(str2) && qfcVar.usernames.get(i43).active) {
                                            kq7Var.e.put(str2, b24);
                                        }
                                        i43++;
                                    }
                                    if (arrayList12 != null) {
                                        int size3 = arrayList12.size();
                                        i31 = 1;
                                        str = null;
                                        if (size3 > 1) {
                                            b24.username = null;
                                            b24.usernames = qfcVar.usernames;
                                        }
                                    } else {
                                        i31 = 1;
                                        str = null;
                                    }
                                    ArrayList<cgc> arrayList17 = qfcVar.usernames;
                                    b24.username = (arrayList17 == null || arrayList17.size() != i31) ? str : qfcVar.usernames.get(0).username;
                                    b24.usernames.clear();
                                }
                                TLRPC.TL_user tL_user3 = new TLRPC.TL_user();
                                tL_user3.id = qfcVar.user_id;
                                tL_user3.first_name = qfcVar.first_name;
                                tL_user3.last_name = qfcVar.last_name;
                                ArrayList<cgc> arrayList18 = qfcVar.usernames;
                                tL_user3.username = (arrayList18 == null || arrayList18.size() != 1) ? null : qfcVar.usernames.get(0).username;
                                arrayList15.add(tL_user3);
                            } else {
                                if (x9cVar instanceof pbc) {
                                    pbc pbcVar = (pbc) x9cVar;
                                    TLRPC.DialogPeer dialogPeer = pbcVar.peer;
                                    i17 = i16;
                                    i18 = i38;
                                    i19 = i35;
                                    i20 = i36;
                                    arrayList9 = arrayList15;
                                    i21 = i40;
                                    i22 = i14;
                                    i23 = i15;
                                    arrayList10 = arrayList16;
                                    if (!kq7Var.R3(dialogPeer instanceof TLRPC.TL_dialogPeer ? dm3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer) : 0L, pbcVar.pinned, null, -1L)) {
                                        kq7Var.getUserConfig().x(pbcVar.folder_id, false);
                                        kq7Var.getUserConfig().u(false);
                                        kq7Var.o3(pbcVar.folder_id);
                                    }
                                    i26 = i37;
                                } else {
                                    i17 = i16;
                                    arrayList9 = arrayList15;
                                    arrayList10 = arrayList16;
                                    i18 = i38;
                                    i19 = i35;
                                    byte b3 = b;
                                    i20 = i36;
                                    i21 = i40;
                                    i22 = i14;
                                    i23 = i15;
                                    byte b4 = 2;
                                    if (x9cVar instanceof udc) {
                                        udc udcVar = (udc) x9cVar;
                                        kq7Var.getUserConfig().x(udcVar.folder_id, false);
                                        kq7Var.getUserConfig().u(false);
                                        if (udcVar.order != null) {
                                            ArrayList arrayList19 = new ArrayList();
                                            ArrayList<TLRPC.DialogPeer> arrayList20 = udcVar.order;
                                            int size4 = arrayList20.size();
                                            int i44 = 0;
                                            while (i44 < size4) {
                                                TLRPC.DialogPeer dialogPeer2 = arrayList20.get(i44);
                                                if (dialogPeer2 instanceof TLRPC.TL_dialogPeer) {
                                                    TLRPC.Peer peer = ((TLRPC.TL_dialogPeer) dialogPeer2).peer;
                                                    i30 = i37;
                                                    long j7 = peer.user_id;
                                                    if (j7 != 0) {
                                                        j6 = j7;
                                                    } else {
                                                        long j8 = peer.chat_id;
                                                        j6 = j8 != 0 ? -j8 : -peer.channel_id;
                                                    }
                                                } else {
                                                    i30 = i37;
                                                    j6 = 0;
                                                }
                                                i44 = kuf.f(i44, 1, j6, arrayList19);
                                                i37 = i30;
                                            }
                                        }
                                        i24 = i37;
                                        kq7Var.o3(udcVar.folder_id);
                                    } else {
                                        i24 = i37;
                                        if (x9cVar instanceof idc) {
                                            idc idcVar = (idc) x9cVar;
                                            long n = dm3.n(idcVar.peer);
                                            int i45 = idcVar.story_id;
                                            TLRPC.Message message = new TLRPC.Message();
                                            message.id = -i45;
                                            message.dialog_id = n;
                                            message.peer_id = kq7Var.C1(n);
                                            message.date = kq7Var.getConnectionsManager().getCurrentTime();
                                            TLRPC.User b25 = kq7Var.getMessagesController().b2(Long.valueOf(message.dialog_id));
                                            if (b25 == null || !A1(kq7Var.currentAccount).getBoolean("EnableReactionsPreview", true)) {
                                                z9 = false;
                                                message.message = qo6.Z(2131746087, new Object[0]);
                                            } else {
                                                jm9 a = jm9.d(idcVar.reaction).a();
                                                if (a.f != null) {
                                                    String j9 = zfe.j(b25);
                                                    String str3 = a.f;
                                                    Object[] objArr2 = new Object[2];
                                                    objArr2[b3] = j9;
                                                    objArr2[1] = str3;
                                                    message.message = qo6.Z(2131746088, objArr2);
                                                    z9 = false;
                                                } else {
                                                    z9 = false;
                                                    message.message = qo6.Z(2131746087, new Object[0]);
                                                }
                                            }
                                            ArrayList arrayList21 = new ArrayList();
                                            vh7 vh7Var2 = new vh7(kq7Var.currentAccount, message, z9, z9);
                                            vh7Var2.J = true;
                                            vh7Var2.a = (byte) 1;
                                            if (b25 == null || zfe.z(b25)) {
                                                vh7Var2.c = qo6.L0(2131746086);
                                            } else {
                                                vh7Var2.c = zfe.j(b25);
                                            }
                                            arrayList21.add(vh7Var2);
                                            kq7Var.getNotificationsController().K(arrayList21, true, false, null);
                                        } else if (x9cVar instanceof efc) {
                                            efc efcVar = (efc) x9cVar;
                                            boolean z10 = efcVar.balance instanceof TL_stars.TL_starsTonAmount;
                                            sgb.v(kq7Var.currentAccount, z10).j0(efcVar.balance);
                                            sgb.v(kq7Var.currentAccount, z10).Q(false);
                                        } else {
                                            if (x9cVar instanceof ofc) {
                                                ofc ofcVar = (ofc) x9cVar;
                                                TLRPC.User b26 = kq7Var.b2(Long.valueOf(ofcVar.user_id));
                                                if (arrayList14 != null) {
                                                    for (int i46 = 0; i46 < arrayList14.size(); i46++) {
                                                        user = (TLRPC.User) arrayList14.get(i46);
                                                        if (user != null && user.id == ofcVar.user_id) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                user = null;
                                                if (user == null || (userProfilePhoto = user.photo) == null) {
                                                    arrayList11 = arrayList9;
                                                } else {
                                                    if (b26 != null) {
                                                        b26.photo = userProfilePhoto;
                                                    }
                                                    TLRPC.TL_user tL_user4 = new TLRPC.TL_user();
                                                    tL_user4.id = user.id;
                                                    tL_user4.photo = user.photo;
                                                    arrayList11 = arrayList9;
                                                    arrayList11.add(tL_user4);
                                                }
                                                if (zfe.D(b26)) {
                                                    i25 = i23;
                                                    kq7Var.getNotificationCenter().k(i25, new Object[0]);
                                                } else {
                                                    i25 = i23;
                                                }
                                            } else {
                                                i25 = i23;
                                                arrayList11 = arrayList9;
                                                if (x9cVar instanceof rfc) {
                                                    rfc rfcVar = (rfc) x9cVar;
                                                    TLRPC.User b27 = kq7Var.b2(Long.valueOf(rfcVar.user_id));
                                                    if (b27 != null) {
                                                        b27.phone = rfcVar.phone;
                                                        Utilities.h.b(new mk7(kq7Var, b27, b4));
                                                        if (zfe.D(b27)) {
                                                            kq7Var.getNotificationCenter().k(i25, new Object[0]);
                                                        }
                                                    }
                                                    TLRPC.TL_user tL_user5 = new TLRPC.TL_user();
                                                    tL_user5.id = rfcVar.user_id;
                                                    tL_user5.phone = rfcVar.phone;
                                                    arrayList11.add(tL_user5);
                                                } else {
                                                    if (x9cVar instanceof jdc) {
                                                        jdc jdcVar = (jdc) x9cVar;
                                                        if (jdcVar.notify_settings instanceof TLRPC.TL_peerNotifySettings) {
                                                            i39 |= 32;
                                                            if (editor2 == null) {
                                                                editor2 = kq7Var.c4.edit();
                                                            }
                                                            SharedPreferences.Editor editor3 = editor2;
                                                            kq7Var.getConnectionsManager().getCurrentTime();
                                                            TLRPC.NotifyPeer notifyPeer = jdcVar.peer;
                                                            if (notifyPeer instanceof TLRPC.TL_notifyPeer) {
                                                                editor = editor3;
                                                                TLRPC.Peer peer2 = ((TLRPC.TL_notifyPeer) notifyPeer).peer;
                                                                long j10 = peer2.user_id;
                                                                if (j10 != 0) {
                                                                    j4 = j10;
                                                                } else {
                                                                    long j11 = peer2.chat_id;
                                                                    j4 = j11 != 0 ? -j11 : -peer2.channel_id;
                                                                }
                                                                j5 = 0;
                                                            } else if (notifyPeer instanceof TLRPC.TL_notifyForumTopic) {
                                                                TLRPC.TL_notifyForumTopic tL_notifyForumTopic = (TLRPC.TL_notifyForumTopic) notifyPeer;
                                                                TLRPC.Peer peer3 = tL_notifyForumTopic.peer;
                                                                j4 = peer3.user_id;
                                                                if (j4 == 0) {
                                                                    long j12 = peer3.chat_id;
                                                                    j4 = j12 != 0 ? -j12 : -peer3.channel_id;
                                                                }
                                                                editor = editor3;
                                                                j5 = tL_notifyForumTopic.top_msg_id;
                                                            } else {
                                                                if (notifyPeer instanceof TLRPC.TL_notifyChats) {
                                                                    TLRPC.PeerNotifySettings peerNotifySettings = jdcVar.notify_settings;
                                                                    if ((peerNotifySettings.flags & 1) != 0) {
                                                                        editor3.putBoolean("EnablePreviewGroup", peerNotifySettings.show_previews);
                                                                    }
                                                                    if ((jdcVar.notify_settings.flags & 4) != 0) {
                                                                        int i47 = kq7Var.c4.getInt("EnableGroup2", 0);
                                                                        int i48 = jdcVar.notify_settings.mute_until;
                                                                        if (i47 != i48) {
                                                                            editor3.putInt("EnableGroup2", i48);
                                                                            editor3.putBoolean("overwrite_group", true);
                                                                            an.h3(new sl7(kq7Var, (byte) 18));
                                                                        }
                                                                    }
                                                                    editor = editor3;
                                                                    kq7Var.getNotificationsController().k0.a(jdcVar.notify_settings.android_sound, editor, 0L, 0L, 0);
                                                                } else {
                                                                    if (notifyPeer instanceof TLRPC.TL_notifyUsers) {
                                                                        TLRPC.PeerNotifySettings peerNotifySettings2 = jdcVar.notify_settings;
                                                                        if ((peerNotifySettings2.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewAll", peerNotifySettings2.show_previews);
                                                                        }
                                                                        int i49 = jdcVar.notify_settings.flags;
                                                                        Boolean valueOf = kq7Var.c4.contains("EnableAllStories") ? Boolean.valueOf(kq7Var.c4.getBoolean("EnableAllStories", true)) : null;
                                                                        Boolean valueOf2 = kq7Var.c4.contains("EnableHideStoriesSenders") ? Boolean.valueOf(kq7Var.c4.getBoolean("EnableHideStoriesSenders", true)) : null;
                                                                        TLRPC.PeerNotifySettings peerNotifySettings3 = jdcVar.notify_settings;
                                                                        if ((peerNotifySettings3.flags & 64) != 0) {
                                                                            boolean z11 = !peerNotifySettings3.stories_muted;
                                                                            bool = Boolean.valueOf(z11);
                                                                            editor3.putBoolean("EnableAllStories", z11);
                                                                        } else {
                                                                            bool = null;
                                                                        }
                                                                        TLRPC.PeerNotifySettings peerNotifySettings4 = jdcVar.notify_settings;
                                                                        if ((peerNotifySettings4.flags & 128) != 0) {
                                                                            boolean z12 = peerNotifySettings4.stories_hide_sender;
                                                                            bool2 = Boolean.valueOf(z12);
                                                                            editor3.putBoolean("EnableHideStoriesSenders", z12);
                                                                        } else {
                                                                            bool2 = null;
                                                                        }
                                                                        if ((valueOf == null) == (bool == null)) {
                                                                            if ((valueOf2 == null) == (bool2 == null)) {
                                                                                if (valueOf != null) {
                                                                                }
                                                                                if (valueOf2 != null) {
                                                                                }
                                                                                kq7Var.getNotificationsController().k0.a(jdcVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                                if ((jdcVar.notify_settings.flags & 4) != 0) {
                                                                                    int i50 = kq7Var.c4.getInt("EnableAll2", 0);
                                                                                    int i51 = jdcVar.notify_settings.mute_until;
                                                                                    if (i50 != i51) {
                                                                                        editor3.putInt("EnableAll2", i51);
                                                                                        editor3.putBoolean("overwrite_private", true);
                                                                                        an.h3(new sl7(kq7Var, (byte) 19));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        editor3.putBoolean("overwrite_stories", true);
                                                                        kq7Var.getNotificationsController().k0.a(jdcVar.notify_settings.android_sound, editor3, 0L, 0L, 1);
                                                                        if ((jdcVar.notify_settings.flags & 4) != 0) {
                                                                        }
                                                                    } else if (notifyPeer instanceof TLRPC.TL_notifyBroadcasts) {
                                                                        TLRPC.PeerNotifySettings peerNotifySettings5 = jdcVar.notify_settings;
                                                                        if ((peerNotifySettings5.flags & 1) != 0) {
                                                                            editor3.putBoolean("EnablePreviewChannel", peerNotifySettings5.show_previews);
                                                                        }
                                                                        if ((jdcVar.notify_settings.flags & 4) != 0) {
                                                                            int i52 = kq7Var.c4.getInt("EnableChannel2", 0);
                                                                            int i53 = jdcVar.notify_settings.mute_until;
                                                                            if (i52 != i53) {
                                                                                editor3.putInt("EnableChannel2", i53);
                                                                                editor3.putBoolean("overwrite_channel", true);
                                                                                an.h3(new sl7(kq7Var, (byte) 20));
                                                                            }
                                                                        }
                                                                        editor = editor3;
                                                                        kq7Var.getNotificationsController().k0.a(jdcVar.notify_settings.android_sound, editor, 0L, 0L, 2);
                                                                    }
                                                                    editor = editor3;
                                                                }
                                                                at7 messagesStorage = kq7Var.getMessagesStorage();
                                                                messagesStorage.a.b(new xq7(messagesStorage, (byte) 14));
                                                                editor2 = editor;
                                                            }
                                                            long j13 = j4;
                                                            r58 r58Var = kq7Var.getNotificationsController().k0;
                                                            TLRPC.PeerNotifySettings peerNotifySettings6 = jdcVar.notify_settings;
                                                            r58Var.getClass();
                                                            if (peerNotifySettings6 != null) {
                                                                Utilities.e.b(new e60((Object) r58Var, j13, j5, (Object) peerNotifySettings6, (byte) 12));
                                                            }
                                                            at7 messagesStorage2 = kq7Var.getMessagesStorage();
                                                            messagesStorage2.a.b(new xq7(messagesStorage2, (byte) 14));
                                                            editor2 = editor;
                                                        }
                                                        i23 = i25;
                                                        i37 = i24;
                                                    } else if (x9cVar instanceof afc) {
                                                        c4b.n(kq7Var.currentAccount).A((afc) x9cVar);
                                                    } else if (x9cVar instanceof zcc) {
                                                        kq7Var.V1().b((zcc) x9cVar);
                                                    } else if (x9cVar instanceof adc) {
                                                        kq7Var.V1().c((adc) x9cVar);
                                                    } else if (x9cVar instanceof jac) {
                                                        jac jacVar = (jac) x9cVar;
                                                        TLRPC.Dialog dialog = (TLRPC.Dialog) kq7Var.W.f(-jacVar.channel_id);
                                                        TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(jacVar.channel_id));
                                                        if (O0 != null) {
                                                            if (dialog == null && (O0 instanceof TLRPC.TL_channel) && !O0.left) {
                                                                Utilities.d.b(new xd7(kq7Var, jacVar, (byte) 15));
                                                            } else if (yg2.r0(O0) && dialog != null && !kq7Var.H2(dialog.id)) {
                                                                TLRPC.Dialog dialog2 = kq7Var.v2;
                                                                if (dialog2 != null) {
                                                                    i23 = i25;
                                                                } else {
                                                                    i23 = i25;
                                                                }
                                                                kq7Var.V(0, dialog.id, false);
                                                                if ((!(O0 instanceof TLRPC.TL_channelForbidden) || O0.kicked) && (i1 = kq7Var.i1(O0.id, false, null)) != null) {
                                                                    fcc fccVar = new fcc();
                                                                    fccVar.peer = kq7Var.C1(-O0.id);
                                                                    TLRPC.TL_groupCallDiscarded tL_groupCallDiscarded = new TLRPC.TL_groupCallDiscarded();
                                                                    fccVar.call = tL_groupCallDiscarded;
                                                                    TLRPC.GroupCall groupCall = i1.b;
                                                                    tL_groupCallDiscarded.id = groupCall.id;
                                                                    tL_groupCallDiscarded.access_hash = groupCall.access_hash;
                                                                    i1.p(tL_groupCallDiscarded);
                                                                    if (VoIPService.getSharedInstance() != null) {
                                                                        VoIPService.getSharedInstance().onGroupCallUpdated(fccVar.call);
                                                                    }
                                                                }
                                                            }
                                                            i23 = i25;
                                                            if (!(O0 instanceof TLRPC.TL_channelForbidden)) {
                                                            }
                                                            fcc fccVar2 = new fcc();
                                                            fccVar2.peer = kq7Var.C1(-O0.id);
                                                            TLRPC.TL_groupCallDiscarded tL_groupCallDiscarded2 = new TLRPC.TL_groupCallDiscarded();
                                                            fccVar2.call = tL_groupCallDiscarded2;
                                                            TLRPC.GroupCall groupCall2 = i1.b;
                                                            tL_groupCallDiscarded2.id = groupCall2.id;
                                                            tL_groupCallDiscarded2.access_hash = groupCall2.access_hash;
                                                            i1.p(tL_groupCallDiscarded2);
                                                            if (VoIPService.getSharedInstance() != null) {
                                                            }
                                                        } else {
                                                            i23 = i25;
                                                        }
                                                        i37 = i24 | TLObject.FLAG_13;
                                                        kq7Var.j3(0, jacVar.channel_id, true);
                                                    } else {
                                                        i23 = i25;
                                                        i26 = i24;
                                                        if (x9cVar instanceof tac) {
                                                            tac tacVar = (tac) x9cVar;
                                                            TLRPC.Chat O02 = kq7Var.O0(Long.valueOf(tacVar.chat_id));
                                                            if (O02 != null && ((O02 instanceof TLRPC.TL_chatForbidden) || O02.kicked)) {
                                                                wg2 i110 = kq7Var.i1(O02.id, false, null);
                                                                if (i110 != null) {
                                                                    fcc fccVar3 = new fcc();
                                                                    fccVar3.peer = kq7Var.C1(-O02.id);
                                                                    TLRPC.TL_groupCallDiscarded tL_groupCallDiscarded3 = new TLRPC.TL_groupCallDiscarded();
                                                                    fccVar3.call = tL_groupCallDiscarded3;
                                                                    TLRPC.GroupCall groupCall3 = i110.b;
                                                                    tL_groupCallDiscarded3.id = groupCall3.id;
                                                                    tL_groupCallDiscarded3.access_hash = groupCall3.access_hash;
                                                                    i110.p(tL_groupCallDiscarded3);
                                                                    if (VoIPService.getSharedInstance() != null) {
                                                                        VoIPService.getSharedInstance().onGroupCallUpdated(fccVar3.call);
                                                                    }
                                                                }
                                                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) kq7Var.W.f(-O02.id);
                                                                if (dialog3 != null) {
                                                                    i29 = 0;
                                                                    kq7Var.V(0, dialog3.id, false);
                                                                    i37 = i26 | TLObject.FLAG_13;
                                                                    kq7Var.j3(i29, tacVar.chat_id, true);
                                                                }
                                                            }
                                                            i29 = 0;
                                                            i37 = i26 | TLObject.FLAG_13;
                                                            kq7Var.j3(i29, tacVar.chat_id, true);
                                                        } else {
                                                            if (x9cVar instanceof uac) {
                                                                uac uacVar = (uac) x9cVar;
                                                                TLRPC.Peer peer4 = uacVar.peer;
                                                                long j14 = peer4.channel_id;
                                                                if (j14 == 0) {
                                                                    j14 = peer4.chat_id;
                                                                }
                                                                TLRPC.Chat O03 = kq7Var.O0(Long.valueOf(j14));
                                                                if (O03 != null) {
                                                                    O03.default_banned_rights = uacVar.default_banned_rights;
                                                                    an.h3(new vm7(kq7Var, O03, b3));
                                                                }
                                                            } else if (x9cVar instanceof bac) {
                                                                bac bacVar = (bac) x9cVar;
                                                                kq7Var.getMediaDataController().n2(vh7.F1(bacVar.peer), bacVar);
                                                            } else if (x9cVar instanceof gfc) {
                                                                kq7Var.getMediaDataController().d1(0, false, true);
                                                            } else if (x9cVar instanceof hfc) {
                                                                hfc hfcVar = (hfc) x9cVar;
                                                                kq7Var.getMediaDataController().T1(hfcVar.masks ? 1 : hfcVar.emojis ? 5 : 0, hfcVar.order);
                                                            } else {
                                                                boolean z13 = x9cVar instanceof qec;
                                                                if (z13) {
                                                                    kq7Var.getMediaDataController().Y0(true);
                                                                } else if (z13) {
                                                                    kq7Var.getMediaDataController().c1(true);
                                                                } else if (x9cVar instanceof uec) {
                                                                    kq7Var.L1(0L, true);
                                                                } else if (x9cVar instanceof yec) {
                                                                    c.F(kq7Var.currentAccount).c0((yec) x9cVar);
                                                                } else if (x9cVar instanceof ufc) {
                                                                    c.F(kq7Var.currentAccount).d0((ufc) x9cVar);
                                                                } else if (x9cVar instanceof vfc) {
                                                                    c.F(kq7Var.currentAccount).e0((vfc) x9cVar);
                                                                } else if (x9cVar instanceof xfc) {
                                                                    c.F(kq7Var.currentAccount).g.p(((xfc) x9cVar).session);
                                                                } else if (x9cVar instanceof bcc) {
                                                                    kq7Var.getMediaDataController().Z0(false, false, true, 2);
                                                                } else if (x9cVar instanceof cbc) {
                                                                    kq7Var.getContactsController().l();
                                                                } else if (x9cVar instanceof hdc) {
                                                                    kq7Var.getMediaDataController().b(((hdc) x9cVar).stickerset);
                                                                } else if (x9cVar instanceof tec) {
                                                                    kq7Var.e4.edit().putLong("lastGifLoadTime", 0L).commit();
                                                                } else if (x9cVar instanceof rec) {
                                                                    kq7Var.e4.edit().putLong("lastStickersLoadTime", 0L).commit();
                                                                } else if (x9cVar instanceof rbc) {
                                                                    rbc rbcVar = (rbc) x9cVar;
                                                                    TLRPC.Peer peer5 = rbcVar.peer;
                                                                    long j15 = peer5.user_id;
                                                                    if (j15 == 0) {
                                                                        long j16 = peer5.channel_id;
                                                                        j15 = j16 != 0 ? -j16 : -peer5.chat_id;
                                                                    }
                                                                    long j17 = j15;
                                                                    TLRPC.Peer peer6 = rbcVar.saved_peer_id;
                                                                    long n2 = peer6 != null ? dm3.n(peer6) : rbcVar.top_msg_id;
                                                                    kq7Var.getMediaDataController().D1(j17, n2, rbcVar.draft);
                                                                    kq7Var.getMediaDataController().W1(j17, n2, rbcVar.draft, null, true);
                                                                    i37 = i26;
                                                                    i27 = i20;
                                                                    z2 = true;
                                                                    arrayList13 = arrayList;
                                                                    arrayList14 = arrayList2;
                                                                    arrayList15 = arrayList11;
                                                                    i36 = i27;
                                                                    size = i17;
                                                                    i32 = i21;
                                                                    i33 = i22;
                                                                    i34 = i23;
                                                                    i35 = i19;
                                                                    arrayList16 = arrayList10;
                                                                    b = 0;
                                                                    i38 = i18 + 1;
                                                                } else if (x9cVar instanceof ifc) {
                                                                    kq7Var.S1().h0(((ifc) x9cVar).stealth_mode);
                                                                } else if (x9cVar instanceof hec) {
                                                                    kq7Var.getMediaDataController().g1(false, false);
                                                                } else if (x9cVar instanceof gec) {
                                                                    kq7Var.getMediaDataController().g1(true, false);
                                                                } else if (x9cVar instanceof ycc) {
                                                                    ycc yccVar = (ycc) x9cVar;
                                                                    kq7Var.getMediaDataController().k1(yccVar.stickerset, yccVar.emojis, yccVar.masks);
                                                                } else if (x9cVar instanceof vdc) {
                                                                    vdc vdcVar = (vdc) x9cVar;
                                                                    long j18 = -dm3.n(vdcVar.peer);
                                                                    ArrayList h = kq7Var.m4.h(j18);
                                                                    h.remove(Integer.valueOf(vdcVar.topic_id));
                                                                    if (vdcVar.pinned) {
                                                                        h.add(0, Integer.valueOf(vdcVar.topic_id));
                                                                    }
                                                                    kq7Var.m4.a(j18, h, true);
                                                                } else {
                                                                    boolean z14 = false;
                                                                    if (x9cVar instanceof wdc) {
                                                                        wdc wdcVar = (wdc) x9cVar;
                                                                        long n3 = dm3.n(wdcVar.peer);
                                                                        ArrayList<Integer> arrayList22 = wdcVar.order;
                                                                        u2e u2eVar = kq7Var.m4;
                                                                        long j19 = -n3;
                                                                        if (arrayList22 != null) {
                                                                            u2eVar.a(j19, arrayList22, true);
                                                                        } else {
                                                                            u2eVar.getClass();
                                                                            an.h3(new ot2((Object) u2eVar, j19, z14, (byte) 6));
                                                                        }
                                                                    } else if (x9cVar instanceof ubc) {
                                                                        ubc ubcVar = (ubc) x9cVar;
                                                                        kq7Var.m4.s(dm3.n(ubcVar.peer), ubcVar);
                                                                    } else if (x9cVar instanceof kcc) {
                                                                        kcc kccVar = (kcc) x9cVar;
                                                                        wg2 wg2Var = (wg2) kq7Var.i1.f(kccVar.call.id);
                                                                        if (wg2Var != null) {
                                                                            wg2Var.q(kccVar, false);
                                                                        }
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallParticipantsUpdate(kccVar);
                                                                        }
                                                                    } else if (x9cVar instanceof fcc) {
                                                                        fcc fccVar4 = (fcc) x9cVar;
                                                                        if (fccVar4.live_story) {
                                                                            kq7Var.getNotificationCenter().k(e38.y2, Long.valueOf(dm3.n(fccVar4.peer)), fccVar4.call);
                                                                        }
                                                                        wg2 wg2Var2 = (wg2) kq7Var.i1.f(fccVar4.call.id);
                                                                        if (wg2Var2 != null) {
                                                                            wg2Var2.p(fccVar4.call);
                                                                            TLRPC.Chat O04 = kq7Var.O0(Long.valueOf(wg2Var2.c));
                                                                            if (O04 != null) {
                                                                                O04.call_active = fccVar4.call instanceof TLRPC.TL_groupCall;
                                                                            }
                                                                        } else {
                                                                            TLRPC.Peer peer7 = fccVar4.peer;
                                                                            if (peer7 != null && (P02 = kq7Var.P0((j3 = -dm3.n(peer7)))) != null && ((inputGroupCall = P02.call) == null || inputGroupCall.id != fccVar4.call.id)) {
                                                                                kq7Var.j3(0, j3, true);
                                                                            }
                                                                        }
                                                                        if (VoIPService.getSharedInstance() != null) {
                                                                            VoIPService.getSharedInstance().onGroupCallUpdated(fccVar4.call);
                                                                        }
                                                                    } else if (x9cVar instanceof rdc) {
                                                                        TL_phone.PhoneCall phoneCall = ((rdc) x9cVar).phone_call;
                                                                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                                                                        if (a41.a) {
                                                                            mk4.b("Received call in update: " + phoneCall);
                                                                            g19.r(phoneCall.id, new StringBuilder("call id "));
                                                                        }
                                                                        VoIPDebugToSend voIPDebugToSend = kq7Var.k1;
                                                                        if (voIPDebugToSend != null && (phoneCall instanceof TL_phone.TL_phoneCallDiscarded)) {
                                                                            TL_phone.TL_phoneCallDiscarded tL_phoneCallDiscarded = (TL_phone.TL_phoneCallDiscarded) phoneCall;
                                                                            voIPDebugToSend.done(tL_phoneCallDiscarded.id, tL_phoneCallDiscarded.need_debug);
                                                                        }
                                                                        if (phoneCall instanceof TL_phone.phoneCallRequested) {
                                                                            if ((kq7Var.f3 / 1000) + phoneCall.date >= kq7Var.getConnectionsManager().getCurrentTime()) {
                                                                                if (j48.c(a.b).a()) {
                                                                                    z7 = false;
                                                                                } else if (!a.x && a.w) {
                                                                                    z7 = true;
                                                                                } else if (a41.a) {
                                                                                    mk4.b("Ignoring incoming call because notifications are disabled in system");
                                                                                }
                                                                                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                                                                                try {
                                                                                } catch (Throwable th) {
                                                                                    mk4.f(th);
                                                                                }
                                                                                if (Build.VERSION.SDK_INT < 31 ? telephonyManager.getCallState() != 0 : te.b(a.b, "android.permission.READ_PHONE_STATE") == 0 && telephonyManager.getCallStateForSubscription() != 0) {
                                                                                    z8 = false;
                                                                                    mk4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                    if (sharedInstance != null && VoIPService.callIShouldHavePutIntoIntent == null && z8) {
                                                                                        if (a41.a) {
                                                                                            g19.r(phoneCall.id, new StringBuilder("Starting service for call "));
                                                                                        }
                                                                                        VoIPService.callIShouldHavePutIntoIntent = phoneCall;
                                                                                        mk4.d("set VoIPService.callIShouldHavePutIntoIntent = " + phoneCall);
                                                                                        Intent intent = new Intent(a.b, (Class<?>) VoIPService.class);
                                                                                        intent.putExtra("is_outgoing", false);
                                                                                        intent.putExtra("user_id", phoneCall.participant_id == kq7Var.getUserConfig().e() ? phoneCall.admin_id : phoneCall.participant_id);
                                                                                        intent.putExtra("account", kq7Var.currentAccount);
                                                                                        intent.putExtra("notifications_disabled", z7);
                                                                                        try {
                                                                                            int i54 = Build.VERSION.SDK_INT;
                                                                                            if (i54 >= 33) {
                                                                                                intent.putExtra("accept", true);
                                                                                                VoIPPreNotificationService.show(a.b, intent, phoneCall);
                                                                                            } else if (z7 || i54 < 26) {
                                                                                                a.b.startService(intent);
                                                                                            } else {
                                                                                                a.b.startForegroundService(intent);
                                                                                            }
                                                                                            if (a.x || !a.w) {
                                                                                                kq7Var.f4 = true;
                                                                                            }
                                                                                        } catch (Throwable th2) {
                                                                                            mk4.f(th2);
                                                                                        }
                                                                                    } else if (sharedInstance != null || sharedInstance.getAccount() == kq7Var.currentAccount || sharedInstance.getUser() == null || sharedInstance.getUser().id != kq7Var.getUserConfig().e()) {
                                                                                        if (a41.a) {
                                                                                            mk4.b("Auto-declining call " + phoneCall.id + " because there's already active one");
                                                                                        }
                                                                                        vfd vfdVar = new vfd();
                                                                                        o4c o4cVar = new o4c();
                                                                                        vfdVar.peer = o4cVar;
                                                                                        o4cVar.access_hash = phoneCall.access_hash;
                                                                                        o4cVar.id = phoneCall.id;
                                                                                        vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonBusy();
                                                                                        mk4.d("discardCall " + vfdVar.reason);
                                                                                        kq7Var.getConnectionsManager().sendRequest(vfdVar, new ok7(kq7Var, b2));
                                                                                    }
                                                                                }
                                                                                z8 = true;
                                                                                mk4.d("updatePhoneCall: svc=" + sharedInstance + " callIShouldHavePutIntoIntent=" + VoIPService.callIShouldHavePutIntoIntent + " callStateIsIdle=" + z8);
                                                                                if (sharedInstance != null) {
                                                                                }
                                                                                if (sharedInstance != null) {
                                                                                }
                                                                                if (a41.a) {
                                                                                }
                                                                                vfd vfdVar2 = new vfd();
                                                                                o4c o4cVar2 = new o4c();
                                                                                vfdVar2.peer = o4cVar2;
                                                                                o4cVar2.access_hash = phoneCall.access_hash;
                                                                                o4cVar2.id = phoneCall.id;
                                                                                vfdVar2.reason = new TLRPC.TL_phoneCallDiscardReasonBusy();
                                                                                mk4.d("discardCall " + vfdVar2.reason);
                                                                                kq7Var.getConnectionsManager().sendRequest(vfdVar2, new ok7(kq7Var, b2));
                                                                            } else if (a41.a) {
                                                                                mk4.b("ignoring too old call");
                                                                            }
                                                                        } else if (sharedInstance == null || sharedInstance.getAccount() != kq7Var.currentAccount || phoneCall == null) {
                                                                            if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
                                                                                VoIPPreNotificationService.dismiss(a.b, false);
                                                                            }
                                                                            if (VoIPService.callIShouldHavePutIntoIntent != null) {
                                                                                if (a41.a) {
                                                                                    mk4.b("Updated the call while the service is starting");
                                                                                }
                                                                                if (phoneCall.id == VoIPService.callIShouldHavePutIntoIntent.id) {
                                                                                    if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
                                                                                        phoneCall = null;
                                                                                    }
                                                                                    VoIPService.callIShouldHavePutIntoIntent = phoneCall;
                                                                                    mk4.d("(2) set VoIPService.callIShouldHavePutIntoIntent = " + VoIPService.callIShouldHavePutIntoIntent);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            sharedInstance.onCallUpdated(phoneCall);
                                                                        }
                                                                    } else if (x9cVar instanceof qbc) {
                                                                        qbc qbcVar = (qbc) x9cVar;
                                                                        TLRPC.DialogPeer dialogPeer3 = qbcVar.peer;
                                                                        if (dialogPeer3 instanceof TLRPC.TL_dialogPeer) {
                                                                            TLRPC.Peer peer8 = ((TLRPC.TL_dialogPeer) dialogPeer3).peer;
                                                                            j2 = peer8.user_id;
                                                                            if (j2 == 0) {
                                                                                long j20 = peer8.chat_id;
                                                                                j2 = j20 != 0 ? -j20 : -peer8.channel_id;
                                                                            }
                                                                        } else {
                                                                            j2 = 0;
                                                                        }
                                                                        kq7Var.getMessagesStorage().L1(j2, qbcVar.unread);
                                                                        TLRPC.Dialog dialog4 = (TLRPC.Dialog) kq7Var.W.f(j2);
                                                                        if (dialog4 != null) {
                                                                            boolean z15 = dialog4.unread_mark;
                                                                            boolean z16 = qbcVar.unread;
                                                                            if (z15 != z16) {
                                                                                dialog4.unread_mark = z16;
                                                                                if (dialog4.unread_count == 0) {
                                                                                    kq7Var.s2(j2, 0L);
                                                                                }
                                                                                i37 = i26 | 256;
                                                                                i39 |= 64;
                                                                            }
                                                                        }
                                                                        i37 = i26;
                                                                    } else if (x9cVar instanceof tcc) {
                                                                        tcc tccVar = (tcc) x9cVar;
                                                                        kq7Var.getNotificationCenter().k(e38.h1, Long.valueOf(tccVar.poll_id), tccVar.poll, tccVar.results);
                                                                    } else if (x9cVar instanceof odc) {
                                                                        odc odcVar = (odc) x9cVar;
                                                                        TLRPC.Peer peer9 = odcVar.peer;
                                                                        kq7Var.M4(peer9 instanceof TLRPC.TL_peerUser ? peer9.user_id : -(peer9 instanceof TLRPC.TL_peerChat ? peer9.chat_id : peer9.channel_id), odcVar.settings);
                                                                    } else if (x9cVar instanceof ndc) {
                                                                        kq7Var.getNotificationCenter().k(e38.k1, x9cVar);
                                                                    } else if (x9cVar instanceof vcc) {
                                                                        vcc vccVar = (vcc) x9cVar;
                                                                        long F1 = vh7.F1(vccVar.peer);
                                                                        long A = sgb.t(kq7Var.currentAccount).A(vccVar.msg_id, F1);
                                                                        if (A != 0) {
                                                                            vh7.g(kq7Var.currentAccount, vccVar.reactions, (int) A, sgb.t(kq7Var.currentAccount).y(lgb.a(vccVar.msg_id, F1), vccVar.reactions), true);
                                                                        }
                                                                        kq7Var.getNotificationCenter().k(e38.q1, Long.valueOf(F1), Integer.valueOf(vccVar.msg_id), vccVar.reactions);
                                                                    } else if (x9cVar instanceof rcc) {
                                                                        rcc rccVar = (rcc) x9cVar;
                                                                        kq7Var.getNotificationCenter().k(e38.r1, Long.valueOf(dm3.n(rccVar.peer)), Integer.valueOf(rccVar.msg_id), rccVar.extended_media);
                                                                    } else if (x9cVar instanceof lfc) {
                                                                        ord.I1(null, null, ((lfc) x9cVar).theme, kq7Var.currentAccount, true);
                                                                    } else if (x9cVar instanceof mbc) {
                                                                        kq7Var.p3(true, null);
                                                                    } else if (x9cVar instanceof nbc) {
                                                                        kq7Var.p3(true, null);
                                                                    } else if (x9cVar instanceof obc) {
                                                                        kq7Var.p3(true, null);
                                                                    } else if (x9cVar instanceof pec) {
                                                                        kq7Var.getNotificationCenter().k(e38.E1, new Object[0]);
                                                                    } else if (x9cVar instanceof bgc) {
                                                                        kq7Var.getNotificationCenter().k(e38.B1, Long.valueOf(((bgc) x9cVar).query_id));
                                                                    } else if (x9cVar instanceof aac) {
                                                                        kq7Var.getMediaDataController().H0();
                                                                    } else if (x9cVar instanceof mcc) {
                                                                        mcc mccVar = (mcc) x9cVar;
                                                                        vs0.b(kq7Var.currentAccount).a(dm3.n(mccVar.peer), mccVar.query_id, mccVar.result);
                                                                    } else if (x9cVar instanceof cac) {
                                                                        cac cacVar = (cac) x9cVar;
                                                                        kq7Var.getNotificationCenter().k(e38.U2, Long.valueOf(cacVar.bot_id), cacVar.button);
                                                                    } else {
                                                                        if (x9cVar instanceof dac) {
                                                                            dac dacVar = (dac) x9cVar;
                                                                            TLRPC.UserFull c22 = kq7Var.c2(dacVar.bot_id);
                                                                            if (c22 != null) {
                                                                                c22.bot_profile_widget = dacVar.widget;
                                                                                kq7Var.getMessagesStorage().q2(c22, true);
                                                                                i27 = i20;
                                                                                kq7Var.getNotificationCenter().k(i27, Long.valueOf(dacVar.bot_id), c22);
                                                                            }
                                                                        } else {
                                                                            i27 = i20;
                                                                            if (x9cVar instanceof eac) {
                                                                                eac eacVar = (eac) x9cVar;
                                                                                TLRPC.UserFull c23 = kq7Var.c2(eacVar.bot_id);
                                                                                if (c23 != null && (tL_botProfileWidget = c23.bot_profile_widget) != null) {
                                                                                    tL_botProfileWidget.chat_data = eacVar.chat_data;
                                                                                    kq7Var.getMessagesStorage().q2(c23, true);
                                                                                }
                                                                                v7f.t(kq7Var.currentAccount, eacVar.chat_data, eacVar.bot_id);
                                                                            } else {
                                                                                if (x9cVar instanceof cec) {
                                                                                    cec cecVar = (cec) x9cVar;
                                                                                    i28 = i22;
                                                                                    kq7Var.getNotificationCenter().k(i28, Long.valueOf(-cecVar.channel_id), Integer.valueOf(cecVar.top_msg_id), Integer.valueOf(cecVar.read_max_id), 0);
                                                                                    if (cecVar.broadcast_id != 0) {
                                                                                        kq7Var.getMessagesStorage().k2(cecVar.read_max_id, 0, cecVar.broadcast_id, cecVar.broadcast_post);
                                                                                        kq7Var.getNotificationCenter().k(e38.A, Long.valueOf(cecVar.broadcast_id), Integer.valueOf(cecVar.broadcast_post), Integer.valueOf(cecVar.read_max_id));
                                                                                    }
                                                                                } else {
                                                                                    i28 = i22;
                                                                                    if (x9cVar instanceof dec) {
                                                                                        dec decVar = (dec) x9cVar;
                                                                                        kq7Var.getNotificationCenter().k(i28, Long.valueOf(-decVar.channel_id), Integer.valueOf(decVar.top_msg_id), 0, Integer.valueOf(decVar.read_max_id));
                                                                                    } else if (x9cVar instanceof mec) {
                                                                                        mec mecVar = (mec) x9cVar;
                                                                                        kq7Var.getNotificationCenter().k(i21, Long.valueOf(-mecVar.channel_id), Long.valueOf(dm3.n(mecVar.saved_peer_id)), Integer.valueOf(mecVar.read_max_id), 0);
                                                                                        kq7Var.getMessagesStorage().k2(mecVar.read_max_id, 0, mecVar.channel_id, dm3.n(mecVar.saved_peer_id));
                                                                                    } else if (x9cVar instanceof nec) {
                                                                                        nec necVar = (nec) x9cVar;
                                                                                        kq7Var.getNotificationCenter().k(i21, Long.valueOf(-necVar.channel_id), Long.valueOf(dm3.n(necVar.saved_peer_id)), 0, Integer.valueOf(necVar.read_max_id));
                                                                                        i22 = i28;
                                                                                        i21 = i21;
                                                                                    } else if (x9cVar instanceof mdc) {
                                                                                        mdc mdcVar = (mdc) x9cVar;
                                                                                        long F12 = vh7.F1(mdcVar.peer);
                                                                                        if (F12 > 0) {
                                                                                            TLRPC.UserFull c24 = kq7Var.c2(F12);
                                                                                            if (c24 != null) {
                                                                                                int i55 = mdcVar.ttl_period;
                                                                                                c24.ttl_period = i55;
                                                                                                int i56 = c24.flags;
                                                                                                if (i55 == 0) {
                                                                                                    c24.flags = i56 & (-16385);
                                                                                                } else {
                                                                                                    c24.flags = i56 | TLObject.FLAG_14;
                                                                                                }
                                                                                            }
                                                                                            userFull = c24;
                                                                                            i21 = i21;
                                                                                            P0 = null;
                                                                                        } else {
                                                                                            i21 = i21;
                                                                                            P0 = kq7Var.P0(-F12);
                                                                                            if (P0 != null) {
                                                                                                int i57 = mdcVar.ttl_period;
                                                                                                P0.ttl_period = i57;
                                                                                                boolean z17 = P0 instanceof TLRPC.TL_channelFull;
                                                                                                int i58 = P0.flags;
                                                                                                if (z17) {
                                                                                                    if (i57 == 0) {
                                                                                                        P0.flags = i58 & (-16777217);
                                                                                                    } else {
                                                                                                        P0.flags = i58 | 16777216;
                                                                                                    }
                                                                                                } else if (i57 == 0) {
                                                                                                    P0.flags = i58 & (-16385);
                                                                                                } else {
                                                                                                    P0.flags = i58 | TLObject.FLAG_14;
                                                                                                }
                                                                                            }
                                                                                            userFull = null;
                                                                                        }
                                                                                        if (P0 != null) {
                                                                                            e38 notificationCenter2 = kq7Var.getNotificationCenter();
                                                                                            int i59 = e38.V;
                                                                                            Boolean bool3 = Boolean.FALSE;
                                                                                            notificationCenter2.k(i59, P0, 0, bool3, bool3);
                                                                                            kq7Var.getMessagesStorage().T1(P0, false);
                                                                                        } else if (userFull != null) {
                                                                                            kq7Var.getNotificationCenter().k(i27, Long.valueOf(F12), userFull);
                                                                                            kq7Var.getMessagesStorage().q2(userFull, false);
                                                                                        }
                                                                                        at7 messagesStorage3 = kq7Var.getMessagesStorage();
                                                                                        messagesStorage3.a.b(new cr7(messagesStorage3, mdcVar.ttl_period, F12, (byte) 1));
                                                                                        TLRPC.Dialog dialog5 = (TLRPC.Dialog) kq7Var.W.f(F12);
                                                                                        if (dialog5 != null) {
                                                                                            dialog5.ttl_period = mdcVar.ttl_period;
                                                                                            kq7Var.getNotificationCenter().k(2, 0);
                                                                                        }
                                                                                    } else {
                                                                                        i21 = i21;
                                                                                        if (x9cVar instanceof qdc) {
                                                                                            kq7Var.getMemberRequestsController().b((qdc) x9cVar);
                                                                                        } else if (x9cVar instanceof vec) {
                                                                                            kq7Var.getMediaDataController().D0.g(true);
                                                                                        } else if (x9cVar instanceof mfc) {
                                                                                            mfc mfcVar = (mfc) x9cVar;
                                                                                            if (a41.a) {
                                                                                                StringBuilder sb = new StringBuilder("Transcription update received, pending=");
                                                                                                sb.append(mfcVar.pending);
                                                                                                sb.append(" id=");
                                                                                                sb.append(mfcVar.transcription_id);
                                                                                                sb.append(" text=");
                                                                                                de9.r(mfcVar.text, sb);
                                                                                            }
                                                                                            if ((!mfcVar.pending || !TextUtils.isEmpty(mfcVar.text)) && (mfcVar.pending || !v6e.h(null, mfcVar.transcription_id, mfcVar.text))) {
                                                                                                kq7Var.getMessagesStorage().h2(mfcVar.msg_id, dm3.n(mfcVar.peer), mfcVar.transcription_id, mfcVar.text, !mfcVar.pending);
                                                                                                kq7Var.getNotificationCenter().k(e38.C1, null, Long.valueOf(mfcVar.transcription_id), mfcVar.text, null, Boolean.valueOf(!mfcVar.pending));
                                                                                            }
                                                                                        } else if (x9cVar instanceof xec) {
                                                                                            xec xecVar = (xec) x9cVar;
                                                                                            kq7Var.S1().t0(dm3.n(xecVar.peer), xecVar.story_id, xecVar.reaction);
                                                                                        } else if (x9cVar instanceof rac) {
                                                                                            rac racVar = (rac) x9cVar;
                                                                                            TLRPC.ChatFull P03 = kq7Var.P0(racVar.channel_id);
                                                                                            if (P03 != null) {
                                                                                                boolean z18 = P03.view_forum_as_messages;
                                                                                                boolean z19 = racVar.enabled;
                                                                                                if (z18 != z19) {
                                                                                                    P03.view_forum_as_messages = z19;
                                                                                                    int i60 = P03.flags2;
                                                                                                    if (z19) {
                                                                                                        P03.flags2 = i60 | 64;
                                                                                                    } else {
                                                                                                        P03.flags2 = i60 & (-65);
                                                                                                    }
                                                                                                    kq7Var.getMessagesStorage().T1(P03, false);
                                                                                                }
                                                                                            } else {
                                                                                                kq7Var.getMessagesController().j3(0, racVar.channel_id, true);
                                                                                            }
                                                                                            TLRPC.Dialog U0 = kq7Var.U0(-racVar.channel_id);
                                                                                            if (U0 != null) {
                                                                                                boolean z20 = U0.view_forum_as_messages;
                                                                                                boolean z21 = racVar.enabled;
                                                                                                if (z20 != z21) {
                                                                                                    U0.view_forum_as_messages = z21;
                                                                                                    at7 messagesStorage4 = kq7Var.getMessagesStorage();
                                                                                                    messagesStorage4.a.b(new wr7(messagesStorage4, -racVar.channel_id, racVar.enabled, (byte) 1));
                                                                                                }
                                                                                            } else {
                                                                                                at7 messagesStorage5 = kq7Var.getMessagesStorage();
                                                                                                messagesStorage5.a.b(new wr7(messagesStorage5, -racVar.channel_id, racVar.enabled, (byte) 1));
                                                                                            }
                                                                                        } else if ((x9cVar instanceof ydc) || (x9cVar instanceof sec)) {
                                                                                            i22 = i28;
                                                                                            kq7Var.J1().h(x9cVar);
                                                                                        } else if (!pi9.f(kq7Var.currentAccount).j(x9cVar, null, 0)) {
                                                                                            if (x9cVar instanceof kdc) {
                                                                                                SharedPreferences.Editor edit = kq7Var.d4.edit();
                                                                                                long currentTimeMillis = System.currentTimeMillis();
                                                                                                kq7Var.T3 = currentTimeMillis;
                                                                                                SharedPreferences.Editor putLong = edit.putLong("paidReactionsAnonymousTime", currentTimeMillis);
                                                                                                long dialogId = ((kdc) x9cVar).privacy.getDialogId();
                                                                                                kq7Var.U3 = Long.valueOf(dialogId);
                                                                                                putLong.putLong("paidReactionsDialogId", dialogId).apply();
                                                                                                kq7Var.l5 = false;
                                                                                            } else if (x9cVar instanceof iec) {
                                                                                                kq7Var.getNotificationCenter().k(e38.S, x9cVar);
                                                                                            } else if (x9cVar instanceof dcc) {
                                                                                                p18.a(kq7Var.currentAccount, ((dcc) x9cVar).settings);
                                                                                            } else if (x9cVar instanceof gcc) {
                                                                                                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                                                                                if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                                                                                                    conferenceCall.applyUpdate(null, (gcc) x9cVar, true, null);
                                                                                                }
                                                                                            } else if (x9cVar instanceof yac) {
                                                                                                yac yacVar = (yac) x9cVar;
                                                                                                i22 = i28;
                                                                                                kq7Var.K5(yacVar.chat_id, yacVar.user_id, yacVar.rank);
                                                                                            } else {
                                                                                                i22 = i28;
                                                                                                if (x9cVar instanceof y9c) {
                                                                                                    kq7Var.E0().a(((y9c) x9cVar).settings);
                                                                                                } else if (x9cVar instanceof z9c) {
                                                                                                    vd vdVar = kq7Var.p4;
                                                                                                    if (vdVar != null) {
                                                                                                        vdVar.a();
                                                                                                    }
                                                                                                } else if (x9cVar instanceof zfc) {
                                                                                                    kq7Var.s((zfc) x9cVar);
                                                                                                } else if (x9cVar instanceof yfc) {
                                                                                                    kq7Var.r((yfc) x9cVar);
                                                                                                } else {
                                                                                                    a aVar = a.a;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i22 = i28;
                                                                            }
                                                                        }
                                                                        i37 = i26;
                                                                        arrayList13 = arrayList;
                                                                        arrayList14 = arrayList2;
                                                                        arrayList15 = arrayList11;
                                                                        i36 = i27;
                                                                        size = i17;
                                                                        i32 = i21;
                                                                        i33 = i22;
                                                                        i34 = i23;
                                                                        i35 = i19;
                                                                        arrayList16 = arrayList10;
                                                                        b = 0;
                                                                        i38 = i18 + 1;
                                                                    }
                                                                }
                                                            }
                                                            i27 = i20;
                                                            i37 = i26;
                                                            arrayList13 = arrayList;
                                                            arrayList14 = arrayList2;
                                                            arrayList15 = arrayList11;
                                                            i36 = i27;
                                                            size = i17;
                                                            i32 = i21;
                                                            i33 = i22;
                                                            i34 = i23;
                                                            i35 = i19;
                                                            arrayList16 = arrayList10;
                                                            b = 0;
                                                            i38 = i18 + 1;
                                                        }
                                                    }
                                                    i27 = i20;
                                                    arrayList13 = arrayList;
                                                    arrayList14 = arrayList2;
                                                    arrayList15 = arrayList11;
                                                    i36 = i27;
                                                    size = i17;
                                                    i32 = i21;
                                                    i33 = i22;
                                                    i34 = i23;
                                                    i35 = i19;
                                                    arrayList16 = arrayList10;
                                                    b = 0;
                                                    i38 = i18 + 1;
                                                }
                                            }
                                            i23 = i25;
                                            i26 = i24;
                                            i27 = i20;
                                            i37 = i26;
                                            arrayList13 = arrayList;
                                            arrayList14 = arrayList2;
                                            arrayList15 = arrayList11;
                                            i36 = i27;
                                            size = i17;
                                            i32 = i21;
                                            i33 = i22;
                                            i34 = i23;
                                            i35 = i19;
                                            arrayList16 = arrayList10;
                                            b = 0;
                                            i38 = i18 + 1;
                                        }
                                    }
                                    i26 = i24;
                                }
                                i27 = i20;
                                arrayList11 = arrayList9;
                                i37 = i26;
                                arrayList13 = arrayList;
                                arrayList14 = arrayList2;
                                arrayList15 = arrayList11;
                                i36 = i27;
                                size = i17;
                                i32 = i21;
                                i33 = i22;
                                i34 = i23;
                                i35 = i19;
                                arrayList16 = arrayList10;
                                b = 0;
                                i38 = i18 + 1;
                            }
                        }
                        i17 = i16;
                        arrayList11 = arrayList15;
                        arrayList10 = arrayList16;
                        i18 = i38;
                        i26 = i37;
                        i19 = i35;
                        i27 = i36;
                        i21 = i40;
                        i22 = i14;
                        i23 = i15;
                        i37 = i26;
                        arrayList13 = arrayList;
                        arrayList14 = arrayList2;
                        arrayList15 = arrayList11;
                        i36 = i27;
                        size = i17;
                        i32 = i21;
                        i33 = i22;
                        i34 = i23;
                        i35 = i19;
                        arrayList16 = arrayList10;
                        b = 0;
                        i38 = i18 + 1;
                    }
                }
                arrayList10 = arrayList16;
                i17 = size;
                i18 = i38;
                i26 = i37;
                i19 = i35;
                i27 = i36;
                i21 = i40;
                i22 = i14;
                i23 = i15;
                arrayList11 = arrayList15;
                i37 = i26;
                arrayList13 = arrayList;
                arrayList14 = arrayList2;
                arrayList15 = arrayList11;
                i36 = i27;
                size = i17;
                i32 = i21;
                i33 = i22;
                i34 = i23;
                i35 = i19;
                arrayList16 = arrayList10;
                b = 0;
                i38 = i18 + 1;
            }
            ArrayList arrayList23 = arrayList15;
            ArrayList arrayList24 = arrayList16;
            i6 = i37;
            i3 = i35;
            i4 = i36;
            i5 = 9;
            if (editor2 != null) {
                editor2.commit();
                z6 = false;
                kq7Var.getNotificationCenter().k(e38.h0, new Object[0]);
            } else {
                z6 = false;
            }
            kq7Var.getMessagesStorage().r2(arrayList24, true);
            kq7Var.getMessagesStorage().r2(arrayList23, z6);
            i7 = i39;
        } else {
            i3 = i35;
            i4 = i36;
            i5 = 9;
            i6 = i;
            i7 = 0;
            z2 = false;
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i61 = 0;
            while (i61 < size5) {
                Object obj = arrayList3.get(i61);
                i61++;
                TLRPC.Message message2 = (TLRPC.Message) obj;
                long F13 = vh7.F1(message2.peer_id);
                long F14 = vh7.F1(message2.from_id);
                TLRPC.UserFull c25 = kq7Var.c2(F13);
                if (c25 != null) {
                    TLRPC.MessageAction messageAction = message2.action;
                    if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                        if (((TLRPC.TL_messageActionNoForwardsToggle) messageAction).new_value) {
                            c2 = 1;
                            if (F14 == F13) {
                                c25.noforwards_peer_enabled = true;
                            } else {
                                c25.noforwards_my_enabled = true;
                            }
                        } else {
                            c25.noforwards_peer_enabled = false;
                            c25.noforwards_my_enabled = false;
                            c2 = 1;
                        }
                        e38 notificationCenter3 = kq7Var.getNotificationCenter();
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = Long.valueOf(F13);
                        objArr3[c2] = c25;
                        notificationCenter3.k(i4, objArr3);
                        kq7Var.getMessagesStorage().q2(c25, false);
                    }
                }
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            for (int i62 = 0; i62 < size6; i62++) {
                kq7Var.getMediaDataController().w0(((Long) arrayList4.get(i62)).longValue());
            }
        }
        if (fv6Var != null) {
            int m = fv6Var.m();
            for (int i63 = 0; i63 < m; i63++) {
                wg2 wg2Var3 = (wg2) kq7Var.j1.f(fv6Var.j(i63));
                if (wg2Var3 != null) {
                    kq7Var.getAccountInstance();
                    wg2Var3.r(i2, (ArrayList) fv6Var.n(i63));
                }
            }
        }
        if (longSparseIntArray != null) {
            int size7 = longSparseIntArray.size();
            for (int i64 = 0; i64 < size7; i64++) {
                npa A2 = kq7Var.getSendMessagesHelper().A(longSparseIntArray.keyAt(i64));
                if (A2 != null) {
                    A2.b(longSparseIntArray.valueAt(i64));
                }
            }
        }
        if (fv6Var2 != null) {
            int i65 = 1;
            kq7Var.getNotificationCenter().k(e38.y0, fv6Var2);
            int i66 = 0;
            while (i66 < 3) {
                if (i66 == i65) {
                    fv6Var12 = kq7Var.E1;
                    i12 = 1;
                } else if (i66 == 2) {
                    fv6Var12 = kq7Var.G1;
                    i12 = 3;
                } else {
                    fv6Var12 = kq7Var.C1;
                    i12 = 0;
                }
                int m2 = fv6Var2.m();
                int i67 = 0;
                while (i67 < m2) {
                    long j21 = fv6Var2.j(i67);
                    ArrayList arrayList25 = (ArrayList) fv6Var12.f(j21);
                    fv6Var12.l(j21);
                    if (arrayList25 != null) {
                        TLRPC.WebPage webPage = (TLRPC.WebPage) fv6Var2.n(i67);
                        ArrayList arrayList26 = new ArrayList();
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            int size8 = arrayList25.size();
                            j = 0;
                            for (int i68 = 0; i68 < size8; i68++) {
                                ((vh7) arrayList25.get(i68)).k.media.webpage = webPage;
                                if (i68 == 0) {
                                    j = ((vh7) arrayList25.get(i68)).D0();
                                    nz5.S(((vh7) arrayList25.get(i68)).k);
                                }
                                arrayList26.add(((vh7) arrayList25.get(i68)).k);
                            }
                        } else {
                            fv6Var12.k(webPage.id, arrayList25);
                            j = 0;
                        }
                        if (!arrayList26.isEmpty()) {
                            kq7Var.getMessagesStorage().n1(kq7Var.getDownloadController().l(), i12, 0L, arrayList26, true);
                            e38 notificationCenter4 = kq7Var.getNotificationCenter();
                            Object[] objArr4 = {Long.valueOf(j), arrayList25};
                            i13 = i3;
                            notificationCenter4.k(i13, objArr4);
                            i67++;
                            i3 = i13;
                        }
                    }
                    i13 = i3;
                    i67++;
                    i3 = i13;
                }
                i66++;
                i65 = 1;
            }
        }
        int i69 = i3;
        if (i7 != 0) {
            int i70 = 0;
            while (true) {
                qp7[] qp7VarArr = kq7Var.Q;
                if (i70 >= qp7VarArr.length) {
                    break;
                }
                qp7 qp7Var = qp7VarArr[i70];
                if (qp7Var != null && (qp7Var.g & i7) != 0) {
                    z2 = true;
                    break;
                }
                i70++;
            }
            if (!z2 && (i7 & 64) != 0 && kq7Var.m0()) {
                z2 = true;
            }
        }
        if (fv6Var3 != null) {
            int m3 = fv6Var3.m();
            boolean z22 = false;
            for (int i71 = 0; i71 < m3; i71++) {
                if (kq7Var.G5(0, fv6Var3.j(i71), (ArrayList) fv6Var3.n(i71))) {
                    z22 = true;
                }
            }
            if (kq7Var.p(arrayList5) || (!z22 && z2)) {
                kq7Var.o5(null);
            }
        } else {
            boolean p = kq7Var.p(arrayList5);
            if (!z2 && !p) {
                fv6Var10 = fv6Var4;
                z3 = false;
                if (fv6Var10 != null) {
                    int m4 = fv6Var10.m();
                    for (int i72 = 0; i72 < m4; i72++) {
                        kq7Var.G5(1, fv6Var10.j(i72), (ArrayList) fv6Var10.n(i72));
                    }
                }
                fv6Var11 = fv6Var5;
                if (fv6Var11 != null) {
                    int m5 = fv6Var11.m();
                    boolean z23 = z3;
                    int i73 = 0;
                    while (i73 < m5) {
                        long j22 = fv6Var11.j(i73);
                        ArrayList arrayList27 = (ArrayList) fv6Var11.n(i73);
                        int size9 = arrayList27.size();
                        SparseBooleanArray sparseBooleanArray = null;
                        int i74 = 0;
                        while (i74 < size9) {
                            vh7 vh7Var3 = (vh7) arrayList27.get(i74);
                            if (j22 > 0) {
                                if (sparseBooleanArray == null) {
                                    sparseBooleanArray = new SparseBooleanArray();
                                }
                                int i111 = vh7Var3.i1();
                                TLRPC.Message message3 = vh7Var3.k;
                                if (message3 == null) {
                                    i11 = m5;
                                } else {
                                    TLRPC.TL_messageReactions tL_messageReactions = message3.reactions;
                                    i11 = m5;
                                    if (tL_messageReactions != null) {
                                        for (int i75 = 0; i75 < tL_messageReactions.recent_reactions.size(); i75++) {
                                            if (tL_messageReactions.recent_reactions.get(i75).unread) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                sparseBooleanArray.put(i111, z4);
                                TLRPC.Message message4 = vh7Var3.k;
                                if ((message4 instanceof TLRPC.TL_messageService) && (message4.action instanceof TLRPC.TL_messageActionConferenceCall) && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().processMessageUpdate(vh7Var3);
                                }
                            } else {
                                i11 = m5;
                            }
                            i74++;
                            m5 = i11;
                        }
                        int i76 = m5;
                        if (j22 > 0) {
                            N(j22, 0L, sparseBooleanArray, true);
                            kq7Var = this;
                        } else {
                            kq7Var = this;
                        }
                        ArrayList arrayList28 = (ArrayList) kq7Var.X.f(j22);
                        if (arrayList28 != null) {
                            for (int i77 = 0; i77 < arrayList28.size(); i77++) {
                                vh7 vh7Var4 = (vh7) arrayList28.get(i77);
                                int size10 = arrayList27.size();
                                for (int i78 = 0; i78 < size10; i78++) {
                                    vh7 vh7Var5 = (vh7) arrayList27.get(i78);
                                    if (vh7Var4.i1() == vh7Var5.i1()) {
                                        arrayList28.set(i77, vh7Var5);
                                        TLRPC.Peer peer10 = vh7Var5.k.peer_id;
                                        if (peer10 != null && peer10.channel_id == 0) {
                                            kq7Var.a0.put(vh7Var5.i1(), vh7Var5);
                                        }
                                    } else if (vh7Var4.D0() == vh7Var5.D0() && (vh7Var4.k.action instanceof TLRPC.TL_messageActionPinMessage) && (vh7Var = vh7Var4.C) != null && vh7Var.i1() == vh7Var5.i1()) {
                                        vh7Var4.C = vh7Var5;
                                        vh7Var4.r0(null, null);
                                    }
                                    z23 = true;
                                    break;
                                }
                            }
                        }
                        kq7Var.getMediaDataController().a1(arrayList27, j22, 0, 0L, null, 0, null);
                        kq7Var.getNotificationCenter().k(i69, Long.valueOf(j22), arrayList27, Boolean.FALSE);
                        i73++;
                        m5 = i76;
                        fv6Var11 = fv6Var5;
                    }
                    z3 = z23;
                }
                if (jb4Var != null) {
                    int m6 = jb4Var.a.c.m();
                    for (int i79 = 0; i79 < m6; i79++) {
                        kq7Var.getNotificationCenter().k(1, Long.valueOf(jb4Var.a.c.j(i79)), jb4Var.a.c.n(i79), Boolean.FALSE, Integer.valueOf(i5));
                    }
                    int m7 = jb4Var.b.c.m();
                    for (int i80 = 0; i80 < m7; i80++) {
                        kq7Var.getNotificationCenter().k(i69, Long.valueOf(jb4Var.b.c.j(i80)), jb4Var.b.c.n(i80), Boolean.FALSE);
                    }
                }
                if (fv6Var6 != null) {
                    int m8 = fv6Var6.m();
                    for (int i81 = 0; i81 < m8; i81++) {
                        long j23 = fv6Var6.j(i81);
                        ArrayList arrayList29 = (ArrayList) fv6Var6.n(i81);
                        if (arrayList29 != null) {
                            ArrayList arrayList30 = new ArrayList(arrayList29.size());
                            int size11 = arrayList29.size();
                            int i82 = 0;
                            while (i82 < size11) {
                                Object obj2 = arrayList29.get(i82);
                                i82++;
                                arrayList30.add(Integer.valueOf((((Integer) obj2).intValue() & (-1879048193)) | 1610612736));
                            }
                            kq7Var.getNotificationCenter().k(e38.v, arrayList30, Long.valueOf(-j23), Boolean.FALSE);
                        }
                    }
                }
                if (z3) {
                    i8 = 0;
                } else {
                    i8 = 0;
                    kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
                }
                if (z) {
                    i6 |= 64;
                }
                if (arrayList6 != null) {
                    i6 |= e38.M1;
                }
                if (arrayList7 != null) {
                    int size12 = arrayList7.size();
                    for (int i83 = i8; i83 < size12; i83++) {
                        kq7Var.getMessagesStorage().U1((TLRPC.ChatParticipants) arrayList7.get(i83));
                    }
                }
                if (fv6Var7 != null && fv6Var8 == null && fv6Var9 == null) {
                    i10 = 2;
                    i9 = 1;
                    c = 0;
                } else {
                    c = 0;
                    i9 = 1;
                    i10 = 2;
                    kq7Var.getNotificationCenter().k(e38.Q0, fv6Var7, fv6Var8, fv6Var9, Boolean.TRUE);
                }
                if (i6 != 0) {
                    e38 notificationCenter5 = kq7Var.getNotificationCenter();
                    Object[] objArr5 = new Object[i9];
                    objArr5[c] = Integer.valueOf(i6);
                    notificationCenter5.k(i10, objArr5);
                }
                if (arrayList8 == null) {
                    nz5.z().M(arrayList8);
                    return;
                }
                return;
            }
            kq7Var.o5(null);
        }
        fv6Var10 = fv6Var4;
        z3 = true;
        if (fv6Var10 != null) {
        }
        fv6Var11 = fv6Var5;
        if (fv6Var11 != null) {
        }
        if (jb4Var != null) {
        }
        if (fv6Var6 != null) {
        }
        if (z3) {
        }
        if (z) {
        }
        if (arrayList6 != null) {
        }
        if (arrayList7 != null) {
        }
        if (fv6Var7 != null) {
        }
        c = 0;
        i9 = 1;
        i10 = 2;
        kq7Var.getNotificationCenter().k(e38.Q0, fv6Var7, fv6Var8, fv6Var9, Boolean.TRUE);
        if (i6 != 0) {
        }
        if (arrayList8 == null) {
        }
    }

    public final void c4(int i, int i2, long j) {
        if (a41.a) {
            g19.r(j, sw2.p("processNewChannelDifferenceParams pts = ", i, " pts_count = ", i2, " channeldId = "));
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
            if (a41.a) {
                mk4.b("APPLY CHANNEL PTS");
            }
            longSparseIntArray.put(j, i);
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cr7(messagesStorage, i, j, (byte) 5));
            return;
        }
        if (i3 != i) {
            LongSparseLongArray longSparseLongArray = this.T0;
            long j2 = longSparseLongArray.get(j);
            if (!((Boolean) this.V0.g(j, Boolean.FALSE)).booleanValue() && j2 != 0 && Math.abs(System.currentTimeMillis() - j2) > 1500) {
                K0(j);
                return;
            }
            if (a41.a) {
                mk4.b("ADD CHANNEL UPDATE TO QUEUE pts = " + i + " pts_count = " + i2);
            }
            if (j2 == 0) {
                longSparseLongArray.put(j, System.currentTimeMillis());
            }
            iq7 iq7Var = new iq7();
            iq7Var.pts = i;
            iq7Var.pts_count = i2;
            iq7Var.chat_id = j;
            fv6 fv6Var = this.S0;
            ArrayList arrayList = (ArrayList) fv6Var.f(j);
            if (arrayList == null) {
                arrayList = qz6.r(fv6Var, j);
            }
            arrayList.add(iq7Var);
        }
    }

    public final void c5(int i, long j) {
        TLRPC.UserFull userFull;
        nbd nbdVar = new nbd();
        nbdVar.peer = n1(j);
        nbdVar.period = i;
        getConnectionsManager().sendRequest(nbdVar, new ok7(this, (byte) 4));
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j);
        if (dialog != null) {
            dialog.ttl_period = i;
        }
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new cr7(messagesStorage, i, j, (byte) 1));
        TLRPC.ChatFull chatFull = null;
        if (j > 0) {
            userFull = c2(j);
            if (userFull != null) {
                userFull.ttl_period = i;
                userFull.flags |= TLObject.FLAG_14;
            }
        } else {
            TLRPC.ChatFull P0 = P0(-j);
            if (P0 != null) {
                P0.ttl_period = i;
                boolean z = P0 instanceof TLRPC.TL_channelFull;
                int i2 = P0.flags;
                if (z) {
                    P0.flags = i2 | 16777216;
                } else {
                    P0.flags = i2 | TLObject.FLAG_14;
                }
            }
            chatFull = P0;
            userFull = null;
        }
        if (chatFull != null) {
            e38 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(e38.V, chatFull, 0, bool, bool);
        } else if (userFull != null) {
            getNotificationCenter().k(e38.G0, Long.valueOf(j), userFull);
        }
    }

    public final void d(int i, TLRPC.Dialog dialog) {
        if (H2(dialog.id)) {
            return;
        }
        int i2 = dialog instanceof TLRPC.TL_dialogFolder ? 0 : dialog.folder_id;
        SparseArray sparseArray = this.w;
        ArrayList arrayList = (ArrayList) sparseArray.get(i2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            sparseArray.put(i2, arrayList);
        }
        if (i == -1) {
            arrayList.add(dialog);
            return;
        }
        if (i != -2) {
            arrayList.add(i, dialog);
        } else if (arrayList.isEmpty() || !(arrayList.get(0) instanceof TLRPC.TL_dialogFolder)) {
            arrayList.add(0, dialog);
        } else {
            arrayList.add(1, dialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(final long j, TLRPC.InputPeer inputPeer, boolean z, final ci1 ci1Var) {
        b4d b4dVar;
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean z2 = (inputPeer instanceof TLRPC.TL_inputPeerUser) && zfe.D(getMessagesController().b2(Long.valueOf(inputPeer.user_id)));
        final boolean T = yg2.T(O0);
        if (!T) {
            b4d b4dVar2 = new b4d();
            b4dVar2.chat_id = j;
            b4dVar2.user_id = t1(inputPeer);
            b4dVar2.revoke_history = true;
            b4dVar = b4dVar2;
        } else if (z2) {
            boolean z3 = O0.creator;
            azc azcVar = new azc();
            azcVar.channel = k1(O0);
            b4dVar = azcVar;
        } else {
            hyc hycVar = new hyc();
            hycVar.channel = k1(O0);
            hycVar.participant = inputPeer;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
            hycVar.banned_rights = tL_chatBannedRights;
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
            b4dVar = hycVar;
        }
        if (z2) {
            V(0, -j, z);
        }
        getConnectionsManager().sendRequest(b4dVar, new RequestDelegate() { // from class: yo7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                if (tL_error == null) {
                    kq7 kq7Var = kq7.this;
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    if (T && !z2) {
                        an.i3(new bl7(kq7Var, j, (byte) 22), 1000L);
                    }
                    ci1 ci1Var2 = ci1Var;
                    if (ci1Var2 != null) {
                        an.h3(ci1Var2);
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
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.a.b(new sn7((Object) messagesStorage, i, (Object) arrayList, (Object) countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (arrayList.size() != 2) {
            return encryptedChat;
        }
        TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList.get(0);
        TLRPC.User user = (TLRPC.User) arrayList.get(1);
        m4(encryptedChat2, false);
        p4(user, true, false);
        return encryptedChat2;
    }

    public final int d3(final long j, final long j2, final boolean z, boolean z2, final jhe jheVar) {
        t0d t0dVar = new t0d();
        t0dVar.community = j1(j2);
        t0dVar.peer = n1(j);
        t0dVar.deleted = z;
        t0dVar.visible = !z2;
        t0dVar.hidden = z2;
        return getConnectionsManager().sendRequestTyped(t0dVar, new oc((byte) 0), new jhe() { // from class: to7
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                TLRPC.Chat O0;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                kq7 kq7Var = kq7.this;
                long j3 = j;
                jhe jheVar2 = jheVar;
                if (tL_error != null && TextUtils.equals("CHANNEL_ALREADY_LINKED", tL_error.text) && (O0 = kq7Var.O0(Long.valueOf(-j3))) != null) {
                    kq7Var.d3(j3, O0.linked_community_id, true, false, jheVar2);
                    return;
                }
                boolean z3 = bool instanceof TLRPC.TL_boolTrue;
                long j4 = j2;
                if (z3) {
                    boolean z4 = z;
                    if (j3 > 0) {
                        TLRPC.User b2 = kq7Var.b2(Long.valueOf(j3));
                        if (b2 != null) {
                            b2.linked_community_id = z4 ? 0L : j4;
                            b2.flags2 = e1g.b(b2.flags2, TLObject.FLAG_21, !z4);
                        }
                    } else {
                        TLRPC.Chat O02 = kq7Var.O0(Long.valueOf(-j3));
                        if (O02 != null) {
                            O02.linked_community_id = z4 ? 0L : j4;
                            O02.flags2 = e1g.b(O02.flags2, TLObject.FLAG_20, !z4);
                        }
                    }
                }
                kq7Var.j3(0, j4, true);
                jheVar2.a(bool, tL_error);
            }
        });
    }

    public final void d4(int i, int i2, int i3) {
        if (a41.a) {
            w50.q(i3, sw2.p("processNewDifferenceParams seq = -1 pts = ", i, " date = ", i2, " pts_count = "));
        }
        if (i != -1) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.J();
            if (messagesStorage.r + i3 == i) {
                if (a41.a) {
                    mk4.b("APPLY PTS");
                }
                getMessagesStorage().O1(i);
                at7 messagesStorage2 = getMessagesStorage();
                at7 messagesStorage3 = getMessagesStorage();
                messagesStorage3.J();
                int i4 = messagesStorage3.w;
                at7 messagesStorage4 = getMessagesStorage();
                messagesStorage4.J();
                int i5 = messagesStorage4.r;
                at7 messagesStorage5 = getMessagesStorage();
                messagesStorage5.J();
                int i6 = messagesStorage5.n;
                at7 messagesStorage6 = getMessagesStorage();
                messagesStorage6.J();
                messagesStorage2.F1(i4, i5, i6, messagesStorage6.s);
                return;
            }
            at7 messagesStorage7 = getMessagesStorage();
            messagesStorage7.J();
            if (messagesStorage7.r != i) {
                if (!this.d2 && this.e1 != 0 && Math.abs(System.currentTimeMillis() - this.e1) > 1500) {
                    Z0();
                    return;
                }
                if (a41.a) {
                    mk4.b("ADD UPDATE TO QUEUE pts = " + i + " pts_count = " + i3);
                }
                if (this.e1 == 0) {
                    this.e1 = System.currentTimeMillis();
                }
                iq7 iq7Var = new iq7();
                iq7Var.pts = i;
                iq7Var.pts_count = i3;
                this.b1.add(iq7Var);
            }
        }
    }

    public final void d5(qp7 qp7Var, boolean z) {
        if (qp7Var != null) {
            Integer valueOf = Integer.valueOf(qp7Var.a);
            HashSet hashSet = this.u4;
            if (z != hashSet.contains(valueOf)) {
                int i = qp7Var.a;
                if (z) {
                    hashSet.add(Integer.valueOf(i));
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                R4();
                o5(null);
                getNotificationCenter().k(e38.Q2, Integer.valueOf(qp7Var.a));
            }
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vh7 vh7Var;
        nrd nrdVar;
        TLRPC.InputFile inputFile;
        mrd mrdVar;
        TLRPC.InputFile inputFile2;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_inputThemeSettings tL_inputThemeSettings;
        kq7 kq7Var = this;
        int i3 = e38.W1;
        byte b = 2;
        HashMap hashMap = kq7Var.N2;
        p1c p1cVar = null;
        if (i == i3) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile3 = (TLRPC.InputFile) objArr[1];
            String str2 = kq7Var.L2;
            if (str2 == null || !str2.equals(str)) {
                String str3 = kq7Var.O2;
                if (str3 == null || !str3.equals(str)) {
                    Object obj = hashMap.get(str);
                    if (obj instanceof nrd) {
                        nrdVar = (nrd) obj;
                        if (str.equals(nrdVar.L)) {
                            nrdVar.N = inputFile3;
                            nrdVar.L = null;
                        } else if (str.equals(nrdVar.M)) {
                            nrdVar.O = inputFile3;
                            nrdVar.M = null;
                        }
                        inputFile = nrdVar.N;
                        inputFile2 = nrdVar.O;
                        mrdVar = null;
                    } else if (obj instanceof mrd) {
                        mrd mrdVar2 = (mrd) obj;
                        if (str.equals(mrdVar2.u)) {
                            mrdVar2.w = inputFile3;
                            mrdVar2.u = null;
                        } else if (str.equals(mrdVar2.v)) {
                            mrdVar2.x = inputFile3;
                            mrdVar2.v = null;
                        }
                        nrd nrdVar2 = mrdVar2.b;
                        TLRPC.InputFile inputFile4 = mrdVar2.w;
                        inputFile2 = mrdVar2.x;
                        mrdVar = mrdVar2;
                        nrdVar = nrdVar2;
                        inputFile = inputFile4;
                    } else {
                        nrdVar = null;
                        inputFile = null;
                        mrdVar = null;
                        inputFile2 = null;
                    }
                    hashMap.remove(str);
                    if (inputFile2 != null && inputFile != null) {
                        new File(str);
                        lvc lvcVar = new lvc();
                        lvcVar.mime_type = "application/x-tgtheme-android";
                        lvcVar.file_name = "theme.attheme";
                        lvcVar.file = inputFile2;
                        inputFile2.name = "theme.attheme";
                        lvcVar.thumb = inputFile;
                        inputFile.name = "theme-preview.jpg";
                        if (mrdVar != null) {
                            mrdVar.x = null;
                            mrdVar.w = null;
                            tL_theme = mrdVar.r;
                            TLRPC.TL_inputThemeSettings tL_inputThemeSettings2 = new TLRPC.TL_inputThemeSettings();
                            String str4 = nrdVar.a;
                            int i4 = ord.a;
                            if ("Blue".equals(str4)) {
                                p1cVar = p1c.b;
                            } else if ("Day".equals(str4)) {
                                p1cVar = p1c.c;
                            } else if ("Dark Blue".equals(str4)) {
                                p1cVar = p1c.e;
                            } else if ("Arctic Blue".equals(str4)) {
                                p1cVar = p1c.a;
                            } else if ("Night".equals(str4)) {
                                p1cVar = p1c.d;
                            }
                            tL_inputThemeSettings2.base_theme = p1cVar;
                            tL_inputThemeSettings2.accent_color = mrdVar.c;
                            int i5 = mrdVar.d;
                            if (i5 != 0) {
                                tL_inputThemeSettings2.flags |= 8;
                                tL_inputThemeSettings2.outbox_accent_color = i5;
                            }
                            int i6 = mrdVar.e;
                            if (i6 != 0) {
                                tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i6));
                                tL_inputThemeSettings2.flags |= 1;
                                int i7 = mrdVar.f;
                                if (i7 != 0) {
                                    tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i7));
                                    int i8 = mrdVar.g;
                                    if (i8 != 0) {
                                        tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i8));
                                        int i9 = mrdVar.h;
                                        if (i9 != 0) {
                                            tL_inputThemeSettings2.message_colors.add(Integer.valueOf(i9));
                                        }
                                    }
                                }
                                tL_inputThemeSettings2.message_colors_animated = mrdVar.i;
                            }
                            tL_inputThemeSettings2.flags |= 2;
                            tL_inputThemeSettings2.wallpaper_settings = new TLRPC.TL_wallPaperSettings();
                            if (TextUtils.isEmpty(mrdVar.o)) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = 0L;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperNoFile;
                            } else {
                                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                                tL_inputWallPaperSlug.slug = mrdVar.o;
                                tL_inputThemeSettings2.wallpaper = tL_inputWallPaperSlug;
                                TLRPC.WallPaperSettings wallPaperSettings = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings.intensity = (int) (mrdVar.p * 100.0f);
                                wallPaperSettings.flags |= 8;
                            }
                            TLRPC.WallPaperSettings wallPaperSettings2 = tL_inputThemeSettings2.wallpaper_settings;
                            wallPaperSettings2.motion = mrdVar.q;
                            long j = mrdVar.j;
                            if (j != 0) {
                                wallPaperSettings2.background_color = (int) j;
                                wallPaperSettings2.flags |= 1;
                            }
                            long j2 = mrdVar.k;
                            if (j2 != 0) {
                                wallPaperSettings2.second_background_color = (int) j2;
                                wallPaperSettings2.flags |= 16;
                                wallPaperSettings2.rotation = an.u1(mrdVar.n, true);
                            }
                            long j3 = mrdVar.l;
                            if (j3 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings3 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings3.third_background_color = (int) j3;
                                wallPaperSettings3.flags |= 32;
                            }
                            long j4 = mrdVar.m;
                            if (j4 != 0) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = tL_inputThemeSettings2.wallpaper_settings;
                                wallPaperSettings4.fourth_background_color = (int) j4;
                                wallPaperSettings4.flags |= 64;
                            }
                            tL_inputThemeSettings = tL_inputThemeSettings2;
                        } else {
                            nrdVar.O = null;
                            nrdVar.N = null;
                            tL_theme = nrdVar.J;
                            tL_inputThemeSettings = null;
                        }
                        nrd nrdVar3 = nrdVar;
                        kq7Var = this;
                        getConnectionsManager().sendRequest(lvcVar, new dq0(kq7Var, (Object) tL_theme, (Object) nrdVar3, (Object) tL_inputThemeSettings, (Object) mrdVar, (byte) 9));
                    }
                } else {
                    mvc mvcVar = new mvc();
                    mvcVar.file = inputFile3;
                    mvcVar.mime_type = "image/jpeg";
                    jrd jrdVar = kq7Var.P2;
                    String str5 = kq7Var.O2;
                    TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                    tL_wallPaperSettings.blur = jrdVar.i;
                    tL_wallPaperSettings.motion = jrdVar.j;
                    mvcVar.settings = tL_wallPaperSettings;
                    jrd jrdVar2 = kq7Var.P2;
                    jrdVar2.r = 1.0f;
                    jrdVar2.s = new ArrayList();
                    kq7Var.P2.s.add(Integer.valueOf(kq7Var.getConnectionsManager().sendRequest(mvcVar, new rw0((Object) kq7Var, (Object) jrdVar, (Object) tL_wallPaperSettings, str5, (byte) 10))));
                }
                kq7Var = this;
            } else {
                ghd ghdVar = new ghd();
                ghdVar.file = inputFile3;
                ghdVar.flags |= 1;
                kq7Var.getConnectionsManager().sendRequest(ghdVar, new ok7(kq7Var, b));
            }
        } else if (i == e38.X1) {
            String str6 = (String) objArr[0];
            String str7 = kq7Var.L2;
            if (str7 == null || !str7.equals(str6)) {
                String str8 = kq7Var.O2;
                if (str8 == null || !str8.equals(str6)) {
                    Object remove = hashMap.remove(str6);
                    boolean z = remove instanceof nrd;
                    int i10 = e38.O2;
                    if (z) {
                        nrd nrdVar4 = (nrd) remove;
                        nrdVar4.O = null;
                        nrdVar4.N = null;
                        kq7Var.getNotificationCenter().k(i10, nrdVar4, null);
                    } else if (remove instanceof mrd) {
                        mrd mrdVar3 = (mrd) remove;
                        mrdVar3.u = null;
                        kq7Var.getNotificationCenter().k(i10, mrdVar3.b, mrdVar3);
                    }
                } else {
                    kq7Var.O2 = null;
                    kq7Var.P2 = null;
                }
            } else {
                kq7Var.L2 = null;
            }
        }
        if (i == e38.Y1) {
            String str9 = (String) objArr[0];
            String str10 = kq7Var.O2;
            if (str10 == null || !str10.equals(str9)) {
                return;
            }
            kq7Var.P2.r = ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue();
            return;
        }
        int i11 = e38.J;
        SparseArray sparseArray = kq7Var.a0;
        if (i != i11) {
            if (i != e38.n0) {
                if (i == e38.o5) {
                    kq7Var.e3(false);
                    kq7Var.getContactsController().J(true);
                    if ((!kq7Var.W3 || kq7Var.getUserConfig().p()) && !kq7Var.getUserConfig().p()) {
                        return;
                    }
                    kq7Var.getNotificationCenter().k(e38.s3, new Object[0]);
                    return;
                }
                return;
            }
            TLRPC.Message message = (TLRPC.Message) objArr[0];
            if (message.peer_id.channel_id != 0 || (vh7Var = (vh7) sparseArray.get(message.id)) == null) {
                return;
            }
            vh7Var.k.media = vh7.r1(message);
            if (vh7.r1(message).ttl_seconds != 0) {
                if ((vh7.r1(message).photo instanceof TLRPC.TL_photoEmpty) || (vh7.r1(message).document instanceof TLRPC.TL_documentEmpty)) {
                    vh7Var.Z5();
                    kq7Var.getNotificationCenter().k(e38.h0, new Object[0]);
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
        ArrayList arrayList = (ArrayList) kq7Var.X.f(l.longValue());
        for (int i12 = 0; arrayList != null && i12 < arrayList.size(); i12++) {
            vh7 vh7Var2 = (vh7) arrayList.get(i12);
            if (vh7Var2 != null && (vh7Var2.i1() == num.intValue() || vh7Var2.k.local_id == num.intValue())) {
                vh7Var2.k.id = num2.intValue();
                vh7Var2.k.send_state = 0;
            }
            vh7 vh7Var3 = (vh7) sparseArray.get(num.intValue());
            if (vh7Var3 != null) {
                sparseArray.remove(num.intValue());
                sparseArray.put(num2.intValue(), vh7Var3);
            }
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) kq7Var.W.f(l.longValue());
        if (dialog != null && dialog.top_message == num.intValue()) {
            dialog.top_message = num2.intValue();
            kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
        }
        if (dm3.y(l.longValue())) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) kq7Var.h1.f(-l.longValue());
            TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(-l.longValue()));
            if (O0 == null || yg2.N(O0) || vh7.r3(num2.intValue()) || chatFull == null || chatFull.slowmode_seconds == 0) {
                return;
            }
            chatFull.slowmode_next_send_date = kq7Var.getConnectionsManager().getCurrentTime() + chatFull.slowmode_seconds;
            chatFull.flags |= 262144;
            kq7Var.getMessagesStorage().T1(chatFull, false);
        }
    }

    public final void e(vh7 vh7Var, TLRPC.SuggestedPost suggestedPost) {
        vh7 vh7Var2 = vh7Var;
        if (vh7Var2 == null || vh7Var2.k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(vh7Var2);
        wpa sendMessagesHelper = getSendMessagesHelper();
        long E0 = vh7.E0(vh7Var2.k);
        boolean z = !vh7.x3(vh7Var2.k);
        TLRPC.Message message = vh7Var2.k;
        if (message.suggested_post == null) {
            vh7Var2 = null;
        }
        sendMessagesHelper.p0(arrayList, E0, z, false, true, 0, 0, vh7Var2, -1, 0L, dm3.n(message.saved_peer_id), kk7.b(suggestedPost));
    }

    public final void e0(long j, TLRPC.User user) {
        f0(j, user, null, false, false);
    }

    public final String e1(long j) {
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                return b03.m(0, b2.first_name, b2.last_name);
            }
            return null;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return null;
    }

    public final yfe e2() {
        yfe yfeVar = this.Q2;
        if (yfeVar != null) {
            return yfeVar;
        }
        yfe yfeVar2 = new yfe(this.currentAccount);
        this.Q2 = yfeVar2;
        return yfeVar2;
    }

    public final void e3(boolean z) {
        an.r(this.F4);
        hp7 hp7Var = this.R2;
        if (z) {
            hp7Var.d(this.currentAccount, 0);
        }
        hp7Var.c(this.currentAccount, 0, new bp7(this, (byte) 1));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 org.telegram.messenger.support.LongSparseIntArray, still in use, count: 2, list:
          (r0v27 org.telegram.messenger.support.LongSparseIntArray) from 0x1c2b: IF  (r0v27 org.telegram.messenger.support.LongSparseIntArray) == (null org.telegram.messenger.support.LongSparseIntArray)  -> B:1278:0x1c2d A[HIDDEN]
          (r0v27 org.telegram.messenger.support.LongSparseIntArray) from 0x1c32: PHI (r0v7 org.telegram.messenger.support.LongSparseIntArray) = (r0v27 org.telegram.messenger.support.LongSparseIntArray) binds: [B:1277:0x1c2b] A[DONT_GENERATE, DONT_INLINE]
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
    public final boolean e4(java.util.ArrayList r110, final java.util.ArrayList r111, final java.util.ArrayList r112, boolean r113, final int r114) {
        /*
            Method dump skipped, instructions count: 7701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kq7.e4(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, boolean, int):boolean");
    }

    public final void e5(long j, long j2) {
        this.d4.edit().putLong(qz6.m(j, "forumlasttopic"), j2).apply();
    }

    public final void f(TLRPC.Chat chat) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            an.h3(new vm7(this, chat, (byte) 5));
        } else {
            g(chat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(long j, TLRPC.User user, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.InputPeer r1;
        b4d b4dVar;
        b4d b4dVar2;
        if (user != null) {
            r1 = r1(user);
        } else if (chat == null) {
            return;
        } else {
            r1 = p1(chat);
        }
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        boolean T = yg2.T(O0);
        byte b = 0;
        if (T) {
            if (!zfe.D(user)) {
                if (yg2.Y(O0)) {
                    s0d s0dVar = new s0d();
                    s0dVar.participant = r1;
                    s0dVar.community = k1(O0);
                    b4dVar2 = s0dVar;
                } else {
                    hyc hycVar = new hyc();
                    hycVar.channel = k1(O0);
                    hycVar.participant = r1;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                    hycVar.banned_rights = tL_chatBannedRights;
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
                    b4dVar2 = hycVar;
                }
                b4dVar = b4dVar2;
            } else if (O0.creator && z) {
                cyc cycVar = new cyc();
                cycVar.channel = k1(O0);
                b4dVar = cycVar;
            } else {
                azc azcVar = new azc();
                azcVar.channel = k1(O0);
                b4dVar = azcVar;
            }
        } else if (z) {
            a4d a4dVar = new a4d();
            a4dVar.chat_id = j;
            getConnectionsManager().sendRequest(a4dVar, new cj2(b));
            return;
        } else {
            b4d b4dVar3 = new b4d();
            b4dVar3.chat_id = j;
            b4dVar3.user_id = u1(user);
            b4dVar3.revoke_history = true;
            b4dVar = b4dVar3;
        }
        if (zfe.D(user)) {
            V(0, -j, z2);
        }
        getConnectionsManager().sendRequest(b4dVar, new ml7(this, T, user, j), 64);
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
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new bs7(messagesStorage, j, (byte) 6));
            return;
        }
        wyc wycVar = new wyc();
        wycVar.channel = j1(j);
        wycVar.limit = 100;
        wycVar.filter = new TLRPC.TL_channelParticipantsAdmins();
        getConnectionsManager().sendRequest(wycVar, new el7(this, j, (byte) 17));
    }

    /* JADX WARN: Code restructure failed: missing block: B:303:0x060b, code lost:
    
        if (r3.w == r37.seq_start) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x062f, code lost:
    
        if (a41.a == false) goto L265;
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
        w50.q(r37.seq_start, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x064f, code lost:
    
        r2 = new java.lang.StringBuilder("need get diff TL_updates, seq: ");
        r3 = r0.getMessagesStorage();
        r3.J();
        r2.append(r3.w);
        r2.append(r9);
        w50.q(r37.seq, r2);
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
    
        if (a41.a == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x069a, code lost:
    
        mk4.b("add TL_updates/Combined to queue");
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
    
        if (a41.a == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x04ba, code lost:
    
        mk4.b("need get channel diff inner TL_updates, channel_id = " + r10);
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
        r1.a.b(new cr7(r1, r8.pts, r10, 5));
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
    
        if (a41.a == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0514, code lost:
    
        mk4.b(r1 + " need get channel diff, pts: " + r2 + r9 + r8.pts + " count = " + r8.pts_count + " channelId = " + r10);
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
    
        if (a41.a == false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0599, code lost:
    
        mk4.b("add to queue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x059c, code lost:
    
        r1 = r20;
        r2 = (java.util.ArrayList) r1.f(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x05a4, code lost:
    
        if (r2 != null) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x05a6, code lost:
    
        r2 = qz6.r(r1, r10);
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
    public final void f4(TLRPC.Updates updates, boolean z) {
        String str;
        fv6 fv6Var;
        ArrayList arrayList;
        long j;
        long j2;
        TLRPC.User user;
        TLRPC.Chat chat;
        boolean z2;
        long j3;
        TLRPC.User user2;
        TLRPC.Chat chat2;
        boolean z3;
        TLRPC.User user3;
        boolean z4;
        boolean z6;
        boolean z7;
        TLRPC.User user4;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList arrayList2;
        TLRPC.UserStatus userStatus;
        int i;
        TLRPC.Chat O0;
        int i2;
        boolean z12;
        String str2;
        fv6 fv6Var2;
        int i3;
        fv6 fv6Var3;
        long j4;
        boolean z13;
        TLRPC.TL_updates tL_updates;
        long j5;
        x9c x9cVar;
        int X1;
        int Y1;
        long j6;
        boolean z14;
        long j7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        kq7 kq7Var = this;
        boolean z15 = updates instanceof TLRPC.TL_updates;
        byte b = 0;
        int i4 = 1;
        if (z15 || (updates instanceof TLRPC.TL_updatesCombined)) {
            int i5 = 0;
            boolean z16 = false;
            while (i5 < updates.updates.size()) {
                x9c x9cVar2 = updates.updates.get(i5);
                if (x9cVar2 instanceof scc) {
                    kq7Var.getMessagesStorage().a.b(new xd7(kq7Var, (scc) x9cVar2, (byte) 5));
                    updates.updates.remove(i5);
                    i5--;
                    z16 = true;
                }
                i5++;
            }
            if (z16) {
                kq7Var.getMessagesStorage().a.b(new vn7(kq7Var, updates, z, b));
                return;
            }
        }
        boolean z17 = updates instanceof TLRPC.TL_updateShort;
        fv6 fv6Var4 = kq7Var.S0;
        if (!z17) {
            boolean z18 = updates instanceof TLRPC.TL_updateShortChatMessage;
            ArrayList arrayList6 = kq7Var.b1;
            String str3 = " ";
            if (z18) {
                str = " ";
                fv6Var = fv6Var4;
                arrayList = arrayList6;
                j = 1500;
                j2 = updates.from_id;
            } else {
                if (!(updates instanceof TLRPC.TL_updateShortMessage)) {
                    boolean z19 = updates instanceof TLRPC.TL_updatesCombined;
                    LongSparseIntArray longSparseIntArray = kq7Var.U0;
                    if (z19 || z15) {
                        int i6 = 0;
                        fv6 fv6Var5 = null;
                        while (i6 < updates.chats.size()) {
                            TLRPC.Chat chat3 = updates.chats.get(i6);
                            if ((chat3 instanceof TLRPC.TL_channel) && chat3.min) {
                                arrayList5 = arrayList6;
                                TLRPC.Chat O02 = kq7Var.O0(Long.valueOf(chat3.id));
                                if (O02 == null || O02.min) {
                                    O02 = kq7Var.getMessagesStorage().R(updates.chat_id);
                                    kq7Var.h4(O02, true);
                                }
                                if (O02 == null || O02.min) {
                                    if (fv6Var5 == null) {
                                        fv6Var5 = new fv6();
                                    }
                                    fv6Var5.k(chat3.id, chat3);
                                }
                            } else {
                                arrayList5 = arrayList6;
                            }
                            i6++;
                            arrayList6 = arrayList5;
                        }
                        ArrayList arrayList7 = arrayList6;
                        if (fv6Var5 != null) {
                            for (int i7 = 0; i7 < updates.updates.size(); i7++) {
                                x9c x9cVar3 = updates.updates.get(i7);
                                if (x9cVar3 instanceof bdc) {
                                    long j8 = ((bdc) x9cVar3).message.peer_id.channel_id;
                                    if (fv6Var5.h(j8) >= 0) {
                                        if (a41.a) {
                                            mk4.b("need get diff because of min channel " + j8);
                                        }
                                        i2 = 1;
                                        if (i2 != 0) {
                                            kq7Var.getMessagesStorage().r1(updates.users, updates.chats, true, true);
                                            Collections.sort(updates.updates, kq7Var.B4);
                                            int i8 = i2;
                                            z12 = false;
                                            arrayList2 = null;
                                            while (true) {
                                                if (updates.updates.size() <= 0) {
                                                    str2 = str3;
                                                    fv6Var2 = fv6Var4;
                                                    i3 = i8;
                                                    break;
                                                }
                                                x9c x9cVar4 = updates.updates.get(b);
                                                if (Z1(x9cVar4) != 0) {
                                                    str2 = str3;
                                                    fv6Var3 = fv6Var4;
                                                    i3 = i8;
                                                    ArrayList arrayList8 = arrayList7;
                                                    long j9 = 0;
                                                    if (Z1(x9cVar4) != 1) {
                                                        long j10 = 0;
                                                        if (Z1(x9cVar4) != 2) {
                                                            fv6Var2 = fv6Var3;
                                                            break;
                                                        }
                                                        long W1 = W1(x9cVar4);
                                                        int i9 = longSparseIntArray.get(W1);
                                                        if (i9 == 0) {
                                                            i9 = kq7Var.getMessagesStorage().P(W1);
                                                            if (i9 == 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    if (i10 >= updates.chats.size()) {
                                                                        j6 = W1;
                                                                        z14 = false;
                                                                        break;
                                                                    }
                                                                    TLRPC.Chat chat4 = updates.chats.get(i10);
                                                                    j6 = W1;
                                                                    if (chat4.id == j6) {
                                                                        kq7Var.r3(j10, chat4);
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
                                                                tL_updates = new TLRPC.TL_updates();
                                                                tL_updates.updates.add(x9cVar4);
                                                                tL_updates.pts = X1(x9cVar4);
                                                                tL_updates.pts_count = Y1(x9cVar4);
                                                                while (true) {
                                                                    if (1 < updates.updates.size()) {
                                                                        j5 = j4;
                                                                        break;
                                                                    }
                                                                    x9cVar = updates.updates.get(1);
                                                                    X1 = X1(x9cVar);
                                                                    Y1 = Y1(x9cVar);
                                                                    j5 = j4;
                                                                    if (Z1(x9cVar) != 2 || j5 != W1(x9cVar) || tL_updates.pts + Y1 != X1) {
                                                                        break;
                                                                    }
                                                                    tL_updates.updates.add(x9cVar);
                                                                    tL_updates.pts = X1;
                                                                    tL_updates.pts_count += Y1;
                                                                    updates.updates.remove(1);
                                                                    j4 = j5;
                                                                }
                                                                kq7Var = this;
                                                                arrayList7 = arrayList8;
                                                                fv6Var2 = fv6Var3;
                                                                long j11 = j5;
                                                                if (a41.a) {
                                                                    mk4.b("need load unknown channel = " + j11);
                                                                }
                                                                i8 = i3;
                                                                if (updates.updates.size() > 0) {
                                                                }
                                                            } else {
                                                                j4 = W1;
                                                                longSparseIntArray.put(j4, i9);
                                                            }
                                                        } else {
                                                            j4 = W1;
                                                        }
                                                        z13 = false;
                                                        tL_updates = new TLRPC.TL_updates();
                                                        tL_updates.updates.add(x9cVar4);
                                                        tL_updates.pts = X1(x9cVar4);
                                                        tL_updates.pts_count = Y1(x9cVar4);
                                                        while (true) {
                                                            if (1 < updates.updates.size()) {
                                                            }
                                                            tL_updates.updates.add(x9cVar);
                                                            tL_updates.pts = X1;
                                                            tL_updates.pts_count += Y1;
                                                            updates.updates.remove(1);
                                                            j4 = j5;
                                                        }
                                                        kq7Var = this;
                                                        arrayList7 = arrayList8;
                                                        fv6Var2 = fv6Var3;
                                                        long j112 = j5;
                                                        if (a41.a) {
                                                        }
                                                        i8 = i3;
                                                        if (updates.updates.size() > 0) {
                                                        }
                                                    } else {
                                                        TLRPC.TL_updates tL_updates2 = new TLRPC.TL_updates();
                                                        tL_updates2.updates.add(x9cVar4);
                                                        tL_updates2.pts = x9cVar4 instanceof cdc ? ((cdc) x9cVar4).qts : 0;
                                                        while (true) {
                                                            if (1 >= updates.updates.size()) {
                                                                j7 = j9;
                                                                break;
                                                            }
                                                            x9c x9cVar5 = updates.updates.get(1);
                                                            int i11 = x9cVar5 instanceof cdc ? ((cdc) x9cVar5).qts : 0;
                                                            j7 = j9;
                                                            if (Z1(x9cVar5) != 1 || tL_updates2.pts + 1 != i11) {
                                                                break;
                                                            }
                                                            tL_updates2.updates.add(x9cVar5);
                                                            tL_updates2.pts = i11;
                                                            updates.updates.remove(1);
                                                            j9 = j7;
                                                        }
                                                        at7 messagesStorage = kq7Var.getMessagesStorage();
                                                        messagesStorage.J();
                                                        if (messagesStorage.s != 0) {
                                                            at7 messagesStorage2 = kq7Var.getMessagesStorage();
                                                            messagesStorage2.J();
                                                            if (tL_updates2.updates.size() + messagesStorage2.s != tL_updates2.pts) {
                                                                at7 messagesStorage3 = kq7Var.getMessagesStorage();
                                                                messagesStorage3.J();
                                                                if (messagesStorage3.r != tL_updates2.pts) {
                                                                    if (a41.a) {
                                                                        StringBuilder sb = new StringBuilder();
                                                                        sb.append(x9cVar4);
                                                                        sb.append(" need get diff, qts: ");
                                                                        at7 messagesStorage4 = kq7Var.getMessagesStorage();
                                                                        messagesStorage4.J();
                                                                        sb.append(messagesStorage4.s);
                                                                        sb.append(str2);
                                                                        w50.q(tL_updates2.pts, sb);
                                                                    }
                                                                    if (kq7Var.d2 || kq7Var.f1 == j7 || Math.abs(System.currentTimeMillis() - kq7Var.f1) <= 1500) {
                                                                        if (kq7Var.f1 == j7) {
                                                                            kq7Var.f1 = System.currentTimeMillis();
                                                                        }
                                                                        if (a41.a) {
                                                                            mk4.b("add to queue");
                                                                        }
                                                                        kq7Var.c1.add(tL_updates2);
                                                                    } else {
                                                                        arrayList3 = arrayList8;
                                                                        i8 = 1;
                                                                        arrayList7 = arrayList3;
                                                                        fv6Var2 = fv6Var3;
                                                                        if (updates.updates.size() > 0) {
                                                                            break;
                                                                        }
                                                                        updates.updates.remove(0);
                                                                        fv6Var4 = fv6Var2;
                                                                        b = 0;
                                                                        str3 = str2;
                                                                        i4 = 1;
                                                                    }
                                                                }
                                                                arrayList3 = arrayList8;
                                                                i8 = i3;
                                                                arrayList7 = arrayList3;
                                                                fv6Var2 = fv6Var3;
                                                                if (updates.updates.size() > 0) {
                                                                }
                                                            }
                                                        }
                                                        arrayList3 = arrayList8;
                                                        kq7Var.e4(tL_updates2.updates, updates.users, updates.chats, false, updates.date);
                                                        kq7Var.getMessagesStorage().P1(tL_updates2.pts);
                                                        i8 = i3;
                                                        z12 = true;
                                                        arrayList7 = arrayList3;
                                                        fv6Var2 = fv6Var3;
                                                        if (updates.updates.size() > 0) {
                                                        }
                                                    }
                                                } else {
                                                    TLRPC.TL_updates tL_updates3 = new TLRPC.TL_updates();
                                                    tL_updates3.updates.add(x9cVar4);
                                                    tL_updates3.pts = X1(x9cVar4);
                                                    tL_updates3.pts_count = Y1(x9cVar4);
                                                    while (i4 < updates.updates.size()) {
                                                        x9c x9cVar6 = updates.updates.get(i4);
                                                        int X12 = X1(x9cVar6);
                                                        int Y12 = Y1(x9cVar6);
                                                        if (Z1(x9cVar6) != 0 || tL_updates3.pts + Y12 != X12) {
                                                            break;
                                                        }
                                                        tL_updates3.updates.add(x9cVar6);
                                                        tL_updates3.pts = X12;
                                                        tL_updates3.pts_count += Y12;
                                                        updates.updates.remove(i4);
                                                    }
                                                    at7 messagesStorage5 = kq7Var.getMessagesStorage();
                                                    messagesStorage5.J();
                                                    if (messagesStorage5.r + tL_updates3.pts_count == tL_updates3.pts) {
                                                        fv6Var3 = fv6Var4;
                                                        str2 = str3;
                                                        i3 = i8;
                                                        if (kq7Var.e4(tL_updates3.updates, updates.users, updates.chats, false, updates.date)) {
                                                            kq7Var.getMessagesStorage().O1(tL_updates3.pts);
                                                            arrayList4 = arrayList7;
                                                        } else {
                                                            if (a41.a) {
                                                                StringBuilder sb2 = new StringBuilder("need get diff inner TL_updates, pts: ");
                                                                at7 messagesStorage6 = kq7Var.getMessagesStorage();
                                                                messagesStorage6.J();
                                                                sb2.append(messagesStorage6.r);
                                                                sb2.append(str2);
                                                                w50.q(updates.seq, sb2);
                                                            }
                                                            arrayList4 = arrayList7;
                                                            i3 = 1;
                                                        }
                                                    } else {
                                                        str2 = str3;
                                                        fv6Var3 = fv6Var4;
                                                        i3 = i8;
                                                        at7 messagesStorage7 = kq7Var.getMessagesStorage();
                                                        messagesStorage7.J();
                                                        if (messagesStorage7.r != tL_updates3.pts) {
                                                            if (a41.a) {
                                                                StringBuilder sb3 = new StringBuilder();
                                                                sb3.append(x9cVar4);
                                                                sb3.append(" need get diff, pts: ");
                                                                at7 messagesStorage8 = kq7Var.getMessagesStorage();
                                                                messagesStorage8.J();
                                                                sb3.append(messagesStorage8.r);
                                                                sb3.append(str2);
                                                                sb3.append(tL_updates3.pts);
                                                                sb3.append(" count = ");
                                                                w50.q(tL_updates3.pts_count, sb3);
                                                            }
                                                            if (kq7Var.d2 || kq7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - kq7Var.e1) <= 1500) {
                                                                if (kq7Var.e1 == 0) {
                                                                    kq7Var.e1 = System.currentTimeMillis();
                                                                }
                                                                if (a41.a) {
                                                                    mk4.b("add to queue");
                                                                }
                                                                arrayList4 = arrayList7;
                                                                arrayList4.add(tL_updates3);
                                                            }
                                                            arrayList4 = arrayList7;
                                                            i3 = 1;
                                                        }
                                                        arrayList4 = arrayList7;
                                                    }
                                                    arrayList7 = arrayList4;
                                                }
                                                fv6Var2 = fv6Var3;
                                                i8 = i3;
                                                if (updates.updates.size() > 0) {
                                                }
                                            }
                                            i8 = i3;
                                            boolean z20 = updates instanceof TLRPC.TL_updatesCombined;
                                            if (z20) {
                                                at7 messagesStorage9 = kq7Var.getMessagesStorage();
                                                messagesStorage9.J();
                                                if (messagesStorage9.w + 1 != updates.seq_start) {
                                                    at7 messagesStorage10 = kq7Var.getMessagesStorage();
                                                    messagesStorage10.J();
                                                }
                                                fv6Var = fv6Var2;
                                                kq7Var.e4(updates.updates, updates.users, updates.chats, false, updates.date);
                                                if (updates.seq != 0) {
                                                    if (updates.date != 0) {
                                                        kq7Var.getMessagesStorage().N1(updates.date);
                                                    }
                                                    kq7Var.getMessagesStorage().Q1(updates.seq);
                                                }
                                                i4 = i8;
                                            } else {
                                                at7 messagesStorage11 = kq7Var.getMessagesStorage();
                                                messagesStorage11.J();
                                                int i12 = messagesStorage11.w + 1;
                                                int i13 = updates.seq;
                                                if (i12 != i13 && i13 != 0) {
                                                    at7 messagesStorage12 = kq7Var.getMessagesStorage();
                                                    messagesStorage12.J();
                                                }
                                                fv6Var = fv6Var2;
                                                kq7Var.e4(updates.updates, updates.users, updates.chats, false, updates.date);
                                                if (updates.seq != 0) {
                                                }
                                                i4 = i8;
                                            }
                                        } else {
                                            fv6Var = fv6Var4;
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
                    } else if (updates instanceof TLRPC.TL_updatesTooLong) {
                        if (a41.a) {
                            mk4.b("need get diff TL_updatesTooLong");
                        }
                        z11 = false;
                        arrayList2 = null;
                        fv6Var = fv6Var4;
                        z9 = false;
                    } else if (updates instanceof jq7) {
                        kq7Var.getMessagesStorage().Q1(updates.seq);
                    } else if (updates instanceof iq7) {
                        long j12 = updates.chat_id;
                        if (j12 != 0) {
                            longSparseIntArray.put(j12, updates.pts);
                            at7 messagesStorage13 = kq7Var.getMessagesStorage();
                            messagesStorage13.a.b(new cr7(messagesStorage13, updates.pts, updates.chat_id, (byte) 5));
                        } else {
                            kq7Var.getMessagesStorage().O1(updates.pts);
                        }
                    }
                    kq7Var.getSecretChatHelper().m();
                    if (!z) {
                        for (int i14 = 0; i14 < fv6Var.m(); i14++) {
                            long j13 = fv6Var.j(i14);
                            if (arrayList2 == null || !arrayList2.contains(Long.valueOf(j13))) {
                                kq7Var.W3(0, j13);
                            } else {
                                kq7Var.K0(j13);
                            }
                        }
                        if (i4 != 0) {
                            kq7Var.Z0();
                        } else {
                            for (int i15 = 0; i15 < 3; i15++) {
                                kq7Var.g4(i15, 0);
                            }
                        }
                    }
                    if (z11) {
                        o9d o9dVar = new o9d();
                        at7 messagesStorage14 = kq7Var.getMessagesStorage();
                        messagesStorage14.J();
                        o9dVar.max_qts = messagesStorage14.s;
                        kq7Var.getConnectionsManager().sendRequest(o9dVar, null);
                    }
                    if (z9) {
                        an.h3(new xn7(kq7Var, (byte) 19));
                    }
                    at7 messagesStorage15 = kq7Var.getMessagesStorage();
                    at7 messagesStorage16 = kq7Var.getMessagesStorage();
                    messagesStorage16.J();
                    int i16 = messagesStorage16.w;
                    at7 messagesStorage17 = kq7Var.getMessagesStorage();
                    messagesStorage17.J();
                    int i17 = messagesStorage17.r;
                    at7 messagesStorage18 = kq7Var.getMessagesStorage();
                    messagesStorage18.J();
                    int i18 = messagesStorage18.n;
                    at7 messagesStorage19 = kq7Var.getMessagesStorage();
                    messagesStorage19.J();
                    messagesStorage15.F1(i16, i17, i18, messagesStorage19.s);
                }
                j2 = updates.user_id;
                str = " ";
                fv6Var = fv6Var4;
                arrayList = arrayList6;
                j = 1500;
            }
            long j14 = j2;
            TLRPC.User b2 = kq7Var.b2(Long.valueOf(j14));
            mk4.b("update message short userId = " + j14);
            if (b2 == null || b2.min) {
                b2 = kq7Var.getMessagesStorage().k0(j14);
                if (b2 != null && b2.min) {
                    b2 = null;
                }
                kq7Var.p4(b2, true, false);
            }
            TLRPC.MessageFwdHeader messageFwdHeader = updates.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if (peer instanceof TLRPC.TL_peerUser) {
                    user = kq7Var.b2(Long.valueOf(peer.user_id));
                    if (user == null) {
                        user = kq7Var.getMessagesStorage().k0(updates.fwd_from.from_id.user_id);
                        kq7Var.p4(user, true, false);
                    }
                    chat = null;
                } else {
                    if (peer instanceof TLRPC.TL_peerChannel) {
                        O0 = kq7Var.O0(Long.valueOf(peer.channel_id));
                        if (O0 == null) {
                            O0 = kq7Var.getMessagesStorage().R(updates.fwd_from.from_id.channel_id);
                            kq7Var.h4(O0, true);
                        }
                    } else if (peer instanceof TLRPC.TL_peerChat) {
                        O0 = kq7Var.O0(Long.valueOf(peer.chat_id));
                        if (O0 == null) {
                            O0 = kq7Var.getMessagesStorage().R(updates.fwd_from.from_id.chat_id);
                            kq7Var.h4(O0, true);
                        }
                    }
                    chat = O0;
                    user = null;
                }
                z2 = true;
                j3 = updates.via_bot_id;
                if (j3 == 0) {
                    user3 = kq7Var.b2(Long.valueOf(j3));
                    if (user3 == null) {
                        user2 = user;
                        chat2 = chat;
                        user3 = kq7Var.getMessagesStorage().k0(updates.via_bot_id);
                        kq7Var.p4(user3, true, false);
                    } else {
                        user2 = user;
                        chat2 = chat;
                    }
                    z3 = true;
                } else {
                    user2 = user;
                    chat2 = chat;
                    z3 = false;
                    user3 = null;
                }
                z4 = updates instanceof TLRPC.TL_updateShortMessage;
                if (z4) {
                    boolean z21 = z3;
                    z6 = z4;
                    TLRPC.Chat O03 = kq7Var.O0(Long.valueOf(updates.chat_id));
                    if (O03 == null) {
                        z7 = z2;
                        user4 = user3;
                        O03 = kq7Var.getMessagesStorage().R(updates.chat_id);
                        kq7Var.h4(O03, true);
                    } else {
                        z7 = z2;
                        user4 = user3;
                    }
                    z8 = O03 == null || b2 == null || (z7 && user2 == null && chat2 == null) || (z21 && user4 == null);
                } else {
                    z8 = b2 == null || (z2 && user2 == null && chat2 == null) || (z3 && user3 == null);
                    z6 = z4;
                }
                if (!z8 && !updates.entities.isEmpty()) {
                    i = 0;
                    while (true) {
                        if (i < updates.entities.size()) {
                            break;
                        }
                        TLRPC.MessageEntity messageEntity = updates.entities.get(i);
                        if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            long j15 = ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id;
                            TLRPC.User b22 = kq7Var.b2(Long.valueOf(j15));
                            if (b22 == null || b22.min) {
                                TLRPC.User k0 = kq7Var.getMessagesStorage().k0(j15);
                                if (k0 != null && k0.min) {
                                    k0 = null;
                                }
                                if (k0 == null) {
                                    z8 = true;
                                    break;
                                }
                                kq7Var.p4(b2, true, false);
                            }
                        }
                        i++;
                    }
                }
                if (!updates.out || b2 == null || (userStatus = b2.status) == null || userStatus.expires > 0 || Math.abs(kq7Var.getConnectionsManager().getCurrentTime() - updates.date) >= 30) {
                    z9 = false;
                } else {
                    kq7Var.f0.put(Long.valueOf(b2.id), Integer.valueOf(updates.date));
                    z9 = true;
                }
                if (z8) {
                    at7 messagesStorage20 = kq7Var.getMessagesStorage();
                    messagesStorage20.J();
                    if (messagesStorage20.r + updates.pts_count == updates.pts) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = updates.id;
                        long e = kq7Var.getUserConfig().e();
                        if (z6) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser;
                            if (updates.out) {
                                tL_peerUser.user_id = e;
                            } else {
                                tL_peerUser.user_id = j14;
                            }
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            tL_message.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = j14;
                            tL_message.dialog_id = j14;
                        } else {
                            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser3;
                            tL_peerUser3.user_id = j14;
                            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                            tL_message.peer_id = tL_peerChat;
                            long j16 = updates.chat_id;
                            tL_peerChat.chat_id = j16;
                            tL_message.dialog_id = -j16;
                        }
                        tL_message.fwd_from = updates.fwd_from;
                        tL_message.silent = updates.silent;
                        tL_message.out = updates.out;
                        tL_message.mentioned = updates.mentioned;
                        tL_message.media_unread = updates.media_unread;
                        tL_message.entities = updates.entities;
                        tL_message.message = updates.message;
                        tL_message.date = updates.date;
                        tL_message.via_bot_id = updates.via_bot_id;
                        tL_message.flags = updates.flags | 256;
                        tL_message.reply_to = updates.reply_to;
                        tL_message.ttl_period = updates.ttl_period;
                        tL_message.media = new TLRPC.TL_messageMediaEmpty();
                        ConcurrentHashMap concurrentHashMap = tL_message.out ? kq7Var.V : kq7Var.U;
                        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(tL_message.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(kq7Var.getMessagesStorage().V(tL_message.dialog_id, tL_message.out));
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
                        kq7Var.getMessagesStorage().O1(updates.pts);
                        boolean contains = kq7Var.q0.contains(Long.valueOf(tL_message.dialog_id));
                        vh7 vh7Var = new vh7(kq7Var.currentAccount, tL_message, contains, contains);
                        ArrayList s = qz6.s(vh7Var);
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(tL_message);
                        if (z6) {
                            boolean z22 = (updates.out || !kq7Var.J5(s, updates.user_id)) ? false : z10;
                            if (z22) {
                                kq7Var.I5();
                            }
                            g91 g91Var = new g91((byte) 7, j14, (a38) this, (Object) s, z22);
                            kq7Var = this;
                            s = s;
                            an.h3(g91Var);
                        } else {
                            boolean J5 = kq7Var.J5(s, -updates.chat_id);
                            if (J5) {
                                kq7Var.I5();
                            }
                            kq7Var = this;
                            an.h3(new fi((Object) this, J5, (Object) updates, (Object) s, (byte) 29));
                        }
                        if (!vh7Var.k.out) {
                            kq7Var.getMessagesStorage().a.b(new sk7(kq7Var, s, (byte) 7));
                        }
                        kq7Var.getMessagesStorage().o1(arrayList9, false, true, false, 0, false, 0, 0L);
                    } else {
                        at7 messagesStorage21 = kq7Var.getMessagesStorage();
                        messagesStorage21.J();
                        if (messagesStorage21.r != updates.pts) {
                            if (a41.a) {
                                StringBuilder sb4 = new StringBuilder("need get diff short message, pts: ");
                                at7 messagesStorage22 = kq7Var.getMessagesStorage();
                                messagesStorage22.J();
                                sb4.append(messagesStorage22.r);
                                sb4.append(str);
                                sb4.append(updates.pts);
                                sb4.append(" count = ");
                                w50.q(updates.pts_count, sb4);
                            }
                            if (kq7Var.d2 || kq7Var.e1 == 0 || Math.abs(System.currentTimeMillis() - kq7Var.e1) <= j) {
                                if (kq7Var.e1 == 0) {
                                    kq7Var.e1 = System.currentTimeMillis();
                                }
                                if (a41.a) {
                                    mk4.b("add to queue");
                                }
                                arrayList.add(updates);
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
                kq7Var.getSecretChatHelper().m();
                if (!z) {
                }
                if (z11) {
                }
                if (z9) {
                }
                at7 messagesStorage152 = kq7Var.getMessagesStorage();
                at7 messagesStorage162 = kq7Var.getMessagesStorage();
                messagesStorage162.J();
                int i162 = messagesStorage162.w;
                at7 messagesStorage172 = kq7Var.getMessagesStorage();
                messagesStorage172.J();
                int i172 = messagesStorage172.r;
                at7 messagesStorage182 = kq7Var.getMessagesStorage();
                messagesStorage182.J();
                int i182 = messagesStorage182.n;
                at7 messagesStorage192 = kq7Var.getMessagesStorage();
                messagesStorage192.J();
                messagesStorage152.F1(i162, i172, i182, messagesStorage192.s);
            }
            user = null;
            chat = null;
            z2 = false;
            j3 = updates.via_bot_id;
            if (j3 == 0) {
            }
            z4 = updates instanceof TLRPC.TL_updateShortMessage;
            if (z4) {
            }
            if (!z8) {
                i = 0;
                while (true) {
                    if (i < updates.entities.size()) {
                    }
                    i++;
                }
            }
            if (updates.out) {
            }
            z9 = false;
            if (z8) {
            }
            z11 = false;
            arrayList2 = null;
            kq7Var.getSecretChatHelper().m();
            if (!z) {
            }
            if (z11) {
            }
            if (z9) {
            }
            at7 messagesStorage1522 = kq7Var.getMessagesStorage();
            at7 messagesStorage1622 = kq7Var.getMessagesStorage();
            messagesStorage1622.J();
            int i1622 = messagesStorage1622.w;
            at7 messagesStorage1722 = kq7Var.getMessagesStorage();
            messagesStorage1722.J();
            int i1722 = messagesStorage1722.r;
            at7 messagesStorage1822 = kq7Var.getMessagesStorage();
            messagesStorage1822.J();
            int i1822 = messagesStorage1822.n;
            at7 messagesStorage1922 = kq7Var.getMessagesStorage();
            messagesStorage1922.J();
            messagesStorage1522.F1(i1622, i1722, i1822, messagesStorage1922.s);
        }
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(updates.update);
        kq7Var.e4(arrayList10, null, null, false, updates.date);
        z11 = false;
        i4 = 0;
        arrayList2 = null;
        fv6Var = fv6Var4;
        z9 = false;
        kq7Var.getSecretChatHelper().m();
        if (!z) {
        }
        if (z11) {
        }
        if (z9) {
        }
        at7 messagesStorage15222 = kq7Var.getMessagesStorage();
        at7 messagesStorage16222 = kq7Var.getMessagesStorage();
        messagesStorage16222.J();
        int i16222 = messagesStorage16222.w;
        at7 messagesStorage17222 = kq7Var.getMessagesStorage();
        messagesStorage17222.J();
        int i17222 = messagesStorage17222.r;
        at7 messagesStorage18222 = kq7Var.getMessagesStorage();
        messagesStorage18222.J();
        int i18222 = messagesStorage18222.n;
        at7 messagesStorage19222 = kq7Var.getMessagesStorage();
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
                        ((vh7) sparseArray.valueAt(i)).v0 = false;
                    }
                }
            } else if (arrayList.contains(Long.valueOf(j))) {
                return;
            } else {
                arrayList.add(Long.valueOf(j));
            }
        }
        Utilities.d.b(new yo1(this, z, z2, j, (byte) 3));
    }

    public final void g(TLRPC.Chat chat) {
        Long valueOf = Long.valueOf(chat.id);
        HashMap hashMap = this.h;
        TLRPC.Chat chat2 = (TLRPC.Chat) hashMap.get(valueOf);
        boolean z = chat.call_active;
        int i = e38.B2;
        if (z && chat.call_not_empty && chat.migrated_to == null && !yg2.r0(chat)) {
            if (chat2 == null) {
                hashMap.put(Long.valueOf(chat.id), chat);
                getNotificationCenter().k(i, new Object[0]);
                return;
            }
            return;
        }
        if (chat2 == null) {
            return;
        }
        hashMap.remove(Long.valueOf(chat.id));
        getNotificationCenter().k(i, new Object[0]);
    }

    public final void g0(long j, int i, long j2) {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.getClass();
        messagesStorage.K(new qr7(messagesStorage, i, j, j2, (byte) 5));
        g4d g4dVar = new g4d();
        g4dVar.peer = n1(j);
        g4dVar.participant = n1(j2);
        g4dVar.msg_id = i;
        getConnectionsManager().sendRequestTyped(g4dVar, new oc((byte) 0), new ol7(this, (byte) 6));
    }

    public final TLObject g2(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (TLObject) this.e.get(str.toLowerCase());
    }

    public final void g3(Long l, z54 z54Var, int i) {
        HashSet hashSet = this.s1;
        if (z54Var == null && (hashSet.contains(l) || this.t1.contains(l))) {
            return;
        }
        hashSet.add(l);
        wyc wycVar = new wyc();
        l.getClass();
        wycVar.channel = k1(O0(l));
        wycVar.filter = new TLRPC.TL_channelParticipantsRecent();
        wycVar.offset = 0;
        wycVar.limit = i;
        getConnectionsManager().sendRequest(wycVar, new qi5(this, l, z54Var, (byte) 22));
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
            cm6 cm6Var = new cm6(this, (byte) 23);
            arrayList = this.a1;
            Collections.sort(arrayList, cm6Var);
        } else if (i == 1) {
            cm6 cm6Var2 = new cm6((byte) 24);
            arrayList = this.b1;
            Collections.sort(arrayList, cm6Var2);
        } else if (i == 2) {
            cm6 cm6Var3 = new cm6((byte) 25);
            arrayList = this.c1;
            Collections.sort(arrayList, cm6Var3);
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i2 == 2) {
                TLRPC.Updates updates = (TLRPC.Updates) arrayList.get(0);
                if (i == 0) {
                    getMessagesStorage().Q1(updates instanceof TLRPC.TL_updatesCombined ? updates.seq_start : updates.seq);
                } else if (i == 1) {
                    getMessagesStorage().O1(updates.pts);
                } else {
                    getMessagesStorage().P1(updates.pts);
                }
            }
            boolean z2 = false;
            while (arrayList.size() > 0) {
                TLRPC.Updates updates2 = (TLRPC.Updates) arrayList.get(0);
                if (i == 0) {
                    int i3 = updates2 instanceof TLRPC.TL_updatesCombined ? updates2.seq_start : updates2.seq;
                    at7 messagesStorage = getMessagesStorage();
                    messagesStorage.J();
                    if (messagesStorage.w + 1 != i3) {
                        at7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.J();
                        if (messagesStorage2.w != i3) {
                            at7 messagesStorage3 = getMessagesStorage();
                            messagesStorage3.J();
                        }
                    }
                    z = false;
                } else if (i == 1) {
                    int i4 = updates2.pts;
                    at7 messagesStorage4 = getMessagesStorage();
                    messagesStorage4.J();
                    if (i4 > messagesStorage4.r) {
                        at7 messagesStorage5 = getMessagesStorage();
                        messagesStorage5.J();
                    }
                    z = 2;
                } else {
                    if (i == 2) {
                        int i5 = updates2.pts;
                        at7 messagesStorage6 = getMessagesStorage();
                        messagesStorage6.J();
                        if (i5 > messagesStorage6.s) {
                            at7 messagesStorage7 = getMessagesStorage();
                            messagesStorage7.J();
                        }
                        z = 2;
                    }
                    z = false;
                }
                if (!z) {
                    f4(updates2, true);
                    arrayList.remove(0);
                    z2 = true;
                } else {
                    if (z) {
                        if (a2(i) == 0 || (!z2 && Math.abs(System.currentTimeMillis() - a2(i)) > 1500)) {
                            if (a41.a) {
                                mk4.b("HOLE IN UPDATES QUEUE - getDifference");
                            }
                            j5(i, 0L);
                            arrayList.clear();
                            Z0();
                            return;
                        }
                        if (a41.a) {
                            mk4.b("HOLE IN UPDATES QUEUE - will wait more time");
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
            if (a41.a) {
                mk4.b("UPDATES QUEUE PROCEED - OK");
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

    public final void h0(long j, int i, TLRPC.InputPeer inputPeer) {
        long m = dm3.m(inputPeer);
        int[] iArr = {i};
        jg2 jg2Var = new jg2(this, m, j, inputPeer, i, iArr);
        if (iArr[0] > 0 || m != 0) {
            jg2Var.run();
            return;
        }
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zo6((Object) messagesStorage, j, (Object) new nw1(iArr, jg2Var, (byte) 1), (byte) 19));
    }

    public final void h3() {
        if (c4b.n(this.currentAccount).a || this.f2) {
            return;
        }
        this.f2 = true;
        getConnectionsManager().sendRequest(new jjd(), new ok7(this, (byte) 21));
    }

    public final void h4(TLRPC.Chat chat, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (chat != null) {
            Long valueOf = Long.valueOf(chat.id);
            ConcurrentHashMap concurrentHashMap = this.b;
            TLRPC.Chat chat2 = (TLRPC.Chat) concurrentHashMap.get(valueOf);
            if (chat2 != chat) {
                ConcurrentHashMap concurrentHashMap2 = this.e;
                if (chat2 != null && !TextUtils.isEmpty(chat2.username)) {
                    concurrentHashMap2.remove(chat2.username.toLowerCase());
                }
                if (chat2 != null && chat2.usernames != null) {
                    for (int i5 = 0; i5 < chat2.usernames.size(); i5++) {
                        cgc cgcVar = chat2.usernames.get(i5);
                        if (cgcVar != null && !TextUtils.isEmpty(cgcVar.username)) {
                            concurrentHashMap2.remove(cgcVar.username.toLowerCase());
                        }
                    }
                }
                if (!TextUtils.isEmpty(chat.username)) {
                    concurrentHashMap2.put(chat.username.toLowerCase(), chat);
                }
                if (chat.usernames != null) {
                    for (int i6 = 0; i6 < chat.usernames.size(); i6++) {
                        cgc cgcVar2 = chat.usernames.get(i6);
                        if (cgcVar2 != null && !TextUtils.isEmpty(cgcVar2.username) && cgcVar2.active) {
                            concurrentHashMap2.put(cgcVar2.username.toLowerCase(), chat);
                        }
                    }
                }
                E5(-chat.id, chat.emoji_status);
                if (chat2 != null && chat2.access_hash == 0) {
                    long j = chat.fromMessageDialogId;
                    if (j != 0 && (i4 = chat.fromMessageId) != 0) {
                        chat2.fromMessageDialogId = j;
                        chat2.fromMessageId = i4;
                    }
                }
                byte b = 3;
                byte b2 = 2;
                byte b3 = 4;
                if (!chat.min) {
                    if (!z) {
                        if (chat2 != null) {
                            if (chat.version != chat2.version) {
                                this.u1.delete(chat.id);
                            }
                            int i7 = chat2.participants_count;
                            if (i7 != 0 && chat.participants_count == 0) {
                                chat.participants_count = i7;
                                chat.flags |= 131072;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat2.banned_rights;
                            int i8 = tL_chatBannedRights != null ? tL_chatBannedRights.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.banned_rights;
                            int i9 = tL_chatBannedRights2 != null ? tL_chatBannedRights2.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat2.default_banned_rights;
                            int i10 = tL_chatBannedRights3 != null ? tL_chatBannedRights3.flags : 0;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights4 = chat.default_banned_rights;
                            int i11 = tL_chatBannedRights4 != null ? tL_chatBannedRights4.flags : 0;
                            chat2.default_banned_rights = tL_chatBannedRights4;
                            int i12 = chat2.flags;
                            if (tL_chatBannedRights4 == null) {
                                i2 = i12 & (-262145);
                                chat2.flags = i2;
                            } else {
                                i2 = i12 | 262144;
                                chat2.flags = i2;
                            }
                            chat2.banned_rights = tL_chatBannedRights2;
                            if (tL_chatBannedRights2 == null) {
                                i3 = i2 & (-32769);
                                chat2.flags = i3;
                            } else {
                                i3 = i2 | 32768;
                                chat2.flags = i3;
                            }
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = chat.admin_rights;
                            chat2.admin_rights = tL_chatAdminRights;
                            if (tL_chatAdminRights == null) {
                                chat2.flags = i3 & (-16385);
                            } else {
                                chat2.flags = i3 | TLObject.FLAG_14;
                            }
                            if (chat.stories_hidden_min) {
                                chat.stories_hidden = chat2.stories_hidden;
                            }
                            if (i8 != i9 || i10 != i11) {
                                an.h3(new vm7(this, chat, b2));
                            }
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2 == null) {
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    } else if (chat2.min) {
                        chat.title = chat2.title;
                        chat.photo = chat2.photo;
                        chat.broadcast = chat2.broadcast;
                        chat.verified = chat2.verified;
                        chat.megagroup = chat2.megagroup;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights5 = chat2.default_banned_rights;
                        if (tL_chatBannedRights5 != null) {
                            chat.default_banned_rights = tL_chatBannedRights5;
                            chat.flags |= 262144;
                        }
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = chat2.admin_rights;
                        if (tL_chatAdminRights2 != null) {
                            chat.admin_rights = tL_chatAdminRights2;
                            chat.flags |= TLObject.FLAG_14;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights6 = chat2.banned_rights;
                        if (tL_chatBannedRights6 != null) {
                            chat.banned_rights = tL_chatBannedRights6;
                            chat.flags |= 32768;
                        }
                        String str = chat2.username;
                        if (str != null) {
                            chat.username = str;
                            i = chat.flags | 64;
                            chat.flags = i;
                        } else {
                            i = chat.flags & (-65);
                            chat.flags = i;
                            chat.username = null;
                        }
                        int i13 = chat2.participants_count;
                        if (i13 != 0 && chat.participants_count == 0) {
                            chat.participants_count = i13;
                            chat.flags = i | 131072;
                        }
                        concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    }
                    f(chat);
                } else if (chat2 == null) {
                    concurrentHashMap.put(Long.valueOf(chat.id), chat);
                    f(chat);
                } else if (!z) {
                    LruCache lruCache = e2().b;
                    String str2 = chat2.username;
                    if (str2 != null && !TextUtils.equals(str2, chat.username)) {
                        lruCache.remove(chat2.username);
                        String str3 = chat.username;
                        if (str3 != null) {
                            lruCache.put(str3, new xfe(-chat.id));
                        }
                    }
                    chat2.title = chat.title;
                    chat2.photo = chat.photo;
                    chat2.broadcast = chat.broadcast;
                    chat2.verified = chat.verified;
                    chat2.megagroup = chat.megagroup;
                    chat2.call_not_empty = chat.call_not_empty;
                    chat2.call_active = chat.call_active;
                    chat2.monoforum = chat.monoforum;
                    chat2.broadcast_messages_allowed = chat.broadcast_messages_allowed;
                    if ((chat.flags2 & 262144) != 0) {
                        chat2.linked_monoforum_id = chat.linked_monoforum_id;
                        chat2.flags2 |= 262144;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights7 = chat.default_banned_rights;
                    if (tL_chatBannedRights7 != null) {
                        chat2.default_banned_rights = tL_chatBannedRights7;
                        chat2.flags |= 262144;
                    }
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = chat.admin_rights;
                    if (tL_chatAdminRights3 != null) {
                        chat2.admin_rights = tL_chatAdminRights3;
                        chat2.flags |= TLObject.FLAG_14;
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights8 = chat.banned_rights;
                    if (tL_chatBannedRights8 != null) {
                        chat2.banned_rights = tL_chatBannedRights8;
                        chat2.flags |= 32768;
                    }
                    String str4 = chat.username;
                    if (str4 != null) {
                        chat2.username = str4;
                        chat2.flags |= 64;
                    } else {
                        chat2.flags &= -65;
                        chat2.username = null;
                    }
                    int i14 = chat.participants_count;
                    if (i14 != 0) {
                        chat2.participants_count = i14;
                    }
                    f(chat2);
                    boolean z2 = chat2.forum;
                    boolean z3 = chat.forum;
                    if (z2 != z3) {
                        chat2.forum = z3;
                        int i15 = chat2.flags;
                        if (z3) {
                            chat2.flags = i15 | TLObject.FLAG_30;
                        } else {
                            chat2.flags = i15 & (-1073741825);
                        }
                        getNotificationCenter().k(e38.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                    }
                }
                if (chat2 != null && chat2.forum != chat.forum) {
                    an.h3(new vm7(this, chat, b));
                }
                if (chat2 != null && chat2.collapsed_in_dialogs != chat.collapsed_in_dialogs) {
                    an.h3(new vm7(this, chat, b3));
                }
                if (chat instanceof TLRPC.TL_community) {
                    long j2 = chat.id;
                    if (P0(j2) == null) {
                        getMessagesStorage().I0(j2, false, null, false, false, 0);
                        j3(0, j2, false);
                    }
                }
            }
        }
    }

    public final void h5(long j, TLRPC.User user, TLRPC.Chat chat, TLRPC.TL_chatBannedRights tL_chatBannedRights, boolean z, e eVar, b31 b31Var) {
        if ((user == null && chat == null) || tL_chatBannedRights == null) {
            return;
        }
        hyc hycVar = new hyc();
        hycVar.channel = j1(j);
        if (user != null) {
            hycVar.participant = r1(user);
        } else {
            hycVar.participant = p1(chat);
        }
        hycVar.banned_rights = tL_chatBannedRights;
        getConnectionsManager().sendRequest(hycVar, new pi5(this, j, b31Var, eVar, hycVar, z));
    }

    public final void i(ArrayList arrayList, long j) {
        int i;
        fv6 fv6Var = this.G0;
        SparseArray sparseArray = (SparseArray) fv6Var.f(j);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            fv6Var.k(j, sparseArray);
            this.H0++;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((vh7) sparseArray.valueAt(i2)).v0 = false;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        int size2 = arrayList.size();
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        for (int i4 = 0; i4 < size2; i4++) {
            vh7 vh7Var = (vh7) arrayList.get(i4);
            if (vh7Var.D == 17) {
                TLRPC.MessageMedia messageMedia = vh7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia).poll;
                    if (!poll.closed && (i = poll.close_date) != 0) {
                        if (i <= currentTime) {
                            z = true;
                        } else {
                            i3 = Math.min(i3, i - currentTime);
                        }
                    }
                    int i1 = vh7Var.i1();
                    vh7 vh7Var2 = (vh7) sparseArray.get(i1);
                    if (vh7Var2 != null) {
                        vh7Var2.v0 = true;
                    } else {
                        sparseArray.put(i1, vh7Var);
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

    public final void i0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2) {
        U(-chat.id, user != null ? user.id : chat2 != null ? chat2.id : 0L);
    }

    public final wg2 i1(long j, boolean z, qe6 qe6Var) {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.ChatFull P0 = P0(j);
        if (P0 == null || (inputGroupCall = P0.call) == null) {
            return null;
        }
        wg2 wg2Var = (wg2) this.i1.f(inputGroupCall.id);
        if (wg2Var == null && z) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.r1;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                if (P0.call != null) {
                    agd agdVar = new agd();
                    agdVar.call = P0.call;
                    agdVar.limit = 20;
                    getConnectionsManager().sendRequest(agdVar, new zl7((Object) this, j, (Object) qe6Var, (byte) 11));
                }
            }
        }
        if (wg2Var == null || !(wg2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
            return wg2Var;
        }
        return null;
    }

    public final void i3(int i, int i2, int i3, boolean z, il7 il7Var) {
        long j;
        TLRPC.InputPeer tL_inputPeerChat;
        fv6 fv6Var;
        int m;
        SparseBooleanArray sparseBooleanArray = this.Y1;
        if (sparseBooleanArray.get(i) || this.j2) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i4 = e38.r;
        getNotificationCenter().k(i4, new Object[0]);
        if (a41.a) {
            StringBuilder p = sw2.p("folderId = ", i, " load cacheOffset = ", i2, " count = ");
            p.append(i3);
            p.append(" cache = ");
            p.append(z);
            mk4.b(p.toString());
        }
        long[] jArr = null;
        if (z) {
            at7 messagesStorage = getMessagesStorage();
            int i5 = i2 == 0 ? 0 : this.X1.get(i, 0);
            boolean z2 = i == 0 && i2 == 0;
            if (z2 && (m = (fv6Var = messagesStorage.getMediaDataController().x1).m()) > 0) {
                jArr = new long[m];
                for (int i6 = 0; i6 < m; i6++) {
                    if (((fv6) fv6Var.n(i6)).f(0L) != null) {
                        jArr[i6] = fv6Var.j(i6);
                    }
                }
            }
            messagesStorage.a.b(new yq7(messagesStorage, i, i5, i3, jArr, z2));
            return;
        }
        y5d y5dVar = new y5d();
        y5dVar.limit = i3;
        y5dVar.exclude_pinned = true;
        if (i != 0) {
            y5dVar.flags |= 2;
            y5dVar.folder_id = i;
        }
        long[] g = getUserConfig().g(i);
        long j2 = g[0];
        if (j2 == -1) {
            ArrayList Y0 = Y0(i);
            int size = Y0.size() - 1;
            while (true) {
                if (size < 0) {
                    y5dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    break;
                }
                TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(size);
                if (!dialog.pinned && !dm3.B(dialog.id) && dialog.top_message > 0) {
                    ArrayList arrayList = (ArrayList) this.X.f(dialog.id);
                    vh7 vh7Var = null;
                    if (arrayList != null) {
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            vh7 vh7Var2 = (vh7) arrayList.get(i7);
                            if (vh7Var2 != null && (vh7Var == null || vh7Var2.i1() > vh7Var.i1())) {
                                vh7Var = (vh7) arrayList.get(i7);
                            }
                        }
                    }
                    if (vh7Var != null && vh7Var.i1() > 0) {
                        TLRPC.Message message = vh7Var.k;
                        y5dVar.offset_date = message.date;
                        y5dVar.offset_id = message.id;
                        TLRPC.Peer peer = message.peer_id;
                        long j3 = peer.channel_id;
                        if (j3 == 0) {
                            j3 = peer.chat_id;
                            if (j3 == 0) {
                                j = peer.user_id;
                                y5dVar.offset_peer = n1(j);
                            }
                        }
                        j = -j3;
                        y5dVar.offset_peer = n1(j);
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
            y5dVar.offset_id = i8;
            y5dVar.offset_date = (int) g[1];
            if (i8 == 0) {
                y5dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                if (g[4] != 0) {
                    tL_inputPeerChat = new TLRPC.TL_inputPeerChannel();
                    y5dVar.offset_peer = tL_inputPeerChat;
                    tL_inputPeerChat.channel_id = g[4];
                } else if (g[2] != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    y5dVar.offset_peer = tL_inputPeerUser;
                    tL_inputPeerUser.user_id = g[2];
                    tL_inputPeerChat = tL_inputPeerUser;
                } else {
                    tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    y5dVar.offset_peer = tL_inputPeerChat;
                    tL_inputPeerChat.chat_id = g[3];
                }
                tL_inputPeerChat.access_hash = g[5];
            }
        }
        getConnectionsManager().sendRequest(y5dVar, new wm7(this, i, i3, il7Var, (byte) 0));
    }

    public final void i4(TLRPC.ChatFull chatFull) {
        this.h1.k(chatFull.id, chatFull);
        this.o4.O(-chatFull.id);
    }

    public final void i5(boolean z) {
        if (this.V3 != z) {
            SharedPreferences.Editor edit = this.d4.edit();
            this.V3 = z;
            edit.putBoolean("savedViewAsChats", z).apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(final long j, final TLRPC.User user, int i, String str, final e eVar, final boolean z, final Runnable runnable, final wp7 wp7Var, final qhe qheVar, boolean z2) {
        final boolean z3;
        l3d l3dVar;
        if (user == null) {
            if (wp7Var != null) {
                wp7Var.b(null);
            }
            if (qheVar != null) {
                qheVar.a(null);
                return;
            }
            return;
        }
        final TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean T = yg2.T(O0);
        final boolean z4 = T && O0.megagroup;
        final TLRPC.InputUser u1 = u1(user);
        if (str != null && (!T || z4)) {
            qbd qbdVar = new qbd();
            qbdVar.bot = u1;
            if (T) {
                qbdVar.peer = n1(-j);
            } else {
                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                qbdVar.peer = tL_inputPeerChat;
                tL_inputPeerChat.chat_id = j;
            }
            qbdVar.start_param = str;
            qbdVar.random_id = Utilities.b.nextLong();
            z3 = z2;
            l3dVar = qbdVar;
        } else if (!T) {
            z3 = z2;
            l3d l3dVar2 = new l3d();
            l3dVar2.chat_id = j;
            l3dVar2.fwd_limit = i;
            l3dVar2.user_id = u1;
            l3dVar = l3dVar2;
        } else if (u1 instanceof TLRPC.TL_inputUserSelf) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.n;
            if (arrayList.contains(valueOf)) {
                if (wp7Var != null) {
                    wp7Var.b(null);
                    return;
                }
                return;
            } else {
                zyc zycVar = new zyc();
                zycVar.channel = j1(j);
                z3 = z2;
                zycVar.for_news = z3;
                arrayList.add(Long.valueOf(j));
                l3dVar = zycVar;
            }
        } else {
            z3 = z2;
            yyc yycVar = new yyc();
            yycVar.channel = j1(j);
            yycVar.users.add(u1);
            l3dVar = yycVar;
        }
        final l3d l3dVar3 = l3dVar;
        getConnectionsManager().sendRequest(l3dVar3, new RequestDelegate() { // from class: fm7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                TLRPC.Updates updates;
                boolean z6;
                TLRPC.User user2;
                kq7 kq7Var;
                e eVar2;
                kq7 kq7Var2 = kq7.this;
                boolean z7 = T;
                TLRPC.InputUser inputUser = u1;
                long j2 = j;
                if (z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    an.h3(new bl7(kq7Var2, j2, (byte) 10));
                }
                qhe qheVar2 = qheVar;
                Runnable runnable2 = runnable;
                TLRPC.User user3 = user;
                if (tL_error != null) {
                    if ("JOIN_GUARD_TIMEOUT".equals(tL_error.text)) {
                        an.h3(new xd7(qheVar2, runnable2, (byte) 21));
                        return;
                    }
                    if ("PRIVACY_PREMIUM_REQUIRED".equals(tL_error.text)) {
                        kmc kmcVar = new kmc();
                        kmcVar.updates = new TLRPC.TL_updates();
                        a6c a6cVar = new a6c();
                        a6cVar.user_id = user3.id;
                        a6cVar.premium_would_allow_invite = true;
                        a6cVar.premium_required_for_pm = true;
                        kmcVar.missing_invitees.add(a6cVar);
                        an.h3(new sn7(kq7Var2, qheVar2, kmcVar, j2, (byte) 0));
                        return;
                    }
                    an.h3(new eq0(qheVar2, (byte) 10));
                    if ("USER_ALREADY_PARTICIPANT".equals(tL_error.text) && z) {
                        if (runnable2 != null) {
                            an.h3(runnable2);
                            return;
                        }
                        return;
                    }
                    wp7 wp7Var2 = wp7Var;
                    e eVar3 = eVar;
                    TLMethod tLMethod = l3dVar3;
                    boolean z8 = z4;
                    if (wp7Var2 != null) {
                        g47 g47Var = new g47(kq7Var2, wp7Var2, tL_error, eVar3, tLMethod, z7, z8);
                        kq7Var = kq7Var2;
                        eVar2 = eVar3;
                        an.h3(g47Var);
                    } else {
                        kq7Var = kq7Var2;
                        eVar2 = eVar3;
                    }
                    an.h3(new tn7(kq7Var, wp7Var2, tL_error, eVar2, tLMethod, z7, z8, inputUser, (byte) 0));
                    return;
                }
                kmc kmcVar2 = null;
                if (tLObject instanceof elc) {
                    updates = ((elc) tLObject).updates;
                } else {
                    if (tLObject instanceof flc) {
                        an.h3(new zi2(kq7Var2, (flc) tLObject, j2, (byte) 3));
                        return;
                    }
                    if (tLObject instanceof kmc) {
                        kmcVar2 = (kmc) tLObject;
                        updates = kmcVar2.updates;
                    } else {
                        if (!(tLObject instanceof TLRPC.Updates)) {
                            mk4.d("unexpected " + tLObject + " in addUserToChat");
                            an.h3(new eq0(qheVar2, (byte) 11));
                            return;
                        }
                        updates = (TLRPC.Updates) tLObject;
                    }
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= updates.updates.size()) {
                        z6 = false;
                        break;
                    }
                    x9c x9cVar = updates.updates.get(i2);
                    if ((x9cVar instanceof bdc) && (((bdc) x9cVar).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                        z6 = true;
                        break;
                    }
                    i2++;
                }
                kq7Var2.f4(updates, false);
                if (kmcVar2 != null && !kmcVar2.missing_invitees.isEmpty()) {
                    an.h3(new un7((Object) kq7Var2, (Object) updates, (Object) qheVar2, (Object) kmcVar2, j2, (byte) 0));
                    return;
                }
                TLRPC.Updates updates2 = updates;
                if (z7) {
                    if (!z3 && !z6 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                        kq7Var2.C0(j2, true);
                    }
                    an.i3(new bl7(kq7Var2, j2, (byte) 13), 1000L);
                }
                if (z7 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    an.h3(new bl7(kq7Var2, j2, (byte) 11));
                    user2 = user3;
                    kq7Var2.getMessagesStorage().X1(-j2, j2, new ArrayList(), null);
                } else {
                    user2 = user3;
                }
                if (runnable2 != null) {
                    an.h3(new rn7(kq7Var2, updates2, runnable2, (byte) 0));
                }
                if (qheVar2 != null) {
                    an.h3(new eq0(qheVar2, (byte) 9));
                }
                if (zfe.D(user2) && !yg2.V(O0) && z6) {
                    an.h3(new bl7(kq7Var2, j2, (byte) 12));
                }
            }
        });
    }

    public final void j0(TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, int i) {
        long j = user != null ? user.id : chat2 != null ? chat2.id : 0L;
        if (i == 0) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new er7(messagesStorage, -chat.id, j, (byte) 3));
        }
        fyc fycVar = new fyc();
        fycVar.channel = k1(chat);
        fycVar.participant = user != null ? r1(user) : p1(chat2);
        getConnectionsManager().sendRequest(fycVar, new rw0((Object) this, (Object) chat, (Object) user, (Object) chat2, (byte) 11));
    }

    public final TLRPC.InputChannel j1(long j) {
        return k1(O0(Long.valueOf(j)));
    }

    public final void j2(long j, TLRPC.User user, TLRPC.Chat chat) {
        if (user == null && chat == null) {
            return;
        }
        SharedPreferences.Editor edit = this.c4.edit();
        edit.putInt("dialog_bar_vis3" + j, 3);
        edit.remove("dialog_bar_invite" + j);
        edit.commit();
        if (dm3.B(j)) {
            return;
        }
        w8d w8dVar = new w8d();
        if (user != null) {
            w8dVar.peer = n1(user.id);
        } else {
            w8dVar.peer = n1(-chat.id);
        }
        getConnectionsManager().sendRequest(w8dVar, new cj2((byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.V.get(java.lang.Long.valueOf(r2)) == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j3(final int i, final long j, boolean z) {
        s6d s6dVar;
        boolean z2 = this.u1.get(j, 0L) > 0;
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.q1;
        if (hashSet.contains(valueOf)) {
            return;
        }
        if (z || !z2) {
            hashSet.add(Long.valueOf(j));
            final long j2 = -j;
            final TLRPC.Chat O0 = O0(Long.valueOf(j));
            if (yg2.T(O0)) {
                syc sycVar = new syc();
                sycVar.channel = k1(O0);
                f3(j, !z2);
                s6dVar = sycVar;
            } else {
                s6d s6dVar2 = new s6d();
                s6dVar2.chat_id = j;
                if (this.U.get(Long.valueOf(j2)) != null) {
                    s6dVar = s6dVar2;
                }
                t4(null, j2);
                s6dVar = s6dVar2;
            }
            int sendRequest = getConnectionsManager().sendRequest(s6dVar, new RequestDelegate() { // from class: go7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    kq7 kq7Var = kq7.this;
                    ConcurrentHashMap concurrentHashMap = kq7Var.V;
                    ConcurrentHashMap concurrentHashMap2 = kq7Var.U;
                    long j3 = j;
                    if (tL_error != null) {
                        an.h3(new nm7(kq7Var, tL_error, j3, (byte) 1));
                        return;
                    }
                    blc blcVar = (blc) tLObject;
                    kq7Var.getMessagesStorage().r1(blcVar.users, blcVar.chats, true, true);
                    kq7Var.getMessagesStorage().T1(blcVar.full_chat, false);
                    npb S1 = kq7Var.S1();
                    TL_stories.PeerStories peerStories = blcVar.full_chat.stories;
                    long j4 = j2;
                    S1.p0(j4, peerStories);
                    fj2.e(kq7Var.currentAccount).p(-j3, blcVar.full_chat.wallpaper);
                    if (yg2.T(O0)) {
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            num = Integer.valueOf(kq7Var.getMessagesStorage().V(j4, false));
                        }
                        concurrentHashMap2.put(Long.valueOf(j4), Integer.valueOf(Math.max(blcVar.full_chat.read_inbox_max_id, num.intValue())));
                        if (blcVar.full_chat.read_inbox_max_id > num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            eec eecVar = new eec();
                            eecVar.channel_id = j3;
                            TLRPC.ChatFull chatFull = blcVar.full_chat;
                            eecVar.max_id = chatFull.read_inbox_max_id;
                            eecVar.still_unread_count = chatFull.unread_count;
                            arrayList.add(eecVar);
                            kq7Var.e4(arrayList, null, null, false, 0);
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(kq7Var.getMessagesStorage().V(j4, true));
                        }
                        concurrentHashMap.put(Long.valueOf(j4), Integer.valueOf(Math.max(blcVar.full_chat.read_outbox_max_id, num2.intValue())));
                        if (blcVar.full_chat.read_outbox_max_id > num2.intValue()) {
                            ArrayList arrayList2 = new ArrayList();
                            fec fecVar = new fec();
                            fecVar.channel_id = j3;
                            fecVar.max_id = blcVar.full_chat.read_outbox_max_id;
                            arrayList2.add(fecVar);
                            kq7Var.e4(arrayList2, null, null, false, 0);
                        }
                    }
                    an.h3(new kg2(kq7Var, j3, blcVar, i, j4));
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
            h4((TLRPC.Chat) arrayList.get(i), z);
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

    public final void k(long j, TLRPC.User user, String str, e eVar, boolean z, Runnable runnable, wp7 wp7Var) {
        j(j, user, 0, str, eVar, z, runnable, wp7Var, null, false);
    }

    public final void k0(TLRPC.TL_inputPhoto tL_inputPhoto) {
        TLRPC.Photo photo;
        long e = getUserConfig().e();
        if (tL_inputPhoto != null) {
            chd chdVar = new chd();
            chdVar.id = new ArrayList<>();
            chdVar.id.add(tL_inputPhoto);
            W0(e).e(tL_inputPhoto.id);
            getConnectionsManager().sendRequest(chdVar, null);
            return;
        }
        tp7 W0 = W0(e);
        ArrayList arrayList = W0.b;
        if (arrayList.size() > 0 && (photo = (TLRPC.Photo) arrayList.get(0)) != null) {
            W0.e(photo.id);
        }
        ehd ehdVar = new ehd();
        ehdVar.id = new TLRPC.TL_inputPhotoEmpty();
        TLRPC.User b2 = b2(Long.valueOf(getUserConfig().e()));
        if (b2 == null) {
            b2 = getUserConfig().f();
        }
        if (b2 == null) {
            return;
        }
        if (b2.photo != null) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new er7(messagesStorage, b2.id, b2.photo.photo_id, (byte) 0));
        }
        getNotificationCenter().k(e38.l0, new Object[0]);
        getNotificationCenter().k(2, Integer.valueOf(A5));
        getConnectionsManager().sendRequest(ehdVar, new el7(this, e, (byte) 5));
    }

    public final void k2() {
        if (this.v2 == null) {
            return;
        }
        c3d c3dVar = new c3d();
        c3dVar.peer = n1(this.v2.id);
        getConnectionsManager().sendRequest(c3dVar, new cj2((byte) 0));
        Utilities.d.b(new sl7(this, (byte) 29));
        B4();
    }

    public final void k3(TLRPC.User user, int i, boolean z, qhe qheVar) {
        if (user != null) {
            HashSet hashSet = this.m1;
            if (qheVar == null) {
                if (hashSet.contains(Long.valueOf(user.id))) {
                    return;
                }
                if (!z && this.n1.get(user.id) > 0) {
                    return;
                }
            }
            hashSet.add(Long.valueOf(user.id));
            rjd rjdVar = new rjd();
            rjdVar.id = u1(user);
            long j = user.id;
            if (this.U.get(Long.valueOf(j)) == null || this.V.get(Long.valueOf(j)) == null) {
                t4(null, j);
            }
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(rjdVar, new ap7(this, user, j, qheVar, i)), i);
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

    public final void k5(final long j, final TLRPC.User user, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, final boolean z, final e eVar, boolean z2, boolean z3, String str2, final Runnable runnable, final wp7 wp7Var) {
        if (user == null || tL_chatAdminRights == null) {
            return;
        }
        final TLRPC.Chat O0 = O0(Long.valueOf(j));
        final boolean Y = yg2.Y(O0);
        if (yg2.T(O0)) {
            final gyc gycVar = new gyc();
            gycVar.channel = k1(O0);
            gycVar.user_id = u1(user);
            gycVar.admin_rights = tL_chatAdminRights;
            if (!TextUtils.isEmpty(str)) {
                gycVar.rank = str;
            }
            RequestDelegate requestDelegate = new RequestDelegate() { // from class: on7
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    kq7 kq7Var = kq7.this;
                    if (tL_error == null) {
                        kq7Var.f4((TLRPC.Updates) tLObject, false);
                        an.i3(new zn7(kq7Var, j, runnable, (byte) 1), 1000L);
                        return;
                    }
                    boolean equals = "USER_PRIVACY_RESTRICTED".equals(tL_error.text);
                    wp7 wp7Var2 = wp7Var;
                    if (equals) {
                        TLRPC.Chat chat = O0;
                        if (!yg2.Y(chat) && yg2.y(3, chat)) {
                            an.h3(new yn7((a38) kq7Var, (Object) user, (Object) chat, (Object) wp7Var2, tL_error, (byte) 1));
                            return;
                        }
                    }
                    an.h3(new co7(kq7Var, tL_error, eVar, gycVar, z, Y));
                    if (wp7Var2 != null) {
                        an.h3(new ao7(wp7Var2, tL_error, (byte) 1));
                    }
                }
            };
            if (user.bot || !z2) {
                getConnectionsManager().sendRequest(gycVar, requestDelegate);
                return;
            } else {
                k(j, user, str2, eVar, true, new rt6((Object) this, (Object) gycVar, (Object) requestDelegate, (byte) 28), wp7Var);
                return;
            }
        }
        s4d s4dVar = new s4d();
        s4dVar.chat_id = j;
        s4dVar.user_id = u1(user);
        boolean z4 = z3 || tL_chatAdminRights.change_info || tL_chatAdminRights.delete_messages || tL_chatAdminRights.ban_users || tL_chatAdminRights.invite_users || tL_chatAdminRights.pin_messages || tL_chatAdminRights.add_admins || tL_chatAdminRights.manage_call;
        s4dVar.is_admin = z4;
        wn3 wn3Var = new wn3(this, j, runnable, eVar, s4dVar, wp7Var);
        if (z4 || z2 || !TextUtils.isEmpty(str2)) {
            k(j, user, str2, eVar, true, new rt6((Object) this, (Object) s4dVar, (Object) wn3Var, (byte) 29), wp7Var);
        } else {
            getConnectionsManager().sendRequest(s4dVar, wn3Var);
        }
    }

    public final void l(TLRPC.Chat chat, e eVar, ArrayList arrayList, int i, gy2 gy2Var, gy2 gy2Var2, m98 m98Var) {
        int size = arrayList.size();
        int[] iArr = {0};
        kmc kmcVar = new kmc();
        kmcVar.updates = new TLRPC.TL_updates();
        TLRPC.Chat chat2 = chat;
        long j = chat2.id;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            j(j, user, i, null, eVar, false, new xd7(gy2Var, user, (byte) 25), new tt6(gy2Var2, user, (byte) 13), new mm7(this, kmcVar, iArr, size, chat2, m98Var), false);
            p4(user, false, false);
            chat2 = chat;
        }
    }

    public final void l2(nrd nrdVar, mrd mrdVar, boolean z) {
        TLRPC.TL_theme tL_theme;
        String str;
        if (mrdVar != null) {
            tL_theme = mrdVar.r;
            str = mrdVar.o;
        } else {
            tL_theme = nrdVar.J;
            str = nrdVar.e;
        }
        byte b = 0;
        boolean z2 = mrdVar == null && nrdVar.h;
        boolean z3 = mrdVar != null ? mrdVar.q : nrdVar.n;
        etc etcVar = new etc();
        etcVar.dark = z;
        if (tL_theme != null) {
            etcVar.format = "android";
            i5c i5cVar = new i5c();
            i5cVar.id = tL_theme.id;
            i5cVar.access_hash = tL_theme.access_hash;
            etcVar.theme = i5cVar;
        }
        getConnectionsManager().sendRequest(etcVar, new cj2(b));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ftc ftcVar = new ftc();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        tL_inputWallPaperSlug.slug = str;
        ftcVar.wallpaper = tL_inputWallPaperSlug;
        TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
        ftcVar.settings = tL_wallPaperSettings;
        tL_wallPaperSettings.blur = z2;
        tL_wallPaperSettings.motion = z3;
        getConnectionsManager().sendRequest(ftcVar, new cj2(b));
    }

    public final void l3(long j, long j2, boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, int i6, int i7, long j3, int i8, int i9, boolean z3) {
        m3(j, j2, z, i, i2, i3, z2, i4, i5, i6, 0, i7, j3, i9, j3 != 0 ? i8 : 0, 0, 0, false, 0, true, true, z3, null, 0L);
    }

    public final void l4(long j, TLRPC.DraftMessage draftMessage) {
        fv6 fv6Var = this.W;
        if (fv6Var.h(j) < 0) {
            if (!yg2.o0(this.currentAccount, j) || yg2.z(this.currentAccount, 24, j)) {
                q57 mediaDataController = getMediaDataController();
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                if (size > 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(size - 1);
                    if (draftMessage.date < dm3.i(dialog, mediaDataController.U(dialog.id, 0L))) {
                        return;
                    }
                }
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = j;
                tL_dialog.draft = draftMessage;
                tL_dialog.folder_id = ((Integer) mediaDataController.w1.g(j, 0)).intValue();
                tL_dialog.flags = (j >= 0 || !yg2.T(O0(Long.valueOf(-j)))) ? 0 : 1;
                fv6Var.k(j, tL_dialog);
                arrayList.add(tL_dialog);
                o5(null);
            }
        }
    }

    public final void l5(TL_account.TL_webBrowserSettings tL_webBrowserSettings) {
        this.w5 = tL_webBrowserSettings;
        int i = this.currentAccount;
        long j = tL_webBrowserSettings.hash;
        this.x5.g(i, null, tL_webBrowserSettings);
        getNotificationCenter().k(e38.a6, new Object[0]);
    }

    public final void m(String str, boolean z) {
        ruc rucVar = new ruc();
        rucVar.flags |= 1;
        rucVar.open_external_browser = z;
        rucVar.url = str;
        getConnectionsManager().sendRequestTyped(rucVar, new ol7(this, (byte) 3));
    }

    public final boolean m0() {
        int i = 0;
        while (true) {
            qp7[] qp7VarArr = this.Q;
            if (i >= qp7VarArr.length) {
                return p2();
            }
            if (w0(qp7VarArr[i])) {
                return true;
            }
            i++;
        }
    }

    public final void m2(int i) {
        this.i0.remove(i);
        getNotificationCenter().k(e38.I5, Integer.valueOf(i));
    }

    public final void m3(final long j, final long j2, final boolean z, final int i, final int i2, final int i3, boolean z2, final int i4, final int i5, final int i6, final int i7, final int i8, final long j3, final int i9, final int i10, final int i11, final int i12, final boolean z3, final int i13, boolean z4, final boolean z6, final boolean z7, uwd uwdVar, long j4) {
        int i14;
        uwd uwdVar2;
        TLRPC.TL_forumTopic g;
        if (a41.a) {
            StringBuilder o = g19.o(j, "load messages in chat ", " topic_id ");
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
            mk4.b(o.toString());
        } else {
            i14 = i4;
        }
        if (a41.a && uwdVar == null && i8 == 0) {
            uwdVar2 = new uwd("MessageLoaderLogger dialogId=" + j + " index=" + i9 + " count=" + i);
        } else {
            uwdVar2 = uwdVar;
        }
        if ((j3 == 0 || z7 || i8 == 8 || i8 == 3 || i8 == 5 || i8 == 9) && i8 != 2 && (z2 || dm3.B(j))) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.a.b(new kr7(messagesStorage, uwd.d(uwdVar2, "MessagesStorage.getMessages: storageQueue.postRunnable"), uwdVar2, j, j2, i, i2, i3, i14, i5, i6, i8, j3, i9, z6, z7));
            return;
        }
        uwd uwdVar3 = uwdVar2;
        TLRPC.Chat O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
        if (i8 == 9) {
            w1d w1dVar = new w1d();
            w1dVar.peer = n1(j);
            w1dVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequestTyped(w1dVar, new jhe() { // from class: qm7
                @Override // jhe
                public final void a(Object obj, Object obj2) {
                    qjc qjcVar = (qjc) obj;
                    if (qjcVar == null || (qjcVar instanceof sjc)) {
                        return;
                    }
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    ArrayList<TL_ephemeral.EphemeralMessage> arrayList = qjcVar.messages;
                    int size = arrayList.size();
                    int i15 = 0;
                    while (i15 < size) {
                        TL_ephemeral.EphemeralMessage ephemeralMessage = arrayList.get(i15);
                        i15++;
                        tL_messages_messages.messages.add(kb4.b(ephemeralMessage));
                    }
                    kq7.this.b4(tL_messages_messages, tL_messages_messages.messages.size(), j, j2, i, i2, i3, false, i5, i10, i7, i11, i12, i6, false, i8, j3, i9, z3, i13, z6, z7, null);
                }
            }), i5);
            return;
        }
        if (i8 == 5) {
            r7d r7dVar = new r7d();
            r7dVar.shortcut_id = (int) j3;
            r7dVar.hash = j4;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(r7dVar, new rm7(this, j, j2, i, i2, i3, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
            return;
        }
        if (j3 == 0) {
            if (i8 == 2) {
                return;
            }
            if (i8 == 1) {
                c8d c8dVar = new c8d();
                c8dVar.peer = n1(j);
                c8dVar.hash = j4;
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(c8dVar, new rm7(this, i2, i3, j, j2, i, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7)), i5);
                return;
            }
            boolean z8 = this.K4.contains(Integer.valueOf(i5)) && this.W.f(j) == null;
            if (!yg2.p0(O0) && z4 && !z8 && ((i6 == 3 || i6 == 2) && i7 == 0)) {
                final k7d k7dVar = new k7d();
                TLRPC.InputPeer n1 = n1(j);
                i4c i4cVar = new i4c();
                i4cVar.peer = n1;
                k7dVar.peers.add(i4cVar);
                getConnectionsManager().sendRequest(k7dVar, new RequestDelegate() { // from class: tm7
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        kq7 kq7Var = kq7.this;
                        int i15 = i5;
                        if (tLObject == null) {
                            an.h3(new wg6(kq7Var, i15, k7dVar, tL_error, (byte) 9));
                            return;
                        }
                        TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                        if (tL_messages_peerDialogs.dialogs.isEmpty()) {
                            return;
                        }
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(0);
                        if (dialog.top_message != 0) {
                            TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                            tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                            tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                            tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                            tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                            kq7Var.getMessagesStorage().i1(tL_messages_dialogs, 2);
                        }
                        kq7Var.m3(j, j2, z, i, i2, i3, false, i4, i15, i6, dialog.top_message, 0, j3, i9, i10, dialog.unread_count, i12, z3, dialog.unread_mentions_count, false, z6, z7, null, 0L);
                    }
                });
                return;
            }
            u6d u6dVar = new u6d();
            u6dVar.peer = n1(j);
            if (i6 == 4) {
                u6dVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                u6dVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                u6dVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                u6dVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && yg2.T(O0)) {
                u6dVar.add_offset = -1;
                u6dVar.limit++;
            }
            u6dVar.limit = i;
            u6dVar.offset_id = i2;
            u6dVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(u6dVar, new sm7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, u6dVar, (byte) 2)), i5);
            return;
        }
        if (i8 == 3 || yg2.p0(O0)) {
            a8d a8dVar = new a8d();
            a8dVar.peer = n1(j3);
            if (yg2.p0(O0)) {
                a8dVar.parent_peer = n1(j);
            }
            if (i6 == 4) {
                a8dVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                a8dVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                a8dVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                a8dVar.add_offset = (-i) + 6;
            } else if (j < 0 && i2 != 0 && yg2.T(O0)) {
                a8dVar.add_offset = -1;
                a8dVar.limit++;
            }
            a8dVar.limit = i;
            a8dVar.offset_id = i2;
            a8dVar.offset_date = i3;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(a8dVar, new sm7(this, j, i, i2, i3, j2, i5, i10, i7, i11, i12, i6, i8, j3, i9, z3, i13, z6, z7, a8dVar, (byte) 0)), i5);
            return;
        }
        if (z4 && z7 && i6 == 2 && i7 == 0 && (g = this.m4.g(-j, j3)) != null) {
            m3(j, j2, z, i, i2, i3, false, i4, i5, i6, g.top_message, i8, j3, i9, i10, g.unread_count, i12, z3, g.unread_mentions_count, false, z6, z7, uwdVar3, 0L);
            return;
        }
        if (i8 == 0) {
            v7d v7dVar = new v7d();
            v7dVar.peer = n1(j);
            v7dVar.msg_id = (int) j3;
            v7dVar.offset_date = i3;
            if (i6 == 4) {
                v7dVar.add_offset = (-i) + 5;
            } else if (i6 == 3) {
                v7dVar.add_offset = (-i) / 2;
            } else if (i6 == 1) {
                v7dVar.add_offset = (-i) - 1;
            } else if (i6 == 2 && i2 != 0) {
                v7dVar.add_offset = (-i) + 10;
            } else if (j < 0 && i2 != 0 && yg2.T(O0)) {
                v7dVar.add_offset = -1;
                v7dVar.limit++;
            }
            v7dVar.limit = i;
            v7dVar.offset_id = i2;
            v7dVar.hash = j4;
            System.currentTimeMillis();
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(v7dVar, new sm7(this, i, i2, i3, i10, i6, j, j2, i5, i7, i11, i12, i8, j3, i9, z3, i13, z6, z7, v7dVar)), i5);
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog.peer != null && (dialog.notify_settings instanceof TLRPC.TL_peerNotifySettings)) {
                r58 r58Var = getNotificationsController().k0;
                r58Var.getClass();
                long F1 = vh7.F1(dialog.peer);
                if ((dialog.notify_settings.flags & 2) != 0) {
                    edit.putBoolean(qz6.m(F1, "silent_"), dialog.notify_settings.silent);
                } else {
                    edit.remove("silent_" + F1);
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(r58Var.a);
                TLRPC.PeerNotifySettings peerNotifySettings = dialog.notify_settings;
                if ((peerNotifySettings.flags & 4) == 0) {
                    edit.remove("notify2_" + F1);
                } else if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime()) {
                    edit.putInt("notify2_" + F1, 0);
                } else if (dialog.notify_settings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                    edit.putInt("notify2_" + F1, 2);
                    dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                } else {
                    edit.putInt("notify2_" + F1, 3);
                    edit.putInt(qz6.m(F1, "notifyuntil_"), dialog.notify_settings.mute_until);
                }
            }
        }
        edit.apply();
    }

    public final void n0(int i, long j, SparseArray sparseArray) {
        Utilities.d.b(new il7(this, i, (byte) 1));
        if (sparseArray != null) {
            an.h3(new zo6((Object) this, j, (Object) sparseArray, (byte) 4));
        }
    }

    public final TLRPC.InputPeer n1(long j) {
        if (j == getUserConfig().e()) {
            return new TLRPC.TL_inputPeerSelf();
        }
        if (j >= 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null && b2.access_hash == 0) {
                long j2 = b2.fromMessageDialogId;
                if (j2 != 0 && j2 != j && b2.fromMessageId != 0) {
                    TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
                    tL_inputPeerUserFromMessage.user_id = j;
                    tL_inputPeerUserFromMessage.peer = n1(b2.fromMessageDialogId);
                    tL_inputPeerUserFromMessage.msg_id = b2.fromMessageId;
                    return tL_inputPeerUserFromMessage;
                }
            }
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            tL_inputPeerUser.user_id = j;
            if (b2 != null) {
                tL_inputPeerUser.access_hash = b2.access_hash;
            }
            return tL_inputPeerUser;
        }
        long j3 = -j;
        TLRPC.Chat O0 = O0(Long.valueOf(j3));
        if (!yg2.T(O0)) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = j3;
            return tL_inputPeerChat;
        }
        if (O0 != null && O0.access_hash == 0) {
            long j4 = O0.fromMessageDialogId;
            if (j4 != 0 && j4 != j && O0.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = j3;
                tL_inputPeerChannelFromMessage.peer = n1(O0.fromMessageDialogId);
                tL_inputPeerChannelFromMessage.msg_id = O0.fromMessageId;
                return tL_inputPeerChannelFromMessage;
            }
        }
        TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
        tL_inputPeerChannel.channel_id = j3;
        tL_inputPeerChannel.access_hash = O0.access_hash;
        return tL_inputPeerChannel;
    }

    public final void n2() {
        this.k5 = null;
        this.j5 = 0L;
    }

    public final void n3(TLRPC.User user, TLRPC.Chat chat, boolean z) {
        long j;
        if (user != null) {
            j = user.id;
        } else if (chat == null) {
            return;
        } else {
            j = -chat.id;
        }
        fv6 fv6Var = this.p0;
        if (fv6Var.h(j) < 0) {
            if (a41.a) {
                mk4.b("request spam button for " + j);
            }
            int i = this.c4.getInt("dialog_bar_vis3" + j, 0);
            if (!z && (i == 1 || i == 3)) {
                if (a41.a) {
                    mk4.b("dialog bar already hidden for " + j);
                    return;
                }
                return;
            }
            fv6Var.k(j, Boolean.TRUE);
            l7d l7dVar = new l7d();
            if (user != null) {
                l7dVar.peer = n1(user.id);
            } else {
                l7dVar.peer = n1(-chat.id);
            }
            getConnectionsManager().sendRequest(l7dVar, new el7(this, j, (byte) 16));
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog instanceof TLRPC.TL_dialog) {
                TLRPC.Peer peer = dialog.peer;
                if (peer instanceof TLRPC.TL_peerUser) {
                    long j = peer.user_id;
                    if (v2(j) != dialog.spam) {
                        if (editor == null) {
                            editor = this.c4.edit();
                        }
                        k4(editor, j, dialog.spam);
                        if (dialog.spam) {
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
            an.h3(new sk7(this, arrayList2, (byte) 3));
        }
    }

    public final void o0(boolean z) {
        TLRPC.UserFull c2 = c2(getUserConfig().e());
        if (c2 != null) {
            c2.sponsored_enabled = false;
            getMessagesStorage().q2(c2, false);
            if (z) {
                puc pucVar = new puc();
                pucVar.enabled = false;
                getConnectionsManager().sendRequest(pucVar, null);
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
            m7d m7dVar = new m7d();
            m7dVar.folder_id = i;
            getConnectionsManager().sendRequest(m7dVar, new kl7(this, i, b));
        }
    }

    public final void o4(long j, wg2 wg2Var) {
        this.i1.k(wg2Var.b.id, wg2Var);
        this.j1.k(j, wg2Var);
        TLRPC.ChatFull P0 = P0(j);
        if (P0 != null) {
            P0.call = wg2Var.h(wg2Var.a);
        }
        getNotificationCenter().k(e38.x2, Long.valueOf(j), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
        j3(0, j, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x031c, code lost:
    
        if (r6 < r29.R) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04d6, code lost:
    
        if ((r3 > r19 ? yg2.v0(r2, w1(r2).b2(java.lang.Long.valueOf(r3))) : yg2.X(r2, w1(r2).O0(java.lang.Long.valueOf(-r3)))) == false) goto L271;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x048c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o5(fv6 fv6Var) {
        boolean z;
        TLRPC.EncryptedChat c1;
        TLRPC.Chat O0;
        ArrayList arrayList;
        TLRPC.EncryptedChat c12;
        TLRPC.User f;
        TLRPC.Dialog dialog;
        long j;
        long j2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.Chat chat;
        boolean z2;
        boolean z3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.Message message;
        int i;
        TLRPC.Chat O02;
        LongSparseIntArray longSparseIntArray;
        fv6 fv6Var2;
        LongSparseIntArray longSparseIntArray2;
        if (fv6Var == null && a.x) {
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
        fv6 fv6Var3 = this.W;
        LongSparseIntArray longSparseIntArray3 = this.P4;
        longSparseIntArray3.clear();
        LongSparseIntArray longSparseIntArray4 = this.Q4;
        longSparseIntArray4.clear();
        fv6 fv6Var4 = this.S4;
        fv6Var4.b();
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
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i2);
            if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                long j3 = dialog2.community_id;
                TLRPC.Chat O03 = O0(Long.valueOf(j3));
                if ((O03 == null || O03.collapsed_in_dialogs) && fv6Var4.f(j3) == null) {
                    fv6Var4.k(j3, dialog2);
                    i2++;
                } else {
                    arrayList2.remove(i2);
                    i2--;
                    size--;
                    i2++;
                }
            } else {
                long j4 = dialog2.id;
                if (j4 < 0) {
                    TLRPC.Chat O04 = O0(Long.valueOf(-j4));
                    if (yg2.Y(O04)) {
                        arrayList2.remove(i2);
                        i2--;
                        size--;
                    } else if (yg2.X(this.currentAccount, O04)) {
                        long j5 = O04.linked_community_id;
                        longSparseIntArray3.put(j5, Math.max(longSparseIntArray3.get(j5), dialog2.last_message_date));
                        longSparseIntArray4.put(j5, X0(dialog2) + longSparseIntArray4.get(j5));
                        if (dialog2.unread_mark) {
                            longSparseIntArray5.put(j5, 1);
                        }
                    }
                } else if (j4 > 0) {
                    TLRPC.User b2 = b2(Long.valueOf(j4));
                    if (yg2.v0(this.currentAccount, b2)) {
                        long j6 = b2.linked_community_id;
                        longSparseIntArray3.put(j6, Math.max(longSparseIntArray3.get(j6), dialog2.last_message_date));
                        longSparseIntArray4.put(j6, X0(dialog2) + longSparseIntArray4.get(j6));
                        if (dialog2.unread_mark) {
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
        TLRPC.TL_messages_dialogs tL_messages_dialogs = null;
        while (i3 < size2) {
            boolean z4 = z;
            long keyAt = longSparseIntArray3.keyAt(i3);
            int valueAt = longSparseIntArray3.valueAt(i3);
            long j8 = j7;
            int i4 = longSparseIntArray4.get(keyAt);
            boolean z6 = longSparseIntArray5.get(keyAt) > 0 ? z4 : false;
            LongSparseIntArray longSparseIntArray6 = longSparseIntArray3;
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) fv6Var4.f(keyAt);
            if (dialog3 != null) {
                dialog3.unread_count = i4;
                dialog3.last_message_date = valueAt;
                dialog3.unread_mark = z6;
                longSparseIntArray = longSparseIntArray4;
                fv6Var2 = fv6Var4;
                longSparseIntArray2 = longSparseIntArray5;
            } else {
                longSparseIntArray = longSparseIntArray4;
                long j9 = -keyAt;
                fv6Var2 = fv6Var4;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) fv6Var3.f(j9);
                longSparseIntArray2 = longSparseIntArray5;
                if (dialog4 instanceof TLRPC.TL_dialogCommunity) {
                    dialog4.unread_count = i4;
                    dialog4.last_message_date = valueAt;
                    dialog4.unread_mark = z6;
                    arrayList2.add(dialog4);
                } else {
                    TLRPC.TL_dialogCommunity tL_dialogCommunity = new TLRPC.TL_dialogCommunity();
                    tL_dialogCommunity.community_id = keyAt;
                    if (dialog4 != null) {
                        tL_dialogCommunity.pinned = dialog4.pinned;
                        tL_dialogCommunity.pinnedNum = dialog4.pinnedNum;
                        tL_dialogCommunity.notify_settings = dialog4.notify_settings;
                    } else {
                        tL_dialogCommunity.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                    tL_dialogCommunity.unread_mark = z6;
                    tL_dialogCommunity.last_message_date = valueAt;
                    tL_dialogCommunity.unread_count = i4;
                    dm3.w(tL_dialogCommunity);
                    fv6Var3.k(j9, tL_dialogCommunity);
                    arrayList2.add(tL_dialogCommunity);
                    if (dialog4 == null) {
                        if (tL_messages_dialogs == null) {
                            tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        }
                        tL_messages_dialogs.dialogs.add(tL_dialogCommunity);
                    }
                }
            }
            i3++;
            z = z4;
            j7 = j8;
            longSparseIntArray4 = longSparseIntArray;
            longSparseIntArray3 = longSparseIntArray6;
            longSparseIntArray5 = longSparseIntArray2;
            fv6Var4 = fv6Var2;
        }
        boolean z7 = z;
        long j10 = j7;
        if (tL_messages_dialogs != null) {
            getMessagesStorage().i1(tL_messages_dialogs, 2);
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
        qp7[] qp7VarArr = this.Q;
        if (qp7VarArr[0] != null || qp7VarArr[z7 ? 1 : 0] != null) {
            int i7 = 0;
            while (true) {
                qp7[] qp7VarArr2 = this.Q;
                if (i7 >= qp7VarArr2.length) {
                    break;
                }
                qp7 qp7Var = qp7VarArr2[i7];
                this.x4 = qp7Var;
                if (qp7Var != null) {
                    ArrayList arrayList5 = qp7Var.k;
                    ArrayList arrayList6 = qp7Var.l;
                    arrayList5.clear();
                    arrayList6.clear();
                    boolean w0 = w0(this.x4);
                    try {
                        Collections.sort(this.y, this.y4);
                    } catch (Exception e2) {
                        mk4.g(e2, z7);
                    }
                    int size3 = this.y.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.y.get(i8);
                        boolean z8 = dialog5 instanceof TLRPC.TL_dialogCommunity;
                        if ((dialog5 instanceof TLRPC.TL_dialog) || z8) {
                            long j11 = dialog5.id;
                            if (!z8 || (O0 = O0(Long.valueOf(-j11))) == null || O0.collapsed_in_dialogs) {
                                if (dm3.B(j11) && (c1 = c1(Integer.valueOf((int) (j11 & 4294967295L)))) != null) {
                                    j11 = c1.user_id;
                                }
                                if (this.x4.b(getAccountInstance(), j11, dialog5, w0 && E2(dialog5, j11))) {
                                    if (x(dialog5)) {
                                        arrayList6.add(dialog5);
                                    }
                                    arrayList5.add(dialog5);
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
        TLRPC.Dialog dialog6 = this.v2;
        if (dialog6 != null) {
            long j12 = dialog6.id;
            if (j12 < j10 && (O02 = O0(Long.valueOf(-j12))) != null && !O02.left) {
                this.w2 = false;
            }
        }
        int size4 = this.y.size();
        boolean z9 = false;
        int i9 = 0;
        while (i9 < size4) {
            TLRPC.Dialog dialog7 = (TLRPC.Dialog) this.y.get(i9);
            if (dialog7 instanceof TLRPC.TL_dialog) {
                ArrayList arrayList7 = (ArrayList) this.X.f(dialog7.id);
                if (arrayList7 != null) {
                    int i10 = Integer.MIN_VALUE;
                    for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                        vh7 vh7Var = (vh7) arrayList7.get(i11);
                        if (vh7Var != null && (message = vh7Var.k) != null && (i = message.date) > i10) {
                            i10 = i;
                        }
                    }
                    if (i10 > Integer.MIN_VALUE) {
                    }
                }
                if (!dm3.B(dialog7.id)) {
                    this.I.add(dialog7);
                    boolean x = dm3.x(dialog7);
                    long j13 = dialog7.id;
                    if (x) {
                        TLRPC.Chat O05 = O0(Long.valueOf(-j13));
                        if (O05 != null && ((z2 = O05.creator) || (((z3 = O05.megagroup) && (((tL_chatAdminRights3 = O05.admin_rights) != null && (tL_chatAdminRights3.post_messages || tL_chatAdminRights3.add_admins)) || (tL_chatBannedRights = O05.default_banned_rights) == null || !tL_chatBannedRights.invite_users)) || (!z3 && (tL_chatAdminRights2 = O05.admin_rights) != null && tL_chatAdminRights2.add_admins)))) {
                            if (!z2) {
                                boolean z10 = O05.megagroup;
                                TLRPC.TL_chatAdminRights tL_chatAdminRights4 = O05.admin_rights;
                                if (!z10 ? tL_chatAdminRights4 == null : tL_chatAdminRights4 == null) {
                                    this.J.add(dialog7);
                                }
                            }
                            if (O05.megagroup) {
                                this.L.add(dialog7);
                            } else {
                                this.K.add(dialog7);
                            }
                        }
                        if (O05 == null || !O05.megagroup) {
                            this.M.add(dialog7);
                        } else {
                            this.P.add(dialog7);
                        }
                    } else if (j13 < j10) {
                        if (fv6Var == null || (chat = (TLRPC.Chat) fv6Var.f(-j13)) == null || chat.migrated_to == null) {
                            TLRPC.Chat O06 = O0(Long.valueOf(-dialog7.id));
                            if (O06 != null && (((tL_chatAdminRights = O06.admin_rights) != null && (tL_chatAdminRights.add_admins || tL_chatAdminRights.invite_users)) || O06.creator)) {
                                if (O06.creator) {
                                    this.L.add(dialog7);
                                } else {
                                    this.J.add(dialog7);
                                }
                            }
                            this.P.add(dialog7);
                        } else {
                            this.y.remove(i9);
                            i9--;
                            size4--;
                        }
                    } else if (j13 != e) {
                        this.N.add(dialog7);
                        if (!zfe.A(dialog7.id) && dialog7.id != 489000) {
                            this.O.add(dialog7);
                        }
                    }
                }
                if (x(dialog7) && dialog7.folder_id == 0) {
                    long j14 = dialog7.id;
                    ArrayList arrayList8 = this.H;
                    if (j14 == e) {
                        arrayList8.add(0, dialog7);
                        z9 = true;
                    } else {
                        arrayList8.add(dialog7);
                    }
                }
                boolean z11 = z9;
                if (!H2(dialog7.id) && (X0(dialog7) != 0 || dialog7.unread_mark)) {
                    t2(dialog7.id, 0L, null);
                }
                dialog = this.v2;
                if (dialog == null && dialog7.id == dialog.id && this.w2) {
                    this.y.remove(i9);
                    i9--;
                    size4--;
                } else {
                    fv6 fv6Var5 = this.x;
                    j = dialog7.id;
                    if (j <= j10) {
                        TLRPC.User b22 = b2(Long.valueOf(j));
                        if (b22 != null) {
                            j2 = b22.linked_community_id;
                            if (j2 != j10) {
                                ArrayList arrayList9 = (ArrayList) fv6Var5.f(j2);
                                if (arrayList9 == null) {
                                    arrayList9 = qz6.r(fv6Var5, j2);
                                }
                                arrayList9.add(dialog7);
                                int i12 = this.currentAccount;
                                long j15 = dialog7.id;
                            }
                        }
                        d(-1, dialog7);
                    } else {
                        TLRPC.Chat O07 = O0(Long.valueOf(-j));
                        if (O07 != null) {
                            j2 = O07.linked_community_id;
                            if (j2 != j10) {
                            }
                        }
                        d(-1, dialog7);
                    }
                }
                z9 = z11;
            } else {
                if (dialog7 instanceof TLRPC.TL_dialogCommunity) {
                    TLRPC.Chat O08 = O0(Long.valueOf(-dialog7.id));
                    if (O08 != null && O08.collapsed_in_dialogs) {
                        this.H.add(dialog7);
                    }
                }
                boolean z112 = z9;
                if (!H2(dialog7.id)) {
                    t2(dialog7.id, 0L, null);
                }
                dialog = this.v2;
                if (dialog == null) {
                }
                fv6 fv6Var52 = this.x;
                j = dialog7.id;
                if (j <= j10) {
                }
                z9 = z112;
            }
            i9++;
        }
        TLRPC.Dialog dialog8 = this.v2;
        if (dialog8 != null && this.w2) {
            this.y.add(0, dialog8);
            d(-2, this.v2);
        }
        if (!z9 && (f = getUserConfig().f()) != null) {
            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
            tL_dialog.id = f.id;
            tL_dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_dialog.peer = tL_peerUser;
            tL_peerUser.user_id = f.id;
            this.H.add(0, tL_dialog);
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
            qp7[] qp7VarArr3 = this.Q;
            if (i15 >= qp7VarArr3.length) {
                break;
            }
            qp7 qp7Var2 = qp7VarArr3[i15];
            if (y2(qp7Var2)) {
                ArrayList arrayList10 = qp7Var2.k;
                for (int size5 = arrayList10.size() - 1; size5 >= 0; size5--) {
                    TLRPC.Dialog dialog9 = (TLRPC.Dialog) arrayList10.get(size5);
                    if (!w2(dialog9)) {
                        if (!E2(dialog9, (!dm3.B(dialog9.id) || (c12 = c1(Integer.valueOf((int) (dialog9.id & 4294967295L)))) == null) ? dialog9.id : c12.user_id)) {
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
            TLRPC.Dialog dialog10 = (TLRPC.Dialog) arrayList.get(i16);
            if ((dialog10 instanceof TLRPC.TL_dialogFolder) || w2(dialog10) || E2(dialog10, dialog10.id)) {
                this.w4.add(dialog10);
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
            ccc cccVar = (ccc) arrayList.get(i);
            int size2 = cccVar.folder_peers.size();
            for (int i2 = 0; i2 < size2; i2++) {
                j3c j3cVar = cccVar.folder_peers.get(i2);
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(dm3.n(j3cVar.peer));
                if (dialog != null) {
                    int i3 = dialog.folder_id;
                    int i4 = j3cVar.folder_id;
                    if (i3 != i4) {
                        dialog.pinned = false;
                        dialog.pinnedNum = 0;
                        dialog.folder_id = i4;
                        this.m0 = true;
                        B();
                    }
                }
            }
            getMessagesStorage().M1(((ccc) arrayList.get(i)).folder_peers, null, 0L, 0);
            i++;
            z = true;
        }
        return z;
    }

    public final void p0(long j, int i, long j2) {
        getMessagesStorage().v1(j);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new hs7(messagesStorage, arrayList, j2, (byte) 1));
    }

    public final boolean p2() {
        return this.L0.size() > 1 && this.u4.contains(0);
    }

    public final void p3(boolean z, f91 f91Var) {
        if (f91Var != null) {
            this.C4 = f91Var;
        }
        if (getUserConfig().o()) {
            if (z) {
                getUserConfig().T = false;
                getUserConfig().u(false);
            } else if (getUserConfig().T) {
                return;
            }
            getConnectionsManager().sendRequest(new asc((byte) 22), new ok7(this, (byte) 17));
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
    public final boolean p4(TLRPC.User user, boolean z, boolean z2) {
        boolean z3;
        TLRPC.User user2;
        ConcurrentHashMap concurrentHashMap;
        TLRPC.UserStatus userStatus;
        TLRPC.UserStatus userStatus2;
        long j;
        int i;
        String str;
        int i2;
        String str2;
        byte b = 0;
        if (user != null) {
            if (z) {
                long j2 = user.id;
                if (j2 / 1000 != 333 && j2 != 777000) {
                    z3 = true;
                    Long valueOf = Long.valueOf(user.id);
                    ConcurrentHashMap concurrentHashMap2 = this.d;
                    user2 = (TLRPC.User) concurrentHashMap2.get(valueOf);
                    if (user2 == user || z2) {
                        concurrentHashMap = this.e;
                        if (user2 != null && !TextUtils.isEmpty(user2.username)) {
                            concurrentHashMap.remove(user2.username.toLowerCase());
                        }
                        if (user2 != null && user2.usernames != null) {
                            for (i2 = 0; i2 < user2.usernames.size(); i2++) {
                                cgc cgcVar = user2.usernames.get(i2);
                                if (cgcVar != null && (str2 = cgcVar.username) != null) {
                                    concurrentHashMap.remove(str2.toLowerCase());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(user.username)) {
                            concurrentHashMap.put(user.username.toLowerCase(), user);
                        }
                        if (user.usernames != null) {
                            for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                                cgc cgcVar2 = user.usernames.get(i3);
                                if (cgcVar2 != null && (str = cgcVar2.username) != null && cgcVar2.active) {
                                    concurrentHashMap.put(str.toLowerCase(), user);
                                }
                            }
                        }
                        E5(user.id, user.emoji_status);
                        if (user2 != null && user2.access_hash == 0) {
                            j = user.fromMessageDialogId;
                            if (j != 0 && (i = user.fromMessageId) != 0) {
                                user2.fromMessageDialogId = j;
                                user2.fromMessageId = i;
                            }
                        }
                        if (!user.min) {
                            if (user2 == null) {
                                concurrentHashMap2.put(Long.valueOf(user.id), user);
                                return false;
                            }
                            if (!z3) {
                                e2().b(user2, user);
                                if (user.bot) {
                                    String str3 = user.username;
                                    if (str3 != null) {
                                        user2.username = str3;
                                        user2.flags |= 8;
                                    } else {
                                        user2.flags &= -9;
                                        user2.username = null;
                                    }
                                }
                                if (user.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null) {
                                        user2.photo = userProfilePhoto;
                                        user2.flags |= 32;
                                        return false;
                                    }
                                    user2.flags &= -33;
                                    user2.photo = null;
                                    return false;
                                }
                            }
                        } else if (!z3) {
                            concurrentHashMap2.put(Long.valueOf(user.id), user);
                            if (user.id == getUserConfig().e()) {
                                getUserConfig().v(user);
                                getUserConfig().u(true);
                            }
                            e2().b(user2, user);
                            if (user.bot) {
                                Long valueOf2 = Long.valueOf(user.id);
                                ConcurrentHashMap concurrentHashMap3 = this.o1;
                                Integer num = (Integer) concurrentHashMap3.get(valueOf2);
                                if (num != null && user.bot_info_version > num.intValue()) {
                                    concurrentHashMap3.put(Long.valueOf(user.id), Integer.valueOf(user.bot_info_version));
                                    an.h3(new mk7(this, user, b));
                                }
                            }
                            if (user2 != null && (userStatus = user.status) != null && (userStatus2 = user2.status) != null && userStatus.expires != userStatus2.expires) {
                                return true;
                            }
                        } else {
                            if (user2 == null) {
                                concurrentHashMap2.put(Long.valueOf(user.id), user);
                                return false;
                            }
                            if (user2.min) {
                                if (user2.bot) {
                                    String str4 = user2.username;
                                    if (str4 != null) {
                                        user.username = str4;
                                        user.flags |= 8;
                                    } else {
                                        user.flags &= -9;
                                        user.username = null;
                                    }
                                }
                                if (user2.apply_min_photo) {
                                    TLRPC.UserProfilePhoto userProfilePhoto2 = user2.photo;
                                    if (userProfilePhoto2 != null) {
                                        user.photo = userProfilePhoto2;
                                        user.flags |= 32;
                                    } else {
                                        user.flags &= -33;
                                        user.photo = null;
                                    }
                                }
                                concurrentHashMap2.put(Long.valueOf(user.id), user);
                            }
                        }
                    }
                }
            }
            z3 = false;
            Long valueOf3 = Long.valueOf(user.id);
            ConcurrentHashMap concurrentHashMap22 = this.d;
            user2 = (TLRPC.User) concurrentHashMap22.get(valueOf3);
            if (user2 == user) {
            }
            concurrentHashMap = this.e;
            if (user2 != null) {
                concurrentHashMap.remove(user2.username.toLowerCase());
            }
            if (user2 != null) {
                while (i2 < user2.usernames.size()) {
                }
            }
            if (!TextUtils.isEmpty(user.username)) {
            }
            if (user.usernames != null) {
            }
            E5(user.id, user.emoji_status);
            if (user2 != null) {
                j = user.fromMessageDialogId;
                if (j != 0) {
                    user2.fromMessageDialogId = j;
                    user2.fromMessageId = i;
                }
            }
            if (!user.min) {
            }
        }
        return false;
    }

    public final boolean p5() {
        return !this.r4.f3.f;
    }

    public final void q(ArrayList arrayList, ArrayList arrayList2, x6c x6cVar) {
        this.A3 = arrayList != null ? new HashSet(arrayList) : new HashSet();
        if (arrayList2 != null) {
            this.B3 = new HashSet(arrayList2);
        }
        this.C3 = x6cVar;
        getNotificationCenter().k(e38.u1, new Object[0]);
        SharedPreferences.Editor edit = this.d4.edit();
        edit.putStringSet("pendingSuggestions", this.A3);
        edit.putStringSet("dismissedSuggestions", this.B3);
        edit.apply();
    }

    public final TLRPC.InputPeer q1(TLRPC.Peer peer) {
        if (peer instanceof TLRPC.TL_peerChat) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            tL_inputPeerChat.chat_id = peer.chat_id;
            return tL_inputPeerChat;
        }
        if (!(peer instanceof TLRPC.TL_peerChannel)) {
            TLRPC.User b2 = b2(Long.valueOf(peer.user_id));
            if (b2 == null || b2.access_hash != 0 || b2.fromMessageDialogId == 0 || b2.fromMessageId == 0) {
                TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                tL_inputPeerUser.user_id = peer.user_id;
                if (b2 != null) {
                    tL_inputPeerUser.access_hash = b2.access_hash;
                }
                return tL_inputPeerUser;
            }
            TLRPC.TL_inputPeerUserFromMessage tL_inputPeerUserFromMessage = new TLRPC.TL_inputPeerUserFromMessage();
            tL_inputPeerUserFromMessage.user_id = peer.user_id;
            tL_inputPeerUserFromMessage.peer = n1(b2.fromMessageDialogId);
            tL_inputPeerUserFromMessage.msg_id = b2.fromMessageId;
            return tL_inputPeerUserFromMessage;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(peer.channel_id));
        if (O0 != null && O0.access_hash == 0) {
            long j = O0.fromMessageDialogId;
            if (j != 0 && j != peer.channel_id && O0.fromMessageId != 0) {
                TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
                tL_inputPeerChannelFromMessage.channel_id = peer.channel_id;
                tL_inputPeerChannelFromMessage.peer = n1(O0.fromMessageDialogId);
                tL_inputPeerChannelFromMessage.msg_id = O0.fromMessageId;
                return tL_inputPeerChannelFromMessage;
            }
        }
        TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
        tL_inputPeerChannel.channel_id = peer.channel_id;
        if (O0 != null) {
            tL_inputPeerChannel.access_hash = O0.access_hash;
        }
        return tL_inputPeerChannel;
    }

    public final boolean q2(TLRPC.Chat chat) {
        TLRPC.Chat O0;
        if (chat == null) {
            return false;
        }
        TLRPC.InputChannel inputChannel = chat.migrated_to;
        return (inputChannel == null || (O0 = O0(Long.valueOf(inputChannel.channel_id))) == null) ? chat.noforwards : O0.noforwards;
    }

    public final void q3() {
        if (this.P0) {
            return;
        }
        this.P0 = true;
        getConnectionsManager().sendRequest(new l8d(), new ok7(this, (byte) 26));
    }

    public final void q4(ArrayList arrayList, boolean z) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            if (p4((TLRPC.User) arrayList.get(i), z, false)) {
                z2 = true;
            }
        }
        if (z2) {
            an.h3(new xn7(this, (byte) 14));
        }
    }

    public final void q5(TLRPC.Chat chat, int i, boolean z, np1 np1Var) {
        if (chat == null) {
            return;
        }
        Utilities.d.b(new mq3(this, chat, z, i, np1Var));
    }

    public final void r(yfc yfcVar) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        if (yfcVar.delete) {
            if (e1g.a(yfcVar.flags, 1)) {
                boolean z = yfcVar.open_external_browser;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = this.w5;
                if (z) {
                    l0(tL_webBrowserSettings2.external_exceptions, yfcVar.exception);
                } else {
                    l0(tL_webBrowserSettings2.inapp_exceptions, yfcVar.exception);
                }
            } else {
                l0(this.w5.external_exceptions, yfcVar.exception);
                l0(this.w5.inapp_exceptions, yfcVar.exception);
            }
        } else if (yfcVar.open_external_browser) {
            ArrayList<TL_account.WebDomainException> arrayList = tL_webBrowserSettings.external_exceptions;
            TL_account.WebDomainException webDomainException = yfcVar.exception;
            l0(arrayList, webDomainException);
            arrayList.add(webDomainException);
            l0(this.w5.inapp_exceptions, yfcVar.exception);
        } else {
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings.inapp_exceptions;
            TL_account.WebDomainException webDomainException2 = yfcVar.exception;
            l0(arrayList2, webDomainException2);
            arrayList2.add(webDomainException2);
            l0(this.w5.external_exceptions, yfcVar.exception);
        }
        l5(this.w5);
    }

    public final void r0(int i, boolean[] zArr) {
        ArrayList arrayList;
        if (i == 0) {
            return;
        }
        long j = i | 2305843009213693952L;
        fv6 fv6Var = this.W;
        if (((TLRPC.Dialog) fv6Var.f(j)) instanceof TLRPC.TL_dialogFolder) {
            zArr[0] = false;
            return;
        }
        zArr[0] = true;
        TLRPC.TL_dialogFolder tL_dialogFolder = new TLRPC.TL_dialogFolder();
        tL_dialogFolder.id = j;
        tL_dialogFolder.peer = new TLRPC.TL_peerUser();
        TLRPC.TL_folder tL_folder = new TLRPC.TL_folder();
        tL_dialogFolder.folder = tL_folder;
        tL_folder.id = i;
        tL_folder.title = qo6.M0(2131754089, null);
        tL_dialogFolder.pinned = true;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.y;
            if (i2 >= arrayList.size()) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i2);
            if (dialog.pinned) {
                i3 = Math.max(dialog.pinnedNum, i3);
            } else if (dialog.id != this.x2) {
                break;
            }
            i2++;
        }
        tL_dialogFolder.pinnedNum = i3 + 1;
        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
        tL_messages_dialogs.dialogs.add(tL_dialogFolder);
        getMessagesStorage().i1(tL_messages_dialogs, 1);
        fv6Var.k(j, tL_dialogFolder);
        arrayList.add(0, tL_dialogFolder);
    }

    public final boolean r2(long j) {
        if (j < 0) {
            return yg2.Y(O0(Long.valueOf(-j)));
        }
        return false;
    }

    public final void r3(long j, TLRPC.Chat chat) {
        TLRPC.InputPeer tL_inputPeerChannel;
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (chat instanceof TLRPC.TL_channel) {
            long j2 = chat.id;
            fv6 fv6Var = this.X0;
            if (fv6Var.h(j2) < 0) {
                long j3 = chat.access_hash;
                if (j3 == 0 && chat.fromMessageDialogId != 0 && chat.fromMessageId != 0) {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannelFromMessage();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.peer = n1(chat.fromMessageDialogId);
                    tL_inputPeerChannel.msg_id = chat.fromMessageId;
                } else if (j3 == 0) {
                    if (j != 0) {
                        getMessagesStorage().v1(j);
                        return;
                    }
                    return;
                } else {
                    tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputPeerChannel.channel_id = chat.id;
                    tL_inputPeerChannel.access_hash = chat.access_hash;
                }
                fv6Var.k(chat.id, Boolean.TRUE);
                k7d k7dVar = new k7d();
                i4c i4cVar = new i4c();
                i4cVar.peer = tL_inputPeerChannel;
                k7dVar.peers.add(i4cVar);
                if (j == 0) {
                    try {
                        nativeByteBuffer = new NativeByteBuffer(chat.getObjectSize() + 4);
                    } catch (Exception e) {
                        nativeByteBuffer = null;
                        exc = e;
                    }
                    try {
                        nativeByteBuffer.writeInt32(0);
                        chat.serializeToStream(nativeByteBuffer);
                    } catch (Exception e2) {
                        exc = e2;
                        mk4.g(exc, true);
                        j = getMessagesStorage().B(nativeByteBuffer);
                        getConnectionsManager().sendRequest(k7dVar, new zl7((Object) this, j, (Object) chat, (byte) 13));
                    }
                    j = getMessagesStorage().B(nativeByteBuffer);
                }
                getConnectionsManager().sendRequest(k7dVar, new zl7((Object) this, j, (Object) chat, (byte) 13));
            }
        }
    }

    public final void r4(int i, String str) {
        if (TextUtils.isEmpty(str) || this.h2 || getUserConfig().e() == 0) {
            return;
        }
        if (getUserConfig().d && str.equals(pxa.f)) {
            return;
        }
        this.h2 = true;
        this.i2 = SystemClock.elapsedRealtime();
        if (pxa.k == null) {
            pxa.k = new byte[256];
            Utilities.b.nextBytes(pxa.k);
            pxa.z();
        }
        gtc gtcVar = new gtc();
        gtcVar.other_uids = new ArrayList<>();
        gtcVar.token_type = i;
        gtcVar.token = str;
        byte b = 0;
        gtcVar.no_muted = false;
        gtcVar.secret = pxa.k;
        for (int i2 = 0; i2 < 4; i2++) {
            mfe h = mfe.h(i2);
            if (i2 != this.currentAccount && h.o()) {
                long e = h.e();
                gtcVar.other_uids.add(Long.valueOf(e));
                if (a41.a) {
                    w50.q(this.currentAccount, g19.o(e, "add other uid = ", " for account "));
                }
            }
        }
        getConnectionsManager().sendRequest(gtcVar, new wo7(this, i, str, b));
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

    public final void s(zfc zfcVar) {
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        if (tL_webBrowserSettings == null) {
            return;
        }
        tL_webBrowserSettings.open_external_browser = zfcVar.open_external_browser;
        tL_webBrowserSettings.display_close_button = zfcVar.display_close_button;
        l5(tL_webBrowserSettings);
    }

    public final Runnable s0(long j, int i, zp7 zp7Var) {
        int i2;
        int i3;
        kq7 kq7Var;
        SharedPreferences sharedPreferences = w1(this.currentAccount).c4;
        if (i == 0) {
            i2 = sharedPreferences.getInt("diditem" + j, 0);
        } else {
            i2 = i;
        }
        int generateClassGuid = ConnectionsManager.generateClassGuid();
        long j2 = dm3.y(j) ? -j : 0L;
        if (j2 != 0 && getMessagesController().O0(Long.valueOf(j2)) == null) {
            boolean[] zArr = new boolean[1];
            Runnable[] runnableArr = new Runnable[1];
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gl7(this, zArr, messagesStorage, j2, runnableArr, j, i2, zp7Var));
            return new hl7(zArr, runnableArr, (byte) 0);
        }
        int i4 = an.S1() ? 30 : 20;
        int i5 = i2;
        ip7 ip7Var = new ip7(this, generateClassGuid, i4, i5, j, zp7Var);
        getNotificationCenter().a(ip7Var, e38.G);
        getNotificationCenter().a(ip7Var, e38.H);
        if (i5 != 0) {
            kq7Var = this;
            i3 = generateClassGuid;
            kq7Var.m3(j, 0L, true, i4, i5, 0, true, 0, i3, 3, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            i3 = generateClassGuid;
            kq7Var = this;
            kq7Var.m3(j, 0L, true, i4, i5, 0, true, 0, i3, 2, 0, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
        return new il7(kq7Var, i3, (byte) 0);
    }

    public final TLRPC.InputUser s1(long j) {
        return u1(b2(Long.valueOf(j)));
    }

    public final boolean s2(long j, long j2) {
        return t2(j, j2, null);
    }

    public final void s3(TLRPC.InputPeer inputPeer, long j) {
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null) {
            long m = dm3.m(inputPeer);
            fv6 fv6Var = this.Y0;
            if (fv6Var.h(m) >= 0) {
                return;
            }
            fv6Var.k(m, Boolean.TRUE);
            if (a41.a) {
                mk4.b("load unknown dialog " + m);
            }
            k7d k7dVar = new k7d();
            i4c i4cVar = new i4c();
            i4cVar.peer = inputPeer;
            k7dVar.peers.add(i4cVar);
            if (j == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
                } catch (Exception e) {
                    exc = e;
                }
                try {
                    nativeByteBuffer.writeInt32(15);
                    inputPeer.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    exc = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    mk4.g(exc, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(k7dVar, new fl7(this, j, m, (byte) 1));
                }
                j = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(k7dVar, new fl7(this, j, m, (byte) 1));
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
            if (w2((TLRPC.Dialog) this.W.f(j)) || !m0()) {
                return;
            }
            o5(null);
            getNotificationCenter().k(e38.R2, Long.valueOf(j));
        }
    }

    public final boolean s5() {
        String str = this.r4.d2.f;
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
        acd acdVar = new acd();
        acdVar.reject = z;
        acdVar.peer = getMessagesController().n1(j);
        acdVar.msg_id = i;
        if (i2 > 0) {
            acdVar.schedule_date = i2;
            acdVar.flags |= 1;
        }
        if (z && !TextUtils.isEmpty(str)) {
            acdVar.reject_comment = str;
        }
        hashMap.put(j + "_" + i, Boolean.valueOf(!z));
        getConnectionsManager().sendRequest(acdVar, new kv(this, j, i));
    }

    public final TLRPC.InputUser t1(TLRPC.InputPeer inputPeer) {
        if (inputPeer == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (inputPeer.access_hash == 0) {
            TLRPC.User b2 = b2(Long.valueOf(inputPeer.user_id));
            if (b2.access_hash == 0 && b2.fromMessageDialogId != 0 && b2.fromMessageId != 0) {
                TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
                tL_inputUserFromMessage.user_id = inputPeer.user_id;
                tL_inputUserFromMessage.peer = n1(b2.fromMessageDialogId);
                tL_inputUserFromMessage.msg_id = b2.fromMessageId;
                return tL_inputUserFromMessage;
            }
        }
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = inputPeer.user_id;
        tL_inputUser.access_hash = inputPeer.access_hash;
        return tL_inputUser;
    }

    public final boolean t2(long j, long j2, TLRPC.Chat chat) {
        Boolean bool;
        StringBuilder sb = new StringBuilder("notify2_");
        boolean z = false;
        sb.append(c58.p(j, j2, false));
        String sb2 = sb.toString();
        SharedPreferences sharedPreferences = this.c4;
        int i = sharedPreferences.getInt(sb2, -1);
        if (i == -1) {
            if (chat != null) {
                if (yg2.T(chat) && !chat.megagroup) {
                    z = true;
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            return j2 != 0 ? t2(j, 0L, chat) : !getNotificationsController().x(j, bool, false, false);
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            if (sharedPreferences.getInt("notifyuntil_" + c58.p(j, j2, false), 0) >= getConnectionsManager().getCurrentTime()) {
                return true;
            }
        }
        return false;
    }

    public final void t3(int i, TLRPC.User user, boolean z) {
        at7 messagesStorage = getMessagesStorage();
        if (user == null) {
            messagesStorage.getClass();
        } else {
            messagesStorage.a.b(new fv1((Object) messagesStorage, (Object) user, z, i, (byte) 9));
        }
    }

    public final void t4(ArrayList arrayList, long j) {
        if (j == 0 && (arrayList == null || arrayList.isEmpty())) {
            return;
        }
        k7d k7dVar = new k7d();
        fv6 fv6Var = this.H4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.InputPeer n1 = n1(((TLRPC.Dialog) arrayList.get(i)).id);
                if (!(n1 instanceof TLRPC.TL_inputPeerChannel) || n1.access_hash != 0) {
                    i4c i4cVar = new i4c();
                    i4cVar.peer = n1;
                    long m = dm3.m(n1);
                    Long l = (Long) fv6Var.f(m);
                    if (l == null || System.currentTimeMillis() - l.longValue() > 240000) {
                        k7dVar.peers.add(i4cVar);
                        fv6Var.k(m, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }
        } else {
            TLRPC.InputPeer n12 = n1(j);
            if ((n12 instanceof TLRPC.TL_inputPeerChannel) && n12.access_hash == 0) {
                return;
            }
            i4c i4cVar2 = new i4c();
            i4cVar2.peer = n12;
            long m2 = dm3.m(n12);
            Long l2 = (Long) fv6Var.f(m2);
            if (l2 == null || System.currentTimeMillis() - l2.longValue() > 240000) {
                k7dVar.peers.add(i4cVar2);
                fv6Var.k(m2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (k7dVar.peers.isEmpty()) {
            return;
        }
        getConnectionsManager().sendRequest(k7dVar, new ok7(this, (byte) 23));
    }

    public final boolean t5(TLRPC.User user) {
        if (user != null && user.id == this.r4.t3.f()) {
            return true;
        }
        String str = this.r4.d2.f;
        int hashCode = str.hashCode();
        if (hashCode != -1609594047) {
            if (hashCode != -318452137) {
                if (hashCode == 270940796) {
                    str.equals("disabled");
                    return false;
                }
            } else if (str.equals("premium") && user != null && user.premium) {
                return true;
            }
        } else if (str.equals("enabled")) {
            return true;
        }
        return false;
    }

    public final void u(long j) {
        TLRPC.Chat O0;
        TLRPC.User user = null;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 == null) {
                return;
            }
            user = b2;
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
        if (user != null) {
            if (user.bot) {
                getMediaDataController().Q1(j);
            } else {
                getMediaDataController().S1(j);
            }
        }
        int i = this.D0;
        if (i >= 0) {
            this.D0 = i + 1;
        }
        byte b = 0;
        getNotificationCenter().k(e38.i0, new Object[0]);
        x0d x0dVar = new x0d();
        if (user != null) {
            x0dVar.id = r1(user);
        } else {
            x0dVar.id = p1(O0);
        }
        getConnectionsManager().sendRequest(x0dVar, new cj2(b));
    }

    public final TLRPC.InputUser u1(TLRPC.User user) {
        if (user == null) {
            return new TLRPC.TL_inputUserEmpty();
        }
        if (user.id == getUserConfig().e()) {
            return new TLRPC.TL_inputUserSelf();
        }
        if (user.access_hash != 0 || user.fromMessageDialogId == 0 || user.fromMessageId == 0) {
            TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
            tL_inputUser.user_id = user.id;
            tL_inputUser.access_hash = user.access_hash;
            return tL_inputUser;
        }
        TLRPC.TL_inputUserFromMessage tL_inputUserFromMessage = new TLRPC.TL_inputUserFromMessage();
        tL_inputUserFromMessage.user_id = user.id;
        tL_inputUserFromMessage.peer = n1(user.fromMessageDialogId);
        tL_inputUserFromMessage.msg_id = user.fromMessageId;
        return tL_inputUserFromMessage;
    }

    public final boolean u2(long j, long j2) {
        return this.c4.getBoolean("sound_enabled_" + c58.p(j, j2, false), true);
    }

    public final void u3() {
        an.r(this.v5);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.w5;
        kp7 kp7Var = this.x5;
        if (tL_webBrowserSettings == null) {
            kp7Var.e(this.currentAccount, null, new ol7(this, (byte) 0));
        }
        kp7Var.d(this.currentAccount, null);
        kp7Var.c(this.currentAccount, null, new bp7(this, (byte) 2));
    }

    public final void u4(TLRPC.InputPeer inputPeer, long j) {
        NativeByteBuffer nativeByteBuffer;
        Exception exc;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 4);
            } catch (Exception e) {
                nativeByteBuffer = null;
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(22);
                inputPeer.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                mk4.g(exc, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                long j2 = j;
                o8d o8dVar = new o8d();
                o8dVar.peer = inputPeer;
                o8dVar.limit = 1;
                getConnectionsManager().sendRequest(o8dVar, new zl7((Object) this, (Object) inputPeer, j2, (byte) 10));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        long j22 = j;
        o8d o8dVar2 = new o8d();
        o8dVar2.peer = inputPeer;
        o8dVar2.limit = 1;
        getConnectionsManager().sendRequest(o8dVar2, new zl7((Object) this, (Object) inputPeer, j22, (byte) 10));
    }

    public final t5f v(long j) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatFull P0 = P0(j);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (P0 != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                long n = dm3.n(communityPeer2.peer);
                TLRPC.Chat O0 = O0(Long.valueOf(-n));
                TLRPC.User b2 = b2(Long.valueOf(n));
                if (O0 != null || b2 != null) {
                    arrayList2.add(new pp7(O0, U0(n), b2, communityPeer2));
                }
            }
        }
        t5f t5fVar = new t5f((byte) 9);
        ArrayList arrayList3 = (ArrayList) t5fVar.d;
        ArrayList arrayList4 = (ArrayList) t5fVar.e;
        ArrayList arrayList5 = (ArrayList) t5fVar.c;
        ArrayList arrayList6 = (ArrayList) t5fVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            pp7 pp7Var = (pp7) obj;
            int c = rt2.c(pp7Var.b, pp7Var.d, pp7Var.c, pp7Var.a);
            if (c == 1) {
                arrayList6.add(pp7Var);
            } else if (c == 2) {
                arrayList5.add(pp7Var);
            } else if (c == 4) {
                arrayList4.add(pp7Var);
            } else if (c == 3) {
                arrayList3.add(pp7Var);
            }
        }
        um7 um7Var = this.A4;
        Collections.sort(arrayList6, um7Var);
        Collections.sort(arrayList5, um7Var);
        Collections.sort(arrayList3, um7Var);
        Collections.sort(arrayList4, um7Var);
        return t5fVar;
    }

    public final void v0(TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs) {
        TLRPC.InputPeer tL_inputPeerUser;
        int size = tL_messages_peerDialogs.dialogs.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i2);
            if (dialog instanceof TLRPC.TL_dialogFolder) {
                TLRPC.TL_dialogFolder tL_dialogFolder = (TLRPC.TL_dialogFolder) dialog;
                long n = dm3.n(dialog.peer);
                if (tL_dialogFolder.top_message != 0 && n != 0) {
                    int size2 = tL_messages_peerDialogs.messages.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        TLRPC.Message message = tL_messages_peerDialogs.messages.get(i3);
                        if (n == vh7.E0(message) && dialog.top_message == message.id) {
                            TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                            tL_dialog.peer = dialog.peer;
                            tL_dialog.top_message = dialog.top_message;
                            tL_dialog.folder_id = tL_dialogFolder.folder.id;
                            tL_dialog.flags |= 16;
                            tL_messages_peerDialogs.dialogs.add(tL_dialog);
                            TLRPC.Peer peer = dialog.peer;
                            if (peer instanceof TLRPC.TL_peerChannel) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerUser.channel_id = dialog.peer.channel_id;
                                int size3 = tL_messages_peerDialogs.chats.size();
                                while (true) {
                                    if (i >= size3) {
                                        break;
                                    }
                                    TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i);
                                    if (chat.id == tL_inputPeerUser.channel_id) {
                                        tL_inputPeerUser.access_hash = chat.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else if (!(peer instanceof TLRPC.TL_peerChat)) {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                                tL_inputPeerUser.user_id = dialog.peer.user_id;
                                int size4 = tL_messages_peerDialogs.users.size();
                                while (true) {
                                    if (i >= size4) {
                                        break;
                                    }
                                    TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                                    if (user.id == tL_inputPeerUser.user_id) {
                                        tL_inputPeerUser.access_hash = user.access_hash;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                tL_inputPeerUser = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerUser.chat_id = dialog.peer.chat_id;
                            }
                            s3(tL_inputPeerUser, 0L);
                            return;
                        }
                    }
                    return;
                }
                tL_messages_peerDialogs.dialogs.remove(tL_dialogFolder);
            }
        }
    }

    public final boolean v2(long j) {
        return j > 0 && qz6.x("dialog_bar_spam", j, this.c4, false);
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
            ft ftVar = this.r4;
            if (size > ftVar.q1.f()) {
                int size2 = (this.L0.size() - 1) - ftVar.q1.f();
                ArrayList arrayList = new ArrayList(this.L0);
                Collections.reverse(arrayList);
                z = false;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i < size2) {
                        if (!((qp7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((qp7) arrayList.get(i)).p = true;
                    } else {
                        if (((qp7) arrayList.get(i)).p) {
                            z = true;
                        }
                        ((qp7) arrayList.get(i)).p = false;
                    }
                }
                if (z) {
                    return;
                }
                getNotificationCenter().k(e38.P2, new Object[0]);
                return;
            }
        }
        z = false;
        if (z) {
        }
    }

    public final void v4(long j, HashMap hashMap, int i) {
        HashMap hashMap2;
        fv6 fv6Var;
        boolean z = i == 1;
        boolean z2 = i == 3;
        if (z) {
            hashMap2 = this.D1;
            fv6Var = this.E1;
        } else if (z2) {
            hashMap2 = this.F1;
            fv6Var = this.G1;
        } else {
            hashMap2 = this.B1;
            fv6Var = this.C1;
        }
        HashMap hashMap3 = hashMap2;
        fv6 fv6Var2 = fv6Var;
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            ArrayList arrayList2 = (ArrayList) hashMap3.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap3.put(str, arrayList2);
            }
            arrayList2.addAll(arrayList);
            t8d t8dVar = new t8d();
            t8dVar.message = str;
            getConnectionsManager().sendRequest(t8dVar, new id5(this, hashMap3, str, fv6Var2, j, i));
        }
    }

    public final void v5(long j, boolean z, boolean z2, boolean z3) {
        pzc pzcVar = new pzc();
        pzcVar.channel = j1(j);
        pzcVar.enabled = z;
        pzcVar.tabs = z2;
        pzcVar.sidebar = z3;
        getConnectionsManager().sendRequest(pzcVar, new ok7(this, (byte) 15), 64);
        getNotificationCenter().k(e38.A5, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public final boolean w() {
        return getUserConfig().a0 && !K3();
    }

    public final boolean w0(qp7 qp7Var) {
        if (qp7Var == null) {
            return false;
        }
        if ((qp7Var.g & 64) == 0) {
            return this.u4.contains(Integer.valueOf(qp7Var.a));
        }
        return true;
    }

    public final boolean w2(TLRPC.Dialog dialog) {
        if (dialog != null) {
            if (!dialog.unread_mark) {
                boolean z = dialog instanceof TLRPC.TL_dialogCommunity;
                long j = dialog.id;
                if (z) {
                    hn6 S0 = S0(-j);
                    if (S0.a > 0 || S0.b > 0) {
                    }
                } else {
                    TLRPC.Chat O0 = j < 0 ? O0(Long.valueOf(-j)) : null;
                    if (O0 != null && (O0.forum || (O0.monoforum && yg2.A(this.currentAccount, O0, 24)))) {
                        long j2 = O0.id;
                        u2e u2eVar = this.m4;
                        if (u2eVar.m(j2) != null) {
                            u2eVar.i(O0.id);
                            int[] iArr = u2e.w;
                            if (iArr[0] > 0 || (iArr[1] > 0 && !O0.monoforum)) {
                            }
                        } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !O0.monoforum)) {
                        }
                    } else if (dialog.unread_count > 0 || (dialog.unread_mentions_count > 0 && !yg2.p0(O0))) {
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
            if (dm3.B(j)) {
                if (i3 != 0) {
                    TLRPC.EncryptedChat c1 = c1(Integer.valueOf((int) (j & 4294967295L)));
                    at7 messagesStorage = getMessagesStorage();
                    byte b = 0;
                    messagesStorage.a.b(new qq7(messagesStorage, j, i, i5, messagesStorage.K, i2, b));
                    getMessagesStorage().a.b(new ql7(this, j, i3, z, i4, i2, b));
                    if (c1 != null && c1.ttl > 0) {
                        int max = Math.max(getConnectionsManager().getCurrentTime(), i3);
                        at7 messagesStorage2 = getMessagesStorage();
                        messagesStorage2.a.b(new yq7(messagesStorage2, c1.id, (ArrayList) null, 0, i3, max));
                    }
                    long j3 = (j2 == 0 || !F2(j)) ? 0L : j2;
                    if (z4) {
                        Utilities.d.b(new rl7(this, j2, j, j3, z2, i3, i));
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
            at7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new qq7(messagesStorage3, j, i, i5, messagesStorage3.K, i2, (byte) 0));
            getMessagesStorage().a.b(new pl7(this, j, i4, i, z, (byte) 0));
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
        tzc tzcVar = new tzc();
        tzcVar.channel = j1(j);
        tzcVar.enabled = z;
        getConnectionsManager().sendRequest(tzcVar, new ok7(this, (byte) 10), 64);
    }

    public final boolean x(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return false;
        }
        if (dm3.B(dialog.id)) {
            return true;
        }
        boolean x = dm3.x(dialog);
        long j = dialog.id;
        if (!x) {
            if (j > 0) {
                return !yg2.v0(this.currentAccount, b2(Long.valueOf(j)));
            }
            return true;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (yg2.X(this.currentAccount, O0)) {
            return false;
        }
        return (O0 == null || !O0.megagroup) ? yg2.N(O0) && yg2.w(5, O0) : !O0.gigagroup || yg2.N(O0);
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
        ft ftVar = this.r4;
        return (p ? ftVar.y0 : ftVar.x0).f();
    }

    public final boolean x2(long j, boolean z) {
        return (z ? this.u0 : this.t0).contains(Long.valueOf(j));
    }

    public final void x3(long j, TLRPC.InputPeer inputPeer, long j2) {
        kq7 kq7Var;
        long j3;
        Exception exc;
        NativeByteBuffer nativeByteBuffer;
        TLRPC.Dialog dialog = (TLRPC.Dialog) this.W.f(j);
        NativeByteBuffer nativeByteBuffer2 = null;
        if (dialog != null) {
            dialog.unread_mark = true;
            if (dialog.unread_count == 0) {
                kq7Var = this;
                j3 = j;
                kq7Var.t2(j3, 0L, null);
            } else {
                kq7Var = this;
                j3 = j;
            }
            kq7Var.getNotificationCenter().k(2, 256);
            kq7Var.getMessagesStorage().L1(j3, true);
            if (kq7Var.m0()) {
                kq7Var.o5(null);
                kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
            }
        } else {
            kq7Var = this;
            j3 = j;
        }
        if (dm3.B(j3)) {
            return;
        }
        b9d b9dVar = new b9d();
        b9dVar.unread = true;
        if (inputPeer == null) {
            inputPeer = kq7Var.n1(j3);
        }
        if (inputPeer instanceof TLRPC.TL_inputPeerEmpty) {
            return;
        }
        i4c i4cVar = new i4c();
        i4cVar.peer = inputPeer;
        b9dVar.peer = i4cVar;
        if (j2 == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + 12);
            } catch (Exception e) {
                exc = e;
            }
            try {
                nativeByteBuffer.writeInt32(9);
                nativeByteBuffer.writeInt64(j3);
                inputPeer.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                exc = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                mk4.g(exc, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = kq7Var.getMessagesStorage().B(nativeByteBuffer);
                kq7Var.getConnectionsManager().sendRequest(b9dVar, new el7(kq7Var, j2, (byte) 7));
            }
            j2 = kq7Var.getMessagesStorage().B(nativeByteBuffer);
        }
        kq7Var.getConnectionsManager().sendRequest(b9dVar, new el7(kq7Var, j2, (byte) 7));
    }

    public final void x4(TLRPC.Dialog dialog) {
        if (dialog == null) {
            return;
        }
        long j = dialog.id;
        if (this.I.remove(dialog) && dm3.x(dialog)) {
            Utilities.d.b(new bl7(this, j, (byte) 7));
        }
        this.y.remove(dialog);
        this.K.remove(dialog);
        this.L.remove(dialog);
        this.J.remove(dialog);
        this.M.remove(dialog);
        this.P.remove(dialog);
        this.N.remove(dialog);
        this.O.remove(dialog);
        this.H.remove(dialog);
        int i = 0;
        while (true) {
            qp7[] qp7VarArr = this.Q;
            if (i >= qp7VarArr.length) {
                break;
            }
            qp7 qp7Var = qp7VarArr[i];
            if (qp7Var != null) {
                qp7Var.k.remove(dialog);
                this.Q[i].l.remove(dialog);
            }
            i++;
        }
        this.w4.remove(dialog);
        this.W.l(j);
        ArrayList arrayList = (ArrayList) this.w.get(dialog.folder_id);
        if (arrayList != null) {
            arrayList.remove(dialog);
        }
        y4(dialog);
    }

    public final void x5(final long j, final long j2, boolean z, boolean z2, final boolean z3, final Runnable runnable, final Runnable runnable2) {
        qzc qzcVar = new qzc();
        qzcVar.channel = j1(j);
        qzcVar.enabled = z;
        qzcVar.apply_to_invites = z2;
        if (z3) {
            qzcVar.guard_bot = j2 != 0 ? s1(j2) : new TLRPC.TL_inputUserEmpty();
        }
        getConnectionsManager().sendRequest(qzcVar, new RequestDelegate() { // from class: ho7
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                Runnable runnable3 = runnable;
                if (tLObject != null) {
                    kq7 kq7Var = kq7.this;
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.i3(new oo7(kq7Var, z3, j, j2, (byte) 0), 100L);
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
        fv6 fv6Var;
        fv6 fv6Var2;
        if (i >= 0) {
            fv6[] fv6VarArr = this.e0;
            if (i >= fv6VarArr.length || (fv6Var = fv6VarArr[i]) == null || (fv6Var2 = (fv6) fv6Var.f(j)) == null) {
                return;
            }
            fv6Var2.l(j2);
            if (fv6Var2.m() == 0) {
                fv6Var.l(j);
            }
        }
    }

    public final TLRPC.TL_messages_stickerSet y0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        if (T3() && tL_messages_stickerSet != null) {
            int i = 0;
            for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
                try {
                    if (vh7.i4(tL_messages_stickerSet.documents.get(i2))) {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        nativeByteBuffer.position(0);
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                        nativeByteBuffer.readInt32(true);
                        tL_messages_stickerSet2.readParams(nativeByteBuffer, true);
                        nativeByteBuffer.reuse();
                        while (i < tL_messages_stickerSet2.documents.size()) {
                            try {
                                if (vh7.i4(tL_messages_stickerSet2.documents.get(i))) {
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

    public final TLRPC.Chat y1(long j) {
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        TLRPC.Chat O03 = O0(Long.valueOf(j));
        if (O03 != null && (O02 = O0(Long.valueOf(O03.linked_monoforum_id))) != null) {
            return O02;
        }
        Long l = (Long) this.f.get(Long.valueOf(j));
        if (l == null || (O0 = O0(l)) == null) {
            return null;
        }
        return O0;
    }

    public final boolean y2(qp7 qp7Var) {
        if (qp7Var == null || (qp7Var.g & 64) != 0) {
            return false;
        }
        return this.u4.contains(Integer.valueOf(qp7Var.a));
    }

    public final void y3(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.X.f(j);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                vh7 vh7Var = (vh7) arrayList2.get(i);
                if (vh7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (vh7Var.i1() == ((Integer) arrayList.get(i2)).intValue()) {
                                vh7Var.Z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public final void y4(TLRPC.Dialog dialog) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = dialog.id;
        fv6 fv6Var = this.x;
        if (j > 0) {
            TLRPC.User b2 = b2(Long.valueOf(j));
            if (b2 != null) {
                long j2 = b2.linked_community_id;
                if (j2 == 0 || (arrayList2 = (ArrayList) fv6Var.f(j2)) == null) {
                    return;
                }
                arrayList2.remove(dialog);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        if (O0 != null) {
            long j3 = O0.linked_community_id;
            if (j3 == 0 || (arrayList = (ArrayList) fv6Var.f(j3)) == null) {
                return;
            }
            arrayList.remove(dialog);
        }
    }

    public final void y5(long j, int i, boolean z, at2 at2Var) {
        wbd wbdVar = new wbd();
        wbdVar.peer = n1(j);
        wbdVar.enabled = z;
        if (i > 0) {
            wbdVar.request_msg_id = i;
            wbdVar.flags |= 1;
        }
        getConnectionsManager().sendRequestTyped(wbdVar, null, new en7(this, at2Var, (byte) 0), 64);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, lb5 lb5Var) {
        TLRPC.InputChatPhoto inputChatPhoto;
        v4d v4dVar;
        if (tL_inputChatPhoto != null) {
            inputChatPhoto = tL_inputChatPhoto;
        } else if (inputFile == null && inputFile2 == null && videoSize == null) {
            inputChatPhoto = new TLRPC.TL_inputChatPhotoEmpty();
        } else {
            TLRPC.TL_inputChatUploadedPhoto tL_inputChatUploadedPhoto = new TLRPC.TL_inputChatUploadedPhoto();
            if (inputFile != null) {
                tL_inputChatUploadedPhoto.file = inputFile;
                tL_inputChatUploadedPhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_inputChatUploadedPhoto.video = inputFile2;
                int i = tL_inputChatUploadedPhoto.flags;
                tL_inputChatUploadedPhoto.video_start_ts = d;
                tL_inputChatUploadedPhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_inputChatUploadedPhoto.video_emoji_markup = videoSize;
                tL_inputChatUploadedPhoto.flags |= 8;
            }
            inputChatPhoto = tL_inputChatUploadedPhoto;
        }
        if (yg2.S(this.currentAccount, j)) {
            lyc lycVar = new lyc();
            lycVar.channel = j1(j);
            lycVar.photo = inputChatPhoto;
            v4dVar = lycVar;
        } else {
            v4d v4dVar2 = new v4d();
            v4dVar2.chat_id = j;
            v4dVar2.photo = inputChatPhoto;
            v4dVar = v4dVar2;
        }
        getConnectionsManager().sendRequest(v4dVar, new fn7(this, tL_inputChatPhoto, fileLocation, fileLocation2, str, j, lb5Var), 64);
    }

    public final void z1(final long j, final long j2, final int i, final boolean z, final gy2 gy2Var) {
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
        getMessagesStorage().a.b(new Runnable() { // from class: dn7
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
                p8d p8dVar;
                SQLiteCursor queryFinalized;
                int i2;
                String str5 = str4;
                String str6 = str3;
                long j3 = j2;
                kq7 kq7Var = kq7.this;
                long j4 = j;
                boolean z6 = z;
                gy2 gy2Var2 = gy2Var;
                try {
                    if (j3 != 0) {
                        SQLiteDatabase sQLiteDatabase = kq7Var.getMessagesStorage().b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT message_id FROM " + str5 + " WHERE state = 1 AND dialog_id = " + j4 + " AND topic_id = " + j3 + " LIMIT 1", new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = kq7Var.getMessagesStorage().b;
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
                                at7 messagesStorage = kq7Var.getMessagesStorage();
                                messagesStorage.getClass();
                                messagesStorage.K(new qr7(messagesStorage, j4, j3, i2, (byte) 7));
                            }
                            if (z2) {
                                at7 messagesStorage2 = kq7Var.getMessagesStorage();
                                messagesStorage2.getClass();
                                messagesStorage2.K(new qr7(messagesStorage2, j4, j3, i2, (byte) 6));
                            }
                            an.h3(new do7(gy2Var2, i2, (byte) 0));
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
                    q8d q8dVar = new q8d();
                    q8dVar.peer = kq7Var.getMessagesController().n1(j4);
                    q8dVar.limit = 1;
                    q8dVar.add_offset = i3 - 1;
                    p8dVar = q8dVar;
                    p8dVar = q8dVar;
                    if (kq7Var.F2(j4) && j3 != 0) {
                        q8dVar.saved_peer_id = kq7Var.n1(j3);
                        p8dVar = q8dVar;
                    }
                } else {
                    p8d p8dVar2 = new p8d();
                    p8dVar2.peer = kq7Var.getMessagesController().n1(j4);
                    p8dVar2.limit = 1;
                    p8dVar2.add_offset = i3 - 1;
                    p8dVar = p8dVar2;
                }
                kq7Var.getConnectionsManager().sendRequestTyped(p8dVar, new oc((byte) 0), new j35(gy2Var2, (byte) 19));
            }
        });
    }

    public final boolean z2(long j) {
        if (j >= 0) {
            return zfe.w(b2(Long.valueOf(j)));
        }
        TLRPC.Chat O0 = O0(Long.valueOf(-j));
        return O0 != null && O0.forum;
    }

    public final void z3(long j) {
        this.c4.edit().putBoolean("dialog_bar_replied" + j, true).apply();
        an.h3(new bl7(this, j, (byte) 8));
    }

    public final void z4(qp7 qp7Var) {
        this.L0.remove(qp7Var);
        this.O0.remove(qp7Var.a);
        Integer valueOf = Integer.valueOf(qp7Var.a);
        HashSet hashSet = this.u4;
        if (hashSet.remove(valueOf)) {
            R4();
        }
        if (hashSet.contains(0)) {
            o5(null);
        }
        getNotificationCenter().k(e38.P2, new Object[0]);
    }

    public final void z5(long j, boolean z) {
        r0d r0dVar = new r0d();
        r0dVar.community = j1(j);
        r0dVar.collapsed = z;
        TLRPC.Chat O0 = O0(Long.valueOf(j));
        byte b = 2;
        byte b2 = 0;
        if (O0 != null) {
            O0.collapsed_in_dialogs = z;
            h4(O0, true);
            o5(null);
            getNotificationCenter().k(e38.c6, Long.valueOf(j), Boolean.valueOf(z));
            getNotificationCenter().k(e38.r, new Object[0]);
        }
        getConnectionsManager().sendRequestTypedAndProcessUpdates(r0dVar, new oc(b2), new js0(b));
    }
}
