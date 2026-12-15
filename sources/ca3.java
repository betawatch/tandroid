// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public interface ca3 extends u93 {
    void addTransferListener(ddc ddcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(ia3 ia3Var);
}
