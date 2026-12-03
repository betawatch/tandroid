// default package

import android.os.CancellationSignal;
import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class c53 {
    public static boolean a(CancellationSignal cancellationSignal) {
        if (cancellationSignal == null) {
            Log.i("PlayServicesImpl", "No cancellationSignal found");
            return false;
        }
        if (!cancellationSignal.isCanceled()) {
            return false;
        }
        Log.i("PlayServicesImpl", "the flow has been canceled");
        return true;
    }
}
