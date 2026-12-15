// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uy6 extends IOException {
    public final ia3 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public uy6(ia3 ia3Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = ia3Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
