// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class r04 {
    public static final s04 a;

    static {
        try {
            a = new s04();
        } catch (IOException e) {
            vu3.f("Unable to open emoji.pack", e);
        }
    }
}
