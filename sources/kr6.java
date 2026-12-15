// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class kr6 {
    public static boolean a = false;
    public static int b = 1;
    public static final iuf c = new iuf(16);

    public static synchronized int a(Context context) {
        synchronized (kr6.class) {
            z6f.i(context, "Context is null");
            Log.d("kr6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                p8e a2 = ngf.a(context);
                try {
                    rqd Z = a2.Z();
                    z6f.h(Z);
                    t5e.a = Z;
                    vwe b0 = a2.b0();
                    if (v3e.a == null) {
                        z6f.i(b0, "delegate must not be null");
                        v3e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        ez7 ez7Var = new ez7(context);
                        Parcel R = a2.R();
                        zvd.c(R, ez7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("kr6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("kr6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new ks2(e2);
                }
            } catch (u65 e3) {
                return e3.a;
            }
        }
    }
}
