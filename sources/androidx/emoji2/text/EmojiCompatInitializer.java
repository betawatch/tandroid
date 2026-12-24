package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements ow5 {
    @Override // ow5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // ow5
    public final Object b(Context context) {
        ur4 ur4Var = new ur4(new x43(context, (byte) 2));
        ur4Var.b = true;
        if (i04.j == null) {
            synchronized (i04.i) {
                if (i04.j == null) {
                    i04.j = new i04(ur4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        b57 P = b57.P(context);
        P.getClass();
        synchronized (b57.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.C(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        oa6 m = ((ma6) obj).m();
        m.a(new j04(this, m));
    }
}
