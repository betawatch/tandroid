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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public /* synthetic */ mt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, ayb aybVar, kv0 kv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = aybVar;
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
        bb5 bb5Var;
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
                new ut0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (ayb) obj4, (kv0) obj2, (p) obj).show();
                break;
            case 1:
                fb5 fb5Var = (fb5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                z85 z85Var = (z85) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                xg2 xg2Var = (xg2) obj;
                fb5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = fb5.f(z85Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, fb5Var.f.getCurrentTime());
                    z85Var = z85Var;
                    h = null;
                    bb5Var = new bb5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    z85Var = z85Var;
                    h = fb5.h("decode request", e);
                    bb5Var = null;
                    bm.f3(new lf(fb5Var, bb5Var, xg2Var, h, this.b, this.c, z85Var, (byte) 1));
                    return;
                }
                bm.f3(new lf(fb5Var, bb5Var, xg2Var, h, this.b, this.c, z85Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                m26 m26Var = (m26) obj4;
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
                        o26.y1 = joinaspeers.peers;
                        long j = this.b;
                        o26.A1 = j;
                        o26.z1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        o26.B1 = i;
                        mj7.s1(i).d4(joinaspeers.chats, false);
                        mj7.s1(k5Var.a).k4(joinaspeers.users, false);
                        o26.A0(context, j, joinaspeers.peers, eVar, this.c, peer, m26Var);
                        break;
                    } else {
                        m26Var.a(mj7.s1(k5Var.a).j1(bb7.C1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                ayb aybVar = (ayb) obj4;
                m41 m41Var = (m41) obj3;
                Boolean bool = (Boolean) obj2;
                n18 n18Var = (n18) obj;
                ((zmc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    mj7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    mj7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            e7b.v(i2, false).b0(tL_starGiftUnique);
                            im9.p0(i2, tL_starGiftUnique);
                            if (!w18.p(tL_starGiftUnique)) {
                                w18.u(context2, aybVar, ii6.M0(w18.f(bool, 2131749579, 2131749578, 2131749578), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(jk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context2);
                                        String M0 = ii6.M0(2131749544, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = bm.V2(ii6.a0(null, null, 2131749545, w18.j(tL_starGiftUnique), w18.k(j3), w18.k(j2)));
                                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(ii6.a0(null, null, 2131749546, w18.k(j2)), new ht6(n18Var, tL_starGiftUnique, (byte) 12));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                w18.v(context2, i2, aybVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            w18.v(context2, i2, aybVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ mt0(de deVar, TLObject tLObject, k5 k5Var, m26 m26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = m26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ mt0(fb5 fb5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, z85 z85Var, String str, byte[] bArr, xg2 xg2Var, long j, int i) {
        this.d = fb5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = z85Var;
        this.n = str;
        this.r = bArr;
        this.s = xg2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ mt0(zmc zmcVar, TLObject tLObject, int i, Context context, ayb aybVar, m41 m41Var, Boolean bool, long j, n18 n18Var) {
        this.d = zmcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = aybVar;
        this.h = m41Var;
        this.r = bool;
        this.b = j;
        this.s = n18Var;
    }
}
