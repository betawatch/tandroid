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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt0 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ mt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, cyb cybVar, kv0 kv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = cybVar;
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
        eb5 eb5Var;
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
                new ut0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (cyb) obj4, (kv0) obj2, (p) obj).show();
                break;
            case 1:
                ib5 ib5Var = (ib5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                b95 b95Var = (b95) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                xg2 xg2Var = (xg2) obj;
                ib5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = ib5.f(b95Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, ib5Var.f.getCurrentTime());
                    b95Var = b95Var;
                    h = null;
                    eb5Var = new eb5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    b95Var = b95Var;
                    h = ib5.h("decode request", e);
                    eb5Var = null;
                    bm.f3(new lf(ib5Var, eb5Var, xg2Var, h, this.b, this.c, b95Var, (byte) 1));
                    return;
                }
                bm.f3(new lf(ib5Var, eb5Var, xg2Var, h, this.b, this.c, b95Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                o26 o26Var = (o26) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((de) obj6).dismiss();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        q26.y1 = joinaspeers.peers;
                        long j = this.b;
                        q26.A1 = j;
                        q26.z1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        q26.B1 = i;
                        oj7.s1(i).d4(joinaspeers.chats, false);
                        oj7.s1(k5Var.a).k4(joinaspeers.users, false);
                        q26.A0(context, j, joinaspeers.peers, eVar, this.c, peer, o26Var);
                        break;
                    } else {
                        o26Var.a(oj7.s1(k5Var.a).j1(db7.C1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                cyb cybVar = (cyb) obj4;
                m41 m41Var = (m41) obj3;
                Boolean bool = (Boolean) obj2;
                p18 p18Var = (p18) obj;
                ((cnc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    oj7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    oj7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            g7b.v(i2, false).b0(tL_starGiftUnique);
                            km9.p0(i2, tL_starGiftUnique);
                            if (!y18.p(tL_starGiftUnique)) {
                                y18.u(context2, cybVar, ki6.M0(y18.f(bool, 2131749579, 2131749578, 2131749578), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(jk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context2);
                                        String M0 = ki6.M0(2131749544, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = bm.V2(ki6.a0(null, null, 2131749545, y18.j(tL_starGiftUnique), y18.k(j3), y18.k(j2)));
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(ki6.a0(null, null, 2131749546, y18.k(j2)), new jt6(p18Var, tL_starGiftUnique, (byte) 12));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                y18.v(context2, i2, cybVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            y18.v(context2, i2, cybVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ mt0(de deVar, TLObject tLObject, k5 k5Var, o26 o26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = o26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ mt0(ib5 ib5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, b95 b95Var, String str, byte[] bArr, xg2 xg2Var, long j, int i) {
        this.d = ib5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = b95Var;
        this.n = str;
        this.r = bArr;
        this.s = xg2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ mt0(cnc cncVar, TLObject tLObject, int i, Context context, cyb cybVar, m41 m41Var, Boolean bool, long j, p18 p18Var) {
        this.d = cncVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = cybVar;
        this.h = m41Var;
        this.r = bool;
        this.b = j;
        this.s = p18Var;
    }
}
