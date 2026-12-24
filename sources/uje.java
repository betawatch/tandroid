// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class uje {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return e6b.h(new e6b(str, list));
        }
        wo6.j("applicationId cannot be null");
        return null;
    }
}
