// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final u17 a;
    public r07 b;

    public v07(Context context, String str, il8 il8Var, se9 se9Var, se9 se9Var2, se9 se9Var3, jqf jqfVar, Bundle bundle, Bundle bundle2, vk0 vk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new u17(this, context, str, il8Var, se9Var, se9Var2, se9Var3, jqfVar, bundle, bundle2, vk0Var);
    }
}
