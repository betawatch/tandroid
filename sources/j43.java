// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class j43 {
    public static s23 a(String str, String str2) {
        return pv5.a(str, "CREATE_CANCELED") ? new q23(str2) : pv5.a(str, "CREATE_INTERRUPTED") ? new u23(str2) : new r23(str2, (byte) 2);
    }

    public static hy4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new jr7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new iy4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new ey4(str2);
            }
        }
        return new gy4(str2, (byte) 2);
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
