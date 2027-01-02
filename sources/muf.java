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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class muf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ muf(VoIPService voIPService, TLObject tLObject, xmc xmcVar, dke dkeVar) {
        this.a = (byte) 3;
        this.b = voIPService;
        this.c = tLObject;
        this.d = xmcVar;
        this.e = dkeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b4g g;
        Object putIfAbsent;
        qbd qbdVar;
        dsb dsbVar;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((bvb) this.d, (TLObject) this.c, (rje) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (l5) this.e, (bvb) this.d);
                return;
            case 2:
                ((VoIPService) this.b).lambda$startOutgoingCall$9((bvb) this.d, (TLObject) this.c, (byte[]) this.e);
                return;
            case 3:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (xmc) this.d, (dke) this.e);
                return;
            case 4:
                ((szf) this.b).O0((LinearLayout) this.d, (c) this.c, (uv5) this.e);
                return;
            case 5:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.d;
                c8 c8Var = (c8) this.c;
                muf mufVar = (muf) this.e;
                y33 y33Var = cVar.h;
                if (y33Var.f() == null || zArr[0]) {
                    return;
                }
                c8Var.setSubtext(y33Var.i());
                mufVar.run();
                zArr[0] = true;
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$signMessage$13((qjf) this.d, (String) this.c, (String) this.e);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.c, (qjf) this.e);
                return;
            case 8:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.c, (ujf) this.e);
                return;
            case 9:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (qjf) this.d, (TL_wallet.walletTransaction) this.c, (String) this.e);
                return;
            case 10:
                n4g n4gVar = (n4g) this.b;
                String str = (String) this.d;
                ck5 ck5Var = (ck5) this.c;
                m4g m4gVar = (m4g) this.e;
                ConcurrentHashMap concurrentHashMap = q4g.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = q4g.c();
                } else {
                    String a = ck5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = q4g.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = q4g.g(q4g.b(ck5Var));
                    }
                }
                pm.h3(new l4g(n4gVar, g, m4gVar));
                return;
            case 11:
                n4g n4gVar2 = (n4g) this.b;
                TLObject tLObject = (TLObject) this.c;
                m4g m4gVar2 = (m4g) this.e;
                bvb bvbVar = (bvb) this.d;
                if ((tLObject instanceof qbd) && (dsbVar = (qbdVar = (qbd) tLObject).document) != null) {
                    m4gVar2.e = dsbVar;
                    m4gVar2.f = qbdVar;
                    n4gVar2.c(m4gVar2);
                    return;
                } else {
                    if (bvbVar != null) {
                        String str2 = m4gVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(n4gVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(b50.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    n4gVar2.a(m4gVar2, null);
                    return;
                }
            default:
                m7g m7gVar = (m7g) this.b;
                ((ArrayDeque) m7gVar.b).addLast(new l7g((ql2) this.d, (zy8) this.c, (RequestTimeDelegate) this.e));
                m7gVar.d0();
                return;
        }
    }

    public /* synthetic */ muf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public /* synthetic */ muf(fq7 fq7Var, TLObject tLObject, Object obj, bvb bvbVar, byte b) {
        this.a = b;
        this.b = fq7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = bvbVar;
    }
}
