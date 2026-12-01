// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public interface n83 extends f83 {
    void addTransferListener(y7c y7cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(t83 t83Var);
}
