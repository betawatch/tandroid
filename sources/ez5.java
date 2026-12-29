// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ez5 extends IOException {
    public boolean a;

    public static ez5 a() {
        return new ez5("Protocol message had invalid UTF-8.");
    }

    public static dz5 b() {
        return new dz5("Protocol message tag had invalid wire type.");
    }

    public static ez5 c() {
        return new ez5("CodedInputStream encountered a malformed varint.");
    }

    public static ez5 d() {
        return new ez5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static ez5 e() {
        return new ez5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
