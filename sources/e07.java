// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e07 extends IOException {
    public final o93 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public e07(o93 o93Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = o93Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
