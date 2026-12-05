// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class r3e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return wqb.j(new wqb(str, list));
        }
        zf6.i("applicationId cannot be null");
        return null;
    }
}
