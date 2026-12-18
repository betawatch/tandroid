// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nb3 {
    public Uri a;
    public byte b;
    public byte[] c;
    public Map d;
    public long e;
    public long f;
    public String g;
    public byte h;

    public final ob3 a() {
        nif.l(this.a, "The uri must be set.");
        return new ob3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
