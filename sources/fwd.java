// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class fwd extends IOException {
    public static fwd a() {
        return new fwd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static fwd b() {
        return new fwd("Failed to parse the message.");
    }
}
