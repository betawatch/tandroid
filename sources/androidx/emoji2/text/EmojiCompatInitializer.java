package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements ew5 {
    @Override // ew5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // ew5
    public final Object b(Context context) {
        ur4 ur4Var = new ur4(new b53(context, (byte) 2));
        ur4Var.b = true;
        if (i04.j == null) {
            synchronized (i04.i) {
                if (i04.j == null) {
                    i04.j = new i04(ur4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        y37 O = y37.O(context);
        O.getClass();
        synchronized (y37.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.C(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        ca6 m = ((aa6) obj).m();
        m.a(new j04(this, m));
    }
}
