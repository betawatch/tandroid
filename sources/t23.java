// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t23 {
    public static e13 a(String str, String str2) {
        return lv5.a(str, "CREATE_CANCELED") ? new c13(str2) : lv5.a(str, "CREATE_INTERRUPTED") ? new g13(str2) : new d13(str2, (byte) 2);
    }

    public static by4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new as7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new cy4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new yx4(str2);
            }
        }
        return new ay4(str2, (byte) 2);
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
