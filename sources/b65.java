// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class b65 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b65(int i, hh4 hh4Var, i65 i65Var, j65 j65Var, Context context, Looper looper) {
        super(context, looper, r5, i, new u89((Object) i65Var, (byte) 23), new lv8(j65Var, (byte) 29), (String) hh4Var.e);
        dpf dpfVar;
        synchronized (dpf.g) {
            dpf dpfVar2 = dpf.h;
            if (dpfVar2 == null) {
                dpfVar2 = new dpf(context.getApplicationContext(), context.getMainLooper());
                dpf.h = dpfVar2;
            }
            dpfVar = dpfVar2;
        }
        Object obj = g65.d;
        n7f.h(i65Var);
        n7f.h(j65Var);
        Set set = (Set) hh4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                vrb.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
