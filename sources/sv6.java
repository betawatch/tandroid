// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
