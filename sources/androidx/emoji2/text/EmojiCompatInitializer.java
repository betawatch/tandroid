package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements mt5 {
    @Override // mt5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // mt5
    public final Object b(Context context) {
        pq4 pq4Var = new pq4(new f43(context, (byte) 2));
        pq4Var.b = true;
        if (jz3.j == null) {
            synchronized (jz3.i) {
                if (jz3.j == null) {
                    jz3.j = new jz3(pq4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        o17 P = o17.P(context);
        P.getClass();
        synchronized (o17.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        h76 m = ((f76) obj).m();
        m.a(new kz3(this, m));
    }
}
