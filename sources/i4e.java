// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class i4e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return sxa.m(new sxa(str, list));
        }
        ih6.i("applicationId cannot be null");
        return null;
    }
}
