package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements ss5 {
    @Override // ss5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // ss5
    public final Object b(Context context) {
        wp4 wp4Var = new wp4(new m33(context, (byte) 2));
        wp4Var.b = true;
        if (qy3.j == null) {
            synchronized (qy3.i) {
                if (qy3.j == null) {
                    qy3.j = new qy3(wp4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        v07 Q = v07.Q(context);
        Q.getClass();
        synchronized (v07.h) {
            obj = ((HashMap) Q.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = Q.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        n66 m = ((l66) obj).m();
        m.a(new ry3(this, m));
    }
}
