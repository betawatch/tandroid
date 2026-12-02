// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i8f {
    public final nc4 a;
    public final AtomicLong b;

    public i8f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new nc4(context, nc4.o, new opb("mlkit:vision"), v25.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new nc4(context, nc4.o, new opb("mlkit:natural_language"), v25.c);
                break;
        }
    }
}
