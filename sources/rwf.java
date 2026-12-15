// default package

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class rwf {
    public static final el6 a = new el6("MediaSessionUtils", null);

    public static ArrayList a(z8e z8eVar) {
        try {
            Parcel T = z8eVar.T(z8eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(gv7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", z8e.class.getSimpleName()};
            el6 el6Var = a;
            Log.e(el6Var.a, el6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(z8e z8eVar) {
        try {
            Parcel T = z8eVar.T(z8eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", z8e.class.getSimpleName()};
            el6 el6Var = a;
            Log.e(el6Var.a, el6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
