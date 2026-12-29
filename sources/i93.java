// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public interface i93 extends a93 {
    void addTransferListener(b1f b1fVar);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(o93 o93Var);
}
