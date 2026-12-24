package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
