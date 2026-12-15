// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class kv6 extends Binder implements pq5 {
    public static pq5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof pq5)) {
            return (pq5) queryLocalInterface;
        }
        oq5 oq5Var = new oq5();
        oq5Var.a = iBinder;
        return oq5Var;
    }
}
