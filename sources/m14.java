// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class m14 {
    public static final n14 a;

    static {
        try {
            a = new n14();
        } catch (IOException e) {
            as3.e("Unable to open emoji.pack", e);
        }
    }
}
