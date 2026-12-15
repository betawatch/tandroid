// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class msd {
    public static final hn7 a = new hn7((byte) 25);
    public static final ule b = new ule();
    public static final zl5 c = new zl5(25);

    public static final l2a a(x43 x43Var) {
        x43Var.getClass();
        s2a s2aVar = (s2a) x43Var.b(a);
        if (s2aVar == null) {
            gi6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        bsc bscVar = (bsc) x43Var.b(b);
        if (bscVar == null) {
            gi6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) x43Var.b(c);
        String str = (String) x43Var.b(yef.e);
        if (str == null) {
            gi6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        r2a d = s2aVar.g().d();
        n2a n2aVar = d instanceof n2a ? (n2a) d : null;
        if (n2aVar == null) {
            prb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(bscVar).b;
        l2a l2aVar = (l2a) linkedHashMap.get(str);
        if (l2aVar != null) {
            return l2aVar;
        }
        Class[] clsArr = l2a.f;
        n2aVar.a();
        Bundle bundle2 = n2aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = n2aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = n2aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            n2aVar.c = null;
        }
        l2a a2 = q9f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(s2a s2aVar) {
        o96 o96Var = s2aVar.m().b;
        if (o96Var != o96.b && o96Var != o96.c) {
            gi6.j("Failed requirement.");
        } else if (s2aVar.g().d() == null) {
            n2a n2aVar = new n2a(s2aVar.g(), (bsc) s2aVar);
            s2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", n2aVar);
            s2aVar.m().a(new ze9(n2aVar, (byte) 2));
        }
    }

    public static final o2a c(bsc bscVar) {
        yef yefVar = new yef((byte) 25);
        asc f = bscVar.f();
        x43 d = bscVar instanceof yk5 ? ((yk5) bscVar).d() : v43.b;
        f.getClass();
        d.getClass();
        return (o2a) new bn9(f, yefVar, d).t(rh9.a(o2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
