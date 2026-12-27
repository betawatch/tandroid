// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e8h {
    public final zi4 a;
    public final AtomicLong b;

    public e8h(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new zi4(context, zi4.o, new nmd("mlkit:vision"), tb5.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new zi4(context, zi4.o, new nmd("mlkit:natural_language"), tb5.c);
                break;
        }
    }
}
