// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class k65 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k65(int i, eh4 eh4Var, q65 q65Var, r65 r65Var, Context context, Looper looper) {
        super(context, looper, r5, i, new k59((Object) q65Var, (byte) 24), new rdd((Object) r65Var, (byte) 2), (String) eh4Var.e);
        msf msfVar;
        synchronized (msf.g) {
            msf msfVar2 = msf.h;
            if (msfVar2 == null) {
                msfVar2 = new msf(context.getApplicationContext(), context.getMainLooper());
                msf.h = msfVar2;
            }
            msfVar = msfVar2;
        }
        Object obj = o65.d;
        saf.h(q65Var);
        saf.h(r65Var);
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
