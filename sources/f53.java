// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f53 {
    public static o33 a(String str, String str2) {
        return gy5.a(str, "CREATE_CANCELED") ? new m33(str2) : gy5.a(str, "CREATE_INTERRUPTED") ? new q33(str2) : new n33(str2, (byte) 2);
    }

    public static rz4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new yu7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new sz4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new oz4(str2);
            }
        }
        return new qz4(str2, (byte) 2);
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
