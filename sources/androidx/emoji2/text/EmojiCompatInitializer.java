package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements nr5 {
    @Override // nr5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // nr5
    public final Object b(Context context) {
        zo4 zo4Var = new zo4(new vk0(context, (byte) 3));
        zo4Var.b = true;
        if (my3.j == null) {
            synchronized (my3.i) {
                if (my3.j == null) {
                    my3.j = new my3(zo4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        oz6 O = oz6.O(context);
        O.getClass();
        synchronized (oz6.h) {
            obj = ((HashMap) O.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = O.B(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        h56 m = ((f56) obj).m();
        m.a(new ny3(this, m));
    }
}
