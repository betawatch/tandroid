// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class h55 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h55(int i, qg4 qg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(context, looper, r5, i, new r6d((Object) n55Var, (byte) 2), new fu8(o55Var, (byte) 27), (String) qg4Var.e);
        xmf xmfVar;
        synchronized (xmf.g) {
            xmf xmfVar2 = xmf.h;
            if (xmfVar2 == null) {
                xmfVar2 = new xmf(context.getApplicationContext(), context.getMainLooper());
                xmf.h = xmfVar2;
            }
            xmfVar = xmfVar2;
        }
        Object obj = l55.d;
        f5f.h(n55Var);
        f5f.h(o55Var);
        Set set = (Set) qg4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                xpb.d("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
