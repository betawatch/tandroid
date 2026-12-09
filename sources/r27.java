// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r27 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final q37 a;
    public n27 b;

    public r27(Context context, String str, eo8 eo8Var, mh9 mh9Var, mh9 mh9Var2, mh9 mh9Var3, xsf xsfVar, Bundle bundle, Bundle bundle2, hl0 hl0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new q37(this, context, str, eo8Var, mh9Var, mh9Var2, mh9Var3, xsfVar, bundle, bundle2, hl0Var);
    }
}
