// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class sv5 extends IOException {
    public boolean a;

    public static sv5 a() {
        return new sv5("Protocol message had invalid UTF-8.");
    }

    public static rv5 b() {
        return new rv5("Protocol message tag had invalid wire type.");
    }

    public static sv5 c() {
        return new sv5("CodedInputStream encountered a malformed varint.");
    }

    public static sv5 d() {
        return new sv5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static sv5 e() {
        return new sv5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
