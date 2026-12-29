// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u3i {
    public final if4 a;
    public final AtomicLong b;

    public u3i(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new if4(context, if4.o, new eie("mlkit:vision"), t75.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new if4(context, if4.o, new eie("mlkit:natural_language"), t75.c);
                break;
        }
    }
}
