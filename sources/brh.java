// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class brh {
    public static final jr6 a = new jr6("MediaSessionUtils", null);

    public static ArrayList a(m3g m3gVar) {
        try {
            Parcel T = m3gVar.T(m3gVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(b28.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", m3g.class.getSimpleName()};
            jr6 jr6Var = a;
            Log.e(jr6Var.a, jr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(m3g m3gVar) {
        try {
            Parcel T = m3gVar.T(m3gVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", m3g.class.getSimpleName()};
            jr6 jr6Var = a;
            Log.e(jr6Var.a, jr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
