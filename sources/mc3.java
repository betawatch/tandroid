// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface mc3 extends ec3 {
    void addTransferListener(snc sncVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(sc3 sc3Var);
}
