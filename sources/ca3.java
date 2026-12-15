// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public interface ca3 extends u93 {
    void addTransferListener(ucc uccVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(ia3 ia3Var);
}
