// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q13 {
    public static c03 a(String str, String str2) {
        return mt5.a(str, "CREATE_CANCELED") ? new a03(str2) : mt5.a(str, "CREATE_INTERRUPTED") ? new e03(str2) : new b03(str2, (byte) 2);
    }

    public static hw4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new mp7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new iw4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new ew4(str2);
            }
        }
        return new gw4(str2, (byte) 2);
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
