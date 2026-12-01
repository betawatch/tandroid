// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
