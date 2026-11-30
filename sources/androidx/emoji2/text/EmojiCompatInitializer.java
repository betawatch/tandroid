package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements rq5 {
    @Override // rq5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // rq5
    public final Object b(Context context) {
        uo4 uo4Var = new uo4(new vj0(context, (byte) 3));
        uo4Var.b = true;
        if (px3.j == null) {
            synchronized (px3.i) {
                if (px3.j == null) {
                    px3.j = new px3(uo4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        vy6 O = vy6.O(context);
        O.getClass();
        synchronized (vy6.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.B(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        m46 m = ((k46) obj).m();
        m.a(new qx3(this, m));
    }
}
