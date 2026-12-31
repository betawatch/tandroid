// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ibi {
    public final fd4 a;
    public final AtomicLong b;

    public ibi(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new fd4(context, fd4.o, new gre("mlkit:vision"), y45.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new fd4(context, fd4.o, new gre("mlkit:natural_language"), y45.c);
                break;
        }
    }
}
