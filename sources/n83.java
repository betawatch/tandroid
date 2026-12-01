// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public interface n83 extends f83 {
    void addTransferListener(a8c a8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(t83 t83Var);
}
