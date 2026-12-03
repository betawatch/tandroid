// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j43 {
    public static s23 a(String str, String str2) {
        return ov5.a(str, "CREATE_CANCELED") ? new q23(str2) : ov5.a(str, "CREATE_INTERRUPTED") ? new u23(str2) : new r23(str2, (byte) 2);
    }

    public static gy4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new ir7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new hy4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new dy4(str2);
            }
        }
        return new fy4(str2, (byte) 2);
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
