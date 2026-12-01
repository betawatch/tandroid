// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class fvd extends IOException {
    public static fvd a() {
        return new fvd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static fvd b() {
        return new fvd("Failed to parse the message.");
    }
}
