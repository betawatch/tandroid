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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ose implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ose(nfd nfdVar, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.d = tL_error;
        this.c = tLObject;
        this.e = nfdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f2f g;
        Object putIfAbsent;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (zfd) this.e);
                return;
            case 1:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.d, (TLObject) this.c, (nfd) this.e);
                return;
            case 2:
                ((pxe) this.b).O0((LinearLayout) this.c, (c) this.d, (y66) this.e);
                return;
            case 3:
                c cVar = (c) this.b;
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                ose oseVar = (ose) this.e;
                l93 l93Var = cVar.h;
                if (l93Var.f() == null || zArr[0]) {
                    return;
                }
                c8Var.setSubtext(l93Var.i());
                oseVar.run();
                zArr[0] = true;
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$signMessage$13((jhe) this.c, (String) this.d, (String) this.e);
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (jhe) this.e);
                return;
            case 6:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (nhe) this.e);
                return;
            case 7:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (jhe) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 8:
                r2f r2fVar = (r2f) this.b;
                String str = (String) this.c;
                ru5 ru5Var = (ru5) this.d;
                q2f q2fVar = (q2f) this.e;
                ConcurrentHashMap concurrentHashMap = t2f.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(str)) {
                    g = t2f.c();
                } else {
                    String a = ru5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = t2f.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = t2f.g(t2f.b(ru5Var));
                    }
                }
                an.h3(new p2f(r2fVar, g, q2fVar));
                return;
            case 9:
                r2f r2fVar2 = (r2f) this.b;
                TLObject tLObject = (TLObject) this.c;
                q2f q2fVar2 = (q2f) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    q2fVar2.e = document;
                    q2fVar2.f = tL_wallPaper;
                    r2fVar2.c(q2fVar2);
                    return;
                } else {
                    if (tL_error != null) {
                        String str2 = q2fVar2.b;
                        a.b.getSharedPreferences(ConnectionsManager.getInstance(r2fVar2.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).edit().putLong(w50.i("rejected_", str2), System.currentTimeMillis()).apply();
                    }
                    r2fVar2.a(q2fVar2, null);
                    return;
                }
            default:
                t5f t5fVar = (t5f) this.b;
                ((ArrayDeque) t5fVar.b).addLast(new s5f((oq2) this.c, (ye9) this.d, (RequestTimeDelegate) this.e));
                t5fVar.L();
                return;
        }
    }

    public /* synthetic */ ose(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
