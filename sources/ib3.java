// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface ib3 extends ab3 {
    void addTransferListener(olc olcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(ob3 ob3Var);
}
