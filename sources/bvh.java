// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class bvh extends IOException {
    public static bvh a() {
        return new bvh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static bvh b() {
        return new bvh("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static bvh c() {
        return new bvh("Protocol message had invalid UTF-8.");
    }
}
