// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class k65 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k65(int i, eh4 eh4Var, q65 q65Var, r65 r65Var, Context context, Looper looper) {
        super(context, looper, r5, i, new k59((Object) q65Var, (byte) 24), new rdd((Object) r65Var, (byte) 2), (String) eh4Var.e);
        lsf lsfVar;
        synchronized (lsf.g) {
            lsf lsfVar2 = lsf.h;
            if (lsfVar2 == null) {
                lsfVar2 = new lsf(context.getApplicationContext(), context.getMainLooper());
                lsf.h = lsfVar2;
            }
            lsfVar = lsfVar2;
        }
        Object obj = o65.d;
        raf.h(q65Var);
        raf.h(r65Var);
        Set set = (Set) eh4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                cub.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
