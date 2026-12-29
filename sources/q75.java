// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class q75 extends hi0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q75(int i, bi4 bi4Var, x75 x75Var, y75 y75Var, Context context, Looper looper) {
        super(context, looper, r5, i, new ovf((Object) x75Var, (byte) 3), new q8b((Object) y75Var, (byte) 12), (String) bi4Var.e);
        efi efiVar;
        synchronized (efi.g) {
            efi efiVar2 = efi.h;
            if (efiVar2 == null) {
                efiVar2 = new efi(context.getApplicationContext(), context.getMainLooper());
                efi.h = efiVar2;
            }
            efiVar = efiVar2;
        }
        Object obj = v75.d;
        ryh.h(x75Var);
        ryh.h(y75Var);
        Set set = (Set) bi4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                rfe.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
