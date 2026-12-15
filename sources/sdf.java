// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sdf {
    public final qe4 a;
    public final AtomicLong b;

    public sdf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new qe4(context, qe4.o, new pub("mlkit:vision"), c65.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new qe4(context, qe4.o, new pub("mlkit:natural_language"), c65.c);
                break;
        }
    }
}
