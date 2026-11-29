// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class q3c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q3c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        p3c p3cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                xh7 xh7Var = (xh7) this.d;
                oj4 oj4Var = (oj4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                xj4 xj4Var = (xj4) this.g;
                synchronized (p3c.class) {
                    WeakReference weakReference = p3c.d;
                    p3cVar = weakReference != null ? (p3c) weakReference.get() : null;
                    if (p3cVar == null) {
                        p3c p3cVar2 = new p3c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        p3cVar2.b();
                        p3c.d = new WeakReference(p3cVar2);
                        p3cVar = p3cVar2;
                    }
                }
                return new r3c(xh7Var, p3cVar, new gq9(oj4Var, firebaseMessaging, xj4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (kfc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
