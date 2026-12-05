package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements ut5 {
    @Override // ut5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // ut5
    public final Object b(Context context) {
        yq4 yq4Var = new yq4(new g43(context, (byte) 2));
        yq4Var.b = true;
        if (lz3.j == null) {
            synchronized (lz3.i) {
                if (lz3.j == null) {
                    lz3.j = new lz3(yq4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        z17 Q = z17.Q(context);
        Q.getClass();
        synchronized (z17.h) {
            obj = ((HashMap) Q.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = Q.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        r76 m = ((p76) obj).m();
        m.a(new mz3(this, m));
    }
}
