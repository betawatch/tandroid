package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements bu5 {
    @Override // bu5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // bu5
    public final Object b(Context context) {
        ar4 ar4Var = new ar4(new ik0(context, (byte) 3));
        ar4Var.b = true;
        if (pz3.j == null) {
            synchronized (pz3.i) {
                if (pz3.j == null) {
                    pz3.j = new pz3(ar4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        f27 P = f27.P(context);
        P.getClass();
        synchronized (f27.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.C(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        w76 m = ((u76) obj).m();
        m.a(new qz3(this, m));
    }
}
