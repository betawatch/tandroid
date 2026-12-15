// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gdf {
    public final ne4 a;
    public final AtomicLong b;

    public gdf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new ne4(context, ne4.o, new gub("mlkit:vision"), z55.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new ne4(context, ne4.o, new gub("mlkit:natural_language"), z55.c);
                break;
        }
    }
}
