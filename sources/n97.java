// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n97 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final ma7 a;
    public j97 b;

    public n97(Context context, String str, zv8 zv8Var, up9 up9Var, up9 up9Var2, up9 up9Var3, hoh hohVar, Bundle bundle, Bundle bundle2, qm0 qm0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new ma7(this, context, str, zv8Var, up9Var, up9Var2, up9Var3, hohVar, bundle, bundle2, qm0Var);
    }
}
