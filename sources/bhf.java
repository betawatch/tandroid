// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bhf {
    public final ne4 a;
    public final AtomicLong b;

    public bhf(Context context, byte b) {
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
