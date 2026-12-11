package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements ev5 {
    @Override // ev5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // ev5
    public final Object b(Context context) {
        er4 er4Var = new er4(new ok0(context, (byte) 3));
        er4Var.b = true;
        if (rz3.j == null) {
            synchronized (rz3.i) {
                if (rz3.j == null) {
                    rz3.j = new rz3(er4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        x27 P = x27.P(context);
        P.getClass();
        synchronized (x27.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        b96 m = ((z86) obj).m();
        m.a(new sz3(this, m));
    }
}
