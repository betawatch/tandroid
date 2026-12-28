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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m89 implements uv7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public final j89 J;
    public final j89 K;
    public poc L;
    public final int a;
    public final w89 b;
    public final k89 c;
    public byte d = 0;
    public boolean e;
    public d0c f;
    public long h;
    public int n;
    public b0c r;
    public long s;
    public poc w;
    public int x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v1, types: [j89] */
    /* JADX WARN: Type inference failed for: r1v0, types: [j89] */
    public m89(int i, w89 w89Var, k89 k89Var) {
        final byte b = 0;
        this.J = new Runnable(this) { // from class: j89
            public final /* synthetic */ m89 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                m89 m89Var = this.b;
                switch (b2) {
                    case 0:
                        m89Var.p();
                        break;
                    default:
                        m89Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: j89
            public final /* synthetic */ m89 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                m89 m89Var = this.b;
                switch (b22) {
                    case 0:
                        m89Var.p();
                        break;
                    default:
                        m89Var.o();
                        break;
                }
            }
        };
        this.a = i;
        this.b = w89Var;
        this.c = k89Var;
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
            tg4.g(e, true);
            return null;
        }
    }

    public final void a(poc pocVar) {
        this.L = pocVar;
        boolean z = pocVar instanceof xoc;
        w89 w89Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((xoc) pocVar).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList = w89Var.z1;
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
                t89 t89Var = w89Var.J;
                if (t89Var.a == 2 && t89Var.q == i) {
                    return;
                }
                w89Var.j2 = true;
                w89Var.M.clear();
                Runnable runnable = w89Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                w89Var.P7 = i;
                w89Var.R7 = w89Var.k2 ? 1.0f : 0.0f;
                w89Var.S7 = 1.0f;
                w89Var.I0(w89Var.getWidth() / 2.0f, (w89Var.l() / 2.0f) + w89Var.m(), i);
                w89Var.j2 = false;
                return;
            }
        }
        if (!(pocVar instanceof woc)) {
            w89Var.d(w89.J9);
            return;
        }
        woc wocVar = (woc) pocVar;
        int i2 = wocVar.flags;
        w89Var.e(wocVar.backdrop_id, (i2 & 2) != 0 ? wocVar.emojis : null, (i2 & 1) != 0);
    }

    public final void b() {
        this.w = null;
        nm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        l89 l89Var = (l89) h.get(j);
        if (l89Var == null || l89Var.b != 0) {
            return;
        }
        h(i).remove(j);
    }

    public final e0c c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        e0c e0cVar = new e0c();
        e0cVar.token = string;
        e0cVar.url = f().getString("qrNoPaidUrl", null);
        return e0cVar;
    }

    public final String d(d0c d0cVar) {
        k89 k89Var = this.c;
        String str = k89Var.a;
        if (!TextUtils.isEmpty(d0cVar.url) || str == null || k89Var.d) {
            if (TextUtils.isEmpty(d0cVar.url)) {
                return null;
            }
            return d0cVar.url;
        }
        return str + "?free=" + d0cVar.token;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vub vubVar;
        long j = this.c.f;
        if (i == yv7.m0) {
            r();
            return;
        }
        if (i == yv7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((rzc) objArr[1]).share_theme);
            }
        } else if (i == yv7.V && (vubVar = (vub) objArr[0]) != null && (-vubVar.id) == j) {
            i(vubVar.share_theme);
        }
    }

    public final p5c e() {
        k89 k89Var = this.c;
        if (k89Var.e) {
            return new y5c();
        }
        p5c n1 = gj7.w1(this.a).n1(k89Var.f);
        if (n1 instanceof x5c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return gj7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            qzc b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                yv7.f(i).b(this, yv7.G0);
                w1.t3(0, b2, true);
                return;
            }
            return;
        }
        tub O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        yv7.f(i).b(this, yv7.V);
        xl7.b0(i).I0(O0.id, pe2.T(O0), null, true, false, 0);
    }

    public final void i(poc pocVar) {
        long j = this.c.f;
        if (this.I) {
            return;
        }
        if (pocVar == null) {
            pocVar = new voc();
        }
        int i = this.a;
        l89 l89Var = (l89) h(i).get(j);
        if (l89Var != null) {
            poc pocVar2 = l89Var.a;
            byte[] q = q(pocVar);
            byte[] q2 = q(pocVar2);
            if (q != null && Arrays.equals(q, q2)) {
                h(i).remove(j);
            } else {
                if (l89Var.b == 0 || SystemClock.elapsedRealtime() - l89Var.b < 10000) {
                    k(l89Var.a);
                    return;
                }
                h(i).remove(j);
            }
        }
        if (this.y) {
            return;
        }
        poc pocVar3 = this.L;
        if (pocVar3 == null) {
            w89 w89Var = this.b;
            w89Var.setInstantTheme(true);
            a(pocVar);
            w89Var.setInstantTheme(false);
            return;
        }
        byte[] q3 = q(pocVar);
        byte[] q4 = q(pocVar3);
        if (q3 == null || !Arrays.equals(q3, q4)) {
            a(pocVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v12, types: [org.telegram.tgnet.TLObject, uoc] */
    /* JADX WARN: Type inference failed for: r4v2, types: [woc] */
    /* JADX WARN: Type inference failed for: r6v7, types: [h7c, org.telegram.tgnet.TLObject] */
    public final void j() {
        xoc xocVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        k89 k89Var = this.c;
        if (k89Var.g) {
            w89 w89Var = this.b;
            TL_stars.TL_starGiftUnique themeGift = w89Var.getThemeGift();
            ArrayList<TLRPC.Reaction> pickedEmoji = w89Var.getPickedEmoji();
            xoc xocVar2 = null;
            r6 = null;
            r6 = null;
            g7c g7cVar = null;
            xocVar2 = null;
            if (themeGift != null) {
                if (!k89Var.e) {
                    long themeGiftSavedId = w89Var.getThemeGiftSavedId();
                    p5c e = e();
                    if (themeGiftSavedId != 0 && e != null) {
                        g7c g7cVar2 = new g7c();
                        g7cVar2.peer = e;
                        g7cVar2.saved_id = themeGiftSavedId;
                        g7cVar = g7cVar2;
                    }
                } else if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? h7cVar = new h7c();
                    h7cVar.slug = themeGift.slug;
                    g7cVar = h7cVar;
                }
                if (g7cVar == null) {
                    b();
                    return;
                }
                ?? uocVar = new uoc();
                uocVar.stargift = g7cVar;
                xocVar2 = new xoc();
                xocVar2.stargift = themeGift;
                xocVar = uocVar;
            } else {
                int themeBackdropIndex = w89Var.getThemeBackdropIndex();
                if (themeBackdropIndex >= 0 && themeBackdropIndex != w89.J9) {
                    z = true;
                }
                if (z) {
                    if (v41.h == null) {
                        b();
                        this.H = true;
                        return;
                    }
                } else if (pickedEmoji.isEmpty()) {
                    xocVar = new voc();
                }
                ?? wocVar = new woc();
                if (z) {
                    wocVar.flags |= 1;
                    wocVar.backdrop_id = v41.h[themeBackdropIndex];
                }
                if (!pickedEmoji.isEmpty()) {
                    wocVar.flags |= 2;
                    wocVar.emojis = pickedEmoji;
                }
                xocVar = wocVar;
            }
            if (xocVar2 == null) {
                xocVar2 = xocVar;
            }
            this.L = xocVar2;
            l89 l89Var = new l89();
            l89Var.a = xocVar2;
            h(this.a).put(k89Var.f, l89Var);
            k(this.L);
            this.w = xocVar;
            j89 j89Var = this.K;
            nm.r(j89Var);
            nm.i3(j89Var, 700L);
        }
    }

    public final void k(poc pocVar) {
        int i = this.a;
        gj7 w1 = gj7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            rzc c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = pocVar;
                xl7.b0(i).q2(c2, false);
                return;
            }
            return;
        }
        vub P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = pocVar;
            xl7.b0(i).T1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        yv7.f(i).n(this, yv7.m0);
        yv7.f(i).n(this, yv7.G0);
        yv7.f(i).n(this, yv7.V);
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
        gj7 w1 = gj7.w1(this.a);
        gb7 gb7Var = new gb7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        if (w1.V4 != null && r8.expires > System.currentTimeMillis() / 1000) {
            gb7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new hkd((byte) 21), new xe7((Object) w1, (Object) gb7Var, System.currentTimeMillis(), (byte) 9));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        etd etdVar = new etd();
        etdVar.revoke = z;
        etdVar.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(etdVar, new lc((byte) 0), new lg2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            m3e m3eVar = new m3e();
            p5c e = e();
            m3eVar.peer = e;
            m3eVar.theme = this.w;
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
            k89 k89Var = this.c;
            l89 l89Var = (l89) h.get(k89Var.f);
            long j = k89Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(m3eVar, new lc((byte) 0), new fi(this, r7, l89Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        d0c d0cVar;
        j89 j89Var = this.J;
        nm.r(j89Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((d0cVar = this.f) != null && d0cVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        nm.i3(j89Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        x0c x0cVar = hx2.r(i).b0;
        if (x0cVar == null) {
            hx2.r(i).B();
            j = 0;
        } else {
            j = x0cVar.noncontact_peers_paid_stars;
        }
        w89 w89Var = this.b;
        w89Var.setFeeStars(j);
        if (j <= 0 || this.e) {
            return;
        }
        this.e = true;
        if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
            this.d = (byte) 2;
            w89Var.z0 = true;
            w89Var.A0 = false;
            w89Var.F0 = 1.0f;
            w89Var.H0 = 1.0f;
            w89Var.G0 = 1.0f;
            w89Var.J0 = true;
            w89Var.K0 = 1.0f;
            w89Var.E2 = null;
            w89Var.F2 = -1;
            w89Var.t1(false);
            w89Var.invalidate();
            e0c c = c();
            this.f = c;
            if (c != null) {
                w89Var.setFreeLink(d(c));
            }
            n(false, false);
        }
    }
}
