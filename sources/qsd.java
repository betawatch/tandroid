// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class qsd {
    public static final kn7 a = new kn7((byte) 25);
    public static final yle b = new yle();
    public static final cm5 c = new cm5(25);

    public static final o2a a(x43 x43Var) {
        x43Var.getClass();
        v2a v2aVar = (v2a) x43Var.b(a);
        if (v2aVar == null) {
            ji6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        fsc fscVar = (fsc) x43Var.b(b);
        if (fscVar == null) {
            ji6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) x43Var.b(c);
        String str = (String) x43Var.b(cff.e);
        if (str == null) {
            ji6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        u2a d = v2aVar.g().d();
        q2a q2aVar = d instanceof q2a ? (q2a) d : null;
        if (q2aVar == null) {
            vrb.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(fscVar).b;
        o2a o2aVar = (o2a) linkedHashMap.get(str);
        if (o2aVar != null) {
            return o2aVar;
        }
        Class[] clsArr = o2a.f;
        q2aVar.a();
        Bundle bundle2 = q2aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = q2aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = q2aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            q2aVar.c = null;
        }
        o2a a2 = u9f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(v2a v2aVar) {
        r96 r96Var = v2aVar.m().b;
        if (r96Var != r96.b && r96Var != r96.c) {
            ji6.j("Failed requirement.");
        } else if (v2aVar.g().d() == null) {
            q2a q2aVar = new q2a(v2aVar.g(), (fsc) v2aVar);
            v2aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", q2aVar);
            v2aVar.m().a(new cf9(q2aVar, (byte) 2));
        }
    }

    public static final r2a c(fsc fscVar) {
        cff cffVar = new cff((byte) 25);
        esc f = fscVar.f();
        x43 d = fscVar instanceof bl5 ? ((bl5) fscVar).d() : v43.b;
        f.getClass();
        d.getClass();
        return (r2a) new en9(f, cffVar, d).t(uh9.a(r2a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
