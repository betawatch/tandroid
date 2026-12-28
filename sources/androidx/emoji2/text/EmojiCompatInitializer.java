package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements iw5 {
    @Override // iw5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // iw5
    public final Object b(Context context) {
        ps4 ps4Var = new ps4(new s43(context, (byte) 1));
        ps4Var.b = true;
        if (c14.j == null) {
            synchronized (c14.i) {
                if (c14.j == null) {
                    c14.j = new c14(ps4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        w37 M = w37.M(context);
        M.getClass();
        synchronized (w37.h) {
            obj = ((HashMap) M.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = M.A(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        fa6 m = ((da6) obj).m();
        m.a(new d14(this, m));
    }
}
