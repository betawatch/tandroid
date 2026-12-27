// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class r46 extends IOException {
    public boolean a;

    public static r46 a() {
        return new r46("Protocol message had invalid UTF-8.");
    }

    public static q46 b() {
        return new q46("Protocol message tag had invalid wire type.");
    }

    public static r46 c() {
        return new r46("CodedInputStream encountered a malformed varint.");
    }

    public static r46 d() {
        return new r46("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static r46 e() {
        return new r46("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
