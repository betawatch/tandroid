// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class c45 extends kh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c45(int i, ng4 ng4Var, j45 j45Var, k45 k45Var, Context context, Looper looper) {
        super(context, looper, r5, i, new n59((Object) j45Var, (byte) 26), new he9(k45Var, (byte) 22), (String) ng4Var.e);
        mmf mmfVar;
        synchronized (mmf.g) {
            mmf mmfVar2 = mmf.h;
            if (mmfVar2 == null) {
                mmfVar2 = new mmf(context.getApplicationContext(), context.getMainLooper());
                mmf.h = mmfVar2;
            }
            mmfVar = mmfVar2;
        }
        Object obj = h45.d;
        r4f.h(j45Var);
        r4f.h(k45Var);
        Set set = (Set) ng4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                fpb.c("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
