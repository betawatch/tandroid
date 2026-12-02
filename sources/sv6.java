// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sv6 extends IOException {
    public final t83 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public sv6(t83 t83Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = t83Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
