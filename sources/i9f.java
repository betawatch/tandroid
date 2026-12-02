// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i9f {
    public final jd4 a;
    public final AtomicLong b;

    public i9f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new jd4(context, jd4.o, new hqb("mlkit:vision"), q35.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new jd4(context, jd4.o, new hqb("mlkit:natural_language"), q35.c);
                break;
        }
    }
}
