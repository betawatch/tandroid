// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class fxe extends IOException {
    public static fxe a() {
        return new fxe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static fxe b() {
        return new fxe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static fxe c() {
        return new fxe("Protocol message had invalid UTF-8.");
    }
}
