// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
