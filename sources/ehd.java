// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ehd {
    public static final ph6 a = new ph6("CastDynamiteModule", null);

    public static xhd a(Context context, zd1 zd1Var, and andVar, HashMap hashMap) {
        xhd nhdVar;
        zhd b = b(context);
        iv7 iv7Var = new iv7(context.getApplicationContext());
        Parcel R = b.R();
        sqd.d(R, iv7Var);
        sqd.c(R, zd1Var);
        sqd.d(R, andVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = thd.b;
        if (readStrongBinder == null) {
            nhdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            nhdVar = queryLocalInterface instanceof xhd ? (xhd) queryLocalInterface : new nhd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return nhdVar;
    }

    public static zhd b(Context context) {
        try {
            IBinder b = eu3.c(context, eu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof zhd ? (zhd) queryLocalInterface : new zhd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (bu3 e) {
            throw new lk7(e);
        }
    }
}
