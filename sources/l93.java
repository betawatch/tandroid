// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public interface l93 extends d93 {
    void addTransferListener(nac nacVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(r93 r93Var);
}
