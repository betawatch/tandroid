// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f7f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ f7f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        e7f e7fVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                sg7 sg7Var = (sg7) this.d;
                xi4 xi4Var = (xi4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                gj4 gj4Var = (gj4) this.g;
                synchronized (e7f.class) {
                    WeakReference weakReference = e7f.d;
                    e7fVar = weakReference != null ? (e7f) weakReference.get() : null;
                    if (e7fVar == null) {
                        e7f e7fVar2 = new e7f(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        e7fVar2.b();
                        e7f.d = new WeakReference(e7fVar2);
                        e7fVar = e7fVar2;
                    }
                }
                return new g7f(sg7Var, e7fVar, new lu6(xi4Var, firebaseMessaging, gj4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (qjf) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
