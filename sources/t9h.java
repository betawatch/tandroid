// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t9h {
    public final aj4 a;
    public final AtomicLong b;

    public t9h(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new aj4(context, aj4.o, new wnd("mlkit:vision"), ub5.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new aj4(context, aj4.o, new wnd("mlkit:natural_language"), ub5.c);
                break;
        }
    }
}
