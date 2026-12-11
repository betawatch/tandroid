// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class u8c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ u8c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        t8c t8cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                jl7 jl7Var = (jl7) this.d;
                sl4 sl4Var = (sl4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                bm4 bm4Var = (bm4) this.g;
                synchronized (t8c.class) {
                    WeakReference weakReference = t8c.d;
                    t8cVar = weakReference != null ? (t8c) weakReference.get() : null;
                    if (t8cVar == null) {
                        t8c t8cVar2 = new t8c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        t8cVar2.b();
                        t8c.d = new WeakReference(t8cVar2);
                        t8cVar = t8cVar2;
                    }
                }
                return new v8c(jl7Var, t8cVar, new op9(sl4Var, firebaseMessaging, bm4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (qkc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
