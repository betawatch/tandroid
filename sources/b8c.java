// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class b8c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b8c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        a8c a8cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                kk7 kk7Var = (kk7) this.d;
                ml4 ml4Var = (ml4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                vl4 vl4Var = (vl4) this.g;
                synchronized (a8c.class) {
                    WeakReference weakReference = a8c.d;
                    a8cVar = weakReference != null ? (a8c) weakReference.get() : null;
                    if (a8cVar == null) {
                        a8c a8cVar2 = new a8c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        a8cVar2.b();
                        a8c.d = new WeakReference(a8cVar2);
                        a8cVar = a8cVar2;
                    }
                }
                return new c8c(kk7Var, a8cVar, new du9(ml4Var, firebaseMessaging, vl4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (yjc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
