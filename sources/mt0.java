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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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

    public /* synthetic */ mt0(ce ceVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, ewb ewbVar, kv0 kv0Var, p pVar) {
        this.d = ceVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = ewbVar;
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
        ha5 ha5Var;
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
                ((ce) obj6).dismiss();
                new ut0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (ewb) obj4, (kv0) obj2, (p) obj).show();
                break;
            case 1:
                la5 la5Var = (la5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                g85 g85Var = (g85) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                og2 og2Var = (og2) obj;
                la5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = la5.f(g85Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, la5Var.f.getCurrentTime());
                    g85Var = g85Var;
                    h = null;
                    ha5Var = new ha5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    g85Var = g85Var;
                    h = la5.h("decode request", e);
                    ha5Var = null;
                    am.f3(new kf(la5Var, ha5Var, og2Var, h, this.b, this.c, g85Var, (byte) 1));
                    return;
                }
                am.f3(new kf(la5Var, ha5Var, og2Var, h, this.b, this.c, g85Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                n16 n16Var = (n16) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((ce) obj6).dismiss();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        p16.y1 = joinaspeers.peers;
                        long j = this.b;
                        p16.A1 = j;
                        p16.z1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        p16.B1 = i;
                        li7.s1(i).d4(joinaspeers.chats, false);
                        li7.s1(k5Var.a).k4(joinaspeers.users, false);
                        p16.A0(context, j, joinaspeers.peers, eVar, this.c, peer, n16Var);
                        break;
                    } else {
                        n16Var.a(li7.s1(k5Var.a).j1(ca7.C1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                ewb ewbVar = (ewb) obj4;
                m41 m41Var = (m41) obj3;
                Boolean bool = (Boolean) obj2;
                e08 e08Var = (e08) obj;
                ((zza) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    li7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    li7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            o5b.v(i2, false).b0(tL_starGiftUnique);
                            bl9.q0(i2, tL_starGiftUnique);
                            if (!q08.p(tL_starGiftUnique)) {
                                q08.u(context2, ewbVar, jh6.M0(q08.f(bool, 2131749588, 2131749587, 2131749587), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(ik.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context2);
                                        String M0 = jh6.M0(2131749553, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M0;
                                        ceVar.U = am.V2(jh6.a0(null, null, 2131749554, q08.j(tL_starGiftUnique), q08.k(j3), q08.k(j2)));
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        alertDialog$Builder.j(jh6.a0(null, null, 2131749555, q08.k(j2)), new ms6(e08Var, tL_starGiftUnique, (byte) 11));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                q08.v(context2, i2, ewbVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            q08.v(context2, i2, ewbVar, m41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ mt0(ce ceVar, TLObject tLObject, k5 k5Var, n16 n16Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = ceVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = n16Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ mt0(la5 la5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, g85 g85Var, String str, byte[] bArr, og2 og2Var, long j, int i) {
        this.d = la5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = g85Var;
        this.n = str;
        this.r = bArr;
        this.s = og2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ mt0(zza zzaVar, TLObject tLObject, int i, Context context, ewb ewbVar, m41 m41Var, Boolean bool, long j, e08 e08Var) {
        this.d = zzaVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = ewbVar;
        this.h = m41Var;
        this.r = bool;
        this.b = j;
        this.s = e08Var;
    }
}
