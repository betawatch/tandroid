// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cbf {
    public final wd4 a;
    public final AtomicLong b;

    public cbf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new wd4(context, wd4.o, new bsb("mlkit:vision"), f45.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new wd4(context, wd4.o, new bsb("mlkit:natural_language"), f45.c);
                break;
        }
    }
}
