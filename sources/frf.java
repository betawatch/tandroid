// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class frf {
    public static final oh6 a = new oh6("MediaSessionUtils", null);

    public static ArrayList a(n3e n3eVar) {
        try {
            Parcel T = n3eVar.T(n3eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(ar7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", n3e.class.getSimpleName()};
            oh6 oh6Var = a;
            Log.e(oh6Var.a, oh6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(n3e n3eVar) {
        try {
            Parcel T = n3eVar.T(n3eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", n3e.class.getSimpleName()};
            oh6 oh6Var = a;
            Log.e(oh6Var.a, oh6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
