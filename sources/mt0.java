// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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

    public /* synthetic */ mt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, iwb iwbVar, kv0 kv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = iwbVar;
        this.r = kv0Var;
        this.s = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String h;
        ia5 ia5Var;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.h;
        TLObject tLObject = this.f;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((de) obj6).dismiss();
                new ut0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (iwb) obj4, (kv0) obj2, (p) obj).show();
                break;
            case 1:
                ma5 ma5Var = (ma5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                h85 h85Var = (h85) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                pg2 pg2Var = (pg2) obj;
                ma5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = ma5.f(h85Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, ma5Var.f.getCurrentTime());
                    h85Var = h85Var;
                    h = null;
                    ia5Var = new ia5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    h85Var = h85Var;
                    h = ma5.h("decode request", e);
                    ia5Var = null;
                    bm.f3(new lf(ma5Var, ia5Var, pg2Var, h, this.b, this.c, h85Var, (byte) 1));
                    return;
                }
                bm.f3(new lf(ma5Var, ia5Var, pg2Var, h, this.b, this.c, h85Var, (byte) 1));
            default:
                k5 k5Var = (k5) obj5;
                p16 p16Var = (p16) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((de) obj6).dismiss();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        r16.y1 = joinaspeers.peers;
                        long j = this.b;
                        r16.A1 = j;
                        r16.z1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        r16.B1 = i;
                        xi7.s1(i).d4(joinaspeers.chats, false);
                        xi7.s1(k5Var.a).k4(joinaspeers.users, false);
                        r16.A0(context, j, joinaspeers.peers, eVar, this.c, peer, p16Var);
                        break;
                    } else {
                        p16Var.a(xi7.s1(k5Var.a).j1(pa7.C1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mt0(de deVar, TLObject tLObject, k5 k5Var, p16 p16Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = p16Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ mt0(ma5 ma5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, h85 h85Var, String str, byte[] bArr, pg2 pg2Var, long j, int i) {
        this.d = ma5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = h85Var;
        this.n = str;
        this.r = bArr;
        this.s = pg2Var;
        this.b = j;
        this.c = i;
    }
}
