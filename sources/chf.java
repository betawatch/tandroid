// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class chf {
    public final ne4 a;
    public final AtomicLong b;

    public chf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new ne4(context, ne4.o, new xwb("mlkit:vision"), m65.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new ne4(context, ne4.o, new xwb("mlkit:natural_language"), m65.c);
                break;
        }
    }
}
