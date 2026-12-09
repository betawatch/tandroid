// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class d04 {
    public static final e04 a;

    static {
        try {
            a = new e04();
        } catch (IOException e) {
            hu3.e("Unable to open emoji.pack", e);
        }
    }
}
