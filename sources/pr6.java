// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class pr6 {
    public static boolean a = false;
    public static int b = 1;
    public static final wuf c = new wuf(16);

    public static synchronized int a(Context context) {
        synchronized (pr6.class) {
            n7f.i(context, "Context is null");
            Log.d("pr6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                d9e a2 = bhf.a(context);
                try {
                    frd Z = a2.Z();
                    n7f.h(Z);
                    h6e.a = Z;
                    jxe b0 = a2.b0();
                    if (j4e.a == null) {
                        n7f.i(b0, "delegate must not be null");
                        j4e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        kz7 kz7Var = new kz7(context);
                        Parcel R = a2.R();
                        nwd.c(R, kz7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("pr6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("pr6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new ks2(e2);
                }
            } catch (z65 e3) {
                return e3.a;
            }
        }
    }
}
