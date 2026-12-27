// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class kzg extends IOException {
    public static kzg a() {
        return new kzg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static kzg b() {
        return new kzg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static kzg c() {
        return new kzg("Protocol message had invalid UTF-8.");
    }
}
