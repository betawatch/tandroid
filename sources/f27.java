// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f27 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final e37 a;
    public b27 b;

    public f27(Context context, String str, un8 un8Var, dh9 dh9Var, dh9 dh9Var2, dh9 dh9Var3, psf psfVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new e37(this, context, str, un8Var, dh9Var, dh9Var2, dh9Var3, psfVar, bundle, bundle2, il0Var);
    }
}
