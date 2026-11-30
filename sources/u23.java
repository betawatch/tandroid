// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u23 {
    public static f13 a(String str, String str2) {
        return us5.a(str, "CREATE_CANCELED") ? new d13(str2) : us5.a(str, "CREATE_INTERRUPTED") ? new h13(str2) : new e13(str2, (byte) 2);
    }

    public static vv4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new jo7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new wv4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new sv4(str2);
            }
        }
        return new uv4(str2, (byte) 2);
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
