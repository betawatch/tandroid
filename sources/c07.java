// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class c07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final b17 a;
    public yz6 b;

    public c07(Context context, String str, tk8 tk8Var, de9 de9Var, de9 de9Var2, de9 de9Var3, kpf kpfVar, Bundle bundle, Bundle bundle2, ik0 ik0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new b17(this, context, str, tk8Var, de9Var, de9Var2, de9Var3, kpfVar, bundle, bundle2, ik0Var);
    }
}
