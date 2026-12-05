// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class h17 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final g27 a;
    public d17 b;

    public h17(Context context, String str, qm8 qm8Var, yf9 yf9Var, yf9 yf9Var2, yf9 yf9Var3, yrf yrfVar, Bundle bundle, Bundle bundle2, wk0 wk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new g27(this, context, str, qm8Var, yf9Var, yf9Var2, yf9Var3, yrfVar, bundle, bundle2, wk0Var);
    }
}
