// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public interface t73 extends l73 {
    void addTransferListener(t6c t6cVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(z73 z73Var);
}
