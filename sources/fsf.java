// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class fsf {
    public static final ji6 a = new ji6("MediaSessionUtils", null);

    public static ArrayList a(n4e n4eVar) {
        try {
            Parcel T = n4eVar.T(n4eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(qr7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", n4e.class.getSimpleName()};
            ji6 ji6Var = a;
            Log.e(ji6Var.a, ji6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(n4e n4eVar) {
        try {
            Parcel T = n4eVar.T(n4eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", n4e.class.getSimpleName()};
            ji6 ji6Var = a;
            Log.e(ji6Var.a, ji6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
