package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements at5 {
    @Override // at5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // at5
    public final Object b(Context context) {
        cq4 cq4Var = new cq4(new e33(context, (byte) 1));
        cq4Var.b = true;
        if (mz3.j == null) {
            synchronized (mz3.i) {
                if (mz3.j == null) {
                    mz3.j = new mz3(cq4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        f17 K = f17.K(context);
        K.getClass();
        synchronized (f17.h) {
            obj = ((HashMap) K.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = K.A(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        y66 m = ((w66) obj).m();
        m.a(new nz3(this, m));
    }
}
