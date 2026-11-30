// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public interface q73 extends i73 {
    void addTransferListener(m5c m5cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(w73 w73Var);
}
