// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class bpb {
    public final ga4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public bpb(ga4[] ga4VarArr, boolean z, int i) {
        this.a = ga4VarArr;
        boolean z2 = false;
        if (ga4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static apb b() {
        apb apbVar = new apb();
        apbVar.b = true;
        apbVar.d = (char) 0;
        return apbVar;
    }

    public abstract void c(s25 s25Var, TaskCompletionSource taskCompletionSource);
}
