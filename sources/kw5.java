// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class kw5 extends IOException {
    public boolean a;

    public static kw5 a() {
        return new kw5("Protocol message had invalid UTF-8.");
    }

    public static jw5 b() {
        return new jw5("Protocol message tag had invalid wire type.");
    }

    public static kw5 c() {
        return new kw5("CodedInputStream encountered a malformed varint.");
    }

    public static kw5 d() {
        return new kw5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static kw5 e() {
        return new kw5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
