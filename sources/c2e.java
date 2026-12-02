// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
