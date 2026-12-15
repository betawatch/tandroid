// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class f53 {
    public static o33 a(String str, String str2) {
        return ey5.a(str, "CREATE_CANCELED") ? new m33(str2) : ey5.a(str, "CREATE_INTERRUPTED") ? new q33(str2) : new n33(str2, (byte) 2);
    }

    public static pz4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new wu7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new qz4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new mz4(str2);
            }
        }
        return new oz4(str2, (byte) 2);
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
