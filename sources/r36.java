// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class r36 extends IOException {
    public boolean a;

    public static r36 a() {
        return new r36("Protocol message had invalid UTF-8.");
    }

    public static q36 b() {
        return new q36("Protocol message tag had invalid wire type.");
    }

    public static r36 c() {
        return new r36("CodedInputStream encountered a malformed varint.");
    }

    public static r36 d() {
        return new r36("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static r36 e() {
        return new r36("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
