// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class mmb {
    public final j94[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public mmb(j94[] j94VarArr, boolean z, int i) {
        this.a = j94VarArr;
        boolean z2 = false;
        if (j94VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static lmb b() {
        lmb lmbVar = new lmb();
        lmbVar.b = true;
        lmbVar.d = (char) 0;
        return lmbVar;
    }

    public abstract void c(a15 a15Var, TaskCompletionSource taskCompletionSource);
}
