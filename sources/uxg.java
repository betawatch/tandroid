// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class uxg {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return i2i.a(new i2i(str, list));
        }
        ej6.j("applicationId cannot be null");
        return null;
    }
}
