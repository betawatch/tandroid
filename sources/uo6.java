// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class uo6 {
    public static boolean a = false;
    public static int b = 1;
    public static final jqf c = new jqf(16);

    public static synchronized int a(Context context) {
        synchronized (uo6.class) {
            u2f.i(context, "Context is null");
            Log.d("uo6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                q4e a2 = icf.a(context);
                try {
                    smd Z = a2.Z();
                    u2f.h(Z);
                    u1e.a = Z;
                    wse b0 = a2.b0();
                    if (wzd.a == null) {
                        u2f.i(b0, "delegate must not be null");
                        wzd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        zv7 zv7Var = new zv7(context);
                        Parcel R = a2.R();
                        bsd.c(R, zv7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("uo6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("uo6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new qr2(e2);
                }
            } catch (m45 e3) {
                return e3.a;
            }
        }
    }
}
