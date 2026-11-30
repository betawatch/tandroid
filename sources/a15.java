// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class a15 extends hg0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a15(int i, h15 h15Var, i15 i15Var, f0c f0cVar, Context context, Looper looper) {
        super(context, looper, r5, i, new r29((Object) h15Var, (byte) 25), new t29(i15Var, (byte) 22), (String) f0cVar.e);
        xgf xgfVar;
        synchronized (xgf.g) {
            xgf xgfVar2 = xgf.h;
            if (xgfVar2 == null) {
                xgfVar2 = new xgf(context.getApplicationContext(), context.getMainLooper());
                xgf.h = xgfVar2;
            }
            xgfVar = xgfVar2;
        }
        Object obj = f15.d;
        vye.h(h15Var);
        vye.h(i15Var);
        Set set = (Set) f0cVar.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                wtb.i("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
