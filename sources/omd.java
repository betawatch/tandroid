// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class omd {
    public static final cl6 a = new cl6("CastDynamiteModule", null);

    public static hnd a(Context context, ze1 ze1Var, ksd ksdVar, HashMap hashMap) {
        hnd xmdVar;
        jnd b = b(context);
        iz7 iz7Var = new iz7(context.getApplicationContext());
        Parcel R = b.R();
        cwd.d(R, iz7Var);
        cwd.c(R, ze1Var);
        cwd.d(R, ksdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dnd.b;
        if (readStrongBinder == null) {
            xmdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            xmdVar = queryLocalInterface instanceof hnd ? (hnd) queryLocalInterface : new xmd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return xmdVar;
    }

    public static jnd b(Context context) {
        try {
            IBinder b = wv3.c(context, wv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof jnd ? (jnd) queryLocalInterface : new jnd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (tv3 e) {
            throw new pn7(e);
        }
    }
}
