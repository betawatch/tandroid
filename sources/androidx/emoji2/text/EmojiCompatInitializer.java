package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements kw5 {
    @Override // kw5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // kw5
    public final Object b(Context context) {
        qs4 qs4Var = new qs4(new t43(context, (byte) 1));
        qs4Var.b = true;
        if (d14.j == null) {
            synchronized (d14.i) {
                if (d14.j == null) {
                    d14.j = new d14(qs4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        d57 M = d57.M(context);
        M.getClass();
        synchronized (d57.h) {
            obj = ((HashMap) M.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = M.A(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        ja6 m = ((ha6) obj).m();
        m.a(new e14(this, m));
    }
}
