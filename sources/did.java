// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class did {
    public static final ii6 a = new ii6("CastDynamiteModule", null);

    public static wid a(Context context, le1 le1Var, aod aodVar, HashMap hashMap) {
        wid midVar;
        yid b = b(context);
        yv7 yv7Var = new yv7(context.getApplicationContext());
        Parcel R = b.R();
        srd.d(R, yv7Var);
        srd.c(R, le1Var);
        srd.d(R, aodVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = sid.b;
        if (readStrongBinder == null) {
            midVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            midVar = queryLocalInterface instanceof wid ? (wid) queryLocalInterface : new mid(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return midVar;
    }

    public static yid b(Context context) {
        try {
            IBinder b = xu3.c(context, xu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof yid ? (yid) queryLocalInterface : new yid(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (uu3 e) {
            throw new dl7(e);
        }
    }
}
