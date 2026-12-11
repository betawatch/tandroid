// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class nd3 implements ss2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i89 b;

    public /* synthetic */ nd3(i89 i89Var, byte b) {
        this.a = b;
        this.b = i89Var;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        i89 i89Var = this.b;
        switch (b) {
            case 0:
                return new pd3((Context) ao2Var.a(Context.class), ((sl4) ao2Var.a(sl4.class)).d(), ao2Var.G(cl5.class), ao2Var.c(vf3.class), (Executor) ao2Var.f(i89Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(i89Var, ao2Var);
                return lambda$getComponents$0;
        }
    }
}
