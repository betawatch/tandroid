// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rb3 implements dr2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y39 b;

    public /* synthetic */ rb3(y39 y39Var, byte b) {
        this.a = b;
        this.b = y39Var;
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        y39 y39Var = this.b;
        switch (b) {
            case 0:
                return new tb3((Context) km2Var.a(Context.class), ((mj4) km2Var.a(mj4.class)).d(), km2Var.G(sh5.class), km2Var.d(yd3.class), (Executor) km2Var.h(y39Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(y39Var, km2Var);
                return lambda$getComponents$0;
        }
    }
}
