// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class kp6 {
    public static boolean a = false;
    public static int b = 1;
    public static final esf c = new esf(16);

    public static synchronized int a(Context context) {
        synchronized (kp6.class) {
            r4f.i(context, "Context is null");
            Log.d("kp6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                l6e a2 = hef.a(context);
                try {
                    nod Z = a2.Z();
                    r4f.h(Z);
                    p3e.a = Z;
                    rue b0 = a2.b0();
                    if (r1e.a == null) {
                        r4f.i(b0, "delegate must not be null");
                        r1e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        px7 px7Var = new px7(context);
                        Parcel R = a2.R();
                        wtd.c(R, px7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("kp6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("kp6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new ur2(e2);
                }
            } catch (a55 e3) {
                return e3.a;
            }
        }
    }
}
