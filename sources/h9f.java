// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class h9f {
    public final jd4 a;
    public final AtomicLong b;

    public h9f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new jd4(context, jd4.o, new hqb("mlkit:vision"), r35.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new jd4(context, jd4.o, new hqb("mlkit:natural_language"), r35.c);
                break;
        }
    }
}
