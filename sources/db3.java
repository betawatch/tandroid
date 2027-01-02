// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class db3 implements eq2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y19 b;

    public /* synthetic */ db3(y19 y19Var, byte b) {
        this.a = b;
        this.b = y19Var;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        y19 y19Var = this.b;
        switch (b) {
            case 0:
                return new fb3((Context) ll2Var.b(Context.class), ((xi4) ll2Var.b(xi4.class)).d(), ll2Var.K(fh5.class), ll2Var.e(nd3.class), (Executor) ll2Var.h(y19Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(y19Var, ll2Var);
                return lambda$getComponents$0;
        }
    }
}
