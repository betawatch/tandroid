// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class b2e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return jpb.f(new jpb(str, list));
        }
        pf6.i("applicationId cannot be null");
        return null;
    }
}
