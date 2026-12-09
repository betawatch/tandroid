// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rkd {
    public static final ek6 a = new ek6("CastDynamiteModule", null);

    public static kld a(Context context, we1 we1Var, nqd nqdVar, HashMap hashMap) {
        kld aldVar;
        mld b = b(context);
        uy7 uy7Var = new uy7(context.getApplicationContext());
        Parcel R = b.R();
        fud.d(R, uy7Var);
        fud.c(R, we1Var);
        fud.d(R, nqdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = gld.b;
        if (readStrongBinder == null) {
            aldVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            aldVar = queryLocalInterface instanceof kld ? (kld) queryLocalInterface : new ald(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return aldVar;
    }

    public static mld b(Context context) {
        try {
            IBinder b = hv3.c(context, hv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof mld ? (mld) queryLocalInterface : new mld(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (ev3 e) {
            throw new bn7(e);
        }
    }
}
