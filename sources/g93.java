// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public interface g93 extends y83 {
    void addTransferListener(t8c t8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(m93 m93Var);
}
