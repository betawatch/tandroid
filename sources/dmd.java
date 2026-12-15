// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class dmd {
    public static final zk6 a = new zk6("CastDynamiteModule", null);

    public static wmd a(Context context, ze1 ze1Var, yrd yrdVar, HashMap hashMap) {
        wmd mmdVar;
        ymd b = b(context);
        ez7 ez7Var = new ez7(context.getApplicationContext());
        Parcel R = b.R();
        qvd.d(R, ez7Var);
        qvd.c(R, ze1Var);
        qvd.d(R, yrdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = smd.b;
        if (readStrongBinder == null) {
            mmdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            mmdVar = queryLocalInterface instanceof wmd ? (wmd) queryLocalInterface : new mmd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return mmdVar;
    }

    public static ymd b(Context context) {
        try {
            IBinder b = tv3.c(context, tv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof ymd ? (ymd) queryLocalInterface : new ymd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (qv3 e) {
            throw new ln7(e);
        }
    }
}
