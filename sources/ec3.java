// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public interface ec3 extends wb3 {
    void addTransferListener(w6e w6eVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(kc3 kc3Var);
}
