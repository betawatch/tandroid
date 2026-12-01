// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h8f {
    public final oc4 a;
    public final AtomicLong b;

    public h8f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new oc4(context, oc4.o, new mpb("mlkit:vision"), w25.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new oc4(context, oc4.o, new mpb("mlkit:natural_language"), w25.c);
                break;
        }
    }
}
