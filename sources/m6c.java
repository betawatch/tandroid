// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class m6c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ m6c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        l6c l6cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                yj7 yj7Var = (yj7) this.d;
                bl4 bl4Var = (bl4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                kl4 kl4Var = (kl4) this.g;
                synchronized (l6c.class) {
                    WeakReference weakReference = l6c.d;
                    l6cVar = weakReference != null ? (l6c) weakReference.get() : null;
                    if (l6cVar == null) {
                        l6c l6cVar2 = new l6c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        l6cVar2.b();
                        l6c.d = new WeakReference(l6cVar2);
                        l6cVar = l6cVar2;
                    }
                }
                return new n6c(yj7Var, l6cVar, new xs9(bl4Var, firebaseMessaging, kl4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (iic) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
