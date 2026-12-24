// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ah3 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei9 b;

    public /* synthetic */ ah3(ei9 ei9Var, byte b) {
        this.a = b;
        this.b = ei9Var;
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        ei9 ei9Var = this.b;
        switch (b) {
            case 0:
                return new ch3((Context) rq2Var.a(Context.class), ((hr4) rq2Var.a(hr4.class)).d(), rq2Var.H(bs5.class), rq2Var.c(lj3.class), (Executor) rq2Var.g(ei9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(ei9Var, rq2Var);
                return lambda$getComponents$0;
        }
    }
}
