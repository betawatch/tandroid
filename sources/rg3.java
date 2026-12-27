// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rg3 implements dv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg9 b;

    public /* synthetic */ rg3(zg9 zg9Var, byte b) {
        this.a = b;
        this.b = zg9Var;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        zg9 zg9Var = this.b;
        switch (b) {
            case 0:
                return new tg3((Context) iq2Var.a(Context.class), ((xq4) iq2Var.a(xq4.class)).d(), iq2Var.G(qr5.class), iq2Var.c(bj3.class), (Executor) iq2Var.g(zg9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(zg9Var, iq2Var);
                return lambda$getComponents$0;
        }
    }
}
