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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av0 implements Runnable {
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

    public /* synthetic */ av0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, h8c h8cVar, xw0 xw0Var, o oVar) {
        this.d = efVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = h8cVar;
        this.r = xw0Var;
        this.s = oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String h;
        bh5 bh5Var;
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
                ((ef) obj6).dismiss();
                new iv0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (h8c) obj4, (xw0) obj2, (o) obj).show();
                break;
            case 1:
                fh5 fh5Var = (fh5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                ye5 ye5Var = (ye5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                ej2 ej2Var = (ej2) obj;
                fh5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = fh5.f(ye5Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, fh5Var.f.getCurrentTime());
                    ye5Var = ye5Var;
                    h = null;
                    bh5Var = new bh5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    ye5Var = ye5Var;
                    h = fh5.h("decode request", e);
                    bh5Var = null;
                    cn.g3(new mg(fh5Var, bh5Var, ej2Var, h, this.b, this.c, ye5Var, (byte) 1));
                    return;
                }
                cn.g3(new mg(fh5Var, bh5Var, ej2Var, h, this.b, this.c, ye5Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                b96 b96Var = (b96) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((ef) obj6).dismiss();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        d96.B1 = joinaspeers.peers;
                        long j = this.b;
                        d96.D1 = j;
                        d96.C1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        d96.E1 = i;
                        pq7.v1(i).h4(joinaspeers.chats, false);
                        pq7.v1(k5Var.a).o4(joinaspeers.users, false);
                        d96.B0(context, j, joinaspeers.peers, eVar, this.c, peer, b96Var);
                        break;
                    } else {
                        b96Var.a(pq7.v1(k5Var.a).m1(fi7.F1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                h8c h8cVar = (h8c) obj4;
                d61 d61Var = (d61) obj3;
                Boolean bool = (Boolean) obj2;
                q98 q98Var = (q98) obj;
                ((kyc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    pq7.v1(i2).o4(tL_payments_uniqueStarGift.users, false);
                    pq7.v1(i2).h4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            ygb.v(i2, false).b0(tL_starGiftUnique);
                            zu9.x0(i2, tL_starGiftUnique);
                            if (!z98.p(tL_starGiftUnique)) {
                                z98.u(context2, h8cVar, xo6.M0(z98.f(bool, 2131749509, 2131749508, 2131749508), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(kl.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context2);
                                        String M0 = xo6.M0(2131749474, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = cn.W2(xo6.a0(null, null, 2131749475, z98.j(tL_starGiftUnique), z98.k(j3), z98.k(j2)));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(xo6.a0(null, null, 2131749476, z98.k(j2)), new wu6(q98Var, tL_starGiftUnique, (byte) 14));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                z98.v(context2, i2, h8cVar, d61Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            z98.v(context2, i2, h8cVar, d61Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ av0(ef efVar, TLObject tLObject, k5 k5Var, b96 b96Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = efVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = b96Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ av0(fh5 fh5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, ye5 ye5Var, String str, byte[] bArr, ej2 ej2Var, long j, int i) {
        this.d = fh5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = ye5Var;
        this.n = str;
        this.r = bArr;
        this.s = ej2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ av0(kyc kycVar, TLObject tLObject, int i, Context context, h8c h8cVar, d61 d61Var, Boolean bool, long j, q98 q98Var) {
        this.d = kycVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = h8cVar;
        this.h = d61Var;
        this.r = bool;
        this.b = j;
        this.s = q98Var;
    }
}
