// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class c9g {
    public static final el6 a = new el6("CastDynamiteModule", null);

    public static v9g a(Context context, bf1 bf1Var, ueg uegVar, HashMap hashMap) {
        v9g l9gVar;
        x9g b = b(context);
        oz7 oz7Var = new oz7(context.getApplicationContext());
        Parcel R = b.R();
        pig.d(R, oz7Var);
        pig.c(R, bf1Var);
        pig.d(R, uegVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = r9g.b;
        if (readStrongBinder == null) {
            l9gVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            l9gVar = queryLocalInterface instanceof v9g ? (v9g) queryLocalInterface : new l9g(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return l9gVar;
    }

    public static x9g b(Context context) {
        try {
            IBinder b = kw3.c(context, kw3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof x9g ? (x9g) queryLocalInterface : new x9g(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (hw3 e) {
            throw new nn7(e);
        }
    }
}
