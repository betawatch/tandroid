// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class erf {
    public static final ph6 a = new ph6("MediaSessionUtils", null);

    public static ArrayList a(m3e m3eVar) {
        try {
            Parcel T = m3eVar.T(m3eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(zq7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", m3e.class.getSimpleName()};
            ph6 ph6Var = a;
            Log.e(ph6Var.a, ph6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(m3e m3eVar) {
        try {
            Parcel T = m3eVar.T(m3eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", m3e.class.getSimpleName()};
            ph6 ph6Var = a;
            Log.e(ph6Var.a, ph6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
