// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class qmd {
    public static final el6 a = new el6("CastDynamiteModule", null);

    public static jnd a(Context context, ze1 ze1Var, msd msdVar, HashMap hashMap) {
        jnd zmdVar;
        lnd b = b(context);
        kz7 kz7Var = new kz7(context.getApplicationContext());
        Parcel R = b.R();
        ewd.d(R, kz7Var);
        ewd.c(R, ze1Var);
        ewd.d(R, msdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = fnd.b;
        if (readStrongBinder == null) {
            zmdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            zmdVar = queryLocalInterface instanceof jnd ? (jnd) queryLocalInterface : new zmd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return zmdVar;
    }

    public static lnd b(Context context) {
        try {
            IBinder b = wv3.c(context, wv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof lnd ? (lnd) queryLocalInterface : new lnd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (tv3 e) {
            throw new rn7(e);
        }
    }
}
