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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au0 implements Runnable {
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

    public /* synthetic */ au0(ee eeVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, f6c f6cVar, yv0 yv0Var, o oVar) {
        this.d = eeVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = f6cVar;
        this.r = yv0Var;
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
        sf5 sf5Var;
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
                ((ee) obj6).dismiss();
                new iu0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (f6c) obj4, (yv0) obj2, (o) obj).show();
                break;
            case 1:
                wf5 wf5Var = (wf5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                pd5 pd5Var = (pd5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                ai2 ai2Var = (ai2) obj;
                wf5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = wf5.f(pd5Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, wf5Var.f.getCurrentTime());
                    pd5Var = pd5Var;
                    h = null;
                    sf5Var = new sf5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    pd5Var = pd5Var;
                    h = wf5.h("decode request", e);
                    sf5Var = null;
                    cm.f3(new mf(wf5Var, sf5Var, ai2Var, h, this.b, this.c, pd5Var, (byte) 1));
                    return;
                }
                cm.f3(new mf(wf5Var, sf5Var, ai2Var, h, this.b, this.c, pd5Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                t76 t76Var = (t76) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((ee) obj6).dismiss();
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        v76.B1 = joinaspeers.peers;
                        long j = this.b;
                        v76.D1 = j;
                        v76.C1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        v76.E1 = i;
                        ep7.s1(i).d4(joinaspeers.chats, false);
                        ep7.s1(k5Var.a).k4(joinaspeers.users, false);
                        v76.A0(context, j, joinaspeers.peers, eVar, this.c, peer, t76Var);
                        break;
                    } else {
                        t76Var.a(ep7.s1(k5Var.a).j1(ug7.C1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                f6c f6cVar = (f6c) obj4;
                d51 d51Var = (d51) obj3;
                Boolean bool = (Boolean) obj2;
                a88 a88Var = (a88) obj;
                ((yvc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ep7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    ep7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            afb.v(i2, false).b0(tL_starGiftUnique);
                            it9.w0(i2, tL_starGiftUnique);
                            if (!j88.p(tL_starGiftUnique)) {
                                j88.u(context2, f6cVar, on6.M0(j88.f(bool, 2131749555, 2131749554, 2131749554), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(kk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context2);
                                        String M0 = on6.M0(2131749520, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M0;
                                        eeVar.X = cm.V2(on6.a0(null, null, 2131749521, j88.j(tL_starGiftUnique), j88.k(j3), j88.k(j2)));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(on6.a0(null, null, 2131749522, j88.k(j2)), new mt6(a88Var, tL_starGiftUnique, (byte) 13));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                j88.v(context2, i2, f6cVar, d51Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            j88.v(context2, i2, f6cVar, d51Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ au0(ee eeVar, TLObject tLObject, k5 k5Var, t76 t76Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = eeVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = t76Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ au0(wf5 wf5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, pd5 pd5Var, String str, byte[] bArr, ai2 ai2Var, long j, int i) {
        this.d = wf5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = pd5Var;
        this.n = str;
        this.r = bArr;
        this.s = ai2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ au0(yvc yvcVar, TLObject tLObject, int i, Context context, f6c f6cVar, d51 d51Var, Boolean bool, long j, a88 a88Var) {
        this.d = yvcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = f6cVar;
        this.h = d51Var;
        this.r = bool;
        this.b = j;
        this.s = a88Var;
    }
}
