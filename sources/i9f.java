// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
