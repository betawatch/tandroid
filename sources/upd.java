// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class upd {
    public static final il7 a = new il7((byte) 25);
    public static final aje b = new aje();
    public static final tj5 c = new tj5(25);

    public static final f0a a(b43 b43Var) {
        b43Var.getClass();
        m0a m0aVar = (m0a) b43Var.b(a);
        if (m0aVar == null) {
            zf6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        jpc jpcVar = (jpc) b43Var.b(b);
        if (jpcVar == null) {
            zf6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) b43Var.b(c);
        String str = (String) b43Var.b(fcf.e);
        if (str == null) {
            zf6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        l0a d = m0aVar.g().d();
        h0a h0aVar = d instanceof h0a ? (h0a) d : null;
        if (h0aVar == null) {
            xob.c("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(jpcVar).b;
        f0a f0aVar = (f0a) linkedHashMap.get(str);
        if (f0aVar != null) {
            return f0aVar;
        }
        Class[] clsArr = f0a.f;
        h0aVar.a();
        Bundle bundle2 = h0aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = h0aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = h0aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            h0aVar.c = null;
        }
        f0a a2 = v6f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(m0a m0aVar) {
        g76 g76Var = m0aVar.m().b;
        if (g76Var != g76.b && g76Var != g76.c) {
            zf6.i("Failed requirement.");
        } else if (m0aVar.g().d() == null) {
            h0a h0aVar = new h0a(m0aVar.g(), (jpc) m0aVar);
            m0aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", h0aVar);
            m0aVar.m().a(new qc9(h0aVar, (byte) 2));
        }
    }

    public static final i0a c(jpc jpcVar) {
        fcf fcfVar = new fcf((byte) 25);
        ipc f = jpcVar.f();
        b43 d = jpcVar instanceof si5 ? ((si5) jpcVar).d() : z33.b;
        f.getClass();
        d.getClass();
        return (i0a) new du9(f, fcfVar, d).s(hf9.a(i0a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
