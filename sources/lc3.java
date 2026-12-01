// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class lc3 implements wr2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c59 b;

    public /* synthetic */ lc3(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                return new nc3((Context) dn2Var.a(Context.class), ((ik4) dn2Var.a(ik4.class)).d(), dn2Var.H(pi5.class), dn2Var.c(te3.class), (Executor) dn2Var.f(c59Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(c59Var, dn2Var);
                return lambda$getComponents$0;
        }
    }
}
