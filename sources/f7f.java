// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f7f {
    public final sb4 a;
    public final AtomicLong b;

    public f7f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new sb4(context, sb4.o, new gob("mlkit:vision"), x15.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new sb4(context, sb4.o, new gob("mlkit:natural_language"), x15.c);
                break;
        }
    }
}
