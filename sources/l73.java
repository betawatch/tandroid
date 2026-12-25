// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class l73 {
    public static t53 a(String str, String str2) {
        return n46.a(str, "CREATE_CANCELED") ? new r53(str2) : n46.a(str, "CREATE_INTERRUPTED") ? new v53(str2) : new s53(str2, (byte) 2);
    }

    public static u45 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new z18(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new v45(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new r45(str2);
            }
        }
        return new t45(str2, (byte) 2);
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
