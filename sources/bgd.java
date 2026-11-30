// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class bgd {
    public static final rg6 a = new rg6("CastDynamiteModule", null);

    public static ugd a(Context context, nd1 nd1Var, wld wldVar, HashMap hashMap) {
        ugd kgdVar;
        wgd b = b(context);
        eu7 eu7Var = new eu7(context.getApplicationContext());
        Parcel R = b.R();
        ppd.d(R, eu7Var);
        ppd.c(R, nd1Var);
        ppd.d(R, wldVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qgd.b;
        if (readStrongBinder == null) {
            kgdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            kgdVar = queryLocalInterface instanceof ugd ? (ugd) queryLocalInterface : new kgd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return kgdVar;
    }

    public static wgd b(Context context) {
        try {
            IBinder b = jt3.c(context, jt3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof wgd ? (wgd) queryLocalInterface : new wgd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (gt3 e) {
            throw new kj7(e);
        }
    }
}
