package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements nt5 {
    @Override // nt5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // nt5
    public final Object b(Context context) {
        qq4 qq4Var = new qq4(new g43(context, (byte) 2));
        qq4Var.b = true;
        if (kz3.j == null) {
            synchronized (kz3.i) {
                if (kz3.j == null) {
                    kz3.j = new kz3(qq4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        p17 P = p17.P(context);
        P.getClass();
        synchronized (p17.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        i76 m = ((g76) obj).m();
        m.a(new lz3(this, m));
    }
}
