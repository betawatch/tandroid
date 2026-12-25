// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class a3c {
    public final ng4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public a3c(ng4[] ng4VarArr, boolean z, int i) {
        this.a = ng4VarArr;
        boolean z2 = false;
        if (ng4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static z2c b() {
        z2c z2cVar = new z2c();
        z2cVar.b = true;
        z2cVar.d = (char) 0;
        return z2cVar;
    }

    public abstract void c(vb5 vb5Var, TaskCompletionSource taskCompletionSource);
}
