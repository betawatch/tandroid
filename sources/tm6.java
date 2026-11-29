// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tm6 {
    public static boolean a = false;
    public static int b = 1;
    public static final bnf c = new bnf(16);

    public static synchronized int a(Context context) {
        synchronized (tm6.class) {
            hze.i(context, "Context is null");
            Log.d("tm6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                i1e a2 = x8f.a(context);
                try {
                    jjd Z = a2.Z();
                    hze.h(Z);
                    iyd.a = Z;
                    ppe b0 = a2.b0();
                    if (gwd.a == null) {
                        hze.i(b0, "delegate must not be null");
                        gwd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        gt7 gt7Var = new gt7(context);
                        Parcel R = a2.R();
                        sod.c(R, gt7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("tm6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("tm6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new fr2(e2);
                }
            } catch (t25 e3) {
                return e3.a;
            }
        }
    }
}
