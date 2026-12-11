// default package

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mu6 extends Binder implements sp5 {
    public static sp5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof sp5)) {
            return (sp5) queryLocalInterface;
        }
        rp5 rp5Var = new rp5();
        rp5Var.a = iBinder;
        return rp5Var;
    }
}
