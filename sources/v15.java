// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class v15 extends hg0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v15(int i, ie4 ie4Var, b25 b25Var, c25 c25Var, Context context, Looper looper) {
        super(context, looper, r5, i, new eb9((Object) b25Var, (byte) 22), new d39(c25Var, (byte) 23), (String) ie4Var.e);
        pif pifVar;
        synchronized (pif.g) {
            pif pifVar2 = pif.h;
            if (pifVar2 == null) {
                pifVar2 = new pif(context.getApplicationContext(), context.getMainLooper());
                pif.h = pifVar2;
            }
            pifVar = pifVar2;
        }
        Object obj = z15.d;
        r0f.h(b25Var);
        r0f.h(c25Var);
        Set set = (Set) ie4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                llb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
