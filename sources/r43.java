// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r43 {
    public static b33 a(String str, String str2) {
        return fx5.a(str, "CREATE_CANCELED") ? new z23(str2) : fx5.a(str, "CREATE_INTERRUPTED") ? new d33(str2) : new a33(str2, (byte) 2);
    }

    public static yy4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new wt7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new zy4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new vy4(str2);
            }
        }
        return new xy4(str2, (byte) 2);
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
