package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements zv5 {
    @Override // zv5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // zv5
    public final Object b(Context context) {
        rr4 rr4Var = new rr4(new b53(context, (byte) 2));
        rr4Var.b = true;
        if (f04.j == null) {
            synchronized (f04.i) {
                if (f04.j == null) {
                    f04.j = new f04(rr4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        s37 O = s37.O(context);
        O.getClass();
        synchronized (s37.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.C(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        x96 m = ((v96) obj).m();
        m.a(new g04(this, m));
    }
}
