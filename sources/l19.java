// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l19 implements fq7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public final i19 J;
    public final i19 K;
    public nvc L;
    public final int a;
    public final v19 b;
    public final j19 c;
    public byte d = 0;
    public boolean e;
    public kvb f;
    public long h;
    public int n;
    public ivb r;
    public long s;
    public nvc w;
    public int x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v1, types: [i19] */
    /* JADX WARN: Type inference failed for: r1v0, types: [i19] */
    public l19(int i, v19 v19Var, j19 j19Var) {
        final byte b = 0;
        this.J = new Runnable(this) { // from class: i19
            public final /* synthetic */ l19 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                l19 l19Var = this.b;
                switch (b2) {
                    case 0:
                        l19Var.p();
                        break;
                    default:
                        l19Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: i19
            public final /* synthetic */ l19 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                l19 l19Var = this.b;
                switch (b22) {
                    case 0:
                        l19Var.p();
                        break;
                    default:
                        l19Var.o();
                        break;
                }
            }
        };
        this.a = i;
        this.b = v19Var;
        this.c = j19Var;
    }

    public static LongSparseArray h(int i) {
        LongSparseArray[] longSparseArrayArr = M;
        if (longSparseArrayArr[i] == null) {
            longSparseArrayArr[i] = new LongSparseArray();
        }
        return longSparseArrayArr[i];
    }

    public static byte[] q(TLObject tLObject) {
        try {
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            return byteArray;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public final void a(nvc nvcVar) {
        this.L = nvcVar;
        boolean z = nvcVar instanceof vvc;
        v19 v19Var = this.b;
        if (z) {
            cwc cwcVar = ((vvc) nvcVar).stargift;
            if (cwcVar instanceof kxc) {
                kxc kxcVar = (kxc) cwcVar;
                ArrayList arrayList = v19Var.z1;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    } else if (((kxc) arrayList.get(i)).id == kxcVar.id) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    arrayList.add(0, kxcVar);
                    i = 0;
                }
                s19 s19Var = v19Var.J;
                if (s19Var.a == 2 && s19Var.q == i) {
                    return;
                }
                v19Var.j2 = true;
                v19Var.M.clear();
                Runnable runnable = v19Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                v19Var.U7 = i;
                v19Var.W7 = v19Var.k2 ? 1.0f : 0.0f;
                v19Var.X7 = 1.0f;
                v19Var.I0(v19Var.getWidth() / 2.0f, (v19Var.l() / 2.0f) + v19Var.m(), i);
                v19Var.j2 = false;
                return;
            }
        }
        if (!(nvcVar instanceof uvc)) {
            v19Var.d(v19.O9);
            return;
        }
        uvc uvcVar = (uvc) nvcVar;
        int i2 = uvcVar.flags;
        v19Var.e(uvcVar.backdrop_id, (i2 & 2) != 0 ? uvcVar.emojis : null, (i2 & 1) != 0);
    }

    public final void b() {
        this.w = null;
        pm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        k19 k19Var = (k19) h.get(j);
        if (k19Var == null || k19Var.b != 0) {
            return;
        }
        h(i).remove(j);
    }

    public final kvb c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        kvb kvbVar = new kvb();
        kvbVar.token = string;
        kvbVar.url = f().getString("qrNoPaidUrl", null);
        return kvbVar;
    }

    public final String d(kvb kvbVar) {
        j19 j19Var = this.c;
        String str = j19Var.a;
        if (!TextUtils.isEmpty(kvbVar.url) || str == null || j19Var.d) {
            if (TextUtils.isEmpty(kvbVar.url)) {
                return null;
            }
            return kvbVar.url;
        }
        return str + "?free=" + kvbVar.token;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nlb nlbVar;
        long j = this.c.f;
        if (i == jq7.m0) {
            r();
            return;
        }
        if (i == jq7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((x8d) objArr[1]).share_theme);
            }
        } else if (i == jq7.V && (nlbVar = (nlb) objArr[0]) != null && (-nlbVar.id) == j) {
            i(nlbVar.share_theme);
        }
    }

    public final r2c e() {
        j19 j19Var = this.c;
        if (j19Var.e) {
            return new a3c();
        }
        r2c n1 = rd7.w1(this.a).n1(j19Var.f);
        if (n1 instanceof z2c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return rd7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        rd7 w1 = rd7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            w8d b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                jq7.f(i).b(this, jq7.G0);
                w1.r3(0, b2, true);
                return;
            }
            return;
        }
        jlb O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        jq7.f(i).b(this, jq7.V);
        hg7.c0(i).J0(O0.id, lc2.T(O0), null, true, false, 0);
    }

    public final void i(nvc nvcVar) {
        long j = this.c.f;
        if (this.I) {
            return;
        }
        if (nvcVar == null) {
            nvcVar = new tvc();
        }
        int i = this.a;
        k19 k19Var = (k19) h(i).get(j);
        if (k19Var != null) {
            nvc nvcVar2 = k19Var.a;
            byte[] q = q(nvcVar);
            byte[] q2 = q(nvcVar2);
            if (q != null && Arrays.equals(q, q2)) {
                h(i).remove(j);
            } else {
                if (k19Var.b == 0 || SystemClock.elapsedRealtime() - k19Var.b < 10000) {
                    k(k19Var.a);
                    return;
                }
                h(i).remove(j);
            }
        }
        if (this.y) {
            return;
        }
        nvc nvcVar3 = this.L;
        if (nvcVar3 == null) {
            v19 v19Var = this.b;
            v19Var.setInstantTheme(true);
            a(nvcVar);
            v19Var.setInstantTheme(false);
            return;
        }
        byte[] q3 = q(nvcVar);
        byte[] q4 = q(nvcVar3);
        if (q3 == null || !Arrays.equals(q3, q4)) {
            a(nvcVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v12, types: [org.telegram.tgnet.TLObject, svc] */
    /* JADX WARN: Type inference failed for: r4v2, types: [uvc] */
    /* JADX WARN: Type inference failed for: r6v7, types: [k4c, org.telegram.tgnet.TLObject] */
    public final void j() {
        vvc vvcVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        j19 j19Var = this.c;
        if (j19Var.g) {
            v19 v19Var = this.b;
            kxc themeGift = v19Var.getThemeGift();
            ArrayList<zpc> pickedEmoji = v19Var.getPickedEmoji();
            vvc vvcVar2 = null;
            r6 = null;
            r6 = null;
            j4c j4cVar = null;
            vvcVar2 = null;
            if (themeGift != null) {
                if (!j19Var.e) {
                    long themeGiftSavedId = v19Var.getThemeGiftSavedId();
                    r2c e = e();
                    if (themeGiftSavedId != 0 && e != null) {
                        j4c j4cVar2 = new j4c();
                        j4cVar2.peer = e;
                        j4cVar2.saved_id = themeGiftSavedId;
                        j4cVar = j4cVar2;
                    }
                } else if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? k4cVar = new k4c();
                    k4cVar.slug = themeGift.slug;
                    j4cVar = k4cVar;
                }
                if (j4cVar == null) {
                    b();
                    return;
                }
                ?? svcVar = new svc();
                svcVar.stargift = j4cVar;
                vvcVar2 = new vvc();
                vvcVar2.stargift = themeGift;
                vvcVar = svcVar;
            } else {
                int themeBackdropIndex = v19Var.getThemeBackdropIndex();
                if (themeBackdropIndex >= 0 && themeBackdropIndex != v19.O9) {
                    z = true;
                }
                if (z) {
                    if (e41.h == null) {
                        b();
                        this.H = true;
                        return;
                    }
                } else if (pickedEmoji.isEmpty()) {
                    vvcVar = new tvc();
                }
                ?? uvcVar = new uvc();
                if (z) {
                    uvcVar.flags |= 1;
                    uvcVar.backdrop_id = e41.h[themeBackdropIndex];
                }
                if (!pickedEmoji.isEmpty()) {
                    uvcVar.flags |= 2;
                    uvcVar.emojis = pickedEmoji;
                }
                vvcVar = uvcVar;
            }
            if (vvcVar2 == null) {
                vvcVar2 = vvcVar;
            }
            this.L = vvcVar2;
            k19 k19Var = new k19();
            k19Var.a = vvcVar2;
            h(this.a).put(j19Var.f, k19Var);
            k(this.L);
            this.w = vvcVar;
            i19 i19Var = this.K;
            pm.r(i19Var);
            pm.i3(i19Var, 700L);
        }
    }

    public final void k(nvc nvcVar) {
        int i = this.a;
        rd7 w1 = rd7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            x8d c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = nvcVar;
                hg7.c0(i).r2(c2, false);
                return;
            }
            return;
        }
        nlb P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = nvcVar;
            hg7.c0(i).U1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        jq7.f(i).n(this, jq7.m0);
        jq7.f(i).n(this, jq7.G0);
        jq7.f(i).n(this, jq7.V);
        pm.r(this.J);
        pm.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        rd7 w1 = rd7.w1(this.a);
        w57 w57Var = new w57(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        if (w1.V4 != null && r8.expires > System.currentTimeMillis() / 1000) {
            w57Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new jwd((byte) 21), new r97((Object) w1, (Object) w57Var, System.currentTimeMillis(), (byte) 9));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        g5e g5eVar = new g5e();
        g5eVar.revoke = z;
        g5eVar.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(g5eVar, new mc((byte) 0), new ee2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            sfe sfeVar = new sfe();
            r2c e = e();
            sfeVar.peer = e;
            sfeVar.theme = this.w;
            this.w = null;
            if (e == null) {
                return;
            }
            int i = this.x;
            int i2 = this.a;
            if (i != 0) {
                ConnectionsManager.getInstance(i2).cancelRequest(this.x, true);
            }
            LongSparseArray h = h(i2);
            j19 j19Var = this.c;
            k19 k19Var = (k19) h.get(j19Var.f);
            long j = j19Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(sfeVar, new mc((byte) 0), new ji(this, r7, k19Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        kvb kvbVar;
        i19 i19Var = this.J;
        pm.r(i19Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((kvbVar = this.f) != null && kvbVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        pm.i3(i19Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        iwb iwbVar = wu2.r(i).b0;
        if (iwbVar == null) {
            wu2.r(i).B();
            j = 0;
        } else {
            j = iwbVar.noncontact_peers_paid_stars;
        }
        v19 v19Var = this.b;
        v19Var.setFeeStars(j);
        if (j <= 0 || this.e) {
            return;
        }
        this.e = true;
        if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
            this.d = (byte) 2;
            v19Var.z0 = true;
            v19Var.A0 = false;
            v19Var.F0 = 1.0f;
            v19Var.H0 = 1.0f;
            v19Var.G0 = 1.0f;
            v19Var.J0 = true;
            v19Var.K0 = 1.0f;
            v19Var.J2 = null;
            v19Var.K2 = -1;
            v19Var.t1(false);
            v19Var.invalidate();
            kvb c = c();
            this.f = c;
            if (c != null) {
                v19Var.setFreeLink(d(c));
            }
            n(false, false);
        }
    }
}
