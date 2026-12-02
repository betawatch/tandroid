// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class bv5 extends IOException {
    public boolean a;

    public static bv5 a() {
        return new bv5("Protocol message had invalid UTF-8.");
    }

    public static av5 b() {
        return new av5("Protocol message tag had invalid wire type.");
    }

    public static bv5 c() {
        return new bv5("CodedInputStream encountered a malformed varint.");
    }

    public static bv5 d() {
        return new bv5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static bv5 e() {
        return new bv5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
