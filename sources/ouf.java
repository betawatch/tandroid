// default package

import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ouf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ouf(VoIPService voIPService, TLObject tLObject, znc zncVar, vje vjeVar) {
        this.a = (byte) 3;
        this.b = voIPService;
        this.c = tLObject;
        this.d = zncVar;
        this.e = vjeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e4g g;
        Object putIfAbsent;
        mbd mbdVar;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((jxb) this.d, (TLObject) this.c, (jje) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (l5) this.e, (jxb) this.d);
                return;
            case 2:
                ((VoIPService) this.b).lambda$startOutgoingCall$9((jxb) this.d, (TLObject) this.c, (byte[]) this.e);
                return;
            case 3:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (znc) this.d, (vje) this.e);
                return;
            case 4:
                ((wzf) this.b).O0((LinearLayout) this.d, (c) this.c, (wx5) this.e);
                return;
            case 5:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.d;
                c8 c8Var = (c8) this.c;
                ouf oufVar = (ouf) this.e;
                b53 b53Var = cVar.h;
                if (b53Var.f() == null || zArr[0]) {
                    return;
                }
                c8Var.setSubtext(b53Var.i());
                oufVar.run();
                zArr[0] = true;
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$signMessage$13((rjf) this.d, (String) this.c, (String) this.e);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.c, (rjf) this.e);
                return;
            case 8:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.c, (vjf) this.e);
                return;
            case 9:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (rjf) this.d, (TL_wallet.walletTransaction) this.c, (String) this.e);
                return;
            case 10:
                q4g q4gVar = (q4g) this.b;
                String str = (String) this.d;
                am5 am5Var = (am5) this.c;
                p4g p4gVar = (p4g) this.e;
                ConcurrentHashMap concurrentHashMap = s4g.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = s4g.c();
                } else {
                    String a = am5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = s4g.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = s4g.g(s4g.b(am5Var));
                    }
                }
                pm.h3(new o4g(q4gVar, g, p4gVar));
                return;
            case 11:
                q4g q4gVar2 = (q4g) this.b;
                TLObject tLObject = (TLObject) this.c;
                p4g p4gVar2 = (p4g) this.e;
                jxb jxbVar = (jxb) this.d;
                if ((tLObject instanceof mbd) && (document = (mbdVar = (mbd) tLObject).document) != null) {
                    p4gVar2.e = document;
                    p4gVar2.f = mbdVar;
                    q4gVar2.c(p4gVar2);
                    return;
                } else {
                    if (jxbVar != null) {
                        String str2 = p4gVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(q4gVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(c50.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    q4gVar2.a(p4gVar2, null);
                    return;
                }
            default:
                r7g r7gVar = (r7g) this.b;
                ((ArrayDeque) r7gVar.a).addLast(new q7g((mm2) this.d, (i29) this.c, (RequestTimeDelegate) this.e));
                r7gVar.P();
                return;
        }
    }

    public /* synthetic */ ouf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ouf(ss7 ss7Var, TLObject tLObject, Object obj, jxb jxbVar, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = jxbVar;
    }
}
