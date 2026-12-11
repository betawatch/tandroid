// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public interface o93 extends g93 {
    void addTransferListener(bbc bbcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(u93 u93Var);
}
