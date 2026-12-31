// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class qz8 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
