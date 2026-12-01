// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class cv5 extends IOException {
    public boolean a;

    public static cv5 a() {
        return new cv5("Protocol message had invalid UTF-8.");
    }

    public static bv5 b() {
        return new bv5("Protocol message tag had invalid wire type.");
    }

    public static cv5 c() {
        return new cv5("CodedInputStream encountered a malformed varint.");
    }

    public static cv5 d() {
        return new cv5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static cv5 e() {
        return new cv5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
