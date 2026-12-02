// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class n6c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ n6c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        m6c m6cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                zj7 zj7Var = (zj7) this.d;
                cl4 cl4Var = (cl4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                ll4 ll4Var = (ll4) this.g;
                synchronized (m6c.class) {
                    WeakReference weakReference = m6c.d;
                    m6cVar = weakReference != null ? (m6c) weakReference.get() : null;
                    if (m6cVar == null) {
                        m6c m6cVar2 = new m6c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        m6cVar2.b();
                        m6c.d = new WeakReference(m6cVar2);
                        m6cVar = m6cVar2;
                    }
                }
                return new o6c(zj7Var, m6cVar, new ys9(cl4Var, firebaseMessaging, ll4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (jic) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
