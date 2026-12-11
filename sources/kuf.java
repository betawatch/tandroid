// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class kuf {
    public static final dk6 a = new dk6("MediaSessionUtils", null);

    public static ArrayList a(t6e t6eVar) {
        try {
            Parcel T = t6eVar.T(t6eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(du7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", t6e.class.getSimpleName()};
            dk6 dk6Var = a;
            Log.e(dk6Var.a, dk6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(t6e t6eVar) {
        try {
            Parcel T = t6eVar.T(t6eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", t6e.class.getSimpleName()};
            dk6 dk6Var = a;
            Log.e(dk6Var.a, dk6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
