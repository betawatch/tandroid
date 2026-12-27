// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h57 extends IOException {
    public final jc3 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public h57(jc3 jc3Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = jc3Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
