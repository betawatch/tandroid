// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n4c implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ n4c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        m4c m4cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                ei7 ei7Var = (ei7) this.d;
                mj4 mj4Var = (mj4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                vj4 vj4Var = (vj4) this.g;
                synchronized (m4c.class) {
                    WeakReference weakReference = m4c.d;
                    m4cVar = weakReference != null ? (m4c) weakReference.get() : null;
                    if (m4cVar == null) {
                        m4c m4cVar2 = new m4c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        m4cVar2.b();
                        m4c.d = new WeakReference(m4cVar2);
                        m4cVar = m4cVar2;
                    }
                }
                return new o4c(ei7Var, m4cVar, new er9(mj4Var, firebaseMessaging, vj4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (ggc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
