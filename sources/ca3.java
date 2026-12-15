// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public interface ca3 extends u93 {
    void addTransferListener(fdc fdcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(ia3 ia3Var);
}
