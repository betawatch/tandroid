// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class eb9 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
