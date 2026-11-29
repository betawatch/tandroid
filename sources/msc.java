// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class msc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ msc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fyc g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                gwa gwaVar = (gwa) this.e;
                z53 z53Var = cVar.h;
                if (z53Var.f() == null || zArr[0]) {
                    return;
                }
                a8Var.setSubtext(z53Var.i());
                gwaVar.run();
                zArr[0] = true;
                return;
            case 1:
                ((WalletEngine2) this.b).lambda$signMessage$13((kfc) this.c, (String) this.d, (String) this.e);
                return;
            case 2:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (kfc) this.e);
                return;
            case 3:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (ofc) this.e);
                return;
            case 4:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (kfc) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 5:
                qyc qycVar = (qyc) this.b;
                String str = (String) this.c;
                jk5 jk5Var = (jk5) this.d;
                pyc pycVar = (pyc) this.e;
                ConcurrentHashMap concurrentHashMap = syc.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = syc.c();
                } else {
                    String a = jk5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = syc.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = syc.g(syc.b(jk5Var));
                    }
                }
                hm.c3(new oyc(qycVar, g, pycVar));
                return;
            case 6:
                qyc qycVar2 = (qyc) this.b;
                TLObject tLObject = (TLObject) this.c;
                pyc pycVar2 = (pyc) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    pycVar2.e = document;
                    pycVar2.f = tL_wallPaper;
                    qycVar2.c(pycVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = pycVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(qycVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(b10.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    qycVar2.a(pycVar2, null);
                    return;
                }
            default:
                t1d t1dVar = (t1d) this.b;
                ((ArrayDeque) t1dVar.b).addLast(new s1d((uh2) this.c, (yz8) this.d, (RequestTimeDelegate) this.e));
                t1dVar.L();
                return;
        }
    }
}
