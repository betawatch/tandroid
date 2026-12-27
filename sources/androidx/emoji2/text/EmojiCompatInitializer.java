package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements y16 {
    @Override // y16
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // y16
    public final Object b(Context context) {
        ow4 ow4Var = new ow4(new om0(context, (byte) 3));
        ow4Var.b = true;
        if (f44.j == null) {
            synchronized (f44.i) {
                if (f44.j == null) {
                    f44.j = new f44(ow4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        ta7 P = ta7.P(context);
        P.getClass();
        synchronized (ta7.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.A(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        hg6 m = ((fg6) obj).m();
        m.a(new g44(this, m));
    }
}
