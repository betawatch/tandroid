// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
