// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j63 {
    public static t43 a(String str, String str2) {
        return j36.a(str, "CREATE_CANCELED") ? new r43(str2) : j36.a(str, "CREATE_INTERRUPTED") ? new v43(str2) : new s43(str2, (byte) 2);
    }

    public static s35 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new y08(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new t35(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new p35(str2);
            }
        }
        return new r35(str2, (byte) 2);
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
