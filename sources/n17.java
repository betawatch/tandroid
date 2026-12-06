// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class n17 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final m27 a;
    public j17 b;

    public n17(Context context, String str, xm8 xm8Var, ig9 ig9Var, ig9 ig9Var2, ig9 ig9Var3, esf esfVar, Bundle bundle, Bundle bundle2, cl0 cl0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new m27(this, context, str, xm8Var, ig9Var, ig9Var2, ig9Var3, esfVar, bundle, bundle2, cl0Var);
    }
}
