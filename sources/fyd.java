// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fyd {
    public static final pr6 a = new pr6("CastDynamiteModule", null);

    public static yyd a(Context context, og1 og1Var, y3e y3eVar, HashMap hashMap) {
        yyd oydVar;
        azd b = b(context);
        m68 m68Var = new m68(context.getApplicationContext());
        Parcel R = b.R();
        r7e.d(R, m68Var);
        r7e.c(R, og1Var);
        r7e.d(R, y3eVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = uyd.b;
        if (readStrongBinder == null) {
            oydVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            oydVar = queryLocalInterface instanceof yyd ? (yyd) queryLocalInterface : new oyd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return oydVar;
    }

    public static azd b(Context context) {
        try {
            IBinder b = pz3.c(context, pz3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof azd ? (azd) queryLocalInterface : new azd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (mz3 e) {
            throw new gu7(e);
        }
    }
}
