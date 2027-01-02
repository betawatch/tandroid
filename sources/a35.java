// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class a35 extends ai0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a35(int i, ee4 ee4Var, g35 g35Var, h35 h35Var, Context context, Looper looper) {
        super(context, looper, r5, i, new pqf((Object) g35Var, (byte) 4), new abb((Object) h35Var, (byte) 10), (String) ee4Var.e);
        jmi jmiVar;
        synchronized (jmi.g) {
            jmi jmiVar2 = jmi.h;
            if (jmiVar2 == null) {
                jmiVar2 = new jmi(context.getApplicationContext(), context.getMainLooper());
                jmi.h = jmiVar2;
            }
            jmiVar = jmiVar2;
        }
        Object obj = e35.d;
        c7i.h(g35Var);
        c7i.h(h35Var);
        Set set = (Set) ee4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                fce.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
