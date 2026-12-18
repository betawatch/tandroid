// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class axd {
    public static final jq6 a = new jq6("CastDynamiteModule", null);

    public static txd a(Context context, qf1 qf1Var, s2e s2eVar, HashMap hashMap) {
        txd jxdVar;
        vxd b = b(context);
        l58 l58Var = new l58(context.getApplicationContext());
        Parcel R = b.R();
        l6e.d(R, l58Var);
        l6e.c(R, qf1Var);
        l6e.d(R, s2eVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pxd.b;
        if (readStrongBinder == null) {
            jxdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            jxdVar = queryLocalInterface instanceof txd ? (txd) queryLocalInterface : new jxd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return jxdVar;
    }

    public static vxd b(Context context) {
        try {
            IBinder b = jy3.c(context, jy3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof vxd ? (vxd) queryLocalInterface : new vxd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (gy3 e) {
            throw new it7(e);
        }
    }
}
