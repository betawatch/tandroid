// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public interface kc3 extends cc3 {
    void addTransferListener(kmc kmcVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(qc3 qc3Var);
}
