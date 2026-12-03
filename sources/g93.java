// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public interface g93 extends y83 {
    void addTransferListener(s8c s8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(m93 m93Var);
}
