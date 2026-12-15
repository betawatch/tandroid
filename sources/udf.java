// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class udf {
    public final qe4 a;
    public final AtomicLong b;

    public udf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new qe4(context, qe4.o, new rub("mlkit:vision"), e65.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new qe4(context, qe4.o, new rub("mlkit:natural_language"), e65.c);
                break;
        }
    }
}
