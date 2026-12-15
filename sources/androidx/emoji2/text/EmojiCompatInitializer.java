package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements cw5 {
    @Override // cw5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // cw5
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
        w37 O = w37.O(context);
        O.getClass();
        synchronized (w37.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.C(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        aa6 m = ((y96) obj).m();
        m.a(new j04(this, m));
    }
}
