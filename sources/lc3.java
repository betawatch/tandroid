// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
