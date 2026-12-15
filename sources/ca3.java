// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public interface ca3 extends u93 {
    void addTransferListener(bdc bdcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(ia3 ia3Var);
}
