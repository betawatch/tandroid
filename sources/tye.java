// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tye implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ tye(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        sye syeVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                nn7 nn7Var = (nn7) this.d;
                en4 en4Var = (en4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                nn4 nn4Var = (nn4) this.g;
                synchronized (sye.class) {
                    WeakReference weakReference = sye.d;
                    sye syeVar2 = weakReference != null ? (sye) weakReference.get() : null;
                    if (syeVar2 == null) {
                        sye syeVar3 = new sye(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        syeVar3.b();
                        sye.d = new WeakReference(syeVar3);
                        syeVar = syeVar3;
                    } else {
                        syeVar = syeVar2;
                    }
                }
                return new uye(nn7Var, syeVar, new cc7((Object) en4Var, (Object) firebaseMessaging, (Object) nn4Var, (byte) 20, (byte) 0), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (nbf) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
