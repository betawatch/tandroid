// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jed {
    public static final mf6 a = new mf6("CastDynamiteModule", null);

    public static cfd a(Context context, nd1 nd1Var, ekd ekdVar, HashMap hashMap) {
        cfd sedVar;
        efd b = b(context);
        ws7 ws7Var = new ws7(context.getApplicationContext());
        Parcel R = b.R();
        xnd.d(R, ws7Var);
        xnd.c(R, nd1Var);
        xnd.d(R, ekdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = yed.b;
        if (readStrongBinder == null) {
            sedVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            sedVar = queryLocalInterface instanceof cfd ? (cfd) queryLocalInterface : new sed(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return sedVar;
    }

    public static efd b(Context context) {
        try {
            IBinder b = ft3.c(context, ft3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof efd ? (efd) queryLocalInterface : new efd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (ct3 e) {
            throw new hi7(e);
        }
    }
}
