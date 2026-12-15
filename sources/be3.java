// default package

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class be3 implements et2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n99 b;

    public /* synthetic */ be3(n99 n99Var, byte b) {
        this.a = b;
        this.b = n99Var;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        n99 n99Var = this.b;
        switch (b) {
            case 0:
                return new de3((Context) mo2Var.a(Context.class), ((jm4) mo2Var.a(jm4.class)).d(), mo2Var.H(am5.class), mo2Var.e(ig3.class), (Executor) mo2Var.l(n99Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(n99Var, mo2Var);
                return lambda$getComponents$0;
        }
    }
}
