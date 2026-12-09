// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public interface q93 extends i93 {
    void addTransferListener(hbc hbcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(w93 w93Var);
}
