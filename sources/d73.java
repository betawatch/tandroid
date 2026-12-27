// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d73 {
    public static m53 a(String str, String str2) {
        return g46.a(str, "CREATE_CANCELED") ? new k53(str2) : g46.a(str, "CREATE_INTERRUPTED") ? new o53(str2) : new l53(str2, (byte) 2);
    }

    public static q45 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new t18(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new r45(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new n45(str2);
            }
        }
        return new p45(str2, (byte) 2);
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
