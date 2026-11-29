// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nu6 extends IOException {
    public final v83 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public nu6(v83 v83Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = v83Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
