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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public /* synthetic */ uu0(df dfVar, Context context, int i, long j, hlc hlcVar, File[] fileArr, bqd bqdVar, sw0 sw0Var, o oVar) {
        this.d = dfVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = hlcVar;
        this.h = fileArr;
        this.n = bqdVar;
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
        rg5 rg5Var;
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
                new dv0((Context) obj5, this.c, this.b, (hlc) tLObject, ((File[]) obj3)[0], null, (bqd) obj4, (sw0) obj2, (o) obj).show();
                break;
            case 1:
                ug5 ug5Var = (ug5) obj6;
                spc spcVar = (spc) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                qe5 qe5Var = (qe5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                ui2 ui2Var = (ui2) obj;
                ug5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = ug5.f(qe5Var, spcVar.session, str, bArr, tonconnectrequest.body, ug5Var.f.getCurrentTime());
                    qe5Var = qe5Var;
                    h = null;
                    rg5Var = new rg5(spcVar, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    qe5Var = qe5Var;
                    h = ug5.h("decode request", e);
                    rg5Var = null;
                    an.h3(new lg(ug5Var, rg5Var, ui2Var, h, this.b, this.c, qe5Var, (byte) 1));
                    return;
                }
                an.h3(new lg(ug5Var, rg5Var, ui2Var, h, this.b, this.c, qe5Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                r86 r86Var = (r86) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((df) obj6).dismiss();
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                if (tLObject != null) {
                    boc bocVar = (boc) tLObject;
                    if (bocVar.peers.size() != 1) {
                        t86.B1 = bocVar.peers;
                        long j = this.b;
                        t86.D1 = j;
                        t86.C1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        t86.E1 = i;
                        wp7.w1(i).j4(bocVar.chats, false);
                        wp7.w1(k5Var.a).q4(bocVar.users, false);
                        t86.B0(context, j, bocVar.peers, eVar, this.c, peer, r86Var);
                        break;
                    } else {
                        r86Var.a(wp7.w1(k5Var.a).n1(hh7.F1(bocVar.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                bqd bqdVar = (bqd) obj4;
                w51 w51Var = (w51) obj3;
                Boolean bool = (Boolean) obj2;
                o88 o88Var = (o88) obj;
                ((ege) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    wp7.w1(i2).q4(tL_payments_uniqueStarGift.users, false);
                    wp7.w1(i2).j4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            tfb.v(i2, false).b0(tL_starGiftUnique);
                            vt9.v0(i2, tL_starGiftUnique);
                            if (!w88.p(tL_starGiftUnique)) {
                                w88.u(context2, bqdVar, oo6.M0(w88.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(il.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context2);
                                        String M0 = oo6.M0(2131749477, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        dfVar.X = an.X2(oo6.a0(null, null, 2131749478, w88.j(tL_starGiftUnique), w88.k(j3), w88.k(j2)));
                                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(oo6.a0(null, null, 2131749479, w88.k(j2)), new rt6(o88Var, tL_starGiftUnique, (byte) 15));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                w88.v(context2, i2, bqdVar, w51Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            w88.v(context2, i2, bqdVar, w51Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ uu0(df dfVar, TLObject tLObject, k5 k5Var, r86 r86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = dfVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = r86Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ uu0(ug5 ug5Var, spc spcVar, TL_wallet.tonConnectRequest tonconnectrequest, qe5 qe5Var, String str, byte[] bArr, ui2 ui2Var, long j, int i) {
        this.d = ug5Var;
        this.e = spcVar;
        this.f = tonconnectrequest;
        this.h = qe5Var;
        this.n = str;
        this.r = bArr;
        this.s = ui2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ uu0(ege egeVar, TLObject tLObject, int i, Context context, bqd bqdVar, w51 w51Var, Boolean bool, long j, o88 o88Var) {
        this.d = egeVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = bqdVar;
        this.h = w51Var;
        this.r = bool;
        this.b = j;
        this.s = o88Var;
    }
}
