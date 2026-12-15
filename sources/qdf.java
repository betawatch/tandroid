// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qdf {
    public final pe4 a;
    public final AtomicLong b;

    public qdf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new pe4(context, pe4.o, new nub("mlkit:vision"), b65.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new pe4(context, pe4.o, new nub("mlkit:natural_language"), b65.c);
                break;
        }
    }
}
