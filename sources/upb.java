// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class upb {
    public final bb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public upb(bb4[] bb4VarArr, boolean z, int i) {
        this.a = bb4VarArr;
        boolean z2 = false;
        if (bb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static tpb b() {
        tpb tpbVar = new tpb();
        tpbVar.b = true;
        tpbVar.d = (char) 0;
        return tpbVar;
    }

    public abstract void c(o35 o35Var, TaskCompletionSource taskCompletionSource);
}
