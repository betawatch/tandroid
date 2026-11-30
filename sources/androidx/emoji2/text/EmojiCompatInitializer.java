package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements vr5 {
    @Override // vr5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // vr5
    public final Object b(Context context) {
        zo4 zo4Var = new zo4(new vj0(context, (byte) 3));
        zo4Var.b = true;
        if (sx3.j == null) {
            synchronized (sx3.i) {
                if (sx3.j == null) {
                    sx3.j = new sx3(zo4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        wz6 O = wz6.O(context);
        O.getClass();
        synchronized (wz6.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.B(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        p56 m = ((n56) obj).m();
        m.a(new tx3(this, m));
    }
}
