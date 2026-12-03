// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class tpb {
    public final ab4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public tpb(ab4[] ab4VarArr, boolean z, int i) {
        this.a = ab4VarArr;
        boolean z2 = false;
        if (ab4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static spb b() {
        spb spbVar = new spb();
        spbVar.b = true;
        spbVar.d = (char) 0;
        return spbVar;
    }

    public abstract void c(m35 m35Var, TaskCompletionSource taskCompletionSource);
}
