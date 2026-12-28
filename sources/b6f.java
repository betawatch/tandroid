// default package

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.Arrays;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b6f extends ph0 {
    public static int w0;
    public static volatile b6f[] x0 = new b6f[4];
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public long P;
    public long Q;
    public long R;
    public long S;
    public boolean T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final Object a;
    public boolean a0;
    public volatile boolean b;
    public boolean b0;
    public qzc c;
    public int c0;
    public boolean d;
    public o9d d0;
    public int e;
    public long e0;
    public int f;
    public String f0;
    public String g0;
    public int h;
    public String h0;
    public String i0;
    public long j0;
    public long k0;
    public long l0;
    public long m0;
    public long n;
    public volatile byte[] n0;
    public volatile byte[] o0;
    public volatile long p0;
    public LongSparseArray q0;
    public int r;
    public LongSparseArray r0;
    public int s;
    public LongSparseArray s0;
    public int t0;
    public boolean u0;
    public long v0;
    public boolean w;
    public boolean x;
    public p4d y;

    public b6f(int i) {
        super(i);
        this.a = new Object();
        this.e = -210000;
        this.f = -1;
        this.x = true;
        this.N = -1;
        this.O = -1;
        this.P = -1L;
        this.Q = -1L;
        this.R = -1L;
        this.S = -1L;
        this.Y = true;
        this.Z = true;
        this.t0 = 0;
        this.u0 = false;
    }

    public static int c() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (h(j5.a(i2).a).o()) {
                i++;
            }
        }
        return i;
    }

    public static b6f h(int i) {
        b6f b6fVar;
        b6f b6fVar2 = x0[i];
        if (b6fVar2 != null) {
            return b6fVar2;
        }
        synchronized (b6f.class) {
            b6fVar = x0[i];
            if (b6fVar == null) {
                b6f[] b6fVarArr = x0;
                b6f b6fVar3 = new b6f(i);
                b6fVarArr[i] = b6fVar3;
                b6fVar = b6fVar3;
            }
        }
        return b6fVar;
    }

    public static int k() {
        int i = -1;
        while (i < 4) {
            int i2 = i < 0 ? w0 : i;
            if (h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                return i2;
            }
            i++;
        }
        return w0;
    }

    public static boolean n() {
        for (int i = 0; i < 4; i++) {
            if (h(j5.a(i).a).o() && h(j5.a(i).a).getUserConfig().p()) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(int i) {
        return i >= 0 && i < 4 && h(i).o();
    }

    public final void a(qzc qzcVar, final qzc qzcVar2) {
        if (qzcVar != null && qzcVar2 != null && qzcVar.premium != qzcVar2.premium) {
            final byte b = 0;
            nm.h3(new Runnable(this) { // from class: z5f
                public final /* synthetic */ b6f b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    qzc qzcVar3 = qzcVar2;
                    b6f b6fVar = this.b;
                    switch (b2) {
                        case 0:
                            b6fVar.getMessagesController().H5(qzcVar3.premium);
                            yv7.f(b6fVar.currentAccount).k(yv7.o5, new Object[0]);
                            yv7.e().k(yv7.q5, new Object[0]);
                            b6fVar.getMediaDataController().V0(false);
                            b6fVar.getMediaDataController().W0(false, null);
                            deb S1 = b6fVar.getMessagesController().S1();
                            S1.R = false;
                            S1.S = null;
                            break;
                        default:
                            b6fVar.getMessagesController().H5(qzcVar3.premium);
                            yv7.f(b6fVar.currentAccount).k(yv7.o5, new Object[0]);
                            b6fVar.getMediaDataController().V0(true);
                            break;
                    }
                }
            });
        } else if (qzcVar == null) {
            final byte b2 = 1;
            nm.h3(new Runnable(this) { // from class: z5f
                public final /* synthetic */ b6f b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    qzc qzcVar3 = qzcVar2;
                    b6f b6fVar = this.b;
                    switch (b22) {
                        case 0:
                            b6fVar.getMessagesController().H5(qzcVar3.premium);
                            yv7.f(b6fVar.currentAccount).k(yv7.o5, new Object[0]);
                            yv7.e().k(yv7.q5, new Object[0]);
                            b6fVar.getMediaDataController().V0(false);
                            b6fVar.getMediaDataController().W0(false, null);
                            deb S1 = b6fVar.getMessagesController().S1();
                            S1.R = false;
                            S1.S = null;
                            break;
                        default:
                            b6fVar.getMessagesController().H5(qzcVar3.premium);
                            yv7.f(b6fVar.currentAccount).k(yv7.o5, new Object[0]);
                            b6fVar.getMediaDataController().V0(true);
                            break;
                    }
                }
            });
        }
    }

    public final void b() {
        j().edit().clear().apply();
        this.U = 0;
        this.V = 0;
        this.c = null;
        this.n = 0L;
        this.d = false;
        this.h = 0;
        this.e = -210000;
        this.f = -1;
        this.W = false;
        this.X = false;
        this.N = -1;
        this.O = -1;
        this.P = -1L;
        this.Q = -1L;
        this.R = -1L;
        this.S = -1L;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.w = false;
        this.L = true;
        this.Y = true;
        this.a0 = false;
        this.Z = true;
        this.x = true;
        this.M = true;
        this.d0 = null;
        this.T = false;
        this.b0 = false;
        this.c0 = (int) (System.currentTimeMillis() / 1000);
        this.r = ((int) (System.currentTimeMillis() / 1000)) - 82800;
        this.s = ((int) (System.currentTimeMillis() / 1000)) - 90000;
        t();
        int i = 0;
        while (true) {
            if (i >= 4) {
                fna.x = false;
                fna.v = false;
                fna.p = 0;
                fna.r = 0L;
                fna.s = 0L;
                fna.t = 0;
                fna.q = "";
                fna.u = new byte[0];
                fna.w = 3600;
                fna.z = 0;
                fna.B = true;
                fna.b0 = true;
                fna.A = false;
                fna.y = false;
                fna.H = 0;
                fna.I = 0;
                fna.J = 0L;
                fna.K = 0;
                fna.L = 0L;
                fna.M = 0;
                fna.N = false;
                fna.O = false;
                fna.Y0 = 3;
                fna.Z0 = 3;
                fna.a1 = 3;
                fna.Z = 2;
                fna.Q = 0;
                fna.z();
                break;
            }
            if (h(j5.a(i).a).o()) {
                break;
            } else {
                i++;
            }
        }
        u(true);
    }

    public final String d() {
        String str;
        synchronized (this.a) {
            qzc qzcVar = this.c;
            if (qzcVar == null || (str = qzcVar.phone) == null) {
                str = "";
            }
        }
        return str;
    }

    public final long e() {
        long j;
        synchronized (this.a) {
            qzc qzcVar = this.c;
            j = qzcVar != null ? qzcVar.id : 0L;
        }
        return j;
    }

    public final qzc f() {
        qzc qzcVar;
        synchronized (this.a) {
            qzcVar = this.c;
        }
        return qzcVar;
    }

    public final long[] g(int i) {
        SharedPreferences j = j();
        StringBuilder sb = new StringBuilder("2dialogsLoadOffsetId");
        sb.append(i == 0 ? "" : Integer.valueOf(i));
        int i2 = j.getInt(sb.toString(), this.M ? 0 : -1);
        StringBuilder sb2 = new StringBuilder("2dialogsLoadOffsetDate");
        sb2.append(i == 0 ? "" : Integer.valueOf(i));
        int i3 = j.getInt(sb2.toString(), this.M ? 0 : -1);
        StringBuilder sb3 = new StringBuilder("2dialogsLoadOffsetUserId");
        sb3.append(i == 0 ? "" : Integer.valueOf(i));
        long e1 = nm.e1(j, sb3.toString(), this.M ? 0L : -1L);
        StringBuilder sb4 = new StringBuilder("2dialogsLoadOffsetChatId");
        sb4.append(i == 0 ? "" : Integer.valueOf(i));
        long e12 = nm.e1(j, sb4.toString(), this.M ? 0L : -1L);
        StringBuilder sb5 = new StringBuilder("2dialogsLoadOffsetChannelId");
        sb5.append(i == 0 ? "" : Integer.valueOf(i));
        long e13 = nm.e1(j, sb5.toString(), this.M ? 0L : -1L);
        StringBuilder sb6 = new StringBuilder("2dialogsLoadOffsetAccess");
        sb6.append(i != 0 ? Integer.valueOf(i) : "");
        return new long[]{i2, i3, e1, e12, e13, j.getLong(sb6.toString(), this.M ? 0L : -1L)};
    }

    public final int i() {
        int i;
        synchronized (this.a) {
            i = this.e;
            this.e = i - 1;
        }
        return i;
    }

    public final SharedPreferences j() {
        if (this.currentAccount == 0) {
            return a.b.getSharedPreferences("userconfing", 0);
        }
        return mq1.l(new StringBuilder("userconfig"), this.currentAccount, a.b, 0);
    }

    public final LongSparseArray l(int i) {
        if (i == 1) {
            LongSparseArray longSparseArray = this.q0;
            if (longSparseArray != null) {
                return longSparseArray;
            }
            LongSparseArray c = ywh.c(a.b.getSharedPreferences("users_save_gallery_exceptions_" + this.currentAccount, 0));
            this.q0 = c;
            return c;
        }
        if (i == 2) {
            LongSparseArray longSparseArray2 = this.s0;
            if (longSparseArray2 != null) {
                return longSparseArray2;
            }
            LongSparseArray c2 = ywh.c(a.b.getSharedPreferences("groups_save_gallery_exceptions_" + this.currentAccount, 0));
            this.s0 = c2;
            return c2;
        }
        if (i != 4) {
            return null;
        }
        LongSparseArray longSparseArray3 = this.r0;
        if (longSparseArray3 != null) {
            return longSparseArray3;
        }
        LongSparseArray c3 = ywh.c(a.b.getSharedPreferences("channels_save_gallery_exceptions_" + this.currentAccount, 0));
        this.r0 = c3;
        return c3;
    }

    public final int m(int i) {
        SharedPreferences j = j();
        StringBuilder sb = new StringBuilder("2totalDialogsLoadCount");
        sb.append(i == 0 ? "" : Integer.valueOf(i));
        return j.getInt(sb.toString(), 0);
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = this.c != null;
        }
        return z;
    }

    public final boolean p() {
        qzc qzcVar = this.c;
        if (qzcVar == null) {
            return false;
        }
        return qzcVar.premium;
    }

    public final void r() {
        boolean z;
        byte[] decode;
        byte[] decode2;
        p4d p4dVar;
        byte[] decode3;
        synchronized (this.a) {
            if (this.b) {
                return;
            }
            SharedPreferences j = j();
            if (this.currentAccount == 0) {
                w0 = j.getInt("selectedAccount", 0);
            }
            this.d = j.getBoolean("registeredForPush", false);
            this.e = j.getInt("lastSendMessageId", -210000);
            this.h = j.getInt("contactsSavedCount", 0);
            this.f = j.getInt("lastBroadcastId", -1);
            this.r = j.getInt("lastContactsSyncTime", ((int) (System.currentTimeMillis() / 1000)) - 82800);
            this.s = j.getInt("lastHintsSyncTime", ((int) (System.currentTimeMillis() / 1000)) - 90000);
            this.w = j.getBoolean("draftsLoaded", false);
            this.x = j.getBoolean("unreadDialogsLoaded", false);
            this.L = j.getBoolean("contactsReimported", false);
            this.H = j.getInt("ratingLoadTime", 0);
            this.I = j.getInt("botRatingLoadTime", 0);
            this.J = j.getInt("botGuestRatingLoadTime", 0);
            this.K = j.getInt("webappRatingLoadTime", 0);
            this.c0 = j.getInt("loginTime", this.currentAccount);
            this.Y = j.getBoolean("syncContacts", true);
            this.a0 = j.getBoolean("showCallsTab", false);
            this.Z = j.getBoolean("suggestContacts", true);
            this.b0 = j.getBoolean("hasSecureData", false);
            this.W = j.getBoolean("notificationsSettingsLoaded4", false);
            this.X = j.getBoolean("notificationsSignUpSettingsLoaded", false);
            this.e0 = j.getLong("autoDownloadConfigLoadTime", 0L);
            this.M = j.contains("2dialogsLoadOffsetId") || j.getBoolean("hasValidDialogLoadIds", false);
            if (j.getBoolean("dialogsLoadOffsetFixed", false)) {
                z = true;
            } else {
                if (this.M) {
                    int i = 0;
                    for (int i2 = 1; i <= i2; i2 = 1) {
                        w(i, 0, 0, 0L, 0L, 0L, 0L);
                        y(i, 0);
                        i++;
                    }
                }
                z = true;
                j.edit().putBoolean("dialogsLoadOffsetFixed", true).commit();
            }
            this.U = j.getInt("sharingMyLocationUntil", 0);
            this.V = j.getInt("lastMyLocationShareTime", 0);
            this.T = j.getBoolean("filtersLoaded", false);
            this.f0 = j.getString("premiumGiftsStickerPack", null);
            this.j0 = j.getLong("lastUpdatedPremiumGiftsStickerPack", 0L);
            this.h0 = j.getString("genericAnimationsStickerPack", null);
            this.l0 = j.getLong("lastUpdatedGenericAnimations", 0L);
            try {
                String string = j.getString("terms", null);
                if (string != null && (decode3 = Base64.decode(string, 0)) != null) {
                    SerializedData serializedData = new SerializedData(decode3);
                    this.d0 = o9d.a(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                }
            } catch (Exception e) {
                tg4.g(e, z);
            }
            int i3 = j.getInt("6migrateOffsetId", 0);
            this.N = i3;
            if (i3 != -1) {
                this.O = j.getInt("6migrateOffsetDate", 0);
                this.P = nm.e1(j, "6migrateOffsetUserId", 0L);
                this.Q = nm.e1(j, "6migrateOffsetChatId", 0L);
                this.R = nm.e1(j, "6migrateOffsetChannelId", 0L);
                this.S = j.getLong("6migrateOffsetAccess", 0L);
            }
            String string2 = j.getString("tmpPassword", null);
            if (string2 != null && (decode2 = Base64.decode(string2, 0)) != null) {
                SerializedData serializedData2 = new SerializedData(decode2);
                int readInt32 = serializedData2.readInt32(false);
                if (-614138572 != readInt32) {
                    int i4 = p4d.a;
                    p4dVar = null;
                } else {
                    p4dVar = new p4d();
                }
                this.y = (p4d) TLObject.TLdeserialize("account.tmpPassword", p4dVar, (InputSerializedData) serializedData2, readInt32, false);
                serializedData2.cleanup();
            }
            String string3 = j.getString("user", null);
            if (string3 != null && (decode = Base64.decode(string3, 0)) != null) {
                SerializedData serializedData3 = new SerializedData(decode);
                this.c = qzc.TLdeserialize(serializedData3, serializedData3.readInt32(false), false);
                serializedData3.cleanup();
            }
            qzc qzcVar = this.c;
            if (qzcVar != null) {
                a(null, qzcVar);
                this.n = this.c.id;
            }
            this.b = z;
        }
    }

    public final void s() {
        if (this.u0 || System.currentTimeMillis() - this.v0 < 60000) {
            return;
        }
        this.u0 = true;
        getConnectionsManager().sendRequest(new wxd((byte) 0), new kpa(this, (byte) 19));
    }

    public final void t() {
        this.p0 = 0L;
        if (this.n0 != null) {
            Arrays.fill(this.n0, (byte) 0);
            this.n0 = null;
        }
        if (this.o0 != null) {
            Arrays.fill(this.o0, (byte) 0);
            this.o0 = null;
        }
    }

    public final void u(boolean z) {
        yv7.f(this.currentAccount).d(new a6f(this, z, (byte) 0));
    }

    public final void v(qzc qzcVar) {
        synchronized (this.a) {
            qzc qzcVar2 = this.c;
            this.c = qzcVar;
            this.n = qzcVar.id;
            a(qzcVar2, qzcVar);
        }
    }

    public final void w(int i, int i2, int i3, long j, long j2, long j3, long j4) {
        SharedPreferences.Editor edit = j().edit();
        StringBuilder sb = new StringBuilder("2dialogsLoadOffsetId");
        sb.append(i == 0 ? "" : Integer.valueOf(i));
        edit.putInt(sb.toString(), i2);
        StringBuilder sb2 = new StringBuilder("2dialogsLoadOffsetDate");
        sb2.append(i == 0 ? "" : Integer.valueOf(i));
        edit.putInt(sb2.toString(), i3);
        StringBuilder sb3 = new StringBuilder("2dialogsLoadOffsetUserId");
        sb3.append(i == 0 ? "" : Integer.valueOf(i));
        edit.putLong(sb3.toString(), j);
        StringBuilder sb4 = new StringBuilder("2dialogsLoadOffsetChatId");
        sb4.append(i == 0 ? "" : Integer.valueOf(i));
        edit.putLong(sb4.toString(), j2);
        StringBuilder sb5 = new StringBuilder("2dialogsLoadOffsetChannelId");
        sb5.append(i == 0 ? "" : Integer.valueOf(i));
        edit.putLong(sb5.toString(), j3);
        StringBuilder sb6 = new StringBuilder("2dialogsLoadOffsetAccess");
        sb6.append(i != 0 ? Integer.valueOf(i) : "");
        edit.putLong(sb6.toString(), j4);
        edit.putBoolean("hasValidDialogLoadIds", true);
        edit.commit();
    }

    public final void x(int i, boolean z) {
        j().edit().putBoolean("2pinnedDialogsLoaded" + i, z).commit();
    }

    public final void y(int i, int i2) {
        SharedPreferences.Editor edit = j().edit();
        StringBuilder sb = new StringBuilder("2totalDialogsLoadCount");
        sb.append(i == 0 ? "" : Integer.valueOf(i));
        edit.putInt(sb.toString(), i2).commit();
    }

    public final void z(int i, LongSparseArray longSparseArray) {
        if (i == 1) {
            this.q0 = longSparseArray;
            ywh.e(mq1.l(new StringBuilder("users_save_gallery_exceptions_"), this.currentAccount, a.b, 0), this.q0);
        } else if (i == 2) {
            this.s0 = longSparseArray;
            ywh.e(mq1.l(new StringBuilder("groups_save_gallery_exceptions_"), this.currentAccount, a.b, 0), this.s0);
        } else if (i == 4) {
            this.r0 = longSparseArray;
            ywh.e(mq1.l(new StringBuilder("channels_save_gallery_exceptions_"), this.currentAccount, a.b, 0), this.r0);
        }
    }
}
