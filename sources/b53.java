// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class b53 {
    public static l33 a(String str, String str2) {
        return ry5.a(str, "CREATE_CANCELED") ? new j33(str2) : ry5.a(str, "CREATE_INTERRUPTED") ? new n33(str2) : new k33(str2, (byte) 2);
    }

    public static vz4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new bw7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new wz4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new sz4(str2);
            }
        }
        return new uz4(str2, (byte) 2);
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
