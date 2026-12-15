// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f37 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final g47 a;
    public b37 b;

    public f37(Context context, String str, ap8 ap8Var, li9 li9Var, li9 li9Var2, li9 li9Var3, wuf wufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new g47(this, context, str, ap8Var, li9Var, li9Var2, li9Var3, wufVar, bundle, bundle2, il0Var);
    }
}
