package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements rs5 {
    @Override // rs5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // rs5
    public final Object b(Context context) {
        vp4 vp4Var = new vp4(new m33(context, (byte) 2));
        vp4Var.b = true;
        if (py3.j == null) {
            synchronized (py3.i) {
                if (py3.j == null) {
                    py3.j = new py3(vp4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        u07 Q = u07.Q(context);
        Q.getClass();
        synchronized (u07.h) {
            obj = ((HashMap) Q.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = Q.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        m66 m = ((k66) obj).m();
        m.a(new qy3(this, m));
    }
}
