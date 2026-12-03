// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public interface h93 extends z83 {
    void addTransferListener(t8c t8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(n93 n93Var);
}
