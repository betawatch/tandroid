// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b0i {
    public final hf4 a;
    public final AtomicLong b;

    public b0i(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new hf4(context, hf4.o, new ife("mlkit:vision"), s75.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new hf4(context, hf4.o, new ife("mlkit:natural_language"), s75.c);
                break;
        }
    }
}
