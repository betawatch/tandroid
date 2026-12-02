// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class eid {
    public static final ji6 a = new ji6("CastDynamiteModule", null);

    public static xid a(Context context, le1 le1Var, bod bodVar, HashMap hashMap) {
        xid nidVar;
        zid b = b(context);
        zv7 zv7Var = new zv7(context.getApplicationContext());
        Parcel R = b.R();
        trd.d(R, zv7Var);
        trd.c(R, le1Var);
        trd.d(R, bodVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = tid.b;
        if (readStrongBinder == null) {
            nidVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            nidVar = queryLocalInterface instanceof xid ? (xid) queryLocalInterface : new nid(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return nidVar;
    }

    public static zid b(Context context) {
        try {
            IBinder b = xu3.c(context, xu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof zid ? (zid) queryLocalInterface : new zid(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (uu3 e) {
            throw new el7(e);
        }
    }
}
