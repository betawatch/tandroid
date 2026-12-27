// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uog extends IOException {
    public uog(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
