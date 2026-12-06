// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class h2f extends IOException {
    public static h2f a() {
        return new h2f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static h2f b() {
        return new h2f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static h2f c() {
        return new h2f("Protocol message had invalid UTF-8.");
    }
}
