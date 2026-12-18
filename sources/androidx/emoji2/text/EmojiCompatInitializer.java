package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements z06 {
    @Override // z06
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // z06
    public final Object b(Context context) {
        qv4 qv4Var = new qv4(new f63(context, (byte) 2));
        qv4Var.b = true;
        if (c34.j == null) {
            synchronized (c34.i) {
                if (c34.j == null) {
                    c34.j = new c34(qv4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        p97 T = p97.T(context);
        T.getClass();
        synchronized (p97.h) {
            obj = ((HashMap) T.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = T.y(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        gf6 m = ((ef6) obj).m();
        m.a(new d34(this, m));
    }
}
