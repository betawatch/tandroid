// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class s04 {
    public static final t04 a;

    static {
        try {
            a = new t04();
        } catch (IOException e) {
            wu3.f("Unable to open emoji.pack", e);
        }
    }
}
