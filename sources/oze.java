// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class oze extends IOException {
    public static oze a() {
        return new oze("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static oze b() {
        return new oze("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static oze c() {
        return new oze("Protocol message had invalid UTF-8.");
    }
}
