// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t43 {
    public static d33 a(String str, String str2) {
        return hx5.a(str, "CREATE_CANCELED") ? new b33(str2) : hx5.a(str, "CREATE_INTERRUPTED") ? new f33(str2) : new c33(str2, (byte) 2);
    }

    public static az4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new iu7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new bz4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new xy4(str2);
            }
        }
        return new zy4(str2, (byte) 2);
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
