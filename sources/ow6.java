// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ow6 extends Binder implements dr5 {
    public static dr5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof dr5)) {
            return (dr5) queryLocalInterface;
        }
        cr5 cr5Var = new cr5();
        cr5Var.a = iBinder;
        return cr5Var;
    }
}
