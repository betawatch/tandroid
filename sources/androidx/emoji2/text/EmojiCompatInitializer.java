package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements w16 {
    @Override // w16
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // w16
    public final Object b(Context context) {
        nw4 nw4Var = new nw4(new om0(context, (byte) 3));
        nw4Var.b = true;
        if (e44.j == null) {
            synchronized (e44.i) {
                if (e44.j == null) {
                    e44.j = new e44(nw4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        fa7 P = fa7.P(context);
        P.getClass();
        synchronized (fa7.h) {
            obj = ((HashMap) P.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = P.A(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        fg6 m = ((dg6) obj).m();
        m.a(new f44(this, m));
    }
}
