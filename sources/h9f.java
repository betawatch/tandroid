// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h9f {
    public final id4 a;
    public final AtomicLong b;

    public h9f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new id4(context, id4.o, new gqb("mlkit:vision"), p35.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new id4(context, id4.o, new gqb("mlkit:natural_language"), p35.c);
                break;
        }
    }
}
