// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ mt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, yxb yxbVar, kv0 kv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = yxbVar;
        this.r = kv0Var;
        this.s = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String h;
        ab5 ab5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.h;
        Object obj4 = this.n;
        Object obj5 = this.e;
        TLObject tLObject = this.f;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((de) obj6).dismiss();
                new ut0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (yxb) obj4, (kv0) obj2, (p) obj).show();
                break;
            case 1:
                eb5 eb5Var = (eb5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                y85 y85Var = (y85) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                xg2 xg2Var = (xg2) obj;
                eb5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = eb5.f(y85Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, eb5Var.f.getCurrentTime());
                    y85Var = y85Var;
                    h = null;
                    ab5Var = new ab5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    y85Var = y85Var;
                    h = eb5.h("decode request", e);
                    ab5Var = null;
                    bm.f3(new lf(eb5Var, ab5Var, xg2Var, h, this.b, this.c, y85Var, (byte) 1));
                    return;
                }
                bm.f3(new lf(eb5Var, ab5Var, xg2Var, h, this.b, this.c, y85Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                l26 l26Var = (l26) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((de) obj6).dismiss();
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        n26.y1 = joinaspeers.peers;
                        long j = this.b;
                        n26.A1 = j;
                        n26.z1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        n26.B1 = i;
                        lj7.s1(i).d4(joinaspeers.chats, false);
                        lj7.s1(k5Var.a).k4(joinaspeers.users, false);
                        n26.A0(context, j, joinaspeers.peers, eVar, this.c, peer, l26Var);
                        break;
                    } else {
                        l26Var.a(lj7.s1(k5Var.a).j1(ab7.C1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                yxb yxbVar = (yxb) obj4;
                m41 m41Var = (m41) obj3;
                Boolean bool = (Boolean) obj2;
                m18 m18Var = (m18) obj;
                ((xmc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    lj7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    lj7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            d7b.v(i2, false).b0(tL_starGiftUnique);
                            hm9.p0(i2, tL_starGiftUnique);
                            if (!v18.p(tL_starGiftUnique)) {
                                v18.u(context2, yxbVar, hi6.M0(v18.f(bool, 2131749579, 2131749578, 2131749578), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(jk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context2);
                                        String M0 = hi6.M0(2131749544, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = bm.V2(hi6.a0(null, null, 2131749545, v18.j(tL_starGiftUnique), v18.k(j3), v18.k(j2)));
                                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(hi6.a0(null, null, 2131749546, v18.k(j2)), new gt6(m18Var, tL_starGiftUnique, (byte) 12));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                v18.v(context2, i2, yxbVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            v18.v(context2, i2, yxbVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ mt0(de deVar, TLObject tLObject, k5 k5Var, l26 l26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = l26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ mt0(eb5 eb5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, y85 y85Var, String str, byte[] bArr, xg2 xg2Var, long j, int i) {
        this.d = eb5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = y85Var;
        this.n = str;
        this.r = bArr;
        this.s = xg2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ mt0(xmc xmcVar, TLObject tLObject, int i, Context context, yxb yxbVar, m41 m41Var, Boolean bool, long j, m18 m18Var) {
        this.d = xmcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = yxbVar;
        this.h = m41Var;
        this.r = bool;
        this.b = j;
        this.s = m18Var;
    }
}
