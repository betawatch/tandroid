// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
