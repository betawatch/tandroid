package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements g26 {
    @Override // g26
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // g26
    public final Object b(Context context) {
        uw4 uw4Var = new uw4(new j73(context, (byte) 2));
        uw4Var.b = true;
        if (k44.j == null) {
            synchronized (k44.i) {
                if (k44.j == null) {
                    k44.j = new k44(uw4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        bb7 T = bb7.T(context);
        T.getClass();
        synchronized (bb7.h) {
            obj = ((HashMap) T.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = T.x(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        pg6 m = ((ng6) obj).m();
        m.a(new l44(this, m));
    }
}
