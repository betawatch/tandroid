// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class g3c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ g3c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        f3c f3cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                bh7 bh7Var = (bh7) this.d;
                gj4 gj4Var = (gj4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                oj4 oj4Var = (oj4) this.g;
                synchronized (f3c.class) {
                    WeakReference weakReference = f3c.d;
                    f3cVar = weakReference != null ? (f3c) weakReference.get() : null;
                    if (f3cVar == null) {
                        f3c f3cVar2 = new f3c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        f3cVar2.b();
                        f3c.d = new WeakReference(f3cVar2);
                        f3cVar = f3cVar2;
                    }
                }
                return new h3c(bh7Var, f3cVar, new uq9(gj4Var, firebaseMessaging, oj4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (zec) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
