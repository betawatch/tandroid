// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class oy5 extends IOException {
    public boolean a;

    public static oy5 a() {
        return new oy5("Protocol message had invalid UTF-8.");
    }

    public static ny5 b() {
        return new ny5("Protocol message tag had invalid wire type.");
    }

    public static oy5 c() {
        return new oy5("CodedInputStream encountered a malformed varint.");
    }

    public static oy5 d() {
        return new oy5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static oy5 e() {
        return new oy5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
