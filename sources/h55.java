// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class h55 extends qh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h55(int i, rg4 rg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(context, looper, r5, i, new wl8((Object) n55Var, (byte) 29), new n19(o55Var, (byte) 25), (String) rg4Var.e);
        fnf fnfVar;
        synchronized (fnf.g) {
            fnf fnfVar2 = fnf.h;
            if (fnfVar2 == null) {
                fnfVar2 = new fnf(context.getApplicationContext(), context.getMainLooper());
                fnf.h = fnfVar2;
            }
            fnfVar = fnfVar2;
        }
        Object obj = l55.d;
        o5f.h(n55Var);
        o5f.h(o55Var);
        Set set = (Set) rg4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                bqb.d("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
