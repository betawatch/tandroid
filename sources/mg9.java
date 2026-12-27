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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mg9 implements m28 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public final jg9 J;
    public final jg9 K;
    public TLRPC.ShareTheme L;
    public final int a;
    public final wg9 b;
    public final kg9 c;
    public byte d = 0;
    public boolean e;
    public TLRPC.TL_exportedNoPaidMessagesToken f;
    public long h;
    public int n;
    public t1c r;
    public long s;
    public TLRPC.ShareTheme w;
    public int x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v1, types: [jg9] */
    /* JADX WARN: Type inference failed for: r1v0, types: [jg9] */
    public mg9(int i, wg9 wg9Var, kg9 kg9Var) {
        final byte b = 0;
        this.J = new Runnable(this) { // from class: jg9
            public final /* synthetic */ mg9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                mg9 mg9Var = this.b;
                switch (b2) {
                    case 0:
                        mg9Var.p();
                        break;
                    default:
                        mg9Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: jg9
            public final /* synthetic */ mg9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                mg9 mg9Var = this.b;
                switch (b22) {
                    case 0:
                        mg9Var.p();
                        break;
                    default:
                        mg9Var.o();
                        break;
                }
            }
        };
        this.a = i;
        this.b = wg9Var;
        this.c = kg9Var;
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
            lk4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        this.L = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        wg9 wg9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList = wg9Var.z1;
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
                tg9 tg9Var = wg9Var.J;
                if (tg9Var.a == 2 && tg9Var.q == i) {
                    return;
                }
                wg9Var.j2 = true;
                wg9Var.M.clear();
                Runnable runnable = wg9Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                wg9Var.P7 = i;
                wg9Var.R7 = wg9Var.k2 ? 1.0f : 0.0f;
                wg9Var.S7 = 1.0f;
                wg9Var.I0(wg9Var.getWidth() / 2.0f, (wg9Var.l() / 2.0f) + wg9Var.m(), i);
                wg9Var.j2 = false;
                return;
            }
        }
        if (!(shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop)) {
            wg9Var.d(wg9.J9);
            return;
        }
        TLRPC.TL_shareThemeEmojiBackdrop tL_shareThemeEmojiBackdrop = (TLRPC.TL_shareThemeEmojiBackdrop) shareTheme;
        int i2 = tL_shareThemeEmojiBackdrop.flags;
        wg9Var.e(tL_shareThemeEmojiBackdrop.backdrop_id, (i2 & 2) != 0 ? tL_shareThemeEmojiBackdrop.emojis : null, (i2 & 1) != 0);
    }

    public final void b() {
        this.w = null;
        an.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        lg9 lg9Var = (lg9) h.get(j);
        if (lg9Var == null || lg9Var.b != 0) {
            return;
        }
        h(i).remove(j);
    }

    public final TLRPC.TL_exportedNoPaidMessagesToken c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = new TLRPC.TL_exportedNoPaidMessagesToken();
        tL_exportedNoPaidMessagesToken.token = string;
        tL_exportedNoPaidMessagesToken.url = f().getString("qrNoPaidUrl", null);
        return tL_exportedNoPaidMessagesToken;
    }

    public final String d(TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken) {
        kg9 kg9Var = this.c;
        String str = kg9Var.a;
        if (!TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) || str == null || kg9Var.d) {
            if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url)) {
                return null;
            }
            return tL_exportedNoPaidMessagesToken.url;
        }
        return str + "?free=" + tL_exportedNoPaidMessagesToken.token;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        long j = this.c.f;
        if (i == q28.m0) {
            r();
            return;
        }
        if (i == q28.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == q28.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        kg9 kg9Var = this.c;
        if (kg9Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer n1 = wp7.w1(this.a).n1(kg9Var.f);
        if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return wp7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        wp7 w1 = wp7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                q28.f(i).b(this, q28.G0);
                w1.t3(0, b2, true);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        q28.f(i).b(this, q28.V);
        ms7.b0(i).I0(O0.id, xg2.T(O0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (this.I) {
            return;
        }
        if (shareTheme == null) {
            shareTheme = new TLRPC.TL_shareThemeDefault();
        }
        int i = this.a;
        lg9 lg9Var = (lg9) h(i).get(j);
        if (lg9Var != null) {
            TLRPC.ShareTheme shareTheme2 = lg9Var.a;
            byte[] q = q(shareTheme);
            byte[] q2 = q(shareTheme2);
            if (q != null && Arrays.equals(q, q2)) {
                h(i).remove(j);
            } else {
                if (lg9Var.b == 0 || SystemClock.elapsedRealtime() - lg9Var.b < 10000) {
                    k(lg9Var.a);
                    return;
                }
                h(i).remove(j);
            }
        }
        if (this.y) {
            return;
        }
        TLRPC.ShareTheme shareTheme3 = this.L;
        if (shareTheme3 == null) {
            wg9 wg9Var = this.b;
            wg9Var.setInstantTheme(true);
            a(shareTheme);
            wg9Var.setInstantTheme(false);
            return;
        }
        byte[] q3 = q(shareTheme);
        byte[] q4 = q(shareTheme3);
        if (q3 == null || !Arrays.equals(q3, q4)) {
            a(shareTheme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.telegram.tgnet.TLRPC$TL_shareThemeDefault] */
    /* JADX WARN: Type inference failed for: r0v12, types: [org.telegram.tgnet.TLRPC$TL_inputShareThemeGift] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLRPC$TL_shareThemeEmojiBackdrop] */
    /* JADX WARN: Type inference failed for: r6v7, types: [o3c, org.telegram.tgnet.TLObject] */
    public final void j() {
        TLRPC.TL_shareThemeGift tL_shareThemeGift;
        this.y = true;
        boolean z = false;
        this.H = false;
        kg9 kg9Var = this.c;
        if (kg9Var.g) {
            wg9 wg9Var = this.b;
            TL_stars.TL_starGiftUnique themeGift = wg9Var.getThemeGift();
            ArrayList<TLRPC.Reaction> pickedEmoji = wg9Var.getPickedEmoji();
            TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
            r6 = null;
            r6 = null;
            n3c n3cVar = null;
            tL_shareThemeGift2 = null;
            if (themeGift != null) {
                if (!kg9Var.e) {
                    long themeGiftSavedId = wg9Var.getThemeGiftSavedId();
                    TLRPC.InputPeer e = e();
                    if (themeGiftSavedId != 0 && e != null) {
                        n3c n3cVar2 = new n3c();
                        n3cVar2.peer = e;
                        n3cVar2.saved_id = themeGiftSavedId;
                        n3cVar = n3cVar2;
                    }
                } else if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? o3cVar = new o3c();
                    o3cVar.slug = themeGift.slug;
                    n3cVar = o3cVar;
                }
                if (n3cVar == null) {
                    b();
                    return;
                }
                ?? tL_inputShareThemeGift = new TLRPC.TL_inputShareThemeGift();
                tL_inputShareThemeGift.stargift = n3cVar;
                tL_shareThemeGift2 = new TLRPC.TL_shareThemeGift();
                tL_shareThemeGift2.stargift = themeGift;
                tL_shareThemeGift = tL_inputShareThemeGift;
            } else {
                int themeBackdropIndex = wg9Var.getThemeBackdropIndex();
                if (themeBackdropIndex >= 0 && themeBackdropIndex != wg9.J9) {
                    z = true;
                }
                if (z) {
                    if (x51.h == null) {
                        b();
                        this.H = true;
                        return;
                    }
                } else if (pickedEmoji.isEmpty()) {
                    tL_shareThemeGift = new TLRPC.TL_shareThemeDefault();
                }
                ?? tL_shareThemeEmojiBackdrop = new TLRPC.TL_shareThemeEmojiBackdrop();
                if (z) {
                    tL_shareThemeEmojiBackdrop.flags |= 1;
                    tL_shareThemeEmojiBackdrop.backdrop_id = x51.h[themeBackdropIndex];
                }
                if (!pickedEmoji.isEmpty()) {
                    tL_shareThemeEmojiBackdrop.flags |= 2;
                    tL_shareThemeEmojiBackdrop.emojis = pickedEmoji;
                }
                tL_shareThemeGift = tL_shareThemeEmojiBackdrop;
            }
            if (tL_shareThemeGift2 == null) {
                tL_shareThemeGift2 = tL_shareThemeGift;
            }
            this.L = tL_shareThemeGift2;
            lg9 lg9Var = new lg9();
            lg9Var.a = tL_shareThemeGift2;
            h(this.a).put(kg9Var.f, lg9Var);
            k(this.L);
            this.w = tL_shareThemeGift;
            jg9 jg9Var = this.K;
            an.r(jg9Var);
            an.i3(jg9Var, 700L);
        }
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        wp7 w1 = wp7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = shareTheme;
                ms7.b0(i).q2(c2, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = shareTheme;
            ms7.b0(i).T1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        q28.f(i).n(this, q28.m0);
        q28.f(i).n(this, q28.G0);
        q28.f(i).n(this, q28.V);
        an.r(this.J);
        an.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        wp7 w1 = wp7.w1(this.a);
        sh7 sh7Var = new sh7(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        if (w1.V4 != null && r8.expires > System.currentTimeMillis() / 1000) {
            sh7Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new sqc((byte) 14), new kl7((Object) w1, (Object) sh7Var, System.currentTimeMillis(), (byte) 8));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        tzc tzcVar = new tzc();
        tzcVar.revoke = z;
        tzcVar.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tzcVar, new oc((byte) 0), new wi2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            ead eadVar = new ead();
            TLRPC.InputPeer e = e();
            eadVar.peer = e;
            eadVar.theme = this.w;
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
            kg9 kg9Var = this.c;
            lg9 lg9Var = (lg9) h.get(kg9Var.f);
            long j = kg9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(eadVar, new oc((byte) 0), new hi(this, r7, lg9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        jg9 jg9Var = this.J;
        an.r(jg9Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        an.i3(jg9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = a03.r(i).b0;
        if (globalPrivacySettings == null) {
            a03.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        wg9 wg9Var = this.b;
        wg9Var.setFeeStars(j);
        if (j <= 0 || this.e) {
            return;
        }
        this.e = true;
        if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
            this.d = (byte) 2;
            wg9Var.z0 = true;
            wg9Var.A0 = false;
            wg9Var.F0 = 1.0f;
            wg9Var.H0 = 1.0f;
            wg9Var.G0 = 1.0f;
            wg9Var.J0 = true;
            wg9Var.K0 = 1.0f;
            wg9Var.E2 = null;
            wg9Var.F2 = -1;
            wg9Var.t1(false);
            wg9Var.invalidate();
            TLRPC.TL_exportedNoPaidMessagesToken c = c();
            this.f = c;
            if (c != null) {
                wg9Var.setFreeLink(d(c));
            }
            n(false, false);
        }
    }
}
