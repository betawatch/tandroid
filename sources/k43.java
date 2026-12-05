// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class k43 {
    public static s23 a(String str, String str2) {
        return yv5.a(str, "CREATE_CANCELED") ? new q23(str2) : yv5.a(str, "CREATE_INTERRUPTED") ? new u23(str2) : new r23(str2, (byte) 2);
    }

    public static qy4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new ws7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new ry4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new ny4(str2);
            }
        }
        return new py4(str2, (byte) 2);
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
