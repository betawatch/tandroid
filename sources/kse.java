// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kse extends IOException {
    public kse(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
