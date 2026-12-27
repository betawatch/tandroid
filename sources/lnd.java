// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class lnd {
    public final ig4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public lnd(ig4[] ig4VarArr, boolean z, int i) {
        this.a = ig4VarArr;
        boolean z2 = false;
        if (ig4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static knd b() {
        knd kndVar = new knd();
        kndVar.b = true;
        kndVar.d = (char) 0;
        return kndVar;
    }

    public abstract void c(sb5 sb5Var, TaskCompletionSource taskCompletionSource);
}
