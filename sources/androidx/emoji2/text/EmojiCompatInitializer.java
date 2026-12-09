package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements fv5 {
    @Override // fv5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // fv5
    public final Object b(Context context) {
        gr4 gr4Var = new gr4(new nk0(context, (byte) 3));
        gr4Var.b = true;
        if (tz3.j == null) {
            synchronized (tz3.i) {
                if (tz3.j == null) {
                    tz3.j = new tz3(gr4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        j37 S = j37.S(context);
        S.getClass();
        synchronized (j37.h) {
            obj = ((HashMap) S.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = S.D(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        d96 m = ((b96) obj).m();
        m.a(new uz3(this, m));
    }
}
