// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ozd {
    public static final sr6 a = new sr6("CastDynamiteModule", null);

    public static h0e a(Context context, qg1 qg1Var, h5e h5eVar, HashMap hashMap) {
        h0e xzdVar;
        j0e b = b(context);
        a78 a78Var = new a78(context.getApplicationContext());
        Parcel R = b.R();
        a9e.d(R, a78Var);
        a9e.c(R, qg1Var);
        a9e.d(R, h5eVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = d0e.b;
        if (readStrongBinder == null) {
            xzdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            xzdVar = queryLocalInterface instanceof h0e ? (h0e) queryLocalInterface : new xzd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return xzdVar;
    }

    public static j0e b(Context context) {
        try {
            IBinder b = rz3.c(context, rz3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof j0e ? (j0e) queryLocalInterface : new j0e(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (oz3 e) {
            throw new uu7(e);
        }
    }
}
