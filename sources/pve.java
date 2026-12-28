// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pve implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pve(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        ove oveVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                im7 im7Var = (im7) this.d;
                dn4 dn4Var = (dn4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                mn4 mn4Var = (mn4) this.g;
                synchronized (ove.class) {
                    WeakReference weakReference = ove.d;
                    ove oveVar2 = weakReference != null ? (ove) weakReference.get() : null;
                    if (oveVar2 == null) {
                        ove oveVar3 = new ove(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        oveVar3.b();
                        ove.d = new WeakReference(oveVar3);
                        oveVar = oveVar3;
                    } else {
                        oveVar = oveVar2;
                    }
                }
                return new qve(im7Var, oveVar, new wa7((Object) dn4Var, (Object) firebaseMessaging, (Object) mn4Var, (byte) 20, (byte) 0), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (w7f) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
