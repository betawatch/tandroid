// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n5f {
    public final mb4 a;
    public final AtomicLong b;

    public n5f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new mb4(context, mb4.o, new ymb("mlkit:vision"), d15.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new mb4(context, mb4.o, new ymb("mlkit:natural_language"), d15.c);
                break;
        }
    }
}
