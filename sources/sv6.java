// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
