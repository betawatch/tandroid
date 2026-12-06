// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class h8c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ h8c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        g8c g8cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                qk7 qk7Var = (qk7) this.d;
                ol4 ol4Var = (ol4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                xl4 xl4Var = (xl4) this.g;
                synchronized (g8c.class) {
                    WeakReference weakReference = g8c.d;
                    g8cVar = weakReference != null ? (g8c) weakReference.get() : null;
                    if (g8cVar == null) {
                        g8c g8cVar2 = new g8c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        g8cVar2.b();
                        g8c.d = new WeakReference(g8cVar2);
                        g8cVar = g8cVar2;
                    }
                }
                return new i8c(qk7Var, g8cVar, new ou9(ol4Var, firebaseMessaging, xl4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (fkc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
