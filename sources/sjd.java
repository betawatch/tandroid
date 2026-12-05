// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class sjd {
    public static final ui6 a = new ui6("CastDynamiteModule", null);

    public static mkd a(Context context, me1 me1Var, qpd qpdVar, HashMap hashMap) {
        mkd bkdVar;
        okd b = b(context);
        ix7 ix7Var = new ix7(context.getApplicationContext());
        Parcel R = b.R();
        itd.d(R, ix7Var);
        itd.c(R, me1Var);
        itd.d(R, qpdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ikd.b;
        if (readStrongBinder == null) {
            bkdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            bkdVar = queryLocalInterface instanceof mkd ? (mkd) queryLocalInterface : new bkd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return bkdVar;
    }

    public static okd b(Context context) {
        try {
            IBinder b = zu3.c(context, zu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof okd ? (okd) queryLocalInterface : new okd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (wu3 e) {
            throw new pl7(e);
        }
    }
}
