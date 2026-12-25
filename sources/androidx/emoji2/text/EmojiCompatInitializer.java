package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements c26 {
    @Override // c26
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // c26
    public final Object b(Context context) {
        sw4 sw4Var = new sw4(new h73(context, (byte) 2));
        sw4Var.b = true;
        if (i44.j == null) {
            synchronized (i44.i) {
                if (i44.j == null) {
                    i44.j = new i44(sw4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        ma7 T = ma7.T(context);
        T.getClass();
        synchronized (ma7.h) {
            obj = ((HashMap) T.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = T.x(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        mg6 m = ((kg6) obj).m();
        m.a(new j44(this, m));
    }
}
