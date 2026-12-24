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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it0 implements Runnable {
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

    public /* synthetic */ it0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, k0c k0cVar, gv0 gv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = k0cVar;
        this.r = gv0Var;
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
        lb5 lb5Var;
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
                new qt0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (k0c) obj4, (gv0) obj2, (p) obj).show();
                break;
            case 1:
                pb5 pb5Var = (pb5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                j95 j95Var = (j95) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                xg2 xg2Var = (xg2) obj;
                pb5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = pb5.f(j95Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, pb5Var.f.getCurrentTime());
                    j95Var = j95Var;
                    h = null;
                    lb5Var = new lb5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    j95Var = j95Var;
                    h = pb5.h("decode request", e);
                    lb5Var = null;
                    bm.g3(new lf(pb5Var, lb5Var, xg2Var, h, this.b, this.c, j95Var, (byte) 1));
                    return;
                }
                bm.g3(new lf(pb5Var, lb5Var, xg2Var, h, this.b, this.c, j95Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                z26 z26Var = (z26) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((de) obj6).dismiss();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        b36.y1 = joinaspeers.peers;
                        long j = this.b;
                        b36.A1 = j;
                        b36.z1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        b36.B1 = i;
                        pk7.u1(i).f4(joinaspeers.chats, false);
                        pk7.u1(k5Var.a).m4(joinaspeers.users, false);
                        b36.B0(context, j, joinaspeers.peers, eVar, this.c, peer, z26Var);
                        break;
                    } else {
                        z26Var.a(pk7.u1(k5Var.a).l1(fc7.F1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                k0c k0cVar = (k0c) obj4;
                j41 j41Var = (j41) obj3;
                Boolean bool = (Boolean) obj2;
                d38 d38Var = (d38) obj;
                ((cqc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    pk7.u1(i2).m4(tL_payments_uniqueStarGift.users, false);
                    pk7.u1(i2).f4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            a9b.v(i2, false).b0(tL_starGiftUnique);
                            ho9.q0(i2, tL_starGiftUnique);
                            if (!l38.p(tL_starGiftUnique)) {
                                l38.u(context2, k0cVar, wi6.M0(l38.f(bool, 2131749542, 2131749541, 2131749541), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(jk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context2);
                                        String M0 = wi6.M0(2131749507, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = bm.W2(wi6.a0(null, null, 2131749508, l38.j(tL_starGiftUnique), l38.k(j3), l38.k(j2)));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(wi6.a0(null, null, 2131749509, l38.k(j2)), new yo6(d38Var, tL_starGiftUnique, (byte) 13));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                l38.v(context2, i2, k0cVar, j41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            l38.v(context2, i2, k0cVar, j41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ it0(de deVar, TLObject tLObject, k5 k5Var, z26 z26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = z26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ it0(pb5 pb5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, j95 j95Var, String str, byte[] bArr, xg2 xg2Var, long j, int i) {
        this.d = pb5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = j95Var;
        this.n = str;
        this.r = bArr;
        this.s = xg2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ it0(cqc cqcVar, TLObject tLObject, int i, Context context, k0c k0cVar, j41 j41Var, Boolean bool, long j, d38 d38Var) {
        this.d = cqcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = k0cVar;
        this.h = j41Var;
        this.r = bool;
        this.b = j;
        this.s = d38Var;
    }
}
