// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class p44 {
    public static final q44 a;

    static {
        try {
            a = new q44();
        } catch (IOException e) {
            bv3.e("Unable to open emoji.pack", e);
        }
    }
}
