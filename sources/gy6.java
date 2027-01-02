// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gy6 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final gz6 a;
    public cy6 b;

    public gy6(Context context, String str, ti8 ti8Var, da9 da9Var, da9 da9Var2, da9 da9Var3, qh7 qh7Var, Bundle bundle, Bundle bundle2, ll0 ll0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new gz6(this, context, str, ti8Var, da9Var, da9Var2, da9Var3, qh7Var, bundle, bundle2, ll0Var);
    }
}
