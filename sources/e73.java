// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e73 {
    public static n53 a(String str, String str2) {
        return i46.a(str, "CREATE_CANCELED") ? new l53(str2) : i46.a(str, "CREATE_INTERRUPTED") ? new p53(str2) : new m53(str2, (byte) 2);
    }

    public static r45 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new h28(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new s45(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new o45(str2);
            }
        }
        return new q45(str2, (byte) 2);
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
