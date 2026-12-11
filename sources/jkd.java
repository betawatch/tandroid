// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class jkd {
    public static final dk6 a = new dk6("CastDynamiteModule", null);

    public static dld a(Context context, ve1 ve1Var, gqd gqdVar, HashMap hashMap) {
        dld skdVar;
        fld b = b(context);
        hy7 hy7Var = new hy7(context.getApplicationContext());
        Parcel R = b.R();
        ztd.d(R, hy7Var);
        ztd.c(R, ve1Var);
        ztd.d(R, gqdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = zkd.b;
        if (readStrongBinder == null) {
            skdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            skdVar = queryLocalInterface instanceof dld ? (dld) queryLocalInterface : new skd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return skdVar;
    }

    public static fld b(Context context) {
        try {
            IBinder b = fv3.c(context, fv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof fld ? (fld) queryLocalInterface : new fld(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (cv3 e) {
            throw new om7(e);
        }
    }
}
