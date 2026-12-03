// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public interface h93 extends z83 {
    void addTransferListener(t8c t8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(n93 n93Var);
}
