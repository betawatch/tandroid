// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class bt5 extends IOException {
    public boolean a;

    public static bt5 a() {
        return new bt5("Protocol message had invalid UTF-8.");
    }

    public static at5 b() {
        return new at5("Protocol message tag had invalid wire type.");
    }

    public static bt5 c() {
        return new bt5("CodedInputStream encountered a malformed varint.");
    }

    public static bt5 d() {
        return new bt5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static bt5 e() {
        return new bt5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
