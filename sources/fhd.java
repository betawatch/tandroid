// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class fhd {
    public static final oh6 a = new oh6("CastDynamiteModule", null);

    public static yhd a(Context context, zd1 zd1Var, bnd bndVar, HashMap hashMap) {
        yhd ohdVar;
        aid b = b(context);
        jv7 jv7Var = new jv7(context.getApplicationContext());
        Parcel R = b.R();
        tqd.d(R, jv7Var);
        tqd.c(R, zd1Var);
        tqd.d(R, bndVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = uhd.b;
        if (readStrongBinder == null) {
            ohdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            ohdVar = queryLocalInterface instanceof yhd ? (yhd) queryLocalInterface : new ohd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return ohdVar;
    }

    public static aid b(Context context) {
        try {
            IBinder b = du3.c(context, du3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof aid ? (aid) queryLocalInterface : new aid(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (au3 e) {
            throw new lk7(e);
        }
    }
}
