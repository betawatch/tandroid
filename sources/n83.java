// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public interface n83 extends f83 {
    void addTransferListener(a8c a8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(t83 t83Var);
}
