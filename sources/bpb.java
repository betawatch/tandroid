// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
