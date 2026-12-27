// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class p46 extends IOException {
    public boolean a;

    public static p46 a() {
        return new p46("Protocol message had invalid UTF-8.");
    }

    public static o46 b() {
        return new o46("Protocol message tag had invalid wire type.");
    }

    public static p46 c() {
        return new p46("CodedInputStream encountered a malformed varint.");
    }

    public static p46 d() {
        return new p46("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static p46 e() {
        return new p46("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
