// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class so6 {
    public static boolean a = false;
    public static int b = 1;
    public static final jqf c = new jqf(16);

    public static synchronized int a(Context context) {
        synchronized (so6.class) {
            u2f.i(context, "Context is null");
            Log.d("so6", "preferredRenderer: null");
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
                        yv7 yv7Var = new yv7(context);
                        Parcel R = a2.R();
                        bsd.c(R, yv7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("so6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("so6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new pr2(e2);
                }
            } catch (k45 e3) {
                return e3.a;
            }
        }
    }
}
