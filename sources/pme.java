// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pme extends IOException {
    public pme(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
