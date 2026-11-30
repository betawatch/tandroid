// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ez6 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final d07 a;
    public az6 b;

    public ez6(Context context, String str, nj8 nj8Var, yc9 yc9Var, yc9 yc9Var2, yc9 yc9Var3, hof hofVar, Bundle bundle, Bundle bundle2, xj0 xj0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new d07(this, context, str, nj8Var, yc9Var, yc9Var2, yc9Var3, hofVar, bundle, bundle2, xj0Var);
    }
}
