// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q33 {
    public static z13 a(String str, String str2) {
        return vu5.a(str, "CREATE_CANCELED") ? new x13(str2) : vu5.a(str, "CREATE_INTERRUPTED") ? new b23(str2) : new y13(str2, (byte) 2);
    }

    public static nx4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new sq7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new ox4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new kx4(str2);
            }
        }
        return new mx4(str2, (byte) 2);
    }

    public static void c(ResultReceiver resultReceiver, String str, String str2) {
        resultReceiver.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(ConnectionsManager.DEFAULT_DATACENTER_ID, bundle);
    }
}
