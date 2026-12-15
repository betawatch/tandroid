// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class nwf {
    public static final bl6 a = new bl6("MediaSessionUtils", null);

    public static ArrayList a(v8e v8eVar) {
        try {
            Parcel T = v8eVar.T(v8eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(dv7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", v8e.class.getSimpleName()};
            bl6 bl6Var = a;
            Log.e(bl6Var.a, bl6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(v8e v8eVar) {
        try {
            Parcel T = v8eVar.T(v8eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", v8e.class.getSimpleName()};
            bl6 bl6Var = a;
            Log.e(bl6Var.a, bl6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
