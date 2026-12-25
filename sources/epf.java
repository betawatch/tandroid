// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class epf {
    public final fj4 a;
    public final AtomicLong b;

    public epf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new fj4(context, fj4.o, new l3c("mlkit:vision"), xb5.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new fj4(context, fj4.o, new l3c("mlkit:natural_language"), xb5.c);
                break;
        }
    }
}
