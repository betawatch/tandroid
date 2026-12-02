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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mvc(c cVar, boolean[] zArr, a8 a8Var, mvc mvcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = a8Var;
        this.e = mvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m1d g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((ywc) this.c).G0((LinearLayout) this.d, (c) this.b, (cy5) this.e);
                return;
            case 1:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                a8 a8Var = (a8) this.d;
                mvc mvcVar = (mvc) this.e;
                r63 r63Var = cVar.h;
                if (r63Var.f() == null || zArr[0]) {
                    return;
                }
                a8Var.setSubtext(r63Var.i());
                mvcVar.run();
                zArr[0] = true;
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((jic) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (jic) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (nic) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (jic) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                y1d y1dVar = (y1d) this.c;
                String str = (String) this.d;
                km5 km5Var = (km5) this.b;
                x1d x1dVar = (x1d) this.e;
                ConcurrentHashMap concurrentHashMap = a2d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = a2d.c();
                } else {
                    String a = km5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = a2d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = a2d.g(a2d.b(km5Var));
                    }
                }
                ol.d3(new w1d(y1dVar, g, x1dVar));
                return;
            case 7:
                y1d y1dVar2 = (y1d) this.c;
                TLObject tLObject = (TLObject) this.d;
                x1d x1dVar2 = (x1d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    x1dVar2.e = document;
                    x1dVar2.f = tL_wallPaper;
                    y1dVar2.c(x1dVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = x1dVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(y1dVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(z00.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    y1dVar2.a(x1dVar2, null);
                    return;
                }
            default:
                d5d d5dVar = (d5d) this.c;
                ((ArrayDeque) d5dVar.b).addLast(new c5d((dv2) this.d, (t29) this.b, (RequestTimeDelegate) this.e));
                d5dVar.L();
                return;
        }
    }

    public /* synthetic */ mvc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
