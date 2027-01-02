// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class fkg {
    public static final dg6 a = new dg6("CastDynamiteModule", null);

    public static ykg a(Context context, he1 he1Var, ypg ypgVar, HashMap hashMap) {
        ykg okgVar;
        alg b = b(context);
        xt7 xt7Var = new xt7(context.getApplicationContext());
        Parcel R = b.R();
        rtg.d(R, xt7Var);
        rtg.c(R, he1Var);
        rtg.d(R, ypgVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ukg.b;
        if (readStrongBinder == null) {
            okgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            okgVar = queryLocalInterface instanceof ykg ? (ykg) queryLocalInterface : new okg(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return okgVar;
    }

    public static alg b(Context context) {
        try {
            IBinder b = lt3.c(context, lt3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof alg ? (alg) queryLocalInterface : new alg(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (it3 e) {
            throw new xh7(e);
        }
    }
}
