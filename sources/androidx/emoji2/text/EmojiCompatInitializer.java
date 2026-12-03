package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements lt5 {
    @Override // lt5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // lt5
    public final Object b(Context context) {
        oq4 oq4Var = new oq4(new f43(context, (byte) 2));
        oq4Var.b = true;
        if (jz3.j == null) {
            synchronized (jz3.i) {
                if (jz3.j == null) {
                    jz3.j = new jz3(oq4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        n17 P = n17.P(context);
        P.getClass();
        synchronized (n17.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        g76 m = ((e76) obj).m();
        m.a(new kz3(this, m));
    }
}
