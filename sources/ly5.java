// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ly5 extends IOException {
    public boolean a;

    public static ly5 a() {
        return new ly5("Protocol message had invalid UTF-8.");
    }

    public static ky5 b() {
        return new ky5("Protocol message tag had invalid wire type.");
    }

    public static ly5 c() {
        return new ly5("CodedInputStream encountered a malformed varint.");
    }

    public static ly5 d() {
        return new ly5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static ly5 e() {
        return new ly5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
