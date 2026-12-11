// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class nx5 extends IOException {
    public boolean a;

    public static nx5 a() {
        return new nx5("Protocol message had invalid UTF-8.");
    }

    public static mx5 b() {
        return new mx5("Protocol message tag had invalid wire type.");
    }

    public static nx5 c() {
        return new nx5("CodedInputStream encountered a malformed varint.");
    }

    public static nx5 d() {
        return new nx5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static nx5 e() {
        return new nx5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
