// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class did {
    public static final ki6 a = new ki6("CastDynamiteModule", null);

    public static wid a(Context context, me1 me1Var, aod aodVar, HashMap hashMap) {
        wid midVar;
        yid b = b(context);
        zv7 zv7Var = new zv7(context.getApplicationContext());
        Parcel R = b.R();
        srd.d(R, zv7Var);
        srd.c(R, me1Var);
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
            IBinder b = yu3.c(context, yu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof yid ? (yid) queryLocalInterface : new yid(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (vu3 e) {
            throw new el7(e);
        }
    }
}
