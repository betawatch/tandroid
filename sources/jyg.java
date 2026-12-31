// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class jyg extends IOException {
    public static jyg a() {
        return new jyg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static jyg b() {
        return new jyg("Failed to parse the message.");
    }
}
