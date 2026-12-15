// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class k6e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return eza.j(new eza(str, list));
        }
        gi6.j("applicationId cannot be null");
        return null;
    }
}
