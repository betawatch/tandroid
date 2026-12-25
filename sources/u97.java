// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u97 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final ta7 a;
    public q97 b;

    public u97(Context context, String str, ew8 ew8Var, zp9 zp9Var, zp9 zp9Var2, zp9 zp9Var3, h5g h5gVar, Bundle bundle, Bundle bundle2, tm0 tm0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new ta7(this, context, str, ew8Var, zp9Var, zp9Var2, zp9Var3, h5gVar, bundle, bundle2, tm0Var);
    }
}
