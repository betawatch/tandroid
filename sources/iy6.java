// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iy6 extends IOException {
    public final w93 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public iy6(w93 w93Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = w93Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
