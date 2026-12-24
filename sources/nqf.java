// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nqf {
    public final hj4 a;
    public final AtomicLong b;

    public nqf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new hj4(context, hj4.o, new r4c("mlkit:vision"), ac5.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new hj4(context, hj4.o, new r4c("mlkit:natural_language"), ac5.c);
                break;
        }
    }
}
