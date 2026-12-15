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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mzc(c cVar, boolean[] zArr, c8 c8Var, mzc mzcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = c8Var;
        this.e = mzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n5d g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((z0d) this.c).H0((LinearLayout) this.d, (c) this.b, (q06) this.e);
                return;
            case 1:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                mzc mzcVar = (mzc) this.e;
                n73 n73Var = cVar.h;
                if (n73Var.f() == null || zArr[0]) {
                    return;
                }
                c8Var.setSubtext(n73Var.i());
                mzcVar.run();
                zArr[0] = true;
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((jmc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (jmc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (nmc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (jmc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                z5d z5dVar = (z5d) this.c;
                String str = (String) this.d;
                wo5 wo5Var = (wo5) this.b;
                y5d y5dVar = (y5d) this.e;
                ConcurrentHashMap concurrentHashMap = b6d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = b6d.c();
                } else {
                    String a = wo5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = b6d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = b6d.g(b6d.b(wo5Var));
                    }
                }
                bm.f3(new x5d(z5dVar, g, y5dVar));
                return;
            case 7:
                z5d z5dVar2 = (z5d) this.c;
                TLObject tLObject = (TLObject) this.d;
                y5d y5dVar2 = (y5d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    y5dVar2.e = document;
                    y5dVar2.f = tL_wallPaper;
                    z5dVar2.c(y5dVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = y5dVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(z5dVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(o40.j("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    z5dVar2.a(y5dVar2, null);
                    return;
                }
            default:
                f9d f9dVar = (f9d) this.c;
                ((ArrayDeque) f9dVar.a).addLast(new e9d((ff1) this.d, (l69) this.b, (RequestTimeDelegate) this.e));
                f9dVar.r();
                return;
        }
    }

    public /* synthetic */ mzc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
