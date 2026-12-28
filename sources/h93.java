// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public interface h93 extends z83 {
    void addTransferListener(yxe yxeVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(n93 n93Var);
}
