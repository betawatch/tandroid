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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fa9 implements ax7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public final ca9 J;
    public final ca9 K;
    public hrc L;
    public final int a;
    public final pa9 b;
    public final da9 c;
    public byte d = 0;
    public boolean e;
    public u2c f;
    public long h;
    public int n;
    public s2c r;
    public long s;
    public hrc w;
    public int x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v1, types: [ca9] */
    /* JADX WARN: Type inference failed for: r1v0, types: [ca9] */
    public fa9(int i, pa9 pa9Var, da9 da9Var) {
        final byte b = 0;
        this.J = new Runnable(this) { // from class: ca9
            public final /* synthetic */ fa9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                fa9 fa9Var = this.b;
                switch (b2) {
                    case 0:
                        fa9Var.p();
                        break;
                    default:
                        fa9Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: ca9
            public final /* synthetic */ fa9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                fa9 fa9Var = this.b;
                switch (b22) {
                    case 0:
                        fa9Var.p();
                        break;
                    default:
                        fa9Var.o();
                        break;
                }
            }
        };
        this.a = i;
        this.b = pa9Var;
        this.c = da9Var;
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
            ug4.g(e, true);
            return null;
        }
    }

    public final void a(hrc hrcVar) {
        this.L = hrcVar;
        boolean z = hrcVar instanceof prc;
        pa9 pa9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((prc) hrcVar).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList = pa9Var.z1;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    } else if (((TL_stars.TL_starGiftUnique) arrayList.get(i)).id == tL_starGiftUnique.id) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    arrayList.add(0, tL_starGiftUnique);
                    i = 0;
                }
                ma9 ma9Var = pa9Var.J;
                if (ma9Var.a == 2 && ma9Var.q == i) {
                    return;
                }
                pa9Var.j2 = true;
                pa9Var.M.clear();
                Runnable runnable = pa9Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                pa9Var.U7 = i;
                pa9Var.W7 = pa9Var.k2 ? 1.0f : 0.0f;
                pa9Var.X7 = 1.0f;
                pa9Var.I0(pa9Var.getWidth() / 2.0f, (pa9Var.l() / 2.0f) + pa9Var.m(), i);
                pa9Var.j2 = false;
                return;
            }
        }
        if (!(hrcVar instanceof orc)) {
            pa9Var.d(pa9.O9);
            return;
        }
        orc orcVar = (orc) hrcVar;
        int i2 = orcVar.flags;
        pa9Var.e(orcVar.backdrop_id, (i2 & 2) != 0 ? orcVar.emojis : null, (i2 & 1) != 0);
    }

    public final void b() {
        this.w = null;
        nm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        ea9 ea9Var = (ea9) h.get(j);
        if (ea9Var == null || ea9Var.b != 0) {
            return;
        }
        h(i).remove(j);
    }

    public final v2c c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        v2c v2cVar = new v2c();
        v2cVar.token = string;
        v2cVar.url = f().getString("qrNoPaidUrl", null);
        return v2cVar;
    }

    public final String d(u2c u2cVar) {
        da9 da9Var = this.c;
        String str = da9Var.a;
        if (!TextUtils.isEmpty(u2cVar.url) || str == null || da9Var.d) {
            if (TextUtils.isEmpty(u2cVar.url)) {
                return null;
            }
            return u2cVar.url;
        }
        return str + "?free=" + u2cVar.token;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dxb dxbVar;
        long j = this.c.f;
        if (i == ex7.m0) {
            r();
            return;
        }
        if (i == ex7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((l2d) objArr[1]).share_theme);
            }
        } else if (i == ex7.V && (dxbVar = (dxb) objArr[0]) != null && (-dxbVar.id) == j) {
            i(dxbVar.share_theme);
        }
    }

    public final g8c e() {
        da9 da9Var = this.c;
        if (da9Var.e) {
            return new p8c();
        }
        g8c n1 = mk7.w1(this.a).n1(da9Var.f);
        if (n1 instanceof o8c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return mk7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        mk7 w1 = mk7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            k2d b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                ex7.f(i).b(this, ex7.G0);
                w1.r3(0, b2, true);
                return;
            }
            return;
        }
        bxb O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        ex7.f(i).b(this, ex7.V);
        cn7.c0(i).J0(O0.id, qe2.T(O0), null, true, false, 0);
    }

    public final void i(hrc hrcVar) {
        long j = this.c.f;
        if (this.I) {
            return;
        }
        if (hrcVar == null) {
            hrcVar = new nrc();
        }
        int i = this.a;
        ea9 ea9Var = (ea9) h(i).get(j);
        if (ea9Var != null) {
            hrc hrcVar2 = ea9Var.a;
            byte[] q = q(hrcVar);
            byte[] q2 = q(hrcVar2);
            if (q != null && Arrays.equals(q, q2)) {
                h(i).remove(j);
            } else {
                if (ea9Var.b == 0 || SystemClock.elapsedRealtime() - ea9Var.b < 10000) {
                    k(ea9Var.a);
                    return;
                }
                h(i).remove(j);
            }
        }
        if (this.y) {
            return;
        }
        hrc hrcVar3 = this.L;
        if (hrcVar3 == null) {
            pa9 pa9Var = this.b;
            pa9Var.setInstantTheme(true);
            a(hrcVar);
            pa9Var.setInstantTheme(false);
            return;
        }
        byte[] q3 = q(hrcVar);
        byte[] q4 = q(hrcVar3);
        if (q3 == null || !Arrays.equals(q3, q4)) {
            a(hrcVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v12, types: [mrc, org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [orc] */
    /* JADX WARN: Type inference failed for: r6v7, types: [org.telegram.tgnet.TLObject, y9c] */
    public final void j() {
        prc prcVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        da9 da9Var = this.c;
        if (da9Var.g) {
            pa9 pa9Var = this.b;
            TL_stars.TL_starGiftUnique themeGift = pa9Var.getThemeGift();
            ArrayList<TLRPC.Reaction> pickedEmoji = pa9Var.getPickedEmoji();
            prc prcVar2 = null;
            r6 = null;
            r6 = null;
            x9c x9cVar = null;
            prcVar2 = null;
            if (themeGift != null) {
                if (!da9Var.e) {
                    long themeGiftSavedId = pa9Var.getThemeGiftSavedId();
                    g8c e = e();
                    if (themeGiftSavedId != 0 && e != null) {
                        x9c x9cVar2 = new x9c();
                        x9cVar2.peer = e;
                        x9cVar2.saved_id = themeGiftSavedId;
                        x9cVar = x9cVar2;
                    }
                } else if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? y9cVar = new y9c();
                    y9cVar.slug = themeGift.slug;
                    x9cVar = y9cVar;
                }
                if (x9cVar == null) {
                    b();
                    return;
                }
                ?? mrcVar = new mrc();
                mrcVar.stargift = x9cVar;
                prcVar2 = new prc();
                prcVar2.stargift = themeGift;
                prcVar = mrcVar;
            } else {
                int themeBackdropIndex = pa9Var.getThemeBackdropIndex();
                if (themeBackdropIndex >= 0 && themeBackdropIndex != pa9.O9) {
                    z = true;
                }
                if (z) {
                    if (w41.h == null) {
                        b();
                        this.H = true;
                        return;
                    }
                } else if (pickedEmoji.isEmpty()) {
                    prcVar = new nrc();
                }
                ?? orcVar = new orc();
                if (z) {
                    orcVar.flags |= 1;
                    orcVar.backdrop_id = w41.h[themeBackdropIndex];
                }
                if (!pickedEmoji.isEmpty()) {
                    orcVar.flags |= 2;
                    orcVar.emojis = pickedEmoji;
                }
                prcVar = orcVar;
            }
            if (prcVar2 == null) {
                prcVar2 = prcVar;
            }
            this.L = prcVar2;
            ea9 ea9Var = new ea9();
            ea9Var.a = prcVar2;
            h(this.a).put(da9Var.f, ea9Var);
            k(this.L);
            this.w = prcVar;
            ca9 ca9Var = this.K;
            nm.r(ca9Var);
            nm.i3(ca9Var, 700L);
        }
    }

    public final void k(hrc hrcVar) {
        int i = this.a;
        mk7 w1 = mk7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            l2d c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = hrcVar;
                cn7.c0(i).r2(c2, false);
                return;
            }
            return;
        }
        dxb P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = hrcVar;
            cn7.c0(i).U1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        ex7.f(i).n(this, ex7.m0);
        ex7.f(i).n(this, ex7.G0);
        ex7.f(i).n(this, ex7.V);
        nm.r(this.J);
        nm.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        mk7 w1 = mk7.w1(this.a);
        mc7 mc7Var = new mc7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        if (w1.V4 != null && r8.expires > System.currentTimeMillis() / 1000) {
            mc7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new cnd((byte) 21), new eg7((Object) w1, (Object) mc7Var, System.currentTimeMillis(), (byte) 9));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        zvd zvdVar = new zvd();
        zvdVar.revoke = z;
        zvdVar.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(zvdVar, new lc((byte) 0), new mg2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            j6e j6eVar = new j6e();
            g8c e = e();
            j6eVar.peer = e;
            j6eVar.theme = this.w;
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
            da9 da9Var = this.c;
            ea9 ea9Var = (ea9) h.get(da9Var.f);
            long j = da9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(j6eVar, new lc((byte) 0), new fi(this, r7, ea9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        u2c u2cVar;
        ca9 ca9Var = this.J;
        nm.r(ca9Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((u2cVar = this.f) != null && u2cVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        nm.i3(ca9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        o3c o3cVar = jx2.r(i).b0;
        if (o3cVar == null) {
            jx2.r(i).B();
            j = 0;
        } else {
            j = o3cVar.noncontact_peers_paid_stars;
        }
        pa9 pa9Var = this.b;
        pa9Var.setFeeStars(j);
        if (j <= 0 || this.e) {
            return;
        }
        this.e = true;
        if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
            this.d = (byte) 2;
            pa9Var.z0 = true;
            pa9Var.A0 = false;
            pa9Var.F0 = 1.0f;
            pa9Var.H0 = 1.0f;
            pa9Var.G0 = 1.0f;
            pa9Var.J0 = true;
            pa9Var.K0 = 1.0f;
            pa9Var.J2 = null;
            pa9Var.K2 = -1;
            pa9Var.t1(false);
            pa9Var.invalidate();
            v2c c = c();
            this.f = c;
            if (c != null) {
                pa9Var.setFreeLink(d(c));
            }
            n(false, false);
        }
    }
}
