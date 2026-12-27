// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu0 implements Runnable {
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

    public /* synthetic */ uu0(df dfVar, Context context, int i, long j, pmc pmcVar, File[] fileArr, krd krdVar, sw0 sw0Var, o oVar) {
        this.d = dfVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = pmcVar;
        this.h = fileArr;
        this.n = krdVar;
        this.r = sw0Var;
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
        tg5 tg5Var;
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
                ((df) obj6).dismiss();
                new dv0((Context) obj5, this.c, this.b, (pmc) tLObject, ((File[]) obj3)[0], null, (krd) obj4, (sw0) obj2, (o) obj).show();
                break;
            case 1:
                wg5 wg5Var = (wg5) obj6;
                arc arcVar = (arc) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                re5 re5Var = (re5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                vi2 vi2Var = (vi2) obj;
                wg5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = wg5.f(re5Var, arcVar.session, str, bArr, tonconnectrequest.body, wg5Var.f.getCurrentTime());
                    re5Var = re5Var;
                    h = null;
                    tg5Var = new tg5(arcVar, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    re5Var = re5Var;
                    h = wg5.h("decode request", e);
                    tg5Var = null;
                    an.h3(new lg(wg5Var, tg5Var, vi2Var, h, this.b, this.c, re5Var, (byte) 1));
                    return;
                }
                an.h3(new lg(wg5Var, tg5Var, vi2Var, h, this.b, this.c, re5Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                t86 t86Var = (t86) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((df) obj6).dismiss();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                if (tLObject != null) {
                    jpc jpcVar = (jpc) tLObject;
                    if (jpcVar.peers.size() != 1) {
                        v86.B1 = jpcVar.peers;
                        long j = this.b;
                        v86.D1 = j;
                        v86.C1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        v86.E1 = i;
                        kq7.w1(i).j4(jpcVar.chats, false);
                        kq7.w1(k5Var.a).q4(jpcVar.users, false);
                        v86.B0(context, j, jpcVar.peers, eVar, this.c, peer, t86Var);
                        break;
                    } else {
                        t86Var.a(kq7.w1(k5Var.a).n1(vh7.F1(jpcVar.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                krd krdVar = (krd) obj4;
                x51 x51Var = (x51) obj3;
                Boolean bool = (Boolean) obj2;
                l98 l98Var = (l98) obj;
                ((qhe) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    kq7.w1(i2).q4(tL_payments_uniqueStarGift.users, false);
                    kq7.w1(i2).j4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            sgb.v(i2, false).b0(tL_starGiftUnique);
                            uu9.v0(i2, tL_starGiftUnique);
                            if (!u98.p(tL_starGiftUnique)) {
                                u98.u(context2, krdVar, qo6.M0(u98.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(il.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context2);
                                        String M0 = qo6.M0(2131749477, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        dfVar.X = an.X2(qo6.a0(null, null, 2131749478, u98.j(tL_starGiftUnique), u98.k(j3), u98.k(j2)));
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(qo6.a0(null, null, 2131749479, u98.k(j2)), new tt6(l98Var, tL_starGiftUnique, (byte) 15));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                u98.v(context2, i2, krdVar, x51Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            u98.v(context2, i2, krdVar, x51Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ uu0(df dfVar, TLObject tLObject, k5 k5Var, t86 t86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = dfVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = t86Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ uu0(wg5 wg5Var, arc arcVar, TL_wallet.tonConnectRequest tonconnectrequest, re5 re5Var, String str, byte[] bArr, vi2 vi2Var, long j, int i) {
        this.d = wg5Var;
        this.e = arcVar;
        this.f = tonconnectrequest;
        this.h = re5Var;
        this.n = str;
        this.r = bArr;
        this.s = vi2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ uu0(qhe qheVar, TLObject tLObject, int i, Context context, krd krdVar, x51 x51Var, Boolean bool, long j, l98 l98Var) {
        this.d = qheVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = krdVar;
        this.h = x51Var;
        this.r = bool;
        this.b = j;
        this.s = l98Var;
    }
}
