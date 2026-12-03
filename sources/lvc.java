// default package

import android.widget.LinearLayout;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lvc(c cVar, boolean[] zArr, a8 a8Var, lvc lvcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = a8Var;
        this.e = lvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l1d g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((xwc) this.c).G0((LinearLayout) this.d, (c) this.b, (by5) this.e);
                return;
            case 1:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                lvc lvcVar = (lvc) this.e;
                r63 r63Var = cVar.h;
                if (r63Var.f() == null || zArr[0]) {
                    return;
                }
                a8Var.setSubtext(r63Var.i());
                lvcVar.run();
                zArr[0] = true;
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((iic) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (iic) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (mic) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (iic) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                x1d x1dVar = (x1d) this.c;
                String str = (String) this.d;
                jm5 jm5Var = (jm5) this.b;
                w1d w1dVar = (w1d) this.e;
                ConcurrentHashMap concurrentHashMap = z1d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = z1d.c();
                } else {
                    String a = jm5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = z1d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = z1d.g(z1d.b(jm5Var));
                    }
                }
                ol.d3(new v1d(x1dVar, g, w1dVar));
                return;
            case 7:
                x1d x1dVar2 = (x1d) this.c;
                TLObject tLObject = (TLObject) this.d;
                w1d w1dVar2 = (w1d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    w1dVar2.e = document;
                    w1dVar2.f = tL_wallPaper;
                    x1dVar2.c(w1dVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = w1dVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(x1dVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(z00.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    x1dVar2.a(w1dVar2, null);
                    return;
                }
            default:
                c5d c5dVar = (c5d) this.c;
                ((ArrayDeque) c5dVar.b).addLast(new b5d((dv2) this.d, (s29) this.b, (RequestTimeDelegate) this.e));
                c5dVar.L();
                return;
        }
    }

    public /* synthetic */ lvc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
