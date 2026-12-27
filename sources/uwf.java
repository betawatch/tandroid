// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class uwf extends IOException {
    public static uwf a() {
        return new uwf("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static uwf b() {
        return new uwf("Failed to parse the message.");
    }
}
