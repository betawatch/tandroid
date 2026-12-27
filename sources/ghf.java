// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ghf {
    public static final jr6 a = new jr6("CastDynamiteModule", null);

    public static zhf a(Context context, jg1 jg1Var, zmf zmfVar, HashMap hashMap) {
        zhf phfVar;
        bif b = b(context);
        h68 h68Var = new h68(context.getApplicationContext());
        Parcel R = b.R();
        sqf.d(R, h68Var);
        sqf.c(R, jg1Var);
        sqf.d(R, zmfVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = vhf.b;
        if (readStrongBinder == null) {
            phfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            phfVar = queryLocalInterface instanceof zhf ? (zhf) queryLocalInterface : new phf(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return phfVar;
    }

    public static bif b(Context context) {
        try {
            IBinder b = kz3.c(context, kz3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof bif ? (bif) queryLocalInterface : new bif(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (hz3 e) {
            throw new cu7(e);
        }
    }
}
