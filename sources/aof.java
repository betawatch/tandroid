// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aof {
    public final di4 a;
    public final AtomicLong b;

    public aof(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new di4(context, di4.o, new q2c("mlkit:vision"), sa5.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new di4(context, di4.o, new q2c("mlkit:natural_language"), sa5.c);
                break;
        }
    }
}
