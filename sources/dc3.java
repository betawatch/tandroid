// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface dc3 extends vb3 {
    void addTransferListener(k5e k5eVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(jc3 jc3Var);
}
