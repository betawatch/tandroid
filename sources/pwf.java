// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class pwf {
    public static final cl6 a = new cl6("MediaSessionUtils", null);

    public static ArrayList a(x8e x8eVar) {
        try {
            Parcel T = x8eVar.T(x8eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(ev7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", x8e.class.getSimpleName()};
            cl6 cl6Var = a;
            Log.e(cl6Var.a, cl6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(x8e x8eVar) {
        try {
            Parcel T = x8eVar.T(x8eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", x8e.class.getSimpleName()};
            cl6 cl6Var = a;
            Log.e(cl6Var.a, cl6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
