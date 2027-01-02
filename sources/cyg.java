// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class cyg extends IOException {
    public static cyg a() {
        return new cyg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static cyg b() {
        return new cyg("Failed to parse the message.");
    }
}
