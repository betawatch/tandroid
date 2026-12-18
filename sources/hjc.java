// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hjc implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hjc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        gjc gjcVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                ds7 ds7Var = (ds7) this.d;
                aq4 aq4Var = (aq4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                jq4 jq4Var = (jq4) this.g;
                synchronized (gjc.class) {
                    WeakReference weakReference = gjc.d;
                    gjcVar = weakReference != null ? (gjc) weakReference.get() : null;
                    if (gjcVar == null) {
                        gjc gjcVar2 = new gjc(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        gjcVar2.b();
                        gjc.d = new WeakReference(gjcVar2);
                        gjcVar = gjcVar2;
                    }
                }
                return new ijc(ds7Var, gjcVar, new e29(aq4Var, firebaseMessaging, jq4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (rvc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
