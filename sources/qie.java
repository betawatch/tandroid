// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class qie {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return f5b.h(new f5b(str, list));
        }
        to6.k("applicationId cannot be null");
        return null;
    }
}
