// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public interface p83 extends h83 {
    void addTransferListener(w5c w5cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(v83 v83Var);
}
