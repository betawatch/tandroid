// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n73 {
    public static v53 a(String str, String str2) {
        return q46.a(str, "CREATE_CANCELED") ? new t53(str2) : q46.a(str, "CREATE_INTERRUPTED") ? new x53(str2) : new u53(str2, (byte) 2);
    }

    public static w45 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new m28(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new x45(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new t45(str2);
            }
        }
        return new v45(str2, (byte) 2);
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
