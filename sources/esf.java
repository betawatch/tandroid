// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class esf {
    public static final ki6 a = new ki6("MediaSessionUtils", null);

    public static ArrayList a(m4e m4eVar) {
        try {
            Parcel T = m4eVar.T(m4eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(qr7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", m4e.class.getSimpleName()};
            ki6 ki6Var = a;
            Log.e(ki6Var.a, ki6Var.d("Unable to call %s on %s.", objArr), e);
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
            ki6 ki6Var = a;
            Log.e(ki6Var.a, ki6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
