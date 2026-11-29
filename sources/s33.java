// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class s33 {
    public static b23 a(String str, String str2) {
        return pt5.a(str, "CREATE_CANCELED") ? new z13(str2) : pt5.a(str, "CREATE_INTERRUPTED") ? new d23(str2) : new a23(str2, (byte) 2);
    }

    public static qw4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new to7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new rw4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new nw4(str2);
            }
        }
        return new pw4(str2, (byte) 2);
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
