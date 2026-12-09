// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rqd {
    public static final um7 a = new um7((byte) 25);
    public static final yje b = new yje();
    public static final dl5 c = new dl5(25);

    public static final l1a a(m43 m43Var) {
        m43Var.getClass();
        s1a s1aVar = (s1a) m43Var.b(a);
        if (s1aVar == null) {
            jh6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        kqc kqcVar = (kqc) m43Var.b(b);
        if (kqcVar == null) {
            jh6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) m43Var.b(c);
        String str = (String) m43Var.b(edf.e);
        if (str == null) {
            jh6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        r1a d = s1aVar.g().d();
        n1a n1aVar = d instanceof n1a ? (n1a) d : null;
        if (n1aVar == null) {
            bqb.d("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(kqcVar).b;
        l1a l1aVar = (l1a) linkedHashMap.get(str);
        if (l1aVar != null) {
            return l1aVar;
        }
        Class[] clsArr = l1a.f;
        n1aVar.a();
        Bundle bundle2 = n1aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = n1aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = n1aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            n1aVar.c = null;
        }
        l1a a2 = v7f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(s1a s1aVar) {
        s86 s86Var = s1aVar.m().b;
        if (s86Var != s86.b && s86Var != s86.c) {
            jh6.j("Failed requirement.");
        } else if (s1aVar.g().d() == null) {
            n1a n1aVar = new n1a(s1aVar.g(), (kqc) s1aVar);
            s1aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", n1aVar);
            s1aVar.m().a(new de9(n1aVar, (byte) 2));
        }
    }

    public static final o1a c(kqc kqcVar) {
        edf edfVar = new edf((byte) 25);
        jqc f = kqcVar.f();
        m43 d = kqcVar instanceof ck5 ? ((ck5) kqcVar).d() : k43.b;
        f.getClass();
        d.getClass();
        return (o1a) new kv9(f, edfVar, d).t(vg9.a(o1a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
