// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class iqg {
    public static final kfi a = new kfi();
    public static final qii b;
    public static final kci c;

    static {
        byte b2 = 26;
        b = new qii(b2);
        c = new kci(b2);
    }

    public static final it9 a(i13 i13Var) {
        i13Var.getClass();
        pt9 pt9Var = (pt9) i13Var.c(a);
        if (pt9Var == null) {
            ld6.l("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        rqf rqfVar = (rqf) i13Var.c(b);
        if (rqfVar == null) {
            ld6.l("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) i13Var.c(c);
        String str = (String) i13Var.c(qii.e);
        if (str == null) {
            ld6.l("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        ot9 d = pt9Var.g().d();
        kt9 kt9Var = d instanceof kt9 ? (kt9) d : null;
        if (kt9Var == null) {
            fce.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(rqfVar).b;
        it9 it9Var = (it9) linkedHashMap.get(str);
        if (it9Var != null) {
            return it9Var;
        }
        Class[] clsArr = it9.f;
        kt9Var.a();
        Bundle bundle2 = kt9Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = kt9Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = kt9Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            kt9Var.c = null;
        }
        it9 a2 = y9i.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(pt9 pt9Var) {
        i46 i46Var = pt9Var.m().b;
        if (i46Var != i46.b && i46Var != i46.c) {
            ld6.l("Failed requirement.");
        } else if (pt9Var.g().d() == null) {
            kt9 kt9Var = new kt9(pt9Var.g(), (rqf) pt9Var);
            pt9Var.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", kt9Var);
            pt9Var.m().a(new y69(kt9Var, (byte) 2));
        }
    }

    public static final lt9 c(rqf rqfVar) {
        cri criVar = new cri((byte) 26);
        qqf f = rqfVar.f();
        i13 d = rqfVar instanceof hg5 ? ((hg5) rqfVar).d() : g13.b;
        f.getClass();
        d.getClass();
        return (lt9) new mlf(f, criVar, d).e(m99.a(lt9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
