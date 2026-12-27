// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class my6 {
    public static boolean a = false;
    public static int b = 1;
    public static final yhg c = new yhg();

    public static synchronized int a(Context context) {
        synchronized (my6.class) {
            g4h.i(context, "Context is null");
            Log.d("my6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                f5g a2 = pdh.a(context);
                try {
                    inf Z = a2.Z();
                    g4h.h(Z);
                    z2g.a = Z;
                    jtg b0 = a2.b0();
                    if (z0g.a == null) {
                        g4h.i(b0, "delegate must not be null");
                        z0g.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        v68 v68Var = new v68(context);
                        Parcel R = a2.R();
                        qsf.c(R, v68Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("my6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("my6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new ku2(e2);
                }
            } catch (qc5 e3) {
                return e3.a;
            }
        }
    }
}
