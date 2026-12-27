// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qsh {
    public static final lr6 a = new lr6("MediaSessionUtils", null);

    public static ArrayList a(b5g b5gVar) {
        try {
            Parcel T = b5gVar.T(b5gVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(p28.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", b5g.class.getSimpleName()};
            lr6 lr6Var = a;
            Log.e(lr6Var.a, lr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(b5g b5gVar) {
        try {
            Parcel T = b5gVar.T(b5gVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", b5g.class.getSimpleName()};
            lr6 lr6Var = a;
            Log.e(lr6Var.a, lr6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
