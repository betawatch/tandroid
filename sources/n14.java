// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class n14 {
    public static final o14 a;

    static {
        try {
            a = new o14();
        } catch (IOException e) {
            bs3.e("Unable to open emoji.pack", e);
        }
    }
}
