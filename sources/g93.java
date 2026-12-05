// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public interface g93 extends y83 {
    void addTransferListener(hac hacVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(m93 m93Var);
}
