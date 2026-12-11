// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class obf {
    public final zd4 a;
    public final AtomicLong b;

    public obf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new zd4(context, zd4.o, new ssb("mlkit:vision"), j55.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new zd4(context, zd4.o, new ssb("mlkit:natural_language"), j55.c);
                break;
        }
    }
}
