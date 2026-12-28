// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class dz5 extends IOException {
    public boolean a;

    public static dz5 a() {
        return new dz5("Protocol message had invalid UTF-8.");
    }

    public static cz5 b() {
        return new cz5("Protocol message tag had invalid wire type.");
    }

    public static dz5 c() {
        return new dz5("CodedInputStream encountered a malformed varint.");
    }

    public static dz5 d() {
        return new dz5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static dz5 e() {
        return new dz5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
