// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class px5 extends IOException {
    public boolean a;

    public static px5 a() {
        return new px5("Protocol message had invalid UTF-8.");
    }

    public static ox5 b() {
        return new ox5("Protocol message tag had invalid wire type.");
    }

    public static px5 c() {
        return new px5("CodedInputStream encountered a malformed varint.");
    }

    public static px5 d() {
        return new px5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static px5 e() {
        return new px5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
