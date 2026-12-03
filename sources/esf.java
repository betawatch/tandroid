// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class esf {
    public static final ii6 a = new ii6("MediaSessionUtils", null);

    public static ArrayList a(m4e m4eVar) {
        try {
            Parcel T = m4eVar.T(m4eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(pr7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", m4e.class.getSimpleName()};
            ii6 ii6Var = a;
            Log.e(ii6Var.a, ii6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(m4e m4eVar) {
        try {
            Parcel T = m4eVar.T(m4eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", m4e.class.getSimpleName()};
            ii6 ii6Var = a;
            Log.e(ii6Var.a, ii6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
