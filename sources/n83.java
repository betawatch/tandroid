// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public interface n83 extends f83 {
    void addTransferListener(a8c a8cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(t83 t83Var);
}
