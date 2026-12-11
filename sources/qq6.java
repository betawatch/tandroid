// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class qq6 {
    public static boolean a = false;
    public static int b = 1;
    public static final psf c = new psf(16);

    public static synchronized int a(Context context) {
        synchronized (qq6.class) {
            f5f.i(context, "Context is null");
            Log.d("qq6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                x6e a2 = uef.a(context);
                try {
                    zod Z = a2.Z();
                    f5f.h(Z);
                    b4e.a = Z;
                    cve b0 = a2.b0();
                    if (d2e.a == null) {
                        f5f.i(b0, "delegate must not be null");
                        d2e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        hy7 hy7Var = new hy7(context);
                        Parcel R = a2.R();
                        iud.c(R, hy7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("qq6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("qq6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new yr2(e2);
                }
            } catch (e65 e3) {
                return e3.a;
            }
        }
    }
}
