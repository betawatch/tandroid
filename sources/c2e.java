// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class c2e {
    public static String a(String str) {
        List list = null;
        if (str != null) {
            return jpb.f(new jpb(str, list));
        }
        of6.i("applicationId cannot be null");
        return null;
    }
}
