package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements bw5 {
    @Override // bw5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // bw5
    public final Object b(Context context) {
        tr4 tr4Var = new tr4(new b53(context, (byte) 2));
        tr4Var.b = true;
        if (h04.j == null) {
            synchronized (h04.i) {
                if (h04.j == null) {
                    h04.j = new h04(tr4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        v37 O = v37.O(context);
        O.getClass();
        synchronized (v37.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.C(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        z96 m = ((x96) obj).m();
        m.a(new i04(this, m));
    }
}
