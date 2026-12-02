// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class s25 extends sg0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s25(int i, df4 df4Var, z25 z25Var, a35 a35Var, Context context, Looper looper) {
        super(context, looper, r5, i, new bc9((Object) z25Var, (byte) 23), new ru8(a35Var, (byte) 25), (String) df4Var.e);
        sjf sjfVar;
        synchronized (sjf.g) {
            sjf sjfVar2 = sjf.h;
            if (sjfVar2 == null) {
                sjfVar2 = new sjf(context.getApplicationContext(), context.getMainLooper());
                sjf.h = sjfVar2;
            }
            sjfVar = sjfVar2;
        }
        Object obj = x25.d;
        x1f.h(z25Var);
        x1f.h(a35Var);
        Set set = (Set) df4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                rmb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
