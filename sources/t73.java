// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public interface t73 extends l73 {
    void addTransferListener(l9f l9fVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(z73 z73Var);
}
