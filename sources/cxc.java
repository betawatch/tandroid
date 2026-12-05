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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cxc(c cVar, boolean[] zArr, b8 b8Var, cxc cxcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = b8Var;
        this.e = cxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c3d g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((pyc) this.c).G0((LinearLayout) this.d, (c) this.b, (ny5) this.e);
                return;
            case 1:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                b8 b8Var = (b8) this.d;
                cxc cxcVar = (cxc) this.e;
                r63 r63Var = cVar.h;
                if (r63Var.f() == null || zArr[0]) {
                    return;
                }
                b8Var.setSubtext(r63Var.i());
                cxcVar.run();
                zArr[0] = true;
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((yjc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (yjc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (ckc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (yjc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                o3d o3dVar = (o3d) this.c;
                String str = (String) this.d;
                sm5 sm5Var = (sm5) this.b;
                n3d n3dVar = (n3d) this.e;
                ConcurrentHashMap concurrentHashMap = q3d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = q3d.c();
                } else {
                    String a = sm5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = q3d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = q3d.g(q3d.b(sm5Var));
                    }
                }
                pl.e3(new m3d(o3dVar, g, n3dVar));
                return;
            case 7:
                o3d o3dVar2 = (o3d) this.c;
                TLObject tLObject = (TLObject) this.d;
                n3d n3dVar2 = (n3d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    n3dVar2.e = document;
                    n3dVar2.f = tL_wallPaper;
                    o3dVar2.c(n3dVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = n3dVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(o3dVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(a10.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    o3dVar2.a(n3dVar2, null);
                    return;
                }
            default:
                s6d s6dVar = (s6d) this.c;
                ((ArrayDeque) s6dVar.b).addLast(new r6d((dv2) this.d, (b49) this.b, (RequestTimeDelegate) this.e));
                s6dVar.L();
                return;
        }
    }

    public /* synthetic */ cxc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
