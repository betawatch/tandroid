// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class kof {
    public static final mf6 a = new mf6("MediaSessionUtils", null);

    public static ArrayList a(r0e r0eVar) {
        try {
            Parcel T = r0eVar.T(r0eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(qo7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", r0e.class.getSimpleName()};
            mf6 mf6Var = a;
            Log.e(mf6Var.a, mf6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(r0e r0eVar) {
        try {
            Parcel T = r0eVar.T(r0eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", r0e.class.getSimpleName()};
            mf6 mf6Var = a;
            Log.e(mf6Var.a, mf6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
