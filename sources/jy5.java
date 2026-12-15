// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class jy5 extends IOException {
    public boolean a;

    public static jy5 a() {
        return new jy5("Protocol message had invalid UTF-8.");
    }

    public static iy5 b() {
        return new iy5("Protocol message tag had invalid wire type.");
    }

    public static jy5 c() {
        return new jy5("CodedInputStream encountered a malformed varint.");
    }

    public static jy5 d() {
        return new jy5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static jy5 e() {
        return new jy5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
