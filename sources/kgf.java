// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class kgf extends IOException {
    public static kgf a() {
        return new kgf("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static kgf b() {
        return new kgf("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static kgf c() {
        return new kgf("Protocol message had invalid UTF-8.");
    }
}
