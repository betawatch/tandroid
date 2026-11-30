// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class cn6 {
    public static boolean a = false;
    public static int b = 1;
    public static final hof c = new hof(16);

    public static synchronized int a(Context context) {
        synchronized (cn6.class) {
            r0f.i(context, "Context is null");
            Log.d("cn6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                o2e a2 = eaf.a(context);
                try {
                    pkd Z = a2.Z();
                    r0f.h(Z);
                    rzd.a = Z;
                    vqe b0 = a2.b0();
                    if (txd.a == null) {
                        r0f.i(b0, "delegate must not be null");
                        txd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        eu7 eu7Var = new eu7(context);
                        Parcel R = a2.R();
                        ypd.c(R, eu7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("cn6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("cn6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new jq2(e2);
                }
            } catch (t25 e3) {
                return e3.a;
            }
        }
    }
}
