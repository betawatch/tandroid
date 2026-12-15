// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class p04 {
    public static final q04 a;

    static {
        try {
            a = new q04();
        } catch (IOException e) {
            tu3.f("Unable to open emoji.pack", e);
        }
    }
}
