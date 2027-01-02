package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements cr5 {
    @Override // cr5
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // cr5
    public final Object b(Context context) {
        io4 io4Var = new io4(new jl0(context, (byte) 3));
        io4Var.b = true;
        if (zx3.j == null) {
            synchronized (zx3.i) {
                if (zx3.j == null) {
                    zx3.j = new zx3(io4Var);
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        yy6 M = yy6.M(context);
        M.getClass();
        synchronized (yy6.h) {
            obj = ((HashMap) M.b).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = M.E(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        t46 m = ((r46) obj).m();
        m.a(new ay3(this, m));
    }
}
